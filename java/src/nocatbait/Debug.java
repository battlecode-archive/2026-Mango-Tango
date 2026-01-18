package nocatbait;
import battlecode.common.*;

public class Debug extends BaseRobot {

    public static final boolean autoResign = true;
    public static StringBuilder debugStr;
    private static int lastByteCode = 0;

    static void start() {
        lastByteCode = 0;
        debugStr = new StringBuilder();
    }

    static void flush() {
        debugStr.append(" t=" + Clock.getTimeLeft()/1000000000);
        rc.setIndicatorString(debugStr.toString());
        
        
        if(Clock.getBytecodeNum() > rc.getType().bytecodeLimit) {
            System.out.println("Robot at " + rc.getLocation().toString() + " exceeded bytecode limit!");
            rc.resign();
        }
        
        
        debugStr = new StringBuilder();
    }

    public static void addBytecodeMeasure(String s) {
        
        int tmp = Clock.getBytecodeNum();
        debugStr.append(s);
        debugStr.append(": ");
        debugStr.append(tmp - lastByteCode);
        lastByteCode = Clock.getBytecodeNum()+5; // +5 debugging bytecode
        
    }

    public static void addIndicatorString(String s) {
        
            debugStr.append(s);
            debugStr.append(", ");
        
    }

    public static void fail(String s) {
        
        throw new IllegalStateException(s);
        
    }

    // Assert is reserved keyword
    public static void assertThat(boolean cond, String s) {
        if(!cond) {
            fail(s);
        }
    }
}