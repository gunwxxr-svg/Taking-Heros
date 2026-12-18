package com.smaato.soma.internal.statemachine;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import com.smaato.soma.debug.DebugCategory;
import com.smaato.soma.debug.Debugger;
import com.smaato.soma.debug.LogMessage;
import com.smaato.soma.internal.utilities.Controller;
import com.smaato.soma.measurements.BannerMeasurements;

/* JADX INFO: loaded from: classes2.dex */
public class BannerState {
    private BannerStateDelegate mStatesDelegate = null;
    private State mCurrentState = State.STATE_EMPTY;
    private boolean mLoggingEnabled = false;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX INFO: loaded from: classes3.dex */
    public static final class State {
        private static final /* synthetic */ State[] $VALUES = null;
        public static final State STATE_BANNERDISPLAYED = null;
        public static final State STATE_BANNEREXPANDED = null;
        public static final State STATE_EMPTY = null;

        static {
            Logger.d("SmaatoSOMASDK|SafeDK: Execution> Lcom/smaato/soma/internal/statemachine/BannerState$State;-><clinit>()V");
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/internal/statemachine/BannerState$State;-><clinit>()V");
            safedk_BannerState$State_clinit_fc5e441ac3ab2032aa5eb6d8c81d0a32();
            startTimeStats.stopMeasure("Lcom/smaato/soma/internal/statemachine/BannerState$State;-><clinit>()V");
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

        static void safedk_BannerState$State_clinit_fc5e441ac3ab2032aa5eb6d8c81d0a32() {
            STATE_EMPTY = new State("STATE_EMPTY", 0);
            STATE_BANNERDISPLAYED = new State("STATE_BANNERDISPLAYED", 1);
            STATE_BANNEREXPANDED = new State("STATE_BANNEREXPANDED", 2);
            $VALUES = new State[]{STATE_EMPTY, STATE_BANNERDISPLAYED, STATE_BANNEREXPANDED};
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX INFO: loaded from: classes4.dex */
    private static final class Transition {
        private static final /* synthetic */ Transition[] $VALUES = null;
        public static final Transition TRANSITION_CLOSENOORMMA = null;
        public static final Transition TRANSITION_CLOSEORMMA = null;
        public static final Transition TRANSITION_DISPLAYBANNER = null;
        public static final Transition TRANSITION_EXPANDBANNER = null;

        static {
            Logger.d("SmaatoSOMASDK|SafeDK: Execution> Lcom/smaato/soma/internal/statemachine/BannerState$Transition;-><clinit>()V");
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/internal/statemachine/BannerState$Transition;-><clinit>()V");
            safedk_BannerState$Transition_clinit_ff038a29d0d182a09affea88bac3de6d();
            startTimeStats.stopMeasure("Lcom/smaato/soma/internal/statemachine/BannerState$Transition;-><clinit>()V");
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

        static void safedk_BannerState$Transition_clinit_ff038a29d0d182a09affea88bac3de6d() {
            TRANSITION_EXPANDBANNER = new Transition("TRANSITION_EXPANDBANNER", 0);
            TRANSITION_CLOSENOORMMA = new Transition("TRANSITION_CLOSENOORMMA", 1);
            TRANSITION_CLOSEORMMA = new Transition("TRANSITION_CLOSEORMMA", 2);
            TRANSITION_DISPLAYBANNER = new Transition("TRANSITION_DISPLAYBANNER", 3);
            $VALUES = new Transition[]{TRANSITION_EXPANDBANNER, TRANSITION_CLOSENOORMMA, TRANSITION_CLOSEORMMA, TRANSITION_DISPLAYBANNER};
        }
    }

    public boolean isLoggingEnabled() {
        return this.mLoggingEnabled;
    }

    public void setCurrentState(State currentState) {
        this.mCurrentState = currentState;
    }

    public void setLoggingEnabled(boolean enabled) {
        this.mLoggingEnabled = enabled;
    }

    private void logMessage(String message) {
        if (this.mLoggingEnabled) {
            Debugger.showLog(new LogMessage("BannerState", message, 1, DebugCategory.DEBUG));
        }
    }

    private void callExitState(State state) {
        switch (AnonymousClass1.$SwitchMap$com$smaato$soma$internal$statemachine$BannerState$State[state.ordinal()]) {
            case 1:
                logMessage("Exit state BannerDisplayed");
                this.mStatesDelegate.stateBannerDisplayedExit();
                break;
            case 2:
                logMessage("Exit state BannerExpanded");
                this.mStatesDelegate.stateBannerExpandedExit();
                break;
            case 3:
                logMessage("Exit state Empty");
                this.mStatesDelegate.stateEmptyExit();
                break;
            default:
                logMessage("Unknown exit state");
                Controller.getInstance().registerProblem();
                break;
        }
    }

    private void callEnterState(State state) {
        switch (AnonymousClass1.$SwitchMap$com$smaato$soma$internal$statemachine$BannerState$State[state.ordinal()]) {
            case 1:
                logMessage("Enter state BannerDisplayed");
                this.mStatesDelegate.stateBannerDisplayedEntered();
                BannerMeasurements.getInstance().didView();
                break;
            case 2:
                logMessage("Enter state BannerExpanded");
                this.mStatesDelegate.stateBannerExpandedEntered();
                break;
            case 3:
                logMessage("Enter state Empty");
                this.mStatesDelegate.stateEmptyEntered();
                break;
            default:
                logMessage("Unknown enter state");
                Controller.getInstance().registerProblem();
                break;
        }
    }

    /* JADX INFO: renamed from: com.smaato.soma.internal.statemachine.BannerState$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$smaato$soma$internal$statemachine$BannerState$State = null;
        static final /* synthetic */ int[] $SwitchMap$com$smaato$soma$internal$statemachine$BannerState$Transition = null;

        static {
            Logger.d("SmaatoSOMASDK|SafeDK: Execution> Lcom/smaato/soma/internal/statemachine/BannerState$1;-><clinit>()V");
            if (DexBridge.isSDKEnabled("com.smaato")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/internal/statemachine/BannerState$1;-><clinit>()V");
                safedk_BannerState$1_clinit_d0201dbd1195c708100a822f1005e5d0();
                startTimeStats.stopMeasure("Lcom/smaato/soma/internal/statemachine/BannerState$1;-><clinit>()V");
            }
        }

        static void safedk_BannerState$1_clinit_d0201dbd1195c708100a822f1005e5d0() {
            $SwitchMap$com$smaato$soma$internal$statemachine$BannerState$Transition = new int[Transition.values().length];
            try {
                $SwitchMap$com$smaato$soma$internal$statemachine$BannerState$Transition[Transition.TRANSITION_EXPANDBANNER.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                $SwitchMap$com$smaato$soma$internal$statemachine$BannerState$Transition[Transition.TRANSITION_CLOSENOORMMA.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                $SwitchMap$com$smaato$soma$internal$statemachine$BannerState$Transition[Transition.TRANSITION_CLOSEORMMA.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            try {
                $SwitchMap$com$smaato$soma$internal$statemachine$BannerState$Transition[Transition.TRANSITION_DISPLAYBANNER.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
            }
            $SwitchMap$com$smaato$soma$internal$statemachine$BannerState$State = new int[State.values().length];
            try {
                $SwitchMap$com$smaato$soma$internal$statemachine$BannerState$State[State.STATE_BANNERDISPLAYED.ordinal()] = 1;
            } catch (NoSuchFieldError e5) {
            }
            try {
                $SwitchMap$com$smaato$soma$internal$statemachine$BannerState$State[State.STATE_BANNEREXPANDED.ordinal()] = 2;
            } catch (NoSuchFieldError e6) {
            }
            try {
                $SwitchMap$com$smaato$soma$internal$statemachine$BannerState$State[State.STATE_EMPTY.ordinal()] = 3;
            } catch (NoSuchFieldError e7) {
            }
        }
    }

    private void callTransitionTriggered(Transition transition) {
        switch (AnonymousClass1.$SwitchMap$com$smaato$soma$internal$statemachine$BannerState$Transition[transition.ordinal()]) {
            case 1:
                logMessage("Trigger transition ExpandBanner");
                this.mStatesDelegate.transitionExpandBannerTriggered();
                break;
            case 2:
                logMessage("Trigger transition CloseNoOrmma");
                this.mStatesDelegate.transitionCloseNoOrmmaTriggered();
                break;
            case 3:
                logMessage("Trigger transition CloseOrmma");
                this.mStatesDelegate.transitionCloseOrmmaTriggered();
                break;
            case 4:
                logMessage("Trigger transition DisplayBanner");
                this.mStatesDelegate.transitionDisplayBannerTriggered();
                break;
            default:
                logMessage("Unable to call Transition");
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

    public void setStatesDelegate(BannerStateDelegate delegate) {
        this.mStatesDelegate = delegate;
    }

    public State getCurrentState() {
        return this.mCurrentState;
    }

    public boolean transitionExpandBanner() {
        if (this.mCurrentState != State.STATE_BANNERDISPLAYED) {
            return false;
        }
        setStateTo(Transition.TRANSITION_EXPANDBANNER, State.STATE_BANNEREXPANDED);
        return true;
    }

    public boolean transitionCloseNoOrmma() {
        if (this.mCurrentState != State.STATE_BANNEREXPANDED) {
            return false;
        }
        setStateTo(Transition.TRANSITION_CLOSENOORMMA, State.STATE_EMPTY);
        return true;
    }

    public boolean transitionCloseOrmma() {
        if (this.mCurrentState != State.STATE_BANNEREXPANDED) {
            return false;
        }
        setStateTo(Transition.TRANSITION_CLOSEORMMA, State.STATE_BANNERDISPLAYED);
        return true;
    }

    public boolean transitionDisplayBanner() {
        if (this.mCurrentState != State.STATE_EMPTY && this.mCurrentState != State.STATE_BANNERDISPLAYED) {
            return false;
        }
        setStateTo(Transition.TRANSITION_DISPLAYBANNER, State.STATE_BANNERDISPLAYED);
        return true;
    }
}
