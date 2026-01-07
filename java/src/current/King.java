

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
            if(!tryRunKitty()) {
                tryDigDirt();
            }
            tryAttackEnemyKing();

            PapaVision.updateVision();
            

Debug.addBytecodeMeasure("Update Vision");

            
            PapaVision.countAdjacentDirt();
            

Debug.addBytecodeMeasure("Adjacent Dirt");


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
        if(rc.getAllCheese() < 100) return;

        // TODO: Obviously not a good way of spawning, maybe VisionManager can help
        MapInfo[] infos = rc.senseNearbyMapInfos();
        MapLocation loc = infos[FastMath.rand256() % infos.length].getMapLocation();
        //PapaVision.printWalls();
        rc.setIndicatorDot(loc, 0, PapaVision.isSeenWall(loc) ? 255 : 0, PapaVision.isSeenWall(loc) ? 255 : 100);
        if(rc.canBuildRat(loc)) rc.buildRat(loc);
    }

    static public void tryAttackEnemyKing() throws GameActionException {
        for(RobotInfo r : rc.senseNearbyRobots(rc.getType().visionConeRadiusSquared, rc.getTeam().opponent())) {
            if(r.getType() == UnitType.RAT_KING) {
                PapaPathing.pathTo(r.location);
                if(rc.canAttack(r.location)) rc.attack(r.location);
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
                if(rc.canAttack(r.location, 5)) rc.attack(r.location, 5);
                Direction away = r.location.directionTo(rc.getLocation());
                target = rc.getLocation().add(away).add(away).add(away);
                PapaPathing.pathTo(target);
                return true;
            }
        }
        return false;
    }
}