package com.my.target;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Build;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.text.TextUtils;
import android.util.Base64;
import android.view.View;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.mopub.mobileads.resource.DrawableConstants;
import com.my.target.common.models.VideoData;
import com.safedk.android.SafeDK;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: compiled from: VideoStyleView.java */
/* JADX INFO: loaded from: classes4.dex */
@SuppressLint({"ViewConstructor"})
public final class ei extends ee {
    private boolean allowClose;

    @NonNull
    private final cm aw;

    @NonNull
    private final Button bL;

    @NonNull
    private final eg bm;

    @NonNull
    private final by bp;

    @Nullable
    private String cA;

    @Nullable
    private String cB;
    private boolean cC;

    @NonNull
    private final TextView ch;

    @NonNull
    private final ca ci;

    @NonNull
    private final TextView cj;

    @NonNull
    private final LinearLayout ck;

    @NonNull
    private final TextView cl;

    @NonNull
    private final FrameLayout cm;

    @NonNull
    private final TextView cn;

    @NonNull
    private final dz co;

    @NonNull
    private final ed cp;

    @NonNull
    private final ed cq;

    @NonNull
    private final ed cr;

    @NonNull
    private final Runnable cs;

    @NonNull
    private final c ct;

    @NonNull
    private final a cu;
    private final int cv;
    private int cw;
    private float cx;
    private boolean cy;
    private final int cz;
    private final int padding;

    /* JADX WARN: Illegal instructions before constructor call */
    public ei(@NonNull Context context) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/ei;-><init>(Landroid/content/Context;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, startTimeStats);
        startTimeStats.stopMeasure("Lcom/my/target/ei;-><init>(Landroid/content/Context;)V");
    }

    private void B() {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/ei;->B()V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/ei;->B()V");
            safedk_ei_B_38c7f17100ba57584cd27da82c55bdd2();
            startTimeStats.stopMeasure("Lcom/my/target/ei;->B()V");
        }
    }

    private void C() {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/ei;->C()V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/ei;->C()V");
            safedk_ei_C_11cb5ffbac9d7829a81253620bca2935();
            startTimeStats.stopMeasure("Lcom/my/target/ei;->C()V");
        }
    }

    private void J() {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/ei;->J()V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/ei;->J()V");
            safedk_ei_J_ff8d58e079a6c4d0c4a41ae305b4122e();
            startTimeStats.stopMeasure("Lcom/my/target/ei;->J()V");
        }
    }

    static /* synthetic */ LinearLayout a(ei eiVar) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/ei;->a(Lcom/my/target/ei;)Landroid/widget/LinearLayout;");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            return new LinearLayout(SafeDK.getInstance().getApplicationContext());
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.my.target", "Lcom/my/target/ei;->a(Lcom/my/target/ei;)Landroid/widget/LinearLayout;");
        LinearLayout linearLayoutSafedk_ei_a_2e362698695648b598150b649a892044 = safedk_ei_a_2e362698695648b598150b649a892044(eiVar);
        startTimeStats.stopMeasure("Lcom/my/target/ei;->a(Lcom/my/target/ei;)Landroid/widget/LinearLayout;");
        return linearLayoutSafedk_ei_a_2e362698695648b598150b649a892044;
    }

    static /* synthetic */ void b(ei eiVar) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/ei;->b(Lcom/my/target/ei;)V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/ei;->b(Lcom/my/target/ei;)V");
            safedk_ei_b_b02af95e60df005367af1d354c39bd8c(eiVar);
            startTimeStats.stopMeasure("Lcom/my/target/ei;->b(Lcom/my/target/ei;)V");
        }
    }

    static /* synthetic */ ed c(ei eiVar) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/ei;->c(Lcom/my/target/ei;)Lcom/my/target/ed;");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            return (ed) DexBridge.generateEmptyObject("Lcom/my/target/ed;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.my.target", "Lcom/my/target/ei;->c(Lcom/my/target/ei;)Lcom/my/target/ed;");
        ed edVarSafedk_ei_c_bacbc4de3075824ec8092c3cd6176422 = safedk_ei_c_bacbc4de3075824ec8092c3cd6176422(eiVar);
        startTimeStats.stopMeasure("Lcom/my/target/ei;->c(Lcom/my/target/ei;)Lcom/my/target/ed;");
        return edVarSafedk_ei_c_bacbc4de3075824ec8092c3cd6176422;
    }

    static /* synthetic */ eg d(ei eiVar) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/ei;->d(Lcom/my/target/ei;)Lcom/my/target/eg;");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            return (eg) DexBridge.generateEmptyObject("Lcom/my/target/eg;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.my.target", "Lcom/my/target/ei;->d(Lcom/my/target/ei;)Lcom/my/target/eg;");
        eg egVarSafedk_ei_d_ae44aae843e864fa0246ee24b03f6f3c = safedk_ei_d_ae44aae843e864fa0246ee24b03f6f3c(eiVar);
        startTimeStats.stopMeasure("Lcom/my/target/ei;->d(Lcom/my/target/ei;)Lcom/my/target/eg;");
        return egVarSafedk_ei_d_ae44aae843e864fa0246ee24b03f6f3c;
    }

    static /* synthetic */ ed e(ei eiVar) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/ei;->e(Lcom/my/target/ei;)Lcom/my/target/ed;");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            return (ed) DexBridge.generateEmptyObject("Lcom/my/target/ed;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.my.target", "Lcom/my/target/ei;->e(Lcom/my/target/ei;)Lcom/my/target/ed;");
        ed edVarSafedk_ei_e_b7cd245e736b6550f0dc02168e3d249d = safedk_ei_e_b7cd245e736b6550f0dc02168e3d249d(eiVar);
        startTimeStats.stopMeasure("Lcom/my/target/ei;->e(Lcom/my/target/ei;)Lcom/my/target/ed;");
        return edVarSafedk_ei_e_b7cd245e736b6550f0dc02168e3d249d;
    }

    static /* synthetic */ int f(ei eiVar) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/ei;->f(Lcom/my/target/ei;)I");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            return 0;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.my.target", "Lcom/my/target/ei;->f(Lcom/my/target/ei;)I");
        int iSafedk_ei_f_1330b89a94fb6ddc5f85ede2d485d73d = safedk_ei_f_1330b89a94fb6ddc5f85ede2d485d73d(eiVar);
        startTimeStats.stopMeasure("Lcom/my/target/ei;->f(Lcom/my/target/ei;)I");
        return iSafedk_ei_f_1330b89a94fb6ddc5f85ede2d485d73d;
    }

    static /* synthetic */ Runnable g(ei eiVar) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/ei;->g(Lcom/my/target/ei;)Ljava/lang/Runnable;");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            return (Runnable) DexBridge.generateEmptyObject("Ljava/lang/Runnable;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.my.target", "Lcom/my/target/ei;->g(Lcom/my/target/ei;)Ljava/lang/Runnable;");
        Runnable runnableSafedk_ei_g_1a71252f17e325c46c127b86c1af3651 = safedk_ei_g_1a71252f17e325c46c127b86c1af3651(eiVar);
        startTimeStats.stopMeasure("Lcom/my/target/ei;->g(Lcom/my/target/ei;)Ljava/lang/Runnable;");
        return runnableSafedk_ei_g_1a71252f17e325c46c127b86c1af3651;
    }

    static /* synthetic */ void h(ei eiVar) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/ei;->h(Lcom/my/target/ei;)V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/ei;->h(Lcom/my/target/ei;)V");
            safedk_ei_h_404d88dc1dc605a5a8e322ba0d84d64b(eiVar);
            startTimeStats.stopMeasure("Lcom/my/target/ei;->h(Lcom/my/target/ei;)V");
        }
    }

    @Override // com.my.target.ee
    public final void G() {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/ei;->G()V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/ei;->G()V");
            safedk_ei_G_98a6bbc67b0a726b1178f182b545fed1();
            startTimeStats.stopMeasure("Lcom/my/target/ei;->G()V");
        }
    }

    @Override // com.my.target.ee
    public final void b(@NonNull com.my.target.core.models.banners.h hVar) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/ei;->b(Lcom/my/target/core/models/banners/h;)V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/ei;->b(Lcom/my/target/core/models/banners/h;)V");
            safedk_ei_b_81221f55d7b26de4cbcbf3331093d4bb(hVar);
            startTimeStats.stopMeasure("Lcom/my/target/ei;->b(Lcom/my/target/core/models/banners/h;)V");
        }
    }

    @Override // com.my.target.ee
    public final void e(int i) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/ei;->e(I)V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/ei;->e(I)V");
            safedk_ei_e_228c5d34c76cda48eb6f85e857bf486a(i);
            startTimeStats.stopMeasure("Lcom/my/target/ei;->e(I)V");
        }
    }

    @Override // com.my.target.ee
    public final void f(boolean z) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/ei;->f(Z)V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/ei;->f(Z)V");
            safedk_ei_f_6ae8d7e26d338947006b43fd6b65581e(z);
            startTimeStats.stopMeasure("Lcom/my/target/ei;->f(Z)V");
        }
    }

    @Override // com.my.target.ee
    public final void finish() {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/ei;->finish()V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/ei;->finish()V");
            safedk_ei_finish_5f19358a791a216173fb44cd7b9727ff();
            startTimeStats.stopMeasure("Lcom/my/target/ei;->finish()V");
        }
    }

    @Override // com.my.target.ee
    public final View getCloseButton() {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/ei;->getCloseButton()Landroid/view/View;");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            return new View(SafeDK.getInstance().getApplicationContext());
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.my.target", "Lcom/my/target/ei;->getCloseButton()Landroid/view/View;");
        View viewSafedk_ei_getCloseButton_a892283130126919b31d30f9fbfe15b2 = safedk_ei_getCloseButton_a892283130126919b31d30f9fbfe15b2();
        startTimeStats.stopMeasure("Lcom/my/target/ei;->getCloseButton()Landroid/view/View;");
        return viewSafedk_ei_getCloseButton_a892283130126919b31d30f9fbfe15b2;
    }

    @Override // com.my.target.ee
    @NonNull
    public final by getSoundButton() {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/ei;->getSoundButton()Lcom/my/target/by;");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            return (by) DexBridge.generateEmptyObject("Lcom/my/target/by;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.my.target", "Lcom/my/target/ei;->getSoundButton()Lcom/my/target/by;");
        by byVarSafedk_ei_getSoundButton_6f7e9b4e78a8ffade16ae0b35ded7461 = safedk_ei_getSoundButton_6f7e9b4e78a8ffade16ae0b35ded7461();
        startTimeStats.stopMeasure("Lcom/my/target/ei;->getSoundButton()Lcom/my/target/by;");
        return byVarSafedk_ei_getSoundButton_6f7e9b4e78a8ffade16ae0b35ded7461;
    }

    @Override // com.my.target.ee
    public final boolean isPaused() {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/ei;->isPaused()Z");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.my.target", "Lcom/my/target/ei;->isPaused()Z");
        boolean zSafedk_ei_isPaused_c987b4d465bf31e4d9de7289283e35f3 = safedk_ei_isPaused_c987b4d465bf31e4d9de7289283e35f3();
        startTimeStats.stopMeasure("Lcom/my/target/ei;->isPaused()Z");
        return zSafedk_ei_isPaused_c987b4d465bf31e4d9de7289283e35f3;
    }

    @Override // com.my.target.ee
    public final boolean isPlaying() {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/ei;->isPlaying()Z");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.my.target", "Lcom/my/target/ei;->isPlaying()Z");
        boolean zSafedk_ei_isPlaying_d632fbe7110badecb639713ce630b42b = safedk_ei_isPlaying_d632fbe7110badecb639713ce630b42b();
        startTimeStats.stopMeasure("Lcom/my/target/ei;->isPlaying()Z");
        return zSafedk_ei_isPlaying_d632fbe7110badecb639713ce630b42b;
    }

    @Override // android.widget.RelativeLayout, android.view.ViewGroup, android.view.View
    protected final void onLayout(boolean z, int l, int t, int r, int b2) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/ei;->onLayout(ZIIII)V");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            super.onLayout(z, l, t, r, b2);
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.my.target", "Lcom/my/target/ei;->onLayout(ZIIII)V");
        safedk_ei_onLayout_00ab23aa57b5ddf33776935cd2b12f68(z, l, t, r, b2);
        startTimeStats.stopMeasure("Lcom/my/target/ei;->onLayout(ZIIII)V");
    }

    @Override // com.my.target.ee, android.widget.RelativeLayout, android.view.View
    protected final void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/ei;->onMeasure(II)V");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
            setMeasuredDimension(0, 0);
        } else {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/ei;->onMeasure(II)V");
            safedk_ei_onMeasure_753ad86f95c693178888dca75bc2684d(widthMeasureSpec, heightMeasureSpec);
            startTimeStats.stopMeasure("Lcom/my/target/ei;->onMeasure(II)V");
        }
    }

    @Override // com.my.target.ee
    public final void pause() {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/ei;->pause()V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/ei;->pause()V");
            safedk_ei_pause_75fb3131937b11caa0c48b88716b1029();
            startTimeStats.stopMeasure("Lcom/my/target/ei;->pause()V");
        }
    }

    @Override // com.my.target.ee
    public final void play() {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/ei;->play()V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/ei;->play()V");
            safedk_ei_play_1355f94a4790972734aa879ca541cc38();
            startTimeStats.stopMeasure("Lcom/my/target/ei;->play()V");
        }
    }

    @Override // com.my.target.ee
    public final void resume() {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/ei;->resume()V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/ei;->resume()V");
            safedk_ei_resume_ee1b92e929fd102af2794d78405e2c43();
            startTimeStats.stopMeasure("Lcom/my/target/ei;->resume()V");
        }
    }

    @Override // com.my.target.ee
    public final void setBanner(@NonNull com.my.target.core.models.banners.h banner) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/ei;->setBanner(Lcom/my/target/core/models/banners/h;)V");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            super.setBanner(banner);
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.my.target", "Lcom/my/target/ei;->setBanner(Lcom/my/target/core/models/banners/h;)V");
        safedk_ei_setBanner_718564c1b8d0068be0edf05fde3833c8(banner);
        startTimeStats.stopMeasure("Lcom/my/target/ei;->setBanner(Lcom/my/target/core/models/banners/h;)V");
    }

    @Override // com.my.target.ee
    public final void setClickArea(@NonNull af area) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/ei;->setClickArea(Lcom/my/target/af;)V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/ei;->setClickArea(Lcom/my/target/af;)V");
            safedk_ei_setClickArea_6052159785263920b0c4c222b7981631(area);
            startTimeStats.stopMeasure("Lcom/my/target/ei;->setClickArea(Lcom/my/target/af;)V");
        }
    }

    @Override // com.my.target.ee
    public final void setInterstitialPromoViewListener(@Nullable ee.b interstitialPromoViewListener) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/ei;->setInterstitialPromoViewListener(Lcom/my/target/ee$b;)V");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            super.setInterstitialPromoViewListener(interstitialPromoViewListener);
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.my.target", "Lcom/my/target/ei;->setInterstitialPromoViewListener(Lcom/my/target/ee$b;)V");
        safedk_ei_setInterstitialPromoViewListener_9696031c6ed63d5dc842cc72d9e099b3(interstitialPromoViewListener);
        startTimeStats.stopMeasure("Lcom/my/target/ei;->setInterstitialPromoViewListener(Lcom/my/target/ee$b;)V");
    }

    @Override // com.my.target.ee
    protected final void setLayoutOrientation(int i) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/ei;->setLayoutOrientation(I)V");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            super.setLayoutOrientation(i);
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.my.target", "Lcom/my/target/ei;->setLayoutOrientation(I)V");
        safedk_ei_setLayoutOrientation_93442aab0f7353cc605fbab90528cb89(i);
        startTimeStats.stopMeasure("Lcom/my/target/ei;->setLayoutOrientation(I)V");
    }

    @Override // com.my.target.ee
    public final void setTimeChanged(float progress) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/ei;->setTimeChanged(F)V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/ei;->setTimeChanged(F)V");
            safedk_ei_setTimeChanged_d345fe30a7ef1b139ecb81099f4d6da8(progress);
            startTimeStats.stopMeasure("Lcom/my/target/ei;->setTimeChanged(F)V");
        }
    }

    static LinearLayout safedk_ei_a_2e362698695648b598150b649a892044(ei p0) {
        return p0.ck;
    }

    static void safedk_ei_b_b02af95e60df005367af1d354c39bd8c(ei p0) {
        p0.J();
    }

    static ed safedk_ei_c_bacbc4de3075824ec8092c3cd6176422(ei p0) {
        return p0.cp;
    }

    static eg safedk_ei_d_ae44aae843e864fa0246ee24b03f6f3c(ei p0) {
        return p0.bm;
    }

    static ed safedk_ei_e_b7cd245e736b6550f0dc02168e3d249d(ei p0) {
        return p0.cq;
    }

    static int safedk_ei_f_1330b89a94fb6ddc5f85ede2d485d73d(ei p0) {
        return p0.cw;
    }

    static Runnable safedk_ei_g_1a71252f17e325c46c127b86c1af3651(ei p0) {
        return p0.cs;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private ei(Context p1, StartTimeStats p2) {
        super(p1, 1);
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/ei;-><init>(Landroid/content/Context;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.my.target|Lcom/my/target/ei;-><init>(Landroid/content/Context;)V")) {
            return;
        }
        byte b2 = 0;
        super(p1, 1);
        this.cj = new TextView(p1);
        this.ch = new TextView(p1);
        this.ci = new ca(p1);
        this.bL = new Button(p1);
        this.cl = new TextView(p1);
        this.cm = new FrameLayout(p1);
        this.cp = new ed(p1);
        this.cq = new ed(p1);
        this.cr = new ed(p1);
        this.cn = new TextView(p1);
        this.bm = new eg(p1, cm.x(p1), false);
        this.co = new dz(p1);
        this.bp = new by(p1);
        this.ck = new LinearLayout(p1);
        this.aw = cm.x(p1);
        this.cs = new b(this, b2);
        this.ct = new c(this, b2);
        this.cu = new a(this, b2);
        cm.a(this.cj, "dismiss_button");
        cm.a(this.ch, "title_text");
        cm.a(this.ci, "stars_view");
        cm.a(this.bL, "cta_button");
        cm.a(this.cl, "replay_text");
        cm.a(this.cm, "shadow");
        cm.a(this.cp, "pause_button");
        cm.a(this.cq, "play_button");
        cm.a(this.cr, "replay_button");
        cm.a(this.cn, "domain_text");
        cm.a(this.bm, "media_view");
        cm.a(this.co, "video_progress_wheel");
        cm.a(this.bp, "sound_button");
        this.cz = this.aw.n(28);
        this.padding = this.aw.n(16);
        this.cv = this.aw.n(4);
        setBackgroundColor(-16777216);
        int i = this.padding;
        this.bp.setId(bw);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.addRule(13, -1);
        this.bm.setLayoutParams(layoutParams);
        this.bm.setOnClickListener(this.ct);
        this.bm.setBackgroundColor(-16777216);
        this.bm.H();
        this.cm.setBackgroundColor(-1728053248);
        this.cm.setVisibility(8);
        this.cj.setTextSize(2, 16.0f);
        this.cj.setTransformationMethod(null);
        this.cj.setEllipsize(TextUtils.TruncateAt.END);
        this.cj.setVisibility(8);
        this.cj.setGravity(14);
        if (Build.VERSION.SDK_INT >= 17) {
            this.cj.setTextAlignment(4);
        }
        this.cj.setTextColor(-1);
        cm.a(this.cj, DrawableConstants.TRANSPARENT_GRAY, -1, -1, this.aw.n(1), this.aw.n(4));
        this.ch.setMaxLines(2);
        this.ch.setEllipsize(TextUtils.TruncateAt.END);
        this.ch.setTextSize(2, 18.0f);
        this.ch.setTextColor(-1);
        cm.a(this.bL, DrawableConstants.TRANSPARENT_GRAY, -1, -1, this.aw.n(1), this.aw.n(4));
        this.bL.setTextColor(-1);
        this.bL.setTransformationMethod(null);
        this.bL.setGravity(1);
        this.bL.setTextSize(2, 16.0f);
        this.bL.setMinimumWidth(this.aw.n(100));
        this.bL.setPadding(i, i, i, i);
        this.ch.setShadowLayer(this.aw.n(1), this.aw.n(1), this.aw.n(1), -16777216);
        this.cn.setTextColor(-3355444);
        this.cn.setMaxEms(10);
        this.cn.setShadowLayer(this.aw.n(1), this.aw.n(1), this.aw.n(1), -16777216);
        this.ck.setOnClickListener(this.cu);
        this.ck.setGravity(17);
        this.ck.setVisibility(8);
        this.ck.setPadding(this.aw.n(8), 0, this.aw.n(8), 0);
        this.cl.setSingleLine();
        this.cl.setEllipsize(TextUtils.TruncateAt.END);
        this.cl.setTypeface(this.cl.getTypeface(), 1);
        this.cl.setTextColor(-1);
        this.cl.setTextSize(2, 16.0f);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams2.leftMargin = this.aw.n(4);
        this.cr.setPadding(this.aw.n(16), this.aw.n(16), this.aw.n(16), this.aw.n(16));
        this.cp.setOnClickListener(this.cu);
        this.cp.setVisibility(8);
        this.cp.setPadding(this.aw.n(16), this.aw.n(16), this.aw.n(16), this.aw.n(16));
        this.cq.setOnClickListener(this.cu);
        this.cq.setVisibility(8);
        this.cq.setPadding(this.aw.n(16), this.aw.n(16), this.aw.n(16), this.aw.n(16));
        Context context = getContext();
        byte[] bArrDecode = Base64.decode("iVBORw0KGgoAAAANSUhEUgAAAEAAAABACAYAAACqaXHeAAAABmJLR0QA/wD/AP+gvaeTAAAACXBIWXMAAAsTAAALEwEAmpwYAAAAB3RJTUUH4AMXCy8fw79+rQAAAhVJREFUeNrt2y9IXlEYx3H3ooIiiCAIC4JgMRgsCyaLwWaxLK0srZhWVtYWVtYWlpYMNsvK0sKKRTANBivDIIggIiLiZ+URDncHFgzbznN+8d77nvPwvec99zz/xsa6uv4oPMWjzADgK55kBnCvj3icGQBc4hWmsgK41w/sZAPwswLiC9ayAJjGa1wNrt/hAxaaBlBcW8ReZTVc4CUmmwZQ3FvHYQXEd2w3DyDuj/AMJxUQn7HaNIDiuRm8wfUAwi3eY75pAMXzS9ivrIZz7GKiaQDF7zZwVAHxDVvNAyj2h+c4rYD4hJWmARRjzOItbir7wzvMNQ2gGGsZB5XVcIYXGG8aQDHmJo4rII6x2TyAGHc83vpZBcQBlpsGUIw/F/vA7QDCTewbs00DKOZZiS/DUKfxJRk1DaCYbyvOCkMdYaN5ADHnRJwazysg9rHUNIBi7vnwI4b7w3X4HTNNAyhsWA3PcqiT8ERHTQMobNmOWMNQh1hvHkDYMxlRp4sKiD0sNg2gsGsh4pB3AwhXEbecbhpAYd9aRKZVItgPT+v96wAKO3ciVzHUw9J6/wuAsHUqslaXFRC/pfVGY139L9A3wf4Z7AehfhTuzlB3h3tApIfE/jqAtEHRtGHx1ImRtKmxtMnRtOnx1AUSaUtk0hZJpS2TS10ombZUNm2xdPpy+d4w0VtmetNU2ra51I2TuVtnuxrWL/YiKQ6CN9uRAAAAAElFTkSuQmCC", 0);
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inDensity = 420;
        options.inTargetDensity = context.getResources().getDisplayMetrics().densityDpi;
        Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArrDecode, 0, bArrDecode.length, options);
        if (bitmapDecodeByteArray != null) {
            this.cq.setImageBitmap(bitmapDecodeByteArray);
        }
        Context context2 = getContext();
        byte[] bArrDecode2 = Base64.decode("iVBORw0KGgoAAAANSUhEUgAAAEAAAABACAYAAACqaXHeAAAABmJLR0QA/wD/AP+gvaeTAAAACXBIWXMAAAsTAAALEwEAmpwYAAAAB3RJTUUH4AMXCjITNKc0rQAAAJFJREFUeNrt2tENgCAMQEEwLuD+QzpC3cBURWLsvV+JNRfhi9YkSSpbP3sYETF0WO89s27m3KX6H1AeYL2wdrs5Y3/4ja/OTZ8B2f074h0z5zoDAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAA/lr6rvDoK+xfmWsLNEmSVLUD47EiX/OuE8UAAAAASUVORK5CYII=", 0);
        BitmapFactory.Options options2 = new BitmapFactory.Options();
        options2.inDensity = 420;
        options2.inTargetDensity = context2.getResources().getDisplayMetrics().densityDpi;
        Bitmap bitmapDecodeByteArray2 = BitmapFactory.decodeByteArray(bArrDecode2, 0, bArrDecode2.length, options2);
        if (bitmapDecodeByteArray2 != null) {
            this.cp.setImageBitmap(bitmapDecodeByteArray2);
        }
        cm.a(this.cp, DrawableConstants.TRANSPARENT_GRAY, -1, -1, this.aw.n(1), this.aw.n(4));
        cm.a(this.cq, DrawableConstants.TRANSPARENT_GRAY, -1, -1, this.aw.n(1), this.aw.n(4));
        cm.a(this.cr, DrawableConstants.TRANSPARENT_GRAY, -1, -1, this.aw.n(1), this.aw.n(4));
        this.ci.setStarSize(this.aw.n(12));
        this.co.setVisibility(8);
        eg egVar = this.bm;
        if (egVar != null) {
            addView(egVar);
        }
        FrameLayout frameLayout = this.cm;
        if (frameLayout != null) {
            addView(frameLayout);
        }
        by byVar = this.bp;
        if (byVar != null) {
            addView(byVar);
        }
        TextView textView = this.cj;
        if (textView != null) {
            addView(textView);
        }
        dz dzVar = this.co;
        if (dzVar != null) {
            addView(dzVar);
        }
        LinearLayout linearLayout = this.ck;
        if (linearLayout != null) {
            addView(linearLayout);
        }
        ed edVar = this.cp;
        if (edVar != null) {
            addView(edVar);
        }
        ed edVar2 = this.cq;
        if (edVar2 != null) {
            addView(edVar2);
        }
        ca caVar = this.ci;
        if (caVar != null) {
            addView(caVar);
        }
        TextView textView2 = this.cn;
        if (textView2 != null) {
            addView(textView2);
        }
        Button button = this.bL;
        if (button != null) {
            addView(button);
        }
        TextView textView3 = this.ch;
        if (textView3 != null) {
            addView(textView3);
        }
        LinearLayout linearLayout2 = this.ck;
        ed edVar3 = this.cr;
        if (edVar3 != null) {
            linearLayout2.addView(edVar3);
        }
        LinearLayout linearLayout3 = this.ck;
        TextView textView4 = this.cl;
        if (textView4 != null) {
            linearLayout3.addView(textView4, layoutParams2);
        }
    }

    public void safedk_ei_setBanner_718564c1b8d0068be0edf05fde3833c8(com.my.target.core.models.banners.h p0) {
        super.setBanner(p0);
        this.bm.a(p0, this.style);
        aj<VideoData> videoBanner = p0.getVideoBanner();
        if (videoBanner != null) {
            this.co.setMax(p0.getDuration());
            this.cy = videoBanner.isAllowReplay();
            this.cx = p0.getAllowCloseDelay();
            this.allowClose = p0.isAllowClose();
            this.bL.setText(p0.getCtaText());
            this.ch.setText(p0.getTitle());
            if ("store".equals(p0.getNavigationType())) {
                this.cn.setVisibility(8);
                if (p0.getVotes() != 0 && p0.getRating() > 0.0f) {
                    this.ci.setVisibility(0);
                    this.ci.setRating(p0.getRating());
                } else {
                    this.ci.setVisibility(8);
                }
            } else {
                this.ci.setVisibility(8);
                this.cn.setVisibility(0);
                this.cn.setText(p0.getDomain());
            }
            this.cA = videoBanner.getCloseActionText();
            this.cB = videoBanner.getCloseDelayActionText();
            this.cj.setText(this.cA);
            if (videoBanner.isAllowClose()) {
                if (videoBanner.getAllowCloseDelay() > 0.0f) {
                    this.cx = videoBanner.getAllowCloseDelay();
                    this.cj.setEnabled(false);
                    this.cj.setTextColor(-3355444);
                    this.cj.setPadding(this.cv, this.cv, this.cv, this.cv);
                    cm.a(this.cj, DrawableConstants.TRANSPARENT_GRAY, DrawableConstants.TRANSPARENT_GRAY, -3355444, this.aw.n(1), this.aw.n(4));
                    this.cj.setTextSize(2, 12.0f);
                } else {
                    this.cj.setPadding(this.padding, this.padding, this.padding, this.padding);
                    this.cj.setVisibility(0);
                }
            }
            this.cl.setText(videoBanner.getReplayActionText());
            Context context = getContext();
            byte[] bArrDecode = Base64.decode("iVBORw0KGgoAAAANSUhEUgAAAEAAAABACAYAAACqaXHeAAAABmJLR0QA/wD/AP+gvaeTAAAACXBIWXMAAAsTAAALEwEAmpwYAAAAB3RJTUUH4AMXCjM59gfMOgAAA59JREFUeNrtmkloFEEUhl/N6KgxriiJOHEXF4gENYlgRFA8uyAoCNGggl68CCJ6EQx6cCFqUFzABQQRMYh4EfSi4IJbiFERQVxRgxuRMWri5yE1UBY9yWh6Znq6+z+96a6ZV/8/tbz3qkRChAgRwiMAFgJngWgQyVcDHXTiFKCCRH4Df6MFKAkK+W0W+VfAxCAQV8A+i/wTIB4E8lHgpEX+LjA8COQHAM8t8o3ATKC338kXA59IjXbgEVAPLAb6+k2AHRbhVrrGV+AwMNVPIpx3INncjRi/gTPAWL+IcMIieBGIAXFgGXAU+OggRALY7ItIEdhvkTsNRIz3MWCp3h1sXAGK/RAHnLKIHUzRdgnwwmr7Epjsh3jggkWsNkXbQuC4Q8g8Ld9F6ANctYht7KL9GiNpAnib94ujDo5uaUIdwMo00uafhghNQL98F2EYcA9YlGb75daoOeqHnSHyj+23WyLMC1oRJQpct7LJXkETYSrwyxBhlQQNwAFrFKigCTDK2hXmBnEUnDMEOBZEARYaArwLogAF1jRIq4YQ8YsASqmEiNw2HpUHSgCNB4Y9KYgCPDXs8UEU4LNhF6bzhW7DRmCEiFTqjx+VUtc8LECrYfd3RQA9lxq03SgiZR4WIGbYv9yaAt8Me5DHp8DAFP3ukQDvDTvu8WxrnGG/dUUApdQrEUkYU2a8hwWYnGJH6PEu0GzYczwaCSoRqTIeNbkpwFXDnu/Rf79URJKnyz9E5Kab6i4wYuxvQKEHR8BO8+DE7R+PAu8MB6s9Rj4GvDH6tzYTTvZaVZeIhwSoMfr2HRiUCSd21aXGI+T7WRcu6jLp7Ijh6AMw1AMCmKXxtozeLgOKgC+Gw4ZcFiCB2fpWSRLbsuF0nXUYsSlH5EfqE+IknmblSo0+1m6wRKjOMvnB+jzQHPpl2ezAEOCx0YEOYH2WfMct8rlZkIES4LXVkXqgTwZ9Vjn43JrLFXgC8Mzq0H2g0mU/BTrSa7d8bfHCPlwE3HC41XWyp9fbdIS3Tt8fxprzq7wUivYGdmnithCXgRXpxgw67K4A9ljhdxKPgVK3+q5cFqJcRA6JyAyn1zpFfaBz9RZdtYnpStNonc/PEpEhDt9vE5FaEdmtlPrh2YoEEAEWpbje9j9o1aNrhOQbgOlAncNC2R0SwCVgZaZTb5VFMUpEpEJEpojIGBEZLJ21+zbpLGe3iMgTEXkoIneUUj8lRIgQIUKECJFJ/AEepzU1TSID5QAAAABJRU5ErkJggg==", 0);
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inDensity = 420;
            options.inTargetDensity = context.getResources().getDisplayMetrics().densityDpi;
            Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArrDecode, 0, bArrDecode.length, options);
            if (bitmapDecodeByteArray != null) {
                this.cr.setImageBitmap(bitmapDecodeByteArray);
            }
            if (videoBanner.isAutoPlay()) {
                this.bm.I();
                J();
            } else {
                B();
            }
        }
    }

    public void safedk_ei_G_98a6bbc67b0a726b1178f182b545fed1() {
        this.cj.setText(this.cA);
        this.cj.setTextSize(2, 16.0f);
        this.cj.setVisibility(0);
        this.cj.setTextColor(-1);
        this.cj.setEnabled(true);
        this.cj.setPadding(this.padding, this.padding, this.padding, this.padding);
        cm.a(this.cj, DrawableConstants.TRANSPARENT_GRAY, -1, -1, this.aw.n(1), this.aw.n(4));
        this.cC = true;
    }

    public void safedk_ei_finish_5f19358a791a216173fb44cd7b9727ff() {
        this.co.setVisibility(8);
        this.cw = 4;
        if (this.cy) {
            this.ck.setVisibility(0);
            this.cm.setVisibility(0);
        }
        this.cq.setVisibility(8);
        this.cp.setVisibility(8);
    }

    public void safedk_ei_setTimeChanged_d345fe30a7ef1b139ecb81099f4d6da8(float p0) {
        if (!this.cC && this.allowClose && this.cx > 0.0f && this.cx >= p0) {
            if (this.cj.getVisibility() != 0) {
                this.cj.setVisibility(0);
            }
            if (this.cB != null) {
                int iCeil = (int) Math.ceil(this.cx - p0);
                String strValueOf = String.valueOf(iCeil);
                if (this.cx > 9.0f && iCeil <= 9) {
                    strValueOf = "0".concat(String.valueOf(strValueOf));
                }
                this.cj.setText(this.cB.replace("%d", strValueOf));
            }
        }
        if (this.co.getVisibility() != 0) {
            this.co.setVisibility(0);
        }
        this.co.setProgress(p0 / this.bA);
        this.co.setDigit((int) Math.ceil(this.bA - p0));
    }

    public void safedk_ei_b_81221f55d7b26de4cbcbf3331093d4bb(com.my.target.core.models.banners.h p0) {
        this.bm.setOnClickListener(null);
        this.bp.setVisibility(8);
        G();
        J();
    }

    protected void safedk_ei_onMeasure_753ad86f95c693178888dca75bc2684d(int p0, int p1) {
        this.bp.measure(View.MeasureSpec.makeMeasureSpec(this.cz, 1073741824), View.MeasureSpec.makeMeasureSpec(this.cz, 1073741824));
        this.co.measure(View.MeasureSpec.makeMeasureSpec(this.cz, 1073741824), View.MeasureSpec.makeMeasureSpec(this.cz, 1073741824));
        int size = View.MeasureSpec.getSize(p0);
        int size2 = View.MeasureSpec.getSize(p1);
        this.bm.measure(View.MeasureSpec.makeMeasureSpec(size, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(size2, Integer.MIN_VALUE));
        int i = size - (this.padding << 1);
        int i2 = size2 - (this.padding << 1);
        this.cj.measure(View.MeasureSpec.makeMeasureSpec(i / 2, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(i2, Integer.MIN_VALUE));
        this.cp.measure(View.MeasureSpec.makeMeasureSpec(i, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(i2, Integer.MIN_VALUE));
        this.cq.measure(View.MeasureSpec.makeMeasureSpec(i, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(i2, Integer.MIN_VALUE));
        this.ck.measure(View.MeasureSpec.makeMeasureSpec(i, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(i2, Integer.MIN_VALUE));
        this.ci.measure(View.MeasureSpec.makeMeasureSpec(i, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(i2, Integer.MIN_VALUE));
        this.cm.measure(View.MeasureSpec.makeMeasureSpec(this.bm.getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(this.bm.getMeasuredHeight(), 1073741824));
        this.bL.measure(View.MeasureSpec.makeMeasureSpec(i, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(i2, Integer.MIN_VALUE));
        this.ch.measure(View.MeasureSpec.makeMeasureSpec(i, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(i2, Integer.MIN_VALUE));
        this.cn.measure(View.MeasureSpec.makeMeasureSpec(i, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(i2, Integer.MIN_VALUE));
        if (size > size2) {
            int measuredWidth = this.bL.getMeasuredWidth();
            int measuredWidth2 = this.ch.getMeasuredWidth();
            if (measuredWidth + measuredWidth2 + this.co.getMeasuredWidth() + Math.max(this.ci.getMeasuredWidth(), this.cn.getMeasuredWidth()) + (this.padding * 3) > i) {
                int measuredWidth3 = (i - this.co.getMeasuredWidth()) - (this.padding * 3);
                this.bL.measure(View.MeasureSpec.makeMeasureSpec(measuredWidth3 / 3, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(i2, Integer.MIN_VALUE));
                this.ci.measure(View.MeasureSpec.makeMeasureSpec(measuredWidth3 / 3, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(i2, Integer.MIN_VALUE));
                this.cn.measure(View.MeasureSpec.makeMeasureSpec(measuredWidth3 / 3, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(i2, Integer.MIN_VALUE));
                this.ch.measure(View.MeasureSpec.makeMeasureSpec(((measuredWidth3 - this.bL.getMeasuredWidth()) - this.cn.getMeasuredWidth()) - this.ci.getMeasuredWidth(), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(i2, Integer.MIN_VALUE));
            }
        }
        setMeasuredDimension(size, size2);
    }

    public boolean safedk_ei_isPlaying_d632fbe7110badecb639713ce630b42b() {
        return this.bm.isPlaying();
    }

    public boolean safedk_ei_isPaused_c987b4d465bf31e4d9de7289283e35f3() {
        return this.bm.isPaused();
    }

    @NonNull
    public by safedk_ei_getSoundButton_6f7e9b4e78a8ffade16ae0b35ded7461() {
        return this.bp;
    }

    public View safedk_ei_getCloseButton_a892283130126919b31d30f9fbfe15b2() {
        return this.cj;
    }

    public void safedk_ei_play_1355f94a4790972734aa879ca541cc38() {
        C();
        this.bm.I();
    }

    protected void safedk_ei_onLayout_00ab23aa57b5ddf33776935cd2b12f68(boolean p0, int p1, int p2, int p3, int p4) {
        int i = p3 - p1;
        int i2 = p4 - p2;
        int measuredWidth = this.bm.getMeasuredWidth();
        int measuredHeight = this.bm.getMeasuredHeight();
        int i3 = (i - measuredWidth) >> 1;
        int i4 = (i2 - measuredHeight) >> 1;
        this.bm.layout(i3, i4, measuredWidth + i3, measuredHeight + i4);
        this.cm.layout(this.bm.getLeft(), this.bm.getTop(), this.bm.getRight(), this.bm.getBottom());
        int measuredWidth2 = this.cq.getMeasuredWidth();
        int measuredHeight2 = this.cq.getMeasuredHeight();
        this.cq.layout((p3 >> 1) - (measuredWidth2 >> 1), (p4 >> 1) - (measuredHeight2 >> 1), (measuredWidth2 >> 1) + (p3 >> 1), (measuredHeight2 >> 1) + (p4 >> 1));
        int measuredWidth3 = this.cp.getMeasuredWidth();
        int measuredHeight3 = this.cp.getMeasuredHeight();
        this.cp.layout((p3 >> 1) - (measuredWidth3 >> 1), (p4 >> 1) - (measuredHeight3 >> 1), (measuredWidth3 >> 1) + (p3 >> 1), (measuredHeight3 >> 1) + (p4 >> 1));
        int measuredWidth4 = this.ck.getMeasuredWidth();
        int measuredHeight4 = this.ck.getMeasuredHeight();
        this.ck.layout((p3 >> 1) - (measuredWidth4 >> 1), (p4 >> 1) - (measuredHeight4 >> 1), (measuredWidth4 >> 1) + (p3 >> 1), (measuredHeight4 >> 1) + (p4 >> 1));
        this.cj.layout(this.padding, this.padding, this.padding + this.cj.getMeasuredWidth(), this.padding + this.cj.getMeasuredHeight());
        if (i > i2) {
            int iMax = Math.max(this.bL.getMeasuredHeight(), Math.max(this.ch.getMeasuredHeight(), this.ci.getMeasuredHeight()));
            this.bL.layout((i - this.padding) - this.bL.getMeasuredWidth(), ((i2 - this.padding) - this.bL.getMeasuredHeight()) - ((iMax - this.bL.getMeasuredHeight()) >> 1), i - this.padding, (i2 - this.padding) - ((iMax - this.bL.getMeasuredHeight()) >> 1));
            this.bp.layout((this.bL.getRight() - this.bp.getMeasuredWidth()) + this.bp.getPadding(), (((this.bm.getBottom() - (this.padding << 1)) - this.bp.getMeasuredHeight()) - iMax) + this.bp.getPadding(), this.bL.getRight() + this.bp.getPadding(), ((this.bm.getBottom() - (this.padding << 1)) - iMax) + this.bp.getPadding());
            this.ci.layout((this.bL.getLeft() - this.padding) - this.ci.getMeasuredWidth(), ((i2 - this.padding) - this.ci.getMeasuredHeight()) - ((iMax - this.ci.getMeasuredHeight()) >> 1), this.bL.getLeft() - this.padding, (i2 - this.padding) - ((iMax - this.ci.getMeasuredHeight()) >> 1));
            this.cn.layout((this.bL.getLeft() - this.padding) - this.cn.getMeasuredWidth(), ((i2 - this.padding) - this.cn.getMeasuredHeight()) - ((iMax - this.cn.getMeasuredHeight()) >> 1), this.bL.getLeft() - this.padding, (i2 - this.padding) - ((iMax - this.cn.getMeasuredHeight()) >> 1));
            int iMin = Math.min(this.ci.getLeft(), this.cn.getLeft());
            this.ch.layout((iMin - this.padding) - this.ch.getMeasuredWidth(), ((i2 - this.padding) - this.ch.getMeasuredHeight()) - ((iMax - this.ch.getMeasuredHeight()) >> 1), iMin - this.padding, (i2 - this.padding) - ((iMax - this.ch.getMeasuredHeight()) >> 1));
            this.co.layout(this.padding, ((i2 - this.padding) - this.co.getMeasuredHeight()) - ((iMax - this.co.getMeasuredHeight()) >> 1), this.padding + this.co.getMeasuredWidth(), (i2 - this.padding) - ((iMax - this.co.getMeasuredHeight()) >> 1));
            return;
        }
        this.bp.layout(((this.bm.getRight() - this.padding) - this.bp.getMeasuredWidth()) + this.bp.getPadding(), ((this.bm.getBottom() - this.padding) - this.bp.getMeasuredHeight()) + this.bp.getPadding(), (this.bm.getRight() - this.padding) + this.bp.getPadding(), (this.bm.getBottom() - this.padding) + this.bp.getPadding());
        this.ch.layout((i >> 1) - (this.ch.getMeasuredWidth() >> 1), this.bm.getBottom() + this.padding, (i >> 1) + (this.ch.getMeasuredWidth() >> 1), this.bm.getBottom() + this.padding + this.ch.getMeasuredHeight());
        this.ci.layout((i >> 1) - (this.ci.getMeasuredWidth() >> 1), this.ch.getBottom() + this.padding, (i >> 1) + (this.ci.getMeasuredWidth() >> 1), this.ch.getBottom() + this.padding + this.ci.getMeasuredHeight());
        this.cn.layout((i >> 1) - (this.cn.getMeasuredWidth() >> 1), this.ch.getBottom() + this.padding, (i >> 1) + (this.cn.getMeasuredWidth() >> 1), this.ch.getBottom() + this.padding + this.cn.getMeasuredHeight());
        this.bL.layout((i >> 1) - (this.bL.getMeasuredWidth() >> 1), this.ci.getBottom() + this.padding, (i >> 1) + (this.bL.getMeasuredWidth() >> 1), this.ci.getBottom() + this.padding + this.bL.getMeasuredHeight());
        this.co.layout(this.padding, (this.bm.getBottom() - this.padding) - this.co.getMeasuredHeight(), this.padding + this.co.getMeasuredWidth(), this.bm.getBottom() - this.padding);
    }

    public void safedk_ei_setInterstitialPromoViewListener_9696031c6ed63d5dc842cc72d9e099b3(ee.b p0) {
        super.setInterstitialPromoViewListener(p0);
        this.bm.setVideoListener(p0);
    }

    public void safedk_ei_resume_ee1b92e929fd102af2794d78405e2c43() {
        C();
        this.bm.resume();
    }

    public void safedk_ei_setClickArea_6052159785263920b0c4c222b7981631(af p0) {
        g.a("Apply click area " + p0.O() + " to view");
        if (p0.cE) {
            setOnClickListener(this.bx);
        }
        if (p0.cy || p0.cE) {
            this.bL.setOnClickListener(this.bx);
        } else {
            this.bL.setOnClickListener(null);
            this.bL.setEnabled(false);
        }
        if (p0.cs || p0.cE) {
            this.ch.setOnClickListener(this.bx);
        } else {
            this.ch.setOnClickListener(null);
        }
        if (p0.cw || p0.cE) {
            this.ci.setOnClickListener(this.bx);
        } else {
            this.ci.setOnClickListener(null);
        }
        if (p0.cB || p0.cE) {
            this.cn.setOnClickListener(this.bx);
        } else {
            this.cn.setOnClickListener(null);
        }
        if (p0.cD || p0.cE) {
            setOnClickListener(this.bx);
        }
    }

    public void safedk_ei_f_6ae8d7e26d338947006b43fd6b65581e(boolean p0) {
        this.bm.h(true);
    }

    public void safedk_ei_pause_75fb3131937b11caa0c48b88716b1029() {
        B();
        this.bm.pause();
    }

    public void safedk_ei_e_228c5d34c76cda48eb6f85e857bf486a(int p0) {
        this.bm.e(p0);
    }

    protected void safedk_ei_setLayoutOrientation_93442aab0f7353cc605fbab90528cb89(int p0) {
    }

    private void safedk_ei_J_ff8d58e079a6c4d0c4a41ae305b4122e() {
        this.cw = 0;
        this.ck.setVisibility(8);
        this.cq.setVisibility(8);
        this.cp.setVisibility(8);
        this.cm.setVisibility(8);
    }

    private void safedk_ei_B_38c7f17100ba57584cd27da82c55bdd2() {
        this.cw = 1;
        this.ck.setVisibility(8);
        this.cq.setVisibility(0);
        this.cp.setVisibility(8);
        this.cm.setVisibility(0);
    }

    private void safedk_ei_C_11cb5ffbac9d7829a81253620bca2935() {
        this.ck.setVisibility(8);
        this.cq.setVisibility(8);
        if (this.cw != 2) {
            this.cp.setVisibility(8);
        }
    }

    /* JADX INFO: compiled from: VideoStyleView.java */
    /* JADX INFO: loaded from: classes2.dex */
    private class a implements View.OnClickListener {
        private a() {
        }

        /* synthetic */ a(ei eiVar, byte b) {
            this();
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View v) {
            if (v == ei.a(ei.this)) {
                if (ei.this.ad != null) {
                    ei.this.ad.onPlayClicked();
                }
                ei.b(ei.this);
            } else {
                if (v == ei.c(ei.this)) {
                    if (ei.d(ei.this).isPlaying() && ei.this.ad != null) {
                        ei.this.ad.onPauseClicked();
                        return;
                    }
                    return;
                }
                if (v == ei.e(ei.this)) {
                    if (ei.this.ad != null) {
                        if (ei.this.isPaused()) {
                            ei.this.ad.D();
                        } else {
                            ei.this.ad.onPlayClicked();
                        }
                    }
                    ei.b(ei.this);
                }
            }
        }
    }

    /* JADX INFO: compiled from: VideoStyleView.java */
    /* JADX INFO: loaded from: classes2.dex */
    private class b implements Runnable {
        private b() {
        }

        /* synthetic */ b(ei eiVar, byte b) {
            this();
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (ei.f(ei.this) == 2 || ei.f(ei.this) == 0) {
                ei.b(ei.this);
            }
        }
    }

    /* JADX INFO: compiled from: VideoStyleView.java */
    /* JADX INFO: loaded from: classes2.dex */
    private class c implements View.OnClickListener {
        private c() {
        }

        /* synthetic */ c(ei eiVar, byte b) {
            this();
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            ei.this.removeCallbacks(ei.g(ei.this));
            if (ei.f(ei.this) == 2) {
                ei.b(ei.this);
                return;
            }
            if (ei.f(ei.this) == 0 || ei.f(ei.this) == 3) {
                ei.h(ei.this);
            }
            ei.this.postDelayed(ei.g(ei.this), 4000L);
        }
    }

    static void safedk_ei_h_404d88dc1dc605a5a8e322ba0d84d64b(ei p0) {
        p0.cw = 2;
        p0.ck.setVisibility(8);
        p0.cq.setVisibility(8);
        p0.cp.setVisibility(0);
        p0.cm.setVisibility(8);
    }
}
