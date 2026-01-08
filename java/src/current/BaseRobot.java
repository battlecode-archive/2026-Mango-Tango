package current;
import battlecode.common.*;

public class BaseRobot {

    static RobotController rc;
    static int H, W;
    static int roundNum;
    static Team team;
    static Team opponent;

    public static MapLocation target;

    public static void init(RobotController rc) {
        BaseRobot.rc = rc;
        H = rc.getMapHeight(); W = rc.getMapWidth();
        roundNum = rc.getRoundNum();
        team = rc.getTeam();
        opponent = team.opponent();
        FastMath.init();
    }

    static public void tryAttackEnemyKing() throws GameActionException {
        for(RobotInfo r : rc.senseNearbyRobots(rc.getType().visionConeRadiusSquared, rc.getTeam().opponent())) {
            if(r.getType() == UnitType.RAT_KING) {
                target = r.location;
                if(rc.canTurn()) rc.turn(rc.getLocation().directionTo(target));
                MapLocation loc = rc.getLocation().add(rc.getLocation().directionTo(target));
                rc.setIndicatorDot(loc, 255, 0,255);
                if(rc.canAttack(loc)) rc.attack(loc);
                BabyPathing.pathTo(target);
            }
        }
    }

    public static void tryExplore() throws GameActionException {

        // TODO: If target is inside unreachable walls we can never reach it. current bandaid: dist < 10
        if(target == null || target.distanceSquaredTo(rc.getLocation()) < 10) {
            target = Explore.getExploreTarget();
        }
        rc.setIndicatorDot(target, 0, 255, 0);

        if(rc.getType() == UnitType.RAT_KING) PapaPathing.pathTo(target);
        else BabyPathing.pathTo(target);
    }
}