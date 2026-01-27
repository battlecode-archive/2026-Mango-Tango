package current;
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
        boolean squeaked = false;
        MapLocation bestSqueakLoc = null;
        int nearestAttackingAllyDist = 999;
        enemies = rc.senseNearbyRobots(-1, opponent);
        for(RobotInfo enemy : enemies) {
            switch(enemy.getType()) {
                case UnitType.RAT_KING:
                    enemyKings.add(enemy.getLocation(), enemy.getID());
                    shouldUpdateKings = true;
                    squeaked = true;
                    Comms.squeakEnemyking(Utils.locToInt(enemy.getLocation()));
                    break;
                case UnitType.BABY_RAT:
                    roundLastSeenEnemyBaby = roundNum;
                    shouldUpdateBaby = true;
                    if(myLoc.isWithinDistanceSquared(enemy.getLocation(), bestDist)) {
                        nearestEnemyBaby = enemy.getLocation();
                        nearestEnemyBabyHealth = enemy.getHealth();
                        bestDist = myLoc.distanceSquaredTo(enemy.getLocation());
                    }

                    // Find the enemy closest to our ally
                    /*if(nearestAlly != null 
                        && nearestAllyLoc.isWithinDistanceSquared(enemy.getLocation(), nearestAttackingAllyDist) 
                        && !nearestAllyLoc.isWithinDistanceSquared(enemy.getLocation(), UnitType.BABY_RAT.visionConeRadiusSquared, nearestAlly.getDirection(), UnitType.BABY_RAT.visionConeAngle)) {*/
                    if(myLoc.isWithinDistanceSquared(enemy.getLocation(), nearestAttackingAllyDist)) {
                        bestSqueakLoc = enemy.getLocation();
                        bestID = enemy.getID();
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

        if (bestSqueakLoc == null && shouldUpdateBaby && nearestAttackingAllyDist <= 8) bestSqueakLoc = nearestEnemyBaby;
    
        if (!squeaked && bestSqueakLoc != null) {
            //rc.setIndicatorLine(rc.getLocation(), bestSqueakLoc, 0, 0, 255);
            Comms.squeakNearenemy(bestID << 12 | Utils.locToInt(bestSqueakLoc));
        }

        if (shouldUpdateKings) {
            enemyKingLocations = enemyKings.getLocations();
        }
    }
}