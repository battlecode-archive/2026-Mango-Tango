package current;
import battlecode.common.*;

public class BabyVision extends BaseRobot {


    // Local vision, dirtCount counts the number of dirt in a 3x3 grid, and 9999 if there is a wall
    static MapLocation loc144;
    static MapInfo map144;
    static int passability144;
    static int dirtCount144;
    static MapLocation loc131;
    static MapInfo map131;
    static int passability131;
    static int dirtCount131;
    static MapLocation loc118;
    static MapInfo map118;
    static int passability118;
    static int dirtCount118;
    static MapLocation loc105;
    static MapInfo map105;
    static int passability105;
    static int dirtCount105;
    static MapLocation loc92;
    static MapInfo map92;
    static int passability92;
    static int dirtCount92;
    static MapLocation loc79;
    static MapInfo map79;
    static int passability79;
    static int dirtCount79;
    static MapLocation loc66;
    static MapInfo map66;
    static int passability66;
    static int dirtCount66;
    static MapLocation loc53;
    static MapInfo map53;
    static int passability53;
    static int dirtCount53;
    static MapLocation loc40;
    static MapInfo map40;
    static int passability40;
    static int dirtCount40;
    static MapLocation loc27;
    static MapInfo map27;
    static int passability27;
    static int dirtCount27;
    static MapLocation loc14;
    static MapInfo map14;
    static int passability14;
    static int dirtCount14;
    static MapLocation loc145;
    static MapInfo map145;
    static int passability145;
    static int dirtCount145;
    static MapLocation loc132;
    static MapInfo map132;
    static int passability132;
    static int dirtCount132;
    static MapLocation loc119;
    static MapInfo map119;
    static int passability119;
    static int dirtCount119;
    static MapLocation loc106;
    static MapInfo map106;
    static int passability106;
    static int dirtCount106;
    static MapLocation loc93;
    static MapInfo map93;
    static int passability93;
    static int dirtCount93;
    static MapLocation loc80;
    static MapInfo map80;
    static int passability80;
    static int dirtCount80;
    static MapLocation loc67;
    static MapInfo map67;
    static int passability67;
    static int dirtCount67;
    static MapLocation loc54;
    static MapInfo map54;
    static int passability54;
    static int dirtCount54;
    static MapLocation loc41;
    static MapInfo map41;
    static int passability41;
    static int dirtCount41;
    static MapLocation loc28;
    static MapInfo map28;
    static int passability28;
    static int dirtCount28;
    static MapLocation loc15;
    static MapInfo map15;
    static int passability15;
    static int dirtCount15;
    static MapLocation loc146;
    static MapInfo map146;
    static int passability146;
    static int dirtCount146;
    static MapLocation loc133;
    static MapInfo map133;
    static int passability133;
    static int dirtCount133;
    static MapLocation loc120;
    static MapInfo map120;
    static int passability120;
    static int dirtCount120;
    static MapLocation loc107;
    static MapInfo map107;
    static int passability107;
    static int dirtCount107;
    static MapLocation loc94;
    static MapInfo map94;
    static int passability94;
    static int dirtCount94;
    static MapLocation loc81;
    static MapInfo map81;
    static int passability81;
    static int dirtCount81;
    static MapLocation loc68;
    static MapInfo map68;
    static int passability68;
    static int dirtCount68;
    static MapLocation loc55;
    static MapInfo map55;
    static int passability55;
    static int dirtCount55;
    static MapLocation loc42;
    static MapInfo map42;
    static int passability42;
    static int dirtCount42;
    static MapLocation loc29;
    static MapInfo map29;
    static int passability29;
    static int dirtCount29;
    static MapLocation loc16;
    static MapInfo map16;
    static int passability16;
    static int dirtCount16;
    static MapLocation loc147;
    static MapInfo map147;
    static int passability147;
    static int dirtCount147;
    static MapLocation loc134;
    static MapInfo map134;
    static int passability134;
    static int dirtCount134;
    static MapLocation loc121;
    static MapInfo map121;
    static int passability121;
    static int dirtCount121;
    static MapLocation loc108;
    static MapInfo map108;
    static int passability108;
    static int dirtCount108;
    static MapLocation loc95;
    static MapInfo map95;
    static int passability95;
    static int dirtCount95;
    static MapLocation loc82;
    static MapInfo map82;
    static int passability82;
    static int dirtCount82;
    static MapLocation loc69;
    static MapInfo map69;
    static int passability69;
    static int dirtCount69;
    static MapLocation loc56;
    static MapInfo map56;
    static int passability56;
    static int dirtCount56;
    static MapLocation loc43;
    static MapInfo map43;
    static int passability43;
    static int dirtCount43;
    static MapLocation loc30;
    static MapInfo map30;
    static int passability30;
    static int dirtCount30;
    static MapLocation loc17;
    static MapInfo map17;
    static int passability17;
    static int dirtCount17;
    static MapLocation loc148;
    static MapInfo map148;
    static int passability148;
    static int dirtCount148;
    static MapLocation loc135;
    static MapInfo map135;
    static int passability135;
    static int dirtCount135;
    static MapLocation loc122;
    static MapInfo map122;
    static int passability122;
    static int dirtCount122;
    static MapLocation loc109;
    static MapInfo map109;
    static int passability109;
    static int dirtCount109;
    static MapLocation loc96;
    static MapInfo map96;
    static int passability96;
    static int dirtCount96;
    static MapLocation loc83;
    static MapInfo map83;
    static int passability83;
    static int dirtCount83;
    static MapLocation loc70;
    static MapInfo map70;
    static int passability70;
    static int dirtCount70;
    static MapLocation loc57;
    static MapInfo map57;
    static int passability57;
    static int dirtCount57;
    static MapLocation loc44;
    static MapInfo map44;
    static int passability44;
    static int dirtCount44;
    static MapLocation loc31;
    static MapInfo map31;
    static int passability31;
    static int dirtCount31;
    static MapLocation loc18;
    static MapInfo map18;
    static int passability18;
    static int dirtCount18;
    static MapLocation loc149;
    static MapInfo map149;
    static int passability149;
    static int dirtCount149;
    static MapLocation loc136;
    static MapInfo map136;
    static int passability136;
    static int dirtCount136;
    static MapLocation loc123;
    static MapInfo map123;
    static int passability123;
    static int dirtCount123;
    static MapLocation loc110;
    static MapInfo map110;
    static int passability110;
    static int dirtCount110;
    static MapLocation loc97;
    static MapInfo map97;
    static int passability97;
    static int dirtCount97;
    static MapLocation loc84;
    static MapInfo map84;
    static int passability84;
    static int dirtCount84;
    static MapLocation loc71;
    static MapInfo map71;
    static int passability71;
    static int dirtCount71;
    static MapLocation loc58;
    static MapInfo map58;
    static int passability58;
    static int dirtCount58;
    static MapLocation loc45;
    static MapInfo map45;
    static int passability45;
    static int dirtCount45;
    static MapLocation loc32;
    static MapInfo map32;
    static int passability32;
    static int dirtCount32;
    static MapLocation loc19;
    static MapInfo map19;
    static int passability19;
    static int dirtCount19;
    static MapLocation loc150;
    static MapInfo map150;
    static int passability150;
    static int dirtCount150;
    static MapLocation loc137;
    static MapInfo map137;
    static int passability137;
    static int dirtCount137;
    static MapLocation loc124;
    static MapInfo map124;
    static int passability124;
    static int dirtCount124;
    static MapLocation loc111;
    static MapInfo map111;
    static int passability111;
    static int dirtCount111;
    static MapLocation loc98;
    static MapInfo map98;
    static int passability98;
    static int dirtCount98;
    static MapLocation loc85;
    static MapInfo map85;
    static int passability85;
    static int dirtCount85;
    static MapLocation loc72;
    static MapInfo map72;
    static int passability72;
    static int dirtCount72;
    static MapLocation loc59;
    static MapInfo map59;
    static int passability59;
    static int dirtCount59;
    static MapLocation loc46;
    static MapInfo map46;
    static int passability46;
    static int dirtCount46;
    static MapLocation loc33;
    static MapInfo map33;
    static int passability33;
    static int dirtCount33;
    static MapLocation loc20;
    static MapInfo map20;
    static int passability20;
    static int dirtCount20;
    static MapLocation loc151;
    static MapInfo map151;
    static int passability151;
    static int dirtCount151;
    static MapLocation loc138;
    static MapInfo map138;
    static int passability138;
    static int dirtCount138;
    static MapLocation loc125;
    static MapInfo map125;
    static int passability125;
    static int dirtCount125;
    static MapLocation loc112;
    static MapInfo map112;
    static int passability112;
    static int dirtCount112;
    static MapLocation loc99;
    static MapInfo map99;
    static int passability99;
    static int dirtCount99;
    static MapLocation loc86;
    static MapInfo map86;
    static int passability86;
    static int dirtCount86;
    static MapLocation loc73;
    static MapInfo map73;
    static int passability73;
    static int dirtCount73;
    static MapLocation loc60;
    static MapInfo map60;
    static int passability60;
    static int dirtCount60;
    static MapLocation loc47;
    static MapInfo map47;
    static int passability47;
    static int dirtCount47;
    static MapLocation loc34;
    static MapInfo map34;
    static int passability34;
    static int dirtCount34;
    static MapLocation loc21;
    static MapInfo map21;
    static int passability21;
    static int dirtCount21;
    static MapLocation loc152;
    static MapInfo map152;
    static int passability152;
    static int dirtCount152;
    static MapLocation loc139;
    static MapInfo map139;
    static int passability139;
    static int dirtCount139;
    static MapLocation loc126;
    static MapInfo map126;
    static int passability126;
    static int dirtCount126;
    static MapLocation loc113;
    static MapInfo map113;
    static int passability113;
    static int dirtCount113;
    static MapLocation loc100;
    static MapInfo map100;
    static int passability100;
    static int dirtCount100;
    static MapLocation loc87;
    static MapInfo map87;
    static int passability87;
    static int dirtCount87;
    static MapLocation loc74;
    static MapInfo map74;
    static int passability74;
    static int dirtCount74;
    static MapLocation loc61;
    static MapInfo map61;
    static int passability61;
    static int dirtCount61;
    static MapLocation loc48;
    static MapInfo map48;
    static int passability48;
    static int dirtCount48;
    static MapLocation loc35;
    static MapInfo map35;
    static int passability35;
    static int dirtCount35;
    static MapLocation loc22;
    static MapInfo map22;
    static int passability22;
    static int dirtCount22;
    static MapLocation loc153;
    static MapInfo map153;
    static int passability153;
    static int dirtCount153;
    static MapLocation loc140;
    static MapInfo map140;
    static int passability140;
    static int dirtCount140;
    static MapLocation loc127;
    static MapInfo map127;
    static int passability127;
    static int dirtCount127;
    static MapLocation loc114;
    static MapInfo map114;
    static int passability114;
    static int dirtCount114;
    static MapLocation loc101;
    static MapInfo map101;
    static int passability101;
    static int dirtCount101;
    static MapLocation loc88;
    static MapInfo map88;
    static int passability88;
    static int dirtCount88;
    static MapLocation loc75;
    static MapInfo map75;
    static int passability75;
    static int dirtCount75;
    static MapLocation loc62;
    static MapInfo map62;
    static int passability62;
    static int dirtCount62;
    static MapLocation loc49;
    static MapInfo map49;
    static int passability49;
    static int dirtCount49;
    static MapLocation loc36;
    static MapInfo map36;
    static int passability36;
    static int dirtCount36;
    static MapLocation loc23;
    static MapInfo map23;
    static int passability23;
    static int dirtCount23;
    static MapLocation loc154;
    static MapInfo map154;
    static int passability154;
    static int dirtCount154;
    static MapLocation loc141;
    static MapInfo map141;
    static int passability141;
    static int dirtCount141;
    static MapLocation loc128;
    static MapInfo map128;
    static int passability128;
    static int dirtCount128;
    static MapLocation loc115;
    static MapInfo map115;
    static int passability115;
    static int dirtCount115;
    static MapLocation loc102;
    static MapInfo map102;
    static int passability102;
    static int dirtCount102;
    static MapLocation loc89;
    static MapInfo map89;
    static int passability89;
    static int dirtCount89;
    static MapLocation loc76;
    static MapInfo map76;
    static int passability76;
    static int dirtCount76;
    static MapLocation loc63;
    static MapInfo map63;
    static int passability63;
    static int dirtCount63;
    static MapLocation loc50;
    static MapInfo map50;
    static int passability50;
    static int dirtCount50;
    static MapLocation loc37;
    static MapInfo map37;
    static int passability37;
    static int dirtCount37;
    static MapLocation loc24;
    static MapInfo map24;
    static int passability24;
    static int dirtCount24;
    

    // Local bitmaps

    

    

    public static int localWall0 = 0;
    public static int localWall1 = 0;
    public static int localWall2 = 0;
    public static int localWall3 = 0;
    public static int localWall4 = 0;
    public static int localWall5 = 0;
    public static int localWall6 = 0;
    public static int localWall7 = 0;
    public static int localWall8 = 0;
    public static int localWall9 = 0;
    public static int localWall10 = 0;
    

    // Global vision
    // Each long represents a horizontal segment
    public static long seen0 = 0;
    public static long wall0 = 0;
    public static long seen1 = 0;
    public static long wall1 = 0;
    public static long seen2 = 0;
    public static long wall2 = 0;
    public static long seen3 = 0;
    public static long wall3 = 0;
    public static long seen4 = 0;
    public static long wall4 = 0;
    public static long seen5 = 0;
    public static long wall5 = 0;
    public static long seen6 = 0;
    public static long wall6 = 0;
    public static long seen7 = 0;
    public static long wall7 = 0;
    public static long seen8 = 0;
    public static long wall8 = 0;
    public static long seen9 = 0;
    public static long wall9 = 0;
    public static long seen10 = 0;
    public static long wall10 = 0;
    public static long seen11 = 0;
    public static long wall11 = 0;
    public static long seen12 = 0;
    public static long wall12 = 0;
    public static long seen13 = 0;
    public static long wall13 = 0;
    public static long seen14 = 0;
    public static long wall14 = 0;
    public static long seen15 = 0;
    public static long wall15 = 0;
    public static long seen16 = 0;
    public static long wall16 = 0;
    public static long seen17 = 0;
    public static long wall17 = 0;
    public static long seen18 = 0;
    public static long wall18 = 0;
    public static long seen19 = 0;
    public static long wall19 = 0;
    public static long seen20 = 0;
    public static long wall20 = 0;
    public static long seen21 = 0;
    public static long wall21 = 0;
    public static long seen22 = 0;
    public static long wall22 = 0;
    public static long seen23 = 0;
    public static long wall23 = 0;
    public static long seen24 = 0;
    public static long wall24 = 0;
    public static long seen25 = 0;
    public static long wall25 = 0;
    public static long seen26 = 0;
    public static long wall26 = 0;
    public static long seen27 = 0;
    public static long wall27 = 0;
    public static long seen28 = 0;
    public static long wall28 = 0;
    public static long seen29 = 0;
    public static long wall29 = 0;
    public static long seen30 = 0;
    public static long wall30 = 0;
    public static long seen31 = 0;
    public static long wall31 = 0;
    public static long seen32 = 0;
    public static long wall32 = 0;
    public static long seen33 = 0;
    public static long wall33 = 0;
    public static long seen34 = 0;
    public static long wall34 = 0;
    public static long seen35 = 0;
    public static long wall35 = 0;
    public static long seen36 = 0;
    public static long wall36 = 0;
    public static long seen37 = 0;
    public static long wall37 = 0;
    public static long seen38 = 0;
    public static long wall38 = 0;
    public static long seen39 = 0;
    public static long wall39 = 0;
    public static long seen40 = 0;
    public static long wall40 = 0;
    public static long seen41 = 0;
    public static long wall41 = 0;
    public static long seen42 = 0;
    public static long wall42 = 0;
    public static long seen43 = 0;
    public static long wall43 = 0;
    public static long seen44 = 0;
    public static long wall44 = 0;
    public static long seen45 = 0;
    public static long wall45 = 0;
    public static long seen46 = 0;
    public static long wall46 = 0;
    public static long seen47 = 0;
    public static long wall47 = 0;
    public static long seen48 = 0;
    public static long wall48 = 0;
    public static long seen49 = 0;
    public static long wall49 = 0;
    public static long seen50 = 0;
    public static long wall50 = 0;
    public static long seen51 = 0;
    public static long wall51 = 0;
    public static long seen52 = 0;
    public static long wall52 = 0;
    public static long seen53 = 0;
    public static long wall53 = 0;
    public static long seen54 = 0;
    public static long wall54 = 0;
    public static long seen55 = 0;
    public static long wall55 = 0;
    public static long seen56 = 0;
    public static long wall56 = 0;
    public static long seen57 = 0;
    public static long wall57 = 0;
    public static long seen58 = 0;
    public static long wall58 = 0;
    public static long seen59 = 0;
    public static long wall59 = 0;
    

    /*
        
    */
    public static void updateVision() throws GameActionException {
        // Update robot location
        loc84 = rc.getLocation();
        map84 = rc.senseMapInfo(loc84);
        
        // Update all locations and mapinfo

        

        
            switch(rc.getDirection()) {
                case Direction.NORTH:
                
        loc30 = rc.getLocation().translate(-2, 4);
        if (rc.onTheMap(loc30)) {
            rc.setIndicatorDot(loc30, 255, 255, 0);
            map30 = rc.senseMapInfo(loc30);
            if(map30.isWall()) {
                passability30 = 9999;


            } else if(map30.isDirt()) passability30 = 1;
            else passability30 = 0;
        } else {
            map30 = null;
        }
        
                
        loc31 = rc.getLocation().translate(-1, 4);
        if (rc.onTheMap(loc31)) {
            rc.setIndicatorDot(loc31, 255, 255, 0);
            map31 = rc.senseMapInfo(loc31);
            if(map31.isWall()) {
                passability31 = 9999;


            } else if(map31.isDirt()) passability31 = 1;
            else passability31 = 0;
        } else {
            map31 = null;
        }
        
                
        loc32 = rc.getLocation().translate(0, 4);
        if (rc.onTheMap(loc32)) {
            rc.setIndicatorDot(loc32, 255, 255, 0);
            map32 = rc.senseMapInfo(loc32);
            if(map32.isWall()) {
                passability32 = 9999;


            } else if(map32.isDirt()) passability32 = 1;
            else passability32 = 0;
        } else {
            map32 = null;
        }
        
                
        loc33 = rc.getLocation().translate(1, 4);
        if (rc.onTheMap(loc33)) {
            rc.setIndicatorDot(loc33, 255, 255, 0);
            map33 = rc.senseMapInfo(loc33);
            if(map33.isWall()) {
                passability33 = 9999;


            } else if(map33.isDirt()) passability33 = 1;
            else passability33 = 0;
        } else {
            map33 = null;
        }
        
                
        loc34 = rc.getLocation().translate(2, 4);
        if (rc.onTheMap(loc34)) {
            rc.setIndicatorDot(loc34, 255, 255, 0);
            map34 = rc.senseMapInfo(loc34);
            if(map34.isWall()) {
                passability34 = 9999;


            } else if(map34.isDirt()) passability34 = 1;
            else passability34 = 0;
        } else {
            map34 = null;
        }
        
                
        loc42 = rc.getLocation().translate(-3, 3);
        if (rc.onTheMap(loc42)) {
            rc.setIndicatorDot(loc42, 255, 255, 0);
            map42 = rc.senseMapInfo(loc42);
            if(map42.isWall()) {
                passability42 = 9999;


            } else if(map42.isDirt()) passability42 = 1;
            else passability42 = 0;
        } else {
            map42 = null;
        }
        
                
        loc43 = rc.getLocation().translate(-2, 3);
        if (rc.onTheMap(loc43)) {
            rc.setIndicatorDot(loc43, 255, 255, 0);
            map43 = rc.senseMapInfo(loc43);
            if(map43.isWall()) {
                passability43 = 9999;


            } else if(map43.isDirt()) passability43 = 1;
            else passability43 = 0;
        } else {
            map43 = null;
        }
        
                
        loc44 = rc.getLocation().translate(-1, 3);
        if (rc.onTheMap(loc44)) {
            rc.setIndicatorDot(loc44, 255, 255, 0);
            map44 = rc.senseMapInfo(loc44);
            if(map44.isWall()) {
                passability44 = 9999;


            } else if(map44.isDirt()) passability44 = 1;
            else passability44 = 0;
        } else {
            map44 = null;
        }
        
                
        loc45 = rc.getLocation().translate(0, 3);
        if (rc.onTheMap(loc45)) {
            rc.setIndicatorDot(loc45, 255, 255, 0);
            map45 = rc.senseMapInfo(loc45);
            if(map45.isWall()) {
                passability45 = 9999;


            } else if(map45.isDirt()) passability45 = 1;
            else passability45 = 0;
        } else {
            map45 = null;
        }
        
                
        loc46 = rc.getLocation().translate(1, 3);
        if (rc.onTheMap(loc46)) {
            rc.setIndicatorDot(loc46, 255, 255, 0);
            map46 = rc.senseMapInfo(loc46);
            if(map46.isWall()) {
                passability46 = 9999;


            } else if(map46.isDirt()) passability46 = 1;
            else passability46 = 0;
        } else {
            map46 = null;
        }
        
                
        loc47 = rc.getLocation().translate(2, 3);
        if (rc.onTheMap(loc47)) {
            rc.setIndicatorDot(loc47, 255, 255, 0);
            map47 = rc.senseMapInfo(loc47);
            if(map47.isWall()) {
                passability47 = 9999;


            } else if(map47.isDirt()) passability47 = 1;
            else passability47 = 0;
        } else {
            map47 = null;
        }
        
                
        loc48 = rc.getLocation().translate(3, 3);
        if (rc.onTheMap(loc48)) {
            rc.setIndicatorDot(loc48, 255, 255, 0);
            map48 = rc.senseMapInfo(loc48);
            if(map48.isWall()) {
                passability48 = 9999;


            } else if(map48.isDirt()) passability48 = 1;
            else passability48 = 0;
        } else {
            map48 = null;
        }
        
                
        loc56 = rc.getLocation().translate(-2, 2);
        if (rc.onTheMap(loc56)) {
            rc.setIndicatorDot(loc56, 255, 255, 0);
            map56 = rc.senseMapInfo(loc56);
            if(map56.isWall()) {
                passability56 = 9999;


            } else if(map56.isDirt()) passability56 = 1;
            else passability56 = 0;
        } else {
            map56 = null;
        }
        
                
        loc57 = rc.getLocation().translate(-1, 2);
        if (rc.onTheMap(loc57)) {
            rc.setIndicatorDot(loc57, 255, 255, 0);
            map57 = rc.senseMapInfo(loc57);
            if(map57.isWall()) {
                passability57 = 9999;


            } else if(map57.isDirt()) passability57 = 1;
            else passability57 = 0;
        } else {
            map57 = null;
        }
        
                
        loc58 = rc.getLocation().translate(0, 2);
        if (rc.onTheMap(loc58)) {
            rc.setIndicatorDot(loc58, 255, 255, 0);
            map58 = rc.senseMapInfo(loc58);
            if(map58.isWall()) {
                passability58 = 9999;


            } else if(map58.isDirt()) passability58 = 1;
            else passability58 = 0;
        } else {
            map58 = null;
        }
        
                
        loc59 = rc.getLocation().translate(1, 2);
        if (rc.onTheMap(loc59)) {
            rc.setIndicatorDot(loc59, 255, 255, 0);
            map59 = rc.senseMapInfo(loc59);
            if(map59.isWall()) {
                passability59 = 9999;


            } else if(map59.isDirt()) passability59 = 1;
            else passability59 = 0;
        } else {
            map59 = null;
        }
        
                
        loc60 = rc.getLocation().translate(2, 2);
        if (rc.onTheMap(loc60)) {
            rc.setIndicatorDot(loc60, 255, 255, 0);
            map60 = rc.senseMapInfo(loc60);
            if(map60.isWall()) {
                passability60 = 9999;


            } else if(map60.isDirt()) passability60 = 1;
            else passability60 = 0;
        } else {
            map60 = null;
        }
        
                
        loc70 = rc.getLocation().translate(-1, 1);
        if (rc.onTheMap(loc70)) {
            rc.setIndicatorDot(loc70, 255, 255, 0);
            map70 = rc.senseMapInfo(loc70);
            if(map70.isWall()) {
                passability70 = 9999;


            } else if(map70.isDirt()) passability70 = 1;
            else passability70 = 0;
        } else {
            map70 = null;
        }
        
                
        loc71 = rc.getLocation().translate(0, 1);
        if (rc.onTheMap(loc71)) {
            rc.setIndicatorDot(loc71, 255, 255, 0);
            map71 = rc.senseMapInfo(loc71);
            if(map71.isWall()) {
                passability71 = 9999;


            } else if(map71.isDirt()) passability71 = 1;
            else passability71 = 0;
        } else {
            map71 = null;
        }
        
                
        loc72 = rc.getLocation().translate(1, 1);
        if (rc.onTheMap(loc72)) {
            rc.setIndicatorDot(loc72, 255, 255, 0);
            map72 = rc.senseMapInfo(loc72);
            if(map72.isWall()) {
                passability72 = 9999;


            } else if(map72.isDirt()) passability72 = 1;
            else passability72 = 0;
        } else {
            map72 = null;
        }
        
                break;
            
                case Direction.NORTHEAST:
                
        loc32 = rc.getLocation().translate(0, 4);
        if (rc.onTheMap(loc32)) {
            rc.setIndicatorDot(loc32, 255, 255, 0);
            map32 = rc.senseMapInfo(loc32);
            if(map32.isWall()) {
                passability32 = 9999;


            } else if(map32.isDirt()) passability32 = 1;
            else passability32 = 0;
        } else {
            map32 = null;
        }
        
                
        loc33 = rc.getLocation().translate(1, 4);
        if (rc.onTheMap(loc33)) {
            rc.setIndicatorDot(loc33, 255, 255, 0);
            map33 = rc.senseMapInfo(loc33);
            if(map33.isWall()) {
                passability33 = 9999;


            } else if(map33.isDirt()) passability33 = 1;
            else passability33 = 0;
        } else {
            map33 = null;
        }
        
                
        loc34 = rc.getLocation().translate(2, 4);
        if (rc.onTheMap(loc34)) {
            rc.setIndicatorDot(loc34, 255, 255, 0);
            map34 = rc.senseMapInfo(loc34);
            if(map34.isWall()) {
                passability34 = 9999;


            } else if(map34.isDirt()) passability34 = 1;
            else passability34 = 0;
        } else {
            map34 = null;
        }
        
                
        loc45 = rc.getLocation().translate(0, 3);
        if (rc.onTheMap(loc45)) {
            rc.setIndicatorDot(loc45, 255, 255, 0);
            map45 = rc.senseMapInfo(loc45);
            if(map45.isWall()) {
                passability45 = 9999;


            } else if(map45.isDirt()) passability45 = 1;
            else passability45 = 0;
        } else {
            map45 = null;
        }
        
                
        loc46 = rc.getLocation().translate(1, 3);
        if (rc.onTheMap(loc46)) {
            rc.setIndicatorDot(loc46, 255, 255, 0);
            map46 = rc.senseMapInfo(loc46);
            if(map46.isWall()) {
                passability46 = 9999;


            } else if(map46.isDirt()) passability46 = 1;
            else passability46 = 0;
        } else {
            map46 = null;
        }
        
                
        loc47 = rc.getLocation().translate(2, 3);
        if (rc.onTheMap(loc47)) {
            rc.setIndicatorDot(loc47, 255, 255, 0);
            map47 = rc.senseMapInfo(loc47);
            if(map47.isWall()) {
                passability47 = 9999;


            } else if(map47.isDirt()) passability47 = 1;
            else passability47 = 0;
        } else {
            map47 = null;
        }
        
                
        loc48 = rc.getLocation().translate(3, 3);
        if (rc.onTheMap(loc48)) {
            rc.setIndicatorDot(loc48, 255, 255, 0);
            map48 = rc.senseMapInfo(loc48);
            if(map48.isWall()) {
                passability48 = 9999;


            } else if(map48.isDirt()) passability48 = 1;
            else passability48 = 0;
        } else {
            map48 = null;
        }
        
                
        loc58 = rc.getLocation().translate(0, 2);
        if (rc.onTheMap(loc58)) {
            rc.setIndicatorDot(loc58, 255, 255, 0);
            map58 = rc.senseMapInfo(loc58);
            if(map58.isWall()) {
                passability58 = 9999;


            } else if(map58.isDirt()) passability58 = 1;
            else passability58 = 0;
        } else {
            map58 = null;
        }
        
                
        loc59 = rc.getLocation().translate(1, 2);
        if (rc.onTheMap(loc59)) {
            rc.setIndicatorDot(loc59, 255, 255, 0);
            map59 = rc.senseMapInfo(loc59);
            if(map59.isWall()) {
                passability59 = 9999;


            } else if(map59.isDirt()) passability59 = 1;
            else passability59 = 0;
        } else {
            map59 = null;
        }
        
                
        loc60 = rc.getLocation().translate(2, 2);
        if (rc.onTheMap(loc60)) {
            rc.setIndicatorDot(loc60, 255, 255, 0);
            map60 = rc.senseMapInfo(loc60);
            if(map60.isWall()) {
                passability60 = 9999;


            } else if(map60.isDirt()) passability60 = 1;
            else passability60 = 0;
        } else {
            map60 = null;
        }
        
                
        loc61 = rc.getLocation().translate(3, 2);
        if (rc.onTheMap(loc61)) {
            rc.setIndicatorDot(loc61, 255, 255, 0);
            map61 = rc.senseMapInfo(loc61);
            if(map61.isWall()) {
                passability61 = 9999;


            } else if(map61.isDirt()) passability61 = 1;
            else passability61 = 0;
        } else {
            map61 = null;
        }
        
                
        loc62 = rc.getLocation().translate(4, 2);
        if (rc.onTheMap(loc62)) {
            rc.setIndicatorDot(loc62, 255, 255, 0);
            map62 = rc.senseMapInfo(loc62);
            if(map62.isWall()) {
                passability62 = 9999;


            } else if(map62.isDirt()) passability62 = 1;
            else passability62 = 0;
        } else {
            map62 = null;
        }
        
                
        loc71 = rc.getLocation().translate(0, 1);
        if (rc.onTheMap(loc71)) {
            rc.setIndicatorDot(loc71, 255, 255, 0);
            map71 = rc.senseMapInfo(loc71);
            if(map71.isWall()) {
                passability71 = 9999;


            } else if(map71.isDirt()) passability71 = 1;
            else passability71 = 0;
        } else {
            map71 = null;
        }
        
                
        loc72 = rc.getLocation().translate(1, 1);
        if (rc.onTheMap(loc72)) {
            rc.setIndicatorDot(loc72, 255, 255, 0);
            map72 = rc.senseMapInfo(loc72);
            if(map72.isWall()) {
                passability72 = 9999;


            } else if(map72.isDirt()) passability72 = 1;
            else passability72 = 0;
        } else {
            map72 = null;
        }
        
                
        loc73 = rc.getLocation().translate(2, 1);
        if (rc.onTheMap(loc73)) {
            rc.setIndicatorDot(loc73, 255, 255, 0);
            map73 = rc.senseMapInfo(loc73);
            if(map73.isWall()) {
                passability73 = 9999;


            } else if(map73.isDirt()) passability73 = 1;
            else passability73 = 0;
        } else {
            map73 = null;
        }
        
                
        loc74 = rc.getLocation().translate(3, 1);
        if (rc.onTheMap(loc74)) {
            rc.setIndicatorDot(loc74, 255, 255, 0);
            map74 = rc.senseMapInfo(loc74);
            if(map74.isWall()) {
                passability74 = 9999;


            } else if(map74.isDirt()) passability74 = 1;
            else passability74 = 0;
        } else {
            map74 = null;
        }
        
                
        loc75 = rc.getLocation().translate(4, 1);
        if (rc.onTheMap(loc75)) {
            rc.setIndicatorDot(loc75, 255, 255, 0);
            map75 = rc.senseMapInfo(loc75);
            if(map75.isWall()) {
                passability75 = 9999;


            } else if(map75.isDirt()) passability75 = 1;
            else passability75 = 0;
        } else {
            map75 = null;
        }
        
                
        loc84 = rc.getLocation().translate(0, 0);
        if (rc.onTheMap(loc84)) {
            rc.setIndicatorDot(loc84, 255, 255, 0);
            map84 = rc.senseMapInfo(loc84);
            if(map84.isWall()) {
                passability84 = 9999;


            } else if(map84.isDirt()) passability84 = 1;
            else passability84 = 0;
        } else {
            map84 = null;
        }
        
                
        loc85 = rc.getLocation().translate(1, 0);
        if (rc.onTheMap(loc85)) {
            rc.setIndicatorDot(loc85, 255, 255, 0);
            map85 = rc.senseMapInfo(loc85);
            if(map85.isWall()) {
                passability85 = 9999;


            } else if(map85.isDirt()) passability85 = 1;
            else passability85 = 0;
        } else {
            map85 = null;
        }
        
                
        loc86 = rc.getLocation().translate(2, 0);
        if (rc.onTheMap(loc86)) {
            rc.setIndicatorDot(loc86, 255, 255, 0);
            map86 = rc.senseMapInfo(loc86);
            if(map86.isWall()) {
                passability86 = 9999;


            } else if(map86.isDirt()) passability86 = 1;
            else passability86 = 0;
        } else {
            map86 = null;
        }
        
                
        loc87 = rc.getLocation().translate(3, 0);
        if (rc.onTheMap(loc87)) {
            rc.setIndicatorDot(loc87, 255, 255, 0);
            map87 = rc.senseMapInfo(loc87);
            if(map87.isWall()) {
                passability87 = 9999;


            } else if(map87.isDirt()) passability87 = 1;
            else passability87 = 0;
        } else {
            map87 = null;
        }
        
                
        loc88 = rc.getLocation().translate(4, 0);
        if (rc.onTheMap(loc88)) {
            rc.setIndicatorDot(loc88, 255, 255, 0);
            map88 = rc.senseMapInfo(loc88);
            if(map88.isWall()) {
                passability88 = 9999;


            } else if(map88.isDirt()) passability88 = 1;
            else passability88 = 0;
        } else {
            map88 = null;
        }
        
                break;
            
                case Direction.EAST:
                
        loc48 = rc.getLocation().translate(3, 3);
        if (rc.onTheMap(loc48)) {
            rc.setIndicatorDot(loc48, 255, 255, 0);
            map48 = rc.senseMapInfo(loc48);
            if(map48.isWall()) {
                passability48 = 9999;


            } else if(map48.isDirt()) passability48 = 1;
            else passability48 = 0;
        } else {
            map48 = null;
        }
        
                
        loc60 = rc.getLocation().translate(2, 2);
        if (rc.onTheMap(loc60)) {
            rc.setIndicatorDot(loc60, 255, 255, 0);
            map60 = rc.senseMapInfo(loc60);
            if(map60.isWall()) {
                passability60 = 9999;


            } else if(map60.isDirt()) passability60 = 1;
            else passability60 = 0;
        } else {
            map60 = null;
        }
        
                
        loc61 = rc.getLocation().translate(3, 2);
        if (rc.onTheMap(loc61)) {
            rc.setIndicatorDot(loc61, 255, 255, 0);
            map61 = rc.senseMapInfo(loc61);
            if(map61.isWall()) {
                passability61 = 9999;


            } else if(map61.isDirt()) passability61 = 1;
            else passability61 = 0;
        } else {
            map61 = null;
        }
        
                
        loc62 = rc.getLocation().translate(4, 2);
        if (rc.onTheMap(loc62)) {
            rc.setIndicatorDot(loc62, 255, 255, 0);
            map62 = rc.senseMapInfo(loc62);
            if(map62.isWall()) {
                passability62 = 9999;


            } else if(map62.isDirt()) passability62 = 1;
            else passability62 = 0;
        } else {
            map62 = null;
        }
        
                
        loc72 = rc.getLocation().translate(1, 1);
        if (rc.onTheMap(loc72)) {
            rc.setIndicatorDot(loc72, 255, 255, 0);
            map72 = rc.senseMapInfo(loc72);
            if(map72.isWall()) {
                passability72 = 9999;


            } else if(map72.isDirt()) passability72 = 1;
            else passability72 = 0;
        } else {
            map72 = null;
        }
        
                
        loc73 = rc.getLocation().translate(2, 1);
        if (rc.onTheMap(loc73)) {
            rc.setIndicatorDot(loc73, 255, 255, 0);
            map73 = rc.senseMapInfo(loc73);
            if(map73.isWall()) {
                passability73 = 9999;


            } else if(map73.isDirt()) passability73 = 1;
            else passability73 = 0;
        } else {
            map73 = null;
        }
        
                
        loc74 = rc.getLocation().translate(3, 1);
        if (rc.onTheMap(loc74)) {
            rc.setIndicatorDot(loc74, 255, 255, 0);
            map74 = rc.senseMapInfo(loc74);
            if(map74.isWall()) {
                passability74 = 9999;


            } else if(map74.isDirt()) passability74 = 1;
            else passability74 = 0;
        } else {
            map74 = null;
        }
        
                
        loc75 = rc.getLocation().translate(4, 1);
        if (rc.onTheMap(loc75)) {
            rc.setIndicatorDot(loc75, 255, 255, 0);
            map75 = rc.senseMapInfo(loc75);
            if(map75.isWall()) {
                passability75 = 9999;


            } else if(map75.isDirt()) passability75 = 1;
            else passability75 = 0;
        } else {
            map75 = null;
        }
        
                
        loc84 = rc.getLocation().translate(0, 0);
        if (rc.onTheMap(loc84)) {
            rc.setIndicatorDot(loc84, 255, 255, 0);
            map84 = rc.senseMapInfo(loc84);
            if(map84.isWall()) {
                passability84 = 9999;


            } else if(map84.isDirt()) passability84 = 1;
            else passability84 = 0;
        } else {
            map84 = null;
        }
        
                
        loc85 = rc.getLocation().translate(1, 0);
        if (rc.onTheMap(loc85)) {
            rc.setIndicatorDot(loc85, 255, 255, 0);
            map85 = rc.senseMapInfo(loc85);
            if(map85.isWall()) {
                passability85 = 9999;


            } else if(map85.isDirt()) passability85 = 1;
            else passability85 = 0;
        } else {
            map85 = null;
        }
        
                
        loc86 = rc.getLocation().translate(2, 0);
        if (rc.onTheMap(loc86)) {
            rc.setIndicatorDot(loc86, 255, 255, 0);
            map86 = rc.senseMapInfo(loc86);
            if(map86.isWall()) {
                passability86 = 9999;


            } else if(map86.isDirt()) passability86 = 1;
            else passability86 = 0;
        } else {
            map86 = null;
        }
        
                
        loc87 = rc.getLocation().translate(3, 0);
        if (rc.onTheMap(loc87)) {
            rc.setIndicatorDot(loc87, 255, 255, 0);
            map87 = rc.senseMapInfo(loc87);
            if(map87.isWall()) {
                passability87 = 9999;


            } else if(map87.isDirt()) passability87 = 1;
            else passability87 = 0;
        } else {
            map87 = null;
        }
        
                
        loc88 = rc.getLocation().translate(4, 0);
        if (rc.onTheMap(loc88)) {
            rc.setIndicatorDot(loc88, 255, 255, 0);
            map88 = rc.senseMapInfo(loc88);
            if(map88.isWall()) {
                passability88 = 9999;


            } else if(map88.isDirt()) passability88 = 1;
            else passability88 = 0;
        } else {
            map88 = null;
        }
        
                
        loc98 = rc.getLocation().translate(1, -1);
        if (rc.onTheMap(loc98)) {
            rc.setIndicatorDot(loc98, 255, 255, 0);
            map98 = rc.senseMapInfo(loc98);
            if(map98.isWall()) {
                passability98 = 9999;


            } else if(map98.isDirt()) passability98 = 1;
            else passability98 = 0;
        } else {
            map98 = null;
        }
        
                
        loc99 = rc.getLocation().translate(2, -1);
        if (rc.onTheMap(loc99)) {
            rc.setIndicatorDot(loc99, 255, 255, 0);
            map99 = rc.senseMapInfo(loc99);
            if(map99.isWall()) {
                passability99 = 9999;


            } else if(map99.isDirt()) passability99 = 1;
            else passability99 = 0;
        } else {
            map99 = null;
        }
        
                
        loc100 = rc.getLocation().translate(3, -1);
        if (rc.onTheMap(loc100)) {
            rc.setIndicatorDot(loc100, 255, 255, 0);
            map100 = rc.senseMapInfo(loc100);
            if(map100.isWall()) {
                passability100 = 9999;


            } else if(map100.isDirt()) passability100 = 1;
            else passability100 = 0;
        } else {
            map100 = null;
        }
        
                
        loc101 = rc.getLocation().translate(4, -1);
        if (rc.onTheMap(loc101)) {
            rc.setIndicatorDot(loc101, 255, 255, 0);
            map101 = rc.senseMapInfo(loc101);
            if(map101.isWall()) {
                passability101 = 9999;


            } else if(map101.isDirt()) passability101 = 1;
            else passability101 = 0;
        } else {
            map101 = null;
        }
        
                
        loc112 = rc.getLocation().translate(2, -2);
        if (rc.onTheMap(loc112)) {
            rc.setIndicatorDot(loc112, 255, 255, 0);
            map112 = rc.senseMapInfo(loc112);
            if(map112.isWall()) {
                passability112 = 9999;


            } else if(map112.isDirt()) passability112 = 1;
            else passability112 = 0;
        } else {
            map112 = null;
        }
        
                
        loc113 = rc.getLocation().translate(3, -2);
        if (rc.onTheMap(loc113)) {
            rc.setIndicatorDot(loc113, 255, 255, 0);
            map113 = rc.senseMapInfo(loc113);
            if(map113.isWall()) {
                passability113 = 9999;


            } else if(map113.isDirt()) passability113 = 1;
            else passability113 = 0;
        } else {
            map113 = null;
        }
        
                
        loc114 = rc.getLocation().translate(4, -2);
        if (rc.onTheMap(loc114)) {
            rc.setIndicatorDot(loc114, 255, 255, 0);
            map114 = rc.senseMapInfo(loc114);
            if(map114.isWall()) {
                passability114 = 9999;


            } else if(map114.isDirt()) passability114 = 1;
            else passability114 = 0;
        } else {
            map114 = null;
        }
        
                
        loc126 = rc.getLocation().translate(3, -3);
        if (rc.onTheMap(loc126)) {
            rc.setIndicatorDot(loc126, 255, 255, 0);
            map126 = rc.senseMapInfo(loc126);
            if(map126.isWall()) {
                passability126 = 9999;


            } else if(map126.isDirt()) passability126 = 1;
            else passability126 = 0;
        } else {
            map126 = null;
        }
        
                break;
            
                case Direction.SOUTHEAST:
                
        loc84 = rc.getLocation().translate(0, 0);
        if (rc.onTheMap(loc84)) {
            rc.setIndicatorDot(loc84, 255, 255, 0);
            map84 = rc.senseMapInfo(loc84);
            if(map84.isWall()) {
                passability84 = 9999;


            } else if(map84.isDirt()) passability84 = 1;
            else passability84 = 0;
        } else {
            map84 = null;
        }
        
                
        loc85 = rc.getLocation().translate(1, 0);
        if (rc.onTheMap(loc85)) {
            rc.setIndicatorDot(loc85, 255, 255, 0);
            map85 = rc.senseMapInfo(loc85);
            if(map85.isWall()) {
                passability85 = 9999;


            } else if(map85.isDirt()) passability85 = 1;
            else passability85 = 0;
        } else {
            map85 = null;
        }
        
                
        loc86 = rc.getLocation().translate(2, 0);
        if (rc.onTheMap(loc86)) {
            rc.setIndicatorDot(loc86, 255, 255, 0);
            map86 = rc.senseMapInfo(loc86);
            if(map86.isWall()) {
                passability86 = 9999;


            } else if(map86.isDirt()) passability86 = 1;
            else passability86 = 0;
        } else {
            map86 = null;
        }
        
                
        loc87 = rc.getLocation().translate(3, 0);
        if (rc.onTheMap(loc87)) {
            rc.setIndicatorDot(loc87, 255, 255, 0);
            map87 = rc.senseMapInfo(loc87);
            if(map87.isWall()) {
                passability87 = 9999;


            } else if(map87.isDirt()) passability87 = 1;
            else passability87 = 0;
        } else {
            map87 = null;
        }
        
                
        loc88 = rc.getLocation().translate(4, 0);
        if (rc.onTheMap(loc88)) {
            rc.setIndicatorDot(loc88, 255, 255, 0);
            map88 = rc.senseMapInfo(loc88);
            if(map88.isWall()) {
                passability88 = 9999;


            } else if(map88.isDirt()) passability88 = 1;
            else passability88 = 0;
        } else {
            map88 = null;
        }
        
                
        loc97 = rc.getLocation().translate(0, -1);
        if (rc.onTheMap(loc97)) {
            rc.setIndicatorDot(loc97, 255, 255, 0);
            map97 = rc.senseMapInfo(loc97);
            if(map97.isWall()) {
                passability97 = 9999;


            } else if(map97.isDirt()) passability97 = 1;
            else passability97 = 0;
        } else {
            map97 = null;
        }
        
                
        loc98 = rc.getLocation().translate(1, -1);
        if (rc.onTheMap(loc98)) {
            rc.setIndicatorDot(loc98, 255, 255, 0);
            map98 = rc.senseMapInfo(loc98);
            if(map98.isWall()) {
                passability98 = 9999;


            } else if(map98.isDirt()) passability98 = 1;
            else passability98 = 0;
        } else {
            map98 = null;
        }
        
                
        loc99 = rc.getLocation().translate(2, -1);
        if (rc.onTheMap(loc99)) {
            rc.setIndicatorDot(loc99, 255, 255, 0);
            map99 = rc.senseMapInfo(loc99);
            if(map99.isWall()) {
                passability99 = 9999;


            } else if(map99.isDirt()) passability99 = 1;
            else passability99 = 0;
        } else {
            map99 = null;
        }
        
                
        loc100 = rc.getLocation().translate(3, -1);
        if (rc.onTheMap(loc100)) {
            rc.setIndicatorDot(loc100, 255, 255, 0);
            map100 = rc.senseMapInfo(loc100);
            if(map100.isWall()) {
                passability100 = 9999;


            } else if(map100.isDirt()) passability100 = 1;
            else passability100 = 0;
        } else {
            map100 = null;
        }
        
                
        loc101 = rc.getLocation().translate(4, -1);
        if (rc.onTheMap(loc101)) {
            rc.setIndicatorDot(loc101, 255, 255, 0);
            map101 = rc.senseMapInfo(loc101);
            if(map101.isWall()) {
                passability101 = 9999;


            } else if(map101.isDirt()) passability101 = 1;
            else passability101 = 0;
        } else {
            map101 = null;
        }
        
                
        loc110 = rc.getLocation().translate(0, -2);
        if (rc.onTheMap(loc110)) {
            rc.setIndicatorDot(loc110, 255, 255, 0);
            map110 = rc.senseMapInfo(loc110);
            if(map110.isWall()) {
                passability110 = 9999;


            } else if(map110.isDirt()) passability110 = 1;
            else passability110 = 0;
        } else {
            map110 = null;
        }
        
                
        loc111 = rc.getLocation().translate(1, -2);
        if (rc.onTheMap(loc111)) {
            rc.setIndicatorDot(loc111, 255, 255, 0);
            map111 = rc.senseMapInfo(loc111);
            if(map111.isWall()) {
                passability111 = 9999;


            } else if(map111.isDirt()) passability111 = 1;
            else passability111 = 0;
        } else {
            map111 = null;
        }
        
                
        loc112 = rc.getLocation().translate(2, -2);
        if (rc.onTheMap(loc112)) {
            rc.setIndicatorDot(loc112, 255, 255, 0);
            map112 = rc.senseMapInfo(loc112);
            if(map112.isWall()) {
                passability112 = 9999;


            } else if(map112.isDirt()) passability112 = 1;
            else passability112 = 0;
        } else {
            map112 = null;
        }
        
                
        loc113 = rc.getLocation().translate(3, -2);
        if (rc.onTheMap(loc113)) {
            rc.setIndicatorDot(loc113, 255, 255, 0);
            map113 = rc.senseMapInfo(loc113);
            if(map113.isWall()) {
                passability113 = 9999;


            } else if(map113.isDirt()) passability113 = 1;
            else passability113 = 0;
        } else {
            map113 = null;
        }
        
                
        loc114 = rc.getLocation().translate(4, -2);
        if (rc.onTheMap(loc114)) {
            rc.setIndicatorDot(loc114, 255, 255, 0);
            map114 = rc.senseMapInfo(loc114);
            if(map114.isWall()) {
                passability114 = 9999;


            } else if(map114.isDirt()) passability114 = 1;
            else passability114 = 0;
        } else {
            map114 = null;
        }
        
                
        loc123 = rc.getLocation().translate(0, -3);
        if (rc.onTheMap(loc123)) {
            rc.setIndicatorDot(loc123, 255, 255, 0);
            map123 = rc.senseMapInfo(loc123);
            if(map123.isWall()) {
                passability123 = 9999;


            } else if(map123.isDirt()) passability123 = 1;
            else passability123 = 0;
        } else {
            map123 = null;
        }
        
                
        loc124 = rc.getLocation().translate(1, -3);
        if (rc.onTheMap(loc124)) {
            rc.setIndicatorDot(loc124, 255, 255, 0);
            map124 = rc.senseMapInfo(loc124);
            if(map124.isWall()) {
                passability124 = 9999;


            } else if(map124.isDirt()) passability124 = 1;
            else passability124 = 0;
        } else {
            map124 = null;
        }
        
                
        loc125 = rc.getLocation().translate(2, -3);
        if (rc.onTheMap(loc125)) {
            rc.setIndicatorDot(loc125, 255, 255, 0);
            map125 = rc.senseMapInfo(loc125);
            if(map125.isWall()) {
                passability125 = 9999;


            } else if(map125.isDirt()) passability125 = 1;
            else passability125 = 0;
        } else {
            map125 = null;
        }
        
                
        loc126 = rc.getLocation().translate(3, -3);
        if (rc.onTheMap(loc126)) {
            rc.setIndicatorDot(loc126, 255, 255, 0);
            map126 = rc.senseMapInfo(loc126);
            if(map126.isWall()) {
                passability126 = 9999;


            } else if(map126.isDirt()) passability126 = 1;
            else passability126 = 0;
        } else {
            map126 = null;
        }
        
                
        loc136 = rc.getLocation().translate(0, -4);
        if (rc.onTheMap(loc136)) {
            rc.setIndicatorDot(loc136, 255, 255, 0);
            map136 = rc.senseMapInfo(loc136);
            if(map136.isWall()) {
                passability136 = 9999;


            } else if(map136.isDirt()) passability136 = 1;
            else passability136 = 0;
        } else {
            map136 = null;
        }
        
                
        loc137 = rc.getLocation().translate(1, -4);
        if (rc.onTheMap(loc137)) {
            rc.setIndicatorDot(loc137, 255, 255, 0);
            map137 = rc.senseMapInfo(loc137);
            if(map137.isWall()) {
                passability137 = 9999;


            } else if(map137.isDirt()) passability137 = 1;
            else passability137 = 0;
        } else {
            map137 = null;
        }
        
                
        loc138 = rc.getLocation().translate(2, -4);
        if (rc.onTheMap(loc138)) {
            rc.setIndicatorDot(loc138, 255, 255, 0);
            map138 = rc.senseMapInfo(loc138);
            if(map138.isWall()) {
                passability138 = 9999;


            } else if(map138.isDirt()) passability138 = 1;
            else passability138 = 0;
        } else {
            map138 = null;
        }
        
                break;
            
                case Direction.SOUTH:
                
        loc96 = rc.getLocation().translate(-1, -1);
        if (rc.onTheMap(loc96)) {
            rc.setIndicatorDot(loc96, 255, 255, 0);
            map96 = rc.senseMapInfo(loc96);
            if(map96.isWall()) {
                passability96 = 9999;


            } else if(map96.isDirt()) passability96 = 1;
            else passability96 = 0;
        } else {
            map96 = null;
        }
        
                
        loc97 = rc.getLocation().translate(0, -1);
        if (rc.onTheMap(loc97)) {
            rc.setIndicatorDot(loc97, 255, 255, 0);
            map97 = rc.senseMapInfo(loc97);
            if(map97.isWall()) {
                passability97 = 9999;


            } else if(map97.isDirt()) passability97 = 1;
            else passability97 = 0;
        } else {
            map97 = null;
        }
        
                
        loc98 = rc.getLocation().translate(1, -1);
        if (rc.onTheMap(loc98)) {
            rc.setIndicatorDot(loc98, 255, 255, 0);
            map98 = rc.senseMapInfo(loc98);
            if(map98.isWall()) {
                passability98 = 9999;


            } else if(map98.isDirt()) passability98 = 1;
            else passability98 = 0;
        } else {
            map98 = null;
        }
        
                
        loc108 = rc.getLocation().translate(-2, -2);
        if (rc.onTheMap(loc108)) {
            rc.setIndicatorDot(loc108, 255, 255, 0);
            map108 = rc.senseMapInfo(loc108);
            if(map108.isWall()) {
                passability108 = 9999;


            } else if(map108.isDirt()) passability108 = 1;
            else passability108 = 0;
        } else {
            map108 = null;
        }
        
                
        loc109 = rc.getLocation().translate(-1, -2);
        if (rc.onTheMap(loc109)) {
            rc.setIndicatorDot(loc109, 255, 255, 0);
            map109 = rc.senseMapInfo(loc109);
            if(map109.isWall()) {
                passability109 = 9999;


            } else if(map109.isDirt()) passability109 = 1;
            else passability109 = 0;
        } else {
            map109 = null;
        }
        
                
        loc110 = rc.getLocation().translate(0, -2);
        if (rc.onTheMap(loc110)) {
            rc.setIndicatorDot(loc110, 255, 255, 0);
            map110 = rc.senseMapInfo(loc110);
            if(map110.isWall()) {
                passability110 = 9999;


            } else if(map110.isDirt()) passability110 = 1;
            else passability110 = 0;
        } else {
            map110 = null;
        }
        
                
        loc111 = rc.getLocation().translate(1, -2);
        if (rc.onTheMap(loc111)) {
            rc.setIndicatorDot(loc111, 255, 255, 0);
            map111 = rc.senseMapInfo(loc111);
            if(map111.isWall()) {
                passability111 = 9999;


            } else if(map111.isDirt()) passability111 = 1;
            else passability111 = 0;
        } else {
            map111 = null;
        }
        
                
        loc112 = rc.getLocation().translate(2, -2);
        if (rc.onTheMap(loc112)) {
            rc.setIndicatorDot(loc112, 255, 255, 0);
            map112 = rc.senseMapInfo(loc112);
            if(map112.isWall()) {
                passability112 = 9999;


            } else if(map112.isDirt()) passability112 = 1;
            else passability112 = 0;
        } else {
            map112 = null;
        }
        
                
        loc120 = rc.getLocation().translate(-3, -3);
        if (rc.onTheMap(loc120)) {
            rc.setIndicatorDot(loc120, 255, 255, 0);
            map120 = rc.senseMapInfo(loc120);
            if(map120.isWall()) {
                passability120 = 9999;


            } else if(map120.isDirt()) passability120 = 1;
            else passability120 = 0;
        } else {
            map120 = null;
        }
        
                
        loc121 = rc.getLocation().translate(-2, -3);
        if (rc.onTheMap(loc121)) {
            rc.setIndicatorDot(loc121, 255, 255, 0);
            map121 = rc.senseMapInfo(loc121);
            if(map121.isWall()) {
                passability121 = 9999;


            } else if(map121.isDirt()) passability121 = 1;
            else passability121 = 0;
        } else {
            map121 = null;
        }
        
                
        loc122 = rc.getLocation().translate(-1, -3);
        if (rc.onTheMap(loc122)) {
            rc.setIndicatorDot(loc122, 255, 255, 0);
            map122 = rc.senseMapInfo(loc122);
            if(map122.isWall()) {
                passability122 = 9999;


            } else if(map122.isDirt()) passability122 = 1;
            else passability122 = 0;
        } else {
            map122 = null;
        }
        
                
        loc123 = rc.getLocation().translate(0, -3);
        if (rc.onTheMap(loc123)) {
            rc.setIndicatorDot(loc123, 255, 255, 0);
            map123 = rc.senseMapInfo(loc123);
            if(map123.isWall()) {
                passability123 = 9999;


            } else if(map123.isDirt()) passability123 = 1;
            else passability123 = 0;
        } else {
            map123 = null;
        }
        
                
        loc124 = rc.getLocation().translate(1, -3);
        if (rc.onTheMap(loc124)) {
            rc.setIndicatorDot(loc124, 255, 255, 0);
            map124 = rc.senseMapInfo(loc124);
            if(map124.isWall()) {
                passability124 = 9999;


            } else if(map124.isDirt()) passability124 = 1;
            else passability124 = 0;
        } else {
            map124 = null;
        }
        
                
        loc125 = rc.getLocation().translate(2, -3);
        if (rc.onTheMap(loc125)) {
            rc.setIndicatorDot(loc125, 255, 255, 0);
            map125 = rc.senseMapInfo(loc125);
            if(map125.isWall()) {
                passability125 = 9999;


            } else if(map125.isDirt()) passability125 = 1;
            else passability125 = 0;
        } else {
            map125 = null;
        }
        
                
        loc126 = rc.getLocation().translate(3, -3);
        if (rc.onTheMap(loc126)) {
            rc.setIndicatorDot(loc126, 255, 255, 0);
            map126 = rc.senseMapInfo(loc126);
            if(map126.isWall()) {
                passability126 = 9999;


            } else if(map126.isDirt()) passability126 = 1;
            else passability126 = 0;
        } else {
            map126 = null;
        }
        
                
        loc134 = rc.getLocation().translate(-2, -4);
        if (rc.onTheMap(loc134)) {
            rc.setIndicatorDot(loc134, 255, 255, 0);
            map134 = rc.senseMapInfo(loc134);
            if(map134.isWall()) {
                passability134 = 9999;


            } else if(map134.isDirt()) passability134 = 1;
            else passability134 = 0;
        } else {
            map134 = null;
        }
        
                
        loc135 = rc.getLocation().translate(-1, -4);
        if (rc.onTheMap(loc135)) {
            rc.setIndicatorDot(loc135, 255, 255, 0);
            map135 = rc.senseMapInfo(loc135);
            if(map135.isWall()) {
                passability135 = 9999;


            } else if(map135.isDirt()) passability135 = 1;
            else passability135 = 0;
        } else {
            map135 = null;
        }
        
                
        loc136 = rc.getLocation().translate(0, -4);
        if (rc.onTheMap(loc136)) {
            rc.setIndicatorDot(loc136, 255, 255, 0);
            map136 = rc.senseMapInfo(loc136);
            if(map136.isWall()) {
                passability136 = 9999;


            } else if(map136.isDirt()) passability136 = 1;
            else passability136 = 0;
        } else {
            map136 = null;
        }
        
                
        loc137 = rc.getLocation().translate(1, -4);
        if (rc.onTheMap(loc137)) {
            rc.setIndicatorDot(loc137, 255, 255, 0);
            map137 = rc.senseMapInfo(loc137);
            if(map137.isWall()) {
                passability137 = 9999;


            } else if(map137.isDirt()) passability137 = 1;
            else passability137 = 0;
        } else {
            map137 = null;
        }
        
                
        loc138 = rc.getLocation().translate(2, -4);
        if (rc.onTheMap(loc138)) {
            rc.setIndicatorDot(loc138, 255, 255, 0);
            map138 = rc.senseMapInfo(loc138);
            if(map138.isWall()) {
                passability138 = 9999;


            } else if(map138.isDirt()) passability138 = 1;
            else passability138 = 0;
        } else {
            map138 = null;
        }
        
                break;
            
                case Direction.SOUTHWEST:
                
        loc80 = rc.getLocation().translate(-4, 0);
        if (rc.onTheMap(loc80)) {
            rc.setIndicatorDot(loc80, 255, 255, 0);
            map80 = rc.senseMapInfo(loc80);
            if(map80.isWall()) {
                passability80 = 9999;


            } else if(map80.isDirt()) passability80 = 1;
            else passability80 = 0;
        } else {
            map80 = null;
        }
        
                
        loc81 = rc.getLocation().translate(-3, 0);
        if (rc.onTheMap(loc81)) {
            rc.setIndicatorDot(loc81, 255, 255, 0);
            map81 = rc.senseMapInfo(loc81);
            if(map81.isWall()) {
                passability81 = 9999;


            } else if(map81.isDirt()) passability81 = 1;
            else passability81 = 0;
        } else {
            map81 = null;
        }
        
                
        loc82 = rc.getLocation().translate(-2, 0);
        if (rc.onTheMap(loc82)) {
            rc.setIndicatorDot(loc82, 255, 255, 0);
            map82 = rc.senseMapInfo(loc82);
            if(map82.isWall()) {
                passability82 = 9999;


            } else if(map82.isDirt()) passability82 = 1;
            else passability82 = 0;
        } else {
            map82 = null;
        }
        
                
        loc83 = rc.getLocation().translate(-1, 0);
        if (rc.onTheMap(loc83)) {
            rc.setIndicatorDot(loc83, 255, 255, 0);
            map83 = rc.senseMapInfo(loc83);
            if(map83.isWall()) {
                passability83 = 9999;


            } else if(map83.isDirt()) passability83 = 1;
            else passability83 = 0;
        } else {
            map83 = null;
        }
        
                
        loc93 = rc.getLocation().translate(-4, -1);
        if (rc.onTheMap(loc93)) {
            rc.setIndicatorDot(loc93, 255, 255, 0);
            map93 = rc.senseMapInfo(loc93);
            if(map93.isWall()) {
                passability93 = 9999;


            } else if(map93.isDirt()) passability93 = 1;
            else passability93 = 0;
        } else {
            map93 = null;
        }
        
                
        loc94 = rc.getLocation().translate(-3, -1);
        if (rc.onTheMap(loc94)) {
            rc.setIndicatorDot(loc94, 255, 255, 0);
            map94 = rc.senseMapInfo(loc94);
            if(map94.isWall()) {
                passability94 = 9999;


            } else if(map94.isDirt()) passability94 = 1;
            else passability94 = 0;
        } else {
            map94 = null;
        }
        
                
        loc95 = rc.getLocation().translate(-2, -1);
        if (rc.onTheMap(loc95)) {
            rc.setIndicatorDot(loc95, 255, 255, 0);
            map95 = rc.senseMapInfo(loc95);
            if(map95.isWall()) {
                passability95 = 9999;


            } else if(map95.isDirt()) passability95 = 1;
            else passability95 = 0;
        } else {
            map95 = null;
        }
        
                
        loc96 = rc.getLocation().translate(-1, -1);
        if (rc.onTheMap(loc96)) {
            rc.setIndicatorDot(loc96, 255, 255, 0);
            map96 = rc.senseMapInfo(loc96);
            if(map96.isWall()) {
                passability96 = 9999;


            } else if(map96.isDirt()) passability96 = 1;
            else passability96 = 0;
        } else {
            map96 = null;
        }
        
                
        loc97 = rc.getLocation().translate(0, -1);
        if (rc.onTheMap(loc97)) {
            rc.setIndicatorDot(loc97, 255, 255, 0);
            map97 = rc.senseMapInfo(loc97);
            if(map97.isWall()) {
                passability97 = 9999;


            } else if(map97.isDirt()) passability97 = 1;
            else passability97 = 0;
        } else {
            map97 = null;
        }
        
                
        loc106 = rc.getLocation().translate(-4, -2);
        if (rc.onTheMap(loc106)) {
            rc.setIndicatorDot(loc106, 255, 255, 0);
            map106 = rc.senseMapInfo(loc106);
            if(map106.isWall()) {
                passability106 = 9999;


            } else if(map106.isDirt()) passability106 = 1;
            else passability106 = 0;
        } else {
            map106 = null;
        }
        
                
        loc107 = rc.getLocation().translate(-3, -2);
        if (rc.onTheMap(loc107)) {
            rc.setIndicatorDot(loc107, 255, 255, 0);
            map107 = rc.senseMapInfo(loc107);
            if(map107.isWall()) {
                passability107 = 9999;


            } else if(map107.isDirt()) passability107 = 1;
            else passability107 = 0;
        } else {
            map107 = null;
        }
        
                
        loc108 = rc.getLocation().translate(-2, -2);
        if (rc.onTheMap(loc108)) {
            rc.setIndicatorDot(loc108, 255, 255, 0);
            map108 = rc.senseMapInfo(loc108);
            if(map108.isWall()) {
                passability108 = 9999;


            } else if(map108.isDirt()) passability108 = 1;
            else passability108 = 0;
        } else {
            map108 = null;
        }
        
                
        loc109 = rc.getLocation().translate(-1, -2);
        if (rc.onTheMap(loc109)) {
            rc.setIndicatorDot(loc109, 255, 255, 0);
            map109 = rc.senseMapInfo(loc109);
            if(map109.isWall()) {
                passability109 = 9999;


            } else if(map109.isDirt()) passability109 = 1;
            else passability109 = 0;
        } else {
            map109 = null;
        }
        
                
        loc110 = rc.getLocation().translate(0, -2);
        if (rc.onTheMap(loc110)) {
            rc.setIndicatorDot(loc110, 255, 255, 0);
            map110 = rc.senseMapInfo(loc110);
            if(map110.isWall()) {
                passability110 = 9999;


            } else if(map110.isDirt()) passability110 = 1;
            else passability110 = 0;
        } else {
            map110 = null;
        }
        
                
        loc120 = rc.getLocation().translate(-3, -3);
        if (rc.onTheMap(loc120)) {
            rc.setIndicatorDot(loc120, 255, 255, 0);
            map120 = rc.senseMapInfo(loc120);
            if(map120.isWall()) {
                passability120 = 9999;


            } else if(map120.isDirt()) passability120 = 1;
            else passability120 = 0;
        } else {
            map120 = null;
        }
        
                
        loc121 = rc.getLocation().translate(-2, -3);
        if (rc.onTheMap(loc121)) {
            rc.setIndicatorDot(loc121, 255, 255, 0);
            map121 = rc.senseMapInfo(loc121);
            if(map121.isWall()) {
                passability121 = 9999;


            } else if(map121.isDirt()) passability121 = 1;
            else passability121 = 0;
        } else {
            map121 = null;
        }
        
                
        loc122 = rc.getLocation().translate(-1, -3);
        if (rc.onTheMap(loc122)) {
            rc.setIndicatorDot(loc122, 255, 255, 0);
            map122 = rc.senseMapInfo(loc122);
            if(map122.isWall()) {
                passability122 = 9999;


            } else if(map122.isDirt()) passability122 = 1;
            else passability122 = 0;
        } else {
            map122 = null;
        }
        
                
        loc123 = rc.getLocation().translate(0, -3);
        if (rc.onTheMap(loc123)) {
            rc.setIndicatorDot(loc123, 255, 255, 0);
            map123 = rc.senseMapInfo(loc123);
            if(map123.isWall()) {
                passability123 = 9999;


            } else if(map123.isDirt()) passability123 = 1;
            else passability123 = 0;
        } else {
            map123 = null;
        }
        
                
        loc134 = rc.getLocation().translate(-2, -4);
        if (rc.onTheMap(loc134)) {
            rc.setIndicatorDot(loc134, 255, 255, 0);
            map134 = rc.senseMapInfo(loc134);
            if(map134.isWall()) {
                passability134 = 9999;


            } else if(map134.isDirt()) passability134 = 1;
            else passability134 = 0;
        } else {
            map134 = null;
        }
        
                
        loc135 = rc.getLocation().translate(-1, -4);
        if (rc.onTheMap(loc135)) {
            rc.setIndicatorDot(loc135, 255, 255, 0);
            map135 = rc.senseMapInfo(loc135);
            if(map135.isWall()) {
                passability135 = 9999;


            } else if(map135.isDirt()) passability135 = 1;
            else passability135 = 0;
        } else {
            map135 = null;
        }
        
                
        loc136 = rc.getLocation().translate(0, -4);
        if (rc.onTheMap(loc136)) {
            rc.setIndicatorDot(loc136, 255, 255, 0);
            map136 = rc.senseMapInfo(loc136);
            if(map136.isWall()) {
                passability136 = 9999;


            } else if(map136.isDirt()) passability136 = 1;
            else passability136 = 0;
        } else {
            map136 = null;
        }
        
                break;
            
                case Direction.WEST:
                
        loc42 = rc.getLocation().translate(-3, 3);
        if (rc.onTheMap(loc42)) {
            rc.setIndicatorDot(loc42, 255, 255, 0);
            map42 = rc.senseMapInfo(loc42);
            if(map42.isWall()) {
                passability42 = 9999;


            } else if(map42.isDirt()) passability42 = 1;
            else passability42 = 0;
        } else {
            map42 = null;
        }
        
                
        loc54 = rc.getLocation().translate(-4, 2);
        if (rc.onTheMap(loc54)) {
            rc.setIndicatorDot(loc54, 255, 255, 0);
            map54 = rc.senseMapInfo(loc54);
            if(map54.isWall()) {
                passability54 = 9999;


            } else if(map54.isDirt()) passability54 = 1;
            else passability54 = 0;
        } else {
            map54 = null;
        }
        
                
        loc55 = rc.getLocation().translate(-3, 2);
        if (rc.onTheMap(loc55)) {
            rc.setIndicatorDot(loc55, 255, 255, 0);
            map55 = rc.senseMapInfo(loc55);
            if(map55.isWall()) {
                passability55 = 9999;


            } else if(map55.isDirt()) passability55 = 1;
            else passability55 = 0;
        } else {
            map55 = null;
        }
        
                
        loc56 = rc.getLocation().translate(-2, 2);
        if (rc.onTheMap(loc56)) {
            rc.setIndicatorDot(loc56, 255, 255, 0);
            map56 = rc.senseMapInfo(loc56);
            if(map56.isWall()) {
                passability56 = 9999;


            } else if(map56.isDirt()) passability56 = 1;
            else passability56 = 0;
        } else {
            map56 = null;
        }
        
                
        loc67 = rc.getLocation().translate(-4, 1);
        if (rc.onTheMap(loc67)) {
            rc.setIndicatorDot(loc67, 255, 255, 0);
            map67 = rc.senseMapInfo(loc67);
            if(map67.isWall()) {
                passability67 = 9999;


            } else if(map67.isDirt()) passability67 = 1;
            else passability67 = 0;
        } else {
            map67 = null;
        }
        
                
        loc68 = rc.getLocation().translate(-3, 1);
        if (rc.onTheMap(loc68)) {
            rc.setIndicatorDot(loc68, 255, 255, 0);
            map68 = rc.senseMapInfo(loc68);
            if(map68.isWall()) {
                passability68 = 9999;


            } else if(map68.isDirt()) passability68 = 1;
            else passability68 = 0;
        } else {
            map68 = null;
        }
        
                
        loc69 = rc.getLocation().translate(-2, 1);
        if (rc.onTheMap(loc69)) {
            rc.setIndicatorDot(loc69, 255, 255, 0);
            map69 = rc.senseMapInfo(loc69);
            if(map69.isWall()) {
                passability69 = 9999;


            } else if(map69.isDirt()) passability69 = 1;
            else passability69 = 0;
        } else {
            map69 = null;
        }
        
                
        loc70 = rc.getLocation().translate(-1, 1);
        if (rc.onTheMap(loc70)) {
            rc.setIndicatorDot(loc70, 255, 255, 0);
            map70 = rc.senseMapInfo(loc70);
            if(map70.isWall()) {
                passability70 = 9999;


            } else if(map70.isDirt()) passability70 = 1;
            else passability70 = 0;
        } else {
            map70 = null;
        }
        
                
        loc80 = rc.getLocation().translate(-4, 0);
        if (rc.onTheMap(loc80)) {
            rc.setIndicatorDot(loc80, 255, 255, 0);
            map80 = rc.senseMapInfo(loc80);
            if(map80.isWall()) {
                passability80 = 9999;


            } else if(map80.isDirt()) passability80 = 1;
            else passability80 = 0;
        } else {
            map80 = null;
        }
        
                
        loc81 = rc.getLocation().translate(-3, 0);
        if (rc.onTheMap(loc81)) {
            rc.setIndicatorDot(loc81, 255, 255, 0);
            map81 = rc.senseMapInfo(loc81);
            if(map81.isWall()) {
                passability81 = 9999;


            } else if(map81.isDirt()) passability81 = 1;
            else passability81 = 0;
        } else {
            map81 = null;
        }
        
                
        loc82 = rc.getLocation().translate(-2, 0);
        if (rc.onTheMap(loc82)) {
            rc.setIndicatorDot(loc82, 255, 255, 0);
            map82 = rc.senseMapInfo(loc82);
            if(map82.isWall()) {
                passability82 = 9999;


            } else if(map82.isDirt()) passability82 = 1;
            else passability82 = 0;
        } else {
            map82 = null;
        }
        
                
        loc83 = rc.getLocation().translate(-1, 0);
        if (rc.onTheMap(loc83)) {
            rc.setIndicatorDot(loc83, 255, 255, 0);
            map83 = rc.senseMapInfo(loc83);
            if(map83.isWall()) {
                passability83 = 9999;


            } else if(map83.isDirt()) passability83 = 1;
            else passability83 = 0;
        } else {
            map83 = null;
        }
        
                
        loc93 = rc.getLocation().translate(-4, -1);
        if (rc.onTheMap(loc93)) {
            rc.setIndicatorDot(loc93, 255, 255, 0);
            map93 = rc.senseMapInfo(loc93);
            if(map93.isWall()) {
                passability93 = 9999;


            } else if(map93.isDirt()) passability93 = 1;
            else passability93 = 0;
        } else {
            map93 = null;
        }
        
                
        loc94 = rc.getLocation().translate(-3, -1);
        if (rc.onTheMap(loc94)) {
            rc.setIndicatorDot(loc94, 255, 255, 0);
            map94 = rc.senseMapInfo(loc94);
            if(map94.isWall()) {
                passability94 = 9999;


            } else if(map94.isDirt()) passability94 = 1;
            else passability94 = 0;
        } else {
            map94 = null;
        }
        
                
        loc95 = rc.getLocation().translate(-2, -1);
        if (rc.onTheMap(loc95)) {
            rc.setIndicatorDot(loc95, 255, 255, 0);
            map95 = rc.senseMapInfo(loc95);
            if(map95.isWall()) {
                passability95 = 9999;


            } else if(map95.isDirt()) passability95 = 1;
            else passability95 = 0;
        } else {
            map95 = null;
        }
        
                
        loc96 = rc.getLocation().translate(-1, -1);
        if (rc.onTheMap(loc96)) {
            rc.setIndicatorDot(loc96, 255, 255, 0);
            map96 = rc.senseMapInfo(loc96);
            if(map96.isWall()) {
                passability96 = 9999;


            } else if(map96.isDirt()) passability96 = 1;
            else passability96 = 0;
        } else {
            map96 = null;
        }
        
                
        loc106 = rc.getLocation().translate(-4, -2);
        if (rc.onTheMap(loc106)) {
            rc.setIndicatorDot(loc106, 255, 255, 0);
            map106 = rc.senseMapInfo(loc106);
            if(map106.isWall()) {
                passability106 = 9999;


            } else if(map106.isDirt()) passability106 = 1;
            else passability106 = 0;
        } else {
            map106 = null;
        }
        
                
        loc107 = rc.getLocation().translate(-3, -2);
        if (rc.onTheMap(loc107)) {
            rc.setIndicatorDot(loc107, 255, 255, 0);
            map107 = rc.senseMapInfo(loc107);
            if(map107.isWall()) {
                passability107 = 9999;


            } else if(map107.isDirt()) passability107 = 1;
            else passability107 = 0;
        } else {
            map107 = null;
        }
        
                
        loc108 = rc.getLocation().translate(-2, -2);
        if (rc.onTheMap(loc108)) {
            rc.setIndicatorDot(loc108, 255, 255, 0);
            map108 = rc.senseMapInfo(loc108);
            if(map108.isWall()) {
                passability108 = 9999;


            } else if(map108.isDirt()) passability108 = 1;
            else passability108 = 0;
        } else {
            map108 = null;
        }
        
                
        loc120 = rc.getLocation().translate(-3, -3);
        if (rc.onTheMap(loc120)) {
            rc.setIndicatorDot(loc120, 255, 255, 0);
            map120 = rc.senseMapInfo(loc120);
            if(map120.isWall()) {
                passability120 = 9999;


            } else if(map120.isDirt()) passability120 = 1;
            else passability120 = 0;
        } else {
            map120 = null;
        }
        
                break;
            
                case Direction.NORTHWEST:
                
        loc30 = rc.getLocation().translate(-2, 4);
        if (rc.onTheMap(loc30)) {
            rc.setIndicatorDot(loc30, 255, 255, 0);
            map30 = rc.senseMapInfo(loc30);
            if(map30.isWall()) {
                passability30 = 9999;


            } else if(map30.isDirt()) passability30 = 1;
            else passability30 = 0;
        } else {
            map30 = null;
        }
        
                
        loc31 = rc.getLocation().translate(-1, 4);
        if (rc.onTheMap(loc31)) {
            rc.setIndicatorDot(loc31, 255, 255, 0);
            map31 = rc.senseMapInfo(loc31);
            if(map31.isWall()) {
                passability31 = 9999;


            } else if(map31.isDirt()) passability31 = 1;
            else passability31 = 0;
        } else {
            map31 = null;
        }
        
                
        loc32 = rc.getLocation().translate(0, 4);
        if (rc.onTheMap(loc32)) {
            rc.setIndicatorDot(loc32, 255, 255, 0);
            map32 = rc.senseMapInfo(loc32);
            if(map32.isWall()) {
                passability32 = 9999;


            } else if(map32.isDirt()) passability32 = 1;
            else passability32 = 0;
        } else {
            map32 = null;
        }
        
                
        loc42 = rc.getLocation().translate(-3, 3);
        if (rc.onTheMap(loc42)) {
            rc.setIndicatorDot(loc42, 255, 255, 0);
            map42 = rc.senseMapInfo(loc42);
            if(map42.isWall()) {
                passability42 = 9999;


            } else if(map42.isDirt()) passability42 = 1;
            else passability42 = 0;
        } else {
            map42 = null;
        }
        
                
        loc43 = rc.getLocation().translate(-2, 3);
        if (rc.onTheMap(loc43)) {
            rc.setIndicatorDot(loc43, 255, 255, 0);
            map43 = rc.senseMapInfo(loc43);
            if(map43.isWall()) {
                passability43 = 9999;


            } else if(map43.isDirt()) passability43 = 1;
            else passability43 = 0;
        } else {
            map43 = null;
        }
        
                
        loc44 = rc.getLocation().translate(-1, 3);
        if (rc.onTheMap(loc44)) {
            rc.setIndicatorDot(loc44, 255, 255, 0);
            map44 = rc.senseMapInfo(loc44);
            if(map44.isWall()) {
                passability44 = 9999;


            } else if(map44.isDirt()) passability44 = 1;
            else passability44 = 0;
        } else {
            map44 = null;
        }
        
                
        loc45 = rc.getLocation().translate(0, 3);
        if (rc.onTheMap(loc45)) {
            rc.setIndicatorDot(loc45, 255, 255, 0);
            map45 = rc.senseMapInfo(loc45);
            if(map45.isWall()) {
                passability45 = 9999;


            } else if(map45.isDirt()) passability45 = 1;
            else passability45 = 0;
        } else {
            map45 = null;
        }
        
                
        loc54 = rc.getLocation().translate(-4, 2);
        if (rc.onTheMap(loc54)) {
            rc.setIndicatorDot(loc54, 255, 255, 0);
            map54 = rc.senseMapInfo(loc54);
            if(map54.isWall()) {
                passability54 = 9999;


            } else if(map54.isDirt()) passability54 = 1;
            else passability54 = 0;
        } else {
            map54 = null;
        }
        
                
        loc55 = rc.getLocation().translate(-3, 2);
        if (rc.onTheMap(loc55)) {
            rc.setIndicatorDot(loc55, 255, 255, 0);
            map55 = rc.senseMapInfo(loc55);
            if(map55.isWall()) {
                passability55 = 9999;


            } else if(map55.isDirt()) passability55 = 1;
            else passability55 = 0;
        } else {
            map55 = null;
        }
        
                
        loc56 = rc.getLocation().translate(-2, 2);
        if (rc.onTheMap(loc56)) {
            rc.setIndicatorDot(loc56, 255, 255, 0);
            map56 = rc.senseMapInfo(loc56);
            if(map56.isWall()) {
                passability56 = 9999;


            } else if(map56.isDirt()) passability56 = 1;
            else passability56 = 0;
        } else {
            map56 = null;
        }
        
                
        loc57 = rc.getLocation().translate(-1, 2);
        if (rc.onTheMap(loc57)) {
            rc.setIndicatorDot(loc57, 255, 255, 0);
            map57 = rc.senseMapInfo(loc57);
            if(map57.isWall()) {
                passability57 = 9999;


            } else if(map57.isDirt()) passability57 = 1;
            else passability57 = 0;
        } else {
            map57 = null;
        }
        
                
        loc58 = rc.getLocation().translate(0, 2);
        if (rc.onTheMap(loc58)) {
            rc.setIndicatorDot(loc58, 255, 255, 0);
            map58 = rc.senseMapInfo(loc58);
            if(map58.isWall()) {
                passability58 = 9999;


            } else if(map58.isDirt()) passability58 = 1;
            else passability58 = 0;
        } else {
            map58 = null;
        }
        
                
        loc67 = rc.getLocation().translate(-4, 1);
        if (rc.onTheMap(loc67)) {
            rc.setIndicatorDot(loc67, 255, 255, 0);
            map67 = rc.senseMapInfo(loc67);
            if(map67.isWall()) {
                passability67 = 9999;


            } else if(map67.isDirt()) passability67 = 1;
            else passability67 = 0;
        } else {
            map67 = null;
        }
        
                
        loc68 = rc.getLocation().translate(-3, 1);
        if (rc.onTheMap(loc68)) {
            rc.setIndicatorDot(loc68, 255, 255, 0);
            map68 = rc.senseMapInfo(loc68);
            if(map68.isWall()) {
                passability68 = 9999;


            } else if(map68.isDirt()) passability68 = 1;
            else passability68 = 0;
        } else {
            map68 = null;
        }
        
                
        loc69 = rc.getLocation().translate(-2, 1);
        if (rc.onTheMap(loc69)) {
            rc.setIndicatorDot(loc69, 255, 255, 0);
            map69 = rc.senseMapInfo(loc69);
            if(map69.isWall()) {
                passability69 = 9999;


            } else if(map69.isDirt()) passability69 = 1;
            else passability69 = 0;
        } else {
            map69 = null;
        }
        
                
        loc70 = rc.getLocation().translate(-1, 1);
        if (rc.onTheMap(loc70)) {
            rc.setIndicatorDot(loc70, 255, 255, 0);
            map70 = rc.senseMapInfo(loc70);
            if(map70.isWall()) {
                passability70 = 9999;


            } else if(map70.isDirt()) passability70 = 1;
            else passability70 = 0;
        } else {
            map70 = null;
        }
        
                
        loc71 = rc.getLocation().translate(0, 1);
        if (rc.onTheMap(loc71)) {
            rc.setIndicatorDot(loc71, 255, 255, 0);
            map71 = rc.senseMapInfo(loc71);
            if(map71.isWall()) {
                passability71 = 9999;


            } else if(map71.isDirt()) passability71 = 1;
            else passability71 = 0;
        } else {
            map71 = null;
        }
        
                
        loc80 = rc.getLocation().translate(-4, 0);
        if (rc.onTheMap(loc80)) {
            rc.setIndicatorDot(loc80, 255, 255, 0);
            map80 = rc.senseMapInfo(loc80);
            if(map80.isWall()) {
                passability80 = 9999;


            } else if(map80.isDirt()) passability80 = 1;
            else passability80 = 0;
        } else {
            map80 = null;
        }
        
                
        loc81 = rc.getLocation().translate(-3, 0);
        if (rc.onTheMap(loc81)) {
            rc.setIndicatorDot(loc81, 255, 255, 0);
            map81 = rc.senseMapInfo(loc81);
            if(map81.isWall()) {
                passability81 = 9999;


            } else if(map81.isDirt()) passability81 = 1;
            else passability81 = 0;
        } else {
            map81 = null;
        }
        
                
        loc82 = rc.getLocation().translate(-2, 0);
        if (rc.onTheMap(loc82)) {
            rc.setIndicatorDot(loc82, 255, 255, 0);
            map82 = rc.senseMapInfo(loc82);
            if(map82.isWall()) {
                passability82 = 9999;


            } else if(map82.isDirt()) passability82 = 1;
            else passability82 = 0;
        } else {
            map82 = null;
        }
        
                
        loc83 = rc.getLocation().translate(-1, 0);
        if (rc.onTheMap(loc83)) {
            rc.setIndicatorDot(loc83, 255, 255, 0);
            map83 = rc.senseMapInfo(loc83);
            if(map83.isWall()) {
                passability83 = 9999;


            } else if(map83.isDirt()) passability83 = 1;
            else passability83 = 0;
        } else {
            map83 = null;
        }
        
                break;
            
            }


        // TODO: Update seen, wall bitmaps
    }


    
    public static void countAdjacentDirt() throws GameActionException {
            dirtCount19 = 0;
                        dirtCount19 += passability31;
                        dirtCount19 += passability32;
                        dirtCount19 += passability19;
                        dirtCount19 += passability33;
            if(dirtCount19 > 0) rc.setIndicatorDot(loc19, Math.min(dirtCount19*40, 255),0,0);
            dirtCount29 = 0;
                        dirtCount29 += passability41;
                        dirtCount29 += passability42;
                        dirtCount29 += passability29;
                        dirtCount29 += passability43;
                        dirtCount29 += passability30;
            if(dirtCount29 > 0) rc.setIndicatorDot(loc29, Math.min(dirtCount29*40, 255),0,0);
            dirtCount30 = 0;
                        dirtCount30 += passability42;
                        dirtCount30 += passability29;
                        dirtCount30 += passability43;
                        dirtCount30 += passability30;
                        dirtCount30 += passability44;
                        dirtCount30 += passability31;
            if(dirtCount30 > 0) rc.setIndicatorDot(loc30, Math.min(dirtCount30*40, 255),0,0);
            dirtCount31 = 0;
                        dirtCount31 += passability43;
                        dirtCount31 += passability30;
                        dirtCount31 += passability44;
                        dirtCount31 += passability31;
                        dirtCount31 += passability45;
                        dirtCount31 += passability32;
                        dirtCount31 += passability19;
            if(dirtCount31 > 0) rc.setIndicatorDot(loc31, Math.min(dirtCount31*40, 255),0,0);
            dirtCount32 = 0;
                        dirtCount32 += passability44;
                        dirtCount32 += passability31;
                        dirtCount32 += passability45;
                        dirtCount32 += passability32;
                        dirtCount32 += passability19;
                        dirtCount32 += passability46;
                        dirtCount32 += passability33;
            if(dirtCount32 > 0) rc.setIndicatorDot(loc32, Math.min(dirtCount32*40, 255),0,0);
            dirtCount33 = 0;
                        dirtCount33 += passability45;
                        dirtCount33 += passability32;
                        dirtCount33 += passability19;
                        dirtCount33 += passability46;
                        dirtCount33 += passability33;
                        dirtCount33 += passability47;
                        dirtCount33 += passability34;
            if(dirtCount33 > 0) rc.setIndicatorDot(loc33, Math.min(dirtCount33*40, 255),0,0);
            dirtCount34 = 0;
                        dirtCount34 += passability46;
                        dirtCount34 += passability33;
                        dirtCount34 += passability47;
                        dirtCount34 += passability34;
                        dirtCount34 += passability48;
                        dirtCount34 += passability35;
            if(dirtCount34 > 0) rc.setIndicatorDot(loc34, Math.min(dirtCount34*40, 255),0,0);
            dirtCount35 = 0;
                        dirtCount35 += passability47;
                        dirtCount35 += passability34;
                        dirtCount35 += passability48;
                        dirtCount35 += passability35;
                        dirtCount35 += passability49;
            if(dirtCount35 > 0) rc.setIndicatorDot(loc35, Math.min(dirtCount35*40, 255),0,0);
            dirtCount41 = 0;
                        dirtCount41 += passability54;
                        dirtCount41 += passability41;
                        dirtCount41 += passability55;
                        dirtCount41 += passability42;
                        dirtCount41 += passability29;
            if(dirtCount41 > 0) rc.setIndicatorDot(loc41, Math.min(dirtCount41*40, 255),0,0);
            dirtCount42 = 0;
                        dirtCount42 += passability54;
                        dirtCount42 += passability41;
                        dirtCount42 += passability55;
                        dirtCount42 += passability42;
                        dirtCount42 += passability29;
                        dirtCount42 += passability56;
                        dirtCount42 += passability43;
                        dirtCount42 += passability30;
            if(dirtCount42 > 0) rc.setIndicatorDot(loc42, Math.min(dirtCount42*40, 255),0,0);
            dirtCount43 = 0;
                        dirtCount43 += passability55;
                        dirtCount43 += passability42;
                        dirtCount43 += passability29;
                        dirtCount43 += passability56;
                        dirtCount43 += passability43;
                        dirtCount43 += passability30;
                        dirtCount43 += passability57;
                        dirtCount43 += passability44;
                        dirtCount43 += passability31;
            if(dirtCount43 > 0) rc.setIndicatorDot(loc43, Math.min(dirtCount43*40, 255),0,0);
            dirtCount44 = 0;
                        dirtCount44 += passability56;
                        dirtCount44 += passability43;
                        dirtCount44 += passability30;
                        dirtCount44 += passability57;
                        dirtCount44 += passability44;
                        dirtCount44 += passability31;
                        dirtCount44 += passability58;
                        dirtCount44 += passability45;
                        dirtCount44 += passability32;
            if(dirtCount44 > 0) rc.setIndicatorDot(loc44, Math.min(dirtCount44*40, 255),0,0);
            dirtCount45 = 0;
                        dirtCount45 += passability57;
                        dirtCount45 += passability44;
                        dirtCount45 += passability31;
                        dirtCount45 += passability58;
                        dirtCount45 += passability45;
                        dirtCount45 += passability32;
                        dirtCount45 += passability59;
                        dirtCount45 += passability46;
                        dirtCount45 += passability33;
            if(dirtCount45 > 0) rc.setIndicatorDot(loc45, Math.min(dirtCount45*40, 255),0,0);
            dirtCount46 = 0;
                        dirtCount46 += passability58;
                        dirtCount46 += passability45;
                        dirtCount46 += passability32;
                        dirtCount46 += passability59;
                        dirtCount46 += passability46;
                        dirtCount46 += passability33;
                        dirtCount46 += passability60;
                        dirtCount46 += passability47;
                        dirtCount46 += passability34;
            if(dirtCount46 > 0) rc.setIndicatorDot(loc46, Math.min(dirtCount46*40, 255),0,0);
            dirtCount47 = 0;
                        dirtCount47 += passability59;
                        dirtCount47 += passability46;
                        dirtCount47 += passability33;
                        dirtCount47 += passability60;
                        dirtCount47 += passability47;
                        dirtCount47 += passability34;
                        dirtCount47 += passability61;
                        dirtCount47 += passability48;
                        dirtCount47 += passability35;
            if(dirtCount47 > 0) rc.setIndicatorDot(loc47, Math.min(dirtCount47*40, 255),0,0);
            dirtCount48 = 0;
                        dirtCount48 += passability60;
                        dirtCount48 += passability47;
                        dirtCount48 += passability34;
                        dirtCount48 += passability61;
                        dirtCount48 += passability48;
                        dirtCount48 += passability35;
                        dirtCount48 += passability62;
                        dirtCount48 += passability49;
            if(dirtCount48 > 0) rc.setIndicatorDot(loc48, Math.min(dirtCount48*40, 255),0,0);
            dirtCount49 = 0;
                        dirtCount49 += passability61;
                        dirtCount49 += passability48;
                        dirtCount49 += passability35;
                        dirtCount49 += passability62;
                        dirtCount49 += passability49;
            if(dirtCount49 > 0) rc.setIndicatorDot(loc49, Math.min(dirtCount49*40, 255),0,0);
            dirtCount54 = 0;
                        dirtCount54 += passability67;
                        dirtCount54 += passability54;
                        dirtCount54 += passability41;
                        dirtCount54 += passability68;
                        dirtCount54 += passability55;
                        dirtCount54 += passability42;
            if(dirtCount54 > 0) rc.setIndicatorDot(loc54, Math.min(dirtCount54*40, 255),0,0);
            dirtCount55 = 0;
                        dirtCount55 += passability67;
                        dirtCount55 += passability54;
                        dirtCount55 += passability41;
                        dirtCount55 += passability68;
                        dirtCount55 += passability55;
                        dirtCount55 += passability42;
                        dirtCount55 += passability69;
                        dirtCount55 += passability56;
                        dirtCount55 += passability43;
            if(dirtCount55 > 0) rc.setIndicatorDot(loc55, Math.min(dirtCount55*40, 255),0,0);
            dirtCount56 = 0;
                        dirtCount56 += passability68;
                        dirtCount56 += passability55;
                        dirtCount56 += passability42;
                        dirtCount56 += passability69;
                        dirtCount56 += passability56;
                        dirtCount56 += passability43;
                        dirtCount56 += passability70;
                        dirtCount56 += passability57;
                        dirtCount56 += passability44;
            if(dirtCount56 > 0) rc.setIndicatorDot(loc56, Math.min(dirtCount56*40, 255),0,0);
            dirtCount57 = 0;
                        dirtCount57 += passability69;
                        dirtCount57 += passability56;
                        dirtCount57 += passability43;
                        dirtCount57 += passability70;
                        dirtCount57 += passability57;
                        dirtCount57 += passability44;
                        dirtCount57 += passability71;
                        dirtCount57 += passability58;
                        dirtCount57 += passability45;
            if(dirtCount57 > 0) rc.setIndicatorDot(loc57, Math.min(dirtCount57*40, 255),0,0);
            dirtCount58 = 0;
                        dirtCount58 += passability70;
                        dirtCount58 += passability57;
                        dirtCount58 += passability44;
                        dirtCount58 += passability71;
                        dirtCount58 += passability58;
                        dirtCount58 += passability45;
                        dirtCount58 += passability72;
                        dirtCount58 += passability59;
                        dirtCount58 += passability46;
            if(dirtCount58 > 0) rc.setIndicatorDot(loc58, Math.min(dirtCount58*40, 255),0,0);
            dirtCount59 = 0;
                        dirtCount59 += passability71;
                        dirtCount59 += passability58;
                        dirtCount59 += passability45;
                        dirtCount59 += passability72;
                        dirtCount59 += passability59;
                        dirtCount59 += passability46;
                        dirtCount59 += passability73;
                        dirtCount59 += passability60;
                        dirtCount59 += passability47;
            if(dirtCount59 > 0) rc.setIndicatorDot(loc59, Math.min(dirtCount59*40, 255),0,0);
            dirtCount60 = 0;
                        dirtCount60 += passability72;
                        dirtCount60 += passability59;
                        dirtCount60 += passability46;
                        dirtCount60 += passability73;
                        dirtCount60 += passability60;
                        dirtCount60 += passability47;
                        dirtCount60 += passability74;
                        dirtCount60 += passability61;
                        dirtCount60 += passability48;
            if(dirtCount60 > 0) rc.setIndicatorDot(loc60, Math.min(dirtCount60*40, 255),0,0);
            dirtCount61 = 0;
                        dirtCount61 += passability73;
                        dirtCount61 += passability60;
                        dirtCount61 += passability47;
                        dirtCount61 += passability74;
                        dirtCount61 += passability61;
                        dirtCount61 += passability48;
                        dirtCount61 += passability75;
                        dirtCount61 += passability62;
                        dirtCount61 += passability49;
            if(dirtCount61 > 0) rc.setIndicatorDot(loc61, Math.min(dirtCount61*40, 255),0,0);
            dirtCount62 = 0;
                        dirtCount62 += passability74;
                        dirtCount62 += passability61;
                        dirtCount62 += passability48;
                        dirtCount62 += passability75;
                        dirtCount62 += passability62;
                        dirtCount62 += passability49;
            if(dirtCount62 > 0) rc.setIndicatorDot(loc62, Math.min(dirtCount62*40, 255),0,0);
            dirtCount67 = 0;
                        dirtCount67 += passability79;
                        dirtCount67 += passability80;
                        dirtCount67 += passability67;
                        dirtCount67 += passability54;
                        dirtCount67 += passability81;
                        dirtCount67 += passability68;
                        dirtCount67 += passability55;
            if(dirtCount67 > 0) rc.setIndicatorDot(loc67, Math.min(dirtCount67*40, 255),0,0);
            dirtCount68 = 0;
                        dirtCount68 += passability80;
                        dirtCount68 += passability67;
                        dirtCount68 += passability54;
                        dirtCount68 += passability81;
                        dirtCount68 += passability68;
                        dirtCount68 += passability55;
                        dirtCount68 += passability82;
                        dirtCount68 += passability69;
                        dirtCount68 += passability56;
            if(dirtCount68 > 0) rc.setIndicatorDot(loc68, Math.min(dirtCount68*40, 255),0,0);
            dirtCount69 = 0;
                        dirtCount69 += passability81;
                        dirtCount69 += passability68;
                        dirtCount69 += passability55;
                        dirtCount69 += passability82;
                        dirtCount69 += passability69;
                        dirtCount69 += passability56;
                        dirtCount69 += passability83;
                        dirtCount69 += passability70;
                        dirtCount69 += passability57;
            if(dirtCount69 > 0) rc.setIndicatorDot(loc69, Math.min(dirtCount69*40, 255),0,0);
            dirtCount70 = 0;
                        dirtCount70 += passability82;
                        dirtCount70 += passability69;
                        dirtCount70 += passability56;
                        dirtCount70 += passability83;
                        dirtCount70 += passability70;
                        dirtCount70 += passability57;
                        dirtCount70 += passability84;
                        dirtCount70 += passability71;
                        dirtCount70 += passability58;
            if(dirtCount70 > 0) rc.setIndicatorDot(loc70, Math.min(dirtCount70*40, 255),0,0);
            dirtCount71 = 0;
                        dirtCount71 += passability83;
                        dirtCount71 += passability70;
                        dirtCount71 += passability57;
                        dirtCount71 += passability84;
                        dirtCount71 += passability71;
                        dirtCount71 += passability58;
                        dirtCount71 += passability85;
                        dirtCount71 += passability72;
                        dirtCount71 += passability59;
            if(dirtCount71 > 0) rc.setIndicatorDot(loc71, Math.min(dirtCount71*40, 255),0,0);
            dirtCount72 = 0;
                        dirtCount72 += passability84;
                        dirtCount72 += passability71;
                        dirtCount72 += passability58;
                        dirtCount72 += passability85;
                        dirtCount72 += passability72;
                        dirtCount72 += passability59;
                        dirtCount72 += passability86;
                        dirtCount72 += passability73;
                        dirtCount72 += passability60;
            if(dirtCount72 > 0) rc.setIndicatorDot(loc72, Math.min(dirtCount72*40, 255),0,0);
            dirtCount73 = 0;
                        dirtCount73 += passability85;
                        dirtCount73 += passability72;
                        dirtCount73 += passability59;
                        dirtCount73 += passability86;
                        dirtCount73 += passability73;
                        dirtCount73 += passability60;
                        dirtCount73 += passability87;
                        dirtCount73 += passability74;
                        dirtCount73 += passability61;
            if(dirtCount73 > 0) rc.setIndicatorDot(loc73, Math.min(dirtCount73*40, 255),0,0);
            dirtCount74 = 0;
                        dirtCount74 += passability86;
                        dirtCount74 += passability73;
                        dirtCount74 += passability60;
                        dirtCount74 += passability87;
                        dirtCount74 += passability74;
                        dirtCount74 += passability61;
                        dirtCount74 += passability88;
                        dirtCount74 += passability75;
                        dirtCount74 += passability62;
            if(dirtCount74 > 0) rc.setIndicatorDot(loc74, Math.min(dirtCount74*40, 255),0,0);
            dirtCount75 = 0;
                        dirtCount75 += passability87;
                        dirtCount75 += passability74;
                        dirtCount75 += passability61;
                        dirtCount75 += passability88;
                        dirtCount75 += passability75;
                        dirtCount75 += passability62;
                        dirtCount75 += passability89;
            if(dirtCount75 > 0) rc.setIndicatorDot(loc75, Math.min(dirtCount75*40, 255),0,0);
            dirtCount79 = 0;
                        dirtCount79 += passability79;
                        dirtCount79 += passability93;
                        dirtCount79 += passability80;
                        dirtCount79 += passability67;
            if(dirtCount79 > 0) rc.setIndicatorDot(loc79, Math.min(dirtCount79*40, 255),0,0);
            dirtCount80 = 0;
                        dirtCount80 += passability79;
                        dirtCount80 += passability93;
                        dirtCount80 += passability80;
                        dirtCount80 += passability67;
                        dirtCount80 += passability94;
                        dirtCount80 += passability81;
                        dirtCount80 += passability68;
            if(dirtCount80 > 0) rc.setIndicatorDot(loc80, Math.min(dirtCount80*40, 255),0,0);
            dirtCount81 = 0;
                        dirtCount81 += passability93;
                        dirtCount81 += passability80;
                        dirtCount81 += passability67;
                        dirtCount81 += passability94;
                        dirtCount81 += passability81;
                        dirtCount81 += passability68;
                        dirtCount81 += passability95;
                        dirtCount81 += passability82;
                        dirtCount81 += passability69;
            if(dirtCount81 > 0) rc.setIndicatorDot(loc81, Math.min(dirtCount81*40, 255),0,0);
            dirtCount82 = 0;
                        dirtCount82 += passability94;
                        dirtCount82 += passability81;
                        dirtCount82 += passability68;
                        dirtCount82 += passability95;
                        dirtCount82 += passability82;
                        dirtCount82 += passability69;
                        dirtCount82 += passability96;
                        dirtCount82 += passability83;
                        dirtCount82 += passability70;
            if(dirtCount82 > 0) rc.setIndicatorDot(loc82, Math.min(dirtCount82*40, 255),0,0);
            dirtCount83 = 0;
                        dirtCount83 += passability95;
                        dirtCount83 += passability82;
                        dirtCount83 += passability69;
                        dirtCount83 += passability96;
                        dirtCount83 += passability83;
                        dirtCount83 += passability70;
                        dirtCount83 += passability97;
                        dirtCount83 += passability84;
                        dirtCount83 += passability71;
            if(dirtCount83 > 0) rc.setIndicatorDot(loc83, Math.min(dirtCount83*40, 255),0,0);
            dirtCount84 = 0;
                        dirtCount84 += passability96;
                        dirtCount84 += passability83;
                        dirtCount84 += passability70;
                        dirtCount84 += passability97;
                        dirtCount84 += passability84;
                        dirtCount84 += passability71;
                        dirtCount84 += passability98;
                        dirtCount84 += passability85;
                        dirtCount84 += passability72;
            if(dirtCount84 > 0) rc.setIndicatorDot(loc84, Math.min(dirtCount84*40, 255),0,0);
            dirtCount85 = 0;
                        dirtCount85 += passability97;
                        dirtCount85 += passability84;
                        dirtCount85 += passability71;
                        dirtCount85 += passability98;
                        dirtCount85 += passability85;
                        dirtCount85 += passability72;
                        dirtCount85 += passability99;
                        dirtCount85 += passability86;
                        dirtCount85 += passability73;
            if(dirtCount85 > 0) rc.setIndicatorDot(loc85, Math.min(dirtCount85*40, 255),0,0);
            dirtCount86 = 0;
                        dirtCount86 += passability98;
                        dirtCount86 += passability85;
                        dirtCount86 += passability72;
                        dirtCount86 += passability99;
                        dirtCount86 += passability86;
                        dirtCount86 += passability73;
                        dirtCount86 += passability100;
                        dirtCount86 += passability87;
                        dirtCount86 += passability74;
            if(dirtCount86 > 0) rc.setIndicatorDot(loc86, Math.min(dirtCount86*40, 255),0,0);
            dirtCount87 = 0;
                        dirtCount87 += passability99;
                        dirtCount87 += passability86;
                        dirtCount87 += passability73;
                        dirtCount87 += passability100;
                        dirtCount87 += passability87;
                        dirtCount87 += passability74;
                        dirtCount87 += passability101;
                        dirtCount87 += passability88;
                        dirtCount87 += passability75;
            if(dirtCount87 > 0) rc.setIndicatorDot(loc87, Math.min(dirtCount87*40, 255),0,0);
            dirtCount88 = 0;
                        dirtCount88 += passability100;
                        dirtCount88 += passability87;
                        dirtCount88 += passability74;
                        dirtCount88 += passability101;
                        dirtCount88 += passability88;
                        dirtCount88 += passability75;
                        dirtCount88 += passability89;
            if(dirtCount88 > 0) rc.setIndicatorDot(loc88, Math.min(dirtCount88*40, 255),0,0);
            dirtCount89 = 0;
                        dirtCount89 += passability101;
                        dirtCount89 += passability88;
                        dirtCount89 += passability75;
                        dirtCount89 += passability89;
            if(dirtCount89 > 0) rc.setIndicatorDot(loc89, Math.min(dirtCount89*40, 255),0,0);
            dirtCount93 = 0;
                        dirtCount93 += passability79;
                        dirtCount93 += passability106;
                        dirtCount93 += passability93;
                        dirtCount93 += passability80;
                        dirtCount93 += passability107;
                        dirtCount93 += passability94;
                        dirtCount93 += passability81;
            if(dirtCount93 > 0) rc.setIndicatorDot(loc93, Math.min(dirtCount93*40, 255),0,0);
            dirtCount94 = 0;
                        dirtCount94 += passability106;
                        dirtCount94 += passability93;
                        dirtCount94 += passability80;
                        dirtCount94 += passability107;
                        dirtCount94 += passability94;
                        dirtCount94 += passability81;
                        dirtCount94 += passability108;
                        dirtCount94 += passability95;
                        dirtCount94 += passability82;
            if(dirtCount94 > 0) rc.setIndicatorDot(loc94, Math.min(dirtCount94*40, 255),0,0);
            dirtCount95 = 0;
                        dirtCount95 += passability107;
                        dirtCount95 += passability94;
                        dirtCount95 += passability81;
                        dirtCount95 += passability108;
                        dirtCount95 += passability95;
                        dirtCount95 += passability82;
                        dirtCount95 += passability109;
                        dirtCount95 += passability96;
                        dirtCount95 += passability83;
            if(dirtCount95 > 0) rc.setIndicatorDot(loc95, Math.min(dirtCount95*40, 255),0,0);
            dirtCount96 = 0;
                        dirtCount96 += passability108;
                        dirtCount96 += passability95;
                        dirtCount96 += passability82;
                        dirtCount96 += passability109;
                        dirtCount96 += passability96;
                        dirtCount96 += passability83;
                        dirtCount96 += passability110;
                        dirtCount96 += passability97;
                        dirtCount96 += passability84;
            if(dirtCount96 > 0) rc.setIndicatorDot(loc96, Math.min(dirtCount96*40, 255),0,0);
            dirtCount97 = 0;
                        dirtCount97 += passability109;
                        dirtCount97 += passability96;
                        dirtCount97 += passability83;
                        dirtCount97 += passability110;
                        dirtCount97 += passability97;
                        dirtCount97 += passability84;
                        dirtCount97 += passability111;
                        dirtCount97 += passability98;
                        dirtCount97 += passability85;
            if(dirtCount97 > 0) rc.setIndicatorDot(loc97, Math.min(dirtCount97*40, 255),0,0);
            dirtCount98 = 0;
                        dirtCount98 += passability110;
                        dirtCount98 += passability97;
                        dirtCount98 += passability84;
                        dirtCount98 += passability111;
                        dirtCount98 += passability98;
                        dirtCount98 += passability85;
                        dirtCount98 += passability112;
                        dirtCount98 += passability99;
                        dirtCount98 += passability86;
            if(dirtCount98 > 0) rc.setIndicatorDot(loc98, Math.min(dirtCount98*40, 255),0,0);
            dirtCount99 = 0;
                        dirtCount99 += passability111;
                        dirtCount99 += passability98;
                        dirtCount99 += passability85;
                        dirtCount99 += passability112;
                        dirtCount99 += passability99;
                        dirtCount99 += passability86;
                        dirtCount99 += passability113;
                        dirtCount99 += passability100;
                        dirtCount99 += passability87;
            if(dirtCount99 > 0) rc.setIndicatorDot(loc99, Math.min(dirtCount99*40, 255),0,0);
            dirtCount100 = 0;
                        dirtCount100 += passability112;
                        dirtCount100 += passability99;
                        dirtCount100 += passability86;
                        dirtCount100 += passability113;
                        dirtCount100 += passability100;
                        dirtCount100 += passability87;
                        dirtCount100 += passability114;
                        dirtCount100 += passability101;
                        dirtCount100 += passability88;
            if(dirtCount100 > 0) rc.setIndicatorDot(loc100, Math.min(dirtCount100*40, 255),0,0);
            dirtCount101 = 0;
                        dirtCount101 += passability113;
                        dirtCount101 += passability100;
                        dirtCount101 += passability87;
                        dirtCount101 += passability114;
                        dirtCount101 += passability101;
                        dirtCount101 += passability88;
                        dirtCount101 += passability89;
            if(dirtCount101 > 0) rc.setIndicatorDot(loc101, Math.min(dirtCount101*40, 255),0,0);
            dirtCount106 = 0;
                        dirtCount106 += passability119;
                        dirtCount106 += passability106;
                        dirtCount106 += passability93;
                        dirtCount106 += passability120;
                        dirtCount106 += passability107;
                        dirtCount106 += passability94;
            if(dirtCount106 > 0) rc.setIndicatorDot(loc106, Math.min(dirtCount106*40, 255),0,0);
            dirtCount107 = 0;
                        dirtCount107 += passability119;
                        dirtCount107 += passability106;
                        dirtCount107 += passability93;
                        dirtCount107 += passability120;
                        dirtCount107 += passability107;
                        dirtCount107 += passability94;
                        dirtCount107 += passability121;
                        dirtCount107 += passability108;
                        dirtCount107 += passability95;
            if(dirtCount107 > 0) rc.setIndicatorDot(loc107, Math.min(dirtCount107*40, 255),0,0);
            dirtCount108 = 0;
                        dirtCount108 += passability120;
                        dirtCount108 += passability107;
                        dirtCount108 += passability94;
                        dirtCount108 += passability121;
                        dirtCount108 += passability108;
                        dirtCount108 += passability95;
                        dirtCount108 += passability122;
                        dirtCount108 += passability109;
                        dirtCount108 += passability96;
            if(dirtCount108 > 0) rc.setIndicatorDot(loc108, Math.min(dirtCount108*40, 255),0,0);
            dirtCount109 = 0;
                        dirtCount109 += passability121;
                        dirtCount109 += passability108;
                        dirtCount109 += passability95;
                        dirtCount109 += passability122;
                        dirtCount109 += passability109;
                        dirtCount109 += passability96;
                        dirtCount109 += passability123;
                        dirtCount109 += passability110;
                        dirtCount109 += passability97;
            if(dirtCount109 > 0) rc.setIndicatorDot(loc109, Math.min(dirtCount109*40, 255),0,0);
            dirtCount110 = 0;
                        dirtCount110 += passability122;
                        dirtCount110 += passability109;
                        dirtCount110 += passability96;
                        dirtCount110 += passability123;
                        dirtCount110 += passability110;
                        dirtCount110 += passability97;
                        dirtCount110 += passability124;
                        dirtCount110 += passability111;
                        dirtCount110 += passability98;
            if(dirtCount110 > 0) rc.setIndicatorDot(loc110, Math.min(dirtCount110*40, 255),0,0);
            dirtCount111 = 0;
                        dirtCount111 += passability123;
                        dirtCount111 += passability110;
                        dirtCount111 += passability97;
                        dirtCount111 += passability124;
                        dirtCount111 += passability111;
                        dirtCount111 += passability98;
                        dirtCount111 += passability125;
                        dirtCount111 += passability112;
                        dirtCount111 += passability99;
            if(dirtCount111 > 0) rc.setIndicatorDot(loc111, Math.min(dirtCount111*40, 255),0,0);
            dirtCount112 = 0;
                        dirtCount112 += passability124;
                        dirtCount112 += passability111;
                        dirtCount112 += passability98;
                        dirtCount112 += passability125;
                        dirtCount112 += passability112;
                        dirtCount112 += passability99;
                        dirtCount112 += passability126;
                        dirtCount112 += passability113;
                        dirtCount112 += passability100;
            if(dirtCount112 > 0) rc.setIndicatorDot(loc112, Math.min(dirtCount112*40, 255),0,0);
            dirtCount113 = 0;
                        dirtCount113 += passability125;
                        dirtCount113 += passability112;
                        dirtCount113 += passability99;
                        dirtCount113 += passability126;
                        dirtCount113 += passability113;
                        dirtCount113 += passability100;
                        dirtCount113 += passability127;
                        dirtCount113 += passability114;
                        dirtCount113 += passability101;
            if(dirtCount113 > 0) rc.setIndicatorDot(loc113, Math.min(dirtCount113*40, 255),0,0);
            dirtCount114 = 0;
                        dirtCount114 += passability126;
                        dirtCount114 += passability113;
                        dirtCount114 += passability100;
                        dirtCount114 += passability127;
                        dirtCount114 += passability114;
                        dirtCount114 += passability101;
            if(dirtCount114 > 0) rc.setIndicatorDot(loc114, Math.min(dirtCount114*40, 255),0,0);
            dirtCount119 = 0;
                        dirtCount119 += passability119;
                        dirtCount119 += passability106;
                        dirtCount119 += passability133;
                        dirtCount119 += passability120;
                        dirtCount119 += passability107;
            if(dirtCount119 > 0) rc.setIndicatorDot(loc119, Math.min(dirtCount119*40, 255),0,0);
            dirtCount120 = 0;
                        dirtCount120 += passability119;
                        dirtCount120 += passability106;
                        dirtCount120 += passability133;
                        dirtCount120 += passability120;
                        dirtCount120 += passability107;
                        dirtCount120 += passability134;
                        dirtCount120 += passability121;
                        dirtCount120 += passability108;
            if(dirtCount120 > 0) rc.setIndicatorDot(loc120, Math.min(dirtCount120*40, 255),0,0);
            dirtCount121 = 0;
                        dirtCount121 += passability133;
                        dirtCount121 += passability120;
                        dirtCount121 += passability107;
                        dirtCount121 += passability134;
                        dirtCount121 += passability121;
                        dirtCount121 += passability108;
                        dirtCount121 += passability135;
                        dirtCount121 += passability122;
                        dirtCount121 += passability109;
            if(dirtCount121 > 0) rc.setIndicatorDot(loc121, Math.min(dirtCount121*40, 255),0,0);
            dirtCount122 = 0;
                        dirtCount122 += passability134;
                        dirtCount122 += passability121;
                        dirtCount122 += passability108;
                        dirtCount122 += passability135;
                        dirtCount122 += passability122;
                        dirtCount122 += passability109;
                        dirtCount122 += passability136;
                        dirtCount122 += passability123;
                        dirtCount122 += passability110;
            if(dirtCount122 > 0) rc.setIndicatorDot(loc122, Math.min(dirtCount122*40, 255),0,0);
            dirtCount123 = 0;
                        dirtCount123 += passability135;
                        dirtCount123 += passability122;
                        dirtCount123 += passability109;
                        dirtCount123 += passability136;
                        dirtCount123 += passability123;
                        dirtCount123 += passability110;
                        dirtCount123 += passability137;
                        dirtCount123 += passability124;
                        dirtCount123 += passability111;
            if(dirtCount123 > 0) rc.setIndicatorDot(loc123, Math.min(dirtCount123*40, 255),0,0);
            dirtCount124 = 0;
                        dirtCount124 += passability136;
                        dirtCount124 += passability123;
                        dirtCount124 += passability110;
                        dirtCount124 += passability137;
                        dirtCount124 += passability124;
                        dirtCount124 += passability111;
                        dirtCount124 += passability138;
                        dirtCount124 += passability125;
                        dirtCount124 += passability112;
            if(dirtCount124 > 0) rc.setIndicatorDot(loc124, Math.min(dirtCount124*40, 255),0,0);
            dirtCount125 = 0;
                        dirtCount125 += passability137;
                        dirtCount125 += passability124;
                        dirtCount125 += passability111;
                        dirtCount125 += passability138;
                        dirtCount125 += passability125;
                        dirtCount125 += passability112;
                        dirtCount125 += passability139;
                        dirtCount125 += passability126;
                        dirtCount125 += passability113;
            if(dirtCount125 > 0) rc.setIndicatorDot(loc125, Math.min(dirtCount125*40, 255),0,0);
            dirtCount126 = 0;
                        dirtCount126 += passability138;
                        dirtCount126 += passability125;
                        dirtCount126 += passability112;
                        dirtCount126 += passability139;
                        dirtCount126 += passability126;
                        dirtCount126 += passability113;
                        dirtCount126 += passability127;
                        dirtCount126 += passability114;
            if(dirtCount126 > 0) rc.setIndicatorDot(loc126, Math.min(dirtCount126*40, 255),0,0);
            dirtCount127 = 0;
                        dirtCount127 += passability139;
                        dirtCount127 += passability126;
                        dirtCount127 += passability113;
                        dirtCount127 += passability127;
                        dirtCount127 += passability114;
            if(dirtCount127 > 0) rc.setIndicatorDot(loc127, Math.min(dirtCount127*40, 255),0,0);
            dirtCount133 = 0;
                        dirtCount133 += passability119;
                        dirtCount133 += passability133;
                        dirtCount133 += passability120;
                        dirtCount133 += passability134;
                        dirtCount133 += passability121;
            if(dirtCount133 > 0) rc.setIndicatorDot(loc133, Math.min(dirtCount133*40, 255),0,0);
            dirtCount134 = 0;
                        dirtCount134 += passability133;
                        dirtCount134 += passability120;
                        dirtCount134 += passability134;
                        dirtCount134 += passability121;
                        dirtCount134 += passability135;
                        dirtCount134 += passability122;
            if(dirtCount134 > 0) rc.setIndicatorDot(loc134, Math.min(dirtCount134*40, 255),0,0);
            dirtCount135 = 0;
                        dirtCount135 += passability134;
                        dirtCount135 += passability121;
                        dirtCount135 += passability135;
                        dirtCount135 += passability122;
                        dirtCount135 += passability149;
                        dirtCount135 += passability136;
                        dirtCount135 += passability123;
            if(dirtCount135 > 0) rc.setIndicatorDot(loc135, Math.min(dirtCount135*40, 255),0,0);
            dirtCount136 = 0;
                        dirtCount136 += passability135;
                        dirtCount136 += passability122;
                        dirtCount136 += passability149;
                        dirtCount136 += passability136;
                        dirtCount136 += passability123;
                        dirtCount136 += passability137;
                        dirtCount136 += passability124;
            if(dirtCount136 > 0) rc.setIndicatorDot(loc136, Math.min(dirtCount136*40, 255),0,0);
            dirtCount137 = 0;
                        dirtCount137 += passability149;
                        dirtCount137 += passability136;
                        dirtCount137 += passability123;
                        dirtCount137 += passability137;
                        dirtCount137 += passability124;
                        dirtCount137 += passability138;
                        dirtCount137 += passability125;
            if(dirtCount137 > 0) rc.setIndicatorDot(loc137, Math.min(dirtCount137*40, 255),0,0);
            dirtCount138 = 0;
                        dirtCount138 += passability137;
                        dirtCount138 += passability124;
                        dirtCount138 += passability138;
                        dirtCount138 += passability125;
                        dirtCount138 += passability139;
                        dirtCount138 += passability126;
            if(dirtCount138 > 0) rc.setIndicatorDot(loc138, Math.min(dirtCount138*40, 255),0,0);
            dirtCount139 = 0;
                        dirtCount139 += passability138;
                        dirtCount139 += passability125;
                        dirtCount139 += passability139;
                        dirtCount139 += passability126;
                        dirtCount139 += passability127;
            if(dirtCount139 > 0) rc.setIndicatorDot(loc139, Math.min(dirtCount139*40, 255),0,0);
            dirtCount149 = 0;
                        dirtCount149 += passability135;
                        dirtCount149 += passability149;
                        dirtCount149 += passability136;
                        dirtCount149 += passability137;
            if(dirtCount149 > 0) rc.setIndicatorDot(loc149, Math.min(dirtCount149*40, 255),0,0);
    }
}