package current;
import battlecode.common.*;

public class KingMicro extends BaseRobot {

    


    static MicroInfo[] microInfos;

    private static boolean shouldMicro() throws GameActionException {
        // If we are in cat vision radius
        if(CatManager.nearestCatPart != null && rc.getLocation().distanceSquaredTo(CatManager.nearestCatPart) <= UnitType.RAT_KING.visionConeRadiusSquared) return true;

        // if enemy baby can move+attack
        //if(EnemyTracker.nearestEnemyBaby != null && Utils.getNearestKingPart(rc.getLocation(), EnemyTracker.nearestEnemyBaby).distanceSquaredTo(EnemyTracker.nearestEnemyBaby) <= 8) return true;

        if (EnemyTracker.nearestEnemyBaby != null && rc.canSenseLocation(EnemyTracker.nearestEnemyBaby)) return true;

        return false;
    }

    public static boolean tryMicro() throws GameActionException {
        if(!shouldMicro()) return false;

        Debug.debugStr.append("Micro ");
        

        microInfos = new MicroInfo[9];
        microInfos[0] = new MicroInfo(Direction.CENTER);
        microInfos[1] = new MicroInfo(Direction.NORTH);
        microInfos[2] = new MicroInfo(Direction.NORTHEAST);
        microInfos[3] = new MicroInfo(Direction.EAST);
        microInfos[4] = new MicroInfo(Direction.SOUTHEAST);
        microInfos[5] = new MicroInfo(Direction.SOUTH);
        microInfos[6] = new MicroInfo(Direction.SOUTHWEST);
        microInfos[7] = new MicroInfo(Direction.WEST);
        microInfos[8] = new MicroInfo(Direction.NORTHWEST);
        

        for(RobotInfo cat : cats) {
            unit = cat;
            unitLoc = cat.getLocation();
            microInfos[0].updateCat();
            microInfos[1].updateCat();
            microInfos[2].updateCat();
            microInfos[3].updateCat();
            microInfos[4].updateCat();
            microInfos[5].updateCat();
            microInfos[6].updateCat();
            microInfos[7].updateCat();
            microInfos[8].updateCat();
            
        }

        for(RobotInfo enemy : enemies) {
            unit = enemy;
            unitLoc = enemy.getLocation();
            if(enemy.getType() == UnitType.BABY_RAT) {
                microInfos[0].updateEnemyBaby();
                microInfos[1].updateEnemyBaby();
                microInfos[2].updateEnemyBaby();
                microInfos[3].updateEnemyBaby();
                microInfos[4].updateEnemyBaby();
                microInfos[5].updateEnemyBaby();
                microInfos[6].updateEnemyBaby();
                microInfos[7].updateEnemyBaby();
                microInfos[8].updateEnemyBaby();
                
            } else {
                // TODO: Too lazy for this rn
                microInfos[0].updateEnemyBaby();
                microInfos[1].updateEnemyBaby();
                microInfos[2].updateEnemyBaby();
                microInfos[3].updateEnemyBaby();
                microInfos[4].updateEnemyBaby();
                microInfos[5].updateEnemyBaby();
                microInfos[6].updateEnemyBaby();
                microInfos[7].updateEnemyBaby();
                microInfos[8].updateEnemyBaby();
                
            }
        }

        MicroInfo bestMicro = microInfos[8];
        if(microInfos[0].isBetterThan(bestMicro)) bestMicro = microInfos[0];
        if(microInfos[1].isBetterThan(bestMicro)) bestMicro = microInfos[1];
        if(microInfos[2].isBetterThan(bestMicro)) bestMicro = microInfos[2];
        if(microInfos[3].isBetterThan(bestMicro)) bestMicro = microInfos[3];
        if(microInfos[4].isBetterThan(bestMicro)) bestMicro = microInfos[4];
        if(microInfos[5].isBetterThan(bestMicro)) bestMicro = microInfos[5];
        if(microInfos[6].isBetterThan(bestMicro)) bestMicro = microInfos[6];
        if(microInfos[7].isBetterThan(bestMicro)) bestMicro = microInfos[7];
        
        Debug.addIndicatorString("best " + bestMicro.dir.toString() + " " + bestMicro.dirtCount);
        if(bestMicro.dir != Direction.CENTER && bestMicro.canReach) {
            King.tryDigInDirection(bestMicro.dir);
            if(rc.canTurn()) rc.turn(bestMicro.dir);
            if(rc.canMove(bestMicro.dir)) rc.move(bestMicro.dir);
        }
        return true;
    }

    static MapLocation unitLoc;
    static RobotInfo unit;
    static class MicroInfo {
        int cats = 0;
        int closestCatDist = 999;
        int inCatVision = 0;
        int inCatAttack = 0;
        

        int inBabiesVision = 0;
        int babiesInAttackRange = 0;
        int closestBabyDist = 999;

        Direction dir;
        MapLocation loc;
        boolean canReach = false;
        int dirtCount = 0;


        MicroInfo(Direction dir) {
            this.dir = dir;

            loc = rc.getLocation().add(dir);
            dirtCount = PapaVision.getDirtCount(loc);
            if (rc.canMove(dir) || dir == Direction.CENTER || (dirtCount < 1000000 && dirtCount > 0)) {
                canReach = true;
            }
        }

        void updateCat() {
            cats++;
            MapLocation catLoc = CatManager.getNearestCatPart(unitLoc, loc);
            MapLocation kingPart = Utils.getNearestKingPart(loc, catLoc);
            int d = catLoc.distanceSquaredTo(Utils.getNearestKingPart(loc, kingPart));
            if (unitLoc.isWithinDistanceSquared(kingPart, UnitType.CAT.visionConeRadiusSquared)) inCatVision++;
            if (d <= 4) inCatAttack++;
            if (d < closestCatDist && d <= 25) closestCatDist = d;
        }

        void updateEnemyBaby() {
            if (unitLoc.isWithinDistanceSquared(unitLoc, UnitType.BABY_RAT.visionConeRadiusSquared, unit.getDirection(), UnitType.BABY_RAT.visionConeAngle)) inBabiesVision++;
            int dist = unitLoc.distanceSquaredTo(Utils.getNearestKingPart(loc, unitLoc));
            if (dist <= 8) babiesInAttackRange++;
            if (dist < closestBabyDist) closestBabyDist = dist;
        }


        boolean isBetterThan(MicroInfo M) {
            if (canReach != M.canReach) return canReach ? true : false;
            
            if (dirtCount != M.dirtCount) return dirtCount < M.dirtCount;
            if (inCatVision != M.inCatVision) return inCatVision < M.inCatVision;
            if (inCatAttack != M.inCatAttack) return inCatAttack < M.inCatAttack;
            
            if (babiesInAttackRange != M.babiesInAttackRange) return babiesInAttackRange < M.babiesInAttackRange;

            if (cats > 0 && closestCatDist != M.closestCatDist) return closestCatDist > M.closestCatDist;


            if(closestBabyDist != M.closestBabyDist) return closestBabyDist > M.closestBabyDist;

            return dirtCount < M.dirtCount;
        }
    }
}
