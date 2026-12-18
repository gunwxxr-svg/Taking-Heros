package com.google.obf;

import java.io.IOException;
import java.io.Writer;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: IMASDK */
/* JADX INFO: loaded from: classes3.dex */
public final class ft extends gg {
    private static final Writer a = new Writer() { // from class: com.google.obf.ft.1
        @Override // java.io.Writer
        public void write(char[] cArr, int i, int i2) {
            throw new AssertionError();
        }

        @Override // java.io.Writer, java.io.Flushable
        public void flush() throws IOException {
            throw new AssertionError();
        }

        @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            throw new AssertionError();
        }
    };
    private static final er b = new er("closed");
    private final List<em> c;
    private String d;
    private em e;

    public ft() {
        super(a);
        this.c = new ArrayList();
        this.e = eo.a;
    }

    public em a() {
        if (!this.c.isEmpty()) {
            throw new IllegalStateException("Expected one JSON element but was " + this.c);
        }
        return this.e;
    }

    private em j() {
        return this.c.get(this.c.size() - 1);
    }

    private void a(em emVar) {
        if (this.d != null) {
            if (!emVar.j() || i()) {
                ((ep) j()).a(this.d, emVar);
            }
            this.d = null;
            return;
        }
        if (this.c.isEmpty()) {
            this.e = emVar;
            return;
        }
        em emVarJ = j();
        if (emVarJ instanceof ej) {
            ((ej) emVarJ).a(emVar);
            return;
        }
        throw new IllegalStateException();
    }

    @Override // com.google.obf.gg
    public gg b() throws IOException {
        ej ejVar = new ej();
        a(ejVar);
        this.c.add(ejVar);
        return this;
    }

    @Override // com.google.obf.gg
    public gg c() throws IOException {
        if (this.c.isEmpty() || this.d != null) {
            throw new IllegalStateException();
        }
        if (j() instanceof ej) {
            this.c.remove(this.c.size() - 1);
            return this;
        }
        throw new IllegalStateException();
    }

    @Override // com.google.obf.gg
    public gg d() throws IOException {
        ep epVar = new ep();
        a(epVar);
        this.c.add(epVar);
        return this;
    }

    @Override // com.google.obf.gg
    public gg e() throws IOException {
        if (this.c.isEmpty() || this.d != null) {
            throw new IllegalStateException();
        }
        if (j() instanceof ep) {
            this.c.remove(this.c.size() - 1);
            return this;
        }
        throw new IllegalStateException();
    }

    @Override // com.google.obf.gg
    public gg a(String str) throws IOException {
        if (this.c.isEmpty() || this.d != null) {
            throw new IllegalStateException();
        }
        if (j() instanceof ep) {
            this.d = str;
            return this;
        }
        throw new IllegalStateException();
    }

    @Override // com.google.obf.gg
    public gg b(String str) throws IOException {
        if (str == null) {
            return f();
        }
        a(new er(str));
        return this;
    }

    @Override // com.google.obf.gg
    public gg f() throws IOException {
        a(eo.a);
        return this;
    }

    @Override // com.google.obf.gg
    public gg a(boolean z) throws IOException {
        a(new er(Boolean.valueOf(z)));
        return this;
    }

    @Override // com.google.obf.gg
    public gg a(Boolean bool) throws IOException {
        if (bool == null) {
            return f();
        }
        a(new er(bool));
        return this;
    }

    @Override // com.google.obf.gg
    public gg a(long j) throws IOException {
        a(new er(Long.valueOf(j)));
        return this;
    }

    @Override // com.google.obf.gg
    public gg a(Number number) throws IOException {
        if (number == null) {
            return f();
        }
        if (!g()) {
            double dDoubleValue = number.doubleValue();
            if (Double.isNaN(dDoubleValue) || Double.isInfinite(dDoubleValue)) {
                throw new IllegalArgumentException("JSON forbids NaN and infinities: " + number);
            }
        }
        a(new er(number));
        return this;
    }

    @Override // com.google.obf.gg, java.io.Flushable
    public void flush() throws IOException {
    }

    @Override // com.google.obf.gg, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (!this.c.isEmpty()) {
            throw new IOException("Incomplete document");
        }
        this.c.add(b);
    }
}
