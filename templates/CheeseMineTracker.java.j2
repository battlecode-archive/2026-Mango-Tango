package current;
import battlecode.common.*;

public class CheeseMineTracker extends BaseRobot {

    public static FastLocSet cheeseMines = new FastLocSet();
    public static MapLocation nearestMine = null;
    public static MapLocation farthestMine = null;
    public static boolean visitedMine = false;

    public static int numCheeseMines = 0;
    public static int cheeseMineIndex = 0;
    public static MapLocation currentMine = null;

    public static boolean needReportMine = false;
    public static MapLocation reportMine = null;

    public static void update() throws GameActionException {
        for(MapInfo info : senseableInfos) {
            if(info.hasCheeseMine()) {
                if(cheeseMines.add(info.getMapLocation())) {
                    needReportMine = true;
                    reportMine = info.getMapLocation();
                }
                visitedMine = true;
                
            }
        }
        numCheeseMines = cheeseMines.keys.length() / 3;


        int bestDist = 9999;
        int farthestDist = 0;
        for (int i = 1; i < cheeseMines.keys.length(); i += 3) {
            MapLocation loc = new MapLocation((int) cheeseMines.keys.charAt(i), (int) cheeseMines.keys.charAt(i + 1));
            int dist = rc.getLocation().distanceSquaredTo(loc);
            if (rc.getType() == UnitType.RAT_KING) rc.setIndicatorDot(loc, 255, 0, 255);
            if(dist < bestDist) {
                bestDist = dist;
                nearestMine = loc;
                if(currentMine == null) currentMine = loc;
            }
            if(dist > farthestDist) {
                farthestDist = dist;
                farthestMine = loc;
            }
        }

        // Send new cheese mine to king
        if(needReportMine && rc.getLocation().isWithinDistanceSquared(nearestRatKing, GameConstants.SQUEAK_RADIUS_SQUARED)) {
            Comms.squeakCheesemine(Utils.locToInt(reportMine));
            needReportMine = false;
        }
    }

    public static MapLocation nextMine() {

        int newIndex = (cheeseMineIndex+1) % numCheeseMines;
        currentMine = new MapLocation((int) cheeseMines.keys.charAt(newIndex*3 + 1), (int) cheeseMines.keys.charAt(newIndex*3 + 2));
        cheeseMineIndex = newIndex;

        return currentMine;
    }
}