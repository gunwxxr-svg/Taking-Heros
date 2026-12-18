package okio.hyprmx;

import android.support.v4.media.session.PlaybackStateCompat;
import com.my.target.be;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.HyprMXThreadBridge;
import com.safedk.android.utils.Logger;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.concurrent.TimeUnit;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes.dex */
public class AsyncTimeout extends Timeout {
    private static final long a = 0;

    @Nullable
    static AsyncTimeout b;
    private static final long c = 0;
    private boolean d;

    @Nullable
    private AsyncTimeout e;
    private long f;

    static {
        Logger.d("HyprMX|SafeDK: Execution> Lokio/hyprmx/AsyncTimeout;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.hyprmx")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.hyprmx", "Lokio/hyprmx/AsyncTimeout;-><clinit>()V");
            safedk_AsyncTimeout_clinit_e02edabf0440d22725a19774b9976c93();
            startTimeStats.stopMeasure("Lokio/hyprmx/AsyncTimeout;-><clinit>()V");
        }
    }

    static void safedk_AsyncTimeout_clinit_e02edabf0440d22725a19774b9976c93() {
        a = TimeUnit.SECONDS.toMillis(60L);
        c = TimeUnit.MILLISECONDS.toNanos(a);
    }

    public final void enter() {
        if (this.d) {
            throw new IllegalStateException("Unbalanced enter/exit");
        }
        long jTimeoutNanos = timeoutNanos();
        boolean zHasDeadline = hasDeadline();
        if (jTimeoutNanos != 0 || zHasDeadline) {
            this.d = true;
            a(this, jTimeoutNanos, zHasDeadline);
        }
    }

    private static synchronized void a(AsyncTimeout asyncTimeout, long j, boolean z) {
        if (b == null) {
            b = new AsyncTimeout();
            HyprMXThreadBridge.threadStart(new a());
        }
        long jNanoTime = System.nanoTime();
        if (j != 0 && z) {
            asyncTimeout.f = Math.min(j, asyncTimeout.deadlineNanoTime() - jNanoTime) + jNanoTime;
        } else if (j != 0) {
            asyncTimeout.f = jNanoTime + j;
        } else if (z) {
            asyncTimeout.f = asyncTimeout.deadlineNanoTime();
        } else {
            throw new AssertionError();
        }
        long j2 = asyncTimeout.f - jNanoTime;
        AsyncTimeout asyncTimeout2 = b;
        while (asyncTimeout2.e != null && j2 >= asyncTimeout2.e.f - jNanoTime) {
            asyncTimeout2 = asyncTimeout2.e;
        }
        asyncTimeout.e = asyncTimeout2.e;
        asyncTimeout2.e = asyncTimeout;
        if (asyncTimeout2 == b) {
            AsyncTimeout.class.notify();
        }
    }

    public final boolean exit() {
        if (!this.d) {
            return false;
        }
        this.d = false;
        return a(this);
    }

    private static synchronized boolean a(AsyncTimeout asyncTimeout) {
        boolean z;
        for (AsyncTimeout asyncTimeout2 = b; asyncTimeout2 != null; asyncTimeout2 = asyncTimeout2.e) {
            if (asyncTimeout2.e == asyncTimeout) {
                asyncTimeout2.e = asyncTimeout.e;
                asyncTimeout.e = null;
                z = false;
            }
        }
        z = true;
        return z;
    }

    protected void a() {
    }

    public final Sink sink(final Sink sink) {
        return new Sink() { // from class: okio.hyprmx.AsyncTimeout.1
            @Override // okio.hyprmx.Sink
            public final void write(Buffer source, long byteCount) throws IOException {
                g.a(source.b, 0L, byteCount);
                while (byteCount > 0) {
                    d dVar = source.a;
                    long j = 0;
                    while (j < PlaybackStateCompat.ACTION_PREPARE_FROM_SEARCH) {
                        j += (long) (source.a.c - source.a.b);
                        if (j >= byteCount) {
                            j = byteCount;
                            break;
                        }
                    }
                    AsyncTimeout.this.enter();
                    try {
                        try {
                            sink.write(source, j);
                            byteCount -= j;
                            AsyncTimeout.this.a(true);
                        } catch (IOException e) {
                            throw AsyncTimeout.this.b(e);
                        }
                    } catch (Throwable th) {
                        AsyncTimeout.this.a(false);
                        throw th;
                    }
                }
            }

            @Override // okio.hyprmx.Sink, java.io.Flushable
            public final void flush() throws IOException {
                AsyncTimeout.this.enter();
                try {
                    try {
                        sink.flush();
                        AsyncTimeout.this.a(true);
                    } catch (IOException e) {
                        throw AsyncTimeout.this.b(e);
                    }
                } catch (Throwable th) {
                    AsyncTimeout.this.a(false);
                    throw th;
                }
            }

            @Override // okio.hyprmx.Sink, java.io.Closeable, java.lang.AutoCloseable
            public final void close() throws IOException {
                AsyncTimeout.this.enter();
                try {
                    try {
                        sink.close();
                        AsyncTimeout.this.a(true);
                    } catch (IOException e) {
                        throw AsyncTimeout.this.b(e);
                    }
                } catch (Throwable th) {
                    AsyncTimeout.this.a(false);
                    throw th;
                }
            }

            @Override // okio.hyprmx.Sink
            public final Timeout timeout() {
                return AsyncTimeout.this;
            }

            public final String toString() {
                return "AsyncTimeout.sink(" + sink + ")";
            }
        };
    }

    public final Source source(final Source source) {
        return new Source() { // from class: okio.hyprmx.AsyncTimeout.2
            @Override // okio.hyprmx.Source
            public final long read(Buffer sink, long byteCount) throws IOException {
                AsyncTimeout.this.enter();
                try {
                    try {
                        long j = source.read(sink, byteCount);
                        AsyncTimeout.this.a(true);
                        return j;
                    } catch (IOException e) {
                        throw AsyncTimeout.this.b(e);
                    }
                } catch (Throwable th) {
                    AsyncTimeout.this.a(false);
                    throw th;
                }
            }

            @Override // okio.hyprmx.Source, java.io.Closeable, java.lang.AutoCloseable
            public final void close() throws IOException {
                try {
                    try {
                        source.close();
                        AsyncTimeout.this.a(true);
                    } catch (IOException e) {
                        throw AsyncTimeout.this.b(e);
                    }
                } catch (Throwable th) {
                    AsyncTimeout.this.a(false);
                    throw th;
                }
            }

            @Override // okio.hyprmx.Source
            public final Timeout timeout() {
                return AsyncTimeout.this;
            }

            public final String toString() {
                return "AsyncTimeout.source(" + source + ")";
            }
        };
    }

    final void a(boolean z) throws IOException {
        if (exit() && z) {
            throw a((IOException) null);
        }
    }

    final IOException b(IOException iOException) throws IOException {
        return !exit() ? iOException : a(iOException);
    }

    protected IOException a(@Nullable IOException iOException) {
        InterruptedIOException interruptedIOException = new InterruptedIOException(be.a.eD);
        if (iOException != null) {
            interruptedIOException.initCause(iOException);
        }
        return interruptedIOException;
    }

    /* JADX INFO: loaded from: classes4.dex */
    private static final class a extends Thread {
        a() {
            super("Okio Watchdog");
            setDaemon(true);
        }

        /* JADX WARN: Code restructure failed: missing block: B:19:0x001a, code lost:
        
            r0.a();
         */
        @Override // java.lang.Thread, java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void run() {
            /*
                r3 = this;
            L0:
                java.lang.Class<okio.hyprmx.AsyncTimeout> r1 = okio.hyprmx.AsyncTimeout.class
                monitor-enter(r1)     // Catch: java.lang.InterruptedException -> Le
                okio.hyprmx.AsyncTimeout r0 = okio.hyprmx.AsyncTimeout.c()     // Catch: java.lang.Throwable -> Lb
                if (r0 != 0) goto L10
                monitor-exit(r1)     // Catch: java.lang.Throwable -> Lb
                goto L0
            Lb:
                r0 = move-exception
                monitor-exit(r1)     // Catch: java.lang.Throwable -> Lb
                throw r0     // Catch: java.lang.InterruptedException -> Le
            Le:
                r0 = move-exception
                goto L0
            L10:
                okio.hyprmx.AsyncTimeout r2 = okio.hyprmx.AsyncTimeout.b     // Catch: java.lang.Throwable -> Lb
                if (r0 != r2) goto L19
                r0 = 0
                okio.hyprmx.AsyncTimeout.b = r0     // Catch: java.lang.Throwable -> Lb
                monitor-exit(r1)     // Catch: java.lang.Throwable -> Lb
                return
            L19:
                monitor-exit(r1)     // Catch: java.lang.Throwable -> Lb
                r0.a()     // Catch: java.lang.InterruptedException -> Le
                goto L0
            */
            throw new UnsupportedOperationException("Method not decompiled: okio.hyprmx.AsyncTimeout.a.run():void");
        }
    }

    @Nullable
    static AsyncTimeout c() throws InterruptedException {
        AsyncTimeout asyncTimeout = b.e;
        if (asyncTimeout == null) {
            long jNanoTime = System.nanoTime();
            AsyncTimeout.class.wait(a);
            if (b.e != null || System.nanoTime() - jNanoTime < c) {
                return null;
            }
            return b;
        }
        long jNanoTime2 = asyncTimeout.f - System.nanoTime();
        if (jNanoTime2 > 0) {
            long j = jNanoTime2 / 1000000;
            AsyncTimeout.class.wait(j, (int) (jNanoTime2 - (1000000 * j)));
            return null;
        }
        b.e = asyncTimeout.e;
        asyncTimeout.e = null;
        return asyncTimeout;
    }
}
