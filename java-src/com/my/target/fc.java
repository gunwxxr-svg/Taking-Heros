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

/* JADX INFO: compiled from: InterstitialVideoTextureView.java */
/* JADX INFO: loaded from: classes4.dex */
@TargetApi(14)
public final class fc extends cc {

    @NonNull
    private final Runnable ek;

    @NonNull
    private final ck el;
    private boolean em;

    /* JADX WARN: Illegal instructions before constructor call */
    public fc(@NonNull Context context) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/fc;-><init>(Landroid/content/Context;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, startTimeStats);
        startTimeStats.stopMeasure("Lcom/my/target/fc;-><init>(Landroid/content/Context;)V");
    }

    private void Q() {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/fc;->Q()V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/fc;->Q()V");
            safedk_fc_Q_6fa831ef27f510142b553c7ccb475778();
            startTimeStats.stopMeasure("Lcom/my/target/fc;->Q()V");
        }
    }

    private void S() {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/fc;->S()V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/fc;->S()V");
            safedk_fc_S_f90c646aac5687fc349fb40c4fa7262e();
            startTimeStats.stopMeasure("Lcom/my/target/fc;->S()V");
        }
    }

    @Override // com.my.target.cc
    protected final void a(@NonNull MediaPlayer mediaPlayer) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/fc;->a(Landroid/media/MediaPlayer;)V");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            super.a(mediaPlayer);
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.my.target", "Lcom/my/target/fc;->a(Landroid/media/MediaPlayer;)V");
        safedk_fc_a_386249aebde95327c5c6bfa408643ab9(mediaPlayer);
        startTimeStats.stopMeasure("Lcom/my/target/fc;->a(Landroid/media/MediaPlayer;)V");
    }

    @Override // com.my.target.cc
    protected final void a(@NonNull Surface s) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/fc;->a(Landroid/view/Surface;)V");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            super.a(s);
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.my.target", "Lcom/my/target/fc;->a(Landroid/view/Surface;)V");
        safedk_fc_a_d5952c26333a445a11a413b1bb4057a9(s);
        startTimeStats.stopMeasure("Lcom/my/target/fc;->a(Landroid/view/Surface;)V");
    }

    @Override // com.my.target.cc
    protected final void a(@Nullable Surface s, @NonNull Uri uri) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/fc;->a(Landroid/view/Surface;Landroid/net/Uri;)V");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            super.a(s, uri);
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.my.target", "Lcom/my/target/fc;->a(Landroid/view/Surface;Landroid/net/Uri;)V");
        safedk_fc_a_190f42075e8069d4fa45b223372e310b(s, uri);
        startTimeStats.stopMeasure("Lcom/my/target/fc;->a(Landroid/view/Surface;Landroid/net/Uri;)V");
    }

    @Override // com.my.target.cc
    public final void bm() {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/fc;->bm()V");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            super.bm();
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.my.target", "Lcom/my/target/fc;->bm()V");
        safedk_fc_bm_f6b96c10e11c7d451b81347b8d0b1b6e();
        startTimeStats.stopMeasure("Lcom/my/target/fc;->bm()V");
    }

    @Override // com.my.target.cc
    public final void j(boolean updateScreenshot) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/fc;->j(Z)V");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            super.j(updateScreenshot);
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.my.target", "Lcom/my/target/fc;->j(Z)V");
        safedk_fc_j_aeed1225008c61413ff6a6374a048815(updateScreenshot);
        startTimeStats.stopMeasure("Lcom/my/target/fc;->j(Z)V");
    }

    @Override // com.my.target.cc
    public final void k(boolean notifyListener) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/fc;->k(Z)V");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            super.k(notifyListener);
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.my.target", "Lcom/my/target/fc;->k(Z)V");
        safedk_fc_k_c4b3a66251d554cdfb6112ef5c40b3ec(notifyListener);
        startTimeStats.stopMeasure("Lcom/my/target/fc;->k(Z)V");
    }

    @Override // com.my.target.cc, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (DexBridge.isSDKEnabled("com.my.target")) {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        } else {
            setMeasuredDimension(0, 0);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private fc(Context p1, StartTimeStats p2) {
        super(p1);
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/fc;-><init>(Landroid/content/Context;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.my.target|Lcom/my/target/fc;-><init>(Landroid/content/Context;)V")) {
            return;
        }
        super(p1);
        this.el = ck.k(200);
        this.ek = new a(this, (byte) 0);
        this.el.d(this.ek);
    }

    public void safedk_fc_k_c4b3a66251d554cdfb6112ef5c40b3ec(boolean p0) {
        Q();
        super.k(p0);
    }

    public void safedk_fc_bm_f6b96c10e11c7d451b81347b8d0b1b6e() {
        Q();
        super.bm();
    }

    public void safedk_fc_j_aeed1225008c61413ff6a6374a048815(boolean p0) {
        super.j(p0);
        Q();
        pause();
    }

    protected void safedk_fc_a_d5952c26333a445a11a413b1bb4057a9(Surface p0) {
        S();
        super.a(p0);
    }

    protected void safedk_fc_a_190f42075e8069d4fa45b223372e310b(Surface p0, Uri p1) {
        if (p0 != null) {
            S();
        }
        super.a(p0, p1);
    }

    protected void safedk_fc_a_386249aebde95327c5c6bfa408643ab9(MediaPlayer p0) {
        S();
        super.a(p0);
    }

    private void safedk_fc_Q_6fa831ef27f510142b553c7ccb475778() {
        this.em = false;
        removeCallbacks(this.ek);
    }

    private void safedk_fc_S_f90c646aac5687fc349fb40c4fa7262e() {
        if (!this.em) {
            this.em = true;
            this.el.d(this.ek);
        }
    }

    /* JADX INFO: compiled from: InterstitialVideoTextureView.java */
    /* JADX INFO: loaded from: classes3.dex */
    private class a implements Runnable {
        private a() {
        }

        /* synthetic */ a(fc fcVar, byte b) {
            this();
        }

        @Override // java.lang.Runnable
        public final void run() {
            fc.this.bn();
        }
    }
}
