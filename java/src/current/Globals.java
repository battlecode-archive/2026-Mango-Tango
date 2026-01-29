
package current;
import battlecode.common.*;

public class Globals extends BaseRobot {

    static double avgCheeseFlow = 0;
    static int lastTotalCheese = GameConstants.CHEESE_SPAWN_AMOUNT;

    public static double spendableCheese = 0;
    public static int totalCheese = rc.getAllCheese();
    public static int minNumBabyRats = 0;
    public static int maxNumBabyRats = 0;
    public static int ratBuildCost = GameConstants.BUILD_ROBOT_BASE_COST;
    public static int ratBuildCostBuffer = ratBuildCost * Constants.RAT_BUILD_BUFFER;
    
    public static boolean allowedToUpgrade = true;

    public static boolean allowedCatTrap = true; 
    public static int backStabRound = 0;

    public static boolean hungryForCats = true;

    public static void calculate() throws GameActionException {
        totalCheese = rc.getAllCheese();
        int cheeseChange = totalCheese - lastTotalCheese;
        lastTotalCheese = totalCheese;
        int globalCheese = rc.getGlobalCheese();

        // Calculate Exponential moving average
        final double ALPHA = Constants.EMA_ALPHA;
        avgCheeseFlow = ALPHA * cheeseChange
                    + (1 - ALPHA) * avgCheeseFlow;

        
        if (avgCheeseFlow < 0) spendableCheese = totalCheese + avgCheeseFlow * Constants.CHEESE_PENALTY_MULTIPLIER;
        else spendableCheese = totalCheese;

        //spendableCheese = totalCheese;

        spendableCheese -= Constants.CHEESE_BUFFER;

        if (totalCheese <= Constants.MIN_CHEESE_BUFFER) spendableCheese = 0;

        ratBuildCost = rc.getCurrentRatCost();
        ratBuildCostBuffer = ratBuildCost * Constants.RAT_BUILD_BUFFER;
        
        minNumBabyRats = GameConstants.NUM_ROBOTS_FOR_COST_INCREASE*((ratBuildCost-GameConstants.BUILD_ROBOT_BASE_COST)/GameConstants.BUILD_ROBOT_COST_INCREASE);
        maxNumBabyRats = minNumBabyRats + GameConstants.NUM_ROBOTS_FOR_COST_INCREASE-1;
        //Debug.debugStr.append("stability " + avgCheeseFlow);

        allowedToUpgrade = minNumBabyRats >= 7 && ((roundNum <= GameConstants.RAT_KING_CUTOFF_ROUND) || (numAliveKings < GameConstants.MAX_NUMBER_OF_RAT_KINGS_AFTER_CUTOFF)) && (totalCheese-Constants.MIN_CHEESE_BUFFER) >= GameConstants.RAT_KING_UPGRADE_CHEESE_COST;

        if (backStabRound == 0 && !rc.isCooperation()) backStabRound = roundNum;

        allowedCatTrap = rc.isCooperation() || (backStabRound <= GameConstants.CAT_TRAP_ROUNDS_AFTER_BACKSTAB && rc.getBackstabbingTeam() == opponent);

        // Attack cats if we are in cooperation, or round >= 1200 or we are close to king
        hungryForCats = (rc.isCooperation() || maxNumBabyRats > 16 || rc.getLocation().isWithinDistanceSquared(nearestRatKing, 30));
    }
}