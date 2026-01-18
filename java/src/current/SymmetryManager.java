package current;
import battlecode.common.*;

public class SymmetryManager extends BaseRobot {

    static final int H = 1, V = 2, R = 4;
    static final int HC = (~H)&7, VC = (~V)&7, RC = (~R)&7; // 110 101 011
    static final int HVC = 0b001, HRC = 0b010, VRC = 0b100;
    static int discardedSyms = 0;

    static int getSym(){
        return switch(discardedSyms){
            case HC -> H;
            case VC -> V;
            case RC -> R;
            case HVC -> H;
            case HRC -> R;
            case VRC -> R;
            default -> R; // Assume rotational
        };
    }

    public static MapLocation getSymmetricLoc(MapLocation loc){
        return switch(getSym()){
            case H-> new MapLocation(mapW - loc.x - 1, loc.y);
            case V-> new MapLocation(loc.x, mapH - loc.y - 1);
            case R-> new MapLocation(mapW - loc.x - 1, mapH - loc.y - 1);
            default -> null;
        };
    }

    public static void checkSpawn(MapLocation loc) {
        int x = loc.x;
        int y = loc.y;

        int symX = mapW - 2*x - 1;
        int symY = mapH - 2*y - 1;

        int distH = symX*symX;
        int distV = symY*symY;
        
        //if()

    }

    public static int getMaximumSymmetricDistance(MapLocation loc) {
        int x = loc.x;
        int y = loc.y;

        int maxDist = 0;

        // Horizontal symmetry
        if ((discardedSyms & H) == 0) {
            int dx = (mapW - 1 - x) - x;
            int dist = dx * dx;
            if (dist > maxDist) maxDist = dist;
        }

        // Vertical symmetry
        if ((discardedSyms & V) == 0) {
            int dy = (mapH - 1 - y) - y;
            int dist = dy * dy;
            if (dist > maxDist) maxDist = dist;
        }

        // Rotational symmetry
        if ((discardedSyms & R) == 0) {
            int dx = (mapW - 1 - x) - x;
            int dy = (mapH - 1 - y) - y;
            int dist = dx * dx + dy * dy;
            if (dist > maxDist) maxDist = dist;
        }

        return maxDist;
    }
}