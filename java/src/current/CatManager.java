

package current;
import battlecode.common.*;

public class CatManager extends BaseRobot {

    

    public static RobotInfo nearestCat;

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
        for(RobotInfo r : rc.senseNearbyRobots(rc.getType().visionConeRadiusSquared, opponent)) {
            if(r.getType() == UnitType.CAT) {
                int d = rc.getLocation().distanceSquaredTo(r.getLocation());
                if(d < nearestDist) {
                    nearestCat = r;
                    nearestDist = d;
                }
            }
        }
    }

    public static boolean canCatSee(MapLocation loc) {
        if(nearestCat == null) return false;

        int dx = loc.x - nearestCat.getLocation().x;
        int dy = loc.y - nearestCat.getLocation().y;


        return catTable[rc.getDirection().ordinal()][(dx) * 11 + (dy)];
    }

}