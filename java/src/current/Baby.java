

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
            
            
            tryAttackEnemyKing();
            tryAttackKitty();


            BabyVision.updateVision();
            

Debug.addBytecodeMeasure("Update Vision");

            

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
            

            //BabyVision.printWalls();

            Clock.yield();
        }
    }

    static public void tryAttackEnemyKing() throws GameActionException {
        for(RobotInfo r : rc.senseNearbyRobots(rc.getType().visionConeRadiusSquared, rc.getTeam().opponent())) {
            if(r.getType() == UnitType.RAT_KING) {
                target = r.location;
                if(rc.canTurn()) rc.turn(rc.getLocation().directionTo(target));
                MapLocation loc = rc.getLocation().add(rc.getLocation().directionTo(target));
                if(rc.canAttack(loc)) rc.attack(loc);
                BabyPathing.pathTo(target);
            }
        }
    }

    static public void tryAttackKitty() throws GameActionException {
        for(RobotInfo r : rc.senseNearbyRobots()) {
            if(r.getType() == UnitType.CAT) {
                Direction dir = rc.getLocation().directionTo(r.location);
                if(rc.canPlaceDirt(rc.getLocation().add(dir))) rc.placeDirt(rc.getLocation().add(dir));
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



        BabyPathing.pathTo(target);

       
    }
}