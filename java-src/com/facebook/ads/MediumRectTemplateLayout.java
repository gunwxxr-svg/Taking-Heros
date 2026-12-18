package com.facebook.ads;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import com.facebook.ads.internal.t.a;
import com.facebook.ads.internal.t.j;
import com.facebook.ads.internal.w.b.x;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes3.dex */
public class MediumRectTemplateLayout extends NativeAdLayout {
    private static final int a = 0;
    private static final int b = 0;
    private final a c;

    static {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/MediumRectTemplateLayout;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/MediumRectTemplateLayout;-><clinit>()V");
            safedk_MediumRectTemplateLayout_clinit_492b5acc164ab607ff56d16ebbda0311();
            startTimeStats.stopMeasure("Lcom/facebook/ads/MediumRectTemplateLayout;-><clinit>()V");
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    MediumRectTemplateLayout(Context context, NativeAd nativeAd, j jVar) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/MediumRectTemplateLayout;-><init>(Landroid/content/Context;Lcom/facebook/ads/NativeAd;Lcom/facebook/ads/internal/t/j;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, nativeAd, jVar, startTimeStats);
        startTimeStats.stopMeasure("Lcom/facebook/ads/MediumRectTemplateLayout;-><init>(Landroid/content/Context;Lcom/facebook/ads/NativeAd;Lcom/facebook/ads/internal/t/j;)V");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private MediumRectTemplateLayout(Context p1, NativeAd p2, j p3, StartTimeStats p4) {
        super(p1);
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/MediumRectTemplateLayout;-><init>(Landroid/content/Context;Lcom/facebook/ads/NativeAd;Lcom/facebook/ads/internal/t/j;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.facebook.ads|Lcom/facebook/ads/MediumRectTemplateLayout;-><init>(Landroid/content/Context;Lcom/facebook/ads/NativeAd;Lcom/facebook/ads/internal/t/j;)V")) {
            return;
        }
        super(p1);
        MediaView mediaView = new MediaView(getContext());
        MediaView mediaView2 = new MediaView(getContext());
        AdOptionsView adOptionsView = new AdOptionsView(getContext(), p2, this);
        adOptionsView.setIconColor(p3.c());
        this.c = new a(p1, p2.f(), adOptionsView, mediaView2, mediaView, p2.e().a(), p3);
        setMinWidth(a);
        setMaxWidth(b);
        x.a((View) this, p3.b());
        p2.registerViewForInteraction(this, mediaView2, mediaView, this.c.getViewsForInteraction());
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        layoutParams.gravity = 17;
        View view = this.c;
        if (view != null) {
            addView(view, layoutParams);
        }
    }

    static void safedk_MediumRectTemplateLayout_clinit_492b5acc164ab607ff56d16ebbda0311() {
        a = (int) (x.b * 280.0f);
        b = (int) (x.b * 375.0f);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/MediumRectTemplateLayout;->onDetachedFromWindow()V");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            super.onDetachedFromWindow();
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/MediumRectTemplateLayout;->onDetachedFromWindow()V");
        safedk_MediumRectTemplateLayout_onDetachedFromWindow_356a02e4b7da79b6e841798a2e8f6116();
        startTimeStats.stopMeasure("Lcom/facebook/ads/MediumRectTemplateLayout;->onDetachedFromWindow()V");
    }

    @Override // com.facebook.ads.NativeAdLayout, android.widget.FrameLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        } else {
            setMeasuredDimension(0, 0);
        }
    }

    protected void safedk_MediumRectTemplateLayout_onDetachedFromWindow_356a02e4b7da79b6e841798a2e8f6116() {
        super.onDetachedFromWindow();
        this.c.a();
    }
}
