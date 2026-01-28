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
    private static int buf20;
    private static int dirty20;
    private static int buf21;
    private static int dirty21;
    private static int buf22;
    private static int dirty22;
    private static int buf23;
    private static int dirty23;
    private static int buf24;
    private static int dirty24;
    private static int buf25;
    private static int dirty25;
    private static int buf26;
    private static int dirty26;
    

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
        buf20 = rc.readSharedArray(20);
        buf21 = rc.readSharedArray(21);
        buf22 = rc.readSharedArray(22);
        buf23 = rc.readSharedArray(23);
        buf24 = rc.readSharedArray(24);
        buf25 = rc.readSharedArray(25);
        buf26 = rc.readSharedArray(26);
        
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
        switch(dirty20) { case 1: rc.writeSharedArray(20, buf20); dirty20 = 0;}
        switch(dirty21) { case 1: rc.writeSharedArray(21, buf21); dirty21 = 0;}
        switch(dirty22) { case 1: rc.writeSharedArray(22, buf22); dirty22 = 0;}
        switch(dirty23) { case 1: rc.writeSharedArray(23, buf23); dirty23 = 0;}
        switch(dirty24) { case 1: rc.writeSharedArray(24, buf24); dirty24 = 0;}
        switch(dirty25) { case 1: rc.writeSharedArray(25, buf25); dirty25 = 0;}
        switch(dirty26) { case 1: rc.writeSharedArray(26, buf26); dirty26 = 0;}
        
    }

    
        
    public static int readWallLoc(int idx) throws GameActionException {
        switch (idx) {
        case 0: return ((buf0 >>> 0)) | ((buf1 & 3) << 10);
        case 1: return ((buf1 >>> 2)) | ((buf2 & 15) << 8);
        case 2: return ((buf2 >>> 4)) | ((buf3 & 63) << 6);
        case 3: return ((buf3 >>> 6)) | ((buf4 & 255) << 4);
        case 4: return ((buf4 >>> 8)) | ((buf5 & 1023) << 2);
        case 5: return ((buf6 >>> 0)) | ((buf7 & 3) << 10);
        case 6: return ((buf7 >>> 2)) | ((buf8 & 15) << 8);
        case 7: return ((buf8 >>> 4)) | ((buf9 & 63) << 6);
        
            default: Debug.fail("Invalid idx in wall.loc"); return -1;
        }
    }
    
        
    public static void writeWallLoc(int idx, int value) throws GameActionException {
        Debug.assertThat((0<= value) && (value <= 4095), "Writing more than allowed on wall.loc");
        
        switch (idx) {
        case 0:
             buf0 = (buf0 & 0) | ((value << 0) & 1023);buf1 = (buf1 & 1020) | ((value >> 10) & 1023);dirty0 = 1;dirty1 = 1;
             break;
        case 1:
             buf1 = (buf1 & 3) | ((value << 2) & 1023);buf2 = (buf2 & 1008) | ((value >> 8) & 1023);dirty1 = 1;dirty2 = 1;
             break;
        case 2:
             buf2 = (buf2 & 15) | ((value << 4) & 1023);buf3 = (buf3 & 960) | ((value >> 6) & 1023);dirty2 = 1;dirty3 = 1;
             break;
        case 3:
             buf3 = (buf3 & 63) | ((value << 6) & 1023);buf4 = (buf4 & 768) | ((value >> 4) & 1023);dirty3 = 1;dirty4 = 1;
             break;
        case 4:
             buf4 = (buf4 & 255) | ((value << 8) & 1023);buf5 = (buf5 & 0) | ((value >> 2) & 1023);dirty4 = 1;dirty5 = 1;
             break;
        case 5:
             buf6 = (buf6 & 0) | ((value << 0) & 1023);buf7 = (buf7 & 1020) | ((value >> 10) & 1023);dirty6 = 1;dirty7 = 1;
             break;
        case 6:
             buf7 = (buf7 & 3) | ((value << 2) & 1023);buf8 = (buf8 & 1008) | ((value >> 8) & 1023);dirty7 = 1;dirty8 = 1;
             break;
        case 7:
             buf8 = (buf8 & 15) | ((value << 4) & 1023);buf9 = (buf9 & 960) | ((value >> 6) & 1023);dirty8 = 1;dirty9 = 1;
             break;
        
            default: Debug.fail("Comms: invalid idx in wall.loc");
        }
    }
    
    
    
        
    public static int readRatkingLoc(int idx) throws GameActionException {
        switch (idx) {
        case 0: return ((buf9 >>> 6)) | ((buf10 & 255) << 4);
        case 1: return ((buf12 >>> 3)) | ((buf13 & 31) << 7);
        case 2: return ((buf15 >>> 0)) | ((buf16 & 3) << 10);
        case 3: return ((buf17 >>> 7)) | ((buf18 & 511) << 3);
        case 4: return ((buf20 >>> 4)) | ((buf21 & 63) << 6);
        
            default: Debug.fail("Invalid idx in ratking.loc"); return -1;
        }
    }
    
        
    public static void writeRatkingLoc(int idx, int value) throws GameActionException {
        Debug.assertThat((0<= value) && (value <= 4095), "Writing more than allowed on ratking.loc");
        
        switch (idx) {
        case 0:
             buf9 = (buf9 & 63) | ((value << 6) & 1023);buf10 = (buf10 & 768) | ((value >> 4) & 1023);dirty9 = 1;dirty10 = 1;
             break;
        case 1:
             buf12 = (buf12 & 7) | ((value << 3) & 1023);buf13 = (buf13 & 992) | ((value >> 7) & 1023);dirty12 = 1;dirty13 = 1;
             break;
        case 2:
             buf15 = (buf15 & 0) | ((value << 0) & 1023);buf16 = (buf16 & 1020) | ((value >> 10) & 1023);dirty15 = 1;dirty16 = 1;
             break;
        case 3:
             buf17 = (buf17 & 127) | ((value << 7) & 1023);buf18 = (buf18 & 512) | ((value >> 3) & 1023);dirty17 = 1;dirty18 = 1;
             break;
        case 4:
             buf20 = (buf20 & 15) | ((value << 4) & 1023);buf21 = (buf21 & 960) | ((value >> 6) & 1023);dirty20 = 1;dirty21 = 1;
             break;
        
            default: Debug.fail("Comms: invalid idx in ratking.loc");
        }
    }
    
    
    
        
    public static int readRatkingHeartbeat(int idx) throws GameActionException {
        switch (idx) {
        case 0: return (buf10 >>> 8) & 3;
        case 1: return (buf13 >>> 5) & 3;
        case 2: return (buf16 >>> 2) & 3;
        case 3: return ((buf18 >>> 9)) | ((buf19 & 1) << 1);
        case 4: return (buf21 >>> 6) & 3;
        
            default: Debug.fail("Invalid idx in ratking.heartbeat"); return -1;
        }
    }
    
        
    public static void writeRatkingHeartbeat(int idx, int value) throws GameActionException {
        Debug.assertThat((0<= value) && (value <= 3), "Writing more than allowed on ratking.heartbeat");
        
        switch (idx) {
        case 0:
             buf10 = (buf10 & 255) | (value << 8);dirty10 = 1;
             break;
        case 1:
             buf13 = (buf13 & 927) | (value << 5);dirty13 = 1;
             break;
        case 2:
             buf16 = (buf16 & 1011) | (value << 2);dirty16 = 1;
             break;
        case 3:
             buf18 = (buf18 & 511) | ((value << 9) & 1023);buf19 = (buf19 & 1022) | ((value >> 1) & 1023);dirty18 = 1;dirty19 = 1;
             break;
        case 4:
             buf21 = (buf21 & 831) | (value << 6);dirty21 = 1;
             break;
        
            default: Debug.fail("Comms: invalid idx in ratking.heartbeat");
        }
    }
    
    
    
        
    public static int readRatkingRush(int idx) throws GameActionException {
        switch (idx) {
        case 0: return ((buf11 >>> 0)) | ((buf12 & 3) << 10);
        case 1: return ((buf13 >>> 7)) | ((buf14 & 511) << 3);
        case 2: return ((buf16 >>> 4)) | ((buf17 & 63) << 6);
        case 3: return ((buf19 >>> 1)) | ((buf20 & 7) << 9);
        case 4: return ((buf21 >>> 8)) | ((buf22 & 1023) << 2);
        
            default: Debug.fail("Invalid idx in ratking.rush"); return -1;
        }
    }
    
        
    public static void writeRatkingRush(int idx, int value) throws GameActionException {
        Debug.assertThat((0<= value) && (value <= 4095), "Writing more than allowed on ratking.rush");
        
        switch (idx) {
        case 0:
             buf11 = (buf11 & 0) | ((value << 0) & 1023);buf12 = (buf12 & 1020) | ((value >> 10) & 1023);dirty11 = 1;dirty12 = 1;
             break;
        case 1:
             buf13 = (buf13 & 127) | ((value << 7) & 1023);buf14 = (buf14 & 512) | ((value >> 3) & 1023);dirty13 = 1;dirty14 = 1;
             break;
        case 2:
             buf16 = (buf16 & 15) | ((value << 4) & 1023);buf17 = (buf17 & 960) | ((value >> 6) & 1023);dirty16 = 1;dirty17 = 1;
             break;
        case 3:
             buf19 = (buf19 & 1) | ((value << 1) & 1023);buf20 = (buf20 & 1016) | ((value >> 9) & 1023);dirty19 = 1;dirty20 = 1;
             break;
        case 4:
             buf21 = (buf21 & 255) | ((value << 8) & 1023);buf22 = (buf22 & 0) | ((value >> 2) & 1023);dirty21 = 1;dirty22 = 1;
             break;
        
            default: Debug.fail("Comms: invalid idx in ratking.rush");
        }
    }
    
    
    
        
    public static int readRatkingLowhp(int idx) throws GameActionException {
        switch (idx) {
        case 0: return (buf12 >>> 2) & 1;
        case 1: return (buf14 >>> 9) & 1;
        case 2: return (buf17 >>> 6) & 1;
        case 3: return (buf20 >>> 3) & 1;
        case 4: return (buf23 & 1);
        
            default: Debug.fail("Invalid idx in ratking.lowhp"); return -1;
        }
    }
    
        
    public static void writeRatkingLowhp(int idx, int value) throws GameActionException {
        Debug.assertThat((0<= value) && (value <= 1), "Writing more than allowed on ratking.lowhp");
        
        switch (idx) {
        case 0:
             buf12 = (buf12 & 1019) | (value << 2);dirty12 = 1;
             break;
        case 1:
             buf14 = (buf14 & 511) | (value << 9);dirty14 = 1;
             break;
        case 2:
             buf17 = (buf17 & 959) | (value << 6);dirty17 = 1;
             break;
        case 3:
             buf20 = (buf20 & 1015) | (value << 3);dirty20 = 1;
             break;
        case 4:
             buf23 = (buf23 & 1022) | value;dirty23 = 1;
             break;
        
            default: Debug.fail("Comms: invalid idx in ratking.lowhp");
        }
    }
    
    
    
        
    public static int readUpgradeLoc() throws GameActionException {
        return ((buf23 >>> 1)) | ((buf24 & 7) << 9);
    }
        
    public static void writeUpgradeLoc(int value) throws GameActionException {
        
        Debug.assertThat((0<= value) && (value <= 4095), "Writing more than allowed on upgrade.loc");
        
        buf23 = (buf23 & 1) | ((value << 1) & 1023);buf24 = (buf24 & 1016) | ((value >> 9) & 1023);dirty23 = 1;dirty24 = 1;
    }
    
    
    
        
    public static int readEnemykingLoc(int idx) throws GameActionException {
        switch (idx) {
        case 0: return ((buf24 >>> 3)) | ((buf25 & 31) << 7);
        case 1: return ((buf25 >>> 5)) | ((buf26 & 127) << 5);
        
            default: Debug.fail("Invalid idx in enemyking.loc"); return -1;
        }
    }
    
        
    public static void writeEnemykingLoc(int idx, int value) throws GameActionException {
        Debug.assertThat((0<= value) && (value <= 4095), "Writing more than allowed on enemyking.loc");
        
        switch (idx) {
        case 0:
             buf24 = (buf24 & 7) | ((value << 3) & 1023);buf25 = (buf25 & 992) | ((value >> 7) & 1023);dirty24 = 1;dirty25 = 1;
             break;
        case 1:
             buf25 = (buf25 & 31) | ((value << 5) & 1023);buf26 = (buf26 & 896) | ((value >> 5) & 1023);dirty25 = 1;dirty26 = 1;
             break;
        
            default: Debug.fail("Comms: invalid idx in enemyking.loc");
        }
    }
    
    
    
        
    public static int readSymmetrySym() throws GameActionException {
        return (buf26 >>> 7) & 7;
    }
        
    public static void writeSymmetrySym(int value) throws GameActionException {
        
        Debug.assertThat((0<= value) && (value <= 7), "Writing more than allowed on symmetry.sym");
        
        buf26 = (buf26 & 127) | (value << 7);dirty26 = 1;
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
            //rc.setIndicatorLine(rc.getLocation(), msg.getSource(), 0, 150, 200);
            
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