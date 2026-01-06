

package current;
import battlecode.common.*;

public class Baby extends BaseRobot {

    public static MapLocation target;
    public static MapLocation nearestRatKing;

    static public void init(RobotController rc) {
        BaseRobot.init(rc);
        Explore.initExploreDirection();
    }

    static public void loop() throws GameActionException {
        while (true) {
            
            Debug.start();
            

            pullComms();
            tryAttackKitty();



            /*VisionManager.updateVision();
            

Debug.addBytecodeMeasure("Update Vision");

            */

            if(rc.getRawCheese() < 10) {
                Debug.addIndicatorString("Picking");
                pickUpCheese();
                target = Explore.getExploreTarget(); // Doing this since we have no pathfinding yet
            } else {
                Debug.addIndicatorString("Transferring");
                if(!tryTransferCheese()) target = nearestRatKing;
            }

            // XSquare micro

            tryExplore();

            tryAttackKitty();
            
            Comms.push();
            
            Debug.flush();
            

            Clock.yield();
        }
    }

    static public void tryAttackKitty() throws GameActionException {
        for(RobotInfo r : rc.senseNearbyRobots()) {
            if(r.getType() == UnitType.CAT) {
                if(rc.canAttack(r.location, 5)) rc.attack(r.location, 5);
            }
        }
    }

    public static boolean tryTransferCheese() throws GameActionException {
        if(rc.canTransferCheese(nearestRatKing, 1)) {
            rc.transferCheese(nearestRatKing, rc.getRawCheese());
            return true;
        }
        return false;
    }

    public static void pickUpCheese() throws GameActionException {
        for(MapInfo info : rc.senseNearbyMapInfos()) {
            if(info.getCheeseAmount() == 0) continue;
            
            if(rc.canPickUpCheese(info.getMapLocation())) {
                rc.pickUpCheese(info.getMapLocation());
            }
        }
    }

    public static void pullComms() throws GameActionException {
        Comms.pull();
        nearestRatKing = Utils.intToLoc(Comms.readRatkingLoc(0)); // TODO: if we decide to have more than one ratking, take the nearest
    }

    public static void tryExplore() throws GameActionException {
        if(target == null || target.equals(rc.getLocation())) {
            target = Explore.getExploreTarget();
        }

        rc.setIndicatorDot(target, 0, 255, 0);



        //BabyPathing.pathTo(target);

        // TODO: Replace this shit with actual pathfinding
        Direction dir = rc.getLocation().directionTo(target);
        for(int i = 8; i-- >= 0;) {
            if(rc.canMove(dir)) {
                rc.move(dir);
                rc.turn(dir);
                return;
            } else {
                dir = dir.rotateRight();
            }
        }
    }
}