package okio.hyprmx;

import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
public abstract class ForwardingSource implements Source {
    private final Source a;

    public ForwardingSource(Source delegate) {
        if (delegate == null) {
            throw new IllegalArgumentException("delegate == null");
        }
        this.a = delegate;
    }

    public final Source delegate() {
        return this.a;
    }

    @Override // okio.hyprmx.Source
    public long read(Buffer sink, long byteCount) throws IOException {
        return this.a.read(sink, byteCount);
    }

    @Override // okio.hyprmx.Source
    public Timeout timeout() {
        return this.a.timeout();
    }

    @Override // okio.hyprmx.Source, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.a.close();
    }

    public String toString() {
        return getClass().getSimpleName() + "(" + this.a.toString() + ")";
    }
}
