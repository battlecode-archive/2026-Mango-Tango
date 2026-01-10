
package current;
import battlecode.common.*;

public class Globals extends BaseRobot {

    static double avgCheeseFlow = 0;
    static int lastTotalCheese = GameConstants.CHEESE_SPAWN_AMOUNT;

    public static double spendableCheese = 0;

    public static int minNumBabyRats = 0;
    public static int maxNumBabyRats = 0;

    public static void calculate() {
        int totalCheese = rc.getAllCheese();
        int cheeseChange = totalCheese - lastTotalCheese;
        lastTotalCheese = totalCheese;
        int globalCheese = rc.getGlobalCheese();

        // Calculate Exponential moving average
        final double ALPHA = Constants.EMA_ALPHA;
        avgCheeseFlow = ALPHA * cheeseChange
                    + (1 - ALPHA) * avgCheeseFlow;

        
        if(avgCheeseFlow < 0) spendableCheese = totalCheese + avgCheeseFlow * Constants.CHEESE_PENALTY_MULTIPLIER;
        else spendableCheese = totalCheese;


        int ratCost = rc.getCurrentRatCost();

        minNumBabyRats = 4*((ratCost-10)/10);
        maxNumBabyRats = minNumBabyRats+3;
        //Debug.debugStr.append("stability " + avgCheeseFlow);
    }
}