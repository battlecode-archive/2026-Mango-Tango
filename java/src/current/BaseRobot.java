package current;
import battlecode.common.*;

public class BaseRobot {

    static RobotController rc;
    static int H, W;
    static int roundNum;
    static Team team;
    static Team opponent;

    public static MapLocation target;
    public static MapLocation exploreTarget;

    public static void init(RobotController rc) {
        BaseRobot.rc = rc;
        H = rc.getMapHeight(); W = rc.getMapWidth();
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
    public static MapLocation nearestEnemyKing = null;
    public static MapLocation nearestEnemyBaby = null;

    public static void run() throws GameActionException {
        allies = rc.senseNearbyRobots(-1, team);
        enemies = rc.senseNearbyRobots(-1, opponent);
        cats = rc.senseNearbyRobots(-1, Team.NEUTRAL);
        
        // Reset nearest enemy king if we are nearby
        if(nearestEnemyKing != null && rc.getLocation().distanceSquaredTo(nearestEnemyKing) <= 2) nearestEnemyKing = null;

        for(RobotInfo r : enemies) {
            if(r.getType() == UnitType.RAT_KING) {
                nearestEnemyKing = r.getLocation();
            } else {
                nearestEnemyBaby = r.getLocation();
            }
        }
    }

    public static void tryExplore() throws GameActionException {

        // Find the best target

        target = null;
        if(nearestEnemyKing != null) target = nearestEnemyKing;
        
        
        // TODO: If target is inside unreachable walls we can never reach it. current bandaid: dist < 10
        if(target == null || exploreTarget.equals(target) && target.distanceSquaredTo(rc.getLocation()) < 10) {
            exploreTarget = Explore.getExploreTarget();
            target = exploreTarget;
        }
        
        if(rc.getType() == UnitType.RAT_KING) PapaPathing.pathTo(target);
        else BabyPathing.pathTo(target);
    }
}