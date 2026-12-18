package mf.org.apache.xml.resolver.readers;

import mf.org.apache.xml.resolver.Catalog;
import mf.org.w3c.dom.Node;

/* JADX INFO: loaded from: classes2.dex */
public interface DOMCatalogParser {
    void parseCatalogEntry(Catalog catalog, Node node);
}
