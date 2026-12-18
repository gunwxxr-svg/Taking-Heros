package com.my.target;

import android.content.Context;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.safedk.android.SafeDK;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: compiled from: CarouselContainerView.java */
/* JADX INFO: loaded from: classes4.dex */
public final class em extends ee {

    @NonNull
    private final ee cL;

    @NonNull
    private final ee cM;

    @NonNull
    private ee cN;

    /* JADX WARN: Illegal instructions before constructor call */
    public em(@NonNull Context context) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/em;-><init>(Landroid/content/Context;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, startTimeStats);
        startTimeStats.stopMeasure("Lcom/my/target/em;-><init>(Landroid/content/Context;)V");
    }

    @Override // com.my.target.ee
    public final void G() {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/em;->G()V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/em;->G()V");
            safedk_em_G_7607c803dcbe770ebc79b6beb8fb27cc();
            startTimeStats.stopMeasure("Lcom/my/target/em;->G()V");
        }
    }

    @Override // com.my.target.ee
    public final void b(@NonNull com.my.target.core.models.banners.h hVar) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/em;->b(Lcom/my/target/core/models/banners/h;)V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/em;->b(Lcom/my/target/core/models/banners/h;)V");
            safedk_em_b_49f0813c545dee300191ea8b0e63309c(hVar);
            startTimeStats.stopMeasure("Lcom/my/target/em;->b(Lcom/my/target/core/models/banners/h;)V");
        }
    }

    @Override // com.my.target.ee
    public final void e(int i) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/em;->e(I)V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/em;->e(I)V");
            safedk_em_e_cda12c1f9bd19cea99b0b83942376bef(i);
            startTimeStats.stopMeasure("Lcom/my/target/em;->e(I)V");
        }
    }

    @Override // com.my.target.ee
    public final void f(boolean z) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/em;->f(Z)V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/em;->f(Z)V");
            safedk_em_f_78fc641123b80b6abfb3233e17e0b714(z);
            startTimeStats.stopMeasure("Lcom/my/target/em;->f(Z)V");
        }
    }

    @Override // com.my.target.ee
    public final void finish() {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/em;->finish()V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/em;->finish()V");
            safedk_em_finish_7bbc7134285d42d9415dfa3b01d57c09();
            startTimeStats.stopMeasure("Lcom/my/target/em;->finish()V");
        }
    }

    @Override // com.my.target.ee
    @Nullable
    public final View getCloseButton() {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/em;->getCloseButton()Landroid/view/View;");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            return new View(SafeDK.getInstance().getApplicationContext());
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.my.target", "Lcom/my/target/em;->getCloseButton()Landroid/view/View;");
        View viewSafedk_em_getCloseButton_8321c8a352efdfcb027b0d7ff2866239 = safedk_em_getCloseButton_8321c8a352efdfcb027b0d7ff2866239();
        startTimeStats.stopMeasure("Lcom/my/target/em;->getCloseButton()Landroid/view/View;");
        return viewSafedk_em_getCloseButton_8321c8a352efdfcb027b0d7ff2866239;
    }

    @Override // com.my.target.ee
    @NonNull
    public final int[] getNumbersOfCurrentShowingCards() {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/em;->getNumbersOfCurrentShowingCards()[I");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            super.getNumbersOfCurrentShowingCards();
            return (int[]) DexBridge.generateEmptyObject("[I");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.my.target", "Lcom/my/target/em;->getNumbersOfCurrentShowingCards()[I");
        int[] iArrSafedk_em_getNumbersOfCurrentShowingCards_c9d3fd89a287fbfa393a5f6c14f8ab9f = safedk_em_getNumbersOfCurrentShowingCards_c9d3fd89a287fbfa393a5f6c14f8ab9f();
        startTimeStats.stopMeasure("Lcom/my/target/em;->getNumbersOfCurrentShowingCards()[I");
        return iArrSafedk_em_getNumbersOfCurrentShowingCards_c9d3fd89a287fbfa393a5f6c14f8ab9f;
    }

    @Override // com.my.target.ee
    @Nullable
    public final by getSoundButton() {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/em;->getSoundButton()Lcom/my/target/by;");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            return (by) DexBridge.generateEmptyObject("Lcom/my/target/by;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.my.target", "Lcom/my/target/em;->getSoundButton()Lcom/my/target/by;");
        by byVarSafedk_em_getSoundButton_c8e1d43f6b40d281cad6022dc45a89d6 = safedk_em_getSoundButton_c8e1d43f6b40d281cad6022dc45a89d6();
        startTimeStats.stopMeasure("Lcom/my/target/em;->getSoundButton()Lcom/my/target/by;");
        return byVarSafedk_em_getSoundButton_c8e1d43f6b40d281cad6022dc45a89d6;
    }

    @Override // com.my.target.ee
    public final boolean isPaused() {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/em;->isPaused()Z");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.my.target", "Lcom/my/target/em;->isPaused()Z");
        boolean zSafedk_em_isPaused_d2363b96ac25e3f7d03758b0cc360bd1 = safedk_em_isPaused_d2363b96ac25e3f7d03758b0cc360bd1();
        startTimeStats.stopMeasure("Lcom/my/target/em;->isPaused()Z");
        return zSafedk_em_isPaused_d2363b96ac25e3f7d03758b0cc360bd1;
    }

    @Override // com.my.target.ee
    public final boolean isPlaying() {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/em;->isPlaying()Z");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.my.target", "Lcom/my/target/em;->isPlaying()Z");
        boolean zSafedk_em_isPlaying_fc42ff4b50ca6473339c01c89522b5fe = safedk_em_isPlaying_fc42ff4b50ca6473339c01c89522b5fe();
        startTimeStats.stopMeasure("Lcom/my/target/em;->isPlaying()Z");
        return zSafedk_em_isPlaying_fc42ff4b50ca6473339c01c89522b5fe;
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
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/em;->pause()V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/em;->pause()V");
            safedk_em_pause_e863b4cf3e5de9bbb89725e969eb8da9();
            startTimeStats.stopMeasure("Lcom/my/target/em;->pause()V");
        }
    }

    @Override // com.my.target.ee
    public final void play() {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/em;->play()V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/em;->play()V");
            safedk_em_play_7bb667ca6b6f12bac8c16011234078fb();
            startTimeStats.stopMeasure("Lcom/my/target/em;->play()V");
        }
    }

    @Override // com.my.target.ee
    public final void resume() {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/em;->resume()V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/em;->resume()V");
            safedk_em_resume_89f88df58c85319711b9d79e4699cba2();
            startTimeStats.stopMeasure("Lcom/my/target/em;->resume()V");
        }
    }

    @Override // com.my.target.ee
    public final void setBanner(@NonNull com.my.target.core.models.banners.h banner) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/em;->setBanner(Lcom/my/target/core/models/banners/h;)V");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            super.setBanner(banner);
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.my.target", "Lcom/my/target/em;->setBanner(Lcom/my/target/core/models/banners/h;)V");
        safedk_em_setBanner_3c9febc27b39d5499ecc3488671950d5(banner);
        startTimeStats.stopMeasure("Lcom/my/target/em;->setBanner(Lcom/my/target/core/models/banners/h;)V");
    }

    @Override // com.my.target.ee
    public final void setClickArea(@NonNull af area) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/em;->setClickArea(Lcom/my/target/af;)V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/em;->setClickArea(Lcom/my/target/af;)V");
            safedk_em_setClickArea_1ad5dd2369b7aadcd9e6acf99d1ba6d4(area);
            startTimeStats.stopMeasure("Lcom/my/target/em;->setClickArea(Lcom/my/target/af;)V");
        }
    }

    @Override // com.my.target.ee
    public final void setInterstitialPromoViewListener(@Nullable ee.b interstitialPromoViewListener) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/em;->setInterstitialPromoViewListener(Lcom/my/target/ee$b;)V");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            super.setInterstitialPromoViewListener(interstitialPromoViewListener);
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.my.target", "Lcom/my/target/em;->setInterstitialPromoViewListener(Lcom/my/target/ee$b;)V");
        safedk_em_setInterstitialPromoViewListener_4097c0b8e6fcd4ce5b4463fea147a35f(interstitialPromoViewListener);
        startTimeStats.stopMeasure("Lcom/my/target/em;->setInterstitialPromoViewListener(Lcom/my/target/ee$b;)V");
    }

    @Override // com.my.target.ee
    protected final void setLayoutOrientation(int orientation) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/em;->setLayoutOrientation(I)V");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            super.setLayoutOrientation(orientation);
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.my.target", "Lcom/my/target/em;->setLayoutOrientation(I)V");
        safedk_em_setLayoutOrientation_4fe36c26a8f33847ab28d305a3d55a5b(orientation);
        startTimeStats.stopMeasure("Lcom/my/target/em;->setLayoutOrientation(I)V");
    }

    @Override // com.my.target.ee
    public final void setTimeChanged(float f) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/em;->setTimeChanged(F)V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/em;->setTimeChanged(F)V");
            safedk_em_setTimeChanged_6064e42e6895c5d41dfc2bd7144eee7f(f);
            startTimeStats.stopMeasure("Lcom/my/target/em;->setTimeChanged(F)V");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private em(Context p1, StartTimeStats p2) {
        super(p1, 0);
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/em;-><init>(Landroid/content/Context;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.my.target|Lcom/my/target/em;-><init>(Landroid/content/Context;)V")) {
            return;
        }
        super(p1, 0);
        this.cL = new en(p1);
        this.cM = new ep(p1);
        this.cN = this.cM;
    }

    @NonNull
    public int[] safedk_em_getNumbersOfCurrentShowingCards_c9d3fd89a287fbfa393a5f6c14f8ab9f() {
        return this.cN.getNumbersOfCurrentShowingCards();
    }

    public void safedk_em_setBanner_3c9febc27b39d5499ecc3488671950d5(com.my.target.core.models.banners.h p0) {
        super.setBanner(p0);
        this.cM.setBanner(p0);
        this.cL.setBanner(p0);
    }

    public void safedk_em_b_49f0813c545dee300191ea8b0e63309c(com.my.target.core.models.banners.h p0) {
    }

    public void safedk_em_G_7607c803dcbe770ebc79b6beb8fb27cc() {
        this.cM.G();
        this.cL.G();
    }

    public boolean safedk_em_isPlaying_fc42ff4b50ca6473339c01c89522b5fe() {
        return false;
    }

    public boolean safedk_em_isPaused_d2363b96ac25e3f7d03758b0cc360bd1() {
        return false;
    }

    @Nullable
    public by safedk_em_getSoundButton_c8e1d43f6b40d281cad6022dc45a89d6() {
        return null;
    }

    @Nullable
    public View safedk_em_getCloseButton_8321c8a352efdfcb027b0d7ff2866239() {
        return null;
    }

    public void safedk_em_play_7bb667ca6b6f12bac8c16011234078fb() {
        this.cN.play();
    }

    public void safedk_em_finish_7bbc7134285d42d9415dfa3b01d57c09() {
    }

    public void safedk_em_setTimeChanged_6064e42e6895c5d41dfc2bd7144eee7f(float p0) {
    }

    public void safedk_em_resume_89f88df58c85319711b9d79e4699cba2() {
        this.cL.resume();
        this.cM.resume();
    }

    public void safedk_em_setClickArea_1ad5dd2369b7aadcd9e6acf99d1ba6d4(af p0) {
        g.a("Apply click area " + p0.O() + " to view");
        this.cL.setClickArea(p0);
        this.cM.setClickArea(p0);
    }

    public void safedk_em_f_78fc641123b80b6abfb3233e17e0b714(boolean p0) {
        this.cL.f(p0);
        this.cM.f(p0);
    }

    public void safedk_em_setInterstitialPromoViewListener_4097c0b8e6fcd4ce5b4463fea147a35f(ee.b p0) {
        super.setInterstitialPromoViewListener(p0);
        this.cL.setInterstitialPromoViewListener(p0);
        this.cM.setInterstitialPromoViewListener(p0);
    }

    public void safedk_em_pause_e863b4cf3e5de9bbb89725e969eb8da9() {
        this.cL.pause();
        this.cM.pause();
    }

    public void safedk_em_e_cda12c1f9bd19cea99b0b83942376bef(int p0) {
        this.cL.e(p0);
        this.cM.e(p0);
    }

    protected void safedk_em_setLayoutOrientation_4fe36c26a8f33847ab28d305a3d55a5b(int p0) {
        super.setLayoutOrientation(p0);
        ViewParent parent = this.cL.getParent();
        if (parent != null) {
            ((ViewGroup) parent).removeView(this.cL);
        }
        ViewParent parent2 = this.cM.getParent();
        if (parent2 != null) {
            ((ViewGroup) parent2).removeView(this.cM);
        }
        if (p0 == 2) {
            this.cN = this.cL;
        } else {
            this.cN = this.cM;
        }
        ee eeVar = this.cN;
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
        if (eeVar != null) {
            addView(eeVar, layoutParams);
        }
    }
}
