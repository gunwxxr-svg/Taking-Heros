package com.my.target;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Bitmap;
import android.os.Build;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.WindowManager;
import android.widget.RelativeLayout;
import com.my.target.common.models.ImageData;
import com.my.target.common.models.VideoData;
import com.safedk.android.SafeDK;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: compiled from: DefaultView.java */
/* JADX INFO: loaded from: classes4.dex */
@SuppressLint({"ViewConstructor"})
public final class eb extends ee {
    private static final int bf = 0;
    private static final int bg = 0;
    private static final int bh = 0;
    private static final int bi = 0;
    private static final int bj = 0;

    @NonNull
    private final by F;

    @NonNull
    private final cm aw;

    @NonNull
    private final bv bk;

    @NonNull
    private final eh bl;

    @NonNull
    private final eg bm;

    @NonNull
    private final ef bn;

    @NonNull
    private final dz bo;

    @NonNull
    private final by bp;

    static {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/eb;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/eb;-><clinit>()V");
            safedk_eb_clinit_f598720b1aa512a2f44bb58f742d75c7();
            startTimeStats.stopMeasure("Lcom/my/target/eb;-><clinit>()V");
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public eb(@NonNull Context context) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/eb;-><init>(Landroid/content/Context;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, startTimeStats);
        startTimeStats.stopMeasure("Lcom/my/target/eb;-><init>(Landroid/content/Context;)V");
    }

    static /* synthetic */ by a(eb ebVar) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/eb;->a(Lcom/my/target/eb;)Lcom/my/target/by;");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            return (by) DexBridge.generateEmptyObject("Lcom/my/target/by;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.my.target", "Lcom/my/target/eb;->a(Lcom/my/target/eb;)Lcom/my/target/by;");
        by byVarSafedk_eb_a_06220f0339f8d6b02323ff6301e77c73 = safedk_eb_a_06220f0339f8d6b02323ff6301e77c73(ebVar);
        startTimeStats.stopMeasure("Lcom/my/target/eb;->a(Lcom/my/target/eb;)Lcom/my/target/by;");
        return byVarSafedk_eb_a_06220f0339f8d6b02323ff6301e77c73;
    }

    static /* synthetic */ ef b(eb ebVar) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/eb;->b(Lcom/my/target/eb;)Lcom/my/target/ef;");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            return (ef) DexBridge.generateEmptyObject("Lcom/my/target/ef;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.my.target", "Lcom/my/target/eb;->b(Lcom/my/target/eb;)Lcom/my/target/ef;");
        ef efVarSafedk_eb_b_e2451b80d6c188e4bb4740ad1fca5ff2 = safedk_eb_b_e2451b80d6c188e4bb4740ad1fca5ff2(ebVar);
        startTimeStats.stopMeasure("Lcom/my/target/eb;->b(Lcom/my/target/eb;)Lcom/my/target/ef;");
        return efVarSafedk_eb_b_e2451b80d6c188e4bb4740ad1fca5ff2;
    }

    @Override // com.my.target.ee
    public final void G() {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/eb;->G()V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/eb;->G()V");
            safedk_eb_G_934d7ab9f586cdaed6dffb2ff32374d4();
            startTimeStats.stopMeasure("Lcom/my/target/eb;->G()V");
        }
    }

    @Override // com.my.target.ee
    public final void b(@NonNull com.my.target.core.models.banners.h hVar) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/eb;->b(Lcom/my/target/core/models/banners/h;)V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/eb;->b(Lcom/my/target/core/models/banners/h;)V");
            safedk_eb_b_a2c7a0c494673a752976c52a271c32e5(hVar);
            startTimeStats.stopMeasure("Lcom/my/target/eb;->b(Lcom/my/target/core/models/banners/h;)V");
        }
    }

    @Override // com.my.target.ee
    public final void e(int i) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/eb;->e(I)V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/eb;->e(I)V");
            safedk_eb_e_8b1e5788b9c90cf40a28f8d145374533(i);
            startTimeStats.stopMeasure("Lcom/my/target/eb;->e(I)V");
        }
    }

    @Override // com.my.target.ee
    public final void f(boolean z) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/eb;->f(Z)V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/eb;->f(Z)V");
            safedk_eb_f_6478d340bef8dc0e7e40bf4684a040f8(z);
            startTimeStats.stopMeasure("Lcom/my/target/eb;->f(Z)V");
        }
    }

    @Override // com.my.target.ee
    public final void finish() {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/eb;->finish()V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/eb;->finish()V");
            safedk_eb_finish_19084a739282e6d65717bc6b010f3bc2();
            startTimeStats.stopMeasure("Lcom/my/target/eb;->finish()V");
        }
    }

    @Override // com.my.target.ee
    public final View getCloseButton() {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/eb;->getCloseButton()Landroid/view/View;");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            return new View(SafeDK.getInstance().getApplicationContext());
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.my.target", "Lcom/my/target/eb;->getCloseButton()Landroid/view/View;");
        View viewSafedk_eb_getCloseButton_55d47f2137e1a92a938c2fd2ffc09265 = safedk_eb_getCloseButton_55d47f2137e1a92a938c2fd2ffc09265();
        startTimeStats.stopMeasure("Lcom/my/target/eb;->getCloseButton()Landroid/view/View;");
        return viewSafedk_eb_getCloseButton_55d47f2137e1a92a938c2fd2ffc09265;
    }

    @Override // com.my.target.ee
    @NonNull
    public final by getSoundButton() {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/eb;->getSoundButton()Lcom/my/target/by;");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            return (by) DexBridge.generateEmptyObject("Lcom/my/target/by;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.my.target", "Lcom/my/target/eb;->getSoundButton()Lcom/my/target/by;");
        by byVarSafedk_eb_getSoundButton_22f9ebebb6484f1c1125d1017a7c9a7c = safedk_eb_getSoundButton_22f9ebebb6484f1c1125d1017a7c9a7c();
        startTimeStats.stopMeasure("Lcom/my/target/eb;->getSoundButton()Lcom/my/target/by;");
        return byVarSafedk_eb_getSoundButton_22f9ebebb6484f1c1125d1017a7c9a7c;
    }

    @Override // com.my.target.ee
    public final boolean isPaused() {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/eb;->isPaused()Z");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.my.target", "Lcom/my/target/eb;->isPaused()Z");
        boolean zSafedk_eb_isPaused_925b18bf26e1b9022756d1681ee4b5ee = safedk_eb_isPaused_925b18bf26e1b9022756d1681ee4b5ee();
        startTimeStats.stopMeasure("Lcom/my/target/eb;->isPaused()Z");
        return zSafedk_eb_isPaused_925b18bf26e1b9022756d1681ee4b5ee;
    }

    @Override // com.my.target.ee
    public final boolean isPlaying() {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/eb;->isPlaying()Z");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.my.target", "Lcom/my/target/eb;->isPlaying()Z");
        boolean zSafedk_eb_isPlaying_990dc609896cc379d71ffbe01517e4e4 = safedk_eb_isPlaying_990dc609896cc379d71ffbe01517e4e4();
        startTimeStats.stopMeasure("Lcom/my/target/eb;->isPlaying()Z");
        return zSafedk_eb_isPlaying_990dc609896cc379d71ffbe01517e4e4;
    }

    @Override // com.my.target.ee, android.widget.RelativeLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (DexBridge.isSDKEnabled("com.my.target")) {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        } else {
            setMeasuredDimension(0, 0);
        }
    }

    @Override // com.my.target.ee
    public final void pause() {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/eb;->pause()V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/eb;->pause()V");
            safedk_eb_pause_300f5250ef669f2a370f062c58f50a35();
            startTimeStats.stopMeasure("Lcom/my/target/eb;->pause()V");
        }
    }

    @Override // com.my.target.ee
    public final void play() {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/eb;->play()V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/eb;->play()V");
            safedk_eb_play_d4e64a151aa6c21fc3ce2f327d725f33();
            startTimeStats.stopMeasure("Lcom/my/target/eb;->play()V");
        }
    }

    @Override // com.my.target.ee
    public final void resume() {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/eb;->resume()V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/eb;->resume()V");
            safedk_eb_resume_8aee46a588db9c481602049bee35557c();
            startTimeStats.stopMeasure("Lcom/my/target/eb;->resume()V");
        }
    }

    @Override // com.my.target.ee
    public final void setBanner(@NonNull com.my.target.core.models.banners.h banner) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/eb;->setBanner(Lcom/my/target/core/models/banners/h;)V");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            super.setBanner(banner);
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.my.target", "Lcom/my/target/eb;->setBanner(Lcom/my/target/core/models/banners/h;)V");
        safedk_eb_setBanner_0e6d5c1722c46ebaec6753b2269fb680(banner);
        startTimeStats.stopMeasure("Lcom/my/target/eb;->setBanner(Lcom/my/target/core/models/banners/h;)V");
    }

    @Override // com.my.target.ee
    public final void setClickArea(@NonNull af area) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/eb;->setClickArea(Lcom/my/target/af;)V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/eb;->setClickArea(Lcom/my/target/af;)V");
            safedk_eb_setClickArea_719f1e5c6f54d20f0419cea844a037c1(area);
            startTimeStats.stopMeasure("Lcom/my/target/eb;->setClickArea(Lcom/my/target/af;)V");
        }
    }

    @Override // com.my.target.ee
    public final void setInterstitialPromoViewListener(@Nullable ee.b interstitialPromoViewListener) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/eb;->setInterstitialPromoViewListener(Lcom/my/target/ee$b;)V");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            super.setInterstitialPromoViewListener(interstitialPromoViewListener);
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.my.target", "Lcom/my/target/eb;->setInterstitialPromoViewListener(Lcom/my/target/ee$b;)V");
        safedk_eb_setInterstitialPromoViewListener_fd96a228f3f571f0c420e990189f41a6(interstitialPromoViewListener);
        startTimeStats.stopMeasure("Lcom/my/target/eb;->setInterstitialPromoViewListener(Lcom/my/target/ee$b;)V");
    }

    @Override // com.my.target.ee
    protected final void setLayoutOrientation(int orientation) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/eb;->setLayoutOrientation(I)V");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            super.setLayoutOrientation(orientation);
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.my.target", "Lcom/my/target/eb;->setLayoutOrientation(I)V");
        safedk_eb_setLayoutOrientation_f81ad4eca386d4f1586202874aa803ce(orientation);
        startTimeStats.stopMeasure("Lcom/my/target/eb;->setLayoutOrientation(I)V");
    }

    @Override // com.my.target.ee
    public final void setTimeChanged(float elapsedTime) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/eb;->setTimeChanged(F)V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/eb;->setTimeChanged(F)V");
            safedk_eb_setTimeChanged_a6cfd5b3465cad073318bd23c744423c(elapsedTime);
            startTimeStats.stopMeasure("Lcom/my/target/eb;->setTimeChanged(F)V");
        }
    }

    static by safedk_eb_a_06220f0339f8d6b02323ff6301e77c73(eb p0) {
        return p0.bp;
    }

    static ef safedk_eb_b_e2451b80d6c188e4bb4740ad1fca5ff2(eb p0) {
        return p0.bn;
    }

    static void safedk_eb_clinit_f598720b1aa512a2f44bb58f742d75c7() {
        bf = cm.bE();
        bg = cm.bE();
        bh = cm.bE();
        bi = cm.bE();
        bj = cm.bE();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private eb(Context p1, StartTimeStats p2) {
        super(p1, 0);
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/eb;-><init>(Landroid/content/Context;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.my.target|Lcom/my/target/eb;-><init>(Landroid/content/Context;)V")) {
            return;
        }
        super(p1, 0);
        boolean z = (getContext().getResources().getConfiguration().screenLayout & 15) >= 3;
        this.aw = cm.x(p1);
        this.bk = new bv(p1);
        this.bk.setId(bi);
        this.bl = new eh(p1, this.aw, z);
        this.bl.setId(bg);
        this.bm = new eg(p1, this.aw, z);
        this.bm.setId(bf);
        this.F = new by(p1);
        this.F.setId(bj);
        this.bo = new dz(p1);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
        layoutParams.addRule(3, bf);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams2.addRule(14, -1);
        this.bn = new ef(p1, this.aw);
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams3.addRule(12, -1);
        this.bn.setLayoutParams(layoutParams3);
        this.bn.setId(bh);
        this.bp = new by(p1);
        this.bp.setId(bw);
        cm.a(this.bk, "icon_image");
        cm.a(this.bp, "sound_button");
        cm.a(this.bl, "vertical_view");
        cm.a(this.bm, "media_view");
        cm.a(this.bn, "panel_view");
        cm.a(this.F, "close_button");
        cm.a(this.bo, "progress_wheel");
        View view = this.bn;
        if (view != null) {
            addView(view, 0);
        }
        View view2 = this.bk;
        if (view2 != null) {
            addView(view2, 0);
        }
        View view3 = this.bl;
        if (view3 != null) {
            addView(view3, 0, layoutParams);
        }
        View view4 = this.bm;
        if (view4 != null) {
            addView(view4, 0, layoutParams2);
        }
        View view5 = this.bp;
        if (view5 != null) {
            addView(view5);
        }
    }

    public void safedk_eb_setBanner_0e6d5c1722c46ebaec6753b2269fb680(com.my.target.core.models.banners.h p0) {
        int height;
        int width;
        dz dzVar;
        by byVar;
        super.setBanner(p0);
        this.bo.setVisibility(8);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(this.aw.n(28), this.aw.n(28));
        layoutParams.addRule(9);
        layoutParams.topMargin = this.aw.n(10);
        layoutParams.leftMargin = this.aw.n(10);
        this.bo.setLayoutParams(layoutParams);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams2.addRule(11);
        this.F.setVisibility(8);
        aj<VideoData> videoBanner = p0.getVideoBanner();
        if (videoBanner == null) {
            this.bp.setVisibility(8);
        }
        this.F.setLayoutParams(layoutParams2);
        if (this.F.getParent() == null && (byVar = this.F) != null) {
            addView(byVar);
        }
        if (this.bo.getParent() == null && (dzVar = this.bo) != null) {
            addView(dzVar);
        }
        WindowManager windowManager = (WindowManager) getContext().getSystemService("window");
        DisplayMetrics displayMetrics = new DisplayMetrics();
        if (windowManager != null) {
            windowManager.getDefaultDisplay().getMetrics(displayMetrics);
        }
        this.bn.H();
        this.bn.setBanner(p0);
        this.bl.c(displayMetrics.widthPixels, displayMetrics.heightPixels);
        this.bl.setBanner(p0);
        this.bm.H();
        this.bm.a(p0, this.style);
        ImageData closeIcon = p0.getCloseIcon();
        if (closeIcon != null && closeIcon.getData() != null) {
            this.F.b(closeIcon.getData(), true);
        } else {
            Bitmap bitmapI = bq.i(this.aw.n(28));
            if (bitmapI != null) {
                this.F.b(bitmapI, false);
            }
        }
        ImageData icon = p0.getIcon();
        if (icon != null) {
            width = icon.getWidth();
            height = icon.getHeight();
        } else {
            height = 0;
            width = 0;
        }
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams3.bottomMargin = this.aw.n(4);
        if (width != 0 && height != 0) {
            float f = height / width;
            int iN = this.aw.n(64);
            int iN2 = (int) (f * this.aw.n(64));
            layoutParams3.width = iN;
            layoutParams3.height = iN2;
            if (!(displayMetrics.widthPixels + displayMetrics.heightPixels < 1280)) {
                layoutParams3.bottomMargin = (-iN2) / 2;
            }
        }
        layoutParams3.addRule(8, bf);
        if (Build.VERSION.SDK_INT >= 17) {
            layoutParams3.setMarginStart(this.aw.n(20));
        } else {
            layoutParams3.leftMargin = this.aw.n(20);
        }
        this.bk.setLayoutParams(layoutParams3);
        if (icon != null) {
            this.bk.setImageBitmap(icon.getData());
        }
        if (videoBanner != null && videoBanner.isAutoPlay()) {
            this.bm.I();
            post(new Runnable() { // from class: com.my.target.eb.1
                @Override // java.lang.Runnable
                public final void run() {
                    eb.b(eb.this).a(eb.a(eb.this));
                }
            });
        }
    }

    public void safedk_eb_b_a2c7a0c494673a752976c52a271c32e5(com.my.target.core.models.banners.h p0) {
        this.bp.setVisibility(8);
        this.F.setVisibility(0);
        f(false);
        this.bm.b(p0);
    }

    public boolean safedk_eb_isPaused_925b18bf26e1b9022756d1681ee4b5ee() {
        return this.bm.isPaused();
    }

    @NonNull
    public by safedk_eb_getSoundButton_22f9ebebb6484f1c1125d1017a7c9a7c() {
        return this.bp;
    }

    public View safedk_eb_getCloseButton_55d47f2137e1a92a938c2fd2ffc09265() {
        return this.F;
    }

    public void safedk_eb_play_d4e64a151aa6c21fc3ce2f327d725f33() {
        this.bn.b(this.bp);
        this.bm.I();
    }

    public void safedk_eb_resume_8aee46a588db9c481602049bee35557c() {
        this.bn.b(this.bp);
        this.bm.resume();
    }

    public void safedk_eb_finish_19084a739282e6d65717bc6b010f3bc2() {
    }

    public void safedk_eb_f_6478d340bef8dc0e7e40bf4684a040f8(boolean p0) {
        this.bo.setVisibility(8);
        this.bn.c(this.bp);
        this.bm.h(p0);
    }

    public void safedk_eb_setClickArea_719f1e5c6f54d20f0419cea844a037c1(af p0) {
        g.a("Apply click area " + p0.O() + " to view");
        if (p0.cu || p0.cE) {
            this.bk.setOnClickListener(this.bx);
        } else {
            this.bk.setOnClickListener(null);
        }
        this.bl.a(p0, this.bx);
        this.bn.a(p0, this.bx);
        this.bm.setImageClickable(p0.cv || p0.cE);
    }

    public void safedk_eb_setInterstitialPromoViewListener_fd96a228f3f571f0c420e990189f41a6(ee.b p0) {
        super.setInterstitialPromoViewListener(p0);
        this.bm.setInterstitialPromoViewListener(p0);
    }

    public void safedk_eb_G_934d7ab9f586cdaed6dffb2ff32374d4() {
        this.F.setVisibility(0);
    }

    public void safedk_eb_setTimeChanged_a6cfd5b3465cad073318bd23c744423c(float p0) {
        this.bo.setVisibility(0);
        if (this.bA > 0.0f) {
            this.bo.setProgress(p0 / this.bA);
        }
        this.bo.setDigit((int) ((this.bA - p0) + 1.0f));
    }

    public boolean safedk_eb_isPlaying_990dc609896cc379d71ffbe01517e4e4() {
        return this.bm.isPlaying();
    }

    public void safedk_eb_pause_300f5250ef669f2a370f062c58f50a35() {
        this.bn.c(this.bp);
        this.bm.pause();
    }

    public void safedk_eb_e_8b1e5788b9c90cf40a28f8d145374533(int p0) {
        this.bm.e(p0);
    }

    protected void safedk_eb_setLayoutOrientation_f81ad4eca386d4f1586202874aa803ce(int p0) {
        super.setLayoutOrientation(p0);
        if (p0 == 1) {
            setBackgroundColor(-1);
            this.bl.setVisibility(0);
            this.bn.setVisibility(8);
            this.bk.setVisibility(0);
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
            layoutParams.addRule(2, bg);
            if (Build.VERSION.SDK_INT >= 17) {
                layoutParams.addRule(21, -1);
            } else {
                layoutParams.addRule(11, -1);
            }
            this.bp.setLayoutParams(layoutParams);
            this.bn.c(this.bp);
            return;
        }
        setBackgroundColor(-16777216);
        this.bl.setVisibility(8);
        this.bn.setVisibility(0);
        this.bk.setVisibility(8);
        if (this.bm.isPlaying()) {
            post(new Runnable() { // from class: com.my.target.eb.2
                @Override // java.lang.Runnable
                public final void run() {
                    eb.b(eb.this).a(eb.a(eb.this));
                }
            });
        }
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams2.addRule(2, bh);
        if (Build.VERSION.SDK_INT >= 17) {
            layoutParams2.addRule(21, -1);
        } else {
            layoutParams2.addRule(11, -1);
        }
        this.bp.setLayoutParams(layoutParams2);
    }
}
