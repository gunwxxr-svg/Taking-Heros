package mf.org.apache.xml.resolver.readers;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.URLConnection;
import java.util.Stack;
import java.util.Vector;
import mf.org.apache.xml.resolver.Catalog;
import mf.org.apache.xml.resolver.CatalogEntry;
import mf.org.apache.xml.resolver.CatalogException;

/* JADX INFO: loaded from: classes3.dex */
public class TextCatalogReader implements CatalogReader {
    protected InputStream catfile = null;
    protected int[] stack = new int[3];
    protected Stack tokenStack = new Stack();
    protected int top = -1;
    protected boolean caseSensitive = false;

    public void setCaseSensitive(boolean isCaseSensitive) {
        this.caseSensitive = isCaseSensitive;
    }

    public boolean getCaseSensitive() {
        return this.caseSensitive;
    }

    @Override // mf.org.apache.xml.resolver.readers.CatalogReader
    public void readCatalog(Catalog catalog, String fileUrl) throws IOException {
        URL catURL;
        try {
            catURL = new URL(fileUrl);
        } catch (MalformedURLException e) {
            catURL = new URL("file:///" + fileUrl);
        }
        URLConnection urlCon = catURL.openConnection();
        try {
            readCatalog(catalog, urlCon.getInputStream());
        } catch (FileNotFoundException e2) {
            catalog.getCatalogManager().debug.message(1, "Failed to load catalog, file not found", catURL.toString());
        }
    }

    @Override // mf.org.apache.xml.resolver.readers.CatalogReader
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

    protected void finalize() {
        if (this.catfile != null) {
            try {
                this.catfile.close();
            } catch (IOException e) {
            }
        }
        this.catfile = null;
    }

    protected String nextToken() throws CatalogException, IOException {
        int nextch;
        String token = "";
        if (!this.tokenStack.empty()) {
            return (String) this.tokenStack.pop();
        }
        do {
            int ch = this.catfile.read();
            while (ch <= 32) {
                ch = this.catfile.read();
                if (ch < 0) {
                    return null;
                }
            }
            int nextch2 = this.catfile.read();
            if (nextch2 >= 0) {
                if (ch == 45 && nextch2 == 45) {
                    int ch2 = 32;
                    nextch = nextChar();
                    while (true) {
                        if ((ch2 == 45 && nextch == 45) || nextch <= 0) {
                            break;
                        }
                        ch2 = nextch;
                        nextch = nextChar();
                    }
                } else {
                    int[] iArr = this.stack;
                    int i = this.top + 1;
                    this.top = i;
                    iArr[i] = nextch2;
                    int[] iArr2 = this.stack;
                    int i2 = this.top + 1;
                    this.top = i2;
                    iArr2[i2] = ch;
                    int ch3 = nextChar();
                    if (ch3 != 34 && ch3 != 39) {
                        while (ch3 > 32) {
                            int nextch3 = nextChar();
                            if (ch3 == 45 && nextch3 == 45) {
                                int[] iArr3 = this.stack;
                                int i3 = this.top + 1;
                                this.top = i3;
                                iArr3[i3] = ch3;
                                int[] iArr4 = this.stack;
                                int i4 = this.top + 1;
                                this.top = i4;
                                iArr4[i4] = nextch3;
                                return token;
                            }
                            char[] chararr = {(char) ch3};
                            String s = new String(chararr);
                            token = token.concat(s);
                            ch3 = nextch3;
                        }
                        return token;
                    }
                    while (true) {
                        int ch4 = nextChar();
                        if (ch4 == ch3) {
                            return token;
                        }
                        char[] chararr2 = {(char) ch4};
                        String s2 = new String(chararr2);
                        token = token.concat(s2);
                    }
                }
            } else {
                return null;
            }
        } while (nextch >= 0);
        throw new CatalogException(8, "Unterminated comment in catalog file; EOF treated as end-of-comment.");
    }

    protected int nextChar() throws IOException {
        if (this.top < 0) {
            return this.catfile.read();
        }
        int[] iArr = this.stack;
        int i = this.top;
        this.top = i - 1;
        return iArr[i];
    }
}
