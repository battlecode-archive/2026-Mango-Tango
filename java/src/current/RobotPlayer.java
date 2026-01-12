

package current;
import battlecode.common.*;

public class RobotPlayer {

    /*
        Entry point for every robot
        Branches into respective class
    */
    @SuppressWarnings("unused")
    public static void run(RobotController rc) throws GameActionException {

        try {
            switch (rc.getType()) {
                case RAT_KING:
                    King.init(rc);
                    King.loop();
                    break;
                case BABY_RAT:
                    Baby.init(rc);
                    Baby.loop();
                    break;
                default:
                    Debug.fail("Running cat???");
            };
            King.init(rc);
            King.loop();
        } catch (GameActionException e) {
            System.out.println("Exception = ");
            e.printStackTrace();
            
            rc.resign(); // We should always fix exceptions
            return;
            
        }
    }
}