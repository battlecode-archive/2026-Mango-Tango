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

    public static MapLocation nearestCorner(MapLocation loc) {
        return new MapLocation(
            (loc.x < mapW / 2) ? 0 : mapW - 1,
            (loc.y < mapH / 2) ? 0 : mapH - 1
        );
    }

    /*
        Takes in the bottom left corner of a cat and
        returns an attackable square of a cat
    */
    public static MapLocation getAttackableCatPart(MapLocation cat) {

        if (rc.canAttack(cat)) return cat;
        cat = cat.translate(0,1);
        if (rc.canAttack(cat)) return cat;
        cat = cat.translate(1, 0);
        if (rc.canAttack(cat)) return cat;
        cat = cat.translate(0, -1);
        if (rc.canAttack(cat)) return cat;

        return null;
    }

    /*
        Returns the part of the king which is the closest 
    */
    public static MapLocation getNearestKingPart(MapLocation king) {
        return new MapLocation(Math.min(king.x + 1, Math.max(king.x-1, rc.getLocation().x)), 
        Math.min(king.y + 1, Math.max(king.y-1, rc.getLocation().y)));
    }

    /*
        Returns a senseable corner of the king
        Used for finding attackable part 
    */
    public static MapLocation getAttackableKingPart(MapLocation king) {

        MapLocation loc;
        loc = king.translate(1, 1);
        if (rc.canAttack(loc)) return loc;
        loc = king.translate(1, -1);
        if (rc.canAttack(loc)) return loc;
        loc = king.translate(-1, 1);
        if (rc.canAttack(loc)) return loc;
        loc = king.translate(-1, -1);
        if (rc.canAttack(loc)) return loc;

        return null;
    }

    public static MapLocation getNearestKingPart(MapLocation king, MapLocation other) {
        return new MapLocation(Math.min(king.x + 1, Math.max(king.x-1, other.x)), 
        Math.min(king.y + 1, Math.max(king.y-1, other.y)));
    }

    static final String[] babyTable = {
    "000000000000000010000000111000001111000011111000001111000000111000000010000000000",
    "000000000000000000000000000000000000000011111000011111000011111000011110000011100",
    "000000000000000000000000000000000000000010000000111000001111100011111110001111100",
    "000000000000000000000000000000000000111110000111110000111110000011110000001110000",
    "000000000010000000111000000111100000111110000111100000111000000010000000000000000",
    "001110000011110000111110000111110000111110000000000000000000000000000000000000000",
    "001111100011111110001111100000111000000010000000000000000000000000000000000000000",
    "000011100000011110000011111000011111000011111000000000000000000000000000000000000",
    
    "001111100011111110111111111111111111111111111111111111111111111011111110001111100"
    };


    // Checks whole circle on dir = CENTER
    public static boolean canBabySee(MapLocation baby, Direction dir, MapLocation loc) {
        //rc.setIndicatorDot(loc, 0, 0, 255);
        //rc.setIndicatorDot(nearestPart, 0, 0, 255);
        int dx = loc.x - baby.x;
        int dy = loc.y - baby.x;
        if(-4 > dx || dx > 4
            || -4 > dy || dy > 4) return false;

        return babyTable[dir.ordinal()].charAt((dx + 4 ) * 9 + (dy + 4)) == '1';
    }

    // Checks whole circle on dir = CENTER
    public static boolean canBabySee(MapLocation baby, Direction dir, int x, int y) {
        //rc.setIndicatorDot(loc, 0, 0, 255);
        //rc.setIndicatorDot(nearestPart, 0, 0, 255);
        int dx = x - baby.x;
        int dy = y - baby.x;
        if(-4 > dx || dx > 4
            || -4 > dy || dy > 4) return false;

        return babyTable[dir.ordinal()].charAt((dx + 4 ) * 9 + (dy + 4)) == '1';
    }
}