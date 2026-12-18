package mf.org.apache.xml.resolver.helpers;

import com.safedk.android.internal.special.SpecialsBridge;
import java.io.InputStream;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.Hashtable;
import mf.javax.xml.transform.Source;
import mf.javax.xml.transform.TransformerException;
import mf.javax.xml.transform.URIResolver;
import mf.javax.xml.transform.sax.SAXSource;
import org.xml.sax.EntityResolver;
import org.xml.sax.InputSource;

/* JADX INFO: loaded from: classes3.dex */
public class BootstrapResolver implements EntityResolver, URIResolver {
    public static final String xCatalogPubId = "-//DTD XCatalog//EN";
    public static final String xmlCatalogPubId = "-//OASIS//DTD XML Catalogs V1.0//EN";
    public static final String xmlCatalogRNG = "http://www.oasis-open.org/committees/entity/release/1.0/catalog.rng";
    public static final String xmlCatalogSysId = "http://www.oasis-open.org/committees/entity/release/1.0/catalog.dtd";
    public static final String xmlCatalogXSD = "http://www.oasis-open.org/committees/entity/release/1.0/catalog.xsd";
    private Hashtable publicMap = new Hashtable();
    private Hashtable systemMap = new Hashtable();
    private Hashtable uriMap = new Hashtable();

    public BootstrapResolver() {
        URL url = getClass().getResource("/org/apache/xml/resolver/etc/catalog.dtd");
        if (url != null) {
            SpecialsBridge.hashtablePut(this.publicMap, xmlCatalogPubId, url.toString());
            SpecialsBridge.hashtablePut(this.systemMap, xmlCatalogSysId, url.toString());
        }
        URL url2 = getClass().getResource("/org/apache/xml/resolver/etc/catalog.rng");
        if (url2 != null) {
            SpecialsBridge.hashtablePut(this.uriMap, xmlCatalogRNG, url2.toString());
        }
        URL url3 = getClass().getResource("/org/apache/xml/resolver/etc/catalog.xsd");
        if (url3 != null) {
            SpecialsBridge.hashtablePut(this.uriMap, xmlCatalogXSD, url3.toString());
        }
        URL url4 = getClass().getResource("/org/apache/xml/resolver/etc/xcatalog.dtd");
        if (url4 != null) {
            SpecialsBridge.hashtablePut(this.publicMap, xCatalogPubId, url4.toString());
        }
    }

    @Override // org.xml.sax.EntityResolver
    public InputSource resolveEntity(String publicId, String systemId) {
        String resolved = null;
        if (systemId != null && this.systemMap.containsKey(systemId)) {
            resolved = (String) SpecialsBridge.hashtableGet(this.systemMap, systemId);
        } else if (publicId != null && this.publicMap.containsKey(publicId)) {
            resolved = (String) SpecialsBridge.hashtableGet(this.publicMap, publicId);
        }
        if (resolved == null) {
            return null;
        }
        try {
            InputSource iSource = new InputSource(resolved);
            iSource.setPublicId(publicId);
            URL url = new URL(resolved);
            InputStream iStream = url.openStream();
            iSource.setByteStream(iStream);
            return iSource;
        } catch (Exception e) {
            return null;
        }
    }

    @Override // mf.javax.xml.transform.URIResolver
    public Source resolve(String href, String base) throws TransformerException {
        String uri = href;
        int hashPos = href.indexOf("#");
        if (hashPos >= 0) {
            uri = href.substring(0, hashPos);
            href.substring(hashPos + 1);
        }
        String result = null;
        if (href != null && this.uriMap.containsKey(href)) {
            result = (String) SpecialsBridge.hashtableGet(this.uriMap, href);
        }
        if (result == null) {
            try {
                if (base == null) {
                    URL url = new URL(uri);
                    try {
                        result = url.toString();
                    } catch (MalformedURLException e) {
                        mue = e;
                        String absBase = makeAbsolute(base);
                        if (!absBase.equals(base)) {
                            return resolve(href, absBase);
                        }
                        throw new TransformerException("Malformed URL " + href + "(base " + base + ")", mue);
                    }
                } else {
                    URL baseURL = new URL(base);
                    URL url2 = href.length() == 0 ? baseURL : new URL(baseURL, uri);
                    result = url2.toString();
                }
            } catch (MalformedURLException e2) {
                mue = e2;
            }
        }
        SAXSource source = new SAXSource();
        source.setInputSource(new InputSource(result));
        return source;
    }

    private String makeAbsolute(String uri) {
        if (uri == null) {
            uri = "";
        }
        try {
            URL url = new URL(uri);
            return url.toString();
        } catch (MalformedURLException e) {
            try {
                URL fileURL = FileURL.makeURL(uri);
                return fileURL.toString();
            } catch (MalformedURLException e2) {
                return uri;
            }
        }
    }
}
