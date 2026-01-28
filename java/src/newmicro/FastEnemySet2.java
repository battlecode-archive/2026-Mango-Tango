package newmicro;
import battlecode.common.*;

public class FastEnemySet2 {
    public StringBuilder keys;
    public int size;
    private int earliestRemoved;

    /* Note: Java chars are 2-bytes

            6 characters 
            ^(ID)(loc.x)(loc.y)(round)(health)
            
            ^ = 94
            ~ = 126
            256 <= ID <= 65535
            0 <= loc.x,loc.y <= 60
            health
     */

    public FastEnemySet2() {
        keys = new StringBuilder();
        clear();
    }

    


    public void add(MapLocation loc, int id, int round, int health) {
        assert(id < 65535 - 0x100); // IDs are generate in blocks of about 4096 so this is unlikely

        String locStr = 
        ("" + (char)(loc.x) + (char)(loc.y))
    ;
        int index = keys.indexOf("^" + (char)(id + 0x100));
        if (index == -1) {
            keys.append("^" + (char)(id + 0x100) + locStr 
                            + (char)(round + 0x100) + (char)(health + 0x100));
            size++;
        } else if(round > (int)keys.charAt(index + 4)) {
            keys.delete(index, index + 6);
            keys.append("^" + (char)(id + 0x100) + locStr 
                            + (char)(round + 0x100) + (char)(health + 0x100));
        }
    }

    public void remove(MapLocation loc) {
        int index;
        if ((index = keys.indexOf(
        ("" + (char)(loc.x) + (char)(loc.y))
    )) >= 0) {
            keys.delete(index-2, index + 4);
            size--;
        }
    }

    public void remove(int id) {
        int index;
        if ((index = keys.indexOf("^" + (char)(id + 0x100))) >= 0) {
            keys.delete(index, index + 6);
            size--;
        }
    }

    public boolean containsLoc(MapLocation loc) {
        return keys.indexOf(
        ("" + (char)(loc.x) + (char)(loc.y))
    ) >= 0;
    }

    public boolean containsID(int id) {
        return keys.indexOf("^" + (char)(id + 0x100)) >= 0;
    }

    public void clear() {
        size = 0;
        keys = new StringBuilder();
    }

    public MapLocation[] getLocations() {
        MapLocation[] locs = new MapLocation[size];
        for(int i = 2; i < keys.length(); i += 6) {
            locs[i/6] = new MapLocation((int)keys.charAt(i), (int)keys.charAt(i+1));
        }
        return locs;
    }
}