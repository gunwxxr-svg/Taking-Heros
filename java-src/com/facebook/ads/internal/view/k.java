package com.facebook.ads.internal.view;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.safedk.android.SafeDK;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes4.dex */
public class k extends com.facebook.ads.internal.t.f {
    private static final int a = 0;
    private final ImageView b;

    static {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/k;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/k;-><clinit>()V");
            safedk_k_clinit_e42c97087253de86a580f531f2a1d632();
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/k;-><clinit>()V");
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public k(Context context) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/k;-><init>(Landroid/content/Context;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, startTimeStats);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/k;-><init>(Landroid/content/Context;)V");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private k(Context p1, StartTimeStats p2) {
        super(p1);
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/k;-><init>(Landroid/content/Context;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.facebook.ads|Lcom/facebook/ads/internal/view/k;-><init>(Landroid/content/Context;)V")) {
            return;
        }
        super(p1);
        this.b = new x(p1);
        this.b.setScaleType(ImageView.ScaleType.CENTER_CROP);
        com.facebook.ads.internal.w.b.j.a(this.b, com.facebook.ads.internal.w.b.j.n);
        ImageView imageView = this.b;
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
        if (imageView != null) {
            addView(imageView, layoutParams);
        }
        com.facebook.ads.internal.w.b.x.a(this.b, -2130706433);
        setPadding(a, a, a, a);
    }

    static void safedk_k_clinit_e42c97087253de86a580f531f2a1d632() {
        a = (int) (1.0f * com.facebook.ads.internal.w.b.x.b);
    }

    @Override // com.facebook.ads.internal.t.f
    public View getAdContentsView() {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/k;->getAdContentsView()Landroid/view/View;");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return new View(SafeDK.getInstance().getApplicationContext());
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/k;->getAdContentsView()Landroid/view/View;");
        View viewSafedk_k_getAdContentsView_ffe1782b2a9641d3618cb466328e8129 = safedk_k_getAdContentsView_ffe1782b2a9641d3618cb466328e8129();
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/k;->getAdContentsView()Landroid/view/View;");
        return viewSafedk_k_getAdContentsView_ffe1782b2a9641d3618cb466328e8129;
    }

    public ImageView getImageCardView() {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/k;->getImageCardView()Landroid/widget/ImageView;");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return new ImageView(SafeDK.getInstance().getApplicationContext());
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/k;->getImageCardView()Landroid/widget/ImageView;");
        ImageView imageViewSafedk_k_getImageCardView_1e64d70d4c688a8f953f37423115d806 = safedk_k_getImageCardView_1e64d70d4c688a8f953f37423115d806();
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/k;->getImageCardView()Landroid/widget/ImageView;");
        return imageViewSafedk_k_getImageCardView_1e64d70d4c688a8f953f37423115d806;
    }

    @Override // com.facebook.ads.internal.t.f, android.widget.RelativeLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        } else {
            setMeasuredDimension(0, 0);
        }
    }

    public View safedk_k_getAdContentsView_ffe1782b2a9641d3618cb466328e8129() {
        return this.b;
    }

    public ImageView safedk_k_getImageCardView_1e64d70d4c688a8f953f37423115d806() {
        return this.b;
    }
}
