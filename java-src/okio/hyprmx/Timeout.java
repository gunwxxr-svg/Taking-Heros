package okio.hyprmx;

import com.my.target.be;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes5.dex */
public class Timeout {
    public static final Timeout NONE = null;
    private boolean a;
    private long b;
    private long c;

    static {
        Logger.d("HyprMX|SafeDK: Execution> Lokio/hyprmx/Timeout;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.hyprmx")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.hyprmx", "Lokio/hyprmx/Timeout;-><clinit>()V");
            safedk_Timeout_clinit_a150a841adb4062c2adabf90e986e52d();
            startTimeStats.stopMeasure("Lokio/hyprmx/Timeout;-><clinit>()V");
        }
    }

    static void safedk_Timeout_clinit_a150a841adb4062c2adabf90e986e52d() {
        NONE = new Timeout() { // from class: okio.hyprmx.Timeout.1
            @Override // okio.hyprmx.Timeout
            public final Timeout timeout(long timeout, TimeUnit unit) {
                return this;
            }

            @Override // okio.hyprmx.Timeout
            public final Timeout deadlineNanoTime(long deadlineNanoTime) {
                return this;
            }

            @Override // okio.hyprmx.Timeout
            public final void throwIfReached() throws IOException {
            }
        };
    }

    public Timeout timeout(long timeout, TimeUnit unit) {
        if (timeout < 0) {
            throw new IllegalArgumentException("timeout < 0: " + timeout);
        }
        if (unit == null) {
            throw new IllegalArgumentException("unit == null");
        }
        this.c = unit.toNanos(timeout);
        return this;
    }

    public long timeoutNanos() {
        return this.c;
    }

    public boolean hasDeadline() {
        return this.a;
    }

    public long deadlineNanoTime() {
        if (this.a) {
            return this.b;
        }
        throw new IllegalStateException("No deadline");
    }

    public Timeout deadlineNanoTime(long deadlineNanoTime) {
        this.a = true;
        this.b = deadlineNanoTime;
        return this;
    }

    public final Timeout deadline(long duration, TimeUnit unit) {
        if (duration <= 0) {
            throw new IllegalArgumentException("duration <= 0: " + duration);
        }
        if (unit == null) {
            throw new IllegalArgumentException("unit == null");
        }
        return deadlineNanoTime(System.nanoTime() + unit.toNanos(duration));
    }

    public Timeout clearTimeout() {
        this.c = 0L;
        return this;
    }

    public Timeout clearDeadline() {
        this.a = false;
        return this;
    }

    public void throwIfReached() throws IOException {
        if (Thread.interrupted()) {
            throw new InterruptedIOException("thread interrupted");
        }
        if (this.a && this.b - System.nanoTime() <= 0) {
            throw new InterruptedIOException("deadline reached");
        }
    }

    public final void waitUntilNotified(Object monitor) throws InterruptedIOException {
        long jNanoTime = 0;
        try {
            boolean zHasDeadline = hasDeadline();
            long jTimeoutNanos = timeoutNanos();
            if (!zHasDeadline && jTimeoutNanos == 0) {
                monitor.wait();
                return;
            }
            long jNanoTime2 = System.nanoTime();
            if (zHasDeadline && jTimeoutNanos != 0) {
                jTimeoutNanos = Math.min(jTimeoutNanos, deadlineNanoTime() - jNanoTime2);
            } else if (zHasDeadline) {
                jTimeoutNanos = deadlineNanoTime() - jNanoTime2;
            }
            if (jTimeoutNanos > 0) {
                long j = jTimeoutNanos / 1000000;
                monitor.wait(j, (int) (jTimeoutNanos - (j * 1000000)));
                jNanoTime = System.nanoTime() - jNanoTime2;
            }
            if (jNanoTime >= jTimeoutNanos) {
                throw new InterruptedIOException(be.a.eD);
            }
        } catch (InterruptedException e) {
            throw new InterruptedIOException("interrupted");
        }
    }
}
