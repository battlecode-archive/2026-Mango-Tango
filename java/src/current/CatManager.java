

package current;
import battlecode.common.*;

public class CatManager extends BaseRobot {

    

    public static RobotInfo nearestCat;
    public static MapLocation nearestPart;


    // TODO: convert this to a string as string allocation only takes 1 bytecode
    static final boolean[][] catTable = {
    
        {false,false,false,false,false,true,true,true,false,false,false,
        false,false,false,false,false,true,true,true,true,false,false,
        false,false,false,false,false,true,true,true,true,true,false,
        false,false,false,false,false,true,true,true,true,true,true,
        false,false,false,false,false,true,true,true,true,true,true,
        false,false,false,false,false,true,true,true,true,true,true,
        false,false,false,false,false,true,true,true,true,true,true,
        false,false,false,false,false,true,true,true,true,true,true,
        false,false,false,false,false,true,true,true,true,true,false,
        false,false,false,false,false,true,true,true,true,false,false,
        false,false,false,false,false,true,true,true,false,false,false,
        
        },
    
        {false,false,false,false,false,false,false,false,false,false,false,
        false,false,false,false,false,false,false,false,false,false,false,
        false,false,false,false,false,false,false,false,true,true,false,
        false,false,false,false,false,false,false,true,true,true,true,
        false,false,false,false,false,false,true,true,true,true,true,
        false,false,false,false,false,true,true,true,true,true,true,
        false,false,false,false,true,true,true,true,true,true,true,
        false,false,false,true,true,true,true,true,true,true,true,
        false,false,true,true,true,true,true,true,true,true,false,
        false,false,true,true,true,true,true,true,true,false,false,
        false,false,false,true,true,true,true,true,false,false,false,
        
        },
    
        {false,false,false,false,false,false,false,false,false,false,false,
        false,false,false,false,false,false,false,false,false,false,false,
        false,false,false,false,false,false,false,false,false,false,false,
        false,false,false,false,false,false,false,false,false,false,false,
        false,false,false,false,false,false,false,false,false,false,false,
        true,true,true,true,true,true,true,true,true,true,true,
        true,true,true,true,true,true,true,true,true,true,true,
        true,true,true,true,true,true,true,true,true,true,true,
        false,true,true,true,true,true,true,true,true,true,false,
        false,false,true,true,true,true,true,true,true,false,false,
        false,false,false,true,true,true,true,true,false,false,false,
        
        },
    
        {false,false,false,false,false,false,false,false,false,false,false,
        false,false,false,false,false,false,false,false,false,false,false,
        false,true,true,false,false,false,false,false,false,false,false,
        true,true,true,true,false,false,false,false,false,false,false,
        true,true,true,true,true,false,false,false,false,false,false,
        true,true,true,true,true,true,false,false,false,false,false,
        true,true,true,true,true,true,true,false,false,false,false,
        true,true,true,true,true,true,true,true,false,false,false,
        false,true,true,true,true,true,true,true,true,false,false,
        false,false,true,true,true,true,true,true,true,false,false,
        false,false,false,true,true,true,true,true,false,false,false,
        
        },
    
        {false,false,false,true,true,true,false,false,false,false,false,
        false,false,true,true,true,true,false,false,false,false,false,
        false,true,true,true,true,true,false,false,false,false,false,
        true,true,true,true,true,true,false,false,false,false,false,
        true,true,true,true,true,true,false,false,false,false,false,
        true,true,true,true,true,true,false,false,false,false,false,
        true,true,true,true,true,true,false,false,false,false,false,
        true,true,true,true,true,true,false,false,false,false,false,
        false,true,true,true,true,true,false,false,false,false,false,
        false,false,true,true,true,true,false,false,false,false,false,
        false,false,false,true,true,true,false,false,false,false,false,
        
        },
    
        {false,false,false,true,true,true,true,true,false,false,false,
        false,false,true,true,true,true,true,true,true,false,false,
        false,true,true,true,true,true,true,true,true,false,false,
        true,true,true,true,true,true,true,true,false,false,false,
        true,true,true,true,true,true,true,false,false,false,false,
        true,true,true,true,true,false,false,false,false,false,false,
        true,true,true,true,true,false,false,false,false,false,false,
        true,true,true,true,false,false,false,false,false,false,false,
        false,true,true,false,false,false,false,false,false,false,false,
        false,false,false,false,false,false,false,false,false,false,false,
        false,false,false,false,false,false,false,false,false,false,false,
        
        },
    
        {false,false,false,true,true,true,true,true,false,false,false,
        false,false,true,true,true,true,true,true,true,false,false,
        false,true,true,true,true,true,true,true,true,true,false,
        true,true,true,true,true,true,true,true,true,true,true,
        true,true,true,true,true,true,true,true,true,true,true,
        true,true,true,true,true,false,true,true,true,true,true,
        false,false,false,false,false,false,false,false,false,false,false,
        false,false,false,false,false,false,false,false,false,false,false,
        false,false,false,false,false,false,false,false,false,false,false,
        false,false,false,false,false,false,false,false,false,false,false,
        false,false,false,false,false,false,false,false,false,false,false,
        
        },
    
        {false,false,false,true,true,true,true,true,false,false,false,
        false,false,true,true,true,true,true,true,true,false,false,
        false,false,true,true,true,true,true,true,true,true,false,
        false,false,false,true,true,true,true,true,true,true,true,
        false,false,false,false,true,true,true,true,true,true,true,
        false,false,false,false,false,false,true,true,true,true,true,
        false,false,false,false,false,false,true,true,true,true,true,
        false,false,false,false,false,false,false,true,true,true,true,
        false,false,false,false,false,false,false,false,true,true,false,
        false,false,false,false,false,false,false,false,false,false,false,
        false,false,false,false,false,false,false,false,false,false,false,
        
        },
    
    };

    public static void update() throws GameActionException {
        int nearestDist = 99999;
        for(RobotInfo r : rc.senseNearbyRobots(rc.getType().visionConeRadiusSquared, Team.NEUTRAL)) {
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


    public static boolean canCatSee(MapLocation loc) {
        if(nearestCat == null) return false;
        //rc.setIndicatorDot(loc, 0, 0, 255);
        //rc.setIndicatorDot(nearestPart, 0, 0, 255);
        int dx = loc.x - nearestCat.getLocation().x;
        int dy = loc.y - nearestCat.getLocation().y;
        if(-5 > dx || dx > 5
            || -5 > dy || dy > 5) return false;
        return catTable[nearestCat.getDirection().ordinal()][(dx+5) * 11 + (dy+5)];
    }

}