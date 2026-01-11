

package current;
import battlecode.common.*;

public class King extends BaseRobot {

    
    public static int ratkingID;
    public static MapLocation corner;

    static public void init(RobotController rc) {
        BaseRobot.init(rc);
        if(rc.getRoundNum() == 0) ratkingID = 0;

        corner = Utils.nearestCorner(rc.getLocation());

    }

    static public void loop() throws GameActionException {
        while (true) {
            
            Debug.start();
            
            
            

            initTurn();
            startTurn();
            
            tryBlockCat();
            tryAttackEnemy();
            tryPlaceRatTrap();
            

Debug.addBytecodeMeasure("BlockAttack");


            boolean micro = KingMicro.tryMicro(); // Moves away from danger
            if(micro) 

Debug.addBytecodeMeasure("Micro");


            tryDigDirt();

            pickUpCheese();

            // If best micro move was no move, then don't move
            if(!micro) PapaPathing.pathTo(getTarget());


            trySpawn();


            
            endTurn();

            
            Debug.flush();
            


            //PapaVision.printWalls();
            Clock.yield();
        }
    }

    static public void startTurn() throws GameActionException {
        Comms.pull();
        PapaVision.updateVision();
        

Debug.addBytecodeMeasure("Update Vision");

        PapaVision.computeDists();
        //

Debug.addBytecodeMeasure("BFS");

        
        PapaVision.countAdjacentDirt();
        
        CatManager.update();
        EnemyTracker.update();
        CheeseMineTracker.update();
        Globals.calculate();
        

Debug.addBytecodeMeasure("Sense");

        // TODO: read ratrapLimitreach here
    }

    static public void endTurn() throws GameActionException {
        EnemyTracker.update(); // Scan for any enemies after making a move
        Comms.writeRatkingLoc(0, Utils.locToInt(rc.getLocation()));
        Comms.push();
    }

    static public void trySpawn() throws GameActionException {
        if(!rc.isActionReady()) return;

        // If we are king and outnumbered, we use the reserve
        if(Globals.spendableCheese < Globals.ratBuildCost
            && !(rc.getType() == UnitType.RAT_KING && allies.length  < enemies.length && rc.getAllCheese() > Globals.ratBuildCost)) return;

        int allys = rc.senseNearbyRobots(UnitType.RAT_KING.visionConeRadiusSquared, team).length;
        if(allys > 4) return;

        // TODO: Obviously not a good way of spawning, maybe VisionManager can help
        MapLocation bestLoc = null;
        int bestDist = 100000;
        for(MapInfo mi : rc.senseNearbyMapInfos(GameConstants.BUILD_ROBOT_RADIUS_SQUARED)) {
            if(mi.isPassable()) {
                if(rc.canBuildRat(mi.getMapLocation())) {
                    if(EnemyTracker.nearestEnemyKing != null) {
                        int d = mi.getMapLocation().distanceSquaredTo(EnemyTracker.nearestEnemyKing);
                        if(d < bestDist) {
                            bestDist = d;
                            bestLoc = mi.getMapLocation();
                        }
                    } else {
                        bestLoc = mi.getMapLocation();
                        break;
                    }
                }
            }
        }
        if(bestLoc != null) {
            if(rc.canTurn()) rc.turn(rc.getLocation().directionTo(bestLoc));
            rc.buildRat(bestLoc);
        }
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
                
            if(closestTrapLoc != null && rc.canPlaceCatTrap(closestTrapLoc)) rc.placeCatTrap(closestTrapLoc);
        }
    }

    public static MapLocation getTarget() throws GameActionException {

        if (nearestCheeseLoc != null) return nearestCheeseLoc;
        // No target, return explore target
        return Explore.getExploreTarget();
    }
}