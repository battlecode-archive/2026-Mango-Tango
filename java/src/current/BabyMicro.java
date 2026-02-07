package current;
import battlecode.common.*;

public class BabyMicro extends BaseRobot {

    


    // States for the micro
    private static final int STATE_OFFENSIVE = 1;
    private static final int STATE_DEFENSIVE = 2;
    private static final int STATE_CARRYING = 3;
    private static final int STATE_HOLDING = 4;

    private static int state;
    private static boolean shouldStrafe = false;
    private static boolean shouldChill = false;static MicroInfo microInfos0;static MicroInfo microInfos1;static MicroInfo microInfos2;static MicroInfo microInfos3;static MicroInfo microInfos4;static MicroInfo microInfos5;static MicroInfo microInfos6;static MicroInfo microInfos7;static MicroInfo microInfos8;private static FastIntSet processed = new FastIntSet();

    private static int numSqueakers = 0;

    private static boolean shouldMicro() throws GameActionException {
        if (!(rc.isActionReady() || rc.isMovementReady() || rc.canTurn()) || rc.isBeingCarried()) return false;

        // Cheese strats: if opponents king is stuck we don't dig it out.
        if(EnemyTracker.roundLastSeenEnemyBaby == 0 && EnemyTracker.nearestEnemyKing != null && EnemyTracker.nearestEnemyKing.isWithinDistanceSquared(rc.getLocation(), 18)) {
            System.out.println("Enemy king stuck, don't dig out!!");
            return false;
        }
        
        //if (rc.getCarrying() != null && rc.getCarrying().getTeam() == opponent) return true;
        // If any enemy is within attacking range
        //if (EnemyTracker.nearestEnemyBaby != null) rc.setIndicatorLine(rc.getLocation(), EnemyTracker.nearestEnemyBaby, 255, 255, 255);
        for (RobotInfo enemy : enemies) {
            MapLocation loc = enemy.getLocation();
            if (BabyVision.getBFSValue(loc) >= 1000000) continue;
            //if(enemy.getType() == UnitType.RAT_KING) loc = Utils.getNearestKingPart(loc);
            if(enemy.getType() == UnitType.RAT_KING && rc.getLocation().distanceSquaredTo(Utils.getNearestKingPart(loc)) <= 8) {
                //Debug.addIndicatorString("KingMicro ");
                return true;
            }
            int d = rc.getLocation().distanceSquaredTo(loc);
            if(d > 0) {
                //Debug.addIndicatorString("EnemyMicro ");
                return true;
            }
        }
        
        if(Comms.numGhosts > 0) return true;


        // Micro shouldn't enable on cats because we BFS around it
        
        if (CatManager.nearestCat != null 
        && (CatManager.nearestCatPart.distanceSquaredTo(rc.getLocation()) <= 8 || CatManager.nearestCat.getLocation().isWithinDistanceSquared(rc.getLocation(), UnitType.CAT.visionConeRadiusSquared, CatManager.nearestCat.getDirection(), 180, true)) && BabyVision.getBFSValue(CatManager.nearestCatPart) < 1000000) {
            //Debug.addIndicatorString("CatMicro ");
            return true;
        }
        

        /*if (CatManager.nearestCat != null 
        && (CatManager.canCatSee(CatManager.nearestCat, rc.getLocation()))) {
            Debug.addIndicatorString("CatMicro ");
            return true;
        }*/


        /*if(nearestEnemyKing != null 
        && rc.getLocation().distanceSquaredTo(Utils.getNearestKingPart(nearestEnemyKing)) <= 8 
        && !rc.canSenseLocation(nearestEnemyKing)) return true;*/

        return false;
    }

    public static boolean tryMicro() throws GameActionException {
        if(!shouldMicro()) return false;

        // If we lost know about enemy that we can not see, turn towards it
        if (rc.canTurn() && EnemyTracker.nearestEnemyKing == null && enemies.length == 0) {
            if(EnemyTracker.nearestEnemyBaby != null) {

                Direction nearDir = rc.getLocation().directionTo(EnemyTracker.nearestEnemyBaby);
                if (!rc.getDirection().equals(nearDir) && nearDir != Direction.CENTER) {
                    rc.turn(nearDir);
                    EnemyTracker.update();
                }
            } else if (cats.length == 0 && CatManager.nearestCat != null) {
                Direction nearDir = rc.getLocation().directionTo(CatManager.nearestCatPart);
                if (!rc.getDirection().equals(nearDir) && nearDir != Direction.CENTER) {
                    rc.turn(nearDir);
                    EnemyTracker.update();
                }
            }
        }
        // Try ratnap
        Baby.tryThrowRat();
        Baby.tryRatNap();
        Baby.tryAttack();

        // Reset micros
        microInfos0 = new MicroInfo(Direction.CENTER);
        microInfos1 = new MicroInfo(Direction.NORTH);
        microInfos2 = new MicroInfo(Direction.NORTHEAST);
        microInfos3 = new MicroInfo(Direction.EAST);
        microInfos4 = new MicroInfo(Direction.SOUTHEAST);
        microInfos5 = new MicroInfo(Direction.SOUTH);
        microInfos6 = new MicroInfo(Direction.SOUTHWEST);
        microInfos7 = new MicroInfo(Direction.WEST);
        microInfos8 = new MicroInfo(Direction.NORTHWEST);
        

        boolean noCat = true;
        for(RobotInfo cat : cats) {
            unitLoc = cat.getLocation();
            if (BabyVision.getBFSValue(unitLoc) >= 1000000) continue;
            unit = cat;
            
            microInfos0.updateCat();
            microInfos1.updateCat();
            microInfos2.updateCat();
            microInfos3.updateCat();
            microInfos4.updateCat();
            microInfos5.updateCat();
            microInfos6.updateCat();
            microInfos7.updateCat();
            microInfos8.updateCat();
            
            noCat = false;
        }

        if (CatManager.nearestCat != null && noCat) {
            unit = CatManager.nearestCat;
            unitLoc = unit.getLocation();
            if (BabyVision.getBFSValue(unitLoc) < 1000000) {
                microInfos0.updateCat();
                microInfos1.updateCat();
                microInfos2.updateCat();
                microInfos3.updateCat();
                microInfos4.updateCat();
                microInfos5.updateCat();
                microInfos6.updateCat();
                microInfos7.updateCat();
                microInfos8.updateCat();
                
            }
        }

        MapLocation myLoc = rc.getLocation();
        int mostHealth = 0;
        for (int i = enemies.length; --i >= 0;) {
            if(Clock.getBytecodesLeft() < Constants.MICRO_MIN_BYTECODE_REMAINING) {
                System.out.println("Using too many byte code!");
                break;
            }
            unit = enemies[i];
            if (rc.getCarrying() != null && rc.getCarrying().getID() == unit.getID()) continue;
            unitLoc = unit.getLocation();
            //if(EnemyTracker.nearestVisibleBaby.equals(unitLoc)) continue;
            if (BabyVision.getBFSValue(unitLoc) >= 1000000) continue;
            rc.setIndicatorLine(rc.getLocation(), unitLoc, 255, 255, 0);
            if(unit.getType() == UnitType.RAT_KING) {
                unitLoc = Utils.getNearestKingPart(unitLoc);
                microInfos0.updateEnemyKing();
                microInfos1.updateEnemyKing();
                microInfos2.updateEnemyKing();
                microInfos3.updateEnemyKing();
                microInfos4.updateEnemyKing();
                microInfos5.updateEnemyKing();
                microInfos6.updateEnemyKing();
                microInfos7.updateEnemyKing();
                microInfos8.updateEnemyKing();
                
            } else {
                microInfos0.updateEnemyBaby();
                microInfos1.updateEnemyBaby();
                microInfos2.updateEnemyBaby();
                microInfos3.updateEnemyBaby();
                microInfos4.updateEnemyBaby();
                microInfos5.updateEnemyBaby();
                microInfos6.updateEnemyBaby();
                microInfos7.updateEnemyBaby();
                microInfos8.updateEnemyBaby();
                
            }
        }
        

        
        processed.clear();
        

        
        for(Message msg : rc.readSqueaks(roundNum)) {
            if(Clock.getBytecodesLeft() < Constants.MICRO_MIN_BYTECODE_REMAINING) {
                System.out.println("Using too many byte code!");
                break;
            }
            
            numSqueakers++;
            //rc.setIndicatorLine(rc.getLocation(), msg.getSource(), 0, 150, 200);
            
            int message = msg.getBytes();
            switch(message & 7) {
                case 4: // Nearenemy
                    unitLoc = Utils.intToLoc((message >>> 3) & 4095);
                    unitHealth = UnitType.BABY_RAT.health;
                    if(processed.add((message >>> 15) & 65535) && !rc.canSenseLocation(unitLoc) && rc.getLocation().isWithinDistanceSquared(unitLoc, rc.getType().visionConeRadiusSquared) && BabyVision.getBFSValue(unitLoc) < 1000000) {
                        rc.setIndicatorLine(rc.getLocation(), unitLoc, 255, 0, 0);
                        //System.out.println("Ghost!");
                        microInfos0.updateEnemyGhost();
                        microInfos1.updateEnemyGhost();
                        microInfos2.updateEnemyGhost();
                        microInfos3.updateEnemyGhost();
                        microInfos4.updateEnemyGhost();
                        microInfos5.updateEnemyGhost();
                        microInfos6.updateEnemyGhost();
                        microInfos7.updateEnemyGhost();
                        microInfos8.updateEnemyGhost();
                        
                    }
                    break;
            }
        }
        
        
        for(Message msg : rc.readSqueaks(roundNum-1)) {
            if(Clock.getBytecodesLeft() < Constants.MICRO_MIN_BYTECODE_REMAINING) {
                System.out.println("Using too many byte code!");
                break;
            }
            
            int message = msg.getBytes();
            switch(message & 7) {
                case 4: // Nearenemy
                    unitLoc = Utils.intToLoc((message >>> 3) & 4095);
                    unitHealth = UnitType.BABY_RAT.health;
                    if(processed.add((message >>> 15) & 65535) && !rc.canSenseLocation(unitLoc) && rc.getLocation().isWithinDistanceSquared(unitLoc, rc.getType().visionConeRadiusSquared) && BabyVision.getBFSValue(unitLoc) < 1000000) {
                        rc.setIndicatorLine(rc.getLocation(), unitLoc, 255, 0, 0);
                        //System.out.println("Ghost!");
                        microInfos0.updateEnemyGhost();
                        microInfos1.updateEnemyGhost();
                        microInfos2.updateEnemyGhost();
                        microInfos3.updateEnemyGhost();
                        microInfos4.updateEnemyGhost();
                        microInfos5.updateEnemyGhost();
                        microInfos6.updateEnemyGhost();
                        microInfos7.updateEnemyGhost();
                        microInfos8.updateEnemyGhost();
                        
                    }
                    break;
            }
        }
        

        // Check cached enemies
        if(EnemyTracker.nearestEnemyKing != null && !rc.canSenseLocation(EnemyTracker.nearestEnemyKing)) {
            unitLoc = Utils.getNearestKingPart(EnemyTracker.nearestEnemyKing);
            if (BabyVision.getBFSValue(unitLoc) < 1000000) {
                microInfos0.updateEnemyKing();
                microInfos1.updateEnemyKing();
                microInfos2.updateEnemyKing();
                microInfos3.updateEnemyKing();
                microInfos4.updateEnemyKing();
                microInfos5.updateEnemyKing();
                microInfos6.updateEnemyKing();
                microInfos7.updateEnemyKing();
                microInfos8.updateEnemyKing();
                
            }
        }
        microInfos0.finalCheck();
        microInfos1.finalCheck();
        microInfos2.finalCheck();
        microInfos3.finalCheck();
        microInfos4.finalCheck();
        microInfos5.finalCheck();
        microInfos6.finalCheck();
        microInfos7.finalCheck();
        microInfos8.finalCheck();
        
        

        shouldChill = rc.getMovementCooldownTurns() > 0; // Is it benefical to chill and reset movement cooldown?

        // Determines if we will be able to move the turn after strafing
        shouldStrafe = (rc.getMovementCooldownTurns() + GameConstants.MOVE_STRAFE_COOLDOWN + 10*((double) rc.getRawCheese()*GameConstants.CHEESE_COOLDOWN_PENALTY)) < 20;
        
        if(rc.getCarrying() != null) {
            if(rc.getCarrying().getTeam() == team) {
                //System.out.println("Carrying teammate during micro!!!!!!!!!!!!!!");
            }
            
            Debug.addIndicatorString("CarryMicro");
            

            state = STATE_CARRYING;
        } else if(rc.isActionReady() 
            && (rc.getHealth() > 20 || Baby.nearestRatKing.isWithinDistanceSquared(rc.getLocation(), 20)) 
            && (rc.getMovementCooldownTurns() + 1.0 + 10*((double) rc.getRawCheese()*GameConstants.CHEESE_COOLDOWN_PENALTY) < 20)
            && rc.canTurn()) {
            Debug.addIndicatorString("cool=" + (int)(rc.getMovementCooldownTurns() + 10.0*((double)1.0 + rc.getRawCheese()*GameConstants.CHEESE_COOLDOWN_PENALTY)));
            state = STATE_OFFENSIVE;
            //if (enemies.length - allies.length > 2) state = STATE_HOLDING;
            
            Debug.addIndicatorString("OffenseMicro ");
            
        } else {
            state = STATE_DEFENSIVE;
            
            Debug.addIndicatorString("DefenseMicro");
            
        }

        MicroInfo bestMicro = microInfos8;
        if(microInfos0.isBetterThan(bestMicro)) bestMicro = microInfos0;
        if(microInfos1.isBetterThan(bestMicro)) bestMicro = microInfos1;
        if(microInfos2.isBetterThan(bestMicro)) bestMicro = microInfos2;
        if(microInfos3.isBetterThan(bestMicro)) bestMicro = microInfos3;
        if(microInfos4.isBetterThan(bestMicro)) bestMicro = microInfos4;
        if(microInfos5.isBetterThan(bestMicro)) bestMicro = microInfos5;
        if(microInfos6.isBetterThan(bestMicro)) bestMicro = microInfos6;
        if(microInfos7.isBetterThan(bestMicro)) bestMicro = microInfos7;
        


        boolean shouldUpdate = rc.isActionReady();

        if(bestMicro.canGetRatNapped > 0) {
            tryDropTrap();
             
            Debug.addIndicatorString("GettingNapped" + bestMicro.canRatNap);
            
        }


        // 
        if (bestMicro.needDig) {
            if(rc.canRemoveDirt(bestMicro.loc)) {
                
                
                //if(EnemyTracker.nearestEnemyKing != null) System.out.println("Digging!," + EnemyTracker.nearestEnemyKing.distanceSquaredTo(bestMicro.loc) + "," + EnemyTracker.roundLastSeenEnemyBaby);
                rc.removeDirt(bestMicro.loc);

                Debug.addIndicatorString("dig:" + bestMicro.canAttack);
            }
        }

        int nextCooldownTrap = (int)(TrapType.RAT_TRAP.actionCooldown + rc.getActionCooldownTurns() + 10.0*((double)rc.getRawCheese()*GameConstants.CHEESE_COOLDOWN_PENALTY));
        if (bestMicro.canRatNap==0 && (!(state == STATE_CARRYING && bestMicro.throwAt != null && rc.isActionReady()) || bestMicro.canBeAttackedNext > 0 && nextCooldownTrap < 20)) {
            Baby.tryAttack();
            tryPlaceCatTrap();
            if (bestMicro.closestBabyHealth >= rc.getHealth()) tryDropTrap();
            
        }

        shouldUpdate = shouldUpdate && !rc.isActionReady();
        if(shouldUpdate) {
            //state = STATE_HOLD;
            bestMicro = microInfos8;
            bestMicro.resetAfterAction();
            microInfos0.resetAfterAction();
            if(microInfos0.isBetterThan(bestMicro)) bestMicro = microInfos0;
            microInfos1.resetAfterAction();
            if(microInfos1.isBetterThan(bestMicro)) bestMicro = microInfos1;
            microInfos2.resetAfterAction();
            if(microInfos2.isBetterThan(bestMicro)) bestMicro = microInfos2;
            microInfos3.resetAfterAction();
            if(microInfos3.isBetterThan(bestMicro)) bestMicro = microInfos3;
            microInfos4.resetAfterAction();
            if(microInfos4.isBetterThan(bestMicro)) bestMicro = microInfos4;
            microInfos5.resetAfterAction();
            if(microInfos5.isBetterThan(bestMicro)) bestMicro = microInfos5;
            microInfos6.resetAfterAction();
            if(microInfos6.isBetterThan(bestMicro)) bestMicro = microInfos6;
            microInfos7.resetAfterAction();
            if(microInfos7.isBetterThan(bestMicro)) bestMicro = microInfos7;
            
            Debug.addIndicatorString("updatingtrap" + bestMicro.canAttack);
        }

        
        
        if (bestMicro.canReach) {
            

            // We strafe if we have risk of getting ratnapped or we can ratnap, and if we are retreating
            int dirDelta = Math.abs(rc.getDirection().ordinal() - bestMicro.dir.ordinal());
            dirDelta = Math.min(dirDelta, 8 - dirDelta);
            if(!bestMicro.alreadyFacingDir 
                && !(bestMicro.needStrafe || (state == STATE_CARRYING && bestMicro.throwAt != null && bestMicro.throwAt != bestMicro.dir) || (dirDelta >= 3 && bestMicro.enemyInOurVision == 0 && enemies.length > 0)) 
                && rc.canTurn()) {
                Debug.addIndicatorString("Lookdelta=" + dirDelta);
                rc.turn(bestMicro.dir);
            } else {
                //if(!bestMicro.alreadyFacingDir && rc.canTurn()) System.out.println("Strafing!" + bestMicro.needStrafe);
                //if(bestMicro.needStrafe) System.out.println("Strafedefense!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!");
            }


            if(bestMicro.dir != Direction.CENTER) {
                if(rc.canMove(bestMicro.dir)) {
                    rc.move(bestMicro.dir);
                } else {
                    System.out.println("Micro could not move!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!");
                }
            }

            Baby.tryThrowRat();
            Baby.tryRatNap();

            if(!rc.canTurn()) return true; // Nothing left to micro so exit out
            Direction bestTurn = null;

            int numValidDirs = Integer.bitCount(bestMicro.escapeMask);
            int first = Integer.numberOfTrailingZeros(bestMicro.escapeMask);
            if(0 < numValidDirs && numValidDirs <= 2) {
                bestTurn = Direction.values()[first];
            }

            // Offensive against cat
            if (bestTurn == null && bestMicro.closestCatDist < 999 && bestMicro.alreadyFacingDir) {
                Direction dir = rc.getLocation().directionTo(CatManager.nearestCatPart);
                if(dir != Direction.CENTER) bestTurn = dir;
            }

            // Turn to closest baby to reduce possibility of getting ratnapped
            if(bestTurn == null && bestMicro.closestBabyDir != null) {
                if (bestMicro.closestBabyDir != Direction.CENTER) bestTurn = bestMicro.closestBabyDir;
                else if (bestMicro.secondClosestBabyDir != null && bestMicro.secondClosestBabyDir != Direction.CENTER) bestTurn = bestMicro.secondClosestBabyDir;
            }

            if(bestTurn == null && EnemyTracker.nearestEnemyKing != null && bestMicro.loc.isWithinDistanceSquared(EnemyTracker.nearestEnemyKing, 20)) {
                bestTurn = bestMicro.loc.directionTo(EnemyTracker.nearestEnemyKing);
            }

            if(bestTurn != null && bestTurn != Direction.CENTER) {
                rc.turn(bestTurn);
                Baby.tryThrowRat();
                Baby.tryRatNap();
            }

            if(EnemyTracker.nearestEnemyKingPart != null && EnemyTracker.nearestEnemyKingPart.isWithinDistanceSquared(rc.getLocation(), 8)) {
                tryDropTrap();
            }
        }

        

        return true;
    }

    // Use micro stuff to place trap
    public static void tryDropTrap() throws GameActionException {
        if (!rc.isActionReady() 
            || (EnemyTracker.nearestEnemyBaby == null && EnemyTracker.nearestEnemyKingPart == null) 
            || !Constants.USE_TRAPS 
            || Globals.spendableCheese < TrapType.RAT_TRAP.buildCost) return;
        Debug.addIndicatorString("Trapping");
        MapLocation target = EnemyTracker.nearestEnemyBaby;
        if (EnemyTracker.nearestEnemyKingPart != null) {
            target = EnemyTracker.nearestEnemyKingPart;
        } else {
            if (EnemyTracker.nearestEnemyBabyHealth < rc.getHealth()) return; 
        }

        if(!target.isWithinDistanceSquared(rc.getLocation(), 8)) return;
        
        int trapCount = 0;
        Direction dir = rc.getLocation().directionTo(target);
        MapLocation loc = rc.getLocation().add(dir);
        MapLocation trapPlacement = null;
        if (rc.canSenseLocation(loc) && rc.senseMapInfo(loc).getTrap() == TrapType.RAT_TRAP) trapCount++;
        if (trapPlacement == null && loc.isWithinDistanceSquared(target, Constants.BABY_BUILD_TRAP_DIST) && rc.canPlaceRatTrap(loc)) {
            trapPlacement = loc;
        }
        /*loc = rc.getLocation().add(dir.rotateLeft());
        if (rc.canSenseLocation(loc) && rc.senseMapInfo(loc).getTrap() == TrapType.RAT_TRAP) trapCount++;
        if (trapPlacement == null && loc.isWithinDistanceSquared(target, Constants.BABY_BUILD_TRAP_DIST) && rc.canPlaceRatTrap(loc)) {
            trapPlacement = loc;
        }
        loc = rc.getLocation().add(dir.rotateRight());
        if (rc.canSenseLocation(loc) && rc.senseMapInfo(loc).getTrap() == TrapType.RAT_TRAP) trapCount++;
        if (trapPlacement == null && loc.isWithinDistanceSquared(target, Constants.BABY_BUILD_TRAP_DIST) && rc.canPlaceRatTrap(loc)) {
            trapPlacement = loc;
        }*/

        if(trapPlacement != null) {
            rc.placeRatTrap(trapPlacement);
        }
    }

    static MapLocation unitLoc;
    static RobotInfo unit;
    static int unitHealth;
    static class MicroInfo {
        int inCatVision = 0;
        int closestCatDist = 999;
        int catAttackRange = 0;
        int canAttackCat = 0;
        
        int inBabiesVision = 0;
        int canAttack = 0;
        int babiesInAttackRange = 0; // How many babies can attack us
        int canBeAttackedNext = 0;
        int closestBabyHealth = 0;

        boolean canAttackRatKing = false;
        int closestBabyDist = 999;
        int secondClosestBabyDist = 999;
        Direction closestBabyDir = null; // We need to store second closest so we know which direction to turn after ratnapping/killing
        Direction secondClosestBabyDir = null;
        int canRatNap = 0;
        int enemyInOurVision = 0;
        boolean needStrafe = false; // True if we can not see the enemy unless we strafe
        Direction throwAt = null;
        int escapeMask = 0xFF;
        boolean actionUsed = false; // This is used for rat nap detection

        int canGetRatNapped = 0; // This is if we can not prevent a ratnap

        boolean needDig = false;
        Direction dir;
        MapLocation loc;
        boolean canReach = false;
        boolean alreadyFacingDir = false;

        MicroInfo(Direction dir) {
            this.dir = dir;

            loc = rc.getLocation().add(dir);
            if (rc.canMove(dir) || dir == Direction.CENTER) {
                canReach = true;
            } else if (rc.canRemoveDirt(loc) && Comms.numSqueakers > 5) { // Digging is very dangerous so only do it when allies nearby
                canReach = true;
                needDig = true;
            }

            if (rc.getDirection() == dir || dir == Direction.CENTER) alreadyFacingDir = true;
        }

        void resetAfterAction() {
            canReach = dir == Direction.CENTER || rc.canMove(dir);
            needDig = false;
            canAttack = 0;
            catAttackRange = 0;
            canAttackRatKing = false;
            canRatNap = 0;
        }

        void updateCat() {
            if (!canReach) return;
            if (unitLoc.isWithinDistanceSquared(loc, UnitType.CAT.visionConeRadiusSquared, unit.getDirection(), 180, true)) inCatVision++;
            int d = CatManager.getNearestCatPart(unitLoc, loc).distanceSquaredTo(loc);
            if (d < closestCatDist && d <= 20) closestCatDist = d;
            if (d <= 2) canAttackCat++;
        }

        
        void updateEnemyBaby() throws GameActionException {
            if (!canReach) return;

            int dist = unitLoc.distanceSquaredTo(loc);
            if (dist < closestBabyDist) {
                secondClosestBabyDist = closestBabyDist;
                secondClosestBabyDir = closestBabyDir;

                
                closestBabyHealth = unit.getHealth();
                

                closestBabyDist = dist;
                closestBabyDir = loc.directionTo(unitLoc);
            } else if (dist < secondClosestBabyDist) {
                secondClosestBabyDist = dist;
                secondClosestBabyDir = loc.directionTo(unitLoc);
            }
            
            boolean canSeeEnemy = loc.isWithinDistanceSquared(unitLoc, UnitType.BABY_RAT.visionConeRadiusSquared, dir, 90); // Can see enemy without strafing
            

            // Can see enemy only by strafing
            boolean canSeeEnemyStrafe = loc.isWithinDistanceSquared(unitLoc, UnitType.BABY_RAT.visionConeRadiusSquared); 
            if (canSeeEnemyStrafe) {
                enemyInOurVision++;
                if(canSeeEnemy || alreadyFacingDir) canSeeEnemyStrafe = false;
            }

            
            boolean canSeeUs = unitLoc.isWithinDistanceSquared(loc, UnitType.BABY_RAT.visionConeRadiusSquared, unit.getDirection(), 90); // Enemy can see us
            
            if (canSeeUs) inBabiesVision++;

            

            if (dist <= 8) {
                canBeAttackedNext++;

                // Masks the forced directions to avoid ratnapping
                int dirMask = 1 << (loc.directionTo(unitLoc).ordinal());
                

                boolean gettingNappedByHealth = false;

                
                int healthDiff = unit.getHealth() - rc.getHealth();
                // This guarantees that we can get ratnapped
                if(unit.getCarryingRobot() == null && (healthDiff > 0)) {
                    gettingNappedByHealth = true;
                }
                

                // This branches into all special cases of distances
                switch(unitLoc.x - loc.x) {
                    
                    case -2:
                    switch(unitLoc.y - loc.y) {
                    
                        case -2:
                        if (rc.getCarrying() != null) {
                                throwAt = loc.directionTo(unitLoc);
                                gettingNappedByHealth = false; // TODO: Need to calculate if collateral damage is enough. Might not be worth it though since we do a lot of damage to both units
                                actionUsed = true; // TODO: actionUsed does not actually solve the problem for ratnap
                                System.out.println("Can throw!");
                            }
                            // If enemy is carrying a robot then they can attack with a throw doing a lot of damage (add two)
                            
                            if(unit.getCarryingRobot() != null) babiesInAttackRange+=2;
                            break;
                    
                        case -1:
                         // If they have this distance, there are two feasible look dirs
                            dirMask |= 1 << Direction.WEST.ordinal();break;
                    
                        case 0:
                        if (rc.getCarrying() != null) {
                                throwAt = loc.directionTo(unitLoc);
                                gettingNappedByHealth = false; // TODO: Need to calculate if collateral damage is enough. Might not be worth it though since we do a lot of damage to both units
                                actionUsed = true; // TODO: actionUsed does not actually solve the problem for ratnap
                                System.out.println("Can throw!");
                            }
                            // If enemy is carrying a robot then they can attack with a throw doing a lot of damage (add two)
                            
                            if(unit.getCarryingRobot() != null) babiesInAttackRange+=2;
                            break;
                    
                        case 1:
                         // If they have this distance, there are two feasible look dirs
                            dirMask |= 1 << Direction.WEST.ordinal();break;
                    
                        case 2:
                        if (rc.getCarrying() != null) {
                                throwAt = loc.directionTo(unitLoc);
                                gettingNappedByHealth = false; // TODO: Need to calculate if collateral damage is enough. Might not be worth it though since we do a lot of damage to both units
                                actionUsed = true; // TODO: actionUsed does not actually solve the problem for ratnap
                                System.out.println("Can throw!");
                            }
                            // If enemy is carrying a robot then they can attack with a throw doing a lot of damage (add two)
                            
                            if(unit.getCarryingRobot() != null) babiesInAttackRange+=2;
                            break;
                    
                    }
                    break;
                    
                    case -1:
                    switch(unitLoc.y - loc.y) {
                    
                        case -2:
                         // If they have this distance, there are two feasible look dirs
                            dirMask |= 1 << Direction.SOUTH.ordinal();break;
                    
                        case -1:
                        // There is no turning loc that can save us from two near enemies from ratnapping us
                            babiesInAttackRange++;

                            if(!alreadyFacingDir && closestBabyDir.opposite() != dir) {
                                //needStrafe = true;
                            }

                            if(rc.isActionReady() && !needDig) {
                                canAttack++;
                                // TODO: can kill


                                if(!actionUsed && (healthDiff < 0 || !canSeeUs)) {
                                    canRatNap++;
                                    gettingNappedByHealth = false; // If we can ratnap first then they can not ratnap us
                                    //dirMask = 0xFF;
                                    actionUsed = true;
                                } else if (!actionUsed && dist == 2 
                                            && healthDiff > 0 
                                            && (healthDiff-11)*(healthDiff-11)+1 <= Constants.SPONSOR_ATTACK_DURING_STABILITY) { // If can match

                                    gettingNappedByHealth = false; // If we are diagonal and can match the health then we are not getting napped
                                    //dirMask = 0xFF;
                                    actionUsed = true;
                                }
                            }break;
                    
                        case 0:
                        // A rat can always flank and ratnap at distance 1
                            // oxo
                            // xRx
                            // oxo
                            
                            if (unit.getCarryingRobot() == null) dirMask = 0;
                            // There is no turning loc that can save us from two near enemies from ratnapping us
                            babiesInAttackRange++;

                            if(!alreadyFacingDir && closestBabyDir.opposite() != dir) {
                                //needStrafe = true;
                            }

                            if(rc.isActionReady() && !needDig) {
                                canAttack++;
                                // TODO: can kill


                                if(!actionUsed && (healthDiff < 0 || !canSeeUs)) {
                                    canRatNap++;
                                    gettingNappedByHealth = false; // If we can ratnap first then they can not ratnap us
                                    //dirMask = 0xFF;
                                    actionUsed = true;
                                } else if (!actionUsed && dist == 2 
                                            && healthDiff > 0 
                                            && (healthDiff-11)*(healthDiff-11)+1 <= Constants.SPONSOR_ATTACK_DURING_STABILITY) { // If can match

                                    gettingNappedByHealth = false; // If we are diagonal and can match the health then we are not getting napped
                                    //dirMask = 0xFF;
                                    actionUsed = true;
                                }
                            }break;
                    
                        case 1:
                        // There is no turning loc that can save us from two near enemies from ratnapping us
                            babiesInAttackRange++;

                            if(!alreadyFacingDir && closestBabyDir.opposite() != dir) {
                                //needStrafe = true;
                            }

                            if(rc.isActionReady() && !needDig) {
                                canAttack++;
                                // TODO: can kill


                                if(!actionUsed && (healthDiff < 0 || !canSeeUs)) {
                                    canRatNap++;
                                    gettingNappedByHealth = false; // If we can ratnap first then they can not ratnap us
                                    //dirMask = 0xFF;
                                    actionUsed = true;
                                } else if (!actionUsed && dist == 2 
                                            && healthDiff > 0 
                                            && (healthDiff-11)*(healthDiff-11)+1 <= Constants.SPONSOR_ATTACK_DURING_STABILITY) { // If can match

                                    gettingNappedByHealth = false; // If we are diagonal and can match the health then we are not getting napped
                                    //dirMask = 0xFF;
                                    actionUsed = true;
                                }
                            }break;
                    
                        case 2:
                         // If they have this distance, there are two feasible look dirs
                            dirMask |= 1 << Direction.NORTH.ordinal();break;
                    
                    }
                    break;
                    
                    case 0:
                    switch(unitLoc.y - loc.y) {
                    
                        case -2:
                        if (rc.getCarrying() != null) {
                                throwAt = loc.directionTo(unitLoc);
                                gettingNappedByHealth = false; // TODO: Need to calculate if collateral damage is enough. Might not be worth it though since we do a lot of damage to both units
                                actionUsed = true; // TODO: actionUsed does not actually solve the problem for ratnap
                                System.out.println("Can throw!");
                            }
                            // If enemy is carrying a robot then they can attack with a throw doing a lot of damage (add two)
                            
                            if(unit.getCarryingRobot() != null) babiesInAttackRange+=2;
                            break;
                    
                        case -1:
                        // A rat can always flank and ratnap at distance 1
                            // oxo
                            // xRx
                            // oxo
                            
                            if (unit.getCarryingRobot() == null) dirMask = 0;
                            // There is no turning loc that can save us from two near enemies from ratnapping us
                            babiesInAttackRange++;

                            if(!alreadyFacingDir && closestBabyDir.opposite() != dir) {
                                //needStrafe = true;
                            }

                            if(rc.isActionReady() && !needDig) {
                                canAttack++;
                                // TODO: can kill


                                if(!actionUsed && (healthDiff < 0 || !canSeeUs)) {
                                    canRatNap++;
                                    gettingNappedByHealth = false; // If we can ratnap first then they can not ratnap us
                                    //dirMask = 0xFF;
                                    actionUsed = true;
                                } else if (!actionUsed && dist == 2 
                                            && healthDiff > 0 
                                            && (healthDiff-11)*(healthDiff-11)+1 <= Constants.SPONSOR_ATTACK_DURING_STABILITY) { // If can match

                                    gettingNappedByHealth = false; // If we are diagonal and can match the health then we are not getting napped
                                    //dirMask = 0xFF;
                                    actionUsed = true;
                                }
                            }break;
                    
                        case 0:
                        // There is no turning loc that can save us from two near enemies from ratnapping us
                            babiesInAttackRange++;

                            if(!alreadyFacingDir && closestBabyDir.opposite() != dir) {
                                //needStrafe = true;
                            }

                            if(rc.isActionReady() && !needDig) {
                                canAttack++;
                                // TODO: can kill


                                if(!actionUsed && (healthDiff < 0 || !canSeeUs)) {
                                    canRatNap++;
                                    gettingNappedByHealth = false; // If we can ratnap first then they can not ratnap us
                                    //dirMask = 0xFF;
                                    actionUsed = true;
                                } else if (!actionUsed && dist == 2 
                                            && healthDiff > 0 
                                            && (healthDiff-11)*(healthDiff-11)+1 <= Constants.SPONSOR_ATTACK_DURING_STABILITY) { // If can match

                                    gettingNappedByHealth = false; // If we are diagonal and can match the health then we are not getting napped
                                    //dirMask = 0xFF;
                                    actionUsed = true;
                                }
                            }break;
                    
                        case 1:
                        // A rat can always flank and ratnap at distance 1
                            // oxo
                            // xRx
                            // oxo
                            
                            if (unit.getCarryingRobot() == null) dirMask = 0;
                            // There is no turning loc that can save us from two near enemies from ratnapping us
                            babiesInAttackRange++;

                            if(!alreadyFacingDir && closestBabyDir.opposite() != dir) {
                                //needStrafe = true;
                            }

                            if(rc.isActionReady() && !needDig) {
                                canAttack++;
                                // TODO: can kill


                                if(!actionUsed && (healthDiff < 0 || !canSeeUs)) {
                                    canRatNap++;
                                    gettingNappedByHealth = false; // If we can ratnap first then they can not ratnap us
                                    //dirMask = 0xFF;
                                    actionUsed = true;
                                } else if (!actionUsed && dist == 2 
                                            && healthDiff > 0 
                                            && (healthDiff-11)*(healthDiff-11)+1 <= Constants.SPONSOR_ATTACK_DURING_STABILITY) { // If can match

                                    gettingNappedByHealth = false; // If we are diagonal and can match the health then we are not getting napped
                                    //dirMask = 0xFF;
                                    actionUsed = true;
                                }
                            }break;
                    
                        case 2:
                        if (rc.getCarrying() != null) {
                                throwAt = loc.directionTo(unitLoc);
                                gettingNappedByHealth = false; // TODO: Need to calculate if collateral damage is enough. Might not be worth it though since we do a lot of damage to both units
                                actionUsed = true; // TODO: actionUsed does not actually solve the problem for ratnap
                                System.out.println("Can throw!");
                            }
                            // If enemy is carrying a robot then they can attack with a throw doing a lot of damage (add two)
                            
                            if(unit.getCarryingRobot() != null) babiesInAttackRange+=2;
                            break;
                    
                    }
                    break;
                    
                    case 1:
                    switch(unitLoc.y - loc.y) {
                    
                        case -2:
                         // If they have this distance, there are two feasible look dirs
                            dirMask |= 1 << Direction.SOUTH.ordinal();break;
                    
                        case -1:
                        // There is no turning loc that can save us from two near enemies from ratnapping us
                            babiesInAttackRange++;

                            if(!alreadyFacingDir && closestBabyDir.opposite() != dir) {
                                //needStrafe = true;
                            }

                            if(rc.isActionReady() && !needDig) {
                                canAttack++;
                                // TODO: can kill


                                if(!actionUsed && (healthDiff < 0 || !canSeeUs)) {
                                    canRatNap++;
                                    gettingNappedByHealth = false; // If we can ratnap first then they can not ratnap us
                                    //dirMask = 0xFF;
                                    actionUsed = true;
                                } else if (!actionUsed && dist == 2 
                                            && healthDiff > 0 
                                            && (healthDiff-11)*(healthDiff-11)+1 <= Constants.SPONSOR_ATTACK_DURING_STABILITY) { // If can match

                                    gettingNappedByHealth = false; // If we are diagonal and can match the health then we are not getting napped
                                    //dirMask = 0xFF;
                                    actionUsed = true;
                                }
                            }break;
                    
                        case 0:
                        // A rat can always flank and ratnap at distance 1
                            // oxo
                            // xRx
                            // oxo
                            
                            if (unit.getCarryingRobot() == null) dirMask = 0;
                            // There is no turning loc that can save us from two near enemies from ratnapping us
                            babiesInAttackRange++;

                            if(!alreadyFacingDir && closestBabyDir.opposite() != dir) {
                                //needStrafe = true;
                            }

                            if(rc.isActionReady() && !needDig) {
                                canAttack++;
                                // TODO: can kill


                                if(!actionUsed && (healthDiff < 0 || !canSeeUs)) {
                                    canRatNap++;
                                    gettingNappedByHealth = false; // If we can ratnap first then they can not ratnap us
                                    //dirMask = 0xFF;
                                    actionUsed = true;
                                } else if (!actionUsed && dist == 2 
                                            && healthDiff > 0 
                                            && (healthDiff-11)*(healthDiff-11)+1 <= Constants.SPONSOR_ATTACK_DURING_STABILITY) { // If can match

                                    gettingNappedByHealth = false; // If we are diagonal and can match the health then we are not getting napped
                                    //dirMask = 0xFF;
                                    actionUsed = true;
                                }
                            }break;
                    
                        case 1:
                        // There is no turning loc that can save us from two near enemies from ratnapping us
                            babiesInAttackRange++;

                            if(!alreadyFacingDir && closestBabyDir.opposite() != dir) {
                                //needStrafe = true;
                            }

                            if(rc.isActionReady() && !needDig) {
                                canAttack++;
                                // TODO: can kill


                                if(!actionUsed && (healthDiff < 0 || !canSeeUs)) {
                                    canRatNap++;
                                    gettingNappedByHealth = false; // If we can ratnap first then they can not ratnap us
                                    //dirMask = 0xFF;
                                    actionUsed = true;
                                } else if (!actionUsed && dist == 2 
                                            && healthDiff > 0 
                                            && (healthDiff-11)*(healthDiff-11)+1 <= Constants.SPONSOR_ATTACK_DURING_STABILITY) { // If can match

                                    gettingNappedByHealth = false; // If we are diagonal and can match the health then we are not getting napped
                                    //dirMask = 0xFF;
                                    actionUsed = true;
                                }
                            }break;
                    
                        case 2:
                         // If they have this distance, there are two feasible look dirs
                            dirMask |= 1 << Direction.NORTH.ordinal();break;
                    
                    }
                    break;
                    
                    case 2:
                    switch(unitLoc.y - loc.y) {
                    
                        case -2:
                        if (rc.getCarrying() != null) {
                                throwAt = loc.directionTo(unitLoc);
                                gettingNappedByHealth = false; // TODO: Need to calculate if collateral damage is enough. Might not be worth it though since we do a lot of damage to both units
                                actionUsed = true; // TODO: actionUsed does not actually solve the problem for ratnap
                                System.out.println("Can throw!");
                            }
                            // If enemy is carrying a robot then they can attack with a throw doing a lot of damage (add two)
                            
                            if(unit.getCarryingRobot() != null) babiesInAttackRange+=2;
                            break;
                    
                        case -1:
                         // If they have this distance, there are two feasible look dirs
                            dirMask |= 1 << Direction.EAST.ordinal();break;
                    
                        case 0:
                        if (rc.getCarrying() != null) {
                                throwAt = loc.directionTo(unitLoc);
                                gettingNappedByHealth = false; // TODO: Need to calculate if collateral damage is enough. Might not be worth it though since we do a lot of damage to both units
                                actionUsed = true; // TODO: actionUsed does not actually solve the problem for ratnap
                                System.out.println("Can throw!");
                            }
                            // If enemy is carrying a robot then they can attack with a throw doing a lot of damage (add two)
                            
                            if(unit.getCarryingRobot() != null) babiesInAttackRange+=2;
                            break;
                    
                        case 1:
                         // If they have this distance, there are two feasible look dirs
                            dirMask |= 1 << Direction.EAST.ordinal();break;
                    
                        case 2:
                        if (rc.getCarrying() != null) {
                                throwAt = loc.directionTo(unitLoc);
                                gettingNappedByHealth = false; // TODO: Need to calculate if collateral damage is enough. Might not be worth it though since we do a lot of damage to both units
                                actionUsed = true; // TODO: actionUsed does not actually solve the problem for ratnap
                                System.out.println("Can throw!");
                            }
                            // If enemy is carrying a robot then they can attack with a throw doing a lot of damage (add two)
                            
                            if(unit.getCarryingRobot() != null) babiesInAttackRange+=2;
                            break;
                    
                    }
                    break;
                    
                }
                
                escapeMask &= dirMask;
                if(gettingNappedByHealth || escapeMask == 0) canGetRatNapped++;
            }
        }
        
        void updateEnemyGhost() throws GameActionException {
            if (!canReach) return;

            int dist = unitLoc.distanceSquaredTo(loc);
            if (dist < closestBabyDist) {
                secondClosestBabyDist = closestBabyDist;
                secondClosestBabyDir = closestBabyDir;

                
                closestBabyHealth = unitHealth;
                

                closestBabyDist = dist;
                closestBabyDir = loc.directionTo(unitLoc);
            } else if (dist < secondClosestBabyDist) {
                secondClosestBabyDist = dist;
                secondClosestBabyDir = loc.directionTo(unitLoc);
            }
            
            boolean canSeeEnemy = loc.isWithinDistanceSquared(unitLoc, UnitType.BABY_RAT.visionConeRadiusSquared, dir, 90); // Can see enemy without strafing
            

            // Can see enemy only by strafing
            boolean canSeeEnemyStrafe = loc.isWithinDistanceSquared(unitLoc, UnitType.BABY_RAT.visionConeRadiusSquared); 
            if (canSeeEnemyStrafe) {
                enemyInOurVision++;
                if(canSeeEnemy || alreadyFacingDir) canSeeEnemyStrafe = false;
            }

            
            boolean canSeeUs = unitLoc.isWithinDistanceSquared(loc, UnitType.BABY_RAT.visionConeRadiusSquared); // Enemy can see us
            
            if (canSeeUs) inBabiesVision++;

            

            if (dist <= 8) {
                canBeAttackedNext++;

                // Masks the forced directions to avoid ratnapping
                int dirMask = 1 << (loc.directionTo(unitLoc).ordinal());
                

                boolean gettingNappedByHealth = false;

                
                int healthDiff = unitHealth - rc.getHealth();
                if(healthDiff > 0) {
                    gettingNappedByHealth = true;
                }
                

                // This branches into all special cases of distances
                switch(unitLoc.x - loc.x) {
                    
                    case -2:
                    switch(unitLoc.y - loc.y) {
                    
                        case -2:
                        if (rc.getCarrying() != null) {
                                throwAt = loc.directionTo(unitLoc);
                                gettingNappedByHealth = false; // TODO: Need to calculate if collateral damage is enough. Might not be worth it though since we do a lot of damage to both units
                                actionUsed = true; // TODO: actionUsed does not actually solve the problem for ratnap
                                System.out.println("Can throw!");
                            }
                            // If enemy is carrying a robot then they can attack with a throw doing a lot of damage (add two)
                            break;
                    
                        case -1:
                         // If they have this distance, there are two feasible look dirs
                            dirMask |= 1 << Direction.WEST.ordinal();break;
                    
                        case 0:
                        if (rc.getCarrying() != null) {
                                throwAt = loc.directionTo(unitLoc);
                                gettingNappedByHealth = false; // TODO: Need to calculate if collateral damage is enough. Might not be worth it though since we do a lot of damage to both units
                                actionUsed = true; // TODO: actionUsed does not actually solve the problem for ratnap
                                System.out.println("Can throw!");
                            }
                            // If enemy is carrying a robot then they can attack with a throw doing a lot of damage (add two)
                            break;
                    
                        case 1:
                         // If they have this distance, there are two feasible look dirs
                            dirMask |= 1 << Direction.WEST.ordinal();break;
                    
                        case 2:
                        if (rc.getCarrying() != null) {
                                throwAt = loc.directionTo(unitLoc);
                                gettingNappedByHealth = false; // TODO: Need to calculate if collateral damage is enough. Might not be worth it though since we do a lot of damage to both units
                                actionUsed = true; // TODO: actionUsed does not actually solve the problem for ratnap
                                System.out.println("Can throw!");
                            }
                            // If enemy is carrying a robot then they can attack with a throw doing a lot of damage (add two)
                            break;
                    
                    }
                    break;
                    
                    case -1:
                    switch(unitLoc.y - loc.y) {
                    
                        case -2:
                         // If they have this distance, there are two feasible look dirs
                            dirMask |= 1 << Direction.SOUTH.ordinal();break;
                    
                        case -1:
                        // There is no turning loc that can save us from two near enemies from ratnapping us
                            babiesInAttackRange++;

                            if(!alreadyFacingDir && closestBabyDir.opposite() != dir) {
                                //needStrafe = true;
                            }

                            if(rc.isActionReady() && !needDig) {
                                canAttack++;
                                // TODO: can kill


                                if(!actionUsed && (healthDiff < 0 || !canSeeUs)) {
                                    canRatNap++;
                                    gettingNappedByHealth = false; // If we can ratnap first then they can not ratnap us
                                    //dirMask = 0xFF;
                                    actionUsed = true;
                                } else if (!actionUsed && dist == 2 
                                            && healthDiff > 0 
                                            && (healthDiff-11)*(healthDiff-11)+1 <= Constants.SPONSOR_ATTACK_DURING_STABILITY) { // If can match

                                    gettingNappedByHealth = false; // If we are diagonal and can match the health then we are not getting napped
                                    //dirMask = 0xFF;
                                    actionUsed = true;
                                }
                            }break;
                    
                        case 0:
                        // A rat can always flank and ratnap at distance 1
                            // oxo
                            // xRx
                            // oxo
                            
                            dirMask = 0;// There is no turning loc that can save us from two near enemies from ratnapping us
                            babiesInAttackRange++;

                            if(!alreadyFacingDir && closestBabyDir.opposite() != dir) {
                                //needStrafe = true;
                            }

                            if(rc.isActionReady() && !needDig) {
                                canAttack++;
                                // TODO: can kill


                                if(!actionUsed && (healthDiff < 0 || !canSeeUs)) {
                                    canRatNap++;
                                    gettingNappedByHealth = false; // If we can ratnap first then they can not ratnap us
                                    //dirMask = 0xFF;
                                    actionUsed = true;
                                } else if (!actionUsed && dist == 2 
                                            && healthDiff > 0 
                                            && (healthDiff-11)*(healthDiff-11)+1 <= Constants.SPONSOR_ATTACK_DURING_STABILITY) { // If can match

                                    gettingNappedByHealth = false; // If we are diagonal and can match the health then we are not getting napped
                                    //dirMask = 0xFF;
                                    actionUsed = true;
                                }
                            }break;
                    
                        case 1:
                        // There is no turning loc that can save us from two near enemies from ratnapping us
                            babiesInAttackRange++;

                            if(!alreadyFacingDir && closestBabyDir.opposite() != dir) {
                                //needStrafe = true;
                            }

                            if(rc.isActionReady() && !needDig) {
                                canAttack++;
                                // TODO: can kill


                                if(!actionUsed && (healthDiff < 0 || !canSeeUs)) {
                                    canRatNap++;
                                    gettingNappedByHealth = false; // If we can ratnap first then they can not ratnap us
                                    //dirMask = 0xFF;
                                    actionUsed = true;
                                } else if (!actionUsed && dist == 2 
                                            && healthDiff > 0 
                                            && (healthDiff-11)*(healthDiff-11)+1 <= Constants.SPONSOR_ATTACK_DURING_STABILITY) { // If can match

                                    gettingNappedByHealth = false; // If we are diagonal and can match the health then we are not getting napped
                                    //dirMask = 0xFF;
                                    actionUsed = true;
                                }
                            }break;
                    
                        case 2:
                         // If they have this distance, there are two feasible look dirs
                            dirMask |= 1 << Direction.NORTH.ordinal();break;
                    
                    }
                    break;
                    
                    case 0:
                    switch(unitLoc.y - loc.y) {
                    
                        case -2:
                        if (rc.getCarrying() != null) {
                                throwAt = loc.directionTo(unitLoc);
                                gettingNappedByHealth = false; // TODO: Need to calculate if collateral damage is enough. Might not be worth it though since we do a lot of damage to both units
                                actionUsed = true; // TODO: actionUsed does not actually solve the problem for ratnap
                                System.out.println("Can throw!");
                            }
                            // If enemy is carrying a robot then they can attack with a throw doing a lot of damage (add two)
                            break;
                    
                        case -1:
                        // A rat can always flank and ratnap at distance 1
                            // oxo
                            // xRx
                            // oxo
                            
                            dirMask = 0;// There is no turning loc that can save us from two near enemies from ratnapping us
                            babiesInAttackRange++;

                            if(!alreadyFacingDir && closestBabyDir.opposite() != dir) {
                                //needStrafe = true;
                            }

                            if(rc.isActionReady() && !needDig) {
                                canAttack++;
                                // TODO: can kill


                                if(!actionUsed && (healthDiff < 0 || !canSeeUs)) {
                                    canRatNap++;
                                    gettingNappedByHealth = false; // If we can ratnap first then they can not ratnap us
                                    //dirMask = 0xFF;
                                    actionUsed = true;
                                } else if (!actionUsed && dist == 2 
                                            && healthDiff > 0 
                                            && (healthDiff-11)*(healthDiff-11)+1 <= Constants.SPONSOR_ATTACK_DURING_STABILITY) { // If can match

                                    gettingNappedByHealth = false; // If we are diagonal and can match the health then we are not getting napped
                                    //dirMask = 0xFF;
                                    actionUsed = true;
                                }
                            }break;
                    
                        case 0:
                        // There is no turning loc that can save us from two near enemies from ratnapping us
                            babiesInAttackRange++;

                            if(!alreadyFacingDir && closestBabyDir.opposite() != dir) {
                                //needStrafe = true;
                            }

                            if(rc.isActionReady() && !needDig) {
                                canAttack++;
                                // TODO: can kill


                                if(!actionUsed && (healthDiff < 0 || !canSeeUs)) {
                                    canRatNap++;
                                    gettingNappedByHealth = false; // If we can ratnap first then they can not ratnap us
                                    //dirMask = 0xFF;
                                    actionUsed = true;
                                } else if (!actionUsed && dist == 2 
                                            && healthDiff > 0 
                                            && (healthDiff-11)*(healthDiff-11)+1 <= Constants.SPONSOR_ATTACK_DURING_STABILITY) { // If can match

                                    gettingNappedByHealth = false; // If we are diagonal and can match the health then we are not getting napped
                                    //dirMask = 0xFF;
                                    actionUsed = true;
                                }
                            }break;
                    
                        case 1:
                        // A rat can always flank and ratnap at distance 1
                            // oxo
                            // xRx
                            // oxo
                            
                            dirMask = 0;// There is no turning loc that can save us from two near enemies from ratnapping us
                            babiesInAttackRange++;

                            if(!alreadyFacingDir && closestBabyDir.opposite() != dir) {
                                //needStrafe = true;
                            }

                            if(rc.isActionReady() && !needDig) {
                                canAttack++;
                                // TODO: can kill


                                if(!actionUsed && (healthDiff < 0 || !canSeeUs)) {
                                    canRatNap++;
                                    gettingNappedByHealth = false; // If we can ratnap first then they can not ratnap us
                                    //dirMask = 0xFF;
                                    actionUsed = true;
                                } else if (!actionUsed && dist == 2 
                                            && healthDiff > 0 
                                            && (healthDiff-11)*(healthDiff-11)+1 <= Constants.SPONSOR_ATTACK_DURING_STABILITY) { // If can match

                                    gettingNappedByHealth = false; // If we are diagonal and can match the health then we are not getting napped
                                    //dirMask = 0xFF;
                                    actionUsed = true;
                                }
                            }break;
                    
                        case 2:
                        if (rc.getCarrying() != null) {
                                throwAt = loc.directionTo(unitLoc);
                                gettingNappedByHealth = false; // TODO: Need to calculate if collateral damage is enough. Might not be worth it though since we do a lot of damage to both units
                                actionUsed = true; // TODO: actionUsed does not actually solve the problem for ratnap
                                System.out.println("Can throw!");
                            }
                            // If enemy is carrying a robot then they can attack with a throw doing a lot of damage (add two)
                            break;
                    
                    }
                    break;
                    
                    case 1:
                    switch(unitLoc.y - loc.y) {
                    
                        case -2:
                         // If they have this distance, there are two feasible look dirs
                            dirMask |= 1 << Direction.SOUTH.ordinal();break;
                    
                        case -1:
                        // There is no turning loc that can save us from two near enemies from ratnapping us
                            babiesInAttackRange++;

                            if(!alreadyFacingDir && closestBabyDir.opposite() != dir) {
                                //needStrafe = true;
                            }

                            if(rc.isActionReady() && !needDig) {
                                canAttack++;
                                // TODO: can kill


                                if(!actionUsed && (healthDiff < 0 || !canSeeUs)) {
                                    canRatNap++;
                                    gettingNappedByHealth = false; // If we can ratnap first then they can not ratnap us
                                    //dirMask = 0xFF;
                                    actionUsed = true;
                                } else if (!actionUsed && dist == 2 
                                            && healthDiff > 0 
                                            && (healthDiff-11)*(healthDiff-11)+1 <= Constants.SPONSOR_ATTACK_DURING_STABILITY) { // If can match

                                    gettingNappedByHealth = false; // If we are diagonal and can match the health then we are not getting napped
                                    //dirMask = 0xFF;
                                    actionUsed = true;
                                }
                            }break;
                    
                        case 0:
                        // A rat can always flank and ratnap at distance 1
                            // oxo
                            // xRx
                            // oxo
                            
                            dirMask = 0;// There is no turning loc that can save us from two near enemies from ratnapping us
                            babiesInAttackRange++;

                            if(!alreadyFacingDir && closestBabyDir.opposite() != dir) {
                                //needStrafe = true;
                            }

                            if(rc.isActionReady() && !needDig) {
                                canAttack++;
                                // TODO: can kill


                                if(!actionUsed && (healthDiff < 0 || !canSeeUs)) {
                                    canRatNap++;
                                    gettingNappedByHealth = false; // If we can ratnap first then they can not ratnap us
                                    //dirMask = 0xFF;
                                    actionUsed = true;
                                } else if (!actionUsed && dist == 2 
                                            && healthDiff > 0 
                                            && (healthDiff-11)*(healthDiff-11)+1 <= Constants.SPONSOR_ATTACK_DURING_STABILITY) { // If can match

                                    gettingNappedByHealth = false; // If we are diagonal and can match the health then we are not getting napped
                                    //dirMask = 0xFF;
                                    actionUsed = true;
                                }
                            }break;
                    
                        case 1:
                        // There is no turning loc that can save us from two near enemies from ratnapping us
                            babiesInAttackRange++;

                            if(!alreadyFacingDir && closestBabyDir.opposite() != dir) {
                                //needStrafe = true;
                            }

                            if(rc.isActionReady() && !needDig) {
                                canAttack++;
                                // TODO: can kill


                                if(!actionUsed && (healthDiff < 0 || !canSeeUs)) {
                                    canRatNap++;
                                    gettingNappedByHealth = false; // If we can ratnap first then they can not ratnap us
                                    //dirMask = 0xFF;
                                    actionUsed = true;
                                } else if (!actionUsed && dist == 2 
                                            && healthDiff > 0 
                                            && (healthDiff-11)*(healthDiff-11)+1 <= Constants.SPONSOR_ATTACK_DURING_STABILITY) { // If can match

                                    gettingNappedByHealth = false; // If we are diagonal and can match the health then we are not getting napped
                                    //dirMask = 0xFF;
                                    actionUsed = true;
                                }
                            }break;
                    
                        case 2:
                         // If they have this distance, there are two feasible look dirs
                            dirMask |= 1 << Direction.NORTH.ordinal();break;
                    
                    }
                    break;
                    
                    case 2:
                    switch(unitLoc.y - loc.y) {
                    
                        case -2:
                        if (rc.getCarrying() != null) {
                                throwAt = loc.directionTo(unitLoc);
                                gettingNappedByHealth = false; // TODO: Need to calculate if collateral damage is enough. Might not be worth it though since we do a lot of damage to both units
                                actionUsed = true; // TODO: actionUsed does not actually solve the problem for ratnap
                                System.out.println("Can throw!");
                            }
                            // If enemy is carrying a robot then they can attack with a throw doing a lot of damage (add two)
                            break;
                    
                        case -1:
                         // If they have this distance, there are two feasible look dirs
                            dirMask |= 1 << Direction.EAST.ordinal();break;
                    
                        case 0:
                        if (rc.getCarrying() != null) {
                                throwAt = loc.directionTo(unitLoc);
                                gettingNappedByHealth = false; // TODO: Need to calculate if collateral damage is enough. Might not be worth it though since we do a lot of damage to both units
                                actionUsed = true; // TODO: actionUsed does not actually solve the problem for ratnap
                                System.out.println("Can throw!");
                            }
                            // If enemy is carrying a robot then they can attack with a throw doing a lot of damage (add two)
                            break;
                    
                        case 1:
                         // If they have this distance, there are two feasible look dirs
                            dirMask |= 1 << Direction.EAST.ordinal();break;
                    
                        case 2:
                        if (rc.getCarrying() != null) {
                                throwAt = loc.directionTo(unitLoc);
                                gettingNappedByHealth = false; // TODO: Need to calculate if collateral damage is enough. Might not be worth it though since we do a lot of damage to both units
                                actionUsed = true; // TODO: actionUsed does not actually solve the problem for ratnap
                                System.out.println("Can throw!");
                            }
                            // If enemy is carrying a robot then they can attack with a throw doing a lot of damage (add two)
                            break;
                    
                    }
                    break;
                    
                }
                
                escapeMask &= dirMask;
                if(gettingNappedByHealth || escapeMask == 0) canGetRatNapped++;
            }
        }
        

        void finalCheck() throws GameActionException {
            if((escapeMask & (1 << (dir.ordinal()))) == 0) {
                needStrafe = true;
            }
        }

        void updateEnemyKing() throws GameActionException {
            if (!canReach) return;
            int dist = unitLoc.distanceSquaredTo(loc);
            if (dist <= 8) { // 8 gives adjacent squares
                canAttackRatKing = true;
            }
        }


        boolean isBetterThan(MicroInfo M) {
            if (canReach != M.canReach) return canReach ? true : false;

            // Only dig while offensive
            if (state != STATE_OFFENSIVE && needDig != M.needDig) return !needDig;

            if (state == STATE_OFFENSIVE && closestBabyHealth > rc.getHealth()) state = STATE_DEFENSIVE;
            // If our health is better than target then we should be agressive
            switch(state) {

                case STATE_OFFENSIVE:
                    if (canAttackRatKing != M.canAttackRatKing) return canAttackRatKing ? true : false;
                    
                    if (canGetRatNapped - canRatNap != M.canGetRatNapped - M.canRatNap) return canGetRatNapped - canRatNap < M.canGetRatNapped - M.canRatNap;
                    if (canRatNap != M.canRatNap) return canRatNap > M.canRatNap;
                    if (!shouldStrafe && (needStrafe != M.needStrafe)) return M.needStrafe;
                    if (babiesInAttackRange - canAttack != M.babiesInAttackRange - M.canAttack) return babiesInAttackRange - canAttack < M.babiesInAttackRange - M.canAttack;
                    //if (canAttack != M.canAttack) return ;
                    //if ((canAttack == 1 || canRatNap > 0) && canBeAttackedNext != M.canBeAttackedNext) return canBeAttackedNext < M.canBeAttackedNext;

                    if (inCatVision != M.inCatVision) return inCatVision < M.inCatVision;
                    if (Globals.hungryForCats) {
                        if (inCatVision > 0) {
                            if(closestCatDist != M.closestCatDist) return closestCatDist > M.closestCatDist;
                        } else {
                            if (closestCatDist != M.closestCatDist) return closestCatDist < M.closestCatDist;
                        }
                        if (canAttackCat != M.canAttackCat) return canAttackCat > M.canAttackCat; 
                    } else {
                        if (closestCatDist != M.closestCatDist) return closestCatDist > M.closestCatDist;
                    }
                    
                    if (shouldChill && dir==Direction.CENTER) return true;

                    if (closestBabyDist <= 8 && inBabiesVision != M.inBabiesVision) return inBabiesVision < M.inBabiesVision;
                    //if (enemyInOurCenter != M.enemyInOurCenter) return enemyInOurCenter > M.enemyInOurCenter;

                    if (enemyInOurVision != M.enemyInOurVision) return enemyInOurVision > M.enemyInOurVision;


                    return closestBabyDist <= M.closestBabyDist;
                case STATE_DEFENSIVE:
                    if (canAttackRatKing != M.canAttackRatKing) return canAttackRatKing ? true : false;
                    
                    if (canGetRatNapped - canRatNap != M.canGetRatNapped - M.canRatNap) return canGetRatNapped - canRatNap < M.canGetRatNapped - M.canRatNap;
                    if (canRatNap != M.canRatNap) return canRatNap > M.canRatNap;
                    if (inCatVision != M.inCatVision) return inCatVision < M.inCatVision;
                    if (closestCatDist != M.closestCatDist) return closestCatDist > M.closestCatDist;

                    if (inBabiesVision != M.inBabiesVision) return inBabiesVision < M.inBabiesVision;
                    if (babiesInAttackRange != M.babiesInAttackRange) return babiesInAttackRange < M.babiesInAttackRange;
                    if (canBeAttackedNext != M.canBeAttackedNext) return canBeAttackedNext < M.canBeAttackedNext;

                    if (needStrafe != M.needStrafe) return needStrafe ? false : true;
                    if (shouldChill && dir==Direction.CENTER) return true;
                    //if (enemyInOurCenter != M.enemyInOurCenter) return enemyInOurCenter > M.enemyInOurCenter;
                    if (enemyInOurVision != M.enemyInOurVision) return enemyInOurVision > M.enemyInOurVision;

                    return closestBabyDist >= M.closestBabyDist;
                case STATE_CARRYING:

                    if (canGetRatNapped != M.canGetRatNapped) return canGetRatNapped < M.canGetRatNapped;

                    if(rc.isActionReady()) {

                        if (closestBabyDist != M.closestBabyDist) {
                            if (closestBabyDist == 4) return true; // Vertical or horizontal
                            if (M.closestBabyDist == 4) return false;

                            if(closestBabyDist == 8) return true;
                            if(M.closestBabyDist == 8) return false;
                        }
                    }

                    if (inCatVision != M.inCatVision) return inCatVision < M.inCatVision;
                    if (closestCatDist != M.closestCatDist) return closestCatDist > M.closestCatDist;

                    if (babiesInAttackRange != M.babiesInAttackRange) return babiesInAttackRange < M.babiesInAttackRange;
                    if (canBeAttackedNext != M.canBeAttackedNext) return canBeAttackedNext < M.canBeAttackedNext;
                    if (shouldChill && dir==Direction.CENTER) return true;

                    return closestBabyDist > 8 ? closestBabyDist <= M.closestBabyDist : closestBabyDist <= M.closestBabyDist;

                /*case STATE_OFFENSIVE:
                    if (canAttackRatKing != M.canAttackRatKing) return canAttackRatKing ? true : false;
                    
                    if (canGetRatNapped - canRatNap != M.canGetRatNapped - M.canRatNap) return canGetRatNapped - canRatNap < M.canGetRatNapped - M.canRatNap;
                    if (canRatNap != M.canRatNap) return canRatNap > M.canRatNap;
                    if (babiesInAttackRange - canAttack != M.babiesInAttackRange - M.canAttack) return babiesInAttackRange - canAttack < M.babiesInAttackRange - M.canAttack;

                    if (canGetRatNapped != M.canGetRatNapped) return canGetRatNapped < M.canGetRatNapped;

                    if ((canAttack == 1) != (M.canAttack == 1)) return canAttack == 1;
                    if ((canAttack == 1 || canRatNap > 0) && canBeAttackedNext != M.canBeAttackedNext) return canBeAttackedNext < M.canBeAttackedNext;

                    if(rc.isCooperation()) {
                        if (inCatVision != M.inCatVision) return inCatVision < M.inCatVision;
                        if (catAttackRange != M.catAttackRange) return catAttackRange < M.catAttackRange;
                        if (inCatVision == 0 && closestCatDist != M.closestCatDist) return closestCatDist < M.closestCatDist;
                        if (inCatVision > 0 && closestCatDist != M.closestCatDist) return closestCatDist > M.closestCatDist;
                    } else {
                        if (inCatVision != M.inCatVision) return inCatVision < M.inCatVision;
                        if (catAttackRange != M.catAttackRange) return catAttackRange < M.catAttackRange;
                        if (closestCatDist != M.closestCatDist) return closestCatDist > M.closestCatDist;
                    }
                    
                    if (closestBabyDist <= 8 && inBabiesVision != M.inBabiesVision) return inBabiesVision < M.inBabiesVision;
                    //if (enemyInOurCenter != M.enemyInOurCenter) return enemyInOurCenter > M.enemyInOurCenter;

                    if (enemyInOurVision != M.enemyInOurVision) return enemyInOurVision > M.enemyInOurVision;
                    if (closestBabyDist != M.closestBabyDist) return closestBabyDist <= M.closestBabyDist;



                    return needStrafe ? false : true;
                case STATE_DEFENSIVE:
                    if (canAttackRatKing != M.canAttackRatKing) return canAttackRatKing ? true : false;

                    if (canGetRatNapped - canRatNap != M.canGetRatNapped - M.canRatNap) return canGetRatNapped - canRatNap < M.canGetRatNapped - M.canRatNap;
                    if (babiesInAttackRange - canAttack != M.babiesInAttackRange - M.canAttack) return babiesInAttackRange - canAttack < M.babiesInAttackRange - M.canAttack;
                    if (canBeAttackedNext != M.canBeAttackedNext) return canBeAttackedNext < M.canBeAttackedNext;


                    if (inCatVision != M.inCatVision) return inCatVision < M.inCatVision;
                    if (closestCatDist != M.closestCatDist) return closestCatDist > M.closestCatDist;

                    if (inBabiesVision != M.inBabiesVision) return inBabiesVision < M.inBabiesVision;

                    if (needStrafe != M.needStrafe) return needStrafe ? false : true;

                    //if (enemyInOurCenter != M.enemyInOurCenter) return enemyInOurCenter > M.enemyInOurCenter;
                    if (enemyInOurVision != M.enemyInOurVision) return enemyInOurVision > M.enemyInOurVision;

                    return closestBabyDist >= M.closestBabyDist;
                case STATE_CARRYING:

                    if (canGetRatNapped != M.canGetRatNapped) return canGetRatNapped < M.canGetRatNapped;

                    if(rc.isActionReady()) {

                        if (closestBabyDist != M.closestBabyDist) {
                            if (closestBabyDist == 4) return true; // Vertical or horizontal
                            if (M.closestBabyDist == 4) return false;

                            if(closestBabyDist == 8) return true;
                            if(M.closestBabyDist == 8) return false;
                        }
                    }

                    if (babiesInAttackRange != M.babiesInAttackRange) return babiesInAttackRange < M.babiesInAttackRange;
                    if (canBeAttackedNext != M.canBeAttackedNext) return canBeAttackedNext < M.canBeAttackedNext;

                    return closestBabyDist <= M.closestBabyDist;*/
            }

            Debug.fail("Impossible");
            return false;
        }
    }
}
