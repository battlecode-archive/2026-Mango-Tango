

package current;
import battlecode.common.*;

public class King extends BaseRobot {

    public static MapLocation target;
    public static int ratkingID;

    static public void init(RobotController rc) {
        BaseRobot.init(rc);
        Explore.initExploreDirection();
        if(rc.getRoundNum() == 0) ratkingID = 0;
    }

    static public void loop() throws GameActionException {
        while (true) {
            
            Debug.start();
            
            
            Comms.pull();

            tryAttackKitty();

            PapaVision.updateVision();
            

Debug.addBytecodeMeasure("Update Vision");

            
            PapaVision.countAdjacentDirt();
            

Debug.addBytecodeMeasure("Adjacent Dirt");


            target = Explore.getExploreTarget();
            PapaPathing.pathTo(target);

            trySpawn();


            Comms.writeRatkingLoc(0, Utils.locToInt(rc.getLocation()));
            Comms.push();

            
            Debug.flush();
            


            //PapaVision.printWalls();
            Clock.yield();
        }
    }

    static public void trySpawn() throws GameActionException {
        if(rc.getAllCheese() < 100) return;

        // TODO: Obviously not a good way of spawning, maybe VisionManager can help
        MapInfo[] infos = rc.senseNearbyMapInfos();
        MapLocation loc = infos[FastMath.rand256() % infos.length].getMapLocation();
        //PapaVision.printWalls();
        rc.setIndicatorDot(loc, 0, PapaVision.isSeenWall(loc) ? 255 : 0, PapaVision.isSeenWall(loc) ? 255 : 100);
        if(rc.canBuildRat(loc)) rc.buildRat(loc);
    }

    static public void tryAttackKitty() throws GameActionException {
        for(RobotInfo r : rc.senseNearbyRobots()) {
            if(r.getType() == UnitType.CAT) {
                if(rc.canAttack(r.location, 5)) rc.attack(r.location, 5);
            }
        }
    }
}