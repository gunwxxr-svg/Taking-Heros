package mf.org.apache.xml.resolver.readers;

import com.google.android.exoplayer2.source.smoothstreaming.manifest.SsManifestParser;
import java.util.Vector;
import mf.javax.xml.parsers.SAXParserFactory;
import mf.org.apache.xml.resolver.Catalog;
import mf.org.apache.xml.resolver.CatalogEntry;
import mf.org.apache.xml.resolver.CatalogException;
import mf.org.apache.xml.resolver.helpers.PublicId;
import org.xml.sax.Attributes;
import org.xml.sax.Locator;
import org.xml.sax.SAXException;

/* JADX INFO: loaded from: classes3.dex */
public class XCatalogReader extends SAXCatalogReader implements SAXCatalogParser {
    protected Catalog catalog;

    @Override // mf.org.apache.xml.resolver.readers.SAXCatalogParser
    public void setCatalog(Catalog catalog) {
        this.catalog = catalog;
        this.debug = catalog.getCatalogManager().debug;
    }

    public Catalog getCatalog() {
        return this.catalog;
    }

    public XCatalogReader() {
        this.catalog = null;
    }

    public XCatalogReader(SAXParserFactory parserFactory, Catalog catalog) {
        super(parserFactory);
        this.catalog = null;
        setCatalog(catalog);
    }

    @Override // mf.org.apache.xml.resolver.readers.SAXCatalogReader, org.xml.sax.ContentHandler, org.xml.sax.DocumentHandler
    public void setDocumentLocator(Locator locator) {
    }

    @Override // mf.org.apache.xml.resolver.readers.SAXCatalogReader, org.xml.sax.ContentHandler, org.xml.sax.DocumentHandler
    public void startDocument() throws SAXException {
    }

    @Override // mf.org.apache.xml.resolver.readers.SAXCatalogReader, org.xml.sax.ContentHandler, org.xml.sax.DocumentHandler
    public void endDocument() throws SAXException {
    }

    @Override // mf.org.apache.xml.resolver.readers.SAXCatalogReader, org.xml.sax.ContentHandler
    public void startElement(String namespaceURI, String localName, String qName, Attributes atts) throws SAXException {
        int entryType = -1;
        Vector entryArgs = new Vector();
        if (localName.equals("Base")) {
            entryType = Catalog.BASE;
            entryArgs.add(atts.getValue("HRef"));
            this.debug.message(4, "Base", atts.getValue("HRef"));
        } else if (localName.equals("Delegate")) {
            entryType = Catalog.DELEGATE_PUBLIC;
            entryArgs.add(atts.getValue("PublicID"));
            entryArgs.add(atts.getValue("HRef"));
            this.debug.message(4, "Delegate", PublicId.normalize(atts.getValue("PublicID")), atts.getValue("HRef"));
        } else if (localName.equals("Extend")) {
            entryType = Catalog.CATALOG;
            entryArgs.add(atts.getValue("HRef"));
            this.debug.message(4, "Extend", atts.getValue("HRef"));
        } else if (localName.equals("Map")) {
            entryType = Catalog.PUBLIC;
            entryArgs.add(atts.getValue("PublicID"));
            entryArgs.add(atts.getValue("HRef"));
            this.debug.message(4, "Map", PublicId.normalize(atts.getValue("PublicID")), atts.getValue("HRef"));
        } else if (localName.equals("Remap")) {
            entryType = Catalog.SYSTEM;
            entryArgs.add(atts.getValue(SsManifestParser.ProtectionParser.KEY_SYSTEM_ID));
            entryArgs.add(atts.getValue("HRef"));
            this.debug.message(4, "Remap", atts.getValue(SsManifestParser.ProtectionParser.KEY_SYSTEM_ID), atts.getValue("HRef"));
        } else if (!localName.equals("XCatalog")) {
            this.debug.message(1, "Invalid catalog entry type", localName);
        }
        if (entryType >= 0) {
            try {
                CatalogEntry ce = new CatalogEntry(entryType, entryArgs);
                this.catalog.addEntry(ce);
            } catch (CatalogException cex) {
                if (cex.getExceptionType() == 3) {
                    this.debug.message(1, "Invalid catalog entry type", localName);
                } else if (cex.getExceptionType() == 2) {
                    this.debug.message(1, "Invalid catalog entry", localName);
                }
            }
        }
    }

    @Override // mf.org.apache.xml.resolver.readers.SAXCatalogReader, org.xml.sax.ContentHandler
    public void endElement(String namespaceURI, String localName, String qName) throws SAXException {
    }

    @Override // mf.org.apache.xml.resolver.readers.SAXCatalogReader, org.xml.sax.ContentHandler, org.xml.sax.DocumentHandler
    public void characters(char[] ch, int start, int length) throws SAXException {
    }

    @Override // mf.org.apache.xml.resolver.readers.SAXCatalogReader, org.xml.sax.ContentHandler, org.xml.sax.DocumentHandler
    public void ignorableWhitespace(char[] ch, int start, int length) throws SAXException {
    }

    @Override // mf.org.apache.xml.resolver.readers.SAXCatalogReader, org.xml.sax.ContentHandler, org.xml.sax.DocumentHandler
    public void processingInstruction(String target, String data) throws SAXException {
    }

    @Override // mf.org.apache.xml.resolver.readers.SAXCatalogReader, org.xml.sax.ContentHandler
    public void skippedEntity(String name) throws SAXException {
    }

    @Override // mf.org.apache.xml.resolver.readers.SAXCatalogReader, org.xml.sax.ContentHandler
    public void startPrefixMapping(String prefix, String uri) throws SAXException {
    }

    @Override // mf.org.apache.xml.resolver.readers.SAXCatalogReader, org.xml.sax.ContentHandler
    public void endPrefixMapping(String prefix) throws SAXException {
    }
}
