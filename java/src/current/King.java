

package current;
import battlecode.common.*;

public class King extends BaseRobot {

    
    public static int ratkingID;

    static public void init(RobotController rc) {
        BaseRobot.init(rc);
        if(rc.getRoundNum() == 0) ratkingID = 0;
    }

    static public void loop() throws GameActionException {
        while (true) {
            
            Debug.start();
            
            
            Comms.pull();
            PapaVision.updateVision();
            

Debug.addBytecodeMeasure("Update Vision");

            PapaVision.computeDists();
            

Debug.addBytecodeMeasure("BFS");

            
            PapaVision.countAdjacentDirt();
            

Debug.addBytecodeMeasure("Adjacent Dirt");


            run();
            CatManager.update();
            CatManager.tryBlockCat();

            tryDigDirt();


    
            tryExplore();

            trySpawn();


            Comms.writeRatkingLoc(0, Utils.locToInt(rc.getLocation()));
            Comms.push();

            
            Debug.flush();
            


            //PapaVision.printWalls();
            Clock.yield();
        }
    }

    static public void trySpawn() throws GameActionException {
        if(rc.getAllCheese() < 100 || !rc.isActionReady()) return;

        int allys = rc.senseNearbyRobots(UnitType.RAT_KING.visionConeRadiusSquared, team).length;
        if(allys > 4) return;

        // TODO: Obviously not a good way of spawning, maybe VisionManager can help
        MapLocation bestLoc = null;
        int bestScore = 100000;
        for(MapInfo mi : rc.senseNearbyMapInfos(GameConstants.BUILD_ROBOT_RADIUS_SQUARED)) {
            if(mi.isPassable()) {
                if(rc.canBuildRat(mi.getMapLocation())) {
                    // TODO: rc.turn() here. The spawned rat will start with same direction as king
                    rc.buildRat(mi.getMapLocation());
                    return;
                }
            }
        }
    }

    static public void tryDigDirt() throws GameActionException {
        if(rc.getAllCheese() < 50 || rc.getDirt() > 5) return;
        for(MapInfo mi : rc.senseNearbyMapInfos()) {
            if(rc.canRemoveDirt(mi.getMapLocation())) rc.removeDirt(mi.getMapLocation());
        }
    }
}