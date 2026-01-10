package current;
import battlecode.common.*;

public class SymmetryManager extends BaseRobot {

    static final int H = 1, V = 2, R = 4;
    static final int HC = (~H)&7, VC = (~V)&7, RC = (~R)&7;

    static int discardedSyms = 0;

    static int getSym(){
        return switch(discardedSyms){
            case HC -> H;
            case VC -> V;
            case RC -> R;
            default -> R; // Assume rotation if no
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
}