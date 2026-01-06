package current;
import battlecode.common.*;

public class PapaPathing extends BaseRobot {

    
    

    public static MapLocation currentTarget;

    public static boolean useHeuristicTurnDirection = true;
    public static int bestBugDist = 100000000;
    public static boolean clockwise = false;
    public static MapLocation myloc;
    public static boolean shouldBug = false;
    public static boolean doneSimulating = false;

    
    public static int pathLength = 0;
    public static MapLocation bugPath0 = null;
    public static MapLocation bugPath1 = null;
    public static MapLocation bugPath2 = null;
    public static MapLocation bugPath3 = null;
    public static MapLocation bugPath4 = null;
    public static MapLocation bugPath5 = null;
    public static MapLocation bugPath6 = null;
    public static MapLocation bugPath7 = null;
    public static MapLocation bugPath8 = null;
    public static MapLocation bugPath9 = null;
    public static MapLocation bugPath10 = null;
    public static MapLocation bugPath11 = null;
    public static MapLocation bugPath12 = null;
    public static MapLocation bugPath13 = null;
    public static MapLocation bugPath14 = null;
    public static MapLocation bugPath15 = null;
    public static MapLocation bugPath16 = null;
    public static MapLocation bugPath17 = null;
    public static MapLocation bugPath18 = null;
    public static MapLocation bugPath19 = null;
    public static MapLocation bugPath20 = null;
    public static MapLocation bugPath21 = null;
    public static MapLocation bugPath22 = null;
    public static MapLocation bugPath23 = null;
    public static MapLocation bugPath24 = null;
    public static MapLocation bugPath25 = null;
    public static MapLocation bugPath26 = null;
    public static MapLocation bugPath27 = null;
    public static MapLocation bugPath28 = null;
    public static MapLocation bugPath29 = null;
    public static MapLocation bugPath30 = null;
    public static MapLocation bugPath31 = null;
    public static MapLocation bugPath32 = null;
    public static MapLocation bugPath33 = null;
    public static MapLocation bugPath34 = null;
    public static MapLocation bugPath35 = null;
    public static MapLocation bugPath36 = null;
    public static MapLocation bugPath37 = null;
    public static MapLocation bugPath38 = null;
    public static MapLocation bugPath39 = null;
    public static MapLocation bugPath40 = null;
    public static MapLocation bugPath41 = null;
    public static MapLocation bugPath42 = null;
    public static MapLocation bugPath43 = null;
    public static MapLocation bugPath44 = null;
    public static MapLocation bugPath45 = null;
    public static MapLocation bugPath46 = null;
    public static MapLocation bugPath47 = null;
    public static MapLocation bugPath48 = null;
    public static MapLocation bugPath49 = null;
    public static MapLocation bugPath50 = null;
    public static MapLocation bugPath51 = null;
    public static MapLocation bugPath52 = null;
    public static MapLocation bugPath53 = null;
    public static MapLocation bugPath54 = null;
    public static MapLocation bugPath55 = null;
    public static MapLocation bugPath56 = null;
    public static MapLocation bugPath57 = null;
    public static MapLocation bugPath58 = null;
    public static MapLocation bugPath59 = null;
    public static MapLocation bugPath60 = null;
    public static MapLocation bugPath61 = null;
    public static MapLocation bugPath62 = null;
    public static MapLocation bugPath63 = null;
    public static MapLocation bugPath64 = null;
    public static MapLocation bugPath65 = null;
    public static MapLocation bugPath66 = null;
    public static MapLocation bugPath67 = null;
    public static MapLocation bugPath68 = null;
    public static MapLocation bugPath69 = null;
    public static MapLocation bugPath70 = null;
    public static MapLocation bugPath71 = null;
    public static MapLocation bugPath72 = null;
    public static MapLocation bugPath73 = null;
    public static MapLocation bugPath74 = null;
    public static MapLocation bugPath75 = null;
    public static MapLocation bugPath76 = null;
    public static MapLocation bugPath77 = null;
    public static MapLocation bugPath78 = null;
    public static MapLocation bugPath79 = null;
    public static MapLocation bugPath80 = null;
    public static MapLocation bugPath81 = null;
    public static MapLocation bugPath82 = null;
    public static MapLocation bugPath83 = null;
    public static MapLocation bugPath84 = null;
    public static MapLocation bugPath85 = null;
    public static MapLocation bugPath86 = null;
    public static MapLocation bugPath87 = null;
    public static MapLocation bugPath88 = null;
    public static MapLocation bugPath89 = null;
    public static MapLocation bugPath90 = null;
    public static MapLocation bugPath91 = null;
    public static MapLocation bugPath92 = null;
    public static MapLocation bugPath93 = null;
    public static MapLocation bugPath94 = null;
    public static MapLocation bugPath95 = null;
    public static MapLocation bugPath96 = null;
    public static MapLocation bugPath97 = null;
    public static MapLocation bugPath98 = null;
    public static MapLocation bugPath99 = null;
    public static MapLocation bugPath100 = null;
    public static MapLocation bugPath101 = null;
    public static MapLocation bugPath102 = null;
    public static MapLocation bugPath103 = null;
    public static MapLocation bugPath104 = null;
    public static MapLocation bugPath105 = null;
    public static MapLocation bugPath106 = null;
    public static MapLocation bugPath107 = null;
    public static MapLocation bugPath108 = null;
    public static MapLocation bugPath109 = null;
    public static MapLocation bugPath110 = null;
    public static MapLocation bugPath111 = null;
    public static MapLocation bugPath112 = null;
    public static MapLocation bugPath113 = null;
    public static MapLocation bugPath114 = null;
    public static MapLocation bugPath115 = null;
    public static MapLocation bugPath116 = null;
    public static MapLocation bugPath117 = null;
    public static MapLocation bugPath118 = null;
    public static MapLocation bugPath119 = null;
    public static MapLocation bugPath120 = null;
    public static MapLocation bugPath121 = null;
    public static MapLocation bugPath122 = null;
    public static MapLocation bugPath123 = null;
    public static MapLocation bugPath124 = null;
    public static MapLocation bugPath125 = null;
    public static MapLocation bugPath126 = null;
    public static MapLocation bugPath127 = null;
    public static MapLocation bugPath128 = null;
    public static MapLocation bugPath129 = null;
    public static MapLocation bugPath130 = null;
    public static MapLocation bugPath131 = null;
    public static MapLocation bugPath132 = null;
    public static MapLocation bugPath133 = null;
    public static MapLocation bugPath134 = null;
    public static MapLocation bugPath135 = null;
    public static MapLocation bugPath136 = null;
    public static MapLocation bugPath137 = null;
    public static MapLocation bugPath138 = null;
    public static MapLocation bugPath139 = null;
    public static MapLocation bugPath140 = null;
    public static MapLocation bugPath141 = null;
    public static MapLocation bugPath142 = null;
    public static MapLocation bugPath143 = null;
    public static MapLocation bugPath144 = null;
    public static MapLocation bugPath145 = null;
    public static MapLocation bugPath146 = null;
    public static MapLocation bugPath147 = null;
    public static MapLocation bugPath148 = null;
    public static MapLocation bugPath149 = null;
    public static MapLocation bugPath150 = null;
    public static MapLocation bugPath151 = null;
    public static MapLocation bugPath152 = null;
    public static MapLocation bugPath153 = null;
    public static MapLocation bugPath154 = null;
    public static MapLocation bugPath155 = null;
    public static MapLocation bugPath156 = null;
    public static MapLocation bugPath157 = null;
    public static MapLocation bugPath158 = null;
    public static MapLocation bugPath159 = null;
    public static MapLocation bugPath160 = null;
    public static MapLocation bugPath161 = null;
    public static MapLocation bugPath162 = null;
    public static MapLocation bugPath163 = null;
    public static MapLocation bugPath164 = null;
    public static MapLocation bugPath165 = null;
    public static MapLocation bugPath166 = null;
    public static MapLocation bugPath167 = null;
    public static MapLocation bugPath168 = null;
    public static MapLocation bugPath169 = null;
    public static MapLocation bugPath170 = null;
    public static MapLocation bugPath171 = null;
    public static MapLocation bugPath172 = null;
    public static MapLocation bugPath173 = null;
    public static MapLocation bugPath174 = null;
    public static MapLocation bugPath175 = null;
    public static MapLocation bugPath176 = null;
    public static MapLocation bugPath177 = null;
    public static MapLocation bugPath178 = null;
    public static MapLocation bugPath179 = null;
    public static MapLocation bugPath180 = null;
    public static MapLocation bugPath181 = null;
    public static MapLocation bugPath182 = null;
    public static MapLocation bugPath183 = null;
    public static MapLocation bugPath184 = null;
    public static MapLocation bugPath185 = null;
    public static MapLocation bugPath186 = null;
    public static MapLocation bugPath187 = null;
    public static MapLocation bugPath188 = null;
    public static MapLocation bugPath189 = null;
    public static MapLocation bugPath190 = null;
    public static MapLocation bugPath191 = null;
    public static MapLocation bugPath192 = null;
    public static MapLocation bugPath193 = null;
    public static MapLocation bugPath194 = null;
    public static MapLocation bugPath195 = null;
    public static MapLocation bugPath196 = null;
    public static MapLocation bugPath197 = null;
    public static MapLocation bugPath198 = null;
    public static MapLocation bugPath199 = null;
    public static MapLocation bugPath200 = null;
    public static MapLocation bugPath201 = null;
    public static MapLocation bugPath202 = null;
    public static MapLocation bugPath203 = null;
    public static MapLocation bugPath204 = null;
    public static MapLocation bugPath205 = null;
    public static MapLocation bugPath206 = null;
    public static MapLocation bugPath207 = null;
    public static MapLocation bugPath208 = null;
    public static MapLocation bugPath209 = null;
    public static MapLocation bugPath210 = null;
    public static MapLocation bugPath211 = null;
    public static MapLocation bugPath212 = null;
    public static MapLocation bugPath213 = null;
    public static MapLocation bugPath214 = null;
    public static MapLocation bugPath215 = null;
    public static MapLocation bugPath216 = null;
    public static MapLocation bugPath217 = null;
    public static MapLocation bugPath218 = null;
    public static MapLocation bugPath219 = null;
    public static MapLocation bugPath220 = null;
    public static MapLocation bugPath221 = null;
    public static MapLocation bugPath222 = null;
    public static MapLocation bugPath223 = null;
    public static MapLocation bugPath224 = null;
    public static MapLocation bugPath225 = null;
    public static MapLocation bugPath226 = null;
    public static MapLocation bugPath227 = null;
    public static MapLocation bugPath228 = null;
    public static MapLocation bugPath229 = null;
    public static MapLocation bugPath230 = null;
    public static MapLocation bugPath231 = null;
    public static MapLocation bugPath232 = null;
    public static MapLocation bugPath233 = null;
    public static MapLocation bugPath234 = null;
    public static MapLocation bugPath235 = null;
    public static MapLocation bugPath236 = null;
    public static MapLocation bugPath237 = null;
    public static MapLocation bugPath238 = null;
    public static MapLocation bugPath239 = null;
    public static MapLocation bugPath240 = null;
    public static MapLocation bugPath241 = null;
    public static MapLocation bugPath242 = null;
    public static MapLocation bugPath243 = null;
    public static MapLocation bugPath244 = null;
    public static MapLocation bugPath245 = null;
    public static MapLocation bugPath246 = null;
    public static MapLocation bugPath247 = null;
    public static MapLocation bugPath248 = null;
    public static MapLocation bugPath249 = null;
    public static MapLocation bugPath250 = null;
    public static MapLocation bugPath251 = null;
    public static MapLocation bugPath252 = null;
    public static MapLocation bugPath253 = null;
    public static MapLocation bugPath254 = null;
    public static MapLocation bugPath255 = null;
    public static MapLocation bugPath256 = null;
    public static MapLocation bugPath257 = null;
    public static MapLocation bugPath258 = null;
    public static MapLocation bugPath259 = null;
    public static MapLocation bugPath260 = null;
    public static MapLocation bugPath261 = null;
    public static MapLocation bugPath262 = null;
    public static MapLocation bugPath263 = null;
    public static MapLocation bugPath264 = null;
    public static MapLocation bugPath265 = null;
    public static MapLocation bugPath266 = null;
    public static MapLocation bugPath267 = null;
    public static MapLocation bugPath268 = null;
    public static MapLocation bugPath269 = null;
    public static MapLocation bugPath270 = null;
    public static MapLocation bugPath271 = null;
    public static MapLocation bugPath272 = null;
    public static MapLocation bugPath273 = null;
    public static MapLocation bugPath274 = null;
    public static MapLocation bugPath275 = null;
    public static MapLocation bugPath276 = null;
    public static MapLocation bugPath277 = null;
    public static MapLocation bugPath278 = null;
    public static MapLocation bugPath279 = null;
    public static MapLocation bugPath280 = null;
    public static MapLocation bugPath281 = null;
    public static MapLocation bugPath282 = null;
    public static MapLocation bugPath283 = null;
    public static MapLocation bugPath284 = null;
    public static MapLocation bugPath285 = null;
    public static MapLocation bugPath286 = null;
    public static MapLocation bugPath287 = null;
    public static MapLocation bugPath288 = null;
    public static MapLocation bugPath289 = null;
    public static MapLocation bugPath290 = null;
    public static MapLocation bugPath291 = null;
    public static MapLocation bugPath292 = null;
    public static MapLocation bugPath293 = null;
    public static MapLocation bugPath294 = null;
    public static MapLocation bugPath295 = null;
    public static MapLocation bugPath296 = null;
    public static MapLocation bugPath297 = null;
    public static MapLocation bugPath298 = null;
    public static MapLocation bugPath299 = null;
    public static MapLocation bugPath300 = null;
    public static MapLocation bugPath301 = null;
    public static MapLocation bugPath302 = null;
    public static MapLocation bugPath303 = null;
    public static MapLocation bugPath304 = null;
    public static MapLocation bugPath305 = null;
    public static MapLocation bugPath306 = null;
    public static MapLocation bugPath307 = null;
    public static MapLocation bugPath308 = null;
    public static MapLocation bugPath309 = null;
    public static MapLocation bugPath310 = null;
    public static MapLocation bugPath311 = null;
    public static MapLocation bugPath312 = null;
    public static MapLocation bugPath313 = null;
    public static MapLocation bugPath314 = null;
    public static MapLocation bugPath315 = null;
    public static MapLocation bugPath316 = null;
    public static MapLocation bugPath317 = null;
    public static MapLocation bugPath318 = null;
    public static MapLocation bugPath319 = null;
    public static MapLocation bugPath320 = null;
    public static MapLocation bugPath321 = null;
    public static MapLocation bugPath322 = null;
    public static MapLocation bugPath323 = null;
    public static MapLocation bugPath324 = null;
    public static MapLocation bugPath325 = null;
    public static MapLocation bugPath326 = null;
    public static MapLocation bugPath327 = null;
    public static MapLocation bugPath328 = null;
    public static MapLocation bugPath329 = null;
    public static MapLocation bugPath330 = null;
    public static MapLocation bugPath331 = null;
    public static MapLocation bugPath332 = null;
    public static MapLocation bugPath333 = null;
    public static MapLocation bugPath334 = null;
    public static MapLocation bugPath335 = null;
    public static MapLocation bugPath336 = null;
    public static MapLocation bugPath337 = null;
    public static MapLocation bugPath338 = null;
    public static MapLocation bugPath339 = null;
    public static MapLocation bugPath340 = null;
    public static MapLocation bugPath341 = null;
    public static MapLocation bugPath342 = null;
    public static MapLocation bugPath343 = null;
    public static MapLocation bugPath344 = null;
    public static MapLocation bugPath345 = null;
    public static MapLocation bugPath346 = null;
    public static MapLocation bugPath347 = null;
    public static MapLocation bugPath348 = null;
    public static MapLocation bugPath349 = null;
    public static MapLocation bugPath350 = null;
    public static MapLocation bugPath351 = null;
    public static MapLocation bugPath352 = null;
    public static MapLocation bugPath353 = null;
    public static MapLocation bugPath354 = null;
    public static MapLocation bugPath355 = null;
    public static MapLocation bugPath356 = null;
    public static MapLocation bugPath357 = null;
    public static MapLocation bugPath358 = null;
    public static MapLocation bugPath359 = null;
    public static MapLocation bugPath360 = null;
    public static MapLocation bugPath361 = null;
    public static MapLocation bugPath362 = null;
    public static MapLocation bugPath363 = null;
    public static MapLocation bugPath364 = null;
    public static MapLocation bugPath365 = null;
    public static MapLocation bugPath366 = null;
    public static MapLocation bugPath367 = null;
    public static MapLocation bugPath368 = null;
    public static MapLocation bugPath369 = null;
    public static MapLocation bugPath370 = null;
    public static MapLocation bugPath371 = null;
    public static MapLocation bugPath372 = null;
    public static MapLocation bugPath373 = null;
    public static MapLocation bugPath374 = null;
    public static MapLocation bugPath375 = null;
    public static MapLocation bugPath376 = null;
    public static MapLocation bugPath377 = null;
    public static MapLocation bugPath378 = null;
    public static MapLocation bugPath379 = null;
    public static MapLocation bugPath380 = null;
    public static MapLocation bugPath381 = null;
    public static MapLocation bugPath382 = null;
    public static MapLocation bugPath383 = null;
    public static MapLocation bugPath384 = null;
    public static MapLocation bugPath385 = null;
    public static MapLocation bugPath386 = null;
    public static MapLocation bugPath387 = null;
    public static MapLocation bugPath388 = null;
    public static MapLocation bugPath389 = null;
    public static MapLocation bugPath390 = null;
    public static MapLocation bugPath391 = null;
    public static MapLocation bugPath392 = null;
    public static MapLocation bugPath393 = null;
    public static MapLocation bugPath394 = null;
    public static MapLocation bugPath395 = null;
    public static MapLocation bugPath396 = null;
    public static MapLocation bugPath397 = null;
    public static MapLocation bugPath398 = null;
    public static MapLocation bugPath399 = null;
    public static MapLocation bugPath400 = null;
    public static MapLocation bugPath401 = null;
    public static MapLocation bugPath402 = null;
    public static MapLocation bugPath403 = null;
    public static MapLocation bugPath404 = null;
    public static MapLocation bugPath405 = null;
    public static MapLocation bugPath406 = null;
    public static MapLocation bugPath407 = null;
    public static MapLocation bugPath408 = null;
    public static MapLocation bugPath409 = null;
    public static MapLocation bugPath410 = null;
    public static MapLocation bugPath411 = null;
    public static MapLocation bugPath412 = null;
    public static MapLocation bugPath413 = null;
    public static MapLocation bugPath414 = null;
    public static MapLocation bugPath415 = null;
    public static MapLocation bugPath416 = null;
    public static MapLocation bugPath417 = null;
    public static MapLocation bugPath418 = null;
    public static MapLocation bugPath419 = null;
    public static MapLocation bugPath420 = null;
    public static MapLocation bugPath421 = null;
    public static MapLocation bugPath422 = null;
    public static MapLocation bugPath423 = null;
    public static MapLocation bugPath424 = null;
    public static MapLocation bugPath425 = null;
    public static MapLocation bugPath426 = null;
    public static MapLocation bugPath427 = null;
    public static MapLocation bugPath428 = null;
    public static MapLocation bugPath429 = null;
    public static MapLocation bugPath430 = null;
    public static MapLocation bugPath431 = null;
    public static MapLocation bugPath432 = null;
    public static MapLocation bugPath433 = null;
    public static MapLocation bugPath434 = null;
    public static MapLocation bugPath435 = null;
    public static MapLocation bugPath436 = null;
    public static MapLocation bugPath437 = null;
    public static MapLocation bugPath438 = null;
    public static MapLocation bugPath439 = null;
    public static MapLocation bugPath440 = null;
    public static MapLocation bugPath441 = null;
    public static MapLocation bugPath442 = null;
    public static MapLocation bugPath443 = null;
    public static MapLocation bugPath444 = null;
    public static MapLocation bugPath445 = null;
    public static MapLocation bugPath446 = null;
    public static MapLocation bugPath447 = null;
    public static MapLocation bugPath448 = null;
    public static MapLocation bugPath449 = null;
    public static MapLocation bugPath450 = null;
    public static MapLocation bugPath451 = null;
    public static MapLocation bugPath452 = null;
    public static MapLocation bugPath453 = null;
    public static MapLocation bugPath454 = null;
    public static MapLocation bugPath455 = null;
    public static MapLocation bugPath456 = null;
    public static MapLocation bugPath457 = null;
    public static MapLocation bugPath458 = null;
    public static MapLocation bugPath459 = null;
    public static MapLocation bugPath460 = null;
    public static MapLocation bugPath461 = null;
    public static MapLocation bugPath462 = null;
    public static MapLocation bugPath463 = null;
    public static MapLocation bugPath464 = null;
    public static MapLocation bugPath465 = null;
    public static MapLocation bugPath466 = null;
    public static MapLocation bugPath467 = null;
    public static MapLocation bugPath468 = null;
    public static MapLocation bugPath469 = null;
    public static MapLocation bugPath470 = null;
    public static MapLocation bugPath471 = null;
    public static MapLocation bugPath472 = null;
    public static MapLocation bugPath473 = null;
    public static MapLocation bugPath474 = null;
    public static MapLocation bugPath475 = null;
    public static MapLocation bugPath476 = null;
    public static MapLocation bugPath477 = null;
    public static MapLocation bugPath478 = null;
    public static MapLocation bugPath479 = null;
    public static MapLocation bugPath480 = null;
    public static MapLocation bugPath481 = null;
    public static MapLocation bugPath482 = null;
    public static MapLocation bugPath483 = null;
    public static MapLocation bugPath484 = null;
    public static MapLocation bugPath485 = null;
    public static MapLocation bugPath486 = null;
    public static MapLocation bugPath487 = null;
    public static MapLocation bugPath488 = null;
    public static MapLocation bugPath489 = null;
    public static MapLocation bugPath490 = null;
    public static MapLocation bugPath491 = null;
    public static MapLocation bugPath492 = null;
    public static MapLocation bugPath493 = null;
    public static MapLocation bugPath494 = null;
    public static MapLocation bugPath495 = null;
    public static MapLocation bugPath496 = null;
    public static MapLocation bugPath497 = null;
    public static MapLocation bugPath498 = null;
    public static MapLocation bugPath499 = null;
    

    
    public static MapLocation currentBugPosition = null;
    public static Direction currentBugDirection = null;
    

    public static void pathTo(MapLocation target) throws GameActionException {
        if (!rc.isMovementReady()) return;
        rc.setIndicatorDot(target, 200,0,0);
        // Exit early in simple cases
        myloc = rc.getLocation();
        if (myloc.equals(target)) return;
        if (myloc.isAdjacentTo(target)) {
            if (rc.canMove(myloc.directionTo(target))) {
                rc.move(myloc.directionTo(target));
            }
            return;
        }
        if(currentTarget == null || !target.equals(currentTarget)) {
            resetPathing(target);
        } else {
            setCurrentPosition();
        }
        
        rc.setIndicatorDot(currentBugPosition, 0, 255, 0);
        doneSimulating = currentBugPosition.equals(target);

        // We run greedy select first until we need bug
        bugLoop: {
            
            if (doneSimulating || currentBugPosition.equals(target)) break bugLoop;
            if (shouldBug) {
                bug();
                Debug.debugStr.append("Bug");
            } else {
                greedy();
                Debug.debugStr.append("Greedy");
            }
            appendCurrentPosition();
            
            if (doneSimulating || currentBugPosition.equals(target)) break bugLoop;
            if (shouldBug) {
                bug();
                Debug.debugStr.append("Bug");
            } else {
                greedy();
                Debug.debugStr.append("Greedy");
            }
            appendCurrentPosition();
            
            if (doneSimulating || currentBugPosition.equals(target)) break bugLoop;
            if (shouldBug) {
                bug();
                Debug.debugStr.append("Bug");
            } else {
                greedy();
                Debug.debugStr.append("Greedy");
            }
            appendCurrentPosition();
            
            if (doneSimulating || currentBugPosition.equals(target)) break bugLoop;
            if (shouldBug) {
                bug();
                Debug.debugStr.append("Bug");
            } else {
                greedy();
                Debug.debugStr.append("Greedy");
            }
            appendCurrentPosition();
            
            if (doneSimulating || currentBugPosition.equals(target)) break bugLoop;
            if (shouldBug) {
                bug();
                Debug.debugStr.append("Bug");
            } else {
                greedy();
                Debug.debugStr.append("Greedy");
            }
            appendCurrentPosition();
            
        }

        // Really just a shrek way, before we add the BFS code
        findNextBugPosition: {
            

            if(pathLength > 499 && bugPath499 != null && myloc.distanceSquaredTo(bugPath499) <= 2) {
                Direction dir = myloc.directionTo(bugPath499);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 498 && bugPath498 != null && myloc.distanceSquaredTo(bugPath498) <= 2) {
                Direction dir = myloc.directionTo(bugPath498);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 497 && bugPath497 != null && myloc.distanceSquaredTo(bugPath497) <= 2) {
                Direction dir = myloc.directionTo(bugPath497);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 496 && bugPath496 != null && myloc.distanceSquaredTo(bugPath496) <= 2) {
                Direction dir = myloc.directionTo(bugPath496);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 495 && bugPath495 != null && myloc.distanceSquaredTo(bugPath495) <= 2) {
                Direction dir = myloc.directionTo(bugPath495);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 494 && bugPath494 != null && myloc.distanceSquaredTo(bugPath494) <= 2) {
                Direction dir = myloc.directionTo(bugPath494);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 493 && bugPath493 != null && myloc.distanceSquaredTo(bugPath493) <= 2) {
                Direction dir = myloc.directionTo(bugPath493);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 492 && bugPath492 != null && myloc.distanceSquaredTo(bugPath492) <= 2) {
                Direction dir = myloc.directionTo(bugPath492);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 491 && bugPath491 != null && myloc.distanceSquaredTo(bugPath491) <= 2) {
                Direction dir = myloc.directionTo(bugPath491);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 490 && bugPath490 != null && myloc.distanceSquaredTo(bugPath490) <= 2) {
                Direction dir = myloc.directionTo(bugPath490);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 489 && bugPath489 != null && myloc.distanceSquaredTo(bugPath489) <= 2) {
                Direction dir = myloc.directionTo(bugPath489);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 488 && bugPath488 != null && myloc.distanceSquaredTo(bugPath488) <= 2) {
                Direction dir = myloc.directionTo(bugPath488);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 487 && bugPath487 != null && myloc.distanceSquaredTo(bugPath487) <= 2) {
                Direction dir = myloc.directionTo(bugPath487);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 486 && bugPath486 != null && myloc.distanceSquaredTo(bugPath486) <= 2) {
                Direction dir = myloc.directionTo(bugPath486);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 485 && bugPath485 != null && myloc.distanceSquaredTo(bugPath485) <= 2) {
                Direction dir = myloc.directionTo(bugPath485);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 484 && bugPath484 != null && myloc.distanceSquaredTo(bugPath484) <= 2) {
                Direction dir = myloc.directionTo(bugPath484);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 483 && bugPath483 != null && myloc.distanceSquaredTo(bugPath483) <= 2) {
                Direction dir = myloc.directionTo(bugPath483);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 482 && bugPath482 != null && myloc.distanceSquaredTo(bugPath482) <= 2) {
                Direction dir = myloc.directionTo(bugPath482);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 481 && bugPath481 != null && myloc.distanceSquaredTo(bugPath481) <= 2) {
                Direction dir = myloc.directionTo(bugPath481);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 480 && bugPath480 != null && myloc.distanceSquaredTo(bugPath480) <= 2) {
                Direction dir = myloc.directionTo(bugPath480);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 479 && bugPath479 != null && myloc.distanceSquaredTo(bugPath479) <= 2) {
                Direction dir = myloc.directionTo(bugPath479);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 478 && bugPath478 != null && myloc.distanceSquaredTo(bugPath478) <= 2) {
                Direction dir = myloc.directionTo(bugPath478);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 477 && bugPath477 != null && myloc.distanceSquaredTo(bugPath477) <= 2) {
                Direction dir = myloc.directionTo(bugPath477);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 476 && bugPath476 != null && myloc.distanceSquaredTo(bugPath476) <= 2) {
                Direction dir = myloc.directionTo(bugPath476);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 475 && bugPath475 != null && myloc.distanceSquaredTo(bugPath475) <= 2) {
                Direction dir = myloc.directionTo(bugPath475);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 474 && bugPath474 != null && myloc.distanceSquaredTo(bugPath474) <= 2) {
                Direction dir = myloc.directionTo(bugPath474);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 473 && bugPath473 != null && myloc.distanceSquaredTo(bugPath473) <= 2) {
                Direction dir = myloc.directionTo(bugPath473);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 472 && bugPath472 != null && myloc.distanceSquaredTo(bugPath472) <= 2) {
                Direction dir = myloc.directionTo(bugPath472);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 471 && bugPath471 != null && myloc.distanceSquaredTo(bugPath471) <= 2) {
                Direction dir = myloc.directionTo(bugPath471);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 470 && bugPath470 != null && myloc.distanceSquaredTo(bugPath470) <= 2) {
                Direction dir = myloc.directionTo(bugPath470);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 469 && bugPath469 != null && myloc.distanceSquaredTo(bugPath469) <= 2) {
                Direction dir = myloc.directionTo(bugPath469);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 468 && bugPath468 != null && myloc.distanceSquaredTo(bugPath468) <= 2) {
                Direction dir = myloc.directionTo(bugPath468);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 467 && bugPath467 != null && myloc.distanceSquaredTo(bugPath467) <= 2) {
                Direction dir = myloc.directionTo(bugPath467);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 466 && bugPath466 != null && myloc.distanceSquaredTo(bugPath466) <= 2) {
                Direction dir = myloc.directionTo(bugPath466);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 465 && bugPath465 != null && myloc.distanceSquaredTo(bugPath465) <= 2) {
                Direction dir = myloc.directionTo(bugPath465);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 464 && bugPath464 != null && myloc.distanceSquaredTo(bugPath464) <= 2) {
                Direction dir = myloc.directionTo(bugPath464);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 463 && bugPath463 != null && myloc.distanceSquaredTo(bugPath463) <= 2) {
                Direction dir = myloc.directionTo(bugPath463);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 462 && bugPath462 != null && myloc.distanceSquaredTo(bugPath462) <= 2) {
                Direction dir = myloc.directionTo(bugPath462);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 461 && bugPath461 != null && myloc.distanceSquaredTo(bugPath461) <= 2) {
                Direction dir = myloc.directionTo(bugPath461);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 460 && bugPath460 != null && myloc.distanceSquaredTo(bugPath460) <= 2) {
                Direction dir = myloc.directionTo(bugPath460);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 459 && bugPath459 != null && myloc.distanceSquaredTo(bugPath459) <= 2) {
                Direction dir = myloc.directionTo(bugPath459);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 458 && bugPath458 != null && myloc.distanceSquaredTo(bugPath458) <= 2) {
                Direction dir = myloc.directionTo(bugPath458);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 457 && bugPath457 != null && myloc.distanceSquaredTo(bugPath457) <= 2) {
                Direction dir = myloc.directionTo(bugPath457);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 456 && bugPath456 != null && myloc.distanceSquaredTo(bugPath456) <= 2) {
                Direction dir = myloc.directionTo(bugPath456);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 455 && bugPath455 != null && myloc.distanceSquaredTo(bugPath455) <= 2) {
                Direction dir = myloc.directionTo(bugPath455);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 454 && bugPath454 != null && myloc.distanceSquaredTo(bugPath454) <= 2) {
                Direction dir = myloc.directionTo(bugPath454);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 453 && bugPath453 != null && myloc.distanceSquaredTo(bugPath453) <= 2) {
                Direction dir = myloc.directionTo(bugPath453);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 452 && bugPath452 != null && myloc.distanceSquaredTo(bugPath452) <= 2) {
                Direction dir = myloc.directionTo(bugPath452);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 451 && bugPath451 != null && myloc.distanceSquaredTo(bugPath451) <= 2) {
                Direction dir = myloc.directionTo(bugPath451);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 450 && bugPath450 != null && myloc.distanceSquaredTo(bugPath450) <= 2) {
                Direction dir = myloc.directionTo(bugPath450);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 449 && bugPath449 != null && myloc.distanceSquaredTo(bugPath449) <= 2) {
                Direction dir = myloc.directionTo(bugPath449);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 448 && bugPath448 != null && myloc.distanceSquaredTo(bugPath448) <= 2) {
                Direction dir = myloc.directionTo(bugPath448);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 447 && bugPath447 != null && myloc.distanceSquaredTo(bugPath447) <= 2) {
                Direction dir = myloc.directionTo(bugPath447);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 446 && bugPath446 != null && myloc.distanceSquaredTo(bugPath446) <= 2) {
                Direction dir = myloc.directionTo(bugPath446);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 445 && bugPath445 != null && myloc.distanceSquaredTo(bugPath445) <= 2) {
                Direction dir = myloc.directionTo(bugPath445);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 444 && bugPath444 != null && myloc.distanceSquaredTo(bugPath444) <= 2) {
                Direction dir = myloc.directionTo(bugPath444);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 443 && bugPath443 != null && myloc.distanceSquaredTo(bugPath443) <= 2) {
                Direction dir = myloc.directionTo(bugPath443);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 442 && bugPath442 != null && myloc.distanceSquaredTo(bugPath442) <= 2) {
                Direction dir = myloc.directionTo(bugPath442);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 441 && bugPath441 != null && myloc.distanceSquaredTo(bugPath441) <= 2) {
                Direction dir = myloc.directionTo(bugPath441);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 440 && bugPath440 != null && myloc.distanceSquaredTo(bugPath440) <= 2) {
                Direction dir = myloc.directionTo(bugPath440);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 439 && bugPath439 != null && myloc.distanceSquaredTo(bugPath439) <= 2) {
                Direction dir = myloc.directionTo(bugPath439);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 438 && bugPath438 != null && myloc.distanceSquaredTo(bugPath438) <= 2) {
                Direction dir = myloc.directionTo(bugPath438);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 437 && bugPath437 != null && myloc.distanceSquaredTo(bugPath437) <= 2) {
                Direction dir = myloc.directionTo(bugPath437);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 436 && bugPath436 != null && myloc.distanceSquaredTo(bugPath436) <= 2) {
                Direction dir = myloc.directionTo(bugPath436);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 435 && bugPath435 != null && myloc.distanceSquaredTo(bugPath435) <= 2) {
                Direction dir = myloc.directionTo(bugPath435);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 434 && bugPath434 != null && myloc.distanceSquaredTo(bugPath434) <= 2) {
                Direction dir = myloc.directionTo(bugPath434);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 433 && bugPath433 != null && myloc.distanceSquaredTo(bugPath433) <= 2) {
                Direction dir = myloc.directionTo(bugPath433);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 432 && bugPath432 != null && myloc.distanceSquaredTo(bugPath432) <= 2) {
                Direction dir = myloc.directionTo(bugPath432);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 431 && bugPath431 != null && myloc.distanceSquaredTo(bugPath431) <= 2) {
                Direction dir = myloc.directionTo(bugPath431);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 430 && bugPath430 != null && myloc.distanceSquaredTo(bugPath430) <= 2) {
                Direction dir = myloc.directionTo(bugPath430);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 429 && bugPath429 != null && myloc.distanceSquaredTo(bugPath429) <= 2) {
                Direction dir = myloc.directionTo(bugPath429);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 428 && bugPath428 != null && myloc.distanceSquaredTo(bugPath428) <= 2) {
                Direction dir = myloc.directionTo(bugPath428);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 427 && bugPath427 != null && myloc.distanceSquaredTo(bugPath427) <= 2) {
                Direction dir = myloc.directionTo(bugPath427);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 426 && bugPath426 != null && myloc.distanceSquaredTo(bugPath426) <= 2) {
                Direction dir = myloc.directionTo(bugPath426);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 425 && bugPath425 != null && myloc.distanceSquaredTo(bugPath425) <= 2) {
                Direction dir = myloc.directionTo(bugPath425);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 424 && bugPath424 != null && myloc.distanceSquaredTo(bugPath424) <= 2) {
                Direction dir = myloc.directionTo(bugPath424);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 423 && bugPath423 != null && myloc.distanceSquaredTo(bugPath423) <= 2) {
                Direction dir = myloc.directionTo(bugPath423);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 422 && bugPath422 != null && myloc.distanceSquaredTo(bugPath422) <= 2) {
                Direction dir = myloc.directionTo(bugPath422);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 421 && bugPath421 != null && myloc.distanceSquaredTo(bugPath421) <= 2) {
                Direction dir = myloc.directionTo(bugPath421);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 420 && bugPath420 != null && myloc.distanceSquaredTo(bugPath420) <= 2) {
                Direction dir = myloc.directionTo(bugPath420);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 419 && bugPath419 != null && myloc.distanceSquaredTo(bugPath419) <= 2) {
                Direction dir = myloc.directionTo(bugPath419);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 418 && bugPath418 != null && myloc.distanceSquaredTo(bugPath418) <= 2) {
                Direction dir = myloc.directionTo(bugPath418);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 417 && bugPath417 != null && myloc.distanceSquaredTo(bugPath417) <= 2) {
                Direction dir = myloc.directionTo(bugPath417);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 416 && bugPath416 != null && myloc.distanceSquaredTo(bugPath416) <= 2) {
                Direction dir = myloc.directionTo(bugPath416);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 415 && bugPath415 != null && myloc.distanceSquaredTo(bugPath415) <= 2) {
                Direction dir = myloc.directionTo(bugPath415);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 414 && bugPath414 != null && myloc.distanceSquaredTo(bugPath414) <= 2) {
                Direction dir = myloc.directionTo(bugPath414);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 413 && bugPath413 != null && myloc.distanceSquaredTo(bugPath413) <= 2) {
                Direction dir = myloc.directionTo(bugPath413);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 412 && bugPath412 != null && myloc.distanceSquaredTo(bugPath412) <= 2) {
                Direction dir = myloc.directionTo(bugPath412);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 411 && bugPath411 != null && myloc.distanceSquaredTo(bugPath411) <= 2) {
                Direction dir = myloc.directionTo(bugPath411);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 410 && bugPath410 != null && myloc.distanceSquaredTo(bugPath410) <= 2) {
                Direction dir = myloc.directionTo(bugPath410);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 409 && bugPath409 != null && myloc.distanceSquaredTo(bugPath409) <= 2) {
                Direction dir = myloc.directionTo(bugPath409);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 408 && bugPath408 != null && myloc.distanceSquaredTo(bugPath408) <= 2) {
                Direction dir = myloc.directionTo(bugPath408);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 407 && bugPath407 != null && myloc.distanceSquaredTo(bugPath407) <= 2) {
                Direction dir = myloc.directionTo(bugPath407);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 406 && bugPath406 != null && myloc.distanceSquaredTo(bugPath406) <= 2) {
                Direction dir = myloc.directionTo(bugPath406);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 405 && bugPath405 != null && myloc.distanceSquaredTo(bugPath405) <= 2) {
                Direction dir = myloc.directionTo(bugPath405);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 404 && bugPath404 != null && myloc.distanceSquaredTo(bugPath404) <= 2) {
                Direction dir = myloc.directionTo(bugPath404);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 403 && bugPath403 != null && myloc.distanceSquaredTo(bugPath403) <= 2) {
                Direction dir = myloc.directionTo(bugPath403);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 402 && bugPath402 != null && myloc.distanceSquaredTo(bugPath402) <= 2) {
                Direction dir = myloc.directionTo(bugPath402);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 401 && bugPath401 != null && myloc.distanceSquaredTo(bugPath401) <= 2) {
                Direction dir = myloc.directionTo(bugPath401);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 400 && bugPath400 != null && myloc.distanceSquaredTo(bugPath400) <= 2) {
                Direction dir = myloc.directionTo(bugPath400);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 399 && bugPath399 != null && myloc.distanceSquaredTo(bugPath399) <= 2) {
                Direction dir = myloc.directionTo(bugPath399);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 398 && bugPath398 != null && myloc.distanceSquaredTo(bugPath398) <= 2) {
                Direction dir = myloc.directionTo(bugPath398);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 397 && bugPath397 != null && myloc.distanceSquaredTo(bugPath397) <= 2) {
                Direction dir = myloc.directionTo(bugPath397);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 396 && bugPath396 != null && myloc.distanceSquaredTo(bugPath396) <= 2) {
                Direction dir = myloc.directionTo(bugPath396);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 395 && bugPath395 != null && myloc.distanceSquaredTo(bugPath395) <= 2) {
                Direction dir = myloc.directionTo(bugPath395);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 394 && bugPath394 != null && myloc.distanceSquaredTo(bugPath394) <= 2) {
                Direction dir = myloc.directionTo(bugPath394);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 393 && bugPath393 != null && myloc.distanceSquaredTo(bugPath393) <= 2) {
                Direction dir = myloc.directionTo(bugPath393);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 392 && bugPath392 != null && myloc.distanceSquaredTo(bugPath392) <= 2) {
                Direction dir = myloc.directionTo(bugPath392);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 391 && bugPath391 != null && myloc.distanceSquaredTo(bugPath391) <= 2) {
                Direction dir = myloc.directionTo(bugPath391);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 390 && bugPath390 != null && myloc.distanceSquaredTo(bugPath390) <= 2) {
                Direction dir = myloc.directionTo(bugPath390);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 389 && bugPath389 != null && myloc.distanceSquaredTo(bugPath389) <= 2) {
                Direction dir = myloc.directionTo(bugPath389);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 388 && bugPath388 != null && myloc.distanceSquaredTo(bugPath388) <= 2) {
                Direction dir = myloc.directionTo(bugPath388);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 387 && bugPath387 != null && myloc.distanceSquaredTo(bugPath387) <= 2) {
                Direction dir = myloc.directionTo(bugPath387);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 386 && bugPath386 != null && myloc.distanceSquaredTo(bugPath386) <= 2) {
                Direction dir = myloc.directionTo(bugPath386);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 385 && bugPath385 != null && myloc.distanceSquaredTo(bugPath385) <= 2) {
                Direction dir = myloc.directionTo(bugPath385);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 384 && bugPath384 != null && myloc.distanceSquaredTo(bugPath384) <= 2) {
                Direction dir = myloc.directionTo(bugPath384);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 383 && bugPath383 != null && myloc.distanceSquaredTo(bugPath383) <= 2) {
                Direction dir = myloc.directionTo(bugPath383);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 382 && bugPath382 != null && myloc.distanceSquaredTo(bugPath382) <= 2) {
                Direction dir = myloc.directionTo(bugPath382);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 381 && bugPath381 != null && myloc.distanceSquaredTo(bugPath381) <= 2) {
                Direction dir = myloc.directionTo(bugPath381);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 380 && bugPath380 != null && myloc.distanceSquaredTo(bugPath380) <= 2) {
                Direction dir = myloc.directionTo(bugPath380);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 379 && bugPath379 != null && myloc.distanceSquaredTo(bugPath379) <= 2) {
                Direction dir = myloc.directionTo(bugPath379);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 378 && bugPath378 != null && myloc.distanceSquaredTo(bugPath378) <= 2) {
                Direction dir = myloc.directionTo(bugPath378);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 377 && bugPath377 != null && myloc.distanceSquaredTo(bugPath377) <= 2) {
                Direction dir = myloc.directionTo(bugPath377);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 376 && bugPath376 != null && myloc.distanceSquaredTo(bugPath376) <= 2) {
                Direction dir = myloc.directionTo(bugPath376);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 375 && bugPath375 != null && myloc.distanceSquaredTo(bugPath375) <= 2) {
                Direction dir = myloc.directionTo(bugPath375);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 374 && bugPath374 != null && myloc.distanceSquaredTo(bugPath374) <= 2) {
                Direction dir = myloc.directionTo(bugPath374);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 373 && bugPath373 != null && myloc.distanceSquaredTo(bugPath373) <= 2) {
                Direction dir = myloc.directionTo(bugPath373);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 372 && bugPath372 != null && myloc.distanceSquaredTo(bugPath372) <= 2) {
                Direction dir = myloc.directionTo(bugPath372);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 371 && bugPath371 != null && myloc.distanceSquaredTo(bugPath371) <= 2) {
                Direction dir = myloc.directionTo(bugPath371);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 370 && bugPath370 != null && myloc.distanceSquaredTo(bugPath370) <= 2) {
                Direction dir = myloc.directionTo(bugPath370);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 369 && bugPath369 != null && myloc.distanceSquaredTo(bugPath369) <= 2) {
                Direction dir = myloc.directionTo(bugPath369);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 368 && bugPath368 != null && myloc.distanceSquaredTo(bugPath368) <= 2) {
                Direction dir = myloc.directionTo(bugPath368);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 367 && bugPath367 != null && myloc.distanceSquaredTo(bugPath367) <= 2) {
                Direction dir = myloc.directionTo(bugPath367);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 366 && bugPath366 != null && myloc.distanceSquaredTo(bugPath366) <= 2) {
                Direction dir = myloc.directionTo(bugPath366);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 365 && bugPath365 != null && myloc.distanceSquaredTo(bugPath365) <= 2) {
                Direction dir = myloc.directionTo(bugPath365);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 364 && bugPath364 != null && myloc.distanceSquaredTo(bugPath364) <= 2) {
                Direction dir = myloc.directionTo(bugPath364);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 363 && bugPath363 != null && myloc.distanceSquaredTo(bugPath363) <= 2) {
                Direction dir = myloc.directionTo(bugPath363);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 362 && bugPath362 != null && myloc.distanceSquaredTo(bugPath362) <= 2) {
                Direction dir = myloc.directionTo(bugPath362);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 361 && bugPath361 != null && myloc.distanceSquaredTo(bugPath361) <= 2) {
                Direction dir = myloc.directionTo(bugPath361);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 360 && bugPath360 != null && myloc.distanceSquaredTo(bugPath360) <= 2) {
                Direction dir = myloc.directionTo(bugPath360);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 359 && bugPath359 != null && myloc.distanceSquaredTo(bugPath359) <= 2) {
                Direction dir = myloc.directionTo(bugPath359);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 358 && bugPath358 != null && myloc.distanceSquaredTo(bugPath358) <= 2) {
                Direction dir = myloc.directionTo(bugPath358);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 357 && bugPath357 != null && myloc.distanceSquaredTo(bugPath357) <= 2) {
                Direction dir = myloc.directionTo(bugPath357);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 356 && bugPath356 != null && myloc.distanceSquaredTo(bugPath356) <= 2) {
                Direction dir = myloc.directionTo(bugPath356);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 355 && bugPath355 != null && myloc.distanceSquaredTo(bugPath355) <= 2) {
                Direction dir = myloc.directionTo(bugPath355);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 354 && bugPath354 != null && myloc.distanceSquaredTo(bugPath354) <= 2) {
                Direction dir = myloc.directionTo(bugPath354);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 353 && bugPath353 != null && myloc.distanceSquaredTo(bugPath353) <= 2) {
                Direction dir = myloc.directionTo(bugPath353);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 352 && bugPath352 != null && myloc.distanceSquaredTo(bugPath352) <= 2) {
                Direction dir = myloc.directionTo(bugPath352);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 351 && bugPath351 != null && myloc.distanceSquaredTo(bugPath351) <= 2) {
                Direction dir = myloc.directionTo(bugPath351);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 350 && bugPath350 != null && myloc.distanceSquaredTo(bugPath350) <= 2) {
                Direction dir = myloc.directionTo(bugPath350);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 349 && bugPath349 != null && myloc.distanceSquaredTo(bugPath349) <= 2) {
                Direction dir = myloc.directionTo(bugPath349);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 348 && bugPath348 != null && myloc.distanceSquaredTo(bugPath348) <= 2) {
                Direction dir = myloc.directionTo(bugPath348);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 347 && bugPath347 != null && myloc.distanceSquaredTo(bugPath347) <= 2) {
                Direction dir = myloc.directionTo(bugPath347);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 346 && bugPath346 != null && myloc.distanceSquaredTo(bugPath346) <= 2) {
                Direction dir = myloc.directionTo(bugPath346);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 345 && bugPath345 != null && myloc.distanceSquaredTo(bugPath345) <= 2) {
                Direction dir = myloc.directionTo(bugPath345);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 344 && bugPath344 != null && myloc.distanceSquaredTo(bugPath344) <= 2) {
                Direction dir = myloc.directionTo(bugPath344);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 343 && bugPath343 != null && myloc.distanceSquaredTo(bugPath343) <= 2) {
                Direction dir = myloc.directionTo(bugPath343);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 342 && bugPath342 != null && myloc.distanceSquaredTo(bugPath342) <= 2) {
                Direction dir = myloc.directionTo(bugPath342);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 341 && bugPath341 != null && myloc.distanceSquaredTo(bugPath341) <= 2) {
                Direction dir = myloc.directionTo(bugPath341);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 340 && bugPath340 != null && myloc.distanceSquaredTo(bugPath340) <= 2) {
                Direction dir = myloc.directionTo(bugPath340);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 339 && bugPath339 != null && myloc.distanceSquaredTo(bugPath339) <= 2) {
                Direction dir = myloc.directionTo(bugPath339);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 338 && bugPath338 != null && myloc.distanceSquaredTo(bugPath338) <= 2) {
                Direction dir = myloc.directionTo(bugPath338);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 337 && bugPath337 != null && myloc.distanceSquaredTo(bugPath337) <= 2) {
                Direction dir = myloc.directionTo(bugPath337);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 336 && bugPath336 != null && myloc.distanceSquaredTo(bugPath336) <= 2) {
                Direction dir = myloc.directionTo(bugPath336);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 335 && bugPath335 != null && myloc.distanceSquaredTo(bugPath335) <= 2) {
                Direction dir = myloc.directionTo(bugPath335);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 334 && bugPath334 != null && myloc.distanceSquaredTo(bugPath334) <= 2) {
                Direction dir = myloc.directionTo(bugPath334);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 333 && bugPath333 != null && myloc.distanceSquaredTo(bugPath333) <= 2) {
                Direction dir = myloc.directionTo(bugPath333);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 332 && bugPath332 != null && myloc.distanceSquaredTo(bugPath332) <= 2) {
                Direction dir = myloc.directionTo(bugPath332);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 331 && bugPath331 != null && myloc.distanceSquaredTo(bugPath331) <= 2) {
                Direction dir = myloc.directionTo(bugPath331);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 330 && bugPath330 != null && myloc.distanceSquaredTo(bugPath330) <= 2) {
                Direction dir = myloc.directionTo(bugPath330);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 329 && bugPath329 != null && myloc.distanceSquaredTo(bugPath329) <= 2) {
                Direction dir = myloc.directionTo(bugPath329);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 328 && bugPath328 != null && myloc.distanceSquaredTo(bugPath328) <= 2) {
                Direction dir = myloc.directionTo(bugPath328);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 327 && bugPath327 != null && myloc.distanceSquaredTo(bugPath327) <= 2) {
                Direction dir = myloc.directionTo(bugPath327);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 326 && bugPath326 != null && myloc.distanceSquaredTo(bugPath326) <= 2) {
                Direction dir = myloc.directionTo(bugPath326);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 325 && bugPath325 != null && myloc.distanceSquaredTo(bugPath325) <= 2) {
                Direction dir = myloc.directionTo(bugPath325);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 324 && bugPath324 != null && myloc.distanceSquaredTo(bugPath324) <= 2) {
                Direction dir = myloc.directionTo(bugPath324);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 323 && bugPath323 != null && myloc.distanceSquaredTo(bugPath323) <= 2) {
                Direction dir = myloc.directionTo(bugPath323);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 322 && bugPath322 != null && myloc.distanceSquaredTo(bugPath322) <= 2) {
                Direction dir = myloc.directionTo(bugPath322);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 321 && bugPath321 != null && myloc.distanceSquaredTo(bugPath321) <= 2) {
                Direction dir = myloc.directionTo(bugPath321);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 320 && bugPath320 != null && myloc.distanceSquaredTo(bugPath320) <= 2) {
                Direction dir = myloc.directionTo(bugPath320);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 319 && bugPath319 != null && myloc.distanceSquaredTo(bugPath319) <= 2) {
                Direction dir = myloc.directionTo(bugPath319);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 318 && bugPath318 != null && myloc.distanceSquaredTo(bugPath318) <= 2) {
                Direction dir = myloc.directionTo(bugPath318);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 317 && bugPath317 != null && myloc.distanceSquaredTo(bugPath317) <= 2) {
                Direction dir = myloc.directionTo(bugPath317);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 316 && bugPath316 != null && myloc.distanceSquaredTo(bugPath316) <= 2) {
                Direction dir = myloc.directionTo(bugPath316);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 315 && bugPath315 != null && myloc.distanceSquaredTo(bugPath315) <= 2) {
                Direction dir = myloc.directionTo(bugPath315);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 314 && bugPath314 != null && myloc.distanceSquaredTo(bugPath314) <= 2) {
                Direction dir = myloc.directionTo(bugPath314);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 313 && bugPath313 != null && myloc.distanceSquaredTo(bugPath313) <= 2) {
                Direction dir = myloc.directionTo(bugPath313);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 312 && bugPath312 != null && myloc.distanceSquaredTo(bugPath312) <= 2) {
                Direction dir = myloc.directionTo(bugPath312);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 311 && bugPath311 != null && myloc.distanceSquaredTo(bugPath311) <= 2) {
                Direction dir = myloc.directionTo(bugPath311);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 310 && bugPath310 != null && myloc.distanceSquaredTo(bugPath310) <= 2) {
                Direction dir = myloc.directionTo(bugPath310);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 309 && bugPath309 != null && myloc.distanceSquaredTo(bugPath309) <= 2) {
                Direction dir = myloc.directionTo(bugPath309);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 308 && bugPath308 != null && myloc.distanceSquaredTo(bugPath308) <= 2) {
                Direction dir = myloc.directionTo(bugPath308);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 307 && bugPath307 != null && myloc.distanceSquaredTo(bugPath307) <= 2) {
                Direction dir = myloc.directionTo(bugPath307);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 306 && bugPath306 != null && myloc.distanceSquaredTo(bugPath306) <= 2) {
                Direction dir = myloc.directionTo(bugPath306);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 305 && bugPath305 != null && myloc.distanceSquaredTo(bugPath305) <= 2) {
                Direction dir = myloc.directionTo(bugPath305);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 304 && bugPath304 != null && myloc.distanceSquaredTo(bugPath304) <= 2) {
                Direction dir = myloc.directionTo(bugPath304);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 303 && bugPath303 != null && myloc.distanceSquaredTo(bugPath303) <= 2) {
                Direction dir = myloc.directionTo(bugPath303);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 302 && bugPath302 != null && myloc.distanceSquaredTo(bugPath302) <= 2) {
                Direction dir = myloc.directionTo(bugPath302);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 301 && bugPath301 != null && myloc.distanceSquaredTo(bugPath301) <= 2) {
                Direction dir = myloc.directionTo(bugPath301);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 300 && bugPath300 != null && myloc.distanceSquaredTo(bugPath300) <= 2) {
                Direction dir = myloc.directionTo(bugPath300);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 299 && bugPath299 != null && myloc.distanceSquaredTo(bugPath299) <= 2) {
                Direction dir = myloc.directionTo(bugPath299);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 298 && bugPath298 != null && myloc.distanceSquaredTo(bugPath298) <= 2) {
                Direction dir = myloc.directionTo(bugPath298);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 297 && bugPath297 != null && myloc.distanceSquaredTo(bugPath297) <= 2) {
                Direction dir = myloc.directionTo(bugPath297);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 296 && bugPath296 != null && myloc.distanceSquaredTo(bugPath296) <= 2) {
                Direction dir = myloc.directionTo(bugPath296);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 295 && bugPath295 != null && myloc.distanceSquaredTo(bugPath295) <= 2) {
                Direction dir = myloc.directionTo(bugPath295);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 294 && bugPath294 != null && myloc.distanceSquaredTo(bugPath294) <= 2) {
                Direction dir = myloc.directionTo(bugPath294);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 293 && bugPath293 != null && myloc.distanceSquaredTo(bugPath293) <= 2) {
                Direction dir = myloc.directionTo(bugPath293);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 292 && bugPath292 != null && myloc.distanceSquaredTo(bugPath292) <= 2) {
                Direction dir = myloc.directionTo(bugPath292);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 291 && bugPath291 != null && myloc.distanceSquaredTo(bugPath291) <= 2) {
                Direction dir = myloc.directionTo(bugPath291);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 290 && bugPath290 != null && myloc.distanceSquaredTo(bugPath290) <= 2) {
                Direction dir = myloc.directionTo(bugPath290);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 289 && bugPath289 != null && myloc.distanceSquaredTo(bugPath289) <= 2) {
                Direction dir = myloc.directionTo(bugPath289);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 288 && bugPath288 != null && myloc.distanceSquaredTo(bugPath288) <= 2) {
                Direction dir = myloc.directionTo(bugPath288);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 287 && bugPath287 != null && myloc.distanceSquaredTo(bugPath287) <= 2) {
                Direction dir = myloc.directionTo(bugPath287);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 286 && bugPath286 != null && myloc.distanceSquaredTo(bugPath286) <= 2) {
                Direction dir = myloc.directionTo(bugPath286);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 285 && bugPath285 != null && myloc.distanceSquaredTo(bugPath285) <= 2) {
                Direction dir = myloc.directionTo(bugPath285);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 284 && bugPath284 != null && myloc.distanceSquaredTo(bugPath284) <= 2) {
                Direction dir = myloc.directionTo(bugPath284);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 283 && bugPath283 != null && myloc.distanceSquaredTo(bugPath283) <= 2) {
                Direction dir = myloc.directionTo(bugPath283);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 282 && bugPath282 != null && myloc.distanceSquaredTo(bugPath282) <= 2) {
                Direction dir = myloc.directionTo(bugPath282);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 281 && bugPath281 != null && myloc.distanceSquaredTo(bugPath281) <= 2) {
                Direction dir = myloc.directionTo(bugPath281);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 280 && bugPath280 != null && myloc.distanceSquaredTo(bugPath280) <= 2) {
                Direction dir = myloc.directionTo(bugPath280);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 279 && bugPath279 != null && myloc.distanceSquaredTo(bugPath279) <= 2) {
                Direction dir = myloc.directionTo(bugPath279);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 278 && bugPath278 != null && myloc.distanceSquaredTo(bugPath278) <= 2) {
                Direction dir = myloc.directionTo(bugPath278);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 277 && bugPath277 != null && myloc.distanceSquaredTo(bugPath277) <= 2) {
                Direction dir = myloc.directionTo(bugPath277);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 276 && bugPath276 != null && myloc.distanceSquaredTo(bugPath276) <= 2) {
                Direction dir = myloc.directionTo(bugPath276);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 275 && bugPath275 != null && myloc.distanceSquaredTo(bugPath275) <= 2) {
                Direction dir = myloc.directionTo(bugPath275);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 274 && bugPath274 != null && myloc.distanceSquaredTo(bugPath274) <= 2) {
                Direction dir = myloc.directionTo(bugPath274);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 273 && bugPath273 != null && myloc.distanceSquaredTo(bugPath273) <= 2) {
                Direction dir = myloc.directionTo(bugPath273);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 272 && bugPath272 != null && myloc.distanceSquaredTo(bugPath272) <= 2) {
                Direction dir = myloc.directionTo(bugPath272);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 271 && bugPath271 != null && myloc.distanceSquaredTo(bugPath271) <= 2) {
                Direction dir = myloc.directionTo(bugPath271);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 270 && bugPath270 != null && myloc.distanceSquaredTo(bugPath270) <= 2) {
                Direction dir = myloc.directionTo(bugPath270);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 269 && bugPath269 != null && myloc.distanceSquaredTo(bugPath269) <= 2) {
                Direction dir = myloc.directionTo(bugPath269);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 268 && bugPath268 != null && myloc.distanceSquaredTo(bugPath268) <= 2) {
                Direction dir = myloc.directionTo(bugPath268);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 267 && bugPath267 != null && myloc.distanceSquaredTo(bugPath267) <= 2) {
                Direction dir = myloc.directionTo(bugPath267);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 266 && bugPath266 != null && myloc.distanceSquaredTo(bugPath266) <= 2) {
                Direction dir = myloc.directionTo(bugPath266);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 265 && bugPath265 != null && myloc.distanceSquaredTo(bugPath265) <= 2) {
                Direction dir = myloc.directionTo(bugPath265);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 264 && bugPath264 != null && myloc.distanceSquaredTo(bugPath264) <= 2) {
                Direction dir = myloc.directionTo(bugPath264);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 263 && bugPath263 != null && myloc.distanceSquaredTo(bugPath263) <= 2) {
                Direction dir = myloc.directionTo(bugPath263);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 262 && bugPath262 != null && myloc.distanceSquaredTo(bugPath262) <= 2) {
                Direction dir = myloc.directionTo(bugPath262);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 261 && bugPath261 != null && myloc.distanceSquaredTo(bugPath261) <= 2) {
                Direction dir = myloc.directionTo(bugPath261);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 260 && bugPath260 != null && myloc.distanceSquaredTo(bugPath260) <= 2) {
                Direction dir = myloc.directionTo(bugPath260);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 259 && bugPath259 != null && myloc.distanceSquaredTo(bugPath259) <= 2) {
                Direction dir = myloc.directionTo(bugPath259);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 258 && bugPath258 != null && myloc.distanceSquaredTo(bugPath258) <= 2) {
                Direction dir = myloc.directionTo(bugPath258);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 257 && bugPath257 != null && myloc.distanceSquaredTo(bugPath257) <= 2) {
                Direction dir = myloc.directionTo(bugPath257);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 256 && bugPath256 != null && myloc.distanceSquaredTo(bugPath256) <= 2) {
                Direction dir = myloc.directionTo(bugPath256);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 255 && bugPath255 != null && myloc.distanceSquaredTo(bugPath255) <= 2) {
                Direction dir = myloc.directionTo(bugPath255);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 254 && bugPath254 != null && myloc.distanceSquaredTo(bugPath254) <= 2) {
                Direction dir = myloc.directionTo(bugPath254);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 253 && bugPath253 != null && myloc.distanceSquaredTo(bugPath253) <= 2) {
                Direction dir = myloc.directionTo(bugPath253);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 252 && bugPath252 != null && myloc.distanceSquaredTo(bugPath252) <= 2) {
                Direction dir = myloc.directionTo(bugPath252);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 251 && bugPath251 != null && myloc.distanceSquaredTo(bugPath251) <= 2) {
                Direction dir = myloc.directionTo(bugPath251);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 250 && bugPath250 != null && myloc.distanceSquaredTo(bugPath250) <= 2) {
                Direction dir = myloc.directionTo(bugPath250);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 249 && bugPath249 != null && myloc.distanceSquaredTo(bugPath249) <= 2) {
                Direction dir = myloc.directionTo(bugPath249);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 248 && bugPath248 != null && myloc.distanceSquaredTo(bugPath248) <= 2) {
                Direction dir = myloc.directionTo(bugPath248);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 247 && bugPath247 != null && myloc.distanceSquaredTo(bugPath247) <= 2) {
                Direction dir = myloc.directionTo(bugPath247);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 246 && bugPath246 != null && myloc.distanceSquaredTo(bugPath246) <= 2) {
                Direction dir = myloc.directionTo(bugPath246);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 245 && bugPath245 != null && myloc.distanceSquaredTo(bugPath245) <= 2) {
                Direction dir = myloc.directionTo(bugPath245);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 244 && bugPath244 != null && myloc.distanceSquaredTo(bugPath244) <= 2) {
                Direction dir = myloc.directionTo(bugPath244);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 243 && bugPath243 != null && myloc.distanceSquaredTo(bugPath243) <= 2) {
                Direction dir = myloc.directionTo(bugPath243);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 242 && bugPath242 != null && myloc.distanceSquaredTo(bugPath242) <= 2) {
                Direction dir = myloc.directionTo(bugPath242);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 241 && bugPath241 != null && myloc.distanceSquaredTo(bugPath241) <= 2) {
                Direction dir = myloc.directionTo(bugPath241);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 240 && bugPath240 != null && myloc.distanceSquaredTo(bugPath240) <= 2) {
                Direction dir = myloc.directionTo(bugPath240);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 239 && bugPath239 != null && myloc.distanceSquaredTo(bugPath239) <= 2) {
                Direction dir = myloc.directionTo(bugPath239);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 238 && bugPath238 != null && myloc.distanceSquaredTo(bugPath238) <= 2) {
                Direction dir = myloc.directionTo(bugPath238);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 237 && bugPath237 != null && myloc.distanceSquaredTo(bugPath237) <= 2) {
                Direction dir = myloc.directionTo(bugPath237);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 236 && bugPath236 != null && myloc.distanceSquaredTo(bugPath236) <= 2) {
                Direction dir = myloc.directionTo(bugPath236);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 235 && bugPath235 != null && myloc.distanceSquaredTo(bugPath235) <= 2) {
                Direction dir = myloc.directionTo(bugPath235);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 234 && bugPath234 != null && myloc.distanceSquaredTo(bugPath234) <= 2) {
                Direction dir = myloc.directionTo(bugPath234);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 233 && bugPath233 != null && myloc.distanceSquaredTo(bugPath233) <= 2) {
                Direction dir = myloc.directionTo(bugPath233);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 232 && bugPath232 != null && myloc.distanceSquaredTo(bugPath232) <= 2) {
                Direction dir = myloc.directionTo(bugPath232);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 231 && bugPath231 != null && myloc.distanceSquaredTo(bugPath231) <= 2) {
                Direction dir = myloc.directionTo(bugPath231);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 230 && bugPath230 != null && myloc.distanceSquaredTo(bugPath230) <= 2) {
                Direction dir = myloc.directionTo(bugPath230);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 229 && bugPath229 != null && myloc.distanceSquaredTo(bugPath229) <= 2) {
                Direction dir = myloc.directionTo(bugPath229);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 228 && bugPath228 != null && myloc.distanceSquaredTo(bugPath228) <= 2) {
                Direction dir = myloc.directionTo(bugPath228);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 227 && bugPath227 != null && myloc.distanceSquaredTo(bugPath227) <= 2) {
                Direction dir = myloc.directionTo(bugPath227);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 226 && bugPath226 != null && myloc.distanceSquaredTo(bugPath226) <= 2) {
                Direction dir = myloc.directionTo(bugPath226);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 225 && bugPath225 != null && myloc.distanceSquaredTo(bugPath225) <= 2) {
                Direction dir = myloc.directionTo(bugPath225);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 224 && bugPath224 != null && myloc.distanceSquaredTo(bugPath224) <= 2) {
                Direction dir = myloc.directionTo(bugPath224);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 223 && bugPath223 != null && myloc.distanceSquaredTo(bugPath223) <= 2) {
                Direction dir = myloc.directionTo(bugPath223);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 222 && bugPath222 != null && myloc.distanceSquaredTo(bugPath222) <= 2) {
                Direction dir = myloc.directionTo(bugPath222);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 221 && bugPath221 != null && myloc.distanceSquaredTo(bugPath221) <= 2) {
                Direction dir = myloc.directionTo(bugPath221);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 220 && bugPath220 != null && myloc.distanceSquaredTo(bugPath220) <= 2) {
                Direction dir = myloc.directionTo(bugPath220);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 219 && bugPath219 != null && myloc.distanceSquaredTo(bugPath219) <= 2) {
                Direction dir = myloc.directionTo(bugPath219);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 218 && bugPath218 != null && myloc.distanceSquaredTo(bugPath218) <= 2) {
                Direction dir = myloc.directionTo(bugPath218);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 217 && bugPath217 != null && myloc.distanceSquaredTo(bugPath217) <= 2) {
                Direction dir = myloc.directionTo(bugPath217);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 216 && bugPath216 != null && myloc.distanceSquaredTo(bugPath216) <= 2) {
                Direction dir = myloc.directionTo(bugPath216);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 215 && bugPath215 != null && myloc.distanceSquaredTo(bugPath215) <= 2) {
                Direction dir = myloc.directionTo(bugPath215);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 214 && bugPath214 != null && myloc.distanceSquaredTo(bugPath214) <= 2) {
                Direction dir = myloc.directionTo(bugPath214);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 213 && bugPath213 != null && myloc.distanceSquaredTo(bugPath213) <= 2) {
                Direction dir = myloc.directionTo(bugPath213);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 212 && bugPath212 != null && myloc.distanceSquaredTo(bugPath212) <= 2) {
                Direction dir = myloc.directionTo(bugPath212);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 211 && bugPath211 != null && myloc.distanceSquaredTo(bugPath211) <= 2) {
                Direction dir = myloc.directionTo(bugPath211);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 210 && bugPath210 != null && myloc.distanceSquaredTo(bugPath210) <= 2) {
                Direction dir = myloc.directionTo(bugPath210);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 209 && bugPath209 != null && myloc.distanceSquaredTo(bugPath209) <= 2) {
                Direction dir = myloc.directionTo(bugPath209);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 208 && bugPath208 != null && myloc.distanceSquaredTo(bugPath208) <= 2) {
                Direction dir = myloc.directionTo(bugPath208);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 207 && bugPath207 != null && myloc.distanceSquaredTo(bugPath207) <= 2) {
                Direction dir = myloc.directionTo(bugPath207);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 206 && bugPath206 != null && myloc.distanceSquaredTo(bugPath206) <= 2) {
                Direction dir = myloc.directionTo(bugPath206);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 205 && bugPath205 != null && myloc.distanceSquaredTo(bugPath205) <= 2) {
                Direction dir = myloc.directionTo(bugPath205);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 204 && bugPath204 != null && myloc.distanceSquaredTo(bugPath204) <= 2) {
                Direction dir = myloc.directionTo(bugPath204);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 203 && bugPath203 != null && myloc.distanceSquaredTo(bugPath203) <= 2) {
                Direction dir = myloc.directionTo(bugPath203);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 202 && bugPath202 != null && myloc.distanceSquaredTo(bugPath202) <= 2) {
                Direction dir = myloc.directionTo(bugPath202);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 201 && bugPath201 != null && myloc.distanceSquaredTo(bugPath201) <= 2) {
                Direction dir = myloc.directionTo(bugPath201);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 200 && bugPath200 != null && myloc.distanceSquaredTo(bugPath200) <= 2) {
                Direction dir = myloc.directionTo(bugPath200);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 199 && bugPath199 != null && myloc.distanceSquaredTo(bugPath199) <= 2) {
                Direction dir = myloc.directionTo(bugPath199);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 198 && bugPath198 != null && myloc.distanceSquaredTo(bugPath198) <= 2) {
                Direction dir = myloc.directionTo(bugPath198);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 197 && bugPath197 != null && myloc.distanceSquaredTo(bugPath197) <= 2) {
                Direction dir = myloc.directionTo(bugPath197);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 196 && bugPath196 != null && myloc.distanceSquaredTo(bugPath196) <= 2) {
                Direction dir = myloc.directionTo(bugPath196);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 195 && bugPath195 != null && myloc.distanceSquaredTo(bugPath195) <= 2) {
                Direction dir = myloc.directionTo(bugPath195);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 194 && bugPath194 != null && myloc.distanceSquaredTo(bugPath194) <= 2) {
                Direction dir = myloc.directionTo(bugPath194);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 193 && bugPath193 != null && myloc.distanceSquaredTo(bugPath193) <= 2) {
                Direction dir = myloc.directionTo(bugPath193);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 192 && bugPath192 != null && myloc.distanceSquaredTo(bugPath192) <= 2) {
                Direction dir = myloc.directionTo(bugPath192);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 191 && bugPath191 != null && myloc.distanceSquaredTo(bugPath191) <= 2) {
                Direction dir = myloc.directionTo(bugPath191);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 190 && bugPath190 != null && myloc.distanceSquaredTo(bugPath190) <= 2) {
                Direction dir = myloc.directionTo(bugPath190);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 189 && bugPath189 != null && myloc.distanceSquaredTo(bugPath189) <= 2) {
                Direction dir = myloc.directionTo(bugPath189);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 188 && bugPath188 != null && myloc.distanceSquaredTo(bugPath188) <= 2) {
                Direction dir = myloc.directionTo(bugPath188);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 187 && bugPath187 != null && myloc.distanceSquaredTo(bugPath187) <= 2) {
                Direction dir = myloc.directionTo(bugPath187);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 186 && bugPath186 != null && myloc.distanceSquaredTo(bugPath186) <= 2) {
                Direction dir = myloc.directionTo(bugPath186);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 185 && bugPath185 != null && myloc.distanceSquaredTo(bugPath185) <= 2) {
                Direction dir = myloc.directionTo(bugPath185);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 184 && bugPath184 != null && myloc.distanceSquaredTo(bugPath184) <= 2) {
                Direction dir = myloc.directionTo(bugPath184);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 183 && bugPath183 != null && myloc.distanceSquaredTo(bugPath183) <= 2) {
                Direction dir = myloc.directionTo(bugPath183);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 182 && bugPath182 != null && myloc.distanceSquaredTo(bugPath182) <= 2) {
                Direction dir = myloc.directionTo(bugPath182);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 181 && bugPath181 != null && myloc.distanceSquaredTo(bugPath181) <= 2) {
                Direction dir = myloc.directionTo(bugPath181);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 180 && bugPath180 != null && myloc.distanceSquaredTo(bugPath180) <= 2) {
                Direction dir = myloc.directionTo(bugPath180);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 179 && bugPath179 != null && myloc.distanceSquaredTo(bugPath179) <= 2) {
                Direction dir = myloc.directionTo(bugPath179);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 178 && bugPath178 != null && myloc.distanceSquaredTo(bugPath178) <= 2) {
                Direction dir = myloc.directionTo(bugPath178);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 177 && bugPath177 != null && myloc.distanceSquaredTo(bugPath177) <= 2) {
                Direction dir = myloc.directionTo(bugPath177);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 176 && bugPath176 != null && myloc.distanceSquaredTo(bugPath176) <= 2) {
                Direction dir = myloc.directionTo(bugPath176);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 175 && bugPath175 != null && myloc.distanceSquaredTo(bugPath175) <= 2) {
                Direction dir = myloc.directionTo(bugPath175);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 174 && bugPath174 != null && myloc.distanceSquaredTo(bugPath174) <= 2) {
                Direction dir = myloc.directionTo(bugPath174);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 173 && bugPath173 != null && myloc.distanceSquaredTo(bugPath173) <= 2) {
                Direction dir = myloc.directionTo(bugPath173);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 172 && bugPath172 != null && myloc.distanceSquaredTo(bugPath172) <= 2) {
                Direction dir = myloc.directionTo(bugPath172);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 171 && bugPath171 != null && myloc.distanceSquaredTo(bugPath171) <= 2) {
                Direction dir = myloc.directionTo(bugPath171);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 170 && bugPath170 != null && myloc.distanceSquaredTo(bugPath170) <= 2) {
                Direction dir = myloc.directionTo(bugPath170);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 169 && bugPath169 != null && myloc.distanceSquaredTo(bugPath169) <= 2) {
                Direction dir = myloc.directionTo(bugPath169);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 168 && bugPath168 != null && myloc.distanceSquaredTo(bugPath168) <= 2) {
                Direction dir = myloc.directionTo(bugPath168);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 167 && bugPath167 != null && myloc.distanceSquaredTo(bugPath167) <= 2) {
                Direction dir = myloc.directionTo(bugPath167);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 166 && bugPath166 != null && myloc.distanceSquaredTo(bugPath166) <= 2) {
                Direction dir = myloc.directionTo(bugPath166);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 165 && bugPath165 != null && myloc.distanceSquaredTo(bugPath165) <= 2) {
                Direction dir = myloc.directionTo(bugPath165);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 164 && bugPath164 != null && myloc.distanceSquaredTo(bugPath164) <= 2) {
                Direction dir = myloc.directionTo(bugPath164);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 163 && bugPath163 != null && myloc.distanceSquaredTo(bugPath163) <= 2) {
                Direction dir = myloc.directionTo(bugPath163);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 162 && bugPath162 != null && myloc.distanceSquaredTo(bugPath162) <= 2) {
                Direction dir = myloc.directionTo(bugPath162);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 161 && bugPath161 != null && myloc.distanceSquaredTo(bugPath161) <= 2) {
                Direction dir = myloc.directionTo(bugPath161);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 160 && bugPath160 != null && myloc.distanceSquaredTo(bugPath160) <= 2) {
                Direction dir = myloc.directionTo(bugPath160);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 159 && bugPath159 != null && myloc.distanceSquaredTo(bugPath159) <= 2) {
                Direction dir = myloc.directionTo(bugPath159);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 158 && bugPath158 != null && myloc.distanceSquaredTo(bugPath158) <= 2) {
                Direction dir = myloc.directionTo(bugPath158);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 157 && bugPath157 != null && myloc.distanceSquaredTo(bugPath157) <= 2) {
                Direction dir = myloc.directionTo(bugPath157);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 156 && bugPath156 != null && myloc.distanceSquaredTo(bugPath156) <= 2) {
                Direction dir = myloc.directionTo(bugPath156);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 155 && bugPath155 != null && myloc.distanceSquaredTo(bugPath155) <= 2) {
                Direction dir = myloc.directionTo(bugPath155);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 154 && bugPath154 != null && myloc.distanceSquaredTo(bugPath154) <= 2) {
                Direction dir = myloc.directionTo(bugPath154);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 153 && bugPath153 != null && myloc.distanceSquaredTo(bugPath153) <= 2) {
                Direction dir = myloc.directionTo(bugPath153);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 152 && bugPath152 != null && myloc.distanceSquaredTo(bugPath152) <= 2) {
                Direction dir = myloc.directionTo(bugPath152);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 151 && bugPath151 != null && myloc.distanceSquaredTo(bugPath151) <= 2) {
                Direction dir = myloc.directionTo(bugPath151);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 150 && bugPath150 != null && myloc.distanceSquaredTo(bugPath150) <= 2) {
                Direction dir = myloc.directionTo(bugPath150);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 149 && bugPath149 != null && myloc.distanceSquaredTo(bugPath149) <= 2) {
                Direction dir = myloc.directionTo(bugPath149);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 148 && bugPath148 != null && myloc.distanceSquaredTo(bugPath148) <= 2) {
                Direction dir = myloc.directionTo(bugPath148);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 147 && bugPath147 != null && myloc.distanceSquaredTo(bugPath147) <= 2) {
                Direction dir = myloc.directionTo(bugPath147);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 146 && bugPath146 != null && myloc.distanceSquaredTo(bugPath146) <= 2) {
                Direction dir = myloc.directionTo(bugPath146);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 145 && bugPath145 != null && myloc.distanceSquaredTo(bugPath145) <= 2) {
                Direction dir = myloc.directionTo(bugPath145);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 144 && bugPath144 != null && myloc.distanceSquaredTo(bugPath144) <= 2) {
                Direction dir = myloc.directionTo(bugPath144);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 143 && bugPath143 != null && myloc.distanceSquaredTo(bugPath143) <= 2) {
                Direction dir = myloc.directionTo(bugPath143);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 142 && bugPath142 != null && myloc.distanceSquaredTo(bugPath142) <= 2) {
                Direction dir = myloc.directionTo(bugPath142);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 141 && bugPath141 != null && myloc.distanceSquaredTo(bugPath141) <= 2) {
                Direction dir = myloc.directionTo(bugPath141);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 140 && bugPath140 != null && myloc.distanceSquaredTo(bugPath140) <= 2) {
                Direction dir = myloc.directionTo(bugPath140);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 139 && bugPath139 != null && myloc.distanceSquaredTo(bugPath139) <= 2) {
                Direction dir = myloc.directionTo(bugPath139);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 138 && bugPath138 != null && myloc.distanceSquaredTo(bugPath138) <= 2) {
                Direction dir = myloc.directionTo(bugPath138);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 137 && bugPath137 != null && myloc.distanceSquaredTo(bugPath137) <= 2) {
                Direction dir = myloc.directionTo(bugPath137);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 136 && bugPath136 != null && myloc.distanceSquaredTo(bugPath136) <= 2) {
                Direction dir = myloc.directionTo(bugPath136);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 135 && bugPath135 != null && myloc.distanceSquaredTo(bugPath135) <= 2) {
                Direction dir = myloc.directionTo(bugPath135);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 134 && bugPath134 != null && myloc.distanceSquaredTo(bugPath134) <= 2) {
                Direction dir = myloc.directionTo(bugPath134);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 133 && bugPath133 != null && myloc.distanceSquaredTo(bugPath133) <= 2) {
                Direction dir = myloc.directionTo(bugPath133);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 132 && bugPath132 != null && myloc.distanceSquaredTo(bugPath132) <= 2) {
                Direction dir = myloc.directionTo(bugPath132);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 131 && bugPath131 != null && myloc.distanceSquaredTo(bugPath131) <= 2) {
                Direction dir = myloc.directionTo(bugPath131);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 130 && bugPath130 != null && myloc.distanceSquaredTo(bugPath130) <= 2) {
                Direction dir = myloc.directionTo(bugPath130);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 129 && bugPath129 != null && myloc.distanceSquaredTo(bugPath129) <= 2) {
                Direction dir = myloc.directionTo(bugPath129);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 128 && bugPath128 != null && myloc.distanceSquaredTo(bugPath128) <= 2) {
                Direction dir = myloc.directionTo(bugPath128);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 127 && bugPath127 != null && myloc.distanceSquaredTo(bugPath127) <= 2) {
                Direction dir = myloc.directionTo(bugPath127);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 126 && bugPath126 != null && myloc.distanceSquaredTo(bugPath126) <= 2) {
                Direction dir = myloc.directionTo(bugPath126);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 125 && bugPath125 != null && myloc.distanceSquaredTo(bugPath125) <= 2) {
                Direction dir = myloc.directionTo(bugPath125);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 124 && bugPath124 != null && myloc.distanceSquaredTo(bugPath124) <= 2) {
                Direction dir = myloc.directionTo(bugPath124);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 123 && bugPath123 != null && myloc.distanceSquaredTo(bugPath123) <= 2) {
                Direction dir = myloc.directionTo(bugPath123);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 122 && bugPath122 != null && myloc.distanceSquaredTo(bugPath122) <= 2) {
                Direction dir = myloc.directionTo(bugPath122);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 121 && bugPath121 != null && myloc.distanceSquaredTo(bugPath121) <= 2) {
                Direction dir = myloc.directionTo(bugPath121);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 120 && bugPath120 != null && myloc.distanceSquaredTo(bugPath120) <= 2) {
                Direction dir = myloc.directionTo(bugPath120);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 119 && bugPath119 != null && myloc.distanceSquaredTo(bugPath119) <= 2) {
                Direction dir = myloc.directionTo(bugPath119);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 118 && bugPath118 != null && myloc.distanceSquaredTo(bugPath118) <= 2) {
                Direction dir = myloc.directionTo(bugPath118);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 117 && bugPath117 != null && myloc.distanceSquaredTo(bugPath117) <= 2) {
                Direction dir = myloc.directionTo(bugPath117);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 116 && bugPath116 != null && myloc.distanceSquaredTo(bugPath116) <= 2) {
                Direction dir = myloc.directionTo(bugPath116);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 115 && bugPath115 != null && myloc.distanceSquaredTo(bugPath115) <= 2) {
                Direction dir = myloc.directionTo(bugPath115);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 114 && bugPath114 != null && myloc.distanceSquaredTo(bugPath114) <= 2) {
                Direction dir = myloc.directionTo(bugPath114);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 113 && bugPath113 != null && myloc.distanceSquaredTo(bugPath113) <= 2) {
                Direction dir = myloc.directionTo(bugPath113);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 112 && bugPath112 != null && myloc.distanceSquaredTo(bugPath112) <= 2) {
                Direction dir = myloc.directionTo(bugPath112);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 111 && bugPath111 != null && myloc.distanceSquaredTo(bugPath111) <= 2) {
                Direction dir = myloc.directionTo(bugPath111);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 110 && bugPath110 != null && myloc.distanceSquaredTo(bugPath110) <= 2) {
                Direction dir = myloc.directionTo(bugPath110);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 109 && bugPath109 != null && myloc.distanceSquaredTo(bugPath109) <= 2) {
                Direction dir = myloc.directionTo(bugPath109);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 108 && bugPath108 != null && myloc.distanceSquaredTo(bugPath108) <= 2) {
                Direction dir = myloc.directionTo(bugPath108);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 107 && bugPath107 != null && myloc.distanceSquaredTo(bugPath107) <= 2) {
                Direction dir = myloc.directionTo(bugPath107);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 106 && bugPath106 != null && myloc.distanceSquaredTo(bugPath106) <= 2) {
                Direction dir = myloc.directionTo(bugPath106);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 105 && bugPath105 != null && myloc.distanceSquaredTo(bugPath105) <= 2) {
                Direction dir = myloc.directionTo(bugPath105);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 104 && bugPath104 != null && myloc.distanceSquaredTo(bugPath104) <= 2) {
                Direction dir = myloc.directionTo(bugPath104);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 103 && bugPath103 != null && myloc.distanceSquaredTo(bugPath103) <= 2) {
                Direction dir = myloc.directionTo(bugPath103);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 102 && bugPath102 != null && myloc.distanceSquaredTo(bugPath102) <= 2) {
                Direction dir = myloc.directionTo(bugPath102);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 101 && bugPath101 != null && myloc.distanceSquaredTo(bugPath101) <= 2) {
                Direction dir = myloc.directionTo(bugPath101);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 100 && bugPath100 != null && myloc.distanceSquaredTo(bugPath100) <= 2) {
                Direction dir = myloc.directionTo(bugPath100);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 99 && bugPath99 != null && myloc.distanceSquaredTo(bugPath99) <= 2) {
                Direction dir = myloc.directionTo(bugPath99);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 98 && bugPath98 != null && myloc.distanceSquaredTo(bugPath98) <= 2) {
                Direction dir = myloc.directionTo(bugPath98);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 97 && bugPath97 != null && myloc.distanceSquaredTo(bugPath97) <= 2) {
                Direction dir = myloc.directionTo(bugPath97);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 96 && bugPath96 != null && myloc.distanceSquaredTo(bugPath96) <= 2) {
                Direction dir = myloc.directionTo(bugPath96);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 95 && bugPath95 != null && myloc.distanceSquaredTo(bugPath95) <= 2) {
                Direction dir = myloc.directionTo(bugPath95);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 94 && bugPath94 != null && myloc.distanceSquaredTo(bugPath94) <= 2) {
                Direction dir = myloc.directionTo(bugPath94);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 93 && bugPath93 != null && myloc.distanceSquaredTo(bugPath93) <= 2) {
                Direction dir = myloc.directionTo(bugPath93);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 92 && bugPath92 != null && myloc.distanceSquaredTo(bugPath92) <= 2) {
                Direction dir = myloc.directionTo(bugPath92);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 91 && bugPath91 != null && myloc.distanceSquaredTo(bugPath91) <= 2) {
                Direction dir = myloc.directionTo(bugPath91);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 90 && bugPath90 != null && myloc.distanceSquaredTo(bugPath90) <= 2) {
                Direction dir = myloc.directionTo(bugPath90);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 89 && bugPath89 != null && myloc.distanceSquaredTo(bugPath89) <= 2) {
                Direction dir = myloc.directionTo(bugPath89);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 88 && bugPath88 != null && myloc.distanceSquaredTo(bugPath88) <= 2) {
                Direction dir = myloc.directionTo(bugPath88);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 87 && bugPath87 != null && myloc.distanceSquaredTo(bugPath87) <= 2) {
                Direction dir = myloc.directionTo(bugPath87);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 86 && bugPath86 != null && myloc.distanceSquaredTo(bugPath86) <= 2) {
                Direction dir = myloc.directionTo(bugPath86);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 85 && bugPath85 != null && myloc.distanceSquaredTo(bugPath85) <= 2) {
                Direction dir = myloc.directionTo(bugPath85);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 84 && bugPath84 != null && myloc.distanceSquaredTo(bugPath84) <= 2) {
                Direction dir = myloc.directionTo(bugPath84);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 83 && bugPath83 != null && myloc.distanceSquaredTo(bugPath83) <= 2) {
                Direction dir = myloc.directionTo(bugPath83);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 82 && bugPath82 != null && myloc.distanceSquaredTo(bugPath82) <= 2) {
                Direction dir = myloc.directionTo(bugPath82);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 81 && bugPath81 != null && myloc.distanceSquaredTo(bugPath81) <= 2) {
                Direction dir = myloc.directionTo(bugPath81);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 80 && bugPath80 != null && myloc.distanceSquaredTo(bugPath80) <= 2) {
                Direction dir = myloc.directionTo(bugPath80);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 79 && bugPath79 != null && myloc.distanceSquaredTo(bugPath79) <= 2) {
                Direction dir = myloc.directionTo(bugPath79);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 78 && bugPath78 != null && myloc.distanceSquaredTo(bugPath78) <= 2) {
                Direction dir = myloc.directionTo(bugPath78);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 77 && bugPath77 != null && myloc.distanceSquaredTo(bugPath77) <= 2) {
                Direction dir = myloc.directionTo(bugPath77);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 76 && bugPath76 != null && myloc.distanceSquaredTo(bugPath76) <= 2) {
                Direction dir = myloc.directionTo(bugPath76);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 75 && bugPath75 != null && myloc.distanceSquaredTo(bugPath75) <= 2) {
                Direction dir = myloc.directionTo(bugPath75);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 74 && bugPath74 != null && myloc.distanceSquaredTo(bugPath74) <= 2) {
                Direction dir = myloc.directionTo(bugPath74);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 73 && bugPath73 != null && myloc.distanceSquaredTo(bugPath73) <= 2) {
                Direction dir = myloc.directionTo(bugPath73);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 72 && bugPath72 != null && myloc.distanceSquaredTo(bugPath72) <= 2) {
                Direction dir = myloc.directionTo(bugPath72);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 71 && bugPath71 != null && myloc.distanceSquaredTo(bugPath71) <= 2) {
                Direction dir = myloc.directionTo(bugPath71);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 70 && bugPath70 != null && myloc.distanceSquaredTo(bugPath70) <= 2) {
                Direction dir = myloc.directionTo(bugPath70);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 69 && bugPath69 != null && myloc.distanceSquaredTo(bugPath69) <= 2) {
                Direction dir = myloc.directionTo(bugPath69);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 68 && bugPath68 != null && myloc.distanceSquaredTo(bugPath68) <= 2) {
                Direction dir = myloc.directionTo(bugPath68);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 67 && bugPath67 != null && myloc.distanceSquaredTo(bugPath67) <= 2) {
                Direction dir = myloc.directionTo(bugPath67);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 66 && bugPath66 != null && myloc.distanceSquaredTo(bugPath66) <= 2) {
                Direction dir = myloc.directionTo(bugPath66);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 65 && bugPath65 != null && myloc.distanceSquaredTo(bugPath65) <= 2) {
                Direction dir = myloc.directionTo(bugPath65);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 64 && bugPath64 != null && myloc.distanceSquaredTo(bugPath64) <= 2) {
                Direction dir = myloc.directionTo(bugPath64);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 63 && bugPath63 != null && myloc.distanceSquaredTo(bugPath63) <= 2) {
                Direction dir = myloc.directionTo(bugPath63);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 62 && bugPath62 != null && myloc.distanceSquaredTo(bugPath62) <= 2) {
                Direction dir = myloc.directionTo(bugPath62);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 61 && bugPath61 != null && myloc.distanceSquaredTo(bugPath61) <= 2) {
                Direction dir = myloc.directionTo(bugPath61);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 60 && bugPath60 != null && myloc.distanceSquaredTo(bugPath60) <= 2) {
                Direction dir = myloc.directionTo(bugPath60);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 59 && bugPath59 != null && myloc.distanceSquaredTo(bugPath59) <= 2) {
                Direction dir = myloc.directionTo(bugPath59);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 58 && bugPath58 != null && myloc.distanceSquaredTo(bugPath58) <= 2) {
                Direction dir = myloc.directionTo(bugPath58);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 57 && bugPath57 != null && myloc.distanceSquaredTo(bugPath57) <= 2) {
                Direction dir = myloc.directionTo(bugPath57);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 56 && bugPath56 != null && myloc.distanceSquaredTo(bugPath56) <= 2) {
                Direction dir = myloc.directionTo(bugPath56);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 55 && bugPath55 != null && myloc.distanceSquaredTo(bugPath55) <= 2) {
                Direction dir = myloc.directionTo(bugPath55);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 54 && bugPath54 != null && myloc.distanceSquaredTo(bugPath54) <= 2) {
                Direction dir = myloc.directionTo(bugPath54);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 53 && bugPath53 != null && myloc.distanceSquaredTo(bugPath53) <= 2) {
                Direction dir = myloc.directionTo(bugPath53);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 52 && bugPath52 != null && myloc.distanceSquaredTo(bugPath52) <= 2) {
                Direction dir = myloc.directionTo(bugPath52);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 51 && bugPath51 != null && myloc.distanceSquaredTo(bugPath51) <= 2) {
                Direction dir = myloc.directionTo(bugPath51);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 50 && bugPath50 != null && myloc.distanceSquaredTo(bugPath50) <= 2) {
                Direction dir = myloc.directionTo(bugPath50);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 49 && bugPath49 != null && myloc.distanceSquaredTo(bugPath49) <= 2) {
                Direction dir = myloc.directionTo(bugPath49);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 48 && bugPath48 != null && myloc.distanceSquaredTo(bugPath48) <= 2) {
                Direction dir = myloc.directionTo(bugPath48);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 47 && bugPath47 != null && myloc.distanceSquaredTo(bugPath47) <= 2) {
                Direction dir = myloc.directionTo(bugPath47);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 46 && bugPath46 != null && myloc.distanceSquaredTo(bugPath46) <= 2) {
                Direction dir = myloc.directionTo(bugPath46);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 45 && bugPath45 != null && myloc.distanceSquaredTo(bugPath45) <= 2) {
                Direction dir = myloc.directionTo(bugPath45);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 44 && bugPath44 != null && myloc.distanceSquaredTo(bugPath44) <= 2) {
                Direction dir = myloc.directionTo(bugPath44);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 43 && bugPath43 != null && myloc.distanceSquaredTo(bugPath43) <= 2) {
                Direction dir = myloc.directionTo(bugPath43);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 42 && bugPath42 != null && myloc.distanceSquaredTo(bugPath42) <= 2) {
                Direction dir = myloc.directionTo(bugPath42);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 41 && bugPath41 != null && myloc.distanceSquaredTo(bugPath41) <= 2) {
                Direction dir = myloc.directionTo(bugPath41);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 40 && bugPath40 != null && myloc.distanceSquaredTo(bugPath40) <= 2) {
                Direction dir = myloc.directionTo(bugPath40);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 39 && bugPath39 != null && myloc.distanceSquaredTo(bugPath39) <= 2) {
                Direction dir = myloc.directionTo(bugPath39);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 38 && bugPath38 != null && myloc.distanceSquaredTo(bugPath38) <= 2) {
                Direction dir = myloc.directionTo(bugPath38);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 37 && bugPath37 != null && myloc.distanceSquaredTo(bugPath37) <= 2) {
                Direction dir = myloc.directionTo(bugPath37);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 36 && bugPath36 != null && myloc.distanceSquaredTo(bugPath36) <= 2) {
                Direction dir = myloc.directionTo(bugPath36);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 35 && bugPath35 != null && myloc.distanceSquaredTo(bugPath35) <= 2) {
                Direction dir = myloc.directionTo(bugPath35);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 34 && bugPath34 != null && myloc.distanceSquaredTo(bugPath34) <= 2) {
                Direction dir = myloc.directionTo(bugPath34);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 33 && bugPath33 != null && myloc.distanceSquaredTo(bugPath33) <= 2) {
                Direction dir = myloc.directionTo(bugPath33);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 32 && bugPath32 != null && myloc.distanceSquaredTo(bugPath32) <= 2) {
                Direction dir = myloc.directionTo(bugPath32);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 31 && bugPath31 != null && myloc.distanceSquaredTo(bugPath31) <= 2) {
                Direction dir = myloc.directionTo(bugPath31);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 30 && bugPath30 != null && myloc.distanceSquaredTo(bugPath30) <= 2) {
                Direction dir = myloc.directionTo(bugPath30);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 29 && bugPath29 != null && myloc.distanceSquaredTo(bugPath29) <= 2) {
                Direction dir = myloc.directionTo(bugPath29);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 28 && bugPath28 != null && myloc.distanceSquaredTo(bugPath28) <= 2) {
                Direction dir = myloc.directionTo(bugPath28);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 27 && bugPath27 != null && myloc.distanceSquaredTo(bugPath27) <= 2) {
                Direction dir = myloc.directionTo(bugPath27);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 26 && bugPath26 != null && myloc.distanceSquaredTo(bugPath26) <= 2) {
                Direction dir = myloc.directionTo(bugPath26);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 25 && bugPath25 != null && myloc.distanceSquaredTo(bugPath25) <= 2) {
                Direction dir = myloc.directionTo(bugPath25);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 24 && bugPath24 != null && myloc.distanceSquaredTo(bugPath24) <= 2) {
                Direction dir = myloc.directionTo(bugPath24);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 23 && bugPath23 != null && myloc.distanceSquaredTo(bugPath23) <= 2) {
                Direction dir = myloc.directionTo(bugPath23);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 22 && bugPath22 != null && myloc.distanceSquaredTo(bugPath22) <= 2) {
                Direction dir = myloc.directionTo(bugPath22);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 21 && bugPath21 != null && myloc.distanceSquaredTo(bugPath21) <= 2) {
                Direction dir = myloc.directionTo(bugPath21);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 20 && bugPath20 != null && myloc.distanceSquaredTo(bugPath20) <= 2) {
                Direction dir = myloc.directionTo(bugPath20);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 19 && bugPath19 != null && myloc.distanceSquaredTo(bugPath19) <= 2) {
                Direction dir = myloc.directionTo(bugPath19);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 18 && bugPath18 != null && myloc.distanceSquaredTo(bugPath18) <= 2) {
                Direction dir = myloc.directionTo(bugPath18);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 17 && bugPath17 != null && myloc.distanceSquaredTo(bugPath17) <= 2) {
                Direction dir = myloc.directionTo(bugPath17);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 16 && bugPath16 != null && myloc.distanceSquaredTo(bugPath16) <= 2) {
                Direction dir = myloc.directionTo(bugPath16);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 15 && bugPath15 != null && myloc.distanceSquaredTo(bugPath15) <= 2) {
                Direction dir = myloc.directionTo(bugPath15);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 14 && bugPath14 != null && myloc.distanceSquaredTo(bugPath14) <= 2) {
                Direction dir = myloc.directionTo(bugPath14);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 13 && bugPath13 != null && myloc.distanceSquaredTo(bugPath13) <= 2) {
                Direction dir = myloc.directionTo(bugPath13);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 12 && bugPath12 != null && myloc.distanceSquaredTo(bugPath12) <= 2) {
                Direction dir = myloc.directionTo(bugPath12);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 11 && bugPath11 != null && myloc.distanceSquaredTo(bugPath11) <= 2) {
                Direction dir = myloc.directionTo(bugPath11);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 10 && bugPath10 != null && myloc.distanceSquaredTo(bugPath10) <= 2) {
                Direction dir = myloc.directionTo(bugPath10);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 9 && bugPath9 != null && myloc.distanceSquaredTo(bugPath9) <= 2) {
                Direction dir = myloc.directionTo(bugPath9);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 8 && bugPath8 != null && myloc.distanceSquaredTo(bugPath8) <= 2) {
                Direction dir = myloc.directionTo(bugPath8);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 7 && bugPath7 != null && myloc.distanceSquaredTo(bugPath7) <= 2) {
                Direction dir = myloc.directionTo(bugPath7);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 6 && bugPath6 != null && myloc.distanceSquaredTo(bugPath6) <= 2) {
                Direction dir = myloc.directionTo(bugPath6);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 5 && bugPath5 != null && myloc.distanceSquaredTo(bugPath5) <= 2) {
                Direction dir = myloc.directionTo(bugPath5);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 4 && bugPath4 != null && myloc.distanceSquaredTo(bugPath4) <= 2) {
                Direction dir = myloc.directionTo(bugPath4);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 3 && bugPath3 != null && myloc.distanceSquaredTo(bugPath3) <= 2) {
                Direction dir = myloc.directionTo(bugPath3);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 2 && bugPath2 != null && myloc.distanceSquaredTo(bugPath2) <= 2) {
                Direction dir = myloc.directionTo(bugPath2);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 1 && bugPath1 != null && myloc.distanceSquaredTo(bugPath1) <= 2) {
                Direction dir = myloc.directionTo(bugPath1);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            

            if(pathLength > 0 && bugPath0 != null && myloc.distanceSquaredTo(bugPath0) <= 2) {
                Direction dir = myloc.directionTo(bugPath0);
                if(rc.canMove(dir)) {
                    move(dir);
                    break findNextBugPosition;
                }
            }
            
        }

        
    }

    public static void greedy() throws GameActionException {
        
        // TODO: Utilize codegen here:
        // Make two nested switch(dx), switch(dy) for currentBugPosition


        MapInfo current_mi = rc.senseMapInfo(currentBugPosition);

        boolean dirt = current_mi.isDirt(); // Prefer non dirt

        int closestDist = currentBugPosition.distanceSquaredTo(currentTarget);
        MapLocation bestLoc = currentBugPosition;

        // This finishes the simulation if next currentBugPosition can be outside of vision range
        // TODO: Update vision radius if needed
        // Testing required
        if(currentBugPosition.distanceSquaredTo(myloc) > 10) {
            doneSimulating = true;
            return;
        }
        // Looping over all directions is kind of not great.
        
        {
            MapLocation newLoc = currentBugPosition.add(Direction.NORTH);
            if (newLoc.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                if (canMove(newLoc) || newLoc.equals(currentTarget)) {
                    int d = newLoc.distanceSquaredTo(currentTarget);
                    boolean shouldUpdate = d < closestDist 
                                        || (d == closestDist && !current_mi.isDirt() && dirt);
                    if (shouldUpdate) {
                        closestDist = d;
                        dirt = current_mi.isDirt();
                        bestLoc = newLoc;
                    }
                }
            }
        }
        
        {
            MapLocation newLoc = currentBugPosition.add(Direction.NORTHEAST);
            if (newLoc.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                if (canMove(newLoc) || newLoc.equals(currentTarget)) {
                    int d = newLoc.distanceSquaredTo(currentTarget);
                    boolean shouldUpdate = d < closestDist 
                                        || (d == closestDist && !current_mi.isDirt() && dirt);
                    if (shouldUpdate) {
                        closestDist = d;
                        dirt = current_mi.isDirt();
                        bestLoc = newLoc;
                    }
                }
            }
        }
        
        {
            MapLocation newLoc = currentBugPosition.add(Direction.EAST);
            if (newLoc.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                if (canMove(newLoc) || newLoc.equals(currentTarget)) {
                    int d = newLoc.distanceSquaredTo(currentTarget);
                    boolean shouldUpdate = d < closestDist 
                                        || (d == closestDist && !current_mi.isDirt() && dirt);
                    if (shouldUpdate) {
                        closestDist = d;
                        dirt = current_mi.isDirt();
                        bestLoc = newLoc;
                    }
                }
            }
        }
        
        {
            MapLocation newLoc = currentBugPosition.add(Direction.SOUTHEAST);
            if (newLoc.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                if (canMove(newLoc) || newLoc.equals(currentTarget)) {
                    int d = newLoc.distanceSquaredTo(currentTarget);
                    boolean shouldUpdate = d < closestDist 
                                        || (d == closestDist && !current_mi.isDirt() && dirt);
                    if (shouldUpdate) {
                        closestDist = d;
                        dirt = current_mi.isDirt();
                        bestLoc = newLoc;
                    }
                }
            }
        }
        
        {
            MapLocation newLoc = currentBugPosition.add(Direction.SOUTH);
            if (newLoc.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                if (canMove(newLoc) || newLoc.equals(currentTarget)) {
                    int d = newLoc.distanceSquaredTo(currentTarget);
                    boolean shouldUpdate = d < closestDist 
                                        || (d == closestDist && !current_mi.isDirt() && dirt);
                    if (shouldUpdate) {
                        closestDist = d;
                        dirt = current_mi.isDirt();
                        bestLoc = newLoc;
                    }
                }
            }
        }
        
        {
            MapLocation newLoc = currentBugPosition.add(Direction.SOUTHWEST);
            if (newLoc.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                if (canMove(newLoc) || newLoc.equals(currentTarget)) {
                    int d = newLoc.distanceSquaredTo(currentTarget);
                    boolean shouldUpdate = d < closestDist 
                                        || (d == closestDist && !current_mi.isDirt() && dirt);
                    if (shouldUpdate) {
                        closestDist = d;
                        dirt = current_mi.isDirt();
                        bestLoc = newLoc;
                    }
                }
            }
        }
        
        {
            MapLocation newLoc = currentBugPosition.add(Direction.WEST);
            if (newLoc.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                if (canMove(newLoc) || newLoc.equals(currentTarget)) {
                    int d = newLoc.distanceSquaredTo(currentTarget);
                    boolean shouldUpdate = d < closestDist 
                                        || (d == closestDist && !current_mi.isDirt() && dirt);
                    if (shouldUpdate) {
                        closestDist = d;
                        dirt = current_mi.isDirt();
                        bestLoc = newLoc;
                    }
                }
            }
        }
        
        {
            MapLocation newLoc = currentBugPosition.add(Direction.NORTHWEST);
            if (newLoc.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                if (canMove(newLoc) || newLoc.equals(currentTarget)) {
                    int d = newLoc.distanceSquaredTo(currentTarget);
                    boolean shouldUpdate = d < closestDist 
                                        || (d == closestDist && !current_mi.isDirt() && dirt);
                    if (shouldUpdate) {
                        closestDist = d;
                        dirt = current_mi.isDirt();
                        bestLoc = newLoc;
                    }
                }
            }
        }
        
        {
            MapLocation newLoc = currentBugPosition.add(Direction.CENTER);
            if (newLoc.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                if (canMove(newLoc) || newLoc.equals(currentTarget)) {
                    int d = newLoc.distanceSquaredTo(currentTarget);
                    boolean shouldUpdate = d < closestDist 
                                        || (d == closestDist && !current_mi.isDirt() && dirt);
                    if (shouldUpdate) {
                        closestDist = d;
                        dirt = current_mi.isDirt();
                        bestLoc = newLoc;
                    }
                }
            }
        }
        

        if (!bestLoc.equals(currentBugPosition)) {
            currentBugPosition = bestLoc;
            return;
        } else {
            bestBugDist = currentBugPosition.distanceSquaredTo(currentTarget);
            currentBugDirection = currentBugPosition.directionTo(currentTarget);
            assert(!currentBugDirection.equals(Direction.CENTER));
            shouldBug = true;
            return;
        }
    }

    public static void bug() throws GameActionException {
        if (useHeuristicTurnDirection) {
            useHeuristicTurnDirection = false;
            Direction dirL = currentBugDirection;

            // Rotate left until we find feasible move
            findLeft: {
            
                if (canMove(currentBugPosition.add(dirL))) break findLeft;
                dirL = dirL.rotateLeft();
            
                if (canMove(currentBugPosition.add(dirL))) break findLeft;
                dirL = dirL.rotateLeft();
            
                if (canMove(currentBugPosition.add(dirL))) break findLeft;
                dirL = dirL.rotateLeft();
            
                if (canMove(currentBugPosition.add(dirL))) break findLeft;
                dirL = dirL.rotateLeft();
            
                if (canMove(currentBugPosition.add(dirL))) break findLeft;
                dirL = dirL.rotateLeft();
            
                if (canMove(currentBugPosition.add(dirL))) break findLeft;
                dirL = dirL.rotateLeft();
            
                if (canMove(currentBugPosition.add(dirL))) break findLeft;
                dirL = dirL.rotateLeft();
            
                if (canMove(currentBugPosition.add(dirL))) break findLeft;
                dirL = dirL.rotateLeft();
            
            }

            // Rotate right until we find feasible move
            Direction dirR = currentBugDirection;
            findRight: {
            
                if (canMove(currentBugPosition.add(dirR))) break findRight;
                dirR = dirL.rotateRight();
            
                if (canMove(currentBugPosition.add(dirR))) break findRight;
                dirR = dirL.rotateRight();
            
                if (canMove(currentBugPosition.add(dirR))) break findRight;
                dirR = dirL.rotateRight();
            
                if (canMove(currentBugPosition.add(dirR))) break findRight;
                dirR = dirL.rotateRight();
            
                if (canMove(currentBugPosition.add(dirR))) break findRight;
                dirR = dirL.rotateRight();
            
                if (canMove(currentBugPosition.add(dirR))) break findRight;
                dirR = dirL.rotateRight();
            
                if (canMove(currentBugPosition.add(dirR))) break findRight;
                dirR = dirL.rotateRight();
            
                if (canMove(currentBugPosition.add(dirR))) break findRight;
                dirR = dirL.rotateRight();
            
            }

            // Check which results in a location closer to the target
            MapLocation locL = currentBugPosition.add(dirL);
            MapLocation locR = currentBugPosition.add(dirR);
            int lDist = currentTarget.distanceSquaredTo(locL);
            int rDist = currentTarget.distanceSquaredTo(locR);

            // TODO: should we set currentBugDirection in here?
            if (lDist < rDist) {
                clockwise = false;
            } else {
                clockwise = true;
            }
        }

        // Try the first direction
        MapLocation currentLoc = null, newLoc = currentBugPosition.add(currentBugDirection);
        if (newLoc.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) { // TODO: Update to GameConstant
            if (rc.onTheMap(newLoc)) {
                if (canMove(newLoc)) {
                    currentLoc = newLoc;
                }
            }
        } else {
            // We're starting to consider locations out of vision range,
            // We must halt to prevent wrong decisions.
            doneSimulating = true;
            return;
        }

        if (currentLoc == null) {
            

            if (clockwise) {
                
            leftLoop: {
                
                newLoc = currentBugPosition.add(currentBugDirection.rotateRight());
                if (newLoc.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) { // TODO: Update to GameConstant
                    if (rc.onTheMap(newLoc)) {
                        if (canMove(newLoc)) {
                            currentLoc = newLoc;
                            break leftLoop;
                        }
                    } else {
                        clockwise = false;
                        return;
                    } 
                } else {
                    // We're starting to consider locations out of vision range,
                    // We must halt to prevent wrong decisions.
                    // TODO: We should be able to exit earlier than here
                    doneSimulating = true;
                    return;
                }

                currentBugDirection = currentBugDirection.rotateRight();
                
                newLoc = currentBugPosition.add(currentBugDirection.rotateRight());
                if (newLoc.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) { // TODO: Update to GameConstant
                    if (rc.onTheMap(newLoc)) {
                        if (canMove(newLoc)) {
                            currentLoc = newLoc;
                            break leftLoop;
                        }
                    } else {
                        clockwise = false;
                        return;
                    } 
                } else {
                    // We're starting to consider locations out of vision range,
                    // We must halt to prevent wrong decisions.
                    // TODO: We should be able to exit earlier than here
                    doneSimulating = true;
                    return;
                }

                currentBugDirection = currentBugDirection.rotateRight();
                
                newLoc = currentBugPosition.add(currentBugDirection.rotateRight());
                if (newLoc.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) { // TODO: Update to GameConstant
                    if (rc.onTheMap(newLoc)) {
                        if (canMove(newLoc)) {
                            currentLoc = newLoc;
                            break leftLoop;
                        }
                    } else {
                        clockwise = false;
                        return;
                    } 
                } else {
                    // We're starting to consider locations out of vision range,
                    // We must halt to prevent wrong decisions.
                    // TODO: We should be able to exit earlier than here
                    doneSimulating = true;
                    return;
                }

                currentBugDirection = currentBugDirection.rotateRight();
                
                newLoc = currentBugPosition.add(currentBugDirection.rotateRight());
                if (newLoc.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) { // TODO: Update to GameConstant
                    if (rc.onTheMap(newLoc)) {
                        if (canMove(newLoc)) {
                            currentLoc = newLoc;
                            break leftLoop;
                        }
                    } else {
                        clockwise = false;
                        return;
                    } 
                } else {
                    // We're starting to consider locations out of vision range,
                    // We must halt to prevent wrong decisions.
                    // TODO: We should be able to exit earlier than here
                    doneSimulating = true;
                    return;
                }

                currentBugDirection = currentBugDirection.rotateRight();
                
                newLoc = currentBugPosition.add(currentBugDirection.rotateRight());
                if (newLoc.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) { // TODO: Update to GameConstant
                    if (rc.onTheMap(newLoc)) {
                        if (canMove(newLoc)) {
                            currentLoc = newLoc;
                            break leftLoop;
                        }
                    } else {
                        clockwise = false;
                        return;
                    } 
                } else {
                    // We're starting to consider locations out of vision range,
                    // We must halt to prevent wrong decisions.
                    // TODO: We should be able to exit earlier than here
                    doneSimulating = true;
                    return;
                }

                currentBugDirection = currentBugDirection.rotateRight();
                
                newLoc = currentBugPosition.add(currentBugDirection.rotateRight());
                if (newLoc.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) { // TODO: Update to GameConstant
                    if (rc.onTheMap(newLoc)) {
                        if (canMove(newLoc)) {
                            currentLoc = newLoc;
                            break leftLoop;
                        }
                    } else {
                        clockwise = false;
                        return;
                    } 
                } else {
                    // We're starting to consider locations out of vision range,
                    // We must halt to prevent wrong decisions.
                    // TODO: We should be able to exit earlier than here
                    doneSimulating = true;
                    return;
                }

                currentBugDirection = currentBugDirection.rotateRight();
                
                newLoc = currentBugPosition.add(currentBugDirection.rotateRight());
                if (newLoc.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) { // TODO: Update to GameConstant
                    if (rc.onTheMap(newLoc)) {
                        if (canMove(newLoc)) {
                            currentLoc = newLoc;
                            break leftLoop;
                        }
                    } else {
                        clockwise = false;
                        return;
                    } 
                } else {
                    // We're starting to consider locations out of vision range,
                    // We must halt to prevent wrong decisions.
                    // TODO: We should be able to exit earlier than here
                    doneSimulating = true;
                    return;
                }

                currentBugDirection = currentBugDirection.rotateRight();
                
                newLoc = currentBugPosition.add(currentBugDirection.rotateRight());
                if (newLoc.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) { // TODO: Update to GameConstant
                    if (rc.onTheMap(newLoc)) {
                        if (canMove(newLoc)) {
                            currentLoc = newLoc;
                            break leftLoop;
                        }
                    } else {
                        clockwise = false;
                        return;
                    } 
                } else {
                    // We're starting to consider locations out of vision range,
                    // We must halt to prevent wrong decisions.
                    // TODO: We should be able to exit earlier than here
                    doneSimulating = true;
                    return;
                }

                currentBugDirection = currentBugDirection.rotateRight();
                
            }
            
            } else {
                
            leftLoop: {
                
                newLoc = currentBugPosition.add(currentBugDirection.rotateLeft());
                if (newLoc.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) { // TODO: Update to GameConstant
                    if (rc.onTheMap(newLoc)) {
                        if (canMove(newLoc)) {
                            currentLoc = newLoc;
                            break leftLoop;
                        }
                    } else {
                        clockwise = true;
                        return;
                    } 
                } else {
                    // We're starting to consider locations out of vision range,
                    // We must halt to prevent wrong decisions.
                    // TODO: We should be able to exit earlier than here
                    doneSimulating = true;
                    return;
                }

                currentBugDirection = currentBugDirection.rotateLeft();
                
                newLoc = currentBugPosition.add(currentBugDirection.rotateLeft());
                if (newLoc.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) { // TODO: Update to GameConstant
                    if (rc.onTheMap(newLoc)) {
                        if (canMove(newLoc)) {
                            currentLoc = newLoc;
                            break leftLoop;
                        }
                    } else {
                        clockwise = true;
                        return;
                    } 
                } else {
                    // We're starting to consider locations out of vision range,
                    // We must halt to prevent wrong decisions.
                    // TODO: We should be able to exit earlier than here
                    doneSimulating = true;
                    return;
                }

                currentBugDirection = currentBugDirection.rotateLeft();
                
                newLoc = currentBugPosition.add(currentBugDirection.rotateLeft());
                if (newLoc.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) { // TODO: Update to GameConstant
                    if (rc.onTheMap(newLoc)) {
                        if (canMove(newLoc)) {
                            currentLoc = newLoc;
                            break leftLoop;
                        }
                    } else {
                        clockwise = true;
                        return;
                    } 
                } else {
                    // We're starting to consider locations out of vision range,
                    // We must halt to prevent wrong decisions.
                    // TODO: We should be able to exit earlier than here
                    doneSimulating = true;
                    return;
                }

                currentBugDirection = currentBugDirection.rotateLeft();
                
                newLoc = currentBugPosition.add(currentBugDirection.rotateLeft());
                if (newLoc.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) { // TODO: Update to GameConstant
                    if (rc.onTheMap(newLoc)) {
                        if (canMove(newLoc)) {
                            currentLoc = newLoc;
                            break leftLoop;
                        }
                    } else {
                        clockwise = true;
                        return;
                    } 
                } else {
                    // We're starting to consider locations out of vision range,
                    // We must halt to prevent wrong decisions.
                    // TODO: We should be able to exit earlier than here
                    doneSimulating = true;
                    return;
                }

                currentBugDirection = currentBugDirection.rotateLeft();
                
                newLoc = currentBugPosition.add(currentBugDirection.rotateLeft());
                if (newLoc.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) { // TODO: Update to GameConstant
                    if (rc.onTheMap(newLoc)) {
                        if (canMove(newLoc)) {
                            currentLoc = newLoc;
                            break leftLoop;
                        }
                    } else {
                        clockwise = true;
                        return;
                    } 
                } else {
                    // We're starting to consider locations out of vision range,
                    // We must halt to prevent wrong decisions.
                    // TODO: We should be able to exit earlier than here
                    doneSimulating = true;
                    return;
                }

                currentBugDirection = currentBugDirection.rotateLeft();
                
                newLoc = currentBugPosition.add(currentBugDirection.rotateLeft());
                if (newLoc.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) { // TODO: Update to GameConstant
                    if (rc.onTheMap(newLoc)) {
                        if (canMove(newLoc)) {
                            currentLoc = newLoc;
                            break leftLoop;
                        }
                    } else {
                        clockwise = true;
                        return;
                    } 
                } else {
                    // We're starting to consider locations out of vision range,
                    // We must halt to prevent wrong decisions.
                    // TODO: We should be able to exit earlier than here
                    doneSimulating = true;
                    return;
                }

                currentBugDirection = currentBugDirection.rotateLeft();
                
                newLoc = currentBugPosition.add(currentBugDirection.rotateLeft());
                if (newLoc.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) { // TODO: Update to GameConstant
                    if (rc.onTheMap(newLoc)) {
                        if (canMove(newLoc)) {
                            currentLoc = newLoc;
                            break leftLoop;
                        }
                    } else {
                        clockwise = true;
                        return;
                    } 
                } else {
                    // We're starting to consider locations out of vision range,
                    // We must halt to prevent wrong decisions.
                    // TODO: We should be able to exit earlier than here
                    doneSimulating = true;
                    return;
                }

                currentBugDirection = currentBugDirection.rotateLeft();
                
                newLoc = currentBugPosition.add(currentBugDirection.rotateLeft());
                if (newLoc.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) { // TODO: Update to GameConstant
                    if (rc.onTheMap(newLoc)) {
                        if (canMove(newLoc)) {
                            currentLoc = newLoc;
                            break leftLoop;
                        }
                    } else {
                        clockwise = true;
                        return;
                    } 
                } else {
                    // We're starting to consider locations out of vision range,
                    // We must halt to prevent wrong decisions.
                    // TODO: We should be able to exit earlier than here
                    doneSimulating = true;
                    return;
                }

                currentBugDirection = currentBugDirection.rotateLeft();
                
            }
            
            }
        }

        if (currentLoc != null) {
            currentBugPosition = currentLoc;
            currentBugDirection = clockwise ? currentBugDirection.rotateLeft() : currentBugDirection.rotateRight();
            int d = currentBugPosition.distanceSquaredTo(currentTarget);
            if (d < bestBugDist) shouldBug = false;
        } else {
            System.out.println("Trapped in a box!");
        }
    }

    public static void move(Direction dir) throws GameActionException {
        rc.move(dir);
        MapLocation myloc = rc.getLocation();
        if (myloc.distanceSquaredTo(currentBugPosition) > rc.getType().visionConeRadiusSquared) {
            setCurrentPosition();
        }
    }

    public static boolean canMove(MapLocation loc) throws GameActionException {
        if(!rc.onTheMap(loc)) return false;

        

        
        int dx = loc.x - myloc.x;
        int dy = loc.y - myloc.y;
        switch (dx) {
            case -5:
                switch (dy) {
                    case 0:  return VisionManager.dirtCount19 > 0 ? false : true; // We can change this include moves where we delete the dirt ourselves
                }
                break;
            case -4:
                switch (dy) {
                    case -3:  return VisionManager.dirtCount29 > 0 ? false : true; // We can change this include moves where we delete the dirt ourselves
                    case -2:  return VisionManager.dirtCount30 > 0 ? false : true; // We can change this include moves where we delete the dirt ourselves
                    case -1:  return VisionManager.dirtCount31 > 0 ? false : true; // We can change this include moves where we delete the dirt ourselves
                    case 0:  return VisionManager.dirtCount32 > 0 ? false : true; // We can change this include moves where we delete the dirt ourselves
                    case 1:  return VisionManager.dirtCount33 > 0 ? false : true; // We can change this include moves where we delete the dirt ourselves
                    case 2:  return VisionManager.dirtCount34 > 0 ? false : true; // We can change this include moves where we delete the dirt ourselves
                    case 3:  return VisionManager.dirtCount35 > 0 ? false : true; // We can change this include moves where we delete the dirt ourselves
                }
                break;
            case -3:
                switch (dy) {
                    case -4:  return VisionManager.dirtCount41 > 0 ? false : true; // We can change this include moves where we delete the dirt ourselves
                    case -3:  return VisionManager.dirtCount42 > 0 ? false : true; // We can change this include moves where we delete the dirt ourselves
                    case -2:  return VisionManager.dirtCount43 > 0 ? false : true; // We can change this include moves where we delete the dirt ourselves
                    case -1:  return VisionManager.dirtCount44 > 0 ? false : true; // We can change this include moves where we delete the dirt ourselves
                    case 0:  return VisionManager.dirtCount45 > 0 ? false : true; // We can change this include moves where we delete the dirt ourselves
                    case 1:  return VisionManager.dirtCount46 > 0 ? false : true; // We can change this include moves where we delete the dirt ourselves
                    case 2:  return VisionManager.dirtCount47 > 0 ? false : true; // We can change this include moves where we delete the dirt ourselves
                    case 3:  return VisionManager.dirtCount48 > 0 ? false : true; // We can change this include moves where we delete the dirt ourselves
                    case 4:  return VisionManager.dirtCount49 > 0 ? false : true; // We can change this include moves where we delete the dirt ourselves
                }
                break;
            case -2:
                switch (dy) {
                    case -4:  return VisionManager.dirtCount54 > 0 ? false : true; // We can change this include moves where we delete the dirt ourselves
                    case -3:  return VisionManager.dirtCount55 > 0 ? false : true; // We can change this include moves where we delete the dirt ourselves
                    case -2:  return VisionManager.dirtCount56 > 0 ? false : true; // We can change this include moves where we delete the dirt ourselves
                    case -1:  return VisionManager.dirtCount57 > 0 ? false : true; // We can change this include moves where we delete the dirt ourselves
                    case 0:  return VisionManager.dirtCount58 > 0 ? false : true; // We can change this include moves where we delete the dirt ourselves
                    case 1:  return VisionManager.dirtCount59 > 0 ? false : true; // We can change this include moves where we delete the dirt ourselves
                    case 2:  return VisionManager.dirtCount60 > 0 ? false : true; // We can change this include moves where we delete the dirt ourselves
                    case 3:  return VisionManager.dirtCount61 > 0 ? false : true; // We can change this include moves where we delete the dirt ourselves
                    case 4:  return VisionManager.dirtCount62 > 0 ? false : true; // We can change this include moves where we delete the dirt ourselves
                }
                break;
            case -1:
                switch (dy) {
                    case -4:  return VisionManager.dirtCount67 > 0 ? false : true; // We can change this include moves where we delete the dirt ourselves
                    case -3:  return VisionManager.dirtCount68 > 0 ? false : true; // We can change this include moves where we delete the dirt ourselves
                    case -2:  return VisionManager.dirtCount69 > 0 ? false : true; // We can change this include moves where we delete the dirt ourselves
                    case -1:  return VisionManager.dirtCount70 > 0 ? false : true; // We can change this include moves where we delete the dirt ourselves
                    case 0:  return VisionManager.dirtCount71 > 0 ? false : true; // We can change this include moves where we delete the dirt ourselves
                    case 1:  return VisionManager.dirtCount72 > 0 ? false : true; // We can change this include moves where we delete the dirt ourselves
                    case 2:  return VisionManager.dirtCount73 > 0 ? false : true; // We can change this include moves where we delete the dirt ourselves
                    case 3:  return VisionManager.dirtCount74 > 0 ? false : true; // We can change this include moves where we delete the dirt ourselves
                    case 4:  return VisionManager.dirtCount75 > 0 ? false : true; // We can change this include moves where we delete the dirt ourselves
                }
                break;
            case 0:
                switch (dy) {
                    case -5:  return VisionManager.dirtCount79 > 0 ? false : true; // We can change this include moves where we delete the dirt ourselves
                    case -4:  return VisionManager.dirtCount80 > 0 ? false : true; // We can change this include moves where we delete the dirt ourselves
                    case -3:  return VisionManager.dirtCount81 > 0 ? false : true; // We can change this include moves where we delete the dirt ourselves
                    case -2:  return VisionManager.dirtCount82 > 0 ? false : true; // We can change this include moves where we delete the dirt ourselves
                    case -1:  return VisionManager.dirtCount83 > 0 ? false : true; // We can change this include moves where we delete the dirt ourselves
                    case 0:  return VisionManager.dirtCount84 > 0 ? false : true; // We can change this include moves where we delete the dirt ourselves
                    case 1:  return VisionManager.dirtCount85 > 0 ? false : true; // We can change this include moves where we delete the dirt ourselves
                    case 2:  return VisionManager.dirtCount86 > 0 ? false : true; // We can change this include moves where we delete the dirt ourselves
                    case 3:  return VisionManager.dirtCount87 > 0 ? false : true; // We can change this include moves where we delete the dirt ourselves
                    case 4:  return VisionManager.dirtCount88 > 0 ? false : true; // We can change this include moves where we delete the dirt ourselves
                    case 5:  return VisionManager.dirtCount89 > 0 ? false : true; // We can change this include moves where we delete the dirt ourselves
                }
                break;
            case 1:
                switch (dy) {
                    case -4:  return VisionManager.dirtCount93 > 0 ? false : true; // We can change this include moves where we delete the dirt ourselves
                    case -3:  return VisionManager.dirtCount94 > 0 ? false : true; // We can change this include moves where we delete the dirt ourselves
                    case -2:  return VisionManager.dirtCount95 > 0 ? false : true; // We can change this include moves where we delete the dirt ourselves
                    case -1:  return VisionManager.dirtCount96 > 0 ? false : true; // We can change this include moves where we delete the dirt ourselves
                    case 0:  return VisionManager.dirtCount97 > 0 ? false : true; // We can change this include moves where we delete the dirt ourselves
                    case 1:  return VisionManager.dirtCount98 > 0 ? false : true; // We can change this include moves where we delete the dirt ourselves
                    case 2:  return VisionManager.dirtCount99 > 0 ? false : true; // We can change this include moves where we delete the dirt ourselves
                    case 3:  return VisionManager.dirtCount100 > 0 ? false : true; // We can change this include moves where we delete the dirt ourselves
                    case 4:  return VisionManager.dirtCount101 > 0 ? false : true; // We can change this include moves where we delete the dirt ourselves
                }
                break;
            case 2:
                switch (dy) {
                    case -4:  return VisionManager.dirtCount106 > 0 ? false : true; // We can change this include moves where we delete the dirt ourselves
                    case -3:  return VisionManager.dirtCount107 > 0 ? false : true; // We can change this include moves where we delete the dirt ourselves
                    case -2:  return VisionManager.dirtCount108 > 0 ? false : true; // We can change this include moves where we delete the dirt ourselves
                    case -1:  return VisionManager.dirtCount109 > 0 ? false : true; // We can change this include moves where we delete the dirt ourselves
                    case 0:  return VisionManager.dirtCount110 > 0 ? false : true; // We can change this include moves where we delete the dirt ourselves
                    case 1:  return VisionManager.dirtCount111 > 0 ? false : true; // We can change this include moves where we delete the dirt ourselves
                    case 2:  return VisionManager.dirtCount112 > 0 ? false : true; // We can change this include moves where we delete the dirt ourselves
                    case 3:  return VisionManager.dirtCount113 > 0 ? false : true; // We can change this include moves where we delete the dirt ourselves
                    case 4:  return VisionManager.dirtCount114 > 0 ? false : true; // We can change this include moves where we delete the dirt ourselves
                }
                break;
            case 3:
                switch (dy) {
                    case -4:  return VisionManager.dirtCount119 > 0 ? false : true; // We can change this include moves where we delete the dirt ourselves
                    case -3:  return VisionManager.dirtCount120 > 0 ? false : true; // We can change this include moves where we delete the dirt ourselves
                    case -2:  return VisionManager.dirtCount121 > 0 ? false : true; // We can change this include moves where we delete the dirt ourselves
                    case -1:  return VisionManager.dirtCount122 > 0 ? false : true; // We can change this include moves where we delete the dirt ourselves
                    case 0:  return VisionManager.dirtCount123 > 0 ? false : true; // We can change this include moves where we delete the dirt ourselves
                    case 1:  return VisionManager.dirtCount124 > 0 ? false : true; // We can change this include moves where we delete the dirt ourselves
                    case 2:  return VisionManager.dirtCount125 > 0 ? false : true; // We can change this include moves where we delete the dirt ourselves
                    case 3:  return VisionManager.dirtCount126 > 0 ? false : true; // We can change this include moves where we delete the dirt ourselves
                    case 4:  return VisionManager.dirtCount127 > 0 ? false : true; // We can change this include moves where we delete the dirt ourselves
                }
                break;
            case 4:
                switch (dy) {
                    case -3:  return VisionManager.dirtCount133 > 0 ? false : true; // We can change this include moves where we delete the dirt ourselves
                    case -2:  return VisionManager.dirtCount134 > 0 ? false : true; // We can change this include moves where we delete the dirt ourselves
                    case -1:  return VisionManager.dirtCount135 > 0 ? false : true; // We can change this include moves where we delete the dirt ourselves
                    case 0:  return VisionManager.dirtCount136 > 0 ? false : true; // We can change this include moves where we delete the dirt ourselves
                    case 1:  return VisionManager.dirtCount137 > 0 ? false : true; // We can change this include moves where we delete the dirt ourselves
                    case 2:  return VisionManager.dirtCount138 > 0 ? false : true; // We can change this include moves where we delete the dirt ourselves
                    case 3:  return VisionManager.dirtCount139 > 0 ? false : true; // We can change this include moves where we delete the dirt ourselves
                }
                break;
            case 5:
                switch (dy) {
                    case 0:  return VisionManager.dirtCount149 > 0 ? false : true; // We can change this include moves where we delete the dirt ourselves
                }
                break;
        }

        Debug.fail("Move is out of bounds");
        return false;
        
    }

    public static void setCurrentPosition() {
        currentBugPosition = null;
        findCurrentBugPosition: {
            switch (pathLength - 1) {
                
                case 499: {
                    if (bugPath499.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath499;
                        break findCurrentBugPosition;
                    }
                }
                
                case 498: {
                    if (bugPath498.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath498;
                        break findCurrentBugPosition;
                    }
                }
                
                case 497: {
                    if (bugPath497.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath497;
                        break findCurrentBugPosition;
                    }
                }
                
                case 496: {
                    if (bugPath496.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath496;
                        break findCurrentBugPosition;
                    }
                }
                
                case 495: {
                    if (bugPath495.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath495;
                        break findCurrentBugPosition;
                    }
                }
                
                case 494: {
                    if (bugPath494.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath494;
                        break findCurrentBugPosition;
                    }
                }
                
                case 493: {
                    if (bugPath493.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath493;
                        break findCurrentBugPosition;
                    }
                }
                
                case 492: {
                    if (bugPath492.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath492;
                        break findCurrentBugPosition;
                    }
                }
                
                case 491: {
                    if (bugPath491.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath491;
                        break findCurrentBugPosition;
                    }
                }
                
                case 490: {
                    if (bugPath490.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath490;
                        break findCurrentBugPosition;
                    }
                }
                
                case 489: {
                    if (bugPath489.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath489;
                        break findCurrentBugPosition;
                    }
                }
                
                case 488: {
                    if (bugPath488.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath488;
                        break findCurrentBugPosition;
                    }
                }
                
                case 487: {
                    if (bugPath487.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath487;
                        break findCurrentBugPosition;
                    }
                }
                
                case 486: {
                    if (bugPath486.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath486;
                        break findCurrentBugPosition;
                    }
                }
                
                case 485: {
                    if (bugPath485.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath485;
                        break findCurrentBugPosition;
                    }
                }
                
                case 484: {
                    if (bugPath484.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath484;
                        break findCurrentBugPosition;
                    }
                }
                
                case 483: {
                    if (bugPath483.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath483;
                        break findCurrentBugPosition;
                    }
                }
                
                case 482: {
                    if (bugPath482.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath482;
                        break findCurrentBugPosition;
                    }
                }
                
                case 481: {
                    if (bugPath481.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath481;
                        break findCurrentBugPosition;
                    }
                }
                
                case 480: {
                    if (bugPath480.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath480;
                        break findCurrentBugPosition;
                    }
                }
                
                case 479: {
                    if (bugPath479.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath479;
                        break findCurrentBugPosition;
                    }
                }
                
                case 478: {
                    if (bugPath478.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath478;
                        break findCurrentBugPosition;
                    }
                }
                
                case 477: {
                    if (bugPath477.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath477;
                        break findCurrentBugPosition;
                    }
                }
                
                case 476: {
                    if (bugPath476.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath476;
                        break findCurrentBugPosition;
                    }
                }
                
                case 475: {
                    if (bugPath475.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath475;
                        break findCurrentBugPosition;
                    }
                }
                
                case 474: {
                    if (bugPath474.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath474;
                        break findCurrentBugPosition;
                    }
                }
                
                case 473: {
                    if (bugPath473.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath473;
                        break findCurrentBugPosition;
                    }
                }
                
                case 472: {
                    if (bugPath472.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath472;
                        break findCurrentBugPosition;
                    }
                }
                
                case 471: {
                    if (bugPath471.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath471;
                        break findCurrentBugPosition;
                    }
                }
                
                case 470: {
                    if (bugPath470.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath470;
                        break findCurrentBugPosition;
                    }
                }
                
                case 469: {
                    if (bugPath469.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath469;
                        break findCurrentBugPosition;
                    }
                }
                
                case 468: {
                    if (bugPath468.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath468;
                        break findCurrentBugPosition;
                    }
                }
                
                case 467: {
                    if (bugPath467.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath467;
                        break findCurrentBugPosition;
                    }
                }
                
                case 466: {
                    if (bugPath466.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath466;
                        break findCurrentBugPosition;
                    }
                }
                
                case 465: {
                    if (bugPath465.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath465;
                        break findCurrentBugPosition;
                    }
                }
                
                case 464: {
                    if (bugPath464.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath464;
                        break findCurrentBugPosition;
                    }
                }
                
                case 463: {
                    if (bugPath463.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath463;
                        break findCurrentBugPosition;
                    }
                }
                
                case 462: {
                    if (bugPath462.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath462;
                        break findCurrentBugPosition;
                    }
                }
                
                case 461: {
                    if (bugPath461.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath461;
                        break findCurrentBugPosition;
                    }
                }
                
                case 460: {
                    if (bugPath460.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath460;
                        break findCurrentBugPosition;
                    }
                }
                
                case 459: {
                    if (bugPath459.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath459;
                        break findCurrentBugPosition;
                    }
                }
                
                case 458: {
                    if (bugPath458.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath458;
                        break findCurrentBugPosition;
                    }
                }
                
                case 457: {
                    if (bugPath457.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath457;
                        break findCurrentBugPosition;
                    }
                }
                
                case 456: {
                    if (bugPath456.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath456;
                        break findCurrentBugPosition;
                    }
                }
                
                case 455: {
                    if (bugPath455.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath455;
                        break findCurrentBugPosition;
                    }
                }
                
                case 454: {
                    if (bugPath454.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath454;
                        break findCurrentBugPosition;
                    }
                }
                
                case 453: {
                    if (bugPath453.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath453;
                        break findCurrentBugPosition;
                    }
                }
                
                case 452: {
                    if (bugPath452.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath452;
                        break findCurrentBugPosition;
                    }
                }
                
                case 451: {
                    if (bugPath451.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath451;
                        break findCurrentBugPosition;
                    }
                }
                
                case 450: {
                    if (bugPath450.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath450;
                        break findCurrentBugPosition;
                    }
                }
                
                case 449: {
                    if (bugPath449.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath449;
                        break findCurrentBugPosition;
                    }
                }
                
                case 448: {
                    if (bugPath448.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath448;
                        break findCurrentBugPosition;
                    }
                }
                
                case 447: {
                    if (bugPath447.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath447;
                        break findCurrentBugPosition;
                    }
                }
                
                case 446: {
                    if (bugPath446.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath446;
                        break findCurrentBugPosition;
                    }
                }
                
                case 445: {
                    if (bugPath445.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath445;
                        break findCurrentBugPosition;
                    }
                }
                
                case 444: {
                    if (bugPath444.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath444;
                        break findCurrentBugPosition;
                    }
                }
                
                case 443: {
                    if (bugPath443.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath443;
                        break findCurrentBugPosition;
                    }
                }
                
                case 442: {
                    if (bugPath442.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath442;
                        break findCurrentBugPosition;
                    }
                }
                
                case 441: {
                    if (bugPath441.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath441;
                        break findCurrentBugPosition;
                    }
                }
                
                case 440: {
                    if (bugPath440.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath440;
                        break findCurrentBugPosition;
                    }
                }
                
                case 439: {
                    if (bugPath439.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath439;
                        break findCurrentBugPosition;
                    }
                }
                
                case 438: {
                    if (bugPath438.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath438;
                        break findCurrentBugPosition;
                    }
                }
                
                case 437: {
                    if (bugPath437.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath437;
                        break findCurrentBugPosition;
                    }
                }
                
                case 436: {
                    if (bugPath436.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath436;
                        break findCurrentBugPosition;
                    }
                }
                
                case 435: {
                    if (bugPath435.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath435;
                        break findCurrentBugPosition;
                    }
                }
                
                case 434: {
                    if (bugPath434.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath434;
                        break findCurrentBugPosition;
                    }
                }
                
                case 433: {
                    if (bugPath433.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath433;
                        break findCurrentBugPosition;
                    }
                }
                
                case 432: {
                    if (bugPath432.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath432;
                        break findCurrentBugPosition;
                    }
                }
                
                case 431: {
                    if (bugPath431.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath431;
                        break findCurrentBugPosition;
                    }
                }
                
                case 430: {
                    if (bugPath430.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath430;
                        break findCurrentBugPosition;
                    }
                }
                
                case 429: {
                    if (bugPath429.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath429;
                        break findCurrentBugPosition;
                    }
                }
                
                case 428: {
                    if (bugPath428.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath428;
                        break findCurrentBugPosition;
                    }
                }
                
                case 427: {
                    if (bugPath427.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath427;
                        break findCurrentBugPosition;
                    }
                }
                
                case 426: {
                    if (bugPath426.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath426;
                        break findCurrentBugPosition;
                    }
                }
                
                case 425: {
                    if (bugPath425.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath425;
                        break findCurrentBugPosition;
                    }
                }
                
                case 424: {
                    if (bugPath424.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath424;
                        break findCurrentBugPosition;
                    }
                }
                
                case 423: {
                    if (bugPath423.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath423;
                        break findCurrentBugPosition;
                    }
                }
                
                case 422: {
                    if (bugPath422.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath422;
                        break findCurrentBugPosition;
                    }
                }
                
                case 421: {
                    if (bugPath421.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath421;
                        break findCurrentBugPosition;
                    }
                }
                
                case 420: {
                    if (bugPath420.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath420;
                        break findCurrentBugPosition;
                    }
                }
                
                case 419: {
                    if (bugPath419.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath419;
                        break findCurrentBugPosition;
                    }
                }
                
                case 418: {
                    if (bugPath418.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath418;
                        break findCurrentBugPosition;
                    }
                }
                
                case 417: {
                    if (bugPath417.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath417;
                        break findCurrentBugPosition;
                    }
                }
                
                case 416: {
                    if (bugPath416.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath416;
                        break findCurrentBugPosition;
                    }
                }
                
                case 415: {
                    if (bugPath415.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath415;
                        break findCurrentBugPosition;
                    }
                }
                
                case 414: {
                    if (bugPath414.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath414;
                        break findCurrentBugPosition;
                    }
                }
                
                case 413: {
                    if (bugPath413.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath413;
                        break findCurrentBugPosition;
                    }
                }
                
                case 412: {
                    if (bugPath412.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath412;
                        break findCurrentBugPosition;
                    }
                }
                
                case 411: {
                    if (bugPath411.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath411;
                        break findCurrentBugPosition;
                    }
                }
                
                case 410: {
                    if (bugPath410.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath410;
                        break findCurrentBugPosition;
                    }
                }
                
                case 409: {
                    if (bugPath409.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath409;
                        break findCurrentBugPosition;
                    }
                }
                
                case 408: {
                    if (bugPath408.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath408;
                        break findCurrentBugPosition;
                    }
                }
                
                case 407: {
                    if (bugPath407.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath407;
                        break findCurrentBugPosition;
                    }
                }
                
                case 406: {
                    if (bugPath406.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath406;
                        break findCurrentBugPosition;
                    }
                }
                
                case 405: {
                    if (bugPath405.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath405;
                        break findCurrentBugPosition;
                    }
                }
                
                case 404: {
                    if (bugPath404.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath404;
                        break findCurrentBugPosition;
                    }
                }
                
                case 403: {
                    if (bugPath403.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath403;
                        break findCurrentBugPosition;
                    }
                }
                
                case 402: {
                    if (bugPath402.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath402;
                        break findCurrentBugPosition;
                    }
                }
                
                case 401: {
                    if (bugPath401.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath401;
                        break findCurrentBugPosition;
                    }
                }
                
                case 400: {
                    if (bugPath400.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath400;
                        break findCurrentBugPosition;
                    }
                }
                
                case 399: {
                    if (bugPath399.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath399;
                        break findCurrentBugPosition;
                    }
                }
                
                case 398: {
                    if (bugPath398.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath398;
                        break findCurrentBugPosition;
                    }
                }
                
                case 397: {
                    if (bugPath397.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath397;
                        break findCurrentBugPosition;
                    }
                }
                
                case 396: {
                    if (bugPath396.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath396;
                        break findCurrentBugPosition;
                    }
                }
                
                case 395: {
                    if (bugPath395.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath395;
                        break findCurrentBugPosition;
                    }
                }
                
                case 394: {
                    if (bugPath394.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath394;
                        break findCurrentBugPosition;
                    }
                }
                
                case 393: {
                    if (bugPath393.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath393;
                        break findCurrentBugPosition;
                    }
                }
                
                case 392: {
                    if (bugPath392.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath392;
                        break findCurrentBugPosition;
                    }
                }
                
                case 391: {
                    if (bugPath391.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath391;
                        break findCurrentBugPosition;
                    }
                }
                
                case 390: {
                    if (bugPath390.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath390;
                        break findCurrentBugPosition;
                    }
                }
                
                case 389: {
                    if (bugPath389.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath389;
                        break findCurrentBugPosition;
                    }
                }
                
                case 388: {
                    if (bugPath388.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath388;
                        break findCurrentBugPosition;
                    }
                }
                
                case 387: {
                    if (bugPath387.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath387;
                        break findCurrentBugPosition;
                    }
                }
                
                case 386: {
                    if (bugPath386.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath386;
                        break findCurrentBugPosition;
                    }
                }
                
                case 385: {
                    if (bugPath385.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath385;
                        break findCurrentBugPosition;
                    }
                }
                
                case 384: {
                    if (bugPath384.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath384;
                        break findCurrentBugPosition;
                    }
                }
                
                case 383: {
                    if (bugPath383.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath383;
                        break findCurrentBugPosition;
                    }
                }
                
                case 382: {
                    if (bugPath382.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath382;
                        break findCurrentBugPosition;
                    }
                }
                
                case 381: {
                    if (bugPath381.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath381;
                        break findCurrentBugPosition;
                    }
                }
                
                case 380: {
                    if (bugPath380.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath380;
                        break findCurrentBugPosition;
                    }
                }
                
                case 379: {
                    if (bugPath379.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath379;
                        break findCurrentBugPosition;
                    }
                }
                
                case 378: {
                    if (bugPath378.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath378;
                        break findCurrentBugPosition;
                    }
                }
                
                case 377: {
                    if (bugPath377.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath377;
                        break findCurrentBugPosition;
                    }
                }
                
                case 376: {
                    if (bugPath376.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath376;
                        break findCurrentBugPosition;
                    }
                }
                
                case 375: {
                    if (bugPath375.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath375;
                        break findCurrentBugPosition;
                    }
                }
                
                case 374: {
                    if (bugPath374.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath374;
                        break findCurrentBugPosition;
                    }
                }
                
                case 373: {
                    if (bugPath373.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath373;
                        break findCurrentBugPosition;
                    }
                }
                
                case 372: {
                    if (bugPath372.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath372;
                        break findCurrentBugPosition;
                    }
                }
                
                case 371: {
                    if (bugPath371.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath371;
                        break findCurrentBugPosition;
                    }
                }
                
                case 370: {
                    if (bugPath370.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath370;
                        break findCurrentBugPosition;
                    }
                }
                
                case 369: {
                    if (bugPath369.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath369;
                        break findCurrentBugPosition;
                    }
                }
                
                case 368: {
                    if (bugPath368.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath368;
                        break findCurrentBugPosition;
                    }
                }
                
                case 367: {
                    if (bugPath367.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath367;
                        break findCurrentBugPosition;
                    }
                }
                
                case 366: {
                    if (bugPath366.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath366;
                        break findCurrentBugPosition;
                    }
                }
                
                case 365: {
                    if (bugPath365.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath365;
                        break findCurrentBugPosition;
                    }
                }
                
                case 364: {
                    if (bugPath364.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath364;
                        break findCurrentBugPosition;
                    }
                }
                
                case 363: {
                    if (bugPath363.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath363;
                        break findCurrentBugPosition;
                    }
                }
                
                case 362: {
                    if (bugPath362.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath362;
                        break findCurrentBugPosition;
                    }
                }
                
                case 361: {
                    if (bugPath361.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath361;
                        break findCurrentBugPosition;
                    }
                }
                
                case 360: {
                    if (bugPath360.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath360;
                        break findCurrentBugPosition;
                    }
                }
                
                case 359: {
                    if (bugPath359.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath359;
                        break findCurrentBugPosition;
                    }
                }
                
                case 358: {
                    if (bugPath358.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath358;
                        break findCurrentBugPosition;
                    }
                }
                
                case 357: {
                    if (bugPath357.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath357;
                        break findCurrentBugPosition;
                    }
                }
                
                case 356: {
                    if (bugPath356.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath356;
                        break findCurrentBugPosition;
                    }
                }
                
                case 355: {
                    if (bugPath355.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath355;
                        break findCurrentBugPosition;
                    }
                }
                
                case 354: {
                    if (bugPath354.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath354;
                        break findCurrentBugPosition;
                    }
                }
                
                case 353: {
                    if (bugPath353.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath353;
                        break findCurrentBugPosition;
                    }
                }
                
                case 352: {
                    if (bugPath352.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath352;
                        break findCurrentBugPosition;
                    }
                }
                
                case 351: {
                    if (bugPath351.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath351;
                        break findCurrentBugPosition;
                    }
                }
                
                case 350: {
                    if (bugPath350.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath350;
                        break findCurrentBugPosition;
                    }
                }
                
                case 349: {
                    if (bugPath349.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath349;
                        break findCurrentBugPosition;
                    }
                }
                
                case 348: {
                    if (bugPath348.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath348;
                        break findCurrentBugPosition;
                    }
                }
                
                case 347: {
                    if (bugPath347.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath347;
                        break findCurrentBugPosition;
                    }
                }
                
                case 346: {
                    if (bugPath346.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath346;
                        break findCurrentBugPosition;
                    }
                }
                
                case 345: {
                    if (bugPath345.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath345;
                        break findCurrentBugPosition;
                    }
                }
                
                case 344: {
                    if (bugPath344.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath344;
                        break findCurrentBugPosition;
                    }
                }
                
                case 343: {
                    if (bugPath343.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath343;
                        break findCurrentBugPosition;
                    }
                }
                
                case 342: {
                    if (bugPath342.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath342;
                        break findCurrentBugPosition;
                    }
                }
                
                case 341: {
                    if (bugPath341.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath341;
                        break findCurrentBugPosition;
                    }
                }
                
                case 340: {
                    if (bugPath340.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath340;
                        break findCurrentBugPosition;
                    }
                }
                
                case 339: {
                    if (bugPath339.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath339;
                        break findCurrentBugPosition;
                    }
                }
                
                case 338: {
                    if (bugPath338.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath338;
                        break findCurrentBugPosition;
                    }
                }
                
                case 337: {
                    if (bugPath337.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath337;
                        break findCurrentBugPosition;
                    }
                }
                
                case 336: {
                    if (bugPath336.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath336;
                        break findCurrentBugPosition;
                    }
                }
                
                case 335: {
                    if (bugPath335.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath335;
                        break findCurrentBugPosition;
                    }
                }
                
                case 334: {
                    if (bugPath334.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath334;
                        break findCurrentBugPosition;
                    }
                }
                
                case 333: {
                    if (bugPath333.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath333;
                        break findCurrentBugPosition;
                    }
                }
                
                case 332: {
                    if (bugPath332.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath332;
                        break findCurrentBugPosition;
                    }
                }
                
                case 331: {
                    if (bugPath331.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath331;
                        break findCurrentBugPosition;
                    }
                }
                
                case 330: {
                    if (bugPath330.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath330;
                        break findCurrentBugPosition;
                    }
                }
                
                case 329: {
                    if (bugPath329.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath329;
                        break findCurrentBugPosition;
                    }
                }
                
                case 328: {
                    if (bugPath328.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath328;
                        break findCurrentBugPosition;
                    }
                }
                
                case 327: {
                    if (bugPath327.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath327;
                        break findCurrentBugPosition;
                    }
                }
                
                case 326: {
                    if (bugPath326.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath326;
                        break findCurrentBugPosition;
                    }
                }
                
                case 325: {
                    if (bugPath325.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath325;
                        break findCurrentBugPosition;
                    }
                }
                
                case 324: {
                    if (bugPath324.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath324;
                        break findCurrentBugPosition;
                    }
                }
                
                case 323: {
                    if (bugPath323.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath323;
                        break findCurrentBugPosition;
                    }
                }
                
                case 322: {
                    if (bugPath322.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath322;
                        break findCurrentBugPosition;
                    }
                }
                
                case 321: {
                    if (bugPath321.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath321;
                        break findCurrentBugPosition;
                    }
                }
                
                case 320: {
                    if (bugPath320.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath320;
                        break findCurrentBugPosition;
                    }
                }
                
                case 319: {
                    if (bugPath319.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath319;
                        break findCurrentBugPosition;
                    }
                }
                
                case 318: {
                    if (bugPath318.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath318;
                        break findCurrentBugPosition;
                    }
                }
                
                case 317: {
                    if (bugPath317.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath317;
                        break findCurrentBugPosition;
                    }
                }
                
                case 316: {
                    if (bugPath316.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath316;
                        break findCurrentBugPosition;
                    }
                }
                
                case 315: {
                    if (bugPath315.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath315;
                        break findCurrentBugPosition;
                    }
                }
                
                case 314: {
                    if (bugPath314.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath314;
                        break findCurrentBugPosition;
                    }
                }
                
                case 313: {
                    if (bugPath313.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath313;
                        break findCurrentBugPosition;
                    }
                }
                
                case 312: {
                    if (bugPath312.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath312;
                        break findCurrentBugPosition;
                    }
                }
                
                case 311: {
                    if (bugPath311.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath311;
                        break findCurrentBugPosition;
                    }
                }
                
                case 310: {
                    if (bugPath310.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath310;
                        break findCurrentBugPosition;
                    }
                }
                
                case 309: {
                    if (bugPath309.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath309;
                        break findCurrentBugPosition;
                    }
                }
                
                case 308: {
                    if (bugPath308.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath308;
                        break findCurrentBugPosition;
                    }
                }
                
                case 307: {
                    if (bugPath307.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath307;
                        break findCurrentBugPosition;
                    }
                }
                
                case 306: {
                    if (bugPath306.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath306;
                        break findCurrentBugPosition;
                    }
                }
                
                case 305: {
                    if (bugPath305.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath305;
                        break findCurrentBugPosition;
                    }
                }
                
                case 304: {
                    if (bugPath304.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath304;
                        break findCurrentBugPosition;
                    }
                }
                
                case 303: {
                    if (bugPath303.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath303;
                        break findCurrentBugPosition;
                    }
                }
                
                case 302: {
                    if (bugPath302.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath302;
                        break findCurrentBugPosition;
                    }
                }
                
                case 301: {
                    if (bugPath301.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath301;
                        break findCurrentBugPosition;
                    }
                }
                
                case 300: {
                    if (bugPath300.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath300;
                        break findCurrentBugPosition;
                    }
                }
                
                case 299: {
                    if (bugPath299.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath299;
                        break findCurrentBugPosition;
                    }
                }
                
                case 298: {
                    if (bugPath298.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath298;
                        break findCurrentBugPosition;
                    }
                }
                
                case 297: {
                    if (bugPath297.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath297;
                        break findCurrentBugPosition;
                    }
                }
                
                case 296: {
                    if (bugPath296.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath296;
                        break findCurrentBugPosition;
                    }
                }
                
                case 295: {
                    if (bugPath295.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath295;
                        break findCurrentBugPosition;
                    }
                }
                
                case 294: {
                    if (bugPath294.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath294;
                        break findCurrentBugPosition;
                    }
                }
                
                case 293: {
                    if (bugPath293.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath293;
                        break findCurrentBugPosition;
                    }
                }
                
                case 292: {
                    if (bugPath292.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath292;
                        break findCurrentBugPosition;
                    }
                }
                
                case 291: {
                    if (bugPath291.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath291;
                        break findCurrentBugPosition;
                    }
                }
                
                case 290: {
                    if (bugPath290.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath290;
                        break findCurrentBugPosition;
                    }
                }
                
                case 289: {
                    if (bugPath289.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath289;
                        break findCurrentBugPosition;
                    }
                }
                
                case 288: {
                    if (bugPath288.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath288;
                        break findCurrentBugPosition;
                    }
                }
                
                case 287: {
                    if (bugPath287.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath287;
                        break findCurrentBugPosition;
                    }
                }
                
                case 286: {
                    if (bugPath286.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath286;
                        break findCurrentBugPosition;
                    }
                }
                
                case 285: {
                    if (bugPath285.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath285;
                        break findCurrentBugPosition;
                    }
                }
                
                case 284: {
                    if (bugPath284.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath284;
                        break findCurrentBugPosition;
                    }
                }
                
                case 283: {
                    if (bugPath283.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath283;
                        break findCurrentBugPosition;
                    }
                }
                
                case 282: {
                    if (bugPath282.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath282;
                        break findCurrentBugPosition;
                    }
                }
                
                case 281: {
                    if (bugPath281.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath281;
                        break findCurrentBugPosition;
                    }
                }
                
                case 280: {
                    if (bugPath280.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath280;
                        break findCurrentBugPosition;
                    }
                }
                
                case 279: {
                    if (bugPath279.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath279;
                        break findCurrentBugPosition;
                    }
                }
                
                case 278: {
                    if (bugPath278.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath278;
                        break findCurrentBugPosition;
                    }
                }
                
                case 277: {
                    if (bugPath277.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath277;
                        break findCurrentBugPosition;
                    }
                }
                
                case 276: {
                    if (bugPath276.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath276;
                        break findCurrentBugPosition;
                    }
                }
                
                case 275: {
                    if (bugPath275.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath275;
                        break findCurrentBugPosition;
                    }
                }
                
                case 274: {
                    if (bugPath274.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath274;
                        break findCurrentBugPosition;
                    }
                }
                
                case 273: {
                    if (bugPath273.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath273;
                        break findCurrentBugPosition;
                    }
                }
                
                case 272: {
                    if (bugPath272.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath272;
                        break findCurrentBugPosition;
                    }
                }
                
                case 271: {
                    if (bugPath271.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath271;
                        break findCurrentBugPosition;
                    }
                }
                
                case 270: {
                    if (bugPath270.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath270;
                        break findCurrentBugPosition;
                    }
                }
                
                case 269: {
                    if (bugPath269.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath269;
                        break findCurrentBugPosition;
                    }
                }
                
                case 268: {
                    if (bugPath268.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath268;
                        break findCurrentBugPosition;
                    }
                }
                
                case 267: {
                    if (bugPath267.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath267;
                        break findCurrentBugPosition;
                    }
                }
                
                case 266: {
                    if (bugPath266.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath266;
                        break findCurrentBugPosition;
                    }
                }
                
                case 265: {
                    if (bugPath265.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath265;
                        break findCurrentBugPosition;
                    }
                }
                
                case 264: {
                    if (bugPath264.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath264;
                        break findCurrentBugPosition;
                    }
                }
                
                case 263: {
                    if (bugPath263.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath263;
                        break findCurrentBugPosition;
                    }
                }
                
                case 262: {
                    if (bugPath262.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath262;
                        break findCurrentBugPosition;
                    }
                }
                
                case 261: {
                    if (bugPath261.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath261;
                        break findCurrentBugPosition;
                    }
                }
                
                case 260: {
                    if (bugPath260.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath260;
                        break findCurrentBugPosition;
                    }
                }
                
                case 259: {
                    if (bugPath259.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath259;
                        break findCurrentBugPosition;
                    }
                }
                
                case 258: {
                    if (bugPath258.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath258;
                        break findCurrentBugPosition;
                    }
                }
                
                case 257: {
                    if (bugPath257.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath257;
                        break findCurrentBugPosition;
                    }
                }
                
                case 256: {
                    if (bugPath256.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath256;
                        break findCurrentBugPosition;
                    }
                }
                
                case 255: {
                    if (bugPath255.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath255;
                        break findCurrentBugPosition;
                    }
                }
                
                case 254: {
                    if (bugPath254.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath254;
                        break findCurrentBugPosition;
                    }
                }
                
                case 253: {
                    if (bugPath253.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath253;
                        break findCurrentBugPosition;
                    }
                }
                
                case 252: {
                    if (bugPath252.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath252;
                        break findCurrentBugPosition;
                    }
                }
                
                case 251: {
                    if (bugPath251.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath251;
                        break findCurrentBugPosition;
                    }
                }
                
                case 250: {
                    if (bugPath250.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath250;
                        break findCurrentBugPosition;
                    }
                }
                
                case 249: {
                    if (bugPath249.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath249;
                        break findCurrentBugPosition;
                    }
                }
                
                case 248: {
                    if (bugPath248.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath248;
                        break findCurrentBugPosition;
                    }
                }
                
                case 247: {
                    if (bugPath247.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath247;
                        break findCurrentBugPosition;
                    }
                }
                
                case 246: {
                    if (bugPath246.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath246;
                        break findCurrentBugPosition;
                    }
                }
                
                case 245: {
                    if (bugPath245.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath245;
                        break findCurrentBugPosition;
                    }
                }
                
                case 244: {
                    if (bugPath244.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath244;
                        break findCurrentBugPosition;
                    }
                }
                
                case 243: {
                    if (bugPath243.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath243;
                        break findCurrentBugPosition;
                    }
                }
                
                case 242: {
                    if (bugPath242.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath242;
                        break findCurrentBugPosition;
                    }
                }
                
                case 241: {
                    if (bugPath241.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath241;
                        break findCurrentBugPosition;
                    }
                }
                
                case 240: {
                    if (bugPath240.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath240;
                        break findCurrentBugPosition;
                    }
                }
                
                case 239: {
                    if (bugPath239.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath239;
                        break findCurrentBugPosition;
                    }
                }
                
                case 238: {
                    if (bugPath238.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath238;
                        break findCurrentBugPosition;
                    }
                }
                
                case 237: {
                    if (bugPath237.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath237;
                        break findCurrentBugPosition;
                    }
                }
                
                case 236: {
                    if (bugPath236.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath236;
                        break findCurrentBugPosition;
                    }
                }
                
                case 235: {
                    if (bugPath235.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath235;
                        break findCurrentBugPosition;
                    }
                }
                
                case 234: {
                    if (bugPath234.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath234;
                        break findCurrentBugPosition;
                    }
                }
                
                case 233: {
                    if (bugPath233.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath233;
                        break findCurrentBugPosition;
                    }
                }
                
                case 232: {
                    if (bugPath232.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath232;
                        break findCurrentBugPosition;
                    }
                }
                
                case 231: {
                    if (bugPath231.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath231;
                        break findCurrentBugPosition;
                    }
                }
                
                case 230: {
                    if (bugPath230.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath230;
                        break findCurrentBugPosition;
                    }
                }
                
                case 229: {
                    if (bugPath229.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath229;
                        break findCurrentBugPosition;
                    }
                }
                
                case 228: {
                    if (bugPath228.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath228;
                        break findCurrentBugPosition;
                    }
                }
                
                case 227: {
                    if (bugPath227.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath227;
                        break findCurrentBugPosition;
                    }
                }
                
                case 226: {
                    if (bugPath226.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath226;
                        break findCurrentBugPosition;
                    }
                }
                
                case 225: {
                    if (bugPath225.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath225;
                        break findCurrentBugPosition;
                    }
                }
                
                case 224: {
                    if (bugPath224.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath224;
                        break findCurrentBugPosition;
                    }
                }
                
                case 223: {
                    if (bugPath223.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath223;
                        break findCurrentBugPosition;
                    }
                }
                
                case 222: {
                    if (bugPath222.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath222;
                        break findCurrentBugPosition;
                    }
                }
                
                case 221: {
                    if (bugPath221.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath221;
                        break findCurrentBugPosition;
                    }
                }
                
                case 220: {
                    if (bugPath220.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath220;
                        break findCurrentBugPosition;
                    }
                }
                
                case 219: {
                    if (bugPath219.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath219;
                        break findCurrentBugPosition;
                    }
                }
                
                case 218: {
                    if (bugPath218.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath218;
                        break findCurrentBugPosition;
                    }
                }
                
                case 217: {
                    if (bugPath217.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath217;
                        break findCurrentBugPosition;
                    }
                }
                
                case 216: {
                    if (bugPath216.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath216;
                        break findCurrentBugPosition;
                    }
                }
                
                case 215: {
                    if (bugPath215.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath215;
                        break findCurrentBugPosition;
                    }
                }
                
                case 214: {
                    if (bugPath214.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath214;
                        break findCurrentBugPosition;
                    }
                }
                
                case 213: {
                    if (bugPath213.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath213;
                        break findCurrentBugPosition;
                    }
                }
                
                case 212: {
                    if (bugPath212.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath212;
                        break findCurrentBugPosition;
                    }
                }
                
                case 211: {
                    if (bugPath211.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath211;
                        break findCurrentBugPosition;
                    }
                }
                
                case 210: {
                    if (bugPath210.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath210;
                        break findCurrentBugPosition;
                    }
                }
                
                case 209: {
                    if (bugPath209.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath209;
                        break findCurrentBugPosition;
                    }
                }
                
                case 208: {
                    if (bugPath208.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath208;
                        break findCurrentBugPosition;
                    }
                }
                
                case 207: {
                    if (bugPath207.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath207;
                        break findCurrentBugPosition;
                    }
                }
                
                case 206: {
                    if (bugPath206.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath206;
                        break findCurrentBugPosition;
                    }
                }
                
                case 205: {
                    if (bugPath205.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath205;
                        break findCurrentBugPosition;
                    }
                }
                
                case 204: {
                    if (bugPath204.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath204;
                        break findCurrentBugPosition;
                    }
                }
                
                case 203: {
                    if (bugPath203.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath203;
                        break findCurrentBugPosition;
                    }
                }
                
                case 202: {
                    if (bugPath202.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath202;
                        break findCurrentBugPosition;
                    }
                }
                
                case 201: {
                    if (bugPath201.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath201;
                        break findCurrentBugPosition;
                    }
                }
                
                case 200: {
                    if (bugPath200.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath200;
                        break findCurrentBugPosition;
                    }
                }
                
                case 199: {
                    if (bugPath199.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath199;
                        break findCurrentBugPosition;
                    }
                }
                
                case 198: {
                    if (bugPath198.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath198;
                        break findCurrentBugPosition;
                    }
                }
                
                case 197: {
                    if (bugPath197.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath197;
                        break findCurrentBugPosition;
                    }
                }
                
                case 196: {
                    if (bugPath196.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath196;
                        break findCurrentBugPosition;
                    }
                }
                
                case 195: {
                    if (bugPath195.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath195;
                        break findCurrentBugPosition;
                    }
                }
                
                case 194: {
                    if (bugPath194.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath194;
                        break findCurrentBugPosition;
                    }
                }
                
                case 193: {
                    if (bugPath193.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath193;
                        break findCurrentBugPosition;
                    }
                }
                
                case 192: {
                    if (bugPath192.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath192;
                        break findCurrentBugPosition;
                    }
                }
                
                case 191: {
                    if (bugPath191.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath191;
                        break findCurrentBugPosition;
                    }
                }
                
                case 190: {
                    if (bugPath190.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath190;
                        break findCurrentBugPosition;
                    }
                }
                
                case 189: {
                    if (bugPath189.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath189;
                        break findCurrentBugPosition;
                    }
                }
                
                case 188: {
                    if (bugPath188.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath188;
                        break findCurrentBugPosition;
                    }
                }
                
                case 187: {
                    if (bugPath187.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath187;
                        break findCurrentBugPosition;
                    }
                }
                
                case 186: {
                    if (bugPath186.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath186;
                        break findCurrentBugPosition;
                    }
                }
                
                case 185: {
                    if (bugPath185.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath185;
                        break findCurrentBugPosition;
                    }
                }
                
                case 184: {
                    if (bugPath184.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath184;
                        break findCurrentBugPosition;
                    }
                }
                
                case 183: {
                    if (bugPath183.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath183;
                        break findCurrentBugPosition;
                    }
                }
                
                case 182: {
                    if (bugPath182.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath182;
                        break findCurrentBugPosition;
                    }
                }
                
                case 181: {
                    if (bugPath181.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath181;
                        break findCurrentBugPosition;
                    }
                }
                
                case 180: {
                    if (bugPath180.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath180;
                        break findCurrentBugPosition;
                    }
                }
                
                case 179: {
                    if (bugPath179.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath179;
                        break findCurrentBugPosition;
                    }
                }
                
                case 178: {
                    if (bugPath178.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath178;
                        break findCurrentBugPosition;
                    }
                }
                
                case 177: {
                    if (bugPath177.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath177;
                        break findCurrentBugPosition;
                    }
                }
                
                case 176: {
                    if (bugPath176.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath176;
                        break findCurrentBugPosition;
                    }
                }
                
                case 175: {
                    if (bugPath175.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath175;
                        break findCurrentBugPosition;
                    }
                }
                
                case 174: {
                    if (bugPath174.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath174;
                        break findCurrentBugPosition;
                    }
                }
                
                case 173: {
                    if (bugPath173.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath173;
                        break findCurrentBugPosition;
                    }
                }
                
                case 172: {
                    if (bugPath172.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath172;
                        break findCurrentBugPosition;
                    }
                }
                
                case 171: {
                    if (bugPath171.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath171;
                        break findCurrentBugPosition;
                    }
                }
                
                case 170: {
                    if (bugPath170.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath170;
                        break findCurrentBugPosition;
                    }
                }
                
                case 169: {
                    if (bugPath169.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath169;
                        break findCurrentBugPosition;
                    }
                }
                
                case 168: {
                    if (bugPath168.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath168;
                        break findCurrentBugPosition;
                    }
                }
                
                case 167: {
                    if (bugPath167.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath167;
                        break findCurrentBugPosition;
                    }
                }
                
                case 166: {
                    if (bugPath166.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath166;
                        break findCurrentBugPosition;
                    }
                }
                
                case 165: {
                    if (bugPath165.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath165;
                        break findCurrentBugPosition;
                    }
                }
                
                case 164: {
                    if (bugPath164.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath164;
                        break findCurrentBugPosition;
                    }
                }
                
                case 163: {
                    if (bugPath163.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath163;
                        break findCurrentBugPosition;
                    }
                }
                
                case 162: {
                    if (bugPath162.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath162;
                        break findCurrentBugPosition;
                    }
                }
                
                case 161: {
                    if (bugPath161.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath161;
                        break findCurrentBugPosition;
                    }
                }
                
                case 160: {
                    if (bugPath160.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath160;
                        break findCurrentBugPosition;
                    }
                }
                
                case 159: {
                    if (bugPath159.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath159;
                        break findCurrentBugPosition;
                    }
                }
                
                case 158: {
                    if (bugPath158.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath158;
                        break findCurrentBugPosition;
                    }
                }
                
                case 157: {
                    if (bugPath157.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath157;
                        break findCurrentBugPosition;
                    }
                }
                
                case 156: {
                    if (bugPath156.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath156;
                        break findCurrentBugPosition;
                    }
                }
                
                case 155: {
                    if (bugPath155.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath155;
                        break findCurrentBugPosition;
                    }
                }
                
                case 154: {
                    if (bugPath154.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath154;
                        break findCurrentBugPosition;
                    }
                }
                
                case 153: {
                    if (bugPath153.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath153;
                        break findCurrentBugPosition;
                    }
                }
                
                case 152: {
                    if (bugPath152.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath152;
                        break findCurrentBugPosition;
                    }
                }
                
                case 151: {
                    if (bugPath151.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath151;
                        break findCurrentBugPosition;
                    }
                }
                
                case 150: {
                    if (bugPath150.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath150;
                        break findCurrentBugPosition;
                    }
                }
                
                case 149: {
                    if (bugPath149.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath149;
                        break findCurrentBugPosition;
                    }
                }
                
                case 148: {
                    if (bugPath148.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath148;
                        break findCurrentBugPosition;
                    }
                }
                
                case 147: {
                    if (bugPath147.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath147;
                        break findCurrentBugPosition;
                    }
                }
                
                case 146: {
                    if (bugPath146.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath146;
                        break findCurrentBugPosition;
                    }
                }
                
                case 145: {
                    if (bugPath145.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath145;
                        break findCurrentBugPosition;
                    }
                }
                
                case 144: {
                    if (bugPath144.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath144;
                        break findCurrentBugPosition;
                    }
                }
                
                case 143: {
                    if (bugPath143.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath143;
                        break findCurrentBugPosition;
                    }
                }
                
                case 142: {
                    if (bugPath142.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath142;
                        break findCurrentBugPosition;
                    }
                }
                
                case 141: {
                    if (bugPath141.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath141;
                        break findCurrentBugPosition;
                    }
                }
                
                case 140: {
                    if (bugPath140.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath140;
                        break findCurrentBugPosition;
                    }
                }
                
                case 139: {
                    if (bugPath139.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath139;
                        break findCurrentBugPosition;
                    }
                }
                
                case 138: {
                    if (bugPath138.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath138;
                        break findCurrentBugPosition;
                    }
                }
                
                case 137: {
                    if (bugPath137.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath137;
                        break findCurrentBugPosition;
                    }
                }
                
                case 136: {
                    if (bugPath136.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath136;
                        break findCurrentBugPosition;
                    }
                }
                
                case 135: {
                    if (bugPath135.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath135;
                        break findCurrentBugPosition;
                    }
                }
                
                case 134: {
                    if (bugPath134.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath134;
                        break findCurrentBugPosition;
                    }
                }
                
                case 133: {
                    if (bugPath133.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath133;
                        break findCurrentBugPosition;
                    }
                }
                
                case 132: {
                    if (bugPath132.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath132;
                        break findCurrentBugPosition;
                    }
                }
                
                case 131: {
                    if (bugPath131.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath131;
                        break findCurrentBugPosition;
                    }
                }
                
                case 130: {
                    if (bugPath130.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath130;
                        break findCurrentBugPosition;
                    }
                }
                
                case 129: {
                    if (bugPath129.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath129;
                        break findCurrentBugPosition;
                    }
                }
                
                case 128: {
                    if (bugPath128.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath128;
                        break findCurrentBugPosition;
                    }
                }
                
                case 127: {
                    if (bugPath127.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath127;
                        break findCurrentBugPosition;
                    }
                }
                
                case 126: {
                    if (bugPath126.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath126;
                        break findCurrentBugPosition;
                    }
                }
                
                case 125: {
                    if (bugPath125.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath125;
                        break findCurrentBugPosition;
                    }
                }
                
                case 124: {
                    if (bugPath124.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath124;
                        break findCurrentBugPosition;
                    }
                }
                
                case 123: {
                    if (bugPath123.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath123;
                        break findCurrentBugPosition;
                    }
                }
                
                case 122: {
                    if (bugPath122.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath122;
                        break findCurrentBugPosition;
                    }
                }
                
                case 121: {
                    if (bugPath121.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath121;
                        break findCurrentBugPosition;
                    }
                }
                
                case 120: {
                    if (bugPath120.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath120;
                        break findCurrentBugPosition;
                    }
                }
                
                case 119: {
                    if (bugPath119.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath119;
                        break findCurrentBugPosition;
                    }
                }
                
                case 118: {
                    if (bugPath118.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath118;
                        break findCurrentBugPosition;
                    }
                }
                
                case 117: {
                    if (bugPath117.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath117;
                        break findCurrentBugPosition;
                    }
                }
                
                case 116: {
                    if (bugPath116.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath116;
                        break findCurrentBugPosition;
                    }
                }
                
                case 115: {
                    if (bugPath115.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath115;
                        break findCurrentBugPosition;
                    }
                }
                
                case 114: {
                    if (bugPath114.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath114;
                        break findCurrentBugPosition;
                    }
                }
                
                case 113: {
                    if (bugPath113.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath113;
                        break findCurrentBugPosition;
                    }
                }
                
                case 112: {
                    if (bugPath112.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath112;
                        break findCurrentBugPosition;
                    }
                }
                
                case 111: {
                    if (bugPath111.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath111;
                        break findCurrentBugPosition;
                    }
                }
                
                case 110: {
                    if (bugPath110.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath110;
                        break findCurrentBugPosition;
                    }
                }
                
                case 109: {
                    if (bugPath109.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath109;
                        break findCurrentBugPosition;
                    }
                }
                
                case 108: {
                    if (bugPath108.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath108;
                        break findCurrentBugPosition;
                    }
                }
                
                case 107: {
                    if (bugPath107.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath107;
                        break findCurrentBugPosition;
                    }
                }
                
                case 106: {
                    if (bugPath106.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath106;
                        break findCurrentBugPosition;
                    }
                }
                
                case 105: {
                    if (bugPath105.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath105;
                        break findCurrentBugPosition;
                    }
                }
                
                case 104: {
                    if (bugPath104.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath104;
                        break findCurrentBugPosition;
                    }
                }
                
                case 103: {
                    if (bugPath103.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath103;
                        break findCurrentBugPosition;
                    }
                }
                
                case 102: {
                    if (bugPath102.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath102;
                        break findCurrentBugPosition;
                    }
                }
                
                case 101: {
                    if (bugPath101.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath101;
                        break findCurrentBugPosition;
                    }
                }
                
                case 100: {
                    if (bugPath100.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath100;
                        break findCurrentBugPosition;
                    }
                }
                
                case 99: {
                    if (bugPath99.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath99;
                        break findCurrentBugPosition;
                    }
                }
                
                case 98: {
                    if (bugPath98.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath98;
                        break findCurrentBugPosition;
                    }
                }
                
                case 97: {
                    if (bugPath97.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath97;
                        break findCurrentBugPosition;
                    }
                }
                
                case 96: {
                    if (bugPath96.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath96;
                        break findCurrentBugPosition;
                    }
                }
                
                case 95: {
                    if (bugPath95.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath95;
                        break findCurrentBugPosition;
                    }
                }
                
                case 94: {
                    if (bugPath94.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath94;
                        break findCurrentBugPosition;
                    }
                }
                
                case 93: {
                    if (bugPath93.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath93;
                        break findCurrentBugPosition;
                    }
                }
                
                case 92: {
                    if (bugPath92.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath92;
                        break findCurrentBugPosition;
                    }
                }
                
                case 91: {
                    if (bugPath91.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath91;
                        break findCurrentBugPosition;
                    }
                }
                
                case 90: {
                    if (bugPath90.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath90;
                        break findCurrentBugPosition;
                    }
                }
                
                case 89: {
                    if (bugPath89.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath89;
                        break findCurrentBugPosition;
                    }
                }
                
                case 88: {
                    if (bugPath88.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath88;
                        break findCurrentBugPosition;
                    }
                }
                
                case 87: {
                    if (bugPath87.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath87;
                        break findCurrentBugPosition;
                    }
                }
                
                case 86: {
                    if (bugPath86.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath86;
                        break findCurrentBugPosition;
                    }
                }
                
                case 85: {
                    if (bugPath85.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath85;
                        break findCurrentBugPosition;
                    }
                }
                
                case 84: {
                    if (bugPath84.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath84;
                        break findCurrentBugPosition;
                    }
                }
                
                case 83: {
                    if (bugPath83.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath83;
                        break findCurrentBugPosition;
                    }
                }
                
                case 82: {
                    if (bugPath82.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath82;
                        break findCurrentBugPosition;
                    }
                }
                
                case 81: {
                    if (bugPath81.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath81;
                        break findCurrentBugPosition;
                    }
                }
                
                case 80: {
                    if (bugPath80.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath80;
                        break findCurrentBugPosition;
                    }
                }
                
                case 79: {
                    if (bugPath79.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath79;
                        break findCurrentBugPosition;
                    }
                }
                
                case 78: {
                    if (bugPath78.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath78;
                        break findCurrentBugPosition;
                    }
                }
                
                case 77: {
                    if (bugPath77.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath77;
                        break findCurrentBugPosition;
                    }
                }
                
                case 76: {
                    if (bugPath76.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath76;
                        break findCurrentBugPosition;
                    }
                }
                
                case 75: {
                    if (bugPath75.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath75;
                        break findCurrentBugPosition;
                    }
                }
                
                case 74: {
                    if (bugPath74.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath74;
                        break findCurrentBugPosition;
                    }
                }
                
                case 73: {
                    if (bugPath73.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath73;
                        break findCurrentBugPosition;
                    }
                }
                
                case 72: {
                    if (bugPath72.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath72;
                        break findCurrentBugPosition;
                    }
                }
                
                case 71: {
                    if (bugPath71.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath71;
                        break findCurrentBugPosition;
                    }
                }
                
                case 70: {
                    if (bugPath70.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath70;
                        break findCurrentBugPosition;
                    }
                }
                
                case 69: {
                    if (bugPath69.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath69;
                        break findCurrentBugPosition;
                    }
                }
                
                case 68: {
                    if (bugPath68.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath68;
                        break findCurrentBugPosition;
                    }
                }
                
                case 67: {
                    if (bugPath67.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath67;
                        break findCurrentBugPosition;
                    }
                }
                
                case 66: {
                    if (bugPath66.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath66;
                        break findCurrentBugPosition;
                    }
                }
                
                case 65: {
                    if (bugPath65.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath65;
                        break findCurrentBugPosition;
                    }
                }
                
                case 64: {
                    if (bugPath64.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath64;
                        break findCurrentBugPosition;
                    }
                }
                
                case 63: {
                    if (bugPath63.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath63;
                        break findCurrentBugPosition;
                    }
                }
                
                case 62: {
                    if (bugPath62.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath62;
                        break findCurrentBugPosition;
                    }
                }
                
                case 61: {
                    if (bugPath61.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath61;
                        break findCurrentBugPosition;
                    }
                }
                
                case 60: {
                    if (bugPath60.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath60;
                        break findCurrentBugPosition;
                    }
                }
                
                case 59: {
                    if (bugPath59.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath59;
                        break findCurrentBugPosition;
                    }
                }
                
                case 58: {
                    if (bugPath58.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath58;
                        break findCurrentBugPosition;
                    }
                }
                
                case 57: {
                    if (bugPath57.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath57;
                        break findCurrentBugPosition;
                    }
                }
                
                case 56: {
                    if (bugPath56.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath56;
                        break findCurrentBugPosition;
                    }
                }
                
                case 55: {
                    if (bugPath55.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath55;
                        break findCurrentBugPosition;
                    }
                }
                
                case 54: {
                    if (bugPath54.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath54;
                        break findCurrentBugPosition;
                    }
                }
                
                case 53: {
                    if (bugPath53.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath53;
                        break findCurrentBugPosition;
                    }
                }
                
                case 52: {
                    if (bugPath52.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath52;
                        break findCurrentBugPosition;
                    }
                }
                
                case 51: {
                    if (bugPath51.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath51;
                        break findCurrentBugPosition;
                    }
                }
                
                case 50: {
                    if (bugPath50.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath50;
                        break findCurrentBugPosition;
                    }
                }
                
                case 49: {
                    if (bugPath49.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath49;
                        break findCurrentBugPosition;
                    }
                }
                
                case 48: {
                    if (bugPath48.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath48;
                        break findCurrentBugPosition;
                    }
                }
                
                case 47: {
                    if (bugPath47.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath47;
                        break findCurrentBugPosition;
                    }
                }
                
                case 46: {
                    if (bugPath46.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath46;
                        break findCurrentBugPosition;
                    }
                }
                
                case 45: {
                    if (bugPath45.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath45;
                        break findCurrentBugPosition;
                    }
                }
                
                case 44: {
                    if (bugPath44.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath44;
                        break findCurrentBugPosition;
                    }
                }
                
                case 43: {
                    if (bugPath43.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath43;
                        break findCurrentBugPosition;
                    }
                }
                
                case 42: {
                    if (bugPath42.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath42;
                        break findCurrentBugPosition;
                    }
                }
                
                case 41: {
                    if (bugPath41.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath41;
                        break findCurrentBugPosition;
                    }
                }
                
                case 40: {
                    if (bugPath40.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath40;
                        break findCurrentBugPosition;
                    }
                }
                
                case 39: {
                    if (bugPath39.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath39;
                        break findCurrentBugPosition;
                    }
                }
                
                case 38: {
                    if (bugPath38.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath38;
                        break findCurrentBugPosition;
                    }
                }
                
                case 37: {
                    if (bugPath37.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath37;
                        break findCurrentBugPosition;
                    }
                }
                
                case 36: {
                    if (bugPath36.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath36;
                        break findCurrentBugPosition;
                    }
                }
                
                case 35: {
                    if (bugPath35.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath35;
                        break findCurrentBugPosition;
                    }
                }
                
                case 34: {
                    if (bugPath34.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath34;
                        break findCurrentBugPosition;
                    }
                }
                
                case 33: {
                    if (bugPath33.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath33;
                        break findCurrentBugPosition;
                    }
                }
                
                case 32: {
                    if (bugPath32.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath32;
                        break findCurrentBugPosition;
                    }
                }
                
                case 31: {
                    if (bugPath31.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath31;
                        break findCurrentBugPosition;
                    }
                }
                
                case 30: {
                    if (bugPath30.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath30;
                        break findCurrentBugPosition;
                    }
                }
                
                case 29: {
                    if (bugPath29.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath29;
                        break findCurrentBugPosition;
                    }
                }
                
                case 28: {
                    if (bugPath28.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath28;
                        break findCurrentBugPosition;
                    }
                }
                
                case 27: {
                    if (bugPath27.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath27;
                        break findCurrentBugPosition;
                    }
                }
                
                case 26: {
                    if (bugPath26.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath26;
                        break findCurrentBugPosition;
                    }
                }
                
                case 25: {
                    if (bugPath25.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath25;
                        break findCurrentBugPosition;
                    }
                }
                
                case 24: {
                    if (bugPath24.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath24;
                        break findCurrentBugPosition;
                    }
                }
                
                case 23: {
                    if (bugPath23.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath23;
                        break findCurrentBugPosition;
                    }
                }
                
                case 22: {
                    if (bugPath22.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath22;
                        break findCurrentBugPosition;
                    }
                }
                
                case 21: {
                    if (bugPath21.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath21;
                        break findCurrentBugPosition;
                    }
                }
                
                case 20: {
                    if (bugPath20.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath20;
                        break findCurrentBugPosition;
                    }
                }
                
                case 19: {
                    if (bugPath19.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath19;
                        break findCurrentBugPosition;
                    }
                }
                
                case 18: {
                    if (bugPath18.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath18;
                        break findCurrentBugPosition;
                    }
                }
                
                case 17: {
                    if (bugPath17.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath17;
                        break findCurrentBugPosition;
                    }
                }
                
                case 16: {
                    if (bugPath16.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath16;
                        break findCurrentBugPosition;
                    }
                }
                
                case 15: {
                    if (bugPath15.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath15;
                        break findCurrentBugPosition;
                    }
                }
                
                case 14: {
                    if (bugPath14.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath14;
                        break findCurrentBugPosition;
                    }
                }
                
                case 13: {
                    if (bugPath13.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath13;
                        break findCurrentBugPosition;
                    }
                }
                
                case 12: {
                    if (bugPath12.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath12;
                        break findCurrentBugPosition;
                    }
                }
                
                case 11: {
                    if (bugPath11.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath11;
                        break findCurrentBugPosition;
                    }
                }
                
                case 10: {
                    if (bugPath10.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath10;
                        break findCurrentBugPosition;
                    }
                }
                
                case 9: {
                    if (bugPath9.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath9;
                        break findCurrentBugPosition;
                    }
                }
                
                case 8: {
                    if (bugPath8.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath8;
                        break findCurrentBugPosition;
                    }
                }
                
                case 7: {
                    if (bugPath7.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath7;
                        break findCurrentBugPosition;
                    }
                }
                
                case 6: {
                    if (bugPath6.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath6;
                        break findCurrentBugPosition;
                    }
                }
                
                case 5: {
                    if (bugPath5.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath5;
                        break findCurrentBugPosition;
                    }
                }
                
                case 4: {
                    if (bugPath4.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath4;
                        break findCurrentBugPosition;
                    }
                }
                
                case 3: {
                    if (bugPath3.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath3;
                        break findCurrentBugPosition;
                    }
                }
                
                case 2: {
                    if (bugPath2.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath2;
                        break findCurrentBugPosition;
                    }
                }
                
                case 1: {
                    if (bugPath1.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath1;
                        break findCurrentBugPosition;
                    }
                }
                
                case 0: {
                    if (bugPath0.distanceSquaredTo(myloc) <= rc.getType().visionConeRadiusSquared) {
                        currentBugPosition = bugPath0;
                        break findCurrentBugPosition;
                    }
                }
                
                default: {
                    assert(pathLength <= 500);
                }
            }
        }
        if (currentBugPosition == null) {
            resetPathing(currentTarget);
        }
    }

    public static void appendCurrentPosition() throws GameActionException {
        switch (pathLength) {
            
            case 499 ->  {
                
                if (!bugPath498.equals(currentBugPosition))
                
                {
                    bugPath499 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 498 ->  {
                
                if (!bugPath497.equals(currentBugPosition))
                
                {
                    bugPath498 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 497 ->  {
                
                if (!bugPath496.equals(currentBugPosition))
                
                {
                    bugPath497 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 496 ->  {
                
                if (!bugPath495.equals(currentBugPosition))
                
                {
                    bugPath496 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 495 ->  {
                
                if (!bugPath494.equals(currentBugPosition))
                
                {
                    bugPath495 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 494 ->  {
                
                if (!bugPath493.equals(currentBugPosition))
                
                {
                    bugPath494 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 493 ->  {
                
                if (!bugPath492.equals(currentBugPosition))
                
                {
                    bugPath493 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 492 ->  {
                
                if (!bugPath491.equals(currentBugPosition))
                
                {
                    bugPath492 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 491 ->  {
                
                if (!bugPath490.equals(currentBugPosition))
                
                {
                    bugPath491 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 490 ->  {
                
                if (!bugPath489.equals(currentBugPosition))
                
                {
                    bugPath490 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 489 ->  {
                
                if (!bugPath488.equals(currentBugPosition))
                
                {
                    bugPath489 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 488 ->  {
                
                if (!bugPath487.equals(currentBugPosition))
                
                {
                    bugPath488 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 487 ->  {
                
                if (!bugPath486.equals(currentBugPosition))
                
                {
                    bugPath487 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 486 ->  {
                
                if (!bugPath485.equals(currentBugPosition))
                
                {
                    bugPath486 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 485 ->  {
                
                if (!bugPath484.equals(currentBugPosition))
                
                {
                    bugPath485 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 484 ->  {
                
                if (!bugPath483.equals(currentBugPosition))
                
                {
                    bugPath484 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 483 ->  {
                
                if (!bugPath482.equals(currentBugPosition))
                
                {
                    bugPath483 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 482 ->  {
                
                if (!bugPath481.equals(currentBugPosition))
                
                {
                    bugPath482 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 481 ->  {
                
                if (!bugPath480.equals(currentBugPosition))
                
                {
                    bugPath481 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 480 ->  {
                
                if (!bugPath479.equals(currentBugPosition))
                
                {
                    bugPath480 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 479 ->  {
                
                if (!bugPath478.equals(currentBugPosition))
                
                {
                    bugPath479 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 478 ->  {
                
                if (!bugPath477.equals(currentBugPosition))
                
                {
                    bugPath478 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 477 ->  {
                
                if (!bugPath476.equals(currentBugPosition))
                
                {
                    bugPath477 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 476 ->  {
                
                if (!bugPath475.equals(currentBugPosition))
                
                {
                    bugPath476 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 475 ->  {
                
                if (!bugPath474.equals(currentBugPosition))
                
                {
                    bugPath475 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 474 ->  {
                
                if (!bugPath473.equals(currentBugPosition))
                
                {
                    bugPath474 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 473 ->  {
                
                if (!bugPath472.equals(currentBugPosition))
                
                {
                    bugPath473 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 472 ->  {
                
                if (!bugPath471.equals(currentBugPosition))
                
                {
                    bugPath472 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 471 ->  {
                
                if (!bugPath470.equals(currentBugPosition))
                
                {
                    bugPath471 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 470 ->  {
                
                if (!bugPath469.equals(currentBugPosition))
                
                {
                    bugPath470 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 469 ->  {
                
                if (!bugPath468.equals(currentBugPosition))
                
                {
                    bugPath469 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 468 ->  {
                
                if (!bugPath467.equals(currentBugPosition))
                
                {
                    bugPath468 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 467 ->  {
                
                if (!bugPath466.equals(currentBugPosition))
                
                {
                    bugPath467 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 466 ->  {
                
                if (!bugPath465.equals(currentBugPosition))
                
                {
                    bugPath466 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 465 ->  {
                
                if (!bugPath464.equals(currentBugPosition))
                
                {
                    bugPath465 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 464 ->  {
                
                if (!bugPath463.equals(currentBugPosition))
                
                {
                    bugPath464 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 463 ->  {
                
                if (!bugPath462.equals(currentBugPosition))
                
                {
                    bugPath463 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 462 ->  {
                
                if (!bugPath461.equals(currentBugPosition))
                
                {
                    bugPath462 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 461 ->  {
                
                if (!bugPath460.equals(currentBugPosition))
                
                {
                    bugPath461 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 460 ->  {
                
                if (!bugPath459.equals(currentBugPosition))
                
                {
                    bugPath460 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 459 ->  {
                
                if (!bugPath458.equals(currentBugPosition))
                
                {
                    bugPath459 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 458 ->  {
                
                if (!bugPath457.equals(currentBugPosition))
                
                {
                    bugPath458 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 457 ->  {
                
                if (!bugPath456.equals(currentBugPosition))
                
                {
                    bugPath457 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 456 ->  {
                
                if (!bugPath455.equals(currentBugPosition))
                
                {
                    bugPath456 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 455 ->  {
                
                if (!bugPath454.equals(currentBugPosition))
                
                {
                    bugPath455 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 454 ->  {
                
                if (!bugPath453.equals(currentBugPosition))
                
                {
                    bugPath454 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 453 ->  {
                
                if (!bugPath452.equals(currentBugPosition))
                
                {
                    bugPath453 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 452 ->  {
                
                if (!bugPath451.equals(currentBugPosition))
                
                {
                    bugPath452 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 451 ->  {
                
                if (!bugPath450.equals(currentBugPosition))
                
                {
                    bugPath451 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 450 ->  {
                
                if (!bugPath449.equals(currentBugPosition))
                
                {
                    bugPath450 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 449 ->  {
                
                if (!bugPath448.equals(currentBugPosition))
                
                {
                    bugPath449 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 448 ->  {
                
                if (!bugPath447.equals(currentBugPosition))
                
                {
                    bugPath448 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 447 ->  {
                
                if (!bugPath446.equals(currentBugPosition))
                
                {
                    bugPath447 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 446 ->  {
                
                if (!bugPath445.equals(currentBugPosition))
                
                {
                    bugPath446 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 445 ->  {
                
                if (!bugPath444.equals(currentBugPosition))
                
                {
                    bugPath445 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 444 ->  {
                
                if (!bugPath443.equals(currentBugPosition))
                
                {
                    bugPath444 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 443 ->  {
                
                if (!bugPath442.equals(currentBugPosition))
                
                {
                    bugPath443 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 442 ->  {
                
                if (!bugPath441.equals(currentBugPosition))
                
                {
                    bugPath442 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 441 ->  {
                
                if (!bugPath440.equals(currentBugPosition))
                
                {
                    bugPath441 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 440 ->  {
                
                if (!bugPath439.equals(currentBugPosition))
                
                {
                    bugPath440 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 439 ->  {
                
                if (!bugPath438.equals(currentBugPosition))
                
                {
                    bugPath439 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 438 ->  {
                
                if (!bugPath437.equals(currentBugPosition))
                
                {
                    bugPath438 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 437 ->  {
                
                if (!bugPath436.equals(currentBugPosition))
                
                {
                    bugPath437 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 436 ->  {
                
                if (!bugPath435.equals(currentBugPosition))
                
                {
                    bugPath436 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 435 ->  {
                
                if (!bugPath434.equals(currentBugPosition))
                
                {
                    bugPath435 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 434 ->  {
                
                if (!bugPath433.equals(currentBugPosition))
                
                {
                    bugPath434 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 433 ->  {
                
                if (!bugPath432.equals(currentBugPosition))
                
                {
                    bugPath433 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 432 ->  {
                
                if (!bugPath431.equals(currentBugPosition))
                
                {
                    bugPath432 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 431 ->  {
                
                if (!bugPath430.equals(currentBugPosition))
                
                {
                    bugPath431 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 430 ->  {
                
                if (!bugPath429.equals(currentBugPosition))
                
                {
                    bugPath430 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 429 ->  {
                
                if (!bugPath428.equals(currentBugPosition))
                
                {
                    bugPath429 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 428 ->  {
                
                if (!bugPath427.equals(currentBugPosition))
                
                {
                    bugPath428 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 427 ->  {
                
                if (!bugPath426.equals(currentBugPosition))
                
                {
                    bugPath427 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 426 ->  {
                
                if (!bugPath425.equals(currentBugPosition))
                
                {
                    bugPath426 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 425 ->  {
                
                if (!bugPath424.equals(currentBugPosition))
                
                {
                    bugPath425 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 424 ->  {
                
                if (!bugPath423.equals(currentBugPosition))
                
                {
                    bugPath424 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 423 ->  {
                
                if (!bugPath422.equals(currentBugPosition))
                
                {
                    bugPath423 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 422 ->  {
                
                if (!bugPath421.equals(currentBugPosition))
                
                {
                    bugPath422 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 421 ->  {
                
                if (!bugPath420.equals(currentBugPosition))
                
                {
                    bugPath421 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 420 ->  {
                
                if (!bugPath419.equals(currentBugPosition))
                
                {
                    bugPath420 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 419 ->  {
                
                if (!bugPath418.equals(currentBugPosition))
                
                {
                    bugPath419 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 418 ->  {
                
                if (!bugPath417.equals(currentBugPosition))
                
                {
                    bugPath418 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 417 ->  {
                
                if (!bugPath416.equals(currentBugPosition))
                
                {
                    bugPath417 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 416 ->  {
                
                if (!bugPath415.equals(currentBugPosition))
                
                {
                    bugPath416 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 415 ->  {
                
                if (!bugPath414.equals(currentBugPosition))
                
                {
                    bugPath415 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 414 ->  {
                
                if (!bugPath413.equals(currentBugPosition))
                
                {
                    bugPath414 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 413 ->  {
                
                if (!bugPath412.equals(currentBugPosition))
                
                {
                    bugPath413 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 412 ->  {
                
                if (!bugPath411.equals(currentBugPosition))
                
                {
                    bugPath412 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 411 ->  {
                
                if (!bugPath410.equals(currentBugPosition))
                
                {
                    bugPath411 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 410 ->  {
                
                if (!bugPath409.equals(currentBugPosition))
                
                {
                    bugPath410 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 409 ->  {
                
                if (!bugPath408.equals(currentBugPosition))
                
                {
                    bugPath409 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 408 ->  {
                
                if (!bugPath407.equals(currentBugPosition))
                
                {
                    bugPath408 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 407 ->  {
                
                if (!bugPath406.equals(currentBugPosition))
                
                {
                    bugPath407 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 406 ->  {
                
                if (!bugPath405.equals(currentBugPosition))
                
                {
                    bugPath406 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 405 ->  {
                
                if (!bugPath404.equals(currentBugPosition))
                
                {
                    bugPath405 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 404 ->  {
                
                if (!bugPath403.equals(currentBugPosition))
                
                {
                    bugPath404 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 403 ->  {
                
                if (!bugPath402.equals(currentBugPosition))
                
                {
                    bugPath403 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 402 ->  {
                
                if (!bugPath401.equals(currentBugPosition))
                
                {
                    bugPath402 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 401 ->  {
                
                if (!bugPath400.equals(currentBugPosition))
                
                {
                    bugPath401 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 400 ->  {
                
                if (!bugPath399.equals(currentBugPosition))
                
                {
                    bugPath400 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 399 ->  {
                
                if (!bugPath398.equals(currentBugPosition))
                
                {
                    bugPath399 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 398 ->  {
                
                if (!bugPath397.equals(currentBugPosition))
                
                {
                    bugPath398 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 397 ->  {
                
                if (!bugPath396.equals(currentBugPosition))
                
                {
                    bugPath397 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 396 ->  {
                
                if (!bugPath395.equals(currentBugPosition))
                
                {
                    bugPath396 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 395 ->  {
                
                if (!bugPath394.equals(currentBugPosition))
                
                {
                    bugPath395 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 394 ->  {
                
                if (!bugPath393.equals(currentBugPosition))
                
                {
                    bugPath394 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 393 ->  {
                
                if (!bugPath392.equals(currentBugPosition))
                
                {
                    bugPath393 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 392 ->  {
                
                if (!bugPath391.equals(currentBugPosition))
                
                {
                    bugPath392 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 391 ->  {
                
                if (!bugPath390.equals(currentBugPosition))
                
                {
                    bugPath391 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 390 ->  {
                
                if (!bugPath389.equals(currentBugPosition))
                
                {
                    bugPath390 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 389 ->  {
                
                if (!bugPath388.equals(currentBugPosition))
                
                {
                    bugPath389 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 388 ->  {
                
                if (!bugPath387.equals(currentBugPosition))
                
                {
                    bugPath388 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 387 ->  {
                
                if (!bugPath386.equals(currentBugPosition))
                
                {
                    bugPath387 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 386 ->  {
                
                if (!bugPath385.equals(currentBugPosition))
                
                {
                    bugPath386 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 385 ->  {
                
                if (!bugPath384.equals(currentBugPosition))
                
                {
                    bugPath385 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 384 ->  {
                
                if (!bugPath383.equals(currentBugPosition))
                
                {
                    bugPath384 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 383 ->  {
                
                if (!bugPath382.equals(currentBugPosition))
                
                {
                    bugPath383 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 382 ->  {
                
                if (!bugPath381.equals(currentBugPosition))
                
                {
                    bugPath382 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 381 ->  {
                
                if (!bugPath380.equals(currentBugPosition))
                
                {
                    bugPath381 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 380 ->  {
                
                if (!bugPath379.equals(currentBugPosition))
                
                {
                    bugPath380 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 379 ->  {
                
                if (!bugPath378.equals(currentBugPosition))
                
                {
                    bugPath379 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 378 ->  {
                
                if (!bugPath377.equals(currentBugPosition))
                
                {
                    bugPath378 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 377 ->  {
                
                if (!bugPath376.equals(currentBugPosition))
                
                {
                    bugPath377 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 376 ->  {
                
                if (!bugPath375.equals(currentBugPosition))
                
                {
                    bugPath376 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 375 ->  {
                
                if (!bugPath374.equals(currentBugPosition))
                
                {
                    bugPath375 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 374 ->  {
                
                if (!bugPath373.equals(currentBugPosition))
                
                {
                    bugPath374 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 373 ->  {
                
                if (!bugPath372.equals(currentBugPosition))
                
                {
                    bugPath373 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 372 ->  {
                
                if (!bugPath371.equals(currentBugPosition))
                
                {
                    bugPath372 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 371 ->  {
                
                if (!bugPath370.equals(currentBugPosition))
                
                {
                    bugPath371 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 370 ->  {
                
                if (!bugPath369.equals(currentBugPosition))
                
                {
                    bugPath370 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 369 ->  {
                
                if (!bugPath368.equals(currentBugPosition))
                
                {
                    bugPath369 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 368 ->  {
                
                if (!bugPath367.equals(currentBugPosition))
                
                {
                    bugPath368 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 367 ->  {
                
                if (!bugPath366.equals(currentBugPosition))
                
                {
                    bugPath367 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 366 ->  {
                
                if (!bugPath365.equals(currentBugPosition))
                
                {
                    bugPath366 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 365 ->  {
                
                if (!bugPath364.equals(currentBugPosition))
                
                {
                    bugPath365 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 364 ->  {
                
                if (!bugPath363.equals(currentBugPosition))
                
                {
                    bugPath364 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 363 ->  {
                
                if (!bugPath362.equals(currentBugPosition))
                
                {
                    bugPath363 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 362 ->  {
                
                if (!bugPath361.equals(currentBugPosition))
                
                {
                    bugPath362 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 361 ->  {
                
                if (!bugPath360.equals(currentBugPosition))
                
                {
                    bugPath361 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 360 ->  {
                
                if (!bugPath359.equals(currentBugPosition))
                
                {
                    bugPath360 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 359 ->  {
                
                if (!bugPath358.equals(currentBugPosition))
                
                {
                    bugPath359 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 358 ->  {
                
                if (!bugPath357.equals(currentBugPosition))
                
                {
                    bugPath358 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 357 ->  {
                
                if (!bugPath356.equals(currentBugPosition))
                
                {
                    bugPath357 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 356 ->  {
                
                if (!bugPath355.equals(currentBugPosition))
                
                {
                    bugPath356 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 355 ->  {
                
                if (!bugPath354.equals(currentBugPosition))
                
                {
                    bugPath355 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 354 ->  {
                
                if (!bugPath353.equals(currentBugPosition))
                
                {
                    bugPath354 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 353 ->  {
                
                if (!bugPath352.equals(currentBugPosition))
                
                {
                    bugPath353 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 352 ->  {
                
                if (!bugPath351.equals(currentBugPosition))
                
                {
                    bugPath352 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 351 ->  {
                
                if (!bugPath350.equals(currentBugPosition))
                
                {
                    bugPath351 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 350 ->  {
                
                if (!bugPath349.equals(currentBugPosition))
                
                {
                    bugPath350 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 349 ->  {
                
                if (!bugPath348.equals(currentBugPosition))
                
                {
                    bugPath349 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 348 ->  {
                
                if (!bugPath347.equals(currentBugPosition))
                
                {
                    bugPath348 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 347 ->  {
                
                if (!bugPath346.equals(currentBugPosition))
                
                {
                    bugPath347 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 346 ->  {
                
                if (!bugPath345.equals(currentBugPosition))
                
                {
                    bugPath346 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 345 ->  {
                
                if (!bugPath344.equals(currentBugPosition))
                
                {
                    bugPath345 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 344 ->  {
                
                if (!bugPath343.equals(currentBugPosition))
                
                {
                    bugPath344 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 343 ->  {
                
                if (!bugPath342.equals(currentBugPosition))
                
                {
                    bugPath343 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 342 ->  {
                
                if (!bugPath341.equals(currentBugPosition))
                
                {
                    bugPath342 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 341 ->  {
                
                if (!bugPath340.equals(currentBugPosition))
                
                {
                    bugPath341 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 340 ->  {
                
                if (!bugPath339.equals(currentBugPosition))
                
                {
                    bugPath340 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 339 ->  {
                
                if (!bugPath338.equals(currentBugPosition))
                
                {
                    bugPath339 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 338 ->  {
                
                if (!bugPath337.equals(currentBugPosition))
                
                {
                    bugPath338 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 337 ->  {
                
                if (!bugPath336.equals(currentBugPosition))
                
                {
                    bugPath337 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 336 ->  {
                
                if (!bugPath335.equals(currentBugPosition))
                
                {
                    bugPath336 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 335 ->  {
                
                if (!bugPath334.equals(currentBugPosition))
                
                {
                    bugPath335 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 334 ->  {
                
                if (!bugPath333.equals(currentBugPosition))
                
                {
                    bugPath334 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 333 ->  {
                
                if (!bugPath332.equals(currentBugPosition))
                
                {
                    bugPath333 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 332 ->  {
                
                if (!bugPath331.equals(currentBugPosition))
                
                {
                    bugPath332 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 331 ->  {
                
                if (!bugPath330.equals(currentBugPosition))
                
                {
                    bugPath331 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 330 ->  {
                
                if (!bugPath329.equals(currentBugPosition))
                
                {
                    bugPath330 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 329 ->  {
                
                if (!bugPath328.equals(currentBugPosition))
                
                {
                    bugPath329 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 328 ->  {
                
                if (!bugPath327.equals(currentBugPosition))
                
                {
                    bugPath328 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 327 ->  {
                
                if (!bugPath326.equals(currentBugPosition))
                
                {
                    bugPath327 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 326 ->  {
                
                if (!bugPath325.equals(currentBugPosition))
                
                {
                    bugPath326 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 325 ->  {
                
                if (!bugPath324.equals(currentBugPosition))
                
                {
                    bugPath325 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 324 ->  {
                
                if (!bugPath323.equals(currentBugPosition))
                
                {
                    bugPath324 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 323 ->  {
                
                if (!bugPath322.equals(currentBugPosition))
                
                {
                    bugPath323 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 322 ->  {
                
                if (!bugPath321.equals(currentBugPosition))
                
                {
                    bugPath322 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 321 ->  {
                
                if (!bugPath320.equals(currentBugPosition))
                
                {
                    bugPath321 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 320 ->  {
                
                if (!bugPath319.equals(currentBugPosition))
                
                {
                    bugPath320 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 319 ->  {
                
                if (!bugPath318.equals(currentBugPosition))
                
                {
                    bugPath319 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 318 ->  {
                
                if (!bugPath317.equals(currentBugPosition))
                
                {
                    bugPath318 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 317 ->  {
                
                if (!bugPath316.equals(currentBugPosition))
                
                {
                    bugPath317 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 316 ->  {
                
                if (!bugPath315.equals(currentBugPosition))
                
                {
                    bugPath316 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 315 ->  {
                
                if (!bugPath314.equals(currentBugPosition))
                
                {
                    bugPath315 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 314 ->  {
                
                if (!bugPath313.equals(currentBugPosition))
                
                {
                    bugPath314 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 313 ->  {
                
                if (!bugPath312.equals(currentBugPosition))
                
                {
                    bugPath313 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 312 ->  {
                
                if (!bugPath311.equals(currentBugPosition))
                
                {
                    bugPath312 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 311 ->  {
                
                if (!bugPath310.equals(currentBugPosition))
                
                {
                    bugPath311 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 310 ->  {
                
                if (!bugPath309.equals(currentBugPosition))
                
                {
                    bugPath310 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 309 ->  {
                
                if (!bugPath308.equals(currentBugPosition))
                
                {
                    bugPath309 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 308 ->  {
                
                if (!bugPath307.equals(currentBugPosition))
                
                {
                    bugPath308 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 307 ->  {
                
                if (!bugPath306.equals(currentBugPosition))
                
                {
                    bugPath307 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 306 ->  {
                
                if (!bugPath305.equals(currentBugPosition))
                
                {
                    bugPath306 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 305 ->  {
                
                if (!bugPath304.equals(currentBugPosition))
                
                {
                    bugPath305 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 304 ->  {
                
                if (!bugPath303.equals(currentBugPosition))
                
                {
                    bugPath304 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 303 ->  {
                
                if (!bugPath302.equals(currentBugPosition))
                
                {
                    bugPath303 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 302 ->  {
                
                if (!bugPath301.equals(currentBugPosition))
                
                {
                    bugPath302 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 301 ->  {
                
                if (!bugPath300.equals(currentBugPosition))
                
                {
                    bugPath301 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 300 ->  {
                
                if (!bugPath299.equals(currentBugPosition))
                
                {
                    bugPath300 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 299 ->  {
                
                if (!bugPath298.equals(currentBugPosition))
                
                {
                    bugPath299 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 298 ->  {
                
                if (!bugPath297.equals(currentBugPosition))
                
                {
                    bugPath298 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 297 ->  {
                
                if (!bugPath296.equals(currentBugPosition))
                
                {
                    bugPath297 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 296 ->  {
                
                if (!bugPath295.equals(currentBugPosition))
                
                {
                    bugPath296 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 295 ->  {
                
                if (!bugPath294.equals(currentBugPosition))
                
                {
                    bugPath295 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 294 ->  {
                
                if (!bugPath293.equals(currentBugPosition))
                
                {
                    bugPath294 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 293 ->  {
                
                if (!bugPath292.equals(currentBugPosition))
                
                {
                    bugPath293 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 292 ->  {
                
                if (!bugPath291.equals(currentBugPosition))
                
                {
                    bugPath292 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 291 ->  {
                
                if (!bugPath290.equals(currentBugPosition))
                
                {
                    bugPath291 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 290 ->  {
                
                if (!bugPath289.equals(currentBugPosition))
                
                {
                    bugPath290 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 289 ->  {
                
                if (!bugPath288.equals(currentBugPosition))
                
                {
                    bugPath289 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 288 ->  {
                
                if (!bugPath287.equals(currentBugPosition))
                
                {
                    bugPath288 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 287 ->  {
                
                if (!bugPath286.equals(currentBugPosition))
                
                {
                    bugPath287 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 286 ->  {
                
                if (!bugPath285.equals(currentBugPosition))
                
                {
                    bugPath286 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 285 ->  {
                
                if (!bugPath284.equals(currentBugPosition))
                
                {
                    bugPath285 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 284 ->  {
                
                if (!bugPath283.equals(currentBugPosition))
                
                {
                    bugPath284 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 283 ->  {
                
                if (!bugPath282.equals(currentBugPosition))
                
                {
                    bugPath283 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 282 ->  {
                
                if (!bugPath281.equals(currentBugPosition))
                
                {
                    bugPath282 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 281 ->  {
                
                if (!bugPath280.equals(currentBugPosition))
                
                {
                    bugPath281 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 280 ->  {
                
                if (!bugPath279.equals(currentBugPosition))
                
                {
                    bugPath280 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 279 ->  {
                
                if (!bugPath278.equals(currentBugPosition))
                
                {
                    bugPath279 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 278 ->  {
                
                if (!bugPath277.equals(currentBugPosition))
                
                {
                    bugPath278 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 277 ->  {
                
                if (!bugPath276.equals(currentBugPosition))
                
                {
                    bugPath277 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 276 ->  {
                
                if (!bugPath275.equals(currentBugPosition))
                
                {
                    bugPath276 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 275 ->  {
                
                if (!bugPath274.equals(currentBugPosition))
                
                {
                    bugPath275 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 274 ->  {
                
                if (!bugPath273.equals(currentBugPosition))
                
                {
                    bugPath274 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 273 ->  {
                
                if (!bugPath272.equals(currentBugPosition))
                
                {
                    bugPath273 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 272 ->  {
                
                if (!bugPath271.equals(currentBugPosition))
                
                {
                    bugPath272 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 271 ->  {
                
                if (!bugPath270.equals(currentBugPosition))
                
                {
                    bugPath271 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 270 ->  {
                
                if (!bugPath269.equals(currentBugPosition))
                
                {
                    bugPath270 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 269 ->  {
                
                if (!bugPath268.equals(currentBugPosition))
                
                {
                    bugPath269 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 268 ->  {
                
                if (!bugPath267.equals(currentBugPosition))
                
                {
                    bugPath268 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 267 ->  {
                
                if (!bugPath266.equals(currentBugPosition))
                
                {
                    bugPath267 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 266 ->  {
                
                if (!bugPath265.equals(currentBugPosition))
                
                {
                    bugPath266 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 265 ->  {
                
                if (!bugPath264.equals(currentBugPosition))
                
                {
                    bugPath265 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 264 ->  {
                
                if (!bugPath263.equals(currentBugPosition))
                
                {
                    bugPath264 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 263 ->  {
                
                if (!bugPath262.equals(currentBugPosition))
                
                {
                    bugPath263 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 262 ->  {
                
                if (!bugPath261.equals(currentBugPosition))
                
                {
                    bugPath262 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 261 ->  {
                
                if (!bugPath260.equals(currentBugPosition))
                
                {
                    bugPath261 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 260 ->  {
                
                if (!bugPath259.equals(currentBugPosition))
                
                {
                    bugPath260 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 259 ->  {
                
                if (!bugPath258.equals(currentBugPosition))
                
                {
                    bugPath259 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 258 ->  {
                
                if (!bugPath257.equals(currentBugPosition))
                
                {
                    bugPath258 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 257 ->  {
                
                if (!bugPath256.equals(currentBugPosition))
                
                {
                    bugPath257 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 256 ->  {
                
                if (!bugPath255.equals(currentBugPosition))
                
                {
                    bugPath256 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 255 ->  {
                
                if (!bugPath254.equals(currentBugPosition))
                
                {
                    bugPath255 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 254 ->  {
                
                if (!bugPath253.equals(currentBugPosition))
                
                {
                    bugPath254 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 253 ->  {
                
                if (!bugPath252.equals(currentBugPosition))
                
                {
                    bugPath253 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 252 ->  {
                
                if (!bugPath251.equals(currentBugPosition))
                
                {
                    bugPath252 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 251 ->  {
                
                if (!bugPath250.equals(currentBugPosition))
                
                {
                    bugPath251 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 250 ->  {
                
                if (!bugPath249.equals(currentBugPosition))
                
                {
                    bugPath250 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 249 ->  {
                
                if (!bugPath248.equals(currentBugPosition))
                
                {
                    bugPath249 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 248 ->  {
                
                if (!bugPath247.equals(currentBugPosition))
                
                {
                    bugPath248 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 247 ->  {
                
                if (!bugPath246.equals(currentBugPosition))
                
                {
                    bugPath247 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 246 ->  {
                
                if (!bugPath245.equals(currentBugPosition))
                
                {
                    bugPath246 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 245 ->  {
                
                if (!bugPath244.equals(currentBugPosition))
                
                {
                    bugPath245 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 244 ->  {
                
                if (!bugPath243.equals(currentBugPosition))
                
                {
                    bugPath244 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 243 ->  {
                
                if (!bugPath242.equals(currentBugPosition))
                
                {
                    bugPath243 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 242 ->  {
                
                if (!bugPath241.equals(currentBugPosition))
                
                {
                    bugPath242 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 241 ->  {
                
                if (!bugPath240.equals(currentBugPosition))
                
                {
                    bugPath241 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 240 ->  {
                
                if (!bugPath239.equals(currentBugPosition))
                
                {
                    bugPath240 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 239 ->  {
                
                if (!bugPath238.equals(currentBugPosition))
                
                {
                    bugPath239 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 238 ->  {
                
                if (!bugPath237.equals(currentBugPosition))
                
                {
                    bugPath238 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 237 ->  {
                
                if (!bugPath236.equals(currentBugPosition))
                
                {
                    bugPath237 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 236 ->  {
                
                if (!bugPath235.equals(currentBugPosition))
                
                {
                    bugPath236 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 235 ->  {
                
                if (!bugPath234.equals(currentBugPosition))
                
                {
                    bugPath235 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 234 ->  {
                
                if (!bugPath233.equals(currentBugPosition))
                
                {
                    bugPath234 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 233 ->  {
                
                if (!bugPath232.equals(currentBugPosition))
                
                {
                    bugPath233 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 232 ->  {
                
                if (!bugPath231.equals(currentBugPosition))
                
                {
                    bugPath232 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 231 ->  {
                
                if (!bugPath230.equals(currentBugPosition))
                
                {
                    bugPath231 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 230 ->  {
                
                if (!bugPath229.equals(currentBugPosition))
                
                {
                    bugPath230 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 229 ->  {
                
                if (!bugPath228.equals(currentBugPosition))
                
                {
                    bugPath229 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 228 ->  {
                
                if (!bugPath227.equals(currentBugPosition))
                
                {
                    bugPath228 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 227 ->  {
                
                if (!bugPath226.equals(currentBugPosition))
                
                {
                    bugPath227 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 226 ->  {
                
                if (!bugPath225.equals(currentBugPosition))
                
                {
                    bugPath226 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 225 ->  {
                
                if (!bugPath224.equals(currentBugPosition))
                
                {
                    bugPath225 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 224 ->  {
                
                if (!bugPath223.equals(currentBugPosition))
                
                {
                    bugPath224 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 223 ->  {
                
                if (!bugPath222.equals(currentBugPosition))
                
                {
                    bugPath223 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 222 ->  {
                
                if (!bugPath221.equals(currentBugPosition))
                
                {
                    bugPath222 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 221 ->  {
                
                if (!bugPath220.equals(currentBugPosition))
                
                {
                    bugPath221 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 220 ->  {
                
                if (!bugPath219.equals(currentBugPosition))
                
                {
                    bugPath220 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 219 ->  {
                
                if (!bugPath218.equals(currentBugPosition))
                
                {
                    bugPath219 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 218 ->  {
                
                if (!bugPath217.equals(currentBugPosition))
                
                {
                    bugPath218 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 217 ->  {
                
                if (!bugPath216.equals(currentBugPosition))
                
                {
                    bugPath217 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 216 ->  {
                
                if (!bugPath215.equals(currentBugPosition))
                
                {
                    bugPath216 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 215 ->  {
                
                if (!bugPath214.equals(currentBugPosition))
                
                {
                    bugPath215 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 214 ->  {
                
                if (!bugPath213.equals(currentBugPosition))
                
                {
                    bugPath214 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 213 ->  {
                
                if (!bugPath212.equals(currentBugPosition))
                
                {
                    bugPath213 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 212 ->  {
                
                if (!bugPath211.equals(currentBugPosition))
                
                {
                    bugPath212 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 211 ->  {
                
                if (!bugPath210.equals(currentBugPosition))
                
                {
                    bugPath211 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 210 ->  {
                
                if (!bugPath209.equals(currentBugPosition))
                
                {
                    bugPath210 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 209 ->  {
                
                if (!bugPath208.equals(currentBugPosition))
                
                {
                    bugPath209 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 208 ->  {
                
                if (!bugPath207.equals(currentBugPosition))
                
                {
                    bugPath208 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 207 ->  {
                
                if (!bugPath206.equals(currentBugPosition))
                
                {
                    bugPath207 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 206 ->  {
                
                if (!bugPath205.equals(currentBugPosition))
                
                {
                    bugPath206 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 205 ->  {
                
                if (!bugPath204.equals(currentBugPosition))
                
                {
                    bugPath205 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 204 ->  {
                
                if (!bugPath203.equals(currentBugPosition))
                
                {
                    bugPath204 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 203 ->  {
                
                if (!bugPath202.equals(currentBugPosition))
                
                {
                    bugPath203 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 202 ->  {
                
                if (!bugPath201.equals(currentBugPosition))
                
                {
                    bugPath202 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 201 ->  {
                
                if (!bugPath200.equals(currentBugPosition))
                
                {
                    bugPath201 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 200 ->  {
                
                if (!bugPath199.equals(currentBugPosition))
                
                {
                    bugPath200 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 199 ->  {
                
                if (!bugPath198.equals(currentBugPosition))
                
                {
                    bugPath199 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 198 ->  {
                
                if (!bugPath197.equals(currentBugPosition))
                
                {
                    bugPath198 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 197 ->  {
                
                if (!bugPath196.equals(currentBugPosition))
                
                {
                    bugPath197 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 196 ->  {
                
                if (!bugPath195.equals(currentBugPosition))
                
                {
                    bugPath196 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 195 ->  {
                
                if (!bugPath194.equals(currentBugPosition))
                
                {
                    bugPath195 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 194 ->  {
                
                if (!bugPath193.equals(currentBugPosition))
                
                {
                    bugPath194 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 193 ->  {
                
                if (!bugPath192.equals(currentBugPosition))
                
                {
                    bugPath193 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 192 ->  {
                
                if (!bugPath191.equals(currentBugPosition))
                
                {
                    bugPath192 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 191 ->  {
                
                if (!bugPath190.equals(currentBugPosition))
                
                {
                    bugPath191 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 190 ->  {
                
                if (!bugPath189.equals(currentBugPosition))
                
                {
                    bugPath190 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 189 ->  {
                
                if (!bugPath188.equals(currentBugPosition))
                
                {
                    bugPath189 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 188 ->  {
                
                if (!bugPath187.equals(currentBugPosition))
                
                {
                    bugPath188 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 187 ->  {
                
                if (!bugPath186.equals(currentBugPosition))
                
                {
                    bugPath187 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 186 ->  {
                
                if (!bugPath185.equals(currentBugPosition))
                
                {
                    bugPath186 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 185 ->  {
                
                if (!bugPath184.equals(currentBugPosition))
                
                {
                    bugPath185 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 184 ->  {
                
                if (!bugPath183.equals(currentBugPosition))
                
                {
                    bugPath184 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 183 ->  {
                
                if (!bugPath182.equals(currentBugPosition))
                
                {
                    bugPath183 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 182 ->  {
                
                if (!bugPath181.equals(currentBugPosition))
                
                {
                    bugPath182 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 181 ->  {
                
                if (!bugPath180.equals(currentBugPosition))
                
                {
                    bugPath181 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 180 ->  {
                
                if (!bugPath179.equals(currentBugPosition))
                
                {
                    bugPath180 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 179 ->  {
                
                if (!bugPath178.equals(currentBugPosition))
                
                {
                    bugPath179 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 178 ->  {
                
                if (!bugPath177.equals(currentBugPosition))
                
                {
                    bugPath178 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 177 ->  {
                
                if (!bugPath176.equals(currentBugPosition))
                
                {
                    bugPath177 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 176 ->  {
                
                if (!bugPath175.equals(currentBugPosition))
                
                {
                    bugPath176 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 175 ->  {
                
                if (!bugPath174.equals(currentBugPosition))
                
                {
                    bugPath175 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 174 ->  {
                
                if (!bugPath173.equals(currentBugPosition))
                
                {
                    bugPath174 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 173 ->  {
                
                if (!bugPath172.equals(currentBugPosition))
                
                {
                    bugPath173 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 172 ->  {
                
                if (!bugPath171.equals(currentBugPosition))
                
                {
                    bugPath172 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 171 ->  {
                
                if (!bugPath170.equals(currentBugPosition))
                
                {
                    bugPath171 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 170 ->  {
                
                if (!bugPath169.equals(currentBugPosition))
                
                {
                    bugPath170 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 169 ->  {
                
                if (!bugPath168.equals(currentBugPosition))
                
                {
                    bugPath169 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 168 ->  {
                
                if (!bugPath167.equals(currentBugPosition))
                
                {
                    bugPath168 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 167 ->  {
                
                if (!bugPath166.equals(currentBugPosition))
                
                {
                    bugPath167 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 166 ->  {
                
                if (!bugPath165.equals(currentBugPosition))
                
                {
                    bugPath166 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 165 ->  {
                
                if (!bugPath164.equals(currentBugPosition))
                
                {
                    bugPath165 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 164 ->  {
                
                if (!bugPath163.equals(currentBugPosition))
                
                {
                    bugPath164 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 163 ->  {
                
                if (!bugPath162.equals(currentBugPosition))
                
                {
                    bugPath163 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 162 ->  {
                
                if (!bugPath161.equals(currentBugPosition))
                
                {
                    bugPath162 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 161 ->  {
                
                if (!bugPath160.equals(currentBugPosition))
                
                {
                    bugPath161 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 160 ->  {
                
                if (!bugPath159.equals(currentBugPosition))
                
                {
                    bugPath160 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 159 ->  {
                
                if (!bugPath158.equals(currentBugPosition))
                
                {
                    bugPath159 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 158 ->  {
                
                if (!bugPath157.equals(currentBugPosition))
                
                {
                    bugPath158 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 157 ->  {
                
                if (!bugPath156.equals(currentBugPosition))
                
                {
                    bugPath157 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 156 ->  {
                
                if (!bugPath155.equals(currentBugPosition))
                
                {
                    bugPath156 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 155 ->  {
                
                if (!bugPath154.equals(currentBugPosition))
                
                {
                    bugPath155 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 154 ->  {
                
                if (!bugPath153.equals(currentBugPosition))
                
                {
                    bugPath154 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 153 ->  {
                
                if (!bugPath152.equals(currentBugPosition))
                
                {
                    bugPath153 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 152 ->  {
                
                if (!bugPath151.equals(currentBugPosition))
                
                {
                    bugPath152 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 151 ->  {
                
                if (!bugPath150.equals(currentBugPosition))
                
                {
                    bugPath151 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 150 ->  {
                
                if (!bugPath149.equals(currentBugPosition))
                
                {
                    bugPath150 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 149 ->  {
                
                if (!bugPath148.equals(currentBugPosition))
                
                {
                    bugPath149 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 148 ->  {
                
                if (!bugPath147.equals(currentBugPosition))
                
                {
                    bugPath148 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 147 ->  {
                
                if (!bugPath146.equals(currentBugPosition))
                
                {
                    bugPath147 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 146 ->  {
                
                if (!bugPath145.equals(currentBugPosition))
                
                {
                    bugPath146 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 145 ->  {
                
                if (!bugPath144.equals(currentBugPosition))
                
                {
                    bugPath145 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 144 ->  {
                
                if (!bugPath143.equals(currentBugPosition))
                
                {
                    bugPath144 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 143 ->  {
                
                if (!bugPath142.equals(currentBugPosition))
                
                {
                    bugPath143 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 142 ->  {
                
                if (!bugPath141.equals(currentBugPosition))
                
                {
                    bugPath142 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 141 ->  {
                
                if (!bugPath140.equals(currentBugPosition))
                
                {
                    bugPath141 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 140 ->  {
                
                if (!bugPath139.equals(currentBugPosition))
                
                {
                    bugPath140 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 139 ->  {
                
                if (!bugPath138.equals(currentBugPosition))
                
                {
                    bugPath139 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 138 ->  {
                
                if (!bugPath137.equals(currentBugPosition))
                
                {
                    bugPath138 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 137 ->  {
                
                if (!bugPath136.equals(currentBugPosition))
                
                {
                    bugPath137 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 136 ->  {
                
                if (!bugPath135.equals(currentBugPosition))
                
                {
                    bugPath136 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 135 ->  {
                
                if (!bugPath134.equals(currentBugPosition))
                
                {
                    bugPath135 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 134 ->  {
                
                if (!bugPath133.equals(currentBugPosition))
                
                {
                    bugPath134 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 133 ->  {
                
                if (!bugPath132.equals(currentBugPosition))
                
                {
                    bugPath133 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 132 ->  {
                
                if (!bugPath131.equals(currentBugPosition))
                
                {
                    bugPath132 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 131 ->  {
                
                if (!bugPath130.equals(currentBugPosition))
                
                {
                    bugPath131 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 130 ->  {
                
                if (!bugPath129.equals(currentBugPosition))
                
                {
                    bugPath130 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 129 ->  {
                
                if (!bugPath128.equals(currentBugPosition))
                
                {
                    bugPath129 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 128 ->  {
                
                if (!bugPath127.equals(currentBugPosition))
                
                {
                    bugPath128 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 127 ->  {
                
                if (!bugPath126.equals(currentBugPosition))
                
                {
                    bugPath127 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 126 ->  {
                
                if (!bugPath125.equals(currentBugPosition))
                
                {
                    bugPath126 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 125 ->  {
                
                if (!bugPath124.equals(currentBugPosition))
                
                {
                    bugPath125 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 124 ->  {
                
                if (!bugPath123.equals(currentBugPosition))
                
                {
                    bugPath124 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 123 ->  {
                
                if (!bugPath122.equals(currentBugPosition))
                
                {
                    bugPath123 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 122 ->  {
                
                if (!bugPath121.equals(currentBugPosition))
                
                {
                    bugPath122 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 121 ->  {
                
                if (!bugPath120.equals(currentBugPosition))
                
                {
                    bugPath121 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 120 ->  {
                
                if (!bugPath119.equals(currentBugPosition))
                
                {
                    bugPath120 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 119 ->  {
                
                if (!bugPath118.equals(currentBugPosition))
                
                {
                    bugPath119 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 118 ->  {
                
                if (!bugPath117.equals(currentBugPosition))
                
                {
                    bugPath118 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 117 ->  {
                
                if (!bugPath116.equals(currentBugPosition))
                
                {
                    bugPath117 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 116 ->  {
                
                if (!bugPath115.equals(currentBugPosition))
                
                {
                    bugPath116 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 115 ->  {
                
                if (!bugPath114.equals(currentBugPosition))
                
                {
                    bugPath115 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 114 ->  {
                
                if (!bugPath113.equals(currentBugPosition))
                
                {
                    bugPath114 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 113 ->  {
                
                if (!bugPath112.equals(currentBugPosition))
                
                {
                    bugPath113 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 112 ->  {
                
                if (!bugPath111.equals(currentBugPosition))
                
                {
                    bugPath112 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 111 ->  {
                
                if (!bugPath110.equals(currentBugPosition))
                
                {
                    bugPath111 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 110 ->  {
                
                if (!bugPath109.equals(currentBugPosition))
                
                {
                    bugPath110 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 109 ->  {
                
                if (!bugPath108.equals(currentBugPosition))
                
                {
                    bugPath109 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 108 ->  {
                
                if (!bugPath107.equals(currentBugPosition))
                
                {
                    bugPath108 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 107 ->  {
                
                if (!bugPath106.equals(currentBugPosition))
                
                {
                    bugPath107 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 106 ->  {
                
                if (!bugPath105.equals(currentBugPosition))
                
                {
                    bugPath106 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 105 ->  {
                
                if (!bugPath104.equals(currentBugPosition))
                
                {
                    bugPath105 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 104 ->  {
                
                if (!bugPath103.equals(currentBugPosition))
                
                {
                    bugPath104 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 103 ->  {
                
                if (!bugPath102.equals(currentBugPosition))
                
                {
                    bugPath103 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 102 ->  {
                
                if (!bugPath101.equals(currentBugPosition))
                
                {
                    bugPath102 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 101 ->  {
                
                if (!bugPath100.equals(currentBugPosition))
                
                {
                    bugPath101 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 100 ->  {
                
                if (!bugPath99.equals(currentBugPosition))
                
                {
                    bugPath100 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 99 ->  {
                
                if (!bugPath98.equals(currentBugPosition))
                
                {
                    bugPath99 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 98 ->  {
                
                if (!bugPath97.equals(currentBugPosition))
                
                {
                    bugPath98 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 97 ->  {
                
                if (!bugPath96.equals(currentBugPosition))
                
                {
                    bugPath97 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 96 ->  {
                
                if (!bugPath95.equals(currentBugPosition))
                
                {
                    bugPath96 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 95 ->  {
                
                if (!bugPath94.equals(currentBugPosition))
                
                {
                    bugPath95 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 94 ->  {
                
                if (!bugPath93.equals(currentBugPosition))
                
                {
                    bugPath94 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 93 ->  {
                
                if (!bugPath92.equals(currentBugPosition))
                
                {
                    bugPath93 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 92 ->  {
                
                if (!bugPath91.equals(currentBugPosition))
                
                {
                    bugPath92 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 91 ->  {
                
                if (!bugPath90.equals(currentBugPosition))
                
                {
                    bugPath91 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 90 ->  {
                
                if (!bugPath89.equals(currentBugPosition))
                
                {
                    bugPath90 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 89 ->  {
                
                if (!bugPath88.equals(currentBugPosition))
                
                {
                    bugPath89 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 88 ->  {
                
                if (!bugPath87.equals(currentBugPosition))
                
                {
                    bugPath88 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 87 ->  {
                
                if (!bugPath86.equals(currentBugPosition))
                
                {
                    bugPath87 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 86 ->  {
                
                if (!bugPath85.equals(currentBugPosition))
                
                {
                    bugPath86 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 85 ->  {
                
                if (!bugPath84.equals(currentBugPosition))
                
                {
                    bugPath85 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 84 ->  {
                
                if (!bugPath83.equals(currentBugPosition))
                
                {
                    bugPath84 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 83 ->  {
                
                if (!bugPath82.equals(currentBugPosition))
                
                {
                    bugPath83 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 82 ->  {
                
                if (!bugPath81.equals(currentBugPosition))
                
                {
                    bugPath82 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 81 ->  {
                
                if (!bugPath80.equals(currentBugPosition))
                
                {
                    bugPath81 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 80 ->  {
                
                if (!bugPath79.equals(currentBugPosition))
                
                {
                    bugPath80 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 79 ->  {
                
                if (!bugPath78.equals(currentBugPosition))
                
                {
                    bugPath79 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 78 ->  {
                
                if (!bugPath77.equals(currentBugPosition))
                
                {
                    bugPath78 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 77 ->  {
                
                if (!bugPath76.equals(currentBugPosition))
                
                {
                    bugPath77 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 76 ->  {
                
                if (!bugPath75.equals(currentBugPosition))
                
                {
                    bugPath76 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 75 ->  {
                
                if (!bugPath74.equals(currentBugPosition))
                
                {
                    bugPath75 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 74 ->  {
                
                if (!bugPath73.equals(currentBugPosition))
                
                {
                    bugPath74 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 73 ->  {
                
                if (!bugPath72.equals(currentBugPosition))
                
                {
                    bugPath73 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 72 ->  {
                
                if (!bugPath71.equals(currentBugPosition))
                
                {
                    bugPath72 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 71 ->  {
                
                if (!bugPath70.equals(currentBugPosition))
                
                {
                    bugPath71 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 70 ->  {
                
                if (!bugPath69.equals(currentBugPosition))
                
                {
                    bugPath70 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 69 ->  {
                
                if (!bugPath68.equals(currentBugPosition))
                
                {
                    bugPath69 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 68 ->  {
                
                if (!bugPath67.equals(currentBugPosition))
                
                {
                    bugPath68 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 67 ->  {
                
                if (!bugPath66.equals(currentBugPosition))
                
                {
                    bugPath67 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 66 ->  {
                
                if (!bugPath65.equals(currentBugPosition))
                
                {
                    bugPath66 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 65 ->  {
                
                if (!bugPath64.equals(currentBugPosition))
                
                {
                    bugPath65 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 64 ->  {
                
                if (!bugPath63.equals(currentBugPosition))
                
                {
                    bugPath64 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 63 ->  {
                
                if (!bugPath62.equals(currentBugPosition))
                
                {
                    bugPath63 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 62 ->  {
                
                if (!bugPath61.equals(currentBugPosition))
                
                {
                    bugPath62 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 61 ->  {
                
                if (!bugPath60.equals(currentBugPosition))
                
                {
                    bugPath61 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 60 ->  {
                
                if (!bugPath59.equals(currentBugPosition))
                
                {
                    bugPath60 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 59 ->  {
                
                if (!bugPath58.equals(currentBugPosition))
                
                {
                    bugPath59 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 58 ->  {
                
                if (!bugPath57.equals(currentBugPosition))
                
                {
                    bugPath58 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 57 ->  {
                
                if (!bugPath56.equals(currentBugPosition))
                
                {
                    bugPath57 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 56 ->  {
                
                if (!bugPath55.equals(currentBugPosition))
                
                {
                    bugPath56 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 55 ->  {
                
                if (!bugPath54.equals(currentBugPosition))
                
                {
                    bugPath55 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 54 ->  {
                
                if (!bugPath53.equals(currentBugPosition))
                
                {
                    bugPath54 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 53 ->  {
                
                if (!bugPath52.equals(currentBugPosition))
                
                {
                    bugPath53 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 52 ->  {
                
                if (!bugPath51.equals(currentBugPosition))
                
                {
                    bugPath52 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 51 ->  {
                
                if (!bugPath50.equals(currentBugPosition))
                
                {
                    bugPath51 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 50 ->  {
                
                if (!bugPath49.equals(currentBugPosition))
                
                {
                    bugPath50 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 49 ->  {
                
                if (!bugPath48.equals(currentBugPosition))
                
                {
                    bugPath49 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 48 ->  {
                
                if (!bugPath47.equals(currentBugPosition))
                
                {
                    bugPath48 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 47 ->  {
                
                if (!bugPath46.equals(currentBugPosition))
                
                {
                    bugPath47 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 46 ->  {
                
                if (!bugPath45.equals(currentBugPosition))
                
                {
                    bugPath46 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 45 ->  {
                
                if (!bugPath44.equals(currentBugPosition))
                
                {
                    bugPath45 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 44 ->  {
                
                if (!bugPath43.equals(currentBugPosition))
                
                {
                    bugPath44 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 43 ->  {
                
                if (!bugPath42.equals(currentBugPosition))
                
                {
                    bugPath43 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 42 ->  {
                
                if (!bugPath41.equals(currentBugPosition))
                
                {
                    bugPath42 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 41 ->  {
                
                if (!bugPath40.equals(currentBugPosition))
                
                {
                    bugPath41 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 40 ->  {
                
                if (!bugPath39.equals(currentBugPosition))
                
                {
                    bugPath40 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 39 ->  {
                
                if (!bugPath38.equals(currentBugPosition))
                
                {
                    bugPath39 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 38 ->  {
                
                if (!bugPath37.equals(currentBugPosition))
                
                {
                    bugPath38 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 37 ->  {
                
                if (!bugPath36.equals(currentBugPosition))
                
                {
                    bugPath37 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 36 ->  {
                
                if (!bugPath35.equals(currentBugPosition))
                
                {
                    bugPath36 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 35 ->  {
                
                if (!bugPath34.equals(currentBugPosition))
                
                {
                    bugPath35 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 34 ->  {
                
                if (!bugPath33.equals(currentBugPosition))
                
                {
                    bugPath34 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 33 ->  {
                
                if (!bugPath32.equals(currentBugPosition))
                
                {
                    bugPath33 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 32 ->  {
                
                if (!bugPath31.equals(currentBugPosition))
                
                {
                    bugPath32 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 31 ->  {
                
                if (!bugPath30.equals(currentBugPosition))
                
                {
                    bugPath31 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 30 ->  {
                
                if (!bugPath29.equals(currentBugPosition))
                
                {
                    bugPath30 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 29 ->  {
                
                if (!bugPath28.equals(currentBugPosition))
                
                {
                    bugPath29 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 28 ->  {
                
                if (!bugPath27.equals(currentBugPosition))
                
                {
                    bugPath28 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 27 ->  {
                
                if (!bugPath26.equals(currentBugPosition))
                
                {
                    bugPath27 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 26 ->  {
                
                if (!bugPath25.equals(currentBugPosition))
                
                {
                    bugPath26 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 25 ->  {
                
                if (!bugPath24.equals(currentBugPosition))
                
                {
                    bugPath25 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 24 ->  {
                
                if (!bugPath23.equals(currentBugPosition))
                
                {
                    bugPath24 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 23 ->  {
                
                if (!bugPath22.equals(currentBugPosition))
                
                {
                    bugPath23 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 22 ->  {
                
                if (!bugPath21.equals(currentBugPosition))
                
                {
                    bugPath22 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 21 ->  {
                
                if (!bugPath20.equals(currentBugPosition))
                
                {
                    bugPath21 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 20 ->  {
                
                if (!bugPath19.equals(currentBugPosition))
                
                {
                    bugPath20 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 19 ->  {
                
                if (!bugPath18.equals(currentBugPosition))
                
                {
                    bugPath19 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 18 ->  {
                
                if (!bugPath17.equals(currentBugPosition))
                
                {
                    bugPath18 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 17 ->  {
                
                if (!bugPath16.equals(currentBugPosition))
                
                {
                    bugPath17 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 16 ->  {
                
                if (!bugPath15.equals(currentBugPosition))
                
                {
                    bugPath16 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 15 ->  {
                
                if (!bugPath14.equals(currentBugPosition))
                
                {
                    bugPath15 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 14 ->  {
                
                if (!bugPath13.equals(currentBugPosition))
                
                {
                    bugPath14 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 13 ->  {
                
                if (!bugPath12.equals(currentBugPosition))
                
                {
                    bugPath13 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 12 ->  {
                
                if (!bugPath11.equals(currentBugPosition))
                
                {
                    bugPath12 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 11 ->  {
                
                if (!bugPath10.equals(currentBugPosition))
                
                {
                    bugPath11 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 10 ->  {
                
                if (!bugPath9.equals(currentBugPosition))
                
                {
                    bugPath10 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 9 ->  {
                
                if (!bugPath8.equals(currentBugPosition))
                
                {
                    bugPath9 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 8 ->  {
                
                if (!bugPath7.equals(currentBugPosition))
                
                {
                    bugPath8 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 7 ->  {
                
                if (!bugPath6.equals(currentBugPosition))
                
                {
                    bugPath7 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 6 ->  {
                
                if (!bugPath5.equals(currentBugPosition))
                
                {
                    bugPath6 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 5 ->  {
                
                if (!bugPath4.equals(currentBugPosition))
                
                {
                    bugPath5 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 4 ->  {
                
                if (!bugPath3.equals(currentBugPosition))
                
                {
                    bugPath4 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 3 ->  {
                
                if (!bugPath2.equals(currentBugPosition))
                
                {
                    bugPath3 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 2 ->  {
                
                if (!bugPath1.equals(currentBugPosition))
                
                {
                    bugPath2 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 1 ->  {
                
                if (!bugPath0.equals(currentBugPosition))
                
                {
                    bugPath1 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            case 0 ->  {
                
                {
                    bugPath0 = currentBugPosition;
                    
                    rc.setIndicatorDot(currentBugPosition, 255,255, 0);
                    

                    pathLength++;
                }
            }
            
            default -> { assert(pathLength <= 500); }
        }
    }

    public static void resetPathing(MapLocation target) {
        bestBugDist = 100000000;
        shouldBug = false;
        currentTarget = target;
        currentBugDirection = null;
        currentBugPosition = rc.getLocation();
        useHeuristicTurnDirection = true;
        clockwise = false;
        pathLength = 0;
    }
}