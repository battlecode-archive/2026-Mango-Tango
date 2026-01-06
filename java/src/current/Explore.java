package current;
import battlecode.common.*;

public class Explore extends BaseRobot {

    public static MapLocation exploreTarget;
    public static Direction exploreDir;

    public static void initExploreDirection() {

        // TODO: Employ a heuristic such as enemy territory or allies.

        setExploreDirection(Utils.moveableDirections[FastMath.rand8()]);
    }

    public static MapLocation getExploreTarget() throws GameActionException {
        checkDirection();
        return exploreTarget;
    }

    static void setExploreDirection(Direction dir) {
        exploreDir = dir;
        int diffX = 1000000, diffY = 1000000;
        if (dir.dx > 0) diffX = W - rc.getLocation().x - 1;
        else if (dir.dx < 0) diffX = rc.getLocation().x;
        if (dir.dy > 0) diffY = H - rc.getLocation().y - 1;
        else if (dir.dy < 0) diffY = rc.getLocation().y;
        int diff = diffX;
        if (diffY < diffX) diff = diffY;
        exploreTarget = rc.getLocation().translate(diff*dir.dx, diff*dir.dy);
    }

    static void checkDirection() {
        if (!movingOutOfMap(exploreDir)) return;

        Direction[] possibleDirs = new Direction[8];
        int cont = 0;
        Direction d = exploreDir.rotateLeft().rotateLeft();
        if (!movingOutOfMap(d)) possibleDirs[cont++] = d;
        d = d.rotateLeft();
        if (!movingOutOfMap(d)) possibleDirs[cont++] = d;
        d = d.rotateLeft();
        if (!movingOutOfMap(d)) possibleDirs[cont++] = d;
        d = d.rotateLeft();
        if (!movingOutOfMap(d)) possibleDirs[cont++] = d;
        d = d.rotateLeft();
        if (!movingOutOfMap(d)) possibleDirs[cont++] = d;
        if (cont == 0) {
            d = d.rotateLeft();
            if (!movingOutOfMap(d)) possibleDirs[cont++] = d;
            d = d.rotateLeft();
            d = d.rotateLeft();
            if (!movingOutOfMap(d)) possibleDirs[cont++] = d;
        }
        setExploreDirection(possibleDirs[FastMath.rand8()%cont]);
    }

    static boolean movingOutOfMap(Direction dir) {
        int x = rc.getLocation().x;
        int y = rc.getLocation().y;

        int dx = dir.dx;
        int dy = dir.dy;

        // Will we hit the edge in 4 moves?
        if (dx > 0 && x + dx * 4 > W) return true;
        if (dx < 0 && x + dx * 4 < 0) return true;
        if (dy > 0 && y + dy * 4 > H) return true;
        if (dy < 0 && y + dy * 4 < 0) return true;

        return false;
    }
}