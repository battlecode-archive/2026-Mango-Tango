package rushbot;
import battlecode.common.*;

public class CheeseMineTracker extends BaseRobot {

    public static FastLocSet cheeseMines = new FastLocSet();
    public static MapLocation nearestMine = null;

    public static void update() throws GameActionException {
        for(MapInfo info : senseableInfos) {
            if(info.hasCheeseMine()) {
                cheeseMines.add(info.getMapLocation());
            }
        }

        int bestDist = 9999;
        for (int i = 1; i < cheeseMines.keys.length(); i += 3) {
            MapLocation loc = new MapLocation((int) cheeseMines.keys.charAt(i), (int) cheeseMines.keys.charAt(i + 1));
            if(rc.getLocation().distanceSquaredTo(loc) < bestDist) {
                bestDist = rc.getLocation().distanceSquaredTo(loc);
                nearestMine = loc;
            }
        }
    }
}