

package current;
import battlecode.common.*;

public class King extends BaseRobot {

    
    public static int ratkingID = -1;
    public static MapLocation corner;
    
    static public void init(RobotController rc) {
        BaseRobot.init(rc);
        if(rc.getRoundNum() == 1) ratkingID = 0;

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


            


            
            endTurn();

            
            Debug.flush();
            


            //PapaVision.printWalls();
            Clock.yield();
        }
    }

    static public void startTurn() throws GameActionException {
        Comms.pull();
        computeAllyKingInfo();
        if(ratkingID==-1) ratkingID = numAliveKings;

        CatManager.update();
        

Debug.addBytecodeMeasure("Sense");

        EnemyTracker.update();
        

Debug.addBytecodeMeasure("EnemyTracker");

        CheeseMineTracker.update();
        Globals.calculate();
        // TODO: read ratrapLimitreach here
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

    static public void trySpawn() throws GameActionException {
        if(!rc.isActionReady()) return;

        // If we are king and outnumbered, we use the reserve
        if(Globals.spendableCheese < Globals.ratBuildCostBuffer
            && !(enemies.length > 0 && rc.getAllCheese()-Constants.MIN_CHEESE_BUFFER > Globals.ratBuildCost) && !(Globals.minNumBabyRats==0)) return;
        
        if(Globals.spendableCheese < 2000 && Globals.ratBuildCost > TrapType.RAT_TRAP.buildCost+10) return;
        

        // TODO: Obviously not a good way of spawning, maybe VisionManager can help
        MapLocation[] locs = new MapLocation[4];
        MapLocation bestLoc = null;
        int bestDist = 100000;
        int index = 0;
        for(MapInfo mi : rc.senseNearbyMapInfos(GameConstants.BUILD_ROBOT_RADIUS_SQUARED)) {
            if(mi.isPassable()) {
                if(rc.canBuildRat(mi.getMapLocation())) {
                    rc.setIndicatorDot(mi.getMapLocation(), 0, 255, 255);
                    locs[index++] = mi.getMapLocation();
                    if (EnemyTracker.nearestEnemyBaby != null) {
                        int dist = mi.getMapLocation().distanceSquaredTo(EnemyTracker.nearestEnemyBaby);
                        if(dist < bestDist) {
                            bestLoc = mi.getMapLocation();
                            bestDist = dist;
                        }
                    }
                    /*if(EnemyTracker.nearestEnemyKing != null) {
                        int d = mi.getMapLocation().distanceSquaredTo(EnemyTracker.nearestEnemyKing);
                        if(d < bestDist) {
                            bestDist = d;
                            bestLoc = mi.getMapLocation();
                        }
                    } else if(EnemyTracker.nearestEnemyBaby != null){
                        bestLoc = mi.getMapLocation();
                        int d = mi.getMapLocation().distanceSquaredTo(EnemyTracker.nearestEnemyBaby);
                        if(d < bestDist) {
                            bestDist = d;
                            bestLoc = mi.getMapLocation();
                        }
                    } else {
                        bestLoc = mi.getMapLocation();
                        //break;
                    }*/
                }
            }
        }
        if(index != 0) {
            // Beware of modulo bias here
            if(bestLoc == null) bestLoc = locs[FastMath.rand8() % index];

            if(rc.canTurn()){
                if (EnemyTracker.nearestEnemyBaby != null && !bestLoc.equals(EnemyTracker.nearestEnemyBaby)) {
                    rc.turn(bestLoc.directionTo(EnemyTracker.nearestEnemyBaby));
                } else {
                    rc.turn(rc.getLocation().directionTo(bestLoc));
                }
            } 
            rc.buildRat(bestLoc);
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
                if(rc.canPlaceDirt(loc)) {
                    
                    int d = catPart.distanceSquaredTo(loc);
                    if(d < closestDirtDist) {
                        closestDirtLoc = loc;
                        closestDirtDist = d;
                    }
                }

                if(catPart != null && info.getTrap() == TrapType.CAT_TRAP && loc.distanceSquaredTo(catPart) >= 30) {
                    if(rc.canRemoveCatTrap(loc)) rc.removeCatTrap(loc);
                }
            }

            if(CatManager.canCatSee(Utils.getNearestKingPart(rc.getLocation(), catPart))) if(closestDirtLoc != null && rc.canPlaceDirt(closestDirtLoc)) rc.placeDirt(closestDirtLoc);
                
            if(closestTrapLoc != null && closestTrapDist <= 8 && rc.isActionReady()) rc.placeCatTrap(closestTrapLoc);
        }
    }

    public static MapLocation getTarget() throws GameActionException {

        if (nearestCheeseLoc != null) return nearestCheeseLoc;
        if (CheeseMineTracker.nearestMine != null) return CheeseMineTracker.nearestMine;
        // No target, return explore target
        return Explore.getExploreTarget();
    }
}