package okio.hyprmx;

import com.my.target.be;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.HyprMXFilesBridge;
import com.safedk.android.internal.partials.HyprMXNetworkBridge;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.Socket;
import java.net.SocketTimeoutException;
import java.nio.file.OpenOption;
import java.nio.file.Path;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.annotation.Nullable;
import org.codehaus.mojo.animal_sniffer.IgnoreJRERequirement;

/* JADX INFO: loaded from: classes5.dex */
public final class Okio {
    static final Logger a = null;

    static {
        com.safedk.android.utils.Logger.d("HyprMX|SafeDK: Execution> Lokio/hyprmx/Okio;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.hyprmx")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.hyprmx", "Lokio/hyprmx/Okio;-><clinit>()V");
            safedk_Okio_clinit_c6932e783675702d42241afddf15d4e4();
            startTimeStats.stopMeasure("Lokio/hyprmx/Okio;-><clinit>()V");
        }
    }

    static void safedk_Okio_clinit_c6932e783675702d42241afddf15d4e4() {
        a = Logger.getLogger(Okio.class.getName());
    }

    private Okio() {
    }

    public static BufferedSource buffer(Source source) {
        return new c(source);
    }

    public static BufferedSink buffer(Sink sink) {
        return new b(sink);
    }

    public static Sink sink(OutputStream out) {
        return a(out, new Timeout());
    }

    private static Sink a(final OutputStream outputStream, final Timeout timeout) {
        if (outputStream == null) {
            throw new IllegalArgumentException("out == null");
        }
        if (timeout == null) {
            throw new IllegalArgumentException("timeout == null");
        }
        return new Sink() { // from class: okio.hyprmx.Okio.1
            @Override // okio.hyprmx.Sink
            public final void write(Buffer source, long byteCount) throws IOException {
                g.a(source.b, 0L, byteCount);
                while (byteCount > 0) {
                    timeout.throwIfReached();
                    d dVar = source.a;
                    int iMin = (int) Math.min(byteCount, dVar.c - dVar.b);
                    outputStream.write(dVar.a, dVar.b, iMin);
                    dVar.b += iMin;
                    byteCount -= (long) iMin;
                    source.b -= (long) iMin;
                    if (dVar.b == dVar.c) {
                        source.a = dVar.a();
                        e.a(dVar);
                    }
                }
            }

            @Override // okio.hyprmx.Sink, java.io.Flushable
            public final void flush() throws IOException {
                outputStream.flush();
            }

            @Override // okio.hyprmx.Sink, java.io.Closeable, java.lang.AutoCloseable
            public final void close() throws IOException {
                outputStream.close();
            }

            @Override // okio.hyprmx.Sink
            public final Timeout timeout() {
                return timeout;
            }

            public final String toString() {
                return "sink(" + outputStream + ")";
            }
        };
    }

    public static Sink sink(Socket socket) throws IOException {
        if (socket == null) {
            throw new IllegalArgumentException("socket == null");
        }
        AsyncTimeout asyncTimeoutA = a(socket);
        return asyncTimeoutA.sink(a(HyprMXNetworkBridge.socketGetOutputStream(socket), asyncTimeoutA));
    }

    public static Source source(InputStream in) {
        return a(in, new Timeout());
    }

    private static Source a(final InputStream inputStream, final Timeout timeout) {
        if (inputStream == null) {
            throw new IllegalArgumentException("in == null");
        }
        if (timeout == null) {
            throw new IllegalArgumentException("timeout == null");
        }
        return new Source() { // from class: okio.hyprmx.Okio.2
            @Override // okio.hyprmx.Source
            public final long read(Buffer sink, long byteCount) throws IOException {
                if (byteCount < 0) {
                    throw new IllegalArgumentException("byteCount < 0: " + byteCount);
                }
                if (byteCount == 0) {
                    return 0L;
                }
                try {
                    timeout.throwIfReached();
                    d dVarA = sink.a(1);
                    int i = inputStream.read(dVarA.a, dVarA.c, (int) Math.min(byteCount, 8192 - dVarA.c));
                    if (i == -1) {
                        return -1L;
                    }
                    dVarA.c += i;
                    sink.b += (long) i;
                    return i;
                } catch (AssertionError e) {
                    if (Okio.a(e)) {
                        throw new IOException(e);
                    }
                    throw e;
                }
            }

            @Override // okio.hyprmx.Source, java.io.Closeable, java.lang.AutoCloseable
            public final void close() throws IOException {
                inputStream.close();
            }

            @Override // okio.hyprmx.Source
            public final Timeout timeout() {
                return timeout;
            }

            public final String toString() {
                return "source(" + inputStream + ")";
            }
        };
    }

    public static Source source(File file) throws FileNotFoundException {
        if (file == null) {
            throw new IllegalArgumentException("file == null");
        }
        return source(HyprMXFilesBridge.fileInputStreamCtor(file));
    }

    @IgnoreJRERequirement
    public static Source source(Path path, OpenOption... options) throws IOException {
        if (path == null) {
            throw new IllegalArgumentException("path == null");
        }
        return source(HyprMXFilesBridge.filesNewInputStream(path, options));
    }

    public static Sink sink(File file) throws FileNotFoundException {
        if (file == null) {
            throw new IllegalArgumentException("file == null");
        }
        return sink(HyprMXFilesBridge.fileOutputStreamCtor(file));
    }

    public static Sink appendingSink(File file) throws FileNotFoundException {
        if (file == null) {
            throw new IllegalArgumentException("file == null");
        }
        return sink(HyprMXFilesBridge.fileOutputStreamCtor(file, true));
    }

    @IgnoreJRERequirement
    public static Sink sink(Path path, OpenOption... options) throws IOException {
        if (path == null) {
            throw new IllegalArgumentException("path == null");
        }
        return sink(HyprMXFilesBridge.filesNewOutputStream(path, options));
    }

    public static Sink blackhole() {
        return new Sink() { // from class: okio.hyprmx.Okio.3
            @Override // okio.hyprmx.Sink
            public final void write(Buffer source, long byteCount) throws IOException {
                source.skip(byteCount);
            }

            @Override // okio.hyprmx.Sink, java.io.Flushable
            public final void flush() throws IOException {
            }

            @Override // okio.hyprmx.Sink
            public final Timeout timeout() {
                return Timeout.NONE;
            }

            @Override // okio.hyprmx.Sink, java.io.Closeable, java.lang.AutoCloseable
            public final void close() throws IOException {
            }
        };
    }

    public static Source source(Socket socket) throws IOException {
        if (socket == null) {
            throw new IllegalArgumentException("socket == null");
        }
        AsyncTimeout asyncTimeoutA = a(socket);
        return asyncTimeoutA.source(a(HyprMXNetworkBridge.socketGetInputStream(socket), asyncTimeoutA));
    }

    private static AsyncTimeout a(final Socket socket) {
        return new AsyncTimeout() { // from class: okio.hyprmx.Okio.4
            @Override // okio.hyprmx.AsyncTimeout
            protected final IOException a(@Nullable IOException iOException) {
                SocketTimeoutException socketTimeoutException = new SocketTimeoutException(be.a.eD);
                if (iOException != null) {
                    socketTimeoutException.initCause(iOException);
                }
                return socketTimeoutException;
            }

            @Override // okio.hyprmx.AsyncTimeout
            protected final void a() {
                try {
                    socket.close();
                } catch (AssertionError e) {
                    if (Okio.a(e)) {
                        Okio.a.log(Level.WARNING, "Failed to close timed out socket " + socket, (Throwable) e);
                        return;
                    }
                    throw e;
                } catch (Exception e2) {
                    Okio.a.log(Level.WARNING, "Failed to close timed out socket " + socket, (Throwable) e2);
                }
            }
        };
    }

    static boolean a(AssertionError assertionError) {
        return (assertionError.getCause() == null || assertionError.getMessage() == null || !assertionError.getMessage().contains("getsockname failed")) ? false : true;
    }
}
