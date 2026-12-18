package okio.hyprmx;

import java.io.IOException;
import java.util.zip.Deflater;
import org.codehaus.mojo.animal_sniffer.IgnoreJRERequirement;

/* JADX INFO: loaded from: classes4.dex */
public final class DeflaterSink implements Sink {
    private final BufferedSink a;
    private final Deflater b;
    private boolean c;

    public DeflaterSink(Sink sink, Deflater deflater) {
        this(Okio.buffer(sink), deflater);
    }

    DeflaterSink(BufferedSink sink, Deflater deflater) {
        if (sink == null) {
            throw new IllegalArgumentException("source == null");
        }
        if (deflater == null) {
            throw new IllegalArgumentException("inflater == null");
        }
        this.a = sink;
        this.b = deflater;
    }

    @Override // okio.hyprmx.Sink
    public final void write(Buffer source, long byteCount) throws IOException {
        g.a(source.b, 0L, byteCount);
        while (byteCount > 0) {
            d dVar = source.a;
            int iMin = (int) Math.min(byteCount, dVar.c - dVar.b);
            this.b.setInput(dVar.a, dVar.b, iMin);
            a(false);
            source.b -= (long) iMin;
            dVar.b += iMin;
            if (dVar.b == dVar.c) {
                source.a = dVar.a();
                e.a(dVar);
            }
            byteCount -= (long) iMin;
        }
    }

    @IgnoreJRERequirement
    private void a(boolean z) throws IOException {
        d dVarA;
        int iDeflate;
        Buffer buffer = this.a.buffer();
        while (true) {
            dVarA = buffer.a(1);
            if (z) {
                iDeflate = this.b.deflate(dVarA.a, dVarA.c, 8192 - dVarA.c, 2);
            } else {
                iDeflate = this.b.deflate(dVarA.a, dVarA.c, 8192 - dVarA.c);
            }
            if (iDeflate > 0) {
                dVarA.c += iDeflate;
                buffer.b += (long) iDeflate;
                this.a.emitCompleteSegments();
            } else if (this.b.needsInput()) {
                break;
            }
        }
        if (dVarA.b == dVarA.c) {
            buffer.a = dVarA.a();
            e.a(dVarA);
        }
    }

    @Override // okio.hyprmx.Sink, java.io.Flushable
    public final void flush() throws IOException {
        a(true);
        this.a.flush();
    }

    final void a() throws IOException {
        this.b.finish();
        a(false);
    }

    @Override // okio.hyprmx.Sink, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws Throwable {
        if (!this.c) {
            Throwable th = null;
            try {
                a();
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
            this.c = true;
            if (th != null) {
                g.a(th);
            }
        }
    }

    @Override // okio.hyprmx.Sink
    public final Timeout timeout() {
        return this.a.timeout();
    }

    public final String toString() {
        return "DeflaterSink(" + this.a + ")";
    }
}
