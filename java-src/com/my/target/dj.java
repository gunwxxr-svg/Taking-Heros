package com.my.target;

import android.content.Context;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.view.animation.TranslateAnimation;
import android.widget.FrameLayout;
import android.widget.ViewFlipper;
import com.safedk.android.SafeDK;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: StandardNativeHostFlipView.java */
/* JADX INFO: loaded from: classes4.dex */
public final class dj extends FrameLayout {
    private boolean aA;

    @NonNull
    private final ViewFlipper at;

    @NonNull
    private final ViewFlipper au;

    @NonNull
    private final ViewFlipper av;

    @NonNull
    private final b aw;
    private int ax;

    @Nullable
    private a ay;
    private int az;

    /* JADX INFO: compiled from: StandardNativeHostFlipView.java */
    /* JADX INFO: loaded from: classes3.dex */
    public interface a {
        void j(int i);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public dj(@NonNull Context context) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/dj;-><init>(Landroid/content/Context;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, startTimeStats);
        startTimeStats.stopMeasure("Lcom/my/target/dj;-><init>(Landroid/content/Context;)V");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    private dj(@NonNull Context context, byte b2) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/dj;-><init>(Landroid/content/Context;B)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, b2, startTimeStats);
        startTimeStats.stopMeasure("Lcom/my/target/dj;-><init>(Landroid/content/Context;B)V");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    private dj(@NonNull Context context, char c) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/dj;-><init>(Landroid/content/Context;C)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, c, startTimeStats);
        startTimeStats.stopMeasure("Lcom/my/target/dj;-><init>(Landroid/content/Context;C)V");
    }

    static /* synthetic */ int a(dj djVar, int i) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/dj;->a(Lcom/my/target/dj;I)I");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            return 0;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.my.target", "Lcom/my/target/dj;->a(Lcom/my/target/dj;I)I");
        int iSafedk_dj_a_e1af299d51cb285a6d5c30201bd2e3eb = safedk_dj_a_e1af299d51cb285a6d5c30201bd2e3eb(djVar, i);
        startTimeStats.stopMeasure("Lcom/my/target/dj;->a(Lcom/my/target/dj;I)I");
        return iSafedk_dj_a_e1af299d51cb285a6d5c30201bd2e3eb;
    }

    static /* synthetic */ a a(dj djVar) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/dj;->a(Lcom/my/target/dj;)Lcom/my/target/dj$a;");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.my.target", "Lcom/my/target/dj;->a(Lcom/my/target/dj;)Lcom/my/target/dj$a;");
        a aVarSafedk_dj_a_e286f423b75bf2c904924aa535d5ed35 = safedk_dj_a_e286f423b75bf2c904924aa535d5ed35(djVar);
        startTimeStats.stopMeasure("Lcom/my/target/dj;->a(Lcom/my/target/dj;)Lcom/my/target/dj$a;");
        return aVarSafedk_dj_a_e286f423b75bf2c904924aa535d5ed35;
    }

    static /* synthetic */ int b(dj djVar) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/dj;->b(Lcom/my/target/dj;)I");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            return 0;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.my.target", "Lcom/my/target/dj;->b(Lcom/my/target/dj;)I");
        int iSafedk_dj_b_581cc287206ba841b380c60bd620ff00 = safedk_dj_b_581cc287206ba841b380c60bd620ff00(djVar);
        startTimeStats.stopMeasure("Lcom/my/target/dj;->b(Lcom/my/target/dj;)I");
        return iSafedk_dj_b_581cc287206ba841b380c60bd620ff00;
    }

    static /* synthetic */ boolean c(dj djVar) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/dj;->c(Lcom/my/target/dj;)Z");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.my.target", "Lcom/my/target/dj;->c(Lcom/my/target/dj;)Z");
        boolean zSafedk_dj_c_4d815422661ad5daac18e6373e1fe12b = safedk_dj_c_4d815422661ad5daac18e6373e1fe12b(djVar);
        startTimeStats.stopMeasure("Lcom/my/target/dj;->c(Lcom/my/target/dj;)Z");
        return zSafedk_dj_c_4d815422661ad5daac18e6373e1fe12b;
    }

    public final void K() {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/dj;->K()V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/dj;->K()V");
            safedk_dj_K_d317d6be58a1746ae56e021e3309afb7();
            startTimeStats.stopMeasure("Lcom/my/target/dj;->K()V");
        }
    }

    public final boolean L() {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/dj;->L()Z");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.my.target", "Lcom/my/target/dj;->L()Z");
        boolean zSafedk_dj_L_29fb6ff4255822d914f5758bfcea890a = safedk_dj_L_29fb6ff4255822d914f5758bfcea890a();
        startTimeStats.stopMeasure("Lcom/my/target/dj;->L()Z");
        return zSafedk_dj_L_29fb6ff4255822d914f5758bfcea890a;
    }

    public final void M() {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/dj;->M()V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/dj;->M()V");
            safedk_dj_M_ad22b02a03eb881f16ee2744f146e4d7();
            startTimeStats.stopMeasure("Lcom/my/target/dj;->M()V");
        }
    }

    public final void N() {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/dj;->N()V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/dj;->N()V");
            safedk_dj_N_17785c696df939a63c1ee7a6ae269417();
            startTimeStats.stopMeasure("Lcom/my/target/dj;->N()V");
        }
    }

    public final void a(@NonNull ArrayList<dm> arrayList) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/dj;->a(Ljava/util/ArrayList;)V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/dj;->a(Ljava/util/ArrayList;)V");
            safedk_dj_a_5f0bb5234120ac005b8736225be0df6d(arrayList);
            startTimeStats.stopMeasure("Lcom/my/target/dj;->a(Ljava/util/ArrayList;)V");
        }
    }

    @NonNull
    public final ViewFlipper getBackgroundFlipper() {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/dj;->getBackgroundFlipper()Landroid/widget/ViewFlipper;");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            return new ViewFlipper(SafeDK.getInstance().getApplicationContext());
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.my.target", "Lcom/my/target/dj;->getBackgroundFlipper()Landroid/widget/ViewFlipper;");
        ViewFlipper viewFlipperSafedk_dj_getBackgroundFlipper_7436a63ac6471da084270c9689f6d253 = safedk_dj_getBackgroundFlipper_7436a63ac6471da084270c9689f6d253();
        startTimeStats.stopMeasure("Lcom/my/target/dj;->getBackgroundFlipper()Landroid/widget/ViewFlipper;");
        return viewFlipperSafedk_dj_getBackgroundFlipper_7436a63ac6471da084270c9689f6d253;
    }

    @NonNull
    public final ViewFlipper getCurrentFlipper() {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/dj;->getCurrentFlipper()Landroid/widget/ViewFlipper;");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            return new ViewFlipper(SafeDK.getInstance().getApplicationContext());
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.my.target", "Lcom/my/target/dj;->getCurrentFlipper()Landroid/widget/ViewFlipper;");
        ViewFlipper viewFlipperSafedk_dj_getCurrentFlipper_ef5d0856a143e2dd7912687a4873bf35 = safedk_dj_getCurrentFlipper_ef5d0856a143e2dd7912687a4873bf35();
        startTimeStats.stopMeasure("Lcom/my/target/dj;->getCurrentFlipper()Landroid/widget/ViewFlipper;");
        return viewFlipperSafedk_dj_getCurrentFlipper_ef5d0856a143e2dd7912687a4873bf35;
    }

    public final int getDisplayedBannerNumber() {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/dj;->getDisplayedBannerNumber()I");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            return 0;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.my.target", "Lcom/my/target/dj;->getDisplayedBannerNumber()I");
        int iSafedk_dj_getDisplayedBannerNumber_751271cc697a9f0db4067a42ee73ecad = safedk_dj_getDisplayedBannerNumber_751271cc697a9f0db4067a42ee73ecad();
        startTimeStats.stopMeasure("Lcom/my/target/dj;->getDisplayedBannerNumber()I");
        return iSafedk_dj_getDisplayedBannerNumber_751271cc697a9f0db4067a42ee73ecad;
    }

    public final boolean isAnimating() {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/dj;->isAnimating()Z");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.my.target", "Lcom/my/target/dj;->isAnimating()Z");
        boolean zSafedk_dj_isAnimating_42be731893109dddbdd808eb5fffa140 = safedk_dj_isAnimating_42be731893109dddbdd808eb5fffa140();
        startTimeStats.stopMeasure("Lcom/my/target/dj;->isAnimating()Z");
        return zSafedk_dj_isAnimating_42be731893109dddbdd808eb5fffa140;
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (DexBridge.isSDKEnabled("com.my.target")) {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        } else {
            setMeasuredDimension(0, 0);
        }
    }

    public final void setAnimationEndListener(@Nullable a animationEndListener) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/dj;->setAnimationEndListener(Lcom/my/target/dj$a;)V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/dj;->setAnimationEndListener(Lcom/my/target/dj$a;)V");
            safedk_dj_setAnimationEndListener_1490b8d783d6f04f85e11409381c867a(animationEndListener);
            startTimeStats.stopMeasure("Lcom/my/target/dj;->setAnimationEndListener(Lcom/my/target/dj$a;)V");
        }
    }

    public final void setAnimationType(int animationType) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/dj;->setAnimationType(I)V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/dj;->setAnimationType(I)V");
            safedk_dj_setAnimationType_a7084427edd9f7342498b514ef4aebb1(animationType);
            startTimeStats.stopMeasure("Lcom/my/target/dj;->setAnimationType(I)V");
        }
    }

    static int safedk_dj_a_e1af299d51cb285a6d5c30201bd2e3eb(dj p0, int p1) {
        p0.az = p1;
        return p1;
    }

    static a safedk_dj_a_e286f423b75bf2c904924aa535d5ed35(dj p0) {
        return p0.ay;
    }

    static int safedk_dj_b_581cc287206ba841b380c60bd620ff00(dj p0) {
        return p0.az;
    }

    static boolean safedk_dj_c_4d815422661ad5daac18e6373e1fe12b(dj p0) {
        p0.aA = false;
        return false;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    private dj(Context p1, StartTimeStats p2) {
        this(p1, (byte) 0);
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/dj;-><init>(Landroid/content/Context;)V");
        if (DexBridge.startMeasureIfSDKEnabled("com.my.target|Lcom/my/target/dj;-><init>(Landroid/content/Context;)V")) {
            this(p1, (byte) 0);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    private dj(Context p1, byte p2, StartTimeStats p3) {
        this(p1, (char) 0);
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/dj;-><init>(Landroid/content/Context;B)V");
        if (DexBridge.startMeasureIfSDKEnabled("com.my.target|Lcom/my/target/dj;-><init>(Landroid/content/Context;B)V")) {
            this(p1, (char) 0);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private dj(Context p1, char p2, StartTimeStats p3) {
        super(p1, null, 0);
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/dj;-><init>(Landroid/content/Context;C)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.my.target|Lcom/my/target/dj;-><init>(Landroid/content/Context;C)V")) {
            return;
        }
        byte b2 = 0;
        super(p1, null, 0);
        this.at = new ViewFlipper(p1);
        this.au = new ViewFlipper(p1);
        this.av = new ViewFlipper(p1);
        ViewFlipper viewFlipper = this.at;
        ViewFlipper viewFlipper2 = this.au;
        if (viewFlipper2 != null) {
            viewFlipper.addView(viewFlipper2);
        }
        ViewFlipper viewFlipper3 = this.at;
        ViewFlipper viewFlipper4 = this.av;
        if (viewFlipper4 != null) {
            viewFlipper3.addView(viewFlipper4);
        }
        this.ax = 0;
        ViewFlipper viewFlipper5 = this.at;
        if (viewFlipper5 != null) {
            addView(viewFlipper5);
        }
        this.aw = new b(this, b2);
    }

    public void safedk_dj_a_5f0bb5234120ac005b8736225be0df6d(ArrayList<dm> arrayList) {
        ViewFlipper currentFlipper = getCurrentFlipper();
        currentFlipper.removeAllViews();
        Iterator<dm> it = arrayList.iterator();
        while (it.hasNext()) {
            View viewO = it.next().O();
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
            if (viewO != null) {
                currentFlipper.addView(viewO, layoutParams);
            }
        }
    }

    public void safedk_dj_K_d317d6be58a1746ae56e021e3309afb7() {
        if (this.ax == 0) {
            this.at.setDisplayedChild(1);
            this.ax = 1;
        } else {
            this.at.setDisplayedChild(0);
            this.ax = 0;
        }
    }

    @NonNull
    public ViewFlipper safedk_dj_getCurrentFlipper_ef5d0856a143e2dd7912687a4873bf35() {
        return this.ax == 0 ? this.au : this.av;
    }

    @NonNull
    public ViewFlipper safedk_dj_getBackgroundFlipper_7436a63ac6471da084270c9689f6d253() {
        return this.ax == 0 ? this.av : this.au;
    }

    public int safedk_dj_getDisplayedBannerNumber_751271cc697a9f0db4067a42ee73ecad() {
        return this.az;
    }

    public void safedk_dj_setAnimationEndListener_1490b8d783d6f04f85e11409381c867a(a p0) {
        this.ay = p0;
    }

    public boolean safedk_dj_isAnimating_42be731893109dddbdd808eb5fffa140() {
        return this.aA;
    }

    public boolean safedk_dj_L_29fb6ff4255822d914f5758bfcea890a() {
        return getCurrentFlipper().getDisplayedChild() == getCurrentFlipper().getChildCount() + (-1);
    }

    public void safedk_dj_M_ad22b02a03eb881f16ee2744f146e4d7() {
        this.aA = true;
        getCurrentFlipper().showNext();
    }

    public void safedk_dj_N_17785c696df939a63c1ee7a6ae269417() {
        this.aA = true;
        getCurrentFlipper().setDisplayedChild(0);
    }

    /* JADX INFO: compiled from: StandardNativeHostFlipView.java */
    /* JADX INFO: loaded from: classes3.dex */
    private class b implements Animation.AnimationListener {
        private b() {
        }

        /* synthetic */ b(dj djVar, byte b) {
            this();
        }

        @Override // android.view.animation.Animation.AnimationListener
        public final void onAnimationStart(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public final void onAnimationEnd(Animation animation) {
            dj.a(dj.this, dj.this.getCurrentFlipper().getDisplayedChild());
            if (dj.a(dj.this) != null) {
                dj.a(dj.this).j(dj.b(dj.this));
            }
            dj.c(dj.this);
        }

        @Override // android.view.animation.Animation.AnimationListener
        public final void onAnimationRepeat(Animation animation) {
        }
    }

    public void safedk_dj_setAnimationType_a7084427edd9f7342498b514ef4aebb1(int p0) {
        Animation animationB;
        Animation animationC;
        if (p0 != 0) {
            if (p0 == 2) {
                long jB = com.my.target.core.presenters.a.B();
                TranslateAnimation translateAnimation = new TranslateAnimation(2, 1.0f, 2, 0.0f, 2, 0.0f, 2, 0.0f);
                translateAnimation.setDuration(jB);
                translateAnimation.setInterpolator(new AccelerateDecelerateInterpolator());
                animationB = translateAnimation;
            } else {
                animationB = Cdo.b(com.my.target.core.presenters.a.B());
            }
        } else {
            AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 1.0f);
            alphaAnimation.setDuration(10L);
            animationB = alphaAnimation;
        }
        if (p0 != 0) {
            if (p0 == 2) {
                long jB2 = com.my.target.core.presenters.a.B();
                animationC = new TranslateAnimation(2, 0.0f, 2, -1.0f, 2, 0.0f, 2, 0.0f);
                animationC.setDuration(jB2);
                animationC.setInterpolator(new AccelerateDecelerateInterpolator());
            } else {
                animationC = Cdo.c(com.my.target.core.presenters.a.B());
            }
        } else {
            AlphaAnimation alphaAnimation2 = new AlphaAnimation(1.0f, 0.0f);
            alphaAnimation2.setStartOffset(10L);
            alphaAnimation2.setDuration(10L);
            animationC = alphaAnimation2;
        }
        animationB.setAnimationListener(this.aw);
        this.at.setInAnimation(animationB);
        this.at.setOutAnimation(animationC);
        this.au.setInAnimation(animationB);
        this.au.setOutAnimation(animationC);
        this.av.setInAnimation(animationB);
        this.av.setOutAnimation(animationC);
    }
}
