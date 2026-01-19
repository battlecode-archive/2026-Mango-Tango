package traptest;
import battlecode.common.*;

public class EnemyTracker extends BaseRobot {

    public static FastLocIDSet enemyKings = new FastLocIDSet();
    public static MapLocation[] enemyKingLocations = new MapLocation[0]; // Allocate of size zero
    public static MapLocation nearestEnemyKing = null;
    public static MapLocation nearestEnemyKingPart = null;

    public static FastEnemySet2 babyRats = new FastEnemySet2();
    public static MapLocation nearestEnemyBaby = null;

    public static int roundLastSeenEnemy = 0;

    public static void update() throws GameActionException {
        MapLocation myloc = rc.getLocation();

        boolean shouldUpdateKings = false;
        nearestEnemyKing = null;
        // Remove any visible and find the nearest
        
        int bestDist = 9999;
        for(MapLocation loc : enemyKingLocations) {
            if(rc.canSenseLocation(loc)) { // We might lose track of enemyking here if it walked one step
                enemyKings.remove(loc);
                shouldUpdateKings = true;
            }
            int d = myloc.distanceSquaredTo(loc);
            if(d < bestDist) {
                nearestEnemyKing = loc;
                nearestEnemyKingPart = Utils.getNearestKingPart(nearestEnemyKing);
                bestDist = d;
            }
        }
        

        boolean shouldUpdateBaby = false;
        nearestEnemyBaby = null;

        bestDist = 9999;

        for(int i = 0; i < babyRats.keys.length(); i += 5) {
            MapLocation loc = new MapLocation((int)babyRats.keys.charAt(i+2), (int)babyRats.keys.charAt(i+3));
            int round = (int)(babyRats.keys.charAt(i+4)-0x100);
            // We remove so that if there is one at that location it will be added
            int d = myloc.distanceSquaredTo(loc);
            if(rc.canSenseLocation(loc) || ((round - roundNum) > Constants.FORGET_ENEMY_AFTER_ROUND) || d > UnitType.BABY_RAT.visionConeRadiusSquared) {
                babyRats.remove(loc);
                shouldUpdateBaby = true;
                continue;
            }
            if(d < bestDist) {
                nearestEnemyBaby = loc;
                bestDist = d;
            }
        }


        boolean squeaked = false;
        MapLocation bestSqueakLoc = null;
        int bestID = 0;
        int nearestAttackingAllyDist = 8;
        for(RobotInfo enemy : enemies) {
            if(enemy.getHealth() == 0) continue; // Robots lasts for one round after death, so skip them
            roundLastSeenEnemy = roundNum;
            
            if(enemy.getType() == UnitType.RAT_KING) {
                enemyKings.add(enemy.getLocation(), enemy.getID());
                shouldUpdateKings = true;
                squeaked = true;
                Comms.squeakEnemyking(Utils.locToInt(enemy.getLocation()));
            } else {
                babyRats.add(enemy.getLocation(), enemy.getID(), roundNum, 
                                enemy.getHealth(), enemy.getRawCheeseAmount(), enemy.getDirection(),
                                enemy.getCarryingRobot() != null);
                shouldUpdateBaby = true;
                if(myloc.isWithinDistanceSquared(enemy.getLocation(), bestDist)) {
                    nearestEnemyBaby = enemy.getLocation();
                    bestDist = myloc.distanceSquaredTo(enemy.getLocation());
                }

                // Find the enemy closest to our ally
                if(nearestAlly != null 
                && nearestAllyLoc.isWithinDistanceSquared(enemy.getLocation(), nearestAttackingAllyDist) 
                && !nearestAllyLoc.isWithinDistanceSquared(enemy.getLocation(), UnitType.BABY_RAT.visionConeRadiusSquared, nearestAlly.getDirection(), UnitType.BABY_RAT.visionConeAngle)) {
                    bestSqueakLoc = enemy.getLocation();
                    nearestAttackingAllyDist = nearestAllyLoc.distanceSquaredTo(bestSqueakLoc);
                    bestID = enemy.getID();
                }
            }
        }

        if(bestSqueakLoc == null && shouldUpdateBaby && nearestAttackingAllyDist <= 8) bestSqueakLoc = nearestEnemyBaby;

        if(!squeaked && bestSqueakLoc != null) {
            rc.setIndicatorLine(rc.getLocation(), bestSqueakLoc, 255, 255, 0);
            Comms.squeakNearenemy(bestID << 12 | Utils.locToInt(bestSqueakLoc));
        }

        /*
        for(MapLocation enemy : babyRats.getLocations()) {
            rc.setIndicatorDot(enemy, 255, 255, 255);
        }
        */

        if(shouldUpdateKings) {
            enemyKingLocations = enemyKings.getLocations();
        }
    }
}