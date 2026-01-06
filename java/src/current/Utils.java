package current;
import battlecode.common.*;

public class Utils extends BaseRobot {

    public static final Direction[] moveableDirections = { Direction.NORTH, Direction.NORTHEAST, Direction.EAST, Direction.SOUTHEAST, Direction.SOUTH, Direction.SOUTHWEST, Direction.WEST, Direction.NORTHWEST };

    static MapLocation intToLoc(int val) {
        if (val == 0) {
            return null;
        }
        val -= 1;
        return new MapLocation(val / 64, val % 64);
    }

    static int locToInt(MapLocation loc) {
        if (loc == null)
            return 0;
        return loc.x * 64 + loc.y + 1;
    }
}