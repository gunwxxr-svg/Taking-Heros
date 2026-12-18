package com.google.obf;

import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.io.Reader;

/* JADX INFO: compiled from: IMASDK */
/* JADX INFO: loaded from: classes3.dex */
public class ge implements Closeable {
    private static final char[] b = ")]}'\n".toCharArray();
    private final Reader c;
    private long j;
    private int k;
    private String l;
    private int n;
    private String[] o;
    private int[] p;
    private boolean d = false;
    private final char[] e = new char[1024];
    private int f = 0;
    private int g = 0;
    private int h = 0;
    private int i = 0;
    int a = 0;
    private int[] m = new int[32];

    public ge(Reader reader) {
        this.n = 0;
        int[] iArr = this.m;
        int i = this.n;
        this.n = i + 1;
        iArr[i] = 6;
        this.o = new String[32];
        this.p = new int[32];
        if (reader == null) {
            throw new NullPointerException("in == null");
        }
        this.c = reader;
    }

    public final void a(boolean z) {
        this.d = z;
    }

    public final boolean q() {
        return this.d;
    }

    public void a() throws IOException {
        int iR = this.a;
        if (iR == 0) {
            iR = r();
        }
        if (iR == 3) {
            a(1);
            this.p[this.n - 1] = 0;
            this.a = 0;
            return;
        }
        throw new IllegalStateException("Expected BEGIN_ARRAY but was " + f() + x());
    }

    public void b() throws IOException {
        int iR = this.a;
        if (iR == 0) {
            iR = r();
        }
        if (iR == 4) {
            this.n--;
            int[] iArr = this.p;
            int i = this.n - 1;
            iArr[i] = iArr[i] + 1;
            this.a = 0;
            return;
        }
        throw new IllegalStateException("Expected END_ARRAY but was " + f() + x());
    }

    public void c() throws IOException {
        int iR = this.a;
        if (iR == 0) {
            iR = r();
        }
        if (iR == 1) {
            a(3);
            this.a = 0;
            return;
        }
        throw new IllegalStateException("Expected BEGIN_OBJECT but was " + f() + x());
    }

    public void d() throws IOException {
        int iR = this.a;
        if (iR == 0) {
            iR = r();
        }
        if (iR == 2) {
            this.n--;
            this.o[this.n] = null;
            int[] iArr = this.p;
            int i = this.n - 1;
            iArr[i] = iArr[i] + 1;
            this.a = 0;
            return;
        }
        throw new IllegalStateException("Expected END_OBJECT but was " + f() + x());
    }

    public boolean e() throws IOException {
        int iR = this.a;
        if (iR == 0) {
            iR = r();
        }
        return (iR == 2 || iR == 4) ? false : true;
    }

    public gf f() throws IOException {
        int iR = this.a;
        if (iR == 0) {
            iR = r();
        }
        switch (iR) {
            case 1:
                return gf.BEGIN_OBJECT;
            case 2:
                return gf.END_OBJECT;
            case 3:
                return gf.BEGIN_ARRAY;
            case 4:
                return gf.END_ARRAY;
            case 5:
            case 6:
                return gf.BOOLEAN;
            case 7:
                return gf.NULL;
            case 8:
            case 9:
            case 10:
            case 11:
                return gf.STRING;
            case 12:
            case 13:
            case 14:
                return gf.NAME;
            case 15:
            case 16:
                return gf.NUMBER;
            case 17:
                return gf.END_DOCUMENT;
            default:
                throw new AssertionError();
        }
    }

    int r() throws IOException {
        int i = this.m[this.n - 1];
        if (i == 1) {
            this.m[this.n - 1] = 2;
        } else if (i == 2) {
            switch (b(true)) {
                case 44:
                    break;
                case 59:
                    v();
                    break;
                case 93:
                    this.a = 4;
                    return 4;
                default:
                    throw b("Unterminated array");
            }
        } else {
            if (i == 3 || i == 5) {
                this.m[this.n - 1] = 4;
                if (i == 5) {
                    switch (b(true)) {
                        case 44:
                            break;
                        case 59:
                            v();
                            break;
                        case 125:
                            this.a = 2;
                            return 2;
                        default:
                            throw b("Unterminated object");
                    }
                }
                int iB = b(true);
                switch (iB) {
                    case 34:
                        this.a = 13;
                        return 13;
                    case 39:
                        v();
                        this.a = 12;
                        return 12;
                    case 125:
                        if (i != 5) {
                            this.a = 2;
                            return 2;
                        }
                        throw b("Expected name");
                    default:
                        v();
                        this.f--;
                        if (a((char) iB)) {
                            this.a = 14;
                            return 14;
                        }
                        throw b("Expected name");
                }
            }
            if (i == 4) {
                this.m[this.n - 1] = 5;
                switch (b(true)) {
                    case 58:
                        break;
                    case 59:
                    case 60:
                    default:
                        throw b("Expected ':'");
                    case 61:
                        v();
                        if ((this.f < this.g || b(1)) && this.e[this.f] == '>') {
                            this.f++;
                        }
                        break;
                }
            } else if (i == 6) {
                if (this.d) {
                    z();
                }
                this.m[this.n - 1] = 7;
            } else if (i == 7) {
                if (b(false) == -1) {
                    this.a = 17;
                    return 17;
                }
                v();
                this.f--;
            } else if (i == 8) {
                throw new IllegalStateException("JsonReader is closed");
            }
        }
        switch (b(true)) {
            case 34:
                this.a = 9;
                return 9;
            case 39:
                v();
                this.a = 8;
                return 8;
            case 44:
            case 59:
                break;
            case 91:
                this.a = 3;
                return 3;
            case 93:
                if (i == 1) {
                    this.a = 4;
                    return 4;
                }
                break;
            case 123:
                this.a = 1;
                return 1;
            default:
                this.f--;
                int iO = o();
                if (iO == 0) {
                    int iS = s();
                    if (iS == 0) {
                        if (!a(this.e[this.f])) {
                            throw b("Expected value");
                        }
                        v();
                        this.a = 10;
                        return 10;
                    }
                    return iS;
                }
                return iO;
        }
        if (i == 1 || i == 2) {
            v();
            this.f--;
            this.a = 7;
            return 7;
        }
        throw b("Unexpected value");
    }

    private int o() throws IOException {
        String str;
        String str2;
        int i;
        char c = this.e[this.f];
        if (c == 't' || c == 'T') {
            str = "true";
            str2 = "TRUE";
            i = 5;
        } else if (c == 'f' || c == 'F') {
            str = "false";
            str2 = "FALSE";
            i = 6;
        } else {
            if (c != 'n' && c != 'N') {
                return 0;
            }
            str = "null";
            str2 = "NULL";
            i = 7;
        }
        int length = str.length();
        for (int i2 = 1; i2 < length; i2++) {
            if (this.f + i2 >= this.g && !b(i2 + 1)) {
                return 0;
            }
            char c2 = this.e[this.f + i2];
            if (c2 != str.charAt(i2) && c2 != str2.charAt(i2)) {
                return 0;
            }
        }
        if ((this.f + length < this.g || b(length + 1)) && a(this.e[this.f + length])) {
            return 0;
        }
        this.f += length;
        this.a = i;
        return i;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0044  */
    /* JADX WARN: Code duplicated, block: B:28:0x0052 A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:29:0x0054 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:30:0x0056  */
    /* JADX WARN: Code duplicated, block: B:32:0x005e  */
    /* JADX WARN: Code duplicated, block: B:34:0x0061  */
    /* JADX WARN: Code duplicated, block: B:36:0x0065  */
    /* JADX WARN: Code duplicated, block: B:38:0x0068  */
    /* JADX WARN: Code duplicated, block: B:40:0x006c  */
    /* JADX WARN: Code duplicated, block: B:46:0x0076  */
    /* JADX WARN: Code duplicated, block: B:48:0x0079  */
    /* JADX WARN: Code duplicated, block: B:90:0x0063 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:91:0x006a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:93:0x007b A[SYNTHETIC] */
    private int s() throws IOException {
        char c;
        char c2;
        char[] cArr = this.e;
        int i = this.f;
        int i2 = this.g;
        long j = 0;
        boolean z = false;
        boolean z2 = true;
        char c3 = 0;
        int i3 = 0;
        while (true) {
            if (i + i3 == i2) {
                if (i3 == cArr.length) {
                    return 0;
                }
                if (b(i3 + 1)) {
                    i = this.f;
                    i2 = this.g;
                    c = cArr[i + i3];
                    switch (c) {
                        case '+':
                            if (c3 == 5) {
                                c2 = 6;
                                continue;
                                continue;
                                i3++;
                                c3 = c2;
                            } else {
                                return 0;
                            }
                            break;
                        case '-':
                            if (c3 == 0) {
                                c2 = 1;
                                z = true;
                                continue;
                                continue;
                            } else if (c3 == 5) {
                                c2 = 6;
                            } else {
                                return 0;
                            }
                            i3++;
                            c3 = c2;
                            break;
                        case '.':
                            if (c3 == 2) {
                                c2 = 3;
                                continue;
                                continue;
                                i3++;
                                c3 = c2;
                            } else {
                                return 0;
                            }
                            break;
                        case 'E':
                        case 'e':
                            if (c3 != 2) {
                            }
                            c2 = 5;
                            continue;
                            continue;
                            i3++;
                            c3 = c2;
                            break;
                        default:
                            if (c >= '0') {
                            }
                            if (a(c)) {
                                return 0;
                            }
                            break;
                    }
                }
            } else {
                c = cArr[i + i3];
                switch (c) {
                    case '+':
                        if (c3 == 5) {
                            c2 = 6;
                            continue;
                            continue;
                            i3++;
                            c3 = c2;
                        } else {
                            return 0;
                        }
                        break;
                    case '-':
                        if (c3 == 0) {
                            c2 = 1;
                            z = true;
                            continue;
                            continue;
                        } else if (c3 == 5) {
                            c2 = 6;
                        } else {
                            return 0;
                        }
                        i3++;
                        c3 = c2;
                        break;
                    case '.':
                        if (c3 == 2) {
                            c2 = 3;
                            continue;
                            continue;
                            i3++;
                            c3 = c2;
                        } else {
                            return 0;
                        }
                        break;
                    case 'E':
                    case 'e':
                        if (c3 != 2 || c3 == 4) {
                            c2 = 5;
                            continue;
                            continue;
                            i3++;
                            c3 = c2;
                        } else {
                            return 0;
                        }
                        break;
                    default:
                        if (c >= '0' || c > '9') {
                            if (a(c)) {
                                return 0;
                            }
                        } else {
                            if (c3 == 1 || c3 == 0) {
                                j = -(c - '0');
                                c2 = 2;
                            } else if (c3 == 2) {
                                if (j == 0) {
                                    return 0;
                                }
                                long j2 = (10 * j) - ((long) (c - '0'));
                                z2 &= j > -922337203685477580L || (j == -922337203685477580L && j2 < j);
                                c2 = c3;
                                j = j2;
                            } else if (c3 == 3) {
                                c2 = 4;
                            } else {
                                c2 = (c3 == 5 || c3 == 6) ? (char) 7 : c3;
                            }
                            i3++;
                            c3 = c2;
                        }
                        break;
                }
            }
        }
        if (c3 == 2 && z2 && (j != Long.MIN_VALUE || z)) {
            if (!z) {
                j = -j;
            }
            this.j = j;
            this.f += i3;
            this.a = 15;
            return 15;
        }
        if (c3 == 2 || c3 == 4 || c3 == 7) {
            this.k = i3;
            this.a = 16;
            return 16;
        }
        return 0;
    }

    private boolean a(char c) throws IOException {
        switch (c) {
            case '#':
            case '/':
            case ';':
            case '=':
            case '\\':
                v();
            case '\t':
            case '\n':
            case '\f':
            case '\r':
            case ' ':
            case ',':
            case ':':
            case '[':
            case ']':
            case '{':
            case '}':
                return false;
            default:
                return true;
        }
    }

    public String g() throws IOException {
        String strB;
        int iR = this.a;
        if (iR == 0) {
            iR = r();
        }
        if (iR == 14) {
            strB = t();
        } else if (iR == 12) {
            strB = b('\'');
        } else if (iR == 13) {
            strB = b('\"');
        } else {
            throw new IllegalStateException("Expected a name but was " + f() + x());
        }
        this.a = 0;
        this.o[this.n - 1] = strB;
        return strB;
    }

    public String h() throws IOException {
        String str;
        int iR = this.a;
        if (iR == 0) {
            iR = r();
        }
        if (iR == 10) {
            str = t();
        } else if (iR == 8) {
            str = b('\'');
        } else if (iR == 9) {
            str = b('\"');
        } else if (iR == 11) {
            str = this.l;
            this.l = null;
        } else if (iR == 15) {
            str = Long.toString(this.j);
        } else if (iR == 16) {
            str = new String(this.e, this.f, this.k);
            this.f += this.k;
        } else {
            throw new IllegalStateException("Expected a string but was " + f() + x());
        }
        this.a = 0;
        int[] iArr = this.p;
        int i = this.n - 1;
        iArr[i] = iArr[i] + 1;
        return str;
    }

    public boolean i() throws IOException {
        int iR = this.a;
        if (iR == 0) {
            iR = r();
        }
        if (iR == 5) {
            this.a = 0;
            int[] iArr = this.p;
            int i = this.n - 1;
            iArr[i] = iArr[i] + 1;
            return true;
        }
        if (iR == 6) {
            this.a = 0;
            int[] iArr2 = this.p;
            int i2 = this.n - 1;
            iArr2[i2] = iArr2[i2] + 1;
            return false;
        }
        throw new IllegalStateException("Expected a boolean but was " + f() + x());
    }

    public void j() throws IOException {
        int iR = this.a;
        if (iR == 0) {
            iR = r();
        }
        if (iR == 7) {
            this.a = 0;
            int[] iArr = this.p;
            int i = this.n - 1;
            iArr[i] = iArr[i] + 1;
            return;
        }
        throw new IllegalStateException("Expected null but was " + f() + x());
    }

    public double k() throws IOException {
        int iR = this.a;
        if (iR == 0) {
            iR = r();
        }
        if (iR == 15) {
            this.a = 0;
            int[] iArr = this.p;
            int i = this.n - 1;
            iArr[i] = iArr[i] + 1;
            return this.j;
        }
        if (iR == 16) {
            this.l = new String(this.e, this.f, this.k);
            this.f += this.k;
        } else if (iR == 8 || iR == 9) {
            this.l = b(iR == 8 ? '\'' : '\"');
        } else if (iR == 10) {
            this.l = t();
        } else if (iR != 11) {
            throw new IllegalStateException("Expected a double but was " + f() + x());
        }
        this.a = 11;
        double d = Double.parseDouble(this.l);
        if (!this.d && (Double.isNaN(d) || Double.isInfinite(d))) {
            throw new gh("JSON forbids NaN and infinities: " + d + x());
        }
        this.l = null;
        this.a = 0;
        int[] iArr2 = this.p;
        int i2 = this.n - 1;
        iArr2[i2] = iArr2[i2] + 1;
        return d;
    }

    public long l() throws IOException {
        int iR = this.a;
        if (iR == 0) {
            iR = r();
        }
        if (iR == 15) {
            this.a = 0;
            int[] iArr = this.p;
            int i = this.n - 1;
            iArr[i] = iArr[i] + 1;
            return this.j;
        }
        if (iR == 16) {
            this.l = new String(this.e, this.f, this.k);
            this.f += this.k;
        } else if (iR == 8 || iR == 9 || iR == 10) {
            if (iR == 10) {
                this.l = t();
            } else {
                this.l = b(iR == 8 ? '\'' : '\"');
            }
            try {
                long j = Long.parseLong(this.l);
                this.a = 0;
                int[] iArr2 = this.p;
                int i2 = this.n - 1;
                iArr2[i2] = iArr2[i2] + 1;
                return j;
            } catch (NumberFormatException e) {
            }
        } else {
            throw new IllegalStateException("Expected a long but was " + f() + x());
        }
        this.a = 11;
        double d = Double.parseDouble(this.l);
        long j2 = (long) d;
        if (j2 != d) {
            throw new NumberFormatException("Expected a long but was " + this.l + x());
        }
        this.l = null;
        this.a = 0;
        int[] iArr3 = this.p;
        int i3 = this.n - 1;
        iArr3[i3] = iArr3[i3] + 1;
        return j2;
    }

    private String b(char c) throws IOException {
        int i;
        char[] cArr = this.e;
        StringBuilder sb = new StringBuilder();
        do {
            int i2 = this.f;
            int i3 = this.g;
            int i4 = i2;
            int i5 = i2;
            while (i5 < i3) {
                int i6 = i5 + 1;
                char c2 = cArr[i5];
                if (c2 == c) {
                    this.f = i6;
                    sb.append(cArr, i4, (i6 - i4) - 1);
                    return sb.toString();
                }
                if (c2 == '\\') {
                    this.f = i6;
                    sb.append(cArr, i4, (i6 - i4) - 1);
                    sb.append(y());
                    int i7 = this.f;
                    i = this.g;
                    i4 = i7;
                    i6 = i7;
                } else {
                    if (c2 == '\n') {
                        this.h++;
                        this.i = i6;
                    }
                    i = i3;
                }
                i3 = i;
                i5 = i6;
            }
            sb.append(cArr, i4, i5 - i4);
            this.f = i5;
        } while (b(1));
        throw b("Unterminated string");
    }

    private String t() throws IOException {
        String string;
        StringBuilder sb = null;
        int i = 0;
        while (true) {
            if (this.f + i < this.g) {
                switch (this.e[this.f + i]) {
                    case '\t':
                    case '\n':
                    case '\f':
                    case '\r':
                    case ' ':
                    case ',':
                    case ':':
                    case '[':
                    case ']':
                    case '{':
                    case '}':
                        break;
                    case '#':
                    case '/':
                    case ';':
                    case '=':
                    case '\\':
                        v();
                        break;
                    default:
                        i++;
                        continue;
                }
            } else if (i < this.e.length) {
                if (b(i + 1)) {
                }
            } else {
                if (sb == null) {
                    sb = new StringBuilder();
                }
                sb.append(this.e, this.f, i);
                this.f = i + this.f;
                if (b(1)) {
                    i = 0;
                } else {
                    i = 0;
                }
            }
        }
        if (sb == null) {
            string = new String(this.e, this.f, i);
        } else {
            sb.append(this.e, this.f, i);
            string = sb.toString();
        }
        this.f = i + this.f;
        return string;
    }

    private void c(char c) throws IOException {
        char[] cArr = this.e;
        do {
            int i = this.f;
            int i2 = this.g;
            int i3 = i;
            while (i3 < i2) {
                int i4 = i3 + 1;
                char c2 = cArr[i3];
                if (c2 == c) {
                    this.f = i4;
                    return;
                }
                if (c2 == '\\') {
                    this.f = i4;
                    y();
                    i4 = this.f;
                    i2 = this.g;
                } else if (c2 == '\n') {
                    this.h++;
                    this.i = i4;
                }
                i3 = i4;
            }
            this.f = i3;
        } while (b(1));
        throw b("Unterminated string");
    }

    private void u() throws IOException {
        do {
            int i = 0;
            while (this.f + i < this.g) {
                switch (this.e[this.f + i]) {
                    case '\t':
                    case '\n':
                    case '\f':
                    case '\r':
                    case ' ':
                    case ',':
                    case ':':
                    case '[':
                    case ']':
                    case '{':
                    case '}':
                        break;
                    case '#':
                    case '/':
                    case ';':
                    case '=':
                    case '\\':
                        v();
                        break;
                    default:
                        i++;
                        break;
                }
                this.f = i + this.f;
                return;
            }
            this.f = i + this.f;
        } while (b(1));
    }

    public int m() throws IOException {
        int iR = this.a;
        if (iR == 0) {
            iR = r();
        }
        if (iR == 15) {
            int i = (int) this.j;
            if (this.j != i) {
                throw new NumberFormatException("Expected an int but was " + this.j + x());
            }
            this.a = 0;
            int[] iArr = this.p;
            int i2 = this.n - 1;
            iArr[i2] = iArr[i2] + 1;
            return i;
        }
        if (iR == 16) {
            this.l = new String(this.e, this.f, this.k);
            this.f += this.k;
        } else if (iR == 8 || iR == 9 || iR == 10) {
            if (iR == 10) {
                this.l = t();
            } else {
                this.l = b(iR == 8 ? '\'' : '\"');
            }
            try {
                int i3 = Integer.parseInt(this.l);
                this.a = 0;
                int[] iArr2 = this.p;
                int i4 = this.n - 1;
                iArr2[i4] = iArr2[i4] + 1;
                return i3;
            } catch (NumberFormatException e) {
            }
        } else {
            throw new IllegalStateException("Expected an int but was " + f() + x());
        }
        this.a = 11;
        double d = Double.parseDouble(this.l);
        int i5 = (int) d;
        if (i5 != d) {
            throw new NumberFormatException("Expected an int but was " + this.l + x());
        }
        this.l = null;
        this.a = 0;
        int[] iArr3 = this.p;
        int i6 = this.n - 1;
        iArr3[i6] = iArr3[i6] + 1;
        return i5;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.a = 0;
        this.m[0] = 8;
        this.n = 1;
        this.c.close();
    }

    public void n() throws IOException {
        int i = 0;
        do {
            int iR = this.a;
            if (iR == 0) {
                iR = r();
            }
            if (iR == 3) {
                a(1);
                i++;
            } else if (iR == 1) {
                a(3);
                i++;
            } else if (iR == 4 || iR == 2) {
                this.n--;
                i--;
            } else if (iR == 14 || iR == 10) {
                u();
            } else if (iR == 8 || iR == 12) {
                c('\'');
            } else if (iR == 9 || iR == 13) {
                c('\"');
            } else if (iR == 16) {
                this.f += this.k;
            }
            this.a = 0;
        } while (i != 0);
        int[] iArr = this.p;
        int i2 = this.n - 1;
        iArr[i2] = iArr[i2] + 1;
        this.o[this.n - 1] = "null";
    }

    private void a(int i) {
        if (this.n == this.m.length) {
            int[] iArr = new int[this.n * 2];
            int[] iArr2 = new int[this.n * 2];
            String[] strArr = new String[this.n * 2];
            System.arraycopy(this.m, 0, iArr, 0, this.n);
            System.arraycopy(this.p, 0, iArr2, 0, this.n);
            System.arraycopy(this.o, 0, strArr, 0, this.n);
            this.m = iArr;
            this.p = iArr2;
            this.o = strArr;
        }
        int[] iArr3 = this.m;
        int i2 = this.n;
        this.n = i2 + 1;
        iArr3[i2] = i;
    }

    private boolean b(int i) throws IOException {
        char[] cArr = this.e;
        this.i -= this.f;
        if (this.g != this.f) {
            this.g -= this.f;
            System.arraycopy(cArr, this.f, cArr, 0, this.g);
        } else {
            this.g = 0;
        }
        this.f = 0;
        do {
            int i2 = this.c.read(cArr, this.g, cArr.length - this.g);
            if (i2 == -1) {
                return false;
            }
            this.g = i2 + this.g;
            if (this.h == 0 && this.i == 0 && this.g > 0 && cArr[0] == 65279) {
                this.f++;
                this.i++;
                i++;
            }
        } while (this.g < i);
        return true;
    }

    private int b(boolean z) throws IOException {
        char[] cArr = this.e;
        int i = this.f;
        int i2 = this.g;
        while (true) {
            if (i == i2) {
                this.f = i;
                if (b(1)) {
                    i = this.f;
                    i2 = this.g;
                } else {
                    if (z) {
                        throw new EOFException("End of input" + x());
                    }
                    return -1;
                }
            }
            int i3 = i + 1;
            char c = cArr[i];
            if (c == '\n') {
                this.h++;
                this.i = i3;
                i = i3;
            } else if (c == ' ' || c == '\r') {
                i = i3;
            } else if (c == '\t') {
                i = i3;
            } else if (c == '/') {
                this.f = i3;
                if (i3 == i2) {
                    this.f--;
                    boolean zB = b(2);
                    this.f++;
                    if (!zB) {
                        return c;
                    }
                }
                v();
                switch (cArr[this.f]) {
                    case '*':
                        this.f++;
                        if (!a("*/")) {
                            throw b("Unterminated comment");
                        }
                        i = this.f + 2;
                        i2 = this.g;
                        break;
                        break;
                    case '/':
                        this.f++;
                        w();
                        i = this.f;
                        i2 = this.g;
                        break;
                    default:
                        return c;
                }
            } else if (c == '#') {
                this.f = i3;
                v();
                w();
                i = this.f;
                i2 = this.g;
            } else {
                this.f = i3;
                return c;
            }
        }
    }

    private void v() throws IOException {
        if (!this.d) {
            throw b("Use JsonReader.setLenient(true) to accept malformed JSON");
        }
    }

    private void w() throws IOException {
        char c;
        do {
            if (this.f < this.g || b(1)) {
                char[] cArr = this.e;
                int i = this.f;
                this.f = i + 1;
                c = cArr[i];
                if (c == '\n') {
                    this.h++;
                    this.i = this.f;
                    return;
                }
            } else {
                return;
            }
        } while (c != '\r');
    }

    private boolean a(String str) throws IOException {
        while (true) {
            if (this.f + str.length() > this.g && !b(str.length())) {
                return false;
            }
            if (this.e[this.f] == '\n') {
                this.h++;
                this.i = this.f + 1;
            } else {
                for (int i = 0; i < str.length(); i++) {
                    if (this.e[this.f + i] == str.charAt(i)) {
                    }
                }
                return true;
            }
            this.f++;
        }
    }

    public String toString() {
        return getClass().getSimpleName() + x();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String x() {
        return " at line " + (this.h + 1) + " column " + ((this.f - this.i) + 1) + " path " + p();
    }

    public String p() {
        StringBuilder sbAppend = new StringBuilder().append('$');
        int i = this.n;
        for (int i2 = 0; i2 < i; i2++) {
            switch (this.m[i2]) {
                case 1:
                case 2:
                    sbAppend.append('[').append(this.p[i2]).append(']');
                    break;
                case 3:
                case 4:
                case 5:
                    sbAppend.append('.');
                    if (this.o[i2] != null) {
                        sbAppend.append(this.o[i2]);
                    }
                    break;
            }
        }
        return sbAppend.toString();
    }

    private char y() throws IOException {
        int i;
        if (this.f == this.g && !b(1)) {
            throw b("Unterminated escape sequence");
        }
        char[] cArr = this.e;
        int i2 = this.f;
        this.f = i2 + 1;
        char c = cArr[i2];
        switch (c) {
            case '\n':
                this.h++;
                this.i = this.f;
                return c;
            case '\"':
            case '\'':
            case '/':
            case '\\':
                return c;
            case 'b':
                return '\b';
            case 'f':
                return '\f';
            case 'n':
                return '\n';
            case 'r':
                return '\r';
            case 't':
                return '\t';
            case 'u':
                if (this.f + 4 > this.g && !b(4)) {
                    throw b("Unterminated escape sequence");
                }
                char c2 = 0;
                int i3 = this.f;
                int i4 = i3 + 4;
                while (i3 < i4) {
                    char c3 = this.e[i3];
                    char c4 = (char) (c2 << 4);
                    if (c3 >= '0' && c3 <= '9') {
                        i = c3 - '0';
                    } else if (c3 >= 'a' && c3 <= 'f') {
                        i = (c3 - 'a') + 10;
                    } else if (c3 >= 'A' && c3 <= 'F') {
                        i = (c3 - 'A') + 10;
                    } else {
                        throw new NumberFormatException("\\u" + new String(this.e, this.f, 4));
                    }
                    c2 = (char) (c4 + i);
                    i3++;
                }
                this.f += 4;
                return c2;
            default:
                throw b("Invalid escape sequence");
        }
    }

    private IOException b(String str) throws IOException {
        throw new gh(str + x());
    }

    private void z() throws IOException {
        b(true);
        this.f--;
        if (this.f + b.length <= this.g || b(b.length)) {
            for (int i = 0; i < b.length; i++) {
                if (this.e[this.f + i] != b[i]) {
                    return;
                }
            }
            this.f += b.length;
        }
    }

    static {
        fh.a = new fh() { // from class: com.google.obf.ge.1
            @Override // com.google.obf.fh
            public void a(ge geVar) throws IOException {
                if (geVar instanceof fs) {
                    ((fs) geVar).o();
                    return;
                }
                int iR = geVar.a;
                if (iR == 0) {
                    iR = geVar.r();
                }
                if (iR == 13) {
                    geVar.a = 9;
                } else if (iR == 12) {
                    geVar.a = 8;
                } else {
                    if (iR != 14) {
                        throw new IllegalStateException("Expected a name but was " + geVar.f() + geVar.x());
                    }
                    geVar.a = 10;
                }
            }
        };
    }
}
