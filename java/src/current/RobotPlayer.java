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
            Soldier.run();
        } catch (GameActionException e) {
            System.out.println("Exception = ");
            e.printStackTrace();
            rc.resign(); // We should always fix exceptions
        }
                }
            case MOPPER: {
                    try {
            Mopper.init(rc);
            Mopper.run();
        } catch (GameActionException e) {
            System.out.println("Exception = ");
            e.printStackTrace();
            rc.resign(); // We should always fix exceptions
        }
                }
            case SPLASHER: {
                    try {
            Splasher.init(rc);
            Splasher.run();
        } catch (GameActionException e) {
            System.out.println("Exception = ");
            e.printStackTrace();
            rc.resign(); // We should always fix exceptions
        }
                }
            
            default:
                try {
            Tower.init(rc);
            Tower.run();
        } catch (GameActionException e) {
            System.out.println("Exception = ");
            e.printStackTrace();
            rc.resign(); // We should always fix exceptions
        }
        };

        
    }
}