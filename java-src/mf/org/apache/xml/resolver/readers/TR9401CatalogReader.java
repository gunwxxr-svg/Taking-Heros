package mf.org.apache.xml.resolver.readers;

import java.io.IOException;
import java.io.InputStream;
import java.util.Vector;
import mf.org.apache.xml.resolver.Catalog;
import mf.org.apache.xml.resolver.CatalogEntry;
import mf.org.apache.xml.resolver.CatalogException;

/* JADX INFO: loaded from: classes4.dex */
public class TR9401CatalogReader extends TextCatalogReader {
    @Override // mf.org.apache.xml.resolver.readers.TextCatalogReader, mf.org.apache.xml.resolver.readers.CatalogReader
    public void readCatalog(Catalog catalog, InputStream is) throws IOException {
        String entryToken;
        this.catfile = is;
        if (this.catfile != null) {
            Vector unknownEntry = null;
            while (true) {
                try {
                    String token = nextToken();
                    if (token == null) {
                        break;
                    }
                    if (this.caseSensitive) {
                        entryToken = token;
                    } else {
                        entryToken = token.toUpperCase();
                    }
                    if (entryToken.equals("DELEGATE")) {
                        entryToken = "DELEGATE_PUBLIC";
                    }
                    try {
                        int type = CatalogEntry.getEntryType(entryToken);
                        int numArgs = CatalogEntry.getEntryArgCount(type);
                        Vector args = new Vector();
                        if (unknownEntry != null) {
                            catalog.unknownEntry(unknownEntry);
                            unknownEntry = null;
                        }
                        for (int count = 0; count < numArgs; count++) {
                            args.addElement(nextToken());
                        }
                        catalog.addEntry(new CatalogEntry(entryToken, args));
                    } catch (CatalogException cex) {
                        Vector unknownEntry2 = unknownEntry;
                        try {
                            if (cex.getExceptionType() == 3) {
                                unknownEntry = unknownEntry2 == null ? new Vector() : unknownEntry2;
                                unknownEntry.addElement(token);
                            } else if (cex.getExceptionType() == 2) {
                                catalog.getCatalogManager().debug.message(1, "Invalid catalog entry", token);
                                unknownEntry = null;
                            } else if (cex.getExceptionType() == 8) {
                                catalog.getCatalogManager().debug.message(1, cex.getMessage());
                                unknownEntry = unknownEntry2;
                            } else {
                                unknownEntry = unknownEntry2;
                            }
                        } catch (CatalogException e) {
                            cex2 = e;
                        }
                    }
                } catch (CatalogException e2) {
                    cex2 = e2;
                }
                cex2 = e2;
                if (cex2.getExceptionType() == 8) {
                    catalog.getCatalogManager().debug.message(1, cex2.getMessage());
                    return;
                }
                return;
            }
            if (unknownEntry != null) {
                catalog.unknownEntry(unknownEntry);
            }
            this.catfile.close();
            this.catfile = null;
        }
    }
}
