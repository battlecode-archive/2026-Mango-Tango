

package current;
import battlecode.common.*;

public class RobotPlayer {

    /*
        Entry point for every robot
        Branches into respective class
    */
    @SuppressWarnings("unused")
    public static void run(RobotController rc) throws GameActionException {
        
        switch (rc.getType()) {
            case RAT_KING:
                try {
            King.init(rc);
            King.loop();
        } catch (GameActionException e) {
            System.out.println("Exception = ");
            e.printStackTrace();
            
            rc.resign(); // We should always fix exceptions
            
        }
                break;
            case BABY_RAT:
                try {
            Baby.init(rc);
            Baby.loop();
        } catch (GameActionException e) {
            System.out.println("Exception = ");
            e.printStackTrace();
            
            rc.resign(); // We should always fix exceptions
            
        }
                break;
            default:
                Debug.fail("Running cat???");
        };
    }
}