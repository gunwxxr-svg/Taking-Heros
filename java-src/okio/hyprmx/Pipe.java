package okio.hyprmx;

import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
public final class Pipe {
    final long a;
    boolean c;
    boolean d;
    final Buffer b = new Buffer();
    private final Sink e = new a();
    private final Source f = new b();

    public Pipe(long maxBufferSize) {
        if (maxBufferSize < 1) {
            throw new IllegalArgumentException("maxBufferSize < 1: " + maxBufferSize);
        }
        this.a = maxBufferSize;
    }

    public final Source source() {
        return this.f;
    }

    public final Sink sink() {
        return this.e;
    }

    /* JADX INFO: loaded from: classes3.dex */
    final class a implements Sink {
        final Timeout a = new Timeout();

        a() {
        }

        @Override // okio.hyprmx.Sink
        public final void write(Buffer source, long byteCount) throws IOException {
            synchronized (Pipe.this.b) {
                if (Pipe.this.c) {
                    throw new IllegalStateException("closed");
                }
                while (byteCount > 0) {
                    if (Pipe.this.d) {
                        throw new IOException("source is closed");
                    }
                    long size = Pipe.this.a - Pipe.this.b.size();
                    if (size == 0) {
                        this.a.waitUntilNotified(Pipe.this.b);
                    } else {
                        long jMin = Math.min(size, byteCount);
                        Pipe.this.b.write(source, jMin);
                        byteCount -= jMin;
                        Pipe.this.b.notifyAll();
                    }
                }
            }
        }

        @Override // okio.hyprmx.Sink, java.io.Flushable
        public final void flush() throws IOException {
            synchronized (Pipe.this.b) {
                if (Pipe.this.c) {
                    throw new IllegalStateException("closed");
                }
                if (Pipe.this.d && Pipe.this.b.size() > 0) {
                    throw new IOException("source is closed");
                }
            }
        }

        @Override // okio.hyprmx.Sink, java.io.Closeable, java.lang.AutoCloseable
        public final void close() throws IOException {
            synchronized (Pipe.this.b) {
                if (!Pipe.this.c) {
                    if (Pipe.this.d && Pipe.this.b.size() > 0) {
                        throw new IOException("source is closed");
                    }
                    Pipe.this.c = true;
                    Pipe.this.b.notifyAll();
                }
            }
        }

        @Override // okio.hyprmx.Sink
        public final Timeout timeout() {
            return this.a;
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    final class b implements Source {
        final Timeout a = new Timeout();

        b() {
        }

        @Override // okio.hyprmx.Source
        public final long read(Buffer sink, long byteCount) throws IOException {
            long j;
            synchronized (Pipe.this.b) {
                if (Pipe.this.d) {
                    throw new IllegalStateException("closed");
                }
                while (Pipe.this.b.size() == 0) {
                    if (!Pipe.this.c) {
                        this.a.waitUntilNotified(Pipe.this.b);
                    } else {
                        j = -1;
                        return j;
                    }
                }
                j = Pipe.this.b.read(sink, byteCount);
                Pipe.this.b.notifyAll();
                return j;
            }
        }

        @Override // okio.hyprmx.Source, java.io.Closeable, java.lang.AutoCloseable
        public final void close() throws IOException {
            synchronized (Pipe.this.b) {
                Pipe.this.d = true;
                Pipe.this.b.notifyAll();
            }
        }

        @Override // okio.hyprmx.Source
        public final Timeout timeout() {
            return this.a;
        }
    }
}
