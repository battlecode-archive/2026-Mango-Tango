package current;
import battlecode.common.*;

public class BabyVision extends BaseRobot {

    

    // Local vision, dirtCount counts the number of dirt in a 3x3 grid, and 9999 if there is a wall
    static MapLocation loc250;
    static Direction dir250;
    static MapInfo map250;
    static int passability250;
    static int dirtCount250;
    static MapLocation loc251;
    static Direction dir251;
    static MapInfo map251;
    static int passability251;
    static int dirtCount251;
    static MapLocation loc252;
    static Direction dir252;
    static MapInfo map252;
    static int passability252;
    static int dirtCount252;
    static MapLocation loc253;
    static Direction dir253;
    static MapInfo map253;
    static int passability253;
    static int dirtCount253;
    static MapLocation loc254;
    static Direction dir254;
    static MapInfo map254;
    static int passability254;
    static int dirtCount254;
    static MapLocation loc255;
    static Direction dir255;
    static MapInfo map255;
    static int passability255;
    static int dirtCount255;
    static MapLocation loc256;
    static Direction dir256;
    static MapInfo map256;
    static int passability256;
    static int dirtCount256;
    static MapLocation loc257;
    static Direction dir257;
    static MapInfo map257;
    static int passability257;
    static int dirtCount257;
    static MapLocation loc258;
    static Direction dir258;
    static MapInfo map258;
    static int passability258;
    static int dirtCount258;
    static MapLocation loc259;
    static Direction dir259;
    static MapInfo map259;
    static int passability259;
    static int dirtCount259;
    static MapLocation loc260;
    static Direction dir260;
    static MapInfo map260;
    static int passability260;
    static int dirtCount260;
    static MapLocation loc261;
    static Direction dir261;
    static MapInfo map261;
    static int passability261;
    static int dirtCount261;
    static MapLocation loc241;
    static Direction dir241;
    static MapInfo map241;
    static int passability241;
    static int dirtCount241;
    static MapLocation loc232;
    static Direction dir232;
    static MapInfo map232;
    static int passability232;
    static int dirtCount232;
    static MapLocation loc223;
    static Direction dir223;
    static MapInfo map223;
    static int passability223;
    static int dirtCount223;
    static MapLocation loc214;
    static Direction dir214;
    static MapInfo map214;
    static int passability214;
    static int dirtCount214;
    static MapLocation loc205;
    static Direction dir205;
    static MapInfo map205;
    static int passability205;
    static int dirtCount205;
    static MapLocation loc196;
    static Direction dir196;
    static MapInfo map196;
    static int passability196;
    static int dirtCount196;
    static MapLocation loc187;
    static Direction dir187;
    static MapInfo map187;
    static int passability187;
    static int dirtCount187;
    static MapLocation loc178;
    static Direction dir178;
    static MapInfo map178;
    static int passability178;
    static int dirtCount178;
    static MapLocation loc169;
    static Direction dir169;
    static MapInfo map169;
    static int passability169;
    static int dirtCount169;
    static MapLocation loc262;
    static Direction dir262;
    static MapInfo map262;
    static int passability262;
    static int dirtCount262;
    static MapLocation loc263;
    static Direction dir263;
    static MapInfo map263;
    static int passability263;
    static int dirtCount263;
    static MapLocation loc242;
    static Direction dir242;
    static MapInfo map242;
    static int passability242;
    static int dirtCount242;
    static MapLocation loc233;
    static Direction dir233;
    static MapInfo map233;
    static int passability233;
    static int dirtCount233;
    static MapLocation loc224;
    static Direction dir224;
    static MapInfo map224;
    static int passability224;
    static int dirtCount224;
    static MapLocation loc215;
    static Direction dir215;
    static MapInfo map215;
    static int passability215;
    static int dirtCount215;
    static MapLocation loc206;
    static Direction dir206;
    static MapInfo map206;
    static int passability206;
    static int dirtCount206;
    static MapLocation loc197;
    static Direction dir197;
    static MapInfo map197;
    static int passability197;
    static int dirtCount197;
    static MapLocation loc188;
    static Direction dir188;
    static MapInfo map188;
    static int passability188;
    static int dirtCount188;
    static MapLocation loc179;
    static Direction dir179;
    static MapInfo map179;
    static int passability179;
    static int dirtCount179;
    static MapLocation loc170;
    static Direction dir170;
    static MapInfo map170;
    static int passability170;
    static int dirtCount170;
    static MapLocation loc264;
    static Direction dir264;
    static MapInfo map264;
    static int passability264;
    static int dirtCount264;
    static MapLocation loc265;
    static Direction dir265;
    static MapInfo map265;
    static int passability265;
    static int dirtCount265;
    static MapLocation loc243;
    static Direction dir243;
    static MapInfo map243;
    static int passability243;
    static int dirtCount243;
    static MapLocation loc234;
    static Direction dir234;
    static MapInfo map234;
    static int passability234;
    static int dirtCount234;
    static MapLocation loc225;
    static Direction dir225;
    static MapInfo map225;
    static int passability225;
    static int dirtCount225;
    static MapLocation loc216;
    static Direction dir216;
    static MapInfo map216;
    static int passability216;
    static int dirtCount216;
    static MapLocation loc207;
    static Direction dir207;
    static MapInfo map207;
    static int passability207;
    static int dirtCount207;
    static MapLocation loc198;
    static Direction dir198;
    static MapInfo map198;
    static int passability198;
    static int dirtCount198;
    static MapLocation loc189;
    static Direction dir189;
    static MapInfo map189;
    static int passability189;
    static int dirtCount189;
    static MapLocation loc180;
    static Direction dir180;
    static MapInfo map180;
    static int passability180;
    static int dirtCount180;
    static MapLocation loc171;
    static Direction dir171;
    static MapInfo map171;
    static int passability171;
    static int dirtCount171;
    static MapLocation loc266;
    static Direction dir266;
    static MapInfo map266;
    static int passability266;
    static int dirtCount266;
    static MapLocation loc267;
    static Direction dir267;
    static MapInfo map267;
    static int passability267;
    static int dirtCount267;
    static MapLocation loc244;
    static Direction dir244;
    static MapInfo map244;
    static int passability244;
    static int dirtCount244;
    static MapLocation loc235;
    static Direction dir235;
    static MapInfo map235;
    static int passability235;
    static int dirtCount235;
    static MapLocation loc226;
    static Direction dir226;
    static MapInfo map226;
    static int passability226;
    static int dirtCount226;
    static MapLocation loc217;
    static Direction dir217;
    static MapInfo map217;
    static int passability217;
    static int dirtCount217;
    static MapLocation loc208;
    static Direction dir208;
    static MapInfo map208;
    static int passability208;
    static int dirtCount208;
    static MapLocation loc199;
    static Direction dir199;
    static MapInfo map199;
    static int passability199;
    static int dirtCount199;
    static MapLocation loc190;
    static Direction dir190;
    static MapInfo map190;
    static int passability190;
    static int dirtCount190;
    static MapLocation loc181;
    static Direction dir181;
    static MapInfo map181;
    static int passability181;
    static int dirtCount181;
    static MapLocation loc172;
    static Direction dir172;
    static MapInfo map172;
    static int passability172;
    static int dirtCount172;
    static MapLocation loc268;
    static Direction dir268;
    static MapInfo map268;
    static int passability268;
    static int dirtCount268;
    static MapLocation loc269;
    static Direction dir269;
    static MapInfo map269;
    static int passability269;
    static int dirtCount269;
    static MapLocation loc245;
    static Direction dir245;
    static MapInfo map245;
    static int passability245;
    static int dirtCount245;
    static MapLocation loc236;
    static Direction dir236;
    static MapInfo map236;
    static int passability236;
    static int dirtCount236;
    static MapLocation loc227;
    static Direction dir227;
    static MapInfo map227;
    static int passability227;
    static int dirtCount227;
    static MapLocation loc218;
    static Direction dir218;
    static MapInfo map218;
    static int passability218;
    static int dirtCount218;
    static MapLocation loc209;
    static Direction dir209;
    static MapInfo map209;
    static int passability209;
    static int dirtCount209;
    static MapLocation loc200;
    static Direction dir200;
    static MapInfo map200;
    static int passability200;
    static int dirtCount200;
    static MapLocation loc191;
    static Direction dir191;
    static MapInfo map191;
    static int passability191;
    static int dirtCount191;
    static MapLocation loc182;
    static Direction dir182;
    static MapInfo map182;
    static int passability182;
    static int dirtCount182;
    static MapLocation loc173;
    static Direction dir173;
    static MapInfo map173;
    static int passability173;
    static int dirtCount173;
    static MapLocation loc270;
    static Direction dir270;
    static MapInfo map270;
    static int passability270;
    static int dirtCount270;
    static MapLocation loc271;
    static Direction dir271;
    static MapInfo map271;
    static int passability271;
    static int dirtCount271;
    static MapLocation loc246;
    static Direction dir246;
    static MapInfo map246;
    static int passability246;
    static int dirtCount246;
    static MapLocation loc237;
    static Direction dir237;
    static MapInfo map237;
    static int passability237;
    static int dirtCount237;
    static MapLocation loc228;
    static Direction dir228;
    static MapInfo map228;
    static int passability228;
    static int dirtCount228;
    static MapLocation loc219;
    static Direction dir219;
    static MapInfo map219;
    static int passability219;
    static int dirtCount219;
    static MapLocation loc210;
    static Direction dir210;
    static MapInfo map210;
    static int passability210;
    static int dirtCount210;
    static MapLocation loc201;
    static Direction dir201;
    static MapInfo map201;
    static int passability201;
    static int dirtCount201;
    static MapLocation loc192;
    static Direction dir192;
    static MapInfo map192;
    static int passability192;
    static int dirtCount192;
    static MapLocation loc183;
    static Direction dir183;
    static MapInfo map183;
    static int passability183;
    static int dirtCount183;
    static MapLocation loc174;
    static Direction dir174;
    static MapInfo map174;
    static int passability174;
    static int dirtCount174;
    static MapLocation loc272;
    static Direction dir272;
    static MapInfo map272;
    static int passability272;
    static int dirtCount272;
    static MapLocation loc273;
    static Direction dir273;
    static MapInfo map273;
    static int passability273;
    static int dirtCount273;
    static MapLocation loc247;
    static Direction dir247;
    static MapInfo map247;
    static int passability247;
    static int dirtCount247;
    static MapLocation loc238;
    static Direction dir238;
    static MapInfo map238;
    static int passability238;
    static int dirtCount238;
    static MapLocation loc229;
    static Direction dir229;
    static MapInfo map229;
    static int passability229;
    static int dirtCount229;
    static MapLocation loc220;
    static Direction dir220;
    static MapInfo map220;
    static int passability220;
    static int dirtCount220;
    static MapLocation loc211;
    static Direction dir211;
    static MapInfo map211;
    static int passability211;
    static int dirtCount211;
    static MapLocation loc202;
    static Direction dir202;
    static MapInfo map202;
    static int passability202;
    static int dirtCount202;
    static MapLocation loc193;
    static Direction dir193;
    static MapInfo map193;
    static int passability193;
    static int dirtCount193;
    static MapLocation loc184;
    static Direction dir184;
    static MapInfo map184;
    static int passability184;
    static int dirtCount184;
    static MapLocation loc175;
    static Direction dir175;
    static MapInfo map175;
    static int passability175;
    static int dirtCount175;
    static MapLocation loc274;
    static Direction dir274;
    static MapInfo map274;
    static int passability274;
    static int dirtCount274;
    static MapLocation loc275;
    static Direction dir275;
    static MapInfo map275;
    static int passability275;
    static int dirtCount275;
    static MapLocation loc248;
    static Direction dir248;
    static MapInfo map248;
    static int passability248;
    static int dirtCount248;
    static MapLocation loc239;
    static Direction dir239;
    static MapInfo map239;
    static int passability239;
    static int dirtCount239;
    static MapLocation loc230;
    static Direction dir230;
    static MapInfo map230;
    static int passability230;
    static int dirtCount230;
    static MapLocation loc221;
    static Direction dir221;
    static MapInfo map221;
    static int passability221;
    static int dirtCount221;
    static MapLocation loc212;
    static Direction dir212;
    static MapInfo map212;
    static int passability212;
    static int dirtCount212;
    static MapLocation loc203;
    static Direction dir203;
    static MapInfo map203;
    static int passability203;
    static int dirtCount203;
    static MapLocation loc194;
    static Direction dir194;
    static MapInfo map194;
    static int passability194;
    static int dirtCount194;
    static MapLocation loc185;
    static Direction dir185;
    static MapInfo map185;
    static int passability185;
    static int dirtCount185;
    static MapLocation loc176;
    static Direction dir176;
    static MapInfo map176;
    static int passability176;
    static int dirtCount176;
    static MapLocation loc276;
    static Direction dir276;
    static MapInfo map276;
    static int passability276;
    static int dirtCount276;
    static MapLocation loc277;
    static Direction dir277;
    static MapInfo map277;
    static int passability277;
    static int dirtCount277;
    static MapLocation loc249;
    static Direction dir249;
    static MapInfo map249;
    static int passability249;
    static int dirtCount249;
    static MapLocation loc240;
    static Direction dir240;
    static MapInfo map240;
    static int passability240;
    static int dirtCount240;
    static MapLocation loc231;
    static Direction dir231;
    static MapInfo map231;
    static int passability231;
    static int dirtCount231;
    static MapLocation loc222;
    static Direction dir222;
    static MapInfo map222;
    static int passability222;
    static int dirtCount222;
    static MapLocation loc213;
    static Direction dir213;
    static MapInfo map213;
    static int passability213;
    static int dirtCount213;
    static MapLocation loc204;
    static Direction dir204;
    static MapInfo map204;
    static int passability204;
    static int dirtCount204;
    static MapLocation loc195;
    static Direction dir195;
    static MapInfo map195;
    static int passability195;
    static int dirtCount195;
    static MapLocation loc186;
    static Direction dir186;
    static MapInfo map186;
    static int passability186;
    static int dirtCount186;
    static MapLocation loc177;
    static Direction dir177;
    static MapInfo map177;
    static int passability177;
    static int dirtCount177;
    static MapLocation loc278;
    static Direction dir278;
    static MapInfo map278;
    static int passability278;
    static int dirtCount278;
    static MapLocation loc279;
    static Direction dir279;
    static MapInfo map279;
    static int passability279;
    static int dirtCount279;
    static MapLocation loc280;
    static Direction dir280;
    static MapInfo map280;
    static int passability280;
    static int dirtCount280;
    static MapLocation loc281;
    static Direction dir281;
    static MapInfo map281;
    static int passability281;
    static int dirtCount281;
    static MapLocation loc282;
    static Direction dir282;
    static MapInfo map282;
    static int passability282;
    static int dirtCount282;
    static MapLocation loc283;
    static Direction dir283;
    static MapInfo map283;
    static int passability283;
    static int dirtCount283;
    static MapLocation loc284;
    static Direction dir284;
    static MapInfo map284;
    static int passability284;
    static int dirtCount284;
    static MapLocation loc285;
    static Direction dir285;
    static MapInfo map285;
    static int passability285;
    static int dirtCount285;
    static MapLocation loc286;
    static Direction dir286;
    static MapInfo map286;
    static int passability286;
    static int dirtCount286;
    static MapLocation loc287;
    static Direction dir287;
    static MapInfo map287;
    static int passability287;
    static int dirtCount287;
    static MapLocation loc288;
    static Direction dir288;
    static MapInfo map288;
    static int passability288;
    static int dirtCount288;
    static MapLocation loc289;
    static Direction dir289;
    static MapInfo map289;
    static int passability289;
    static int dirtCount289;
    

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
        loc209 = rc.getLocation();
        map209 = rc.senseMapInfo(loc209);
        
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
        
        
        
            switch(rc.getDirection()) {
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
                
        loc200 = rc.getLocation().translate(0, 1);
        if (rc.onTheMap(loc200)) {
            map200 = rc.senseMapInfo(loc200);
            if(map200.isWall()) {
                passability200 = 9999;
                localWall3 |= (1 << 4);
            } else if(map200.isDirt()) passability200 = 1;
            else passability200 = 0;
        } else {
            map200 = null;
        }
        
                
        loc199 = rc.getLocation().translate(-1, 1);
        if (rc.onTheMap(loc199)) {
            map199 = rc.senseMapInfo(loc199);
            if(map199.isWall()) {
                passability199 = 9999;
                localWall3 |= (1 << 5);
            } else if(map199.isDirt()) passability199 = 1;
            else passability199 = 0;
        } else {
            map199 = null;
        }
        
                
        loc201 = rc.getLocation().translate(1, 1);
        if (rc.onTheMap(loc201)) {
            map201 = rc.senseMapInfo(loc201);
            if(map201.isWall()) {
                passability201 = 9999;
                localWall3 |= (1 << 3);
            } else if(map201.isDirt()) passability201 = 1;
            else passability201 = 0;
        } else {
            map201 = null;
        }
        
                
        loc191 = rc.getLocation().translate(0, 2);
        if (rc.onTheMap(loc191)) {
            map191 = rc.senseMapInfo(loc191);
            if(map191.isWall()) {
                passability191 = 9999;
                localWall2 |= (1 << 4);
            } else if(map191.isDirt()) passability191 = 1;
            else passability191 = 0;
        } else {
            map191 = null;
        }
        
                
        loc190 = rc.getLocation().translate(-1, 2);
        if (rc.onTheMap(loc190)) {
            map190 = rc.senseMapInfo(loc190);
            if(map190.isWall()) {
                passability190 = 9999;
                localWall2 |= (1 << 5);
            } else if(map190.isDirt()) passability190 = 1;
            else passability190 = 0;
        } else {
            map190 = null;
        }
        
                
        loc192 = rc.getLocation().translate(1, 2);
        if (rc.onTheMap(loc192)) {
            map192 = rc.senseMapInfo(loc192);
            if(map192.isWall()) {
                passability192 = 9999;
                localWall2 |= (1 << 3);
            } else if(map192.isDirt()) passability192 = 1;
            else passability192 = 0;
        } else {
            map192 = null;
        }
        
                
        loc189 = rc.getLocation().translate(-2, 2);
        if (rc.onTheMap(loc189)) {
            map189 = rc.senseMapInfo(loc189);
            if(map189.isWall()) {
                passability189 = 9999;
                localWall2 |= (1 << 6);
            } else if(map189.isDirt()) passability189 = 1;
            else passability189 = 0;
        } else {
            map189 = null;
        }
        
                
        loc193 = rc.getLocation().translate(2, 2);
        if (rc.onTheMap(loc193)) {
            map193 = rc.senseMapInfo(loc193);
            if(map193.isWall()) {
                passability193 = 9999;
                localWall2 |= (1 << 2);
            } else if(map193.isDirt()) passability193 = 1;
            else passability193 = 0;
        } else {
            map193 = null;
        }
        
                
        loc182 = rc.getLocation().translate(0, 3);
        if (rc.onTheMap(loc182)) {
            map182 = rc.senseMapInfo(loc182);
            if(map182.isWall()) {
                passability182 = 9999;
                localWall1 |= (1 << 4);
            } else if(map182.isDirt()) passability182 = 1;
            else passability182 = 0;
        } else {
            map182 = null;
        }
        
                
        loc181 = rc.getLocation().translate(-1, 3);
        if (rc.onTheMap(loc181)) {
            map181 = rc.senseMapInfo(loc181);
            if(map181.isWall()) {
                passability181 = 9999;
                localWall1 |= (1 << 5);
            } else if(map181.isDirt()) passability181 = 1;
            else passability181 = 0;
        } else {
            map181 = null;
        }
        
                
        loc183 = rc.getLocation().translate(1, 3);
        if (rc.onTheMap(loc183)) {
            map183 = rc.senseMapInfo(loc183);
            if(map183.isWall()) {
                passability183 = 9999;
                localWall1 |= (1 << 3);
            } else if(map183.isDirt()) passability183 = 1;
            else passability183 = 0;
        } else {
            map183 = null;
        }
        
                
        loc180 = rc.getLocation().translate(-2, 3);
        if (rc.onTheMap(loc180)) {
            map180 = rc.senseMapInfo(loc180);
            if(map180.isWall()) {
                passability180 = 9999;
                localWall1 |= (1 << 6);
            } else if(map180.isDirt()) passability180 = 1;
            else passability180 = 0;
        } else {
            map180 = null;
        }
        
                
        loc184 = rc.getLocation().translate(2, 3);
        if (rc.onTheMap(loc184)) {
            map184 = rc.senseMapInfo(loc184);
            if(map184.isWall()) {
                passability184 = 9999;
                localWall1 |= (1 << 2);
            } else if(map184.isDirt()) passability184 = 1;
            else passability184 = 0;
        } else {
            map184 = null;
        }
        
                
        loc173 = rc.getLocation().translate(0, 4);
        if (rc.onTheMap(loc173)) {
            map173 = rc.senseMapInfo(loc173);
            if(map173.isWall()) {
                passability173 = 9999;
                localWall0 |= (1 << 4);
            } else if(map173.isDirt()) passability173 = 1;
            else passability173 = 0;
        } else {
            map173 = null;
        }
        
                
        loc172 = rc.getLocation().translate(-1, 4);
        if (rc.onTheMap(loc172)) {
            map172 = rc.senseMapInfo(loc172);
            if(map172.isWall()) {
                passability172 = 9999;
                localWall0 |= (1 << 5);
            } else if(map172.isDirt()) passability172 = 1;
            else passability172 = 0;
        } else {
            map172 = null;
        }
        
                
        loc174 = rc.getLocation().translate(1, 4);
        if (rc.onTheMap(loc174)) {
            map174 = rc.senseMapInfo(loc174);
            if(map174.isWall()) {
                passability174 = 9999;
                localWall0 |= (1 << 3);
            } else if(map174.isDirt()) passability174 = 1;
            else passability174 = 0;
        } else {
            map174 = null;
        }
        
                
        loc179 = rc.getLocation().translate(-3, 3);
        if (rc.onTheMap(loc179)) {
            map179 = rc.senseMapInfo(loc179);
            if(map179.isWall()) {
                passability179 = 9999;
                localWall1 |= (1 << 7);
            } else if(map179.isDirt()) passability179 = 1;
            else passability179 = 0;
        } else {
            map179 = null;
        }
        
                
        loc185 = rc.getLocation().translate(3, 3);
        if (rc.onTheMap(loc185)) {
            map185 = rc.senseMapInfo(loc185);
            if(map185.isWall()) {
                passability185 = 9999;
                localWall1 |= (1 << 1);
            } else if(map185.isDirt()) passability185 = 1;
            else passability185 = 0;
        } else {
            map185 = null;
        }
        
                
        loc171 = rc.getLocation().translate(-2, 4);
        if (rc.onTheMap(loc171)) {
            map171 = rc.senseMapInfo(loc171);
            if(map171.isWall()) {
                passability171 = 9999;
                localWall0 |= (1 << 6);
            } else if(map171.isDirt()) passability171 = 1;
            else passability171 = 0;
        } else {
            map171 = null;
        }
        
                
        loc175 = rc.getLocation().translate(2, 4);
        if (rc.onTheMap(loc175)) {
            map175 = rc.senseMapInfo(loc175);
            if(map175.isWall()) {
                passability175 = 9999;
                localWall0 |= (1 << 2);
            } else if(map175.isDirt()) passability175 = 1;
            else passability175 = 0;
        } else {
            map175 = null;
        }
        
                break;
            
                case Direction.NORTHEAST:
                localSeen0 = 0b001110000;
                localSeen1 = 0b011110000;
                localSeen2 = 0b111110000;
                localSeen3 = 0b111110000;
                localSeen4 = 0b111110000;
                localSeen5 = 0b000000000;
                localSeen6 = 0b000000000;
                localSeen7 = 0b000000000;
                localSeen8 = 0b000000000;
                
        loc209 = rc.getLocation().translate(0, 0);
        if (rc.onTheMap(loc209)) {
            map209 = rc.senseMapInfo(loc209);
            if(map209.isWall()) {
                passability209 = 9999;
                localWall4 |= (1 << 4);
            } else if(map209.isDirt()) passability209 = 1;
            else passability209 = 0;
        } else {
            map209 = null;
        }
        
                
        loc200 = rc.getLocation().translate(0, 1);
        if (rc.onTheMap(loc200)) {
            map200 = rc.senseMapInfo(loc200);
            if(map200.isWall()) {
                passability200 = 9999;
                localWall3 |= (1 << 4);
            } else if(map200.isDirt()) passability200 = 1;
            else passability200 = 0;
        } else {
            map200 = null;
        }
        
                
        loc210 = rc.getLocation().translate(1, 0);
        if (rc.onTheMap(loc210)) {
            map210 = rc.senseMapInfo(loc210);
            if(map210.isWall()) {
                passability210 = 9999;
                localWall4 |= (1 << 3);
            } else if(map210.isDirt()) passability210 = 1;
            else passability210 = 0;
        } else {
            map210 = null;
        }
        
                
        loc201 = rc.getLocation().translate(1, 1);
        if (rc.onTheMap(loc201)) {
            map201 = rc.senseMapInfo(loc201);
            if(map201.isWall()) {
                passability201 = 9999;
                localWall3 |= (1 << 3);
            } else if(map201.isDirt()) passability201 = 1;
            else passability201 = 0;
        } else {
            map201 = null;
        }
        
                
        loc191 = rc.getLocation().translate(0, 2);
        if (rc.onTheMap(loc191)) {
            map191 = rc.senseMapInfo(loc191);
            if(map191.isWall()) {
                passability191 = 9999;
                localWall2 |= (1 << 4);
            } else if(map191.isDirt()) passability191 = 1;
            else passability191 = 0;
        } else {
            map191 = null;
        }
        
                
        loc211 = rc.getLocation().translate(2, 0);
        if (rc.onTheMap(loc211)) {
            map211 = rc.senseMapInfo(loc211);
            if(map211.isWall()) {
                passability211 = 9999;
                localWall4 |= (1 << 2);
            } else if(map211.isDirt()) passability211 = 1;
            else passability211 = 0;
        } else {
            map211 = null;
        }
        
                
        loc192 = rc.getLocation().translate(1, 2);
        if (rc.onTheMap(loc192)) {
            map192 = rc.senseMapInfo(loc192);
            if(map192.isWall()) {
                passability192 = 9999;
                localWall2 |= (1 << 3);
            } else if(map192.isDirt()) passability192 = 1;
            else passability192 = 0;
        } else {
            map192 = null;
        }
        
                
        loc202 = rc.getLocation().translate(2, 1);
        if (rc.onTheMap(loc202)) {
            map202 = rc.senseMapInfo(loc202);
            if(map202.isWall()) {
                passability202 = 9999;
                localWall3 |= (1 << 2);
            } else if(map202.isDirt()) passability202 = 1;
            else passability202 = 0;
        } else {
            map202 = null;
        }
        
                
        loc193 = rc.getLocation().translate(2, 2);
        if (rc.onTheMap(loc193)) {
            map193 = rc.senseMapInfo(loc193);
            if(map193.isWall()) {
                passability193 = 9999;
                localWall2 |= (1 << 2);
            } else if(map193.isDirt()) passability193 = 1;
            else passability193 = 0;
        } else {
            map193 = null;
        }
        
                
        loc182 = rc.getLocation().translate(0, 3);
        if (rc.onTheMap(loc182)) {
            map182 = rc.senseMapInfo(loc182);
            if(map182.isWall()) {
                passability182 = 9999;
                localWall1 |= (1 << 4);
            } else if(map182.isDirt()) passability182 = 1;
            else passability182 = 0;
        } else {
            map182 = null;
        }
        
                
        loc212 = rc.getLocation().translate(3, 0);
        if (rc.onTheMap(loc212)) {
            map212 = rc.senseMapInfo(loc212);
            if(map212.isWall()) {
                passability212 = 9999;
                localWall4 |= (1 << 1);
            } else if(map212.isDirt()) passability212 = 1;
            else passability212 = 0;
        } else {
            map212 = null;
        }
        
                
        loc183 = rc.getLocation().translate(1, 3);
        if (rc.onTheMap(loc183)) {
            map183 = rc.senseMapInfo(loc183);
            if(map183.isWall()) {
                passability183 = 9999;
                localWall1 |= (1 << 3);
            } else if(map183.isDirt()) passability183 = 1;
            else passability183 = 0;
        } else {
            map183 = null;
        }
        
                
        loc203 = rc.getLocation().translate(3, 1);
        if (rc.onTheMap(loc203)) {
            map203 = rc.senseMapInfo(loc203);
            if(map203.isWall()) {
                passability203 = 9999;
                localWall3 |= (1 << 1);
            } else if(map203.isDirt()) passability203 = 1;
            else passability203 = 0;
        } else {
            map203 = null;
        }
        
                
        loc184 = rc.getLocation().translate(2, 3);
        if (rc.onTheMap(loc184)) {
            map184 = rc.senseMapInfo(loc184);
            if(map184.isWall()) {
                passability184 = 9999;
                localWall1 |= (1 << 2);
            } else if(map184.isDirt()) passability184 = 1;
            else passability184 = 0;
        } else {
            map184 = null;
        }
        
                
        loc194 = rc.getLocation().translate(3, 2);
        if (rc.onTheMap(loc194)) {
            map194 = rc.senseMapInfo(loc194);
            if(map194.isWall()) {
                passability194 = 9999;
                localWall2 |= (1 << 1);
            } else if(map194.isDirt()) passability194 = 1;
            else passability194 = 0;
        } else {
            map194 = null;
        }
        
                
        loc173 = rc.getLocation().translate(0, 4);
        if (rc.onTheMap(loc173)) {
            map173 = rc.senseMapInfo(loc173);
            if(map173.isWall()) {
                passability173 = 9999;
                localWall0 |= (1 << 4);
            } else if(map173.isDirt()) passability173 = 1;
            else passability173 = 0;
        } else {
            map173 = null;
        }
        
                
        loc213 = rc.getLocation().translate(4, 0);
        if (rc.onTheMap(loc213)) {
            map213 = rc.senseMapInfo(loc213);
            if(map213.isWall()) {
                passability213 = 9999;
                localWall4 |= (1 << 0);
            } else if(map213.isDirt()) passability213 = 1;
            else passability213 = 0;
        } else {
            map213 = null;
        }
        
                
        loc174 = rc.getLocation().translate(1, 4);
        if (rc.onTheMap(loc174)) {
            map174 = rc.senseMapInfo(loc174);
            if(map174.isWall()) {
                passability174 = 9999;
                localWall0 |= (1 << 3);
            } else if(map174.isDirt()) passability174 = 1;
            else passability174 = 0;
        } else {
            map174 = null;
        }
        
                
        loc204 = rc.getLocation().translate(4, 1);
        if (rc.onTheMap(loc204)) {
            map204 = rc.senseMapInfo(loc204);
            if(map204.isWall()) {
                passability204 = 9999;
                localWall3 |= (1 << 0);
            } else if(map204.isDirt()) passability204 = 1;
            else passability204 = 0;
        } else {
            map204 = null;
        }
        
                
        loc185 = rc.getLocation().translate(3, 3);
        if (rc.onTheMap(loc185)) {
            map185 = rc.senseMapInfo(loc185);
            if(map185.isWall()) {
                passability185 = 9999;
                localWall1 |= (1 << 1);
            } else if(map185.isDirt()) passability185 = 1;
            else passability185 = 0;
        } else {
            map185 = null;
        }
        
                
        loc175 = rc.getLocation().translate(2, 4);
        if (rc.onTheMap(loc175)) {
            map175 = rc.senseMapInfo(loc175);
            if(map175.isWall()) {
                passability175 = 9999;
                localWall0 |= (1 << 2);
            } else if(map175.isDirt()) passability175 = 1;
            else passability175 = 0;
        } else {
            map175 = null;
        }
        
                
        loc195 = rc.getLocation().translate(4, 2);
        if (rc.onTheMap(loc195)) {
            map195 = rc.senseMapInfo(loc195);
            if(map195.isWall()) {
                passability195 = 9999;
                localWall2 |= (1 << 0);
            } else if(map195.isDirt()) passability195 = 1;
            else passability195 = 0;
        } else {
            map195 = null;
        }
        
                break;
            
                case Direction.EAST:
                localSeen0 = 0b000000000;
                localSeen1 = 0b010000000;
                localSeen2 = 0b111000000;
                localSeen3 = 0b111100000;
                localSeen4 = 0b111110000;
                localSeen5 = 0b111100000;
                localSeen6 = 0b111000000;
                localSeen7 = 0b010000000;
                localSeen8 = 0b000000000;
                
        loc209 = rc.getLocation().translate(0, 0);
        if (rc.onTheMap(loc209)) {
            map209 = rc.senseMapInfo(loc209);
            if(map209.isWall()) {
                passability209 = 9999;
                localWall4 |= (1 << 4);
            } else if(map209.isDirt()) passability209 = 1;
            else passability209 = 0;
        } else {
            map209 = null;
        }
        
                
        loc210 = rc.getLocation().translate(1, 0);
        if (rc.onTheMap(loc210)) {
            map210 = rc.senseMapInfo(loc210);
            if(map210.isWall()) {
                passability210 = 9999;
                localWall4 |= (1 << 3);
            } else if(map210.isDirt()) passability210 = 1;
            else passability210 = 0;
        } else {
            map210 = null;
        }
        
                
        loc201 = rc.getLocation().translate(1, 1);
        if (rc.onTheMap(loc201)) {
            map201 = rc.senseMapInfo(loc201);
            if(map201.isWall()) {
                passability201 = 9999;
                localWall3 |= (1 << 3);
            } else if(map201.isDirt()) passability201 = 1;
            else passability201 = 0;
        } else {
            map201 = null;
        }
        
                
        loc219 = rc.getLocation().translate(1, -1);
        if (rc.onTheMap(loc219)) {
            map219 = rc.senseMapInfo(loc219);
            if(map219.isWall()) {
                passability219 = 9999;
                localWall5 |= (1 << 3);
            } else if(map219.isDirt()) passability219 = 1;
            else passability219 = 0;
        } else {
            map219 = null;
        }
        
                
        loc211 = rc.getLocation().translate(2, 0);
        if (rc.onTheMap(loc211)) {
            map211 = rc.senseMapInfo(loc211);
            if(map211.isWall()) {
                passability211 = 9999;
                localWall4 |= (1 << 2);
            } else if(map211.isDirt()) passability211 = 1;
            else passability211 = 0;
        } else {
            map211 = null;
        }
        
                
        loc202 = rc.getLocation().translate(2, 1);
        if (rc.onTheMap(loc202)) {
            map202 = rc.senseMapInfo(loc202);
            if(map202.isWall()) {
                passability202 = 9999;
                localWall3 |= (1 << 2);
            } else if(map202.isDirt()) passability202 = 1;
            else passability202 = 0;
        } else {
            map202 = null;
        }
        
                
        loc220 = rc.getLocation().translate(2, -1);
        if (rc.onTheMap(loc220)) {
            map220 = rc.senseMapInfo(loc220);
            if(map220.isWall()) {
                passability220 = 9999;
                localWall5 |= (1 << 2);
            } else if(map220.isDirt()) passability220 = 1;
            else passability220 = 0;
        } else {
            map220 = null;
        }
        
                
        loc193 = rc.getLocation().translate(2, 2);
        if (rc.onTheMap(loc193)) {
            map193 = rc.senseMapInfo(loc193);
            if(map193.isWall()) {
                passability193 = 9999;
                localWall2 |= (1 << 2);
            } else if(map193.isDirt()) passability193 = 1;
            else passability193 = 0;
        } else {
            map193 = null;
        }
        
                
        loc229 = rc.getLocation().translate(2, -2);
        if (rc.onTheMap(loc229)) {
            map229 = rc.senseMapInfo(loc229);
            if(map229.isWall()) {
                passability229 = 9999;
                localWall6 |= (1 << 2);
            } else if(map229.isDirt()) passability229 = 1;
            else passability229 = 0;
        } else {
            map229 = null;
        }
        
                
        loc212 = rc.getLocation().translate(3, 0);
        if (rc.onTheMap(loc212)) {
            map212 = rc.senseMapInfo(loc212);
            if(map212.isWall()) {
                passability212 = 9999;
                localWall4 |= (1 << 1);
            } else if(map212.isDirt()) passability212 = 1;
            else passability212 = 0;
        } else {
            map212 = null;
        }
        
                
        loc203 = rc.getLocation().translate(3, 1);
        if (rc.onTheMap(loc203)) {
            map203 = rc.senseMapInfo(loc203);
            if(map203.isWall()) {
                passability203 = 9999;
                localWall3 |= (1 << 1);
            } else if(map203.isDirt()) passability203 = 1;
            else passability203 = 0;
        } else {
            map203 = null;
        }
        
                
        loc221 = rc.getLocation().translate(3, -1);
        if (rc.onTheMap(loc221)) {
            map221 = rc.senseMapInfo(loc221);
            if(map221.isWall()) {
                passability221 = 9999;
                localWall5 |= (1 << 1);
            } else if(map221.isDirt()) passability221 = 1;
            else passability221 = 0;
        } else {
            map221 = null;
        }
        
                
        loc194 = rc.getLocation().translate(3, 2);
        if (rc.onTheMap(loc194)) {
            map194 = rc.senseMapInfo(loc194);
            if(map194.isWall()) {
                passability194 = 9999;
                localWall2 |= (1 << 1);
            } else if(map194.isDirt()) passability194 = 1;
            else passability194 = 0;
        } else {
            map194 = null;
        }
        
                
        loc230 = rc.getLocation().translate(3, -2);
        if (rc.onTheMap(loc230)) {
            map230 = rc.senseMapInfo(loc230);
            if(map230.isWall()) {
                passability230 = 9999;
                localWall6 |= (1 << 1);
            } else if(map230.isDirt()) passability230 = 1;
            else passability230 = 0;
        } else {
            map230 = null;
        }
        
                
        loc213 = rc.getLocation().translate(4, 0);
        if (rc.onTheMap(loc213)) {
            map213 = rc.senseMapInfo(loc213);
            if(map213.isWall()) {
                passability213 = 9999;
                localWall4 |= (1 << 0);
            } else if(map213.isDirt()) passability213 = 1;
            else passability213 = 0;
        } else {
            map213 = null;
        }
        
                
        loc204 = rc.getLocation().translate(4, 1);
        if (rc.onTheMap(loc204)) {
            map204 = rc.senseMapInfo(loc204);
            if(map204.isWall()) {
                passability204 = 9999;
                localWall3 |= (1 << 0);
            } else if(map204.isDirt()) passability204 = 1;
            else passability204 = 0;
        } else {
            map204 = null;
        }
        
                
        loc222 = rc.getLocation().translate(4, -1);
        if (rc.onTheMap(loc222)) {
            map222 = rc.senseMapInfo(loc222);
            if(map222.isWall()) {
                passability222 = 9999;
                localWall5 |= (1 << 0);
            } else if(map222.isDirt()) passability222 = 1;
            else passability222 = 0;
        } else {
            map222 = null;
        }
        
                
        loc185 = rc.getLocation().translate(3, 3);
        if (rc.onTheMap(loc185)) {
            map185 = rc.senseMapInfo(loc185);
            if(map185.isWall()) {
                passability185 = 9999;
                localWall1 |= (1 << 1);
            } else if(map185.isDirt()) passability185 = 1;
            else passability185 = 0;
        } else {
            map185 = null;
        }
        
                
        loc239 = rc.getLocation().translate(3, -3);
        if (rc.onTheMap(loc239)) {
            map239 = rc.senseMapInfo(loc239);
            if(map239.isWall()) {
                passability239 = 9999;
                localWall7 |= (1 << 1);
            } else if(map239.isDirt()) passability239 = 1;
            else passability239 = 0;
        } else {
            map239 = null;
        }
        
                
        loc195 = rc.getLocation().translate(4, 2);
        if (rc.onTheMap(loc195)) {
            map195 = rc.senseMapInfo(loc195);
            if(map195.isWall()) {
                passability195 = 9999;
                localWall2 |= (1 << 0);
            } else if(map195.isDirt()) passability195 = 1;
            else passability195 = 0;
        } else {
            map195 = null;
        }
        
                
        loc231 = rc.getLocation().translate(4, -2);
        if (rc.onTheMap(loc231)) {
            map231 = rc.senseMapInfo(loc231);
            if(map231.isWall()) {
                passability231 = 9999;
                localWall6 |= (1 << 0);
            } else if(map231.isDirt()) passability231 = 1;
            else passability231 = 0;
        } else {
            map231 = null;
        }
        
                break;
            
                case Direction.SOUTHEAST:
                localSeen0 = 0b000000000;
                localSeen1 = 0b000000000;
                localSeen2 = 0b000000000;
                localSeen3 = 0b000000000;
                localSeen4 = 0b111110000;
                localSeen5 = 0b111110000;
                localSeen6 = 0b111110000;
                localSeen7 = 0b011110000;
                localSeen8 = 0b001110000;
                
        loc209 = rc.getLocation().translate(0, 0);
        if (rc.onTheMap(loc209)) {
            map209 = rc.senseMapInfo(loc209);
            if(map209.isWall()) {
                passability209 = 9999;
                localWall4 |= (1 << 4);
            } else if(map209.isDirt()) passability209 = 1;
            else passability209 = 0;
        } else {
            map209 = null;
        }
        
                
        loc210 = rc.getLocation().translate(1, 0);
        if (rc.onTheMap(loc210)) {
            map210 = rc.senseMapInfo(loc210);
            if(map210.isWall()) {
                passability210 = 9999;
                localWall4 |= (1 << 3);
            } else if(map210.isDirt()) passability210 = 1;
            else passability210 = 0;
        } else {
            map210 = null;
        }
        
                
        loc218 = rc.getLocation().translate(0, -1);
        if (rc.onTheMap(loc218)) {
            map218 = rc.senseMapInfo(loc218);
            if(map218.isWall()) {
                passability218 = 9999;
                localWall5 |= (1 << 4);
            } else if(map218.isDirt()) passability218 = 1;
            else passability218 = 0;
        } else {
            map218 = null;
        }
        
                
        loc219 = rc.getLocation().translate(1, -1);
        if (rc.onTheMap(loc219)) {
            map219 = rc.senseMapInfo(loc219);
            if(map219.isWall()) {
                passability219 = 9999;
                localWall5 |= (1 << 3);
            } else if(map219.isDirt()) passability219 = 1;
            else passability219 = 0;
        } else {
            map219 = null;
        }
        
                
        loc211 = rc.getLocation().translate(2, 0);
        if (rc.onTheMap(loc211)) {
            map211 = rc.senseMapInfo(loc211);
            if(map211.isWall()) {
                passability211 = 9999;
                localWall4 |= (1 << 2);
            } else if(map211.isDirt()) passability211 = 1;
            else passability211 = 0;
        } else {
            map211 = null;
        }
        
                
        loc227 = rc.getLocation().translate(0, -2);
        if (rc.onTheMap(loc227)) {
            map227 = rc.senseMapInfo(loc227);
            if(map227.isWall()) {
                passability227 = 9999;
                localWall6 |= (1 << 4);
            } else if(map227.isDirt()) passability227 = 1;
            else passability227 = 0;
        } else {
            map227 = null;
        }
        
                
        loc220 = rc.getLocation().translate(2, -1);
        if (rc.onTheMap(loc220)) {
            map220 = rc.senseMapInfo(loc220);
            if(map220.isWall()) {
                passability220 = 9999;
                localWall5 |= (1 << 2);
            } else if(map220.isDirt()) passability220 = 1;
            else passability220 = 0;
        } else {
            map220 = null;
        }
        
                
        loc228 = rc.getLocation().translate(1, -2);
        if (rc.onTheMap(loc228)) {
            map228 = rc.senseMapInfo(loc228);
            if(map228.isWall()) {
                passability228 = 9999;
                localWall6 |= (1 << 3);
            } else if(map228.isDirt()) passability228 = 1;
            else passability228 = 0;
        } else {
            map228 = null;
        }
        
                
        loc229 = rc.getLocation().translate(2, -2);
        if (rc.onTheMap(loc229)) {
            map229 = rc.senseMapInfo(loc229);
            if(map229.isWall()) {
                passability229 = 9999;
                localWall6 |= (1 << 2);
            } else if(map229.isDirt()) passability229 = 1;
            else passability229 = 0;
        } else {
            map229 = null;
        }
        
                
        loc212 = rc.getLocation().translate(3, 0);
        if (rc.onTheMap(loc212)) {
            map212 = rc.senseMapInfo(loc212);
            if(map212.isWall()) {
                passability212 = 9999;
                localWall4 |= (1 << 1);
            } else if(map212.isDirt()) passability212 = 1;
            else passability212 = 0;
        } else {
            map212 = null;
        }
        
                
        loc236 = rc.getLocation().translate(0, -3);
        if (rc.onTheMap(loc236)) {
            map236 = rc.senseMapInfo(loc236);
            if(map236.isWall()) {
                passability236 = 9999;
                localWall7 |= (1 << 4);
            } else if(map236.isDirt()) passability236 = 1;
            else passability236 = 0;
        } else {
            map236 = null;
        }
        
                
        loc221 = rc.getLocation().translate(3, -1);
        if (rc.onTheMap(loc221)) {
            map221 = rc.senseMapInfo(loc221);
            if(map221.isWall()) {
                passability221 = 9999;
                localWall5 |= (1 << 1);
            } else if(map221.isDirt()) passability221 = 1;
            else passability221 = 0;
        } else {
            map221 = null;
        }
        
                
        loc237 = rc.getLocation().translate(1, -3);
        if (rc.onTheMap(loc237)) {
            map237 = rc.senseMapInfo(loc237);
            if(map237.isWall()) {
                passability237 = 9999;
                localWall7 |= (1 << 3);
            } else if(map237.isDirt()) passability237 = 1;
            else passability237 = 0;
        } else {
            map237 = null;
        }
        
                
        loc230 = rc.getLocation().translate(3, -2);
        if (rc.onTheMap(loc230)) {
            map230 = rc.senseMapInfo(loc230);
            if(map230.isWall()) {
                passability230 = 9999;
                localWall6 |= (1 << 1);
            } else if(map230.isDirt()) passability230 = 1;
            else passability230 = 0;
        } else {
            map230 = null;
        }
        
                
        loc238 = rc.getLocation().translate(2, -3);
        if (rc.onTheMap(loc238)) {
            map238 = rc.senseMapInfo(loc238);
            if(map238.isWall()) {
                passability238 = 9999;
                localWall7 |= (1 << 2);
            } else if(map238.isDirt()) passability238 = 1;
            else passability238 = 0;
        } else {
            map238 = null;
        }
        
                
        loc213 = rc.getLocation().translate(4, 0);
        if (rc.onTheMap(loc213)) {
            map213 = rc.senseMapInfo(loc213);
            if(map213.isWall()) {
                passability213 = 9999;
                localWall4 |= (1 << 0);
            } else if(map213.isDirt()) passability213 = 1;
            else passability213 = 0;
        } else {
            map213 = null;
        }
        
                
        loc245 = rc.getLocation().translate(0, -4);
        if (rc.onTheMap(loc245)) {
            map245 = rc.senseMapInfo(loc245);
            if(map245.isWall()) {
                passability245 = 9999;
                localWall8 |= (1 << 4);
            } else if(map245.isDirt()) passability245 = 1;
            else passability245 = 0;
        } else {
            map245 = null;
        }
        
                
        loc222 = rc.getLocation().translate(4, -1);
        if (rc.onTheMap(loc222)) {
            map222 = rc.senseMapInfo(loc222);
            if(map222.isWall()) {
                passability222 = 9999;
                localWall5 |= (1 << 0);
            } else if(map222.isDirt()) passability222 = 1;
            else passability222 = 0;
        } else {
            map222 = null;
        }
        
                
        loc246 = rc.getLocation().translate(1, -4);
        if (rc.onTheMap(loc246)) {
            map246 = rc.senseMapInfo(loc246);
            if(map246.isWall()) {
                passability246 = 9999;
                localWall8 |= (1 << 3);
            } else if(map246.isDirt()) passability246 = 1;
            else passability246 = 0;
        } else {
            map246 = null;
        }
        
                
        loc239 = rc.getLocation().translate(3, -3);
        if (rc.onTheMap(loc239)) {
            map239 = rc.senseMapInfo(loc239);
            if(map239.isWall()) {
                passability239 = 9999;
                localWall7 |= (1 << 1);
            } else if(map239.isDirt()) passability239 = 1;
            else passability239 = 0;
        } else {
            map239 = null;
        }
        
                
        loc231 = rc.getLocation().translate(4, -2);
        if (rc.onTheMap(loc231)) {
            map231 = rc.senseMapInfo(loc231);
            if(map231.isWall()) {
                passability231 = 9999;
                localWall6 |= (1 << 0);
            } else if(map231.isDirt()) passability231 = 1;
            else passability231 = 0;
        } else {
            map231 = null;
        }
        
                
        loc247 = rc.getLocation().translate(2, -4);
        if (rc.onTheMap(loc247)) {
            map247 = rc.senseMapInfo(loc247);
            if(map247.isWall()) {
                passability247 = 9999;
                localWall8 |= (1 << 2);
            } else if(map247.isDirt()) passability247 = 1;
            else passability247 = 0;
        } else {
            map247 = null;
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
                
        loc218 = rc.getLocation().translate(0, -1);
        if (rc.onTheMap(loc218)) {
            map218 = rc.senseMapInfo(loc218);
            if(map218.isWall()) {
                passability218 = 9999;
                localWall5 |= (1 << 4);
            } else if(map218.isDirt()) passability218 = 1;
            else passability218 = 0;
        } else {
            map218 = null;
        }
        
                
        loc217 = rc.getLocation().translate(-1, -1);
        if (rc.onTheMap(loc217)) {
            map217 = rc.senseMapInfo(loc217);
            if(map217.isWall()) {
                passability217 = 9999;
                localWall5 |= (1 << 5);
            } else if(map217.isDirt()) passability217 = 1;
            else passability217 = 0;
        } else {
            map217 = null;
        }
        
                
        loc219 = rc.getLocation().translate(1, -1);
        if (rc.onTheMap(loc219)) {
            map219 = rc.senseMapInfo(loc219);
            if(map219.isWall()) {
                passability219 = 9999;
                localWall5 |= (1 << 3);
            } else if(map219.isDirt()) passability219 = 1;
            else passability219 = 0;
        } else {
            map219 = null;
        }
        
                
        loc227 = rc.getLocation().translate(0, -2);
        if (rc.onTheMap(loc227)) {
            map227 = rc.senseMapInfo(loc227);
            if(map227.isWall()) {
                passability227 = 9999;
                localWall6 |= (1 << 4);
            } else if(map227.isDirt()) passability227 = 1;
            else passability227 = 0;
        } else {
            map227 = null;
        }
        
                
        loc226 = rc.getLocation().translate(-1, -2);
        if (rc.onTheMap(loc226)) {
            map226 = rc.senseMapInfo(loc226);
            if(map226.isWall()) {
                passability226 = 9999;
                localWall6 |= (1 << 5);
            } else if(map226.isDirt()) passability226 = 1;
            else passability226 = 0;
        } else {
            map226 = null;
        }
        
                
        loc228 = rc.getLocation().translate(1, -2);
        if (rc.onTheMap(loc228)) {
            map228 = rc.senseMapInfo(loc228);
            if(map228.isWall()) {
                passability228 = 9999;
                localWall6 |= (1 << 3);
            } else if(map228.isDirt()) passability228 = 1;
            else passability228 = 0;
        } else {
            map228 = null;
        }
        
                
        loc225 = rc.getLocation().translate(-2, -2);
        if (rc.onTheMap(loc225)) {
            map225 = rc.senseMapInfo(loc225);
            if(map225.isWall()) {
                passability225 = 9999;
                localWall6 |= (1 << 6);
            } else if(map225.isDirt()) passability225 = 1;
            else passability225 = 0;
        } else {
            map225 = null;
        }
        
                
        loc229 = rc.getLocation().translate(2, -2);
        if (rc.onTheMap(loc229)) {
            map229 = rc.senseMapInfo(loc229);
            if(map229.isWall()) {
                passability229 = 9999;
                localWall6 |= (1 << 2);
            } else if(map229.isDirt()) passability229 = 1;
            else passability229 = 0;
        } else {
            map229 = null;
        }
        
                
        loc236 = rc.getLocation().translate(0, -3);
        if (rc.onTheMap(loc236)) {
            map236 = rc.senseMapInfo(loc236);
            if(map236.isWall()) {
                passability236 = 9999;
                localWall7 |= (1 << 4);
            } else if(map236.isDirt()) passability236 = 1;
            else passability236 = 0;
        } else {
            map236 = null;
        }
        
                
        loc235 = rc.getLocation().translate(-1, -3);
        if (rc.onTheMap(loc235)) {
            map235 = rc.senseMapInfo(loc235);
            if(map235.isWall()) {
                passability235 = 9999;
                localWall7 |= (1 << 5);
            } else if(map235.isDirt()) passability235 = 1;
            else passability235 = 0;
        } else {
            map235 = null;
        }
        
                
        loc237 = rc.getLocation().translate(1, -3);
        if (rc.onTheMap(loc237)) {
            map237 = rc.senseMapInfo(loc237);
            if(map237.isWall()) {
                passability237 = 9999;
                localWall7 |= (1 << 3);
            } else if(map237.isDirt()) passability237 = 1;
            else passability237 = 0;
        } else {
            map237 = null;
        }
        
                
        loc234 = rc.getLocation().translate(-2, -3);
        if (rc.onTheMap(loc234)) {
            map234 = rc.senseMapInfo(loc234);
            if(map234.isWall()) {
                passability234 = 9999;
                localWall7 |= (1 << 6);
            } else if(map234.isDirt()) passability234 = 1;
            else passability234 = 0;
        } else {
            map234 = null;
        }
        
                
        loc238 = rc.getLocation().translate(2, -3);
        if (rc.onTheMap(loc238)) {
            map238 = rc.senseMapInfo(loc238);
            if(map238.isWall()) {
                passability238 = 9999;
                localWall7 |= (1 << 2);
            } else if(map238.isDirt()) passability238 = 1;
            else passability238 = 0;
        } else {
            map238 = null;
        }
        
                
        loc245 = rc.getLocation().translate(0, -4);
        if (rc.onTheMap(loc245)) {
            map245 = rc.senseMapInfo(loc245);
            if(map245.isWall()) {
                passability245 = 9999;
                localWall8 |= (1 << 4);
            } else if(map245.isDirt()) passability245 = 1;
            else passability245 = 0;
        } else {
            map245 = null;
        }
        
                
        loc244 = rc.getLocation().translate(-1, -4);
        if (rc.onTheMap(loc244)) {
            map244 = rc.senseMapInfo(loc244);
            if(map244.isWall()) {
                passability244 = 9999;
                localWall8 |= (1 << 5);
            } else if(map244.isDirt()) passability244 = 1;
            else passability244 = 0;
        } else {
            map244 = null;
        }
        
                
        loc246 = rc.getLocation().translate(1, -4);
        if (rc.onTheMap(loc246)) {
            map246 = rc.senseMapInfo(loc246);
            if(map246.isWall()) {
                passability246 = 9999;
                localWall8 |= (1 << 3);
            } else if(map246.isDirt()) passability246 = 1;
            else passability246 = 0;
        } else {
            map246 = null;
        }
        
                
        loc233 = rc.getLocation().translate(-3, -3);
        if (rc.onTheMap(loc233)) {
            map233 = rc.senseMapInfo(loc233);
            if(map233.isWall()) {
                passability233 = 9999;
                localWall7 |= (1 << 7);
            } else if(map233.isDirt()) passability233 = 1;
            else passability233 = 0;
        } else {
            map233 = null;
        }
        
                
        loc239 = rc.getLocation().translate(3, -3);
        if (rc.onTheMap(loc239)) {
            map239 = rc.senseMapInfo(loc239);
            if(map239.isWall()) {
                passability239 = 9999;
                localWall7 |= (1 << 1);
            } else if(map239.isDirt()) passability239 = 1;
            else passability239 = 0;
        } else {
            map239 = null;
        }
        
                
        loc243 = rc.getLocation().translate(-2, -4);
        if (rc.onTheMap(loc243)) {
            map243 = rc.senseMapInfo(loc243);
            if(map243.isWall()) {
                passability243 = 9999;
                localWall8 |= (1 << 6);
            } else if(map243.isDirt()) passability243 = 1;
            else passability243 = 0;
        } else {
            map243 = null;
        }
        
                
        loc247 = rc.getLocation().translate(2, -4);
        if (rc.onTheMap(loc247)) {
            map247 = rc.senseMapInfo(loc247);
            if(map247.isWall()) {
                passability247 = 9999;
                localWall8 |= (1 << 2);
            } else if(map247.isDirt()) passability247 = 1;
            else passability247 = 0;
        } else {
            map247 = null;
        }
        
                break;
            
                case Direction.SOUTHWEST:
                localSeen0 = 0b000000000;
                localSeen1 = 0b000000000;
                localSeen2 = 0b000000000;
                localSeen3 = 0b000000000;
                localSeen4 = 0b000001111;
                localSeen5 = 0b000011111;
                localSeen6 = 0b000011111;
                localSeen7 = 0b000011110;
                localSeen8 = 0b000011100;
                
        loc208 = rc.getLocation().translate(-1, 0);
        if (rc.onTheMap(loc208)) {
            map208 = rc.senseMapInfo(loc208);
            if(map208.isWall()) {
                passability208 = 9999;
                localWall4 |= (1 << 5);
            } else if(map208.isDirt()) passability208 = 1;
            else passability208 = 0;
        } else {
            map208 = null;
        }
        
                
        loc218 = rc.getLocation().translate(0, -1);
        if (rc.onTheMap(loc218)) {
            map218 = rc.senseMapInfo(loc218);
            if(map218.isWall()) {
                passability218 = 9999;
                localWall5 |= (1 << 4);
            } else if(map218.isDirt()) passability218 = 1;
            else passability218 = 0;
        } else {
            map218 = null;
        }
        
                
        loc217 = rc.getLocation().translate(-1, -1);
        if (rc.onTheMap(loc217)) {
            map217 = rc.senseMapInfo(loc217);
            if(map217.isWall()) {
                passability217 = 9999;
                localWall5 |= (1 << 5);
            } else if(map217.isDirt()) passability217 = 1;
            else passability217 = 0;
        } else {
            map217 = null;
        }
        
                
        loc207 = rc.getLocation().translate(-2, 0);
        if (rc.onTheMap(loc207)) {
            map207 = rc.senseMapInfo(loc207);
            if(map207.isWall()) {
                passability207 = 9999;
                localWall4 |= (1 << 6);
            } else if(map207.isDirt()) passability207 = 1;
            else passability207 = 0;
        } else {
            map207 = null;
        }
        
                
        loc227 = rc.getLocation().translate(0, -2);
        if (rc.onTheMap(loc227)) {
            map227 = rc.senseMapInfo(loc227);
            if(map227.isWall()) {
                passability227 = 9999;
                localWall6 |= (1 << 4);
            } else if(map227.isDirt()) passability227 = 1;
            else passability227 = 0;
        } else {
            map227 = null;
        }
        
                
        loc216 = rc.getLocation().translate(-2, -1);
        if (rc.onTheMap(loc216)) {
            map216 = rc.senseMapInfo(loc216);
            if(map216.isWall()) {
                passability216 = 9999;
                localWall5 |= (1 << 6);
            } else if(map216.isDirt()) passability216 = 1;
            else passability216 = 0;
        } else {
            map216 = null;
        }
        
                
        loc226 = rc.getLocation().translate(-1, -2);
        if (rc.onTheMap(loc226)) {
            map226 = rc.senseMapInfo(loc226);
            if(map226.isWall()) {
                passability226 = 9999;
                localWall6 |= (1 << 5);
            } else if(map226.isDirt()) passability226 = 1;
            else passability226 = 0;
        } else {
            map226 = null;
        }
        
                
        loc225 = rc.getLocation().translate(-2, -2);
        if (rc.onTheMap(loc225)) {
            map225 = rc.senseMapInfo(loc225);
            if(map225.isWall()) {
                passability225 = 9999;
                localWall6 |= (1 << 6);
            } else if(map225.isDirt()) passability225 = 1;
            else passability225 = 0;
        } else {
            map225 = null;
        }
        
                
        loc206 = rc.getLocation().translate(-3, 0);
        if (rc.onTheMap(loc206)) {
            map206 = rc.senseMapInfo(loc206);
            if(map206.isWall()) {
                passability206 = 9999;
                localWall4 |= (1 << 7);
            } else if(map206.isDirt()) passability206 = 1;
            else passability206 = 0;
        } else {
            map206 = null;
        }
        
                
        loc236 = rc.getLocation().translate(0, -3);
        if (rc.onTheMap(loc236)) {
            map236 = rc.senseMapInfo(loc236);
            if(map236.isWall()) {
                passability236 = 9999;
                localWall7 |= (1 << 4);
            } else if(map236.isDirt()) passability236 = 1;
            else passability236 = 0;
        } else {
            map236 = null;
        }
        
                
        loc215 = rc.getLocation().translate(-3, -1);
        if (rc.onTheMap(loc215)) {
            map215 = rc.senseMapInfo(loc215);
            if(map215.isWall()) {
                passability215 = 9999;
                localWall5 |= (1 << 7);
            } else if(map215.isDirt()) passability215 = 1;
            else passability215 = 0;
        } else {
            map215 = null;
        }
        
                
        loc235 = rc.getLocation().translate(-1, -3);
        if (rc.onTheMap(loc235)) {
            map235 = rc.senseMapInfo(loc235);
            if(map235.isWall()) {
                passability235 = 9999;
                localWall7 |= (1 << 5);
            } else if(map235.isDirt()) passability235 = 1;
            else passability235 = 0;
        } else {
            map235 = null;
        }
        
                
        loc224 = rc.getLocation().translate(-3, -2);
        if (rc.onTheMap(loc224)) {
            map224 = rc.senseMapInfo(loc224);
            if(map224.isWall()) {
                passability224 = 9999;
                localWall6 |= (1 << 7);
            } else if(map224.isDirt()) passability224 = 1;
            else passability224 = 0;
        } else {
            map224 = null;
        }
        
                
        loc234 = rc.getLocation().translate(-2, -3);
        if (rc.onTheMap(loc234)) {
            map234 = rc.senseMapInfo(loc234);
            if(map234.isWall()) {
                passability234 = 9999;
                localWall7 |= (1 << 6);
            } else if(map234.isDirt()) passability234 = 1;
            else passability234 = 0;
        } else {
            map234 = null;
        }
        
                
        loc205 = rc.getLocation().translate(-4, 0);
        if (rc.onTheMap(loc205)) {
            map205 = rc.senseMapInfo(loc205);
            if(map205.isWall()) {
                passability205 = 9999;
                localWall4 |= (1 << 8);
            } else if(map205.isDirt()) passability205 = 1;
            else passability205 = 0;
        } else {
            map205 = null;
        }
        
                
        loc245 = rc.getLocation().translate(0, -4);
        if (rc.onTheMap(loc245)) {
            map245 = rc.senseMapInfo(loc245);
            if(map245.isWall()) {
                passability245 = 9999;
                localWall8 |= (1 << 4);
            } else if(map245.isDirt()) passability245 = 1;
            else passability245 = 0;
        } else {
            map245 = null;
        }
        
                
        loc214 = rc.getLocation().translate(-4, -1);
        if (rc.onTheMap(loc214)) {
            map214 = rc.senseMapInfo(loc214);
            if(map214.isWall()) {
                passability214 = 9999;
                localWall5 |= (1 << 8);
            } else if(map214.isDirt()) passability214 = 1;
            else passability214 = 0;
        } else {
            map214 = null;
        }
        
                
        loc244 = rc.getLocation().translate(-1, -4);
        if (rc.onTheMap(loc244)) {
            map244 = rc.senseMapInfo(loc244);
            if(map244.isWall()) {
                passability244 = 9999;
                localWall8 |= (1 << 5);
            } else if(map244.isDirt()) passability244 = 1;
            else passability244 = 0;
        } else {
            map244 = null;
        }
        
                
        loc233 = rc.getLocation().translate(-3, -3);
        if (rc.onTheMap(loc233)) {
            map233 = rc.senseMapInfo(loc233);
            if(map233.isWall()) {
                passability233 = 9999;
                localWall7 |= (1 << 7);
            } else if(map233.isDirt()) passability233 = 1;
            else passability233 = 0;
        } else {
            map233 = null;
        }
        
                
        loc223 = rc.getLocation().translate(-4, -2);
        if (rc.onTheMap(loc223)) {
            map223 = rc.senseMapInfo(loc223);
            if(map223.isWall()) {
                passability223 = 9999;
                localWall6 |= (1 << 8);
            } else if(map223.isDirt()) passability223 = 1;
            else passability223 = 0;
        } else {
            map223 = null;
        }
        
                
        loc243 = rc.getLocation().translate(-2, -4);
        if (rc.onTheMap(loc243)) {
            map243 = rc.senseMapInfo(loc243);
            if(map243.isWall()) {
                passability243 = 9999;
                localWall8 |= (1 << 6);
            } else if(map243.isDirt()) passability243 = 1;
            else passability243 = 0;
        } else {
            map243 = null;
        }
        
                break;
            
                case Direction.WEST:
                localSeen0 = 0b000000000;
                localSeen1 = 0b000000010;
                localSeen2 = 0b000000111;
                localSeen3 = 0b000001111;
                localSeen4 = 0b000001111;
                localSeen5 = 0b000001111;
                localSeen6 = 0b000000111;
                localSeen7 = 0b000000010;
                localSeen8 = 0b000000000;
                
        loc208 = rc.getLocation().translate(-1, 0);
        if (rc.onTheMap(loc208)) {
            map208 = rc.senseMapInfo(loc208);
            if(map208.isWall()) {
                passability208 = 9999;
                localWall4 |= (1 << 5);
            } else if(map208.isDirt()) passability208 = 1;
            else passability208 = 0;
        } else {
            map208 = null;
        }
        
                
        loc199 = rc.getLocation().translate(-1, 1);
        if (rc.onTheMap(loc199)) {
            map199 = rc.senseMapInfo(loc199);
            if(map199.isWall()) {
                passability199 = 9999;
                localWall3 |= (1 << 5);
            } else if(map199.isDirt()) passability199 = 1;
            else passability199 = 0;
        } else {
            map199 = null;
        }
        
                
        loc217 = rc.getLocation().translate(-1, -1);
        if (rc.onTheMap(loc217)) {
            map217 = rc.senseMapInfo(loc217);
            if(map217.isWall()) {
                passability217 = 9999;
                localWall5 |= (1 << 5);
            } else if(map217.isDirt()) passability217 = 1;
            else passability217 = 0;
        } else {
            map217 = null;
        }
        
                
        loc207 = rc.getLocation().translate(-2, 0);
        if (rc.onTheMap(loc207)) {
            map207 = rc.senseMapInfo(loc207);
            if(map207.isWall()) {
                passability207 = 9999;
                localWall4 |= (1 << 6);
            } else if(map207.isDirt()) passability207 = 1;
            else passability207 = 0;
        } else {
            map207 = null;
        }
        
                
        loc198 = rc.getLocation().translate(-2, 1);
        if (rc.onTheMap(loc198)) {
            map198 = rc.senseMapInfo(loc198);
            if(map198.isWall()) {
                passability198 = 9999;
                localWall3 |= (1 << 6);
            } else if(map198.isDirt()) passability198 = 1;
            else passability198 = 0;
        } else {
            map198 = null;
        }
        
                
        loc216 = rc.getLocation().translate(-2, -1);
        if (rc.onTheMap(loc216)) {
            map216 = rc.senseMapInfo(loc216);
            if(map216.isWall()) {
                passability216 = 9999;
                localWall5 |= (1 << 6);
            } else if(map216.isDirt()) passability216 = 1;
            else passability216 = 0;
        } else {
            map216 = null;
        }
        
                
        loc189 = rc.getLocation().translate(-2, 2);
        if (rc.onTheMap(loc189)) {
            map189 = rc.senseMapInfo(loc189);
            if(map189.isWall()) {
                passability189 = 9999;
                localWall2 |= (1 << 6);
            } else if(map189.isDirt()) passability189 = 1;
            else passability189 = 0;
        } else {
            map189 = null;
        }
        
                
        loc225 = rc.getLocation().translate(-2, -2);
        if (rc.onTheMap(loc225)) {
            map225 = rc.senseMapInfo(loc225);
            if(map225.isWall()) {
                passability225 = 9999;
                localWall6 |= (1 << 6);
            } else if(map225.isDirt()) passability225 = 1;
            else passability225 = 0;
        } else {
            map225 = null;
        }
        
                
        loc206 = rc.getLocation().translate(-3, 0);
        if (rc.onTheMap(loc206)) {
            map206 = rc.senseMapInfo(loc206);
            if(map206.isWall()) {
                passability206 = 9999;
                localWall4 |= (1 << 7);
            } else if(map206.isDirt()) passability206 = 1;
            else passability206 = 0;
        } else {
            map206 = null;
        }
        
                
        loc197 = rc.getLocation().translate(-3, 1);
        if (rc.onTheMap(loc197)) {
            map197 = rc.senseMapInfo(loc197);
            if(map197.isWall()) {
                passability197 = 9999;
                localWall3 |= (1 << 7);
            } else if(map197.isDirt()) passability197 = 1;
            else passability197 = 0;
        } else {
            map197 = null;
        }
        
                
        loc215 = rc.getLocation().translate(-3, -1);
        if (rc.onTheMap(loc215)) {
            map215 = rc.senseMapInfo(loc215);
            if(map215.isWall()) {
                passability215 = 9999;
                localWall5 |= (1 << 7);
            } else if(map215.isDirt()) passability215 = 1;
            else passability215 = 0;
        } else {
            map215 = null;
        }
        
                
        loc188 = rc.getLocation().translate(-3, 2);
        if (rc.onTheMap(loc188)) {
            map188 = rc.senseMapInfo(loc188);
            if(map188.isWall()) {
                passability188 = 9999;
                localWall2 |= (1 << 7);
            } else if(map188.isDirt()) passability188 = 1;
            else passability188 = 0;
        } else {
            map188 = null;
        }
        
                
        loc224 = rc.getLocation().translate(-3, -2);
        if (rc.onTheMap(loc224)) {
            map224 = rc.senseMapInfo(loc224);
            if(map224.isWall()) {
                passability224 = 9999;
                localWall6 |= (1 << 7);
            } else if(map224.isDirt()) passability224 = 1;
            else passability224 = 0;
        } else {
            map224 = null;
        }
        
                
        loc205 = rc.getLocation().translate(-4, 0);
        if (rc.onTheMap(loc205)) {
            map205 = rc.senseMapInfo(loc205);
            if(map205.isWall()) {
                passability205 = 9999;
                localWall4 |= (1 << 8);
            } else if(map205.isDirt()) passability205 = 1;
            else passability205 = 0;
        } else {
            map205 = null;
        }
        
                
        loc196 = rc.getLocation().translate(-4, 1);
        if (rc.onTheMap(loc196)) {
            map196 = rc.senseMapInfo(loc196);
            if(map196.isWall()) {
                passability196 = 9999;
                localWall3 |= (1 << 8);
            } else if(map196.isDirt()) passability196 = 1;
            else passability196 = 0;
        } else {
            map196 = null;
        }
        
                
        loc214 = rc.getLocation().translate(-4, -1);
        if (rc.onTheMap(loc214)) {
            map214 = rc.senseMapInfo(loc214);
            if(map214.isWall()) {
                passability214 = 9999;
                localWall5 |= (1 << 8);
            } else if(map214.isDirt()) passability214 = 1;
            else passability214 = 0;
        } else {
            map214 = null;
        }
        
                
        loc179 = rc.getLocation().translate(-3, 3);
        if (rc.onTheMap(loc179)) {
            map179 = rc.senseMapInfo(loc179);
            if(map179.isWall()) {
                passability179 = 9999;
                localWall1 |= (1 << 7);
            } else if(map179.isDirt()) passability179 = 1;
            else passability179 = 0;
        } else {
            map179 = null;
        }
        
                
        loc233 = rc.getLocation().translate(-3, -3);
        if (rc.onTheMap(loc233)) {
            map233 = rc.senseMapInfo(loc233);
            if(map233.isWall()) {
                passability233 = 9999;
                localWall7 |= (1 << 7);
            } else if(map233.isDirt()) passability233 = 1;
            else passability233 = 0;
        } else {
            map233 = null;
        }
        
                
        loc187 = rc.getLocation().translate(-4, 2);
        if (rc.onTheMap(loc187)) {
            map187 = rc.senseMapInfo(loc187);
            if(map187.isWall()) {
                passability187 = 9999;
                localWall2 |= (1 << 8);
            } else if(map187.isDirt()) passability187 = 1;
            else passability187 = 0;
        } else {
            map187 = null;
        }
        
                
        loc223 = rc.getLocation().translate(-4, -2);
        if (rc.onTheMap(loc223)) {
            map223 = rc.senseMapInfo(loc223);
            if(map223.isWall()) {
                passability223 = 9999;
                localWall6 |= (1 << 8);
            } else if(map223.isDirt()) passability223 = 1;
            else passability223 = 0;
        } else {
            map223 = null;
        }
        
                break;
            
                case Direction.NORTHWEST:
                localSeen0 = 0b000011100;
                localSeen1 = 0b000011110;
                localSeen2 = 0b000011111;
                localSeen3 = 0b000011111;
                localSeen4 = 0b000001111;
                localSeen5 = 0b000000000;
                localSeen6 = 0b000000000;
                localSeen7 = 0b000000000;
                localSeen8 = 0b000000000;
                
        loc200 = rc.getLocation().translate(0, 1);
        if (rc.onTheMap(loc200)) {
            map200 = rc.senseMapInfo(loc200);
            if(map200.isWall()) {
                passability200 = 9999;
                localWall3 |= (1 << 4);
            } else if(map200.isDirt()) passability200 = 1;
            else passability200 = 0;
        } else {
            map200 = null;
        }
        
                
        loc208 = rc.getLocation().translate(-1, 0);
        if (rc.onTheMap(loc208)) {
            map208 = rc.senseMapInfo(loc208);
            if(map208.isWall()) {
                passability208 = 9999;
                localWall4 |= (1 << 5);
            } else if(map208.isDirt()) passability208 = 1;
            else passability208 = 0;
        } else {
            map208 = null;
        }
        
                
        loc199 = rc.getLocation().translate(-1, 1);
        if (rc.onTheMap(loc199)) {
            map199 = rc.senseMapInfo(loc199);
            if(map199.isWall()) {
                passability199 = 9999;
                localWall3 |= (1 << 5);
            } else if(map199.isDirt()) passability199 = 1;
            else passability199 = 0;
        } else {
            map199 = null;
        }
        
                
        loc191 = rc.getLocation().translate(0, 2);
        if (rc.onTheMap(loc191)) {
            map191 = rc.senseMapInfo(loc191);
            if(map191.isWall()) {
                passability191 = 9999;
                localWall2 |= (1 << 4);
            } else if(map191.isDirt()) passability191 = 1;
            else passability191 = 0;
        } else {
            map191 = null;
        }
        
                
        loc207 = rc.getLocation().translate(-2, 0);
        if (rc.onTheMap(loc207)) {
            map207 = rc.senseMapInfo(loc207);
            if(map207.isWall()) {
                passability207 = 9999;
                localWall4 |= (1 << 6);
            } else if(map207.isDirt()) passability207 = 1;
            else passability207 = 0;
        } else {
            map207 = null;
        }
        
                
        loc190 = rc.getLocation().translate(-1, 2);
        if (rc.onTheMap(loc190)) {
            map190 = rc.senseMapInfo(loc190);
            if(map190.isWall()) {
                passability190 = 9999;
                localWall2 |= (1 << 5);
            } else if(map190.isDirt()) passability190 = 1;
            else passability190 = 0;
        } else {
            map190 = null;
        }
        
                
        loc198 = rc.getLocation().translate(-2, 1);
        if (rc.onTheMap(loc198)) {
            map198 = rc.senseMapInfo(loc198);
            if(map198.isWall()) {
                passability198 = 9999;
                localWall3 |= (1 << 6);
            } else if(map198.isDirt()) passability198 = 1;
            else passability198 = 0;
        } else {
            map198 = null;
        }
        
                
        loc189 = rc.getLocation().translate(-2, 2);
        if (rc.onTheMap(loc189)) {
            map189 = rc.senseMapInfo(loc189);
            if(map189.isWall()) {
                passability189 = 9999;
                localWall2 |= (1 << 6);
            } else if(map189.isDirt()) passability189 = 1;
            else passability189 = 0;
        } else {
            map189 = null;
        }
        
                
        loc182 = rc.getLocation().translate(0, 3);
        if (rc.onTheMap(loc182)) {
            map182 = rc.senseMapInfo(loc182);
            if(map182.isWall()) {
                passability182 = 9999;
                localWall1 |= (1 << 4);
            } else if(map182.isDirt()) passability182 = 1;
            else passability182 = 0;
        } else {
            map182 = null;
        }
        
                
        loc206 = rc.getLocation().translate(-3, 0);
        if (rc.onTheMap(loc206)) {
            map206 = rc.senseMapInfo(loc206);
            if(map206.isWall()) {
                passability206 = 9999;
                localWall4 |= (1 << 7);
            } else if(map206.isDirt()) passability206 = 1;
            else passability206 = 0;
        } else {
            map206 = null;
        }
        
                
        loc181 = rc.getLocation().translate(-1, 3);
        if (rc.onTheMap(loc181)) {
            map181 = rc.senseMapInfo(loc181);
            if(map181.isWall()) {
                passability181 = 9999;
                localWall1 |= (1 << 5);
            } else if(map181.isDirt()) passability181 = 1;
            else passability181 = 0;
        } else {
            map181 = null;
        }
        
                
        loc197 = rc.getLocation().translate(-3, 1);
        if (rc.onTheMap(loc197)) {
            map197 = rc.senseMapInfo(loc197);
            if(map197.isWall()) {
                passability197 = 9999;
                localWall3 |= (1 << 7);
            } else if(map197.isDirt()) passability197 = 1;
            else passability197 = 0;
        } else {
            map197 = null;
        }
        
                
        loc180 = rc.getLocation().translate(-2, 3);
        if (rc.onTheMap(loc180)) {
            map180 = rc.senseMapInfo(loc180);
            if(map180.isWall()) {
                passability180 = 9999;
                localWall1 |= (1 << 6);
            } else if(map180.isDirt()) passability180 = 1;
            else passability180 = 0;
        } else {
            map180 = null;
        }
        
                
        loc188 = rc.getLocation().translate(-3, 2);
        if (rc.onTheMap(loc188)) {
            map188 = rc.senseMapInfo(loc188);
            if(map188.isWall()) {
                passability188 = 9999;
                localWall2 |= (1 << 7);
            } else if(map188.isDirt()) passability188 = 1;
            else passability188 = 0;
        } else {
            map188 = null;
        }
        
                
        loc173 = rc.getLocation().translate(0, 4);
        if (rc.onTheMap(loc173)) {
            map173 = rc.senseMapInfo(loc173);
            if(map173.isWall()) {
                passability173 = 9999;
                localWall0 |= (1 << 4);
            } else if(map173.isDirt()) passability173 = 1;
            else passability173 = 0;
        } else {
            map173 = null;
        }
        
                
        loc205 = rc.getLocation().translate(-4, 0);
        if (rc.onTheMap(loc205)) {
            map205 = rc.senseMapInfo(loc205);
            if(map205.isWall()) {
                passability205 = 9999;
                localWall4 |= (1 << 8);
            } else if(map205.isDirt()) passability205 = 1;
            else passability205 = 0;
        } else {
            map205 = null;
        }
        
                
        loc172 = rc.getLocation().translate(-1, 4);
        if (rc.onTheMap(loc172)) {
            map172 = rc.senseMapInfo(loc172);
            if(map172.isWall()) {
                passability172 = 9999;
                localWall0 |= (1 << 5);
            } else if(map172.isDirt()) passability172 = 1;
            else passability172 = 0;
        } else {
            map172 = null;
        }
        
                
        loc196 = rc.getLocation().translate(-4, 1);
        if (rc.onTheMap(loc196)) {
            map196 = rc.senseMapInfo(loc196);
            if(map196.isWall()) {
                passability196 = 9999;
                localWall3 |= (1 << 8);
            } else if(map196.isDirt()) passability196 = 1;
            else passability196 = 0;
        } else {
            map196 = null;
        }
        
                
        loc179 = rc.getLocation().translate(-3, 3);
        if (rc.onTheMap(loc179)) {
            map179 = rc.senseMapInfo(loc179);
            if(map179.isWall()) {
                passability179 = 9999;
                localWall1 |= (1 << 7);
            } else if(map179.isDirt()) passability179 = 1;
            else passability179 = 0;
        } else {
            map179 = null;
        }
        
                
        loc171 = rc.getLocation().translate(-2, 4);
        if (rc.onTheMap(loc171)) {
            map171 = rc.senseMapInfo(loc171);
            if(map171.isWall()) {
                passability171 = 9999;
                localWall0 |= (1 << 6);
            } else if(map171.isDirt()) passability171 = 1;
            else passability171 = 0;
        } else {
            map171 = null;
        }
        
                
        loc187 = rc.getLocation().translate(-4, 2);
        if (rc.onTheMap(loc187)) {
            map187 = rc.senseMapInfo(loc187);
            if(map187.isWall()) {
                passability187 = 9999;
                localWall2 |= (1 << 8);
            } else if(map187.isDirt()) passability187 = 1;
            else passability187 = 0;
        } else {
            map187 = null;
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
    


    public static void computeDists() throws GameActionException {
        
            switch(rc.getDirection()) {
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
                
        loc200 = rc.getLocation().translate(0, 1);
        if (rc.onTheMap(loc200)) {
            map200 = rc.senseMapInfo(loc200);
            if(map200.isWall()) {
                passability200 = 9999;
                localWall3 |= (1 << 4);
            } else if(map200.isDirt()) passability200 = 1;
            else passability200 = 0;
        } else {
            map200 = null;
        }
        
                
        loc199 = rc.getLocation().translate(-1, 1);
        if (rc.onTheMap(loc199)) {
            map199 = rc.senseMapInfo(loc199);
            if(map199.isWall()) {
                passability199 = 9999;
                localWall3 |= (1 << 5);
            } else if(map199.isDirt()) passability199 = 1;
            else passability199 = 0;
        } else {
            map199 = null;
        }
        
                
        loc201 = rc.getLocation().translate(1, 1);
        if (rc.onTheMap(loc201)) {
            map201 = rc.senseMapInfo(loc201);
            if(map201.isWall()) {
                passability201 = 9999;
                localWall3 |= (1 << 3);
            } else if(map201.isDirt()) passability201 = 1;
            else passability201 = 0;
        } else {
            map201 = null;
        }
        
                
        loc191 = rc.getLocation().translate(0, 2);
        if (rc.onTheMap(loc191)) {
            map191 = rc.senseMapInfo(loc191);
            if(map191.isWall()) {
                passability191 = 9999;
                localWall2 |= (1 << 4);
            } else if(map191.isDirt()) passability191 = 1;
            else passability191 = 0;
        } else {
            map191 = null;
        }
        
                
        loc190 = rc.getLocation().translate(-1, 2);
        if (rc.onTheMap(loc190)) {
            map190 = rc.senseMapInfo(loc190);
            if(map190.isWall()) {
                passability190 = 9999;
                localWall2 |= (1 << 5);
            } else if(map190.isDirt()) passability190 = 1;
            else passability190 = 0;
        } else {
            map190 = null;
        }
        
                
        loc192 = rc.getLocation().translate(1, 2);
        if (rc.onTheMap(loc192)) {
            map192 = rc.senseMapInfo(loc192);
            if(map192.isWall()) {
                passability192 = 9999;
                localWall2 |= (1 << 3);
            } else if(map192.isDirt()) passability192 = 1;
            else passability192 = 0;
        } else {
            map192 = null;
        }
        
                
        loc189 = rc.getLocation().translate(-2, 2);
        if (rc.onTheMap(loc189)) {
            map189 = rc.senseMapInfo(loc189);
            if(map189.isWall()) {
                passability189 = 9999;
                localWall2 |= (1 << 6);
            } else if(map189.isDirt()) passability189 = 1;
            else passability189 = 0;
        } else {
            map189 = null;
        }
        
                
        loc193 = rc.getLocation().translate(2, 2);
        if (rc.onTheMap(loc193)) {
            map193 = rc.senseMapInfo(loc193);
            if(map193.isWall()) {
                passability193 = 9999;
                localWall2 |= (1 << 2);
            } else if(map193.isDirt()) passability193 = 1;
            else passability193 = 0;
        } else {
            map193 = null;
        }
        
                
        loc182 = rc.getLocation().translate(0, 3);
        if (rc.onTheMap(loc182)) {
            map182 = rc.senseMapInfo(loc182);
            if(map182.isWall()) {
                passability182 = 9999;
                localWall1 |= (1 << 4);
            } else if(map182.isDirt()) passability182 = 1;
            else passability182 = 0;
        } else {
            map182 = null;
        }
        
                
        loc181 = rc.getLocation().translate(-1, 3);
        if (rc.onTheMap(loc181)) {
            map181 = rc.senseMapInfo(loc181);
            if(map181.isWall()) {
                passability181 = 9999;
                localWall1 |= (1 << 5);
            } else if(map181.isDirt()) passability181 = 1;
            else passability181 = 0;
        } else {
            map181 = null;
        }
        
                
        loc183 = rc.getLocation().translate(1, 3);
        if (rc.onTheMap(loc183)) {
            map183 = rc.senseMapInfo(loc183);
            if(map183.isWall()) {
                passability183 = 9999;
                localWall1 |= (1 << 3);
            } else if(map183.isDirt()) passability183 = 1;
            else passability183 = 0;
        } else {
            map183 = null;
        }
        
                
        loc180 = rc.getLocation().translate(-2, 3);
        if (rc.onTheMap(loc180)) {
            map180 = rc.senseMapInfo(loc180);
            if(map180.isWall()) {
                passability180 = 9999;
                localWall1 |= (1 << 6);
            } else if(map180.isDirt()) passability180 = 1;
            else passability180 = 0;
        } else {
            map180 = null;
        }
        
                
        loc184 = rc.getLocation().translate(2, 3);
        if (rc.onTheMap(loc184)) {
            map184 = rc.senseMapInfo(loc184);
            if(map184.isWall()) {
                passability184 = 9999;
                localWall1 |= (1 << 2);
            } else if(map184.isDirt()) passability184 = 1;
            else passability184 = 0;
        } else {
            map184 = null;
        }
        
                
        loc173 = rc.getLocation().translate(0, 4);
        if (rc.onTheMap(loc173)) {
            map173 = rc.senseMapInfo(loc173);
            if(map173.isWall()) {
                passability173 = 9999;
                localWall0 |= (1 << 4);
            } else if(map173.isDirt()) passability173 = 1;
            else passability173 = 0;
        } else {
            map173 = null;
        }
        
                
        loc172 = rc.getLocation().translate(-1, 4);
        if (rc.onTheMap(loc172)) {
            map172 = rc.senseMapInfo(loc172);
            if(map172.isWall()) {
                passability172 = 9999;
                localWall0 |= (1 << 5);
            } else if(map172.isDirt()) passability172 = 1;
            else passability172 = 0;
        } else {
            map172 = null;
        }
        
                
        loc174 = rc.getLocation().translate(1, 4);
        if (rc.onTheMap(loc174)) {
            map174 = rc.senseMapInfo(loc174);
            if(map174.isWall()) {
                passability174 = 9999;
                localWall0 |= (1 << 3);
            } else if(map174.isDirt()) passability174 = 1;
            else passability174 = 0;
        } else {
            map174 = null;
        }
        
                
        loc179 = rc.getLocation().translate(-3, 3);
        if (rc.onTheMap(loc179)) {
            map179 = rc.senseMapInfo(loc179);
            if(map179.isWall()) {
                passability179 = 9999;
                localWall1 |= (1 << 7);
            } else if(map179.isDirt()) passability179 = 1;
            else passability179 = 0;
        } else {
            map179 = null;
        }
        
                
        loc185 = rc.getLocation().translate(3, 3);
        if (rc.onTheMap(loc185)) {
            map185 = rc.senseMapInfo(loc185);
            if(map185.isWall()) {
                passability185 = 9999;
                localWall1 |= (1 << 1);
            } else if(map185.isDirt()) passability185 = 1;
            else passability185 = 0;
        } else {
            map185 = null;
        }
        
                
        loc171 = rc.getLocation().translate(-2, 4);
        if (rc.onTheMap(loc171)) {
            map171 = rc.senseMapInfo(loc171);
            if(map171.isWall()) {
                passability171 = 9999;
                localWall0 |= (1 << 6);
            } else if(map171.isDirt()) passability171 = 1;
            else passability171 = 0;
        } else {
            map171 = null;
        }
        
                
        loc175 = rc.getLocation().translate(2, 4);
        if (rc.onTheMap(loc175)) {
            map175 = rc.senseMapInfo(loc175);
            if(map175.isWall()) {
                passability175 = 9999;
                localWall0 |= (1 << 2);
            } else if(map175.isDirt()) passability175 = 1;
            else passability175 = 0;
        } else {
            map175 = null;
        }
        
                break;
            
                case Direction.NORTHEAST:
                localSeen0 = 0b001110000;
                localSeen1 = 0b011110000;
                localSeen2 = 0b111110000;
                localSeen3 = 0b111110000;
                localSeen4 = 0b111110000;
                localSeen5 = 0b000000000;
                localSeen6 = 0b000000000;
                localSeen7 = 0b000000000;
                localSeen8 = 0b000000000;
                
        loc209 = rc.getLocation().translate(0, 0);
        if (rc.onTheMap(loc209)) {
            map209 = rc.senseMapInfo(loc209);
            if(map209.isWall()) {
                passability209 = 9999;
                localWall4 |= (1 << 4);
            } else if(map209.isDirt()) passability209 = 1;
            else passability209 = 0;
        } else {
            map209 = null;
        }
        
                
        loc200 = rc.getLocation().translate(0, 1);
        if (rc.onTheMap(loc200)) {
            map200 = rc.senseMapInfo(loc200);
            if(map200.isWall()) {
                passability200 = 9999;
                localWall3 |= (1 << 4);
            } else if(map200.isDirt()) passability200 = 1;
            else passability200 = 0;
        } else {
            map200 = null;
        }
        
                
        loc210 = rc.getLocation().translate(1, 0);
        if (rc.onTheMap(loc210)) {
            map210 = rc.senseMapInfo(loc210);
            if(map210.isWall()) {
                passability210 = 9999;
                localWall4 |= (1 << 3);
            } else if(map210.isDirt()) passability210 = 1;
            else passability210 = 0;
        } else {
            map210 = null;
        }
        
                
        loc201 = rc.getLocation().translate(1, 1);
        if (rc.onTheMap(loc201)) {
            map201 = rc.senseMapInfo(loc201);
            if(map201.isWall()) {
                passability201 = 9999;
                localWall3 |= (1 << 3);
            } else if(map201.isDirt()) passability201 = 1;
            else passability201 = 0;
        } else {
            map201 = null;
        }
        
                
        loc191 = rc.getLocation().translate(0, 2);
        if (rc.onTheMap(loc191)) {
            map191 = rc.senseMapInfo(loc191);
            if(map191.isWall()) {
                passability191 = 9999;
                localWall2 |= (1 << 4);
            } else if(map191.isDirt()) passability191 = 1;
            else passability191 = 0;
        } else {
            map191 = null;
        }
        
                
        loc211 = rc.getLocation().translate(2, 0);
        if (rc.onTheMap(loc211)) {
            map211 = rc.senseMapInfo(loc211);
            if(map211.isWall()) {
                passability211 = 9999;
                localWall4 |= (1 << 2);
            } else if(map211.isDirt()) passability211 = 1;
            else passability211 = 0;
        } else {
            map211 = null;
        }
        
                
        loc192 = rc.getLocation().translate(1, 2);
        if (rc.onTheMap(loc192)) {
            map192 = rc.senseMapInfo(loc192);
            if(map192.isWall()) {
                passability192 = 9999;
                localWall2 |= (1 << 3);
            } else if(map192.isDirt()) passability192 = 1;
            else passability192 = 0;
        } else {
            map192 = null;
        }
        
                
        loc202 = rc.getLocation().translate(2, 1);
        if (rc.onTheMap(loc202)) {
            map202 = rc.senseMapInfo(loc202);
            if(map202.isWall()) {
                passability202 = 9999;
                localWall3 |= (1 << 2);
            } else if(map202.isDirt()) passability202 = 1;
            else passability202 = 0;
        } else {
            map202 = null;
        }
        
                
        loc193 = rc.getLocation().translate(2, 2);
        if (rc.onTheMap(loc193)) {
            map193 = rc.senseMapInfo(loc193);
            if(map193.isWall()) {
                passability193 = 9999;
                localWall2 |= (1 << 2);
            } else if(map193.isDirt()) passability193 = 1;
            else passability193 = 0;
        } else {
            map193 = null;
        }
        
                
        loc182 = rc.getLocation().translate(0, 3);
        if (rc.onTheMap(loc182)) {
            map182 = rc.senseMapInfo(loc182);
            if(map182.isWall()) {
                passability182 = 9999;
                localWall1 |= (1 << 4);
            } else if(map182.isDirt()) passability182 = 1;
            else passability182 = 0;
        } else {
            map182 = null;
        }
        
                
        loc212 = rc.getLocation().translate(3, 0);
        if (rc.onTheMap(loc212)) {
            map212 = rc.senseMapInfo(loc212);
            if(map212.isWall()) {
                passability212 = 9999;
                localWall4 |= (1 << 1);
            } else if(map212.isDirt()) passability212 = 1;
            else passability212 = 0;
        } else {
            map212 = null;
        }
        
                
        loc183 = rc.getLocation().translate(1, 3);
        if (rc.onTheMap(loc183)) {
            map183 = rc.senseMapInfo(loc183);
            if(map183.isWall()) {
                passability183 = 9999;
                localWall1 |= (1 << 3);
            } else if(map183.isDirt()) passability183 = 1;
            else passability183 = 0;
        } else {
            map183 = null;
        }
        
                
        loc203 = rc.getLocation().translate(3, 1);
        if (rc.onTheMap(loc203)) {
            map203 = rc.senseMapInfo(loc203);
            if(map203.isWall()) {
                passability203 = 9999;
                localWall3 |= (1 << 1);
            } else if(map203.isDirt()) passability203 = 1;
            else passability203 = 0;
        } else {
            map203 = null;
        }
        
                
        loc184 = rc.getLocation().translate(2, 3);
        if (rc.onTheMap(loc184)) {
            map184 = rc.senseMapInfo(loc184);
            if(map184.isWall()) {
                passability184 = 9999;
                localWall1 |= (1 << 2);
            } else if(map184.isDirt()) passability184 = 1;
            else passability184 = 0;
        } else {
            map184 = null;
        }
        
                
        loc194 = rc.getLocation().translate(3, 2);
        if (rc.onTheMap(loc194)) {
            map194 = rc.senseMapInfo(loc194);
            if(map194.isWall()) {
                passability194 = 9999;
                localWall2 |= (1 << 1);
            } else if(map194.isDirt()) passability194 = 1;
            else passability194 = 0;
        } else {
            map194 = null;
        }
        
                
        loc173 = rc.getLocation().translate(0, 4);
        if (rc.onTheMap(loc173)) {
            map173 = rc.senseMapInfo(loc173);
            if(map173.isWall()) {
                passability173 = 9999;
                localWall0 |= (1 << 4);
            } else if(map173.isDirt()) passability173 = 1;
            else passability173 = 0;
        } else {
            map173 = null;
        }
        
                
        loc213 = rc.getLocation().translate(4, 0);
        if (rc.onTheMap(loc213)) {
            map213 = rc.senseMapInfo(loc213);
            if(map213.isWall()) {
                passability213 = 9999;
                localWall4 |= (1 << 0);
            } else if(map213.isDirt()) passability213 = 1;
            else passability213 = 0;
        } else {
            map213 = null;
        }
        
                
        loc174 = rc.getLocation().translate(1, 4);
        if (rc.onTheMap(loc174)) {
            map174 = rc.senseMapInfo(loc174);
            if(map174.isWall()) {
                passability174 = 9999;
                localWall0 |= (1 << 3);
            } else if(map174.isDirt()) passability174 = 1;
            else passability174 = 0;
        } else {
            map174 = null;
        }
        
                
        loc204 = rc.getLocation().translate(4, 1);
        if (rc.onTheMap(loc204)) {
            map204 = rc.senseMapInfo(loc204);
            if(map204.isWall()) {
                passability204 = 9999;
                localWall3 |= (1 << 0);
            } else if(map204.isDirt()) passability204 = 1;
            else passability204 = 0;
        } else {
            map204 = null;
        }
        
                
        loc185 = rc.getLocation().translate(3, 3);
        if (rc.onTheMap(loc185)) {
            map185 = rc.senseMapInfo(loc185);
            if(map185.isWall()) {
                passability185 = 9999;
                localWall1 |= (1 << 1);
            } else if(map185.isDirt()) passability185 = 1;
            else passability185 = 0;
        } else {
            map185 = null;
        }
        
                
        loc175 = rc.getLocation().translate(2, 4);
        if (rc.onTheMap(loc175)) {
            map175 = rc.senseMapInfo(loc175);
            if(map175.isWall()) {
                passability175 = 9999;
                localWall0 |= (1 << 2);
            } else if(map175.isDirt()) passability175 = 1;
            else passability175 = 0;
        } else {
            map175 = null;
        }
        
                
        loc195 = rc.getLocation().translate(4, 2);
        if (rc.onTheMap(loc195)) {
            map195 = rc.senseMapInfo(loc195);
            if(map195.isWall()) {
                passability195 = 9999;
                localWall2 |= (1 << 0);
            } else if(map195.isDirt()) passability195 = 1;
            else passability195 = 0;
        } else {
            map195 = null;
        }
        
                break;
            
                case Direction.EAST:
                localSeen0 = 0b000000000;
                localSeen1 = 0b010000000;
                localSeen2 = 0b111000000;
                localSeen3 = 0b111100000;
                localSeen4 = 0b111110000;
                localSeen5 = 0b111100000;
                localSeen6 = 0b111000000;
                localSeen7 = 0b010000000;
                localSeen8 = 0b000000000;
                
        loc209 = rc.getLocation().translate(0, 0);
        if (rc.onTheMap(loc209)) {
            map209 = rc.senseMapInfo(loc209);
            if(map209.isWall()) {
                passability209 = 9999;
                localWall4 |= (1 << 4);
            } else if(map209.isDirt()) passability209 = 1;
            else passability209 = 0;
        } else {
            map209 = null;
        }
        
                
        loc210 = rc.getLocation().translate(1, 0);
        if (rc.onTheMap(loc210)) {
            map210 = rc.senseMapInfo(loc210);
            if(map210.isWall()) {
                passability210 = 9999;
                localWall4 |= (1 << 3);
            } else if(map210.isDirt()) passability210 = 1;
            else passability210 = 0;
        } else {
            map210 = null;
        }
        
                
        loc201 = rc.getLocation().translate(1, 1);
        if (rc.onTheMap(loc201)) {
            map201 = rc.senseMapInfo(loc201);
            if(map201.isWall()) {
                passability201 = 9999;
                localWall3 |= (1 << 3);
            } else if(map201.isDirt()) passability201 = 1;
            else passability201 = 0;
        } else {
            map201 = null;
        }
        
                
        loc219 = rc.getLocation().translate(1, -1);
        if (rc.onTheMap(loc219)) {
            map219 = rc.senseMapInfo(loc219);
            if(map219.isWall()) {
                passability219 = 9999;
                localWall5 |= (1 << 3);
            } else if(map219.isDirt()) passability219 = 1;
            else passability219 = 0;
        } else {
            map219 = null;
        }
        
                
        loc211 = rc.getLocation().translate(2, 0);
        if (rc.onTheMap(loc211)) {
            map211 = rc.senseMapInfo(loc211);
            if(map211.isWall()) {
                passability211 = 9999;
                localWall4 |= (1 << 2);
            } else if(map211.isDirt()) passability211 = 1;
            else passability211 = 0;
        } else {
            map211 = null;
        }
        
                
        loc202 = rc.getLocation().translate(2, 1);
        if (rc.onTheMap(loc202)) {
            map202 = rc.senseMapInfo(loc202);
            if(map202.isWall()) {
                passability202 = 9999;
                localWall3 |= (1 << 2);
            } else if(map202.isDirt()) passability202 = 1;
            else passability202 = 0;
        } else {
            map202 = null;
        }
        
                
        loc220 = rc.getLocation().translate(2, -1);
        if (rc.onTheMap(loc220)) {
            map220 = rc.senseMapInfo(loc220);
            if(map220.isWall()) {
                passability220 = 9999;
                localWall5 |= (1 << 2);
            } else if(map220.isDirt()) passability220 = 1;
            else passability220 = 0;
        } else {
            map220 = null;
        }
        
                
        loc193 = rc.getLocation().translate(2, 2);
        if (rc.onTheMap(loc193)) {
            map193 = rc.senseMapInfo(loc193);
            if(map193.isWall()) {
                passability193 = 9999;
                localWall2 |= (1 << 2);
            } else if(map193.isDirt()) passability193 = 1;
            else passability193 = 0;
        } else {
            map193 = null;
        }
        
                
        loc229 = rc.getLocation().translate(2, -2);
        if (rc.onTheMap(loc229)) {
            map229 = rc.senseMapInfo(loc229);
            if(map229.isWall()) {
                passability229 = 9999;
                localWall6 |= (1 << 2);
            } else if(map229.isDirt()) passability229 = 1;
            else passability229 = 0;
        } else {
            map229 = null;
        }
        
                
        loc212 = rc.getLocation().translate(3, 0);
        if (rc.onTheMap(loc212)) {
            map212 = rc.senseMapInfo(loc212);
            if(map212.isWall()) {
                passability212 = 9999;
                localWall4 |= (1 << 1);
            } else if(map212.isDirt()) passability212 = 1;
            else passability212 = 0;
        } else {
            map212 = null;
        }
        
                
        loc203 = rc.getLocation().translate(3, 1);
        if (rc.onTheMap(loc203)) {
            map203 = rc.senseMapInfo(loc203);
            if(map203.isWall()) {
                passability203 = 9999;
                localWall3 |= (1 << 1);
            } else if(map203.isDirt()) passability203 = 1;
            else passability203 = 0;
        } else {
            map203 = null;
        }
        
                
        loc221 = rc.getLocation().translate(3, -1);
        if (rc.onTheMap(loc221)) {
            map221 = rc.senseMapInfo(loc221);
            if(map221.isWall()) {
                passability221 = 9999;
                localWall5 |= (1 << 1);
            } else if(map221.isDirt()) passability221 = 1;
            else passability221 = 0;
        } else {
            map221 = null;
        }
        
                
        loc194 = rc.getLocation().translate(3, 2);
        if (rc.onTheMap(loc194)) {
            map194 = rc.senseMapInfo(loc194);
            if(map194.isWall()) {
                passability194 = 9999;
                localWall2 |= (1 << 1);
            } else if(map194.isDirt()) passability194 = 1;
            else passability194 = 0;
        } else {
            map194 = null;
        }
        
                
        loc230 = rc.getLocation().translate(3, -2);
        if (rc.onTheMap(loc230)) {
            map230 = rc.senseMapInfo(loc230);
            if(map230.isWall()) {
                passability230 = 9999;
                localWall6 |= (1 << 1);
            } else if(map230.isDirt()) passability230 = 1;
            else passability230 = 0;
        } else {
            map230 = null;
        }
        
                
        loc213 = rc.getLocation().translate(4, 0);
        if (rc.onTheMap(loc213)) {
            map213 = rc.senseMapInfo(loc213);
            if(map213.isWall()) {
                passability213 = 9999;
                localWall4 |= (1 << 0);
            } else if(map213.isDirt()) passability213 = 1;
            else passability213 = 0;
        } else {
            map213 = null;
        }
        
                
        loc204 = rc.getLocation().translate(4, 1);
        if (rc.onTheMap(loc204)) {
            map204 = rc.senseMapInfo(loc204);
            if(map204.isWall()) {
                passability204 = 9999;
                localWall3 |= (1 << 0);
            } else if(map204.isDirt()) passability204 = 1;
            else passability204 = 0;
        } else {
            map204 = null;
        }
        
                
        loc222 = rc.getLocation().translate(4, -1);
        if (rc.onTheMap(loc222)) {
            map222 = rc.senseMapInfo(loc222);
            if(map222.isWall()) {
                passability222 = 9999;
                localWall5 |= (1 << 0);
            } else if(map222.isDirt()) passability222 = 1;
            else passability222 = 0;
        } else {
            map222 = null;
        }
        
                
        loc185 = rc.getLocation().translate(3, 3);
        if (rc.onTheMap(loc185)) {
            map185 = rc.senseMapInfo(loc185);
            if(map185.isWall()) {
                passability185 = 9999;
                localWall1 |= (1 << 1);
            } else if(map185.isDirt()) passability185 = 1;
            else passability185 = 0;
        } else {
            map185 = null;
        }
        
                
        loc239 = rc.getLocation().translate(3, -3);
        if (rc.onTheMap(loc239)) {
            map239 = rc.senseMapInfo(loc239);
            if(map239.isWall()) {
                passability239 = 9999;
                localWall7 |= (1 << 1);
            } else if(map239.isDirt()) passability239 = 1;
            else passability239 = 0;
        } else {
            map239 = null;
        }
        
                
        loc195 = rc.getLocation().translate(4, 2);
        if (rc.onTheMap(loc195)) {
            map195 = rc.senseMapInfo(loc195);
            if(map195.isWall()) {
                passability195 = 9999;
                localWall2 |= (1 << 0);
            } else if(map195.isDirt()) passability195 = 1;
            else passability195 = 0;
        } else {
            map195 = null;
        }
        
                
        loc231 = rc.getLocation().translate(4, -2);
        if (rc.onTheMap(loc231)) {
            map231 = rc.senseMapInfo(loc231);
            if(map231.isWall()) {
                passability231 = 9999;
                localWall6 |= (1 << 0);
            } else if(map231.isDirt()) passability231 = 1;
            else passability231 = 0;
        } else {
            map231 = null;
        }
        
                break;
            
                case Direction.SOUTHEAST:
                localSeen0 = 0b000000000;
                localSeen1 = 0b000000000;
                localSeen2 = 0b000000000;
                localSeen3 = 0b000000000;
                localSeen4 = 0b111110000;
                localSeen5 = 0b111110000;
                localSeen6 = 0b111110000;
                localSeen7 = 0b011110000;
                localSeen8 = 0b001110000;
                
        loc209 = rc.getLocation().translate(0, 0);
        if (rc.onTheMap(loc209)) {
            map209 = rc.senseMapInfo(loc209);
            if(map209.isWall()) {
                passability209 = 9999;
                localWall4 |= (1 << 4);
            } else if(map209.isDirt()) passability209 = 1;
            else passability209 = 0;
        } else {
            map209 = null;
        }
        
                
        loc210 = rc.getLocation().translate(1, 0);
        if (rc.onTheMap(loc210)) {
            map210 = rc.senseMapInfo(loc210);
            if(map210.isWall()) {
                passability210 = 9999;
                localWall4 |= (1 << 3);
            } else if(map210.isDirt()) passability210 = 1;
            else passability210 = 0;
        } else {
            map210 = null;
        }
        
                
        loc218 = rc.getLocation().translate(0, -1);
        if (rc.onTheMap(loc218)) {
            map218 = rc.senseMapInfo(loc218);
            if(map218.isWall()) {
                passability218 = 9999;
                localWall5 |= (1 << 4);
            } else if(map218.isDirt()) passability218 = 1;
            else passability218 = 0;
        } else {
            map218 = null;
        }
        
                
        loc219 = rc.getLocation().translate(1, -1);
        if (rc.onTheMap(loc219)) {
            map219 = rc.senseMapInfo(loc219);
            if(map219.isWall()) {
                passability219 = 9999;
                localWall5 |= (1 << 3);
            } else if(map219.isDirt()) passability219 = 1;
            else passability219 = 0;
        } else {
            map219 = null;
        }
        
                
        loc211 = rc.getLocation().translate(2, 0);
        if (rc.onTheMap(loc211)) {
            map211 = rc.senseMapInfo(loc211);
            if(map211.isWall()) {
                passability211 = 9999;
                localWall4 |= (1 << 2);
            } else if(map211.isDirt()) passability211 = 1;
            else passability211 = 0;
        } else {
            map211 = null;
        }
        
                
        loc227 = rc.getLocation().translate(0, -2);
        if (rc.onTheMap(loc227)) {
            map227 = rc.senseMapInfo(loc227);
            if(map227.isWall()) {
                passability227 = 9999;
                localWall6 |= (1 << 4);
            } else if(map227.isDirt()) passability227 = 1;
            else passability227 = 0;
        } else {
            map227 = null;
        }
        
                
        loc220 = rc.getLocation().translate(2, -1);
        if (rc.onTheMap(loc220)) {
            map220 = rc.senseMapInfo(loc220);
            if(map220.isWall()) {
                passability220 = 9999;
                localWall5 |= (1 << 2);
            } else if(map220.isDirt()) passability220 = 1;
            else passability220 = 0;
        } else {
            map220 = null;
        }
        
                
        loc228 = rc.getLocation().translate(1, -2);
        if (rc.onTheMap(loc228)) {
            map228 = rc.senseMapInfo(loc228);
            if(map228.isWall()) {
                passability228 = 9999;
                localWall6 |= (1 << 3);
            } else if(map228.isDirt()) passability228 = 1;
            else passability228 = 0;
        } else {
            map228 = null;
        }
        
                
        loc229 = rc.getLocation().translate(2, -2);
        if (rc.onTheMap(loc229)) {
            map229 = rc.senseMapInfo(loc229);
            if(map229.isWall()) {
                passability229 = 9999;
                localWall6 |= (1 << 2);
            } else if(map229.isDirt()) passability229 = 1;
            else passability229 = 0;
        } else {
            map229 = null;
        }
        
                
        loc212 = rc.getLocation().translate(3, 0);
        if (rc.onTheMap(loc212)) {
            map212 = rc.senseMapInfo(loc212);
            if(map212.isWall()) {
                passability212 = 9999;
                localWall4 |= (1 << 1);
            } else if(map212.isDirt()) passability212 = 1;
            else passability212 = 0;
        } else {
            map212 = null;
        }
        
                
        loc236 = rc.getLocation().translate(0, -3);
        if (rc.onTheMap(loc236)) {
            map236 = rc.senseMapInfo(loc236);
            if(map236.isWall()) {
                passability236 = 9999;
                localWall7 |= (1 << 4);
            } else if(map236.isDirt()) passability236 = 1;
            else passability236 = 0;
        } else {
            map236 = null;
        }
        
                
        loc221 = rc.getLocation().translate(3, -1);
        if (rc.onTheMap(loc221)) {
            map221 = rc.senseMapInfo(loc221);
            if(map221.isWall()) {
                passability221 = 9999;
                localWall5 |= (1 << 1);
            } else if(map221.isDirt()) passability221 = 1;
            else passability221 = 0;
        } else {
            map221 = null;
        }
        
                
        loc237 = rc.getLocation().translate(1, -3);
        if (rc.onTheMap(loc237)) {
            map237 = rc.senseMapInfo(loc237);
            if(map237.isWall()) {
                passability237 = 9999;
                localWall7 |= (1 << 3);
            } else if(map237.isDirt()) passability237 = 1;
            else passability237 = 0;
        } else {
            map237 = null;
        }
        
                
        loc230 = rc.getLocation().translate(3, -2);
        if (rc.onTheMap(loc230)) {
            map230 = rc.senseMapInfo(loc230);
            if(map230.isWall()) {
                passability230 = 9999;
                localWall6 |= (1 << 1);
            } else if(map230.isDirt()) passability230 = 1;
            else passability230 = 0;
        } else {
            map230 = null;
        }
        
                
        loc238 = rc.getLocation().translate(2, -3);
        if (rc.onTheMap(loc238)) {
            map238 = rc.senseMapInfo(loc238);
            if(map238.isWall()) {
                passability238 = 9999;
                localWall7 |= (1 << 2);
            } else if(map238.isDirt()) passability238 = 1;
            else passability238 = 0;
        } else {
            map238 = null;
        }
        
                
        loc213 = rc.getLocation().translate(4, 0);
        if (rc.onTheMap(loc213)) {
            map213 = rc.senseMapInfo(loc213);
            if(map213.isWall()) {
                passability213 = 9999;
                localWall4 |= (1 << 0);
            } else if(map213.isDirt()) passability213 = 1;
            else passability213 = 0;
        } else {
            map213 = null;
        }
        
                
        loc245 = rc.getLocation().translate(0, -4);
        if (rc.onTheMap(loc245)) {
            map245 = rc.senseMapInfo(loc245);
            if(map245.isWall()) {
                passability245 = 9999;
                localWall8 |= (1 << 4);
            } else if(map245.isDirt()) passability245 = 1;
            else passability245 = 0;
        } else {
            map245 = null;
        }
        
                
        loc222 = rc.getLocation().translate(4, -1);
        if (rc.onTheMap(loc222)) {
            map222 = rc.senseMapInfo(loc222);
            if(map222.isWall()) {
                passability222 = 9999;
                localWall5 |= (1 << 0);
            } else if(map222.isDirt()) passability222 = 1;
            else passability222 = 0;
        } else {
            map222 = null;
        }
        
                
        loc246 = rc.getLocation().translate(1, -4);
        if (rc.onTheMap(loc246)) {
            map246 = rc.senseMapInfo(loc246);
            if(map246.isWall()) {
                passability246 = 9999;
                localWall8 |= (1 << 3);
            } else if(map246.isDirt()) passability246 = 1;
            else passability246 = 0;
        } else {
            map246 = null;
        }
        
                
        loc239 = rc.getLocation().translate(3, -3);
        if (rc.onTheMap(loc239)) {
            map239 = rc.senseMapInfo(loc239);
            if(map239.isWall()) {
                passability239 = 9999;
                localWall7 |= (1 << 1);
            } else if(map239.isDirt()) passability239 = 1;
            else passability239 = 0;
        } else {
            map239 = null;
        }
        
                
        loc231 = rc.getLocation().translate(4, -2);
        if (rc.onTheMap(loc231)) {
            map231 = rc.senseMapInfo(loc231);
            if(map231.isWall()) {
                passability231 = 9999;
                localWall6 |= (1 << 0);
            } else if(map231.isDirt()) passability231 = 1;
            else passability231 = 0;
        } else {
            map231 = null;
        }
        
                
        loc247 = rc.getLocation().translate(2, -4);
        if (rc.onTheMap(loc247)) {
            map247 = rc.senseMapInfo(loc247);
            if(map247.isWall()) {
                passability247 = 9999;
                localWall8 |= (1 << 2);
            } else if(map247.isDirt()) passability247 = 1;
            else passability247 = 0;
        } else {
            map247 = null;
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
                
        loc218 = rc.getLocation().translate(0, -1);
        if (rc.onTheMap(loc218)) {
            map218 = rc.senseMapInfo(loc218);
            if(map218.isWall()) {
                passability218 = 9999;
                localWall5 |= (1 << 4);
            } else if(map218.isDirt()) passability218 = 1;
            else passability218 = 0;
        } else {
            map218 = null;
        }
        
                
        loc217 = rc.getLocation().translate(-1, -1);
        if (rc.onTheMap(loc217)) {
            map217 = rc.senseMapInfo(loc217);
            if(map217.isWall()) {
                passability217 = 9999;
                localWall5 |= (1 << 5);
            } else if(map217.isDirt()) passability217 = 1;
            else passability217 = 0;
        } else {
            map217 = null;
        }
        
                
        loc219 = rc.getLocation().translate(1, -1);
        if (rc.onTheMap(loc219)) {
            map219 = rc.senseMapInfo(loc219);
            if(map219.isWall()) {
                passability219 = 9999;
                localWall5 |= (1 << 3);
            } else if(map219.isDirt()) passability219 = 1;
            else passability219 = 0;
        } else {
            map219 = null;
        }
        
                
        loc227 = rc.getLocation().translate(0, -2);
        if (rc.onTheMap(loc227)) {
            map227 = rc.senseMapInfo(loc227);
            if(map227.isWall()) {
                passability227 = 9999;
                localWall6 |= (1 << 4);
            } else if(map227.isDirt()) passability227 = 1;
            else passability227 = 0;
        } else {
            map227 = null;
        }
        
                
        loc226 = rc.getLocation().translate(-1, -2);
        if (rc.onTheMap(loc226)) {
            map226 = rc.senseMapInfo(loc226);
            if(map226.isWall()) {
                passability226 = 9999;
                localWall6 |= (1 << 5);
            } else if(map226.isDirt()) passability226 = 1;
            else passability226 = 0;
        } else {
            map226 = null;
        }
        
                
        loc228 = rc.getLocation().translate(1, -2);
        if (rc.onTheMap(loc228)) {
            map228 = rc.senseMapInfo(loc228);
            if(map228.isWall()) {
                passability228 = 9999;
                localWall6 |= (1 << 3);
            } else if(map228.isDirt()) passability228 = 1;
            else passability228 = 0;
        } else {
            map228 = null;
        }
        
                
        loc225 = rc.getLocation().translate(-2, -2);
        if (rc.onTheMap(loc225)) {
            map225 = rc.senseMapInfo(loc225);
            if(map225.isWall()) {
                passability225 = 9999;
                localWall6 |= (1 << 6);
            } else if(map225.isDirt()) passability225 = 1;
            else passability225 = 0;
        } else {
            map225 = null;
        }
        
                
        loc229 = rc.getLocation().translate(2, -2);
        if (rc.onTheMap(loc229)) {
            map229 = rc.senseMapInfo(loc229);
            if(map229.isWall()) {
                passability229 = 9999;
                localWall6 |= (1 << 2);
            } else if(map229.isDirt()) passability229 = 1;
            else passability229 = 0;
        } else {
            map229 = null;
        }
        
                
        loc236 = rc.getLocation().translate(0, -3);
        if (rc.onTheMap(loc236)) {
            map236 = rc.senseMapInfo(loc236);
            if(map236.isWall()) {
                passability236 = 9999;
                localWall7 |= (1 << 4);
            } else if(map236.isDirt()) passability236 = 1;
            else passability236 = 0;
        } else {
            map236 = null;
        }
        
                
        loc235 = rc.getLocation().translate(-1, -3);
        if (rc.onTheMap(loc235)) {
            map235 = rc.senseMapInfo(loc235);
            if(map235.isWall()) {
                passability235 = 9999;
                localWall7 |= (1 << 5);
            } else if(map235.isDirt()) passability235 = 1;
            else passability235 = 0;
        } else {
            map235 = null;
        }
        
                
        loc237 = rc.getLocation().translate(1, -3);
        if (rc.onTheMap(loc237)) {
            map237 = rc.senseMapInfo(loc237);
            if(map237.isWall()) {
                passability237 = 9999;
                localWall7 |= (1 << 3);
            } else if(map237.isDirt()) passability237 = 1;
            else passability237 = 0;
        } else {
            map237 = null;
        }
        
                
        loc234 = rc.getLocation().translate(-2, -3);
        if (rc.onTheMap(loc234)) {
            map234 = rc.senseMapInfo(loc234);
            if(map234.isWall()) {
                passability234 = 9999;
                localWall7 |= (1 << 6);
            } else if(map234.isDirt()) passability234 = 1;
            else passability234 = 0;
        } else {
            map234 = null;
        }
        
                
        loc238 = rc.getLocation().translate(2, -3);
        if (rc.onTheMap(loc238)) {
            map238 = rc.senseMapInfo(loc238);
            if(map238.isWall()) {
                passability238 = 9999;
                localWall7 |= (1 << 2);
            } else if(map238.isDirt()) passability238 = 1;
            else passability238 = 0;
        } else {
            map238 = null;
        }
        
                
        loc245 = rc.getLocation().translate(0, -4);
        if (rc.onTheMap(loc245)) {
            map245 = rc.senseMapInfo(loc245);
            if(map245.isWall()) {
                passability245 = 9999;
                localWall8 |= (1 << 4);
            } else if(map245.isDirt()) passability245 = 1;
            else passability245 = 0;
        } else {
            map245 = null;
        }
        
                
        loc244 = rc.getLocation().translate(-1, -4);
        if (rc.onTheMap(loc244)) {
            map244 = rc.senseMapInfo(loc244);
            if(map244.isWall()) {
                passability244 = 9999;
                localWall8 |= (1 << 5);
            } else if(map244.isDirt()) passability244 = 1;
            else passability244 = 0;
        } else {
            map244 = null;
        }
        
                
        loc246 = rc.getLocation().translate(1, -4);
        if (rc.onTheMap(loc246)) {
            map246 = rc.senseMapInfo(loc246);
            if(map246.isWall()) {
                passability246 = 9999;
                localWall8 |= (1 << 3);
            } else if(map246.isDirt()) passability246 = 1;
            else passability246 = 0;
        } else {
            map246 = null;
        }
        
                
        loc233 = rc.getLocation().translate(-3, -3);
        if (rc.onTheMap(loc233)) {
            map233 = rc.senseMapInfo(loc233);
            if(map233.isWall()) {
                passability233 = 9999;
                localWall7 |= (1 << 7);
            } else if(map233.isDirt()) passability233 = 1;
            else passability233 = 0;
        } else {
            map233 = null;
        }
        
                
        loc239 = rc.getLocation().translate(3, -3);
        if (rc.onTheMap(loc239)) {
            map239 = rc.senseMapInfo(loc239);
            if(map239.isWall()) {
                passability239 = 9999;
                localWall7 |= (1 << 1);
            } else if(map239.isDirt()) passability239 = 1;
            else passability239 = 0;
        } else {
            map239 = null;
        }
        
                
        loc243 = rc.getLocation().translate(-2, -4);
        if (rc.onTheMap(loc243)) {
            map243 = rc.senseMapInfo(loc243);
            if(map243.isWall()) {
                passability243 = 9999;
                localWall8 |= (1 << 6);
            } else if(map243.isDirt()) passability243 = 1;
            else passability243 = 0;
        } else {
            map243 = null;
        }
        
                
        loc247 = rc.getLocation().translate(2, -4);
        if (rc.onTheMap(loc247)) {
            map247 = rc.senseMapInfo(loc247);
            if(map247.isWall()) {
                passability247 = 9999;
                localWall8 |= (1 << 2);
            } else if(map247.isDirt()) passability247 = 1;
            else passability247 = 0;
        } else {
            map247 = null;
        }
        
                break;
            
                case Direction.SOUTHWEST:
                localSeen0 = 0b000000000;
                localSeen1 = 0b000000000;
                localSeen2 = 0b000000000;
                localSeen3 = 0b000000000;
                localSeen4 = 0b000001111;
                localSeen5 = 0b000011111;
                localSeen6 = 0b000011111;
                localSeen7 = 0b000011110;
                localSeen8 = 0b000011100;
                
        loc208 = rc.getLocation().translate(-1, 0);
        if (rc.onTheMap(loc208)) {
            map208 = rc.senseMapInfo(loc208);
            if(map208.isWall()) {
                passability208 = 9999;
                localWall4 |= (1 << 5);
            } else if(map208.isDirt()) passability208 = 1;
            else passability208 = 0;
        } else {
            map208 = null;
        }
        
                
        loc218 = rc.getLocation().translate(0, -1);
        if (rc.onTheMap(loc218)) {
            map218 = rc.senseMapInfo(loc218);
            if(map218.isWall()) {
                passability218 = 9999;
                localWall5 |= (1 << 4);
            } else if(map218.isDirt()) passability218 = 1;
            else passability218 = 0;
        } else {
            map218 = null;
        }
        
                
        loc217 = rc.getLocation().translate(-1, -1);
        if (rc.onTheMap(loc217)) {
            map217 = rc.senseMapInfo(loc217);
            if(map217.isWall()) {
                passability217 = 9999;
                localWall5 |= (1 << 5);
            } else if(map217.isDirt()) passability217 = 1;
            else passability217 = 0;
        } else {
            map217 = null;
        }
        
                
        loc207 = rc.getLocation().translate(-2, 0);
        if (rc.onTheMap(loc207)) {
            map207 = rc.senseMapInfo(loc207);
            if(map207.isWall()) {
                passability207 = 9999;
                localWall4 |= (1 << 6);
            } else if(map207.isDirt()) passability207 = 1;
            else passability207 = 0;
        } else {
            map207 = null;
        }
        
                
        loc227 = rc.getLocation().translate(0, -2);
        if (rc.onTheMap(loc227)) {
            map227 = rc.senseMapInfo(loc227);
            if(map227.isWall()) {
                passability227 = 9999;
                localWall6 |= (1 << 4);
            } else if(map227.isDirt()) passability227 = 1;
            else passability227 = 0;
        } else {
            map227 = null;
        }
        
                
        loc216 = rc.getLocation().translate(-2, -1);
        if (rc.onTheMap(loc216)) {
            map216 = rc.senseMapInfo(loc216);
            if(map216.isWall()) {
                passability216 = 9999;
                localWall5 |= (1 << 6);
            } else if(map216.isDirt()) passability216 = 1;
            else passability216 = 0;
        } else {
            map216 = null;
        }
        
                
        loc226 = rc.getLocation().translate(-1, -2);
        if (rc.onTheMap(loc226)) {
            map226 = rc.senseMapInfo(loc226);
            if(map226.isWall()) {
                passability226 = 9999;
                localWall6 |= (1 << 5);
            } else if(map226.isDirt()) passability226 = 1;
            else passability226 = 0;
        } else {
            map226 = null;
        }
        
                
        loc225 = rc.getLocation().translate(-2, -2);
        if (rc.onTheMap(loc225)) {
            map225 = rc.senseMapInfo(loc225);
            if(map225.isWall()) {
                passability225 = 9999;
                localWall6 |= (1 << 6);
            } else if(map225.isDirt()) passability225 = 1;
            else passability225 = 0;
        } else {
            map225 = null;
        }
        
                
        loc206 = rc.getLocation().translate(-3, 0);
        if (rc.onTheMap(loc206)) {
            map206 = rc.senseMapInfo(loc206);
            if(map206.isWall()) {
                passability206 = 9999;
                localWall4 |= (1 << 7);
            } else if(map206.isDirt()) passability206 = 1;
            else passability206 = 0;
        } else {
            map206 = null;
        }
        
                
        loc236 = rc.getLocation().translate(0, -3);
        if (rc.onTheMap(loc236)) {
            map236 = rc.senseMapInfo(loc236);
            if(map236.isWall()) {
                passability236 = 9999;
                localWall7 |= (1 << 4);
            } else if(map236.isDirt()) passability236 = 1;
            else passability236 = 0;
        } else {
            map236 = null;
        }
        
                
        loc215 = rc.getLocation().translate(-3, -1);
        if (rc.onTheMap(loc215)) {
            map215 = rc.senseMapInfo(loc215);
            if(map215.isWall()) {
                passability215 = 9999;
                localWall5 |= (1 << 7);
            } else if(map215.isDirt()) passability215 = 1;
            else passability215 = 0;
        } else {
            map215 = null;
        }
        
                
        loc235 = rc.getLocation().translate(-1, -3);
        if (rc.onTheMap(loc235)) {
            map235 = rc.senseMapInfo(loc235);
            if(map235.isWall()) {
                passability235 = 9999;
                localWall7 |= (1 << 5);
            } else if(map235.isDirt()) passability235 = 1;
            else passability235 = 0;
        } else {
            map235 = null;
        }
        
                
        loc224 = rc.getLocation().translate(-3, -2);
        if (rc.onTheMap(loc224)) {
            map224 = rc.senseMapInfo(loc224);
            if(map224.isWall()) {
                passability224 = 9999;
                localWall6 |= (1 << 7);
            } else if(map224.isDirt()) passability224 = 1;
            else passability224 = 0;
        } else {
            map224 = null;
        }
        
                
        loc234 = rc.getLocation().translate(-2, -3);
        if (rc.onTheMap(loc234)) {
            map234 = rc.senseMapInfo(loc234);
            if(map234.isWall()) {
                passability234 = 9999;
                localWall7 |= (1 << 6);
            } else if(map234.isDirt()) passability234 = 1;
            else passability234 = 0;
        } else {
            map234 = null;
        }
        
                
        loc205 = rc.getLocation().translate(-4, 0);
        if (rc.onTheMap(loc205)) {
            map205 = rc.senseMapInfo(loc205);
            if(map205.isWall()) {
                passability205 = 9999;
                localWall4 |= (1 << 8);
            } else if(map205.isDirt()) passability205 = 1;
            else passability205 = 0;
        } else {
            map205 = null;
        }
        
                
        loc245 = rc.getLocation().translate(0, -4);
        if (rc.onTheMap(loc245)) {
            map245 = rc.senseMapInfo(loc245);
            if(map245.isWall()) {
                passability245 = 9999;
                localWall8 |= (1 << 4);
            } else if(map245.isDirt()) passability245 = 1;
            else passability245 = 0;
        } else {
            map245 = null;
        }
        
                
        loc214 = rc.getLocation().translate(-4, -1);
        if (rc.onTheMap(loc214)) {
            map214 = rc.senseMapInfo(loc214);
            if(map214.isWall()) {
                passability214 = 9999;
                localWall5 |= (1 << 8);
            } else if(map214.isDirt()) passability214 = 1;
            else passability214 = 0;
        } else {
            map214 = null;
        }
        
                
        loc244 = rc.getLocation().translate(-1, -4);
        if (rc.onTheMap(loc244)) {
            map244 = rc.senseMapInfo(loc244);
            if(map244.isWall()) {
                passability244 = 9999;
                localWall8 |= (1 << 5);
            } else if(map244.isDirt()) passability244 = 1;
            else passability244 = 0;
        } else {
            map244 = null;
        }
        
                
        loc233 = rc.getLocation().translate(-3, -3);
        if (rc.onTheMap(loc233)) {
            map233 = rc.senseMapInfo(loc233);
            if(map233.isWall()) {
                passability233 = 9999;
                localWall7 |= (1 << 7);
            } else if(map233.isDirt()) passability233 = 1;
            else passability233 = 0;
        } else {
            map233 = null;
        }
        
                
        loc223 = rc.getLocation().translate(-4, -2);
        if (rc.onTheMap(loc223)) {
            map223 = rc.senseMapInfo(loc223);
            if(map223.isWall()) {
                passability223 = 9999;
                localWall6 |= (1 << 8);
            } else if(map223.isDirt()) passability223 = 1;
            else passability223 = 0;
        } else {
            map223 = null;
        }
        
                
        loc243 = rc.getLocation().translate(-2, -4);
        if (rc.onTheMap(loc243)) {
            map243 = rc.senseMapInfo(loc243);
            if(map243.isWall()) {
                passability243 = 9999;
                localWall8 |= (1 << 6);
            } else if(map243.isDirt()) passability243 = 1;
            else passability243 = 0;
        } else {
            map243 = null;
        }
        
                break;
            
                case Direction.WEST:
                localSeen0 = 0b000000000;
                localSeen1 = 0b000000010;
                localSeen2 = 0b000000111;
                localSeen3 = 0b000001111;
                localSeen4 = 0b000001111;
                localSeen5 = 0b000001111;
                localSeen6 = 0b000000111;
                localSeen7 = 0b000000010;
                localSeen8 = 0b000000000;
                
        loc208 = rc.getLocation().translate(-1, 0);
        if (rc.onTheMap(loc208)) {
            map208 = rc.senseMapInfo(loc208);
            if(map208.isWall()) {
                passability208 = 9999;
                localWall4 |= (1 << 5);
            } else if(map208.isDirt()) passability208 = 1;
            else passability208 = 0;
        } else {
            map208 = null;
        }
        
                
        loc199 = rc.getLocation().translate(-1, 1);
        if (rc.onTheMap(loc199)) {
            map199 = rc.senseMapInfo(loc199);
            if(map199.isWall()) {
                passability199 = 9999;
                localWall3 |= (1 << 5);
            } else if(map199.isDirt()) passability199 = 1;
            else passability199 = 0;
        } else {
            map199 = null;
        }
        
                
        loc217 = rc.getLocation().translate(-1, -1);
        if (rc.onTheMap(loc217)) {
            map217 = rc.senseMapInfo(loc217);
            if(map217.isWall()) {
                passability217 = 9999;
                localWall5 |= (1 << 5);
            } else if(map217.isDirt()) passability217 = 1;
            else passability217 = 0;
        } else {
            map217 = null;
        }
        
                
        loc207 = rc.getLocation().translate(-2, 0);
        if (rc.onTheMap(loc207)) {
            map207 = rc.senseMapInfo(loc207);
            if(map207.isWall()) {
                passability207 = 9999;
                localWall4 |= (1 << 6);
            } else if(map207.isDirt()) passability207 = 1;
            else passability207 = 0;
        } else {
            map207 = null;
        }
        
                
        loc198 = rc.getLocation().translate(-2, 1);
        if (rc.onTheMap(loc198)) {
            map198 = rc.senseMapInfo(loc198);
            if(map198.isWall()) {
                passability198 = 9999;
                localWall3 |= (1 << 6);
            } else if(map198.isDirt()) passability198 = 1;
            else passability198 = 0;
        } else {
            map198 = null;
        }
        
                
        loc216 = rc.getLocation().translate(-2, -1);
        if (rc.onTheMap(loc216)) {
            map216 = rc.senseMapInfo(loc216);
            if(map216.isWall()) {
                passability216 = 9999;
                localWall5 |= (1 << 6);
            } else if(map216.isDirt()) passability216 = 1;
            else passability216 = 0;
        } else {
            map216 = null;
        }
        
                
        loc189 = rc.getLocation().translate(-2, 2);
        if (rc.onTheMap(loc189)) {
            map189 = rc.senseMapInfo(loc189);
            if(map189.isWall()) {
                passability189 = 9999;
                localWall2 |= (1 << 6);
            } else if(map189.isDirt()) passability189 = 1;
            else passability189 = 0;
        } else {
            map189 = null;
        }
        
                
        loc225 = rc.getLocation().translate(-2, -2);
        if (rc.onTheMap(loc225)) {
            map225 = rc.senseMapInfo(loc225);
            if(map225.isWall()) {
                passability225 = 9999;
                localWall6 |= (1 << 6);
            } else if(map225.isDirt()) passability225 = 1;
            else passability225 = 0;
        } else {
            map225 = null;
        }
        
                
        loc206 = rc.getLocation().translate(-3, 0);
        if (rc.onTheMap(loc206)) {
            map206 = rc.senseMapInfo(loc206);
            if(map206.isWall()) {
                passability206 = 9999;
                localWall4 |= (1 << 7);
            } else if(map206.isDirt()) passability206 = 1;
            else passability206 = 0;
        } else {
            map206 = null;
        }
        
                
        loc197 = rc.getLocation().translate(-3, 1);
        if (rc.onTheMap(loc197)) {
            map197 = rc.senseMapInfo(loc197);
            if(map197.isWall()) {
                passability197 = 9999;
                localWall3 |= (1 << 7);
            } else if(map197.isDirt()) passability197 = 1;
            else passability197 = 0;
        } else {
            map197 = null;
        }
        
                
        loc215 = rc.getLocation().translate(-3, -1);
        if (rc.onTheMap(loc215)) {
            map215 = rc.senseMapInfo(loc215);
            if(map215.isWall()) {
                passability215 = 9999;
                localWall5 |= (1 << 7);
            } else if(map215.isDirt()) passability215 = 1;
            else passability215 = 0;
        } else {
            map215 = null;
        }
        
                
        loc188 = rc.getLocation().translate(-3, 2);
        if (rc.onTheMap(loc188)) {
            map188 = rc.senseMapInfo(loc188);
            if(map188.isWall()) {
                passability188 = 9999;
                localWall2 |= (1 << 7);
            } else if(map188.isDirt()) passability188 = 1;
            else passability188 = 0;
        } else {
            map188 = null;
        }
        
                
        loc224 = rc.getLocation().translate(-3, -2);
        if (rc.onTheMap(loc224)) {
            map224 = rc.senseMapInfo(loc224);
            if(map224.isWall()) {
                passability224 = 9999;
                localWall6 |= (1 << 7);
            } else if(map224.isDirt()) passability224 = 1;
            else passability224 = 0;
        } else {
            map224 = null;
        }
        
                
        loc205 = rc.getLocation().translate(-4, 0);
        if (rc.onTheMap(loc205)) {
            map205 = rc.senseMapInfo(loc205);
            if(map205.isWall()) {
                passability205 = 9999;
                localWall4 |= (1 << 8);
            } else if(map205.isDirt()) passability205 = 1;
            else passability205 = 0;
        } else {
            map205 = null;
        }
        
                
        loc196 = rc.getLocation().translate(-4, 1);
        if (rc.onTheMap(loc196)) {
            map196 = rc.senseMapInfo(loc196);
            if(map196.isWall()) {
                passability196 = 9999;
                localWall3 |= (1 << 8);
            } else if(map196.isDirt()) passability196 = 1;
            else passability196 = 0;
        } else {
            map196 = null;
        }
        
                
        loc214 = rc.getLocation().translate(-4, -1);
        if (rc.onTheMap(loc214)) {
            map214 = rc.senseMapInfo(loc214);
            if(map214.isWall()) {
                passability214 = 9999;
                localWall5 |= (1 << 8);
            } else if(map214.isDirt()) passability214 = 1;
            else passability214 = 0;
        } else {
            map214 = null;
        }
        
                
        loc179 = rc.getLocation().translate(-3, 3);
        if (rc.onTheMap(loc179)) {
            map179 = rc.senseMapInfo(loc179);
            if(map179.isWall()) {
                passability179 = 9999;
                localWall1 |= (1 << 7);
            } else if(map179.isDirt()) passability179 = 1;
            else passability179 = 0;
        } else {
            map179 = null;
        }
        
                
        loc233 = rc.getLocation().translate(-3, -3);
        if (rc.onTheMap(loc233)) {
            map233 = rc.senseMapInfo(loc233);
            if(map233.isWall()) {
                passability233 = 9999;
                localWall7 |= (1 << 7);
            } else if(map233.isDirt()) passability233 = 1;
            else passability233 = 0;
        } else {
            map233 = null;
        }
        
                
        loc187 = rc.getLocation().translate(-4, 2);
        if (rc.onTheMap(loc187)) {
            map187 = rc.senseMapInfo(loc187);
            if(map187.isWall()) {
                passability187 = 9999;
                localWall2 |= (1 << 8);
            } else if(map187.isDirt()) passability187 = 1;
            else passability187 = 0;
        } else {
            map187 = null;
        }
        
                
        loc223 = rc.getLocation().translate(-4, -2);
        if (rc.onTheMap(loc223)) {
            map223 = rc.senseMapInfo(loc223);
            if(map223.isWall()) {
                passability223 = 9999;
                localWall6 |= (1 << 8);
            } else if(map223.isDirt()) passability223 = 1;
            else passability223 = 0;
        } else {
            map223 = null;
        }
        
                break;
            
                case Direction.NORTHWEST:
                localSeen0 = 0b000011100;
                localSeen1 = 0b000011110;
                localSeen2 = 0b000011111;
                localSeen3 = 0b000011111;
                localSeen4 = 0b000001111;
                localSeen5 = 0b000000000;
                localSeen6 = 0b000000000;
                localSeen7 = 0b000000000;
                localSeen8 = 0b000000000;
                
        loc200 = rc.getLocation().translate(0, 1);
        if (rc.onTheMap(loc200)) {
            map200 = rc.senseMapInfo(loc200);
            if(map200.isWall()) {
                passability200 = 9999;
                localWall3 |= (1 << 4);
            } else if(map200.isDirt()) passability200 = 1;
            else passability200 = 0;
        } else {
            map200 = null;
        }
        
                
        loc208 = rc.getLocation().translate(-1, 0);
        if (rc.onTheMap(loc208)) {
            map208 = rc.senseMapInfo(loc208);
            if(map208.isWall()) {
                passability208 = 9999;
                localWall4 |= (1 << 5);
            } else if(map208.isDirt()) passability208 = 1;
            else passability208 = 0;
        } else {
            map208 = null;
        }
        
                
        loc199 = rc.getLocation().translate(-1, 1);
        if (rc.onTheMap(loc199)) {
            map199 = rc.senseMapInfo(loc199);
            if(map199.isWall()) {
                passability199 = 9999;
                localWall3 |= (1 << 5);
            } else if(map199.isDirt()) passability199 = 1;
            else passability199 = 0;
        } else {
            map199 = null;
        }
        
                
        loc191 = rc.getLocation().translate(0, 2);
        if (rc.onTheMap(loc191)) {
            map191 = rc.senseMapInfo(loc191);
            if(map191.isWall()) {
                passability191 = 9999;
                localWall2 |= (1 << 4);
            } else if(map191.isDirt()) passability191 = 1;
            else passability191 = 0;
        } else {
            map191 = null;
        }
        
                
        loc207 = rc.getLocation().translate(-2, 0);
        if (rc.onTheMap(loc207)) {
            map207 = rc.senseMapInfo(loc207);
            if(map207.isWall()) {
                passability207 = 9999;
                localWall4 |= (1 << 6);
            } else if(map207.isDirt()) passability207 = 1;
            else passability207 = 0;
        } else {
            map207 = null;
        }
        
                
        loc190 = rc.getLocation().translate(-1, 2);
        if (rc.onTheMap(loc190)) {
            map190 = rc.senseMapInfo(loc190);
            if(map190.isWall()) {
                passability190 = 9999;
                localWall2 |= (1 << 5);
            } else if(map190.isDirt()) passability190 = 1;
            else passability190 = 0;
        } else {
            map190 = null;
        }
        
                
        loc198 = rc.getLocation().translate(-2, 1);
        if (rc.onTheMap(loc198)) {
            map198 = rc.senseMapInfo(loc198);
            if(map198.isWall()) {
                passability198 = 9999;
                localWall3 |= (1 << 6);
            } else if(map198.isDirt()) passability198 = 1;
            else passability198 = 0;
        } else {
            map198 = null;
        }
        
                
        loc189 = rc.getLocation().translate(-2, 2);
        if (rc.onTheMap(loc189)) {
            map189 = rc.senseMapInfo(loc189);
            if(map189.isWall()) {
                passability189 = 9999;
                localWall2 |= (1 << 6);
            } else if(map189.isDirt()) passability189 = 1;
            else passability189 = 0;
        } else {
            map189 = null;
        }
        
                
        loc182 = rc.getLocation().translate(0, 3);
        if (rc.onTheMap(loc182)) {
            map182 = rc.senseMapInfo(loc182);
            if(map182.isWall()) {
                passability182 = 9999;
                localWall1 |= (1 << 4);
            } else if(map182.isDirt()) passability182 = 1;
            else passability182 = 0;
        } else {
            map182 = null;
        }
        
                
        loc206 = rc.getLocation().translate(-3, 0);
        if (rc.onTheMap(loc206)) {
            map206 = rc.senseMapInfo(loc206);
            if(map206.isWall()) {
                passability206 = 9999;
                localWall4 |= (1 << 7);
            } else if(map206.isDirt()) passability206 = 1;
            else passability206 = 0;
        } else {
            map206 = null;
        }
        
                
        loc181 = rc.getLocation().translate(-1, 3);
        if (rc.onTheMap(loc181)) {
            map181 = rc.senseMapInfo(loc181);
            if(map181.isWall()) {
                passability181 = 9999;
                localWall1 |= (1 << 5);
            } else if(map181.isDirt()) passability181 = 1;
            else passability181 = 0;
        } else {
            map181 = null;
        }
        
                
        loc197 = rc.getLocation().translate(-3, 1);
        if (rc.onTheMap(loc197)) {
            map197 = rc.senseMapInfo(loc197);
            if(map197.isWall()) {
                passability197 = 9999;
                localWall3 |= (1 << 7);
            } else if(map197.isDirt()) passability197 = 1;
            else passability197 = 0;
        } else {
            map197 = null;
        }
        
                
        loc180 = rc.getLocation().translate(-2, 3);
        if (rc.onTheMap(loc180)) {
            map180 = rc.senseMapInfo(loc180);
            if(map180.isWall()) {
                passability180 = 9999;
                localWall1 |= (1 << 6);
            } else if(map180.isDirt()) passability180 = 1;
            else passability180 = 0;
        } else {
            map180 = null;
        }
        
                
        loc188 = rc.getLocation().translate(-3, 2);
        if (rc.onTheMap(loc188)) {
            map188 = rc.senseMapInfo(loc188);
            if(map188.isWall()) {
                passability188 = 9999;
                localWall2 |= (1 << 7);
            } else if(map188.isDirt()) passability188 = 1;
            else passability188 = 0;
        } else {
            map188 = null;
        }
        
                
        loc173 = rc.getLocation().translate(0, 4);
        if (rc.onTheMap(loc173)) {
            map173 = rc.senseMapInfo(loc173);
            if(map173.isWall()) {
                passability173 = 9999;
                localWall0 |= (1 << 4);
            } else if(map173.isDirt()) passability173 = 1;
            else passability173 = 0;
        } else {
            map173 = null;
        }
        
                
        loc205 = rc.getLocation().translate(-4, 0);
        if (rc.onTheMap(loc205)) {
            map205 = rc.senseMapInfo(loc205);
            if(map205.isWall()) {
                passability205 = 9999;
                localWall4 |= (1 << 8);
            } else if(map205.isDirt()) passability205 = 1;
            else passability205 = 0;
        } else {
            map205 = null;
        }
        
                
        loc172 = rc.getLocation().translate(-1, 4);
        if (rc.onTheMap(loc172)) {
            map172 = rc.senseMapInfo(loc172);
            if(map172.isWall()) {
                passability172 = 9999;
                localWall0 |= (1 << 5);
            } else if(map172.isDirt()) passability172 = 1;
            else passability172 = 0;
        } else {
            map172 = null;
        }
        
                
        loc196 = rc.getLocation().translate(-4, 1);
        if (rc.onTheMap(loc196)) {
            map196 = rc.senseMapInfo(loc196);
            if(map196.isWall()) {
                passability196 = 9999;
                localWall3 |= (1 << 8);
            } else if(map196.isDirt()) passability196 = 1;
            else passability196 = 0;
        } else {
            map196 = null;
        }
        
                
        loc179 = rc.getLocation().translate(-3, 3);
        if (rc.onTheMap(loc179)) {
            map179 = rc.senseMapInfo(loc179);
            if(map179.isWall()) {
                passability179 = 9999;
                localWall1 |= (1 << 7);
            } else if(map179.isDirt()) passability179 = 1;
            else passability179 = 0;
        } else {
            map179 = null;
        }
        
                
        loc171 = rc.getLocation().translate(-2, 4);
        if (rc.onTheMap(loc171)) {
            map171 = rc.senseMapInfo(loc171);
            if(map171.isWall()) {
                passability171 = 9999;
                localWall0 |= (1 << 6);
            } else if(map171.isDirt()) passability171 = 1;
            else passability171 = 0;
        } else {
            map171 = null;
        }
        
                
        loc187 = rc.getLocation().translate(-4, 2);
        if (rc.onTheMap(loc187)) {
            map187 = rc.senseMapInfo(loc187);
            if(map187.isWall()) {
                passability187 = 9999;
                localWall2 |= (1 << 8);
            } else if(map187.isDirt()) passability187 = 1;
            else passability187 = 0;
        } else {
            map187 = null;
        }
        
                break;
            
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

        /*int dx = target.x - loc209.x;
        int dy = target.y - loc209.y;

        switch(dx) {
            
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
                    
                }
            
        }
        return rc.getLocation().directionTo(target);*/
    }

}