package current;
import battlecode.common.*;

public class BaseRobot {

    static RobotController rc;
    static int mapH, mapW;
    static int roundNum;
    static Team team;
    static Team opponent;

    public static MapLocation target;
    public static MapLocation exploreTarget;
    public static MapLocation nearestCheeseLoc;
    public static MapLocation centerLoc;
    public static int cheeseCount = 0;

    public static MapLocation nearestRatKing;
    public static MapLocation nearestRatKingPart;

    public static int numAliveKings = 0;
    
    public static MapLocation kingLoc0 = null;
    public static boolean isKingAlive0 = false;
    public static boolean isKingGettingRushed0 = false;
    public static boolean isKingLowHP0 = false;
    
    public static MapLocation kingLoc1 = null;
    public static boolean isKingAlive1 = false;
    public static boolean isKingGettingRushed1 = false;
    public static boolean isKingLowHP1 = false;
    
    public static MapLocation kingLoc2 = null;
    public static boolean isKingAlive2 = false;
    public static boolean isKingGettingRushed2 = false;
    public static boolean isKingLowHP2 = false;
    
    public static MapLocation kingLoc3 = null;
    public static boolean isKingAlive3 = false;
    public static boolean isKingGettingRushed3 = false;
    public static boolean isKingLowHP3 = false;
    
    public static MapLocation kingLoc4 = null;
    public static boolean isKingAlive4 = false;
    public static boolean isKingGettingRushed4 = false;
    public static boolean isKingLowHP4 = false;
    


    public static MapLocation upgradeLoc = null;
    public static int upgradeLocExpiration = 0;

    public static int bornRound = 0;

    public static void init(RobotController rc) {
        BaseRobot.rc = rc;
        mapH = rc.getMapHeight(); mapW = rc.getMapWidth();
        roundNum = rc.getRoundNum();
        bornRound = roundNum;
        team = rc.getTeam();
        opponent = team.opponent();
        FastMath.init();
        Explore.initExploreDirection();
        exploreTarget = Explore.getExploreTarget();
        centerLoc = new MapLocation(mapW / 2, mapH / 2);

        Debug.start(); // This just makes sure that we initialize even in production mode
    }

    public static RobotInfo[] allies;
    public static RobotInfo[] enemies;
    public static RobotInfo[] cats;
    public static MapInfo[] senseableInfos;
    public static MapLocation nearestAllyLoc = null;
    public static RobotInfo nearestAlly = null;
    public static MapLocation mostCheeseAlly = null;
    public static int mostCheeseAllyAmount = 0;

    public static void initTurn() throws GameActionException {
        
        allies = rc.senseNearbyRobots(-1, team);
        EnemyTracker.update(); // Updates enemies
        CatManager.update();
        


        mostCheeseAlly = null;
        
        mostCheeseAllyAmount = 0;
        int bestDist = 9999;
        for(RobotInfo r : allies) {
            int d = rc.getLocation().distanceSquaredTo(r.getLocation());
            if(d < bestDist) {
                bestDist = d;
                nearestAllyLoc = r.getLocation();
                nearestAlly = r;
            }
            int c = r.getRawCheeseAmount();
            if(c > mostCheeseAllyAmount) {
                mostCheeseAllyAmount = c;
                mostCheeseAlly = r.getLocation();
            }
        }

        // Expire upgrade
        if(upgradeLoc != null) {
            if(nearestRatKing.distanceSquaredTo(upgradeLoc) <= 5 || (roundNum - upgradeLocExpiration > Constants.UPGRADE_ROUND_EXPIRATION)) {
                upgradeLoc = null;
            }
        }
    }

    public static void tryAttackEnemy() throws GameActionException {
        if(!rc.isActionReady()) return;

        if(rc.getType().isRatKingType()) {
            // Determine best enemy to attack
            RobotInfo bestEnemy = null;
            for(RobotInfo enemy : rc.senseNearbyRobots(GameConstants.RAT_KING_ATTACK_DISTANCE_SQUARED, opponent)) {
                //rc.setIndicatorDot(enemy.getLocation(), 255, 0, 255);
                if(enemy.getType().isRatKingType()) {
                    bestEnemy = enemy;
                } else if(rc.canAttack(enemy.getLocation())) {
                    if(bestEnemy == null) bestEnemy = enemy;
                    if(bestEnemy.getType() == UnitType.RAT_KING) continue;
                    else if(enemy.getHealth() < bestEnemy.getHealth()) bestEnemy = enemy;
                }
            }

            if(bestEnemy == null) return;
            
            if(bestEnemy.getType().isRatKingType()) {
                MapLocation atkLoc = Utils.getAttackableKingPart(bestEnemy.getLocation());
                if(atkLoc != null) {
                    rc.attack(atkLoc, Globals.avgCheeseFlow > 0 ? (int) Globals.avgCheeseFlow : 0);
                } else {
                    System.out.println("Could not attack");
                }
                return;
            }
            MapLocation loc = bestEnemy.getLocation();
            
            if(rc.canAttack(loc)) {
                int cheeseSqrt = bestEnemy.getHealth() - GameConstants.RAT_BITE_DAMAGE;
                if (Globals.spendableCheese > Constants.CHEESE_BUFFER && cheeseSqrt * cheeseSqrt+1 <= Constants.ONE_SHOT_THRESHOLD) {
                    rc.attack(loc, cheeseSqrt * cheeseSqrt+1);
                } else if (Globals.spendableCheese > Constants.CHEESE_BUFFER) {
                    int healthDiff = bestEnemy.getHealth() - rc.getHealth();
                    if (healthDiff >= 10) { // Defensive
                        System.out.println("defensive attack");
                        int extraDmg = healthDiff - 10;
                        if ((extraDmg-1)*(extraDmg-1)+1 <= Constants.SPONSOR_ATTACK_DURING_STABILITY) { // Attack to match health
                            rc.attack(loc, (extraDmg-1)*(extraDmg-1)+1);
                        } else { // Too expensive to match health
                            rc.attack(loc); // TODO: perhaps place traps
                        }
                    } else { // Offensive attack
                        System.out.println("offense attack");
                        rc.attack(loc, (healthDiff >= 0 && healthDiff*healthDiff+1 <= Constants.SPONSOR_ATTACK_DURING_STABILITY) ? healthDiff*healthDiff+1 : 0);
                    }
                } else {
                    rc.attack(loc);
                }
            }
        } else {
            
        }
    }

    public static void tryPlaceRatTrap() throws GameActionException {
        if (!rc.isActionReady() || Globals.spendableCheese <= TrapType.RAT_TRAP.buildCost) return;

        if (rc.getType() == UnitType.BABY_RAT 
            && !(enemies.length >= 3 || rc.getRawCheese() > TrapType.RAT_TRAP.buildCost*2)) return;
        // If we are king and outnumbered, we use the reserve
        if(rc.getType() == UnitType.RAT_KING && Globals.spendableCheese <= TrapType.RAT_TRAP.buildCost 
            && !(allies.length  < enemies.length)) return;
        

        // TODO: We want to go for the most dense enemy locs
        MapLocation target = null;
        if(EnemyTracker.nearestEnemyKing != null 
            && rc.getLocation().distanceSquaredTo(EnemyTracker.nearestEnemyKing) <= rc.getType().visionConeRadiusSquared) target = EnemyTracker.nearestEnemyKing;
        else if(EnemyTracker.nearestEnemyBaby != null 
        && rc.getLocation().distanceSquaredTo(EnemyTracker.nearestEnemyBaby) <= rc.getType().visionConeRadiusSquared) target = EnemyTracker.nearestEnemyBaby;

        if(target == null) return;

        if ((rc.getType() == UnitType.RAT_KING ? (PapaVision.getBFSValue(target) >= 1000000) : (BabyVision.getBFSValue(target) >= 1000000))) return;

        int closestTrapDist = 999;
        MapLocation closestTrapLoc = null;
        int alreadyTraps = 0; // We count the number of traps on great locations
        // Kind of slow way of doing this, especially for rat king
        for(MapInfo info : rc.senseNearbyMapInfos(rc.getType() == UnitType.BABY_RAT ? GameConstants.BUILD_DISTANCE_SQUARED : -1)) {
            MapLocation loc = info.getMapLocation();
            int d = target.distanceSquaredTo(loc);
            if (d < closestTrapDist) {
                if (rc.canPlaceRatTrap(loc)) {
                    closestTrapLoc = loc;
                    closestTrapDist = d;
                } else if(d <= Constants.PLACE_TRAP_DISTANCE_SQ && info.getTrap() == TrapType.RAT_TRAP) {
                    alreadyTraps++;
                }
            }
        }
        
        if (closestTrapLoc != null && closestTrapDist <= Constants.PLACE_TRAP_DISTANCE_SQ && alreadyTraps <= 2) {
            rc.placeRatTrap(closestTrapLoc);
        } 
    }

    public static void pickUpCheese() throws GameActionException {
        int bestDist = 9999;
        cheeseCount = 0;
        if(nearestCheeseLoc != null) {
            boolean canBFS = rc.getType() == UnitType.RAT_KING ? (PapaVision.getBFSValue(nearestCheeseLoc) < 1000000) : (BabyVision.getBFSValue(nearestCheeseLoc) < 1000000);
            if(((rc.canSenseLocation(nearestCheeseLoc) && rc.senseMapInfo(nearestCheeseLoc).getCheeseAmount() == 0) || !canBFS)) {
                nearestCheeseLoc = null;
            }
        }

        for(MapInfo info : rc.senseNearbyMapInfos()) {
            if(info.getCheeseAmount() <= 0) continue;
            MapLocation loc = info.getMapLocation();
            if((rc.getType() == UnitType.RAT_KING ? (PapaVision.getBFSValue(loc) >= 1000000 && !loc.isAdjacentTo(rc.getLocation())) : (BabyVision.getBFSValue(loc) >= 100))) continue;
            int dist = rc.getLocation().distanceSquaredTo(loc);
            cheeseCount += info.getCheeseAmount();

            if(dist < bestDist) {
                bestDist = dist;
                nearestCheeseLoc = loc;
            }
        }
        if(nearestCheeseLoc != null) rc.setIndicatorLine(rc.getLocation(), nearestCheeseLoc, 255, 255, 0);
        if(nearestCheeseLoc != null && rc.canPickUpCheese(nearestCheeseLoc)) {
            rc.pickUpCheese(nearestCheeseLoc);
        }
    }

    public static void computeAllyKingInfo() throws GameActionException {
        numAliveKings = 0;
        nearestRatKing = null;
        MapLocation myloc = rc.getLocation();
        int bestDist = 99999;
        MapLocation loc;
        int dist;
        int heart;
        
        
        heart = Comms.readRatkingHeartbeat(0);
        if((heart == 1+(roundNum %  3) || heart == 1+((roundNum-1) % 3))) {
            numAliveKings++;
            isKingAlive0 = true;
            isKingGettingRushed0 = Comms.readRatkingRush(0) > 0 ? true : false;
            isKingLowHP0 = Comms.readRatkingLowhp(0) > 0 ? true : false;

            kingLoc0 = Utils.intToLoc(Comms.readRatkingLoc(0));
            if (kingLoc0 != null) {
                dist = myloc.distanceSquaredTo(kingLoc0);
                if(dist >= 2 && dist < bestDist || nearestRatKing == null) {
                    nearestRatKing = kingLoc0;
                    bestDist = dist;
                }
                rc.setIndicatorLine(myloc, kingLoc0, 0, 0, 0);
            }
        } else if(heart != 0) {
            if(rc.getType() == UnitType.RAT_KING) Comms.writeRatkingHeartbeat(0, 0); // Mark as dead
            isKingAlive0 = false;
        } else {
            isKingAlive0 = false;
        }
        
        
        heart = Comms.readRatkingHeartbeat(1);
        if((heart == 1+(roundNum %  3) || heart == 1+((roundNum-1) % 3))) {
            numAliveKings++;
            isKingAlive1 = true;
            isKingGettingRushed1 = Comms.readRatkingRush(1) > 0 ? true : false;
            isKingLowHP1 = Comms.readRatkingLowhp(1) > 0 ? true : false;

            kingLoc1 = Utils.intToLoc(Comms.readRatkingLoc(1));
            if (kingLoc1 != null) {
                dist = myloc.distanceSquaredTo(kingLoc1);
                if(dist >= 2 && dist < bestDist || nearestRatKing == null) {
                    nearestRatKing = kingLoc1;
                    bestDist = dist;
                }
                rc.setIndicatorLine(myloc, kingLoc1, 0, 0, 0);
            }
        } else if(heart != 0) {
            if(rc.getType() == UnitType.RAT_KING) Comms.writeRatkingHeartbeat(1, 0); // Mark as dead
            isKingAlive1 = false;
        } else {
            isKingAlive1 = false;
        }
        
        
        heart = Comms.readRatkingHeartbeat(2);
        if((heart == 1+(roundNum %  3) || heart == 1+((roundNum-1) % 3))) {
            numAliveKings++;
            isKingAlive2 = true;
            isKingGettingRushed2 = Comms.readRatkingRush(2) > 0 ? true : false;
            isKingLowHP2 = Comms.readRatkingLowhp(2) > 0 ? true : false;

            kingLoc2 = Utils.intToLoc(Comms.readRatkingLoc(2));
            if (kingLoc2 != null) {
                dist = myloc.distanceSquaredTo(kingLoc2);
                if(dist >= 2 && dist < bestDist || nearestRatKing == null) {
                    nearestRatKing = kingLoc2;
                    bestDist = dist;
                }
                rc.setIndicatorLine(myloc, kingLoc2, 0, 0, 0);
            }
        } else if(heart != 0) {
            if(rc.getType() == UnitType.RAT_KING) Comms.writeRatkingHeartbeat(2, 0); // Mark as dead
            isKingAlive2 = false;
        } else {
            isKingAlive2 = false;
        }
        
        
        heart = Comms.readRatkingHeartbeat(3);
        if((heart == 1+(roundNum %  3) || heart == 1+((roundNum-1) % 3))) {
            numAliveKings++;
            isKingAlive3 = true;
            isKingGettingRushed3 = Comms.readRatkingRush(3) > 0 ? true : false;
            isKingLowHP3 = Comms.readRatkingLowhp(3) > 0 ? true : false;

            kingLoc3 = Utils.intToLoc(Comms.readRatkingLoc(3));
            if (kingLoc3 != null) {
                dist = myloc.distanceSquaredTo(kingLoc3);
                if(dist >= 2 && dist < bestDist || nearestRatKing == null) {
                    nearestRatKing = kingLoc3;
                    bestDist = dist;
                }
                rc.setIndicatorLine(myloc, kingLoc3, 0, 0, 0);
            }
        } else if(heart != 0) {
            if(rc.getType() == UnitType.RAT_KING) Comms.writeRatkingHeartbeat(3, 0); // Mark as dead
            isKingAlive3 = false;
        } else {
            isKingAlive3 = false;
        }
        
        
        heart = Comms.readRatkingHeartbeat(4);
        if((heart == 1+(roundNum %  3) || heart == 1+((roundNum-1) % 3))) {
            numAliveKings++;
            isKingAlive4 = true;
            isKingGettingRushed4 = Comms.readRatkingRush(4) > 0 ? true : false;
            isKingLowHP4 = Comms.readRatkingLowhp(4) > 0 ? true : false;

            kingLoc4 = Utils.intToLoc(Comms.readRatkingLoc(4));
            if (kingLoc4 != null) {
                dist = myloc.distanceSquaredTo(kingLoc4);
                if(dist >= 2 && dist < bestDist || nearestRatKing == null) {
                    nearestRatKing = kingLoc4;
                    bestDist = dist;
                }
                rc.setIndicatorLine(myloc, kingLoc4, 0, 0, 0);
            }
        } else if(heart != 0) {
            if(rc.getType() == UnitType.RAT_KING) Comms.writeRatkingHeartbeat(4, 0); // Mark as dead
            isKingAlive4 = false;
        } else {
            isKingAlive4 = false;
        }
        
        if(nearestRatKing != null) nearestRatKingPart = Utils.getNearestKingPart(nearestRatKing);
    }

    public static void tryPlaceCatTrap() throws GameActionException {
        if (!rc.isCooperation() || CatManager.nearestCatPart == null || !rc.isActionReady()) return;
        if (!rc.getLocation().isWithinDistanceSquared(CatManager.nearestCat.getLocation(), rc.getType().visionConeRadiusSquared)) return;
        if (!(Globals.spendableCheese > 1000 && rc.isCooperation() && roundNum >= 100)) return;

        MapLocation catPart = CatManager.nearestCatPart;

        int closestTrapDist = 999;
        MapLocation closestTrapLoc = null;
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
        }
            
        if(closestTrapLoc != null && closestTrapDist <= 2) rc.placeCatTrap(closestTrapLoc);
    }
}