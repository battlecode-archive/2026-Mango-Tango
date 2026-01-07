

package current;
import battlecode.common.*;

public class King extends BaseRobot {

    public static MapLocation target;
    public static int ratkingID;

    static public void init(RobotController rc) {
        BaseRobot.init(rc);
        Explore.initExploreDirection();
        if(rc.getRoundNum() == 0) ratkingID = 0;
    }

    static public void loop() throws GameActionException {
        while (true) {
            
            Debug.start();
            
            
            Comms.pull();
            PapaVision.updateVision();
            

Debug.addBytecodeMeasure("Update Vision");

            PapaVision.computeDists();
            

Debug.addBytecodeMeasure("BFS");

            
            PapaVision.countAdjacentDirt();
            

Debug.addBytecodeMeasure("Adjacent Dirt");



            if(!tryRunKitty()) {
                tryDigDirt();
            }
            tryAttackEnemyKing();


            target = Explore.getExploreTarget();
            PapaPathing.pathTo(target);

            trySpawn();


            Comms.writeRatkingLoc(0, Utils.locToInt(rc.getLocation()));
            Comms.push();

            
            Debug.flush();
            


            //PapaVision.printWalls();
            Clock.yield();
        }
    }

    static public void trySpawn() throws GameActionException {
        if(rc.getAllCheese() < 100 || !rc.isActionReady()) return;

        // TODO: Obviously not a good way of spawning, maybe VisionManager can help
        MapLocation bestLoc = null;
        int bestScore = 100000;
        for(MapInfo mi : rc.senseNearbyMapInfos(GameConstants.BUILD_ROBOT_RADIUS_SQUARED)) {
            if(mi.isPassable()) {
                if(rc.canBuildRat(mi.getMapLocation())) {
                    rc.buildRat(mi.getMapLocation());
                    return;
                }
            }
        }
    }

    static public void tryAttackEnemyKing() throws GameActionException {
        for(RobotInfo r : rc.senseNearbyRobots(rc.getType().visionConeRadiusSquared, rc.getTeam().opponent())) {
            if(r.getType() == UnitType.RAT_KING) {
                PapaPathing.pathTo(r.location);
                tryAttackRatKing(r.location);
            }
        }
    }

    static public void tryDigDirt() throws GameActionException {
        if(rc.getAllCheese() < 50 || rc.getDirt() > 5) return;
        for(MapInfo mi : rc.senseNearbyMapInfos()) {
            if(rc.canRemoveDirt(mi.getMapLocation())) rc.removeDirt(mi.getMapLocation());
        }
    }

    static public boolean tryRunKitty() throws GameActionException {
        for(RobotInfo r : rc.senseNearbyRobots()) {
            if(r.getType() == UnitType.CAT) {
                Direction dir = rc.getLocation().directionTo(r.location);
                if(rc.canPlaceDirt(rc.getLocation().add(dir).add(dir))) rc.placeDirt(rc.getLocation().add(dir).add(dir));
                if(rc.canPlaceCatTrap(rc.getLocation().add(dir).add(dir))) rc.placeCatTrap(rc.getLocation().add(dir).add(dir));
                if(canAttack(r.location)) rc.attack(r.location);
                Direction away = r.location.directionTo(rc.getLocation());
                target = rc.getLocation().add(away).add(away).add(away);
                PapaPathing.pathTo(target);
                return true;
            }
        }
        return false;
    }
}