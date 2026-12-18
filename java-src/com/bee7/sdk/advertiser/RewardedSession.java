package com.bee7.sdk.advertiser;

import com.bee7.sdk.common.util.Assert;
import com.ironsource.sdk.constants.Constants;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes4.dex */
final class RewardedSession {
    private static final String TAG = null;
    private boolean firstRun;
    private long sessionTime;
    private long startTime;
    private State state;
    private int totalPoints;

    static {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/sdk/advertiser/RewardedSession;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.bee7")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.bee7", "Lcom/bee7/sdk/advertiser/RewardedSession;-><clinit>()V");
            safedk_RewardedSession_clinit_2e3a410693f451db0df6bd5f372febc7();
            startTimeStats.stopMeasure("Lcom/bee7/sdk/advertiser/RewardedSession;-><clinit>()V");
        }
    }

    static void safedk_RewardedSession_clinit_2e3a410693f451db0df6bd5f372febc7() {
        TAG = RewardedSession.class.getName();
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    private static final class State {
        private static final /* synthetic */ State[] $VALUES = null;
        public static final State PAUSED = null;
        public static final State RUNNING = null;
        public static final State STOPPED = null;

        static {
            Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/sdk/advertiser/RewardedSession$State;-><clinit>()V");
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.bee7", "Lcom/bee7/sdk/advertiser/RewardedSession$State;-><clinit>()V");
            safedk_RewardedSession$State_clinit_60902580d6111c8268b7d2047a9afcfd();
            startTimeStats.stopMeasure("Lcom/bee7/sdk/advertiser/RewardedSession$State;-><clinit>()V");
        }

        private State(String str, int i) {
            super(str, i);
        }

        public static State valueOf(String name) {
            return (State) Enum.valueOf(State.class, name);
        }

        public static State[] values() {
            return (State[]) $VALUES.clone();
        }

        static void safedk_RewardedSession$State_clinit_60902580d6111c8268b7d2047a9afcfd() {
            STOPPED = new State("STOPPED", 0);
            RUNNING = new State("RUNNING", 1);
            PAUSED = new State("PAUSED", 2);
            $VALUES = new State[]{STOPPED, RUNNING, PAUSED};
        }

        public State startOrResume() {
            Assert.state(this == STOPPED || this == PAUSED, "Must be " + STOPPED + " or " + PAUSED);
            return RUNNING;
        }

        public State startForFirstRun() {
            Assert.state(this == STOPPED, "Must be " + STOPPED);
            return RUNNING;
        }

        public State pause() {
            Assert.state(this == RUNNING, "Must be " + RUNNING);
            return PAUSED;
        }

        public State end() {
            Assert.state(this == RUNNING || this == PAUSED, "Must be " + RUNNING + " or " + PAUSED);
            return STOPPED;
        }
    }

    public RewardedSession() {
        this.state = State.STOPPED;
        this.firstRun = false;
    }

    public RewardedSession(RewardedSession session) {
        this(session.getTotalPoints(), session.getSessionTime(), false);
    }

    public RewardedSession(int totalPoints, long sessionTime, boolean firstRun) {
        this.state = State.STOPPED;
        this.firstRun = false;
        Assert.isTrue(totalPoints >= 0, "totalPoints must be >= 0");
        Assert.isTrue(sessionTime >= 0, "sessionTime must be >= 0");
        this.totalPoints = totalPoints;
        this.sessionTime = sessionTime;
        this.firstRun = firstRun;
    }

    public boolean startOrResume() {
        if (this.state == State.RUNNING) {
            return false;
        }
        this.state = this.state.startOrResume();
        this.startTime = System.currentTimeMillis();
        return true;
    }

    public boolean startForFirstRun() {
        if (this.state == State.RUNNING) {
            return false;
        }
        this.firstRun = true;
        this.state = this.state.startForFirstRun();
        this.startTime = System.currentTimeMillis();
        return true;
    }

    public boolean pause() {
        if (this.state != State.RUNNING) {
            return false;
        }
        this.state = this.state.pause();
        long time = System.currentTimeMillis();
        long diff = time - this.startTime;
        if (diff < 0) {
            com.bee7.sdk.common.util.Logger.debug(TAG, "Local time has been changed to back", new Object[0]);
            return false;
        }
        this.sessionTime += diff;
        return true;
    }

    public void end(int points) throws RewardedSessionException {
        Assert.isTrue(points >= 0, "points must be >= 0");
        if (this.state == State.STOPPED) {
            throw new RewardedSessionException(getSessionTime() == 0 ? "Cannot end non-started session" : "Cannot end already ended session");
        }
        this.totalPoints += points;
        this.sessionTime = 0L;
        this.state = this.state.end();
        this.firstRun = false;
    }

    public boolean isInProgress() {
        return this.state != State.STOPPED;
    }

    public boolean inFirstRun() {
        return this.firstRun;
    }

    public int getTotalPoints() {
        return this.totalPoints;
    }

    public long getSessionTime() {
        Assert.state(this.state != State.RUNNING, "Session must be paused or ended");
        return this.sessionTime;
    }

    public String toString() {
        return "RewardedSession [totalPoints=" + this.totalPoints + ", startTime=" + this.startTime + ", sessionTime=" + this.sessionTime + ", state=" + this.state + ", firstRun=" + this.firstRun + Constants.RequestParameters.RIGHT_BRACKETS;
    }
}
