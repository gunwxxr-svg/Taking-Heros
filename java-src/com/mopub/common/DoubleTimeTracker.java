package com.mopub.common;

import android.os.SystemClock;
import android.support.annotation.NonNull;
import com.mopub.common.logging.MoPubLog;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes2.dex */
public class DoubleTimeTracker {
    private long interval;

    @NonNull
    private final Clock mClock;
    private long startedTimestamp;

    @NonNull
    private volatile State state;

    public interface Clock {
        long elapsedRealTime();
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX INFO: loaded from: classes4.dex */
    private static final class State {
        private static final /* synthetic */ State[] $VALUES = null;
        public static final State PAUSED = null;
        public static final State STARTED = null;

        static {
            Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/common/DoubleTimeTracker$State;-><clinit>()V");
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mopub", "Lcom/mopub/common/DoubleTimeTracker$State;-><clinit>()V");
            safedk_DoubleTimeTracker$State_clinit_8c330246c97e656154241892e36328ab();
            startTimeStats.stopMeasure("Lcom/mopub/common/DoubleTimeTracker$State;-><clinit>()V");
        }

        private State(String str, int i) {
            super(str, i);
        }

        static void safedk_DoubleTimeTracker$State_clinit_8c330246c97e656154241892e36328ab() {
            STARTED = new State("STARTED", 0);
            PAUSED = new State("PAUSED", 1);
            $VALUES = new State[]{STARTED, PAUSED};
        }

        public static State valueOf(String name) {
            return (State) Enum.valueOf(State.class, name);
        }

        public static State[] values() {
            return (State[]) $VALUES.clone();
        }
    }

    public DoubleTimeTracker() {
        this(new SystemClockClock());
    }

    @VisibleForTesting
    public DoubleTimeTracker(@NonNull Clock clock) {
        this.mClock = clock;
        this.state = State.PAUSED;
    }

    public synchronized void start() {
        if (this.state == State.STARTED) {
            MoPubLog.v("DoubleTimeTracker already started.");
        } else {
            this.state = State.STARTED;
            this.startedTimestamp = this.mClock.elapsedRealTime();
        }
    }

    public synchronized void pause() {
        if (this.state == State.PAUSED) {
            MoPubLog.v("DoubleTimeTracker already paused.");
        } else {
            this.interval += computeIntervalDiff();
            this.startedTimestamp = 0L;
            this.state = State.PAUSED;
        }
    }

    public synchronized double getInterval() {
        return this.interval + computeIntervalDiff();
    }

    private synchronized long computeIntervalDiff() {
        return this.state == State.PAUSED ? 0L : this.mClock.elapsedRealTime() - this.startedTimestamp;
    }

    /* JADX INFO: loaded from: classes.dex */
    private static class SystemClockClock implements Clock {
        private SystemClockClock() {
        }

        @Override // com.mopub.common.DoubleTimeTracker.Clock
        public long elapsedRealTime() {
            return SystemClock.elapsedRealtime();
        }
    }
}
