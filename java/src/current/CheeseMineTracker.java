package current;
import battlecode.common.*;

public class CheeseMineTracker extends BaseRobot {

    public static FastLocSet cheeseMines = new FastLocSet();
    public static MapLocation nearestMine = null;
    public static boolean visitedMine = false;

    public static MapLocation bestMine = null;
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
    public static int cheeseCount = 0;

    public static void update() throws GameActionException {
        boolean hasNewMine = false;
        cheeseCount = 0;
        for(MapInfo info : senseableInfos) {
            if(info.hasCheeseMine()) {
                if(cheeseMines.add(info.getMapLocation())) {
                    needReportMine = true;
                    reportMine = info.getMapLocation();
                    hasNewMine = true;
                    bestFacilityScore = 99999.0;
                }
                visitedMine = true;
            }
            cheeseCount += info.getCheeseAmount();
        }

        if (cheeseCount > bestCheeseCount && hasNewMine) {
            bestCheeseCount = cheeseCount;
        }

        numCheeseMines = cheeseMines.keys.length() / 3;

        double facilityScore = 0;
        double denominator = 0;
        int bestDist = 9999;
        double sumX = 0;
        double sumY = 0;
        for (int i = 1; i < cheeseMines.keys.length(); i += 3) {
            MapLocation loc = new MapLocation((int) cheeseMines.keys.charAt(i), (int) cheeseMines.keys.charAt(i + 1));
            int dist = rc.getLocation().distanceSquaredTo(loc);
            if (rc.getType() == UnitType.RAT_KING) rc.setIndicatorDot(loc, 255, 0, 255);
            if(dist < bestDist) {
                bestDist = dist;
                nearestMine = loc;
                if(currentMine == null) currentMine = loc;
            }

            // This solves the facility location problem
            if (rc.getType() == UnitType.RAT_KING) {
                if(bestFacilityLocation != null && dist >= 500) continue;
                
                // How well this mine is already served
                double servedDist = 999;
                
                if(isKingAlive0 && King.ratkingID != 0) {
                    double d = kingLoc0.distanceSquaredTo(loc);
                    if (d < servedDist) servedDist = d;
                }
                
                if(isKingAlive1 && King.ratkingID != 1) {
                    double d = kingLoc1.distanceSquaredTo(loc);
                    if (d < servedDist) servedDist = d;
                }
                
                if(isKingAlive2 && King.ratkingID != 2) {
                    double d = kingLoc2.distanceSquaredTo(loc);
                    if (d < servedDist) servedDist = d;
                }
                
                if(isKingAlive3 && King.ratkingID != 3) {
                    double d = kingLoc3.distanceSquaredTo(loc);
                    if (d < servedDist) servedDist = d;
                }
                
                if(isKingAlive4 && King.ratkingID != 4) {
                    double d = kingLoc4.distanceSquaredTo(loc);
                    if (d < servedDist) servedDist = d;
                }
                

                // Dismiss already served big mines
                if (loc.equals(bigCheeseMine) && servedDist <= 200) bigCheeseMine = null;
                // Weighted centroid of mines which are not served
                if(servedDist > Constants.SERVICE_RADIUS_SQ && !(bestFacilityLocation != null && servedDist == 999 && dist >= 200)) { // Not served
                    rc.setIndicatorDot(loc, 0, 150, 255);
                    double weight = Math.max(1, servedDist);  
                    //int weight = 1;
                    facilityScore += Math.min(dist, servedDist);      // sum of distances
                    denominator += weight;
                    sumX += loc.x * weight;
                    sumY += loc.y * weight;
                }
            }
        }

        if (rc.getType() == UnitType.RAT_KING) {
            // Decay score so if for example a cheese mine is served by other kings we may change place
            bestFacilityScore = (int)(bestFacilityScore * 1.05);

            if (denominator > 0 && bestFacilityScore > facilityScore) {
                bestFacilityScore = facilityScore;
                bestFacilityLocation = new MapLocation((int) (sumX / denominator), (int) (sumY / denominator));
            }

            // Second pass to find the closest mine
            int mineFacilityDist = 9999;
            for (int i = 1; i < cheeseMines.keys.length(); i += 3) {
                MapLocation loc = new MapLocation((int) cheeseMines.keys.charAt(i), (int) cheeseMines.keys.charAt(i + 1));
                int dist = bestFacilityLocation.distanceSquaredTo(loc);
                if (dist < mineFacilityDist) {
                    mineFacilityDist = dist;
                    bestMine = loc;
                }
            }
        }
        
        

        // Send new cheese mine to king
        if(needReportMine && rc.getLocation().isWithinDistanceSquared(nearestRatKing, GameConstants.SQUEAK_RADIUS_SQUARED)) {
            int good = bestCheeseCount >= Constants.UPGRADE_AT_CHEESE_COUNT ? (1 << 15) : 0;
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