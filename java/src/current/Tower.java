package current;
import battlecode.common.*;

public class Tower extends BaseRobot {


    static public void init(RobotController rc) {
        BaseRobot.init(rc);
    }

    static public void loop() throws GameActionException {
        while (true) {
            Direction dir = Direction.values()[FastMath.rand8()];
            if(rc.canBuildRobot(UnitType.SOLDIER, rc.getLocation().add(dir))) {
                rc.buildRobot(UnitType.SOLDIER, rc.getLocation().add(dir));
            }
            Clock.yield();
        }
    }
}