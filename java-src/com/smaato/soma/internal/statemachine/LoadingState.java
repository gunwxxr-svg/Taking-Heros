package com.smaato.soma.internal.statemachine;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import com.smaato.soma.debug.DebugCategory;
import com.smaato.soma.debug.Debugger;
import com.smaato.soma.debug.LogMessage;
import com.smaato.soma.internal.utilities.Controller;

/* JADX INFO: loaded from: classes3.dex */
public class LoadingState {
    private LoadingStateDelegate mStatesDelegate = null;
    private State mCurrentState = State.STATE_IDLE;
    private boolean mLoggingEnabled = false;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    public static final class State {
        private static final /* synthetic */ State[] $VALUES = null;
        public static final State STATE_BANNERLOADING = null;
        public static final State STATE_BLOCKED = null;
        public static final State STATE_IDLE = null;
        public static final State STATE_XMLLOADING = null;

        static {
            Logger.d("SmaatoSOMASDK|SafeDK: Execution> Lcom/smaato/soma/internal/statemachine/LoadingState$State;-><clinit>()V");
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/internal/statemachine/LoadingState$State;-><clinit>()V");
            safedk_LoadingState$State_clinit_82631bca88b0998fd8bf970570255abd();
            startTimeStats.stopMeasure("Lcom/smaato/soma/internal/statemachine/LoadingState$State;-><clinit>()V");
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

        static void safedk_LoadingState$State_clinit_82631bca88b0998fd8bf970570255abd() {
            STATE_IDLE = new State("STATE_IDLE", 0);
            STATE_XMLLOADING = new State("STATE_XMLLOADING", 1);
            STATE_BLOCKED = new State("STATE_BLOCKED", 2);
            STATE_BANNERLOADING = new State("STATE_BANNERLOADING", 3);
            $VALUES = new State[]{STATE_IDLE, STATE_XMLLOADING, STATE_BLOCKED, STATE_BANNERLOADING};
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX INFO: loaded from: classes4.dex */
    private static final class Transition {
        private static final /* synthetic */ Transition[] $VALUES = null;
        public static final Transition TRANSITION_BLOCKLOADING = null;
        public static final Transition TRANSITION_ERRORLOADING = null;
        public static final Transition TRANSITION_FINISHLOADING = null;
        public static final Transition TRANSITION_LOADBANNER = null;
        public static final Transition TRANSITION_LOADXML = null;
        public static final Transition TRANSITION_UNBLOCKLOADING = null;

        static {
            Logger.d("SmaatoSOMASDK|SafeDK: Execution> Lcom/smaato/soma/internal/statemachine/LoadingState$Transition;-><clinit>()V");
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/internal/statemachine/LoadingState$Transition;-><clinit>()V");
            safedk_LoadingState$Transition_clinit_7d173d78246db698b7712a8685b75940();
            startTimeStats.stopMeasure("Lcom/smaato/soma/internal/statemachine/LoadingState$Transition;-><clinit>()V");
        }

        private Transition(String str, int i) {
            super(str, i);
        }

        public static Transition valueOf(String name) {
            return (Transition) Enum.valueOf(Transition.class, name);
        }

        public static Transition[] values() {
            return (Transition[]) $VALUES.clone();
        }

        static void safedk_LoadingState$Transition_clinit_7d173d78246db698b7712a8685b75940() {
            TRANSITION_LOADXML = new Transition("TRANSITION_LOADXML", 0);
            TRANSITION_LOADBANNER = new Transition("TRANSITION_LOADBANNER", 1);
            TRANSITION_BLOCKLOADING = new Transition("TRANSITION_BLOCKLOADING", 2);
            TRANSITION_UNBLOCKLOADING = new Transition("TRANSITION_UNBLOCKLOADING", 3);
            TRANSITION_FINISHLOADING = new Transition("TRANSITION_FINISHLOADING", 4);
            TRANSITION_ERRORLOADING = new Transition("TRANSITION_ERRORLOADING", 5);
            $VALUES = new Transition[]{TRANSITION_LOADXML, TRANSITION_LOADBANNER, TRANSITION_BLOCKLOADING, TRANSITION_UNBLOCKLOADING, TRANSITION_FINISHLOADING, TRANSITION_ERRORLOADING};
        }
    }

    public void setCurrentState(State mCurrentState) {
        this.mCurrentState = mCurrentState;
    }

    public boolean isLoggingEnabled() {
        return this.mLoggingEnabled;
    }

    public void setLoggingEnabled(boolean enabled) {
        this.mLoggingEnabled = enabled;
    }

    private void logMessage(String message) {
        if (this.mLoggingEnabled) {
            Debugger.showLog(new LogMessage("LoadingState", message, 1, DebugCategory.DEBUG));
        }
    }

    private void callExitState(State state) {
        if (state == State.STATE_IDLE) {
            logMessage("Exit state Idle");
            this.mStatesDelegate.stateIdleExit();
            return;
        }
        if (state == State.STATE_XMLLOADING) {
            logMessage("Exit state XmlLoading");
            this.mStatesDelegate.stateXmlLoadingExit();
        } else if (state == State.STATE_BLOCKED) {
            logMessage("Exit state Blocked");
            this.mStatesDelegate.stateBlockedExit();
        } else if (state == State.STATE_BANNERLOADING) {
            logMessage("Exit state BannerLoading");
            this.mStatesDelegate.stateBannerLoadingExit();
        }
    }

    private void callEnterState(State state) {
        if (state == State.STATE_IDLE) {
            this.mStatesDelegate.stateIdleEntered();
            logMessage("Enter state Idle");
            return;
        }
        if (state == State.STATE_XMLLOADING) {
            logMessage("Enter state XmlLoading");
            this.mStatesDelegate.stateXmlLoadingEntered();
        } else if (state == State.STATE_BLOCKED) {
            logMessage("Enter state Blocked");
            this.mStatesDelegate.stateBlockedEntered();
        } else if (state == State.STATE_BANNERLOADING) {
            logMessage("Enter state BannerLoading");
            this.mStatesDelegate.stateBannerLoadingEntered();
        }
    }

    /* JADX INFO: renamed from: com.smaato.soma.internal.statemachine.LoadingState$1, reason: invalid class name */
    /* JADX INFO: loaded from: classes2.dex */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$smaato$soma$internal$statemachine$LoadingState$Transition = null;

        static {
            Logger.d("SmaatoSOMASDK|SafeDK: Execution> Lcom/smaato/soma/internal/statemachine/LoadingState$1;-><clinit>()V");
            if (DexBridge.isSDKEnabled("com.smaato")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/internal/statemachine/LoadingState$1;-><clinit>()V");
                safedk_LoadingState$1_clinit_3ef2278c1b3ed87f9791cf64b1e6f1ca();
                startTimeStats.stopMeasure("Lcom/smaato/soma/internal/statemachine/LoadingState$1;-><clinit>()V");
            }
        }

        static void safedk_LoadingState$1_clinit_3ef2278c1b3ed87f9791cf64b1e6f1ca() {
            $SwitchMap$com$smaato$soma$internal$statemachine$LoadingState$Transition = new int[Transition.values().length];
            try {
                $SwitchMap$com$smaato$soma$internal$statemachine$LoadingState$Transition[Transition.TRANSITION_LOADXML.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                $SwitchMap$com$smaato$soma$internal$statemachine$LoadingState$Transition[Transition.TRANSITION_LOADBANNER.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                $SwitchMap$com$smaato$soma$internal$statemachine$LoadingState$Transition[Transition.TRANSITION_BLOCKLOADING.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            try {
                $SwitchMap$com$smaato$soma$internal$statemachine$LoadingState$Transition[Transition.TRANSITION_UNBLOCKLOADING.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
            }
            try {
                $SwitchMap$com$smaato$soma$internal$statemachine$LoadingState$Transition[Transition.TRANSITION_FINISHLOADING.ordinal()] = 5;
            } catch (NoSuchFieldError e5) {
            }
            try {
                $SwitchMap$com$smaato$soma$internal$statemachine$LoadingState$Transition[Transition.TRANSITION_ERRORLOADING.ordinal()] = 6;
            } catch (NoSuchFieldError e6) {
            }
        }
    }

    private void callTransitionTriggered(Transition transition) {
        switch (AnonymousClass1.$SwitchMap$com$smaato$soma$internal$statemachine$LoadingState$Transition[transition.ordinal()]) {
            case 1:
                logMessage("Trigger transition LoadXml");
                this.mStatesDelegate.transitionLoadXmlTriggered();
                break;
            case 2:
                logMessage("Trigger transition LoadBanner");
                this.mStatesDelegate.transitionLoadBannerTriggered();
                break;
            case 3:
                logMessage("Trigger transition BlockLoading");
                this.mStatesDelegate.transitionBlockLoadingTriggered();
                break;
            case 4:
                logMessage("Trigger transition UnblockLoading");
                this.mStatesDelegate.transitionUnblockLoadingTriggered();
                break;
            case 5:
                logMessage("Trigger transition FinishLoading");
                this.mStatesDelegate.transitionFinishLoadingTriggered();
                break;
            case 6:
                logMessage("Trigger transition ErrorLoading");
                this.mStatesDelegate.transitionErrorLoadingTriggered();
                break;
            default:
                logMessage("Unable to Trigger transition");
                Controller.getInstance().registerProblem();
                break;
        }
    }

    private void setStateTo(Transition transition, State newState) {
        callExitState(this.mCurrentState);
        callTransitionTriggered(transition);
        this.mCurrentState = newState;
        callEnterState(newState);
    }

    public void setStatesDelegate(LoadingStateDelegate delegate) {
        this.mStatesDelegate = delegate;
    }

    public State getCurrentState() {
        return this.mCurrentState;
    }

    public boolean transitionLoadXml() {
        if (this.mCurrentState == State.STATE_IDLE) {
            setStateTo(Transition.TRANSITION_LOADXML, State.STATE_XMLLOADING);
            return true;
        }
        logMessage("Unable to trigger LoadXml");
        Controller.getInstance().registerProblem();
        return false;
    }

    public boolean transitionLoadBanner() {
        if (this.mCurrentState == State.STATE_XMLLOADING) {
            setStateTo(Transition.TRANSITION_LOADBANNER, State.STATE_BANNERLOADING);
            return true;
        }
        logMessage("Unable to trigger LoadBanner");
        return false;
    }

    public boolean transitionBlockLoading() {
        if (this.mCurrentState == State.STATE_XMLLOADING || this.mCurrentState == State.STATE_IDLE || this.mCurrentState == State.STATE_BANNERLOADING) {
            setStateTo(Transition.TRANSITION_BLOCKLOADING, State.STATE_BLOCKED);
            return true;
        }
        logMessage("Unable to trigger BlockLoading");
        Controller.getInstance().registerProblem();
        return false;
    }

    public boolean transitionUnblockLoading() {
        if (this.mCurrentState == State.STATE_BLOCKED) {
            setStateTo(Transition.TRANSITION_UNBLOCKLOADING, State.STATE_IDLE);
            return true;
        }
        logMessage("Unable to trigger UnblockLoading");
        Controller.getInstance().registerProblem();
        return false;
    }

    public boolean transitionFinishLoading() {
        if (this.mCurrentState == State.STATE_BANNERLOADING) {
            setStateTo(Transition.TRANSITION_FINISHLOADING, State.STATE_IDLE);
            return true;
        }
        logMessage("Unable to trigger FinishLoading");
        Controller.getInstance().registerProblem();
        return false;
    }

    public boolean transitionErrorLoading() {
        if (this.mCurrentState == State.STATE_XMLLOADING) {
            setStateTo(Transition.TRANSITION_ERRORLOADING, State.STATE_IDLE);
            return true;
        }
        logMessage("Unable to trigger ErrorLoading");
        Controller.getInstance().registerProblem();
        return false;
    }
}
