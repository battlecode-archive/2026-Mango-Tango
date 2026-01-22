package current;
import battlecode.common.*;

public class EnemyTracker extends BaseRobot {

    public static FastLocIDSet enemyKings = new FastLocIDSet();
    public static MapLocation[] enemyKingLocations = new MapLocation[0]; // Allocate of size zero
    public static MapLocation nearestEnemyKing = null;
    public static MapLocation nearestEnemyKingPart = null;

    public static FastEnemySet2 babyRats = new FastEnemySet2();
    public static MapLocation nearestEnemyBaby = null;
    public static RobotInfo nearestVisibleBaby = null;

    public static RobotInfo thrownRat = null;
    public static MapLocation thrownRatLoc = null;
    public static int thrownRatRoundVisible = 0;

    public static int roundLastSeenEnemyBaby = 0;

    public static void update() throws GameActionException {

        enemies = rc.senseNearbyRobots(-1, opponent);
        
        MapLocation myLoc = rc.getLocation();

        boolean shouldUpdateKings = false;
        //nearestEnemyKing = null;
        // Remove any visible and find the nearest
        
        int bestDist = 9999;
        for(MapLocation loc : enemyKingLocations) {
            if(rc.canSenseLocation(loc)) { // We might lose track of enemyking here if it walked one step
                enemyKings.remove(loc);
                shouldUpdateKings = true;
            }
            int d = myLoc.distanceSquaredTo(loc);
            if(d > 0 && d < bestDist) {
                nearestEnemyKing = loc;
                nearestEnemyKingPart = Utils.getNearestKingPart(nearestEnemyKing);
                bestDist = d;
            }
        }
        


        boolean shouldUpdateBaby = false;


        nearestEnemyBaby = null;

        bestDist = 9999;

        for(int i = 0; i < babyRats.keys.length(); i += 6) {
            MapLocation loc = new MapLocation((int)babyRats.keys.charAt(i+2), (int)babyRats.keys.charAt(i+3));
            int round = (int)(babyRats.keys.charAt(i+4)-0x100);
            // We remove so that if there is one at that location it will be added
            int d = myLoc.distanceSquaredTo(loc);
            if(rc.canSenseLocation(loc) || ((roundNum - round) > Constants.FORGET_ENEMY_AFTER_ROUND) || d > UnitType.BABY_RAT.visionConeRadiusSquared) {
                babyRats.remove(loc);
                shouldUpdateBaby = true;
                continue;
            }
            if(d < bestDist) {
                nearestEnemyBaby = loc;
                bestDist = d;
            }
            //rc.setIndicatorLine(rc.getLocation(), loc, 0, 0, 0);
        }

        if (roundNum == thrownRatRoundVisible) {
            babyRats.add(thrownRatLoc, thrownRat.getID(), roundNum, thrownRat.getHealth()); // TODO: Compute new health
            rc.setIndicatorLine(rc.getLocation(), thrownRatLoc, 255, 150, 0);
            shouldUpdateBaby = true;
        }

        boolean squeaked = false;
        MapLocation bestSqueakLoc = null;
        int bestID = 0;
        int nearestAttackingAllyDist = 999;
       // for (int i = enemies.length;--i >= 0) {
        nearestVisibleBaby = null;
        int bestVisDist = 9999;
        for(RobotInfo enemy : enemies) {

            if(enemy.getType() == UnitType.RAT_KING) {
                enemyKings.add(enemy.getLocation(), enemy.getID());
                shouldUpdateKings = true;
                squeaked = true;
                Comms.squeakEnemyking(Utils.locToInt(enemy.getLocation()));
            } else {
                roundLastSeenEnemyBaby = roundNum;
                babyRats.add(enemy.getLocation(), enemy.getID(), roundNum, 
                                enemy.getHealth());
                shouldUpdateBaby = true;
                if(myLoc.isWithinDistanceSquared(enemy.getLocation(), bestDist)) {
                    nearestEnemyBaby = enemy.getLocation();
                    bestDist = myLoc.distanceSquaredTo(enemy.getLocation());
                }
                if(myLoc.isWithinDistanceSquared(enemy.getLocation(), bestVisDist)) {
                    bestVisDist = myLoc.distanceSquaredTo(enemy.getLocation());
                    nearestVisibleBaby = enemy;
                }

                // Find the enemy closest to our ally
                /*if(nearestAlly != null 
                    && nearestAllyLoc.isWithinDistanceSquared(enemy.getLocation(), nearestAttackingAllyDist) 
                    && !nearestAllyLoc.isWithinDistanceSquared(enemy.getLocation(), UnitType.BABY_RAT.visionConeRadiusSquared, nearestAlly.getDirection(), UnitType.BABY_RAT.visionConeAngle)) {*/
                if(myLoc.isWithinDistanceSquared(enemy.getLocation(), nearestAttackingAllyDist)) {
                    bestSqueakLoc = enemy.getLocation();
                    nearestAttackingAllyDist = myLoc.distanceSquaredTo(bestSqueakLoc);
                    bestID = enemy.getID();
                }
            }
        }

        if (bestSqueakLoc == null && shouldUpdateBaby && nearestAttackingAllyDist <= 8) bestSqueakLoc = nearestEnemyBaby;
    
        if (!squeaked && bestSqueakLoc != null) {
            //rc.setIndicatorLine(rc.getLocation(), bestSqueakLoc, 0, 0, 255);
            Comms.squeakNearenemy(bestID << 12 | Utils.locToInt(bestSqueakLoc));
        }

        /*
        for(MapLocation enemy : babyRats.getLocations()) {
            rc.setIndicatorDot(enemy, 255, 255, 255);
        }
        */

        if (shouldUpdateKings) {
            enemyKingLocations = enemyKings.getLocations();
        }
    }
}