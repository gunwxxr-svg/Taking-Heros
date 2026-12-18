package com.unity3d.ads.adunit;

import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.MotionEvent;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import com.unity3d.ads.misc.ViewUtilities;

/* JADX INFO: loaded from: classes2.dex */
public class AdUnitTransparentActivity extends AdUnitActivity {
    /* JADX WARN: Illegal instructions before constructor call */
    public AdUnitTransparentActivity() {
        Logger.d("UnityAds|SafeDK: Execution> Lcom/unity3d/ads/adunit/AdUnitTransparentActivity;-><init>()V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(startTimeStats);
        startTimeStats.stopMeasure("Lcom/unity3d/ads/adunit/AdUnitTransparentActivity;-><init>()V");
    }

    @Override // com.unity3d.ads.adunit.AdUnitActivity, android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent me) {
        DexBridge.isSDKEnabled("com.unity3d.ads");
        DetectTouchUtils.activityOnTouch(me);
        return super.dispatchTouchEvent(me);
    }

    @Override // com.unity3d.ads.adunit.AdUnitActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        Logger.d("UnityAds|SafeDK: Execution> Lcom/unity3d/ads/adunit/AdUnitTransparentActivity;->onCreate(Landroid/os/Bundle;)V");
        if (!DexBridge.isSDKEnabled("com.unity3d.ads")) {
            super.onCreate(savedInstanceState);
            finish();
        } else {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.unity3d.ads", "Lcom/unity3d/ads/adunit/AdUnitTransparentActivity;->onCreate(Landroid/os/Bundle;)V");
            safedk_AdUnitTransparentActivity_onCreate_173b4cb3daf2d557fc13174097f42e6e(savedInstanceState);
            startTimeStats.stopMeasure("Lcom/unity3d/ads/adunit/AdUnitTransparentActivity;->onCreate(Landroid/os/Bundle;)V");
        }
    }

    private AdUnitTransparentActivity(StartTimeStats p1) {
        Logger.d("UnityAds|SafeDK: Execution> Lcom/unity3d/ads/adunit/AdUnitTransparentActivity;-><init>()V");
        if (DexBridge.startMeasureIfSDKEnabled("com.unity3d.ads|Lcom/unity3d/ads/adunit/AdUnitTransparentActivity;-><init>()V")) {
        }
    }

    protected void safedk_AdUnitTransparentActivity_onCreate_173b4cb3daf2d557fc13174097f42e6e(Bundle p0) {
        super.onCreate(p0);
        ViewUtilities.setBackground(this._layout, new ColorDrawable(0));
    }

    @Override // com.unity3d.ads.adunit.AdUnitActivity
    protected void createLayout() {
        super.createLayout();
        ViewUtilities.setBackground(this._layout, new ColorDrawable(0));
    }
}
