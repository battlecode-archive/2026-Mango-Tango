package current;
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
    


    public static pull() throws GameActionException {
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

    public static push() throws GameActionException {
        if(dirty0) { rc.writeSharedArray(0, buf0); dirty = false;}
        if(dirty1) { rc.writeSharedArray(1, buf1); dirty = false;}
        if(dirty2) { rc.writeSharedArray(2, buf2); dirty = false;}
        if(dirty3) { rc.writeSharedArray(3, buf3); dirty = false;}
        if(dirty4) { rc.writeSharedArray(4, buf4); dirty = false;}
        if(dirty5) { rc.writeSharedArray(5, buf5); dirty = false;}
        if(dirty6) { rc.writeSharedArray(6, buf6); dirty = false;}
        if(dirty7) { rc.writeSharedArray(7, buf7); dirty = false;}
        if(dirty8) { rc.writeSharedArray(8, buf8); dirty = false;}
        if(dirty9) { rc.writeSharedArray(9, buf9); dirty = false;}
        if(dirty10) { rc.writeSharedArray(10, buf10); dirty = false;}
        if(dirty11) { rc.writeSharedArray(11, buf11); dirty = false;}
        if(dirty12) { rc.writeSharedArray(12, buf12); dirty = false;}
        if(dirty13) { rc.writeSharedArray(13, buf13); dirty = false;}
        if(dirty14) { rc.writeSharedArray(14, buf14); dirty = false;}
        if(dirty15) { rc.writeSharedArray(15, buf15); dirty = false;}
        if(dirty16) { rc.writeSharedArray(16, buf16); dirty = false;}
        if(dirty17) { rc.writeSharedArray(17, buf17); dirty = false;}
        if(dirty18) { rc.writeSharedArray(18, buf18); dirty = false;}
        if(dirty19) { rc.writeSharedArray(19, buf19); dirty = false;}
        if(dirty20) { rc.writeSharedArray(20, buf20); dirty = false;}
        if(dirty21) { rc.writeSharedArray(21, buf21); dirty = false;}
        if(dirty22) { rc.writeSharedArray(22, buf22); dirty = false;}
        if(dirty23) { rc.writeSharedArray(23, buf23); dirty = false;}
        if(dirty24) { rc.writeSharedArray(24, buf24); dirty = false;}
        if(dirty25) { rc.writeSharedArray(25, buf25); dirty = false;}
        if(dirty26) { rc.writeSharedArray(26, buf26); dirty = false;}
        if(dirty27) { rc.writeSharedArray(27, buf27); dirty = false;}
        if(dirty28) { rc.writeSharedArray(28, buf28); dirty = false;}
        if(dirty29) { rc.writeSharedArray(29, buf29); dirty = false;}
        if(dirty30) { rc.writeSharedArray(30, buf30); dirty = false;}
        if(dirty31) { rc.writeSharedArray(31, buf31); dirty = false;}
        if(dirty32) { rc.writeSharedArray(32, buf32); dirty = false;}
        if(dirty33) { rc.writeSharedArray(33, buf33); dirty = false;}
        if(dirty34) { rc.writeSharedArray(34, buf34); dirty = false;}
        if(dirty35) { rc.writeSharedArray(35, buf35); dirty = false;}
        if(dirty36) { rc.writeSharedArray(36, buf36); dirty = false;}
        if(dirty37) { rc.writeSharedArray(37, buf37); dirty = false;}
        if(dirty38) { rc.writeSharedArray(38, buf38); dirty = false;}
        if(dirty39) { rc.writeSharedArray(39, buf39); dirty = false;}
        if(dirty40) { rc.writeSharedArray(40, buf40); dirty = false;}
        if(dirty41) { rc.writeSharedArray(41, buf41); dirty = false;}
        if(dirty42) { rc.writeSharedArray(42, buf42); dirty = false;}
        if(dirty43) { rc.writeSharedArray(43, buf43); dirty = false;}
        if(dirty44) { rc.writeSharedArray(44, buf44); dirty = false;}
        if(dirty45) { rc.writeSharedArray(45, buf45); dirty = false;}
        if(dirty46) { rc.writeSharedArray(46, buf46); dirty = false;}
        if(dirty47) { rc.writeSharedArray(47, buf47); dirty = false;}
        if(dirty48) { rc.writeSharedArray(48, buf48); dirty = false;}
        if(dirty49) { rc.writeSharedArray(49, buf49); dirty = false;}
        if(dirty50) { rc.writeSharedArray(50, buf50); dirty = false;}
        if(dirty51) { rc.writeSharedArray(51, buf51); dirty = false;}
        if(dirty52) { rc.writeSharedArray(52, buf52); dirty = false;}
        if(dirty53) { rc.writeSharedArray(53, buf53); dirty = false;}
        if(dirty54) { rc.writeSharedArray(54, buf54); dirty = false;}
        if(dirty55) { rc.writeSharedArray(55, buf55); dirty = false;}
        if(dirty56) { rc.writeSharedArray(56, buf56); dirty = false;}
        if(dirty57) { rc.writeSharedArray(57, buf57); dirty = false;}
        if(dirty58) { rc.writeSharedArray(58, buf58); dirty = false;}
        if(dirty59) { rc.writeSharedArray(59, buf59); dirty = false;}
        if(dirty60) { rc.writeSharedArray(60, buf60); dirty = false;}
        if(dirty61) { rc.writeSharedArray(61, buf61); dirty = false;}
        if(dirty62) { rc.writeSharedArray(62, buf62); dirty = false;}
        if(dirty63) { rc.writeSharedArray(63, buf63); dirty = false;}
        
    }

    
        
    public static int readWallLoc(int idx) throws GameActionException {
        switch (idx) {
        case 0: return (buf0 & 4095);
        case 1: return ((buf0 >>> 12)) | ((buf1 & 255) << 4);
        case 2: return ((buf1 >>> 8)) | ((buf2 & 15) << 8);
        case 3: return (buf2 >>> 4) & 4095;
        case 4: return (buf3 & 4095);
        case 5: return ((buf3 >>> 12)) | ((buf4 & 255) << 4);
        case 6: return ((buf4 >>> 8)) | ((buf5 & 15) << 8);
        case 7: return (buf5 >>> 4) & 4095;
        
            default: Debug.fail("Invalid idx in " + wall + "." + loc); return -1;
        }
    }
    
        
    public static void writeWallLoc(int idx, int value) throws GameActionException {
        Debug.assertThat((0<= value) && (value <= 4095), "Writing more than allowed on " + wall + "." + loc);
        
        switch (idx) {
        case 0:
             buf0 = (buf0 & 61440) | value;dirty0 = true;
             break;
        case 1:
             buf0 = (buf0 & 4095) | ((value << 12) & 65535);buf1 = (buf1 & 65280) | ((value >> 8) & 65535);dirty0 = true;dirty1 = true;
             break;
        case 2:
             buf1 = (buf1 & 255) | ((value << 8) & 65535);buf2 = (buf2 & 65520) | ((value >> 4) & 65535);dirty1 = true;dirty2 = true;
             break;
        case 3:
             buf2 = (buf2 & 15) | (value << 4);dirty2 = true;
             break;
        case 4:
             buf3 = (buf3 & 61440) | value;dirty3 = true;
             break;
        case 5:
             buf3 = (buf3 & 4095) | ((value << 12) & 65535);buf4 = (buf4 & 65280) | ((value >> 8) & 65535);dirty3 = true;dirty4 = true;
             break;
        case 6:
             buf4 = (buf4 & 255) | ((value << 8) & 65535);buf5 = (buf5 & 65520) | ((value >> 4) & 65535);dirty4 = true;dirty5 = true;
             break;
        case 7:
             buf5 = (buf5 & 15) | (value << 4);dirty5 = true;
             break;
        
            default: Debug.fail("Comms: invalid idx in " + wall + "." + loc); return -1;
        }
    }
    
    
    
        
    public static int readSymmetrySym() throws GameActionException {
        return (buf6 & 7);
    }
        
    public static void writeSymmetrySym(int value) throws GameActionException {
        
        Debug.assertThat((0<= value) && (value <= 7), "Writing more than allowed on " + symmetry + "." + sym);
        
        buf6 = (buf6 & 65528) | value;dirty6 = true;
    }
    
    
    

}