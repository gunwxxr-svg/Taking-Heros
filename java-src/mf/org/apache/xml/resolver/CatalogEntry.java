package mf.org.apache.xml.resolver;

import com.safedk.android.internal.special.SpecialsBridge;
import java.util.Hashtable;
import java.util.Vector;

/* JADX INFO: loaded from: classes2.dex */
public class CatalogEntry {
    protected Vector args;
    protected int entryType;
    protected static int nextEntry = 0;
    protected static Hashtable entryTypes = new Hashtable();
    protected static Vector entryArgs = new Vector();

    public static int addEntryType(String name, int numArgs) {
        SpecialsBridge.hashtablePut(entryTypes, name, new Integer(nextEntry));
        entryArgs.add(nextEntry, new Integer(numArgs));
        nextEntry++;
        return nextEntry - 1;
    }

    public static int getEntryType(String name) throws CatalogException {
        if (!entryTypes.containsKey(name)) {
            throw new CatalogException(3);
        }
        Integer iType = (Integer) SpecialsBridge.hashtableGet(entryTypes, name);
        if (iType == null) {
            throw new CatalogException(3);
        }
        return iType.intValue();
    }

    public static int getEntryArgCount(String name) throws CatalogException {
        return getEntryArgCount(getEntryType(name));
    }

    public static int getEntryArgCount(int type) throws CatalogException {
        try {
            Integer iArgs = (Integer) entryArgs.get(type);
            return iArgs.intValue();
        } catch (ArrayIndexOutOfBoundsException e) {
            throw new CatalogException(3);
        }
    }

    public CatalogEntry() {
        this.entryType = 0;
        this.args = null;
    }

    public CatalogEntry(String name, Vector args) throws CatalogException {
        this.entryType = 0;
        this.args = null;
        Integer iType = (Integer) SpecialsBridge.hashtableGet(entryTypes, name);
        if (iType == null) {
            throw new CatalogException(3);
        }
        int type = iType.intValue();
        try {
            Integer iArgs = (Integer) entryArgs.get(type);
            if (iArgs.intValue() != args.size()) {
                throw new CatalogException(2);
            }
            this.entryType = type;
            this.args = args;
        } catch (ArrayIndexOutOfBoundsException e) {
            throw new CatalogException(3);
        }
    }

    public CatalogEntry(int type, Vector args) throws CatalogException {
        this.entryType = 0;
        this.args = null;
        try {
            Integer iArgs = (Integer) entryArgs.get(type);
            if (iArgs.intValue() != args.size()) {
                throw new CatalogException(2);
            }
            this.entryType = type;
            this.args = args;
        } catch (ArrayIndexOutOfBoundsException e) {
            throw new CatalogException(3);
        }
    }

    public int getEntryType() {
        return this.entryType;
    }

    public String getEntryArg(int argNum) {
        try {
            return (String) this.args.get(argNum);
        } catch (ArrayIndexOutOfBoundsException e) {
            return null;
        }
    }

    public void setEntryArg(int argNum, String newspec) throws ArrayIndexOutOfBoundsException {
        this.args.set(argNum, newspec);
    }
}
