

package current;
import battlecode.common.*;

public class Baby extends BaseRobot {

    
    
    public static boolean returningHome = false;
    public static MapLocation target;
    static boolean justSpawned = true;
    

    static public void initBot(RobotController rc) {
        BaseRobot.init(rc);
    }

    static public void loop() throws GameActionException {
        while (true) {
            
            Debug.start();
            

            if (rc.getType() == UnitType.RAT_KING) return; // Band-aid solution
            
            if(justSpawned) PredictEnemyKing();
            initTurn();
            startTurn();

            //String st = "" + (char)(rc.getLocation().x) + (char)(rc.getLocation().y);
            //System.out.println((int)'~');
            //rc.resign();

            if(tryUpgrade()) {
                System.out.println("Upgrading"); // This does not get called for some reason
                return; // If we upgrade, get out of this class and go to king
            }
            tryTransferCheese();

            tryRatNap();
            tryThrowRat();
            attackEnemyKing();
            tryAttackEnemy();
            //tryPlaceRatTrap();
            pickUpCheese();

            

Debug.addBytecodeMeasure(" Attack ");

            //BabyVision.printSeen();
            //BabyVision.printWalls();
            //System.out.println(String.format("%60s", Long.toBinaryString(BabyVision.wall8)).replace(' ', '0'));
            //if(roundNum == 20) rc.resign();
            boolean micro = BabyMicro.tryMicro();
            

Debug.addBytecodeMeasure(" Micro ");


            

            if(EnemyTracker.nearestEnemyKing != null) rc.setIndicatorDot(EnemyTracker.nearestEnemyKing, 255,255,255);

            if(!micro) {
                MapLocation newTarget = getTarget();
                if(newTarget != null) BabyPathing.pathTo(newTarget);
            }


            tryRatNap();
            tryThrowRat();
            attackEnemyKing();
            tryAttackEnemy();
            //tryPlaceRatTrap();
            

            CatManager.tryAttackKitty();
            pickUpCheese();

            

Debug.addBytecodeMeasure(" Attack2 ");


            //if(tryUpgrade()) return; // If we upgrade, get out of this class and go to king
            
            tryTransferCheese();

            //BabyVision.printBFS();
            //BabyVision.printWalls();
            //BabyVision.printPassibility();
            tryBlockCatFromKing();
            tryBaitCat();
            tryPlaceCatTrap();

            tryBoostAlly();

            endTurn();

            
            Debug.flush();
            

            Clock.yield();
            justSpawned = false;
        }
    }

    static public void startTurn() throws GameActionException {
        pullComms();

        CatManager.update(); // Need to have this before Vision because dist BFS is weighted with cat distance
        

Debug.addBytecodeMeasure(" Cat ");

        BabyVision.updateVision();
        

Debug.addBytecodeMeasure("Update Vision ");

        BabyVision.computeDists();
        

Debug.addBytecodeMeasure(" BFS ");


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

    public static void tryThrowRat() throws GameActionException {
        if(!rc.isActionReady() || rc.getCarrying() == null || rc.getCarrying().getTeam() == team) return;
        boolean possible = false;
        

        Direction dir = rc.getDirection();
        MapLocation throwDest = rc.getLocation().add(dir);
        if(rc.canThrowRat() && rc.canSenseLocation(throwDest) && rc.senseMapInfo(throwDest).isPassable() && !rc.canSenseRobotAtLocation(throwDest)) {
            throwDest = throwDest.add(dir);
            if(rc.canSenseLocation(throwDest)) {
                if(rc.canSenseRobotAtLocation(throwDest)) {
                    if(rc.senseRobotAtLocation(throwDest).getTeam() == opponent) {
                        rc.throwRat();
                        return;
                    }
                } else if(!rc.senseMapInfo(throwDest).isPassable()) {
                        rc.throwRat();
                        return;
                } else {
                    possible = true;
                }
            } else if(rc.onTheMap(rc.getLocation().add(dir))) {
                System.out.println("Throwing against wall!");
                rc.throwRat();
                return;
            }
        }

        if(!rc.canTurn()) return;

        dir = dir.rotateLeft();
        
        throwDest = rc.getLocation().add(dir);
        if(rc.canSenseLocation(throwDest) && rc.senseMapInfo(throwDest).isPassable() && !rc.canSenseRobotAtLocation(throwDest)) {
            throwDest = throwDest.add(dir);
            if(rc.canSenseLocation(throwDest)) {
                if(rc.canSenseRobotAtLocation(throwDest)) {
                    if(rc.senseRobotAtLocation(throwDest).getTeam() == opponent) {
                        rc.turn(dir);
                        rc.throwRat();
                        return;
                    }
                } else if(!rc.senseMapInfo(throwDest).isPassable()) {
                        rc.turn(dir);
                        rc.throwRat();
                        return;
                }
            } else if(rc.onTheMap(rc.getLocation().add(dir))) {
                System.out.println("Throwing against wall!");
                rc.turn(dir);
                rc.throwRat();
                return;
            }
        }

        
        
        dir = rc.getDirection().rotateRight();
        
        throwDest = rc.getLocation().add(dir);
        if(rc.canSenseLocation(throwDest) && rc.senseMapInfo(throwDest).isPassable() && !rc.canSenseRobotAtLocation(throwDest)) {
            throwDest = throwDest.add(dir);
            if(rc.canSenseLocation(throwDest)) {
                if(rc.canSenseRobotAtLocation(throwDest)) {
                    if(rc.senseRobotAtLocation(throwDest).getTeam() == opponent) {
                        rc.turn(dir);
                        rc.throwRat();
                        return;
                    }
                } else if(!rc.senseMapInfo(throwDest).isPassable()) {
                        rc.turn(dir);
                        rc.throwRat();
                        return;
                }
            } else if(rc.onTheMap(rc.getLocation().add(dir))) {
                System.out.println("Throwing against wall!");
                rc.turn(dir);
                rc.throwRat();
                return;
            }
        }

        


        if(EnemyTracker.nearestEnemyKingPart != null && EnemyTracker.nearestEnemyKingPart.distanceSquaredTo(rc.getLocation()) <= 8) {
            if(rc.getDirection() == rc.getLocation().directionTo(EnemyTracker.nearestEnemyKingPart)) {
                rc.throwRat();
            } else {
                possible = false; // TODO: Temporary fix for round counter
            }
        }

        // TODO: add a counter for rounds held and once the limit is reach throw.
        if(possible) rc.throwRat();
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
        if(rc.canTransferCheese(nearestRatKingPart, rc.getRawCheese())) {
            rc.transferCheese(nearestRatKingPart, rc.getRawCheese());
        }
    }

    public static void tryBoostAlly() throws GameActionException {
        if (!rc.isActionReady() && enemies.length > 0) return;

        for (RobotInfo ally : rc.senseNearbyRobots(2, team)) {
            if(ally.getType() == UnitType.RAT_KING) continue;
            if (!rc.canCarryRat(ally.getLocation()) || ally.getCarryingRobot() != null) continue;

            Direction allyDir = ally.getDirection();
            MapLocation dropLoc = rc.getLocation().add(allyDir);

            if (BabyVision.isWall(dropLoc)) continue; // can't drop in that direction
            if(rc.getLocation().distanceSquaredTo(dropLoc) < 3) continue;
            // Pick up the ally
            rc.carryRat(ally.getLocation());

            break;
        }
        RobotInfo carry = rc.getCarrying();
        if(carry == null || carry.getTeam() == opponent) return; 
        if(rc.canDropRat(carry.getDirection())) rc.dropRat(carry.getDirection());

    }

    

    public static void tryRatNap() throws GameActionException {
        if (!rc.isActionReady()) return;
        //if (rc.getMovementCooldownTurns() > 20) System.out.println("trapp!" + rc.isActionReady());
        MapLocation loc = rc.getLocation().add(rc.getDirection());
        if(rc.canCarryRat(loc) && rc.senseRobotAtLocation(loc).getTeam() == opponent) rc.carryRat(loc);
        loc = rc.getLocation().add(rc.getDirection().rotateLeft());
        if(rc.canCarryRat(loc) && rc.senseRobotAtLocation(loc).getTeam() == opponent) {
            rc.carryRat(loc);
        }
        loc = rc.getLocation().add(rc.getDirection().rotateRight());
        if(rc.canCarryRat(loc) && rc.senseRobotAtLocation(loc).getTeam() == opponent) rc.carryRat(loc);
    }

    public static MapLocation getTarget() throws GameActionException {
        MapLocation rushDefenseTarget = null;
        int bestDefenseDist = Constants.DEFEND_RUSH_DISTANCE;
        
        if(isKingAlive0 && isKingGettingRushed0) {
            int dist = rc.getLocation().distanceSquaredTo(kingLoc0);
            if(dist <= bestDefenseDist) {
                rushDefenseTarget = kingLoc0;
                bestDefenseDist = dist;
            }
        }
        
        if(isKingAlive1 && isKingGettingRushed1) {
            int dist = rc.getLocation().distanceSquaredTo(kingLoc1);
            if(dist <= bestDefenseDist) {
                rushDefenseTarget = kingLoc1;
                bestDefenseDist = dist;
            }
        }
        
        if(isKingAlive2 && isKingGettingRushed2) {
            int dist = rc.getLocation().distanceSquaredTo(kingLoc2);
            if(dist <= bestDefenseDist) {
                rushDefenseTarget = kingLoc2;
                bestDefenseDist = dist;
            }
        }
        
        if(isKingAlive3 && isKingGettingRushed3) {
            int dist = rc.getLocation().distanceSquaredTo(kingLoc3);
            if(dist <= bestDefenseDist) {
                rushDefenseTarget = kingLoc3;
                bestDefenseDist = dist;
            }
        }
        
        if(isKingAlive4 && isKingGettingRushed4) {
            int dist = rc.getLocation().distanceSquaredTo(kingLoc4);
            if(dist <= bestDefenseDist) {
                rushDefenseTarget = kingLoc4;
                bestDefenseDist = dist;
            }
        }
        
        
        if (((rc.getRawCheese() >= Constants.CHEESE_RETURN_THRESHOLD  || rc.getAllCheese() - rc.getRawCheese() < 0) && (cheeseCount < 20 || rc.getRawCheese() >= 200))
            || (rushDefenseTarget != null)
            || (Globals.allowedToUpgrade && roundNum > Constants.BUILD_KING_ROUND)) {
                
            Debug.debugStr.append("Returing ");
            
            if (rushDefenseTarget != null) return rushDefenseTarget;
            else if ((roundNum > Constants.BUILD_KING_ROUND)) { // Really terrible way of doing this
                Direction toCenter = nearestRatKing.directionTo(centerLoc);
                return nearestRatKing.add(toCenter).add(toCenter).add(toCenter).add(toCenter);
            } else {
                return nearestRatKing;
            }
            
        }

        if (EnemyTracker.nearestEnemyKing != null) return EnemyTracker.nearestEnemyKing;
        if (Globals.allowedToUpgrade && upgradeLoc != null) {
            if(rc.getLocation().isWithinDistanceSquared(upgradeLoc, 2)) return null;
            return upgradeLoc;
        }

        if (nearestCheeseLoc != null) return nearestCheeseLoc;

        
        // TODO: maybe some hysteresis 
        //if(CheeseMineTracker.nearestMine != null && rc.getLocation().distanceSquaredTo(CheeseMineTracker.nearestMine) > 20 && allies.length < 2) return CheeseMineTracker.nearestMine;
        
        // No target, return explore target
        return Explore.getExploreTarget();
    }

    public static boolean tryUpgrade() throws GameActionException {
        if (!Globals.allowedToUpgrade) return false;
        if (roundNum >= Constants.BUILD_KING_ROUND && rc.canBecomeRatKing()) {
            rc.becomeRatKing();
            return true;
        }
        if (rc.getRawCheese() > 200 && rc.canBecomeRatKing()) rc.becomeRatKing(); 
        if (upgradeLoc == null && numAliveKings < GameConstants.MAX_NUMBER_OF_RAT_KINGS 
        && ((CheeseMineTracker.nearestMine != null 
            && CheeseMineTracker.nearestMine.distanceSquaredTo(nearestRatKing) >= 100  
            && CheeseMineTracker.nearestMine.isWithinDistanceSquared(rc.getLocation(), 2)
            && Globals.minNumBabyRats > 19
            && allies.length >= 3)
            || roundNum >= Constants.BUILD_KING_ROUND)) {
            Comms.squeakBuildking();
            upgradeLoc = rc.getLocation();
        }

        if (upgradeLoc == null) return false;
        if(rc.canBecomeRatKing() && rc.getLocation().distanceSquaredTo(upgradeLoc) <= 5) { // Ensure we are close to the desired upgrade loc
            rc.becomeRatKing();
            return true;
        }
        
        return false;
    }

    public static void pullComms() throws GameActionException {
        Comms.pull();

        // Count number of alive ally kings and the closest
        computeAllyKingInfo();

        Comms.readSqueaks();
    }
}