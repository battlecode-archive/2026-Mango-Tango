package current;
import battlecode.common.*;

public class EnemyTracker extends BaseRobot {

    public static FastLocIDSet enemyKings = new FastLocIDSet();
    public static MapLocation[] enemyKingLocations = new MapLocation[0]; // Allocate of size zero
    public static MapLocation nearestEnemyKing = null;

    public static FastEnemySet babyRats = new FastEnemySet();

    public static void update() throws GameActionException {

        boolean shouldUpdateKings = false;
        nearestEnemyKing = null;
        // Remove any visible and find the nearest
        
        int bestDist = 9999;
        for(MapLocation loc : enemyKingLocations) {
            if(rc.canSenseLocation(loc)) { // We might lose track of enemyking here if it walked one step
                enemyKings.remove(loc);
                shouldUpdateKings = true;
            }
            int d = rc.getLocation().distanceSquaredTo(loc);
            if(d < bestDist) {
                nearestEnemyKing = loc;
                bestDist = d;
            }
        }

        for(RobotInfo enemy : enemies) {
            if(enemy.getType() == UnitType.RAT_KING) {
                enemyKings.add(enemy.getLocation(), enemy.getID());
                shouldUpdateKings = true;
            } else {
                Debug.assertThat(enemy.getType() == UnitType.BABY_RAT, "no baby rat?");
                babyRats.add(enemy.getLocation(), enemy.getID(), roundNum, 
                                enemy.getHealth(), enemy.getRawCheeseAmount(), enemy.getDirection(),
                                enemy.getCarryingRobot() != null);
            }
        }

        if(shouldUpdateKings) {
            enemyKingLocations = enemyKings.getLocations();
        }
    }
}