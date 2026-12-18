package okhttp3.internal.http2;

import com.my.target.be;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.io.EOFException;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.SocketTimeoutException;
import java.util.ArrayList;
import java.util.List;
import okio.AsyncTimeout;
import okio.Buffer;
import okio.BufferedSource;
import okio.Sink;
import okio.Source;
import okio.Timeout;

/* JADX INFO: loaded from: classes3.dex */
public final class Http2Stream {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    long bytesLeftInWriteWindow;
    final Http2Connection connection;
    private boolean hasResponseHeaders;
    final int id;
    private final List<Header> requestHeaders;
    private List<Header> responseHeaders;
    final FramingSink sink;
    private final FramingSource source;
    long unacknowledgedBytesRead = 0;
    final StreamTimeout readTimeout = new StreamTimeout();
    final StreamTimeout writeTimeout = new StreamTimeout();
    ErrorCode errorCode = null;

    static {
        Logger.d("OkHttp|SafeDK: Execution> Lokhttp3/internal/http2/Http2Stream;-><clinit>()V");
        if (DexBridge.isSDKEnabled("okhttp3")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("okhttp3", "Lokhttp3/internal/http2/Http2Stream;-><clinit>()V");
            safedk_Http2Stream_clinit_da427dcb1bdb08cd151fa5e27dc78f11();
            startTimeStats.stopMeasure("Lokhttp3/internal/http2/Http2Stream;-><clinit>()V");
        }
    }

    static void safedk_Http2Stream_clinit_da427dcb1bdb08cd151fa5e27dc78f11() {
        $assertionsDisabled = !Http2Stream.class.desiredAssertionStatus();
    }

    Http2Stream(int id, Http2Connection connection, boolean outFinished, boolean inFinished, List<Header> requestHeaders) {
        if (connection == null) {
            throw new NullPointerException("connection == null");
        }
        if (requestHeaders == null) {
            throw new NullPointerException("requestHeaders == null");
        }
        this.id = id;
        this.connection = connection;
        this.bytesLeftInWriteWindow = connection.peerSettings.getInitialWindowSize();
        this.source = new FramingSource(connection.okHttpSettings.getInitialWindowSize());
        this.sink = new FramingSink();
        this.source.finished = inFinished;
        this.sink.finished = outFinished;
        this.requestHeaders = requestHeaders;
    }

    public int getId() {
        return this.id;
    }

    public synchronized boolean isOpen() {
        boolean z = false;
        synchronized (this) {
            if (this.errorCode == null && ((!this.source.finished && !this.source.closed) || ((!this.sink.finished && !this.sink.closed) || !this.hasResponseHeaders))) {
                z = true;
            }
        }
        return z;
    }

    public boolean isLocallyInitiated() {
        boolean streamIsClient = (this.id & 1) == 1;
        return this.connection.client == streamIsClient;
    }

    public Http2Connection getConnection() {
        return this.connection;
    }

    public List<Header> getRequestHeaders() {
        return this.requestHeaders;
    }

    public synchronized List<Header> takeResponseHeaders() throws IOException {
        List<Header> result;
        if (!isLocallyInitiated()) {
            throw new IllegalStateException("servers cannot read response headers");
        }
        this.readTimeout.enter();
        while (this.responseHeaders == null && this.errorCode == null) {
            try {
                waitForIo();
            } catch (Throwable th) {
                this.readTimeout.exitAndThrowIfTimedOut();
                throw th;
            }
        }
        this.readTimeout.exitAndThrowIfTimedOut();
        result = this.responseHeaders;
        if (result != null) {
            this.responseHeaders = null;
        } else {
            throw new StreamResetException(this.errorCode);
        }
        return result;
    }

    public synchronized ErrorCode getErrorCode() {
        return this.errorCode;
    }

    public void sendResponseHeaders(List<Header> responseHeaders, boolean out) throws IOException {
        if (!$assertionsDisabled && Thread.holdsLock(this)) {
            throw new AssertionError();
        }
        if (responseHeaders == null) {
            throw new NullPointerException("responseHeaders == null");
        }
        boolean outFinished = false;
        synchronized (this) {
            this.hasResponseHeaders = true;
            if (!out) {
                this.sink.finished = true;
                outFinished = true;
            }
        }
        this.connection.writeSynReply(this.id, outFinished, responseHeaders);
        if (outFinished) {
            this.connection.flush();
        }
    }

    public Timeout readTimeout() {
        return this.readTimeout;
    }

    public Timeout writeTimeout() {
        return this.writeTimeout;
    }

    public Source getSource() {
        return this.source;
    }

    public Sink getSink() {
        synchronized (this) {
            if (!this.hasResponseHeaders && !isLocallyInitiated()) {
                throw new IllegalStateException("reply before requesting the sink");
            }
        }
        return this.sink;
    }

    public void close(ErrorCode rstStatusCode) throws IOException {
        if (closeInternal(rstStatusCode)) {
            this.connection.writeSynReset(this.id, rstStatusCode);
        }
    }

    public void closeLater(ErrorCode errorCode) {
        if (closeInternal(errorCode)) {
            this.connection.writeSynResetLater(this.id, errorCode);
        }
    }

    private boolean closeInternal(ErrorCode errorCode) {
        if (!$assertionsDisabled && Thread.holdsLock(this)) {
            throw new AssertionError();
        }
        synchronized (this) {
            if (this.errorCode != null) {
                return false;
            }
            if (this.source.finished && this.sink.finished) {
                return false;
            }
            this.errorCode = errorCode;
            notifyAll();
            this.connection.removeStream(this.id);
            return true;
        }
    }

    void receiveHeaders(List<Header> headers) {
        if (!$assertionsDisabled && Thread.holdsLock(this)) {
            throw new AssertionError();
        }
        boolean open = true;
        synchronized (this) {
            this.hasResponseHeaders = true;
            if (this.responseHeaders == null) {
                this.responseHeaders = headers;
                open = isOpen();
                notifyAll();
            } else {
                List<Header> newHeaders = new ArrayList<>();
                newHeaders.addAll(this.responseHeaders);
                newHeaders.add(null);
                newHeaders.addAll(headers);
                this.responseHeaders = newHeaders;
            }
        }
        if (!open) {
            this.connection.removeStream(this.id);
        }
    }

    void receiveData(BufferedSource in, int length) throws IOException {
        if (!$assertionsDisabled && Thread.holdsLock(this)) {
            throw new AssertionError();
        }
        this.source.receive(in, length);
    }

    void receiveFin() {
        boolean open;
        if (!$assertionsDisabled && Thread.holdsLock(this)) {
            throw new AssertionError();
        }
        synchronized (this) {
            this.source.finished = true;
            open = isOpen();
            notifyAll();
        }
        if (!open) {
            this.connection.removeStream(this.id);
        }
    }

    synchronized void receiveRstStream(ErrorCode errorCode) {
        if (this.errorCode == null) {
            this.errorCode = errorCode;
            notifyAll();
        }
    }

    /* JADX INFO: loaded from: classes.dex */
    private final class FramingSource implements Source {
        static final /* synthetic */ boolean $assertionsDisabled = false;
        boolean closed;
        boolean finished;
        private final long maxByteCount;
        private final Buffer receiveBuffer = safedk_Buffer_init_2b02022f691f7beb3b3db23c5e938465();
        private final Buffer readBuffer = safedk_Buffer_init_2b02022f691f7beb3b3db23c5e938465();

        static {
            Logger.d("OkHttp|SafeDK: Execution> Lokhttp3/internal/http2/Http2Stream$FramingSource;-><clinit>()V");
            if (DexBridge.isSDKEnabled("okhttp3")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("okhttp3", "Lokhttp3/internal/http2/Http2Stream$FramingSource;-><clinit>()V");
                safedk_Http2Stream$FramingSource_clinit_1cfa0218c83e78e13220bc7c5cb61907();
                startTimeStats.stopMeasure("Lokhttp3/internal/http2/Http2Stream$FramingSource;-><clinit>()V");
            }
        }

        public static void safedk_Buffer_clear_537d598a6f7e6d3d25691bc98b1755b5(Buffer p0) {
            Logger.d("Okio|SafeDK: Call> Lokio/Buffer;->clear()V");
            if (DexBridge.isSDKEnabled("okio")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("okio", "Lokio/Buffer;->clear()V");
                p0.clear();
                startTimeStats.stopMeasure("Lokio/Buffer;->clear()V");
            }
        }

        public static Buffer safedk_Buffer_init_2b02022f691f7beb3b3db23c5e938465() {
            Logger.d("Okio|SafeDK: Call> Lokio/Buffer;-><init>()V");
            if (!DexBridge.isSDKEnabled("okio")) {
                return null;
            }
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("okio", "Lokio/Buffer;-><init>()V");
            Buffer buffer = new Buffer();
            startTimeStats.stopMeasure("Lokio/Buffer;-><init>()V");
            return buffer;
        }

        public static long safedk_Buffer_read_123f0638343ef2cf5d65478c12c788c7(Buffer p0, Buffer p1, long p2) {
            Logger.d("Okio|SafeDK: Call> Lokio/Buffer;->read(Lokio/Buffer;J)J");
            if (!DexBridge.isSDKEnabled("okio")) {
                return 0L;
            }
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("okio", "Lokio/Buffer;->read(Lokio/Buffer;J)J");
            long j = p0.read(p1, p2);
            startTimeStats.stopMeasure("Lokio/Buffer;->read(Lokio/Buffer;J)J");
            return j;
        }

        public static long safedk_Buffer_size_e353619400440f33f43bc2d37a637cb9(Buffer p0) {
            Logger.d("Okio|SafeDK: Call> Lokio/Buffer;->size()J");
            if (!DexBridge.isSDKEnabled("okio")) {
                return 0L;
            }
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("okio", "Lokio/Buffer;->size()J");
            long size = p0.size();
            startTimeStats.stopMeasure("Lokio/Buffer;->size()J");
            return size;
        }

        public static long safedk_Buffer_writeAll_1d176fdf187ef309f7af4dcf5aeaa7d9(Buffer p0, Source p1) throws IOException {
            Logger.d("Okio|SafeDK: Call> Lokio/Buffer;->writeAll(Lokio/Source;)J");
            if (!DexBridge.isSDKEnabled("okio")) {
                return 0L;
            }
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("okio", "Lokio/Buffer;->writeAll(Lokio/Source;)J");
            long jWriteAll = p0.writeAll(p1);
            startTimeStats.stopMeasure("Lokio/Buffer;->writeAll(Lokio/Source;)J");
            return jWriteAll;
        }

        public static long safedk_BufferedSource_read_31ab0afff1b5ae0d8b9a4165292c296f(BufferedSource p0, Buffer p1, long p2) {
            Logger.d("Okio|SafeDK: Call> Lokio/BufferedSource;->read(Lokio/Buffer;J)J");
            if (!DexBridge.isSDKEnabled("okio")) {
                return 0L;
            }
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("okio", "Lokio/BufferedSource;->read(Lokio/Buffer;J)J");
            long j = p0.read(p1, p2);
            startTimeStats.stopMeasure("Lokio/BufferedSource;->read(Lokio/Buffer;J)J");
            return j;
        }

        public static void safedk_BufferedSource_skip_3d032452306969b3d0f9ff23e3239555(BufferedSource p0, long p1) throws IOException {
            Logger.d("Okio|SafeDK: Call> Lokio/BufferedSource;->skip(J)V");
            if (DexBridge.isSDKEnabled("okio")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("okio", "Lokio/BufferedSource;->skip(J)V");
                p0.skip(p1);
                startTimeStats.stopMeasure("Lokio/BufferedSource;->skip(J)V");
            }
        }

        static void safedk_Http2Stream$FramingSource_clinit_1cfa0218c83e78e13220bc7c5cb61907() {
            $assertionsDisabled = !Http2Stream.class.desiredAssertionStatus();
        }

        FramingSource(long maxByteCount) {
            this.maxByteCount = maxByteCount;
        }

        @Override // okio.Source
        public long read(Buffer sink, long byteCount) throws IOException {
            long read;
            if (byteCount < 0) {
                throw new IllegalArgumentException("byteCount < 0: " + byteCount);
            }
            synchronized (Http2Stream.this) {
                waitUntilReadable();
                checkNotClosed();
                if (safedk_Buffer_size_e353619400440f33f43bc2d37a637cb9(this.readBuffer) == 0) {
                    read = -1;
                } else {
                    read = safedk_Buffer_read_123f0638343ef2cf5d65478c12c788c7(this.readBuffer, sink, Math.min(byteCount, safedk_Buffer_size_e353619400440f33f43bc2d37a637cb9(this.readBuffer)));
                    Http2Stream.this.unacknowledgedBytesRead += read;
                    if (Http2Stream.this.unacknowledgedBytesRead >= Http2Stream.this.connection.okHttpSettings.getInitialWindowSize() / 2) {
                        Http2Stream.this.connection.writeWindowUpdateLater(Http2Stream.this.id, Http2Stream.this.unacknowledgedBytesRead);
                        Http2Stream.this.unacknowledgedBytesRead = 0L;
                    }
                    synchronized (Http2Stream.this.connection) {
                        Http2Stream.this.connection.unacknowledgedBytesRead += read;
                        if (Http2Stream.this.connection.unacknowledgedBytesRead >= Http2Stream.this.connection.okHttpSettings.getInitialWindowSize() / 2) {
                            Http2Stream.this.connection.writeWindowUpdateLater(0, Http2Stream.this.connection.unacknowledgedBytesRead);
                            Http2Stream.this.connection.unacknowledgedBytesRead = 0L;
                        }
                    }
                }
            }
            return read;
        }

        private void waitUntilReadable() throws IOException {
            Http2Stream.this.readTimeout.enter();
            while (safedk_Buffer_size_e353619400440f33f43bc2d37a637cb9(this.readBuffer) == 0 && !this.finished && !this.closed && Http2Stream.this.errorCode == null) {
                try {
                    Http2Stream.this.waitForIo();
                } catch (Throwable th) {
                    Http2Stream.this.readTimeout.exitAndThrowIfTimedOut();
                    throw th;
                }
            }
            Http2Stream.this.readTimeout.exitAndThrowIfTimedOut();
        }

        void receive(BufferedSource in, long byteCount) throws IOException {
            boolean finished;
            boolean flowControlError;
            if (!$assertionsDisabled && Thread.holdsLock(Http2Stream.this)) {
                throw new AssertionError();
            }
            while (byteCount > 0) {
                synchronized (Http2Stream.this) {
                    finished = this.finished;
                    flowControlError = safedk_Buffer_size_e353619400440f33f43bc2d37a637cb9(this.readBuffer) + byteCount > this.maxByteCount;
                }
                if (flowControlError) {
                    safedk_BufferedSource_skip_3d032452306969b3d0f9ff23e3239555(in, byteCount);
                    Http2Stream.this.closeLater(ErrorCode.FLOW_CONTROL_ERROR);
                    return;
                }
                if (finished) {
                    safedk_BufferedSource_skip_3d032452306969b3d0f9ff23e3239555(in, byteCount);
                    return;
                }
                long read = safedk_BufferedSource_read_31ab0afff1b5ae0d8b9a4165292c296f(in, this.receiveBuffer, byteCount);
                if (read == -1) {
                    throw new EOFException();
                }
                byteCount -= read;
                synchronized (Http2Stream.this) {
                    boolean wasEmpty = safedk_Buffer_size_e353619400440f33f43bc2d37a637cb9(this.readBuffer) == 0;
                    safedk_Buffer_writeAll_1d176fdf187ef309f7af4dcf5aeaa7d9(this.readBuffer, this.receiveBuffer);
                    if (wasEmpty) {
                        Http2Stream.this.notifyAll();
                    }
                }
            }
        }

        @Override // okio.Source
        public Timeout timeout() {
            return Http2Stream.this.readTimeout;
        }

        @Override // okio.Source, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            synchronized (Http2Stream.this) {
                this.closed = true;
                safedk_Buffer_clear_537d598a6f7e6d3d25691bc98b1755b5(this.readBuffer);
                Http2Stream.this.notifyAll();
            }
            Http2Stream.this.cancelStreamIfNecessary();
        }

        private void checkNotClosed() throws IOException {
            if (this.closed) {
                throw new IOException("stream closed");
            }
            if (Http2Stream.this.errorCode != null) {
                throw new StreamResetException(Http2Stream.this.errorCode);
            }
        }
    }

    void cancelStreamIfNecessary() throws IOException {
        boolean cancel;
        boolean open;
        if (!$assertionsDisabled && Thread.holdsLock(this)) {
            throw new AssertionError();
        }
        synchronized (this) {
            cancel = !this.source.finished && this.source.closed && (this.sink.finished || this.sink.closed);
            open = isOpen();
        }
        if (cancel) {
            close(ErrorCode.CANCEL);
        } else if (!open) {
            this.connection.removeStream(this.id);
        }
    }

    /* JADX INFO: loaded from: classes.dex */
    final class FramingSink implements Sink {
        static final /* synthetic */ boolean $assertionsDisabled = false;
        private static final long EMIT_BUFFER_SIZE = 16384;
        boolean closed;
        boolean finished;
        private final Buffer sendBuffer = safedk_Buffer_init_2b02022f691f7beb3b3db23c5e938465();

        static {
            Logger.d("OkHttp|SafeDK: Execution> Lokhttp3/internal/http2/Http2Stream$FramingSink;-><clinit>()V");
            if (DexBridge.isSDKEnabled("okhttp3")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("okhttp3", "Lokhttp3/internal/http2/Http2Stream$FramingSink;-><clinit>()V");
                safedk_Http2Stream$FramingSink_clinit_afa8d521cfd1affe192da8fc434effa2();
                startTimeStats.stopMeasure("Lokhttp3/internal/http2/Http2Stream$FramingSink;-><clinit>()V");
            }
        }

        public static Buffer safedk_Buffer_init_2b02022f691f7beb3b3db23c5e938465() {
            Logger.d("Okio|SafeDK: Call> Lokio/Buffer;-><init>()V");
            if (!DexBridge.isSDKEnabled("okio")) {
                return null;
            }
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("okio", "Lokio/Buffer;-><init>()V");
            Buffer buffer = new Buffer();
            startTimeStats.stopMeasure("Lokio/Buffer;-><init>()V");
            return buffer;
        }

        public static long safedk_Buffer_size_e353619400440f33f43bc2d37a637cb9(Buffer p0) {
            Logger.d("Okio|SafeDK: Call> Lokio/Buffer;->size()J");
            if (!DexBridge.isSDKEnabled("okio")) {
                return 0L;
            }
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("okio", "Lokio/Buffer;->size()J");
            long size = p0.size();
            startTimeStats.stopMeasure("Lokio/Buffer;->size()J");
            return size;
        }

        public static void safedk_Buffer_write_bd511896b88b7b49d97246aedcde9b39(Buffer p0, Buffer p1, long p2) {
            Logger.d("Okio|SafeDK: Call> Lokio/Buffer;->write(Lokio/Buffer;J)V");
            if (DexBridge.isSDKEnabled("okio")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("okio", "Lokio/Buffer;->write(Lokio/Buffer;J)V");
                p0.write(p1, p2);
                startTimeStats.stopMeasure("Lokio/Buffer;->write(Lokio/Buffer;J)V");
            }
        }

        FramingSink() {
        }

        static void safedk_Http2Stream$FramingSink_clinit_afa8d521cfd1affe192da8fc434effa2() {
            $assertionsDisabled = !Http2Stream.class.desiredAssertionStatus();
        }

        @Override // okio.Sink
        public void write(Buffer source, long byteCount) throws IOException {
            if (!$assertionsDisabled && Thread.holdsLock(Http2Stream.this)) {
                throw new AssertionError();
            }
            safedk_Buffer_write_bd511896b88b7b49d97246aedcde9b39(this.sendBuffer, source, byteCount);
            while (safedk_Buffer_size_e353619400440f33f43bc2d37a637cb9(this.sendBuffer) >= 16384) {
                emitFrame(false);
            }
        }

        private void emitFrame(boolean outFinished) throws IOException {
            long toWrite;
            synchronized (Http2Stream.this) {
                Http2Stream.this.writeTimeout.enter();
                while (Http2Stream.this.bytesLeftInWriteWindow <= 0 && !this.finished && !this.closed && Http2Stream.this.errorCode == null) {
                    try {
                        Http2Stream.this.waitForIo();
                    } catch (Throwable th) {
                        Http2Stream.this.writeTimeout.exitAndThrowIfTimedOut();
                        throw th;
                    }
                }
                Http2Stream.this.writeTimeout.exitAndThrowIfTimedOut();
                Http2Stream.this.checkOutNotClosed();
                toWrite = Math.min(Http2Stream.this.bytesLeftInWriteWindow, safedk_Buffer_size_e353619400440f33f43bc2d37a637cb9(this.sendBuffer));
                Http2Stream.this.bytesLeftInWriteWindow -= toWrite;
            }
            Http2Stream.this.writeTimeout.enter();
            try {
                Http2Stream.this.connection.writeData(Http2Stream.this.id, outFinished && toWrite == safedk_Buffer_size_e353619400440f33f43bc2d37a637cb9(this.sendBuffer), this.sendBuffer, toWrite);
            } finally {
                Http2Stream.this.writeTimeout.exitAndThrowIfTimedOut();
            }
        }

        @Override // okio.Sink, java.io.Flushable
        public void flush() throws IOException {
            if (!$assertionsDisabled && Thread.holdsLock(Http2Stream.this)) {
                throw new AssertionError();
            }
            synchronized (Http2Stream.this) {
                Http2Stream.this.checkOutNotClosed();
            }
            while (safedk_Buffer_size_e353619400440f33f43bc2d37a637cb9(this.sendBuffer) > 0) {
                emitFrame(false);
                Http2Stream.this.connection.flush();
            }
        }

        @Override // okio.Sink
        public Timeout timeout() {
            return Http2Stream.this.writeTimeout;
        }

        @Override // okio.Sink, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            if (!$assertionsDisabled && Thread.holdsLock(Http2Stream.this)) {
                throw new AssertionError();
            }
            synchronized (Http2Stream.this) {
                if (!this.closed) {
                    if (!Http2Stream.this.sink.finished) {
                        if (safedk_Buffer_size_e353619400440f33f43bc2d37a637cb9(this.sendBuffer) > 0) {
                            while (safedk_Buffer_size_e353619400440f33f43bc2d37a637cb9(this.sendBuffer) > 0) {
                                emitFrame(true);
                            }
                        } else {
                            Http2Stream.this.connection.writeData(Http2Stream.this.id, true, null, 0L);
                        }
                    }
                    synchronized (Http2Stream.this) {
                        this.closed = true;
                    }
                    Http2Stream.this.connection.flush();
                    Http2Stream.this.cancelStreamIfNecessary();
                }
            }
        }
    }

    void addBytesToWriteWindow(long delta) {
        this.bytesLeftInWriteWindow += delta;
        if (delta > 0) {
            notifyAll();
        }
    }

    void checkOutNotClosed() throws IOException {
        if (this.sink.closed) {
            throw new IOException("stream closed");
        }
        if (this.sink.finished) {
            throw new IOException("stream finished");
        }
        if (this.errorCode != null) {
            throw new StreamResetException(this.errorCode);
        }
    }

    void waitForIo() throws InterruptedIOException {
        try {
            wait();
        } catch (InterruptedException e) {
            throw new InterruptedIOException();
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    class StreamTimeout extends AsyncTimeout {
        StreamTimeout() {
        }

        @Override // okio.AsyncTimeout
        protected void timedOut() {
            Http2Stream.this.closeLater(ErrorCode.CANCEL);
        }

        @Override // okio.AsyncTimeout
        protected IOException newTimeoutException(IOException cause) {
            SocketTimeoutException socketTimeoutException = new SocketTimeoutException(be.a.eD);
            if (cause != null) {
                socketTimeoutException.initCause(cause);
            }
            return socketTimeoutException;
        }

        public void exitAndThrowIfTimedOut() throws IOException {
            if (exit()) {
                throw newTimeoutException(null);
            }
        }
    }
}
