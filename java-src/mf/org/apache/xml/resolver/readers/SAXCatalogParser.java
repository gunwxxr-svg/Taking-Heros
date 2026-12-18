package mf.org.apache.xml.resolver.readers;

import mf.org.apache.xml.resolver.Catalog;
import org.xml.sax.ContentHandler;
import org.xml.sax.DocumentHandler;

/* JADX INFO: loaded from: classes2.dex */
public interface SAXCatalogParser extends ContentHandler, DocumentHandler {
    void setCatalog(Catalog catalog);
}
