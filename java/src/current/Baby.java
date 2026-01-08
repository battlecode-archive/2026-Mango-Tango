

package current;
import battlecode.common.*;

public class Baby extends BaseRobot {

    public static MapLocation nearestRatKing;

    static public void init(RobotController rc) {
        BaseRobot.init(rc);
        Explore.initExploreDirection();
    }

    static public void loop() throws GameActionException {
        while (true) {
            
            Debug.start();
            

            pullComms();
            BabyVision.updateVision();
            

Debug.addBytecodeMeasure("Update Vision ");

            BabyVision.computeDists();
            

Debug.addBytecodeMeasure(" BFS ");

            //BabyVision.printBFS();
            
            CatManager.update();

            tryAttackEnemyKing();
            CatManager.tryAttackKitty();

            pickUpCheese();

            if(rc.getRawCheese() > 10) {
                Debug.addIndicatorString("Transferring");
                tryTransferCheese();
            }

            // XSquare micro

            tryExplore();

            //BabyVision.printSeen();
            //BabyVision.printWalls();
            //BabyVision.printPassibility();

            Comms.push();
            
            Debug.flush();
            

            Clock.yield();
        }
    }


    public static void tryTransferCheese() throws GameActionException {
        target = nearestRatKing;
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
        if(bestDist <= 2) {
            if(rc.canPickUpCheese(cheeseLoc)) {
                rc.pickUpCheese(cheeseLoc);
            }
        } else if(cheeseLoc != null) {
            BabyPathing.pathTo(cheeseLoc);
        }
    }

    public static void pullComms() throws GameActionException {
        Comms.pull();
        nearestRatKing = Utils.intToLoc(Comms.readRatkingLoc(0)); // TODO: if we decide to have more than one ratking, take the nearest
    }
}