

package current;
import battlecode.common.*;

public class King extends BaseRobot {

    
    public static int ratkingID = -1;
    public static MapLocation corner;
    
    static public void initBot(RobotController rc) throws GameActionException {
        BaseRobot.init(rc);
        getNewID();

        corner = Utils.nearestCorner(rc.getLocation());
        if (SymmetryManager.getMaximumSymmetricDistance(rc.getLocation()) < 150) Explore.setExploreDirection(SymmetryManager.getSymmetricLoc(rc.getLocation()).directionTo(rc.getLocation()));
    }

    static public void loop() throws GameActionException {
        while (true) {
            
            Debug.start();
            
            
            Debug.debugStr.append("m=" + rc.getAllCheese());
            
            
            initTurn();
            startTurn();


            // Emergency dig
            if(CatManager.nearestCatPart != null && CatManager.nearestCatPart.isWithinDistanceSquared(Utils.getNearestKingPart(rc.getLocation()), 2)) {
                tryDigInDirection(CatManager.nearestCatPart.directionTo(rc.getLocation()));
            }

            trySpawn();

            tryAttackEnemy();
            tryPlaceRatTrap();
            

Debug.addBytecodeMeasure("BlockAttack");


            boolean micro = KingMicro.tryMicro(); // Moves away from danger
            if(micro) 

Debug.addBytecodeMeasure("Micro");


            tryBlockCat();
            pickUpCheese();

            // If best micro move was no move, then don't move
            if(!micro)  {
                PapaVision.updateVision();
                

Debug.addBytecodeMeasure("Update Vision");

                PapaVision.countAdjacentDirt();
                PapaVision.computeDists();
                //

Debug.addBytecodeMeasure("BFS");

                
                PapaVision.printDirt();  
                MapLocation target = getTarget();
                if(target != null) PapaPathing.pathTo(target);
            }
            
            //PapaVision.printBFS();
            //PapaVision.printWalls();
            //PapaVision.printPassibility();
            //PapaVision.printSeen();

            // Fixes locked in king
            if(enemies.length == 0) tryDigInDirection(Direction.CENTER);

            endTurn();

            
            Debug.flush();
            


            //PapaVision.printWalls();
            Clock.yield();
        }
    }

    static public void startTurn() throws GameActionException {
        Comms.pull();
        Comms.readSqueaks();
        computeAllyKingInfo();

        CatManager.update();
        

Debug.addBytecodeMeasure("Sense");

        EnemyTracker.update();
        

Debug.addBytecodeMeasure("EnemyTracker");

        CheeseMineTracker.update();
        Globals.calculate();

        corner = Utils.nearestCorner(rc.getLocation());
    }

    static public void endTurn() throws GameActionException {
        if(Clock.getBytecodesLeft() > 5000) EnemyTracker.update(); // Scan for any enemies after making a move

        Comms.writeRatkingLoc(ratkingID, Utils.locToInt(rc.getLocation()));
        Comms.writeRatkingHeartbeat(ratkingID, 1 + (roundNum % 3));
        if (rc.getHealth() < Constants.NEW_RAT_KING_HEALTH) {
            Comms.writeRatkingLowhp(ratkingID, 1);
            if(numAliveKings > 1) {
                // Upgrade loc maybe?
            }
        } else {
            Comms.writeRatkingLowhp(ratkingID, 0);
        }
        if(enemies.length > 2) {
            Comms.writeRatkingRush(ratkingID, 1);
        } else {
            Comms.writeRatkingRush(ratkingID, 0);
        }

        shouldBuildKing();

        // Nuking king if it seems to be useless
        if((CheeseMineTracker.nearestMine == null || !CheeseMineTracker.visitedMine) && numAliveKings > 2 && roundNum - bornRound > Constants.NUKE_KING_ALIVE_ROUND && roundNum < Constants.BUILD_KING_ROUND) rc.disintegrate();
        Comms.push();

    }

    static public void getNewID() throws GameActionException {
        if(ratkingID != -1) return;
        int heart;
        
        heart = Comms.readRatkingHeartbeat(0);
        if (heart == 0) {
            ratkingID = 0;
            return;
        }
        
        heart = Comms.readRatkingHeartbeat(1);
        if (heart == 0) {
            ratkingID = 1;
            return;
        }
        
        heart = Comms.readRatkingHeartbeat(2);
        if (heart == 0) {
            ratkingID = 2;
            return;
        }
        
        heart = Comms.readRatkingHeartbeat(3);
        if (heart == 0) {
            ratkingID = 3;
            return;
        }
        
        heart = Comms.readRatkingHeartbeat(4);
        if (heart == 0) {
            ratkingID = 4;
            return;
        }
        
    }

    static public void trySpawn() throws GameActionException {
        if (!rc.isActionReady()) return;

        // If we are king and outnumbered, we use the reserve
        if (Globals.spendableCheese < Globals.ratBuildCostBuffer
            && !(enemies.length > 0 && rc.getAllCheese()-Constants.MIN_CHEESE_BUFFER > Globals.ratBuildCost) && !(Globals.minNumBabyRats==0)) return;
        
        if (Globals.spendableCheese < 2000 && Globals.maxNumBabyRats > 16) return;
        

        // TODO: Obviously not a good way of spawning, maybe VisionManager can help
        MapLocation[] locs = new MapLocation[16];
        MapLocation bestLoc = null;
        MapLocation backup = null;
        int bestDist = 100000;
        int index = 0;
        for(MapInfo mi : rc.senseNearbyMapInfos(13)) {
            MapLocation loc = mi.getMapLocation();
            if (rc.canBuildRat(loc)) {
                rc.setIndicatorDot(loc, 0, 255, 255);

                if (EnemyTracker.nearestEnemyBaby != null) {
                    int dist = loc.distanceSquaredTo(EnemyTracker.nearestEnemyBaby);
                    if (dist < bestDist && dist != 1) {
                        bestLoc = loc;
                        bestDist = dist;
                    }
                }
                if (!Utils.isNearMapEdge(loc, 3)) locs[index++] = loc;
                if (backup == null) backup = loc;
            }
        }
        if (index != 0) {
            // Beware of modulo bias here
            if (bestLoc == null) bestLoc = locs[FastMath.rand256() % index];
        } else if (backup != null) {
            bestLoc = backup;
        } else {
            return; // No spawn location
        }

        if (rc.canTurn()) {
            if (EnemyTracker.nearestEnemyBaby != null && bestLoc.directionTo(EnemyTracker.nearestEnemyBaby) != Direction.CENTER) {
                rc.turn(bestLoc.directionTo(EnemyTracker.nearestEnemyBaby));
            } else {
                rc.turn(rc.getLocation().directionTo(bestLoc));
            }
        } 
        rc.buildRat(bestLoc);
    }

    public static void tryDigDirt() throws GameActionException {
        if(!rc.isActionReady()) return;
        for(MapInfo mi : rc.senseNearbyMapInfos()) {
            if(rc.canRemoveDirt(mi.getMapLocation())) rc.removeDirt(mi.getMapLocation());
        }
    }

    public static void tryDigInDirection(Direction dir) throws GameActionException {
        if(!rc.isActionReady()) return;
        int digDist = dir == Direction.CENTER ? 8 : 5;
        MapLocation digCenter = dir == Direction.CENTER ? rc.getLocation() : rc.getLocation().add(dir);
        MapLocation bestLoc = null;
        int bestDist = 999;
        for(MapInfo mi : rc.senseNearbyMapInfos(digCenter, digDist)) {
            if(rc.canRemoveDirt(mi.getMapLocation())) {
                if (CatManager.nearestCat != null) {
                    int dist = CatManager.nearestCat.getLocation().distanceSquaredTo(mi.getMapLocation());
                    if (dist < bestDist) {
                        bestDist = dist;
                        bestLoc = mi.getMapLocation();
                    }
                }
                if(bestLoc == null) bestLoc = mi.getMapLocation();
            }
        }
        if (bestLoc != null) rc.removeDirt(bestLoc);
    }

    public static void tryBlockCat() throws GameActionException {
        if(CatManager.nearestCatPart == null || !rc.isActionReady()) return;
        MapLocation catPart = CatManager.nearestCatPart;
        int closestTrapDist = 999;
        int closestDirtDist = 999;
        MapLocation closestTrapLoc = null;
        MapLocation closestDirtLoc = null;
        if(rc.getLocation().isWithinDistanceSquared(CatManager.nearestCat.getLocation(), rc.getType().visionConeRadiusSquared)) {
            for(MapInfo info : rc.senseNearbyMapInfos(-1)) {
                MapLocation loc = info.getMapLocation();
                if(rc.canPlaceCatTrap(loc)) {
                    int d = catPart.distanceSquaredTo(loc);
                    if(d < closestTrapDist) {
                        closestTrapLoc = loc;
                        closestTrapDist = d;
                    }
                }

                if(catPart != null && info.getTrap() == TrapType.CAT_TRAP && loc.distanceSquaredTo(catPart) >= 30) {
                    if(rc.canRemoveCatTrap(loc)) rc.removeCatTrap(loc);
                }
                
                if(rc.canPlaceDirt(loc)) {
                    //if (PapaVision.getDirtCount(loc) > 0) continue;
                    int d = catPart.distanceSquaredTo(loc) + loc.distanceSquaredTo(rc.getLocation());
                    if(d < closestDirtDist) {
                        closestDirtLoc = loc;
                        closestDirtDist = d;
                    }
                }
            }
            rc.setIndicatorDot(catPart, 0,0,0);
            if(closestDirtDist <= 8 && CatManager.canCatSee(Utils.getNearestKingPart(rc.getLocation(), catPart)) && closestDirtLoc != null) {
                int delta = Math.abs(rc.getLocation().directionTo(closestDirtLoc).ordinal() - Utils.getNearestKingPart(rc.getLocation(), catPart).directionTo(catPart).ordinal());
                delta = Math.min(delta, 8 - delta);
                if(delta >= 1) rc.placeDirt(closestDirtLoc);
            }
            
            if(closestTrapLoc != null && closestTrapDist <= 8 && rc.isActionReady()) rc.placeCatTrap(closestTrapLoc);
        }
    }

    public static void shouldBuildKing() throws GameActionException {
        if(CheeseMineTracker.farthestMine != null && !rc.getLocation().isWithinDistanceSquared(CheeseMineTracker.farthestMine, Constants.NEW_RAT_KING_DISTANCE*Constants.NEW_RAT_KING_DISTANCE) && Globals.minNumBabyRats > 20 && numAliveKings <= 1) {
            Comms.writeUpgradeLoc(Utils.locToInt(CheeseMineTracker.farthestMine));
        } else {
            Comms.writeUpgradeLoc(0);
        }
    }

    public static MapLocation getTarget() throws GameActionException {

        if (nearestCheeseLoc != null && rc.getAllCheese() <= Constants.RAT_KING_PICKUP_CHEESE_THRESHOLD) return nearestCheeseLoc;


        if (mostCheeseAllyAmount >= 70) {
            return mostCheeseAlly;
        }

        if (CheeseMineTracker.nearestMine != null && rc.getLocation().distanceSquaredTo(CheeseMineTracker.nearestMine) >= 25) {
            rc.setIndicatorLine(rc.getLocation(), CheeseMineTracker.nearestMine, 255, 0, 0);
            return CheeseMineTracker.nearestMine;
        }
        
        /*if (CheeseMineTracker.currentMine != null) {

            rc.setIndicatorLine(rc.getLocation(), CheeseMineTracker.currentMine, 255, 0, 0);
            return CheeseMineTracker.currentMine;
        }*/
        // No target, return explore target
        return null;
        //return Explore.getExploreTarget();
    }
}