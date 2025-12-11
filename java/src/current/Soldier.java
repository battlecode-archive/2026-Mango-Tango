package current;
import battlecode.common.*;

public class Soldier {

    static RobotController rc;
    static int H, W;
    static int roundNum;

    static public void init(RobotController rc) {
        Soldier.rc = rc;
        H = rc.getMapHeight(); W = rc.getMapWidth();
        roundNum = rc.getRoundNum();
    }

    static public void loop() throws GameActionException {
        while (true) {
            
            Clock.yield();
        }
    }
}