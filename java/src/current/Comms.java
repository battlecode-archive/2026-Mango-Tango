package current;
import battlecode.common.*;

public class Comms extends BaseRobot {
    private static int buf0;
    private static int dirty0;
    private static int buf1;
    private static int dirty1;
    private static int buf2;
    private static int dirty2;
    private static int buf3;
    private static int dirty3;
    private static int buf4;
    private static int dirty4;
    private static int buf5;
    private static int dirty5;
    private static int buf6;
    private static int dirty6;
    private static int buf7;
    private static int dirty7;
    private static int buf8;
    private static int dirty8;
    private static int buf9;
    private static int dirty9;
    private static int buf10;
    private static int dirty10;
    private static int buf11;
    private static int dirty11;
    private static int buf12;
    private static int dirty12;
    private static int buf13;
    private static int dirty13;
    private static int buf14;
    private static int dirty14;
    private static int buf15;
    private static int dirty15;
    private static int buf16;
    private static int dirty16;
    private static int buf17;
    private static int dirty17;
    private static int buf18;
    private static int dirty18;
    private static int buf19;
    private static int dirty19;
    

    public static Message[] squeaks0;
    public static Message[] squeaks1;

    public static void pull() throws GameActionException {
        buf0 = rc.readSharedArray(0);
        buf1 = rc.readSharedArray(1);
        buf2 = rc.readSharedArray(2);
        buf3 = rc.readSharedArray(3);
        buf4 = rc.readSharedArray(4);
        buf5 = rc.readSharedArray(5);
        buf6 = rc.readSharedArray(6);
        buf7 = rc.readSharedArray(7);
        buf8 = rc.readSharedArray(8);
        buf9 = rc.readSharedArray(9);
        buf10 = rc.readSharedArray(10);
        buf11 = rc.readSharedArray(11);
        buf12 = rc.readSharedArray(12);
        buf13 = rc.readSharedArray(13);
        buf14 = rc.readSharedArray(14);
        buf15 = rc.readSharedArray(15);
        buf16 = rc.readSharedArray(16);
        buf17 = rc.readSharedArray(17);
        buf18 = rc.readSharedArray(18);
        buf19 = rc.readSharedArray(19);
        
    }

    public static void push() throws GameActionException {
        switch(dirty0) { case 1: rc.writeSharedArray(0, buf0); dirty0 = 0;}
        switch(dirty1) { case 1: rc.writeSharedArray(1, buf1); dirty1 = 0;}
        switch(dirty2) { case 1: rc.writeSharedArray(2, buf2); dirty2 = 0;}
        switch(dirty3) { case 1: rc.writeSharedArray(3, buf3); dirty3 = 0;}
        switch(dirty4) { case 1: rc.writeSharedArray(4, buf4); dirty4 = 0;}
        switch(dirty5) { case 1: rc.writeSharedArray(5, buf5); dirty5 = 0;}
        switch(dirty6) { case 1: rc.writeSharedArray(6, buf6); dirty6 = 0;}
        switch(dirty7) { case 1: rc.writeSharedArray(7, buf7); dirty7 = 0;}
        switch(dirty8) { case 1: rc.writeSharedArray(8, buf8); dirty8 = 0;}
        switch(dirty9) { case 1: rc.writeSharedArray(9, buf9); dirty9 = 0;}
        switch(dirty10) { case 1: rc.writeSharedArray(10, buf10); dirty10 = 0;}
        switch(dirty11) { case 1: rc.writeSharedArray(11, buf11); dirty11 = 0;}
        switch(dirty12) { case 1: rc.writeSharedArray(12, buf12); dirty12 = 0;}
        switch(dirty13) { case 1: rc.writeSharedArray(13, buf13); dirty13 = 0;}
        switch(dirty14) { case 1: rc.writeSharedArray(14, buf14); dirty14 = 0;}
        switch(dirty15) { case 1: rc.writeSharedArray(15, buf15); dirty15 = 0;}
        switch(dirty16) { case 1: rc.writeSharedArray(16, buf16); dirty16 = 0;}
        switch(dirty17) { case 1: rc.writeSharedArray(17, buf17); dirty17 = 0;}
        switch(dirty18) { case 1: rc.writeSharedArray(18, buf18); dirty18 = 0;}
        switch(dirty19) { case 1: rc.writeSharedArray(19, buf19); dirty19 = 0;}
        
    }

    
        
    public static int readRatkingLoc(int idx) throws GameActionException {
        switch (idx) {
        case 0: return ((buf0 >>> 0)) | ((buf1 & 3) << 10);
        case 1: return ((buf2 >>> 7)) | ((buf3 & 511) << 3);
        case 2: return ((buf5 >>> 4)) | ((buf6 & 63) << 6);
        case 3: return ((buf8 >>> 1)) | ((buf9 & 7) << 9);
        case 4: return ((buf10 >>> 8)) | ((buf11 & 1023) << 2);
        
            default: Debug.fail("Invalid idx in ratking.loc"); return -1;
        }
    }
    
        
    public static void writeRatkingLoc(int idx, int value) throws GameActionException {
        Debug.assertThat((0<= value) && (value <= 4095), "Writing more than allowed on ratking.loc");
        
        switch (idx) {
        case 0:
             buf0 = (buf0 & 0) | ((value << 0) & 1023);buf1 = (buf1 & 1020) | ((value >> 10) & 1023);dirty0 = 1;dirty1 = 1;
             break;
        case 1:
             buf2 = (buf2 & 127) | ((value << 7) & 1023);buf3 = (buf3 & 512) | ((value >> 3) & 1023);dirty2 = 1;dirty3 = 1;
             break;
        case 2:
             buf5 = (buf5 & 15) | ((value << 4) & 1023);buf6 = (buf6 & 960) | ((value >> 6) & 1023);dirty5 = 1;dirty6 = 1;
             break;
        case 3:
             buf8 = (buf8 & 1) | ((value << 1) & 1023);buf9 = (buf9 & 1016) | ((value >> 9) & 1023);dirty8 = 1;dirty9 = 1;
             break;
        case 4:
             buf10 = (buf10 & 255) | ((value << 8) & 1023);buf11 = (buf11 & 0) | ((value >> 2) & 1023);dirty10 = 1;dirty11 = 1;
             break;
        
            default: Debug.fail("Comms: invalid idx in ratking.loc");
        }
    }
    
    
    
        
    public static int readRatkingHeartbeat(int idx) throws GameActionException {
        switch (idx) {
        case 0: return (buf1 >>> 2) & 3;
        case 1: return ((buf3 >>> 9)) | ((buf4 & 1) << 1);
        case 2: return (buf6 >>> 6) & 3;
        case 3: return (buf9 >>> 3) & 3;
        case 4: return (buf12 & 3);
        
            default: Debug.fail("Invalid idx in ratking.heartbeat"); return -1;
        }
    }
    
        
    public static void writeRatkingHeartbeat(int idx, int value) throws GameActionException {
        Debug.assertThat((0<= value) && (value <= 3), "Writing more than allowed on ratking.heartbeat");
        
        switch (idx) {
        case 0:
             buf1 = (buf1 & 1011) | (value << 2);dirty1 = 1;
             break;
        case 1:
             buf3 = (buf3 & 511) | ((value << 9) & 1023);buf4 = (buf4 & 1022) | ((value >> 1) & 1023);dirty3 = 1;dirty4 = 1;
             break;
        case 2:
             buf6 = (buf6 & 831) | (value << 6);dirty6 = 1;
             break;
        case 3:
             buf9 = (buf9 & 999) | (value << 3);dirty9 = 1;
             break;
        case 4:
             buf12 = (buf12 & 1020) | value;dirty12 = 1;
             break;
        
            default: Debug.fail("Comms: invalid idx in ratking.heartbeat");
        }
    }
    
    
    
        
    public static int readRatkingRush(int idx) throws GameActionException {
        switch (idx) {
        case 0: return ((buf1 >>> 4)) | ((buf2 & 63) << 6);
        case 1: return ((buf4 >>> 1)) | ((buf5 & 7) << 9);
        case 2: return ((buf6 >>> 8)) | ((buf7 & 1023) << 2);
        case 3: return ((buf9 >>> 5)) | ((buf10 & 127) << 5);
        case 4: return ((buf12 >>> 2)) | ((buf13 & 15) << 8);
        
            default: Debug.fail("Invalid idx in ratking.rush"); return -1;
        }
    }
    
        
    public static void writeRatkingRush(int idx, int value) throws GameActionException {
        Debug.assertThat((0<= value) && (value <= 4095), "Writing more than allowed on ratking.rush");
        
        switch (idx) {
        case 0:
             buf1 = (buf1 & 15) | ((value << 4) & 1023);buf2 = (buf2 & 960) | ((value >> 6) & 1023);dirty1 = 1;dirty2 = 1;
             break;
        case 1:
             buf4 = (buf4 & 1) | ((value << 1) & 1023);buf5 = (buf5 & 1016) | ((value >> 9) & 1023);dirty4 = 1;dirty5 = 1;
             break;
        case 2:
             buf6 = (buf6 & 255) | ((value << 8) & 1023);buf7 = (buf7 & 0) | ((value >> 2) & 1023);dirty6 = 1;dirty7 = 1;
             break;
        case 3:
             buf9 = (buf9 & 31) | ((value << 5) & 1023);buf10 = (buf10 & 896) | ((value >> 5) & 1023);dirty9 = 1;dirty10 = 1;
             break;
        case 4:
             buf12 = (buf12 & 3) | ((value << 2) & 1023);buf13 = (buf13 & 1008) | ((value >> 8) & 1023);dirty12 = 1;dirty13 = 1;
             break;
        
            default: Debug.fail("Comms: invalid idx in ratking.rush");
        }
    }
    
    
    
        
    public static int readRatkingLowhp(int idx) throws GameActionException {
        switch (idx) {
        case 0: return (buf2 >>> 6) & 1;
        case 1: return (buf5 >>> 3) & 1;
        case 2: return (buf8 & 1);
        case 3: return (buf10 >>> 7) & 1;
        case 4: return (buf13 >>> 4) & 1;
        
            default: Debug.fail("Invalid idx in ratking.lowhp"); return -1;
        }
    }
    
        
    public static void writeRatkingLowhp(int idx, int value) throws GameActionException {
        Debug.assertThat((0<= value) && (value <= 1), "Writing more than allowed on ratking.lowhp");
        
        switch (idx) {
        case 0:
             buf2 = (buf2 & 959) | (value << 6);dirty2 = 1;
             break;
        case 1:
             buf5 = (buf5 & 1015) | (value << 3);dirty5 = 1;
             break;
        case 2:
             buf8 = (buf8 & 1022) | value;dirty8 = 1;
             break;
        case 3:
             buf10 = (buf10 & 895) | (value << 7);dirty10 = 1;
             break;
        case 4:
             buf13 = (buf13 & 1007) | (value << 4);dirty13 = 1;
             break;
        
            default: Debug.fail("Comms: invalid idx in ratking.lowhp");
        }
    }
    
    
    
        
    public static int readUpgradeLoc() throws GameActionException {
        return ((buf13 >>> 5)) | ((buf14 & 127) << 5);
    }
        
    public static void writeUpgradeLoc(int value) throws GameActionException {
        
        Debug.assertThat((0<= value) && (value <= 4095), "Writing more than allowed on upgrade.loc");
        
        buf13 = (buf13 & 31) | ((value << 5) & 1023);buf14 = (buf14 & 896) | ((value >> 5) & 1023);dirty13 = 1;dirty14 = 1;
    }
    
    
    
        
    public static int readEnemykingLoc(int idx) throws GameActionException {
        switch (idx) {
        case 0: return ((buf14 >>> 7)) | ((buf15 & 511) << 3);
        case 1: return ((buf17 >>> 0)) | ((buf18 & 3) << 10);
        
            default: Debug.fail("Invalid idx in enemyking.loc"); return -1;
        }
    }
    
        
    public static void writeEnemykingLoc(int idx, int value) throws GameActionException {
        Debug.assertThat((0<= value) && (value <= 4095), "Writing more than allowed on enemyking.loc");
        
        switch (idx) {
        case 0:
             buf14 = (buf14 & 127) | ((value << 7) & 1023);buf15 = (buf15 & 512) | ((value >> 3) & 1023);dirty14 = 1;dirty15 = 1;
             break;
        case 1:
             buf17 = (buf17 & 0) | ((value << 0) & 1023);buf18 = (buf18 & 1020) | ((value >> 10) & 1023);dirty17 = 1;dirty18 = 1;
             break;
        
            default: Debug.fail("Comms: invalid idx in enemyking.loc");
        }
    }
    
    
    
        
    public static int readEnemykingRound(int idx) throws GameActionException {
        switch (idx) {
        case 0: return ((buf15 >>> 9)) | ((buf16 & 1023) << 1);
        case 1: return ((buf18 >>> 2)) | ((buf19 & 7) << 8);
        
            default: Debug.fail("Invalid idx in enemyking.round"); return -1;
        }
    }
    
        
    public static void writeEnemykingRound(int idx, int value) throws GameActionException {
        Debug.assertThat((0<= value) && (value <= 2047), "Writing more than allowed on enemyking.round");
        
        switch (idx) {
        case 0:
             buf15 = (buf15 & 511) | ((value << 9) & 1023);buf16 = (buf16 & 0) | ((value >> 1) & 1023);dirty15 = 1;dirty16 = 1;
             break;
        case 1:
             buf18 = (buf18 & 3) | ((value << 2) & 1023);buf19 = (buf19 & 1016) | ((value >> 8) & 1023);dirty18 = 1;dirty19 = 1;
             break;
        
            default: Debug.fail("Comms: invalid idx in enemyking.round");
        }
    }
    
    
    

    
    
    public static void squeakBaitcat() throws GameActionException {
        rc.squeak(0);
    }
    
    
    
    public static void squeakEnemyking(int val) throws GameActionException {
        rc.squeak(1 | (val << 3));
    }
    
    
    
    public static void squeakBuildking() throws GameActionException {
        rc.squeak(2);
    }
    
    
    
    public static void squeakCheesemine(int val) throws GameActionException {
        rc.squeak(3 | (val << 3));
    }
    
    
    
    public static void squeakNearenemy(int val) throws GameActionException {
        rc.squeak(4 | (val << 3));
    }
    
    

    // This is a lower bound on the number of allies
    public static int numSqueakers = 0;
    public static int numGhosts = 0;
    public static void readSqueaks() throws GameActionException {
        numSqueakers = 0;
        numGhosts = 0;
        

        squeaks1 = rc.readSqueaks(roundNum-1);
        squeaks0 = rc.readSqueaks(roundNum);
        
        for(Message msg : squeaks1) {
            
            int message = msg.getBytes();
            switch(message & 7) {
                
                case 0: // Baitcat
                    
                    
                    break;
                
                case 1: // Enemyking
                    
                    MapLocation enemyKingLoc = Utils.intToLoc(message >>> 3);
                    if(EnemyTracker.nearestEnemyKing == null 
                        || rc.getLocation().isWithinDistanceSquared(enemyKingLoc, rc.getLocation().distanceSquaredTo(EnemyTracker.nearestEnemyKing))) EnemyTracker.nearestEnemyKing = enemyKingLoc;
                    
                    break;
                
                case 2: // Buildking
                    
                    upgradeLoc = msg.getSource();
                    upgradeLocExpiration = roundNum-1;
                    
                    break;
                
                case 3: // Cheesemine
                    
                    MapLocation cheeseMineLoc = Utils.intToLoc((message >>> 3) & 4095);
                    if(CheeseMineTracker.cheeseMines.add(cheeseMineLoc)) {
                        CheeseMineTracker.bestFacilityScore = 99999.0;
                    }
                    if ((message >>> 15) > 0) {
                        CheeseMineTracker.bigCheeseMine = cheeseMineLoc;
                        System.out.println("GOOD MINE!!!!!!!!!!");
                    }
                    
                    break;
                
                case 4: // Nearenemy
                    
                    MapLocation enemyLoc = Utils.intToLoc((message >>> 3) & 4095);
                    if (!rc.canSenseLocation(enemyLoc) && rc.getLocation().isWithinDistanceSquared(enemyLoc, 18) && BabyVision.getBFSValue(enemyLoc) < 1000000) numGhosts++;
                    
                    break;
                
            }
        }
        
        
        for(Message msg : squeaks0) {
            
            numSqueakers++;
            
            int message = msg.getBytes();
            switch(message & 7) {
                
                case 0: // Baitcat
                    
                    
                    break;
                
                case 1: // Enemyking
                    
                    MapLocation enemyKingLoc = Utils.intToLoc(message >>> 3);
                    if(EnemyTracker.nearestEnemyKing == null 
                        || rc.getLocation().isWithinDistanceSquared(enemyKingLoc, rc.getLocation().distanceSquaredTo(EnemyTracker.nearestEnemyKing))) EnemyTracker.nearestEnemyKing = enemyKingLoc;
                    
                    break;
                
                case 2: // Buildking
                    
                    upgradeLoc = msg.getSource();
                    upgradeLocExpiration = roundNum;
                    
                    break;
                
                case 3: // Cheesemine
                    
                    MapLocation cheeseMineLoc = Utils.intToLoc((message >>> 3) & 4095);
                    if(CheeseMineTracker.cheeseMines.add(cheeseMineLoc)) {
                        CheeseMineTracker.bestFacilityScore = 99999.0;
                    }
                    if ((message >>> 15) > 0) {
                        CheeseMineTracker.bigCheeseMine = cheeseMineLoc;
                        System.out.println("GOOD MINE!!!!!!!!!!");
                    }
                    
                    break;
                
                case 4: // Nearenemy
                    
                    MapLocation enemyLoc = Utils.intToLoc((message >>> 3) & 4095);
                    if (!rc.canSenseLocation(enemyLoc) && rc.getLocation().isWithinDistanceSquared(enemyLoc, 18) && BabyVision.getBFSValue(enemyLoc) < 1000000) numGhosts++;
                    
                    break;
                
            }
        }
        
    }
}