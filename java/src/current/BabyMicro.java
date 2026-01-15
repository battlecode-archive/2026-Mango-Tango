package current;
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
            if (BabyVision.getBFSValue(loc) >= 1000000) continue;
            //if(enemy.getType() == UnitType.RAT_KING) loc = Utils.getNearestKingPart(loc);
            if(enemy.getType() == UnitType.RAT_KING && rc.getLocation().distanceSquaredTo(Utils.getNearestKingPart(loc)) <= 8) {
                Debug.debugStr.append("KingMicro ");
                return true;
            }
            if(rc.getLocation().distanceSquaredTo(loc) <= 13) {
                Debug.debugStr.append("EnemyMicro ");
                return true;
            }
        }


        // Micro won't enable on cats because we BFS around it
        
        if (CatManager.nearestCat != null 
        && CatManager.nearestCatPart.distanceSquaredTo(rc.getLocation()) <= 8 && BabyVision.getBFSValue(CatManager.nearestCatPart) < 1000000) {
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

    public static boolean tryMicro() throws GameActionException {
        if(!shouldMicro()) return false;
        

        Baby.tryRatNap();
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
            unitLoc = cat.getLocation();
            if (BabyVision.getBFSValue(unitLoc) >= 1000000) continue;
            unit = cat;
            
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
            unitLoc = enemy.getLocation();
            if (BabyVision.getBFSValue(unitLoc) >= 1000000) continue;
            unit = enemy;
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
            if (BabyVision.getBFSValue(unitLoc) < 1000000) {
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
        

        if (bestMicro.canReach) {
            /*if (bestMicro.canAttackRatKing 
            && EnemyTracker.nearestEnemyKing != null 
            && rc.canTurn()) {
                rc.turn(rc.getLocation().directionTo(EnemyTracker.nearestEnemyKing));
            } else if(rc.canTurn() && !bestMicro.alreadyFacingDir){
                rc.turn(bestMicro.dir);
            }*/

            // TODO: Sometimes we might want to strafe backwards
            if(!bestMicro.alreadyFacingDir && rc.canTurn()) rc.turn(bestMicro.dir);
            if(bestMicro.dir != Direction.CENTER) {
                if(rc.canMove(bestMicro.dir)) {
                    rc.move(bestMicro.dir);
                } else if(rc.canRemoveDirt(bestMicro.loc)) { // Good location to go, but dirt blocking it. We remove it and don't move there yet because we have no action
                    rc.removeDirt(bestMicro.loc);
                }
            } 
            
            // If we can ratnap, it needs to be in vision
            if(bestMicro.canRatNap && bestMicro.alreadyFacingDir && rc.canTurn()) {
                
                if(bestMicro.secondClosestBabyDir != null) rc.turn(bestMicro.secondClosestBabyDir);
            } else if(bestMicro.canAttack > 0 && bestMicro.alreadyFacingDir && rc.canTurn()) {
                rc.turn(bestMicro.closestBabyDir);
            }
            Baby.tryRatNap();

            if (bestMicro.canAttackCat && bestMicro.alreadyFacingDir && rc.canTurn()) {
                Direction dir = rc.getLocation().directionTo(CatManager.nearestCatPart);
                if(dir != Direction.CENTER) rc.turn(dir);
            }
        }

        
        tryThrowRat();

        return true;
    }

    private static void tryThrowRat() throws GameActionException {
        if(rc.getCarrying() == null || !rc.canThrowRat()) return;
        if(rc.getCarrying().getTeam() == team) return; 
        boolean possible = false;
        

        Direction dir = rc.getDirection();
        MapLocation throwDest = rc.getLocation().add(dir);
        if(rc.canSenseLocation(throwDest) && rc.senseMapInfo(throwDest).isPassable() && !rc.canSenseRobotAtLocation(throwDest)) {
            throwDest = throwDest.add(dir);
            if(rc.canSenseLocation(throwDest)) {
                if(rc.canSenseRobotAtLocation(throwDest)) {
                    if(rc.senseRobotAtLocation(throwDest).getTeam() == opponent) {
                        rc.throwRat();
                        return;
                    }
                } else if(!rc.senseMapInfo(throwDest).isPassable()) {
                        rc.throwRat();
                        return;
                } else {
                    possible = true;
                }
            } else if(rc.onTheMap(rc.getLocation().add(dir))) {
                System.out.println("Throwing against wall!");
                rc.throwRat();
                return;
            }
        }

        if(!rc.canTurn()) return;

        dir = dir.rotateLeft();
        
        throwDest = rc.getLocation().add(dir);
        if(rc.canSenseLocation(throwDest) && rc.senseMapInfo(throwDest).isPassable() && !rc.canSenseRobotAtLocation(throwDest)) {
            throwDest = throwDest.add(dir);
            if(rc.canSenseLocation(throwDest)) {
                if(rc.canSenseRobotAtLocation(throwDest)) {
                    if(rc.senseRobotAtLocation(throwDest).getTeam() == opponent) {
                        rc.turn(dir);
                        rc.throwRat();
                        return;
                    }
                } else if(!rc.senseMapInfo(throwDest).isPassable()) {
                        rc.turn(dir);
                        rc.throwRat();
                        return;
                }
            } else if(rc.onTheMap(rc.getLocation().add(dir))) {
                System.out.println("Throwing against wall!");
                rc.turn(dir);
                rc.throwRat();
                return;
            }
        }

        
        
        dir = rc.getDirection().rotateRight();
        
        throwDest = rc.getLocation().add(dir);
        if(rc.canSenseLocation(throwDest) && rc.senseMapInfo(throwDest).isPassable() && !rc.canSenseRobotAtLocation(throwDest)) {
            throwDest = throwDest.add(dir);
            if(rc.canSenseLocation(throwDest)) {
                if(rc.canSenseRobotAtLocation(throwDest)) {
                    if(rc.senseRobotAtLocation(throwDest).getTeam() == opponent) {
                        rc.turn(dir);
                        rc.throwRat();
                        return;
                    }
                } else if(!rc.senseMapInfo(throwDest).isPassable()) {
                        rc.turn(dir);
                        rc.throwRat();
                        return;
                }
            } else if(rc.onTheMap(rc.getLocation().add(dir))) {
                System.out.println("Throwing against wall!");
                rc.turn(dir);
                rc.throwRat();
                return;
            }
        }

        

        if(rc.canThrowRat() && possible) rc.throwRat();
    }

    

    static MapLocation unitLoc;
    static RobotInfo unit;
    static class MicroInfo {
        int inCatVision = 0;
        int closestCatDist = 999;
        boolean canAttackCat = false;

        int inBabiesVision = 0;
        int canAttack = 0;
        int babiesInAttackRange = 0; // How many babies can attack us
        boolean canAttackRatKing = false;
        int closestBabyDist = 999;
        int secondClosestBabyDist = 999;
        Direction closestBabyDir = null; // We need to store second closest so we know which direction to turn after ratnapping/killing
        Direction secondClosestBabyDir = null;
        boolean canRatNap = false;
        int enemyInOurVision = 0;
        int enemyInOurCenter = 0;

        boolean canGetRatNapped = false;

        // These locations are used to turn the robot in the right direction when attacking/ratnapping
        Direction atkDir; 
        
        Direction nextLookDir = null;

        Direction dir;
        MapLocation loc;
        boolean canReach = true;
        boolean alreadyFacingDir = false;
        boolean inAttackRange = false;

        MicroInfo(Direction dir) {
            this.dir = dir;

            loc = rc.getLocation().add(dir);
            if (!rc.canMove(dir) && dir != Direction.CENTER) {
                canReach = false;
            }

            if(rc.getDirection() == dir || dir == Direction.CENTER) alreadyFacingDir = true;
        }

        void updateCat() {
            if (CatManager.canCatSee(unit, loc)) inCatVision++;
            int d = CatManager.getNearestCatPart(unitLoc, loc).distanceSquaredTo(loc);
            if (d < closestCatDist && d <= 20) closestCatDist = d;
            if (d <= 2) canAttackCat = true;
        }

        void updateEnemyBaby() throws GameActionException {
            boolean canSeeEnemy = loc.isWithinDistanceSquared(unitLoc, UnitType.BABY_RAT.visionConeRadiusSquared, dir, 90); //Utils.canBabySee(loc, dir, unitLoc);
            if (canSeeEnemy) enemyInOurVision++;
            boolean canSeeUs = unitLoc.isWithinDistanceSquared(loc, UnitType.BABY_RAT.visionConeRadiusSquared, unit.getDirection(), 90);//Utils.canBabySee(unitLoc, unit.getDirection(), loc);
            if (canSeeUs) inBabiesVision++;
            int dist = unitLoc.distanceSquaredTo(loc);

            if (dist < closestBabyDist) {
                secondClosestBabyDist = closestBabyDist;
                secondClosestBabyDir = closestBabyDir;

                closestBabyDist = dist;
                closestBabyDir = loc.directionTo(unitLoc);
            } else if (dist < secondClosestBabyDist) {
                secondClosestBabyDist = dist;
                secondClosestBabyDir = loc.directionTo(unitLoc);
            }

            if (dist <= 8) {
                if(rc.getHealth() < unit.getHealth() || !canSeeEnemy) {
                    canGetRatNapped = true;
                }
                if (dist <= 2) {
                    babiesInAttackRange++;
                    if(rc.isActionReady() && (alreadyFacingDir || canSeeEnemy)) {
                        canAttack++;
                        atkDir = loc.directionTo(unitLoc);
                        if((rc.getHealth() > unit.getHealth() || !canSeeUs)) {
                            canRatNap = true;
                        }
                    }
                }
            }

            //if(Utils.inCenterBabyVision(loc, dir == Direction.CENTER ? rc.getDirection() : dir, unitLoc)) {
            if(loc.isWithinDistanceSquared(unitLoc, 10) && Utils.babyCenterTable[(dir == Direction.CENTER ? rc.getDirection() : dir).ordinal()].charAt((loc.x - unitLoc.x + 4 ) * 9 + (loc.y - unitLoc.y + 4)) == '1') {
                enemyInOurCenter++;
                //rc.setIndicatorLine(loc, unitLoc, 255, 255, 0);
            }
            
            if (dist < closestBabyDist) {
                closestBabyDist = dist;
            }
        }

        void updateEnemyKing() throws GameActionException {
            int dist = unitLoc.distanceSquaredTo(loc);
            if (dist <= 8) { // 8 gives adjacent squares
                canAttackRatKing = true;
            }
        }


        boolean isBetterThan(MicroInfo M) {
            if (canReach != M.canReach) return canReach ? true : false;;

            if (inCatVision != M.inCatVision) return inCatVision < M.inCatVision;
            if (canAttackCat != M.canAttackCat) return canAttackCat ? true : false;

            // This let's us move+turn to attack
            if(canAttackCat && (alreadyFacingDir != alreadyFacingDir)) return alreadyFacingDir ? true : false;
            

            if (inCatVision > 0 && closestCatDist != M.closestCatDist) return closestCatDist < M.closestCatDist;

            switch(state) {
                case STATE_OFFENSIVE:
                    if (canAttackRatKing != M.canAttackRatKing) return canAttackRatKing ? true : false;
                    
                    if (canGetRatNapped != M.canGetRatNapped) return canGetRatNapped ? false : true;
                    
                    if (canRatNap && !M.canRatNap) return true;
                    if (!canRatNap && M.canRatNap) return false;
                    
                    
                    if (enemyInOurCenter != M.enemyInOurCenter) return enemyInOurCenter > M.enemyInOurCenter;
                    if (enemyInOurVision != M.enemyInOurVision) return enemyInOurVision > M.enemyInOurVision;

                    if (babiesInAttackRange - canAttack != M.babiesInAttackRange - M.canAttack) return babiesInAttackRange - canAttack < M.babiesInAttackRange - M.canAttack;
                    if (canAttack != M.canAttack) return canAttack > M.canAttack;

                    return closestBabyDist <= M.closestBabyDist;
                case STATE_DEFENSIVE:
                    if (canAttackRatKing != M.canAttackRatKing) return canAttackRatKing ? true : false;
                    
                    if (canGetRatNapped != M.canGetRatNapped) return canGetRatNapped ? false : true;
                    if (babiesInAttackRange - canAttack != M.babiesInAttackRange - M.canAttack) return babiesInAttackRange - canAttack < M.babiesInAttackRange - M.canAttack;

                    if (canRatNap && !M.canRatNap) return true;
                    if (!canRatNap && M.canRatNap) return false;

                    if (enemyInOurCenter != M.enemyInOurCenter) return enemyInOurCenter > M.enemyInOurCenter;
                    if (enemyInOurVision != M.enemyInOurVision) return enemyInOurVision > M.enemyInOurVision;


                    return closestBabyDist >= M.closestBabyDist;
            }
            Debug.fail("Impossible");
            return false;
        }
    }
}
