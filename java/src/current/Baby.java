

package current;
import battlecode.common.*;

public class Baby extends BaseRobot {

    public static MapLocation nearestRatKing;

    static public void init(RobotController rc) {
        BaseRobot.init(rc);
    }

    static public void loop() throws GameActionException {
        while (true) {
            
            Debug.start();
            

            pullComms();
            BabyVision.updateVision();
            

Debug.addBytecodeMeasure("Update Vision ");

            BabyVision.computeDists();
            

Debug.addBytecodeMeasure(" BFS ");

            
            run();
            CatManager.update();

            //BabyVision.printSeen();
            //BabyVision.printWalls();
            //System.out.println(String.format("%60s", Long.toBinaryString(BabyVision.wall8)).replace(' ', '0'));
            //if(roundNum == 20) rc.resign();
            //BabyMicro.tryMicro();

            //BabyVision.printBFS();
            
            if(nearestEnemyKing != null) target = nearestEnemyKing;
            tryAttackEnemy();

            CatManager.tryAttackKitty();

            pickUpCheese();

            if(rc.getRawCheese() > 10) {
                Debug.addIndicatorString("Transferring");
                tryTransferCheese();
            }

            

            tryExplore();

            //BabyVision.printWalls();
            //BabyVision.printPassibility();

            Comms.push();
            
            Debug.flush();
            

            Clock.yield();
        }
    }

    public static void tryAttackEnemy() throws GameActionException {
        if(!rc.isActionReady()) return;

        // Determine best enemy to attack
        RobotInfo bestEnemy = null;
        for(RobotInfo enemy : enemies) {
            if(enemy.getType() == UnitType.RAT_KING) {
                if(rc.getLocation().distanceSquaredTo(Utils.getNearestKingPart(enemy.getLocation())) > 2) continue;
                if (bestEnemy == null) bestEnemy = enemy;
                else if(enemy.getHealth() < bestEnemy.getHealth()) bestEnemy = enemy;
            } else {
                if(rc.getLocation().distanceSquaredTo(enemy.getLocation()) > 2) continue;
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
        MapLocation cheeseLoc = null;
        for(MapInfo info : rc.senseNearbyMapInfos()) {
            if(info.getCheeseAmount() == 0) continue;
            int dist = rc.getLocation().distanceSquaredTo(info.getMapLocation());
            if(dist < bestDist) {
                bestDist = dist;
                cheeseLoc = info.getMapLocation();
            }
        }
        
        if(cheeseLoc == null) return;

        if(rc.canPickUpCheese(cheeseLoc)) {
            rc.pickUpCheese(cheeseLoc);
        } else {
            BabyPathing.pathTo(cheeseLoc);
        }
    }

    public static void tryExplore() throws GameActionException {

        // Find the best target

        target = null;
        if(rc.getRawCheese() > 50) target = nearestRatKing;
        else if(nearestEnemyKing != null) target = nearestEnemyKing;
        
        
        // TODO: If target is inside unreachable walls we can never reach it. current bandaid: dist < 10
        if(target == null || exploreTarget.equals(target) && target.distanceSquaredTo(rc.getLocation()) < 10) {
            exploreTarget = Explore.getExploreTarget();
            target = exploreTarget;
        }
        
        
        BabyPathing.pathTo(target);
    }

    public static void pullComms() throws GameActionException {
        Comms.pull();
        nearestRatKing = Utils.intToLoc(Comms.readRatkingLoc(0)); // TODO: if we decide to have more than one ratking, take the nearest
    }
}