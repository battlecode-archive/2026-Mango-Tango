
package current;
import battlecode.common.*;

public class Globals extends BaseRobot {

    static double avgCheeseFlow = 0;
    static int lastTotalCheese = GameConstants.CHEESE_SPAWN_AMOUNT;

    public static double spendableCheese = 0;
    public static int totalCheese = rc.getAllCheese();
    public static int minNumBabyRats = 0;
    public static int maxNumBabyRats = 0;
    public static int ratBuildCost = GameConstants.BUILD_ROBOT_BASE_COST;
    public static int ratBuildCostBuffer = ratBuildCost * Constants.RAT_BUILD_BUFFER;

    public static boolean ratTrapLimitReached = false;

    public static void calculate() throws GameActionException {
        totalCheese = rc.getAllCheese();
        int cheeseChange = totalCheese - lastTotalCheese;
        lastTotalCheese = totalCheese;
        int globalCheese = rc.getGlobalCheese();

        // Calculate Exponential moving average
        final double ALPHA = Constants.EMA_ALPHA;
        avgCheeseFlow = ALPHA * cheeseChange
                    + (1 - ALPHA) * avgCheeseFlow;

        
        if (avgCheeseFlow < 0) spendableCheese = totalCheese + avgCheeseFlow * Constants.CHEESE_PENALTY_MULTIPLIER;
        else spendableCheese = totalCheese;

        spendableCheese -= Constants.CHEESE_BUFFER;

        if (totalCheese <= Constants.MIN_CHEESE_BUFFER) spendableCheese = 0;

        ratBuildCost = rc.getCurrentRatCost();
        ratBuildCostBuffer = ratBuildCost * Constants.RAT_BUILD_BUFFER;
        
        minNumBabyRats = GameConstants.NUM_ROBOTS_FOR_COST_INCREASE*((ratBuildCost-GameConstants.BUILD_ROBOT_BASE_COST)/GameConstants.BUILD_ROBOT_COST_INCREASE);
        maxNumBabyRats = minNumBabyRats + GameConstants.NUM_ROBOTS_FOR_COST_INCREASE-1;
        //Debug.debugStr.append("stability " + avgCheeseFlow);




        /*
            We test for the rat trap limit
        */

        

        // Checks 8 different locations
        ratTrapLimitReached = false;
        int canNotPlaceCount = 0;
        int maybePlaceCount = 0;
        MapLocation loc;
        trapTestLoop:
            if (rc.getType() == UnitType.RAT_KING) {
                
                loc = rc.getLocation().add(Direction.NORTH).add(Direction.NORTH);
                
        if (rc.canSenseLocation(loc)) {
            MapInfo mi = rc.senseMapInfo(loc);
            if(rc.isActionReady()
            && mi.isPassable() 
            && !mi.hasCheeseMine() 
            && mi.getTrap() == TrapType.NONE 
            && !rc.canSenseRobotAtLocation(loc)
            && TrapType.RAT_TRAP.buildCost <= rc.getAllCheese()) {
                maybePlaceCount++;
                //System.out.println("Maybe");
                if (!rc.canPlaceRatTrap(loc)) {
                    canNotPlaceCount++;
                    //System.out.println("NOT??");
                } else {
                    if(canNotPlaceCount > 0) {
                        System.out.println("Enemy trap at " + loc);
                    }
                    // If there is a placeable trap then we know for sure the limit isn't reached
                    maybePlaceCount = 0;
                    canNotPlaceCount = 0;
                    break trapTestLoop;
                }
            }
        }
        
                
                loc = rc.getLocation().add(Direction.NORTHEAST).add(Direction.NORTHEAST);
                
        if (rc.canSenseLocation(loc)) {
            MapInfo mi = rc.senseMapInfo(loc);
            if(rc.isActionReady()
            && mi.isPassable() 
            && !mi.hasCheeseMine() 
            && mi.getTrap() == TrapType.NONE 
            && !rc.canSenseRobotAtLocation(loc)
            && TrapType.RAT_TRAP.buildCost <= rc.getAllCheese()) {
                maybePlaceCount++;
                //System.out.println("Maybe");
                if (!rc.canPlaceRatTrap(loc)) {
                    canNotPlaceCount++;
                    //System.out.println("NOT??");
                } else {
                    if(canNotPlaceCount > 0) {
                        System.out.println("Enemy trap at " + loc);
                    }
                    // If there is a placeable trap then we know for sure the limit isn't reached
                    maybePlaceCount = 0;
                    canNotPlaceCount = 0;
                    break trapTestLoop;
                }
            }
        }
        
                
                loc = rc.getLocation().add(Direction.EAST).add(Direction.EAST);
                
        if (rc.canSenseLocation(loc)) {
            MapInfo mi = rc.senseMapInfo(loc);
            if(rc.isActionReady()
            && mi.isPassable() 
            && !mi.hasCheeseMine() 
            && mi.getTrap() == TrapType.NONE 
            && !rc.canSenseRobotAtLocation(loc)
            && TrapType.RAT_TRAP.buildCost <= rc.getAllCheese()) {
                maybePlaceCount++;
                //System.out.println("Maybe");
                if (!rc.canPlaceRatTrap(loc)) {
                    canNotPlaceCount++;
                    //System.out.println("NOT??");
                } else {
                    if(canNotPlaceCount > 0) {
                        System.out.println("Enemy trap at " + loc);
                    }
                    // If there is a placeable trap then we know for sure the limit isn't reached
                    maybePlaceCount = 0;
                    canNotPlaceCount = 0;
                    break trapTestLoop;
                }
            }
        }
        
                
                loc = rc.getLocation().add(Direction.SOUTHEAST).add(Direction.SOUTHEAST);
                
        if (rc.canSenseLocation(loc)) {
            MapInfo mi = rc.senseMapInfo(loc);
            if(rc.isActionReady()
            && mi.isPassable() 
            && !mi.hasCheeseMine() 
            && mi.getTrap() == TrapType.NONE 
            && !rc.canSenseRobotAtLocation(loc)
            && TrapType.RAT_TRAP.buildCost <= rc.getAllCheese()) {
                maybePlaceCount++;
                //System.out.println("Maybe");
                if (!rc.canPlaceRatTrap(loc)) {
                    canNotPlaceCount++;
                    //System.out.println("NOT??");
                } else {
                    if(canNotPlaceCount > 0) {
                        System.out.println("Enemy trap at " + loc);
                    }
                    // If there is a placeable trap then we know for sure the limit isn't reached
                    maybePlaceCount = 0;
                    canNotPlaceCount = 0;
                    break trapTestLoop;
                }
            }
        }
        
                
                loc = rc.getLocation().add(Direction.SOUTH).add(Direction.SOUTH);
                
        if (rc.canSenseLocation(loc)) {
            MapInfo mi = rc.senseMapInfo(loc);
            if(rc.isActionReady()
            && mi.isPassable() 
            && !mi.hasCheeseMine() 
            && mi.getTrap() == TrapType.NONE 
            && !rc.canSenseRobotAtLocation(loc)
            && TrapType.RAT_TRAP.buildCost <= rc.getAllCheese()) {
                maybePlaceCount++;
                //System.out.println("Maybe");
                if (!rc.canPlaceRatTrap(loc)) {
                    canNotPlaceCount++;
                    //System.out.println("NOT??");
                } else {
                    if(canNotPlaceCount > 0) {
                        System.out.println("Enemy trap at " + loc);
                    }
                    // If there is a placeable trap then we know for sure the limit isn't reached
                    maybePlaceCount = 0;
                    canNotPlaceCount = 0;
                    break trapTestLoop;
                }
            }
        }
        
                
                loc = rc.getLocation().add(Direction.SOUTHWEST).add(Direction.SOUTHWEST);
                
        if (rc.canSenseLocation(loc)) {
            MapInfo mi = rc.senseMapInfo(loc);
            if(rc.isActionReady()
            && mi.isPassable() 
            && !mi.hasCheeseMine() 
            && mi.getTrap() == TrapType.NONE 
            && !rc.canSenseRobotAtLocation(loc)
            && TrapType.RAT_TRAP.buildCost <= rc.getAllCheese()) {
                maybePlaceCount++;
                //System.out.println("Maybe");
                if (!rc.canPlaceRatTrap(loc)) {
                    canNotPlaceCount++;
                    //System.out.println("NOT??");
                } else {
                    if(canNotPlaceCount > 0) {
                        System.out.println("Enemy trap at " + loc);
                    }
                    // If there is a placeable trap then we know for sure the limit isn't reached
                    maybePlaceCount = 0;
                    canNotPlaceCount = 0;
                    break trapTestLoop;
                }
            }
        }
        
                
                loc = rc.getLocation().add(Direction.WEST).add(Direction.WEST);
                
        if (rc.canSenseLocation(loc)) {
            MapInfo mi = rc.senseMapInfo(loc);
            if(rc.isActionReady()
            && mi.isPassable() 
            && !mi.hasCheeseMine() 
            && mi.getTrap() == TrapType.NONE 
            && !rc.canSenseRobotAtLocation(loc)
            && TrapType.RAT_TRAP.buildCost <= rc.getAllCheese()) {
                maybePlaceCount++;
                //System.out.println("Maybe");
                if (!rc.canPlaceRatTrap(loc)) {
                    canNotPlaceCount++;
                    //System.out.println("NOT??");
                } else {
                    if(canNotPlaceCount > 0) {
                        System.out.println("Enemy trap at " + loc);
                    }
                    // If there is a placeable trap then we know for sure the limit isn't reached
                    maybePlaceCount = 0;
                    canNotPlaceCount = 0;
                    break trapTestLoop;
                }
            }
        }
        
                
                loc = rc.getLocation().add(Direction.NORTHWEST).add(Direction.NORTHWEST);
                
        if (rc.canSenseLocation(loc)) {
            MapInfo mi = rc.senseMapInfo(loc);
            if(rc.isActionReady()
            && mi.isPassable() 
            && !mi.hasCheeseMine() 
            && mi.getTrap() == TrapType.NONE 
            && !rc.canSenseRobotAtLocation(loc)
            && TrapType.RAT_TRAP.buildCost <= rc.getAllCheese()) {
                maybePlaceCount++;
                //System.out.println("Maybe");
                if (!rc.canPlaceRatTrap(loc)) {
                    canNotPlaceCount++;
                    //System.out.println("NOT??");
                } else {
                    if(canNotPlaceCount > 0) {
                        System.out.println("Enemy trap at " + loc);
                    }
                    // If there is a placeable trap then we know for sure the limit isn't reached
                    maybePlaceCount = 0;
                    canNotPlaceCount = 0;
                    break trapTestLoop;
                }
            }
        }
        
                
            } else {
                
                loc = rc.getLocation().add(Direction.NORTH);
                
        if (rc.canSenseLocation(loc)) {
            MapInfo mi = rc.senseMapInfo(loc);
            if(rc.isActionReady()
            && mi.isPassable() 
            && !mi.hasCheeseMine() 
            && mi.getTrap() == TrapType.NONE 
            && !rc.canSenseRobotAtLocation(loc)
            && TrapType.RAT_TRAP.buildCost <= rc.getAllCheese()) {
                maybePlaceCount++;
                //System.out.println("Maybe");
                if (!rc.canPlaceRatTrap(loc)) {
                    canNotPlaceCount++;
                    //System.out.println("NOT??");
                } else {
                    if(canNotPlaceCount > 0) {
                        System.out.println("Enemy trap at " + loc);
                    }
                    // If there is a placeable trap then we know for sure the limit isn't reached
                    maybePlaceCount = 0;
                    canNotPlaceCount = 0;
                    break trapTestLoop;
                }
            }
        }
        
                
                loc = rc.getLocation().add(Direction.NORTHEAST);
                
        if (rc.canSenseLocation(loc)) {
            MapInfo mi = rc.senseMapInfo(loc);
            if(rc.isActionReady()
            && mi.isPassable() 
            && !mi.hasCheeseMine() 
            && mi.getTrap() == TrapType.NONE 
            && !rc.canSenseRobotAtLocation(loc)
            && TrapType.RAT_TRAP.buildCost <= rc.getAllCheese()) {
                maybePlaceCount++;
                //System.out.println("Maybe");
                if (!rc.canPlaceRatTrap(loc)) {
                    canNotPlaceCount++;
                    //System.out.println("NOT??");
                } else {
                    if(canNotPlaceCount > 0) {
                        System.out.println("Enemy trap at " + loc);
                    }
                    // If there is a placeable trap then we know for sure the limit isn't reached
                    maybePlaceCount = 0;
                    canNotPlaceCount = 0;
                    break trapTestLoop;
                }
            }
        }
        
                
                loc = rc.getLocation().add(Direction.EAST);
                
        if (rc.canSenseLocation(loc)) {
            MapInfo mi = rc.senseMapInfo(loc);
            if(rc.isActionReady()
            && mi.isPassable() 
            && !mi.hasCheeseMine() 
            && mi.getTrap() == TrapType.NONE 
            && !rc.canSenseRobotAtLocation(loc)
            && TrapType.RAT_TRAP.buildCost <= rc.getAllCheese()) {
                maybePlaceCount++;
                //System.out.println("Maybe");
                if (!rc.canPlaceRatTrap(loc)) {
                    canNotPlaceCount++;
                    //System.out.println("NOT??");
                } else {
                    if(canNotPlaceCount > 0) {
                        System.out.println("Enemy trap at " + loc);
                    }
                    // If there is a placeable trap then we know for sure the limit isn't reached
                    maybePlaceCount = 0;
                    canNotPlaceCount = 0;
                    break trapTestLoop;
                }
            }
        }
        
                
                loc = rc.getLocation().add(Direction.SOUTHEAST);
                
        if (rc.canSenseLocation(loc)) {
            MapInfo mi = rc.senseMapInfo(loc);
            if(rc.isActionReady()
            && mi.isPassable() 
            && !mi.hasCheeseMine() 
            && mi.getTrap() == TrapType.NONE 
            && !rc.canSenseRobotAtLocation(loc)
            && TrapType.RAT_TRAP.buildCost <= rc.getAllCheese()) {
                maybePlaceCount++;
                //System.out.println("Maybe");
                if (!rc.canPlaceRatTrap(loc)) {
                    canNotPlaceCount++;
                    //System.out.println("NOT??");
                } else {
                    if(canNotPlaceCount > 0) {
                        System.out.println("Enemy trap at " + loc);
                    }
                    // If there is a placeable trap then we know for sure the limit isn't reached
                    maybePlaceCount = 0;
                    canNotPlaceCount = 0;
                    break trapTestLoop;
                }
            }
        }
        
                
                loc = rc.getLocation().add(Direction.SOUTH);
                
        if (rc.canSenseLocation(loc)) {
            MapInfo mi = rc.senseMapInfo(loc);
            if(rc.isActionReady()
            && mi.isPassable() 
            && !mi.hasCheeseMine() 
            && mi.getTrap() == TrapType.NONE 
            && !rc.canSenseRobotAtLocation(loc)
            && TrapType.RAT_TRAP.buildCost <= rc.getAllCheese()) {
                maybePlaceCount++;
                //System.out.println("Maybe");
                if (!rc.canPlaceRatTrap(loc)) {
                    canNotPlaceCount++;
                    //System.out.println("NOT??");
                } else {
                    if(canNotPlaceCount > 0) {
                        System.out.println("Enemy trap at " + loc);
                    }
                    // If there is a placeable trap then we know for sure the limit isn't reached
                    maybePlaceCount = 0;
                    canNotPlaceCount = 0;
                    break trapTestLoop;
                }
            }
        }
        
                
                loc = rc.getLocation().add(Direction.SOUTHWEST);
                
        if (rc.canSenseLocation(loc)) {
            MapInfo mi = rc.senseMapInfo(loc);
            if(rc.isActionReady()
            && mi.isPassable() 
            && !mi.hasCheeseMine() 
            && mi.getTrap() == TrapType.NONE 
            && !rc.canSenseRobotAtLocation(loc)
            && TrapType.RAT_TRAP.buildCost <= rc.getAllCheese()) {
                maybePlaceCount++;
                //System.out.println("Maybe");
                if (!rc.canPlaceRatTrap(loc)) {
                    canNotPlaceCount++;
                    //System.out.println("NOT??");
                } else {
                    if(canNotPlaceCount > 0) {
                        System.out.println("Enemy trap at " + loc);
                    }
                    // If there is a placeable trap then we know for sure the limit isn't reached
                    maybePlaceCount = 0;
                    canNotPlaceCount = 0;
                    break trapTestLoop;
                }
            }
        }
        
                
                loc = rc.getLocation().add(Direction.WEST);
                
        if (rc.canSenseLocation(loc)) {
            MapInfo mi = rc.senseMapInfo(loc);
            if(rc.isActionReady()
            && mi.isPassable() 
            && !mi.hasCheeseMine() 
            && mi.getTrap() == TrapType.NONE 
            && !rc.canSenseRobotAtLocation(loc)
            && TrapType.RAT_TRAP.buildCost <= rc.getAllCheese()) {
                maybePlaceCount++;
                //System.out.println("Maybe");
                if (!rc.canPlaceRatTrap(loc)) {
                    canNotPlaceCount++;
                    //System.out.println("NOT??");
                } else {
                    if(canNotPlaceCount > 0) {
                        System.out.println("Enemy trap at " + loc);
                    }
                    // If there is a placeable trap then we know for sure the limit isn't reached
                    maybePlaceCount = 0;
                    canNotPlaceCount = 0;
                    break trapTestLoop;
                }
            }
        }
        
                
                loc = rc.getLocation().add(Direction.NORTHWEST);
                
        if (rc.canSenseLocation(loc)) {
            MapInfo mi = rc.senseMapInfo(loc);
            if(rc.isActionReady()
            && mi.isPassable() 
            && !mi.hasCheeseMine() 
            && mi.getTrap() == TrapType.NONE 
            && !rc.canSenseRobotAtLocation(loc)
            && TrapType.RAT_TRAP.buildCost <= rc.getAllCheese()) {
                maybePlaceCount++;
                //System.out.println("Maybe");
                if (!rc.canPlaceRatTrap(loc)) {
                    canNotPlaceCount++;
                    //System.out.println("NOT??");
                } else {
                    if(canNotPlaceCount > 0) {
                        System.out.println("Enemy trap at " + loc);
                    }
                    // If there is a placeable trap then we know for sure the limit isn't reached
                    maybePlaceCount = 0;
                    canNotPlaceCount = 0;
                    break trapTestLoop;
                }
            }
        }
        
                
            }

        // There is still a chance this gives a false positive if there are enemy traps at those locs
        if (maybePlaceCount > 0 && canNotPlaceCount == maybePlaceCount) {
            ratTrapLimitReached = true;
            System.out.println("rat Trap limit reached!");
        } else {
            ratTrapLimitReached = false;
        }
    }
}