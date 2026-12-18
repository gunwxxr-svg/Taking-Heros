package com.my.target;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Paint;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.support.annotation.VisibleForTesting;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.ViewFlipper;
import com.safedk.android.SafeDK;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.util.HashMap;

/* JADX INFO: compiled from: StandardNativeSlimView.java */
/* JADX INFO: loaded from: classes4.dex */
@SuppressLint({"ViewConstructor"})
public final class dk extends RelativeLayout implements View.OnTouchListener, dm {
    private static final int aC = 0;
    private static final int aD = 0;
    private static final int aE = 0;
    private static final int aF = 0;
    private static final int aG = 0;

    @VisibleForTesting
    static long aH;

    @NonNull
    private final cm P;

    @NonNull
    private final bu aI;

    @NonNull
    private final TextView aJ;

    @NonNull
    private final TextView aK;

    @NonNull
    private final TextView aL;

    @NonNull
    private final LinearLayout aM;

    @NonNull
    private final Button aN;

    @NonNull
    private final ca aO;

    @NonNull
    private final bx aP;

    @NonNull
    private final RelativeLayout aQ;

    @NonNull
    private final RelativeLayout aR;

    @NonNull
    private final ViewFlipper aS;

    @NonNull
    private final FrameLayout aT;

    @NonNull
    private final TextView aU;

    @NonNull
    private final TextView aV;

    @NonNull
    private final b aW;

    @NonNull
    private final HashMap<View, Boolean> aX;
    private final int aY;
    private final float aZ;

    @Nullable
    private View.OnClickListener a_;
    private final int ba;
    private int backgroundColor;
    private final int bb;
    private final int bc;
    private final int bd;
    private final int be;
    private final int bf;
    private final int bg;

    @Nullable
    private a bh;
    private int bi;
    private int bj;
    private boolean bk;
    private boolean bl;
    private boolean bm;

    /* JADX INFO: compiled from: StandardNativeSlimView.java */
    public interface a {
        boolean I();
    }

    static {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/dk;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/dk;-><clinit>()V");
            safedk_dk_clinit_4c9cab16573c3f0a118dd04c3cb20b3d();
            startTimeStats.stopMeasure("Lcom/my/target/dk;-><clinit>()V");
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public dk(@NonNull String str, @NonNull Context context) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/dk;-><init>(Ljava/lang/String;Landroid/content/Context;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(str, context, startTimeStats);
        startTimeStats.stopMeasure("Lcom/my/target/dk;-><init>(Ljava/lang/String;Landroid/content/Context;)V");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    private dk(@NonNull String str, @NonNull Context context, byte b2) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/dk;-><init>(Ljava/lang/String;Landroid/content/Context;B)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(str, context, b2, startTimeStats);
        startTimeStats.stopMeasure("Lcom/my/target/dk;-><init>(Ljava/lang/String;Landroid/content/Context;B)V");
    }

    static /* synthetic */ a a(dk dkVar) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/dk;->a(Lcom/my/target/dk;)Lcom/my/target/dk$a;");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.my.target", "Lcom/my/target/dk;->a(Lcom/my/target/dk;)Lcom/my/target/dk$a;");
        a aVarSafedk_dk_a_b30c24e1023d545b8ff06de8767856ee = safedk_dk_a_b30c24e1023d545b8ff06de8767856ee(dkVar);
        startTimeStats.stopMeasure("Lcom/my/target/dk;->a(Lcom/my/target/dk;)Lcom/my/target/dk$a;");
        return aVarSafedk_dk_a_b30c24e1023d545b8ff06de8767856ee;
    }

    static /* synthetic */ ViewFlipper b(dk dkVar) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/dk;->b(Lcom/my/target/dk;)Landroid/widget/ViewFlipper;");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            return new ViewFlipper(SafeDK.getInstance().getApplicationContext());
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.my.target", "Lcom/my/target/dk;->b(Lcom/my/target/dk;)Landroid/widget/ViewFlipper;");
        ViewFlipper viewFlipperSafedk_dk_b_c4800ade9ac6e82146c900805725da85 = safedk_dk_b_c4800ade9ac6e82146c900805725da85(dkVar);
        startTimeStats.stopMeasure("Lcom/my/target/dk;->b(Lcom/my/target/dk;)Landroid/widget/ViewFlipper;");
        return viewFlipperSafedk_dk_b_c4800ade9ac6e82146c900805725da85;
    }

    static /* synthetic */ b c(dk dkVar) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/dk;->c(Lcom/my/target/dk;)Lcom/my/target/dk$b;");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.my.target", "Lcom/my/target/dk;->c(Lcom/my/target/dk;)Lcom/my/target/dk$b;");
        b bVarSafedk_dk_c_f6bae6f30ffeb4ea2f304a90529ad54d = safedk_dk_c_f6bae6f30ffeb4ea2f304a90529ad54d(dkVar);
        startTimeStats.stopMeasure("Lcom/my/target/dk;->c(Lcom/my/target/dk;)Lcom/my/target/dk$b;");
        return bVarSafedk_dk_c_f6bae6f30ffeb4ea2f304a90529ad54d;
    }

    @Override // com.my.target.dm
    public final boolean H() {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/dk;->H()Z");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.my.target", "Lcom/my/target/dk;->H()Z");
        boolean zSafedk_dk_H_233cb708c298d2cec5443803d1d9a500 = safedk_dk_H_233cb708c298d2cec5443803d1d9a500();
        startTimeStats.stopMeasure("Lcom/my/target/dk;->H()Z");
        return zSafedk_dk_H_233cb708c298d2cec5443803d1d9a500;
    }

    @Override // com.my.target.dm
    @NonNull
    public final View O() {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/dk;->O()Landroid/view/View;");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            return new View(SafeDK.getInstance().getApplicationContext());
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.my.target", "Lcom/my/target/dk;->O()Landroid/view/View;");
        View viewSafedk_dk_O_9e7c324bf28738d963a167b3eb0ef578 = safedk_dk_O_9e7c324bf28738d963a167b3eb0ef578();
        startTimeStats.stopMeasure("Lcom/my/target/dk;->O()Landroid/view/View;");
        return viewSafedk_dk_O_9e7c324bf28738d963a167b3eb0ef578;
    }

    @Override // com.my.target.dm
    public final void P() {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/dk;->P()V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/dk;->P()V");
            safedk_dk_P_182ccb9d88eebbf8b4a3065aac41f529();
            startTimeStats.stopMeasure("Lcom/my/target/dk;->P()V");
        }
    }

    @Override // com.my.target.dm
    @SuppressLint({"ClickableViewAccessibility"})
    public final void a(@NonNull af afVar, boolean z, @NonNull View.OnClickListener onClickListener) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/dk;->a(Lcom/my/target/af;ZLandroid/view/View$OnClickListener;)V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/dk;->a(Lcom/my/target/af;ZLandroid/view/View$OnClickListener;)V");
            safedk_dk_a_9b3721667656b5d2e4cbe345d5f6deab(afVar, z, onClickListener);
            startTimeStats.stopMeasure("Lcom/my/target/dk;->a(Lcom/my/target/af;ZLandroid/view/View$OnClickListener;)V");
        }
    }

    @Override // com.my.target.dm
    public final void b(int i, int i2) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/dk;->b(II)V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/dk;->b(II)V");
            safedk_dk_b_8035fecc211374f8f9faab4628bf3de4(i, i2);
            startTimeStats.stopMeasure("Lcom/my/target/dk;->b(II)V");
        }
    }

    @Override // com.my.target.dm
    public final void b(@NonNull ah ahVar) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/dk;->b(Lcom/my/target/ah;)V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/dk;->b(Lcom/my/target/ah;)V");
            safedk_dk_b_fb481f0ba00b5739333729773e8192d5(ahVar);
            startTimeStats.stopMeasure("Lcom/my/target/dk;->b(Lcom/my/target/ah;)V");
        }
    }

    @Override // com.my.target.dm
    @NonNull
    public final bu getAgeRestrictionsView() {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/dk;->getAgeRestrictionsView()Lcom/my/target/bu;");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            return (bu) DexBridge.generateEmptyObject("Lcom/my/target/bu;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.my.target", "Lcom/my/target/dk;->getAgeRestrictionsView()Lcom/my/target/bu;");
        bu buVarSafedk_dk_getAgeRestrictionsView_0b0800d0e6bf38deff803652bf92e27d = safedk_dk_getAgeRestrictionsView_0b0800d0e6bf38deff803652bf92e27d();
        startTimeStats.stopMeasure("Lcom/my/target/dk;->getAgeRestrictionsView()Lcom/my/target/bu;");
        return buVarSafedk_dk_getAgeRestrictionsView_0b0800d0e6bf38deff803652bf92e27d;
    }

    @Override // com.my.target.dm
    @Nullable
    public final bx getBannerImage() {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/dk;->getBannerImage()Lcom/my/target/bx;");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            return (bx) DexBridge.generateEmptyObject("Lcom/my/target/bx;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.my.target", "Lcom/my/target/dk;->getBannerImage()Lcom/my/target/bx;");
        bx bxVarSafedk_dk_getBannerImage_057c3aae569a62220b75553c1f9f1391 = safedk_dk_getBannerImage_057c3aae569a62220b75553c1f9f1391();
        startTimeStats.stopMeasure("Lcom/my/target/dk;->getBannerImage()Lcom/my/target/bx;");
        return bxVarSafedk_dk_getBannerImage_057c3aae569a62220b75553c1f9f1391;
    }

    @Override // com.my.target.dm
    @NonNull
    public final Button getCtaButton() {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/dk;->getCtaButton()Landroid/widget/Button;");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            return new Button(SafeDK.getInstance().getApplicationContext());
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.my.target", "Lcom/my/target/dk;->getCtaButton()Landroid/widget/Button;");
        Button buttonSafedk_dk_getCtaButton_807a24da93f3afdd9531a05ae394f1f9 = safedk_dk_getCtaButton_807a24da93f3afdd9531a05ae394f1f9();
        startTimeStats.stopMeasure("Lcom/my/target/dk;->getCtaButton()Landroid/widget/Button;");
        return buttonSafedk_dk_getCtaButton_807a24da93f3afdd9531a05ae394f1f9;
    }

    @Override // com.my.target.dm
    @NonNull
    public final TextView getDescriptionTextView() {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/dk;->getDescriptionTextView()Landroid/widget/TextView;");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            return new TextView(SafeDK.getInstance().getApplicationContext());
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.my.target", "Lcom/my/target/dk;->getDescriptionTextView()Landroid/widget/TextView;");
        TextView textViewSafedk_dk_getDescriptionTextView_15fce77d4f6b60f9aacbe3a53791b4bf = safedk_dk_getDescriptionTextView_15fce77d4f6b60f9aacbe3a53791b4bf();
        startTimeStats.stopMeasure("Lcom/my/target/dk;->getDescriptionTextView()Landroid/widget/TextView;");
        return textViewSafedk_dk_getDescriptionTextView_15fce77d4f6b60f9aacbe3a53791b4bf;
    }

    @Override // com.my.target.dm
    @NonNull
    public final TextView getDisclaimerTextView() {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/dk;->getDisclaimerTextView()Landroid/widget/TextView;");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            return new TextView(SafeDK.getInstance().getApplicationContext());
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.my.target", "Lcom/my/target/dk;->getDisclaimerTextView()Landroid/widget/TextView;");
        TextView textViewSafedk_dk_getDisclaimerTextView_be3afe313950a83df19eafa5b9febf1c = safedk_dk_getDisclaimerTextView_be3afe313950a83df19eafa5b9febf1c();
        startTimeStats.stopMeasure("Lcom/my/target/dk;->getDisclaimerTextView()Landroid/widget/TextView;");
        return textViewSafedk_dk_getDisclaimerTextView_be3afe313950a83df19eafa5b9febf1c;
    }

    @Override // com.my.target.dm
    @NonNull
    public final TextView getDomainTextView() {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/dk;->getDomainTextView()Landroid/widget/TextView;");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            return new TextView(SafeDK.getInstance().getApplicationContext());
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.my.target", "Lcom/my/target/dk;->getDomainTextView()Landroid/widget/TextView;");
        TextView textViewSafedk_dk_getDomainTextView_3c90a4e072228a6460cab7cafe11baca = safedk_dk_getDomainTextView_3c90a4e072228a6460cab7cafe11baca();
        startTimeStats.stopMeasure("Lcom/my/target/dk;->getDomainTextView()Landroid/widget/TextView;");
        return textViewSafedk_dk_getDomainTextView_3c90a4e072228a6460cab7cafe11baca;
    }

    @Override // com.my.target.dm
    @NonNull
    public final bx getIconImage() {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/dk;->getIconImage()Lcom/my/target/bx;");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            return (bx) DexBridge.generateEmptyObject("Lcom/my/target/bx;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.my.target", "Lcom/my/target/dk;->getIconImage()Lcom/my/target/bx;");
        bx bxVarSafedk_dk_getIconImage_5570ac1ee677ee31c3606c9ac2e5e7bf = safedk_dk_getIconImage_5570ac1ee677ee31c3606c9ac2e5e7bf();
        startTimeStats.stopMeasure("Lcom/my/target/dk;->getIconImage()Lcom/my/target/bx;");
        return bxVarSafedk_dk_getIconImage_5570ac1ee677ee31c3606c9ac2e5e7bf;
    }

    @Override // com.my.target.dm
    @Nullable
    public final bx getMainImage() {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/dk;->getMainImage()Lcom/my/target/bx;");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            return (bx) DexBridge.generateEmptyObject("Lcom/my/target/bx;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.my.target", "Lcom/my/target/dk;->getMainImage()Lcom/my/target/bx;");
        bx bxVarSafedk_dk_getMainImage_9bdd5ad2a40fb6a6abdfe7cec18a7615 = safedk_dk_getMainImage_9bdd5ad2a40fb6a6abdfe7cec18a7615();
        startTimeStats.stopMeasure("Lcom/my/target/dk;->getMainImage()Lcom/my/target/bx;");
        return bxVarSafedk_dk_getMainImage_9bdd5ad2a40fb6a6abdfe7cec18a7615;
    }

    @Override // com.my.target.dm
    @NonNull
    public final TextView getRatingTextView() {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/dk;->getRatingTextView()Landroid/widget/TextView;");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            return new TextView(SafeDK.getInstance().getApplicationContext());
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.my.target", "Lcom/my/target/dk;->getRatingTextView()Landroid/widget/TextView;");
        TextView textViewSafedk_dk_getRatingTextView_fae4bca9f18f6c169514f2dec4942a30 = safedk_dk_getRatingTextView_fae4bca9f18f6c169514f2dec4942a30();
        startTimeStats.stopMeasure("Lcom/my/target/dk;->getRatingTextView()Landroid/widget/TextView;");
        return textViewSafedk_dk_getRatingTextView_fae4bca9f18f6c169514f2dec4942a30;
    }

    @Override // com.my.target.dm
    @NonNull
    public final ca getStarsRatingView() {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/dk;->getStarsRatingView()Lcom/my/target/ca;");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            return (ca) DexBridge.generateEmptyObject("Lcom/my/target/ca;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.my.target", "Lcom/my/target/dk;->getStarsRatingView()Lcom/my/target/ca;");
        ca caVarSafedk_dk_getStarsRatingView_f923450fda5e1ba6c146a00d12cd04fd = safedk_dk_getStarsRatingView_f923450fda5e1ba6c146a00d12cd04fd();
        startTimeStats.stopMeasure("Lcom/my/target/dk;->getStarsRatingView()Lcom/my/target/ca;");
        return caVarSafedk_dk_getStarsRatingView_f923450fda5e1ba6c146a00d12cd04fd;
    }

    @Override // com.my.target.dm
    @NonNull
    public final TextView getTitleTextView() {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/dk;->getTitleTextView()Landroid/widget/TextView;");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            return new TextView(SafeDK.getInstance().getApplicationContext());
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.my.target", "Lcom/my/target/dk;->getTitleTextView()Landroid/widget/TextView;");
        TextView textViewSafedk_dk_getTitleTextView_70d0fa4f512f752453898ab2e961df46 = safedk_dk_getTitleTextView_70d0fa4f512f752453898ab2e961df46();
        startTimeStats.stopMeasure("Lcom/my/target/dk;->getTitleTextView()Landroid/widget/TextView;");
        return textViewSafedk_dk_getTitleTextView_70d0fa4f512f752453898ab2e961df46;
    }

    @Override // android.widget.RelativeLayout, android.view.View
    protected final void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/dk;->onMeasure(II)V");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
            setMeasuredDimension(0, 0);
        } else {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/dk;->onMeasure(II)V");
            safedk_dk_onMeasure_a6b4e10ea3f2e3681e6e464052f8c2e4(widthMeasureSpec, heightMeasureSpec);
            startTimeStats.stopMeasure("Lcom/my/target/dk;->onMeasure(II)V");
        }
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View v, MotionEvent event) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/dk;->onTouch(Landroid/view/View;Landroid/view/MotionEvent;)Z");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.my.target", "Lcom/my/target/dk;->onTouch(Landroid/view/View;Landroid/view/MotionEvent;)Z");
        boolean zSafedk_dk_onTouch_be2d34ad2e9d8d22fc9453fb06ec3155 = safedk_dk_onTouch_be2d34ad2e9d8d22fc9453fb06ec3155(v, event);
        startTimeStats.stopMeasure("Lcom/my/target/dk;->onTouch(Landroid/view/View;Landroid/view/MotionEvent;)Z");
        return zSafedk_dk_onTouch_be2d34ad2e9d8d22fc9453fb06ec3155;
    }

    public final void setAfterLastSlideListener(@Nullable a afterLastSlideListener) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/dk;->setAfterLastSlideListener(Lcom/my/target/dk$a;)V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/dk;->setAfterLastSlideListener(Lcom/my/target/dk$a;)V");
            safedk_dk_setAfterLastSlideListener_20f22e425a3a6ee91ecc8f1ae0751f1f(afterLastSlideListener);
            startTimeStats.stopMeasure("Lcom/my/target/dk;->setAfterLastSlideListener(Lcom/my/target/dk$a;)V");
        }
    }

    @Override // com.my.target.dm
    public final void start() {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/dk;->start()V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/dk;->start()V");
            safedk_dk_start_530f7d32b20fa227c7d9b2b103781118();
            startTimeStats.stopMeasure("Lcom/my/target/dk;->start()V");
        }
    }

    @Override // com.my.target.dm
    public final void stop() {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/dk;->stop()V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/dk;->stop()V");
            safedk_dk_stop_46f15a1ab00ab8c0b33105720c4161ae();
            startTimeStats.stopMeasure("Lcom/my/target/dk;->stop()V");
        }
    }

    static a safedk_dk_a_b30c24e1023d545b8ff06de8767856ee(dk p0) {
        return p0.bh;
    }

    static ViewFlipper safedk_dk_b_c4800ade9ac6e82146c900805725da85(dk p0) {
        return p0.aS;
    }

    static b safedk_dk_c_f6bae6f30ffeb4ea2f304a90529ad54d(dk p0) {
        return p0.aW;
    }

    static void safedk_dk_clinit_4c9cab16573c3f0a118dd04c3cb20b3d() {
        aC = cm.bE();
        aD = cm.bE();
        aE = cm.bE();
        aF = cm.bE();
        aG = cm.bE();
        aH = 4000L;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    private dk(String p1, Context p2, StartTimeStats p3) {
        this(p1, p2, (byte) 0);
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/dk;-><init>(Ljava/lang/String;Landroid/content/Context;)V");
        if (DexBridge.startMeasureIfSDKEnabled("com.my.target|Lcom/my/target/dk;-><init>(Ljava/lang/String;Landroid/content/Context;)V")) {
            this(p1, p2, (byte) 0);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private dk(String p1, Context p2, byte p3, StartTimeStats p4) {
        super(p2, null);
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/dk;-><init>(Ljava/lang/String;Landroid/content/Context;B)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.my.target|Lcom/my/target/dk;-><init>(Ljava/lang/String;Landroid/content/Context;B)V")) {
            return;
        }
        byte b2 = 0;
        super(p2, null);
        this.aX = new HashMap<>();
        this.P = cm.x(p2);
        this.aP = new bx(p2);
        this.aT = new FrameLayout(p2);
        this.aS = new ViewFlipper(p2);
        this.aM = new LinearLayout(p2);
        this.aN = new Button(p2);
        this.aJ = new TextView(p2);
        this.aI = new bu(p2);
        this.aO = new ca(p2);
        this.aK = new TextView(p2);
        this.aL = new TextView(p2);
        this.aQ = new RelativeLayout(p2);
        this.aR = new RelativeLayout(p2);
        this.aU = new TextView(p2);
        this.aV = new TextView(p2);
        cm.a(this, "ad_view");
        cm.a(this.aP, "icon_image");
        cm.a(this.aT, "icon_layout");
        cm.a(this.aN, "cta_button");
        cm.a(this.aJ, "title_text");
        cm.a(this.aI, "age_border");
        cm.a(this.aO, "rating_view");
        cm.a(this.aK, "votes_text");
        cm.a(this.aL, "domain_text");
        cm.a(this.aU, "description_text");
        cm.a(this.aV, "disclaimer_text");
        if (com.my.target.b.a.h.equals(p1)) {
            this.aY = 20;
            this.bb = 24;
            this.ba = 32;
            this.bc = 16;
            this.bd = 24;
            this.be = 24;
            this.bf = this.P.n(180);
            this.bg = this.P.n(270);
        } else {
            this.aY = 15;
            this.bb = 16;
            this.ba = 20;
            this.bc = 10;
            this.bd = 12;
            this.be = 16;
            this.bf = this.P.n(50);
            this.bg = this.P.n(100);
        }
        this.aZ = 1.2f;
        this.aP.setId(aD);
        this.aN.setId(aF);
        this.aN.setPadding(this.P.n(8), this.P.n(8), this.P.n(8), this.P.n(8));
        this.aN.setMinimumWidth(this.bf);
        this.aN.setTextSize(2, this.ba);
        this.aN.setMaxWidth(this.bg);
        this.aN.setLines(1);
        this.aN.setEllipsize(TextUtils.TruncateAt.END);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -1);
        layoutParams.addRule(11, -1);
        this.aN.setLayoutParams(layoutParams);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams2.addRule(0, aF);
        layoutParams2.addRule(1, aD);
        this.aS.setLayoutParams(layoutParams2);
        this.aS.setInAnimation(Cdo.b(com.my.target.core.presenters.a.B()));
        this.aS.setOutAnimation(Cdo.c(com.my.target.core.presenters.a.B()));
        this.aM.setOrientation(1);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-1, 0);
        layoutParams3.weight = 1.0f;
        this.aQ.setLayoutParams(layoutParams3);
        this.aQ.setGravity(16);
        this.aJ.setId(aE);
        this.aJ.setMaxLines(1);
        this.aJ.setHorizontallyScrolling(true);
        this.aJ.setSingleLine(true);
        this.aJ.setMaxEms(25);
        this.aJ.setTextSize(2, this.bb);
        this.aJ.setEllipsize(TextUtils.TruncateAt.END);
        RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams4.rightMargin = this.P.n(4);
        layoutParams4.leftMargin = this.P.n(4);
        layoutParams4.topMargin = this.P.n(2);
        layoutParams4.addRule(15);
        this.aJ.setLayoutParams(layoutParams4);
        this.aI.setId(aC);
        this.aI.c(1, -7829368);
        this.aI.setGravity(17);
        this.aI.setTextSize(2, this.bc);
        this.aI.setPadding(this.P.n(2), this.P.n(4), 0, 0);
        this.aI.setLines(1);
        RelativeLayout.LayoutParams layoutParams5 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams5.addRule(15);
        layoutParams5.topMargin = this.P.n(2);
        layoutParams5.addRule(1, aE);
        this.aI.setLayoutParams(layoutParams5);
        LinearLayout.LayoutParams layoutParams6 = new LinearLayout.LayoutParams(-1, 0);
        layoutParams6.weight = 1.0f;
        this.aR.setLayoutParams(layoutParams6);
        this.aO.setId(aG);
        this.aO.setStarSize(this.P.n(this.bd));
        RelativeLayout.LayoutParams layoutParams7 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams7.leftMargin = this.P.n(4);
        layoutParams7.rightMargin = this.P.n(4);
        layoutParams7.topMargin = this.P.n(4);
        layoutParams7.bottomMargin = this.P.n(2);
        layoutParams7.addRule(15);
        this.aO.setLayoutParams(layoutParams7);
        RelativeLayout.LayoutParams layoutParams8 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams8.addRule(1, aG);
        layoutParams8.addRule(15);
        this.aK.setTextSize(2, this.be);
        this.aK.setLayoutParams(layoutParams8);
        RelativeLayout.LayoutParams layoutParams9 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams9.leftMargin = this.P.n(4);
        this.aL.setTextSize(2, this.be);
        this.aL.setLayoutParams(layoutParams9);
        new RelativeLayout.LayoutParams(-2, -2).addRule(15);
        this.aN.setTransformationMethod(null);
        bx bxVar = this.aP;
        if (bxVar != null) {
            addView(bxVar);
        }
        FrameLayout frameLayout = this.aT;
        if (frameLayout != null) {
            addView(frameLayout);
        }
        Button button = this.aN;
        if (button != null) {
            addView(button);
        }
        RelativeLayout relativeLayout = this.aR;
        ca caVar = this.aO;
        if (caVar != null) {
            relativeLayout.addView(caVar);
        }
        RelativeLayout relativeLayout2 = this.aR;
        TextView textView = this.aK;
        if (textView != null) {
            relativeLayout2.addView(textView);
        }
        RelativeLayout relativeLayout3 = this.aR;
        TextView textView2 = this.aL;
        if (textView2 != null) {
            relativeLayout3.addView(textView2);
        }
        RelativeLayout relativeLayout4 = this.aQ;
        TextView textView3 = this.aJ;
        if (textView3 != null) {
            relativeLayout4.addView(textView3);
        }
        RelativeLayout relativeLayout5 = this.aQ;
        bu buVar = this.aI;
        if (buVar != null) {
            relativeLayout5.addView(buVar);
        }
        LinearLayout linearLayout = this.aM;
        RelativeLayout relativeLayout6 = this.aQ;
        if (relativeLayout6 != null) {
            linearLayout.addView(relativeLayout6);
        }
        LinearLayout linearLayout2 = this.aM;
        RelativeLayout relativeLayout7 = this.aR;
        if (relativeLayout7 != null) {
            linearLayout2.addView(relativeLayout7);
        }
        ViewFlipper viewFlipper = this.aS;
        LinearLayout linearLayout3 = this.aM;
        if (linearLayout3 != null) {
            viewFlipper.addView(linearLayout3);
        }
        ViewFlipper viewFlipper2 = this.aS;
        if (viewFlipper2 != null) {
            addView(viewFlipper2);
        }
        this.aW = new b(this, b2);
    }

    public void safedk_dk_setAfterLastSlideListener_20f22e425a3a6ee91ecc8f1ae0751f1f(a p0) {
        this.bh = p0;
    }

    @NonNull
    public ca safedk_dk_getStarsRatingView_f923450fda5e1ba6c146a00d12cd04fd() {
        return this.aO;
    }

    public void safedk_dk_b_fb481f0ba00b5739333729773e8192d5(ah p0) {
        String type = p0.getType();
        if (ah.a.cG.equals(type)) {
            this.bk = true;
            cm.a(this, this.backgroundColor, this.bi);
            cm.a(this.aS, this.backgroundColor, this.bi);
            cm.a(this.aT, 0, cm.m(this.bi));
            this.aN.setVisibility(0);
            this.aS.setVisibility(0);
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -1);
            this.aP.setPadding(this.P.n(2), this.P.n(2), this.P.n(2), this.P.n(2));
            this.aP.setLayoutParams(layoutParams);
            this.aP.setMaxWidth(this.bg);
            this.aT.setLayoutParams(layoutParams);
            layoutParams.addRule(9, -1);
            layoutParams.addRule(15, -1);
            this.aP.setLayoutParams(layoutParams);
        } else if (ah.a.cH.equals(type)) {
            this.bk = false;
            cm.a(this, 0, cm.m(this.bi));
            this.aN.setVisibility(8);
            this.aS.setVisibility(8);
            RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-1, -1);
            layoutParams2.addRule(14);
            this.aP.setPadding(0, 0, 0, 0);
            this.aP.setLayoutParams(layoutParams2);
            this.aP.setMaxWidth(0);
            this.aT.setLayoutParams(layoutParams2);
        }
        if ("store".equalsIgnoreCase(p0.getNavigationType())) {
            if (p0.getRating() > 0.0f) {
                this.aO.setVisibility(0);
                if (p0.getVotes() > 0) {
                    this.aK.setVisibility(0);
                } else {
                    this.aK.setVisibility(8);
                }
            } else {
                this.aO.setVisibility(8);
                this.aK.setVisibility(8);
            }
            this.aL.setVisibility(8);
            return;
        }
        this.aL.setVisibility(0);
        this.aO.setVisibility(8);
        this.aK.setVisibility(8);
    }

    @NonNull
    public TextView safedk_dk_getDomainTextView_3c90a4e072228a6460cab7cafe11baca() {
        return this.aL;
    }

    @Nullable
    public bx safedk_dk_getBannerImage_057c3aae569a62220b75553c1f9f1391() {
        return this.aP;
    }

    @Nullable
    public bx safedk_dk_getMainImage_9bdd5ad2a40fb6a6abdfe7cec18a7615() {
        return null;
    }

    @NonNull
    public bx safedk_dk_getIconImage_5570ac1ee677ee31c3606c9ac2e5e7bf() {
        return this.aP;
    }

    @NonNull
    public bu safedk_dk_getAgeRestrictionsView_0b0800d0e6bf38deff803652bf92e27d() {
        return this.aI;
    }

    @NonNull
    public Button safedk_dk_getCtaButton_807a24da93f3afdd9531a05ae394f1f9() {
        return this.aN;
    }

    @NonNull
    public TextView safedk_dk_getTitleTextView_70d0fa4f512f752453898ab2e961df46() {
        return this.aJ;
    }

    @NonNull
    public TextView safedk_dk_getDescriptionTextView_15fce77d4f6b60f9aacbe3a53791b4bf() {
        return this.aU;
    }

    @NonNull
    public TextView safedk_dk_getDisclaimerTextView_be3afe313950a83df19eafa5b9febf1c() {
        return this.aV;
    }

    @NonNull
    public TextView safedk_dk_getRatingTextView_fae4bca9f18f6c169514f2dec4942a30() {
        return this.aK;
    }

    @NonNull
    public View safedk_dk_O_9e7c324bf28738d963a167b3eb0ef578() {
        return this;
    }

    public void safedk_dk_b_8035fecc211374f8f9faab4628bf3de4(int p0, int p1) {
        this.backgroundColor = p0;
        this.bi = p1;
        this.aP.setBackgroundColor(this.backgroundColor);
        setBackgroundColor(this.backgroundColor);
    }

    public boolean safedk_dk_H_233cb708c298d2cec5443803d1d9a500() {
        return this.aS.getChildCount() > 1;
    }

    public void safedk_dk_P_182ccb9d88eebbf8b4a3065aac41f529() {
        if (this.aS.getChildCount() > 0) {
            this.aS.setDisplayedChild(0);
        }
    }

    @SuppressLint({"ClickableViewAccessibility"})
    public void safedk_dk_a_9b3721667656b5d2e4cbe345d5f6deab(af p0, boolean p1, View.OnClickListener p2) {
        g.a("Apply click area " + p0.O() + " to view");
        boolean z = p1 || p0.cE;
        this.a_ = p2;
        setOnTouchListener(this);
        this.aJ.setOnTouchListener(this);
        this.aP.setOnTouchListener(this);
        this.aO.setOnTouchListener(this);
        this.aK.setOnTouchListener(this);
        this.aL.setOnTouchListener(this);
        this.aI.setOnTouchListener(this);
        this.aU.setOnTouchListener(this);
        this.aX.put(this.aJ, Boolean.valueOf(p0.cs || z));
        this.aX.put(this.aP, Boolean.valueOf(p0.cu || z));
        this.aX.put(this.aO, Boolean.valueOf(p0.cw || z));
        this.aX.put(this.aK, Boolean.valueOf(p0.cx || z));
        this.aX.put(this.aI, Boolean.valueOf(p0.cz || z));
        this.aX.put(this.aL, Boolean.valueOf(p0.cB || z));
        this.aX.put(this, Boolean.valueOf(p0.cD || z));
        this.bl = p0.cD || z;
        this.bm = p0.ct || z;
        if (p0.cy || z) {
            this.aN.setOnClickListener(p2);
            this.aN.setEnabled(true);
        } else {
            this.aN.setOnClickListener(null);
            this.aN.setEnabled(false);
        }
    }

    public boolean safedk_dk_onTouch_be2d34ad2e9d8d22fc9453fb06ec3155(View p0, MotionEvent p1) {
        switch (p1.getAction()) {
            case 0:
                if (!this.aX.containsKey(p0)) {
                    return false;
                }
                if (!this.aX.get(p0).booleanValue()) {
                    return true;
                }
                setBackgroundColor(this.bi);
                getIconImage().setBackgroundColor(this.backgroundColor);
                break;
                break;
            case 1:
                setBackgroundColor(this.backgroundColor);
                getIconImage().setBackgroundColor(this.backgroundColor);
                if (!this.aX.containsKey(p0)) {
                    return false;
                }
                if (!this.aX.get(p0).booleanValue()) {
                    return true;
                }
                performClick();
                if (this.a_ != null) {
                    this.a_.onClick(p0);
                }
                break;
                break;
            case 3:
                setBackgroundColor(this.backgroundColor);
                getIconImage().setBackgroundColor(this.backgroundColor);
                break;
        }
        return true;
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    protected void safedk_dk_onMeasure_a6b4e10ea3f2e3681e6e464052f8c2e4(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        int measuredWidth = this.aP.getMeasuredWidth();
        int measuredWidth2 = this.aN.getMeasuredWidth();
        if (this.bk && size != 0 && this.bj != size && measuredWidth > 0 && measuredWidth2 > 0) {
            if (this.bj != 0) {
                if (this.aS.getChildCount() > 1) {
                    this.aS.setDisplayedChild(0);
                }
                while (this.aS.getChildCount() > 1) {
                    this.aS.removeViewAt(this.aS.getChildCount() - 1);
                }
            }
            this.bj = size;
            int paddingRight = (((size - this.aS.getPaddingRight()) - this.aS.getPaddingLeft()) - measuredWidth) - measuredWidth2;
            CharSequence text = this.aI.getText();
            if (!TextUtils.isEmpty(text)) {
                this.aJ.setMaxWidth((paddingRight - (text.length() * this.P.n(10))) - this.P.n(10));
            }
            LinearLayout linearLayout = null;
            CharSequence text2 = this.aU.getText();
            if (!TextUtils.isEmpty(text2)) {
                Paint paint = new Paint();
                paint.setTextSize(this.P.o(this.aY));
                paint.setTypeface(this.aU.getTypeface());
                for (String str : dl.a(text2.toString(), paddingRight, paint)) {
                    if (linearLayout == null || linearLayout.getChildCount() > 1) {
                        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, size2);
                        linearLayout = new LinearLayout(getContext());
                        linearLayout.setGravity(16);
                        linearLayout.setOrientation(1);
                        linearLayout.setLayoutParams(layoutParams);
                        linearLayout.setBackgroundColor(0);
                        ViewFlipper viewFlipper = this.aS;
                        if (linearLayout != null) {
                            viewFlipper.addView(linearLayout);
                        }
                    }
                    TextView textView = new TextView(getContext());
                    this.aX.put(textView, Boolean.valueOf(this.bm));
                    textView.setOnTouchListener(this);
                    this.aX.put(linearLayout, Boolean.valueOf(this.bl));
                    linearLayout.setOnTouchListener(this);
                    textView.setGravity(16);
                    textView.setTextSize(2, this.aY);
                    textView.setLineSpacing(0.0f, this.aZ);
                    textView.setLines(1);
                    textView.setTextColor(this.aU.getCurrentTextColor());
                    textView.setTypeface(this.aU.getTypeface());
                    textView.setText(str);
                    if (textView != null) {
                        linearLayout.addView(textView);
                    }
                }
            }
            CharSequence text3 = this.aV.getText();
            if (!TextUtils.isEmpty(text3)) {
                Paint paint2 = new Paint();
                paint2.setTextSize(this.P.o(this.aY));
                paint2.setTypeface(this.aV.getTypeface());
                for (String str2 : dl.a(text3.toString(), paddingRight, paint2)) {
                    if (linearLayout == null || linearLayout.getChildCount() > 1) {
                        ViewGroup.LayoutParams layoutParams2 = new ViewGroup.LayoutParams(-1, size2);
                        linearLayout = new LinearLayout(getContext());
                        linearLayout.setGravity(16);
                        linearLayout.setOrientation(1);
                        linearLayout.setLayoutParams(layoutParams2);
                        ViewFlipper viewFlipper2 = this.aS;
                        if (linearLayout != null) {
                            viewFlipper2.addView(linearLayout);
                        }
                    }
                    TextView textView2 = new TextView(getContext());
                    textView2.setGravity(16);
                    textView2.setLineSpacing(0.0f, this.aZ);
                    textView2.setTextSize(2, this.aY);
                    textView2.setLines(1);
                    textView2.setTextColor(this.aV.getCurrentTextColor());
                    textView2.setTypeface(this.aV.getTypeface());
                    textView2.setText(str2);
                    if (textView2 != null) {
                        linearLayout.addView(textView2);
                    }
                }
            }
        }
        super.onMeasure(i, i2);
    }

    /* JADX INFO: compiled from: StandardNativeSlimView.java */
    private class b implements Runnable {
        private b() {
        }

        /* synthetic */ b(dk dkVar, byte b) {
            this();
        }

        @Override // java.lang.Runnable
        public final void run() {
            boolean zI = false;
            if (dk.a(dk.this) != null && dk.b(dk.this).getDisplayedChild() == dk.b(dk.this).getChildCount() - 1) {
                zI = dk.a(dk.this).I();
            }
            if (!zI && dk.b(dk.this).getChildCount() > 1) {
                dk.b(dk.this).showNext();
                dk.this.postDelayed(dk.c(dk.this), dk.aH);
            }
        }
    }

    public void safedk_dk_start_530f7d32b20fa227c7d9b2b103781118() {
        removeCallbacks(this.aW);
        postDelayed(this.aW, aH);
    }

    public void safedk_dk_stop_46f15a1ab00ab8c0b33105720c4161ae() {
        this.aS.stopFlipping();
        removeCallbacks(this.aW);
    }
}
