
package current;
import battlecode.common.*;

public class Globals extends BaseRobot {

    static double avgCheeseFlow = 0;
    static int lastTotalCheese = GameConstants.CHEESE_SPAWN_AMOUNT;

    public static double spendableCheese = 0;

    public static int minNumBabyRats = 0;
    public static int maxNumBabyRats = 0;
    public static int ratBuildCost = GameConstants.BUILD_ROBOT_BASE_COST;

    public static boolean ratTrapLimitReached = false;

    public static void calculate() {
        int totalCheese = rc.getAllCheese();
        int cheeseChange = totalCheese - lastTotalCheese;
        lastTotalCheese = totalCheese;
        int globalCheese = rc.getGlobalCheese();

        // Calculate Exponential moving average
        final double ALPHA = Constants.EMA_ALPHA;
        avgCheeseFlow = ALPHA * cheeseChange
                    + (1 - ALPHA) * avgCheeseFlow;

        
        if (avgCheeseFlow < 0) spendableCheese = totalCheese + avgCheeseFlow * Constants.CHEESE_PENALTY_MULTIPLIER;
        else spendableCheese = totalCheese;

        spendableCheese -= Constants.CHEESE_BUFFER;

        ratBuildCost = rc.getCurrentRatCost();

        
        minNumBabyRats = GameConstants.NUM_ROBOTS_FOR_COST_INCREASE*((ratBuildCost-GameConstants.BUILD_ROBOT_BASE_COST)/GameConstants.BUILD_ROBOT_COST_INCREASE);
        maxNumBabyRats = minNumBabyRats + GameConstants.NUM_ROBOTS_FOR_COST_INCREASE-1;
        //Debug.debugStr.append("stability " + avgCheeseFlow);

        /*
            We test for the rat trap limit
        */

        

        // Checks 8 different locations
        ratTrapLimitReached = false;
        int canNotPlaceCount = 0;
        int maybePlaceCount = 0;
        trapTestLoop:
            if (rc.getType() == UnitType.RAT_KING) {
                
            } else {
                
            }

        // There is still a chance this gives a false positive if there are enemy traps at those locs
        if (maybePlaceCount > 0 && canNotPlaceCount == maybePlaceCount) {
            ratTrapLimitReached = true;
            System.out.println("rat Trap limit reached!");
        } else {
            ratTrapLimitReached = false;
        }
    }
}