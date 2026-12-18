package com.facebook.ads;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import com.facebook.ads.internal.t.a;
import com.facebook.ads.internal.t.j;
import com.facebook.ads.internal.t.k;
import com.facebook.ads.internal.view.h.b;
import com.facebook.ads.internal.view.h.c;
import com.facebook.ads.internal.w.b.x;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes.dex */
public class BannerTemplateLayout extends NativeAdLayout {
    private static final int a = 0;
    private static final int b = 0;
    private final c c;

    static {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/BannerTemplateLayout;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/BannerTemplateLayout;-><clinit>()V");
            safedk_BannerTemplateLayout_clinit_023733ae4c53679b7c27afe50f60ae7d();
            startTimeStats.stopMeasure("Lcom/facebook/ads/BannerTemplateLayout;-><clinit>()V");
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    BannerTemplateLayout(Context context, NativeBannerAd nativeBannerAd, j jVar) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/BannerTemplateLayout;-><init>(Landroid/content/Context;Lcom/facebook/ads/NativeBannerAd;Lcom/facebook/ads/internal/t/j;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, nativeBannerAd, jVar, startTimeStats);
        startTimeStats.stopMeasure("Lcom/facebook/ads/BannerTemplateLayout;-><init>(Landroid/content/Context;Lcom/facebook/ads/NativeBannerAd;Lcom/facebook/ads/internal/t/j;)V");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private BannerTemplateLayout(Context p1, NativeBannerAd p2, j p3, StartTimeStats p4) {
        super(p1);
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/BannerTemplateLayout;-><init>(Landroid/content/Context;Lcom/facebook/ads/NativeBannerAd;Lcom/facebook/ads/internal/t/j;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.facebook.ads|Lcom/facebook/ads/BannerTemplateLayout;-><init>(Landroid/content/Context;Lcom/facebook/ads/NativeBannerAd;Lcom/facebook/ads/internal/t/j;)V")) {
            return;
        }
        super(p1);
        MediaView mediaView = new MediaView(getContext());
        AdOptionsView adOptionsView = new AdOptionsView(getContext(), p2, this);
        adOptionsView.setIconColor(p3.c());
        k kVarA = p2.a().a();
        if (kVarA == k.e) {
            this.c = new b(p1, p2.f(), p3, kVarA, mediaView, adOptionsView);
            setMinWidth(a);
        } else {
            this.c = new a(p1, p2.f(), adOptionsView, null, mediaView, kVarA, p3);
            setMinWidth(a);
            setMaxWidth(b);
        }
        x.a((View) this, p3.b());
        p2.registerViewForInteraction(this, mediaView, this.c.getViewsForInteraction());
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        layoutParams.gravity = 17;
        View view = this.c.getView();
        if (view != null) {
            addView(view, layoutParams);
        }
    }

    static void safedk_BannerTemplateLayout_clinit_023733ae4c53679b7c27afe50f60ae7d() {
        a = (int) (x.b * 280.0f);
        b = (int) (x.b * 375.0f);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/BannerTemplateLayout;->onDetachedFromWindow()V");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            super.onDetachedFromWindow();
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/BannerTemplateLayout;->onDetachedFromWindow()V");
        safedk_BannerTemplateLayout_onDetachedFromWindow_dd2244f33e3d74352c89447588b0ab05();
        startTimeStats.stopMeasure("Lcom/facebook/ads/BannerTemplateLayout;->onDetachedFromWindow()V");
    }

    @Override // com.facebook.ads.NativeAdLayout, android.widget.FrameLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        } else {
            setMeasuredDimension(0, 0);
        }
    }

    protected void safedk_BannerTemplateLayout_onDetachedFromWindow_dd2244f33e3d74352c89447588b0ab05() {
        super.onDetachedFromWindow();
        this.c.a();
    }
}
