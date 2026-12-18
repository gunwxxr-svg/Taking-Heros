package okio.hyprmx;

import java.io.IOException;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes3.dex */
public class ForwardingTimeout extends Timeout {
    private Timeout a;

    public ForwardingTimeout(Timeout delegate) {
        if (delegate == null) {
            throw new IllegalArgumentException("delegate == null");
        }
        this.a = delegate;
    }

    public final Timeout delegate() {
        return this.a;
    }

    public final ForwardingTimeout setDelegate(Timeout delegate) {
        if (delegate == null) {
            throw new IllegalArgumentException("delegate == null");
        }
        this.a = delegate;
        return this;
    }

    @Override // okio.hyprmx.Timeout
    public Timeout timeout(long timeout, TimeUnit unit) {
        return this.a.timeout(timeout, unit);
    }

    @Override // okio.hyprmx.Timeout
    public long timeoutNanos() {
        return this.a.timeoutNanos();
    }

    @Override // okio.hyprmx.Timeout
    public boolean hasDeadline() {
        return this.a.hasDeadline();
    }

    @Override // okio.hyprmx.Timeout
    public long deadlineNanoTime() {
        return this.a.deadlineNanoTime();
    }

    @Override // okio.hyprmx.Timeout
    public Timeout deadlineNanoTime(long deadlineNanoTime) {
        return this.a.deadlineNanoTime(deadlineNanoTime);
    }

    @Override // okio.hyprmx.Timeout
    public Timeout clearTimeout() {
        return this.a.clearTimeout();
    }

    @Override // okio.hyprmx.Timeout
    public Timeout clearDeadline() {
        return this.a.clearDeadline();
    }

    @Override // okio.hyprmx.Timeout
    public void throwIfReached() throws IOException {
        this.a.throwIfReached();
    }
}
