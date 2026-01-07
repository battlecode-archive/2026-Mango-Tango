package current;
import battlecode.common.*;

public class BaseRobot {

    static RobotController rc;
    static int H, W;
    static int roundNum;
    static Team team;
    static Team opponent;

    public static void init(RobotController rc) {
        BaseRobot.rc = rc;
        H = rc.getMapHeight(); W = rc.getMapWidth();
        roundNum = rc.getRoundNum();
        team = rc.getTeam();
        opponent = team.opponent();
        FastMath.init();
    }

    // This is really just temporary while, teh devs fix attack bugs
    public static boolean canAttack(MapLocation loc) throws GameActionException {
        if(!rc.canAttack(loc)) return false;
        if(rc.getType() == UnitType.BABY_RAT && rc.getLocation().distanceSquaredTo(loc) > 5) return false;
        rc.setIndicatorDot(loc, 255, 0,255);
        //if(rc.getLocation().distanceSquaredTo(loc))
        return true;
    }

    /*
        Takes in the center location of a cat and tries to attack the nearest location of it
    */
    public static boolean tryAttackRatKing(MapLocation loc) throws GameActionException {
        MapLocation nearestLoc = loc.add(loc.directionTo(rc.getLocation()));
        if(!rc.canAttack(nearestLoc)) return false;
        if(rc.getType() == UnitType.BABY_RAT && rc.getLocation().distanceSquaredTo(nearestLoc) > 2) return false;
        rc.setIndicatorDot(loc, 255, 0,255);
        //if(rc.getLocation().distanceSquaredTo(loc))
        return true;
    }
}