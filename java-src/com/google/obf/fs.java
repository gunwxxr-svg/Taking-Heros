package com.google.obf;

import java.io.IOException;
import java.io.Reader;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: IMASDK */
/* JADX INFO: loaded from: classes3.dex */
public final class fs extends ge {
    private static final Reader b = new Reader() { // from class: com.google.obf.fs.1
        @Override // java.io.Reader
        public int read(char[] cArr, int i, int i2) throws IOException {
            throw new AssertionError();
        }

        @Override // java.io.Reader, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            throw new AssertionError();
        }
    };
    private static final Object c = new Object();
    private Object[] d;
    private int e;
    private String[] f;
    private int[] g;

    public fs(em emVar) {
        super(b);
        this.d = new Object[32];
        this.e = 0;
        this.f = new String[32];
        this.g = new int[32];
        a(emVar);
    }

    @Override // com.google.obf.ge
    public void a() throws IOException {
        a(gf.BEGIN_ARRAY);
        a(((ej) s()).iterator());
        this.g[this.e - 1] = 0;
    }

    @Override // com.google.obf.ge
    public void b() throws IOException {
        a(gf.END_ARRAY);
        t();
        t();
        if (this.e > 0) {
            int[] iArr = this.g;
            int i = this.e - 1;
            iArr[i] = iArr[i] + 1;
        }
    }

    @Override // com.google.obf.ge
    public void c() throws IOException {
        a(gf.BEGIN_OBJECT);
        a(((ep) s()).o().iterator());
    }

    @Override // com.google.obf.ge
    public void d() throws IOException {
        a(gf.END_OBJECT);
        t();
        t();
        if (this.e > 0) {
            int[] iArr = this.g;
            int i = this.e - 1;
            iArr[i] = iArr[i] + 1;
        }
    }

    @Override // com.google.obf.ge
    public boolean e() throws IOException {
        gf gfVarF = f();
        return (gfVarF == gf.END_OBJECT || gfVarF == gf.END_ARRAY) ? false : true;
    }

    @Override // com.google.obf.ge
    public gf f() throws IOException {
        if (this.e == 0) {
            return gf.END_DOCUMENT;
        }
        Object objS = s();
        if (objS instanceof Iterator) {
            boolean z = this.d[this.e - 2] instanceof ep;
            Iterator it = (Iterator) objS;
            if (!it.hasNext()) {
                return z ? gf.END_OBJECT : gf.END_ARRAY;
            }
            if (z) {
                return gf.NAME;
            }
            a(it.next());
            return f();
        }
        if (objS instanceof ep) {
            return gf.BEGIN_OBJECT;
        }
        if (objS instanceof ej) {
            return gf.BEGIN_ARRAY;
        }
        if (objS instanceof er) {
            er erVar = (er) objS;
            if (erVar.q()) {
                return gf.STRING;
            }
            if (erVar.o()) {
                return gf.BOOLEAN;
            }
            if (erVar.p()) {
                return gf.NUMBER;
            }
            throw new AssertionError();
        }
        if (objS instanceof eo) {
            return gf.NULL;
        }
        if (objS == c) {
            throw new IllegalStateException("JsonReader is closed");
        }
        throw new AssertionError();
    }

    private Object s() {
        return this.d[this.e - 1];
    }

    private Object t() {
        Object[] objArr = this.d;
        int i = this.e - 1;
        this.e = i;
        Object obj = objArr[i];
        this.d[this.e] = null;
        return obj;
    }

    private void a(gf gfVar) throws IOException {
        if (f() != gfVar) {
            throw new IllegalStateException("Expected " + gfVar + " but was " + f() + u());
        }
    }

    @Override // com.google.obf.ge
    public String g() throws IOException {
        a(gf.NAME);
        Map.Entry entry = (Map.Entry) ((Iterator) s()).next();
        String str = (String) entry.getKey();
        this.f[this.e - 1] = str;
        a(entry.getValue());
        return str;
    }

    @Override // com.google.obf.ge
    public String h() throws IOException {
        gf gfVarF = f();
        if (gfVarF != gf.STRING && gfVarF != gf.NUMBER) {
            throw new IllegalStateException("Expected " + gf.STRING + " but was " + gfVarF + u());
        }
        String strB = ((er) t()).b();
        if (this.e > 0) {
            int[] iArr = this.g;
            int i = this.e - 1;
            iArr[i] = iArr[i] + 1;
        }
        return strB;
    }

    @Override // com.google.obf.ge
    public boolean i() throws IOException {
        a(gf.BOOLEAN);
        boolean zF = ((er) t()).f();
        if (this.e > 0) {
            int[] iArr = this.g;
            int i = this.e - 1;
            iArr[i] = iArr[i] + 1;
        }
        return zF;
    }

    @Override // com.google.obf.ge
    public void j() throws IOException {
        a(gf.NULL);
        t();
        if (this.e > 0) {
            int[] iArr = this.g;
            int i = this.e - 1;
            iArr[i] = iArr[i] + 1;
        }
    }

    @Override // com.google.obf.ge
    public double k() throws IOException {
        gf gfVarF = f();
        if (gfVarF != gf.NUMBER && gfVarF != gf.STRING) {
            throw new IllegalStateException("Expected " + gf.NUMBER + " but was " + gfVarF + u());
        }
        double dC = ((er) s()).c();
        if (!q() && (Double.isNaN(dC) || Double.isInfinite(dC))) {
            throw new NumberFormatException("JSON forbids NaN and infinities: " + dC);
        }
        t();
        if (this.e > 0) {
            int[] iArr = this.g;
            int i = this.e - 1;
            iArr[i] = iArr[i] + 1;
        }
        return dC;
    }

    @Override // com.google.obf.ge
    public long l() throws IOException {
        gf gfVarF = f();
        if (gfVarF != gf.NUMBER && gfVarF != gf.STRING) {
            throw new IllegalStateException("Expected " + gf.NUMBER + " but was " + gfVarF + u());
        }
        long jD = ((er) s()).d();
        t();
        if (this.e > 0) {
            int[] iArr = this.g;
            int i = this.e - 1;
            iArr[i] = iArr[i] + 1;
        }
        return jD;
    }

    @Override // com.google.obf.ge
    public int m() throws IOException {
        gf gfVarF = f();
        if (gfVarF != gf.NUMBER && gfVarF != gf.STRING) {
            throw new IllegalStateException("Expected " + gf.NUMBER + " but was " + gfVarF + u());
        }
        int iE = ((er) s()).e();
        t();
        if (this.e > 0) {
            int[] iArr = this.g;
            int i = this.e - 1;
            iArr[i] = iArr[i] + 1;
        }
        return iE;
    }

    @Override // com.google.obf.ge, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.d = new Object[]{c};
        this.e = 1;
    }

    @Override // com.google.obf.ge
    public void n() throws IOException {
        if (f() == gf.NAME) {
            g();
            this.f[this.e - 2] = "null";
        } else {
            t();
            this.f[this.e - 1] = "null";
        }
        int[] iArr = this.g;
        int i = this.e - 1;
        iArr[i] = iArr[i] + 1;
    }

    @Override // com.google.obf.ge
    public String toString() {
        return getClass().getSimpleName();
    }

    public void o() throws IOException {
        a(gf.NAME);
        Map.Entry entry = (Map.Entry) ((Iterator) s()).next();
        a(entry.getValue());
        a(new er((String) entry.getKey()));
    }

    private void a(Object obj) {
        if (this.e == this.d.length) {
            Object[] objArr = new Object[this.e * 2];
            int[] iArr = new int[this.e * 2];
            String[] strArr = new String[this.e * 2];
            System.arraycopy(this.d, 0, objArr, 0, this.e);
            System.arraycopy(this.g, 0, iArr, 0, this.e);
            System.arraycopy(this.f, 0, strArr, 0, this.e);
            this.d = objArr;
            this.g = iArr;
            this.f = strArr;
        }
        Object[] objArr2 = this.d;
        int i = this.e;
        this.e = i + 1;
        objArr2[i] = obj;
    }

    @Override // com.google.obf.ge
    public String p() {
        StringBuilder sbAppend = new StringBuilder().append('$');
        int i = 0;
        while (i < this.e) {
            if (this.d[i] instanceof ej) {
                i++;
                if (this.d[i] instanceof Iterator) {
                    sbAppend.append('[').append(this.g[i]).append(']');
                }
            } else if (this.d[i] instanceof ep) {
                i++;
                if (this.d[i] instanceof Iterator) {
                    sbAppend.append('.');
                    if (this.f[i] != null) {
                        sbAppend.append(this.f[i]);
                    }
                }
            }
            i++;
        }
        return sbAppend.toString();
    }

    private String u() {
        return " at path " + p();
    }
}
