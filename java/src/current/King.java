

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

            VisionManager.updateVision();
            

Debug.addBytecodeMeasure("Update Vision");

            
            VisionManager.countAdjacentDirt();
            

Debug.addBytecodeMeasure("Adjacent Dirt");


            target = Explore.getExploreTarget();
            KingPathing.pathTo(target);

            trySpawn();


            Comms.writeRatkingLoc(0, Utils.locToInt(rc.getLocation()));
            Comms.push();

            
            Debug.flush();
            

            Clock.yield();
        }
    }

    static public void trySpawn() throws GameActionException {
        // TODO: Obviously not a good way of spawning, maybe VisionManager can help
        MapInfo[] infos = rc.senseNearbyMapInfos();
        MapLocation loc = infos[FastMath.rand256() % infos.length].getMapLocation();
        if(rc.canBuildRobot(loc)) rc.buildRobot(loc);
    }
}