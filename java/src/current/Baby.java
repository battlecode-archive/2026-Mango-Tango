

package current;
import battlecode.common.*;

public class Baby extends BaseRobot {

    public static MapLocation nearestRatKing;
    
    public static boolean returningHome = false;
    public static MapLocation target;
    static boolean justSpawned = true;

    public static boolean gettingRushed = false;
    public static boolean kingLowHP = false;

    static public void init(RobotController rc) {
        BaseRobot.init(rc);
    }

    static public void loop() throws GameActionException {
        while (true) {
            
            Debug.start();
            

            if(justSpawned) PredictEnemyKing();

            initTurn();
            startTurn();

            //String st = "" + (char)(rc.getLocation().x) + (char)(rc.getLocation().y);
            //System.out.println((int)'~');
            //rc.resign();

            if(tryUpgrade()) return; // If we upgrade, get out of this class and go to king
            tryTransferCheese();
            attackEnemyKing();
            tryAttackEnemy();
            //tryPlaceRatTrap();

            

Debug.addBytecodeMeasure(" Attack ");

            //BabyVision.printSeen();
            //BabyVision.printWalls();
            //System.out.println(String.format("%60s", Long.toBinaryString(BabyVision.wall8)).replace(' ', '0'));
            //if(roundNum == 20) rc.resign();
            boolean micro = BabyMicro.tryMicro();
            

Debug.addBytecodeMeasure(" Micro ");


            tryAttackEnemy();
            //tryPlaceRatTrap();
            

            CatManager.tryAttackKitty();

            pickUpCheese();
            

Debug.addBytecodeMeasure(" Attack2 ");


            if(EnemyTracker.nearestEnemyKing != null) rc.setIndicatorDot(EnemyTracker.nearestEnemyKing, 255,255,255);

            if(!micro) {
                MapLocation newTarget = getTarget();
                BabyPathing.pathTo(newTarget);
            }

            //if(tryUpgrade()) return; // If we upgrade, get out of this class and go to king
            
            pickUpCheese();
            tryTransferCheese();
            attackEnemyKing();

            tryRatNap();
            //BabyVision.printBFS();
            //BabyVision.printWalls();
            //BabyVision.printPassibility();
            tryBlockCatFromKing();
            tryBaitCat();

            endTurn();

            
            Debug.flush();
            

            Clock.yield();
            justSpawned = false;
        }
    }

    static public void startTurn() throws GameActionException {
        pullComms();
        BabyVision.updateVision();
        

Debug.addBytecodeMeasure("Update Vision ");

        BabyVision.computeDists();
        

Debug.addBytecodeMeasure(" BFS ");


        CatManager.update();
        

Debug.addBytecodeMeasure(" Cat ");

        EnemyTracker.update();
        

Debug.addBytecodeMeasure(" EnemyTracker ");

        CheeseMineTracker.update();
        Globals.calculate();
    }

    static public void endTurn() throws GameActionException {
        if(Clock.getBytecodesLeft() > 5000) EnemyTracker.update(); // Scan for any enemies after making a move
        Comms.push();


    
        int roundEnd = rc.getRoundNum();
        if (roundNum < roundEnd){
            System.out.println("Exceeded bytecode: " + roundNum + " to " + roundEnd + rc.getLocation().toString());
            //rc.resign();
        }
    
    }

    public static void PredictEnemyKing() throws GameActionException {
        if(roundNum > 5) return;

        // We figure out the id
        int kingID = 0;
        for(RobotInfo r : rc.senseNearbyRobots(-1, team)) {
            if(r.getType() == UnitType.RAT_KING) {
                kingID = r.getID();
            }
        }

        EnemyTracker.enemyKingLocations = new MapLocation[1];
        
        // Enemy king ID is always one val away.
        EnemyTracker.enemyKingLocations[0] = SymmetryManager.getSymmetricLoc(rc.getLocation());
    }

    public static void attackEnemyKing() throws GameActionException {
        if(!rc.isActionReady()) return;

        RobotInfo bestEnemy = null;
        for(RobotInfo enemy : enemies) {
            if(enemy.getType() != UnitType.RAT_KING) continue;
            if(rc.getLocation().distanceSquaredTo(Utils.getNearestKingPart(enemy.getLocation())) > 2) continue;
            if (bestEnemy == null) bestEnemy = enemy;
            else if(enemy.getHealth() < bestEnemy.getHealth()) bestEnemy = enemy;
        }

        if(bestEnemy == null) return;
        MapLocation loc = bestEnemy.getLocation();
        if(bestEnemy.getType() == UnitType.RAT_KING) loc = Utils.getNearestKingPart(loc);
        
        rc.setIndicatorDot(loc, 255, 255, 0);
        // TODO: determine how many cheese we should spend on an attack
        if(rc.canAttack(loc)) rc.attack(loc);
    }

    public static void tryAttackBabyEnemy() throws GameActionException {
        if(!rc.isActionReady()) return;

        // Determine best enemy to attack
        RobotInfo bestEnemy = null;
        for(RobotInfo enemy : enemies) {
            if(enemy.getType() == UnitType.BABY_RAT) {
                if(rc.getLocation().distanceSquaredTo(enemy.getLocation()) > 2) continue;
                if(bestEnemy == null) bestEnemy = enemy;
                if(bestEnemy.getType() == UnitType.RAT_KING) continue;
                else if(enemy.getHealth() < bestEnemy.getHealth()) bestEnemy = enemy;
            }
        }

        if(bestEnemy == null) return;
        
        MapLocation loc = bestEnemy.getLocation();
        if(bestEnemy.getType() == UnitType.RAT_KING) loc = Utils.getNearestKingPart(loc);
        
        rc.setIndicatorDot(loc, 255, 255, 0);
        // TODO: determine how many cheese we should spend on an attack
        if(rc.canAttack(loc)) rc.attack(loc);
    }

    public static void tryBlockCatFromKing() throws GameActionException {
        if(CatManager.nearestCat == null || !rc.isActionReady() || rc.getDirt() == 0) return;
        if(!CatManager.getNearestCatPart(CatManager.nearestCat.getLocation(), nearestRatKing).isWithinDistanceSquared(nearestRatKing, 30)) return;

        MapLocation catPart = CatManager.getNearestCatPart(CatManager.nearestCat.getLocation(), nearestRatKing);
        MapLocation kingPart = Utils.getNearestKingPart(nearestRatKing, catPart);
        int closestDist = 999;
        MapLocation closestLoc = null;
        rc.setIndicatorDot(catPart, 0, 0, 0);
        rc.setIndicatorDot(kingPart, 255, 255, 255);
        for(MapInfo info : rc.senseNearbyMapInfos(GameConstants.BUILD_DISTANCE_SQUARED)) {
            MapLocation loc = info.getMapLocation();
            if(rc.canPlaceDirt(loc)) {
                
                int d = loc.distanceSquaredTo(catPart) + loc.distanceSquaredTo(kingPart);
                if(d < closestDist) {
                    closestLoc = loc;
                    closestDist = d;
                }
            }
        }

        if(closestLoc != null && closestDist < 20) rc.placeDirt(closestLoc);
    }

    public static void tryBaitCat() throws GameActionException {
        if (CatManager.nearestCat == null) return;

        MapLocation cat = CatManager.nearestCat.getLocation();
        MapLocation me = rc.getLocation();

        int dx = me.x - cat.x;
        int dy = me.y - cat.y;

        // Make sure cat is within squeak dist
        if (dx * dx + dy * dy > GameConstants.SQUEAK_RADIUS_SQUARED) return;

        MapLocation king = nearestRatKing;

        int kx = king.x - cat.x;
        int ky = king.y - cat.y;

        // Dot product checks behind cat relative to king
        if (dx * kx + dy * ky < 0) {
            rc.squeak(0);
        }
    }

    public static void tryTransferCheese() throws GameActionException {
        if(rc.canTransferCheese(nearestRatKing, rc.getRawCheese())) {
            rc.transferCheese(nearestRatKing, rc.getRawCheese());
        }
    }

    public static void tryRatNap() throws GameActionException {
        //if (!rc.isActionReady()) return;
        //if (rc.getMovementCooldownTurns() > 20) System.out.println("trapp!" + rc.isActionReady());
        MapLocation loc = rc.getLocation().add(rc.getDirection());
        if(rc.canCarryRat(loc) && rc.senseRobotAtLocation(loc).getTeam() == opponent) rc.carryRat(loc);
        loc = rc.getLocation().add(rc.getDirection().rotateLeft());
        if(rc.canCarryRat(loc) && rc.senseRobotAtLocation(loc).getTeam() == opponent) {
            rc.carryRat(loc);
            System.out.println("pick!" + rc.isActionReady());
        }
        loc = rc.getLocation().add(rc.getDirection().rotateRight());
        if(rc.canCarryRat(loc) && rc.senseRobotAtLocation(loc).getTeam() == opponent) rc.carryRat(loc);
    }

    public static MapLocation getTarget() throws GameActionException {

        if (rc.getRawCheese() >= Constants.CHEESE_RETURN_THRESHOLD || (gettingRushed && rc.getLocation().distanceSquaredTo(nearestRatKing) < 150) || (rc.getAllCheese() - rc.getRawCheese() < 0)) {
            if(!(cheeseCount >= 150 && rc.getRawCheese() < 200)) {
                Debug.debugStr.append("Returing ");
                return nearestRatKing;
            } 
        }

        if (EnemyTracker.nearestEnemyKing != null) return EnemyTracker.nearestEnemyKing;
        if (nearestCheeseLoc != null) return nearestCheeseLoc;

        // TODO: maybe some hysteresis 
        //if(CheeseMineTracker.nearestMine != null && rc.getLocation().distanceSquaredTo(CheeseMineTracker.nearestMine) > 20 && allies.length < 2) return CheeseMineTracker.nearestMine;
        
        // No target, return explore target
        return Explore.getExploreTarget();
    }

    public static boolean tryUpgrade() throws GameActionException {
        if (!kingLowHP) return false;
        if(rc.canBecomeRatKing()) {
            rc.becomeRatKing();
            return true;
        } else {
            if (allies.length >= 3 && rc.getAllCheese() > GameConstants.RAT_KING_UPGRADE_CHEESE_COST) {
                BabyPathing.pathTo(nearestAlly);
            }
        }
        return false;
    }

    public static void pullComms() throws GameActionException {
        Comms.pull();
        nearestRatKing = Utils.intToLoc(Comms.readRatkingLoc(0)); // TODO: if we decide to have more than one ratking, take the nearest

        gettingRushed = Comms.readRushedEnemyrush() > 0 ? true : false;
        kingLowHP = Comms.readLowhpLowhp() > 0 ? true : false;
    }
}