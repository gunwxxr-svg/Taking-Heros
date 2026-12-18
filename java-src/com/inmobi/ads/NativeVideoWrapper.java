package com.inmobi.ads;

import android.content.Context;
import android.graphics.Bitmap;
import android.support.annotation.NonNull;
import android.view.View;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import com.safedk.android.SafeDK;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes5.dex */
public class NativeVideoWrapper extends RelativeLayout {
    private static final String b = null;
    NativeVideoView a;
    private ImageView c;
    private ProgressBar d;
    private NativeVideoController e;
    private bd f;

    static {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/ads/NativeVideoWrapper;-><clinit>()V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/ads/NativeVideoWrapper;-><clinit>()V");
            safedk_NativeVideoWrapper_clinit_a634d4e9ba5b373abda5b91a772ad939();
            startTimeStats.stopMeasure("Lcom/inmobi/ads/NativeVideoWrapper;-><clinit>()V");
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public NativeVideoWrapper(Context context) {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/ads/NativeVideoWrapper;-><init>(Landroid/content/Context;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, startTimeStats);
        startTimeStats.stopMeasure("Lcom/inmobi/ads/NativeVideoWrapper;-><init>(Landroid/content/Context;)V");
    }

    @NonNull
    public ImageView getPoster() {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/ads/NativeVideoWrapper;->getPoster()Landroid/widget/ImageView;");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            return new ImageView(SafeDK.getInstance().getApplicationContext());
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/ads/NativeVideoWrapper;->getPoster()Landroid/widget/ImageView;");
        ImageView imageViewSafedk_NativeVideoWrapper_getPoster_7def383123a462a6237773eb9ea89077 = safedk_NativeVideoWrapper_getPoster_7def383123a462a6237773eb9ea89077();
        startTimeStats.stopMeasure("Lcom/inmobi/ads/NativeVideoWrapper;->getPoster()Landroid/widget/ImageView;");
        return imageViewSafedk_NativeVideoWrapper_getPoster_7def383123a462a6237773eb9ea89077;
    }

    @NonNull
    public ProgressBar getProgressBar() {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/ads/NativeVideoWrapper;->getProgressBar()Landroid/widget/ProgressBar;");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            return new ProgressBar(SafeDK.getInstance().getApplicationContext());
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/ads/NativeVideoWrapper;->getProgressBar()Landroid/widget/ProgressBar;");
        ProgressBar progressBarSafedk_NativeVideoWrapper_getProgressBar_80ac7d39e60466a898149bf5a349713b = safedk_NativeVideoWrapper_getProgressBar_80ac7d39e60466a898149bf5a349713b();
        startTimeStats.stopMeasure("Lcom/inmobi/ads/NativeVideoWrapper;->getProgressBar()Landroid/widget/ProgressBar;");
        return progressBarSafedk_NativeVideoWrapper_getProgressBar_80ac7d39e60466a898149bf5a349713b;
    }

    public NativeVideoController getVideoController() {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/ads/NativeVideoWrapper;->getVideoController()Lcom/inmobi/ads/NativeVideoController;");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            return (NativeVideoController) DexBridge.generateEmptyObject("Lcom/inmobi/ads/NativeVideoController;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/ads/NativeVideoWrapper;->getVideoController()Lcom/inmobi/ads/NativeVideoController;");
        NativeVideoController nativeVideoControllerSafedk_NativeVideoWrapper_getVideoController_fe1863591eb2065aca727397d49cd3b9 = safedk_NativeVideoWrapper_getVideoController_fe1863591eb2065aca727397d49cd3b9();
        startTimeStats.stopMeasure("Lcom/inmobi/ads/NativeVideoWrapper;->getVideoController()Lcom/inmobi/ads/NativeVideoController;");
        return nativeVideoControllerSafedk_NativeVideoWrapper_getVideoController_fe1863591eb2065aca727397d49cd3b9;
    }

    @NonNull
    public NativeVideoView getVideoView() {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/ads/NativeVideoWrapper;->getVideoView()Lcom/inmobi/ads/NativeVideoView;");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            return (NativeVideoView) DexBridge.generateEmptyObject("Lcom/inmobi/ads/NativeVideoView;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/ads/NativeVideoWrapper;->getVideoView()Lcom/inmobi/ads/NativeVideoView;");
        NativeVideoView nativeVideoViewSafedk_NativeVideoWrapper_getVideoView_0d670b755a58265c311a7e5fc24cccc7 = safedk_NativeVideoWrapper_getVideoView_0d670b755a58265c311a7e5fc24cccc7();
        startTimeStats.stopMeasure("Lcom/inmobi/ads/NativeVideoWrapper;->getVideoView()Lcom/inmobi/ads/NativeVideoView;");
        return nativeVideoViewSafedk_NativeVideoWrapper_getVideoView_0d670b755a58265c311a7e5fc24cccc7;
    }

    @Override // android.widget.RelativeLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        } else {
            setMeasuredDimension(0, 0);
        }
    }

    public void setPosterImage(@NonNull Bitmap bitmap) {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/ads/NativeVideoWrapper;->setPosterImage(Landroid/graphics/Bitmap;)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/ads/NativeVideoWrapper;->setPosterImage(Landroid/graphics/Bitmap;)V");
            safedk_NativeVideoWrapper_setPosterImage_10d15a2f7fac2eaa1adb6b86b9c94385(bitmap);
            startTimeStats.stopMeasure("Lcom/inmobi/ads/NativeVideoWrapper;->setPosterImage(Landroid/graphics/Bitmap;)V");
        }
    }

    public void setVideoEventListener(bd bdVar) {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/ads/NativeVideoWrapper;->setVideoEventListener(Lcom/inmobi/ads/bd;)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/ads/NativeVideoWrapper;->setVideoEventListener(Lcom/inmobi/ads/bd;)V");
            safedk_NativeVideoWrapper_setVideoEventListener_115c0b45ec750a740ea88456595751f6(bdVar);
            startTimeStats.stopMeasure("Lcom/inmobi/ads/NativeVideoWrapper;->setVideoEventListener(Lcom/inmobi/ads/bd;)V");
        }
    }

    static void safedk_NativeVideoWrapper_clinit_a634d4e9ba5b373abda5b91a772ad939() {
        b = NativeVideoWrapper.class.getSimpleName();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private NativeVideoWrapper(Context p1, StartTimeStats p2) {
        super(p1);
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/ads/NativeVideoWrapper;-><init>(Landroid/content/Context;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.inmobi|Lcom/inmobi/ads/NativeVideoWrapper;-><init>(Landroid/content/Context;)V")) {
            return;
        }
        super(p1);
        this.a = new NativeVideoView(getContext());
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
        layoutParams.addRule(13);
        View view = this.a;
        if (view != null) {
            addView(view, layoutParams);
        }
        this.c = new ImageView(getContext());
        this.c.setScaleType(ImageView.ScaleType.FIT_XY);
        this.c.setVisibility(8);
        View view2 = this.c;
        if (view2 != null) {
            addView(view2, layoutParams);
        }
        this.d = new ProgressBar(getContext());
        this.d.setVisibility(8);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams2.addRule(13);
        View view3 = this.d;
        if (view3 != null) {
            addView(view3, layoutParams2);
        }
        this.e = new NativeVideoController(getContext());
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-1, -1);
        layoutParams3.addRule(13);
        this.a.setMediaController(this.e);
        View view4 = this.e;
        if (view4 != null) {
            addView(view4, layoutParams3);
        }
    }

    public void safedk_NativeVideoWrapper_setPosterImage_10d15a2f7fac2eaa1adb6b86b9c94385(Bitmap p0) {
        this.c.setImageBitmap(p0);
    }

    @NonNull
    public NativeVideoView safedk_NativeVideoWrapper_getVideoView_0d670b755a58265c311a7e5fc24cccc7() {
        return this.a;
    }

    @NonNull
    public ImageView safedk_NativeVideoWrapper_getPoster_7def383123a462a6237773eb9ea89077() {
        return this.c;
    }

    @NonNull
    public ProgressBar safedk_NativeVideoWrapper_getProgressBar_80ac7d39e60466a898149bf5a349713b() {
        return this.d;
    }

    public NativeVideoController safedk_NativeVideoWrapper_getVideoController_fe1863591eb2065aca727397d49cd3b9() {
        return this.e;
    }

    public void safedk_NativeVideoWrapper_setVideoEventListener_115c0b45ec750a740ea88456595751f6(bd p0) {
        this.f = p0;
    }
}
