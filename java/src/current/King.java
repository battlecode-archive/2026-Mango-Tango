

package current;
import battlecode.common.*;

public class King extends BaseRobot {

    
    public static int ratkingID;

    static public void init(RobotController rc) {
        BaseRobot.init(rc);
        if(rc.getRoundNum() == 0) ratkingID = 0;
    }

    static public void loop() throws GameActionException {
        while (true) {
            
            Debug.start();
            
            
            

            initTurn();
            startTurn();
            
            tryBlockCat();
            tryAttackEnemy();
            tryPlaceRatTrap();
            escapeCat();
            tryDigDirt();

            PapaPathing.pathTo(getTarget());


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
        

Debug.addBytecodeMeasure("BFS");

        
        PapaVision.countAdjacentDirt();
        

Debug.addBytecodeMeasure("Adjacent Dirt");

        
        CatManager.update();
        Globals.calculate();
    }

    static public void endTurn() throws GameActionException {
        Comms.writeRatkingLoc(0, Utils.locToInt(rc.getLocation()));
        Comms.push();
    }

    static public void trySpawn() throws GameActionException {
        if(Globals.spendableCheese < 150 || !rc.isActionReady()) return;

        int allys = rc.senseNearbyRobots(UnitType.RAT_KING.visionConeRadiusSquared, team).length;
        if(allys > 4) return;

        // TODO: Obviously not a good way of spawning, maybe VisionManager can help
        MapLocation bestLoc = null;
        int bestScore = 100000;
        for(MapInfo mi : rc.senseNearbyMapInfos(GameConstants.BUILD_ROBOT_RADIUS_SQUARED)) {
            if(mi.isPassable()) {
                if(rc.canBuildRat(mi.getMapLocation())) {
                    // TODO: rc.turn() here. The spawned rat will start with same direction as king
                    rc.buildRat(mi.getMapLocation());
                    return;
                }
            }
        }
    }

    static public void tryDigDirt() throws GameActionException {
        if(rc.getAllCheese() < 50 || rc.getDirt() > 5) return;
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
            System.out.println("In range");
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
                    System.out.println("can place");
                    int d = catPart.distanceSquaredTo(loc);
                    if(d < closestDirtDist) {
                        closestDirtLoc = loc;
                        closestDirtDist = d;
                    }
                }
            }

            if(CatManager.canCatSee(Utils.getNearestKingPart(rc.getLocation(), catPart))) if(closestDirtLoc != null && rc.canPlaceDirt(closestDirtLoc)) rc.placeDirt(closestDirtLoc);
                
            if(closestTrapLoc != null && rc.canPlaceCatTrap(closestTrapLoc)) rc.placeCatTrap(closestTrapLoc);
        }
    }

    public static void escapeCat() throws GameActionException {
        if(CatManager.nearestCatPart == null || !rc.isMovementReady()) return;
        MapLocation catPart = CatManager.nearestCatPart;
        if(Utils.getNearestKingPart(rc.getLocation(), catPart).isAdjacentTo(catPart)) {
            // TODO: We should do something better
            Direction away = catPart.directionTo(rc.getLocation());
            if(rc.canMove(away)) rc.move(away);
            away = away.rotateRight();
            if(rc.canMove(away)) rc.move(away);
            away = away.rotateLeft().rotateLeft();
            if(rc.canMove(away)) rc.move(away);
        }
    }

    public static void tryPlaceRatTrap() throws GameActionException {
        if(CatManager.nearestCatPart == null || !rc.isActionReady()) return;
        MapLocation catPart = CatManager.nearestCatPart;

        int closestTrapDist = 999;
        int closestDirtDist = 999;
        MapLocation closestTrapLoc = null;
        MapLocation closestDirtLoc = null;
        if(rc.getLocation().distanceSquaredTo(CatManager.nearestCat.getLocation()) <= rc.getType().visionConeRadiusSquared) {
            System.out.println("In range");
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
                    System.out.println("can place");
                    int d = catPart.distanceSquaredTo(loc);
                    if(d < closestDirtDist) {
                        closestDirtLoc = loc;
                        closestDirtDist = d;
                    }
                }
            }

            if(CatManager.canCatSee(Utils.getNearestKingPart(rc.getLocation(), catPart))) if(closestDirtLoc != null && rc.canPlaceDirt(closestDirtLoc)) rc.placeDirt(closestDirtLoc);
                
            if(closestTrapLoc != null && rc.canPlaceCatTrap(closestTrapLoc)) rc.placeCatTrap(closestTrapLoc);
        }
    }

    public static MapLocation getTarget() throws GameActionException {
        // No target, return explore target
        return Explore.getExploreTarget();
    }
}