package com.facebook.ads.internal.view.i.a;

import android.content.Context;
import android.support.annotation.Nullable;
import android.util.AttributeSet;
import android.widget.RelativeLayout;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes3.dex */
public abstract class c extends RelativeLayout implements b {

    @Nullable
    private com.facebook.ads.internal.view.i.a a;

    /* JADX WARN: Illegal instructions before constructor call */
    public c(Context context) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/a/c;-><init>(Landroid/content/Context;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, startTimeStats);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/i/a/c;-><init>(Landroid/content/Context;)V");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public c(Context context, AttributeSet attributeSet, int i) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/a/c;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, attributeSet, i, startTimeStats);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/i/a/c;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private c(Context p1, AttributeSet p2, int p3, StartTimeStats p4) {
        super(p1, p2, p3);
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/a/c;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.facebook.ads|Lcom/facebook/ads/internal/view/i/a/c;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V")) {
        } else {
            super(p1, p2, p3);
            setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private c(Context p1, StartTimeStats p2) {
        super(p1);
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/a/c;-><init>(Landroid/content/Context;)V");
        if (DexBridge.startMeasureIfSDKEnabled("com.facebook.ads|Lcom/facebook/ads/internal/view/i/a/c;-><init>(Landroid/content/Context;)V")) {
            super(p1);
        }
    }

    protected void a() {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/a/c;->a()V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/i/a/c;->a()V");
            safedk_c_a_d5039f51686a7edf651ba03fdc6b7bf4();
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/i/a/c;->a()V");
        }
    }

    @Override // com.facebook.ads.internal.view.i.a.b
    public void a(com.facebook.ads.internal.view.i.a aVar) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/a/c;->a(Lcom/facebook/ads/internal/view/i/a;)V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/i/a/c;->a(Lcom/facebook/ads/internal/view/i/a;)V");
            safedk_c_a_01a5b200bac400d7d54bab48c80a7942(aVar);
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/i/a/c;->a(Lcom/facebook/ads/internal/view/i/a;)V");
        }
    }

    protected void b() {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/a/c;->b()V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/i/a/c;->b()V");
            safedk_c_b_fe526dc1001b844e9e60e01e6833ec42();
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/i/a/c;->b()V");
        }
    }

    @Override // com.facebook.ads.internal.view.i.a.b
    public void b(com.facebook.ads.internal.view.i.a aVar) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/a/c;->b(Lcom/facebook/ads/internal/view/i/a;)V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/i/a/c;->b(Lcom/facebook/ads/internal/view/i/a;)V");
            safedk_c_b_9b140655099e3e76a3c8a37e7cd9e10f(aVar);
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/i/a/c;->b(Lcom/facebook/ads/internal/view/i/a;)V");
        }
    }

    @Nullable
    protected com.facebook.ads.internal.view.i.a getVideoView() {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/a/c;->getVideoView()Lcom/facebook/ads/internal/view/i/a;");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return (com.facebook.ads.internal.view.i.a) DexBridge.generateEmptyObject("Lcom/facebook/ads/internal/view/i/a;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/i/a/c;->getVideoView()Lcom/facebook/ads/internal/view/i/a;");
        com.facebook.ads.internal.view.i.a aVarSafedk_c_getVideoView_8c63f5a9b0d1f365a0b2213ed1b67a54 = safedk_c_getVideoView_8c63f5a9b0d1f365a0b2213ed1b67a54();
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/i/a/c;->getVideoView()Lcom/facebook/ads/internal/view/i/a;");
        return aVarSafedk_c_getVideoView_8c63f5a9b0d1f365a0b2213ed1b67a54;
    }

    @Override // android.widget.RelativeLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        } else {
            setMeasuredDimension(0, 0);
        }
    }

    public void safedk_c_a_01a5b200bac400d7d54bab48c80a7942(com.facebook.ads.internal.view.i.a p0) {
        this.a = p0;
        a();
    }

    protected void safedk_c_a_d5039f51686a7edf651ba03fdc6b7bf4() {
    }

    public void safedk_c_b_9b140655099e3e76a3c8a37e7cd9e10f(com.facebook.ads.internal.view.i.a p0) {
        b();
        this.a = null;
    }

    protected void safedk_c_b_fe526dc1001b844e9e60e01e6833ec42() {
    }

    @Nullable
    protected com.facebook.ads.internal.view.i.a safedk_c_getVideoView_8c63f5a9b0d1f365a0b2213ed1b67a54() {
        return this.a;
    }
}
