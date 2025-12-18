package current;
import battlecode.common.*;

public class Tower extends BaseRobot {

    static public void init(RobotController rc) {
        BaseRobot.init(rc);
    }

    static public void loop() throws GameActionException {
        while (true) {
            if(rc.canBuildRobot(RobotType.SOLDIER, rc.getLocation().add(1,0))) {
                rc.buildRobot(RobotType.SOLDIER, rc.getLocation().add(1,0));
            }
            Clock.yield();
        }
    }
}