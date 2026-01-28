package newmicro;
import battlecode.common.*;

public class EnemyTracker extends BaseRobot {

    public static FastLocIDSet enemyKings = new FastLocIDSet();
    public static MapLocation[] enemyKingLocations = new MapLocation[0]; // Allocate of size zero
    public static MapLocation nearestEnemyKing = null;
    public static MapLocation nearestEnemyKingPart = null;

    public static MapLocation nearestEnemyBaby = null;
    public static int nearestEnemyBabyHealth = 0;


    public static int roundLastSeenEnemyBaby = 0;


    public static void update() throws GameActionException {

        
        
        MapLocation myLoc = rc.getLocation();

        boolean shouldUpdateKings = false;
        nearestEnemyKing = null;
        // Remove any visible and find the nearest
        
        int bestDist = 9999;
        for(MapLocation loc : enemyKingLocations) {
            int d = myLoc.distanceSquaredTo(loc);
            if(rc.canSenseLocation(loc) && d <= 2) { // Forget if we are adjacent to the senseable loc
                enemyKings.remove(loc);
                shouldUpdateKings = true;
            }
            if(d > 0 && d < bestDist) {
                nearestEnemyKing = loc;
                nearestEnemyKingPart = Utils.getNearestKingPart(nearestEnemyKing);
                bestDist = d;
            }
        }
        


        boolean shouldUpdateBaby = false;


        nearestEnemyBaby = null;

        bestDist = 9999;
        int bestID = -1;
        int bestHealth = 0;
        MapLocation bestSqueakLoc = null;
        int nearestAttackingAllyDist = 999;
        int nearestID = 0;
        enemies = rc.senseNearbyRobots(-1, opponent);
        for(RobotInfo enemy : enemies) {
            switch(enemy.getType()) {
                case UnitType.RAT_KING:
                    enemyKings.add(enemy.getLocation(), enemy.getID());
                    shouldUpdateKings = true;
                    Comms.squeakEnemyking(Utils.locToInt(enemy.getLocation()));
                    break;
                case UnitType.BABY_RAT:
                    roundLastSeenEnemyBaby = roundNum;
                    shouldUpdateBaby = true;
                    if(myLoc.isWithinDistanceSquared(enemy.getLocation(), bestDist)) {
                        nearestEnemyBaby = enemy.getLocation();
                        nearestEnemyBabyHealth = enemy.getHealth();
                        nearestID = enemy.getID();
                        bestDist = myLoc.distanceSquaredTo(enemy.getLocation());
                    }

                    // Find the enemy closest to our ally
                    /*if(nearestAlly != null 
                        && nearestAllyLoc.isWithinDistanceSquared(enemy.getLocation(), nearestAttackingAllyDist) 
                        && !nearestAllyLoc.isWithinDistanceSquared(enemy.getLocation(), UnitType.BABY_RAT.visionConeRadiusSquared, nearestAlly.getDirection(), UnitType.BABY_RAT.visionConeAngle)) {*/
                    if(myLoc.isWithinDistanceSquared(enemy.getLocation(), nearestAttackingAllyDist)) {
                        bestSqueakLoc = enemy.getLocation();
                        bestID = enemy.getID();
                        bestHealth = enemy.getHealth();
                        nearestAttackingAllyDist = myLoc.distanceSquaredTo(bestSqueakLoc);
                    }
                    break;
            }
        }

        senseableInfos = rc.senseNearbyMapInfos();

        /*for (MapInfo tile : senseableInfos) {
            if(tile.flyingRobot() != null) {
                RobotInfo r = tile.flyingRobot();
                roundLastSeenEnemyBaby = roundNum;
                shouldUpdateBaby = true;
            }
        }*/

        if (bestSqueakLoc == null && nearestEnemyBaby != null) {
            bestSqueakLoc = nearestEnemyBaby;
            bestHealth = nearestEnemyBabyHealth;
            bestID = nearestID;
        }
    
        if (bestSqueakLoc != null) {
            //rc.setIndicatorLine(rc.getLocation(), bestSqueakLoc, 0, 0, 255);
            // - 10000 lets us store id in 12 bytes
            if (bestID > 10000) bestID -= 10000;
            //System.out.println("health= " + bestHealth + "msg=" + (((bestHealth/4) << 24) | (bestID << 12) | Utils.locToInt(bestSqueakLoc)));
            Comms.squeakNearenemy((((bestHealth/4+3) << 24) | (bestID << 12) | Utils.locToInt(bestSqueakLoc)));
        }

        if (shouldUpdateKings) {
            enemyKingLocations = enemyKings.getLocations();
        }
    }
}