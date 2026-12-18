package mf.org.apache.xml.resolver;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.URLConnection;
import java.util.Enumeration;
import java.util.Vector;
import mf.javax.xml.parsers.SAXParserFactory;
import mf.org.apache.xml.resolver.readers.CatalogReader;
import mf.org.apache.xml.resolver.readers.OASISXMLCatalogReader;
import mf.org.apache.xml.resolver.readers.SAXCatalogReader;
import mf.org.apache.xml.resolver.readers.TR9401CatalogReader;

/* JADX INFO: loaded from: classes3.dex */
public class Resolver extends Catalog {
    public static final int URISUFFIX = CatalogEntry.addEntryType("URISUFFIX", 2);
    public static final int SYSTEMSUFFIX = CatalogEntry.addEntryType("SYSTEMSUFFIX", 2);
    public static final int RESOLVER = CatalogEntry.addEntryType("RESOLVER", 1);
    public static final int SYSTEMREVERSE = CatalogEntry.addEntryType("SYSTEMREVERSE", 1);

    @Override // mf.org.apache.xml.resolver.Catalog
    public void setupReaders() {
        SAXParserFactory spf = SAXParserFactory.newInstance();
        spf.setNamespaceAware(true);
        spf.setValidating(false);
        SAXCatalogReader saxReader = new SAXCatalogReader(spf);
        saxReader.setCatalogParser(null, "XCatalog", "org.apache.xml.resolver.readers.XCatalogReader");
        saxReader.setCatalogParser(OASISXMLCatalogReader.namespaceName, "catalog", "org.apache.xml.resolver.readers.ExtendedXMLCatalogReader");
        addReader("application/xml", saxReader);
        CatalogReader textReader = new TR9401CatalogReader();
        addReader("text/plain", textReader);
    }

    @Override // mf.org.apache.xml.resolver.Catalog
    public void addEntry(CatalogEntry entry) {
        int type = entry.getEntryType();
        if (type == URISUFFIX) {
            String suffix = normalizeURI(entry.getEntryArg(0));
            String fsi = makeAbsolute(normalizeURI(entry.getEntryArg(1)));
            entry.setEntryArg(1, fsi);
            this.catalogManager.debug.message(4, "URISUFFIX", suffix, fsi);
        } else if (type == SYSTEMSUFFIX) {
            String suffix2 = normalizeURI(entry.getEntryArg(0));
            String fsi2 = makeAbsolute(normalizeURI(entry.getEntryArg(1)));
            entry.setEntryArg(1, fsi2);
            this.catalogManager.debug.message(4, "SYSTEMSUFFIX", suffix2, fsi2);
        }
        super.addEntry(entry);
    }

    @Override // mf.org.apache.xml.resolver.Catalog
    public String resolveURI(String uri) throws IOException {
        String resolved = super.resolveURI(uri);
        if (resolved != null) {
            return resolved;
        }
        Enumeration en = this.catalogEntries.elements();
        while (en.hasMoreElements()) {
            CatalogEntry e = (CatalogEntry) en.nextElement();
            if (e.getEntryType() == RESOLVER) {
                resolved = resolveExternalSystem(uri, e.getEntryArg(0));
                if (resolved != null) {
                    return resolved;
                }
            } else if (e.getEntryType() == URISUFFIX) {
                String suffix = e.getEntryArg(0);
                String entryArg = e.getEntryArg(1);
                if (suffix.length() <= uri.length() && uri.substring(uri.length() - suffix.length()).equals(suffix)) {
                    return entryArg;
                }
            } else {
                continue;
            }
        }
        return resolveSubordinateCatalogs(Catalog.URI, null, null, uri);
    }

    @Override // mf.org.apache.xml.resolver.Catalog
    public String resolveSystem(String systemId) throws IOException {
        String resolved = super.resolveSystem(systemId);
        if (resolved != null) {
            return resolved;
        }
        Enumeration en = this.catalogEntries.elements();
        while (en.hasMoreElements()) {
            CatalogEntry e = (CatalogEntry) en.nextElement();
            if (e.getEntryType() == RESOLVER) {
                resolved = resolveExternalSystem(systemId, e.getEntryArg(0));
                if (resolved != null) {
                    return resolved;
                }
            } else if (e.getEntryType() == SYSTEMSUFFIX) {
                String suffix = e.getEntryArg(0);
                String entryArg = e.getEntryArg(1);
                if (suffix.length() <= systemId.length() && systemId.substring(systemId.length() - suffix.length()).equals(suffix)) {
                    return entryArg;
                }
            } else {
                continue;
            }
        }
        return resolveSubordinateCatalogs(Catalog.SYSTEM, null, null, systemId);
    }

    @Override // mf.org.apache.xml.resolver.Catalog
    public String resolvePublic(String publicId, String systemId) throws IOException {
        String resolved;
        String resolved2 = super.resolvePublic(publicId, systemId);
        if (resolved2 != null) {
            return resolved2;
        }
        Enumeration en = this.catalogEntries.elements();
        while (en.hasMoreElements()) {
            CatalogEntry e = (CatalogEntry) en.nextElement();
            if (e.getEntryType() == RESOLVER) {
                if (systemId != null && (resolved = resolveExternalSystem(systemId, e.getEntryArg(0))) != null) {
                    return resolved;
                }
                resolved2 = resolveExternalPublic(publicId, e.getEntryArg(0));
                if (resolved2 != null) {
                    return resolved2;
                }
            }
        }
        return resolveSubordinateCatalogs(Catalog.PUBLIC, null, publicId, systemId);
    }

    protected String resolveExternalSystem(String systemId, String resolver) throws IOException {
        Resolver r = queryResolver(resolver, "i2l", systemId, null);
        if (r != null) {
            return r.resolveSystem(systemId);
        }
        return null;
    }

    protected String resolveExternalPublic(String publicId, String resolver) throws IOException {
        Resolver r = queryResolver(resolver, "fpi2l", publicId, null);
        if (r != null) {
            return r.resolvePublic(publicId, null);
        }
        return null;
    }

    protected Resolver queryResolver(String resolver, String command, String arg1, String arg2) {
        String RFC2483 = String.valueOf(resolver) + "?command=" + command + "&format=tr9401&uri=" + arg1 + "&uri2=" + arg2;
        try {
            URL url = new URL(RFC2483);
            URLConnection urlCon = url.openConnection();
            urlCon.setUseCaches(false);
            Resolver r = (Resolver) newCatalog();
            String cType = urlCon.getContentType();
            if (cType.indexOf(";") > 0) {
                cType = cType.substring(0, cType.indexOf(";"));
            }
            r.parseCatalog(cType, urlCon.getInputStream());
            return r;
        } catch (MalformedURLException e) {
            this.catalogManager.debug.message(1, "Malformed resolver URL: " + RFC2483);
            return null;
        } catch (IOException e2) {
            this.catalogManager.debug.message(1, "I/O Exception opening resolver: " + RFC2483);
            return null;
        } catch (CatalogException cex) {
            if (cex.getExceptionType() == 6) {
                this.catalogManager.debug.message(1, "Unparseable catalog: " + RFC2483);
            } else if (cex.getExceptionType() == 5) {
                this.catalogManager.debug.message(1, "Unknown catalog format: " + RFC2483);
            }
            return null;
        }
    }

    private Vector appendVector(Vector vec, Vector appvec) {
        if (appvec != null) {
            for (int count = 0; count < appvec.size(); count++) {
                vec.addElement(appvec.elementAt(count));
            }
        }
        return vec;
    }

    public Vector resolveAllSystemReverse(String systemId) throws IOException {
        Vector resolved = new Vector();
        if (systemId != null) {
            Vector localResolved = resolveLocalSystemReverse(systemId);
            resolved = appendVector(resolved, localResolved);
        }
        Vector subResolved = resolveAllSubordinateCatalogs(SYSTEMREVERSE, null, null, systemId);
        return appendVector(resolved, subResolved);
    }

    public String resolveSystemReverse(String systemId) throws IOException {
        Vector resolved = resolveAllSystemReverse(systemId);
        if (resolved == null || resolved.size() <= 0) {
            return null;
        }
        return (String) resolved.elementAt(0);
    }

    public Vector resolveAllSystem(String systemId) throws IOException {
        Vector resolutions = new Vector();
        if (systemId != null) {
            Vector localResolutions = resolveAllLocalSystem(systemId);
            resolutions = appendVector(resolutions, localResolutions);
        }
        Vector subResolutions = resolveAllSubordinateCatalogs(SYSTEM, null, null, systemId);
        Vector resolutions2 = appendVector(resolutions, subResolutions);
        if (resolutions2.size() > 0) {
            return resolutions2;
        }
        return null;
    }

    private Vector resolveAllLocalSystem(String systemId) {
        Vector map = new Vector();
        String osname = System.getProperty("os.name");
        boolean windows = osname.indexOf("Windows") >= 0;
        Enumeration en = this.catalogEntries.elements();
        while (en.hasMoreElements()) {
            CatalogEntry e = (CatalogEntry) en.nextElement();
            if (e.getEntryType() == SYSTEM && (e.getEntryArg(0).equals(systemId) || (windows && e.getEntryArg(0).equalsIgnoreCase(systemId)))) {
                map.addElement(e.getEntryArg(1));
            }
        }
        if (map.size() == 0) {
            return null;
        }
        return map;
    }

    private Vector resolveLocalSystemReverse(String systemId) {
        Vector map = new Vector();
        String osname = System.getProperty("os.name");
        boolean windows = osname.indexOf("Windows") >= 0;
        Enumeration en = this.catalogEntries.elements();
        while (en.hasMoreElements()) {
            CatalogEntry e = (CatalogEntry) en.nextElement();
            if (e.getEntryType() == SYSTEM && (e.getEntryArg(1).equals(systemId) || (windows && e.getEntryArg(1).equalsIgnoreCase(systemId)))) {
                map.addElement(e.getEntryArg(0));
            }
        }
        if (map.size() == 0) {
            return null;
        }
        return map;
    }

    private synchronized Vector resolveAllSubordinateCatalogs(int entityType, String entityName, String publicId, String systemId) throws IOException {
        Vector resolutions;
        Vector vector;
        Resolver c;
        Vector resolutions2 = new Vector();
        int catPos = 0;
        while (true) {
            resolutions = resolutions2;
            if (catPos >= this.catalogs.size()) {
                break;
            }
            try {
                c = (Resolver) this.catalogs.elementAt(catPos);
            } catch (ClassCastException e) {
                String catfile = (String) this.catalogs.elementAt(catPos);
                c = (Resolver) newCatalog();
                try {
                    try {
                        c.parseCatalog(catfile);
                    } catch (FileNotFoundException e2) {
                        this.catalogManager.debug.message(1, "Failed to load catalog, file not found", catfile);
                    }
                } catch (MalformedURLException e3) {
                    this.catalogManager.debug.message(1, "Malformed Catalog URL", catfile);
                } catch (IOException e4) {
                    this.catalogManager.debug.message(1, "Failed to load catalog, I/O error", catfile);
                }
                this.catalogs.setElementAt(c, catPos);
            }
            if (entityType == DOCTYPE) {
                String resolved = c.resolveDoctype(entityName, publicId, systemId);
                if (resolved != null) {
                    resolutions.addElement(resolved);
                    vector = resolutions;
                }
                resolutions2 = resolutions;
            } else if (entityType == DOCUMENT) {
                String resolved2 = c.resolveDocument();
                if (resolved2 != null) {
                    resolutions.addElement(resolved2);
                    vector = resolutions;
                }
                resolutions2 = resolutions;
            } else if (entityType == ENTITY) {
                String resolved3 = c.resolveEntity(entityName, publicId, systemId);
                if (resolved3 != null) {
                    resolutions.addElement(resolved3);
                    vector = resolutions;
                }
                resolutions2 = resolutions;
            } else if (entityType == NOTATION) {
                String resolved4 = c.resolveNotation(entityName, publicId, systemId);
                if (resolved4 != null) {
                    resolutions.addElement(resolved4);
                    vector = resolutions;
                }
                resolutions2 = resolutions;
            } else {
                if (entityType == PUBLIC) {
                    String resolved5 = c.resolvePublic(publicId, systemId);
                    if (resolved5 != null) {
                        resolutions.addElement(resolved5);
                        vector = resolutions;
                    }
                } else {
                    if (entityType == SYSTEM) {
                        Vector localResolutions = c.resolveAllSystem(systemId);
                        resolutions = appendVector(resolutions, localResolutions);
                        break;
                    }
                    if (entityType == SYSTEMREVERSE) {
                        Vector localResolutions2 = c.resolveAllSystemReverse(systemId);
                        resolutions2 = appendVector(resolutions, localResolutions2);
                    }
                }
                resolutions2 = resolutions;
            }
            catPos++;
        }
        vector = resolutions != null ? resolutions : null;
        return vector;
    }
}
