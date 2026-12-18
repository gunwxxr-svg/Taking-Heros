package mf.org.apache.xml.resolver;

import com.safedk.android.internal.special.SpecialsBridge;
import java.io.DataInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.UnsupportedEncodingException;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.Enumeration;
import java.util.Hashtable;
import java.util.Vector;
import mf.javax.xml.parsers.SAXParserFactory;
import mf.org.apache.xerces.impl.xs.SchemaSymbols;
import mf.org.apache.xml.resolver.helpers.FileURL;
import mf.org.apache.xml.resolver.helpers.PublicId;
import mf.org.apache.xml.resolver.readers.CatalogReader;
import mf.org.apache.xml.resolver.readers.OASISXMLCatalogReader;
import mf.org.apache.xml.resolver.readers.SAXCatalogReader;
import mf.org.apache.xml.resolver.readers.TR9401CatalogReader;
import org.springframework.util.ResourceUtils;

/* JADX INFO: loaded from: classes.dex */
public class Catalog {
    protected URL base;
    protected URL catalogCwd;
    protected Vector catalogEntries;
    protected Vector catalogFiles;
    protected CatalogManager catalogManager;
    protected Vector catalogs;
    protected boolean default_override;
    protected Vector localCatalogFiles;
    protected Vector localDelegate;
    protected Vector readerArr;
    protected Hashtable readerMap;
    public static final int BASE = CatalogEntry.addEntryType("BASE", 1);
    public static final int CATALOG = CatalogEntry.addEntryType("CATALOG", 1);
    public static final int DOCUMENT = CatalogEntry.addEntryType("DOCUMENT", 1);
    public static final int OVERRIDE = CatalogEntry.addEntryType("OVERRIDE", 1);
    public static final int SGMLDECL = CatalogEntry.addEntryType("SGMLDECL", 1);
    public static final int DELEGATE_PUBLIC = CatalogEntry.addEntryType("DELEGATE_PUBLIC", 2);
    public static final int DELEGATE_SYSTEM = CatalogEntry.addEntryType("DELEGATE_SYSTEM", 2);
    public static final int DELEGATE_URI = CatalogEntry.addEntryType("DELEGATE_URI", 2);
    public static final int DOCTYPE = CatalogEntry.addEntryType("DOCTYPE", 2);
    public static final int DTDDECL = CatalogEntry.addEntryType("DTDDECL", 2);
    public static final int ENTITY = CatalogEntry.addEntryType(SchemaSymbols.ATTVAL_ENTITY, 2);
    public static final int LINKTYPE = CatalogEntry.addEntryType("LINKTYPE", 2);
    public static final int NOTATION = CatalogEntry.addEntryType(SchemaSymbols.ATTVAL_NOTATION, 2);
    public static final int PUBLIC = CatalogEntry.addEntryType("PUBLIC", 2);
    public static final int SYSTEM = CatalogEntry.addEntryType("SYSTEM", 2);
    public static final int URI = CatalogEntry.addEntryType("URI", 2);
    public static final int REWRITE_SYSTEM = CatalogEntry.addEntryType("REWRITE_SYSTEM", 2);
    public static final int REWRITE_URI = CatalogEntry.addEntryType("REWRITE_URI", 2);
    public static final int SYSTEM_SUFFIX = CatalogEntry.addEntryType("SYSTEM_SUFFIX", 2);
    public static final int URI_SUFFIX = CatalogEntry.addEntryType("URI_SUFFIX", 2);

    public Catalog() {
        this.catalogEntries = new Vector();
        this.default_override = true;
        this.catalogManager = CatalogManager.getStaticManager();
        this.catalogFiles = new Vector();
        this.localCatalogFiles = new Vector();
        this.catalogs = new Vector();
        this.localDelegate = new Vector();
        this.readerMap = new Hashtable();
        this.readerArr = new Vector();
    }

    public Catalog(CatalogManager manager) {
        this.catalogEntries = new Vector();
        this.default_override = true;
        this.catalogManager = CatalogManager.getStaticManager();
        this.catalogFiles = new Vector();
        this.localCatalogFiles = new Vector();
        this.catalogs = new Vector();
        this.localDelegate = new Vector();
        this.readerMap = new Hashtable();
        this.readerArr = new Vector();
        this.catalogManager = manager;
    }

    public CatalogManager getCatalogManager() {
        return this.catalogManager;
    }

    public void setCatalogManager(CatalogManager manager) {
        this.catalogManager = manager;
    }

    public void setupReaders() {
        SAXParserFactory spf = SAXParserFactory.newInstance();
        spf.setNamespaceAware(true);
        spf.setValidating(false);
        SAXCatalogReader saxReader = new SAXCatalogReader(spf);
        saxReader.setCatalogParser(null, "XCatalog", "org.apache.xml.resolver.readers.XCatalogReader");
        saxReader.setCatalogParser(OASISXMLCatalogReader.namespaceName, "catalog", "org.apache.xml.resolver.readers.OASISXMLCatalogReader");
        addReader("application/xml", saxReader);
        CatalogReader textReader = new TR9401CatalogReader();
        addReader("text/plain", textReader);
    }

    public void addReader(String mimeType, CatalogReader reader) {
        if (this.readerMap.containsKey(mimeType)) {
            Integer pos = (Integer) SpecialsBridge.hashtableGet(this.readerMap, mimeType);
            this.readerArr.set(pos.intValue(), reader);
        } else {
            this.readerArr.add(reader);
            Integer pos2 = new Integer(this.readerArr.size() - 1);
            SpecialsBridge.hashtablePut(this.readerMap, mimeType, pos2);
        }
    }

    protected void copyReaders(Catalog newCatalog) {
        Vector mapArr = new Vector(this.readerMap.size());
        for (int count = 0; count < this.readerMap.size(); count++) {
            mapArr.add(null);
        }
        Enumeration en = this.readerMap.keys();
        while (en.hasMoreElements()) {
            String mimeType = (String) en.nextElement();
            Integer pos = (Integer) SpecialsBridge.hashtableGet(this.readerMap, mimeType);
            mapArr.set(pos.intValue(), mimeType);
        }
        for (int count2 = 0; count2 < mapArr.size(); count2++) {
            String mimeType2 = (String) mapArr.get(count2);
            Integer pos2 = (Integer) SpecialsBridge.hashtableGet(this.readerMap, mimeType2);
            newCatalog.addReader(mimeType2, (CatalogReader) this.readerArr.get(pos2.intValue()));
        }
    }

    protected Catalog newCatalog() {
        String catalogClass = getClass().getName();
        try {
            Catalog c = (Catalog) Class.forName(catalogClass).newInstance();
            c.setCatalogManager(this.catalogManager);
            copyReaders(c);
            return c;
        } catch (ClassCastException e) {
            this.catalogManager.debug.message(1, "Class Cast Exception: " + catalogClass);
            Catalog c2 = new Catalog();
            c2.setCatalogManager(this.catalogManager);
            copyReaders(c2);
            return c2;
        } catch (ClassNotFoundException e2) {
            this.catalogManager.debug.message(1, "Class Not Found Exception: " + catalogClass);
            Catalog c3 = new Catalog();
            c3.setCatalogManager(this.catalogManager);
            copyReaders(c3);
            return c3;
        } catch (IllegalAccessException e3) {
            this.catalogManager.debug.message(1, "Illegal Access Exception: " + catalogClass);
            Catalog c4 = new Catalog();
            c4.setCatalogManager(this.catalogManager);
            copyReaders(c4);
            return c4;
        } catch (InstantiationException e4) {
            this.catalogManager.debug.message(1, "Instantiation Exception: " + catalogClass);
            Catalog c5 = new Catalog();
            c5.setCatalogManager(this.catalogManager);
            copyReaders(c5);
            return c5;
        } catch (Exception e5) {
            this.catalogManager.debug.message(1, "Other Exception: " + catalogClass);
            Catalog c6 = new Catalog();
            c6.setCatalogManager(this.catalogManager);
            copyReaders(c6);
            return c6;
        }
    }

    public String getCurrentBase() {
        return this.base.toString();
    }

    public String getDefaultOverride() {
        return this.default_override ? "yes" : "no";
    }

    public void loadSystemCatalogs() throws IOException {
        Vector catalogs = this.catalogManager.getCatalogFiles();
        if (catalogs != null) {
            for (int count = 0; count < catalogs.size(); count++) {
                this.catalogFiles.addElement(catalogs.elementAt(count));
            }
        }
        if (this.catalogFiles.size() > 0) {
            String catfile = (String) this.catalogFiles.lastElement();
            this.catalogFiles.removeElement(catfile);
            parseCatalog(catfile);
        }
    }

    public synchronized void parseCatalog(String fileName) throws IOException {
        this.default_override = this.catalogManager.getPreferPublic();
        this.catalogManager.debug.message(4, "Parse catalog: " + fileName);
        this.catalogFiles.addElement(fileName);
        parsePendingCatalogs();
    }

    public synchronized void parseCatalog(String mimeType, InputStream is) throws CatalogException, IOException {
        this.default_override = this.catalogManager.getPreferPublic();
        this.catalogManager.debug.message(4, "Parse " + mimeType + " catalog on input stream");
        CatalogReader reader = null;
        if (this.readerMap.containsKey(mimeType)) {
            int arrayPos = ((Integer) SpecialsBridge.hashtableGet(this.readerMap, mimeType)).intValue();
            reader = (CatalogReader) this.readerArr.get(arrayPos);
        }
        if (reader == null) {
            String msg = "No CatalogReader for MIME type: " + mimeType;
            this.catalogManager.debug.message(2, msg);
            throw new CatalogException(6, msg);
        }
        reader.readCatalog(this, is);
        parsePendingCatalogs();
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0039 A[Catch: all -> 0x0068, TRY_LEAVE, TryCatch #1 {, blocks: (B:3:0x0001, B:5:0x002e, B:12:0x003e, B:13:0x0046, B:14:0x004f, B:16:0x0053, B:21:0x005e, B:9:0x0039), top: B:32:0x0001, inners: #2 }] */
    public synchronized void parseCatalog(URL aUrl) throws IOException {
        this.catalogCwd = aUrl;
        this.base = aUrl;
        this.default_override = this.catalogManager.getPreferPublic();
        this.catalogManager.debug.message(4, "Parse catalog: " + aUrl.toString());
        boolean parsed = false;
        int count = 0;
        DataInputStream inStream = null;
        while (true) {
            if (parsed || count >= this.readerArr.size()) {
                break;
            }
            CatalogReader reader = (CatalogReader) this.readerArr.get(count);
            try {
                DataInputStream inStream2 = new DataInputStream(aUrl.openStream());
                try {
                    reader.readCatalog(this, inStream2);
                    parsed = true;
                } catch (CatalogException ce) {
                    if (ce.getExceptionType() == 7) {
                        if (parsed) {
                            parsePendingCatalogs();
                        }
                    }
                }
                try {
                    inStream2.close();
                } catch (IOException e) {
                }
                count++;
                inStream = inStream2;
            } catch (FileNotFoundException e2) {
            }
        }
        if (parsed) {
            parsePendingCatalogs();
        }
    }

    protected synchronized void parsePendingCatalogs() throws IOException {
        if (!this.localCatalogFiles.isEmpty()) {
            Vector newQueue = new Vector();
            Enumeration q = this.localCatalogFiles.elements();
            while (q.hasMoreElements()) {
                newQueue.addElement(q.nextElement());
            }
            for (int curCat = 0; curCat < this.catalogFiles.size(); curCat++) {
                newQueue.addElement((String) this.catalogFiles.elementAt(curCat));
            }
            this.catalogFiles = newQueue;
            this.localCatalogFiles.clear();
        }
        if (this.catalogFiles.isEmpty() && !this.localDelegate.isEmpty()) {
            Enumeration e = this.localDelegate.elements();
            while (e.hasMoreElements()) {
                this.catalogEntries.addElement(e.nextElement());
            }
            this.localDelegate.clear();
        }
        while (!this.catalogFiles.isEmpty()) {
            String catfile = (String) this.catalogFiles.elementAt(0);
            try {
                this.catalogFiles.remove(0);
            } catch (ArrayIndexOutOfBoundsException e2) {
            }
            if (this.catalogEntries.size() == 0 && this.catalogs.size() == 0) {
                try {
                    parseCatalogFile(catfile);
                } catch (CatalogException ce) {
                    System.out.println("FIXME: " + ce.toString());
                }
            } else {
                this.catalogs.addElement(catfile);
            }
            if (!this.localCatalogFiles.isEmpty()) {
                Vector newQueue2 = new Vector();
                Enumeration q2 = this.localCatalogFiles.elements();
                while (q2.hasMoreElements()) {
                    newQueue2.addElement(q2.nextElement());
                }
                for (int curCat2 = 0; curCat2 < this.catalogFiles.size(); curCat2++) {
                    newQueue2.addElement((String) this.catalogFiles.elementAt(curCat2));
                }
                this.catalogFiles = newQueue2;
                this.localCatalogFiles.clear();
            }
            if (!this.localDelegate.isEmpty()) {
                Enumeration e3 = this.localDelegate.elements();
                while (e3.hasMoreElements()) {
                    this.catalogEntries.addElement(e3.nextElement());
                }
                this.localDelegate.clear();
            }
        }
        this.catalogFiles.clear();
    }

    /* JADX WARN: Code duplicated, block: B:11:0x005a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:12:0x005c A[Catch: all -> 0x008f, TRY_LEAVE, TryCatch #6 {, blocks: (B:3:0x0001, B:4:0x000b, B:5:0x001c, B:7:0x004d, B:26:0x00c9, B:28:0x00d4, B:29:0x00e1, B:31:0x00e7, B:36:0x00f5, B:12:0x005c, B:39:0x00fe, B:22:0x0093, B:25:0x00b2, B:16:0x006d), top: B:51:0x0001, inners: #0, #2, #3, #4 }] */
    /* JADX WARN: Code duplicated, block: B:39:0x00fe A[Catch: all -> 0x008f, TRY_LEAVE, TryCatch #6 {, blocks: (B:3:0x0001, B:4:0x000b, B:5:0x001c, B:7:0x004d, B:26:0x00c9, B:28:0x00d4, B:29:0x00e1, B:31:0x00e7, B:36:0x00f5, B:12:0x005c, B:39:0x00fe, B:22:0x0093, B:25:0x00b2, B:16:0x006d), top: B:51:0x0001, inners: #0, #2, #3, #4 }] */
    protected synchronized void parseCatalogFile(String fileName) throws CatalogException, IOException {
        String fileName2;
        boolean parsed;
        boolean notFound;
        int count;
        DataInputStream inStream;
        try {
            try {
                this.catalogCwd = FileURL.makeURL("basename");
                while (true) {
                    if (parsed || count >= this.readerArr.size()) {
                        break;
                    }
                    CatalogReader reader = (CatalogReader) this.readerArr.get(count);
                    notFound = false;
                    try {
                        DataInputStream inStream2 = new DataInputStream(this.base.openStream());
                        try {
                            reader.readCatalog(this, inStream2);
                            parsed = true;
                        } catch (CatalogException ce) {
                            if (ce.getExceptionType() == 7) {
                                if (!parsed) {
                                    if (notFound) {
                                        this.catalogManager.debug.message(3, "Catalog does not exist", fileName2);
                                    } else {
                                        this.catalogManager.debug.message(1, "Failed to parse catalog", fileName2);
                                    }
                                }
                            }
                        }
                        try {
                            inStream2.close();
                        } catch (IOException e) {
                        }
                        count++;
                        inStream = inStream2;
                    } catch (FileNotFoundException e2) {
                        notFound = true;
                    }
                }
            } catch (MalformedURLException e3) {
                String userdir = System.getProperty("user.dir");
                this.catalogManager.debug.message(1, "Malformed URL on cwd", userdir.replace('\\', '/'));
                this.catalogCwd = null;
            }
            this.base = new URL(this.catalogCwd, fixSlashes(fileName));
        } catch (MalformedURLException e4) {
            try {
                this.base = new URL(ResourceUtils.FILE_URL_PREFIX + fixSlashes(fileName));
            } catch (MalformedURLException e5) {
                this.catalogManager.debug.message(1, "Malformed URL on catalog filename", fixSlashes(fileName));
                this.base = null;
            }
        }
        this.catalogManager.debug.message(2, "Loading catalog", fileName);
        this.catalogManager.debug.message(4, "Default BASE", this.base.toString());
        fileName2 = this.base.toString();
        parsed = false;
        notFound = false;
        count = 0;
        inStream = null;
        if (!parsed) {
            if (notFound) {
                this.catalogManager.debug.message(3, "Catalog does not exist", fileName2);
            } else {
                this.catalogManager.debug.message(1, "Failed to parse catalog", fileName2);
            }
        }
    }

    public void addEntry(CatalogEntry entry) {
        URL newbase;
        int type = entry.getEntryType();
        if (type == BASE) {
            String value = entry.getEntryArg(0);
            if (this.base == null) {
                this.catalogManager.debug.message(5, "BASE CUR", "null");
            } else {
                this.catalogManager.debug.message(5, "BASE CUR", this.base.toString());
            }
            this.catalogManager.debug.message(4, "BASE STR", value);
            try {
                value = fixSlashes(value);
                newbase = new URL(this.base, value);
            } catch (MalformedURLException e) {
                try {
                    newbase = new URL(ResourceUtils.FILE_URL_PREFIX + value);
                } catch (MalformedURLException e2) {
                    this.catalogManager.debug.message(1, "Malformed URL on base", value);
                    newbase = null;
                }
            }
            if (newbase != null) {
                this.base = newbase;
            }
            this.catalogManager.debug.message(5, "BASE NEW", this.base.toString());
            return;
        }
        if (type == CATALOG) {
            String fsi = makeAbsolute(entry.getEntryArg(0));
            this.catalogManager.debug.message(4, "CATALOG", fsi);
            this.localCatalogFiles.addElement(fsi);
            return;
        }
        if (type == PUBLIC) {
            String publicid = PublicId.normalize(entry.getEntryArg(0));
            String systemid = makeAbsolute(normalizeURI(entry.getEntryArg(1)));
            entry.setEntryArg(0, publicid);
            entry.setEntryArg(1, systemid);
            this.catalogManager.debug.message(4, "PUBLIC", publicid, systemid);
            this.catalogEntries.addElement(entry);
            return;
        }
        if (type == SYSTEM) {
            String systemid2 = normalizeURI(entry.getEntryArg(0));
            String fsi2 = makeAbsolute(normalizeURI(entry.getEntryArg(1)));
            entry.setEntryArg(1, fsi2);
            this.catalogManager.debug.message(4, "SYSTEM", systemid2, fsi2);
            this.catalogEntries.addElement(entry);
            return;
        }
        if (type == URI) {
            String uri = normalizeURI(entry.getEntryArg(0));
            String altURI = makeAbsolute(normalizeURI(entry.getEntryArg(1)));
            entry.setEntryArg(1, altURI);
            this.catalogManager.debug.message(4, "URI", uri, altURI);
            this.catalogEntries.addElement(entry);
            return;
        }
        if (type == DOCUMENT) {
            String fsi3 = makeAbsolute(normalizeURI(entry.getEntryArg(0)));
            entry.setEntryArg(0, fsi3);
            this.catalogManager.debug.message(4, "DOCUMENT", fsi3);
            this.catalogEntries.addElement(entry);
            return;
        }
        if (type == OVERRIDE) {
            this.catalogManager.debug.message(4, "OVERRIDE", entry.getEntryArg(0));
            this.catalogEntries.addElement(entry);
            return;
        }
        if (type == SGMLDECL) {
            String fsi4 = makeAbsolute(normalizeURI(entry.getEntryArg(0)));
            entry.setEntryArg(0, fsi4);
            this.catalogManager.debug.message(4, "SGMLDECL", fsi4);
            this.catalogEntries.addElement(entry);
            return;
        }
        if (type == DELEGATE_PUBLIC) {
            String ppi = PublicId.normalize(entry.getEntryArg(0));
            String fsi5 = makeAbsolute(normalizeURI(entry.getEntryArg(1)));
            entry.setEntryArg(0, ppi);
            entry.setEntryArg(1, fsi5);
            this.catalogManager.debug.message(4, "DELEGATE_PUBLIC", ppi, fsi5);
            addDelegate(entry);
            return;
        }
        if (type == DELEGATE_SYSTEM) {
            String psi = normalizeURI(entry.getEntryArg(0));
            String fsi6 = makeAbsolute(normalizeURI(entry.getEntryArg(1)));
            entry.setEntryArg(0, psi);
            entry.setEntryArg(1, fsi6);
            this.catalogManager.debug.message(4, "DELEGATE_SYSTEM", psi, fsi6);
            addDelegate(entry);
            return;
        }
        if (type == DELEGATE_URI) {
            String pui = normalizeURI(entry.getEntryArg(0));
            String fsi7 = makeAbsolute(normalizeURI(entry.getEntryArg(1)));
            entry.setEntryArg(0, pui);
            entry.setEntryArg(1, fsi7);
            this.catalogManager.debug.message(4, "DELEGATE_URI", pui, fsi7);
            addDelegate(entry);
            return;
        }
        if (type == REWRITE_SYSTEM) {
            String psi2 = normalizeURI(entry.getEntryArg(0));
            String rpx = makeAbsolute(normalizeURI(entry.getEntryArg(1)));
            entry.setEntryArg(0, psi2);
            entry.setEntryArg(1, rpx);
            this.catalogManager.debug.message(4, "REWRITE_SYSTEM", psi2, rpx);
            this.catalogEntries.addElement(entry);
            return;
        }
        if (type == REWRITE_URI) {
            String pui2 = normalizeURI(entry.getEntryArg(0));
            String upx = makeAbsolute(normalizeURI(entry.getEntryArg(1)));
            entry.setEntryArg(0, pui2);
            entry.setEntryArg(1, upx);
            this.catalogManager.debug.message(4, "REWRITE_URI", pui2, upx);
            this.catalogEntries.addElement(entry);
            return;
        }
        if (type == SYSTEM_SUFFIX) {
            String pui3 = normalizeURI(entry.getEntryArg(0));
            String upx2 = makeAbsolute(normalizeURI(entry.getEntryArg(1)));
            entry.setEntryArg(0, pui3);
            entry.setEntryArg(1, upx2);
            this.catalogManager.debug.message(4, "SYSTEM_SUFFIX", pui3, upx2);
            this.catalogEntries.addElement(entry);
            return;
        }
        if (type == URI_SUFFIX) {
            String pui4 = normalizeURI(entry.getEntryArg(0));
            String upx3 = makeAbsolute(normalizeURI(entry.getEntryArg(1)));
            entry.setEntryArg(0, pui4);
            entry.setEntryArg(1, upx3);
            this.catalogManager.debug.message(4, "URI_SUFFIX", pui4, upx3);
            this.catalogEntries.addElement(entry);
            return;
        }
        if (type == DOCTYPE) {
            String fsi8 = makeAbsolute(normalizeURI(entry.getEntryArg(1)));
            entry.setEntryArg(1, fsi8);
            this.catalogManager.debug.message(4, "DOCTYPE", entry.getEntryArg(0), fsi8);
            this.catalogEntries.addElement(entry);
            return;
        }
        if (type == DTDDECL) {
            String fpi = PublicId.normalize(entry.getEntryArg(0));
            entry.setEntryArg(0, fpi);
            String fsi9 = makeAbsolute(normalizeURI(entry.getEntryArg(1)));
            entry.setEntryArg(1, fsi9);
            this.catalogManager.debug.message(4, "DTDDECL", fpi, fsi9);
            this.catalogEntries.addElement(entry);
            return;
        }
        if (type == ENTITY) {
            String fsi10 = makeAbsolute(normalizeURI(entry.getEntryArg(1)));
            entry.setEntryArg(1, fsi10);
            this.catalogManager.debug.message(4, SchemaSymbols.ATTVAL_ENTITY, entry.getEntryArg(0), fsi10);
            this.catalogEntries.addElement(entry);
            return;
        }
        if (type == LINKTYPE) {
            String fsi11 = makeAbsolute(normalizeURI(entry.getEntryArg(1)));
            entry.setEntryArg(1, fsi11);
            this.catalogManager.debug.message(4, "LINKTYPE", entry.getEntryArg(0), fsi11);
            this.catalogEntries.addElement(entry);
            return;
        }
        if (type == NOTATION) {
            String fsi12 = makeAbsolute(normalizeURI(entry.getEntryArg(1)));
            entry.setEntryArg(1, fsi12);
            this.catalogManager.debug.message(4, SchemaSymbols.ATTVAL_NOTATION, entry.getEntryArg(0), fsi12);
            this.catalogEntries.addElement(entry);
            return;
        }
        this.catalogEntries.addElement(entry);
    }

    public void unknownEntry(Vector strings) {
        if (strings != null && strings.size() > 0) {
            String keyword = (String) strings.elementAt(0);
            this.catalogManager.debug.message(2, "Unrecognized token parsing catalog", keyword);
        }
    }

    public void parseAllCatalogs() throws IOException {
        for (int catPos = 0; catPos < this.catalogs.size(); catPos++) {
            try {
            } catch (ClassCastException e) {
                String catfile = (String) this.catalogs.elementAt(catPos);
                Catalog c = newCatalog();
                c.parseCatalog(catfile);
                this.catalogs.setElementAt(c, catPos);
                c.parseAllCatalogs();
            }
        }
        Enumeration en = this.catalogEntries.elements();
        while (en.hasMoreElements()) {
            CatalogEntry e2 = (CatalogEntry) en.nextElement();
            if (e2.getEntryType() == DELEGATE_PUBLIC || e2.getEntryType() == DELEGATE_SYSTEM || e2.getEntryType() == DELEGATE_URI) {
                Catalog dcat = newCatalog();
                dcat.parseCatalog(e2.getEntryArg(1));
            }
        }
    }

    public String resolveDoctype(String entityName, String publicId, String systemId) throws IOException {
        String resolved = null;
        this.catalogManager.debug.message(3, "resolveDoctype(" + entityName + "," + publicId + "," + systemId + ")");
        String systemId2 = normalizeURI(systemId);
        if (publicId != null && publicId.startsWith("urn:publicid:")) {
            publicId = PublicId.decodeURN(publicId);
        }
        if (systemId2 != null && systemId2.startsWith("urn:publicid:")) {
            String systemId3 = PublicId.decodeURN(systemId2);
            if (publicId != null && !publicId.equals(systemId3)) {
                this.catalogManager.debug.message(1, "urn:publicid: system identifier differs from public identifier; using public identifier");
                systemId2 = null;
            } else {
                publicId = systemId3;
                systemId2 = null;
            }
        }
        if (systemId2 != null && (resolved = resolveLocalSystem(systemId2)) != null) {
            return resolved;
        }
        if (publicId != null && (resolved = resolveLocalPublic(DOCTYPE, entityName, publicId, systemId2)) != null) {
            return resolved;
        }
        boolean over = this.default_override;
        Enumeration en = this.catalogEntries.elements();
        while (en.hasMoreElements()) {
            CatalogEntry e = (CatalogEntry) en.nextElement();
            if (e.getEntryType() == OVERRIDE) {
                over = e.getEntryArg(0).equalsIgnoreCase("YES");
            } else if (e.getEntryType() == DOCTYPE && e.getEntryArg(0).equals(entityName) && (over || systemId2 == null)) {
                return e.getEntryArg(1);
            }
        }
        return resolveSubordinateCatalogs(DOCTYPE, entityName, publicId, systemId2);
    }

    public String resolveDocument() throws IOException {
        this.catalogManager.debug.message(3, "resolveDocument");
        Enumeration en = this.catalogEntries.elements();
        while (en.hasMoreElements()) {
            CatalogEntry e = (CatalogEntry) en.nextElement();
            if (e.getEntryType() == DOCUMENT) {
                return e.getEntryArg(0);
            }
        }
        return resolveSubordinateCatalogs(DOCUMENT, null, null, null);
    }

    public String resolveEntity(String entityName, String publicId, String systemId) throws IOException {
        String resolved = null;
        this.catalogManager.debug.message(3, "resolveEntity(" + entityName + "," + publicId + "," + systemId + ")");
        String systemId2 = normalizeURI(systemId);
        if (publicId != null && publicId.startsWith("urn:publicid:")) {
            publicId = PublicId.decodeURN(publicId);
        }
        if (systemId2 != null && systemId2.startsWith("urn:publicid:")) {
            String systemId3 = PublicId.decodeURN(systemId2);
            if (publicId != null && !publicId.equals(systemId3)) {
                this.catalogManager.debug.message(1, "urn:publicid: system identifier differs from public identifier; using public identifier");
                systemId2 = null;
            } else {
                publicId = systemId3;
                systemId2 = null;
            }
        }
        if (systemId2 != null && (resolved = resolveLocalSystem(systemId2)) != null) {
            return resolved;
        }
        if (publicId != null && (resolved = resolveLocalPublic(ENTITY, entityName, publicId, systemId2)) != null) {
            return resolved;
        }
        boolean over = this.default_override;
        Enumeration en = this.catalogEntries.elements();
        while (en.hasMoreElements()) {
            CatalogEntry e = (CatalogEntry) en.nextElement();
            if (e.getEntryType() == OVERRIDE) {
                over = e.getEntryArg(0).equalsIgnoreCase("YES");
            } else if (e.getEntryType() == ENTITY && e.getEntryArg(0).equals(entityName) && (over || systemId2 == null)) {
                return e.getEntryArg(1);
            }
        }
        return resolveSubordinateCatalogs(ENTITY, entityName, publicId, systemId2);
    }

    public String resolveNotation(String notationName, String publicId, String systemId) throws IOException {
        String resolved = null;
        this.catalogManager.debug.message(3, "resolveNotation(" + notationName + "," + publicId + "," + systemId + ")");
        String systemId2 = normalizeURI(systemId);
        if (publicId != null && publicId.startsWith("urn:publicid:")) {
            publicId = PublicId.decodeURN(publicId);
        }
        if (systemId2 != null && systemId2.startsWith("urn:publicid:")) {
            String systemId3 = PublicId.decodeURN(systemId2);
            if (publicId != null && !publicId.equals(systemId3)) {
                this.catalogManager.debug.message(1, "urn:publicid: system identifier differs from public identifier; using public identifier");
                systemId2 = null;
            } else {
                publicId = systemId3;
                systemId2 = null;
            }
        }
        if (systemId2 != null && (resolved = resolveLocalSystem(systemId2)) != null) {
            return resolved;
        }
        if (publicId != null && (resolved = resolveLocalPublic(NOTATION, notationName, publicId, systemId2)) != null) {
            return resolved;
        }
        boolean over = this.default_override;
        Enumeration en = this.catalogEntries.elements();
        while (en.hasMoreElements()) {
            CatalogEntry e = (CatalogEntry) en.nextElement();
            if (e.getEntryType() == OVERRIDE) {
                over = e.getEntryArg(0).equalsIgnoreCase("YES");
            } else if (e.getEntryType() == NOTATION && e.getEntryArg(0).equals(notationName) && (over || systemId2 == null)) {
                return e.getEntryArg(1);
            }
        }
        return resolveSubordinateCatalogs(NOTATION, notationName, publicId, systemId2);
    }

    public String resolvePublic(String publicId, String systemId) throws IOException {
        String resolved;
        this.catalogManager.debug.message(3, "resolvePublic(" + publicId + "," + systemId + ")");
        String systemId2 = normalizeURI(systemId);
        if (publicId != null && publicId.startsWith("urn:publicid:")) {
            publicId = PublicId.decodeURN(publicId);
        }
        if (systemId2 != null && systemId2.startsWith("urn:publicid:")) {
            String systemId3 = PublicId.decodeURN(systemId2);
            if (publicId != null && !publicId.equals(systemId3)) {
                this.catalogManager.debug.message(1, "urn:publicid: system identifier differs from public identifier; using public identifier");
                systemId2 = null;
            } else {
                publicId = systemId3;
                systemId2 = null;
            }
        }
        if (systemId2 != null && (resolved = resolveLocalSystem(systemId2)) != null) {
            return resolved;
        }
        String resolved2 = resolveLocalPublic(PUBLIC, null, publicId, systemId2);
        return resolved2 != null ? resolved2 : resolveSubordinateCatalogs(PUBLIC, null, publicId, systemId2);
    }

    protected synchronized String resolveLocalPublic(int entityType, String entityName, String publicId, String systemId) throws IOException {
        String resolved;
        String publicId2 = PublicId.normalize(publicId);
        if (systemId == null || (resolved = resolveLocalSystem(systemId)) == null) {
            boolean over = this.default_override;
            Enumeration en = this.catalogEntries.elements();
            while (en.hasMoreElements()) {
                CatalogEntry e = (CatalogEntry) en.nextElement();
                if (e.getEntryType() == OVERRIDE) {
                    over = e.getEntryArg(0).equalsIgnoreCase("YES");
                } else if (e.getEntryType() == PUBLIC && e.getEntryArg(0).equals(publicId2) && (over || systemId == null)) {
                    resolved = e.getEntryArg(1);
                }
            }
            boolean over2 = this.default_override;
            Enumeration en2 = this.catalogEntries.elements();
            Vector delCats = new Vector();
            while (en2.hasMoreElements()) {
                CatalogEntry e2 = (CatalogEntry) en2.nextElement();
                if (e2.getEntryType() == OVERRIDE) {
                    over2 = e2.getEntryArg(0).equalsIgnoreCase("YES");
                } else if (e2.getEntryType() == DELEGATE_PUBLIC && (over2 || systemId == null)) {
                    String p = e2.getEntryArg(0);
                    if (p.length() <= publicId2.length() && p.equals(publicId2.substring(0, p.length()))) {
                        delCats.addElement(e2.getEntryArg(1));
                    }
                }
            }
            if (delCats.size() > 0) {
                Enumeration enCats = delCats.elements();
                if (this.catalogManager.debug.getDebug() > 1) {
                    this.catalogManager.debug.message(2, "Switching to delegated catalog(s):");
                    while (enCats.hasMoreElements()) {
                        String delegatedCatalog = (String) enCats.nextElement();
                        this.catalogManager.debug.message(2, "\t" + delegatedCatalog);
                    }
                }
                Catalog dcat = newCatalog();
                Enumeration enCats2 = delCats.elements();
                while (enCats2.hasMoreElements()) {
                    String delegatedCatalog2 = (String) enCats2.nextElement();
                    dcat.parseCatalog(delegatedCatalog2);
                }
                resolved = dcat.resolvePublic(publicId2, null);
            } else {
                resolved = null;
            }
        }
        return resolved;
    }

    public String resolveSystem(String systemId) throws IOException {
        String resolved;
        this.catalogManager.debug.message(3, "resolveSystem(" + systemId + ")");
        String systemId2 = normalizeURI(systemId);
        if (systemId2 == null || !systemId2.startsWith("urn:publicid:")) {
            return (systemId2 == null || (resolved = resolveLocalSystem(systemId2)) == null) ? resolveSubordinateCatalogs(SYSTEM, null, null, systemId2) : resolved;
        }
        return resolvePublic(PublicId.decodeURN(systemId2), null);
    }

    protected String resolveLocalSystem(String systemId) throws IOException {
        String osname = System.getProperty("os.name");
        boolean windows = osname.indexOf("Windows") >= 0;
        Enumeration en = this.catalogEntries.elements();
        while (en.hasMoreElements()) {
            CatalogEntry e = (CatalogEntry) en.nextElement();
            if (e.getEntryType() == SYSTEM && (e.getEntryArg(0).equals(systemId) || (windows && e.getEntryArg(0).equalsIgnoreCase(systemId)))) {
                return e.getEntryArg(1);
            }
        }
        Enumeration en2 = this.catalogEntries.elements();
        String startString = null;
        String prefix = null;
        while (en2.hasMoreElements()) {
            CatalogEntry e2 = (CatalogEntry) en2.nextElement();
            if (e2.getEntryType() == REWRITE_SYSTEM) {
                String p = e2.getEntryArg(0);
                if (p.length() <= systemId.length() && p.equals(systemId.substring(0, p.length())) && (startString == null || p.length() > startString.length())) {
                    startString = p;
                    prefix = e2.getEntryArg(1);
                }
            }
        }
        if (prefix != null) {
            return String.valueOf(prefix) + systemId.substring(startString.length());
        }
        Enumeration en3 = this.catalogEntries.elements();
        String suffixString = null;
        String suffixURI = null;
        while (en3.hasMoreElements()) {
            CatalogEntry e3 = (CatalogEntry) en3.nextElement();
            if (e3.getEntryType() == SYSTEM_SUFFIX) {
                String p2 = e3.getEntryArg(0);
                if (p2.length() <= systemId.length() && systemId.endsWith(p2) && (suffixString == null || p2.length() > suffixString.length())) {
                    suffixString = p2;
                    suffixURI = e3.getEntryArg(1);
                }
            }
        }
        if (suffixURI == null) {
            Enumeration en4 = this.catalogEntries.elements();
            Vector delCats = new Vector();
            while (en4.hasMoreElements()) {
                CatalogEntry e4 = (CatalogEntry) en4.nextElement();
                if (e4.getEntryType() == DELEGATE_SYSTEM) {
                    String p3 = e4.getEntryArg(0);
                    if (p3.length() <= systemId.length() && p3.equals(systemId.substring(0, p3.length()))) {
                        delCats.addElement(e4.getEntryArg(1));
                    }
                }
            }
            if (delCats.size() > 0) {
                Enumeration enCats = delCats.elements();
                if (this.catalogManager.debug.getDebug() > 1) {
                    this.catalogManager.debug.message(2, "Switching to delegated catalog(s):");
                    while (enCats.hasMoreElements()) {
                        String delegatedCatalog = (String) enCats.nextElement();
                        this.catalogManager.debug.message(2, "\t" + delegatedCatalog);
                    }
                }
                Catalog dcat = newCatalog();
                Enumeration enCats2 = delCats.elements();
                while (enCats2.hasMoreElements()) {
                    String delegatedCatalog2 = (String) enCats2.nextElement();
                    dcat.parseCatalog(delegatedCatalog2);
                }
                String suffixURI2 = dcat.resolveSystem(systemId);
                return suffixURI2;
            }
            return null;
        }
        return suffixURI;
    }

    public String resolveURI(String uri) throws IOException {
        String resolved;
        this.catalogManager.debug.message(3, "resolveURI(" + uri + ")");
        String uri2 = normalizeURI(uri);
        if (uri2 == null || !uri2.startsWith("urn:publicid:")) {
            return (uri2 == null || (resolved = resolveLocalURI(uri2)) == null) ? resolveSubordinateCatalogs(URI, null, null, uri2) : resolved;
        }
        return resolvePublic(PublicId.decodeURN(uri2), null);
    }

    protected String resolveLocalURI(String uri) throws IOException {
        Enumeration en = this.catalogEntries.elements();
        while (en.hasMoreElements()) {
            CatalogEntry e = (CatalogEntry) en.nextElement();
            if (e.getEntryType() == URI && e.getEntryArg(0).equals(uri)) {
                return e.getEntryArg(1);
            }
        }
        Enumeration en2 = this.catalogEntries.elements();
        String startString = null;
        String prefix = null;
        while (en2.hasMoreElements()) {
            CatalogEntry e2 = (CatalogEntry) en2.nextElement();
            if (e2.getEntryType() == REWRITE_URI) {
                String p = e2.getEntryArg(0);
                if (p.length() <= uri.length() && p.equals(uri.substring(0, p.length())) && (startString == null || p.length() > startString.length())) {
                    startString = p;
                    prefix = e2.getEntryArg(1);
                }
            }
        }
        if (prefix != null) {
            return String.valueOf(prefix) + uri.substring(startString.length());
        }
        Enumeration en3 = this.catalogEntries.elements();
        String suffixString = null;
        String suffixURI = null;
        while (en3.hasMoreElements()) {
            CatalogEntry e3 = (CatalogEntry) en3.nextElement();
            if (e3.getEntryType() == URI_SUFFIX) {
                String p2 = e3.getEntryArg(0);
                if (p2.length() <= uri.length() && uri.endsWith(p2) && (suffixString == null || p2.length() > suffixString.length())) {
                    suffixString = p2;
                    suffixURI = e3.getEntryArg(1);
                }
            }
        }
        if (suffixURI == null) {
            Enumeration en4 = this.catalogEntries.elements();
            Vector delCats = new Vector();
            while (en4.hasMoreElements()) {
                CatalogEntry e4 = (CatalogEntry) en4.nextElement();
                if (e4.getEntryType() == DELEGATE_URI) {
                    String p3 = e4.getEntryArg(0);
                    if (p3.length() <= uri.length() && p3.equals(uri.substring(0, p3.length()))) {
                        delCats.addElement(e4.getEntryArg(1));
                    }
                }
            }
            if (delCats.size() > 0) {
                Enumeration enCats = delCats.elements();
                if (this.catalogManager.debug.getDebug() > 1) {
                    this.catalogManager.debug.message(2, "Switching to delegated catalog(s):");
                    while (enCats.hasMoreElements()) {
                        String delegatedCatalog = (String) enCats.nextElement();
                        this.catalogManager.debug.message(2, "\t" + delegatedCatalog);
                    }
                }
                Catalog dcat = newCatalog();
                Enumeration enCats2 = delCats.elements();
                while (enCats2.hasMoreElements()) {
                    String delegatedCatalog2 = (String) enCats2.nextElement();
                    dcat.parseCatalog(delegatedCatalog2);
                }
                String suffixURI2 = dcat.resolveURI(uri);
                return suffixURI2;
            }
            return null;
        }
        return suffixURI;
    }

    protected synchronized String resolveSubordinateCatalogs(int entityType, String entityName, String publicId, String systemId) throws IOException {
        String resolved;
        Catalog c;
        for (int catPos = 0; catPos < this.catalogs.size(); catPos++) {
            try {
                c = (Catalog) this.catalogs.elementAt(catPos);
            } catch (ClassCastException e) {
                String catfile = (String) this.catalogs.elementAt(catPos);
                c = newCatalog();
                try {
                    try {
                        c.parseCatalog(catfile);
                    } catch (MalformedURLException e2) {
                        this.catalogManager.debug.message(1, "Malformed Catalog URL", catfile);
                    }
                } catch (FileNotFoundException e3) {
                    this.catalogManager.debug.message(1, "Failed to load catalog, file not found", catfile);
                } catch (IOException e4) {
                    this.catalogManager.debug.message(1, "Failed to load catalog, I/O error", catfile);
                }
                this.catalogs.setElementAt(c, catPos);
            }
            resolved = null;
            if (entityType == DOCTYPE) {
                resolved = c.resolveDoctype(entityName, publicId, systemId);
            } else if (entityType == DOCUMENT) {
                resolved = c.resolveDocument();
            } else if (entityType == ENTITY) {
                resolved = c.resolveEntity(entityName, publicId, systemId);
            } else if (entityType == NOTATION) {
                resolved = c.resolveNotation(entityName, publicId, systemId);
            } else if (entityType == PUBLIC) {
                resolved = c.resolvePublic(publicId, systemId);
            } else if (entityType == SYSTEM) {
                resolved = c.resolveSystem(systemId);
            } else if (entityType == URI) {
                resolved = c.resolveURI(systemId);
            }
            if (resolved == null) {
            }
        }
        resolved = null;
        return resolved;
    }

    protected String fixSlashes(String sysid) {
        return sysid.replace('\\', '/');
    }

    protected String makeAbsolute(String sysid) {
        URL local = null;
        String sysid2 = fixSlashes(sysid);
        try {
            URL local2 = new URL(this.base, sysid2);
            local = local2;
        } catch (MalformedURLException e) {
            this.catalogManager.debug.message(1, "Malformed URL on system identifier", sysid2);
        }
        if (local != null) {
            String sysid3 = local.toString();
            return sysid3;
        }
        return sysid2;
    }

    protected String normalizeURI(String uriref) {
        String newRef = "";
        if (uriref == null) {
            return null;
        }
        try {
            byte[] bytes = uriref.getBytes("UTF-8");
            for (int count = 0; count < bytes.length; count++) {
                int ch = bytes[count] & 255;
                if (ch <= 32 || ch > 127 || ch == 34 || ch == 60 || ch == 62 || ch == 92 || ch == 94 || ch == 96 || ch == 123 || ch == 124 || ch == 125 || ch == 127) {
                    newRef = String.valueOf(newRef) + encodedByte(ch);
                } else {
                    newRef = String.valueOf(newRef) + ((char) bytes[count]);
                }
            }
            return newRef;
        } catch (UnsupportedEncodingException e) {
            this.catalogManager.debug.message(1, "UTF-8 is an unsupported encoding!?");
            return uriref;
        }
    }

    protected String encodedByte(int b) {
        String hex = Integer.toHexString(b).toUpperCase();
        return hex.length() < 2 ? "%0" + hex : "%" + hex;
    }

    protected void addDelegate(CatalogEntry entry) {
        int pos = 0;
        String partial = entry.getEntryArg(0);
        Enumeration local = this.localDelegate.elements();
        while (local.hasMoreElements()) {
            CatalogEntry dpe = (CatalogEntry) local.nextElement();
            String dp = dpe.getEntryArg(0);
            if (!dp.equals(partial)) {
                if (dp.length() > partial.length()) {
                    pos++;
                }
                if (dp.length() < partial.length()) {
                    break;
                }
            } else {
                return;
            }
        }
        if (this.localDelegate.size() == 0) {
            this.localDelegate.addElement(entry);
        } else {
            this.localDelegate.insertElementAt(entry, pos);
        }
    }
}
