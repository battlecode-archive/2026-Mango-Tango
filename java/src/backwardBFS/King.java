

package backwardBFS;
import battlecode.common.*;

public class King extends BaseRobot {

    
    public static int ratkingID = -1;
    public static MapLocation corner;
    
    static public void initBot(RobotController rc) throws GameActionException {
        BaseRobot.init(rc);
        getNewID();

        corner = Utils.nearestCorner(rc.getLocation());
    }

    static public void loop() throws GameActionException {
        while (true) {
            
            Debug.start();
            
            
            Debug.debugStr.append("m=" + rc.getAllCheese());
            
            
            initTurn();
            startTurn();

            trySpawn();

            tryAttackEnemy();
            tryPlaceRatTrap();
            tryBlockCat();
            

Debug.addBytecodeMeasure("BlockAttack");


            boolean micro = KingMicro.tryMicro(); // Moves away from danger
            if(micro) 

Debug.addBytecodeMeasure("Micro");


            tryDigDirt();

            pickUpCheese();


            // If best micro move was no move, then don't move
            if(!micro)  {
                PapaVision.updateVision();
                

Debug.addBytecodeMeasure("Update Vision");

                PapaVision.computeDists();
                //

Debug.addBytecodeMeasure("BFS");

                
                PapaVision.countAdjacentDirt();

                PapaPathing.pathTo(getTarget());
            }
            
            //PapaVision.printBFS();
            //PapaVision.printWalls();
            //PapaVision.printPassibility();
            //PapaVision.printSeen();
            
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
        } else {
            Comms.writeRatkingLowhp(ratkingID, 0);
        }
        if(enemies.length > 2) {
            Comms.writeRatkingRush(ratkingID, 1);
        } else {
            Comms.writeRatkingRush(ratkingID, 0);
        }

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
                    if (dist < bestDist) {
                        bestLoc = loc;
                        bestDist = dist;
                    }
                }
                if (!Utils.isNearMapEdge(loc, 3) && rc.getLocation().distanceSquaredTo(loc) >= 8) locs[index++] = loc;
                if (backup == null) backup = loc;
            }
        }
        if (index != 0) {
            // Beware of modulo bias here
            if (bestLoc == null) bestLoc = locs[FastMath.rand256() % index];

            if (rc.canTurn()){
                if (EnemyTracker.nearestEnemyBaby != null && !bestLoc.equals(EnemyTracker.nearestEnemyBaby)) {
                    rc.turn(bestLoc.directionTo(EnemyTracker.nearestEnemyBaby));
                } else {
                    rc.turn(rc.getLocation().directionTo(bestLoc));
                }
            } 
            rc.buildRat(bestLoc);
        } else if (backup != null) {
            rc.buildRat(backup);
        }

        /*if(bestLoc != null) {
            if(rc.canTurn()) rc.turn(rc.getLocation().directionTo(bestLoc));
            rc.buildRat(bestLoc);
        }*/
    }

    static public void tryDigDirt() throws GameActionException {
        if(Globals.spendableCheese < GameConstants.DIG_DIRT_CHEESE_COST || rc.getDirt() > 5) return;
        for(MapInfo mi : rc.senseNearbyMapInfos()) {
            if(rc.canRemoveDirt(mi.getMapLocation())) rc.removeDirt(mi.getMapLocation());
        }
    }

    public static void tryBlockCat() throws GameActionException {
        if(CatManager.nearestCatPart == null || !rc.isActionReady()) return;
        MapLocation catPart = CatManager.nearestCatPart;

        int closestTrapDist = 999;
        int closestDirtDist = 999;
        MapLocation closestTrapLoc = null;
        MapLocation closestDirtLoc = null;
        if(rc.getLocation().distanceSquaredTo(CatManager.nearestCat.getLocation()) <= rc.getType().visionConeRadiusSquared) {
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
                    if (PapaVision.getDirtCount(loc) > 0) continue;
                    int d = catPart.distanceSquaredTo(loc);
                    if(d < closestDirtDist) {
                        closestDirtLoc = loc;
                        closestDirtDist = d;
                    }
                }
            }

            if(CatManager.canCatSee(Utils.getNearestKingPart(rc.getLocation(), catPart))) if(closestDirtLoc != null && rc.canPlaceDirt(closestDirtLoc)) rc.placeDirt(closestDirtLoc);
                
            if(closestTrapLoc != null && closestTrapDist <= 8 && rc.isActionReady()) rc.placeCatTrap(closestTrapLoc);
        }
    }

    public static MapLocation getTarget() throws GameActionException {

        if (nearestCheeseLoc != null) return nearestCheeseLoc;
        if (CheeseMineTracker.nearestMine != null) {
            rc.setIndicatorLine(rc.getLocation(), CheeseMineTracker.nearestMine, 255, 0, 0);
            return CheeseMineTracker.nearestMine;
        }
        // No target, return explore target
        return Explore.getExploreTarget();
    }
}