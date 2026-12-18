package com.my.target;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Build;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.safedk.android.SafeDK;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.util.HashMap;

/* JADX INFO: compiled from: StandardNativeWideView.java */
/* JADX INFO: loaded from: classes4.dex */
@SuppressLint({"ViewConstructor"})
public final class dn extends RelativeLayout implements View.OnTouchListener, dm {
    private static final int aD = 0;
    private static final int aE = 0;
    private static final int bo = 0;
    private static final int bp = 0;

    @NonNull
    private final cm P;

    @NonNull
    private final TextView aJ;

    @NonNull
    private final TextView aL;

    @NonNull
    private final Button aN;

    @NonNull
    private final bx aP;

    @NonNull
    private final FrameLayout aT;

    @NonNull
    private final HashMap<View, Boolean> aX;

    @Nullable
    private View.OnClickListener a_;
    private int backgroundColor;
    private int bi;

    @NonNull
    private final RelativeLayout bq;

    @NonNull
    private final bx br;

    @NonNull
    private final LinearLayout bs;

    @NonNull
    private final TextView bt;

    @NonNull
    private final ca bu;

    @NonNull
    private final bx bv;

    @NonNull
    private final FrameLayout bw;

    @NonNull
    private final bu bx;
    private final int height;
    private final int width;

    static {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/dn;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/dn;-><clinit>()V");
            safedk_dn_clinit_4b845034f67f46b85a1491965c04e57b();
            startTimeStats.stopMeasure("Lcom/my/target/dn;-><clinit>()V");
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public dn(@NonNull Context context) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/dn;-><init>(Landroid/content/Context;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, startTimeStats);
        startTimeStats.stopMeasure("Lcom/my/target/dn;-><init>(Landroid/content/Context;)V");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    private dn(@NonNull Context context, byte b) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/dn;-><init>(Landroid/content/Context;B)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, b, startTimeStats);
        startTimeStats.stopMeasure("Lcom/my/target/dn;-><init>(Landroid/content/Context;B)V");
    }

    @Override // com.my.target.dm
    public final boolean H() {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/dn;->H()Z");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.my.target", "Lcom/my/target/dn;->H()Z");
        boolean zSafedk_dn_H_ac5fd800b50798f5770c7415328c5b1e = safedk_dn_H_ac5fd800b50798f5770c7415328c5b1e();
        startTimeStats.stopMeasure("Lcom/my/target/dn;->H()Z");
        return zSafedk_dn_H_ac5fd800b50798f5770c7415328c5b1e;
    }

    @Override // com.my.target.dm
    @NonNull
    public final View O() {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/dn;->O()Landroid/view/View;");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            return new View(SafeDK.getInstance().getApplicationContext());
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.my.target", "Lcom/my/target/dn;->O()Landroid/view/View;");
        View viewSafedk_dn_O_d977ba9b4f7f767cd0e08ef3100ed122 = safedk_dn_O_d977ba9b4f7f767cd0e08ef3100ed122();
        startTimeStats.stopMeasure("Lcom/my/target/dn;->O()Landroid/view/View;");
        return viewSafedk_dn_O_d977ba9b4f7f767cd0e08ef3100ed122;
    }

    @Override // com.my.target.dm
    public final void P() {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/dn;->P()V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/dn;->P()V");
            safedk_dn_P_be121406e8b436378dc2b9f76944ea26();
            startTimeStats.stopMeasure("Lcom/my/target/dn;->P()V");
        }
    }

    @Override // com.my.target.dm
    @SuppressLint({"ClickableViewAccessibility"})
    public final void a(@NonNull af afVar, boolean z, @NonNull View.OnClickListener onClickListener) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/dn;->a(Lcom/my/target/af;ZLandroid/view/View$OnClickListener;)V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/dn;->a(Lcom/my/target/af;ZLandroid/view/View$OnClickListener;)V");
            safedk_dn_a_0683aa31fc9e710b2df5922776cb9f16(afVar, z, onClickListener);
            startTimeStats.stopMeasure("Lcom/my/target/dn;->a(Lcom/my/target/af;ZLandroid/view/View$OnClickListener;)V");
        }
    }

    @Override // com.my.target.dm
    public final void b(int i, int i2) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/dn;->b(II)V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/dn;->b(II)V");
            safedk_dn_b_5c519351ee4394ac7670023d7ee08aff(i, i2);
            startTimeStats.stopMeasure("Lcom/my/target/dn;->b(II)V");
        }
    }

    @Override // com.my.target.dm
    public final void b(@NonNull ah ahVar) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/dn;->b(Lcom/my/target/ah;)V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/dn;->b(Lcom/my/target/ah;)V");
            safedk_dn_b_7f648a4f85ab8be64b4021251b74ba0d(ahVar);
            startTimeStats.stopMeasure("Lcom/my/target/dn;->b(Lcom/my/target/ah;)V");
        }
    }

    @Override // com.my.target.dm
    @NonNull
    public final bu getAgeRestrictionsView() {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/dn;->getAgeRestrictionsView()Lcom/my/target/bu;");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            return (bu) DexBridge.generateEmptyObject("Lcom/my/target/bu;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.my.target", "Lcom/my/target/dn;->getAgeRestrictionsView()Lcom/my/target/bu;");
        bu buVarSafedk_dn_getAgeRestrictionsView_0db31520bda194cd17b875d4edad5ae9 = safedk_dn_getAgeRestrictionsView_0db31520bda194cd17b875d4edad5ae9();
        startTimeStats.stopMeasure("Lcom/my/target/dn;->getAgeRestrictionsView()Lcom/my/target/bu;");
        return buVarSafedk_dn_getAgeRestrictionsView_0db31520bda194cd17b875d4edad5ae9;
    }

    @Override // com.my.target.dm
    @NonNull
    public final bx getBannerImage() {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/dn;->getBannerImage()Lcom/my/target/bx;");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            return (bx) DexBridge.generateEmptyObject("Lcom/my/target/bx;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.my.target", "Lcom/my/target/dn;->getBannerImage()Lcom/my/target/bx;");
        bx bxVarSafedk_dn_getBannerImage_485ad594e6310723d6ee1bb0c0fc06a0 = safedk_dn_getBannerImage_485ad594e6310723d6ee1bb0c0fc06a0();
        startTimeStats.stopMeasure("Lcom/my/target/dn;->getBannerImage()Lcom/my/target/bx;");
        return bxVarSafedk_dn_getBannerImage_485ad594e6310723d6ee1bb0c0fc06a0;
    }

    @Override // com.my.target.dm
    @NonNull
    public final Button getCtaButton() {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/dn;->getCtaButton()Landroid/widget/Button;");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            return new Button(SafeDK.getInstance().getApplicationContext());
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.my.target", "Lcom/my/target/dn;->getCtaButton()Landroid/widget/Button;");
        Button buttonSafedk_dn_getCtaButton_8045b0be9639e10dd03f0dcd6b12daa3 = safedk_dn_getCtaButton_8045b0be9639e10dd03f0dcd6b12daa3();
        startTimeStats.stopMeasure("Lcom/my/target/dn;->getCtaButton()Landroid/widget/Button;");
        return buttonSafedk_dn_getCtaButton_8045b0be9639e10dd03f0dcd6b12daa3;
    }

    @Override // com.my.target.dm
    @Nullable
    public final TextView getDescriptionTextView() {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/dn;->getDescriptionTextView()Landroid/widget/TextView;");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            return new TextView(SafeDK.getInstance().getApplicationContext());
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.my.target", "Lcom/my/target/dn;->getDescriptionTextView()Landroid/widget/TextView;");
        TextView textViewSafedk_dn_getDescriptionTextView_7f931e238f9ede87c21b6275dcb50a79 = safedk_dn_getDescriptionTextView_7f931e238f9ede87c21b6275dcb50a79();
        startTimeStats.stopMeasure("Lcom/my/target/dn;->getDescriptionTextView()Landroid/widget/TextView;");
        return textViewSafedk_dn_getDescriptionTextView_7f931e238f9ede87c21b6275dcb50a79;
    }

    @Override // com.my.target.dm
    @Nullable
    public final TextView getDisclaimerTextView() {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/dn;->getDisclaimerTextView()Landroid/widget/TextView;");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            return new TextView(SafeDK.getInstance().getApplicationContext());
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.my.target", "Lcom/my/target/dn;->getDisclaimerTextView()Landroid/widget/TextView;");
        TextView textViewSafedk_dn_getDisclaimerTextView_b67642dff35e3daecf4c6782bd2dfecc = safedk_dn_getDisclaimerTextView_b67642dff35e3daecf4c6782bd2dfecc();
        startTimeStats.stopMeasure("Lcom/my/target/dn;->getDisclaimerTextView()Landroid/widget/TextView;");
        return textViewSafedk_dn_getDisclaimerTextView_b67642dff35e3daecf4c6782bd2dfecc;
    }

    @Override // com.my.target.dm
    @NonNull
    public final TextView getDomainTextView() {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/dn;->getDomainTextView()Landroid/widget/TextView;");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            return new TextView(SafeDK.getInstance().getApplicationContext());
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.my.target", "Lcom/my/target/dn;->getDomainTextView()Landroid/widget/TextView;");
        TextView textViewSafedk_dn_getDomainTextView_3ee14e20a1d223e139d43a8a1011ccbf = safedk_dn_getDomainTextView_3ee14e20a1d223e139d43a8a1011ccbf();
        startTimeStats.stopMeasure("Lcom/my/target/dn;->getDomainTextView()Landroid/widget/TextView;");
        return textViewSafedk_dn_getDomainTextView_3ee14e20a1d223e139d43a8a1011ccbf;
    }

    @Override // com.my.target.dm
    @NonNull
    public final bx getIconImage() {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/dn;->getIconImage()Lcom/my/target/bx;");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            return (bx) DexBridge.generateEmptyObject("Lcom/my/target/bx;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.my.target", "Lcom/my/target/dn;->getIconImage()Lcom/my/target/bx;");
        bx bxVarSafedk_dn_getIconImage_383803a81db8684d10290f7bd4926927 = safedk_dn_getIconImage_383803a81db8684d10290f7bd4926927();
        startTimeStats.stopMeasure("Lcom/my/target/dn;->getIconImage()Lcom/my/target/bx;");
        return bxVarSafedk_dn_getIconImage_383803a81db8684d10290f7bd4926927;
    }

    @Override // com.my.target.dm
    @NonNull
    public final bx getMainImage() {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/dn;->getMainImage()Lcom/my/target/bx;");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            return (bx) DexBridge.generateEmptyObject("Lcom/my/target/bx;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.my.target", "Lcom/my/target/dn;->getMainImage()Lcom/my/target/bx;");
        bx bxVarSafedk_dn_getMainImage_1e7990d616be912e831a62a665243dab = safedk_dn_getMainImage_1e7990d616be912e831a62a665243dab();
        startTimeStats.stopMeasure("Lcom/my/target/dn;->getMainImage()Lcom/my/target/bx;");
        return bxVarSafedk_dn_getMainImage_1e7990d616be912e831a62a665243dab;
    }

    @Override // com.my.target.dm
    @NonNull
    public final TextView getRatingTextView() {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/dn;->getRatingTextView()Landroid/widget/TextView;");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            return new TextView(SafeDK.getInstance().getApplicationContext());
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.my.target", "Lcom/my/target/dn;->getRatingTextView()Landroid/widget/TextView;");
        TextView textViewSafedk_dn_getRatingTextView_7a650602a25dfa42269239a4f33bdf90 = safedk_dn_getRatingTextView_7a650602a25dfa42269239a4f33bdf90();
        startTimeStats.stopMeasure("Lcom/my/target/dn;->getRatingTextView()Landroid/widget/TextView;");
        return textViewSafedk_dn_getRatingTextView_7a650602a25dfa42269239a4f33bdf90;
    }

    @Override // com.my.target.dm
    @NonNull
    public final ca getStarsRatingView() {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/dn;->getStarsRatingView()Lcom/my/target/ca;");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            return (ca) DexBridge.generateEmptyObject("Lcom/my/target/ca;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.my.target", "Lcom/my/target/dn;->getStarsRatingView()Lcom/my/target/ca;");
        ca caVarSafedk_dn_getStarsRatingView_af1f063bb74ae5102b71da08338aa782 = safedk_dn_getStarsRatingView_af1f063bb74ae5102b71da08338aa782();
        startTimeStats.stopMeasure("Lcom/my/target/dn;->getStarsRatingView()Lcom/my/target/ca;");
        return caVarSafedk_dn_getStarsRatingView_af1f063bb74ae5102b71da08338aa782;
    }

    @Override // com.my.target.dm
    @NonNull
    public final TextView getTitleTextView() {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/dn;->getTitleTextView()Landroid/widget/TextView;");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            return new TextView(SafeDK.getInstance().getApplicationContext());
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.my.target", "Lcom/my/target/dn;->getTitleTextView()Landroid/widget/TextView;");
        TextView textViewSafedk_dn_getTitleTextView_7e3463eb5d8409b1ae9c23f23db5d429 = safedk_dn_getTitleTextView_7e3463eb5d8409b1ae9c23f23db5d429();
        startTimeStats.stopMeasure("Lcom/my/target/dn;->getTitleTextView()Landroid/widget/TextView;");
        return textViewSafedk_dn_getTitleTextView_7e3463eb5d8409b1ae9c23f23db5d429;
    }

    @Override // android.widget.RelativeLayout, android.view.View
    protected final void onMeasure(int i, int i2) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/dn;->onMeasure(II)V");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            super.onMeasure(i, i2);
            setMeasuredDimension(0, 0);
        } else {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/dn;->onMeasure(II)V");
            safedk_dn_onMeasure_d3668b87a50cc728d92cbbffd0b8c2a0(i, i2);
            startTimeStats.stopMeasure("Lcom/my/target/dn;->onMeasure(II)V");
        }
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View v, MotionEvent event) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/dn;->onTouch(Landroid/view/View;Landroid/view/MotionEvent;)Z");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.my.target", "Lcom/my/target/dn;->onTouch(Landroid/view/View;Landroid/view/MotionEvent;)Z");
        boolean zSafedk_dn_onTouch_b0c30382ae2250ae6e67eca6a8966df9 = safedk_dn_onTouch_b0c30382ae2250ae6e67eca6a8966df9(v, event);
        startTimeStats.stopMeasure("Lcom/my/target/dn;->onTouch(Landroid/view/View;Landroid/view/MotionEvent;)Z");
        return zSafedk_dn_onTouch_b0c30382ae2250ae6e67eca6a8966df9;
    }

    @Override // com.my.target.dm
    public final void start() {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/dn;->start()V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/dn;->start()V");
            safedk_dn_start_77972541a2e57dede58b8391ba313c21();
            startTimeStats.stopMeasure("Lcom/my/target/dn;->start()V");
        }
    }

    @Override // com.my.target.dm
    public final void stop() {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/dn;->stop()V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/dn;->stop()V");
            safedk_dn_stop_eb9c1e14647a16887d37c56de08ef755();
            startTimeStats.stopMeasure("Lcom/my/target/dn;->stop()V");
        }
    }

    static void safedk_dn_clinit_4b845034f67f46b85a1491965c04e57b() {
        bo = cm.bE();
        aD = cm.bE();
        bp = cm.bE();
        aE = cm.bE();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    private dn(Context p1, StartTimeStats p2) {
        this(p1, (byte) 0);
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/dn;-><init>(Landroid/content/Context;)V");
        if (DexBridge.startMeasureIfSDKEnabled("com.my.target|Lcom/my/target/dn;-><init>(Landroid/content/Context;)V")) {
            this(p1, (byte) 0);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Code duplicated, block: B:51:0x0383  */
    private dn(Context p1, byte p2, StartTimeStats p3) {
        super(p1, null);
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/dn;-><init>(Landroid/content/Context;B)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.my.target|Lcom/my/target/dn;-><init>(Landroid/content/Context;B)V")) {
            return;
        }
        super(p1, null);
        this.aX = new HashMap<>();
        this.bq = new RelativeLayout(p1);
        this.aP = new bx(p1);
        this.aJ = new TextView(p1);
        this.aL = new TextView(p1);
        this.aN = new Button(p1);
        this.br = new bx(p1);
        this.aT = new FrameLayout(p1);
        this.P = cm.x(p1);
        this.bs = new LinearLayout(p1);
        this.bt = new TextView(p1);
        this.bu = new ca(p1);
        this.bv = new bx(p1);
        this.bw = new FrameLayout(p1);
        this.bx = new bu(p1);
        cm.a(this, "ad_view");
        cm.a(this.aP, "icon_image");
        cm.a(this.aJ, "title_text");
        cm.a(this.aL, "domain_text");
        cm.a(this.aN, "cta_button");
        cm.a(this.br, "main_image");
        cm.a(this.aT, "icon_layout");
        cm.a(this.bt, "votes_text");
        cm.a(this.bu, "rating_view");
        cm.a(this.bv, "banner_image");
        cm.a(this.bx, "age_border");
        cm cmVarX = cm.x(p1);
        this.height = cmVarX.n(250);
        this.width = cmVarX.n(com.safedk.android.internal.c.a);
        Context context = getContext();
        if (context == null) {
            return;
        }
        RelativeLayout relativeLayout = new RelativeLayout(context);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, this.P.n(42));
        layoutParams.leftMargin = this.P.n(2);
        layoutParams.rightMargin = this.P.n(2);
        this.bq.setId(bo);
        this.bq.setLayoutParams(layoutParams);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(this.P.n(38), this.P.n(38));
        layoutParams2.rightMargin = this.P.n(2);
        this.aT.setId(aD);
        this.aT.setLayoutParams(layoutParams2);
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(-1, -1);
        layoutParams3.gravity = 17;
        this.aP.setLayoutParams(layoutParams3);
        RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams4.addRule(1, aD);
        relativeLayout.setLayoutParams(layoutParams4);
        this.aJ.setTextSize(18.0f);
        this.aJ.setMaxLines(1);
        this.aJ.setEllipsize(TextUtils.TruncateAt.END);
        this.aJ.setTransformationMethod(null);
        this.aJ.setIncludeFontPadding(false);
        this.aJ.setId(aE);
        this.aL.setTextSize(14.0f);
        this.aL.setMaxLines(1);
        this.aL.setEllipsize(TextUtils.TruncateAt.END);
        this.aL.setTransformationMethod(null);
        this.aL.setIncludeFontPadding(false);
        RelativeLayout.LayoutParams layoutParams5 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams5.addRule(3, aE);
        this.aL.setLayoutParams(layoutParams5);
        this.aN.setId(bp);
        this.aN.setTextSize(20.0f);
        this.aN.setPadding(this.P.n(4), 0, this.P.n(4), 0);
        this.aN.setTransformationMethod(null);
        this.aN.setLines(1);
        this.aN.setEllipsize(TextUtils.TruncateAt.END);
        RelativeLayout.LayoutParams layoutParams6 = new RelativeLayout.LayoutParams(-1, this.P.n(36));
        layoutParams6.leftMargin = this.P.n(2);
        layoutParams6.rightMargin = this.P.n(2);
        layoutParams6.bottomMargin = this.P.n(2);
        layoutParams6.addRule(12, -1);
        getCtaButton().setLayoutParams(layoutParams6);
        if (Build.VERSION.SDK_INT >= 21) {
            getCtaButton().setStateListAnimator(null);
        }
        FrameLayout frameLayout = new FrameLayout(context);
        RelativeLayout.LayoutParams layoutParams7 = new RelativeLayout.LayoutParams(this.P.n(296), this.P.n(168));
        layoutParams7.addRule(3, bo);
        layoutParams7.addRule(2, bp);
        layoutParams7.addRule(14, -1);
        layoutParams7.bottomMargin = this.P.n(2);
        frameLayout.setLayoutParams(layoutParams7);
        FrameLayout.LayoutParams layoutParams8 = new FrameLayout.LayoutParams(-1, -1);
        layoutParams8.gravity = 17;
        this.br.setLayoutParams(layoutParams8);
        this.bt.setTransformationMethod(null);
        this.bt.setTextSize(14.0f);
        this.bt.setIncludeFontPadding(false);
        RelativeLayout.LayoutParams layoutParams9 = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams9.addRule(3, aE);
        this.bs.setLayoutParams(layoutParams9);
        LinearLayout.LayoutParams layoutParams10 = new LinearLayout.LayoutParams(this.P.n(73), this.P.n(10));
        layoutParams10.topMargin = this.P.n(2);
        layoutParams10.bottomMargin = this.P.n(2);
        layoutParams10.rightMargin = this.P.n(2);
        layoutParams10.gravity = 48;
        this.bu.setLayoutParams(layoutParams10);
        RelativeLayout.LayoutParams layoutParams11 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams11.addRule(11, -1);
        layoutParams11.rightMargin = this.P.n(2);
        this.bx.setLayoutParams(layoutParams11);
        this.bx.setPadding(this.P.n(2), this.P.n(4), 0, 0);
        this.bx.setLines(1);
        this.bx.setTextSize(2, 12.0f);
        RelativeLayout.LayoutParams layoutParams12 = new RelativeLayout.LayoutParams(-1, -1);
        layoutParams12.addRule(13, -1);
        View view = this.bv;
        if (view != null) {
            addView(view, layoutParams12);
        }
        View view2 = this.bw;
        if (view2 != null) {
            addView(view2, -1, -1);
        }
        LinearLayout linearLayout = this.bs;
        ca caVar = this.bu;
        if (caVar != null) {
            linearLayout.addView(caVar);
        }
        LinearLayout linearLayout2 = this.bs;
        TextView textView = this.bt;
        if (textView != null) {
            linearLayout2.addView(textView);
        }
        TextView textView2 = this.aJ;
        if (textView2 != null) {
            relativeLayout.addView(textView2);
        }
        TextView textView3 = this.aL;
        if (textView3 != null) {
            relativeLayout.addView(textView3);
        }
        LinearLayout linearLayout3 = this.bs;
        if (linearLayout3 != null) {
            relativeLayout.addView(linearLayout3);
        }
        FrameLayout frameLayout2 = this.aT;
        bx bxVar = this.aP;
        if (bxVar != null) {
            frameLayout2.addView(bxVar);
        }
        RelativeLayout relativeLayout2 = this.bq;
        FrameLayout frameLayout3 = this.aT;
        if (frameLayout3 != null) {
            relativeLayout2.addView(frameLayout3);
        }
        RelativeLayout relativeLayout3 = this.bq;
        if (relativeLayout != null) {
            relativeLayout3.addView(relativeLayout);
        }
        View view3 = this.bq;
        if (view3 != null) {
            addView(view3);
        }
        Button ctaButton = getCtaButton();
        if (ctaButton != null) {
            addView(ctaButton);
        }
        bx bxVar2 = this.br;
        if (bxVar2 != null) {
            frameLayout.addView(bxVar2);
            if (frameLayout != null) {
                addView(frameLayout);
            }
        } else {
            addView(frameLayout);
        }
        View view4 = this.bx;
        if (view4 != null) {
            addView(view4);
        }
    }

    @NonNull
    public ca safedk_dn_getStarsRatingView_af1f063bb74ae5102b71da08338aa782() {
        return this.bu;
    }

    public void safedk_dn_b_7f648a4f85ab8be64b4021251b74ba0d(ah p0) {
        if (ah.a.cG.equals(p0.getType())) {
            View[] viewArr = {this.aT, this.bw, this};
            for (int i = 0; i < 3; i++) {
                cm.a(viewArr[i], this.backgroundColor, this.bi);
            }
            this.bv.setVisibility(8);
            this.bw.setVisibility(8);
            if ("store".equals(p0.getNavigationType())) {
                this.aL.setVisibility(8);
                this.bs.setVisibility(0);
                if (p0.getRating() > 0.0f) {
                    this.bu.setVisibility(0);
                    if (p0.getVotes() > 0) {
                        this.bt.setVisibility(0);
                    } else {
                        this.bt.setVisibility(8);
                    }
                } else {
                    this.bu.setVisibility(8);
                    this.bt.setVisibility(8);
                }
                this.aL.setVisibility(8);
                return;
            }
            this.aL.setVisibility(0);
            this.bs.setVisibility(8);
            return;
        }
        View[] viewArr2 = {this.aT, this.bw, this};
        for (int i2 = 0; i2 < 3; i2++) {
            cm.a(viewArr2[i2], 0, cm.m(this.bi));
        }
        this.bx.setVisibility(8);
        this.bq.setVisibility(8);
        getCtaButton().setVisibility(8);
        this.br.setVisibility(8);
        this.bw.setVisibility(0);
        this.bv.setVisibility(0);
    }

    @NonNull
    public TextView safedk_dn_getDomainTextView_3ee14e20a1d223e139d43a8a1011ccbf() {
        return this.aL;
    }

    @NonNull
    public bx safedk_dn_getBannerImage_485ad594e6310723d6ee1bb0c0fc06a0() {
        return this.bv;
    }

    @NonNull
    public bx safedk_dn_getMainImage_1e7990d616be912e831a62a665243dab() {
        return this.br;
    }

    @NonNull
    public bx safedk_dn_getIconImage_383803a81db8684d10290f7bd4926927() {
        return this.aP;
    }

    @NonNull
    public bu safedk_dn_getAgeRestrictionsView_0db31520bda194cd17b875d4edad5ae9() {
        return this.bx;
    }

    @NonNull
    public Button safedk_dn_getCtaButton_8045b0be9639e10dd03f0dcd6b12daa3() {
        return this.aN;
    }

    @NonNull
    public TextView safedk_dn_getTitleTextView_7e3463eb5d8409b1ae9c23f23db5d429() {
        return this.aJ;
    }

    @Nullable
    public TextView safedk_dn_getDescriptionTextView_7f931e238f9ede87c21b6275dcb50a79() {
        return null;
    }

    @Nullable
    public TextView safedk_dn_getDisclaimerTextView_b67642dff35e3daecf4c6782bd2dfecc() {
        return null;
    }

    @NonNull
    public TextView safedk_dn_getRatingTextView_7a650602a25dfa42269239a4f33bdf90() {
        return this.bt;
    }

    @NonNull
    public View safedk_dn_O_d977ba9b4f7f767cd0e08ef3100ed122() {
        return this;
    }

    public void safedk_dn_b_5c519351ee4394ac7670023d7ee08aff(int p0, int p1) {
        this.backgroundColor = p0;
        this.bi = p1;
    }

    public void safedk_dn_start_77972541a2e57dede58b8391ba313c21() {
    }

    public void safedk_dn_stop_eb9c1e14647a16887d37c56de08ef755() {
    }

    public boolean safedk_dn_H_ac5fd800b50798f5770c7415328c5b1e() {
        return false;
    }

    public void safedk_dn_P_be121406e8b436378dc2b9f76944ea26() {
    }

    @SuppressLint({"ClickableViewAccessibility"})
    public void safedk_dn_a_0683aa31fc9e710b2df5922776cb9f16(af p0, boolean p1, View.OnClickListener p2) {
        g.a("Apply click area " + p0.O() + " to view");
        this.a_ = p2;
        boolean z = p1 || p0.cE;
        setOnTouchListener(this);
        this.aJ.setOnTouchListener(this);
        this.aP.setOnTouchListener(this);
        this.br.setOnTouchListener(this);
        this.bu.setOnTouchListener(this);
        this.bt.setOnTouchListener(this);
        this.aL.setOnTouchListener(this);
        this.bx.setOnTouchListener(this);
        this.aN.setOnTouchListener(this);
        this.aX.put(this.aJ, Boolean.valueOf(p0.cs || z));
        this.aX.put(this.aP, Boolean.valueOf(p0.cu || z));
        this.aX.put(this.br, Boolean.valueOf(p0.cv || z));
        this.aX.put(this.bu, Boolean.valueOf(p0.cw || z));
        this.aX.put(this.bt, Boolean.valueOf(p0.cx || z));
        this.aX.put(this.bx, Boolean.valueOf(p0.cz || z));
        this.aX.put(this.aL, Boolean.valueOf(p0.cB || z));
        this.aX.put(this, Boolean.valueOf(p0.cD || z));
        this.aX.put(this.aN, Boolean.valueOf(p0.cy || z));
    }

    public boolean safedk_dn_onTouch_b0c30382ae2250ae6e67eca6a8966df9(View p0, MotionEvent p1) {
        switch (p1.getAction()) {
            case 0:
                if (!this.aX.containsKey(p0)) {
                    return false;
                }
                if (!this.aX.get(p0).booleanValue()) {
                    return true;
                }
                if (p0 == this.aN) {
                    p0.setPressed(true);
                } else {
                    setBackgroundColor(this.bi);
                    this.aP.setBackgroundColor(this.backgroundColor);
                }
                break;
                break;
            case 1:
                if (!this.aX.containsKey(p0)) {
                    return false;
                }
                if (!this.aX.get(p0).booleanValue()) {
                    return true;
                }
                if (p0 == this.aN) {
                    p0.setPressed(false);
                } else {
                    setBackgroundColor(this.backgroundColor);
                    this.aP.setBackgroundColor(this.backgroundColor);
                }
                performClick();
                if (this.a_ != null) {
                    this.a_.onClick(p0);
                }
                break;
                break;
            case 3:
                if (p0 == this.aN) {
                    p0.setPressed(false);
                } else {
                    setBackgroundColor(this.backgroundColor);
                    this.aP.setBackgroundColor(this.backgroundColor);
                }
                break;
        }
        return true;
    }

    protected void safedk_dn_onMeasure_d3668b87a50cc728d92cbbffd0b8c2a0(int p0, int p1) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(this.width, 1073741824), View.MeasureSpec.makeMeasureSpec(this.height, 1073741824));
    }
}
