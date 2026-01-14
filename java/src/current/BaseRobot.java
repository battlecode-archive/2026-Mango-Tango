package current;
import battlecode.common.*;

public class BaseRobot {

    static RobotController rc;
    static int mapH, mapW;
    static int roundNum;
    static Team team;
    static Team opponent;

    public static MapLocation target;
    public static MapLocation exploreTarget;
    public static MapLocation nearestCheeseLoc;
    public static int cheeseCount = 0;

    public static void init(RobotController rc) {
        BaseRobot.rc = rc;
        mapH = rc.getMapHeight(); mapW = rc.getMapWidth();
        roundNum = rc.getRoundNum();
        team = rc.getTeam();
        opponent = team.opponent();
        FastMath.init();
        Explore.initExploreDirection();
        exploreTarget = Explore.getExploreTarget();
    }

    public static RobotInfo[] allies;
    public static RobotInfo[] enemies;
    public static RobotInfo[] cats;
    public static MapInfo[] senseableInfos;
    public static MapLocation nearestAlly = null;

    public static void initTurn() throws GameActionException {
        roundNum = rc.getRoundNum();
        allies = rc.senseNearbyRobots(-1, team);
        enemies = rc.senseNearbyRobots(-1, opponent);
        cats = rc.senseNearbyRobots(-1, Team.NEUTRAL);
        senseableInfos = rc.senseNearbyMapInfos();


        int bestDist = 9999;
        for(RobotInfo r : allies) {
            int d = rc.getLocation().distanceSquaredTo(r.getLocation());
            if(d < bestDist) {
                bestDist = d;
                nearestAlly = r.getLocation();
            }
        }
    }

    public static void tryAttackEnemy() throws GameActionException {
        if(!rc.isActionReady()) return;

        int atkDist = rc.getType().isRatKingType() ? -1 : 2;
        // Determine best enemy to attack
        RobotInfo bestEnemy = null;
        for(RobotInfo enemy : enemies) {
            if(rc.getLocation().distanceSquaredTo(enemy.getLocation()) > atkDist) continue;
            if(enemy.getType().isRatKingType()) {
                bestEnemy = enemy;
            } else {
                if(bestEnemy == null) bestEnemy = enemy;
                if(bestEnemy.getType() == UnitType.RAT_KING) continue;
                else if(enemy.getHealth() < bestEnemy.getHealth()) bestEnemy = enemy;
            }
        }

        if(bestEnemy == null) return;
        
        if(bestEnemy.getType().isRatKingType()) {
            rc.attack(Utils.getAttackableKingPart(bestEnemy.getLocation()), Globals.avgCheeseFlow > 0 ? (int) Globals.avgCheeseFlow : 0);
            return;
        }
        MapLocation loc = bestEnemy.getLocation();
        
        if(rc.canAttack(loc)) {
            int cheeseSqrt = bestEnemy.getHealth() - GameConstants.RAT_BITE_DAMAGE;
            if (Globals.spendableCheese > Constants.CHEESE_BUFFER && cheeseSqrt <= Constants.ONE_SHOT_THRESHOLD_SQRT) {
                rc.attack(loc, cheeseSqrt * cheeseSqrt+1);
            } else {
                rc.attack(loc, (Globals.spendableCheese > Constants.CHEESE_BUFFER && Globals.avgCheeseFlow > 0) ? Constants.SPONSOR_ATTACK_DURING_STABILITY : 0);
            }
        }
    }

    public static void tryPlaceRatTrap() throws GameActionException {
        if (!rc.isActionReady()) return;

        // If we are king and outnumbered, we use the reserve
        if(Globals.spendableCheese < TrapType.RAT_TRAP.buildCost
            && !(rc.getType() == UnitType.RAT_KING && allies.length  < enemies.length && rc.getAllCheese() > TrapType.RAT_TRAP.buildCost)) return;
        

        // TODO: We want to go for the most dense enemy locs
        MapLocation target = null;
        if(EnemyTracker.nearestEnemyKing != null 
            && rc.getLocation().distanceSquaredTo(EnemyTracker.nearestEnemyKing) <= rc.getType().visionConeRadiusSquared) target = EnemyTracker.nearestEnemyKing;
        else if(EnemyTracker.nearestEnemyBaby != null 
        && rc.getLocation().distanceSquaredTo(EnemyTracker.nearestEnemyBaby) <= rc.getType().visionConeRadiusSquared) target = EnemyTracker.nearestEnemyBaby;

        if(target == null) return;

        int closestTrapDist = 999;
        MapLocation closestTrapLoc = null;

        // Kind of slow way of doing this, especially for rat king
        for(MapInfo info : rc.senseNearbyMapInfos(rc.getType() == UnitType.BABY_RAT ? GameConstants.BUILD_DISTANCE_SQUARED : -1)) {
            MapLocation loc = info.getMapLocation();
            if (rc.canPlaceRatTrap(loc)) {
                int d = target.distanceSquaredTo(loc);
                if (d < closestTrapDist) {
                    closestTrapLoc = loc;
                    closestTrapDist = d;
                }
            }
        }

        if(closestTrapLoc != null) {
            //System.out.println("can place rat trap at " + closestTrapLoc.toString() + " target " + target.toString());
        }
        
        if (closestTrapLoc != null && closestTrapDist <= Constants.PLACE_TRAP_DISTANCE_SQ) {
            rc.placeRatTrap(closestTrapLoc);
        } 
    }

    public static void pickUpCheese() throws GameActionException {
        int bestDist = 9999;
        cheeseCount = 0;
        if(nearestCheeseLoc != null && rc.canSenseLocation(nearestCheeseLoc)) nearestCheeseLoc = null;
        for(MapInfo info : rc.senseNearbyMapInfos()) {
            if(info.getCheeseAmount() <= 0) continue;
            cheeseCount += info.getCheeseAmount();
            int dist = rc.getLocation().distanceSquaredTo(info.getMapLocation());
            if(dist < bestDist) {
                bestDist = dist;
                nearestCheeseLoc = info.getMapLocation();
            }
        }
        
        if(nearestCheeseLoc == null) return;

        if(rc.canPickUpCheese(nearestCheeseLoc)) {
            rc.pickUpCheese(nearestCheeseLoc);
        }
    }
}