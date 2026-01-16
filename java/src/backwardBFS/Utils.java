package backwardBFS;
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

    public static boolean isNearMapEdge(MapLocation loc, int dist) {
        return loc.x < dist
            || loc.y < dist
            || loc.x >= mapW - dist
            || loc.y >= mapH - dist;
    }

    /*
        Takes in the bottom left corner of a cat and
        returns an attackable square of a cat
    */
    public static MapLocation getAttackableCatPart(MapLocation cat) {
        if(!rc.isActionReady()) return null;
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


    

    static final String[] babyCenterTable = {
    "000000000000000000000000000000000010000000110000000010000000000000000000000000000",
    "000000000000000000000000000000000000000000000000001110000001100000001000000000000",
    "000000000000000000000000000000000000000000000000000000000010000000111000000000000",
    "000000000000000000000000000000000000000000000011100000001100000000100000000000000",
    "000000000000000000000000000010000000011000000010000000000000000000000000000000000",
    "000000000000100000001100000011100000000000000000000000000000000000000000000000000",
    "000000000000111000000010000000000000000000000000000000000000000000000000000000000",
    "000000000000001000000001100000001110000000000000000000000000000000000000000000000",
    
    };

    // Checks if locations are inside the center of baby vision
    public static boolean inCenterBabyVision(MapLocation baby, Direction dir, MapLocation loc) {
        int dx = loc.x - baby.x;
        int dy = loc.y - baby.y;

        if(-4 > dx || dx > 4

            || -4 > dy || dy > 4) return false;
        return babyCenterTable[dir.ordinal()].charAt((dx + 4 ) * 9 + (dy + 4)) == '1';
    }

    // Checks whole circle on dir = CENTER https://github.com/battlecode/battlecode26/blob/f399f52d83a8056ea40b630658f5bd3936c013e0/engine/src/main/battlecode/common/MapLocation.java#L138
    public static boolean canBabySee(MapLocation baby, Direction dir, MapLocation loc) {
        return baby.isWithinDistanceSquared(loc, UnitType.BABY_RAT.visionConeRadiusSquared, dir, 90);
    }

}