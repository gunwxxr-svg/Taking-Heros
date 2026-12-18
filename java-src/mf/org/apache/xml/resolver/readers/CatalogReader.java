package mf.org.apache.xml.resolver.readers;

import java.io.IOException;
import java.io.InputStream;
import mf.org.apache.xml.resolver.Catalog;
import mf.org.apache.xml.resolver.CatalogException;

/* JADX INFO: loaded from: classes2.dex */
public interface CatalogReader {
    void readCatalog(Catalog catalog, InputStream inputStream) throws CatalogException, IOException;

    void readCatalog(Catalog catalog, String str) throws CatalogException, IOException;
}
