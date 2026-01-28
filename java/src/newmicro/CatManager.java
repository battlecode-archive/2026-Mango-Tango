

package newmicro;
import battlecode.common.*;

public class CatManager extends BaseRobot {

    

    public static int roundSeen = 0;
    public static RobotInfo nearestCat;
    public static MapLocation nearestCatPart;
    public static FastLocIDSet nearCats = new FastLocIDSet();
    public static RobotInfo[] catLocations = new RobotInfo[0];

/*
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
*/


    /*public static void update() throws GameActionException {
        cats = rc.senseNearbyRobots(-1, Team.NEUTRAL);

        MapLocation myLoc = rc.getLocation();

        boolean shouldUpdateCats = false;
        int bestDist = 9999;
        for(RobotInfo cat : catLocations) {
            if(rc.canSenseLocation(cat.getLocation())) { // We might lose track of enemyking here if it walked one step
                nearCats.remove(cat.getLocation());
                shouldUpdateCats = true;
            }
            int d = myLoc.distanceSquaredTo(cat.getLocation());
            if(d > 0 && d < bestDist) {
                nearestCat = cat;
                bestDist = d;
                roundSeen = roundNum;
            }
        }

        for(int i = 0; i < nearCats.keys.length(); i += 5) {
            MapLocation loc = new MapLocation((int)nearCats.keys.charAt(i+2), (int)nearCats.keys.charAt(i+3));
            int round = (int)(nearCats.keys.charAt(i+4)-0x100);
            // We remove so that if there is one at that location it will be added
            int d = myLoc.distanceSquaredTo(loc);
            if(rc.canSenseLocation(loc)) {
                nearCats.remove(loc);
                shouldUpdateCats = true;
            }
            int d = myLoc.distanceSquaredTo(loc);
            if(d > 0 && d < bestDist) {
                nearestCat = r;
                
                nearestDist = d;
            }
        }

        

        if(nearestCat != null) {
        
            
            rc.setIndicatorDot(nearestCat.getLocation(), 255, 255, 0);
            

            nearestCatPart = getNearestCatPart(nearestCat.getLocation(), rc.getLocation());
        }

        
        if((nearestCatPart != null || nearestCat != null) && roundNum - roundSeen > Constants.FORGET_CAT_AFTER_ROUND) {
            nearestCat = null;
            nearestCatPart = null;
        } 

        if (shouldUpdateCats) {
            catLocations = nearCats.getLocations();
        }
    }*/

    public static void update() throws GameActionException {
        // Reset cat pos if we can see it
        if (nearestCat != null && rc.canSenseLocation(nearestCat.getLocation())) {
            nearestCat = null;
            nearestCatPart = null;
        }

        cats = rc.senseNearbyRobots(-1, Team.NEUTRAL);
        int nearestDist = 99999;
        for(RobotInfo r : cats) {
            if(r.getType() == UnitType.CAT) {
                int d = rc.getLocation().distanceSquaredTo(r.getLocation());
                if(d < nearestDist) {
                    nearestCat = r;
                    roundSeen = roundNum;
                    nearestDist = d;
                }
            }
        }
        if(nearestCat != null) {
            
            
            rc.setIndicatorDot(nearestCat.getLocation(), 255, 255, 0);
            

            nearestCatPart = getNearestCatPart(nearestCat.getLocation(), rc.getLocation());
        }

        
        if((nearestCatPart != null || nearestCat != null) && (roundNum - roundSeen > Constants.FORGET_CAT_AFTER_ROUND)) {
            nearestCat = null;
            nearestCatPart = null;
        } 
    }



    public static void tryAttackKitty() throws GameActionException {
        if(!rc.isActionReady()) return;
        if (!rc.isMovementReady() || !rc.canTurn()) { // Update if we moved
            cats = rc.senseNearbyRobots(-1, Team.NEUTRAL);
        }

        for(RobotInfo r : cats) {
            if(r.getType() == UnitType.CAT) {
                MapLocation atkPart = r.getLocation();
                if (rc.canAttack(atkPart)) {
                    rc.attack(atkPart);
                    return;
                }
                atkPart = atkPart.translate(0,1);
                if (rc.canAttack(atkPart)) {
                    rc.attack(atkPart);
                    return;
                }
                atkPart = atkPart.translate(1, 0);
                if (rc.canAttack(atkPart)) {
                    rc.attack(atkPart);
                    return;
                }
                atkPart = atkPart.translate(0, -1);
                if (rc.canAttack(atkPart)) {
                    rc.attack(atkPart);
                    return;
                }
            }
        }

        
    }

    public static MapLocation getNearestCatPart(MapLocation cat, MapLocation other) {
        return new MapLocation(Math.min(cat.x + 1, Math.max(cat.x, other.x)), 
        Math.min(cat.y + 1, Math.max(cat.y, other.y)));
    }

    public static boolean canCatSee(RobotInfo cat, MapLocation loc) {
        return cat.getLocation().isWithinDistanceSquared(loc, UnitType.CAT.visionConeRadiusSquared, cat.getDirection(), 180);
        /*//rc.setIndicatorDot(loc, 0, 0, 255);
        //rc.setIndicatorDot(nearestPart, 0, 0, 255);
        int dx = loc.x - cat.getLocation().x;
        int dy = loc.y - cat.getLocation().y;
        if(-4 > dx || dx > 4
            || -4 > dy || dy > 4) return false;

        return catTable[cat.getDirection().ordinal()].charAt((dx + 4 ) * 9 + (dy + 4)) == '1';
        */
    }

    public static boolean canCatSee(MapLocation loc) {
        if(nearestCat == null) return false;
        return canCatSee(nearestCat, loc);
    }

}