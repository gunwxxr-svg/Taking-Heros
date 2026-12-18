package mf.org.apache.xerces.impl;

import java.io.IOException;
import mf.org.apache.xerces.util.XML11Char;
import mf.org.apache.xerces.util.XMLChar;
import mf.org.apache.xerces.util.XMLStringBuffer;
import mf.org.apache.xerces.xni.QName;
import mf.org.apache.xerces.xni.XMLString;

/* JADX INFO: loaded from: classes3.dex */
public class XML11EntityScanner extends XMLEntityScanner {
    @Override // mf.org.apache.xerces.impl.XMLEntityScanner
    public int peekChar() throws IOException {
        if (this.fCurrentEntity.position == this.fCurrentEntity.count) {
            load(0, true);
        }
        char c = this.fCurrentEntity.ch[this.fCurrentEntity.position];
        if (this.fCurrentEntity.isExternal()) {
            if (c == '\r' || c == 133 || c == 8232) {
                return 10;
            }
            return c;
        }
        return c;
    }

    @Override // mf.org.apache.xerces.impl.XMLEntityScanner
    public int scanChar() throws IOException {
        if (this.fCurrentEntity.position == this.fCurrentEntity.count) {
            load(0, true);
        }
        char[] cArr = this.fCurrentEntity.ch;
        XMLEntityManager.ScannedEntity scannedEntity = this.fCurrentEntity;
        int i = scannedEntity.position;
        scannedEntity.position = i + 1;
        char c = cArr[i];
        boolean external = false;
        if (c == '\n' || ((c == '\r' || c == 133 || c == 8232) && (external = this.fCurrentEntity.isExternal()))) {
            this.fCurrentEntity.lineNumber++;
            this.fCurrentEntity.columnNumber = 1;
            if (this.fCurrentEntity.position == this.fCurrentEntity.count) {
                this.fCurrentEntity.ch[0] = c;
                load(1, false);
            }
            if (c == '\r' && external) {
                char[] cArr2 = this.fCurrentEntity.ch;
                XMLEntityManager.ScannedEntity scannedEntity2 = this.fCurrentEntity;
                int i2 = scannedEntity2.position;
                scannedEntity2.position = i2 + 1;
                char c2 = cArr2[i2];
                if (c2 != '\n' && c2 != 133) {
                    this.fCurrentEntity.position--;
                }
            }
            c = '\n';
        }
        this.fCurrentEntity.columnNumber++;
        return c;
    }

    @Override // mf.org.apache.xerces.impl.XMLEntityScanner
    public String scanNmtoken() throws IOException {
        if (this.fCurrentEntity.position == this.fCurrentEntity.count) {
            load(0, true);
        }
        int offset = this.fCurrentEntity.position;
        while (true) {
            char ch = this.fCurrentEntity.ch[this.fCurrentEntity.position];
            if (XML11Char.isXML11Name(ch)) {
                XMLEntityManager.ScannedEntity scannedEntity = this.fCurrentEntity;
                int i = scannedEntity.position + 1;
                scannedEntity.position = i;
                if (i != this.fCurrentEntity.count) {
                    continue;
                } else {
                    int length = this.fCurrentEntity.position - offset;
                    if (length == this.fCurrentEntity.ch.length) {
                        char[] tmp = new char[this.fCurrentEntity.ch.length << 1];
                        System.arraycopy(this.fCurrentEntity.ch, offset, tmp, 0, length);
                        this.fCurrentEntity.ch = tmp;
                    } else {
                        System.arraycopy(this.fCurrentEntity.ch, offset, this.fCurrentEntity.ch, 0, length);
                    }
                    offset = 0;
                    if (load(length, false)) {
                        break;
                    }
                }
            } else {
                if (!XML11Char.isXML11NameHighSurrogate(ch)) {
                    break;
                }
                XMLEntityManager.ScannedEntity scannedEntity2 = this.fCurrentEntity;
                int i2 = scannedEntity2.position + 1;
                scannedEntity2.position = i2;
                if (i2 == this.fCurrentEntity.count) {
                    int length2 = this.fCurrentEntity.position - offset;
                    if (length2 == this.fCurrentEntity.ch.length) {
                        char[] tmp2 = new char[this.fCurrentEntity.ch.length << 1];
                        System.arraycopy(this.fCurrentEntity.ch, offset, tmp2, 0, length2);
                        this.fCurrentEntity.ch = tmp2;
                    } else {
                        System.arraycopy(this.fCurrentEntity.ch, offset, this.fCurrentEntity.ch, 0, length2);
                    }
                    offset = 0;
                    if (load(length2, false)) {
                        this.fCurrentEntity.startPosition--;
                        this.fCurrentEntity.position--;
                        break;
                    }
                }
                char ch2 = this.fCurrentEntity.ch[this.fCurrentEntity.position];
                if (!XMLChar.isLowSurrogate(ch2) || !XML11Char.isXML11Name(XMLChar.supplemental(ch, ch2))) {
                    this.fCurrentEntity.position--;
                    break;
                }
                XMLEntityManager.ScannedEntity scannedEntity3 = this.fCurrentEntity;
                int i3 = scannedEntity3.position + 1;
                scannedEntity3.position = i3;
                if (i3 != this.fCurrentEntity.count) {
                    continue;
                } else {
                    int length3 = this.fCurrentEntity.position - offset;
                    if (length3 == this.fCurrentEntity.ch.length) {
                        char[] tmp3 = new char[this.fCurrentEntity.ch.length << 1];
                        System.arraycopy(this.fCurrentEntity.ch, offset, tmp3, 0, length3);
                        this.fCurrentEntity.ch = tmp3;
                    } else {
                        System.arraycopy(this.fCurrentEntity.ch, offset, this.fCurrentEntity.ch, 0, length3);
                    }
                    offset = 0;
                    if (load(length3, false)) {
                        break;
                    }
                }
            }
        }
        int length4 = this.fCurrentEntity.position - offset;
        this.fCurrentEntity.columnNumber += length4;
        if (length4 <= 0) {
            return null;
        }
        String symbol = this.fSymbolTable.addSymbol(this.fCurrentEntity.ch, offset, length4);
        return symbol;
    }

    @Override // mf.org.apache.xerces.impl.XMLEntityScanner
    public String scanName() throws IOException {
        if (this.fCurrentEntity.position == this.fCurrentEntity.count) {
            load(0, true);
        }
        int offset = this.fCurrentEntity.position;
        char ch = this.fCurrentEntity.ch[offset];
        if (XML11Char.isXML11NameStart(ch)) {
            XMLEntityManager.ScannedEntity scannedEntity = this.fCurrentEntity;
            int i = scannedEntity.position + 1;
            scannedEntity.position = i;
            if (i == this.fCurrentEntity.count) {
                this.fCurrentEntity.ch[0] = ch;
                offset = 0;
                if (load(1, false)) {
                    this.fCurrentEntity.columnNumber++;
                    return this.fSymbolTable.addSymbol(this.fCurrentEntity.ch, 0, 1);
                }
            }
        } else {
            if (!XML11Char.isXML11NameHighSurrogate(ch)) {
                return null;
            }
            XMLEntityManager.ScannedEntity scannedEntity2 = this.fCurrentEntity;
            int i2 = scannedEntity2.position + 1;
            scannedEntity2.position = i2;
            if (i2 == this.fCurrentEntity.count) {
                this.fCurrentEntity.ch[0] = ch;
                offset = 0;
                if (load(1, false)) {
                    this.fCurrentEntity.position--;
                    this.fCurrentEntity.startPosition--;
                    return null;
                }
            }
            char ch2 = this.fCurrentEntity.ch[this.fCurrentEntity.position];
            if (!XMLChar.isLowSurrogate(ch2) || !XML11Char.isXML11NameStart(XMLChar.supplemental(ch, ch2))) {
                this.fCurrentEntity.position--;
                return null;
            }
            XMLEntityManager.ScannedEntity scannedEntity3 = this.fCurrentEntity;
            int i3 = scannedEntity3.position + 1;
            scannedEntity3.position = i3;
            if (i3 == this.fCurrentEntity.count) {
                this.fCurrentEntity.ch[0] = ch;
                this.fCurrentEntity.ch[1] = ch2;
                offset = 0;
                if (load(2, false)) {
                    this.fCurrentEntity.columnNumber += 2;
                    return this.fSymbolTable.addSymbol(this.fCurrentEntity.ch, 0, 2);
                }
            }
        }
        while (true) {
            char ch3 = this.fCurrentEntity.ch[this.fCurrentEntity.position];
            if (XML11Char.isXML11Name(ch3)) {
                XMLEntityManager.ScannedEntity scannedEntity4 = this.fCurrentEntity;
                int i4 = scannedEntity4.position + 1;
                scannedEntity4.position = i4;
                if (i4 != this.fCurrentEntity.count) {
                    continue;
                } else {
                    int length = this.fCurrentEntity.position - offset;
                    if (length == this.fCurrentEntity.ch.length) {
                        char[] tmp = new char[this.fCurrentEntity.ch.length << 1];
                        System.arraycopy(this.fCurrentEntity.ch, offset, tmp, 0, length);
                        this.fCurrentEntity.ch = tmp;
                    } else {
                        System.arraycopy(this.fCurrentEntity.ch, offset, this.fCurrentEntity.ch, 0, length);
                    }
                    offset = 0;
                    if (load(length, false)) {
                        break;
                    }
                }
            } else {
                if (!XML11Char.isXML11NameHighSurrogate(ch3)) {
                    break;
                }
                XMLEntityManager.ScannedEntity scannedEntity5 = this.fCurrentEntity;
                int i5 = scannedEntity5.position + 1;
                scannedEntity5.position = i5;
                if (i5 == this.fCurrentEntity.count) {
                    int length2 = this.fCurrentEntity.position - offset;
                    if (length2 == this.fCurrentEntity.ch.length) {
                        char[] tmp2 = new char[this.fCurrentEntity.ch.length << 1];
                        System.arraycopy(this.fCurrentEntity.ch, offset, tmp2, 0, length2);
                        this.fCurrentEntity.ch = tmp2;
                    } else {
                        System.arraycopy(this.fCurrentEntity.ch, offset, this.fCurrentEntity.ch, 0, length2);
                    }
                    offset = 0;
                    if (load(length2, false)) {
                        this.fCurrentEntity.position--;
                        this.fCurrentEntity.startPosition--;
                        break;
                    }
                }
                char ch4 = this.fCurrentEntity.ch[this.fCurrentEntity.position];
                if (!XMLChar.isLowSurrogate(ch4) || !XML11Char.isXML11Name(XMLChar.supplemental(ch3, ch4))) {
                    this.fCurrentEntity.position--;
                    break;
                }
                XMLEntityManager.ScannedEntity scannedEntity6 = this.fCurrentEntity;
                int i6 = scannedEntity6.position + 1;
                scannedEntity6.position = i6;
                if (i6 != this.fCurrentEntity.count) {
                    continue;
                } else {
                    int length3 = this.fCurrentEntity.position - offset;
                    if (length3 == this.fCurrentEntity.ch.length) {
                        char[] tmp3 = new char[this.fCurrentEntity.ch.length << 1];
                        System.arraycopy(this.fCurrentEntity.ch, offset, tmp3, 0, length3);
                        this.fCurrentEntity.ch = tmp3;
                    } else {
                        System.arraycopy(this.fCurrentEntity.ch, offset, this.fCurrentEntity.ch, 0, length3);
                    }
                    offset = 0;
                    if (load(length3, false)) {
                        break;
                    }
                }
            }
        }
        int length4 = this.fCurrentEntity.position - offset;
        this.fCurrentEntity.columnNumber += length4;
        if (length4 <= 0) {
            return null;
        }
        String symbol = this.fSymbolTable.addSymbol(this.fCurrentEntity.ch, offset, length4);
        return symbol;
    }

    @Override // mf.org.apache.xerces.impl.XMLEntityScanner
    public String scanNCName() throws IOException {
        if (this.fCurrentEntity.position == this.fCurrentEntity.count) {
            load(0, true);
        }
        int offset = this.fCurrentEntity.position;
        char ch = this.fCurrentEntity.ch[offset];
        if (XML11Char.isXML11NCNameStart(ch)) {
            XMLEntityManager.ScannedEntity scannedEntity = this.fCurrentEntity;
            int i = scannedEntity.position + 1;
            scannedEntity.position = i;
            if (i == this.fCurrentEntity.count) {
                this.fCurrentEntity.ch[0] = ch;
                offset = 0;
                if (load(1, false)) {
                    this.fCurrentEntity.columnNumber++;
                    return this.fSymbolTable.addSymbol(this.fCurrentEntity.ch, 0, 1);
                }
            }
        } else {
            if (!XML11Char.isXML11NameHighSurrogate(ch)) {
                return null;
            }
            XMLEntityManager.ScannedEntity scannedEntity2 = this.fCurrentEntity;
            int i2 = scannedEntity2.position + 1;
            scannedEntity2.position = i2;
            if (i2 == this.fCurrentEntity.count) {
                this.fCurrentEntity.ch[0] = ch;
                offset = 0;
                if (load(1, false)) {
                    this.fCurrentEntity.position--;
                    this.fCurrentEntity.startPosition--;
                    return null;
                }
            }
            char ch2 = this.fCurrentEntity.ch[this.fCurrentEntity.position];
            if (!XMLChar.isLowSurrogate(ch2) || !XML11Char.isXML11NCNameStart(XMLChar.supplemental(ch, ch2))) {
                this.fCurrentEntity.position--;
                return null;
            }
            XMLEntityManager.ScannedEntity scannedEntity3 = this.fCurrentEntity;
            int i3 = scannedEntity3.position + 1;
            scannedEntity3.position = i3;
            if (i3 == this.fCurrentEntity.count) {
                this.fCurrentEntity.ch[0] = ch;
                this.fCurrentEntity.ch[1] = ch2;
                offset = 0;
                if (load(2, false)) {
                    this.fCurrentEntity.columnNumber += 2;
                    return this.fSymbolTable.addSymbol(this.fCurrentEntity.ch, 0, 2);
                }
            }
        }
        while (true) {
            char ch3 = this.fCurrentEntity.ch[this.fCurrentEntity.position];
            if (XML11Char.isXML11NCName(ch3)) {
                XMLEntityManager.ScannedEntity scannedEntity4 = this.fCurrentEntity;
                int i4 = scannedEntity4.position + 1;
                scannedEntity4.position = i4;
                if (i4 != this.fCurrentEntity.count) {
                    continue;
                } else {
                    int length = this.fCurrentEntity.position - offset;
                    if (length == this.fCurrentEntity.ch.length) {
                        char[] tmp = new char[this.fCurrentEntity.ch.length << 1];
                        System.arraycopy(this.fCurrentEntity.ch, offset, tmp, 0, length);
                        this.fCurrentEntity.ch = tmp;
                    } else {
                        System.arraycopy(this.fCurrentEntity.ch, offset, this.fCurrentEntity.ch, 0, length);
                    }
                    offset = 0;
                    if (load(length, false)) {
                        break;
                    }
                }
            } else {
                if (!XML11Char.isXML11NameHighSurrogate(ch3)) {
                    break;
                }
                XMLEntityManager.ScannedEntity scannedEntity5 = this.fCurrentEntity;
                int i5 = scannedEntity5.position + 1;
                scannedEntity5.position = i5;
                if (i5 == this.fCurrentEntity.count) {
                    int length2 = this.fCurrentEntity.position - offset;
                    if (length2 == this.fCurrentEntity.ch.length) {
                        char[] tmp2 = new char[this.fCurrentEntity.ch.length << 1];
                        System.arraycopy(this.fCurrentEntity.ch, offset, tmp2, 0, length2);
                        this.fCurrentEntity.ch = tmp2;
                    } else {
                        System.arraycopy(this.fCurrentEntity.ch, offset, this.fCurrentEntity.ch, 0, length2);
                    }
                    offset = 0;
                    if (load(length2, false)) {
                        this.fCurrentEntity.startPosition--;
                        this.fCurrentEntity.position--;
                        break;
                    }
                }
                char ch4 = this.fCurrentEntity.ch[this.fCurrentEntity.position];
                if (!XMLChar.isLowSurrogate(ch4) || !XML11Char.isXML11NCName(XMLChar.supplemental(ch3, ch4))) {
                    this.fCurrentEntity.position--;
                    break;
                }
                XMLEntityManager.ScannedEntity scannedEntity6 = this.fCurrentEntity;
                int i6 = scannedEntity6.position + 1;
                scannedEntity6.position = i6;
                if (i6 != this.fCurrentEntity.count) {
                    continue;
                } else {
                    int length3 = this.fCurrentEntity.position - offset;
                    if (length3 == this.fCurrentEntity.ch.length) {
                        char[] tmp3 = new char[this.fCurrentEntity.ch.length << 1];
                        System.arraycopy(this.fCurrentEntity.ch, offset, tmp3, 0, length3);
                        this.fCurrentEntity.ch = tmp3;
                    } else {
                        System.arraycopy(this.fCurrentEntity.ch, offset, this.fCurrentEntity.ch, 0, length3);
                    }
                    offset = 0;
                    if (load(length3, false)) {
                        break;
                    }
                }
            }
        }
        int length4 = this.fCurrentEntity.position - offset;
        this.fCurrentEntity.columnNumber += length4;
        if (length4 <= 0) {
            return null;
        }
        String symbol = this.fSymbolTable.addSymbol(this.fCurrentEntity.ch, offset, length4);
        return symbol;
    }

    @Override // mf.org.apache.xerces.impl.XMLEntityScanner
    public boolean scanQName(QName qname) throws IOException {
        String localpart;
        if (this.fCurrentEntity.position == this.fCurrentEntity.count) {
            load(0, true);
        }
        int offset = this.fCurrentEntity.position;
        char ch = this.fCurrentEntity.ch[offset];
        if (XML11Char.isXML11NCNameStart(ch)) {
            XMLEntityManager.ScannedEntity scannedEntity = this.fCurrentEntity;
            int i = scannedEntity.position + 1;
            scannedEntity.position = i;
            if (i == this.fCurrentEntity.count) {
                this.fCurrentEntity.ch[0] = ch;
                offset = 0;
                if (load(1, false)) {
                    this.fCurrentEntity.columnNumber++;
                    String name = this.fSymbolTable.addSymbol(this.fCurrentEntity.ch, 0, 1);
                    qname.setValues(null, name, name, null);
                    return true;
                }
            }
        } else if (XML11Char.isXML11NameHighSurrogate(ch)) {
            XMLEntityManager.ScannedEntity scannedEntity2 = this.fCurrentEntity;
            int i2 = scannedEntity2.position + 1;
            scannedEntity2.position = i2;
            if (i2 == this.fCurrentEntity.count) {
                this.fCurrentEntity.ch[0] = ch;
                offset = 0;
                if (load(1, false)) {
                    this.fCurrentEntity.startPosition--;
                    this.fCurrentEntity.position--;
                    return false;
                }
            }
            char ch2 = this.fCurrentEntity.ch[this.fCurrentEntity.position];
            if (!XMLChar.isLowSurrogate(ch2) || !XML11Char.isXML11NCNameStart(XMLChar.supplemental(ch, ch2))) {
                this.fCurrentEntity.position--;
                return false;
            }
            XMLEntityManager.ScannedEntity scannedEntity3 = this.fCurrentEntity;
            int i3 = scannedEntity3.position + 1;
            scannedEntity3.position = i3;
            if (i3 == this.fCurrentEntity.count) {
                this.fCurrentEntity.ch[0] = ch;
                this.fCurrentEntity.ch[1] = ch2;
                offset = 0;
                if (load(2, false)) {
                    this.fCurrentEntity.columnNumber += 2;
                    String name2 = this.fSymbolTable.addSymbol(this.fCurrentEntity.ch, 0, 2);
                    qname.setValues(null, name2, name2, null);
                    return true;
                }
            }
        } else {
            return false;
        }
        int index = -1;
        boolean sawIncompleteSurrogatePair = false;
        while (true) {
            char ch3 = this.fCurrentEntity.ch[this.fCurrentEntity.position];
            if (XML11Char.isXML11Name(ch3)) {
                if (ch3 == ':') {
                    if (index != -1) {
                        break;
                    }
                    index = this.fCurrentEntity.position;
                }
                XMLEntityManager.ScannedEntity scannedEntity4 = this.fCurrentEntity;
                int i4 = scannedEntity4.position + 1;
                scannedEntity4.position = i4;
                if (i4 != this.fCurrentEntity.count) {
                    continue;
                } else {
                    int length = this.fCurrentEntity.position - offset;
                    if (length == this.fCurrentEntity.ch.length) {
                        char[] tmp = new char[this.fCurrentEntity.ch.length << 1];
                        System.arraycopy(this.fCurrentEntity.ch, offset, tmp, 0, length);
                        this.fCurrentEntity.ch = tmp;
                    } else {
                        System.arraycopy(this.fCurrentEntity.ch, offset, this.fCurrentEntity.ch, 0, length);
                    }
                    if (index != -1) {
                        index -= offset;
                    }
                    offset = 0;
                    if (load(length, false)) {
                        break;
                    }
                }
            } else {
                if (!XML11Char.isXML11NameHighSurrogate(ch3)) {
                    break;
                }
                XMLEntityManager.ScannedEntity scannedEntity5 = this.fCurrentEntity;
                int i5 = scannedEntity5.position + 1;
                scannedEntity5.position = i5;
                if (i5 == this.fCurrentEntity.count) {
                    int length2 = this.fCurrentEntity.position - offset;
                    if (length2 == this.fCurrentEntity.ch.length) {
                        char[] tmp2 = new char[this.fCurrentEntity.ch.length << 1];
                        System.arraycopy(this.fCurrentEntity.ch, offset, tmp2, 0, length2);
                        this.fCurrentEntity.ch = tmp2;
                    } else {
                        System.arraycopy(this.fCurrentEntity.ch, offset, this.fCurrentEntity.ch, 0, length2);
                    }
                    if (index != -1) {
                        index -= offset;
                    }
                    offset = 0;
                    if (load(length2, false)) {
                        sawIncompleteSurrogatePair = true;
                        this.fCurrentEntity.startPosition--;
                        this.fCurrentEntity.position--;
                        break;
                    }
                }
                char ch4 = this.fCurrentEntity.ch[this.fCurrentEntity.position];
                if (!XMLChar.isLowSurrogate(ch4) || !XML11Char.isXML11Name(XMLChar.supplemental(ch3, ch4))) {
                    sawIncompleteSurrogatePair = true;
                    this.fCurrentEntity.position--;
                    break;
                }
                XMLEntityManager.ScannedEntity scannedEntity6 = this.fCurrentEntity;
                int i6 = scannedEntity6.position + 1;
                scannedEntity6.position = i6;
                if (i6 != this.fCurrentEntity.count) {
                    continue;
                } else {
                    int length3 = this.fCurrentEntity.position - offset;
                    if (length3 == this.fCurrentEntity.ch.length) {
                        char[] tmp3 = new char[this.fCurrentEntity.ch.length << 1];
                        System.arraycopy(this.fCurrentEntity.ch, offset, tmp3, 0, length3);
                        this.fCurrentEntity.ch = tmp3;
                    } else {
                        System.arraycopy(this.fCurrentEntity.ch, offset, this.fCurrentEntity.ch, 0, length3);
                    }
                    if (index != -1) {
                        index -= offset;
                    }
                    offset = 0;
                    if (load(length3, false)) {
                        break;
                    }
                }
            }
        }
        int length4 = this.fCurrentEntity.position - offset;
        this.fCurrentEntity.columnNumber += length4;
        if (length4 > 0) {
            String prefix = null;
            String rawname = this.fSymbolTable.addSymbol(this.fCurrentEntity.ch, offset, length4);
            if (index != -1) {
                int prefixLength = index - offset;
                prefix = this.fSymbolTable.addSymbol(this.fCurrentEntity.ch, offset, prefixLength);
                int len = (length4 - prefixLength) - 1;
                int startLocal = index + 1;
                if (!XML11Char.isXML11NCNameStart(this.fCurrentEntity.ch[startLocal]) && (!XML11Char.isXML11NameHighSurrogate(this.fCurrentEntity.ch[startLocal]) || sawIncompleteSurrogatePair)) {
                    this.fErrorReporter.reportError("http://www.w3.org/TR/1998/REC-xml-19980210", "IllegalQName", null, (short) 2);
                }
                localpart = this.fSymbolTable.addSymbol(this.fCurrentEntity.ch, index + 1, len);
            } else {
                localpart = rawname;
            }
            qname.setValues(prefix, localpart, rawname, null);
            return true;
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:36:0x00ee A[PHI: r6 r7
      0x00ee: PHI (r6v3 int) = (r6v2 int), (r6v2 int), (r6v5 int), (r6v6 int) binds: [B:48:0x0123, B:50:0x0143, B:35:0x00e4, B:39:0x00fb] A[DONT_GENERATE, DONT_INLINE]
      0x00ee: PHI (r7v3 int) = (r7v1 int), (r7v2 int), (r7v6 int), (r7v5 int) binds: [B:48:0x0123, B:50:0x0143, B:35:0x00e4, B:39:0x00fb] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5, types: [char] */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r8v70 */
    @Override // mf.org.apache.xerces.impl.XMLEntityScanner
    public int scanContent(XMLString xMLString) throws IOException {
        char c;
        if (this.fCurrentEntity.position == this.fCurrentEntity.count) {
            load(0, true);
        } else if (this.fCurrentEntity.position == this.fCurrentEntity.count - 1) {
            this.fCurrentEntity.ch[0] = this.fCurrentEntity.ch[this.fCurrentEntity.count - 1];
            load(1, false);
            this.fCurrentEntity.position = 0;
            this.fCurrentEntity.startPosition = 0;
        }
        int i = this.fCurrentEntity.position;
        char c2 = this.fCurrentEntity.ch[i];
        int i2 = 0;
        boolean zIsExternal = this.fCurrentEntity.isExternal();
        if (c2 == '\n' || ((c2 == '\r' || c2 == 133 || c2 == 8232) && zIsExternal)) {
            do {
                char[] cArr = this.fCurrentEntity.ch;
                XMLEntityManager.ScannedEntity scannedEntity = this.fCurrentEntity;
                int i3 = scannedEntity.position;
                scannedEntity.position = i3 + 1;
                char c3 = cArr[i3];
                if (c3 == '\r' && zIsExternal) {
                    i2++;
                    this.fCurrentEntity.lineNumber++;
                    this.fCurrentEntity.columnNumber = 1;
                    if (this.fCurrentEntity.position == this.fCurrentEntity.count) {
                        i = 0;
                        this.fCurrentEntity.baseCharOffset += this.fCurrentEntity.position - this.fCurrentEntity.startPosition;
                        this.fCurrentEntity.position = i2;
                        this.fCurrentEntity.startPosition = i2;
                        if (!load(i2, false)) {
                            break;
                        }
                        break;
                    }
                    char c4 = this.fCurrentEntity.ch[this.fCurrentEntity.position];
                    if (c4 == '\n' || c4 == 133) {
                        this.fCurrentEntity.position++;
                        i++;
                    } else {
                        i2++;
                    }
                } else {
                    if (c3 != '\n' && ((c3 != 133 && c3 != 8232) || !zIsExternal)) {
                        this.fCurrentEntity.position--;
                        break;
                    }
                    i2++;
                    this.fCurrentEntity.lineNumber++;
                    this.fCurrentEntity.columnNumber = 1;
                    if (this.fCurrentEntity.position == this.fCurrentEntity.count) {
                        i = 0;
                        this.fCurrentEntity.baseCharOffset += this.fCurrentEntity.position - this.fCurrentEntity.startPosition;
                        this.fCurrentEntity.position = i2;
                        this.fCurrentEntity.startPosition = i2;
                        if (load(i2, false)) {
                            break;
                        }
                    }
                }
            } while (this.fCurrentEntity.position < this.fCurrentEntity.count - 1);
            for (int i4 = i; i4 < this.fCurrentEntity.position; i4++) {
                this.fCurrentEntity.ch[i4] = '\n';
            }
            int i5 = this.fCurrentEntity.position - i;
            if (this.fCurrentEntity.position == this.fCurrentEntity.count - 1) {
                xMLString.setValues(this.fCurrentEntity.ch, i, i5);
                return -1;
            }
        }
        if (zIsExternal) {
            while (this.fCurrentEntity.position < this.fCurrentEntity.count) {
                char[] cArr2 = this.fCurrentEntity.ch;
                XMLEntityManager.ScannedEntity scannedEntity2 = this.fCurrentEntity;
                int i6 = scannedEntity2.position;
                scannedEntity2.position = i6 + 1;
                char c5 = cArr2[i6];
                if (!XML11Char.isXML11Content(c5) || c5 == 133 || c5 == 8232) {
                    this.fCurrentEntity.position--;
                    break;
                }
            }
        } else {
            while (this.fCurrentEntity.position < this.fCurrentEntity.count) {
                char[] cArr3 = this.fCurrentEntity.ch;
                XMLEntityManager.ScannedEntity scannedEntity3 = this.fCurrentEntity;
                int i7 = scannedEntity3.position;
                scannedEntity3.position = i7 + 1;
                if (!XML11Char.isXML11InternalEntityContent(cArr3[i7])) {
                    this.fCurrentEntity.position--;
                    break;
                }
            }
        }
        int i8 = this.fCurrentEntity.position - i;
        this.fCurrentEntity.columnNumber += i8 - i2;
        xMLString.setValues(this.fCurrentEntity.ch, i, i8);
        if (this.fCurrentEntity.position != this.fCurrentEntity.count) {
            c = this.fCurrentEntity.ch[this.fCurrentEntity.position];
            if ((c == 13 || c == 133 || c == 8232) && zIsExternal) {
                c = 10;
            }
        } else {
            c = -1;
        }
        return c == true ? 1 : 0;
    }

    /* JADX WARN: Code duplicated, block: B:36:0x00ee A[PHI: r6 r7
      0x00ee: PHI (r6v3 int) = (r6v2 int), (r6v2 int), (r6v5 int), (r6v6 int) binds: [B:48:0x0123, B:50:0x0143, B:35:0x00e4, B:39:0x00fb] A[DONT_GENERATE, DONT_INLINE]
      0x00ee: PHI (r7v3 int) = (r7v1 int), (r7v2 int), (r7v6 int), (r7v5 int) binds: [B:48:0x0123, B:50:0x0143, B:35:0x00e4, B:39:0x00fb] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // mf.org.apache.xerces.impl.XMLEntityScanner
    public int scanLiteral(int i, XMLString xMLString) throws IOException {
        byte b;
        if (this.fCurrentEntity.position == this.fCurrentEntity.count) {
            load(0, true);
        } else if (this.fCurrentEntity.position == this.fCurrentEntity.count - 1) {
            this.fCurrentEntity.ch[0] = this.fCurrentEntity.ch[this.fCurrentEntity.count - 1];
            load(1, false);
            this.fCurrentEntity.startPosition = 0;
            this.fCurrentEntity.position = 0;
        }
        int i2 = this.fCurrentEntity.position;
        char c = this.fCurrentEntity.ch[i2];
        int i3 = 0;
        boolean zIsExternal = this.fCurrentEntity.isExternal();
        if (c == '\n' || ((c == '\r' || c == 133 || c == 8232) && zIsExternal)) {
            do {
                char[] cArr = this.fCurrentEntity.ch;
                XMLEntityManager.ScannedEntity scannedEntity = this.fCurrentEntity;
                int i4 = scannedEntity.position;
                scannedEntity.position = i4 + 1;
                char c2 = cArr[i4];
                if (c2 == '\r' && zIsExternal) {
                    i3++;
                    this.fCurrentEntity.lineNumber++;
                    this.fCurrentEntity.columnNumber = 1;
                    if (this.fCurrentEntity.position == this.fCurrentEntity.count) {
                        i2 = 0;
                        this.fCurrentEntity.baseCharOffset += this.fCurrentEntity.position - this.fCurrentEntity.startPosition;
                        this.fCurrentEntity.position = i3;
                        this.fCurrentEntity.startPosition = i3;
                        if (!load(i3, false)) {
                            break;
                        }
                        break;
                    }
                    char c3 = this.fCurrentEntity.ch[this.fCurrentEntity.position];
                    if (c3 == '\n' || c3 == 133) {
                        this.fCurrentEntity.position++;
                        i2++;
                    } else {
                        i3++;
                    }
                } else {
                    if (c2 != '\n' && ((c2 != 133 && c2 != 8232) || !zIsExternal)) {
                        this.fCurrentEntity.position--;
                        break;
                    }
                    i3++;
                    this.fCurrentEntity.lineNumber++;
                    this.fCurrentEntity.columnNumber = 1;
                    if (this.fCurrentEntity.position == this.fCurrentEntity.count) {
                        i2 = 0;
                        this.fCurrentEntity.baseCharOffset += this.fCurrentEntity.position - this.fCurrentEntity.startPosition;
                        this.fCurrentEntity.position = i3;
                        this.fCurrentEntity.startPosition = i3;
                        if (load(i3, false)) {
                            break;
                        }
                    }
                }
            } while (this.fCurrentEntity.position < this.fCurrentEntity.count - 1);
            for (int i5 = i2; i5 < this.fCurrentEntity.position; i5++) {
                this.fCurrentEntity.ch[i5] = '\n';
            }
            int i6 = this.fCurrentEntity.position - i2;
            if (this.fCurrentEntity.position == this.fCurrentEntity.count - 1) {
                xMLString.setValues(this.fCurrentEntity.ch, i2, i6);
                return -1;
            }
        }
        if (zIsExternal) {
            while (this.fCurrentEntity.position < this.fCurrentEntity.count) {
                char[] cArr2 = this.fCurrentEntity.ch;
                XMLEntityManager.ScannedEntity scannedEntity2 = this.fCurrentEntity;
                int i7 = scannedEntity2.position;
                scannedEntity2.position = i7 + 1;
                char c4 = cArr2[i7];
                if (c4 == i || c4 == '%' || !XML11Char.isXML11Content(c4) || c4 == 133 || c4 == 8232) {
                    this.fCurrentEntity.position--;
                    break;
                }
            }
        } else {
            while (this.fCurrentEntity.position < this.fCurrentEntity.count) {
                char[] cArr3 = this.fCurrentEntity.ch;
                XMLEntityManager.ScannedEntity scannedEntity3 = this.fCurrentEntity;
                int i8 = scannedEntity3.position;
                scannedEntity3.position = i8 + 1;
                char c5 = cArr3[i8];
                if ((c5 == i && !this.fCurrentEntity.literal) || c5 == '%' || !XML11Char.isXML11InternalEntityContent(c5)) {
                    this.fCurrentEntity.position--;
                    break;
                }
            }
        }
        int i9 = this.fCurrentEntity.position - i2;
        this.fCurrentEntity.columnNumber += i9 - i3;
        xMLString.setValues(this.fCurrentEntity.ch, i2, i9);
        if (this.fCurrentEntity.position != this.fCurrentEntity.count) {
            char c6 = this.fCurrentEntity.ch[this.fCurrentEntity.position];
            b = c6;
            if (c6 == i) {
                b = c6;
                if (this.fCurrentEntity.literal) {
                    b = -1;
                }
            }
        } else {
            b = -1;
        }
        return b == true ? 1 : 0;
    }

    /* JADX WARN: Code duplicated, block: B:42:0x01eb A[PHI: r11 r12
      0x01eb: PHI (r11v3 'newlines' int) = (r11v2 'newlines' int), (r11v2 'newlines' int), (r11v5 'newlines' int), (r11v6 'newlines' int) binds: [B:54:0x022c, B:56:0x0265, B:41:0x01df, B:45:0x01fc] A[DONT_GENERATE, DONT_INLINE]
      0x01eb: PHI (r12v3 'offset' int) = (r12v1 'offset' int), (r12v2 'offset' int), (r12v6 'offset' int), (r12v5 'offset' int) binds: [B:54:0x022c, B:56:0x0265, B:41:0x01df, B:45:0x01fc] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // mf.org.apache.xerces.impl.XMLEntityScanner
    public boolean scanData(String delimiter, XMLStringBuffer buffer) throws IOException {
        boolean done = false;
        int delimLen = delimiter.length();
        char charAt0 = delimiter.charAt(0);
        boolean external = this.fCurrentEntity.isExternal();
        do {
            if (this.fCurrentEntity.position == this.fCurrentEntity.count) {
                load(0, true);
            }
            boolean bNextEntity = false;
            while (this.fCurrentEntity.position >= this.fCurrentEntity.count - delimLen && !bNextEntity) {
                System.arraycopy(this.fCurrentEntity.ch, this.fCurrentEntity.position, this.fCurrentEntity.ch, 0, this.fCurrentEntity.count - this.fCurrentEntity.position);
                bNextEntity = load(this.fCurrentEntity.count - this.fCurrentEntity.position, false);
                this.fCurrentEntity.position = 0;
                this.fCurrentEntity.startPosition = 0;
            }
            if (this.fCurrentEntity.position >= this.fCurrentEntity.count - delimLen) {
                int length = this.fCurrentEntity.count - this.fCurrentEntity.position;
                buffer.append(this.fCurrentEntity.ch, this.fCurrentEntity.position, length);
                this.fCurrentEntity.columnNumber += this.fCurrentEntity.count;
                this.fCurrentEntity.baseCharOffset += this.fCurrentEntity.position - this.fCurrentEntity.startPosition;
                this.fCurrentEntity.position = this.fCurrentEntity.count;
                this.fCurrentEntity.startPosition = this.fCurrentEntity.count;
                load(0, true);
                return false;
            }
            int offset = this.fCurrentEntity.position;
            char c = this.fCurrentEntity.ch[offset];
            int newlines = 0;
            if (c == '\n' || ((c == '\r' || c == 133 || c == 8232) && external)) {
                do {
                    char[] cArr = this.fCurrentEntity.ch;
                    XMLEntityManager.ScannedEntity scannedEntity = this.fCurrentEntity;
                    int i = scannedEntity.position;
                    scannedEntity.position = i + 1;
                    char c2 = cArr[i];
                    if (c2 == '\r' && external) {
                        newlines++;
                        this.fCurrentEntity.lineNumber++;
                        this.fCurrentEntity.columnNumber = 1;
                        if (this.fCurrentEntity.position == this.fCurrentEntity.count) {
                            offset = 0;
                            this.fCurrentEntity.baseCharOffset += this.fCurrentEntity.position - this.fCurrentEntity.startPosition;
                            this.fCurrentEntity.position = newlines;
                            this.fCurrentEntity.startPosition = newlines;
                            if (!load(newlines, false)) {
                                break;
                            }
                            break;
                        }
                        char c3 = this.fCurrentEntity.ch[this.fCurrentEntity.position];
                        if (c3 == '\n' || c3 == 133) {
                            this.fCurrentEntity.position++;
                            offset++;
                        } else {
                            newlines++;
                        }
                    } else {
                        if (c2 != '\n' && ((c2 != 133 && c2 != 8232) || !external)) {
                            this.fCurrentEntity.position--;
                            break;
                        }
                        newlines++;
                        this.fCurrentEntity.lineNumber++;
                        this.fCurrentEntity.columnNumber = 1;
                        if (this.fCurrentEntity.position == this.fCurrentEntity.count) {
                            offset = 0;
                            this.fCurrentEntity.baseCharOffset += this.fCurrentEntity.position - this.fCurrentEntity.startPosition;
                            this.fCurrentEntity.position = newlines;
                            this.fCurrentEntity.startPosition = newlines;
                            this.fCurrentEntity.count = newlines;
                            if (load(newlines, false)) {
                                break;
                            }
                        }
                    }
                } while (this.fCurrentEntity.position < this.fCurrentEntity.count - 1);
                for (int i2 = offset; i2 < this.fCurrentEntity.position; i2++) {
                    this.fCurrentEntity.ch[i2] = '\n';
                }
                int length2 = this.fCurrentEntity.position - offset;
                if (this.fCurrentEntity.position == this.fCurrentEntity.count - 1) {
                    buffer.append(this.fCurrentEntity.ch, offset, length2);
                    return true;
                }
            }
            if (external) {
                while (this.fCurrentEntity.position < this.fCurrentEntity.count) {
                    char[] cArr2 = this.fCurrentEntity.ch;
                    XMLEntityManager.ScannedEntity scannedEntity2 = this.fCurrentEntity;
                    int i3 = scannedEntity2.position;
                    scannedEntity2.position = i3 + 1;
                    char c4 = cArr2[i3];
                    if (c4 == charAt0) {
                        int delimOffset = this.fCurrentEntity.position - 1;
                        for (int i4 = 1; i4 < delimLen; i4++) {
                            if (this.fCurrentEntity.position == this.fCurrentEntity.count) {
                                this.fCurrentEntity.position -= i4;
                                break;
                            }
                            char[] cArr3 = this.fCurrentEntity.ch;
                            XMLEntityManager.ScannedEntity scannedEntity3 = this.fCurrentEntity;
                            int i5 = scannedEntity3.position;
                            scannedEntity3.position = i5 + 1;
                            if (delimiter.charAt(i4) != cArr3[i5]) {
                                this.fCurrentEntity.position--;
                                break;
                            }
                        }
                        if (this.fCurrentEntity.position == delimOffset + delimLen) {
                            done = true;
                            break;
                        }
                    } else {
                        if (c4 == '\n' || c4 == '\r' || c4 == 133 || c4 == 8232) {
                            this.fCurrentEntity.position--;
                            break;
                        }
                        if (!XML11Char.isXML11ValidLiteral(c4)) {
                            this.fCurrentEntity.position--;
                            int length3 = this.fCurrentEntity.position - offset;
                            this.fCurrentEntity.columnNumber += length3 - newlines;
                            buffer.append(this.fCurrentEntity.ch, offset, length3);
                            return true;
                        }
                    }
                }
            } else {
                while (this.fCurrentEntity.position < this.fCurrentEntity.count) {
                    char[] cArr4 = this.fCurrentEntity.ch;
                    XMLEntityManager.ScannedEntity scannedEntity4 = this.fCurrentEntity;
                    int i6 = scannedEntity4.position;
                    scannedEntity4.position = i6 + 1;
                    char c5 = cArr4[i6];
                    if (c5 == charAt0) {
                        int delimOffset2 = this.fCurrentEntity.position - 1;
                        for (int i7 = 1; i7 < delimLen; i7++) {
                            if (this.fCurrentEntity.position == this.fCurrentEntity.count) {
                                this.fCurrentEntity.position -= i7;
                                break;
                            }
                            char[] cArr5 = this.fCurrentEntity.ch;
                            XMLEntityManager.ScannedEntity scannedEntity5 = this.fCurrentEntity;
                            int i8 = scannedEntity5.position;
                            scannedEntity5.position = i8 + 1;
                            if (delimiter.charAt(i7) != cArr5[i8]) {
                                this.fCurrentEntity.position--;
                                break;
                            }
                        }
                        if (this.fCurrentEntity.position == delimOffset2 + delimLen) {
                            done = true;
                            break;
                        }
                    } else {
                        if (c5 == '\n') {
                            this.fCurrentEntity.position--;
                            break;
                        }
                        if (!XML11Char.isXML11Valid(c5)) {
                            this.fCurrentEntity.position--;
                            int length4 = this.fCurrentEntity.position - offset;
                            this.fCurrentEntity.columnNumber += length4 - newlines;
                            buffer.append(this.fCurrentEntity.ch, offset, length4);
                            return true;
                        }
                    }
                }
            }
            int length5 = this.fCurrentEntity.position - offset;
            this.fCurrentEntity.columnNumber += length5 - newlines;
            if (done) {
                length5 -= delimLen;
            }
            buffer.append(this.fCurrentEntity.ch, offset, length5);
        } while (!done);
        return !done;
    }

    @Override // mf.org.apache.xerces.impl.XMLEntityScanner
    public boolean skipChar(int c) throws IOException {
        if (this.fCurrentEntity.position == this.fCurrentEntity.count) {
            load(0, true);
        }
        char c2 = this.fCurrentEntity.ch[this.fCurrentEntity.position];
        if (c2 == c) {
            this.fCurrentEntity.position++;
            if (c == 10) {
                this.fCurrentEntity.lineNumber++;
                this.fCurrentEntity.columnNumber = 1;
                return true;
            }
            this.fCurrentEntity.columnNumber++;
            return true;
        }
        if (c == 10 && ((c2 == 8232 || c2 == 133) && this.fCurrentEntity.isExternal())) {
            this.fCurrentEntity.position++;
            this.fCurrentEntity.lineNumber++;
            this.fCurrentEntity.columnNumber = 1;
            return true;
        }
        if (c != 10 || c2 != '\r' || !this.fCurrentEntity.isExternal()) {
            return false;
        }
        if (this.fCurrentEntity.position == this.fCurrentEntity.count) {
            this.fCurrentEntity.ch[0] = c2;
            load(1, false);
        }
        char[] cArr = this.fCurrentEntity.ch;
        XMLEntityManager.ScannedEntity scannedEntity = this.fCurrentEntity;
        int i = scannedEntity.position + 1;
        scannedEntity.position = i;
        char c3 = cArr[i];
        if (c3 == '\n' || c3 == 133) {
            this.fCurrentEntity.position++;
        }
        this.fCurrentEntity.lineNumber++;
        this.fCurrentEntity.columnNumber = 1;
        return true;
    }

    @Override // mf.org.apache.xerces.impl.XMLEntityScanner
    public boolean skipSpaces() throws IOException {
        if (this.fCurrentEntity.position == this.fCurrentEntity.count) {
            load(0, true);
        }
        char c = this.fCurrentEntity.ch[this.fCurrentEntity.position];
        if (this.fCurrentEntity.isExternal()) {
            if (XML11Char.isXML11Space(c)) {
                do {
                    boolean entityChanged = false;
                    if (c == '\n' || c == '\r' || c == 133 || c == 8232) {
                        this.fCurrentEntity.lineNumber++;
                        this.fCurrentEntity.columnNumber = 1;
                        if (this.fCurrentEntity.position == this.fCurrentEntity.count - 1) {
                            this.fCurrentEntity.ch[0] = c;
                            entityChanged = load(1, true);
                            if (!entityChanged) {
                                this.fCurrentEntity.startPosition = 0;
                                this.fCurrentEntity.position = 0;
                            }
                        }
                        if (c == '\r') {
                            char[] cArr = this.fCurrentEntity.ch;
                            XMLEntityManager.ScannedEntity scannedEntity = this.fCurrentEntity;
                            int i = scannedEntity.position + 1;
                            scannedEntity.position = i;
                            char c2 = cArr[i];
                            if (c2 != '\n' && c2 != 133) {
                                this.fCurrentEntity.position--;
                            }
                        }
                    } else {
                        this.fCurrentEntity.columnNumber++;
                    }
                    if (!entityChanged) {
                        this.fCurrentEntity.position++;
                    }
                    if (this.fCurrentEntity.position == this.fCurrentEntity.count) {
                        load(0, true);
                    }
                    c = this.fCurrentEntity.ch[this.fCurrentEntity.position];
                } while (XML11Char.isXML11Space(c));
                return true;
            }
        } else if (XMLChar.isSpace(c)) {
            do {
                boolean entityChanged2 = false;
                if (c == '\n') {
                    this.fCurrentEntity.lineNumber++;
                    this.fCurrentEntity.columnNumber = 1;
                    if (this.fCurrentEntity.position == this.fCurrentEntity.count - 1) {
                        this.fCurrentEntity.ch[0] = c;
                        entityChanged2 = load(1, true);
                        if (!entityChanged2) {
                            this.fCurrentEntity.startPosition = 0;
                            this.fCurrentEntity.position = 0;
                        }
                    }
                } else {
                    this.fCurrentEntity.columnNumber++;
                }
                if (!entityChanged2) {
                    this.fCurrentEntity.position++;
                }
                if (this.fCurrentEntity.position == this.fCurrentEntity.count) {
                    load(0, true);
                }
                c = this.fCurrentEntity.ch[this.fCurrentEntity.position];
            } while (XMLChar.isSpace(c));
            return true;
        }
        return false;
    }

    @Override // mf.org.apache.xerces.impl.XMLEntityScanner
    public boolean skipString(String s) throws IOException {
        if (this.fCurrentEntity.position == this.fCurrentEntity.count) {
            load(0, true);
        }
        int length = s.length();
        for (int i = 0; i < length; i++) {
            char[] cArr = this.fCurrentEntity.ch;
            XMLEntityManager.ScannedEntity scannedEntity = this.fCurrentEntity;
            int i2 = scannedEntity.position;
            scannedEntity.position = i2 + 1;
            char c = cArr[i2];
            if (c != s.charAt(i)) {
                this.fCurrentEntity.position -= i + 1;
                return false;
            }
            if (i < length - 1 && this.fCurrentEntity.position == this.fCurrentEntity.count) {
                System.arraycopy(this.fCurrentEntity.ch, (this.fCurrentEntity.count - i) - 1, this.fCurrentEntity.ch, 0, i + 1);
                if (load(i + 1, false)) {
                    this.fCurrentEntity.startPosition -= i + 1;
                    this.fCurrentEntity.position -= i + 1;
                    return false;
                }
            }
        }
        this.fCurrentEntity.columnNumber += length;
        return true;
    }
}
