package com.hyprmx.android.activities;

import android.app.ExpandableListActivity;
import android.content.Intent;
import android.view.MotionEvent;
import com.hyprmx.android.sdk.HyprMXHelper;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public abstract class HyprMXExpandableListActivity extends ExpandableListActivity implements HyprMXHelper.HyprMXListener {
    /* JADX WARN: Illegal instructions before constructor call */
    public HyprMXExpandableListActivity() {
        Logger.d("HyprMX|SafeDK: Execution> Lcom/hyprmx/android/activities/HyprMXExpandableListActivity;-><init>()V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(startTimeStats);
        startTimeStats.stopMeasure("Lcom/hyprmx/android/activities/HyprMXExpandableListActivity;-><init>()V");
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent me) {
        DexBridge.isSDKEnabled("com.hyprmx");
        DetectTouchUtils.activityOnTouch(me);
        return super.dispatchTouchEvent(me);
    }

    private HyprMXExpandableListActivity(StartTimeStats p1) {
        Logger.d("HyprMX|SafeDK: Execution> Lcom/hyprmx/android/activities/HyprMXExpandableListActivity;-><init>()V");
        if (DexBridge.startMeasureIfSDKEnabled("com.hyprmx|Lcom/hyprmx/android/activities/HyprMXExpandableListActivity;-><init>()V")) {
        }
    }

    @Override // android.app.Activity
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        HyprMXHelper.getInstance();
        HyprMXHelper.processActivityResult(this, requestCode, resultCode, data, this);
    }

    @Override // com.hyprmx.android.sdk.HyprMXHelper.HyprMXListener
    @Deprecated
    public void onNoContentAvailable() {
    }

    @Override // com.hyprmx.android.sdk.HyprMXHelper.HyprMXListener
    @Deprecated
    public void onUserOptedOut() {
    }
}
