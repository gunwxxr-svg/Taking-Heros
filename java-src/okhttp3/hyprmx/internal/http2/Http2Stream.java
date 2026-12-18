package okhttp3.hyprmx.internal.http2;

import android.support.v4.media.session.PlaybackStateCompat;
import com.my.target.be;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.io.EOFException;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.SocketTimeoutException;
import java.util.List;
import okio.hyprmx.AsyncTimeout;
import okio.hyprmx.Buffer;
import okio.hyprmx.BufferedSource;
import okio.hyprmx.Sink;
import okio.hyprmx.Source;
import okio.hyprmx.Timeout;

/* JADX INFO: loaded from: classes3.dex */
public final class Http2Stream {
    static final /* synthetic */ boolean l = false;
    long b;
    final int c;
    final Http2Connection d;
    List<Header> e;
    boolean f;
    final b g;
    final a h;
    private final List<Header> m;
    long a = 0;
    final c i = new c();
    final c j = new c();
    ErrorCode k = null;

    static {
        Logger.d("OkHttp|SafeDK: Execution> Lokhttp3/hyprmx/internal/http2/Http2Stream;-><clinit>()V");
        if (DexBridge.isSDKEnabled("okhttp3")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("okhttp3", "Lokhttp3/hyprmx/internal/http2/Http2Stream;-><clinit>()V");
            safedk_Http2Stream_clinit_149b462be77c8ed3170e41bccf5578c9();
            startTimeStats.stopMeasure("Lokhttp3/hyprmx/internal/http2/Http2Stream;-><clinit>()V");
        }
    }

    static void safedk_Http2Stream_clinit_149b462be77c8ed3170e41bccf5578c9() {
        l = !Http2Stream.class.desiredAssertionStatus();
    }

    Http2Stream(int id, Http2Connection connection, boolean outFinished, boolean inFinished, List<Header> requestHeaders) {
        if (connection == null) {
            throw new NullPointerException("connection == null");
        }
        if (requestHeaders == null) {
            throw new NullPointerException("requestHeaders == null");
        }
        this.c = id;
        this.d = connection;
        this.b = connection.n.b();
        this.g = new b(connection.m.b());
        this.h = new a();
        this.g.b = inFinished;
        this.h.b = outFinished;
        this.m = requestHeaders;
    }

    public final int getId() {
        return this.c;
    }

    public final synchronized boolean isOpen() {
        boolean z = false;
        synchronized (this) {
            if (this.k == null && ((!this.g.b && !this.g.a) || ((!this.h.b && !this.h.a) || !this.f))) {
                z = true;
            }
        }
        return z;
    }

    public final boolean isLocallyInitiated() {
        return this.d.b == ((this.c & 1) == 1);
    }

    public final Http2Connection getConnection() {
        return this.d;
    }

    public final List<Header> getRequestHeaders() {
        return this.m;
    }

    public final synchronized List<Header> takeResponseHeaders() throws IOException {
        List<Header> list;
        if (!isLocallyInitiated()) {
            throw new IllegalStateException("servers cannot read response headers");
        }
        this.i.enter();
        while (this.e == null && this.k == null) {
            try {
                d();
            } catch (Throwable th) {
                this.i.b();
                throw th;
            }
        }
        this.i.b();
        list = this.e;
        if (list != null) {
            this.e = null;
        } else {
            throw new StreamResetException(this.k);
        }
        return list;
    }

    public final synchronized ErrorCode getErrorCode() {
        return this.k;
    }

    public final void sendResponseHeaders(List<Header> responseHeaders, boolean out) throws IOException {
        boolean z = true;
        if (!l && Thread.holdsLock(this)) {
            throw new AssertionError();
        }
        if (responseHeaders == null) {
            throw new NullPointerException("responseHeaders == null");
        }
        synchronized (this) {
            this.f = true;
            if (out) {
                z = false;
            } else {
                this.h.b = true;
            }
        }
        this.d.q.b(z, this.c, responseHeaders);
        if (z) {
            this.d.flush();
        }
    }

    public final Timeout readTimeout() {
        return this.i;
    }

    public final Timeout writeTimeout() {
        return this.j;
    }

    public final Source getSource() {
        return this.g;
    }

    public final Sink getSink() {
        synchronized (this) {
            if (!this.f && !isLocallyInitiated()) {
                throw new IllegalStateException("reply before requesting the sink");
            }
        }
        return this.h;
    }

    public final void close(ErrorCode rstStatusCode) throws IOException {
        if (b(rstStatusCode)) {
            this.d.b(this.c, rstStatusCode);
        }
    }

    public final void closeLater(ErrorCode errorCode) {
        if (b(errorCode)) {
            this.d.a(this.c, errorCode);
        }
    }

    private boolean b(ErrorCode errorCode) {
        if (!l && Thread.holdsLock(this)) {
            throw new AssertionError();
        }
        synchronized (this) {
            if (this.k != null) {
                return false;
            }
            if (this.g.b && this.h.b) {
                return false;
            }
            this.k = errorCode;
            notifyAll();
            this.d.b(this.c);
            return true;
        }
    }

    final void a() {
        boolean zIsOpen;
        if (!l && Thread.holdsLock(this)) {
            throw new AssertionError();
        }
        synchronized (this) {
            this.g.b = true;
            zIsOpen = isOpen();
            notifyAll();
        }
        if (!zIsOpen) {
            this.d.b(this.c);
        }
    }

    final synchronized void a(ErrorCode errorCode) {
        if (this.k == null) {
            this.k = errorCode;
            notifyAll();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: loaded from: classes2.dex */
    final class b implements Source {
        static final /* synthetic */ boolean c = false;
        boolean a;
        boolean b;
        private final Buffer e = safedk_Buffer_init_c9449b1820444d37ced900168b184740();
        private final Buffer f = safedk_Buffer_init_c9449b1820444d37ced900168b184740();
        private final long g;

        static {
            Logger.d("OkHttp|SafeDK: Execution> Lokhttp3/hyprmx/internal/http2/Http2Stream$b;-><clinit>()V");
            if (DexBridge.isSDKEnabled("okhttp3")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("okhttp3", "Lokhttp3/hyprmx/internal/http2/Http2Stream$b;-><clinit>()V");
                safedk_Http2Stream$b_clinit_86429feee6198cd416a3a996ef904d4d();
                startTimeStats.stopMeasure("Lokhttp3/hyprmx/internal/http2/Http2Stream$b;-><clinit>()V");
            }
        }

        public static void safedk_Buffer_clear_ec4295697a45b41ae589bf0a8ea27752(Buffer p0) {
            Logger.d("HyprMX|SafeDK: Call> Lokio/hyprmx/Buffer;->clear()V");
            if (DexBridge.isSDKEnabled("com.hyprmx")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.hyprmx", "Lokio/hyprmx/Buffer;->clear()V");
                p0.clear();
                startTimeStats.stopMeasure("Lokio/hyprmx/Buffer;->clear()V");
            }
        }

        public static Buffer safedk_Buffer_init_c9449b1820444d37ced900168b184740() {
            Logger.d("HyprMX|SafeDK: Call> Lokio/hyprmx/Buffer;-><init>()V");
            if (!DexBridge.isSDKEnabled("com.hyprmx")) {
                return null;
            }
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.hyprmx", "Lokio/hyprmx/Buffer;-><init>()V");
            Buffer buffer = new Buffer();
            startTimeStats.stopMeasure("Lokio/hyprmx/Buffer;-><init>()V");
            return buffer;
        }

        public static long safedk_Buffer_read_853397c07ad269a4f69d2a9de2f002ea(Buffer p0, Buffer p1, long p2) {
            Logger.d("HyprMX|SafeDK: Call> Lokio/hyprmx/Buffer;->read(Lokio/hyprmx/Buffer;J)J");
            if (!DexBridge.isSDKEnabled("com.hyprmx")) {
                return 0L;
            }
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.hyprmx", "Lokio/hyprmx/Buffer;->read(Lokio/hyprmx/Buffer;J)J");
            long j = p0.read(p1, p2);
            startTimeStats.stopMeasure("Lokio/hyprmx/Buffer;->read(Lokio/hyprmx/Buffer;J)J");
            return j;
        }

        public static long safedk_Buffer_size_04215fe48114f0560094b4f728012c9a(Buffer p0) {
            Logger.d("HyprMX|SafeDK: Call> Lokio/hyprmx/Buffer;->size()J");
            if (!DexBridge.isSDKEnabled("com.hyprmx")) {
                return 0L;
            }
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.hyprmx", "Lokio/hyprmx/Buffer;->size()J");
            long size = p0.size();
            startTimeStats.stopMeasure("Lokio/hyprmx/Buffer;->size()J");
            return size;
        }

        public static long safedk_Buffer_writeAll_6e9866811ba2bcd919a5fceb73259da3(Buffer p0, Source p1) throws IOException {
            Logger.d("HyprMX|SafeDK: Call> Lokio/hyprmx/Buffer;->writeAll(Lokio/hyprmx/Source;)J");
            if (!DexBridge.isSDKEnabled("com.hyprmx")) {
                return 0L;
            }
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.hyprmx", "Lokio/hyprmx/Buffer;->writeAll(Lokio/hyprmx/Source;)J");
            long jWriteAll = p0.writeAll(p1);
            startTimeStats.stopMeasure("Lokio/hyprmx/Buffer;->writeAll(Lokio/hyprmx/Source;)J");
            return jWriteAll;
        }

        public static long safedk_BufferedSource_read_bc77a9a15807d815db9601a78a2c0b21(BufferedSource p0, Buffer p1, long p2) {
            Logger.d("HyprMX|SafeDK: Call> Lokio/hyprmx/BufferedSource;->read(Lokio/hyprmx/Buffer;J)J");
            if (!DexBridge.isSDKEnabled("com.hyprmx")) {
                return 0L;
            }
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.hyprmx", "Lokio/hyprmx/BufferedSource;->read(Lokio/hyprmx/Buffer;J)J");
            long j = p0.read(p1, p2);
            startTimeStats.stopMeasure("Lokio/hyprmx/BufferedSource;->read(Lokio/hyprmx/Buffer;J)J");
            return j;
        }

        public static void safedk_BufferedSource_skip_97d3ca1051b3f4ed252584a02377f553(BufferedSource p0, long p1) throws IOException {
            Logger.d("HyprMX|SafeDK: Call> Lokio/hyprmx/BufferedSource;->skip(J)V");
            if (DexBridge.isSDKEnabled("com.hyprmx")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.hyprmx", "Lokio/hyprmx/BufferedSource;->skip(J)V");
                p0.skip(p1);
                startTimeStats.stopMeasure("Lokio/hyprmx/BufferedSource;->skip(J)V");
            }
        }

        static void safedk_Http2Stream$b_clinit_86429feee6198cd416a3a996ef904d4d() {
            c = !Http2Stream.class.desiredAssertionStatus();
        }

        b(long j) {
            this.g = j;
        }

        @Override // okio.hyprmx.Source
        public final long read(Buffer sink, long byteCount) throws IOException {
            long jSafedk_Buffer_read_853397c07ad269a4f69d2a9de2f002ea;
            if (byteCount < 0) {
                throw new IllegalArgumentException("byteCount < 0: " + byteCount);
            }
            synchronized (Http2Stream.this) {
                a();
                if (this.a) {
                    throw new IOException("stream closed");
                }
                if (Http2Stream.this.k == null) {
                    if (safedk_Buffer_size_04215fe48114f0560094b4f728012c9a(this.f) == 0) {
                        jSafedk_Buffer_read_853397c07ad269a4f69d2a9de2f002ea = -1;
                    } else {
                        jSafedk_Buffer_read_853397c07ad269a4f69d2a9de2f002ea = safedk_Buffer_read_853397c07ad269a4f69d2a9de2f002ea(this.f, sink, Math.min(byteCount, safedk_Buffer_size_04215fe48114f0560094b4f728012c9a(this.f)));
                        Http2Stream.this.a += jSafedk_Buffer_read_853397c07ad269a4f69d2a9de2f002ea;
                        if (Http2Stream.this.a >= Http2Stream.this.d.m.b() / 2) {
                            Http2Stream.this.d.a(Http2Stream.this.c, Http2Stream.this.a);
                            Http2Stream.this.a = 0L;
                        }
                        synchronized (Http2Stream.this.d) {
                            Http2Stream.this.d.k += jSafedk_Buffer_read_853397c07ad269a4f69d2a9de2f002ea;
                            if (Http2Stream.this.d.k >= Http2Stream.this.d.m.b() / 2) {
                                Http2Stream.this.d.a(0, Http2Stream.this.d.k);
                                Http2Stream.this.d.k = 0L;
                            }
                        }
                    }
                    return jSafedk_Buffer_read_853397c07ad269a4f69d2a9de2f002ea;
                }
                throw new StreamResetException(Http2Stream.this.k);
            }
        }

        private void a() throws IOException {
            Http2Stream.this.i.enter();
            while (safedk_Buffer_size_04215fe48114f0560094b4f728012c9a(this.f) == 0 && !this.b && !this.a && Http2Stream.this.k == null) {
                try {
                    Http2Stream.this.d();
                } catch (Throwable th) {
                    Http2Stream.this.i.b();
                    throw th;
                }
            }
            Http2Stream.this.i.b();
        }

        final void a(BufferedSource bufferedSource, long j) throws IOException {
            boolean z;
            boolean z2;
            if (!c && Thread.holdsLock(Http2Stream.this)) {
                throw new AssertionError();
            }
            while (j > 0) {
                synchronized (Http2Stream.this) {
                    z = this.b;
                    z2 = safedk_Buffer_size_04215fe48114f0560094b4f728012c9a(this.f) + j > this.g;
                }
                if (z2) {
                    safedk_BufferedSource_skip_97d3ca1051b3f4ed252584a02377f553(bufferedSource, j);
                    Http2Stream.this.closeLater(ErrorCode.FLOW_CONTROL_ERROR);
                    return;
                }
                if (z) {
                    safedk_BufferedSource_skip_97d3ca1051b3f4ed252584a02377f553(bufferedSource, j);
                    return;
                }
                long jSafedk_BufferedSource_read_bc77a9a15807d815db9601a78a2c0b21 = safedk_BufferedSource_read_bc77a9a15807d815db9601a78a2c0b21(bufferedSource, this.e, j);
                if (jSafedk_BufferedSource_read_bc77a9a15807d815db9601a78a2c0b21 == -1) {
                    throw new EOFException();
                }
                j -= jSafedk_BufferedSource_read_bc77a9a15807d815db9601a78a2c0b21;
                synchronized (Http2Stream.this) {
                    boolean z3 = safedk_Buffer_size_04215fe48114f0560094b4f728012c9a(this.f) == 0;
                    safedk_Buffer_writeAll_6e9866811ba2bcd919a5fceb73259da3(this.f, this.e);
                    if (z3) {
                        Http2Stream.this.notifyAll();
                    }
                }
            }
        }

        @Override // okio.hyprmx.Source
        public final Timeout timeout() {
            return Http2Stream.this.i;
        }

        @Override // okio.hyprmx.Source, java.io.Closeable, java.lang.AutoCloseable
        public final void close() throws IOException {
            synchronized (Http2Stream.this) {
                this.a = true;
                safedk_Buffer_clear_ec4295697a45b41ae589bf0a8ea27752(this.f);
                Http2Stream.this.notifyAll();
            }
            Http2Stream.this.b();
        }
    }

    final void b() throws IOException {
        boolean z;
        boolean zIsOpen;
        if (!l && Thread.holdsLock(this)) {
            throw new AssertionError();
        }
        synchronized (this) {
            z = !this.g.b && this.g.a && (this.h.b || this.h.a);
            zIsOpen = isOpen();
        }
        if (z) {
            close(ErrorCode.CANCEL);
        } else if (!zIsOpen) {
            this.d.b(this.c);
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    final class a implements Sink {
        static final /* synthetic */ boolean c = false;
        boolean a;
        boolean b;
        private final Buffer e = safedk_Buffer_init_c9449b1820444d37ced900168b184740();

        static {
            Logger.d("OkHttp|SafeDK: Execution> Lokhttp3/hyprmx/internal/http2/Http2Stream$a;-><clinit>()V");
            if (DexBridge.isSDKEnabled("okhttp3")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("okhttp3", "Lokhttp3/hyprmx/internal/http2/Http2Stream$a;-><clinit>()V");
                safedk_Http2Stream$a_clinit_32441157935d7a5611c7f947a81e6445();
                startTimeStats.stopMeasure("Lokhttp3/hyprmx/internal/http2/Http2Stream$a;-><clinit>()V");
            }
        }

        public static Buffer safedk_Buffer_init_c9449b1820444d37ced900168b184740() {
            Logger.d("HyprMX|SafeDK: Call> Lokio/hyprmx/Buffer;-><init>()V");
            if (!DexBridge.isSDKEnabled("com.hyprmx")) {
                return null;
            }
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.hyprmx", "Lokio/hyprmx/Buffer;-><init>()V");
            Buffer buffer = new Buffer();
            startTimeStats.stopMeasure("Lokio/hyprmx/Buffer;-><init>()V");
            return buffer;
        }

        public static long safedk_Buffer_size_04215fe48114f0560094b4f728012c9a(Buffer p0) {
            Logger.d("HyprMX|SafeDK: Call> Lokio/hyprmx/Buffer;->size()J");
            if (!DexBridge.isSDKEnabled("com.hyprmx")) {
                return 0L;
            }
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.hyprmx", "Lokio/hyprmx/Buffer;->size()J");
            long size = p0.size();
            startTimeStats.stopMeasure("Lokio/hyprmx/Buffer;->size()J");
            return size;
        }

        public static void safedk_Buffer_write_459952ca9a03c441e464b8e3f88562ab(Buffer p0, Buffer p1, long p2) {
            Logger.d("HyprMX|SafeDK: Call> Lokio/hyprmx/Buffer;->write(Lokio/hyprmx/Buffer;J)V");
            if (DexBridge.isSDKEnabled("com.hyprmx")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.hyprmx", "Lokio/hyprmx/Buffer;->write(Lokio/hyprmx/Buffer;J)V");
                p0.write(p1, p2);
                startTimeStats.stopMeasure("Lokio/hyprmx/Buffer;->write(Lokio/hyprmx/Buffer;J)V");
            }
        }

        a() {
        }

        static void safedk_Http2Stream$a_clinit_32441157935d7a5611c7f947a81e6445() {
            c = !Http2Stream.class.desiredAssertionStatus();
        }

        @Override // okio.hyprmx.Sink
        public final void write(Buffer source, long byteCount) throws IOException {
            if (!c && Thread.holdsLock(Http2Stream.this)) {
                throw new AssertionError();
            }
            safedk_Buffer_write_459952ca9a03c441e464b8e3f88562ab(this.e, source, byteCount);
            while (safedk_Buffer_size_04215fe48114f0560094b4f728012c9a(this.e) >= PlaybackStateCompat.ACTION_PREPARE) {
                a(false);
            }
        }

        private void a(boolean z) throws IOException {
            long jMin;
            synchronized (Http2Stream.this) {
                Http2Stream.this.j.enter();
                while (Http2Stream.this.b <= 0 && !this.b && !this.a && Http2Stream.this.k == null) {
                    try {
                        Http2Stream.this.d();
                    } catch (Throwable th) {
                        Http2Stream.this.j.b();
                        throw th;
                    }
                }
                Http2Stream.this.j.b();
                Http2Stream.this.c();
                jMin = Math.min(Http2Stream.this.b, safedk_Buffer_size_04215fe48114f0560094b4f728012c9a(this.e));
                Http2Stream.this.b -= jMin;
            }
            Http2Stream.this.j.enter();
            try {
                Http2Stream.this.d.writeData(Http2Stream.this.c, z && jMin == safedk_Buffer_size_04215fe48114f0560094b4f728012c9a(this.e), this.e, jMin);
            } finally {
                Http2Stream.this.j.b();
            }
        }

        @Override // okio.hyprmx.Sink, java.io.Flushable
        public final void flush() throws IOException {
            if (!c && Thread.holdsLock(Http2Stream.this)) {
                throw new AssertionError();
            }
            synchronized (Http2Stream.this) {
                Http2Stream.this.c();
            }
            while (safedk_Buffer_size_04215fe48114f0560094b4f728012c9a(this.e) > 0) {
                a(false);
                Http2Stream.this.d.flush();
            }
        }

        @Override // okio.hyprmx.Sink
        public final Timeout timeout() {
            return Http2Stream.this.j;
        }

        @Override // okio.hyprmx.Sink, java.io.Closeable, java.lang.AutoCloseable
        public final void close() throws IOException {
            if (!c && Thread.holdsLock(Http2Stream.this)) {
                throw new AssertionError();
            }
            synchronized (Http2Stream.this) {
                if (!this.a) {
                    if (!Http2Stream.this.h.b) {
                        if (safedk_Buffer_size_04215fe48114f0560094b4f728012c9a(this.e) > 0) {
                            while (safedk_Buffer_size_04215fe48114f0560094b4f728012c9a(this.e) > 0) {
                                a(true);
                            }
                        } else {
                            Http2Stream.this.d.writeData(Http2Stream.this.c, true, null, 0L);
                        }
                    }
                    synchronized (Http2Stream.this) {
                        this.a = true;
                    }
                    Http2Stream.this.d.flush();
                    Http2Stream.this.b();
                }
            }
        }
    }

    final void a(long j) {
        this.b += j;
        if (j > 0) {
            notifyAll();
        }
    }

    final void c() throws IOException {
        if (this.h.a) {
            throw new IOException("stream closed");
        }
        if (this.h.b) {
            throw new IOException("stream finished");
        }
        if (this.k != null) {
            throw new StreamResetException(this.k);
        }
    }

    final void d() throws InterruptedIOException {
        try {
            wait();
        } catch (InterruptedException e) {
            throw new InterruptedIOException();
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    class c extends AsyncTimeout {
        c() {
        }

        @Override // okio.hyprmx.AsyncTimeout
        protected final void a() {
            Http2Stream.this.closeLater(ErrorCode.CANCEL);
        }

        @Override // okio.hyprmx.AsyncTimeout
        protected final IOException a(IOException iOException) {
            SocketTimeoutException socketTimeoutException = new SocketTimeoutException(be.a.eD);
            if (iOException != null) {
                socketTimeoutException.initCause(iOException);
            }
            return socketTimeoutException;
        }

        public final void b() throws IOException {
            if (exit()) {
                throw a((IOException) null);
            }
        }
    }
}
