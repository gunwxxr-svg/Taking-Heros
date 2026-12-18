package com.facebook.ads.internal.view;

import android.content.Context;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes4.dex */
public final class d extends RecyclerView {
    /* JADX WARN: Illegal instructions before constructor call */
    public d(Context context) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/d;-><init>(Landroid/content/Context;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, startTimeStats);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/d;-><init>(Landroid/content/Context;)V");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private d(Context p1, StartTimeStats p2) {
        super(p1);
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/d;-><init>(Landroid/content/Context;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.facebook.ads|Lcom/facebook/ads/internal/view/d;-><init>(Landroid/content/Context;)V")) {
        } else {
            super(p1);
            setCarouselLayoutManager(p1);
        }
    }

    private void safedk_d_setCarouselLayoutManager_18f2697b2f918b52bcdfc402e8f1b582(Context p0) {
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(p0, 0, false);
        linearLayoutManager.setAutoMeasureEnabled(true);
        super.setLayoutManager(linearLayoutManager);
    }

    private void setCarouselLayoutManager(Context context) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/d;->setCarouselLayoutManager(Landroid/content/Context;)V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/d;->setCarouselLayoutManager(Landroid/content/Context;)V");
            safedk_d_setCarouselLayoutManager_18f2697b2f918b52bcdfc402e8f1b582(context);
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/d;->setCarouselLayoutManager(Landroid/content/Context;)V");
        }
    }

    @Override // android.support.v7.widget.RecyclerView
    public LinearLayoutManager getLayoutManager() {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/d;->getLayoutManager()Landroid/support/v7/widget/LinearLayoutManager;");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            super.getLayoutManager();
            return (LinearLayoutManager) DexBridge.generateEmptyObject("Landroid/support/v7/widget/LinearLayoutManager;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/d;->getLayoutManager()Landroid/support/v7/widget/LinearLayoutManager;");
        LinearLayoutManager linearLayoutManagerSafedk_d_getLayoutManager_a0ae9747e9375511fb5909ff57c709af = safedk_d_getLayoutManager_a0ae9747e9375511fb5909ff57c709af();
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/d;->getLayoutManager()Landroid/support/v7/widget/LinearLayoutManager;");
        return linearLayoutManagerSafedk_d_getLayoutManager_a0ae9747e9375511fb5909ff57c709af;
    }

    @Override // android.support.v7.widget.RecyclerView
    public /* bridge */ /* synthetic */ RecyclerView.LayoutManager getLayoutManager() {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/d;->getLayoutManager()Landroid/support/v7/widget/RecyclerView$LayoutManager;");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            super.getLayoutManager();
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/d;->getLayoutManager()Landroid/support/v7/widget/RecyclerView$LayoutManager;");
        RecyclerView.LayoutManager layoutManagerSafedk_d_getLayoutManager_1776ebdcac36af3dcc9a415ca563fa26 = safedk_d_getLayoutManager_1776ebdcac36af3dcc9a415ca563fa26();
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/d;->getLayoutManager()Landroid/support/v7/widget/RecyclerView$LayoutManager;");
        return layoutManagerSafedk_d_getLayoutManager_1776ebdcac36af3dcc9a415ca563fa26;
    }

    @Override // android.support.v7.widget.RecyclerView, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        } else {
            setMeasuredDimension(0, 0);
        }
    }

    public RecyclerView.LayoutManager safedk_d_getLayoutManager_1776ebdcac36af3dcc9a415ca563fa26() {
        return getLayoutManager();
    }

    public LinearLayoutManager safedk_d_getLayoutManager_a0ae9747e9375511fb5909ff57c709af() {
        return (LinearLayoutManager) super.getLayoutManager();
    }

    public void safedk_d_setLayoutManager_cfb8cfc359cc441b8c95eafaf85f9d93(RecyclerView.LayoutManager p0) {
    }

    @Override // android.support.v7.widget.RecyclerView
    public void setLayoutManager(RecyclerView.LayoutManager layoutManager) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/d;->setLayoutManager(Landroid/support/v7/widget/RecyclerView$LayoutManager;)V");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            super.setLayoutManager(layoutManager);
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/d;->setLayoutManager(Landroid/support/v7/widget/RecyclerView$LayoutManager;)V");
        safedk_d_setLayoutManager_cfb8cfc359cc441b8c95eafaf85f9d93(layoutManager);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/d;->setLayoutManager(Landroid/support/v7/widget/RecyclerView$LayoutManager;)V");
    }
}
