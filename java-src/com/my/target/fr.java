package com.my.target;

import android.content.Context;
import android.net.Uri;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.support.annotation.VisibleForTesting;
import android.view.View;
import android.widget.RelativeLayout;
import com.my.target.instreamads.InstreamAdPlayer;
import com.safedk.android.SafeDK;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: compiled from: InstreamAdVideoPlayer.java */
/* JADX INFO: loaded from: classes4.dex */
public final class fr extends RelativeLayout implements cc.a, InstreamAdPlayer {

    @NonNull
    private final cc J;

    @Nullable
    private InstreamAdPlayer.AdPlayerListener K;
    private int L;
    private int M;
    private boolean N;
    private boolean O;

    /* JADX WARN: Illegal instructions before constructor call */
    private fr(@NonNull Context context) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/fr;-><init>(Landroid/content/Context;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, startTimeStats);
        startTimeStats.stopMeasure("Lcom/my/target/fr;-><init>(Landroid/content/Context;)V");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public fr(@NonNull Context context, byte b) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/fr;-><init>(Landroid/content/Context;B)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, b, startTimeStats);
        startTimeStats.stopMeasure("Lcom/my/target/fr;-><init>(Landroid/content/Context;B)V");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    private fr(@NonNull Context context, char c) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/fr;-><init>(Landroid/content/Context;C)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, c, startTimeStats);
        startTimeStats.stopMeasure("Lcom/my/target/fr;-><init>(Landroid/content/Context;C)V");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    @VisibleForTesting
    private fr(@NonNull Context context, @NonNull cc ccVar) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/fr;-><init>(Landroid/content/Context;Lcom/my/target/cc;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, ccVar, startTimeStats);
        startTimeStats.stopMeasure("Lcom/my/target/fr;-><init>(Landroid/content/Context;Lcom/my/target/cc;)V");
    }

    @Override // com.my.target.cc.a
    public final void L(String message) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/fr;->L(Ljava/lang/String;)V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/fr;->L(Ljava/lang/String;)V");
            safedk_fr_L_a74ed082f11d1d625a3eb85036f4e2b1(message);
            startTimeStats.stopMeasure("Lcom/my/target/fr;->L(Ljava/lang/String;)V");
        }
    }

    @Override // com.my.target.cc.a
    public final void b(float f, float f2) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/fr;->b(FF)V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/fr;->b(FF)V");
            safedk_fr_b_6be19a8e253567ced6edb81e0217ead4(f, f2);
            startTimeStats.stopMeasure("Lcom/my/target/fr;->b(FF)V");
        }
    }

    @Override // com.my.target.cc.a
    public final void bq() {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/fr;->bq()V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/fr;->bq()V");
            safedk_fr_bq_f8f2427b4f87d8c1d0b79d7be4b94b20();
            startTimeStats.stopMeasure("Lcom/my/target/fr;->bq()V");
        }
    }

    @Override // com.my.target.cc.a
    public final void br() {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/fr;->br()V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/fr;->br()V");
            safedk_fr_br_2a3cbdc96daa98f22ad7c5c1c6403d8d();
            startTimeStats.stopMeasure("Lcom/my/target/fr;->br()V");
        }
    }

    @Override // com.my.target.cc.a
    public final void bs() {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/fr;->bs()V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/fr;->bs()V");
            safedk_fr_bs_bccf105384272a38a6fe05e7ea6e00f9();
            startTimeStats.stopMeasure("Lcom/my/target/fr;->bs()V");
        }
    }

    @Override // com.my.target.cc.a
    public final void bt() {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/fr;->bt()V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/fr;->bt()V");
            safedk_fr_bt_c4f957d12c6359c0b42c664cb62b1312();
            startTimeStats.stopMeasure("Lcom/my/target/fr;->bt()V");
        }
    }

    @Override // com.my.target.cc.a
    public final void bu() {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/fr;->bu()V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/fr;->bu()V");
            safedk_fr_bu_7d241707f330a13d928e0d4fc43b50ad();
            startTimeStats.stopMeasure("Lcom/my/target/fr;->bu()V");
        }
    }

    @Override // com.my.target.cc.a
    public final void bv() {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/fr;->bv()V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/fr;->bv()V");
            safedk_fr_bv_f346f04f4aaa8a9c04059b58c4ee75d7();
            startTimeStats.stopMeasure("Lcom/my/target/fr;->bv()V");
        }
    }

    @Override // com.my.target.instreamads.InstreamAdPlayer
    public final void destroy() {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/fr;->destroy()V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/fr;->destroy()V");
            safedk_fr_destroy_57e60265c19a9693740318a29158900d();
            startTimeStats.stopMeasure("Lcom/my/target/fr;->destroy()V");
        }
    }

    @Override // com.my.target.cc.a
    public final void e(float volume) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/fr;->e(F)V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/fr;->e(F)V");
            safedk_fr_e_bdda25e55130bc766a329155b62d1ba8(volume);
            startTimeStats.stopMeasure("Lcom/my/target/fr;->e(F)V");
        }
    }

    @Override // com.my.target.instreamads.InstreamAdPlayer
    @Nullable
    public final InstreamAdPlayer.AdPlayerListener getAdPlayerListener() {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/fr;->getAdPlayerListener()Lcom/my/target/instreamads/InstreamAdPlayer$AdPlayerListener;");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.my.target", "Lcom/my/target/fr;->getAdPlayerListener()Lcom/my/target/instreamads/InstreamAdPlayer$AdPlayerListener;");
        InstreamAdPlayer.AdPlayerListener adPlayerListenerSafedk_fr_getAdPlayerListener_2413d61581913fd93647fb0c717a837c = safedk_fr_getAdPlayerListener_2413d61581913fd93647fb0c717a837c();
        startTimeStats.stopMeasure("Lcom/my/target/fr;->getAdPlayerListener()Lcom/my/target/instreamads/InstreamAdPlayer$AdPlayerListener;");
        return adPlayerListenerSafedk_fr_getAdPlayerListener_2413d61581913fd93647fb0c717a837c;
    }

    @Override // com.my.target.instreamads.InstreamAdPlayer
    public final float getAdVideoDuration() {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/fr;->getAdVideoDuration()F");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            return 0.0f;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.my.target", "Lcom/my/target/fr;->getAdVideoDuration()F");
        float fSafedk_fr_getAdVideoDuration_1a94e2887f85453536d40bdebd99fcf9 = safedk_fr_getAdVideoDuration_1a94e2887f85453536d40bdebd99fcf9();
        startTimeStats.stopMeasure("Lcom/my/target/fr;->getAdVideoDuration()F");
        return fSafedk_fr_getAdVideoDuration_1a94e2887f85453536d40bdebd99fcf9;
    }

    @Override // com.my.target.instreamads.InstreamAdPlayer
    public final float getAdVideoPosition() {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/fr;->getAdVideoPosition()F");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            return 0.0f;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.my.target", "Lcom/my/target/fr;->getAdVideoPosition()F");
        float fSafedk_fr_getAdVideoPosition_e211a797db8416e708d3bd5dd196ddb2 = safedk_fr_getAdVideoPosition_e211a797db8416e708d3bd5dd196ddb2();
        startTimeStats.stopMeasure("Lcom/my/target/fr;->getAdVideoPosition()F");
        return fSafedk_fr_getAdVideoPosition_e211a797db8416e708d3bd5dd196ddb2;
    }

    @VisibleForTesting
    final int getPlaceholderHeight() {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/fr;->getPlaceholderHeight()I");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            return 0;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.my.target", "Lcom/my/target/fr;->getPlaceholderHeight()I");
        int iSafedk_fr_getPlaceholderHeight_ef1c61cc284b63ffa5d4b5a0fa23cd83 = safedk_fr_getPlaceholderHeight_ef1c61cc284b63ffa5d4b5a0fa23cd83();
        startTimeStats.stopMeasure("Lcom/my/target/fr;->getPlaceholderHeight()I");
        return iSafedk_fr_getPlaceholderHeight_ef1c61cc284b63ffa5d4b5a0fa23cd83;
    }

    @VisibleForTesting
    final int getPlaceholderWidth() {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/fr;->getPlaceholderWidth()I");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            return 0;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.my.target", "Lcom/my/target/fr;->getPlaceholderWidth()I");
        int iSafedk_fr_getPlaceholderWidth_866e79cd49aaf74ae7bab7a7dc20e490 = safedk_fr_getPlaceholderWidth_866e79cd49aaf74ae7bab7a7dc20e490();
        startTimeStats.stopMeasure("Lcom/my/target/fr;->getPlaceholderWidth()I");
        return iSafedk_fr_getPlaceholderWidth_866e79cd49aaf74ae7bab7a7dc20e490;
    }

    @Override // com.my.target.instreamads.InstreamAdPlayer
    @NonNull
    public final View getView() {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/fr;->getView()Landroid/view/View;");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            return new View(SafeDK.getInstance().getApplicationContext());
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.my.target", "Lcom/my/target/fr;->getView()Landroid/view/View;");
        View viewSafedk_fr_getView_0e3f0dd557db713244b1926f05a37899 = safedk_fr_getView_0e3f0dd557db713244b1926f05a37899();
        startTimeStats.stopMeasure("Lcom/my/target/fr;->getView()Landroid/view/View;");
        return viewSafedk_fr_getView_0e3f0dd557db713244b1926f05a37899;
    }

    @Override // android.widget.RelativeLayout, android.view.View
    protected final void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/fr;->onMeasure(II)V");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
            setMeasuredDimension(0, 0);
        } else {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/fr;->onMeasure(II)V");
            safedk_fr_onMeasure_9c70c55d93bdcbab78013f760ce174f9(widthMeasureSpec, heightMeasureSpec);
            startTimeStats.stopMeasure("Lcom/my/target/fr;->onMeasure(II)V");
        }
    }

    @Override // com.my.target.instreamads.InstreamAdPlayer
    public final void pauseAdVideo() {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/fr;->pauseAdVideo()V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/fr;->pauseAdVideo()V");
            safedk_fr_pauseAdVideo_3d232a838b4c1300c975666ad98808e6();
            startTimeStats.stopMeasure("Lcom/my/target/fr;->pauseAdVideo()V");
        }
    }

    @Override // com.my.target.instreamads.InstreamAdPlayer
    public final void playAdVideo(@NonNull Uri uri, int width, int height) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/fr;->playAdVideo(Landroid/net/Uri;II)V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/fr;->playAdVideo(Landroid/net/Uri;II)V");
            safedk_fr_playAdVideo_1bc0b5999a50e86e49fd9311c14544f1(uri, width, height);
            startTimeStats.stopMeasure("Lcom/my/target/fr;->playAdVideo(Landroid/net/Uri;II)V");
        }
    }

    @Override // com.my.target.instreamads.InstreamAdPlayer
    public final void playAdVideo(@NonNull Uri uri, int width, int height, float position) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/fr;->playAdVideo(Landroid/net/Uri;IIF)V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/fr;->playAdVideo(Landroid/net/Uri;IIF)V");
            safedk_fr_playAdVideo_880852dc162a36ad1c3115fc10c5175b(uri, width, height, position);
            startTimeStats.stopMeasure("Lcom/my/target/fr;->playAdVideo(Landroid/net/Uri;IIF)V");
        }
    }

    @Override // com.my.target.instreamads.InstreamAdPlayer
    public final void resumeAdVideo() {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/fr;->resumeAdVideo()V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/fr;->resumeAdVideo()V");
            safedk_fr_resumeAdVideo_8e4e5cb15b237c3d38ba0db9de93e79e();
            startTimeStats.stopMeasure("Lcom/my/target/fr;->resumeAdVideo()V");
        }
    }

    @Override // com.my.target.instreamads.InstreamAdPlayer
    public final void setAdPlayerListener(@Nullable InstreamAdPlayer.AdPlayerListener listener) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/fr;->setAdPlayerListener(Lcom/my/target/instreamads/InstreamAdPlayer$AdPlayerListener;)V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/fr;->setAdPlayerListener(Lcom/my/target/instreamads/InstreamAdPlayer$AdPlayerListener;)V");
            safedk_fr_setAdPlayerListener_6f21c717be1ab25a617461a3512cbaf7(listener);
            startTimeStats.stopMeasure("Lcom/my/target/fr;->setAdPlayerListener(Lcom/my/target/instreamads/InstreamAdPlayer$AdPlayerListener;)V");
        }
    }

    @Override // com.my.target.instreamads.InstreamAdPlayer
    public final void setVolume(float volume) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/fr;->setVolume(F)V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/fr;->setVolume(F)V");
            safedk_fr_setVolume_6bdc977d9a3fd2394290530a7ebfb637(volume);
            startTimeStats.stopMeasure("Lcom/my/target/fr;->setVolume(F)V");
        }
    }

    @Override // com.my.target.instreamads.InstreamAdPlayer
    public final void stopAdVideo() {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/fr;->stopAdVideo()V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/fr;->stopAdVideo()V");
            safedk_fr_stopAdVideo_b32d520b8ce4d16b175aa47b320f4400();
            startTimeStats.stopMeasure("Lcom/my/target/fr;->stopAdVideo()V");
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    private fr(Context p1, StartTimeStats p2) {
        this(p1, new cc(p1));
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/fr;-><init>(Landroid/content/Context;)V");
        if (DexBridge.startMeasureIfSDKEnabled("com.my.target|Lcom/my/target/fr;-><init>(Landroid/content/Context;)V")) {
            this(p1, new cc(p1));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private fr(Context p1, cc p2, StartTimeStats p3) {
        super(p1, null, 0);
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/fr;-><init>(Landroid/content/Context;Lcom/my/target/cc;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.my.target|Lcom/my/target/fr;-><init>(Landroid/content/Context;Lcom/my/target/cc;)V")) {
            return;
        }
        super(p1, null, 0);
        this.J = p2;
        p2.setVideoListener(this);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams.addRule(13, -1);
        if (p2 != null) {
            addView(p2, layoutParams);
        }
    }

    @Nullable
    public InstreamAdPlayer.AdPlayerListener safedk_fr_getAdPlayerListener_2413d61581913fd93647fb0c717a837c() {
        return this.K;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    private fr(Context p1, byte p2, StartTimeStats p3) {
        this(p1, (char) 0);
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/fr;-><init>(Landroid/content/Context;B)V");
        if (DexBridge.startMeasureIfSDKEnabled("com.my.target|Lcom/my/target/fr;-><init>(Landroid/content/Context;B)V")) {
            this(p1, (char) 0);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    private fr(Context p1, char p2, StartTimeStats p3) {
        this(p1);
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/fr;-><init>(Landroid/content/Context;C)V");
        if (DexBridge.startMeasureIfSDKEnabled("com.my.target|Lcom/my/target/fr;-><init>(Landroid/content/Context;C)V")) {
            this(p1);
        }
    }

    @VisibleForTesting
    int safedk_fr_getPlaceholderWidth_866e79cd49aaf74ae7bab7a7dc20e490() {
        return this.L;
    }

    @VisibleForTesting
    int safedk_fr_getPlaceholderHeight_ef1c61cc284b63ffa5d4b5a0fa23cd83() {
        return this.M;
    }

    public float safedk_fr_getAdVideoDuration_1a94e2887f85453536d40bdebd99fcf9() {
        return this.J.getVideoDuration();
    }

    public float safedk_fr_getAdVideoPosition_e211a797db8416e708d3bd5dd196ddb2() {
        return this.J.getTimeElapsed();
    }

    @NonNull
    public View safedk_fr_getView_0e3f0dd557db713244b1926f05a37899() {
        return this;
    }

    public void safedk_fr_setAdPlayerListener_6f21c717be1ab25a617461a3512cbaf7(InstreamAdPlayer.AdPlayerListener p0) {
        this.K = p0;
    }

    public void safedk_fr_playAdVideo_1bc0b5999a50e86e49fd9311c14544f1(Uri p0, int p1, int p2) {
        this.L = p1;
        this.M = p2;
        this.N = false;
        this.J.c(p0);
    }

    public void safedk_fr_playAdVideo_880852dc162a36ad1c3115fc10c5175b(Uri p0, int p1, int p2, float p3) {
        playAdVideo(p0, p1, p2);
        this.J.seekTo((int) (1000.0f * p3));
    }

    public void safedk_fr_pauseAdVideo_3d232a838b4c1300c975666ad98808e6() {
        this.J.pause();
    }

    public void safedk_fr_resumeAdVideo_8e4e5cb15b237c3d38ba0db9de93e79e() {
        this.J.resume();
    }

    public void safedk_fr_stopAdVideo_b32d520b8ce4d16b175aa47b320f4400() {
        this.J.k(true);
    }

    public void safedk_fr_destroy_57e60265c19a9693740318a29158900d() {
        this.J.k(true);
    }

    public void safedk_fr_setVolume_6bdc977d9a3fd2394290530a7ebfb637(float p0) {
        this.J.setVolume(p0);
    }

    public void safedk_fr_bq_f8f2427b4f87d8c1d0b79d7be4b94b20() {
        if (this.K != null) {
            this.K.onAdVideoStopped();
        }
    }

    public void safedk_fr_e_bdda25e55130bc766a329155b62d1ba8(float p0) {
        if (this.K != null) {
            this.K.onVolumeChanged(p0);
        }
    }

    public void safedk_fr_br_2a3cbdc96daa98f22ad7c5c1c6403d8d() {
        if (!this.N && this.K != null) {
            this.K.onAdVideoStarted();
            this.N = true;
        }
    }

    public void safedk_fr_bs_bccf105384272a38a6fe05e7ea6e00f9() {
        if (this.O) {
            if (this.K != null) {
                this.K.onAdVideoResumed();
            }
            this.O = false;
        }
    }

    public void safedk_fr_bt_c4f957d12c6359c0b42c664cb62b1312() {
        this.O = true;
        if (this.K != null) {
            this.K.onAdVideoPaused();
        }
    }

    public void safedk_fr_bu_7d241707f330a13d928e0d4fc43b50ad() {
    }

    public void safedk_fr_b_6be19a8e253567ced6edb81e0217ead4(float p0, float p1) {
    }

    public void safedk_fr_L_a74ed082f11d1d625a3eb85036f4e2b1(String p0) {
        if (this.K != null) {
            this.K.onAdVideoError(p0);
        }
    }

    public void safedk_fr_bv_f346f04f4aaa8a9c04059b58c4ee75d7() {
        if (this.K != null) {
            this.K.onAdVideoCompleted();
        }
    }

    protected void safedk_fr_onMeasure_9c70c55d93bdcbab78013f760ce174f9(int p0, int p1) {
        int iRound;
        int iRound2;
        int mode = View.MeasureSpec.getMode(p0);
        int size = View.MeasureSpec.getSize(p0);
        int mode2 = View.MeasureSpec.getMode(p1);
        int size2 = View.MeasureSpec.getSize(p1);
        int i = mode == 0 ? Integer.MIN_VALUE : mode;
        if (mode2 == 0) {
            mode2 = Integer.MIN_VALUE;
        }
        if (this.M == 0 || this.L == 0) {
            super.onMeasure(p0, p1);
            return;
        }
        float f = this.L / this.M;
        float f2 = 0.0f;
        if (size2 != 0) {
            f2 = size / size2;
        }
        if (i == 1073741824 && mode2 == 1073741824) {
            iRound = size;
            iRound2 = size2;
        } else if (i == Integer.MIN_VALUE && mode2 == Integer.MIN_VALUE) {
            if (f < f2) {
                iRound = Math.round(size2 * f);
                if (size <= 0 || iRound <= size) {
                    iRound2 = size2;
                } else {
                    iRound = size;
                    iRound2 = Math.round(size / f);
                }
            } else {
                int iRound3 = Math.round(size / f);
                if (size2 <= 0 || iRound3 <= size2) {
                    iRound = size;
                    iRound2 = iRound3;
                } else {
                    iRound = Math.round(size2 * f);
                    iRound2 = size2;
                }
            }
        } else if (i == Integer.MIN_VALUE && mode2 == 1073741824) {
            iRound = Math.round(size2 * f);
            if (size <= 0 || iRound <= size) {
                iRound2 = size2;
            } else {
                iRound = size;
                iRound2 = Math.round(size / f);
            }
        } else if (i == 1073741824 && mode2 == Integer.MIN_VALUE) {
            int iRound4 = Math.round(size / f);
            if (size2 <= 0 || iRound4 <= size2) {
                iRound = size;
                iRound2 = iRound4;
            } else {
                iRound = Math.round(size2 * f);
                iRound2 = size2;
            }
        } else {
            iRound = 0;
            iRound2 = 0;
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(iRound, 1073741824), View.MeasureSpec.makeMeasureSpec(iRound2, 1073741824));
    }
}
