
package newmicro;
import battlecode.common.*;

public class Constants {
    public static final int CHEESE_RETURN_THRESHOLD = 20;
    public static final int FORGET_CAT_AFTER_ROUND = 10;
    public static final int FORGET_ENEMY_AFTER_ROUND = 3;
    public static final int BUILD_KING_ROUND = 1950;
    public static final int NUKE_KING_ALIVE_ROUND = 100; // Number of rounds of being alive before allowing suicide
    public static final int UPGRADE_ROUND_EXPIRATION = 9;

    public static final boolean USE_TRAPS = true;
    public static final boolean USE_CAT_TRAPS = true;
    public static final int PLACE_TRAP_DISTANCE_SQ = 8;
    public static final int BABY_BUILD_TRAP_DIST = 2;

    public static final double EMA_ALPHA = 0.05;
    public static final double CHEESE_PENALTY_MULTIPLIER = 10.0;
    public static final int CHEESE_BUFFER = 200;
    public static final int MIN_CHEESE_BUFFER = 50;
    public static final int RAT_BUILD_BUFFER = 20;

    public static final int DEFEND_RUSH_DISTANCE = 100;
    public static final int ONE_SHOT_THRESHOLD = TrapType.RAT_TRAP.buildCost; // 3->9
    public static final int SPONSOR_ATTACK_DURING_STABILITY = 5; // ceil(sqrt(5))=3
    public static final int MAX_EXTRA_DAMAGE = (int)Math.sqrt(SPONSOR_ATTACK_DURING_STABILITY);

    public static final int MICRO_MIN_BYTECODE_REMAINING = 4500;
    
    public static final int NEW_RAT_KING_HEALTH = 200;
    public static final int NEW_RAT_KING_DISTANCE = 20;
    public static final int RAT_KING_PICKUP_CHEESE_THRESHOLD = 1000;
    public static final boolean RAT_KING_ESCORT = false; // Only allows move if we have allies in front. Idea is that they clear mine fields
    public static final int SERVICE_RADIUS_SQ = 10;
    public static final int NUM_BABY_RAT_TARGET = 16;
    public static final int NUM_BABY_RAT_LOW_TARGET = 12;
    public static final int UPGRADE_AT_CHEESE_COUNT = 100;

    public static final int CAT_BFS_PENALTY = 2;
    public static final boolean BAIT_CAT = false;

    public static final String ONE_HUNDRED_LEN_STRING = "\0\0\0\0\0\0\0\0\0\0\0\0\0\0\0\0\0\0\0\0\0\0\0\0\0\0\0\0\0\0\0\0\0\0\0\0\0\0\0\0\0\0\0\0\0\0\0\0\0\0\0\0\0\0\0\0\0\0\0\0\0\0\0\0\0\0\0\0\0\0\0\0\0\0\0\0\0\0\0\0\0\0\0\0\0\0\0\0\0\0\0\0\0\0\0\0\0\0\0\0";
    public static final String SIX_HUNDRED_LEN_STRING = ONE_HUNDRED_LEN_STRING + ONE_HUNDRED_LEN_STRING + ONE_HUNDRED_LEN_STRING + ONE_HUNDRED_LEN_STRING + ONE_HUNDRED_LEN_STRING + ONE_HUNDRED_LEN_STRING;
    // maplen string is 4200 len
    public static final String STRING_LEN_4200 = SIX_HUNDRED_LEN_STRING + SIX_HUNDRED_LEN_STRING + SIX_HUNDRED_LEN_STRING + SIX_HUNDRED_LEN_STRING + SIX_HUNDRED_LEN_STRING + SIX_HUNDRED_LEN_STRING + SIX_HUNDRED_LEN_STRING;

}