package com.applovin.impl.adview;

import android.content.Context;
import android.widget.VideoView;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes3.dex */
public class AppLovinVideoView extends VideoView implements cp {
    private int a;
    private int b;
    private float c;

    /* JADX WARN: Illegal instructions before constructor call */
    public AppLovinVideoView(Context context) {
        Logger.d("AppLovin|SafeDK: Execution> Lcom/applovin/impl/adview/AppLovinVideoView;-><init>(Landroid/content/Context;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, startTimeStats);
        startTimeStats.stopMeasure("Lcom/applovin/impl/adview/AppLovinVideoView;-><init>(Landroid/content/Context;)V");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private AppLovinVideoView(Context p1, StartTimeStats p2) {
        super(p1, null, 0);
        Logger.d("AppLovin|SafeDK: Execution> Lcom/applovin/impl/adview/AppLovinVideoView;-><init>(Landroid/content/Context;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.applovin|Lcom/applovin/impl/adview/AppLovinVideoView;-><init>(Landroid/content/Context;)V")) {
            return;
        }
        super(p1, null, 0);
        this.a = 0;
        this.b = 0;
        this.c = 0.0f;
    }

    @Override // android.widget.VideoView, android.view.SurfaceView, android.view.View
    protected void onMeasure(int i, int i2) {
        Logger.d("AppLovin|SafeDK: Execution> Lcom/applovin/impl/adview/AppLovinVideoView;->onMeasure(II)V");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.g)) {
            super.onMeasure(i, i2);
            setMeasuredDimension(0, 0);
        } else {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.g, "Lcom/applovin/impl/adview/AppLovinVideoView;->onMeasure(II)V");
            safedk_AppLovinVideoView_onMeasure_0431ca9e87326318d97b1cda18168472(i, i2);
            startTimeStats.stopMeasure("Lcom/applovin/impl/adview/AppLovinVideoView;->onMeasure(II)V");
        }
    }

    protected void safedk_AppLovinVideoView_onMeasure_0431ca9e87326318d97b1cda18168472(int p0, int p1) {
        if (this.a <= 0 || this.b <= 0) {
            super.onMeasure(p0, p1);
            return;
        }
        int defaultSize = getDefaultSize(this.a, p0);
        int defaultSize2 = getDefaultSize(this.b, p1);
        int i = (int) (defaultSize / this.c);
        if (defaultSize2 <= i) {
            i = defaultSize2;
        }
        int i2 = (int) (i * this.c);
        if (defaultSize <= i2) {
            i2 = defaultSize;
        }
        setMeasuredDimension(i2, i);
    }

    public void safedk_AppLovinVideoView_setVideoSize_4126a1d787cf6405bc53ff9c90c866e6(int p0, int p1) {
        this.a = p0;
        this.b = p1;
        this.c = this.a / this.b;
        try {
            getHolder().setFixedSize(p0, p1);
            requestLayout();
            invalidate();
        } catch (Exception e) {
        }
    }

    @Override // com.applovin.impl.adview.cp
    public void setVideoSize(int i, int i2) {
        Logger.d("AppLovin|SafeDK: Execution> Lcom/applovin/impl/adview/AppLovinVideoView;->setVideoSize(II)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.g)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.g, "Lcom/applovin/impl/adview/AppLovinVideoView;->setVideoSize(II)V");
            safedk_AppLovinVideoView_setVideoSize_4126a1d787cf6405bc53ff9c90c866e6(i, i2);
            startTimeStats.stopMeasure("Lcom/applovin/impl/adview/AppLovinVideoView;->setVideoSize(II)V");
        }
    }
}
