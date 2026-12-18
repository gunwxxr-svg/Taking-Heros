package okio.hyprmx;

import java.io.EOFException;
import java.io.IOException;
import java.util.zip.DataFormatException;
import java.util.zip.Inflater;

/* JADX INFO: loaded from: classes3.dex */
public final class InflaterSource implements Source {
    private final BufferedSource a;
    private final Inflater b;
    private int c;
    private boolean d;

    public InflaterSource(Source source, Inflater inflater) {
        this(Okio.buffer(source), inflater);
    }

    InflaterSource(BufferedSource source, Inflater inflater) {
        if (source == null) {
            throw new IllegalArgumentException("source == null");
        }
        if (inflater == null) {
            throw new IllegalArgumentException("inflater == null");
        }
        this.a = source;
        this.b = inflater;
    }

    @Override // okio.hyprmx.Source
    public final long read(Buffer sink, long byteCount) throws IOException {
        boolean zRefill;
        if (byteCount < 0) {
            throw new IllegalArgumentException("byteCount < 0: " + byteCount);
        }
        if (this.d) {
            throw new IllegalStateException("closed");
        }
        if (byteCount == 0) {
            return 0L;
        }
        do {
            zRefill = refill();
            try {
                d dVarA = sink.a(1);
                int iInflate = this.b.inflate(dVarA.a, dVarA.c, 8192 - dVarA.c);
                if (iInflate > 0) {
                    dVarA.c += iInflate;
                    sink.b += (long) iInflate;
                    return iInflate;
                }
                if (this.b.finished() || this.b.needsDictionary()) {
                    a();
                    if (dVarA.b == dVarA.c) {
                        sink.a = dVarA.a();
                        e.a(dVarA);
                    }
                    return -1L;
                }
            } catch (DataFormatException e) {
                throw new IOException(e);
            }
        } while (!zRefill);
        throw new EOFException("source exhausted prematurely");
    }

    public final boolean refill() throws IOException {
        if (!this.b.needsInput()) {
            return false;
        }
        a();
        if (this.b.getRemaining() != 0) {
            throw new IllegalStateException("?");
        }
        if (this.a.exhausted()) {
            return true;
        }
        d dVar = this.a.buffer().a;
        this.c = dVar.c - dVar.b;
        this.b.setInput(dVar.a, dVar.b, this.c);
        return false;
    }

    private void a() throws IOException {
        if (this.c != 0) {
            int remaining = this.c - this.b.getRemaining();
            this.c -= remaining;
            this.a.skip(remaining);
        }
    }

    @Override // okio.hyprmx.Source
    public final Timeout timeout() {
        return this.a.timeout();
    }

    @Override // okio.hyprmx.Source, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        if (!this.d) {
            this.b.end();
            this.d = true;
            this.a.close();
        }
    }
}
