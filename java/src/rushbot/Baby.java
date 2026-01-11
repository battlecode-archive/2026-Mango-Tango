

package rushbot;
import battlecode.common.*;

public class Baby extends BaseRobot {

    public static MapLocation nearestRatKing;
    public static MapLocation nearestCheeseLoc;
    public static boolean returningHome = false;
    public static MapLocation target;
    static boolean justSpawned = true;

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

            attackEnemyKing();
            tryAttackEnemy();
            tryPlaceRatTrap();

            if(rc.getRawCheese() > Constants.CHEESE_RETURN_THRESHOLD) returningHome = true;
            else returningHome = false;
            //BabyVision.printSeen();
            //BabyVision.printWalls();
            //System.out.println(String.format("%60s", Long.toBinaryString(BabyVision.wall8)).replace(' ', '0'));
            //if(roundNum == 20) rc.resign();
            BabyMicro.tryMicro();
            tryAttackEnemy();
            tryPlaceRatTrap();
            

            CatManager.tryAttackKitty();

            pickUpCheese();

            tryTransferCheese();

            if(EnemyTracker.nearestEnemyKing != null) rc.setIndicatorDot(EnemyTracker.nearestEnemyKing, 255,255,255);

            MapLocation newTarget = getTarget();
            BabyPathing.pathTo(newTarget);
            //BabyVision.printBFS();
            attackEnemyKing();
            //BabyVision.printWalls();
            //BabyVision.printPassibility();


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
        EnemyTracker.update();
        CheeseMineTracker.update();
        Globals.calculate();
    }

    static public void endTurn() throws GameActionException {
        EnemyTracker.update(); // Scan for any enemies after making a move
        Comms.push();
    }

    public static void PredictEnemyKing() throws GameActionException {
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

    public static void tryTransferCheese() throws GameActionException {
        if(rc.canTransferCheese(nearestRatKing, 1)) {
            rc.transferCheese(nearestRatKing, rc.getRawCheese());
        }
    }

    public static void pickUpCheese() throws GameActionException {
        int bestDist = 9999;
        if(nearestCheeseLoc != null && rc.canSenseLocation(nearestCheeseLoc)) nearestCheeseLoc = null;
        for(MapInfo info : rc.senseNearbyMapInfos()) {
            if(info.getCheeseAmount() == 0) continue;
            int dist = rc.getLocation().distanceSquaredTo(info.getMapLocation());
            if(dist < bestDist) {
                bestDist = dist;
                nearestCheeseLoc = info.getMapLocation();
            }
        }
        
        if(nearestCheeseLoc == null) return;

        if(rc.canPickUpCheese(nearestCheeseLoc)) {
            rc.pickUpCheese(nearestCheeseLoc);
        }
    }

    public static MapLocation getTarget() throws GameActionException {
        if (returningHome) {
            Debug.debugStr.append("Returing ");
            return nearestRatKing;
        }

        if (EnemyTracker.nearestEnemyKing != null) return EnemyTracker.nearestEnemyKing;
        if (nearestCheeseLoc != null) return nearestCheeseLoc;

        // TODO: maybe some hysteresis 
        //if(CheeseMineTracker.nearestMine != null && rc.getLocation().distanceSquaredTo(CheeseMineTracker.nearestMine) > 20 && allies.length < 2) return CheeseMineTracker.nearestMine;
        
        // No target, return explore target
        return Explore.getExploreTarget();
    }

    public static void pullComms() throws GameActionException {
        Comms.pull();
        nearestRatKing = Utils.intToLoc(Comms.readRatkingLoc(0)); // TODO: if we decide to have more than one ratking, take the nearest
    }
}