package current;
import battlecode.common.*;

public class BabyVision extends BaseRobot {

    
    

    // Local vision, dirtCount counts the number of dirt in a 3x3 grid, and 9999 if there is a wall
    static MapLocation loc81;
    static Direction dir81;
    static MapInfo map81;
    static int value81;
    static int passability81;
    //static int isDirt81;
    static int dirtCount81;
    static MapLocation loc82;
    static Direction dir82;
    static MapInfo map82;
    static int value82;
    static int passability82;
    //static int isDirt82;
    static int dirtCount82;
    static MapLocation loc83;
    static Direction dir83;
    static MapInfo map83;
    static int value83;
    static int passability83;
    //static int isDirt83;
    static int dirtCount83;
    static MapLocation loc84;
    static Direction dir84;
    static MapInfo map84;
    static int value84;
    static int passability84;
    //static int isDirt84;
    static int dirtCount84;
    static MapLocation loc85;
    static Direction dir85;
    static MapInfo map85;
    static int value85;
    static int passability85;
    //static int isDirt85;
    static int dirtCount85;
    static MapLocation loc86;
    static Direction dir86;
    static MapInfo map86;
    static int value86;
    static int passability86;
    //static int isDirt86;
    static int dirtCount86;
    static MapLocation loc87;
    static Direction dir87;
    static MapInfo map87;
    static int value87;
    static int passability87;
    //static int isDirt87;
    static int dirtCount87;
    static MapLocation loc88;
    static Direction dir88;
    static MapInfo map88;
    static int value88;
    static int passability88;
    //static int isDirt88;
    static int dirtCount88;
    static MapLocation loc89;
    static Direction dir89;
    static MapInfo map89;
    static int value89;
    static int passability89;
    //static int isDirt89;
    static int dirtCount89;
    static MapLocation loc90;
    static Direction dir90;
    static MapInfo map90;
    static int value90;
    static int passability90;
    //static int isDirt90;
    static int dirtCount90;
    static MapLocation loc91;
    static Direction dir91;
    static MapInfo map91;
    static int value91;
    static int passability91;
    //static int isDirt91;
    static int dirtCount91;
    static MapLocation loc92;
    static Direction dir92;
    static MapInfo map92;
    static int value92;
    static int passability92;
    //static int isDirt92;
    static int dirtCount92;
    static MapLocation loc72;
    static Direction dir72;
    static MapInfo map72;
    static int value72;
    static int passability72;
    //static int isDirt72;
    static int dirtCount72;
    static MapLocation loc63;
    static Direction dir63;
    static MapInfo map63;
    static int value63;
    static int passability63;
    //static int isDirt63;
    static int dirtCount63;
    static MapLocation loc54;
    static Direction dir54;
    static MapInfo map54;
    static int value54;
    static int passability54;
    //static int isDirt54;
    static int dirtCount54;
    static MapLocation loc45;
    static Direction dir45;
    static MapInfo map45;
    static int value45;
    static int passability45;
    //static int isDirt45;
    static int dirtCount45;
    static MapLocation loc36;
    static Direction dir36;
    static MapInfo map36;
    static int value36;
    static int passability36;
    //static int isDirt36;
    static int dirtCount36;
    static MapLocation loc27;
    static Direction dir27;
    static MapInfo map27;
    static int value27;
    static int passability27;
    //static int isDirt27;
    static int dirtCount27;
    static MapLocation loc18;
    static Direction dir18;
    static MapInfo map18;
    static int value18;
    static int passability18;
    //static int isDirt18;
    static int dirtCount18;
    static MapLocation loc9;
    static Direction dir9;
    static MapInfo map9;
    static int value9;
    static int passability9;
    //static int isDirt9;
    static int dirtCount9;
    static MapLocation loc0;
    static Direction dir0;
    static MapInfo map0;
    static int value0;
    static int passability0;
    //static int isDirt0;
    static int dirtCount0;
    static MapLocation loc93;
    static Direction dir93;
    static MapInfo map93;
    static int value93;
    static int passability93;
    //static int isDirt93;
    static int dirtCount93;
    static MapLocation loc94;
    static Direction dir94;
    static MapInfo map94;
    static int value94;
    static int passability94;
    //static int isDirt94;
    static int dirtCount94;
    static MapLocation loc73;
    static Direction dir73;
    static MapInfo map73;
    static int value73;
    static int passability73;
    //static int isDirt73;
    static int dirtCount73;
    static MapLocation loc64;
    static Direction dir64;
    static MapInfo map64;
    static int value64;
    static int passability64;
    //static int isDirt64;
    static int dirtCount64;
    static MapLocation loc55;
    static Direction dir55;
    static MapInfo map55;
    static int value55;
    static int passability55;
    //static int isDirt55;
    static int dirtCount55;
    static MapLocation loc46;
    static Direction dir46;
    static MapInfo map46;
    static int value46;
    static int passability46;
    //static int isDirt46;
    static int dirtCount46;
    static MapLocation loc37;
    static Direction dir37;
    static MapInfo map37;
    static int value37;
    static int passability37;
    //static int isDirt37;
    static int dirtCount37;
    static MapLocation loc28;
    static Direction dir28;
    static MapInfo map28;
    static int value28;
    static int passability28;
    //static int isDirt28;
    static int dirtCount28;
    static MapLocation loc19;
    static Direction dir19;
    static MapInfo map19;
    static int value19;
    static int passability19;
    //static int isDirt19;
    static int dirtCount19;
    static MapLocation loc10;
    static Direction dir10;
    static MapInfo map10;
    static int value10;
    static int passability10;
    //static int isDirt10;
    static int dirtCount10;
    static MapLocation loc1;
    static Direction dir1;
    static MapInfo map1;
    static int value1;
    static int passability1;
    //static int isDirt1;
    static int dirtCount1;
    static MapLocation loc95;
    static Direction dir95;
    static MapInfo map95;
    static int value95;
    static int passability95;
    //static int isDirt95;
    static int dirtCount95;
    static MapLocation loc96;
    static Direction dir96;
    static MapInfo map96;
    static int value96;
    static int passability96;
    //static int isDirt96;
    static int dirtCount96;
    static MapLocation loc74;
    static Direction dir74;
    static MapInfo map74;
    static int value74;
    static int passability74;
    //static int isDirt74;
    static int dirtCount74;
    static MapLocation loc65;
    static Direction dir65;
    static MapInfo map65;
    static int value65;
    static int passability65;
    //static int isDirt65;
    static int dirtCount65;
    static MapLocation loc56;
    static Direction dir56;
    static MapInfo map56;
    static int value56;
    static int passability56;
    //static int isDirt56;
    static int dirtCount56;
    static MapLocation loc47;
    static Direction dir47;
    static MapInfo map47;
    static int value47;
    static int passability47;
    //static int isDirt47;
    static int dirtCount47;
    static MapLocation loc38;
    static Direction dir38;
    static MapInfo map38;
    static int value38;
    static int passability38;
    //static int isDirt38;
    static int dirtCount38;
    static MapLocation loc29;
    static Direction dir29;
    static MapInfo map29;
    static int value29;
    static int passability29;
    //static int isDirt29;
    static int dirtCount29;
    static MapLocation loc20;
    static Direction dir20;
    static MapInfo map20;
    static int value20;
    static int passability20;
    //static int isDirt20;
    static int dirtCount20;
    static MapLocation loc11;
    static Direction dir11;
    static MapInfo map11;
    static int value11;
    static int passability11;
    //static int isDirt11;
    static int dirtCount11;
    static MapLocation loc2;
    static Direction dir2;
    static MapInfo map2;
    static int value2;
    static int passability2;
    //static int isDirt2;
    static int dirtCount2;
    static MapLocation loc97;
    static Direction dir97;
    static MapInfo map97;
    static int value97;
    static int passability97;
    //static int isDirt97;
    static int dirtCount97;
    static MapLocation loc98;
    static Direction dir98;
    static MapInfo map98;
    static int value98;
    static int passability98;
    //static int isDirt98;
    static int dirtCount98;
    static MapLocation loc75;
    static Direction dir75;
    static MapInfo map75;
    static int value75;
    static int passability75;
    //static int isDirt75;
    static int dirtCount75;
    static MapLocation loc66;
    static Direction dir66;
    static MapInfo map66;
    static int value66;
    static int passability66;
    //static int isDirt66;
    static int dirtCount66;
    static MapLocation loc57;
    static Direction dir57;
    static MapInfo map57;
    static int value57;
    static int passability57;
    //static int isDirt57;
    static int dirtCount57;
    static MapLocation loc48;
    static Direction dir48;
    static MapInfo map48;
    static int value48;
    static int passability48;
    //static int isDirt48;
    static int dirtCount48;
    static MapLocation loc39;
    static Direction dir39;
    static MapInfo map39;
    static int value39;
    static int passability39;
    //static int isDirt39;
    static int dirtCount39;
    static MapLocation loc30;
    static Direction dir30;
    static MapInfo map30;
    static int value30;
    static int passability30;
    //static int isDirt30;
    static int dirtCount30;
    static MapLocation loc21;
    static Direction dir21;
    static MapInfo map21;
    static int value21;
    static int passability21;
    //static int isDirt21;
    static int dirtCount21;
    static MapLocation loc12;
    static Direction dir12;
    static MapInfo map12;
    static int value12;
    static int passability12;
    //static int isDirt12;
    static int dirtCount12;
    static MapLocation loc3;
    static Direction dir3;
    static MapInfo map3;
    static int value3;
    static int passability3;
    //static int isDirt3;
    static int dirtCount3;
    static MapLocation loc99;
    static Direction dir99;
    static MapInfo map99;
    static int value99;
    static int passability99;
    //static int isDirt99;
    static int dirtCount99;
    static MapLocation loc100;
    static Direction dir100;
    static MapInfo map100;
    static int value100;
    static int passability100;
    //static int isDirt100;
    static int dirtCount100;
    static MapLocation loc76;
    static Direction dir76;
    static MapInfo map76;
    static int value76;
    static int passability76;
    //static int isDirt76;
    static int dirtCount76;
    static MapLocation loc67;
    static Direction dir67;
    static MapInfo map67;
    static int value67;
    static int passability67;
    //static int isDirt67;
    static int dirtCount67;
    static MapLocation loc58;
    static Direction dir58;
    static MapInfo map58;
    static int value58;
    static int passability58;
    //static int isDirt58;
    static int dirtCount58;
    static MapLocation loc49;
    static Direction dir49;
    static MapInfo map49;
    static int value49;
    static int passability49;
    //static int isDirt49;
    static int dirtCount49;
    static MapLocation loc40;
    static Direction dir40;
    static MapInfo map40;
    static int value40;
    static int passability40;
    //static int isDirt40;
    static int dirtCount40;
    static MapLocation loc31;
    static Direction dir31;
    static MapInfo map31;
    static int value31;
    static int passability31;
    //static int isDirt31;
    static int dirtCount31;
    static MapLocation loc22;
    static Direction dir22;
    static MapInfo map22;
    static int value22;
    static int passability22;
    //static int isDirt22;
    static int dirtCount22;
    static MapLocation loc13;
    static Direction dir13;
    static MapInfo map13;
    static int value13;
    static int passability13;
    //static int isDirt13;
    static int dirtCount13;
    static MapLocation loc4;
    static Direction dir4;
    static MapInfo map4;
    static int value4;
    static int passability4;
    //static int isDirt4;
    static int dirtCount4;
    static MapLocation loc101;
    static Direction dir101;
    static MapInfo map101;
    static int value101;
    static int passability101;
    //static int isDirt101;
    static int dirtCount101;
    static MapLocation loc102;
    static Direction dir102;
    static MapInfo map102;
    static int value102;
    static int passability102;
    //static int isDirt102;
    static int dirtCount102;
    static MapLocation loc77;
    static Direction dir77;
    static MapInfo map77;
    static int value77;
    static int passability77;
    //static int isDirt77;
    static int dirtCount77;
    static MapLocation loc68;
    static Direction dir68;
    static MapInfo map68;
    static int value68;
    static int passability68;
    //static int isDirt68;
    static int dirtCount68;
    static MapLocation loc59;
    static Direction dir59;
    static MapInfo map59;
    static int value59;
    static int passability59;
    //static int isDirt59;
    static int dirtCount59;
    static MapLocation loc50;
    static Direction dir50;
    static MapInfo map50;
    static int value50;
    static int passability50;
    //static int isDirt50;
    static int dirtCount50;
    static MapLocation loc41;
    static Direction dir41;
    static MapInfo map41;
    static int value41;
    static int passability41;
    //static int isDirt41;
    static int dirtCount41;
    static MapLocation loc32;
    static Direction dir32;
    static MapInfo map32;
    static int value32;
    static int passability32;
    //static int isDirt32;
    static int dirtCount32;
    static MapLocation loc23;
    static Direction dir23;
    static MapInfo map23;
    static int value23;
    static int passability23;
    //static int isDirt23;
    static int dirtCount23;
    static MapLocation loc14;
    static Direction dir14;
    static MapInfo map14;
    static int value14;
    static int passability14;
    //static int isDirt14;
    static int dirtCount14;
    static MapLocation loc5;
    static Direction dir5;
    static MapInfo map5;
    static int value5;
    static int passability5;
    //static int isDirt5;
    static int dirtCount5;
    static MapLocation loc103;
    static Direction dir103;
    static MapInfo map103;
    static int value103;
    static int passability103;
    //static int isDirt103;
    static int dirtCount103;
    static MapLocation loc104;
    static Direction dir104;
    static MapInfo map104;
    static int value104;
    static int passability104;
    //static int isDirt104;
    static int dirtCount104;
    static MapLocation loc78;
    static Direction dir78;
    static MapInfo map78;
    static int value78;
    static int passability78;
    //static int isDirt78;
    static int dirtCount78;
    static MapLocation loc69;
    static Direction dir69;
    static MapInfo map69;
    static int value69;
    static int passability69;
    //static int isDirt69;
    static int dirtCount69;
    static MapLocation loc60;
    static Direction dir60;
    static MapInfo map60;
    static int value60;
    static int passability60;
    //static int isDirt60;
    static int dirtCount60;
    static MapLocation loc51;
    static Direction dir51;
    static MapInfo map51;
    static int value51;
    static int passability51;
    //static int isDirt51;
    static int dirtCount51;
    static MapLocation loc42;
    static Direction dir42;
    static MapInfo map42;
    static int value42;
    static int passability42;
    //static int isDirt42;
    static int dirtCount42;
    static MapLocation loc33;
    static Direction dir33;
    static MapInfo map33;
    static int value33;
    static int passability33;
    //static int isDirt33;
    static int dirtCount33;
    static MapLocation loc24;
    static Direction dir24;
    static MapInfo map24;
    static int value24;
    static int passability24;
    //static int isDirt24;
    static int dirtCount24;
    static MapLocation loc15;
    static Direction dir15;
    static MapInfo map15;
    static int value15;
    static int passability15;
    //static int isDirt15;
    static int dirtCount15;
    static MapLocation loc6;
    static Direction dir6;
    static MapInfo map6;
    static int value6;
    static int passability6;
    //static int isDirt6;
    static int dirtCount6;
    static MapLocation loc105;
    static Direction dir105;
    static MapInfo map105;
    static int value105;
    static int passability105;
    //static int isDirt105;
    static int dirtCount105;
    static MapLocation loc106;
    static Direction dir106;
    static MapInfo map106;
    static int value106;
    static int passability106;
    //static int isDirt106;
    static int dirtCount106;
    static MapLocation loc79;
    static Direction dir79;
    static MapInfo map79;
    static int value79;
    static int passability79;
    //static int isDirt79;
    static int dirtCount79;
    static MapLocation loc70;
    static Direction dir70;
    static MapInfo map70;
    static int value70;
    static int passability70;
    //static int isDirt70;
    static int dirtCount70;
    static MapLocation loc61;
    static Direction dir61;
    static MapInfo map61;
    static int value61;
    static int passability61;
    //static int isDirt61;
    static int dirtCount61;
    static MapLocation loc52;
    static Direction dir52;
    static MapInfo map52;
    static int value52;
    static int passability52;
    //static int isDirt52;
    static int dirtCount52;
    static MapLocation loc43;
    static Direction dir43;
    static MapInfo map43;
    static int value43;
    static int passability43;
    //static int isDirt43;
    static int dirtCount43;
    static MapLocation loc34;
    static Direction dir34;
    static MapInfo map34;
    static int value34;
    static int passability34;
    //static int isDirt34;
    static int dirtCount34;
    static MapLocation loc25;
    static Direction dir25;
    static MapInfo map25;
    static int value25;
    static int passability25;
    //static int isDirt25;
    static int dirtCount25;
    static MapLocation loc16;
    static Direction dir16;
    static MapInfo map16;
    static int value16;
    static int passability16;
    //static int isDirt16;
    static int dirtCount16;
    static MapLocation loc7;
    static Direction dir7;
    static MapInfo map7;
    static int value7;
    static int passability7;
    //static int isDirt7;
    static int dirtCount7;
    static MapLocation loc107;
    static Direction dir107;
    static MapInfo map107;
    static int value107;
    static int passability107;
    //static int isDirt107;
    static int dirtCount107;
    static MapLocation loc108;
    static Direction dir108;
    static MapInfo map108;
    static int value108;
    static int passability108;
    //static int isDirt108;
    static int dirtCount108;
    static MapLocation loc80;
    static Direction dir80;
    static MapInfo map80;
    static int value80;
    static int passability80;
    //static int isDirt80;
    static int dirtCount80;
    static MapLocation loc71;
    static Direction dir71;
    static MapInfo map71;
    static int value71;
    static int passability71;
    //static int isDirt71;
    static int dirtCount71;
    static MapLocation loc62;
    static Direction dir62;
    static MapInfo map62;
    static int value62;
    static int passability62;
    //static int isDirt62;
    static int dirtCount62;
    static MapLocation loc53;
    static Direction dir53;
    static MapInfo map53;
    static int value53;
    static int passability53;
    //static int isDirt53;
    static int dirtCount53;
    static MapLocation loc44;
    static Direction dir44;
    static MapInfo map44;
    static int value44;
    static int passability44;
    //static int isDirt44;
    static int dirtCount44;
    static MapLocation loc35;
    static Direction dir35;
    static MapInfo map35;
    static int value35;
    static int passability35;
    //static int isDirt35;
    static int dirtCount35;
    static MapLocation loc26;
    static Direction dir26;
    static MapInfo map26;
    static int value26;
    static int passability26;
    //static int isDirt26;
    static int dirtCount26;
    static MapLocation loc17;
    static Direction dir17;
    static MapInfo map17;
    static int value17;
    static int passability17;
    //static int isDirt17;
    static int dirtCount17;
    static MapLocation loc8;
    static Direction dir8;
    static MapInfo map8;
    static int value8;
    static int passability8;
    //static int isDirt8;
    static int dirtCount8;
    static MapLocation loc109;
    static Direction dir109;
    static MapInfo map109;
    static int value109;
    static int passability109;
    //static int isDirt109;
    static int dirtCount109;
    static MapLocation loc110;
    static Direction dir110;
    static MapInfo map110;
    static int value110;
    static int passability110;
    //static int isDirt110;
    static int dirtCount110;
    static MapLocation loc111;
    static Direction dir111;
    static MapInfo map111;
    static int value111;
    static int passability111;
    //static int isDirt111;
    static int dirtCount111;
    static MapLocation loc112;
    static Direction dir112;
    static MapInfo map112;
    static int value112;
    static int passability112;
    //static int isDirt112;
    static int dirtCount112;
    static MapLocation loc113;
    static Direction dir113;
    static MapInfo map113;
    static int value113;
    static int passability113;
    //static int isDirt113;
    static int dirtCount113;
    static MapLocation loc114;
    static Direction dir114;
    static MapInfo map114;
    static int value114;
    static int passability114;
    //static int isDirt114;
    static int dirtCount114;
    static MapLocation loc115;
    static Direction dir115;
    static MapInfo map115;
    static int value115;
    static int passability115;
    //static int isDirt115;
    static int dirtCount115;
    static MapLocation loc116;
    static Direction dir116;
    static MapInfo map116;
    static int value116;
    static int passability116;
    //static int isDirt116;
    static int dirtCount116;
    static MapLocation loc117;
    static Direction dir117;
    static MapInfo map117;
    static int value117;
    static int passability117;
    //static int isDirt117;
    static int dirtCount117;
    static MapLocation loc118;
    static Direction dir118;
    static MapInfo map118;
    static int value118;
    static int passability118;
    //static int isDirt118;
    static int dirtCount118;
    static MapLocation loc119;
    static Direction dir119;
    static MapInfo map119;
    static int value119;
    static int passability119;
    //static int isDirt119;
    static int dirtCount119;
    static MapLocation loc120;
    static Direction dir120;
    static MapInfo map120;
    static int value120;
    static int passability120;
    //static int isDirt120;
    static int dirtCount120;
    

    
    public static final char SEEN_BIT = 1;
    public static final char WALL_BIT = 1 << 1;

    // String allocation is 1 byte
    // 0 if unseen
    // 1 no wall
    // 2 wall
    public static char[] vals = Constants.STRING_LEN_4200.toCharArray();
    
    

    public static void updateVision() throws GameActionException {
        // Update robot location
        loc40 = rc.getLocation();
        map40 = rc.senseMapInfo(loc40);

        // Read local vision
        

        
            switch (rc.getDirection()) {
                case Direction.NORTH:
                updateGlobalVisionN();
                
                break;
            
                case Direction.NORTHEAST:
                updateGlobalVisionNE();
                
                break;
            
                case Direction.EAST:
                updateGlobalVisionE();
                
                break;
            
                case Direction.SOUTHEAST:
                updateGlobalVisionSE();
                
                break;
            
                case Direction.SOUTH:
                updateGlobalVisionS();
                
                break;
            
                case Direction.SOUTHWEST:
                updateGlobalVisionSW();
                
                break;
            
                case Direction.WEST:
                updateGlobalVisionW();
                
                break;
            
                case Direction.NORTHWEST:
                updateGlobalVisionNW();
                
                break;
            
            }
    }


    
    // Function is too large unless we split it up
    private static void updateGlobalVisionN() throws GameActionException {
        if (CatManager.nearestCatPart != null) {
            
        //value40 = 0;
        //dir40 = null;
        loc40 = loc40.translate(0, 0);


        if (rc.onTheMap(loc40)) {
            map40 = rc.senseMapInfo(loc40);
        } else {
            map40 = null;
        }
        
            
        //value31 = 0;
        //dir31 = null;
        loc31 = loc40.translate(0, 1);


        if (rc.onTheMap(loc31)) {
            map31 = rc.senseMapInfo(loc31);
        } else {
            map31 = null;
        }
        
            
        //value39 = 0;
        //dir39 = null;
        loc39 = loc40.translate(-1, 0);


        
        
            
        //value41 = 0;
        //dir41 = null;
        loc41 = loc40.translate(1, 0);


        
        
            
        //value49 = 0;
        //dir49 = null;
        loc49 = loc40.translate(0, -1);


        
        
            
        //value30 = 0;
        //dir30 = null;
        loc30 = loc40.translate(-1, 1);


        if (rc.onTheMap(loc30)) {
            map30 = rc.senseMapInfo(loc30);
        } else {
            map30 = null;
        }
        
            
        //value32 = 0;
        //dir32 = null;
        loc32 = loc40.translate(1, 1);


        if (rc.onTheMap(loc32)) {
            map32 = rc.senseMapInfo(loc32);
        } else {
            map32 = null;
        }
        
            
        //value48 = 0;
        //dir48 = null;
        loc48 = loc40.translate(-1, -1);


        
        
            
        //value50 = 0;
        //dir50 = null;
        loc50 = loc40.translate(1, -1);


        
        
            
        //value22 = 0;
        //dir22 = null;
        loc22 = loc40.translate(0, 2);


        if (rc.onTheMap(loc22)) {
            map22 = rc.senseMapInfo(loc22);
        } else {
            map22 = null;
        }
        
            
        //value38 = 0;
        //dir38 = null;
        loc38 = loc40.translate(-2, 0);


        
        
            
        //value42 = 0;
        //dir42 = null;
        loc42 = loc40.translate(2, 0);


        
        
            
        //value58 = 0;
        //dir58 = null;
        loc58 = loc40.translate(0, -2);


        
        
            
        //value21 = 0;
        //dir21 = null;
        loc21 = loc40.translate(-1, 2);


        if (rc.onTheMap(loc21)) {
            map21 = rc.senseMapInfo(loc21);
        } else {
            map21 = null;
        }
        
            
        //value23 = 0;
        //dir23 = null;
        loc23 = loc40.translate(1, 2);


        if (rc.onTheMap(loc23)) {
            map23 = rc.senseMapInfo(loc23);
        } else {
            map23 = null;
        }
        
            
        //value29 = 0;
        //dir29 = null;
        loc29 = loc40.translate(-2, 1);


        
        
            
        //value33 = 0;
        //dir33 = null;
        loc33 = loc40.translate(2, 1);


        
        
            
        //value47 = 0;
        //dir47 = null;
        loc47 = loc40.translate(-2, -1);


        
        
            
        //value51 = 0;
        //dir51 = null;
        loc51 = loc40.translate(2, -1);


        
        
            
        //value57 = 0;
        //dir57 = null;
        loc57 = loc40.translate(-1, -2);


        
        
            
        //value59 = 0;
        //dir59 = null;
        loc59 = loc40.translate(1, -2);


        
        
            
        //value20 = 0;
        //dir20 = null;
        loc20 = loc40.translate(-2, 2);


        if (rc.onTheMap(loc20)) {
            map20 = rc.senseMapInfo(loc20);
        } else {
            map20 = null;
        }
        
            
        //value24 = 0;
        //dir24 = null;
        loc24 = loc40.translate(2, 2);


        if (rc.onTheMap(loc24)) {
            map24 = rc.senseMapInfo(loc24);
        } else {
            map24 = null;
        }
        
            
        //value56 = 0;
        //dir56 = null;
        loc56 = loc40.translate(-2, -2);


        
        
            
        //value60 = 0;
        //dir60 = null;
        loc60 = loc40.translate(2, -2);


        
        
            
        //value13 = 0;
        //dir13 = null;
        loc13 = loc40.translate(0, 3);


        if (rc.onTheMap(loc13)) {
            map13 = rc.senseMapInfo(loc13);
        } else {
            map13 = null;
        }
        
            
        //value37 = 0;
        //dir37 = null;
        loc37 = loc40.translate(-3, 0);


        
        
            
        //value43 = 0;
        //dir43 = null;
        loc43 = loc40.translate(3, 0);


        
        
            
        //value67 = 0;
        //dir67 = null;
        loc67 = loc40.translate(0, -3);


        
        
            
        //value12 = 0;
        //dir12 = null;
        loc12 = loc40.translate(-1, 3);


        if (rc.onTheMap(loc12)) {
            map12 = rc.senseMapInfo(loc12);
        } else {
            map12 = null;
        }
        
            
        //value14 = 0;
        //dir14 = null;
        loc14 = loc40.translate(1, 3);


        if (rc.onTheMap(loc14)) {
            map14 = rc.senseMapInfo(loc14);
        } else {
            map14 = null;
        }
        
            
        //value28 = 0;
        //dir28 = null;
        loc28 = loc40.translate(-3, 1);


        
        
            
        //value34 = 0;
        //dir34 = null;
        loc34 = loc40.translate(3, 1);


        
        
            
        //value46 = 0;
        //dir46 = null;
        loc46 = loc40.translate(-3, -1);


        
        
            
        //value52 = 0;
        //dir52 = null;
        loc52 = loc40.translate(3, -1);


        
        
            
        //value66 = 0;
        //dir66 = null;
        loc66 = loc40.translate(-1, -3);


        
        
            
        //value68 = 0;
        //dir68 = null;
        loc68 = loc40.translate(1, -3);


        
        
            
        //value11 = 0;
        //dir11 = null;
        loc11 = loc40.translate(-2, 3);


        if (rc.onTheMap(loc11)) {
            map11 = rc.senseMapInfo(loc11);
        } else {
            map11 = null;
        }
        
            
        //value15 = 0;
        //dir15 = null;
        loc15 = loc40.translate(2, 3);


        if (rc.onTheMap(loc15)) {
            map15 = rc.senseMapInfo(loc15);
        } else {
            map15 = null;
        }
        
            
        //value19 = 0;
        //dir19 = null;
        loc19 = loc40.translate(-3, 2);


        
        
            
        //value25 = 0;
        //dir25 = null;
        loc25 = loc40.translate(3, 2);


        
        
            
        //value55 = 0;
        //dir55 = null;
        loc55 = loc40.translate(-3, -2);


        
        
            
        //value61 = 0;
        //dir61 = null;
        loc61 = loc40.translate(3, -2);


        
        
            
        //value65 = 0;
        //dir65 = null;
        loc65 = loc40.translate(-2, -3);


        
        
            
        //value69 = 0;
        //dir69 = null;
        loc69 = loc40.translate(2, -3);


        
        
            
        //value4 = 0;
        //dir4 = null;
        loc4 = loc40.translate(0, 4);


        if (rc.onTheMap(loc4)) {
            map4 = rc.senseMapInfo(loc4);
        } else {
            map4 = null;
        }
        
            
        //value36 = 0;
        //dir36 = null;
        loc36 = loc40.translate(-4, 0);


        
        
            
        //value44 = 0;
        //dir44 = null;
        loc44 = loc40.translate(4, 0);


        
        
            
        //value76 = 0;
        //dir76 = null;
        loc76 = loc40.translate(0, -4);


        
        
            
        //value3 = 0;
        //dir3 = null;
        loc3 = loc40.translate(-1, 4);


        if (rc.onTheMap(loc3)) {
            map3 = rc.senseMapInfo(loc3);
        } else {
            map3 = null;
        }
        
            
        //value5 = 0;
        //dir5 = null;
        loc5 = loc40.translate(1, 4);


        if (rc.onTheMap(loc5)) {
            map5 = rc.senseMapInfo(loc5);
        } else {
            map5 = null;
        }
        
            
        //value27 = 0;
        //dir27 = null;
        loc27 = loc40.translate(-4, 1);


        
        
            
        //value35 = 0;
        //dir35 = null;
        loc35 = loc40.translate(4, 1);


        
        
            
        //value45 = 0;
        //dir45 = null;
        loc45 = loc40.translate(-4, -1);


        
        
            
        //value53 = 0;
        //dir53 = null;
        loc53 = loc40.translate(4, -1);


        
        
            
        //value75 = 0;
        //dir75 = null;
        loc75 = loc40.translate(-1, -4);


        
        
            
        //value77 = 0;
        //dir77 = null;
        loc77 = loc40.translate(1, -4);


        
        
            
        //value10 = 0;
        //dir10 = null;
        loc10 = loc40.translate(-3, 3);


        if (rc.onTheMap(loc10)) {
            map10 = rc.senseMapInfo(loc10);
        } else {
            map10 = null;
        }
        
            
        //value16 = 0;
        //dir16 = null;
        loc16 = loc40.translate(3, 3);


        if (rc.onTheMap(loc16)) {
            map16 = rc.senseMapInfo(loc16);
        } else {
            map16 = null;
        }
        
            
        //value64 = 0;
        //dir64 = null;
        loc64 = loc40.translate(-3, -3);


        
        
            
        //value70 = 0;
        //dir70 = null;
        loc70 = loc40.translate(3, -3);


        
        
            
        //value2 = 0;
        //dir2 = null;
        loc2 = loc40.translate(-2, 4);


        if (rc.onTheMap(loc2)) {
            map2 = rc.senseMapInfo(loc2);
        } else {
            map2 = null;
        }
        
            
        //value6 = 0;
        //dir6 = null;
        loc6 = loc40.translate(2, 4);


        if (rc.onTheMap(loc6)) {
            map6 = rc.senseMapInfo(loc6);
        } else {
            map6 = null;
        }
        
            
        //value18 = 0;
        //dir18 = null;
        loc18 = loc40.translate(-4, 2);


        
        
            
        //value26 = 0;
        //dir26 = null;
        loc26 = loc40.translate(4, 2);


        
        
            
        //value54 = 0;
        //dir54 = null;
        loc54 = loc40.translate(-4, -2);


        
        
            
        //value62 = 0;
        //dir62 = null;
        loc62 = loc40.translate(4, -2);


        
        
            
        //value74 = 0;
        //dir74 = null;
        loc74 = loc40.translate(-2, -4);


        
        
            
        //value78 = 0;
        //dir78 = null;
        loc78 = loc40.translate(2, -4);


        
        
        } else {
            
        //value40 = 0;
        //dir40 = null;
        loc40 = loc40.translate(0, 0);


        if (rc.onTheMap(loc40)) {
            map40 = rc.senseMapInfo(loc40);
        } else {
            map40 = null;
        }
        
            
        //value31 = 0;
        //dir31 = null;
        loc31 = loc40.translate(0, 1);


        if (rc.onTheMap(loc31)) {
            map31 = rc.senseMapInfo(loc31);
        } else {
            map31 = null;
        }
        
            
        //value39 = 0;
        //dir39 = null;
        loc39 = loc40.translate(-1, 0);


        
        
            
        //value41 = 0;
        //dir41 = null;
        loc41 = loc40.translate(1, 0);


        
        
            
        //value49 = 0;
        //dir49 = null;
        loc49 = loc40.translate(0, -1);


        
        
            
        //value30 = 0;
        //dir30 = null;
        loc30 = loc40.translate(-1, 1);


        if (rc.onTheMap(loc30)) {
            map30 = rc.senseMapInfo(loc30);
        } else {
            map30 = null;
        }
        
            
        //value32 = 0;
        //dir32 = null;
        loc32 = loc40.translate(1, 1);


        if (rc.onTheMap(loc32)) {
            map32 = rc.senseMapInfo(loc32);
        } else {
            map32 = null;
        }
        
            
        //value48 = 0;
        //dir48 = null;
        loc48 = loc40.translate(-1, -1);


        
        
            
        //value50 = 0;
        //dir50 = null;
        loc50 = loc40.translate(1, -1);


        
        
            
        //value22 = 0;
        //dir22 = null;
        loc22 = loc40.translate(0, 2);


        if (rc.onTheMap(loc22)) {
            map22 = rc.senseMapInfo(loc22);
        } else {
            map22 = null;
        }
        
            
        //value38 = 0;
        //dir38 = null;
        loc38 = loc40.translate(-2, 0);


        
        
            
        //value42 = 0;
        //dir42 = null;
        loc42 = loc40.translate(2, 0);


        
        
            
        //value58 = 0;
        //dir58 = null;
        loc58 = loc40.translate(0, -2);


        
        
            
        //value21 = 0;
        //dir21 = null;
        loc21 = loc40.translate(-1, 2);


        if (rc.onTheMap(loc21)) {
            map21 = rc.senseMapInfo(loc21);
        } else {
            map21 = null;
        }
        
            
        //value23 = 0;
        //dir23 = null;
        loc23 = loc40.translate(1, 2);


        if (rc.onTheMap(loc23)) {
            map23 = rc.senseMapInfo(loc23);
        } else {
            map23 = null;
        }
        
            
        //value29 = 0;
        //dir29 = null;
        loc29 = loc40.translate(-2, 1);


        
        
            
        //value33 = 0;
        //dir33 = null;
        loc33 = loc40.translate(2, 1);


        
        
            
        //value47 = 0;
        //dir47 = null;
        loc47 = loc40.translate(-2, -1);


        
        
            
        //value51 = 0;
        //dir51 = null;
        loc51 = loc40.translate(2, -1);


        
        
            
        //value57 = 0;
        //dir57 = null;
        loc57 = loc40.translate(-1, -2);


        
        
            
        //value59 = 0;
        //dir59 = null;
        loc59 = loc40.translate(1, -2);


        
        
            
        //value20 = 0;
        //dir20 = null;
        loc20 = loc40.translate(-2, 2);


        if (rc.onTheMap(loc20)) {
            map20 = rc.senseMapInfo(loc20);
        } else {
            map20 = null;
        }
        
            
        //value24 = 0;
        //dir24 = null;
        loc24 = loc40.translate(2, 2);


        if (rc.onTheMap(loc24)) {
            map24 = rc.senseMapInfo(loc24);
        } else {
            map24 = null;
        }
        
            
        //value56 = 0;
        //dir56 = null;
        loc56 = loc40.translate(-2, -2);


        
        
            
        //value60 = 0;
        //dir60 = null;
        loc60 = loc40.translate(2, -2);


        
        
            
        //value13 = 0;
        //dir13 = null;
        loc13 = loc40.translate(0, 3);


        if (rc.onTheMap(loc13)) {
            map13 = rc.senseMapInfo(loc13);
        } else {
            map13 = null;
        }
        
            
        //value37 = 0;
        //dir37 = null;
        loc37 = loc40.translate(-3, 0);


        
        
            
        //value43 = 0;
        //dir43 = null;
        loc43 = loc40.translate(3, 0);


        
        
            
        //value67 = 0;
        //dir67 = null;
        loc67 = loc40.translate(0, -3);


        
        
            
        //value12 = 0;
        //dir12 = null;
        loc12 = loc40.translate(-1, 3);


        if (rc.onTheMap(loc12)) {
            map12 = rc.senseMapInfo(loc12);
        } else {
            map12 = null;
        }
        
            
        //value14 = 0;
        //dir14 = null;
        loc14 = loc40.translate(1, 3);


        if (rc.onTheMap(loc14)) {
            map14 = rc.senseMapInfo(loc14);
        } else {
            map14 = null;
        }
        
            
        //value28 = 0;
        //dir28 = null;
        loc28 = loc40.translate(-3, 1);


        
        
            
        //value34 = 0;
        //dir34 = null;
        loc34 = loc40.translate(3, 1);


        
        
            
        //value46 = 0;
        //dir46 = null;
        loc46 = loc40.translate(-3, -1);


        
        
            
        //value52 = 0;
        //dir52 = null;
        loc52 = loc40.translate(3, -1);


        
        
            
        //value66 = 0;
        //dir66 = null;
        loc66 = loc40.translate(-1, -3);


        
        
            
        //value68 = 0;
        //dir68 = null;
        loc68 = loc40.translate(1, -3);


        
        
            
        //value11 = 0;
        //dir11 = null;
        loc11 = loc40.translate(-2, 3);


        if (rc.onTheMap(loc11)) {
            map11 = rc.senseMapInfo(loc11);
        } else {
            map11 = null;
        }
        
            
        //value15 = 0;
        //dir15 = null;
        loc15 = loc40.translate(2, 3);


        if (rc.onTheMap(loc15)) {
            map15 = rc.senseMapInfo(loc15);
        } else {
            map15 = null;
        }
        
            
        //value19 = 0;
        //dir19 = null;
        loc19 = loc40.translate(-3, 2);


        
        
            
        //value25 = 0;
        //dir25 = null;
        loc25 = loc40.translate(3, 2);


        
        
            
        //value55 = 0;
        //dir55 = null;
        loc55 = loc40.translate(-3, -2);


        
        
            
        //value61 = 0;
        //dir61 = null;
        loc61 = loc40.translate(3, -2);


        
        
            
        //value65 = 0;
        //dir65 = null;
        loc65 = loc40.translate(-2, -3);


        
        
            
        //value69 = 0;
        //dir69 = null;
        loc69 = loc40.translate(2, -3);


        
        
            
        //value4 = 0;
        //dir4 = null;
        loc4 = loc40.translate(0, 4);


        if (rc.onTheMap(loc4)) {
            map4 = rc.senseMapInfo(loc4);
        } else {
            map4 = null;
        }
        
            
        //value36 = 0;
        //dir36 = null;
        loc36 = loc40.translate(-4, 0);


        
        
            
        //value44 = 0;
        //dir44 = null;
        loc44 = loc40.translate(4, 0);


        
        
            
        //value76 = 0;
        //dir76 = null;
        loc76 = loc40.translate(0, -4);


        
        
            
        //value3 = 0;
        //dir3 = null;
        loc3 = loc40.translate(-1, 4);


        if (rc.onTheMap(loc3)) {
            map3 = rc.senseMapInfo(loc3);
        } else {
            map3 = null;
        }
        
            
        //value5 = 0;
        //dir5 = null;
        loc5 = loc40.translate(1, 4);


        if (rc.onTheMap(loc5)) {
            map5 = rc.senseMapInfo(loc5);
        } else {
            map5 = null;
        }
        
            
        //value27 = 0;
        //dir27 = null;
        loc27 = loc40.translate(-4, 1);


        
        
            
        //value35 = 0;
        //dir35 = null;
        loc35 = loc40.translate(4, 1);


        
        
            
        //value45 = 0;
        //dir45 = null;
        loc45 = loc40.translate(-4, -1);


        
        
            
        //value53 = 0;
        //dir53 = null;
        loc53 = loc40.translate(4, -1);


        
        
            
        //value75 = 0;
        //dir75 = null;
        loc75 = loc40.translate(-1, -4);


        
        
            
        //value77 = 0;
        //dir77 = null;
        loc77 = loc40.translate(1, -4);


        
        
            
        //value10 = 0;
        //dir10 = null;
        loc10 = loc40.translate(-3, 3);


        if (rc.onTheMap(loc10)) {
            map10 = rc.senseMapInfo(loc10);
        } else {
            map10 = null;
        }
        
            
        //value16 = 0;
        //dir16 = null;
        loc16 = loc40.translate(3, 3);


        if (rc.onTheMap(loc16)) {
            map16 = rc.senseMapInfo(loc16);
        } else {
            map16 = null;
        }
        
            
        //value64 = 0;
        //dir64 = null;
        loc64 = loc40.translate(-3, -3);


        
        
            
        //value70 = 0;
        //dir70 = null;
        loc70 = loc40.translate(3, -3);


        
        
            
        //value2 = 0;
        //dir2 = null;
        loc2 = loc40.translate(-2, 4);


        if (rc.onTheMap(loc2)) {
            map2 = rc.senseMapInfo(loc2);
        } else {
            map2 = null;
        }
        
            
        //value6 = 0;
        //dir6 = null;
        loc6 = loc40.translate(2, 4);


        if (rc.onTheMap(loc6)) {
            map6 = rc.senseMapInfo(loc6);
        } else {
            map6 = null;
        }
        
            
        //value18 = 0;
        //dir18 = null;
        loc18 = loc40.translate(-4, 2);


        
        
            
        //value26 = 0;
        //dir26 = null;
        loc26 = loc40.translate(4, 2);


        
        
            
        //value54 = 0;
        //dir54 = null;
        loc54 = loc40.translate(-4, -2);


        
        
            
        //value62 = 0;
        //dir62 = null;
        loc62 = loc40.translate(4, -2);


        
        
            
        //value74 = 0;
        //dir74 = null;
        loc74 = loc40.translate(-2, -4);


        
        
            
        //value78 = 0;
        //dir78 = null;
        loc78 = loc40.translate(2, -4);


        
        
        }
    }
    
    private static void updateGlobalVisionNE() throws GameActionException {
        if (CatManager.nearestCatPart != null) {
            
        //value40 = 0;
        //dir40 = null;
        loc40 = loc40.translate(0, 0);


        if (rc.onTheMap(loc40)) {
            map40 = rc.senseMapInfo(loc40);
        } else {
            map40 = null;
        }
        
            
        //value31 = 0;
        //dir31 = null;
        loc31 = loc40.translate(0, 1);


        if (rc.onTheMap(loc31)) {
            map31 = rc.senseMapInfo(loc31);
        } else {
            map31 = null;
        }
        
            
        //value39 = 0;
        //dir39 = null;
        loc39 = loc40.translate(-1, 0);


        
        
            
        //value41 = 0;
        //dir41 = null;
        loc41 = loc40.translate(1, 0);


        if (rc.onTheMap(loc41)) {
            map41 = rc.senseMapInfo(loc41);
        } else {
            map41 = null;
        }
        
            
        //value49 = 0;
        //dir49 = null;
        loc49 = loc40.translate(0, -1);


        
        
            
        //value30 = 0;
        //dir30 = null;
        loc30 = loc40.translate(-1, 1);


        
        
            
        //value32 = 0;
        //dir32 = null;
        loc32 = loc40.translate(1, 1);


        if (rc.onTheMap(loc32)) {
            map32 = rc.senseMapInfo(loc32);
        } else {
            map32 = null;
        }
        
            
        //value48 = 0;
        //dir48 = null;
        loc48 = loc40.translate(-1, -1);


        
        
            
        //value50 = 0;
        //dir50 = null;
        loc50 = loc40.translate(1, -1);


        
        
            
        //value22 = 0;
        //dir22 = null;
        loc22 = loc40.translate(0, 2);


        if (rc.onTheMap(loc22)) {
            map22 = rc.senseMapInfo(loc22);
        } else {
            map22 = null;
        }
        
            
        //value38 = 0;
        //dir38 = null;
        loc38 = loc40.translate(-2, 0);


        
        
            
        //value42 = 0;
        //dir42 = null;
        loc42 = loc40.translate(2, 0);


        if (rc.onTheMap(loc42)) {
            map42 = rc.senseMapInfo(loc42);
        } else {
            map42 = null;
        }
        
            
        //value58 = 0;
        //dir58 = null;
        loc58 = loc40.translate(0, -2);


        
        
            
        //value21 = 0;
        //dir21 = null;
        loc21 = loc40.translate(-1, 2);


        
        
            
        //value23 = 0;
        //dir23 = null;
        loc23 = loc40.translate(1, 2);


        if (rc.onTheMap(loc23)) {
            map23 = rc.senseMapInfo(loc23);
        } else {
            map23 = null;
        }
        
            
        //value29 = 0;
        //dir29 = null;
        loc29 = loc40.translate(-2, 1);


        
        
            
        //value33 = 0;
        //dir33 = null;
        loc33 = loc40.translate(2, 1);


        if (rc.onTheMap(loc33)) {
            map33 = rc.senseMapInfo(loc33);
        } else {
            map33 = null;
        }
        
            
        //value47 = 0;
        //dir47 = null;
        loc47 = loc40.translate(-2, -1);


        
        
            
        //value51 = 0;
        //dir51 = null;
        loc51 = loc40.translate(2, -1);


        
        
            
        //value57 = 0;
        //dir57 = null;
        loc57 = loc40.translate(-1, -2);


        
        
            
        //value59 = 0;
        //dir59 = null;
        loc59 = loc40.translate(1, -2);


        
        
            
        //value20 = 0;
        //dir20 = null;
        loc20 = loc40.translate(-2, 2);


        
        
            
        //value24 = 0;
        //dir24 = null;
        loc24 = loc40.translate(2, 2);


        if (rc.onTheMap(loc24)) {
            map24 = rc.senseMapInfo(loc24);
        } else {
            map24 = null;
        }
        
            
        //value56 = 0;
        //dir56 = null;
        loc56 = loc40.translate(-2, -2);


        
        
            
        //value60 = 0;
        //dir60 = null;
        loc60 = loc40.translate(2, -2);


        
        
            
        //value13 = 0;
        //dir13 = null;
        loc13 = loc40.translate(0, 3);


        if (rc.onTheMap(loc13)) {
            map13 = rc.senseMapInfo(loc13);
        } else {
            map13 = null;
        }
        
            
        //value37 = 0;
        //dir37 = null;
        loc37 = loc40.translate(-3, 0);


        
        
            
        //value43 = 0;
        //dir43 = null;
        loc43 = loc40.translate(3, 0);


        if (rc.onTheMap(loc43)) {
            map43 = rc.senseMapInfo(loc43);
        } else {
            map43 = null;
        }
        
            
        //value67 = 0;
        //dir67 = null;
        loc67 = loc40.translate(0, -3);


        
        
            
        //value12 = 0;
        //dir12 = null;
        loc12 = loc40.translate(-1, 3);


        
        
            
        //value14 = 0;
        //dir14 = null;
        loc14 = loc40.translate(1, 3);


        if (rc.onTheMap(loc14)) {
            map14 = rc.senseMapInfo(loc14);
        } else {
            map14 = null;
        }
        
            
        //value28 = 0;
        //dir28 = null;
        loc28 = loc40.translate(-3, 1);


        
        
            
        //value34 = 0;
        //dir34 = null;
        loc34 = loc40.translate(3, 1);


        if (rc.onTheMap(loc34)) {
            map34 = rc.senseMapInfo(loc34);
        } else {
            map34 = null;
        }
        
            
        //value46 = 0;
        //dir46 = null;
        loc46 = loc40.translate(-3, -1);


        
        
            
        //value52 = 0;
        //dir52 = null;
        loc52 = loc40.translate(3, -1);


        
        
            
        //value66 = 0;
        //dir66 = null;
        loc66 = loc40.translate(-1, -3);


        
        
            
        //value68 = 0;
        //dir68 = null;
        loc68 = loc40.translate(1, -3);


        
        
            
        //value11 = 0;
        //dir11 = null;
        loc11 = loc40.translate(-2, 3);


        
        
            
        //value15 = 0;
        //dir15 = null;
        loc15 = loc40.translate(2, 3);


        if (rc.onTheMap(loc15)) {
            map15 = rc.senseMapInfo(loc15);
        } else {
            map15 = null;
        }
        
            
        //value19 = 0;
        //dir19 = null;
        loc19 = loc40.translate(-3, 2);


        
        
            
        //value25 = 0;
        //dir25 = null;
        loc25 = loc40.translate(3, 2);


        if (rc.onTheMap(loc25)) {
            map25 = rc.senseMapInfo(loc25);
        } else {
            map25 = null;
        }
        
            
        //value55 = 0;
        //dir55 = null;
        loc55 = loc40.translate(-3, -2);


        
        
            
        //value61 = 0;
        //dir61 = null;
        loc61 = loc40.translate(3, -2);


        
        
            
        //value65 = 0;
        //dir65 = null;
        loc65 = loc40.translate(-2, -3);


        
        
            
        //value69 = 0;
        //dir69 = null;
        loc69 = loc40.translate(2, -3);


        
        
            
        //value4 = 0;
        //dir4 = null;
        loc4 = loc40.translate(0, 4);


        if (rc.onTheMap(loc4)) {
            map4 = rc.senseMapInfo(loc4);
        } else {
            map4 = null;
        }
        
            
        //value36 = 0;
        //dir36 = null;
        loc36 = loc40.translate(-4, 0);


        
        
            
        //value44 = 0;
        //dir44 = null;
        loc44 = loc40.translate(4, 0);


        if (rc.onTheMap(loc44)) {
            map44 = rc.senseMapInfo(loc44);
        } else {
            map44 = null;
        }
        
            
        //value76 = 0;
        //dir76 = null;
        loc76 = loc40.translate(0, -4);


        
        
            
        //value3 = 0;
        //dir3 = null;
        loc3 = loc40.translate(-1, 4);


        
        
            
        //value5 = 0;
        //dir5 = null;
        loc5 = loc40.translate(1, 4);


        if (rc.onTheMap(loc5)) {
            map5 = rc.senseMapInfo(loc5);
        } else {
            map5 = null;
        }
        
            
        //value27 = 0;
        //dir27 = null;
        loc27 = loc40.translate(-4, 1);


        
        
            
        //value35 = 0;
        //dir35 = null;
        loc35 = loc40.translate(4, 1);


        if (rc.onTheMap(loc35)) {
            map35 = rc.senseMapInfo(loc35);
        } else {
            map35 = null;
        }
        
            
        //value45 = 0;
        //dir45 = null;
        loc45 = loc40.translate(-4, -1);


        
        
            
        //value53 = 0;
        //dir53 = null;
        loc53 = loc40.translate(4, -1);


        
        
            
        //value75 = 0;
        //dir75 = null;
        loc75 = loc40.translate(-1, -4);


        
        
            
        //value77 = 0;
        //dir77 = null;
        loc77 = loc40.translate(1, -4);


        
        
            
        //value10 = 0;
        //dir10 = null;
        loc10 = loc40.translate(-3, 3);


        
        
            
        //value16 = 0;
        //dir16 = null;
        loc16 = loc40.translate(3, 3);


        if (rc.onTheMap(loc16)) {
            map16 = rc.senseMapInfo(loc16);
        } else {
            map16 = null;
        }
        
            
        //value64 = 0;
        //dir64 = null;
        loc64 = loc40.translate(-3, -3);


        
        
            
        //value70 = 0;
        //dir70 = null;
        loc70 = loc40.translate(3, -3);


        
        
            
        //value2 = 0;
        //dir2 = null;
        loc2 = loc40.translate(-2, 4);


        
        
            
        //value6 = 0;
        //dir6 = null;
        loc6 = loc40.translate(2, 4);


        if (rc.onTheMap(loc6)) {
            map6 = rc.senseMapInfo(loc6);
        } else {
            map6 = null;
        }
        
            
        //value18 = 0;
        //dir18 = null;
        loc18 = loc40.translate(-4, 2);


        
        
            
        //value26 = 0;
        //dir26 = null;
        loc26 = loc40.translate(4, 2);


        if (rc.onTheMap(loc26)) {
            map26 = rc.senseMapInfo(loc26);
        } else {
            map26 = null;
        }
        
            
        //value54 = 0;
        //dir54 = null;
        loc54 = loc40.translate(-4, -2);


        
        
            
        //value62 = 0;
        //dir62 = null;
        loc62 = loc40.translate(4, -2);


        
        
            
        //value74 = 0;
        //dir74 = null;
        loc74 = loc40.translate(-2, -4);


        
        
            
        //value78 = 0;
        //dir78 = null;
        loc78 = loc40.translate(2, -4);


        
        
        } else {
            
        //value40 = 0;
        //dir40 = null;
        loc40 = loc40.translate(0, 0);


        if (rc.onTheMap(loc40)) {
            map40 = rc.senseMapInfo(loc40);
        } else {
            map40 = null;
        }
        
            
        //value31 = 0;
        //dir31 = null;
        loc31 = loc40.translate(0, 1);


        if (rc.onTheMap(loc31)) {
            map31 = rc.senseMapInfo(loc31);
        } else {
            map31 = null;
        }
        
            
        //value39 = 0;
        //dir39 = null;
        loc39 = loc40.translate(-1, 0);


        
        
            
        //value41 = 0;
        //dir41 = null;
        loc41 = loc40.translate(1, 0);


        if (rc.onTheMap(loc41)) {
            map41 = rc.senseMapInfo(loc41);
        } else {
            map41 = null;
        }
        
            
        //value49 = 0;
        //dir49 = null;
        loc49 = loc40.translate(0, -1);


        
        
            
        //value30 = 0;
        //dir30 = null;
        loc30 = loc40.translate(-1, 1);


        
        
            
        //value32 = 0;
        //dir32 = null;
        loc32 = loc40.translate(1, 1);


        if (rc.onTheMap(loc32)) {
            map32 = rc.senseMapInfo(loc32);
        } else {
            map32 = null;
        }
        
            
        //value48 = 0;
        //dir48 = null;
        loc48 = loc40.translate(-1, -1);


        
        
            
        //value50 = 0;
        //dir50 = null;
        loc50 = loc40.translate(1, -1);


        
        
            
        //value22 = 0;
        //dir22 = null;
        loc22 = loc40.translate(0, 2);


        if (rc.onTheMap(loc22)) {
            map22 = rc.senseMapInfo(loc22);
        } else {
            map22 = null;
        }
        
            
        //value38 = 0;
        //dir38 = null;
        loc38 = loc40.translate(-2, 0);


        
        
            
        //value42 = 0;
        //dir42 = null;
        loc42 = loc40.translate(2, 0);


        if (rc.onTheMap(loc42)) {
            map42 = rc.senseMapInfo(loc42);
        } else {
            map42 = null;
        }
        
            
        //value58 = 0;
        //dir58 = null;
        loc58 = loc40.translate(0, -2);


        
        
            
        //value21 = 0;
        //dir21 = null;
        loc21 = loc40.translate(-1, 2);


        
        
            
        //value23 = 0;
        //dir23 = null;
        loc23 = loc40.translate(1, 2);


        if (rc.onTheMap(loc23)) {
            map23 = rc.senseMapInfo(loc23);
        } else {
            map23 = null;
        }
        
            
        //value29 = 0;
        //dir29 = null;
        loc29 = loc40.translate(-2, 1);


        
        
            
        //value33 = 0;
        //dir33 = null;
        loc33 = loc40.translate(2, 1);


        if (rc.onTheMap(loc33)) {
            map33 = rc.senseMapInfo(loc33);
        } else {
            map33 = null;
        }
        
            
        //value47 = 0;
        //dir47 = null;
        loc47 = loc40.translate(-2, -1);


        
        
            
        //value51 = 0;
        //dir51 = null;
        loc51 = loc40.translate(2, -1);


        
        
            
        //value57 = 0;
        //dir57 = null;
        loc57 = loc40.translate(-1, -2);


        
        
            
        //value59 = 0;
        //dir59 = null;
        loc59 = loc40.translate(1, -2);


        
        
            
        //value20 = 0;
        //dir20 = null;
        loc20 = loc40.translate(-2, 2);


        
        
            
        //value24 = 0;
        //dir24 = null;
        loc24 = loc40.translate(2, 2);


        if (rc.onTheMap(loc24)) {
            map24 = rc.senseMapInfo(loc24);
        } else {
            map24 = null;
        }
        
            
        //value56 = 0;
        //dir56 = null;
        loc56 = loc40.translate(-2, -2);


        
        
            
        //value60 = 0;
        //dir60 = null;
        loc60 = loc40.translate(2, -2);


        
        
            
        //value13 = 0;
        //dir13 = null;
        loc13 = loc40.translate(0, 3);


        if (rc.onTheMap(loc13)) {
            map13 = rc.senseMapInfo(loc13);
        } else {
            map13 = null;
        }
        
            
        //value37 = 0;
        //dir37 = null;
        loc37 = loc40.translate(-3, 0);


        
        
            
        //value43 = 0;
        //dir43 = null;
        loc43 = loc40.translate(3, 0);


        if (rc.onTheMap(loc43)) {
            map43 = rc.senseMapInfo(loc43);
        } else {
            map43 = null;
        }
        
            
        //value67 = 0;
        //dir67 = null;
        loc67 = loc40.translate(0, -3);


        
        
            
        //value12 = 0;
        //dir12 = null;
        loc12 = loc40.translate(-1, 3);


        
        
            
        //value14 = 0;
        //dir14 = null;
        loc14 = loc40.translate(1, 3);


        if (rc.onTheMap(loc14)) {
            map14 = rc.senseMapInfo(loc14);
        } else {
            map14 = null;
        }
        
            
        //value28 = 0;
        //dir28 = null;
        loc28 = loc40.translate(-3, 1);


        
        
            
        //value34 = 0;
        //dir34 = null;
        loc34 = loc40.translate(3, 1);


        if (rc.onTheMap(loc34)) {
            map34 = rc.senseMapInfo(loc34);
        } else {
            map34 = null;
        }
        
            
        //value46 = 0;
        //dir46 = null;
        loc46 = loc40.translate(-3, -1);


        
        
            
        //value52 = 0;
        //dir52 = null;
        loc52 = loc40.translate(3, -1);


        
        
            
        //value66 = 0;
        //dir66 = null;
        loc66 = loc40.translate(-1, -3);


        
        
            
        //value68 = 0;
        //dir68 = null;
        loc68 = loc40.translate(1, -3);


        
        
            
        //value11 = 0;
        //dir11 = null;
        loc11 = loc40.translate(-2, 3);


        
        
            
        //value15 = 0;
        //dir15 = null;
        loc15 = loc40.translate(2, 3);


        if (rc.onTheMap(loc15)) {
            map15 = rc.senseMapInfo(loc15);
        } else {
            map15 = null;
        }
        
            
        //value19 = 0;
        //dir19 = null;
        loc19 = loc40.translate(-3, 2);


        
        
            
        //value25 = 0;
        //dir25 = null;
        loc25 = loc40.translate(3, 2);


        if (rc.onTheMap(loc25)) {
            map25 = rc.senseMapInfo(loc25);
        } else {
            map25 = null;
        }
        
            
        //value55 = 0;
        //dir55 = null;
        loc55 = loc40.translate(-3, -2);


        
        
            
        //value61 = 0;
        //dir61 = null;
        loc61 = loc40.translate(3, -2);


        
        
            
        //value65 = 0;
        //dir65 = null;
        loc65 = loc40.translate(-2, -3);


        
        
            
        //value69 = 0;
        //dir69 = null;
        loc69 = loc40.translate(2, -3);


        
        
            
        //value4 = 0;
        //dir4 = null;
        loc4 = loc40.translate(0, 4);


        if (rc.onTheMap(loc4)) {
            map4 = rc.senseMapInfo(loc4);
        } else {
            map4 = null;
        }
        
            
        //value36 = 0;
        //dir36 = null;
        loc36 = loc40.translate(-4, 0);


        
        
            
        //value44 = 0;
        //dir44 = null;
        loc44 = loc40.translate(4, 0);


        if (rc.onTheMap(loc44)) {
            map44 = rc.senseMapInfo(loc44);
        } else {
            map44 = null;
        }
        
            
        //value76 = 0;
        //dir76 = null;
        loc76 = loc40.translate(0, -4);


        
        
            
        //value3 = 0;
        //dir3 = null;
        loc3 = loc40.translate(-1, 4);


        
        
            
        //value5 = 0;
        //dir5 = null;
        loc5 = loc40.translate(1, 4);


        if (rc.onTheMap(loc5)) {
            map5 = rc.senseMapInfo(loc5);
        } else {
            map5 = null;
        }
        
            
        //value27 = 0;
        //dir27 = null;
        loc27 = loc40.translate(-4, 1);


        
        
            
        //value35 = 0;
        //dir35 = null;
        loc35 = loc40.translate(4, 1);


        if (rc.onTheMap(loc35)) {
            map35 = rc.senseMapInfo(loc35);
        } else {
            map35 = null;
        }
        
            
        //value45 = 0;
        //dir45 = null;
        loc45 = loc40.translate(-4, -1);


        
        
            
        //value53 = 0;
        //dir53 = null;
        loc53 = loc40.translate(4, -1);


        
        
            
        //value75 = 0;
        //dir75 = null;
        loc75 = loc40.translate(-1, -4);


        
        
            
        //value77 = 0;
        //dir77 = null;
        loc77 = loc40.translate(1, -4);


        
        
            
        //value10 = 0;
        //dir10 = null;
        loc10 = loc40.translate(-3, 3);


        
        
            
        //value16 = 0;
        //dir16 = null;
        loc16 = loc40.translate(3, 3);


        if (rc.onTheMap(loc16)) {
            map16 = rc.senseMapInfo(loc16);
        } else {
            map16 = null;
        }
        
            
        //value64 = 0;
        //dir64 = null;
        loc64 = loc40.translate(-3, -3);


        
        
            
        //value70 = 0;
        //dir70 = null;
        loc70 = loc40.translate(3, -3);


        
        
            
        //value2 = 0;
        //dir2 = null;
        loc2 = loc40.translate(-2, 4);


        
        
            
        //value6 = 0;
        //dir6 = null;
        loc6 = loc40.translate(2, 4);


        if (rc.onTheMap(loc6)) {
            map6 = rc.senseMapInfo(loc6);
        } else {
            map6 = null;
        }
        
            
        //value18 = 0;
        //dir18 = null;
        loc18 = loc40.translate(-4, 2);


        
        
            
        //value26 = 0;
        //dir26 = null;
        loc26 = loc40.translate(4, 2);


        if (rc.onTheMap(loc26)) {
            map26 = rc.senseMapInfo(loc26);
        } else {
            map26 = null;
        }
        
            
        //value54 = 0;
        //dir54 = null;
        loc54 = loc40.translate(-4, -2);


        
        
            
        //value62 = 0;
        //dir62 = null;
        loc62 = loc40.translate(4, -2);


        
        
            
        //value74 = 0;
        //dir74 = null;
        loc74 = loc40.translate(-2, -4);


        
        
            
        //value78 = 0;
        //dir78 = null;
        loc78 = loc40.translate(2, -4);


        
        
        }
    }
    
    private static void updateGlobalVisionE() throws GameActionException {
        if (CatManager.nearestCatPart != null) {
            
        //value40 = 0;
        //dir40 = null;
        loc40 = loc40.translate(0, 0);


        if (rc.onTheMap(loc40)) {
            map40 = rc.senseMapInfo(loc40);
        } else {
            map40 = null;
        }
        
            
        //value31 = 0;
        //dir31 = null;
        loc31 = loc40.translate(0, 1);


        
        
            
        //value39 = 0;
        //dir39 = null;
        loc39 = loc40.translate(-1, 0);


        
        
            
        //value41 = 0;
        //dir41 = null;
        loc41 = loc40.translate(1, 0);


        if (rc.onTheMap(loc41)) {
            map41 = rc.senseMapInfo(loc41);
        } else {
            map41 = null;
        }
        
            
        //value49 = 0;
        //dir49 = null;
        loc49 = loc40.translate(0, -1);


        
        
            
        //value30 = 0;
        //dir30 = null;
        loc30 = loc40.translate(-1, 1);


        
        
            
        //value32 = 0;
        //dir32 = null;
        loc32 = loc40.translate(1, 1);


        if (rc.onTheMap(loc32)) {
            map32 = rc.senseMapInfo(loc32);
        } else {
            map32 = null;
        }
        
            
        //value48 = 0;
        //dir48 = null;
        loc48 = loc40.translate(-1, -1);


        
        
            
        //value50 = 0;
        //dir50 = null;
        loc50 = loc40.translate(1, -1);


        if (rc.onTheMap(loc50)) {
            map50 = rc.senseMapInfo(loc50);
        } else {
            map50 = null;
        }
        
            
        //value22 = 0;
        //dir22 = null;
        loc22 = loc40.translate(0, 2);


        
        
            
        //value38 = 0;
        //dir38 = null;
        loc38 = loc40.translate(-2, 0);


        
        
            
        //value42 = 0;
        //dir42 = null;
        loc42 = loc40.translate(2, 0);


        if (rc.onTheMap(loc42)) {
            map42 = rc.senseMapInfo(loc42);
        } else {
            map42 = null;
        }
        
            
        //value58 = 0;
        //dir58 = null;
        loc58 = loc40.translate(0, -2);


        
        
            
        //value21 = 0;
        //dir21 = null;
        loc21 = loc40.translate(-1, 2);


        
        
            
        //value23 = 0;
        //dir23 = null;
        loc23 = loc40.translate(1, 2);


        
        
            
        //value29 = 0;
        //dir29 = null;
        loc29 = loc40.translate(-2, 1);


        
        
            
        //value33 = 0;
        //dir33 = null;
        loc33 = loc40.translate(2, 1);


        if (rc.onTheMap(loc33)) {
            map33 = rc.senseMapInfo(loc33);
        } else {
            map33 = null;
        }
        
            
        //value47 = 0;
        //dir47 = null;
        loc47 = loc40.translate(-2, -1);


        
        
            
        //value51 = 0;
        //dir51 = null;
        loc51 = loc40.translate(2, -1);


        if (rc.onTheMap(loc51)) {
            map51 = rc.senseMapInfo(loc51);
        } else {
            map51 = null;
        }
        
            
        //value57 = 0;
        //dir57 = null;
        loc57 = loc40.translate(-1, -2);


        
        
            
        //value59 = 0;
        //dir59 = null;
        loc59 = loc40.translate(1, -2);


        
        
            
        //value20 = 0;
        //dir20 = null;
        loc20 = loc40.translate(-2, 2);


        
        
            
        //value24 = 0;
        //dir24 = null;
        loc24 = loc40.translate(2, 2);


        if (rc.onTheMap(loc24)) {
            map24 = rc.senseMapInfo(loc24);
        } else {
            map24 = null;
        }
        
            
        //value56 = 0;
        //dir56 = null;
        loc56 = loc40.translate(-2, -2);


        
        
            
        //value60 = 0;
        //dir60 = null;
        loc60 = loc40.translate(2, -2);


        if (rc.onTheMap(loc60)) {
            map60 = rc.senseMapInfo(loc60);
        } else {
            map60 = null;
        }
        
            
        //value13 = 0;
        //dir13 = null;
        loc13 = loc40.translate(0, 3);


        
        
            
        //value37 = 0;
        //dir37 = null;
        loc37 = loc40.translate(-3, 0);


        
        
            
        //value43 = 0;
        //dir43 = null;
        loc43 = loc40.translate(3, 0);


        if (rc.onTheMap(loc43)) {
            map43 = rc.senseMapInfo(loc43);
        } else {
            map43 = null;
        }
        
            
        //value67 = 0;
        //dir67 = null;
        loc67 = loc40.translate(0, -3);


        
        
            
        //value12 = 0;
        //dir12 = null;
        loc12 = loc40.translate(-1, 3);


        
        
            
        //value14 = 0;
        //dir14 = null;
        loc14 = loc40.translate(1, 3);


        
        
            
        //value28 = 0;
        //dir28 = null;
        loc28 = loc40.translate(-3, 1);


        
        
            
        //value34 = 0;
        //dir34 = null;
        loc34 = loc40.translate(3, 1);


        if (rc.onTheMap(loc34)) {
            map34 = rc.senseMapInfo(loc34);
        } else {
            map34 = null;
        }
        
            
        //value46 = 0;
        //dir46 = null;
        loc46 = loc40.translate(-3, -1);


        
        
            
        //value52 = 0;
        //dir52 = null;
        loc52 = loc40.translate(3, -1);


        if (rc.onTheMap(loc52)) {
            map52 = rc.senseMapInfo(loc52);
        } else {
            map52 = null;
        }
        
            
        //value66 = 0;
        //dir66 = null;
        loc66 = loc40.translate(-1, -3);


        
        
            
        //value68 = 0;
        //dir68 = null;
        loc68 = loc40.translate(1, -3);


        
        
            
        //value11 = 0;
        //dir11 = null;
        loc11 = loc40.translate(-2, 3);


        
        
            
        //value15 = 0;
        //dir15 = null;
        loc15 = loc40.translate(2, 3);


        
        
            
        //value19 = 0;
        //dir19 = null;
        loc19 = loc40.translate(-3, 2);


        
        
            
        //value25 = 0;
        //dir25 = null;
        loc25 = loc40.translate(3, 2);


        if (rc.onTheMap(loc25)) {
            map25 = rc.senseMapInfo(loc25);
        } else {
            map25 = null;
        }
        
            
        //value55 = 0;
        //dir55 = null;
        loc55 = loc40.translate(-3, -2);


        
        
            
        //value61 = 0;
        //dir61 = null;
        loc61 = loc40.translate(3, -2);


        if (rc.onTheMap(loc61)) {
            map61 = rc.senseMapInfo(loc61);
        } else {
            map61 = null;
        }
        
            
        //value65 = 0;
        //dir65 = null;
        loc65 = loc40.translate(-2, -3);


        
        
            
        //value69 = 0;
        //dir69 = null;
        loc69 = loc40.translate(2, -3);


        
        
            
        //value4 = 0;
        //dir4 = null;
        loc4 = loc40.translate(0, 4);


        
        
            
        //value36 = 0;
        //dir36 = null;
        loc36 = loc40.translate(-4, 0);


        
        
            
        //value44 = 0;
        //dir44 = null;
        loc44 = loc40.translate(4, 0);


        if (rc.onTheMap(loc44)) {
            map44 = rc.senseMapInfo(loc44);
        } else {
            map44 = null;
        }
        
            
        //value76 = 0;
        //dir76 = null;
        loc76 = loc40.translate(0, -4);


        
        
            
        //value3 = 0;
        //dir3 = null;
        loc3 = loc40.translate(-1, 4);


        
        
            
        //value5 = 0;
        //dir5 = null;
        loc5 = loc40.translate(1, 4);


        
        
            
        //value27 = 0;
        //dir27 = null;
        loc27 = loc40.translate(-4, 1);


        
        
            
        //value35 = 0;
        //dir35 = null;
        loc35 = loc40.translate(4, 1);


        if (rc.onTheMap(loc35)) {
            map35 = rc.senseMapInfo(loc35);
        } else {
            map35 = null;
        }
        
            
        //value45 = 0;
        //dir45 = null;
        loc45 = loc40.translate(-4, -1);


        
        
            
        //value53 = 0;
        //dir53 = null;
        loc53 = loc40.translate(4, -1);


        if (rc.onTheMap(loc53)) {
            map53 = rc.senseMapInfo(loc53);
        } else {
            map53 = null;
        }
        
            
        //value75 = 0;
        //dir75 = null;
        loc75 = loc40.translate(-1, -4);


        
        
            
        //value77 = 0;
        //dir77 = null;
        loc77 = loc40.translate(1, -4);


        
        
            
        //value10 = 0;
        //dir10 = null;
        loc10 = loc40.translate(-3, 3);


        
        
            
        //value16 = 0;
        //dir16 = null;
        loc16 = loc40.translate(3, 3);


        if (rc.onTheMap(loc16)) {
            map16 = rc.senseMapInfo(loc16);
        } else {
            map16 = null;
        }
        
            
        //value64 = 0;
        //dir64 = null;
        loc64 = loc40.translate(-3, -3);


        
        
            
        //value70 = 0;
        //dir70 = null;
        loc70 = loc40.translate(3, -3);


        if (rc.onTheMap(loc70)) {
            map70 = rc.senseMapInfo(loc70);
        } else {
            map70 = null;
        }
        
            
        //value2 = 0;
        //dir2 = null;
        loc2 = loc40.translate(-2, 4);


        
        
            
        //value6 = 0;
        //dir6 = null;
        loc6 = loc40.translate(2, 4);


        
        
            
        //value18 = 0;
        //dir18 = null;
        loc18 = loc40.translate(-4, 2);


        
        
            
        //value26 = 0;
        //dir26 = null;
        loc26 = loc40.translate(4, 2);


        if (rc.onTheMap(loc26)) {
            map26 = rc.senseMapInfo(loc26);
        } else {
            map26 = null;
        }
        
            
        //value54 = 0;
        //dir54 = null;
        loc54 = loc40.translate(-4, -2);


        
        
            
        //value62 = 0;
        //dir62 = null;
        loc62 = loc40.translate(4, -2);


        if (rc.onTheMap(loc62)) {
            map62 = rc.senseMapInfo(loc62);
        } else {
            map62 = null;
        }
        
            
        //value74 = 0;
        //dir74 = null;
        loc74 = loc40.translate(-2, -4);


        
        
            
        //value78 = 0;
        //dir78 = null;
        loc78 = loc40.translate(2, -4);


        
        
        } else {
            
        //value40 = 0;
        //dir40 = null;
        loc40 = loc40.translate(0, 0);


        if (rc.onTheMap(loc40)) {
            map40 = rc.senseMapInfo(loc40);
        } else {
            map40 = null;
        }
        
            
        //value31 = 0;
        //dir31 = null;
        loc31 = loc40.translate(0, 1);


        
        
            
        //value39 = 0;
        //dir39 = null;
        loc39 = loc40.translate(-1, 0);


        
        
            
        //value41 = 0;
        //dir41 = null;
        loc41 = loc40.translate(1, 0);


        if (rc.onTheMap(loc41)) {
            map41 = rc.senseMapInfo(loc41);
        } else {
            map41 = null;
        }
        
            
        //value49 = 0;
        //dir49 = null;
        loc49 = loc40.translate(0, -1);


        
        
            
        //value30 = 0;
        //dir30 = null;
        loc30 = loc40.translate(-1, 1);


        
        
            
        //value32 = 0;
        //dir32 = null;
        loc32 = loc40.translate(1, 1);


        if (rc.onTheMap(loc32)) {
            map32 = rc.senseMapInfo(loc32);
        } else {
            map32 = null;
        }
        
            
        //value48 = 0;
        //dir48 = null;
        loc48 = loc40.translate(-1, -1);


        
        
            
        //value50 = 0;
        //dir50 = null;
        loc50 = loc40.translate(1, -1);


        if (rc.onTheMap(loc50)) {
            map50 = rc.senseMapInfo(loc50);
        } else {
            map50 = null;
        }
        
            
        //value22 = 0;
        //dir22 = null;
        loc22 = loc40.translate(0, 2);


        
        
            
        //value38 = 0;
        //dir38 = null;
        loc38 = loc40.translate(-2, 0);


        
        
            
        //value42 = 0;
        //dir42 = null;
        loc42 = loc40.translate(2, 0);


        if (rc.onTheMap(loc42)) {
            map42 = rc.senseMapInfo(loc42);
        } else {
            map42 = null;
        }
        
            
        //value58 = 0;
        //dir58 = null;
        loc58 = loc40.translate(0, -2);


        
        
            
        //value21 = 0;
        //dir21 = null;
        loc21 = loc40.translate(-1, 2);


        
        
            
        //value23 = 0;
        //dir23 = null;
        loc23 = loc40.translate(1, 2);


        
        
            
        //value29 = 0;
        //dir29 = null;
        loc29 = loc40.translate(-2, 1);


        
        
            
        //value33 = 0;
        //dir33 = null;
        loc33 = loc40.translate(2, 1);


        if (rc.onTheMap(loc33)) {
            map33 = rc.senseMapInfo(loc33);
        } else {
            map33 = null;
        }
        
            
        //value47 = 0;
        //dir47 = null;
        loc47 = loc40.translate(-2, -1);


        
        
            
        //value51 = 0;
        //dir51 = null;
        loc51 = loc40.translate(2, -1);


        if (rc.onTheMap(loc51)) {
            map51 = rc.senseMapInfo(loc51);
        } else {
            map51 = null;
        }
        
            
        //value57 = 0;
        //dir57 = null;
        loc57 = loc40.translate(-1, -2);


        
        
            
        //value59 = 0;
        //dir59 = null;
        loc59 = loc40.translate(1, -2);


        
        
            
        //value20 = 0;
        //dir20 = null;
        loc20 = loc40.translate(-2, 2);


        
        
            
        //value24 = 0;
        //dir24 = null;
        loc24 = loc40.translate(2, 2);


        if (rc.onTheMap(loc24)) {
            map24 = rc.senseMapInfo(loc24);
        } else {
            map24 = null;
        }
        
            
        //value56 = 0;
        //dir56 = null;
        loc56 = loc40.translate(-2, -2);


        
        
            
        //value60 = 0;
        //dir60 = null;
        loc60 = loc40.translate(2, -2);


        if (rc.onTheMap(loc60)) {
            map60 = rc.senseMapInfo(loc60);
        } else {
            map60 = null;
        }
        
            
        //value13 = 0;
        //dir13 = null;
        loc13 = loc40.translate(0, 3);


        
        
            
        //value37 = 0;
        //dir37 = null;
        loc37 = loc40.translate(-3, 0);


        
        
            
        //value43 = 0;
        //dir43 = null;
        loc43 = loc40.translate(3, 0);


        if (rc.onTheMap(loc43)) {
            map43 = rc.senseMapInfo(loc43);
        } else {
            map43 = null;
        }
        
            
        //value67 = 0;
        //dir67 = null;
        loc67 = loc40.translate(0, -3);


        
        
            
        //value12 = 0;
        //dir12 = null;
        loc12 = loc40.translate(-1, 3);


        
        
            
        //value14 = 0;
        //dir14 = null;
        loc14 = loc40.translate(1, 3);


        
        
            
        //value28 = 0;
        //dir28 = null;
        loc28 = loc40.translate(-3, 1);


        
        
            
        //value34 = 0;
        //dir34 = null;
        loc34 = loc40.translate(3, 1);


        if (rc.onTheMap(loc34)) {
            map34 = rc.senseMapInfo(loc34);
        } else {
            map34 = null;
        }
        
            
        //value46 = 0;
        //dir46 = null;
        loc46 = loc40.translate(-3, -1);


        
        
            
        //value52 = 0;
        //dir52 = null;
        loc52 = loc40.translate(3, -1);


        if (rc.onTheMap(loc52)) {
            map52 = rc.senseMapInfo(loc52);
        } else {
            map52 = null;
        }
        
            
        //value66 = 0;
        //dir66 = null;
        loc66 = loc40.translate(-1, -3);


        
        
            
        //value68 = 0;
        //dir68 = null;
        loc68 = loc40.translate(1, -3);


        
        
            
        //value11 = 0;
        //dir11 = null;
        loc11 = loc40.translate(-2, 3);


        
        
            
        //value15 = 0;
        //dir15 = null;
        loc15 = loc40.translate(2, 3);


        
        
            
        //value19 = 0;
        //dir19 = null;
        loc19 = loc40.translate(-3, 2);


        
        
            
        //value25 = 0;
        //dir25 = null;
        loc25 = loc40.translate(3, 2);


        if (rc.onTheMap(loc25)) {
            map25 = rc.senseMapInfo(loc25);
        } else {
            map25 = null;
        }
        
            
        //value55 = 0;
        //dir55 = null;
        loc55 = loc40.translate(-3, -2);


        
        
            
        //value61 = 0;
        //dir61 = null;
        loc61 = loc40.translate(3, -2);


        if (rc.onTheMap(loc61)) {
            map61 = rc.senseMapInfo(loc61);
        } else {
            map61 = null;
        }
        
            
        //value65 = 0;
        //dir65 = null;
        loc65 = loc40.translate(-2, -3);


        
        
            
        //value69 = 0;
        //dir69 = null;
        loc69 = loc40.translate(2, -3);


        
        
            
        //value4 = 0;
        //dir4 = null;
        loc4 = loc40.translate(0, 4);


        
        
            
        //value36 = 0;
        //dir36 = null;
        loc36 = loc40.translate(-4, 0);


        
        
            
        //value44 = 0;
        //dir44 = null;
        loc44 = loc40.translate(4, 0);


        if (rc.onTheMap(loc44)) {
            map44 = rc.senseMapInfo(loc44);
        } else {
            map44 = null;
        }
        
            
        //value76 = 0;
        //dir76 = null;
        loc76 = loc40.translate(0, -4);


        
        
            
        //value3 = 0;
        //dir3 = null;
        loc3 = loc40.translate(-1, 4);


        
        
            
        //value5 = 0;
        //dir5 = null;
        loc5 = loc40.translate(1, 4);


        
        
            
        //value27 = 0;
        //dir27 = null;
        loc27 = loc40.translate(-4, 1);


        
        
            
        //value35 = 0;
        //dir35 = null;
        loc35 = loc40.translate(4, 1);


        if (rc.onTheMap(loc35)) {
            map35 = rc.senseMapInfo(loc35);
        } else {
            map35 = null;
        }
        
            
        //value45 = 0;
        //dir45 = null;
        loc45 = loc40.translate(-4, -1);


        
        
            
        //value53 = 0;
        //dir53 = null;
        loc53 = loc40.translate(4, -1);


        if (rc.onTheMap(loc53)) {
            map53 = rc.senseMapInfo(loc53);
        } else {
            map53 = null;
        }
        
            
        //value75 = 0;
        //dir75 = null;
        loc75 = loc40.translate(-1, -4);


        
        
            
        //value77 = 0;
        //dir77 = null;
        loc77 = loc40.translate(1, -4);


        
        
            
        //value10 = 0;
        //dir10 = null;
        loc10 = loc40.translate(-3, 3);


        
        
            
        //value16 = 0;
        //dir16 = null;
        loc16 = loc40.translate(3, 3);


        if (rc.onTheMap(loc16)) {
            map16 = rc.senseMapInfo(loc16);
        } else {
            map16 = null;
        }
        
            
        //value64 = 0;
        //dir64 = null;
        loc64 = loc40.translate(-3, -3);


        
        
            
        //value70 = 0;
        //dir70 = null;
        loc70 = loc40.translate(3, -3);


        if (rc.onTheMap(loc70)) {
            map70 = rc.senseMapInfo(loc70);
        } else {
            map70 = null;
        }
        
            
        //value2 = 0;
        //dir2 = null;
        loc2 = loc40.translate(-2, 4);


        
        
            
        //value6 = 0;
        //dir6 = null;
        loc6 = loc40.translate(2, 4);


        
        
            
        //value18 = 0;
        //dir18 = null;
        loc18 = loc40.translate(-4, 2);


        
        
            
        //value26 = 0;
        //dir26 = null;
        loc26 = loc40.translate(4, 2);


        if (rc.onTheMap(loc26)) {
            map26 = rc.senseMapInfo(loc26);
        } else {
            map26 = null;
        }
        
            
        //value54 = 0;
        //dir54 = null;
        loc54 = loc40.translate(-4, -2);


        
        
            
        //value62 = 0;
        //dir62 = null;
        loc62 = loc40.translate(4, -2);


        if (rc.onTheMap(loc62)) {
            map62 = rc.senseMapInfo(loc62);
        } else {
            map62 = null;
        }
        
            
        //value74 = 0;
        //dir74 = null;
        loc74 = loc40.translate(-2, -4);


        
        
            
        //value78 = 0;
        //dir78 = null;
        loc78 = loc40.translate(2, -4);


        
        
        }
    }
    
    private static void updateGlobalVisionSE() throws GameActionException {
        if (CatManager.nearestCatPart != null) {
            
        //value40 = 0;
        //dir40 = null;
        loc40 = loc40.translate(0, 0);


        if (rc.onTheMap(loc40)) {
            map40 = rc.senseMapInfo(loc40);
        } else {
            map40 = null;
        }
        
            
        //value31 = 0;
        //dir31 = null;
        loc31 = loc40.translate(0, 1);


        
        
            
        //value39 = 0;
        //dir39 = null;
        loc39 = loc40.translate(-1, 0);


        
        
            
        //value41 = 0;
        //dir41 = null;
        loc41 = loc40.translate(1, 0);


        if (rc.onTheMap(loc41)) {
            map41 = rc.senseMapInfo(loc41);
        } else {
            map41 = null;
        }
        
            
        //value49 = 0;
        //dir49 = null;
        loc49 = loc40.translate(0, -1);


        if (rc.onTheMap(loc49)) {
            map49 = rc.senseMapInfo(loc49);
        } else {
            map49 = null;
        }
        
            
        //value30 = 0;
        //dir30 = null;
        loc30 = loc40.translate(-1, 1);


        
        
            
        //value32 = 0;
        //dir32 = null;
        loc32 = loc40.translate(1, 1);


        
        
            
        //value48 = 0;
        //dir48 = null;
        loc48 = loc40.translate(-1, -1);


        
        
            
        //value50 = 0;
        //dir50 = null;
        loc50 = loc40.translate(1, -1);


        if (rc.onTheMap(loc50)) {
            map50 = rc.senseMapInfo(loc50);
        } else {
            map50 = null;
        }
        
            
        //value22 = 0;
        //dir22 = null;
        loc22 = loc40.translate(0, 2);


        
        
            
        //value38 = 0;
        //dir38 = null;
        loc38 = loc40.translate(-2, 0);


        
        
            
        //value42 = 0;
        //dir42 = null;
        loc42 = loc40.translate(2, 0);


        if (rc.onTheMap(loc42)) {
            map42 = rc.senseMapInfo(loc42);
        } else {
            map42 = null;
        }
        
            
        //value58 = 0;
        //dir58 = null;
        loc58 = loc40.translate(0, -2);


        if (rc.onTheMap(loc58)) {
            map58 = rc.senseMapInfo(loc58);
        } else {
            map58 = null;
        }
        
            
        //value21 = 0;
        //dir21 = null;
        loc21 = loc40.translate(-1, 2);


        
        
            
        //value23 = 0;
        //dir23 = null;
        loc23 = loc40.translate(1, 2);


        
        
            
        //value29 = 0;
        //dir29 = null;
        loc29 = loc40.translate(-2, 1);


        
        
            
        //value33 = 0;
        //dir33 = null;
        loc33 = loc40.translate(2, 1);


        
        
            
        //value47 = 0;
        //dir47 = null;
        loc47 = loc40.translate(-2, -1);


        
        
            
        //value51 = 0;
        //dir51 = null;
        loc51 = loc40.translate(2, -1);


        if (rc.onTheMap(loc51)) {
            map51 = rc.senseMapInfo(loc51);
        } else {
            map51 = null;
        }
        
            
        //value57 = 0;
        //dir57 = null;
        loc57 = loc40.translate(-1, -2);


        
        
            
        //value59 = 0;
        //dir59 = null;
        loc59 = loc40.translate(1, -2);


        if (rc.onTheMap(loc59)) {
            map59 = rc.senseMapInfo(loc59);
        } else {
            map59 = null;
        }
        
            
        //value20 = 0;
        //dir20 = null;
        loc20 = loc40.translate(-2, 2);


        
        
            
        //value24 = 0;
        //dir24 = null;
        loc24 = loc40.translate(2, 2);


        
        
            
        //value56 = 0;
        //dir56 = null;
        loc56 = loc40.translate(-2, -2);


        
        
            
        //value60 = 0;
        //dir60 = null;
        loc60 = loc40.translate(2, -2);


        if (rc.onTheMap(loc60)) {
            map60 = rc.senseMapInfo(loc60);
        } else {
            map60 = null;
        }
        
            
        //value13 = 0;
        //dir13 = null;
        loc13 = loc40.translate(0, 3);


        
        
            
        //value37 = 0;
        //dir37 = null;
        loc37 = loc40.translate(-3, 0);


        
        
            
        //value43 = 0;
        //dir43 = null;
        loc43 = loc40.translate(3, 0);


        if (rc.onTheMap(loc43)) {
            map43 = rc.senseMapInfo(loc43);
        } else {
            map43 = null;
        }
        
            
        //value67 = 0;
        //dir67 = null;
        loc67 = loc40.translate(0, -3);


        if (rc.onTheMap(loc67)) {
            map67 = rc.senseMapInfo(loc67);
        } else {
            map67 = null;
        }
        
            
        //value12 = 0;
        //dir12 = null;
        loc12 = loc40.translate(-1, 3);


        
        
            
        //value14 = 0;
        //dir14 = null;
        loc14 = loc40.translate(1, 3);


        
        
            
        //value28 = 0;
        //dir28 = null;
        loc28 = loc40.translate(-3, 1);


        
        
            
        //value34 = 0;
        //dir34 = null;
        loc34 = loc40.translate(3, 1);


        
        
            
        //value46 = 0;
        //dir46 = null;
        loc46 = loc40.translate(-3, -1);


        
        
            
        //value52 = 0;
        //dir52 = null;
        loc52 = loc40.translate(3, -1);


        if (rc.onTheMap(loc52)) {
            map52 = rc.senseMapInfo(loc52);
        } else {
            map52 = null;
        }
        
            
        //value66 = 0;
        //dir66 = null;
        loc66 = loc40.translate(-1, -3);


        
        
            
        //value68 = 0;
        //dir68 = null;
        loc68 = loc40.translate(1, -3);


        if (rc.onTheMap(loc68)) {
            map68 = rc.senseMapInfo(loc68);
        } else {
            map68 = null;
        }
        
            
        //value11 = 0;
        //dir11 = null;
        loc11 = loc40.translate(-2, 3);


        
        
            
        //value15 = 0;
        //dir15 = null;
        loc15 = loc40.translate(2, 3);


        
        
            
        //value19 = 0;
        //dir19 = null;
        loc19 = loc40.translate(-3, 2);


        
        
            
        //value25 = 0;
        //dir25 = null;
        loc25 = loc40.translate(3, 2);


        
        
            
        //value55 = 0;
        //dir55 = null;
        loc55 = loc40.translate(-3, -2);


        
        
            
        //value61 = 0;
        //dir61 = null;
        loc61 = loc40.translate(3, -2);


        if (rc.onTheMap(loc61)) {
            map61 = rc.senseMapInfo(loc61);
        } else {
            map61 = null;
        }
        
            
        //value65 = 0;
        //dir65 = null;
        loc65 = loc40.translate(-2, -3);


        
        
            
        //value69 = 0;
        //dir69 = null;
        loc69 = loc40.translate(2, -3);


        if (rc.onTheMap(loc69)) {
            map69 = rc.senseMapInfo(loc69);
        } else {
            map69 = null;
        }
        
            
        //value4 = 0;
        //dir4 = null;
        loc4 = loc40.translate(0, 4);


        
        
            
        //value36 = 0;
        //dir36 = null;
        loc36 = loc40.translate(-4, 0);


        
        
            
        //value44 = 0;
        //dir44 = null;
        loc44 = loc40.translate(4, 0);


        if (rc.onTheMap(loc44)) {
            map44 = rc.senseMapInfo(loc44);
        } else {
            map44 = null;
        }
        
            
        //value76 = 0;
        //dir76 = null;
        loc76 = loc40.translate(0, -4);


        if (rc.onTheMap(loc76)) {
            map76 = rc.senseMapInfo(loc76);
        } else {
            map76 = null;
        }
        
            
        //value3 = 0;
        //dir3 = null;
        loc3 = loc40.translate(-1, 4);


        
        
            
        //value5 = 0;
        //dir5 = null;
        loc5 = loc40.translate(1, 4);


        
        
            
        //value27 = 0;
        //dir27 = null;
        loc27 = loc40.translate(-4, 1);


        
        
            
        //value35 = 0;
        //dir35 = null;
        loc35 = loc40.translate(4, 1);


        
        
            
        //value45 = 0;
        //dir45 = null;
        loc45 = loc40.translate(-4, -1);


        
        
            
        //value53 = 0;
        //dir53 = null;
        loc53 = loc40.translate(4, -1);


        if (rc.onTheMap(loc53)) {
            map53 = rc.senseMapInfo(loc53);
        } else {
            map53 = null;
        }
        
            
        //value75 = 0;
        //dir75 = null;
        loc75 = loc40.translate(-1, -4);


        
        
            
        //value77 = 0;
        //dir77 = null;
        loc77 = loc40.translate(1, -4);


        if (rc.onTheMap(loc77)) {
            map77 = rc.senseMapInfo(loc77);
        } else {
            map77 = null;
        }
        
            
        //value10 = 0;
        //dir10 = null;
        loc10 = loc40.translate(-3, 3);


        
        
            
        //value16 = 0;
        //dir16 = null;
        loc16 = loc40.translate(3, 3);


        
        
            
        //value64 = 0;
        //dir64 = null;
        loc64 = loc40.translate(-3, -3);


        
        
            
        //value70 = 0;
        //dir70 = null;
        loc70 = loc40.translate(3, -3);


        if (rc.onTheMap(loc70)) {
            map70 = rc.senseMapInfo(loc70);
        } else {
            map70 = null;
        }
        
            
        //value2 = 0;
        //dir2 = null;
        loc2 = loc40.translate(-2, 4);


        
        
            
        //value6 = 0;
        //dir6 = null;
        loc6 = loc40.translate(2, 4);


        
        
            
        //value18 = 0;
        //dir18 = null;
        loc18 = loc40.translate(-4, 2);


        
        
            
        //value26 = 0;
        //dir26 = null;
        loc26 = loc40.translate(4, 2);


        
        
            
        //value54 = 0;
        //dir54 = null;
        loc54 = loc40.translate(-4, -2);


        
        
            
        //value62 = 0;
        //dir62 = null;
        loc62 = loc40.translate(4, -2);


        if (rc.onTheMap(loc62)) {
            map62 = rc.senseMapInfo(loc62);
        } else {
            map62 = null;
        }
        
            
        //value74 = 0;
        //dir74 = null;
        loc74 = loc40.translate(-2, -4);


        
        
            
        //value78 = 0;
        //dir78 = null;
        loc78 = loc40.translate(2, -4);


        if (rc.onTheMap(loc78)) {
            map78 = rc.senseMapInfo(loc78);
        } else {
            map78 = null;
        }
        
        } else {
            
        //value40 = 0;
        //dir40 = null;
        loc40 = loc40.translate(0, 0);


        if (rc.onTheMap(loc40)) {
            map40 = rc.senseMapInfo(loc40);
        } else {
            map40 = null;
        }
        
            
        //value31 = 0;
        //dir31 = null;
        loc31 = loc40.translate(0, 1);


        
        
            
        //value39 = 0;
        //dir39 = null;
        loc39 = loc40.translate(-1, 0);


        
        
            
        //value41 = 0;
        //dir41 = null;
        loc41 = loc40.translate(1, 0);


        if (rc.onTheMap(loc41)) {
            map41 = rc.senseMapInfo(loc41);
        } else {
            map41 = null;
        }
        
            
        //value49 = 0;
        //dir49 = null;
        loc49 = loc40.translate(0, -1);


        if (rc.onTheMap(loc49)) {
            map49 = rc.senseMapInfo(loc49);
        } else {
            map49 = null;
        }
        
            
        //value30 = 0;
        //dir30 = null;
        loc30 = loc40.translate(-1, 1);


        
        
            
        //value32 = 0;
        //dir32 = null;
        loc32 = loc40.translate(1, 1);


        
        
            
        //value48 = 0;
        //dir48 = null;
        loc48 = loc40.translate(-1, -1);


        
        
            
        //value50 = 0;
        //dir50 = null;
        loc50 = loc40.translate(1, -1);


        if (rc.onTheMap(loc50)) {
            map50 = rc.senseMapInfo(loc50);
        } else {
            map50 = null;
        }
        
            
        //value22 = 0;
        //dir22 = null;
        loc22 = loc40.translate(0, 2);


        
        
            
        //value38 = 0;
        //dir38 = null;
        loc38 = loc40.translate(-2, 0);


        
        
            
        //value42 = 0;
        //dir42 = null;
        loc42 = loc40.translate(2, 0);


        if (rc.onTheMap(loc42)) {
            map42 = rc.senseMapInfo(loc42);
        } else {
            map42 = null;
        }
        
            
        //value58 = 0;
        //dir58 = null;
        loc58 = loc40.translate(0, -2);


        if (rc.onTheMap(loc58)) {
            map58 = rc.senseMapInfo(loc58);
        } else {
            map58 = null;
        }
        
            
        //value21 = 0;
        //dir21 = null;
        loc21 = loc40.translate(-1, 2);


        
        
            
        //value23 = 0;
        //dir23 = null;
        loc23 = loc40.translate(1, 2);


        
        
            
        //value29 = 0;
        //dir29 = null;
        loc29 = loc40.translate(-2, 1);


        
        
            
        //value33 = 0;
        //dir33 = null;
        loc33 = loc40.translate(2, 1);


        
        
            
        //value47 = 0;
        //dir47 = null;
        loc47 = loc40.translate(-2, -1);


        
        
            
        //value51 = 0;
        //dir51 = null;
        loc51 = loc40.translate(2, -1);


        if (rc.onTheMap(loc51)) {
            map51 = rc.senseMapInfo(loc51);
        } else {
            map51 = null;
        }
        
            
        //value57 = 0;
        //dir57 = null;
        loc57 = loc40.translate(-1, -2);


        
        
            
        //value59 = 0;
        //dir59 = null;
        loc59 = loc40.translate(1, -2);


        if (rc.onTheMap(loc59)) {
            map59 = rc.senseMapInfo(loc59);
        } else {
            map59 = null;
        }
        
            
        //value20 = 0;
        //dir20 = null;
        loc20 = loc40.translate(-2, 2);


        
        
            
        //value24 = 0;
        //dir24 = null;
        loc24 = loc40.translate(2, 2);


        
        
            
        //value56 = 0;
        //dir56 = null;
        loc56 = loc40.translate(-2, -2);


        
        
            
        //value60 = 0;
        //dir60 = null;
        loc60 = loc40.translate(2, -2);


        if (rc.onTheMap(loc60)) {
            map60 = rc.senseMapInfo(loc60);
        } else {
            map60 = null;
        }
        
            
        //value13 = 0;
        //dir13 = null;
        loc13 = loc40.translate(0, 3);


        
        
            
        //value37 = 0;
        //dir37 = null;
        loc37 = loc40.translate(-3, 0);


        
        
            
        //value43 = 0;
        //dir43 = null;
        loc43 = loc40.translate(3, 0);


        if (rc.onTheMap(loc43)) {
            map43 = rc.senseMapInfo(loc43);
        } else {
            map43 = null;
        }
        
            
        //value67 = 0;
        //dir67 = null;
        loc67 = loc40.translate(0, -3);


        if (rc.onTheMap(loc67)) {
            map67 = rc.senseMapInfo(loc67);
        } else {
            map67 = null;
        }
        
            
        //value12 = 0;
        //dir12 = null;
        loc12 = loc40.translate(-1, 3);


        
        
            
        //value14 = 0;
        //dir14 = null;
        loc14 = loc40.translate(1, 3);


        
        
            
        //value28 = 0;
        //dir28 = null;
        loc28 = loc40.translate(-3, 1);


        
        
            
        //value34 = 0;
        //dir34 = null;
        loc34 = loc40.translate(3, 1);


        
        
            
        //value46 = 0;
        //dir46 = null;
        loc46 = loc40.translate(-3, -1);


        
        
            
        //value52 = 0;
        //dir52 = null;
        loc52 = loc40.translate(3, -1);


        if (rc.onTheMap(loc52)) {
            map52 = rc.senseMapInfo(loc52);
        } else {
            map52 = null;
        }
        
            
        //value66 = 0;
        //dir66 = null;
        loc66 = loc40.translate(-1, -3);


        
        
            
        //value68 = 0;
        //dir68 = null;
        loc68 = loc40.translate(1, -3);


        if (rc.onTheMap(loc68)) {
            map68 = rc.senseMapInfo(loc68);
        } else {
            map68 = null;
        }
        
            
        //value11 = 0;
        //dir11 = null;
        loc11 = loc40.translate(-2, 3);


        
        
            
        //value15 = 0;
        //dir15 = null;
        loc15 = loc40.translate(2, 3);


        
        
            
        //value19 = 0;
        //dir19 = null;
        loc19 = loc40.translate(-3, 2);


        
        
            
        //value25 = 0;
        //dir25 = null;
        loc25 = loc40.translate(3, 2);


        
        
            
        //value55 = 0;
        //dir55 = null;
        loc55 = loc40.translate(-3, -2);


        
        
            
        //value61 = 0;
        //dir61 = null;
        loc61 = loc40.translate(3, -2);


        if (rc.onTheMap(loc61)) {
            map61 = rc.senseMapInfo(loc61);
        } else {
            map61 = null;
        }
        
            
        //value65 = 0;
        //dir65 = null;
        loc65 = loc40.translate(-2, -3);


        
        
            
        //value69 = 0;
        //dir69 = null;
        loc69 = loc40.translate(2, -3);


        if (rc.onTheMap(loc69)) {
            map69 = rc.senseMapInfo(loc69);
        } else {
            map69 = null;
        }
        
            
        //value4 = 0;
        //dir4 = null;
        loc4 = loc40.translate(0, 4);


        
        
            
        //value36 = 0;
        //dir36 = null;
        loc36 = loc40.translate(-4, 0);


        
        
            
        //value44 = 0;
        //dir44 = null;
        loc44 = loc40.translate(4, 0);


        if (rc.onTheMap(loc44)) {
            map44 = rc.senseMapInfo(loc44);
        } else {
            map44 = null;
        }
        
            
        //value76 = 0;
        //dir76 = null;
        loc76 = loc40.translate(0, -4);


        if (rc.onTheMap(loc76)) {
            map76 = rc.senseMapInfo(loc76);
        } else {
            map76 = null;
        }
        
            
        //value3 = 0;
        //dir3 = null;
        loc3 = loc40.translate(-1, 4);


        
        
            
        //value5 = 0;
        //dir5 = null;
        loc5 = loc40.translate(1, 4);


        
        
            
        //value27 = 0;
        //dir27 = null;
        loc27 = loc40.translate(-4, 1);


        
        
            
        //value35 = 0;
        //dir35 = null;
        loc35 = loc40.translate(4, 1);


        
        
            
        //value45 = 0;
        //dir45 = null;
        loc45 = loc40.translate(-4, -1);


        
        
            
        //value53 = 0;
        //dir53 = null;
        loc53 = loc40.translate(4, -1);


        if (rc.onTheMap(loc53)) {
            map53 = rc.senseMapInfo(loc53);
        } else {
            map53 = null;
        }
        
            
        //value75 = 0;
        //dir75 = null;
        loc75 = loc40.translate(-1, -4);


        
        
            
        //value77 = 0;
        //dir77 = null;
        loc77 = loc40.translate(1, -4);


        if (rc.onTheMap(loc77)) {
            map77 = rc.senseMapInfo(loc77);
        } else {
            map77 = null;
        }
        
            
        //value10 = 0;
        //dir10 = null;
        loc10 = loc40.translate(-3, 3);


        
        
            
        //value16 = 0;
        //dir16 = null;
        loc16 = loc40.translate(3, 3);


        
        
            
        //value64 = 0;
        //dir64 = null;
        loc64 = loc40.translate(-3, -3);


        
        
            
        //value70 = 0;
        //dir70 = null;
        loc70 = loc40.translate(3, -3);


        if (rc.onTheMap(loc70)) {
            map70 = rc.senseMapInfo(loc70);
        } else {
            map70 = null;
        }
        
            
        //value2 = 0;
        //dir2 = null;
        loc2 = loc40.translate(-2, 4);


        
        
            
        //value6 = 0;
        //dir6 = null;
        loc6 = loc40.translate(2, 4);


        
        
            
        //value18 = 0;
        //dir18 = null;
        loc18 = loc40.translate(-4, 2);


        
        
            
        //value26 = 0;
        //dir26 = null;
        loc26 = loc40.translate(4, 2);


        
        
            
        //value54 = 0;
        //dir54 = null;
        loc54 = loc40.translate(-4, -2);


        
        
            
        //value62 = 0;
        //dir62 = null;
        loc62 = loc40.translate(4, -2);


        if (rc.onTheMap(loc62)) {
            map62 = rc.senseMapInfo(loc62);
        } else {
            map62 = null;
        }
        
            
        //value74 = 0;
        //dir74 = null;
        loc74 = loc40.translate(-2, -4);


        
        
            
        //value78 = 0;
        //dir78 = null;
        loc78 = loc40.translate(2, -4);


        if (rc.onTheMap(loc78)) {
            map78 = rc.senseMapInfo(loc78);
        } else {
            map78 = null;
        }
        
        }
    }
    
    private static void updateGlobalVisionS() throws GameActionException {
        if (CatManager.nearestCatPart != null) {
            
        //value40 = 0;
        //dir40 = null;
        loc40 = loc40.translate(0, 0);


        if (rc.onTheMap(loc40)) {
            map40 = rc.senseMapInfo(loc40);
        } else {
            map40 = null;
        }
        
            
        //value31 = 0;
        //dir31 = null;
        loc31 = loc40.translate(0, 1);


        
        
            
        //value39 = 0;
        //dir39 = null;
        loc39 = loc40.translate(-1, 0);


        
        
            
        //value41 = 0;
        //dir41 = null;
        loc41 = loc40.translate(1, 0);


        
        
            
        //value49 = 0;
        //dir49 = null;
        loc49 = loc40.translate(0, -1);


        if (rc.onTheMap(loc49)) {
            map49 = rc.senseMapInfo(loc49);
        } else {
            map49 = null;
        }
        
            
        //value30 = 0;
        //dir30 = null;
        loc30 = loc40.translate(-1, 1);


        
        
            
        //value32 = 0;
        //dir32 = null;
        loc32 = loc40.translate(1, 1);


        
        
            
        //value48 = 0;
        //dir48 = null;
        loc48 = loc40.translate(-1, -1);


        if (rc.onTheMap(loc48)) {
            map48 = rc.senseMapInfo(loc48);
        } else {
            map48 = null;
        }
        
            
        //value50 = 0;
        //dir50 = null;
        loc50 = loc40.translate(1, -1);


        if (rc.onTheMap(loc50)) {
            map50 = rc.senseMapInfo(loc50);
        } else {
            map50 = null;
        }
        
            
        //value22 = 0;
        //dir22 = null;
        loc22 = loc40.translate(0, 2);


        
        
            
        //value38 = 0;
        //dir38 = null;
        loc38 = loc40.translate(-2, 0);


        
        
            
        //value42 = 0;
        //dir42 = null;
        loc42 = loc40.translate(2, 0);


        
        
            
        //value58 = 0;
        //dir58 = null;
        loc58 = loc40.translate(0, -2);


        if (rc.onTheMap(loc58)) {
            map58 = rc.senseMapInfo(loc58);
        } else {
            map58 = null;
        }
        
            
        //value21 = 0;
        //dir21 = null;
        loc21 = loc40.translate(-1, 2);


        
        
            
        //value23 = 0;
        //dir23 = null;
        loc23 = loc40.translate(1, 2);


        
        
            
        //value29 = 0;
        //dir29 = null;
        loc29 = loc40.translate(-2, 1);


        
        
            
        //value33 = 0;
        //dir33 = null;
        loc33 = loc40.translate(2, 1);


        
        
            
        //value47 = 0;
        //dir47 = null;
        loc47 = loc40.translate(-2, -1);


        
        
            
        //value51 = 0;
        //dir51 = null;
        loc51 = loc40.translate(2, -1);


        
        
            
        //value57 = 0;
        //dir57 = null;
        loc57 = loc40.translate(-1, -2);


        if (rc.onTheMap(loc57)) {
            map57 = rc.senseMapInfo(loc57);
        } else {
            map57 = null;
        }
        
            
        //value59 = 0;
        //dir59 = null;
        loc59 = loc40.translate(1, -2);


        if (rc.onTheMap(loc59)) {
            map59 = rc.senseMapInfo(loc59);
        } else {
            map59 = null;
        }
        
            
        //value20 = 0;
        //dir20 = null;
        loc20 = loc40.translate(-2, 2);


        
        
            
        //value24 = 0;
        //dir24 = null;
        loc24 = loc40.translate(2, 2);


        
        
            
        //value56 = 0;
        //dir56 = null;
        loc56 = loc40.translate(-2, -2);


        if (rc.onTheMap(loc56)) {
            map56 = rc.senseMapInfo(loc56);
        } else {
            map56 = null;
        }
        
            
        //value60 = 0;
        //dir60 = null;
        loc60 = loc40.translate(2, -2);


        if (rc.onTheMap(loc60)) {
            map60 = rc.senseMapInfo(loc60);
        } else {
            map60 = null;
        }
        
            
        //value13 = 0;
        //dir13 = null;
        loc13 = loc40.translate(0, 3);


        
        
            
        //value37 = 0;
        //dir37 = null;
        loc37 = loc40.translate(-3, 0);


        
        
            
        //value43 = 0;
        //dir43 = null;
        loc43 = loc40.translate(3, 0);


        
        
            
        //value67 = 0;
        //dir67 = null;
        loc67 = loc40.translate(0, -3);


        if (rc.onTheMap(loc67)) {
            map67 = rc.senseMapInfo(loc67);
        } else {
            map67 = null;
        }
        
            
        //value12 = 0;
        //dir12 = null;
        loc12 = loc40.translate(-1, 3);


        
        
            
        //value14 = 0;
        //dir14 = null;
        loc14 = loc40.translate(1, 3);


        
        
            
        //value28 = 0;
        //dir28 = null;
        loc28 = loc40.translate(-3, 1);


        
        
            
        //value34 = 0;
        //dir34 = null;
        loc34 = loc40.translate(3, 1);


        
        
            
        //value46 = 0;
        //dir46 = null;
        loc46 = loc40.translate(-3, -1);


        
        
            
        //value52 = 0;
        //dir52 = null;
        loc52 = loc40.translate(3, -1);


        
        
            
        //value66 = 0;
        //dir66 = null;
        loc66 = loc40.translate(-1, -3);


        if (rc.onTheMap(loc66)) {
            map66 = rc.senseMapInfo(loc66);
        } else {
            map66 = null;
        }
        
            
        //value68 = 0;
        //dir68 = null;
        loc68 = loc40.translate(1, -3);


        if (rc.onTheMap(loc68)) {
            map68 = rc.senseMapInfo(loc68);
        } else {
            map68 = null;
        }
        
            
        //value11 = 0;
        //dir11 = null;
        loc11 = loc40.translate(-2, 3);


        
        
            
        //value15 = 0;
        //dir15 = null;
        loc15 = loc40.translate(2, 3);


        
        
            
        //value19 = 0;
        //dir19 = null;
        loc19 = loc40.translate(-3, 2);


        
        
            
        //value25 = 0;
        //dir25 = null;
        loc25 = loc40.translate(3, 2);


        
        
            
        //value55 = 0;
        //dir55 = null;
        loc55 = loc40.translate(-3, -2);


        
        
            
        //value61 = 0;
        //dir61 = null;
        loc61 = loc40.translate(3, -2);


        
        
            
        //value65 = 0;
        //dir65 = null;
        loc65 = loc40.translate(-2, -3);


        if (rc.onTheMap(loc65)) {
            map65 = rc.senseMapInfo(loc65);
        } else {
            map65 = null;
        }
        
            
        //value69 = 0;
        //dir69 = null;
        loc69 = loc40.translate(2, -3);


        if (rc.onTheMap(loc69)) {
            map69 = rc.senseMapInfo(loc69);
        } else {
            map69 = null;
        }
        
            
        //value4 = 0;
        //dir4 = null;
        loc4 = loc40.translate(0, 4);


        
        
            
        //value36 = 0;
        //dir36 = null;
        loc36 = loc40.translate(-4, 0);


        
        
            
        //value44 = 0;
        //dir44 = null;
        loc44 = loc40.translate(4, 0);


        
        
            
        //value76 = 0;
        //dir76 = null;
        loc76 = loc40.translate(0, -4);


        if (rc.onTheMap(loc76)) {
            map76 = rc.senseMapInfo(loc76);
        } else {
            map76 = null;
        }
        
            
        //value3 = 0;
        //dir3 = null;
        loc3 = loc40.translate(-1, 4);


        
        
            
        //value5 = 0;
        //dir5 = null;
        loc5 = loc40.translate(1, 4);


        
        
            
        //value27 = 0;
        //dir27 = null;
        loc27 = loc40.translate(-4, 1);


        
        
            
        //value35 = 0;
        //dir35 = null;
        loc35 = loc40.translate(4, 1);


        
        
            
        //value45 = 0;
        //dir45 = null;
        loc45 = loc40.translate(-4, -1);


        
        
            
        //value53 = 0;
        //dir53 = null;
        loc53 = loc40.translate(4, -1);


        
        
            
        //value75 = 0;
        //dir75 = null;
        loc75 = loc40.translate(-1, -4);


        if (rc.onTheMap(loc75)) {
            map75 = rc.senseMapInfo(loc75);
        } else {
            map75 = null;
        }
        
            
        //value77 = 0;
        //dir77 = null;
        loc77 = loc40.translate(1, -4);


        if (rc.onTheMap(loc77)) {
            map77 = rc.senseMapInfo(loc77);
        } else {
            map77 = null;
        }
        
            
        //value10 = 0;
        //dir10 = null;
        loc10 = loc40.translate(-3, 3);


        
        
            
        //value16 = 0;
        //dir16 = null;
        loc16 = loc40.translate(3, 3);


        
        
            
        //value64 = 0;
        //dir64 = null;
        loc64 = loc40.translate(-3, -3);


        if (rc.onTheMap(loc64)) {
            map64 = rc.senseMapInfo(loc64);
        } else {
            map64 = null;
        }
        
            
        //value70 = 0;
        //dir70 = null;
        loc70 = loc40.translate(3, -3);


        if (rc.onTheMap(loc70)) {
            map70 = rc.senseMapInfo(loc70);
        } else {
            map70 = null;
        }
        
            
        //value2 = 0;
        //dir2 = null;
        loc2 = loc40.translate(-2, 4);


        
        
            
        //value6 = 0;
        //dir6 = null;
        loc6 = loc40.translate(2, 4);


        
        
            
        //value18 = 0;
        //dir18 = null;
        loc18 = loc40.translate(-4, 2);


        
        
            
        //value26 = 0;
        //dir26 = null;
        loc26 = loc40.translate(4, 2);


        
        
            
        //value54 = 0;
        //dir54 = null;
        loc54 = loc40.translate(-4, -2);


        
        
            
        //value62 = 0;
        //dir62 = null;
        loc62 = loc40.translate(4, -2);


        
        
            
        //value74 = 0;
        //dir74 = null;
        loc74 = loc40.translate(-2, -4);


        if (rc.onTheMap(loc74)) {
            map74 = rc.senseMapInfo(loc74);
        } else {
            map74 = null;
        }
        
            
        //value78 = 0;
        //dir78 = null;
        loc78 = loc40.translate(2, -4);


        if (rc.onTheMap(loc78)) {
            map78 = rc.senseMapInfo(loc78);
        } else {
            map78 = null;
        }
        
        } else {
            
        //value40 = 0;
        //dir40 = null;
        loc40 = loc40.translate(0, 0);


        if (rc.onTheMap(loc40)) {
            map40 = rc.senseMapInfo(loc40);
        } else {
            map40 = null;
        }
        
            
        //value31 = 0;
        //dir31 = null;
        loc31 = loc40.translate(0, 1);


        
        
            
        //value39 = 0;
        //dir39 = null;
        loc39 = loc40.translate(-1, 0);


        
        
            
        //value41 = 0;
        //dir41 = null;
        loc41 = loc40.translate(1, 0);


        
        
            
        //value49 = 0;
        //dir49 = null;
        loc49 = loc40.translate(0, -1);


        if (rc.onTheMap(loc49)) {
            map49 = rc.senseMapInfo(loc49);
        } else {
            map49 = null;
        }
        
            
        //value30 = 0;
        //dir30 = null;
        loc30 = loc40.translate(-1, 1);


        
        
            
        //value32 = 0;
        //dir32 = null;
        loc32 = loc40.translate(1, 1);


        
        
            
        //value48 = 0;
        //dir48 = null;
        loc48 = loc40.translate(-1, -1);


        if (rc.onTheMap(loc48)) {
            map48 = rc.senseMapInfo(loc48);
        } else {
            map48 = null;
        }
        
            
        //value50 = 0;
        //dir50 = null;
        loc50 = loc40.translate(1, -1);


        if (rc.onTheMap(loc50)) {
            map50 = rc.senseMapInfo(loc50);
        } else {
            map50 = null;
        }
        
            
        //value22 = 0;
        //dir22 = null;
        loc22 = loc40.translate(0, 2);


        
        
            
        //value38 = 0;
        //dir38 = null;
        loc38 = loc40.translate(-2, 0);


        
        
            
        //value42 = 0;
        //dir42 = null;
        loc42 = loc40.translate(2, 0);


        
        
            
        //value58 = 0;
        //dir58 = null;
        loc58 = loc40.translate(0, -2);


        if (rc.onTheMap(loc58)) {
            map58 = rc.senseMapInfo(loc58);
        } else {
            map58 = null;
        }
        
            
        //value21 = 0;
        //dir21 = null;
        loc21 = loc40.translate(-1, 2);


        
        
            
        //value23 = 0;
        //dir23 = null;
        loc23 = loc40.translate(1, 2);


        
        
            
        //value29 = 0;
        //dir29 = null;
        loc29 = loc40.translate(-2, 1);


        
        
            
        //value33 = 0;
        //dir33 = null;
        loc33 = loc40.translate(2, 1);


        
        
            
        //value47 = 0;
        //dir47 = null;
        loc47 = loc40.translate(-2, -1);


        
        
            
        //value51 = 0;
        //dir51 = null;
        loc51 = loc40.translate(2, -1);


        
        
            
        //value57 = 0;
        //dir57 = null;
        loc57 = loc40.translate(-1, -2);


        if (rc.onTheMap(loc57)) {
            map57 = rc.senseMapInfo(loc57);
        } else {
            map57 = null;
        }
        
            
        //value59 = 0;
        //dir59 = null;
        loc59 = loc40.translate(1, -2);


        if (rc.onTheMap(loc59)) {
            map59 = rc.senseMapInfo(loc59);
        } else {
            map59 = null;
        }
        
            
        //value20 = 0;
        //dir20 = null;
        loc20 = loc40.translate(-2, 2);


        
        
            
        //value24 = 0;
        //dir24 = null;
        loc24 = loc40.translate(2, 2);


        
        
            
        //value56 = 0;
        //dir56 = null;
        loc56 = loc40.translate(-2, -2);


        if (rc.onTheMap(loc56)) {
            map56 = rc.senseMapInfo(loc56);
        } else {
            map56 = null;
        }
        
            
        //value60 = 0;
        //dir60 = null;
        loc60 = loc40.translate(2, -2);


        if (rc.onTheMap(loc60)) {
            map60 = rc.senseMapInfo(loc60);
        } else {
            map60 = null;
        }
        
            
        //value13 = 0;
        //dir13 = null;
        loc13 = loc40.translate(0, 3);


        
        
            
        //value37 = 0;
        //dir37 = null;
        loc37 = loc40.translate(-3, 0);


        
        
            
        //value43 = 0;
        //dir43 = null;
        loc43 = loc40.translate(3, 0);


        
        
            
        //value67 = 0;
        //dir67 = null;
        loc67 = loc40.translate(0, -3);


        if (rc.onTheMap(loc67)) {
            map67 = rc.senseMapInfo(loc67);
        } else {
            map67 = null;
        }
        
            
        //value12 = 0;
        //dir12 = null;
        loc12 = loc40.translate(-1, 3);


        
        
            
        //value14 = 0;
        //dir14 = null;
        loc14 = loc40.translate(1, 3);


        
        
            
        //value28 = 0;
        //dir28 = null;
        loc28 = loc40.translate(-3, 1);


        
        
            
        //value34 = 0;
        //dir34 = null;
        loc34 = loc40.translate(3, 1);


        
        
            
        //value46 = 0;
        //dir46 = null;
        loc46 = loc40.translate(-3, -1);


        
        
            
        //value52 = 0;
        //dir52 = null;
        loc52 = loc40.translate(3, -1);


        
        
            
        //value66 = 0;
        //dir66 = null;
        loc66 = loc40.translate(-1, -3);


        if (rc.onTheMap(loc66)) {
            map66 = rc.senseMapInfo(loc66);
        } else {
            map66 = null;
        }
        
            
        //value68 = 0;
        //dir68 = null;
        loc68 = loc40.translate(1, -3);


        if (rc.onTheMap(loc68)) {
            map68 = rc.senseMapInfo(loc68);
        } else {
            map68 = null;
        }
        
            
        //value11 = 0;
        //dir11 = null;
        loc11 = loc40.translate(-2, 3);


        
        
            
        //value15 = 0;
        //dir15 = null;
        loc15 = loc40.translate(2, 3);


        
        
            
        //value19 = 0;
        //dir19 = null;
        loc19 = loc40.translate(-3, 2);


        
        
            
        //value25 = 0;
        //dir25 = null;
        loc25 = loc40.translate(3, 2);


        
        
            
        //value55 = 0;
        //dir55 = null;
        loc55 = loc40.translate(-3, -2);


        
        
            
        //value61 = 0;
        //dir61 = null;
        loc61 = loc40.translate(3, -2);


        
        
            
        //value65 = 0;
        //dir65 = null;
        loc65 = loc40.translate(-2, -3);


        if (rc.onTheMap(loc65)) {
            map65 = rc.senseMapInfo(loc65);
        } else {
            map65 = null;
        }
        
            
        //value69 = 0;
        //dir69 = null;
        loc69 = loc40.translate(2, -3);


        if (rc.onTheMap(loc69)) {
            map69 = rc.senseMapInfo(loc69);
        } else {
            map69 = null;
        }
        
            
        //value4 = 0;
        //dir4 = null;
        loc4 = loc40.translate(0, 4);


        
        
            
        //value36 = 0;
        //dir36 = null;
        loc36 = loc40.translate(-4, 0);


        
        
            
        //value44 = 0;
        //dir44 = null;
        loc44 = loc40.translate(4, 0);


        
        
            
        //value76 = 0;
        //dir76 = null;
        loc76 = loc40.translate(0, -4);


        if (rc.onTheMap(loc76)) {
            map76 = rc.senseMapInfo(loc76);
        } else {
            map76 = null;
        }
        
            
        //value3 = 0;
        //dir3 = null;
        loc3 = loc40.translate(-1, 4);


        
        
            
        //value5 = 0;
        //dir5 = null;
        loc5 = loc40.translate(1, 4);


        
        
            
        //value27 = 0;
        //dir27 = null;
        loc27 = loc40.translate(-4, 1);


        
        
            
        //value35 = 0;
        //dir35 = null;
        loc35 = loc40.translate(4, 1);


        
        
            
        //value45 = 0;
        //dir45 = null;
        loc45 = loc40.translate(-4, -1);


        
        
            
        //value53 = 0;
        //dir53 = null;
        loc53 = loc40.translate(4, -1);


        
        
            
        //value75 = 0;
        //dir75 = null;
        loc75 = loc40.translate(-1, -4);


        if (rc.onTheMap(loc75)) {
            map75 = rc.senseMapInfo(loc75);
        } else {
            map75 = null;
        }
        
            
        //value77 = 0;
        //dir77 = null;
        loc77 = loc40.translate(1, -4);


        if (rc.onTheMap(loc77)) {
            map77 = rc.senseMapInfo(loc77);
        } else {
            map77 = null;
        }
        
            
        //value10 = 0;
        //dir10 = null;
        loc10 = loc40.translate(-3, 3);


        
        
            
        //value16 = 0;
        //dir16 = null;
        loc16 = loc40.translate(3, 3);


        
        
            
        //value64 = 0;
        //dir64 = null;
        loc64 = loc40.translate(-3, -3);


        if (rc.onTheMap(loc64)) {
            map64 = rc.senseMapInfo(loc64);
        } else {
            map64 = null;
        }
        
            
        //value70 = 0;
        //dir70 = null;
        loc70 = loc40.translate(3, -3);


        if (rc.onTheMap(loc70)) {
            map70 = rc.senseMapInfo(loc70);
        } else {
            map70 = null;
        }
        
            
        //value2 = 0;
        //dir2 = null;
        loc2 = loc40.translate(-2, 4);


        
        
            
        //value6 = 0;
        //dir6 = null;
        loc6 = loc40.translate(2, 4);


        
        
            
        //value18 = 0;
        //dir18 = null;
        loc18 = loc40.translate(-4, 2);


        
        
            
        //value26 = 0;
        //dir26 = null;
        loc26 = loc40.translate(4, 2);


        
        
            
        //value54 = 0;
        //dir54 = null;
        loc54 = loc40.translate(-4, -2);


        
        
            
        //value62 = 0;
        //dir62 = null;
        loc62 = loc40.translate(4, -2);


        
        
            
        //value74 = 0;
        //dir74 = null;
        loc74 = loc40.translate(-2, -4);


        if (rc.onTheMap(loc74)) {
            map74 = rc.senseMapInfo(loc74);
        } else {
            map74 = null;
        }
        
            
        //value78 = 0;
        //dir78 = null;
        loc78 = loc40.translate(2, -4);


        if (rc.onTheMap(loc78)) {
            map78 = rc.senseMapInfo(loc78);
        } else {
            map78 = null;
        }
        
        }
    }
    
    private static void updateGlobalVisionSW() throws GameActionException {
        if (CatManager.nearestCatPart != null) {
            
        //value40 = 0;
        //dir40 = null;
        loc40 = loc40.translate(0, 0);


        if (rc.onTheMap(loc40)) {
            map40 = rc.senseMapInfo(loc40);
        } else {
            map40 = null;
        }
        
            
        //value31 = 0;
        //dir31 = null;
        loc31 = loc40.translate(0, 1);


        
        
            
        //value39 = 0;
        //dir39 = null;
        loc39 = loc40.translate(-1, 0);


        if (rc.onTheMap(loc39)) {
            map39 = rc.senseMapInfo(loc39);
        } else {
            map39 = null;
        }
        
            
        //value41 = 0;
        //dir41 = null;
        loc41 = loc40.translate(1, 0);


        
        
            
        //value49 = 0;
        //dir49 = null;
        loc49 = loc40.translate(0, -1);


        if (rc.onTheMap(loc49)) {
            map49 = rc.senseMapInfo(loc49);
        } else {
            map49 = null;
        }
        
            
        //value30 = 0;
        //dir30 = null;
        loc30 = loc40.translate(-1, 1);


        
        
            
        //value32 = 0;
        //dir32 = null;
        loc32 = loc40.translate(1, 1);


        
        
            
        //value48 = 0;
        //dir48 = null;
        loc48 = loc40.translate(-1, -1);


        if (rc.onTheMap(loc48)) {
            map48 = rc.senseMapInfo(loc48);
        } else {
            map48 = null;
        }
        
            
        //value50 = 0;
        //dir50 = null;
        loc50 = loc40.translate(1, -1);


        
        
            
        //value22 = 0;
        //dir22 = null;
        loc22 = loc40.translate(0, 2);


        
        
            
        //value38 = 0;
        //dir38 = null;
        loc38 = loc40.translate(-2, 0);


        if (rc.onTheMap(loc38)) {
            map38 = rc.senseMapInfo(loc38);
        } else {
            map38 = null;
        }
        
            
        //value42 = 0;
        //dir42 = null;
        loc42 = loc40.translate(2, 0);


        
        
            
        //value58 = 0;
        //dir58 = null;
        loc58 = loc40.translate(0, -2);


        if (rc.onTheMap(loc58)) {
            map58 = rc.senseMapInfo(loc58);
        } else {
            map58 = null;
        }
        
            
        //value21 = 0;
        //dir21 = null;
        loc21 = loc40.translate(-1, 2);


        
        
            
        //value23 = 0;
        //dir23 = null;
        loc23 = loc40.translate(1, 2);


        
        
            
        //value29 = 0;
        //dir29 = null;
        loc29 = loc40.translate(-2, 1);


        
        
            
        //value33 = 0;
        //dir33 = null;
        loc33 = loc40.translate(2, 1);


        
        
            
        //value47 = 0;
        //dir47 = null;
        loc47 = loc40.translate(-2, -1);


        if (rc.onTheMap(loc47)) {
            map47 = rc.senseMapInfo(loc47);
        } else {
            map47 = null;
        }
        
            
        //value51 = 0;
        //dir51 = null;
        loc51 = loc40.translate(2, -1);


        
        
            
        //value57 = 0;
        //dir57 = null;
        loc57 = loc40.translate(-1, -2);


        if (rc.onTheMap(loc57)) {
            map57 = rc.senseMapInfo(loc57);
        } else {
            map57 = null;
        }
        
            
        //value59 = 0;
        //dir59 = null;
        loc59 = loc40.translate(1, -2);


        
        
            
        //value20 = 0;
        //dir20 = null;
        loc20 = loc40.translate(-2, 2);


        
        
            
        //value24 = 0;
        //dir24 = null;
        loc24 = loc40.translate(2, 2);


        
        
            
        //value56 = 0;
        //dir56 = null;
        loc56 = loc40.translate(-2, -2);


        if (rc.onTheMap(loc56)) {
            map56 = rc.senseMapInfo(loc56);
        } else {
            map56 = null;
        }
        
            
        //value60 = 0;
        //dir60 = null;
        loc60 = loc40.translate(2, -2);


        
        
            
        //value13 = 0;
        //dir13 = null;
        loc13 = loc40.translate(0, 3);


        
        
            
        //value37 = 0;
        //dir37 = null;
        loc37 = loc40.translate(-3, 0);


        if (rc.onTheMap(loc37)) {
            map37 = rc.senseMapInfo(loc37);
        } else {
            map37 = null;
        }
        
            
        //value43 = 0;
        //dir43 = null;
        loc43 = loc40.translate(3, 0);


        
        
            
        //value67 = 0;
        //dir67 = null;
        loc67 = loc40.translate(0, -3);


        if (rc.onTheMap(loc67)) {
            map67 = rc.senseMapInfo(loc67);
        } else {
            map67 = null;
        }
        
            
        //value12 = 0;
        //dir12 = null;
        loc12 = loc40.translate(-1, 3);


        
        
            
        //value14 = 0;
        //dir14 = null;
        loc14 = loc40.translate(1, 3);


        
        
            
        //value28 = 0;
        //dir28 = null;
        loc28 = loc40.translate(-3, 1);


        
        
            
        //value34 = 0;
        //dir34 = null;
        loc34 = loc40.translate(3, 1);


        
        
            
        //value46 = 0;
        //dir46 = null;
        loc46 = loc40.translate(-3, -1);


        if (rc.onTheMap(loc46)) {
            map46 = rc.senseMapInfo(loc46);
        } else {
            map46 = null;
        }
        
            
        //value52 = 0;
        //dir52 = null;
        loc52 = loc40.translate(3, -1);


        
        
            
        //value66 = 0;
        //dir66 = null;
        loc66 = loc40.translate(-1, -3);


        if (rc.onTheMap(loc66)) {
            map66 = rc.senseMapInfo(loc66);
        } else {
            map66 = null;
        }
        
            
        //value68 = 0;
        //dir68 = null;
        loc68 = loc40.translate(1, -3);


        
        
            
        //value11 = 0;
        //dir11 = null;
        loc11 = loc40.translate(-2, 3);


        
        
            
        //value15 = 0;
        //dir15 = null;
        loc15 = loc40.translate(2, 3);


        
        
            
        //value19 = 0;
        //dir19 = null;
        loc19 = loc40.translate(-3, 2);


        
        
            
        //value25 = 0;
        //dir25 = null;
        loc25 = loc40.translate(3, 2);


        
        
            
        //value55 = 0;
        //dir55 = null;
        loc55 = loc40.translate(-3, -2);


        if (rc.onTheMap(loc55)) {
            map55 = rc.senseMapInfo(loc55);
        } else {
            map55 = null;
        }
        
            
        //value61 = 0;
        //dir61 = null;
        loc61 = loc40.translate(3, -2);


        
        
            
        //value65 = 0;
        //dir65 = null;
        loc65 = loc40.translate(-2, -3);


        if (rc.onTheMap(loc65)) {
            map65 = rc.senseMapInfo(loc65);
        } else {
            map65 = null;
        }
        
            
        //value69 = 0;
        //dir69 = null;
        loc69 = loc40.translate(2, -3);


        
        
            
        //value4 = 0;
        //dir4 = null;
        loc4 = loc40.translate(0, 4);


        
        
            
        //value36 = 0;
        //dir36 = null;
        loc36 = loc40.translate(-4, 0);


        if (rc.onTheMap(loc36)) {
            map36 = rc.senseMapInfo(loc36);
        } else {
            map36 = null;
        }
        
            
        //value44 = 0;
        //dir44 = null;
        loc44 = loc40.translate(4, 0);


        
        
            
        //value76 = 0;
        //dir76 = null;
        loc76 = loc40.translate(0, -4);


        if (rc.onTheMap(loc76)) {
            map76 = rc.senseMapInfo(loc76);
        } else {
            map76 = null;
        }
        
            
        //value3 = 0;
        //dir3 = null;
        loc3 = loc40.translate(-1, 4);


        
        
            
        //value5 = 0;
        //dir5 = null;
        loc5 = loc40.translate(1, 4);


        
        
            
        //value27 = 0;
        //dir27 = null;
        loc27 = loc40.translate(-4, 1);


        
        
            
        //value35 = 0;
        //dir35 = null;
        loc35 = loc40.translate(4, 1);


        
        
            
        //value45 = 0;
        //dir45 = null;
        loc45 = loc40.translate(-4, -1);


        if (rc.onTheMap(loc45)) {
            map45 = rc.senseMapInfo(loc45);
        } else {
            map45 = null;
        }
        
            
        //value53 = 0;
        //dir53 = null;
        loc53 = loc40.translate(4, -1);


        
        
            
        //value75 = 0;
        //dir75 = null;
        loc75 = loc40.translate(-1, -4);


        if (rc.onTheMap(loc75)) {
            map75 = rc.senseMapInfo(loc75);
        } else {
            map75 = null;
        }
        
            
        //value77 = 0;
        //dir77 = null;
        loc77 = loc40.translate(1, -4);


        
        
            
        //value10 = 0;
        //dir10 = null;
        loc10 = loc40.translate(-3, 3);


        
        
            
        //value16 = 0;
        //dir16 = null;
        loc16 = loc40.translate(3, 3);


        
        
            
        //value64 = 0;
        //dir64 = null;
        loc64 = loc40.translate(-3, -3);


        if (rc.onTheMap(loc64)) {
            map64 = rc.senseMapInfo(loc64);
        } else {
            map64 = null;
        }
        
            
        //value70 = 0;
        //dir70 = null;
        loc70 = loc40.translate(3, -3);


        
        
            
        //value2 = 0;
        //dir2 = null;
        loc2 = loc40.translate(-2, 4);


        
        
            
        //value6 = 0;
        //dir6 = null;
        loc6 = loc40.translate(2, 4);


        
        
            
        //value18 = 0;
        //dir18 = null;
        loc18 = loc40.translate(-4, 2);


        
        
            
        //value26 = 0;
        //dir26 = null;
        loc26 = loc40.translate(4, 2);


        
        
            
        //value54 = 0;
        //dir54 = null;
        loc54 = loc40.translate(-4, -2);


        if (rc.onTheMap(loc54)) {
            map54 = rc.senseMapInfo(loc54);
        } else {
            map54 = null;
        }
        
            
        //value62 = 0;
        //dir62 = null;
        loc62 = loc40.translate(4, -2);


        
        
            
        //value74 = 0;
        //dir74 = null;
        loc74 = loc40.translate(-2, -4);


        if (rc.onTheMap(loc74)) {
            map74 = rc.senseMapInfo(loc74);
        } else {
            map74 = null;
        }
        
            
        //value78 = 0;
        //dir78 = null;
        loc78 = loc40.translate(2, -4);


        
        
        } else {
            
        //value40 = 0;
        //dir40 = null;
        loc40 = loc40.translate(0, 0);


        if (rc.onTheMap(loc40)) {
            map40 = rc.senseMapInfo(loc40);
        } else {
            map40 = null;
        }
        
            
        //value31 = 0;
        //dir31 = null;
        loc31 = loc40.translate(0, 1);


        
        
            
        //value39 = 0;
        //dir39 = null;
        loc39 = loc40.translate(-1, 0);


        if (rc.onTheMap(loc39)) {
            map39 = rc.senseMapInfo(loc39);
        } else {
            map39 = null;
        }
        
            
        //value41 = 0;
        //dir41 = null;
        loc41 = loc40.translate(1, 0);


        
        
            
        //value49 = 0;
        //dir49 = null;
        loc49 = loc40.translate(0, -1);


        if (rc.onTheMap(loc49)) {
            map49 = rc.senseMapInfo(loc49);
        } else {
            map49 = null;
        }
        
            
        //value30 = 0;
        //dir30 = null;
        loc30 = loc40.translate(-1, 1);


        
        
            
        //value32 = 0;
        //dir32 = null;
        loc32 = loc40.translate(1, 1);


        
        
            
        //value48 = 0;
        //dir48 = null;
        loc48 = loc40.translate(-1, -1);


        if (rc.onTheMap(loc48)) {
            map48 = rc.senseMapInfo(loc48);
        } else {
            map48 = null;
        }
        
            
        //value50 = 0;
        //dir50 = null;
        loc50 = loc40.translate(1, -1);


        
        
            
        //value22 = 0;
        //dir22 = null;
        loc22 = loc40.translate(0, 2);


        
        
            
        //value38 = 0;
        //dir38 = null;
        loc38 = loc40.translate(-2, 0);


        if (rc.onTheMap(loc38)) {
            map38 = rc.senseMapInfo(loc38);
        } else {
            map38 = null;
        }
        
            
        //value42 = 0;
        //dir42 = null;
        loc42 = loc40.translate(2, 0);


        
        
            
        //value58 = 0;
        //dir58 = null;
        loc58 = loc40.translate(0, -2);


        if (rc.onTheMap(loc58)) {
            map58 = rc.senseMapInfo(loc58);
        } else {
            map58 = null;
        }
        
            
        //value21 = 0;
        //dir21 = null;
        loc21 = loc40.translate(-1, 2);


        
        
            
        //value23 = 0;
        //dir23 = null;
        loc23 = loc40.translate(1, 2);


        
        
            
        //value29 = 0;
        //dir29 = null;
        loc29 = loc40.translate(-2, 1);


        
        
            
        //value33 = 0;
        //dir33 = null;
        loc33 = loc40.translate(2, 1);


        
        
            
        //value47 = 0;
        //dir47 = null;
        loc47 = loc40.translate(-2, -1);


        if (rc.onTheMap(loc47)) {
            map47 = rc.senseMapInfo(loc47);
        } else {
            map47 = null;
        }
        
            
        //value51 = 0;
        //dir51 = null;
        loc51 = loc40.translate(2, -1);


        
        
            
        //value57 = 0;
        //dir57 = null;
        loc57 = loc40.translate(-1, -2);


        if (rc.onTheMap(loc57)) {
            map57 = rc.senseMapInfo(loc57);
        } else {
            map57 = null;
        }
        
            
        //value59 = 0;
        //dir59 = null;
        loc59 = loc40.translate(1, -2);


        
        
            
        //value20 = 0;
        //dir20 = null;
        loc20 = loc40.translate(-2, 2);


        
        
            
        //value24 = 0;
        //dir24 = null;
        loc24 = loc40.translate(2, 2);


        
        
            
        //value56 = 0;
        //dir56 = null;
        loc56 = loc40.translate(-2, -2);


        if (rc.onTheMap(loc56)) {
            map56 = rc.senseMapInfo(loc56);
        } else {
            map56 = null;
        }
        
            
        //value60 = 0;
        //dir60 = null;
        loc60 = loc40.translate(2, -2);


        
        
            
        //value13 = 0;
        //dir13 = null;
        loc13 = loc40.translate(0, 3);


        
        
            
        //value37 = 0;
        //dir37 = null;
        loc37 = loc40.translate(-3, 0);


        if (rc.onTheMap(loc37)) {
            map37 = rc.senseMapInfo(loc37);
        } else {
            map37 = null;
        }
        
            
        //value43 = 0;
        //dir43 = null;
        loc43 = loc40.translate(3, 0);


        
        
            
        //value67 = 0;
        //dir67 = null;
        loc67 = loc40.translate(0, -3);


        if (rc.onTheMap(loc67)) {
            map67 = rc.senseMapInfo(loc67);
        } else {
            map67 = null;
        }
        
            
        //value12 = 0;
        //dir12 = null;
        loc12 = loc40.translate(-1, 3);


        
        
            
        //value14 = 0;
        //dir14 = null;
        loc14 = loc40.translate(1, 3);


        
        
            
        //value28 = 0;
        //dir28 = null;
        loc28 = loc40.translate(-3, 1);


        
        
            
        //value34 = 0;
        //dir34 = null;
        loc34 = loc40.translate(3, 1);


        
        
            
        //value46 = 0;
        //dir46 = null;
        loc46 = loc40.translate(-3, -1);


        if (rc.onTheMap(loc46)) {
            map46 = rc.senseMapInfo(loc46);
        } else {
            map46 = null;
        }
        
            
        //value52 = 0;
        //dir52 = null;
        loc52 = loc40.translate(3, -1);


        
        
            
        //value66 = 0;
        //dir66 = null;
        loc66 = loc40.translate(-1, -3);


        if (rc.onTheMap(loc66)) {
            map66 = rc.senseMapInfo(loc66);
        } else {
            map66 = null;
        }
        
            
        //value68 = 0;
        //dir68 = null;
        loc68 = loc40.translate(1, -3);


        
        
            
        //value11 = 0;
        //dir11 = null;
        loc11 = loc40.translate(-2, 3);


        
        
            
        //value15 = 0;
        //dir15 = null;
        loc15 = loc40.translate(2, 3);


        
        
            
        //value19 = 0;
        //dir19 = null;
        loc19 = loc40.translate(-3, 2);


        
        
            
        //value25 = 0;
        //dir25 = null;
        loc25 = loc40.translate(3, 2);


        
        
            
        //value55 = 0;
        //dir55 = null;
        loc55 = loc40.translate(-3, -2);


        if (rc.onTheMap(loc55)) {
            map55 = rc.senseMapInfo(loc55);
        } else {
            map55 = null;
        }
        
            
        //value61 = 0;
        //dir61 = null;
        loc61 = loc40.translate(3, -2);


        
        
            
        //value65 = 0;
        //dir65 = null;
        loc65 = loc40.translate(-2, -3);


        if (rc.onTheMap(loc65)) {
            map65 = rc.senseMapInfo(loc65);
        } else {
            map65 = null;
        }
        
            
        //value69 = 0;
        //dir69 = null;
        loc69 = loc40.translate(2, -3);


        
        
            
        //value4 = 0;
        //dir4 = null;
        loc4 = loc40.translate(0, 4);


        
        
            
        //value36 = 0;
        //dir36 = null;
        loc36 = loc40.translate(-4, 0);


        if (rc.onTheMap(loc36)) {
            map36 = rc.senseMapInfo(loc36);
        } else {
            map36 = null;
        }
        
            
        //value44 = 0;
        //dir44 = null;
        loc44 = loc40.translate(4, 0);


        
        
            
        //value76 = 0;
        //dir76 = null;
        loc76 = loc40.translate(0, -4);


        if (rc.onTheMap(loc76)) {
            map76 = rc.senseMapInfo(loc76);
        } else {
            map76 = null;
        }
        
            
        //value3 = 0;
        //dir3 = null;
        loc3 = loc40.translate(-1, 4);


        
        
            
        //value5 = 0;
        //dir5 = null;
        loc5 = loc40.translate(1, 4);


        
        
            
        //value27 = 0;
        //dir27 = null;
        loc27 = loc40.translate(-4, 1);


        
        
            
        //value35 = 0;
        //dir35 = null;
        loc35 = loc40.translate(4, 1);


        
        
            
        //value45 = 0;
        //dir45 = null;
        loc45 = loc40.translate(-4, -1);


        if (rc.onTheMap(loc45)) {
            map45 = rc.senseMapInfo(loc45);
        } else {
            map45 = null;
        }
        
            
        //value53 = 0;
        //dir53 = null;
        loc53 = loc40.translate(4, -1);


        
        
            
        //value75 = 0;
        //dir75 = null;
        loc75 = loc40.translate(-1, -4);


        if (rc.onTheMap(loc75)) {
            map75 = rc.senseMapInfo(loc75);
        } else {
            map75 = null;
        }
        
            
        //value77 = 0;
        //dir77 = null;
        loc77 = loc40.translate(1, -4);


        
        
            
        //value10 = 0;
        //dir10 = null;
        loc10 = loc40.translate(-3, 3);


        
        
            
        //value16 = 0;
        //dir16 = null;
        loc16 = loc40.translate(3, 3);


        
        
            
        //value64 = 0;
        //dir64 = null;
        loc64 = loc40.translate(-3, -3);


        if (rc.onTheMap(loc64)) {
            map64 = rc.senseMapInfo(loc64);
        } else {
            map64 = null;
        }
        
            
        //value70 = 0;
        //dir70 = null;
        loc70 = loc40.translate(3, -3);


        
        
            
        //value2 = 0;
        //dir2 = null;
        loc2 = loc40.translate(-2, 4);


        
        
            
        //value6 = 0;
        //dir6 = null;
        loc6 = loc40.translate(2, 4);


        
        
            
        //value18 = 0;
        //dir18 = null;
        loc18 = loc40.translate(-4, 2);


        
        
            
        //value26 = 0;
        //dir26 = null;
        loc26 = loc40.translate(4, 2);


        
        
            
        //value54 = 0;
        //dir54 = null;
        loc54 = loc40.translate(-4, -2);


        if (rc.onTheMap(loc54)) {
            map54 = rc.senseMapInfo(loc54);
        } else {
            map54 = null;
        }
        
            
        //value62 = 0;
        //dir62 = null;
        loc62 = loc40.translate(4, -2);


        
        
            
        //value74 = 0;
        //dir74 = null;
        loc74 = loc40.translate(-2, -4);


        if (rc.onTheMap(loc74)) {
            map74 = rc.senseMapInfo(loc74);
        } else {
            map74 = null;
        }
        
            
        //value78 = 0;
        //dir78 = null;
        loc78 = loc40.translate(2, -4);


        
        
        }
    }
    
    private static void updateGlobalVisionW() throws GameActionException {
        if (CatManager.nearestCatPart != null) {
            
        //value40 = 0;
        //dir40 = null;
        loc40 = loc40.translate(0, 0);


        if (rc.onTheMap(loc40)) {
            map40 = rc.senseMapInfo(loc40);
        } else {
            map40 = null;
        }
        
            
        //value31 = 0;
        //dir31 = null;
        loc31 = loc40.translate(0, 1);


        
        
            
        //value39 = 0;
        //dir39 = null;
        loc39 = loc40.translate(-1, 0);


        if (rc.onTheMap(loc39)) {
            map39 = rc.senseMapInfo(loc39);
        } else {
            map39 = null;
        }
        
            
        //value41 = 0;
        //dir41 = null;
        loc41 = loc40.translate(1, 0);


        
        
            
        //value49 = 0;
        //dir49 = null;
        loc49 = loc40.translate(0, -1);


        
        
            
        //value30 = 0;
        //dir30 = null;
        loc30 = loc40.translate(-1, 1);


        if (rc.onTheMap(loc30)) {
            map30 = rc.senseMapInfo(loc30);
        } else {
            map30 = null;
        }
        
            
        //value32 = 0;
        //dir32 = null;
        loc32 = loc40.translate(1, 1);


        
        
            
        //value48 = 0;
        //dir48 = null;
        loc48 = loc40.translate(-1, -1);


        if (rc.onTheMap(loc48)) {
            map48 = rc.senseMapInfo(loc48);
        } else {
            map48 = null;
        }
        
            
        //value50 = 0;
        //dir50 = null;
        loc50 = loc40.translate(1, -1);


        
        
            
        //value22 = 0;
        //dir22 = null;
        loc22 = loc40.translate(0, 2);


        
        
            
        //value38 = 0;
        //dir38 = null;
        loc38 = loc40.translate(-2, 0);


        if (rc.onTheMap(loc38)) {
            map38 = rc.senseMapInfo(loc38);
        } else {
            map38 = null;
        }
        
            
        //value42 = 0;
        //dir42 = null;
        loc42 = loc40.translate(2, 0);


        
        
            
        //value58 = 0;
        //dir58 = null;
        loc58 = loc40.translate(0, -2);


        
        
            
        //value21 = 0;
        //dir21 = null;
        loc21 = loc40.translate(-1, 2);


        
        
            
        //value23 = 0;
        //dir23 = null;
        loc23 = loc40.translate(1, 2);


        
        
            
        //value29 = 0;
        //dir29 = null;
        loc29 = loc40.translate(-2, 1);


        if (rc.onTheMap(loc29)) {
            map29 = rc.senseMapInfo(loc29);
        } else {
            map29 = null;
        }
        
            
        //value33 = 0;
        //dir33 = null;
        loc33 = loc40.translate(2, 1);


        
        
            
        //value47 = 0;
        //dir47 = null;
        loc47 = loc40.translate(-2, -1);


        if (rc.onTheMap(loc47)) {
            map47 = rc.senseMapInfo(loc47);
        } else {
            map47 = null;
        }
        
            
        //value51 = 0;
        //dir51 = null;
        loc51 = loc40.translate(2, -1);


        
        
            
        //value57 = 0;
        //dir57 = null;
        loc57 = loc40.translate(-1, -2);


        
        
            
        //value59 = 0;
        //dir59 = null;
        loc59 = loc40.translate(1, -2);


        
        
            
        //value20 = 0;
        //dir20 = null;
        loc20 = loc40.translate(-2, 2);


        if (rc.onTheMap(loc20)) {
            map20 = rc.senseMapInfo(loc20);
        } else {
            map20 = null;
        }
        
            
        //value24 = 0;
        //dir24 = null;
        loc24 = loc40.translate(2, 2);


        
        
            
        //value56 = 0;
        //dir56 = null;
        loc56 = loc40.translate(-2, -2);


        if (rc.onTheMap(loc56)) {
            map56 = rc.senseMapInfo(loc56);
        } else {
            map56 = null;
        }
        
            
        //value60 = 0;
        //dir60 = null;
        loc60 = loc40.translate(2, -2);


        
        
            
        //value13 = 0;
        //dir13 = null;
        loc13 = loc40.translate(0, 3);


        
        
            
        //value37 = 0;
        //dir37 = null;
        loc37 = loc40.translate(-3, 0);


        if (rc.onTheMap(loc37)) {
            map37 = rc.senseMapInfo(loc37);
        } else {
            map37 = null;
        }
        
            
        //value43 = 0;
        //dir43 = null;
        loc43 = loc40.translate(3, 0);


        
        
            
        //value67 = 0;
        //dir67 = null;
        loc67 = loc40.translate(0, -3);


        
        
            
        //value12 = 0;
        //dir12 = null;
        loc12 = loc40.translate(-1, 3);


        
        
            
        //value14 = 0;
        //dir14 = null;
        loc14 = loc40.translate(1, 3);


        
        
            
        //value28 = 0;
        //dir28 = null;
        loc28 = loc40.translate(-3, 1);


        if (rc.onTheMap(loc28)) {
            map28 = rc.senseMapInfo(loc28);
        } else {
            map28 = null;
        }
        
            
        //value34 = 0;
        //dir34 = null;
        loc34 = loc40.translate(3, 1);


        
        
            
        //value46 = 0;
        //dir46 = null;
        loc46 = loc40.translate(-3, -1);


        if (rc.onTheMap(loc46)) {
            map46 = rc.senseMapInfo(loc46);
        } else {
            map46 = null;
        }
        
            
        //value52 = 0;
        //dir52 = null;
        loc52 = loc40.translate(3, -1);


        
        
            
        //value66 = 0;
        //dir66 = null;
        loc66 = loc40.translate(-1, -3);


        
        
            
        //value68 = 0;
        //dir68 = null;
        loc68 = loc40.translate(1, -3);


        
        
            
        //value11 = 0;
        //dir11 = null;
        loc11 = loc40.translate(-2, 3);


        
        
            
        //value15 = 0;
        //dir15 = null;
        loc15 = loc40.translate(2, 3);


        
        
            
        //value19 = 0;
        //dir19 = null;
        loc19 = loc40.translate(-3, 2);


        if (rc.onTheMap(loc19)) {
            map19 = rc.senseMapInfo(loc19);
        } else {
            map19 = null;
        }
        
            
        //value25 = 0;
        //dir25 = null;
        loc25 = loc40.translate(3, 2);


        
        
            
        //value55 = 0;
        //dir55 = null;
        loc55 = loc40.translate(-3, -2);


        if (rc.onTheMap(loc55)) {
            map55 = rc.senseMapInfo(loc55);
        } else {
            map55 = null;
        }
        
            
        //value61 = 0;
        //dir61 = null;
        loc61 = loc40.translate(3, -2);


        
        
            
        //value65 = 0;
        //dir65 = null;
        loc65 = loc40.translate(-2, -3);


        
        
            
        //value69 = 0;
        //dir69 = null;
        loc69 = loc40.translate(2, -3);


        
        
            
        //value4 = 0;
        //dir4 = null;
        loc4 = loc40.translate(0, 4);


        
        
            
        //value36 = 0;
        //dir36 = null;
        loc36 = loc40.translate(-4, 0);


        if (rc.onTheMap(loc36)) {
            map36 = rc.senseMapInfo(loc36);
        } else {
            map36 = null;
        }
        
            
        //value44 = 0;
        //dir44 = null;
        loc44 = loc40.translate(4, 0);


        
        
            
        //value76 = 0;
        //dir76 = null;
        loc76 = loc40.translate(0, -4);


        
        
            
        //value3 = 0;
        //dir3 = null;
        loc3 = loc40.translate(-1, 4);


        
        
            
        //value5 = 0;
        //dir5 = null;
        loc5 = loc40.translate(1, 4);


        
        
            
        //value27 = 0;
        //dir27 = null;
        loc27 = loc40.translate(-4, 1);


        if (rc.onTheMap(loc27)) {
            map27 = rc.senseMapInfo(loc27);
        } else {
            map27 = null;
        }
        
            
        //value35 = 0;
        //dir35 = null;
        loc35 = loc40.translate(4, 1);


        
        
            
        //value45 = 0;
        //dir45 = null;
        loc45 = loc40.translate(-4, -1);


        if (rc.onTheMap(loc45)) {
            map45 = rc.senseMapInfo(loc45);
        } else {
            map45 = null;
        }
        
            
        //value53 = 0;
        //dir53 = null;
        loc53 = loc40.translate(4, -1);


        
        
            
        //value75 = 0;
        //dir75 = null;
        loc75 = loc40.translate(-1, -4);


        
        
            
        //value77 = 0;
        //dir77 = null;
        loc77 = loc40.translate(1, -4);


        
        
            
        //value10 = 0;
        //dir10 = null;
        loc10 = loc40.translate(-3, 3);


        if (rc.onTheMap(loc10)) {
            map10 = rc.senseMapInfo(loc10);
        } else {
            map10 = null;
        }
        
            
        //value16 = 0;
        //dir16 = null;
        loc16 = loc40.translate(3, 3);


        
        
            
        //value64 = 0;
        //dir64 = null;
        loc64 = loc40.translate(-3, -3);


        if (rc.onTheMap(loc64)) {
            map64 = rc.senseMapInfo(loc64);
        } else {
            map64 = null;
        }
        
            
        //value70 = 0;
        //dir70 = null;
        loc70 = loc40.translate(3, -3);


        
        
            
        //value2 = 0;
        //dir2 = null;
        loc2 = loc40.translate(-2, 4);


        
        
            
        //value6 = 0;
        //dir6 = null;
        loc6 = loc40.translate(2, 4);


        
        
            
        //value18 = 0;
        //dir18 = null;
        loc18 = loc40.translate(-4, 2);


        if (rc.onTheMap(loc18)) {
            map18 = rc.senseMapInfo(loc18);
        } else {
            map18 = null;
        }
        
            
        //value26 = 0;
        //dir26 = null;
        loc26 = loc40.translate(4, 2);


        
        
            
        //value54 = 0;
        //dir54 = null;
        loc54 = loc40.translate(-4, -2);


        if (rc.onTheMap(loc54)) {
            map54 = rc.senseMapInfo(loc54);
        } else {
            map54 = null;
        }
        
            
        //value62 = 0;
        //dir62 = null;
        loc62 = loc40.translate(4, -2);


        
        
            
        //value74 = 0;
        //dir74 = null;
        loc74 = loc40.translate(-2, -4);


        
        
            
        //value78 = 0;
        //dir78 = null;
        loc78 = loc40.translate(2, -4);


        
        
        } else {
            
        //value40 = 0;
        //dir40 = null;
        loc40 = loc40.translate(0, 0);


        if (rc.onTheMap(loc40)) {
            map40 = rc.senseMapInfo(loc40);
        } else {
            map40 = null;
        }
        
            
        //value31 = 0;
        //dir31 = null;
        loc31 = loc40.translate(0, 1);


        
        
            
        //value39 = 0;
        //dir39 = null;
        loc39 = loc40.translate(-1, 0);


        if (rc.onTheMap(loc39)) {
            map39 = rc.senseMapInfo(loc39);
        } else {
            map39 = null;
        }
        
            
        //value41 = 0;
        //dir41 = null;
        loc41 = loc40.translate(1, 0);


        
        
            
        //value49 = 0;
        //dir49 = null;
        loc49 = loc40.translate(0, -1);


        
        
            
        //value30 = 0;
        //dir30 = null;
        loc30 = loc40.translate(-1, 1);


        if (rc.onTheMap(loc30)) {
            map30 = rc.senseMapInfo(loc30);
        } else {
            map30 = null;
        }
        
            
        //value32 = 0;
        //dir32 = null;
        loc32 = loc40.translate(1, 1);


        
        
            
        //value48 = 0;
        //dir48 = null;
        loc48 = loc40.translate(-1, -1);


        if (rc.onTheMap(loc48)) {
            map48 = rc.senseMapInfo(loc48);
        } else {
            map48 = null;
        }
        
            
        //value50 = 0;
        //dir50 = null;
        loc50 = loc40.translate(1, -1);


        
        
            
        //value22 = 0;
        //dir22 = null;
        loc22 = loc40.translate(0, 2);


        
        
            
        //value38 = 0;
        //dir38 = null;
        loc38 = loc40.translate(-2, 0);


        if (rc.onTheMap(loc38)) {
            map38 = rc.senseMapInfo(loc38);
        } else {
            map38 = null;
        }
        
            
        //value42 = 0;
        //dir42 = null;
        loc42 = loc40.translate(2, 0);


        
        
            
        //value58 = 0;
        //dir58 = null;
        loc58 = loc40.translate(0, -2);


        
        
            
        //value21 = 0;
        //dir21 = null;
        loc21 = loc40.translate(-1, 2);


        
        
            
        //value23 = 0;
        //dir23 = null;
        loc23 = loc40.translate(1, 2);


        
        
            
        //value29 = 0;
        //dir29 = null;
        loc29 = loc40.translate(-2, 1);


        if (rc.onTheMap(loc29)) {
            map29 = rc.senseMapInfo(loc29);
        } else {
            map29 = null;
        }
        
            
        //value33 = 0;
        //dir33 = null;
        loc33 = loc40.translate(2, 1);


        
        
            
        //value47 = 0;
        //dir47 = null;
        loc47 = loc40.translate(-2, -1);


        if (rc.onTheMap(loc47)) {
            map47 = rc.senseMapInfo(loc47);
        } else {
            map47 = null;
        }
        
            
        //value51 = 0;
        //dir51 = null;
        loc51 = loc40.translate(2, -1);


        
        
            
        //value57 = 0;
        //dir57 = null;
        loc57 = loc40.translate(-1, -2);


        
        
            
        //value59 = 0;
        //dir59 = null;
        loc59 = loc40.translate(1, -2);


        
        
            
        //value20 = 0;
        //dir20 = null;
        loc20 = loc40.translate(-2, 2);


        if (rc.onTheMap(loc20)) {
            map20 = rc.senseMapInfo(loc20);
        } else {
            map20 = null;
        }
        
            
        //value24 = 0;
        //dir24 = null;
        loc24 = loc40.translate(2, 2);


        
        
            
        //value56 = 0;
        //dir56 = null;
        loc56 = loc40.translate(-2, -2);


        if (rc.onTheMap(loc56)) {
            map56 = rc.senseMapInfo(loc56);
        } else {
            map56 = null;
        }
        
            
        //value60 = 0;
        //dir60 = null;
        loc60 = loc40.translate(2, -2);


        
        
            
        //value13 = 0;
        //dir13 = null;
        loc13 = loc40.translate(0, 3);


        
        
            
        //value37 = 0;
        //dir37 = null;
        loc37 = loc40.translate(-3, 0);


        if (rc.onTheMap(loc37)) {
            map37 = rc.senseMapInfo(loc37);
        } else {
            map37 = null;
        }
        
            
        //value43 = 0;
        //dir43 = null;
        loc43 = loc40.translate(3, 0);


        
        
            
        //value67 = 0;
        //dir67 = null;
        loc67 = loc40.translate(0, -3);


        
        
            
        //value12 = 0;
        //dir12 = null;
        loc12 = loc40.translate(-1, 3);


        
        
            
        //value14 = 0;
        //dir14 = null;
        loc14 = loc40.translate(1, 3);


        
        
            
        //value28 = 0;
        //dir28 = null;
        loc28 = loc40.translate(-3, 1);


        if (rc.onTheMap(loc28)) {
            map28 = rc.senseMapInfo(loc28);
        } else {
            map28 = null;
        }
        
            
        //value34 = 0;
        //dir34 = null;
        loc34 = loc40.translate(3, 1);


        
        
            
        //value46 = 0;
        //dir46 = null;
        loc46 = loc40.translate(-3, -1);


        if (rc.onTheMap(loc46)) {
            map46 = rc.senseMapInfo(loc46);
        } else {
            map46 = null;
        }
        
            
        //value52 = 0;
        //dir52 = null;
        loc52 = loc40.translate(3, -1);


        
        
            
        //value66 = 0;
        //dir66 = null;
        loc66 = loc40.translate(-1, -3);


        
        
            
        //value68 = 0;
        //dir68 = null;
        loc68 = loc40.translate(1, -3);


        
        
            
        //value11 = 0;
        //dir11 = null;
        loc11 = loc40.translate(-2, 3);


        
        
            
        //value15 = 0;
        //dir15 = null;
        loc15 = loc40.translate(2, 3);


        
        
            
        //value19 = 0;
        //dir19 = null;
        loc19 = loc40.translate(-3, 2);


        if (rc.onTheMap(loc19)) {
            map19 = rc.senseMapInfo(loc19);
        } else {
            map19 = null;
        }
        
            
        //value25 = 0;
        //dir25 = null;
        loc25 = loc40.translate(3, 2);


        
        
            
        //value55 = 0;
        //dir55 = null;
        loc55 = loc40.translate(-3, -2);


        if (rc.onTheMap(loc55)) {
            map55 = rc.senseMapInfo(loc55);
        } else {
            map55 = null;
        }
        
            
        //value61 = 0;
        //dir61 = null;
        loc61 = loc40.translate(3, -2);


        
        
            
        //value65 = 0;
        //dir65 = null;
        loc65 = loc40.translate(-2, -3);


        
        
            
        //value69 = 0;
        //dir69 = null;
        loc69 = loc40.translate(2, -3);


        
        
            
        //value4 = 0;
        //dir4 = null;
        loc4 = loc40.translate(0, 4);


        
        
            
        //value36 = 0;
        //dir36 = null;
        loc36 = loc40.translate(-4, 0);


        if (rc.onTheMap(loc36)) {
            map36 = rc.senseMapInfo(loc36);
        } else {
            map36 = null;
        }
        
            
        //value44 = 0;
        //dir44 = null;
        loc44 = loc40.translate(4, 0);


        
        
            
        //value76 = 0;
        //dir76 = null;
        loc76 = loc40.translate(0, -4);


        
        
            
        //value3 = 0;
        //dir3 = null;
        loc3 = loc40.translate(-1, 4);


        
        
            
        //value5 = 0;
        //dir5 = null;
        loc5 = loc40.translate(1, 4);


        
        
            
        //value27 = 0;
        //dir27 = null;
        loc27 = loc40.translate(-4, 1);


        if (rc.onTheMap(loc27)) {
            map27 = rc.senseMapInfo(loc27);
        } else {
            map27 = null;
        }
        
            
        //value35 = 0;
        //dir35 = null;
        loc35 = loc40.translate(4, 1);


        
        
            
        //value45 = 0;
        //dir45 = null;
        loc45 = loc40.translate(-4, -1);


        if (rc.onTheMap(loc45)) {
            map45 = rc.senseMapInfo(loc45);
        } else {
            map45 = null;
        }
        
            
        //value53 = 0;
        //dir53 = null;
        loc53 = loc40.translate(4, -1);


        
        
            
        //value75 = 0;
        //dir75 = null;
        loc75 = loc40.translate(-1, -4);


        
        
            
        //value77 = 0;
        //dir77 = null;
        loc77 = loc40.translate(1, -4);


        
        
            
        //value10 = 0;
        //dir10 = null;
        loc10 = loc40.translate(-3, 3);


        if (rc.onTheMap(loc10)) {
            map10 = rc.senseMapInfo(loc10);
        } else {
            map10 = null;
        }
        
            
        //value16 = 0;
        //dir16 = null;
        loc16 = loc40.translate(3, 3);


        
        
            
        //value64 = 0;
        //dir64 = null;
        loc64 = loc40.translate(-3, -3);


        if (rc.onTheMap(loc64)) {
            map64 = rc.senseMapInfo(loc64);
        } else {
            map64 = null;
        }
        
            
        //value70 = 0;
        //dir70 = null;
        loc70 = loc40.translate(3, -3);


        
        
            
        //value2 = 0;
        //dir2 = null;
        loc2 = loc40.translate(-2, 4);


        
        
            
        //value6 = 0;
        //dir6 = null;
        loc6 = loc40.translate(2, 4);


        
        
            
        //value18 = 0;
        //dir18 = null;
        loc18 = loc40.translate(-4, 2);


        if (rc.onTheMap(loc18)) {
            map18 = rc.senseMapInfo(loc18);
        } else {
            map18 = null;
        }
        
            
        //value26 = 0;
        //dir26 = null;
        loc26 = loc40.translate(4, 2);


        
        
            
        //value54 = 0;
        //dir54 = null;
        loc54 = loc40.translate(-4, -2);


        if (rc.onTheMap(loc54)) {
            map54 = rc.senseMapInfo(loc54);
        } else {
            map54 = null;
        }
        
            
        //value62 = 0;
        //dir62 = null;
        loc62 = loc40.translate(4, -2);


        
        
            
        //value74 = 0;
        //dir74 = null;
        loc74 = loc40.translate(-2, -4);


        
        
            
        //value78 = 0;
        //dir78 = null;
        loc78 = loc40.translate(2, -4);


        
        
        }
    }
    
    private static void updateGlobalVisionNW() throws GameActionException {
        if (CatManager.nearestCatPart != null) {
            
        //value40 = 0;
        //dir40 = null;
        loc40 = loc40.translate(0, 0);


        if (rc.onTheMap(loc40)) {
            map40 = rc.senseMapInfo(loc40);
        } else {
            map40 = null;
        }
        
            
        //value31 = 0;
        //dir31 = null;
        loc31 = loc40.translate(0, 1);


        if (rc.onTheMap(loc31)) {
            map31 = rc.senseMapInfo(loc31);
        } else {
            map31 = null;
        }
        
            
        //value39 = 0;
        //dir39 = null;
        loc39 = loc40.translate(-1, 0);


        if (rc.onTheMap(loc39)) {
            map39 = rc.senseMapInfo(loc39);
        } else {
            map39 = null;
        }
        
            
        //value41 = 0;
        //dir41 = null;
        loc41 = loc40.translate(1, 0);


        
        
            
        //value49 = 0;
        //dir49 = null;
        loc49 = loc40.translate(0, -1);


        
        
            
        //value30 = 0;
        //dir30 = null;
        loc30 = loc40.translate(-1, 1);


        if (rc.onTheMap(loc30)) {
            map30 = rc.senseMapInfo(loc30);
        } else {
            map30 = null;
        }
        
            
        //value32 = 0;
        //dir32 = null;
        loc32 = loc40.translate(1, 1);


        
        
            
        //value48 = 0;
        //dir48 = null;
        loc48 = loc40.translate(-1, -1);


        
        
            
        //value50 = 0;
        //dir50 = null;
        loc50 = loc40.translate(1, -1);


        
        
            
        //value22 = 0;
        //dir22 = null;
        loc22 = loc40.translate(0, 2);


        if (rc.onTheMap(loc22)) {
            map22 = rc.senseMapInfo(loc22);
        } else {
            map22 = null;
        }
        
            
        //value38 = 0;
        //dir38 = null;
        loc38 = loc40.translate(-2, 0);


        if (rc.onTheMap(loc38)) {
            map38 = rc.senseMapInfo(loc38);
        } else {
            map38 = null;
        }
        
            
        //value42 = 0;
        //dir42 = null;
        loc42 = loc40.translate(2, 0);


        
        
            
        //value58 = 0;
        //dir58 = null;
        loc58 = loc40.translate(0, -2);


        
        
            
        //value21 = 0;
        //dir21 = null;
        loc21 = loc40.translate(-1, 2);


        if (rc.onTheMap(loc21)) {
            map21 = rc.senseMapInfo(loc21);
        } else {
            map21 = null;
        }
        
            
        //value23 = 0;
        //dir23 = null;
        loc23 = loc40.translate(1, 2);


        
        
            
        //value29 = 0;
        //dir29 = null;
        loc29 = loc40.translate(-2, 1);


        if (rc.onTheMap(loc29)) {
            map29 = rc.senseMapInfo(loc29);
        } else {
            map29 = null;
        }
        
            
        //value33 = 0;
        //dir33 = null;
        loc33 = loc40.translate(2, 1);


        
        
            
        //value47 = 0;
        //dir47 = null;
        loc47 = loc40.translate(-2, -1);


        
        
            
        //value51 = 0;
        //dir51 = null;
        loc51 = loc40.translate(2, -1);


        
        
            
        //value57 = 0;
        //dir57 = null;
        loc57 = loc40.translate(-1, -2);


        
        
            
        //value59 = 0;
        //dir59 = null;
        loc59 = loc40.translate(1, -2);


        
        
            
        //value20 = 0;
        //dir20 = null;
        loc20 = loc40.translate(-2, 2);


        if (rc.onTheMap(loc20)) {
            map20 = rc.senseMapInfo(loc20);
        } else {
            map20 = null;
        }
        
            
        //value24 = 0;
        //dir24 = null;
        loc24 = loc40.translate(2, 2);


        
        
            
        //value56 = 0;
        //dir56 = null;
        loc56 = loc40.translate(-2, -2);


        
        
            
        //value60 = 0;
        //dir60 = null;
        loc60 = loc40.translate(2, -2);


        
        
            
        //value13 = 0;
        //dir13 = null;
        loc13 = loc40.translate(0, 3);


        if (rc.onTheMap(loc13)) {
            map13 = rc.senseMapInfo(loc13);
        } else {
            map13 = null;
        }
        
            
        //value37 = 0;
        //dir37 = null;
        loc37 = loc40.translate(-3, 0);


        if (rc.onTheMap(loc37)) {
            map37 = rc.senseMapInfo(loc37);
        } else {
            map37 = null;
        }
        
            
        //value43 = 0;
        //dir43 = null;
        loc43 = loc40.translate(3, 0);


        
        
            
        //value67 = 0;
        //dir67 = null;
        loc67 = loc40.translate(0, -3);


        
        
            
        //value12 = 0;
        //dir12 = null;
        loc12 = loc40.translate(-1, 3);


        if (rc.onTheMap(loc12)) {
            map12 = rc.senseMapInfo(loc12);
        } else {
            map12 = null;
        }
        
            
        //value14 = 0;
        //dir14 = null;
        loc14 = loc40.translate(1, 3);


        
        
            
        //value28 = 0;
        //dir28 = null;
        loc28 = loc40.translate(-3, 1);


        if (rc.onTheMap(loc28)) {
            map28 = rc.senseMapInfo(loc28);
        } else {
            map28 = null;
        }
        
            
        //value34 = 0;
        //dir34 = null;
        loc34 = loc40.translate(3, 1);


        
        
            
        //value46 = 0;
        //dir46 = null;
        loc46 = loc40.translate(-3, -1);


        
        
            
        //value52 = 0;
        //dir52 = null;
        loc52 = loc40.translate(3, -1);


        
        
            
        //value66 = 0;
        //dir66 = null;
        loc66 = loc40.translate(-1, -3);


        
        
            
        //value68 = 0;
        //dir68 = null;
        loc68 = loc40.translate(1, -3);


        
        
            
        //value11 = 0;
        //dir11 = null;
        loc11 = loc40.translate(-2, 3);


        if (rc.onTheMap(loc11)) {
            map11 = rc.senseMapInfo(loc11);
        } else {
            map11 = null;
        }
        
            
        //value15 = 0;
        //dir15 = null;
        loc15 = loc40.translate(2, 3);


        
        
            
        //value19 = 0;
        //dir19 = null;
        loc19 = loc40.translate(-3, 2);


        if (rc.onTheMap(loc19)) {
            map19 = rc.senseMapInfo(loc19);
        } else {
            map19 = null;
        }
        
            
        //value25 = 0;
        //dir25 = null;
        loc25 = loc40.translate(3, 2);


        
        
            
        //value55 = 0;
        //dir55 = null;
        loc55 = loc40.translate(-3, -2);


        
        
            
        //value61 = 0;
        //dir61 = null;
        loc61 = loc40.translate(3, -2);


        
        
            
        //value65 = 0;
        //dir65 = null;
        loc65 = loc40.translate(-2, -3);


        
        
            
        //value69 = 0;
        //dir69 = null;
        loc69 = loc40.translate(2, -3);


        
        
            
        //value4 = 0;
        //dir4 = null;
        loc4 = loc40.translate(0, 4);


        if (rc.onTheMap(loc4)) {
            map4 = rc.senseMapInfo(loc4);
        } else {
            map4 = null;
        }
        
            
        //value36 = 0;
        //dir36 = null;
        loc36 = loc40.translate(-4, 0);


        if (rc.onTheMap(loc36)) {
            map36 = rc.senseMapInfo(loc36);
        } else {
            map36 = null;
        }
        
            
        //value44 = 0;
        //dir44 = null;
        loc44 = loc40.translate(4, 0);


        
        
            
        //value76 = 0;
        //dir76 = null;
        loc76 = loc40.translate(0, -4);


        
        
            
        //value3 = 0;
        //dir3 = null;
        loc3 = loc40.translate(-1, 4);


        if (rc.onTheMap(loc3)) {
            map3 = rc.senseMapInfo(loc3);
        } else {
            map3 = null;
        }
        
            
        //value5 = 0;
        //dir5 = null;
        loc5 = loc40.translate(1, 4);


        
        
            
        //value27 = 0;
        //dir27 = null;
        loc27 = loc40.translate(-4, 1);


        if (rc.onTheMap(loc27)) {
            map27 = rc.senseMapInfo(loc27);
        } else {
            map27 = null;
        }
        
            
        //value35 = 0;
        //dir35 = null;
        loc35 = loc40.translate(4, 1);


        
        
            
        //value45 = 0;
        //dir45 = null;
        loc45 = loc40.translate(-4, -1);


        
        
            
        //value53 = 0;
        //dir53 = null;
        loc53 = loc40.translate(4, -1);


        
        
            
        //value75 = 0;
        //dir75 = null;
        loc75 = loc40.translate(-1, -4);


        
        
            
        //value77 = 0;
        //dir77 = null;
        loc77 = loc40.translate(1, -4);


        
        
            
        //value10 = 0;
        //dir10 = null;
        loc10 = loc40.translate(-3, 3);


        if (rc.onTheMap(loc10)) {
            map10 = rc.senseMapInfo(loc10);
        } else {
            map10 = null;
        }
        
            
        //value16 = 0;
        //dir16 = null;
        loc16 = loc40.translate(3, 3);


        
        
            
        //value64 = 0;
        //dir64 = null;
        loc64 = loc40.translate(-3, -3);


        
        
            
        //value70 = 0;
        //dir70 = null;
        loc70 = loc40.translate(3, -3);


        
        
            
        //value2 = 0;
        //dir2 = null;
        loc2 = loc40.translate(-2, 4);


        if (rc.onTheMap(loc2)) {
            map2 = rc.senseMapInfo(loc2);
        } else {
            map2 = null;
        }
        
            
        //value6 = 0;
        //dir6 = null;
        loc6 = loc40.translate(2, 4);


        
        
            
        //value18 = 0;
        //dir18 = null;
        loc18 = loc40.translate(-4, 2);


        if (rc.onTheMap(loc18)) {
            map18 = rc.senseMapInfo(loc18);
        } else {
            map18 = null;
        }
        
            
        //value26 = 0;
        //dir26 = null;
        loc26 = loc40.translate(4, 2);


        
        
            
        //value54 = 0;
        //dir54 = null;
        loc54 = loc40.translate(-4, -2);


        
        
            
        //value62 = 0;
        //dir62 = null;
        loc62 = loc40.translate(4, -2);


        
        
            
        //value74 = 0;
        //dir74 = null;
        loc74 = loc40.translate(-2, -4);


        
        
            
        //value78 = 0;
        //dir78 = null;
        loc78 = loc40.translate(2, -4);


        
        
        } else {
            
        //value40 = 0;
        //dir40 = null;
        loc40 = loc40.translate(0, 0);


        if (rc.onTheMap(loc40)) {
            map40 = rc.senseMapInfo(loc40);
        } else {
            map40 = null;
        }
        
            
        //value31 = 0;
        //dir31 = null;
        loc31 = loc40.translate(0, 1);


        if (rc.onTheMap(loc31)) {
            map31 = rc.senseMapInfo(loc31);
        } else {
            map31 = null;
        }
        
            
        //value39 = 0;
        //dir39 = null;
        loc39 = loc40.translate(-1, 0);


        if (rc.onTheMap(loc39)) {
            map39 = rc.senseMapInfo(loc39);
        } else {
            map39 = null;
        }
        
            
        //value41 = 0;
        //dir41 = null;
        loc41 = loc40.translate(1, 0);


        
        
            
        //value49 = 0;
        //dir49 = null;
        loc49 = loc40.translate(0, -1);


        
        
            
        //value30 = 0;
        //dir30 = null;
        loc30 = loc40.translate(-1, 1);


        if (rc.onTheMap(loc30)) {
            map30 = rc.senseMapInfo(loc30);
        } else {
            map30 = null;
        }
        
            
        //value32 = 0;
        //dir32 = null;
        loc32 = loc40.translate(1, 1);


        
        
            
        //value48 = 0;
        //dir48 = null;
        loc48 = loc40.translate(-1, -1);


        
        
            
        //value50 = 0;
        //dir50 = null;
        loc50 = loc40.translate(1, -1);


        
        
            
        //value22 = 0;
        //dir22 = null;
        loc22 = loc40.translate(0, 2);


        if (rc.onTheMap(loc22)) {
            map22 = rc.senseMapInfo(loc22);
        } else {
            map22 = null;
        }
        
            
        //value38 = 0;
        //dir38 = null;
        loc38 = loc40.translate(-2, 0);


        if (rc.onTheMap(loc38)) {
            map38 = rc.senseMapInfo(loc38);
        } else {
            map38 = null;
        }
        
            
        //value42 = 0;
        //dir42 = null;
        loc42 = loc40.translate(2, 0);


        
        
            
        //value58 = 0;
        //dir58 = null;
        loc58 = loc40.translate(0, -2);


        
        
            
        //value21 = 0;
        //dir21 = null;
        loc21 = loc40.translate(-1, 2);


        if (rc.onTheMap(loc21)) {
            map21 = rc.senseMapInfo(loc21);
        } else {
            map21 = null;
        }
        
            
        //value23 = 0;
        //dir23 = null;
        loc23 = loc40.translate(1, 2);


        
        
            
        //value29 = 0;
        //dir29 = null;
        loc29 = loc40.translate(-2, 1);


        if (rc.onTheMap(loc29)) {
            map29 = rc.senseMapInfo(loc29);
        } else {
            map29 = null;
        }
        
            
        //value33 = 0;
        //dir33 = null;
        loc33 = loc40.translate(2, 1);


        
        
            
        //value47 = 0;
        //dir47 = null;
        loc47 = loc40.translate(-2, -1);


        
        
            
        //value51 = 0;
        //dir51 = null;
        loc51 = loc40.translate(2, -1);


        
        
            
        //value57 = 0;
        //dir57 = null;
        loc57 = loc40.translate(-1, -2);


        
        
            
        //value59 = 0;
        //dir59 = null;
        loc59 = loc40.translate(1, -2);


        
        
            
        //value20 = 0;
        //dir20 = null;
        loc20 = loc40.translate(-2, 2);


        if (rc.onTheMap(loc20)) {
            map20 = rc.senseMapInfo(loc20);
        } else {
            map20 = null;
        }
        
            
        //value24 = 0;
        //dir24 = null;
        loc24 = loc40.translate(2, 2);


        
        
            
        //value56 = 0;
        //dir56 = null;
        loc56 = loc40.translate(-2, -2);


        
        
            
        //value60 = 0;
        //dir60 = null;
        loc60 = loc40.translate(2, -2);


        
        
            
        //value13 = 0;
        //dir13 = null;
        loc13 = loc40.translate(0, 3);


        if (rc.onTheMap(loc13)) {
            map13 = rc.senseMapInfo(loc13);
        } else {
            map13 = null;
        }
        
            
        //value37 = 0;
        //dir37 = null;
        loc37 = loc40.translate(-3, 0);


        if (rc.onTheMap(loc37)) {
            map37 = rc.senseMapInfo(loc37);
        } else {
            map37 = null;
        }
        
            
        //value43 = 0;
        //dir43 = null;
        loc43 = loc40.translate(3, 0);


        
        
            
        //value67 = 0;
        //dir67 = null;
        loc67 = loc40.translate(0, -3);


        
        
            
        //value12 = 0;
        //dir12 = null;
        loc12 = loc40.translate(-1, 3);


        if (rc.onTheMap(loc12)) {
            map12 = rc.senseMapInfo(loc12);
        } else {
            map12 = null;
        }
        
            
        //value14 = 0;
        //dir14 = null;
        loc14 = loc40.translate(1, 3);


        
        
            
        //value28 = 0;
        //dir28 = null;
        loc28 = loc40.translate(-3, 1);


        if (rc.onTheMap(loc28)) {
            map28 = rc.senseMapInfo(loc28);
        } else {
            map28 = null;
        }
        
            
        //value34 = 0;
        //dir34 = null;
        loc34 = loc40.translate(3, 1);


        
        
            
        //value46 = 0;
        //dir46 = null;
        loc46 = loc40.translate(-3, -1);


        
        
            
        //value52 = 0;
        //dir52 = null;
        loc52 = loc40.translate(3, -1);


        
        
            
        //value66 = 0;
        //dir66 = null;
        loc66 = loc40.translate(-1, -3);


        
        
            
        //value68 = 0;
        //dir68 = null;
        loc68 = loc40.translate(1, -3);


        
        
            
        //value11 = 0;
        //dir11 = null;
        loc11 = loc40.translate(-2, 3);


        if (rc.onTheMap(loc11)) {
            map11 = rc.senseMapInfo(loc11);
        } else {
            map11 = null;
        }
        
            
        //value15 = 0;
        //dir15 = null;
        loc15 = loc40.translate(2, 3);


        
        
            
        //value19 = 0;
        //dir19 = null;
        loc19 = loc40.translate(-3, 2);


        if (rc.onTheMap(loc19)) {
            map19 = rc.senseMapInfo(loc19);
        } else {
            map19 = null;
        }
        
            
        //value25 = 0;
        //dir25 = null;
        loc25 = loc40.translate(3, 2);


        
        
            
        //value55 = 0;
        //dir55 = null;
        loc55 = loc40.translate(-3, -2);


        
        
            
        //value61 = 0;
        //dir61 = null;
        loc61 = loc40.translate(3, -2);


        
        
            
        //value65 = 0;
        //dir65 = null;
        loc65 = loc40.translate(-2, -3);


        
        
            
        //value69 = 0;
        //dir69 = null;
        loc69 = loc40.translate(2, -3);


        
        
            
        //value4 = 0;
        //dir4 = null;
        loc4 = loc40.translate(0, 4);


        if (rc.onTheMap(loc4)) {
            map4 = rc.senseMapInfo(loc4);
        } else {
            map4 = null;
        }
        
            
        //value36 = 0;
        //dir36 = null;
        loc36 = loc40.translate(-4, 0);


        if (rc.onTheMap(loc36)) {
            map36 = rc.senseMapInfo(loc36);
        } else {
            map36 = null;
        }
        
            
        //value44 = 0;
        //dir44 = null;
        loc44 = loc40.translate(4, 0);


        
        
            
        //value76 = 0;
        //dir76 = null;
        loc76 = loc40.translate(0, -4);


        
        
            
        //value3 = 0;
        //dir3 = null;
        loc3 = loc40.translate(-1, 4);


        if (rc.onTheMap(loc3)) {
            map3 = rc.senseMapInfo(loc3);
        } else {
            map3 = null;
        }
        
            
        //value5 = 0;
        //dir5 = null;
        loc5 = loc40.translate(1, 4);


        
        
            
        //value27 = 0;
        //dir27 = null;
        loc27 = loc40.translate(-4, 1);


        if (rc.onTheMap(loc27)) {
            map27 = rc.senseMapInfo(loc27);
        } else {
            map27 = null;
        }
        
            
        //value35 = 0;
        //dir35 = null;
        loc35 = loc40.translate(4, 1);


        
        
            
        //value45 = 0;
        //dir45 = null;
        loc45 = loc40.translate(-4, -1);


        
        
            
        //value53 = 0;
        //dir53 = null;
        loc53 = loc40.translate(4, -1);


        
        
            
        //value75 = 0;
        //dir75 = null;
        loc75 = loc40.translate(-1, -4);


        
        
            
        //value77 = 0;
        //dir77 = null;
        loc77 = loc40.translate(1, -4);


        
        
            
        //value10 = 0;
        //dir10 = null;
        loc10 = loc40.translate(-3, 3);


        if (rc.onTheMap(loc10)) {
            map10 = rc.senseMapInfo(loc10);
        } else {
            map10 = null;
        }
        
            
        //value16 = 0;
        //dir16 = null;
        loc16 = loc40.translate(3, 3);


        
        
            
        //value64 = 0;
        //dir64 = null;
        loc64 = loc40.translate(-3, -3);


        
        
            
        //value70 = 0;
        //dir70 = null;
        loc70 = loc40.translate(3, -3);


        
        
            
        //value2 = 0;
        //dir2 = null;
        loc2 = loc40.translate(-2, 4);


        if (rc.onTheMap(loc2)) {
            map2 = rc.senseMapInfo(loc2);
        } else {
            map2 = null;
        }
        
            
        //value6 = 0;
        //dir6 = null;
        loc6 = loc40.translate(2, 4);


        
        
            
        //value18 = 0;
        //dir18 = null;
        loc18 = loc40.translate(-4, 2);


        if (rc.onTheMap(loc18)) {
            map18 = rc.senseMapInfo(loc18);
        } else {
            map18 = null;
        }
        
            
        //value26 = 0;
        //dir26 = null;
        loc26 = loc40.translate(4, 2);


        
        
            
        //value54 = 0;
        //dir54 = null;
        loc54 = loc40.translate(-4, -2);


        
        
            
        //value62 = 0;
        //dir62 = null;
        loc62 = loc40.translate(4, -2);


        
        
            
        //value74 = 0;
        //dir74 = null;
        loc74 = loc40.translate(-2, -4);


        
        
            
        //value78 = 0;
        //dir78 = null;
        loc78 = loc40.translate(2, -4);


        
        
        }
    }
    


    public static boolean isWall(MapLocation loc) {
        return rc.onTheMap(loc) && vals[Utils.locToInt(loc)] == WALL_BIT;
    }

    public static boolean isSeen(MapLocation loc) {
        return rc.onTheMap(loc) && vals[Utils.locToInt(loc)] > 0;
    }

    public static void printWalls() throws GameActionException {
        if(rc.onTheMap(loc40) && isWall(loc40)) rc.setIndicatorDot(loc40, 255, 255, 255);
        
        if(rc.onTheMap(loc31) && isWall(loc31)) rc.setIndicatorDot(loc31, 255, 255, 255);
        
        if(rc.onTheMap(loc39) && isWall(loc39)) rc.setIndicatorDot(loc39, 255, 255, 255);
        
        if(rc.onTheMap(loc41) && isWall(loc41)) rc.setIndicatorDot(loc41, 255, 255, 255);
        
        if(rc.onTheMap(loc49) && isWall(loc49)) rc.setIndicatorDot(loc49, 255, 255, 255);
        
        if(rc.onTheMap(loc30) && isWall(loc30)) rc.setIndicatorDot(loc30, 255, 255, 255);
        
        if(rc.onTheMap(loc32) && isWall(loc32)) rc.setIndicatorDot(loc32, 255, 255, 255);
        
        if(rc.onTheMap(loc48) && isWall(loc48)) rc.setIndicatorDot(loc48, 255, 255, 255);
        
        if(rc.onTheMap(loc50) && isWall(loc50)) rc.setIndicatorDot(loc50, 255, 255, 255);
        
        if(rc.onTheMap(loc22) && isWall(loc22)) rc.setIndicatorDot(loc22, 255, 255, 255);
        
        if(rc.onTheMap(loc38) && isWall(loc38)) rc.setIndicatorDot(loc38, 255, 255, 255);
        
        if(rc.onTheMap(loc42) && isWall(loc42)) rc.setIndicatorDot(loc42, 255, 255, 255);
        
        if(rc.onTheMap(loc58) && isWall(loc58)) rc.setIndicatorDot(loc58, 255, 255, 255);
        
        if(rc.onTheMap(loc21) && isWall(loc21)) rc.setIndicatorDot(loc21, 255, 255, 255);
        
        if(rc.onTheMap(loc23) && isWall(loc23)) rc.setIndicatorDot(loc23, 255, 255, 255);
        
        if(rc.onTheMap(loc29) && isWall(loc29)) rc.setIndicatorDot(loc29, 255, 255, 255);
        
        if(rc.onTheMap(loc33) && isWall(loc33)) rc.setIndicatorDot(loc33, 255, 255, 255);
        
        if(rc.onTheMap(loc47) && isWall(loc47)) rc.setIndicatorDot(loc47, 255, 255, 255);
        
        if(rc.onTheMap(loc51) && isWall(loc51)) rc.setIndicatorDot(loc51, 255, 255, 255);
        
        if(rc.onTheMap(loc57) && isWall(loc57)) rc.setIndicatorDot(loc57, 255, 255, 255);
        
        if(rc.onTheMap(loc59) && isWall(loc59)) rc.setIndicatorDot(loc59, 255, 255, 255);
        
        if(rc.onTheMap(loc20) && isWall(loc20)) rc.setIndicatorDot(loc20, 255, 255, 255);
        
        if(rc.onTheMap(loc24) && isWall(loc24)) rc.setIndicatorDot(loc24, 255, 255, 255);
        
        if(rc.onTheMap(loc56) && isWall(loc56)) rc.setIndicatorDot(loc56, 255, 255, 255);
        
        if(rc.onTheMap(loc60) && isWall(loc60)) rc.setIndicatorDot(loc60, 255, 255, 255);
        
        if(rc.onTheMap(loc13) && isWall(loc13)) rc.setIndicatorDot(loc13, 255, 255, 255);
        
        if(rc.onTheMap(loc37) && isWall(loc37)) rc.setIndicatorDot(loc37, 255, 255, 255);
        
        if(rc.onTheMap(loc43) && isWall(loc43)) rc.setIndicatorDot(loc43, 255, 255, 255);
        
        if(rc.onTheMap(loc67) && isWall(loc67)) rc.setIndicatorDot(loc67, 255, 255, 255);
        
        if(rc.onTheMap(loc12) && isWall(loc12)) rc.setIndicatorDot(loc12, 255, 255, 255);
        
        if(rc.onTheMap(loc14) && isWall(loc14)) rc.setIndicatorDot(loc14, 255, 255, 255);
        
        if(rc.onTheMap(loc28) && isWall(loc28)) rc.setIndicatorDot(loc28, 255, 255, 255);
        
        if(rc.onTheMap(loc34) && isWall(loc34)) rc.setIndicatorDot(loc34, 255, 255, 255);
        
        if(rc.onTheMap(loc46) && isWall(loc46)) rc.setIndicatorDot(loc46, 255, 255, 255);
        
        if(rc.onTheMap(loc52) && isWall(loc52)) rc.setIndicatorDot(loc52, 255, 255, 255);
        
        if(rc.onTheMap(loc66) && isWall(loc66)) rc.setIndicatorDot(loc66, 255, 255, 255);
        
        if(rc.onTheMap(loc68) && isWall(loc68)) rc.setIndicatorDot(loc68, 255, 255, 255);
        
        if(rc.onTheMap(loc11) && isWall(loc11)) rc.setIndicatorDot(loc11, 255, 255, 255);
        
        if(rc.onTheMap(loc15) && isWall(loc15)) rc.setIndicatorDot(loc15, 255, 255, 255);
        
        if(rc.onTheMap(loc19) && isWall(loc19)) rc.setIndicatorDot(loc19, 255, 255, 255);
        
        if(rc.onTheMap(loc25) && isWall(loc25)) rc.setIndicatorDot(loc25, 255, 255, 255);
        
        if(rc.onTheMap(loc55) && isWall(loc55)) rc.setIndicatorDot(loc55, 255, 255, 255);
        
        if(rc.onTheMap(loc61) && isWall(loc61)) rc.setIndicatorDot(loc61, 255, 255, 255);
        
        if(rc.onTheMap(loc65) && isWall(loc65)) rc.setIndicatorDot(loc65, 255, 255, 255);
        
        if(rc.onTheMap(loc69) && isWall(loc69)) rc.setIndicatorDot(loc69, 255, 255, 255);
        
        if(rc.onTheMap(loc4) && isWall(loc4)) rc.setIndicatorDot(loc4, 255, 255, 255);
        
        if(rc.onTheMap(loc36) && isWall(loc36)) rc.setIndicatorDot(loc36, 255, 255, 255);
        
        if(rc.onTheMap(loc44) && isWall(loc44)) rc.setIndicatorDot(loc44, 255, 255, 255);
        
        if(rc.onTheMap(loc76) && isWall(loc76)) rc.setIndicatorDot(loc76, 255, 255, 255);
        
        if(rc.onTheMap(loc3) && isWall(loc3)) rc.setIndicatorDot(loc3, 255, 255, 255);
        
        if(rc.onTheMap(loc5) && isWall(loc5)) rc.setIndicatorDot(loc5, 255, 255, 255);
        
        if(rc.onTheMap(loc27) && isWall(loc27)) rc.setIndicatorDot(loc27, 255, 255, 255);
        
        if(rc.onTheMap(loc35) && isWall(loc35)) rc.setIndicatorDot(loc35, 255, 255, 255);
        
        if(rc.onTheMap(loc45) && isWall(loc45)) rc.setIndicatorDot(loc45, 255, 255, 255);
        
        if(rc.onTheMap(loc53) && isWall(loc53)) rc.setIndicatorDot(loc53, 255, 255, 255);
        
        if(rc.onTheMap(loc75) && isWall(loc75)) rc.setIndicatorDot(loc75, 255, 255, 255);
        
        if(rc.onTheMap(loc77) && isWall(loc77)) rc.setIndicatorDot(loc77, 255, 255, 255);
        
        if(rc.onTheMap(loc10) && isWall(loc10)) rc.setIndicatorDot(loc10, 255, 255, 255);
        
        if(rc.onTheMap(loc16) && isWall(loc16)) rc.setIndicatorDot(loc16, 255, 255, 255);
        
        if(rc.onTheMap(loc64) && isWall(loc64)) rc.setIndicatorDot(loc64, 255, 255, 255);
        
        if(rc.onTheMap(loc70) && isWall(loc70)) rc.setIndicatorDot(loc70, 255, 255, 255);
        
        if(rc.onTheMap(loc2) && isWall(loc2)) rc.setIndicatorDot(loc2, 255, 255, 255);
        
        if(rc.onTheMap(loc6) && isWall(loc6)) rc.setIndicatorDot(loc6, 255, 255, 255);
        
        if(rc.onTheMap(loc18) && isWall(loc18)) rc.setIndicatorDot(loc18, 255, 255, 255);
        
        if(rc.onTheMap(loc26) && isWall(loc26)) rc.setIndicatorDot(loc26, 255, 255, 255);
        
        if(rc.onTheMap(loc54) && isWall(loc54)) rc.setIndicatorDot(loc54, 255, 255, 255);
        
        if(rc.onTheMap(loc62) && isWall(loc62)) rc.setIndicatorDot(loc62, 255, 255, 255);
        
        if(rc.onTheMap(loc74) && isWall(loc74)) rc.setIndicatorDot(loc74, 255, 255, 255);
        
        if(rc.onTheMap(loc78) && isWall(loc78)) rc.setIndicatorDot(loc78, 255, 255, 255);
        
    }

    public static void printSeen() throws GameActionException {
        if(rc.onTheMap(loc40) && isSeen(loc40)) rc.setIndicatorDot(loc40, 255, 255, 255);
        
        if(rc.onTheMap(loc31) && isSeen(loc31)) rc.setIndicatorDot(loc31, 255, 255, 255);
        
        if(rc.onTheMap(loc39) && isSeen(loc39)) rc.setIndicatorDot(loc39, 255, 255, 255);
        
        if(rc.onTheMap(loc41) && isSeen(loc41)) rc.setIndicatorDot(loc41, 255, 255, 255);
        
        if(rc.onTheMap(loc49) && isSeen(loc49)) rc.setIndicatorDot(loc49, 255, 255, 255);
        
        if(rc.onTheMap(loc30) && isSeen(loc30)) rc.setIndicatorDot(loc30, 255, 255, 255);
        
        if(rc.onTheMap(loc32) && isSeen(loc32)) rc.setIndicatorDot(loc32, 255, 255, 255);
        
        if(rc.onTheMap(loc48) && isSeen(loc48)) rc.setIndicatorDot(loc48, 255, 255, 255);
        
        if(rc.onTheMap(loc50) && isSeen(loc50)) rc.setIndicatorDot(loc50, 255, 255, 255);
        
        if(rc.onTheMap(loc22) && isSeen(loc22)) rc.setIndicatorDot(loc22, 255, 255, 255);
        
        if(rc.onTheMap(loc38) && isSeen(loc38)) rc.setIndicatorDot(loc38, 255, 255, 255);
        
        if(rc.onTheMap(loc42) && isSeen(loc42)) rc.setIndicatorDot(loc42, 255, 255, 255);
        
        if(rc.onTheMap(loc58) && isSeen(loc58)) rc.setIndicatorDot(loc58, 255, 255, 255);
        
        if(rc.onTheMap(loc21) && isSeen(loc21)) rc.setIndicatorDot(loc21, 255, 255, 255);
        
        if(rc.onTheMap(loc23) && isSeen(loc23)) rc.setIndicatorDot(loc23, 255, 255, 255);
        
        if(rc.onTheMap(loc29) && isSeen(loc29)) rc.setIndicatorDot(loc29, 255, 255, 255);
        
        if(rc.onTheMap(loc33) && isSeen(loc33)) rc.setIndicatorDot(loc33, 255, 255, 255);
        
        if(rc.onTheMap(loc47) && isSeen(loc47)) rc.setIndicatorDot(loc47, 255, 255, 255);
        
        if(rc.onTheMap(loc51) && isSeen(loc51)) rc.setIndicatorDot(loc51, 255, 255, 255);
        
        if(rc.onTheMap(loc57) && isSeen(loc57)) rc.setIndicatorDot(loc57, 255, 255, 255);
        
        if(rc.onTheMap(loc59) && isSeen(loc59)) rc.setIndicatorDot(loc59, 255, 255, 255);
        
        if(rc.onTheMap(loc20) && isSeen(loc20)) rc.setIndicatorDot(loc20, 255, 255, 255);
        
        if(rc.onTheMap(loc24) && isSeen(loc24)) rc.setIndicatorDot(loc24, 255, 255, 255);
        
        if(rc.onTheMap(loc56) && isSeen(loc56)) rc.setIndicatorDot(loc56, 255, 255, 255);
        
        if(rc.onTheMap(loc60) && isSeen(loc60)) rc.setIndicatorDot(loc60, 255, 255, 255);
        
        if(rc.onTheMap(loc13) && isSeen(loc13)) rc.setIndicatorDot(loc13, 255, 255, 255);
        
        if(rc.onTheMap(loc37) && isSeen(loc37)) rc.setIndicatorDot(loc37, 255, 255, 255);
        
        if(rc.onTheMap(loc43) && isSeen(loc43)) rc.setIndicatorDot(loc43, 255, 255, 255);
        
        if(rc.onTheMap(loc67) && isSeen(loc67)) rc.setIndicatorDot(loc67, 255, 255, 255);
        
        if(rc.onTheMap(loc12) && isSeen(loc12)) rc.setIndicatorDot(loc12, 255, 255, 255);
        
        if(rc.onTheMap(loc14) && isSeen(loc14)) rc.setIndicatorDot(loc14, 255, 255, 255);
        
        if(rc.onTheMap(loc28) && isSeen(loc28)) rc.setIndicatorDot(loc28, 255, 255, 255);
        
        if(rc.onTheMap(loc34) && isSeen(loc34)) rc.setIndicatorDot(loc34, 255, 255, 255);
        
        if(rc.onTheMap(loc46) && isSeen(loc46)) rc.setIndicatorDot(loc46, 255, 255, 255);
        
        if(rc.onTheMap(loc52) && isSeen(loc52)) rc.setIndicatorDot(loc52, 255, 255, 255);
        
        if(rc.onTheMap(loc66) && isSeen(loc66)) rc.setIndicatorDot(loc66, 255, 255, 255);
        
        if(rc.onTheMap(loc68) && isSeen(loc68)) rc.setIndicatorDot(loc68, 255, 255, 255);
        
        if(rc.onTheMap(loc11) && isSeen(loc11)) rc.setIndicatorDot(loc11, 255, 255, 255);
        
        if(rc.onTheMap(loc15) && isSeen(loc15)) rc.setIndicatorDot(loc15, 255, 255, 255);
        
        if(rc.onTheMap(loc19) && isSeen(loc19)) rc.setIndicatorDot(loc19, 255, 255, 255);
        
        if(rc.onTheMap(loc25) && isSeen(loc25)) rc.setIndicatorDot(loc25, 255, 255, 255);
        
        if(rc.onTheMap(loc55) && isSeen(loc55)) rc.setIndicatorDot(loc55, 255, 255, 255);
        
        if(rc.onTheMap(loc61) && isSeen(loc61)) rc.setIndicatorDot(loc61, 255, 255, 255);
        
        if(rc.onTheMap(loc65) && isSeen(loc65)) rc.setIndicatorDot(loc65, 255, 255, 255);
        
        if(rc.onTheMap(loc69) && isSeen(loc69)) rc.setIndicatorDot(loc69, 255, 255, 255);
        
        if(rc.onTheMap(loc4) && isSeen(loc4)) rc.setIndicatorDot(loc4, 255, 255, 255);
        
        if(rc.onTheMap(loc36) && isSeen(loc36)) rc.setIndicatorDot(loc36, 255, 255, 255);
        
        if(rc.onTheMap(loc44) && isSeen(loc44)) rc.setIndicatorDot(loc44, 255, 255, 255);
        
        if(rc.onTheMap(loc76) && isSeen(loc76)) rc.setIndicatorDot(loc76, 255, 255, 255);
        
        if(rc.onTheMap(loc3) && isSeen(loc3)) rc.setIndicatorDot(loc3, 255, 255, 255);
        
        if(rc.onTheMap(loc5) && isSeen(loc5)) rc.setIndicatorDot(loc5, 255, 255, 255);
        
        if(rc.onTheMap(loc27) && isSeen(loc27)) rc.setIndicatorDot(loc27, 255, 255, 255);
        
        if(rc.onTheMap(loc35) && isSeen(loc35)) rc.setIndicatorDot(loc35, 255, 255, 255);
        
        if(rc.onTheMap(loc45) && isSeen(loc45)) rc.setIndicatorDot(loc45, 255, 255, 255);
        
        if(rc.onTheMap(loc53) && isSeen(loc53)) rc.setIndicatorDot(loc53, 255, 255, 255);
        
        if(rc.onTheMap(loc75) && isSeen(loc75)) rc.setIndicatorDot(loc75, 255, 255, 255);
        
        if(rc.onTheMap(loc77) && isSeen(loc77)) rc.setIndicatorDot(loc77, 255, 255, 255);
        
        if(rc.onTheMap(loc10) && isSeen(loc10)) rc.setIndicatorDot(loc10, 255, 255, 255);
        
        if(rc.onTheMap(loc16) && isSeen(loc16)) rc.setIndicatorDot(loc16, 255, 255, 255);
        
        if(rc.onTheMap(loc64) && isSeen(loc64)) rc.setIndicatorDot(loc64, 255, 255, 255);
        
        if(rc.onTheMap(loc70) && isSeen(loc70)) rc.setIndicatorDot(loc70, 255, 255, 255);
        
        if(rc.onTheMap(loc2) && isSeen(loc2)) rc.setIndicatorDot(loc2, 255, 255, 255);
        
        if(rc.onTheMap(loc6) && isSeen(loc6)) rc.setIndicatorDot(loc6, 255, 255, 255);
        
        if(rc.onTheMap(loc18) && isSeen(loc18)) rc.setIndicatorDot(loc18, 255, 255, 255);
        
        if(rc.onTheMap(loc26) && isSeen(loc26)) rc.setIndicatorDot(loc26, 255, 255, 255);
        
        if(rc.onTheMap(loc54) && isSeen(loc54)) rc.setIndicatorDot(loc54, 255, 255, 255);
        
        if(rc.onTheMap(loc62) && isSeen(loc62)) rc.setIndicatorDot(loc62, 255, 255, 255);
        
        if(rc.onTheMap(loc74) && isSeen(loc74)) rc.setIndicatorDot(loc74, 255, 255, 255);
        
        if(rc.onTheMap(loc78) && isSeen(loc78)) rc.setIndicatorDot(loc78, 255, 255, 255);
        
    }
    
    


    public static void printBFS() throws GameActionException {
        if(rc.onTheMap(loc40)) rc.setIndicatorDot(loc40, Math.min(value40, 255), 0, 0);
        
        if(rc.onTheMap(loc31)) rc.setIndicatorDot(loc31, Math.min(value31, 255), 0, 0);
        
        if(rc.onTheMap(loc39)) rc.setIndicatorDot(loc39, Math.min(value39, 255), 0, 0);
        
        if(rc.onTheMap(loc41)) rc.setIndicatorDot(loc41, Math.min(value41, 255), 0, 0);
        
        if(rc.onTheMap(loc49)) rc.setIndicatorDot(loc49, Math.min(value49, 255), 0, 0);
        
        if(rc.onTheMap(loc30)) rc.setIndicatorDot(loc30, Math.min(value30, 255), 0, 0);
        
        if(rc.onTheMap(loc32)) rc.setIndicatorDot(loc32, Math.min(value32, 255), 0, 0);
        
        if(rc.onTheMap(loc48)) rc.setIndicatorDot(loc48, Math.min(value48, 255), 0, 0);
        
        if(rc.onTheMap(loc50)) rc.setIndicatorDot(loc50, Math.min(value50, 255), 0, 0);
        
        if(rc.onTheMap(loc22)) rc.setIndicatorDot(loc22, Math.min(value22, 255), 0, 0);
        
        if(rc.onTheMap(loc38)) rc.setIndicatorDot(loc38, Math.min(value38, 255), 0, 0);
        
        if(rc.onTheMap(loc42)) rc.setIndicatorDot(loc42, Math.min(value42, 255), 0, 0);
        
        if(rc.onTheMap(loc58)) rc.setIndicatorDot(loc58, Math.min(value58, 255), 0, 0);
        
        if(rc.onTheMap(loc21)) rc.setIndicatorDot(loc21, Math.min(value21, 255), 0, 0);
        
        if(rc.onTheMap(loc23)) rc.setIndicatorDot(loc23, Math.min(value23, 255), 0, 0);
        
        if(rc.onTheMap(loc29)) rc.setIndicatorDot(loc29, Math.min(value29, 255), 0, 0);
        
        if(rc.onTheMap(loc33)) rc.setIndicatorDot(loc33, Math.min(value33, 255), 0, 0);
        
        if(rc.onTheMap(loc47)) rc.setIndicatorDot(loc47, Math.min(value47, 255), 0, 0);
        
        if(rc.onTheMap(loc51)) rc.setIndicatorDot(loc51, Math.min(value51, 255), 0, 0);
        
        if(rc.onTheMap(loc57)) rc.setIndicatorDot(loc57, Math.min(value57, 255), 0, 0);
        
        if(rc.onTheMap(loc59)) rc.setIndicatorDot(loc59, Math.min(value59, 255), 0, 0);
        
        if(rc.onTheMap(loc20)) rc.setIndicatorDot(loc20, Math.min(value20, 255), 0, 0);
        
        if(rc.onTheMap(loc24)) rc.setIndicatorDot(loc24, Math.min(value24, 255), 0, 0);
        
        if(rc.onTheMap(loc56)) rc.setIndicatorDot(loc56, Math.min(value56, 255), 0, 0);
        
        if(rc.onTheMap(loc60)) rc.setIndicatorDot(loc60, Math.min(value60, 255), 0, 0);
        
        if(rc.onTheMap(loc13)) rc.setIndicatorDot(loc13, Math.min(value13, 255), 0, 0);
        
        if(rc.onTheMap(loc37)) rc.setIndicatorDot(loc37, Math.min(value37, 255), 0, 0);
        
        if(rc.onTheMap(loc43)) rc.setIndicatorDot(loc43, Math.min(value43, 255), 0, 0);
        
        if(rc.onTheMap(loc67)) rc.setIndicatorDot(loc67, Math.min(value67, 255), 0, 0);
        
        if(rc.onTheMap(loc12)) rc.setIndicatorDot(loc12, Math.min(value12, 255), 0, 0);
        
        if(rc.onTheMap(loc14)) rc.setIndicatorDot(loc14, Math.min(value14, 255), 0, 0);
        
        if(rc.onTheMap(loc28)) rc.setIndicatorDot(loc28, Math.min(value28, 255), 0, 0);
        
        if(rc.onTheMap(loc34)) rc.setIndicatorDot(loc34, Math.min(value34, 255), 0, 0);
        
        if(rc.onTheMap(loc46)) rc.setIndicatorDot(loc46, Math.min(value46, 255), 0, 0);
        
        if(rc.onTheMap(loc52)) rc.setIndicatorDot(loc52, Math.min(value52, 255), 0, 0);
        
        if(rc.onTheMap(loc66)) rc.setIndicatorDot(loc66, Math.min(value66, 255), 0, 0);
        
        if(rc.onTheMap(loc68)) rc.setIndicatorDot(loc68, Math.min(value68, 255), 0, 0);
        
        if(rc.onTheMap(loc11)) rc.setIndicatorDot(loc11, Math.min(value11, 255), 0, 0);
        
        if(rc.onTheMap(loc15)) rc.setIndicatorDot(loc15, Math.min(value15, 255), 0, 0);
        
        if(rc.onTheMap(loc19)) rc.setIndicatorDot(loc19, Math.min(value19, 255), 0, 0);
        
        if(rc.onTheMap(loc25)) rc.setIndicatorDot(loc25, Math.min(value25, 255), 0, 0);
        
        if(rc.onTheMap(loc55)) rc.setIndicatorDot(loc55, Math.min(value55, 255), 0, 0);
        
        if(rc.onTheMap(loc61)) rc.setIndicatorDot(loc61, Math.min(value61, 255), 0, 0);
        
        if(rc.onTheMap(loc65)) rc.setIndicatorDot(loc65, Math.min(value65, 255), 0, 0);
        
        if(rc.onTheMap(loc69)) rc.setIndicatorDot(loc69, Math.min(value69, 255), 0, 0);
        
        if(rc.onTheMap(loc4)) rc.setIndicatorDot(loc4, Math.min(value4, 255), 0, 0);
        
        if(rc.onTheMap(loc36)) rc.setIndicatorDot(loc36, Math.min(value36, 255), 0, 0);
        
        if(rc.onTheMap(loc44)) rc.setIndicatorDot(loc44, Math.min(value44, 255), 0, 0);
        
        if(rc.onTheMap(loc76)) rc.setIndicatorDot(loc76, Math.min(value76, 255), 0, 0);
        
        if(rc.onTheMap(loc3)) rc.setIndicatorDot(loc3, Math.min(value3, 255), 0, 0);
        
        if(rc.onTheMap(loc5)) rc.setIndicatorDot(loc5, Math.min(value5, 255), 0, 0);
        
        if(rc.onTheMap(loc27)) rc.setIndicatorDot(loc27, Math.min(value27, 255), 0, 0);
        
        if(rc.onTheMap(loc35)) rc.setIndicatorDot(loc35, Math.min(value35, 255), 0, 0);
        
        if(rc.onTheMap(loc45)) rc.setIndicatorDot(loc45, Math.min(value45, 255), 0, 0);
        
        if(rc.onTheMap(loc53)) rc.setIndicatorDot(loc53, Math.min(value53, 255), 0, 0);
        
        if(rc.onTheMap(loc75)) rc.setIndicatorDot(loc75, Math.min(value75, 255), 0, 0);
        
        if(rc.onTheMap(loc77)) rc.setIndicatorDot(loc77, Math.min(value77, 255), 0, 0);
        
        if(rc.onTheMap(loc10)) rc.setIndicatorDot(loc10, Math.min(value10, 255), 0, 0);
        
        if(rc.onTheMap(loc16)) rc.setIndicatorDot(loc16, Math.min(value16, 255), 0, 0);
        
        if(rc.onTheMap(loc64)) rc.setIndicatorDot(loc64, Math.min(value64, 255), 0, 0);
        
        if(rc.onTheMap(loc70)) rc.setIndicatorDot(loc70, Math.min(value70, 255), 0, 0);
        
        if(rc.onTheMap(loc2)) rc.setIndicatorDot(loc2, Math.min(value2, 255), 0, 0);
        
        if(rc.onTheMap(loc6)) rc.setIndicatorDot(loc6, Math.min(value6, 255), 0, 0);
        
        if(rc.onTheMap(loc18)) rc.setIndicatorDot(loc18, Math.min(value18, 255), 0, 0);
        
        if(rc.onTheMap(loc26)) rc.setIndicatorDot(loc26, Math.min(value26, 255), 0, 0);
        
        if(rc.onTheMap(loc54)) rc.setIndicatorDot(loc54, Math.min(value54, 255), 0, 0);
        
        if(rc.onTheMap(loc62)) rc.setIndicatorDot(loc62, Math.min(value62, 255), 0, 0);
        
        if(rc.onTheMap(loc74)) rc.setIndicatorDot(loc74, Math.min(value74, 255), 0, 0);
        
        if(rc.onTheMap(loc78)) rc.setIndicatorDot(loc78, Math.min(value78, 255), 0, 0);
        
    }


    public static void printPassibility() throws GameActionException {
        if(rc.onTheMap(loc40)) rc.setIndicatorDot(loc40, passability40, 0, 0);
        
        if(rc.onTheMap(loc31)) rc.setIndicatorDot(loc31, passability31, 0, 0);
        
        if(rc.onTheMap(loc39)) rc.setIndicatorDot(loc39, passability39, 0, 0);
        
        if(rc.onTheMap(loc41)) rc.setIndicatorDot(loc41, passability41, 0, 0);
        
        if(rc.onTheMap(loc49)) rc.setIndicatorDot(loc49, passability49, 0, 0);
        
        if(rc.onTheMap(loc30)) rc.setIndicatorDot(loc30, passability30, 0, 0);
        
        if(rc.onTheMap(loc32)) rc.setIndicatorDot(loc32, passability32, 0, 0);
        
        if(rc.onTheMap(loc48)) rc.setIndicatorDot(loc48, passability48, 0, 0);
        
        if(rc.onTheMap(loc50)) rc.setIndicatorDot(loc50, passability50, 0, 0);
        
        if(rc.onTheMap(loc22)) rc.setIndicatorDot(loc22, passability22, 0, 0);
        
        if(rc.onTheMap(loc38)) rc.setIndicatorDot(loc38, passability38, 0, 0);
        
        if(rc.onTheMap(loc42)) rc.setIndicatorDot(loc42, passability42, 0, 0);
        
        if(rc.onTheMap(loc58)) rc.setIndicatorDot(loc58, passability58, 0, 0);
        
        if(rc.onTheMap(loc21)) rc.setIndicatorDot(loc21, passability21, 0, 0);
        
        if(rc.onTheMap(loc23)) rc.setIndicatorDot(loc23, passability23, 0, 0);
        
        if(rc.onTheMap(loc29)) rc.setIndicatorDot(loc29, passability29, 0, 0);
        
        if(rc.onTheMap(loc33)) rc.setIndicatorDot(loc33, passability33, 0, 0);
        
        if(rc.onTheMap(loc47)) rc.setIndicatorDot(loc47, passability47, 0, 0);
        
        if(rc.onTheMap(loc51)) rc.setIndicatorDot(loc51, passability51, 0, 0);
        
        if(rc.onTheMap(loc57)) rc.setIndicatorDot(loc57, passability57, 0, 0);
        
        if(rc.onTheMap(loc59)) rc.setIndicatorDot(loc59, passability59, 0, 0);
        
        if(rc.onTheMap(loc20)) rc.setIndicatorDot(loc20, passability20, 0, 0);
        
        if(rc.onTheMap(loc24)) rc.setIndicatorDot(loc24, passability24, 0, 0);
        
        if(rc.onTheMap(loc56)) rc.setIndicatorDot(loc56, passability56, 0, 0);
        
        if(rc.onTheMap(loc60)) rc.setIndicatorDot(loc60, passability60, 0, 0);
        
        if(rc.onTheMap(loc13)) rc.setIndicatorDot(loc13, passability13, 0, 0);
        
        if(rc.onTheMap(loc37)) rc.setIndicatorDot(loc37, passability37, 0, 0);
        
        if(rc.onTheMap(loc43)) rc.setIndicatorDot(loc43, passability43, 0, 0);
        
        if(rc.onTheMap(loc67)) rc.setIndicatorDot(loc67, passability67, 0, 0);
        
        if(rc.onTheMap(loc12)) rc.setIndicatorDot(loc12, passability12, 0, 0);
        
        if(rc.onTheMap(loc14)) rc.setIndicatorDot(loc14, passability14, 0, 0);
        
        if(rc.onTheMap(loc28)) rc.setIndicatorDot(loc28, passability28, 0, 0);
        
        if(rc.onTheMap(loc34)) rc.setIndicatorDot(loc34, passability34, 0, 0);
        
        if(rc.onTheMap(loc46)) rc.setIndicatorDot(loc46, passability46, 0, 0);
        
        if(rc.onTheMap(loc52)) rc.setIndicatorDot(loc52, passability52, 0, 0);
        
        if(rc.onTheMap(loc66)) rc.setIndicatorDot(loc66, passability66, 0, 0);
        
        if(rc.onTheMap(loc68)) rc.setIndicatorDot(loc68, passability68, 0, 0);
        
        if(rc.onTheMap(loc11)) rc.setIndicatorDot(loc11, passability11, 0, 0);
        
        if(rc.onTheMap(loc15)) rc.setIndicatorDot(loc15, passability15, 0, 0);
        
        if(rc.onTheMap(loc19)) rc.setIndicatorDot(loc19, passability19, 0, 0);
        
        if(rc.onTheMap(loc25)) rc.setIndicatorDot(loc25, passability25, 0, 0);
        
        if(rc.onTheMap(loc55)) rc.setIndicatorDot(loc55, passability55, 0, 0);
        
        if(rc.onTheMap(loc61)) rc.setIndicatorDot(loc61, passability61, 0, 0);
        
        if(rc.onTheMap(loc65)) rc.setIndicatorDot(loc65, passability65, 0, 0);
        
        if(rc.onTheMap(loc69)) rc.setIndicatorDot(loc69, passability69, 0, 0);
        
        if(rc.onTheMap(loc4)) rc.setIndicatorDot(loc4, passability4, 0, 0);
        
        if(rc.onTheMap(loc36)) rc.setIndicatorDot(loc36, passability36, 0, 0);
        
        if(rc.onTheMap(loc44)) rc.setIndicatorDot(loc44, passability44, 0, 0);
        
        if(rc.onTheMap(loc76)) rc.setIndicatorDot(loc76, passability76, 0, 0);
        
        if(rc.onTheMap(loc3)) rc.setIndicatorDot(loc3, passability3, 0, 0);
        
        if(rc.onTheMap(loc5)) rc.setIndicatorDot(loc5, passability5, 0, 0);
        
        if(rc.onTheMap(loc27)) rc.setIndicatorDot(loc27, passability27, 0, 0);
        
        if(rc.onTheMap(loc35)) rc.setIndicatorDot(loc35, passability35, 0, 0);
        
        if(rc.onTheMap(loc45)) rc.setIndicatorDot(loc45, passability45, 0, 0);
        
        if(rc.onTheMap(loc53)) rc.setIndicatorDot(loc53, passability53, 0, 0);
        
        if(rc.onTheMap(loc75)) rc.setIndicatorDot(loc75, passability75, 0, 0);
        
        if(rc.onTheMap(loc77)) rc.setIndicatorDot(loc77, passability77, 0, 0);
        
        if(rc.onTheMap(loc10)) rc.setIndicatorDot(loc10, passability10, 0, 0);
        
        if(rc.onTheMap(loc16)) rc.setIndicatorDot(loc16, passability16, 0, 0);
        
        if(rc.onTheMap(loc64)) rc.setIndicatorDot(loc64, passability64, 0, 0);
        
        if(rc.onTheMap(loc70)) rc.setIndicatorDot(loc70, passability70, 0, 0);
        
        if(rc.onTheMap(loc2)) rc.setIndicatorDot(loc2, passability2, 0, 0);
        
        if(rc.onTheMap(loc6)) rc.setIndicatorDot(loc6, passability6, 0, 0);
        
        if(rc.onTheMap(loc18)) rc.setIndicatorDot(loc18, passability18, 0, 0);
        
        if(rc.onTheMap(loc26)) rc.setIndicatorDot(loc26, passability26, 0, 0);
        
        if(rc.onTheMap(loc54)) rc.setIndicatorDot(loc54, passability54, 0, 0);
        
        if(rc.onTheMap(loc62)) rc.setIndicatorDot(loc62, passability62, 0, 0);
        
        if(rc.onTheMap(loc74)) rc.setIndicatorDot(loc74, passability74, 0, 0);
        
        if(rc.onTheMap(loc78)) rc.setIndicatorDot(loc78, passability78, 0, 0);
        
    }

    

    public static void gatherVisionInfo(int leaveBytecodeCnt) {
        MapInfo[] infos = rc.senseNearbyMapInfos();
        for (int i = infos.length; --i >= 0; ) {
            if (Clock.getBytecodesLeft() <= leaveBytecodeCnt) {
                return;
            }

            MapInfo mi = infos[i];
            MapLocation loc = mi.getMapLocation();

            int locID = loc.x * 64 + loc.y + 1;
            if (vals[locID] != 0)
                continue;

            vals[locID] = mi.isWall() ? WALL_BIT : SEEN_BIT;
        }
    }
    


    /*
        Computes the best direction to any location within range
    */
    public static void computeDists() throws GameActionException {

        

        
            
            
        

        // (0, 1)
        
        value31 = value40;
        dir31 = Direction.NORTH;
        
        
        if (rc.onTheMap(loc31) && vals[loc31.x * 64 + loc31.y + 1] != SEEN_BIT) {
            value31 += 1000000;
        } else if (map31 != null && map31.isDirt()) {
            value31 += 30;
        } else {
            value31 += 10;
        }
        
        
        
            
            
        

        // (-1, 0)
        if (value40 > value31) {
            
        value39 = value31;
        dir39 = dir31;
        } else {
            
        value39 = value40;
        dir39 = Direction.WEST;
        }
        
        
        if (rc.onTheMap(loc39) && vals[loc39.x * 64 + loc39.y + 1] != SEEN_BIT) {
            value39 += 1000000;
        } else if (map39 != null && map39.isDirt()) {
            value39 += 30;
        } else {
            value39 += 10;
        }
        
        
        
            
            
        

        // (1, 0)
        if (value40 > value31) {
            
        value41 = value31;
        dir41 = dir31;
        } else {
            
        value41 = value40;
        dir41 = Direction.EAST;
        }
        
        
        if (rc.onTheMap(loc41) && vals[loc41.x * 64 + loc41.y + 1] != SEEN_BIT) {
            value41 += 1000000;
        } else if (map41 != null && map41.isDirt()) {
            value41 += 30;
        } else {
            value41 += 10;
        }
        
        
        
            
            
        

        // (0, -1)
        if (value41 > value40) {
            if (value40 > value39) {
            
        value49 = value39;
        dir49 = dir39;
        } else {
            
        value49 = value40;
        dir49 = Direction.SOUTH;
        }
        } else {
            if (value41 > value39) {
            
        value49 = value39;
        dir49 = dir39;
        } else {
            
        value49 = value41;
        dir49 = dir41;
        }
        }
        
        
        if (rc.onTheMap(loc49) && vals[loc49.x * 64 + loc49.y + 1] != SEEN_BIT) {
            value49 += 1000000;
        } else if (map49 != null && map49.isDirt()) {
            value49 += 30;
        } else {
            value49 += 10;
        }
        
        
        
            
            
        

        // (-1, 1)
        if (value40 > value39) {
            if (value39 > value31) {
            
        value30 = value31;
        dir30 = dir31;
        } else {
            
        value30 = value39;
        dir30 = dir39;
        }
        } else {
            if (value40 > value31) {
            
        value30 = value31;
        dir30 = dir31;
        } else {
            
        value30 = value40;
        dir30 = Direction.NORTHWEST;
        }
        }
        
        
        if (rc.onTheMap(loc30) && vals[loc30.x * 64 + loc30.y + 1] != SEEN_BIT) {
            value30 += 1000000;
        } else if (map30 != null && map30.isDirt()) {
            value30 += 30;
        } else {
            value30 += 10;
        }
        
        
        
            
            
        

        // (1, 1)
        if (value41 > value40) {
            if (value40 > value31) {
            
        value32 = value31;
        dir32 = dir31;
        } else {
            
        value32 = value40;
        dir32 = Direction.NORTHEAST;
        }
        } else {
            if (value41 > value31) {
            
        value32 = value31;
        dir32 = dir31;
        } else {
            
        value32 = value41;
        dir32 = dir41;
        }
        }
        
        
        if (rc.onTheMap(loc32) && vals[loc32.x * 64 + loc32.y + 1] != SEEN_BIT) {
            value32 += 1000000;
        } else if (map32 != null && map32.isDirt()) {
            value32 += 30;
        } else {
            value32 += 10;
        }
        
        
        
            
            
        

        // (-1, -1)
        if (value49 > value40) {
            if (value40 > value39) {
            
        value48 = value39;
        dir48 = dir39;
        } else {
            
        value48 = value40;
        dir48 = Direction.SOUTHWEST;
        }
        } else {
            if (value49 > value39) {
            
        value48 = value39;
        dir48 = dir39;
        } else {
            
        value48 = value49;
        dir48 = dir49;
        }
        }
        
        
        if (rc.onTheMap(loc48) && vals[loc48.x * 64 + loc48.y + 1] != SEEN_BIT) {
            value48 += 1000000;
        } else if (map48 != null && map48.isDirt()) {
            value48 += 30;
        } else {
            value48 += 10;
        }
        
        
        
            
            
        

        // (1, -1)
        if (value41 > value49) {
            if (value49 > value40) {
            
        value50 = value40;
        dir50 = Direction.SOUTHEAST;
        } else {
            
        value50 = value49;
        dir50 = dir49;
        }
        } else {
            if (value41 > value40) {
            
        value50 = value40;
        dir50 = Direction.SOUTHEAST;
        } else {
            
        value50 = value41;
        dir50 = dir41;
        }
        }
        
        
        if (rc.onTheMap(loc50) && vals[loc50.x * 64 + loc50.y + 1] != SEEN_BIT) {
            value50 += 1000000;
        } else if (map50 != null && map50.isDirt()) {
            value50 += 30;
        } else {
            value50 += 10;
        }
        
        
        
            
            
        

        // (0, 2)
        if (value32 > value31) {
            if (value31 > value30) {
            
        value22 = value30;
        dir22 = dir30;
        } else {
            
        value22 = value31;
        dir22 = dir31;
        }
        } else {
            if (value32 > value30) {
            
        value22 = value30;
        dir22 = dir30;
        } else {
            
        value22 = value32;
        dir22 = dir32;
        }
        }
        
        
        if (rc.onTheMap(loc22) && vals[loc22.x * 64 + loc22.y + 1] != SEEN_BIT) {
            value22 += 1000000;
        } else if (map22 != null && map22.isDirt()) {
            value22 += 30;
        } else {
            value22 += 10;
        }
        
        
        
            
            
        

        // (-2, 0)
        if (value48 > value39) {
            if (value39 > value30) {
            
        value38 = value30;
        dir38 = dir30;
        } else {
            
        value38 = value39;
        dir38 = dir39;
        }
        } else {
            if (value48 > value30) {
            
        value38 = value30;
        dir38 = dir30;
        } else {
            
        value38 = value48;
        dir38 = dir48;
        }
        }
        
        
        if (rc.onTheMap(loc38) && vals[loc38.x * 64 + loc38.y + 1] != SEEN_BIT) {
            value38 += 1000000;
        } else if (map38 != null && map38.isDirt()) {
            value38 += 30;
        } else {
            value38 += 10;
        }
        
        
        
            
            
        

        // (2, 0)
        if (value50 > value41) {
            if (value41 > value32) {
            
        value42 = value32;
        dir42 = dir32;
        } else {
            
        value42 = value41;
        dir42 = dir41;
        }
        } else {
            if (value50 > value32) {
            
        value42 = value32;
        dir42 = dir32;
        } else {
            
        value42 = value50;
        dir42 = dir50;
        }
        }
        
        
        if (rc.onTheMap(loc42) && vals[loc42.x * 64 + loc42.y + 1] != SEEN_BIT) {
            value42 += 1000000;
        } else if (map42 != null && map42.isDirt()) {
            value42 += 30;
        } else {
            value42 += 10;
        }
        
        
        
            
            
        

        // (0, -2)
        if (value50 > value49) {
            if (value49 > value48) {
            
        value58 = value48;
        dir58 = dir48;
        } else {
            
        value58 = value49;
        dir58 = dir49;
        }
        } else {
            if (value50 > value48) {
            
        value58 = value48;
        dir58 = dir48;
        } else {
            
        value58 = value50;
        dir58 = dir50;
        }
        }
        
        
        if (rc.onTheMap(loc58) && vals[loc58.x * 64 + loc58.y + 1] != SEEN_BIT) {
            value58 += 1000000;
        } else if (map58 != null && map58.isDirt()) {
            value58 += 30;
        } else {
            value58 += 10;
        }
        
        
        
            
            
        

        // (-1, 2)
        if (value31 > value30) {
            if (value30 > value22) {
            
        value21 = value22;
        dir21 = dir22;
        } else {
            
        value21 = value30;
        dir21 = dir30;
        }
        } else {
            if (value31 > value22) {
            
        value21 = value22;
        dir21 = dir22;
        } else {
            
        value21 = value31;
        dir21 = dir31;
        }
        }
        
        
        if (rc.onTheMap(loc21) && vals[loc21.x * 64 + loc21.y + 1] != SEEN_BIT) {
            value21 += 1000000;
        } else if (map21 != null && map21.isDirt()) {
            value21 += 30;
        } else {
            value21 += 10;
        }
        
        
        
            
            
        

        // (1, 2)
        if (value32 > value31) {
            if (value31 > value22) {
            
        value23 = value22;
        dir23 = dir22;
        } else {
            
        value23 = value31;
        dir23 = dir31;
        }
        } else {
            if (value32 > value22) {
            
        value23 = value22;
        dir23 = dir22;
        } else {
            
        value23 = value32;
        dir23 = dir32;
        }
        }
        
        
        if (rc.onTheMap(loc23) && vals[loc23.x * 64 + loc23.y + 1] != SEEN_BIT) {
            value23 += 1000000;
        } else if (map23 != null && map23.isDirt()) {
            value23 += 30;
        } else {
            value23 += 10;
        }
        
        
        
            
            
        

        // (-2, 1)
        if (value39 > value38) {
            if (value38 > value30) {
            if (value30 > value21) {
            
        value29 = value21;
        dir29 = dir21;
        } else {
            
        value29 = value30;
        dir29 = dir30;
        }
        } else {
            if (value38 > value21) {
            
        value29 = value21;
        dir29 = dir21;
        } else {
            
        value29 = value38;
        dir29 = dir38;
        }
        }
        } else {
            if (value39 > value30) {
            if (value30 > value21) {
            
        value29 = value21;
        dir29 = dir21;
        } else {
            
        value29 = value30;
        dir29 = dir30;
        }
        } else {
            if (value39 > value21) {
            
        value29 = value21;
        dir29 = dir21;
        } else {
            
        value29 = value39;
        dir29 = dir39;
        }
        }
        }
        
        
        if (rc.onTheMap(loc29) && vals[loc29.x * 64 + loc29.y + 1] != SEEN_BIT) {
            value29 += 1000000;
        } else if (map29 != null && map29.isDirt()) {
            value29 += 30;
        } else {
            value29 += 10;
        }
        
        
        
            
            
        

        // (2, 1)
        if (value42 > value41) {
            if (value41 > value32) {
            if (value32 > value23) {
            
        value33 = value23;
        dir33 = dir23;
        } else {
            
        value33 = value32;
        dir33 = dir32;
        }
        } else {
            if (value41 > value23) {
            
        value33 = value23;
        dir33 = dir23;
        } else {
            
        value33 = value41;
        dir33 = dir41;
        }
        }
        } else {
            if (value42 > value32) {
            if (value32 > value23) {
            
        value33 = value23;
        dir33 = dir23;
        } else {
            
        value33 = value32;
        dir33 = dir32;
        }
        } else {
            if (value42 > value23) {
            
        value33 = value23;
        dir33 = dir23;
        } else {
            
        value33 = value42;
        dir33 = dir42;
        }
        }
        }
        
        
        if (rc.onTheMap(loc33) && vals[loc33.x * 64 + loc33.y + 1] != SEEN_BIT) {
            value33 += 1000000;
        } else if (map33 != null && map33.isDirt()) {
            value33 += 30;
        } else {
            value33 += 10;
        }
        
        
        
            
            
        

        // (-2, -1)
        if (value48 > value39) {
            if (value39 > value38) {
            
        value47 = value38;
        dir47 = dir38;
        } else {
            
        value47 = value39;
        dir47 = dir39;
        }
        } else {
            if (value48 > value38) {
            
        value47 = value38;
        dir47 = dir38;
        } else {
            
        value47 = value48;
        dir47 = dir48;
        }
        }
        
        
        if (rc.onTheMap(loc47) && vals[loc47.x * 64 + loc47.y + 1] != SEEN_BIT) {
            value47 += 1000000;
        } else if (map47 != null && map47.isDirt()) {
            value47 += 30;
        } else {
            value47 += 10;
        }
        
        
        
            
            
        

        // (2, -1)
        if (value42 > value50) {
            if (value50 > value41) {
            
        value51 = value41;
        dir51 = dir41;
        } else {
            
        value51 = value50;
        dir51 = dir50;
        }
        } else {
            if (value42 > value41) {
            
        value51 = value41;
        dir51 = dir41;
        } else {
            
        value51 = value42;
        dir51 = dir42;
        }
        }
        
        
        if (rc.onTheMap(loc51) && vals[loc51.x * 64 + loc51.y + 1] != SEEN_BIT) {
            value51 += 1000000;
        } else if (map51 != null && map51.isDirt()) {
            value51 += 30;
        } else {
            value51 += 10;
        }
        
        
        
            
            
        

        // (-1, -2)
        if (value58 > value49) {
            if (value49 > value48) {
            if (value48 > value47) {
            
        value57 = value47;
        dir57 = dir47;
        } else {
            
        value57 = value48;
        dir57 = dir48;
        }
        } else {
            if (value49 > value47) {
            
        value57 = value47;
        dir57 = dir47;
        } else {
            
        value57 = value49;
        dir57 = dir49;
        }
        }
        } else {
            if (value58 > value48) {
            if (value48 > value47) {
            
        value57 = value47;
        dir57 = dir47;
        } else {
            
        value57 = value48;
        dir57 = dir48;
        }
        } else {
            if (value58 > value47) {
            
        value57 = value47;
        dir57 = dir47;
        } else {
            
        value57 = value58;
        dir57 = dir58;
        }
        }
        }
        
        
        if (rc.onTheMap(loc57) && vals[loc57.x * 64 + loc57.y + 1] != SEEN_BIT) {
            value57 += 1000000;
        } else if (map57 != null && map57.isDirt()) {
            value57 += 30;
        } else {
            value57 += 10;
        }
        
        
        
            
            
        

        // (1, -2)
        if (value51 > value50) {
            if (value50 > value58) {
            if (value58 > value49) {
            
        value59 = value49;
        dir59 = dir49;
        } else {
            
        value59 = value58;
        dir59 = dir58;
        }
        } else {
            if (value50 > value49) {
            
        value59 = value49;
        dir59 = dir49;
        } else {
            
        value59 = value50;
        dir59 = dir50;
        }
        }
        } else {
            if (value51 > value58) {
            if (value58 > value49) {
            
        value59 = value49;
        dir59 = dir49;
        } else {
            
        value59 = value58;
        dir59 = dir58;
        }
        } else {
            if (value51 > value49) {
            
        value59 = value49;
        dir59 = dir49;
        } else {
            
        value59 = value51;
        dir59 = dir51;
        }
        }
        }
        
        
        if (rc.onTheMap(loc59) && vals[loc59.x * 64 + loc59.y + 1] != SEEN_BIT) {
            value59 += 1000000;
        } else if (map59 != null && map59.isDirt()) {
            value59 += 30;
        } else {
            value59 += 10;
        }
        
        
        
            
            
        

        // (-2, 2)
        if (value30 > value29) {
            if (value29 > value21) {
            
        value20 = value21;
        dir20 = dir21;
        } else {
            
        value20 = value29;
        dir20 = dir29;
        }
        } else {
            if (value30 > value21) {
            
        value20 = value21;
        dir20 = dir21;
        } else {
            
        value20 = value30;
        dir20 = dir30;
        }
        }
        
        
        if (rc.onTheMap(loc20) && vals[loc20.x * 64 + loc20.y + 1] != SEEN_BIT) {
            value20 += 1000000;
        } else if (map20 != null && map20.isDirt()) {
            value20 += 30;
        } else {
            value20 += 10;
        }
        
        
        
            
            
        

        // (2, 2)
        if (value33 > value32) {
            if (value32 > value23) {
            
        value24 = value23;
        dir24 = dir23;
        } else {
            
        value24 = value32;
        dir24 = dir32;
        }
        } else {
            if (value33 > value23) {
            
        value24 = value23;
        dir24 = dir23;
        } else {
            
        value24 = value33;
        dir24 = dir33;
        }
        }
        
        
        if (rc.onTheMap(loc24) && vals[loc24.x * 64 + loc24.y + 1] != SEEN_BIT) {
            value24 += 1000000;
        } else if (map24 != null && map24.isDirt()) {
            value24 += 30;
        } else {
            value24 += 10;
        }
        
        
        
            
            
        

        // (-2, -2)
        if (value57 > value48) {
            if (value48 > value47) {
            
        value56 = value47;
        dir56 = dir47;
        } else {
            
        value56 = value48;
        dir56 = dir48;
        }
        } else {
            if (value57 > value47) {
            
        value56 = value47;
        dir56 = dir47;
        } else {
            
        value56 = value57;
        dir56 = dir57;
        }
        }
        
        
        if (rc.onTheMap(loc56) && vals[loc56.x * 64 + loc56.y + 1] != SEEN_BIT) {
            value56 += 1000000;
        } else if (map56 != null && map56.isDirt()) {
            value56 += 30;
        } else {
            value56 += 10;
        }
        
        
        
            
            
        

        // (2, -2)
        if (value51 > value59) {
            if (value59 > value50) {
            
        value60 = value50;
        dir60 = dir50;
        } else {
            
        value60 = value59;
        dir60 = dir59;
        }
        } else {
            if (value51 > value50) {
            
        value60 = value50;
        dir60 = dir50;
        } else {
            
        value60 = value51;
        dir60 = dir51;
        }
        }
        
        
        if (rc.onTheMap(loc60) && vals[loc60.x * 64 + loc60.y + 1] != SEEN_BIT) {
            value60 += 1000000;
        } else if (map60 != null && map60.isDirt()) {
            value60 += 30;
        } else {
            value60 += 10;
        }
        
        
        
            
            
        

        // (0, 3)
        if (value23 > value22) {
            if (value22 > value21) {
            
        value13 = value21;
        dir13 = dir21;
        } else {
            
        value13 = value22;
        dir13 = dir22;
        }
        } else {
            if (value23 > value21) {
            
        value13 = value21;
        dir13 = dir21;
        } else {
            
        value13 = value23;
        dir13 = dir23;
        }
        }
        
        
        if (rc.onTheMap(loc13) && vals[loc13.x * 64 + loc13.y + 1] != SEEN_BIT) {
            value13 += 1000000;
        } else if (map13 != null && map13.isDirt()) {
            value13 += 30;
        } else {
            value13 += 10;
        }
        
        
        
            
            
        

        // (-3, 0)
        if (value47 > value38) {
            if (value38 > value29) {
            
        value37 = value29;
        dir37 = dir29;
        } else {
            
        value37 = value38;
        dir37 = dir38;
        }
        } else {
            if (value47 > value29) {
            
        value37 = value29;
        dir37 = dir29;
        } else {
            
        value37 = value47;
        dir37 = dir47;
        }
        }
        
        
        if (rc.onTheMap(loc37) && vals[loc37.x * 64 + loc37.y + 1] != SEEN_BIT) {
            value37 += 1000000;
        } else if (map37 != null && map37.isDirt()) {
            value37 += 30;
        } else {
            value37 += 10;
        }
        
        
        
            
            
        

        // (3, 0)
        if (value51 > value42) {
            if (value42 > value33) {
            
        value43 = value33;
        dir43 = dir33;
        } else {
            
        value43 = value42;
        dir43 = dir42;
        }
        } else {
            if (value51 > value33) {
            
        value43 = value33;
        dir43 = dir33;
        } else {
            
        value43 = value51;
        dir43 = dir51;
        }
        }
        
        
        if (rc.onTheMap(loc43) && vals[loc43.x * 64 + loc43.y + 1] != SEEN_BIT) {
            value43 += 1000000;
        } else if (map43 != null && map43.isDirt()) {
            value43 += 30;
        } else {
            value43 += 10;
        }
        
        
        
            
            
        

        // (0, -3)
        if (value59 > value58) {
            if (value58 > value57) {
            
        value67 = value57;
        dir67 = dir57;
        } else {
            
        value67 = value58;
        dir67 = dir58;
        }
        } else {
            if (value59 > value57) {
            
        value67 = value57;
        dir67 = dir57;
        } else {
            
        value67 = value59;
        dir67 = dir59;
        }
        }
        
        
        if (rc.onTheMap(loc67) && vals[loc67.x * 64 + loc67.y + 1] != SEEN_BIT) {
            value67 += 1000000;
        } else if (map67 != null && map67.isDirt()) {
            value67 += 30;
        } else {
            value67 += 10;
        }
        
        
        
            
            
        

        // (-1, 3)
        if (value22 > value21) {
            if (value21 > value20) {
            if (value20 > value13) {
            
        value12 = value13;
        dir12 = dir13;
        } else {
            
        value12 = value20;
        dir12 = dir20;
        }
        } else {
            if (value21 > value13) {
            
        value12 = value13;
        dir12 = dir13;
        } else {
            
        value12 = value21;
        dir12 = dir21;
        }
        }
        } else {
            if (value22 > value20) {
            if (value20 > value13) {
            
        value12 = value13;
        dir12 = dir13;
        } else {
            
        value12 = value20;
        dir12 = dir20;
        }
        } else {
            if (value22 > value13) {
            
        value12 = value13;
        dir12 = dir13;
        } else {
            
        value12 = value22;
        dir12 = dir22;
        }
        }
        }
        
        
        if (rc.onTheMap(loc12) && vals[loc12.x * 64 + loc12.y + 1] != SEEN_BIT) {
            value12 += 1000000;
        } else if (map12 != null && map12.isDirt()) {
            value12 += 30;
        } else {
            value12 += 10;
        }
        
        
        
            
            
        

        // (1, 3)
        if (value24 > value23) {
            if (value23 > value22) {
            if (value22 > value13) {
            
        value14 = value13;
        dir14 = dir13;
        } else {
            
        value14 = value22;
        dir14 = dir22;
        }
        } else {
            if (value23 > value13) {
            
        value14 = value13;
        dir14 = dir13;
        } else {
            
        value14 = value23;
        dir14 = dir23;
        }
        }
        } else {
            if (value24 > value22) {
            if (value22 > value13) {
            
        value14 = value13;
        dir14 = dir13;
        } else {
            
        value14 = value22;
        dir14 = dir22;
        }
        } else {
            if (value24 > value13) {
            
        value14 = value13;
        dir14 = dir13;
        } else {
            
        value14 = value24;
        dir14 = dir24;
        }
        }
        }
        
        
        if (rc.onTheMap(loc14) && vals[loc14.x * 64 + loc14.y + 1] != SEEN_BIT) {
            value14 += 1000000;
        } else if (map14 != null && map14.isDirt()) {
            value14 += 30;
        } else {
            value14 += 10;
        }
        
        
        
            
            
        

        // (-3, 1)
        if (value38 > value37) {
            if (value37 > value29) {
            if (value29 > value20) {
            
        value28 = value20;
        dir28 = dir20;
        } else {
            
        value28 = value29;
        dir28 = dir29;
        }
        } else {
            if (value37 > value20) {
            
        value28 = value20;
        dir28 = dir20;
        } else {
            
        value28 = value37;
        dir28 = dir37;
        }
        }
        } else {
            if (value38 > value29) {
            if (value29 > value20) {
            
        value28 = value20;
        dir28 = dir20;
        } else {
            
        value28 = value29;
        dir28 = dir29;
        }
        } else {
            if (value38 > value20) {
            
        value28 = value20;
        dir28 = dir20;
        } else {
            
        value28 = value38;
        dir28 = dir38;
        }
        }
        }
        
        
        if (rc.onTheMap(loc28) && vals[loc28.x * 64 + loc28.y + 1] != SEEN_BIT) {
            value28 += 1000000;
        } else if (map28 != null && map28.isDirt()) {
            value28 += 30;
        } else {
            value28 += 10;
        }
        
        
        
            
            
        

        // (3, 1)
        if (value43 > value42) {
            if (value42 > value33) {
            if (value33 > value24) {
            
        value34 = value24;
        dir34 = dir24;
        } else {
            
        value34 = value33;
        dir34 = dir33;
        }
        } else {
            if (value42 > value24) {
            
        value34 = value24;
        dir34 = dir24;
        } else {
            
        value34 = value42;
        dir34 = dir42;
        }
        }
        } else {
            if (value43 > value33) {
            if (value33 > value24) {
            
        value34 = value24;
        dir34 = dir24;
        } else {
            
        value34 = value33;
        dir34 = dir33;
        }
        } else {
            if (value43 > value24) {
            
        value34 = value24;
        dir34 = dir24;
        } else {
            
        value34 = value43;
        dir34 = dir43;
        }
        }
        }
        
        
        if (rc.onTheMap(loc34) && vals[loc34.x * 64 + loc34.y + 1] != SEEN_BIT) {
            value34 += 1000000;
        } else if (map34 != null && map34.isDirt()) {
            value34 += 30;
        } else {
            value34 += 10;
        }
        
        
        
            
            
        

        // (-3, -1)
        if (value56 > value47) {
            if (value47 > value38) {
            if (value38 > value37) {
            
        value46 = value37;
        dir46 = dir37;
        } else {
            
        value46 = value38;
        dir46 = dir38;
        }
        } else {
            if (value47 > value37) {
            
        value46 = value37;
        dir46 = dir37;
        } else {
            
        value46 = value47;
        dir46 = dir47;
        }
        }
        } else {
            if (value56 > value38) {
            if (value38 > value37) {
            
        value46 = value37;
        dir46 = dir37;
        } else {
            
        value46 = value38;
        dir46 = dir38;
        }
        } else {
            if (value56 > value37) {
            
        value46 = value37;
        dir46 = dir37;
        } else {
            
        value46 = value56;
        dir46 = dir56;
        }
        }
        }
        
        
        if (rc.onTheMap(loc46) && vals[loc46.x * 64 + loc46.y + 1] != SEEN_BIT) {
            value46 += 1000000;
        } else if (map46 != null && map46.isDirt()) {
            value46 += 30;
        } else {
            value46 += 10;
        }
        
        
        
            
            
        

        // (3, -1)
        if (value43 > value60) {
            if (value60 > value51) {
            if (value51 > value42) {
            
        value52 = value42;
        dir52 = dir42;
        } else {
            
        value52 = value51;
        dir52 = dir51;
        }
        } else {
            if (value60 > value42) {
            
        value52 = value42;
        dir52 = dir42;
        } else {
            
        value52 = value60;
        dir52 = dir60;
        }
        }
        } else {
            if (value43 > value51) {
            if (value51 > value42) {
            
        value52 = value42;
        dir52 = dir42;
        } else {
            
        value52 = value51;
        dir52 = dir51;
        }
        } else {
            if (value43 > value42) {
            
        value52 = value42;
        dir52 = dir42;
        } else {
            
        value52 = value43;
        dir52 = dir43;
        }
        }
        }
        
        
        if (rc.onTheMap(loc52) && vals[loc52.x * 64 + loc52.y + 1] != SEEN_BIT) {
            value52 += 1000000;
        } else if (map52 != null && map52.isDirt()) {
            value52 += 30;
        } else {
            value52 += 10;
        }
        
        
        
            
            
        

        // (-1, -3)
        if (value67 > value58) {
            if (value58 > value57) {
            if (value57 > value56) {
            
        value66 = value56;
        dir66 = dir56;
        } else {
            
        value66 = value57;
        dir66 = dir57;
        }
        } else {
            if (value58 > value56) {
            
        value66 = value56;
        dir66 = dir56;
        } else {
            
        value66 = value58;
        dir66 = dir58;
        }
        }
        } else {
            if (value67 > value57) {
            if (value57 > value56) {
            
        value66 = value56;
        dir66 = dir56;
        } else {
            
        value66 = value57;
        dir66 = dir57;
        }
        } else {
            if (value67 > value56) {
            
        value66 = value56;
        dir66 = dir56;
        } else {
            
        value66 = value67;
        dir66 = dir67;
        }
        }
        }
        
        
        if (rc.onTheMap(loc66) && vals[loc66.x * 64 + loc66.y + 1] != SEEN_BIT) {
            value66 += 1000000;
        } else if (map66 != null && map66.isDirt()) {
            value66 += 30;
        } else {
            value66 += 10;
        }
        
        
        
            
            
        

        // (1, -3)
        if (value60 > value59) {
            if (value59 > value67) {
            if (value67 > value58) {
            
        value68 = value58;
        dir68 = dir58;
        } else {
            
        value68 = value67;
        dir68 = dir67;
        }
        } else {
            if (value59 > value58) {
            
        value68 = value58;
        dir68 = dir58;
        } else {
            
        value68 = value59;
        dir68 = dir59;
        }
        }
        } else {
            if (value60 > value67) {
            if (value67 > value58) {
            
        value68 = value58;
        dir68 = dir58;
        } else {
            
        value68 = value67;
        dir68 = dir67;
        }
        } else {
            if (value60 > value58) {
            
        value68 = value58;
        dir68 = dir58;
        } else {
            
        value68 = value60;
        dir68 = dir60;
        }
        }
        }
        
        
        if (rc.onTheMap(loc68) && vals[loc68.x * 64 + loc68.y + 1] != SEEN_BIT) {
            value68 += 1000000;
        } else if (map68 != null && map68.isDirt()) {
            value68 += 30;
        } else {
            value68 += 10;
        }
        
        
        
            
            
        

        // (-2, 3)
        if (value21 > value20) {
            if (value20 > value12) {
            
        value11 = value12;
        dir11 = dir12;
        } else {
            
        value11 = value20;
        dir11 = dir20;
        }
        } else {
            if (value21 > value12) {
            
        value11 = value12;
        dir11 = dir12;
        } else {
            
        value11 = value21;
        dir11 = dir21;
        }
        }
        
        
        if (rc.onTheMap(loc11) && vals[loc11.x * 64 + loc11.y + 1] != SEEN_BIT) {
            value11 += 1000000;
        } else if (map11 != null && map11.isDirt()) {
            value11 += 30;
        } else {
            value11 += 10;
        }
        
        
        
            
            
        

        // (2, 3)
        if (value24 > value23) {
            if (value23 > value14) {
            
        value15 = value14;
        dir15 = dir14;
        } else {
            
        value15 = value23;
        dir15 = dir23;
        }
        } else {
            if (value24 > value14) {
            
        value15 = value14;
        dir15 = dir14;
        } else {
            
        value15 = value24;
        dir15 = dir24;
        }
        }
        
        
        if (rc.onTheMap(loc15) && vals[loc15.x * 64 + loc15.y + 1] != SEEN_BIT) {
            value15 += 1000000;
        } else if (map15 != null && map15.isDirt()) {
            value15 += 30;
        } else {
            value15 += 10;
        }
        
        
        
            
            
        

        // (-3, 2)
        if (value29 > value28) {
            if (value28 > value20) {
            if (value20 > value11) {
            
        value19 = value11;
        dir19 = dir11;
        } else {
            
        value19 = value20;
        dir19 = dir20;
        }
        } else {
            if (value28 > value11) {
            
        value19 = value11;
        dir19 = dir11;
        } else {
            
        value19 = value28;
        dir19 = dir28;
        }
        }
        } else {
            if (value29 > value20) {
            if (value20 > value11) {
            
        value19 = value11;
        dir19 = dir11;
        } else {
            
        value19 = value20;
        dir19 = dir20;
        }
        } else {
            if (value29 > value11) {
            
        value19 = value11;
        dir19 = dir11;
        } else {
            
        value19 = value29;
        dir19 = dir29;
        }
        }
        }
        
        
        if (rc.onTheMap(loc19) && vals[loc19.x * 64 + loc19.y + 1] != SEEN_BIT) {
            value19 += 1000000;
        } else if (map19 != null && map19.isDirt()) {
            value19 += 30;
        } else {
            value19 += 10;
        }
        
        
        
            
            
        

        // (3, 2)
        if (value34 > value33) {
            if (value33 > value24) {
            if (value24 > value15) {
            
        value25 = value15;
        dir25 = dir15;
        } else {
            
        value25 = value24;
        dir25 = dir24;
        }
        } else {
            if (value33 > value15) {
            
        value25 = value15;
        dir25 = dir15;
        } else {
            
        value25 = value33;
        dir25 = dir33;
        }
        }
        } else {
            if (value34 > value24) {
            if (value24 > value15) {
            
        value25 = value15;
        dir25 = dir15;
        } else {
            
        value25 = value24;
        dir25 = dir24;
        }
        } else {
            if (value34 > value15) {
            
        value25 = value15;
        dir25 = dir15;
        } else {
            
        value25 = value34;
        dir25 = dir34;
        }
        }
        }
        
        
        if (rc.onTheMap(loc25) && vals[loc25.x * 64 + loc25.y + 1] != SEEN_BIT) {
            value25 += 1000000;
        } else if (map25 != null && map25.isDirt()) {
            value25 += 30;
        } else {
            value25 += 10;
        }
        
        
        
            
            
        

        // (-3, -2)
        if (value56 > value47) {
            if (value47 > value46) {
            
        value55 = value46;
        dir55 = dir46;
        } else {
            
        value55 = value47;
        dir55 = dir47;
        }
        } else {
            if (value56 > value46) {
            
        value55 = value46;
        dir55 = dir46;
        } else {
            
        value55 = value56;
        dir55 = dir56;
        }
        }
        
        
        if (rc.onTheMap(loc55) && vals[loc55.x * 64 + loc55.y + 1] != SEEN_BIT) {
            value55 += 1000000;
        } else if (map55 != null && map55.isDirt()) {
            value55 += 30;
        } else {
            value55 += 10;
        }
        
        
        
            
            
        

        // (3, -2)
        if (value52 > value60) {
            if (value60 > value51) {
            
        value61 = value51;
        dir61 = dir51;
        } else {
            
        value61 = value60;
        dir61 = dir60;
        }
        } else {
            if (value52 > value51) {
            
        value61 = value51;
        dir61 = dir51;
        } else {
            
        value61 = value52;
        dir61 = dir52;
        }
        }
        
        
        if (rc.onTheMap(loc61) && vals[loc61.x * 64 + loc61.y + 1] != SEEN_BIT) {
            value61 += 1000000;
        } else if (map61 != null && map61.isDirt()) {
            value61 += 30;
        } else {
            value61 += 10;
        }
        
        
        
            
            
        

        // (-2, -3)
        if (value66 > value57) {
            if (value57 > value56) {
            if (value56 > value55) {
            
        value65 = value55;
        dir65 = dir55;
        } else {
            
        value65 = value56;
        dir65 = dir56;
        }
        } else {
            if (value57 > value55) {
            
        value65 = value55;
        dir65 = dir55;
        } else {
            
        value65 = value57;
        dir65 = dir57;
        }
        }
        } else {
            if (value66 > value56) {
            if (value56 > value55) {
            
        value65 = value55;
        dir65 = dir55;
        } else {
            
        value65 = value56;
        dir65 = dir56;
        }
        } else {
            if (value66 > value55) {
            
        value65 = value55;
        dir65 = dir55;
        } else {
            
        value65 = value66;
        dir65 = dir66;
        }
        }
        }
        
        
        if (rc.onTheMap(loc65) && vals[loc65.x * 64 + loc65.y + 1] != SEEN_BIT) {
            value65 += 1000000;
        } else if (map65 != null && map65.isDirt()) {
            value65 += 30;
        } else {
            value65 += 10;
        }
        
        
        
            
            
        

        // (2, -3)
        if (value61 > value60) {
            if (value60 > value68) {
            if (value68 > value59) {
            
        value69 = value59;
        dir69 = dir59;
        } else {
            
        value69 = value68;
        dir69 = dir68;
        }
        } else {
            if (value60 > value59) {
            
        value69 = value59;
        dir69 = dir59;
        } else {
            
        value69 = value60;
        dir69 = dir60;
        }
        }
        } else {
            if (value61 > value68) {
            if (value68 > value59) {
            
        value69 = value59;
        dir69 = dir59;
        } else {
            
        value69 = value68;
        dir69 = dir68;
        }
        } else {
            if (value61 > value59) {
            
        value69 = value59;
        dir69 = dir59;
        } else {
            
        value69 = value61;
        dir69 = dir61;
        }
        }
        }
        
        
        if (rc.onTheMap(loc69) && vals[loc69.x * 64 + loc69.y + 1] != SEEN_BIT) {
            value69 += 1000000;
        } else if (map69 != null && map69.isDirt()) {
            value69 += 30;
        } else {
            value69 += 10;
        }
        
        
        
            
            
        

        // (0, 4)
        if (value14 > value13) {
            if (value13 > value12) {
            
        value4 = value12;
        dir4 = dir12;
        } else {
            
        value4 = value13;
        dir4 = dir13;
        }
        } else {
            if (value14 > value12) {
            
        value4 = value12;
        dir4 = dir12;
        } else {
            
        value4 = value14;
        dir4 = dir14;
        }
        }
        
        
        if (rc.onTheMap(loc4) && vals[loc4.x * 64 + loc4.y + 1] != SEEN_BIT) {
            value4 += 1000000;
        } else if (map4 != null && map4.isDirt()) {
            value4 += 30;
        } else {
            value4 += 10;
        }
        
        
        
            
            
        

        // (-4, 0)
        if (value46 > value37) {
            if (value37 > value28) {
            
        value36 = value28;
        dir36 = dir28;
        } else {
            
        value36 = value37;
        dir36 = dir37;
        }
        } else {
            if (value46 > value28) {
            
        value36 = value28;
        dir36 = dir28;
        } else {
            
        value36 = value46;
        dir36 = dir46;
        }
        }
        
        
        if (rc.onTheMap(loc36) && vals[loc36.x * 64 + loc36.y + 1] != SEEN_BIT) {
            value36 += 1000000;
        } else if (map36 != null && map36.isDirt()) {
            value36 += 30;
        } else {
            value36 += 10;
        }
        
        
        
            
            
        

        // (4, 0)
        if (value52 > value43) {
            if (value43 > value34) {
            
        value44 = value34;
        dir44 = dir34;
        } else {
            
        value44 = value43;
        dir44 = dir43;
        }
        } else {
            if (value52 > value34) {
            
        value44 = value34;
        dir44 = dir34;
        } else {
            
        value44 = value52;
        dir44 = dir52;
        }
        }
        
        
        if (rc.onTheMap(loc44) && vals[loc44.x * 64 + loc44.y + 1] != SEEN_BIT) {
            value44 += 1000000;
        } else if (map44 != null && map44.isDirt()) {
            value44 += 30;
        } else {
            value44 += 10;
        }
        
        
        
            
            
        

        // (0, -4)
        if (value68 > value67) {
            if (value67 > value66) {
            
        value76 = value66;
        dir76 = dir66;
        } else {
            
        value76 = value67;
        dir76 = dir67;
        }
        } else {
            if (value68 > value66) {
            
        value76 = value66;
        dir76 = dir66;
        } else {
            
        value76 = value68;
        dir76 = dir68;
        }
        }
        
        
        if (rc.onTheMap(loc76) && vals[loc76.x * 64 + loc76.y + 1] != SEEN_BIT) {
            value76 += 1000000;
        } else if (map76 != null && map76.isDirt()) {
            value76 += 30;
        } else {
            value76 += 10;
        }
        
        
        
            
            
        

        // (-1, 4)
        if (value13 > value12) {
            if (value12 > value11) {
            if (value11 > value4) {
            
        value3 = value4;
        dir3 = dir4;
        } else {
            
        value3 = value11;
        dir3 = dir11;
        }
        } else {
            if (value12 > value4) {
            
        value3 = value4;
        dir3 = dir4;
        } else {
            
        value3 = value12;
        dir3 = dir12;
        }
        }
        } else {
            if (value13 > value11) {
            if (value11 > value4) {
            
        value3 = value4;
        dir3 = dir4;
        } else {
            
        value3 = value11;
        dir3 = dir11;
        }
        } else {
            if (value13 > value4) {
            
        value3 = value4;
        dir3 = dir4;
        } else {
            
        value3 = value13;
        dir3 = dir13;
        }
        }
        }
        
        
        if (rc.onTheMap(loc3) && vals[loc3.x * 64 + loc3.y + 1] != SEEN_BIT) {
            value3 += 1000000;
        } else if (map3 != null && map3.isDirt()) {
            value3 += 30;
        } else {
            value3 += 10;
        }
        
        
        
            
            
        

        // (1, 4)
        if (value15 > value14) {
            if (value14 > value13) {
            if (value13 > value4) {
            
        value5 = value4;
        dir5 = dir4;
        } else {
            
        value5 = value13;
        dir5 = dir13;
        }
        } else {
            if (value14 > value4) {
            
        value5 = value4;
        dir5 = dir4;
        } else {
            
        value5 = value14;
        dir5 = dir14;
        }
        }
        } else {
            if (value15 > value13) {
            if (value13 > value4) {
            
        value5 = value4;
        dir5 = dir4;
        } else {
            
        value5 = value13;
        dir5 = dir13;
        }
        } else {
            if (value15 > value4) {
            
        value5 = value4;
        dir5 = dir4;
        } else {
            
        value5 = value15;
        dir5 = dir15;
        }
        }
        }
        
        
        if (rc.onTheMap(loc5) && vals[loc5.x * 64 + loc5.y + 1] != SEEN_BIT) {
            value5 += 1000000;
        } else if (map5 != null && map5.isDirt()) {
            value5 += 30;
        } else {
            value5 += 10;
        }
        
        
        
            
            
        

        // (-4, 1)
        if (value37 > value36) {
            if (value36 > value28) {
            if (value28 > value19) {
            
        value27 = value19;
        dir27 = dir19;
        } else {
            
        value27 = value28;
        dir27 = dir28;
        }
        } else {
            if (value36 > value19) {
            
        value27 = value19;
        dir27 = dir19;
        } else {
            
        value27 = value36;
        dir27 = dir36;
        }
        }
        } else {
            if (value37 > value28) {
            if (value28 > value19) {
            
        value27 = value19;
        dir27 = dir19;
        } else {
            
        value27 = value28;
        dir27 = dir28;
        }
        } else {
            if (value37 > value19) {
            
        value27 = value19;
        dir27 = dir19;
        } else {
            
        value27 = value37;
        dir27 = dir37;
        }
        }
        }
        
        
        if (rc.onTheMap(loc27) && vals[loc27.x * 64 + loc27.y + 1] != SEEN_BIT) {
            value27 += 1000000;
        } else if (map27 != null && map27.isDirt()) {
            value27 += 30;
        } else {
            value27 += 10;
        }
        
        
        
            
            
        

        // (4, 1)
        if (value44 > value43) {
            if (value43 > value34) {
            if (value34 > value25) {
            
        value35 = value25;
        dir35 = dir25;
        } else {
            
        value35 = value34;
        dir35 = dir34;
        }
        } else {
            if (value43 > value25) {
            
        value35 = value25;
        dir35 = dir25;
        } else {
            
        value35 = value43;
        dir35 = dir43;
        }
        }
        } else {
            if (value44 > value34) {
            if (value34 > value25) {
            
        value35 = value25;
        dir35 = dir25;
        } else {
            
        value35 = value34;
        dir35 = dir34;
        }
        } else {
            if (value44 > value25) {
            
        value35 = value25;
        dir35 = dir25;
        } else {
            
        value35 = value44;
        dir35 = dir44;
        }
        }
        }
        
        
        if (rc.onTheMap(loc35) && vals[loc35.x * 64 + loc35.y + 1] != SEEN_BIT) {
            value35 += 1000000;
        } else if (map35 != null && map35.isDirt()) {
            value35 += 30;
        } else {
            value35 += 10;
        }
        
        
        
            
            
        

        // (-4, -1)
        if (value55 > value46) {
            if (value46 > value37) {
            if (value37 > value36) {
            
        value45 = value36;
        dir45 = dir36;
        } else {
            
        value45 = value37;
        dir45 = dir37;
        }
        } else {
            if (value46 > value36) {
            
        value45 = value36;
        dir45 = dir36;
        } else {
            
        value45 = value46;
        dir45 = dir46;
        }
        }
        } else {
            if (value55 > value37) {
            if (value37 > value36) {
            
        value45 = value36;
        dir45 = dir36;
        } else {
            
        value45 = value37;
        dir45 = dir37;
        }
        } else {
            if (value55 > value36) {
            
        value45 = value36;
        dir45 = dir36;
        } else {
            
        value45 = value55;
        dir45 = dir55;
        }
        }
        }
        
        
        if (rc.onTheMap(loc45) && vals[loc45.x * 64 + loc45.y + 1] != SEEN_BIT) {
            value45 += 1000000;
        } else if (map45 != null && map45.isDirt()) {
            value45 += 30;
        } else {
            value45 += 10;
        }
        
        
        
            
            
        

        // (4, -1)
        if (value44 > value61) {
            if (value61 > value52) {
            if (value52 > value43) {
            
        value53 = value43;
        dir53 = dir43;
        } else {
            
        value53 = value52;
        dir53 = dir52;
        }
        } else {
            if (value61 > value43) {
            
        value53 = value43;
        dir53 = dir43;
        } else {
            
        value53 = value61;
        dir53 = dir61;
        }
        }
        } else {
            if (value44 > value52) {
            if (value52 > value43) {
            
        value53 = value43;
        dir53 = dir43;
        } else {
            
        value53 = value52;
        dir53 = dir52;
        }
        } else {
            if (value44 > value43) {
            
        value53 = value43;
        dir53 = dir43;
        } else {
            
        value53 = value44;
        dir53 = dir44;
        }
        }
        }
        
        
        if (rc.onTheMap(loc53) && vals[loc53.x * 64 + loc53.y + 1] != SEEN_BIT) {
            value53 += 1000000;
        } else if (map53 != null && map53.isDirt()) {
            value53 += 30;
        } else {
            value53 += 10;
        }
        
        
        
            
            
        

        // (-1, -4)
        if (value76 > value67) {
            if (value67 > value66) {
            if (value66 > value65) {
            
        value75 = value65;
        dir75 = dir65;
        } else {
            
        value75 = value66;
        dir75 = dir66;
        }
        } else {
            if (value67 > value65) {
            
        value75 = value65;
        dir75 = dir65;
        } else {
            
        value75 = value67;
        dir75 = dir67;
        }
        }
        } else {
            if (value76 > value66) {
            if (value66 > value65) {
            
        value75 = value65;
        dir75 = dir65;
        } else {
            
        value75 = value66;
        dir75 = dir66;
        }
        } else {
            if (value76 > value65) {
            
        value75 = value65;
        dir75 = dir65;
        } else {
            
        value75 = value76;
        dir75 = dir76;
        }
        }
        }
        
        
        if (rc.onTheMap(loc75) && vals[loc75.x * 64 + loc75.y + 1] != SEEN_BIT) {
            value75 += 1000000;
        } else if (map75 != null && map75.isDirt()) {
            value75 += 30;
        } else {
            value75 += 10;
        }
        
        
        
            
            
        

        // (1, -4)
        if (value69 > value68) {
            if (value68 > value76) {
            if (value76 > value67) {
            
        value77 = value67;
        dir77 = dir67;
        } else {
            
        value77 = value76;
        dir77 = dir76;
        }
        } else {
            if (value68 > value67) {
            
        value77 = value67;
        dir77 = dir67;
        } else {
            
        value77 = value68;
        dir77 = dir68;
        }
        }
        } else {
            if (value69 > value76) {
            if (value76 > value67) {
            
        value77 = value67;
        dir77 = dir67;
        } else {
            
        value77 = value76;
        dir77 = dir76;
        }
        } else {
            if (value69 > value67) {
            
        value77 = value67;
        dir77 = dir67;
        } else {
            
        value77 = value69;
        dir77 = dir69;
        }
        }
        }
        
        
        if (rc.onTheMap(loc77) && vals[loc77.x * 64 + loc77.y + 1] != SEEN_BIT) {
            value77 += 1000000;
        } else if (map77 != null && map77.isDirt()) {
            value77 += 30;
        } else {
            value77 += 10;
        }
        
        
        
            
            
        

        // (-3, 3)
        if (value20 > value19) {
            if (value19 > value11) {
            
        value10 = value11;
        dir10 = dir11;
        } else {
            
        value10 = value19;
        dir10 = dir19;
        }
        } else {
            if (value20 > value11) {
            
        value10 = value11;
        dir10 = dir11;
        } else {
            
        value10 = value20;
        dir10 = dir20;
        }
        }
        
        
        if (rc.onTheMap(loc10) && vals[loc10.x * 64 + loc10.y + 1] != SEEN_BIT) {
            value10 += 1000000;
        } else if (map10 != null && map10.isDirt()) {
            value10 += 30;
        } else {
            value10 += 10;
        }
        
        
        
            
            
        

        // (3, 3)
        if (value25 > value24) {
            if (value24 > value15) {
            
        value16 = value15;
        dir16 = dir15;
        } else {
            
        value16 = value24;
        dir16 = dir24;
        }
        } else {
            if (value25 > value15) {
            
        value16 = value15;
        dir16 = dir15;
        } else {
            
        value16 = value25;
        dir16 = dir25;
        }
        }
        
        
        if (rc.onTheMap(loc16) && vals[loc16.x * 64 + loc16.y + 1] != SEEN_BIT) {
            value16 += 1000000;
        } else if (map16 != null && map16.isDirt()) {
            value16 += 30;
        } else {
            value16 += 10;
        }
        
        
        
            
            
        

        // (-3, -3)
        if (value65 > value56) {
            if (value56 > value55) {
            
        value64 = value55;
        dir64 = dir55;
        } else {
            
        value64 = value56;
        dir64 = dir56;
        }
        } else {
            if (value65 > value55) {
            
        value64 = value55;
        dir64 = dir55;
        } else {
            
        value64 = value65;
        dir64 = dir65;
        }
        }
        
        
        if (rc.onTheMap(loc64) && vals[loc64.x * 64 + loc64.y + 1] != SEEN_BIT) {
            value64 += 1000000;
        } else if (map64 != null && map64.isDirt()) {
            value64 += 30;
        } else {
            value64 += 10;
        }
        
        
        
            
            
        

        // (3, -3)
        if (value61 > value69) {
            if (value69 > value60) {
            
        value70 = value60;
        dir70 = dir60;
        } else {
            
        value70 = value69;
        dir70 = dir69;
        }
        } else {
            if (value61 > value60) {
            
        value70 = value60;
        dir70 = dir60;
        } else {
            
        value70 = value61;
        dir70 = dir61;
        }
        }
        
        
        if (rc.onTheMap(loc70) && vals[loc70.x * 64 + loc70.y + 1] != SEEN_BIT) {
            value70 += 1000000;
        } else if (map70 != null && map70.isDirt()) {
            value70 += 30;
        } else {
            value70 += 10;
        }
        
        
        
            
            
        

        // (-2, 4)
        if (value12 > value11) {
            if (value11 > value10) {
            if (value10 > value3) {
            
        value2 = value3;
        dir2 = dir3;
        } else {
            
        value2 = value10;
        dir2 = dir10;
        }
        } else {
            if (value11 > value3) {
            
        value2 = value3;
        dir2 = dir3;
        } else {
            
        value2 = value11;
        dir2 = dir11;
        }
        }
        } else {
            if (value12 > value10) {
            if (value10 > value3) {
            
        value2 = value3;
        dir2 = dir3;
        } else {
            
        value2 = value10;
        dir2 = dir10;
        }
        } else {
            if (value12 > value3) {
            
        value2 = value3;
        dir2 = dir3;
        } else {
            
        value2 = value12;
        dir2 = dir12;
        }
        }
        }
        
        
        if (rc.onTheMap(loc2) && vals[loc2.x * 64 + loc2.y + 1] != SEEN_BIT) {
            value2 += 1000000;
        } else if (map2 != null && map2.isDirt()) {
            value2 += 30;
        } else {
            value2 += 10;
        }
        
        
        
            
            
        

        // (2, 4)
        if (value16 > value15) {
            if (value15 > value14) {
            if (value14 > value5) {
            
        value6 = value5;
        dir6 = dir5;
        } else {
            
        value6 = value14;
        dir6 = dir14;
        }
        } else {
            if (value15 > value5) {
            
        value6 = value5;
        dir6 = dir5;
        } else {
            
        value6 = value15;
        dir6 = dir15;
        }
        }
        } else {
            if (value16 > value14) {
            if (value14 > value5) {
            
        value6 = value5;
        dir6 = dir5;
        } else {
            
        value6 = value14;
        dir6 = dir14;
        }
        } else {
            if (value16 > value5) {
            
        value6 = value5;
        dir6 = dir5;
        } else {
            
        value6 = value16;
        dir6 = dir16;
        }
        }
        }
        
        
        if (rc.onTheMap(loc6) && vals[loc6.x * 64 + loc6.y + 1] != SEEN_BIT) {
            value6 += 1000000;
        } else if (map6 != null && map6.isDirt()) {
            value6 += 30;
        } else {
            value6 += 10;
        }
        
        
        
            
            
        

        // (-4, 2)
        if (value28 > value27) {
            if (value27 > value19) {
            if (value19 > value10) {
            
        value18 = value10;
        dir18 = dir10;
        } else {
            
        value18 = value19;
        dir18 = dir19;
        }
        } else {
            if (value27 > value10) {
            
        value18 = value10;
        dir18 = dir10;
        } else {
            
        value18 = value27;
        dir18 = dir27;
        }
        }
        } else {
            if (value28 > value19) {
            if (value19 > value10) {
            
        value18 = value10;
        dir18 = dir10;
        } else {
            
        value18 = value19;
        dir18 = dir19;
        }
        } else {
            if (value28 > value10) {
            
        value18 = value10;
        dir18 = dir10;
        } else {
            
        value18 = value28;
        dir18 = dir28;
        }
        }
        }
        
        
        if (rc.onTheMap(loc18) && vals[loc18.x * 64 + loc18.y + 1] != SEEN_BIT) {
            value18 += 1000000;
        } else if (map18 != null && map18.isDirt()) {
            value18 += 30;
        } else {
            value18 += 10;
        }
        
        
        
            
            
        

        // (4, 2)
        if (value35 > value34) {
            if (value34 > value25) {
            if (value25 > value16) {
            
        value26 = value16;
        dir26 = dir16;
        } else {
            
        value26 = value25;
        dir26 = dir25;
        }
        } else {
            if (value34 > value16) {
            
        value26 = value16;
        dir26 = dir16;
        } else {
            
        value26 = value34;
        dir26 = dir34;
        }
        }
        } else {
            if (value35 > value25) {
            if (value25 > value16) {
            
        value26 = value16;
        dir26 = dir16;
        } else {
            
        value26 = value25;
        dir26 = dir25;
        }
        } else {
            if (value35 > value16) {
            
        value26 = value16;
        dir26 = dir16;
        } else {
            
        value26 = value35;
        dir26 = dir35;
        }
        }
        }
        
        
        if (rc.onTheMap(loc26) && vals[loc26.x * 64 + loc26.y + 1] != SEEN_BIT) {
            value26 += 1000000;
        } else if (map26 != null && map26.isDirt()) {
            value26 += 30;
        } else {
            value26 += 10;
        }
        
        
        
            
            
        

        // (-4, -2)
        if (value64 > value55) {
            if (value55 > value46) {
            if (value46 > value45) {
            
        value54 = value45;
        dir54 = dir45;
        } else {
            
        value54 = value46;
        dir54 = dir46;
        }
        } else {
            if (value55 > value45) {
            
        value54 = value45;
        dir54 = dir45;
        } else {
            
        value54 = value55;
        dir54 = dir55;
        }
        }
        } else {
            if (value64 > value46) {
            if (value46 > value45) {
            
        value54 = value45;
        dir54 = dir45;
        } else {
            
        value54 = value46;
        dir54 = dir46;
        }
        } else {
            if (value64 > value45) {
            
        value54 = value45;
        dir54 = dir45;
        } else {
            
        value54 = value64;
        dir54 = dir64;
        }
        }
        }
        
        
        if (rc.onTheMap(loc54) && vals[loc54.x * 64 + loc54.y + 1] != SEEN_BIT) {
            value54 += 1000000;
        } else if (map54 != null && map54.isDirt()) {
            value54 += 30;
        } else {
            value54 += 10;
        }
        
        
        
            
            
        

        // (4, -2)
        if (value53 > value70) {
            if (value70 > value61) {
            if (value61 > value52) {
            
        value62 = value52;
        dir62 = dir52;
        } else {
            
        value62 = value61;
        dir62 = dir61;
        }
        } else {
            if (value70 > value52) {
            
        value62 = value52;
        dir62 = dir52;
        } else {
            
        value62 = value70;
        dir62 = dir70;
        }
        }
        } else {
            if (value53 > value61) {
            if (value61 > value52) {
            
        value62 = value52;
        dir62 = dir52;
        } else {
            
        value62 = value61;
        dir62 = dir61;
        }
        } else {
            if (value53 > value52) {
            
        value62 = value52;
        dir62 = dir52;
        } else {
            
        value62 = value53;
        dir62 = dir53;
        }
        }
        }
        
        
        if (rc.onTheMap(loc62) && vals[loc62.x * 64 + loc62.y + 1] != SEEN_BIT) {
            value62 += 1000000;
        } else if (map62 != null && map62.isDirt()) {
            value62 += 30;
        } else {
            value62 += 10;
        }
        
        
        
            
            
        

        // (-2, -4)
        if (value75 > value66) {
            if (value66 > value65) {
            if (value65 > value64) {
            
        value74 = value64;
        dir74 = dir64;
        } else {
            
        value74 = value65;
        dir74 = dir65;
        }
        } else {
            if (value66 > value64) {
            
        value74 = value64;
        dir74 = dir64;
        } else {
            
        value74 = value66;
        dir74 = dir66;
        }
        }
        } else {
            if (value75 > value65) {
            if (value65 > value64) {
            
        value74 = value64;
        dir74 = dir64;
        } else {
            
        value74 = value65;
        dir74 = dir65;
        }
        } else {
            if (value75 > value64) {
            
        value74 = value64;
        dir74 = dir64;
        } else {
            
        value74 = value75;
        dir74 = dir75;
        }
        }
        }
        
        
        if (rc.onTheMap(loc74) && vals[loc74.x * 64 + loc74.y + 1] != SEEN_BIT) {
            value74 += 1000000;
        } else if (map74 != null && map74.isDirt()) {
            value74 += 30;
        } else {
            value74 += 10;
        }
        
        
        
            
            
        

        // (2, -4)
        if (value70 > value69) {
            if (value69 > value77) {
            if (value77 > value68) {
            
        value78 = value68;
        dir78 = dir68;
        } else {
            
        value78 = value77;
        dir78 = dir77;
        }
        } else {
            if (value69 > value68) {
            
        value78 = value68;
        dir78 = dir68;
        } else {
            
        value78 = value69;
        dir78 = dir69;
        }
        }
        } else {
            if (value70 > value77) {
            if (value77 > value68) {
            
        value78 = value68;
        dir78 = dir68;
        } else {
            
        value78 = value77;
        dir78 = dir77;
        }
        } else {
            if (value70 > value68) {
            
        value78 = value68;
        dir78 = dir68;
        } else {
            
        value78 = value70;
        dir78 = dir70;
        }
        }
        }
        
        
        if (rc.onTheMap(loc78) && vals[loc78.x * 64 + loc78.y + 1] != SEEN_BIT) {
            value78 += 1000000;
        } else if (map78 != null && map78.isDirt()) {
            value78 += 30;
        } else {
            value78 += 10;
        }
        
        
        
            

    }
    
    // Get best direction based on BFS
    public static Direction getBFSDir(MapLocation target) throws GameActionException {        
        int dx = target.x - rc.getLocation().x;
        int dy = target.y - rc.getLocation().y;
        Direction bestDir = null;
        int val = 0;
        switch(dx) {
        case -4:
            switch(dy) {
            
                case -2: 
                    bestDir = dir54;
                    val = value54;
                    break;
                case -1: 
                    bestDir = dir45;
                    val = value45;
                    break;
                case 0: 
                    bestDir = dir36;
                    val = value36;
                    break;
                case 1: 
                    bestDir = dir27;
                    val = value27;
                    break;
                case 2: 
                    bestDir = dir18;
                    val = value18;
                    break;
            }
            break;
        case -3:
            switch(dy) {
            
                case -3: 
                    bestDir = dir64;
                    val = value64;
                    break;
                case -2: 
                    bestDir = dir55;
                    val = value55;
                    break;
                case -1: 
                    bestDir = dir46;
                    val = value46;
                    break;
                case 0: 
                    bestDir = dir37;
                    val = value37;
                    break;
                case 1: 
                    bestDir = dir28;
                    val = value28;
                    break;
                case 2: 
                    bestDir = dir19;
                    val = value19;
                    break;
                case 3: 
                    bestDir = dir10;
                    val = value10;
                    break;
            }
            break;
        case -2:
            switch(dy) {
            
                case -4: 
                    bestDir = dir74;
                    val = value74;
                    break;
                case -3: 
                    bestDir = dir65;
                    val = value65;
                    break;
                case -2: 
                    bestDir = dir56;
                    val = value56;
                    break;
                case -1: 
                    bestDir = dir47;
                    val = value47;
                    break;
                case 0: 
                    bestDir = dir38;
                    val = value38;
                    break;
                case 1: 
                    bestDir = dir29;
                    val = value29;
                    break;
                case 2: 
                    bestDir = dir20;
                    val = value20;
                    break;
                case 3: 
                    bestDir = dir11;
                    val = value11;
                    break;
                case 4: 
                    bestDir = dir2;
                    val = value2;
                    break;
            }
            break;
        case -1:
            switch(dy) {
            
                case -4: 
                    bestDir = dir75;
                    val = value75;
                    break;
                case -3: 
                    bestDir = dir66;
                    val = value66;
                    break;
                case -2: 
                    bestDir = dir57;
                    val = value57;
                    break;
                case -1: 
                    bestDir = dir48;
                    val = value48;
                    break;
                case 0: 
                    bestDir = dir39;
                    val = value39;
                    break;
                case 1: 
                    bestDir = dir30;
                    val = value30;
                    break;
                case 2: 
                    bestDir = dir21;
                    val = value21;
                    break;
                case 3: 
                    bestDir = dir12;
                    val = value12;
                    break;
                case 4: 
                    bestDir = dir3;
                    val = value3;
                    break;
            }
            break;
        case 0:
            switch(dy) {
            
                case -4: 
                    bestDir = dir76;
                    val = value76;
                    break;
                case -3: 
                    bestDir = dir67;
                    val = value67;
                    break;
                case -2: 
                    bestDir = dir58;
                    val = value58;
                    break;
                case -1: 
                    bestDir = dir49;
                    val = value49;
                    break;
                case 0: 
                    bestDir = dir40;
                    val = value40;
                    break;
                case 1: 
                    bestDir = dir31;
                    val = value31;
                    break;
                case 2: 
                    bestDir = dir22;
                    val = value22;
                    break;
                case 3: 
                    bestDir = dir13;
                    val = value13;
                    break;
                case 4: 
                    bestDir = dir4;
                    val = value4;
                    break;
            }
            break;
        case 1:
            switch(dy) {
            
                case -4: 
                    bestDir = dir77;
                    val = value77;
                    break;
                case -3: 
                    bestDir = dir68;
                    val = value68;
                    break;
                case -2: 
                    bestDir = dir59;
                    val = value59;
                    break;
                case -1: 
                    bestDir = dir50;
                    val = value50;
                    break;
                case 0: 
                    bestDir = dir41;
                    val = value41;
                    break;
                case 1: 
                    bestDir = dir32;
                    val = value32;
                    break;
                case 2: 
                    bestDir = dir23;
                    val = value23;
                    break;
                case 3: 
                    bestDir = dir14;
                    val = value14;
                    break;
                case 4: 
                    bestDir = dir5;
                    val = value5;
                    break;
            }
            break;
        case 2:
            switch(dy) {
            
                case -4: 
                    bestDir = dir78;
                    val = value78;
                    break;
                case -3: 
                    bestDir = dir69;
                    val = value69;
                    break;
                case -2: 
                    bestDir = dir60;
                    val = value60;
                    break;
                case -1: 
                    bestDir = dir51;
                    val = value51;
                    break;
                case 0: 
                    bestDir = dir42;
                    val = value42;
                    break;
                case 1: 
                    bestDir = dir33;
                    val = value33;
                    break;
                case 2: 
                    bestDir = dir24;
                    val = value24;
                    break;
                case 3: 
                    bestDir = dir15;
                    val = value15;
                    break;
                case 4: 
                    bestDir = dir6;
                    val = value6;
                    break;
            }
            break;
        case 3:
            switch(dy) {
            
                case -3: 
                    bestDir = dir70;
                    val = value70;
                    break;
                case -2: 
                    bestDir = dir61;
                    val = value61;
                    break;
                case -1: 
                    bestDir = dir52;
                    val = value52;
                    break;
                case 0: 
                    bestDir = dir43;
                    val = value43;
                    break;
                case 1: 
                    bestDir = dir34;
                    val = value34;
                    break;
                case 2: 
                    bestDir = dir25;
                    val = value25;
                    break;
                case 3: 
                    bestDir = dir16;
                    val = value16;
                    break;
            }
            break;
        case 4:
            switch(dy) {
            
                case -2: 
                    bestDir = dir62;
                    val = value62;
                    break;
                case -1: 
                    bestDir = dir53;
                    val = value53;
                    break;
                case 0: 
                    bestDir = dir44;
                    val = value44;
                    break;
                case 1: 
                    bestDir = dir35;
                    val = value35;
                    break;
                case 2: 
                    bestDir = dir26;
                    val = value26;
                    break;
            }
            break;
        
        }
        if(val < 1000000 && bestDir != null) return bestDir;

        
        // BFS did not reach destination, so try to estimate it
        //double bestScore = 1000000;
        /*double bestScore = 0;
        double score = 0;
        double initialDist = Math.sqrt(rc.getLocation().distanceSquaredTo(target));
        MapLocation bestEstLoc = null;
        if (value40 < 1000000) { // BFS has found path here
            double dist40 = (initialDist - Math.sqrt(loc40.distanceSquaredTo(target))) / value40;
            if (dist40 > bestScore) {
                bestScore = dist40;
                bestDir = dir40;
                bestEstLoc = loc40;;
            }
        }
        
        if (value31 < 1000000) { // BFS has found path here
            double dist31 = (initialDist - Math.sqrt(loc31.distanceSquaredTo(target))) / value31;
            if (dist31 > bestScore) {
                bestScore = dist31;
                bestDir = dir31;
                bestEstLoc = loc31;;
            }
        }
        
        if (value39 < 1000000) { // BFS has found path here
            double dist39 = (initialDist - Math.sqrt(loc39.distanceSquaredTo(target))) / value39;
            if (dist39 > bestScore) {
                bestScore = dist39;
                bestDir = dir39;
                bestEstLoc = loc39;;
            }
        }
        
        if (value41 < 1000000) { // BFS has found path here
            double dist41 = (initialDist - Math.sqrt(loc41.distanceSquaredTo(target))) / value41;
            if (dist41 > bestScore) {
                bestScore = dist41;
                bestDir = dir41;
                bestEstLoc = loc41;;
            }
        }
        
        if (value49 < 1000000) { // BFS has found path here
            double dist49 = (initialDist - Math.sqrt(loc49.distanceSquaredTo(target))) / value49;
            if (dist49 > bestScore) {
                bestScore = dist49;
                bestDir = dir49;
                bestEstLoc = loc49;;
            }
        }
        
        if (value30 < 1000000) { // BFS has found path here
            double dist30 = (initialDist - Math.sqrt(loc30.distanceSquaredTo(target))) / value30;
            if (dist30 > bestScore) {
                bestScore = dist30;
                bestDir = dir30;
                bestEstLoc = loc30;;
            }
        }
        
        if (value32 < 1000000) { // BFS has found path here
            double dist32 = (initialDist - Math.sqrt(loc32.distanceSquaredTo(target))) / value32;
            if (dist32 > bestScore) {
                bestScore = dist32;
                bestDir = dir32;
                bestEstLoc = loc32;;
            }
        }
        
        if (value48 < 1000000) { // BFS has found path here
            double dist48 = (initialDist - Math.sqrt(loc48.distanceSquaredTo(target))) / value48;
            if (dist48 > bestScore) {
                bestScore = dist48;
                bestDir = dir48;
                bestEstLoc = loc48;;
            }
        }
        
        if (value50 < 1000000) { // BFS has found path here
            double dist50 = (initialDist - Math.sqrt(loc50.distanceSquaredTo(target))) / value50;
            if (dist50 > bestScore) {
                bestScore = dist50;
                bestDir = dir50;
                bestEstLoc = loc50;;
            }
        }
        
        if (value22 < 1000000) { // BFS has found path here
            double dist22 = (initialDist - Math.sqrt(loc22.distanceSquaredTo(target))) / value22;
            if (dist22 > bestScore) {
                bestScore = dist22;
                bestDir = dir22;
                bestEstLoc = loc22;;
            }
        }
        
        if (value38 < 1000000) { // BFS has found path here
            double dist38 = (initialDist - Math.sqrt(loc38.distanceSquaredTo(target))) / value38;
            if (dist38 > bestScore) {
                bestScore = dist38;
                bestDir = dir38;
                bestEstLoc = loc38;;
            }
        }
        
        if (value42 < 1000000) { // BFS has found path here
            double dist42 = (initialDist - Math.sqrt(loc42.distanceSquaredTo(target))) / value42;
            if (dist42 > bestScore) {
                bestScore = dist42;
                bestDir = dir42;
                bestEstLoc = loc42;;
            }
        }
        
        if (value58 < 1000000) { // BFS has found path here
            double dist58 = (initialDist - Math.sqrt(loc58.distanceSquaredTo(target))) / value58;
            if (dist58 > bestScore) {
                bestScore = dist58;
                bestDir = dir58;
                bestEstLoc = loc58;;
            }
        }
        
        if (value21 < 1000000) { // BFS has found path here
            double dist21 = (initialDist - Math.sqrt(loc21.distanceSquaredTo(target))) / value21;
            if (dist21 > bestScore) {
                bestScore = dist21;
                bestDir = dir21;
                bestEstLoc = loc21;;
            }
        }
        
        if (value23 < 1000000) { // BFS has found path here
            double dist23 = (initialDist - Math.sqrt(loc23.distanceSquaredTo(target))) / value23;
            if (dist23 > bestScore) {
                bestScore = dist23;
                bestDir = dir23;
                bestEstLoc = loc23;;
            }
        }
        
        if (value29 < 1000000) { // BFS has found path here
            double dist29 = (initialDist - Math.sqrt(loc29.distanceSquaredTo(target))) / value29;
            if (dist29 > bestScore) {
                bestScore = dist29;
                bestDir = dir29;
                bestEstLoc = loc29;;
            }
        }
        
        if (value33 < 1000000) { // BFS has found path here
            double dist33 = (initialDist - Math.sqrt(loc33.distanceSquaredTo(target))) / value33;
            if (dist33 > bestScore) {
                bestScore = dist33;
                bestDir = dir33;
                bestEstLoc = loc33;;
            }
        }
        
        if (value47 < 1000000) { // BFS has found path here
            double dist47 = (initialDist - Math.sqrt(loc47.distanceSquaredTo(target))) / value47;
            if (dist47 > bestScore) {
                bestScore = dist47;
                bestDir = dir47;
                bestEstLoc = loc47;;
            }
        }
        
        if (value51 < 1000000) { // BFS has found path here
            double dist51 = (initialDist - Math.sqrt(loc51.distanceSquaredTo(target))) / value51;
            if (dist51 > bestScore) {
                bestScore = dist51;
                bestDir = dir51;
                bestEstLoc = loc51;;
            }
        }
        
        if (value57 < 1000000) { // BFS has found path here
            double dist57 = (initialDist - Math.sqrt(loc57.distanceSquaredTo(target))) / value57;
            if (dist57 > bestScore) {
                bestScore = dist57;
                bestDir = dir57;
                bestEstLoc = loc57;;
            }
        }
        
        if (value59 < 1000000) { // BFS has found path here
            double dist59 = (initialDist - Math.sqrt(loc59.distanceSquaredTo(target))) / value59;
            if (dist59 > bestScore) {
                bestScore = dist59;
                bestDir = dir59;
                bestEstLoc = loc59;;
            }
        }
        
        if (value20 < 1000000) { // BFS has found path here
            double dist20 = (initialDist - Math.sqrt(loc20.distanceSquaredTo(target))) / value20;
            if (dist20 > bestScore) {
                bestScore = dist20;
                bestDir = dir20;
                bestEstLoc = loc20;;
            }
        }
        
        if (value24 < 1000000) { // BFS has found path here
            double dist24 = (initialDist - Math.sqrt(loc24.distanceSquaredTo(target))) / value24;
            if (dist24 > bestScore) {
                bestScore = dist24;
                bestDir = dir24;
                bestEstLoc = loc24;;
            }
        }
        
        if (value56 < 1000000) { // BFS has found path here
            double dist56 = (initialDist - Math.sqrt(loc56.distanceSquaredTo(target))) / value56;
            if (dist56 > bestScore) {
                bestScore = dist56;
                bestDir = dir56;
                bestEstLoc = loc56;;
            }
        }
        
        if (value60 < 1000000) { // BFS has found path here
            double dist60 = (initialDist - Math.sqrt(loc60.distanceSquaredTo(target))) / value60;
            if (dist60 > bestScore) {
                bestScore = dist60;
                bestDir = dir60;
                bestEstLoc = loc60;;
            }
        }
        
        if (value13 < 1000000) { // BFS has found path here
            double dist13 = (initialDist - Math.sqrt(loc13.distanceSquaredTo(target))) / value13;
            if (dist13 > bestScore) {
                bestScore = dist13;
                bestDir = dir13;
                bestEstLoc = loc13;;
            }
        }
        
        if (value37 < 1000000) { // BFS has found path here
            double dist37 = (initialDist - Math.sqrt(loc37.distanceSquaredTo(target))) / value37;
            if (dist37 > bestScore) {
                bestScore = dist37;
                bestDir = dir37;
                bestEstLoc = loc37;;
            }
        }
        
        if (value43 < 1000000) { // BFS has found path here
            double dist43 = (initialDist - Math.sqrt(loc43.distanceSquaredTo(target))) / value43;
            if (dist43 > bestScore) {
                bestScore = dist43;
                bestDir = dir43;
                bestEstLoc = loc43;;
            }
        }
        
        if (value67 < 1000000) { // BFS has found path here
            double dist67 = (initialDist - Math.sqrt(loc67.distanceSquaredTo(target))) / value67;
            if (dist67 > bestScore) {
                bestScore = dist67;
                bestDir = dir67;
                bestEstLoc = loc67;;
            }
        }
        
        if (value12 < 1000000) { // BFS has found path here
            double dist12 = (initialDist - Math.sqrt(loc12.distanceSquaredTo(target))) / value12;
            if (dist12 > bestScore) {
                bestScore = dist12;
                bestDir = dir12;
                bestEstLoc = loc12;;
            }
        }
        
        if (value14 < 1000000) { // BFS has found path here
            double dist14 = (initialDist - Math.sqrt(loc14.distanceSquaredTo(target))) / value14;
            if (dist14 > bestScore) {
                bestScore = dist14;
                bestDir = dir14;
                bestEstLoc = loc14;;
            }
        }
        
        if (value28 < 1000000) { // BFS has found path here
            double dist28 = (initialDist - Math.sqrt(loc28.distanceSquaredTo(target))) / value28;
            if (dist28 > bestScore) {
                bestScore = dist28;
                bestDir = dir28;
                bestEstLoc = loc28;;
            }
        }
        
        if (value34 < 1000000) { // BFS has found path here
            double dist34 = (initialDist - Math.sqrt(loc34.distanceSquaredTo(target))) / value34;
            if (dist34 > bestScore) {
                bestScore = dist34;
                bestDir = dir34;
                bestEstLoc = loc34;;
            }
        }
        
        if (value46 < 1000000) { // BFS has found path here
            double dist46 = (initialDist - Math.sqrt(loc46.distanceSquaredTo(target))) / value46;
            if (dist46 > bestScore) {
                bestScore = dist46;
                bestDir = dir46;
                bestEstLoc = loc46;;
            }
        }
        
        if (value52 < 1000000) { // BFS has found path here
            double dist52 = (initialDist - Math.sqrt(loc52.distanceSquaredTo(target))) / value52;
            if (dist52 > bestScore) {
                bestScore = dist52;
                bestDir = dir52;
                bestEstLoc = loc52;;
            }
        }
        
        if (value66 < 1000000) { // BFS has found path here
            double dist66 = (initialDist - Math.sqrt(loc66.distanceSquaredTo(target))) / value66;
            if (dist66 > bestScore) {
                bestScore = dist66;
                bestDir = dir66;
                bestEstLoc = loc66;;
            }
        }
        
        if (value68 < 1000000) { // BFS has found path here
            double dist68 = (initialDist - Math.sqrt(loc68.distanceSquaredTo(target))) / value68;
            if (dist68 > bestScore) {
                bestScore = dist68;
                bestDir = dir68;
                bestEstLoc = loc68;;
            }
        }
        
        if (value11 < 1000000) { // BFS has found path here
            double dist11 = (initialDist - Math.sqrt(loc11.distanceSquaredTo(target))) / value11;
            if (dist11 > bestScore) {
                bestScore = dist11;
                bestDir = dir11;
                bestEstLoc = loc11;;
            }
        }
        
        if (value15 < 1000000) { // BFS has found path here
            double dist15 = (initialDist - Math.sqrt(loc15.distanceSquaredTo(target))) / value15;
            if (dist15 > bestScore) {
                bestScore = dist15;
                bestDir = dir15;
                bestEstLoc = loc15;;
            }
        }
        
        if (value19 < 1000000) { // BFS has found path here
            double dist19 = (initialDist - Math.sqrt(loc19.distanceSquaredTo(target))) / value19;
            if (dist19 > bestScore) {
                bestScore = dist19;
                bestDir = dir19;
                bestEstLoc = loc19;;
            }
        }
        
        if (value25 < 1000000) { // BFS has found path here
            double dist25 = (initialDist - Math.sqrt(loc25.distanceSquaredTo(target))) / value25;
            if (dist25 > bestScore) {
                bestScore = dist25;
                bestDir = dir25;
                bestEstLoc = loc25;;
            }
        }
        
        if (value55 < 1000000) { // BFS has found path here
            double dist55 = (initialDist - Math.sqrt(loc55.distanceSquaredTo(target))) / value55;
            if (dist55 > bestScore) {
                bestScore = dist55;
                bestDir = dir55;
                bestEstLoc = loc55;;
            }
        }
        
        if (value61 < 1000000) { // BFS has found path here
            double dist61 = (initialDist - Math.sqrt(loc61.distanceSquaredTo(target))) / value61;
            if (dist61 > bestScore) {
                bestScore = dist61;
                bestDir = dir61;
                bestEstLoc = loc61;;
            }
        }
        
        if (value65 < 1000000) { // BFS has found path here
            double dist65 = (initialDist - Math.sqrt(loc65.distanceSquaredTo(target))) / value65;
            if (dist65 > bestScore) {
                bestScore = dist65;
                bestDir = dir65;
                bestEstLoc = loc65;;
            }
        }
        
        if (value69 < 1000000) { // BFS has found path here
            double dist69 = (initialDist - Math.sqrt(loc69.distanceSquaredTo(target))) / value69;
            if (dist69 > bestScore) {
                bestScore = dist69;
                bestDir = dir69;
                bestEstLoc = loc69;;
            }
        }
        
        if (value4 < 1000000) { // BFS has found path here
            double dist4 = (initialDist - Math.sqrt(loc4.distanceSquaredTo(target))) / value4;
            if (dist4 > bestScore) {
                bestScore = dist4;
                bestDir = dir4;
                bestEstLoc = loc4;;
            }
        }
        
        if (value36 < 1000000) { // BFS has found path here
            double dist36 = (initialDist - Math.sqrt(loc36.distanceSquaredTo(target))) / value36;
            if (dist36 > bestScore) {
                bestScore = dist36;
                bestDir = dir36;
                bestEstLoc = loc36;;
            }
        }
        
        if (value44 < 1000000) { // BFS has found path here
            double dist44 = (initialDist - Math.sqrt(loc44.distanceSquaredTo(target))) / value44;
            if (dist44 > bestScore) {
                bestScore = dist44;
                bestDir = dir44;
                bestEstLoc = loc44;;
            }
        }
        
        if (value76 < 1000000) { // BFS has found path here
            double dist76 = (initialDist - Math.sqrt(loc76.distanceSquaredTo(target))) / value76;
            if (dist76 > bestScore) {
                bestScore = dist76;
                bestDir = dir76;
                bestEstLoc = loc76;;
            }
        }
        
        if (value3 < 1000000) { // BFS has found path here
            double dist3 = (initialDist - Math.sqrt(loc3.distanceSquaredTo(target))) / value3;
            if (dist3 > bestScore) {
                bestScore = dist3;
                bestDir = dir3;
                bestEstLoc = loc3;;
            }
        }
        
        if (value5 < 1000000) { // BFS has found path here
            double dist5 = (initialDist - Math.sqrt(loc5.distanceSquaredTo(target))) / value5;
            if (dist5 > bestScore) {
                bestScore = dist5;
                bestDir = dir5;
                bestEstLoc = loc5;;
            }
        }
        
        if (value27 < 1000000) { // BFS has found path here
            double dist27 = (initialDist - Math.sqrt(loc27.distanceSquaredTo(target))) / value27;
            if (dist27 > bestScore) {
                bestScore = dist27;
                bestDir = dir27;
                bestEstLoc = loc27;;
            }
        }
        
        if (value35 < 1000000) { // BFS has found path here
            double dist35 = (initialDist - Math.sqrt(loc35.distanceSquaredTo(target))) / value35;
            if (dist35 > bestScore) {
                bestScore = dist35;
                bestDir = dir35;
                bestEstLoc = loc35;;
            }
        }
        
        if (value45 < 1000000) { // BFS has found path here
            double dist45 = (initialDist - Math.sqrt(loc45.distanceSquaredTo(target))) / value45;
            if (dist45 > bestScore) {
                bestScore = dist45;
                bestDir = dir45;
                bestEstLoc = loc45;;
            }
        }
        
        if (value53 < 1000000) { // BFS has found path here
            double dist53 = (initialDist - Math.sqrt(loc53.distanceSquaredTo(target))) / value53;
            if (dist53 > bestScore) {
                bestScore = dist53;
                bestDir = dir53;
                bestEstLoc = loc53;;
            }
        }
        
        if (value75 < 1000000) { // BFS has found path here
            double dist75 = (initialDist - Math.sqrt(loc75.distanceSquaredTo(target))) / value75;
            if (dist75 > bestScore) {
                bestScore = dist75;
                bestDir = dir75;
                bestEstLoc = loc75;;
            }
        }
        
        if (value77 < 1000000) { // BFS has found path here
            double dist77 = (initialDist - Math.sqrt(loc77.distanceSquaredTo(target))) / value77;
            if (dist77 > bestScore) {
                bestScore = dist77;
                bestDir = dir77;
                bestEstLoc = loc77;;
            }
        }
        
        if (value10 < 1000000) { // BFS has found path here
            double dist10 = (initialDist - Math.sqrt(loc10.distanceSquaredTo(target))) / value10;
            if (dist10 > bestScore) {
                bestScore = dist10;
                bestDir = dir10;
                bestEstLoc = loc10;;
            }
        }
        
        if (value16 < 1000000) { // BFS has found path here
            double dist16 = (initialDist - Math.sqrt(loc16.distanceSquaredTo(target))) / value16;
            if (dist16 > bestScore) {
                bestScore = dist16;
                bestDir = dir16;
                bestEstLoc = loc16;;
            }
        }
        
        if (value64 < 1000000) { // BFS has found path here
            double dist64 = (initialDist - Math.sqrt(loc64.distanceSquaredTo(target))) / value64;
            if (dist64 > bestScore) {
                bestScore = dist64;
                bestDir = dir64;
                bestEstLoc = loc64;;
            }
        }
        
        if (value70 < 1000000) { // BFS has found path here
            double dist70 = (initialDist - Math.sqrt(loc70.distanceSquaredTo(target))) / value70;
            if (dist70 > bestScore) {
                bestScore = dist70;
                bestDir = dir70;
                bestEstLoc = loc70;;
            }
        }
        
        if (value2 < 1000000) { // BFS has found path here
            double dist2 = (initialDist - Math.sqrt(loc2.distanceSquaredTo(target))) / value2;
            if (dist2 > bestScore) {
                bestScore = dist2;
                bestDir = dir2;
                bestEstLoc = loc2;;
            }
        }
        
        if (value6 < 1000000) { // BFS has found path here
            double dist6 = (initialDist - Math.sqrt(loc6.distanceSquaredTo(target))) / value6;
            if (dist6 > bestScore) {
                bestScore = dist6;
                bestDir = dir6;
                bestEstLoc = loc6;;
            }
        }
        
        if (value18 < 1000000) { // BFS has found path here
            double dist18 = (initialDist - Math.sqrt(loc18.distanceSquaredTo(target))) / value18;
            if (dist18 > bestScore) {
                bestScore = dist18;
                bestDir = dir18;
                bestEstLoc = loc18;;
            }
        }
        
        if (value26 < 1000000) { // BFS has found path here
            double dist26 = (initialDist - Math.sqrt(loc26.distanceSquaredTo(target))) / value26;
            if (dist26 > bestScore) {
                bestScore = dist26;
                bestDir = dir26;
                bestEstLoc = loc26;;
            }
        }
        
        if (value54 < 1000000) { // BFS has found path here
            double dist54 = (initialDist - Math.sqrt(loc54.distanceSquaredTo(target))) / value54;
            if (dist54 > bestScore) {
                bestScore = dist54;
                bestDir = dir54;
                bestEstLoc = loc54;;
            }
        }
        
        if (value62 < 1000000) { // BFS has found path here
            double dist62 = (initialDist - Math.sqrt(loc62.distanceSquaredTo(target))) / value62;
            if (dist62 > bestScore) {
                bestScore = dist62;
                bestDir = dir62;
                bestEstLoc = loc62;;
            }
        }
        
        if (value74 < 1000000) { // BFS has found path here
            double dist74 = (initialDist - Math.sqrt(loc74.distanceSquaredTo(target))) / value74;
            if (dist74 > bestScore) {
                bestScore = dist74;
                bestDir = dir74;
                bestEstLoc = loc74;;
            }
        }
        
        if (value78 < 1000000) { // BFS has found path here
            double dist78 = (initialDist - Math.sqrt(loc78.distanceSquaredTo(target))) / value78;
            if (dist78 > bestScore) {
                bestScore = dist78;
                bestDir = dir78;
                bestEstLoc = loc78;;
            }
        }
        
        */

        int bestScore = 1000000;
        int score = 0;
        MapLocation bestEstLoc = null;
        if (value40 < 1000000) { // BFS has found path here
            int dist40 = loc40.distanceSquaredTo(target);
            if (dist40 < bestScore) {
                bestScore = dist40;
                bestDir = dir40;
                bestEstLoc = loc40;;
            }
        }
        
        if (value31 < 1000000) { // BFS has found path here
            int dist31 = loc31.distanceSquaredTo(target);
            if (dist31 < bestScore) {
                bestScore = dist31;
                bestDir = dir31;
                bestEstLoc = loc31;;
            }
        }
        
        if (value39 < 1000000) { // BFS has found path here
            int dist39 = loc39.distanceSquaredTo(target);
            if (dist39 < bestScore) {
                bestScore = dist39;
                bestDir = dir39;
                bestEstLoc = loc39;;
            }
        }
        
        if (value41 < 1000000) { // BFS has found path here
            int dist41 = loc41.distanceSquaredTo(target);
            if (dist41 < bestScore) {
                bestScore = dist41;
                bestDir = dir41;
                bestEstLoc = loc41;;
            }
        }
        
        if (value49 < 1000000) { // BFS has found path here
            int dist49 = loc49.distanceSquaredTo(target);
            if (dist49 < bestScore) {
                bestScore = dist49;
                bestDir = dir49;
                bestEstLoc = loc49;;
            }
        }
        
        if (value30 < 1000000) { // BFS has found path here
            int dist30 = loc30.distanceSquaredTo(target);
            if (dist30 < bestScore) {
                bestScore = dist30;
                bestDir = dir30;
                bestEstLoc = loc30;;
            }
        }
        
        if (value32 < 1000000) { // BFS has found path here
            int dist32 = loc32.distanceSquaredTo(target);
            if (dist32 < bestScore) {
                bestScore = dist32;
                bestDir = dir32;
                bestEstLoc = loc32;;
            }
        }
        
        if (value48 < 1000000) { // BFS has found path here
            int dist48 = loc48.distanceSquaredTo(target);
            if (dist48 < bestScore) {
                bestScore = dist48;
                bestDir = dir48;
                bestEstLoc = loc48;;
            }
        }
        
        if (value50 < 1000000) { // BFS has found path here
            int dist50 = loc50.distanceSquaredTo(target);
            if (dist50 < bestScore) {
                bestScore = dist50;
                bestDir = dir50;
                bestEstLoc = loc50;;
            }
        }
        
        if (value22 < 1000000) { // BFS has found path here
            int dist22 = loc22.distanceSquaredTo(target);
            if (dist22 < bestScore) {
                bestScore = dist22;
                bestDir = dir22;
                bestEstLoc = loc22;;
            }
        }
        
        if (value38 < 1000000) { // BFS has found path here
            int dist38 = loc38.distanceSquaredTo(target);
            if (dist38 < bestScore) {
                bestScore = dist38;
                bestDir = dir38;
                bestEstLoc = loc38;;
            }
        }
        
        if (value42 < 1000000) { // BFS has found path here
            int dist42 = loc42.distanceSquaredTo(target);
            if (dist42 < bestScore) {
                bestScore = dist42;
                bestDir = dir42;
                bestEstLoc = loc42;;
            }
        }
        
        if (value58 < 1000000) { // BFS has found path here
            int dist58 = loc58.distanceSquaredTo(target);
            if (dist58 < bestScore) {
                bestScore = dist58;
                bestDir = dir58;
                bestEstLoc = loc58;;
            }
        }
        
        if (value21 < 1000000) { // BFS has found path here
            int dist21 = loc21.distanceSquaredTo(target);
            if (dist21 < bestScore) {
                bestScore = dist21;
                bestDir = dir21;
                bestEstLoc = loc21;;
            }
        }
        
        if (value23 < 1000000) { // BFS has found path here
            int dist23 = loc23.distanceSquaredTo(target);
            if (dist23 < bestScore) {
                bestScore = dist23;
                bestDir = dir23;
                bestEstLoc = loc23;;
            }
        }
        
        if (value29 < 1000000) { // BFS has found path here
            int dist29 = loc29.distanceSquaredTo(target);
            if (dist29 < bestScore) {
                bestScore = dist29;
                bestDir = dir29;
                bestEstLoc = loc29;;
            }
        }
        
        if (value33 < 1000000) { // BFS has found path here
            int dist33 = loc33.distanceSquaredTo(target);
            if (dist33 < bestScore) {
                bestScore = dist33;
                bestDir = dir33;
                bestEstLoc = loc33;;
            }
        }
        
        if (value47 < 1000000) { // BFS has found path here
            int dist47 = loc47.distanceSquaredTo(target);
            if (dist47 < bestScore) {
                bestScore = dist47;
                bestDir = dir47;
                bestEstLoc = loc47;;
            }
        }
        
        if (value51 < 1000000) { // BFS has found path here
            int dist51 = loc51.distanceSquaredTo(target);
            if (dist51 < bestScore) {
                bestScore = dist51;
                bestDir = dir51;
                bestEstLoc = loc51;;
            }
        }
        
        if (value57 < 1000000) { // BFS has found path here
            int dist57 = loc57.distanceSquaredTo(target);
            if (dist57 < bestScore) {
                bestScore = dist57;
                bestDir = dir57;
                bestEstLoc = loc57;;
            }
        }
        
        if (value59 < 1000000) { // BFS has found path here
            int dist59 = loc59.distanceSquaredTo(target);
            if (dist59 < bestScore) {
                bestScore = dist59;
                bestDir = dir59;
                bestEstLoc = loc59;;
            }
        }
        
        if (value20 < 1000000) { // BFS has found path here
            int dist20 = loc20.distanceSquaredTo(target);
            if (dist20 < bestScore) {
                bestScore = dist20;
                bestDir = dir20;
                bestEstLoc = loc20;;
            }
        }
        
        if (value24 < 1000000) { // BFS has found path here
            int dist24 = loc24.distanceSquaredTo(target);
            if (dist24 < bestScore) {
                bestScore = dist24;
                bestDir = dir24;
                bestEstLoc = loc24;;
            }
        }
        
        if (value56 < 1000000) { // BFS has found path here
            int dist56 = loc56.distanceSquaredTo(target);
            if (dist56 < bestScore) {
                bestScore = dist56;
                bestDir = dir56;
                bestEstLoc = loc56;;
            }
        }
        
        if (value60 < 1000000) { // BFS has found path here
            int dist60 = loc60.distanceSquaredTo(target);
            if (dist60 < bestScore) {
                bestScore = dist60;
                bestDir = dir60;
                bestEstLoc = loc60;;
            }
        }
        
        if (value13 < 1000000) { // BFS has found path here
            int dist13 = loc13.distanceSquaredTo(target);
            if (dist13 < bestScore) {
                bestScore = dist13;
                bestDir = dir13;
                bestEstLoc = loc13;;
            }
        }
        
        if (value37 < 1000000) { // BFS has found path here
            int dist37 = loc37.distanceSquaredTo(target);
            if (dist37 < bestScore) {
                bestScore = dist37;
                bestDir = dir37;
                bestEstLoc = loc37;;
            }
        }
        
        if (value43 < 1000000) { // BFS has found path here
            int dist43 = loc43.distanceSquaredTo(target);
            if (dist43 < bestScore) {
                bestScore = dist43;
                bestDir = dir43;
                bestEstLoc = loc43;;
            }
        }
        
        if (value67 < 1000000) { // BFS has found path here
            int dist67 = loc67.distanceSquaredTo(target);
            if (dist67 < bestScore) {
                bestScore = dist67;
                bestDir = dir67;
                bestEstLoc = loc67;;
            }
        }
        
        if (value12 < 1000000) { // BFS has found path here
            int dist12 = loc12.distanceSquaredTo(target);
            if (dist12 < bestScore) {
                bestScore = dist12;
                bestDir = dir12;
                bestEstLoc = loc12;;
            }
        }
        
        if (value14 < 1000000) { // BFS has found path here
            int dist14 = loc14.distanceSquaredTo(target);
            if (dist14 < bestScore) {
                bestScore = dist14;
                bestDir = dir14;
                bestEstLoc = loc14;;
            }
        }
        
        if (value28 < 1000000) { // BFS has found path here
            int dist28 = loc28.distanceSquaredTo(target);
            if (dist28 < bestScore) {
                bestScore = dist28;
                bestDir = dir28;
                bestEstLoc = loc28;;
            }
        }
        
        if (value34 < 1000000) { // BFS has found path here
            int dist34 = loc34.distanceSquaredTo(target);
            if (dist34 < bestScore) {
                bestScore = dist34;
                bestDir = dir34;
                bestEstLoc = loc34;;
            }
        }
        
        if (value46 < 1000000) { // BFS has found path here
            int dist46 = loc46.distanceSquaredTo(target);
            if (dist46 < bestScore) {
                bestScore = dist46;
                bestDir = dir46;
                bestEstLoc = loc46;;
            }
        }
        
        if (value52 < 1000000) { // BFS has found path here
            int dist52 = loc52.distanceSquaredTo(target);
            if (dist52 < bestScore) {
                bestScore = dist52;
                bestDir = dir52;
                bestEstLoc = loc52;;
            }
        }
        
        if (value66 < 1000000) { // BFS has found path here
            int dist66 = loc66.distanceSquaredTo(target);
            if (dist66 < bestScore) {
                bestScore = dist66;
                bestDir = dir66;
                bestEstLoc = loc66;;
            }
        }
        
        if (value68 < 1000000) { // BFS has found path here
            int dist68 = loc68.distanceSquaredTo(target);
            if (dist68 < bestScore) {
                bestScore = dist68;
                bestDir = dir68;
                bestEstLoc = loc68;;
            }
        }
        
        if (value11 < 1000000) { // BFS has found path here
            int dist11 = loc11.distanceSquaredTo(target);
            if (dist11 < bestScore) {
                bestScore = dist11;
                bestDir = dir11;
                bestEstLoc = loc11;;
            }
        }
        
        if (value15 < 1000000) { // BFS has found path here
            int dist15 = loc15.distanceSquaredTo(target);
            if (dist15 < bestScore) {
                bestScore = dist15;
                bestDir = dir15;
                bestEstLoc = loc15;;
            }
        }
        
        if (value19 < 1000000) { // BFS has found path here
            int dist19 = loc19.distanceSquaredTo(target);
            if (dist19 < bestScore) {
                bestScore = dist19;
                bestDir = dir19;
                bestEstLoc = loc19;;
            }
        }
        
        if (value25 < 1000000) { // BFS has found path here
            int dist25 = loc25.distanceSquaredTo(target);
            if (dist25 < bestScore) {
                bestScore = dist25;
                bestDir = dir25;
                bestEstLoc = loc25;;
            }
        }
        
        if (value55 < 1000000) { // BFS has found path here
            int dist55 = loc55.distanceSquaredTo(target);
            if (dist55 < bestScore) {
                bestScore = dist55;
                bestDir = dir55;
                bestEstLoc = loc55;;
            }
        }
        
        if (value61 < 1000000) { // BFS has found path here
            int dist61 = loc61.distanceSquaredTo(target);
            if (dist61 < bestScore) {
                bestScore = dist61;
                bestDir = dir61;
                bestEstLoc = loc61;;
            }
        }
        
        if (value65 < 1000000) { // BFS has found path here
            int dist65 = loc65.distanceSquaredTo(target);
            if (dist65 < bestScore) {
                bestScore = dist65;
                bestDir = dir65;
                bestEstLoc = loc65;;
            }
        }
        
        if (value69 < 1000000) { // BFS has found path here
            int dist69 = loc69.distanceSquaredTo(target);
            if (dist69 < bestScore) {
                bestScore = dist69;
                bestDir = dir69;
                bestEstLoc = loc69;;
            }
        }
        
        if (value4 < 1000000) { // BFS has found path here
            int dist4 = loc4.distanceSquaredTo(target);
            if (dist4 < bestScore) {
                bestScore = dist4;
                bestDir = dir4;
                bestEstLoc = loc4;;
            }
        }
        
        if (value36 < 1000000) { // BFS has found path here
            int dist36 = loc36.distanceSquaredTo(target);
            if (dist36 < bestScore) {
                bestScore = dist36;
                bestDir = dir36;
                bestEstLoc = loc36;;
            }
        }
        
        if (value44 < 1000000) { // BFS has found path here
            int dist44 = loc44.distanceSquaredTo(target);
            if (dist44 < bestScore) {
                bestScore = dist44;
                bestDir = dir44;
                bestEstLoc = loc44;;
            }
        }
        
        if (value76 < 1000000) { // BFS has found path here
            int dist76 = loc76.distanceSquaredTo(target);
            if (dist76 < bestScore) {
                bestScore = dist76;
                bestDir = dir76;
                bestEstLoc = loc76;;
            }
        }
        
        if (value3 < 1000000) { // BFS has found path here
            int dist3 = loc3.distanceSquaredTo(target);
            if (dist3 < bestScore) {
                bestScore = dist3;
                bestDir = dir3;
                bestEstLoc = loc3;;
            }
        }
        
        if (value5 < 1000000) { // BFS has found path here
            int dist5 = loc5.distanceSquaredTo(target);
            if (dist5 < bestScore) {
                bestScore = dist5;
                bestDir = dir5;
                bestEstLoc = loc5;;
            }
        }
        
        if (value27 < 1000000) { // BFS has found path here
            int dist27 = loc27.distanceSquaredTo(target);
            if (dist27 < bestScore) {
                bestScore = dist27;
                bestDir = dir27;
                bestEstLoc = loc27;;
            }
        }
        
        if (value35 < 1000000) { // BFS has found path here
            int dist35 = loc35.distanceSquaredTo(target);
            if (dist35 < bestScore) {
                bestScore = dist35;
                bestDir = dir35;
                bestEstLoc = loc35;;
            }
        }
        
        if (value45 < 1000000) { // BFS has found path here
            int dist45 = loc45.distanceSquaredTo(target);
            if (dist45 < bestScore) {
                bestScore = dist45;
                bestDir = dir45;
                bestEstLoc = loc45;;
            }
        }
        
        if (value53 < 1000000) { // BFS has found path here
            int dist53 = loc53.distanceSquaredTo(target);
            if (dist53 < bestScore) {
                bestScore = dist53;
                bestDir = dir53;
                bestEstLoc = loc53;;
            }
        }
        
        if (value75 < 1000000) { // BFS has found path here
            int dist75 = loc75.distanceSquaredTo(target);
            if (dist75 < bestScore) {
                bestScore = dist75;
                bestDir = dir75;
                bestEstLoc = loc75;;
            }
        }
        
        if (value77 < 1000000) { // BFS has found path here
            int dist77 = loc77.distanceSquaredTo(target);
            if (dist77 < bestScore) {
                bestScore = dist77;
                bestDir = dir77;
                bestEstLoc = loc77;;
            }
        }
        
        if (value10 < 1000000) { // BFS has found path here
            int dist10 = loc10.distanceSquaredTo(target);
            if (dist10 < bestScore) {
                bestScore = dist10;
                bestDir = dir10;
                bestEstLoc = loc10;;
            }
        }
        
        if (value16 < 1000000) { // BFS has found path here
            int dist16 = loc16.distanceSquaredTo(target);
            if (dist16 < bestScore) {
                bestScore = dist16;
                bestDir = dir16;
                bestEstLoc = loc16;;
            }
        }
        
        if (value64 < 1000000) { // BFS has found path here
            int dist64 = loc64.distanceSquaredTo(target);
            if (dist64 < bestScore) {
                bestScore = dist64;
                bestDir = dir64;
                bestEstLoc = loc64;;
            }
        }
        
        if (value70 < 1000000) { // BFS has found path here
            int dist70 = loc70.distanceSquaredTo(target);
            if (dist70 < bestScore) {
                bestScore = dist70;
                bestDir = dir70;
                bestEstLoc = loc70;;
            }
        }
        
        if (value2 < 1000000) { // BFS has found path here
            int dist2 = loc2.distanceSquaredTo(target);
            if (dist2 < bestScore) {
                bestScore = dist2;
                bestDir = dir2;
                bestEstLoc = loc2;;
            }
        }
        
        if (value6 < 1000000) { // BFS has found path here
            int dist6 = loc6.distanceSquaredTo(target);
            if (dist6 < bestScore) {
                bestScore = dist6;
                bestDir = dir6;
                bestEstLoc = loc6;;
            }
        }
        
        if (value18 < 1000000) { // BFS has found path here
            int dist18 = loc18.distanceSquaredTo(target);
            if (dist18 < bestScore) {
                bestScore = dist18;
                bestDir = dir18;
                bestEstLoc = loc18;;
            }
        }
        
        if (value26 < 1000000) { // BFS has found path here
            int dist26 = loc26.distanceSquaredTo(target);
            if (dist26 < bestScore) {
                bestScore = dist26;
                bestDir = dir26;
                bestEstLoc = loc26;;
            }
        }
        
        if (value54 < 1000000) { // BFS has found path here
            int dist54 = loc54.distanceSquaredTo(target);
            if (dist54 < bestScore) {
                bestScore = dist54;
                bestDir = dir54;
                bestEstLoc = loc54;;
            }
        }
        
        if (value62 < 1000000) { // BFS has found path here
            int dist62 = loc62.distanceSquaredTo(target);
            if (dist62 < bestScore) {
                bestScore = dist62;
                bestDir = dir62;
                bestEstLoc = loc62;;
            }
        }
        
        if (value74 < 1000000) { // BFS has found path here
            int dist74 = loc74.distanceSquaredTo(target);
            if (dist74 < bestScore) {
                bestScore = dist74;
                bestDir = dir74;
                bestEstLoc = loc74;;
            }
        }
        
        if (value78 < 1000000) { // BFS has found path here
            int dist78 = loc78.distanceSquaredTo(target);
            if (dist78 < bestScore) {
                bestScore = dist78;
                bestDir = dir78;
                bestEstLoc = loc78;;
            }
        }
        

        if(bestEstLoc != null) rc.setIndicatorDot(bestEstLoc, 255,255,0);
        return bestDir;
    }

    public static int getBFSValue(MapLocation target) throws GameActionException {        
        int dx = target.x - rc.getLocation().x;
        int dy = target.y - rc.getLocation().y;

        switch(dx) {
        case -4:
            switch(dy) {
            
                case -2: 
                    return value54;
                case -1: 
                    return value45;
                case 0: 
                    return value36;
                case 1: 
                    return value27;
                case 2: 
                    return value18;
            }
            break;
        case -3:
            switch(dy) {
            
                case -3: 
                    return value64;
                case -2: 
                    return value55;
                case -1: 
                    return value46;
                case 0: 
                    return value37;
                case 1: 
                    return value28;
                case 2: 
                    return value19;
                case 3: 
                    return value10;
            }
            break;
        case -2:
            switch(dy) {
            
                case -4: 
                    return value74;
                case -3: 
                    return value65;
                case -2: 
                    return value56;
                case -1: 
                    return value47;
                case 0: 
                    return value38;
                case 1: 
                    return value29;
                case 2: 
                    return value20;
                case 3: 
                    return value11;
                case 4: 
                    return value2;
            }
            break;
        case -1:
            switch(dy) {
            
                case -4: 
                    return value75;
                case -3: 
                    return value66;
                case -2: 
                    return value57;
                case -1: 
                    return value48;
                case 0: 
                    return value39;
                case 1: 
                    return value30;
                case 2: 
                    return value21;
                case 3: 
                    return value12;
                case 4: 
                    return value3;
            }
            break;
        case 0:
            switch(dy) {
            
                case -4: 
                    return value76;
                case -3: 
                    return value67;
                case -2: 
                    return value58;
                case -1: 
                    return value49;
                case 0: 
                    return value40;
                case 1: 
                    return value31;
                case 2: 
                    return value22;
                case 3: 
                    return value13;
                case 4: 
                    return value4;
            }
            break;
        case 1:
            switch(dy) {
            
                case -4: 
                    return value77;
                case -3: 
                    return value68;
                case -2: 
                    return value59;
                case -1: 
                    return value50;
                case 0: 
                    return value41;
                case 1: 
                    return value32;
                case 2: 
                    return value23;
                case 3: 
                    return value14;
                case 4: 
                    return value5;
            }
            break;
        case 2:
            switch(dy) {
            
                case -4: 
                    return value78;
                case -3: 
                    return value69;
                case -2: 
                    return value60;
                case -1: 
                    return value51;
                case 0: 
                    return value42;
                case 1: 
                    return value33;
                case 2: 
                    return value24;
                case 3: 
                    return value15;
                case 4: 
                    return value6;
            }
            break;
        case 3:
            switch(dy) {
            
                case -3: 
                    return value70;
                case -2: 
                    return value61;
                case -1: 
                    return value52;
                case 0: 
                    return value43;
                case 1: 
                    return value34;
                case 2: 
                    return value25;
                case 3: 
                    return value16;
            }
            break;
        case 4:
            switch(dy) {
            
                case -2: 
                    return value62;
                case -1: 
                    return value53;
                case 0: 
                    return value44;
                case 1: 
                    return value35;
                case 2: 
                    return value26;
            }
            break;
        
        }
        return 1000000;
    }

}