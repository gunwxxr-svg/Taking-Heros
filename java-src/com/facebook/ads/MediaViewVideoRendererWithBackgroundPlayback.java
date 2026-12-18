package com.facebook.ads;

import android.annotation.TargetApi;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.facebook.ads.internal.t.c;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes2.dex */
public final class MediaViewVideoRendererWithBackgroundPlayback extends MediaViewVideoRenderer {
    private c d;

    /* JADX WARN: Illegal instructions before constructor call */
    public MediaViewVideoRendererWithBackgroundPlayback(Context context) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/MediaViewVideoRendererWithBackgroundPlayback;-><init>(Landroid/content/Context;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, startTimeStats);
        startTimeStats.stopMeasure("Lcom/facebook/ads/MediaViewVideoRendererWithBackgroundPlayback;-><init>(Landroid/content/Context;)V");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public MediaViewVideoRendererWithBackgroundPlayback(Context context, AttributeSet attributeSet) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/MediaViewVideoRendererWithBackgroundPlayback;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, attributeSet, startTimeStats);
        startTimeStats.stopMeasure("Lcom/facebook/ads/MediaViewVideoRendererWithBackgroundPlayback;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public MediaViewVideoRendererWithBackgroundPlayback(Context context, AttributeSet attributeSet, int i) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/MediaViewVideoRendererWithBackgroundPlayback;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, attributeSet, i, startTimeStats);
        startTimeStats.stopMeasure("Lcom/facebook/ads/MediaViewVideoRendererWithBackgroundPlayback;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    @TargetApi(21)
    public MediaViewVideoRendererWithBackgroundPlayback(Context context, AttributeSet attributeSet, int i, int i2) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/MediaViewVideoRendererWithBackgroundPlayback;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, attributeSet, i, i2, startTimeStats);
        startTimeStats.stopMeasure("Lcom/facebook/ads/MediaViewVideoRendererWithBackgroundPlayback;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private MediaViewVideoRendererWithBackgroundPlayback(Context p1, AttributeSet p2, int p3, int p4, StartTimeStats p5) {
        super(p1, p2, p3, p4);
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/MediaViewVideoRendererWithBackgroundPlayback;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.facebook.ads|Lcom/facebook/ads/MediaViewVideoRendererWithBackgroundPlayback;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V")) {
            return;
        }
        super(p1, p2, p3, p4);
        this.d = new c(p1, this);
        setVolume(1.0f);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private MediaViewVideoRendererWithBackgroundPlayback(Context p1, AttributeSet p2, int p3, StartTimeStats p4) {
        super(p1, p2, p3);
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/MediaViewVideoRendererWithBackgroundPlayback;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.facebook.ads|Lcom/facebook/ads/MediaViewVideoRendererWithBackgroundPlayback;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V")) {
            return;
        }
        super(p1, p2, p3);
        this.d = new c(p1, this);
        setVolume(1.0f);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private MediaViewVideoRendererWithBackgroundPlayback(Context p1, AttributeSet p2, StartTimeStats p3) {
        super(p1, p2);
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/MediaViewVideoRendererWithBackgroundPlayback;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.facebook.ads|Lcom/facebook/ads/MediaViewVideoRendererWithBackgroundPlayback;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V")) {
            return;
        }
        super(p1, p2);
        this.d = new c(p1, this);
        setVolume(1.0f);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private MediaViewVideoRendererWithBackgroundPlayback(Context p1, StartTimeStats p2) {
        super(p1);
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/MediaViewVideoRendererWithBackgroundPlayback;-><init>(Landroid/content/Context;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.facebook.ads|Lcom/facebook/ads/MediaViewVideoRendererWithBackgroundPlayback;-><init>(Landroid/content/Context;)V")) {
            return;
        }
        super(p1);
        this.d = new c(p1, this);
        setVolume(1.0f);
    }

    @Override // com.facebook.ads.MediaViewVideoRenderer
    protected void a() {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/MediaViewVideoRendererWithBackgroundPlayback;->a()V");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            super.a();
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/MediaViewVideoRendererWithBackgroundPlayback;->a()V");
        safedk_MediaViewVideoRendererWithBackgroundPlayback_a_a805c1a87c2f46e5d16f7a56de10eb6a();
        startTimeStats.stopMeasure("Lcom/facebook/ads/MediaViewVideoRendererWithBackgroundPlayback;->a()V");
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/MediaViewVideoRendererWithBackgroundPlayback;->onAttachedToWindow()V");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            super.onAttachedToWindow();
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/MediaViewVideoRendererWithBackgroundPlayback;->onAttachedToWindow()V");
        safedk_MediaViewVideoRendererWithBackgroundPlayback_onAttachedToWindow_06687ed35b8e9551ab805c8ad189b01c();
        startTimeStats.stopMeasure("Lcom/facebook/ads/MediaViewVideoRendererWithBackgroundPlayback;->onAttachedToWindow()V");
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/MediaViewVideoRendererWithBackgroundPlayback;->onDetachedFromWindow()V");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            super.onDetachedFromWindow();
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/MediaViewVideoRendererWithBackgroundPlayback;->onDetachedFromWindow()V");
        safedk_MediaViewVideoRendererWithBackgroundPlayback_onDetachedFromWindow_623864fedcc5c6d3b2bd358ab34bea45();
        startTimeStats.stopMeasure("Lcom/facebook/ads/MediaViewVideoRendererWithBackgroundPlayback;->onDetachedFromWindow()V");
    }

    @Override // com.facebook.ads.MediaViewVideoRenderer, android.widget.FrameLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        } else {
            setMeasuredDimension(0, 0);
        }
    }

    @Override // com.facebook.ads.MediaViewVideoRenderer
    public void onPrepared() {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/MediaViewVideoRendererWithBackgroundPlayback;->onPrepared()V");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            super.onPrepared();
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/MediaViewVideoRendererWithBackgroundPlayback;->onPrepared()V");
        safedk_MediaViewVideoRendererWithBackgroundPlayback_onPrepared_58756fbf421d815ec7ec82fb4926775e();
        startTimeStats.stopMeasure("Lcom/facebook/ads/MediaViewVideoRendererWithBackgroundPlayback;->onPrepared()V");
    }

    @Override // android.view.View
    protected void onVisibilityChanged(View view, int i) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/MediaViewVideoRendererWithBackgroundPlayback;->onVisibilityChanged(Landroid/view/View;I)V");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            super.onVisibilityChanged(view, i);
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/MediaViewVideoRendererWithBackgroundPlayback;->onVisibilityChanged(Landroid/view/View;I)V");
        safedk_MediaViewVideoRendererWithBackgroundPlayback_onVisibilityChanged_ff09a6774fa4a76fbc64a1b233556f15(view, i);
        startTimeStats.stopMeasure("Lcom/facebook/ads/MediaViewVideoRendererWithBackgroundPlayback;->onVisibilityChanged(Landroid/view/View;I)V");
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/MediaViewVideoRendererWithBackgroundPlayback;->onWindowFocusChanged(Z)V");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            super.onWindowFocusChanged(z);
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/MediaViewVideoRendererWithBackgroundPlayback;->onWindowFocusChanged(Z)V");
        safedk_MediaViewVideoRendererWithBackgroundPlayback_onWindowFocusChanged_daf814227aad2c2874c314cb0e845aa5(z);
        startTimeStats.stopMeasure("Lcom/facebook/ads/MediaViewVideoRendererWithBackgroundPlayback;->onWindowFocusChanged(Z)V");
    }

    protected void safedk_MediaViewVideoRendererWithBackgroundPlayback_a_a805c1a87c2f46e5d16f7a56de10eb6a() {
        super.a();
        this.d.a();
    }

    protected void safedk_MediaViewVideoRendererWithBackgroundPlayback_onAttachedToWindow_06687ed35b8e9551ab805c8ad189b01c() {
        super.onAttachedToWindow();
        this.d.c();
    }

    protected void safedk_MediaViewVideoRendererWithBackgroundPlayback_onDetachedFromWindow_623864fedcc5c6d3b2bd358ab34bea45() {
        this.d.d();
        super.onDetachedFromWindow();
    }

    public void safedk_MediaViewVideoRendererWithBackgroundPlayback_onPrepared_58756fbf421d815ec7ec82fb4926775e() {
        super.onPrepared();
        setOnTouchListener(new View.OnTouchListener() { // from class: com.facebook.ads.MediaViewVideoRendererWithBackgroundPlayback.1
            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View view, MotionEvent motionEvent) {
                return true;
            }
        });
        this.d.b();
    }

    protected void safedk_MediaViewVideoRendererWithBackgroundPlayback_onVisibilityChanged_ff09a6774fa4a76fbc64a1b233556f15(View p0, int p1) {
        super.onVisibilityChanged(p0, p1);
        this.d.e();
    }

    public void safedk_MediaViewVideoRendererWithBackgroundPlayback_onWindowFocusChanged_daf814227aad2c2874c314cb0e845aa5(boolean p0) {
        super.onWindowFocusChanged(p0);
        this.d.f();
    }

    protected void safedk_MediaViewVideoRendererWithBackgroundPlayback_setNativeAd_8d48d51266671cb2c9690eb0982fc965(NativeAd p0) {
        super.setNativeAd(p0);
        this.d.a(p0.f());
    }

    public boolean safedk_MediaViewVideoRendererWithBackgroundPlayback_shouldAllowBackgroundPlayback_f5a351e79aa05814083a2332a5d5e001() {
        return true;
    }

    @Override // com.facebook.ads.MediaViewVideoRenderer
    protected void setNativeAd(NativeAd nativeAd) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/MediaViewVideoRendererWithBackgroundPlayback;->setNativeAd(Lcom/facebook/ads/NativeAd;)V");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            super.setNativeAd(nativeAd);
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/MediaViewVideoRendererWithBackgroundPlayback;->setNativeAd(Lcom/facebook/ads/NativeAd;)V");
        safedk_MediaViewVideoRendererWithBackgroundPlayback_setNativeAd_8d48d51266671cb2c9690eb0982fc965(nativeAd);
        startTimeStats.stopMeasure("Lcom/facebook/ads/MediaViewVideoRendererWithBackgroundPlayback;->setNativeAd(Lcom/facebook/ads/NativeAd;)V");
    }

    @Override // com.facebook.ads.MediaViewVideoRenderer
    public boolean shouldAllowBackgroundPlayback() {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/MediaViewVideoRendererWithBackgroundPlayback;->shouldAllowBackgroundPlayback()Z");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            super.shouldAllowBackgroundPlayback();
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/MediaViewVideoRendererWithBackgroundPlayback;->shouldAllowBackgroundPlayback()Z");
        boolean zSafedk_MediaViewVideoRendererWithBackgroundPlayback_shouldAllowBackgroundPlayback_f5a351e79aa05814083a2332a5d5e001 = safedk_MediaViewVideoRendererWithBackgroundPlayback_shouldAllowBackgroundPlayback_f5a351e79aa05814083a2332a5d5e001();
        startTimeStats.stopMeasure("Lcom/facebook/ads/MediaViewVideoRendererWithBackgroundPlayback;->shouldAllowBackgroundPlayback()Z");
        return zSafedk_MediaViewVideoRendererWithBackgroundPlayback_shouldAllowBackgroundPlayback_f5a351e79aa05814083a2332a5d5e001;
    }
}
