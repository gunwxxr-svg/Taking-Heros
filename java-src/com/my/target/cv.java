package com.my.target;

import android.annotation.TargetApi;
import android.content.Context;
import android.media.MediaPlayer;
import android.net.Uri;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.view.Surface;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.lang.ref.SoftReference;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: NativeAdVideoTextureView.java */
/* JADX INFO: loaded from: classes4.dex */
@TargetApi(14)
public final class cv extends cc {

    @Nullable
    private static SoftReference<cv> V;

    @Nullable
    private static WeakReference<com.my.target.core.controllers.a> W;

    @NonNull
    private final Runnable a_;

    @NonNull
    private final ck b_;
    private boolean c_;

    /* JADX WARN: Illegal instructions before constructor call */
    private cv(@NonNull Context context) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/cv;-><init>(Landroid/content/Context;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, startTimeStats);
        startTimeStats.stopMeasure("Lcom/my/target/cv;-><init>(Landroid/content/Context;)V");
    }

    static /* synthetic */ void a(cv cvVar) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/cv;->a(Lcom/my/target/cv;)V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/cv;->a(Lcom/my/target/cv;)V");
            safedk_cv_a_7f9b54472af43e1b2dfb19b941ce8294(cvVar);
            startTimeStats.stopMeasure("Lcom/my/target/cv;->a(Lcom/my/target/cv;)V");
        }
    }

    @NonNull
    public static cv b(@Nullable com.my.target.core.controllers.a aVar, @NonNull Context context) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/cv;->b(Lcom/my/target/core/controllers/a;Landroid/content/Context;)Lcom/my/target/cv;");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            return (cv) DexBridge.generateEmptyObject("Lcom/my/target/cv;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.my.target", "Lcom/my/target/cv;->b(Lcom/my/target/core/controllers/a;Landroid/content/Context;)Lcom/my/target/cv;");
        cv cvVarSafedk_cv_b_77049690df5028cd10ae075fbcb0c1cf = safedk_cv_b_77049690df5028cd10ae075fbcb0c1cf(aVar, context);
        startTimeStats.stopMeasure("Lcom/my/target/cv;->b(Lcom/my/target/core/controllers/a;Landroid/content/Context;)Lcom/my/target/cv;");
        return cvVarSafedk_cv_b_77049690df5028cd10ae075fbcb0c1cf;
    }

    public static void o(@Nullable com.my.target.core.controllers.a aVar) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/cv;->o(Lcom/my/target/core/controllers/a;)V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/cv;->o(Lcom/my/target/core/controllers/a;)V");
            safedk_cv_o_2472c540e1339c595e64543eab1ffee4(aVar);
            startTimeStats.stopMeasure("Lcom/my/target/cv;->o(Lcom/my/target/core/controllers/a;)V");
        }
    }

    private void x() {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/cv;->x()V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/cv;->x()V");
            safedk_cv_x_c1a2cdc75a7e7a832a05b13fbf47dd21();
            startTimeStats.stopMeasure("Lcom/my/target/cv;->x()V");
        }
    }

    private void y() {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/cv;->y()V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/cv;->y()V");
            safedk_cv_y_ee2ef252e3895d86bb66c78e98f998ce();
            startTimeStats.stopMeasure("Lcom/my/target/cv;->y()V");
        }
    }

    @Override // com.my.target.cc
    protected final void a(@NonNull MediaPlayer mediaPlayer) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/cv;->a(Landroid/media/MediaPlayer;)V");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            super.a(mediaPlayer);
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.my.target", "Lcom/my/target/cv;->a(Landroid/media/MediaPlayer;)V");
        safedk_cv_a_22bfa6148cb1fd5715a2af2f141274bb(mediaPlayer);
        startTimeStats.stopMeasure("Lcom/my/target/cv;->a(Landroid/media/MediaPlayer;)V");
    }

    @Override // com.my.target.cc
    protected final void a(@NonNull Surface s) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/cv;->a(Landroid/view/Surface;)V");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            super.a(s);
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.my.target", "Lcom/my/target/cv;->a(Landroid/view/Surface;)V");
        safedk_cv_a_60599bb02117066f8f82e6a2a2df680e(s);
        startTimeStats.stopMeasure("Lcom/my/target/cv;->a(Landroid/view/Surface;)V");
    }

    @Override // com.my.target.cc
    protected final void a(@Nullable Surface s, @NonNull Uri uri) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/cv;->a(Landroid/view/Surface;Landroid/net/Uri;)V");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            super.a(s, uri);
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.my.target", "Lcom/my/target/cv;->a(Landroid/view/Surface;Landroid/net/Uri;)V");
        safedk_cv_a_d3ee1895d4e2bcc5a37d00a2cc6dd6c0(s, uri);
        startTimeStats.stopMeasure("Lcom/my/target/cv;->a(Landroid/view/Surface;Landroid/net/Uri;)V");
    }

    @Override // com.my.target.cc
    public final void bm() {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/cv;->bm()V");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            super.bm();
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.my.target", "Lcom/my/target/cv;->bm()V");
        safedk_cv_bm_df069d6a68ba629089c86b6828280f50();
        startTimeStats.stopMeasure("Lcom/my/target/cv;->bm()V");
    }

    @Override // com.my.target.cc
    public final void j(boolean updateScreenshot) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/cv;->j(Z)V");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            super.j(updateScreenshot);
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.my.target", "Lcom/my/target/cv;->j(Z)V");
        safedk_cv_j_d9a1c5aa7c03f252835a4444e72f5b53(updateScreenshot);
        startTimeStats.stopMeasure("Lcom/my/target/cv;->j(Z)V");
    }

    @Override // com.my.target.cc
    public final void k(boolean notifyListener) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/cv;->k(Z)V");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            super.k(notifyListener);
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.my.target", "Lcom/my/target/cv;->k(Z)V");
        safedk_cv_k_46425de0f5bd7c25529671cb53226557(notifyListener);
        startTimeStats.stopMeasure("Lcom/my/target/cv;->k(Z)V");
    }

    @Override // com.my.target.cc, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (DexBridge.isSDKEnabled("com.my.target")) {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        } else {
            setMeasuredDimension(0, 0);
        }
    }

    static void safedk_cv_a_7f9b54472af43e1b2dfb19b941ce8294(cv p0) {
        p0.bn();
    }

    @NonNull
    public static cv safedk_cv_b_77049690df5028cd10ae075fbcb0c1cf(com.my.target.core.controllers.a p0, Context p1) {
        cv cvVar;
        if (V != null) {
            cvVar = V.get();
            if (cvVar != null && cvVar.getContext() != p1) {
                cvVar.k(true);
            }
        } else {
            cvVar = null;
        }
        cv cvVar2 = cvVar == null ? new cv(p1) : cvVar;
        V = new SoftReference<>(cvVar2);
        if (W != null) {
            com.my.target.core.controllers.a aVar = W.get();
            W.clear();
            W = null;
            if (aVar != null) {
                aVar.h();
            }
        }
        W = new WeakReference<>(p0);
        return cvVar2;
    }

    public static void safedk_cv_o_2472c540e1339c595e64543eab1ffee4(com.my.target.core.controllers.a p0) {
        if (W != null && W.get() == p0) {
            W.clear();
            W = null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private cv(Context p1, StartTimeStats p2) {
        super(p1);
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/cv;-><init>(Landroid/content/Context;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.my.target|Lcom/my/target/cv;-><init>(Landroid/content/Context;)V")) {
            return;
        }
        super(p1);
        this.b_ = ck.k(200);
        this.a_ = new a(this, (byte) 0);
        this.b_.d(this.a_);
    }

    public void safedk_cv_k_46425de0f5bd7c25529671cb53226557(boolean p0) {
        x();
        super.k(p0);
    }

    public void safedk_cv_bm_df069d6a68ba629089c86b6828280f50() {
        x();
        super.bm();
    }

    public void safedk_cv_j_d9a1c5aa7c03f252835a4444e72f5b53(boolean p0) {
        super.j(p0);
        x();
        pause();
    }

    protected void safedk_cv_a_60599bb02117066f8f82e6a2a2df680e(Surface p0) {
        y();
        super.a(p0);
    }

    protected void safedk_cv_a_d3ee1895d4e2bcc5a37d00a2cc6dd6c0(Surface p0, Uri p1) {
        if (p0 != null) {
            y();
        }
        super.a(p0, p1);
    }

    protected void safedk_cv_a_22bfa6148cb1fd5715a2af2f141274bb(MediaPlayer p0) {
        y();
        super.a(p0);
    }

    private void safedk_cv_x_c1a2cdc75a7e7a832a05b13fbf47dd21() {
        this.c_ = false;
        removeCallbacks(this.a_);
    }

    private void safedk_cv_y_ee2ef252e3895d86bb66c78e98f998ce() {
        if (!this.c_) {
            this.c_ = true;
            this.b_.d(this.a_);
        }
    }

    /* JADX INFO: compiled from: NativeAdVideoTextureView.java */
    private class a implements Runnable {
        private a() {
        }

        /* synthetic */ a(cv cvVar, byte b) {
            this();
        }

        @Override // java.lang.Runnable
        public final void run() {
            cv.a(cv.this);
        }
    }
}
