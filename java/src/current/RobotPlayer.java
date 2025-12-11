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
        case SOLDIER: {
                try {
            Soldier.init(rc);
            Soldier.loop();
        } catch (GameActionException e) {
            System.out.println("Exception = ");
            e.printStackTrace();
            rc.resign(); // We should always fix exceptions
        }
            }
        
            default:
                try {
            Tower.init(rc);
            Tower.loop();
        } catch (GameActionException e) {
            System.out.println("Exception = ");
            e.printStackTrace();
            rc.resign(); // We should always fix exceptions
        }
        };

        
    }
}