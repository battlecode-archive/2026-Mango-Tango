package newmicro;
import battlecode.common.*;

public class FastLocIDDirSet {
    public StringBuilder keys;
    public int size;
    private int earliestRemoved;

    // Note: Java chars are 2-bytes
    // 5 characters 
    // ^(ID)(loc.x)(loc.y)(dir)
    // ^ = 94
    // 256 <= ID <= 65535
    // 0 <= loc.x,loc.y <= 60
    // 0 <= dir <= 8

    public FastLocIDDirSet() {
        keys = new StringBuilder();
        clear();
    }

    


    public void add(MapLocation loc, int id, Direction dir) {
        assert(id < 65535 - 0x100); // IDs are generate in blocks of about 4096 so this is unlikely

        String locStr = 
        ("" + (char)(loc.x) + (char)(loc.y))
    ;
        int index = keys.indexOf("^" + (char)(id+ 0x100));
        if (index == -1) {
            keys.append("^" + (char)(id + 0x100) + locStr + (char)(dir.ordinal() + 0x100));
            size++;
        } else {
            keys.delete(index, index + 5);
            keys.append("^" + (char)(id + 0x100) + locStr + (char)(dir.ordinal() + 0x100));
        }
    }

    public void remove(MapLocation loc) {
        int index;
        if ((index = keys.indexOf(
        ("" + (char)(loc.x) + (char)(loc.y))
    )) >= 0) {
            keys.delete(index-2, index + 3);
            size--;
        }
    }

    public void remove(int id) {
        int index;
        if ((index = keys.indexOf("^" + (char)(id + 0x100))) >= 0) {
            keys.delete(index, index + 5);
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
        for(int i = 2; i < keys.length(); i += 5) {
            locs[i/5] = new MapLocation((int)keys.charAt(i), (int)keys.charAt(i+1));
        }
        return locs;
    }
}