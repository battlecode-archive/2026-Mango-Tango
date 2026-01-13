package sprint1;
import battlecode.common.*;

public class BabyMicro extends BaseRobot {

    


    // States for the micro
    private static final int STATE_OFFENSIVE = 1;
    private static final int STATE_DEFENSIVE = 2;

    private static int state;

    static MicroInfo[] microInfos;

    private static boolean shouldMicro() throws GameActionException {
        if (rc.getCarrying() != null && rc.getCarrying().getTeam() == opponent) return true;
        // If any enemy is within attacking range
        for (RobotInfo enemy : enemies) {
            MapLocation loc = enemy.getLocation();
            //if(enemy.getType() == UnitType.RAT_KING) loc = Utils.getNearestKingPart(loc);
            if(enemy.getType() == UnitType.RAT_KING && rc.getLocation().distanceSquaredTo(Utils.getNearestKingPart(loc)) <= 8) {
                Debug.debugStr.append("KingMicro ");
                return true;
            }
            if(rc.getLocation().distanceSquaredTo(loc) <= 8) {
                Debug.debugStr.append("EnemyMicro ");
                return true;
            }
        }

        if (CatManager.nearestCat != null 
        && CatManager.nearestCatPart.distanceSquaredTo(rc.getLocation()) <= 20) {
            Debug.debugStr.append("CatMicro ");
            return true;
        }

        /*if (CatManager.nearestCat != null 
        && (CatManager.canCatSee(CatManager.nearestCat, rc.getLocation()))) {
            Debug.debugStr.append("CatMicro ");
            return true;
        }*/


        /*if(nearestEnemyKing != null 
        && rc.getLocation().distanceSquaredTo(Utils.getNearestKingPart(nearestEnemyKing)) <= 8 
        && !rc.canSenseLocation(nearestEnemyKing)) return true;*/

        return false;
    }

    public static void tryMicro() throws GameActionException {
        if(!shouldMicro()) return;
        

        tryRatNap();
        tryThrowRat();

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
            if(enemy.getType() == UnitType.RAT_KING) {
                unitLoc = Utils.getNearestKingPart(unitLoc);
                microInfos[0].updateEnemyKing();
                microInfos[1].updateEnemyKing();
                microInfos[2].updateEnemyKing();
                microInfos[3].updateEnemyKing();
                microInfos[4].updateEnemyKing();
                microInfos[5].updateEnemyKing();
                microInfos[6].updateEnemyKing();
                microInfos[7].updateEnemyKing();
                microInfos[8].updateEnemyKing();
                
            } else {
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

        // Check cached enemies
        if(EnemyTracker.nearestEnemyKing != null && !rc.canSenseLocation(EnemyTracker.nearestEnemyKing)) {
            unitLoc = Utils.getNearestKingPart(EnemyTracker.nearestEnemyKing);
            microInfos[0].updateEnemyKing();
            microInfos[1].updateEnemyKing();
            microInfos[2].updateEnemyKing();
            microInfos[3].updateEnemyKing();
            microInfos[4].updateEnemyKing();
            microInfos[5].updateEnemyKing();
            microInfos[6].updateEnemyKing();
            microInfos[7].updateEnemyKing();
            microInfos[8].updateEnemyKing();
            
        }

        if(rc.getHealth() > 50 || Baby.nearestRatKing.isWithinDistanceSquared(rc.getLocation(), 20)) state = STATE_OFFENSIVE;
        else {
            state = STATE_DEFENSIVE;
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
        
        


        if (bestMicro.dir != Direction.CENTER && bestMicro.canReach) {
            if (bestMicro.canAttackRatKing 
            && EnemyTracker.nearestEnemyKing != null 
            && rc.canTurn()) {
                rc.turn(rc.getLocation().directionTo(EnemyTracker.nearestEnemyKing));
            } else if(rc.canTurn() && !bestMicro.alreadyFacingDir){
                rc.turn(bestMicro.dir);
            }

            rc.move(bestMicro.dir);

            // If we can ratnap, it needs to be in vision
            if(bestMicro.canRatNap && !bestMicro.alreadyFacingDir && rc.canTurn()) {
                rc.turn(rc.getLocation().directionTo(bestMicro.ratNapLoc));
            } else if(bestMicro.canAttack > 0 && !bestMicro.alreadyFacingDir && rc.canTurn()) {
                rc.turn(rc.getLocation().directionTo(bestMicro.atkLoc));
            }
        }

        tryRatNap();
        tryThrowRat();
    }

    private static void tryThrowRat() throws GameActionException {
        if(!rc.isActionReady()) return;
        
        
        /*Direction bestDir = rc.getDirection();
        Direction myDir = rc.getDirection();
        

        if(bestDir != null) {
            rc.throwRat();
        }*/
        if(rc.canThrowRat()) rc.throwRat();
    }

    private static void tryRatNap() throws GameActionException {
        if (!rc.isActionReady()) return;

        MapLocation bestTarget = null;
        int bestCheese = 0;
        int bestHealth = 0;
        boolean bestCarrying = false;
        for(RobotInfo r : rc.senseNearbyRobots(2, opponent)) {
            MapLocation loc = r.getLocation();
            if(rc.canCarryRat(loc)) {
                // Determine if better
                int health = r.getHealth();
                int cheese = r.getRawCheeseAmount();
                boolean carrying = r.getCarryingRobot() != null;
                if(bestTarget == null) {
                    bestTarget = loc;
                    continue;
                }
                if((carrying && !bestCarrying)) {
                    bestTarget = loc;
                    bestCarrying = true;
                    continue;
                }
                if(!carrying && bestCarrying) continue;

                if(health < bestHealth) { // Target low health
                    bestTarget = loc;
                    bestHealth = health;
                    continue;
                }
                if(health > bestHealth) continue;

                if(cheese > bestCheese) {
                    bestTarget = loc;
                    bestCheese = cheese;
                }
            }
        }

        if(bestTarget != null) {
            rc.carryRat(bestTarget);
        }
    }

    static MapLocation unitLoc;
    static RobotInfo unit;
    static class MicroInfo {
        int inCatVision = 0;
        int closestCatDist = 999;


        int inBabiesVision = 0;
        int canAttack = 0;
        int babiesInAttackRange = 0; // How many babies can attack us
        boolean canAttackRatKing = false;
        int closestBabyDist = 999;
        boolean canRatNap = false;

        boolean canGetRatNapped = false;

        // These locations are used to turn the robot in the right direction when attacking/ratnapping
        MapLocation ratNapLoc;
        MapLocation atkLoc; 
        
        Direction dir;
        MapLocation loc;
        boolean canReach = true;
        boolean alreadyFacingDir = false;
        boolean inAttackRange = false;

        MicroInfo(Direction dir) {
            this.dir = dir;

            loc = rc.getLocation().add(dir);
            if (!rc.canMove(dir) || dir == Direction.CENTER) {
                canReach = false;
            }

            if(rc.getDirection() == dir) alreadyFacingDir = true;
        }

        void updateCat() {
            if (CatManager.canCatSee(unit, loc)) inCatVision++;
            int d = CatManager.getNearestCatPart(unitLoc, loc).distanceSquaredTo(loc);
            if(d < closestCatDist && d <= 20) closestCatDist = d;
        }

        void updateEnemyBaby() {
            boolean canSeeUs = Utils.canBabySee(unitLoc, unit.getDirection(), loc);
            if (canSeeUs) inBabiesVision++;
            int dist = unitLoc.distanceSquaredTo(loc);
            if (dist <= 8) {
                if(rc.getHealth() < unit.getHealth() || !Utils.canBabySee(loc, dir, unitLoc)) canGetRatNapped = true;
                
                if (dist <= 2) {
                    babiesInAttackRange++;
                    if(rc.isActionReady() && (alreadyFacingDir || Utils.canBabySee(loc, dir, unitLoc))) {
                        canAttack++;
                        atkLoc = unitLoc;
                        if((rc.getHealth() > unit.getHealth() || !canSeeUs)) {
                            ratNapLoc = unitLoc;
                            canRatNap = true;
                        }
                    }
                }
            }
            
            if (dist < closestBabyDist) closestBabyDist = dist;
        }

        void updateEnemyKing() throws GameActionException {
            int dist = unitLoc.distanceSquaredTo(loc);
            if (dist <= 8) { // 8 gives adjacent squares
                canAttackRatKing = true;
            }
        }


        boolean isBetterThan(MicroInfo M) {
            if (!canReach) return false;
            if (!M.canReach) return true;

            if (inCatVision > M.inCatVision) return false;
            if (inCatVision < M.inCatVision) return true;
            if (inCatVision > 0 && closestCatDist > M.closestCatDist) return true;
            if (inCatVision > 0 && closestCatDist < M.closestCatDist) return false;

            switch(state) {
                case STATE_OFFENSIVE:
                    if (canAttackRatKing != M.canAttackRatKing) return canAttackRatKing ? true : false;
                    
                    if (canRatNap && !M.canRatNap) return true;
                    if (!canRatNap && M.canRatNap) return false;
                    
                    if (canGetRatNapped != M.canGetRatNapped) return canGetRatNapped ? false : true;

                    if (babiesInAttackRange - canAttack != M.babiesInAttackRange - M.canAttack) return babiesInAttackRange - canAttack < M.babiesInAttackRange - M.canAttack;
                    if (canAttack != M.canAttack) return canAttack > M.canAttack;

                    return closestBabyDist <= M.closestBabyDist;
                case STATE_DEFENSIVE:
                    if (canAttackRatKing != M.canAttackRatKing) return canAttackRatKing ? true : false;
                    
                    if (canGetRatNapped != M.canGetRatNapped) return canGetRatNapped ? false : true;

                    if (canRatNap && !M.canRatNap) return true;
                    if (!canRatNap && M.canRatNap) return false;

                    if (babiesInAttackRange - canAttack != M.babiesInAttackRange - M.canAttack) return babiesInAttackRange - canAttack < M.babiesInAttackRange - M.canAttack;

                    return closestBabyDist >= M.closestBabyDist;
            }
            Debug.fail("Impossible");
            return false;
        }
    }
}
