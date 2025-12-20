

package current;
import battlecode.common.*;

public class Soldier extends BaseRobot {

    public static MapLocation target;

    static public void init(RobotController rc) {
        BaseRobot.init(rc);
        Explore.initExploreDirection();
        
    }

    static public void loop() throws GameActionException {
        while (true) {
            // Empty function call still uses 1 bytecode
            
            Debug.start();
            

            VisionManager.updateVision();
            

Debug.addBytecodeMeasure("Update Vision");

            
            target = Explore.getExploreTarget();
            Pathing.pathTo(target);
            if(rc.senseMapInfo(rc.getLocation()).getPaint() == PaintType.EMPTY && rc.canAttack(rc.getLocation())) rc.attack(rc.getLocation(), false);
            

Debug.addBytecodeMeasure(" random ");


            
            Debug.flush();
            
            Clock.yield();
        }
    }
}