package current;
import battlecode.common.*;

public class BabyVision extends BaseRobot {

    
    

    // Local vision, dirtCount counts the number of dirt in a 3x3 grid, and 9999 if there is a wall
    static MapLocation loc81;
    static Direction dir81;
    static MapInfo map81;
    static int value81;
    static int passability81;
    static int isDirt81;
    static int dirtCount81;
    static MapLocation loc82;
    static Direction dir82;
    static MapInfo map82;
    static int value82;
    static int passability82;
    static int isDirt82;
    static int dirtCount82;
    static MapLocation loc83;
    static Direction dir83;
    static MapInfo map83;
    static int value83;
    static int passability83;
    static int isDirt83;
    static int dirtCount83;
    static MapLocation loc84;
    static Direction dir84;
    static MapInfo map84;
    static int value84;
    static int passability84;
    static int isDirt84;
    static int dirtCount84;
    static MapLocation loc85;
    static Direction dir85;
    static MapInfo map85;
    static int value85;
    static int passability85;
    static int isDirt85;
    static int dirtCount85;
    static MapLocation loc86;
    static Direction dir86;
    static MapInfo map86;
    static int value86;
    static int passability86;
    static int isDirt86;
    static int dirtCount86;
    static MapLocation loc87;
    static Direction dir87;
    static MapInfo map87;
    static int value87;
    static int passability87;
    static int isDirt87;
    static int dirtCount87;
    static MapLocation loc88;
    static Direction dir88;
    static MapInfo map88;
    static int value88;
    static int passability88;
    static int isDirt88;
    static int dirtCount88;
    static MapLocation loc89;
    static Direction dir89;
    static MapInfo map89;
    static int value89;
    static int passability89;
    static int isDirt89;
    static int dirtCount89;
    static MapLocation loc90;
    static Direction dir90;
    static MapInfo map90;
    static int value90;
    static int passability90;
    static int isDirt90;
    static int dirtCount90;
    static MapLocation loc91;
    static Direction dir91;
    static MapInfo map91;
    static int value91;
    static int passability91;
    static int isDirt91;
    static int dirtCount91;
    static MapLocation loc92;
    static Direction dir92;
    static MapInfo map92;
    static int value92;
    static int passability92;
    static int isDirt92;
    static int dirtCount92;
    static MapLocation loc72;
    static Direction dir72;
    static MapInfo map72;
    static int value72;
    static int passability72;
    static int isDirt72;
    static int dirtCount72;
    static MapLocation loc63;
    static Direction dir63;
    static MapInfo map63;
    static int value63;
    static int passability63;
    static int isDirt63;
    static int dirtCount63;
    static MapLocation loc54;
    static Direction dir54;
    static MapInfo map54;
    static int value54;
    static int passability54;
    static int isDirt54;
    static int dirtCount54;
    static MapLocation loc45;
    static Direction dir45;
    static MapInfo map45;
    static int value45;
    static int passability45;
    static int isDirt45;
    static int dirtCount45;
    static MapLocation loc36;
    static Direction dir36;
    static MapInfo map36;
    static int value36;
    static int passability36;
    static int isDirt36;
    static int dirtCount36;
    static MapLocation loc27;
    static Direction dir27;
    static MapInfo map27;
    static int value27;
    static int passability27;
    static int isDirt27;
    static int dirtCount27;
    static MapLocation loc18;
    static Direction dir18;
    static MapInfo map18;
    static int value18;
    static int passability18;
    static int isDirt18;
    static int dirtCount18;
    static MapLocation loc9;
    static Direction dir9;
    static MapInfo map9;
    static int value9;
    static int passability9;
    static int isDirt9;
    static int dirtCount9;
    static MapLocation loc0;
    static Direction dir0;
    static MapInfo map0;
    static int value0;
    static int passability0;
    static int isDirt0;
    static int dirtCount0;
    static MapLocation loc93;
    static Direction dir93;
    static MapInfo map93;
    static int value93;
    static int passability93;
    static int isDirt93;
    static int dirtCount93;
    static MapLocation loc94;
    static Direction dir94;
    static MapInfo map94;
    static int value94;
    static int passability94;
    static int isDirt94;
    static int dirtCount94;
    static MapLocation loc73;
    static Direction dir73;
    static MapInfo map73;
    static int value73;
    static int passability73;
    static int isDirt73;
    static int dirtCount73;
    static MapLocation loc64;
    static Direction dir64;
    static MapInfo map64;
    static int value64;
    static int passability64;
    static int isDirt64;
    static int dirtCount64;
    static MapLocation loc55;
    static Direction dir55;
    static MapInfo map55;
    static int value55;
    static int passability55;
    static int isDirt55;
    static int dirtCount55;
    static MapLocation loc46;
    static Direction dir46;
    static MapInfo map46;
    static int value46;
    static int passability46;
    static int isDirt46;
    static int dirtCount46;
    static MapLocation loc37;
    static Direction dir37;
    static MapInfo map37;
    static int value37;
    static int passability37;
    static int isDirt37;
    static int dirtCount37;
    static MapLocation loc28;
    static Direction dir28;
    static MapInfo map28;
    static int value28;
    static int passability28;
    static int isDirt28;
    static int dirtCount28;
    static MapLocation loc19;
    static Direction dir19;
    static MapInfo map19;
    static int value19;
    static int passability19;
    static int isDirt19;
    static int dirtCount19;
    static MapLocation loc10;
    static Direction dir10;
    static MapInfo map10;
    static int value10;
    static int passability10;
    static int isDirt10;
    static int dirtCount10;
    static MapLocation loc1;
    static Direction dir1;
    static MapInfo map1;
    static int value1;
    static int passability1;
    static int isDirt1;
    static int dirtCount1;
    static MapLocation loc95;
    static Direction dir95;
    static MapInfo map95;
    static int value95;
    static int passability95;
    static int isDirt95;
    static int dirtCount95;
    static MapLocation loc96;
    static Direction dir96;
    static MapInfo map96;
    static int value96;
    static int passability96;
    static int isDirt96;
    static int dirtCount96;
    static MapLocation loc74;
    static Direction dir74;
    static MapInfo map74;
    static int value74;
    static int passability74;
    static int isDirt74;
    static int dirtCount74;
    static MapLocation loc65;
    static Direction dir65;
    static MapInfo map65;
    static int value65;
    static int passability65;
    static int isDirt65;
    static int dirtCount65;
    static MapLocation loc56;
    static Direction dir56;
    static MapInfo map56;
    static int value56;
    static int passability56;
    static int isDirt56;
    static int dirtCount56;
    static MapLocation loc47;
    static Direction dir47;
    static MapInfo map47;
    static int value47;
    static int passability47;
    static int isDirt47;
    static int dirtCount47;
    static MapLocation loc38;
    static Direction dir38;
    static MapInfo map38;
    static int value38;
    static int passability38;
    static int isDirt38;
    static int dirtCount38;
    static MapLocation loc29;
    static Direction dir29;
    static MapInfo map29;
    static int value29;
    static int passability29;
    static int isDirt29;
    static int dirtCount29;
    static MapLocation loc20;
    static Direction dir20;
    static MapInfo map20;
    static int value20;
    static int passability20;
    static int isDirt20;
    static int dirtCount20;
    static MapLocation loc11;
    static Direction dir11;
    static MapInfo map11;
    static int value11;
    static int passability11;
    static int isDirt11;
    static int dirtCount11;
    static MapLocation loc2;
    static Direction dir2;
    static MapInfo map2;
    static int value2;
    static int passability2;
    static int isDirt2;
    static int dirtCount2;
    static MapLocation loc97;
    static Direction dir97;
    static MapInfo map97;
    static int value97;
    static int passability97;
    static int isDirt97;
    static int dirtCount97;
    static MapLocation loc98;
    static Direction dir98;
    static MapInfo map98;
    static int value98;
    static int passability98;
    static int isDirt98;
    static int dirtCount98;
    static MapLocation loc75;
    static Direction dir75;
    static MapInfo map75;
    static int value75;
    static int passability75;
    static int isDirt75;
    static int dirtCount75;
    static MapLocation loc66;
    static Direction dir66;
    static MapInfo map66;
    static int value66;
    static int passability66;
    static int isDirt66;
    static int dirtCount66;
    static MapLocation loc57;
    static Direction dir57;
    static MapInfo map57;
    static int value57;
    static int passability57;
    static int isDirt57;
    static int dirtCount57;
    static MapLocation loc48;
    static Direction dir48;
    static MapInfo map48;
    static int value48;
    static int passability48;
    static int isDirt48;
    static int dirtCount48;
    static MapLocation loc39;
    static Direction dir39;
    static MapInfo map39;
    static int value39;
    static int passability39;
    static int isDirt39;
    static int dirtCount39;
    static MapLocation loc30;
    static Direction dir30;
    static MapInfo map30;
    static int value30;
    static int passability30;
    static int isDirt30;
    static int dirtCount30;
    static MapLocation loc21;
    static Direction dir21;
    static MapInfo map21;
    static int value21;
    static int passability21;
    static int isDirt21;
    static int dirtCount21;
    static MapLocation loc12;
    static Direction dir12;
    static MapInfo map12;
    static int value12;
    static int passability12;
    static int isDirt12;
    static int dirtCount12;
    static MapLocation loc3;
    static Direction dir3;
    static MapInfo map3;
    static int value3;
    static int passability3;
    static int isDirt3;
    static int dirtCount3;
    static MapLocation loc99;
    static Direction dir99;
    static MapInfo map99;
    static int value99;
    static int passability99;
    static int isDirt99;
    static int dirtCount99;
    static MapLocation loc100;
    static Direction dir100;
    static MapInfo map100;
    static int value100;
    static int passability100;
    static int isDirt100;
    static int dirtCount100;
    static MapLocation loc76;
    static Direction dir76;
    static MapInfo map76;
    static int value76;
    static int passability76;
    static int isDirt76;
    static int dirtCount76;
    static MapLocation loc67;
    static Direction dir67;
    static MapInfo map67;
    static int value67;
    static int passability67;
    static int isDirt67;
    static int dirtCount67;
    static MapLocation loc58;
    static Direction dir58;
    static MapInfo map58;
    static int value58;
    static int passability58;
    static int isDirt58;
    static int dirtCount58;
    static MapLocation loc49;
    static Direction dir49;
    static MapInfo map49;
    static int value49;
    static int passability49;
    static int isDirt49;
    static int dirtCount49;
    static MapLocation loc40;
    static Direction dir40;
    static MapInfo map40;
    static int value40;
    static int passability40;
    static int isDirt40;
    static int dirtCount40;
    static MapLocation loc31;
    static Direction dir31;
    static MapInfo map31;
    static int value31;
    static int passability31;
    static int isDirt31;
    static int dirtCount31;
    static MapLocation loc22;
    static Direction dir22;
    static MapInfo map22;
    static int value22;
    static int passability22;
    static int isDirt22;
    static int dirtCount22;
    static MapLocation loc13;
    static Direction dir13;
    static MapInfo map13;
    static int value13;
    static int passability13;
    static int isDirt13;
    static int dirtCount13;
    static MapLocation loc4;
    static Direction dir4;
    static MapInfo map4;
    static int value4;
    static int passability4;
    static int isDirt4;
    static int dirtCount4;
    static MapLocation loc101;
    static Direction dir101;
    static MapInfo map101;
    static int value101;
    static int passability101;
    static int isDirt101;
    static int dirtCount101;
    static MapLocation loc102;
    static Direction dir102;
    static MapInfo map102;
    static int value102;
    static int passability102;
    static int isDirt102;
    static int dirtCount102;
    static MapLocation loc77;
    static Direction dir77;
    static MapInfo map77;
    static int value77;
    static int passability77;
    static int isDirt77;
    static int dirtCount77;
    static MapLocation loc68;
    static Direction dir68;
    static MapInfo map68;
    static int value68;
    static int passability68;
    static int isDirt68;
    static int dirtCount68;
    static MapLocation loc59;
    static Direction dir59;
    static MapInfo map59;
    static int value59;
    static int passability59;
    static int isDirt59;
    static int dirtCount59;
    static MapLocation loc50;
    static Direction dir50;
    static MapInfo map50;
    static int value50;
    static int passability50;
    static int isDirt50;
    static int dirtCount50;
    static MapLocation loc41;
    static Direction dir41;
    static MapInfo map41;
    static int value41;
    static int passability41;
    static int isDirt41;
    static int dirtCount41;
    static MapLocation loc32;
    static Direction dir32;
    static MapInfo map32;
    static int value32;
    static int passability32;
    static int isDirt32;
    static int dirtCount32;
    static MapLocation loc23;
    static Direction dir23;
    static MapInfo map23;
    static int value23;
    static int passability23;
    static int isDirt23;
    static int dirtCount23;
    static MapLocation loc14;
    static Direction dir14;
    static MapInfo map14;
    static int value14;
    static int passability14;
    static int isDirt14;
    static int dirtCount14;
    static MapLocation loc5;
    static Direction dir5;
    static MapInfo map5;
    static int value5;
    static int passability5;
    static int isDirt5;
    static int dirtCount5;
    static MapLocation loc103;
    static Direction dir103;
    static MapInfo map103;
    static int value103;
    static int passability103;
    static int isDirt103;
    static int dirtCount103;
    static MapLocation loc104;
    static Direction dir104;
    static MapInfo map104;
    static int value104;
    static int passability104;
    static int isDirt104;
    static int dirtCount104;
    static MapLocation loc78;
    static Direction dir78;
    static MapInfo map78;
    static int value78;
    static int passability78;
    static int isDirt78;
    static int dirtCount78;
    static MapLocation loc69;
    static Direction dir69;
    static MapInfo map69;
    static int value69;
    static int passability69;
    static int isDirt69;
    static int dirtCount69;
    static MapLocation loc60;
    static Direction dir60;
    static MapInfo map60;
    static int value60;
    static int passability60;
    static int isDirt60;
    static int dirtCount60;
    static MapLocation loc51;
    static Direction dir51;
    static MapInfo map51;
    static int value51;
    static int passability51;
    static int isDirt51;
    static int dirtCount51;
    static MapLocation loc42;
    static Direction dir42;
    static MapInfo map42;
    static int value42;
    static int passability42;
    static int isDirt42;
    static int dirtCount42;
    static MapLocation loc33;
    static Direction dir33;
    static MapInfo map33;
    static int value33;
    static int passability33;
    static int isDirt33;
    static int dirtCount33;
    static MapLocation loc24;
    static Direction dir24;
    static MapInfo map24;
    static int value24;
    static int passability24;
    static int isDirt24;
    static int dirtCount24;
    static MapLocation loc15;
    static Direction dir15;
    static MapInfo map15;
    static int value15;
    static int passability15;
    static int isDirt15;
    static int dirtCount15;
    static MapLocation loc6;
    static Direction dir6;
    static MapInfo map6;
    static int value6;
    static int passability6;
    static int isDirt6;
    static int dirtCount6;
    static MapLocation loc105;
    static Direction dir105;
    static MapInfo map105;
    static int value105;
    static int passability105;
    static int isDirt105;
    static int dirtCount105;
    static MapLocation loc106;
    static Direction dir106;
    static MapInfo map106;
    static int value106;
    static int passability106;
    static int isDirt106;
    static int dirtCount106;
    static MapLocation loc79;
    static Direction dir79;
    static MapInfo map79;
    static int value79;
    static int passability79;
    static int isDirt79;
    static int dirtCount79;
    static MapLocation loc70;
    static Direction dir70;
    static MapInfo map70;
    static int value70;
    static int passability70;
    static int isDirt70;
    static int dirtCount70;
    static MapLocation loc61;
    static Direction dir61;
    static MapInfo map61;
    static int value61;
    static int passability61;
    static int isDirt61;
    static int dirtCount61;
    static MapLocation loc52;
    static Direction dir52;
    static MapInfo map52;
    static int value52;
    static int passability52;
    static int isDirt52;
    static int dirtCount52;
    static MapLocation loc43;
    static Direction dir43;
    static MapInfo map43;
    static int value43;
    static int passability43;
    static int isDirt43;
    static int dirtCount43;
    static MapLocation loc34;
    static Direction dir34;
    static MapInfo map34;
    static int value34;
    static int passability34;
    static int isDirt34;
    static int dirtCount34;
    static MapLocation loc25;
    static Direction dir25;
    static MapInfo map25;
    static int value25;
    static int passability25;
    static int isDirt25;
    static int dirtCount25;
    static MapLocation loc16;
    static Direction dir16;
    static MapInfo map16;
    static int value16;
    static int passability16;
    static int isDirt16;
    static int dirtCount16;
    static MapLocation loc7;
    static Direction dir7;
    static MapInfo map7;
    static int value7;
    static int passability7;
    static int isDirt7;
    static int dirtCount7;
    static MapLocation loc107;
    static Direction dir107;
    static MapInfo map107;
    static int value107;
    static int passability107;
    static int isDirt107;
    static int dirtCount107;
    static MapLocation loc108;
    static Direction dir108;
    static MapInfo map108;
    static int value108;
    static int passability108;
    static int isDirt108;
    static int dirtCount108;
    static MapLocation loc80;
    static Direction dir80;
    static MapInfo map80;
    static int value80;
    static int passability80;
    static int isDirt80;
    static int dirtCount80;
    static MapLocation loc71;
    static Direction dir71;
    static MapInfo map71;
    static int value71;
    static int passability71;
    static int isDirt71;
    static int dirtCount71;
    static MapLocation loc62;
    static Direction dir62;
    static MapInfo map62;
    static int value62;
    static int passability62;
    static int isDirt62;
    static int dirtCount62;
    static MapLocation loc53;
    static Direction dir53;
    static MapInfo map53;
    static int value53;
    static int passability53;
    static int isDirt53;
    static int dirtCount53;
    static MapLocation loc44;
    static Direction dir44;
    static MapInfo map44;
    static int value44;
    static int passability44;
    static int isDirt44;
    static int dirtCount44;
    static MapLocation loc35;
    static Direction dir35;
    static MapInfo map35;
    static int value35;
    static int passability35;
    static int isDirt35;
    static int dirtCount35;
    static MapLocation loc26;
    static Direction dir26;
    static MapInfo map26;
    static int value26;
    static int passability26;
    static int isDirt26;
    static int dirtCount26;
    static MapLocation loc17;
    static Direction dir17;
    static MapInfo map17;
    static int value17;
    static int passability17;
    static int isDirt17;
    static int dirtCount17;
    static MapLocation loc8;
    static Direction dir8;
    static MapInfo map8;
    static int value8;
    static int passability8;
    static int isDirt8;
    static int dirtCount8;
    static MapLocation loc109;
    static Direction dir109;
    static MapInfo map109;
    static int value109;
    static int passability109;
    static int isDirt109;
    static int dirtCount109;
    static MapLocation loc110;
    static Direction dir110;
    static MapInfo map110;
    static int value110;
    static int passability110;
    static int isDirt110;
    static int dirtCount110;
    static MapLocation loc111;
    static Direction dir111;
    static MapInfo map111;
    static int value111;
    static int passability111;
    static int isDirt111;
    static int dirtCount111;
    static MapLocation loc112;
    static Direction dir112;
    static MapInfo map112;
    static int value112;
    static int passability112;
    static int isDirt112;
    static int dirtCount112;
    static MapLocation loc113;
    static Direction dir113;
    static MapInfo map113;
    static int value113;
    static int passability113;
    static int isDirt113;
    static int dirtCount113;
    static MapLocation loc114;
    static Direction dir114;
    static MapInfo map114;
    static int value114;
    static int passability114;
    static int isDirt114;
    static int dirtCount114;
    static MapLocation loc115;
    static Direction dir115;
    static MapInfo map115;
    static int value115;
    static int passability115;
    static int isDirt115;
    static int dirtCount115;
    static MapLocation loc116;
    static Direction dir116;
    static MapInfo map116;
    static int value116;
    static int passability116;
    static int isDirt116;
    static int dirtCount116;
    static MapLocation loc117;
    static Direction dir117;
    static MapInfo map117;
    static int value117;
    static int passability117;
    static int isDirt117;
    static int dirtCount117;
    static MapLocation loc118;
    static Direction dir118;
    static MapInfo map118;
    static int value118;
    static int passability118;
    static int isDirt118;
    static int dirtCount118;
    static MapLocation loc119;
    static Direction dir119;
    static MapInfo map119;
    static int value119;
    static int passability119;
    static int isDirt119;
    static int dirtCount119;
    static MapLocation loc120;
    static Direction dir120;
    static MapInfo map120;
    static int value120;
    static int passability120;
    static int isDirt120;
    static int dirtCount120;
    

    // Local bitmaps, each bitmap stores a horizontal segment

    
    public static int localSeen0 = 0;
    public static int localSeen1 = 0;
    public static int localSeen2 = 0;
    public static int localSeen3 = 0;
    public static int localSeen4 = 0;
    public static int localSeen5 = 0;
    public static int localSeen6 = 0;
    public static int localSeen7 = 0;
    public static int localSeen8 = 0;
    

    public static int localWall0 = 0;
    public static int localWall1 = 0;
    public static int localWall2 = 0;
    public static int localWall3 = 0;
    public static int localWall4 = 0;
    public static int localWall5 = 0;
    public static int localWall6 = 0;
    public static int localWall7 = 0;
    public static int localWall8 = 0;
    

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
        loc40 = rc.getLocation();
        map40 = rc.senseMapInfo(loc40);
        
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

        // Read local vision
        

        

        
            switch (rc.getDirection()) {
                case Direction.NORTH:
                localSeen0 = 0b001111100;
                localSeen1 = 0b011111110;
                localSeen2 = 0b001111100;
                localSeen3 = 0b000111000;
                localSeen4 = 0b000000000;
                localSeen5 = 0b000000000;
                localSeen6 = 0b000000000;
                localSeen7 = 0b000000000;
                localSeen8 = 0b000000000;
                updateGlobalVisionN();
                
                
        loc41 = rc.getLocation().translate(1, 0);
        if (rc.onTheMap(loc41)) {
           // if (rc.canMove(Direction.SOUTHEAST)) passability41 = 0;
            //else passability41 = 1000000;
        } else {
            map41 = null;
            passability41 = 1000000;
        }
        
                
        loc50 = rc.getLocation().translate(1, -1);
        if (rc.onTheMap(loc50)) {
           // if (rc.canMove(Direction.SOUTH)) passability50 = 0;
            //else passability50 = 1000000;
        } else {
            map50 = null;
            passability50 = 1000000;
        }
        
                
        loc49 = rc.getLocation().translate(0, -1);
        if (rc.onTheMap(loc49)) {
           // if (rc.canMove(Direction.SOUTHWEST)) passability49 = 0;
            //else passability49 = 1000000;
        } else {
            map49 = null;
            passability49 = 1000000;
        }
        
                
        loc48 = rc.getLocation().translate(-1, -1);
        if (rc.onTheMap(loc48)) {
           // if (rc.canMove(Direction.WEST)) passability48 = 0;
            //else passability48 = 1000000;
        } else {
            map48 = null;
            passability48 = 1000000;
        }
        
                
        loc39 = rc.getLocation().translate(-1, 0);
        if (rc.onTheMap(loc39)) {
           // if (rc.canMove(Direction.NORTHWEST)) passability39 = 0;
            //else passability39 = 1000000;
        } else {
            map39 = null;
            passability39 = 1000000;
        }
        
                
                break;
            
                case Direction.NORTHEAST:
                localSeen0 = 0b000011100;
                localSeen1 = 0b000011110;
                localSeen2 = 0b000011111;
                localSeen3 = 0b000011111;
                localSeen4 = 0b000011111;
                localSeen5 = 0b000000000;
                localSeen6 = 0b000000000;
                localSeen7 = 0b000000000;
                localSeen8 = 0b000000000;
                updateGlobalVisionNE();
                
                
        loc30 = rc.getLocation().translate(-1, 1);
        if (rc.onTheMap(loc30)) {
           // if (rc.canMove(Direction.NORTH)) passability30 = 0;
            //else passability30 = 1000000;
        } else {
            map30 = null;
            passability30 = 1000000;
        }
        
                
        loc50 = rc.getLocation().translate(1, -1);
        if (rc.onTheMap(loc50)) {
           // if (rc.canMove(Direction.SOUTH)) passability50 = 0;
            //else passability50 = 1000000;
        } else {
            map50 = null;
            passability50 = 1000000;
        }
        
                
        loc49 = rc.getLocation().translate(0, -1);
        if (rc.onTheMap(loc49)) {
           // if (rc.canMove(Direction.SOUTHWEST)) passability49 = 0;
            //else passability49 = 1000000;
        } else {
            map49 = null;
            passability49 = 1000000;
        }
        
                
        loc48 = rc.getLocation().translate(-1, -1);
        if (rc.onTheMap(loc48)) {
           // if (rc.canMove(Direction.WEST)) passability48 = 0;
            //else passability48 = 1000000;
        } else {
            map48 = null;
            passability48 = 1000000;
        }
        
                
        loc39 = rc.getLocation().translate(-1, 0);
        if (rc.onTheMap(loc39)) {
           // if (rc.canMove(Direction.NORTHWEST)) passability39 = 0;
            //else passability39 = 1000000;
        } else {
            map39 = null;
            passability39 = 1000000;
        }
        
                
                break;
            
                case Direction.EAST:
                localSeen0 = 0b000000000;
                localSeen1 = 0b000000010;
                localSeen2 = 0b000000111;
                localSeen3 = 0b000001111;
                localSeen4 = 0b000011111;
                localSeen5 = 0b000001111;
                localSeen6 = 0b000000111;
                localSeen7 = 0b000000010;
                localSeen8 = 0b000000000;
                updateGlobalVisionE();
                
                
        loc30 = rc.getLocation().translate(-1, 1);
        if (rc.onTheMap(loc30)) {
           // if (rc.canMove(Direction.NORTH)) passability30 = 0;
            //else passability30 = 1000000;
        } else {
            map30 = null;
            passability30 = 1000000;
        }
        
                
        loc31 = rc.getLocation().translate(0, 1);
        if (rc.onTheMap(loc31)) {
           // if (rc.canMove(Direction.NORTHEAST)) passability31 = 0;
            //else passability31 = 1000000;
        } else {
            map31 = null;
            passability31 = 1000000;
        }
        
                
        loc49 = rc.getLocation().translate(0, -1);
        if (rc.onTheMap(loc49)) {
           // if (rc.canMove(Direction.SOUTHWEST)) passability49 = 0;
            //else passability49 = 1000000;
        } else {
            map49 = null;
            passability49 = 1000000;
        }
        
                
        loc48 = rc.getLocation().translate(-1, -1);
        if (rc.onTheMap(loc48)) {
           // if (rc.canMove(Direction.WEST)) passability48 = 0;
            //else passability48 = 1000000;
        } else {
            map48 = null;
            passability48 = 1000000;
        }
        
                
        loc39 = rc.getLocation().translate(-1, 0);
        if (rc.onTheMap(loc39)) {
           // if (rc.canMove(Direction.NORTHWEST)) passability39 = 0;
            //else passability39 = 1000000;
        } else {
            map39 = null;
            passability39 = 1000000;
        }
        
                
                break;
            
                case Direction.SOUTHEAST:
                localSeen0 = 0b000000000;
                localSeen1 = 0b000000000;
                localSeen2 = 0b000000000;
                localSeen3 = 0b000000000;
                localSeen4 = 0b000011111;
                localSeen5 = 0b000011111;
                localSeen6 = 0b000011111;
                localSeen7 = 0b000011110;
                localSeen8 = 0b000011100;
                updateGlobalVisionSE();
                
                
        loc30 = rc.getLocation().translate(-1, 1);
        if (rc.onTheMap(loc30)) {
           // if (rc.canMove(Direction.NORTH)) passability30 = 0;
            //else passability30 = 1000000;
        } else {
            map30 = null;
            passability30 = 1000000;
        }
        
                
        loc31 = rc.getLocation().translate(0, 1);
        if (rc.onTheMap(loc31)) {
           // if (rc.canMove(Direction.NORTHEAST)) passability31 = 0;
            //else passability31 = 1000000;
        } else {
            map31 = null;
            passability31 = 1000000;
        }
        
                
        loc32 = rc.getLocation().translate(1, 1);
        if (rc.onTheMap(loc32)) {
           // if (rc.canMove(Direction.EAST)) passability32 = 0;
            //else passability32 = 1000000;
        } else {
            map32 = null;
            passability32 = 1000000;
        }
        
                
        loc48 = rc.getLocation().translate(-1, -1);
        if (rc.onTheMap(loc48)) {
           // if (rc.canMove(Direction.WEST)) passability48 = 0;
            //else passability48 = 1000000;
        } else {
            map48 = null;
            passability48 = 1000000;
        }
        
                
        loc39 = rc.getLocation().translate(-1, 0);
        if (rc.onTheMap(loc39)) {
           // if (rc.canMove(Direction.NORTHWEST)) passability39 = 0;
            //else passability39 = 1000000;
        } else {
            map39 = null;
            passability39 = 1000000;
        }
        
                
                break;
            
                case Direction.SOUTH:
                localSeen0 = 0b000000000;
                localSeen1 = 0b000000000;
                localSeen2 = 0b000000000;
                localSeen3 = 0b000000000;
                localSeen4 = 0b000000000;
                localSeen5 = 0b000111000;
                localSeen6 = 0b001111100;
                localSeen7 = 0b011111110;
                localSeen8 = 0b001111100;
                updateGlobalVisionS();
                
                
        loc30 = rc.getLocation().translate(-1, 1);
        if (rc.onTheMap(loc30)) {
           // if (rc.canMove(Direction.NORTH)) passability30 = 0;
            //else passability30 = 1000000;
        } else {
            map30 = null;
            passability30 = 1000000;
        }
        
                
        loc31 = rc.getLocation().translate(0, 1);
        if (rc.onTheMap(loc31)) {
           // if (rc.canMove(Direction.NORTHEAST)) passability31 = 0;
            //else passability31 = 1000000;
        } else {
            map31 = null;
            passability31 = 1000000;
        }
        
                
        loc32 = rc.getLocation().translate(1, 1);
        if (rc.onTheMap(loc32)) {
           // if (rc.canMove(Direction.EAST)) passability32 = 0;
            //else passability32 = 1000000;
        } else {
            map32 = null;
            passability32 = 1000000;
        }
        
                
        loc41 = rc.getLocation().translate(1, 0);
        if (rc.onTheMap(loc41)) {
           // if (rc.canMove(Direction.SOUTHEAST)) passability41 = 0;
            //else passability41 = 1000000;
        } else {
            map41 = null;
            passability41 = 1000000;
        }
        
                
        loc39 = rc.getLocation().translate(-1, 0);
        if (rc.onTheMap(loc39)) {
           // if (rc.canMove(Direction.NORTHWEST)) passability39 = 0;
            //else passability39 = 1000000;
        } else {
            map39 = null;
            passability39 = 1000000;
        }
        
                
                break;
            
                case Direction.SOUTHWEST:
                localSeen0 = 0b000000000;
                localSeen1 = 0b000000000;
                localSeen2 = 0b000000000;
                localSeen3 = 0b000000000;
                localSeen4 = 0b111100000;
                localSeen5 = 0b111110000;
                localSeen6 = 0b111110000;
                localSeen7 = 0b011110000;
                localSeen8 = 0b001110000;
                updateGlobalVisionSW();
                
                
        loc30 = rc.getLocation().translate(-1, 1);
        if (rc.onTheMap(loc30)) {
           // if (rc.canMove(Direction.NORTH)) passability30 = 0;
            //else passability30 = 1000000;
        } else {
            map30 = null;
            passability30 = 1000000;
        }
        
                
        loc31 = rc.getLocation().translate(0, 1);
        if (rc.onTheMap(loc31)) {
           // if (rc.canMove(Direction.NORTHEAST)) passability31 = 0;
            //else passability31 = 1000000;
        } else {
            map31 = null;
            passability31 = 1000000;
        }
        
                
        loc32 = rc.getLocation().translate(1, 1);
        if (rc.onTheMap(loc32)) {
           // if (rc.canMove(Direction.EAST)) passability32 = 0;
            //else passability32 = 1000000;
        } else {
            map32 = null;
            passability32 = 1000000;
        }
        
                
        loc41 = rc.getLocation().translate(1, 0);
        if (rc.onTheMap(loc41)) {
           // if (rc.canMove(Direction.SOUTHEAST)) passability41 = 0;
            //else passability41 = 1000000;
        } else {
            map41 = null;
            passability41 = 1000000;
        }
        
                
        loc50 = rc.getLocation().translate(1, -1);
        if (rc.onTheMap(loc50)) {
           // if (rc.canMove(Direction.SOUTH)) passability50 = 0;
            //else passability50 = 1000000;
        } else {
            map50 = null;
            passability50 = 1000000;
        }
        
                
                break;
            
                case Direction.WEST:
                localSeen0 = 0b000000000;
                localSeen1 = 0b010000000;
                localSeen2 = 0b111000000;
                localSeen3 = 0b111100000;
                localSeen4 = 0b111100000;
                localSeen5 = 0b111100000;
                localSeen6 = 0b111000000;
                localSeen7 = 0b010000000;
                localSeen8 = 0b000000000;
                updateGlobalVisionW();
                
                
        loc31 = rc.getLocation().translate(0, 1);
        if (rc.onTheMap(loc31)) {
           // if (rc.canMove(Direction.NORTHEAST)) passability31 = 0;
            //else passability31 = 1000000;
        } else {
            map31 = null;
            passability31 = 1000000;
        }
        
                
        loc32 = rc.getLocation().translate(1, 1);
        if (rc.onTheMap(loc32)) {
           // if (rc.canMove(Direction.EAST)) passability32 = 0;
            //else passability32 = 1000000;
        } else {
            map32 = null;
            passability32 = 1000000;
        }
        
                
        loc41 = rc.getLocation().translate(1, 0);
        if (rc.onTheMap(loc41)) {
           // if (rc.canMove(Direction.SOUTHEAST)) passability41 = 0;
            //else passability41 = 1000000;
        } else {
            map41 = null;
            passability41 = 1000000;
        }
        
                
        loc50 = rc.getLocation().translate(1, -1);
        if (rc.onTheMap(loc50)) {
           // if (rc.canMove(Direction.SOUTH)) passability50 = 0;
            //else passability50 = 1000000;
        } else {
            map50 = null;
            passability50 = 1000000;
        }
        
                
        loc49 = rc.getLocation().translate(0, -1);
        if (rc.onTheMap(loc49)) {
           // if (rc.canMove(Direction.SOUTHWEST)) passability49 = 0;
            //else passability49 = 1000000;
        } else {
            map49 = null;
            passability49 = 1000000;
        }
        
                
                break;
            
                case Direction.NORTHWEST:
                localSeen0 = 0b001110000;
                localSeen1 = 0b011110000;
                localSeen2 = 0b111110000;
                localSeen3 = 0b111110000;
                localSeen4 = 0b111100000;
                localSeen5 = 0b000000000;
                localSeen6 = 0b000000000;
                localSeen7 = 0b000000000;
                localSeen8 = 0b000000000;
                updateGlobalVisionNW();
                
                
        loc32 = rc.getLocation().translate(1, 1);
        if (rc.onTheMap(loc32)) {
           // if (rc.canMove(Direction.EAST)) passability32 = 0;
            //else passability32 = 1000000;
        } else {
            map32 = null;
            passability32 = 1000000;
        }
        
                
        loc41 = rc.getLocation().translate(1, 0);
        if (rc.onTheMap(loc41)) {
           // if (rc.canMove(Direction.SOUTHEAST)) passability41 = 0;
            //else passability41 = 1000000;
        } else {
            map41 = null;
            passability41 = 1000000;
        }
        
                
        loc50 = rc.getLocation().translate(1, -1);
        if (rc.onTheMap(loc50)) {
           // if (rc.canMove(Direction.SOUTH)) passability50 = 0;
            //else passability50 = 1000000;
        } else {
            map50 = null;
            passability50 = 1000000;
        }
        
                
        loc49 = rc.getLocation().translate(0, -1);
        if (rc.onTheMap(loc49)) {
           // if (rc.canMove(Direction.SOUTHWEST)) passability49 = 0;
            //else passability49 = 1000000;
        } else {
            map49 = null;
            passability49 = 1000000;
        }
        
                
        loc48 = rc.getLocation().translate(-1, -1);
        if (rc.onTheMap(loc48)) {
           // if (rc.canMove(Direction.WEST)) passability48 = 0;
            //else passability48 = 1000000;
        } else {
            map48 = null;
            passability48 = 1000000;
        }
        
                
                break;
            
            }


        // Update seen, walls
        int topY = rc.getLocation().y + 4;
    
        // Method too large unless we split the switch statement in two
        if (topY <= 30) {
            updateGlobalVisionLo(topY);
        } else {
            updateGlobalVisionHi(topY);
        }
    }


    
    // Function is too large unless we split it up
    private static void updateGlobalVisionN() throws GameActionException {
            
        value40 = 0;
        dir40 = null;
        loc40 = rc.getLocation().translate(0, 0);
        if (rc.onTheMap(loc40)) {
            if (isWall(loc40)) passability40 = 1000000;
            else if(isSeen(loc40)) passability40 = 0;
            else passability40 = 1000000;
            
        } else {
            map40 = null;
            passability40 = 1000000;
        }
        
            
        value31 = 0;
        dir31 = null;
        loc31 = rc.getLocation().translate(0, 1);
        if (rc.onTheMap(loc31)) {map31 = rc.senseMapInfo(loc31);
            if (map31.isWall()) {
                passability31 = 1000000;
                localWall3 |= (1 << 4);
                isDirt31 = 0;
            } else if (map31.isDirt()) {
                //passability31 = 1000000;
                passability31 = 1;
                //passability31 = 0;
                isDirt31 = 1;
            }
            else if (!map31.isPassable()) { // Not sure if this every happens
                passability31 = 1000000;
                isDirt31 = 0;
            } else {
                passability31 = 0;
                isDirt31 = 0;
            }
        } else {
            map31 = null;
            passability31 = 1000000;
        }
        
            
        value39 = 0;
        dir39 = null;
        loc39 = rc.getLocation().translate(-1, 0);
        if (rc.onTheMap(loc39)) {
            if (isWall(loc39)) passability39 = 1000000;
            else if(isSeen(loc39)) passability39 = 0;
            else passability39 = 1000000;
            
        } else {
            map39 = null;
            passability39 = 1000000;
        }
        
            
        value41 = 0;
        dir41 = null;
        loc41 = rc.getLocation().translate(1, 0);
        if (rc.onTheMap(loc41)) {
            if (isWall(loc41)) passability41 = 1000000;
            else if(isSeen(loc41)) passability41 = 0;
            else passability41 = 1000000;
            
        } else {
            map41 = null;
            passability41 = 1000000;
        }
        
            
        value49 = 0;
        dir49 = null;
        loc49 = rc.getLocation().translate(0, -1);
        if (rc.onTheMap(loc49)) {
            if (isWall(loc49)) passability49 = 1000000;
            else if(isSeen(loc49)) passability49 = 0;
            else passability49 = 1000000;
            
        } else {
            map49 = null;
            passability49 = 1000000;
        }
        
            
        value30 = 0;
        dir30 = null;
        loc30 = rc.getLocation().translate(-1, 1);
        if (rc.onTheMap(loc30)) {map30 = rc.senseMapInfo(loc30);
            if (map30.isWall()) {
                passability30 = 1000000;
                localWall3 |= (1 << 5);
                isDirt30 = 0;
            } else if (map30.isDirt()) {
                //passability30 = 1000000;
                passability30 = 1;
                //passability30 = 0;
                isDirt30 = 1;
            }
            else if (!map30.isPassable()) { // Not sure if this every happens
                passability30 = 1000000;
                isDirt30 = 0;
            } else {
                passability30 = 0;
                isDirt30 = 0;
            }
        } else {
            map30 = null;
            passability30 = 1000000;
        }
        
            
        value32 = 0;
        dir32 = null;
        loc32 = rc.getLocation().translate(1, 1);
        if (rc.onTheMap(loc32)) {map32 = rc.senseMapInfo(loc32);
            if (map32.isWall()) {
                passability32 = 1000000;
                localWall3 |= (1 << 3);
                isDirt32 = 0;
            } else if (map32.isDirt()) {
                //passability32 = 1000000;
                passability32 = 1;
                //passability32 = 0;
                isDirt32 = 1;
            }
            else if (!map32.isPassable()) { // Not sure if this every happens
                passability32 = 1000000;
                isDirt32 = 0;
            } else {
                passability32 = 0;
                isDirt32 = 0;
            }
        } else {
            map32 = null;
            passability32 = 1000000;
        }
        
            
        value48 = 0;
        dir48 = null;
        loc48 = rc.getLocation().translate(-1, -1);
        if (rc.onTheMap(loc48)) {
            if (isWall(loc48)) passability48 = 1000000;
            else if(isSeen(loc48)) passability48 = 0;
            else passability48 = 1000000;
            
        } else {
            map48 = null;
            passability48 = 1000000;
        }
        
            
        value50 = 0;
        dir50 = null;
        loc50 = rc.getLocation().translate(1, -1);
        if (rc.onTheMap(loc50)) {
            if (isWall(loc50)) passability50 = 1000000;
            else if(isSeen(loc50)) passability50 = 0;
            else passability50 = 1000000;
            
        } else {
            map50 = null;
            passability50 = 1000000;
        }
        
            
        value22 = 0;
        dir22 = null;
        loc22 = rc.getLocation().translate(0, 2);
        if (rc.onTheMap(loc22)) {map22 = rc.senseMapInfo(loc22);
            if (map22.isWall()) {
                passability22 = 1000000;
                localWall2 |= (1 << 4);
                isDirt22 = 0;
            } else if (map22.isDirt()) {
                //passability22 = 1000000;
                passability22 = 1;
                //passability22 = 0;
                isDirt22 = 1;
            }
            else if (!map22.isPassable()) { // Not sure if this every happens
                passability22 = 1000000;
                isDirt22 = 0;
            } else {
                passability22 = 0;
                isDirt22 = 0;
            }
        } else {
            map22 = null;
            passability22 = 1000000;
        }
        
            
        value38 = 0;
        dir38 = null;
        loc38 = rc.getLocation().translate(-2, 0);
        if (rc.onTheMap(loc38)) {
            if (isWall(loc38)) passability38 = 1000000;
            else if(isSeen(loc38)) passability38 = 0;
            else passability38 = 1000000;
            
        } else {
            map38 = null;
            passability38 = 1000000;
        }
        
            
        value42 = 0;
        dir42 = null;
        loc42 = rc.getLocation().translate(2, 0);
        if (rc.onTheMap(loc42)) {
            if (isWall(loc42)) passability42 = 1000000;
            else if(isSeen(loc42)) passability42 = 0;
            else passability42 = 1000000;
            
        } else {
            map42 = null;
            passability42 = 1000000;
        }
        
            
        value58 = 0;
        dir58 = null;
        loc58 = rc.getLocation().translate(0, -2);
        if (rc.onTheMap(loc58)) {
            if (isWall(loc58)) passability58 = 1000000;
            else if(isSeen(loc58)) passability58 = 0;
            else passability58 = 1000000;
            
        } else {
            map58 = null;
            passability58 = 1000000;
        }
        
            
        value21 = 0;
        dir21 = null;
        loc21 = rc.getLocation().translate(-1, 2);
        if (rc.onTheMap(loc21)) {map21 = rc.senseMapInfo(loc21);
            if (map21.isWall()) {
                passability21 = 1000000;
                localWall2 |= (1 << 5);
                isDirt21 = 0;
            } else if (map21.isDirt()) {
                //passability21 = 1000000;
                passability21 = 1;
                //passability21 = 0;
                isDirt21 = 1;
            }
            else if (!map21.isPassable()) { // Not sure if this every happens
                passability21 = 1000000;
                isDirt21 = 0;
            } else {
                passability21 = 0;
                isDirt21 = 0;
            }
        } else {
            map21 = null;
            passability21 = 1000000;
        }
        
            
        value23 = 0;
        dir23 = null;
        loc23 = rc.getLocation().translate(1, 2);
        if (rc.onTheMap(loc23)) {map23 = rc.senseMapInfo(loc23);
            if (map23.isWall()) {
                passability23 = 1000000;
                localWall2 |= (1 << 3);
                isDirt23 = 0;
            } else if (map23.isDirt()) {
                //passability23 = 1000000;
                passability23 = 1;
                //passability23 = 0;
                isDirt23 = 1;
            }
            else if (!map23.isPassable()) { // Not sure if this every happens
                passability23 = 1000000;
                isDirt23 = 0;
            } else {
                passability23 = 0;
                isDirt23 = 0;
            }
        } else {
            map23 = null;
            passability23 = 1000000;
        }
        
            
        value29 = 0;
        dir29 = null;
        loc29 = rc.getLocation().translate(-2, 1);
        if (rc.onTheMap(loc29)) {
            if (isWall(loc29)) passability29 = 1000000;
            else if(isSeen(loc29)) passability29 = 0;
            else passability29 = 1000000;
            
        } else {
            map29 = null;
            passability29 = 1000000;
        }
        
            
        value33 = 0;
        dir33 = null;
        loc33 = rc.getLocation().translate(2, 1);
        if (rc.onTheMap(loc33)) {
            if (isWall(loc33)) passability33 = 1000000;
            else if(isSeen(loc33)) passability33 = 0;
            else passability33 = 1000000;
            
        } else {
            map33 = null;
            passability33 = 1000000;
        }
        
            
        value47 = 0;
        dir47 = null;
        loc47 = rc.getLocation().translate(-2, -1);
        if (rc.onTheMap(loc47)) {
            if (isWall(loc47)) passability47 = 1000000;
            else if(isSeen(loc47)) passability47 = 0;
            else passability47 = 1000000;
            
        } else {
            map47 = null;
            passability47 = 1000000;
        }
        
            
        value51 = 0;
        dir51 = null;
        loc51 = rc.getLocation().translate(2, -1);
        if (rc.onTheMap(loc51)) {
            if (isWall(loc51)) passability51 = 1000000;
            else if(isSeen(loc51)) passability51 = 0;
            else passability51 = 1000000;
            
        } else {
            map51 = null;
            passability51 = 1000000;
        }
        
            
        value57 = 0;
        dir57 = null;
        loc57 = rc.getLocation().translate(-1, -2);
        if (rc.onTheMap(loc57)) {
            if (isWall(loc57)) passability57 = 1000000;
            else if(isSeen(loc57)) passability57 = 0;
            else passability57 = 1000000;
            
        } else {
            map57 = null;
            passability57 = 1000000;
        }
        
            
        value59 = 0;
        dir59 = null;
        loc59 = rc.getLocation().translate(1, -2);
        if (rc.onTheMap(loc59)) {
            if (isWall(loc59)) passability59 = 1000000;
            else if(isSeen(loc59)) passability59 = 0;
            else passability59 = 1000000;
            
        } else {
            map59 = null;
            passability59 = 1000000;
        }
        
            
        value20 = 0;
        dir20 = null;
        loc20 = rc.getLocation().translate(-2, 2);
        if (rc.onTheMap(loc20)) {map20 = rc.senseMapInfo(loc20);
            if (map20.isWall()) {
                passability20 = 1000000;
                localWall2 |= (1 << 6);
                isDirt20 = 0;
            } else if (map20.isDirt()) {
                //passability20 = 1000000;
                passability20 = 1;
                //passability20 = 0;
                isDirt20 = 1;
            }
            else if (!map20.isPassable()) { // Not sure if this every happens
                passability20 = 1000000;
                isDirt20 = 0;
            } else {
                passability20 = 0;
                isDirt20 = 0;
            }
        } else {
            map20 = null;
            passability20 = 1000000;
        }
        
            
        value24 = 0;
        dir24 = null;
        loc24 = rc.getLocation().translate(2, 2);
        if (rc.onTheMap(loc24)) {map24 = rc.senseMapInfo(loc24);
            if (map24.isWall()) {
                passability24 = 1000000;
                localWall2 |= (1 << 2);
                isDirt24 = 0;
            } else if (map24.isDirt()) {
                //passability24 = 1000000;
                passability24 = 1;
                //passability24 = 0;
                isDirt24 = 1;
            }
            else if (!map24.isPassable()) { // Not sure if this every happens
                passability24 = 1000000;
                isDirt24 = 0;
            } else {
                passability24 = 0;
                isDirt24 = 0;
            }
        } else {
            map24 = null;
            passability24 = 1000000;
        }
        
            
        value56 = 0;
        dir56 = null;
        loc56 = rc.getLocation().translate(-2, -2);
        if (rc.onTheMap(loc56)) {
            if (isWall(loc56)) passability56 = 1000000;
            else if(isSeen(loc56)) passability56 = 0;
            else passability56 = 1000000;
            
        } else {
            map56 = null;
            passability56 = 1000000;
        }
        
            
        value60 = 0;
        dir60 = null;
        loc60 = rc.getLocation().translate(2, -2);
        if (rc.onTheMap(loc60)) {
            if (isWall(loc60)) passability60 = 1000000;
            else if(isSeen(loc60)) passability60 = 0;
            else passability60 = 1000000;
            
        } else {
            map60 = null;
            passability60 = 1000000;
        }
        
            
        value13 = 0;
        dir13 = null;
        loc13 = rc.getLocation().translate(0, 3);
        if (rc.onTheMap(loc13)) {map13 = rc.senseMapInfo(loc13);
            if (map13.isWall()) {
                passability13 = 1000000;
                localWall1 |= (1 << 4);
                isDirt13 = 0;
            } else if (map13.isDirt()) {
                //passability13 = 1000000;
                passability13 = 1;
                //passability13 = 0;
                isDirt13 = 1;
            }
            else if (!map13.isPassable()) { // Not sure if this every happens
                passability13 = 1000000;
                isDirt13 = 0;
            } else {
                passability13 = 0;
                isDirt13 = 0;
            }
        } else {
            map13 = null;
            passability13 = 1000000;
        }
        
            
        value37 = 0;
        dir37 = null;
        loc37 = rc.getLocation().translate(-3, 0);
        if (rc.onTheMap(loc37)) {
            if (isWall(loc37)) passability37 = 1000000;
            else if(isSeen(loc37)) passability37 = 0;
            else passability37 = 1000000;
            
        } else {
            map37 = null;
            passability37 = 1000000;
        }
        
            
        value43 = 0;
        dir43 = null;
        loc43 = rc.getLocation().translate(3, 0);
        if (rc.onTheMap(loc43)) {
            if (isWall(loc43)) passability43 = 1000000;
            else if(isSeen(loc43)) passability43 = 0;
            else passability43 = 1000000;
            
        } else {
            map43 = null;
            passability43 = 1000000;
        }
        
            
        value67 = 0;
        dir67 = null;
        loc67 = rc.getLocation().translate(0, -3);
        if (rc.onTheMap(loc67)) {
            if (isWall(loc67)) passability67 = 1000000;
            else if(isSeen(loc67)) passability67 = 0;
            else passability67 = 1000000;
            
        } else {
            map67 = null;
            passability67 = 1000000;
        }
        
            
        value12 = 0;
        dir12 = null;
        loc12 = rc.getLocation().translate(-1, 3);
        if (rc.onTheMap(loc12)) {map12 = rc.senseMapInfo(loc12);
            if (map12.isWall()) {
                passability12 = 1000000;
                localWall1 |= (1 << 5);
                isDirt12 = 0;
            } else if (map12.isDirt()) {
                //passability12 = 1000000;
                passability12 = 1;
                //passability12 = 0;
                isDirt12 = 1;
            }
            else if (!map12.isPassable()) { // Not sure if this every happens
                passability12 = 1000000;
                isDirt12 = 0;
            } else {
                passability12 = 0;
                isDirt12 = 0;
            }
        } else {
            map12 = null;
            passability12 = 1000000;
        }
        
            
        value14 = 0;
        dir14 = null;
        loc14 = rc.getLocation().translate(1, 3);
        if (rc.onTheMap(loc14)) {map14 = rc.senseMapInfo(loc14);
            if (map14.isWall()) {
                passability14 = 1000000;
                localWall1 |= (1 << 3);
                isDirt14 = 0;
            } else if (map14.isDirt()) {
                //passability14 = 1000000;
                passability14 = 1;
                //passability14 = 0;
                isDirt14 = 1;
            }
            else if (!map14.isPassable()) { // Not sure if this every happens
                passability14 = 1000000;
                isDirt14 = 0;
            } else {
                passability14 = 0;
                isDirt14 = 0;
            }
        } else {
            map14 = null;
            passability14 = 1000000;
        }
        
            
        value28 = 0;
        dir28 = null;
        loc28 = rc.getLocation().translate(-3, 1);
        if (rc.onTheMap(loc28)) {
            if (isWall(loc28)) passability28 = 1000000;
            else if(isSeen(loc28)) passability28 = 0;
            else passability28 = 1000000;
            
        } else {
            map28 = null;
            passability28 = 1000000;
        }
        
            
        value34 = 0;
        dir34 = null;
        loc34 = rc.getLocation().translate(3, 1);
        if (rc.onTheMap(loc34)) {
            if (isWall(loc34)) passability34 = 1000000;
            else if(isSeen(loc34)) passability34 = 0;
            else passability34 = 1000000;
            
        } else {
            map34 = null;
            passability34 = 1000000;
        }
        
            
        value46 = 0;
        dir46 = null;
        loc46 = rc.getLocation().translate(-3, -1);
        if (rc.onTheMap(loc46)) {
            if (isWall(loc46)) passability46 = 1000000;
            else if(isSeen(loc46)) passability46 = 0;
            else passability46 = 1000000;
            
        } else {
            map46 = null;
            passability46 = 1000000;
        }
        
            
        value52 = 0;
        dir52 = null;
        loc52 = rc.getLocation().translate(3, -1);
        if (rc.onTheMap(loc52)) {
            if (isWall(loc52)) passability52 = 1000000;
            else if(isSeen(loc52)) passability52 = 0;
            else passability52 = 1000000;
            
        } else {
            map52 = null;
            passability52 = 1000000;
        }
        
            
        value66 = 0;
        dir66 = null;
        loc66 = rc.getLocation().translate(-1, -3);
        if (rc.onTheMap(loc66)) {
            if (isWall(loc66)) passability66 = 1000000;
            else if(isSeen(loc66)) passability66 = 0;
            else passability66 = 1000000;
            
        } else {
            map66 = null;
            passability66 = 1000000;
        }
        
            
        value68 = 0;
        dir68 = null;
        loc68 = rc.getLocation().translate(1, -3);
        if (rc.onTheMap(loc68)) {
            if (isWall(loc68)) passability68 = 1000000;
            else if(isSeen(loc68)) passability68 = 0;
            else passability68 = 1000000;
            
        } else {
            map68 = null;
            passability68 = 1000000;
        }
        
            
        value11 = 0;
        dir11 = null;
        loc11 = rc.getLocation().translate(-2, 3);
        if (rc.onTheMap(loc11)) {map11 = rc.senseMapInfo(loc11);
            if (map11.isWall()) {
                passability11 = 1000000;
                localWall1 |= (1 << 6);
                isDirt11 = 0;
            } else if (map11.isDirt()) {
                //passability11 = 1000000;
                passability11 = 1;
                //passability11 = 0;
                isDirt11 = 1;
            }
            else if (!map11.isPassable()) { // Not sure if this every happens
                passability11 = 1000000;
                isDirt11 = 0;
            } else {
                passability11 = 0;
                isDirt11 = 0;
            }
        } else {
            map11 = null;
            passability11 = 1000000;
        }
        
            
        value15 = 0;
        dir15 = null;
        loc15 = rc.getLocation().translate(2, 3);
        if (rc.onTheMap(loc15)) {map15 = rc.senseMapInfo(loc15);
            if (map15.isWall()) {
                passability15 = 1000000;
                localWall1 |= (1 << 2);
                isDirt15 = 0;
            } else if (map15.isDirt()) {
                //passability15 = 1000000;
                passability15 = 1;
                //passability15 = 0;
                isDirt15 = 1;
            }
            else if (!map15.isPassable()) { // Not sure if this every happens
                passability15 = 1000000;
                isDirt15 = 0;
            } else {
                passability15 = 0;
                isDirt15 = 0;
            }
        } else {
            map15 = null;
            passability15 = 1000000;
        }
        
            
        value19 = 0;
        dir19 = null;
        loc19 = rc.getLocation().translate(-3, 2);
        if (rc.onTheMap(loc19)) {
            if (isWall(loc19)) passability19 = 1000000;
            else if(isSeen(loc19)) passability19 = 0;
            else passability19 = 1000000;
            
        } else {
            map19 = null;
            passability19 = 1000000;
        }
        
            
        value25 = 0;
        dir25 = null;
        loc25 = rc.getLocation().translate(3, 2);
        if (rc.onTheMap(loc25)) {
            if (isWall(loc25)) passability25 = 1000000;
            else if(isSeen(loc25)) passability25 = 0;
            else passability25 = 1000000;
            
        } else {
            map25 = null;
            passability25 = 1000000;
        }
        
            
        value55 = 0;
        dir55 = null;
        loc55 = rc.getLocation().translate(-3, -2);
        if (rc.onTheMap(loc55)) {
            if (isWall(loc55)) passability55 = 1000000;
            else if(isSeen(loc55)) passability55 = 0;
            else passability55 = 1000000;
            
        } else {
            map55 = null;
            passability55 = 1000000;
        }
        
            
        value61 = 0;
        dir61 = null;
        loc61 = rc.getLocation().translate(3, -2);
        if (rc.onTheMap(loc61)) {
            if (isWall(loc61)) passability61 = 1000000;
            else if(isSeen(loc61)) passability61 = 0;
            else passability61 = 1000000;
            
        } else {
            map61 = null;
            passability61 = 1000000;
        }
        
            
        value65 = 0;
        dir65 = null;
        loc65 = rc.getLocation().translate(-2, -3);
        if (rc.onTheMap(loc65)) {
            if (isWall(loc65)) passability65 = 1000000;
            else if(isSeen(loc65)) passability65 = 0;
            else passability65 = 1000000;
            
        } else {
            map65 = null;
            passability65 = 1000000;
        }
        
            
        value69 = 0;
        dir69 = null;
        loc69 = rc.getLocation().translate(2, -3);
        if (rc.onTheMap(loc69)) {
            if (isWall(loc69)) passability69 = 1000000;
            else if(isSeen(loc69)) passability69 = 0;
            else passability69 = 1000000;
            
        } else {
            map69 = null;
            passability69 = 1000000;
        }
        
            
        value4 = 0;
        dir4 = null;
        loc4 = rc.getLocation().translate(0, 4);
        if (rc.onTheMap(loc4)) {map4 = rc.senseMapInfo(loc4);
            if (map4.isWall()) {
                passability4 = 1000000;
                localWall0 |= (1 << 4);
                isDirt4 = 0;
            } else if (map4.isDirt()) {
                //passability4 = 1000000;
                passability4 = 1;
                //passability4 = 0;
                isDirt4 = 1;
            }
            else if (!map4.isPassable()) { // Not sure if this every happens
                passability4 = 1000000;
                isDirt4 = 0;
            } else {
                passability4 = 0;
                isDirt4 = 0;
            }
        } else {
            map4 = null;
            passability4 = 1000000;
        }
        
            
        value36 = 0;
        dir36 = null;
        loc36 = rc.getLocation().translate(-4, 0);
        if (rc.onTheMap(loc36)) {
            if (isWall(loc36)) passability36 = 1000000;
            else if(isSeen(loc36)) passability36 = 0;
            else passability36 = 1000000;
            
        } else {
            map36 = null;
            passability36 = 1000000;
        }
        
            
        value44 = 0;
        dir44 = null;
        loc44 = rc.getLocation().translate(4, 0);
        if (rc.onTheMap(loc44)) {
            if (isWall(loc44)) passability44 = 1000000;
            else if(isSeen(loc44)) passability44 = 0;
            else passability44 = 1000000;
            
        } else {
            map44 = null;
            passability44 = 1000000;
        }
        
            
        value76 = 0;
        dir76 = null;
        loc76 = rc.getLocation().translate(0, -4);
        if (rc.onTheMap(loc76)) {
            if (isWall(loc76)) passability76 = 1000000;
            else if(isSeen(loc76)) passability76 = 0;
            else passability76 = 1000000;
            
        } else {
            map76 = null;
            passability76 = 1000000;
        }
        
            
        value3 = 0;
        dir3 = null;
        loc3 = rc.getLocation().translate(-1, 4);
        if (rc.onTheMap(loc3)) {map3 = rc.senseMapInfo(loc3);
            if (map3.isWall()) {
                passability3 = 1000000;
                localWall0 |= (1 << 5);
                isDirt3 = 0;
            } else if (map3.isDirt()) {
                //passability3 = 1000000;
                passability3 = 1;
                //passability3 = 0;
                isDirt3 = 1;
            }
            else if (!map3.isPassable()) { // Not sure if this every happens
                passability3 = 1000000;
                isDirt3 = 0;
            } else {
                passability3 = 0;
                isDirt3 = 0;
            }
        } else {
            map3 = null;
            passability3 = 1000000;
        }
        
            
        value5 = 0;
        dir5 = null;
        loc5 = rc.getLocation().translate(1, 4);
        if (rc.onTheMap(loc5)) {map5 = rc.senseMapInfo(loc5);
            if (map5.isWall()) {
                passability5 = 1000000;
                localWall0 |= (1 << 3);
                isDirt5 = 0;
            } else if (map5.isDirt()) {
                //passability5 = 1000000;
                passability5 = 1;
                //passability5 = 0;
                isDirt5 = 1;
            }
            else if (!map5.isPassable()) { // Not sure if this every happens
                passability5 = 1000000;
                isDirt5 = 0;
            } else {
                passability5 = 0;
                isDirt5 = 0;
            }
        } else {
            map5 = null;
            passability5 = 1000000;
        }
        
            
        value27 = 0;
        dir27 = null;
        loc27 = rc.getLocation().translate(-4, 1);
        if (rc.onTheMap(loc27)) {
            if (isWall(loc27)) passability27 = 1000000;
            else if(isSeen(loc27)) passability27 = 0;
            else passability27 = 1000000;
            
        } else {
            map27 = null;
            passability27 = 1000000;
        }
        
            
        value35 = 0;
        dir35 = null;
        loc35 = rc.getLocation().translate(4, 1);
        if (rc.onTheMap(loc35)) {
            if (isWall(loc35)) passability35 = 1000000;
            else if(isSeen(loc35)) passability35 = 0;
            else passability35 = 1000000;
            
        } else {
            map35 = null;
            passability35 = 1000000;
        }
        
            
        value45 = 0;
        dir45 = null;
        loc45 = rc.getLocation().translate(-4, -1);
        if (rc.onTheMap(loc45)) {
            if (isWall(loc45)) passability45 = 1000000;
            else if(isSeen(loc45)) passability45 = 0;
            else passability45 = 1000000;
            
        } else {
            map45 = null;
            passability45 = 1000000;
        }
        
            
        value53 = 0;
        dir53 = null;
        loc53 = rc.getLocation().translate(4, -1);
        if (rc.onTheMap(loc53)) {
            if (isWall(loc53)) passability53 = 1000000;
            else if(isSeen(loc53)) passability53 = 0;
            else passability53 = 1000000;
            
        } else {
            map53 = null;
            passability53 = 1000000;
        }
        
            
        value75 = 0;
        dir75 = null;
        loc75 = rc.getLocation().translate(-1, -4);
        if (rc.onTheMap(loc75)) {
            if (isWall(loc75)) passability75 = 1000000;
            else if(isSeen(loc75)) passability75 = 0;
            else passability75 = 1000000;
            
        } else {
            map75 = null;
            passability75 = 1000000;
        }
        
            
        value77 = 0;
        dir77 = null;
        loc77 = rc.getLocation().translate(1, -4);
        if (rc.onTheMap(loc77)) {
            if (isWall(loc77)) passability77 = 1000000;
            else if(isSeen(loc77)) passability77 = 0;
            else passability77 = 1000000;
            
        } else {
            map77 = null;
            passability77 = 1000000;
        }
        
            
        value10 = 0;
        dir10 = null;
        loc10 = rc.getLocation().translate(-3, 3);
        if (rc.onTheMap(loc10)) {map10 = rc.senseMapInfo(loc10);
            if (map10.isWall()) {
                passability10 = 1000000;
                localWall1 |= (1 << 7);
                isDirt10 = 0;
            } else if (map10.isDirt()) {
                //passability10 = 1000000;
                passability10 = 1;
                //passability10 = 0;
                isDirt10 = 1;
            }
            else if (!map10.isPassable()) { // Not sure if this every happens
                passability10 = 1000000;
                isDirt10 = 0;
            } else {
                passability10 = 0;
                isDirt10 = 0;
            }
        } else {
            map10 = null;
            passability10 = 1000000;
        }
        
            
        value16 = 0;
        dir16 = null;
        loc16 = rc.getLocation().translate(3, 3);
        if (rc.onTheMap(loc16)) {map16 = rc.senseMapInfo(loc16);
            if (map16.isWall()) {
                passability16 = 1000000;
                localWall1 |= (1 << 1);
                isDirt16 = 0;
            } else if (map16.isDirt()) {
                //passability16 = 1000000;
                passability16 = 1;
                //passability16 = 0;
                isDirt16 = 1;
            }
            else if (!map16.isPassable()) { // Not sure if this every happens
                passability16 = 1000000;
                isDirt16 = 0;
            } else {
                passability16 = 0;
                isDirt16 = 0;
            }
        } else {
            map16 = null;
            passability16 = 1000000;
        }
        
            
        value64 = 0;
        dir64 = null;
        loc64 = rc.getLocation().translate(-3, -3);
        if (rc.onTheMap(loc64)) {
            if (isWall(loc64)) passability64 = 1000000;
            else if(isSeen(loc64)) passability64 = 0;
            else passability64 = 1000000;
            
        } else {
            map64 = null;
            passability64 = 1000000;
        }
        
            
        value70 = 0;
        dir70 = null;
        loc70 = rc.getLocation().translate(3, -3);
        if (rc.onTheMap(loc70)) {
            if (isWall(loc70)) passability70 = 1000000;
            else if(isSeen(loc70)) passability70 = 0;
            else passability70 = 1000000;
            
        } else {
            map70 = null;
            passability70 = 1000000;
        }
        
            
        value2 = 0;
        dir2 = null;
        loc2 = rc.getLocation().translate(-2, 4);
        if (rc.onTheMap(loc2)) {map2 = rc.senseMapInfo(loc2);
            if (map2.isWall()) {
                passability2 = 1000000;
                localWall0 |= (1 << 6);
                isDirt2 = 0;
            } else if (map2.isDirt()) {
                //passability2 = 1000000;
                passability2 = 1;
                //passability2 = 0;
                isDirt2 = 1;
            }
            else if (!map2.isPassable()) { // Not sure if this every happens
                passability2 = 1000000;
                isDirt2 = 0;
            } else {
                passability2 = 0;
                isDirt2 = 0;
            }
        } else {
            map2 = null;
            passability2 = 1000000;
        }
        
            
        value6 = 0;
        dir6 = null;
        loc6 = rc.getLocation().translate(2, 4);
        if (rc.onTheMap(loc6)) {map6 = rc.senseMapInfo(loc6);
            if (map6.isWall()) {
                passability6 = 1000000;
                localWall0 |= (1 << 2);
                isDirt6 = 0;
            } else if (map6.isDirt()) {
                //passability6 = 1000000;
                passability6 = 1;
                //passability6 = 0;
                isDirt6 = 1;
            }
            else if (!map6.isPassable()) { // Not sure if this every happens
                passability6 = 1000000;
                isDirt6 = 0;
            } else {
                passability6 = 0;
                isDirt6 = 0;
            }
        } else {
            map6 = null;
            passability6 = 1000000;
        }
        
            
        value18 = 0;
        dir18 = null;
        loc18 = rc.getLocation().translate(-4, 2);
        if (rc.onTheMap(loc18)) {
            if (isWall(loc18)) passability18 = 1000000;
            else if(isSeen(loc18)) passability18 = 0;
            else passability18 = 1000000;
            
        } else {
            map18 = null;
            passability18 = 1000000;
        }
        
            
        value26 = 0;
        dir26 = null;
        loc26 = rc.getLocation().translate(4, 2);
        if (rc.onTheMap(loc26)) {
            if (isWall(loc26)) passability26 = 1000000;
            else if(isSeen(loc26)) passability26 = 0;
            else passability26 = 1000000;
            
        } else {
            map26 = null;
            passability26 = 1000000;
        }
        
            
        value54 = 0;
        dir54 = null;
        loc54 = rc.getLocation().translate(-4, -2);
        if (rc.onTheMap(loc54)) {
            if (isWall(loc54)) passability54 = 1000000;
            else if(isSeen(loc54)) passability54 = 0;
            else passability54 = 1000000;
            
        } else {
            map54 = null;
            passability54 = 1000000;
        }
        
            
        value62 = 0;
        dir62 = null;
        loc62 = rc.getLocation().translate(4, -2);
        if (rc.onTheMap(loc62)) {
            if (isWall(loc62)) passability62 = 1000000;
            else if(isSeen(loc62)) passability62 = 0;
            else passability62 = 1000000;
            
        } else {
            map62 = null;
            passability62 = 1000000;
        }
        
            
        value74 = 0;
        dir74 = null;
        loc74 = rc.getLocation().translate(-2, -4);
        if (rc.onTheMap(loc74)) {
            if (isWall(loc74)) passability74 = 1000000;
            else if(isSeen(loc74)) passability74 = 0;
            else passability74 = 1000000;
            
        } else {
            map74 = null;
            passability74 = 1000000;
        }
        
            
        value78 = 0;
        dir78 = null;
        loc78 = rc.getLocation().translate(2, -4);
        if (rc.onTheMap(loc78)) {
            if (isWall(loc78)) passability78 = 1000000;
            else if(isSeen(loc78)) passability78 = 0;
            else passability78 = 1000000;
            
        } else {
            map78 = null;
            passability78 = 1000000;
        }
        
    }
    
    private static void updateGlobalVisionNE() throws GameActionException {
            
        value40 = 0;
        dir40 = null;
        loc40 = rc.getLocation().translate(0, 0);
        if (rc.onTheMap(loc40)) {map40 = rc.senseMapInfo(loc40);
            if (map40.isWall()) {
                passability40 = 1000000;
                localWall4 |= (1 << 4);
                isDirt40 = 0;
            } else if (map40.isDirt()) {
                //passability40 = 1000000;
                passability40 = 1;
                //passability40 = 0;
                isDirt40 = 1;
            }
            else if (!map40.isPassable()) { // Not sure if this every happens
                passability40 = 1000000;
                isDirt40 = 0;
            } else {
                passability40 = 0;
                isDirt40 = 0;
            }
        } else {
            map40 = null;
            passability40 = 1000000;
        }
        
            
        value31 = 0;
        dir31 = null;
        loc31 = rc.getLocation().translate(0, 1);
        if (rc.onTheMap(loc31)) {map31 = rc.senseMapInfo(loc31);
            if (map31.isWall()) {
                passability31 = 1000000;
                localWall3 |= (1 << 4);
                isDirt31 = 0;
            } else if (map31.isDirt()) {
                //passability31 = 1000000;
                passability31 = 1;
                //passability31 = 0;
                isDirt31 = 1;
            }
            else if (!map31.isPassable()) { // Not sure if this every happens
                passability31 = 1000000;
                isDirt31 = 0;
            } else {
                passability31 = 0;
                isDirt31 = 0;
            }
        } else {
            map31 = null;
            passability31 = 1000000;
        }
        
            
        value39 = 0;
        dir39 = null;
        loc39 = rc.getLocation().translate(-1, 0);
        if (rc.onTheMap(loc39)) {
            if (isWall(loc39)) passability39 = 1000000;
            else if(isSeen(loc39)) passability39 = 0;
            else passability39 = 1000000;
            
        } else {
            map39 = null;
            passability39 = 1000000;
        }
        
            
        value41 = 0;
        dir41 = null;
        loc41 = rc.getLocation().translate(1, 0);
        if (rc.onTheMap(loc41)) {map41 = rc.senseMapInfo(loc41);
            if (map41.isWall()) {
                passability41 = 1000000;
                localWall4 |= (1 << 3);
                isDirt41 = 0;
            } else if (map41.isDirt()) {
                //passability41 = 1000000;
                passability41 = 1;
                //passability41 = 0;
                isDirt41 = 1;
            }
            else if (!map41.isPassable()) { // Not sure if this every happens
                passability41 = 1000000;
                isDirt41 = 0;
            } else {
                passability41 = 0;
                isDirt41 = 0;
            }
        } else {
            map41 = null;
            passability41 = 1000000;
        }
        
            
        value49 = 0;
        dir49 = null;
        loc49 = rc.getLocation().translate(0, -1);
        if (rc.onTheMap(loc49)) {
            if (isWall(loc49)) passability49 = 1000000;
            else if(isSeen(loc49)) passability49 = 0;
            else passability49 = 1000000;
            
        } else {
            map49 = null;
            passability49 = 1000000;
        }
        
            
        value30 = 0;
        dir30 = null;
        loc30 = rc.getLocation().translate(-1, 1);
        if (rc.onTheMap(loc30)) {
            if (isWall(loc30)) passability30 = 1000000;
            else if(isSeen(loc30)) passability30 = 0;
            else passability30 = 1000000;
            
        } else {
            map30 = null;
            passability30 = 1000000;
        }
        
            
        value32 = 0;
        dir32 = null;
        loc32 = rc.getLocation().translate(1, 1);
        if (rc.onTheMap(loc32)) {map32 = rc.senseMapInfo(loc32);
            if (map32.isWall()) {
                passability32 = 1000000;
                localWall3 |= (1 << 3);
                isDirt32 = 0;
            } else if (map32.isDirt()) {
                //passability32 = 1000000;
                passability32 = 1;
                //passability32 = 0;
                isDirt32 = 1;
            }
            else if (!map32.isPassable()) { // Not sure if this every happens
                passability32 = 1000000;
                isDirt32 = 0;
            } else {
                passability32 = 0;
                isDirt32 = 0;
            }
        } else {
            map32 = null;
            passability32 = 1000000;
        }
        
            
        value48 = 0;
        dir48 = null;
        loc48 = rc.getLocation().translate(-1, -1);
        if (rc.onTheMap(loc48)) {
            if (isWall(loc48)) passability48 = 1000000;
            else if(isSeen(loc48)) passability48 = 0;
            else passability48 = 1000000;
            
        } else {
            map48 = null;
            passability48 = 1000000;
        }
        
            
        value50 = 0;
        dir50 = null;
        loc50 = rc.getLocation().translate(1, -1);
        if (rc.onTheMap(loc50)) {
            if (isWall(loc50)) passability50 = 1000000;
            else if(isSeen(loc50)) passability50 = 0;
            else passability50 = 1000000;
            
        } else {
            map50 = null;
            passability50 = 1000000;
        }
        
            
        value22 = 0;
        dir22 = null;
        loc22 = rc.getLocation().translate(0, 2);
        if (rc.onTheMap(loc22)) {map22 = rc.senseMapInfo(loc22);
            if (map22.isWall()) {
                passability22 = 1000000;
                localWall2 |= (1 << 4);
                isDirt22 = 0;
            } else if (map22.isDirt()) {
                //passability22 = 1000000;
                passability22 = 1;
                //passability22 = 0;
                isDirt22 = 1;
            }
            else if (!map22.isPassable()) { // Not sure if this every happens
                passability22 = 1000000;
                isDirt22 = 0;
            } else {
                passability22 = 0;
                isDirt22 = 0;
            }
        } else {
            map22 = null;
            passability22 = 1000000;
        }
        
            
        value38 = 0;
        dir38 = null;
        loc38 = rc.getLocation().translate(-2, 0);
        if (rc.onTheMap(loc38)) {
            if (isWall(loc38)) passability38 = 1000000;
            else if(isSeen(loc38)) passability38 = 0;
            else passability38 = 1000000;
            
        } else {
            map38 = null;
            passability38 = 1000000;
        }
        
            
        value42 = 0;
        dir42 = null;
        loc42 = rc.getLocation().translate(2, 0);
        if (rc.onTheMap(loc42)) {map42 = rc.senseMapInfo(loc42);
            if (map42.isWall()) {
                passability42 = 1000000;
                localWall4 |= (1 << 2);
                isDirt42 = 0;
            } else if (map42.isDirt()) {
                //passability42 = 1000000;
                passability42 = 1;
                //passability42 = 0;
                isDirt42 = 1;
            }
            else if (!map42.isPassable()) { // Not sure if this every happens
                passability42 = 1000000;
                isDirt42 = 0;
            } else {
                passability42 = 0;
                isDirt42 = 0;
            }
        } else {
            map42 = null;
            passability42 = 1000000;
        }
        
            
        value58 = 0;
        dir58 = null;
        loc58 = rc.getLocation().translate(0, -2);
        if (rc.onTheMap(loc58)) {
            if (isWall(loc58)) passability58 = 1000000;
            else if(isSeen(loc58)) passability58 = 0;
            else passability58 = 1000000;
            
        } else {
            map58 = null;
            passability58 = 1000000;
        }
        
            
        value21 = 0;
        dir21 = null;
        loc21 = rc.getLocation().translate(-1, 2);
        if (rc.onTheMap(loc21)) {
            if (isWall(loc21)) passability21 = 1000000;
            else if(isSeen(loc21)) passability21 = 0;
            else passability21 = 1000000;
            
        } else {
            map21 = null;
            passability21 = 1000000;
        }
        
            
        value23 = 0;
        dir23 = null;
        loc23 = rc.getLocation().translate(1, 2);
        if (rc.onTheMap(loc23)) {map23 = rc.senseMapInfo(loc23);
            if (map23.isWall()) {
                passability23 = 1000000;
                localWall2 |= (1 << 3);
                isDirt23 = 0;
            } else if (map23.isDirt()) {
                //passability23 = 1000000;
                passability23 = 1;
                //passability23 = 0;
                isDirt23 = 1;
            }
            else if (!map23.isPassable()) { // Not sure if this every happens
                passability23 = 1000000;
                isDirt23 = 0;
            } else {
                passability23 = 0;
                isDirt23 = 0;
            }
        } else {
            map23 = null;
            passability23 = 1000000;
        }
        
            
        value29 = 0;
        dir29 = null;
        loc29 = rc.getLocation().translate(-2, 1);
        if (rc.onTheMap(loc29)) {
            if (isWall(loc29)) passability29 = 1000000;
            else if(isSeen(loc29)) passability29 = 0;
            else passability29 = 1000000;
            
        } else {
            map29 = null;
            passability29 = 1000000;
        }
        
            
        value33 = 0;
        dir33 = null;
        loc33 = rc.getLocation().translate(2, 1);
        if (rc.onTheMap(loc33)) {map33 = rc.senseMapInfo(loc33);
            if (map33.isWall()) {
                passability33 = 1000000;
                localWall3 |= (1 << 2);
                isDirt33 = 0;
            } else if (map33.isDirt()) {
                //passability33 = 1000000;
                passability33 = 1;
                //passability33 = 0;
                isDirt33 = 1;
            }
            else if (!map33.isPassable()) { // Not sure if this every happens
                passability33 = 1000000;
                isDirt33 = 0;
            } else {
                passability33 = 0;
                isDirt33 = 0;
            }
        } else {
            map33 = null;
            passability33 = 1000000;
        }
        
            
        value47 = 0;
        dir47 = null;
        loc47 = rc.getLocation().translate(-2, -1);
        if (rc.onTheMap(loc47)) {
            if (isWall(loc47)) passability47 = 1000000;
            else if(isSeen(loc47)) passability47 = 0;
            else passability47 = 1000000;
            
        } else {
            map47 = null;
            passability47 = 1000000;
        }
        
            
        value51 = 0;
        dir51 = null;
        loc51 = rc.getLocation().translate(2, -1);
        if (rc.onTheMap(loc51)) {
            if (isWall(loc51)) passability51 = 1000000;
            else if(isSeen(loc51)) passability51 = 0;
            else passability51 = 1000000;
            
        } else {
            map51 = null;
            passability51 = 1000000;
        }
        
            
        value57 = 0;
        dir57 = null;
        loc57 = rc.getLocation().translate(-1, -2);
        if (rc.onTheMap(loc57)) {
            if (isWall(loc57)) passability57 = 1000000;
            else if(isSeen(loc57)) passability57 = 0;
            else passability57 = 1000000;
            
        } else {
            map57 = null;
            passability57 = 1000000;
        }
        
            
        value59 = 0;
        dir59 = null;
        loc59 = rc.getLocation().translate(1, -2);
        if (rc.onTheMap(loc59)) {
            if (isWall(loc59)) passability59 = 1000000;
            else if(isSeen(loc59)) passability59 = 0;
            else passability59 = 1000000;
            
        } else {
            map59 = null;
            passability59 = 1000000;
        }
        
            
        value20 = 0;
        dir20 = null;
        loc20 = rc.getLocation().translate(-2, 2);
        if (rc.onTheMap(loc20)) {
            if (isWall(loc20)) passability20 = 1000000;
            else if(isSeen(loc20)) passability20 = 0;
            else passability20 = 1000000;
            
        } else {
            map20 = null;
            passability20 = 1000000;
        }
        
            
        value24 = 0;
        dir24 = null;
        loc24 = rc.getLocation().translate(2, 2);
        if (rc.onTheMap(loc24)) {map24 = rc.senseMapInfo(loc24);
            if (map24.isWall()) {
                passability24 = 1000000;
                localWall2 |= (1 << 2);
                isDirt24 = 0;
            } else if (map24.isDirt()) {
                //passability24 = 1000000;
                passability24 = 1;
                //passability24 = 0;
                isDirt24 = 1;
            }
            else if (!map24.isPassable()) { // Not sure if this every happens
                passability24 = 1000000;
                isDirt24 = 0;
            } else {
                passability24 = 0;
                isDirt24 = 0;
            }
        } else {
            map24 = null;
            passability24 = 1000000;
        }
        
            
        value56 = 0;
        dir56 = null;
        loc56 = rc.getLocation().translate(-2, -2);
        if (rc.onTheMap(loc56)) {
            if (isWall(loc56)) passability56 = 1000000;
            else if(isSeen(loc56)) passability56 = 0;
            else passability56 = 1000000;
            
        } else {
            map56 = null;
            passability56 = 1000000;
        }
        
            
        value60 = 0;
        dir60 = null;
        loc60 = rc.getLocation().translate(2, -2);
        if (rc.onTheMap(loc60)) {
            if (isWall(loc60)) passability60 = 1000000;
            else if(isSeen(loc60)) passability60 = 0;
            else passability60 = 1000000;
            
        } else {
            map60 = null;
            passability60 = 1000000;
        }
        
            
        value13 = 0;
        dir13 = null;
        loc13 = rc.getLocation().translate(0, 3);
        if (rc.onTheMap(loc13)) {map13 = rc.senseMapInfo(loc13);
            if (map13.isWall()) {
                passability13 = 1000000;
                localWall1 |= (1 << 4);
                isDirt13 = 0;
            } else if (map13.isDirt()) {
                //passability13 = 1000000;
                passability13 = 1;
                //passability13 = 0;
                isDirt13 = 1;
            }
            else if (!map13.isPassable()) { // Not sure if this every happens
                passability13 = 1000000;
                isDirt13 = 0;
            } else {
                passability13 = 0;
                isDirt13 = 0;
            }
        } else {
            map13 = null;
            passability13 = 1000000;
        }
        
            
        value37 = 0;
        dir37 = null;
        loc37 = rc.getLocation().translate(-3, 0);
        if (rc.onTheMap(loc37)) {
            if (isWall(loc37)) passability37 = 1000000;
            else if(isSeen(loc37)) passability37 = 0;
            else passability37 = 1000000;
            
        } else {
            map37 = null;
            passability37 = 1000000;
        }
        
            
        value43 = 0;
        dir43 = null;
        loc43 = rc.getLocation().translate(3, 0);
        if (rc.onTheMap(loc43)) {map43 = rc.senseMapInfo(loc43);
            if (map43.isWall()) {
                passability43 = 1000000;
                localWall4 |= (1 << 1);
                isDirt43 = 0;
            } else if (map43.isDirt()) {
                //passability43 = 1000000;
                passability43 = 1;
                //passability43 = 0;
                isDirt43 = 1;
            }
            else if (!map43.isPassable()) { // Not sure if this every happens
                passability43 = 1000000;
                isDirt43 = 0;
            } else {
                passability43 = 0;
                isDirt43 = 0;
            }
        } else {
            map43 = null;
            passability43 = 1000000;
        }
        
            
        value67 = 0;
        dir67 = null;
        loc67 = rc.getLocation().translate(0, -3);
        if (rc.onTheMap(loc67)) {
            if (isWall(loc67)) passability67 = 1000000;
            else if(isSeen(loc67)) passability67 = 0;
            else passability67 = 1000000;
            
        } else {
            map67 = null;
            passability67 = 1000000;
        }
        
            
        value12 = 0;
        dir12 = null;
        loc12 = rc.getLocation().translate(-1, 3);
        if (rc.onTheMap(loc12)) {
            if (isWall(loc12)) passability12 = 1000000;
            else if(isSeen(loc12)) passability12 = 0;
            else passability12 = 1000000;
            
        } else {
            map12 = null;
            passability12 = 1000000;
        }
        
            
        value14 = 0;
        dir14 = null;
        loc14 = rc.getLocation().translate(1, 3);
        if (rc.onTheMap(loc14)) {map14 = rc.senseMapInfo(loc14);
            if (map14.isWall()) {
                passability14 = 1000000;
                localWall1 |= (1 << 3);
                isDirt14 = 0;
            } else if (map14.isDirt()) {
                //passability14 = 1000000;
                passability14 = 1;
                //passability14 = 0;
                isDirt14 = 1;
            }
            else if (!map14.isPassable()) { // Not sure if this every happens
                passability14 = 1000000;
                isDirt14 = 0;
            } else {
                passability14 = 0;
                isDirt14 = 0;
            }
        } else {
            map14 = null;
            passability14 = 1000000;
        }
        
            
        value28 = 0;
        dir28 = null;
        loc28 = rc.getLocation().translate(-3, 1);
        if (rc.onTheMap(loc28)) {
            if (isWall(loc28)) passability28 = 1000000;
            else if(isSeen(loc28)) passability28 = 0;
            else passability28 = 1000000;
            
        } else {
            map28 = null;
            passability28 = 1000000;
        }
        
            
        value34 = 0;
        dir34 = null;
        loc34 = rc.getLocation().translate(3, 1);
        if (rc.onTheMap(loc34)) {map34 = rc.senseMapInfo(loc34);
            if (map34.isWall()) {
                passability34 = 1000000;
                localWall3 |= (1 << 1);
                isDirt34 = 0;
            } else if (map34.isDirt()) {
                //passability34 = 1000000;
                passability34 = 1;
                //passability34 = 0;
                isDirt34 = 1;
            }
            else if (!map34.isPassable()) { // Not sure if this every happens
                passability34 = 1000000;
                isDirt34 = 0;
            } else {
                passability34 = 0;
                isDirt34 = 0;
            }
        } else {
            map34 = null;
            passability34 = 1000000;
        }
        
            
        value46 = 0;
        dir46 = null;
        loc46 = rc.getLocation().translate(-3, -1);
        if (rc.onTheMap(loc46)) {
            if (isWall(loc46)) passability46 = 1000000;
            else if(isSeen(loc46)) passability46 = 0;
            else passability46 = 1000000;
            
        } else {
            map46 = null;
            passability46 = 1000000;
        }
        
            
        value52 = 0;
        dir52 = null;
        loc52 = rc.getLocation().translate(3, -1);
        if (rc.onTheMap(loc52)) {
            if (isWall(loc52)) passability52 = 1000000;
            else if(isSeen(loc52)) passability52 = 0;
            else passability52 = 1000000;
            
        } else {
            map52 = null;
            passability52 = 1000000;
        }
        
            
        value66 = 0;
        dir66 = null;
        loc66 = rc.getLocation().translate(-1, -3);
        if (rc.onTheMap(loc66)) {
            if (isWall(loc66)) passability66 = 1000000;
            else if(isSeen(loc66)) passability66 = 0;
            else passability66 = 1000000;
            
        } else {
            map66 = null;
            passability66 = 1000000;
        }
        
            
        value68 = 0;
        dir68 = null;
        loc68 = rc.getLocation().translate(1, -3);
        if (rc.onTheMap(loc68)) {
            if (isWall(loc68)) passability68 = 1000000;
            else if(isSeen(loc68)) passability68 = 0;
            else passability68 = 1000000;
            
        } else {
            map68 = null;
            passability68 = 1000000;
        }
        
            
        value11 = 0;
        dir11 = null;
        loc11 = rc.getLocation().translate(-2, 3);
        if (rc.onTheMap(loc11)) {
            if (isWall(loc11)) passability11 = 1000000;
            else if(isSeen(loc11)) passability11 = 0;
            else passability11 = 1000000;
            
        } else {
            map11 = null;
            passability11 = 1000000;
        }
        
            
        value15 = 0;
        dir15 = null;
        loc15 = rc.getLocation().translate(2, 3);
        if (rc.onTheMap(loc15)) {map15 = rc.senseMapInfo(loc15);
            if (map15.isWall()) {
                passability15 = 1000000;
                localWall1 |= (1 << 2);
                isDirt15 = 0;
            } else if (map15.isDirt()) {
                //passability15 = 1000000;
                passability15 = 1;
                //passability15 = 0;
                isDirt15 = 1;
            }
            else if (!map15.isPassable()) { // Not sure if this every happens
                passability15 = 1000000;
                isDirt15 = 0;
            } else {
                passability15 = 0;
                isDirt15 = 0;
            }
        } else {
            map15 = null;
            passability15 = 1000000;
        }
        
            
        value19 = 0;
        dir19 = null;
        loc19 = rc.getLocation().translate(-3, 2);
        if (rc.onTheMap(loc19)) {
            if (isWall(loc19)) passability19 = 1000000;
            else if(isSeen(loc19)) passability19 = 0;
            else passability19 = 1000000;
            
        } else {
            map19 = null;
            passability19 = 1000000;
        }
        
            
        value25 = 0;
        dir25 = null;
        loc25 = rc.getLocation().translate(3, 2);
        if (rc.onTheMap(loc25)) {map25 = rc.senseMapInfo(loc25);
            if (map25.isWall()) {
                passability25 = 1000000;
                localWall2 |= (1 << 1);
                isDirt25 = 0;
            } else if (map25.isDirt()) {
                //passability25 = 1000000;
                passability25 = 1;
                //passability25 = 0;
                isDirt25 = 1;
            }
            else if (!map25.isPassable()) { // Not sure if this every happens
                passability25 = 1000000;
                isDirt25 = 0;
            } else {
                passability25 = 0;
                isDirt25 = 0;
            }
        } else {
            map25 = null;
            passability25 = 1000000;
        }
        
            
        value55 = 0;
        dir55 = null;
        loc55 = rc.getLocation().translate(-3, -2);
        if (rc.onTheMap(loc55)) {
            if (isWall(loc55)) passability55 = 1000000;
            else if(isSeen(loc55)) passability55 = 0;
            else passability55 = 1000000;
            
        } else {
            map55 = null;
            passability55 = 1000000;
        }
        
            
        value61 = 0;
        dir61 = null;
        loc61 = rc.getLocation().translate(3, -2);
        if (rc.onTheMap(loc61)) {
            if (isWall(loc61)) passability61 = 1000000;
            else if(isSeen(loc61)) passability61 = 0;
            else passability61 = 1000000;
            
        } else {
            map61 = null;
            passability61 = 1000000;
        }
        
            
        value65 = 0;
        dir65 = null;
        loc65 = rc.getLocation().translate(-2, -3);
        if (rc.onTheMap(loc65)) {
            if (isWall(loc65)) passability65 = 1000000;
            else if(isSeen(loc65)) passability65 = 0;
            else passability65 = 1000000;
            
        } else {
            map65 = null;
            passability65 = 1000000;
        }
        
            
        value69 = 0;
        dir69 = null;
        loc69 = rc.getLocation().translate(2, -3);
        if (rc.onTheMap(loc69)) {
            if (isWall(loc69)) passability69 = 1000000;
            else if(isSeen(loc69)) passability69 = 0;
            else passability69 = 1000000;
            
        } else {
            map69 = null;
            passability69 = 1000000;
        }
        
            
        value4 = 0;
        dir4 = null;
        loc4 = rc.getLocation().translate(0, 4);
        if (rc.onTheMap(loc4)) {map4 = rc.senseMapInfo(loc4);
            if (map4.isWall()) {
                passability4 = 1000000;
                localWall0 |= (1 << 4);
                isDirt4 = 0;
            } else if (map4.isDirt()) {
                //passability4 = 1000000;
                passability4 = 1;
                //passability4 = 0;
                isDirt4 = 1;
            }
            else if (!map4.isPassable()) { // Not sure if this every happens
                passability4 = 1000000;
                isDirt4 = 0;
            } else {
                passability4 = 0;
                isDirt4 = 0;
            }
        } else {
            map4 = null;
            passability4 = 1000000;
        }
        
            
        value36 = 0;
        dir36 = null;
        loc36 = rc.getLocation().translate(-4, 0);
        if (rc.onTheMap(loc36)) {
            if (isWall(loc36)) passability36 = 1000000;
            else if(isSeen(loc36)) passability36 = 0;
            else passability36 = 1000000;
            
        } else {
            map36 = null;
            passability36 = 1000000;
        }
        
            
        value44 = 0;
        dir44 = null;
        loc44 = rc.getLocation().translate(4, 0);
        if (rc.onTheMap(loc44)) {map44 = rc.senseMapInfo(loc44);
            if (map44.isWall()) {
                passability44 = 1000000;
                localWall4 |= (1 << 0);
                isDirt44 = 0;
            } else if (map44.isDirt()) {
                //passability44 = 1000000;
                passability44 = 1;
                //passability44 = 0;
                isDirt44 = 1;
            }
            else if (!map44.isPassable()) { // Not sure if this every happens
                passability44 = 1000000;
                isDirt44 = 0;
            } else {
                passability44 = 0;
                isDirt44 = 0;
            }
        } else {
            map44 = null;
            passability44 = 1000000;
        }
        
            
        value76 = 0;
        dir76 = null;
        loc76 = rc.getLocation().translate(0, -4);
        if (rc.onTheMap(loc76)) {
            if (isWall(loc76)) passability76 = 1000000;
            else if(isSeen(loc76)) passability76 = 0;
            else passability76 = 1000000;
            
        } else {
            map76 = null;
            passability76 = 1000000;
        }
        
            
        value3 = 0;
        dir3 = null;
        loc3 = rc.getLocation().translate(-1, 4);
        if (rc.onTheMap(loc3)) {
            if (isWall(loc3)) passability3 = 1000000;
            else if(isSeen(loc3)) passability3 = 0;
            else passability3 = 1000000;
            
        } else {
            map3 = null;
            passability3 = 1000000;
        }
        
            
        value5 = 0;
        dir5 = null;
        loc5 = rc.getLocation().translate(1, 4);
        if (rc.onTheMap(loc5)) {map5 = rc.senseMapInfo(loc5);
            if (map5.isWall()) {
                passability5 = 1000000;
                localWall0 |= (1 << 3);
                isDirt5 = 0;
            } else if (map5.isDirt()) {
                //passability5 = 1000000;
                passability5 = 1;
                //passability5 = 0;
                isDirt5 = 1;
            }
            else if (!map5.isPassable()) { // Not sure if this every happens
                passability5 = 1000000;
                isDirt5 = 0;
            } else {
                passability5 = 0;
                isDirt5 = 0;
            }
        } else {
            map5 = null;
            passability5 = 1000000;
        }
        
            
        value27 = 0;
        dir27 = null;
        loc27 = rc.getLocation().translate(-4, 1);
        if (rc.onTheMap(loc27)) {
            if (isWall(loc27)) passability27 = 1000000;
            else if(isSeen(loc27)) passability27 = 0;
            else passability27 = 1000000;
            
        } else {
            map27 = null;
            passability27 = 1000000;
        }
        
            
        value35 = 0;
        dir35 = null;
        loc35 = rc.getLocation().translate(4, 1);
        if (rc.onTheMap(loc35)) {map35 = rc.senseMapInfo(loc35);
            if (map35.isWall()) {
                passability35 = 1000000;
                localWall3 |= (1 << 0);
                isDirt35 = 0;
            } else if (map35.isDirt()) {
                //passability35 = 1000000;
                passability35 = 1;
                //passability35 = 0;
                isDirt35 = 1;
            }
            else if (!map35.isPassable()) { // Not sure if this every happens
                passability35 = 1000000;
                isDirt35 = 0;
            } else {
                passability35 = 0;
                isDirt35 = 0;
            }
        } else {
            map35 = null;
            passability35 = 1000000;
        }
        
            
        value45 = 0;
        dir45 = null;
        loc45 = rc.getLocation().translate(-4, -1);
        if (rc.onTheMap(loc45)) {
            if (isWall(loc45)) passability45 = 1000000;
            else if(isSeen(loc45)) passability45 = 0;
            else passability45 = 1000000;
            
        } else {
            map45 = null;
            passability45 = 1000000;
        }
        
            
        value53 = 0;
        dir53 = null;
        loc53 = rc.getLocation().translate(4, -1);
        if (rc.onTheMap(loc53)) {
            if (isWall(loc53)) passability53 = 1000000;
            else if(isSeen(loc53)) passability53 = 0;
            else passability53 = 1000000;
            
        } else {
            map53 = null;
            passability53 = 1000000;
        }
        
            
        value75 = 0;
        dir75 = null;
        loc75 = rc.getLocation().translate(-1, -4);
        if (rc.onTheMap(loc75)) {
            if (isWall(loc75)) passability75 = 1000000;
            else if(isSeen(loc75)) passability75 = 0;
            else passability75 = 1000000;
            
        } else {
            map75 = null;
            passability75 = 1000000;
        }
        
            
        value77 = 0;
        dir77 = null;
        loc77 = rc.getLocation().translate(1, -4);
        if (rc.onTheMap(loc77)) {
            if (isWall(loc77)) passability77 = 1000000;
            else if(isSeen(loc77)) passability77 = 0;
            else passability77 = 1000000;
            
        } else {
            map77 = null;
            passability77 = 1000000;
        }
        
            
        value10 = 0;
        dir10 = null;
        loc10 = rc.getLocation().translate(-3, 3);
        if (rc.onTheMap(loc10)) {
            if (isWall(loc10)) passability10 = 1000000;
            else if(isSeen(loc10)) passability10 = 0;
            else passability10 = 1000000;
            
        } else {
            map10 = null;
            passability10 = 1000000;
        }
        
            
        value16 = 0;
        dir16 = null;
        loc16 = rc.getLocation().translate(3, 3);
        if (rc.onTheMap(loc16)) {map16 = rc.senseMapInfo(loc16);
            if (map16.isWall()) {
                passability16 = 1000000;
                localWall1 |= (1 << 1);
                isDirt16 = 0;
            } else if (map16.isDirt()) {
                //passability16 = 1000000;
                passability16 = 1;
                //passability16 = 0;
                isDirt16 = 1;
            }
            else if (!map16.isPassable()) { // Not sure if this every happens
                passability16 = 1000000;
                isDirt16 = 0;
            } else {
                passability16 = 0;
                isDirt16 = 0;
            }
        } else {
            map16 = null;
            passability16 = 1000000;
        }
        
            
        value64 = 0;
        dir64 = null;
        loc64 = rc.getLocation().translate(-3, -3);
        if (rc.onTheMap(loc64)) {
            if (isWall(loc64)) passability64 = 1000000;
            else if(isSeen(loc64)) passability64 = 0;
            else passability64 = 1000000;
            
        } else {
            map64 = null;
            passability64 = 1000000;
        }
        
            
        value70 = 0;
        dir70 = null;
        loc70 = rc.getLocation().translate(3, -3);
        if (rc.onTheMap(loc70)) {
            if (isWall(loc70)) passability70 = 1000000;
            else if(isSeen(loc70)) passability70 = 0;
            else passability70 = 1000000;
            
        } else {
            map70 = null;
            passability70 = 1000000;
        }
        
            
        value2 = 0;
        dir2 = null;
        loc2 = rc.getLocation().translate(-2, 4);
        if (rc.onTheMap(loc2)) {
            if (isWall(loc2)) passability2 = 1000000;
            else if(isSeen(loc2)) passability2 = 0;
            else passability2 = 1000000;
            
        } else {
            map2 = null;
            passability2 = 1000000;
        }
        
            
        value6 = 0;
        dir6 = null;
        loc6 = rc.getLocation().translate(2, 4);
        if (rc.onTheMap(loc6)) {map6 = rc.senseMapInfo(loc6);
            if (map6.isWall()) {
                passability6 = 1000000;
                localWall0 |= (1 << 2);
                isDirt6 = 0;
            } else if (map6.isDirt()) {
                //passability6 = 1000000;
                passability6 = 1;
                //passability6 = 0;
                isDirt6 = 1;
            }
            else if (!map6.isPassable()) { // Not sure if this every happens
                passability6 = 1000000;
                isDirt6 = 0;
            } else {
                passability6 = 0;
                isDirt6 = 0;
            }
        } else {
            map6 = null;
            passability6 = 1000000;
        }
        
            
        value18 = 0;
        dir18 = null;
        loc18 = rc.getLocation().translate(-4, 2);
        if (rc.onTheMap(loc18)) {
            if (isWall(loc18)) passability18 = 1000000;
            else if(isSeen(loc18)) passability18 = 0;
            else passability18 = 1000000;
            
        } else {
            map18 = null;
            passability18 = 1000000;
        }
        
            
        value26 = 0;
        dir26 = null;
        loc26 = rc.getLocation().translate(4, 2);
        if (rc.onTheMap(loc26)) {map26 = rc.senseMapInfo(loc26);
            if (map26.isWall()) {
                passability26 = 1000000;
                localWall2 |= (1 << 0);
                isDirt26 = 0;
            } else if (map26.isDirt()) {
                //passability26 = 1000000;
                passability26 = 1;
                //passability26 = 0;
                isDirt26 = 1;
            }
            else if (!map26.isPassable()) { // Not sure if this every happens
                passability26 = 1000000;
                isDirt26 = 0;
            } else {
                passability26 = 0;
                isDirt26 = 0;
            }
        } else {
            map26 = null;
            passability26 = 1000000;
        }
        
            
        value54 = 0;
        dir54 = null;
        loc54 = rc.getLocation().translate(-4, -2);
        if (rc.onTheMap(loc54)) {
            if (isWall(loc54)) passability54 = 1000000;
            else if(isSeen(loc54)) passability54 = 0;
            else passability54 = 1000000;
            
        } else {
            map54 = null;
            passability54 = 1000000;
        }
        
            
        value62 = 0;
        dir62 = null;
        loc62 = rc.getLocation().translate(4, -2);
        if (rc.onTheMap(loc62)) {
            if (isWall(loc62)) passability62 = 1000000;
            else if(isSeen(loc62)) passability62 = 0;
            else passability62 = 1000000;
            
        } else {
            map62 = null;
            passability62 = 1000000;
        }
        
            
        value74 = 0;
        dir74 = null;
        loc74 = rc.getLocation().translate(-2, -4);
        if (rc.onTheMap(loc74)) {
            if (isWall(loc74)) passability74 = 1000000;
            else if(isSeen(loc74)) passability74 = 0;
            else passability74 = 1000000;
            
        } else {
            map74 = null;
            passability74 = 1000000;
        }
        
            
        value78 = 0;
        dir78 = null;
        loc78 = rc.getLocation().translate(2, -4);
        if (rc.onTheMap(loc78)) {
            if (isWall(loc78)) passability78 = 1000000;
            else if(isSeen(loc78)) passability78 = 0;
            else passability78 = 1000000;
            
        } else {
            map78 = null;
            passability78 = 1000000;
        }
        
    }
    
    private static void updateGlobalVisionE() throws GameActionException {
            
        value40 = 0;
        dir40 = null;
        loc40 = rc.getLocation().translate(0, 0);
        if (rc.onTheMap(loc40)) {map40 = rc.senseMapInfo(loc40);
            if (map40.isWall()) {
                passability40 = 1000000;
                localWall4 |= (1 << 4);
                isDirt40 = 0;
            } else if (map40.isDirt()) {
                //passability40 = 1000000;
                passability40 = 1;
                //passability40 = 0;
                isDirt40 = 1;
            }
            else if (!map40.isPassable()) { // Not sure if this every happens
                passability40 = 1000000;
                isDirt40 = 0;
            } else {
                passability40 = 0;
                isDirt40 = 0;
            }
        } else {
            map40 = null;
            passability40 = 1000000;
        }
        
            
        value31 = 0;
        dir31 = null;
        loc31 = rc.getLocation().translate(0, 1);
        if (rc.onTheMap(loc31)) {
            if (isWall(loc31)) passability31 = 1000000;
            else if(isSeen(loc31)) passability31 = 0;
            else passability31 = 1000000;
            
        } else {
            map31 = null;
            passability31 = 1000000;
        }
        
            
        value39 = 0;
        dir39 = null;
        loc39 = rc.getLocation().translate(-1, 0);
        if (rc.onTheMap(loc39)) {
            if (isWall(loc39)) passability39 = 1000000;
            else if(isSeen(loc39)) passability39 = 0;
            else passability39 = 1000000;
            
        } else {
            map39 = null;
            passability39 = 1000000;
        }
        
            
        value41 = 0;
        dir41 = null;
        loc41 = rc.getLocation().translate(1, 0);
        if (rc.onTheMap(loc41)) {map41 = rc.senseMapInfo(loc41);
            if (map41.isWall()) {
                passability41 = 1000000;
                localWall4 |= (1 << 3);
                isDirt41 = 0;
            } else if (map41.isDirt()) {
                //passability41 = 1000000;
                passability41 = 1;
                //passability41 = 0;
                isDirt41 = 1;
            }
            else if (!map41.isPassable()) { // Not sure if this every happens
                passability41 = 1000000;
                isDirt41 = 0;
            } else {
                passability41 = 0;
                isDirt41 = 0;
            }
        } else {
            map41 = null;
            passability41 = 1000000;
        }
        
            
        value49 = 0;
        dir49 = null;
        loc49 = rc.getLocation().translate(0, -1);
        if (rc.onTheMap(loc49)) {
            if (isWall(loc49)) passability49 = 1000000;
            else if(isSeen(loc49)) passability49 = 0;
            else passability49 = 1000000;
            
        } else {
            map49 = null;
            passability49 = 1000000;
        }
        
            
        value30 = 0;
        dir30 = null;
        loc30 = rc.getLocation().translate(-1, 1);
        if (rc.onTheMap(loc30)) {
            if (isWall(loc30)) passability30 = 1000000;
            else if(isSeen(loc30)) passability30 = 0;
            else passability30 = 1000000;
            
        } else {
            map30 = null;
            passability30 = 1000000;
        }
        
            
        value32 = 0;
        dir32 = null;
        loc32 = rc.getLocation().translate(1, 1);
        if (rc.onTheMap(loc32)) {map32 = rc.senseMapInfo(loc32);
            if (map32.isWall()) {
                passability32 = 1000000;
                localWall3 |= (1 << 3);
                isDirt32 = 0;
            } else if (map32.isDirt()) {
                //passability32 = 1000000;
                passability32 = 1;
                //passability32 = 0;
                isDirt32 = 1;
            }
            else if (!map32.isPassable()) { // Not sure if this every happens
                passability32 = 1000000;
                isDirt32 = 0;
            } else {
                passability32 = 0;
                isDirt32 = 0;
            }
        } else {
            map32 = null;
            passability32 = 1000000;
        }
        
            
        value48 = 0;
        dir48 = null;
        loc48 = rc.getLocation().translate(-1, -1);
        if (rc.onTheMap(loc48)) {
            if (isWall(loc48)) passability48 = 1000000;
            else if(isSeen(loc48)) passability48 = 0;
            else passability48 = 1000000;
            
        } else {
            map48 = null;
            passability48 = 1000000;
        }
        
            
        value50 = 0;
        dir50 = null;
        loc50 = rc.getLocation().translate(1, -1);
        if (rc.onTheMap(loc50)) {map50 = rc.senseMapInfo(loc50);
            if (map50.isWall()) {
                passability50 = 1000000;
                localWall5 |= (1 << 3);
                isDirt50 = 0;
            } else if (map50.isDirt()) {
                //passability50 = 1000000;
                passability50 = 1;
                //passability50 = 0;
                isDirt50 = 1;
            }
            else if (!map50.isPassable()) { // Not sure if this every happens
                passability50 = 1000000;
                isDirt50 = 0;
            } else {
                passability50 = 0;
                isDirt50 = 0;
            }
        } else {
            map50 = null;
            passability50 = 1000000;
        }
        
            
        value22 = 0;
        dir22 = null;
        loc22 = rc.getLocation().translate(0, 2);
        if (rc.onTheMap(loc22)) {
            if (isWall(loc22)) passability22 = 1000000;
            else if(isSeen(loc22)) passability22 = 0;
            else passability22 = 1000000;
            
        } else {
            map22 = null;
            passability22 = 1000000;
        }
        
            
        value38 = 0;
        dir38 = null;
        loc38 = rc.getLocation().translate(-2, 0);
        if (rc.onTheMap(loc38)) {
            if (isWall(loc38)) passability38 = 1000000;
            else if(isSeen(loc38)) passability38 = 0;
            else passability38 = 1000000;
            
        } else {
            map38 = null;
            passability38 = 1000000;
        }
        
            
        value42 = 0;
        dir42 = null;
        loc42 = rc.getLocation().translate(2, 0);
        if (rc.onTheMap(loc42)) {map42 = rc.senseMapInfo(loc42);
            if (map42.isWall()) {
                passability42 = 1000000;
                localWall4 |= (1 << 2);
                isDirt42 = 0;
            } else if (map42.isDirt()) {
                //passability42 = 1000000;
                passability42 = 1;
                //passability42 = 0;
                isDirt42 = 1;
            }
            else if (!map42.isPassable()) { // Not sure if this every happens
                passability42 = 1000000;
                isDirt42 = 0;
            } else {
                passability42 = 0;
                isDirt42 = 0;
            }
        } else {
            map42 = null;
            passability42 = 1000000;
        }
        
            
        value58 = 0;
        dir58 = null;
        loc58 = rc.getLocation().translate(0, -2);
        if (rc.onTheMap(loc58)) {
            if (isWall(loc58)) passability58 = 1000000;
            else if(isSeen(loc58)) passability58 = 0;
            else passability58 = 1000000;
            
        } else {
            map58 = null;
            passability58 = 1000000;
        }
        
            
        value21 = 0;
        dir21 = null;
        loc21 = rc.getLocation().translate(-1, 2);
        if (rc.onTheMap(loc21)) {
            if (isWall(loc21)) passability21 = 1000000;
            else if(isSeen(loc21)) passability21 = 0;
            else passability21 = 1000000;
            
        } else {
            map21 = null;
            passability21 = 1000000;
        }
        
            
        value23 = 0;
        dir23 = null;
        loc23 = rc.getLocation().translate(1, 2);
        if (rc.onTheMap(loc23)) {
            if (isWall(loc23)) passability23 = 1000000;
            else if(isSeen(loc23)) passability23 = 0;
            else passability23 = 1000000;
            
        } else {
            map23 = null;
            passability23 = 1000000;
        }
        
            
        value29 = 0;
        dir29 = null;
        loc29 = rc.getLocation().translate(-2, 1);
        if (rc.onTheMap(loc29)) {
            if (isWall(loc29)) passability29 = 1000000;
            else if(isSeen(loc29)) passability29 = 0;
            else passability29 = 1000000;
            
        } else {
            map29 = null;
            passability29 = 1000000;
        }
        
            
        value33 = 0;
        dir33 = null;
        loc33 = rc.getLocation().translate(2, 1);
        if (rc.onTheMap(loc33)) {map33 = rc.senseMapInfo(loc33);
            if (map33.isWall()) {
                passability33 = 1000000;
                localWall3 |= (1 << 2);
                isDirt33 = 0;
            } else if (map33.isDirt()) {
                //passability33 = 1000000;
                passability33 = 1;
                //passability33 = 0;
                isDirt33 = 1;
            }
            else if (!map33.isPassable()) { // Not sure if this every happens
                passability33 = 1000000;
                isDirt33 = 0;
            } else {
                passability33 = 0;
                isDirt33 = 0;
            }
        } else {
            map33 = null;
            passability33 = 1000000;
        }
        
            
        value47 = 0;
        dir47 = null;
        loc47 = rc.getLocation().translate(-2, -1);
        if (rc.onTheMap(loc47)) {
            if (isWall(loc47)) passability47 = 1000000;
            else if(isSeen(loc47)) passability47 = 0;
            else passability47 = 1000000;
            
        } else {
            map47 = null;
            passability47 = 1000000;
        }
        
            
        value51 = 0;
        dir51 = null;
        loc51 = rc.getLocation().translate(2, -1);
        if (rc.onTheMap(loc51)) {map51 = rc.senseMapInfo(loc51);
            if (map51.isWall()) {
                passability51 = 1000000;
                localWall5 |= (1 << 2);
                isDirt51 = 0;
            } else if (map51.isDirt()) {
                //passability51 = 1000000;
                passability51 = 1;
                //passability51 = 0;
                isDirt51 = 1;
            }
            else if (!map51.isPassable()) { // Not sure if this every happens
                passability51 = 1000000;
                isDirt51 = 0;
            } else {
                passability51 = 0;
                isDirt51 = 0;
            }
        } else {
            map51 = null;
            passability51 = 1000000;
        }
        
            
        value57 = 0;
        dir57 = null;
        loc57 = rc.getLocation().translate(-1, -2);
        if (rc.onTheMap(loc57)) {
            if (isWall(loc57)) passability57 = 1000000;
            else if(isSeen(loc57)) passability57 = 0;
            else passability57 = 1000000;
            
        } else {
            map57 = null;
            passability57 = 1000000;
        }
        
            
        value59 = 0;
        dir59 = null;
        loc59 = rc.getLocation().translate(1, -2);
        if (rc.onTheMap(loc59)) {
            if (isWall(loc59)) passability59 = 1000000;
            else if(isSeen(loc59)) passability59 = 0;
            else passability59 = 1000000;
            
        } else {
            map59 = null;
            passability59 = 1000000;
        }
        
            
        value20 = 0;
        dir20 = null;
        loc20 = rc.getLocation().translate(-2, 2);
        if (rc.onTheMap(loc20)) {
            if (isWall(loc20)) passability20 = 1000000;
            else if(isSeen(loc20)) passability20 = 0;
            else passability20 = 1000000;
            
        } else {
            map20 = null;
            passability20 = 1000000;
        }
        
            
        value24 = 0;
        dir24 = null;
        loc24 = rc.getLocation().translate(2, 2);
        if (rc.onTheMap(loc24)) {map24 = rc.senseMapInfo(loc24);
            if (map24.isWall()) {
                passability24 = 1000000;
                localWall2 |= (1 << 2);
                isDirt24 = 0;
            } else if (map24.isDirt()) {
                //passability24 = 1000000;
                passability24 = 1;
                //passability24 = 0;
                isDirt24 = 1;
            }
            else if (!map24.isPassable()) { // Not sure if this every happens
                passability24 = 1000000;
                isDirt24 = 0;
            } else {
                passability24 = 0;
                isDirt24 = 0;
            }
        } else {
            map24 = null;
            passability24 = 1000000;
        }
        
            
        value56 = 0;
        dir56 = null;
        loc56 = rc.getLocation().translate(-2, -2);
        if (rc.onTheMap(loc56)) {
            if (isWall(loc56)) passability56 = 1000000;
            else if(isSeen(loc56)) passability56 = 0;
            else passability56 = 1000000;
            
        } else {
            map56 = null;
            passability56 = 1000000;
        }
        
            
        value60 = 0;
        dir60 = null;
        loc60 = rc.getLocation().translate(2, -2);
        if (rc.onTheMap(loc60)) {map60 = rc.senseMapInfo(loc60);
            if (map60.isWall()) {
                passability60 = 1000000;
                localWall6 |= (1 << 2);
                isDirt60 = 0;
            } else if (map60.isDirt()) {
                //passability60 = 1000000;
                passability60 = 1;
                //passability60 = 0;
                isDirt60 = 1;
            }
            else if (!map60.isPassable()) { // Not sure if this every happens
                passability60 = 1000000;
                isDirt60 = 0;
            } else {
                passability60 = 0;
                isDirt60 = 0;
            }
        } else {
            map60 = null;
            passability60 = 1000000;
        }
        
            
        value13 = 0;
        dir13 = null;
        loc13 = rc.getLocation().translate(0, 3);
        if (rc.onTheMap(loc13)) {
            if (isWall(loc13)) passability13 = 1000000;
            else if(isSeen(loc13)) passability13 = 0;
            else passability13 = 1000000;
            
        } else {
            map13 = null;
            passability13 = 1000000;
        }
        
            
        value37 = 0;
        dir37 = null;
        loc37 = rc.getLocation().translate(-3, 0);
        if (rc.onTheMap(loc37)) {
            if (isWall(loc37)) passability37 = 1000000;
            else if(isSeen(loc37)) passability37 = 0;
            else passability37 = 1000000;
            
        } else {
            map37 = null;
            passability37 = 1000000;
        }
        
            
        value43 = 0;
        dir43 = null;
        loc43 = rc.getLocation().translate(3, 0);
        if (rc.onTheMap(loc43)) {map43 = rc.senseMapInfo(loc43);
            if (map43.isWall()) {
                passability43 = 1000000;
                localWall4 |= (1 << 1);
                isDirt43 = 0;
            } else if (map43.isDirt()) {
                //passability43 = 1000000;
                passability43 = 1;
                //passability43 = 0;
                isDirt43 = 1;
            }
            else if (!map43.isPassable()) { // Not sure if this every happens
                passability43 = 1000000;
                isDirt43 = 0;
            } else {
                passability43 = 0;
                isDirt43 = 0;
            }
        } else {
            map43 = null;
            passability43 = 1000000;
        }
        
            
        value67 = 0;
        dir67 = null;
        loc67 = rc.getLocation().translate(0, -3);
        if (rc.onTheMap(loc67)) {
            if (isWall(loc67)) passability67 = 1000000;
            else if(isSeen(loc67)) passability67 = 0;
            else passability67 = 1000000;
            
        } else {
            map67 = null;
            passability67 = 1000000;
        }
        
            
        value12 = 0;
        dir12 = null;
        loc12 = rc.getLocation().translate(-1, 3);
        if (rc.onTheMap(loc12)) {
            if (isWall(loc12)) passability12 = 1000000;
            else if(isSeen(loc12)) passability12 = 0;
            else passability12 = 1000000;
            
        } else {
            map12 = null;
            passability12 = 1000000;
        }
        
            
        value14 = 0;
        dir14 = null;
        loc14 = rc.getLocation().translate(1, 3);
        if (rc.onTheMap(loc14)) {
            if (isWall(loc14)) passability14 = 1000000;
            else if(isSeen(loc14)) passability14 = 0;
            else passability14 = 1000000;
            
        } else {
            map14 = null;
            passability14 = 1000000;
        }
        
            
        value28 = 0;
        dir28 = null;
        loc28 = rc.getLocation().translate(-3, 1);
        if (rc.onTheMap(loc28)) {
            if (isWall(loc28)) passability28 = 1000000;
            else if(isSeen(loc28)) passability28 = 0;
            else passability28 = 1000000;
            
        } else {
            map28 = null;
            passability28 = 1000000;
        }
        
            
        value34 = 0;
        dir34 = null;
        loc34 = rc.getLocation().translate(3, 1);
        if (rc.onTheMap(loc34)) {map34 = rc.senseMapInfo(loc34);
            if (map34.isWall()) {
                passability34 = 1000000;
                localWall3 |= (1 << 1);
                isDirt34 = 0;
            } else if (map34.isDirt()) {
                //passability34 = 1000000;
                passability34 = 1;
                //passability34 = 0;
                isDirt34 = 1;
            }
            else if (!map34.isPassable()) { // Not sure if this every happens
                passability34 = 1000000;
                isDirt34 = 0;
            } else {
                passability34 = 0;
                isDirt34 = 0;
            }
        } else {
            map34 = null;
            passability34 = 1000000;
        }
        
            
        value46 = 0;
        dir46 = null;
        loc46 = rc.getLocation().translate(-3, -1);
        if (rc.onTheMap(loc46)) {
            if (isWall(loc46)) passability46 = 1000000;
            else if(isSeen(loc46)) passability46 = 0;
            else passability46 = 1000000;
            
        } else {
            map46 = null;
            passability46 = 1000000;
        }
        
            
        value52 = 0;
        dir52 = null;
        loc52 = rc.getLocation().translate(3, -1);
        if (rc.onTheMap(loc52)) {map52 = rc.senseMapInfo(loc52);
            if (map52.isWall()) {
                passability52 = 1000000;
                localWall5 |= (1 << 1);
                isDirt52 = 0;
            } else if (map52.isDirt()) {
                //passability52 = 1000000;
                passability52 = 1;
                //passability52 = 0;
                isDirt52 = 1;
            }
            else if (!map52.isPassable()) { // Not sure if this every happens
                passability52 = 1000000;
                isDirt52 = 0;
            } else {
                passability52 = 0;
                isDirt52 = 0;
            }
        } else {
            map52 = null;
            passability52 = 1000000;
        }
        
            
        value66 = 0;
        dir66 = null;
        loc66 = rc.getLocation().translate(-1, -3);
        if (rc.onTheMap(loc66)) {
            if (isWall(loc66)) passability66 = 1000000;
            else if(isSeen(loc66)) passability66 = 0;
            else passability66 = 1000000;
            
        } else {
            map66 = null;
            passability66 = 1000000;
        }
        
            
        value68 = 0;
        dir68 = null;
        loc68 = rc.getLocation().translate(1, -3);
        if (rc.onTheMap(loc68)) {
            if (isWall(loc68)) passability68 = 1000000;
            else if(isSeen(loc68)) passability68 = 0;
            else passability68 = 1000000;
            
        } else {
            map68 = null;
            passability68 = 1000000;
        }
        
            
        value11 = 0;
        dir11 = null;
        loc11 = rc.getLocation().translate(-2, 3);
        if (rc.onTheMap(loc11)) {
            if (isWall(loc11)) passability11 = 1000000;
            else if(isSeen(loc11)) passability11 = 0;
            else passability11 = 1000000;
            
        } else {
            map11 = null;
            passability11 = 1000000;
        }
        
            
        value15 = 0;
        dir15 = null;
        loc15 = rc.getLocation().translate(2, 3);
        if (rc.onTheMap(loc15)) {
            if (isWall(loc15)) passability15 = 1000000;
            else if(isSeen(loc15)) passability15 = 0;
            else passability15 = 1000000;
            
        } else {
            map15 = null;
            passability15 = 1000000;
        }
        
            
        value19 = 0;
        dir19 = null;
        loc19 = rc.getLocation().translate(-3, 2);
        if (rc.onTheMap(loc19)) {
            if (isWall(loc19)) passability19 = 1000000;
            else if(isSeen(loc19)) passability19 = 0;
            else passability19 = 1000000;
            
        } else {
            map19 = null;
            passability19 = 1000000;
        }
        
            
        value25 = 0;
        dir25 = null;
        loc25 = rc.getLocation().translate(3, 2);
        if (rc.onTheMap(loc25)) {map25 = rc.senseMapInfo(loc25);
            if (map25.isWall()) {
                passability25 = 1000000;
                localWall2 |= (1 << 1);
                isDirt25 = 0;
            } else if (map25.isDirt()) {
                //passability25 = 1000000;
                passability25 = 1;
                //passability25 = 0;
                isDirt25 = 1;
            }
            else if (!map25.isPassable()) { // Not sure if this every happens
                passability25 = 1000000;
                isDirt25 = 0;
            } else {
                passability25 = 0;
                isDirt25 = 0;
            }
        } else {
            map25 = null;
            passability25 = 1000000;
        }
        
            
        value55 = 0;
        dir55 = null;
        loc55 = rc.getLocation().translate(-3, -2);
        if (rc.onTheMap(loc55)) {
            if (isWall(loc55)) passability55 = 1000000;
            else if(isSeen(loc55)) passability55 = 0;
            else passability55 = 1000000;
            
        } else {
            map55 = null;
            passability55 = 1000000;
        }
        
            
        value61 = 0;
        dir61 = null;
        loc61 = rc.getLocation().translate(3, -2);
        if (rc.onTheMap(loc61)) {map61 = rc.senseMapInfo(loc61);
            if (map61.isWall()) {
                passability61 = 1000000;
                localWall6 |= (1 << 1);
                isDirt61 = 0;
            } else if (map61.isDirt()) {
                //passability61 = 1000000;
                passability61 = 1;
                //passability61 = 0;
                isDirt61 = 1;
            }
            else if (!map61.isPassable()) { // Not sure if this every happens
                passability61 = 1000000;
                isDirt61 = 0;
            } else {
                passability61 = 0;
                isDirt61 = 0;
            }
        } else {
            map61 = null;
            passability61 = 1000000;
        }
        
            
        value65 = 0;
        dir65 = null;
        loc65 = rc.getLocation().translate(-2, -3);
        if (rc.onTheMap(loc65)) {
            if (isWall(loc65)) passability65 = 1000000;
            else if(isSeen(loc65)) passability65 = 0;
            else passability65 = 1000000;
            
        } else {
            map65 = null;
            passability65 = 1000000;
        }
        
            
        value69 = 0;
        dir69 = null;
        loc69 = rc.getLocation().translate(2, -3);
        if (rc.onTheMap(loc69)) {
            if (isWall(loc69)) passability69 = 1000000;
            else if(isSeen(loc69)) passability69 = 0;
            else passability69 = 1000000;
            
        } else {
            map69 = null;
            passability69 = 1000000;
        }
        
            
        value4 = 0;
        dir4 = null;
        loc4 = rc.getLocation().translate(0, 4);
        if (rc.onTheMap(loc4)) {
            if (isWall(loc4)) passability4 = 1000000;
            else if(isSeen(loc4)) passability4 = 0;
            else passability4 = 1000000;
            
        } else {
            map4 = null;
            passability4 = 1000000;
        }
        
            
        value36 = 0;
        dir36 = null;
        loc36 = rc.getLocation().translate(-4, 0);
        if (rc.onTheMap(loc36)) {
            if (isWall(loc36)) passability36 = 1000000;
            else if(isSeen(loc36)) passability36 = 0;
            else passability36 = 1000000;
            
        } else {
            map36 = null;
            passability36 = 1000000;
        }
        
            
        value44 = 0;
        dir44 = null;
        loc44 = rc.getLocation().translate(4, 0);
        if (rc.onTheMap(loc44)) {map44 = rc.senseMapInfo(loc44);
            if (map44.isWall()) {
                passability44 = 1000000;
                localWall4 |= (1 << 0);
                isDirt44 = 0;
            } else if (map44.isDirt()) {
                //passability44 = 1000000;
                passability44 = 1;
                //passability44 = 0;
                isDirt44 = 1;
            }
            else if (!map44.isPassable()) { // Not sure if this every happens
                passability44 = 1000000;
                isDirt44 = 0;
            } else {
                passability44 = 0;
                isDirt44 = 0;
            }
        } else {
            map44 = null;
            passability44 = 1000000;
        }
        
            
        value76 = 0;
        dir76 = null;
        loc76 = rc.getLocation().translate(0, -4);
        if (rc.onTheMap(loc76)) {
            if (isWall(loc76)) passability76 = 1000000;
            else if(isSeen(loc76)) passability76 = 0;
            else passability76 = 1000000;
            
        } else {
            map76 = null;
            passability76 = 1000000;
        }
        
            
        value3 = 0;
        dir3 = null;
        loc3 = rc.getLocation().translate(-1, 4);
        if (rc.onTheMap(loc3)) {
            if (isWall(loc3)) passability3 = 1000000;
            else if(isSeen(loc3)) passability3 = 0;
            else passability3 = 1000000;
            
        } else {
            map3 = null;
            passability3 = 1000000;
        }
        
            
        value5 = 0;
        dir5 = null;
        loc5 = rc.getLocation().translate(1, 4);
        if (rc.onTheMap(loc5)) {
            if (isWall(loc5)) passability5 = 1000000;
            else if(isSeen(loc5)) passability5 = 0;
            else passability5 = 1000000;
            
        } else {
            map5 = null;
            passability5 = 1000000;
        }
        
            
        value27 = 0;
        dir27 = null;
        loc27 = rc.getLocation().translate(-4, 1);
        if (rc.onTheMap(loc27)) {
            if (isWall(loc27)) passability27 = 1000000;
            else if(isSeen(loc27)) passability27 = 0;
            else passability27 = 1000000;
            
        } else {
            map27 = null;
            passability27 = 1000000;
        }
        
            
        value35 = 0;
        dir35 = null;
        loc35 = rc.getLocation().translate(4, 1);
        if (rc.onTheMap(loc35)) {map35 = rc.senseMapInfo(loc35);
            if (map35.isWall()) {
                passability35 = 1000000;
                localWall3 |= (1 << 0);
                isDirt35 = 0;
            } else if (map35.isDirt()) {
                //passability35 = 1000000;
                passability35 = 1;
                //passability35 = 0;
                isDirt35 = 1;
            }
            else if (!map35.isPassable()) { // Not sure if this every happens
                passability35 = 1000000;
                isDirt35 = 0;
            } else {
                passability35 = 0;
                isDirt35 = 0;
            }
        } else {
            map35 = null;
            passability35 = 1000000;
        }
        
            
        value45 = 0;
        dir45 = null;
        loc45 = rc.getLocation().translate(-4, -1);
        if (rc.onTheMap(loc45)) {
            if (isWall(loc45)) passability45 = 1000000;
            else if(isSeen(loc45)) passability45 = 0;
            else passability45 = 1000000;
            
        } else {
            map45 = null;
            passability45 = 1000000;
        }
        
            
        value53 = 0;
        dir53 = null;
        loc53 = rc.getLocation().translate(4, -1);
        if (rc.onTheMap(loc53)) {map53 = rc.senseMapInfo(loc53);
            if (map53.isWall()) {
                passability53 = 1000000;
                localWall5 |= (1 << 0);
                isDirt53 = 0;
            } else if (map53.isDirt()) {
                //passability53 = 1000000;
                passability53 = 1;
                //passability53 = 0;
                isDirt53 = 1;
            }
            else if (!map53.isPassable()) { // Not sure if this every happens
                passability53 = 1000000;
                isDirt53 = 0;
            } else {
                passability53 = 0;
                isDirt53 = 0;
            }
        } else {
            map53 = null;
            passability53 = 1000000;
        }
        
            
        value75 = 0;
        dir75 = null;
        loc75 = rc.getLocation().translate(-1, -4);
        if (rc.onTheMap(loc75)) {
            if (isWall(loc75)) passability75 = 1000000;
            else if(isSeen(loc75)) passability75 = 0;
            else passability75 = 1000000;
            
        } else {
            map75 = null;
            passability75 = 1000000;
        }
        
            
        value77 = 0;
        dir77 = null;
        loc77 = rc.getLocation().translate(1, -4);
        if (rc.onTheMap(loc77)) {
            if (isWall(loc77)) passability77 = 1000000;
            else if(isSeen(loc77)) passability77 = 0;
            else passability77 = 1000000;
            
        } else {
            map77 = null;
            passability77 = 1000000;
        }
        
            
        value10 = 0;
        dir10 = null;
        loc10 = rc.getLocation().translate(-3, 3);
        if (rc.onTheMap(loc10)) {
            if (isWall(loc10)) passability10 = 1000000;
            else if(isSeen(loc10)) passability10 = 0;
            else passability10 = 1000000;
            
        } else {
            map10 = null;
            passability10 = 1000000;
        }
        
            
        value16 = 0;
        dir16 = null;
        loc16 = rc.getLocation().translate(3, 3);
        if (rc.onTheMap(loc16)) {map16 = rc.senseMapInfo(loc16);
            if (map16.isWall()) {
                passability16 = 1000000;
                localWall1 |= (1 << 1);
                isDirt16 = 0;
            } else if (map16.isDirt()) {
                //passability16 = 1000000;
                passability16 = 1;
                //passability16 = 0;
                isDirt16 = 1;
            }
            else if (!map16.isPassable()) { // Not sure if this every happens
                passability16 = 1000000;
                isDirt16 = 0;
            } else {
                passability16 = 0;
                isDirt16 = 0;
            }
        } else {
            map16 = null;
            passability16 = 1000000;
        }
        
            
        value64 = 0;
        dir64 = null;
        loc64 = rc.getLocation().translate(-3, -3);
        if (rc.onTheMap(loc64)) {
            if (isWall(loc64)) passability64 = 1000000;
            else if(isSeen(loc64)) passability64 = 0;
            else passability64 = 1000000;
            
        } else {
            map64 = null;
            passability64 = 1000000;
        }
        
            
        value70 = 0;
        dir70 = null;
        loc70 = rc.getLocation().translate(3, -3);
        if (rc.onTheMap(loc70)) {map70 = rc.senseMapInfo(loc70);
            if (map70.isWall()) {
                passability70 = 1000000;
                localWall7 |= (1 << 1);
                isDirt70 = 0;
            } else if (map70.isDirt()) {
                //passability70 = 1000000;
                passability70 = 1;
                //passability70 = 0;
                isDirt70 = 1;
            }
            else if (!map70.isPassable()) { // Not sure if this every happens
                passability70 = 1000000;
                isDirt70 = 0;
            } else {
                passability70 = 0;
                isDirt70 = 0;
            }
        } else {
            map70 = null;
            passability70 = 1000000;
        }
        
            
        value2 = 0;
        dir2 = null;
        loc2 = rc.getLocation().translate(-2, 4);
        if (rc.onTheMap(loc2)) {
            if (isWall(loc2)) passability2 = 1000000;
            else if(isSeen(loc2)) passability2 = 0;
            else passability2 = 1000000;
            
        } else {
            map2 = null;
            passability2 = 1000000;
        }
        
            
        value6 = 0;
        dir6 = null;
        loc6 = rc.getLocation().translate(2, 4);
        if (rc.onTheMap(loc6)) {
            if (isWall(loc6)) passability6 = 1000000;
            else if(isSeen(loc6)) passability6 = 0;
            else passability6 = 1000000;
            
        } else {
            map6 = null;
            passability6 = 1000000;
        }
        
            
        value18 = 0;
        dir18 = null;
        loc18 = rc.getLocation().translate(-4, 2);
        if (rc.onTheMap(loc18)) {
            if (isWall(loc18)) passability18 = 1000000;
            else if(isSeen(loc18)) passability18 = 0;
            else passability18 = 1000000;
            
        } else {
            map18 = null;
            passability18 = 1000000;
        }
        
            
        value26 = 0;
        dir26 = null;
        loc26 = rc.getLocation().translate(4, 2);
        if (rc.onTheMap(loc26)) {map26 = rc.senseMapInfo(loc26);
            if (map26.isWall()) {
                passability26 = 1000000;
                localWall2 |= (1 << 0);
                isDirt26 = 0;
            } else if (map26.isDirt()) {
                //passability26 = 1000000;
                passability26 = 1;
                //passability26 = 0;
                isDirt26 = 1;
            }
            else if (!map26.isPassable()) { // Not sure if this every happens
                passability26 = 1000000;
                isDirt26 = 0;
            } else {
                passability26 = 0;
                isDirt26 = 0;
            }
        } else {
            map26 = null;
            passability26 = 1000000;
        }
        
            
        value54 = 0;
        dir54 = null;
        loc54 = rc.getLocation().translate(-4, -2);
        if (rc.onTheMap(loc54)) {
            if (isWall(loc54)) passability54 = 1000000;
            else if(isSeen(loc54)) passability54 = 0;
            else passability54 = 1000000;
            
        } else {
            map54 = null;
            passability54 = 1000000;
        }
        
            
        value62 = 0;
        dir62 = null;
        loc62 = rc.getLocation().translate(4, -2);
        if (rc.onTheMap(loc62)) {map62 = rc.senseMapInfo(loc62);
            if (map62.isWall()) {
                passability62 = 1000000;
                localWall6 |= (1 << 0);
                isDirt62 = 0;
            } else if (map62.isDirt()) {
                //passability62 = 1000000;
                passability62 = 1;
                //passability62 = 0;
                isDirt62 = 1;
            }
            else if (!map62.isPassable()) { // Not sure if this every happens
                passability62 = 1000000;
                isDirt62 = 0;
            } else {
                passability62 = 0;
                isDirt62 = 0;
            }
        } else {
            map62 = null;
            passability62 = 1000000;
        }
        
            
        value74 = 0;
        dir74 = null;
        loc74 = rc.getLocation().translate(-2, -4);
        if (rc.onTheMap(loc74)) {
            if (isWall(loc74)) passability74 = 1000000;
            else if(isSeen(loc74)) passability74 = 0;
            else passability74 = 1000000;
            
        } else {
            map74 = null;
            passability74 = 1000000;
        }
        
            
        value78 = 0;
        dir78 = null;
        loc78 = rc.getLocation().translate(2, -4);
        if (rc.onTheMap(loc78)) {
            if (isWall(loc78)) passability78 = 1000000;
            else if(isSeen(loc78)) passability78 = 0;
            else passability78 = 1000000;
            
        } else {
            map78 = null;
            passability78 = 1000000;
        }
        
    }
    
    private static void updateGlobalVisionSE() throws GameActionException {
            
        value40 = 0;
        dir40 = null;
        loc40 = rc.getLocation().translate(0, 0);
        if (rc.onTheMap(loc40)) {map40 = rc.senseMapInfo(loc40);
            if (map40.isWall()) {
                passability40 = 1000000;
                localWall4 |= (1 << 4);
                isDirt40 = 0;
            } else if (map40.isDirt()) {
                //passability40 = 1000000;
                passability40 = 1;
                //passability40 = 0;
                isDirt40 = 1;
            }
            else if (!map40.isPassable()) { // Not sure if this every happens
                passability40 = 1000000;
                isDirt40 = 0;
            } else {
                passability40 = 0;
                isDirt40 = 0;
            }
        } else {
            map40 = null;
            passability40 = 1000000;
        }
        
            
        value31 = 0;
        dir31 = null;
        loc31 = rc.getLocation().translate(0, 1);
        if (rc.onTheMap(loc31)) {
            if (isWall(loc31)) passability31 = 1000000;
            else if(isSeen(loc31)) passability31 = 0;
            else passability31 = 1000000;
            
        } else {
            map31 = null;
            passability31 = 1000000;
        }
        
            
        value39 = 0;
        dir39 = null;
        loc39 = rc.getLocation().translate(-1, 0);
        if (rc.onTheMap(loc39)) {
            if (isWall(loc39)) passability39 = 1000000;
            else if(isSeen(loc39)) passability39 = 0;
            else passability39 = 1000000;
            
        } else {
            map39 = null;
            passability39 = 1000000;
        }
        
            
        value41 = 0;
        dir41 = null;
        loc41 = rc.getLocation().translate(1, 0);
        if (rc.onTheMap(loc41)) {map41 = rc.senseMapInfo(loc41);
            if (map41.isWall()) {
                passability41 = 1000000;
                localWall4 |= (1 << 3);
                isDirt41 = 0;
            } else if (map41.isDirt()) {
                //passability41 = 1000000;
                passability41 = 1;
                //passability41 = 0;
                isDirt41 = 1;
            }
            else if (!map41.isPassable()) { // Not sure if this every happens
                passability41 = 1000000;
                isDirt41 = 0;
            } else {
                passability41 = 0;
                isDirt41 = 0;
            }
        } else {
            map41 = null;
            passability41 = 1000000;
        }
        
            
        value49 = 0;
        dir49 = null;
        loc49 = rc.getLocation().translate(0, -1);
        if (rc.onTheMap(loc49)) {map49 = rc.senseMapInfo(loc49);
            if (map49.isWall()) {
                passability49 = 1000000;
                localWall5 |= (1 << 4);
                isDirt49 = 0;
            } else if (map49.isDirt()) {
                //passability49 = 1000000;
                passability49 = 1;
                //passability49 = 0;
                isDirt49 = 1;
            }
            else if (!map49.isPassable()) { // Not sure if this every happens
                passability49 = 1000000;
                isDirt49 = 0;
            } else {
                passability49 = 0;
                isDirt49 = 0;
            }
        } else {
            map49 = null;
            passability49 = 1000000;
        }
        
            
        value30 = 0;
        dir30 = null;
        loc30 = rc.getLocation().translate(-1, 1);
        if (rc.onTheMap(loc30)) {
            if (isWall(loc30)) passability30 = 1000000;
            else if(isSeen(loc30)) passability30 = 0;
            else passability30 = 1000000;
            
        } else {
            map30 = null;
            passability30 = 1000000;
        }
        
            
        value32 = 0;
        dir32 = null;
        loc32 = rc.getLocation().translate(1, 1);
        if (rc.onTheMap(loc32)) {
            if (isWall(loc32)) passability32 = 1000000;
            else if(isSeen(loc32)) passability32 = 0;
            else passability32 = 1000000;
            
        } else {
            map32 = null;
            passability32 = 1000000;
        }
        
            
        value48 = 0;
        dir48 = null;
        loc48 = rc.getLocation().translate(-1, -1);
        if (rc.onTheMap(loc48)) {
            if (isWall(loc48)) passability48 = 1000000;
            else if(isSeen(loc48)) passability48 = 0;
            else passability48 = 1000000;
            
        } else {
            map48 = null;
            passability48 = 1000000;
        }
        
            
        value50 = 0;
        dir50 = null;
        loc50 = rc.getLocation().translate(1, -1);
        if (rc.onTheMap(loc50)) {map50 = rc.senseMapInfo(loc50);
            if (map50.isWall()) {
                passability50 = 1000000;
                localWall5 |= (1 << 3);
                isDirt50 = 0;
            } else if (map50.isDirt()) {
                //passability50 = 1000000;
                passability50 = 1;
                //passability50 = 0;
                isDirt50 = 1;
            }
            else if (!map50.isPassable()) { // Not sure if this every happens
                passability50 = 1000000;
                isDirt50 = 0;
            } else {
                passability50 = 0;
                isDirt50 = 0;
            }
        } else {
            map50 = null;
            passability50 = 1000000;
        }
        
            
        value22 = 0;
        dir22 = null;
        loc22 = rc.getLocation().translate(0, 2);
        if (rc.onTheMap(loc22)) {
            if (isWall(loc22)) passability22 = 1000000;
            else if(isSeen(loc22)) passability22 = 0;
            else passability22 = 1000000;
            
        } else {
            map22 = null;
            passability22 = 1000000;
        }
        
            
        value38 = 0;
        dir38 = null;
        loc38 = rc.getLocation().translate(-2, 0);
        if (rc.onTheMap(loc38)) {
            if (isWall(loc38)) passability38 = 1000000;
            else if(isSeen(loc38)) passability38 = 0;
            else passability38 = 1000000;
            
        } else {
            map38 = null;
            passability38 = 1000000;
        }
        
            
        value42 = 0;
        dir42 = null;
        loc42 = rc.getLocation().translate(2, 0);
        if (rc.onTheMap(loc42)) {map42 = rc.senseMapInfo(loc42);
            if (map42.isWall()) {
                passability42 = 1000000;
                localWall4 |= (1 << 2);
                isDirt42 = 0;
            } else if (map42.isDirt()) {
                //passability42 = 1000000;
                passability42 = 1;
                //passability42 = 0;
                isDirt42 = 1;
            }
            else if (!map42.isPassable()) { // Not sure if this every happens
                passability42 = 1000000;
                isDirt42 = 0;
            } else {
                passability42 = 0;
                isDirt42 = 0;
            }
        } else {
            map42 = null;
            passability42 = 1000000;
        }
        
            
        value58 = 0;
        dir58 = null;
        loc58 = rc.getLocation().translate(0, -2);
        if (rc.onTheMap(loc58)) {map58 = rc.senseMapInfo(loc58);
            if (map58.isWall()) {
                passability58 = 1000000;
                localWall6 |= (1 << 4);
                isDirt58 = 0;
            } else if (map58.isDirt()) {
                //passability58 = 1000000;
                passability58 = 1;
                //passability58 = 0;
                isDirt58 = 1;
            }
            else if (!map58.isPassable()) { // Not sure if this every happens
                passability58 = 1000000;
                isDirt58 = 0;
            } else {
                passability58 = 0;
                isDirt58 = 0;
            }
        } else {
            map58 = null;
            passability58 = 1000000;
        }
        
            
        value21 = 0;
        dir21 = null;
        loc21 = rc.getLocation().translate(-1, 2);
        if (rc.onTheMap(loc21)) {
            if (isWall(loc21)) passability21 = 1000000;
            else if(isSeen(loc21)) passability21 = 0;
            else passability21 = 1000000;
            
        } else {
            map21 = null;
            passability21 = 1000000;
        }
        
            
        value23 = 0;
        dir23 = null;
        loc23 = rc.getLocation().translate(1, 2);
        if (rc.onTheMap(loc23)) {
            if (isWall(loc23)) passability23 = 1000000;
            else if(isSeen(loc23)) passability23 = 0;
            else passability23 = 1000000;
            
        } else {
            map23 = null;
            passability23 = 1000000;
        }
        
            
        value29 = 0;
        dir29 = null;
        loc29 = rc.getLocation().translate(-2, 1);
        if (rc.onTheMap(loc29)) {
            if (isWall(loc29)) passability29 = 1000000;
            else if(isSeen(loc29)) passability29 = 0;
            else passability29 = 1000000;
            
        } else {
            map29 = null;
            passability29 = 1000000;
        }
        
            
        value33 = 0;
        dir33 = null;
        loc33 = rc.getLocation().translate(2, 1);
        if (rc.onTheMap(loc33)) {
            if (isWall(loc33)) passability33 = 1000000;
            else if(isSeen(loc33)) passability33 = 0;
            else passability33 = 1000000;
            
        } else {
            map33 = null;
            passability33 = 1000000;
        }
        
            
        value47 = 0;
        dir47 = null;
        loc47 = rc.getLocation().translate(-2, -1);
        if (rc.onTheMap(loc47)) {
            if (isWall(loc47)) passability47 = 1000000;
            else if(isSeen(loc47)) passability47 = 0;
            else passability47 = 1000000;
            
        } else {
            map47 = null;
            passability47 = 1000000;
        }
        
            
        value51 = 0;
        dir51 = null;
        loc51 = rc.getLocation().translate(2, -1);
        if (rc.onTheMap(loc51)) {map51 = rc.senseMapInfo(loc51);
            if (map51.isWall()) {
                passability51 = 1000000;
                localWall5 |= (1 << 2);
                isDirt51 = 0;
            } else if (map51.isDirt()) {
                //passability51 = 1000000;
                passability51 = 1;
                //passability51 = 0;
                isDirt51 = 1;
            }
            else if (!map51.isPassable()) { // Not sure if this every happens
                passability51 = 1000000;
                isDirt51 = 0;
            } else {
                passability51 = 0;
                isDirt51 = 0;
            }
        } else {
            map51 = null;
            passability51 = 1000000;
        }
        
            
        value57 = 0;
        dir57 = null;
        loc57 = rc.getLocation().translate(-1, -2);
        if (rc.onTheMap(loc57)) {
            if (isWall(loc57)) passability57 = 1000000;
            else if(isSeen(loc57)) passability57 = 0;
            else passability57 = 1000000;
            
        } else {
            map57 = null;
            passability57 = 1000000;
        }
        
            
        value59 = 0;
        dir59 = null;
        loc59 = rc.getLocation().translate(1, -2);
        if (rc.onTheMap(loc59)) {map59 = rc.senseMapInfo(loc59);
            if (map59.isWall()) {
                passability59 = 1000000;
                localWall6 |= (1 << 3);
                isDirt59 = 0;
            } else if (map59.isDirt()) {
                //passability59 = 1000000;
                passability59 = 1;
                //passability59 = 0;
                isDirt59 = 1;
            }
            else if (!map59.isPassable()) { // Not sure if this every happens
                passability59 = 1000000;
                isDirt59 = 0;
            } else {
                passability59 = 0;
                isDirt59 = 0;
            }
        } else {
            map59 = null;
            passability59 = 1000000;
        }
        
            
        value20 = 0;
        dir20 = null;
        loc20 = rc.getLocation().translate(-2, 2);
        if (rc.onTheMap(loc20)) {
            if (isWall(loc20)) passability20 = 1000000;
            else if(isSeen(loc20)) passability20 = 0;
            else passability20 = 1000000;
            
        } else {
            map20 = null;
            passability20 = 1000000;
        }
        
            
        value24 = 0;
        dir24 = null;
        loc24 = rc.getLocation().translate(2, 2);
        if (rc.onTheMap(loc24)) {
            if (isWall(loc24)) passability24 = 1000000;
            else if(isSeen(loc24)) passability24 = 0;
            else passability24 = 1000000;
            
        } else {
            map24 = null;
            passability24 = 1000000;
        }
        
            
        value56 = 0;
        dir56 = null;
        loc56 = rc.getLocation().translate(-2, -2);
        if (rc.onTheMap(loc56)) {
            if (isWall(loc56)) passability56 = 1000000;
            else if(isSeen(loc56)) passability56 = 0;
            else passability56 = 1000000;
            
        } else {
            map56 = null;
            passability56 = 1000000;
        }
        
            
        value60 = 0;
        dir60 = null;
        loc60 = rc.getLocation().translate(2, -2);
        if (rc.onTheMap(loc60)) {map60 = rc.senseMapInfo(loc60);
            if (map60.isWall()) {
                passability60 = 1000000;
                localWall6 |= (1 << 2);
                isDirt60 = 0;
            } else if (map60.isDirt()) {
                //passability60 = 1000000;
                passability60 = 1;
                //passability60 = 0;
                isDirt60 = 1;
            }
            else if (!map60.isPassable()) { // Not sure if this every happens
                passability60 = 1000000;
                isDirt60 = 0;
            } else {
                passability60 = 0;
                isDirt60 = 0;
            }
        } else {
            map60 = null;
            passability60 = 1000000;
        }
        
            
        value13 = 0;
        dir13 = null;
        loc13 = rc.getLocation().translate(0, 3);
        if (rc.onTheMap(loc13)) {
            if (isWall(loc13)) passability13 = 1000000;
            else if(isSeen(loc13)) passability13 = 0;
            else passability13 = 1000000;
            
        } else {
            map13 = null;
            passability13 = 1000000;
        }
        
            
        value37 = 0;
        dir37 = null;
        loc37 = rc.getLocation().translate(-3, 0);
        if (rc.onTheMap(loc37)) {
            if (isWall(loc37)) passability37 = 1000000;
            else if(isSeen(loc37)) passability37 = 0;
            else passability37 = 1000000;
            
        } else {
            map37 = null;
            passability37 = 1000000;
        }
        
            
        value43 = 0;
        dir43 = null;
        loc43 = rc.getLocation().translate(3, 0);
        if (rc.onTheMap(loc43)) {map43 = rc.senseMapInfo(loc43);
            if (map43.isWall()) {
                passability43 = 1000000;
                localWall4 |= (1 << 1);
                isDirt43 = 0;
            } else if (map43.isDirt()) {
                //passability43 = 1000000;
                passability43 = 1;
                //passability43 = 0;
                isDirt43 = 1;
            }
            else if (!map43.isPassable()) { // Not sure if this every happens
                passability43 = 1000000;
                isDirt43 = 0;
            } else {
                passability43 = 0;
                isDirt43 = 0;
            }
        } else {
            map43 = null;
            passability43 = 1000000;
        }
        
            
        value67 = 0;
        dir67 = null;
        loc67 = rc.getLocation().translate(0, -3);
        if (rc.onTheMap(loc67)) {map67 = rc.senseMapInfo(loc67);
            if (map67.isWall()) {
                passability67 = 1000000;
                localWall7 |= (1 << 4);
                isDirt67 = 0;
            } else if (map67.isDirt()) {
                //passability67 = 1000000;
                passability67 = 1;
                //passability67 = 0;
                isDirt67 = 1;
            }
            else if (!map67.isPassable()) { // Not sure if this every happens
                passability67 = 1000000;
                isDirt67 = 0;
            } else {
                passability67 = 0;
                isDirt67 = 0;
            }
        } else {
            map67 = null;
            passability67 = 1000000;
        }
        
            
        value12 = 0;
        dir12 = null;
        loc12 = rc.getLocation().translate(-1, 3);
        if (rc.onTheMap(loc12)) {
            if (isWall(loc12)) passability12 = 1000000;
            else if(isSeen(loc12)) passability12 = 0;
            else passability12 = 1000000;
            
        } else {
            map12 = null;
            passability12 = 1000000;
        }
        
            
        value14 = 0;
        dir14 = null;
        loc14 = rc.getLocation().translate(1, 3);
        if (rc.onTheMap(loc14)) {
            if (isWall(loc14)) passability14 = 1000000;
            else if(isSeen(loc14)) passability14 = 0;
            else passability14 = 1000000;
            
        } else {
            map14 = null;
            passability14 = 1000000;
        }
        
            
        value28 = 0;
        dir28 = null;
        loc28 = rc.getLocation().translate(-3, 1);
        if (rc.onTheMap(loc28)) {
            if (isWall(loc28)) passability28 = 1000000;
            else if(isSeen(loc28)) passability28 = 0;
            else passability28 = 1000000;
            
        } else {
            map28 = null;
            passability28 = 1000000;
        }
        
            
        value34 = 0;
        dir34 = null;
        loc34 = rc.getLocation().translate(3, 1);
        if (rc.onTheMap(loc34)) {
            if (isWall(loc34)) passability34 = 1000000;
            else if(isSeen(loc34)) passability34 = 0;
            else passability34 = 1000000;
            
        } else {
            map34 = null;
            passability34 = 1000000;
        }
        
            
        value46 = 0;
        dir46 = null;
        loc46 = rc.getLocation().translate(-3, -1);
        if (rc.onTheMap(loc46)) {
            if (isWall(loc46)) passability46 = 1000000;
            else if(isSeen(loc46)) passability46 = 0;
            else passability46 = 1000000;
            
        } else {
            map46 = null;
            passability46 = 1000000;
        }
        
            
        value52 = 0;
        dir52 = null;
        loc52 = rc.getLocation().translate(3, -1);
        if (rc.onTheMap(loc52)) {map52 = rc.senseMapInfo(loc52);
            if (map52.isWall()) {
                passability52 = 1000000;
                localWall5 |= (1 << 1);
                isDirt52 = 0;
            } else if (map52.isDirt()) {
                //passability52 = 1000000;
                passability52 = 1;
                //passability52 = 0;
                isDirt52 = 1;
            }
            else if (!map52.isPassable()) { // Not sure if this every happens
                passability52 = 1000000;
                isDirt52 = 0;
            } else {
                passability52 = 0;
                isDirt52 = 0;
            }
        } else {
            map52 = null;
            passability52 = 1000000;
        }
        
            
        value66 = 0;
        dir66 = null;
        loc66 = rc.getLocation().translate(-1, -3);
        if (rc.onTheMap(loc66)) {
            if (isWall(loc66)) passability66 = 1000000;
            else if(isSeen(loc66)) passability66 = 0;
            else passability66 = 1000000;
            
        } else {
            map66 = null;
            passability66 = 1000000;
        }
        
            
        value68 = 0;
        dir68 = null;
        loc68 = rc.getLocation().translate(1, -3);
        if (rc.onTheMap(loc68)) {map68 = rc.senseMapInfo(loc68);
            if (map68.isWall()) {
                passability68 = 1000000;
                localWall7 |= (1 << 3);
                isDirt68 = 0;
            } else if (map68.isDirt()) {
                //passability68 = 1000000;
                passability68 = 1;
                //passability68 = 0;
                isDirt68 = 1;
            }
            else if (!map68.isPassable()) { // Not sure if this every happens
                passability68 = 1000000;
                isDirt68 = 0;
            } else {
                passability68 = 0;
                isDirt68 = 0;
            }
        } else {
            map68 = null;
            passability68 = 1000000;
        }
        
            
        value11 = 0;
        dir11 = null;
        loc11 = rc.getLocation().translate(-2, 3);
        if (rc.onTheMap(loc11)) {
            if (isWall(loc11)) passability11 = 1000000;
            else if(isSeen(loc11)) passability11 = 0;
            else passability11 = 1000000;
            
        } else {
            map11 = null;
            passability11 = 1000000;
        }
        
            
        value15 = 0;
        dir15 = null;
        loc15 = rc.getLocation().translate(2, 3);
        if (rc.onTheMap(loc15)) {
            if (isWall(loc15)) passability15 = 1000000;
            else if(isSeen(loc15)) passability15 = 0;
            else passability15 = 1000000;
            
        } else {
            map15 = null;
            passability15 = 1000000;
        }
        
            
        value19 = 0;
        dir19 = null;
        loc19 = rc.getLocation().translate(-3, 2);
        if (rc.onTheMap(loc19)) {
            if (isWall(loc19)) passability19 = 1000000;
            else if(isSeen(loc19)) passability19 = 0;
            else passability19 = 1000000;
            
        } else {
            map19 = null;
            passability19 = 1000000;
        }
        
            
        value25 = 0;
        dir25 = null;
        loc25 = rc.getLocation().translate(3, 2);
        if (rc.onTheMap(loc25)) {
            if (isWall(loc25)) passability25 = 1000000;
            else if(isSeen(loc25)) passability25 = 0;
            else passability25 = 1000000;
            
        } else {
            map25 = null;
            passability25 = 1000000;
        }
        
            
        value55 = 0;
        dir55 = null;
        loc55 = rc.getLocation().translate(-3, -2);
        if (rc.onTheMap(loc55)) {
            if (isWall(loc55)) passability55 = 1000000;
            else if(isSeen(loc55)) passability55 = 0;
            else passability55 = 1000000;
            
        } else {
            map55 = null;
            passability55 = 1000000;
        }
        
            
        value61 = 0;
        dir61 = null;
        loc61 = rc.getLocation().translate(3, -2);
        if (rc.onTheMap(loc61)) {map61 = rc.senseMapInfo(loc61);
            if (map61.isWall()) {
                passability61 = 1000000;
                localWall6 |= (1 << 1);
                isDirt61 = 0;
            } else if (map61.isDirt()) {
                //passability61 = 1000000;
                passability61 = 1;
                //passability61 = 0;
                isDirt61 = 1;
            }
            else if (!map61.isPassable()) { // Not sure if this every happens
                passability61 = 1000000;
                isDirt61 = 0;
            } else {
                passability61 = 0;
                isDirt61 = 0;
            }
        } else {
            map61 = null;
            passability61 = 1000000;
        }
        
            
        value65 = 0;
        dir65 = null;
        loc65 = rc.getLocation().translate(-2, -3);
        if (rc.onTheMap(loc65)) {
            if (isWall(loc65)) passability65 = 1000000;
            else if(isSeen(loc65)) passability65 = 0;
            else passability65 = 1000000;
            
        } else {
            map65 = null;
            passability65 = 1000000;
        }
        
            
        value69 = 0;
        dir69 = null;
        loc69 = rc.getLocation().translate(2, -3);
        if (rc.onTheMap(loc69)) {map69 = rc.senseMapInfo(loc69);
            if (map69.isWall()) {
                passability69 = 1000000;
                localWall7 |= (1 << 2);
                isDirt69 = 0;
            } else if (map69.isDirt()) {
                //passability69 = 1000000;
                passability69 = 1;
                //passability69 = 0;
                isDirt69 = 1;
            }
            else if (!map69.isPassable()) { // Not sure if this every happens
                passability69 = 1000000;
                isDirt69 = 0;
            } else {
                passability69 = 0;
                isDirt69 = 0;
            }
        } else {
            map69 = null;
            passability69 = 1000000;
        }
        
            
        value4 = 0;
        dir4 = null;
        loc4 = rc.getLocation().translate(0, 4);
        if (rc.onTheMap(loc4)) {
            if (isWall(loc4)) passability4 = 1000000;
            else if(isSeen(loc4)) passability4 = 0;
            else passability4 = 1000000;
            
        } else {
            map4 = null;
            passability4 = 1000000;
        }
        
            
        value36 = 0;
        dir36 = null;
        loc36 = rc.getLocation().translate(-4, 0);
        if (rc.onTheMap(loc36)) {
            if (isWall(loc36)) passability36 = 1000000;
            else if(isSeen(loc36)) passability36 = 0;
            else passability36 = 1000000;
            
        } else {
            map36 = null;
            passability36 = 1000000;
        }
        
            
        value44 = 0;
        dir44 = null;
        loc44 = rc.getLocation().translate(4, 0);
        if (rc.onTheMap(loc44)) {map44 = rc.senseMapInfo(loc44);
            if (map44.isWall()) {
                passability44 = 1000000;
                localWall4 |= (1 << 0);
                isDirt44 = 0;
            } else if (map44.isDirt()) {
                //passability44 = 1000000;
                passability44 = 1;
                //passability44 = 0;
                isDirt44 = 1;
            }
            else if (!map44.isPassable()) { // Not sure if this every happens
                passability44 = 1000000;
                isDirt44 = 0;
            } else {
                passability44 = 0;
                isDirt44 = 0;
            }
        } else {
            map44 = null;
            passability44 = 1000000;
        }
        
            
        value76 = 0;
        dir76 = null;
        loc76 = rc.getLocation().translate(0, -4);
        if (rc.onTheMap(loc76)) {map76 = rc.senseMapInfo(loc76);
            if (map76.isWall()) {
                passability76 = 1000000;
                localWall8 |= (1 << 4);
                isDirt76 = 0;
            } else if (map76.isDirt()) {
                //passability76 = 1000000;
                passability76 = 1;
                //passability76 = 0;
                isDirt76 = 1;
            }
            else if (!map76.isPassable()) { // Not sure if this every happens
                passability76 = 1000000;
                isDirt76 = 0;
            } else {
                passability76 = 0;
                isDirt76 = 0;
            }
        } else {
            map76 = null;
            passability76 = 1000000;
        }
        
            
        value3 = 0;
        dir3 = null;
        loc3 = rc.getLocation().translate(-1, 4);
        if (rc.onTheMap(loc3)) {
            if (isWall(loc3)) passability3 = 1000000;
            else if(isSeen(loc3)) passability3 = 0;
            else passability3 = 1000000;
            
        } else {
            map3 = null;
            passability3 = 1000000;
        }
        
            
        value5 = 0;
        dir5 = null;
        loc5 = rc.getLocation().translate(1, 4);
        if (rc.onTheMap(loc5)) {
            if (isWall(loc5)) passability5 = 1000000;
            else if(isSeen(loc5)) passability5 = 0;
            else passability5 = 1000000;
            
        } else {
            map5 = null;
            passability5 = 1000000;
        }
        
            
        value27 = 0;
        dir27 = null;
        loc27 = rc.getLocation().translate(-4, 1);
        if (rc.onTheMap(loc27)) {
            if (isWall(loc27)) passability27 = 1000000;
            else if(isSeen(loc27)) passability27 = 0;
            else passability27 = 1000000;
            
        } else {
            map27 = null;
            passability27 = 1000000;
        }
        
            
        value35 = 0;
        dir35 = null;
        loc35 = rc.getLocation().translate(4, 1);
        if (rc.onTheMap(loc35)) {
            if (isWall(loc35)) passability35 = 1000000;
            else if(isSeen(loc35)) passability35 = 0;
            else passability35 = 1000000;
            
        } else {
            map35 = null;
            passability35 = 1000000;
        }
        
            
        value45 = 0;
        dir45 = null;
        loc45 = rc.getLocation().translate(-4, -1);
        if (rc.onTheMap(loc45)) {
            if (isWall(loc45)) passability45 = 1000000;
            else if(isSeen(loc45)) passability45 = 0;
            else passability45 = 1000000;
            
        } else {
            map45 = null;
            passability45 = 1000000;
        }
        
            
        value53 = 0;
        dir53 = null;
        loc53 = rc.getLocation().translate(4, -1);
        if (rc.onTheMap(loc53)) {map53 = rc.senseMapInfo(loc53);
            if (map53.isWall()) {
                passability53 = 1000000;
                localWall5 |= (1 << 0);
                isDirt53 = 0;
            } else if (map53.isDirt()) {
                //passability53 = 1000000;
                passability53 = 1;
                //passability53 = 0;
                isDirt53 = 1;
            }
            else if (!map53.isPassable()) { // Not sure if this every happens
                passability53 = 1000000;
                isDirt53 = 0;
            } else {
                passability53 = 0;
                isDirt53 = 0;
            }
        } else {
            map53 = null;
            passability53 = 1000000;
        }
        
            
        value75 = 0;
        dir75 = null;
        loc75 = rc.getLocation().translate(-1, -4);
        if (rc.onTheMap(loc75)) {
            if (isWall(loc75)) passability75 = 1000000;
            else if(isSeen(loc75)) passability75 = 0;
            else passability75 = 1000000;
            
        } else {
            map75 = null;
            passability75 = 1000000;
        }
        
            
        value77 = 0;
        dir77 = null;
        loc77 = rc.getLocation().translate(1, -4);
        if (rc.onTheMap(loc77)) {map77 = rc.senseMapInfo(loc77);
            if (map77.isWall()) {
                passability77 = 1000000;
                localWall8 |= (1 << 3);
                isDirt77 = 0;
            } else if (map77.isDirt()) {
                //passability77 = 1000000;
                passability77 = 1;
                //passability77 = 0;
                isDirt77 = 1;
            }
            else if (!map77.isPassable()) { // Not sure if this every happens
                passability77 = 1000000;
                isDirt77 = 0;
            } else {
                passability77 = 0;
                isDirt77 = 0;
            }
        } else {
            map77 = null;
            passability77 = 1000000;
        }
        
            
        value10 = 0;
        dir10 = null;
        loc10 = rc.getLocation().translate(-3, 3);
        if (rc.onTheMap(loc10)) {
            if (isWall(loc10)) passability10 = 1000000;
            else if(isSeen(loc10)) passability10 = 0;
            else passability10 = 1000000;
            
        } else {
            map10 = null;
            passability10 = 1000000;
        }
        
            
        value16 = 0;
        dir16 = null;
        loc16 = rc.getLocation().translate(3, 3);
        if (rc.onTheMap(loc16)) {
            if (isWall(loc16)) passability16 = 1000000;
            else if(isSeen(loc16)) passability16 = 0;
            else passability16 = 1000000;
            
        } else {
            map16 = null;
            passability16 = 1000000;
        }
        
            
        value64 = 0;
        dir64 = null;
        loc64 = rc.getLocation().translate(-3, -3);
        if (rc.onTheMap(loc64)) {
            if (isWall(loc64)) passability64 = 1000000;
            else if(isSeen(loc64)) passability64 = 0;
            else passability64 = 1000000;
            
        } else {
            map64 = null;
            passability64 = 1000000;
        }
        
            
        value70 = 0;
        dir70 = null;
        loc70 = rc.getLocation().translate(3, -3);
        if (rc.onTheMap(loc70)) {map70 = rc.senseMapInfo(loc70);
            if (map70.isWall()) {
                passability70 = 1000000;
                localWall7 |= (1 << 1);
                isDirt70 = 0;
            } else if (map70.isDirt()) {
                //passability70 = 1000000;
                passability70 = 1;
                //passability70 = 0;
                isDirt70 = 1;
            }
            else if (!map70.isPassable()) { // Not sure if this every happens
                passability70 = 1000000;
                isDirt70 = 0;
            } else {
                passability70 = 0;
                isDirt70 = 0;
            }
        } else {
            map70 = null;
            passability70 = 1000000;
        }
        
            
        value2 = 0;
        dir2 = null;
        loc2 = rc.getLocation().translate(-2, 4);
        if (rc.onTheMap(loc2)) {
            if (isWall(loc2)) passability2 = 1000000;
            else if(isSeen(loc2)) passability2 = 0;
            else passability2 = 1000000;
            
        } else {
            map2 = null;
            passability2 = 1000000;
        }
        
            
        value6 = 0;
        dir6 = null;
        loc6 = rc.getLocation().translate(2, 4);
        if (rc.onTheMap(loc6)) {
            if (isWall(loc6)) passability6 = 1000000;
            else if(isSeen(loc6)) passability6 = 0;
            else passability6 = 1000000;
            
        } else {
            map6 = null;
            passability6 = 1000000;
        }
        
            
        value18 = 0;
        dir18 = null;
        loc18 = rc.getLocation().translate(-4, 2);
        if (rc.onTheMap(loc18)) {
            if (isWall(loc18)) passability18 = 1000000;
            else if(isSeen(loc18)) passability18 = 0;
            else passability18 = 1000000;
            
        } else {
            map18 = null;
            passability18 = 1000000;
        }
        
            
        value26 = 0;
        dir26 = null;
        loc26 = rc.getLocation().translate(4, 2);
        if (rc.onTheMap(loc26)) {
            if (isWall(loc26)) passability26 = 1000000;
            else if(isSeen(loc26)) passability26 = 0;
            else passability26 = 1000000;
            
        } else {
            map26 = null;
            passability26 = 1000000;
        }
        
            
        value54 = 0;
        dir54 = null;
        loc54 = rc.getLocation().translate(-4, -2);
        if (rc.onTheMap(loc54)) {
            if (isWall(loc54)) passability54 = 1000000;
            else if(isSeen(loc54)) passability54 = 0;
            else passability54 = 1000000;
            
        } else {
            map54 = null;
            passability54 = 1000000;
        }
        
            
        value62 = 0;
        dir62 = null;
        loc62 = rc.getLocation().translate(4, -2);
        if (rc.onTheMap(loc62)) {map62 = rc.senseMapInfo(loc62);
            if (map62.isWall()) {
                passability62 = 1000000;
                localWall6 |= (1 << 0);
                isDirt62 = 0;
            } else if (map62.isDirt()) {
                //passability62 = 1000000;
                passability62 = 1;
                //passability62 = 0;
                isDirt62 = 1;
            }
            else if (!map62.isPassable()) { // Not sure if this every happens
                passability62 = 1000000;
                isDirt62 = 0;
            } else {
                passability62 = 0;
                isDirt62 = 0;
            }
        } else {
            map62 = null;
            passability62 = 1000000;
        }
        
            
        value74 = 0;
        dir74 = null;
        loc74 = rc.getLocation().translate(-2, -4);
        if (rc.onTheMap(loc74)) {
            if (isWall(loc74)) passability74 = 1000000;
            else if(isSeen(loc74)) passability74 = 0;
            else passability74 = 1000000;
            
        } else {
            map74 = null;
            passability74 = 1000000;
        }
        
            
        value78 = 0;
        dir78 = null;
        loc78 = rc.getLocation().translate(2, -4);
        if (rc.onTheMap(loc78)) {map78 = rc.senseMapInfo(loc78);
            if (map78.isWall()) {
                passability78 = 1000000;
                localWall8 |= (1 << 2);
                isDirt78 = 0;
            } else if (map78.isDirt()) {
                //passability78 = 1000000;
                passability78 = 1;
                //passability78 = 0;
                isDirt78 = 1;
            }
            else if (!map78.isPassable()) { // Not sure if this every happens
                passability78 = 1000000;
                isDirt78 = 0;
            } else {
                passability78 = 0;
                isDirt78 = 0;
            }
        } else {
            map78 = null;
            passability78 = 1000000;
        }
        
    }
    
    private static void updateGlobalVisionS() throws GameActionException {
            
        value40 = 0;
        dir40 = null;
        loc40 = rc.getLocation().translate(0, 0);
        if (rc.onTheMap(loc40)) {
            if (isWall(loc40)) passability40 = 1000000;
            else if(isSeen(loc40)) passability40 = 0;
            else passability40 = 1000000;
            
        } else {
            map40 = null;
            passability40 = 1000000;
        }
        
            
        value31 = 0;
        dir31 = null;
        loc31 = rc.getLocation().translate(0, 1);
        if (rc.onTheMap(loc31)) {
            if (isWall(loc31)) passability31 = 1000000;
            else if(isSeen(loc31)) passability31 = 0;
            else passability31 = 1000000;
            
        } else {
            map31 = null;
            passability31 = 1000000;
        }
        
            
        value39 = 0;
        dir39 = null;
        loc39 = rc.getLocation().translate(-1, 0);
        if (rc.onTheMap(loc39)) {
            if (isWall(loc39)) passability39 = 1000000;
            else if(isSeen(loc39)) passability39 = 0;
            else passability39 = 1000000;
            
        } else {
            map39 = null;
            passability39 = 1000000;
        }
        
            
        value41 = 0;
        dir41 = null;
        loc41 = rc.getLocation().translate(1, 0);
        if (rc.onTheMap(loc41)) {
            if (isWall(loc41)) passability41 = 1000000;
            else if(isSeen(loc41)) passability41 = 0;
            else passability41 = 1000000;
            
        } else {
            map41 = null;
            passability41 = 1000000;
        }
        
            
        value49 = 0;
        dir49 = null;
        loc49 = rc.getLocation().translate(0, -1);
        if (rc.onTheMap(loc49)) {map49 = rc.senseMapInfo(loc49);
            if (map49.isWall()) {
                passability49 = 1000000;
                localWall5 |= (1 << 4);
                isDirt49 = 0;
            } else if (map49.isDirt()) {
                //passability49 = 1000000;
                passability49 = 1;
                //passability49 = 0;
                isDirt49 = 1;
            }
            else if (!map49.isPassable()) { // Not sure if this every happens
                passability49 = 1000000;
                isDirt49 = 0;
            } else {
                passability49 = 0;
                isDirt49 = 0;
            }
        } else {
            map49 = null;
            passability49 = 1000000;
        }
        
            
        value30 = 0;
        dir30 = null;
        loc30 = rc.getLocation().translate(-1, 1);
        if (rc.onTheMap(loc30)) {
            if (isWall(loc30)) passability30 = 1000000;
            else if(isSeen(loc30)) passability30 = 0;
            else passability30 = 1000000;
            
        } else {
            map30 = null;
            passability30 = 1000000;
        }
        
            
        value32 = 0;
        dir32 = null;
        loc32 = rc.getLocation().translate(1, 1);
        if (rc.onTheMap(loc32)) {
            if (isWall(loc32)) passability32 = 1000000;
            else if(isSeen(loc32)) passability32 = 0;
            else passability32 = 1000000;
            
        } else {
            map32 = null;
            passability32 = 1000000;
        }
        
            
        value48 = 0;
        dir48 = null;
        loc48 = rc.getLocation().translate(-1, -1);
        if (rc.onTheMap(loc48)) {map48 = rc.senseMapInfo(loc48);
            if (map48.isWall()) {
                passability48 = 1000000;
                localWall5 |= (1 << 5);
                isDirt48 = 0;
            } else if (map48.isDirt()) {
                //passability48 = 1000000;
                passability48 = 1;
                //passability48 = 0;
                isDirt48 = 1;
            }
            else if (!map48.isPassable()) { // Not sure if this every happens
                passability48 = 1000000;
                isDirt48 = 0;
            } else {
                passability48 = 0;
                isDirt48 = 0;
            }
        } else {
            map48 = null;
            passability48 = 1000000;
        }
        
            
        value50 = 0;
        dir50 = null;
        loc50 = rc.getLocation().translate(1, -1);
        if (rc.onTheMap(loc50)) {map50 = rc.senseMapInfo(loc50);
            if (map50.isWall()) {
                passability50 = 1000000;
                localWall5 |= (1 << 3);
                isDirt50 = 0;
            } else if (map50.isDirt()) {
                //passability50 = 1000000;
                passability50 = 1;
                //passability50 = 0;
                isDirt50 = 1;
            }
            else if (!map50.isPassable()) { // Not sure if this every happens
                passability50 = 1000000;
                isDirt50 = 0;
            } else {
                passability50 = 0;
                isDirt50 = 0;
            }
        } else {
            map50 = null;
            passability50 = 1000000;
        }
        
            
        value22 = 0;
        dir22 = null;
        loc22 = rc.getLocation().translate(0, 2);
        if (rc.onTheMap(loc22)) {
            if (isWall(loc22)) passability22 = 1000000;
            else if(isSeen(loc22)) passability22 = 0;
            else passability22 = 1000000;
            
        } else {
            map22 = null;
            passability22 = 1000000;
        }
        
            
        value38 = 0;
        dir38 = null;
        loc38 = rc.getLocation().translate(-2, 0);
        if (rc.onTheMap(loc38)) {
            if (isWall(loc38)) passability38 = 1000000;
            else if(isSeen(loc38)) passability38 = 0;
            else passability38 = 1000000;
            
        } else {
            map38 = null;
            passability38 = 1000000;
        }
        
            
        value42 = 0;
        dir42 = null;
        loc42 = rc.getLocation().translate(2, 0);
        if (rc.onTheMap(loc42)) {
            if (isWall(loc42)) passability42 = 1000000;
            else if(isSeen(loc42)) passability42 = 0;
            else passability42 = 1000000;
            
        } else {
            map42 = null;
            passability42 = 1000000;
        }
        
            
        value58 = 0;
        dir58 = null;
        loc58 = rc.getLocation().translate(0, -2);
        if (rc.onTheMap(loc58)) {map58 = rc.senseMapInfo(loc58);
            if (map58.isWall()) {
                passability58 = 1000000;
                localWall6 |= (1 << 4);
                isDirt58 = 0;
            } else if (map58.isDirt()) {
                //passability58 = 1000000;
                passability58 = 1;
                //passability58 = 0;
                isDirt58 = 1;
            }
            else if (!map58.isPassable()) { // Not sure if this every happens
                passability58 = 1000000;
                isDirt58 = 0;
            } else {
                passability58 = 0;
                isDirt58 = 0;
            }
        } else {
            map58 = null;
            passability58 = 1000000;
        }
        
            
        value21 = 0;
        dir21 = null;
        loc21 = rc.getLocation().translate(-1, 2);
        if (rc.onTheMap(loc21)) {
            if (isWall(loc21)) passability21 = 1000000;
            else if(isSeen(loc21)) passability21 = 0;
            else passability21 = 1000000;
            
        } else {
            map21 = null;
            passability21 = 1000000;
        }
        
            
        value23 = 0;
        dir23 = null;
        loc23 = rc.getLocation().translate(1, 2);
        if (rc.onTheMap(loc23)) {
            if (isWall(loc23)) passability23 = 1000000;
            else if(isSeen(loc23)) passability23 = 0;
            else passability23 = 1000000;
            
        } else {
            map23 = null;
            passability23 = 1000000;
        }
        
            
        value29 = 0;
        dir29 = null;
        loc29 = rc.getLocation().translate(-2, 1);
        if (rc.onTheMap(loc29)) {
            if (isWall(loc29)) passability29 = 1000000;
            else if(isSeen(loc29)) passability29 = 0;
            else passability29 = 1000000;
            
        } else {
            map29 = null;
            passability29 = 1000000;
        }
        
            
        value33 = 0;
        dir33 = null;
        loc33 = rc.getLocation().translate(2, 1);
        if (rc.onTheMap(loc33)) {
            if (isWall(loc33)) passability33 = 1000000;
            else if(isSeen(loc33)) passability33 = 0;
            else passability33 = 1000000;
            
        } else {
            map33 = null;
            passability33 = 1000000;
        }
        
            
        value47 = 0;
        dir47 = null;
        loc47 = rc.getLocation().translate(-2, -1);
        if (rc.onTheMap(loc47)) {
            if (isWall(loc47)) passability47 = 1000000;
            else if(isSeen(loc47)) passability47 = 0;
            else passability47 = 1000000;
            
        } else {
            map47 = null;
            passability47 = 1000000;
        }
        
            
        value51 = 0;
        dir51 = null;
        loc51 = rc.getLocation().translate(2, -1);
        if (rc.onTheMap(loc51)) {
            if (isWall(loc51)) passability51 = 1000000;
            else if(isSeen(loc51)) passability51 = 0;
            else passability51 = 1000000;
            
        } else {
            map51 = null;
            passability51 = 1000000;
        }
        
            
        value57 = 0;
        dir57 = null;
        loc57 = rc.getLocation().translate(-1, -2);
        if (rc.onTheMap(loc57)) {map57 = rc.senseMapInfo(loc57);
            if (map57.isWall()) {
                passability57 = 1000000;
                localWall6 |= (1 << 5);
                isDirt57 = 0;
            } else if (map57.isDirt()) {
                //passability57 = 1000000;
                passability57 = 1;
                //passability57 = 0;
                isDirt57 = 1;
            }
            else if (!map57.isPassable()) { // Not sure if this every happens
                passability57 = 1000000;
                isDirt57 = 0;
            } else {
                passability57 = 0;
                isDirt57 = 0;
            }
        } else {
            map57 = null;
            passability57 = 1000000;
        }
        
            
        value59 = 0;
        dir59 = null;
        loc59 = rc.getLocation().translate(1, -2);
        if (rc.onTheMap(loc59)) {map59 = rc.senseMapInfo(loc59);
            if (map59.isWall()) {
                passability59 = 1000000;
                localWall6 |= (1 << 3);
                isDirt59 = 0;
            } else if (map59.isDirt()) {
                //passability59 = 1000000;
                passability59 = 1;
                //passability59 = 0;
                isDirt59 = 1;
            }
            else if (!map59.isPassable()) { // Not sure if this every happens
                passability59 = 1000000;
                isDirt59 = 0;
            } else {
                passability59 = 0;
                isDirt59 = 0;
            }
        } else {
            map59 = null;
            passability59 = 1000000;
        }
        
            
        value20 = 0;
        dir20 = null;
        loc20 = rc.getLocation().translate(-2, 2);
        if (rc.onTheMap(loc20)) {
            if (isWall(loc20)) passability20 = 1000000;
            else if(isSeen(loc20)) passability20 = 0;
            else passability20 = 1000000;
            
        } else {
            map20 = null;
            passability20 = 1000000;
        }
        
            
        value24 = 0;
        dir24 = null;
        loc24 = rc.getLocation().translate(2, 2);
        if (rc.onTheMap(loc24)) {
            if (isWall(loc24)) passability24 = 1000000;
            else if(isSeen(loc24)) passability24 = 0;
            else passability24 = 1000000;
            
        } else {
            map24 = null;
            passability24 = 1000000;
        }
        
            
        value56 = 0;
        dir56 = null;
        loc56 = rc.getLocation().translate(-2, -2);
        if (rc.onTheMap(loc56)) {map56 = rc.senseMapInfo(loc56);
            if (map56.isWall()) {
                passability56 = 1000000;
                localWall6 |= (1 << 6);
                isDirt56 = 0;
            } else if (map56.isDirt()) {
                //passability56 = 1000000;
                passability56 = 1;
                //passability56 = 0;
                isDirt56 = 1;
            }
            else if (!map56.isPassable()) { // Not sure if this every happens
                passability56 = 1000000;
                isDirt56 = 0;
            } else {
                passability56 = 0;
                isDirt56 = 0;
            }
        } else {
            map56 = null;
            passability56 = 1000000;
        }
        
            
        value60 = 0;
        dir60 = null;
        loc60 = rc.getLocation().translate(2, -2);
        if (rc.onTheMap(loc60)) {map60 = rc.senseMapInfo(loc60);
            if (map60.isWall()) {
                passability60 = 1000000;
                localWall6 |= (1 << 2);
                isDirt60 = 0;
            } else if (map60.isDirt()) {
                //passability60 = 1000000;
                passability60 = 1;
                //passability60 = 0;
                isDirt60 = 1;
            }
            else if (!map60.isPassable()) { // Not sure if this every happens
                passability60 = 1000000;
                isDirt60 = 0;
            } else {
                passability60 = 0;
                isDirt60 = 0;
            }
        } else {
            map60 = null;
            passability60 = 1000000;
        }
        
            
        value13 = 0;
        dir13 = null;
        loc13 = rc.getLocation().translate(0, 3);
        if (rc.onTheMap(loc13)) {
            if (isWall(loc13)) passability13 = 1000000;
            else if(isSeen(loc13)) passability13 = 0;
            else passability13 = 1000000;
            
        } else {
            map13 = null;
            passability13 = 1000000;
        }
        
            
        value37 = 0;
        dir37 = null;
        loc37 = rc.getLocation().translate(-3, 0);
        if (rc.onTheMap(loc37)) {
            if (isWall(loc37)) passability37 = 1000000;
            else if(isSeen(loc37)) passability37 = 0;
            else passability37 = 1000000;
            
        } else {
            map37 = null;
            passability37 = 1000000;
        }
        
            
        value43 = 0;
        dir43 = null;
        loc43 = rc.getLocation().translate(3, 0);
        if (rc.onTheMap(loc43)) {
            if (isWall(loc43)) passability43 = 1000000;
            else if(isSeen(loc43)) passability43 = 0;
            else passability43 = 1000000;
            
        } else {
            map43 = null;
            passability43 = 1000000;
        }
        
            
        value67 = 0;
        dir67 = null;
        loc67 = rc.getLocation().translate(0, -3);
        if (rc.onTheMap(loc67)) {map67 = rc.senseMapInfo(loc67);
            if (map67.isWall()) {
                passability67 = 1000000;
                localWall7 |= (1 << 4);
                isDirt67 = 0;
            } else if (map67.isDirt()) {
                //passability67 = 1000000;
                passability67 = 1;
                //passability67 = 0;
                isDirt67 = 1;
            }
            else if (!map67.isPassable()) { // Not sure if this every happens
                passability67 = 1000000;
                isDirt67 = 0;
            } else {
                passability67 = 0;
                isDirt67 = 0;
            }
        } else {
            map67 = null;
            passability67 = 1000000;
        }
        
            
        value12 = 0;
        dir12 = null;
        loc12 = rc.getLocation().translate(-1, 3);
        if (rc.onTheMap(loc12)) {
            if (isWall(loc12)) passability12 = 1000000;
            else if(isSeen(loc12)) passability12 = 0;
            else passability12 = 1000000;
            
        } else {
            map12 = null;
            passability12 = 1000000;
        }
        
            
        value14 = 0;
        dir14 = null;
        loc14 = rc.getLocation().translate(1, 3);
        if (rc.onTheMap(loc14)) {
            if (isWall(loc14)) passability14 = 1000000;
            else if(isSeen(loc14)) passability14 = 0;
            else passability14 = 1000000;
            
        } else {
            map14 = null;
            passability14 = 1000000;
        }
        
            
        value28 = 0;
        dir28 = null;
        loc28 = rc.getLocation().translate(-3, 1);
        if (rc.onTheMap(loc28)) {
            if (isWall(loc28)) passability28 = 1000000;
            else if(isSeen(loc28)) passability28 = 0;
            else passability28 = 1000000;
            
        } else {
            map28 = null;
            passability28 = 1000000;
        }
        
            
        value34 = 0;
        dir34 = null;
        loc34 = rc.getLocation().translate(3, 1);
        if (rc.onTheMap(loc34)) {
            if (isWall(loc34)) passability34 = 1000000;
            else if(isSeen(loc34)) passability34 = 0;
            else passability34 = 1000000;
            
        } else {
            map34 = null;
            passability34 = 1000000;
        }
        
            
        value46 = 0;
        dir46 = null;
        loc46 = rc.getLocation().translate(-3, -1);
        if (rc.onTheMap(loc46)) {
            if (isWall(loc46)) passability46 = 1000000;
            else if(isSeen(loc46)) passability46 = 0;
            else passability46 = 1000000;
            
        } else {
            map46 = null;
            passability46 = 1000000;
        }
        
            
        value52 = 0;
        dir52 = null;
        loc52 = rc.getLocation().translate(3, -1);
        if (rc.onTheMap(loc52)) {
            if (isWall(loc52)) passability52 = 1000000;
            else if(isSeen(loc52)) passability52 = 0;
            else passability52 = 1000000;
            
        } else {
            map52 = null;
            passability52 = 1000000;
        }
        
            
        value66 = 0;
        dir66 = null;
        loc66 = rc.getLocation().translate(-1, -3);
        if (rc.onTheMap(loc66)) {map66 = rc.senseMapInfo(loc66);
            if (map66.isWall()) {
                passability66 = 1000000;
                localWall7 |= (1 << 5);
                isDirt66 = 0;
            } else if (map66.isDirt()) {
                //passability66 = 1000000;
                passability66 = 1;
                //passability66 = 0;
                isDirt66 = 1;
            }
            else if (!map66.isPassable()) { // Not sure if this every happens
                passability66 = 1000000;
                isDirt66 = 0;
            } else {
                passability66 = 0;
                isDirt66 = 0;
            }
        } else {
            map66 = null;
            passability66 = 1000000;
        }
        
            
        value68 = 0;
        dir68 = null;
        loc68 = rc.getLocation().translate(1, -3);
        if (rc.onTheMap(loc68)) {map68 = rc.senseMapInfo(loc68);
            if (map68.isWall()) {
                passability68 = 1000000;
                localWall7 |= (1 << 3);
                isDirt68 = 0;
            } else if (map68.isDirt()) {
                //passability68 = 1000000;
                passability68 = 1;
                //passability68 = 0;
                isDirt68 = 1;
            }
            else if (!map68.isPassable()) { // Not sure if this every happens
                passability68 = 1000000;
                isDirt68 = 0;
            } else {
                passability68 = 0;
                isDirt68 = 0;
            }
        } else {
            map68 = null;
            passability68 = 1000000;
        }
        
            
        value11 = 0;
        dir11 = null;
        loc11 = rc.getLocation().translate(-2, 3);
        if (rc.onTheMap(loc11)) {
            if (isWall(loc11)) passability11 = 1000000;
            else if(isSeen(loc11)) passability11 = 0;
            else passability11 = 1000000;
            
        } else {
            map11 = null;
            passability11 = 1000000;
        }
        
            
        value15 = 0;
        dir15 = null;
        loc15 = rc.getLocation().translate(2, 3);
        if (rc.onTheMap(loc15)) {
            if (isWall(loc15)) passability15 = 1000000;
            else if(isSeen(loc15)) passability15 = 0;
            else passability15 = 1000000;
            
        } else {
            map15 = null;
            passability15 = 1000000;
        }
        
            
        value19 = 0;
        dir19 = null;
        loc19 = rc.getLocation().translate(-3, 2);
        if (rc.onTheMap(loc19)) {
            if (isWall(loc19)) passability19 = 1000000;
            else if(isSeen(loc19)) passability19 = 0;
            else passability19 = 1000000;
            
        } else {
            map19 = null;
            passability19 = 1000000;
        }
        
            
        value25 = 0;
        dir25 = null;
        loc25 = rc.getLocation().translate(3, 2);
        if (rc.onTheMap(loc25)) {
            if (isWall(loc25)) passability25 = 1000000;
            else if(isSeen(loc25)) passability25 = 0;
            else passability25 = 1000000;
            
        } else {
            map25 = null;
            passability25 = 1000000;
        }
        
            
        value55 = 0;
        dir55 = null;
        loc55 = rc.getLocation().translate(-3, -2);
        if (rc.onTheMap(loc55)) {
            if (isWall(loc55)) passability55 = 1000000;
            else if(isSeen(loc55)) passability55 = 0;
            else passability55 = 1000000;
            
        } else {
            map55 = null;
            passability55 = 1000000;
        }
        
            
        value61 = 0;
        dir61 = null;
        loc61 = rc.getLocation().translate(3, -2);
        if (rc.onTheMap(loc61)) {
            if (isWall(loc61)) passability61 = 1000000;
            else if(isSeen(loc61)) passability61 = 0;
            else passability61 = 1000000;
            
        } else {
            map61 = null;
            passability61 = 1000000;
        }
        
            
        value65 = 0;
        dir65 = null;
        loc65 = rc.getLocation().translate(-2, -3);
        if (rc.onTheMap(loc65)) {map65 = rc.senseMapInfo(loc65);
            if (map65.isWall()) {
                passability65 = 1000000;
                localWall7 |= (1 << 6);
                isDirt65 = 0;
            } else if (map65.isDirt()) {
                //passability65 = 1000000;
                passability65 = 1;
                //passability65 = 0;
                isDirt65 = 1;
            }
            else if (!map65.isPassable()) { // Not sure if this every happens
                passability65 = 1000000;
                isDirt65 = 0;
            } else {
                passability65 = 0;
                isDirt65 = 0;
            }
        } else {
            map65 = null;
            passability65 = 1000000;
        }
        
            
        value69 = 0;
        dir69 = null;
        loc69 = rc.getLocation().translate(2, -3);
        if (rc.onTheMap(loc69)) {map69 = rc.senseMapInfo(loc69);
            if (map69.isWall()) {
                passability69 = 1000000;
                localWall7 |= (1 << 2);
                isDirt69 = 0;
            } else if (map69.isDirt()) {
                //passability69 = 1000000;
                passability69 = 1;
                //passability69 = 0;
                isDirt69 = 1;
            }
            else if (!map69.isPassable()) { // Not sure if this every happens
                passability69 = 1000000;
                isDirt69 = 0;
            } else {
                passability69 = 0;
                isDirt69 = 0;
            }
        } else {
            map69 = null;
            passability69 = 1000000;
        }
        
            
        value4 = 0;
        dir4 = null;
        loc4 = rc.getLocation().translate(0, 4);
        if (rc.onTheMap(loc4)) {
            if (isWall(loc4)) passability4 = 1000000;
            else if(isSeen(loc4)) passability4 = 0;
            else passability4 = 1000000;
            
        } else {
            map4 = null;
            passability4 = 1000000;
        }
        
            
        value36 = 0;
        dir36 = null;
        loc36 = rc.getLocation().translate(-4, 0);
        if (rc.onTheMap(loc36)) {
            if (isWall(loc36)) passability36 = 1000000;
            else if(isSeen(loc36)) passability36 = 0;
            else passability36 = 1000000;
            
        } else {
            map36 = null;
            passability36 = 1000000;
        }
        
            
        value44 = 0;
        dir44 = null;
        loc44 = rc.getLocation().translate(4, 0);
        if (rc.onTheMap(loc44)) {
            if (isWall(loc44)) passability44 = 1000000;
            else if(isSeen(loc44)) passability44 = 0;
            else passability44 = 1000000;
            
        } else {
            map44 = null;
            passability44 = 1000000;
        }
        
            
        value76 = 0;
        dir76 = null;
        loc76 = rc.getLocation().translate(0, -4);
        if (rc.onTheMap(loc76)) {map76 = rc.senseMapInfo(loc76);
            if (map76.isWall()) {
                passability76 = 1000000;
                localWall8 |= (1 << 4);
                isDirt76 = 0;
            } else if (map76.isDirt()) {
                //passability76 = 1000000;
                passability76 = 1;
                //passability76 = 0;
                isDirt76 = 1;
            }
            else if (!map76.isPassable()) { // Not sure if this every happens
                passability76 = 1000000;
                isDirt76 = 0;
            } else {
                passability76 = 0;
                isDirt76 = 0;
            }
        } else {
            map76 = null;
            passability76 = 1000000;
        }
        
            
        value3 = 0;
        dir3 = null;
        loc3 = rc.getLocation().translate(-1, 4);
        if (rc.onTheMap(loc3)) {
            if (isWall(loc3)) passability3 = 1000000;
            else if(isSeen(loc3)) passability3 = 0;
            else passability3 = 1000000;
            
        } else {
            map3 = null;
            passability3 = 1000000;
        }
        
            
        value5 = 0;
        dir5 = null;
        loc5 = rc.getLocation().translate(1, 4);
        if (rc.onTheMap(loc5)) {
            if (isWall(loc5)) passability5 = 1000000;
            else if(isSeen(loc5)) passability5 = 0;
            else passability5 = 1000000;
            
        } else {
            map5 = null;
            passability5 = 1000000;
        }
        
            
        value27 = 0;
        dir27 = null;
        loc27 = rc.getLocation().translate(-4, 1);
        if (rc.onTheMap(loc27)) {
            if (isWall(loc27)) passability27 = 1000000;
            else if(isSeen(loc27)) passability27 = 0;
            else passability27 = 1000000;
            
        } else {
            map27 = null;
            passability27 = 1000000;
        }
        
            
        value35 = 0;
        dir35 = null;
        loc35 = rc.getLocation().translate(4, 1);
        if (rc.onTheMap(loc35)) {
            if (isWall(loc35)) passability35 = 1000000;
            else if(isSeen(loc35)) passability35 = 0;
            else passability35 = 1000000;
            
        } else {
            map35 = null;
            passability35 = 1000000;
        }
        
            
        value45 = 0;
        dir45 = null;
        loc45 = rc.getLocation().translate(-4, -1);
        if (rc.onTheMap(loc45)) {
            if (isWall(loc45)) passability45 = 1000000;
            else if(isSeen(loc45)) passability45 = 0;
            else passability45 = 1000000;
            
        } else {
            map45 = null;
            passability45 = 1000000;
        }
        
            
        value53 = 0;
        dir53 = null;
        loc53 = rc.getLocation().translate(4, -1);
        if (rc.onTheMap(loc53)) {
            if (isWall(loc53)) passability53 = 1000000;
            else if(isSeen(loc53)) passability53 = 0;
            else passability53 = 1000000;
            
        } else {
            map53 = null;
            passability53 = 1000000;
        }
        
            
        value75 = 0;
        dir75 = null;
        loc75 = rc.getLocation().translate(-1, -4);
        if (rc.onTheMap(loc75)) {map75 = rc.senseMapInfo(loc75);
            if (map75.isWall()) {
                passability75 = 1000000;
                localWall8 |= (1 << 5);
                isDirt75 = 0;
            } else if (map75.isDirt()) {
                //passability75 = 1000000;
                passability75 = 1;
                //passability75 = 0;
                isDirt75 = 1;
            }
            else if (!map75.isPassable()) { // Not sure if this every happens
                passability75 = 1000000;
                isDirt75 = 0;
            } else {
                passability75 = 0;
                isDirt75 = 0;
            }
        } else {
            map75 = null;
            passability75 = 1000000;
        }
        
            
        value77 = 0;
        dir77 = null;
        loc77 = rc.getLocation().translate(1, -4);
        if (rc.onTheMap(loc77)) {map77 = rc.senseMapInfo(loc77);
            if (map77.isWall()) {
                passability77 = 1000000;
                localWall8 |= (1 << 3);
                isDirt77 = 0;
            } else if (map77.isDirt()) {
                //passability77 = 1000000;
                passability77 = 1;
                //passability77 = 0;
                isDirt77 = 1;
            }
            else if (!map77.isPassable()) { // Not sure if this every happens
                passability77 = 1000000;
                isDirt77 = 0;
            } else {
                passability77 = 0;
                isDirt77 = 0;
            }
        } else {
            map77 = null;
            passability77 = 1000000;
        }
        
            
        value10 = 0;
        dir10 = null;
        loc10 = rc.getLocation().translate(-3, 3);
        if (rc.onTheMap(loc10)) {
            if (isWall(loc10)) passability10 = 1000000;
            else if(isSeen(loc10)) passability10 = 0;
            else passability10 = 1000000;
            
        } else {
            map10 = null;
            passability10 = 1000000;
        }
        
            
        value16 = 0;
        dir16 = null;
        loc16 = rc.getLocation().translate(3, 3);
        if (rc.onTheMap(loc16)) {
            if (isWall(loc16)) passability16 = 1000000;
            else if(isSeen(loc16)) passability16 = 0;
            else passability16 = 1000000;
            
        } else {
            map16 = null;
            passability16 = 1000000;
        }
        
            
        value64 = 0;
        dir64 = null;
        loc64 = rc.getLocation().translate(-3, -3);
        if (rc.onTheMap(loc64)) {map64 = rc.senseMapInfo(loc64);
            if (map64.isWall()) {
                passability64 = 1000000;
                localWall7 |= (1 << 7);
                isDirt64 = 0;
            } else if (map64.isDirt()) {
                //passability64 = 1000000;
                passability64 = 1;
                //passability64 = 0;
                isDirt64 = 1;
            }
            else if (!map64.isPassable()) { // Not sure if this every happens
                passability64 = 1000000;
                isDirt64 = 0;
            } else {
                passability64 = 0;
                isDirt64 = 0;
            }
        } else {
            map64 = null;
            passability64 = 1000000;
        }
        
            
        value70 = 0;
        dir70 = null;
        loc70 = rc.getLocation().translate(3, -3);
        if (rc.onTheMap(loc70)) {map70 = rc.senseMapInfo(loc70);
            if (map70.isWall()) {
                passability70 = 1000000;
                localWall7 |= (1 << 1);
                isDirt70 = 0;
            } else if (map70.isDirt()) {
                //passability70 = 1000000;
                passability70 = 1;
                //passability70 = 0;
                isDirt70 = 1;
            }
            else if (!map70.isPassable()) { // Not sure if this every happens
                passability70 = 1000000;
                isDirt70 = 0;
            } else {
                passability70 = 0;
                isDirt70 = 0;
            }
        } else {
            map70 = null;
            passability70 = 1000000;
        }
        
            
        value2 = 0;
        dir2 = null;
        loc2 = rc.getLocation().translate(-2, 4);
        if (rc.onTheMap(loc2)) {
            if (isWall(loc2)) passability2 = 1000000;
            else if(isSeen(loc2)) passability2 = 0;
            else passability2 = 1000000;
            
        } else {
            map2 = null;
            passability2 = 1000000;
        }
        
            
        value6 = 0;
        dir6 = null;
        loc6 = rc.getLocation().translate(2, 4);
        if (rc.onTheMap(loc6)) {
            if (isWall(loc6)) passability6 = 1000000;
            else if(isSeen(loc6)) passability6 = 0;
            else passability6 = 1000000;
            
        } else {
            map6 = null;
            passability6 = 1000000;
        }
        
            
        value18 = 0;
        dir18 = null;
        loc18 = rc.getLocation().translate(-4, 2);
        if (rc.onTheMap(loc18)) {
            if (isWall(loc18)) passability18 = 1000000;
            else if(isSeen(loc18)) passability18 = 0;
            else passability18 = 1000000;
            
        } else {
            map18 = null;
            passability18 = 1000000;
        }
        
            
        value26 = 0;
        dir26 = null;
        loc26 = rc.getLocation().translate(4, 2);
        if (rc.onTheMap(loc26)) {
            if (isWall(loc26)) passability26 = 1000000;
            else if(isSeen(loc26)) passability26 = 0;
            else passability26 = 1000000;
            
        } else {
            map26 = null;
            passability26 = 1000000;
        }
        
            
        value54 = 0;
        dir54 = null;
        loc54 = rc.getLocation().translate(-4, -2);
        if (rc.onTheMap(loc54)) {
            if (isWall(loc54)) passability54 = 1000000;
            else if(isSeen(loc54)) passability54 = 0;
            else passability54 = 1000000;
            
        } else {
            map54 = null;
            passability54 = 1000000;
        }
        
            
        value62 = 0;
        dir62 = null;
        loc62 = rc.getLocation().translate(4, -2);
        if (rc.onTheMap(loc62)) {
            if (isWall(loc62)) passability62 = 1000000;
            else if(isSeen(loc62)) passability62 = 0;
            else passability62 = 1000000;
            
        } else {
            map62 = null;
            passability62 = 1000000;
        }
        
            
        value74 = 0;
        dir74 = null;
        loc74 = rc.getLocation().translate(-2, -4);
        if (rc.onTheMap(loc74)) {map74 = rc.senseMapInfo(loc74);
            if (map74.isWall()) {
                passability74 = 1000000;
                localWall8 |= (1 << 6);
                isDirt74 = 0;
            } else if (map74.isDirt()) {
                //passability74 = 1000000;
                passability74 = 1;
                //passability74 = 0;
                isDirt74 = 1;
            }
            else if (!map74.isPassable()) { // Not sure if this every happens
                passability74 = 1000000;
                isDirt74 = 0;
            } else {
                passability74 = 0;
                isDirt74 = 0;
            }
        } else {
            map74 = null;
            passability74 = 1000000;
        }
        
            
        value78 = 0;
        dir78 = null;
        loc78 = rc.getLocation().translate(2, -4);
        if (rc.onTheMap(loc78)) {map78 = rc.senseMapInfo(loc78);
            if (map78.isWall()) {
                passability78 = 1000000;
                localWall8 |= (1 << 2);
                isDirt78 = 0;
            } else if (map78.isDirt()) {
                //passability78 = 1000000;
                passability78 = 1;
                //passability78 = 0;
                isDirt78 = 1;
            }
            else if (!map78.isPassable()) { // Not sure if this every happens
                passability78 = 1000000;
                isDirt78 = 0;
            } else {
                passability78 = 0;
                isDirt78 = 0;
            }
        } else {
            map78 = null;
            passability78 = 1000000;
        }
        
    }
    
    private static void updateGlobalVisionSW() throws GameActionException {
            
        value40 = 0;
        dir40 = null;
        loc40 = rc.getLocation().translate(0, 0);
        if (rc.onTheMap(loc40)) {
            if (isWall(loc40)) passability40 = 1000000;
            else if(isSeen(loc40)) passability40 = 0;
            else passability40 = 1000000;
            
        } else {
            map40 = null;
            passability40 = 1000000;
        }
        
            
        value31 = 0;
        dir31 = null;
        loc31 = rc.getLocation().translate(0, 1);
        if (rc.onTheMap(loc31)) {
            if (isWall(loc31)) passability31 = 1000000;
            else if(isSeen(loc31)) passability31 = 0;
            else passability31 = 1000000;
            
        } else {
            map31 = null;
            passability31 = 1000000;
        }
        
            
        value39 = 0;
        dir39 = null;
        loc39 = rc.getLocation().translate(-1, 0);
        if (rc.onTheMap(loc39)) {map39 = rc.senseMapInfo(loc39);
            if (map39.isWall()) {
                passability39 = 1000000;
                localWall4 |= (1 << 5);
                isDirt39 = 0;
            } else if (map39.isDirt()) {
                //passability39 = 1000000;
                passability39 = 1;
                //passability39 = 0;
                isDirt39 = 1;
            }
            else if (!map39.isPassable()) { // Not sure if this every happens
                passability39 = 1000000;
                isDirt39 = 0;
            } else {
                passability39 = 0;
                isDirt39 = 0;
            }
        } else {
            map39 = null;
            passability39 = 1000000;
        }
        
            
        value41 = 0;
        dir41 = null;
        loc41 = rc.getLocation().translate(1, 0);
        if (rc.onTheMap(loc41)) {
            if (isWall(loc41)) passability41 = 1000000;
            else if(isSeen(loc41)) passability41 = 0;
            else passability41 = 1000000;
            
        } else {
            map41 = null;
            passability41 = 1000000;
        }
        
            
        value49 = 0;
        dir49 = null;
        loc49 = rc.getLocation().translate(0, -1);
        if (rc.onTheMap(loc49)) {map49 = rc.senseMapInfo(loc49);
            if (map49.isWall()) {
                passability49 = 1000000;
                localWall5 |= (1 << 4);
                isDirt49 = 0;
            } else if (map49.isDirt()) {
                //passability49 = 1000000;
                passability49 = 1;
                //passability49 = 0;
                isDirt49 = 1;
            }
            else if (!map49.isPassable()) { // Not sure if this every happens
                passability49 = 1000000;
                isDirt49 = 0;
            } else {
                passability49 = 0;
                isDirt49 = 0;
            }
        } else {
            map49 = null;
            passability49 = 1000000;
        }
        
            
        value30 = 0;
        dir30 = null;
        loc30 = rc.getLocation().translate(-1, 1);
        if (rc.onTheMap(loc30)) {
            if (isWall(loc30)) passability30 = 1000000;
            else if(isSeen(loc30)) passability30 = 0;
            else passability30 = 1000000;
            
        } else {
            map30 = null;
            passability30 = 1000000;
        }
        
            
        value32 = 0;
        dir32 = null;
        loc32 = rc.getLocation().translate(1, 1);
        if (rc.onTheMap(loc32)) {
            if (isWall(loc32)) passability32 = 1000000;
            else if(isSeen(loc32)) passability32 = 0;
            else passability32 = 1000000;
            
        } else {
            map32 = null;
            passability32 = 1000000;
        }
        
            
        value48 = 0;
        dir48 = null;
        loc48 = rc.getLocation().translate(-1, -1);
        if (rc.onTheMap(loc48)) {map48 = rc.senseMapInfo(loc48);
            if (map48.isWall()) {
                passability48 = 1000000;
                localWall5 |= (1 << 5);
                isDirt48 = 0;
            } else if (map48.isDirt()) {
                //passability48 = 1000000;
                passability48 = 1;
                //passability48 = 0;
                isDirt48 = 1;
            }
            else if (!map48.isPassable()) { // Not sure if this every happens
                passability48 = 1000000;
                isDirt48 = 0;
            } else {
                passability48 = 0;
                isDirt48 = 0;
            }
        } else {
            map48 = null;
            passability48 = 1000000;
        }
        
            
        value50 = 0;
        dir50 = null;
        loc50 = rc.getLocation().translate(1, -1);
        if (rc.onTheMap(loc50)) {
            if (isWall(loc50)) passability50 = 1000000;
            else if(isSeen(loc50)) passability50 = 0;
            else passability50 = 1000000;
            
        } else {
            map50 = null;
            passability50 = 1000000;
        }
        
            
        value22 = 0;
        dir22 = null;
        loc22 = rc.getLocation().translate(0, 2);
        if (rc.onTheMap(loc22)) {
            if (isWall(loc22)) passability22 = 1000000;
            else if(isSeen(loc22)) passability22 = 0;
            else passability22 = 1000000;
            
        } else {
            map22 = null;
            passability22 = 1000000;
        }
        
            
        value38 = 0;
        dir38 = null;
        loc38 = rc.getLocation().translate(-2, 0);
        if (rc.onTheMap(loc38)) {map38 = rc.senseMapInfo(loc38);
            if (map38.isWall()) {
                passability38 = 1000000;
                localWall4 |= (1 << 6);
                isDirt38 = 0;
            } else if (map38.isDirt()) {
                //passability38 = 1000000;
                passability38 = 1;
                //passability38 = 0;
                isDirt38 = 1;
            }
            else if (!map38.isPassable()) { // Not sure if this every happens
                passability38 = 1000000;
                isDirt38 = 0;
            } else {
                passability38 = 0;
                isDirt38 = 0;
            }
        } else {
            map38 = null;
            passability38 = 1000000;
        }
        
            
        value42 = 0;
        dir42 = null;
        loc42 = rc.getLocation().translate(2, 0);
        if (rc.onTheMap(loc42)) {
            if (isWall(loc42)) passability42 = 1000000;
            else if(isSeen(loc42)) passability42 = 0;
            else passability42 = 1000000;
            
        } else {
            map42 = null;
            passability42 = 1000000;
        }
        
            
        value58 = 0;
        dir58 = null;
        loc58 = rc.getLocation().translate(0, -2);
        if (rc.onTheMap(loc58)) {map58 = rc.senseMapInfo(loc58);
            if (map58.isWall()) {
                passability58 = 1000000;
                localWall6 |= (1 << 4);
                isDirt58 = 0;
            } else if (map58.isDirt()) {
                //passability58 = 1000000;
                passability58 = 1;
                //passability58 = 0;
                isDirt58 = 1;
            }
            else if (!map58.isPassable()) { // Not sure if this every happens
                passability58 = 1000000;
                isDirt58 = 0;
            } else {
                passability58 = 0;
                isDirt58 = 0;
            }
        } else {
            map58 = null;
            passability58 = 1000000;
        }
        
            
        value21 = 0;
        dir21 = null;
        loc21 = rc.getLocation().translate(-1, 2);
        if (rc.onTheMap(loc21)) {
            if (isWall(loc21)) passability21 = 1000000;
            else if(isSeen(loc21)) passability21 = 0;
            else passability21 = 1000000;
            
        } else {
            map21 = null;
            passability21 = 1000000;
        }
        
            
        value23 = 0;
        dir23 = null;
        loc23 = rc.getLocation().translate(1, 2);
        if (rc.onTheMap(loc23)) {
            if (isWall(loc23)) passability23 = 1000000;
            else if(isSeen(loc23)) passability23 = 0;
            else passability23 = 1000000;
            
        } else {
            map23 = null;
            passability23 = 1000000;
        }
        
            
        value29 = 0;
        dir29 = null;
        loc29 = rc.getLocation().translate(-2, 1);
        if (rc.onTheMap(loc29)) {
            if (isWall(loc29)) passability29 = 1000000;
            else if(isSeen(loc29)) passability29 = 0;
            else passability29 = 1000000;
            
        } else {
            map29 = null;
            passability29 = 1000000;
        }
        
            
        value33 = 0;
        dir33 = null;
        loc33 = rc.getLocation().translate(2, 1);
        if (rc.onTheMap(loc33)) {
            if (isWall(loc33)) passability33 = 1000000;
            else if(isSeen(loc33)) passability33 = 0;
            else passability33 = 1000000;
            
        } else {
            map33 = null;
            passability33 = 1000000;
        }
        
            
        value47 = 0;
        dir47 = null;
        loc47 = rc.getLocation().translate(-2, -1);
        if (rc.onTheMap(loc47)) {map47 = rc.senseMapInfo(loc47);
            if (map47.isWall()) {
                passability47 = 1000000;
                localWall5 |= (1 << 6);
                isDirt47 = 0;
            } else if (map47.isDirt()) {
                //passability47 = 1000000;
                passability47 = 1;
                //passability47 = 0;
                isDirt47 = 1;
            }
            else if (!map47.isPassable()) { // Not sure if this every happens
                passability47 = 1000000;
                isDirt47 = 0;
            } else {
                passability47 = 0;
                isDirt47 = 0;
            }
        } else {
            map47 = null;
            passability47 = 1000000;
        }
        
            
        value51 = 0;
        dir51 = null;
        loc51 = rc.getLocation().translate(2, -1);
        if (rc.onTheMap(loc51)) {
            if (isWall(loc51)) passability51 = 1000000;
            else if(isSeen(loc51)) passability51 = 0;
            else passability51 = 1000000;
            
        } else {
            map51 = null;
            passability51 = 1000000;
        }
        
            
        value57 = 0;
        dir57 = null;
        loc57 = rc.getLocation().translate(-1, -2);
        if (rc.onTheMap(loc57)) {map57 = rc.senseMapInfo(loc57);
            if (map57.isWall()) {
                passability57 = 1000000;
                localWall6 |= (1 << 5);
                isDirt57 = 0;
            } else if (map57.isDirt()) {
                //passability57 = 1000000;
                passability57 = 1;
                //passability57 = 0;
                isDirt57 = 1;
            }
            else if (!map57.isPassable()) { // Not sure if this every happens
                passability57 = 1000000;
                isDirt57 = 0;
            } else {
                passability57 = 0;
                isDirt57 = 0;
            }
        } else {
            map57 = null;
            passability57 = 1000000;
        }
        
            
        value59 = 0;
        dir59 = null;
        loc59 = rc.getLocation().translate(1, -2);
        if (rc.onTheMap(loc59)) {
            if (isWall(loc59)) passability59 = 1000000;
            else if(isSeen(loc59)) passability59 = 0;
            else passability59 = 1000000;
            
        } else {
            map59 = null;
            passability59 = 1000000;
        }
        
            
        value20 = 0;
        dir20 = null;
        loc20 = rc.getLocation().translate(-2, 2);
        if (rc.onTheMap(loc20)) {
            if (isWall(loc20)) passability20 = 1000000;
            else if(isSeen(loc20)) passability20 = 0;
            else passability20 = 1000000;
            
        } else {
            map20 = null;
            passability20 = 1000000;
        }
        
            
        value24 = 0;
        dir24 = null;
        loc24 = rc.getLocation().translate(2, 2);
        if (rc.onTheMap(loc24)) {
            if (isWall(loc24)) passability24 = 1000000;
            else if(isSeen(loc24)) passability24 = 0;
            else passability24 = 1000000;
            
        } else {
            map24 = null;
            passability24 = 1000000;
        }
        
            
        value56 = 0;
        dir56 = null;
        loc56 = rc.getLocation().translate(-2, -2);
        if (rc.onTheMap(loc56)) {map56 = rc.senseMapInfo(loc56);
            if (map56.isWall()) {
                passability56 = 1000000;
                localWall6 |= (1 << 6);
                isDirt56 = 0;
            } else if (map56.isDirt()) {
                //passability56 = 1000000;
                passability56 = 1;
                //passability56 = 0;
                isDirt56 = 1;
            }
            else if (!map56.isPassable()) { // Not sure if this every happens
                passability56 = 1000000;
                isDirt56 = 0;
            } else {
                passability56 = 0;
                isDirt56 = 0;
            }
        } else {
            map56 = null;
            passability56 = 1000000;
        }
        
            
        value60 = 0;
        dir60 = null;
        loc60 = rc.getLocation().translate(2, -2);
        if (rc.onTheMap(loc60)) {
            if (isWall(loc60)) passability60 = 1000000;
            else if(isSeen(loc60)) passability60 = 0;
            else passability60 = 1000000;
            
        } else {
            map60 = null;
            passability60 = 1000000;
        }
        
            
        value13 = 0;
        dir13 = null;
        loc13 = rc.getLocation().translate(0, 3);
        if (rc.onTheMap(loc13)) {
            if (isWall(loc13)) passability13 = 1000000;
            else if(isSeen(loc13)) passability13 = 0;
            else passability13 = 1000000;
            
        } else {
            map13 = null;
            passability13 = 1000000;
        }
        
            
        value37 = 0;
        dir37 = null;
        loc37 = rc.getLocation().translate(-3, 0);
        if (rc.onTheMap(loc37)) {map37 = rc.senseMapInfo(loc37);
            if (map37.isWall()) {
                passability37 = 1000000;
                localWall4 |= (1 << 7);
                isDirt37 = 0;
            } else if (map37.isDirt()) {
                //passability37 = 1000000;
                passability37 = 1;
                //passability37 = 0;
                isDirt37 = 1;
            }
            else if (!map37.isPassable()) { // Not sure if this every happens
                passability37 = 1000000;
                isDirt37 = 0;
            } else {
                passability37 = 0;
                isDirt37 = 0;
            }
        } else {
            map37 = null;
            passability37 = 1000000;
        }
        
            
        value43 = 0;
        dir43 = null;
        loc43 = rc.getLocation().translate(3, 0);
        if (rc.onTheMap(loc43)) {
            if (isWall(loc43)) passability43 = 1000000;
            else if(isSeen(loc43)) passability43 = 0;
            else passability43 = 1000000;
            
        } else {
            map43 = null;
            passability43 = 1000000;
        }
        
            
        value67 = 0;
        dir67 = null;
        loc67 = rc.getLocation().translate(0, -3);
        if (rc.onTheMap(loc67)) {map67 = rc.senseMapInfo(loc67);
            if (map67.isWall()) {
                passability67 = 1000000;
                localWall7 |= (1 << 4);
                isDirt67 = 0;
            } else if (map67.isDirt()) {
                //passability67 = 1000000;
                passability67 = 1;
                //passability67 = 0;
                isDirt67 = 1;
            }
            else if (!map67.isPassable()) { // Not sure if this every happens
                passability67 = 1000000;
                isDirt67 = 0;
            } else {
                passability67 = 0;
                isDirt67 = 0;
            }
        } else {
            map67 = null;
            passability67 = 1000000;
        }
        
            
        value12 = 0;
        dir12 = null;
        loc12 = rc.getLocation().translate(-1, 3);
        if (rc.onTheMap(loc12)) {
            if (isWall(loc12)) passability12 = 1000000;
            else if(isSeen(loc12)) passability12 = 0;
            else passability12 = 1000000;
            
        } else {
            map12 = null;
            passability12 = 1000000;
        }
        
            
        value14 = 0;
        dir14 = null;
        loc14 = rc.getLocation().translate(1, 3);
        if (rc.onTheMap(loc14)) {
            if (isWall(loc14)) passability14 = 1000000;
            else if(isSeen(loc14)) passability14 = 0;
            else passability14 = 1000000;
            
        } else {
            map14 = null;
            passability14 = 1000000;
        }
        
            
        value28 = 0;
        dir28 = null;
        loc28 = rc.getLocation().translate(-3, 1);
        if (rc.onTheMap(loc28)) {
            if (isWall(loc28)) passability28 = 1000000;
            else if(isSeen(loc28)) passability28 = 0;
            else passability28 = 1000000;
            
        } else {
            map28 = null;
            passability28 = 1000000;
        }
        
            
        value34 = 0;
        dir34 = null;
        loc34 = rc.getLocation().translate(3, 1);
        if (rc.onTheMap(loc34)) {
            if (isWall(loc34)) passability34 = 1000000;
            else if(isSeen(loc34)) passability34 = 0;
            else passability34 = 1000000;
            
        } else {
            map34 = null;
            passability34 = 1000000;
        }
        
            
        value46 = 0;
        dir46 = null;
        loc46 = rc.getLocation().translate(-3, -1);
        if (rc.onTheMap(loc46)) {map46 = rc.senseMapInfo(loc46);
            if (map46.isWall()) {
                passability46 = 1000000;
                localWall5 |= (1 << 7);
                isDirt46 = 0;
            } else if (map46.isDirt()) {
                //passability46 = 1000000;
                passability46 = 1;
                //passability46 = 0;
                isDirt46 = 1;
            }
            else if (!map46.isPassable()) { // Not sure if this every happens
                passability46 = 1000000;
                isDirt46 = 0;
            } else {
                passability46 = 0;
                isDirt46 = 0;
            }
        } else {
            map46 = null;
            passability46 = 1000000;
        }
        
            
        value52 = 0;
        dir52 = null;
        loc52 = rc.getLocation().translate(3, -1);
        if (rc.onTheMap(loc52)) {
            if (isWall(loc52)) passability52 = 1000000;
            else if(isSeen(loc52)) passability52 = 0;
            else passability52 = 1000000;
            
        } else {
            map52 = null;
            passability52 = 1000000;
        }
        
            
        value66 = 0;
        dir66 = null;
        loc66 = rc.getLocation().translate(-1, -3);
        if (rc.onTheMap(loc66)) {map66 = rc.senseMapInfo(loc66);
            if (map66.isWall()) {
                passability66 = 1000000;
                localWall7 |= (1 << 5);
                isDirt66 = 0;
            } else if (map66.isDirt()) {
                //passability66 = 1000000;
                passability66 = 1;
                //passability66 = 0;
                isDirt66 = 1;
            }
            else if (!map66.isPassable()) { // Not sure if this every happens
                passability66 = 1000000;
                isDirt66 = 0;
            } else {
                passability66 = 0;
                isDirt66 = 0;
            }
        } else {
            map66 = null;
            passability66 = 1000000;
        }
        
            
        value68 = 0;
        dir68 = null;
        loc68 = rc.getLocation().translate(1, -3);
        if (rc.onTheMap(loc68)) {
            if (isWall(loc68)) passability68 = 1000000;
            else if(isSeen(loc68)) passability68 = 0;
            else passability68 = 1000000;
            
        } else {
            map68 = null;
            passability68 = 1000000;
        }
        
            
        value11 = 0;
        dir11 = null;
        loc11 = rc.getLocation().translate(-2, 3);
        if (rc.onTheMap(loc11)) {
            if (isWall(loc11)) passability11 = 1000000;
            else if(isSeen(loc11)) passability11 = 0;
            else passability11 = 1000000;
            
        } else {
            map11 = null;
            passability11 = 1000000;
        }
        
            
        value15 = 0;
        dir15 = null;
        loc15 = rc.getLocation().translate(2, 3);
        if (rc.onTheMap(loc15)) {
            if (isWall(loc15)) passability15 = 1000000;
            else if(isSeen(loc15)) passability15 = 0;
            else passability15 = 1000000;
            
        } else {
            map15 = null;
            passability15 = 1000000;
        }
        
            
        value19 = 0;
        dir19 = null;
        loc19 = rc.getLocation().translate(-3, 2);
        if (rc.onTheMap(loc19)) {
            if (isWall(loc19)) passability19 = 1000000;
            else if(isSeen(loc19)) passability19 = 0;
            else passability19 = 1000000;
            
        } else {
            map19 = null;
            passability19 = 1000000;
        }
        
            
        value25 = 0;
        dir25 = null;
        loc25 = rc.getLocation().translate(3, 2);
        if (rc.onTheMap(loc25)) {
            if (isWall(loc25)) passability25 = 1000000;
            else if(isSeen(loc25)) passability25 = 0;
            else passability25 = 1000000;
            
        } else {
            map25 = null;
            passability25 = 1000000;
        }
        
            
        value55 = 0;
        dir55 = null;
        loc55 = rc.getLocation().translate(-3, -2);
        if (rc.onTheMap(loc55)) {map55 = rc.senseMapInfo(loc55);
            if (map55.isWall()) {
                passability55 = 1000000;
                localWall6 |= (1 << 7);
                isDirt55 = 0;
            } else if (map55.isDirt()) {
                //passability55 = 1000000;
                passability55 = 1;
                //passability55 = 0;
                isDirt55 = 1;
            }
            else if (!map55.isPassable()) { // Not sure if this every happens
                passability55 = 1000000;
                isDirt55 = 0;
            } else {
                passability55 = 0;
                isDirt55 = 0;
            }
        } else {
            map55 = null;
            passability55 = 1000000;
        }
        
            
        value61 = 0;
        dir61 = null;
        loc61 = rc.getLocation().translate(3, -2);
        if (rc.onTheMap(loc61)) {
            if (isWall(loc61)) passability61 = 1000000;
            else if(isSeen(loc61)) passability61 = 0;
            else passability61 = 1000000;
            
        } else {
            map61 = null;
            passability61 = 1000000;
        }
        
            
        value65 = 0;
        dir65 = null;
        loc65 = rc.getLocation().translate(-2, -3);
        if (rc.onTheMap(loc65)) {map65 = rc.senseMapInfo(loc65);
            if (map65.isWall()) {
                passability65 = 1000000;
                localWall7 |= (1 << 6);
                isDirt65 = 0;
            } else if (map65.isDirt()) {
                //passability65 = 1000000;
                passability65 = 1;
                //passability65 = 0;
                isDirt65 = 1;
            }
            else if (!map65.isPassable()) { // Not sure if this every happens
                passability65 = 1000000;
                isDirt65 = 0;
            } else {
                passability65 = 0;
                isDirt65 = 0;
            }
        } else {
            map65 = null;
            passability65 = 1000000;
        }
        
            
        value69 = 0;
        dir69 = null;
        loc69 = rc.getLocation().translate(2, -3);
        if (rc.onTheMap(loc69)) {
            if (isWall(loc69)) passability69 = 1000000;
            else if(isSeen(loc69)) passability69 = 0;
            else passability69 = 1000000;
            
        } else {
            map69 = null;
            passability69 = 1000000;
        }
        
            
        value4 = 0;
        dir4 = null;
        loc4 = rc.getLocation().translate(0, 4);
        if (rc.onTheMap(loc4)) {
            if (isWall(loc4)) passability4 = 1000000;
            else if(isSeen(loc4)) passability4 = 0;
            else passability4 = 1000000;
            
        } else {
            map4 = null;
            passability4 = 1000000;
        }
        
            
        value36 = 0;
        dir36 = null;
        loc36 = rc.getLocation().translate(-4, 0);
        if (rc.onTheMap(loc36)) {map36 = rc.senseMapInfo(loc36);
            if (map36.isWall()) {
                passability36 = 1000000;
                localWall4 |= (1 << 8);
                isDirt36 = 0;
            } else if (map36.isDirt()) {
                //passability36 = 1000000;
                passability36 = 1;
                //passability36 = 0;
                isDirt36 = 1;
            }
            else if (!map36.isPassable()) { // Not sure if this every happens
                passability36 = 1000000;
                isDirt36 = 0;
            } else {
                passability36 = 0;
                isDirt36 = 0;
            }
        } else {
            map36 = null;
            passability36 = 1000000;
        }
        
            
        value44 = 0;
        dir44 = null;
        loc44 = rc.getLocation().translate(4, 0);
        if (rc.onTheMap(loc44)) {
            if (isWall(loc44)) passability44 = 1000000;
            else if(isSeen(loc44)) passability44 = 0;
            else passability44 = 1000000;
            
        } else {
            map44 = null;
            passability44 = 1000000;
        }
        
            
        value76 = 0;
        dir76 = null;
        loc76 = rc.getLocation().translate(0, -4);
        if (rc.onTheMap(loc76)) {map76 = rc.senseMapInfo(loc76);
            if (map76.isWall()) {
                passability76 = 1000000;
                localWall8 |= (1 << 4);
                isDirt76 = 0;
            } else if (map76.isDirt()) {
                //passability76 = 1000000;
                passability76 = 1;
                //passability76 = 0;
                isDirt76 = 1;
            }
            else if (!map76.isPassable()) { // Not sure if this every happens
                passability76 = 1000000;
                isDirt76 = 0;
            } else {
                passability76 = 0;
                isDirt76 = 0;
            }
        } else {
            map76 = null;
            passability76 = 1000000;
        }
        
            
        value3 = 0;
        dir3 = null;
        loc3 = rc.getLocation().translate(-1, 4);
        if (rc.onTheMap(loc3)) {
            if (isWall(loc3)) passability3 = 1000000;
            else if(isSeen(loc3)) passability3 = 0;
            else passability3 = 1000000;
            
        } else {
            map3 = null;
            passability3 = 1000000;
        }
        
            
        value5 = 0;
        dir5 = null;
        loc5 = rc.getLocation().translate(1, 4);
        if (rc.onTheMap(loc5)) {
            if (isWall(loc5)) passability5 = 1000000;
            else if(isSeen(loc5)) passability5 = 0;
            else passability5 = 1000000;
            
        } else {
            map5 = null;
            passability5 = 1000000;
        }
        
            
        value27 = 0;
        dir27 = null;
        loc27 = rc.getLocation().translate(-4, 1);
        if (rc.onTheMap(loc27)) {
            if (isWall(loc27)) passability27 = 1000000;
            else if(isSeen(loc27)) passability27 = 0;
            else passability27 = 1000000;
            
        } else {
            map27 = null;
            passability27 = 1000000;
        }
        
            
        value35 = 0;
        dir35 = null;
        loc35 = rc.getLocation().translate(4, 1);
        if (rc.onTheMap(loc35)) {
            if (isWall(loc35)) passability35 = 1000000;
            else if(isSeen(loc35)) passability35 = 0;
            else passability35 = 1000000;
            
        } else {
            map35 = null;
            passability35 = 1000000;
        }
        
            
        value45 = 0;
        dir45 = null;
        loc45 = rc.getLocation().translate(-4, -1);
        if (rc.onTheMap(loc45)) {map45 = rc.senseMapInfo(loc45);
            if (map45.isWall()) {
                passability45 = 1000000;
                localWall5 |= (1 << 8);
                isDirt45 = 0;
            } else if (map45.isDirt()) {
                //passability45 = 1000000;
                passability45 = 1;
                //passability45 = 0;
                isDirt45 = 1;
            }
            else if (!map45.isPassable()) { // Not sure if this every happens
                passability45 = 1000000;
                isDirt45 = 0;
            } else {
                passability45 = 0;
                isDirt45 = 0;
            }
        } else {
            map45 = null;
            passability45 = 1000000;
        }
        
            
        value53 = 0;
        dir53 = null;
        loc53 = rc.getLocation().translate(4, -1);
        if (rc.onTheMap(loc53)) {
            if (isWall(loc53)) passability53 = 1000000;
            else if(isSeen(loc53)) passability53 = 0;
            else passability53 = 1000000;
            
        } else {
            map53 = null;
            passability53 = 1000000;
        }
        
            
        value75 = 0;
        dir75 = null;
        loc75 = rc.getLocation().translate(-1, -4);
        if (rc.onTheMap(loc75)) {map75 = rc.senseMapInfo(loc75);
            if (map75.isWall()) {
                passability75 = 1000000;
                localWall8 |= (1 << 5);
                isDirt75 = 0;
            } else if (map75.isDirt()) {
                //passability75 = 1000000;
                passability75 = 1;
                //passability75 = 0;
                isDirt75 = 1;
            }
            else if (!map75.isPassable()) { // Not sure if this every happens
                passability75 = 1000000;
                isDirt75 = 0;
            } else {
                passability75 = 0;
                isDirt75 = 0;
            }
        } else {
            map75 = null;
            passability75 = 1000000;
        }
        
            
        value77 = 0;
        dir77 = null;
        loc77 = rc.getLocation().translate(1, -4);
        if (rc.onTheMap(loc77)) {
            if (isWall(loc77)) passability77 = 1000000;
            else if(isSeen(loc77)) passability77 = 0;
            else passability77 = 1000000;
            
        } else {
            map77 = null;
            passability77 = 1000000;
        }
        
            
        value10 = 0;
        dir10 = null;
        loc10 = rc.getLocation().translate(-3, 3);
        if (rc.onTheMap(loc10)) {
            if (isWall(loc10)) passability10 = 1000000;
            else if(isSeen(loc10)) passability10 = 0;
            else passability10 = 1000000;
            
        } else {
            map10 = null;
            passability10 = 1000000;
        }
        
            
        value16 = 0;
        dir16 = null;
        loc16 = rc.getLocation().translate(3, 3);
        if (rc.onTheMap(loc16)) {
            if (isWall(loc16)) passability16 = 1000000;
            else if(isSeen(loc16)) passability16 = 0;
            else passability16 = 1000000;
            
        } else {
            map16 = null;
            passability16 = 1000000;
        }
        
            
        value64 = 0;
        dir64 = null;
        loc64 = rc.getLocation().translate(-3, -3);
        if (rc.onTheMap(loc64)) {map64 = rc.senseMapInfo(loc64);
            if (map64.isWall()) {
                passability64 = 1000000;
                localWall7 |= (1 << 7);
                isDirt64 = 0;
            } else if (map64.isDirt()) {
                //passability64 = 1000000;
                passability64 = 1;
                //passability64 = 0;
                isDirt64 = 1;
            }
            else if (!map64.isPassable()) { // Not sure if this every happens
                passability64 = 1000000;
                isDirt64 = 0;
            } else {
                passability64 = 0;
                isDirt64 = 0;
            }
        } else {
            map64 = null;
            passability64 = 1000000;
        }
        
            
        value70 = 0;
        dir70 = null;
        loc70 = rc.getLocation().translate(3, -3);
        if (rc.onTheMap(loc70)) {
            if (isWall(loc70)) passability70 = 1000000;
            else if(isSeen(loc70)) passability70 = 0;
            else passability70 = 1000000;
            
        } else {
            map70 = null;
            passability70 = 1000000;
        }
        
            
        value2 = 0;
        dir2 = null;
        loc2 = rc.getLocation().translate(-2, 4);
        if (rc.onTheMap(loc2)) {
            if (isWall(loc2)) passability2 = 1000000;
            else if(isSeen(loc2)) passability2 = 0;
            else passability2 = 1000000;
            
        } else {
            map2 = null;
            passability2 = 1000000;
        }
        
            
        value6 = 0;
        dir6 = null;
        loc6 = rc.getLocation().translate(2, 4);
        if (rc.onTheMap(loc6)) {
            if (isWall(loc6)) passability6 = 1000000;
            else if(isSeen(loc6)) passability6 = 0;
            else passability6 = 1000000;
            
        } else {
            map6 = null;
            passability6 = 1000000;
        }
        
            
        value18 = 0;
        dir18 = null;
        loc18 = rc.getLocation().translate(-4, 2);
        if (rc.onTheMap(loc18)) {
            if (isWall(loc18)) passability18 = 1000000;
            else if(isSeen(loc18)) passability18 = 0;
            else passability18 = 1000000;
            
        } else {
            map18 = null;
            passability18 = 1000000;
        }
        
            
        value26 = 0;
        dir26 = null;
        loc26 = rc.getLocation().translate(4, 2);
        if (rc.onTheMap(loc26)) {
            if (isWall(loc26)) passability26 = 1000000;
            else if(isSeen(loc26)) passability26 = 0;
            else passability26 = 1000000;
            
        } else {
            map26 = null;
            passability26 = 1000000;
        }
        
            
        value54 = 0;
        dir54 = null;
        loc54 = rc.getLocation().translate(-4, -2);
        if (rc.onTheMap(loc54)) {map54 = rc.senseMapInfo(loc54);
            if (map54.isWall()) {
                passability54 = 1000000;
                localWall6 |= (1 << 8);
                isDirt54 = 0;
            } else if (map54.isDirt()) {
                //passability54 = 1000000;
                passability54 = 1;
                //passability54 = 0;
                isDirt54 = 1;
            }
            else if (!map54.isPassable()) { // Not sure if this every happens
                passability54 = 1000000;
                isDirt54 = 0;
            } else {
                passability54 = 0;
                isDirt54 = 0;
            }
        } else {
            map54 = null;
            passability54 = 1000000;
        }
        
            
        value62 = 0;
        dir62 = null;
        loc62 = rc.getLocation().translate(4, -2);
        if (rc.onTheMap(loc62)) {
            if (isWall(loc62)) passability62 = 1000000;
            else if(isSeen(loc62)) passability62 = 0;
            else passability62 = 1000000;
            
        } else {
            map62 = null;
            passability62 = 1000000;
        }
        
            
        value74 = 0;
        dir74 = null;
        loc74 = rc.getLocation().translate(-2, -4);
        if (rc.onTheMap(loc74)) {map74 = rc.senseMapInfo(loc74);
            if (map74.isWall()) {
                passability74 = 1000000;
                localWall8 |= (1 << 6);
                isDirt74 = 0;
            } else if (map74.isDirt()) {
                //passability74 = 1000000;
                passability74 = 1;
                //passability74 = 0;
                isDirt74 = 1;
            }
            else if (!map74.isPassable()) { // Not sure if this every happens
                passability74 = 1000000;
                isDirt74 = 0;
            } else {
                passability74 = 0;
                isDirt74 = 0;
            }
        } else {
            map74 = null;
            passability74 = 1000000;
        }
        
            
        value78 = 0;
        dir78 = null;
        loc78 = rc.getLocation().translate(2, -4);
        if (rc.onTheMap(loc78)) {
            if (isWall(loc78)) passability78 = 1000000;
            else if(isSeen(loc78)) passability78 = 0;
            else passability78 = 1000000;
            
        } else {
            map78 = null;
            passability78 = 1000000;
        }
        
    }
    
    private static void updateGlobalVisionW() throws GameActionException {
            
        value40 = 0;
        dir40 = null;
        loc40 = rc.getLocation().translate(0, 0);
        if (rc.onTheMap(loc40)) {
            if (isWall(loc40)) passability40 = 1000000;
            else if(isSeen(loc40)) passability40 = 0;
            else passability40 = 1000000;
            
        } else {
            map40 = null;
            passability40 = 1000000;
        }
        
            
        value31 = 0;
        dir31 = null;
        loc31 = rc.getLocation().translate(0, 1);
        if (rc.onTheMap(loc31)) {
            if (isWall(loc31)) passability31 = 1000000;
            else if(isSeen(loc31)) passability31 = 0;
            else passability31 = 1000000;
            
        } else {
            map31 = null;
            passability31 = 1000000;
        }
        
            
        value39 = 0;
        dir39 = null;
        loc39 = rc.getLocation().translate(-1, 0);
        if (rc.onTheMap(loc39)) {map39 = rc.senseMapInfo(loc39);
            if (map39.isWall()) {
                passability39 = 1000000;
                localWall4 |= (1 << 5);
                isDirt39 = 0;
            } else if (map39.isDirt()) {
                //passability39 = 1000000;
                passability39 = 1;
                //passability39 = 0;
                isDirt39 = 1;
            }
            else if (!map39.isPassable()) { // Not sure if this every happens
                passability39 = 1000000;
                isDirt39 = 0;
            } else {
                passability39 = 0;
                isDirt39 = 0;
            }
        } else {
            map39 = null;
            passability39 = 1000000;
        }
        
            
        value41 = 0;
        dir41 = null;
        loc41 = rc.getLocation().translate(1, 0);
        if (rc.onTheMap(loc41)) {
            if (isWall(loc41)) passability41 = 1000000;
            else if(isSeen(loc41)) passability41 = 0;
            else passability41 = 1000000;
            
        } else {
            map41 = null;
            passability41 = 1000000;
        }
        
            
        value49 = 0;
        dir49 = null;
        loc49 = rc.getLocation().translate(0, -1);
        if (rc.onTheMap(loc49)) {
            if (isWall(loc49)) passability49 = 1000000;
            else if(isSeen(loc49)) passability49 = 0;
            else passability49 = 1000000;
            
        } else {
            map49 = null;
            passability49 = 1000000;
        }
        
            
        value30 = 0;
        dir30 = null;
        loc30 = rc.getLocation().translate(-1, 1);
        if (rc.onTheMap(loc30)) {map30 = rc.senseMapInfo(loc30);
            if (map30.isWall()) {
                passability30 = 1000000;
                localWall3 |= (1 << 5);
                isDirt30 = 0;
            } else if (map30.isDirt()) {
                //passability30 = 1000000;
                passability30 = 1;
                //passability30 = 0;
                isDirt30 = 1;
            }
            else if (!map30.isPassable()) { // Not sure if this every happens
                passability30 = 1000000;
                isDirt30 = 0;
            } else {
                passability30 = 0;
                isDirt30 = 0;
            }
        } else {
            map30 = null;
            passability30 = 1000000;
        }
        
            
        value32 = 0;
        dir32 = null;
        loc32 = rc.getLocation().translate(1, 1);
        if (rc.onTheMap(loc32)) {
            if (isWall(loc32)) passability32 = 1000000;
            else if(isSeen(loc32)) passability32 = 0;
            else passability32 = 1000000;
            
        } else {
            map32 = null;
            passability32 = 1000000;
        }
        
            
        value48 = 0;
        dir48 = null;
        loc48 = rc.getLocation().translate(-1, -1);
        if (rc.onTheMap(loc48)) {map48 = rc.senseMapInfo(loc48);
            if (map48.isWall()) {
                passability48 = 1000000;
                localWall5 |= (1 << 5);
                isDirt48 = 0;
            } else if (map48.isDirt()) {
                //passability48 = 1000000;
                passability48 = 1;
                //passability48 = 0;
                isDirt48 = 1;
            }
            else if (!map48.isPassable()) { // Not sure if this every happens
                passability48 = 1000000;
                isDirt48 = 0;
            } else {
                passability48 = 0;
                isDirt48 = 0;
            }
        } else {
            map48 = null;
            passability48 = 1000000;
        }
        
            
        value50 = 0;
        dir50 = null;
        loc50 = rc.getLocation().translate(1, -1);
        if (rc.onTheMap(loc50)) {
            if (isWall(loc50)) passability50 = 1000000;
            else if(isSeen(loc50)) passability50 = 0;
            else passability50 = 1000000;
            
        } else {
            map50 = null;
            passability50 = 1000000;
        }
        
            
        value22 = 0;
        dir22 = null;
        loc22 = rc.getLocation().translate(0, 2);
        if (rc.onTheMap(loc22)) {
            if (isWall(loc22)) passability22 = 1000000;
            else if(isSeen(loc22)) passability22 = 0;
            else passability22 = 1000000;
            
        } else {
            map22 = null;
            passability22 = 1000000;
        }
        
            
        value38 = 0;
        dir38 = null;
        loc38 = rc.getLocation().translate(-2, 0);
        if (rc.onTheMap(loc38)) {map38 = rc.senseMapInfo(loc38);
            if (map38.isWall()) {
                passability38 = 1000000;
                localWall4 |= (1 << 6);
                isDirt38 = 0;
            } else if (map38.isDirt()) {
                //passability38 = 1000000;
                passability38 = 1;
                //passability38 = 0;
                isDirt38 = 1;
            }
            else if (!map38.isPassable()) { // Not sure if this every happens
                passability38 = 1000000;
                isDirt38 = 0;
            } else {
                passability38 = 0;
                isDirt38 = 0;
            }
        } else {
            map38 = null;
            passability38 = 1000000;
        }
        
            
        value42 = 0;
        dir42 = null;
        loc42 = rc.getLocation().translate(2, 0);
        if (rc.onTheMap(loc42)) {
            if (isWall(loc42)) passability42 = 1000000;
            else if(isSeen(loc42)) passability42 = 0;
            else passability42 = 1000000;
            
        } else {
            map42 = null;
            passability42 = 1000000;
        }
        
            
        value58 = 0;
        dir58 = null;
        loc58 = rc.getLocation().translate(0, -2);
        if (rc.onTheMap(loc58)) {
            if (isWall(loc58)) passability58 = 1000000;
            else if(isSeen(loc58)) passability58 = 0;
            else passability58 = 1000000;
            
        } else {
            map58 = null;
            passability58 = 1000000;
        }
        
            
        value21 = 0;
        dir21 = null;
        loc21 = rc.getLocation().translate(-1, 2);
        if (rc.onTheMap(loc21)) {
            if (isWall(loc21)) passability21 = 1000000;
            else if(isSeen(loc21)) passability21 = 0;
            else passability21 = 1000000;
            
        } else {
            map21 = null;
            passability21 = 1000000;
        }
        
            
        value23 = 0;
        dir23 = null;
        loc23 = rc.getLocation().translate(1, 2);
        if (rc.onTheMap(loc23)) {
            if (isWall(loc23)) passability23 = 1000000;
            else if(isSeen(loc23)) passability23 = 0;
            else passability23 = 1000000;
            
        } else {
            map23 = null;
            passability23 = 1000000;
        }
        
            
        value29 = 0;
        dir29 = null;
        loc29 = rc.getLocation().translate(-2, 1);
        if (rc.onTheMap(loc29)) {map29 = rc.senseMapInfo(loc29);
            if (map29.isWall()) {
                passability29 = 1000000;
                localWall3 |= (1 << 6);
                isDirt29 = 0;
            } else if (map29.isDirt()) {
                //passability29 = 1000000;
                passability29 = 1;
                //passability29 = 0;
                isDirt29 = 1;
            }
            else if (!map29.isPassable()) { // Not sure if this every happens
                passability29 = 1000000;
                isDirt29 = 0;
            } else {
                passability29 = 0;
                isDirt29 = 0;
            }
        } else {
            map29 = null;
            passability29 = 1000000;
        }
        
            
        value33 = 0;
        dir33 = null;
        loc33 = rc.getLocation().translate(2, 1);
        if (rc.onTheMap(loc33)) {
            if (isWall(loc33)) passability33 = 1000000;
            else if(isSeen(loc33)) passability33 = 0;
            else passability33 = 1000000;
            
        } else {
            map33 = null;
            passability33 = 1000000;
        }
        
            
        value47 = 0;
        dir47 = null;
        loc47 = rc.getLocation().translate(-2, -1);
        if (rc.onTheMap(loc47)) {map47 = rc.senseMapInfo(loc47);
            if (map47.isWall()) {
                passability47 = 1000000;
                localWall5 |= (1 << 6);
                isDirt47 = 0;
            } else if (map47.isDirt()) {
                //passability47 = 1000000;
                passability47 = 1;
                //passability47 = 0;
                isDirt47 = 1;
            }
            else if (!map47.isPassable()) { // Not sure if this every happens
                passability47 = 1000000;
                isDirt47 = 0;
            } else {
                passability47 = 0;
                isDirt47 = 0;
            }
        } else {
            map47 = null;
            passability47 = 1000000;
        }
        
            
        value51 = 0;
        dir51 = null;
        loc51 = rc.getLocation().translate(2, -1);
        if (rc.onTheMap(loc51)) {
            if (isWall(loc51)) passability51 = 1000000;
            else if(isSeen(loc51)) passability51 = 0;
            else passability51 = 1000000;
            
        } else {
            map51 = null;
            passability51 = 1000000;
        }
        
            
        value57 = 0;
        dir57 = null;
        loc57 = rc.getLocation().translate(-1, -2);
        if (rc.onTheMap(loc57)) {
            if (isWall(loc57)) passability57 = 1000000;
            else if(isSeen(loc57)) passability57 = 0;
            else passability57 = 1000000;
            
        } else {
            map57 = null;
            passability57 = 1000000;
        }
        
            
        value59 = 0;
        dir59 = null;
        loc59 = rc.getLocation().translate(1, -2);
        if (rc.onTheMap(loc59)) {
            if (isWall(loc59)) passability59 = 1000000;
            else if(isSeen(loc59)) passability59 = 0;
            else passability59 = 1000000;
            
        } else {
            map59 = null;
            passability59 = 1000000;
        }
        
            
        value20 = 0;
        dir20 = null;
        loc20 = rc.getLocation().translate(-2, 2);
        if (rc.onTheMap(loc20)) {map20 = rc.senseMapInfo(loc20);
            if (map20.isWall()) {
                passability20 = 1000000;
                localWall2 |= (1 << 6);
                isDirt20 = 0;
            } else if (map20.isDirt()) {
                //passability20 = 1000000;
                passability20 = 1;
                //passability20 = 0;
                isDirt20 = 1;
            }
            else if (!map20.isPassable()) { // Not sure if this every happens
                passability20 = 1000000;
                isDirt20 = 0;
            } else {
                passability20 = 0;
                isDirt20 = 0;
            }
        } else {
            map20 = null;
            passability20 = 1000000;
        }
        
            
        value24 = 0;
        dir24 = null;
        loc24 = rc.getLocation().translate(2, 2);
        if (rc.onTheMap(loc24)) {
            if (isWall(loc24)) passability24 = 1000000;
            else if(isSeen(loc24)) passability24 = 0;
            else passability24 = 1000000;
            
        } else {
            map24 = null;
            passability24 = 1000000;
        }
        
            
        value56 = 0;
        dir56 = null;
        loc56 = rc.getLocation().translate(-2, -2);
        if (rc.onTheMap(loc56)) {map56 = rc.senseMapInfo(loc56);
            if (map56.isWall()) {
                passability56 = 1000000;
                localWall6 |= (1 << 6);
                isDirt56 = 0;
            } else if (map56.isDirt()) {
                //passability56 = 1000000;
                passability56 = 1;
                //passability56 = 0;
                isDirt56 = 1;
            }
            else if (!map56.isPassable()) { // Not sure if this every happens
                passability56 = 1000000;
                isDirt56 = 0;
            } else {
                passability56 = 0;
                isDirt56 = 0;
            }
        } else {
            map56 = null;
            passability56 = 1000000;
        }
        
            
        value60 = 0;
        dir60 = null;
        loc60 = rc.getLocation().translate(2, -2);
        if (rc.onTheMap(loc60)) {
            if (isWall(loc60)) passability60 = 1000000;
            else if(isSeen(loc60)) passability60 = 0;
            else passability60 = 1000000;
            
        } else {
            map60 = null;
            passability60 = 1000000;
        }
        
            
        value13 = 0;
        dir13 = null;
        loc13 = rc.getLocation().translate(0, 3);
        if (rc.onTheMap(loc13)) {
            if (isWall(loc13)) passability13 = 1000000;
            else if(isSeen(loc13)) passability13 = 0;
            else passability13 = 1000000;
            
        } else {
            map13 = null;
            passability13 = 1000000;
        }
        
            
        value37 = 0;
        dir37 = null;
        loc37 = rc.getLocation().translate(-3, 0);
        if (rc.onTheMap(loc37)) {map37 = rc.senseMapInfo(loc37);
            if (map37.isWall()) {
                passability37 = 1000000;
                localWall4 |= (1 << 7);
                isDirt37 = 0;
            } else if (map37.isDirt()) {
                //passability37 = 1000000;
                passability37 = 1;
                //passability37 = 0;
                isDirt37 = 1;
            }
            else if (!map37.isPassable()) { // Not sure if this every happens
                passability37 = 1000000;
                isDirt37 = 0;
            } else {
                passability37 = 0;
                isDirt37 = 0;
            }
        } else {
            map37 = null;
            passability37 = 1000000;
        }
        
            
        value43 = 0;
        dir43 = null;
        loc43 = rc.getLocation().translate(3, 0);
        if (rc.onTheMap(loc43)) {
            if (isWall(loc43)) passability43 = 1000000;
            else if(isSeen(loc43)) passability43 = 0;
            else passability43 = 1000000;
            
        } else {
            map43 = null;
            passability43 = 1000000;
        }
        
            
        value67 = 0;
        dir67 = null;
        loc67 = rc.getLocation().translate(0, -3);
        if (rc.onTheMap(loc67)) {
            if (isWall(loc67)) passability67 = 1000000;
            else if(isSeen(loc67)) passability67 = 0;
            else passability67 = 1000000;
            
        } else {
            map67 = null;
            passability67 = 1000000;
        }
        
            
        value12 = 0;
        dir12 = null;
        loc12 = rc.getLocation().translate(-1, 3);
        if (rc.onTheMap(loc12)) {
            if (isWall(loc12)) passability12 = 1000000;
            else if(isSeen(loc12)) passability12 = 0;
            else passability12 = 1000000;
            
        } else {
            map12 = null;
            passability12 = 1000000;
        }
        
            
        value14 = 0;
        dir14 = null;
        loc14 = rc.getLocation().translate(1, 3);
        if (rc.onTheMap(loc14)) {
            if (isWall(loc14)) passability14 = 1000000;
            else if(isSeen(loc14)) passability14 = 0;
            else passability14 = 1000000;
            
        } else {
            map14 = null;
            passability14 = 1000000;
        }
        
            
        value28 = 0;
        dir28 = null;
        loc28 = rc.getLocation().translate(-3, 1);
        if (rc.onTheMap(loc28)) {map28 = rc.senseMapInfo(loc28);
            if (map28.isWall()) {
                passability28 = 1000000;
                localWall3 |= (1 << 7);
                isDirt28 = 0;
            } else if (map28.isDirt()) {
                //passability28 = 1000000;
                passability28 = 1;
                //passability28 = 0;
                isDirt28 = 1;
            }
            else if (!map28.isPassable()) { // Not sure if this every happens
                passability28 = 1000000;
                isDirt28 = 0;
            } else {
                passability28 = 0;
                isDirt28 = 0;
            }
        } else {
            map28 = null;
            passability28 = 1000000;
        }
        
            
        value34 = 0;
        dir34 = null;
        loc34 = rc.getLocation().translate(3, 1);
        if (rc.onTheMap(loc34)) {
            if (isWall(loc34)) passability34 = 1000000;
            else if(isSeen(loc34)) passability34 = 0;
            else passability34 = 1000000;
            
        } else {
            map34 = null;
            passability34 = 1000000;
        }
        
            
        value46 = 0;
        dir46 = null;
        loc46 = rc.getLocation().translate(-3, -1);
        if (rc.onTheMap(loc46)) {map46 = rc.senseMapInfo(loc46);
            if (map46.isWall()) {
                passability46 = 1000000;
                localWall5 |= (1 << 7);
                isDirt46 = 0;
            } else if (map46.isDirt()) {
                //passability46 = 1000000;
                passability46 = 1;
                //passability46 = 0;
                isDirt46 = 1;
            }
            else if (!map46.isPassable()) { // Not sure if this every happens
                passability46 = 1000000;
                isDirt46 = 0;
            } else {
                passability46 = 0;
                isDirt46 = 0;
            }
        } else {
            map46 = null;
            passability46 = 1000000;
        }
        
            
        value52 = 0;
        dir52 = null;
        loc52 = rc.getLocation().translate(3, -1);
        if (rc.onTheMap(loc52)) {
            if (isWall(loc52)) passability52 = 1000000;
            else if(isSeen(loc52)) passability52 = 0;
            else passability52 = 1000000;
            
        } else {
            map52 = null;
            passability52 = 1000000;
        }
        
            
        value66 = 0;
        dir66 = null;
        loc66 = rc.getLocation().translate(-1, -3);
        if (rc.onTheMap(loc66)) {
            if (isWall(loc66)) passability66 = 1000000;
            else if(isSeen(loc66)) passability66 = 0;
            else passability66 = 1000000;
            
        } else {
            map66 = null;
            passability66 = 1000000;
        }
        
            
        value68 = 0;
        dir68 = null;
        loc68 = rc.getLocation().translate(1, -3);
        if (rc.onTheMap(loc68)) {
            if (isWall(loc68)) passability68 = 1000000;
            else if(isSeen(loc68)) passability68 = 0;
            else passability68 = 1000000;
            
        } else {
            map68 = null;
            passability68 = 1000000;
        }
        
            
        value11 = 0;
        dir11 = null;
        loc11 = rc.getLocation().translate(-2, 3);
        if (rc.onTheMap(loc11)) {
            if (isWall(loc11)) passability11 = 1000000;
            else if(isSeen(loc11)) passability11 = 0;
            else passability11 = 1000000;
            
        } else {
            map11 = null;
            passability11 = 1000000;
        }
        
            
        value15 = 0;
        dir15 = null;
        loc15 = rc.getLocation().translate(2, 3);
        if (rc.onTheMap(loc15)) {
            if (isWall(loc15)) passability15 = 1000000;
            else if(isSeen(loc15)) passability15 = 0;
            else passability15 = 1000000;
            
        } else {
            map15 = null;
            passability15 = 1000000;
        }
        
            
        value19 = 0;
        dir19 = null;
        loc19 = rc.getLocation().translate(-3, 2);
        if (rc.onTheMap(loc19)) {map19 = rc.senseMapInfo(loc19);
            if (map19.isWall()) {
                passability19 = 1000000;
                localWall2 |= (1 << 7);
                isDirt19 = 0;
            } else if (map19.isDirt()) {
                //passability19 = 1000000;
                passability19 = 1;
                //passability19 = 0;
                isDirt19 = 1;
            }
            else if (!map19.isPassable()) { // Not sure if this every happens
                passability19 = 1000000;
                isDirt19 = 0;
            } else {
                passability19 = 0;
                isDirt19 = 0;
            }
        } else {
            map19 = null;
            passability19 = 1000000;
        }
        
            
        value25 = 0;
        dir25 = null;
        loc25 = rc.getLocation().translate(3, 2);
        if (rc.onTheMap(loc25)) {
            if (isWall(loc25)) passability25 = 1000000;
            else if(isSeen(loc25)) passability25 = 0;
            else passability25 = 1000000;
            
        } else {
            map25 = null;
            passability25 = 1000000;
        }
        
            
        value55 = 0;
        dir55 = null;
        loc55 = rc.getLocation().translate(-3, -2);
        if (rc.onTheMap(loc55)) {map55 = rc.senseMapInfo(loc55);
            if (map55.isWall()) {
                passability55 = 1000000;
                localWall6 |= (1 << 7);
                isDirt55 = 0;
            } else if (map55.isDirt()) {
                //passability55 = 1000000;
                passability55 = 1;
                //passability55 = 0;
                isDirt55 = 1;
            }
            else if (!map55.isPassable()) { // Not sure if this every happens
                passability55 = 1000000;
                isDirt55 = 0;
            } else {
                passability55 = 0;
                isDirt55 = 0;
            }
        } else {
            map55 = null;
            passability55 = 1000000;
        }
        
            
        value61 = 0;
        dir61 = null;
        loc61 = rc.getLocation().translate(3, -2);
        if (rc.onTheMap(loc61)) {
            if (isWall(loc61)) passability61 = 1000000;
            else if(isSeen(loc61)) passability61 = 0;
            else passability61 = 1000000;
            
        } else {
            map61 = null;
            passability61 = 1000000;
        }
        
            
        value65 = 0;
        dir65 = null;
        loc65 = rc.getLocation().translate(-2, -3);
        if (rc.onTheMap(loc65)) {
            if (isWall(loc65)) passability65 = 1000000;
            else if(isSeen(loc65)) passability65 = 0;
            else passability65 = 1000000;
            
        } else {
            map65 = null;
            passability65 = 1000000;
        }
        
            
        value69 = 0;
        dir69 = null;
        loc69 = rc.getLocation().translate(2, -3);
        if (rc.onTheMap(loc69)) {
            if (isWall(loc69)) passability69 = 1000000;
            else if(isSeen(loc69)) passability69 = 0;
            else passability69 = 1000000;
            
        } else {
            map69 = null;
            passability69 = 1000000;
        }
        
            
        value4 = 0;
        dir4 = null;
        loc4 = rc.getLocation().translate(0, 4);
        if (rc.onTheMap(loc4)) {
            if (isWall(loc4)) passability4 = 1000000;
            else if(isSeen(loc4)) passability4 = 0;
            else passability4 = 1000000;
            
        } else {
            map4 = null;
            passability4 = 1000000;
        }
        
            
        value36 = 0;
        dir36 = null;
        loc36 = rc.getLocation().translate(-4, 0);
        if (rc.onTheMap(loc36)) {map36 = rc.senseMapInfo(loc36);
            if (map36.isWall()) {
                passability36 = 1000000;
                localWall4 |= (1 << 8);
                isDirt36 = 0;
            } else if (map36.isDirt()) {
                //passability36 = 1000000;
                passability36 = 1;
                //passability36 = 0;
                isDirt36 = 1;
            }
            else if (!map36.isPassable()) { // Not sure if this every happens
                passability36 = 1000000;
                isDirt36 = 0;
            } else {
                passability36 = 0;
                isDirt36 = 0;
            }
        } else {
            map36 = null;
            passability36 = 1000000;
        }
        
            
        value44 = 0;
        dir44 = null;
        loc44 = rc.getLocation().translate(4, 0);
        if (rc.onTheMap(loc44)) {
            if (isWall(loc44)) passability44 = 1000000;
            else if(isSeen(loc44)) passability44 = 0;
            else passability44 = 1000000;
            
        } else {
            map44 = null;
            passability44 = 1000000;
        }
        
            
        value76 = 0;
        dir76 = null;
        loc76 = rc.getLocation().translate(0, -4);
        if (rc.onTheMap(loc76)) {
            if (isWall(loc76)) passability76 = 1000000;
            else if(isSeen(loc76)) passability76 = 0;
            else passability76 = 1000000;
            
        } else {
            map76 = null;
            passability76 = 1000000;
        }
        
            
        value3 = 0;
        dir3 = null;
        loc3 = rc.getLocation().translate(-1, 4);
        if (rc.onTheMap(loc3)) {
            if (isWall(loc3)) passability3 = 1000000;
            else if(isSeen(loc3)) passability3 = 0;
            else passability3 = 1000000;
            
        } else {
            map3 = null;
            passability3 = 1000000;
        }
        
            
        value5 = 0;
        dir5 = null;
        loc5 = rc.getLocation().translate(1, 4);
        if (rc.onTheMap(loc5)) {
            if (isWall(loc5)) passability5 = 1000000;
            else if(isSeen(loc5)) passability5 = 0;
            else passability5 = 1000000;
            
        } else {
            map5 = null;
            passability5 = 1000000;
        }
        
            
        value27 = 0;
        dir27 = null;
        loc27 = rc.getLocation().translate(-4, 1);
        if (rc.onTheMap(loc27)) {map27 = rc.senseMapInfo(loc27);
            if (map27.isWall()) {
                passability27 = 1000000;
                localWall3 |= (1 << 8);
                isDirt27 = 0;
            } else if (map27.isDirt()) {
                //passability27 = 1000000;
                passability27 = 1;
                //passability27 = 0;
                isDirt27 = 1;
            }
            else if (!map27.isPassable()) { // Not sure if this every happens
                passability27 = 1000000;
                isDirt27 = 0;
            } else {
                passability27 = 0;
                isDirt27 = 0;
            }
        } else {
            map27 = null;
            passability27 = 1000000;
        }
        
            
        value35 = 0;
        dir35 = null;
        loc35 = rc.getLocation().translate(4, 1);
        if (rc.onTheMap(loc35)) {
            if (isWall(loc35)) passability35 = 1000000;
            else if(isSeen(loc35)) passability35 = 0;
            else passability35 = 1000000;
            
        } else {
            map35 = null;
            passability35 = 1000000;
        }
        
            
        value45 = 0;
        dir45 = null;
        loc45 = rc.getLocation().translate(-4, -1);
        if (rc.onTheMap(loc45)) {map45 = rc.senseMapInfo(loc45);
            if (map45.isWall()) {
                passability45 = 1000000;
                localWall5 |= (1 << 8);
                isDirt45 = 0;
            } else if (map45.isDirt()) {
                //passability45 = 1000000;
                passability45 = 1;
                //passability45 = 0;
                isDirt45 = 1;
            }
            else if (!map45.isPassable()) { // Not sure if this every happens
                passability45 = 1000000;
                isDirt45 = 0;
            } else {
                passability45 = 0;
                isDirt45 = 0;
            }
        } else {
            map45 = null;
            passability45 = 1000000;
        }
        
            
        value53 = 0;
        dir53 = null;
        loc53 = rc.getLocation().translate(4, -1);
        if (rc.onTheMap(loc53)) {
            if (isWall(loc53)) passability53 = 1000000;
            else if(isSeen(loc53)) passability53 = 0;
            else passability53 = 1000000;
            
        } else {
            map53 = null;
            passability53 = 1000000;
        }
        
            
        value75 = 0;
        dir75 = null;
        loc75 = rc.getLocation().translate(-1, -4);
        if (rc.onTheMap(loc75)) {
            if (isWall(loc75)) passability75 = 1000000;
            else if(isSeen(loc75)) passability75 = 0;
            else passability75 = 1000000;
            
        } else {
            map75 = null;
            passability75 = 1000000;
        }
        
            
        value77 = 0;
        dir77 = null;
        loc77 = rc.getLocation().translate(1, -4);
        if (rc.onTheMap(loc77)) {
            if (isWall(loc77)) passability77 = 1000000;
            else if(isSeen(loc77)) passability77 = 0;
            else passability77 = 1000000;
            
        } else {
            map77 = null;
            passability77 = 1000000;
        }
        
            
        value10 = 0;
        dir10 = null;
        loc10 = rc.getLocation().translate(-3, 3);
        if (rc.onTheMap(loc10)) {map10 = rc.senseMapInfo(loc10);
            if (map10.isWall()) {
                passability10 = 1000000;
                localWall1 |= (1 << 7);
                isDirt10 = 0;
            } else if (map10.isDirt()) {
                //passability10 = 1000000;
                passability10 = 1;
                //passability10 = 0;
                isDirt10 = 1;
            }
            else if (!map10.isPassable()) { // Not sure if this every happens
                passability10 = 1000000;
                isDirt10 = 0;
            } else {
                passability10 = 0;
                isDirt10 = 0;
            }
        } else {
            map10 = null;
            passability10 = 1000000;
        }
        
            
        value16 = 0;
        dir16 = null;
        loc16 = rc.getLocation().translate(3, 3);
        if (rc.onTheMap(loc16)) {
            if (isWall(loc16)) passability16 = 1000000;
            else if(isSeen(loc16)) passability16 = 0;
            else passability16 = 1000000;
            
        } else {
            map16 = null;
            passability16 = 1000000;
        }
        
            
        value64 = 0;
        dir64 = null;
        loc64 = rc.getLocation().translate(-3, -3);
        if (rc.onTheMap(loc64)) {map64 = rc.senseMapInfo(loc64);
            if (map64.isWall()) {
                passability64 = 1000000;
                localWall7 |= (1 << 7);
                isDirt64 = 0;
            } else if (map64.isDirt()) {
                //passability64 = 1000000;
                passability64 = 1;
                //passability64 = 0;
                isDirt64 = 1;
            }
            else if (!map64.isPassable()) { // Not sure if this every happens
                passability64 = 1000000;
                isDirt64 = 0;
            } else {
                passability64 = 0;
                isDirt64 = 0;
            }
        } else {
            map64 = null;
            passability64 = 1000000;
        }
        
            
        value70 = 0;
        dir70 = null;
        loc70 = rc.getLocation().translate(3, -3);
        if (rc.onTheMap(loc70)) {
            if (isWall(loc70)) passability70 = 1000000;
            else if(isSeen(loc70)) passability70 = 0;
            else passability70 = 1000000;
            
        } else {
            map70 = null;
            passability70 = 1000000;
        }
        
            
        value2 = 0;
        dir2 = null;
        loc2 = rc.getLocation().translate(-2, 4);
        if (rc.onTheMap(loc2)) {
            if (isWall(loc2)) passability2 = 1000000;
            else if(isSeen(loc2)) passability2 = 0;
            else passability2 = 1000000;
            
        } else {
            map2 = null;
            passability2 = 1000000;
        }
        
            
        value6 = 0;
        dir6 = null;
        loc6 = rc.getLocation().translate(2, 4);
        if (rc.onTheMap(loc6)) {
            if (isWall(loc6)) passability6 = 1000000;
            else if(isSeen(loc6)) passability6 = 0;
            else passability6 = 1000000;
            
        } else {
            map6 = null;
            passability6 = 1000000;
        }
        
            
        value18 = 0;
        dir18 = null;
        loc18 = rc.getLocation().translate(-4, 2);
        if (rc.onTheMap(loc18)) {map18 = rc.senseMapInfo(loc18);
            if (map18.isWall()) {
                passability18 = 1000000;
                localWall2 |= (1 << 8);
                isDirt18 = 0;
            } else if (map18.isDirt()) {
                //passability18 = 1000000;
                passability18 = 1;
                //passability18 = 0;
                isDirt18 = 1;
            }
            else if (!map18.isPassable()) { // Not sure if this every happens
                passability18 = 1000000;
                isDirt18 = 0;
            } else {
                passability18 = 0;
                isDirt18 = 0;
            }
        } else {
            map18 = null;
            passability18 = 1000000;
        }
        
            
        value26 = 0;
        dir26 = null;
        loc26 = rc.getLocation().translate(4, 2);
        if (rc.onTheMap(loc26)) {
            if (isWall(loc26)) passability26 = 1000000;
            else if(isSeen(loc26)) passability26 = 0;
            else passability26 = 1000000;
            
        } else {
            map26 = null;
            passability26 = 1000000;
        }
        
            
        value54 = 0;
        dir54 = null;
        loc54 = rc.getLocation().translate(-4, -2);
        if (rc.onTheMap(loc54)) {map54 = rc.senseMapInfo(loc54);
            if (map54.isWall()) {
                passability54 = 1000000;
                localWall6 |= (1 << 8);
                isDirt54 = 0;
            } else if (map54.isDirt()) {
                //passability54 = 1000000;
                passability54 = 1;
                //passability54 = 0;
                isDirt54 = 1;
            }
            else if (!map54.isPassable()) { // Not sure if this every happens
                passability54 = 1000000;
                isDirt54 = 0;
            } else {
                passability54 = 0;
                isDirt54 = 0;
            }
        } else {
            map54 = null;
            passability54 = 1000000;
        }
        
            
        value62 = 0;
        dir62 = null;
        loc62 = rc.getLocation().translate(4, -2);
        if (rc.onTheMap(loc62)) {
            if (isWall(loc62)) passability62 = 1000000;
            else if(isSeen(loc62)) passability62 = 0;
            else passability62 = 1000000;
            
        } else {
            map62 = null;
            passability62 = 1000000;
        }
        
            
        value74 = 0;
        dir74 = null;
        loc74 = rc.getLocation().translate(-2, -4);
        if (rc.onTheMap(loc74)) {
            if (isWall(loc74)) passability74 = 1000000;
            else if(isSeen(loc74)) passability74 = 0;
            else passability74 = 1000000;
            
        } else {
            map74 = null;
            passability74 = 1000000;
        }
        
            
        value78 = 0;
        dir78 = null;
        loc78 = rc.getLocation().translate(2, -4);
        if (rc.onTheMap(loc78)) {
            if (isWall(loc78)) passability78 = 1000000;
            else if(isSeen(loc78)) passability78 = 0;
            else passability78 = 1000000;
            
        } else {
            map78 = null;
            passability78 = 1000000;
        }
        
    }
    
    private static void updateGlobalVisionNW() throws GameActionException {
            
        value40 = 0;
        dir40 = null;
        loc40 = rc.getLocation().translate(0, 0);
        if (rc.onTheMap(loc40)) {
            if (isWall(loc40)) passability40 = 1000000;
            else if(isSeen(loc40)) passability40 = 0;
            else passability40 = 1000000;
            
        } else {
            map40 = null;
            passability40 = 1000000;
        }
        
            
        value31 = 0;
        dir31 = null;
        loc31 = rc.getLocation().translate(0, 1);
        if (rc.onTheMap(loc31)) {map31 = rc.senseMapInfo(loc31);
            if (map31.isWall()) {
                passability31 = 1000000;
                localWall3 |= (1 << 4);
                isDirt31 = 0;
            } else if (map31.isDirt()) {
                //passability31 = 1000000;
                passability31 = 1;
                //passability31 = 0;
                isDirt31 = 1;
            }
            else if (!map31.isPassable()) { // Not sure if this every happens
                passability31 = 1000000;
                isDirt31 = 0;
            } else {
                passability31 = 0;
                isDirt31 = 0;
            }
        } else {
            map31 = null;
            passability31 = 1000000;
        }
        
            
        value39 = 0;
        dir39 = null;
        loc39 = rc.getLocation().translate(-1, 0);
        if (rc.onTheMap(loc39)) {map39 = rc.senseMapInfo(loc39);
            if (map39.isWall()) {
                passability39 = 1000000;
                localWall4 |= (1 << 5);
                isDirt39 = 0;
            } else if (map39.isDirt()) {
                //passability39 = 1000000;
                passability39 = 1;
                //passability39 = 0;
                isDirt39 = 1;
            }
            else if (!map39.isPassable()) { // Not sure if this every happens
                passability39 = 1000000;
                isDirt39 = 0;
            } else {
                passability39 = 0;
                isDirt39 = 0;
            }
        } else {
            map39 = null;
            passability39 = 1000000;
        }
        
            
        value41 = 0;
        dir41 = null;
        loc41 = rc.getLocation().translate(1, 0);
        if (rc.onTheMap(loc41)) {
            if (isWall(loc41)) passability41 = 1000000;
            else if(isSeen(loc41)) passability41 = 0;
            else passability41 = 1000000;
            
        } else {
            map41 = null;
            passability41 = 1000000;
        }
        
            
        value49 = 0;
        dir49 = null;
        loc49 = rc.getLocation().translate(0, -1);
        if (rc.onTheMap(loc49)) {
            if (isWall(loc49)) passability49 = 1000000;
            else if(isSeen(loc49)) passability49 = 0;
            else passability49 = 1000000;
            
        } else {
            map49 = null;
            passability49 = 1000000;
        }
        
            
        value30 = 0;
        dir30 = null;
        loc30 = rc.getLocation().translate(-1, 1);
        if (rc.onTheMap(loc30)) {map30 = rc.senseMapInfo(loc30);
            if (map30.isWall()) {
                passability30 = 1000000;
                localWall3 |= (1 << 5);
                isDirt30 = 0;
            } else if (map30.isDirt()) {
                //passability30 = 1000000;
                passability30 = 1;
                //passability30 = 0;
                isDirt30 = 1;
            }
            else if (!map30.isPassable()) { // Not sure if this every happens
                passability30 = 1000000;
                isDirt30 = 0;
            } else {
                passability30 = 0;
                isDirt30 = 0;
            }
        } else {
            map30 = null;
            passability30 = 1000000;
        }
        
            
        value32 = 0;
        dir32 = null;
        loc32 = rc.getLocation().translate(1, 1);
        if (rc.onTheMap(loc32)) {
            if (isWall(loc32)) passability32 = 1000000;
            else if(isSeen(loc32)) passability32 = 0;
            else passability32 = 1000000;
            
        } else {
            map32 = null;
            passability32 = 1000000;
        }
        
            
        value48 = 0;
        dir48 = null;
        loc48 = rc.getLocation().translate(-1, -1);
        if (rc.onTheMap(loc48)) {
            if (isWall(loc48)) passability48 = 1000000;
            else if(isSeen(loc48)) passability48 = 0;
            else passability48 = 1000000;
            
        } else {
            map48 = null;
            passability48 = 1000000;
        }
        
            
        value50 = 0;
        dir50 = null;
        loc50 = rc.getLocation().translate(1, -1);
        if (rc.onTheMap(loc50)) {
            if (isWall(loc50)) passability50 = 1000000;
            else if(isSeen(loc50)) passability50 = 0;
            else passability50 = 1000000;
            
        } else {
            map50 = null;
            passability50 = 1000000;
        }
        
            
        value22 = 0;
        dir22 = null;
        loc22 = rc.getLocation().translate(0, 2);
        if (rc.onTheMap(loc22)) {map22 = rc.senseMapInfo(loc22);
            if (map22.isWall()) {
                passability22 = 1000000;
                localWall2 |= (1 << 4);
                isDirt22 = 0;
            } else if (map22.isDirt()) {
                //passability22 = 1000000;
                passability22 = 1;
                //passability22 = 0;
                isDirt22 = 1;
            }
            else if (!map22.isPassable()) { // Not sure if this every happens
                passability22 = 1000000;
                isDirt22 = 0;
            } else {
                passability22 = 0;
                isDirt22 = 0;
            }
        } else {
            map22 = null;
            passability22 = 1000000;
        }
        
            
        value38 = 0;
        dir38 = null;
        loc38 = rc.getLocation().translate(-2, 0);
        if (rc.onTheMap(loc38)) {map38 = rc.senseMapInfo(loc38);
            if (map38.isWall()) {
                passability38 = 1000000;
                localWall4 |= (1 << 6);
                isDirt38 = 0;
            } else if (map38.isDirt()) {
                //passability38 = 1000000;
                passability38 = 1;
                //passability38 = 0;
                isDirt38 = 1;
            }
            else if (!map38.isPassable()) { // Not sure if this every happens
                passability38 = 1000000;
                isDirt38 = 0;
            } else {
                passability38 = 0;
                isDirt38 = 0;
            }
        } else {
            map38 = null;
            passability38 = 1000000;
        }
        
            
        value42 = 0;
        dir42 = null;
        loc42 = rc.getLocation().translate(2, 0);
        if (rc.onTheMap(loc42)) {
            if (isWall(loc42)) passability42 = 1000000;
            else if(isSeen(loc42)) passability42 = 0;
            else passability42 = 1000000;
            
        } else {
            map42 = null;
            passability42 = 1000000;
        }
        
            
        value58 = 0;
        dir58 = null;
        loc58 = rc.getLocation().translate(0, -2);
        if (rc.onTheMap(loc58)) {
            if (isWall(loc58)) passability58 = 1000000;
            else if(isSeen(loc58)) passability58 = 0;
            else passability58 = 1000000;
            
        } else {
            map58 = null;
            passability58 = 1000000;
        }
        
            
        value21 = 0;
        dir21 = null;
        loc21 = rc.getLocation().translate(-1, 2);
        if (rc.onTheMap(loc21)) {map21 = rc.senseMapInfo(loc21);
            if (map21.isWall()) {
                passability21 = 1000000;
                localWall2 |= (1 << 5);
                isDirt21 = 0;
            } else if (map21.isDirt()) {
                //passability21 = 1000000;
                passability21 = 1;
                //passability21 = 0;
                isDirt21 = 1;
            }
            else if (!map21.isPassable()) { // Not sure if this every happens
                passability21 = 1000000;
                isDirt21 = 0;
            } else {
                passability21 = 0;
                isDirt21 = 0;
            }
        } else {
            map21 = null;
            passability21 = 1000000;
        }
        
            
        value23 = 0;
        dir23 = null;
        loc23 = rc.getLocation().translate(1, 2);
        if (rc.onTheMap(loc23)) {
            if (isWall(loc23)) passability23 = 1000000;
            else if(isSeen(loc23)) passability23 = 0;
            else passability23 = 1000000;
            
        } else {
            map23 = null;
            passability23 = 1000000;
        }
        
            
        value29 = 0;
        dir29 = null;
        loc29 = rc.getLocation().translate(-2, 1);
        if (rc.onTheMap(loc29)) {map29 = rc.senseMapInfo(loc29);
            if (map29.isWall()) {
                passability29 = 1000000;
                localWall3 |= (1 << 6);
                isDirt29 = 0;
            } else if (map29.isDirt()) {
                //passability29 = 1000000;
                passability29 = 1;
                //passability29 = 0;
                isDirt29 = 1;
            }
            else if (!map29.isPassable()) { // Not sure if this every happens
                passability29 = 1000000;
                isDirt29 = 0;
            } else {
                passability29 = 0;
                isDirt29 = 0;
            }
        } else {
            map29 = null;
            passability29 = 1000000;
        }
        
            
        value33 = 0;
        dir33 = null;
        loc33 = rc.getLocation().translate(2, 1);
        if (rc.onTheMap(loc33)) {
            if (isWall(loc33)) passability33 = 1000000;
            else if(isSeen(loc33)) passability33 = 0;
            else passability33 = 1000000;
            
        } else {
            map33 = null;
            passability33 = 1000000;
        }
        
            
        value47 = 0;
        dir47 = null;
        loc47 = rc.getLocation().translate(-2, -1);
        if (rc.onTheMap(loc47)) {
            if (isWall(loc47)) passability47 = 1000000;
            else if(isSeen(loc47)) passability47 = 0;
            else passability47 = 1000000;
            
        } else {
            map47 = null;
            passability47 = 1000000;
        }
        
            
        value51 = 0;
        dir51 = null;
        loc51 = rc.getLocation().translate(2, -1);
        if (rc.onTheMap(loc51)) {
            if (isWall(loc51)) passability51 = 1000000;
            else if(isSeen(loc51)) passability51 = 0;
            else passability51 = 1000000;
            
        } else {
            map51 = null;
            passability51 = 1000000;
        }
        
            
        value57 = 0;
        dir57 = null;
        loc57 = rc.getLocation().translate(-1, -2);
        if (rc.onTheMap(loc57)) {
            if (isWall(loc57)) passability57 = 1000000;
            else if(isSeen(loc57)) passability57 = 0;
            else passability57 = 1000000;
            
        } else {
            map57 = null;
            passability57 = 1000000;
        }
        
            
        value59 = 0;
        dir59 = null;
        loc59 = rc.getLocation().translate(1, -2);
        if (rc.onTheMap(loc59)) {
            if (isWall(loc59)) passability59 = 1000000;
            else if(isSeen(loc59)) passability59 = 0;
            else passability59 = 1000000;
            
        } else {
            map59 = null;
            passability59 = 1000000;
        }
        
            
        value20 = 0;
        dir20 = null;
        loc20 = rc.getLocation().translate(-2, 2);
        if (rc.onTheMap(loc20)) {map20 = rc.senseMapInfo(loc20);
            if (map20.isWall()) {
                passability20 = 1000000;
                localWall2 |= (1 << 6);
                isDirt20 = 0;
            } else if (map20.isDirt()) {
                //passability20 = 1000000;
                passability20 = 1;
                //passability20 = 0;
                isDirt20 = 1;
            }
            else if (!map20.isPassable()) { // Not sure if this every happens
                passability20 = 1000000;
                isDirt20 = 0;
            } else {
                passability20 = 0;
                isDirt20 = 0;
            }
        } else {
            map20 = null;
            passability20 = 1000000;
        }
        
            
        value24 = 0;
        dir24 = null;
        loc24 = rc.getLocation().translate(2, 2);
        if (rc.onTheMap(loc24)) {
            if (isWall(loc24)) passability24 = 1000000;
            else if(isSeen(loc24)) passability24 = 0;
            else passability24 = 1000000;
            
        } else {
            map24 = null;
            passability24 = 1000000;
        }
        
            
        value56 = 0;
        dir56 = null;
        loc56 = rc.getLocation().translate(-2, -2);
        if (rc.onTheMap(loc56)) {
            if (isWall(loc56)) passability56 = 1000000;
            else if(isSeen(loc56)) passability56 = 0;
            else passability56 = 1000000;
            
        } else {
            map56 = null;
            passability56 = 1000000;
        }
        
            
        value60 = 0;
        dir60 = null;
        loc60 = rc.getLocation().translate(2, -2);
        if (rc.onTheMap(loc60)) {
            if (isWall(loc60)) passability60 = 1000000;
            else if(isSeen(loc60)) passability60 = 0;
            else passability60 = 1000000;
            
        } else {
            map60 = null;
            passability60 = 1000000;
        }
        
            
        value13 = 0;
        dir13 = null;
        loc13 = rc.getLocation().translate(0, 3);
        if (rc.onTheMap(loc13)) {map13 = rc.senseMapInfo(loc13);
            if (map13.isWall()) {
                passability13 = 1000000;
                localWall1 |= (1 << 4);
                isDirt13 = 0;
            } else if (map13.isDirt()) {
                //passability13 = 1000000;
                passability13 = 1;
                //passability13 = 0;
                isDirt13 = 1;
            }
            else if (!map13.isPassable()) { // Not sure if this every happens
                passability13 = 1000000;
                isDirt13 = 0;
            } else {
                passability13 = 0;
                isDirt13 = 0;
            }
        } else {
            map13 = null;
            passability13 = 1000000;
        }
        
            
        value37 = 0;
        dir37 = null;
        loc37 = rc.getLocation().translate(-3, 0);
        if (rc.onTheMap(loc37)) {map37 = rc.senseMapInfo(loc37);
            if (map37.isWall()) {
                passability37 = 1000000;
                localWall4 |= (1 << 7);
                isDirt37 = 0;
            } else if (map37.isDirt()) {
                //passability37 = 1000000;
                passability37 = 1;
                //passability37 = 0;
                isDirt37 = 1;
            }
            else if (!map37.isPassable()) { // Not sure if this every happens
                passability37 = 1000000;
                isDirt37 = 0;
            } else {
                passability37 = 0;
                isDirt37 = 0;
            }
        } else {
            map37 = null;
            passability37 = 1000000;
        }
        
            
        value43 = 0;
        dir43 = null;
        loc43 = rc.getLocation().translate(3, 0);
        if (rc.onTheMap(loc43)) {
            if (isWall(loc43)) passability43 = 1000000;
            else if(isSeen(loc43)) passability43 = 0;
            else passability43 = 1000000;
            
        } else {
            map43 = null;
            passability43 = 1000000;
        }
        
            
        value67 = 0;
        dir67 = null;
        loc67 = rc.getLocation().translate(0, -3);
        if (rc.onTheMap(loc67)) {
            if (isWall(loc67)) passability67 = 1000000;
            else if(isSeen(loc67)) passability67 = 0;
            else passability67 = 1000000;
            
        } else {
            map67 = null;
            passability67 = 1000000;
        }
        
            
        value12 = 0;
        dir12 = null;
        loc12 = rc.getLocation().translate(-1, 3);
        if (rc.onTheMap(loc12)) {map12 = rc.senseMapInfo(loc12);
            if (map12.isWall()) {
                passability12 = 1000000;
                localWall1 |= (1 << 5);
                isDirt12 = 0;
            } else if (map12.isDirt()) {
                //passability12 = 1000000;
                passability12 = 1;
                //passability12 = 0;
                isDirt12 = 1;
            }
            else if (!map12.isPassable()) { // Not sure if this every happens
                passability12 = 1000000;
                isDirt12 = 0;
            } else {
                passability12 = 0;
                isDirt12 = 0;
            }
        } else {
            map12 = null;
            passability12 = 1000000;
        }
        
            
        value14 = 0;
        dir14 = null;
        loc14 = rc.getLocation().translate(1, 3);
        if (rc.onTheMap(loc14)) {
            if (isWall(loc14)) passability14 = 1000000;
            else if(isSeen(loc14)) passability14 = 0;
            else passability14 = 1000000;
            
        } else {
            map14 = null;
            passability14 = 1000000;
        }
        
            
        value28 = 0;
        dir28 = null;
        loc28 = rc.getLocation().translate(-3, 1);
        if (rc.onTheMap(loc28)) {map28 = rc.senseMapInfo(loc28);
            if (map28.isWall()) {
                passability28 = 1000000;
                localWall3 |= (1 << 7);
                isDirt28 = 0;
            } else if (map28.isDirt()) {
                //passability28 = 1000000;
                passability28 = 1;
                //passability28 = 0;
                isDirt28 = 1;
            }
            else if (!map28.isPassable()) { // Not sure if this every happens
                passability28 = 1000000;
                isDirt28 = 0;
            } else {
                passability28 = 0;
                isDirt28 = 0;
            }
        } else {
            map28 = null;
            passability28 = 1000000;
        }
        
            
        value34 = 0;
        dir34 = null;
        loc34 = rc.getLocation().translate(3, 1);
        if (rc.onTheMap(loc34)) {
            if (isWall(loc34)) passability34 = 1000000;
            else if(isSeen(loc34)) passability34 = 0;
            else passability34 = 1000000;
            
        } else {
            map34 = null;
            passability34 = 1000000;
        }
        
            
        value46 = 0;
        dir46 = null;
        loc46 = rc.getLocation().translate(-3, -1);
        if (rc.onTheMap(loc46)) {
            if (isWall(loc46)) passability46 = 1000000;
            else if(isSeen(loc46)) passability46 = 0;
            else passability46 = 1000000;
            
        } else {
            map46 = null;
            passability46 = 1000000;
        }
        
            
        value52 = 0;
        dir52 = null;
        loc52 = rc.getLocation().translate(3, -1);
        if (rc.onTheMap(loc52)) {
            if (isWall(loc52)) passability52 = 1000000;
            else if(isSeen(loc52)) passability52 = 0;
            else passability52 = 1000000;
            
        } else {
            map52 = null;
            passability52 = 1000000;
        }
        
            
        value66 = 0;
        dir66 = null;
        loc66 = rc.getLocation().translate(-1, -3);
        if (rc.onTheMap(loc66)) {
            if (isWall(loc66)) passability66 = 1000000;
            else if(isSeen(loc66)) passability66 = 0;
            else passability66 = 1000000;
            
        } else {
            map66 = null;
            passability66 = 1000000;
        }
        
            
        value68 = 0;
        dir68 = null;
        loc68 = rc.getLocation().translate(1, -3);
        if (rc.onTheMap(loc68)) {
            if (isWall(loc68)) passability68 = 1000000;
            else if(isSeen(loc68)) passability68 = 0;
            else passability68 = 1000000;
            
        } else {
            map68 = null;
            passability68 = 1000000;
        }
        
            
        value11 = 0;
        dir11 = null;
        loc11 = rc.getLocation().translate(-2, 3);
        if (rc.onTheMap(loc11)) {map11 = rc.senseMapInfo(loc11);
            if (map11.isWall()) {
                passability11 = 1000000;
                localWall1 |= (1 << 6);
                isDirt11 = 0;
            } else if (map11.isDirt()) {
                //passability11 = 1000000;
                passability11 = 1;
                //passability11 = 0;
                isDirt11 = 1;
            }
            else if (!map11.isPassable()) { // Not sure if this every happens
                passability11 = 1000000;
                isDirt11 = 0;
            } else {
                passability11 = 0;
                isDirt11 = 0;
            }
        } else {
            map11 = null;
            passability11 = 1000000;
        }
        
            
        value15 = 0;
        dir15 = null;
        loc15 = rc.getLocation().translate(2, 3);
        if (rc.onTheMap(loc15)) {
            if (isWall(loc15)) passability15 = 1000000;
            else if(isSeen(loc15)) passability15 = 0;
            else passability15 = 1000000;
            
        } else {
            map15 = null;
            passability15 = 1000000;
        }
        
            
        value19 = 0;
        dir19 = null;
        loc19 = rc.getLocation().translate(-3, 2);
        if (rc.onTheMap(loc19)) {map19 = rc.senseMapInfo(loc19);
            if (map19.isWall()) {
                passability19 = 1000000;
                localWall2 |= (1 << 7);
                isDirt19 = 0;
            } else if (map19.isDirt()) {
                //passability19 = 1000000;
                passability19 = 1;
                //passability19 = 0;
                isDirt19 = 1;
            }
            else if (!map19.isPassable()) { // Not sure if this every happens
                passability19 = 1000000;
                isDirt19 = 0;
            } else {
                passability19 = 0;
                isDirt19 = 0;
            }
        } else {
            map19 = null;
            passability19 = 1000000;
        }
        
            
        value25 = 0;
        dir25 = null;
        loc25 = rc.getLocation().translate(3, 2);
        if (rc.onTheMap(loc25)) {
            if (isWall(loc25)) passability25 = 1000000;
            else if(isSeen(loc25)) passability25 = 0;
            else passability25 = 1000000;
            
        } else {
            map25 = null;
            passability25 = 1000000;
        }
        
            
        value55 = 0;
        dir55 = null;
        loc55 = rc.getLocation().translate(-3, -2);
        if (rc.onTheMap(loc55)) {
            if (isWall(loc55)) passability55 = 1000000;
            else if(isSeen(loc55)) passability55 = 0;
            else passability55 = 1000000;
            
        } else {
            map55 = null;
            passability55 = 1000000;
        }
        
            
        value61 = 0;
        dir61 = null;
        loc61 = rc.getLocation().translate(3, -2);
        if (rc.onTheMap(loc61)) {
            if (isWall(loc61)) passability61 = 1000000;
            else if(isSeen(loc61)) passability61 = 0;
            else passability61 = 1000000;
            
        } else {
            map61 = null;
            passability61 = 1000000;
        }
        
            
        value65 = 0;
        dir65 = null;
        loc65 = rc.getLocation().translate(-2, -3);
        if (rc.onTheMap(loc65)) {
            if (isWall(loc65)) passability65 = 1000000;
            else if(isSeen(loc65)) passability65 = 0;
            else passability65 = 1000000;
            
        } else {
            map65 = null;
            passability65 = 1000000;
        }
        
            
        value69 = 0;
        dir69 = null;
        loc69 = rc.getLocation().translate(2, -3);
        if (rc.onTheMap(loc69)) {
            if (isWall(loc69)) passability69 = 1000000;
            else if(isSeen(loc69)) passability69 = 0;
            else passability69 = 1000000;
            
        } else {
            map69 = null;
            passability69 = 1000000;
        }
        
            
        value4 = 0;
        dir4 = null;
        loc4 = rc.getLocation().translate(0, 4);
        if (rc.onTheMap(loc4)) {map4 = rc.senseMapInfo(loc4);
            if (map4.isWall()) {
                passability4 = 1000000;
                localWall0 |= (1 << 4);
                isDirt4 = 0;
            } else if (map4.isDirt()) {
                //passability4 = 1000000;
                passability4 = 1;
                //passability4 = 0;
                isDirt4 = 1;
            }
            else if (!map4.isPassable()) { // Not sure if this every happens
                passability4 = 1000000;
                isDirt4 = 0;
            } else {
                passability4 = 0;
                isDirt4 = 0;
            }
        } else {
            map4 = null;
            passability4 = 1000000;
        }
        
            
        value36 = 0;
        dir36 = null;
        loc36 = rc.getLocation().translate(-4, 0);
        if (rc.onTheMap(loc36)) {map36 = rc.senseMapInfo(loc36);
            if (map36.isWall()) {
                passability36 = 1000000;
                localWall4 |= (1 << 8);
                isDirt36 = 0;
            } else if (map36.isDirt()) {
                //passability36 = 1000000;
                passability36 = 1;
                //passability36 = 0;
                isDirt36 = 1;
            }
            else if (!map36.isPassable()) { // Not sure if this every happens
                passability36 = 1000000;
                isDirt36 = 0;
            } else {
                passability36 = 0;
                isDirt36 = 0;
            }
        } else {
            map36 = null;
            passability36 = 1000000;
        }
        
            
        value44 = 0;
        dir44 = null;
        loc44 = rc.getLocation().translate(4, 0);
        if (rc.onTheMap(loc44)) {
            if (isWall(loc44)) passability44 = 1000000;
            else if(isSeen(loc44)) passability44 = 0;
            else passability44 = 1000000;
            
        } else {
            map44 = null;
            passability44 = 1000000;
        }
        
            
        value76 = 0;
        dir76 = null;
        loc76 = rc.getLocation().translate(0, -4);
        if (rc.onTheMap(loc76)) {
            if (isWall(loc76)) passability76 = 1000000;
            else if(isSeen(loc76)) passability76 = 0;
            else passability76 = 1000000;
            
        } else {
            map76 = null;
            passability76 = 1000000;
        }
        
            
        value3 = 0;
        dir3 = null;
        loc3 = rc.getLocation().translate(-1, 4);
        if (rc.onTheMap(loc3)) {map3 = rc.senseMapInfo(loc3);
            if (map3.isWall()) {
                passability3 = 1000000;
                localWall0 |= (1 << 5);
                isDirt3 = 0;
            } else if (map3.isDirt()) {
                //passability3 = 1000000;
                passability3 = 1;
                //passability3 = 0;
                isDirt3 = 1;
            }
            else if (!map3.isPassable()) { // Not sure if this every happens
                passability3 = 1000000;
                isDirt3 = 0;
            } else {
                passability3 = 0;
                isDirt3 = 0;
            }
        } else {
            map3 = null;
            passability3 = 1000000;
        }
        
            
        value5 = 0;
        dir5 = null;
        loc5 = rc.getLocation().translate(1, 4);
        if (rc.onTheMap(loc5)) {
            if (isWall(loc5)) passability5 = 1000000;
            else if(isSeen(loc5)) passability5 = 0;
            else passability5 = 1000000;
            
        } else {
            map5 = null;
            passability5 = 1000000;
        }
        
            
        value27 = 0;
        dir27 = null;
        loc27 = rc.getLocation().translate(-4, 1);
        if (rc.onTheMap(loc27)) {map27 = rc.senseMapInfo(loc27);
            if (map27.isWall()) {
                passability27 = 1000000;
                localWall3 |= (1 << 8);
                isDirt27 = 0;
            } else if (map27.isDirt()) {
                //passability27 = 1000000;
                passability27 = 1;
                //passability27 = 0;
                isDirt27 = 1;
            }
            else if (!map27.isPassable()) { // Not sure if this every happens
                passability27 = 1000000;
                isDirt27 = 0;
            } else {
                passability27 = 0;
                isDirt27 = 0;
            }
        } else {
            map27 = null;
            passability27 = 1000000;
        }
        
            
        value35 = 0;
        dir35 = null;
        loc35 = rc.getLocation().translate(4, 1);
        if (rc.onTheMap(loc35)) {
            if (isWall(loc35)) passability35 = 1000000;
            else if(isSeen(loc35)) passability35 = 0;
            else passability35 = 1000000;
            
        } else {
            map35 = null;
            passability35 = 1000000;
        }
        
            
        value45 = 0;
        dir45 = null;
        loc45 = rc.getLocation().translate(-4, -1);
        if (rc.onTheMap(loc45)) {
            if (isWall(loc45)) passability45 = 1000000;
            else if(isSeen(loc45)) passability45 = 0;
            else passability45 = 1000000;
            
        } else {
            map45 = null;
            passability45 = 1000000;
        }
        
            
        value53 = 0;
        dir53 = null;
        loc53 = rc.getLocation().translate(4, -1);
        if (rc.onTheMap(loc53)) {
            if (isWall(loc53)) passability53 = 1000000;
            else if(isSeen(loc53)) passability53 = 0;
            else passability53 = 1000000;
            
        } else {
            map53 = null;
            passability53 = 1000000;
        }
        
            
        value75 = 0;
        dir75 = null;
        loc75 = rc.getLocation().translate(-1, -4);
        if (rc.onTheMap(loc75)) {
            if (isWall(loc75)) passability75 = 1000000;
            else if(isSeen(loc75)) passability75 = 0;
            else passability75 = 1000000;
            
        } else {
            map75 = null;
            passability75 = 1000000;
        }
        
            
        value77 = 0;
        dir77 = null;
        loc77 = rc.getLocation().translate(1, -4);
        if (rc.onTheMap(loc77)) {
            if (isWall(loc77)) passability77 = 1000000;
            else if(isSeen(loc77)) passability77 = 0;
            else passability77 = 1000000;
            
        } else {
            map77 = null;
            passability77 = 1000000;
        }
        
            
        value10 = 0;
        dir10 = null;
        loc10 = rc.getLocation().translate(-3, 3);
        if (rc.onTheMap(loc10)) {map10 = rc.senseMapInfo(loc10);
            if (map10.isWall()) {
                passability10 = 1000000;
                localWall1 |= (1 << 7);
                isDirt10 = 0;
            } else if (map10.isDirt()) {
                //passability10 = 1000000;
                passability10 = 1;
                //passability10 = 0;
                isDirt10 = 1;
            }
            else if (!map10.isPassable()) { // Not sure if this every happens
                passability10 = 1000000;
                isDirt10 = 0;
            } else {
                passability10 = 0;
                isDirt10 = 0;
            }
        } else {
            map10 = null;
            passability10 = 1000000;
        }
        
            
        value16 = 0;
        dir16 = null;
        loc16 = rc.getLocation().translate(3, 3);
        if (rc.onTheMap(loc16)) {
            if (isWall(loc16)) passability16 = 1000000;
            else if(isSeen(loc16)) passability16 = 0;
            else passability16 = 1000000;
            
        } else {
            map16 = null;
            passability16 = 1000000;
        }
        
            
        value64 = 0;
        dir64 = null;
        loc64 = rc.getLocation().translate(-3, -3);
        if (rc.onTheMap(loc64)) {
            if (isWall(loc64)) passability64 = 1000000;
            else if(isSeen(loc64)) passability64 = 0;
            else passability64 = 1000000;
            
        } else {
            map64 = null;
            passability64 = 1000000;
        }
        
            
        value70 = 0;
        dir70 = null;
        loc70 = rc.getLocation().translate(3, -3);
        if (rc.onTheMap(loc70)) {
            if (isWall(loc70)) passability70 = 1000000;
            else if(isSeen(loc70)) passability70 = 0;
            else passability70 = 1000000;
            
        } else {
            map70 = null;
            passability70 = 1000000;
        }
        
            
        value2 = 0;
        dir2 = null;
        loc2 = rc.getLocation().translate(-2, 4);
        if (rc.onTheMap(loc2)) {map2 = rc.senseMapInfo(loc2);
            if (map2.isWall()) {
                passability2 = 1000000;
                localWall0 |= (1 << 6);
                isDirt2 = 0;
            } else if (map2.isDirt()) {
                //passability2 = 1000000;
                passability2 = 1;
                //passability2 = 0;
                isDirt2 = 1;
            }
            else if (!map2.isPassable()) { // Not sure if this every happens
                passability2 = 1000000;
                isDirt2 = 0;
            } else {
                passability2 = 0;
                isDirt2 = 0;
            }
        } else {
            map2 = null;
            passability2 = 1000000;
        }
        
            
        value6 = 0;
        dir6 = null;
        loc6 = rc.getLocation().translate(2, 4);
        if (rc.onTheMap(loc6)) {
            if (isWall(loc6)) passability6 = 1000000;
            else if(isSeen(loc6)) passability6 = 0;
            else passability6 = 1000000;
            
        } else {
            map6 = null;
            passability6 = 1000000;
        }
        
            
        value18 = 0;
        dir18 = null;
        loc18 = rc.getLocation().translate(-4, 2);
        if (rc.onTheMap(loc18)) {map18 = rc.senseMapInfo(loc18);
            if (map18.isWall()) {
                passability18 = 1000000;
                localWall2 |= (1 << 8);
                isDirt18 = 0;
            } else if (map18.isDirt()) {
                //passability18 = 1000000;
                passability18 = 1;
                //passability18 = 0;
                isDirt18 = 1;
            }
            else if (!map18.isPassable()) { // Not sure if this every happens
                passability18 = 1000000;
                isDirt18 = 0;
            } else {
                passability18 = 0;
                isDirt18 = 0;
            }
        } else {
            map18 = null;
            passability18 = 1000000;
        }
        
            
        value26 = 0;
        dir26 = null;
        loc26 = rc.getLocation().translate(4, 2);
        if (rc.onTheMap(loc26)) {
            if (isWall(loc26)) passability26 = 1000000;
            else if(isSeen(loc26)) passability26 = 0;
            else passability26 = 1000000;
            
        } else {
            map26 = null;
            passability26 = 1000000;
        }
        
            
        value54 = 0;
        dir54 = null;
        loc54 = rc.getLocation().translate(-4, -2);
        if (rc.onTheMap(loc54)) {
            if (isWall(loc54)) passability54 = 1000000;
            else if(isSeen(loc54)) passability54 = 0;
            else passability54 = 1000000;
            
        } else {
            map54 = null;
            passability54 = 1000000;
        }
        
            
        value62 = 0;
        dir62 = null;
        loc62 = rc.getLocation().translate(4, -2);
        if (rc.onTheMap(loc62)) {
            if (isWall(loc62)) passability62 = 1000000;
            else if(isSeen(loc62)) passability62 = 0;
            else passability62 = 1000000;
            
        } else {
            map62 = null;
            passability62 = 1000000;
        }
        
            
        value74 = 0;
        dir74 = null;
        loc74 = rc.getLocation().translate(-2, -4);
        if (rc.onTheMap(loc74)) {
            if (isWall(loc74)) passability74 = 1000000;
            else if(isSeen(loc74)) passability74 = 0;
            else passability74 = 1000000;
            
        } else {
            map74 = null;
            passability74 = 1000000;
        }
        
            
        value78 = 0;
        dir78 = null;
        loc78 = rc.getLocation().translate(2, -4);
        if (rc.onTheMap(loc78)) {
            if (isWall(loc78)) passability78 = 1000000;
            else if(isSeen(loc78)) passability78 = 0;
            else passability78 = 1000000;
            
        } else {
            map78 = null;
            passability78 = 1000000;
        }
        
    }
    
    

    
    private static void updateGlobalVisionLo(int topY) {
        int shift = 57 - rc.getLocation().x;
        switch(topY) {
            
            case 0: 
                seen0 |= (shift >= 0) ? localSeen0 << shift : localSeen0 >>> -shift;
                wall0 |= (shift >= 0) ? localWall0 << shift : localWall0 >>> -shift; 
                localSeen0 |= (shift >= 0) ? seen0 >>> shift : seen0 << -shift;
                localWall0 |= (shift >= 0) ? wall0 >>> shift : wall0 << -shift;
                
            break;
            
            case 1: 
                seen1 |= (shift >= 0) ? localSeen0 << shift : localSeen0 >>> -shift;
                wall1 |= (shift >= 0) ? localWall0 << shift : localWall0 >>> -shift; 
                localSeen0 |= (shift >= 0) ? seen1 >>> shift : seen1 << -shift;
                localWall0 |= (shift >= 0) ? wall1 >>> shift : wall1 << -shift;
                 
                seen0 |= (shift >= 0) ? localSeen1 << shift : localSeen1 >>> -shift;
                wall0 |= (shift >= 0) ? localWall1 << shift : localWall1 >>> -shift; 
                localSeen1 |= (shift >= 0) ? seen0 >>> shift : seen0 << -shift;
                localWall1 |= (shift >= 0) ? wall0 >>> shift : wall0 << -shift;
                
            break;
            
            case 2: 
                seen2 |= (shift >= 0) ? localSeen0 << shift : localSeen0 >>> -shift;
                wall2 |= (shift >= 0) ? localWall0 << shift : localWall0 >>> -shift; 
                localSeen0 |= (shift >= 0) ? seen2 >>> shift : seen2 << -shift;
                localWall0 |= (shift >= 0) ? wall2 >>> shift : wall2 << -shift;
                 
                seen1 |= (shift >= 0) ? localSeen1 << shift : localSeen1 >>> -shift;
                wall1 |= (shift >= 0) ? localWall1 << shift : localWall1 >>> -shift; 
                localSeen1 |= (shift >= 0) ? seen1 >>> shift : seen1 << -shift;
                localWall1 |= (shift >= 0) ? wall1 >>> shift : wall1 << -shift;
                 
                seen0 |= (shift >= 0) ? localSeen2 << shift : localSeen2 >>> -shift;
                wall0 |= (shift >= 0) ? localWall2 << shift : localWall2 >>> -shift; 
                localSeen2 |= (shift >= 0) ? seen0 >>> shift : seen0 << -shift;
                localWall2 |= (shift >= 0) ? wall0 >>> shift : wall0 << -shift;
                
            break;
            
            case 3: 
                seen3 |= (shift >= 0) ? localSeen0 << shift : localSeen0 >>> -shift;
                wall3 |= (shift >= 0) ? localWall0 << shift : localWall0 >>> -shift; 
                localSeen0 |= (shift >= 0) ? seen3 >>> shift : seen3 << -shift;
                localWall0 |= (shift >= 0) ? wall3 >>> shift : wall3 << -shift;
                 
                seen2 |= (shift >= 0) ? localSeen1 << shift : localSeen1 >>> -shift;
                wall2 |= (shift >= 0) ? localWall1 << shift : localWall1 >>> -shift; 
                localSeen1 |= (shift >= 0) ? seen2 >>> shift : seen2 << -shift;
                localWall1 |= (shift >= 0) ? wall2 >>> shift : wall2 << -shift;
                 
                seen1 |= (shift >= 0) ? localSeen2 << shift : localSeen2 >>> -shift;
                wall1 |= (shift >= 0) ? localWall2 << shift : localWall2 >>> -shift; 
                localSeen2 |= (shift >= 0) ? seen1 >>> shift : seen1 << -shift;
                localWall2 |= (shift >= 0) ? wall1 >>> shift : wall1 << -shift;
                 
                seen0 |= (shift >= 0) ? localSeen3 << shift : localSeen3 >>> -shift;
                wall0 |= (shift >= 0) ? localWall3 << shift : localWall3 >>> -shift; 
                localSeen3 |= (shift >= 0) ? seen0 >>> shift : seen0 << -shift;
                localWall3 |= (shift >= 0) ? wall0 >>> shift : wall0 << -shift;
                
            break;
            
            case 4: 
                seen4 |= (shift >= 0) ? localSeen0 << shift : localSeen0 >>> -shift;
                wall4 |= (shift >= 0) ? localWall0 << shift : localWall0 >>> -shift; 
                localSeen0 |= (shift >= 0) ? seen4 >>> shift : seen4 << -shift;
                localWall0 |= (shift >= 0) ? wall4 >>> shift : wall4 << -shift;
                 
                seen3 |= (shift >= 0) ? localSeen1 << shift : localSeen1 >>> -shift;
                wall3 |= (shift >= 0) ? localWall1 << shift : localWall1 >>> -shift; 
                localSeen1 |= (shift >= 0) ? seen3 >>> shift : seen3 << -shift;
                localWall1 |= (shift >= 0) ? wall3 >>> shift : wall3 << -shift;
                 
                seen2 |= (shift >= 0) ? localSeen2 << shift : localSeen2 >>> -shift;
                wall2 |= (shift >= 0) ? localWall2 << shift : localWall2 >>> -shift; 
                localSeen2 |= (shift >= 0) ? seen2 >>> shift : seen2 << -shift;
                localWall2 |= (shift >= 0) ? wall2 >>> shift : wall2 << -shift;
                 
                seen1 |= (shift >= 0) ? localSeen3 << shift : localSeen3 >>> -shift;
                wall1 |= (shift >= 0) ? localWall3 << shift : localWall3 >>> -shift; 
                localSeen3 |= (shift >= 0) ? seen1 >>> shift : seen1 << -shift;
                localWall3 |= (shift >= 0) ? wall1 >>> shift : wall1 << -shift;
                 
                seen0 |= (shift >= 0) ? localSeen4 << shift : localSeen4 >>> -shift;
                wall0 |= (shift >= 0) ? localWall4 << shift : localWall4 >>> -shift; 
                localSeen4 |= (shift >= 0) ? seen0 >>> shift : seen0 << -shift;
                localWall4 |= (shift >= 0) ? wall0 >>> shift : wall0 << -shift;
                
            break;
            
            case 5: 
                seen5 |= (shift >= 0) ? localSeen0 << shift : localSeen0 >>> -shift;
                wall5 |= (shift >= 0) ? localWall0 << shift : localWall0 >>> -shift; 
                localSeen0 |= (shift >= 0) ? seen5 >>> shift : seen5 << -shift;
                localWall0 |= (shift >= 0) ? wall5 >>> shift : wall5 << -shift;
                 
                seen4 |= (shift >= 0) ? localSeen1 << shift : localSeen1 >>> -shift;
                wall4 |= (shift >= 0) ? localWall1 << shift : localWall1 >>> -shift; 
                localSeen1 |= (shift >= 0) ? seen4 >>> shift : seen4 << -shift;
                localWall1 |= (shift >= 0) ? wall4 >>> shift : wall4 << -shift;
                 
                seen3 |= (shift >= 0) ? localSeen2 << shift : localSeen2 >>> -shift;
                wall3 |= (shift >= 0) ? localWall2 << shift : localWall2 >>> -shift; 
                localSeen2 |= (shift >= 0) ? seen3 >>> shift : seen3 << -shift;
                localWall2 |= (shift >= 0) ? wall3 >>> shift : wall3 << -shift;
                 
                seen2 |= (shift >= 0) ? localSeen3 << shift : localSeen3 >>> -shift;
                wall2 |= (shift >= 0) ? localWall3 << shift : localWall3 >>> -shift; 
                localSeen3 |= (shift >= 0) ? seen2 >>> shift : seen2 << -shift;
                localWall3 |= (shift >= 0) ? wall2 >>> shift : wall2 << -shift;
                 
                seen1 |= (shift >= 0) ? localSeen4 << shift : localSeen4 >>> -shift;
                wall1 |= (shift >= 0) ? localWall4 << shift : localWall4 >>> -shift; 
                localSeen4 |= (shift >= 0) ? seen1 >>> shift : seen1 << -shift;
                localWall4 |= (shift >= 0) ? wall1 >>> shift : wall1 << -shift;
                 
                seen0 |= (shift >= 0) ? localSeen5 << shift : localSeen5 >>> -shift;
                wall0 |= (shift >= 0) ? localWall5 << shift : localWall5 >>> -shift; 
                localSeen5 |= (shift >= 0) ? seen0 >>> shift : seen0 << -shift;
                localWall5 |= (shift >= 0) ? wall0 >>> shift : wall0 << -shift;
                
            break;
            
            case 6: 
                seen6 |= (shift >= 0) ? localSeen0 << shift : localSeen0 >>> -shift;
                wall6 |= (shift >= 0) ? localWall0 << shift : localWall0 >>> -shift; 
                localSeen0 |= (shift >= 0) ? seen6 >>> shift : seen6 << -shift;
                localWall0 |= (shift >= 0) ? wall6 >>> shift : wall6 << -shift;
                 
                seen5 |= (shift >= 0) ? localSeen1 << shift : localSeen1 >>> -shift;
                wall5 |= (shift >= 0) ? localWall1 << shift : localWall1 >>> -shift; 
                localSeen1 |= (shift >= 0) ? seen5 >>> shift : seen5 << -shift;
                localWall1 |= (shift >= 0) ? wall5 >>> shift : wall5 << -shift;
                 
                seen4 |= (shift >= 0) ? localSeen2 << shift : localSeen2 >>> -shift;
                wall4 |= (shift >= 0) ? localWall2 << shift : localWall2 >>> -shift; 
                localSeen2 |= (shift >= 0) ? seen4 >>> shift : seen4 << -shift;
                localWall2 |= (shift >= 0) ? wall4 >>> shift : wall4 << -shift;
                 
                seen3 |= (shift >= 0) ? localSeen3 << shift : localSeen3 >>> -shift;
                wall3 |= (shift >= 0) ? localWall3 << shift : localWall3 >>> -shift; 
                localSeen3 |= (shift >= 0) ? seen3 >>> shift : seen3 << -shift;
                localWall3 |= (shift >= 0) ? wall3 >>> shift : wall3 << -shift;
                 
                seen2 |= (shift >= 0) ? localSeen4 << shift : localSeen4 >>> -shift;
                wall2 |= (shift >= 0) ? localWall4 << shift : localWall4 >>> -shift; 
                localSeen4 |= (shift >= 0) ? seen2 >>> shift : seen2 << -shift;
                localWall4 |= (shift >= 0) ? wall2 >>> shift : wall2 << -shift;
                 
                seen1 |= (shift >= 0) ? localSeen5 << shift : localSeen5 >>> -shift;
                wall1 |= (shift >= 0) ? localWall5 << shift : localWall5 >>> -shift; 
                localSeen5 |= (shift >= 0) ? seen1 >>> shift : seen1 << -shift;
                localWall5 |= (shift >= 0) ? wall1 >>> shift : wall1 << -shift;
                 
                seen0 |= (shift >= 0) ? localSeen6 << shift : localSeen6 >>> -shift;
                wall0 |= (shift >= 0) ? localWall6 << shift : localWall6 >>> -shift; 
                localSeen6 |= (shift >= 0) ? seen0 >>> shift : seen0 << -shift;
                localWall6 |= (shift >= 0) ? wall0 >>> shift : wall0 << -shift;
                
            break;
            
            case 7: 
                seen7 |= (shift >= 0) ? localSeen0 << shift : localSeen0 >>> -shift;
                wall7 |= (shift >= 0) ? localWall0 << shift : localWall0 >>> -shift; 
                localSeen0 |= (shift >= 0) ? seen7 >>> shift : seen7 << -shift;
                localWall0 |= (shift >= 0) ? wall7 >>> shift : wall7 << -shift;
                 
                seen6 |= (shift >= 0) ? localSeen1 << shift : localSeen1 >>> -shift;
                wall6 |= (shift >= 0) ? localWall1 << shift : localWall1 >>> -shift; 
                localSeen1 |= (shift >= 0) ? seen6 >>> shift : seen6 << -shift;
                localWall1 |= (shift >= 0) ? wall6 >>> shift : wall6 << -shift;
                 
                seen5 |= (shift >= 0) ? localSeen2 << shift : localSeen2 >>> -shift;
                wall5 |= (shift >= 0) ? localWall2 << shift : localWall2 >>> -shift; 
                localSeen2 |= (shift >= 0) ? seen5 >>> shift : seen5 << -shift;
                localWall2 |= (shift >= 0) ? wall5 >>> shift : wall5 << -shift;
                 
                seen4 |= (shift >= 0) ? localSeen3 << shift : localSeen3 >>> -shift;
                wall4 |= (shift >= 0) ? localWall3 << shift : localWall3 >>> -shift; 
                localSeen3 |= (shift >= 0) ? seen4 >>> shift : seen4 << -shift;
                localWall3 |= (shift >= 0) ? wall4 >>> shift : wall4 << -shift;
                 
                seen3 |= (shift >= 0) ? localSeen4 << shift : localSeen4 >>> -shift;
                wall3 |= (shift >= 0) ? localWall4 << shift : localWall4 >>> -shift; 
                localSeen4 |= (shift >= 0) ? seen3 >>> shift : seen3 << -shift;
                localWall4 |= (shift >= 0) ? wall3 >>> shift : wall3 << -shift;
                 
                seen2 |= (shift >= 0) ? localSeen5 << shift : localSeen5 >>> -shift;
                wall2 |= (shift >= 0) ? localWall5 << shift : localWall5 >>> -shift; 
                localSeen5 |= (shift >= 0) ? seen2 >>> shift : seen2 << -shift;
                localWall5 |= (shift >= 0) ? wall2 >>> shift : wall2 << -shift;
                 
                seen1 |= (shift >= 0) ? localSeen6 << shift : localSeen6 >>> -shift;
                wall1 |= (shift >= 0) ? localWall6 << shift : localWall6 >>> -shift; 
                localSeen6 |= (shift >= 0) ? seen1 >>> shift : seen1 << -shift;
                localWall6 |= (shift >= 0) ? wall1 >>> shift : wall1 << -shift;
                 
                seen0 |= (shift >= 0) ? localSeen7 << shift : localSeen7 >>> -shift;
                wall0 |= (shift >= 0) ? localWall7 << shift : localWall7 >>> -shift; 
                localSeen7 |= (shift >= 0) ? seen0 >>> shift : seen0 << -shift;
                localWall7 |= (shift >= 0) ? wall0 >>> shift : wall0 << -shift;
                
            break;
            
            case 8: 
                seen8 |= (shift >= 0) ? localSeen0 << shift : localSeen0 >>> -shift;
                wall8 |= (shift >= 0) ? localWall0 << shift : localWall0 >>> -shift; 
                localSeen0 |= (shift >= 0) ? seen8 >>> shift : seen8 << -shift;
                localWall0 |= (shift >= 0) ? wall8 >>> shift : wall8 << -shift;
                 
                seen7 |= (shift >= 0) ? localSeen1 << shift : localSeen1 >>> -shift;
                wall7 |= (shift >= 0) ? localWall1 << shift : localWall1 >>> -shift; 
                localSeen1 |= (shift >= 0) ? seen7 >>> shift : seen7 << -shift;
                localWall1 |= (shift >= 0) ? wall7 >>> shift : wall7 << -shift;
                 
                seen6 |= (shift >= 0) ? localSeen2 << shift : localSeen2 >>> -shift;
                wall6 |= (shift >= 0) ? localWall2 << shift : localWall2 >>> -shift; 
                localSeen2 |= (shift >= 0) ? seen6 >>> shift : seen6 << -shift;
                localWall2 |= (shift >= 0) ? wall6 >>> shift : wall6 << -shift;
                 
                seen5 |= (shift >= 0) ? localSeen3 << shift : localSeen3 >>> -shift;
                wall5 |= (shift >= 0) ? localWall3 << shift : localWall3 >>> -shift; 
                localSeen3 |= (shift >= 0) ? seen5 >>> shift : seen5 << -shift;
                localWall3 |= (shift >= 0) ? wall5 >>> shift : wall5 << -shift;
                 
                seen4 |= (shift >= 0) ? localSeen4 << shift : localSeen4 >>> -shift;
                wall4 |= (shift >= 0) ? localWall4 << shift : localWall4 >>> -shift; 
                localSeen4 |= (shift >= 0) ? seen4 >>> shift : seen4 << -shift;
                localWall4 |= (shift >= 0) ? wall4 >>> shift : wall4 << -shift;
                 
                seen3 |= (shift >= 0) ? localSeen5 << shift : localSeen5 >>> -shift;
                wall3 |= (shift >= 0) ? localWall5 << shift : localWall5 >>> -shift; 
                localSeen5 |= (shift >= 0) ? seen3 >>> shift : seen3 << -shift;
                localWall5 |= (shift >= 0) ? wall3 >>> shift : wall3 << -shift;
                 
                seen2 |= (shift >= 0) ? localSeen6 << shift : localSeen6 >>> -shift;
                wall2 |= (shift >= 0) ? localWall6 << shift : localWall6 >>> -shift; 
                localSeen6 |= (shift >= 0) ? seen2 >>> shift : seen2 << -shift;
                localWall6 |= (shift >= 0) ? wall2 >>> shift : wall2 << -shift;
                 
                seen1 |= (shift >= 0) ? localSeen7 << shift : localSeen7 >>> -shift;
                wall1 |= (shift >= 0) ? localWall7 << shift : localWall7 >>> -shift; 
                localSeen7 |= (shift >= 0) ? seen1 >>> shift : seen1 << -shift;
                localWall7 |= (shift >= 0) ? wall1 >>> shift : wall1 << -shift;
                 
                seen0 |= (shift >= 0) ? localSeen8 << shift : localSeen8 >>> -shift;
                wall0 |= (shift >= 0) ? localWall8 << shift : localWall8 >>> -shift; 
                localSeen8 |= (shift >= 0) ? seen0 >>> shift : seen0 << -shift;
                localWall8 |= (shift >= 0) ? wall0 >>> shift : wall0 << -shift;
                
            break;
            
            case 9: 
                seen9 |= (shift >= 0) ? localSeen0 << shift : localSeen0 >>> -shift;
                wall9 |= (shift >= 0) ? localWall0 << shift : localWall0 >>> -shift; 
                localSeen0 |= (shift >= 0) ? seen9 >>> shift : seen9 << -shift;
                localWall0 |= (shift >= 0) ? wall9 >>> shift : wall9 << -shift;
                 
                seen8 |= (shift >= 0) ? localSeen1 << shift : localSeen1 >>> -shift;
                wall8 |= (shift >= 0) ? localWall1 << shift : localWall1 >>> -shift; 
                localSeen1 |= (shift >= 0) ? seen8 >>> shift : seen8 << -shift;
                localWall1 |= (shift >= 0) ? wall8 >>> shift : wall8 << -shift;
                 
                seen7 |= (shift >= 0) ? localSeen2 << shift : localSeen2 >>> -shift;
                wall7 |= (shift >= 0) ? localWall2 << shift : localWall2 >>> -shift; 
                localSeen2 |= (shift >= 0) ? seen7 >>> shift : seen7 << -shift;
                localWall2 |= (shift >= 0) ? wall7 >>> shift : wall7 << -shift;
                 
                seen6 |= (shift >= 0) ? localSeen3 << shift : localSeen3 >>> -shift;
                wall6 |= (shift >= 0) ? localWall3 << shift : localWall3 >>> -shift; 
                localSeen3 |= (shift >= 0) ? seen6 >>> shift : seen6 << -shift;
                localWall3 |= (shift >= 0) ? wall6 >>> shift : wall6 << -shift;
                 
                seen5 |= (shift >= 0) ? localSeen4 << shift : localSeen4 >>> -shift;
                wall5 |= (shift >= 0) ? localWall4 << shift : localWall4 >>> -shift; 
                localSeen4 |= (shift >= 0) ? seen5 >>> shift : seen5 << -shift;
                localWall4 |= (shift >= 0) ? wall5 >>> shift : wall5 << -shift;
                 
                seen4 |= (shift >= 0) ? localSeen5 << shift : localSeen5 >>> -shift;
                wall4 |= (shift >= 0) ? localWall5 << shift : localWall5 >>> -shift; 
                localSeen5 |= (shift >= 0) ? seen4 >>> shift : seen4 << -shift;
                localWall5 |= (shift >= 0) ? wall4 >>> shift : wall4 << -shift;
                 
                seen3 |= (shift >= 0) ? localSeen6 << shift : localSeen6 >>> -shift;
                wall3 |= (shift >= 0) ? localWall6 << shift : localWall6 >>> -shift; 
                localSeen6 |= (shift >= 0) ? seen3 >>> shift : seen3 << -shift;
                localWall6 |= (shift >= 0) ? wall3 >>> shift : wall3 << -shift;
                 
                seen2 |= (shift >= 0) ? localSeen7 << shift : localSeen7 >>> -shift;
                wall2 |= (shift >= 0) ? localWall7 << shift : localWall7 >>> -shift; 
                localSeen7 |= (shift >= 0) ? seen2 >>> shift : seen2 << -shift;
                localWall7 |= (shift >= 0) ? wall2 >>> shift : wall2 << -shift;
                 
                seen1 |= (shift >= 0) ? localSeen8 << shift : localSeen8 >>> -shift;
                wall1 |= (shift >= 0) ? localWall8 << shift : localWall8 >>> -shift; 
                localSeen8 |= (shift >= 0) ? seen1 >>> shift : seen1 << -shift;
                localWall8 |= (shift >= 0) ? wall1 >>> shift : wall1 << -shift;
                
            break;
            
            case 10: 
                seen10 |= (shift >= 0) ? localSeen0 << shift : localSeen0 >>> -shift;
                wall10 |= (shift >= 0) ? localWall0 << shift : localWall0 >>> -shift; 
                localSeen0 |= (shift >= 0) ? seen10 >>> shift : seen10 << -shift;
                localWall0 |= (shift >= 0) ? wall10 >>> shift : wall10 << -shift;
                 
                seen9 |= (shift >= 0) ? localSeen1 << shift : localSeen1 >>> -shift;
                wall9 |= (shift >= 0) ? localWall1 << shift : localWall1 >>> -shift; 
                localSeen1 |= (shift >= 0) ? seen9 >>> shift : seen9 << -shift;
                localWall1 |= (shift >= 0) ? wall9 >>> shift : wall9 << -shift;
                 
                seen8 |= (shift >= 0) ? localSeen2 << shift : localSeen2 >>> -shift;
                wall8 |= (shift >= 0) ? localWall2 << shift : localWall2 >>> -shift; 
                localSeen2 |= (shift >= 0) ? seen8 >>> shift : seen8 << -shift;
                localWall2 |= (shift >= 0) ? wall8 >>> shift : wall8 << -shift;
                 
                seen7 |= (shift >= 0) ? localSeen3 << shift : localSeen3 >>> -shift;
                wall7 |= (shift >= 0) ? localWall3 << shift : localWall3 >>> -shift; 
                localSeen3 |= (shift >= 0) ? seen7 >>> shift : seen7 << -shift;
                localWall3 |= (shift >= 0) ? wall7 >>> shift : wall7 << -shift;
                 
                seen6 |= (shift >= 0) ? localSeen4 << shift : localSeen4 >>> -shift;
                wall6 |= (shift >= 0) ? localWall4 << shift : localWall4 >>> -shift; 
                localSeen4 |= (shift >= 0) ? seen6 >>> shift : seen6 << -shift;
                localWall4 |= (shift >= 0) ? wall6 >>> shift : wall6 << -shift;
                 
                seen5 |= (shift >= 0) ? localSeen5 << shift : localSeen5 >>> -shift;
                wall5 |= (shift >= 0) ? localWall5 << shift : localWall5 >>> -shift; 
                localSeen5 |= (shift >= 0) ? seen5 >>> shift : seen5 << -shift;
                localWall5 |= (shift >= 0) ? wall5 >>> shift : wall5 << -shift;
                 
                seen4 |= (shift >= 0) ? localSeen6 << shift : localSeen6 >>> -shift;
                wall4 |= (shift >= 0) ? localWall6 << shift : localWall6 >>> -shift; 
                localSeen6 |= (shift >= 0) ? seen4 >>> shift : seen4 << -shift;
                localWall6 |= (shift >= 0) ? wall4 >>> shift : wall4 << -shift;
                 
                seen3 |= (shift >= 0) ? localSeen7 << shift : localSeen7 >>> -shift;
                wall3 |= (shift >= 0) ? localWall7 << shift : localWall7 >>> -shift; 
                localSeen7 |= (shift >= 0) ? seen3 >>> shift : seen3 << -shift;
                localWall7 |= (shift >= 0) ? wall3 >>> shift : wall3 << -shift;
                 
                seen2 |= (shift >= 0) ? localSeen8 << shift : localSeen8 >>> -shift;
                wall2 |= (shift >= 0) ? localWall8 << shift : localWall8 >>> -shift; 
                localSeen8 |= (shift >= 0) ? seen2 >>> shift : seen2 << -shift;
                localWall8 |= (shift >= 0) ? wall2 >>> shift : wall2 << -shift;
                
            break;
            
            case 11: 
                seen11 |= (shift >= 0) ? localSeen0 << shift : localSeen0 >>> -shift;
                wall11 |= (shift >= 0) ? localWall0 << shift : localWall0 >>> -shift; 
                localSeen0 |= (shift >= 0) ? seen11 >>> shift : seen11 << -shift;
                localWall0 |= (shift >= 0) ? wall11 >>> shift : wall11 << -shift;
                 
                seen10 |= (shift >= 0) ? localSeen1 << shift : localSeen1 >>> -shift;
                wall10 |= (shift >= 0) ? localWall1 << shift : localWall1 >>> -shift; 
                localSeen1 |= (shift >= 0) ? seen10 >>> shift : seen10 << -shift;
                localWall1 |= (shift >= 0) ? wall10 >>> shift : wall10 << -shift;
                 
                seen9 |= (shift >= 0) ? localSeen2 << shift : localSeen2 >>> -shift;
                wall9 |= (shift >= 0) ? localWall2 << shift : localWall2 >>> -shift; 
                localSeen2 |= (shift >= 0) ? seen9 >>> shift : seen9 << -shift;
                localWall2 |= (shift >= 0) ? wall9 >>> shift : wall9 << -shift;
                 
                seen8 |= (shift >= 0) ? localSeen3 << shift : localSeen3 >>> -shift;
                wall8 |= (shift >= 0) ? localWall3 << shift : localWall3 >>> -shift; 
                localSeen3 |= (shift >= 0) ? seen8 >>> shift : seen8 << -shift;
                localWall3 |= (shift >= 0) ? wall8 >>> shift : wall8 << -shift;
                 
                seen7 |= (shift >= 0) ? localSeen4 << shift : localSeen4 >>> -shift;
                wall7 |= (shift >= 0) ? localWall4 << shift : localWall4 >>> -shift; 
                localSeen4 |= (shift >= 0) ? seen7 >>> shift : seen7 << -shift;
                localWall4 |= (shift >= 0) ? wall7 >>> shift : wall7 << -shift;
                 
                seen6 |= (shift >= 0) ? localSeen5 << shift : localSeen5 >>> -shift;
                wall6 |= (shift >= 0) ? localWall5 << shift : localWall5 >>> -shift; 
                localSeen5 |= (shift >= 0) ? seen6 >>> shift : seen6 << -shift;
                localWall5 |= (shift >= 0) ? wall6 >>> shift : wall6 << -shift;
                 
                seen5 |= (shift >= 0) ? localSeen6 << shift : localSeen6 >>> -shift;
                wall5 |= (shift >= 0) ? localWall6 << shift : localWall6 >>> -shift; 
                localSeen6 |= (shift >= 0) ? seen5 >>> shift : seen5 << -shift;
                localWall6 |= (shift >= 0) ? wall5 >>> shift : wall5 << -shift;
                 
                seen4 |= (shift >= 0) ? localSeen7 << shift : localSeen7 >>> -shift;
                wall4 |= (shift >= 0) ? localWall7 << shift : localWall7 >>> -shift; 
                localSeen7 |= (shift >= 0) ? seen4 >>> shift : seen4 << -shift;
                localWall7 |= (shift >= 0) ? wall4 >>> shift : wall4 << -shift;
                 
                seen3 |= (shift >= 0) ? localSeen8 << shift : localSeen8 >>> -shift;
                wall3 |= (shift >= 0) ? localWall8 << shift : localWall8 >>> -shift; 
                localSeen8 |= (shift >= 0) ? seen3 >>> shift : seen3 << -shift;
                localWall8 |= (shift >= 0) ? wall3 >>> shift : wall3 << -shift;
                
            break;
            
            case 12: 
                seen12 |= (shift >= 0) ? localSeen0 << shift : localSeen0 >>> -shift;
                wall12 |= (shift >= 0) ? localWall0 << shift : localWall0 >>> -shift; 
                localSeen0 |= (shift >= 0) ? seen12 >>> shift : seen12 << -shift;
                localWall0 |= (shift >= 0) ? wall12 >>> shift : wall12 << -shift;
                 
                seen11 |= (shift >= 0) ? localSeen1 << shift : localSeen1 >>> -shift;
                wall11 |= (shift >= 0) ? localWall1 << shift : localWall1 >>> -shift; 
                localSeen1 |= (shift >= 0) ? seen11 >>> shift : seen11 << -shift;
                localWall1 |= (shift >= 0) ? wall11 >>> shift : wall11 << -shift;
                 
                seen10 |= (shift >= 0) ? localSeen2 << shift : localSeen2 >>> -shift;
                wall10 |= (shift >= 0) ? localWall2 << shift : localWall2 >>> -shift; 
                localSeen2 |= (shift >= 0) ? seen10 >>> shift : seen10 << -shift;
                localWall2 |= (shift >= 0) ? wall10 >>> shift : wall10 << -shift;
                 
                seen9 |= (shift >= 0) ? localSeen3 << shift : localSeen3 >>> -shift;
                wall9 |= (shift >= 0) ? localWall3 << shift : localWall3 >>> -shift; 
                localSeen3 |= (shift >= 0) ? seen9 >>> shift : seen9 << -shift;
                localWall3 |= (shift >= 0) ? wall9 >>> shift : wall9 << -shift;
                 
                seen8 |= (shift >= 0) ? localSeen4 << shift : localSeen4 >>> -shift;
                wall8 |= (shift >= 0) ? localWall4 << shift : localWall4 >>> -shift; 
                localSeen4 |= (shift >= 0) ? seen8 >>> shift : seen8 << -shift;
                localWall4 |= (shift >= 0) ? wall8 >>> shift : wall8 << -shift;
                 
                seen7 |= (shift >= 0) ? localSeen5 << shift : localSeen5 >>> -shift;
                wall7 |= (shift >= 0) ? localWall5 << shift : localWall5 >>> -shift; 
                localSeen5 |= (shift >= 0) ? seen7 >>> shift : seen7 << -shift;
                localWall5 |= (shift >= 0) ? wall7 >>> shift : wall7 << -shift;
                 
                seen6 |= (shift >= 0) ? localSeen6 << shift : localSeen6 >>> -shift;
                wall6 |= (shift >= 0) ? localWall6 << shift : localWall6 >>> -shift; 
                localSeen6 |= (shift >= 0) ? seen6 >>> shift : seen6 << -shift;
                localWall6 |= (shift >= 0) ? wall6 >>> shift : wall6 << -shift;
                 
                seen5 |= (shift >= 0) ? localSeen7 << shift : localSeen7 >>> -shift;
                wall5 |= (shift >= 0) ? localWall7 << shift : localWall7 >>> -shift; 
                localSeen7 |= (shift >= 0) ? seen5 >>> shift : seen5 << -shift;
                localWall7 |= (shift >= 0) ? wall5 >>> shift : wall5 << -shift;
                 
                seen4 |= (shift >= 0) ? localSeen8 << shift : localSeen8 >>> -shift;
                wall4 |= (shift >= 0) ? localWall8 << shift : localWall8 >>> -shift; 
                localSeen8 |= (shift >= 0) ? seen4 >>> shift : seen4 << -shift;
                localWall8 |= (shift >= 0) ? wall4 >>> shift : wall4 << -shift;
                
            break;
            
            case 13: 
                seen13 |= (shift >= 0) ? localSeen0 << shift : localSeen0 >>> -shift;
                wall13 |= (shift >= 0) ? localWall0 << shift : localWall0 >>> -shift; 
                localSeen0 |= (shift >= 0) ? seen13 >>> shift : seen13 << -shift;
                localWall0 |= (shift >= 0) ? wall13 >>> shift : wall13 << -shift;
                 
                seen12 |= (shift >= 0) ? localSeen1 << shift : localSeen1 >>> -shift;
                wall12 |= (shift >= 0) ? localWall1 << shift : localWall1 >>> -shift; 
                localSeen1 |= (shift >= 0) ? seen12 >>> shift : seen12 << -shift;
                localWall1 |= (shift >= 0) ? wall12 >>> shift : wall12 << -shift;
                 
                seen11 |= (shift >= 0) ? localSeen2 << shift : localSeen2 >>> -shift;
                wall11 |= (shift >= 0) ? localWall2 << shift : localWall2 >>> -shift; 
                localSeen2 |= (shift >= 0) ? seen11 >>> shift : seen11 << -shift;
                localWall2 |= (shift >= 0) ? wall11 >>> shift : wall11 << -shift;
                 
                seen10 |= (shift >= 0) ? localSeen3 << shift : localSeen3 >>> -shift;
                wall10 |= (shift >= 0) ? localWall3 << shift : localWall3 >>> -shift; 
                localSeen3 |= (shift >= 0) ? seen10 >>> shift : seen10 << -shift;
                localWall3 |= (shift >= 0) ? wall10 >>> shift : wall10 << -shift;
                 
                seen9 |= (shift >= 0) ? localSeen4 << shift : localSeen4 >>> -shift;
                wall9 |= (shift >= 0) ? localWall4 << shift : localWall4 >>> -shift; 
                localSeen4 |= (shift >= 0) ? seen9 >>> shift : seen9 << -shift;
                localWall4 |= (shift >= 0) ? wall9 >>> shift : wall9 << -shift;
                 
                seen8 |= (shift >= 0) ? localSeen5 << shift : localSeen5 >>> -shift;
                wall8 |= (shift >= 0) ? localWall5 << shift : localWall5 >>> -shift; 
                localSeen5 |= (shift >= 0) ? seen8 >>> shift : seen8 << -shift;
                localWall5 |= (shift >= 0) ? wall8 >>> shift : wall8 << -shift;
                 
                seen7 |= (shift >= 0) ? localSeen6 << shift : localSeen6 >>> -shift;
                wall7 |= (shift >= 0) ? localWall6 << shift : localWall6 >>> -shift; 
                localSeen6 |= (shift >= 0) ? seen7 >>> shift : seen7 << -shift;
                localWall6 |= (shift >= 0) ? wall7 >>> shift : wall7 << -shift;
                 
                seen6 |= (shift >= 0) ? localSeen7 << shift : localSeen7 >>> -shift;
                wall6 |= (shift >= 0) ? localWall7 << shift : localWall7 >>> -shift; 
                localSeen7 |= (shift >= 0) ? seen6 >>> shift : seen6 << -shift;
                localWall7 |= (shift >= 0) ? wall6 >>> shift : wall6 << -shift;
                 
                seen5 |= (shift >= 0) ? localSeen8 << shift : localSeen8 >>> -shift;
                wall5 |= (shift >= 0) ? localWall8 << shift : localWall8 >>> -shift; 
                localSeen8 |= (shift >= 0) ? seen5 >>> shift : seen5 << -shift;
                localWall8 |= (shift >= 0) ? wall5 >>> shift : wall5 << -shift;
                
            break;
            
            case 14: 
                seen14 |= (shift >= 0) ? localSeen0 << shift : localSeen0 >>> -shift;
                wall14 |= (shift >= 0) ? localWall0 << shift : localWall0 >>> -shift; 
                localSeen0 |= (shift >= 0) ? seen14 >>> shift : seen14 << -shift;
                localWall0 |= (shift >= 0) ? wall14 >>> shift : wall14 << -shift;
                 
                seen13 |= (shift >= 0) ? localSeen1 << shift : localSeen1 >>> -shift;
                wall13 |= (shift >= 0) ? localWall1 << shift : localWall1 >>> -shift; 
                localSeen1 |= (shift >= 0) ? seen13 >>> shift : seen13 << -shift;
                localWall1 |= (shift >= 0) ? wall13 >>> shift : wall13 << -shift;
                 
                seen12 |= (shift >= 0) ? localSeen2 << shift : localSeen2 >>> -shift;
                wall12 |= (shift >= 0) ? localWall2 << shift : localWall2 >>> -shift; 
                localSeen2 |= (shift >= 0) ? seen12 >>> shift : seen12 << -shift;
                localWall2 |= (shift >= 0) ? wall12 >>> shift : wall12 << -shift;
                 
                seen11 |= (shift >= 0) ? localSeen3 << shift : localSeen3 >>> -shift;
                wall11 |= (shift >= 0) ? localWall3 << shift : localWall3 >>> -shift; 
                localSeen3 |= (shift >= 0) ? seen11 >>> shift : seen11 << -shift;
                localWall3 |= (shift >= 0) ? wall11 >>> shift : wall11 << -shift;
                 
                seen10 |= (shift >= 0) ? localSeen4 << shift : localSeen4 >>> -shift;
                wall10 |= (shift >= 0) ? localWall4 << shift : localWall4 >>> -shift; 
                localSeen4 |= (shift >= 0) ? seen10 >>> shift : seen10 << -shift;
                localWall4 |= (shift >= 0) ? wall10 >>> shift : wall10 << -shift;
                 
                seen9 |= (shift >= 0) ? localSeen5 << shift : localSeen5 >>> -shift;
                wall9 |= (shift >= 0) ? localWall5 << shift : localWall5 >>> -shift; 
                localSeen5 |= (shift >= 0) ? seen9 >>> shift : seen9 << -shift;
                localWall5 |= (shift >= 0) ? wall9 >>> shift : wall9 << -shift;
                 
                seen8 |= (shift >= 0) ? localSeen6 << shift : localSeen6 >>> -shift;
                wall8 |= (shift >= 0) ? localWall6 << shift : localWall6 >>> -shift; 
                localSeen6 |= (shift >= 0) ? seen8 >>> shift : seen8 << -shift;
                localWall6 |= (shift >= 0) ? wall8 >>> shift : wall8 << -shift;
                 
                seen7 |= (shift >= 0) ? localSeen7 << shift : localSeen7 >>> -shift;
                wall7 |= (shift >= 0) ? localWall7 << shift : localWall7 >>> -shift; 
                localSeen7 |= (shift >= 0) ? seen7 >>> shift : seen7 << -shift;
                localWall7 |= (shift >= 0) ? wall7 >>> shift : wall7 << -shift;
                 
                seen6 |= (shift >= 0) ? localSeen8 << shift : localSeen8 >>> -shift;
                wall6 |= (shift >= 0) ? localWall8 << shift : localWall8 >>> -shift; 
                localSeen8 |= (shift >= 0) ? seen6 >>> shift : seen6 << -shift;
                localWall8 |= (shift >= 0) ? wall6 >>> shift : wall6 << -shift;
                
            break;
            
            case 15: 
                seen15 |= (shift >= 0) ? localSeen0 << shift : localSeen0 >>> -shift;
                wall15 |= (shift >= 0) ? localWall0 << shift : localWall0 >>> -shift; 
                localSeen0 |= (shift >= 0) ? seen15 >>> shift : seen15 << -shift;
                localWall0 |= (shift >= 0) ? wall15 >>> shift : wall15 << -shift;
                 
                seen14 |= (shift >= 0) ? localSeen1 << shift : localSeen1 >>> -shift;
                wall14 |= (shift >= 0) ? localWall1 << shift : localWall1 >>> -shift; 
                localSeen1 |= (shift >= 0) ? seen14 >>> shift : seen14 << -shift;
                localWall1 |= (shift >= 0) ? wall14 >>> shift : wall14 << -shift;
                 
                seen13 |= (shift >= 0) ? localSeen2 << shift : localSeen2 >>> -shift;
                wall13 |= (shift >= 0) ? localWall2 << shift : localWall2 >>> -shift; 
                localSeen2 |= (shift >= 0) ? seen13 >>> shift : seen13 << -shift;
                localWall2 |= (shift >= 0) ? wall13 >>> shift : wall13 << -shift;
                 
                seen12 |= (shift >= 0) ? localSeen3 << shift : localSeen3 >>> -shift;
                wall12 |= (shift >= 0) ? localWall3 << shift : localWall3 >>> -shift; 
                localSeen3 |= (shift >= 0) ? seen12 >>> shift : seen12 << -shift;
                localWall3 |= (shift >= 0) ? wall12 >>> shift : wall12 << -shift;
                 
                seen11 |= (shift >= 0) ? localSeen4 << shift : localSeen4 >>> -shift;
                wall11 |= (shift >= 0) ? localWall4 << shift : localWall4 >>> -shift; 
                localSeen4 |= (shift >= 0) ? seen11 >>> shift : seen11 << -shift;
                localWall4 |= (shift >= 0) ? wall11 >>> shift : wall11 << -shift;
                 
                seen10 |= (shift >= 0) ? localSeen5 << shift : localSeen5 >>> -shift;
                wall10 |= (shift >= 0) ? localWall5 << shift : localWall5 >>> -shift; 
                localSeen5 |= (shift >= 0) ? seen10 >>> shift : seen10 << -shift;
                localWall5 |= (shift >= 0) ? wall10 >>> shift : wall10 << -shift;
                 
                seen9 |= (shift >= 0) ? localSeen6 << shift : localSeen6 >>> -shift;
                wall9 |= (shift >= 0) ? localWall6 << shift : localWall6 >>> -shift; 
                localSeen6 |= (shift >= 0) ? seen9 >>> shift : seen9 << -shift;
                localWall6 |= (shift >= 0) ? wall9 >>> shift : wall9 << -shift;
                 
                seen8 |= (shift >= 0) ? localSeen7 << shift : localSeen7 >>> -shift;
                wall8 |= (shift >= 0) ? localWall7 << shift : localWall7 >>> -shift; 
                localSeen7 |= (shift >= 0) ? seen8 >>> shift : seen8 << -shift;
                localWall7 |= (shift >= 0) ? wall8 >>> shift : wall8 << -shift;
                 
                seen7 |= (shift >= 0) ? localSeen8 << shift : localSeen8 >>> -shift;
                wall7 |= (shift >= 0) ? localWall8 << shift : localWall8 >>> -shift; 
                localSeen8 |= (shift >= 0) ? seen7 >>> shift : seen7 << -shift;
                localWall8 |= (shift >= 0) ? wall7 >>> shift : wall7 << -shift;
                
            break;
            
            case 16: 
                seen16 |= (shift >= 0) ? localSeen0 << shift : localSeen0 >>> -shift;
                wall16 |= (shift >= 0) ? localWall0 << shift : localWall0 >>> -shift; 
                localSeen0 |= (shift >= 0) ? seen16 >>> shift : seen16 << -shift;
                localWall0 |= (shift >= 0) ? wall16 >>> shift : wall16 << -shift;
                 
                seen15 |= (shift >= 0) ? localSeen1 << shift : localSeen1 >>> -shift;
                wall15 |= (shift >= 0) ? localWall1 << shift : localWall1 >>> -shift; 
                localSeen1 |= (shift >= 0) ? seen15 >>> shift : seen15 << -shift;
                localWall1 |= (shift >= 0) ? wall15 >>> shift : wall15 << -shift;
                 
                seen14 |= (shift >= 0) ? localSeen2 << shift : localSeen2 >>> -shift;
                wall14 |= (shift >= 0) ? localWall2 << shift : localWall2 >>> -shift; 
                localSeen2 |= (shift >= 0) ? seen14 >>> shift : seen14 << -shift;
                localWall2 |= (shift >= 0) ? wall14 >>> shift : wall14 << -shift;
                 
                seen13 |= (shift >= 0) ? localSeen3 << shift : localSeen3 >>> -shift;
                wall13 |= (shift >= 0) ? localWall3 << shift : localWall3 >>> -shift; 
                localSeen3 |= (shift >= 0) ? seen13 >>> shift : seen13 << -shift;
                localWall3 |= (shift >= 0) ? wall13 >>> shift : wall13 << -shift;
                 
                seen12 |= (shift >= 0) ? localSeen4 << shift : localSeen4 >>> -shift;
                wall12 |= (shift >= 0) ? localWall4 << shift : localWall4 >>> -shift; 
                localSeen4 |= (shift >= 0) ? seen12 >>> shift : seen12 << -shift;
                localWall4 |= (shift >= 0) ? wall12 >>> shift : wall12 << -shift;
                 
                seen11 |= (shift >= 0) ? localSeen5 << shift : localSeen5 >>> -shift;
                wall11 |= (shift >= 0) ? localWall5 << shift : localWall5 >>> -shift; 
                localSeen5 |= (shift >= 0) ? seen11 >>> shift : seen11 << -shift;
                localWall5 |= (shift >= 0) ? wall11 >>> shift : wall11 << -shift;
                 
                seen10 |= (shift >= 0) ? localSeen6 << shift : localSeen6 >>> -shift;
                wall10 |= (shift >= 0) ? localWall6 << shift : localWall6 >>> -shift; 
                localSeen6 |= (shift >= 0) ? seen10 >>> shift : seen10 << -shift;
                localWall6 |= (shift >= 0) ? wall10 >>> shift : wall10 << -shift;
                 
                seen9 |= (shift >= 0) ? localSeen7 << shift : localSeen7 >>> -shift;
                wall9 |= (shift >= 0) ? localWall7 << shift : localWall7 >>> -shift; 
                localSeen7 |= (shift >= 0) ? seen9 >>> shift : seen9 << -shift;
                localWall7 |= (shift >= 0) ? wall9 >>> shift : wall9 << -shift;
                 
                seen8 |= (shift >= 0) ? localSeen8 << shift : localSeen8 >>> -shift;
                wall8 |= (shift >= 0) ? localWall8 << shift : localWall8 >>> -shift; 
                localSeen8 |= (shift >= 0) ? seen8 >>> shift : seen8 << -shift;
                localWall8 |= (shift >= 0) ? wall8 >>> shift : wall8 << -shift;
                
            break;
            
            case 17: 
                seen17 |= (shift >= 0) ? localSeen0 << shift : localSeen0 >>> -shift;
                wall17 |= (shift >= 0) ? localWall0 << shift : localWall0 >>> -shift; 
                localSeen0 |= (shift >= 0) ? seen17 >>> shift : seen17 << -shift;
                localWall0 |= (shift >= 0) ? wall17 >>> shift : wall17 << -shift;
                 
                seen16 |= (shift >= 0) ? localSeen1 << shift : localSeen1 >>> -shift;
                wall16 |= (shift >= 0) ? localWall1 << shift : localWall1 >>> -shift; 
                localSeen1 |= (shift >= 0) ? seen16 >>> shift : seen16 << -shift;
                localWall1 |= (shift >= 0) ? wall16 >>> shift : wall16 << -shift;
                 
                seen15 |= (shift >= 0) ? localSeen2 << shift : localSeen2 >>> -shift;
                wall15 |= (shift >= 0) ? localWall2 << shift : localWall2 >>> -shift; 
                localSeen2 |= (shift >= 0) ? seen15 >>> shift : seen15 << -shift;
                localWall2 |= (shift >= 0) ? wall15 >>> shift : wall15 << -shift;
                 
                seen14 |= (shift >= 0) ? localSeen3 << shift : localSeen3 >>> -shift;
                wall14 |= (shift >= 0) ? localWall3 << shift : localWall3 >>> -shift; 
                localSeen3 |= (shift >= 0) ? seen14 >>> shift : seen14 << -shift;
                localWall3 |= (shift >= 0) ? wall14 >>> shift : wall14 << -shift;
                 
                seen13 |= (shift >= 0) ? localSeen4 << shift : localSeen4 >>> -shift;
                wall13 |= (shift >= 0) ? localWall4 << shift : localWall4 >>> -shift; 
                localSeen4 |= (shift >= 0) ? seen13 >>> shift : seen13 << -shift;
                localWall4 |= (shift >= 0) ? wall13 >>> shift : wall13 << -shift;
                 
                seen12 |= (shift >= 0) ? localSeen5 << shift : localSeen5 >>> -shift;
                wall12 |= (shift >= 0) ? localWall5 << shift : localWall5 >>> -shift; 
                localSeen5 |= (shift >= 0) ? seen12 >>> shift : seen12 << -shift;
                localWall5 |= (shift >= 0) ? wall12 >>> shift : wall12 << -shift;
                 
                seen11 |= (shift >= 0) ? localSeen6 << shift : localSeen6 >>> -shift;
                wall11 |= (shift >= 0) ? localWall6 << shift : localWall6 >>> -shift; 
                localSeen6 |= (shift >= 0) ? seen11 >>> shift : seen11 << -shift;
                localWall6 |= (shift >= 0) ? wall11 >>> shift : wall11 << -shift;
                 
                seen10 |= (shift >= 0) ? localSeen7 << shift : localSeen7 >>> -shift;
                wall10 |= (shift >= 0) ? localWall7 << shift : localWall7 >>> -shift; 
                localSeen7 |= (shift >= 0) ? seen10 >>> shift : seen10 << -shift;
                localWall7 |= (shift >= 0) ? wall10 >>> shift : wall10 << -shift;
                 
                seen9 |= (shift >= 0) ? localSeen8 << shift : localSeen8 >>> -shift;
                wall9 |= (shift >= 0) ? localWall8 << shift : localWall8 >>> -shift; 
                localSeen8 |= (shift >= 0) ? seen9 >>> shift : seen9 << -shift;
                localWall8 |= (shift >= 0) ? wall9 >>> shift : wall9 << -shift;
                
            break;
            
            case 18: 
                seen18 |= (shift >= 0) ? localSeen0 << shift : localSeen0 >>> -shift;
                wall18 |= (shift >= 0) ? localWall0 << shift : localWall0 >>> -shift; 
                localSeen0 |= (shift >= 0) ? seen18 >>> shift : seen18 << -shift;
                localWall0 |= (shift >= 0) ? wall18 >>> shift : wall18 << -shift;
                 
                seen17 |= (shift >= 0) ? localSeen1 << shift : localSeen1 >>> -shift;
                wall17 |= (shift >= 0) ? localWall1 << shift : localWall1 >>> -shift; 
                localSeen1 |= (shift >= 0) ? seen17 >>> shift : seen17 << -shift;
                localWall1 |= (shift >= 0) ? wall17 >>> shift : wall17 << -shift;
                 
                seen16 |= (shift >= 0) ? localSeen2 << shift : localSeen2 >>> -shift;
                wall16 |= (shift >= 0) ? localWall2 << shift : localWall2 >>> -shift; 
                localSeen2 |= (shift >= 0) ? seen16 >>> shift : seen16 << -shift;
                localWall2 |= (shift >= 0) ? wall16 >>> shift : wall16 << -shift;
                 
                seen15 |= (shift >= 0) ? localSeen3 << shift : localSeen3 >>> -shift;
                wall15 |= (shift >= 0) ? localWall3 << shift : localWall3 >>> -shift; 
                localSeen3 |= (shift >= 0) ? seen15 >>> shift : seen15 << -shift;
                localWall3 |= (shift >= 0) ? wall15 >>> shift : wall15 << -shift;
                 
                seen14 |= (shift >= 0) ? localSeen4 << shift : localSeen4 >>> -shift;
                wall14 |= (shift >= 0) ? localWall4 << shift : localWall4 >>> -shift; 
                localSeen4 |= (shift >= 0) ? seen14 >>> shift : seen14 << -shift;
                localWall4 |= (shift >= 0) ? wall14 >>> shift : wall14 << -shift;
                 
                seen13 |= (shift >= 0) ? localSeen5 << shift : localSeen5 >>> -shift;
                wall13 |= (shift >= 0) ? localWall5 << shift : localWall5 >>> -shift; 
                localSeen5 |= (shift >= 0) ? seen13 >>> shift : seen13 << -shift;
                localWall5 |= (shift >= 0) ? wall13 >>> shift : wall13 << -shift;
                 
                seen12 |= (shift >= 0) ? localSeen6 << shift : localSeen6 >>> -shift;
                wall12 |= (shift >= 0) ? localWall6 << shift : localWall6 >>> -shift; 
                localSeen6 |= (shift >= 0) ? seen12 >>> shift : seen12 << -shift;
                localWall6 |= (shift >= 0) ? wall12 >>> shift : wall12 << -shift;
                 
                seen11 |= (shift >= 0) ? localSeen7 << shift : localSeen7 >>> -shift;
                wall11 |= (shift >= 0) ? localWall7 << shift : localWall7 >>> -shift; 
                localSeen7 |= (shift >= 0) ? seen11 >>> shift : seen11 << -shift;
                localWall7 |= (shift >= 0) ? wall11 >>> shift : wall11 << -shift;
                 
                seen10 |= (shift >= 0) ? localSeen8 << shift : localSeen8 >>> -shift;
                wall10 |= (shift >= 0) ? localWall8 << shift : localWall8 >>> -shift; 
                localSeen8 |= (shift >= 0) ? seen10 >>> shift : seen10 << -shift;
                localWall8 |= (shift >= 0) ? wall10 >>> shift : wall10 << -shift;
                
            break;
            
            case 19: 
                seen19 |= (shift >= 0) ? localSeen0 << shift : localSeen0 >>> -shift;
                wall19 |= (shift >= 0) ? localWall0 << shift : localWall0 >>> -shift; 
                localSeen0 |= (shift >= 0) ? seen19 >>> shift : seen19 << -shift;
                localWall0 |= (shift >= 0) ? wall19 >>> shift : wall19 << -shift;
                 
                seen18 |= (shift >= 0) ? localSeen1 << shift : localSeen1 >>> -shift;
                wall18 |= (shift >= 0) ? localWall1 << shift : localWall1 >>> -shift; 
                localSeen1 |= (shift >= 0) ? seen18 >>> shift : seen18 << -shift;
                localWall1 |= (shift >= 0) ? wall18 >>> shift : wall18 << -shift;
                 
                seen17 |= (shift >= 0) ? localSeen2 << shift : localSeen2 >>> -shift;
                wall17 |= (shift >= 0) ? localWall2 << shift : localWall2 >>> -shift; 
                localSeen2 |= (shift >= 0) ? seen17 >>> shift : seen17 << -shift;
                localWall2 |= (shift >= 0) ? wall17 >>> shift : wall17 << -shift;
                 
                seen16 |= (shift >= 0) ? localSeen3 << shift : localSeen3 >>> -shift;
                wall16 |= (shift >= 0) ? localWall3 << shift : localWall3 >>> -shift; 
                localSeen3 |= (shift >= 0) ? seen16 >>> shift : seen16 << -shift;
                localWall3 |= (shift >= 0) ? wall16 >>> shift : wall16 << -shift;
                 
                seen15 |= (shift >= 0) ? localSeen4 << shift : localSeen4 >>> -shift;
                wall15 |= (shift >= 0) ? localWall4 << shift : localWall4 >>> -shift; 
                localSeen4 |= (shift >= 0) ? seen15 >>> shift : seen15 << -shift;
                localWall4 |= (shift >= 0) ? wall15 >>> shift : wall15 << -shift;
                 
                seen14 |= (shift >= 0) ? localSeen5 << shift : localSeen5 >>> -shift;
                wall14 |= (shift >= 0) ? localWall5 << shift : localWall5 >>> -shift; 
                localSeen5 |= (shift >= 0) ? seen14 >>> shift : seen14 << -shift;
                localWall5 |= (shift >= 0) ? wall14 >>> shift : wall14 << -shift;
                 
                seen13 |= (shift >= 0) ? localSeen6 << shift : localSeen6 >>> -shift;
                wall13 |= (shift >= 0) ? localWall6 << shift : localWall6 >>> -shift; 
                localSeen6 |= (shift >= 0) ? seen13 >>> shift : seen13 << -shift;
                localWall6 |= (shift >= 0) ? wall13 >>> shift : wall13 << -shift;
                 
                seen12 |= (shift >= 0) ? localSeen7 << shift : localSeen7 >>> -shift;
                wall12 |= (shift >= 0) ? localWall7 << shift : localWall7 >>> -shift; 
                localSeen7 |= (shift >= 0) ? seen12 >>> shift : seen12 << -shift;
                localWall7 |= (shift >= 0) ? wall12 >>> shift : wall12 << -shift;
                 
                seen11 |= (shift >= 0) ? localSeen8 << shift : localSeen8 >>> -shift;
                wall11 |= (shift >= 0) ? localWall8 << shift : localWall8 >>> -shift; 
                localSeen8 |= (shift >= 0) ? seen11 >>> shift : seen11 << -shift;
                localWall8 |= (shift >= 0) ? wall11 >>> shift : wall11 << -shift;
                
            break;
            
            case 20: 
                seen20 |= (shift >= 0) ? localSeen0 << shift : localSeen0 >>> -shift;
                wall20 |= (shift >= 0) ? localWall0 << shift : localWall0 >>> -shift; 
                localSeen0 |= (shift >= 0) ? seen20 >>> shift : seen20 << -shift;
                localWall0 |= (shift >= 0) ? wall20 >>> shift : wall20 << -shift;
                 
                seen19 |= (shift >= 0) ? localSeen1 << shift : localSeen1 >>> -shift;
                wall19 |= (shift >= 0) ? localWall1 << shift : localWall1 >>> -shift; 
                localSeen1 |= (shift >= 0) ? seen19 >>> shift : seen19 << -shift;
                localWall1 |= (shift >= 0) ? wall19 >>> shift : wall19 << -shift;
                 
                seen18 |= (shift >= 0) ? localSeen2 << shift : localSeen2 >>> -shift;
                wall18 |= (shift >= 0) ? localWall2 << shift : localWall2 >>> -shift; 
                localSeen2 |= (shift >= 0) ? seen18 >>> shift : seen18 << -shift;
                localWall2 |= (shift >= 0) ? wall18 >>> shift : wall18 << -shift;
                 
                seen17 |= (shift >= 0) ? localSeen3 << shift : localSeen3 >>> -shift;
                wall17 |= (shift >= 0) ? localWall3 << shift : localWall3 >>> -shift; 
                localSeen3 |= (shift >= 0) ? seen17 >>> shift : seen17 << -shift;
                localWall3 |= (shift >= 0) ? wall17 >>> shift : wall17 << -shift;
                 
                seen16 |= (shift >= 0) ? localSeen4 << shift : localSeen4 >>> -shift;
                wall16 |= (shift >= 0) ? localWall4 << shift : localWall4 >>> -shift; 
                localSeen4 |= (shift >= 0) ? seen16 >>> shift : seen16 << -shift;
                localWall4 |= (shift >= 0) ? wall16 >>> shift : wall16 << -shift;
                 
                seen15 |= (shift >= 0) ? localSeen5 << shift : localSeen5 >>> -shift;
                wall15 |= (shift >= 0) ? localWall5 << shift : localWall5 >>> -shift; 
                localSeen5 |= (shift >= 0) ? seen15 >>> shift : seen15 << -shift;
                localWall5 |= (shift >= 0) ? wall15 >>> shift : wall15 << -shift;
                 
                seen14 |= (shift >= 0) ? localSeen6 << shift : localSeen6 >>> -shift;
                wall14 |= (shift >= 0) ? localWall6 << shift : localWall6 >>> -shift; 
                localSeen6 |= (shift >= 0) ? seen14 >>> shift : seen14 << -shift;
                localWall6 |= (shift >= 0) ? wall14 >>> shift : wall14 << -shift;
                 
                seen13 |= (shift >= 0) ? localSeen7 << shift : localSeen7 >>> -shift;
                wall13 |= (shift >= 0) ? localWall7 << shift : localWall7 >>> -shift; 
                localSeen7 |= (shift >= 0) ? seen13 >>> shift : seen13 << -shift;
                localWall7 |= (shift >= 0) ? wall13 >>> shift : wall13 << -shift;
                 
                seen12 |= (shift >= 0) ? localSeen8 << shift : localSeen8 >>> -shift;
                wall12 |= (shift >= 0) ? localWall8 << shift : localWall8 >>> -shift; 
                localSeen8 |= (shift >= 0) ? seen12 >>> shift : seen12 << -shift;
                localWall8 |= (shift >= 0) ? wall12 >>> shift : wall12 << -shift;
                
            break;
            
            case 21: 
                seen21 |= (shift >= 0) ? localSeen0 << shift : localSeen0 >>> -shift;
                wall21 |= (shift >= 0) ? localWall0 << shift : localWall0 >>> -shift; 
                localSeen0 |= (shift >= 0) ? seen21 >>> shift : seen21 << -shift;
                localWall0 |= (shift >= 0) ? wall21 >>> shift : wall21 << -shift;
                 
                seen20 |= (shift >= 0) ? localSeen1 << shift : localSeen1 >>> -shift;
                wall20 |= (shift >= 0) ? localWall1 << shift : localWall1 >>> -shift; 
                localSeen1 |= (shift >= 0) ? seen20 >>> shift : seen20 << -shift;
                localWall1 |= (shift >= 0) ? wall20 >>> shift : wall20 << -shift;
                 
                seen19 |= (shift >= 0) ? localSeen2 << shift : localSeen2 >>> -shift;
                wall19 |= (shift >= 0) ? localWall2 << shift : localWall2 >>> -shift; 
                localSeen2 |= (shift >= 0) ? seen19 >>> shift : seen19 << -shift;
                localWall2 |= (shift >= 0) ? wall19 >>> shift : wall19 << -shift;
                 
                seen18 |= (shift >= 0) ? localSeen3 << shift : localSeen3 >>> -shift;
                wall18 |= (shift >= 0) ? localWall3 << shift : localWall3 >>> -shift; 
                localSeen3 |= (shift >= 0) ? seen18 >>> shift : seen18 << -shift;
                localWall3 |= (shift >= 0) ? wall18 >>> shift : wall18 << -shift;
                 
                seen17 |= (shift >= 0) ? localSeen4 << shift : localSeen4 >>> -shift;
                wall17 |= (shift >= 0) ? localWall4 << shift : localWall4 >>> -shift; 
                localSeen4 |= (shift >= 0) ? seen17 >>> shift : seen17 << -shift;
                localWall4 |= (shift >= 0) ? wall17 >>> shift : wall17 << -shift;
                 
                seen16 |= (shift >= 0) ? localSeen5 << shift : localSeen5 >>> -shift;
                wall16 |= (shift >= 0) ? localWall5 << shift : localWall5 >>> -shift; 
                localSeen5 |= (shift >= 0) ? seen16 >>> shift : seen16 << -shift;
                localWall5 |= (shift >= 0) ? wall16 >>> shift : wall16 << -shift;
                 
                seen15 |= (shift >= 0) ? localSeen6 << shift : localSeen6 >>> -shift;
                wall15 |= (shift >= 0) ? localWall6 << shift : localWall6 >>> -shift; 
                localSeen6 |= (shift >= 0) ? seen15 >>> shift : seen15 << -shift;
                localWall6 |= (shift >= 0) ? wall15 >>> shift : wall15 << -shift;
                 
                seen14 |= (shift >= 0) ? localSeen7 << shift : localSeen7 >>> -shift;
                wall14 |= (shift >= 0) ? localWall7 << shift : localWall7 >>> -shift; 
                localSeen7 |= (shift >= 0) ? seen14 >>> shift : seen14 << -shift;
                localWall7 |= (shift >= 0) ? wall14 >>> shift : wall14 << -shift;
                 
                seen13 |= (shift >= 0) ? localSeen8 << shift : localSeen8 >>> -shift;
                wall13 |= (shift >= 0) ? localWall8 << shift : localWall8 >>> -shift; 
                localSeen8 |= (shift >= 0) ? seen13 >>> shift : seen13 << -shift;
                localWall8 |= (shift >= 0) ? wall13 >>> shift : wall13 << -shift;
                
            break;
            
            case 22: 
                seen22 |= (shift >= 0) ? localSeen0 << shift : localSeen0 >>> -shift;
                wall22 |= (shift >= 0) ? localWall0 << shift : localWall0 >>> -shift; 
                localSeen0 |= (shift >= 0) ? seen22 >>> shift : seen22 << -shift;
                localWall0 |= (shift >= 0) ? wall22 >>> shift : wall22 << -shift;
                 
                seen21 |= (shift >= 0) ? localSeen1 << shift : localSeen1 >>> -shift;
                wall21 |= (shift >= 0) ? localWall1 << shift : localWall1 >>> -shift; 
                localSeen1 |= (shift >= 0) ? seen21 >>> shift : seen21 << -shift;
                localWall1 |= (shift >= 0) ? wall21 >>> shift : wall21 << -shift;
                 
                seen20 |= (shift >= 0) ? localSeen2 << shift : localSeen2 >>> -shift;
                wall20 |= (shift >= 0) ? localWall2 << shift : localWall2 >>> -shift; 
                localSeen2 |= (shift >= 0) ? seen20 >>> shift : seen20 << -shift;
                localWall2 |= (shift >= 0) ? wall20 >>> shift : wall20 << -shift;
                 
                seen19 |= (shift >= 0) ? localSeen3 << shift : localSeen3 >>> -shift;
                wall19 |= (shift >= 0) ? localWall3 << shift : localWall3 >>> -shift; 
                localSeen3 |= (shift >= 0) ? seen19 >>> shift : seen19 << -shift;
                localWall3 |= (shift >= 0) ? wall19 >>> shift : wall19 << -shift;
                 
                seen18 |= (shift >= 0) ? localSeen4 << shift : localSeen4 >>> -shift;
                wall18 |= (shift >= 0) ? localWall4 << shift : localWall4 >>> -shift; 
                localSeen4 |= (shift >= 0) ? seen18 >>> shift : seen18 << -shift;
                localWall4 |= (shift >= 0) ? wall18 >>> shift : wall18 << -shift;
                 
                seen17 |= (shift >= 0) ? localSeen5 << shift : localSeen5 >>> -shift;
                wall17 |= (shift >= 0) ? localWall5 << shift : localWall5 >>> -shift; 
                localSeen5 |= (shift >= 0) ? seen17 >>> shift : seen17 << -shift;
                localWall5 |= (shift >= 0) ? wall17 >>> shift : wall17 << -shift;
                 
                seen16 |= (shift >= 0) ? localSeen6 << shift : localSeen6 >>> -shift;
                wall16 |= (shift >= 0) ? localWall6 << shift : localWall6 >>> -shift; 
                localSeen6 |= (shift >= 0) ? seen16 >>> shift : seen16 << -shift;
                localWall6 |= (shift >= 0) ? wall16 >>> shift : wall16 << -shift;
                 
                seen15 |= (shift >= 0) ? localSeen7 << shift : localSeen7 >>> -shift;
                wall15 |= (shift >= 0) ? localWall7 << shift : localWall7 >>> -shift; 
                localSeen7 |= (shift >= 0) ? seen15 >>> shift : seen15 << -shift;
                localWall7 |= (shift >= 0) ? wall15 >>> shift : wall15 << -shift;
                 
                seen14 |= (shift >= 0) ? localSeen8 << shift : localSeen8 >>> -shift;
                wall14 |= (shift >= 0) ? localWall8 << shift : localWall8 >>> -shift; 
                localSeen8 |= (shift >= 0) ? seen14 >>> shift : seen14 << -shift;
                localWall8 |= (shift >= 0) ? wall14 >>> shift : wall14 << -shift;
                
            break;
            
            case 23: 
                seen23 |= (shift >= 0) ? localSeen0 << shift : localSeen0 >>> -shift;
                wall23 |= (shift >= 0) ? localWall0 << shift : localWall0 >>> -shift; 
                localSeen0 |= (shift >= 0) ? seen23 >>> shift : seen23 << -shift;
                localWall0 |= (shift >= 0) ? wall23 >>> shift : wall23 << -shift;
                 
                seen22 |= (shift >= 0) ? localSeen1 << shift : localSeen1 >>> -shift;
                wall22 |= (shift >= 0) ? localWall1 << shift : localWall1 >>> -shift; 
                localSeen1 |= (shift >= 0) ? seen22 >>> shift : seen22 << -shift;
                localWall1 |= (shift >= 0) ? wall22 >>> shift : wall22 << -shift;
                 
                seen21 |= (shift >= 0) ? localSeen2 << shift : localSeen2 >>> -shift;
                wall21 |= (shift >= 0) ? localWall2 << shift : localWall2 >>> -shift; 
                localSeen2 |= (shift >= 0) ? seen21 >>> shift : seen21 << -shift;
                localWall2 |= (shift >= 0) ? wall21 >>> shift : wall21 << -shift;
                 
                seen20 |= (shift >= 0) ? localSeen3 << shift : localSeen3 >>> -shift;
                wall20 |= (shift >= 0) ? localWall3 << shift : localWall3 >>> -shift; 
                localSeen3 |= (shift >= 0) ? seen20 >>> shift : seen20 << -shift;
                localWall3 |= (shift >= 0) ? wall20 >>> shift : wall20 << -shift;
                 
                seen19 |= (shift >= 0) ? localSeen4 << shift : localSeen4 >>> -shift;
                wall19 |= (shift >= 0) ? localWall4 << shift : localWall4 >>> -shift; 
                localSeen4 |= (shift >= 0) ? seen19 >>> shift : seen19 << -shift;
                localWall4 |= (shift >= 0) ? wall19 >>> shift : wall19 << -shift;
                 
                seen18 |= (shift >= 0) ? localSeen5 << shift : localSeen5 >>> -shift;
                wall18 |= (shift >= 0) ? localWall5 << shift : localWall5 >>> -shift; 
                localSeen5 |= (shift >= 0) ? seen18 >>> shift : seen18 << -shift;
                localWall5 |= (shift >= 0) ? wall18 >>> shift : wall18 << -shift;
                 
                seen17 |= (shift >= 0) ? localSeen6 << shift : localSeen6 >>> -shift;
                wall17 |= (shift >= 0) ? localWall6 << shift : localWall6 >>> -shift; 
                localSeen6 |= (shift >= 0) ? seen17 >>> shift : seen17 << -shift;
                localWall6 |= (shift >= 0) ? wall17 >>> shift : wall17 << -shift;
                 
                seen16 |= (shift >= 0) ? localSeen7 << shift : localSeen7 >>> -shift;
                wall16 |= (shift >= 0) ? localWall7 << shift : localWall7 >>> -shift; 
                localSeen7 |= (shift >= 0) ? seen16 >>> shift : seen16 << -shift;
                localWall7 |= (shift >= 0) ? wall16 >>> shift : wall16 << -shift;
                 
                seen15 |= (shift >= 0) ? localSeen8 << shift : localSeen8 >>> -shift;
                wall15 |= (shift >= 0) ? localWall8 << shift : localWall8 >>> -shift; 
                localSeen8 |= (shift >= 0) ? seen15 >>> shift : seen15 << -shift;
                localWall8 |= (shift >= 0) ? wall15 >>> shift : wall15 << -shift;
                
            break;
            
            case 24: 
                seen24 |= (shift >= 0) ? localSeen0 << shift : localSeen0 >>> -shift;
                wall24 |= (shift >= 0) ? localWall0 << shift : localWall0 >>> -shift; 
                localSeen0 |= (shift >= 0) ? seen24 >>> shift : seen24 << -shift;
                localWall0 |= (shift >= 0) ? wall24 >>> shift : wall24 << -shift;
                 
                seen23 |= (shift >= 0) ? localSeen1 << shift : localSeen1 >>> -shift;
                wall23 |= (shift >= 0) ? localWall1 << shift : localWall1 >>> -shift; 
                localSeen1 |= (shift >= 0) ? seen23 >>> shift : seen23 << -shift;
                localWall1 |= (shift >= 0) ? wall23 >>> shift : wall23 << -shift;
                 
                seen22 |= (shift >= 0) ? localSeen2 << shift : localSeen2 >>> -shift;
                wall22 |= (shift >= 0) ? localWall2 << shift : localWall2 >>> -shift; 
                localSeen2 |= (shift >= 0) ? seen22 >>> shift : seen22 << -shift;
                localWall2 |= (shift >= 0) ? wall22 >>> shift : wall22 << -shift;
                 
                seen21 |= (shift >= 0) ? localSeen3 << shift : localSeen3 >>> -shift;
                wall21 |= (shift >= 0) ? localWall3 << shift : localWall3 >>> -shift; 
                localSeen3 |= (shift >= 0) ? seen21 >>> shift : seen21 << -shift;
                localWall3 |= (shift >= 0) ? wall21 >>> shift : wall21 << -shift;
                 
                seen20 |= (shift >= 0) ? localSeen4 << shift : localSeen4 >>> -shift;
                wall20 |= (shift >= 0) ? localWall4 << shift : localWall4 >>> -shift; 
                localSeen4 |= (shift >= 0) ? seen20 >>> shift : seen20 << -shift;
                localWall4 |= (shift >= 0) ? wall20 >>> shift : wall20 << -shift;
                 
                seen19 |= (shift >= 0) ? localSeen5 << shift : localSeen5 >>> -shift;
                wall19 |= (shift >= 0) ? localWall5 << shift : localWall5 >>> -shift; 
                localSeen5 |= (shift >= 0) ? seen19 >>> shift : seen19 << -shift;
                localWall5 |= (shift >= 0) ? wall19 >>> shift : wall19 << -shift;
                 
                seen18 |= (shift >= 0) ? localSeen6 << shift : localSeen6 >>> -shift;
                wall18 |= (shift >= 0) ? localWall6 << shift : localWall6 >>> -shift; 
                localSeen6 |= (shift >= 0) ? seen18 >>> shift : seen18 << -shift;
                localWall6 |= (shift >= 0) ? wall18 >>> shift : wall18 << -shift;
                 
                seen17 |= (shift >= 0) ? localSeen7 << shift : localSeen7 >>> -shift;
                wall17 |= (shift >= 0) ? localWall7 << shift : localWall7 >>> -shift; 
                localSeen7 |= (shift >= 0) ? seen17 >>> shift : seen17 << -shift;
                localWall7 |= (shift >= 0) ? wall17 >>> shift : wall17 << -shift;
                 
                seen16 |= (shift >= 0) ? localSeen8 << shift : localSeen8 >>> -shift;
                wall16 |= (shift >= 0) ? localWall8 << shift : localWall8 >>> -shift; 
                localSeen8 |= (shift >= 0) ? seen16 >>> shift : seen16 << -shift;
                localWall8 |= (shift >= 0) ? wall16 >>> shift : wall16 << -shift;
                
            break;
            
            case 25: 
                seen25 |= (shift >= 0) ? localSeen0 << shift : localSeen0 >>> -shift;
                wall25 |= (shift >= 0) ? localWall0 << shift : localWall0 >>> -shift; 
                localSeen0 |= (shift >= 0) ? seen25 >>> shift : seen25 << -shift;
                localWall0 |= (shift >= 0) ? wall25 >>> shift : wall25 << -shift;
                 
                seen24 |= (shift >= 0) ? localSeen1 << shift : localSeen1 >>> -shift;
                wall24 |= (shift >= 0) ? localWall1 << shift : localWall1 >>> -shift; 
                localSeen1 |= (shift >= 0) ? seen24 >>> shift : seen24 << -shift;
                localWall1 |= (shift >= 0) ? wall24 >>> shift : wall24 << -shift;
                 
                seen23 |= (shift >= 0) ? localSeen2 << shift : localSeen2 >>> -shift;
                wall23 |= (shift >= 0) ? localWall2 << shift : localWall2 >>> -shift; 
                localSeen2 |= (shift >= 0) ? seen23 >>> shift : seen23 << -shift;
                localWall2 |= (shift >= 0) ? wall23 >>> shift : wall23 << -shift;
                 
                seen22 |= (shift >= 0) ? localSeen3 << shift : localSeen3 >>> -shift;
                wall22 |= (shift >= 0) ? localWall3 << shift : localWall3 >>> -shift; 
                localSeen3 |= (shift >= 0) ? seen22 >>> shift : seen22 << -shift;
                localWall3 |= (shift >= 0) ? wall22 >>> shift : wall22 << -shift;
                 
                seen21 |= (shift >= 0) ? localSeen4 << shift : localSeen4 >>> -shift;
                wall21 |= (shift >= 0) ? localWall4 << shift : localWall4 >>> -shift; 
                localSeen4 |= (shift >= 0) ? seen21 >>> shift : seen21 << -shift;
                localWall4 |= (shift >= 0) ? wall21 >>> shift : wall21 << -shift;
                 
                seen20 |= (shift >= 0) ? localSeen5 << shift : localSeen5 >>> -shift;
                wall20 |= (shift >= 0) ? localWall5 << shift : localWall5 >>> -shift; 
                localSeen5 |= (shift >= 0) ? seen20 >>> shift : seen20 << -shift;
                localWall5 |= (shift >= 0) ? wall20 >>> shift : wall20 << -shift;
                 
                seen19 |= (shift >= 0) ? localSeen6 << shift : localSeen6 >>> -shift;
                wall19 |= (shift >= 0) ? localWall6 << shift : localWall6 >>> -shift; 
                localSeen6 |= (shift >= 0) ? seen19 >>> shift : seen19 << -shift;
                localWall6 |= (shift >= 0) ? wall19 >>> shift : wall19 << -shift;
                 
                seen18 |= (shift >= 0) ? localSeen7 << shift : localSeen7 >>> -shift;
                wall18 |= (shift >= 0) ? localWall7 << shift : localWall7 >>> -shift; 
                localSeen7 |= (shift >= 0) ? seen18 >>> shift : seen18 << -shift;
                localWall7 |= (shift >= 0) ? wall18 >>> shift : wall18 << -shift;
                 
                seen17 |= (shift >= 0) ? localSeen8 << shift : localSeen8 >>> -shift;
                wall17 |= (shift >= 0) ? localWall8 << shift : localWall8 >>> -shift; 
                localSeen8 |= (shift >= 0) ? seen17 >>> shift : seen17 << -shift;
                localWall8 |= (shift >= 0) ? wall17 >>> shift : wall17 << -shift;
                
            break;
            
            case 26: 
                seen26 |= (shift >= 0) ? localSeen0 << shift : localSeen0 >>> -shift;
                wall26 |= (shift >= 0) ? localWall0 << shift : localWall0 >>> -shift; 
                localSeen0 |= (shift >= 0) ? seen26 >>> shift : seen26 << -shift;
                localWall0 |= (shift >= 0) ? wall26 >>> shift : wall26 << -shift;
                 
                seen25 |= (shift >= 0) ? localSeen1 << shift : localSeen1 >>> -shift;
                wall25 |= (shift >= 0) ? localWall1 << shift : localWall1 >>> -shift; 
                localSeen1 |= (shift >= 0) ? seen25 >>> shift : seen25 << -shift;
                localWall1 |= (shift >= 0) ? wall25 >>> shift : wall25 << -shift;
                 
                seen24 |= (shift >= 0) ? localSeen2 << shift : localSeen2 >>> -shift;
                wall24 |= (shift >= 0) ? localWall2 << shift : localWall2 >>> -shift; 
                localSeen2 |= (shift >= 0) ? seen24 >>> shift : seen24 << -shift;
                localWall2 |= (shift >= 0) ? wall24 >>> shift : wall24 << -shift;
                 
                seen23 |= (shift >= 0) ? localSeen3 << shift : localSeen3 >>> -shift;
                wall23 |= (shift >= 0) ? localWall3 << shift : localWall3 >>> -shift; 
                localSeen3 |= (shift >= 0) ? seen23 >>> shift : seen23 << -shift;
                localWall3 |= (shift >= 0) ? wall23 >>> shift : wall23 << -shift;
                 
                seen22 |= (shift >= 0) ? localSeen4 << shift : localSeen4 >>> -shift;
                wall22 |= (shift >= 0) ? localWall4 << shift : localWall4 >>> -shift; 
                localSeen4 |= (shift >= 0) ? seen22 >>> shift : seen22 << -shift;
                localWall4 |= (shift >= 0) ? wall22 >>> shift : wall22 << -shift;
                 
                seen21 |= (shift >= 0) ? localSeen5 << shift : localSeen5 >>> -shift;
                wall21 |= (shift >= 0) ? localWall5 << shift : localWall5 >>> -shift; 
                localSeen5 |= (shift >= 0) ? seen21 >>> shift : seen21 << -shift;
                localWall5 |= (shift >= 0) ? wall21 >>> shift : wall21 << -shift;
                 
                seen20 |= (shift >= 0) ? localSeen6 << shift : localSeen6 >>> -shift;
                wall20 |= (shift >= 0) ? localWall6 << shift : localWall6 >>> -shift; 
                localSeen6 |= (shift >= 0) ? seen20 >>> shift : seen20 << -shift;
                localWall6 |= (shift >= 0) ? wall20 >>> shift : wall20 << -shift;
                 
                seen19 |= (shift >= 0) ? localSeen7 << shift : localSeen7 >>> -shift;
                wall19 |= (shift >= 0) ? localWall7 << shift : localWall7 >>> -shift; 
                localSeen7 |= (shift >= 0) ? seen19 >>> shift : seen19 << -shift;
                localWall7 |= (shift >= 0) ? wall19 >>> shift : wall19 << -shift;
                 
                seen18 |= (shift >= 0) ? localSeen8 << shift : localSeen8 >>> -shift;
                wall18 |= (shift >= 0) ? localWall8 << shift : localWall8 >>> -shift; 
                localSeen8 |= (shift >= 0) ? seen18 >>> shift : seen18 << -shift;
                localWall8 |= (shift >= 0) ? wall18 >>> shift : wall18 << -shift;
                
            break;
            
            case 27: 
                seen27 |= (shift >= 0) ? localSeen0 << shift : localSeen0 >>> -shift;
                wall27 |= (shift >= 0) ? localWall0 << shift : localWall0 >>> -shift; 
                localSeen0 |= (shift >= 0) ? seen27 >>> shift : seen27 << -shift;
                localWall0 |= (shift >= 0) ? wall27 >>> shift : wall27 << -shift;
                 
                seen26 |= (shift >= 0) ? localSeen1 << shift : localSeen1 >>> -shift;
                wall26 |= (shift >= 0) ? localWall1 << shift : localWall1 >>> -shift; 
                localSeen1 |= (shift >= 0) ? seen26 >>> shift : seen26 << -shift;
                localWall1 |= (shift >= 0) ? wall26 >>> shift : wall26 << -shift;
                 
                seen25 |= (shift >= 0) ? localSeen2 << shift : localSeen2 >>> -shift;
                wall25 |= (shift >= 0) ? localWall2 << shift : localWall2 >>> -shift; 
                localSeen2 |= (shift >= 0) ? seen25 >>> shift : seen25 << -shift;
                localWall2 |= (shift >= 0) ? wall25 >>> shift : wall25 << -shift;
                 
                seen24 |= (shift >= 0) ? localSeen3 << shift : localSeen3 >>> -shift;
                wall24 |= (shift >= 0) ? localWall3 << shift : localWall3 >>> -shift; 
                localSeen3 |= (shift >= 0) ? seen24 >>> shift : seen24 << -shift;
                localWall3 |= (shift >= 0) ? wall24 >>> shift : wall24 << -shift;
                 
                seen23 |= (shift >= 0) ? localSeen4 << shift : localSeen4 >>> -shift;
                wall23 |= (shift >= 0) ? localWall4 << shift : localWall4 >>> -shift; 
                localSeen4 |= (shift >= 0) ? seen23 >>> shift : seen23 << -shift;
                localWall4 |= (shift >= 0) ? wall23 >>> shift : wall23 << -shift;
                 
                seen22 |= (shift >= 0) ? localSeen5 << shift : localSeen5 >>> -shift;
                wall22 |= (shift >= 0) ? localWall5 << shift : localWall5 >>> -shift; 
                localSeen5 |= (shift >= 0) ? seen22 >>> shift : seen22 << -shift;
                localWall5 |= (shift >= 0) ? wall22 >>> shift : wall22 << -shift;
                 
                seen21 |= (shift >= 0) ? localSeen6 << shift : localSeen6 >>> -shift;
                wall21 |= (shift >= 0) ? localWall6 << shift : localWall6 >>> -shift; 
                localSeen6 |= (shift >= 0) ? seen21 >>> shift : seen21 << -shift;
                localWall6 |= (shift >= 0) ? wall21 >>> shift : wall21 << -shift;
                 
                seen20 |= (shift >= 0) ? localSeen7 << shift : localSeen7 >>> -shift;
                wall20 |= (shift >= 0) ? localWall7 << shift : localWall7 >>> -shift; 
                localSeen7 |= (shift >= 0) ? seen20 >>> shift : seen20 << -shift;
                localWall7 |= (shift >= 0) ? wall20 >>> shift : wall20 << -shift;
                 
                seen19 |= (shift >= 0) ? localSeen8 << shift : localSeen8 >>> -shift;
                wall19 |= (shift >= 0) ? localWall8 << shift : localWall8 >>> -shift; 
                localSeen8 |= (shift >= 0) ? seen19 >>> shift : seen19 << -shift;
                localWall8 |= (shift >= 0) ? wall19 >>> shift : wall19 << -shift;
                
            break;
            
            case 28: 
                seen28 |= (shift >= 0) ? localSeen0 << shift : localSeen0 >>> -shift;
                wall28 |= (shift >= 0) ? localWall0 << shift : localWall0 >>> -shift; 
                localSeen0 |= (shift >= 0) ? seen28 >>> shift : seen28 << -shift;
                localWall0 |= (shift >= 0) ? wall28 >>> shift : wall28 << -shift;
                 
                seen27 |= (shift >= 0) ? localSeen1 << shift : localSeen1 >>> -shift;
                wall27 |= (shift >= 0) ? localWall1 << shift : localWall1 >>> -shift; 
                localSeen1 |= (shift >= 0) ? seen27 >>> shift : seen27 << -shift;
                localWall1 |= (shift >= 0) ? wall27 >>> shift : wall27 << -shift;
                 
                seen26 |= (shift >= 0) ? localSeen2 << shift : localSeen2 >>> -shift;
                wall26 |= (shift >= 0) ? localWall2 << shift : localWall2 >>> -shift; 
                localSeen2 |= (shift >= 0) ? seen26 >>> shift : seen26 << -shift;
                localWall2 |= (shift >= 0) ? wall26 >>> shift : wall26 << -shift;
                 
                seen25 |= (shift >= 0) ? localSeen3 << shift : localSeen3 >>> -shift;
                wall25 |= (shift >= 0) ? localWall3 << shift : localWall3 >>> -shift; 
                localSeen3 |= (shift >= 0) ? seen25 >>> shift : seen25 << -shift;
                localWall3 |= (shift >= 0) ? wall25 >>> shift : wall25 << -shift;
                 
                seen24 |= (shift >= 0) ? localSeen4 << shift : localSeen4 >>> -shift;
                wall24 |= (shift >= 0) ? localWall4 << shift : localWall4 >>> -shift; 
                localSeen4 |= (shift >= 0) ? seen24 >>> shift : seen24 << -shift;
                localWall4 |= (shift >= 0) ? wall24 >>> shift : wall24 << -shift;
                 
                seen23 |= (shift >= 0) ? localSeen5 << shift : localSeen5 >>> -shift;
                wall23 |= (shift >= 0) ? localWall5 << shift : localWall5 >>> -shift; 
                localSeen5 |= (shift >= 0) ? seen23 >>> shift : seen23 << -shift;
                localWall5 |= (shift >= 0) ? wall23 >>> shift : wall23 << -shift;
                 
                seen22 |= (shift >= 0) ? localSeen6 << shift : localSeen6 >>> -shift;
                wall22 |= (shift >= 0) ? localWall6 << shift : localWall6 >>> -shift; 
                localSeen6 |= (shift >= 0) ? seen22 >>> shift : seen22 << -shift;
                localWall6 |= (shift >= 0) ? wall22 >>> shift : wall22 << -shift;
                 
                seen21 |= (shift >= 0) ? localSeen7 << shift : localSeen7 >>> -shift;
                wall21 |= (shift >= 0) ? localWall7 << shift : localWall7 >>> -shift; 
                localSeen7 |= (shift >= 0) ? seen21 >>> shift : seen21 << -shift;
                localWall7 |= (shift >= 0) ? wall21 >>> shift : wall21 << -shift;
                 
                seen20 |= (shift >= 0) ? localSeen8 << shift : localSeen8 >>> -shift;
                wall20 |= (shift >= 0) ? localWall8 << shift : localWall8 >>> -shift; 
                localSeen8 |= (shift >= 0) ? seen20 >>> shift : seen20 << -shift;
                localWall8 |= (shift >= 0) ? wall20 >>> shift : wall20 << -shift;
                
            break;
            
            case 29: 
                seen29 |= (shift >= 0) ? localSeen0 << shift : localSeen0 >>> -shift;
                wall29 |= (shift >= 0) ? localWall0 << shift : localWall0 >>> -shift; 
                localSeen0 |= (shift >= 0) ? seen29 >>> shift : seen29 << -shift;
                localWall0 |= (shift >= 0) ? wall29 >>> shift : wall29 << -shift;
                 
                seen28 |= (shift >= 0) ? localSeen1 << shift : localSeen1 >>> -shift;
                wall28 |= (shift >= 0) ? localWall1 << shift : localWall1 >>> -shift; 
                localSeen1 |= (shift >= 0) ? seen28 >>> shift : seen28 << -shift;
                localWall1 |= (shift >= 0) ? wall28 >>> shift : wall28 << -shift;
                 
                seen27 |= (shift >= 0) ? localSeen2 << shift : localSeen2 >>> -shift;
                wall27 |= (shift >= 0) ? localWall2 << shift : localWall2 >>> -shift; 
                localSeen2 |= (shift >= 0) ? seen27 >>> shift : seen27 << -shift;
                localWall2 |= (shift >= 0) ? wall27 >>> shift : wall27 << -shift;
                 
                seen26 |= (shift >= 0) ? localSeen3 << shift : localSeen3 >>> -shift;
                wall26 |= (shift >= 0) ? localWall3 << shift : localWall3 >>> -shift; 
                localSeen3 |= (shift >= 0) ? seen26 >>> shift : seen26 << -shift;
                localWall3 |= (shift >= 0) ? wall26 >>> shift : wall26 << -shift;
                 
                seen25 |= (shift >= 0) ? localSeen4 << shift : localSeen4 >>> -shift;
                wall25 |= (shift >= 0) ? localWall4 << shift : localWall4 >>> -shift; 
                localSeen4 |= (shift >= 0) ? seen25 >>> shift : seen25 << -shift;
                localWall4 |= (shift >= 0) ? wall25 >>> shift : wall25 << -shift;
                 
                seen24 |= (shift >= 0) ? localSeen5 << shift : localSeen5 >>> -shift;
                wall24 |= (shift >= 0) ? localWall5 << shift : localWall5 >>> -shift; 
                localSeen5 |= (shift >= 0) ? seen24 >>> shift : seen24 << -shift;
                localWall5 |= (shift >= 0) ? wall24 >>> shift : wall24 << -shift;
                 
                seen23 |= (shift >= 0) ? localSeen6 << shift : localSeen6 >>> -shift;
                wall23 |= (shift >= 0) ? localWall6 << shift : localWall6 >>> -shift; 
                localSeen6 |= (shift >= 0) ? seen23 >>> shift : seen23 << -shift;
                localWall6 |= (shift >= 0) ? wall23 >>> shift : wall23 << -shift;
                 
                seen22 |= (shift >= 0) ? localSeen7 << shift : localSeen7 >>> -shift;
                wall22 |= (shift >= 0) ? localWall7 << shift : localWall7 >>> -shift; 
                localSeen7 |= (shift >= 0) ? seen22 >>> shift : seen22 << -shift;
                localWall7 |= (shift >= 0) ? wall22 >>> shift : wall22 << -shift;
                 
                seen21 |= (shift >= 0) ? localSeen8 << shift : localSeen8 >>> -shift;
                wall21 |= (shift >= 0) ? localWall8 << shift : localWall8 >>> -shift; 
                localSeen8 |= (shift >= 0) ? seen21 >>> shift : seen21 << -shift;
                localWall8 |= (shift >= 0) ? wall21 >>> shift : wall21 << -shift;
                
            break;
            
            case 30: 
                seen30 |= (shift >= 0) ? localSeen0 << shift : localSeen0 >>> -shift;
                wall30 |= (shift >= 0) ? localWall0 << shift : localWall0 >>> -shift; 
                localSeen0 |= (shift >= 0) ? seen30 >>> shift : seen30 << -shift;
                localWall0 |= (shift >= 0) ? wall30 >>> shift : wall30 << -shift;
                 
                seen29 |= (shift >= 0) ? localSeen1 << shift : localSeen1 >>> -shift;
                wall29 |= (shift >= 0) ? localWall1 << shift : localWall1 >>> -shift; 
                localSeen1 |= (shift >= 0) ? seen29 >>> shift : seen29 << -shift;
                localWall1 |= (shift >= 0) ? wall29 >>> shift : wall29 << -shift;
                 
                seen28 |= (shift >= 0) ? localSeen2 << shift : localSeen2 >>> -shift;
                wall28 |= (shift >= 0) ? localWall2 << shift : localWall2 >>> -shift; 
                localSeen2 |= (shift >= 0) ? seen28 >>> shift : seen28 << -shift;
                localWall2 |= (shift >= 0) ? wall28 >>> shift : wall28 << -shift;
                 
                seen27 |= (shift >= 0) ? localSeen3 << shift : localSeen3 >>> -shift;
                wall27 |= (shift >= 0) ? localWall3 << shift : localWall3 >>> -shift; 
                localSeen3 |= (shift >= 0) ? seen27 >>> shift : seen27 << -shift;
                localWall3 |= (shift >= 0) ? wall27 >>> shift : wall27 << -shift;
                 
                seen26 |= (shift >= 0) ? localSeen4 << shift : localSeen4 >>> -shift;
                wall26 |= (shift >= 0) ? localWall4 << shift : localWall4 >>> -shift; 
                localSeen4 |= (shift >= 0) ? seen26 >>> shift : seen26 << -shift;
                localWall4 |= (shift >= 0) ? wall26 >>> shift : wall26 << -shift;
                 
                seen25 |= (shift >= 0) ? localSeen5 << shift : localSeen5 >>> -shift;
                wall25 |= (shift >= 0) ? localWall5 << shift : localWall5 >>> -shift; 
                localSeen5 |= (shift >= 0) ? seen25 >>> shift : seen25 << -shift;
                localWall5 |= (shift >= 0) ? wall25 >>> shift : wall25 << -shift;
                 
                seen24 |= (shift >= 0) ? localSeen6 << shift : localSeen6 >>> -shift;
                wall24 |= (shift >= 0) ? localWall6 << shift : localWall6 >>> -shift; 
                localSeen6 |= (shift >= 0) ? seen24 >>> shift : seen24 << -shift;
                localWall6 |= (shift >= 0) ? wall24 >>> shift : wall24 << -shift;
                 
                seen23 |= (shift >= 0) ? localSeen7 << shift : localSeen7 >>> -shift;
                wall23 |= (shift >= 0) ? localWall7 << shift : localWall7 >>> -shift; 
                localSeen7 |= (shift >= 0) ? seen23 >>> shift : seen23 << -shift;
                localWall7 |= (shift >= 0) ? wall23 >>> shift : wall23 << -shift;
                 
                seen22 |= (shift >= 0) ? localSeen8 << shift : localSeen8 >>> -shift;
                wall22 |= (shift >= 0) ? localWall8 << shift : localWall8 >>> -shift; 
                localSeen8 |= (shift >= 0) ? seen22 >>> shift : seen22 << -shift;
                localWall8 |= (shift >= 0) ? wall22 >>> shift : wall22 << -shift;
                
            break;
            
        }
    }

    private static void updateGlobalVisionHi(int topY) {
        int shift = 57 - rc.getLocation().x;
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
            break;
            
        }
    }

    public static boolean isWall(MapLocation loc) {
        int shift = W-loc.x-1;
        //System.out.println(shift + ", " + (60 - loc.y - 1));
        switch(60 - loc.y - 1) {
            
            case 0:
            //System.out.println(shift + ", " + 59 + ".. " + String.format("%60s", Long.toBinaryString(wall59)).replace(' ', '0'));
            return (((wall59 >>> shift) & 1) > 0);
            
            case 1:
            //System.out.println(shift + ", " + 58 + ".. " + String.format("%60s", Long.toBinaryString(wall58)).replace(' ', '0'));
            return (((wall58 >>> shift) & 1) > 0);
            
            case 2:
            //System.out.println(shift + ", " + 57 + ".. " + String.format("%60s", Long.toBinaryString(wall57)).replace(' ', '0'));
            return (((wall57 >>> shift) & 1) > 0);
            
            case 3:
            //System.out.println(shift + ", " + 56 + ".. " + String.format("%60s", Long.toBinaryString(wall56)).replace(' ', '0'));
            return (((wall56 >>> shift) & 1) > 0);
            
            case 4:
            //System.out.println(shift + ", " + 55 + ".. " + String.format("%60s", Long.toBinaryString(wall55)).replace(' ', '0'));
            return (((wall55 >>> shift) & 1) > 0);
            
            case 5:
            //System.out.println(shift + ", " + 54 + ".. " + String.format("%60s", Long.toBinaryString(wall54)).replace(' ', '0'));
            return (((wall54 >>> shift) & 1) > 0);
            
            case 6:
            //System.out.println(shift + ", " + 53 + ".. " + String.format("%60s", Long.toBinaryString(wall53)).replace(' ', '0'));
            return (((wall53 >>> shift) & 1) > 0);
            
            case 7:
            //System.out.println(shift + ", " + 52 + ".. " + String.format("%60s", Long.toBinaryString(wall52)).replace(' ', '0'));
            return (((wall52 >>> shift) & 1) > 0);
            
            case 8:
            //System.out.println(shift + ", " + 51 + ".. " + String.format("%60s", Long.toBinaryString(wall51)).replace(' ', '0'));
            return (((wall51 >>> shift) & 1) > 0);
            
            case 9:
            //System.out.println(shift + ", " + 50 + ".. " + String.format("%60s", Long.toBinaryString(wall50)).replace(' ', '0'));
            return (((wall50 >>> shift) & 1) > 0);
            
            case 10:
            //System.out.println(shift + ", " + 49 + ".. " + String.format("%60s", Long.toBinaryString(wall49)).replace(' ', '0'));
            return (((wall49 >>> shift) & 1) > 0);
            
            case 11:
            //System.out.println(shift + ", " + 48 + ".. " + String.format("%60s", Long.toBinaryString(wall48)).replace(' ', '0'));
            return (((wall48 >>> shift) & 1) > 0);
            
            case 12:
            //System.out.println(shift + ", " + 47 + ".. " + String.format("%60s", Long.toBinaryString(wall47)).replace(' ', '0'));
            return (((wall47 >>> shift) & 1) > 0);
            
            case 13:
            //System.out.println(shift + ", " + 46 + ".. " + String.format("%60s", Long.toBinaryString(wall46)).replace(' ', '0'));
            return (((wall46 >>> shift) & 1) > 0);
            
            case 14:
            //System.out.println(shift + ", " + 45 + ".. " + String.format("%60s", Long.toBinaryString(wall45)).replace(' ', '0'));
            return (((wall45 >>> shift) & 1) > 0);
            
            case 15:
            //System.out.println(shift + ", " + 44 + ".. " + String.format("%60s", Long.toBinaryString(wall44)).replace(' ', '0'));
            return (((wall44 >>> shift) & 1) > 0);
            
            case 16:
            //System.out.println(shift + ", " + 43 + ".. " + String.format("%60s", Long.toBinaryString(wall43)).replace(' ', '0'));
            return (((wall43 >>> shift) & 1) > 0);
            
            case 17:
            //System.out.println(shift + ", " + 42 + ".. " + String.format("%60s", Long.toBinaryString(wall42)).replace(' ', '0'));
            return (((wall42 >>> shift) & 1) > 0);
            
            case 18:
            //System.out.println(shift + ", " + 41 + ".. " + String.format("%60s", Long.toBinaryString(wall41)).replace(' ', '0'));
            return (((wall41 >>> shift) & 1) > 0);
            
            case 19:
            //System.out.println(shift + ", " + 40 + ".. " + String.format("%60s", Long.toBinaryString(wall40)).replace(' ', '0'));
            return (((wall40 >>> shift) & 1) > 0);
            
            case 20:
            //System.out.println(shift + ", " + 39 + ".. " + String.format("%60s", Long.toBinaryString(wall39)).replace(' ', '0'));
            return (((wall39 >>> shift) & 1) > 0);
            
            case 21:
            //System.out.println(shift + ", " + 38 + ".. " + String.format("%60s", Long.toBinaryString(wall38)).replace(' ', '0'));
            return (((wall38 >>> shift) & 1) > 0);
            
            case 22:
            //System.out.println(shift + ", " + 37 + ".. " + String.format("%60s", Long.toBinaryString(wall37)).replace(' ', '0'));
            return (((wall37 >>> shift) & 1) > 0);
            
            case 23:
            //System.out.println(shift + ", " + 36 + ".. " + String.format("%60s", Long.toBinaryString(wall36)).replace(' ', '0'));
            return (((wall36 >>> shift) & 1) > 0);
            
            case 24:
            //System.out.println(shift + ", " + 35 + ".. " + String.format("%60s", Long.toBinaryString(wall35)).replace(' ', '0'));
            return (((wall35 >>> shift) & 1) > 0);
            
            case 25:
            //System.out.println(shift + ", " + 34 + ".. " + String.format("%60s", Long.toBinaryString(wall34)).replace(' ', '0'));
            return (((wall34 >>> shift) & 1) > 0);
            
            case 26:
            //System.out.println(shift + ", " + 33 + ".. " + String.format("%60s", Long.toBinaryString(wall33)).replace(' ', '0'));
            return (((wall33 >>> shift) & 1) > 0);
            
            case 27:
            //System.out.println(shift + ", " + 32 + ".. " + String.format("%60s", Long.toBinaryString(wall32)).replace(' ', '0'));
            return (((wall32 >>> shift) & 1) > 0);
            
            case 28:
            //System.out.println(shift + ", " + 31 + ".. " + String.format("%60s", Long.toBinaryString(wall31)).replace(' ', '0'));
            return (((wall31 >>> shift) & 1) > 0);
            
            case 29:
            //System.out.println(shift + ", " + 30 + ".. " + String.format("%60s", Long.toBinaryString(wall30)).replace(' ', '0'));
            return (((wall30 >>> shift) & 1) > 0);
            
            case 30:
            //System.out.println(shift + ", " + 29 + ".. " + String.format("%60s", Long.toBinaryString(wall29)).replace(' ', '0'));
            return (((wall29 >>> shift) & 1) > 0);
            
            case 31:
            //System.out.println(shift + ", " + 28 + ".. " + String.format("%60s", Long.toBinaryString(wall28)).replace(' ', '0'));
            return (((wall28 >>> shift) & 1) > 0);
            
            case 32:
            //System.out.println(shift + ", " + 27 + ".. " + String.format("%60s", Long.toBinaryString(wall27)).replace(' ', '0'));
            return (((wall27 >>> shift) & 1) > 0);
            
            case 33:
            //System.out.println(shift + ", " + 26 + ".. " + String.format("%60s", Long.toBinaryString(wall26)).replace(' ', '0'));
            return (((wall26 >>> shift) & 1) > 0);
            
            case 34:
            //System.out.println(shift + ", " + 25 + ".. " + String.format("%60s", Long.toBinaryString(wall25)).replace(' ', '0'));
            return (((wall25 >>> shift) & 1) > 0);
            
            case 35:
            //System.out.println(shift + ", " + 24 + ".. " + String.format("%60s", Long.toBinaryString(wall24)).replace(' ', '0'));
            return (((wall24 >>> shift) & 1) > 0);
            
            case 36:
            //System.out.println(shift + ", " + 23 + ".. " + String.format("%60s", Long.toBinaryString(wall23)).replace(' ', '0'));
            return (((wall23 >>> shift) & 1) > 0);
            
            case 37:
            //System.out.println(shift + ", " + 22 + ".. " + String.format("%60s", Long.toBinaryString(wall22)).replace(' ', '0'));
            return (((wall22 >>> shift) & 1) > 0);
            
            case 38:
            //System.out.println(shift + ", " + 21 + ".. " + String.format("%60s", Long.toBinaryString(wall21)).replace(' ', '0'));
            return (((wall21 >>> shift) & 1) > 0);
            
            case 39:
            //System.out.println(shift + ", " + 20 + ".. " + String.format("%60s", Long.toBinaryString(wall20)).replace(' ', '0'));
            return (((wall20 >>> shift) & 1) > 0);
            
            case 40:
            //System.out.println(shift + ", " + 19 + ".. " + String.format("%60s", Long.toBinaryString(wall19)).replace(' ', '0'));
            return (((wall19 >>> shift) & 1) > 0);
            
            case 41:
            //System.out.println(shift + ", " + 18 + ".. " + String.format("%60s", Long.toBinaryString(wall18)).replace(' ', '0'));
            return (((wall18 >>> shift) & 1) > 0);
            
            case 42:
            //System.out.println(shift + ", " + 17 + ".. " + String.format("%60s", Long.toBinaryString(wall17)).replace(' ', '0'));
            return (((wall17 >>> shift) & 1) > 0);
            
            case 43:
            //System.out.println(shift + ", " + 16 + ".. " + String.format("%60s", Long.toBinaryString(wall16)).replace(' ', '0'));
            return (((wall16 >>> shift) & 1) > 0);
            
            case 44:
            //System.out.println(shift + ", " + 15 + ".. " + String.format("%60s", Long.toBinaryString(wall15)).replace(' ', '0'));
            return (((wall15 >>> shift) & 1) > 0);
            
            case 45:
            //System.out.println(shift + ", " + 14 + ".. " + String.format("%60s", Long.toBinaryString(wall14)).replace(' ', '0'));
            return (((wall14 >>> shift) & 1) > 0);
            
            case 46:
            //System.out.println(shift + ", " + 13 + ".. " + String.format("%60s", Long.toBinaryString(wall13)).replace(' ', '0'));
            return (((wall13 >>> shift) & 1) > 0);
            
            case 47:
            //System.out.println(shift + ", " + 12 + ".. " + String.format("%60s", Long.toBinaryString(wall12)).replace(' ', '0'));
            return (((wall12 >>> shift) & 1) > 0);
            
            case 48:
            //System.out.println(shift + ", " + 11 + ".. " + String.format("%60s", Long.toBinaryString(wall11)).replace(' ', '0'));
            return (((wall11 >>> shift) & 1) > 0);
            
            case 49:
            //System.out.println(shift + ", " + 10 + ".. " + String.format("%60s", Long.toBinaryString(wall10)).replace(' ', '0'));
            return (((wall10 >>> shift) & 1) > 0);
            
            case 50:
            //System.out.println(shift + ", " + 9 + ".. " + String.format("%60s", Long.toBinaryString(wall9)).replace(' ', '0'));
            return (((wall9 >>> shift) & 1) > 0);
            
            case 51:
            //System.out.println(shift + ", " + 8 + ".. " + String.format("%60s", Long.toBinaryString(wall8)).replace(' ', '0'));
            return (((wall8 >>> shift) & 1) > 0);
            
            case 52:
            //System.out.println(shift + ", " + 7 + ".. " + String.format("%60s", Long.toBinaryString(wall7)).replace(' ', '0'));
            return (((wall7 >>> shift) & 1) > 0);
            
            case 53:
            //System.out.println(shift + ", " + 6 + ".. " + String.format("%60s", Long.toBinaryString(wall6)).replace(' ', '0'));
            return (((wall6 >>> shift) & 1) > 0);
            
            case 54:
            //System.out.println(shift + ", " + 5 + ".. " + String.format("%60s", Long.toBinaryString(wall5)).replace(' ', '0'));
            return (((wall5 >>> shift) & 1) > 0);
            
            case 55:
            //System.out.println(shift + ", " + 4 + ".. " + String.format("%60s", Long.toBinaryString(wall4)).replace(' ', '0'));
            return (((wall4 >>> shift) & 1) > 0);
            
            case 56:
            //System.out.println(shift + ", " + 3 + ".. " + String.format("%60s", Long.toBinaryString(wall3)).replace(' ', '0'));
            return (((wall3 >>> shift) & 1) > 0);
            
            case 57:
            //System.out.println(shift + ", " + 2 + ".. " + String.format("%60s", Long.toBinaryString(wall2)).replace(' ', '0'));
            return (((wall2 >>> shift) & 1) > 0);
            
            case 58:
            //System.out.println(shift + ", " + 1 + ".. " + String.format("%60s", Long.toBinaryString(wall1)).replace(' ', '0'));
            return (((wall1 >>> shift) & 1) > 0);
            
            case 59:
            //System.out.println(shift + ", " + 0 + ".. " + String.format("%60s", Long.toBinaryString(wall0)).replace(' ', '0'));
            return (((wall0 >>> shift) & 1) > 0);
            
        }
        return false;
    }

    public static boolean isSeen(MapLocation loc) {
        int shift = W-loc.x-1;
        //System.out.println(shift + ", " + (60 - loc.y - 1));
        switch(60 - loc.y - 1) {
            
            case 0:
            return (((seen59 >>> shift) & 1) > 0);
            //System.out.println(shift + ", " + 59 + ".. " + String.format("%60s", Long.toBinaryString(wall59)).replace(' ', '0'));
            
            case 1:
            return (((seen58 >>> shift) & 1) > 0);
            //System.out.println(shift + ", " + 58 + ".. " + String.format("%60s", Long.toBinaryString(wall58)).replace(' ', '0'));
            
            case 2:
            return (((seen57 >>> shift) & 1) > 0);
            //System.out.println(shift + ", " + 57 + ".. " + String.format("%60s", Long.toBinaryString(wall57)).replace(' ', '0'));
            
            case 3:
            return (((seen56 >>> shift) & 1) > 0);
            //System.out.println(shift + ", " + 56 + ".. " + String.format("%60s", Long.toBinaryString(wall56)).replace(' ', '0'));
            
            case 4:
            return (((seen55 >>> shift) & 1) > 0);
            //System.out.println(shift + ", " + 55 + ".. " + String.format("%60s", Long.toBinaryString(wall55)).replace(' ', '0'));
            
            case 5:
            return (((seen54 >>> shift) & 1) > 0);
            //System.out.println(shift + ", " + 54 + ".. " + String.format("%60s", Long.toBinaryString(wall54)).replace(' ', '0'));
            
            case 6:
            return (((seen53 >>> shift) & 1) > 0);
            //System.out.println(shift + ", " + 53 + ".. " + String.format("%60s", Long.toBinaryString(wall53)).replace(' ', '0'));
            
            case 7:
            return (((seen52 >>> shift) & 1) > 0);
            //System.out.println(shift + ", " + 52 + ".. " + String.format("%60s", Long.toBinaryString(wall52)).replace(' ', '0'));
            
            case 8:
            return (((seen51 >>> shift) & 1) > 0);
            //System.out.println(shift + ", " + 51 + ".. " + String.format("%60s", Long.toBinaryString(wall51)).replace(' ', '0'));
            
            case 9:
            return (((seen50 >>> shift) & 1) > 0);
            //System.out.println(shift + ", " + 50 + ".. " + String.format("%60s", Long.toBinaryString(wall50)).replace(' ', '0'));
            
            case 10:
            return (((seen49 >>> shift) & 1) > 0);
            //System.out.println(shift + ", " + 49 + ".. " + String.format("%60s", Long.toBinaryString(wall49)).replace(' ', '0'));
            
            case 11:
            return (((seen48 >>> shift) & 1) > 0);
            //System.out.println(shift + ", " + 48 + ".. " + String.format("%60s", Long.toBinaryString(wall48)).replace(' ', '0'));
            
            case 12:
            return (((seen47 >>> shift) & 1) > 0);
            //System.out.println(shift + ", " + 47 + ".. " + String.format("%60s", Long.toBinaryString(wall47)).replace(' ', '0'));
            
            case 13:
            return (((seen46 >>> shift) & 1) > 0);
            //System.out.println(shift + ", " + 46 + ".. " + String.format("%60s", Long.toBinaryString(wall46)).replace(' ', '0'));
            
            case 14:
            return (((seen45 >>> shift) & 1) > 0);
            //System.out.println(shift + ", " + 45 + ".. " + String.format("%60s", Long.toBinaryString(wall45)).replace(' ', '0'));
            
            case 15:
            return (((seen44 >>> shift) & 1) > 0);
            //System.out.println(shift + ", " + 44 + ".. " + String.format("%60s", Long.toBinaryString(wall44)).replace(' ', '0'));
            
            case 16:
            return (((seen43 >>> shift) & 1) > 0);
            //System.out.println(shift + ", " + 43 + ".. " + String.format("%60s", Long.toBinaryString(wall43)).replace(' ', '0'));
            
            case 17:
            return (((seen42 >>> shift) & 1) > 0);
            //System.out.println(shift + ", " + 42 + ".. " + String.format("%60s", Long.toBinaryString(wall42)).replace(' ', '0'));
            
            case 18:
            return (((seen41 >>> shift) & 1) > 0);
            //System.out.println(shift + ", " + 41 + ".. " + String.format("%60s", Long.toBinaryString(wall41)).replace(' ', '0'));
            
            case 19:
            return (((seen40 >>> shift) & 1) > 0);
            //System.out.println(shift + ", " + 40 + ".. " + String.format("%60s", Long.toBinaryString(wall40)).replace(' ', '0'));
            
            case 20:
            return (((seen39 >>> shift) & 1) > 0);
            //System.out.println(shift + ", " + 39 + ".. " + String.format("%60s", Long.toBinaryString(wall39)).replace(' ', '0'));
            
            case 21:
            return (((seen38 >>> shift) & 1) > 0);
            //System.out.println(shift + ", " + 38 + ".. " + String.format("%60s", Long.toBinaryString(wall38)).replace(' ', '0'));
            
            case 22:
            return (((seen37 >>> shift) & 1) > 0);
            //System.out.println(shift + ", " + 37 + ".. " + String.format("%60s", Long.toBinaryString(wall37)).replace(' ', '0'));
            
            case 23:
            return (((seen36 >>> shift) & 1) > 0);
            //System.out.println(shift + ", " + 36 + ".. " + String.format("%60s", Long.toBinaryString(wall36)).replace(' ', '0'));
            
            case 24:
            return (((seen35 >>> shift) & 1) > 0);
            //System.out.println(shift + ", " + 35 + ".. " + String.format("%60s", Long.toBinaryString(wall35)).replace(' ', '0'));
            
            case 25:
            return (((seen34 >>> shift) & 1) > 0);
            //System.out.println(shift + ", " + 34 + ".. " + String.format("%60s", Long.toBinaryString(wall34)).replace(' ', '0'));
            
            case 26:
            return (((seen33 >>> shift) & 1) > 0);
            //System.out.println(shift + ", " + 33 + ".. " + String.format("%60s", Long.toBinaryString(wall33)).replace(' ', '0'));
            
            case 27:
            return (((seen32 >>> shift) & 1) > 0);
            //System.out.println(shift + ", " + 32 + ".. " + String.format("%60s", Long.toBinaryString(wall32)).replace(' ', '0'));
            
            case 28:
            return (((seen31 >>> shift) & 1) > 0);
            //System.out.println(shift + ", " + 31 + ".. " + String.format("%60s", Long.toBinaryString(wall31)).replace(' ', '0'));
            
            case 29:
            return (((seen30 >>> shift) & 1) > 0);
            //System.out.println(shift + ", " + 30 + ".. " + String.format("%60s", Long.toBinaryString(wall30)).replace(' ', '0'));
            
            case 30:
            return (((seen29 >>> shift) & 1) > 0);
            //System.out.println(shift + ", " + 29 + ".. " + String.format("%60s", Long.toBinaryString(wall29)).replace(' ', '0'));
            
            case 31:
            return (((seen28 >>> shift) & 1) > 0);
            //System.out.println(shift + ", " + 28 + ".. " + String.format("%60s", Long.toBinaryString(wall28)).replace(' ', '0'));
            
            case 32:
            return (((seen27 >>> shift) & 1) > 0);
            //System.out.println(shift + ", " + 27 + ".. " + String.format("%60s", Long.toBinaryString(wall27)).replace(' ', '0'));
            
            case 33:
            return (((seen26 >>> shift) & 1) > 0);
            //System.out.println(shift + ", " + 26 + ".. " + String.format("%60s", Long.toBinaryString(wall26)).replace(' ', '0'));
            
            case 34:
            return (((seen25 >>> shift) & 1) > 0);
            //System.out.println(shift + ", " + 25 + ".. " + String.format("%60s", Long.toBinaryString(wall25)).replace(' ', '0'));
            
            case 35:
            return (((seen24 >>> shift) & 1) > 0);
            //System.out.println(shift + ", " + 24 + ".. " + String.format("%60s", Long.toBinaryString(wall24)).replace(' ', '0'));
            
            case 36:
            return (((seen23 >>> shift) & 1) > 0);
            //System.out.println(shift + ", " + 23 + ".. " + String.format("%60s", Long.toBinaryString(wall23)).replace(' ', '0'));
            
            case 37:
            return (((seen22 >>> shift) & 1) > 0);
            //System.out.println(shift + ", " + 22 + ".. " + String.format("%60s", Long.toBinaryString(wall22)).replace(' ', '0'));
            
            case 38:
            return (((seen21 >>> shift) & 1) > 0);
            //System.out.println(shift + ", " + 21 + ".. " + String.format("%60s", Long.toBinaryString(wall21)).replace(' ', '0'));
            
            case 39:
            return (((seen20 >>> shift) & 1) > 0);
            //System.out.println(shift + ", " + 20 + ".. " + String.format("%60s", Long.toBinaryString(wall20)).replace(' ', '0'));
            
            case 40:
            return (((seen19 >>> shift) & 1) > 0);
            //System.out.println(shift + ", " + 19 + ".. " + String.format("%60s", Long.toBinaryString(wall19)).replace(' ', '0'));
            
            case 41:
            return (((seen18 >>> shift) & 1) > 0);
            //System.out.println(shift + ", " + 18 + ".. " + String.format("%60s", Long.toBinaryString(wall18)).replace(' ', '0'));
            
            case 42:
            return (((seen17 >>> shift) & 1) > 0);
            //System.out.println(shift + ", " + 17 + ".. " + String.format("%60s", Long.toBinaryString(wall17)).replace(' ', '0'));
            
            case 43:
            return (((seen16 >>> shift) & 1) > 0);
            //System.out.println(shift + ", " + 16 + ".. " + String.format("%60s", Long.toBinaryString(wall16)).replace(' ', '0'));
            
            case 44:
            return (((seen15 >>> shift) & 1) > 0);
            //System.out.println(shift + ", " + 15 + ".. " + String.format("%60s", Long.toBinaryString(wall15)).replace(' ', '0'));
            
            case 45:
            return (((seen14 >>> shift) & 1) > 0);
            //System.out.println(shift + ", " + 14 + ".. " + String.format("%60s", Long.toBinaryString(wall14)).replace(' ', '0'));
            
            case 46:
            return (((seen13 >>> shift) & 1) > 0);
            //System.out.println(shift + ", " + 13 + ".. " + String.format("%60s", Long.toBinaryString(wall13)).replace(' ', '0'));
            
            case 47:
            return (((seen12 >>> shift) & 1) > 0);
            //System.out.println(shift + ", " + 12 + ".. " + String.format("%60s", Long.toBinaryString(wall12)).replace(' ', '0'));
            
            case 48:
            return (((seen11 >>> shift) & 1) > 0);
            //System.out.println(shift + ", " + 11 + ".. " + String.format("%60s", Long.toBinaryString(wall11)).replace(' ', '0'));
            
            case 49:
            return (((seen10 >>> shift) & 1) > 0);
            //System.out.println(shift + ", " + 10 + ".. " + String.format("%60s", Long.toBinaryString(wall10)).replace(' ', '0'));
            
            case 50:
            return (((seen9 >>> shift) & 1) > 0);
            //System.out.println(shift + ", " + 9 + ".. " + String.format("%60s", Long.toBinaryString(wall9)).replace(' ', '0'));
            
            case 51:
            return (((seen8 >>> shift) & 1) > 0);
            //System.out.println(shift + ", " + 8 + ".. " + String.format("%60s", Long.toBinaryString(wall8)).replace(' ', '0'));
            
            case 52:
            return (((seen7 >>> shift) & 1) > 0);
            //System.out.println(shift + ", " + 7 + ".. " + String.format("%60s", Long.toBinaryString(wall7)).replace(' ', '0'));
            
            case 53:
            return (((seen6 >>> shift) & 1) > 0);
            //System.out.println(shift + ", " + 6 + ".. " + String.format("%60s", Long.toBinaryString(wall6)).replace(' ', '0'));
            
            case 54:
            return (((seen5 >>> shift) & 1) > 0);
            //System.out.println(shift + ", " + 5 + ".. " + String.format("%60s", Long.toBinaryString(wall5)).replace(' ', '0'));
            
            case 55:
            return (((seen4 >>> shift) & 1) > 0);
            //System.out.println(shift + ", " + 4 + ".. " + String.format("%60s", Long.toBinaryString(wall4)).replace(' ', '0'));
            
            case 56:
            return (((seen3 >>> shift) & 1) > 0);
            //System.out.println(shift + ", " + 3 + ".. " + String.format("%60s", Long.toBinaryString(wall3)).replace(' ', '0'));
            
            case 57:
            return (((seen2 >>> shift) & 1) > 0);
            //System.out.println(shift + ", " + 2 + ".. " + String.format("%60s", Long.toBinaryString(wall2)).replace(' ', '0'));
            
            case 58:
            return (((seen1 >>> shift) & 1) > 0);
            //System.out.println(shift + ", " + 1 + ".. " + String.format("%60s", Long.toBinaryString(wall1)).replace(' ', '0'));
            
            case 59:
            return (((seen0 >>> shift) & 1) > 0);
            //System.out.println(shift + ", " + 0 + ".. " + String.format("%60s", Long.toBinaryString(wall0)).replace(' ', '0'));
            
        }
        return false;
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


    // Consider computing something similar for baby
    


    /*
        Computes the best direction to any location within range
    */
    public static void computeDists() throws GameActionException {

        

        
            
            
        

        // (0, 1)
        
        value31 = value40;
        dir31 = Direction.NORTH;
        
        value31 += 10 + passability31;

        
        
            
            
        

        // (-1, 0)
        if (value40 > value31) {
            
        value39 = value31;
        dir39 = dir31;
        } else {
            
        value39 = value40;
        dir39 = Direction.WEST;
        }
        
        value39 += 10 + passability39;

        
        
            
            
        

        // (1, 0)
        if (value40 > value31) {
            
        value41 = value31;
        dir41 = dir31;
        } else {
            
        value41 = value40;
        dir41 = Direction.EAST;
        }
        
        value41 += 10 + passability41;

        
        
            
            
        

        // (0, -1)
        if (value39 > value40) {
            if (value40 > value41) {
            
        value49 = value41;
        dir49 = dir41;
        } else {
            
        value49 = value40;
        dir49 = Direction.SOUTH;
        }
        } else {
            if (value39 > value41) {
            
        value49 = value41;
        dir49 = dir41;
        } else {
            
        value49 = value39;
        dir49 = dir39;
        }
        }
        
        value49 += 10 + passability49;

        
        
            
            
        

        // (-1, 1)
        if (value39 > value40) {
            if (value40 > value31) {
            
        value30 = value31;
        dir30 = dir31;
        } else {
            
        value30 = value40;
        dir30 = Direction.NORTHWEST;
        }
        } else {
            if (value39 > value31) {
            
        value30 = value31;
        dir30 = dir31;
        } else {
            
        value30 = value39;
        dir30 = dir39;
        }
        }
        
        value30 += 10 + passability30;

        
        
            
            
        

        // (1, 1)
        if (value40 > value41) {
            if (value41 > value31) {
            
        value32 = value31;
        dir32 = dir31;
        } else {
            
        value32 = value41;
        dir32 = dir41;
        }
        } else {
            if (value40 > value31) {
            
        value32 = value31;
        dir32 = dir31;
        } else {
            
        value32 = value40;
        dir32 = Direction.NORTHEAST;
        }
        }
        
        value32 += 10 + passability32;

        
        
            
            
        

        // (-1, -1)
        if (value39 > value49) {
            if (value49 > value40) {
            
        value48 = value40;
        dir48 = Direction.SOUTHWEST;
        } else {
            
        value48 = value49;
        dir48 = dir49;
        }
        } else {
            if (value39 > value40) {
            
        value48 = value40;
        dir48 = Direction.SOUTHWEST;
        } else {
            
        value48 = value39;
        dir48 = dir39;
        }
        }
        
        value48 += 10 + passability48;

        
        
            
            
        

        // (1, -1)
        if (value49 > value40) {
            if (value40 > value41) {
            
        value50 = value41;
        dir50 = dir41;
        } else {
            
        value50 = value40;
        dir50 = Direction.SOUTHEAST;
        }
        } else {
            if (value49 > value41) {
            
        value50 = value41;
        dir50 = dir41;
        } else {
            
        value50 = value49;
        dir50 = dir49;
        }
        }
        
        value50 += 10 + passability50;

        
        
            
            
        

        // (0, 2)
        if (value30 > value31) {
            if (value31 > value32) {
            
        value22 = value32;
        dir22 = dir32;
        } else {
            
        value22 = value31;
        dir22 = dir31;
        }
        } else {
            if (value30 > value32) {
            
        value22 = value32;
        dir22 = dir32;
        } else {
            
        value22 = value30;
        dir22 = dir30;
        }
        }
        
        value22 += 10 + passability22;

        
        
            
            
        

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
        
        value38 += 10 + passability38;

        
        
            
            
        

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
        
        value42 += 10 + passability42;

        
        
            
            
        

        // (0, -2)
        if (value48 > value49) {
            if (value49 > value50) {
            
        value58 = value50;
        dir58 = dir50;
        } else {
            
        value58 = value49;
        dir58 = dir49;
        }
        } else {
            if (value48 > value50) {
            
        value58 = value50;
        dir58 = dir50;
        } else {
            
        value58 = value48;
        dir58 = dir48;
        }
        }
        
        value58 += 10 + passability58;

        
        
            
            
        

        // (-1, 2)
        if (value30 > value31) {
            if (value31 > value22) {
            
        value21 = value22;
        dir21 = dir22;
        } else {
            
        value21 = value31;
        dir21 = dir31;
        }
        } else {
            if (value30 > value22) {
            
        value21 = value22;
        dir21 = dir22;
        } else {
            
        value21 = value30;
        dir21 = dir30;
        }
        }
        
        value21 += 10 + passability21;

        
        
            
            
        

        // (1, 2)
        if (value31 > value32) {
            if (value32 > value22) {
            
        value23 = value22;
        dir23 = dir22;
        } else {
            
        value23 = value32;
        dir23 = dir32;
        }
        } else {
            if (value31 > value22) {
            
        value23 = value22;
        dir23 = dir22;
        } else {
            
        value23 = value31;
        dir23 = dir31;
        }
        }
        
        value23 += 10 + passability23;

        
        
            
            
        

        // (-2, 1)
        if (value38 > value39) {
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
        } else {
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
        }
        
        value29 += 10 + passability29;

        
        
            
            
        

        // (2, 1)
        if (value41 > value32) {
            if (value32 > value42) {
            if (value42 > value23) {
            
        value33 = value23;
        dir33 = dir23;
        } else {
            
        value33 = value42;
        dir33 = dir42;
        }
        } else {
            if (value32 > value23) {
            
        value33 = value23;
        dir33 = dir23;
        } else {
            
        value33 = value32;
        dir33 = dir32;
        }
        }
        } else {
            if (value41 > value42) {
            if (value42 > value23) {
            
        value33 = value23;
        dir33 = dir23;
        } else {
            
        value33 = value42;
        dir33 = dir42;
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
        }
        
        value33 += 10 + passability33;

        
        
            
            
        

        // (-2, -1)
        if (value48 > value38) {
            if (value38 > value39) {
            
        value47 = value39;
        dir47 = dir39;
        } else {
            
        value47 = value38;
        dir47 = dir38;
        }
        } else {
            if (value48 > value39) {
            
        value47 = value39;
        dir47 = dir39;
        } else {
            
        value47 = value48;
        dir47 = dir48;
        }
        }
        
        value47 += 10 + passability47;

        
        
            
            
        

        // (2, -1)
        if (value50 > value41) {
            if (value41 > value42) {
            
        value51 = value42;
        dir51 = dir42;
        } else {
            
        value51 = value41;
        dir51 = dir41;
        }
        } else {
            if (value50 > value42) {
            
        value51 = value42;
        dir51 = dir42;
        } else {
            
        value51 = value50;
        dir51 = dir50;
        }
        }
        
        value51 += 10 + passability51;

        
        
            
            
        

        // (-1, -2)
        if (value47 > value48) {
            if (value48 > value58) {
            if (value58 > value49) {
            
        value57 = value49;
        dir57 = dir49;
        } else {
            
        value57 = value58;
        dir57 = dir58;
        }
        } else {
            if (value48 > value49) {
            
        value57 = value49;
        dir57 = dir49;
        } else {
            
        value57 = value48;
        dir57 = dir48;
        }
        }
        } else {
            if (value47 > value58) {
            if (value58 > value49) {
            
        value57 = value49;
        dir57 = dir49;
        } else {
            
        value57 = value58;
        dir57 = dir58;
        }
        } else {
            if (value47 > value49) {
            
        value57 = value49;
        dir57 = dir49;
        } else {
            
        value57 = value47;
        dir57 = dir47;
        }
        }
        }
        
        value57 += 10 + passability57;

        
        
            
            
        

        // (1, -2)
        if (value58 > value49) {
            if (value49 > value50) {
            if (value50 > value51) {
            
        value59 = value51;
        dir59 = dir51;
        } else {
            
        value59 = value50;
        dir59 = dir50;
        }
        } else {
            if (value49 > value51) {
            
        value59 = value51;
        dir59 = dir51;
        } else {
            
        value59 = value49;
        dir59 = dir49;
        }
        }
        } else {
            if (value58 > value50) {
            if (value50 > value51) {
            
        value59 = value51;
        dir59 = dir51;
        } else {
            
        value59 = value50;
        dir59 = dir50;
        }
        } else {
            if (value58 > value51) {
            
        value59 = value51;
        dir59 = dir51;
        } else {
            
        value59 = value58;
        dir59 = dir58;
        }
        }
        }
        
        value59 += 10 + passability59;

        
        
            
            
        

        // (-2, 2)
        if (value29 > value30) {
            if (value30 > value21) {
            
        value20 = value21;
        dir20 = dir21;
        } else {
            
        value20 = value30;
        dir20 = dir30;
        }
        } else {
            if (value29 > value21) {
            
        value20 = value21;
        dir20 = dir21;
        } else {
            
        value20 = value29;
        dir20 = dir29;
        }
        }
        
        value20 += 10 + passability20;

        
        
            
            
        

        // (2, 2)
        if (value32 > value33) {
            if (value33 > value23) {
            
        value24 = value23;
        dir24 = dir23;
        } else {
            
        value24 = value33;
        dir24 = dir33;
        }
        } else {
            if (value32 > value23) {
            
        value24 = value23;
        dir24 = dir23;
        } else {
            
        value24 = value32;
        dir24 = dir32;
        }
        }
        
        value24 += 10 + passability24;

        
        
            
            
        

        // (-2, -2)
        if (value47 > value57) {
            if (value57 > value48) {
            
        value56 = value48;
        dir56 = dir48;
        } else {
            
        value56 = value57;
        dir56 = dir57;
        }
        } else {
            if (value47 > value48) {
            
        value56 = value48;
        dir56 = dir48;
        } else {
            
        value56 = value47;
        dir56 = dir47;
        }
        }
        
        value56 += 10 + passability56;

        
        
            
            
        

        // (2, -2)
        if (value59 > value50) {
            if (value50 > value51) {
            
        value60 = value51;
        dir60 = dir51;
        } else {
            
        value60 = value50;
        dir60 = dir50;
        }
        } else {
            if (value59 > value51) {
            
        value60 = value51;
        dir60 = dir51;
        } else {
            
        value60 = value59;
        dir60 = dir59;
        }
        }
        
        value60 += 10 + passability60;

        
        
            
            
        

        // (0, 3)
        if (value21 > value22) {
            if (value22 > value23) {
            
        value13 = value23;
        dir13 = dir23;
        } else {
            
        value13 = value22;
        dir13 = dir22;
        }
        } else {
            if (value21 > value23) {
            
        value13 = value23;
        dir13 = dir23;
        } else {
            
        value13 = value21;
        dir13 = dir21;
        }
        }
        
        value13 += 10 + passability13;

        
        
            
            
        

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
        
        value37 += 10 + passability37;

        
        
            
            
        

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
        
        value43 += 10 + passability43;

        
        
            
            
        

        // (0, -3)
        if (value57 > value58) {
            if (value58 > value59) {
            
        value67 = value59;
        dir67 = dir59;
        } else {
            
        value67 = value58;
        dir67 = dir58;
        }
        } else {
            if (value57 > value59) {
            
        value67 = value59;
        dir67 = dir59;
        } else {
            
        value67 = value57;
        dir67 = dir57;
        }
        }
        
        value67 += 10 + passability67;

        
        
            
            
        

        // (-1, 3)
        if (value20 > value21) {
            if (value21 > value22) {
            if (value22 > value13) {
            
        value12 = value13;
        dir12 = dir13;
        } else {
            
        value12 = value22;
        dir12 = dir22;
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
            if (value20 > value22) {
            if (value22 > value13) {
            
        value12 = value13;
        dir12 = dir13;
        } else {
            
        value12 = value22;
        dir12 = dir22;
        }
        } else {
            if (value20 > value13) {
            
        value12 = value13;
        dir12 = dir13;
        } else {
            
        value12 = value20;
        dir12 = dir20;
        }
        }
        }
        
        value12 += 10 + passability12;

        
        
            
            
        

        // (1, 3)
        if (value22 > value23) {
            if (value23 > value13) {
            if (value13 > value24) {
            
        value14 = value24;
        dir14 = dir24;
        } else {
            
        value14 = value13;
        dir14 = dir13;
        }
        } else {
            if (value23 > value24) {
            
        value14 = value24;
        dir14 = dir24;
        } else {
            
        value14 = value23;
        dir14 = dir23;
        }
        }
        } else {
            if (value22 > value13) {
            if (value13 > value24) {
            
        value14 = value24;
        dir14 = dir24;
        } else {
            
        value14 = value13;
        dir14 = dir13;
        }
        } else {
            if (value22 > value24) {
            
        value14 = value24;
        dir14 = dir24;
        } else {
            
        value14 = value22;
        dir14 = dir22;
        }
        }
        }
        
        value14 += 10 + passability14;

        
        
            
            
        

        // (-3, 1)
        if (value37 > value38) {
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
        } else {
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
        }
        
        value28 += 10 + passability28;

        
        
            
            
        

        // (3, 1)
        if (value42 > value33) {
            if (value33 > value43) {
            if (value43 > value24) {
            
        value34 = value24;
        dir34 = dir24;
        } else {
            
        value34 = value43;
        dir34 = dir43;
        }
        } else {
            if (value33 > value24) {
            
        value34 = value24;
        dir34 = dir24;
        } else {
            
        value34 = value33;
        dir34 = dir33;
        }
        }
        } else {
            if (value42 > value43) {
            if (value43 > value24) {
            
        value34 = value24;
        dir34 = dir24;
        } else {
            
        value34 = value43;
        dir34 = dir43;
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
        }
        
        value34 += 10 + passability34;

        
        
            
            
        

        // (-3, -1)
        if (value56 > value47) {
            if (value47 > value37) {
            if (value37 > value38) {
            
        value46 = value38;
        dir46 = dir38;
        } else {
            
        value46 = value37;
        dir46 = dir37;
        }
        } else {
            if (value47 > value38) {
            
        value46 = value38;
        dir46 = dir38;
        } else {
            
        value46 = value47;
        dir46 = dir47;
        }
        }
        } else {
            if (value56 > value37) {
            if (value37 > value38) {
            
        value46 = value38;
        dir46 = dir38;
        } else {
            
        value46 = value37;
        dir46 = dir37;
        }
        } else {
            if (value56 > value38) {
            
        value46 = value38;
        dir46 = dir38;
        } else {
            
        value46 = value56;
        dir46 = dir56;
        }
        }
        }
        
        value46 += 10 + passability46;

        
        
            
            
        

        // (3, -1)
        if (value60 > value51) {
            if (value51 > value42) {
            if (value42 > value43) {
            
        value52 = value43;
        dir52 = dir43;
        } else {
            
        value52 = value42;
        dir52 = dir42;
        }
        } else {
            if (value51 > value43) {
            
        value52 = value43;
        dir52 = dir43;
        } else {
            
        value52 = value51;
        dir52 = dir51;
        }
        }
        } else {
            if (value60 > value42) {
            if (value42 > value43) {
            
        value52 = value43;
        dir52 = dir43;
        } else {
            
        value52 = value42;
        dir52 = dir42;
        }
        } else {
            if (value60 > value43) {
            
        value52 = value43;
        dir52 = dir43;
        } else {
            
        value52 = value60;
        dir52 = dir60;
        }
        }
        }
        
        value52 += 10 + passability52;

        
        
            
            
        

        // (-1, -3)
        if (value56 > value57) {
            if (value57 > value67) {
            if (value67 > value58) {
            
        value66 = value58;
        dir66 = dir58;
        } else {
            
        value66 = value67;
        dir66 = dir67;
        }
        } else {
            if (value57 > value58) {
            
        value66 = value58;
        dir66 = dir58;
        } else {
            
        value66 = value57;
        dir66 = dir57;
        }
        }
        } else {
            if (value56 > value67) {
            if (value67 > value58) {
            
        value66 = value58;
        dir66 = dir58;
        } else {
            
        value66 = value67;
        dir66 = dir67;
        }
        } else {
            if (value56 > value58) {
            
        value66 = value58;
        dir66 = dir58;
        } else {
            
        value66 = value56;
        dir66 = dir56;
        }
        }
        }
        
        value66 += 10 + passability66;

        
        
            
            
        

        // (1, -3)
        if (value67 > value58) {
            if (value58 > value59) {
            if (value59 > value60) {
            
        value68 = value60;
        dir68 = dir60;
        } else {
            
        value68 = value59;
        dir68 = dir59;
        }
        } else {
            if (value58 > value60) {
            
        value68 = value60;
        dir68 = dir60;
        } else {
            
        value68 = value58;
        dir68 = dir58;
        }
        }
        } else {
            if (value67 > value59) {
            if (value59 > value60) {
            
        value68 = value60;
        dir68 = dir60;
        } else {
            
        value68 = value59;
        dir68 = dir59;
        }
        } else {
            if (value67 > value60) {
            
        value68 = value60;
        dir68 = dir60;
        } else {
            
        value68 = value67;
        dir68 = dir67;
        }
        }
        }
        
        value68 += 10 + passability68;

        
        
            
            
        

        // (-2, 3)
        if (value20 > value21) {
            if (value21 > value12) {
            
        value11 = value12;
        dir11 = dir12;
        } else {
            
        value11 = value21;
        dir11 = dir21;
        }
        } else {
            if (value20 > value12) {
            
        value11 = value12;
        dir11 = dir12;
        } else {
            
        value11 = value20;
        dir11 = dir20;
        }
        }
        
        value11 += 10 + passability11;

        
        
            
            
        

        // (2, 3)
        if (value23 > value24) {
            if (value24 > value14) {
            
        value15 = value14;
        dir15 = dir14;
        } else {
            
        value15 = value24;
        dir15 = dir24;
        }
        } else {
            if (value23 > value14) {
            
        value15 = value14;
        dir15 = dir14;
        } else {
            
        value15 = value23;
        dir15 = dir23;
        }
        }
        
        value15 += 10 + passability15;

        
        
            
            
        

        // (-3, 2)
        if (value28 > value29) {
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
        } else {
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
        }
        
        value19 += 10 + passability19;

        
        
            
            
        

        // (3, 2)
        if (value33 > value24) {
            if (value24 > value34) {
            if (value34 > value15) {
            
        value25 = value15;
        dir25 = dir15;
        } else {
            
        value25 = value34;
        dir25 = dir34;
        }
        } else {
            if (value24 > value15) {
            
        value25 = value15;
        dir25 = dir15;
        } else {
            
        value25 = value24;
        dir25 = dir24;
        }
        }
        } else {
            if (value33 > value34) {
            if (value34 > value15) {
            
        value25 = value15;
        dir25 = dir15;
        } else {
            
        value25 = value34;
        dir25 = dir34;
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
        }
        
        value25 += 10 + passability25;

        
        
            
            
        

        // (-3, -2)
        if (value56 > value46) {
            if (value46 > value47) {
            
        value55 = value47;
        dir55 = dir47;
        } else {
            
        value55 = value46;
        dir55 = dir46;
        }
        } else {
            if (value56 > value47) {
            
        value55 = value47;
        dir55 = dir47;
        } else {
            
        value55 = value56;
        dir55 = dir56;
        }
        }
        
        value55 += 10 + passability55;

        
        
            
            
        

        // (3, -2)
        if (value60 > value51) {
            if (value51 > value52) {
            
        value61 = value52;
        dir61 = dir52;
        } else {
            
        value61 = value51;
        dir61 = dir51;
        }
        } else {
            if (value60 > value52) {
            
        value61 = value52;
        dir61 = dir52;
        } else {
            
        value61 = value60;
        dir61 = dir60;
        }
        }
        
        value61 += 10 + passability61;

        
        
            
            
        

        // (-2, -3)
        if (value55 > value56) {
            if (value56 > value66) {
            if (value66 > value57) {
            
        value65 = value57;
        dir65 = dir57;
        } else {
            
        value65 = value66;
        dir65 = dir66;
        }
        } else {
            if (value56 > value57) {
            
        value65 = value57;
        dir65 = dir57;
        } else {
            
        value65 = value56;
        dir65 = dir56;
        }
        }
        } else {
            if (value55 > value66) {
            if (value66 > value57) {
            
        value65 = value57;
        dir65 = dir57;
        } else {
            
        value65 = value66;
        dir65 = dir66;
        }
        } else {
            if (value55 > value57) {
            
        value65 = value57;
        dir65 = dir57;
        } else {
            
        value65 = value55;
        dir65 = dir55;
        }
        }
        }
        
        value65 += 10 + passability65;

        
        
            
            
        

        // (2, -3)
        if (value68 > value59) {
            if (value59 > value60) {
            if (value60 > value61) {
            
        value69 = value61;
        dir69 = dir61;
        } else {
            
        value69 = value60;
        dir69 = dir60;
        }
        } else {
            if (value59 > value61) {
            
        value69 = value61;
        dir69 = dir61;
        } else {
            
        value69 = value59;
        dir69 = dir59;
        }
        }
        } else {
            if (value68 > value60) {
            if (value60 > value61) {
            
        value69 = value61;
        dir69 = dir61;
        } else {
            
        value69 = value60;
        dir69 = dir60;
        }
        } else {
            if (value68 > value61) {
            
        value69 = value61;
        dir69 = dir61;
        } else {
            
        value69 = value68;
        dir69 = dir68;
        }
        }
        }
        
        value69 += 10 + passability69;

        
        
            
            
        

        // (0, 4)
        if (value12 > value13) {
            if (value13 > value14) {
            
        value4 = value14;
        dir4 = dir14;
        } else {
            
        value4 = value13;
        dir4 = dir13;
        }
        } else {
            if (value12 > value14) {
            
        value4 = value14;
        dir4 = dir14;
        } else {
            
        value4 = value12;
        dir4 = dir12;
        }
        }
        
        value4 += 10 + passability4;

        
        
            
            
        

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
        
        value36 += 10 + passability36;

        
        
            
            
        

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
        
        value44 += 10 + passability44;

        
        
            
            
        

        // (0, -4)
        if (value66 > value67) {
            if (value67 > value68) {
            
        value76 = value68;
        dir76 = dir68;
        } else {
            
        value76 = value67;
        dir76 = dir67;
        }
        } else {
            if (value66 > value68) {
            
        value76 = value68;
        dir76 = dir68;
        } else {
            
        value76 = value66;
        dir76 = dir66;
        }
        }
        
        value76 += 10 + passability76;

        
        
            
            
        

        // (-1, 4)
        if (value11 > value12) {
            if (value12 > value13) {
            if (value13 > value4) {
            
        value3 = value4;
        dir3 = dir4;
        } else {
            
        value3 = value13;
        dir3 = dir13;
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
            if (value11 > value13) {
            if (value13 > value4) {
            
        value3 = value4;
        dir3 = dir4;
        } else {
            
        value3 = value13;
        dir3 = dir13;
        }
        } else {
            if (value11 > value4) {
            
        value3 = value4;
        dir3 = dir4;
        } else {
            
        value3 = value11;
        dir3 = dir11;
        }
        }
        }
        
        value3 += 10 + passability3;

        
        
            
            
        

        // (1, 4)
        if (value13 > value14) {
            if (value14 > value4) {
            if (value4 > value15) {
            
        value5 = value15;
        dir5 = dir15;
        } else {
            
        value5 = value4;
        dir5 = dir4;
        }
        } else {
            if (value14 > value15) {
            
        value5 = value15;
        dir5 = dir15;
        } else {
            
        value5 = value14;
        dir5 = dir14;
        }
        }
        } else {
            if (value13 > value4) {
            if (value4 > value15) {
            
        value5 = value15;
        dir5 = dir15;
        } else {
            
        value5 = value4;
        dir5 = dir4;
        }
        } else {
            if (value13 > value15) {
            
        value5 = value15;
        dir5 = dir15;
        } else {
            
        value5 = value13;
        dir5 = dir13;
        }
        }
        }
        
        value5 += 10 + passability5;

        
        
            
            
        

        // (-4, 1)
        if (value36 > value37) {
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
        } else {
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
        }
        
        value27 += 10 + passability27;

        
        
            
            
        

        // (4, 1)
        if (value43 > value34) {
            if (value34 > value44) {
            if (value44 > value25) {
            
        value35 = value25;
        dir35 = dir25;
        } else {
            
        value35 = value44;
        dir35 = dir44;
        }
        } else {
            if (value34 > value25) {
            
        value35 = value25;
        dir35 = dir25;
        } else {
            
        value35 = value34;
        dir35 = dir34;
        }
        }
        } else {
            if (value43 > value44) {
            if (value44 > value25) {
            
        value35 = value25;
        dir35 = dir25;
        } else {
            
        value35 = value44;
        dir35 = dir44;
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
        }
        
        value35 += 10 + passability35;

        
        
            
            
        

        // (-4, -1)
        if (value55 > value46) {
            if (value46 > value36) {
            if (value36 > value37) {
            
        value45 = value37;
        dir45 = dir37;
        } else {
            
        value45 = value36;
        dir45 = dir36;
        }
        } else {
            if (value46 > value37) {
            
        value45 = value37;
        dir45 = dir37;
        } else {
            
        value45 = value46;
        dir45 = dir46;
        }
        }
        } else {
            if (value55 > value36) {
            if (value36 > value37) {
            
        value45 = value37;
        dir45 = dir37;
        } else {
            
        value45 = value36;
        dir45 = dir36;
        }
        } else {
            if (value55 > value37) {
            
        value45 = value37;
        dir45 = dir37;
        } else {
            
        value45 = value55;
        dir45 = dir55;
        }
        }
        }
        
        value45 += 10 + passability45;

        
        
            
            
        

        // (4, -1)
        if (value61 > value52) {
            if (value52 > value43) {
            if (value43 > value44) {
            
        value53 = value44;
        dir53 = dir44;
        } else {
            
        value53 = value43;
        dir53 = dir43;
        }
        } else {
            if (value52 > value44) {
            
        value53 = value44;
        dir53 = dir44;
        } else {
            
        value53 = value52;
        dir53 = dir52;
        }
        }
        } else {
            if (value61 > value43) {
            if (value43 > value44) {
            
        value53 = value44;
        dir53 = dir44;
        } else {
            
        value53 = value43;
        dir53 = dir43;
        }
        } else {
            if (value61 > value44) {
            
        value53 = value44;
        dir53 = dir44;
        } else {
            
        value53 = value61;
        dir53 = dir61;
        }
        }
        }
        
        value53 += 10 + passability53;

        
        
            
            
        

        // (-1, -4)
        if (value65 > value66) {
            if (value66 > value76) {
            if (value76 > value67) {
            
        value75 = value67;
        dir75 = dir67;
        } else {
            
        value75 = value76;
        dir75 = dir76;
        }
        } else {
            if (value66 > value67) {
            
        value75 = value67;
        dir75 = dir67;
        } else {
            
        value75 = value66;
        dir75 = dir66;
        }
        }
        } else {
            if (value65 > value76) {
            if (value76 > value67) {
            
        value75 = value67;
        dir75 = dir67;
        } else {
            
        value75 = value76;
        dir75 = dir76;
        }
        } else {
            if (value65 > value67) {
            
        value75 = value67;
        dir75 = dir67;
        } else {
            
        value75 = value65;
        dir75 = dir65;
        }
        }
        }
        
        value75 += 10 + passability75;

        
        
            
            
        

        // (1, -4)
        if (value76 > value67) {
            if (value67 > value68) {
            if (value68 > value69) {
            
        value77 = value69;
        dir77 = dir69;
        } else {
            
        value77 = value68;
        dir77 = dir68;
        }
        } else {
            if (value67 > value69) {
            
        value77 = value69;
        dir77 = dir69;
        } else {
            
        value77 = value67;
        dir77 = dir67;
        }
        }
        } else {
            if (value76 > value68) {
            if (value68 > value69) {
            
        value77 = value69;
        dir77 = dir69;
        } else {
            
        value77 = value68;
        dir77 = dir68;
        }
        } else {
            if (value76 > value69) {
            
        value77 = value69;
        dir77 = dir69;
        } else {
            
        value77 = value76;
        dir77 = dir76;
        }
        }
        }
        
        value77 += 10 + passability77;

        
        
            
            
        

        // (-3, 3)
        if (value19 > value20) {
            if (value20 > value11) {
            
        value10 = value11;
        dir10 = dir11;
        } else {
            
        value10 = value20;
        dir10 = dir20;
        }
        } else {
            if (value19 > value11) {
            
        value10 = value11;
        dir10 = dir11;
        } else {
            
        value10 = value19;
        dir10 = dir19;
        }
        }
        
        value10 += 10 + passability10;

        
        
            
            
        

        // (3, 3)
        if (value24 > value25) {
            if (value25 > value15) {
            
        value16 = value15;
        dir16 = dir15;
        } else {
            
        value16 = value25;
        dir16 = dir25;
        }
        } else {
            if (value24 > value15) {
            
        value16 = value15;
        dir16 = dir15;
        } else {
            
        value16 = value24;
        dir16 = dir24;
        }
        }
        
        value16 += 10 + passability16;

        
        
            
            
        

        // (-3, -3)
        if (value55 > value65) {
            if (value65 > value56) {
            
        value64 = value56;
        dir64 = dir56;
        } else {
            
        value64 = value65;
        dir64 = dir65;
        }
        } else {
            if (value55 > value56) {
            
        value64 = value56;
        dir64 = dir56;
        } else {
            
        value64 = value55;
        dir64 = dir55;
        }
        }
        
        value64 += 10 + passability64;

        
        
            
            
        

        // (3, -3)
        if (value69 > value60) {
            if (value60 > value61) {
            
        value70 = value61;
        dir70 = dir61;
        } else {
            
        value70 = value60;
        dir70 = dir60;
        }
        } else {
            if (value69 > value61) {
            
        value70 = value61;
        dir70 = dir61;
        } else {
            
        value70 = value69;
        dir70 = dir69;
        }
        }
        
        value70 += 10 + passability70;

        
        
            
            
        

        // (-2, 4)
        if (value10 > value11) {
            if (value11 > value12) {
            if (value12 > value3) {
            
        value2 = value3;
        dir2 = dir3;
        } else {
            
        value2 = value12;
        dir2 = dir12;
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
            if (value10 > value12) {
            if (value12 > value3) {
            
        value2 = value3;
        dir2 = dir3;
        } else {
            
        value2 = value12;
        dir2 = dir12;
        }
        } else {
            if (value10 > value3) {
            
        value2 = value3;
        dir2 = dir3;
        } else {
            
        value2 = value10;
        dir2 = dir10;
        }
        }
        }
        
        value2 += 10 + passability2;

        
        
            
            
        

        // (2, 4)
        if (value14 > value15) {
            if (value15 > value5) {
            if (value5 > value16) {
            
        value6 = value16;
        dir6 = dir16;
        } else {
            
        value6 = value5;
        dir6 = dir5;
        }
        } else {
            if (value15 > value16) {
            
        value6 = value16;
        dir6 = dir16;
        } else {
            
        value6 = value15;
        dir6 = dir15;
        }
        }
        } else {
            if (value14 > value5) {
            if (value5 > value16) {
            
        value6 = value16;
        dir6 = dir16;
        } else {
            
        value6 = value5;
        dir6 = dir5;
        }
        } else {
            if (value14 > value16) {
            
        value6 = value16;
        dir6 = dir16;
        } else {
            
        value6 = value14;
        dir6 = dir14;
        }
        }
        }
        
        value6 += 10 + passability6;

        
        
            
            
        

        // (-4, 2)
        if (value27 > value28) {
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
        } else {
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
        }
        
        value18 += 10 + passability18;

        
        
            
            
        

        // (4, 2)
        if (value34 > value25) {
            if (value25 > value35) {
            if (value35 > value16) {
            
        value26 = value16;
        dir26 = dir16;
        } else {
            
        value26 = value35;
        dir26 = dir35;
        }
        } else {
            if (value25 > value16) {
            
        value26 = value16;
        dir26 = dir16;
        } else {
            
        value26 = value25;
        dir26 = dir25;
        }
        }
        } else {
            if (value34 > value35) {
            if (value35 > value16) {
            
        value26 = value16;
        dir26 = dir16;
        } else {
            
        value26 = value35;
        dir26 = dir35;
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
        }
        
        value26 += 10 + passability26;

        
        
            
            
        

        // (-4, -2)
        if (value64 > value55) {
            if (value55 > value45) {
            if (value45 > value46) {
            
        value54 = value46;
        dir54 = dir46;
        } else {
            
        value54 = value45;
        dir54 = dir45;
        }
        } else {
            if (value55 > value46) {
            
        value54 = value46;
        dir54 = dir46;
        } else {
            
        value54 = value55;
        dir54 = dir55;
        }
        }
        } else {
            if (value64 > value45) {
            if (value45 > value46) {
            
        value54 = value46;
        dir54 = dir46;
        } else {
            
        value54 = value45;
        dir54 = dir45;
        }
        } else {
            if (value64 > value46) {
            
        value54 = value46;
        dir54 = dir46;
        } else {
            
        value54 = value64;
        dir54 = dir64;
        }
        }
        }
        
        value54 += 10 + passability54;

        
        
            
            
        

        // (4, -2)
        if (value70 > value61) {
            if (value61 > value52) {
            if (value52 > value53) {
            
        value62 = value53;
        dir62 = dir53;
        } else {
            
        value62 = value52;
        dir62 = dir52;
        }
        } else {
            if (value61 > value53) {
            
        value62 = value53;
        dir62 = dir53;
        } else {
            
        value62 = value61;
        dir62 = dir61;
        }
        }
        } else {
            if (value70 > value52) {
            if (value52 > value53) {
            
        value62 = value53;
        dir62 = dir53;
        } else {
            
        value62 = value52;
        dir62 = dir52;
        }
        } else {
            if (value70 > value53) {
            
        value62 = value53;
        dir62 = dir53;
        } else {
            
        value62 = value70;
        dir62 = dir70;
        }
        }
        }
        
        value62 += 10 + passability62;

        
        
            
            
        

        // (-2, -4)
        if (value64 > value65) {
            if (value65 > value75) {
            if (value75 > value66) {
            
        value74 = value66;
        dir74 = dir66;
        } else {
            
        value74 = value75;
        dir74 = dir75;
        }
        } else {
            if (value65 > value66) {
            
        value74 = value66;
        dir74 = dir66;
        } else {
            
        value74 = value65;
        dir74 = dir65;
        }
        }
        } else {
            if (value64 > value75) {
            if (value75 > value66) {
            
        value74 = value66;
        dir74 = dir66;
        } else {
            
        value74 = value75;
        dir74 = dir75;
        }
        } else {
            if (value64 > value66) {
            
        value74 = value66;
        dir74 = dir66;
        } else {
            
        value74 = value64;
        dir74 = dir64;
        }
        }
        }
        
        value74 += 10 + passability74;

        
        
            
            
        

        // (2, -4)
        if (value77 > value68) {
            if (value68 > value69) {
            if (value69 > value70) {
            
        value78 = value70;
        dir78 = dir70;
        } else {
            
        value78 = value69;
        dir78 = dir69;
        }
        } else {
            if (value68 > value70) {
            
        value78 = value70;
        dir78 = dir70;
        } else {
            
        value78 = value68;
        dir78 = dir68;
        }
        }
        } else {
            if (value77 > value69) {
            if (value69 > value70) {
            
        value78 = value70;
        dir78 = dir70;
        } else {
            
        value78 = value69;
        dir78 = dir69;
        }
        } else {
            if (value77 > value70) {
            
        value78 = value70;
        dir78 = dir70;
        } else {
            
        value78 = value77;
        dir78 = dir77;
        }
        }
        }
        
        value78 += 10 + passability78;

        
        
            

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
            case -4: 
                    bestDir = dir72;
                    val = value72;
                    break;
            case -3: 
                    bestDir = dir63;
                    val = value63;
                    break;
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
            case 3: 
                    bestDir = dir9;
                    val = value9;
                    break;
            case 4: 
                    bestDir = dir0;
                    val = value0;
                    break;
            
            }
            break;
        case -3:
            switch(dy) {
            case -4: 
                    bestDir = dir73;
                    val = value73;
                    break;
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
            case 4: 
                    bestDir = dir1;
                    val = value1;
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
            case -4: 
                    bestDir = dir79;
                    val = value79;
                    break;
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
            case 4: 
                    bestDir = dir7;
                    val = value7;
                    break;
            
            }
            break;
        case 4:
            switch(dy) {
            case -4: 
                    bestDir = dir80;
                    val = value80;
                    break;
            case -3: 
                    bestDir = dir71;
                    val = value71;
                    break;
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
            case 3: 
                    bestDir = dir17;
                    val = value17;
                    break;
            case 4: 
                    bestDir = dir8;
                    val = value8;
                    break;
            
            }
            break;
        
        }
        if(val < 1000000 && bestDir != null) return bestDir;

        // BFS did not reach destination, so try to estimate it
        int bestScore = 1000000;
        int score = 0;
        if (value40 < 1000000) { // BFS has found path here
            int dist40 = loc40.distanceSquaredTo(target);
            if (dist40 < bestScore) {
                bestScore = dist40;
                bestDir = dir40;
            }
        }
        
        if (value31 < 1000000) { // BFS has found path here
            int dist31 = loc31.distanceSquaredTo(target);
            if (dist31 < bestScore) {
                bestScore = dist31;
                bestDir = dir31;
            }
        }
        
        if (value39 < 1000000) { // BFS has found path here
            int dist39 = loc39.distanceSquaredTo(target);
            if (dist39 < bestScore) {
                bestScore = dist39;
                bestDir = dir39;
            }
        }
        
        if (value41 < 1000000) { // BFS has found path here
            int dist41 = loc41.distanceSquaredTo(target);
            if (dist41 < bestScore) {
                bestScore = dist41;
                bestDir = dir41;
            }
        }
        
        if (value49 < 1000000) { // BFS has found path here
            int dist49 = loc49.distanceSquaredTo(target);
            if (dist49 < bestScore) {
                bestScore = dist49;
                bestDir = dir49;
            }
        }
        
        if (value30 < 1000000) { // BFS has found path here
            int dist30 = loc30.distanceSquaredTo(target);
            if (dist30 < bestScore) {
                bestScore = dist30;
                bestDir = dir30;
            }
        }
        
        if (value32 < 1000000) { // BFS has found path here
            int dist32 = loc32.distanceSquaredTo(target);
            if (dist32 < bestScore) {
                bestScore = dist32;
                bestDir = dir32;
            }
        }
        
        if (value48 < 1000000) { // BFS has found path here
            int dist48 = loc48.distanceSquaredTo(target);
            if (dist48 < bestScore) {
                bestScore = dist48;
                bestDir = dir48;
            }
        }
        
        if (value50 < 1000000) { // BFS has found path here
            int dist50 = loc50.distanceSquaredTo(target);
            if (dist50 < bestScore) {
                bestScore = dist50;
                bestDir = dir50;
            }
        }
        
        if (value22 < 1000000) { // BFS has found path here
            int dist22 = loc22.distanceSquaredTo(target);
            if (dist22 < bestScore) {
                bestScore = dist22;
                bestDir = dir22;
            }
        }
        
        if (value38 < 1000000) { // BFS has found path here
            int dist38 = loc38.distanceSquaredTo(target);
            if (dist38 < bestScore) {
                bestScore = dist38;
                bestDir = dir38;
            }
        }
        
        if (value42 < 1000000) { // BFS has found path here
            int dist42 = loc42.distanceSquaredTo(target);
            if (dist42 < bestScore) {
                bestScore = dist42;
                bestDir = dir42;
            }
        }
        
        if (value58 < 1000000) { // BFS has found path here
            int dist58 = loc58.distanceSquaredTo(target);
            if (dist58 < bestScore) {
                bestScore = dist58;
                bestDir = dir58;
            }
        }
        
        if (value21 < 1000000) { // BFS has found path here
            int dist21 = loc21.distanceSquaredTo(target);
            if (dist21 < bestScore) {
                bestScore = dist21;
                bestDir = dir21;
            }
        }
        
        if (value23 < 1000000) { // BFS has found path here
            int dist23 = loc23.distanceSquaredTo(target);
            if (dist23 < bestScore) {
                bestScore = dist23;
                bestDir = dir23;
            }
        }
        
        if (value29 < 1000000) { // BFS has found path here
            int dist29 = loc29.distanceSquaredTo(target);
            if (dist29 < bestScore) {
                bestScore = dist29;
                bestDir = dir29;
            }
        }
        
        if (value33 < 1000000) { // BFS has found path here
            int dist33 = loc33.distanceSquaredTo(target);
            if (dist33 < bestScore) {
                bestScore = dist33;
                bestDir = dir33;
            }
        }
        
        if (value47 < 1000000) { // BFS has found path here
            int dist47 = loc47.distanceSquaredTo(target);
            if (dist47 < bestScore) {
                bestScore = dist47;
                bestDir = dir47;
            }
        }
        
        if (value51 < 1000000) { // BFS has found path here
            int dist51 = loc51.distanceSquaredTo(target);
            if (dist51 < bestScore) {
                bestScore = dist51;
                bestDir = dir51;
            }
        }
        
        if (value57 < 1000000) { // BFS has found path here
            int dist57 = loc57.distanceSquaredTo(target);
            if (dist57 < bestScore) {
                bestScore = dist57;
                bestDir = dir57;
            }
        }
        
        if (value59 < 1000000) { // BFS has found path here
            int dist59 = loc59.distanceSquaredTo(target);
            if (dist59 < bestScore) {
                bestScore = dist59;
                bestDir = dir59;
            }
        }
        
        if (value20 < 1000000) { // BFS has found path here
            int dist20 = loc20.distanceSquaredTo(target);
            if (dist20 < bestScore) {
                bestScore = dist20;
                bestDir = dir20;
            }
        }
        
        if (value24 < 1000000) { // BFS has found path here
            int dist24 = loc24.distanceSquaredTo(target);
            if (dist24 < bestScore) {
                bestScore = dist24;
                bestDir = dir24;
            }
        }
        
        if (value56 < 1000000) { // BFS has found path here
            int dist56 = loc56.distanceSquaredTo(target);
            if (dist56 < bestScore) {
                bestScore = dist56;
                bestDir = dir56;
            }
        }
        
        if (value60 < 1000000) { // BFS has found path here
            int dist60 = loc60.distanceSquaredTo(target);
            if (dist60 < bestScore) {
                bestScore = dist60;
                bestDir = dir60;
            }
        }
        
        if (value13 < 1000000) { // BFS has found path here
            int dist13 = loc13.distanceSquaredTo(target);
            if (dist13 < bestScore) {
                bestScore = dist13;
                bestDir = dir13;
            }
        }
        
        if (value37 < 1000000) { // BFS has found path here
            int dist37 = loc37.distanceSquaredTo(target);
            if (dist37 < bestScore) {
                bestScore = dist37;
                bestDir = dir37;
            }
        }
        
        if (value43 < 1000000) { // BFS has found path here
            int dist43 = loc43.distanceSquaredTo(target);
            if (dist43 < bestScore) {
                bestScore = dist43;
                bestDir = dir43;
            }
        }
        
        if (value67 < 1000000) { // BFS has found path here
            int dist67 = loc67.distanceSquaredTo(target);
            if (dist67 < bestScore) {
                bestScore = dist67;
                bestDir = dir67;
            }
        }
        
        if (value12 < 1000000) { // BFS has found path here
            int dist12 = loc12.distanceSquaredTo(target);
            if (dist12 < bestScore) {
                bestScore = dist12;
                bestDir = dir12;
            }
        }
        
        if (value14 < 1000000) { // BFS has found path here
            int dist14 = loc14.distanceSquaredTo(target);
            if (dist14 < bestScore) {
                bestScore = dist14;
                bestDir = dir14;
            }
        }
        
        if (value28 < 1000000) { // BFS has found path here
            int dist28 = loc28.distanceSquaredTo(target);
            if (dist28 < bestScore) {
                bestScore = dist28;
                bestDir = dir28;
            }
        }
        
        if (value34 < 1000000) { // BFS has found path here
            int dist34 = loc34.distanceSquaredTo(target);
            if (dist34 < bestScore) {
                bestScore = dist34;
                bestDir = dir34;
            }
        }
        
        if (value46 < 1000000) { // BFS has found path here
            int dist46 = loc46.distanceSquaredTo(target);
            if (dist46 < bestScore) {
                bestScore = dist46;
                bestDir = dir46;
            }
        }
        
        if (value52 < 1000000) { // BFS has found path here
            int dist52 = loc52.distanceSquaredTo(target);
            if (dist52 < bestScore) {
                bestScore = dist52;
                bestDir = dir52;
            }
        }
        
        if (value66 < 1000000) { // BFS has found path here
            int dist66 = loc66.distanceSquaredTo(target);
            if (dist66 < bestScore) {
                bestScore = dist66;
                bestDir = dir66;
            }
        }
        
        if (value68 < 1000000) { // BFS has found path here
            int dist68 = loc68.distanceSquaredTo(target);
            if (dist68 < bestScore) {
                bestScore = dist68;
                bestDir = dir68;
            }
        }
        
        if (value11 < 1000000) { // BFS has found path here
            int dist11 = loc11.distanceSquaredTo(target);
            if (dist11 < bestScore) {
                bestScore = dist11;
                bestDir = dir11;
            }
        }
        
        if (value15 < 1000000) { // BFS has found path here
            int dist15 = loc15.distanceSquaredTo(target);
            if (dist15 < bestScore) {
                bestScore = dist15;
                bestDir = dir15;
            }
        }
        
        if (value19 < 1000000) { // BFS has found path here
            int dist19 = loc19.distanceSquaredTo(target);
            if (dist19 < bestScore) {
                bestScore = dist19;
                bestDir = dir19;
            }
        }
        
        if (value25 < 1000000) { // BFS has found path here
            int dist25 = loc25.distanceSquaredTo(target);
            if (dist25 < bestScore) {
                bestScore = dist25;
                bestDir = dir25;
            }
        }
        
        if (value55 < 1000000) { // BFS has found path here
            int dist55 = loc55.distanceSquaredTo(target);
            if (dist55 < bestScore) {
                bestScore = dist55;
                bestDir = dir55;
            }
        }
        
        if (value61 < 1000000) { // BFS has found path here
            int dist61 = loc61.distanceSquaredTo(target);
            if (dist61 < bestScore) {
                bestScore = dist61;
                bestDir = dir61;
            }
        }
        
        if (value65 < 1000000) { // BFS has found path here
            int dist65 = loc65.distanceSquaredTo(target);
            if (dist65 < bestScore) {
                bestScore = dist65;
                bestDir = dir65;
            }
        }
        
        if (value69 < 1000000) { // BFS has found path here
            int dist69 = loc69.distanceSquaredTo(target);
            if (dist69 < bestScore) {
                bestScore = dist69;
                bestDir = dir69;
            }
        }
        
        if (value4 < 1000000) { // BFS has found path here
            int dist4 = loc4.distanceSquaredTo(target);
            if (dist4 < bestScore) {
                bestScore = dist4;
                bestDir = dir4;
            }
        }
        
        if (value36 < 1000000) { // BFS has found path here
            int dist36 = loc36.distanceSquaredTo(target);
            if (dist36 < bestScore) {
                bestScore = dist36;
                bestDir = dir36;
            }
        }
        
        if (value44 < 1000000) { // BFS has found path here
            int dist44 = loc44.distanceSquaredTo(target);
            if (dist44 < bestScore) {
                bestScore = dist44;
                bestDir = dir44;
            }
        }
        
        if (value76 < 1000000) { // BFS has found path here
            int dist76 = loc76.distanceSquaredTo(target);
            if (dist76 < bestScore) {
                bestScore = dist76;
                bestDir = dir76;
            }
        }
        
        if (value3 < 1000000) { // BFS has found path here
            int dist3 = loc3.distanceSquaredTo(target);
            if (dist3 < bestScore) {
                bestScore = dist3;
                bestDir = dir3;
            }
        }
        
        if (value5 < 1000000) { // BFS has found path here
            int dist5 = loc5.distanceSquaredTo(target);
            if (dist5 < bestScore) {
                bestScore = dist5;
                bestDir = dir5;
            }
        }
        
        if (value27 < 1000000) { // BFS has found path here
            int dist27 = loc27.distanceSquaredTo(target);
            if (dist27 < bestScore) {
                bestScore = dist27;
                bestDir = dir27;
            }
        }
        
        if (value35 < 1000000) { // BFS has found path here
            int dist35 = loc35.distanceSquaredTo(target);
            if (dist35 < bestScore) {
                bestScore = dist35;
                bestDir = dir35;
            }
        }
        
        if (value45 < 1000000) { // BFS has found path here
            int dist45 = loc45.distanceSquaredTo(target);
            if (dist45 < bestScore) {
                bestScore = dist45;
                bestDir = dir45;
            }
        }
        
        if (value53 < 1000000) { // BFS has found path here
            int dist53 = loc53.distanceSquaredTo(target);
            if (dist53 < bestScore) {
                bestScore = dist53;
                bestDir = dir53;
            }
        }
        
        if (value75 < 1000000) { // BFS has found path here
            int dist75 = loc75.distanceSquaredTo(target);
            if (dist75 < bestScore) {
                bestScore = dist75;
                bestDir = dir75;
            }
        }
        
        if (value77 < 1000000) { // BFS has found path here
            int dist77 = loc77.distanceSquaredTo(target);
            if (dist77 < bestScore) {
                bestScore = dist77;
                bestDir = dir77;
            }
        }
        
        if (value10 < 1000000) { // BFS has found path here
            int dist10 = loc10.distanceSquaredTo(target);
            if (dist10 < bestScore) {
                bestScore = dist10;
                bestDir = dir10;
            }
        }
        
        if (value16 < 1000000) { // BFS has found path here
            int dist16 = loc16.distanceSquaredTo(target);
            if (dist16 < bestScore) {
                bestScore = dist16;
                bestDir = dir16;
            }
        }
        
        if (value64 < 1000000) { // BFS has found path here
            int dist64 = loc64.distanceSquaredTo(target);
            if (dist64 < bestScore) {
                bestScore = dist64;
                bestDir = dir64;
            }
        }
        
        if (value70 < 1000000) { // BFS has found path here
            int dist70 = loc70.distanceSquaredTo(target);
            if (dist70 < bestScore) {
                bestScore = dist70;
                bestDir = dir70;
            }
        }
        
        if (value2 < 1000000) { // BFS has found path here
            int dist2 = loc2.distanceSquaredTo(target);
            if (dist2 < bestScore) {
                bestScore = dist2;
                bestDir = dir2;
            }
        }
        
        if (value6 < 1000000) { // BFS has found path here
            int dist6 = loc6.distanceSquaredTo(target);
            if (dist6 < bestScore) {
                bestScore = dist6;
                bestDir = dir6;
            }
        }
        
        if (value18 < 1000000) { // BFS has found path here
            int dist18 = loc18.distanceSquaredTo(target);
            if (dist18 < bestScore) {
                bestScore = dist18;
                bestDir = dir18;
            }
        }
        
        if (value26 < 1000000) { // BFS has found path here
            int dist26 = loc26.distanceSquaredTo(target);
            if (dist26 < bestScore) {
                bestScore = dist26;
                bestDir = dir26;
            }
        }
        
        if (value54 < 1000000) { // BFS has found path here
            int dist54 = loc54.distanceSquaredTo(target);
            if (dist54 < bestScore) {
                bestScore = dist54;
                bestDir = dir54;
            }
        }
        
        if (value62 < 1000000) { // BFS has found path here
            int dist62 = loc62.distanceSquaredTo(target);
            if (dist62 < bestScore) {
                bestScore = dist62;
                bestDir = dir62;
            }
        }
        
        if (value74 < 1000000) { // BFS has found path here
            int dist74 = loc74.distanceSquaredTo(target);
            if (dist74 < bestScore) {
                bestScore = dist74;
                bestDir = dir74;
            }
        }
        
        if (value78 < 1000000) { // BFS has found path here
            int dist78 = loc78.distanceSquaredTo(target);
            if (dist78 < bestScore) {
                bestScore = dist78;
                bestDir = dir78;
            }
        }
        
        if(bestDir != null) rc.setIndicatorDot(rc.getLocation().add(bestDir), 255,255,0);
        return bestDir;
    }

}