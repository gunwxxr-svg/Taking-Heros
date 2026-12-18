package okio.hyprmx;

import java.io.EOFException;
import java.io.IOException;
import java.util.zip.CRC32;
import java.util.zip.Inflater;

/* JADX INFO: loaded from: classes3.dex */
public final class GzipSource implements Source {
    private final BufferedSource b;
    private final Inflater c;
    private final InflaterSource d;
    private int a = 0;
    private final CRC32 e = new CRC32();

    public GzipSource(Source source) {
        if (source == null) {
            throw new IllegalArgumentException("source == null");
        }
        this.c = new Inflater(true);
        this.b = Okio.buffer(source);
        this.d = new InflaterSource(this.b, this.c);
    }

    @Override // okio.hyprmx.Source
    public final long read(Buffer sink, long byteCount) throws IOException {
        if (byteCount < 0) {
            throw new IllegalArgumentException("byteCount < 0: " + byteCount);
        }
        if (byteCount == 0) {
            return 0L;
        }
        if (this.a == 0) {
            this.b.require(10L);
            byte b = this.b.buffer().getByte(3L);
            boolean z = ((b >> 1) & 1) == 1;
            if (z) {
                a(this.b.buffer(), 0L, 10L);
            }
            a("ID1ID2", 8075, this.b.readShort());
            this.b.skip(8L);
            if (((b >> 2) & 1) == 1) {
                this.b.require(2L);
                if (z) {
                    a(this.b.buffer(), 0L, 2L);
                }
                short shortLe = this.b.buffer().readShortLe();
                this.b.require(shortLe);
                if (z) {
                    a(this.b.buffer(), 0L, shortLe);
                }
                this.b.skip(shortLe);
            }
            if (((b >> 3) & 1) == 1) {
                long jIndexOf = this.b.indexOf((byte) 0);
                if (jIndexOf == -1) {
                    throw new EOFException();
                }
                if (z) {
                    a(this.b.buffer(), 0L, 1 + jIndexOf);
                }
                this.b.skip(1 + jIndexOf);
            }
            if (((b >> 4) & 1) == 1) {
                long jIndexOf2 = this.b.indexOf((byte) 0);
                if (jIndexOf2 == -1) {
                    throw new EOFException();
                }
                if (z) {
                    a(this.b.buffer(), 0L, 1 + jIndexOf2);
                }
                this.b.skip(1 + jIndexOf2);
            }
            if (z) {
                a("FHCRC", this.b.readShortLe(), (short) this.e.getValue());
                this.e.reset();
            }
            this.a = 1;
        }
        if (this.a == 1) {
            long j = sink.b;
            long j2 = this.d.read(sink, byteCount);
            if (j2 != -1) {
                a(sink, j, j2);
                return j2;
            }
            this.a = 2;
        }
        if (this.a == 2) {
            a("CRC", this.b.readIntLe(), (int) this.e.getValue());
            a("ISIZE", this.b.readIntLe(), (int) this.c.getBytesWritten());
            this.a = 3;
            if (!this.b.exhausted()) {
                throw new IOException("gzip finished without exhausting source");
            }
        }
        return -1L;
    }

    @Override // okio.hyprmx.Source
    public final Timeout timeout() {
        return this.b.timeout();
    }

    @Override // okio.hyprmx.Source, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.d.close();
    }

    private void a(Buffer buffer, long j, long j2) {
        d dVar = buffer.a;
        while (j >= dVar.c - dVar.b) {
            j -= (long) (dVar.c - dVar.b);
            dVar = dVar.f;
        }
        while (j2 > 0) {
            int i = (int) (((long) dVar.b) + j);
            int iMin = (int) Math.min(dVar.c - i, j2);
            this.e.update(dVar.a, i, iMin);
            j2 -= (long) iMin;
            dVar = dVar.f;
            j = 0;
        }
    }

    private static void a(String str, int i, int i2) throws IOException {
        if (i2 != i) {
            throw new IOException(String.format("%s: actual 0x%08x != expected 0x%08x", str, Integer.valueOf(i2), Integer.valueOf(i)));
        }
    }
}
