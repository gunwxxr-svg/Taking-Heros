package com.mopub.mobileads;

import android.support.annotation.Nullable;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import com.mopub.common.AdReport;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes.dex */
public class AdAlertGestureListener extends GestureDetector.SimpleOnGestureListener {
    private static final float MAXIMUM_THRESHOLD_X_IN_DIPS = 100.0f;
    private static final float MAXIMUM_THRESHOLD_Y_IN_DIPS = 100.0f;
    private static final int MINIMUM_NUMBER_OF_ZIGZAGS_TO_FLAG = 4;
    private AdAlertReporter mAdAlertReporter;

    @Nullable
    private final AdReport mAdReport;
    private float mCurrentThresholdInDips;
    private ZigZagState mCurrentZigZagState = ZigZagState.UNSET;
    private boolean mHasCrossedLeftThreshold;
    private boolean mHasCrossedRightThreshold;
    private int mNumberOfZigZags;
    private float mPivotPositionX;
    private float mPreviousPositionX;
    private View mView;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX INFO: loaded from: classes3.dex */
    static final class ZigZagState {
        private static final /* synthetic */ ZigZagState[] $VALUES = null;
        public static final ZigZagState FAILED = null;
        public static final ZigZagState FINISHED = null;
        public static final ZigZagState GOING_LEFT = null;
        public static final ZigZagState GOING_RIGHT = null;
        public static final ZigZagState UNSET = null;

        static {
            Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/mobileads/AdAlertGestureListener$ZigZagState;-><clinit>()V");
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mopub", "Lcom/mopub/mobileads/AdAlertGestureListener$ZigZagState;-><clinit>()V");
            safedk_AdAlertGestureListener$ZigZagState_clinit_d4e8bf953dab05252fb0348ecbb671d5();
            startTimeStats.stopMeasure("Lcom/mopub/mobileads/AdAlertGestureListener$ZigZagState;-><clinit>()V");
        }

        private ZigZagState(String str, int i) {
            super(str, i);
        }

        static void safedk_AdAlertGestureListener$ZigZagState_clinit_d4e8bf953dab05252fb0348ecbb671d5() {
            UNSET = new ZigZagState("UNSET", 0);
            GOING_RIGHT = new ZigZagState("GOING_RIGHT", 1);
            GOING_LEFT = new ZigZagState("GOING_LEFT", 2);
            FINISHED = new ZigZagState("FINISHED", 3);
            FAILED = new ZigZagState("FAILED", 4);
            $VALUES = new ZigZagState[]{UNSET, GOING_RIGHT, GOING_LEFT, FINISHED, FAILED};
        }

        public static ZigZagState valueOf(String name) {
            return (ZigZagState) Enum.valueOf(ZigZagState.class, name);
        }

        public static ZigZagState[] values() {
            return (ZigZagState[]) $VALUES.clone();
        }
    }

    AdAlertGestureListener(View view, @Nullable AdReport adReport) {
        this.mCurrentThresholdInDips = 100.0f;
        if (view != null && view.getWidth() > 0) {
            this.mCurrentThresholdInDips = Math.min(100.0f, view.getWidth() / 3.0f);
        }
        this.mView = view;
        this.mAdReport = adReport;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public boolean onScroll(MotionEvent e1, MotionEvent e2, float distanceX, float distanceY) {
        if (this.mCurrentZigZagState == ZigZagState.FINISHED) {
            return super.onScroll(e1, e2, distanceX, distanceY);
        }
        if (isTouchOutOfBoundsOnYAxis(e1.getY(), e2.getY())) {
            this.mCurrentZigZagState = ZigZagState.FAILED;
            return super.onScroll(e1, e2, distanceX, distanceY);
        }
        switch (AnonymousClass1.$SwitchMap$com$mopub$mobileads$AdAlertGestureListener$ZigZagState[this.mCurrentZigZagState.ordinal()]) {
            case 1:
                this.mPivotPositionX = e1.getX();
                updateInitialState(e2.getX());
                break;
            case 2:
                updateZig(e2.getX());
                break;
            case 3:
                updateZag(e2.getX());
                break;
        }
        this.mPreviousPositionX = e2.getX();
        return super.onScroll(e1, e2, distanceX, distanceY);
    }

    /* JADX INFO: renamed from: com.mopub.mobileads.AdAlertGestureListener$1, reason: invalid class name */
    /* JADX INFO: loaded from: classes3.dex */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$mopub$mobileads$AdAlertGestureListener$ZigZagState = null;

        static {
            Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/mobileads/AdAlertGestureListener$1;-><clinit>()V");
            if (DexBridge.isSDKEnabled("com.mopub")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.mopub", "Lcom/mopub/mobileads/AdAlertGestureListener$1;-><clinit>()V");
                safedk_AdAlertGestureListener$1_clinit_fe47f8071e27d1247b084fdc478cc988();
                startTimeStats.stopMeasure("Lcom/mopub/mobileads/AdAlertGestureListener$1;-><clinit>()V");
            }
        }

        static void safedk_AdAlertGestureListener$1_clinit_fe47f8071e27d1247b084fdc478cc988() {
            $SwitchMap$com$mopub$mobileads$AdAlertGestureListener$ZigZagState = new int[ZigZagState.values().length];
            try {
                $SwitchMap$com$mopub$mobileads$AdAlertGestureListener$ZigZagState[ZigZagState.UNSET.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                $SwitchMap$com$mopub$mobileads$AdAlertGestureListener$ZigZagState[ZigZagState.GOING_RIGHT.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                $SwitchMap$com$mopub$mobileads$AdAlertGestureListener$ZigZagState[ZigZagState.GOING_LEFT.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            try {
                $SwitchMap$com$mopub$mobileads$AdAlertGestureListener$ZigZagState[ZigZagState.FAILED.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
            }
        }
    }

    void finishGestureDetection() {
        ZigZagState zigZagState = this.mCurrentZigZagState;
        ZigZagState zigZagState2 = this.mCurrentZigZagState;
        if (zigZagState == ZigZagState.FINISHED) {
            this.mAdAlertReporter = new AdAlertReporter(this.mView.getContext(), this.mView, this.mAdReport);
            this.mAdAlertReporter.send();
        }
        reset();
    }

    void reset() {
        this.mNumberOfZigZags = 0;
        this.mCurrentZigZagState = ZigZagState.UNSET;
    }

    private boolean isTouchOutOfBoundsOnYAxis(float initialY, float currentY) {
        return Math.abs(currentY - initialY) > 100.0f;
    }

    private void updateInitialState(float currentPositionX) {
        if (currentPositionX > this.mPivotPositionX) {
            this.mCurrentZigZagState = ZigZagState.GOING_RIGHT;
        }
    }

    private void updateZig(float currentPositionX) {
        if (rightThresholdReached(currentPositionX) && isMovingLeft(currentPositionX)) {
            this.mCurrentZigZagState = ZigZagState.GOING_LEFT;
            this.mPivotPositionX = currentPositionX;
        }
    }

    private void updateZag(float currentPositionX) {
        if (leftThresholdReached(currentPositionX) && isMovingRight(currentPositionX)) {
            this.mCurrentZigZagState = ZigZagState.GOING_RIGHT;
            this.mPivotPositionX = currentPositionX;
        }
    }

    private void incrementNumberOfZigZags() {
        this.mNumberOfZigZags++;
        if (this.mNumberOfZigZags >= 4) {
            this.mCurrentZigZagState = ZigZagState.FINISHED;
        }
    }

    private boolean rightThresholdReached(float currentPosition) {
        if (this.mHasCrossedRightThreshold) {
            return true;
        }
        if (currentPosition < this.mPivotPositionX + this.mCurrentThresholdInDips) {
            return false;
        }
        this.mHasCrossedLeftThreshold = false;
        this.mHasCrossedRightThreshold = true;
        return true;
    }

    private boolean leftThresholdReached(float currentPosition) {
        if (this.mHasCrossedLeftThreshold) {
            return true;
        }
        if (currentPosition > this.mPivotPositionX - this.mCurrentThresholdInDips) {
            return false;
        }
        this.mHasCrossedRightThreshold = false;
        this.mHasCrossedLeftThreshold = true;
        incrementNumberOfZigZags();
        return true;
    }

    private boolean isMovingRight(float currentPositionX) {
        return currentPositionX > this.mPreviousPositionX;
    }

    private boolean isMovingLeft(float currentPositionX) {
        return currentPositionX < this.mPreviousPositionX;
    }

    @Deprecated
    int getNumberOfZigzags() {
        return this.mNumberOfZigZags;
    }

    @Deprecated
    float getMinimumDipsInZigZag() {
        return this.mCurrentThresholdInDips;
    }

    @Deprecated
    ZigZagState getCurrentZigZagState() {
        return this.mCurrentZigZagState;
    }

    @Deprecated
    AdAlertReporter getAdAlertReporter() {
        return this.mAdAlertReporter;
    }
}
