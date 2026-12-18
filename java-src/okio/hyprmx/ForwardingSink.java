package okio.hyprmx;

import java.io.IOException;

/* JADX INFO: loaded from: classes5.dex */
public abstract class ForwardingSink implements Sink {
    private final Sink a;

    public ForwardingSink(Sink delegate) {
        if (delegate == null) {
            throw new IllegalArgumentException("delegate == null");
        }
        this.a = delegate;
    }

    public final Sink delegate() {
        return this.a;
    }

    @Override // okio.hyprmx.Sink
    public void write(Buffer source, long byteCount) throws IOException {
        this.a.write(source, byteCount);
    }

    @Override // okio.hyprmx.Sink, java.io.Flushable
    public void flush() throws IOException {
        this.a.flush();
    }

    @Override // okio.hyprmx.Sink
    public Timeout timeout() {
        return this.a.timeout();
    }

    @Override // okio.hyprmx.Sink, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.a.close();
    }

    public String toString() {
        return getClass().getSimpleName() + "(" + this.a.toString() + ")";
    }
}
