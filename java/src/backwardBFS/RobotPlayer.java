

package backwardBFS;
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
                    King.initBot(rc);
                    King.loop();
                    break;
                case BABY_RAT:
                    Baby.initBot(rc);
                    Baby.loop();
                    break;
                default:
                    Debug.fail("Running cat???");
            };
            System.out.println("Upgrading!");
            King.initBot(rc);
            King.loop();
        } catch (GameActionException e) {
            System.out.println("Exception = ");
            e.printStackTrace();
            
            rc.resign(); // We should always fix exceptions
            return;
            
        }
    }
}