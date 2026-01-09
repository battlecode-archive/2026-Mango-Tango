

package current;
import battlecode.common.*;

public class CatManager extends BaseRobot {

    

    public static RobotInfo nearestCat;
    public static MapLocation nearestPart;


    static final String[] catTable = {
    "000011000000011100000011110000011111000011111000011111000011110000011100000011000",
    "000000000000000000000000110000001111000011111000111111001111110001111100000111000",
    "000000000000000000000000000000000000111111111111111111011111110001111100000111000",
    "000000000000000000011000000111100000111110000111111000011111100001111100000111000",
    "000110000001110000011110000111110000111110000111110000011110000001110000000110000",
    "000111000001111100011111100111111000111110000111100000011000000000000000000000000",
    "000111000001111100011111110111111111111111111000000000000000000000000000000000000",
    "000111000001111100001111110000111111000011111000001111000000110000000000000000000",
    
    };

    public static void update() throws GameActionException {
        int nearestDist = 99999;
        for(RobotInfo r : cats) {
            if(r.getType() == UnitType.CAT) {
                int d = rc.getLocation().distanceSquaredTo(r.getLocation());
                if(d < nearestDist) {
                    nearestCat = r;
                    nearestDist = d;
                }
            }
        }
        if(nearestCat != null) {
            
            rc.setIndicatorDot(nearestCat.getLocation(), 255, 255, 0);
            

            nearestPart = getNearestCatPart(nearestCat.getLocation(), rc.getLocation());
        }
    }


    // TODO: This function should probably not be here
    public static void tryBlockCat() throws GameActionException {
        if(nearestPart == null) return;
        
        if(canCatSee(Utils.getNearestKingPart(rc.getLocation(), nearestPart))) {
            // TODO: add nearby also
            MapLocation loc = nearestPart.add(nearestPart.directionTo(rc.getLocation()));
            if(rc.canPlaceDirt(loc)) rc.placeDirt(loc);
            if(rc.canPlaceCatTrap(loc)) rc.placeCatTrap(loc);
        }
    }

    public static void tryAttackKitty() throws GameActionException {
        if(nearestPart == null) return;
        if(rc.getLocation().isAdjacentTo(nearestPart)) {
            if(rc.canAttack(nearestPart)) rc.attack(nearestPart);
        }
    }

    public static MapLocation getNearestCatPart(MapLocation cat, MapLocation other) throws GameActionException {
        return new MapLocation(Math.min(cat.x + 1, Math.max(cat.x, other.x)), 
        Math.min(cat.y + 1, Math.max(cat.y, other.y)));
    }

    public static boolean canCatSee(RobotInfo cat, MapLocation loc) {
        //rc.setIndicatorDot(loc, 0, 0, 255);
        //rc.setIndicatorDot(nearestPart, 0, 0, 255);
        int dx = loc.x - cat.getLocation().x;
        int dy = loc.y - cat.getLocation().y;
        if(-4 > dx || dx > 4
            || -4 > dy || dy > 4) return false;

        return catTable[cat.getDirection().ordinal()].charAt((dx + 4 ) * 9 + (dy + 4)) == '1';
    }

    public static boolean canCatSee(MapLocation loc) {
        if(nearestCat == null) return false;
        return canCatSee(nearestCat, loc);
    }

}