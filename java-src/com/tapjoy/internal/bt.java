package com.tapjoy.internal;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.io.EOFException;
import java.io.IOException;
import java.io.Reader;
import java.io.StringReader;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class bt extends bs {
    public static final bs.a a = null;
    private final Reader c;
    private bx k;
    private String l;
    private String m;
    private int n;
    private int o;
    private boolean p;
    private final co b = new co();
    private boolean d = false;
    private final char[] e = new char[1024];
    private int f = 0;
    private int g = 0;
    private int h = 1;
    private int i = 1;
    private final List j = new ArrayList();

    static {
        Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/internal/bt;-><clinit>()V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.m)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.m, "Lcom/tapjoy/internal/bt;-><clinit>()V");
            safedk_bt_clinit_ab14d820b98a2a8a9f0e5a3723743cf0();
            startTimeStats.stopMeasure("Lcom/tapjoy/internal/bt;-><clinit>()V");
        }
    }

    static void safedk_bt_clinit_ab14d820b98a2a8a9f0e5a3723743cf0() {
        a = new bs.a() { // from class: com.tapjoy.internal.bt.1
            @Override // com.tapjoy.internal.bs.a
            public final bs a(Reader reader) {
                return new bt(reader);
            }

            @Override // com.tapjoy.internal.bs.a
            public final bs a(String str) {
                return new bt(new StringReader(str));
            }
        };
    }

    public bt(Reader reader) {
        a(bv.f);
        this.p = false;
        if (reader == null) {
            throw new NullPointerException("in == null");
        }
        this.c = reader;
    }

    @Override // com.tapjoy.internal.bu
    public final void f() throws IOException {
        a(bx.a);
    }

    @Override // com.tapjoy.internal.bu
    public final void g() throws IOException {
        a(bx.b);
    }

    @Override // com.tapjoy.internal.bu
    public final void h() throws IOException {
        a(bx.c);
    }

    @Override // com.tapjoy.internal.bu
    public final void i() throws IOException {
        a(bx.d);
    }

    private void a(bx bxVar) throws IOException {
        k();
        if (this.k != bxVar) {
            throw new IllegalStateException("Expected " + bxVar + " but was " + k());
        }
        t();
    }

    @Override // com.tapjoy.internal.bu
    public final boolean j() throws IOException {
        k();
        return (this.k == bx.d || this.k == bx.b) ? false : true;
    }

    @Override // com.tapjoy.internal.bu
    public final bx k() throws IOException {
        if (this.k != null) {
            return this.k;
        }
        switch (AnonymousClass2.a[((bv) this.j.get(this.j.size() - 1)).ordinal()]) {
            case 1:
                b(bv.g);
                bx bxVarV = v();
                if (!this.d && this.k != bx.a && this.k != bx.c) {
                    throw new IOException("Expected JSON document to start with '[' or '{' but was " + this.k);
                }
                return bxVarV;
            case 2:
                return a(true);
            case 3:
                return a(false);
            case 4:
                return b(true);
            case 5:
                switch (y()) {
                    case 58:
                        break;
                    case 59:
                    case 60:
                    default:
                        throw d("Expected ':'");
                    case 61:
                        z();
                        if ((this.f < this.g || a(1)) && this.e[this.f] == '>') {
                            this.f++;
                        }
                        break;
                }
                b(bv.e);
                return v();
            case 6:
                return b(false);
            case 7:
                try {
                    bx bxVarV2 = v();
                    if (!this.d) {
                        throw d("Expected EOF");
                    }
                    return bxVarV2;
                } catch (EOFException e) {
                    bx bxVar = bx.j;
                    this.k = bxVar;
                    return bxVar;
                }
            case 8:
                throw new IllegalStateException("JsonReader is closed");
            default:
                throw new AssertionError();
        }
    }

    /* JADX INFO: renamed from: com.tapjoy.internal.bt$2, reason: invalid class name */
    /* JADX INFO: loaded from: classes4.dex */
    static /* synthetic */ class AnonymousClass2 {
        static final /* synthetic */ int[] a = null;

        static {
            Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/internal/bt$2;-><clinit>()V");
            if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.m)) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure(com.safedk.android.utils.b.m, "Lcom/tapjoy/internal/bt$2;-><clinit>()V");
                safedk_bt$2_clinit_85bfffcf82810d17add5540ae8fdb129();
                startTimeStats.stopMeasure("Lcom/tapjoy/internal/bt$2;-><clinit>()V");
            }
        }

        static void safedk_bt$2_clinit_85bfffcf82810d17add5540ae8fdb129() {
            a = new int[bv.values().length];
            try {
                a[bv.f.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                a[bv.a.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                a[bv.b.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            try {
                a[bv.c.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
            }
            try {
                a[bv.d.ordinal()] = 5;
            } catch (NoSuchFieldError e5) {
            }
            try {
                a[bv.e.ordinal()] = 6;
            } catch (NoSuchFieldError e6) {
            }
            try {
                a[bv.g.ordinal()] = 7;
            } catch (NoSuchFieldError e7) {
            }
            try {
                a[bv.h.ordinal()] = 8;
            } catch (NoSuchFieldError e8) {
            }
        }
    }

    private bx t() throws IOException {
        k();
        bx bxVar = this.k;
        this.k = null;
        this.m = null;
        this.l = null;
        return bxVar;
    }

    @Override // com.tapjoy.internal.bu
    public final String l() throws IOException {
        k();
        if (this.k != bx.e) {
            throw new IllegalStateException("Expected a name but was " + k());
        }
        String str = this.l;
        t();
        return str;
    }

    @Override // com.tapjoy.internal.bu
    public final String m() throws IOException {
        k();
        if (this.k != bx.f && this.k != bx.g) {
            throw new IllegalStateException("Expected a string but was " + k());
        }
        String str = this.m;
        t();
        return str;
    }

    @Override // com.tapjoy.internal.bu
    public final boolean n() throws IOException {
        k();
        if (this.k != bx.h) {
            throw new IllegalStateException("Expected a boolean but was " + this.k);
        }
        boolean z = this.m == "true";
        t();
        return z;
    }

    @Override // com.tapjoy.internal.bu
    public final void o() throws IOException {
        k();
        if (this.k != bx.i) {
            throw new IllegalStateException("Expected null but was " + this.k);
        }
        t();
    }

    @Override // com.tapjoy.internal.bu
    public final double p() throws IOException {
        k();
        if (this.k != bx.f && this.k != bx.g) {
            throw new IllegalStateException("Expected a double but was " + this.k);
        }
        double d = Double.parseDouble(this.m);
        t();
        return d;
    }

    @Override // com.tapjoy.internal.bu
    public final long q() throws IOException {
        long j;
        k();
        if (this.k != bx.f && this.k != bx.g) {
            throw new IllegalStateException("Expected a long but was " + this.k);
        }
        try {
            j = Long.parseLong(this.m);
        } catch (NumberFormatException e) {
            double d = Double.parseDouble(this.m);
            j = (long) d;
            if (j != d) {
                throw new NumberFormatException(this.m);
            }
        }
        t();
        return j;
    }

    @Override // com.tapjoy.internal.bu
    public final int r() throws IOException {
        int i;
        k();
        if (this.k != bx.f && this.k != bx.g) {
            throw new IllegalStateException("Expected an int but was " + this.k);
        }
        try {
            i = Integer.parseInt(this.m);
        } catch (NumberFormatException e) {
            double d = Double.parseDouble(this.m);
            i = (int) d;
            if (i != d) {
                throw new NumberFormatException(this.m);
            }
        }
        t();
        return i;
    }

    @Override // com.tapjoy.internal.bu, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.m = null;
        this.k = null;
        this.j.clear();
        this.j.add(bv.h);
        this.c.close();
    }

    @Override // com.tapjoy.internal.bu
    public final void s() throws IOException {
        k();
        if (this.k == bx.b || this.k == bx.d) {
            throw new IllegalStateException("Expected a value but was " + this.k);
        }
        this.p = true;
        int i = 0;
        do {
            try {
                bx bxVarT = t();
                if (bxVarT == bx.a || bxVarT == bx.c) {
                    i++;
                } else if (bxVarT == bx.b || bxVarT == bx.d) {
                    i--;
                }
            } finally {
                this.p = false;
            }
        } while (i != 0);
    }

    private bv u() {
        return (bv) this.j.remove(this.j.size() - 1);
    }

    private void a(bv bvVar) {
        this.j.add(bvVar);
    }

    private void b(bv bvVar) {
        this.j.set(this.j.size() - 1, bvVar);
    }

    private bx a(boolean z) throws IOException {
        if (z) {
            b(bv.b);
        } else {
            switch (y()) {
                case 44:
                    break;
                case 59:
                    z();
                    break;
                case 93:
                    u();
                    bx bxVar = bx.b;
                    this.k = bxVar;
                    return bxVar;
                default:
                    throw d("Unterminated array");
            }
        }
        switch (y()) {
            case 44:
            case 59:
                break;
            case 93:
                if (z) {
                    u();
                    bx bxVar2 = bx.b;
                    this.k = bxVar2;
                    return bxVar2;
                }
                break;
            default:
                this.f--;
                return v();
        }
        z();
        this.f--;
        this.m = "null";
        bx bxVar3 = bx.i;
        this.k = bxVar3;
        return bxVar3;
    }

    private bx b(boolean z) throws IOException {
        if (z) {
            switch (y()) {
                case 125:
                    u();
                    bx bxVar = bx.d;
                    this.k = bxVar;
                    return bxVar;
                default:
                    this.f--;
                    break;
            }
        } else {
            switch (y()) {
                case 44:
                case 59:
                    break;
                case 125:
                    u();
                    bx bxVar2 = bx.d;
                    this.k = bxVar2;
                    return bxVar2;
                default:
                    throw d("Unterminated object");
            }
        }
        int iY = y();
        switch (iY) {
            case 39:
                z();
            case 34:
                this.l = a((char) iY);
                b(bv.d);
                bx bxVar3 = bx.e;
                this.k = bxVar3;
                return bxVar3;
            default:
                z();
                this.f--;
                this.l = c(false);
                if (this.l.length() == 0) {
                    throw d("Expected name");
                }
                b(bv.d);
                bx bxVar4 = bx.e;
                this.k = bxVar4;
                return bxVar4;
        }
    }

    /* JADX WARN: Code duplicated, block: B:115:0x021c  */
    /* JADX WARN: Code duplicated, block: B:116:0x0220  */
    private bx v() throws IOException {
        bx bxVar;
        int i;
        int i2;
        char c;
        int iY = y();
        switch (iY) {
            case 34:
                break;
            case 39:
                z();
                break;
            case 91:
                a(bv.a);
                bx bxVar2 = bx.a;
                this.k = bxVar2;
                return bxVar2;
            case 123:
                a(bv.c);
                bx bxVar3 = bx.c;
                this.k = bxVar3;
                return bxVar3;
            default:
                this.f--;
                this.m = c(true);
                if (this.o == 0) {
                    throw d("Expected literal value");
                }
                if (this.n != -1) {
                    if (this.o == 4 && (('n' == this.e[this.n] || 'N' == this.e[this.n]) && (('u' == this.e[this.n + 1] || 'U' == this.e[this.n + 1]) && (('l' == this.e[this.n + 2] || 'L' == this.e[this.n + 2]) && ('l' == this.e[this.n + 3] || 'L' == this.e[this.n + 3]))))) {
                        this.m = "null";
                        bxVar = bx.i;
                    } else if (this.o == 4 && (('t' == this.e[this.n] || 'T' == this.e[this.n]) && (('r' == this.e[this.n + 1] || 'R' == this.e[this.n + 1]) && (('u' == this.e[this.n + 2] || 'U' == this.e[this.n + 2]) && ('e' == this.e[this.n + 3] || 'E' == this.e[this.n + 3]))))) {
                        this.m = "true";
                        bxVar = bx.h;
                    } else if (this.o == 5 && (('f' == this.e[this.n] || 'F' == this.e[this.n]) && (('a' == this.e[this.n + 1] || 'A' == this.e[this.n + 1]) && (('l' == this.e[this.n + 2] || 'L' == this.e[this.n + 2]) && (('s' == this.e[this.n + 3] || 'S' == this.e[this.n + 3]) && ('e' == this.e[this.n + 4] || 'E' == this.e[this.n + 4])))))) {
                        this.m = "false";
                        bxVar = bx.h;
                    } else {
                        this.m = this.b.a(this.e, this.n, this.o);
                        char[] cArr = this.e;
                        int i3 = this.n;
                        int i4 = this.o;
                        char c2 = cArr[i3];
                        if (c2 == '-') {
                            i = i3 + 1;
                            c2 = cArr[i];
                        } else {
                            i = i3;
                        }
                        if (c2 == '0') {
                            i2 = i + 1;
                            c = cArr[i2];
                        } else if (c2 >= '1' && c2 <= '9') {
                            i2 = i + 1;
                            c = cArr[i2];
                            while (c >= '0' && c <= '9') {
                                i2++;
                                c = cArr[i2];
                            }
                        } else {
                            bxVar = bx.f;
                        }
                        if (c == '.') {
                            i2++;
                            c = cArr[i2];
                            while (c >= '0' && c <= '9') {
                                i2++;
                                c = cArr[i2];
                            }
                        }
                        if (c == 'e' || c == 'E') {
                            int i5 = i2 + 1;
                            char c3 = cArr[i5];
                            if (c3 == '+' || c3 == '-') {
                                i5++;
                                c3 = cArr[i5];
                            }
                            if (c3 >= '0' && c3 <= '9') {
                                i2 = i5 + 1;
                                char c4 = cArr[i2];
                                while (c4 >= '0' && c4 <= '9') {
                                    i2++;
                                    c4 = cArr[i2];
                                }
                                if (i2 == i3 + i4) {
                                    bxVar = bx.g;
                                } else {
                                    bxVar = bx.f;
                                }
                            } else {
                                bxVar = bx.f;
                            }
                        } else if (i2 == i3 + i4) {
                            bxVar = bx.g;
                        } else {
                            bxVar = bx.f;
                        }
                    }
                } else {
                    bxVar = bx.f;
                }
                this.k = bxVar;
                if (this.k == bx.f) {
                    z();
                }
                return this.k;
        }
        this.m = a((char) iY);
        bx bxVar4 = bx.f;
        this.k = bxVar4;
        return bxVar4;
    }

    private boolean a(int i) throws IOException {
        for (int i2 = 0; i2 < this.f; i2++) {
            if (this.e[i2] == '\n') {
                this.h++;
                this.i = 1;
            } else {
                this.i++;
            }
        }
        if (this.g != this.f) {
            this.g -= this.f;
            System.arraycopy(this.e, this.f, this.e, 0, this.g);
        } else {
            this.g = 0;
        }
        this.f = 0;
        do {
            int i3 = this.c.read(this.e, this.g, this.e.length - this.g);
            if (i3 == -1) {
                return false;
            }
            this.g = i3 + this.g;
            if (this.h == 1 && this.i == 1 && this.g > 0 && this.e[0] == 65279) {
                this.f++;
                this.i--;
            }
        } while (this.g < i);
        return true;
    }

    private int w() {
        int i = this.h;
        for (int i2 = 0; i2 < this.f; i2++) {
            if (this.e[i2] == '\n') {
                i++;
            }
        }
        return i;
    }

    private int x() {
        int i = this.i;
        for (int i2 = 0; i2 < this.f; i2++) {
            if (this.e[i2] == '\n') {
                i = 1;
            } else {
                i++;
            }
        }
        return i;
    }

    private int y() throws IOException {
        boolean z;
        while (true) {
            if (this.f < this.g || a(1)) {
                char[] cArr = this.e;
                int i = this.f;
                this.f = i + 1;
                char c = cArr[i];
                switch (c) {
                    case '\t':
                    case '\n':
                    case '\r':
                    case ' ':
                        break;
                    case '#':
                        z();
                        A();
                        break;
                    case '/':
                        if (this.f != this.g || a(1)) {
                            z();
                            switch (this.e[this.f]) {
                                case '*':
                                    this.f++;
                                    while (true) {
                                        if (this.f + "*/".length() <= this.g || a("*/".length())) {
                                            int i2 = 0;
                                            while (true) {
                                                if (i2 >= "*/".length()) {
                                                    z = true;
                                                } else if (this.e[this.f + i2] != "*/".charAt(i2)) {
                                                    this.f++;
                                                } else {
                                                    i2++;
                                                }
                                            }
                                        } else {
                                            z = false;
                                        }
                                    }
                                    if (!z) {
                                        throw d("Unterminated comment");
                                    }
                                    this.f += 2;
                                    break;
                                    break;
                                case '/':
                                    this.f++;
                                    A();
                                    break;
                                default:
                                    break;
                            }
                        }
                        return c;
                    default:
                        return c;
                }
            } else {
                throw new EOFException("End of input");
            }
        }
    }

    private void z() throws IOException {
        if (!this.d) {
            throw d("Use JsonReader.setLenient(true) to accept malformed JSON");
        }
    }

    private void A() {
        char c;
        do {
            if (this.f < this.g || a(1)) {
                char[] cArr = this.e;
                int i = this.f;
                this.f = i + 1;
                c = cArr[i];
                if (c == '\r') {
                    return;
                }
            } else {
                return;
            }
        } while (c != '\n');
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    private String a(char c) throws IOException {
        StringBuilder sb = null;
        do {
            int i = this.f;
            while (this.f < this.g) {
                char[] cArr = this.e;
                int i2 = this.f;
                this.f = i2 + 1;
                char c2 = cArr[i2];
                if (c2 == c) {
                    if (this.p) {
                        return "skipped!";
                    }
                    if (sb == null) {
                        return this.b.a(this.e, i, (this.f - i) - 1);
                    }
                    sb.append(this.e, i, (this.f - i) - 1);
                    return sb.toString();
                }
                if (c2 == '\\') {
                    if (sb == null) {
                        sb = new StringBuilder();
                    }
                    sb.append(this.e, i, (this.f - i) - 1);
                    if (this.f == this.g && !a(1)) {
                        throw d("Unterminated escape sequence");
                    }
                    char[] cArr2 = this.e;
                    int i3 = this.f;
                    this.f = i3 + 1;
                    char c3 = cArr2[i3];
                    switch (c3) {
                        case 'b':
                            c3 = '\b';
                            sb.append(c3);
                            i = this.f;
                            break;
                        case 'f':
                            c3 = '\f';
                            sb.append(c3);
                            i = this.f;
                            break;
                        case 'n':
                            c3 = '\n';
                            sb.append(c3);
                            i = this.f;
                            break;
                        case 'r':
                            c3 = '\r';
                            sb.append(c3);
                            i = this.f;
                            break;
                        case 't':
                            c3 = '\t';
                            sb.append(c3);
                            i = this.f;
                            break;
                        case 'u':
                            if (this.f + 4 > this.g && !a(4)) {
                                throw d("Unterminated escape sequence");
                            }
                            String strA = this.b.a(this.e, this.f, 4);
                            this.f += 4;
                            c3 = (char) Integer.parseInt(strA, 16);
                            sb.append(c3);
                            i = this.f;
                            break;
                            break;
                        default:
                            sb.append(c3);
                            i = this.f;
                            break;
                    }
                }
            }
            if (sb == null) {
                sb = new StringBuilder();
            }
            sb.append(this.e, i, this.f - i);
        } while (a(1));
        throw d("Unterminated string");
    }

    private String c(boolean z) throws IOException {
        String string = null;
        this.n = -1;
        this.o = 0;
        int i = 0;
        StringBuilder sb = null;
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
                        z();
                        break;
                    default:
                        i++;
                        continue;
                }
            } else if (i < this.e.length) {
                if (!a(i + 1)) {
                    this.e[this.g] = 0;
                }
            } else {
                if (sb == null) {
                    sb = new StringBuilder();
                }
                sb.append(this.e, this.f, i);
                this.o += i;
                this.f = i + this.f;
                if (a(1)) {
                    i = 0;
                } else {
                    i = 0;
                }
            }
        }
        if (z && sb == null) {
            this.n = this.f;
        } else if (this.p) {
            string = "skipped!";
        } else if (sb == null) {
            string = this.b.a(this.e, this.f, i);
        } else {
            sb.append(this.e, this.f, i);
            string = sb.toString();
        }
        this.o += i;
        this.f += i;
        return string;
    }

    public final String toString() {
        StringBuilder sbAppend = new StringBuilder().append(getClass().getSimpleName()).append(" near ");
        StringBuilder sb = new StringBuilder();
        int iMin = Math.min(this.f, 20);
        sb.append(this.e, this.f - iMin, iMin);
        sb.append(this.e, this.f, Math.min(this.g - this.f, 20));
        return sbAppend.append((Object) sb).toString();
    }

    private IOException d(String str) throws bz {
        throw new bz(str + " at line " + w() + " column " + x());
    }
}
