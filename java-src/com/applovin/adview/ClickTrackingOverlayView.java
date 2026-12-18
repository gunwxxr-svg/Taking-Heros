package com.applovin.adview;

import android.content.Context;
import android.graphics.Color;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import com.applovin.impl.sdk.ei;
import com.applovin.sdk.AppLovinSdk;
import com.applovin.sdk.AppLovinSdkUtils;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes.dex */
public class ClickTrackingOverlayView extends RelativeLayout {
    /* JADX WARN: Illegal instructions before constructor call */
    public ClickTrackingOverlayView(Context context, AppLovinSdk appLovinSdk) {
        Logger.d("AppLovin|SafeDK: Execution> Lcom/applovin/adview/ClickTrackingOverlayView;-><init>(Landroid/content/Context;Lcom/applovin/sdk/AppLovinSdk;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, appLovinSdk, startTimeStats);
        startTimeStats.stopMeasure("Lcom/applovin/adview/ClickTrackingOverlayView;-><init>(Landroid/content/Context;Lcom/applovin/sdk/AppLovinSdk;)V");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private ClickTrackingOverlayView(Context p1, AppLovinSdk p2, StartTimeStats p3) {
        super(p1, null, new ei(p2).C());
        Logger.d("AppLovin|SafeDK: Execution> Lcom/applovin/adview/ClickTrackingOverlayView;-><init>(Landroid/content/Context;Lcom/applovin/sdk/AppLovinSdk;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.applovin|Lcom/applovin/adview/ClickTrackingOverlayView;-><init>(Landroid/content/Context;Lcom/applovin/sdk/AppLovinSdk;)V")) {
        } else {
            super(p1, null, new ei(p2).C());
            a(p1, p2);
        }
    }

    private void a(Context context, AppLovinSdk appLovinSdk) {
        Logger.d("AppLovin|SafeDK: Execution> Lcom/applovin/adview/ClickTrackingOverlayView;->a(Landroid/content/Context;Lcom/applovin/sdk/AppLovinSdk;)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.g)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.g, "Lcom/applovin/adview/ClickTrackingOverlayView;->a(Landroid/content/Context;Lcom/applovin/sdk/AppLovinSdk;)V");
            safedk_ClickTrackingOverlayView_a_c2b9e72436eacdaff5692d8875ed880f(context, appLovinSdk);
            startTimeStats.stopMeasure("Lcom/applovin/adview/ClickTrackingOverlayView;->a(Landroid/content/Context;Lcom/applovin/sdk/AppLovinSdk;)V");
        }
    }

    private void safedk_ClickTrackingOverlayView_a_c2b9e72436eacdaff5692d8875ed880f(Context p0, AppLovinSdk p1) {
        RelativeLayout.LayoutParams layoutParams;
        ei eiVar = new ei(p1);
        ProgressBar progressBar = new ProgressBar(p0);
        progressBar.setIndeterminate(true);
        int iB = eiVar.B();
        if (iB == -2 || iB == -1) {
            layoutParams = new RelativeLayout.LayoutParams(iB, iB);
        } else {
            int iDpToPx = AppLovinSdkUtils.dpToPx(p0, iB);
            layoutParams = new RelativeLayout.LayoutParams(iDpToPx, iDpToPx);
        }
        layoutParams.addRule(13);
        progressBar.setLayoutParams(layoutParams);
        setBackgroundColor(Color.parseColor(eiVar.A()));
        if (progressBar != null) {
            addView(progressBar);
        }
    }

    @Override // android.widget.RelativeLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.g)) {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        } else {
            setMeasuredDimension(0, 0);
        }
    }
}
