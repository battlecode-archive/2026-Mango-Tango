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
    public static MapLocation nearestEnemyBaby = null;

    public static void initTurn() throws GameActionException {
        roundNum = rc.getRoundNum();
        allies = rc.senseNearbyRobots(-1, team);
        enemies = rc.senseNearbyRobots(-1, opponent);
        cats = rc.senseNearbyRobots(-1, Team.NEUTRAL);
        senseableInfos = rc.senseNearbyMapInfos();
        
        // Reset nearest enemy king if we are nearby

        for(RobotInfo r : enemies) {
            if(r.getType() == UnitType.RAT_KING) {
            } else {
                nearestEnemyBaby = r.getLocation();
            }
        }
    }

    public static void tryAttackEnemy() throws GameActionException {
        if(!rc.isActionReady()) return;

        int atkDist = rc.getType().isRatKingType() ? GameConstants.RAT_KING_ATTACK_DISTANCE_SQUARED : 2;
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
        
        MapLocation loc = bestEnemy.getLocation();
        if(bestEnemy.getType().isRatKingType()) loc = Utils.getNearestKingPart(loc);
        
        rc.setIndicatorDot(loc, 255, 255, 0);
        // TODO: determine how many cheese we should spend on an attack
        if(rc.canAttack(loc)) rc.attack(loc);
    }
}