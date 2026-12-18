package okio.hyprmx;

import java.io.IOException;
import java.util.zip.CRC32;
import java.util.zip.Deflater;

/* JADX INFO: loaded from: classes3.dex */
public final class GzipSink implements Sink {
    private final BufferedSink a;
    private final Deflater b;
    private final DeflaterSink c;
    private boolean d;
    private final CRC32 e = new CRC32();

    public GzipSink(Sink sink) {
        if (sink == null) {
            throw new IllegalArgumentException("sink == null");
        }
        this.b = new Deflater(-1, true);
        this.a = Okio.buffer(sink);
        this.c = new DeflaterSink(this.a, this.b);
        Buffer buffer = this.a.buffer();
        buffer.writeShort(8075);
        buffer.writeByte(8);
        buffer.writeByte(0);
        buffer.writeInt(0);
        buffer.writeByte(0);
        buffer.writeByte(0);
    }

    @Override // okio.hyprmx.Sink
    public final void write(Buffer source, long byteCount) throws IOException {
        if (byteCount < 0) {
            throw new IllegalArgumentException("byteCount < 0: " + byteCount);
        }
        if (byteCount != 0) {
            a(source, byteCount);
            this.c.write(source, byteCount);
        }
    }

    @Override // okio.hyprmx.Sink, java.io.Flushable
    public final void flush() throws IOException {
        this.c.flush();
    }

    @Override // okio.hyprmx.Sink
    public final Timeout timeout() {
        return this.a.timeout();
    }

    @Override // okio.hyprmx.Sink, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws Throwable {
        if (!this.d) {
            Throwable th = null;
            try {
                this.c.a();
                this.a.writeIntLe((int) this.e.getValue());
                this.a.writeIntLe((int) this.b.getBytesRead());
            } catch (Throwable th2) {
                th = th2;
            }
            try {
                this.b.end();
                th = th;
            } catch (Throwable th3) {
                th = th3;
                if (th != null) {
                    th = th;
                }
            }
            try {
                this.a.close();
            } catch (Throwable th4) {
                if (th == null) {
                    th = th4;
                }
            }
            this.d = true;
            if (th != null) {
                g.a(th);
            }
        }
    }

    public final Deflater deflater() {
        return this.b;
    }

    private void a(Buffer buffer, long j) {
        d dVar = buffer.a;
        while (j > 0) {
            int iMin = (int) Math.min(j, dVar.c - dVar.b);
            this.e.update(dVar.a, dVar.b, iMin);
            j -= (long) iMin;
            dVar = dVar.f;
        }
    }
}
