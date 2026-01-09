
package current;
import battlecode.common.*;

public class Globals extends BaseRobot {

    static double avgCheeseFlow = 0;
    static int lastTotalCheese = GameConstants.CHEESE_SPAWN_AMOUNT;

    public static double spendableCheese = 0;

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

        Debug.debugStr.append("stability " + avgCheeseFlow);
    }
}