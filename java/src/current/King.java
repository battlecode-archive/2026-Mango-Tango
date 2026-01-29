

package current;
import battlecode.common.*;

public class King extends BaseRobot {

    
    public static int ratkingID = -1;
    public static MapLocation corner;

    private static int[] babyDirCount = new int[8];
    private static double[] dists = new double[8];
    private static boolean nearSpawn = false;

    static public void initBot(RobotController rc) throws GameActionException {
        BaseRobot.init(rc);
        getNewID();

        corner = Utils.nearestCorner(rc.getLocation());
        if (SymmetryManager.getMaximumSymmetricDistance(rc.getLocation()) < 150) {
            nearSpawn = true;
            Explore.setExploreDirection(SymmetryManager.getSymmetricLoc(rc.getLocation()).directionTo(rc.getLocation()));
        } else {
            Explore.setExploreDirection(rc.getLocation().directionTo(centerLoc));
        }
        Comms.writeRatkingLoc(ratkingID, Utils.locToInt(rc.getLocation()));
        Comms.writeRatkingHeartbeat(ratkingID, 1 + (roundNum % 3));
    }

    static public void loop() throws GameActionException {
        while (true) {
            
            Debug.start();
            
            
            
            preInitTurn();
            initTurn();
            startTurn();
            


            // Emergency dig
            /*if(CatManager.nearestCatPart != null && CatManager.nearestCatPart.isWithinDistanceSquared(Utils.getNearestKingPart(rc.getLocation()), 2)) {
                System.out.println("Emergency!!")
                tryDigInDirection(CatManager.nearestCatPart.directionTo(rc.getLocation()));
            }*/


            boolean micro = KingMicro.tryMicro(); // Moves away from danger
            if(micro) 

Debug.addBytecodeMeasure("Micro");


            trySpawn();

            tryAttackEnemy();
            tryPlaceRatTrap();
            

Debug.addBytecodeMeasure("BlockAttack");


            tryBlockCat();
            pickUpCheese();

            // If best micro move was no move, then don't move
            if(!micro)  {
                PapaVision.computeDists();
                //

Debug.addBytecodeMeasure("BFS");

                
                //PapaVision.printDirt();  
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

    public static void preInitTurn() throws GameActionException {
        roundNum = rc.getRoundNum();
        Comms.pull();
        Comms.readSqueaks();
        computeAllyKingInfo();
    }

    public static void startTurn() throws GameActionException {
        PapaVision.updateVision();
        

Debug.addBytecodeMeasure("Update Vision");

        PapaVision.countAdjacentDirt();
        

Debug.addBytecodeMeasure("Sense");

        EnemyTracker.update();
        

Debug.addBytecodeMeasure("EnemyTracker");

        CheeseMineTracker.update();
        Globals.calculate();

        corner = Utils.nearestCorner(rc.getLocation());

        computeDirDists();
    }

    public static void endTurn() throws GameActionException {
        if(Clock.getBytecodesLeft() > 5000) EnemyTracker.update(); // Scan for any enemies after making a move

        Comms.writeRatkingLoc(ratkingID, Utils.locToInt(rc.getLocation()));
        Comms.writeRatkingHeartbeat(ratkingID, 1 + (roundNum % 3));
        if (rc.getHealth() < Constants.NEW_RAT_KING_HEALTH) {
            Comms.writeRatkingLowhp(ratkingID, 1);
        } else {
            Comms.writeRatkingLowhp(ratkingID, 0);
        }
        if(enemies.length > 2) {
            Comms.writeRatkingRush(ratkingID, Utils.locToInt(EnemyTracker.nearestEnemyBaby));
        } else {
            Comms.writeRatkingRush(ratkingID, 0);
        }
        
        /*if (nearestEnemyKing != null) {
            Comms.writeRatkingLoc(0, Utils.locToInt(nearestEnemyKing));
            Comms.writeRatkingRound(0, roundNum);
        }*/

        shouldBuildKing();

        // Nuking king if it seems to be useless
        if(((CheeseMineTracker.nearestMine == null || !CheeseMineTracker.visitedMine) 
            && numAliveKings > 2 
            && roundNum - bornRound > Constants.NUKE_KING_ALIVE_ROUND 
            && roundNum < Constants.BUILD_KING_ROUND)) rc.disintegrate();
            /*|| (numAliveKings == 2 && rc.getHealth() < 50
            && Globals.spendableCheese < 200
            && Globals.maxNumBabyRats < Constants.NUM_BABY_RAT_TARGET && (roundNum % GameConstants.MAX_NUMBER_OF_RAT_KINGS) == ratkingID)) rc.disintegrate();*/
        Comms.push();

    }

    public static void getNewID() throws GameActionException {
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

    public static void tryPlaceRatTrap() throws GameActionException {
        if (!rc.isActionReady() || Globals.spendableCheese <= TrapType.RAT_TRAP.buildCost) return;


        // If we are king and outnumbered, we use the reserve
        if (Globals.spendableCheese <= TrapType.RAT_TRAP.buildCost && !(allies.length  < enemies.length)) return;
        

        MapLocation target = null;
        if (EnemyTracker.nearestEnemyKing != null && rc.getLocation().isWithinDistanceSquared(EnemyTracker.nearestEnemyKing, UnitType.RAT_KING.visionConeRadiusSquared)) target = EnemyTracker.nearestEnemyKing;
        else if (EnemyTracker.nearestEnemyBaby != null && rc.getLocation().isWithinDistanceSquared(EnemyTracker.nearestEnemyBaby, UnitType.RAT_KING.visionConeRadiusSquared)) target = EnemyTracker.nearestEnemyBaby;

        if (target == null) return;

        if (PapaVision.getBFSValue(target) >= 1000000) return;

        int closestTrapDist = 999;
        MapLocation closestTrapLoc = null;
        int alreadyTraps = 0; // We count the number of traps on great locations
        // Kind of slow way of doing this, especially for rat king
        
        for(MapInfo info : rc.senseNearbyMapInfos(GameConstants.BUILD_DISTANCE_SQUARED)) {
            MapLocation loc = info.getMapLocation();
            int d = target.distanceSquaredTo(loc);
            if (d < closestTrapDist) {
                if (rc.canPlaceRatTrap(loc)) {
                    closestTrapLoc = loc;
                    closestTrapDist = d;
                } else if (d <= Constants.PLACE_TRAP_DISTANCE_SQ && info.getTrap() == TrapType.RAT_TRAP) {
                    alreadyTraps++;
                }
            }
        }
        
        //if (closestTrapLoc != null && closestTrapDist <= Constants.PLACE_TRAP_DISTANCE_SQ && alreadyTraps <= 2) {
        if (closestTrapLoc != null && closestTrapDist <= Constants.PLACE_TRAP_DISTANCE_SQ && alreadyTraps <= 2) {
            rc.placeRatTrap(closestTrapLoc);
        } 
    }


    // Blantantly copied from https://github.com/IvanGeffner/BC25/blob/master/basic45/Tower.java#L84 
    // We should run this occasionally when we change king position a lot
    public static void computeDirDists(){
        int dx, dy;
        MapLocation myLoc = rc.getLocation();
        dists[Direction.EAST.ordinal()] = mapW - myLoc.x - 1;
        dx = mapW - myLoc.x - 1;
        dy = mapH - myLoc.y - 1;
        dists[Direction.NORTHEAST.ordinal()] = Math.sqrt(2)*Math.min(dx,dy);
        dists[Direction.NORTH.ordinal()] = mapH - myLoc.y - 1;
        dx = mapW - myLoc.x - 1;
        dy = myLoc.y;
        dists[Direction.SOUTHEAST.ordinal()] = Math.sqrt(2)*Math.min(dx,dy);
        dists[Direction.WEST.ordinal()] = myLoc.x;
        dx = myLoc.x;
        dy = mapH - myLoc.y - 1;
        dists[Direction.NORTHWEST.ordinal()] = Math.sqrt(2)*Math.min(dx,dy);
        dx = myLoc.x;
        dy = myLoc.y;
        dists[Direction.SOUTHWEST.ordinal()] = Math.sqrt(2)*Math.min(dx,dy);
        dists[Direction.SOUTH.ordinal()] = myLoc.y;
    }

    public static Direction getBestDir(){
        Direction ans = null;
        double dAns = -1;
        
        if (rc.canBuildRat(rc.getLocation().add(Direction.NORTH).add(Direction.NORTH))) {

            double ndAns = dists[Direction.NORTH.ordinal()]/((babyDirCount[Direction.NORTH.ordinal()])+1);
            if (ndAns > dAns){
                dAns = ndAns;
                ans = Direction.NORTH;
            }
        }
        
        if (rc.canBuildRat(rc.getLocation().add(Direction.NORTHEAST).add(Direction.NORTHEAST))) {

            double ndAns = dists[Direction.NORTHEAST.ordinal()]/((babyDirCount[Direction.NORTHEAST.ordinal()])+1);
            if (ndAns > dAns){
                dAns = ndAns;
                ans = Direction.NORTHEAST;
            }
        }
        
        if (rc.canBuildRat(rc.getLocation().add(Direction.EAST).add(Direction.EAST))) {

            double ndAns = dists[Direction.EAST.ordinal()]/((babyDirCount[Direction.EAST.ordinal()])+1);
            if (ndAns > dAns){
                dAns = ndAns;
                ans = Direction.EAST;
            }
        }
        
        if (rc.canBuildRat(rc.getLocation().add(Direction.SOUTHEAST).add(Direction.SOUTHEAST))) {

            double ndAns = dists[Direction.SOUTHEAST.ordinal()]/((babyDirCount[Direction.SOUTHEAST.ordinal()])+1);
            if (ndAns > dAns){
                dAns = ndAns;
                ans = Direction.SOUTHEAST;
            }
        }
        
        if (rc.canBuildRat(rc.getLocation().add(Direction.SOUTH).add(Direction.SOUTH))) {

            double ndAns = dists[Direction.SOUTH.ordinal()]/((babyDirCount[Direction.SOUTH.ordinal()])+1);
            if (ndAns > dAns){
                dAns = ndAns;
                ans = Direction.SOUTH;
            }
        }
        
        if (rc.canBuildRat(rc.getLocation().add(Direction.SOUTHWEST).add(Direction.SOUTHWEST))) {

            double ndAns = dists[Direction.SOUTHWEST.ordinal()]/((babyDirCount[Direction.SOUTHWEST.ordinal()])+1);
            if (ndAns > dAns){
                dAns = ndAns;
                ans = Direction.SOUTHWEST;
            }
        }
        
        if (rc.canBuildRat(rc.getLocation().add(Direction.WEST).add(Direction.WEST))) {

            double ndAns = dists[Direction.WEST.ordinal()]/((babyDirCount[Direction.WEST.ordinal()])+1);
            if (ndAns > dAns){
                dAns = ndAns;
                ans = Direction.WEST;
            }
        }
        
        if (rc.canBuildRat(rc.getLocation().add(Direction.NORTHWEST).add(Direction.NORTHWEST))) {

            double ndAns = dists[Direction.NORTHWEST.ordinal()]/((babyDirCount[Direction.NORTHWEST.ordinal()])+1);
            if (ndAns > dAns){
                dAns = ndAns;
                ans = Direction.NORTHWEST;
            }
        }
        
        return ans;
    }

    public static void trySpawn() throws GameActionException {
        if (!rc.isActionReady()) return;

        // If we are king and outnumbered, we use the reserve
        if (Globals.spendableCheese < Globals.ratBuildCostBuffer
            && !(enemies.length > 0 && rc.getAllCheese()-Constants.MIN_CHEESE_BUFFER > Globals.ratBuildCost) && !(Globals.minNumBabyRats==0)) return;
        
        if(enemies.length > 0 && allies.length < 4 && rc.getAllCheese()-Constants.MIN_CHEESE_BUFFER > Globals.ratBuildCost) {
            emergencySpawn(EnemyTracker.nearestEnemyBaby, false);
            return;
        }
        
        if (((Globals.spendableCheese >= 4*Globals.ratBuildCost && Globals.maxNumBabyRats <= 4) 
            || (Globals.spendableCheese >= 200 && Globals.maxNumBabyRats <= 8) 
            || (Globals.spendableCheese >= 500 && Globals.maxNumBabyRats <= 12)
            || (Globals.spendableCheese >= 1000 && Globals.maxNumBabyRats <= 16)
            || (Globals.spendableCheese >= 2000)
            || CheeseMineTracker.cheeseCount >= Globals.ratBuildCost)
            && !(roundNum <= 100 && Globals.maxNumBabyRats >= 12)) {
            spawn();
        }
    }

    public static void spawn() throws GameActionException {
        Direction dir = getBestDir();
        if (dir == null) return;
        MapLocation loc = rc.getLocation().add(dir);
        if (rc.canBuildRat(loc.add(dir))) {
            if (rc.canTurn()) {
                rc.turn(rc.getLocation().directionTo(loc));
            }
            rc.buildRat(loc.add(dir));
            babyDirCount[dir.ordinal()]++;
        }
    }

    static public void emergencySpawn(MapLocation target, boolean spawnClose) throws GameActionException {
        if (!rc.isActionReady() || target == null && rc.getAllCheese() > Globals.ratBuildCostBuffer) return;

        // If we are king and outnumbered, we use the reserve
        //if (Globals.spendableCheese < Globals.ratBuildCostBuffer
        //    && !(enemies.length > 0 && rc.getAllCheese()-Constants.MIN_CHEESE_BUFFER > Globals.ratBuildCost) && !(Globals.minNumBabyRats==0)) return;
        
        //if (Globals.spendableCheese < 2000 && Globals.maxNumBabyRats > 16) return;
        
        MapLocation[] locs = new MapLocation[16];
        MapLocation bestLoc = null;
        MapLocation backup = null;
        int bestDist = 100000;
        int index = 0;
        MapLocation myLoc = rc.getLocation();
        MapLocation loc;
        
        
        
        loc = myLoc.translate(-2, -2);
        if (rc.canBuildRat(loc)) {
            rc.setIndicatorDot(loc, 0, 255, 255);

            int dist = loc.distanceSquaredTo(target);
            if (dist < bestDist && (spawnClose || dist != 1)) { // Distance one prevents us from getting rat napped immediately
                bestLoc = loc;
                bestDist = dist;
            }
        }
        
        
        
        loc = myLoc.translate(-2, -1);
        if (rc.canBuildRat(loc)) {
            rc.setIndicatorDot(loc, 0, 255, 255);

            int dist = loc.distanceSquaredTo(target);
            if (dist < bestDist && (spawnClose || dist != 1)) { // Distance one prevents us from getting rat napped immediately
                bestLoc = loc;
                bestDist = dist;
            }
        }
        
        
        
        loc = myLoc.translate(-2, 0);
        if (rc.canBuildRat(loc)) {
            rc.setIndicatorDot(loc, 0, 255, 255);

            int dist = loc.distanceSquaredTo(target);
            if (dist < bestDist && (spawnClose || dist != 1)) { // Distance one prevents us from getting rat napped immediately
                bestLoc = loc;
                bestDist = dist;
            }
        }
        
        
        
        loc = myLoc.translate(-2, 1);
        if (rc.canBuildRat(loc)) {
            rc.setIndicatorDot(loc, 0, 255, 255);

            int dist = loc.distanceSquaredTo(target);
            if (dist < bestDist && (spawnClose || dist != 1)) { // Distance one prevents us from getting rat napped immediately
                bestLoc = loc;
                bestDist = dist;
            }
        }
        
        
        
        loc = myLoc.translate(-2, 2);
        if (rc.canBuildRat(loc)) {
            rc.setIndicatorDot(loc, 0, 255, 255);

            int dist = loc.distanceSquaredTo(target);
            if (dist < bestDist && (spawnClose || dist != 1)) { // Distance one prevents us from getting rat napped immediately
                bestLoc = loc;
                bestDist = dist;
            }
        }
        
        
        
        
        
        loc = myLoc.translate(-1, -2);
        if (rc.canBuildRat(loc)) {
            rc.setIndicatorDot(loc, 0, 255, 255);

            int dist = loc.distanceSquaredTo(target);
            if (dist < bestDist && (spawnClose || dist != 1)) { // Distance one prevents us from getting rat napped immediately
                bestLoc = loc;
                bestDist = dist;
            }
        }
        
        
        
        
        
        
        
        
        
        loc = myLoc.translate(-1, 2);
        if (rc.canBuildRat(loc)) {
            rc.setIndicatorDot(loc, 0, 255, 255);

            int dist = loc.distanceSquaredTo(target);
            if (dist < bestDist && (spawnClose || dist != 1)) { // Distance one prevents us from getting rat napped immediately
                bestLoc = loc;
                bestDist = dist;
            }
        }
        
        
        
        
        
        loc = myLoc.translate(0, -2);
        if (rc.canBuildRat(loc)) {
            rc.setIndicatorDot(loc, 0, 255, 255);

            int dist = loc.distanceSquaredTo(target);
            if (dist < bestDist && (spawnClose || dist != 1)) { // Distance one prevents us from getting rat napped immediately
                bestLoc = loc;
                bestDist = dist;
            }
        }
        
        
        
        
        
        
        
        
        
        loc = myLoc.translate(0, 2);
        if (rc.canBuildRat(loc)) {
            rc.setIndicatorDot(loc, 0, 255, 255);

            int dist = loc.distanceSquaredTo(target);
            if (dist < bestDist && (spawnClose || dist != 1)) { // Distance one prevents us from getting rat napped immediately
                bestLoc = loc;
                bestDist = dist;
            }
        }
        
        
        
        
        
        loc = myLoc.translate(1, -2);
        if (rc.canBuildRat(loc)) {
            rc.setIndicatorDot(loc, 0, 255, 255);

            int dist = loc.distanceSquaredTo(target);
            if (dist < bestDist && (spawnClose || dist != 1)) { // Distance one prevents us from getting rat napped immediately
                bestLoc = loc;
                bestDist = dist;
            }
        }
        
        
        
        
        
        
        
        
        
        loc = myLoc.translate(1, 2);
        if (rc.canBuildRat(loc)) {
            rc.setIndicatorDot(loc, 0, 255, 255);

            int dist = loc.distanceSquaredTo(target);
            if (dist < bestDist && (spawnClose || dist != 1)) { // Distance one prevents us from getting rat napped immediately
                bestLoc = loc;
                bestDist = dist;
            }
        }
        
        
        
        
        
        loc = myLoc.translate(2, -2);
        if (rc.canBuildRat(loc)) {
            rc.setIndicatorDot(loc, 0, 255, 255);

            int dist = loc.distanceSquaredTo(target);
            if (dist < bestDist && (spawnClose || dist != 1)) { // Distance one prevents us from getting rat napped immediately
                bestLoc = loc;
                bestDist = dist;
            }
        }
        
        
        
        loc = myLoc.translate(2, -1);
        if (rc.canBuildRat(loc)) {
            rc.setIndicatorDot(loc, 0, 255, 255);

            int dist = loc.distanceSquaredTo(target);
            if (dist < bestDist && (spawnClose || dist != 1)) { // Distance one prevents us from getting rat napped immediately
                bestLoc = loc;
                bestDist = dist;
            }
        }
        
        
        
        loc = myLoc.translate(2, 0);
        if (rc.canBuildRat(loc)) {
            rc.setIndicatorDot(loc, 0, 255, 255);

            int dist = loc.distanceSquaredTo(target);
            if (dist < bestDist && (spawnClose || dist != 1)) { // Distance one prevents us from getting rat napped immediately
                bestLoc = loc;
                bestDist = dist;
            }
        }
        
        
        
        loc = myLoc.translate(2, 1);
        if (rc.canBuildRat(loc)) {
            rc.setIndicatorDot(loc, 0, 255, 255);

            int dist = loc.distanceSquaredTo(target);
            if (dist < bestDist && (spawnClose || dist != 1)) { // Distance one prevents us from getting rat napped immediately
                bestLoc = loc;
                bestDist = dist;
            }
        }
        
        
        
        loc = myLoc.translate(2, 2);
        if (rc.canBuildRat(loc)) {
            rc.setIndicatorDot(loc, 0, 255, 255);

            int dist = loc.distanceSquaredTo(target);
            if (dist < bestDist && (spawnClose || dist != 1)) { // Distance one prevents us from getting rat napped immediately
                bestLoc = loc;
                bestDist = dist;
            }
        }
        
        
        

        if (bestLoc == null) return;

        if (rc.canTurn()) {
            if (bestLoc.directionTo(target) != Direction.CENTER) {
                rc.turn(bestLoc.directionTo(target));
            } else {
                rc.turn(rc.getLocation().directionTo(bestLoc));
            }
        } 
        if(rc.canBuildRat(bestLoc)) rc.buildRat(bestLoc);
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
        // There is no blocking possible here, save the action for digging and spawning
        rc.setIndicatorDot(Utils.getNearestKingPart(rc.getLocation(), catPart), 0, 0, 0);
        if (catPart.isWithinDistanceSquared(Utils.getNearestKingPart(rc.getLocation(), catPart), 2)) return;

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
        if (rc.getHealth() < Constants.NEW_RAT_KING_HEALTH) {
            if(numAliveKings <= 1 && ((CatManager.nearestCatPart != null && CatManager.nearestCatPart.isWithinDistanceSquared(rc.getLocation(), 8)) || EnemyTracker.nearestEnemyBaby != null)) {
                MapLocation target = null;
                if (CheeseMineTracker.nearestMine != null && !rc.getLocation().isWithinDistanceSquared(CheeseMineTracker.nearestMine, 8)) {
                    target = CheeseMineTracker.nearestMine;
                } else if(CheeseMineTracker.bigCheeseMine != null && !rc.getLocation().isWithinDistanceSquared(CheeseMineTracker.bigCheeseMine, 8)) {
                    target = CheeseMineTracker.bigCheeseMine;
                } else if (target == null) {
                    target = PapaVision.getFreeUpgradeLoc(); // I've never had this happen so I don't even know if it works
                    System.out.println("No cheese mine found, using loc backup!!!!!!!!!!!!!!!");
                }
                if(target != null) {
                    // Desperately spawn more towards upgrade target
                    if(Globals.maxNumBabyRats <= 8 || rc.getAllCheese() > 500 && rc.getLocation().isWithinDistanceSquared(target, 70)) emergencySpawn(target, true);
                    
                    rc.setIndicatorLine(rc.getLocation(), target, 0, 255, 0);
                    

                    Comms.writeUpgradeLoc(Utils.locToInt(target));
                }
            } else {
                Comms.writeUpgradeLoc(0);
            }
        } else if(CheeseMineTracker.bigCheeseMine != null && !rc.getLocation().isWithinDistanceSquared(CheeseMineTracker.bigCheeseMine, Constants.NEW_RAT_KING_DISTANCE*Constants.NEW_RAT_KING_DISTANCE) && Globals.maxNumBabyRats >= 16 && numAliveKings <= 5) {
            Comms.writeUpgradeLoc(Utils.locToInt(CheeseMineTracker.bigCheeseMine));
        } else {
            Comms.writeUpgradeLoc(0);
        }
    }

    public static MapLocation getTarget() throws GameActionException {
        MapLocation target = null;

        Debug.debugStr.append("kings=" + numAliveKings);
        if(numAliveKings <= 1) {
            if (CheeseMineTracker.bestMine != null) {
                
                rc.setIndicatorLine(rc.getLocation(), CheeseMineTracker.bestMine, 255, 0, 0);
                
                target = CheeseMineTracker.bestMine;
            }
        } else {
            if (CheeseMineTracker.bestFacilityLocation != null) {
                
                rc.setIndicatorLine(rc.getLocation(), CheeseMineTracker.bestFacilityLocation, 255, 255, 0);
                

                // If we are not blocking any holes and best facility location is a wall we stand still.
                if (!(rc.canSenseLocation(CheeseMineTracker.bestFacilityLocation) && rc.senseMapInfo(CheeseMineTracker.bestFacilityLocation).isWall() && !PapaVision.blockingHole())) {
                    target = CheeseMineTracker.bestFacilityLocation;
                }
            }
        }

        if (target != null && rc.getLocation().distanceSquaredTo(CheeseMineTracker.bestFacilityLocation) < 16) {
            // If we are close to target, we can go for other things
            // This should help teleport cheese through walls
            if (mostCheeseAllyAmount >= 70) {
                return mostCheeseAlly;
            }

            if (nearestCheeseLoc != null && rc.getAllCheese() <= Constants.RAT_KING_PICKUP_CHEESE_THRESHOLD && allies.length == 0) {
                System.out.println("Going cheese");
                return nearestCheeseLoc;
            }
        } else {
            return target;
        }

        // No target, return explore target
        //return null;
        return Explore.getExploreTarget();
    }
}