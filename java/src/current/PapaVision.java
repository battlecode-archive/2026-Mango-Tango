package current;
import battlecode.common.*;

public class PapaVision extends BaseRobot {

    
    

    // Local vision, dirtCount counts the number of dirt in a 3x3 grid, and 9999 if there is a wall
    static MapLocation loc121;
    static Direction dir121;
    static MapInfo map121;
    static int value121;
    static int passability121;
    //static int isDirt121;
    static int dirtCount121;
    static MapLocation loc122;
    static Direction dir122;
    static MapInfo map122;
    static int value122;
    static int passability122;
    //static int isDirt122;
    static int dirtCount122;
    static MapLocation loc123;
    static Direction dir123;
    static MapInfo map123;
    static int value123;
    static int passability123;
    //static int isDirt123;
    static int dirtCount123;
    static MapLocation loc124;
    static Direction dir124;
    static MapInfo map124;
    static int value124;
    static int passability124;
    //static int isDirt124;
    static int dirtCount124;
    static MapLocation loc125;
    static Direction dir125;
    static MapInfo map125;
    static int value125;
    static int passability125;
    //static int isDirt125;
    static int dirtCount125;
    static MapLocation loc126;
    static Direction dir126;
    static MapInfo map126;
    static int value126;
    static int passability126;
    //static int isDirt126;
    static int dirtCount126;
    static MapLocation loc127;
    static Direction dir127;
    static MapInfo map127;
    static int value127;
    static int passability127;
    //static int isDirt127;
    static int dirtCount127;
    static MapLocation loc128;
    static Direction dir128;
    static MapInfo map128;
    static int value128;
    static int passability128;
    //static int isDirt128;
    static int dirtCount128;
    static MapLocation loc129;
    static Direction dir129;
    static MapInfo map129;
    static int value129;
    static int passability129;
    //static int isDirt129;
    static int dirtCount129;
    static MapLocation loc130;
    static Direction dir130;
    static MapInfo map130;
    static int value130;
    static int passability130;
    //static int isDirt130;
    static int dirtCount130;
    static MapLocation loc131;
    static Direction dir131;
    static MapInfo map131;
    static int value131;
    static int passability131;
    //static int isDirt131;
    static int dirtCount131;
    static MapLocation loc132;
    static Direction dir132;
    static MapInfo map132;
    static int value132;
    static int passability132;
    //static int isDirt132;
    static int dirtCount132;
    static MapLocation loc133;
    static Direction dir133;
    static MapInfo map133;
    static int value133;
    static int passability133;
    //static int isDirt133;
    static int dirtCount133;
    static MapLocation loc134;
    static Direction dir134;
    static MapInfo map134;
    static int value134;
    static int passability134;
    //static int isDirt134;
    static int dirtCount134;
    static MapLocation loc110;
    static Direction dir110;
    static MapInfo map110;
    static int value110;
    static int passability110;
    //static int isDirt110;
    static int dirtCount110;
    static MapLocation loc99;
    static Direction dir99;
    static MapInfo map99;
    static int value99;
    static int passability99;
    //static int isDirt99;
    static int dirtCount99;
    static MapLocation loc88;
    static Direction dir88;
    static MapInfo map88;
    static int value88;
    static int passability88;
    //static int isDirt88;
    static int dirtCount88;
    static MapLocation loc77;
    static Direction dir77;
    static MapInfo map77;
    static int value77;
    static int passability77;
    //static int isDirt77;
    static int dirtCount77;
    static MapLocation loc66;
    static Direction dir66;
    static MapInfo map66;
    static int value66;
    static int passability66;
    //static int isDirt66;
    static int dirtCount66;
    static MapLocation loc55;
    static Direction dir55;
    static MapInfo map55;
    static int value55;
    static int passability55;
    //static int isDirt55;
    static int dirtCount55;
    static MapLocation loc44;
    static Direction dir44;
    static MapInfo map44;
    static int value44;
    static int passability44;
    //static int isDirt44;
    static int dirtCount44;
    static MapLocation loc33;
    static Direction dir33;
    static MapInfo map33;
    static int value33;
    static int passability33;
    //static int isDirt33;
    static int dirtCount33;
    static MapLocation loc22;
    static Direction dir22;
    static MapInfo map22;
    static int value22;
    static int passability22;
    //static int isDirt22;
    static int dirtCount22;
    static MapLocation loc11;
    static Direction dir11;
    static MapInfo map11;
    static int value11;
    static int passability11;
    //static int isDirt11;
    static int dirtCount11;
    static MapLocation loc0;
    static Direction dir0;
    static MapInfo map0;
    static int value0;
    static int passability0;
    //static int isDirt0;
    static int dirtCount0;
    static MapLocation loc135;
    static Direction dir135;
    static MapInfo map135;
    static int value135;
    static int passability135;
    //static int isDirt135;
    static int dirtCount135;
    static MapLocation loc136;
    static Direction dir136;
    static MapInfo map136;
    static int value136;
    static int passability136;
    //static int isDirt136;
    static int dirtCount136;
    static MapLocation loc111;
    static Direction dir111;
    static MapInfo map111;
    static int value111;
    static int passability111;
    //static int isDirt111;
    static int dirtCount111;
    static MapLocation loc100;
    static Direction dir100;
    static MapInfo map100;
    static int value100;
    static int passability100;
    //static int isDirt100;
    static int dirtCount100;
    static MapLocation loc89;
    static Direction dir89;
    static MapInfo map89;
    static int value89;
    static int passability89;
    //static int isDirt89;
    static int dirtCount89;
    static MapLocation loc78;
    static Direction dir78;
    static MapInfo map78;
    static int value78;
    static int passability78;
    //static int isDirt78;
    static int dirtCount78;
    static MapLocation loc67;
    static Direction dir67;
    static MapInfo map67;
    static int value67;
    static int passability67;
    //static int isDirt67;
    static int dirtCount67;
    static MapLocation loc56;
    static Direction dir56;
    static MapInfo map56;
    static int value56;
    static int passability56;
    //static int isDirt56;
    static int dirtCount56;
    static MapLocation loc45;
    static Direction dir45;
    static MapInfo map45;
    static int value45;
    static int passability45;
    //static int isDirt45;
    static int dirtCount45;
    static MapLocation loc34;
    static Direction dir34;
    static MapInfo map34;
    static int value34;
    static int passability34;
    //static int isDirt34;
    static int dirtCount34;
    static MapLocation loc23;
    static Direction dir23;
    static MapInfo map23;
    static int value23;
    static int passability23;
    //static int isDirt23;
    static int dirtCount23;
    static MapLocation loc12;
    static Direction dir12;
    static MapInfo map12;
    static int value12;
    static int passability12;
    //static int isDirt12;
    static int dirtCount12;
    static MapLocation loc1;
    static Direction dir1;
    static MapInfo map1;
    static int value1;
    static int passability1;
    //static int isDirt1;
    static int dirtCount1;
    static MapLocation loc137;
    static Direction dir137;
    static MapInfo map137;
    static int value137;
    static int passability137;
    //static int isDirt137;
    static int dirtCount137;
    static MapLocation loc138;
    static Direction dir138;
    static MapInfo map138;
    static int value138;
    static int passability138;
    //static int isDirt138;
    static int dirtCount138;
    static MapLocation loc112;
    static Direction dir112;
    static MapInfo map112;
    static int value112;
    static int passability112;
    //static int isDirt112;
    static int dirtCount112;
    static MapLocation loc101;
    static Direction dir101;
    static MapInfo map101;
    static int value101;
    static int passability101;
    //static int isDirt101;
    static int dirtCount101;
    static MapLocation loc90;
    static Direction dir90;
    static MapInfo map90;
    static int value90;
    static int passability90;
    //static int isDirt90;
    static int dirtCount90;
    static MapLocation loc79;
    static Direction dir79;
    static MapInfo map79;
    static int value79;
    static int passability79;
    //static int isDirt79;
    static int dirtCount79;
    static MapLocation loc68;
    static Direction dir68;
    static MapInfo map68;
    static int value68;
    static int passability68;
    //static int isDirt68;
    static int dirtCount68;
    static MapLocation loc57;
    static Direction dir57;
    static MapInfo map57;
    static int value57;
    static int passability57;
    //static int isDirt57;
    static int dirtCount57;
    static MapLocation loc46;
    static Direction dir46;
    static MapInfo map46;
    static int value46;
    static int passability46;
    //static int isDirt46;
    static int dirtCount46;
    static MapLocation loc35;
    static Direction dir35;
    static MapInfo map35;
    static int value35;
    static int passability35;
    //static int isDirt35;
    static int dirtCount35;
    static MapLocation loc24;
    static Direction dir24;
    static MapInfo map24;
    static int value24;
    static int passability24;
    //static int isDirt24;
    static int dirtCount24;
    static MapLocation loc13;
    static Direction dir13;
    static MapInfo map13;
    static int value13;
    static int passability13;
    //static int isDirt13;
    static int dirtCount13;
    static MapLocation loc2;
    static Direction dir2;
    static MapInfo map2;
    static int value2;
    static int passability2;
    //static int isDirt2;
    static int dirtCount2;
    static MapLocation loc139;
    static Direction dir139;
    static MapInfo map139;
    static int value139;
    static int passability139;
    //static int isDirt139;
    static int dirtCount139;
    static MapLocation loc140;
    static Direction dir140;
    static MapInfo map140;
    static int value140;
    static int passability140;
    //static int isDirt140;
    static int dirtCount140;
    static MapLocation loc113;
    static Direction dir113;
    static MapInfo map113;
    static int value113;
    static int passability113;
    //static int isDirt113;
    static int dirtCount113;
    static MapLocation loc102;
    static Direction dir102;
    static MapInfo map102;
    static int value102;
    static int passability102;
    //static int isDirt102;
    static int dirtCount102;
    static MapLocation loc91;
    static Direction dir91;
    static MapInfo map91;
    static int value91;
    static int passability91;
    //static int isDirt91;
    static int dirtCount91;
    static MapLocation loc80;
    static Direction dir80;
    static MapInfo map80;
    static int value80;
    static int passability80;
    //static int isDirt80;
    static int dirtCount80;
    static MapLocation loc69;
    static Direction dir69;
    static MapInfo map69;
    static int value69;
    static int passability69;
    //static int isDirt69;
    static int dirtCount69;
    static MapLocation loc58;
    static Direction dir58;
    static MapInfo map58;
    static int value58;
    static int passability58;
    //static int isDirt58;
    static int dirtCount58;
    static MapLocation loc47;
    static Direction dir47;
    static MapInfo map47;
    static int value47;
    static int passability47;
    //static int isDirt47;
    static int dirtCount47;
    static MapLocation loc36;
    static Direction dir36;
    static MapInfo map36;
    static int value36;
    static int passability36;
    //static int isDirt36;
    static int dirtCount36;
    static MapLocation loc25;
    static Direction dir25;
    static MapInfo map25;
    static int value25;
    static int passability25;
    //static int isDirt25;
    static int dirtCount25;
    static MapLocation loc14;
    static Direction dir14;
    static MapInfo map14;
    static int value14;
    static int passability14;
    //static int isDirt14;
    static int dirtCount14;
    static MapLocation loc3;
    static Direction dir3;
    static MapInfo map3;
    static int value3;
    static int passability3;
    //static int isDirt3;
    static int dirtCount3;
    static MapLocation loc141;
    static Direction dir141;
    static MapInfo map141;
    static int value141;
    static int passability141;
    //static int isDirt141;
    static int dirtCount141;
    static MapLocation loc142;
    static Direction dir142;
    static MapInfo map142;
    static int value142;
    static int passability142;
    //static int isDirt142;
    static int dirtCount142;
    static MapLocation loc114;
    static Direction dir114;
    static MapInfo map114;
    static int value114;
    static int passability114;
    //static int isDirt114;
    static int dirtCount114;
    static MapLocation loc103;
    static Direction dir103;
    static MapInfo map103;
    static int value103;
    static int passability103;
    //static int isDirt103;
    static int dirtCount103;
    static MapLocation loc92;
    static Direction dir92;
    static MapInfo map92;
    static int value92;
    static int passability92;
    //static int isDirt92;
    static int dirtCount92;
    static MapLocation loc81;
    static Direction dir81;
    static MapInfo map81;
    static int value81;
    static int passability81;
    //static int isDirt81;
    static int dirtCount81;
    static MapLocation loc70;
    static Direction dir70;
    static MapInfo map70;
    static int value70;
    static int passability70;
    //static int isDirt70;
    static int dirtCount70;
    static MapLocation loc59;
    static Direction dir59;
    static MapInfo map59;
    static int value59;
    static int passability59;
    //static int isDirt59;
    static int dirtCount59;
    static MapLocation loc48;
    static Direction dir48;
    static MapInfo map48;
    static int value48;
    static int passability48;
    //static int isDirt48;
    static int dirtCount48;
    static MapLocation loc37;
    static Direction dir37;
    static MapInfo map37;
    static int value37;
    static int passability37;
    //static int isDirt37;
    static int dirtCount37;
    static MapLocation loc26;
    static Direction dir26;
    static MapInfo map26;
    static int value26;
    static int passability26;
    //static int isDirt26;
    static int dirtCount26;
    static MapLocation loc15;
    static Direction dir15;
    static MapInfo map15;
    static int value15;
    static int passability15;
    //static int isDirt15;
    static int dirtCount15;
    static MapLocation loc4;
    static Direction dir4;
    static MapInfo map4;
    static int value4;
    static int passability4;
    //static int isDirt4;
    static int dirtCount4;
    static MapLocation loc143;
    static Direction dir143;
    static MapInfo map143;
    static int value143;
    static int passability143;
    //static int isDirt143;
    static int dirtCount143;
    static MapLocation loc144;
    static Direction dir144;
    static MapInfo map144;
    static int value144;
    static int passability144;
    //static int isDirt144;
    static int dirtCount144;
    static MapLocation loc115;
    static Direction dir115;
    static MapInfo map115;
    static int value115;
    static int passability115;
    //static int isDirt115;
    static int dirtCount115;
    static MapLocation loc104;
    static Direction dir104;
    static MapInfo map104;
    static int value104;
    static int passability104;
    //static int isDirt104;
    static int dirtCount104;
    static MapLocation loc93;
    static Direction dir93;
    static MapInfo map93;
    static int value93;
    static int passability93;
    //static int isDirt93;
    static int dirtCount93;
    static MapLocation loc82;
    static Direction dir82;
    static MapInfo map82;
    static int value82;
    static int passability82;
    //static int isDirt82;
    static int dirtCount82;
    static MapLocation loc71;
    static Direction dir71;
    static MapInfo map71;
    static int value71;
    static int passability71;
    //static int isDirt71;
    static int dirtCount71;
    static MapLocation loc60;
    static Direction dir60;
    static MapInfo map60;
    static int value60;
    static int passability60;
    //static int isDirt60;
    static int dirtCount60;
    static MapLocation loc49;
    static Direction dir49;
    static MapInfo map49;
    static int value49;
    static int passability49;
    //static int isDirt49;
    static int dirtCount49;
    static MapLocation loc38;
    static Direction dir38;
    static MapInfo map38;
    static int value38;
    static int passability38;
    //static int isDirt38;
    static int dirtCount38;
    static MapLocation loc27;
    static Direction dir27;
    static MapInfo map27;
    static int value27;
    static int passability27;
    //static int isDirt27;
    static int dirtCount27;
    static MapLocation loc16;
    static Direction dir16;
    static MapInfo map16;
    static int value16;
    static int passability16;
    //static int isDirt16;
    static int dirtCount16;
    static MapLocation loc5;
    static Direction dir5;
    static MapInfo map5;
    static int value5;
    static int passability5;
    //static int isDirt5;
    static int dirtCount5;
    static MapLocation loc145;
    static Direction dir145;
    static MapInfo map145;
    static int value145;
    static int passability145;
    //static int isDirt145;
    static int dirtCount145;
    static MapLocation loc146;
    static Direction dir146;
    static MapInfo map146;
    static int value146;
    static int passability146;
    //static int isDirt146;
    static int dirtCount146;
    static MapLocation loc116;
    static Direction dir116;
    static MapInfo map116;
    static int value116;
    static int passability116;
    //static int isDirt116;
    static int dirtCount116;
    static MapLocation loc105;
    static Direction dir105;
    static MapInfo map105;
    static int value105;
    static int passability105;
    //static int isDirt105;
    static int dirtCount105;
    static MapLocation loc94;
    static Direction dir94;
    static MapInfo map94;
    static int value94;
    static int passability94;
    //static int isDirt94;
    static int dirtCount94;
    static MapLocation loc83;
    static Direction dir83;
    static MapInfo map83;
    static int value83;
    static int passability83;
    //static int isDirt83;
    static int dirtCount83;
    static MapLocation loc72;
    static Direction dir72;
    static MapInfo map72;
    static int value72;
    static int passability72;
    //static int isDirt72;
    static int dirtCount72;
    static MapLocation loc61;
    static Direction dir61;
    static MapInfo map61;
    static int value61;
    static int passability61;
    //static int isDirt61;
    static int dirtCount61;
    static MapLocation loc50;
    static Direction dir50;
    static MapInfo map50;
    static int value50;
    static int passability50;
    //static int isDirt50;
    static int dirtCount50;
    static MapLocation loc39;
    static Direction dir39;
    static MapInfo map39;
    static int value39;
    static int passability39;
    //static int isDirt39;
    static int dirtCount39;
    static MapLocation loc28;
    static Direction dir28;
    static MapInfo map28;
    static int value28;
    static int passability28;
    //static int isDirt28;
    static int dirtCount28;
    static MapLocation loc17;
    static Direction dir17;
    static MapInfo map17;
    static int value17;
    static int passability17;
    //static int isDirt17;
    static int dirtCount17;
    static MapLocation loc6;
    static Direction dir6;
    static MapInfo map6;
    static int value6;
    static int passability6;
    //static int isDirt6;
    static int dirtCount6;
    static MapLocation loc147;
    static Direction dir147;
    static MapInfo map147;
    static int value147;
    static int passability147;
    //static int isDirt147;
    static int dirtCount147;
    static MapLocation loc148;
    static Direction dir148;
    static MapInfo map148;
    static int value148;
    static int passability148;
    //static int isDirt148;
    static int dirtCount148;
    static MapLocation loc117;
    static Direction dir117;
    static MapInfo map117;
    static int value117;
    static int passability117;
    //static int isDirt117;
    static int dirtCount117;
    static MapLocation loc106;
    static Direction dir106;
    static MapInfo map106;
    static int value106;
    static int passability106;
    //static int isDirt106;
    static int dirtCount106;
    static MapLocation loc95;
    static Direction dir95;
    static MapInfo map95;
    static int value95;
    static int passability95;
    //static int isDirt95;
    static int dirtCount95;
    static MapLocation loc84;
    static Direction dir84;
    static MapInfo map84;
    static int value84;
    static int passability84;
    //static int isDirt84;
    static int dirtCount84;
    static MapLocation loc73;
    static Direction dir73;
    static MapInfo map73;
    static int value73;
    static int passability73;
    //static int isDirt73;
    static int dirtCount73;
    static MapLocation loc62;
    static Direction dir62;
    static MapInfo map62;
    static int value62;
    static int passability62;
    //static int isDirt62;
    static int dirtCount62;
    static MapLocation loc51;
    static Direction dir51;
    static MapInfo map51;
    static int value51;
    static int passability51;
    //static int isDirt51;
    static int dirtCount51;
    static MapLocation loc40;
    static Direction dir40;
    static MapInfo map40;
    static int value40;
    static int passability40;
    //static int isDirt40;
    static int dirtCount40;
    static MapLocation loc29;
    static Direction dir29;
    static MapInfo map29;
    static int value29;
    static int passability29;
    //static int isDirt29;
    static int dirtCount29;
    static MapLocation loc18;
    static Direction dir18;
    static MapInfo map18;
    static int value18;
    static int passability18;
    //static int isDirt18;
    static int dirtCount18;
    static MapLocation loc7;
    static Direction dir7;
    static MapInfo map7;
    static int value7;
    static int passability7;
    //static int isDirt7;
    static int dirtCount7;
    static MapLocation loc149;
    static Direction dir149;
    static MapInfo map149;
    static int value149;
    static int passability149;
    //static int isDirt149;
    static int dirtCount149;
    static MapLocation loc150;
    static Direction dir150;
    static MapInfo map150;
    static int value150;
    static int passability150;
    //static int isDirt150;
    static int dirtCount150;
    static MapLocation loc118;
    static Direction dir118;
    static MapInfo map118;
    static int value118;
    static int passability118;
    //static int isDirt118;
    static int dirtCount118;
    static MapLocation loc107;
    static Direction dir107;
    static MapInfo map107;
    static int value107;
    static int passability107;
    //static int isDirt107;
    static int dirtCount107;
    static MapLocation loc96;
    static Direction dir96;
    static MapInfo map96;
    static int value96;
    static int passability96;
    //static int isDirt96;
    static int dirtCount96;
    static MapLocation loc85;
    static Direction dir85;
    static MapInfo map85;
    static int value85;
    static int passability85;
    //static int isDirt85;
    static int dirtCount85;
    static MapLocation loc74;
    static Direction dir74;
    static MapInfo map74;
    static int value74;
    static int passability74;
    //static int isDirt74;
    static int dirtCount74;
    static MapLocation loc63;
    static Direction dir63;
    static MapInfo map63;
    static int value63;
    static int passability63;
    //static int isDirt63;
    static int dirtCount63;
    static MapLocation loc52;
    static Direction dir52;
    static MapInfo map52;
    static int value52;
    static int passability52;
    //static int isDirt52;
    static int dirtCount52;
    static MapLocation loc41;
    static Direction dir41;
    static MapInfo map41;
    static int value41;
    static int passability41;
    //static int isDirt41;
    static int dirtCount41;
    static MapLocation loc30;
    static Direction dir30;
    static MapInfo map30;
    static int value30;
    static int passability30;
    //static int isDirt30;
    static int dirtCount30;
    static MapLocation loc19;
    static Direction dir19;
    static MapInfo map19;
    static int value19;
    static int passability19;
    //static int isDirt19;
    static int dirtCount19;
    static MapLocation loc8;
    static Direction dir8;
    static MapInfo map8;
    static int value8;
    static int passability8;
    //static int isDirt8;
    static int dirtCount8;
    static MapLocation loc151;
    static Direction dir151;
    static MapInfo map151;
    static int value151;
    static int passability151;
    //static int isDirt151;
    static int dirtCount151;
    static MapLocation loc152;
    static Direction dir152;
    static MapInfo map152;
    static int value152;
    static int passability152;
    //static int isDirt152;
    static int dirtCount152;
    static MapLocation loc119;
    static Direction dir119;
    static MapInfo map119;
    static int value119;
    static int passability119;
    //static int isDirt119;
    static int dirtCount119;
    static MapLocation loc108;
    static Direction dir108;
    static MapInfo map108;
    static int value108;
    static int passability108;
    //static int isDirt108;
    static int dirtCount108;
    static MapLocation loc97;
    static Direction dir97;
    static MapInfo map97;
    static int value97;
    static int passability97;
    //static int isDirt97;
    static int dirtCount97;
    static MapLocation loc86;
    static Direction dir86;
    static MapInfo map86;
    static int value86;
    static int passability86;
    //static int isDirt86;
    static int dirtCount86;
    static MapLocation loc75;
    static Direction dir75;
    static MapInfo map75;
    static int value75;
    static int passability75;
    //static int isDirt75;
    static int dirtCount75;
    static MapLocation loc64;
    static Direction dir64;
    static MapInfo map64;
    static int value64;
    static int passability64;
    //static int isDirt64;
    static int dirtCount64;
    static MapLocation loc53;
    static Direction dir53;
    static MapInfo map53;
    static int value53;
    static int passability53;
    //static int isDirt53;
    static int dirtCount53;
    static MapLocation loc42;
    static Direction dir42;
    static MapInfo map42;
    static int value42;
    static int passability42;
    //static int isDirt42;
    static int dirtCount42;
    static MapLocation loc31;
    static Direction dir31;
    static MapInfo map31;
    static int value31;
    static int passability31;
    //static int isDirt31;
    static int dirtCount31;
    static MapLocation loc20;
    static Direction dir20;
    static MapInfo map20;
    static int value20;
    static int passability20;
    //static int isDirt20;
    static int dirtCount20;
    static MapLocation loc9;
    static Direction dir9;
    static MapInfo map9;
    static int value9;
    static int passability9;
    //static int isDirt9;
    static int dirtCount9;
    static MapLocation loc153;
    static Direction dir153;
    static MapInfo map153;
    static int value153;
    static int passability153;
    //static int isDirt153;
    static int dirtCount153;
    static MapLocation loc154;
    static Direction dir154;
    static MapInfo map154;
    static int value154;
    static int passability154;
    //static int isDirt154;
    static int dirtCount154;
    static MapLocation loc120;
    static Direction dir120;
    static MapInfo map120;
    static int value120;
    static int passability120;
    //static int isDirt120;
    static int dirtCount120;
    static MapLocation loc109;
    static Direction dir109;
    static MapInfo map109;
    static int value109;
    static int passability109;
    //static int isDirt109;
    static int dirtCount109;
    static MapLocation loc98;
    static Direction dir98;
    static MapInfo map98;
    static int value98;
    static int passability98;
    //static int isDirt98;
    static int dirtCount98;
    static MapLocation loc87;
    static Direction dir87;
    static MapInfo map87;
    static int value87;
    static int passability87;
    //static int isDirt87;
    static int dirtCount87;
    static MapLocation loc76;
    static Direction dir76;
    static MapInfo map76;
    static int value76;
    static int passability76;
    //static int isDirt76;
    static int dirtCount76;
    static MapLocation loc65;
    static Direction dir65;
    static MapInfo map65;
    static int value65;
    static int passability65;
    //static int isDirt65;
    static int dirtCount65;
    static MapLocation loc54;
    static Direction dir54;
    static MapInfo map54;
    static int value54;
    static int passability54;
    //static int isDirt54;
    static int dirtCount54;
    static MapLocation loc43;
    static Direction dir43;
    static MapInfo map43;
    static int value43;
    static int passability43;
    //static int isDirt43;
    static int dirtCount43;
    static MapLocation loc32;
    static Direction dir32;
    static MapInfo map32;
    static int value32;
    static int passability32;
    //static int isDirt32;
    static int dirtCount32;
    static MapLocation loc21;
    static Direction dir21;
    static MapInfo map21;
    static int value21;
    static int passability21;
    //static int isDirt21;
    static int dirtCount21;
    static MapLocation loc10;
    static Direction dir10;
    static MapInfo map10;
    static int value10;
    static int passability10;
    //static int isDirt10;
    static int dirtCount10;
    static MapLocation loc155;
    static Direction dir155;
    static MapInfo map155;
    static int value155;
    static int passability155;
    //static int isDirt155;
    static int dirtCount155;
    static MapLocation loc156;
    static Direction dir156;
    static MapInfo map156;
    static int value156;
    static int passability156;
    //static int isDirt156;
    static int dirtCount156;
    static MapLocation loc157;
    static Direction dir157;
    static MapInfo map157;
    static int value157;
    static int passability157;
    //static int isDirt157;
    static int dirtCount157;
    static MapLocation loc158;
    static Direction dir158;
    static MapInfo map158;
    static int value158;
    static int passability158;
    //static int isDirt158;
    static int dirtCount158;
    static MapLocation loc159;
    static Direction dir159;
    static MapInfo map159;
    static int value159;
    static int passability159;
    //static int isDirt159;
    static int dirtCount159;
    static MapLocation loc160;
    static Direction dir160;
    static MapInfo map160;
    static int value160;
    static int passability160;
    //static int isDirt160;
    static int dirtCount160;
    static MapLocation loc161;
    static Direction dir161;
    static MapInfo map161;
    static int value161;
    static int passability161;
    //static int isDirt161;
    static int dirtCount161;
    static MapLocation loc162;
    static Direction dir162;
    static MapInfo map162;
    static int value162;
    static int passability162;
    //static int isDirt162;
    static int dirtCount162;
    static MapLocation loc163;
    static Direction dir163;
    static MapInfo map163;
    static int value163;
    static int passability163;
    //static int isDirt163;
    static int dirtCount163;
    static MapLocation loc164;
    static Direction dir164;
    static MapInfo map164;
    static int value164;
    static int passability164;
    //static int isDirt164;
    static int dirtCount164;
    static MapLocation loc165;
    static Direction dir165;
    static MapInfo map165;
    static int value165;
    static int passability165;
    //static int isDirt165;
    static int dirtCount165;
    static MapLocation loc166;
    static Direction dir166;
    static MapInfo map166;
    static int value166;
    static int passability166;
    //static int isDirt166;
    static int dirtCount166;
    static MapLocation loc167;
    static Direction dir167;
    static MapInfo map167;
    static int value167;
    static int passability167;
    //static int isDirt167;
    static int dirtCount167;
    static MapLocation loc168;
    static Direction dir168;
    static MapInfo map168;
    static int value168;
    static int passability168;
    //static int isDirt168;
    static int dirtCount168;
    


    public static final char SEEN_BIT = 1;
    public static final char WALL_BIT = 1 << 1;

    // String allocation is 1 byte
    // 0 if unseen
    // 1 no wall
    // 2 wall
    public static char[] vals = Constants.STRING_LEN_4200.toCharArray();
    
    public static void updateVision() throws GameActionException {
        // Update robot location
        loc60 = rc.getLocation();
        map60 = rc.senseMapInfo(loc60);

        // Read local vision
        

        
            
        //value60 = 0;
        //dir60 = null;
        loc60 = loc60.translate(0, 0);


        int locID60 = loc60.x * 64 + loc60.y + 1;

        if (rc.onTheMap(loc60)) {map60 = rc.senseMapInfo(loc60);
            if (map60.isWall()) {
                passability60 = 1000000;
                
                //isDirt60 = 0;
            } else {
                
                if (map60.isDirt()) {
                    
                    passability60 = 1;
                    
                } else {
                    
                    passability60 = 0;
                    
                    
                }
            }
        } else {
            //map60 = null;
            passability60 = 1000000;
        }
        
            
            
        //value49 = 0;
        //dir49 = null;
        loc49 = loc60.translate(0, 1);


        int locID49 = loc49.x * 64 + loc49.y + 1;

        if (rc.onTheMap(loc49)) {map49 = rc.senseMapInfo(loc49);
            if (map49.isWall()) {
                passability49 = 1000000;
                
                //isDirt49 = 0;
            } else {
                
                if (map49.isDirt()) {
                    
                    passability49 = 1;
                    
                } else {
                    
                    passability49 = 0;
                    
                    
                }
            }
        } else {
            //map49 = null;
            passability49 = 1000000;
        }
        
            
            
        //value59 = 0;
        //dir59 = null;
        loc59 = loc60.translate(-1, 0);


        int locID59 = loc59.x * 64 + loc59.y + 1;

        if (rc.onTheMap(loc59)) {map59 = rc.senseMapInfo(loc59);
            if (map59.isWall()) {
                passability59 = 1000000;
                
                //isDirt59 = 0;
            } else {
                
                if (map59.isDirt()) {
                    
                    passability59 = 1;
                    
                } else {
                    
                    passability59 = 0;
                    
                    
                }
            }
        } else {
            //map59 = null;
            passability59 = 1000000;
        }
        
            
            
        //value61 = 0;
        //dir61 = null;
        loc61 = loc60.translate(1, 0);


        int locID61 = loc61.x * 64 + loc61.y + 1;

        if (rc.onTheMap(loc61)) {map61 = rc.senseMapInfo(loc61);
            if (map61.isWall()) {
                passability61 = 1000000;
                
                //isDirt61 = 0;
            } else {
                
                if (map61.isDirt()) {
                    
                    passability61 = 1;
                    
                } else {
                    
                    passability61 = 0;
                    
                    
                }
            }
        } else {
            //map61 = null;
            passability61 = 1000000;
        }
        
            
            
        //value71 = 0;
        //dir71 = null;
        loc71 = loc60.translate(0, -1);


        int locID71 = loc71.x * 64 + loc71.y + 1;

        if (rc.onTheMap(loc71)) {map71 = rc.senseMapInfo(loc71);
            if (map71.isWall()) {
                passability71 = 1000000;
                
                //isDirt71 = 0;
            } else {
                
                if (map71.isDirt()) {
                    
                    passability71 = 1;
                    
                } else {
                    
                    passability71 = 0;
                    
                    
                }
            }
        } else {
            //map71 = null;
            passability71 = 1000000;
        }
        
            
            
        //value48 = 0;
        //dir48 = null;
        loc48 = loc60.translate(-1, 1);


        int locID48 = loc48.x * 64 + loc48.y + 1;

        if (rc.onTheMap(loc48)) {map48 = rc.senseMapInfo(loc48);
            if (map48.isWall()) {
                passability48 = 1000000;
                
                //isDirt48 = 0;
            } else {
                
                if (map48.isDirt()) {
                    
                    passability48 = 1;
                    
                } else {
                    
                    passability48 = 0;
                    
                    
                }
            }
        } else {
            //map48 = null;
            passability48 = 1000000;
        }
        
            
            
        //value50 = 0;
        //dir50 = null;
        loc50 = loc60.translate(1, 1);


        int locID50 = loc50.x * 64 + loc50.y + 1;

        if (rc.onTheMap(loc50)) {map50 = rc.senseMapInfo(loc50);
            if (map50.isWall()) {
                passability50 = 1000000;
                
                //isDirt50 = 0;
            } else {
                
                if (map50.isDirt()) {
                    
                    passability50 = 1;
                    
                } else {
                    
                    passability50 = 0;
                    
                    
                }
            }
        } else {
            //map50 = null;
            passability50 = 1000000;
        }
        
            
            
        //value70 = 0;
        //dir70 = null;
        loc70 = loc60.translate(-1, -1);


        int locID70 = loc70.x * 64 + loc70.y + 1;

        if (rc.onTheMap(loc70)) {map70 = rc.senseMapInfo(loc70);
            if (map70.isWall()) {
                passability70 = 1000000;
                
                //isDirt70 = 0;
            } else {
                
                if (map70.isDirt()) {
                    
                    passability70 = 1;
                    
                } else {
                    
                    passability70 = 0;
                    
                    
                }
            }
        } else {
            //map70 = null;
            passability70 = 1000000;
        }
        
            
            
        //value72 = 0;
        //dir72 = null;
        loc72 = loc60.translate(1, -1);


        int locID72 = loc72.x * 64 + loc72.y + 1;

        if (rc.onTheMap(loc72)) {map72 = rc.senseMapInfo(loc72);
            if (map72.isWall()) {
                passability72 = 1000000;
                
                //isDirt72 = 0;
            } else {
                
                if (map72.isDirt()) {
                    
                    passability72 = 1;
                    
                } else {
                    
                    passability72 = 0;
                    
                    
                }
            }
        } else {
            //map72 = null;
            passability72 = 1000000;
        }
        
            
            
        //value38 = 0;
        //dir38 = null;
        loc38 = loc60.translate(0, 2);


        int locID38 = loc38.x * 64 + loc38.y + 1;

        if (rc.onTheMap(loc38)) {map38 = rc.senseMapInfo(loc38);
            if (map38.isWall()) {
                passability38 = 1000000;
                
                //isDirt38 = 0;
            } else {
                
                if (map38.isDirt()) {
                    
                    passability38 = 1;
                    
                } else {
                    
                    passability38 = 0;
                    
                    
                }
            }
        } else {
            //map38 = null;
            passability38 = 1000000;
        }
        
            
            
        //value58 = 0;
        //dir58 = null;
        loc58 = loc60.translate(-2, 0);


        int locID58 = loc58.x * 64 + loc58.y + 1;

        if (rc.onTheMap(loc58)) {map58 = rc.senseMapInfo(loc58);
            if (map58.isWall()) {
                passability58 = 1000000;
                
                //isDirt58 = 0;
            } else {
                
                if (map58.isDirt()) {
                    
                    passability58 = 1;
                    
                } else {
                    
                    passability58 = 0;
                    
                    
                }
            }
        } else {
            //map58 = null;
            passability58 = 1000000;
        }
        
            
            
        //value62 = 0;
        //dir62 = null;
        loc62 = loc60.translate(2, 0);


        int locID62 = loc62.x * 64 + loc62.y + 1;

        if (rc.onTheMap(loc62)) {map62 = rc.senseMapInfo(loc62);
            if (map62.isWall()) {
                passability62 = 1000000;
                
                //isDirt62 = 0;
            } else {
                
                if (map62.isDirt()) {
                    
                    passability62 = 1;
                    
                } else {
                    
                    passability62 = 0;
                    
                    
                }
            }
        } else {
            //map62 = null;
            passability62 = 1000000;
        }
        
            
            
        //value82 = 0;
        //dir82 = null;
        loc82 = loc60.translate(0, -2);


        int locID82 = loc82.x * 64 + loc82.y + 1;

        if (rc.onTheMap(loc82)) {map82 = rc.senseMapInfo(loc82);
            if (map82.isWall()) {
                passability82 = 1000000;
                
                //isDirt82 = 0;
            } else {
                
                if (map82.isDirt()) {
                    
                    passability82 = 1;
                    
                } else {
                    
                    passability82 = 0;
                    
                    
                }
            }
        } else {
            //map82 = null;
            passability82 = 1000000;
        }
        
            
            
        //value37 = 0;
        //dir37 = null;
        loc37 = loc60.translate(-1, 2);


        int locID37 = loc37.x * 64 + loc37.y + 1;

        if (rc.onTheMap(loc37)) {map37 = rc.senseMapInfo(loc37);
            if (map37.isWall()) {
                passability37 = 1000000;
                
                //isDirt37 = 0;
            } else {
                
                if (map37.isDirt()) {
                    
                    passability37 = 1;
                    
                } else {
                    
                    passability37 = 0;
                    
                    
                }
            }
        } else {
            //map37 = null;
            passability37 = 1000000;
        }
        
            
            
        //value39 = 0;
        //dir39 = null;
        loc39 = loc60.translate(1, 2);


        int locID39 = loc39.x * 64 + loc39.y + 1;

        if (rc.onTheMap(loc39)) {map39 = rc.senseMapInfo(loc39);
            if (map39.isWall()) {
                passability39 = 1000000;
                
                //isDirt39 = 0;
            } else {
                
                if (map39.isDirt()) {
                    
                    passability39 = 1;
                    
                } else {
                    
                    passability39 = 0;
                    
                    
                }
            }
        } else {
            //map39 = null;
            passability39 = 1000000;
        }
        
            
            
        //value47 = 0;
        //dir47 = null;
        loc47 = loc60.translate(-2, 1);


        int locID47 = loc47.x * 64 + loc47.y + 1;

        if (rc.onTheMap(loc47)) {map47 = rc.senseMapInfo(loc47);
            if (map47.isWall()) {
                passability47 = 1000000;
                
                //isDirt47 = 0;
            } else {
                
                if (map47.isDirt()) {
                    
                    passability47 = 1;
                    
                } else {
                    
                    passability47 = 0;
                    
                    
                }
            }
        } else {
            //map47 = null;
            passability47 = 1000000;
        }
        
            
            
        //value51 = 0;
        //dir51 = null;
        loc51 = loc60.translate(2, 1);


        int locID51 = loc51.x * 64 + loc51.y + 1;

        if (rc.onTheMap(loc51)) {map51 = rc.senseMapInfo(loc51);
            if (map51.isWall()) {
                passability51 = 1000000;
                
                //isDirt51 = 0;
            } else {
                
                if (map51.isDirt()) {
                    
                    passability51 = 1;
                    
                } else {
                    
                    passability51 = 0;
                    
                    
                }
            }
        } else {
            //map51 = null;
            passability51 = 1000000;
        }
        
            
            
        //value69 = 0;
        //dir69 = null;
        loc69 = loc60.translate(-2, -1);


        int locID69 = loc69.x * 64 + loc69.y + 1;

        if (rc.onTheMap(loc69)) {map69 = rc.senseMapInfo(loc69);
            if (map69.isWall()) {
                passability69 = 1000000;
                
                //isDirt69 = 0;
            } else {
                
                if (map69.isDirt()) {
                    
                    passability69 = 1;
                    
                } else {
                    
                    passability69 = 0;
                    
                    
                }
            }
        } else {
            //map69 = null;
            passability69 = 1000000;
        }
        
            
            
        //value73 = 0;
        //dir73 = null;
        loc73 = loc60.translate(2, -1);


        int locID73 = loc73.x * 64 + loc73.y + 1;

        if (rc.onTheMap(loc73)) {map73 = rc.senseMapInfo(loc73);
            if (map73.isWall()) {
                passability73 = 1000000;
                
                //isDirt73 = 0;
            } else {
                
                if (map73.isDirt()) {
                    
                    passability73 = 1;
                    
                } else {
                    
                    passability73 = 0;
                    
                    
                }
            }
        } else {
            //map73 = null;
            passability73 = 1000000;
        }
        
            
            
        //value81 = 0;
        //dir81 = null;
        loc81 = loc60.translate(-1, -2);


        int locID81 = loc81.x * 64 + loc81.y + 1;

        if (rc.onTheMap(loc81)) {map81 = rc.senseMapInfo(loc81);
            if (map81.isWall()) {
                passability81 = 1000000;
                
                //isDirt81 = 0;
            } else {
                
                if (map81.isDirt()) {
                    
                    passability81 = 1;
                    
                } else {
                    
                    passability81 = 0;
                    
                    
                }
            }
        } else {
            //map81 = null;
            passability81 = 1000000;
        }
        
            
            
        //value83 = 0;
        //dir83 = null;
        loc83 = loc60.translate(1, -2);


        int locID83 = loc83.x * 64 + loc83.y + 1;

        if (rc.onTheMap(loc83)) {map83 = rc.senseMapInfo(loc83);
            if (map83.isWall()) {
                passability83 = 1000000;
                
                //isDirt83 = 0;
            } else {
                
                if (map83.isDirt()) {
                    
                    passability83 = 1;
                    
                } else {
                    
                    passability83 = 0;
                    
                    
                }
            }
        } else {
            //map83 = null;
            passability83 = 1000000;
        }
        
            
            
        //value36 = 0;
        //dir36 = null;
        loc36 = loc60.translate(-2, 2);


        int locID36 = loc36.x * 64 + loc36.y + 1;

        if (rc.onTheMap(loc36)) {map36 = rc.senseMapInfo(loc36);
            if (map36.isWall()) {
                passability36 = 1000000;
                
                //isDirt36 = 0;
            } else {
                
                if (map36.isDirt()) {
                    
                    passability36 = 1;
                    
                } else {
                    
                    passability36 = 0;
                    
                    
                }
            }
        } else {
            //map36 = null;
            passability36 = 1000000;
        }
        
            
            
        //value40 = 0;
        //dir40 = null;
        loc40 = loc60.translate(2, 2);


        int locID40 = loc40.x * 64 + loc40.y + 1;

        if (rc.onTheMap(loc40)) {map40 = rc.senseMapInfo(loc40);
            if (map40.isWall()) {
                passability40 = 1000000;
                
                //isDirt40 = 0;
            } else {
                
                if (map40.isDirt()) {
                    
                    passability40 = 1;
                    
                } else {
                    
                    passability40 = 0;
                    
                    
                }
            }
        } else {
            //map40 = null;
            passability40 = 1000000;
        }
        
            
            
        //value80 = 0;
        //dir80 = null;
        loc80 = loc60.translate(-2, -2);


        int locID80 = loc80.x * 64 + loc80.y + 1;

        if (rc.onTheMap(loc80)) {map80 = rc.senseMapInfo(loc80);
            if (map80.isWall()) {
                passability80 = 1000000;
                
                //isDirt80 = 0;
            } else {
                
                if (map80.isDirt()) {
                    
                    passability80 = 1;
                    
                } else {
                    
                    passability80 = 0;
                    
                    
                }
            }
        } else {
            //map80 = null;
            passability80 = 1000000;
        }
        
            
            
        //value84 = 0;
        //dir84 = null;
        loc84 = loc60.translate(2, -2);


        int locID84 = loc84.x * 64 + loc84.y + 1;

        if (rc.onTheMap(loc84)) {map84 = rc.senseMapInfo(loc84);
            if (map84.isWall()) {
                passability84 = 1000000;
                
                //isDirt84 = 0;
            } else {
                
                if (map84.isDirt()) {
                    
                    passability84 = 1;
                    
                } else {
                    
                    passability84 = 0;
                    
                    
                }
            }
        } else {
            //map84 = null;
            passability84 = 1000000;
        }
        
            
            
        //value27 = 0;
        //dir27 = null;
        loc27 = loc60.translate(0, 3);


        int locID27 = loc27.x * 64 + loc27.y + 1;

        if (rc.onTheMap(loc27)) {map27 = rc.senseMapInfo(loc27);
            if (map27.isWall()) {
                passability27 = 1000000;
                
                //isDirt27 = 0;
            } else {
                
                if (map27.isDirt()) {
                    
                    passability27 = 1;
                    
                } else {
                    
                    passability27 = 0;
                    
                    
                }
            }
        } else {
            //map27 = null;
            passability27 = 1000000;
        }
        
            
            
        //value57 = 0;
        //dir57 = null;
        loc57 = loc60.translate(-3, 0);


        int locID57 = loc57.x * 64 + loc57.y + 1;

        if (rc.onTheMap(loc57)) {map57 = rc.senseMapInfo(loc57);
            if (map57.isWall()) {
                passability57 = 1000000;
                
                //isDirt57 = 0;
            } else {
                
                if (map57.isDirt()) {
                    
                    passability57 = 1;
                    
                } else {
                    
                    passability57 = 0;
                    
                    
                }
            }
        } else {
            //map57 = null;
            passability57 = 1000000;
        }
        
            
            
        //value63 = 0;
        //dir63 = null;
        loc63 = loc60.translate(3, 0);


        int locID63 = loc63.x * 64 + loc63.y + 1;

        if (rc.onTheMap(loc63)) {map63 = rc.senseMapInfo(loc63);
            if (map63.isWall()) {
                passability63 = 1000000;
                
                //isDirt63 = 0;
            } else {
                
                if (map63.isDirt()) {
                    
                    passability63 = 1;
                    
                } else {
                    
                    passability63 = 0;
                    
                    
                }
            }
        } else {
            //map63 = null;
            passability63 = 1000000;
        }
        
            
            
        //value93 = 0;
        //dir93 = null;
        loc93 = loc60.translate(0, -3);


        int locID93 = loc93.x * 64 + loc93.y + 1;

        if (rc.onTheMap(loc93)) {map93 = rc.senseMapInfo(loc93);
            if (map93.isWall()) {
                passability93 = 1000000;
                
                //isDirt93 = 0;
            } else {
                
                if (map93.isDirt()) {
                    
                    passability93 = 1;
                    
                } else {
                    
                    passability93 = 0;
                    
                    
                }
            }
        } else {
            //map93 = null;
            passability93 = 1000000;
        }
        
            
            
        //value26 = 0;
        //dir26 = null;
        loc26 = loc60.translate(-1, 3);


        int locID26 = loc26.x * 64 + loc26.y + 1;

        if (rc.onTheMap(loc26)) {map26 = rc.senseMapInfo(loc26);
            if (map26.isWall()) {
                passability26 = 1000000;
                
                //isDirt26 = 0;
            } else {
                
                if (map26.isDirt()) {
                    
                    passability26 = 1;
                    
                } else {
                    
                    passability26 = 0;
                    
                    
                }
            }
        } else {
            //map26 = null;
            passability26 = 1000000;
        }
        
            
            
        //value28 = 0;
        //dir28 = null;
        loc28 = loc60.translate(1, 3);


        int locID28 = loc28.x * 64 + loc28.y + 1;

        if (rc.onTheMap(loc28)) {map28 = rc.senseMapInfo(loc28);
            if (map28.isWall()) {
                passability28 = 1000000;
                
                //isDirt28 = 0;
            } else {
                
                if (map28.isDirt()) {
                    
                    passability28 = 1;
                    
                } else {
                    
                    passability28 = 0;
                    
                    
                }
            }
        } else {
            //map28 = null;
            passability28 = 1000000;
        }
        
            
            
        //value46 = 0;
        //dir46 = null;
        loc46 = loc60.translate(-3, 1);


        int locID46 = loc46.x * 64 + loc46.y + 1;

        if (rc.onTheMap(loc46)) {map46 = rc.senseMapInfo(loc46);
            if (map46.isWall()) {
                passability46 = 1000000;
                
                //isDirt46 = 0;
            } else {
                
                if (map46.isDirt()) {
                    
                    passability46 = 1;
                    
                } else {
                    
                    passability46 = 0;
                    
                    
                }
            }
        } else {
            //map46 = null;
            passability46 = 1000000;
        }
        
            
            
        //value52 = 0;
        //dir52 = null;
        loc52 = loc60.translate(3, 1);


        int locID52 = loc52.x * 64 + loc52.y + 1;

        if (rc.onTheMap(loc52)) {map52 = rc.senseMapInfo(loc52);
            if (map52.isWall()) {
                passability52 = 1000000;
                
                //isDirt52 = 0;
            } else {
                
                if (map52.isDirt()) {
                    
                    passability52 = 1;
                    
                } else {
                    
                    passability52 = 0;
                    
                    
                }
            }
        } else {
            //map52 = null;
            passability52 = 1000000;
        }
        
            
            
        //value68 = 0;
        //dir68 = null;
        loc68 = loc60.translate(-3, -1);


        int locID68 = loc68.x * 64 + loc68.y + 1;

        if (rc.onTheMap(loc68)) {map68 = rc.senseMapInfo(loc68);
            if (map68.isWall()) {
                passability68 = 1000000;
                
                //isDirt68 = 0;
            } else {
                
                if (map68.isDirt()) {
                    
                    passability68 = 1;
                    
                } else {
                    
                    passability68 = 0;
                    
                    
                }
            }
        } else {
            //map68 = null;
            passability68 = 1000000;
        }
        
            
            
        //value74 = 0;
        //dir74 = null;
        loc74 = loc60.translate(3, -1);


        int locID74 = loc74.x * 64 + loc74.y + 1;

        if (rc.onTheMap(loc74)) {map74 = rc.senseMapInfo(loc74);
            if (map74.isWall()) {
                passability74 = 1000000;
                
                //isDirt74 = 0;
            } else {
                
                if (map74.isDirt()) {
                    
                    passability74 = 1;
                    
                } else {
                    
                    passability74 = 0;
                    
                    
                }
            }
        } else {
            //map74 = null;
            passability74 = 1000000;
        }
        
            
            
        //value92 = 0;
        //dir92 = null;
        loc92 = loc60.translate(-1, -3);


        int locID92 = loc92.x * 64 + loc92.y + 1;

        if (rc.onTheMap(loc92)) {map92 = rc.senseMapInfo(loc92);
            if (map92.isWall()) {
                passability92 = 1000000;
                
                //isDirt92 = 0;
            } else {
                
                if (map92.isDirt()) {
                    
                    passability92 = 1;
                    
                } else {
                    
                    passability92 = 0;
                    
                    
                }
            }
        } else {
            //map92 = null;
            passability92 = 1000000;
        }
        
            
            
        //value94 = 0;
        //dir94 = null;
        loc94 = loc60.translate(1, -3);


        int locID94 = loc94.x * 64 + loc94.y + 1;

        if (rc.onTheMap(loc94)) {map94 = rc.senseMapInfo(loc94);
            if (map94.isWall()) {
                passability94 = 1000000;
                
                //isDirt94 = 0;
            } else {
                
                if (map94.isDirt()) {
                    
                    passability94 = 1;
                    
                } else {
                    
                    passability94 = 0;
                    
                    
                }
            }
        } else {
            //map94 = null;
            passability94 = 1000000;
        }
        
            
            
        //value25 = 0;
        //dir25 = null;
        loc25 = loc60.translate(-2, 3);


        int locID25 = loc25.x * 64 + loc25.y + 1;

        if (rc.onTheMap(loc25)) {map25 = rc.senseMapInfo(loc25);
            if (map25.isWall()) {
                passability25 = 1000000;
                
                //isDirt25 = 0;
            } else {
                
                if (map25.isDirt()) {
                    
                    passability25 = 1;
                    
                } else {
                    
                    passability25 = 0;
                    
                    
                }
            }
        } else {
            //map25 = null;
            passability25 = 1000000;
        }
        
            
            
        //value29 = 0;
        //dir29 = null;
        loc29 = loc60.translate(2, 3);


        int locID29 = loc29.x * 64 + loc29.y + 1;

        if (rc.onTheMap(loc29)) {map29 = rc.senseMapInfo(loc29);
            if (map29.isWall()) {
                passability29 = 1000000;
                
                //isDirt29 = 0;
            } else {
                
                if (map29.isDirt()) {
                    
                    passability29 = 1;
                    
                } else {
                    
                    passability29 = 0;
                    
                    
                }
            }
        } else {
            //map29 = null;
            passability29 = 1000000;
        }
        
            
            
        //value35 = 0;
        //dir35 = null;
        loc35 = loc60.translate(-3, 2);


        int locID35 = loc35.x * 64 + loc35.y + 1;

        if (rc.onTheMap(loc35)) {map35 = rc.senseMapInfo(loc35);
            if (map35.isWall()) {
                passability35 = 1000000;
                
                //isDirt35 = 0;
            } else {
                
                if (map35.isDirt()) {
                    
                    passability35 = 1;
                    
                } else {
                    
                    passability35 = 0;
                    
                    
                }
            }
        } else {
            //map35 = null;
            passability35 = 1000000;
        }
        
            
            
        //value41 = 0;
        //dir41 = null;
        loc41 = loc60.translate(3, 2);


        int locID41 = loc41.x * 64 + loc41.y + 1;

        if (rc.onTheMap(loc41)) {map41 = rc.senseMapInfo(loc41);
            if (map41.isWall()) {
                passability41 = 1000000;
                
                //isDirt41 = 0;
            } else {
                
                if (map41.isDirt()) {
                    
                    passability41 = 1;
                    
                } else {
                    
                    passability41 = 0;
                    
                    
                }
            }
        } else {
            //map41 = null;
            passability41 = 1000000;
        }
        
            
            
        //value79 = 0;
        //dir79 = null;
        loc79 = loc60.translate(-3, -2);


        int locID79 = loc79.x * 64 + loc79.y + 1;

        if (rc.onTheMap(loc79)) {map79 = rc.senseMapInfo(loc79);
            if (map79.isWall()) {
                passability79 = 1000000;
                
                //isDirt79 = 0;
            } else {
                
                if (map79.isDirt()) {
                    
                    passability79 = 1;
                    
                } else {
                    
                    passability79 = 0;
                    
                    
                }
            }
        } else {
            //map79 = null;
            passability79 = 1000000;
        }
        
            
            
        //value85 = 0;
        //dir85 = null;
        loc85 = loc60.translate(3, -2);


        int locID85 = loc85.x * 64 + loc85.y + 1;

        if (rc.onTheMap(loc85)) {map85 = rc.senseMapInfo(loc85);
            if (map85.isWall()) {
                passability85 = 1000000;
                
                //isDirt85 = 0;
            } else {
                
                if (map85.isDirt()) {
                    
                    passability85 = 1;
                    
                } else {
                    
                    passability85 = 0;
                    
                    
                }
            }
        } else {
            //map85 = null;
            passability85 = 1000000;
        }
        
            
            
        //value91 = 0;
        //dir91 = null;
        loc91 = loc60.translate(-2, -3);


        int locID91 = loc91.x * 64 + loc91.y + 1;

        if (rc.onTheMap(loc91)) {map91 = rc.senseMapInfo(loc91);
            if (map91.isWall()) {
                passability91 = 1000000;
                
                //isDirt91 = 0;
            } else {
                
                if (map91.isDirt()) {
                    
                    passability91 = 1;
                    
                } else {
                    
                    passability91 = 0;
                    
                    
                }
            }
        } else {
            //map91 = null;
            passability91 = 1000000;
        }
        
            
            
        //value95 = 0;
        //dir95 = null;
        loc95 = loc60.translate(2, -3);


        int locID95 = loc95.x * 64 + loc95.y + 1;

        if (rc.onTheMap(loc95)) {map95 = rc.senseMapInfo(loc95);
            if (map95.isWall()) {
                passability95 = 1000000;
                
                //isDirt95 = 0;
            } else {
                
                if (map95.isDirt()) {
                    
                    passability95 = 1;
                    
                } else {
                    
                    passability95 = 0;
                    
                    
                }
            }
        } else {
            //map95 = null;
            passability95 = 1000000;
        }
        
            
            
        //value16 = 0;
        //dir16 = null;
        loc16 = loc60.translate(0, 4);


        int locID16 = loc16.x * 64 + loc16.y + 1;

        if (rc.onTheMap(loc16)) {map16 = rc.senseMapInfo(loc16);
            if (map16.isWall()) {
                passability16 = 1000000;
                
                //isDirt16 = 0;
            } else {
                
                if (map16.isDirt()) {
                    
                    passability16 = 1;
                    
                } else {
                    
                    passability16 = 0;
                    
                    
                }
            }
        } else {
            //map16 = null;
            passability16 = 1000000;
        }
        
            
            
        //value56 = 0;
        //dir56 = null;
        loc56 = loc60.translate(-4, 0);


        int locID56 = loc56.x * 64 + loc56.y + 1;

        if (rc.onTheMap(loc56)) {map56 = rc.senseMapInfo(loc56);
            if (map56.isWall()) {
                passability56 = 1000000;
                
                //isDirt56 = 0;
            } else {
                
                if (map56.isDirt()) {
                    
                    passability56 = 1;
                    
                } else {
                    
                    passability56 = 0;
                    
                    
                }
            }
        } else {
            //map56 = null;
            passability56 = 1000000;
        }
        
            
            
        //value64 = 0;
        //dir64 = null;
        loc64 = loc60.translate(4, 0);


        int locID64 = loc64.x * 64 + loc64.y + 1;

        if (rc.onTheMap(loc64)) {map64 = rc.senseMapInfo(loc64);
            if (map64.isWall()) {
                passability64 = 1000000;
                
                //isDirt64 = 0;
            } else {
                
                if (map64.isDirt()) {
                    
                    passability64 = 1;
                    
                } else {
                    
                    passability64 = 0;
                    
                    
                }
            }
        } else {
            //map64 = null;
            passability64 = 1000000;
        }
        
            
            
        //value104 = 0;
        //dir104 = null;
        loc104 = loc60.translate(0, -4);


        int locID104 = loc104.x * 64 + loc104.y + 1;

        if (rc.onTheMap(loc104)) {map104 = rc.senseMapInfo(loc104);
            if (map104.isWall()) {
                passability104 = 1000000;
                
                //isDirt104 = 0;
            } else {
                
                if (map104.isDirt()) {
                    
                    passability104 = 1;
                    
                } else {
                    
                    passability104 = 0;
                    
                    
                }
            }
        } else {
            //map104 = null;
            passability104 = 1000000;
        }
        
            
            
        //value15 = 0;
        //dir15 = null;
        loc15 = loc60.translate(-1, 4);


        int locID15 = loc15.x * 64 + loc15.y + 1;

        if (rc.onTheMap(loc15)) {map15 = rc.senseMapInfo(loc15);
            if (map15.isWall()) {
                passability15 = 1000000;
                
                //isDirt15 = 0;
            } else {
                
                if (map15.isDirt()) {
                    
                    passability15 = 1;
                    
                } else {
                    
                    passability15 = 0;
                    
                    
                }
            }
        } else {
            //map15 = null;
            passability15 = 1000000;
        }
        
            
            
        //value17 = 0;
        //dir17 = null;
        loc17 = loc60.translate(1, 4);


        int locID17 = loc17.x * 64 + loc17.y + 1;

        if (rc.onTheMap(loc17)) {map17 = rc.senseMapInfo(loc17);
            if (map17.isWall()) {
                passability17 = 1000000;
                
                //isDirt17 = 0;
            } else {
                
                if (map17.isDirt()) {
                    
                    passability17 = 1;
                    
                } else {
                    
                    passability17 = 0;
                    
                    
                }
            }
        } else {
            //map17 = null;
            passability17 = 1000000;
        }
        
            
            
        //value45 = 0;
        //dir45 = null;
        loc45 = loc60.translate(-4, 1);


        int locID45 = loc45.x * 64 + loc45.y + 1;

        if (rc.onTheMap(loc45)) {map45 = rc.senseMapInfo(loc45);
            if (map45.isWall()) {
                passability45 = 1000000;
                
                //isDirt45 = 0;
            } else {
                
                if (map45.isDirt()) {
                    
                    passability45 = 1;
                    
                } else {
                    
                    passability45 = 0;
                    
                    
                }
            }
        } else {
            //map45 = null;
            passability45 = 1000000;
        }
        
            
            
        //value53 = 0;
        //dir53 = null;
        loc53 = loc60.translate(4, 1);


        int locID53 = loc53.x * 64 + loc53.y + 1;

        if (rc.onTheMap(loc53)) {map53 = rc.senseMapInfo(loc53);
            if (map53.isWall()) {
                passability53 = 1000000;
                
                //isDirt53 = 0;
            } else {
                
                if (map53.isDirt()) {
                    
                    passability53 = 1;
                    
                } else {
                    
                    passability53 = 0;
                    
                    
                }
            }
        } else {
            //map53 = null;
            passability53 = 1000000;
        }
        
            
            
        //value67 = 0;
        //dir67 = null;
        loc67 = loc60.translate(-4, -1);


        int locID67 = loc67.x * 64 + loc67.y + 1;

        if (rc.onTheMap(loc67)) {map67 = rc.senseMapInfo(loc67);
            if (map67.isWall()) {
                passability67 = 1000000;
                
                //isDirt67 = 0;
            } else {
                
                if (map67.isDirt()) {
                    
                    passability67 = 1;
                    
                } else {
                    
                    passability67 = 0;
                    
                    
                }
            }
        } else {
            //map67 = null;
            passability67 = 1000000;
        }
        
            
            
        //value75 = 0;
        //dir75 = null;
        loc75 = loc60.translate(4, -1);


        int locID75 = loc75.x * 64 + loc75.y + 1;

        if (rc.onTheMap(loc75)) {map75 = rc.senseMapInfo(loc75);
            if (map75.isWall()) {
                passability75 = 1000000;
                
                //isDirt75 = 0;
            } else {
                
                if (map75.isDirt()) {
                    
                    passability75 = 1;
                    
                } else {
                    
                    passability75 = 0;
                    
                    
                }
            }
        } else {
            //map75 = null;
            passability75 = 1000000;
        }
        
            
            
        //value103 = 0;
        //dir103 = null;
        loc103 = loc60.translate(-1, -4);


        int locID103 = loc103.x * 64 + loc103.y + 1;

        if (rc.onTheMap(loc103)) {map103 = rc.senseMapInfo(loc103);
            if (map103.isWall()) {
                passability103 = 1000000;
                
                //isDirt103 = 0;
            } else {
                
                if (map103.isDirt()) {
                    
                    passability103 = 1;
                    
                } else {
                    
                    passability103 = 0;
                    
                    
                }
            }
        } else {
            //map103 = null;
            passability103 = 1000000;
        }
        
            
            
        //value105 = 0;
        //dir105 = null;
        loc105 = loc60.translate(1, -4);


        int locID105 = loc105.x * 64 + loc105.y + 1;

        if (rc.onTheMap(loc105)) {map105 = rc.senseMapInfo(loc105);
            if (map105.isWall()) {
                passability105 = 1000000;
                
                //isDirt105 = 0;
            } else {
                
                if (map105.isDirt()) {
                    
                    passability105 = 1;
                    
                } else {
                    
                    passability105 = 0;
                    
                    
                }
            }
        } else {
            //map105 = null;
            passability105 = 1000000;
        }
        
            
            
        //value24 = 0;
        //dir24 = null;
        loc24 = loc60.translate(-3, 3);


        int locID24 = loc24.x * 64 + loc24.y + 1;

        if (rc.onTheMap(loc24)) {map24 = rc.senseMapInfo(loc24);
            if (map24.isWall()) {
                passability24 = 1000000;
                
                //isDirt24 = 0;
            } else {
                
                if (map24.isDirt()) {
                    
                    passability24 = 1;
                    
                } else {
                    
                    passability24 = 0;
                    
                    
                }
            }
        } else {
            //map24 = null;
            passability24 = 1000000;
        }
        
            
            
        //value30 = 0;
        //dir30 = null;
        loc30 = loc60.translate(3, 3);


        int locID30 = loc30.x * 64 + loc30.y + 1;

        if (rc.onTheMap(loc30)) {map30 = rc.senseMapInfo(loc30);
            if (map30.isWall()) {
                passability30 = 1000000;
                
                //isDirt30 = 0;
            } else {
                
                if (map30.isDirt()) {
                    
                    passability30 = 1;
                    
                } else {
                    
                    passability30 = 0;
                    
                    
                }
            }
        } else {
            //map30 = null;
            passability30 = 1000000;
        }
        
            
            
        //value90 = 0;
        //dir90 = null;
        loc90 = loc60.translate(-3, -3);


        int locID90 = loc90.x * 64 + loc90.y + 1;

        if (rc.onTheMap(loc90)) {map90 = rc.senseMapInfo(loc90);
            if (map90.isWall()) {
                passability90 = 1000000;
                
                //isDirt90 = 0;
            } else {
                
                if (map90.isDirt()) {
                    
                    passability90 = 1;
                    
                } else {
                    
                    passability90 = 0;
                    
                    
                }
            }
        } else {
            //map90 = null;
            passability90 = 1000000;
        }
        
            
            
        //value96 = 0;
        //dir96 = null;
        loc96 = loc60.translate(3, -3);


        int locID96 = loc96.x * 64 + loc96.y + 1;

        if (rc.onTheMap(loc96)) {map96 = rc.senseMapInfo(loc96);
            if (map96.isWall()) {
                passability96 = 1000000;
                
                //isDirt96 = 0;
            } else {
                
                if (map96.isDirt()) {
                    
                    passability96 = 1;
                    
                } else {
                    
                    passability96 = 0;
                    
                    
                }
            }
        } else {
            //map96 = null;
            passability96 = 1000000;
        }
        
            
            
        //value14 = 0;
        //dir14 = null;
        loc14 = loc60.translate(-2, 4);


        int locID14 = loc14.x * 64 + loc14.y + 1;

        if (rc.onTheMap(loc14)) {map14 = rc.senseMapInfo(loc14);
            if (map14.isWall()) {
                passability14 = 1000000;
                
                //isDirt14 = 0;
            } else {
                
                if (map14.isDirt()) {
                    
                    passability14 = 1;
                    
                } else {
                    
                    passability14 = 0;
                    
                    
                }
            }
        } else {
            //map14 = null;
            passability14 = 1000000;
        }
        
            
            
        //value18 = 0;
        //dir18 = null;
        loc18 = loc60.translate(2, 4);


        int locID18 = loc18.x * 64 + loc18.y + 1;

        if (rc.onTheMap(loc18)) {map18 = rc.senseMapInfo(loc18);
            if (map18.isWall()) {
                passability18 = 1000000;
                
                //isDirt18 = 0;
            } else {
                
                if (map18.isDirt()) {
                    
                    passability18 = 1;
                    
                } else {
                    
                    passability18 = 0;
                    
                    
                }
            }
        } else {
            //map18 = null;
            passability18 = 1000000;
        }
        
            
            
        //value34 = 0;
        //dir34 = null;
        loc34 = loc60.translate(-4, 2);


        int locID34 = loc34.x * 64 + loc34.y + 1;

        if (rc.onTheMap(loc34)) {map34 = rc.senseMapInfo(loc34);
            if (map34.isWall()) {
                passability34 = 1000000;
                
                //isDirt34 = 0;
            } else {
                
                if (map34.isDirt()) {
                    
                    passability34 = 1;
                    
                } else {
                    
                    passability34 = 0;
                    
                    
                }
            }
        } else {
            //map34 = null;
            passability34 = 1000000;
        }
        
            
            
        //value42 = 0;
        //dir42 = null;
        loc42 = loc60.translate(4, 2);


        int locID42 = loc42.x * 64 + loc42.y + 1;

        if (rc.onTheMap(loc42)) {map42 = rc.senseMapInfo(loc42);
            if (map42.isWall()) {
                passability42 = 1000000;
                
                //isDirt42 = 0;
            } else {
                
                if (map42.isDirt()) {
                    
                    passability42 = 1;
                    
                } else {
                    
                    passability42 = 0;
                    
                    
                }
            }
        } else {
            //map42 = null;
            passability42 = 1000000;
        }
        
            
            
        //value78 = 0;
        //dir78 = null;
        loc78 = loc60.translate(-4, -2);


        int locID78 = loc78.x * 64 + loc78.y + 1;

        if (rc.onTheMap(loc78)) {map78 = rc.senseMapInfo(loc78);
            if (map78.isWall()) {
                passability78 = 1000000;
                
                //isDirt78 = 0;
            } else {
                
                if (map78.isDirt()) {
                    
                    passability78 = 1;
                    
                } else {
                    
                    passability78 = 0;
                    
                    
                }
            }
        } else {
            //map78 = null;
            passability78 = 1000000;
        }
        
            
            
        //value86 = 0;
        //dir86 = null;
        loc86 = loc60.translate(4, -2);


        int locID86 = loc86.x * 64 + loc86.y + 1;

        if (rc.onTheMap(loc86)) {map86 = rc.senseMapInfo(loc86);
            if (map86.isWall()) {
                passability86 = 1000000;
                
                //isDirt86 = 0;
            } else {
                
                if (map86.isDirt()) {
                    
                    passability86 = 1;
                    
                } else {
                    
                    passability86 = 0;
                    
                    
                }
            }
        } else {
            //map86 = null;
            passability86 = 1000000;
        }
        
            
            
        //value102 = 0;
        //dir102 = null;
        loc102 = loc60.translate(-2, -4);


        int locID102 = loc102.x * 64 + loc102.y + 1;

        if (rc.onTheMap(loc102)) {map102 = rc.senseMapInfo(loc102);
            if (map102.isWall()) {
                passability102 = 1000000;
                
                //isDirt102 = 0;
            } else {
                
                if (map102.isDirt()) {
                    
                    passability102 = 1;
                    
                } else {
                    
                    passability102 = 0;
                    
                    
                }
            }
        } else {
            //map102 = null;
            passability102 = 1000000;
        }
        
            
            
        //value106 = 0;
        //dir106 = null;
        loc106 = loc60.translate(2, -4);


        int locID106 = loc106.x * 64 + loc106.y + 1;

        if (rc.onTheMap(loc106)) {map106 = rc.senseMapInfo(loc106);
            if (map106.isWall()) {
                passability106 = 1000000;
                
                //isDirt106 = 0;
            } else {
                
                if (map106.isDirt()) {
                    
                    passability106 = 1;
                    
                } else {
                    
                    passability106 = 0;
                    
                    
                }
            }
        } else {
            //map106 = null;
            passability106 = 1000000;
        }
        
            
            
        //value5 = 0;
        //dir5 = null;
        loc5 = loc60.translate(0, 5);


        int locID5 = loc5.x * 64 + loc5.y + 1;

        if (rc.onTheMap(loc5)) {map5 = rc.senseMapInfo(loc5);
            if (map5.isWall()) {
                passability5 = 1000000;
                
                //isDirt5 = 0;
            } else {
                
                if (map5.isDirt()) {
                    
                    passability5 = 1;
                    
                } else {
                    
                    passability5 = 0;
                    
                    
                }
            }
        } else {
            //map5 = null;
            passability5 = 1000000;
        }
        
            
            
        //value13 = 0;
        //dir13 = null;
        loc13 = loc60.translate(-3, 4);


        int locID13 = loc13.x * 64 + loc13.y + 1;

        if (rc.onTheMap(loc13)) {map13 = rc.senseMapInfo(loc13);
            if (map13.isWall()) {
                passability13 = 1000000;
                
                //isDirt13 = 0;
            } else {
                
                if (map13.isDirt()) {
                    
                    passability13 = 1;
                    
                } else {
                    
                    passability13 = 0;
                    
                    
                }
            }
        } else {
            //map13 = null;
            passability13 = 1000000;
        }
        
            
            
        //value19 = 0;
        //dir19 = null;
        loc19 = loc60.translate(3, 4);


        int locID19 = loc19.x * 64 + loc19.y + 1;

        if (rc.onTheMap(loc19)) {map19 = rc.senseMapInfo(loc19);
            if (map19.isWall()) {
                passability19 = 1000000;
                
                //isDirt19 = 0;
            } else {
                
                if (map19.isDirt()) {
                    
                    passability19 = 1;
                    
                } else {
                    
                    passability19 = 0;
                    
                    
                }
            }
        } else {
            //map19 = null;
            passability19 = 1000000;
        }
        
            
            
        //value23 = 0;
        //dir23 = null;
        loc23 = loc60.translate(-4, 3);


        int locID23 = loc23.x * 64 + loc23.y + 1;

        if (rc.onTheMap(loc23)) {map23 = rc.senseMapInfo(loc23);
            if (map23.isWall()) {
                passability23 = 1000000;
                
                //isDirt23 = 0;
            } else {
                
                if (map23.isDirt()) {
                    
                    passability23 = 1;
                    
                } else {
                    
                    passability23 = 0;
                    
                    
                }
            }
        } else {
            //map23 = null;
            passability23 = 1000000;
        }
        
            
            
        //value31 = 0;
        //dir31 = null;
        loc31 = loc60.translate(4, 3);


        int locID31 = loc31.x * 64 + loc31.y + 1;

        if (rc.onTheMap(loc31)) {map31 = rc.senseMapInfo(loc31);
            if (map31.isWall()) {
                passability31 = 1000000;
                
                //isDirt31 = 0;
            } else {
                
                if (map31.isDirt()) {
                    
                    passability31 = 1;
                    
                } else {
                    
                    passability31 = 0;
                    
                    
                }
            }
        } else {
            //map31 = null;
            passability31 = 1000000;
        }
        
            
            
        //value55 = 0;
        //dir55 = null;
        loc55 = loc60.translate(-5, 0);


        int locID55 = loc55.x * 64 + loc55.y + 1;

        if (rc.onTheMap(loc55)) {map55 = rc.senseMapInfo(loc55);
            if (map55.isWall()) {
                passability55 = 1000000;
                
                //isDirt55 = 0;
            } else {
                
                if (map55.isDirt()) {
                    
                    passability55 = 1;
                    
                } else {
                    
                    passability55 = 0;
                    
                    
                }
            }
        } else {
            //map55 = null;
            passability55 = 1000000;
        }
        
            
            
        //value65 = 0;
        //dir65 = null;
        loc65 = loc60.translate(5, 0);


        int locID65 = loc65.x * 64 + loc65.y + 1;

        if (rc.onTheMap(loc65)) {map65 = rc.senseMapInfo(loc65);
            if (map65.isWall()) {
                passability65 = 1000000;
                
                //isDirt65 = 0;
            } else {
                
                if (map65.isDirt()) {
                    
                    passability65 = 1;
                    
                } else {
                    
                    passability65 = 0;
                    
                    
                }
            }
        } else {
            //map65 = null;
            passability65 = 1000000;
        }
        
            
            
        //value89 = 0;
        //dir89 = null;
        loc89 = loc60.translate(-4, -3);


        int locID89 = loc89.x * 64 + loc89.y + 1;

        if (rc.onTheMap(loc89)) {map89 = rc.senseMapInfo(loc89);
            if (map89.isWall()) {
                passability89 = 1000000;
                
                //isDirt89 = 0;
            } else {
                
                if (map89.isDirt()) {
                    
                    passability89 = 1;
                    
                } else {
                    
                    passability89 = 0;
                    
                    
                }
            }
        } else {
            //map89 = null;
            passability89 = 1000000;
        }
        
            
            
        //value97 = 0;
        //dir97 = null;
        loc97 = loc60.translate(4, -3);


        int locID97 = loc97.x * 64 + loc97.y + 1;

        if (rc.onTheMap(loc97)) {map97 = rc.senseMapInfo(loc97);
            if (map97.isWall()) {
                passability97 = 1000000;
                
                //isDirt97 = 0;
            } else {
                
                if (map97.isDirt()) {
                    
                    passability97 = 1;
                    
                } else {
                    
                    passability97 = 0;
                    
                    
                }
            }
        } else {
            //map97 = null;
            passability97 = 1000000;
        }
        
            
            
        //value101 = 0;
        //dir101 = null;
        loc101 = loc60.translate(-3, -4);


        int locID101 = loc101.x * 64 + loc101.y + 1;

        if (rc.onTheMap(loc101)) {map101 = rc.senseMapInfo(loc101);
            if (map101.isWall()) {
                passability101 = 1000000;
                
                //isDirt101 = 0;
            } else {
                
                if (map101.isDirt()) {
                    
                    passability101 = 1;
                    
                } else {
                    
                    passability101 = 0;
                    
                    
                }
            }
        } else {
            //map101 = null;
            passability101 = 1000000;
        }
        
            
            
        //value107 = 0;
        //dir107 = null;
        loc107 = loc60.translate(3, -4);


        int locID107 = loc107.x * 64 + loc107.y + 1;

        if (rc.onTheMap(loc107)) {map107 = rc.senseMapInfo(loc107);
            if (map107.isWall()) {
                passability107 = 1000000;
                
                //isDirt107 = 0;
            } else {
                
                if (map107.isDirt()) {
                    
                    passability107 = 1;
                    
                } else {
                    
                    passability107 = 0;
                    
                    
                }
            }
        } else {
            //map107 = null;
            passability107 = 1000000;
        }
        
            
            
        //value115 = 0;
        //dir115 = null;
        loc115 = loc60.translate(0, -5);


        int locID115 = loc115.x * 64 + loc115.y + 1;

        if (rc.onTheMap(loc115)) {map115 = rc.senseMapInfo(loc115);
            if (map115.isWall()) {
                passability115 = 1000000;
                
                //isDirt115 = 0;
            } else {
                
                if (map115.isDirt()) {
                    
                    passability115 = 1;
                    
                } else {
                    
                    passability115 = 0;
                    
                    
                }
            }
        } else {
            //map115 = null;
            passability115 = 1000000;
        }
        
            
        
    }


    

    public static boolean isWall(MapLocation loc) {
        return rc.onTheMap(loc) && vals[Utils.locToInt(loc)] == WALL_BIT;
    }

    public static boolean isSeen(MapLocation loc) {
        return rc.onTheMap(loc) && vals[Utils.locToInt(loc)] > 0;
    }


    public static void printBFS() throws GameActionException {
        if(rc.onTheMap(loc60)) rc.setIndicatorDot(loc60, Math.min(value60, 255), 0, 0);
        
        if(rc.onTheMap(loc49)) rc.setIndicatorDot(loc49, Math.min(value49, 255), 0, 0);
        
        if(rc.onTheMap(loc59)) rc.setIndicatorDot(loc59, Math.min(value59, 255), 0, 0);
        
        if(rc.onTheMap(loc61)) rc.setIndicatorDot(loc61, Math.min(value61, 255), 0, 0);
        
        if(rc.onTheMap(loc71)) rc.setIndicatorDot(loc71, Math.min(value71, 255), 0, 0);
        
        if(rc.onTheMap(loc48)) rc.setIndicatorDot(loc48, Math.min(value48, 255), 0, 0);
        
        if(rc.onTheMap(loc50)) rc.setIndicatorDot(loc50, Math.min(value50, 255), 0, 0);
        
        if(rc.onTheMap(loc70)) rc.setIndicatorDot(loc70, Math.min(value70, 255), 0, 0);
        
        if(rc.onTheMap(loc72)) rc.setIndicatorDot(loc72, Math.min(value72, 255), 0, 0);
        
        if(rc.onTheMap(loc38)) rc.setIndicatorDot(loc38, Math.min(value38, 255), 0, 0);
        
        if(rc.onTheMap(loc58)) rc.setIndicatorDot(loc58, Math.min(value58, 255), 0, 0);
        
        if(rc.onTheMap(loc62)) rc.setIndicatorDot(loc62, Math.min(value62, 255), 0, 0);
        
        if(rc.onTheMap(loc82)) rc.setIndicatorDot(loc82, Math.min(value82, 255), 0, 0);
        
        if(rc.onTheMap(loc37)) rc.setIndicatorDot(loc37, Math.min(value37, 255), 0, 0);
        
        if(rc.onTheMap(loc39)) rc.setIndicatorDot(loc39, Math.min(value39, 255), 0, 0);
        
        if(rc.onTheMap(loc47)) rc.setIndicatorDot(loc47, Math.min(value47, 255), 0, 0);
        
        if(rc.onTheMap(loc51)) rc.setIndicatorDot(loc51, Math.min(value51, 255), 0, 0);
        
        if(rc.onTheMap(loc69)) rc.setIndicatorDot(loc69, Math.min(value69, 255), 0, 0);
        
        if(rc.onTheMap(loc73)) rc.setIndicatorDot(loc73, Math.min(value73, 255), 0, 0);
        
        if(rc.onTheMap(loc81)) rc.setIndicatorDot(loc81, Math.min(value81, 255), 0, 0);
        
        if(rc.onTheMap(loc83)) rc.setIndicatorDot(loc83, Math.min(value83, 255), 0, 0);
        
        if(rc.onTheMap(loc36)) rc.setIndicatorDot(loc36, Math.min(value36, 255), 0, 0);
        
        if(rc.onTheMap(loc40)) rc.setIndicatorDot(loc40, Math.min(value40, 255), 0, 0);
        
        if(rc.onTheMap(loc80)) rc.setIndicatorDot(loc80, Math.min(value80, 255), 0, 0);
        
        if(rc.onTheMap(loc84)) rc.setIndicatorDot(loc84, Math.min(value84, 255), 0, 0);
        
        if(rc.onTheMap(loc27)) rc.setIndicatorDot(loc27, Math.min(value27, 255), 0, 0);
        
        if(rc.onTheMap(loc57)) rc.setIndicatorDot(loc57, Math.min(value57, 255), 0, 0);
        
        if(rc.onTheMap(loc63)) rc.setIndicatorDot(loc63, Math.min(value63, 255), 0, 0);
        
        if(rc.onTheMap(loc93)) rc.setIndicatorDot(loc93, Math.min(value93, 255), 0, 0);
        
        if(rc.onTheMap(loc26)) rc.setIndicatorDot(loc26, Math.min(value26, 255), 0, 0);
        
        if(rc.onTheMap(loc28)) rc.setIndicatorDot(loc28, Math.min(value28, 255), 0, 0);
        
        if(rc.onTheMap(loc46)) rc.setIndicatorDot(loc46, Math.min(value46, 255), 0, 0);
        
        if(rc.onTheMap(loc52)) rc.setIndicatorDot(loc52, Math.min(value52, 255), 0, 0);
        
        if(rc.onTheMap(loc68)) rc.setIndicatorDot(loc68, Math.min(value68, 255), 0, 0);
        
        if(rc.onTheMap(loc74)) rc.setIndicatorDot(loc74, Math.min(value74, 255), 0, 0);
        
        if(rc.onTheMap(loc92)) rc.setIndicatorDot(loc92, Math.min(value92, 255), 0, 0);
        
        if(rc.onTheMap(loc94)) rc.setIndicatorDot(loc94, Math.min(value94, 255), 0, 0);
        
        if(rc.onTheMap(loc25)) rc.setIndicatorDot(loc25, Math.min(value25, 255), 0, 0);
        
        if(rc.onTheMap(loc29)) rc.setIndicatorDot(loc29, Math.min(value29, 255), 0, 0);
        
        if(rc.onTheMap(loc35)) rc.setIndicatorDot(loc35, Math.min(value35, 255), 0, 0);
        
        if(rc.onTheMap(loc41)) rc.setIndicatorDot(loc41, Math.min(value41, 255), 0, 0);
        
        if(rc.onTheMap(loc79)) rc.setIndicatorDot(loc79, Math.min(value79, 255), 0, 0);
        
        if(rc.onTheMap(loc85)) rc.setIndicatorDot(loc85, Math.min(value85, 255), 0, 0);
        
        if(rc.onTheMap(loc91)) rc.setIndicatorDot(loc91, Math.min(value91, 255), 0, 0);
        
        if(rc.onTheMap(loc95)) rc.setIndicatorDot(loc95, Math.min(value95, 255), 0, 0);
        
        if(rc.onTheMap(loc16)) rc.setIndicatorDot(loc16, Math.min(value16, 255), 0, 0);
        
        if(rc.onTheMap(loc56)) rc.setIndicatorDot(loc56, Math.min(value56, 255), 0, 0);
        
        if(rc.onTheMap(loc64)) rc.setIndicatorDot(loc64, Math.min(value64, 255), 0, 0);
        
        if(rc.onTheMap(loc104)) rc.setIndicatorDot(loc104, Math.min(value104, 255), 0, 0);
        
        if(rc.onTheMap(loc15)) rc.setIndicatorDot(loc15, Math.min(value15, 255), 0, 0);
        
        if(rc.onTheMap(loc17)) rc.setIndicatorDot(loc17, Math.min(value17, 255), 0, 0);
        
        if(rc.onTheMap(loc45)) rc.setIndicatorDot(loc45, Math.min(value45, 255), 0, 0);
        
        if(rc.onTheMap(loc53)) rc.setIndicatorDot(loc53, Math.min(value53, 255), 0, 0);
        
        if(rc.onTheMap(loc67)) rc.setIndicatorDot(loc67, Math.min(value67, 255), 0, 0);
        
        if(rc.onTheMap(loc75)) rc.setIndicatorDot(loc75, Math.min(value75, 255), 0, 0);
        
        if(rc.onTheMap(loc103)) rc.setIndicatorDot(loc103, Math.min(value103, 255), 0, 0);
        
        if(rc.onTheMap(loc105)) rc.setIndicatorDot(loc105, Math.min(value105, 255), 0, 0);
        
        if(rc.onTheMap(loc24)) rc.setIndicatorDot(loc24, Math.min(value24, 255), 0, 0);
        
        if(rc.onTheMap(loc30)) rc.setIndicatorDot(loc30, Math.min(value30, 255), 0, 0);
        
        if(rc.onTheMap(loc90)) rc.setIndicatorDot(loc90, Math.min(value90, 255), 0, 0);
        
        if(rc.onTheMap(loc96)) rc.setIndicatorDot(loc96, Math.min(value96, 255), 0, 0);
        
        if(rc.onTheMap(loc14)) rc.setIndicatorDot(loc14, Math.min(value14, 255), 0, 0);
        
        if(rc.onTheMap(loc18)) rc.setIndicatorDot(loc18, Math.min(value18, 255), 0, 0);
        
        if(rc.onTheMap(loc34)) rc.setIndicatorDot(loc34, Math.min(value34, 255), 0, 0);
        
        if(rc.onTheMap(loc42)) rc.setIndicatorDot(loc42, Math.min(value42, 255), 0, 0);
        
        if(rc.onTheMap(loc78)) rc.setIndicatorDot(loc78, Math.min(value78, 255), 0, 0);
        
        if(rc.onTheMap(loc86)) rc.setIndicatorDot(loc86, Math.min(value86, 255), 0, 0);
        
        if(rc.onTheMap(loc102)) rc.setIndicatorDot(loc102, Math.min(value102, 255), 0, 0);
        
        if(rc.onTheMap(loc106)) rc.setIndicatorDot(loc106, Math.min(value106, 255), 0, 0);
        
        if(rc.onTheMap(loc5)) rc.setIndicatorDot(loc5, Math.min(value5, 255), 0, 0);
        
        if(rc.onTheMap(loc13)) rc.setIndicatorDot(loc13, Math.min(value13, 255), 0, 0);
        
        if(rc.onTheMap(loc19)) rc.setIndicatorDot(loc19, Math.min(value19, 255), 0, 0);
        
        if(rc.onTheMap(loc23)) rc.setIndicatorDot(loc23, Math.min(value23, 255), 0, 0);
        
        if(rc.onTheMap(loc31)) rc.setIndicatorDot(loc31, Math.min(value31, 255), 0, 0);
        
        if(rc.onTheMap(loc55)) rc.setIndicatorDot(loc55, Math.min(value55, 255), 0, 0);
        
        if(rc.onTheMap(loc65)) rc.setIndicatorDot(loc65, Math.min(value65, 255), 0, 0);
        
        if(rc.onTheMap(loc89)) rc.setIndicatorDot(loc89, Math.min(value89, 255), 0, 0);
        
        if(rc.onTheMap(loc97)) rc.setIndicatorDot(loc97, Math.min(value97, 255), 0, 0);
        
        if(rc.onTheMap(loc101)) rc.setIndicatorDot(loc101, Math.min(value101, 255), 0, 0);
        
        if(rc.onTheMap(loc107)) rc.setIndicatorDot(loc107, Math.min(value107, 255), 0, 0);
        
        if(rc.onTheMap(loc115)) rc.setIndicatorDot(loc115, Math.min(value115, 255), 0, 0);
        
    }

    public static void printWalls() throws GameActionException {
        if(rc.onTheMap(loc60) && isWall(loc60)) rc.setIndicatorDot(loc60, 255, 255, 255);
        
        if(rc.onTheMap(loc49) && isWall(loc49)) rc.setIndicatorDot(loc49, 255, 255, 255);
        
        if(rc.onTheMap(loc59) && isWall(loc59)) rc.setIndicatorDot(loc59, 255, 255, 255);
        
        if(rc.onTheMap(loc61) && isWall(loc61)) rc.setIndicatorDot(loc61, 255, 255, 255);
        
        if(rc.onTheMap(loc71) && isWall(loc71)) rc.setIndicatorDot(loc71, 255, 255, 255);
        
        if(rc.onTheMap(loc48) && isWall(loc48)) rc.setIndicatorDot(loc48, 255, 255, 255);
        
        if(rc.onTheMap(loc50) && isWall(loc50)) rc.setIndicatorDot(loc50, 255, 255, 255);
        
        if(rc.onTheMap(loc70) && isWall(loc70)) rc.setIndicatorDot(loc70, 255, 255, 255);
        
        if(rc.onTheMap(loc72) && isWall(loc72)) rc.setIndicatorDot(loc72, 255, 255, 255);
        
        if(rc.onTheMap(loc38) && isWall(loc38)) rc.setIndicatorDot(loc38, 255, 255, 255);
        
        if(rc.onTheMap(loc58) && isWall(loc58)) rc.setIndicatorDot(loc58, 255, 255, 255);
        
        if(rc.onTheMap(loc62) && isWall(loc62)) rc.setIndicatorDot(loc62, 255, 255, 255);
        
        if(rc.onTheMap(loc82) && isWall(loc82)) rc.setIndicatorDot(loc82, 255, 255, 255);
        
        if(rc.onTheMap(loc37) && isWall(loc37)) rc.setIndicatorDot(loc37, 255, 255, 255);
        
        if(rc.onTheMap(loc39) && isWall(loc39)) rc.setIndicatorDot(loc39, 255, 255, 255);
        
        if(rc.onTheMap(loc47) && isWall(loc47)) rc.setIndicatorDot(loc47, 255, 255, 255);
        
        if(rc.onTheMap(loc51) && isWall(loc51)) rc.setIndicatorDot(loc51, 255, 255, 255);
        
        if(rc.onTheMap(loc69) && isWall(loc69)) rc.setIndicatorDot(loc69, 255, 255, 255);
        
        if(rc.onTheMap(loc73) && isWall(loc73)) rc.setIndicatorDot(loc73, 255, 255, 255);
        
        if(rc.onTheMap(loc81) && isWall(loc81)) rc.setIndicatorDot(loc81, 255, 255, 255);
        
        if(rc.onTheMap(loc83) && isWall(loc83)) rc.setIndicatorDot(loc83, 255, 255, 255);
        
        if(rc.onTheMap(loc36) && isWall(loc36)) rc.setIndicatorDot(loc36, 255, 255, 255);
        
        if(rc.onTheMap(loc40) && isWall(loc40)) rc.setIndicatorDot(loc40, 255, 255, 255);
        
        if(rc.onTheMap(loc80) && isWall(loc80)) rc.setIndicatorDot(loc80, 255, 255, 255);
        
        if(rc.onTheMap(loc84) && isWall(loc84)) rc.setIndicatorDot(loc84, 255, 255, 255);
        
        if(rc.onTheMap(loc27) && isWall(loc27)) rc.setIndicatorDot(loc27, 255, 255, 255);
        
        if(rc.onTheMap(loc57) && isWall(loc57)) rc.setIndicatorDot(loc57, 255, 255, 255);
        
        if(rc.onTheMap(loc63) && isWall(loc63)) rc.setIndicatorDot(loc63, 255, 255, 255);
        
        if(rc.onTheMap(loc93) && isWall(loc93)) rc.setIndicatorDot(loc93, 255, 255, 255);
        
        if(rc.onTheMap(loc26) && isWall(loc26)) rc.setIndicatorDot(loc26, 255, 255, 255);
        
        if(rc.onTheMap(loc28) && isWall(loc28)) rc.setIndicatorDot(loc28, 255, 255, 255);
        
        if(rc.onTheMap(loc46) && isWall(loc46)) rc.setIndicatorDot(loc46, 255, 255, 255);
        
        if(rc.onTheMap(loc52) && isWall(loc52)) rc.setIndicatorDot(loc52, 255, 255, 255);
        
        if(rc.onTheMap(loc68) && isWall(loc68)) rc.setIndicatorDot(loc68, 255, 255, 255);
        
        if(rc.onTheMap(loc74) && isWall(loc74)) rc.setIndicatorDot(loc74, 255, 255, 255);
        
        if(rc.onTheMap(loc92) && isWall(loc92)) rc.setIndicatorDot(loc92, 255, 255, 255);
        
        if(rc.onTheMap(loc94) && isWall(loc94)) rc.setIndicatorDot(loc94, 255, 255, 255);
        
        if(rc.onTheMap(loc25) && isWall(loc25)) rc.setIndicatorDot(loc25, 255, 255, 255);
        
        if(rc.onTheMap(loc29) && isWall(loc29)) rc.setIndicatorDot(loc29, 255, 255, 255);
        
        if(rc.onTheMap(loc35) && isWall(loc35)) rc.setIndicatorDot(loc35, 255, 255, 255);
        
        if(rc.onTheMap(loc41) && isWall(loc41)) rc.setIndicatorDot(loc41, 255, 255, 255);
        
        if(rc.onTheMap(loc79) && isWall(loc79)) rc.setIndicatorDot(loc79, 255, 255, 255);
        
        if(rc.onTheMap(loc85) && isWall(loc85)) rc.setIndicatorDot(loc85, 255, 255, 255);
        
        if(rc.onTheMap(loc91) && isWall(loc91)) rc.setIndicatorDot(loc91, 255, 255, 255);
        
        if(rc.onTheMap(loc95) && isWall(loc95)) rc.setIndicatorDot(loc95, 255, 255, 255);
        
        if(rc.onTheMap(loc16) && isWall(loc16)) rc.setIndicatorDot(loc16, 255, 255, 255);
        
        if(rc.onTheMap(loc56) && isWall(loc56)) rc.setIndicatorDot(loc56, 255, 255, 255);
        
        if(rc.onTheMap(loc64) && isWall(loc64)) rc.setIndicatorDot(loc64, 255, 255, 255);
        
        if(rc.onTheMap(loc104) && isWall(loc104)) rc.setIndicatorDot(loc104, 255, 255, 255);
        
        if(rc.onTheMap(loc15) && isWall(loc15)) rc.setIndicatorDot(loc15, 255, 255, 255);
        
        if(rc.onTheMap(loc17) && isWall(loc17)) rc.setIndicatorDot(loc17, 255, 255, 255);
        
        if(rc.onTheMap(loc45) && isWall(loc45)) rc.setIndicatorDot(loc45, 255, 255, 255);
        
        if(rc.onTheMap(loc53) && isWall(loc53)) rc.setIndicatorDot(loc53, 255, 255, 255);
        
        if(rc.onTheMap(loc67) && isWall(loc67)) rc.setIndicatorDot(loc67, 255, 255, 255);
        
        if(rc.onTheMap(loc75) && isWall(loc75)) rc.setIndicatorDot(loc75, 255, 255, 255);
        
        if(rc.onTheMap(loc103) && isWall(loc103)) rc.setIndicatorDot(loc103, 255, 255, 255);
        
        if(rc.onTheMap(loc105) && isWall(loc105)) rc.setIndicatorDot(loc105, 255, 255, 255);
        
        if(rc.onTheMap(loc24) && isWall(loc24)) rc.setIndicatorDot(loc24, 255, 255, 255);
        
        if(rc.onTheMap(loc30) && isWall(loc30)) rc.setIndicatorDot(loc30, 255, 255, 255);
        
        if(rc.onTheMap(loc90) && isWall(loc90)) rc.setIndicatorDot(loc90, 255, 255, 255);
        
        if(rc.onTheMap(loc96) && isWall(loc96)) rc.setIndicatorDot(loc96, 255, 255, 255);
        
        if(rc.onTheMap(loc14) && isWall(loc14)) rc.setIndicatorDot(loc14, 255, 255, 255);
        
        if(rc.onTheMap(loc18) && isWall(loc18)) rc.setIndicatorDot(loc18, 255, 255, 255);
        
        if(rc.onTheMap(loc34) && isWall(loc34)) rc.setIndicatorDot(loc34, 255, 255, 255);
        
        if(rc.onTheMap(loc42) && isWall(loc42)) rc.setIndicatorDot(loc42, 255, 255, 255);
        
        if(rc.onTheMap(loc78) && isWall(loc78)) rc.setIndicatorDot(loc78, 255, 255, 255);
        
        if(rc.onTheMap(loc86) && isWall(loc86)) rc.setIndicatorDot(loc86, 255, 255, 255);
        
        if(rc.onTheMap(loc102) && isWall(loc102)) rc.setIndicatorDot(loc102, 255, 255, 255);
        
        if(rc.onTheMap(loc106) && isWall(loc106)) rc.setIndicatorDot(loc106, 255, 255, 255);
        
        if(rc.onTheMap(loc5) && isWall(loc5)) rc.setIndicatorDot(loc5, 255, 255, 255);
        
        if(rc.onTheMap(loc13) && isWall(loc13)) rc.setIndicatorDot(loc13, 255, 255, 255);
        
        if(rc.onTheMap(loc19) && isWall(loc19)) rc.setIndicatorDot(loc19, 255, 255, 255);
        
        if(rc.onTheMap(loc23) && isWall(loc23)) rc.setIndicatorDot(loc23, 255, 255, 255);
        
        if(rc.onTheMap(loc31) && isWall(loc31)) rc.setIndicatorDot(loc31, 255, 255, 255);
        
        if(rc.onTheMap(loc55) && isWall(loc55)) rc.setIndicatorDot(loc55, 255, 255, 255);
        
        if(rc.onTheMap(loc65) && isWall(loc65)) rc.setIndicatorDot(loc65, 255, 255, 255);
        
        if(rc.onTheMap(loc89) && isWall(loc89)) rc.setIndicatorDot(loc89, 255, 255, 255);
        
        if(rc.onTheMap(loc97) && isWall(loc97)) rc.setIndicatorDot(loc97, 255, 255, 255);
        
        if(rc.onTheMap(loc101) && isWall(loc101)) rc.setIndicatorDot(loc101, 255, 255, 255);
        
        if(rc.onTheMap(loc107) && isWall(loc107)) rc.setIndicatorDot(loc107, 255, 255, 255);
        
        if(rc.onTheMap(loc115) && isWall(loc115)) rc.setIndicatorDot(loc115, 255, 255, 255);
        
    }

    public static void printSeen() throws GameActionException {
        if(rc.onTheMap(loc60) && isSeen(loc60)) rc.setIndicatorDot(loc60, 255, 255, 255);
        
        if(rc.onTheMap(loc49) && isSeen(loc49)) rc.setIndicatorDot(loc49, 255, 255, 255);
        
        if(rc.onTheMap(loc59) && isSeen(loc59)) rc.setIndicatorDot(loc59, 255, 255, 255);
        
        if(rc.onTheMap(loc61) && isSeen(loc61)) rc.setIndicatorDot(loc61, 255, 255, 255);
        
        if(rc.onTheMap(loc71) && isSeen(loc71)) rc.setIndicatorDot(loc71, 255, 255, 255);
        
        if(rc.onTheMap(loc48) && isSeen(loc48)) rc.setIndicatorDot(loc48, 255, 255, 255);
        
        if(rc.onTheMap(loc50) && isSeen(loc50)) rc.setIndicatorDot(loc50, 255, 255, 255);
        
        if(rc.onTheMap(loc70) && isSeen(loc70)) rc.setIndicatorDot(loc70, 255, 255, 255);
        
        if(rc.onTheMap(loc72) && isSeen(loc72)) rc.setIndicatorDot(loc72, 255, 255, 255);
        
        if(rc.onTheMap(loc38) && isSeen(loc38)) rc.setIndicatorDot(loc38, 255, 255, 255);
        
        if(rc.onTheMap(loc58) && isSeen(loc58)) rc.setIndicatorDot(loc58, 255, 255, 255);
        
        if(rc.onTheMap(loc62) && isSeen(loc62)) rc.setIndicatorDot(loc62, 255, 255, 255);
        
        if(rc.onTheMap(loc82) && isSeen(loc82)) rc.setIndicatorDot(loc82, 255, 255, 255);
        
        if(rc.onTheMap(loc37) && isSeen(loc37)) rc.setIndicatorDot(loc37, 255, 255, 255);
        
        if(rc.onTheMap(loc39) && isSeen(loc39)) rc.setIndicatorDot(loc39, 255, 255, 255);
        
        if(rc.onTheMap(loc47) && isSeen(loc47)) rc.setIndicatorDot(loc47, 255, 255, 255);
        
        if(rc.onTheMap(loc51) && isSeen(loc51)) rc.setIndicatorDot(loc51, 255, 255, 255);
        
        if(rc.onTheMap(loc69) && isSeen(loc69)) rc.setIndicatorDot(loc69, 255, 255, 255);
        
        if(rc.onTheMap(loc73) && isSeen(loc73)) rc.setIndicatorDot(loc73, 255, 255, 255);
        
        if(rc.onTheMap(loc81) && isSeen(loc81)) rc.setIndicatorDot(loc81, 255, 255, 255);
        
        if(rc.onTheMap(loc83) && isSeen(loc83)) rc.setIndicatorDot(loc83, 255, 255, 255);
        
        if(rc.onTheMap(loc36) && isSeen(loc36)) rc.setIndicatorDot(loc36, 255, 255, 255);
        
        if(rc.onTheMap(loc40) && isSeen(loc40)) rc.setIndicatorDot(loc40, 255, 255, 255);
        
        if(rc.onTheMap(loc80) && isSeen(loc80)) rc.setIndicatorDot(loc80, 255, 255, 255);
        
        if(rc.onTheMap(loc84) && isSeen(loc84)) rc.setIndicatorDot(loc84, 255, 255, 255);
        
        if(rc.onTheMap(loc27) && isSeen(loc27)) rc.setIndicatorDot(loc27, 255, 255, 255);
        
        if(rc.onTheMap(loc57) && isSeen(loc57)) rc.setIndicatorDot(loc57, 255, 255, 255);
        
        if(rc.onTheMap(loc63) && isSeen(loc63)) rc.setIndicatorDot(loc63, 255, 255, 255);
        
        if(rc.onTheMap(loc93) && isSeen(loc93)) rc.setIndicatorDot(loc93, 255, 255, 255);
        
        if(rc.onTheMap(loc26) && isSeen(loc26)) rc.setIndicatorDot(loc26, 255, 255, 255);
        
        if(rc.onTheMap(loc28) && isSeen(loc28)) rc.setIndicatorDot(loc28, 255, 255, 255);
        
        if(rc.onTheMap(loc46) && isSeen(loc46)) rc.setIndicatorDot(loc46, 255, 255, 255);
        
        if(rc.onTheMap(loc52) && isSeen(loc52)) rc.setIndicatorDot(loc52, 255, 255, 255);
        
        if(rc.onTheMap(loc68) && isSeen(loc68)) rc.setIndicatorDot(loc68, 255, 255, 255);
        
        if(rc.onTheMap(loc74) && isSeen(loc74)) rc.setIndicatorDot(loc74, 255, 255, 255);
        
        if(rc.onTheMap(loc92) && isSeen(loc92)) rc.setIndicatorDot(loc92, 255, 255, 255);
        
        if(rc.onTheMap(loc94) && isSeen(loc94)) rc.setIndicatorDot(loc94, 255, 255, 255);
        
        if(rc.onTheMap(loc25) && isSeen(loc25)) rc.setIndicatorDot(loc25, 255, 255, 255);
        
        if(rc.onTheMap(loc29) && isSeen(loc29)) rc.setIndicatorDot(loc29, 255, 255, 255);
        
        if(rc.onTheMap(loc35) && isSeen(loc35)) rc.setIndicatorDot(loc35, 255, 255, 255);
        
        if(rc.onTheMap(loc41) && isSeen(loc41)) rc.setIndicatorDot(loc41, 255, 255, 255);
        
        if(rc.onTheMap(loc79) && isSeen(loc79)) rc.setIndicatorDot(loc79, 255, 255, 255);
        
        if(rc.onTheMap(loc85) && isSeen(loc85)) rc.setIndicatorDot(loc85, 255, 255, 255);
        
        if(rc.onTheMap(loc91) && isSeen(loc91)) rc.setIndicatorDot(loc91, 255, 255, 255);
        
        if(rc.onTheMap(loc95) && isSeen(loc95)) rc.setIndicatorDot(loc95, 255, 255, 255);
        
        if(rc.onTheMap(loc16) && isSeen(loc16)) rc.setIndicatorDot(loc16, 255, 255, 255);
        
        if(rc.onTheMap(loc56) && isSeen(loc56)) rc.setIndicatorDot(loc56, 255, 255, 255);
        
        if(rc.onTheMap(loc64) && isSeen(loc64)) rc.setIndicatorDot(loc64, 255, 255, 255);
        
        if(rc.onTheMap(loc104) && isSeen(loc104)) rc.setIndicatorDot(loc104, 255, 255, 255);
        
        if(rc.onTheMap(loc15) && isSeen(loc15)) rc.setIndicatorDot(loc15, 255, 255, 255);
        
        if(rc.onTheMap(loc17) && isSeen(loc17)) rc.setIndicatorDot(loc17, 255, 255, 255);
        
        if(rc.onTheMap(loc45) && isSeen(loc45)) rc.setIndicatorDot(loc45, 255, 255, 255);
        
        if(rc.onTheMap(loc53) && isSeen(loc53)) rc.setIndicatorDot(loc53, 255, 255, 255);
        
        if(rc.onTheMap(loc67) && isSeen(loc67)) rc.setIndicatorDot(loc67, 255, 255, 255);
        
        if(rc.onTheMap(loc75) && isSeen(loc75)) rc.setIndicatorDot(loc75, 255, 255, 255);
        
        if(rc.onTheMap(loc103) && isSeen(loc103)) rc.setIndicatorDot(loc103, 255, 255, 255);
        
        if(rc.onTheMap(loc105) && isSeen(loc105)) rc.setIndicatorDot(loc105, 255, 255, 255);
        
        if(rc.onTheMap(loc24) && isSeen(loc24)) rc.setIndicatorDot(loc24, 255, 255, 255);
        
        if(rc.onTheMap(loc30) && isSeen(loc30)) rc.setIndicatorDot(loc30, 255, 255, 255);
        
        if(rc.onTheMap(loc90) && isSeen(loc90)) rc.setIndicatorDot(loc90, 255, 255, 255);
        
        if(rc.onTheMap(loc96) && isSeen(loc96)) rc.setIndicatorDot(loc96, 255, 255, 255);
        
        if(rc.onTheMap(loc14) && isSeen(loc14)) rc.setIndicatorDot(loc14, 255, 255, 255);
        
        if(rc.onTheMap(loc18) && isSeen(loc18)) rc.setIndicatorDot(loc18, 255, 255, 255);
        
        if(rc.onTheMap(loc34) && isSeen(loc34)) rc.setIndicatorDot(loc34, 255, 255, 255);
        
        if(rc.onTheMap(loc42) && isSeen(loc42)) rc.setIndicatorDot(loc42, 255, 255, 255);
        
        if(rc.onTheMap(loc78) && isSeen(loc78)) rc.setIndicatorDot(loc78, 255, 255, 255);
        
        if(rc.onTheMap(loc86) && isSeen(loc86)) rc.setIndicatorDot(loc86, 255, 255, 255);
        
        if(rc.onTheMap(loc102) && isSeen(loc102)) rc.setIndicatorDot(loc102, 255, 255, 255);
        
        if(rc.onTheMap(loc106) && isSeen(loc106)) rc.setIndicatorDot(loc106, 255, 255, 255);
        
        if(rc.onTheMap(loc5) && isSeen(loc5)) rc.setIndicatorDot(loc5, 255, 255, 255);
        
        if(rc.onTheMap(loc13) && isSeen(loc13)) rc.setIndicatorDot(loc13, 255, 255, 255);
        
        if(rc.onTheMap(loc19) && isSeen(loc19)) rc.setIndicatorDot(loc19, 255, 255, 255);
        
        if(rc.onTheMap(loc23) && isSeen(loc23)) rc.setIndicatorDot(loc23, 255, 255, 255);
        
        if(rc.onTheMap(loc31) && isSeen(loc31)) rc.setIndicatorDot(loc31, 255, 255, 255);
        
        if(rc.onTheMap(loc55) && isSeen(loc55)) rc.setIndicatorDot(loc55, 255, 255, 255);
        
        if(rc.onTheMap(loc65) && isSeen(loc65)) rc.setIndicatorDot(loc65, 255, 255, 255);
        
        if(rc.onTheMap(loc89) && isSeen(loc89)) rc.setIndicatorDot(loc89, 255, 255, 255);
        
        if(rc.onTheMap(loc97) && isSeen(loc97)) rc.setIndicatorDot(loc97, 255, 255, 255);
        
        if(rc.onTheMap(loc101) && isSeen(loc101)) rc.setIndicatorDot(loc101, 255, 255, 255);
        
        if(rc.onTheMap(loc107) && isSeen(loc107)) rc.setIndicatorDot(loc107, 255, 255, 255);
        
        if(rc.onTheMap(loc115) && isSeen(loc115)) rc.setIndicatorDot(loc115, 255, 255, 255);
        
    }

    public static void printPassibility() throws GameActionException {
        if(rc.onTheMap(loc60)) rc.setIndicatorDot(loc60, passability60, 0, 0);
        
        if(rc.onTheMap(loc49)) rc.setIndicatorDot(loc49, passability49, 0, 0);
        
        if(rc.onTheMap(loc59)) rc.setIndicatorDot(loc59, passability59, 0, 0);
        
        if(rc.onTheMap(loc61)) rc.setIndicatorDot(loc61, passability61, 0, 0);
        
        if(rc.onTheMap(loc71)) rc.setIndicatorDot(loc71, passability71, 0, 0);
        
        if(rc.onTheMap(loc48)) rc.setIndicatorDot(loc48, passability48, 0, 0);
        
        if(rc.onTheMap(loc50)) rc.setIndicatorDot(loc50, passability50, 0, 0);
        
        if(rc.onTheMap(loc70)) rc.setIndicatorDot(loc70, passability70, 0, 0);
        
        if(rc.onTheMap(loc72)) rc.setIndicatorDot(loc72, passability72, 0, 0);
        
        if(rc.onTheMap(loc38)) rc.setIndicatorDot(loc38, passability38, 0, 0);
        
        if(rc.onTheMap(loc58)) rc.setIndicatorDot(loc58, passability58, 0, 0);
        
        if(rc.onTheMap(loc62)) rc.setIndicatorDot(loc62, passability62, 0, 0);
        
        if(rc.onTheMap(loc82)) rc.setIndicatorDot(loc82, passability82, 0, 0);
        
        if(rc.onTheMap(loc37)) rc.setIndicatorDot(loc37, passability37, 0, 0);
        
        if(rc.onTheMap(loc39)) rc.setIndicatorDot(loc39, passability39, 0, 0);
        
        if(rc.onTheMap(loc47)) rc.setIndicatorDot(loc47, passability47, 0, 0);
        
        if(rc.onTheMap(loc51)) rc.setIndicatorDot(loc51, passability51, 0, 0);
        
        if(rc.onTheMap(loc69)) rc.setIndicatorDot(loc69, passability69, 0, 0);
        
        if(rc.onTheMap(loc73)) rc.setIndicatorDot(loc73, passability73, 0, 0);
        
        if(rc.onTheMap(loc81)) rc.setIndicatorDot(loc81, passability81, 0, 0);
        
        if(rc.onTheMap(loc83)) rc.setIndicatorDot(loc83, passability83, 0, 0);
        
        if(rc.onTheMap(loc36)) rc.setIndicatorDot(loc36, passability36, 0, 0);
        
        if(rc.onTheMap(loc40)) rc.setIndicatorDot(loc40, passability40, 0, 0);
        
        if(rc.onTheMap(loc80)) rc.setIndicatorDot(loc80, passability80, 0, 0);
        
        if(rc.onTheMap(loc84)) rc.setIndicatorDot(loc84, passability84, 0, 0);
        
        if(rc.onTheMap(loc27)) rc.setIndicatorDot(loc27, passability27, 0, 0);
        
        if(rc.onTheMap(loc57)) rc.setIndicatorDot(loc57, passability57, 0, 0);
        
        if(rc.onTheMap(loc63)) rc.setIndicatorDot(loc63, passability63, 0, 0);
        
        if(rc.onTheMap(loc93)) rc.setIndicatorDot(loc93, passability93, 0, 0);
        
        if(rc.onTheMap(loc26)) rc.setIndicatorDot(loc26, passability26, 0, 0);
        
        if(rc.onTheMap(loc28)) rc.setIndicatorDot(loc28, passability28, 0, 0);
        
        if(rc.onTheMap(loc46)) rc.setIndicatorDot(loc46, passability46, 0, 0);
        
        if(rc.onTheMap(loc52)) rc.setIndicatorDot(loc52, passability52, 0, 0);
        
        if(rc.onTheMap(loc68)) rc.setIndicatorDot(loc68, passability68, 0, 0);
        
        if(rc.onTheMap(loc74)) rc.setIndicatorDot(loc74, passability74, 0, 0);
        
        if(rc.onTheMap(loc92)) rc.setIndicatorDot(loc92, passability92, 0, 0);
        
        if(rc.onTheMap(loc94)) rc.setIndicatorDot(loc94, passability94, 0, 0);
        
        if(rc.onTheMap(loc25)) rc.setIndicatorDot(loc25, passability25, 0, 0);
        
        if(rc.onTheMap(loc29)) rc.setIndicatorDot(loc29, passability29, 0, 0);
        
        if(rc.onTheMap(loc35)) rc.setIndicatorDot(loc35, passability35, 0, 0);
        
        if(rc.onTheMap(loc41)) rc.setIndicatorDot(loc41, passability41, 0, 0);
        
        if(rc.onTheMap(loc79)) rc.setIndicatorDot(loc79, passability79, 0, 0);
        
        if(rc.onTheMap(loc85)) rc.setIndicatorDot(loc85, passability85, 0, 0);
        
        if(rc.onTheMap(loc91)) rc.setIndicatorDot(loc91, passability91, 0, 0);
        
        if(rc.onTheMap(loc95)) rc.setIndicatorDot(loc95, passability95, 0, 0);
        
        if(rc.onTheMap(loc16)) rc.setIndicatorDot(loc16, passability16, 0, 0);
        
        if(rc.onTheMap(loc56)) rc.setIndicatorDot(loc56, passability56, 0, 0);
        
        if(rc.onTheMap(loc64)) rc.setIndicatorDot(loc64, passability64, 0, 0);
        
        if(rc.onTheMap(loc104)) rc.setIndicatorDot(loc104, passability104, 0, 0);
        
        if(rc.onTheMap(loc15)) rc.setIndicatorDot(loc15, passability15, 0, 0);
        
        if(rc.onTheMap(loc17)) rc.setIndicatorDot(loc17, passability17, 0, 0);
        
        if(rc.onTheMap(loc45)) rc.setIndicatorDot(loc45, passability45, 0, 0);
        
        if(rc.onTheMap(loc53)) rc.setIndicatorDot(loc53, passability53, 0, 0);
        
        if(rc.onTheMap(loc67)) rc.setIndicatorDot(loc67, passability67, 0, 0);
        
        if(rc.onTheMap(loc75)) rc.setIndicatorDot(loc75, passability75, 0, 0);
        
        if(rc.onTheMap(loc103)) rc.setIndicatorDot(loc103, passability103, 0, 0);
        
        if(rc.onTheMap(loc105)) rc.setIndicatorDot(loc105, passability105, 0, 0);
        
        if(rc.onTheMap(loc24)) rc.setIndicatorDot(loc24, passability24, 0, 0);
        
        if(rc.onTheMap(loc30)) rc.setIndicatorDot(loc30, passability30, 0, 0);
        
        if(rc.onTheMap(loc90)) rc.setIndicatorDot(loc90, passability90, 0, 0);
        
        if(rc.onTheMap(loc96)) rc.setIndicatorDot(loc96, passability96, 0, 0);
        
        if(rc.onTheMap(loc14)) rc.setIndicatorDot(loc14, passability14, 0, 0);
        
        if(rc.onTheMap(loc18)) rc.setIndicatorDot(loc18, passability18, 0, 0);
        
        if(rc.onTheMap(loc34)) rc.setIndicatorDot(loc34, passability34, 0, 0);
        
        if(rc.onTheMap(loc42)) rc.setIndicatorDot(loc42, passability42, 0, 0);
        
        if(rc.onTheMap(loc78)) rc.setIndicatorDot(loc78, passability78, 0, 0);
        
        if(rc.onTheMap(loc86)) rc.setIndicatorDot(loc86, passability86, 0, 0);
        
        if(rc.onTheMap(loc102)) rc.setIndicatorDot(loc102, passability102, 0, 0);
        
        if(rc.onTheMap(loc106)) rc.setIndicatorDot(loc106, passability106, 0, 0);
        
        if(rc.onTheMap(loc5)) rc.setIndicatorDot(loc5, passability5, 0, 0);
        
        if(rc.onTheMap(loc13)) rc.setIndicatorDot(loc13, passability13, 0, 0);
        
        if(rc.onTheMap(loc19)) rc.setIndicatorDot(loc19, passability19, 0, 0);
        
        if(rc.onTheMap(loc23)) rc.setIndicatorDot(loc23, passability23, 0, 0);
        
        if(rc.onTheMap(loc31)) rc.setIndicatorDot(loc31, passability31, 0, 0);
        
        if(rc.onTheMap(loc55)) rc.setIndicatorDot(loc55, passability55, 0, 0);
        
        if(rc.onTheMap(loc65)) rc.setIndicatorDot(loc65, passability65, 0, 0);
        
        if(rc.onTheMap(loc89)) rc.setIndicatorDot(loc89, passability89, 0, 0);
        
        if(rc.onTheMap(loc97)) rc.setIndicatorDot(loc97, passability97, 0, 0);
        
        if(rc.onTheMap(loc101)) rc.setIndicatorDot(loc101, passability101, 0, 0);
        
        if(rc.onTheMap(loc107)) rc.setIndicatorDot(loc107, passability107, 0, 0);
        
        if(rc.onTheMap(loc115)) rc.setIndicatorDot(loc115, passability115, 0, 0);
        
    }

    

    public static void printDirt() throws GameActionException {
        if(rc.onTheMap(loc60) && dirtCount60 > 0) rc.setIndicatorDot(loc60, Math.min(dirtCount60*40, 255), 255, 255);
        
        if(rc.onTheMap(loc49) && dirtCount49 > 0) rc.setIndicatorDot(loc49, Math.min(dirtCount49*40, 255), 255, 255);
        
        if(rc.onTheMap(loc59) && dirtCount59 > 0) rc.setIndicatorDot(loc59, Math.min(dirtCount59*40, 255), 255, 255);
        
        if(rc.onTheMap(loc61) && dirtCount61 > 0) rc.setIndicatorDot(loc61, Math.min(dirtCount61*40, 255), 255, 255);
        
        if(rc.onTheMap(loc71) && dirtCount71 > 0) rc.setIndicatorDot(loc71, Math.min(dirtCount71*40, 255), 255, 255);
        
        if(rc.onTheMap(loc48) && dirtCount48 > 0) rc.setIndicatorDot(loc48, Math.min(dirtCount48*40, 255), 255, 255);
        
        if(rc.onTheMap(loc50) && dirtCount50 > 0) rc.setIndicatorDot(loc50, Math.min(dirtCount50*40, 255), 255, 255);
        
        if(rc.onTheMap(loc70) && dirtCount70 > 0) rc.setIndicatorDot(loc70, Math.min(dirtCount70*40, 255), 255, 255);
        
        if(rc.onTheMap(loc72) && dirtCount72 > 0) rc.setIndicatorDot(loc72, Math.min(dirtCount72*40, 255), 255, 255);
        
        if(rc.onTheMap(loc38) && dirtCount38 > 0) rc.setIndicatorDot(loc38, Math.min(dirtCount38*40, 255), 255, 255);
        
        if(rc.onTheMap(loc58) && dirtCount58 > 0) rc.setIndicatorDot(loc58, Math.min(dirtCount58*40, 255), 255, 255);
        
        if(rc.onTheMap(loc62) && dirtCount62 > 0) rc.setIndicatorDot(loc62, Math.min(dirtCount62*40, 255), 255, 255);
        
        if(rc.onTheMap(loc82) && dirtCount82 > 0) rc.setIndicatorDot(loc82, Math.min(dirtCount82*40, 255), 255, 255);
        
        if(rc.onTheMap(loc37) && dirtCount37 > 0) rc.setIndicatorDot(loc37, Math.min(dirtCount37*40, 255), 255, 255);
        
        if(rc.onTheMap(loc39) && dirtCount39 > 0) rc.setIndicatorDot(loc39, Math.min(dirtCount39*40, 255), 255, 255);
        
        if(rc.onTheMap(loc47) && dirtCount47 > 0) rc.setIndicatorDot(loc47, Math.min(dirtCount47*40, 255), 255, 255);
        
        if(rc.onTheMap(loc51) && dirtCount51 > 0) rc.setIndicatorDot(loc51, Math.min(dirtCount51*40, 255), 255, 255);
        
        if(rc.onTheMap(loc69) && dirtCount69 > 0) rc.setIndicatorDot(loc69, Math.min(dirtCount69*40, 255), 255, 255);
        
        if(rc.onTheMap(loc73) && dirtCount73 > 0) rc.setIndicatorDot(loc73, Math.min(dirtCount73*40, 255), 255, 255);
        
        if(rc.onTheMap(loc81) && dirtCount81 > 0) rc.setIndicatorDot(loc81, Math.min(dirtCount81*40, 255), 255, 255);
        
        if(rc.onTheMap(loc83) && dirtCount83 > 0) rc.setIndicatorDot(loc83, Math.min(dirtCount83*40, 255), 255, 255);
        
        if(rc.onTheMap(loc36) && dirtCount36 > 0) rc.setIndicatorDot(loc36, Math.min(dirtCount36*40, 255), 255, 255);
        
        if(rc.onTheMap(loc40) && dirtCount40 > 0) rc.setIndicatorDot(loc40, Math.min(dirtCount40*40, 255), 255, 255);
        
        if(rc.onTheMap(loc80) && dirtCount80 > 0) rc.setIndicatorDot(loc80, Math.min(dirtCount80*40, 255), 255, 255);
        
        if(rc.onTheMap(loc84) && dirtCount84 > 0) rc.setIndicatorDot(loc84, Math.min(dirtCount84*40, 255), 255, 255);
        
        if(rc.onTheMap(loc27) && dirtCount27 > 0) rc.setIndicatorDot(loc27, Math.min(dirtCount27*40, 255), 255, 255);
        
        if(rc.onTheMap(loc57) && dirtCount57 > 0) rc.setIndicatorDot(loc57, Math.min(dirtCount57*40, 255), 255, 255);
        
        if(rc.onTheMap(loc63) && dirtCount63 > 0) rc.setIndicatorDot(loc63, Math.min(dirtCount63*40, 255), 255, 255);
        
        if(rc.onTheMap(loc93) && dirtCount93 > 0) rc.setIndicatorDot(loc93, Math.min(dirtCount93*40, 255), 255, 255);
        
        if(rc.onTheMap(loc26) && dirtCount26 > 0) rc.setIndicatorDot(loc26, Math.min(dirtCount26*40, 255), 255, 255);
        
        if(rc.onTheMap(loc28) && dirtCount28 > 0) rc.setIndicatorDot(loc28, Math.min(dirtCount28*40, 255), 255, 255);
        
        if(rc.onTheMap(loc46) && dirtCount46 > 0) rc.setIndicatorDot(loc46, Math.min(dirtCount46*40, 255), 255, 255);
        
        if(rc.onTheMap(loc52) && dirtCount52 > 0) rc.setIndicatorDot(loc52, Math.min(dirtCount52*40, 255), 255, 255);
        
        if(rc.onTheMap(loc68) && dirtCount68 > 0) rc.setIndicatorDot(loc68, Math.min(dirtCount68*40, 255), 255, 255);
        
        if(rc.onTheMap(loc74) && dirtCount74 > 0) rc.setIndicatorDot(loc74, Math.min(dirtCount74*40, 255), 255, 255);
        
        if(rc.onTheMap(loc92) && dirtCount92 > 0) rc.setIndicatorDot(loc92, Math.min(dirtCount92*40, 255), 255, 255);
        
        if(rc.onTheMap(loc94) && dirtCount94 > 0) rc.setIndicatorDot(loc94, Math.min(dirtCount94*40, 255), 255, 255);
        
        if(rc.onTheMap(loc25) && dirtCount25 > 0) rc.setIndicatorDot(loc25, Math.min(dirtCount25*40, 255), 255, 255);
        
        if(rc.onTheMap(loc29) && dirtCount29 > 0) rc.setIndicatorDot(loc29, Math.min(dirtCount29*40, 255), 255, 255);
        
        if(rc.onTheMap(loc35) && dirtCount35 > 0) rc.setIndicatorDot(loc35, Math.min(dirtCount35*40, 255), 255, 255);
        
        if(rc.onTheMap(loc41) && dirtCount41 > 0) rc.setIndicatorDot(loc41, Math.min(dirtCount41*40, 255), 255, 255);
        
        if(rc.onTheMap(loc79) && dirtCount79 > 0) rc.setIndicatorDot(loc79, Math.min(dirtCount79*40, 255), 255, 255);
        
        if(rc.onTheMap(loc85) && dirtCount85 > 0) rc.setIndicatorDot(loc85, Math.min(dirtCount85*40, 255), 255, 255);
        
        if(rc.onTheMap(loc91) && dirtCount91 > 0) rc.setIndicatorDot(loc91, Math.min(dirtCount91*40, 255), 255, 255);
        
        if(rc.onTheMap(loc95) && dirtCount95 > 0) rc.setIndicatorDot(loc95, Math.min(dirtCount95*40, 255), 255, 255);
        
        if(rc.onTheMap(loc16) && dirtCount16 > 0) rc.setIndicatorDot(loc16, Math.min(dirtCount16*40, 255), 255, 255);
        
        if(rc.onTheMap(loc56) && dirtCount56 > 0) rc.setIndicatorDot(loc56, Math.min(dirtCount56*40, 255), 255, 255);
        
        if(rc.onTheMap(loc64) && dirtCount64 > 0) rc.setIndicatorDot(loc64, Math.min(dirtCount64*40, 255), 255, 255);
        
        if(rc.onTheMap(loc104) && dirtCount104 > 0) rc.setIndicatorDot(loc104, Math.min(dirtCount104*40, 255), 255, 255);
        
        if(rc.onTheMap(loc15) && dirtCount15 > 0) rc.setIndicatorDot(loc15, Math.min(dirtCount15*40, 255), 255, 255);
        
        if(rc.onTheMap(loc17) && dirtCount17 > 0) rc.setIndicatorDot(loc17, Math.min(dirtCount17*40, 255), 255, 255);
        
        if(rc.onTheMap(loc45) && dirtCount45 > 0) rc.setIndicatorDot(loc45, Math.min(dirtCount45*40, 255), 255, 255);
        
        if(rc.onTheMap(loc53) && dirtCount53 > 0) rc.setIndicatorDot(loc53, Math.min(dirtCount53*40, 255), 255, 255);
        
        if(rc.onTheMap(loc67) && dirtCount67 > 0) rc.setIndicatorDot(loc67, Math.min(dirtCount67*40, 255), 255, 255);
        
        if(rc.onTheMap(loc75) && dirtCount75 > 0) rc.setIndicatorDot(loc75, Math.min(dirtCount75*40, 255), 255, 255);
        
        if(rc.onTheMap(loc103) && dirtCount103 > 0) rc.setIndicatorDot(loc103, Math.min(dirtCount103*40, 255), 255, 255);
        
        if(rc.onTheMap(loc105) && dirtCount105 > 0) rc.setIndicatorDot(loc105, Math.min(dirtCount105*40, 255), 255, 255);
        
        if(rc.onTheMap(loc24) && dirtCount24 > 0) rc.setIndicatorDot(loc24, Math.min(dirtCount24*40, 255), 255, 255);
        
        if(rc.onTheMap(loc30) && dirtCount30 > 0) rc.setIndicatorDot(loc30, Math.min(dirtCount30*40, 255), 255, 255);
        
        if(rc.onTheMap(loc90) && dirtCount90 > 0) rc.setIndicatorDot(loc90, Math.min(dirtCount90*40, 255), 255, 255);
        
        if(rc.onTheMap(loc96) && dirtCount96 > 0) rc.setIndicatorDot(loc96, Math.min(dirtCount96*40, 255), 255, 255);
        
        if(rc.onTheMap(loc14) && dirtCount14 > 0) rc.setIndicatorDot(loc14, Math.min(dirtCount14*40, 255), 255, 255);
        
        if(rc.onTheMap(loc18) && dirtCount18 > 0) rc.setIndicatorDot(loc18, Math.min(dirtCount18*40, 255), 255, 255);
        
        if(rc.onTheMap(loc34) && dirtCount34 > 0) rc.setIndicatorDot(loc34, Math.min(dirtCount34*40, 255), 255, 255);
        
        if(rc.onTheMap(loc42) && dirtCount42 > 0) rc.setIndicatorDot(loc42, Math.min(dirtCount42*40, 255), 255, 255);
        
        if(rc.onTheMap(loc78) && dirtCount78 > 0) rc.setIndicatorDot(loc78, Math.min(dirtCount78*40, 255), 255, 255);
        
        if(rc.onTheMap(loc86) && dirtCount86 > 0) rc.setIndicatorDot(loc86, Math.min(dirtCount86*40, 255), 255, 255);
        
        if(rc.onTheMap(loc102) && dirtCount102 > 0) rc.setIndicatorDot(loc102, Math.min(dirtCount102*40, 255), 255, 255);
        
        if(rc.onTheMap(loc106) && dirtCount106 > 0) rc.setIndicatorDot(loc106, Math.min(dirtCount106*40, 255), 255, 255);
        
        if(rc.onTheMap(loc5) && dirtCount5 > 0) rc.setIndicatorDot(loc5, Math.min(dirtCount5*40, 255), 255, 255);
        
        if(rc.onTheMap(loc13) && dirtCount13 > 0) rc.setIndicatorDot(loc13, Math.min(dirtCount13*40, 255), 255, 255);
        
        if(rc.onTheMap(loc19) && dirtCount19 > 0) rc.setIndicatorDot(loc19, Math.min(dirtCount19*40, 255), 255, 255);
        
        if(rc.onTheMap(loc23) && dirtCount23 > 0) rc.setIndicatorDot(loc23, Math.min(dirtCount23*40, 255), 255, 255);
        
        if(rc.onTheMap(loc31) && dirtCount31 > 0) rc.setIndicatorDot(loc31, Math.min(dirtCount31*40, 255), 255, 255);
        
        if(rc.onTheMap(loc55) && dirtCount55 > 0) rc.setIndicatorDot(loc55, Math.min(dirtCount55*40, 255), 255, 255);
        
        if(rc.onTheMap(loc65) && dirtCount65 > 0) rc.setIndicatorDot(loc65, Math.min(dirtCount65*40, 255), 255, 255);
        
        if(rc.onTheMap(loc89) && dirtCount89 > 0) rc.setIndicatorDot(loc89, Math.min(dirtCount89*40, 255), 255, 255);
        
        if(rc.onTheMap(loc97) && dirtCount97 > 0) rc.setIndicatorDot(loc97, Math.min(dirtCount97*40, 255), 255, 255);
        
        if(rc.onTheMap(loc101) && dirtCount101 > 0) rc.setIndicatorDot(loc101, Math.min(dirtCount101*40, 255), 255, 255);
        
        if(rc.onTheMap(loc107) && dirtCount107 > 0) rc.setIndicatorDot(loc107, Math.min(dirtCount107*40, 255), 255, 255);
        
        if(rc.onTheMap(loc115) && dirtCount115 > 0) rc.setIndicatorDot(loc115, Math.min(dirtCount115*40, 255), 255, 255);
        
    }

    
    public static void countAdjacentDirt() throws GameActionException {

        // TODO: Can be optimized if we remove the "0 +"
            dirtCount60 = 0
                        + passability70
                        + passability59
                        + passability48
                        + passability71
                        + passability60
                        + passability49
                        + passability72
                        + passability61
                        + passability50;
            //if(dirtCount60 > 0 && map60 != null) rc.setIndicatorDot(loc60, Math.min(dirtCount60*40, 255),0,0);
            dirtCount49 = 0
                        + passability59
                        + passability48
                        + passability37
                        + passability60
                        + passability49
                        + passability38
                        + passability61
                        + passability50
                        + passability39;
            //if(dirtCount49 > 0 && map49 != null) rc.setIndicatorDot(loc49, Math.min(dirtCount49*40, 255),0,0);
            dirtCount59 = 0
                        + passability69
                        + passability58
                        + passability47
                        + passability70
                        + passability59
                        + passability48
                        + passability71
                        + passability60
                        + passability49;
            //if(dirtCount59 > 0 && map59 != null) rc.setIndicatorDot(loc59, Math.min(dirtCount59*40, 255),0,0);
            dirtCount61 = 0
                        + passability71
                        + passability60
                        + passability49
                        + passability72
                        + passability61
                        + passability50
                        + passability73
                        + passability62
                        + passability51;
            //if(dirtCount61 > 0 && map61 != null) rc.setIndicatorDot(loc61, Math.min(dirtCount61*40, 255),0,0);
            dirtCount71 = 0
                        + passability81
                        + passability70
                        + passability59
                        + passability82
                        + passability71
                        + passability60
                        + passability83
                        + passability72
                        + passability61;
            //if(dirtCount71 > 0 && map71 != null) rc.setIndicatorDot(loc71, Math.min(dirtCount71*40, 255),0,0);
            dirtCount48 = 0
                        + passability58
                        + passability47
                        + passability36
                        + passability59
                        + passability48
                        + passability37
                        + passability60
                        + passability49
                        + passability38;
            //if(dirtCount48 > 0 && map48 != null) rc.setIndicatorDot(loc48, Math.min(dirtCount48*40, 255),0,0);
            dirtCount50 = 0
                        + passability60
                        + passability49
                        + passability38
                        + passability61
                        + passability50
                        + passability39
                        + passability62
                        + passability51
                        + passability40;
            //if(dirtCount50 > 0 && map50 != null) rc.setIndicatorDot(loc50, Math.min(dirtCount50*40, 255),0,0);
            dirtCount70 = 0
                        + passability80
                        + passability69
                        + passability58
                        + passability81
                        + passability70
                        + passability59
                        + passability82
                        + passability71
                        + passability60;
            //if(dirtCount70 > 0 && map70 != null) rc.setIndicatorDot(loc70, Math.min(dirtCount70*40, 255),0,0);
            dirtCount72 = 0
                        + passability82
                        + passability71
                        + passability60
                        + passability83
                        + passability72
                        + passability61
                        + passability84
                        + passability73
                        + passability62;
            //if(dirtCount72 > 0 && map72 != null) rc.setIndicatorDot(loc72, Math.min(dirtCount72*40, 255),0,0);
            dirtCount38 = 0
                        + passability48
                        + passability37
                        + passability26
                        + passability49
                        + passability38
                        + passability27
                        + passability50
                        + passability39
                        + passability28;
            //if(dirtCount38 > 0 && map38 != null) rc.setIndicatorDot(loc38, Math.min(dirtCount38*40, 255),0,0);
            dirtCount58 = 0
                        + passability68
                        + passability57
                        + passability46
                        + passability69
                        + passability58
                        + passability47
                        + passability70
                        + passability59
                        + passability48;
            //if(dirtCount58 > 0 && map58 != null) rc.setIndicatorDot(loc58, Math.min(dirtCount58*40, 255),0,0);
            dirtCount62 = 0
                        + passability72
                        + passability61
                        + passability50
                        + passability73
                        + passability62
                        + passability51
                        + passability74
                        + passability63
                        + passability52;
            //if(dirtCount62 > 0 && map62 != null) rc.setIndicatorDot(loc62, Math.min(dirtCount62*40, 255),0,0);
            dirtCount82 = 0
                        + passability92
                        + passability81
                        + passability70
                        + passability93
                        + passability82
                        + passability71
                        + passability94
                        + passability83
                        + passability72;
            //if(dirtCount82 > 0 && map82 != null) rc.setIndicatorDot(loc82, Math.min(dirtCount82*40, 255),0,0);
            dirtCount37 = 0
                        + passability47
                        + passability36
                        + passability25
                        + passability48
                        + passability37
                        + passability26
                        + passability49
                        + passability38
                        + passability27;
            //if(dirtCount37 > 0 && map37 != null) rc.setIndicatorDot(loc37, Math.min(dirtCount37*40, 255),0,0);
            dirtCount39 = 0
                        + passability49
                        + passability38
                        + passability27
                        + passability50
                        + passability39
                        + passability28
                        + passability51
                        + passability40
                        + passability29;
            //if(dirtCount39 > 0 && map39 != null) rc.setIndicatorDot(loc39, Math.min(dirtCount39*40, 255),0,0);
            dirtCount47 = 0
                        + passability57
                        + passability46
                        + passability35
                        + passability58
                        + passability47
                        + passability36
                        + passability59
                        + passability48
                        + passability37;
            //if(dirtCount47 > 0 && map47 != null) rc.setIndicatorDot(loc47, Math.min(dirtCount47*40, 255),0,0);
            dirtCount51 = 0
                        + passability61
                        + passability50
                        + passability39
                        + passability62
                        + passability51
                        + passability40
                        + passability63
                        + passability52
                        + passability41;
            //if(dirtCount51 > 0 && map51 != null) rc.setIndicatorDot(loc51, Math.min(dirtCount51*40, 255),0,0);
            dirtCount69 = 0
                        + passability79
                        + passability68
                        + passability57
                        + passability80
                        + passability69
                        + passability58
                        + passability81
                        + passability70
                        + passability59;
            //if(dirtCount69 > 0 && map69 != null) rc.setIndicatorDot(loc69, Math.min(dirtCount69*40, 255),0,0);
            dirtCount73 = 0
                        + passability83
                        + passability72
                        + passability61
                        + passability84
                        + passability73
                        + passability62
                        + passability85
                        + passability74
                        + passability63;
            //if(dirtCount73 > 0 && map73 != null) rc.setIndicatorDot(loc73, Math.min(dirtCount73*40, 255),0,0);
            dirtCount81 = 0
                        + passability91
                        + passability80
                        + passability69
                        + passability92
                        + passability81
                        + passability70
                        + passability93
                        + passability82
                        + passability71;
            //if(dirtCount81 > 0 && map81 != null) rc.setIndicatorDot(loc81, Math.min(dirtCount81*40, 255),0,0);
            dirtCount83 = 0
                        + passability93
                        + passability82
                        + passability71
                        + passability94
                        + passability83
                        + passability72
                        + passability95
                        + passability84
                        + passability73;
            //if(dirtCount83 > 0 && map83 != null) rc.setIndicatorDot(loc83, Math.min(dirtCount83*40, 255),0,0);
            dirtCount36 = 0
                        + passability46
                        + passability35
                        + passability24
                        + passability47
                        + passability36
                        + passability25
                        + passability48
                        + passability37
                        + passability26;
            //if(dirtCount36 > 0 && map36 != null) rc.setIndicatorDot(loc36, Math.min(dirtCount36*40, 255),0,0);
            dirtCount40 = 0
                        + passability50
                        + passability39
                        + passability28
                        + passability51
                        + passability40
                        + passability29
                        + passability52
                        + passability41
                        + passability30;
            //if(dirtCount40 > 0 && map40 != null) rc.setIndicatorDot(loc40, Math.min(dirtCount40*40, 255),0,0);
            dirtCount80 = 0
                        + passability90
                        + passability79
                        + passability68
                        + passability91
                        + passability80
                        + passability69
                        + passability92
                        + passability81
                        + passability70;
            //if(dirtCount80 > 0 && map80 != null) rc.setIndicatorDot(loc80, Math.min(dirtCount80*40, 255),0,0);
            dirtCount84 = 0
                        + passability94
                        + passability83
                        + passability72
                        + passability95
                        + passability84
                        + passability73
                        + passability96
                        + passability85
                        + passability74;
            //if(dirtCount84 > 0 && map84 != null) rc.setIndicatorDot(loc84, Math.min(dirtCount84*40, 255),0,0);
            dirtCount27 = 0
                        + passability37
                        + passability26
                        + passability15
                        + passability38
                        + passability27
                        + passability16
                        + passability39
                        + passability28
                        + passability17;
            //if(dirtCount27 > 0 && map27 != null) rc.setIndicatorDot(loc27, Math.min(dirtCount27*40, 255),0,0);
            dirtCount57 = 0
                        + passability67
                        + passability56
                        + passability45
                        + passability68
                        + passability57
                        + passability46
                        + passability69
                        + passability58
                        + passability47;
            //if(dirtCount57 > 0 && map57 != null) rc.setIndicatorDot(loc57, Math.min(dirtCount57*40, 255),0,0);
            dirtCount63 = 0
                        + passability73
                        + passability62
                        + passability51
                        + passability74
                        + passability63
                        + passability52
                        + passability75
                        + passability64
                        + passability53;
            //if(dirtCount63 > 0 && map63 != null) rc.setIndicatorDot(loc63, Math.min(dirtCount63*40, 255),0,0);
            dirtCount93 = 0
                        + passability103
                        + passability92
                        + passability81
                        + passability104
                        + passability93
                        + passability82
                        + passability105
                        + passability94
                        + passability83;
            //if(dirtCount93 > 0 && map93 != null) rc.setIndicatorDot(loc93, Math.min(dirtCount93*40, 255),0,0);
            dirtCount26 = 0
                        + passability36
                        + passability25
                        + passability14
                        + passability37
                        + passability26
                        + passability15
                        + passability38
                        + passability27
                        + passability16;
            //if(dirtCount26 > 0 && map26 != null) rc.setIndicatorDot(loc26, Math.min(dirtCount26*40, 255),0,0);
            dirtCount28 = 0
                        + passability38
                        + passability27
                        + passability16
                        + passability39
                        + passability28
                        + passability17
                        + passability40
                        + passability29
                        + passability18;
            //if(dirtCount28 > 0 && map28 != null) rc.setIndicatorDot(loc28, Math.min(dirtCount28*40, 255),0,0);
            dirtCount46 = 0
                        + passability56
                        + passability45
                        + passability34
                        + passability57
                        + passability46
                        + passability35
                        + passability58
                        + passability47
                        + passability36;
            //if(dirtCount46 > 0 && map46 != null) rc.setIndicatorDot(loc46, Math.min(dirtCount46*40, 255),0,0);
            dirtCount52 = 0
                        + passability62
                        + passability51
                        + passability40
                        + passability63
                        + passability52
                        + passability41
                        + passability64
                        + passability53
                        + passability42;
            //if(dirtCount52 > 0 && map52 != null) rc.setIndicatorDot(loc52, Math.min(dirtCount52*40, 255),0,0);
            dirtCount68 = 0
                        + passability78
                        + passability67
                        + passability56
                        + passability79
                        + passability68
                        + passability57
                        + passability80
                        + passability69
                        + passability58;
            //if(dirtCount68 > 0 && map68 != null) rc.setIndicatorDot(loc68, Math.min(dirtCount68*40, 255),0,0);
            dirtCount74 = 0
                        + passability84
                        + passability73
                        + passability62
                        + passability85
                        + passability74
                        + passability63
                        + passability86
                        + passability75
                        + passability64;
            //if(dirtCount74 > 0 && map74 != null) rc.setIndicatorDot(loc74, Math.min(dirtCount74*40, 255),0,0);
            dirtCount92 = 0
                        + passability102
                        + passability91
                        + passability80
                        + passability103
                        + passability92
                        + passability81
                        + passability104
                        + passability93
                        + passability82;
            //if(dirtCount92 > 0 && map92 != null) rc.setIndicatorDot(loc92, Math.min(dirtCount92*40, 255),0,0);
            dirtCount94 = 0
                        + passability104
                        + passability93
                        + passability82
                        + passability105
                        + passability94
                        + passability83
                        + passability106
                        + passability95
                        + passability84;
            //if(dirtCount94 > 0 && map94 != null) rc.setIndicatorDot(loc94, Math.min(dirtCount94*40, 255),0,0);
            dirtCount25 = 0
                        + passability35
                        + passability24
                        + passability13
                        + passability36
                        + passability25
                        + passability14
                        + passability37
                        + passability26
                        + passability15;
            //if(dirtCount25 > 0 && map25 != null) rc.setIndicatorDot(loc25, Math.min(dirtCount25*40, 255),0,0);
            dirtCount29 = 0
                        + passability39
                        + passability28
                        + passability17
                        + passability40
                        + passability29
                        + passability18
                        + passability41
                        + passability30
                        + passability19;
            //if(dirtCount29 > 0 && map29 != null) rc.setIndicatorDot(loc29, Math.min(dirtCount29*40, 255),0,0);
            dirtCount35 = 0
                        + passability45
                        + passability34
                        + passability23
                        + passability46
                        + passability35
                        + passability24
                        + passability47
                        + passability36
                        + passability25;
            //if(dirtCount35 > 0 && map35 != null) rc.setIndicatorDot(loc35, Math.min(dirtCount35*40, 255),0,0);
            dirtCount41 = 0
                        + passability51
                        + passability40
                        + passability29
                        + passability52
                        + passability41
                        + passability30
                        + passability53
                        + passability42
                        + passability31;
            //if(dirtCount41 > 0 && map41 != null) rc.setIndicatorDot(loc41, Math.min(dirtCount41*40, 255),0,0);
            dirtCount79 = 0
                        + passability89
                        + passability78
                        + passability67
                        + passability90
                        + passability79
                        + passability68
                        + passability91
                        + passability80
                        + passability69;
            //if(dirtCount79 > 0 && map79 != null) rc.setIndicatorDot(loc79, Math.min(dirtCount79*40, 255),0,0);
            dirtCount85 = 0
                        + passability95
                        + passability84
                        + passability73
                        + passability96
                        + passability85
                        + passability74
                        + passability97
                        + passability86
                        + passability75;
            //if(dirtCount85 > 0 && map85 != null) rc.setIndicatorDot(loc85, Math.min(dirtCount85*40, 255),0,0);
            dirtCount91 = 0
                        + passability101
                        + passability90
                        + passability79
                        + passability102
                        + passability91
                        + passability80
                        + passability103
                        + passability92
                        + passability81;
            //if(dirtCount91 > 0 && map91 != null) rc.setIndicatorDot(loc91, Math.min(dirtCount91*40, 255),0,0);
            dirtCount95 = 0
                        + passability105
                        + passability94
                        + passability83
                        + passability106
                        + passability95
                        + passability84
                        + passability107
                        + passability96
                        + passability85;
            //if(dirtCount95 > 0 && map95 != null) rc.setIndicatorDot(loc95, Math.min(dirtCount95*40, 255),0,0);
            dirtCount16 = 0
                        + passability26
                        + passability15
                        + passability27
                        + passability16
                        + passability5
                        + passability28
                        + passability17;
            //if(dirtCount16 > 0 && map16 != null) rc.setIndicatorDot(loc16, Math.min(dirtCount16*40, 255),0,0);
            dirtCount56 = 0
                        + passability55
                        + passability67
                        + passability56
                        + passability45
                        + passability68
                        + passability57
                        + passability46;
            //if(dirtCount56 > 0 && map56 != null) rc.setIndicatorDot(loc56, Math.min(dirtCount56*40, 255),0,0);
            dirtCount64 = 0
                        + passability74
                        + passability63
                        + passability52
                        + passability75
                        + passability64
                        + passability53
                        + passability65;
            //if(dirtCount64 > 0 && map64 != null) rc.setIndicatorDot(loc64, Math.min(dirtCount64*40, 255),0,0);
            dirtCount104 = 0
                        + passability103
                        + passability92
                        + passability115
                        + passability104
                        + passability93
                        + passability105
                        + passability94;
            //if(dirtCount104 > 0 && map104 != null) rc.setIndicatorDot(loc104, Math.min(dirtCount104*40, 255),0,0);
            dirtCount15 = 0
                        + passability25
                        + passability14
                        + passability26
                        + passability15
                        + passability27
                        + passability16
                        + passability5;
            //if(dirtCount15 > 0 && map15 != null) rc.setIndicatorDot(loc15, Math.min(dirtCount15*40, 255),0,0);
            dirtCount17 = 0
                        + passability27
                        + passability16
                        + passability5
                        + passability28
                        + passability17
                        + passability29
                        + passability18;
            //if(dirtCount17 > 0 && map17 != null) rc.setIndicatorDot(loc17, Math.min(dirtCount17*40, 255),0,0);
            dirtCount45 = 0
                        + passability55
                        + passability56
                        + passability45
                        + passability34
                        + passability57
                        + passability46
                        + passability35;
            //if(dirtCount45 > 0 && map45 != null) rc.setIndicatorDot(loc45, Math.min(dirtCount45*40, 255),0,0);
            dirtCount53 = 0
                        + passability63
                        + passability52
                        + passability41
                        + passability64
                        + passability53
                        + passability42
                        + passability65;
            //if(dirtCount53 > 0 && map53 != null) rc.setIndicatorDot(loc53, Math.min(dirtCount53*40, 255),0,0);
            dirtCount67 = 0
                        + passability55
                        + passability78
                        + passability67
                        + passability56
                        + passability79
                        + passability68
                        + passability57;
            //if(dirtCount67 > 0 && map67 != null) rc.setIndicatorDot(loc67, Math.min(dirtCount67*40, 255),0,0);
            dirtCount75 = 0
                        + passability85
                        + passability74
                        + passability63
                        + passability86
                        + passability75
                        + passability64
                        + passability65;
            //if(dirtCount75 > 0 && map75 != null) rc.setIndicatorDot(loc75, Math.min(dirtCount75*40, 255),0,0);
            dirtCount103 = 0
                        + passability102
                        + passability91
                        + passability103
                        + passability92
                        + passability115
                        + passability104
                        + passability93;
            //if(dirtCount103 > 0 && map103 != null) rc.setIndicatorDot(loc103, Math.min(dirtCount103*40, 255),0,0);
            dirtCount105 = 0
                        + passability115
                        + passability104
                        + passability93
                        + passability105
                        + passability94
                        + passability106
                        + passability95;
            //if(dirtCount105 > 0 && map105 != null) rc.setIndicatorDot(loc105, Math.min(dirtCount105*40, 255),0,0);
            dirtCount24 = 0
                        + passability34
                        + passability23
                        + passability35
                        + passability24
                        + passability13
                        + passability36
                        + passability25
                        + passability14;
            //if(dirtCount24 > 0 && map24 != null) rc.setIndicatorDot(loc24, Math.min(dirtCount24*40, 255),0,0);
            dirtCount30 = 0
                        + passability40
                        + passability29
                        + passability18
                        + passability41
                        + passability30
                        + passability19
                        + passability42
                        + passability31;
            //if(dirtCount30 > 0 && map30 != null) rc.setIndicatorDot(loc30, Math.min(dirtCount30*40, 255),0,0);
            dirtCount90 = 0
                        + passability89
                        + passability78
                        + passability101
                        + passability90
                        + passability79
                        + passability102
                        + passability91
                        + passability80;
            //if(dirtCount90 > 0 && map90 != null) rc.setIndicatorDot(loc90, Math.min(dirtCount90*40, 255),0,0);
            dirtCount96 = 0
                        + passability106
                        + passability95
                        + passability84
                        + passability107
                        + passability96
                        + passability85
                        + passability97
                        + passability86;
            //if(dirtCount96 > 0 && map96 != null) rc.setIndicatorDot(loc96, Math.min(dirtCount96*40, 255),0,0);
            dirtCount14 = 0
                        + passability24
                        + passability13
                        + passability25
                        + passability14
                        + passability26
                        + passability15;
            //if(dirtCount14 > 0 && map14 != null) rc.setIndicatorDot(loc14, Math.min(dirtCount14*40, 255),0,0);
            dirtCount18 = 0
                        + passability28
                        + passability17
                        + passability29
                        + passability18
                        + passability30
                        + passability19;
            //if(dirtCount18 > 0 && map18 != null) rc.setIndicatorDot(loc18, Math.min(dirtCount18*40, 255),0,0);
            dirtCount34 = 0
                        + passability45
                        + passability34
                        + passability23
                        + passability46
                        + passability35
                        + passability24;
            //if(dirtCount34 > 0 && map34 != null) rc.setIndicatorDot(loc34, Math.min(dirtCount34*40, 255),0,0);
            dirtCount42 = 0
                        + passability52
                        + passability41
                        + passability30
                        + passability53
                        + passability42
                        + passability31;
            //if(dirtCount42 > 0 && map42 != null) rc.setIndicatorDot(loc42, Math.min(dirtCount42*40, 255),0,0);
            dirtCount78 = 0
                        + passability89
                        + passability78
                        + passability67
                        + passability90
                        + passability79
                        + passability68;
            //if(dirtCount78 > 0 && map78 != null) rc.setIndicatorDot(loc78, Math.min(dirtCount78*40, 255),0,0);
            dirtCount86 = 0
                        + passability96
                        + passability85
                        + passability74
                        + passability97
                        + passability86
                        + passability75;
            //if(dirtCount86 > 0 && map86 != null) rc.setIndicatorDot(loc86, Math.min(dirtCount86*40, 255),0,0);
            dirtCount102 = 0
                        + passability101
                        + passability90
                        + passability102
                        + passability91
                        + passability103
                        + passability92;
            //if(dirtCount102 > 0 && map102 != null) rc.setIndicatorDot(loc102, Math.min(dirtCount102*40, 255),0,0);
            dirtCount106 = 0
                        + passability105
                        + passability94
                        + passability106
                        + passability95
                        + passability107
                        + passability96;
            //if(dirtCount106 > 0 && map106 != null) rc.setIndicatorDot(loc106, Math.min(dirtCount106*40, 255),0,0);
            dirtCount5 = 0
                        + passability15
                        + passability16
                        + passability5
                        + passability17;
            //if(dirtCount5 > 0 && map5 != null) rc.setIndicatorDot(loc5, Math.min(dirtCount5*40, 255),0,0);
            dirtCount13 = 0
                        + passability23
                        + passability24
                        + passability13
                        + passability25
                        + passability14;
            //if(dirtCount13 > 0 && map13 != null) rc.setIndicatorDot(loc13, Math.min(dirtCount13*40, 255),0,0);
            dirtCount19 = 0
                        + passability29
                        + passability18
                        + passability30
                        + passability19
                        + passability31;
            //if(dirtCount19 > 0 && map19 != null) rc.setIndicatorDot(loc19, Math.min(dirtCount19*40, 255),0,0);
            dirtCount23 = 0
                        + passability34
                        + passability23
                        + passability35
                        + passability24
                        + passability13;
            //if(dirtCount23 > 0 && map23 != null) rc.setIndicatorDot(loc23, Math.min(dirtCount23*40, 255),0,0);
            dirtCount31 = 0
                        + passability41
                        + passability30
                        + passability19
                        + passability42
                        + passability31;
            //if(dirtCount31 > 0 && map31 != null) rc.setIndicatorDot(loc31, Math.min(dirtCount31*40, 255),0,0);
            dirtCount55 = 0
                        + passability55
                        + passability67
                        + passability56
                        + passability45;
            //if(dirtCount55 > 0 && map55 != null) rc.setIndicatorDot(loc55, Math.min(dirtCount55*40, 255),0,0);
            dirtCount65 = 0
                        + passability75
                        + passability64
                        + passability53
                        + passability65;
            //if(dirtCount65 > 0 && map65 != null) rc.setIndicatorDot(loc65, Math.min(dirtCount65*40, 255),0,0);
            dirtCount89 = 0
                        + passability89
                        + passability78
                        + passability101
                        + passability90
                        + passability79;
            //if(dirtCount89 > 0 && map89 != null) rc.setIndicatorDot(loc89, Math.min(dirtCount89*40, 255),0,0);
            dirtCount97 = 0
                        + passability107
                        + passability96
                        + passability85
                        + passability97
                        + passability86;
            //if(dirtCount97 > 0 && map97 != null) rc.setIndicatorDot(loc97, Math.min(dirtCount97*40, 255),0,0);
            dirtCount101 = 0
                        + passability89
                        + passability101
                        + passability90
                        + passability102
                        + passability91;
            //if(dirtCount101 > 0 && map101 != null) rc.setIndicatorDot(loc101, Math.min(dirtCount101*40, 255),0,0);
            dirtCount107 = 0
                        + passability106
                        + passability95
                        + passability107
                        + passability96
                        + passability97;
            //if(dirtCount107 > 0 && map107 != null) rc.setIndicatorDot(loc107, Math.min(dirtCount107*40, 255),0,0);
            dirtCount115 = 0
                        + passability103
                        + passability115
                        + passability104
                        + passability105;
            //if(dirtCount115 > 0 && map115 != null) rc.setIndicatorDot(loc115, Math.min(dirtCount115*40, 255),0,0);
    }

    public static int getDirtCount(MapLocation loc) {
        int dx = loc.x - rc.getLocation().x;
        int dy = loc.y - rc.getLocation().y;

        Direction bestDir = null;
        int val = 0;
        switch(dx) {
        case -5:
            switch(dy) {
            case -5:
                    return dirtCount110;
            case -4:
                    return dirtCount99;
            case -3:
                    return dirtCount88;
            case -2:
                    return dirtCount77;
            case -1:
                    return dirtCount66;
            case 0:
                    return dirtCount55;
            case 1:
                    return dirtCount44;
            case 2:
                    return dirtCount33;
            case 3:
                    return dirtCount22;
            case 4:
                    return dirtCount11;
            case 5:
                    return dirtCount0;
            
            }
            break;
        case -4:
            switch(dy) {
            case -5:
                    return dirtCount111;
            case -4:
                    return dirtCount100;
            case -3:
                    return dirtCount89;
            case -2:
                    return dirtCount78;
            case -1:
                    return dirtCount67;
            case 0:
                    return dirtCount56;
            case 1:
                    return dirtCount45;
            case 2:
                    return dirtCount34;
            case 3:
                    return dirtCount23;
            case 4:
                    return dirtCount12;
            case 5:
                    return dirtCount1;
            
            }
            break;
        case -3:
            switch(dy) {
            case -5:
                    return dirtCount112;
            case -4:
                    return dirtCount101;
            case -3:
                    return dirtCount90;
            case -2:
                    return dirtCount79;
            case -1:
                    return dirtCount68;
            case 0:
                    return dirtCount57;
            case 1:
                    return dirtCount46;
            case 2:
                    return dirtCount35;
            case 3:
                    return dirtCount24;
            case 4:
                    return dirtCount13;
            case 5:
                    return dirtCount2;
            
            }
            break;
        case -2:
            switch(dy) {
            case -5:
                    return dirtCount113;
            case -4:
                    return dirtCount102;
            case -3:
                    return dirtCount91;
            case -2:
                    return dirtCount80;
            case -1:
                    return dirtCount69;
            case 0:
                    return dirtCount58;
            case 1:
                    return dirtCount47;
            case 2:
                    return dirtCount36;
            case 3:
                    return dirtCount25;
            case 4:
                    return dirtCount14;
            case 5:
                    return dirtCount3;
            
            }
            break;
        case -1:
            switch(dy) {
            case -5:
                    return dirtCount114;
            case -4:
                    return dirtCount103;
            case -3:
                    return dirtCount92;
            case -2:
                    return dirtCount81;
            case -1:
                    return dirtCount70;
            case 0:
                    return dirtCount59;
            case 1:
                    return dirtCount48;
            case 2:
                    return dirtCount37;
            case 3:
                    return dirtCount26;
            case 4:
                    return dirtCount15;
            case 5:
                    return dirtCount4;
            
            }
            break;
        case 0:
            switch(dy) {
            case -5:
                    return dirtCount115;
            case -4:
                    return dirtCount104;
            case -3:
                    return dirtCount93;
            case -2:
                    return dirtCount82;
            case -1:
                    return dirtCount71;
            case 0:
                    return dirtCount60;
            case 1:
                    return dirtCount49;
            case 2:
                    return dirtCount38;
            case 3:
                    return dirtCount27;
            case 4:
                    return dirtCount16;
            case 5:
                    return dirtCount5;
            
            }
            break;
        case 1:
            switch(dy) {
            case -5:
                    return dirtCount116;
            case -4:
                    return dirtCount105;
            case -3:
                    return dirtCount94;
            case -2:
                    return dirtCount83;
            case -1:
                    return dirtCount72;
            case 0:
                    return dirtCount61;
            case 1:
                    return dirtCount50;
            case 2:
                    return dirtCount39;
            case 3:
                    return dirtCount28;
            case 4:
                    return dirtCount17;
            case 5:
                    return dirtCount6;
            
            }
            break;
        case 2:
            switch(dy) {
            case -5:
                    return dirtCount117;
            case -4:
                    return dirtCount106;
            case -3:
                    return dirtCount95;
            case -2:
                    return dirtCount84;
            case -1:
                    return dirtCount73;
            case 0:
                    return dirtCount62;
            case 1:
                    return dirtCount51;
            case 2:
                    return dirtCount40;
            case 3:
                    return dirtCount29;
            case 4:
                    return dirtCount18;
            case 5:
                    return dirtCount7;
            
            }
            break;
        case 3:
            switch(dy) {
            case -5:
                    return dirtCount118;
            case -4:
                    return dirtCount107;
            case -3:
                    return dirtCount96;
            case -2:
                    return dirtCount85;
            case -1:
                    return dirtCount74;
            case 0:
                    return dirtCount63;
            case 1:
                    return dirtCount52;
            case 2:
                    return dirtCount41;
            case 3:
                    return dirtCount30;
            case 4:
                    return dirtCount19;
            case 5:
                    return dirtCount8;
            
            }
            break;
        case 4:
            switch(dy) {
            case -5:
                    return dirtCount119;
            case -4:
                    return dirtCount108;
            case -3:
                    return dirtCount97;
            case -2:
                    return dirtCount86;
            case -1:
                    return dirtCount75;
            case 0:
                    return dirtCount64;
            case 1:
                    return dirtCount53;
            case 2:
                    return dirtCount42;
            case 3:
                    return dirtCount31;
            case 4:
                    return dirtCount20;
            case 5:
                    return dirtCount9;
            
            }
            break;
        case 5:
            switch(dy) {
            case -5:
                    return dirtCount120;
            case -4:
                    return dirtCount109;
            case -3:
                    return dirtCount98;
            case -2:
                    return dirtCount87;
            case -1:
                    return dirtCount76;
            case 0:
                    return dirtCount65;
            case 1:
                    return dirtCount54;
            case 2:
                    return dirtCount43;
            case 3:
                    return dirtCount32;
            case 4:
                    return dirtCount21;
            case 5:
                    return dirtCount10;
            
            }
            break;
        
        }

        return 0;
    }


    public static boolean blockingHole() {
                if(dirtCount70 >= 1000000) return true;
                if(dirtCount59 >= 1000000) return true;
                if(dirtCount48 >= 1000000) return true;
                if(dirtCount71 >= 1000000) return true;
                if(dirtCount60 >= 1000000) return true;
                if(dirtCount49 >= 1000000) return true;
                if(dirtCount72 >= 1000000) return true;
                if(dirtCount61 >= 1000000) return true;
                if(dirtCount50 >= 1000000) return true;;
        return false;
    }

    


    /*
        Computes the best direction to any location within range
    */
    public static void computeDists() throws GameActionException {

        

        
            
            
        

        // (0, 1)
        
        value49 = value60;
        dir49 = Direction.NORTH;
        
        
        value49 += 10 + dirtCount49*20;
        
        
        
            
            
        

        // (-1, 0)
        if (value60 > value49) {
            
        value59 = value49;
        dir59 = dir49;
        } else {
            
        value59 = value60;
        dir59 = Direction.WEST;
        }
        
        
        value59 += 10 + dirtCount59*20;
        
        
        
            
            
        

        // (1, 0)
        if (value60 > value49) {
            
        value61 = value49;
        dir61 = dir49;
        } else {
            
        value61 = value60;
        dir61 = Direction.EAST;
        }
        
        
        value61 += 10 + dirtCount61*20;
        
        
        
            
            
        

        // (0, -1)
        if (value61 > value60) {
            if (value60 > value59) {
            
        value71 = value59;
        dir71 = dir59;
        } else {
            
        value71 = value60;
        dir71 = Direction.SOUTH;
        }
        } else {
            if (value61 > value59) {
            
        value71 = value59;
        dir71 = dir59;
        } else {
            
        value71 = value61;
        dir71 = dir61;
        }
        }
        
        
        value71 += 10 + dirtCount71*20;
        
        
        
            
            
        

        // (-1, 1)
        if (value60 > value59) {
            if (value59 > value49) {
            
        value48 = value49;
        dir48 = dir49;
        } else {
            
        value48 = value59;
        dir48 = dir59;
        }
        } else {
            if (value60 > value49) {
            
        value48 = value49;
        dir48 = dir49;
        } else {
            
        value48 = value60;
        dir48 = Direction.NORTHWEST;
        }
        }
        
        
        value48 += 10 + dirtCount48*20;
        
        
        
            
            
        

        // (1, 1)
        if (value61 > value60) {
            if (value60 > value49) {
            
        value50 = value49;
        dir50 = dir49;
        } else {
            
        value50 = value60;
        dir50 = Direction.NORTHEAST;
        }
        } else {
            if (value61 > value49) {
            
        value50 = value49;
        dir50 = dir49;
        } else {
            
        value50 = value61;
        dir50 = dir61;
        }
        }
        
        
        value50 += 10 + dirtCount50*20;
        
        
        
            
            
        

        // (-1, -1)
        if (value71 > value60) {
            if (value60 > value59) {
            
        value70 = value59;
        dir70 = dir59;
        } else {
            
        value70 = value60;
        dir70 = Direction.SOUTHWEST;
        }
        } else {
            if (value71 > value59) {
            
        value70 = value59;
        dir70 = dir59;
        } else {
            
        value70 = value71;
        dir70 = dir71;
        }
        }
        
        
        value70 += 10 + dirtCount70*20;
        
        
        
            
            
        

        // (1, -1)
        if (value61 > value71) {
            if (value71 > value60) {
            
        value72 = value60;
        dir72 = Direction.SOUTHEAST;
        } else {
            
        value72 = value71;
        dir72 = dir71;
        }
        } else {
            if (value61 > value60) {
            
        value72 = value60;
        dir72 = Direction.SOUTHEAST;
        } else {
            
        value72 = value61;
        dir72 = dir61;
        }
        }
        
        
        value72 += 10 + dirtCount72*20;
        
        
        
            
            
        

        // (0, 2)
        if (value50 > value49) {
            if (value49 > value48) {
            
        value38 = value48;
        dir38 = dir48;
        } else {
            
        value38 = value49;
        dir38 = dir49;
        }
        } else {
            if (value50 > value48) {
            
        value38 = value48;
        dir38 = dir48;
        } else {
            
        value38 = value50;
        dir38 = dir50;
        }
        }
        
        
        value38 += 10 + dirtCount38*20;
        
        
        
            
            
        

        // (-2, 0)
        if (value70 > value59) {
            if (value59 > value48) {
            
        value58 = value48;
        dir58 = dir48;
        } else {
            
        value58 = value59;
        dir58 = dir59;
        }
        } else {
            if (value70 > value48) {
            
        value58 = value48;
        dir58 = dir48;
        } else {
            
        value58 = value70;
        dir58 = dir70;
        }
        }
        
        
        value58 += 10 + dirtCount58*20;
        
        
        
            
            
        

        // (2, 0)
        if (value72 > value61) {
            if (value61 > value50) {
            
        value62 = value50;
        dir62 = dir50;
        } else {
            
        value62 = value61;
        dir62 = dir61;
        }
        } else {
            if (value72 > value50) {
            
        value62 = value50;
        dir62 = dir50;
        } else {
            
        value62 = value72;
        dir62 = dir72;
        }
        }
        
        
        value62 += 10 + dirtCount62*20;
        
        
        
            
            
        

        // (0, -2)
        if (value72 > value71) {
            if (value71 > value70) {
            
        value82 = value70;
        dir82 = dir70;
        } else {
            
        value82 = value71;
        dir82 = dir71;
        }
        } else {
            if (value72 > value70) {
            
        value82 = value70;
        dir82 = dir70;
        } else {
            
        value82 = value72;
        dir82 = dir72;
        }
        }
        
        
        value82 += 10 + dirtCount82*20;
        
        
        
            
            
        

        // (-1, 2)
        if (value49 > value48) {
            if (value48 > value38) {
            
        value37 = value38;
        dir37 = dir38;
        } else {
            
        value37 = value48;
        dir37 = dir48;
        }
        } else {
            if (value49 > value38) {
            
        value37 = value38;
        dir37 = dir38;
        } else {
            
        value37 = value49;
        dir37 = dir49;
        }
        }
        
        
        value37 += 10 + dirtCount37*20;
        
        
        
            
            
        

        // (1, 2)
        if (value50 > value49) {
            if (value49 > value38) {
            
        value39 = value38;
        dir39 = dir38;
        } else {
            
        value39 = value49;
        dir39 = dir49;
        }
        } else {
            if (value50 > value38) {
            
        value39 = value38;
        dir39 = dir38;
        } else {
            
        value39 = value50;
        dir39 = dir50;
        }
        }
        
        
        value39 += 10 + dirtCount39*20;
        
        
        
            
            
        

        // (-2, 1)
        if (value59 > value58) {
            if (value58 > value48) {
            if (value48 > value37) {
            
        value47 = value37;
        dir47 = dir37;
        } else {
            
        value47 = value48;
        dir47 = dir48;
        }
        } else {
            if (value58 > value37) {
            
        value47 = value37;
        dir47 = dir37;
        } else {
            
        value47 = value58;
        dir47 = dir58;
        }
        }
        } else {
            if (value59 > value48) {
            if (value48 > value37) {
            
        value47 = value37;
        dir47 = dir37;
        } else {
            
        value47 = value48;
        dir47 = dir48;
        }
        } else {
            if (value59 > value37) {
            
        value47 = value37;
        dir47 = dir37;
        } else {
            
        value47 = value59;
        dir47 = dir59;
        }
        }
        }
        
        
        value47 += 10 + dirtCount47*20;
        
        
        
            
            
        

        // (2, 1)
        if (value62 > value61) {
            if (value61 > value50) {
            if (value50 > value39) {
            
        value51 = value39;
        dir51 = dir39;
        } else {
            
        value51 = value50;
        dir51 = dir50;
        }
        } else {
            if (value61 > value39) {
            
        value51 = value39;
        dir51 = dir39;
        } else {
            
        value51 = value61;
        dir51 = dir61;
        }
        }
        } else {
            if (value62 > value50) {
            if (value50 > value39) {
            
        value51 = value39;
        dir51 = dir39;
        } else {
            
        value51 = value50;
        dir51 = dir50;
        }
        } else {
            if (value62 > value39) {
            
        value51 = value39;
        dir51 = dir39;
        } else {
            
        value51 = value62;
        dir51 = dir62;
        }
        }
        }
        
        
        value51 += 10 + dirtCount51*20;
        
        
        
            
            
        

        // (-2, -1)
        if (value70 > value59) {
            if (value59 > value58) {
            
        value69 = value58;
        dir69 = dir58;
        } else {
            
        value69 = value59;
        dir69 = dir59;
        }
        } else {
            if (value70 > value58) {
            
        value69 = value58;
        dir69 = dir58;
        } else {
            
        value69 = value70;
        dir69 = dir70;
        }
        }
        
        
        value69 += 10 + dirtCount69*20;
        
        
        
            
            
        

        // (2, -1)
        if (value62 > value72) {
            if (value72 > value61) {
            
        value73 = value61;
        dir73 = dir61;
        } else {
            
        value73 = value72;
        dir73 = dir72;
        }
        } else {
            if (value62 > value61) {
            
        value73 = value61;
        dir73 = dir61;
        } else {
            
        value73 = value62;
        dir73 = dir62;
        }
        }
        
        
        value73 += 10 + dirtCount73*20;
        
        
        
            
            
        

        // (-1, -2)
        if (value82 > value71) {
            if (value71 > value70) {
            if (value70 > value69) {
            
        value81 = value69;
        dir81 = dir69;
        } else {
            
        value81 = value70;
        dir81 = dir70;
        }
        } else {
            if (value71 > value69) {
            
        value81 = value69;
        dir81 = dir69;
        } else {
            
        value81 = value71;
        dir81 = dir71;
        }
        }
        } else {
            if (value82 > value70) {
            if (value70 > value69) {
            
        value81 = value69;
        dir81 = dir69;
        } else {
            
        value81 = value70;
        dir81 = dir70;
        }
        } else {
            if (value82 > value69) {
            
        value81 = value69;
        dir81 = dir69;
        } else {
            
        value81 = value82;
        dir81 = dir82;
        }
        }
        }
        
        
        value81 += 10 + dirtCount81*20;
        
        
        
            
            
        

        // (1, -2)
        if (value73 > value72) {
            if (value72 > value82) {
            if (value82 > value71) {
            
        value83 = value71;
        dir83 = dir71;
        } else {
            
        value83 = value82;
        dir83 = dir82;
        }
        } else {
            if (value72 > value71) {
            
        value83 = value71;
        dir83 = dir71;
        } else {
            
        value83 = value72;
        dir83 = dir72;
        }
        }
        } else {
            if (value73 > value82) {
            if (value82 > value71) {
            
        value83 = value71;
        dir83 = dir71;
        } else {
            
        value83 = value82;
        dir83 = dir82;
        }
        } else {
            if (value73 > value71) {
            
        value83 = value71;
        dir83 = dir71;
        } else {
            
        value83 = value73;
        dir83 = dir73;
        }
        }
        }
        
        
        value83 += 10 + dirtCount83*20;
        
        
        
            
            
        

        // (-2, 2)
        if (value48 > value47) {
            if (value47 > value37) {
            
        value36 = value37;
        dir36 = dir37;
        } else {
            
        value36 = value47;
        dir36 = dir47;
        }
        } else {
            if (value48 > value37) {
            
        value36 = value37;
        dir36 = dir37;
        } else {
            
        value36 = value48;
        dir36 = dir48;
        }
        }
        
        
        value36 += 10 + dirtCount36*20;
        
        
        
            
            
        

        // (2, 2)
        if (value51 > value50) {
            if (value50 > value39) {
            
        value40 = value39;
        dir40 = dir39;
        } else {
            
        value40 = value50;
        dir40 = dir50;
        }
        } else {
            if (value51 > value39) {
            
        value40 = value39;
        dir40 = dir39;
        } else {
            
        value40 = value51;
        dir40 = dir51;
        }
        }
        
        
        value40 += 10 + dirtCount40*20;
        
        
        
            
            
        

        // (-2, -2)
        if (value81 > value70) {
            if (value70 > value69) {
            
        value80 = value69;
        dir80 = dir69;
        } else {
            
        value80 = value70;
        dir80 = dir70;
        }
        } else {
            if (value81 > value69) {
            
        value80 = value69;
        dir80 = dir69;
        } else {
            
        value80 = value81;
        dir80 = dir81;
        }
        }
        
        
        value80 += 10 + dirtCount80*20;
        
        
        
            
            
        

        // (2, -2)
        if (value73 > value83) {
            if (value83 > value72) {
            
        value84 = value72;
        dir84 = dir72;
        } else {
            
        value84 = value83;
        dir84 = dir83;
        }
        } else {
            if (value73 > value72) {
            
        value84 = value72;
        dir84 = dir72;
        } else {
            
        value84 = value73;
        dir84 = dir73;
        }
        }
        
        
        value84 += 10 + dirtCount84*20;
        
        
        
            
            
        

        // (0, 3)
        if (value39 > value38) {
            if (value38 > value37) {
            
        value27 = value37;
        dir27 = dir37;
        } else {
            
        value27 = value38;
        dir27 = dir38;
        }
        } else {
            if (value39 > value37) {
            
        value27 = value37;
        dir27 = dir37;
        } else {
            
        value27 = value39;
        dir27 = dir39;
        }
        }
        
        
        value27 += 10 + dirtCount27*20;
        
        
        
            
            
        

        // (-3, 0)
        if (value69 > value58) {
            if (value58 > value47) {
            
        value57 = value47;
        dir57 = dir47;
        } else {
            
        value57 = value58;
        dir57 = dir58;
        }
        } else {
            if (value69 > value47) {
            
        value57 = value47;
        dir57 = dir47;
        } else {
            
        value57 = value69;
        dir57 = dir69;
        }
        }
        
        
        value57 += 10 + dirtCount57*20;
        
        
        
            
            
        

        // (3, 0)
        if (value73 > value62) {
            if (value62 > value51) {
            
        value63 = value51;
        dir63 = dir51;
        } else {
            
        value63 = value62;
        dir63 = dir62;
        }
        } else {
            if (value73 > value51) {
            
        value63 = value51;
        dir63 = dir51;
        } else {
            
        value63 = value73;
        dir63 = dir73;
        }
        }
        
        
        value63 += 10 + dirtCount63*20;
        
        
        
            
            
        

        // (0, -3)
        if (value83 > value82) {
            if (value82 > value81) {
            
        value93 = value81;
        dir93 = dir81;
        } else {
            
        value93 = value82;
        dir93 = dir82;
        }
        } else {
            if (value83 > value81) {
            
        value93 = value81;
        dir93 = dir81;
        } else {
            
        value93 = value83;
        dir93 = dir83;
        }
        }
        
        
        value93 += 10 + dirtCount93*20;
        
        
        
            
            
        

        // (-1, 3)
        if (value38 > value37) {
            if (value37 > value27) {
            if (value27 > value36) {
            
        value26 = value36;
        dir26 = dir36;
        } else {
            
        value26 = value27;
        dir26 = dir27;
        }
        } else {
            if (value37 > value36) {
            
        value26 = value36;
        dir26 = dir36;
        } else {
            
        value26 = value37;
        dir26 = dir37;
        }
        }
        } else {
            if (value38 > value27) {
            if (value27 > value36) {
            
        value26 = value36;
        dir26 = dir36;
        } else {
            
        value26 = value27;
        dir26 = dir27;
        }
        } else {
            if (value38 > value36) {
            
        value26 = value36;
        dir26 = dir36;
        } else {
            
        value26 = value38;
        dir26 = dir38;
        }
        }
        }
        
        
        value26 += 10 + dirtCount26*20;
        
        
        
            
            
        

        // (1, 3)
        if (value40 > value39) {
            if (value39 > value38) {
            if (value38 > value27) {
            
        value28 = value27;
        dir28 = dir27;
        } else {
            
        value28 = value38;
        dir28 = dir38;
        }
        } else {
            if (value39 > value27) {
            
        value28 = value27;
        dir28 = dir27;
        } else {
            
        value28 = value39;
        dir28 = dir39;
        }
        }
        } else {
            if (value40 > value38) {
            if (value38 > value27) {
            
        value28 = value27;
        dir28 = dir27;
        } else {
            
        value28 = value38;
        dir28 = dir38;
        }
        } else {
            if (value40 > value27) {
            
        value28 = value27;
        dir28 = dir27;
        } else {
            
        value28 = value40;
        dir28 = dir40;
        }
        }
        }
        
        
        value28 += 10 + dirtCount28*20;
        
        
        
            
            
        

        // (-3, 1)
        if (value58 > value57) {
            if (value57 > value47) {
            if (value47 > value36) {
            
        value46 = value36;
        dir46 = dir36;
        } else {
            
        value46 = value47;
        dir46 = dir47;
        }
        } else {
            if (value57 > value36) {
            
        value46 = value36;
        dir46 = dir36;
        } else {
            
        value46 = value57;
        dir46 = dir57;
        }
        }
        } else {
            if (value58 > value47) {
            if (value47 > value36) {
            
        value46 = value36;
        dir46 = dir36;
        } else {
            
        value46 = value47;
        dir46 = dir47;
        }
        } else {
            if (value58 > value36) {
            
        value46 = value36;
        dir46 = dir36;
        } else {
            
        value46 = value58;
        dir46 = dir58;
        }
        }
        }
        
        
        value46 += 10 + dirtCount46*20;
        
        
        
            
            
        

        // (3, 1)
        if (value63 > value62) {
            if (value62 > value51) {
            if (value51 > value40) {
            
        value52 = value40;
        dir52 = dir40;
        } else {
            
        value52 = value51;
        dir52 = dir51;
        }
        } else {
            if (value62 > value40) {
            
        value52 = value40;
        dir52 = dir40;
        } else {
            
        value52 = value62;
        dir52 = dir62;
        }
        }
        } else {
            if (value63 > value51) {
            if (value51 > value40) {
            
        value52 = value40;
        dir52 = dir40;
        } else {
            
        value52 = value51;
        dir52 = dir51;
        }
        } else {
            if (value63 > value40) {
            
        value52 = value40;
        dir52 = dir40;
        } else {
            
        value52 = value63;
        dir52 = dir63;
        }
        }
        }
        
        
        value52 += 10 + dirtCount52*20;
        
        
        
            
            
        

        // (-3, -1)
        if (value80 > value69) {
            if (value69 > value58) {
            if (value58 > value57) {
            
        value68 = value57;
        dir68 = dir57;
        } else {
            
        value68 = value58;
        dir68 = dir58;
        }
        } else {
            if (value69 > value57) {
            
        value68 = value57;
        dir68 = dir57;
        } else {
            
        value68 = value69;
        dir68 = dir69;
        }
        }
        } else {
            if (value80 > value58) {
            if (value58 > value57) {
            
        value68 = value57;
        dir68 = dir57;
        } else {
            
        value68 = value58;
        dir68 = dir58;
        }
        } else {
            if (value80 > value57) {
            
        value68 = value57;
        dir68 = dir57;
        } else {
            
        value68 = value80;
        dir68 = dir80;
        }
        }
        }
        
        
        value68 += 10 + dirtCount68*20;
        
        
        
            
            
        

        // (3, -1)
        if (value84 > value63) {
            if (value63 > value73) {
            if (value73 > value62) {
            
        value74 = value62;
        dir74 = dir62;
        } else {
            
        value74 = value73;
        dir74 = dir73;
        }
        } else {
            if (value63 > value62) {
            
        value74 = value62;
        dir74 = dir62;
        } else {
            
        value74 = value63;
        dir74 = dir63;
        }
        }
        } else {
            if (value84 > value73) {
            if (value73 > value62) {
            
        value74 = value62;
        dir74 = dir62;
        } else {
            
        value74 = value73;
        dir74 = dir73;
        }
        } else {
            if (value84 > value62) {
            
        value74 = value62;
        dir74 = dir62;
        } else {
            
        value74 = value84;
        dir74 = dir84;
        }
        }
        }
        
        
        value74 += 10 + dirtCount74*20;
        
        
        
            
            
        

        // (-1, -3)
        if (value93 > value82) {
            if (value82 > value81) {
            if (value81 > value80) {
            
        value92 = value80;
        dir92 = dir80;
        } else {
            
        value92 = value81;
        dir92 = dir81;
        }
        } else {
            if (value82 > value80) {
            
        value92 = value80;
        dir92 = dir80;
        } else {
            
        value92 = value82;
        dir92 = dir82;
        }
        }
        } else {
            if (value93 > value81) {
            if (value81 > value80) {
            
        value92 = value80;
        dir92 = dir80;
        } else {
            
        value92 = value81;
        dir92 = dir81;
        }
        } else {
            if (value93 > value80) {
            
        value92 = value80;
        dir92 = dir80;
        } else {
            
        value92 = value93;
        dir92 = dir93;
        }
        }
        }
        
        
        value92 += 10 + dirtCount92*20;
        
        
        
            
            
        

        // (1, -3)
        if (value84 > value83) {
            if (value83 > value93) {
            if (value93 > value82) {
            
        value94 = value82;
        dir94 = dir82;
        } else {
            
        value94 = value93;
        dir94 = dir93;
        }
        } else {
            if (value83 > value82) {
            
        value94 = value82;
        dir94 = dir82;
        } else {
            
        value94 = value83;
        dir94 = dir83;
        }
        }
        } else {
            if (value84 > value93) {
            if (value93 > value82) {
            
        value94 = value82;
        dir94 = dir82;
        } else {
            
        value94 = value93;
        dir94 = dir93;
        }
        } else {
            if (value84 > value82) {
            
        value94 = value82;
        dir94 = dir82;
        } else {
            
        value94 = value84;
        dir94 = dir84;
        }
        }
        }
        
        
        value94 += 10 + dirtCount94*20;
        
        
        
            
            
        

        // (-2, 3)
        if (value37 > value36) {
            if (value36 > value26) {
            
        value25 = value26;
        dir25 = dir26;
        } else {
            
        value25 = value36;
        dir25 = dir36;
        }
        } else {
            if (value37 > value26) {
            
        value25 = value26;
        dir25 = dir26;
        } else {
            
        value25 = value37;
        dir25 = dir37;
        }
        }
        
        
        value25 += 10 + dirtCount25*20;
        
        
        
            
            
        

        // (2, 3)
        if (value40 > value39) {
            if (value39 > value28) {
            
        value29 = value28;
        dir29 = dir28;
        } else {
            
        value29 = value39;
        dir29 = dir39;
        }
        } else {
            if (value40 > value28) {
            
        value29 = value28;
        dir29 = dir28;
        } else {
            
        value29 = value40;
        dir29 = dir40;
        }
        }
        
        
        value29 += 10 + dirtCount29*20;
        
        
        
            
            
        

        // (-3, 2)
        if (value47 > value46) {
            if (value46 > value36) {
            if (value36 > value25) {
            
        value35 = value25;
        dir35 = dir25;
        } else {
            
        value35 = value36;
        dir35 = dir36;
        }
        } else {
            if (value46 > value25) {
            
        value35 = value25;
        dir35 = dir25;
        } else {
            
        value35 = value46;
        dir35 = dir46;
        }
        }
        } else {
            if (value47 > value36) {
            if (value36 > value25) {
            
        value35 = value25;
        dir35 = dir25;
        } else {
            
        value35 = value36;
        dir35 = dir36;
        }
        } else {
            if (value47 > value25) {
            
        value35 = value25;
        dir35 = dir25;
        } else {
            
        value35 = value47;
        dir35 = dir47;
        }
        }
        }
        
        
        value35 += 10 + dirtCount35*20;
        
        
        
            
            
        

        // (3, 2)
        if (value52 > value51) {
            if (value51 > value40) {
            if (value40 > value29) {
            
        value41 = value29;
        dir41 = dir29;
        } else {
            
        value41 = value40;
        dir41 = dir40;
        }
        } else {
            if (value51 > value29) {
            
        value41 = value29;
        dir41 = dir29;
        } else {
            
        value41 = value51;
        dir41 = dir51;
        }
        }
        } else {
            if (value52 > value40) {
            if (value40 > value29) {
            
        value41 = value29;
        dir41 = dir29;
        } else {
            
        value41 = value40;
        dir41 = dir40;
        }
        } else {
            if (value52 > value29) {
            
        value41 = value29;
        dir41 = dir29;
        } else {
            
        value41 = value52;
        dir41 = dir52;
        }
        }
        }
        
        
        value41 += 10 + dirtCount41*20;
        
        
        
            
            
        

        // (-3, -2)
        if (value80 > value69) {
            if (value69 > value68) {
            
        value79 = value68;
        dir79 = dir68;
        } else {
            
        value79 = value69;
        dir79 = dir69;
        }
        } else {
            if (value80 > value68) {
            
        value79 = value68;
        dir79 = dir68;
        } else {
            
        value79 = value80;
        dir79 = dir80;
        }
        }
        
        
        value79 += 10 + dirtCount79*20;
        
        
        
            
            
        

        // (3, -2)
        if (value74 > value84) {
            if (value84 > value73) {
            
        value85 = value73;
        dir85 = dir73;
        } else {
            
        value85 = value84;
        dir85 = dir84;
        }
        } else {
            if (value74 > value73) {
            
        value85 = value73;
        dir85 = dir73;
        } else {
            
        value85 = value74;
        dir85 = dir74;
        }
        }
        
        
        value85 += 10 + dirtCount85*20;
        
        
        
            
            
        

        // (-2, -3)
        if (value92 > value81) {
            if (value81 > value80) {
            if (value80 > value79) {
            
        value91 = value79;
        dir91 = dir79;
        } else {
            
        value91 = value80;
        dir91 = dir80;
        }
        } else {
            if (value81 > value79) {
            
        value91 = value79;
        dir91 = dir79;
        } else {
            
        value91 = value81;
        dir91 = dir81;
        }
        }
        } else {
            if (value92 > value80) {
            if (value80 > value79) {
            
        value91 = value79;
        dir91 = dir79;
        } else {
            
        value91 = value80;
        dir91 = dir80;
        }
        } else {
            if (value92 > value79) {
            
        value91 = value79;
        dir91 = dir79;
        } else {
            
        value91 = value92;
        dir91 = dir92;
        }
        }
        }
        
        
        value91 += 10 + dirtCount91*20;
        
        
        
            
            
        

        // (2, -3)
        if (value85 > value84) {
            if (value84 > value94) {
            if (value94 > value83) {
            
        value95 = value83;
        dir95 = dir83;
        } else {
            
        value95 = value94;
        dir95 = dir94;
        }
        } else {
            if (value84 > value83) {
            
        value95 = value83;
        dir95 = dir83;
        } else {
            
        value95 = value84;
        dir95 = dir84;
        }
        }
        } else {
            if (value85 > value94) {
            if (value94 > value83) {
            
        value95 = value83;
        dir95 = dir83;
        } else {
            
        value95 = value94;
        dir95 = dir94;
        }
        } else {
            if (value85 > value83) {
            
        value95 = value83;
        dir95 = dir83;
        } else {
            
        value95 = value85;
        dir95 = dir85;
        }
        }
        }
        
        
        value95 += 10 + dirtCount95*20;
        
        
        
            
            
        

        // (0, 4)
        if (value28 > value27) {
            if (value27 > value26) {
            
        value16 = value26;
        dir16 = dir26;
        } else {
            
        value16 = value27;
        dir16 = dir27;
        }
        } else {
            if (value28 > value26) {
            
        value16 = value26;
        dir16 = dir26;
        } else {
            
        value16 = value28;
        dir16 = dir28;
        }
        }
        
        
        value16 += 10 + dirtCount16*20;
        
        
        
            
            
        

        // (-4, 0)
        if (value68 > value57) {
            if (value57 > value46) {
            
        value56 = value46;
        dir56 = dir46;
        } else {
            
        value56 = value57;
        dir56 = dir57;
        }
        } else {
            if (value68 > value46) {
            
        value56 = value46;
        dir56 = dir46;
        } else {
            
        value56 = value68;
        dir56 = dir68;
        }
        }
        
        
        value56 += 10 + dirtCount56*20;
        
        
        
            
            
        

        // (4, 0)
        if (value74 > value63) {
            if (value63 > value52) {
            
        value64 = value52;
        dir64 = dir52;
        } else {
            
        value64 = value63;
        dir64 = dir63;
        }
        } else {
            if (value74 > value52) {
            
        value64 = value52;
        dir64 = dir52;
        } else {
            
        value64 = value74;
        dir64 = dir74;
        }
        }
        
        
        value64 += 10 + dirtCount64*20;
        
        
        
            
            
        

        // (0, -4)
        if (value94 > value93) {
            if (value93 > value92) {
            
        value104 = value92;
        dir104 = dir92;
        } else {
            
        value104 = value93;
        dir104 = dir93;
        }
        } else {
            if (value94 > value92) {
            
        value104 = value92;
        dir104 = dir92;
        } else {
            
        value104 = value94;
        dir104 = dir94;
        }
        }
        
        
        value104 += 10 + dirtCount104*20;
        
        
        
            
            
        

        // (-1, 4)
        if (value27 > value26) {
            if (value26 > value25) {
            if (value25 > value16) {
            
        value15 = value16;
        dir15 = dir16;
        } else {
            
        value15 = value25;
        dir15 = dir25;
        }
        } else {
            if (value26 > value16) {
            
        value15 = value16;
        dir15 = dir16;
        } else {
            
        value15 = value26;
        dir15 = dir26;
        }
        }
        } else {
            if (value27 > value25) {
            if (value25 > value16) {
            
        value15 = value16;
        dir15 = dir16;
        } else {
            
        value15 = value25;
        dir15 = dir25;
        }
        } else {
            if (value27 > value16) {
            
        value15 = value16;
        dir15 = dir16;
        } else {
            
        value15 = value27;
        dir15 = dir27;
        }
        }
        }
        
        
        value15 += 10 + dirtCount15*20;
        
        
        
            
            
        

        // (1, 4)
        if (value29 > value28) {
            if (value28 > value27) {
            if (value27 > value16) {
            
        value17 = value16;
        dir17 = dir16;
        } else {
            
        value17 = value27;
        dir17 = dir27;
        }
        } else {
            if (value28 > value16) {
            
        value17 = value16;
        dir17 = dir16;
        } else {
            
        value17 = value28;
        dir17 = dir28;
        }
        }
        } else {
            if (value29 > value27) {
            if (value27 > value16) {
            
        value17 = value16;
        dir17 = dir16;
        } else {
            
        value17 = value27;
        dir17 = dir27;
        }
        } else {
            if (value29 > value16) {
            
        value17 = value16;
        dir17 = dir16;
        } else {
            
        value17 = value29;
        dir17 = dir29;
        }
        }
        }
        
        
        value17 += 10 + dirtCount17*20;
        
        
        
            
            
        

        // (-4, 1)
        if (value57 > value56) {
            if (value56 > value46) {
            if (value46 > value35) {
            
        value45 = value35;
        dir45 = dir35;
        } else {
            
        value45 = value46;
        dir45 = dir46;
        }
        } else {
            if (value56 > value35) {
            
        value45 = value35;
        dir45 = dir35;
        } else {
            
        value45 = value56;
        dir45 = dir56;
        }
        }
        } else {
            if (value57 > value46) {
            if (value46 > value35) {
            
        value45 = value35;
        dir45 = dir35;
        } else {
            
        value45 = value46;
        dir45 = dir46;
        }
        } else {
            if (value57 > value35) {
            
        value45 = value35;
        dir45 = dir35;
        } else {
            
        value45 = value57;
        dir45 = dir57;
        }
        }
        }
        
        
        value45 += 10 + dirtCount45*20;
        
        
        
            
            
        

        // (4, 1)
        if (value64 > value63) {
            if (value63 > value52) {
            if (value52 > value41) {
            
        value53 = value41;
        dir53 = dir41;
        } else {
            
        value53 = value52;
        dir53 = dir52;
        }
        } else {
            if (value63 > value41) {
            
        value53 = value41;
        dir53 = dir41;
        } else {
            
        value53 = value63;
        dir53 = dir63;
        }
        }
        } else {
            if (value64 > value52) {
            if (value52 > value41) {
            
        value53 = value41;
        dir53 = dir41;
        } else {
            
        value53 = value52;
        dir53 = dir52;
        }
        } else {
            if (value64 > value41) {
            
        value53 = value41;
        dir53 = dir41;
        } else {
            
        value53 = value64;
        dir53 = dir64;
        }
        }
        }
        
        
        value53 += 10 + dirtCount53*20;
        
        
        
            
            
        

        // (-4, -1)
        if (value79 > value68) {
            if (value68 > value57) {
            if (value57 > value56) {
            
        value67 = value56;
        dir67 = dir56;
        } else {
            
        value67 = value57;
        dir67 = dir57;
        }
        } else {
            if (value68 > value56) {
            
        value67 = value56;
        dir67 = dir56;
        } else {
            
        value67 = value68;
        dir67 = dir68;
        }
        }
        } else {
            if (value79 > value57) {
            if (value57 > value56) {
            
        value67 = value56;
        dir67 = dir56;
        } else {
            
        value67 = value57;
        dir67 = dir57;
        }
        } else {
            if (value79 > value56) {
            
        value67 = value56;
        dir67 = dir56;
        } else {
            
        value67 = value79;
        dir67 = dir79;
        }
        }
        }
        
        
        value67 += 10 + dirtCount67*20;
        
        
        
            
            
        

        // (4, -1)
        if (value64 > value85) {
            if (value85 > value74) {
            if (value74 > value63) {
            
        value75 = value63;
        dir75 = dir63;
        } else {
            
        value75 = value74;
        dir75 = dir74;
        }
        } else {
            if (value85 > value63) {
            
        value75 = value63;
        dir75 = dir63;
        } else {
            
        value75 = value85;
        dir75 = dir85;
        }
        }
        } else {
            if (value64 > value74) {
            if (value74 > value63) {
            
        value75 = value63;
        dir75 = dir63;
        } else {
            
        value75 = value74;
        dir75 = dir74;
        }
        } else {
            if (value64 > value63) {
            
        value75 = value63;
        dir75 = dir63;
        } else {
            
        value75 = value64;
        dir75 = dir64;
        }
        }
        }
        
        
        value75 += 10 + dirtCount75*20;
        
        
        
            
            
        

        // (-1, -4)
        if (value104 > value93) {
            if (value93 > value92) {
            if (value92 > value91) {
            
        value103 = value91;
        dir103 = dir91;
        } else {
            
        value103 = value92;
        dir103 = dir92;
        }
        } else {
            if (value93 > value91) {
            
        value103 = value91;
        dir103 = dir91;
        } else {
            
        value103 = value93;
        dir103 = dir93;
        }
        }
        } else {
            if (value104 > value92) {
            if (value92 > value91) {
            
        value103 = value91;
        dir103 = dir91;
        } else {
            
        value103 = value92;
        dir103 = dir92;
        }
        } else {
            if (value104 > value91) {
            
        value103 = value91;
        dir103 = dir91;
        } else {
            
        value103 = value104;
        dir103 = dir104;
        }
        }
        }
        
        
        value103 += 10 + dirtCount103*20;
        
        
        
            
            
        

        // (1, -4)
        if (value95 > value94) {
            if (value94 > value104) {
            if (value104 > value93) {
            
        value105 = value93;
        dir105 = dir93;
        } else {
            
        value105 = value104;
        dir105 = dir104;
        }
        } else {
            if (value94 > value93) {
            
        value105 = value93;
        dir105 = dir93;
        } else {
            
        value105 = value94;
        dir105 = dir94;
        }
        }
        } else {
            if (value95 > value104) {
            if (value104 > value93) {
            
        value105 = value93;
        dir105 = dir93;
        } else {
            
        value105 = value104;
        dir105 = dir104;
        }
        } else {
            if (value95 > value93) {
            
        value105 = value93;
        dir105 = dir93;
        } else {
            
        value105 = value95;
        dir105 = dir95;
        }
        }
        }
        
        
        value105 += 10 + dirtCount105*20;
        
        
        
            
            
        

        // (-3, 3)
        if (value36 > value35) {
            if (value35 > value25) {
            
        value24 = value25;
        dir24 = dir25;
        } else {
            
        value24 = value35;
        dir24 = dir35;
        }
        } else {
            if (value36 > value25) {
            
        value24 = value25;
        dir24 = dir25;
        } else {
            
        value24 = value36;
        dir24 = dir36;
        }
        }
        
        
        value24 += 10 + dirtCount24*20;
        
        
        
            
            
        

        // (3, 3)
        if (value41 > value40) {
            if (value40 > value29) {
            
        value30 = value29;
        dir30 = dir29;
        } else {
            
        value30 = value40;
        dir30 = dir40;
        }
        } else {
            if (value41 > value29) {
            
        value30 = value29;
        dir30 = dir29;
        } else {
            
        value30 = value41;
        dir30 = dir41;
        }
        }
        
        
        value30 += 10 + dirtCount30*20;
        
        
        
            
            
        

        // (-3, -3)
        if (value91 > value80) {
            if (value80 > value79) {
            
        value90 = value79;
        dir90 = dir79;
        } else {
            
        value90 = value80;
        dir90 = dir80;
        }
        } else {
            if (value91 > value79) {
            
        value90 = value79;
        dir90 = dir79;
        } else {
            
        value90 = value91;
        dir90 = dir91;
        }
        }
        
        
        value90 += 10 + dirtCount90*20;
        
        
        
            
            
        

        // (3, -3)
        if (value85 > value95) {
            if (value95 > value84) {
            
        value96 = value84;
        dir96 = dir84;
        } else {
            
        value96 = value95;
        dir96 = dir95;
        }
        } else {
            if (value85 > value84) {
            
        value96 = value84;
        dir96 = dir84;
        } else {
            
        value96 = value85;
        dir96 = dir85;
        }
        }
        
        
        value96 += 10 + dirtCount96*20;
        
        
        
            
            
        

        // (-2, 4)
        if (value26 > value25) {
            if (value25 > value24) {
            if (value24 > value15) {
            
        value14 = value15;
        dir14 = dir15;
        } else {
            
        value14 = value24;
        dir14 = dir24;
        }
        } else {
            if (value25 > value15) {
            
        value14 = value15;
        dir14 = dir15;
        } else {
            
        value14 = value25;
        dir14 = dir25;
        }
        }
        } else {
            if (value26 > value24) {
            if (value24 > value15) {
            
        value14 = value15;
        dir14 = dir15;
        } else {
            
        value14 = value24;
        dir14 = dir24;
        }
        } else {
            if (value26 > value15) {
            
        value14 = value15;
        dir14 = dir15;
        } else {
            
        value14 = value26;
        dir14 = dir26;
        }
        }
        }
        
        
        value14 += 10 + dirtCount14*20;
        
        
        
            
            
        

        // (2, 4)
        if (value30 > value29) {
            if (value29 > value28) {
            if (value28 > value17) {
            
        value18 = value17;
        dir18 = dir17;
        } else {
            
        value18 = value28;
        dir18 = dir28;
        }
        } else {
            if (value29 > value17) {
            
        value18 = value17;
        dir18 = dir17;
        } else {
            
        value18 = value29;
        dir18 = dir29;
        }
        }
        } else {
            if (value30 > value28) {
            if (value28 > value17) {
            
        value18 = value17;
        dir18 = dir17;
        } else {
            
        value18 = value28;
        dir18 = dir28;
        }
        } else {
            if (value30 > value17) {
            
        value18 = value17;
        dir18 = dir17;
        } else {
            
        value18 = value30;
        dir18 = dir30;
        }
        }
        }
        
        
        value18 += 10 + dirtCount18*20;
        
        
        
            
            
        

        // (-4, 2)
        if (value46 > value45) {
            if (value45 > value35) {
            if (value35 > value24) {
            
        value34 = value24;
        dir34 = dir24;
        } else {
            
        value34 = value35;
        dir34 = dir35;
        }
        } else {
            if (value45 > value24) {
            
        value34 = value24;
        dir34 = dir24;
        } else {
            
        value34 = value45;
        dir34 = dir45;
        }
        }
        } else {
            if (value46 > value35) {
            if (value35 > value24) {
            
        value34 = value24;
        dir34 = dir24;
        } else {
            
        value34 = value35;
        dir34 = dir35;
        }
        } else {
            if (value46 > value24) {
            
        value34 = value24;
        dir34 = dir24;
        } else {
            
        value34 = value46;
        dir34 = dir46;
        }
        }
        }
        
        
        value34 += 10 + dirtCount34*20;
        
        
        
            
            
        

        // (4, 2)
        if (value53 > value52) {
            if (value52 > value41) {
            if (value41 > value30) {
            
        value42 = value30;
        dir42 = dir30;
        } else {
            
        value42 = value41;
        dir42 = dir41;
        }
        } else {
            if (value52 > value30) {
            
        value42 = value30;
        dir42 = dir30;
        } else {
            
        value42 = value52;
        dir42 = dir52;
        }
        }
        } else {
            if (value53 > value41) {
            if (value41 > value30) {
            
        value42 = value30;
        dir42 = dir30;
        } else {
            
        value42 = value41;
        dir42 = dir41;
        }
        } else {
            if (value53 > value30) {
            
        value42 = value30;
        dir42 = dir30;
        } else {
            
        value42 = value53;
        dir42 = dir53;
        }
        }
        }
        
        
        value42 += 10 + dirtCount42*20;
        
        
        
            
            
        

        // (-4, -2)
        if (value90 > value79) {
            if (value79 > value68) {
            if (value68 > value67) {
            
        value78 = value67;
        dir78 = dir67;
        } else {
            
        value78 = value68;
        dir78 = dir68;
        }
        } else {
            if (value79 > value67) {
            
        value78 = value67;
        dir78 = dir67;
        } else {
            
        value78 = value79;
        dir78 = dir79;
        }
        }
        } else {
            if (value90 > value68) {
            if (value68 > value67) {
            
        value78 = value67;
        dir78 = dir67;
        } else {
            
        value78 = value68;
        dir78 = dir68;
        }
        } else {
            if (value90 > value67) {
            
        value78 = value67;
        dir78 = dir67;
        } else {
            
        value78 = value90;
        dir78 = dir90;
        }
        }
        }
        
        
        value78 += 10 + dirtCount78*20;
        
        
        
            
            
        

        // (4, -2)
        if (value75 > value96) {
            if (value96 > value85) {
            if (value85 > value74) {
            
        value86 = value74;
        dir86 = dir74;
        } else {
            
        value86 = value85;
        dir86 = dir85;
        }
        } else {
            if (value96 > value74) {
            
        value86 = value74;
        dir86 = dir74;
        } else {
            
        value86 = value96;
        dir86 = dir96;
        }
        }
        } else {
            if (value75 > value85) {
            if (value85 > value74) {
            
        value86 = value74;
        dir86 = dir74;
        } else {
            
        value86 = value85;
        dir86 = dir85;
        }
        } else {
            if (value75 > value74) {
            
        value86 = value74;
        dir86 = dir74;
        } else {
            
        value86 = value75;
        dir86 = dir75;
        }
        }
        }
        
        
        value86 += 10 + dirtCount86*20;
        
        
        
            
            
        

        // (-2, -4)
        if (value103 > value92) {
            if (value92 > value91) {
            if (value91 > value90) {
            
        value102 = value90;
        dir102 = dir90;
        } else {
            
        value102 = value91;
        dir102 = dir91;
        }
        } else {
            if (value92 > value90) {
            
        value102 = value90;
        dir102 = dir90;
        } else {
            
        value102 = value92;
        dir102 = dir92;
        }
        }
        } else {
            if (value103 > value91) {
            if (value91 > value90) {
            
        value102 = value90;
        dir102 = dir90;
        } else {
            
        value102 = value91;
        dir102 = dir91;
        }
        } else {
            if (value103 > value90) {
            
        value102 = value90;
        dir102 = dir90;
        } else {
            
        value102 = value103;
        dir102 = dir103;
        }
        }
        }
        
        
        value102 += 10 + dirtCount102*20;
        
        
        
            
            
        

        // (2, -4)
        if (value96 > value95) {
            if (value95 > value105) {
            if (value105 > value94) {
            
        value106 = value94;
        dir106 = dir94;
        } else {
            
        value106 = value105;
        dir106 = dir105;
        }
        } else {
            if (value95 > value94) {
            
        value106 = value94;
        dir106 = dir94;
        } else {
            
        value106 = value95;
        dir106 = dir95;
        }
        }
        } else {
            if (value96 > value105) {
            if (value105 > value94) {
            
        value106 = value94;
        dir106 = dir94;
        } else {
            
        value106 = value105;
        dir106 = dir105;
        }
        } else {
            if (value96 > value94) {
            
        value106 = value94;
        dir106 = dir94;
        } else {
            
        value106 = value96;
        dir106 = dir96;
        }
        }
        }
        
        
        value106 += 10 + dirtCount106*20;
        
        
        
            
            
        

        // (0, 5)
        if (value17 > value16) {
            if (value16 > value15) {
            
        value5 = value15;
        dir5 = dir15;
        } else {
            
        value5 = value16;
        dir5 = dir16;
        }
        } else {
            if (value17 > value15) {
            
        value5 = value15;
        dir5 = dir15;
        } else {
            
        value5 = value17;
        dir5 = dir17;
        }
        }
        
        
        value5 += 10 + dirtCount5*20;
        
        
        
            
            
        

        // (-3, 4)
        if (value25 > value24) {
            if (value24 > value14) {
            
        value13 = value14;
        dir13 = dir14;
        } else {
            
        value13 = value24;
        dir13 = dir24;
        }
        } else {
            if (value25 > value14) {
            
        value13 = value14;
        dir13 = dir14;
        } else {
            
        value13 = value25;
        dir13 = dir25;
        }
        }
        
        
        value13 += 10 + dirtCount13*20;
        
        
        
            
            
        

        // (3, 4)
        if (value30 > value29) {
            if (value29 > value18) {
            
        value19 = value18;
        dir19 = dir18;
        } else {
            
        value19 = value29;
        dir19 = dir29;
        }
        } else {
            if (value30 > value18) {
            
        value19 = value18;
        dir19 = dir18;
        } else {
            
        value19 = value30;
        dir19 = dir30;
        }
        }
        
        
        value19 += 10 + dirtCount19*20;
        
        
        
            
            
        

        // (-4, 3)
        if (value35 > value34) {
            if (value34 > value24) {
            if (value24 > value13) {
            
        value23 = value13;
        dir23 = dir13;
        } else {
            
        value23 = value24;
        dir23 = dir24;
        }
        } else {
            if (value34 > value13) {
            
        value23 = value13;
        dir23 = dir13;
        } else {
            
        value23 = value34;
        dir23 = dir34;
        }
        }
        } else {
            if (value35 > value24) {
            if (value24 > value13) {
            
        value23 = value13;
        dir23 = dir13;
        } else {
            
        value23 = value24;
        dir23 = dir24;
        }
        } else {
            if (value35 > value13) {
            
        value23 = value13;
        dir23 = dir13;
        } else {
            
        value23 = value35;
        dir23 = dir35;
        }
        }
        }
        
        
        value23 += 10 + dirtCount23*20;
        
        
        
            
            
        

        // (4, 3)
        if (value42 > value41) {
            if (value41 > value30) {
            if (value30 > value19) {
            
        value31 = value19;
        dir31 = dir19;
        } else {
            
        value31 = value30;
        dir31 = dir30;
        }
        } else {
            if (value41 > value19) {
            
        value31 = value19;
        dir31 = dir19;
        } else {
            
        value31 = value41;
        dir31 = dir41;
        }
        }
        } else {
            if (value42 > value30) {
            if (value30 > value19) {
            
        value31 = value19;
        dir31 = dir19;
        } else {
            
        value31 = value30;
        dir31 = dir30;
        }
        } else {
            if (value42 > value19) {
            
        value31 = value19;
        dir31 = dir19;
        } else {
            
        value31 = value42;
        dir31 = dir42;
        }
        }
        }
        
        
        value31 += 10 + dirtCount31*20;
        
        
        
            
            
        

        // (-5, 0)
        if (value67 > value56) {
            if (value56 > value45) {
            
        value55 = value45;
        dir55 = dir45;
        } else {
            
        value55 = value56;
        dir55 = dir56;
        }
        } else {
            if (value67 > value45) {
            
        value55 = value45;
        dir55 = dir45;
        } else {
            
        value55 = value67;
        dir55 = dir67;
        }
        }
        
        
        value55 += 10 + dirtCount55*20;
        
        
        
            
            
        

        // (5, 0)
        if (value75 > value64) {
            if (value64 > value53) {
            
        value65 = value53;
        dir65 = dir53;
        } else {
            
        value65 = value64;
        dir65 = dir64;
        }
        } else {
            if (value75 > value53) {
            
        value65 = value53;
        dir65 = dir53;
        } else {
            
        value65 = value75;
        dir65 = dir75;
        }
        }
        
        
        value65 += 10 + dirtCount65*20;
        
        
        
            
            
        

        // (-4, -3)
        if (value90 > value79) {
            if (value79 > value78) {
            
        value89 = value78;
        dir89 = dir78;
        } else {
            
        value89 = value79;
        dir89 = dir79;
        }
        } else {
            if (value90 > value78) {
            
        value89 = value78;
        dir89 = dir78;
        } else {
            
        value89 = value90;
        dir89 = dir90;
        }
        }
        
        
        value89 += 10 + dirtCount89*20;
        
        
        
            
            
        

        // (4, -3)
        if (value86 > value96) {
            if (value96 > value85) {
            
        value97 = value85;
        dir97 = dir85;
        } else {
            
        value97 = value96;
        dir97 = dir96;
        }
        } else {
            if (value86 > value85) {
            
        value97 = value85;
        dir97 = dir85;
        } else {
            
        value97 = value86;
        dir97 = dir86;
        }
        }
        
        
        value97 += 10 + dirtCount97*20;
        
        
        
            
            
        

        // (-3, -4)
        if (value102 > value91) {
            if (value91 > value90) {
            if (value90 > value89) {
            
        value101 = value89;
        dir101 = dir89;
        } else {
            
        value101 = value90;
        dir101 = dir90;
        }
        } else {
            if (value91 > value89) {
            
        value101 = value89;
        dir101 = dir89;
        } else {
            
        value101 = value91;
        dir101 = dir91;
        }
        }
        } else {
            if (value102 > value90) {
            if (value90 > value89) {
            
        value101 = value89;
        dir101 = dir89;
        } else {
            
        value101 = value90;
        dir101 = dir90;
        }
        } else {
            if (value102 > value89) {
            
        value101 = value89;
        dir101 = dir89;
        } else {
            
        value101 = value102;
        dir101 = dir102;
        }
        }
        }
        
        
        value101 += 10 + dirtCount101*20;
        
        
        
            
            
        

        // (3, -4)
        if (value97 > value96) {
            if (value96 > value106) {
            if (value106 > value95) {
            
        value107 = value95;
        dir107 = dir95;
        } else {
            
        value107 = value106;
        dir107 = dir106;
        }
        } else {
            if (value96 > value95) {
            
        value107 = value95;
        dir107 = dir95;
        } else {
            
        value107 = value96;
        dir107 = dir96;
        }
        }
        } else {
            if (value97 > value106) {
            if (value106 > value95) {
            
        value107 = value95;
        dir107 = dir95;
        } else {
            
        value107 = value106;
        dir107 = dir106;
        }
        } else {
            if (value97 > value95) {
            
        value107 = value95;
        dir107 = dir95;
        } else {
            
        value107 = value97;
        dir107 = dir97;
        }
        }
        }
        
        
        value107 += 10 + dirtCount107*20;
        
        
        
            
            
        

        // (0, -5)
        if (value105 > value104) {
            if (value104 > value103) {
            
        value115 = value103;
        dir115 = dir103;
        } else {
            
        value115 = value104;
        dir115 = dir104;
        }
        } else {
            if (value105 > value103) {
            
        value115 = value103;
        dir115 = dir103;
        } else {
            
        value115 = value105;
        dir115 = dir105;
        }
        }
        
        
        value115 += 10 + dirtCount115*20;
        
        
        
            

    }
    
    // Get best direction based on BFS
    public static Direction getBFSDir(MapLocation target) throws GameActionException {        
        int dx = target.x - rc.getLocation().x;
        int dy = target.y - rc.getLocation().y;
        Direction bestDir = null;
        int val = 0;
        switch(dx) {
        case -5:
            switch(dy) {
            
                case 0: 
                    bestDir = dir55;
                    val = value55;
                    break;
            }
            break;
        case -4:
            switch(dy) {
            
                case -3: 
                    bestDir = dir89;
                    val = value89;
                    break;
                case -2: 
                    bestDir = dir78;
                    val = value78;
                    break;
                case -1: 
                    bestDir = dir67;
                    val = value67;
                    break;
                case 0: 
                    bestDir = dir56;
                    val = value56;
                    break;
                case 1: 
                    bestDir = dir45;
                    val = value45;
                    break;
                case 2: 
                    bestDir = dir34;
                    val = value34;
                    break;
                case 3: 
                    bestDir = dir23;
                    val = value23;
                    break;
            }
            break;
        case -3:
            switch(dy) {
            
                case -4: 
                    bestDir = dir101;
                    val = value101;
                    break;
                case -3: 
                    bestDir = dir90;
                    val = value90;
                    break;
                case -2: 
                    bestDir = dir79;
                    val = value79;
                    break;
                case -1: 
                    bestDir = dir68;
                    val = value68;
                    break;
                case 0: 
                    bestDir = dir57;
                    val = value57;
                    break;
                case 1: 
                    bestDir = dir46;
                    val = value46;
                    break;
                case 2: 
                    bestDir = dir35;
                    val = value35;
                    break;
                case 3: 
                    bestDir = dir24;
                    val = value24;
                    break;
                case 4: 
                    bestDir = dir13;
                    val = value13;
                    break;
            }
            break;
        case -2:
            switch(dy) {
            
                case -4: 
                    bestDir = dir102;
                    val = value102;
                    break;
                case -3: 
                    bestDir = dir91;
                    val = value91;
                    break;
                case -2: 
                    bestDir = dir80;
                    val = value80;
                    break;
                case -1: 
                    bestDir = dir69;
                    val = value69;
                    break;
                case 0: 
                    bestDir = dir58;
                    val = value58;
                    break;
                case 1: 
                    bestDir = dir47;
                    val = value47;
                    break;
                case 2: 
                    bestDir = dir36;
                    val = value36;
                    break;
                case 3: 
                    bestDir = dir25;
                    val = value25;
                    break;
                case 4: 
                    bestDir = dir14;
                    val = value14;
                    break;
            }
            break;
        case -1:
            switch(dy) {
            
                case -4: 
                    bestDir = dir103;
                    val = value103;
                    break;
                case -3: 
                    bestDir = dir92;
                    val = value92;
                    break;
                case -2: 
                    bestDir = dir81;
                    val = value81;
                    break;
                case -1: 
                    bestDir = dir70;
                    val = value70;
                    break;
                case 0: 
                    bestDir = dir59;
                    val = value59;
                    break;
                case 1: 
                    bestDir = dir48;
                    val = value48;
                    break;
                case 2: 
                    bestDir = dir37;
                    val = value37;
                    break;
                case 3: 
                    bestDir = dir26;
                    val = value26;
                    break;
                case 4: 
                    bestDir = dir15;
                    val = value15;
                    break;
            }
            break;
        case 0:
            switch(dy) {
            
                case -5: 
                    bestDir = dir115;
                    val = value115;
                    break;
                case -4: 
                    bestDir = dir104;
                    val = value104;
                    break;
                case -3: 
                    bestDir = dir93;
                    val = value93;
                    break;
                case -2: 
                    bestDir = dir82;
                    val = value82;
                    break;
                case -1: 
                    bestDir = dir71;
                    val = value71;
                    break;
                case 0: 
                    bestDir = dir60;
                    val = value60;
                    break;
                case 1: 
                    bestDir = dir49;
                    val = value49;
                    break;
                case 2: 
                    bestDir = dir38;
                    val = value38;
                    break;
                case 3: 
                    bestDir = dir27;
                    val = value27;
                    break;
                case 4: 
                    bestDir = dir16;
                    val = value16;
                    break;
                case 5: 
                    bestDir = dir5;
                    val = value5;
                    break;
            }
            break;
        case 1:
            switch(dy) {
            
                case -4: 
                    bestDir = dir105;
                    val = value105;
                    break;
                case -3: 
                    bestDir = dir94;
                    val = value94;
                    break;
                case -2: 
                    bestDir = dir83;
                    val = value83;
                    break;
                case -1: 
                    bestDir = dir72;
                    val = value72;
                    break;
                case 0: 
                    bestDir = dir61;
                    val = value61;
                    break;
                case 1: 
                    bestDir = dir50;
                    val = value50;
                    break;
                case 2: 
                    bestDir = dir39;
                    val = value39;
                    break;
                case 3: 
                    bestDir = dir28;
                    val = value28;
                    break;
                case 4: 
                    bestDir = dir17;
                    val = value17;
                    break;
            }
            break;
        case 2:
            switch(dy) {
            
                case -4: 
                    bestDir = dir106;
                    val = value106;
                    break;
                case -3: 
                    bestDir = dir95;
                    val = value95;
                    break;
                case -2: 
                    bestDir = dir84;
                    val = value84;
                    break;
                case -1: 
                    bestDir = dir73;
                    val = value73;
                    break;
                case 0: 
                    bestDir = dir62;
                    val = value62;
                    break;
                case 1: 
                    bestDir = dir51;
                    val = value51;
                    break;
                case 2: 
                    bestDir = dir40;
                    val = value40;
                    break;
                case 3: 
                    bestDir = dir29;
                    val = value29;
                    break;
                case 4: 
                    bestDir = dir18;
                    val = value18;
                    break;
            }
            break;
        case 3:
            switch(dy) {
            
                case -4: 
                    bestDir = dir107;
                    val = value107;
                    break;
                case -3: 
                    bestDir = dir96;
                    val = value96;
                    break;
                case -2: 
                    bestDir = dir85;
                    val = value85;
                    break;
                case -1: 
                    bestDir = dir74;
                    val = value74;
                    break;
                case 0: 
                    bestDir = dir63;
                    val = value63;
                    break;
                case 1: 
                    bestDir = dir52;
                    val = value52;
                    break;
                case 2: 
                    bestDir = dir41;
                    val = value41;
                    break;
                case 3: 
                    bestDir = dir30;
                    val = value30;
                    break;
                case 4: 
                    bestDir = dir19;
                    val = value19;
                    break;
            }
            break;
        case 4:
            switch(dy) {
            
                case -3: 
                    bestDir = dir97;
                    val = value97;
                    break;
                case -2: 
                    bestDir = dir86;
                    val = value86;
                    break;
                case -1: 
                    bestDir = dir75;
                    val = value75;
                    break;
                case 0: 
                    bestDir = dir64;
                    val = value64;
                    break;
                case 1: 
                    bestDir = dir53;
                    val = value53;
                    break;
                case 2: 
                    bestDir = dir42;
                    val = value42;
                    break;
                case 3: 
                    bestDir = dir31;
                    val = value31;
                    break;
            }
            break;
        case 5:
            switch(dy) {
            
                case 0: 
                    bestDir = dir65;
                    val = value65;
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
        if (value60 < 1000000) { // BFS has found path here
            double dist60 = (initialDist - Math.sqrt(loc60.distanceSquaredTo(target))) / value60;
            if (dist60 > bestScore) {
                bestScore = dist60;
                bestDir = dir60;
                bestEstLoc = loc60;;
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
        
        if (value59 < 1000000) { // BFS has found path here
            double dist59 = (initialDist - Math.sqrt(loc59.distanceSquaredTo(target))) / value59;
            if (dist59 > bestScore) {
                bestScore = dist59;
                bestDir = dir59;
                bestEstLoc = loc59;;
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
        
        if (value71 < 1000000) { // BFS has found path here
            double dist71 = (initialDist - Math.sqrt(loc71.distanceSquaredTo(target))) / value71;
            if (dist71 > bestScore) {
                bestScore = dist71;
                bestDir = dir71;
                bestEstLoc = loc71;;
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
        
        if (value70 < 1000000) { // BFS has found path here
            double dist70 = (initialDist - Math.sqrt(loc70.distanceSquaredTo(target))) / value70;
            if (dist70 > bestScore) {
                bestScore = dist70;
                bestDir = dir70;
                bestEstLoc = loc70;;
            }
        }
        
        if (value72 < 1000000) { // BFS has found path here
            double dist72 = (initialDist - Math.sqrt(loc72.distanceSquaredTo(target))) / value72;
            if (dist72 > bestScore) {
                bestScore = dist72;
                bestDir = dir72;
                bestEstLoc = loc72;;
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
        
        if (value58 < 1000000) { // BFS has found path here
            double dist58 = (initialDist - Math.sqrt(loc58.distanceSquaredTo(target))) / value58;
            if (dist58 > bestScore) {
                bestScore = dist58;
                bestDir = dir58;
                bestEstLoc = loc58;;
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
        
        if (value82 < 1000000) { // BFS has found path here
            double dist82 = (initialDist - Math.sqrt(loc82.distanceSquaredTo(target))) / value82;
            if (dist82 > bestScore) {
                bestScore = dist82;
                bestDir = dir82;
                bestEstLoc = loc82;;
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
        
        if (value39 < 1000000) { // BFS has found path here
            double dist39 = (initialDist - Math.sqrt(loc39.distanceSquaredTo(target))) / value39;
            if (dist39 > bestScore) {
                bestScore = dist39;
                bestDir = dir39;
                bestEstLoc = loc39;;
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
        
        if (value69 < 1000000) { // BFS has found path here
            double dist69 = (initialDist - Math.sqrt(loc69.distanceSquaredTo(target))) / value69;
            if (dist69 > bestScore) {
                bestScore = dist69;
                bestDir = dir69;
                bestEstLoc = loc69;;
            }
        }
        
        if (value73 < 1000000) { // BFS has found path here
            double dist73 = (initialDist - Math.sqrt(loc73.distanceSquaredTo(target))) / value73;
            if (dist73 > bestScore) {
                bestScore = dist73;
                bestDir = dir73;
                bestEstLoc = loc73;;
            }
        }
        
        if (value81 < 1000000) { // BFS has found path here
            double dist81 = (initialDist - Math.sqrt(loc81.distanceSquaredTo(target))) / value81;
            if (dist81 > bestScore) {
                bestScore = dist81;
                bestDir = dir81;
                bestEstLoc = loc81;;
            }
        }
        
        if (value83 < 1000000) { // BFS has found path here
            double dist83 = (initialDist - Math.sqrt(loc83.distanceSquaredTo(target))) / value83;
            if (dist83 > bestScore) {
                bestScore = dist83;
                bestDir = dir83;
                bestEstLoc = loc83;;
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
        
        if (value40 < 1000000) { // BFS has found path here
            double dist40 = (initialDist - Math.sqrt(loc40.distanceSquaredTo(target))) / value40;
            if (dist40 > bestScore) {
                bestScore = dist40;
                bestDir = dir40;
                bestEstLoc = loc40;;
            }
        }
        
        if (value80 < 1000000) { // BFS has found path here
            double dist80 = (initialDist - Math.sqrt(loc80.distanceSquaredTo(target))) / value80;
            if (dist80 > bestScore) {
                bestScore = dist80;
                bestDir = dir80;
                bestEstLoc = loc80;;
            }
        }
        
        if (value84 < 1000000) { // BFS has found path here
            double dist84 = (initialDist - Math.sqrt(loc84.distanceSquaredTo(target))) / value84;
            if (dist84 > bestScore) {
                bestScore = dist84;
                bestDir = dir84;
                bestEstLoc = loc84;;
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
        
        if (value57 < 1000000) { // BFS has found path here
            double dist57 = (initialDist - Math.sqrt(loc57.distanceSquaredTo(target))) / value57;
            if (dist57 > bestScore) {
                bestScore = dist57;
                bestDir = dir57;
                bestEstLoc = loc57;;
            }
        }
        
        if (value63 < 1000000) { // BFS has found path here
            double dist63 = (initialDist - Math.sqrt(loc63.distanceSquaredTo(target))) / value63;
            if (dist63 > bestScore) {
                bestScore = dist63;
                bestDir = dir63;
                bestEstLoc = loc63;;
            }
        }
        
        if (value93 < 1000000) { // BFS has found path here
            double dist93 = (initialDist - Math.sqrt(loc93.distanceSquaredTo(target))) / value93;
            if (dist93 > bestScore) {
                bestScore = dist93;
                bestDir = dir93;
                bestEstLoc = loc93;;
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
        
        if (value28 < 1000000) { // BFS has found path here
            double dist28 = (initialDist - Math.sqrt(loc28.distanceSquaredTo(target))) / value28;
            if (dist28 > bestScore) {
                bestScore = dist28;
                bestDir = dir28;
                bestEstLoc = loc28;;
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
        
        if (value68 < 1000000) { // BFS has found path here
            double dist68 = (initialDist - Math.sqrt(loc68.distanceSquaredTo(target))) / value68;
            if (dist68 > bestScore) {
                bestScore = dist68;
                bestDir = dir68;
                bestEstLoc = loc68;;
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
        
        if (value92 < 1000000) { // BFS has found path here
            double dist92 = (initialDist - Math.sqrt(loc92.distanceSquaredTo(target))) / value92;
            if (dist92 > bestScore) {
                bestScore = dist92;
                bestDir = dir92;
                bestEstLoc = loc92;;
            }
        }
        
        if (value94 < 1000000) { // BFS has found path here
            double dist94 = (initialDist - Math.sqrt(loc94.distanceSquaredTo(target))) / value94;
            if (dist94 > bestScore) {
                bestScore = dist94;
                bestDir = dir94;
                bestEstLoc = loc94;;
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
        
        if (value29 < 1000000) { // BFS has found path here
            double dist29 = (initialDist - Math.sqrt(loc29.distanceSquaredTo(target))) / value29;
            if (dist29 > bestScore) {
                bestScore = dist29;
                bestDir = dir29;
                bestEstLoc = loc29;;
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
        
        if (value41 < 1000000) { // BFS has found path here
            double dist41 = (initialDist - Math.sqrt(loc41.distanceSquaredTo(target))) / value41;
            if (dist41 > bestScore) {
                bestScore = dist41;
                bestDir = dir41;
                bestEstLoc = loc41;;
            }
        }
        
        if (value79 < 1000000) { // BFS has found path here
            double dist79 = (initialDist - Math.sqrt(loc79.distanceSquaredTo(target))) / value79;
            if (dist79 > bestScore) {
                bestScore = dist79;
                bestDir = dir79;
                bestEstLoc = loc79;;
            }
        }
        
        if (value85 < 1000000) { // BFS has found path here
            double dist85 = (initialDist - Math.sqrt(loc85.distanceSquaredTo(target))) / value85;
            if (dist85 > bestScore) {
                bestScore = dist85;
                bestDir = dir85;
                bestEstLoc = loc85;;
            }
        }
        
        if (value91 < 1000000) { // BFS has found path here
            double dist91 = (initialDist - Math.sqrt(loc91.distanceSquaredTo(target))) / value91;
            if (dist91 > bestScore) {
                bestScore = dist91;
                bestDir = dir91;
                bestEstLoc = loc91;;
            }
        }
        
        if (value95 < 1000000) { // BFS has found path here
            double dist95 = (initialDist - Math.sqrt(loc95.distanceSquaredTo(target))) / value95;
            if (dist95 > bestScore) {
                bestScore = dist95;
                bestDir = dir95;
                bestEstLoc = loc95;;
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
        
        if (value56 < 1000000) { // BFS has found path here
            double dist56 = (initialDist - Math.sqrt(loc56.distanceSquaredTo(target))) / value56;
            if (dist56 > bestScore) {
                bestScore = dist56;
                bestDir = dir56;
                bestEstLoc = loc56;;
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
        
        if (value104 < 1000000) { // BFS has found path here
            double dist104 = (initialDist - Math.sqrt(loc104.distanceSquaredTo(target))) / value104;
            if (dist104 > bestScore) {
                bestScore = dist104;
                bestDir = dir104;
                bestEstLoc = loc104;;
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
        
        if (value17 < 1000000) { // BFS has found path here
            double dist17 = (initialDist - Math.sqrt(loc17.distanceSquaredTo(target))) / value17;
            if (dist17 > bestScore) {
                bestScore = dist17;
                bestDir = dir17;
                bestEstLoc = loc17;;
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
        
        if (value67 < 1000000) { // BFS has found path here
            double dist67 = (initialDist - Math.sqrt(loc67.distanceSquaredTo(target))) / value67;
            if (dist67 > bestScore) {
                bestScore = dist67;
                bestDir = dir67;
                bestEstLoc = loc67;;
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
        
        if (value103 < 1000000) { // BFS has found path here
            double dist103 = (initialDist - Math.sqrt(loc103.distanceSquaredTo(target))) / value103;
            if (dist103 > bestScore) {
                bestScore = dist103;
                bestDir = dir103;
                bestEstLoc = loc103;;
            }
        }
        
        if (value105 < 1000000) { // BFS has found path here
            double dist105 = (initialDist - Math.sqrt(loc105.distanceSquaredTo(target))) / value105;
            if (dist105 > bestScore) {
                bestScore = dist105;
                bestDir = dir105;
                bestEstLoc = loc105;;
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
        
        if (value30 < 1000000) { // BFS has found path here
            double dist30 = (initialDist - Math.sqrt(loc30.distanceSquaredTo(target))) / value30;
            if (dist30 > bestScore) {
                bestScore = dist30;
                bestDir = dir30;
                bestEstLoc = loc30;;
            }
        }
        
        if (value90 < 1000000) { // BFS has found path here
            double dist90 = (initialDist - Math.sqrt(loc90.distanceSquaredTo(target))) / value90;
            if (dist90 > bestScore) {
                bestScore = dist90;
                bestDir = dir90;
                bestEstLoc = loc90;;
            }
        }
        
        if (value96 < 1000000) { // BFS has found path here
            double dist96 = (initialDist - Math.sqrt(loc96.distanceSquaredTo(target))) / value96;
            if (dist96 > bestScore) {
                bestScore = dist96;
                bestDir = dir96;
                bestEstLoc = loc96;;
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
        
        if (value18 < 1000000) { // BFS has found path here
            double dist18 = (initialDist - Math.sqrt(loc18.distanceSquaredTo(target))) / value18;
            if (dist18 > bestScore) {
                bestScore = dist18;
                bestDir = dir18;
                bestEstLoc = loc18;;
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
        
        if (value42 < 1000000) { // BFS has found path here
            double dist42 = (initialDist - Math.sqrt(loc42.distanceSquaredTo(target))) / value42;
            if (dist42 > bestScore) {
                bestScore = dist42;
                bestDir = dir42;
                bestEstLoc = loc42;;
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
        
        if (value86 < 1000000) { // BFS has found path here
            double dist86 = (initialDist - Math.sqrt(loc86.distanceSquaredTo(target))) / value86;
            if (dist86 > bestScore) {
                bestScore = dist86;
                bestDir = dir86;
                bestEstLoc = loc86;;
            }
        }
        
        if (value102 < 1000000) { // BFS has found path here
            double dist102 = (initialDist - Math.sqrt(loc102.distanceSquaredTo(target))) / value102;
            if (dist102 > bestScore) {
                bestScore = dist102;
                bestDir = dir102;
                bestEstLoc = loc102;;
            }
        }
        
        if (value106 < 1000000) { // BFS has found path here
            double dist106 = (initialDist - Math.sqrt(loc106.distanceSquaredTo(target))) / value106;
            if (dist106 > bestScore) {
                bestScore = dist106;
                bestDir = dir106;
                bestEstLoc = loc106;;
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
        
        if (value13 < 1000000) { // BFS has found path here
            double dist13 = (initialDist - Math.sqrt(loc13.distanceSquaredTo(target))) / value13;
            if (dist13 > bestScore) {
                bestScore = dist13;
                bestDir = dir13;
                bestEstLoc = loc13;;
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
        
        if (value23 < 1000000) { // BFS has found path here
            double dist23 = (initialDist - Math.sqrt(loc23.distanceSquaredTo(target))) / value23;
            if (dist23 > bestScore) {
                bestScore = dist23;
                bestDir = dir23;
                bestEstLoc = loc23;;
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
        
        if (value55 < 1000000) { // BFS has found path here
            double dist55 = (initialDist - Math.sqrt(loc55.distanceSquaredTo(target))) / value55;
            if (dist55 > bestScore) {
                bestScore = dist55;
                bestDir = dir55;
                bestEstLoc = loc55;;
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
        
        if (value89 < 1000000) { // BFS has found path here
            double dist89 = (initialDist - Math.sqrt(loc89.distanceSquaredTo(target))) / value89;
            if (dist89 > bestScore) {
                bestScore = dist89;
                bestDir = dir89;
                bestEstLoc = loc89;;
            }
        }
        
        if (value97 < 1000000) { // BFS has found path here
            double dist97 = (initialDist - Math.sqrt(loc97.distanceSquaredTo(target))) / value97;
            if (dist97 > bestScore) {
                bestScore = dist97;
                bestDir = dir97;
                bestEstLoc = loc97;;
            }
        }
        
        if (value101 < 1000000) { // BFS has found path here
            double dist101 = (initialDist - Math.sqrt(loc101.distanceSquaredTo(target))) / value101;
            if (dist101 > bestScore) {
                bestScore = dist101;
                bestDir = dir101;
                bestEstLoc = loc101;;
            }
        }
        
        if (value107 < 1000000) { // BFS has found path here
            double dist107 = (initialDist - Math.sqrt(loc107.distanceSquaredTo(target))) / value107;
            if (dist107 > bestScore) {
                bestScore = dist107;
                bestDir = dir107;
                bestEstLoc = loc107;;
            }
        }
        
        if (value115 < 1000000) { // BFS has found path here
            double dist115 = (initialDist - Math.sqrt(loc115.distanceSquaredTo(target))) / value115;
            if (dist115 > bestScore) {
                bestScore = dist115;
                bestDir = dir115;
                bestEstLoc = loc115;;
            }
        }
        
        */

        int bestScore = 1000000;
        int score = 0;
        MapLocation bestEstLoc = null;
        if (value60 < 1000000) { // BFS has found path here
            int dist60 = loc60.distanceSquaredTo(target);
            if (dist60 < bestScore) {
                bestScore = dist60;
                bestDir = dir60;
                bestEstLoc = loc60;;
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
        
        if (value59 < 1000000) { // BFS has found path here
            int dist59 = loc59.distanceSquaredTo(target);
            if (dist59 < bestScore) {
                bestScore = dist59;
                bestDir = dir59;
                bestEstLoc = loc59;;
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
        
        if (value71 < 1000000) { // BFS has found path here
            int dist71 = loc71.distanceSquaredTo(target);
            if (dist71 < bestScore) {
                bestScore = dist71;
                bestDir = dir71;
                bestEstLoc = loc71;;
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
        
        if (value70 < 1000000) { // BFS has found path here
            int dist70 = loc70.distanceSquaredTo(target);
            if (dist70 < bestScore) {
                bestScore = dist70;
                bestDir = dir70;
                bestEstLoc = loc70;;
            }
        }
        
        if (value72 < 1000000) { // BFS has found path here
            int dist72 = loc72.distanceSquaredTo(target);
            if (dist72 < bestScore) {
                bestScore = dist72;
                bestDir = dir72;
                bestEstLoc = loc72;;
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
        
        if (value58 < 1000000) { // BFS has found path here
            int dist58 = loc58.distanceSquaredTo(target);
            if (dist58 < bestScore) {
                bestScore = dist58;
                bestDir = dir58;
                bestEstLoc = loc58;;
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
        
        if (value82 < 1000000) { // BFS has found path here
            int dist82 = loc82.distanceSquaredTo(target);
            if (dist82 < bestScore) {
                bestScore = dist82;
                bestDir = dir82;
                bestEstLoc = loc82;;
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
        
        if (value39 < 1000000) { // BFS has found path here
            int dist39 = loc39.distanceSquaredTo(target);
            if (dist39 < bestScore) {
                bestScore = dist39;
                bestDir = dir39;
                bestEstLoc = loc39;;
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
        
        if (value69 < 1000000) { // BFS has found path here
            int dist69 = loc69.distanceSquaredTo(target);
            if (dist69 < bestScore) {
                bestScore = dist69;
                bestDir = dir69;
                bestEstLoc = loc69;;
            }
        }
        
        if (value73 < 1000000) { // BFS has found path here
            int dist73 = loc73.distanceSquaredTo(target);
            if (dist73 < bestScore) {
                bestScore = dist73;
                bestDir = dir73;
                bestEstLoc = loc73;;
            }
        }
        
        if (value81 < 1000000) { // BFS has found path here
            int dist81 = loc81.distanceSquaredTo(target);
            if (dist81 < bestScore) {
                bestScore = dist81;
                bestDir = dir81;
                bestEstLoc = loc81;;
            }
        }
        
        if (value83 < 1000000) { // BFS has found path here
            int dist83 = loc83.distanceSquaredTo(target);
            if (dist83 < bestScore) {
                bestScore = dist83;
                bestDir = dir83;
                bestEstLoc = loc83;;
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
        
        if (value40 < 1000000) { // BFS has found path here
            int dist40 = loc40.distanceSquaredTo(target);
            if (dist40 < bestScore) {
                bestScore = dist40;
                bestDir = dir40;
                bestEstLoc = loc40;;
            }
        }
        
        if (value80 < 1000000) { // BFS has found path here
            int dist80 = loc80.distanceSquaredTo(target);
            if (dist80 < bestScore) {
                bestScore = dist80;
                bestDir = dir80;
                bestEstLoc = loc80;;
            }
        }
        
        if (value84 < 1000000) { // BFS has found path here
            int dist84 = loc84.distanceSquaredTo(target);
            if (dist84 < bestScore) {
                bestScore = dist84;
                bestDir = dir84;
                bestEstLoc = loc84;;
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
        
        if (value57 < 1000000) { // BFS has found path here
            int dist57 = loc57.distanceSquaredTo(target);
            if (dist57 < bestScore) {
                bestScore = dist57;
                bestDir = dir57;
                bestEstLoc = loc57;;
            }
        }
        
        if (value63 < 1000000) { // BFS has found path here
            int dist63 = loc63.distanceSquaredTo(target);
            if (dist63 < bestScore) {
                bestScore = dist63;
                bestDir = dir63;
                bestEstLoc = loc63;;
            }
        }
        
        if (value93 < 1000000) { // BFS has found path here
            int dist93 = loc93.distanceSquaredTo(target);
            if (dist93 < bestScore) {
                bestScore = dist93;
                bestDir = dir93;
                bestEstLoc = loc93;;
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
        
        if (value28 < 1000000) { // BFS has found path here
            int dist28 = loc28.distanceSquaredTo(target);
            if (dist28 < bestScore) {
                bestScore = dist28;
                bestDir = dir28;
                bestEstLoc = loc28;;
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
        
        if (value68 < 1000000) { // BFS has found path here
            int dist68 = loc68.distanceSquaredTo(target);
            if (dist68 < bestScore) {
                bestScore = dist68;
                bestDir = dir68;
                bestEstLoc = loc68;;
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
        
        if (value92 < 1000000) { // BFS has found path here
            int dist92 = loc92.distanceSquaredTo(target);
            if (dist92 < bestScore) {
                bestScore = dist92;
                bestDir = dir92;
                bestEstLoc = loc92;;
            }
        }
        
        if (value94 < 1000000) { // BFS has found path here
            int dist94 = loc94.distanceSquaredTo(target);
            if (dist94 < bestScore) {
                bestScore = dist94;
                bestDir = dir94;
                bestEstLoc = loc94;;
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
        
        if (value29 < 1000000) { // BFS has found path here
            int dist29 = loc29.distanceSquaredTo(target);
            if (dist29 < bestScore) {
                bestScore = dist29;
                bestDir = dir29;
                bestEstLoc = loc29;;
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
        
        if (value41 < 1000000) { // BFS has found path here
            int dist41 = loc41.distanceSquaredTo(target);
            if (dist41 < bestScore) {
                bestScore = dist41;
                bestDir = dir41;
                bestEstLoc = loc41;;
            }
        }
        
        if (value79 < 1000000) { // BFS has found path here
            int dist79 = loc79.distanceSquaredTo(target);
            if (dist79 < bestScore) {
                bestScore = dist79;
                bestDir = dir79;
                bestEstLoc = loc79;;
            }
        }
        
        if (value85 < 1000000) { // BFS has found path here
            int dist85 = loc85.distanceSquaredTo(target);
            if (dist85 < bestScore) {
                bestScore = dist85;
                bestDir = dir85;
                bestEstLoc = loc85;;
            }
        }
        
        if (value91 < 1000000) { // BFS has found path here
            int dist91 = loc91.distanceSquaredTo(target);
            if (dist91 < bestScore) {
                bestScore = dist91;
                bestDir = dir91;
                bestEstLoc = loc91;;
            }
        }
        
        if (value95 < 1000000) { // BFS has found path here
            int dist95 = loc95.distanceSquaredTo(target);
            if (dist95 < bestScore) {
                bestScore = dist95;
                bestDir = dir95;
                bestEstLoc = loc95;;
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
        
        if (value56 < 1000000) { // BFS has found path here
            int dist56 = loc56.distanceSquaredTo(target);
            if (dist56 < bestScore) {
                bestScore = dist56;
                bestDir = dir56;
                bestEstLoc = loc56;;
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
        
        if (value104 < 1000000) { // BFS has found path here
            int dist104 = loc104.distanceSquaredTo(target);
            if (dist104 < bestScore) {
                bestScore = dist104;
                bestDir = dir104;
                bestEstLoc = loc104;;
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
        
        if (value17 < 1000000) { // BFS has found path here
            int dist17 = loc17.distanceSquaredTo(target);
            if (dist17 < bestScore) {
                bestScore = dist17;
                bestDir = dir17;
                bestEstLoc = loc17;;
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
        
        if (value67 < 1000000) { // BFS has found path here
            int dist67 = loc67.distanceSquaredTo(target);
            if (dist67 < bestScore) {
                bestScore = dist67;
                bestDir = dir67;
                bestEstLoc = loc67;;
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
        
        if (value103 < 1000000) { // BFS has found path here
            int dist103 = loc103.distanceSquaredTo(target);
            if (dist103 < bestScore) {
                bestScore = dist103;
                bestDir = dir103;
                bestEstLoc = loc103;;
            }
        }
        
        if (value105 < 1000000) { // BFS has found path here
            int dist105 = loc105.distanceSquaredTo(target);
            if (dist105 < bestScore) {
                bestScore = dist105;
                bestDir = dir105;
                bestEstLoc = loc105;;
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
        
        if (value30 < 1000000) { // BFS has found path here
            int dist30 = loc30.distanceSquaredTo(target);
            if (dist30 < bestScore) {
                bestScore = dist30;
                bestDir = dir30;
                bestEstLoc = loc30;;
            }
        }
        
        if (value90 < 1000000) { // BFS has found path here
            int dist90 = loc90.distanceSquaredTo(target);
            if (dist90 < bestScore) {
                bestScore = dist90;
                bestDir = dir90;
                bestEstLoc = loc90;;
            }
        }
        
        if (value96 < 1000000) { // BFS has found path here
            int dist96 = loc96.distanceSquaredTo(target);
            if (dist96 < bestScore) {
                bestScore = dist96;
                bestDir = dir96;
                bestEstLoc = loc96;;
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
        
        if (value18 < 1000000) { // BFS has found path here
            int dist18 = loc18.distanceSquaredTo(target);
            if (dist18 < bestScore) {
                bestScore = dist18;
                bestDir = dir18;
                bestEstLoc = loc18;;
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
        
        if (value42 < 1000000) { // BFS has found path here
            int dist42 = loc42.distanceSquaredTo(target);
            if (dist42 < bestScore) {
                bestScore = dist42;
                bestDir = dir42;
                bestEstLoc = loc42;;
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
        
        if (value86 < 1000000) { // BFS has found path here
            int dist86 = loc86.distanceSquaredTo(target);
            if (dist86 < bestScore) {
                bestScore = dist86;
                bestDir = dir86;
                bestEstLoc = loc86;;
            }
        }
        
        if (value102 < 1000000) { // BFS has found path here
            int dist102 = loc102.distanceSquaredTo(target);
            if (dist102 < bestScore) {
                bestScore = dist102;
                bestDir = dir102;
                bestEstLoc = loc102;;
            }
        }
        
        if (value106 < 1000000) { // BFS has found path here
            int dist106 = loc106.distanceSquaredTo(target);
            if (dist106 < bestScore) {
                bestScore = dist106;
                bestDir = dir106;
                bestEstLoc = loc106;;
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
        
        if (value13 < 1000000) { // BFS has found path here
            int dist13 = loc13.distanceSquaredTo(target);
            if (dist13 < bestScore) {
                bestScore = dist13;
                bestDir = dir13;
                bestEstLoc = loc13;;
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
        
        if (value23 < 1000000) { // BFS has found path here
            int dist23 = loc23.distanceSquaredTo(target);
            if (dist23 < bestScore) {
                bestScore = dist23;
                bestDir = dir23;
                bestEstLoc = loc23;;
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
        
        if (value55 < 1000000) { // BFS has found path here
            int dist55 = loc55.distanceSquaredTo(target);
            if (dist55 < bestScore) {
                bestScore = dist55;
                bestDir = dir55;
                bestEstLoc = loc55;;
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
        
        if (value89 < 1000000) { // BFS has found path here
            int dist89 = loc89.distanceSquaredTo(target);
            if (dist89 < bestScore) {
                bestScore = dist89;
                bestDir = dir89;
                bestEstLoc = loc89;;
            }
        }
        
        if (value97 < 1000000) { // BFS has found path here
            int dist97 = loc97.distanceSquaredTo(target);
            if (dist97 < bestScore) {
                bestScore = dist97;
                bestDir = dir97;
                bestEstLoc = loc97;;
            }
        }
        
        if (value101 < 1000000) { // BFS has found path here
            int dist101 = loc101.distanceSquaredTo(target);
            if (dist101 < bestScore) {
                bestScore = dist101;
                bestDir = dir101;
                bestEstLoc = loc101;;
            }
        }
        
        if (value107 < 1000000) { // BFS has found path here
            int dist107 = loc107.distanceSquaredTo(target);
            if (dist107 < bestScore) {
                bestScore = dist107;
                bestDir = dir107;
                bestEstLoc = loc107;;
            }
        }
        
        if (value115 < 1000000) { // BFS has found path here
            int dist115 = loc115.distanceSquaredTo(target);
            if (dist115 < bestScore) {
                bestScore = dist115;
                bestDir = dir115;
                bestEstLoc = loc115;;
            }
        }
        

        if(bestEstLoc != null) rc.setIndicatorDot(bestEstLoc, 255,255,0);
        return bestDir;
    }

    public static int getBFSValue(MapLocation target) throws GameActionException {        
        int dx = target.x - rc.getLocation().x;
        int dy = target.y - rc.getLocation().y;

        switch(dx) {
        case -5:
            switch(dy) {
            
                case 0: 
                    return value55;
            }
            break;
        case -4:
            switch(dy) {
            
                case -3: 
                    return value89;
                case -2: 
                    return value78;
                case -1: 
                    return value67;
                case 0: 
                    return value56;
                case 1: 
                    return value45;
                case 2: 
                    return value34;
                case 3: 
                    return value23;
            }
            break;
        case -3:
            switch(dy) {
            
                case -4: 
                    return value101;
                case -3: 
                    return value90;
                case -2: 
                    return value79;
                case -1: 
                    return value68;
                case 0: 
                    return value57;
                case 1: 
                    return value46;
                case 2: 
                    return value35;
                case 3: 
                    return value24;
                case 4: 
                    return value13;
            }
            break;
        case -2:
            switch(dy) {
            
                case -4: 
                    return value102;
                case -3: 
                    return value91;
                case -2: 
                    return value80;
                case -1: 
                    return value69;
                case 0: 
                    return value58;
                case 1: 
                    return value47;
                case 2: 
                    return value36;
                case 3: 
                    return value25;
                case 4: 
                    return value14;
            }
            break;
        case -1:
            switch(dy) {
            
                case -4: 
                    return value103;
                case -3: 
                    return value92;
                case -2: 
                    return value81;
                case -1: 
                    return value70;
                case 0: 
                    return value59;
                case 1: 
                    return value48;
                case 2: 
                    return value37;
                case 3: 
                    return value26;
                case 4: 
                    return value15;
            }
            break;
        case 0:
            switch(dy) {
            
                case -5: 
                    return value115;
                case -4: 
                    return value104;
                case -3: 
                    return value93;
                case -2: 
                    return value82;
                case -1: 
                    return value71;
                case 0: 
                    return value60;
                case 1: 
                    return value49;
                case 2: 
                    return value38;
                case 3: 
                    return value27;
                case 4: 
                    return value16;
                case 5: 
                    return value5;
            }
            break;
        case 1:
            switch(dy) {
            
                case -4: 
                    return value105;
                case -3: 
                    return value94;
                case -2: 
                    return value83;
                case -1: 
                    return value72;
                case 0: 
                    return value61;
                case 1: 
                    return value50;
                case 2: 
                    return value39;
                case 3: 
                    return value28;
                case 4: 
                    return value17;
            }
            break;
        case 2:
            switch(dy) {
            
                case -4: 
                    return value106;
                case -3: 
                    return value95;
                case -2: 
                    return value84;
                case -1: 
                    return value73;
                case 0: 
                    return value62;
                case 1: 
                    return value51;
                case 2: 
                    return value40;
                case 3: 
                    return value29;
                case 4: 
                    return value18;
            }
            break;
        case 3:
            switch(dy) {
            
                case -4: 
                    return value107;
                case -3: 
                    return value96;
                case -2: 
                    return value85;
                case -1: 
                    return value74;
                case 0: 
                    return value63;
                case 1: 
                    return value52;
                case 2: 
                    return value41;
                case 3: 
                    return value30;
                case 4: 
                    return value19;
            }
            break;
        case 4:
            switch(dy) {
            
                case -3: 
                    return value97;
                case -2: 
                    return value86;
                case -1: 
                    return value75;
                case 0: 
                    return value64;
                case 1: 
                    return value53;
                case 2: 
                    return value42;
                case 3: 
                    return value31;
            }
            break;
        case 5:
            switch(dy) {
            
                case 0: 
                    return value65;
            }
            break;
        
        }
        return 1000000;
    }

}