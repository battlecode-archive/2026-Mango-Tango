

package current;
import battlecode.common.*;

public class Baby extends BaseRobot {

    
    
    public static boolean returningHome = false;
    public static MapLocation target;
    static boolean justSpawned = true;
    
    public static int carryingTime = 0;

    public static void initBot(RobotController rc) throws GameActionException {
        BaseRobot.init(rc);
        PredictEnemyKing();
    }

    public static void loop() throws GameActionException {
        while (true) {
            
            Debug.start();
            

            if (rc.getType() == UnitType.RAT_KING) return; // Band-aid solution
            
            
            preInitTurn(); // We need this because initTurn() uses comms info
            initTurn();
            startTurn();
            //if(roundNum > 100) rc.resign();
            //String st = "" + (char)(rc.getLocation().x) + (char)(rc.getLocation().y);
            //rc.resign();

            if(tryUpgrade()) {
                System.out.println("Upgrading"); // This does not get called for some reason
                return; // If we upgrade, get out of this class and go to king
            }
            tryTransferCheese();

            tryRatNap();
            tryThrowRat();

            

Debug.addBytecodeMeasure(" Attack ");

            //BabyVision.printSeen();
            //BabyVision.printWalls();
            //System.out.println(String.format("%60s", Long.toBinaryString(BabyVision.wall8)).replace(' ', '0'));
            //if(roundNum == 20) rc.resign();
            boolean micro = BabyMicro.tryMicro();
            

Debug.addBytecodeMeasure(" Micro ");

            /*for(Direction dir : Direction.allDirections()) {
                System.out.println(dir.ordinal + dir.toString());
            }
            rc.resign();
            */

            if(EnemyTracker.nearestEnemyKing != null) rc.setIndicatorDot(EnemyTracker.nearestEnemyKing, 255,255,255);

            if(!micro) {
                tryRatNap();
                tryThrowRat();
                tryAttack();
                //tryPlaceRatTrap();
                pickUpCheese();
                tryBoostAlly();

                MapLocation newTarget = getTarget();
                if (newTarget != null) BabyPathing.pathTo(newTarget);
                
            }

            tryRatNap();
            tryThrowRat();

            EnemyTracker.update(); // Scan for any new enemies after making a move
            BabyMicro.tryDropTrap();

            tryAttack();
            
            //if(roundNum >= 100) rc.resign();


            pickUpCheese();

            

Debug.addBytecodeMeasure(" Attack2 ");

            
            tryTransferCheese();

            //BabyVision.printBFS();
            //BabyVision.printWalls();
            //BabyVision.printPassibility();
            tryBlockCatFromKing();
            tryBaitCat();
            tryDropCatTrap();

            

            //tryScan();

            endTurn();

            
            Debug.flush();
            

            Clock.yield();
            justSpawned = false;
        }
    }

    public static void preInitTurn() throws GameActionException {
        roundNum = rc.getRoundNum();
        Comms.pull();
        //System.out.println("comms");
        // Count number of alive ally kings and the closest
        
        int upgrade = Comms.readUpgradeLoc();
        if(upgrade != 0) {
            upgradeLoc = Utils.intToLoc(upgrade);
            upgradeLocExpiration = roundNum;
            //System.out.println(upgradeLoc.toString());
            
            rc.setIndicatorLine(rc.getLocation(), upgradeLoc, 0, 255, 0);
            
        }
        Comms.readSqueaks();
        computeAllyKingInfo();
    }

    public static void tryAttack() throws GameActionException {
        if(!rc.isActionReady()) return;

        Direction dir = rc.getDirection();
        MapLocation myLoc = rc.getLocation();
        MapLocation attackLoc = null;
        MapLocation bestLoc = null;
        int health = 100;
        int bestHealth = 999;
        if(rc.canAttack(myLoc.add(dir))) {
            attackLoc = myLoc.add(dir);
            if(rc.canSenseRobotAtLocation(attackLoc)) {
                health = rc.senseRobotAtLocation(attackLoc).getHealth();
                bestHealth = health;
                bestLoc = attackLoc;
            }
        } else if(rc.canAttack(myLoc.add(dir.rotateLeft()))) {
            attackLoc = myLoc.add(dir.rotateLeft());
            if(rc.canSenseRobotAtLocation(attackLoc)) {
                health = rc.senseRobotAtLocation(attackLoc).getHealth();
            }
            if(bestHealth > health) {
                bestHealth = health;
                bestLoc = attackLoc;
            }
        } else if(rc.canAttack(myLoc.add(dir.rotateRight()))) {
            attackLoc = myLoc.add(dir.rotateRight());
            if(rc.canSenseRobotAtLocation(attackLoc)) {
                health = rc.senseRobotAtLocation(attackLoc).getHealth();
            }
            if(bestHealth > health) {
                bestHealth = health;
                bestLoc = attackLoc;
            }
        }

        if(bestLoc == null) return;

        int cheeseSqrt = health - GameConstants.RAT_BITE_DAMAGE;
        if (Globals.spendableCheese > Constants.CHEESE_BUFFER && cheeseSqrt * cheeseSqrt+1 <= Constants.ONE_SHOT_THRESHOLD) {
            rc.attack(bestLoc, cheeseSqrt * cheeseSqrt+1);
        } else if (Globals.spendableCheese > Constants.CHEESE_BUFFER) {
            int healthDiff = health - rc.getHealth();
            if (healthDiff >= 10) { // Defensive
                //System.out.println("defensive attack");
                int extraDmg = healthDiff - 10;
                if ((extraDmg-1)*(extraDmg-1)+1 <= Constants.SPONSOR_ATTACK_DURING_STABILITY) { // Attack to match health
                    rc.attack(bestLoc, (extraDmg-1)*(extraDmg-1)+1);
                } else { // Too expensive to match health
                    rc.attack(bestLoc); // TODO: perhaps place traps
                }
            } else { // Offensive attack
                //System.out.println("offense attack");
                rc.attack(bestLoc, (healthDiff >= 0 && healthDiff*healthDiff+1 <= Constants.SPONSOR_ATTACK_DURING_STABILITY) ? healthDiff*healthDiff+1 : 0);
            }
        } else {
            rc.attack(bestLoc);
        }
    }

    public static void startTurn() throws GameActionException {
        

Debug.addBytecodeMeasure(" Cat ");

        BabyVision.updateVision();
        

Debug.addBytecodeMeasure("Update Vision ");

        BabyVision.computeDists();
        

Debug.addBytecodeMeasure(" BFS ");


        EnemyTracker.update();
        

Debug.addBytecodeMeasure(" EnemyTracker ");

        CheeseMineTracker.update();
        Globals.calculate();

        if(rc.getCarrying() == null) carryingTime = 0;
        else carryingTime++;
    }

    public static void endTurn() throws GameActionException {
        
        Comms.push();

        BabyVision.gatherVisionInfo(1000);

    
        int roundEnd = rc.getRoundNum();
        if (roundNum < roundEnd){
            System.out.println("Exceeded bytecode: " + roundNum + " to " + roundEnd + rc.getLocation().toString());
            //rc.resign();
        }
    
    }

    public static void PredictEnemyKing() throws GameActionException {
        //if(Utils.getMaximumSymmetricDistance(rc.getLocation()) > 100) return;
        //EnemyTracker.enemyKingLocations = new MapLocation[1];
        
        // Enemy king ID is always one val away.
        //EnemyTracker.enemyKingLocations[0] = SymmetryManager.getSymmetricLoc(rc.getLocation());
    }

    public static void tryDropCatTrap() throws GameActionException {
        if (!rc.isActionReady() 
            || !Globals.allowedCatTrap
            || (CatManager.nearestCat == null) 
            || !Constants.USE_CAT_TRAPS 
            || Globals.spendableCheese < TrapType.CAT_TRAP.buildCost) return;
        Debug.addIndicatorString("CatTrapping");

        MapLocation loc = rc.getLocation().add(rc.getDirection());
        if(!CatManager.nearestCat.getLocation().isWithinDistanceSquared(loc, 2, CatManager.nearestCat.getDirection(), UnitType.CAT.visionConeAngle, true)) return;
        
        if(rc.canPlaceCatTrap(loc)) {
            rc.placeCatTrap(loc);
        }
    }

    public static boolean tryScan() throws GameActionException {
        if(!rc.canTurn() || enemies.length > 0) return false;

        if (!rc.isMovementReady()) {
            System.out.println("Scanning");
            Debug.addIndicatorString("Scanning");
            rc.turn(rc.getDirection().opposite());
            return true;
        }
        return false;
    }

    public static void tryThrowRat() throws GameActionException {
        if(!rc.isActionReady() || rc.getCarrying() == null || rc.getCarrying().getTeam() == team) return;

        // TODO: throw to cats

        /* We find the best throwing direction:

            1. Enemy king/cat
            2. Enemy baby rat
            3. Wall
            4. Map Border
            5. Nothing

            Then from here we break ties by how far the bot needs to be thrown
            and finally on if it requires a turn.
        */

        


        

        Direction bestDir = null;
        
        int bestScore = 9999;
        int score = bestScore;
        int depth = 0;
        int bestDepth = 0;
        int distToKing = rc.getLocation().distanceSquaredTo(nearestRatKing);
        MapLocation throwLoc = null;

        Direction forward = rc.getDirection();
        
        MapLocation throwForward = rc.getLocation().add(forward);
        //if(rc.onTheMap(throwForward)) rc.setIndicatorLine(rc.getLocation(), throwForward, 0, score, 0);
        if(rc.canSenseLocation(throwForward) && rc.sensePassability(throwForward) && !rc.canSenseRobotAtLocation(throwForward)) {
            
         
        throwForward = throwForward.add(forward);
        if(rc.canSenseLocation(throwForward)) {
            if(rc.canSenseRobotAtLocation(throwForward)) {
                RobotInfo r = rc.senseRobotAtLocation(throwForward);
                if(r.getTeam() != team) {
                    if(r.getType() == UnitType.BABY_RAT) {
                        
                        score = 100;
                        
                        depth = 0;
                    } else {
                        
                        score = 0;
                        depth = 0;
                    }
                }
            } else if(!rc.sensePassability(throwForward)) {
                score = 200;
                depth = 0;
            } else {
                // Nothing at this location so we move along in the same direction
                
         
        throwForward = throwForward.add(forward);
        if(rc.canSenseLocation(throwForward)) {
            if(rc.canSenseRobotAtLocation(throwForward)) {
                RobotInfo r = rc.senseRobotAtLocation(throwForward);
                if(r.getTeam() != team) {
                    if(r.getType() == UnitType.BABY_RAT) {
                        
                        score = 101;
                        
                        depth = 1;
                    } else {
                        
                        score = 1;
                        depth = 1;
                    }
                }
            } else if(!rc.sensePassability(throwForward)) {
                score = 201;
                depth = 1;
            } else {
                // Nothing at this location so we move along in the same direction
                
         
        throwForward = throwForward.add(forward);
        if(rc.canSenseLocation(throwForward)) {
            if(rc.canSenseRobotAtLocation(throwForward)) {
                RobotInfo r = rc.senseRobotAtLocation(throwForward);
                if(r.getTeam() != team) {
                    if(r.getType() == UnitType.BABY_RAT) {
                        
                        score = 402; // If enemy rat is far away it is very likely that we miss.
                        
                        depth = 2;
                    } else {
                        
                        score = 2;
                        depth = 2;
                    }
                }
            } else if(!rc.sensePassability(throwForward)) {
                score = 202;
                depth = 2;
            } else {
                // Nothing at this location so we move along in the same direction
                
        
        // Nothing in the line of sight
        score = 403; 
        depth = 3;
        
        
        
            }
        } else if(!rc.onTheMap(throwForward)) {
            score = 302;
            depth = 2;
        }
        
        
            }
        } else if(!rc.onTheMap(throwForward)) {
            score = 301;
            depth = 1;
        }
        
        
            }
        } else if(!rc.onTheMap(throwForward)) {
            score = 300;
            depth = 0;
        }
        
        

            if (distToKing < 100 && throwForward.distanceSquaredTo(nearestRatKing) < distToKing) { // Punish throws towards king
                score += 100;
            }

            
            score = score;
            

            if(score < bestScore) {
                bestScore = score;
                bestDir = forward;
                throwLoc = throwForward;
                bestDepth = depth;
            }
        }
        

        if(rc.canTurn()) {
            Direction left = forward.rotateLeft();
            
        MapLocation throwLeft = rc.getLocation().add(left);
        //if(rc.onTheMap(throwLeft)) rc.setIndicatorLine(rc.getLocation(), throwLeft, 0, score, 0);
        if(rc.canSenseLocation(throwLeft) && rc.sensePassability(throwLeft) && !rc.canSenseRobotAtLocation(throwLeft)) {
            
         
        throwLeft = throwLeft.add(left);
        if(rc.canSenseLocation(throwLeft)) {
            if(rc.canSenseRobotAtLocation(throwLeft)) {
                RobotInfo r = rc.senseRobotAtLocation(throwLeft);
                if(r.getTeam() != team) {
                    if(r.getType() == UnitType.BABY_RAT) {
                        
                        score = 100;
                        
                        depth = 0;
                    } else {
                        
                        score = 0;
                        depth = 0;
                    }
                }
            } else if(!rc.sensePassability(throwLeft)) {
                score = 200;
                depth = 0;
            } else {
                // Nothing at this location so we move along in the same direction
                
         
        throwLeft = throwLeft.add(left);
        if(rc.canSenseLocation(throwLeft)) {
            if(rc.canSenseRobotAtLocation(throwLeft)) {
                RobotInfo r = rc.senseRobotAtLocation(throwLeft);
                if(r.getTeam() != team) {
                    if(r.getType() == UnitType.BABY_RAT) {
                        
                        score = 101;
                        
                        depth = 1;
                    } else {
                        
                        score = 1;
                        depth = 1;
                    }
                }
            } else if(!rc.sensePassability(throwLeft)) {
                score = 201;
                depth = 1;
            } else {
                // Nothing at this location so we move along in the same direction
                
         
        throwLeft = throwLeft.add(left);
        if(rc.canSenseLocation(throwLeft)) {
            if(rc.canSenseRobotAtLocation(throwLeft)) {
                RobotInfo r = rc.senseRobotAtLocation(throwLeft);
                if(r.getTeam() != team) {
                    if(r.getType() == UnitType.BABY_RAT) {
                        
                        score = 402; // If enemy rat is far away it is very likely that we miss.
                        
                        depth = 2;
                    } else {
                        
                        score = 2;
                        depth = 2;
                    }
                }
            } else if(!rc.sensePassability(throwLeft)) {
                score = 202;
                depth = 2;
            } else {
                // Nothing at this location so we move along in the same direction
                
        
        // Nothing in the line of sight
        score = 403; 
        depth = 3;
        
        
        
            }
        } else if(!rc.onTheMap(throwLeft)) {
            score = 302;
            depth = 2;
        }
        
        
            }
        } else if(!rc.onTheMap(throwLeft)) {
            score = 301;
            depth = 1;
        }
        
        
            }
        } else if(!rc.onTheMap(throwLeft)) {
            score = 300;
            depth = 0;
        }
        
        

            if (distToKing < 100 && throwLeft.distanceSquaredTo(nearestRatKing) < distToKing) { // Punish throws towards king
                score += 100;
            }

            
            score = score + 4; 
            

            if(score < bestScore) {
                bestScore = score;
                bestDir = left;
                throwLoc = throwLeft;
                bestDepth = depth;
            }
        }
        
            
            Direction right = forward.rotateRight();
            
        MapLocation throwRight = rc.getLocation().add(right);
        //if(rc.onTheMap(throwRight)) rc.setIndicatorLine(rc.getLocation(), throwRight, 0, score, 0);
        if(rc.canSenseLocation(throwRight) && rc.sensePassability(throwRight) && !rc.canSenseRobotAtLocation(throwRight)) {
            
         
        throwRight = throwRight.add(right);
        if(rc.canSenseLocation(throwRight)) {
            if(rc.canSenseRobotAtLocation(throwRight)) {
                RobotInfo r = rc.senseRobotAtLocation(throwRight);
                if(r.getTeam() != team) {
                    if(r.getType() == UnitType.BABY_RAT) {
                        
                        score = 100;
                        
                        depth = 0;
                    } else {
                        
                        score = 0;
                        depth = 0;
                    }
                }
            } else if(!rc.sensePassability(throwRight)) {
                score = 200;
                depth = 0;
            } else {
                // Nothing at this location so we move along in the same direction
                
         
        throwRight = throwRight.add(right);
        if(rc.canSenseLocation(throwRight)) {
            if(rc.canSenseRobotAtLocation(throwRight)) {
                RobotInfo r = rc.senseRobotAtLocation(throwRight);
                if(r.getTeam() != team) {
                    if(r.getType() == UnitType.BABY_RAT) {
                        
                        score = 101;
                        
                        depth = 1;
                    } else {
                        
                        score = 1;
                        depth = 1;
                    }
                }
            } else if(!rc.sensePassability(throwRight)) {
                score = 201;
                depth = 1;
            } else {
                // Nothing at this location so we move along in the same direction
                
         
        throwRight = throwRight.add(right);
        if(rc.canSenseLocation(throwRight)) {
            if(rc.canSenseRobotAtLocation(throwRight)) {
                RobotInfo r = rc.senseRobotAtLocation(throwRight);
                if(r.getTeam() != team) {
                    if(r.getType() == UnitType.BABY_RAT) {
                        
                        score = 402; // If enemy rat is far away it is very likely that we miss.
                        
                        depth = 2;
                    } else {
                        
                        score = 2;
                        depth = 2;
                    }
                }
            } else if(!rc.sensePassability(throwRight)) {
                score = 202;
                depth = 2;
            } else {
                // Nothing at this location so we move along in the same direction
                
        
        // Nothing in the line of sight
        score = 403; 
        depth = 3;
        
        
        
            }
        } else if(!rc.onTheMap(throwRight)) {
            score = 302;
            depth = 2;
        }
        
        
            }
        } else if(!rc.onTheMap(throwRight)) {
            score = 301;
            depth = 1;
        }
        
        
            }
        } else if(!rc.onTheMap(throwRight)) {
            score = 300;
            depth = 0;
        }
        
        

            if (distToKing < 100 && throwRight.distanceSquaredTo(nearestRatKing) < distToKing) { // Punish throws towards king
                score += 100;
            }

            
            score = score + 4; 
            

            if(score < bestScore) {
                bestScore = score;
                bestDir = right;
                throwLoc = throwRight;
                bestDepth = depth;
            }
        }
        
        }

        if (bestDir != null) {
            if(carryingTime >= GameConstants.MAX_CARRY_DURATION-1 || bestScore < 200 || (enemies.length == 0 && bestScore < 400)) { // -1 for good measure
                if(bestDir != forward) rc.turn(bestDir);
                
                if(rc.onTheMap(throwLoc.add(bestDir.opposite()))) {
                    MapLocation dest = throwLoc.add(bestDir.opposite());
                    
                    rc.setIndicatorLine(rc.getLocation(), dest, 0, score, 0);
                    
                }

                rc.throwRat();
                if(rc.canTurn()) rc.turn(bestDir);
                
                Debug.addIndicatorString("throw=" + bestScore);
                
            }
        }
    }

    public static void tryBlockCatFromKing() throws GameActionException {
        if(CatManager.nearestCat == null || !rc.isActionReady() || rc.getDirt() == 0) return;
        if(!CatManager.getNearestCatPart(CatManager.nearestCat.getLocation(), nearestRatKing).isWithinDistanceSquared(nearestRatKing, 30)) return;

        MapLocation catPart = CatManager.getNearestCatPart(CatManager.nearestCat.getLocation(), nearestRatKing);
        MapLocation kingPart = Utils.getNearestKingPart(nearestRatKing, catPart);
        int closestDist = 999;
        MapLocation closestLoc = null;
        rc.setIndicatorDot(catPart, 0, 0, 0);
        rc.setIndicatorDot(kingPart, 255, 255, 255);
        for(MapInfo info : rc.senseNearbyMapInfos(GameConstants.BUILD_DISTANCE_SQUARED)) {
            MapLocation loc = info.getMapLocation();
            if(rc.canPlaceDirt(loc)) {
                
                int d = loc.distanceSquaredTo(catPart) + loc.distanceSquaredTo(kingPart);
                if(d < closestDist) {
                    closestLoc = loc;
                    closestDist = d;
                }
            }
        }

        if(CatManager.canCatSee(Utils.getNearestKingPart(nearestRatKing, catPart)) && closestLoc != null && closestDist < 5) {
            int delta = Math.abs(nearestRatKing.directionTo(closestLoc).ordinal() - Utils.getNearestKingPart(nearestRatKing, catPart).directionTo(catPart).ordinal());
            delta = Math.min(delta, 8 - delta);
            if(delta >= 1) rc.placeDirt(closestLoc);
        }
    }

    public static void tryBaitCat() throws GameActionException {
        if (!Constants.BAIT_CAT || CatManager.nearestCat == null) return;

        MapLocation cat = CatManager.nearestCat.getLocation();
        MapLocation me = rc.getLocation();

        int dx = me.x - cat.x;
        int dy = me.y - cat.y;

        // Make sure cat is within squeak dist
        if (dx * dx + dy * dy > GameConstants.SQUEAK_RADIUS_SQUARED) return;

        MapLocation king = nearestRatKing;

        int kx = king.x - cat.x;
        int ky = king.y - cat.y;

        // Dot product checks behind cat relative to king
        if (dx * kx + dy * ky < 0) {
            rc.squeak(0);
        }
    }

    public static void tryTransferCheese() throws GameActionException {
        if(rc.canTransferCheese(nearestRatKingPart, rc.getRawCheese())) {
            rc.transferCheese(nearestRatKingPart, rc.getRawCheese());
        }
    }

    public static void tryBoostAlly() throws GameActionException {
        if (!rc.isActionReady()) return;

        RobotInfo carry = rc.getCarrying();
        if(carry != null && carry.getTeam() == team) {
            if(rc.canDropRat(carry.getDirection())) rc.dropRat(carry.getDirection());
        } else if(enemies.length == 0) {
            for (RobotInfo ally : rc.senseNearbyRobots(2, team)) {
                if(ally.getType() == UnitType.RAT_KING) continue;
                if (!rc.canCarryRat(ally.getLocation()) || (ally.getCarryingRobot() != null && ally.getCarryingRobot().getTeam() == opponent)) continue;

                Direction allyDir = ally.getDirection();
                MapLocation dropLoc = rc.getLocation().add(allyDir);

                if (BabyVision.isWall(dropLoc)) continue; // can't drop in that direction
                if(rc.getLocation().distanceSquaredTo(dropLoc) < 3) continue;
                // Pick up the ally
                rc.carryRat(ally.getLocation());

                break;
            }
        }

    }

    

    public static void tryRatNap() throws GameActionException {
        if (!rc.isActionReady()) return;
        //if (rc.getMovementCooldownTurns() > 20) System.out.println("trapp!" + rc.isActionReady());
        Direction dir = rc.getDirection();
        MapLocation loc = rc.getLocation().add(dir);
        if(rc.canCarryRat(loc) && rc.senseRobotAtLocation(loc).getTeam() == opponent) {
            rc.carryRat(loc);
        }
        loc = rc.getLocation().add(dir.rotateLeft());
        if(rc.canCarryRat(loc) && rc.senseRobotAtLocation(loc).getTeam() == opponent) {
            rc.carryRat(loc);
        }
        loc = rc.getLocation().add(dir.rotateRight());
        if(rc.canCarryRat(loc) && rc.senseRobotAtLocation(loc).getTeam() == opponent) {
            rc.carryRat(loc);
        }
    }

    public static MapLocation getTarget() throws GameActionException {

        if (Globals.allowedToUpgrade && upgradeLoc != null) {
            if(rc.getLocation().isWithinDistanceSquared(upgradeLoc, 2) 
                && (!rc.canSenseLocation(upgradeLoc) || rc.canSenseRobotAtLocation(upgradeLoc))) {
                if(rc.canTurn()) {
                    Direction dir = upgradeLoc.directionTo(rc.getLocation());
                    if(dir != rc.getDirection() && dir != Direction.CENTER) {
                        rc.turn(dir);
                    }
                }
                return null;
            }
            Debug.addIndicatorString("Upgrading ");
            return upgradeLoc;
        }

        MapLocation rushDefenseTarget = null;
        int bestDefenseDist = Constants.DEFEND_RUSH_DISTANCE;
        
        if(isKingAlive0 && kingRushedLoc0 != null) {
            int dist = rc.getLocation().distanceSquaredTo(kingRushedLoc0);
            if(dist <= bestDefenseDist) {
                rushDefenseTarget = kingRushedLoc0;
                bestDefenseDist = dist;
            }
        }
        
        if(isKingAlive1 && kingRushedLoc1 != null) {
            int dist = rc.getLocation().distanceSquaredTo(kingRushedLoc1);
            if(dist <= bestDefenseDist) {
                rushDefenseTarget = kingRushedLoc1;
                bestDefenseDist = dist;
            }
        }
        
        if(isKingAlive2 && kingRushedLoc2 != null) {
            int dist = rc.getLocation().distanceSquaredTo(kingRushedLoc2);
            if(dist <= bestDefenseDist) {
                rushDefenseTarget = kingRushedLoc2;
                bestDefenseDist = dist;
            }
        }
        
        if(isKingAlive3 && kingRushedLoc3 != null) {
            int dist = rc.getLocation().distanceSquaredTo(kingRushedLoc3);
            if(dist <= bestDefenseDist) {
                rushDefenseTarget = kingRushedLoc3;
                bestDefenseDist = dist;
            }
        }
        
        if(isKingAlive4 && kingRushedLoc4 != null) {
            int dist = rc.getLocation().distanceSquaredTo(kingRushedLoc4);
            if(dist <= bestDefenseDist) {
                rushDefenseTarget = kingRushedLoc4;
                bestDefenseDist = dist;
            }
        }
        
        
        if (((rc.getRawCheese() >= Constants.CHEESE_RETURN_THRESHOLD  || rc.getAllCheese() - rc.getRawCheese() < 0) && (cheeseCount < 20 || rc.getRawCheese() >= 80))
            || (rushDefenseTarget != null)
            || (Globals.allowedToUpgrade && roundNum > Constants.BUILD_KING_ROUND)) {
                
            Debug.addIndicatorString("Returing ");
            
            if (rushDefenseTarget != null) return rushDefenseTarget;
            else if (Globals.allowedToUpgrade && (roundNum > Constants.BUILD_KING_ROUND)) { // Really terrible way of doing this
                Direction toCenter = nearestRatKing.directionTo(centerLoc);
                return nearestRatKing.add(toCenter).add(toCenter).add(toCenter).add(toCenter);
            } else {
                return nearestRatKing;
            }
            
        }

         // Part of cheese strat
        if (EnemyTracker.nearestEnemyKing != null && !(roundNum >= 50 && EnemyTracker.roundLastSeenEnemyBaby == 0)) return EnemyTracker.nearestEnemyKing;
        

        if (nearestCheeseLoc != null) {
            Debug.addIndicatorString("Cheesing ");
            return nearestCheeseLoc;
        }

        
        // TODO: maybe some hysteresis 
        //if(CheeseMineTracker.nearestMine != null && rc.getLocation().distanceSquaredTo(CheeseMineTracker.nearestMine) > 20 && allies.length < 2) return CheeseMineTracker.nearestMine;
        
        // No target, return explore target
        return Explore.getExploreTarget();
    }

    public static boolean tryUpgrade() throws GameActionException {
        if (!Globals.allowedToUpgrade) return false;
        if (roundNum >= Constants.BUILD_KING_ROUND && rc.canBecomeRatKing()) {
            rc.becomeRatKing();
            return true;
        }
        if (rc.getRawCheese() > 200 && rc.canBecomeRatKing() && (CheeseMineTracker.nearestMine.isWithinDistanceSquared(rc.getLocation(), 25) || (CatManager.nearestCatPart != null && CatManager.nearestCatPart.isWithinDistanceSquared(nearestRatKing, 10)))) rc.becomeRatKing(); 
        if (upgradeLoc == null && numAliveKings < GameConstants.MAX_NUMBER_OF_RAT_KINGS
        && ((CheeseMineTracker.nearestMine != null 
            && CheeseMineTracker.nearestMine.distanceSquaredTo(nearestRatKing) >= 100  
            && CheeseMineTracker.nearestMine.isWithinDistanceSquared(rc.getLocation(), 2)
            && Globals.minNumBabyRats > 19
            && allies.length >= 3))) {
            Comms.squeakBuildking();
            upgradeLoc = rc.getLocation();
            upgradeLocExpiration = roundNum;
        }

        if (upgradeLoc == null) return false;
        if(rc.canBecomeRatKing() && rc.getLocation().distanceSquaredTo(upgradeLoc) <= 5) { // Ensure we are close to the desired upgrade loc
            rc.becomeRatKing();
            return true;
        }
        
        return false;
    }
}