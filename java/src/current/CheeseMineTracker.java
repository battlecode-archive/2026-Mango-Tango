package current;
import battlecode.common.*;

public class CheeseMineTracker extends BaseRobot {

    public static FastLocSet cheeseMines = new FastLocSet();
    public static MapLocation nearestMine = null;
    public static MapLocation farthestMine = null;
    public static boolean visitedMine = false;
    public static MapLocation worstServedMine = null;

    public static MapLocation bigCheeseMine = null;

    public static int numCheeseMines = 0;
    public static int cheeseMineIndex = 0;
    public static MapLocation currentMine = null;

    public static boolean needReportMine = false;
    public static MapLocation reportMine = null;
    public static boolean goodMine = false;

    public static MapLocation bestFacilityLocation = null;
    public static double bestFacilityScore = 99999.0;
    private static int bestCheeseCount = 0;

    public static void update() throws GameActionException {
        int cheeseCount = 0;
        boolean hasNewMine = false;
        for(MapInfo info : senseableInfos) {
            if(info.hasCheeseMine()) {
                if(cheeseMines.add(info.getMapLocation())) {
                    needReportMine = true;
                    reportMine = info.getMapLocation();
                    hasNewMine = true;
                }
                visitedMine = true;
            }
            cheeseCount += info.getCheeseAmount();
        }

        if (cheeseCount > bestCheeseCount && hasNewMine) {
            bestCheeseCount = cheeseCount;
        }

        numCheeseMines = cheeseMines.keys.length() / 3;

        worstServedMine = null;
        int worstServedDist = -1;
        int facilityScore = 0;
        int numCountedMines = 0;
        int bestDist = 9999;
        int farthestDist = 0;
        int sumX = 0;
        int sumY = 0;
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

            // This solves the facility location problem
            if (rc.getType() == UnitType.RAT_KING) {
                // How well this mine already served
                int servedDist = 9999;
                
                if(isKingAlive0 && King.ratkingID != 0) {
                    int d = kingLoc0.distanceSquaredTo(loc);
                    if (d < servedDist) servedDist = d;
                }
                
                if(isKingAlive1 && King.ratkingID != 1) {
                    int d = kingLoc1.distanceSquaredTo(loc);
                    if (d < servedDist) servedDist = d;
                }
                
                if(isKingAlive2 && King.ratkingID != 2) {
                    int d = kingLoc2.distanceSquaredTo(loc);
                    if (d < servedDist) servedDist = d;
                }
                
                if(isKingAlive3 && King.ratkingID != 3) {
                    int d = kingLoc3.distanceSquaredTo(loc);
                    if (d < servedDist) servedDist = d;
                }
                
                if(isKingAlive4 && King.ratkingID != 4) {
                    int d = kingLoc4.distanceSquaredTo(loc);
                    if (d < servedDist) servedDist = d;
                }
                

                // Find the worst served mine
                if(servedDist > worstServedDist) {
                    worstServedDist = servedDist;
                    worstServedMine = loc;
                }

                // Weighted centroid of mines
                if(numAliveKings <= 1 || (numAliveKings > 1 && servedDist > Constants.SERVICE_RADIUS_SQ)) {
                    int weight = Math.max(1, servedDist);  
                    facilityScore += Math.min(dist, servedDist);      // sum of distances
                    numCountedMines += weight;
                    sumX += loc.x * weight;
                    sumY += loc.y * weight;
                }
            }
        }

        // Decay score so if for example a cheese mine is served by other kings we may change place
        bestFacilityScore = (int)(bestFacilityScore * 1.05);

        if (numCountedMines > 0 && bestFacilityScore > facilityScore) {
            bestFacilityScore = facilityScore;
            bestFacilityLocation = new MapLocation(sumX / numCountedMines, sumY / numCountedMines);
        }

        

        // Send new cheese mine to king
        if(needReportMine && rc.getLocation().isWithinDistanceSquared(nearestRatKing, GameConstants.SQUEAK_RADIUS_SQUARED)) {
            int good = bestCheeseCount >= Constants.UPGRADE_AT_CHEESE_COUNT ? (1 << 15) : 0;
            if(good > 0) System.out.println(good);
            Comms.squeakCheesemine(Utils.locToInt(reportMine) | good);
            needReportMine = false;
            bestCheeseCount = 0;
        }
    }

    public static MapLocation nextMine() {

        int newIndex = (cheeseMineIndex+1) % numCheeseMines;
        currentMine = new MapLocation((int) cheeseMines.keys.charAt(newIndex*3 + 1), (int) cheeseMines.keys.charAt(newIndex*3 + 2));
        cheeseMineIndex = newIndex;

        return currentMine;
    }
}