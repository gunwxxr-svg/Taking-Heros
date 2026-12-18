package com.facebook.ads;

import android.annotation.TargetApi;
import android.content.Context;
import android.support.annotation.Nullable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.facebook.ads.internal.t.c;
import com.facebook.ads.internal.t.e;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes3.dex */
public final class DefaultMediaViewVideoRenderer extends MediaViewVideoRenderer {

    @Nullable
    private c d;

    private static class a implements c.a {
        private WeakReference<e> a;

        a(e eVar) {
            this.a = new WeakReference<>(eVar);
        }

        @Override // com.facebook.ads.internal.t.c.a
        public void a(boolean z) {
            if (this.a.get() != null) {
                this.a.get().a(z, false);
            }
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public DefaultMediaViewVideoRenderer(Context context) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/DefaultMediaViewVideoRenderer;-><init>(Landroid/content/Context;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, startTimeStats);
        startTimeStats.stopMeasure("Lcom/facebook/ads/DefaultMediaViewVideoRenderer;-><init>(Landroid/content/Context;)V");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public DefaultMediaViewVideoRenderer(Context context, AttributeSet attributeSet) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/DefaultMediaViewVideoRenderer;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, attributeSet, startTimeStats);
        startTimeStats.stopMeasure("Lcom/facebook/ads/DefaultMediaViewVideoRenderer;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public DefaultMediaViewVideoRenderer(Context context, AttributeSet attributeSet, int i) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/DefaultMediaViewVideoRenderer;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, attributeSet, i, startTimeStats);
        startTimeStats.stopMeasure("Lcom/facebook/ads/DefaultMediaViewVideoRenderer;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    @TargetApi(21)
    public DefaultMediaViewVideoRenderer(Context context, AttributeSet attributeSet, int i, int i2) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/DefaultMediaViewVideoRenderer;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, attributeSet, i, i2, startTimeStats);
        startTimeStats.stopMeasure("Lcom/facebook/ads/DefaultMediaViewVideoRenderer;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private DefaultMediaViewVideoRenderer(Context p1, AttributeSet p2, int p3, int p4, StartTimeStats p5) {
        super(p1, p2, p3, p4);
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/DefaultMediaViewVideoRenderer;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.facebook.ads|Lcom/facebook/ads/DefaultMediaViewVideoRenderer;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V")) {
            return;
        }
        super(p1, p2, p3, p4);
        this.d = new c(p1, this);
        setVolume(0.0f);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private DefaultMediaViewVideoRenderer(Context p1, AttributeSet p2, int p3, StartTimeStats p4) {
        super(p1, p2, p3);
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/DefaultMediaViewVideoRenderer;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.facebook.ads|Lcom/facebook/ads/DefaultMediaViewVideoRenderer;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V")) {
            return;
        }
        super(p1, p2, p3);
        this.d = new c(p1, this);
        setVolume(0.0f);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private DefaultMediaViewVideoRenderer(Context p1, AttributeSet p2, StartTimeStats p3) {
        super(p1, p2);
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/DefaultMediaViewVideoRenderer;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.facebook.ads|Lcom/facebook/ads/DefaultMediaViewVideoRenderer;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V")) {
            return;
        }
        super(p1, p2);
        this.d = new c(p1, this);
        setVolume(0.0f);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private DefaultMediaViewVideoRenderer(Context p1, StartTimeStats p2) {
        super(p1);
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/DefaultMediaViewVideoRenderer;-><init>(Landroid/content/Context;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.facebook.ads|Lcom/facebook/ads/DefaultMediaViewVideoRenderer;-><init>(Landroid/content/Context;)V")) {
            return;
        }
        super(p1);
        this.d = new c(p1, this);
        setVolume(0.0f);
    }

    @Override // com.facebook.ads.MediaViewVideoRenderer
    protected void a() {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/DefaultMediaViewVideoRenderer;->a()V");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            super.a();
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/DefaultMediaViewVideoRenderer;->a()V");
        safedk_DefaultMediaViewVideoRenderer_a_00f3908529816d08d79cd3b9d42aa300();
        startTimeStats.stopMeasure("Lcom/facebook/ads/DefaultMediaViewVideoRenderer;->a()V");
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/DefaultMediaViewVideoRenderer;->onAttachedToWindow()V");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            super.onAttachedToWindow();
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/DefaultMediaViewVideoRenderer;->onAttachedToWindow()V");
        safedk_DefaultMediaViewVideoRenderer_onAttachedToWindow_d8a0118f254a52f42fdb290b306988ce();
        startTimeStats.stopMeasure("Lcom/facebook/ads/DefaultMediaViewVideoRenderer;->onAttachedToWindow()V");
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/DefaultMediaViewVideoRenderer;->onDetachedFromWindow()V");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            super.onDetachedFromWindow();
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/DefaultMediaViewVideoRenderer;->onDetachedFromWindow()V");
        safedk_DefaultMediaViewVideoRenderer_onDetachedFromWindow_9e4a64c635bfa91d8237df6b6077db2f();
        startTimeStats.stopMeasure("Lcom/facebook/ads/DefaultMediaViewVideoRenderer;->onDetachedFromWindow()V");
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
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/DefaultMediaViewVideoRenderer;->onPrepared()V");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            super.onPrepared();
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/DefaultMediaViewVideoRenderer;->onPrepared()V");
        safedk_DefaultMediaViewVideoRenderer_onPrepared_df7005348c3c7ae7133283c3ae60289d();
        startTimeStats.stopMeasure("Lcom/facebook/ads/DefaultMediaViewVideoRenderer;->onPrepared()V");
    }

    @Override // android.view.View
    protected void onVisibilityChanged(View view, int i) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/DefaultMediaViewVideoRenderer;->onVisibilityChanged(Landroid/view/View;I)V");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            super.onVisibilityChanged(view, i);
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/DefaultMediaViewVideoRenderer;->onVisibilityChanged(Landroid/view/View;I)V");
        safedk_DefaultMediaViewVideoRenderer_onVisibilityChanged_080dea4982bd0dc72cd3b2533e132eee(view, i);
        startTimeStats.stopMeasure("Lcom/facebook/ads/DefaultMediaViewVideoRenderer;->onVisibilityChanged(Landroid/view/View;I)V");
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/DefaultMediaViewVideoRenderer;->onWindowFocusChanged(Z)V");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            super.onWindowFocusChanged(z);
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/DefaultMediaViewVideoRenderer;->onWindowFocusChanged(Z)V");
        safedk_DefaultMediaViewVideoRenderer_onWindowFocusChanged_9121cefe36b6904a1c9b3f09cee3bb3d(z);
        startTimeStats.stopMeasure("Lcom/facebook/ads/DefaultMediaViewVideoRenderer;->onWindowFocusChanged(Z)V");
    }

    protected void safedk_DefaultMediaViewVideoRenderer_a_00f3908529816d08d79cd3b9d42aa300() {
        super.a();
        if (this.d != null) {
            this.d.a();
        }
    }

    protected void safedk_DefaultMediaViewVideoRenderer_onAttachedToWindow_d8a0118f254a52f42fdb290b306988ce() {
        super.onAttachedToWindow();
        if (this.d != null) {
            this.d.c();
        }
    }

    protected void safedk_DefaultMediaViewVideoRenderer_onDetachedFromWindow_9e4a64c635bfa91d8237df6b6077db2f() {
        if (this.d != null) {
            this.d.d();
        }
        super.onDetachedFromWindow();
    }

    public void safedk_DefaultMediaViewVideoRenderer_onPrepared_df7005348c3c7ae7133283c3ae60289d() {
        super.onPrepared();
        setOnTouchListener(new View.OnTouchListener() { // from class: com.facebook.ads.DefaultMediaViewVideoRenderer.1
            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View view, MotionEvent motionEvent) {
                return true;
            }
        });
        if (this.d != null) {
            this.d.b();
        }
    }

    protected void safedk_DefaultMediaViewVideoRenderer_onVisibilityChanged_080dea4982bd0dc72cd3b2533e132eee(View p0, int p1) {
        super.onVisibilityChanged(p0, p1);
        if (this.d != null) {
            this.d.e();
        }
    }

    public void safedk_DefaultMediaViewVideoRenderer_onWindowFocusChanged_9121cefe36b6904a1c9b3f09cee3bb3d(boolean p0) {
        super.onWindowFocusChanged(p0);
        if (this.d != null) {
            this.d.f();
        }
    }

    protected void safedk_DefaultMediaViewVideoRenderer_setNativeAd_327c2a0771c0235601c34676730f9c1a(NativeAd p0) {
        super.setNativeAd(p0);
        if (this.d != null) {
            this.d.a(p0.f(), new a(p0.f()));
        }
    }

    @Override // com.facebook.ads.MediaViewVideoRenderer
    protected void setNativeAd(NativeAd nativeAd) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/DefaultMediaViewVideoRenderer;->setNativeAd(Lcom/facebook/ads/NativeAd;)V");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            super.setNativeAd(nativeAd);
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/DefaultMediaViewVideoRenderer;->setNativeAd(Lcom/facebook/ads/NativeAd;)V");
        safedk_DefaultMediaViewVideoRenderer_setNativeAd_327c2a0771c0235601c34676730f9c1a(nativeAd);
        startTimeStats.stopMeasure("Lcom/facebook/ads/DefaultMediaViewVideoRenderer;->setNativeAd(Lcom/facebook/ads/NativeAd;)V");
    }
}
