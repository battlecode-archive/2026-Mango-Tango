package current;
import battlecode.common.*;

public class PapaVision extends BaseRobot {

    

    // Local vision, dirtCount counts the number of dirt in a 3x3 grid, and 9999 if there is a wall
    static MapLocation loc121;
    static Direction dir121;
    static MapInfo map121;
    static int passability121;
    static int dirtCount121;
    static MapLocation loc122;
    static Direction dir122;
    static MapInfo map122;
    static int passability122;
    static int dirtCount122;
    static MapLocation loc123;
    static Direction dir123;
    static MapInfo map123;
    static int passability123;
    static int dirtCount123;
    static MapLocation loc124;
    static Direction dir124;
    static MapInfo map124;
    static int passability124;
    static int dirtCount124;
    static MapLocation loc125;
    static Direction dir125;
    static MapInfo map125;
    static int passability125;
    static int dirtCount125;
    static MapLocation loc126;
    static Direction dir126;
    static MapInfo map126;
    static int passability126;
    static int dirtCount126;
    static MapLocation loc127;
    static Direction dir127;
    static MapInfo map127;
    static int passability127;
    static int dirtCount127;
    static MapLocation loc128;
    static Direction dir128;
    static MapInfo map128;
    static int passability128;
    static int dirtCount128;
    static MapLocation loc129;
    static Direction dir129;
    static MapInfo map129;
    static int passability129;
    static int dirtCount129;
    static MapLocation loc130;
    static Direction dir130;
    static MapInfo map130;
    static int passability130;
    static int dirtCount130;
    static MapLocation loc131;
    static Direction dir131;
    static MapInfo map131;
    static int passability131;
    static int dirtCount131;
    static MapLocation loc132;
    static Direction dir132;
    static MapInfo map132;
    static int passability132;
    static int dirtCount132;
    static MapLocation loc133;
    static Direction dir133;
    static MapInfo map133;
    static int passability133;
    static int dirtCount133;
    static MapLocation loc134;
    static Direction dir134;
    static MapInfo map134;
    static int passability134;
    static int dirtCount134;
    static MapLocation loc110;
    static Direction dir110;
    static MapInfo map110;
    static int passability110;
    static int dirtCount110;
    static MapLocation loc99;
    static Direction dir99;
    static MapInfo map99;
    static int passability99;
    static int dirtCount99;
    static MapLocation loc88;
    static Direction dir88;
    static MapInfo map88;
    static int passability88;
    static int dirtCount88;
    static MapLocation loc77;
    static Direction dir77;
    static MapInfo map77;
    static int passability77;
    static int dirtCount77;
    static MapLocation loc66;
    static Direction dir66;
    static MapInfo map66;
    static int passability66;
    static int dirtCount66;
    static MapLocation loc55;
    static Direction dir55;
    static MapInfo map55;
    static int passability55;
    static int dirtCount55;
    static MapLocation loc44;
    static Direction dir44;
    static MapInfo map44;
    static int passability44;
    static int dirtCount44;
    static MapLocation loc33;
    static Direction dir33;
    static MapInfo map33;
    static int passability33;
    static int dirtCount33;
    static MapLocation loc22;
    static Direction dir22;
    static MapInfo map22;
    static int passability22;
    static int dirtCount22;
    static MapLocation loc11;
    static Direction dir11;
    static MapInfo map11;
    static int passability11;
    static int dirtCount11;
    static MapLocation loc0;
    static Direction dir0;
    static MapInfo map0;
    static int passability0;
    static int dirtCount0;
    static MapLocation loc135;
    static Direction dir135;
    static MapInfo map135;
    static int passability135;
    static int dirtCount135;
    static MapLocation loc136;
    static Direction dir136;
    static MapInfo map136;
    static int passability136;
    static int dirtCount136;
    static MapLocation loc111;
    static Direction dir111;
    static MapInfo map111;
    static int passability111;
    static int dirtCount111;
    static MapLocation loc100;
    static Direction dir100;
    static MapInfo map100;
    static int passability100;
    static int dirtCount100;
    static MapLocation loc89;
    static Direction dir89;
    static MapInfo map89;
    static int passability89;
    static int dirtCount89;
    static MapLocation loc78;
    static Direction dir78;
    static MapInfo map78;
    static int passability78;
    static int dirtCount78;
    static MapLocation loc67;
    static Direction dir67;
    static MapInfo map67;
    static int passability67;
    static int dirtCount67;
    static MapLocation loc56;
    static Direction dir56;
    static MapInfo map56;
    static int passability56;
    static int dirtCount56;
    static MapLocation loc45;
    static Direction dir45;
    static MapInfo map45;
    static int passability45;
    static int dirtCount45;
    static MapLocation loc34;
    static Direction dir34;
    static MapInfo map34;
    static int passability34;
    static int dirtCount34;
    static MapLocation loc23;
    static Direction dir23;
    static MapInfo map23;
    static int passability23;
    static int dirtCount23;
    static MapLocation loc12;
    static Direction dir12;
    static MapInfo map12;
    static int passability12;
    static int dirtCount12;
    static MapLocation loc1;
    static Direction dir1;
    static MapInfo map1;
    static int passability1;
    static int dirtCount1;
    static MapLocation loc137;
    static Direction dir137;
    static MapInfo map137;
    static int passability137;
    static int dirtCount137;
    static MapLocation loc138;
    static Direction dir138;
    static MapInfo map138;
    static int passability138;
    static int dirtCount138;
    static MapLocation loc112;
    static Direction dir112;
    static MapInfo map112;
    static int passability112;
    static int dirtCount112;
    static MapLocation loc101;
    static Direction dir101;
    static MapInfo map101;
    static int passability101;
    static int dirtCount101;
    static MapLocation loc90;
    static Direction dir90;
    static MapInfo map90;
    static int passability90;
    static int dirtCount90;
    static MapLocation loc79;
    static Direction dir79;
    static MapInfo map79;
    static int passability79;
    static int dirtCount79;
    static MapLocation loc68;
    static Direction dir68;
    static MapInfo map68;
    static int passability68;
    static int dirtCount68;
    static MapLocation loc57;
    static Direction dir57;
    static MapInfo map57;
    static int passability57;
    static int dirtCount57;
    static MapLocation loc46;
    static Direction dir46;
    static MapInfo map46;
    static int passability46;
    static int dirtCount46;
    static MapLocation loc35;
    static Direction dir35;
    static MapInfo map35;
    static int passability35;
    static int dirtCount35;
    static MapLocation loc24;
    static Direction dir24;
    static MapInfo map24;
    static int passability24;
    static int dirtCount24;
    static MapLocation loc13;
    static Direction dir13;
    static MapInfo map13;
    static int passability13;
    static int dirtCount13;
    static MapLocation loc2;
    static Direction dir2;
    static MapInfo map2;
    static int passability2;
    static int dirtCount2;
    static MapLocation loc139;
    static Direction dir139;
    static MapInfo map139;
    static int passability139;
    static int dirtCount139;
    static MapLocation loc140;
    static Direction dir140;
    static MapInfo map140;
    static int passability140;
    static int dirtCount140;
    static MapLocation loc113;
    static Direction dir113;
    static MapInfo map113;
    static int passability113;
    static int dirtCount113;
    static MapLocation loc102;
    static Direction dir102;
    static MapInfo map102;
    static int passability102;
    static int dirtCount102;
    static MapLocation loc91;
    static Direction dir91;
    static MapInfo map91;
    static int passability91;
    static int dirtCount91;
    static MapLocation loc80;
    static Direction dir80;
    static MapInfo map80;
    static int passability80;
    static int dirtCount80;
    static MapLocation loc69;
    static Direction dir69;
    static MapInfo map69;
    static int passability69;
    static int dirtCount69;
    static MapLocation loc58;
    static Direction dir58;
    static MapInfo map58;
    static int passability58;
    static int dirtCount58;
    static MapLocation loc47;
    static Direction dir47;
    static MapInfo map47;
    static int passability47;
    static int dirtCount47;
    static MapLocation loc36;
    static Direction dir36;
    static MapInfo map36;
    static int passability36;
    static int dirtCount36;
    static MapLocation loc25;
    static Direction dir25;
    static MapInfo map25;
    static int passability25;
    static int dirtCount25;
    static MapLocation loc14;
    static Direction dir14;
    static MapInfo map14;
    static int passability14;
    static int dirtCount14;
    static MapLocation loc3;
    static Direction dir3;
    static MapInfo map3;
    static int passability3;
    static int dirtCount3;
    static MapLocation loc141;
    static Direction dir141;
    static MapInfo map141;
    static int passability141;
    static int dirtCount141;
    static MapLocation loc142;
    static Direction dir142;
    static MapInfo map142;
    static int passability142;
    static int dirtCount142;
    static MapLocation loc114;
    static Direction dir114;
    static MapInfo map114;
    static int passability114;
    static int dirtCount114;
    static MapLocation loc103;
    static Direction dir103;
    static MapInfo map103;
    static int passability103;
    static int dirtCount103;
    static MapLocation loc92;
    static Direction dir92;
    static MapInfo map92;
    static int passability92;
    static int dirtCount92;
    static MapLocation loc81;
    static Direction dir81;
    static MapInfo map81;
    static int passability81;
    static int dirtCount81;
    static MapLocation loc70;
    static Direction dir70;
    static MapInfo map70;
    static int passability70;
    static int dirtCount70;
    static MapLocation loc59;
    static Direction dir59;
    static MapInfo map59;
    static int passability59;
    static int dirtCount59;
    static MapLocation loc48;
    static Direction dir48;
    static MapInfo map48;
    static int passability48;
    static int dirtCount48;
    static MapLocation loc37;
    static Direction dir37;
    static MapInfo map37;
    static int passability37;
    static int dirtCount37;
    static MapLocation loc26;
    static Direction dir26;
    static MapInfo map26;
    static int passability26;
    static int dirtCount26;
    static MapLocation loc15;
    static Direction dir15;
    static MapInfo map15;
    static int passability15;
    static int dirtCount15;
    static MapLocation loc4;
    static Direction dir4;
    static MapInfo map4;
    static int passability4;
    static int dirtCount4;
    static MapLocation loc143;
    static Direction dir143;
    static MapInfo map143;
    static int passability143;
    static int dirtCount143;
    static MapLocation loc144;
    static Direction dir144;
    static MapInfo map144;
    static int passability144;
    static int dirtCount144;
    static MapLocation loc115;
    static Direction dir115;
    static MapInfo map115;
    static int passability115;
    static int dirtCount115;
    static MapLocation loc104;
    static Direction dir104;
    static MapInfo map104;
    static int passability104;
    static int dirtCount104;
    static MapLocation loc93;
    static Direction dir93;
    static MapInfo map93;
    static int passability93;
    static int dirtCount93;
    static MapLocation loc82;
    static Direction dir82;
    static MapInfo map82;
    static int passability82;
    static int dirtCount82;
    static MapLocation loc71;
    static Direction dir71;
    static MapInfo map71;
    static int passability71;
    static int dirtCount71;
    static MapLocation loc60;
    static Direction dir60;
    static MapInfo map60;
    static int passability60;
    static int dirtCount60;
    static MapLocation loc49;
    static Direction dir49;
    static MapInfo map49;
    static int passability49;
    static int dirtCount49;
    static MapLocation loc38;
    static Direction dir38;
    static MapInfo map38;
    static int passability38;
    static int dirtCount38;
    static MapLocation loc27;
    static Direction dir27;
    static MapInfo map27;
    static int passability27;
    static int dirtCount27;
    static MapLocation loc16;
    static Direction dir16;
    static MapInfo map16;
    static int passability16;
    static int dirtCount16;
    static MapLocation loc5;
    static Direction dir5;
    static MapInfo map5;
    static int passability5;
    static int dirtCount5;
    static MapLocation loc145;
    static Direction dir145;
    static MapInfo map145;
    static int passability145;
    static int dirtCount145;
    static MapLocation loc146;
    static Direction dir146;
    static MapInfo map146;
    static int passability146;
    static int dirtCount146;
    static MapLocation loc116;
    static Direction dir116;
    static MapInfo map116;
    static int passability116;
    static int dirtCount116;
    static MapLocation loc105;
    static Direction dir105;
    static MapInfo map105;
    static int passability105;
    static int dirtCount105;
    static MapLocation loc94;
    static Direction dir94;
    static MapInfo map94;
    static int passability94;
    static int dirtCount94;
    static MapLocation loc83;
    static Direction dir83;
    static MapInfo map83;
    static int passability83;
    static int dirtCount83;
    static MapLocation loc72;
    static Direction dir72;
    static MapInfo map72;
    static int passability72;
    static int dirtCount72;
    static MapLocation loc61;
    static Direction dir61;
    static MapInfo map61;
    static int passability61;
    static int dirtCount61;
    static MapLocation loc50;
    static Direction dir50;
    static MapInfo map50;
    static int passability50;
    static int dirtCount50;
    static MapLocation loc39;
    static Direction dir39;
    static MapInfo map39;
    static int passability39;
    static int dirtCount39;
    static MapLocation loc28;
    static Direction dir28;
    static MapInfo map28;
    static int passability28;
    static int dirtCount28;
    static MapLocation loc17;
    static Direction dir17;
    static MapInfo map17;
    static int passability17;
    static int dirtCount17;
    static MapLocation loc6;
    static Direction dir6;
    static MapInfo map6;
    static int passability6;
    static int dirtCount6;
    static MapLocation loc147;
    static Direction dir147;
    static MapInfo map147;
    static int passability147;
    static int dirtCount147;
    static MapLocation loc148;
    static Direction dir148;
    static MapInfo map148;
    static int passability148;
    static int dirtCount148;
    static MapLocation loc117;
    static Direction dir117;
    static MapInfo map117;
    static int passability117;
    static int dirtCount117;
    static MapLocation loc106;
    static Direction dir106;
    static MapInfo map106;
    static int passability106;
    static int dirtCount106;
    static MapLocation loc95;
    static Direction dir95;
    static MapInfo map95;
    static int passability95;
    static int dirtCount95;
    static MapLocation loc84;
    static Direction dir84;
    static MapInfo map84;
    static int passability84;
    static int dirtCount84;
    static MapLocation loc73;
    static Direction dir73;
    static MapInfo map73;
    static int passability73;
    static int dirtCount73;
    static MapLocation loc62;
    static Direction dir62;
    static MapInfo map62;
    static int passability62;
    static int dirtCount62;
    static MapLocation loc51;
    static Direction dir51;
    static MapInfo map51;
    static int passability51;
    static int dirtCount51;
    static MapLocation loc40;
    static Direction dir40;
    static MapInfo map40;
    static int passability40;
    static int dirtCount40;
    static MapLocation loc29;
    static Direction dir29;
    static MapInfo map29;
    static int passability29;
    static int dirtCount29;
    static MapLocation loc18;
    static Direction dir18;
    static MapInfo map18;
    static int passability18;
    static int dirtCount18;
    static MapLocation loc7;
    static Direction dir7;
    static MapInfo map7;
    static int passability7;
    static int dirtCount7;
    static MapLocation loc149;
    static Direction dir149;
    static MapInfo map149;
    static int passability149;
    static int dirtCount149;
    static MapLocation loc150;
    static Direction dir150;
    static MapInfo map150;
    static int passability150;
    static int dirtCount150;
    static MapLocation loc118;
    static Direction dir118;
    static MapInfo map118;
    static int passability118;
    static int dirtCount118;
    static MapLocation loc107;
    static Direction dir107;
    static MapInfo map107;
    static int passability107;
    static int dirtCount107;
    static MapLocation loc96;
    static Direction dir96;
    static MapInfo map96;
    static int passability96;
    static int dirtCount96;
    static MapLocation loc85;
    static Direction dir85;
    static MapInfo map85;
    static int passability85;
    static int dirtCount85;
    static MapLocation loc74;
    static Direction dir74;
    static MapInfo map74;
    static int passability74;
    static int dirtCount74;
    static MapLocation loc63;
    static Direction dir63;
    static MapInfo map63;
    static int passability63;
    static int dirtCount63;
    static MapLocation loc52;
    static Direction dir52;
    static MapInfo map52;
    static int passability52;
    static int dirtCount52;
    static MapLocation loc41;
    static Direction dir41;
    static MapInfo map41;
    static int passability41;
    static int dirtCount41;
    static MapLocation loc30;
    static Direction dir30;
    static MapInfo map30;
    static int passability30;
    static int dirtCount30;
    static MapLocation loc19;
    static Direction dir19;
    static MapInfo map19;
    static int passability19;
    static int dirtCount19;
    static MapLocation loc8;
    static Direction dir8;
    static MapInfo map8;
    static int passability8;
    static int dirtCount8;
    static MapLocation loc151;
    static Direction dir151;
    static MapInfo map151;
    static int passability151;
    static int dirtCount151;
    static MapLocation loc152;
    static Direction dir152;
    static MapInfo map152;
    static int passability152;
    static int dirtCount152;
    static MapLocation loc119;
    static Direction dir119;
    static MapInfo map119;
    static int passability119;
    static int dirtCount119;
    static MapLocation loc108;
    static Direction dir108;
    static MapInfo map108;
    static int passability108;
    static int dirtCount108;
    static MapLocation loc97;
    static Direction dir97;
    static MapInfo map97;
    static int passability97;
    static int dirtCount97;
    static MapLocation loc86;
    static Direction dir86;
    static MapInfo map86;
    static int passability86;
    static int dirtCount86;
    static MapLocation loc75;
    static Direction dir75;
    static MapInfo map75;
    static int passability75;
    static int dirtCount75;
    static MapLocation loc64;
    static Direction dir64;
    static MapInfo map64;
    static int passability64;
    static int dirtCount64;
    static MapLocation loc53;
    static Direction dir53;
    static MapInfo map53;
    static int passability53;
    static int dirtCount53;
    static MapLocation loc42;
    static Direction dir42;
    static MapInfo map42;
    static int passability42;
    static int dirtCount42;
    static MapLocation loc31;
    static Direction dir31;
    static MapInfo map31;
    static int passability31;
    static int dirtCount31;
    static MapLocation loc20;
    static Direction dir20;
    static MapInfo map20;
    static int passability20;
    static int dirtCount20;
    static MapLocation loc9;
    static Direction dir9;
    static MapInfo map9;
    static int passability9;
    static int dirtCount9;
    static MapLocation loc153;
    static Direction dir153;
    static MapInfo map153;
    static int passability153;
    static int dirtCount153;
    static MapLocation loc154;
    static Direction dir154;
    static MapInfo map154;
    static int passability154;
    static int dirtCount154;
    static MapLocation loc120;
    static Direction dir120;
    static MapInfo map120;
    static int passability120;
    static int dirtCount120;
    static MapLocation loc109;
    static Direction dir109;
    static MapInfo map109;
    static int passability109;
    static int dirtCount109;
    static MapLocation loc98;
    static Direction dir98;
    static MapInfo map98;
    static int passability98;
    static int dirtCount98;
    static MapLocation loc87;
    static Direction dir87;
    static MapInfo map87;
    static int passability87;
    static int dirtCount87;
    static MapLocation loc76;
    static Direction dir76;
    static MapInfo map76;
    static int passability76;
    static int dirtCount76;
    static MapLocation loc65;
    static Direction dir65;
    static MapInfo map65;
    static int passability65;
    static int dirtCount65;
    static MapLocation loc54;
    static Direction dir54;
    static MapInfo map54;
    static int passability54;
    static int dirtCount54;
    static MapLocation loc43;
    static Direction dir43;
    static MapInfo map43;
    static int passability43;
    static int dirtCount43;
    static MapLocation loc32;
    static Direction dir32;
    static MapInfo map32;
    static int passability32;
    static int dirtCount32;
    static MapLocation loc21;
    static Direction dir21;
    static MapInfo map21;
    static int passability21;
    static int dirtCount21;
    static MapLocation loc10;
    static Direction dir10;
    static MapInfo map10;
    static int passability10;
    static int dirtCount10;
    static MapLocation loc155;
    static Direction dir155;
    static MapInfo map155;
    static int passability155;
    static int dirtCount155;
    static MapLocation loc156;
    static Direction dir156;
    static MapInfo map156;
    static int passability156;
    static int dirtCount156;
    static MapLocation loc157;
    static Direction dir157;
    static MapInfo map157;
    static int passability157;
    static int dirtCount157;
    static MapLocation loc158;
    static Direction dir158;
    static MapInfo map158;
    static int passability158;
    static int dirtCount158;
    static MapLocation loc159;
    static Direction dir159;
    static MapInfo map159;
    static int passability159;
    static int dirtCount159;
    static MapLocation loc160;
    static Direction dir160;
    static MapInfo map160;
    static int passability160;
    static int dirtCount160;
    static MapLocation loc161;
    static Direction dir161;
    static MapInfo map161;
    static int passability161;
    static int dirtCount161;
    static MapLocation loc162;
    static Direction dir162;
    static MapInfo map162;
    static int passability162;
    static int dirtCount162;
    static MapLocation loc163;
    static Direction dir163;
    static MapInfo map163;
    static int passability163;
    static int dirtCount163;
    static MapLocation loc164;
    static Direction dir164;
    static MapInfo map164;
    static int passability164;
    static int dirtCount164;
    static MapLocation loc165;
    static Direction dir165;
    static MapInfo map165;
    static int passability165;
    static int dirtCount165;
    static MapLocation loc166;
    static Direction dir166;
    static MapInfo map166;
    static int passability166;
    static int dirtCount166;
    static MapLocation loc167;
    static Direction dir167;
    static MapInfo map167;
    static int passability167;
    static int dirtCount167;
    static MapLocation loc168;
    static Direction dir168;
    static MapInfo map168;
    static int passability168;
    static int dirtCount168;
    

    // Local bitmaps, each bitmap stores a horizontal segment

    
    public static final int localSeen0 = 0b00000100000;
    public static final int localSeen1 = 0b00111111100;
    public static final int localSeen2 = 0b01111111110;
    public static final int localSeen3 = 0b01111111110;
    public static final int localSeen4 = 0b01111111110;
    public static final int localSeen5 = 0b11111111111;
    public static final int localSeen6 = 0b01111111110;
    public static final int localSeen7 = 0b01111111110;
    public static final int localSeen8 = 0b01111111110;
    public static final int localSeen9 = 0b00111111100;
    public static final int localSeen10 = 0b00000100000;
    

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
        loc60 = rc.getLocation();
        map60 = rc.senseMapInfo(loc60);
        
        // Reset local vision
        localWall0 = 0;
        localWall1 = 0;
        localWall2 = 0;
        localWall3 = 0;
        localWall4 = 0;
        localWall5 = 0;
        localWall6 = 0;
        localWall7 = 0;
        localWall8 = 0;
        localWall9 = 0;
        localWall10 = 0;

        // Read local vision
        
        
        
            
        loc60 = rc.getLocation().translate(0, 0);
        if (rc.onTheMap(loc60)) {
            map60 = rc.senseMapInfo(loc60);
            if(map60.isWall()) {
                passability60 = 9999;
                localWall5 |= (1 << 5);
            } else if(map60.isDirt()) passability60 = 1;
            else passability60 = 0;
        } else {
            map60 = null;
        }
        
            
            
        loc49 = rc.getLocation().translate(0, 1);
        if (rc.onTheMap(loc49)) {
            map49 = rc.senseMapInfo(loc49);
            if(map49.isWall()) {
                passability49 = 9999;
                localWall4 |= (1 << 5);
            } else if(map49.isDirt()) passability49 = 1;
            else passability49 = 0;
        } else {
            map49 = null;
        }
        
            
            
        loc59 = rc.getLocation().translate(-1, 0);
        if (rc.onTheMap(loc59)) {
            map59 = rc.senseMapInfo(loc59);
            if(map59.isWall()) {
                passability59 = 9999;
                localWall5 |= (1 << 6);
            } else if(map59.isDirt()) passability59 = 1;
            else passability59 = 0;
        } else {
            map59 = null;
        }
        
            
            
        loc61 = rc.getLocation().translate(1, 0);
        if (rc.onTheMap(loc61)) {
            map61 = rc.senseMapInfo(loc61);
            if(map61.isWall()) {
                passability61 = 9999;
                localWall5 |= (1 << 4);
            } else if(map61.isDirt()) passability61 = 1;
            else passability61 = 0;
        } else {
            map61 = null;
        }
        
            
            
        loc71 = rc.getLocation().translate(0, -1);
        if (rc.onTheMap(loc71)) {
            map71 = rc.senseMapInfo(loc71);
            if(map71.isWall()) {
                passability71 = 9999;
                localWall6 |= (1 << 5);
            } else if(map71.isDirt()) passability71 = 1;
            else passability71 = 0;
        } else {
            map71 = null;
        }
        
            
            
        loc48 = rc.getLocation().translate(-1, 1);
        if (rc.onTheMap(loc48)) {
            map48 = rc.senseMapInfo(loc48);
            if(map48.isWall()) {
                passability48 = 9999;
                localWall4 |= (1 << 6);
            } else if(map48.isDirt()) passability48 = 1;
            else passability48 = 0;
        } else {
            map48 = null;
        }
        
            
            
        loc50 = rc.getLocation().translate(1, 1);
        if (rc.onTheMap(loc50)) {
            map50 = rc.senseMapInfo(loc50);
            if(map50.isWall()) {
                passability50 = 9999;
                localWall4 |= (1 << 4);
            } else if(map50.isDirt()) passability50 = 1;
            else passability50 = 0;
        } else {
            map50 = null;
        }
        
            
            
        loc70 = rc.getLocation().translate(-1, -1);
        if (rc.onTheMap(loc70)) {
            map70 = rc.senseMapInfo(loc70);
            if(map70.isWall()) {
                passability70 = 9999;
                localWall6 |= (1 << 6);
            } else if(map70.isDirt()) passability70 = 1;
            else passability70 = 0;
        } else {
            map70 = null;
        }
        
            
            
        loc72 = rc.getLocation().translate(1, -1);
        if (rc.onTheMap(loc72)) {
            map72 = rc.senseMapInfo(loc72);
            if(map72.isWall()) {
                passability72 = 9999;
                localWall6 |= (1 << 4);
            } else if(map72.isDirt()) passability72 = 1;
            else passability72 = 0;
        } else {
            map72 = null;
        }
        
            
            
        loc38 = rc.getLocation().translate(0, 2);
        if (rc.onTheMap(loc38)) {
            map38 = rc.senseMapInfo(loc38);
            if(map38.isWall()) {
                passability38 = 9999;
                localWall3 |= (1 << 5);
            } else if(map38.isDirt()) passability38 = 1;
            else passability38 = 0;
        } else {
            map38 = null;
        }
        
            
            
        loc58 = rc.getLocation().translate(-2, 0);
        if (rc.onTheMap(loc58)) {
            map58 = rc.senseMapInfo(loc58);
            if(map58.isWall()) {
                passability58 = 9999;
                localWall5 |= (1 << 7);
            } else if(map58.isDirt()) passability58 = 1;
            else passability58 = 0;
        } else {
            map58 = null;
        }
        
            
            
        loc62 = rc.getLocation().translate(2, 0);
        if (rc.onTheMap(loc62)) {
            map62 = rc.senseMapInfo(loc62);
            if(map62.isWall()) {
                passability62 = 9999;
                localWall5 |= (1 << 3);
            } else if(map62.isDirt()) passability62 = 1;
            else passability62 = 0;
        } else {
            map62 = null;
        }
        
            
            
        loc82 = rc.getLocation().translate(0, -2);
        if (rc.onTheMap(loc82)) {
            map82 = rc.senseMapInfo(loc82);
            if(map82.isWall()) {
                passability82 = 9999;
                localWall7 |= (1 << 5);
            } else if(map82.isDirt()) passability82 = 1;
            else passability82 = 0;
        } else {
            map82 = null;
        }
        
            
            
        loc37 = rc.getLocation().translate(-1, 2);
        if (rc.onTheMap(loc37)) {
            map37 = rc.senseMapInfo(loc37);
            if(map37.isWall()) {
                passability37 = 9999;
                localWall3 |= (1 << 6);
            } else if(map37.isDirt()) passability37 = 1;
            else passability37 = 0;
        } else {
            map37 = null;
        }
        
            
            
        loc39 = rc.getLocation().translate(1, 2);
        if (rc.onTheMap(loc39)) {
            map39 = rc.senseMapInfo(loc39);
            if(map39.isWall()) {
                passability39 = 9999;
                localWall3 |= (1 << 4);
            } else if(map39.isDirt()) passability39 = 1;
            else passability39 = 0;
        } else {
            map39 = null;
        }
        
            
            
        loc47 = rc.getLocation().translate(-2, 1);
        if (rc.onTheMap(loc47)) {
            map47 = rc.senseMapInfo(loc47);
            if(map47.isWall()) {
                passability47 = 9999;
                localWall4 |= (1 << 7);
            } else if(map47.isDirt()) passability47 = 1;
            else passability47 = 0;
        } else {
            map47 = null;
        }
        
            
            
        loc51 = rc.getLocation().translate(2, 1);
        if (rc.onTheMap(loc51)) {
            map51 = rc.senseMapInfo(loc51);
            if(map51.isWall()) {
                passability51 = 9999;
                localWall4 |= (1 << 3);
            } else if(map51.isDirt()) passability51 = 1;
            else passability51 = 0;
        } else {
            map51 = null;
        }
        
            
            
        loc69 = rc.getLocation().translate(-2, -1);
        if (rc.onTheMap(loc69)) {
            map69 = rc.senseMapInfo(loc69);
            if(map69.isWall()) {
                passability69 = 9999;
                localWall6 |= (1 << 7);
            } else if(map69.isDirt()) passability69 = 1;
            else passability69 = 0;
        } else {
            map69 = null;
        }
        
            
            
        loc73 = rc.getLocation().translate(2, -1);
        if (rc.onTheMap(loc73)) {
            map73 = rc.senseMapInfo(loc73);
            if(map73.isWall()) {
                passability73 = 9999;
                localWall6 |= (1 << 3);
            } else if(map73.isDirt()) passability73 = 1;
            else passability73 = 0;
        } else {
            map73 = null;
        }
        
            
            
        loc81 = rc.getLocation().translate(-1, -2);
        if (rc.onTheMap(loc81)) {
            map81 = rc.senseMapInfo(loc81);
            if(map81.isWall()) {
                passability81 = 9999;
                localWall7 |= (1 << 6);
            } else if(map81.isDirt()) passability81 = 1;
            else passability81 = 0;
        } else {
            map81 = null;
        }
        
            
            
        loc83 = rc.getLocation().translate(1, -2);
        if (rc.onTheMap(loc83)) {
            map83 = rc.senseMapInfo(loc83);
            if(map83.isWall()) {
                passability83 = 9999;
                localWall7 |= (1 << 4);
            } else if(map83.isDirt()) passability83 = 1;
            else passability83 = 0;
        } else {
            map83 = null;
        }
        
            
            
        loc36 = rc.getLocation().translate(-2, 2);
        if (rc.onTheMap(loc36)) {
            map36 = rc.senseMapInfo(loc36);
            if(map36.isWall()) {
                passability36 = 9999;
                localWall3 |= (1 << 7);
            } else if(map36.isDirt()) passability36 = 1;
            else passability36 = 0;
        } else {
            map36 = null;
        }
        
            
            
        loc40 = rc.getLocation().translate(2, 2);
        if (rc.onTheMap(loc40)) {
            map40 = rc.senseMapInfo(loc40);
            if(map40.isWall()) {
                passability40 = 9999;
                localWall3 |= (1 << 3);
            } else if(map40.isDirt()) passability40 = 1;
            else passability40 = 0;
        } else {
            map40 = null;
        }
        
            
            
        loc80 = rc.getLocation().translate(-2, -2);
        if (rc.onTheMap(loc80)) {
            map80 = rc.senseMapInfo(loc80);
            if(map80.isWall()) {
                passability80 = 9999;
                localWall7 |= (1 << 7);
            } else if(map80.isDirt()) passability80 = 1;
            else passability80 = 0;
        } else {
            map80 = null;
        }
        
            
            
        loc84 = rc.getLocation().translate(2, -2);
        if (rc.onTheMap(loc84)) {
            map84 = rc.senseMapInfo(loc84);
            if(map84.isWall()) {
                passability84 = 9999;
                localWall7 |= (1 << 3);
            } else if(map84.isDirt()) passability84 = 1;
            else passability84 = 0;
        } else {
            map84 = null;
        }
        
            
            
        loc27 = rc.getLocation().translate(0, 3);
        if (rc.onTheMap(loc27)) {
            map27 = rc.senseMapInfo(loc27);
            if(map27.isWall()) {
                passability27 = 9999;
                localWall2 |= (1 << 5);
            } else if(map27.isDirt()) passability27 = 1;
            else passability27 = 0;
        } else {
            map27 = null;
        }
        
            
            
        loc57 = rc.getLocation().translate(-3, 0);
        if (rc.onTheMap(loc57)) {
            map57 = rc.senseMapInfo(loc57);
            if(map57.isWall()) {
                passability57 = 9999;
                localWall5 |= (1 << 8);
            } else if(map57.isDirt()) passability57 = 1;
            else passability57 = 0;
        } else {
            map57 = null;
        }
        
            
            
        loc63 = rc.getLocation().translate(3, 0);
        if (rc.onTheMap(loc63)) {
            map63 = rc.senseMapInfo(loc63);
            if(map63.isWall()) {
                passability63 = 9999;
                localWall5 |= (1 << 2);
            } else if(map63.isDirt()) passability63 = 1;
            else passability63 = 0;
        } else {
            map63 = null;
        }
        
            
            
        loc93 = rc.getLocation().translate(0, -3);
        if (rc.onTheMap(loc93)) {
            map93 = rc.senseMapInfo(loc93);
            if(map93.isWall()) {
                passability93 = 9999;
                localWall8 |= (1 << 5);
            } else if(map93.isDirt()) passability93 = 1;
            else passability93 = 0;
        } else {
            map93 = null;
        }
        
            
            
        loc26 = rc.getLocation().translate(-1, 3);
        if (rc.onTheMap(loc26)) {
            map26 = rc.senseMapInfo(loc26);
            if(map26.isWall()) {
                passability26 = 9999;
                localWall2 |= (1 << 6);
            } else if(map26.isDirt()) passability26 = 1;
            else passability26 = 0;
        } else {
            map26 = null;
        }
        
            
            
        loc28 = rc.getLocation().translate(1, 3);
        if (rc.onTheMap(loc28)) {
            map28 = rc.senseMapInfo(loc28);
            if(map28.isWall()) {
                passability28 = 9999;
                localWall2 |= (1 << 4);
            } else if(map28.isDirt()) passability28 = 1;
            else passability28 = 0;
        } else {
            map28 = null;
        }
        
            
            
        loc46 = rc.getLocation().translate(-3, 1);
        if (rc.onTheMap(loc46)) {
            map46 = rc.senseMapInfo(loc46);
            if(map46.isWall()) {
                passability46 = 9999;
                localWall4 |= (1 << 8);
            } else if(map46.isDirt()) passability46 = 1;
            else passability46 = 0;
        } else {
            map46 = null;
        }
        
            
            
        loc52 = rc.getLocation().translate(3, 1);
        if (rc.onTheMap(loc52)) {
            map52 = rc.senseMapInfo(loc52);
            if(map52.isWall()) {
                passability52 = 9999;
                localWall4 |= (1 << 2);
            } else if(map52.isDirt()) passability52 = 1;
            else passability52 = 0;
        } else {
            map52 = null;
        }
        
            
            
        loc68 = rc.getLocation().translate(-3, -1);
        if (rc.onTheMap(loc68)) {
            map68 = rc.senseMapInfo(loc68);
            if(map68.isWall()) {
                passability68 = 9999;
                localWall6 |= (1 << 8);
            } else if(map68.isDirt()) passability68 = 1;
            else passability68 = 0;
        } else {
            map68 = null;
        }
        
            
            
        loc74 = rc.getLocation().translate(3, -1);
        if (rc.onTheMap(loc74)) {
            map74 = rc.senseMapInfo(loc74);
            if(map74.isWall()) {
                passability74 = 9999;
                localWall6 |= (1 << 2);
            } else if(map74.isDirt()) passability74 = 1;
            else passability74 = 0;
        } else {
            map74 = null;
        }
        
            
            
        loc92 = rc.getLocation().translate(-1, -3);
        if (rc.onTheMap(loc92)) {
            map92 = rc.senseMapInfo(loc92);
            if(map92.isWall()) {
                passability92 = 9999;
                localWall8 |= (1 << 6);
            } else if(map92.isDirt()) passability92 = 1;
            else passability92 = 0;
        } else {
            map92 = null;
        }
        
            
            
        loc94 = rc.getLocation().translate(1, -3);
        if (rc.onTheMap(loc94)) {
            map94 = rc.senseMapInfo(loc94);
            if(map94.isWall()) {
                passability94 = 9999;
                localWall8 |= (1 << 4);
            } else if(map94.isDirt()) passability94 = 1;
            else passability94 = 0;
        } else {
            map94 = null;
        }
        
            
            
        loc25 = rc.getLocation().translate(-2, 3);
        if (rc.onTheMap(loc25)) {
            map25 = rc.senseMapInfo(loc25);
            if(map25.isWall()) {
                passability25 = 9999;
                localWall2 |= (1 << 7);
            } else if(map25.isDirt()) passability25 = 1;
            else passability25 = 0;
        } else {
            map25 = null;
        }
        
            
            
        loc29 = rc.getLocation().translate(2, 3);
        if (rc.onTheMap(loc29)) {
            map29 = rc.senseMapInfo(loc29);
            if(map29.isWall()) {
                passability29 = 9999;
                localWall2 |= (1 << 3);
            } else if(map29.isDirt()) passability29 = 1;
            else passability29 = 0;
        } else {
            map29 = null;
        }
        
            
            
        loc35 = rc.getLocation().translate(-3, 2);
        if (rc.onTheMap(loc35)) {
            map35 = rc.senseMapInfo(loc35);
            if(map35.isWall()) {
                passability35 = 9999;
                localWall3 |= (1 << 8);
            } else if(map35.isDirt()) passability35 = 1;
            else passability35 = 0;
        } else {
            map35 = null;
        }
        
            
            
        loc41 = rc.getLocation().translate(3, 2);
        if (rc.onTheMap(loc41)) {
            map41 = rc.senseMapInfo(loc41);
            if(map41.isWall()) {
                passability41 = 9999;
                localWall3 |= (1 << 2);
            } else if(map41.isDirt()) passability41 = 1;
            else passability41 = 0;
        } else {
            map41 = null;
        }
        
            
            
        loc79 = rc.getLocation().translate(-3, -2);
        if (rc.onTheMap(loc79)) {
            map79 = rc.senseMapInfo(loc79);
            if(map79.isWall()) {
                passability79 = 9999;
                localWall7 |= (1 << 8);
            } else if(map79.isDirt()) passability79 = 1;
            else passability79 = 0;
        } else {
            map79 = null;
        }
        
            
            
        loc85 = rc.getLocation().translate(3, -2);
        if (rc.onTheMap(loc85)) {
            map85 = rc.senseMapInfo(loc85);
            if(map85.isWall()) {
                passability85 = 9999;
                localWall7 |= (1 << 2);
            } else if(map85.isDirt()) passability85 = 1;
            else passability85 = 0;
        } else {
            map85 = null;
        }
        
            
            
        loc91 = rc.getLocation().translate(-2, -3);
        if (rc.onTheMap(loc91)) {
            map91 = rc.senseMapInfo(loc91);
            if(map91.isWall()) {
                passability91 = 9999;
                localWall8 |= (1 << 7);
            } else if(map91.isDirt()) passability91 = 1;
            else passability91 = 0;
        } else {
            map91 = null;
        }
        
            
            
        loc95 = rc.getLocation().translate(2, -3);
        if (rc.onTheMap(loc95)) {
            map95 = rc.senseMapInfo(loc95);
            if(map95.isWall()) {
                passability95 = 9999;
                localWall8 |= (1 << 3);
            } else if(map95.isDirt()) passability95 = 1;
            else passability95 = 0;
        } else {
            map95 = null;
        }
        
            
            
        loc16 = rc.getLocation().translate(0, 4);
        if (rc.onTheMap(loc16)) {
            map16 = rc.senseMapInfo(loc16);
            if(map16.isWall()) {
                passability16 = 9999;
                localWall1 |= (1 << 5);
            } else if(map16.isDirt()) passability16 = 1;
            else passability16 = 0;
        } else {
            map16 = null;
        }
        
            
            
        loc56 = rc.getLocation().translate(-4, 0);
        if (rc.onTheMap(loc56)) {
            map56 = rc.senseMapInfo(loc56);
            if(map56.isWall()) {
                passability56 = 9999;
                localWall5 |= (1 << 9);
            } else if(map56.isDirt()) passability56 = 1;
            else passability56 = 0;
        } else {
            map56 = null;
        }
        
            
            
        loc64 = rc.getLocation().translate(4, 0);
        if (rc.onTheMap(loc64)) {
            map64 = rc.senseMapInfo(loc64);
            if(map64.isWall()) {
                passability64 = 9999;
                localWall5 |= (1 << 1);
            } else if(map64.isDirt()) passability64 = 1;
            else passability64 = 0;
        } else {
            map64 = null;
        }
        
            
            
        loc104 = rc.getLocation().translate(0, -4);
        if (rc.onTheMap(loc104)) {
            map104 = rc.senseMapInfo(loc104);
            if(map104.isWall()) {
                passability104 = 9999;
                localWall9 |= (1 << 5);
            } else if(map104.isDirt()) passability104 = 1;
            else passability104 = 0;
        } else {
            map104 = null;
        }
        
            
            
        loc15 = rc.getLocation().translate(-1, 4);
        if (rc.onTheMap(loc15)) {
            map15 = rc.senseMapInfo(loc15);
            if(map15.isWall()) {
                passability15 = 9999;
                localWall1 |= (1 << 6);
            } else if(map15.isDirt()) passability15 = 1;
            else passability15 = 0;
        } else {
            map15 = null;
        }
        
            
            
        loc17 = rc.getLocation().translate(1, 4);
        if (rc.onTheMap(loc17)) {
            map17 = rc.senseMapInfo(loc17);
            if(map17.isWall()) {
                passability17 = 9999;
                localWall1 |= (1 << 4);
            } else if(map17.isDirt()) passability17 = 1;
            else passability17 = 0;
        } else {
            map17 = null;
        }
        
            
            
        loc45 = rc.getLocation().translate(-4, 1);
        if (rc.onTheMap(loc45)) {
            map45 = rc.senseMapInfo(loc45);
            if(map45.isWall()) {
                passability45 = 9999;
                localWall4 |= (1 << 9);
            } else if(map45.isDirt()) passability45 = 1;
            else passability45 = 0;
        } else {
            map45 = null;
        }
        
            
            
        loc53 = rc.getLocation().translate(4, 1);
        if (rc.onTheMap(loc53)) {
            map53 = rc.senseMapInfo(loc53);
            if(map53.isWall()) {
                passability53 = 9999;
                localWall4 |= (1 << 1);
            } else if(map53.isDirt()) passability53 = 1;
            else passability53 = 0;
        } else {
            map53 = null;
        }
        
            
            
        loc67 = rc.getLocation().translate(-4, -1);
        if (rc.onTheMap(loc67)) {
            map67 = rc.senseMapInfo(loc67);
            if(map67.isWall()) {
                passability67 = 9999;
                localWall6 |= (1 << 9);
            } else if(map67.isDirt()) passability67 = 1;
            else passability67 = 0;
        } else {
            map67 = null;
        }
        
            
            
        loc75 = rc.getLocation().translate(4, -1);
        if (rc.onTheMap(loc75)) {
            map75 = rc.senseMapInfo(loc75);
            if(map75.isWall()) {
                passability75 = 9999;
                localWall6 |= (1 << 1);
            } else if(map75.isDirt()) passability75 = 1;
            else passability75 = 0;
        } else {
            map75 = null;
        }
        
            
            
        loc103 = rc.getLocation().translate(-1, -4);
        if (rc.onTheMap(loc103)) {
            map103 = rc.senseMapInfo(loc103);
            if(map103.isWall()) {
                passability103 = 9999;
                localWall9 |= (1 << 6);
            } else if(map103.isDirt()) passability103 = 1;
            else passability103 = 0;
        } else {
            map103 = null;
        }
        
            
            
        loc105 = rc.getLocation().translate(1, -4);
        if (rc.onTheMap(loc105)) {
            map105 = rc.senseMapInfo(loc105);
            if(map105.isWall()) {
                passability105 = 9999;
                localWall9 |= (1 << 4);
            } else if(map105.isDirt()) passability105 = 1;
            else passability105 = 0;
        } else {
            map105 = null;
        }
        
            
            
        loc24 = rc.getLocation().translate(-3, 3);
        if (rc.onTheMap(loc24)) {
            map24 = rc.senseMapInfo(loc24);
            if(map24.isWall()) {
                passability24 = 9999;
                localWall2 |= (1 << 8);
            } else if(map24.isDirt()) passability24 = 1;
            else passability24 = 0;
        } else {
            map24 = null;
        }
        
            
            
        loc30 = rc.getLocation().translate(3, 3);
        if (rc.onTheMap(loc30)) {
            map30 = rc.senseMapInfo(loc30);
            if(map30.isWall()) {
                passability30 = 9999;
                localWall2 |= (1 << 2);
            } else if(map30.isDirt()) passability30 = 1;
            else passability30 = 0;
        } else {
            map30 = null;
        }
        
            
            
        loc90 = rc.getLocation().translate(-3, -3);
        if (rc.onTheMap(loc90)) {
            map90 = rc.senseMapInfo(loc90);
            if(map90.isWall()) {
                passability90 = 9999;
                localWall8 |= (1 << 8);
            } else if(map90.isDirt()) passability90 = 1;
            else passability90 = 0;
        } else {
            map90 = null;
        }
        
            
            
        loc96 = rc.getLocation().translate(3, -3);
        if (rc.onTheMap(loc96)) {
            map96 = rc.senseMapInfo(loc96);
            if(map96.isWall()) {
                passability96 = 9999;
                localWall8 |= (1 << 2);
            } else if(map96.isDirt()) passability96 = 1;
            else passability96 = 0;
        } else {
            map96 = null;
        }
        
            
            
        loc14 = rc.getLocation().translate(-2, 4);
        if (rc.onTheMap(loc14)) {
            map14 = rc.senseMapInfo(loc14);
            if(map14.isWall()) {
                passability14 = 9999;
                localWall1 |= (1 << 7);
            } else if(map14.isDirt()) passability14 = 1;
            else passability14 = 0;
        } else {
            map14 = null;
        }
        
            
            
        loc18 = rc.getLocation().translate(2, 4);
        if (rc.onTheMap(loc18)) {
            map18 = rc.senseMapInfo(loc18);
            if(map18.isWall()) {
                passability18 = 9999;
                localWall1 |= (1 << 3);
            } else if(map18.isDirt()) passability18 = 1;
            else passability18 = 0;
        } else {
            map18 = null;
        }
        
            
            
        loc34 = rc.getLocation().translate(-4, 2);
        if (rc.onTheMap(loc34)) {
            map34 = rc.senseMapInfo(loc34);
            if(map34.isWall()) {
                passability34 = 9999;
                localWall3 |= (1 << 9);
            } else if(map34.isDirt()) passability34 = 1;
            else passability34 = 0;
        } else {
            map34 = null;
        }
        
            
            
        loc42 = rc.getLocation().translate(4, 2);
        if (rc.onTheMap(loc42)) {
            map42 = rc.senseMapInfo(loc42);
            if(map42.isWall()) {
                passability42 = 9999;
                localWall3 |= (1 << 1);
            } else if(map42.isDirt()) passability42 = 1;
            else passability42 = 0;
        } else {
            map42 = null;
        }
        
            
            
        loc78 = rc.getLocation().translate(-4, -2);
        if (rc.onTheMap(loc78)) {
            map78 = rc.senseMapInfo(loc78);
            if(map78.isWall()) {
                passability78 = 9999;
                localWall7 |= (1 << 9);
            } else if(map78.isDirt()) passability78 = 1;
            else passability78 = 0;
        } else {
            map78 = null;
        }
        
            
            
        loc86 = rc.getLocation().translate(4, -2);
        if (rc.onTheMap(loc86)) {
            map86 = rc.senseMapInfo(loc86);
            if(map86.isWall()) {
                passability86 = 9999;
                localWall7 |= (1 << 1);
            } else if(map86.isDirt()) passability86 = 1;
            else passability86 = 0;
        } else {
            map86 = null;
        }
        
            
            
        loc102 = rc.getLocation().translate(-2, -4);
        if (rc.onTheMap(loc102)) {
            map102 = rc.senseMapInfo(loc102);
            if(map102.isWall()) {
                passability102 = 9999;
                localWall9 |= (1 << 7);
            } else if(map102.isDirt()) passability102 = 1;
            else passability102 = 0;
        } else {
            map102 = null;
        }
        
            
            
        loc106 = rc.getLocation().translate(2, -4);
        if (rc.onTheMap(loc106)) {
            map106 = rc.senseMapInfo(loc106);
            if(map106.isWall()) {
                passability106 = 9999;
                localWall9 |= (1 << 3);
            } else if(map106.isDirt()) passability106 = 1;
            else passability106 = 0;
        } else {
            map106 = null;
        }
        
            
            
        loc5 = rc.getLocation().translate(0, 5);
        if (rc.onTheMap(loc5)) {
            map5 = rc.senseMapInfo(loc5);
            if(map5.isWall()) {
                passability5 = 9999;
                localWall0 |= (1 << 5);
            } else if(map5.isDirt()) passability5 = 1;
            else passability5 = 0;
        } else {
            map5 = null;
        }
        
            
            
        loc13 = rc.getLocation().translate(-3, 4);
        if (rc.onTheMap(loc13)) {
            map13 = rc.senseMapInfo(loc13);
            if(map13.isWall()) {
                passability13 = 9999;
                localWall1 |= (1 << 8);
            } else if(map13.isDirt()) passability13 = 1;
            else passability13 = 0;
        } else {
            map13 = null;
        }
        
            
            
        loc19 = rc.getLocation().translate(3, 4);
        if (rc.onTheMap(loc19)) {
            map19 = rc.senseMapInfo(loc19);
            if(map19.isWall()) {
                passability19 = 9999;
                localWall1 |= (1 << 2);
            } else if(map19.isDirt()) passability19 = 1;
            else passability19 = 0;
        } else {
            map19 = null;
        }
        
            
            
        loc23 = rc.getLocation().translate(-4, 3);
        if (rc.onTheMap(loc23)) {
            map23 = rc.senseMapInfo(loc23);
            if(map23.isWall()) {
                passability23 = 9999;
                localWall2 |= (1 << 9);
            } else if(map23.isDirt()) passability23 = 1;
            else passability23 = 0;
        } else {
            map23 = null;
        }
        
            
            
        loc31 = rc.getLocation().translate(4, 3);
        if (rc.onTheMap(loc31)) {
            map31 = rc.senseMapInfo(loc31);
            if(map31.isWall()) {
                passability31 = 9999;
                localWall2 |= (1 << 1);
            } else if(map31.isDirt()) passability31 = 1;
            else passability31 = 0;
        } else {
            map31 = null;
        }
        
            
            
        loc55 = rc.getLocation().translate(-5, 0);
        if (rc.onTheMap(loc55)) {
            map55 = rc.senseMapInfo(loc55);
            if(map55.isWall()) {
                passability55 = 9999;
                localWall5 |= (1 << 10);
            } else if(map55.isDirt()) passability55 = 1;
            else passability55 = 0;
        } else {
            map55 = null;
        }
        
            
            
        loc65 = rc.getLocation().translate(5, 0);
        if (rc.onTheMap(loc65)) {
            map65 = rc.senseMapInfo(loc65);
            if(map65.isWall()) {
                passability65 = 9999;
                localWall5 |= (1 << 0);
            } else if(map65.isDirt()) passability65 = 1;
            else passability65 = 0;
        } else {
            map65 = null;
        }
        
            
            
        loc89 = rc.getLocation().translate(-4, -3);
        if (rc.onTheMap(loc89)) {
            map89 = rc.senseMapInfo(loc89);
            if(map89.isWall()) {
                passability89 = 9999;
                localWall8 |= (1 << 9);
            } else if(map89.isDirt()) passability89 = 1;
            else passability89 = 0;
        } else {
            map89 = null;
        }
        
            
            
        loc97 = rc.getLocation().translate(4, -3);
        if (rc.onTheMap(loc97)) {
            map97 = rc.senseMapInfo(loc97);
            if(map97.isWall()) {
                passability97 = 9999;
                localWall8 |= (1 << 1);
            } else if(map97.isDirt()) passability97 = 1;
            else passability97 = 0;
        } else {
            map97 = null;
        }
        
            
            
        loc101 = rc.getLocation().translate(-3, -4);
        if (rc.onTheMap(loc101)) {
            map101 = rc.senseMapInfo(loc101);
            if(map101.isWall()) {
                passability101 = 9999;
                localWall9 |= (1 << 8);
            } else if(map101.isDirt()) passability101 = 1;
            else passability101 = 0;
        } else {
            map101 = null;
        }
        
            
            
        loc107 = rc.getLocation().translate(3, -4);
        if (rc.onTheMap(loc107)) {
            map107 = rc.senseMapInfo(loc107);
            if(map107.isWall()) {
                passability107 = 9999;
                localWall9 |= (1 << 2);
            } else if(map107.isDirt()) passability107 = 1;
            else passability107 = 0;
        } else {
            map107 = null;
        }
        
            
            
        loc115 = rc.getLocation().translate(0, -5);
        if (rc.onTheMap(loc115)) {
            map115 = rc.senseMapInfo(loc115);
            if(map115.isWall()) {
                passability115 = 9999;
                localWall10 |= (1 << 5);
            } else if(map115.isDirt()) passability115 = 1;
            else passability115 = 0;
        } else {
            map115 = null;
        }
        
            
        


        // Update seen, walls
        int topY = rc.getLocation().y + 5;
    
        // Method too large unless we split the switch statement in two
        if (topY <= 30) {
            updateGlobalVisionLo(topY);
        } else {
            updateGlobalVisionHi(topY);
        }
    }
    
    private static void updateGlobalVisionLo(int topY) {
        int shift = 56 - rc.getLocation().x;
        switch(topY) {
            
            case 0: 
                seen0 |= (shift >= 0) ? localSeen0 << shift : localSeen0 >>> -shift;
                wall0 |= (shift >= 0) ? localWall0 << shift : localWall0 >>> -shift;
            break;
            
            case 1: 
                seen1 |= (shift >= 0) ? localSeen0 << shift : localSeen0 >>> -shift;
                wall1 |= (shift >= 0) ? localWall0 << shift : localWall0 >>> -shift; 
                seen0 |= (shift >= 0) ? localSeen1 << shift : localSeen1 >>> -shift;
                wall0 |= (shift >= 0) ? localWall1 << shift : localWall1 >>> -shift;
            break;
            
            case 2: 
                seen2 |= (shift >= 0) ? localSeen0 << shift : localSeen0 >>> -shift;
                wall2 |= (shift >= 0) ? localWall0 << shift : localWall0 >>> -shift; 
                seen1 |= (shift >= 0) ? localSeen1 << shift : localSeen1 >>> -shift;
                wall1 |= (shift >= 0) ? localWall1 << shift : localWall1 >>> -shift; 
                seen0 |= (shift >= 0) ? localSeen2 << shift : localSeen2 >>> -shift;
                wall0 |= (shift >= 0) ? localWall2 << shift : localWall2 >>> -shift;
            break;
            
            case 3: 
                seen3 |= (shift >= 0) ? localSeen0 << shift : localSeen0 >>> -shift;
                wall3 |= (shift >= 0) ? localWall0 << shift : localWall0 >>> -shift; 
                seen2 |= (shift >= 0) ? localSeen1 << shift : localSeen1 >>> -shift;
                wall2 |= (shift >= 0) ? localWall1 << shift : localWall1 >>> -shift; 
                seen1 |= (shift >= 0) ? localSeen2 << shift : localSeen2 >>> -shift;
                wall1 |= (shift >= 0) ? localWall2 << shift : localWall2 >>> -shift; 
                seen0 |= (shift >= 0) ? localSeen3 << shift : localSeen3 >>> -shift;
                wall0 |= (shift >= 0) ? localWall3 << shift : localWall3 >>> -shift;
            break;
            
            case 4: 
                seen4 |= (shift >= 0) ? localSeen0 << shift : localSeen0 >>> -shift;
                wall4 |= (shift >= 0) ? localWall0 << shift : localWall0 >>> -shift; 
                seen3 |= (shift >= 0) ? localSeen1 << shift : localSeen1 >>> -shift;
                wall3 |= (shift >= 0) ? localWall1 << shift : localWall1 >>> -shift; 
                seen2 |= (shift >= 0) ? localSeen2 << shift : localSeen2 >>> -shift;
                wall2 |= (shift >= 0) ? localWall2 << shift : localWall2 >>> -shift; 
                seen1 |= (shift >= 0) ? localSeen3 << shift : localSeen3 >>> -shift;
                wall1 |= (shift >= 0) ? localWall3 << shift : localWall3 >>> -shift; 
                seen0 |= (shift >= 0) ? localSeen4 << shift : localSeen4 >>> -shift;
                wall0 |= (shift >= 0) ? localWall4 << shift : localWall4 >>> -shift;
            break;
            
            case 5: 
                seen5 |= (shift >= 0) ? localSeen0 << shift : localSeen0 >>> -shift;
                wall5 |= (shift >= 0) ? localWall0 << shift : localWall0 >>> -shift; 
                seen4 |= (shift >= 0) ? localSeen1 << shift : localSeen1 >>> -shift;
                wall4 |= (shift >= 0) ? localWall1 << shift : localWall1 >>> -shift; 
                seen3 |= (shift >= 0) ? localSeen2 << shift : localSeen2 >>> -shift;
                wall3 |= (shift >= 0) ? localWall2 << shift : localWall2 >>> -shift; 
                seen2 |= (shift >= 0) ? localSeen3 << shift : localSeen3 >>> -shift;
                wall2 |= (shift >= 0) ? localWall3 << shift : localWall3 >>> -shift; 
                seen1 |= (shift >= 0) ? localSeen4 << shift : localSeen4 >>> -shift;
                wall1 |= (shift >= 0) ? localWall4 << shift : localWall4 >>> -shift; 
                seen0 |= (shift >= 0) ? localSeen5 << shift : localSeen5 >>> -shift;
                wall0 |= (shift >= 0) ? localWall5 << shift : localWall5 >>> -shift;
            break;
            
            case 6: 
                seen6 |= (shift >= 0) ? localSeen0 << shift : localSeen0 >>> -shift;
                wall6 |= (shift >= 0) ? localWall0 << shift : localWall0 >>> -shift; 
                seen5 |= (shift >= 0) ? localSeen1 << shift : localSeen1 >>> -shift;
                wall5 |= (shift >= 0) ? localWall1 << shift : localWall1 >>> -shift; 
                seen4 |= (shift >= 0) ? localSeen2 << shift : localSeen2 >>> -shift;
                wall4 |= (shift >= 0) ? localWall2 << shift : localWall2 >>> -shift; 
                seen3 |= (shift >= 0) ? localSeen3 << shift : localSeen3 >>> -shift;
                wall3 |= (shift >= 0) ? localWall3 << shift : localWall3 >>> -shift; 
                seen2 |= (shift >= 0) ? localSeen4 << shift : localSeen4 >>> -shift;
                wall2 |= (shift >= 0) ? localWall4 << shift : localWall4 >>> -shift; 
                seen1 |= (shift >= 0) ? localSeen5 << shift : localSeen5 >>> -shift;
                wall1 |= (shift >= 0) ? localWall5 << shift : localWall5 >>> -shift; 
                seen0 |= (shift >= 0) ? localSeen6 << shift : localSeen6 >>> -shift;
                wall0 |= (shift >= 0) ? localWall6 << shift : localWall6 >>> -shift;
            break;
            
            case 7: 
                seen7 |= (shift >= 0) ? localSeen0 << shift : localSeen0 >>> -shift;
                wall7 |= (shift >= 0) ? localWall0 << shift : localWall0 >>> -shift; 
                seen6 |= (shift >= 0) ? localSeen1 << shift : localSeen1 >>> -shift;
                wall6 |= (shift >= 0) ? localWall1 << shift : localWall1 >>> -shift; 
                seen5 |= (shift >= 0) ? localSeen2 << shift : localSeen2 >>> -shift;
                wall5 |= (shift >= 0) ? localWall2 << shift : localWall2 >>> -shift; 
                seen4 |= (shift >= 0) ? localSeen3 << shift : localSeen3 >>> -shift;
                wall4 |= (shift >= 0) ? localWall3 << shift : localWall3 >>> -shift; 
                seen3 |= (shift >= 0) ? localSeen4 << shift : localSeen4 >>> -shift;
                wall3 |= (shift >= 0) ? localWall4 << shift : localWall4 >>> -shift; 
                seen2 |= (shift >= 0) ? localSeen5 << shift : localSeen5 >>> -shift;
                wall2 |= (shift >= 0) ? localWall5 << shift : localWall5 >>> -shift; 
                seen1 |= (shift >= 0) ? localSeen6 << shift : localSeen6 >>> -shift;
                wall1 |= (shift >= 0) ? localWall6 << shift : localWall6 >>> -shift; 
                seen0 |= (shift >= 0) ? localSeen7 << shift : localSeen7 >>> -shift;
                wall0 |= (shift >= 0) ? localWall7 << shift : localWall7 >>> -shift;
            break;
            
            case 8: 
                seen8 |= (shift >= 0) ? localSeen0 << shift : localSeen0 >>> -shift;
                wall8 |= (shift >= 0) ? localWall0 << shift : localWall0 >>> -shift; 
                seen7 |= (shift >= 0) ? localSeen1 << shift : localSeen1 >>> -shift;
                wall7 |= (shift >= 0) ? localWall1 << shift : localWall1 >>> -shift; 
                seen6 |= (shift >= 0) ? localSeen2 << shift : localSeen2 >>> -shift;
                wall6 |= (shift >= 0) ? localWall2 << shift : localWall2 >>> -shift; 
                seen5 |= (shift >= 0) ? localSeen3 << shift : localSeen3 >>> -shift;
                wall5 |= (shift >= 0) ? localWall3 << shift : localWall3 >>> -shift; 
                seen4 |= (shift >= 0) ? localSeen4 << shift : localSeen4 >>> -shift;
                wall4 |= (shift >= 0) ? localWall4 << shift : localWall4 >>> -shift; 
                seen3 |= (shift >= 0) ? localSeen5 << shift : localSeen5 >>> -shift;
                wall3 |= (shift >= 0) ? localWall5 << shift : localWall5 >>> -shift; 
                seen2 |= (shift >= 0) ? localSeen6 << shift : localSeen6 >>> -shift;
                wall2 |= (shift >= 0) ? localWall6 << shift : localWall6 >>> -shift; 
                seen1 |= (shift >= 0) ? localSeen7 << shift : localSeen7 >>> -shift;
                wall1 |= (shift >= 0) ? localWall7 << shift : localWall7 >>> -shift; 
                seen0 |= (shift >= 0) ? localSeen8 << shift : localSeen8 >>> -shift;
                wall0 |= (shift >= 0) ? localWall8 << shift : localWall8 >>> -shift;
            break;
            
            case 9: 
                seen9 |= (shift >= 0) ? localSeen0 << shift : localSeen0 >>> -shift;
                wall9 |= (shift >= 0) ? localWall0 << shift : localWall0 >>> -shift; 
                seen8 |= (shift >= 0) ? localSeen1 << shift : localSeen1 >>> -shift;
                wall8 |= (shift >= 0) ? localWall1 << shift : localWall1 >>> -shift; 
                seen7 |= (shift >= 0) ? localSeen2 << shift : localSeen2 >>> -shift;
                wall7 |= (shift >= 0) ? localWall2 << shift : localWall2 >>> -shift; 
                seen6 |= (shift >= 0) ? localSeen3 << shift : localSeen3 >>> -shift;
                wall6 |= (shift >= 0) ? localWall3 << shift : localWall3 >>> -shift; 
                seen5 |= (shift >= 0) ? localSeen4 << shift : localSeen4 >>> -shift;
                wall5 |= (shift >= 0) ? localWall4 << shift : localWall4 >>> -shift; 
                seen4 |= (shift >= 0) ? localSeen5 << shift : localSeen5 >>> -shift;
                wall4 |= (shift >= 0) ? localWall5 << shift : localWall5 >>> -shift; 
                seen3 |= (shift >= 0) ? localSeen6 << shift : localSeen6 >>> -shift;
                wall3 |= (shift >= 0) ? localWall6 << shift : localWall6 >>> -shift; 
                seen2 |= (shift >= 0) ? localSeen7 << shift : localSeen7 >>> -shift;
                wall2 |= (shift >= 0) ? localWall7 << shift : localWall7 >>> -shift; 
                seen1 |= (shift >= 0) ? localSeen8 << shift : localSeen8 >>> -shift;
                wall1 |= (shift >= 0) ? localWall8 << shift : localWall8 >>> -shift; 
                seen0 |= (shift >= 0) ? localSeen9 << shift : localSeen9 >>> -shift;
                wall0 |= (shift >= 0) ? localWall9 << shift : localWall9 >>> -shift;
            break;
            
            case 10: 
                seen10 |= (shift >= 0) ? localSeen0 << shift : localSeen0 >>> -shift;
                wall10 |= (shift >= 0) ? localWall0 << shift : localWall0 >>> -shift; 
                seen9 |= (shift >= 0) ? localSeen1 << shift : localSeen1 >>> -shift;
                wall9 |= (shift >= 0) ? localWall1 << shift : localWall1 >>> -shift; 
                seen8 |= (shift >= 0) ? localSeen2 << shift : localSeen2 >>> -shift;
                wall8 |= (shift >= 0) ? localWall2 << shift : localWall2 >>> -shift; 
                seen7 |= (shift >= 0) ? localSeen3 << shift : localSeen3 >>> -shift;
                wall7 |= (shift >= 0) ? localWall3 << shift : localWall3 >>> -shift; 
                seen6 |= (shift >= 0) ? localSeen4 << shift : localSeen4 >>> -shift;
                wall6 |= (shift >= 0) ? localWall4 << shift : localWall4 >>> -shift; 
                seen5 |= (shift >= 0) ? localSeen5 << shift : localSeen5 >>> -shift;
                wall5 |= (shift >= 0) ? localWall5 << shift : localWall5 >>> -shift; 
                seen4 |= (shift >= 0) ? localSeen6 << shift : localSeen6 >>> -shift;
                wall4 |= (shift >= 0) ? localWall6 << shift : localWall6 >>> -shift; 
                seen3 |= (shift >= 0) ? localSeen7 << shift : localSeen7 >>> -shift;
                wall3 |= (shift >= 0) ? localWall7 << shift : localWall7 >>> -shift; 
                seen2 |= (shift >= 0) ? localSeen8 << shift : localSeen8 >>> -shift;
                wall2 |= (shift >= 0) ? localWall8 << shift : localWall8 >>> -shift; 
                seen1 |= (shift >= 0) ? localSeen9 << shift : localSeen9 >>> -shift;
                wall1 |= (shift >= 0) ? localWall9 << shift : localWall9 >>> -shift; 
                seen0 |= (shift >= 0) ? localSeen10 << shift : localSeen10 >>> -shift;
                wall0 |= (shift >= 0) ? localWall10 << shift : localWall10 >>> -shift;
            break;
            
            case 11: 
                seen11 |= (shift >= 0) ? localSeen0 << shift : localSeen0 >>> -shift;
                wall11 |= (shift >= 0) ? localWall0 << shift : localWall0 >>> -shift; 
                seen10 |= (shift >= 0) ? localSeen1 << shift : localSeen1 >>> -shift;
                wall10 |= (shift >= 0) ? localWall1 << shift : localWall1 >>> -shift; 
                seen9 |= (shift >= 0) ? localSeen2 << shift : localSeen2 >>> -shift;
                wall9 |= (shift >= 0) ? localWall2 << shift : localWall2 >>> -shift; 
                seen8 |= (shift >= 0) ? localSeen3 << shift : localSeen3 >>> -shift;
                wall8 |= (shift >= 0) ? localWall3 << shift : localWall3 >>> -shift; 
                seen7 |= (shift >= 0) ? localSeen4 << shift : localSeen4 >>> -shift;
                wall7 |= (shift >= 0) ? localWall4 << shift : localWall4 >>> -shift; 
                seen6 |= (shift >= 0) ? localSeen5 << shift : localSeen5 >>> -shift;
                wall6 |= (shift >= 0) ? localWall5 << shift : localWall5 >>> -shift; 
                seen5 |= (shift >= 0) ? localSeen6 << shift : localSeen6 >>> -shift;
                wall5 |= (shift >= 0) ? localWall6 << shift : localWall6 >>> -shift; 
                seen4 |= (shift >= 0) ? localSeen7 << shift : localSeen7 >>> -shift;
                wall4 |= (shift >= 0) ? localWall7 << shift : localWall7 >>> -shift; 
                seen3 |= (shift >= 0) ? localSeen8 << shift : localSeen8 >>> -shift;
                wall3 |= (shift >= 0) ? localWall8 << shift : localWall8 >>> -shift; 
                seen2 |= (shift >= 0) ? localSeen9 << shift : localSeen9 >>> -shift;
                wall2 |= (shift >= 0) ? localWall9 << shift : localWall9 >>> -shift; 
                seen1 |= (shift >= 0) ? localSeen10 << shift : localSeen10 >>> -shift;
                wall1 |= (shift >= 0) ? localWall10 << shift : localWall10 >>> -shift;
            break;
            
            case 12: 
                seen12 |= (shift >= 0) ? localSeen0 << shift : localSeen0 >>> -shift;
                wall12 |= (shift >= 0) ? localWall0 << shift : localWall0 >>> -shift; 
                seen11 |= (shift >= 0) ? localSeen1 << shift : localSeen1 >>> -shift;
                wall11 |= (shift >= 0) ? localWall1 << shift : localWall1 >>> -shift; 
                seen10 |= (shift >= 0) ? localSeen2 << shift : localSeen2 >>> -shift;
                wall10 |= (shift >= 0) ? localWall2 << shift : localWall2 >>> -shift; 
                seen9 |= (shift >= 0) ? localSeen3 << shift : localSeen3 >>> -shift;
                wall9 |= (shift >= 0) ? localWall3 << shift : localWall3 >>> -shift; 
                seen8 |= (shift >= 0) ? localSeen4 << shift : localSeen4 >>> -shift;
                wall8 |= (shift >= 0) ? localWall4 << shift : localWall4 >>> -shift; 
                seen7 |= (shift >= 0) ? localSeen5 << shift : localSeen5 >>> -shift;
                wall7 |= (shift >= 0) ? localWall5 << shift : localWall5 >>> -shift; 
                seen6 |= (shift >= 0) ? localSeen6 << shift : localSeen6 >>> -shift;
                wall6 |= (shift >= 0) ? localWall6 << shift : localWall6 >>> -shift; 
                seen5 |= (shift >= 0) ? localSeen7 << shift : localSeen7 >>> -shift;
                wall5 |= (shift >= 0) ? localWall7 << shift : localWall7 >>> -shift; 
                seen4 |= (shift >= 0) ? localSeen8 << shift : localSeen8 >>> -shift;
                wall4 |= (shift >= 0) ? localWall8 << shift : localWall8 >>> -shift; 
                seen3 |= (shift >= 0) ? localSeen9 << shift : localSeen9 >>> -shift;
                wall3 |= (shift >= 0) ? localWall9 << shift : localWall9 >>> -shift; 
                seen2 |= (shift >= 0) ? localSeen10 << shift : localSeen10 >>> -shift;
                wall2 |= (shift >= 0) ? localWall10 << shift : localWall10 >>> -shift;
            break;
            
            case 13: 
                seen13 |= (shift >= 0) ? localSeen0 << shift : localSeen0 >>> -shift;
                wall13 |= (shift >= 0) ? localWall0 << shift : localWall0 >>> -shift; 
                seen12 |= (shift >= 0) ? localSeen1 << shift : localSeen1 >>> -shift;
                wall12 |= (shift >= 0) ? localWall1 << shift : localWall1 >>> -shift; 
                seen11 |= (shift >= 0) ? localSeen2 << shift : localSeen2 >>> -shift;
                wall11 |= (shift >= 0) ? localWall2 << shift : localWall2 >>> -shift; 
                seen10 |= (shift >= 0) ? localSeen3 << shift : localSeen3 >>> -shift;
                wall10 |= (shift >= 0) ? localWall3 << shift : localWall3 >>> -shift; 
                seen9 |= (shift >= 0) ? localSeen4 << shift : localSeen4 >>> -shift;
                wall9 |= (shift >= 0) ? localWall4 << shift : localWall4 >>> -shift; 
                seen8 |= (shift >= 0) ? localSeen5 << shift : localSeen5 >>> -shift;
                wall8 |= (shift >= 0) ? localWall5 << shift : localWall5 >>> -shift; 
                seen7 |= (shift >= 0) ? localSeen6 << shift : localSeen6 >>> -shift;
                wall7 |= (shift >= 0) ? localWall6 << shift : localWall6 >>> -shift; 
                seen6 |= (shift >= 0) ? localSeen7 << shift : localSeen7 >>> -shift;
                wall6 |= (shift >= 0) ? localWall7 << shift : localWall7 >>> -shift; 
                seen5 |= (shift >= 0) ? localSeen8 << shift : localSeen8 >>> -shift;
                wall5 |= (shift >= 0) ? localWall8 << shift : localWall8 >>> -shift; 
                seen4 |= (shift >= 0) ? localSeen9 << shift : localSeen9 >>> -shift;
                wall4 |= (shift >= 0) ? localWall9 << shift : localWall9 >>> -shift; 
                seen3 |= (shift >= 0) ? localSeen10 << shift : localSeen10 >>> -shift;
                wall3 |= (shift >= 0) ? localWall10 << shift : localWall10 >>> -shift;
            break;
            
            case 14: 
                seen14 |= (shift >= 0) ? localSeen0 << shift : localSeen0 >>> -shift;
                wall14 |= (shift >= 0) ? localWall0 << shift : localWall0 >>> -shift; 
                seen13 |= (shift >= 0) ? localSeen1 << shift : localSeen1 >>> -shift;
                wall13 |= (shift >= 0) ? localWall1 << shift : localWall1 >>> -shift; 
                seen12 |= (shift >= 0) ? localSeen2 << shift : localSeen2 >>> -shift;
                wall12 |= (shift >= 0) ? localWall2 << shift : localWall2 >>> -shift; 
                seen11 |= (shift >= 0) ? localSeen3 << shift : localSeen3 >>> -shift;
                wall11 |= (shift >= 0) ? localWall3 << shift : localWall3 >>> -shift; 
                seen10 |= (shift >= 0) ? localSeen4 << shift : localSeen4 >>> -shift;
                wall10 |= (shift >= 0) ? localWall4 << shift : localWall4 >>> -shift; 
                seen9 |= (shift >= 0) ? localSeen5 << shift : localSeen5 >>> -shift;
                wall9 |= (shift >= 0) ? localWall5 << shift : localWall5 >>> -shift; 
                seen8 |= (shift >= 0) ? localSeen6 << shift : localSeen6 >>> -shift;
                wall8 |= (shift >= 0) ? localWall6 << shift : localWall6 >>> -shift; 
                seen7 |= (shift >= 0) ? localSeen7 << shift : localSeen7 >>> -shift;
                wall7 |= (shift >= 0) ? localWall7 << shift : localWall7 >>> -shift; 
                seen6 |= (shift >= 0) ? localSeen8 << shift : localSeen8 >>> -shift;
                wall6 |= (shift >= 0) ? localWall8 << shift : localWall8 >>> -shift; 
                seen5 |= (shift >= 0) ? localSeen9 << shift : localSeen9 >>> -shift;
                wall5 |= (shift >= 0) ? localWall9 << shift : localWall9 >>> -shift; 
                seen4 |= (shift >= 0) ? localSeen10 << shift : localSeen10 >>> -shift;
                wall4 |= (shift >= 0) ? localWall10 << shift : localWall10 >>> -shift;
            break;
            
            case 15: 
                seen15 |= (shift >= 0) ? localSeen0 << shift : localSeen0 >>> -shift;
                wall15 |= (shift >= 0) ? localWall0 << shift : localWall0 >>> -shift; 
                seen14 |= (shift >= 0) ? localSeen1 << shift : localSeen1 >>> -shift;
                wall14 |= (shift >= 0) ? localWall1 << shift : localWall1 >>> -shift; 
                seen13 |= (shift >= 0) ? localSeen2 << shift : localSeen2 >>> -shift;
                wall13 |= (shift >= 0) ? localWall2 << shift : localWall2 >>> -shift; 
                seen12 |= (shift >= 0) ? localSeen3 << shift : localSeen3 >>> -shift;
                wall12 |= (shift >= 0) ? localWall3 << shift : localWall3 >>> -shift; 
                seen11 |= (shift >= 0) ? localSeen4 << shift : localSeen4 >>> -shift;
                wall11 |= (shift >= 0) ? localWall4 << shift : localWall4 >>> -shift; 
                seen10 |= (shift >= 0) ? localSeen5 << shift : localSeen5 >>> -shift;
                wall10 |= (shift >= 0) ? localWall5 << shift : localWall5 >>> -shift; 
                seen9 |= (shift >= 0) ? localSeen6 << shift : localSeen6 >>> -shift;
                wall9 |= (shift >= 0) ? localWall6 << shift : localWall6 >>> -shift; 
                seen8 |= (shift >= 0) ? localSeen7 << shift : localSeen7 >>> -shift;
                wall8 |= (shift >= 0) ? localWall7 << shift : localWall7 >>> -shift; 
                seen7 |= (shift >= 0) ? localSeen8 << shift : localSeen8 >>> -shift;
                wall7 |= (shift >= 0) ? localWall8 << shift : localWall8 >>> -shift; 
                seen6 |= (shift >= 0) ? localSeen9 << shift : localSeen9 >>> -shift;
                wall6 |= (shift >= 0) ? localWall9 << shift : localWall9 >>> -shift; 
                seen5 |= (shift >= 0) ? localSeen10 << shift : localSeen10 >>> -shift;
                wall5 |= (shift >= 0) ? localWall10 << shift : localWall10 >>> -shift;
            break;
            
            case 16: 
                seen16 |= (shift >= 0) ? localSeen0 << shift : localSeen0 >>> -shift;
                wall16 |= (shift >= 0) ? localWall0 << shift : localWall0 >>> -shift; 
                seen15 |= (shift >= 0) ? localSeen1 << shift : localSeen1 >>> -shift;
                wall15 |= (shift >= 0) ? localWall1 << shift : localWall1 >>> -shift; 
                seen14 |= (shift >= 0) ? localSeen2 << shift : localSeen2 >>> -shift;
                wall14 |= (shift >= 0) ? localWall2 << shift : localWall2 >>> -shift; 
                seen13 |= (shift >= 0) ? localSeen3 << shift : localSeen3 >>> -shift;
                wall13 |= (shift >= 0) ? localWall3 << shift : localWall3 >>> -shift; 
                seen12 |= (shift >= 0) ? localSeen4 << shift : localSeen4 >>> -shift;
                wall12 |= (shift >= 0) ? localWall4 << shift : localWall4 >>> -shift; 
                seen11 |= (shift >= 0) ? localSeen5 << shift : localSeen5 >>> -shift;
                wall11 |= (shift >= 0) ? localWall5 << shift : localWall5 >>> -shift; 
                seen10 |= (shift >= 0) ? localSeen6 << shift : localSeen6 >>> -shift;
                wall10 |= (shift >= 0) ? localWall6 << shift : localWall6 >>> -shift; 
                seen9 |= (shift >= 0) ? localSeen7 << shift : localSeen7 >>> -shift;
                wall9 |= (shift >= 0) ? localWall7 << shift : localWall7 >>> -shift; 
                seen8 |= (shift >= 0) ? localSeen8 << shift : localSeen8 >>> -shift;
                wall8 |= (shift >= 0) ? localWall8 << shift : localWall8 >>> -shift; 
                seen7 |= (shift >= 0) ? localSeen9 << shift : localSeen9 >>> -shift;
                wall7 |= (shift >= 0) ? localWall9 << shift : localWall9 >>> -shift; 
                seen6 |= (shift >= 0) ? localSeen10 << shift : localSeen10 >>> -shift;
                wall6 |= (shift >= 0) ? localWall10 << shift : localWall10 >>> -shift;
            break;
            
            case 17: 
                seen17 |= (shift >= 0) ? localSeen0 << shift : localSeen0 >>> -shift;
                wall17 |= (shift >= 0) ? localWall0 << shift : localWall0 >>> -shift; 
                seen16 |= (shift >= 0) ? localSeen1 << shift : localSeen1 >>> -shift;
                wall16 |= (shift >= 0) ? localWall1 << shift : localWall1 >>> -shift; 
                seen15 |= (shift >= 0) ? localSeen2 << shift : localSeen2 >>> -shift;
                wall15 |= (shift >= 0) ? localWall2 << shift : localWall2 >>> -shift; 
                seen14 |= (shift >= 0) ? localSeen3 << shift : localSeen3 >>> -shift;
                wall14 |= (shift >= 0) ? localWall3 << shift : localWall3 >>> -shift; 
                seen13 |= (shift >= 0) ? localSeen4 << shift : localSeen4 >>> -shift;
                wall13 |= (shift >= 0) ? localWall4 << shift : localWall4 >>> -shift; 
                seen12 |= (shift >= 0) ? localSeen5 << shift : localSeen5 >>> -shift;
                wall12 |= (shift >= 0) ? localWall5 << shift : localWall5 >>> -shift; 
                seen11 |= (shift >= 0) ? localSeen6 << shift : localSeen6 >>> -shift;
                wall11 |= (shift >= 0) ? localWall6 << shift : localWall6 >>> -shift; 
                seen10 |= (shift >= 0) ? localSeen7 << shift : localSeen7 >>> -shift;
                wall10 |= (shift >= 0) ? localWall7 << shift : localWall7 >>> -shift; 
                seen9 |= (shift >= 0) ? localSeen8 << shift : localSeen8 >>> -shift;
                wall9 |= (shift >= 0) ? localWall8 << shift : localWall8 >>> -shift; 
                seen8 |= (shift >= 0) ? localSeen9 << shift : localSeen9 >>> -shift;
                wall8 |= (shift >= 0) ? localWall9 << shift : localWall9 >>> -shift; 
                seen7 |= (shift >= 0) ? localSeen10 << shift : localSeen10 >>> -shift;
                wall7 |= (shift >= 0) ? localWall10 << shift : localWall10 >>> -shift;
            break;
            
            case 18: 
                seen18 |= (shift >= 0) ? localSeen0 << shift : localSeen0 >>> -shift;
                wall18 |= (shift >= 0) ? localWall0 << shift : localWall0 >>> -shift; 
                seen17 |= (shift >= 0) ? localSeen1 << shift : localSeen1 >>> -shift;
                wall17 |= (shift >= 0) ? localWall1 << shift : localWall1 >>> -shift; 
                seen16 |= (shift >= 0) ? localSeen2 << shift : localSeen2 >>> -shift;
                wall16 |= (shift >= 0) ? localWall2 << shift : localWall2 >>> -shift; 
                seen15 |= (shift >= 0) ? localSeen3 << shift : localSeen3 >>> -shift;
                wall15 |= (shift >= 0) ? localWall3 << shift : localWall3 >>> -shift; 
                seen14 |= (shift >= 0) ? localSeen4 << shift : localSeen4 >>> -shift;
                wall14 |= (shift >= 0) ? localWall4 << shift : localWall4 >>> -shift; 
                seen13 |= (shift >= 0) ? localSeen5 << shift : localSeen5 >>> -shift;
                wall13 |= (shift >= 0) ? localWall5 << shift : localWall5 >>> -shift; 
                seen12 |= (shift >= 0) ? localSeen6 << shift : localSeen6 >>> -shift;
                wall12 |= (shift >= 0) ? localWall6 << shift : localWall6 >>> -shift; 
                seen11 |= (shift >= 0) ? localSeen7 << shift : localSeen7 >>> -shift;
                wall11 |= (shift >= 0) ? localWall7 << shift : localWall7 >>> -shift; 
                seen10 |= (shift >= 0) ? localSeen8 << shift : localSeen8 >>> -shift;
                wall10 |= (shift >= 0) ? localWall8 << shift : localWall8 >>> -shift; 
                seen9 |= (shift >= 0) ? localSeen9 << shift : localSeen9 >>> -shift;
                wall9 |= (shift >= 0) ? localWall9 << shift : localWall9 >>> -shift; 
                seen8 |= (shift >= 0) ? localSeen10 << shift : localSeen10 >>> -shift;
                wall8 |= (shift >= 0) ? localWall10 << shift : localWall10 >>> -shift;
            break;
            
            case 19: 
                seen19 |= (shift >= 0) ? localSeen0 << shift : localSeen0 >>> -shift;
                wall19 |= (shift >= 0) ? localWall0 << shift : localWall0 >>> -shift; 
                seen18 |= (shift >= 0) ? localSeen1 << shift : localSeen1 >>> -shift;
                wall18 |= (shift >= 0) ? localWall1 << shift : localWall1 >>> -shift; 
                seen17 |= (shift >= 0) ? localSeen2 << shift : localSeen2 >>> -shift;
                wall17 |= (shift >= 0) ? localWall2 << shift : localWall2 >>> -shift; 
                seen16 |= (shift >= 0) ? localSeen3 << shift : localSeen3 >>> -shift;
                wall16 |= (shift >= 0) ? localWall3 << shift : localWall3 >>> -shift; 
                seen15 |= (shift >= 0) ? localSeen4 << shift : localSeen4 >>> -shift;
                wall15 |= (shift >= 0) ? localWall4 << shift : localWall4 >>> -shift; 
                seen14 |= (shift >= 0) ? localSeen5 << shift : localSeen5 >>> -shift;
                wall14 |= (shift >= 0) ? localWall5 << shift : localWall5 >>> -shift; 
                seen13 |= (shift >= 0) ? localSeen6 << shift : localSeen6 >>> -shift;
                wall13 |= (shift >= 0) ? localWall6 << shift : localWall6 >>> -shift; 
                seen12 |= (shift >= 0) ? localSeen7 << shift : localSeen7 >>> -shift;
                wall12 |= (shift >= 0) ? localWall7 << shift : localWall7 >>> -shift; 
                seen11 |= (shift >= 0) ? localSeen8 << shift : localSeen8 >>> -shift;
                wall11 |= (shift >= 0) ? localWall8 << shift : localWall8 >>> -shift; 
                seen10 |= (shift >= 0) ? localSeen9 << shift : localSeen9 >>> -shift;
                wall10 |= (shift >= 0) ? localWall9 << shift : localWall9 >>> -shift; 
                seen9 |= (shift >= 0) ? localSeen10 << shift : localSeen10 >>> -shift;
                wall9 |= (shift >= 0) ? localWall10 << shift : localWall10 >>> -shift;
            break;
            
            case 20: 
                seen20 |= (shift >= 0) ? localSeen0 << shift : localSeen0 >>> -shift;
                wall20 |= (shift >= 0) ? localWall0 << shift : localWall0 >>> -shift; 
                seen19 |= (shift >= 0) ? localSeen1 << shift : localSeen1 >>> -shift;
                wall19 |= (shift >= 0) ? localWall1 << shift : localWall1 >>> -shift; 
                seen18 |= (shift >= 0) ? localSeen2 << shift : localSeen2 >>> -shift;
                wall18 |= (shift >= 0) ? localWall2 << shift : localWall2 >>> -shift; 
                seen17 |= (shift >= 0) ? localSeen3 << shift : localSeen3 >>> -shift;
                wall17 |= (shift >= 0) ? localWall3 << shift : localWall3 >>> -shift; 
                seen16 |= (shift >= 0) ? localSeen4 << shift : localSeen4 >>> -shift;
                wall16 |= (shift >= 0) ? localWall4 << shift : localWall4 >>> -shift; 
                seen15 |= (shift >= 0) ? localSeen5 << shift : localSeen5 >>> -shift;
                wall15 |= (shift >= 0) ? localWall5 << shift : localWall5 >>> -shift; 
                seen14 |= (shift >= 0) ? localSeen6 << shift : localSeen6 >>> -shift;
                wall14 |= (shift >= 0) ? localWall6 << shift : localWall6 >>> -shift; 
                seen13 |= (shift >= 0) ? localSeen7 << shift : localSeen7 >>> -shift;
                wall13 |= (shift >= 0) ? localWall7 << shift : localWall7 >>> -shift; 
                seen12 |= (shift >= 0) ? localSeen8 << shift : localSeen8 >>> -shift;
                wall12 |= (shift >= 0) ? localWall8 << shift : localWall8 >>> -shift; 
                seen11 |= (shift >= 0) ? localSeen9 << shift : localSeen9 >>> -shift;
                wall11 |= (shift >= 0) ? localWall9 << shift : localWall9 >>> -shift; 
                seen10 |= (shift >= 0) ? localSeen10 << shift : localSeen10 >>> -shift;
                wall10 |= (shift >= 0) ? localWall10 << shift : localWall10 >>> -shift;
            break;
            
            case 21: 
                seen21 |= (shift >= 0) ? localSeen0 << shift : localSeen0 >>> -shift;
                wall21 |= (shift >= 0) ? localWall0 << shift : localWall0 >>> -shift; 
                seen20 |= (shift >= 0) ? localSeen1 << shift : localSeen1 >>> -shift;
                wall20 |= (shift >= 0) ? localWall1 << shift : localWall1 >>> -shift; 
                seen19 |= (shift >= 0) ? localSeen2 << shift : localSeen2 >>> -shift;
                wall19 |= (shift >= 0) ? localWall2 << shift : localWall2 >>> -shift; 
                seen18 |= (shift >= 0) ? localSeen3 << shift : localSeen3 >>> -shift;
                wall18 |= (shift >= 0) ? localWall3 << shift : localWall3 >>> -shift; 
                seen17 |= (shift >= 0) ? localSeen4 << shift : localSeen4 >>> -shift;
                wall17 |= (shift >= 0) ? localWall4 << shift : localWall4 >>> -shift; 
                seen16 |= (shift >= 0) ? localSeen5 << shift : localSeen5 >>> -shift;
                wall16 |= (shift >= 0) ? localWall5 << shift : localWall5 >>> -shift; 
                seen15 |= (shift >= 0) ? localSeen6 << shift : localSeen6 >>> -shift;
                wall15 |= (shift >= 0) ? localWall6 << shift : localWall6 >>> -shift; 
                seen14 |= (shift >= 0) ? localSeen7 << shift : localSeen7 >>> -shift;
                wall14 |= (shift >= 0) ? localWall7 << shift : localWall7 >>> -shift; 
                seen13 |= (shift >= 0) ? localSeen8 << shift : localSeen8 >>> -shift;
                wall13 |= (shift >= 0) ? localWall8 << shift : localWall8 >>> -shift; 
                seen12 |= (shift >= 0) ? localSeen9 << shift : localSeen9 >>> -shift;
                wall12 |= (shift >= 0) ? localWall9 << shift : localWall9 >>> -shift; 
                seen11 |= (shift >= 0) ? localSeen10 << shift : localSeen10 >>> -shift;
                wall11 |= (shift >= 0) ? localWall10 << shift : localWall10 >>> -shift;
            break;
            
            case 22: 
                seen22 |= (shift >= 0) ? localSeen0 << shift : localSeen0 >>> -shift;
                wall22 |= (shift >= 0) ? localWall0 << shift : localWall0 >>> -shift; 
                seen21 |= (shift >= 0) ? localSeen1 << shift : localSeen1 >>> -shift;
                wall21 |= (shift >= 0) ? localWall1 << shift : localWall1 >>> -shift; 
                seen20 |= (shift >= 0) ? localSeen2 << shift : localSeen2 >>> -shift;
                wall20 |= (shift >= 0) ? localWall2 << shift : localWall2 >>> -shift; 
                seen19 |= (shift >= 0) ? localSeen3 << shift : localSeen3 >>> -shift;
                wall19 |= (shift >= 0) ? localWall3 << shift : localWall3 >>> -shift; 
                seen18 |= (shift >= 0) ? localSeen4 << shift : localSeen4 >>> -shift;
                wall18 |= (shift >= 0) ? localWall4 << shift : localWall4 >>> -shift; 
                seen17 |= (shift >= 0) ? localSeen5 << shift : localSeen5 >>> -shift;
                wall17 |= (shift >= 0) ? localWall5 << shift : localWall5 >>> -shift; 
                seen16 |= (shift >= 0) ? localSeen6 << shift : localSeen6 >>> -shift;
                wall16 |= (shift >= 0) ? localWall6 << shift : localWall6 >>> -shift; 
                seen15 |= (shift >= 0) ? localSeen7 << shift : localSeen7 >>> -shift;
                wall15 |= (shift >= 0) ? localWall7 << shift : localWall7 >>> -shift; 
                seen14 |= (shift >= 0) ? localSeen8 << shift : localSeen8 >>> -shift;
                wall14 |= (shift >= 0) ? localWall8 << shift : localWall8 >>> -shift; 
                seen13 |= (shift >= 0) ? localSeen9 << shift : localSeen9 >>> -shift;
                wall13 |= (shift >= 0) ? localWall9 << shift : localWall9 >>> -shift; 
                seen12 |= (shift >= 0) ? localSeen10 << shift : localSeen10 >>> -shift;
                wall12 |= (shift >= 0) ? localWall10 << shift : localWall10 >>> -shift;
            break;
            
            case 23: 
                seen23 |= (shift >= 0) ? localSeen0 << shift : localSeen0 >>> -shift;
                wall23 |= (shift >= 0) ? localWall0 << shift : localWall0 >>> -shift; 
                seen22 |= (shift >= 0) ? localSeen1 << shift : localSeen1 >>> -shift;
                wall22 |= (shift >= 0) ? localWall1 << shift : localWall1 >>> -shift; 
                seen21 |= (shift >= 0) ? localSeen2 << shift : localSeen2 >>> -shift;
                wall21 |= (shift >= 0) ? localWall2 << shift : localWall2 >>> -shift; 
                seen20 |= (shift >= 0) ? localSeen3 << shift : localSeen3 >>> -shift;
                wall20 |= (shift >= 0) ? localWall3 << shift : localWall3 >>> -shift; 
                seen19 |= (shift >= 0) ? localSeen4 << shift : localSeen4 >>> -shift;
                wall19 |= (shift >= 0) ? localWall4 << shift : localWall4 >>> -shift; 
                seen18 |= (shift >= 0) ? localSeen5 << shift : localSeen5 >>> -shift;
                wall18 |= (shift >= 0) ? localWall5 << shift : localWall5 >>> -shift; 
                seen17 |= (shift >= 0) ? localSeen6 << shift : localSeen6 >>> -shift;
                wall17 |= (shift >= 0) ? localWall6 << shift : localWall6 >>> -shift; 
                seen16 |= (shift >= 0) ? localSeen7 << shift : localSeen7 >>> -shift;
                wall16 |= (shift >= 0) ? localWall7 << shift : localWall7 >>> -shift; 
                seen15 |= (shift >= 0) ? localSeen8 << shift : localSeen8 >>> -shift;
                wall15 |= (shift >= 0) ? localWall8 << shift : localWall8 >>> -shift; 
                seen14 |= (shift >= 0) ? localSeen9 << shift : localSeen9 >>> -shift;
                wall14 |= (shift >= 0) ? localWall9 << shift : localWall9 >>> -shift; 
                seen13 |= (shift >= 0) ? localSeen10 << shift : localSeen10 >>> -shift;
                wall13 |= (shift >= 0) ? localWall10 << shift : localWall10 >>> -shift;
            break;
            
            case 24: 
                seen24 |= (shift >= 0) ? localSeen0 << shift : localSeen0 >>> -shift;
                wall24 |= (shift >= 0) ? localWall0 << shift : localWall0 >>> -shift; 
                seen23 |= (shift >= 0) ? localSeen1 << shift : localSeen1 >>> -shift;
                wall23 |= (shift >= 0) ? localWall1 << shift : localWall1 >>> -shift; 
                seen22 |= (shift >= 0) ? localSeen2 << shift : localSeen2 >>> -shift;
                wall22 |= (shift >= 0) ? localWall2 << shift : localWall2 >>> -shift; 
                seen21 |= (shift >= 0) ? localSeen3 << shift : localSeen3 >>> -shift;
                wall21 |= (shift >= 0) ? localWall3 << shift : localWall3 >>> -shift; 
                seen20 |= (shift >= 0) ? localSeen4 << shift : localSeen4 >>> -shift;
                wall20 |= (shift >= 0) ? localWall4 << shift : localWall4 >>> -shift; 
                seen19 |= (shift >= 0) ? localSeen5 << shift : localSeen5 >>> -shift;
                wall19 |= (shift >= 0) ? localWall5 << shift : localWall5 >>> -shift; 
                seen18 |= (shift >= 0) ? localSeen6 << shift : localSeen6 >>> -shift;
                wall18 |= (shift >= 0) ? localWall6 << shift : localWall6 >>> -shift; 
                seen17 |= (shift >= 0) ? localSeen7 << shift : localSeen7 >>> -shift;
                wall17 |= (shift >= 0) ? localWall7 << shift : localWall7 >>> -shift; 
                seen16 |= (shift >= 0) ? localSeen8 << shift : localSeen8 >>> -shift;
                wall16 |= (shift >= 0) ? localWall8 << shift : localWall8 >>> -shift; 
                seen15 |= (shift >= 0) ? localSeen9 << shift : localSeen9 >>> -shift;
                wall15 |= (shift >= 0) ? localWall9 << shift : localWall9 >>> -shift; 
                seen14 |= (shift >= 0) ? localSeen10 << shift : localSeen10 >>> -shift;
                wall14 |= (shift >= 0) ? localWall10 << shift : localWall10 >>> -shift;
            break;
            
            case 25: 
                seen25 |= (shift >= 0) ? localSeen0 << shift : localSeen0 >>> -shift;
                wall25 |= (shift >= 0) ? localWall0 << shift : localWall0 >>> -shift; 
                seen24 |= (shift >= 0) ? localSeen1 << shift : localSeen1 >>> -shift;
                wall24 |= (shift >= 0) ? localWall1 << shift : localWall1 >>> -shift; 
                seen23 |= (shift >= 0) ? localSeen2 << shift : localSeen2 >>> -shift;
                wall23 |= (shift >= 0) ? localWall2 << shift : localWall2 >>> -shift; 
                seen22 |= (shift >= 0) ? localSeen3 << shift : localSeen3 >>> -shift;
                wall22 |= (shift >= 0) ? localWall3 << shift : localWall3 >>> -shift; 
                seen21 |= (shift >= 0) ? localSeen4 << shift : localSeen4 >>> -shift;
                wall21 |= (shift >= 0) ? localWall4 << shift : localWall4 >>> -shift; 
                seen20 |= (shift >= 0) ? localSeen5 << shift : localSeen5 >>> -shift;
                wall20 |= (shift >= 0) ? localWall5 << shift : localWall5 >>> -shift; 
                seen19 |= (shift >= 0) ? localSeen6 << shift : localSeen6 >>> -shift;
                wall19 |= (shift >= 0) ? localWall6 << shift : localWall6 >>> -shift; 
                seen18 |= (shift >= 0) ? localSeen7 << shift : localSeen7 >>> -shift;
                wall18 |= (shift >= 0) ? localWall7 << shift : localWall7 >>> -shift; 
                seen17 |= (shift >= 0) ? localSeen8 << shift : localSeen8 >>> -shift;
                wall17 |= (shift >= 0) ? localWall8 << shift : localWall8 >>> -shift; 
                seen16 |= (shift >= 0) ? localSeen9 << shift : localSeen9 >>> -shift;
                wall16 |= (shift >= 0) ? localWall9 << shift : localWall9 >>> -shift; 
                seen15 |= (shift >= 0) ? localSeen10 << shift : localSeen10 >>> -shift;
                wall15 |= (shift >= 0) ? localWall10 << shift : localWall10 >>> -shift;
            break;
            
            case 26: 
                seen26 |= (shift >= 0) ? localSeen0 << shift : localSeen0 >>> -shift;
                wall26 |= (shift >= 0) ? localWall0 << shift : localWall0 >>> -shift; 
                seen25 |= (shift >= 0) ? localSeen1 << shift : localSeen1 >>> -shift;
                wall25 |= (shift >= 0) ? localWall1 << shift : localWall1 >>> -shift; 
                seen24 |= (shift >= 0) ? localSeen2 << shift : localSeen2 >>> -shift;
                wall24 |= (shift >= 0) ? localWall2 << shift : localWall2 >>> -shift; 
                seen23 |= (shift >= 0) ? localSeen3 << shift : localSeen3 >>> -shift;
                wall23 |= (shift >= 0) ? localWall3 << shift : localWall3 >>> -shift; 
                seen22 |= (shift >= 0) ? localSeen4 << shift : localSeen4 >>> -shift;
                wall22 |= (shift >= 0) ? localWall4 << shift : localWall4 >>> -shift; 
                seen21 |= (shift >= 0) ? localSeen5 << shift : localSeen5 >>> -shift;
                wall21 |= (shift >= 0) ? localWall5 << shift : localWall5 >>> -shift; 
                seen20 |= (shift >= 0) ? localSeen6 << shift : localSeen6 >>> -shift;
                wall20 |= (shift >= 0) ? localWall6 << shift : localWall6 >>> -shift; 
                seen19 |= (shift >= 0) ? localSeen7 << shift : localSeen7 >>> -shift;
                wall19 |= (shift >= 0) ? localWall7 << shift : localWall7 >>> -shift; 
                seen18 |= (shift >= 0) ? localSeen8 << shift : localSeen8 >>> -shift;
                wall18 |= (shift >= 0) ? localWall8 << shift : localWall8 >>> -shift; 
                seen17 |= (shift >= 0) ? localSeen9 << shift : localSeen9 >>> -shift;
                wall17 |= (shift >= 0) ? localWall9 << shift : localWall9 >>> -shift; 
                seen16 |= (shift >= 0) ? localSeen10 << shift : localSeen10 >>> -shift;
                wall16 |= (shift >= 0) ? localWall10 << shift : localWall10 >>> -shift;
            break;
            
            case 27: 
                seen27 |= (shift >= 0) ? localSeen0 << shift : localSeen0 >>> -shift;
                wall27 |= (shift >= 0) ? localWall0 << shift : localWall0 >>> -shift; 
                seen26 |= (shift >= 0) ? localSeen1 << shift : localSeen1 >>> -shift;
                wall26 |= (shift >= 0) ? localWall1 << shift : localWall1 >>> -shift; 
                seen25 |= (shift >= 0) ? localSeen2 << shift : localSeen2 >>> -shift;
                wall25 |= (shift >= 0) ? localWall2 << shift : localWall2 >>> -shift; 
                seen24 |= (shift >= 0) ? localSeen3 << shift : localSeen3 >>> -shift;
                wall24 |= (shift >= 0) ? localWall3 << shift : localWall3 >>> -shift; 
                seen23 |= (shift >= 0) ? localSeen4 << shift : localSeen4 >>> -shift;
                wall23 |= (shift >= 0) ? localWall4 << shift : localWall4 >>> -shift; 
                seen22 |= (shift >= 0) ? localSeen5 << shift : localSeen5 >>> -shift;
                wall22 |= (shift >= 0) ? localWall5 << shift : localWall5 >>> -shift; 
                seen21 |= (shift >= 0) ? localSeen6 << shift : localSeen6 >>> -shift;
                wall21 |= (shift >= 0) ? localWall6 << shift : localWall6 >>> -shift; 
                seen20 |= (shift >= 0) ? localSeen7 << shift : localSeen7 >>> -shift;
                wall20 |= (shift >= 0) ? localWall7 << shift : localWall7 >>> -shift; 
                seen19 |= (shift >= 0) ? localSeen8 << shift : localSeen8 >>> -shift;
                wall19 |= (shift >= 0) ? localWall8 << shift : localWall8 >>> -shift; 
                seen18 |= (shift >= 0) ? localSeen9 << shift : localSeen9 >>> -shift;
                wall18 |= (shift >= 0) ? localWall9 << shift : localWall9 >>> -shift; 
                seen17 |= (shift >= 0) ? localSeen10 << shift : localSeen10 >>> -shift;
                wall17 |= (shift >= 0) ? localWall10 << shift : localWall10 >>> -shift;
            break;
            
            case 28: 
                seen28 |= (shift >= 0) ? localSeen0 << shift : localSeen0 >>> -shift;
                wall28 |= (shift >= 0) ? localWall0 << shift : localWall0 >>> -shift; 
                seen27 |= (shift >= 0) ? localSeen1 << shift : localSeen1 >>> -shift;
                wall27 |= (shift >= 0) ? localWall1 << shift : localWall1 >>> -shift; 
                seen26 |= (shift >= 0) ? localSeen2 << shift : localSeen2 >>> -shift;
                wall26 |= (shift >= 0) ? localWall2 << shift : localWall2 >>> -shift; 
                seen25 |= (shift >= 0) ? localSeen3 << shift : localSeen3 >>> -shift;
                wall25 |= (shift >= 0) ? localWall3 << shift : localWall3 >>> -shift; 
                seen24 |= (shift >= 0) ? localSeen4 << shift : localSeen4 >>> -shift;
                wall24 |= (shift >= 0) ? localWall4 << shift : localWall4 >>> -shift; 
                seen23 |= (shift >= 0) ? localSeen5 << shift : localSeen5 >>> -shift;
                wall23 |= (shift >= 0) ? localWall5 << shift : localWall5 >>> -shift; 
                seen22 |= (shift >= 0) ? localSeen6 << shift : localSeen6 >>> -shift;
                wall22 |= (shift >= 0) ? localWall6 << shift : localWall6 >>> -shift; 
                seen21 |= (shift >= 0) ? localSeen7 << shift : localSeen7 >>> -shift;
                wall21 |= (shift >= 0) ? localWall7 << shift : localWall7 >>> -shift; 
                seen20 |= (shift >= 0) ? localSeen8 << shift : localSeen8 >>> -shift;
                wall20 |= (shift >= 0) ? localWall8 << shift : localWall8 >>> -shift; 
                seen19 |= (shift >= 0) ? localSeen9 << shift : localSeen9 >>> -shift;
                wall19 |= (shift >= 0) ? localWall9 << shift : localWall9 >>> -shift; 
                seen18 |= (shift >= 0) ? localSeen10 << shift : localSeen10 >>> -shift;
                wall18 |= (shift >= 0) ? localWall10 << shift : localWall10 >>> -shift;
            break;
            
            case 29: 
                seen29 |= (shift >= 0) ? localSeen0 << shift : localSeen0 >>> -shift;
                wall29 |= (shift >= 0) ? localWall0 << shift : localWall0 >>> -shift; 
                seen28 |= (shift >= 0) ? localSeen1 << shift : localSeen1 >>> -shift;
                wall28 |= (shift >= 0) ? localWall1 << shift : localWall1 >>> -shift; 
                seen27 |= (shift >= 0) ? localSeen2 << shift : localSeen2 >>> -shift;
                wall27 |= (shift >= 0) ? localWall2 << shift : localWall2 >>> -shift; 
                seen26 |= (shift >= 0) ? localSeen3 << shift : localSeen3 >>> -shift;
                wall26 |= (shift >= 0) ? localWall3 << shift : localWall3 >>> -shift; 
                seen25 |= (shift >= 0) ? localSeen4 << shift : localSeen4 >>> -shift;
                wall25 |= (shift >= 0) ? localWall4 << shift : localWall4 >>> -shift; 
                seen24 |= (shift >= 0) ? localSeen5 << shift : localSeen5 >>> -shift;
                wall24 |= (shift >= 0) ? localWall5 << shift : localWall5 >>> -shift; 
                seen23 |= (shift >= 0) ? localSeen6 << shift : localSeen6 >>> -shift;
                wall23 |= (shift >= 0) ? localWall6 << shift : localWall6 >>> -shift; 
                seen22 |= (shift >= 0) ? localSeen7 << shift : localSeen7 >>> -shift;
                wall22 |= (shift >= 0) ? localWall7 << shift : localWall7 >>> -shift; 
                seen21 |= (shift >= 0) ? localSeen8 << shift : localSeen8 >>> -shift;
                wall21 |= (shift >= 0) ? localWall8 << shift : localWall8 >>> -shift; 
                seen20 |= (shift >= 0) ? localSeen9 << shift : localSeen9 >>> -shift;
                wall20 |= (shift >= 0) ? localWall9 << shift : localWall9 >>> -shift; 
                seen19 |= (shift >= 0) ? localSeen10 << shift : localSeen10 >>> -shift;
                wall19 |= (shift >= 0) ? localWall10 << shift : localWall10 >>> -shift;
            break;
            
            case 30: 
                seen30 |= (shift >= 0) ? localSeen0 << shift : localSeen0 >>> -shift;
                wall30 |= (shift >= 0) ? localWall0 << shift : localWall0 >>> -shift; 
                seen29 |= (shift >= 0) ? localSeen1 << shift : localSeen1 >>> -shift;
                wall29 |= (shift >= 0) ? localWall1 << shift : localWall1 >>> -shift; 
                seen28 |= (shift >= 0) ? localSeen2 << shift : localSeen2 >>> -shift;
                wall28 |= (shift >= 0) ? localWall2 << shift : localWall2 >>> -shift; 
                seen27 |= (shift >= 0) ? localSeen3 << shift : localSeen3 >>> -shift;
                wall27 |= (shift >= 0) ? localWall3 << shift : localWall3 >>> -shift; 
                seen26 |= (shift >= 0) ? localSeen4 << shift : localSeen4 >>> -shift;
                wall26 |= (shift >= 0) ? localWall4 << shift : localWall4 >>> -shift; 
                seen25 |= (shift >= 0) ? localSeen5 << shift : localSeen5 >>> -shift;
                wall25 |= (shift >= 0) ? localWall5 << shift : localWall5 >>> -shift; 
                seen24 |= (shift >= 0) ? localSeen6 << shift : localSeen6 >>> -shift;
                wall24 |= (shift >= 0) ? localWall6 << shift : localWall6 >>> -shift; 
                seen23 |= (shift >= 0) ? localSeen7 << shift : localSeen7 >>> -shift;
                wall23 |= (shift >= 0) ? localWall7 << shift : localWall7 >>> -shift; 
                seen22 |= (shift >= 0) ? localSeen8 << shift : localSeen8 >>> -shift;
                wall22 |= (shift >= 0) ? localWall8 << shift : localWall8 >>> -shift; 
                seen21 |= (shift >= 0) ? localSeen9 << shift : localSeen9 >>> -shift;
                wall21 |= (shift >= 0) ? localWall9 << shift : localWall9 >>> -shift; 
                seen20 |= (shift >= 0) ? localSeen10 << shift : localSeen10 >>> -shift;
                wall20 |= (shift >= 0) ? localWall10 << shift : localWall10 >>> -shift;
            break;
            
        }
    }

    private static void updateGlobalVisionHi(int topY) {
        int shift = 56 - rc.getLocation().x;
        switch(topY) {
            
            case 31: 
                seen31 |= (shift >= 0) ? localSeen0 << shift : localSeen0 >>> -shift;
                wall31 |= (shift >= 0) ? localWall0 << shift : localWall0 >>> -shift; 
                seen30 |= (shift >= 0) ? localSeen1 << shift : localSeen1 >>> -shift;
                wall30 |= (shift >= 0) ? localWall1 << shift : localWall1 >>> -shift; 
                seen29 |= (shift >= 0) ? localSeen2 << shift : localSeen2 >>> -shift;
                wall29 |= (shift >= 0) ? localWall2 << shift : localWall2 >>> -shift; 
                seen28 |= (shift >= 0) ? localSeen3 << shift : localSeen3 >>> -shift;
                wall28 |= (shift >= 0) ? localWall3 << shift : localWall3 >>> -shift; 
                seen27 |= (shift >= 0) ? localSeen4 << shift : localSeen4 >>> -shift;
                wall27 |= (shift >= 0) ? localWall4 << shift : localWall4 >>> -shift; 
                seen26 |= (shift >= 0) ? localSeen5 << shift : localSeen5 >>> -shift;
                wall26 |= (shift >= 0) ? localWall5 << shift : localWall5 >>> -shift; 
                seen25 |= (shift >= 0) ? localSeen6 << shift : localSeen6 >>> -shift;
                wall25 |= (shift >= 0) ? localWall6 << shift : localWall6 >>> -shift; 
                seen24 |= (shift >= 0) ? localSeen7 << shift : localSeen7 >>> -shift;
                wall24 |= (shift >= 0) ? localWall7 << shift : localWall7 >>> -shift; 
                seen23 |= (shift >= 0) ? localSeen8 << shift : localSeen8 >>> -shift;
                wall23 |= (shift >= 0) ? localWall8 << shift : localWall8 >>> -shift; 
                seen22 |= (shift >= 0) ? localSeen9 << shift : localSeen9 >>> -shift;
                wall22 |= (shift >= 0) ? localWall9 << shift : localWall9 >>> -shift; 
                seen21 |= (shift >= 0) ? localSeen10 << shift : localSeen10 >>> -shift;
                wall21 |= (shift >= 0) ? localWall10 << shift : localWall10 >>> -shift;
            break;
            
            case 32: 
                seen32 |= (shift >= 0) ? localSeen0 << shift : localSeen0 >>> -shift;
                wall32 |= (shift >= 0) ? localWall0 << shift : localWall0 >>> -shift; 
                seen31 |= (shift >= 0) ? localSeen1 << shift : localSeen1 >>> -shift;
                wall31 |= (shift >= 0) ? localWall1 << shift : localWall1 >>> -shift; 
                seen30 |= (shift >= 0) ? localSeen2 << shift : localSeen2 >>> -shift;
                wall30 |= (shift >= 0) ? localWall2 << shift : localWall2 >>> -shift; 
                seen29 |= (shift >= 0) ? localSeen3 << shift : localSeen3 >>> -shift;
                wall29 |= (shift >= 0) ? localWall3 << shift : localWall3 >>> -shift; 
                seen28 |= (shift >= 0) ? localSeen4 << shift : localSeen4 >>> -shift;
                wall28 |= (shift >= 0) ? localWall4 << shift : localWall4 >>> -shift; 
                seen27 |= (shift >= 0) ? localSeen5 << shift : localSeen5 >>> -shift;
                wall27 |= (shift >= 0) ? localWall5 << shift : localWall5 >>> -shift; 
                seen26 |= (shift >= 0) ? localSeen6 << shift : localSeen6 >>> -shift;
                wall26 |= (shift >= 0) ? localWall6 << shift : localWall6 >>> -shift; 
                seen25 |= (shift >= 0) ? localSeen7 << shift : localSeen7 >>> -shift;
                wall25 |= (shift >= 0) ? localWall7 << shift : localWall7 >>> -shift; 
                seen24 |= (shift >= 0) ? localSeen8 << shift : localSeen8 >>> -shift;
                wall24 |= (shift >= 0) ? localWall8 << shift : localWall8 >>> -shift; 
                seen23 |= (shift >= 0) ? localSeen9 << shift : localSeen9 >>> -shift;
                wall23 |= (shift >= 0) ? localWall9 << shift : localWall9 >>> -shift; 
                seen22 |= (shift >= 0) ? localSeen10 << shift : localSeen10 >>> -shift;
                wall22 |= (shift >= 0) ? localWall10 << shift : localWall10 >>> -shift;
            break;
            
            case 33: 
                seen33 |= (shift >= 0) ? localSeen0 << shift : localSeen0 >>> -shift;
                wall33 |= (shift >= 0) ? localWall0 << shift : localWall0 >>> -shift; 
                seen32 |= (shift >= 0) ? localSeen1 << shift : localSeen1 >>> -shift;
                wall32 |= (shift >= 0) ? localWall1 << shift : localWall1 >>> -shift; 
                seen31 |= (shift >= 0) ? localSeen2 << shift : localSeen2 >>> -shift;
                wall31 |= (shift >= 0) ? localWall2 << shift : localWall2 >>> -shift; 
                seen30 |= (shift >= 0) ? localSeen3 << shift : localSeen3 >>> -shift;
                wall30 |= (shift >= 0) ? localWall3 << shift : localWall3 >>> -shift; 
                seen29 |= (shift >= 0) ? localSeen4 << shift : localSeen4 >>> -shift;
                wall29 |= (shift >= 0) ? localWall4 << shift : localWall4 >>> -shift; 
                seen28 |= (shift >= 0) ? localSeen5 << shift : localSeen5 >>> -shift;
                wall28 |= (shift >= 0) ? localWall5 << shift : localWall5 >>> -shift; 
                seen27 |= (shift >= 0) ? localSeen6 << shift : localSeen6 >>> -shift;
                wall27 |= (shift >= 0) ? localWall6 << shift : localWall6 >>> -shift; 
                seen26 |= (shift >= 0) ? localSeen7 << shift : localSeen7 >>> -shift;
                wall26 |= (shift >= 0) ? localWall7 << shift : localWall7 >>> -shift; 
                seen25 |= (shift >= 0) ? localSeen8 << shift : localSeen8 >>> -shift;
                wall25 |= (shift >= 0) ? localWall8 << shift : localWall8 >>> -shift; 
                seen24 |= (shift >= 0) ? localSeen9 << shift : localSeen9 >>> -shift;
                wall24 |= (shift >= 0) ? localWall9 << shift : localWall9 >>> -shift; 
                seen23 |= (shift >= 0) ? localSeen10 << shift : localSeen10 >>> -shift;
                wall23 |= (shift >= 0) ? localWall10 << shift : localWall10 >>> -shift;
            break;
            
            case 34: 
                seen34 |= (shift >= 0) ? localSeen0 << shift : localSeen0 >>> -shift;
                wall34 |= (shift >= 0) ? localWall0 << shift : localWall0 >>> -shift; 
                seen33 |= (shift >= 0) ? localSeen1 << shift : localSeen1 >>> -shift;
                wall33 |= (shift >= 0) ? localWall1 << shift : localWall1 >>> -shift; 
                seen32 |= (shift >= 0) ? localSeen2 << shift : localSeen2 >>> -shift;
                wall32 |= (shift >= 0) ? localWall2 << shift : localWall2 >>> -shift; 
                seen31 |= (shift >= 0) ? localSeen3 << shift : localSeen3 >>> -shift;
                wall31 |= (shift >= 0) ? localWall3 << shift : localWall3 >>> -shift; 
                seen30 |= (shift >= 0) ? localSeen4 << shift : localSeen4 >>> -shift;
                wall30 |= (shift >= 0) ? localWall4 << shift : localWall4 >>> -shift; 
                seen29 |= (shift >= 0) ? localSeen5 << shift : localSeen5 >>> -shift;
                wall29 |= (shift >= 0) ? localWall5 << shift : localWall5 >>> -shift; 
                seen28 |= (shift >= 0) ? localSeen6 << shift : localSeen6 >>> -shift;
                wall28 |= (shift >= 0) ? localWall6 << shift : localWall6 >>> -shift; 
                seen27 |= (shift >= 0) ? localSeen7 << shift : localSeen7 >>> -shift;
                wall27 |= (shift >= 0) ? localWall7 << shift : localWall7 >>> -shift; 
                seen26 |= (shift >= 0) ? localSeen8 << shift : localSeen8 >>> -shift;
                wall26 |= (shift >= 0) ? localWall8 << shift : localWall8 >>> -shift; 
                seen25 |= (shift >= 0) ? localSeen9 << shift : localSeen9 >>> -shift;
                wall25 |= (shift >= 0) ? localWall9 << shift : localWall9 >>> -shift; 
                seen24 |= (shift >= 0) ? localSeen10 << shift : localSeen10 >>> -shift;
                wall24 |= (shift >= 0) ? localWall10 << shift : localWall10 >>> -shift;
            break;
            
            case 35: 
                seen35 |= (shift >= 0) ? localSeen0 << shift : localSeen0 >>> -shift;
                wall35 |= (shift >= 0) ? localWall0 << shift : localWall0 >>> -shift; 
                seen34 |= (shift >= 0) ? localSeen1 << shift : localSeen1 >>> -shift;
                wall34 |= (shift >= 0) ? localWall1 << shift : localWall1 >>> -shift; 
                seen33 |= (shift >= 0) ? localSeen2 << shift : localSeen2 >>> -shift;
                wall33 |= (shift >= 0) ? localWall2 << shift : localWall2 >>> -shift; 
                seen32 |= (shift >= 0) ? localSeen3 << shift : localSeen3 >>> -shift;
                wall32 |= (shift >= 0) ? localWall3 << shift : localWall3 >>> -shift; 
                seen31 |= (shift >= 0) ? localSeen4 << shift : localSeen4 >>> -shift;
                wall31 |= (shift >= 0) ? localWall4 << shift : localWall4 >>> -shift; 
                seen30 |= (shift >= 0) ? localSeen5 << shift : localSeen5 >>> -shift;
                wall30 |= (shift >= 0) ? localWall5 << shift : localWall5 >>> -shift; 
                seen29 |= (shift >= 0) ? localSeen6 << shift : localSeen6 >>> -shift;
                wall29 |= (shift >= 0) ? localWall6 << shift : localWall6 >>> -shift; 
                seen28 |= (shift >= 0) ? localSeen7 << shift : localSeen7 >>> -shift;
                wall28 |= (shift >= 0) ? localWall7 << shift : localWall7 >>> -shift; 
                seen27 |= (shift >= 0) ? localSeen8 << shift : localSeen8 >>> -shift;
                wall27 |= (shift >= 0) ? localWall8 << shift : localWall8 >>> -shift; 
                seen26 |= (shift >= 0) ? localSeen9 << shift : localSeen9 >>> -shift;
                wall26 |= (shift >= 0) ? localWall9 << shift : localWall9 >>> -shift; 
                seen25 |= (shift >= 0) ? localSeen10 << shift : localSeen10 >>> -shift;
                wall25 |= (shift >= 0) ? localWall10 << shift : localWall10 >>> -shift;
            break;
            
            case 36: 
                seen36 |= (shift >= 0) ? localSeen0 << shift : localSeen0 >>> -shift;
                wall36 |= (shift >= 0) ? localWall0 << shift : localWall0 >>> -shift; 
                seen35 |= (shift >= 0) ? localSeen1 << shift : localSeen1 >>> -shift;
                wall35 |= (shift >= 0) ? localWall1 << shift : localWall1 >>> -shift; 
                seen34 |= (shift >= 0) ? localSeen2 << shift : localSeen2 >>> -shift;
                wall34 |= (shift >= 0) ? localWall2 << shift : localWall2 >>> -shift; 
                seen33 |= (shift >= 0) ? localSeen3 << shift : localSeen3 >>> -shift;
                wall33 |= (shift >= 0) ? localWall3 << shift : localWall3 >>> -shift; 
                seen32 |= (shift >= 0) ? localSeen4 << shift : localSeen4 >>> -shift;
                wall32 |= (shift >= 0) ? localWall4 << shift : localWall4 >>> -shift; 
                seen31 |= (shift >= 0) ? localSeen5 << shift : localSeen5 >>> -shift;
                wall31 |= (shift >= 0) ? localWall5 << shift : localWall5 >>> -shift; 
                seen30 |= (shift >= 0) ? localSeen6 << shift : localSeen6 >>> -shift;
                wall30 |= (shift >= 0) ? localWall6 << shift : localWall6 >>> -shift; 
                seen29 |= (shift >= 0) ? localSeen7 << shift : localSeen7 >>> -shift;
                wall29 |= (shift >= 0) ? localWall7 << shift : localWall7 >>> -shift; 
                seen28 |= (shift >= 0) ? localSeen8 << shift : localSeen8 >>> -shift;
                wall28 |= (shift >= 0) ? localWall8 << shift : localWall8 >>> -shift; 
                seen27 |= (shift >= 0) ? localSeen9 << shift : localSeen9 >>> -shift;
                wall27 |= (shift >= 0) ? localWall9 << shift : localWall9 >>> -shift; 
                seen26 |= (shift >= 0) ? localSeen10 << shift : localSeen10 >>> -shift;
                wall26 |= (shift >= 0) ? localWall10 << shift : localWall10 >>> -shift;
            break;
            
            case 37: 
                seen37 |= (shift >= 0) ? localSeen0 << shift : localSeen0 >>> -shift;
                wall37 |= (shift >= 0) ? localWall0 << shift : localWall0 >>> -shift; 
                seen36 |= (shift >= 0) ? localSeen1 << shift : localSeen1 >>> -shift;
                wall36 |= (shift >= 0) ? localWall1 << shift : localWall1 >>> -shift; 
                seen35 |= (shift >= 0) ? localSeen2 << shift : localSeen2 >>> -shift;
                wall35 |= (shift >= 0) ? localWall2 << shift : localWall2 >>> -shift; 
                seen34 |= (shift >= 0) ? localSeen3 << shift : localSeen3 >>> -shift;
                wall34 |= (shift >= 0) ? localWall3 << shift : localWall3 >>> -shift; 
                seen33 |= (shift >= 0) ? localSeen4 << shift : localSeen4 >>> -shift;
                wall33 |= (shift >= 0) ? localWall4 << shift : localWall4 >>> -shift; 
                seen32 |= (shift >= 0) ? localSeen5 << shift : localSeen5 >>> -shift;
                wall32 |= (shift >= 0) ? localWall5 << shift : localWall5 >>> -shift; 
                seen31 |= (shift >= 0) ? localSeen6 << shift : localSeen6 >>> -shift;
                wall31 |= (shift >= 0) ? localWall6 << shift : localWall6 >>> -shift; 
                seen30 |= (shift >= 0) ? localSeen7 << shift : localSeen7 >>> -shift;
                wall30 |= (shift >= 0) ? localWall7 << shift : localWall7 >>> -shift; 
                seen29 |= (shift >= 0) ? localSeen8 << shift : localSeen8 >>> -shift;
                wall29 |= (shift >= 0) ? localWall8 << shift : localWall8 >>> -shift; 
                seen28 |= (shift >= 0) ? localSeen9 << shift : localSeen9 >>> -shift;
                wall28 |= (shift >= 0) ? localWall9 << shift : localWall9 >>> -shift; 
                seen27 |= (shift >= 0) ? localSeen10 << shift : localSeen10 >>> -shift;
                wall27 |= (shift >= 0) ? localWall10 << shift : localWall10 >>> -shift;
            break;
            
            case 38: 
                seen38 |= (shift >= 0) ? localSeen0 << shift : localSeen0 >>> -shift;
                wall38 |= (shift >= 0) ? localWall0 << shift : localWall0 >>> -shift; 
                seen37 |= (shift >= 0) ? localSeen1 << shift : localSeen1 >>> -shift;
                wall37 |= (shift >= 0) ? localWall1 << shift : localWall1 >>> -shift; 
                seen36 |= (shift >= 0) ? localSeen2 << shift : localSeen2 >>> -shift;
                wall36 |= (shift >= 0) ? localWall2 << shift : localWall2 >>> -shift; 
                seen35 |= (shift >= 0) ? localSeen3 << shift : localSeen3 >>> -shift;
                wall35 |= (shift >= 0) ? localWall3 << shift : localWall3 >>> -shift; 
                seen34 |= (shift >= 0) ? localSeen4 << shift : localSeen4 >>> -shift;
                wall34 |= (shift >= 0) ? localWall4 << shift : localWall4 >>> -shift; 
                seen33 |= (shift >= 0) ? localSeen5 << shift : localSeen5 >>> -shift;
                wall33 |= (shift >= 0) ? localWall5 << shift : localWall5 >>> -shift; 
                seen32 |= (shift >= 0) ? localSeen6 << shift : localSeen6 >>> -shift;
                wall32 |= (shift >= 0) ? localWall6 << shift : localWall6 >>> -shift; 
                seen31 |= (shift >= 0) ? localSeen7 << shift : localSeen7 >>> -shift;
                wall31 |= (shift >= 0) ? localWall7 << shift : localWall7 >>> -shift; 
                seen30 |= (shift >= 0) ? localSeen8 << shift : localSeen8 >>> -shift;
                wall30 |= (shift >= 0) ? localWall8 << shift : localWall8 >>> -shift; 
                seen29 |= (shift >= 0) ? localSeen9 << shift : localSeen9 >>> -shift;
                wall29 |= (shift >= 0) ? localWall9 << shift : localWall9 >>> -shift; 
                seen28 |= (shift >= 0) ? localSeen10 << shift : localSeen10 >>> -shift;
                wall28 |= (shift >= 0) ? localWall10 << shift : localWall10 >>> -shift;
            break;
            
            case 39: 
                seen39 |= (shift >= 0) ? localSeen0 << shift : localSeen0 >>> -shift;
                wall39 |= (shift >= 0) ? localWall0 << shift : localWall0 >>> -shift; 
                seen38 |= (shift >= 0) ? localSeen1 << shift : localSeen1 >>> -shift;
                wall38 |= (shift >= 0) ? localWall1 << shift : localWall1 >>> -shift; 
                seen37 |= (shift >= 0) ? localSeen2 << shift : localSeen2 >>> -shift;
                wall37 |= (shift >= 0) ? localWall2 << shift : localWall2 >>> -shift; 
                seen36 |= (shift >= 0) ? localSeen3 << shift : localSeen3 >>> -shift;
                wall36 |= (shift >= 0) ? localWall3 << shift : localWall3 >>> -shift; 
                seen35 |= (shift >= 0) ? localSeen4 << shift : localSeen4 >>> -shift;
                wall35 |= (shift >= 0) ? localWall4 << shift : localWall4 >>> -shift; 
                seen34 |= (shift >= 0) ? localSeen5 << shift : localSeen5 >>> -shift;
                wall34 |= (shift >= 0) ? localWall5 << shift : localWall5 >>> -shift; 
                seen33 |= (shift >= 0) ? localSeen6 << shift : localSeen6 >>> -shift;
                wall33 |= (shift >= 0) ? localWall6 << shift : localWall6 >>> -shift; 
                seen32 |= (shift >= 0) ? localSeen7 << shift : localSeen7 >>> -shift;
                wall32 |= (shift >= 0) ? localWall7 << shift : localWall7 >>> -shift; 
                seen31 |= (shift >= 0) ? localSeen8 << shift : localSeen8 >>> -shift;
                wall31 |= (shift >= 0) ? localWall8 << shift : localWall8 >>> -shift; 
                seen30 |= (shift >= 0) ? localSeen9 << shift : localSeen9 >>> -shift;
                wall30 |= (shift >= 0) ? localWall9 << shift : localWall9 >>> -shift; 
                seen29 |= (shift >= 0) ? localSeen10 << shift : localSeen10 >>> -shift;
                wall29 |= (shift >= 0) ? localWall10 << shift : localWall10 >>> -shift;
            break;
            
            case 40: 
                seen40 |= (shift >= 0) ? localSeen0 << shift : localSeen0 >>> -shift;
                wall40 |= (shift >= 0) ? localWall0 << shift : localWall0 >>> -shift; 
                seen39 |= (shift >= 0) ? localSeen1 << shift : localSeen1 >>> -shift;
                wall39 |= (shift >= 0) ? localWall1 << shift : localWall1 >>> -shift; 
                seen38 |= (shift >= 0) ? localSeen2 << shift : localSeen2 >>> -shift;
                wall38 |= (shift >= 0) ? localWall2 << shift : localWall2 >>> -shift; 
                seen37 |= (shift >= 0) ? localSeen3 << shift : localSeen3 >>> -shift;
                wall37 |= (shift >= 0) ? localWall3 << shift : localWall3 >>> -shift; 
                seen36 |= (shift >= 0) ? localSeen4 << shift : localSeen4 >>> -shift;
                wall36 |= (shift >= 0) ? localWall4 << shift : localWall4 >>> -shift; 
                seen35 |= (shift >= 0) ? localSeen5 << shift : localSeen5 >>> -shift;
                wall35 |= (shift >= 0) ? localWall5 << shift : localWall5 >>> -shift; 
                seen34 |= (shift >= 0) ? localSeen6 << shift : localSeen6 >>> -shift;
                wall34 |= (shift >= 0) ? localWall6 << shift : localWall6 >>> -shift; 
                seen33 |= (shift >= 0) ? localSeen7 << shift : localSeen7 >>> -shift;
                wall33 |= (shift >= 0) ? localWall7 << shift : localWall7 >>> -shift; 
                seen32 |= (shift >= 0) ? localSeen8 << shift : localSeen8 >>> -shift;
                wall32 |= (shift >= 0) ? localWall8 << shift : localWall8 >>> -shift; 
                seen31 |= (shift >= 0) ? localSeen9 << shift : localSeen9 >>> -shift;
                wall31 |= (shift >= 0) ? localWall9 << shift : localWall9 >>> -shift; 
                seen30 |= (shift >= 0) ? localSeen10 << shift : localSeen10 >>> -shift;
                wall30 |= (shift >= 0) ? localWall10 << shift : localWall10 >>> -shift;
            break;
            
            case 41: 
                seen41 |= (shift >= 0) ? localSeen0 << shift : localSeen0 >>> -shift;
                wall41 |= (shift >= 0) ? localWall0 << shift : localWall0 >>> -shift; 
                seen40 |= (shift >= 0) ? localSeen1 << shift : localSeen1 >>> -shift;
                wall40 |= (shift >= 0) ? localWall1 << shift : localWall1 >>> -shift; 
                seen39 |= (shift >= 0) ? localSeen2 << shift : localSeen2 >>> -shift;
                wall39 |= (shift >= 0) ? localWall2 << shift : localWall2 >>> -shift; 
                seen38 |= (shift >= 0) ? localSeen3 << shift : localSeen3 >>> -shift;
                wall38 |= (shift >= 0) ? localWall3 << shift : localWall3 >>> -shift; 
                seen37 |= (shift >= 0) ? localSeen4 << shift : localSeen4 >>> -shift;
                wall37 |= (shift >= 0) ? localWall4 << shift : localWall4 >>> -shift; 
                seen36 |= (shift >= 0) ? localSeen5 << shift : localSeen5 >>> -shift;
                wall36 |= (shift >= 0) ? localWall5 << shift : localWall5 >>> -shift; 
                seen35 |= (shift >= 0) ? localSeen6 << shift : localSeen6 >>> -shift;
                wall35 |= (shift >= 0) ? localWall6 << shift : localWall6 >>> -shift; 
                seen34 |= (shift >= 0) ? localSeen7 << shift : localSeen7 >>> -shift;
                wall34 |= (shift >= 0) ? localWall7 << shift : localWall7 >>> -shift; 
                seen33 |= (shift >= 0) ? localSeen8 << shift : localSeen8 >>> -shift;
                wall33 |= (shift >= 0) ? localWall8 << shift : localWall8 >>> -shift; 
                seen32 |= (shift >= 0) ? localSeen9 << shift : localSeen9 >>> -shift;
                wall32 |= (shift >= 0) ? localWall9 << shift : localWall9 >>> -shift; 
                seen31 |= (shift >= 0) ? localSeen10 << shift : localSeen10 >>> -shift;
                wall31 |= (shift >= 0) ? localWall10 << shift : localWall10 >>> -shift;
            break;
            
            case 42: 
                seen42 |= (shift >= 0) ? localSeen0 << shift : localSeen0 >>> -shift;
                wall42 |= (shift >= 0) ? localWall0 << shift : localWall0 >>> -shift; 
                seen41 |= (shift >= 0) ? localSeen1 << shift : localSeen1 >>> -shift;
                wall41 |= (shift >= 0) ? localWall1 << shift : localWall1 >>> -shift; 
                seen40 |= (shift >= 0) ? localSeen2 << shift : localSeen2 >>> -shift;
                wall40 |= (shift >= 0) ? localWall2 << shift : localWall2 >>> -shift; 
                seen39 |= (shift >= 0) ? localSeen3 << shift : localSeen3 >>> -shift;
                wall39 |= (shift >= 0) ? localWall3 << shift : localWall3 >>> -shift; 
                seen38 |= (shift >= 0) ? localSeen4 << shift : localSeen4 >>> -shift;
                wall38 |= (shift >= 0) ? localWall4 << shift : localWall4 >>> -shift; 
                seen37 |= (shift >= 0) ? localSeen5 << shift : localSeen5 >>> -shift;
                wall37 |= (shift >= 0) ? localWall5 << shift : localWall5 >>> -shift; 
                seen36 |= (shift >= 0) ? localSeen6 << shift : localSeen6 >>> -shift;
                wall36 |= (shift >= 0) ? localWall6 << shift : localWall6 >>> -shift; 
                seen35 |= (shift >= 0) ? localSeen7 << shift : localSeen7 >>> -shift;
                wall35 |= (shift >= 0) ? localWall7 << shift : localWall7 >>> -shift; 
                seen34 |= (shift >= 0) ? localSeen8 << shift : localSeen8 >>> -shift;
                wall34 |= (shift >= 0) ? localWall8 << shift : localWall8 >>> -shift; 
                seen33 |= (shift >= 0) ? localSeen9 << shift : localSeen9 >>> -shift;
                wall33 |= (shift >= 0) ? localWall9 << shift : localWall9 >>> -shift; 
                seen32 |= (shift >= 0) ? localSeen10 << shift : localSeen10 >>> -shift;
                wall32 |= (shift >= 0) ? localWall10 << shift : localWall10 >>> -shift;
            break;
            
            case 43: 
                seen43 |= (shift >= 0) ? localSeen0 << shift : localSeen0 >>> -shift;
                wall43 |= (shift >= 0) ? localWall0 << shift : localWall0 >>> -shift; 
                seen42 |= (shift >= 0) ? localSeen1 << shift : localSeen1 >>> -shift;
                wall42 |= (shift >= 0) ? localWall1 << shift : localWall1 >>> -shift; 
                seen41 |= (shift >= 0) ? localSeen2 << shift : localSeen2 >>> -shift;
                wall41 |= (shift >= 0) ? localWall2 << shift : localWall2 >>> -shift; 
                seen40 |= (shift >= 0) ? localSeen3 << shift : localSeen3 >>> -shift;
                wall40 |= (shift >= 0) ? localWall3 << shift : localWall3 >>> -shift; 
                seen39 |= (shift >= 0) ? localSeen4 << shift : localSeen4 >>> -shift;
                wall39 |= (shift >= 0) ? localWall4 << shift : localWall4 >>> -shift; 
                seen38 |= (shift >= 0) ? localSeen5 << shift : localSeen5 >>> -shift;
                wall38 |= (shift >= 0) ? localWall5 << shift : localWall5 >>> -shift; 
                seen37 |= (shift >= 0) ? localSeen6 << shift : localSeen6 >>> -shift;
                wall37 |= (shift >= 0) ? localWall6 << shift : localWall6 >>> -shift; 
                seen36 |= (shift >= 0) ? localSeen7 << shift : localSeen7 >>> -shift;
                wall36 |= (shift >= 0) ? localWall7 << shift : localWall7 >>> -shift; 
                seen35 |= (shift >= 0) ? localSeen8 << shift : localSeen8 >>> -shift;
                wall35 |= (shift >= 0) ? localWall8 << shift : localWall8 >>> -shift; 
                seen34 |= (shift >= 0) ? localSeen9 << shift : localSeen9 >>> -shift;
                wall34 |= (shift >= 0) ? localWall9 << shift : localWall9 >>> -shift; 
                seen33 |= (shift >= 0) ? localSeen10 << shift : localSeen10 >>> -shift;
                wall33 |= (shift >= 0) ? localWall10 << shift : localWall10 >>> -shift;
            break;
            
            case 44: 
                seen44 |= (shift >= 0) ? localSeen0 << shift : localSeen0 >>> -shift;
                wall44 |= (shift >= 0) ? localWall0 << shift : localWall0 >>> -shift; 
                seen43 |= (shift >= 0) ? localSeen1 << shift : localSeen1 >>> -shift;
                wall43 |= (shift >= 0) ? localWall1 << shift : localWall1 >>> -shift; 
                seen42 |= (shift >= 0) ? localSeen2 << shift : localSeen2 >>> -shift;
                wall42 |= (shift >= 0) ? localWall2 << shift : localWall2 >>> -shift; 
                seen41 |= (shift >= 0) ? localSeen3 << shift : localSeen3 >>> -shift;
                wall41 |= (shift >= 0) ? localWall3 << shift : localWall3 >>> -shift; 
                seen40 |= (shift >= 0) ? localSeen4 << shift : localSeen4 >>> -shift;
                wall40 |= (shift >= 0) ? localWall4 << shift : localWall4 >>> -shift; 
                seen39 |= (shift >= 0) ? localSeen5 << shift : localSeen5 >>> -shift;
                wall39 |= (shift >= 0) ? localWall5 << shift : localWall5 >>> -shift; 
                seen38 |= (shift >= 0) ? localSeen6 << shift : localSeen6 >>> -shift;
                wall38 |= (shift >= 0) ? localWall6 << shift : localWall6 >>> -shift; 
                seen37 |= (shift >= 0) ? localSeen7 << shift : localSeen7 >>> -shift;
                wall37 |= (shift >= 0) ? localWall7 << shift : localWall7 >>> -shift; 
                seen36 |= (shift >= 0) ? localSeen8 << shift : localSeen8 >>> -shift;
                wall36 |= (shift >= 0) ? localWall8 << shift : localWall8 >>> -shift; 
                seen35 |= (shift >= 0) ? localSeen9 << shift : localSeen9 >>> -shift;
                wall35 |= (shift >= 0) ? localWall9 << shift : localWall9 >>> -shift; 
                seen34 |= (shift >= 0) ? localSeen10 << shift : localSeen10 >>> -shift;
                wall34 |= (shift >= 0) ? localWall10 << shift : localWall10 >>> -shift;
            break;
            
            case 45: 
                seen45 |= (shift >= 0) ? localSeen0 << shift : localSeen0 >>> -shift;
                wall45 |= (shift >= 0) ? localWall0 << shift : localWall0 >>> -shift; 
                seen44 |= (shift >= 0) ? localSeen1 << shift : localSeen1 >>> -shift;
                wall44 |= (shift >= 0) ? localWall1 << shift : localWall1 >>> -shift; 
                seen43 |= (shift >= 0) ? localSeen2 << shift : localSeen2 >>> -shift;
                wall43 |= (shift >= 0) ? localWall2 << shift : localWall2 >>> -shift; 
                seen42 |= (shift >= 0) ? localSeen3 << shift : localSeen3 >>> -shift;
                wall42 |= (shift >= 0) ? localWall3 << shift : localWall3 >>> -shift; 
                seen41 |= (shift >= 0) ? localSeen4 << shift : localSeen4 >>> -shift;
                wall41 |= (shift >= 0) ? localWall4 << shift : localWall4 >>> -shift; 
                seen40 |= (shift >= 0) ? localSeen5 << shift : localSeen5 >>> -shift;
                wall40 |= (shift >= 0) ? localWall5 << shift : localWall5 >>> -shift; 
                seen39 |= (shift >= 0) ? localSeen6 << shift : localSeen6 >>> -shift;
                wall39 |= (shift >= 0) ? localWall6 << shift : localWall6 >>> -shift; 
                seen38 |= (shift >= 0) ? localSeen7 << shift : localSeen7 >>> -shift;
                wall38 |= (shift >= 0) ? localWall7 << shift : localWall7 >>> -shift; 
                seen37 |= (shift >= 0) ? localSeen8 << shift : localSeen8 >>> -shift;
                wall37 |= (shift >= 0) ? localWall8 << shift : localWall8 >>> -shift; 
                seen36 |= (shift >= 0) ? localSeen9 << shift : localSeen9 >>> -shift;
                wall36 |= (shift >= 0) ? localWall9 << shift : localWall9 >>> -shift; 
                seen35 |= (shift >= 0) ? localSeen10 << shift : localSeen10 >>> -shift;
                wall35 |= (shift >= 0) ? localWall10 << shift : localWall10 >>> -shift;
            break;
            
            case 46: 
                seen46 |= (shift >= 0) ? localSeen0 << shift : localSeen0 >>> -shift;
                wall46 |= (shift >= 0) ? localWall0 << shift : localWall0 >>> -shift; 
                seen45 |= (shift >= 0) ? localSeen1 << shift : localSeen1 >>> -shift;
                wall45 |= (shift >= 0) ? localWall1 << shift : localWall1 >>> -shift; 
                seen44 |= (shift >= 0) ? localSeen2 << shift : localSeen2 >>> -shift;
                wall44 |= (shift >= 0) ? localWall2 << shift : localWall2 >>> -shift; 
                seen43 |= (shift >= 0) ? localSeen3 << shift : localSeen3 >>> -shift;
                wall43 |= (shift >= 0) ? localWall3 << shift : localWall3 >>> -shift; 
                seen42 |= (shift >= 0) ? localSeen4 << shift : localSeen4 >>> -shift;
                wall42 |= (shift >= 0) ? localWall4 << shift : localWall4 >>> -shift; 
                seen41 |= (shift >= 0) ? localSeen5 << shift : localSeen5 >>> -shift;
                wall41 |= (shift >= 0) ? localWall5 << shift : localWall5 >>> -shift; 
                seen40 |= (shift >= 0) ? localSeen6 << shift : localSeen6 >>> -shift;
                wall40 |= (shift >= 0) ? localWall6 << shift : localWall6 >>> -shift; 
                seen39 |= (shift >= 0) ? localSeen7 << shift : localSeen7 >>> -shift;
                wall39 |= (shift >= 0) ? localWall7 << shift : localWall7 >>> -shift; 
                seen38 |= (shift >= 0) ? localSeen8 << shift : localSeen8 >>> -shift;
                wall38 |= (shift >= 0) ? localWall8 << shift : localWall8 >>> -shift; 
                seen37 |= (shift >= 0) ? localSeen9 << shift : localSeen9 >>> -shift;
                wall37 |= (shift >= 0) ? localWall9 << shift : localWall9 >>> -shift; 
                seen36 |= (shift >= 0) ? localSeen10 << shift : localSeen10 >>> -shift;
                wall36 |= (shift >= 0) ? localWall10 << shift : localWall10 >>> -shift;
            break;
            
            case 47: 
                seen47 |= (shift >= 0) ? localSeen0 << shift : localSeen0 >>> -shift;
                wall47 |= (shift >= 0) ? localWall0 << shift : localWall0 >>> -shift; 
                seen46 |= (shift >= 0) ? localSeen1 << shift : localSeen1 >>> -shift;
                wall46 |= (shift >= 0) ? localWall1 << shift : localWall1 >>> -shift; 
                seen45 |= (shift >= 0) ? localSeen2 << shift : localSeen2 >>> -shift;
                wall45 |= (shift >= 0) ? localWall2 << shift : localWall2 >>> -shift; 
                seen44 |= (shift >= 0) ? localSeen3 << shift : localSeen3 >>> -shift;
                wall44 |= (shift >= 0) ? localWall3 << shift : localWall3 >>> -shift; 
                seen43 |= (shift >= 0) ? localSeen4 << shift : localSeen4 >>> -shift;
                wall43 |= (shift >= 0) ? localWall4 << shift : localWall4 >>> -shift; 
                seen42 |= (shift >= 0) ? localSeen5 << shift : localSeen5 >>> -shift;
                wall42 |= (shift >= 0) ? localWall5 << shift : localWall5 >>> -shift; 
                seen41 |= (shift >= 0) ? localSeen6 << shift : localSeen6 >>> -shift;
                wall41 |= (shift >= 0) ? localWall6 << shift : localWall6 >>> -shift; 
                seen40 |= (shift >= 0) ? localSeen7 << shift : localSeen7 >>> -shift;
                wall40 |= (shift >= 0) ? localWall7 << shift : localWall7 >>> -shift; 
                seen39 |= (shift >= 0) ? localSeen8 << shift : localSeen8 >>> -shift;
                wall39 |= (shift >= 0) ? localWall8 << shift : localWall8 >>> -shift; 
                seen38 |= (shift >= 0) ? localSeen9 << shift : localSeen9 >>> -shift;
                wall38 |= (shift >= 0) ? localWall9 << shift : localWall9 >>> -shift; 
                seen37 |= (shift >= 0) ? localSeen10 << shift : localSeen10 >>> -shift;
                wall37 |= (shift >= 0) ? localWall10 << shift : localWall10 >>> -shift;
            break;
            
            case 48: 
                seen48 |= (shift >= 0) ? localSeen0 << shift : localSeen0 >>> -shift;
                wall48 |= (shift >= 0) ? localWall0 << shift : localWall0 >>> -shift; 
                seen47 |= (shift >= 0) ? localSeen1 << shift : localSeen1 >>> -shift;
                wall47 |= (shift >= 0) ? localWall1 << shift : localWall1 >>> -shift; 
                seen46 |= (shift >= 0) ? localSeen2 << shift : localSeen2 >>> -shift;
                wall46 |= (shift >= 0) ? localWall2 << shift : localWall2 >>> -shift; 
                seen45 |= (shift >= 0) ? localSeen3 << shift : localSeen3 >>> -shift;
                wall45 |= (shift >= 0) ? localWall3 << shift : localWall3 >>> -shift; 
                seen44 |= (shift >= 0) ? localSeen4 << shift : localSeen4 >>> -shift;
                wall44 |= (shift >= 0) ? localWall4 << shift : localWall4 >>> -shift; 
                seen43 |= (shift >= 0) ? localSeen5 << shift : localSeen5 >>> -shift;
                wall43 |= (shift >= 0) ? localWall5 << shift : localWall5 >>> -shift; 
                seen42 |= (shift >= 0) ? localSeen6 << shift : localSeen6 >>> -shift;
                wall42 |= (shift >= 0) ? localWall6 << shift : localWall6 >>> -shift; 
                seen41 |= (shift >= 0) ? localSeen7 << shift : localSeen7 >>> -shift;
                wall41 |= (shift >= 0) ? localWall7 << shift : localWall7 >>> -shift; 
                seen40 |= (shift >= 0) ? localSeen8 << shift : localSeen8 >>> -shift;
                wall40 |= (shift >= 0) ? localWall8 << shift : localWall8 >>> -shift; 
                seen39 |= (shift >= 0) ? localSeen9 << shift : localSeen9 >>> -shift;
                wall39 |= (shift >= 0) ? localWall9 << shift : localWall9 >>> -shift; 
                seen38 |= (shift >= 0) ? localSeen10 << shift : localSeen10 >>> -shift;
                wall38 |= (shift >= 0) ? localWall10 << shift : localWall10 >>> -shift;
            break;
            
            case 49: 
                seen49 |= (shift >= 0) ? localSeen0 << shift : localSeen0 >>> -shift;
                wall49 |= (shift >= 0) ? localWall0 << shift : localWall0 >>> -shift; 
                seen48 |= (shift >= 0) ? localSeen1 << shift : localSeen1 >>> -shift;
                wall48 |= (shift >= 0) ? localWall1 << shift : localWall1 >>> -shift; 
                seen47 |= (shift >= 0) ? localSeen2 << shift : localSeen2 >>> -shift;
                wall47 |= (shift >= 0) ? localWall2 << shift : localWall2 >>> -shift; 
                seen46 |= (shift >= 0) ? localSeen3 << shift : localSeen3 >>> -shift;
                wall46 |= (shift >= 0) ? localWall3 << shift : localWall3 >>> -shift; 
                seen45 |= (shift >= 0) ? localSeen4 << shift : localSeen4 >>> -shift;
                wall45 |= (shift >= 0) ? localWall4 << shift : localWall4 >>> -shift; 
                seen44 |= (shift >= 0) ? localSeen5 << shift : localSeen5 >>> -shift;
                wall44 |= (shift >= 0) ? localWall5 << shift : localWall5 >>> -shift; 
                seen43 |= (shift >= 0) ? localSeen6 << shift : localSeen6 >>> -shift;
                wall43 |= (shift >= 0) ? localWall6 << shift : localWall6 >>> -shift; 
                seen42 |= (shift >= 0) ? localSeen7 << shift : localSeen7 >>> -shift;
                wall42 |= (shift >= 0) ? localWall7 << shift : localWall7 >>> -shift; 
                seen41 |= (shift >= 0) ? localSeen8 << shift : localSeen8 >>> -shift;
                wall41 |= (shift >= 0) ? localWall8 << shift : localWall8 >>> -shift; 
                seen40 |= (shift >= 0) ? localSeen9 << shift : localSeen9 >>> -shift;
                wall40 |= (shift >= 0) ? localWall9 << shift : localWall9 >>> -shift; 
                seen39 |= (shift >= 0) ? localSeen10 << shift : localSeen10 >>> -shift;
                wall39 |= (shift >= 0) ? localWall10 << shift : localWall10 >>> -shift;
            break;
            
            case 50: 
                seen50 |= (shift >= 0) ? localSeen0 << shift : localSeen0 >>> -shift;
                wall50 |= (shift >= 0) ? localWall0 << shift : localWall0 >>> -shift; 
                seen49 |= (shift >= 0) ? localSeen1 << shift : localSeen1 >>> -shift;
                wall49 |= (shift >= 0) ? localWall1 << shift : localWall1 >>> -shift; 
                seen48 |= (shift >= 0) ? localSeen2 << shift : localSeen2 >>> -shift;
                wall48 |= (shift >= 0) ? localWall2 << shift : localWall2 >>> -shift; 
                seen47 |= (shift >= 0) ? localSeen3 << shift : localSeen3 >>> -shift;
                wall47 |= (shift >= 0) ? localWall3 << shift : localWall3 >>> -shift; 
                seen46 |= (shift >= 0) ? localSeen4 << shift : localSeen4 >>> -shift;
                wall46 |= (shift >= 0) ? localWall4 << shift : localWall4 >>> -shift; 
                seen45 |= (shift >= 0) ? localSeen5 << shift : localSeen5 >>> -shift;
                wall45 |= (shift >= 0) ? localWall5 << shift : localWall5 >>> -shift; 
                seen44 |= (shift >= 0) ? localSeen6 << shift : localSeen6 >>> -shift;
                wall44 |= (shift >= 0) ? localWall6 << shift : localWall6 >>> -shift; 
                seen43 |= (shift >= 0) ? localSeen7 << shift : localSeen7 >>> -shift;
                wall43 |= (shift >= 0) ? localWall7 << shift : localWall7 >>> -shift; 
                seen42 |= (shift >= 0) ? localSeen8 << shift : localSeen8 >>> -shift;
                wall42 |= (shift >= 0) ? localWall8 << shift : localWall8 >>> -shift; 
                seen41 |= (shift >= 0) ? localSeen9 << shift : localSeen9 >>> -shift;
                wall41 |= (shift >= 0) ? localWall9 << shift : localWall9 >>> -shift; 
                seen40 |= (shift >= 0) ? localSeen10 << shift : localSeen10 >>> -shift;
                wall40 |= (shift >= 0) ? localWall10 << shift : localWall10 >>> -shift;
            break;
            
            case 51: 
                seen51 |= (shift >= 0) ? localSeen0 << shift : localSeen0 >>> -shift;
                wall51 |= (shift >= 0) ? localWall0 << shift : localWall0 >>> -shift; 
                seen50 |= (shift >= 0) ? localSeen1 << shift : localSeen1 >>> -shift;
                wall50 |= (shift >= 0) ? localWall1 << shift : localWall1 >>> -shift; 
                seen49 |= (shift >= 0) ? localSeen2 << shift : localSeen2 >>> -shift;
                wall49 |= (shift >= 0) ? localWall2 << shift : localWall2 >>> -shift; 
                seen48 |= (shift >= 0) ? localSeen3 << shift : localSeen3 >>> -shift;
                wall48 |= (shift >= 0) ? localWall3 << shift : localWall3 >>> -shift; 
                seen47 |= (shift >= 0) ? localSeen4 << shift : localSeen4 >>> -shift;
                wall47 |= (shift >= 0) ? localWall4 << shift : localWall4 >>> -shift; 
                seen46 |= (shift >= 0) ? localSeen5 << shift : localSeen5 >>> -shift;
                wall46 |= (shift >= 0) ? localWall5 << shift : localWall5 >>> -shift; 
                seen45 |= (shift >= 0) ? localSeen6 << shift : localSeen6 >>> -shift;
                wall45 |= (shift >= 0) ? localWall6 << shift : localWall6 >>> -shift; 
                seen44 |= (shift >= 0) ? localSeen7 << shift : localSeen7 >>> -shift;
                wall44 |= (shift >= 0) ? localWall7 << shift : localWall7 >>> -shift; 
                seen43 |= (shift >= 0) ? localSeen8 << shift : localSeen8 >>> -shift;
                wall43 |= (shift >= 0) ? localWall8 << shift : localWall8 >>> -shift; 
                seen42 |= (shift >= 0) ? localSeen9 << shift : localSeen9 >>> -shift;
                wall42 |= (shift >= 0) ? localWall9 << shift : localWall9 >>> -shift; 
                seen41 |= (shift >= 0) ? localSeen10 << shift : localSeen10 >>> -shift;
                wall41 |= (shift >= 0) ? localWall10 << shift : localWall10 >>> -shift;
            break;
            
            case 52: 
                seen52 |= (shift >= 0) ? localSeen0 << shift : localSeen0 >>> -shift;
                wall52 |= (shift >= 0) ? localWall0 << shift : localWall0 >>> -shift; 
                seen51 |= (shift >= 0) ? localSeen1 << shift : localSeen1 >>> -shift;
                wall51 |= (shift >= 0) ? localWall1 << shift : localWall1 >>> -shift; 
                seen50 |= (shift >= 0) ? localSeen2 << shift : localSeen2 >>> -shift;
                wall50 |= (shift >= 0) ? localWall2 << shift : localWall2 >>> -shift; 
                seen49 |= (shift >= 0) ? localSeen3 << shift : localSeen3 >>> -shift;
                wall49 |= (shift >= 0) ? localWall3 << shift : localWall3 >>> -shift; 
                seen48 |= (shift >= 0) ? localSeen4 << shift : localSeen4 >>> -shift;
                wall48 |= (shift >= 0) ? localWall4 << shift : localWall4 >>> -shift; 
                seen47 |= (shift >= 0) ? localSeen5 << shift : localSeen5 >>> -shift;
                wall47 |= (shift >= 0) ? localWall5 << shift : localWall5 >>> -shift; 
                seen46 |= (shift >= 0) ? localSeen6 << shift : localSeen6 >>> -shift;
                wall46 |= (shift >= 0) ? localWall6 << shift : localWall6 >>> -shift; 
                seen45 |= (shift >= 0) ? localSeen7 << shift : localSeen7 >>> -shift;
                wall45 |= (shift >= 0) ? localWall7 << shift : localWall7 >>> -shift; 
                seen44 |= (shift >= 0) ? localSeen8 << shift : localSeen8 >>> -shift;
                wall44 |= (shift >= 0) ? localWall8 << shift : localWall8 >>> -shift; 
                seen43 |= (shift >= 0) ? localSeen9 << shift : localSeen9 >>> -shift;
                wall43 |= (shift >= 0) ? localWall9 << shift : localWall9 >>> -shift; 
                seen42 |= (shift >= 0) ? localSeen10 << shift : localSeen10 >>> -shift;
                wall42 |= (shift >= 0) ? localWall10 << shift : localWall10 >>> -shift;
            break;
            
            case 53: 
                seen53 |= (shift >= 0) ? localSeen0 << shift : localSeen0 >>> -shift;
                wall53 |= (shift >= 0) ? localWall0 << shift : localWall0 >>> -shift; 
                seen52 |= (shift >= 0) ? localSeen1 << shift : localSeen1 >>> -shift;
                wall52 |= (shift >= 0) ? localWall1 << shift : localWall1 >>> -shift; 
                seen51 |= (shift >= 0) ? localSeen2 << shift : localSeen2 >>> -shift;
                wall51 |= (shift >= 0) ? localWall2 << shift : localWall2 >>> -shift; 
                seen50 |= (shift >= 0) ? localSeen3 << shift : localSeen3 >>> -shift;
                wall50 |= (shift >= 0) ? localWall3 << shift : localWall3 >>> -shift; 
                seen49 |= (shift >= 0) ? localSeen4 << shift : localSeen4 >>> -shift;
                wall49 |= (shift >= 0) ? localWall4 << shift : localWall4 >>> -shift; 
                seen48 |= (shift >= 0) ? localSeen5 << shift : localSeen5 >>> -shift;
                wall48 |= (shift >= 0) ? localWall5 << shift : localWall5 >>> -shift; 
                seen47 |= (shift >= 0) ? localSeen6 << shift : localSeen6 >>> -shift;
                wall47 |= (shift >= 0) ? localWall6 << shift : localWall6 >>> -shift; 
                seen46 |= (shift >= 0) ? localSeen7 << shift : localSeen7 >>> -shift;
                wall46 |= (shift >= 0) ? localWall7 << shift : localWall7 >>> -shift; 
                seen45 |= (shift >= 0) ? localSeen8 << shift : localSeen8 >>> -shift;
                wall45 |= (shift >= 0) ? localWall8 << shift : localWall8 >>> -shift; 
                seen44 |= (shift >= 0) ? localSeen9 << shift : localSeen9 >>> -shift;
                wall44 |= (shift >= 0) ? localWall9 << shift : localWall9 >>> -shift; 
                seen43 |= (shift >= 0) ? localSeen10 << shift : localSeen10 >>> -shift;
                wall43 |= (shift >= 0) ? localWall10 << shift : localWall10 >>> -shift;
            break;
            
            case 54: 
                seen54 |= (shift >= 0) ? localSeen0 << shift : localSeen0 >>> -shift;
                wall54 |= (shift >= 0) ? localWall0 << shift : localWall0 >>> -shift; 
                seen53 |= (shift >= 0) ? localSeen1 << shift : localSeen1 >>> -shift;
                wall53 |= (shift >= 0) ? localWall1 << shift : localWall1 >>> -shift; 
                seen52 |= (shift >= 0) ? localSeen2 << shift : localSeen2 >>> -shift;
                wall52 |= (shift >= 0) ? localWall2 << shift : localWall2 >>> -shift; 
                seen51 |= (shift >= 0) ? localSeen3 << shift : localSeen3 >>> -shift;
                wall51 |= (shift >= 0) ? localWall3 << shift : localWall3 >>> -shift; 
                seen50 |= (shift >= 0) ? localSeen4 << shift : localSeen4 >>> -shift;
                wall50 |= (shift >= 0) ? localWall4 << shift : localWall4 >>> -shift; 
                seen49 |= (shift >= 0) ? localSeen5 << shift : localSeen5 >>> -shift;
                wall49 |= (shift >= 0) ? localWall5 << shift : localWall5 >>> -shift; 
                seen48 |= (shift >= 0) ? localSeen6 << shift : localSeen6 >>> -shift;
                wall48 |= (shift >= 0) ? localWall6 << shift : localWall6 >>> -shift; 
                seen47 |= (shift >= 0) ? localSeen7 << shift : localSeen7 >>> -shift;
                wall47 |= (shift >= 0) ? localWall7 << shift : localWall7 >>> -shift; 
                seen46 |= (shift >= 0) ? localSeen8 << shift : localSeen8 >>> -shift;
                wall46 |= (shift >= 0) ? localWall8 << shift : localWall8 >>> -shift; 
                seen45 |= (shift >= 0) ? localSeen9 << shift : localSeen9 >>> -shift;
                wall45 |= (shift >= 0) ? localWall9 << shift : localWall9 >>> -shift; 
                seen44 |= (shift >= 0) ? localSeen10 << shift : localSeen10 >>> -shift;
                wall44 |= (shift >= 0) ? localWall10 << shift : localWall10 >>> -shift;
            break;
            
            case 55: 
                seen55 |= (shift >= 0) ? localSeen0 << shift : localSeen0 >>> -shift;
                wall55 |= (shift >= 0) ? localWall0 << shift : localWall0 >>> -shift; 
                seen54 |= (shift >= 0) ? localSeen1 << shift : localSeen1 >>> -shift;
                wall54 |= (shift >= 0) ? localWall1 << shift : localWall1 >>> -shift; 
                seen53 |= (shift >= 0) ? localSeen2 << shift : localSeen2 >>> -shift;
                wall53 |= (shift >= 0) ? localWall2 << shift : localWall2 >>> -shift; 
                seen52 |= (shift >= 0) ? localSeen3 << shift : localSeen3 >>> -shift;
                wall52 |= (shift >= 0) ? localWall3 << shift : localWall3 >>> -shift; 
                seen51 |= (shift >= 0) ? localSeen4 << shift : localSeen4 >>> -shift;
                wall51 |= (shift >= 0) ? localWall4 << shift : localWall4 >>> -shift; 
                seen50 |= (shift >= 0) ? localSeen5 << shift : localSeen5 >>> -shift;
                wall50 |= (shift >= 0) ? localWall5 << shift : localWall5 >>> -shift; 
                seen49 |= (shift >= 0) ? localSeen6 << shift : localSeen6 >>> -shift;
                wall49 |= (shift >= 0) ? localWall6 << shift : localWall6 >>> -shift; 
                seen48 |= (shift >= 0) ? localSeen7 << shift : localSeen7 >>> -shift;
                wall48 |= (shift >= 0) ? localWall7 << shift : localWall7 >>> -shift; 
                seen47 |= (shift >= 0) ? localSeen8 << shift : localSeen8 >>> -shift;
                wall47 |= (shift >= 0) ? localWall8 << shift : localWall8 >>> -shift; 
                seen46 |= (shift >= 0) ? localSeen9 << shift : localSeen9 >>> -shift;
                wall46 |= (shift >= 0) ? localWall9 << shift : localWall9 >>> -shift; 
                seen45 |= (shift >= 0) ? localSeen10 << shift : localSeen10 >>> -shift;
                wall45 |= (shift >= 0) ? localWall10 << shift : localWall10 >>> -shift;
            break;
            
            case 56: 
                seen56 |= (shift >= 0) ? localSeen0 << shift : localSeen0 >>> -shift;
                wall56 |= (shift >= 0) ? localWall0 << shift : localWall0 >>> -shift; 
                seen55 |= (shift >= 0) ? localSeen1 << shift : localSeen1 >>> -shift;
                wall55 |= (shift >= 0) ? localWall1 << shift : localWall1 >>> -shift; 
                seen54 |= (shift >= 0) ? localSeen2 << shift : localSeen2 >>> -shift;
                wall54 |= (shift >= 0) ? localWall2 << shift : localWall2 >>> -shift; 
                seen53 |= (shift >= 0) ? localSeen3 << shift : localSeen3 >>> -shift;
                wall53 |= (shift >= 0) ? localWall3 << shift : localWall3 >>> -shift; 
                seen52 |= (shift >= 0) ? localSeen4 << shift : localSeen4 >>> -shift;
                wall52 |= (shift >= 0) ? localWall4 << shift : localWall4 >>> -shift; 
                seen51 |= (shift >= 0) ? localSeen5 << shift : localSeen5 >>> -shift;
                wall51 |= (shift >= 0) ? localWall5 << shift : localWall5 >>> -shift; 
                seen50 |= (shift >= 0) ? localSeen6 << shift : localSeen6 >>> -shift;
                wall50 |= (shift >= 0) ? localWall6 << shift : localWall6 >>> -shift; 
                seen49 |= (shift >= 0) ? localSeen7 << shift : localSeen7 >>> -shift;
                wall49 |= (shift >= 0) ? localWall7 << shift : localWall7 >>> -shift; 
                seen48 |= (shift >= 0) ? localSeen8 << shift : localSeen8 >>> -shift;
                wall48 |= (shift >= 0) ? localWall8 << shift : localWall8 >>> -shift; 
                seen47 |= (shift >= 0) ? localSeen9 << shift : localSeen9 >>> -shift;
                wall47 |= (shift >= 0) ? localWall9 << shift : localWall9 >>> -shift; 
                seen46 |= (shift >= 0) ? localSeen10 << shift : localSeen10 >>> -shift;
                wall46 |= (shift >= 0) ? localWall10 << shift : localWall10 >>> -shift;
            break;
            
            case 57: 
                seen57 |= (shift >= 0) ? localSeen0 << shift : localSeen0 >>> -shift;
                wall57 |= (shift >= 0) ? localWall0 << shift : localWall0 >>> -shift; 
                seen56 |= (shift >= 0) ? localSeen1 << shift : localSeen1 >>> -shift;
                wall56 |= (shift >= 0) ? localWall1 << shift : localWall1 >>> -shift; 
                seen55 |= (shift >= 0) ? localSeen2 << shift : localSeen2 >>> -shift;
                wall55 |= (shift >= 0) ? localWall2 << shift : localWall2 >>> -shift; 
                seen54 |= (shift >= 0) ? localSeen3 << shift : localSeen3 >>> -shift;
                wall54 |= (shift >= 0) ? localWall3 << shift : localWall3 >>> -shift; 
                seen53 |= (shift >= 0) ? localSeen4 << shift : localSeen4 >>> -shift;
                wall53 |= (shift >= 0) ? localWall4 << shift : localWall4 >>> -shift; 
                seen52 |= (shift >= 0) ? localSeen5 << shift : localSeen5 >>> -shift;
                wall52 |= (shift >= 0) ? localWall5 << shift : localWall5 >>> -shift; 
                seen51 |= (shift >= 0) ? localSeen6 << shift : localSeen6 >>> -shift;
                wall51 |= (shift >= 0) ? localWall6 << shift : localWall6 >>> -shift; 
                seen50 |= (shift >= 0) ? localSeen7 << shift : localSeen7 >>> -shift;
                wall50 |= (shift >= 0) ? localWall7 << shift : localWall7 >>> -shift; 
                seen49 |= (shift >= 0) ? localSeen8 << shift : localSeen8 >>> -shift;
                wall49 |= (shift >= 0) ? localWall8 << shift : localWall8 >>> -shift; 
                seen48 |= (shift >= 0) ? localSeen9 << shift : localSeen9 >>> -shift;
                wall48 |= (shift >= 0) ? localWall9 << shift : localWall9 >>> -shift; 
                seen47 |= (shift >= 0) ? localSeen10 << shift : localSeen10 >>> -shift;
                wall47 |= (shift >= 0) ? localWall10 << shift : localWall10 >>> -shift;
            break;
            
            case 58: 
                seen58 |= (shift >= 0) ? localSeen0 << shift : localSeen0 >>> -shift;
                wall58 |= (shift >= 0) ? localWall0 << shift : localWall0 >>> -shift; 
                seen57 |= (shift >= 0) ? localSeen1 << shift : localSeen1 >>> -shift;
                wall57 |= (shift >= 0) ? localWall1 << shift : localWall1 >>> -shift; 
                seen56 |= (shift >= 0) ? localSeen2 << shift : localSeen2 >>> -shift;
                wall56 |= (shift >= 0) ? localWall2 << shift : localWall2 >>> -shift; 
                seen55 |= (shift >= 0) ? localSeen3 << shift : localSeen3 >>> -shift;
                wall55 |= (shift >= 0) ? localWall3 << shift : localWall3 >>> -shift; 
                seen54 |= (shift >= 0) ? localSeen4 << shift : localSeen4 >>> -shift;
                wall54 |= (shift >= 0) ? localWall4 << shift : localWall4 >>> -shift; 
                seen53 |= (shift >= 0) ? localSeen5 << shift : localSeen5 >>> -shift;
                wall53 |= (shift >= 0) ? localWall5 << shift : localWall5 >>> -shift; 
                seen52 |= (shift >= 0) ? localSeen6 << shift : localSeen6 >>> -shift;
                wall52 |= (shift >= 0) ? localWall6 << shift : localWall6 >>> -shift; 
                seen51 |= (shift >= 0) ? localSeen7 << shift : localSeen7 >>> -shift;
                wall51 |= (shift >= 0) ? localWall7 << shift : localWall7 >>> -shift; 
                seen50 |= (shift >= 0) ? localSeen8 << shift : localSeen8 >>> -shift;
                wall50 |= (shift >= 0) ? localWall8 << shift : localWall8 >>> -shift; 
                seen49 |= (shift >= 0) ? localSeen9 << shift : localSeen9 >>> -shift;
                wall49 |= (shift >= 0) ? localWall9 << shift : localWall9 >>> -shift; 
                seen48 |= (shift >= 0) ? localSeen10 << shift : localSeen10 >>> -shift;
                wall48 |= (shift >= 0) ? localWall10 << shift : localWall10 >>> -shift;
            break;
            
            case 59: 
                seen59 |= (shift >= 0) ? localSeen0 << shift : localSeen0 >>> -shift;
                wall59 |= (shift >= 0) ? localWall0 << shift : localWall0 >>> -shift; 
                seen58 |= (shift >= 0) ? localSeen1 << shift : localSeen1 >>> -shift;
                wall58 |= (shift >= 0) ? localWall1 << shift : localWall1 >>> -shift; 
                seen57 |= (shift >= 0) ? localSeen2 << shift : localSeen2 >>> -shift;
                wall57 |= (shift >= 0) ? localWall2 << shift : localWall2 >>> -shift; 
                seen56 |= (shift >= 0) ? localSeen3 << shift : localSeen3 >>> -shift;
                wall56 |= (shift >= 0) ? localWall3 << shift : localWall3 >>> -shift; 
                seen55 |= (shift >= 0) ? localSeen4 << shift : localSeen4 >>> -shift;
                wall55 |= (shift >= 0) ? localWall4 << shift : localWall4 >>> -shift; 
                seen54 |= (shift >= 0) ? localSeen5 << shift : localSeen5 >>> -shift;
                wall54 |= (shift >= 0) ? localWall5 << shift : localWall5 >>> -shift; 
                seen53 |= (shift >= 0) ? localSeen6 << shift : localSeen6 >>> -shift;
                wall53 |= (shift >= 0) ? localWall6 << shift : localWall6 >>> -shift; 
                seen52 |= (shift >= 0) ? localSeen7 << shift : localSeen7 >>> -shift;
                wall52 |= (shift >= 0) ? localWall7 << shift : localWall7 >>> -shift; 
                seen51 |= (shift >= 0) ? localSeen8 << shift : localSeen8 >>> -shift;
                wall51 |= (shift >= 0) ? localWall8 << shift : localWall8 >>> -shift; 
                seen50 |= (shift >= 0) ? localSeen9 << shift : localSeen9 >>> -shift;
                wall50 |= (shift >= 0) ? localWall9 << shift : localWall9 >>> -shift; 
                seen49 |= (shift >= 0) ? localSeen10 << shift : localSeen10 >>> -shift;
                wall49 |= (shift >= 0) ? localWall10 << shift : localWall10 >>> -shift;
            break;
            
            case 60: 
                seen59 |= (shift >= 0) ? localSeen1 << shift : localSeen1 >>> -shift;
                wall59 |= (shift >= 0) ? localWall1 << shift : localWall1 >>> -shift; 
                seen58 |= (shift >= 0) ? localSeen2 << shift : localSeen2 >>> -shift;
                wall58 |= (shift >= 0) ? localWall2 << shift : localWall2 >>> -shift; 
                seen57 |= (shift >= 0) ? localSeen3 << shift : localSeen3 >>> -shift;
                wall57 |= (shift >= 0) ? localWall3 << shift : localWall3 >>> -shift; 
                seen56 |= (shift >= 0) ? localSeen4 << shift : localSeen4 >>> -shift;
                wall56 |= (shift >= 0) ? localWall4 << shift : localWall4 >>> -shift; 
                seen55 |= (shift >= 0) ? localSeen5 << shift : localSeen5 >>> -shift;
                wall55 |= (shift >= 0) ? localWall5 << shift : localWall5 >>> -shift; 
                seen54 |= (shift >= 0) ? localSeen6 << shift : localSeen6 >>> -shift;
                wall54 |= (shift >= 0) ? localWall6 << shift : localWall6 >>> -shift; 
                seen53 |= (shift >= 0) ? localSeen7 << shift : localSeen7 >>> -shift;
                wall53 |= (shift >= 0) ? localWall7 << shift : localWall7 >>> -shift; 
                seen52 |= (shift >= 0) ? localSeen8 << shift : localSeen8 >>> -shift;
                wall52 |= (shift >= 0) ? localWall8 << shift : localWall8 >>> -shift; 
                seen51 |= (shift >= 0) ? localSeen9 << shift : localSeen9 >>> -shift;
                wall51 |= (shift >= 0) ? localWall9 << shift : localWall9 >>> -shift; 
                seen50 |= (shift >= 0) ? localSeen10 << shift : localSeen10 >>> -shift;
                wall50 |= (shift >= 0) ? localWall10 << shift : localWall10 >>> -shift;
            break;
            
            case 61: 
                seen59 |= (shift >= 0) ? localSeen2 << shift : localSeen2 >>> -shift;
                wall59 |= (shift >= 0) ? localWall2 << shift : localWall2 >>> -shift; 
                seen58 |= (shift >= 0) ? localSeen3 << shift : localSeen3 >>> -shift;
                wall58 |= (shift >= 0) ? localWall3 << shift : localWall3 >>> -shift; 
                seen57 |= (shift >= 0) ? localSeen4 << shift : localSeen4 >>> -shift;
                wall57 |= (shift >= 0) ? localWall4 << shift : localWall4 >>> -shift; 
                seen56 |= (shift >= 0) ? localSeen5 << shift : localSeen5 >>> -shift;
                wall56 |= (shift >= 0) ? localWall5 << shift : localWall5 >>> -shift; 
                seen55 |= (shift >= 0) ? localSeen6 << shift : localSeen6 >>> -shift;
                wall55 |= (shift >= 0) ? localWall6 << shift : localWall6 >>> -shift; 
                seen54 |= (shift >= 0) ? localSeen7 << shift : localSeen7 >>> -shift;
                wall54 |= (shift >= 0) ? localWall7 << shift : localWall7 >>> -shift; 
                seen53 |= (shift >= 0) ? localSeen8 << shift : localSeen8 >>> -shift;
                wall53 |= (shift >= 0) ? localWall8 << shift : localWall8 >>> -shift; 
                seen52 |= (shift >= 0) ? localSeen9 << shift : localSeen9 >>> -shift;
                wall52 |= (shift >= 0) ? localWall9 << shift : localWall9 >>> -shift; 
                seen51 |= (shift >= 0) ? localSeen10 << shift : localSeen10 >>> -shift;
                wall51 |= (shift >= 0) ? localWall10 << shift : localWall10 >>> -shift;
            break;
            
            case 62: 
                seen59 |= (shift >= 0) ? localSeen3 << shift : localSeen3 >>> -shift;
                wall59 |= (shift >= 0) ? localWall3 << shift : localWall3 >>> -shift; 
                seen58 |= (shift >= 0) ? localSeen4 << shift : localSeen4 >>> -shift;
                wall58 |= (shift >= 0) ? localWall4 << shift : localWall4 >>> -shift; 
                seen57 |= (shift >= 0) ? localSeen5 << shift : localSeen5 >>> -shift;
                wall57 |= (shift >= 0) ? localWall5 << shift : localWall5 >>> -shift; 
                seen56 |= (shift >= 0) ? localSeen6 << shift : localSeen6 >>> -shift;
                wall56 |= (shift >= 0) ? localWall6 << shift : localWall6 >>> -shift; 
                seen55 |= (shift >= 0) ? localSeen7 << shift : localSeen7 >>> -shift;
                wall55 |= (shift >= 0) ? localWall7 << shift : localWall7 >>> -shift; 
                seen54 |= (shift >= 0) ? localSeen8 << shift : localSeen8 >>> -shift;
                wall54 |= (shift >= 0) ? localWall8 << shift : localWall8 >>> -shift; 
                seen53 |= (shift >= 0) ? localSeen9 << shift : localSeen9 >>> -shift;
                wall53 |= (shift >= 0) ? localWall9 << shift : localWall9 >>> -shift; 
                seen52 |= (shift >= 0) ? localSeen10 << shift : localSeen10 >>> -shift;
                wall52 |= (shift >= 0) ? localWall10 << shift : localWall10 >>> -shift;
            break;
            
            case 63: 
                seen59 |= (shift >= 0) ? localSeen4 << shift : localSeen4 >>> -shift;
                wall59 |= (shift >= 0) ? localWall4 << shift : localWall4 >>> -shift; 
                seen58 |= (shift >= 0) ? localSeen5 << shift : localSeen5 >>> -shift;
                wall58 |= (shift >= 0) ? localWall5 << shift : localWall5 >>> -shift; 
                seen57 |= (shift >= 0) ? localSeen6 << shift : localSeen6 >>> -shift;
                wall57 |= (shift >= 0) ? localWall6 << shift : localWall6 >>> -shift; 
                seen56 |= (shift >= 0) ? localSeen7 << shift : localSeen7 >>> -shift;
                wall56 |= (shift >= 0) ? localWall7 << shift : localWall7 >>> -shift; 
                seen55 |= (shift >= 0) ? localSeen8 << shift : localSeen8 >>> -shift;
                wall55 |= (shift >= 0) ? localWall8 << shift : localWall8 >>> -shift; 
                seen54 |= (shift >= 0) ? localSeen9 << shift : localSeen9 >>> -shift;
                wall54 |= (shift >= 0) ? localWall9 << shift : localWall9 >>> -shift; 
                seen53 |= (shift >= 0) ? localSeen10 << shift : localSeen10 >>> -shift;
                wall53 |= (shift >= 0) ? localWall10 << shift : localWall10 >>> -shift;
            break;
            
            case 64: 
                seen59 |= (shift >= 0) ? localSeen5 << shift : localSeen5 >>> -shift;
                wall59 |= (shift >= 0) ? localWall5 << shift : localWall5 >>> -shift; 
                seen58 |= (shift >= 0) ? localSeen6 << shift : localSeen6 >>> -shift;
                wall58 |= (shift >= 0) ? localWall6 << shift : localWall6 >>> -shift; 
                seen57 |= (shift >= 0) ? localSeen7 << shift : localSeen7 >>> -shift;
                wall57 |= (shift >= 0) ? localWall7 << shift : localWall7 >>> -shift; 
                seen56 |= (shift >= 0) ? localSeen8 << shift : localSeen8 >>> -shift;
                wall56 |= (shift >= 0) ? localWall8 << shift : localWall8 >>> -shift; 
                seen55 |= (shift >= 0) ? localSeen9 << shift : localSeen9 >>> -shift;
                wall55 |= (shift >= 0) ? localWall9 << shift : localWall9 >>> -shift; 
                seen54 |= (shift >= 0) ? localSeen10 << shift : localSeen10 >>> -shift;
                wall54 |= (shift >= 0) ? localWall10 << shift : localWall10 >>> -shift;
            break;
            
            case 65: 
                seen59 |= (shift >= 0) ? localSeen6 << shift : localSeen6 >>> -shift;
                wall59 |= (shift >= 0) ? localWall6 << shift : localWall6 >>> -shift; 
                seen58 |= (shift >= 0) ? localSeen7 << shift : localSeen7 >>> -shift;
                wall58 |= (shift >= 0) ? localWall7 << shift : localWall7 >>> -shift; 
                seen57 |= (shift >= 0) ? localSeen8 << shift : localSeen8 >>> -shift;
                wall57 |= (shift >= 0) ? localWall8 << shift : localWall8 >>> -shift; 
                seen56 |= (shift >= 0) ? localSeen9 << shift : localSeen9 >>> -shift;
                wall56 |= (shift >= 0) ? localWall9 << shift : localWall9 >>> -shift; 
                seen55 |= (shift >= 0) ? localSeen10 << shift : localSeen10 >>> -shift;
                wall55 |= (shift >= 0) ? localWall10 << shift : localWall10 >>> -shift;
            break;
            
        }
    }

    public static boolean isSeenWall(MapLocation loc) {
        int shift = W-loc.x-1;
        //System.out.println(shift + ", " + (60 - loc.y - 1));
        switch(60 - loc.y - 1) {
            
            case 0:
            //return (((seen0 >>> shift) & 1) > 0) || !(((wall0 >>> shift) & 1) > 0);
            //System.out.println(shift + ", " + 59 + ".. " + String.format("%60s", Long.toBinaryString(wall59)).replace(' ', '0'));
            return (((wall59 >>> shift) & 1) > 0);
            
            case 1:
            //return (((seen1 >>> shift) & 1) > 0) || !(((wall1 >>> shift) & 1) > 0);
            //System.out.println(shift + ", " + 58 + ".. " + String.format("%60s", Long.toBinaryString(wall58)).replace(' ', '0'));
            return (((wall58 >>> shift) & 1) > 0);
            
            case 2:
            //return (((seen2 >>> shift) & 1) > 0) || !(((wall2 >>> shift) & 1) > 0);
            //System.out.println(shift + ", " + 57 + ".. " + String.format("%60s", Long.toBinaryString(wall57)).replace(' ', '0'));
            return (((wall57 >>> shift) & 1) > 0);
            
            case 3:
            //return (((seen3 >>> shift) & 1) > 0) || !(((wall3 >>> shift) & 1) > 0);
            //System.out.println(shift + ", " + 56 + ".. " + String.format("%60s", Long.toBinaryString(wall56)).replace(' ', '0'));
            return (((wall56 >>> shift) & 1) > 0);
            
            case 4:
            //return (((seen4 >>> shift) & 1) > 0) || !(((wall4 >>> shift) & 1) > 0);
            //System.out.println(shift + ", " + 55 + ".. " + String.format("%60s", Long.toBinaryString(wall55)).replace(' ', '0'));
            return (((wall55 >>> shift) & 1) > 0);
            
            case 5:
            //return (((seen5 >>> shift) & 1) > 0) || !(((wall5 >>> shift) & 1) > 0);
            //System.out.println(shift + ", " + 54 + ".. " + String.format("%60s", Long.toBinaryString(wall54)).replace(' ', '0'));
            return (((wall54 >>> shift) & 1) > 0);
            
            case 6:
            //return (((seen6 >>> shift) & 1) > 0) || !(((wall6 >>> shift) & 1) > 0);
            //System.out.println(shift + ", " + 53 + ".. " + String.format("%60s", Long.toBinaryString(wall53)).replace(' ', '0'));
            return (((wall53 >>> shift) & 1) > 0);
            
            case 7:
            //return (((seen7 >>> shift) & 1) > 0) || !(((wall7 >>> shift) & 1) > 0);
            //System.out.println(shift + ", " + 52 + ".. " + String.format("%60s", Long.toBinaryString(wall52)).replace(' ', '0'));
            return (((wall52 >>> shift) & 1) > 0);
            
            case 8:
            //return (((seen8 >>> shift) & 1) > 0) || !(((wall8 >>> shift) & 1) > 0);
            //System.out.println(shift + ", " + 51 + ".. " + String.format("%60s", Long.toBinaryString(wall51)).replace(' ', '0'));
            return (((wall51 >>> shift) & 1) > 0);
            
            case 9:
            //return (((seen9 >>> shift) & 1) > 0) || !(((wall9 >>> shift) & 1) > 0);
            //System.out.println(shift + ", " + 50 + ".. " + String.format("%60s", Long.toBinaryString(wall50)).replace(' ', '0'));
            return (((wall50 >>> shift) & 1) > 0);
            
            case 10:
            //return (((seen10 >>> shift) & 1) > 0) || !(((wall10 >>> shift) & 1) > 0);
            //System.out.println(shift + ", " + 49 + ".. " + String.format("%60s", Long.toBinaryString(wall49)).replace(' ', '0'));
            return (((wall49 >>> shift) & 1) > 0);
            
            case 11:
            //return (((seen11 >>> shift) & 1) > 0) || !(((wall11 >>> shift) & 1) > 0);
            //System.out.println(shift + ", " + 48 + ".. " + String.format("%60s", Long.toBinaryString(wall48)).replace(' ', '0'));
            return (((wall48 >>> shift) & 1) > 0);
            
            case 12:
            //return (((seen12 >>> shift) & 1) > 0) || !(((wall12 >>> shift) & 1) > 0);
            //System.out.println(shift + ", " + 47 + ".. " + String.format("%60s", Long.toBinaryString(wall47)).replace(' ', '0'));
            return (((wall47 >>> shift) & 1) > 0);
            
            case 13:
            //return (((seen13 >>> shift) & 1) > 0) || !(((wall13 >>> shift) & 1) > 0);
            //System.out.println(shift + ", " + 46 + ".. " + String.format("%60s", Long.toBinaryString(wall46)).replace(' ', '0'));
            return (((wall46 >>> shift) & 1) > 0);
            
            case 14:
            //return (((seen14 >>> shift) & 1) > 0) || !(((wall14 >>> shift) & 1) > 0);
            //System.out.println(shift + ", " + 45 + ".. " + String.format("%60s", Long.toBinaryString(wall45)).replace(' ', '0'));
            return (((wall45 >>> shift) & 1) > 0);
            
            case 15:
            //return (((seen15 >>> shift) & 1) > 0) || !(((wall15 >>> shift) & 1) > 0);
            //System.out.println(shift + ", " + 44 + ".. " + String.format("%60s", Long.toBinaryString(wall44)).replace(' ', '0'));
            return (((wall44 >>> shift) & 1) > 0);
            
            case 16:
            //return (((seen16 >>> shift) & 1) > 0) || !(((wall16 >>> shift) & 1) > 0);
            //System.out.println(shift + ", " + 43 + ".. " + String.format("%60s", Long.toBinaryString(wall43)).replace(' ', '0'));
            return (((wall43 >>> shift) & 1) > 0);
            
            case 17:
            //return (((seen17 >>> shift) & 1) > 0) || !(((wall17 >>> shift) & 1) > 0);
            //System.out.println(shift + ", " + 42 + ".. " + String.format("%60s", Long.toBinaryString(wall42)).replace(' ', '0'));
            return (((wall42 >>> shift) & 1) > 0);
            
            case 18:
            //return (((seen18 >>> shift) & 1) > 0) || !(((wall18 >>> shift) & 1) > 0);
            //System.out.println(shift + ", " + 41 + ".. " + String.format("%60s", Long.toBinaryString(wall41)).replace(' ', '0'));
            return (((wall41 >>> shift) & 1) > 0);
            
            case 19:
            //return (((seen19 >>> shift) & 1) > 0) || !(((wall19 >>> shift) & 1) > 0);
            //System.out.println(shift + ", " + 40 + ".. " + String.format("%60s", Long.toBinaryString(wall40)).replace(' ', '0'));
            return (((wall40 >>> shift) & 1) > 0);
            
            case 20:
            //return (((seen20 >>> shift) & 1) > 0) || !(((wall20 >>> shift) & 1) > 0);
            //System.out.println(shift + ", " + 39 + ".. " + String.format("%60s", Long.toBinaryString(wall39)).replace(' ', '0'));
            return (((wall39 >>> shift) & 1) > 0);
            
            case 21:
            //return (((seen21 >>> shift) & 1) > 0) || !(((wall21 >>> shift) & 1) > 0);
            //System.out.println(shift + ", " + 38 + ".. " + String.format("%60s", Long.toBinaryString(wall38)).replace(' ', '0'));
            return (((wall38 >>> shift) & 1) > 0);
            
            case 22:
            //return (((seen22 >>> shift) & 1) > 0) || !(((wall22 >>> shift) & 1) > 0);
            //System.out.println(shift + ", " + 37 + ".. " + String.format("%60s", Long.toBinaryString(wall37)).replace(' ', '0'));
            return (((wall37 >>> shift) & 1) > 0);
            
            case 23:
            //return (((seen23 >>> shift) & 1) > 0) || !(((wall23 >>> shift) & 1) > 0);
            //System.out.println(shift + ", " + 36 + ".. " + String.format("%60s", Long.toBinaryString(wall36)).replace(' ', '0'));
            return (((wall36 >>> shift) & 1) > 0);
            
            case 24:
            //return (((seen24 >>> shift) & 1) > 0) || !(((wall24 >>> shift) & 1) > 0);
            //System.out.println(shift + ", " + 35 + ".. " + String.format("%60s", Long.toBinaryString(wall35)).replace(' ', '0'));
            return (((wall35 >>> shift) & 1) > 0);
            
            case 25:
            //return (((seen25 >>> shift) & 1) > 0) || !(((wall25 >>> shift) & 1) > 0);
            //System.out.println(shift + ", " + 34 + ".. " + String.format("%60s", Long.toBinaryString(wall34)).replace(' ', '0'));
            return (((wall34 >>> shift) & 1) > 0);
            
            case 26:
            //return (((seen26 >>> shift) & 1) > 0) || !(((wall26 >>> shift) & 1) > 0);
            //System.out.println(shift + ", " + 33 + ".. " + String.format("%60s", Long.toBinaryString(wall33)).replace(' ', '0'));
            return (((wall33 >>> shift) & 1) > 0);
            
            case 27:
            //return (((seen27 >>> shift) & 1) > 0) || !(((wall27 >>> shift) & 1) > 0);
            //System.out.println(shift + ", " + 32 + ".. " + String.format("%60s", Long.toBinaryString(wall32)).replace(' ', '0'));
            return (((wall32 >>> shift) & 1) > 0);
            
            case 28:
            //return (((seen28 >>> shift) & 1) > 0) || !(((wall28 >>> shift) & 1) > 0);
            //System.out.println(shift + ", " + 31 + ".. " + String.format("%60s", Long.toBinaryString(wall31)).replace(' ', '0'));
            return (((wall31 >>> shift) & 1) > 0);
            
            case 29:
            //return (((seen29 >>> shift) & 1) > 0) || !(((wall29 >>> shift) & 1) > 0);
            //System.out.println(shift + ", " + 30 + ".. " + String.format("%60s", Long.toBinaryString(wall30)).replace(' ', '0'));
            return (((wall30 >>> shift) & 1) > 0);
            
            case 30:
            //return (((seen30 >>> shift) & 1) > 0) || !(((wall30 >>> shift) & 1) > 0);
            //System.out.println(shift + ", " + 29 + ".. " + String.format("%60s", Long.toBinaryString(wall29)).replace(' ', '0'));
            return (((wall29 >>> shift) & 1) > 0);
            
            case 31:
            //return (((seen31 >>> shift) & 1) > 0) || !(((wall31 >>> shift) & 1) > 0);
            //System.out.println(shift + ", " + 28 + ".. " + String.format("%60s", Long.toBinaryString(wall28)).replace(' ', '0'));
            return (((wall28 >>> shift) & 1) > 0);
            
            case 32:
            //return (((seen32 >>> shift) & 1) > 0) || !(((wall32 >>> shift) & 1) > 0);
            //System.out.println(shift + ", " + 27 + ".. " + String.format("%60s", Long.toBinaryString(wall27)).replace(' ', '0'));
            return (((wall27 >>> shift) & 1) > 0);
            
            case 33:
            //return (((seen33 >>> shift) & 1) > 0) || !(((wall33 >>> shift) & 1) > 0);
            //System.out.println(shift + ", " + 26 + ".. " + String.format("%60s", Long.toBinaryString(wall26)).replace(' ', '0'));
            return (((wall26 >>> shift) & 1) > 0);
            
            case 34:
            //return (((seen34 >>> shift) & 1) > 0) || !(((wall34 >>> shift) & 1) > 0);
            //System.out.println(shift + ", " + 25 + ".. " + String.format("%60s", Long.toBinaryString(wall25)).replace(' ', '0'));
            return (((wall25 >>> shift) & 1) > 0);
            
            case 35:
            //return (((seen35 >>> shift) & 1) > 0) || !(((wall35 >>> shift) & 1) > 0);
            //System.out.println(shift + ", " + 24 + ".. " + String.format("%60s", Long.toBinaryString(wall24)).replace(' ', '0'));
            return (((wall24 >>> shift) & 1) > 0);
            
            case 36:
            //return (((seen36 >>> shift) & 1) > 0) || !(((wall36 >>> shift) & 1) > 0);
            //System.out.println(shift + ", " + 23 + ".. " + String.format("%60s", Long.toBinaryString(wall23)).replace(' ', '0'));
            return (((wall23 >>> shift) & 1) > 0);
            
            case 37:
            //return (((seen37 >>> shift) & 1) > 0) || !(((wall37 >>> shift) & 1) > 0);
            //System.out.println(shift + ", " + 22 + ".. " + String.format("%60s", Long.toBinaryString(wall22)).replace(' ', '0'));
            return (((wall22 >>> shift) & 1) > 0);
            
            case 38:
            //return (((seen38 >>> shift) & 1) > 0) || !(((wall38 >>> shift) & 1) > 0);
            //System.out.println(shift + ", " + 21 + ".. " + String.format("%60s", Long.toBinaryString(wall21)).replace(' ', '0'));
            return (((wall21 >>> shift) & 1) > 0);
            
            case 39:
            //return (((seen39 >>> shift) & 1) > 0) || !(((wall39 >>> shift) & 1) > 0);
            //System.out.println(shift + ", " + 20 + ".. " + String.format("%60s", Long.toBinaryString(wall20)).replace(' ', '0'));
            return (((wall20 >>> shift) & 1) > 0);
            
            case 40:
            //return (((seen40 >>> shift) & 1) > 0) || !(((wall40 >>> shift) & 1) > 0);
            //System.out.println(shift + ", " + 19 + ".. " + String.format("%60s", Long.toBinaryString(wall19)).replace(' ', '0'));
            return (((wall19 >>> shift) & 1) > 0);
            
            case 41:
            //return (((seen41 >>> shift) & 1) > 0) || !(((wall41 >>> shift) & 1) > 0);
            //System.out.println(shift + ", " + 18 + ".. " + String.format("%60s", Long.toBinaryString(wall18)).replace(' ', '0'));
            return (((wall18 >>> shift) & 1) > 0);
            
            case 42:
            //return (((seen42 >>> shift) & 1) > 0) || !(((wall42 >>> shift) & 1) > 0);
            //System.out.println(shift + ", " + 17 + ".. " + String.format("%60s", Long.toBinaryString(wall17)).replace(' ', '0'));
            return (((wall17 >>> shift) & 1) > 0);
            
            case 43:
            //return (((seen43 >>> shift) & 1) > 0) || !(((wall43 >>> shift) & 1) > 0);
            //System.out.println(shift + ", " + 16 + ".. " + String.format("%60s", Long.toBinaryString(wall16)).replace(' ', '0'));
            return (((wall16 >>> shift) & 1) > 0);
            
            case 44:
            //return (((seen44 >>> shift) & 1) > 0) || !(((wall44 >>> shift) & 1) > 0);
            //System.out.println(shift + ", " + 15 + ".. " + String.format("%60s", Long.toBinaryString(wall15)).replace(' ', '0'));
            return (((wall15 >>> shift) & 1) > 0);
            
            case 45:
            //return (((seen45 >>> shift) & 1) > 0) || !(((wall45 >>> shift) & 1) > 0);
            //System.out.println(shift + ", " + 14 + ".. " + String.format("%60s", Long.toBinaryString(wall14)).replace(' ', '0'));
            return (((wall14 >>> shift) & 1) > 0);
            
            case 46:
            //return (((seen46 >>> shift) & 1) > 0) || !(((wall46 >>> shift) & 1) > 0);
            //System.out.println(shift + ", " + 13 + ".. " + String.format("%60s", Long.toBinaryString(wall13)).replace(' ', '0'));
            return (((wall13 >>> shift) & 1) > 0);
            
            case 47:
            //return (((seen47 >>> shift) & 1) > 0) || !(((wall47 >>> shift) & 1) > 0);
            //System.out.println(shift + ", " + 12 + ".. " + String.format("%60s", Long.toBinaryString(wall12)).replace(' ', '0'));
            return (((wall12 >>> shift) & 1) > 0);
            
            case 48:
            //return (((seen48 >>> shift) & 1) > 0) || !(((wall48 >>> shift) & 1) > 0);
            //System.out.println(shift + ", " + 11 + ".. " + String.format("%60s", Long.toBinaryString(wall11)).replace(' ', '0'));
            return (((wall11 >>> shift) & 1) > 0);
            
            case 49:
            //return (((seen49 >>> shift) & 1) > 0) || !(((wall49 >>> shift) & 1) > 0);
            //System.out.println(shift + ", " + 10 + ".. " + String.format("%60s", Long.toBinaryString(wall10)).replace(' ', '0'));
            return (((wall10 >>> shift) & 1) > 0);
            
            case 50:
            //return (((seen50 >>> shift) & 1) > 0) || !(((wall50 >>> shift) & 1) > 0);
            //System.out.println(shift + ", " + 9 + ".. " + String.format("%60s", Long.toBinaryString(wall9)).replace(' ', '0'));
            return (((wall9 >>> shift) & 1) > 0);
            
            case 51:
            //return (((seen51 >>> shift) & 1) > 0) || !(((wall51 >>> shift) & 1) > 0);
            //System.out.println(shift + ", " + 8 + ".. " + String.format("%60s", Long.toBinaryString(wall8)).replace(' ', '0'));
            return (((wall8 >>> shift) & 1) > 0);
            
            case 52:
            //return (((seen52 >>> shift) & 1) > 0) || !(((wall52 >>> shift) & 1) > 0);
            //System.out.println(shift + ", " + 7 + ".. " + String.format("%60s", Long.toBinaryString(wall7)).replace(' ', '0'));
            return (((wall7 >>> shift) & 1) > 0);
            
            case 53:
            //return (((seen53 >>> shift) & 1) > 0) || !(((wall53 >>> shift) & 1) > 0);
            //System.out.println(shift + ", " + 6 + ".. " + String.format("%60s", Long.toBinaryString(wall6)).replace(' ', '0'));
            return (((wall6 >>> shift) & 1) > 0);
            
            case 54:
            //return (((seen54 >>> shift) & 1) > 0) || !(((wall54 >>> shift) & 1) > 0);
            //System.out.println(shift + ", " + 5 + ".. " + String.format("%60s", Long.toBinaryString(wall5)).replace(' ', '0'));
            return (((wall5 >>> shift) & 1) > 0);
            
            case 55:
            //return (((seen55 >>> shift) & 1) > 0) || !(((wall55 >>> shift) & 1) > 0);
            //System.out.println(shift + ", " + 4 + ".. " + String.format("%60s", Long.toBinaryString(wall4)).replace(' ', '0'));
            return (((wall4 >>> shift) & 1) > 0);
            
            case 56:
            //return (((seen56 >>> shift) & 1) > 0) || !(((wall56 >>> shift) & 1) > 0);
            //System.out.println(shift + ", " + 3 + ".. " + String.format("%60s", Long.toBinaryString(wall3)).replace(' ', '0'));
            return (((wall3 >>> shift) & 1) > 0);
            
            case 57:
            //return (((seen57 >>> shift) & 1) > 0) || !(((wall57 >>> shift) & 1) > 0);
            //System.out.println(shift + ", " + 2 + ".. " + String.format("%60s", Long.toBinaryString(wall2)).replace(' ', '0'));
            return (((wall2 >>> shift) & 1) > 0);
            
            case 58:
            //return (((seen58 >>> shift) & 1) > 0) || !(((wall58 >>> shift) & 1) > 0);
            //System.out.println(shift + ", " + 1 + ".. " + String.format("%60s", Long.toBinaryString(wall1)).replace(' ', '0'));
            return (((wall1 >>> shift) & 1) > 0);
            
            case 59:
            //return (((seen59 >>> shift) & 1) > 0) || !(((wall59 >>> shift) & 1) > 0);
            //System.out.println(shift + ", " + 0 + ".. " + String.format("%60s", Long.toBinaryString(wall0)).replace(' ', '0'));
            return (((wall0 >>> shift) & 1) > 0);
            
        }
        return false;
    }

    public static void printWalls() {
        
            System.out.println(0 + ": " + String.format("%60s", Long.toBinaryString(wall59)).replace(' ', '0'));
        
            System.out.println(1 + ": " + String.format("%60s", Long.toBinaryString(wall58)).replace(' ', '0'));
        
            System.out.println(2 + ": " + String.format("%60s", Long.toBinaryString(wall57)).replace(' ', '0'));
        
            System.out.println(3 + ": " + String.format("%60s", Long.toBinaryString(wall56)).replace(' ', '0'));
        
            System.out.println(4 + ": " + String.format("%60s", Long.toBinaryString(wall55)).replace(' ', '0'));
        
            System.out.println(5 + ": " + String.format("%60s", Long.toBinaryString(wall54)).replace(' ', '0'));
        
            System.out.println(6 + ": " + String.format("%60s", Long.toBinaryString(wall53)).replace(' ', '0'));
        
            System.out.println(7 + ": " + String.format("%60s", Long.toBinaryString(wall52)).replace(' ', '0'));
        
            System.out.println(8 + ": " + String.format("%60s", Long.toBinaryString(wall51)).replace(' ', '0'));
        
            System.out.println(9 + ": " + String.format("%60s", Long.toBinaryString(wall50)).replace(' ', '0'));
        
            System.out.println(10 + ": " + String.format("%60s", Long.toBinaryString(wall49)).replace(' ', '0'));
        
            System.out.println(11 + ": " + String.format("%60s", Long.toBinaryString(wall48)).replace(' ', '0'));
        
            System.out.println(12 + ": " + String.format("%60s", Long.toBinaryString(wall47)).replace(' ', '0'));
        
            System.out.println(13 + ": " + String.format("%60s", Long.toBinaryString(wall46)).replace(' ', '0'));
        
            System.out.println(14 + ": " + String.format("%60s", Long.toBinaryString(wall45)).replace(' ', '0'));
        
            System.out.println(15 + ": " + String.format("%60s", Long.toBinaryString(wall44)).replace(' ', '0'));
        
            System.out.println(16 + ": " + String.format("%60s", Long.toBinaryString(wall43)).replace(' ', '0'));
        
            System.out.println(17 + ": " + String.format("%60s", Long.toBinaryString(wall42)).replace(' ', '0'));
        
            System.out.println(18 + ": " + String.format("%60s", Long.toBinaryString(wall41)).replace(' ', '0'));
        
            System.out.println(19 + ": " + String.format("%60s", Long.toBinaryString(wall40)).replace(' ', '0'));
        
            System.out.println(20 + ": " + String.format("%60s", Long.toBinaryString(wall39)).replace(' ', '0'));
        
            System.out.println(21 + ": " + String.format("%60s", Long.toBinaryString(wall38)).replace(' ', '0'));
        
            System.out.println(22 + ": " + String.format("%60s", Long.toBinaryString(wall37)).replace(' ', '0'));
        
            System.out.println(23 + ": " + String.format("%60s", Long.toBinaryString(wall36)).replace(' ', '0'));
        
            System.out.println(24 + ": " + String.format("%60s", Long.toBinaryString(wall35)).replace(' ', '0'));
        
            System.out.println(25 + ": " + String.format("%60s", Long.toBinaryString(wall34)).replace(' ', '0'));
        
            System.out.println(26 + ": " + String.format("%60s", Long.toBinaryString(wall33)).replace(' ', '0'));
        
            System.out.println(27 + ": " + String.format("%60s", Long.toBinaryString(wall32)).replace(' ', '0'));
        
            System.out.println(28 + ": " + String.format("%60s", Long.toBinaryString(wall31)).replace(' ', '0'));
        
            System.out.println(29 + ": " + String.format("%60s", Long.toBinaryString(wall30)).replace(' ', '0'));
        
            System.out.println(30 + ": " + String.format("%60s", Long.toBinaryString(wall29)).replace(' ', '0'));
        
            System.out.println(31 + ": " + String.format("%60s", Long.toBinaryString(wall28)).replace(' ', '0'));
        
            System.out.println(32 + ": " + String.format("%60s", Long.toBinaryString(wall27)).replace(' ', '0'));
        
            System.out.println(33 + ": " + String.format("%60s", Long.toBinaryString(wall26)).replace(' ', '0'));
        
            System.out.println(34 + ": " + String.format("%60s", Long.toBinaryString(wall25)).replace(' ', '0'));
        
            System.out.println(35 + ": " + String.format("%60s", Long.toBinaryString(wall24)).replace(' ', '0'));
        
            System.out.println(36 + ": " + String.format("%60s", Long.toBinaryString(wall23)).replace(' ', '0'));
        
            System.out.println(37 + ": " + String.format("%60s", Long.toBinaryString(wall22)).replace(' ', '0'));
        
            System.out.println(38 + ": " + String.format("%60s", Long.toBinaryString(wall21)).replace(' ', '0'));
        
            System.out.println(39 + ": " + String.format("%60s", Long.toBinaryString(wall20)).replace(' ', '0'));
        
            System.out.println(40 + ": " + String.format("%60s", Long.toBinaryString(wall19)).replace(' ', '0'));
        
            System.out.println(41 + ": " + String.format("%60s", Long.toBinaryString(wall18)).replace(' ', '0'));
        
            System.out.println(42 + ": " + String.format("%60s", Long.toBinaryString(wall17)).replace(' ', '0'));
        
            System.out.println(43 + ": " + String.format("%60s", Long.toBinaryString(wall16)).replace(' ', '0'));
        
            System.out.println(44 + ": " + String.format("%60s", Long.toBinaryString(wall15)).replace(' ', '0'));
        
            System.out.println(45 + ": " + String.format("%60s", Long.toBinaryString(wall14)).replace(' ', '0'));
        
            System.out.println(46 + ": " + String.format("%60s", Long.toBinaryString(wall13)).replace(' ', '0'));
        
            System.out.println(47 + ": " + String.format("%60s", Long.toBinaryString(wall12)).replace(' ', '0'));
        
            System.out.println(48 + ": " + String.format("%60s", Long.toBinaryString(wall11)).replace(' ', '0'));
        
            System.out.println(49 + ": " + String.format("%60s", Long.toBinaryString(wall10)).replace(' ', '0'));
        
            System.out.println(50 + ": " + String.format("%60s", Long.toBinaryString(wall9)).replace(' ', '0'));
        
            System.out.println(51 + ": " + String.format("%60s", Long.toBinaryString(wall8)).replace(' ', '0'));
        
            System.out.println(52 + ": " + String.format("%60s", Long.toBinaryString(wall7)).replace(' ', '0'));
        
            System.out.println(53 + ": " + String.format("%60s", Long.toBinaryString(wall6)).replace(' ', '0'));
        
            System.out.println(54 + ": " + String.format("%60s", Long.toBinaryString(wall5)).replace(' ', '0'));
        
            System.out.println(55 + ": " + String.format("%60s", Long.toBinaryString(wall4)).replace(' ', '0'));
        
            System.out.println(56 + ": " + String.format("%60s", Long.toBinaryString(wall3)).replace(' ', '0'));
        
            System.out.println(57 + ": " + String.format("%60s", Long.toBinaryString(wall2)).replace(' ', '0'));
        
            System.out.println(58 + ": " + String.format("%60s", Long.toBinaryString(wall1)).replace(' ', '0'));
        
            System.out.println(59 + ": " + String.format("%60s", Long.toBinaryString(wall0)).replace(' ', '0'));
        
    }


    // Consider computing something similar for baby
    
    public static void countAdjacentDirt() throws GameActionException {
            dirtCount60 = 0;
                        dirtCount60 += passability70;
                        dirtCount60 += passability59;
                        dirtCount60 += passability48;
                        dirtCount60 += passability71;
                        dirtCount60 += passability60;
                        dirtCount60 += passability49;
                        dirtCount60 += passability72;
                        dirtCount60 += passability61;
                        dirtCount60 += passability50;
            if(dirtCount60 > 0) rc.setIndicatorDot(loc60, Math.min(dirtCount60*40, 255),0,0);
            dirtCount49 = 0;
                        dirtCount49 += passability59;
                        dirtCount49 += passability48;
                        dirtCount49 += passability37;
                        dirtCount49 += passability60;
                        dirtCount49 += passability49;
                        dirtCount49 += passability38;
                        dirtCount49 += passability61;
                        dirtCount49 += passability50;
                        dirtCount49 += passability39;
            if(dirtCount49 > 0) rc.setIndicatorDot(loc49, Math.min(dirtCount49*40, 255),0,0);
            dirtCount59 = 0;
                        dirtCount59 += passability69;
                        dirtCount59 += passability58;
                        dirtCount59 += passability47;
                        dirtCount59 += passability70;
                        dirtCount59 += passability59;
                        dirtCount59 += passability48;
                        dirtCount59 += passability71;
                        dirtCount59 += passability60;
                        dirtCount59 += passability49;
            if(dirtCount59 > 0) rc.setIndicatorDot(loc59, Math.min(dirtCount59*40, 255),0,0);
            dirtCount61 = 0;
                        dirtCount61 += passability71;
                        dirtCount61 += passability60;
                        dirtCount61 += passability49;
                        dirtCount61 += passability72;
                        dirtCount61 += passability61;
                        dirtCount61 += passability50;
                        dirtCount61 += passability73;
                        dirtCount61 += passability62;
                        dirtCount61 += passability51;
            if(dirtCount61 > 0) rc.setIndicatorDot(loc61, Math.min(dirtCount61*40, 255),0,0);
            dirtCount71 = 0;
                        dirtCount71 += passability81;
                        dirtCount71 += passability70;
                        dirtCount71 += passability59;
                        dirtCount71 += passability82;
                        dirtCount71 += passability71;
                        dirtCount71 += passability60;
                        dirtCount71 += passability83;
                        dirtCount71 += passability72;
                        dirtCount71 += passability61;
            if(dirtCount71 > 0) rc.setIndicatorDot(loc71, Math.min(dirtCount71*40, 255),0,0);
            dirtCount48 = 0;
                        dirtCount48 += passability58;
                        dirtCount48 += passability47;
                        dirtCount48 += passability36;
                        dirtCount48 += passability59;
                        dirtCount48 += passability48;
                        dirtCount48 += passability37;
                        dirtCount48 += passability60;
                        dirtCount48 += passability49;
                        dirtCount48 += passability38;
            if(dirtCount48 > 0) rc.setIndicatorDot(loc48, Math.min(dirtCount48*40, 255),0,0);
            dirtCount50 = 0;
                        dirtCount50 += passability60;
                        dirtCount50 += passability49;
                        dirtCount50 += passability38;
                        dirtCount50 += passability61;
                        dirtCount50 += passability50;
                        dirtCount50 += passability39;
                        dirtCount50 += passability62;
                        dirtCount50 += passability51;
                        dirtCount50 += passability40;
            if(dirtCount50 > 0) rc.setIndicatorDot(loc50, Math.min(dirtCount50*40, 255),0,0);
            dirtCount70 = 0;
                        dirtCount70 += passability80;
                        dirtCount70 += passability69;
                        dirtCount70 += passability58;
                        dirtCount70 += passability81;
                        dirtCount70 += passability70;
                        dirtCount70 += passability59;
                        dirtCount70 += passability82;
                        dirtCount70 += passability71;
                        dirtCount70 += passability60;
            if(dirtCount70 > 0) rc.setIndicatorDot(loc70, Math.min(dirtCount70*40, 255),0,0);
            dirtCount72 = 0;
                        dirtCount72 += passability82;
                        dirtCount72 += passability71;
                        dirtCount72 += passability60;
                        dirtCount72 += passability83;
                        dirtCount72 += passability72;
                        dirtCount72 += passability61;
                        dirtCount72 += passability84;
                        dirtCount72 += passability73;
                        dirtCount72 += passability62;
            if(dirtCount72 > 0) rc.setIndicatorDot(loc72, Math.min(dirtCount72*40, 255),0,0);
            dirtCount38 = 0;
                        dirtCount38 += passability48;
                        dirtCount38 += passability37;
                        dirtCount38 += passability26;
                        dirtCount38 += passability49;
                        dirtCount38 += passability38;
                        dirtCount38 += passability27;
                        dirtCount38 += passability50;
                        dirtCount38 += passability39;
                        dirtCount38 += passability28;
            if(dirtCount38 > 0) rc.setIndicatorDot(loc38, Math.min(dirtCount38*40, 255),0,0);
            dirtCount58 = 0;
                        dirtCount58 += passability68;
                        dirtCount58 += passability57;
                        dirtCount58 += passability46;
                        dirtCount58 += passability69;
                        dirtCount58 += passability58;
                        dirtCount58 += passability47;
                        dirtCount58 += passability70;
                        dirtCount58 += passability59;
                        dirtCount58 += passability48;
            if(dirtCount58 > 0) rc.setIndicatorDot(loc58, Math.min(dirtCount58*40, 255),0,0);
            dirtCount62 = 0;
                        dirtCount62 += passability72;
                        dirtCount62 += passability61;
                        dirtCount62 += passability50;
                        dirtCount62 += passability73;
                        dirtCount62 += passability62;
                        dirtCount62 += passability51;
                        dirtCount62 += passability74;
                        dirtCount62 += passability63;
                        dirtCount62 += passability52;
            if(dirtCount62 > 0) rc.setIndicatorDot(loc62, Math.min(dirtCount62*40, 255),0,0);
            dirtCount82 = 0;
                        dirtCount82 += passability92;
                        dirtCount82 += passability81;
                        dirtCount82 += passability70;
                        dirtCount82 += passability93;
                        dirtCount82 += passability82;
                        dirtCount82 += passability71;
                        dirtCount82 += passability94;
                        dirtCount82 += passability83;
                        dirtCount82 += passability72;
            if(dirtCount82 > 0) rc.setIndicatorDot(loc82, Math.min(dirtCount82*40, 255),0,0);
            dirtCount37 = 0;
                        dirtCount37 += passability47;
                        dirtCount37 += passability36;
                        dirtCount37 += passability25;
                        dirtCount37 += passability48;
                        dirtCount37 += passability37;
                        dirtCount37 += passability26;
                        dirtCount37 += passability49;
                        dirtCount37 += passability38;
                        dirtCount37 += passability27;
            if(dirtCount37 > 0) rc.setIndicatorDot(loc37, Math.min(dirtCount37*40, 255),0,0);
            dirtCount39 = 0;
                        dirtCount39 += passability49;
                        dirtCount39 += passability38;
                        dirtCount39 += passability27;
                        dirtCount39 += passability50;
                        dirtCount39 += passability39;
                        dirtCount39 += passability28;
                        dirtCount39 += passability51;
                        dirtCount39 += passability40;
                        dirtCount39 += passability29;
            if(dirtCount39 > 0) rc.setIndicatorDot(loc39, Math.min(dirtCount39*40, 255),0,0);
            dirtCount47 = 0;
                        dirtCount47 += passability57;
                        dirtCount47 += passability46;
                        dirtCount47 += passability35;
                        dirtCount47 += passability58;
                        dirtCount47 += passability47;
                        dirtCount47 += passability36;
                        dirtCount47 += passability59;
                        dirtCount47 += passability48;
                        dirtCount47 += passability37;
            if(dirtCount47 > 0) rc.setIndicatorDot(loc47, Math.min(dirtCount47*40, 255),0,0);
            dirtCount51 = 0;
                        dirtCount51 += passability61;
                        dirtCount51 += passability50;
                        dirtCount51 += passability39;
                        dirtCount51 += passability62;
                        dirtCount51 += passability51;
                        dirtCount51 += passability40;
                        dirtCount51 += passability63;
                        dirtCount51 += passability52;
                        dirtCount51 += passability41;
            if(dirtCount51 > 0) rc.setIndicatorDot(loc51, Math.min(dirtCount51*40, 255),0,0);
            dirtCount69 = 0;
                        dirtCount69 += passability79;
                        dirtCount69 += passability68;
                        dirtCount69 += passability57;
                        dirtCount69 += passability80;
                        dirtCount69 += passability69;
                        dirtCount69 += passability58;
                        dirtCount69 += passability81;
                        dirtCount69 += passability70;
                        dirtCount69 += passability59;
            if(dirtCount69 > 0) rc.setIndicatorDot(loc69, Math.min(dirtCount69*40, 255),0,0);
            dirtCount73 = 0;
                        dirtCount73 += passability83;
                        dirtCount73 += passability72;
                        dirtCount73 += passability61;
                        dirtCount73 += passability84;
                        dirtCount73 += passability73;
                        dirtCount73 += passability62;
                        dirtCount73 += passability85;
                        dirtCount73 += passability74;
                        dirtCount73 += passability63;
            if(dirtCount73 > 0) rc.setIndicatorDot(loc73, Math.min(dirtCount73*40, 255),0,0);
            dirtCount81 = 0;
                        dirtCount81 += passability91;
                        dirtCount81 += passability80;
                        dirtCount81 += passability69;
                        dirtCount81 += passability92;
                        dirtCount81 += passability81;
                        dirtCount81 += passability70;
                        dirtCount81 += passability93;
                        dirtCount81 += passability82;
                        dirtCount81 += passability71;
            if(dirtCount81 > 0) rc.setIndicatorDot(loc81, Math.min(dirtCount81*40, 255),0,0);
            dirtCount83 = 0;
                        dirtCount83 += passability93;
                        dirtCount83 += passability82;
                        dirtCount83 += passability71;
                        dirtCount83 += passability94;
                        dirtCount83 += passability83;
                        dirtCount83 += passability72;
                        dirtCount83 += passability95;
                        dirtCount83 += passability84;
                        dirtCount83 += passability73;
            if(dirtCount83 > 0) rc.setIndicatorDot(loc83, Math.min(dirtCount83*40, 255),0,0);
            dirtCount36 = 0;
                        dirtCount36 += passability46;
                        dirtCount36 += passability35;
                        dirtCount36 += passability24;
                        dirtCount36 += passability47;
                        dirtCount36 += passability36;
                        dirtCount36 += passability25;
                        dirtCount36 += passability48;
                        dirtCount36 += passability37;
                        dirtCount36 += passability26;
            if(dirtCount36 > 0) rc.setIndicatorDot(loc36, Math.min(dirtCount36*40, 255),0,0);
            dirtCount40 = 0;
                        dirtCount40 += passability50;
                        dirtCount40 += passability39;
                        dirtCount40 += passability28;
                        dirtCount40 += passability51;
                        dirtCount40 += passability40;
                        dirtCount40 += passability29;
                        dirtCount40 += passability52;
                        dirtCount40 += passability41;
                        dirtCount40 += passability30;
            if(dirtCount40 > 0) rc.setIndicatorDot(loc40, Math.min(dirtCount40*40, 255),0,0);
            dirtCount80 = 0;
                        dirtCount80 += passability90;
                        dirtCount80 += passability79;
                        dirtCount80 += passability68;
                        dirtCount80 += passability91;
                        dirtCount80 += passability80;
                        dirtCount80 += passability69;
                        dirtCount80 += passability92;
                        dirtCount80 += passability81;
                        dirtCount80 += passability70;
            if(dirtCount80 > 0) rc.setIndicatorDot(loc80, Math.min(dirtCount80*40, 255),0,0);
            dirtCount84 = 0;
                        dirtCount84 += passability94;
                        dirtCount84 += passability83;
                        dirtCount84 += passability72;
                        dirtCount84 += passability95;
                        dirtCount84 += passability84;
                        dirtCount84 += passability73;
                        dirtCount84 += passability96;
                        dirtCount84 += passability85;
                        dirtCount84 += passability74;
            if(dirtCount84 > 0) rc.setIndicatorDot(loc84, Math.min(dirtCount84*40, 255),0,0);
            dirtCount27 = 0;
                        dirtCount27 += passability37;
                        dirtCount27 += passability26;
                        dirtCount27 += passability15;
                        dirtCount27 += passability38;
                        dirtCount27 += passability27;
                        dirtCount27 += passability16;
                        dirtCount27 += passability39;
                        dirtCount27 += passability28;
                        dirtCount27 += passability17;
            if(dirtCount27 > 0) rc.setIndicatorDot(loc27, Math.min(dirtCount27*40, 255),0,0);
            dirtCount57 = 0;
                        dirtCount57 += passability67;
                        dirtCount57 += passability56;
                        dirtCount57 += passability45;
                        dirtCount57 += passability68;
                        dirtCount57 += passability57;
                        dirtCount57 += passability46;
                        dirtCount57 += passability69;
                        dirtCount57 += passability58;
                        dirtCount57 += passability47;
            if(dirtCount57 > 0) rc.setIndicatorDot(loc57, Math.min(dirtCount57*40, 255),0,0);
            dirtCount63 = 0;
                        dirtCount63 += passability73;
                        dirtCount63 += passability62;
                        dirtCount63 += passability51;
                        dirtCount63 += passability74;
                        dirtCount63 += passability63;
                        dirtCount63 += passability52;
                        dirtCount63 += passability75;
                        dirtCount63 += passability64;
                        dirtCount63 += passability53;
            if(dirtCount63 > 0) rc.setIndicatorDot(loc63, Math.min(dirtCount63*40, 255),0,0);
            dirtCount93 = 0;
                        dirtCount93 += passability103;
                        dirtCount93 += passability92;
                        dirtCount93 += passability81;
                        dirtCount93 += passability104;
                        dirtCount93 += passability93;
                        dirtCount93 += passability82;
                        dirtCount93 += passability105;
                        dirtCount93 += passability94;
                        dirtCount93 += passability83;
            if(dirtCount93 > 0) rc.setIndicatorDot(loc93, Math.min(dirtCount93*40, 255),0,0);
            dirtCount26 = 0;
                        dirtCount26 += passability36;
                        dirtCount26 += passability25;
                        dirtCount26 += passability14;
                        dirtCount26 += passability37;
                        dirtCount26 += passability26;
                        dirtCount26 += passability15;
                        dirtCount26 += passability38;
                        dirtCount26 += passability27;
                        dirtCount26 += passability16;
            if(dirtCount26 > 0) rc.setIndicatorDot(loc26, Math.min(dirtCount26*40, 255),0,0);
            dirtCount28 = 0;
                        dirtCount28 += passability38;
                        dirtCount28 += passability27;
                        dirtCount28 += passability16;
                        dirtCount28 += passability39;
                        dirtCount28 += passability28;
                        dirtCount28 += passability17;
                        dirtCount28 += passability40;
                        dirtCount28 += passability29;
                        dirtCount28 += passability18;
            if(dirtCount28 > 0) rc.setIndicatorDot(loc28, Math.min(dirtCount28*40, 255),0,0);
            dirtCount46 = 0;
                        dirtCount46 += passability56;
                        dirtCount46 += passability45;
                        dirtCount46 += passability34;
                        dirtCount46 += passability57;
                        dirtCount46 += passability46;
                        dirtCount46 += passability35;
                        dirtCount46 += passability58;
                        dirtCount46 += passability47;
                        dirtCount46 += passability36;
            if(dirtCount46 > 0) rc.setIndicatorDot(loc46, Math.min(dirtCount46*40, 255),0,0);
            dirtCount52 = 0;
                        dirtCount52 += passability62;
                        dirtCount52 += passability51;
                        dirtCount52 += passability40;
                        dirtCount52 += passability63;
                        dirtCount52 += passability52;
                        dirtCount52 += passability41;
                        dirtCount52 += passability64;
                        dirtCount52 += passability53;
                        dirtCount52 += passability42;
            if(dirtCount52 > 0) rc.setIndicatorDot(loc52, Math.min(dirtCount52*40, 255),0,0);
            dirtCount68 = 0;
                        dirtCount68 += passability78;
                        dirtCount68 += passability67;
                        dirtCount68 += passability56;
                        dirtCount68 += passability79;
                        dirtCount68 += passability68;
                        dirtCount68 += passability57;
                        dirtCount68 += passability80;
                        dirtCount68 += passability69;
                        dirtCount68 += passability58;
            if(dirtCount68 > 0) rc.setIndicatorDot(loc68, Math.min(dirtCount68*40, 255),0,0);
            dirtCount74 = 0;
                        dirtCount74 += passability84;
                        dirtCount74 += passability73;
                        dirtCount74 += passability62;
                        dirtCount74 += passability85;
                        dirtCount74 += passability74;
                        dirtCount74 += passability63;
                        dirtCount74 += passability86;
                        dirtCount74 += passability75;
                        dirtCount74 += passability64;
            if(dirtCount74 > 0) rc.setIndicatorDot(loc74, Math.min(dirtCount74*40, 255),0,0);
            dirtCount92 = 0;
                        dirtCount92 += passability102;
                        dirtCount92 += passability91;
                        dirtCount92 += passability80;
                        dirtCount92 += passability103;
                        dirtCount92 += passability92;
                        dirtCount92 += passability81;
                        dirtCount92 += passability104;
                        dirtCount92 += passability93;
                        dirtCount92 += passability82;
            if(dirtCount92 > 0) rc.setIndicatorDot(loc92, Math.min(dirtCount92*40, 255),0,0);
            dirtCount94 = 0;
                        dirtCount94 += passability104;
                        dirtCount94 += passability93;
                        dirtCount94 += passability82;
                        dirtCount94 += passability105;
                        dirtCount94 += passability94;
                        dirtCount94 += passability83;
                        dirtCount94 += passability106;
                        dirtCount94 += passability95;
                        dirtCount94 += passability84;
            if(dirtCount94 > 0) rc.setIndicatorDot(loc94, Math.min(dirtCount94*40, 255),0,0);
            dirtCount25 = 0;
                        dirtCount25 += passability35;
                        dirtCount25 += passability24;
                        dirtCount25 += passability13;
                        dirtCount25 += passability36;
                        dirtCount25 += passability25;
                        dirtCount25 += passability14;
                        dirtCount25 += passability37;
                        dirtCount25 += passability26;
                        dirtCount25 += passability15;
            if(dirtCount25 > 0) rc.setIndicatorDot(loc25, Math.min(dirtCount25*40, 255),0,0);
            dirtCount29 = 0;
                        dirtCount29 += passability39;
                        dirtCount29 += passability28;
                        dirtCount29 += passability17;
                        dirtCount29 += passability40;
                        dirtCount29 += passability29;
                        dirtCount29 += passability18;
                        dirtCount29 += passability41;
                        dirtCount29 += passability30;
                        dirtCount29 += passability19;
            if(dirtCount29 > 0) rc.setIndicatorDot(loc29, Math.min(dirtCount29*40, 255),0,0);
            dirtCount35 = 0;
                        dirtCount35 += passability45;
                        dirtCount35 += passability34;
                        dirtCount35 += passability23;
                        dirtCount35 += passability46;
                        dirtCount35 += passability35;
                        dirtCount35 += passability24;
                        dirtCount35 += passability47;
                        dirtCount35 += passability36;
                        dirtCount35 += passability25;
            if(dirtCount35 > 0) rc.setIndicatorDot(loc35, Math.min(dirtCount35*40, 255),0,0);
            dirtCount41 = 0;
                        dirtCount41 += passability51;
                        dirtCount41 += passability40;
                        dirtCount41 += passability29;
                        dirtCount41 += passability52;
                        dirtCount41 += passability41;
                        dirtCount41 += passability30;
                        dirtCount41 += passability53;
                        dirtCount41 += passability42;
                        dirtCount41 += passability31;
            if(dirtCount41 > 0) rc.setIndicatorDot(loc41, Math.min(dirtCount41*40, 255),0,0);
            dirtCount79 = 0;
                        dirtCount79 += passability89;
                        dirtCount79 += passability78;
                        dirtCount79 += passability67;
                        dirtCount79 += passability90;
                        dirtCount79 += passability79;
                        dirtCount79 += passability68;
                        dirtCount79 += passability91;
                        dirtCount79 += passability80;
                        dirtCount79 += passability69;
            if(dirtCount79 > 0) rc.setIndicatorDot(loc79, Math.min(dirtCount79*40, 255),0,0);
            dirtCount85 = 0;
                        dirtCount85 += passability95;
                        dirtCount85 += passability84;
                        dirtCount85 += passability73;
                        dirtCount85 += passability96;
                        dirtCount85 += passability85;
                        dirtCount85 += passability74;
                        dirtCount85 += passability97;
                        dirtCount85 += passability86;
                        dirtCount85 += passability75;
            if(dirtCount85 > 0) rc.setIndicatorDot(loc85, Math.min(dirtCount85*40, 255),0,0);
            dirtCount91 = 0;
                        dirtCount91 += passability101;
                        dirtCount91 += passability90;
                        dirtCount91 += passability79;
                        dirtCount91 += passability102;
                        dirtCount91 += passability91;
                        dirtCount91 += passability80;
                        dirtCount91 += passability103;
                        dirtCount91 += passability92;
                        dirtCount91 += passability81;
            if(dirtCount91 > 0) rc.setIndicatorDot(loc91, Math.min(dirtCount91*40, 255),0,0);
            dirtCount95 = 0;
                        dirtCount95 += passability105;
                        dirtCount95 += passability94;
                        dirtCount95 += passability83;
                        dirtCount95 += passability106;
                        dirtCount95 += passability95;
                        dirtCount95 += passability84;
                        dirtCount95 += passability107;
                        dirtCount95 += passability96;
                        dirtCount95 += passability85;
            if(dirtCount95 > 0) rc.setIndicatorDot(loc95, Math.min(dirtCount95*40, 255),0,0);
            dirtCount16 = 0;
                        dirtCount16 += passability26;
                        dirtCount16 += passability15;
                        dirtCount16 += passability27;
                        dirtCount16 += passability16;
                        dirtCount16 += passability5;
                        dirtCount16 += passability28;
                        dirtCount16 += passability17;
            if(dirtCount16 > 0) rc.setIndicatorDot(loc16, Math.min(dirtCount16*40, 255),0,0);
            dirtCount56 = 0;
                        dirtCount56 += passability55;
                        dirtCount56 += passability67;
                        dirtCount56 += passability56;
                        dirtCount56 += passability45;
                        dirtCount56 += passability68;
                        dirtCount56 += passability57;
                        dirtCount56 += passability46;
            if(dirtCount56 > 0) rc.setIndicatorDot(loc56, Math.min(dirtCount56*40, 255),0,0);
            dirtCount64 = 0;
                        dirtCount64 += passability74;
                        dirtCount64 += passability63;
                        dirtCount64 += passability52;
                        dirtCount64 += passability75;
                        dirtCount64 += passability64;
                        dirtCount64 += passability53;
                        dirtCount64 += passability65;
            if(dirtCount64 > 0) rc.setIndicatorDot(loc64, Math.min(dirtCount64*40, 255),0,0);
            dirtCount104 = 0;
                        dirtCount104 += passability103;
                        dirtCount104 += passability92;
                        dirtCount104 += passability115;
                        dirtCount104 += passability104;
                        dirtCount104 += passability93;
                        dirtCount104 += passability105;
                        dirtCount104 += passability94;
            if(dirtCount104 > 0) rc.setIndicatorDot(loc104, Math.min(dirtCount104*40, 255),0,0);
            dirtCount15 = 0;
                        dirtCount15 += passability25;
                        dirtCount15 += passability14;
                        dirtCount15 += passability26;
                        dirtCount15 += passability15;
                        dirtCount15 += passability27;
                        dirtCount15 += passability16;
                        dirtCount15 += passability5;
            if(dirtCount15 > 0) rc.setIndicatorDot(loc15, Math.min(dirtCount15*40, 255),0,0);
            dirtCount17 = 0;
                        dirtCount17 += passability27;
                        dirtCount17 += passability16;
                        dirtCount17 += passability5;
                        dirtCount17 += passability28;
                        dirtCount17 += passability17;
                        dirtCount17 += passability29;
                        dirtCount17 += passability18;
            if(dirtCount17 > 0) rc.setIndicatorDot(loc17, Math.min(dirtCount17*40, 255),0,0);
            dirtCount45 = 0;
                        dirtCount45 += passability55;
                        dirtCount45 += passability56;
                        dirtCount45 += passability45;
                        dirtCount45 += passability34;
                        dirtCount45 += passability57;
                        dirtCount45 += passability46;
                        dirtCount45 += passability35;
            if(dirtCount45 > 0) rc.setIndicatorDot(loc45, Math.min(dirtCount45*40, 255),0,0);
            dirtCount53 = 0;
                        dirtCount53 += passability63;
                        dirtCount53 += passability52;
                        dirtCount53 += passability41;
                        dirtCount53 += passability64;
                        dirtCount53 += passability53;
                        dirtCount53 += passability42;
                        dirtCount53 += passability65;
            if(dirtCount53 > 0) rc.setIndicatorDot(loc53, Math.min(dirtCount53*40, 255),0,0);
            dirtCount67 = 0;
                        dirtCount67 += passability55;
                        dirtCount67 += passability78;
                        dirtCount67 += passability67;
                        dirtCount67 += passability56;
                        dirtCount67 += passability79;
                        dirtCount67 += passability68;
                        dirtCount67 += passability57;
            if(dirtCount67 > 0) rc.setIndicatorDot(loc67, Math.min(dirtCount67*40, 255),0,0);
            dirtCount75 = 0;
                        dirtCount75 += passability85;
                        dirtCount75 += passability74;
                        dirtCount75 += passability63;
                        dirtCount75 += passability86;
                        dirtCount75 += passability75;
                        dirtCount75 += passability64;
                        dirtCount75 += passability65;
            if(dirtCount75 > 0) rc.setIndicatorDot(loc75, Math.min(dirtCount75*40, 255),0,0);
            dirtCount103 = 0;
                        dirtCount103 += passability102;
                        dirtCount103 += passability91;
                        dirtCount103 += passability103;
                        dirtCount103 += passability92;
                        dirtCount103 += passability115;
                        dirtCount103 += passability104;
                        dirtCount103 += passability93;
            if(dirtCount103 > 0) rc.setIndicatorDot(loc103, Math.min(dirtCount103*40, 255),0,0);
            dirtCount105 = 0;
                        dirtCount105 += passability115;
                        dirtCount105 += passability104;
                        dirtCount105 += passability93;
                        dirtCount105 += passability105;
                        dirtCount105 += passability94;
                        dirtCount105 += passability106;
                        dirtCount105 += passability95;
            if(dirtCount105 > 0) rc.setIndicatorDot(loc105, Math.min(dirtCount105*40, 255),0,0);
            dirtCount24 = 0;
                        dirtCount24 += passability34;
                        dirtCount24 += passability23;
                        dirtCount24 += passability35;
                        dirtCount24 += passability24;
                        dirtCount24 += passability13;
                        dirtCount24 += passability36;
                        dirtCount24 += passability25;
                        dirtCount24 += passability14;
            if(dirtCount24 > 0) rc.setIndicatorDot(loc24, Math.min(dirtCount24*40, 255),0,0);
            dirtCount30 = 0;
                        dirtCount30 += passability40;
                        dirtCount30 += passability29;
                        dirtCount30 += passability18;
                        dirtCount30 += passability41;
                        dirtCount30 += passability30;
                        dirtCount30 += passability19;
                        dirtCount30 += passability42;
                        dirtCount30 += passability31;
            if(dirtCount30 > 0) rc.setIndicatorDot(loc30, Math.min(dirtCount30*40, 255),0,0);
            dirtCount90 = 0;
                        dirtCount90 += passability89;
                        dirtCount90 += passability78;
                        dirtCount90 += passability101;
                        dirtCount90 += passability90;
                        dirtCount90 += passability79;
                        dirtCount90 += passability102;
                        dirtCount90 += passability91;
                        dirtCount90 += passability80;
            if(dirtCount90 > 0) rc.setIndicatorDot(loc90, Math.min(dirtCount90*40, 255),0,0);
            dirtCount96 = 0;
                        dirtCount96 += passability106;
                        dirtCount96 += passability95;
                        dirtCount96 += passability84;
                        dirtCount96 += passability107;
                        dirtCount96 += passability96;
                        dirtCount96 += passability85;
                        dirtCount96 += passability97;
                        dirtCount96 += passability86;
            if(dirtCount96 > 0) rc.setIndicatorDot(loc96, Math.min(dirtCount96*40, 255),0,0);
            dirtCount14 = 0;
                        dirtCount14 += passability24;
                        dirtCount14 += passability13;
                        dirtCount14 += passability25;
                        dirtCount14 += passability14;
                        dirtCount14 += passability26;
                        dirtCount14 += passability15;
            if(dirtCount14 > 0) rc.setIndicatorDot(loc14, Math.min(dirtCount14*40, 255),0,0);
            dirtCount18 = 0;
                        dirtCount18 += passability28;
                        dirtCount18 += passability17;
                        dirtCount18 += passability29;
                        dirtCount18 += passability18;
                        dirtCount18 += passability30;
                        dirtCount18 += passability19;
            if(dirtCount18 > 0) rc.setIndicatorDot(loc18, Math.min(dirtCount18*40, 255),0,0);
            dirtCount34 = 0;
                        dirtCount34 += passability45;
                        dirtCount34 += passability34;
                        dirtCount34 += passability23;
                        dirtCount34 += passability46;
                        dirtCount34 += passability35;
                        dirtCount34 += passability24;
            if(dirtCount34 > 0) rc.setIndicatorDot(loc34, Math.min(dirtCount34*40, 255),0,0);
            dirtCount42 = 0;
                        dirtCount42 += passability52;
                        dirtCount42 += passability41;
                        dirtCount42 += passability30;
                        dirtCount42 += passability53;
                        dirtCount42 += passability42;
                        dirtCount42 += passability31;
            if(dirtCount42 > 0) rc.setIndicatorDot(loc42, Math.min(dirtCount42*40, 255),0,0);
            dirtCount78 = 0;
                        dirtCount78 += passability89;
                        dirtCount78 += passability78;
                        dirtCount78 += passability67;
                        dirtCount78 += passability90;
                        dirtCount78 += passability79;
                        dirtCount78 += passability68;
            if(dirtCount78 > 0) rc.setIndicatorDot(loc78, Math.min(dirtCount78*40, 255),0,0);
            dirtCount86 = 0;
                        dirtCount86 += passability96;
                        dirtCount86 += passability85;
                        dirtCount86 += passability74;
                        dirtCount86 += passability97;
                        dirtCount86 += passability86;
                        dirtCount86 += passability75;
            if(dirtCount86 > 0) rc.setIndicatorDot(loc86, Math.min(dirtCount86*40, 255),0,0);
            dirtCount102 = 0;
                        dirtCount102 += passability101;
                        dirtCount102 += passability90;
                        dirtCount102 += passability102;
                        dirtCount102 += passability91;
                        dirtCount102 += passability103;
                        dirtCount102 += passability92;
            if(dirtCount102 > 0) rc.setIndicatorDot(loc102, Math.min(dirtCount102*40, 255),0,0);
            dirtCount106 = 0;
                        dirtCount106 += passability105;
                        dirtCount106 += passability94;
                        dirtCount106 += passability106;
                        dirtCount106 += passability95;
                        dirtCount106 += passability107;
                        dirtCount106 += passability96;
            if(dirtCount106 > 0) rc.setIndicatorDot(loc106, Math.min(dirtCount106*40, 255),0,0);
            dirtCount5 = 0;
                        dirtCount5 += passability15;
                        dirtCount5 += passability16;
                        dirtCount5 += passability5;
                        dirtCount5 += passability17;
            if(dirtCount5 > 0) rc.setIndicatorDot(loc5, Math.min(dirtCount5*40, 255),0,0);
            dirtCount13 = 0;
                        dirtCount13 += passability23;
                        dirtCount13 += passability24;
                        dirtCount13 += passability13;
                        dirtCount13 += passability25;
                        dirtCount13 += passability14;
            if(dirtCount13 > 0) rc.setIndicatorDot(loc13, Math.min(dirtCount13*40, 255),0,0);
            dirtCount19 = 0;
                        dirtCount19 += passability29;
                        dirtCount19 += passability18;
                        dirtCount19 += passability30;
                        dirtCount19 += passability19;
                        dirtCount19 += passability31;
            if(dirtCount19 > 0) rc.setIndicatorDot(loc19, Math.min(dirtCount19*40, 255),0,0);
            dirtCount23 = 0;
                        dirtCount23 += passability34;
                        dirtCount23 += passability23;
                        dirtCount23 += passability35;
                        dirtCount23 += passability24;
                        dirtCount23 += passability13;
            if(dirtCount23 > 0) rc.setIndicatorDot(loc23, Math.min(dirtCount23*40, 255),0,0);
            dirtCount31 = 0;
                        dirtCount31 += passability41;
                        dirtCount31 += passability30;
                        dirtCount31 += passability19;
                        dirtCount31 += passability42;
                        dirtCount31 += passability31;
            if(dirtCount31 > 0) rc.setIndicatorDot(loc31, Math.min(dirtCount31*40, 255),0,0);
            dirtCount55 = 0;
                        dirtCount55 += passability55;
                        dirtCount55 += passability67;
                        dirtCount55 += passability56;
                        dirtCount55 += passability45;
            if(dirtCount55 > 0) rc.setIndicatorDot(loc55, Math.min(dirtCount55*40, 255),0,0);
            dirtCount65 = 0;
                        dirtCount65 += passability75;
                        dirtCount65 += passability64;
                        dirtCount65 += passability53;
                        dirtCount65 += passability65;
            if(dirtCount65 > 0) rc.setIndicatorDot(loc65, Math.min(dirtCount65*40, 255),0,0);
            dirtCount89 = 0;
                        dirtCount89 += passability89;
                        dirtCount89 += passability78;
                        dirtCount89 += passability101;
                        dirtCount89 += passability90;
                        dirtCount89 += passability79;
            if(dirtCount89 > 0) rc.setIndicatorDot(loc89, Math.min(dirtCount89*40, 255),0,0);
            dirtCount97 = 0;
                        dirtCount97 += passability107;
                        dirtCount97 += passability96;
                        dirtCount97 += passability85;
                        dirtCount97 += passability97;
                        dirtCount97 += passability86;
            if(dirtCount97 > 0) rc.setIndicatorDot(loc97, Math.min(dirtCount97*40, 255),0,0);
            dirtCount101 = 0;
                        dirtCount101 += passability89;
                        dirtCount101 += passability101;
                        dirtCount101 += passability90;
                        dirtCount101 += passability102;
                        dirtCount101 += passability91;
            if(dirtCount101 > 0) rc.setIndicatorDot(loc101, Math.min(dirtCount101*40, 255),0,0);
            dirtCount107 = 0;
                        dirtCount107 += passability106;
                        dirtCount107 += passability95;
                        dirtCount107 += passability107;
                        dirtCount107 += passability96;
                        dirtCount107 += passability97;
            if(dirtCount107 > 0) rc.setIndicatorDot(loc107, Math.min(dirtCount107*40, 255),0,0);
            dirtCount115 = 0;
                        dirtCount115 += passability103;
                        dirtCount115 += passability115;
                        dirtCount115 += passability104;
                        dirtCount115 += passability105;
            if(dirtCount115 > 0) rc.setIndicatorDot(loc115, Math.min(dirtCount115*40, 255),0,0);
    }
    


    public static void computeDists() throws GameActionException {
        
            
        loc60 = rc.getLocation().translate(0, 0);
        if (rc.onTheMap(loc60)) {
            map60 = rc.senseMapInfo(loc60);
            if(map60.isWall()) {
                passability60 = 9999;
                localWall5 |= (1 << 5);
            } else if(map60.isDirt()) passability60 = 1;
            else passability60 = 0;
        } else {
            map60 = null;
        }
        
            
            
        loc49 = rc.getLocation().translate(0, 1);
        if (rc.onTheMap(loc49)) {
            map49 = rc.senseMapInfo(loc49);
            if(map49.isWall()) {
                passability49 = 9999;
                localWall4 |= (1 << 5);
            } else if(map49.isDirt()) passability49 = 1;
            else passability49 = 0;
        } else {
            map49 = null;
        }
        
            
            
        loc59 = rc.getLocation().translate(-1, 0);
        if (rc.onTheMap(loc59)) {
            map59 = rc.senseMapInfo(loc59);
            if(map59.isWall()) {
                passability59 = 9999;
                localWall5 |= (1 << 6);
            } else if(map59.isDirt()) passability59 = 1;
            else passability59 = 0;
        } else {
            map59 = null;
        }
        
            
            
        loc61 = rc.getLocation().translate(1, 0);
        if (rc.onTheMap(loc61)) {
            map61 = rc.senseMapInfo(loc61);
            if(map61.isWall()) {
                passability61 = 9999;
                localWall5 |= (1 << 4);
            } else if(map61.isDirt()) passability61 = 1;
            else passability61 = 0;
        } else {
            map61 = null;
        }
        
            
            
        loc71 = rc.getLocation().translate(0, -1);
        if (rc.onTheMap(loc71)) {
            map71 = rc.senseMapInfo(loc71);
            if(map71.isWall()) {
                passability71 = 9999;
                localWall6 |= (1 << 5);
            } else if(map71.isDirt()) passability71 = 1;
            else passability71 = 0;
        } else {
            map71 = null;
        }
        
            
            
        loc48 = rc.getLocation().translate(-1, 1);
        if (rc.onTheMap(loc48)) {
            map48 = rc.senseMapInfo(loc48);
            if(map48.isWall()) {
                passability48 = 9999;
                localWall4 |= (1 << 6);
            } else if(map48.isDirt()) passability48 = 1;
            else passability48 = 0;
        } else {
            map48 = null;
        }
        
            
            
        loc50 = rc.getLocation().translate(1, 1);
        if (rc.onTheMap(loc50)) {
            map50 = rc.senseMapInfo(loc50);
            if(map50.isWall()) {
                passability50 = 9999;
                localWall4 |= (1 << 4);
            } else if(map50.isDirt()) passability50 = 1;
            else passability50 = 0;
        } else {
            map50 = null;
        }
        
            
            
        loc70 = rc.getLocation().translate(-1, -1);
        if (rc.onTheMap(loc70)) {
            map70 = rc.senseMapInfo(loc70);
            if(map70.isWall()) {
                passability70 = 9999;
                localWall6 |= (1 << 6);
            } else if(map70.isDirt()) passability70 = 1;
            else passability70 = 0;
        } else {
            map70 = null;
        }
        
            
            
        loc72 = rc.getLocation().translate(1, -1);
        if (rc.onTheMap(loc72)) {
            map72 = rc.senseMapInfo(loc72);
            if(map72.isWall()) {
                passability72 = 9999;
                localWall6 |= (1 << 4);
            } else if(map72.isDirt()) passability72 = 1;
            else passability72 = 0;
        } else {
            map72 = null;
        }
        
            
            
        loc38 = rc.getLocation().translate(0, 2);
        if (rc.onTheMap(loc38)) {
            map38 = rc.senseMapInfo(loc38);
            if(map38.isWall()) {
                passability38 = 9999;
                localWall3 |= (1 << 5);
            } else if(map38.isDirt()) passability38 = 1;
            else passability38 = 0;
        } else {
            map38 = null;
        }
        
            
            
        loc58 = rc.getLocation().translate(-2, 0);
        if (rc.onTheMap(loc58)) {
            map58 = rc.senseMapInfo(loc58);
            if(map58.isWall()) {
                passability58 = 9999;
                localWall5 |= (1 << 7);
            } else if(map58.isDirt()) passability58 = 1;
            else passability58 = 0;
        } else {
            map58 = null;
        }
        
            
            
        loc62 = rc.getLocation().translate(2, 0);
        if (rc.onTheMap(loc62)) {
            map62 = rc.senseMapInfo(loc62);
            if(map62.isWall()) {
                passability62 = 9999;
                localWall5 |= (1 << 3);
            } else if(map62.isDirt()) passability62 = 1;
            else passability62 = 0;
        } else {
            map62 = null;
        }
        
            
            
        loc82 = rc.getLocation().translate(0, -2);
        if (rc.onTheMap(loc82)) {
            map82 = rc.senseMapInfo(loc82);
            if(map82.isWall()) {
                passability82 = 9999;
                localWall7 |= (1 << 5);
            } else if(map82.isDirt()) passability82 = 1;
            else passability82 = 0;
        } else {
            map82 = null;
        }
        
            
            
        loc37 = rc.getLocation().translate(-1, 2);
        if (rc.onTheMap(loc37)) {
            map37 = rc.senseMapInfo(loc37);
            if(map37.isWall()) {
                passability37 = 9999;
                localWall3 |= (1 << 6);
            } else if(map37.isDirt()) passability37 = 1;
            else passability37 = 0;
        } else {
            map37 = null;
        }
        
            
            
        loc39 = rc.getLocation().translate(1, 2);
        if (rc.onTheMap(loc39)) {
            map39 = rc.senseMapInfo(loc39);
            if(map39.isWall()) {
                passability39 = 9999;
                localWall3 |= (1 << 4);
            } else if(map39.isDirt()) passability39 = 1;
            else passability39 = 0;
        } else {
            map39 = null;
        }
        
            
            
        loc47 = rc.getLocation().translate(-2, 1);
        if (rc.onTheMap(loc47)) {
            map47 = rc.senseMapInfo(loc47);
            if(map47.isWall()) {
                passability47 = 9999;
                localWall4 |= (1 << 7);
            } else if(map47.isDirt()) passability47 = 1;
            else passability47 = 0;
        } else {
            map47 = null;
        }
        
            
            
        loc51 = rc.getLocation().translate(2, 1);
        if (rc.onTheMap(loc51)) {
            map51 = rc.senseMapInfo(loc51);
            if(map51.isWall()) {
                passability51 = 9999;
                localWall4 |= (1 << 3);
            } else if(map51.isDirt()) passability51 = 1;
            else passability51 = 0;
        } else {
            map51 = null;
        }
        
            
            
        loc69 = rc.getLocation().translate(-2, -1);
        if (rc.onTheMap(loc69)) {
            map69 = rc.senseMapInfo(loc69);
            if(map69.isWall()) {
                passability69 = 9999;
                localWall6 |= (1 << 7);
            } else if(map69.isDirt()) passability69 = 1;
            else passability69 = 0;
        } else {
            map69 = null;
        }
        
            
            
        loc73 = rc.getLocation().translate(2, -1);
        if (rc.onTheMap(loc73)) {
            map73 = rc.senseMapInfo(loc73);
            if(map73.isWall()) {
                passability73 = 9999;
                localWall6 |= (1 << 3);
            } else if(map73.isDirt()) passability73 = 1;
            else passability73 = 0;
        } else {
            map73 = null;
        }
        
            
            
        loc81 = rc.getLocation().translate(-1, -2);
        if (rc.onTheMap(loc81)) {
            map81 = rc.senseMapInfo(loc81);
            if(map81.isWall()) {
                passability81 = 9999;
                localWall7 |= (1 << 6);
            } else if(map81.isDirt()) passability81 = 1;
            else passability81 = 0;
        } else {
            map81 = null;
        }
        
            
            
        loc83 = rc.getLocation().translate(1, -2);
        if (rc.onTheMap(loc83)) {
            map83 = rc.senseMapInfo(loc83);
            if(map83.isWall()) {
                passability83 = 9999;
                localWall7 |= (1 << 4);
            } else if(map83.isDirt()) passability83 = 1;
            else passability83 = 0;
        } else {
            map83 = null;
        }
        
            
            
        loc36 = rc.getLocation().translate(-2, 2);
        if (rc.onTheMap(loc36)) {
            map36 = rc.senseMapInfo(loc36);
            if(map36.isWall()) {
                passability36 = 9999;
                localWall3 |= (1 << 7);
            } else if(map36.isDirt()) passability36 = 1;
            else passability36 = 0;
        } else {
            map36 = null;
        }
        
            
            
        loc40 = rc.getLocation().translate(2, 2);
        if (rc.onTheMap(loc40)) {
            map40 = rc.senseMapInfo(loc40);
            if(map40.isWall()) {
                passability40 = 9999;
                localWall3 |= (1 << 3);
            } else if(map40.isDirt()) passability40 = 1;
            else passability40 = 0;
        } else {
            map40 = null;
        }
        
            
            
        loc80 = rc.getLocation().translate(-2, -2);
        if (rc.onTheMap(loc80)) {
            map80 = rc.senseMapInfo(loc80);
            if(map80.isWall()) {
                passability80 = 9999;
                localWall7 |= (1 << 7);
            } else if(map80.isDirt()) passability80 = 1;
            else passability80 = 0;
        } else {
            map80 = null;
        }
        
            
            
        loc84 = rc.getLocation().translate(2, -2);
        if (rc.onTheMap(loc84)) {
            map84 = rc.senseMapInfo(loc84);
            if(map84.isWall()) {
                passability84 = 9999;
                localWall7 |= (1 << 3);
            } else if(map84.isDirt()) passability84 = 1;
            else passability84 = 0;
        } else {
            map84 = null;
        }
        
            
            
        loc27 = rc.getLocation().translate(0, 3);
        if (rc.onTheMap(loc27)) {
            map27 = rc.senseMapInfo(loc27);
            if(map27.isWall()) {
                passability27 = 9999;
                localWall2 |= (1 << 5);
            } else if(map27.isDirt()) passability27 = 1;
            else passability27 = 0;
        } else {
            map27 = null;
        }
        
            
            
        loc57 = rc.getLocation().translate(-3, 0);
        if (rc.onTheMap(loc57)) {
            map57 = rc.senseMapInfo(loc57);
            if(map57.isWall()) {
                passability57 = 9999;
                localWall5 |= (1 << 8);
            } else if(map57.isDirt()) passability57 = 1;
            else passability57 = 0;
        } else {
            map57 = null;
        }
        
            
            
        loc63 = rc.getLocation().translate(3, 0);
        if (rc.onTheMap(loc63)) {
            map63 = rc.senseMapInfo(loc63);
            if(map63.isWall()) {
                passability63 = 9999;
                localWall5 |= (1 << 2);
            } else if(map63.isDirt()) passability63 = 1;
            else passability63 = 0;
        } else {
            map63 = null;
        }
        
            
            
        loc93 = rc.getLocation().translate(0, -3);
        if (rc.onTheMap(loc93)) {
            map93 = rc.senseMapInfo(loc93);
            if(map93.isWall()) {
                passability93 = 9999;
                localWall8 |= (1 << 5);
            } else if(map93.isDirt()) passability93 = 1;
            else passability93 = 0;
        } else {
            map93 = null;
        }
        
            
            
        loc26 = rc.getLocation().translate(-1, 3);
        if (rc.onTheMap(loc26)) {
            map26 = rc.senseMapInfo(loc26);
            if(map26.isWall()) {
                passability26 = 9999;
                localWall2 |= (1 << 6);
            } else if(map26.isDirt()) passability26 = 1;
            else passability26 = 0;
        } else {
            map26 = null;
        }
        
            
            
        loc28 = rc.getLocation().translate(1, 3);
        if (rc.onTheMap(loc28)) {
            map28 = rc.senseMapInfo(loc28);
            if(map28.isWall()) {
                passability28 = 9999;
                localWall2 |= (1 << 4);
            } else if(map28.isDirt()) passability28 = 1;
            else passability28 = 0;
        } else {
            map28 = null;
        }
        
            
            
        loc46 = rc.getLocation().translate(-3, 1);
        if (rc.onTheMap(loc46)) {
            map46 = rc.senseMapInfo(loc46);
            if(map46.isWall()) {
                passability46 = 9999;
                localWall4 |= (1 << 8);
            } else if(map46.isDirt()) passability46 = 1;
            else passability46 = 0;
        } else {
            map46 = null;
        }
        
            
            
        loc52 = rc.getLocation().translate(3, 1);
        if (rc.onTheMap(loc52)) {
            map52 = rc.senseMapInfo(loc52);
            if(map52.isWall()) {
                passability52 = 9999;
                localWall4 |= (1 << 2);
            } else if(map52.isDirt()) passability52 = 1;
            else passability52 = 0;
        } else {
            map52 = null;
        }
        
            
            
        loc68 = rc.getLocation().translate(-3, -1);
        if (rc.onTheMap(loc68)) {
            map68 = rc.senseMapInfo(loc68);
            if(map68.isWall()) {
                passability68 = 9999;
                localWall6 |= (1 << 8);
            } else if(map68.isDirt()) passability68 = 1;
            else passability68 = 0;
        } else {
            map68 = null;
        }
        
            
            
        loc74 = rc.getLocation().translate(3, -1);
        if (rc.onTheMap(loc74)) {
            map74 = rc.senseMapInfo(loc74);
            if(map74.isWall()) {
                passability74 = 9999;
                localWall6 |= (1 << 2);
            } else if(map74.isDirt()) passability74 = 1;
            else passability74 = 0;
        } else {
            map74 = null;
        }
        
            
            
        loc92 = rc.getLocation().translate(-1, -3);
        if (rc.onTheMap(loc92)) {
            map92 = rc.senseMapInfo(loc92);
            if(map92.isWall()) {
                passability92 = 9999;
                localWall8 |= (1 << 6);
            } else if(map92.isDirt()) passability92 = 1;
            else passability92 = 0;
        } else {
            map92 = null;
        }
        
            
            
        loc94 = rc.getLocation().translate(1, -3);
        if (rc.onTheMap(loc94)) {
            map94 = rc.senseMapInfo(loc94);
            if(map94.isWall()) {
                passability94 = 9999;
                localWall8 |= (1 << 4);
            } else if(map94.isDirt()) passability94 = 1;
            else passability94 = 0;
        } else {
            map94 = null;
        }
        
            
            
        loc25 = rc.getLocation().translate(-2, 3);
        if (rc.onTheMap(loc25)) {
            map25 = rc.senseMapInfo(loc25);
            if(map25.isWall()) {
                passability25 = 9999;
                localWall2 |= (1 << 7);
            } else if(map25.isDirt()) passability25 = 1;
            else passability25 = 0;
        } else {
            map25 = null;
        }
        
            
            
        loc29 = rc.getLocation().translate(2, 3);
        if (rc.onTheMap(loc29)) {
            map29 = rc.senseMapInfo(loc29);
            if(map29.isWall()) {
                passability29 = 9999;
                localWall2 |= (1 << 3);
            } else if(map29.isDirt()) passability29 = 1;
            else passability29 = 0;
        } else {
            map29 = null;
        }
        
            
            
        loc35 = rc.getLocation().translate(-3, 2);
        if (rc.onTheMap(loc35)) {
            map35 = rc.senseMapInfo(loc35);
            if(map35.isWall()) {
                passability35 = 9999;
                localWall3 |= (1 << 8);
            } else if(map35.isDirt()) passability35 = 1;
            else passability35 = 0;
        } else {
            map35 = null;
        }
        
            
            
        loc41 = rc.getLocation().translate(3, 2);
        if (rc.onTheMap(loc41)) {
            map41 = rc.senseMapInfo(loc41);
            if(map41.isWall()) {
                passability41 = 9999;
                localWall3 |= (1 << 2);
            } else if(map41.isDirt()) passability41 = 1;
            else passability41 = 0;
        } else {
            map41 = null;
        }
        
            
            
        loc79 = rc.getLocation().translate(-3, -2);
        if (rc.onTheMap(loc79)) {
            map79 = rc.senseMapInfo(loc79);
            if(map79.isWall()) {
                passability79 = 9999;
                localWall7 |= (1 << 8);
            } else if(map79.isDirt()) passability79 = 1;
            else passability79 = 0;
        } else {
            map79 = null;
        }
        
            
            
        loc85 = rc.getLocation().translate(3, -2);
        if (rc.onTheMap(loc85)) {
            map85 = rc.senseMapInfo(loc85);
            if(map85.isWall()) {
                passability85 = 9999;
                localWall7 |= (1 << 2);
            } else if(map85.isDirt()) passability85 = 1;
            else passability85 = 0;
        } else {
            map85 = null;
        }
        
            
            
        loc91 = rc.getLocation().translate(-2, -3);
        if (rc.onTheMap(loc91)) {
            map91 = rc.senseMapInfo(loc91);
            if(map91.isWall()) {
                passability91 = 9999;
                localWall8 |= (1 << 7);
            } else if(map91.isDirt()) passability91 = 1;
            else passability91 = 0;
        } else {
            map91 = null;
        }
        
            
            
        loc95 = rc.getLocation().translate(2, -3);
        if (rc.onTheMap(loc95)) {
            map95 = rc.senseMapInfo(loc95);
            if(map95.isWall()) {
                passability95 = 9999;
                localWall8 |= (1 << 3);
            } else if(map95.isDirt()) passability95 = 1;
            else passability95 = 0;
        } else {
            map95 = null;
        }
        
            
            
        loc16 = rc.getLocation().translate(0, 4);
        if (rc.onTheMap(loc16)) {
            map16 = rc.senseMapInfo(loc16);
            if(map16.isWall()) {
                passability16 = 9999;
                localWall1 |= (1 << 5);
            } else if(map16.isDirt()) passability16 = 1;
            else passability16 = 0;
        } else {
            map16 = null;
        }
        
            
            
        loc56 = rc.getLocation().translate(-4, 0);
        if (rc.onTheMap(loc56)) {
            map56 = rc.senseMapInfo(loc56);
            if(map56.isWall()) {
                passability56 = 9999;
                localWall5 |= (1 << 9);
            } else if(map56.isDirt()) passability56 = 1;
            else passability56 = 0;
        } else {
            map56 = null;
        }
        
            
            
        loc64 = rc.getLocation().translate(4, 0);
        if (rc.onTheMap(loc64)) {
            map64 = rc.senseMapInfo(loc64);
            if(map64.isWall()) {
                passability64 = 9999;
                localWall5 |= (1 << 1);
            } else if(map64.isDirt()) passability64 = 1;
            else passability64 = 0;
        } else {
            map64 = null;
        }
        
            
            
        loc104 = rc.getLocation().translate(0, -4);
        if (rc.onTheMap(loc104)) {
            map104 = rc.senseMapInfo(loc104);
            if(map104.isWall()) {
                passability104 = 9999;
                localWall9 |= (1 << 5);
            } else if(map104.isDirt()) passability104 = 1;
            else passability104 = 0;
        } else {
            map104 = null;
        }
        
            
            
        loc15 = rc.getLocation().translate(-1, 4);
        if (rc.onTheMap(loc15)) {
            map15 = rc.senseMapInfo(loc15);
            if(map15.isWall()) {
                passability15 = 9999;
                localWall1 |= (1 << 6);
            } else if(map15.isDirt()) passability15 = 1;
            else passability15 = 0;
        } else {
            map15 = null;
        }
        
            
            
        loc17 = rc.getLocation().translate(1, 4);
        if (rc.onTheMap(loc17)) {
            map17 = rc.senseMapInfo(loc17);
            if(map17.isWall()) {
                passability17 = 9999;
                localWall1 |= (1 << 4);
            } else if(map17.isDirt()) passability17 = 1;
            else passability17 = 0;
        } else {
            map17 = null;
        }
        
            
            
        loc45 = rc.getLocation().translate(-4, 1);
        if (rc.onTheMap(loc45)) {
            map45 = rc.senseMapInfo(loc45);
            if(map45.isWall()) {
                passability45 = 9999;
                localWall4 |= (1 << 9);
            } else if(map45.isDirt()) passability45 = 1;
            else passability45 = 0;
        } else {
            map45 = null;
        }
        
            
            
        loc53 = rc.getLocation().translate(4, 1);
        if (rc.onTheMap(loc53)) {
            map53 = rc.senseMapInfo(loc53);
            if(map53.isWall()) {
                passability53 = 9999;
                localWall4 |= (1 << 1);
            } else if(map53.isDirt()) passability53 = 1;
            else passability53 = 0;
        } else {
            map53 = null;
        }
        
            
            
        loc67 = rc.getLocation().translate(-4, -1);
        if (rc.onTheMap(loc67)) {
            map67 = rc.senseMapInfo(loc67);
            if(map67.isWall()) {
                passability67 = 9999;
                localWall6 |= (1 << 9);
            } else if(map67.isDirt()) passability67 = 1;
            else passability67 = 0;
        } else {
            map67 = null;
        }
        
            
            
        loc75 = rc.getLocation().translate(4, -1);
        if (rc.onTheMap(loc75)) {
            map75 = rc.senseMapInfo(loc75);
            if(map75.isWall()) {
                passability75 = 9999;
                localWall6 |= (1 << 1);
            } else if(map75.isDirt()) passability75 = 1;
            else passability75 = 0;
        } else {
            map75 = null;
        }
        
            
            
        loc103 = rc.getLocation().translate(-1, -4);
        if (rc.onTheMap(loc103)) {
            map103 = rc.senseMapInfo(loc103);
            if(map103.isWall()) {
                passability103 = 9999;
                localWall9 |= (1 << 6);
            } else if(map103.isDirt()) passability103 = 1;
            else passability103 = 0;
        } else {
            map103 = null;
        }
        
            
            
        loc105 = rc.getLocation().translate(1, -4);
        if (rc.onTheMap(loc105)) {
            map105 = rc.senseMapInfo(loc105);
            if(map105.isWall()) {
                passability105 = 9999;
                localWall9 |= (1 << 4);
            } else if(map105.isDirt()) passability105 = 1;
            else passability105 = 0;
        } else {
            map105 = null;
        }
        
            
            
        loc24 = rc.getLocation().translate(-3, 3);
        if (rc.onTheMap(loc24)) {
            map24 = rc.senseMapInfo(loc24);
            if(map24.isWall()) {
                passability24 = 9999;
                localWall2 |= (1 << 8);
            } else if(map24.isDirt()) passability24 = 1;
            else passability24 = 0;
        } else {
            map24 = null;
        }
        
            
            
        loc30 = rc.getLocation().translate(3, 3);
        if (rc.onTheMap(loc30)) {
            map30 = rc.senseMapInfo(loc30);
            if(map30.isWall()) {
                passability30 = 9999;
                localWall2 |= (1 << 2);
            } else if(map30.isDirt()) passability30 = 1;
            else passability30 = 0;
        } else {
            map30 = null;
        }
        
            
            
        loc90 = rc.getLocation().translate(-3, -3);
        if (rc.onTheMap(loc90)) {
            map90 = rc.senseMapInfo(loc90);
            if(map90.isWall()) {
                passability90 = 9999;
                localWall8 |= (1 << 8);
            } else if(map90.isDirt()) passability90 = 1;
            else passability90 = 0;
        } else {
            map90 = null;
        }
        
            
            
        loc96 = rc.getLocation().translate(3, -3);
        if (rc.onTheMap(loc96)) {
            map96 = rc.senseMapInfo(loc96);
            if(map96.isWall()) {
                passability96 = 9999;
                localWall8 |= (1 << 2);
            } else if(map96.isDirt()) passability96 = 1;
            else passability96 = 0;
        } else {
            map96 = null;
        }
        
            
            
        loc14 = rc.getLocation().translate(-2, 4);
        if (rc.onTheMap(loc14)) {
            map14 = rc.senseMapInfo(loc14);
            if(map14.isWall()) {
                passability14 = 9999;
                localWall1 |= (1 << 7);
            } else if(map14.isDirt()) passability14 = 1;
            else passability14 = 0;
        } else {
            map14 = null;
        }
        
            
            
        loc18 = rc.getLocation().translate(2, 4);
        if (rc.onTheMap(loc18)) {
            map18 = rc.senseMapInfo(loc18);
            if(map18.isWall()) {
                passability18 = 9999;
                localWall1 |= (1 << 3);
            } else if(map18.isDirt()) passability18 = 1;
            else passability18 = 0;
        } else {
            map18 = null;
        }
        
            
            
        loc34 = rc.getLocation().translate(-4, 2);
        if (rc.onTheMap(loc34)) {
            map34 = rc.senseMapInfo(loc34);
            if(map34.isWall()) {
                passability34 = 9999;
                localWall3 |= (1 << 9);
            } else if(map34.isDirt()) passability34 = 1;
            else passability34 = 0;
        } else {
            map34 = null;
        }
        
            
            
        loc42 = rc.getLocation().translate(4, 2);
        if (rc.onTheMap(loc42)) {
            map42 = rc.senseMapInfo(loc42);
            if(map42.isWall()) {
                passability42 = 9999;
                localWall3 |= (1 << 1);
            } else if(map42.isDirt()) passability42 = 1;
            else passability42 = 0;
        } else {
            map42 = null;
        }
        
            
            
        loc78 = rc.getLocation().translate(-4, -2);
        if (rc.onTheMap(loc78)) {
            map78 = rc.senseMapInfo(loc78);
            if(map78.isWall()) {
                passability78 = 9999;
                localWall7 |= (1 << 9);
            } else if(map78.isDirt()) passability78 = 1;
            else passability78 = 0;
        } else {
            map78 = null;
        }
        
            
            
        loc86 = rc.getLocation().translate(4, -2);
        if (rc.onTheMap(loc86)) {
            map86 = rc.senseMapInfo(loc86);
            if(map86.isWall()) {
                passability86 = 9999;
                localWall7 |= (1 << 1);
            } else if(map86.isDirt()) passability86 = 1;
            else passability86 = 0;
        } else {
            map86 = null;
        }
        
            
            
        loc102 = rc.getLocation().translate(-2, -4);
        if (rc.onTheMap(loc102)) {
            map102 = rc.senseMapInfo(loc102);
            if(map102.isWall()) {
                passability102 = 9999;
                localWall9 |= (1 << 7);
            } else if(map102.isDirt()) passability102 = 1;
            else passability102 = 0;
        } else {
            map102 = null;
        }
        
            
            
        loc106 = rc.getLocation().translate(2, -4);
        if (rc.onTheMap(loc106)) {
            map106 = rc.senseMapInfo(loc106);
            if(map106.isWall()) {
                passability106 = 9999;
                localWall9 |= (1 << 3);
            } else if(map106.isDirt()) passability106 = 1;
            else passability106 = 0;
        } else {
            map106 = null;
        }
        
            
            
        loc5 = rc.getLocation().translate(0, 5);
        if (rc.onTheMap(loc5)) {
            map5 = rc.senseMapInfo(loc5);
            if(map5.isWall()) {
                passability5 = 9999;
                localWall0 |= (1 << 5);
            } else if(map5.isDirt()) passability5 = 1;
            else passability5 = 0;
        } else {
            map5 = null;
        }
        
            
            
        loc13 = rc.getLocation().translate(-3, 4);
        if (rc.onTheMap(loc13)) {
            map13 = rc.senseMapInfo(loc13);
            if(map13.isWall()) {
                passability13 = 9999;
                localWall1 |= (1 << 8);
            } else if(map13.isDirt()) passability13 = 1;
            else passability13 = 0;
        } else {
            map13 = null;
        }
        
            
            
        loc19 = rc.getLocation().translate(3, 4);
        if (rc.onTheMap(loc19)) {
            map19 = rc.senseMapInfo(loc19);
            if(map19.isWall()) {
                passability19 = 9999;
                localWall1 |= (1 << 2);
            } else if(map19.isDirt()) passability19 = 1;
            else passability19 = 0;
        } else {
            map19 = null;
        }
        
            
            
        loc23 = rc.getLocation().translate(-4, 3);
        if (rc.onTheMap(loc23)) {
            map23 = rc.senseMapInfo(loc23);
            if(map23.isWall()) {
                passability23 = 9999;
                localWall2 |= (1 << 9);
            } else if(map23.isDirt()) passability23 = 1;
            else passability23 = 0;
        } else {
            map23 = null;
        }
        
            
            
        loc31 = rc.getLocation().translate(4, 3);
        if (rc.onTheMap(loc31)) {
            map31 = rc.senseMapInfo(loc31);
            if(map31.isWall()) {
                passability31 = 9999;
                localWall2 |= (1 << 1);
            } else if(map31.isDirt()) passability31 = 1;
            else passability31 = 0;
        } else {
            map31 = null;
        }
        
            
            
        loc55 = rc.getLocation().translate(-5, 0);
        if (rc.onTheMap(loc55)) {
            map55 = rc.senseMapInfo(loc55);
            if(map55.isWall()) {
                passability55 = 9999;
                localWall5 |= (1 << 10);
            } else if(map55.isDirt()) passability55 = 1;
            else passability55 = 0;
        } else {
            map55 = null;
        }
        
            
            
        loc65 = rc.getLocation().translate(5, 0);
        if (rc.onTheMap(loc65)) {
            map65 = rc.senseMapInfo(loc65);
            if(map65.isWall()) {
                passability65 = 9999;
                localWall5 |= (1 << 0);
            } else if(map65.isDirt()) passability65 = 1;
            else passability65 = 0;
        } else {
            map65 = null;
        }
        
            
            
        loc89 = rc.getLocation().translate(-4, -3);
        if (rc.onTheMap(loc89)) {
            map89 = rc.senseMapInfo(loc89);
            if(map89.isWall()) {
                passability89 = 9999;
                localWall8 |= (1 << 9);
            } else if(map89.isDirt()) passability89 = 1;
            else passability89 = 0;
        } else {
            map89 = null;
        }
        
            
            
        loc97 = rc.getLocation().translate(4, -3);
        if (rc.onTheMap(loc97)) {
            map97 = rc.senseMapInfo(loc97);
            if(map97.isWall()) {
                passability97 = 9999;
                localWall8 |= (1 << 1);
            } else if(map97.isDirt()) passability97 = 1;
            else passability97 = 0;
        } else {
            map97 = null;
        }
        
            
            
        loc101 = rc.getLocation().translate(-3, -4);
        if (rc.onTheMap(loc101)) {
            map101 = rc.senseMapInfo(loc101);
            if(map101.isWall()) {
                passability101 = 9999;
                localWall9 |= (1 << 8);
            } else if(map101.isDirt()) passability101 = 1;
            else passability101 = 0;
        } else {
            map101 = null;
        }
        
            
            
        loc107 = rc.getLocation().translate(3, -4);
        if (rc.onTheMap(loc107)) {
            map107 = rc.senseMapInfo(loc107);
            if(map107.isWall()) {
                passability107 = 9999;
                localWall9 |= (1 << 2);
            } else if(map107.isDirt()) passability107 = 1;
            else passability107 = 0;
        } else {
            map107 = null;
        }
        
            
            
        loc115 = rc.getLocation().translate(0, -5);
        if (rc.onTheMap(loc115)) {
            map115 = rc.senseMapInfo(loc115);
            if(map115.isWall()) {
                passability115 = 9999;
                localWall10 |= (1 << 5);
            } else if(map115.isDirt()) passability115 = 1;
            else passability115 = 0;
        } else {
            map115 = null;
        }
        
            
        
    }
    
    public static Direction bestDirection(MapLocation target) {        
        // Temporary, will be replaced with BFS
        Direction dir = rc.getLocation().directionTo(target);
        if(rc.canMove(dir)) return dir;

        Direction bestDir = Direction.CENTER;
        int bestScore = 1000;
        for(int i = 8; i-- >= 0;) {
            dir = dir.rotateLeft();
            int score = rc.getLocation().add(dir).distanceSquaredTo(target);
            if(rc.canMove(dir) && bestScore > score) {
                bestDir = dir;
                bestScore = score;
            }
        }
        return bestDir;

        /*int dx = target.x - loc60.x;
        int dy = target.y - loc60.y;

        switch(dx) {
            
            case -5:
                switch(dy) {
                    
                    // 
                    
                    // 
                    
                    // 
                    
                    // 
                    
                    // 
                    
                    // 
                    
                    // 
                    
                    // 
                    
                    // 
                    
                    // 
                    
                    // 
                    
                }
            
            case -4:
                switch(dy) {
                    
                    // 
                    
                    // 
                    
                    // 
                    
                    // 
                    
                    // 
                    
                    // 
                    
                    // 
                    
                    // 
                    
                    // 
                    
                    // 
                    
                    // 
                    
                }
            
            case -3:
                switch(dy) {
                    
                    // 
                    
                    // 
                    
                    // 
                    
                    // 
                    
                    // 
                    
                    // 
                    
                    // 
                    
                    // 
                    
                    // 
                    
                    // 
                    
                    // 
                    
                }
            
            case -2:
                switch(dy) {
                    
                    // 
                    
                    // 
                    
                    // 
                    
                    // 
                    
                    // 
                    
                    // 
                    
                    // 
                    
                    // 
                    
                    // 
                    
                    // 
                    
                    // 
                    
                }
            
            case -1:
                switch(dy) {
                    
                    // 
                    
                    // 
                    
                    // 
                    
                    // 
                    
                    // 
                    
                    // 
                    
                    // 
                    
                    // 
                    
                    // 
                    
                    // 
                    
                    // 
                    
                }
            
            case 0:
                switch(dy) {
                    
                    // 
                    
                    // 
                    
                    // 
                    
                    // 
                    
                    // 
                    
                    // 
                    
                    // 
                    
                    // 
                    
                    // 
                    
                    // 
                    
                    // 
                    
                }
            
            case 1:
                switch(dy) {
                    
                    // 
                    
                    // 
                    
                    // 
                    
                    // 
                    
                    // 
                    
                    // 
                    
                    // 
                    
                    // 
                    
                    // 
                    
                    // 
                    
                    // 
                    
                }
            
            case 2:
                switch(dy) {
                    
                    // 
                    
                    // 
                    
                    // 
                    
                    // 
                    
                    // 
                    
                    // 
                    
                    // 
                    
                    // 
                    
                    // 
                    
                    // 
                    
                    // 
                    
                }
            
            case 3:
                switch(dy) {
                    
                    // 
                    
                    // 
                    
                    // 
                    
                    // 
                    
                    // 
                    
                    // 
                    
                    // 
                    
                    // 
                    
                    // 
                    
                    // 
                    
                    // 
                    
                }
            
            case 4:
                switch(dy) {
                    
                    // 
                    
                    // 
                    
                    // 
                    
                    // 
                    
                    // 
                    
                    // 
                    
                    // 
                    
                    // 
                    
                    // 
                    
                    // 
                    
                    // 
                    
                }
            
            case 5:
                switch(dy) {
                    
                    // 
                    
                    // 
                    
                    // 
                    
                    // 
                    
                    // 
                    
                    // 
                    
                    // 
                    
                    // 
                    
                    // 
                    
                    // 
                    
                    // 
                    
                }
            
        }
        return rc.getLocation().directionTo(target);*/
    }

}