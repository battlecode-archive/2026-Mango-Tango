package current;
import battlecode.common.*;

public class BaseRobot {

    static RobotController rc;
    static int H, W;
    static int roundNum;

    static public void init(RobotController rc) {
        BaseRobot.rc = rc;
        H = rc.getMapHeight(); W = rc.getMapWidth();
        roundNum = rc.getRoundNum();
        FastMath.init();
    }
}