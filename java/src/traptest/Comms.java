package traptest;
import battlecode.common.*;

public class Comms extends BaseRobot {
    private static int buf0;
    private static boolean dirty0;
    private static int buf1;
    private static boolean dirty1;
    private static int buf2;
    private static boolean dirty2;
    private static int buf3;
    private static boolean dirty3;
    private static int buf4;
    private static boolean dirty4;
    private static int buf5;
    private static boolean dirty5;
    private static int buf6;
    private static boolean dirty6;
    private static int buf7;
    private static boolean dirty7;
    private static int buf8;
    private static boolean dirty8;
    private static int buf9;
    private static boolean dirty9;
    private static int buf10;
    private static boolean dirty10;
    private static int buf11;
    private static boolean dirty11;
    private static int buf12;
    private static boolean dirty12;
    private static int buf13;
    private static boolean dirty13;
    private static int buf14;
    private static boolean dirty14;
    private static int buf15;
    private static boolean dirty15;
    private static int buf16;
    private static boolean dirty16;
    private static int buf17;
    private static boolean dirty17;
    private static int buf18;
    private static boolean dirty18;
    private static int buf19;
    private static boolean dirty19;
    private static int buf20;
    private static boolean dirty20;
    private static int buf21;
    private static boolean dirty21;
    private static int buf22;
    private static boolean dirty22;
    private static int buf23;
    private static boolean dirty23;
    private static int buf24;
    private static boolean dirty24;
    private static int buf25;
    private static boolean dirty25;
    private static int buf26;
    private static boolean dirty26;
    private static int buf27;
    private static boolean dirty27;
    private static int buf28;
    private static boolean dirty28;
    private static int buf29;
    private static boolean dirty29;
    private static int buf30;
    private static boolean dirty30;
    private static int buf31;
    private static boolean dirty31;
    private static int buf32;
    private static boolean dirty32;
    private static int buf33;
    private static boolean dirty33;
    private static int buf34;
    private static boolean dirty34;
    private static int buf35;
    private static boolean dirty35;
    private static int buf36;
    private static boolean dirty36;
    private static int buf37;
    private static boolean dirty37;
    private static int buf38;
    private static boolean dirty38;
    private static int buf39;
    private static boolean dirty39;
    private static int buf40;
    private static boolean dirty40;
    private static int buf41;
    private static boolean dirty41;
    private static int buf42;
    private static boolean dirty42;
    private static int buf43;
    private static boolean dirty43;
    private static int buf44;
    private static boolean dirty44;
    private static int buf45;
    private static boolean dirty45;
    private static int buf46;
    private static boolean dirty46;
    private static int buf47;
    private static boolean dirty47;
    private static int buf48;
    private static boolean dirty48;
    private static int buf49;
    private static boolean dirty49;
    private static int buf50;
    private static boolean dirty50;
    private static int buf51;
    private static boolean dirty51;
    private static int buf52;
    private static boolean dirty52;
    private static int buf53;
    private static boolean dirty53;
    private static int buf54;
    private static boolean dirty54;
    private static int buf55;
    private static boolean dirty55;
    private static int buf56;
    private static boolean dirty56;
    private static int buf57;
    private static boolean dirty57;
    private static int buf58;
    private static boolean dirty58;
    private static int buf59;
    private static boolean dirty59;
    private static int buf60;
    private static boolean dirty60;
    private static int buf61;
    private static boolean dirty61;
    private static int buf62;
    private static boolean dirty62;
    private static int buf63;
    private static boolean dirty63;
    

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
        buf27 = rc.readSharedArray(27);
        buf28 = rc.readSharedArray(28);
        buf29 = rc.readSharedArray(29);
        buf30 = rc.readSharedArray(30);
        buf31 = rc.readSharedArray(31);
        buf32 = rc.readSharedArray(32);
        buf33 = rc.readSharedArray(33);
        buf34 = rc.readSharedArray(34);
        buf35 = rc.readSharedArray(35);
        buf36 = rc.readSharedArray(36);
        buf37 = rc.readSharedArray(37);
        buf38 = rc.readSharedArray(38);
        buf39 = rc.readSharedArray(39);
        buf40 = rc.readSharedArray(40);
        buf41 = rc.readSharedArray(41);
        buf42 = rc.readSharedArray(42);
        buf43 = rc.readSharedArray(43);
        buf44 = rc.readSharedArray(44);
        buf45 = rc.readSharedArray(45);
        buf46 = rc.readSharedArray(46);
        buf47 = rc.readSharedArray(47);
        buf48 = rc.readSharedArray(48);
        buf49 = rc.readSharedArray(49);
        buf50 = rc.readSharedArray(50);
        buf51 = rc.readSharedArray(51);
        buf52 = rc.readSharedArray(52);
        buf53 = rc.readSharedArray(53);
        buf54 = rc.readSharedArray(54);
        buf55 = rc.readSharedArray(55);
        buf56 = rc.readSharedArray(56);
        buf57 = rc.readSharedArray(57);
        buf58 = rc.readSharedArray(58);
        buf59 = rc.readSharedArray(59);
        buf60 = rc.readSharedArray(60);
        buf61 = rc.readSharedArray(61);
        buf62 = rc.readSharedArray(62);
        buf63 = rc.readSharedArray(63);
        
    }

    public static void push() throws GameActionException {
        if(dirty0) { rc.writeSharedArray(0, buf0); dirty0 = false;}
        if(dirty1) { rc.writeSharedArray(1, buf1); dirty1 = false;}
        if(dirty2) { rc.writeSharedArray(2, buf2); dirty2 = false;}
        if(dirty3) { rc.writeSharedArray(3, buf3); dirty3 = false;}
        if(dirty4) { rc.writeSharedArray(4, buf4); dirty4 = false;}
        if(dirty5) { rc.writeSharedArray(5, buf5); dirty5 = false;}
        if(dirty6) { rc.writeSharedArray(6, buf6); dirty6 = false;}
        if(dirty7) { rc.writeSharedArray(7, buf7); dirty7 = false;}
        if(dirty8) { rc.writeSharedArray(8, buf8); dirty8 = false;}
        if(dirty9) { rc.writeSharedArray(9, buf9); dirty9 = false;}
        if(dirty10) { rc.writeSharedArray(10, buf10); dirty10 = false;}
        if(dirty11) { rc.writeSharedArray(11, buf11); dirty11 = false;}
        if(dirty12) { rc.writeSharedArray(12, buf12); dirty12 = false;}
        if(dirty13) { rc.writeSharedArray(13, buf13); dirty13 = false;}
        if(dirty14) { rc.writeSharedArray(14, buf14); dirty14 = false;}
        if(dirty15) { rc.writeSharedArray(15, buf15); dirty15 = false;}
        if(dirty16) { rc.writeSharedArray(16, buf16); dirty16 = false;}
        if(dirty17) { rc.writeSharedArray(17, buf17); dirty17 = false;}
        if(dirty18) { rc.writeSharedArray(18, buf18); dirty18 = false;}
        if(dirty19) { rc.writeSharedArray(19, buf19); dirty19 = false;}
        if(dirty20) { rc.writeSharedArray(20, buf20); dirty20 = false;}
        if(dirty21) { rc.writeSharedArray(21, buf21); dirty21 = false;}
        if(dirty22) { rc.writeSharedArray(22, buf22); dirty22 = false;}
        if(dirty23) { rc.writeSharedArray(23, buf23); dirty23 = false;}
        if(dirty24) { rc.writeSharedArray(24, buf24); dirty24 = false;}
        if(dirty25) { rc.writeSharedArray(25, buf25); dirty25 = false;}
        if(dirty26) { rc.writeSharedArray(26, buf26); dirty26 = false;}
        if(dirty27) { rc.writeSharedArray(27, buf27); dirty27 = false;}
        if(dirty28) { rc.writeSharedArray(28, buf28); dirty28 = false;}
        if(dirty29) { rc.writeSharedArray(29, buf29); dirty29 = false;}
        if(dirty30) { rc.writeSharedArray(30, buf30); dirty30 = false;}
        if(dirty31) { rc.writeSharedArray(31, buf31); dirty31 = false;}
        if(dirty32) { rc.writeSharedArray(32, buf32); dirty32 = false;}
        if(dirty33) { rc.writeSharedArray(33, buf33); dirty33 = false;}
        if(dirty34) { rc.writeSharedArray(34, buf34); dirty34 = false;}
        if(dirty35) { rc.writeSharedArray(35, buf35); dirty35 = false;}
        if(dirty36) { rc.writeSharedArray(36, buf36); dirty36 = false;}
        if(dirty37) { rc.writeSharedArray(37, buf37); dirty37 = false;}
        if(dirty38) { rc.writeSharedArray(38, buf38); dirty38 = false;}
        if(dirty39) { rc.writeSharedArray(39, buf39); dirty39 = false;}
        if(dirty40) { rc.writeSharedArray(40, buf40); dirty40 = false;}
        if(dirty41) { rc.writeSharedArray(41, buf41); dirty41 = false;}
        if(dirty42) { rc.writeSharedArray(42, buf42); dirty42 = false;}
        if(dirty43) { rc.writeSharedArray(43, buf43); dirty43 = false;}
        if(dirty44) { rc.writeSharedArray(44, buf44); dirty44 = false;}
        if(dirty45) { rc.writeSharedArray(45, buf45); dirty45 = false;}
        if(dirty46) { rc.writeSharedArray(46, buf46); dirty46 = false;}
        if(dirty47) { rc.writeSharedArray(47, buf47); dirty47 = false;}
        if(dirty48) { rc.writeSharedArray(48, buf48); dirty48 = false;}
        if(dirty49) { rc.writeSharedArray(49, buf49); dirty49 = false;}
        if(dirty50) { rc.writeSharedArray(50, buf50); dirty50 = false;}
        if(dirty51) { rc.writeSharedArray(51, buf51); dirty51 = false;}
        if(dirty52) { rc.writeSharedArray(52, buf52); dirty52 = false;}
        if(dirty53) { rc.writeSharedArray(53, buf53); dirty53 = false;}
        if(dirty54) { rc.writeSharedArray(54, buf54); dirty54 = false;}
        if(dirty55) { rc.writeSharedArray(55, buf55); dirty55 = false;}
        if(dirty56) { rc.writeSharedArray(56, buf56); dirty56 = false;}
        if(dirty57) { rc.writeSharedArray(57, buf57); dirty57 = false;}
        if(dirty58) { rc.writeSharedArray(58, buf58); dirty58 = false;}
        if(dirty59) { rc.writeSharedArray(59, buf59); dirty59 = false;}
        if(dirty60) { rc.writeSharedArray(60, buf60); dirty60 = false;}
        if(dirty61) { rc.writeSharedArray(61, buf61); dirty61 = false;}
        if(dirty62) { rc.writeSharedArray(62, buf62); dirty62 = false;}
        if(dirty63) { rc.writeSharedArray(63, buf63); dirty63 = false;}
        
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
             buf0 = (buf0 & 0) | ((value << 0) & 1023);buf1 = (buf1 & 1020) | ((value >> 10) & 1023);dirty0 = true;dirty1 = true;
             break;
        case 1:
             buf1 = (buf1 & 3) | ((value << 2) & 1023);buf2 = (buf2 & 1008) | ((value >> 8) & 1023);dirty1 = true;dirty2 = true;
             break;
        case 2:
             buf2 = (buf2 & 15) | ((value << 4) & 1023);buf3 = (buf3 & 960) | ((value >> 6) & 1023);dirty2 = true;dirty3 = true;
             break;
        case 3:
             buf3 = (buf3 & 63) | ((value << 6) & 1023);buf4 = (buf4 & 768) | ((value >> 4) & 1023);dirty3 = true;dirty4 = true;
             break;
        case 4:
             buf4 = (buf4 & 255) | ((value << 8) & 1023);buf5 = (buf5 & 0) | ((value >> 2) & 1023);dirty4 = true;dirty5 = true;
             break;
        case 5:
             buf6 = (buf6 & 0) | ((value << 0) & 1023);buf7 = (buf7 & 1020) | ((value >> 10) & 1023);dirty6 = true;dirty7 = true;
             break;
        case 6:
             buf7 = (buf7 & 3) | ((value << 2) & 1023);buf8 = (buf8 & 1008) | ((value >> 8) & 1023);dirty7 = true;dirty8 = true;
             break;
        case 7:
             buf8 = (buf8 & 15) | ((value << 4) & 1023);buf9 = (buf9 & 960) | ((value >> 6) & 1023);dirty8 = true;dirty9 = true;
             break;
        
            default: Debug.fail("Comms: invalid idx in wall.loc");
        }
    }
    
    
    
        
    public static int readRatkingLoc(int idx) throws GameActionException {
        switch (idx) {
        case 0: return ((buf9 >>> 6)) | ((buf10 & 255) << 4);
        case 1: return ((buf11 >>> 2)) | ((buf12 & 15) << 8);
        case 2: return ((buf12 >>> 8)) | ((buf13 & 1023) << 2);
        case 3: return ((buf14 >>> 4)) | ((buf15 & 63) << 6);
        case 4: return ((buf16 >>> 0)) | ((buf17 & 3) << 10);
        
            default: Debug.fail("Invalid idx in ratking.loc"); return -1;
        }
    }
    
        
    public static void writeRatkingLoc(int idx, int value) throws GameActionException {
        Debug.assertThat((0<= value) && (value <= 4095), "Writing more than allowed on ratking.loc");
        
        switch (idx) {
        case 0:
             buf9 = (buf9 & 63) | ((value << 6) & 1023);buf10 = (buf10 & 768) | ((value >> 4) & 1023);dirty9 = true;dirty10 = true;
             break;
        case 1:
             buf11 = (buf11 & 3) | ((value << 2) & 1023);buf12 = (buf12 & 1008) | ((value >> 8) & 1023);dirty11 = true;dirty12 = true;
             break;
        case 2:
             buf12 = (buf12 & 255) | ((value << 8) & 1023);buf13 = (buf13 & 0) | ((value >> 2) & 1023);dirty12 = true;dirty13 = true;
             break;
        case 3:
             buf14 = (buf14 & 15) | ((value << 4) & 1023);buf15 = (buf15 & 960) | ((value >> 6) & 1023);dirty14 = true;dirty15 = true;
             break;
        case 4:
             buf16 = (buf16 & 0) | ((value << 0) & 1023);buf17 = (buf17 & 1020) | ((value >> 10) & 1023);dirty16 = true;dirty17 = true;
             break;
        
            default: Debug.fail("Comms: invalid idx in ratking.loc");
        }
    }
    
    
    
        
    public static int readRatkingHeartbeat(int idx) throws GameActionException {
        switch (idx) {
        case 0: return (buf10 >>> 8) & 3;
        case 1: return (buf12 >>> 4) & 3;
        case 2: return (buf14 & 3);
        case 3: return (buf15 >>> 6) & 3;
        case 4: return (buf17 >>> 2) & 3;
        
            default: Debug.fail("Invalid idx in ratking.heartbeat"); return -1;
        }
    }
    
        
    public static void writeRatkingHeartbeat(int idx, int value) throws GameActionException {
        Debug.assertThat((0<= value) && (value <= 3), "Writing more than allowed on ratking.heartbeat");
        
        switch (idx) {
        case 0:
             buf10 = (buf10 & 255) | (value << 8);dirty10 = true;
             break;
        case 1:
             buf12 = (buf12 & 975) | (value << 4);dirty12 = true;
             break;
        case 2:
             buf14 = (buf14 & 1020) | value;dirty14 = true;
             break;
        case 3:
             buf15 = (buf15 & 831) | (value << 6);dirty15 = true;
             break;
        case 4:
             buf17 = (buf17 & 1011) | (value << 2);dirty17 = true;
             break;
        
            default: Debug.fail("Comms: invalid idx in ratking.heartbeat");
        }
    }
    
    
    
        
    public static int readRatkingRush(int idx) throws GameActionException {
        switch (idx) {
        case 0: return (buf11 & 1);
        case 1: return (buf12 >>> 6) & 1;
        case 2: return (buf14 >>> 2) & 1;
        case 3: return (buf15 >>> 8) & 1;
        case 4: return (buf17 >>> 4) & 1;
        
            default: Debug.fail("Invalid idx in ratking.rush"); return -1;
        }
    }
    
        
    public static void writeRatkingRush(int idx, int value) throws GameActionException {
        Debug.assertThat((0<= value) && (value <= 1), "Writing more than allowed on ratking.rush");
        
        switch (idx) {
        case 0:
             buf11 = (buf11 & 1022) | value;dirty11 = true;
             break;
        case 1:
             buf12 = (buf12 & 959) | (value << 6);dirty12 = true;
             break;
        case 2:
             buf14 = (buf14 & 1019) | (value << 2);dirty14 = true;
             break;
        case 3:
             buf15 = (buf15 & 767) | (value << 8);dirty15 = true;
             break;
        case 4:
             buf17 = (buf17 & 1007) | (value << 4);dirty17 = true;
             break;
        
            default: Debug.fail("Comms: invalid idx in ratking.rush");
        }
    }
    
    
    
        
    public static int readRatkingLowhp(int idx) throws GameActionException {
        switch (idx) {
        case 0: return (buf11 >>> 1) & 1;
        case 1: return (buf12 >>> 7) & 1;
        case 2: return (buf14 >>> 3) & 1;
        case 3: return (buf15 >>> 9) & 1;
        case 4: return (buf17 >>> 5) & 1;
        
            default: Debug.fail("Invalid idx in ratking.lowhp"); return -1;
        }
    }
    
        
    public static void writeRatkingLowhp(int idx, int value) throws GameActionException {
        Debug.assertThat((0<= value) && (value <= 1), "Writing more than allowed on ratking.lowhp");
        
        switch (idx) {
        case 0:
             buf11 = (buf11 & 1021) | (value << 1);dirty11 = true;
             break;
        case 1:
             buf12 = (buf12 & 895) | (value << 7);dirty12 = true;
             break;
        case 2:
             buf14 = (buf14 & 1015) | (value << 3);dirty14 = true;
             break;
        case 3:
             buf15 = (buf15 & 511) | (value << 9);dirty15 = true;
             break;
        case 4:
             buf17 = (buf17 & 991) | (value << 5);dirty17 = true;
             break;
        
            default: Debug.fail("Comms: invalid idx in ratking.lowhp");
        }
    }
    
    
    
        
    public static int readUpgradeLoc() throws GameActionException {
        return ((buf17 >>> 6)) | ((buf18 & 255) << 4);
    }
        
    public static void writeUpgradeLoc(int value) throws GameActionException {
        
        Debug.assertThat((0<= value) && (value <= 4095), "Writing more than allowed on upgrade.loc");
        
        buf17 = (buf17 & 63) | ((value << 6) & 1023);buf18 = (buf18 & 768) | ((value >> 4) & 1023);dirty17 = true;dirty18 = true;
    }
    
    
    
        
    public static int readEnemykingLoc(int idx) throws GameActionException {
        switch (idx) {
        case 0: return ((buf18 >>> 8)) | ((buf19 & 1023) << 2);
        case 1: return ((buf20 >>> 0)) | ((buf21 & 3) << 10);
        
            default: Debug.fail("Invalid idx in enemyking.loc"); return -1;
        }
    }
    
        
    public static void writeEnemykingLoc(int idx, int value) throws GameActionException {
        Debug.assertThat((0<= value) && (value <= 4095), "Writing more than allowed on enemyking.loc");
        
        switch (idx) {
        case 0:
             buf18 = (buf18 & 255) | ((value << 8) & 1023);buf19 = (buf19 & 0) | ((value >> 2) & 1023);dirty18 = true;dirty19 = true;
             break;
        case 1:
             buf20 = (buf20 & 0) | ((value << 0) & 1023);buf21 = (buf21 & 1020) | ((value >> 10) & 1023);dirty20 = true;dirty21 = true;
             break;
        
            default: Debug.fail("Comms: invalid idx in enemyking.loc");
        }
    }
    
    
    
        
    public static int readSymmetrySym() throws GameActionException {
        return (buf21 >>> 2) & 7;
    }
        
    public static void writeSymmetrySym(int value) throws GameActionException {
        
        Debug.assertThat((0<= value) && (value <= 7), "Writing more than allowed on symmetry.sym");
        
        buf21 = (buf21 & 995) | (value << 2);dirty21 = true;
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
    
    

    public static void readSqueaks() throws GameActionException {
        
        

        
        for(Message msg : rc.readSqueaks(roundNum-1)) {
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
                    
                    MapLocation cheeseMineLoc = Utils.intToLoc(message >>> 3);
                    CheeseMineTracker.cheeseMines.add(cheeseMineLoc);
                    
                    break;
                
                case 4: // Nearenemy
                    
                    MapLocation enemyLoc = Utils.intToLoc((message >>> 3) & 4095);
                    int id = (message >>> 15) & 65535;
                    if (rc.getLocation().isWithinDistanceSquared(enemyLoc, 18)) EnemyTracker.babyRats.add(enemyLoc, id, roundNum-1, UnitType.BABY_RAT.health, 0, rc.getDirection(), false);
                    
                    break;
                
            }
        }
        
        
        for(Message msg : rc.readSqueaks(roundNum)) {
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
                    
                    MapLocation cheeseMineLoc = Utils.intToLoc(message >>> 3);
                    CheeseMineTracker.cheeseMines.add(cheeseMineLoc);
                    
                    break;
                
                case 4: // Nearenemy
                    
                    MapLocation enemyLoc = Utils.intToLoc((message >>> 3) & 4095);
                    int id = (message >>> 15) & 65535;
                    if (rc.getLocation().isWithinDistanceSquared(enemyLoc, 18)) EnemyTracker.babyRats.add(enemyLoc, id, roundNum, UnitType.BABY_RAT.health, 0, rc.getDirection(), false);
                    
                    break;
                
            }
        }
        
    }
}