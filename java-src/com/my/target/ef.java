package com.my.target;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.support.annotation.NonNull;
import android.text.TextUtils;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.my.target.common.models.ImageData;
import com.my.target.nativeads.views.MediaAdView;
import com.safedk.android.SafeDK;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.util.ArrayList;

/* JADX INFO: compiled from: PanelView.java */
/* JADX INFO: loaded from: classes4.dex */
@SuppressLint({"ViewConstructor"})
public final class ef extends ViewGroup {
    private static final int az = 0;
    private static final int bC = 0;
    private static final int bD = 0;
    private static final int bE = 0;
    private static final int bF = 0;
    private static final int bG = 0;
    private static final int bi = 0;

    @NonNull
    private final LinearLayout aS;

    @NonNull
    private final ca aU;

    @NonNull
    private final TextView aV;

    @NonNull
    private final cm aw;

    @NonNull
    private final TextView bH;

    @NonNull
    private final dy bI;

    @NonNull
    private final TextView bJ;

    @NonNull
    private final TextView bK;

    @NonNull
    private final Button bL;
    private final int bM;
    private final int bN;
    private final int bO;

    @NonNull
    private final bv bk;

    static {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/ef;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/ef;-><clinit>()V");
            safedk_ef_clinit_5b120137f7f18599bdff74324210305b();
            startTimeStats.stopMeasure("Lcom/my/target/ef;-><clinit>()V");
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public ef(@NonNull Context context, @NonNull cm cmVar) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/ef;-><init>(Landroid/content/Context;Lcom/my/target/cm;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, cmVar, startTimeStats);
        startTimeStats.stopMeasure("Lcom/my/target/ef;-><init>(Landroid/content/Context;Lcom/my/target/cm;)V");
    }

    static /* synthetic */ TextView a(ef efVar) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/ef;->a(Lcom/my/target/ef;)Landroid/widget/TextView;");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            return new TextView(SafeDK.getInstance().getApplicationContext());
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.my.target", "Lcom/my/target/ef;->a(Lcom/my/target/ef;)Landroid/widget/TextView;");
        TextView textViewSafedk_ef_a_46aebadad19145c9e812047312c5838c = safedk_ef_a_46aebadad19145c9e812047312c5838c(efVar);
        startTimeStats.stopMeasure("Lcom/my/target/ef;->a(Lcom/my/target/ef;)Landroid/widget/TextView;");
        return textViewSafedk_ef_a_46aebadad19145c9e812047312c5838c;
    }

    private void a(int i, @NonNull View... viewArr) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/ef;->a(I[Landroid/view/View;)V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/ef;->a(I[Landroid/view/View;)V");
            safedk_ef_a_7735c06348001d39aa5cbedef85c8575(i, viewArr);
            startTimeStats.stopMeasure("Lcom/my/target/ef;->a(I[Landroid/view/View;)V");
        }
    }

    static /* synthetic */ TextView b(ef efVar) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/ef;->b(Lcom/my/target/ef;)Landroid/widget/TextView;");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            return new TextView(SafeDK.getInstance().getApplicationContext());
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.my.target", "Lcom/my/target/ef;->b(Lcom/my/target/ef;)Landroid/widget/TextView;");
        TextView textViewSafedk_ef_b_aad68553dfd2a44dce44713a345d35c9 = safedk_ef_b_aad68553dfd2a44dce44713a345d35c9(efVar);
        startTimeStats.stopMeasure("Lcom/my/target/ef;->b(Lcom/my/target/ef;)Landroid/widget/TextView;");
        return textViewSafedk_ef_b_aad68553dfd2a44dce44713a345d35c9;
    }

    static /* synthetic */ LinearLayout c(ef efVar) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/ef;->c(Lcom/my/target/ef;)Landroid/widget/LinearLayout;");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            return new LinearLayout(SafeDK.getInstance().getApplicationContext());
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.my.target", "Lcom/my/target/ef;->c(Lcom/my/target/ef;)Landroid/widget/LinearLayout;");
        LinearLayout linearLayoutSafedk_ef_c_5dff81f1da86a39e8e3748e4fada87f0 = safedk_ef_c_5dff81f1da86a39e8e3748e4fada87f0(efVar);
        startTimeStats.stopMeasure("Lcom/my/target/ef;->c(Lcom/my/target/ef;)Landroid/widget/LinearLayout;");
        return linearLayoutSafedk_ef_c_5dff81f1da86a39e8e3748e4fada87f0;
    }

    static /* synthetic */ TextView d(ef efVar) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/ef;->d(Lcom/my/target/ef;)Landroid/widget/TextView;");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            return new TextView(SafeDK.getInstance().getApplicationContext());
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.my.target", "Lcom/my/target/ef;->d(Lcom/my/target/ef;)Landroid/widget/TextView;");
        TextView textViewSafedk_ef_d_383d51da0e3aa46ad4e8e8c4a399ce72 = safedk_ef_d_383d51da0e3aa46ad4e8e8c4a399ce72(efVar);
        startTimeStats.stopMeasure("Lcom/my/target/ef;->d(Lcom/my/target/ef;)Landroid/widget/TextView;");
        return textViewSafedk_ef_d_383d51da0e3aa46ad4e8e8c4a399ce72;
    }

    public final void H() {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/ef;->H()V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/ef;->H()V");
            safedk_ef_H_d8da81b20b29ac2cc9fedde1b326db78();
            startTimeStats.stopMeasure("Lcom/my/target/ef;->H()V");
        }
    }

    public final void a(@NonNull af afVar, @NonNull View.OnClickListener onClickListener) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/ef;->a(Lcom/my/target/af;Landroid/view/View$OnClickListener;)V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/ef;->a(Lcom/my/target/af;Landroid/view/View$OnClickListener;)V");
            safedk_ef_a_dcfba5084a3488ac02a6f48316d0a6f5(afVar, onClickListener);
            startTimeStats.stopMeasure("Lcom/my/target/ef;->a(Lcom/my/target/af;Landroid/view/View$OnClickListener;)V");
        }
    }

    public final void a(View... viewArr) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/ef;->a([Landroid/view/View;)V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/ef;->a([Landroid/view/View;)V");
            safedk_ef_a_afc5e901cc4051570fdc645a5fec8a66(viewArr);
            startTimeStats.stopMeasure("Lcom/my/target/ef;->a([Landroid/view/View;)V");
        }
    }

    final void b(View... viewArr) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/ef;->b([Landroid/view/View;)V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/ef;->b([Landroid/view/View;)V");
            safedk_ef_b_1423d7c53037fe557451c30538e50e47(viewArr);
            startTimeStats.stopMeasure("Lcom/my/target/ef;->b([Landroid/view/View;)V");
        }
    }

    final void c(View... viewArr) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/ef;->c([Landroid/view/View;)V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/ef;->c([Landroid/view/View;)V");
            safedk_ef_c_8bd9bda4b3249385a70a494b8b3779cc(viewArr);
            startTimeStats.stopMeasure("Lcom/my/target/ef;->c([Landroid/view/View;)V");
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/ef;->onLayout(ZIIII)V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/ef;->onLayout(ZIIII)V");
            safedk_ef_onLayout_160d33507cc1265f39898a160f92ab17(z, i, i2, i3, i4);
            startTimeStats.stopMeasure("Lcom/my/target/ef;->onLayout(ZIIII)V");
        }
    }

    @Override // android.view.View
    protected final void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/ef;->onMeasure(II)V");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
            setMeasuredDimension(0, 0);
        } else {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/ef;->onMeasure(II)V");
            safedk_ef_onMeasure_7e8db9db1c3ed93f8332556e6a525d0a(widthMeasureSpec, heightMeasureSpec);
            startTimeStats.stopMeasure("Lcom/my/target/ef;->onMeasure(II)V");
        }
    }

    public final void setBanner(@NonNull com.my.target.core.models.banners.h banner) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/ef;->setBanner(Lcom/my/target/core/models/banners/h;)V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/ef;->setBanner(Lcom/my/target/core/models/banners/h;)V");
            safedk_ef_setBanner_9c9160393dee0e6e0435d4b2c26541e5(banner);
            startTimeStats.stopMeasure("Lcom/my/target/ef;->setBanner(Lcom/my/target/core/models/banners/h;)V");
        }
    }

    static TextView safedk_ef_a_46aebadad19145c9e812047312c5838c(ef p0) {
        return p0.bJ;
    }

    static TextView safedk_ef_b_aad68553dfd2a44dce44713a345d35c9(ef p0) {
        return p0.bH;
    }

    static LinearLayout safedk_ef_c_5dff81f1da86a39e8e3748e4fada87f0(ef p0) {
        return p0.aS;
    }

    static TextView safedk_ef_d_383d51da0e3aa46ad4e8e8c4a399ce72(ef p0) {
        return p0.bK;
    }

    static void safedk_ef_clinit_5b120137f7f18599bdff74324210305b() {
        bi = cm.bE();
        bC = cm.bE();
        bD = cm.bE();
        bE = cm.bE();
        bF = cm.bE();
        bG = cm.bE();
        az = cm.bE();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private ef(Context p1, cm p2, StartTimeStats p3) {
        super(p1);
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/ef;-><init>(Landroid/content/Context;Lcom/my/target/cm;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.my.target|Lcom/my/target/ef;-><init>(Landroid/content/Context;Lcom/my/target/cm;)V")) {
            return;
        }
        super(p1);
        this.aw = p2;
        this.bL = new Button(p1);
        this.bL.setId(bC);
        cm.a(this.bL, "cta_button");
        this.bk = new bv(p1);
        this.bk.setId(bi);
        cm.a(this.bk, "icon_image");
        this.bI = new dy(p1);
        this.bI.setId(az);
        this.bH = new TextView(p1);
        this.bH.setId(bD);
        cm.a(this.bH, "description_text");
        this.bJ = new TextView(p1);
        cm.a(this.bJ, "disclaimer_text");
        this.aS = new LinearLayout(p1);
        this.aU = new ca(p1);
        this.aU.setId(bF);
        cm.a(this.aU, "stars_view");
        this.aV = new TextView(p1);
        this.aV.setId(bG);
        cm.a(this.aV, "votes_text");
        this.bK = new TextView(p1);
        cm.a(this.bK, "domain_text");
        this.bK.setId(bE);
        this.bM = p2.n(16);
        this.bO = p2.n(8);
        this.bN = p2.n(64);
    }

    public void safedk_ef_H_d8da81b20b29ac2cc9fedde1b326db78() {
        setBackgroundColor(1711276032);
        this.bH.setTextColor(-2236963);
        this.bH.setEllipsize(TextUtils.TruncateAt.END);
        this.bK.setTextColor(-6710887);
        this.bK.setVisibility(8);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(0);
        gradientDrawable.setStroke(1, -3355444);
        this.bJ.setPadding(this.aw.n(4), this.aw.n(4), this.aw.n(4), this.aw.n(4));
        this.bJ.setBackgroundDrawable(gradientDrawable);
        this.bJ.setTextSize(2, 12.0f);
        this.bJ.setTextColor(-3355444);
        this.bJ.setVisibility(8);
        this.aS.setOrientation(0);
        this.aS.setGravity(16);
        this.aS.setVisibility(8);
        this.aV.setTextColor(-6710887);
        this.aV.setGravity(16);
        this.aV.setTextSize(2, 14.0f);
        this.bL.setPadding(this.aw.n(15), 0, this.aw.n(15), 0);
        this.bL.setMinimumWidth(this.aw.n(100));
        this.bL.setTransformationMethod(null);
        this.bL.setTextSize(2, 22.0f);
        this.bL.setMaxEms(10);
        this.bL.setSingleLine();
        this.bL.setEllipsize(TextUtils.TruncateAt.END);
        bu rightBorderedView = this.bI.getRightBorderedView();
        rightBorderedView.c(1, -7829368);
        rightBorderedView.setPadding(this.aw.n(2), 0, 0, 0);
        rightBorderedView.setTextColor(MediaAdView.COLOR_PLACEHOLDER_GRAY);
        rightBorderedView.a(1, MediaAdView.COLOR_PLACEHOLDER_GRAY, this.aw.n(3));
        rightBorderedView.setBackgroundColor(1711276032);
        this.aU.setStarSize(this.aw.n(12));
        LinearLayout linearLayout = this.aS;
        ca caVar = this.aU;
        if (caVar != null) {
            linearLayout.addView(caVar);
        }
        LinearLayout linearLayout2 = this.aS;
        TextView textView = this.aV;
        if (textView != null) {
            linearLayout2.addView(textView);
        }
        this.aS.setVisibility(8);
        this.bK.setVisibility(8);
        dy dyVar = this.bI;
        if (dyVar != null) {
            addView(dyVar);
        }
        LinearLayout linearLayout3 = this.aS;
        if (linearLayout3 != null) {
            addView(linearLayout3);
        }
        TextView textView2 = this.bK;
        if (textView2 != null) {
            addView(textView2);
        }
        TextView textView3 = this.bH;
        if (textView3 != null) {
            addView(textView3);
        }
        TextView textView4 = this.bJ;
        if (textView4 != null) {
            addView(textView4);
        }
        bv bvVar = this.bk;
        if (bvVar != null) {
            addView(bvVar);
        }
        Button button = this.bL;
        if (button != null) {
            addView(button);
        }
    }

    public void safedk_ef_setBanner_9c9160393dee0e6e0435d4b2c26541e5(com.my.target.core.models.banners.h p0) {
        this.bI.getLeftText().setText(p0.getTitle());
        this.bH.setText(p0.getDescription());
        String disclaimer = p0.getDisclaimer();
        if (!TextUtils.isEmpty(disclaimer)) {
            this.bJ.setVisibility(0);
            this.bJ.setText(disclaimer);
        } else {
            this.bJ.setVisibility(8);
        }
        ImageData icon = p0.getIcon();
        if (icon != null) {
            this.bk.setVisibility(0);
            this.bk.setImageBitmap(icon.getData());
        } else {
            this.bk.setVisibility(8);
        }
        this.bL.setText(p0.getCtaText());
        if (!"".equals(p0.getAgeRestrictions())) {
            this.bI.getRightBorderedView().setText(p0.getAgeRestrictions());
        } else {
            this.bI.getRightBorderedView().setVisibility(8);
        }
        int ctaButtonColor = p0.getCtaButtonColor();
        int ctaButtonTouchColor = p0.getCtaButtonTouchColor();
        int ctaButtonTextColor = p0.getCtaButtonTextColor();
        cm.a(this.bL, ctaButtonColor, ctaButtonTouchColor, this.aw.n(2));
        this.bL.setTextColor(ctaButtonTextColor);
        if ("store".equals(p0.getNavigationType())) {
            if (p0.getVotes() != 0 && p0.getRating() > 0.0f) {
                this.aS.setEnabled(true);
                this.aU.setRating(p0.getRating());
                this.aV.setText(String.valueOf(p0.getVotes()));
            } else {
                this.aS.setEnabled(false);
                this.aS.setVisibility(8);
            }
            this.bK.setEnabled(false);
        } else {
            String domain = p0.getDomain();
            if (!TextUtils.isEmpty(domain)) {
                this.bK.setEnabled(true);
                this.bK.setText(domain);
            } else {
                this.bK.setEnabled(false);
                this.bK.setVisibility(8);
            }
            this.aS.setEnabled(false);
        }
        if (p0.getVideoBanner() == null || !p0.getVideoBanner().isAutoPlay()) {
            this.aS.setVisibility(8);
            this.bK.setVisibility(8);
        }
    }

    public void safedk_ef_a_afc5e901cc4051570fdc645a5fec8a66(View[] p0) {
        if (getVisibility() != 0) {
            return;
        }
        a(0, p0);
    }

    public void safedk_ef_a_dcfba5084a3488ac02a6f48316d0a6f5(af p0, View.OnClickListener p1) {
        if (p0.cE) {
            setOnClickListener(p1);
            this.bL.setOnClickListener(p1);
            return;
        }
        if (p0.cy) {
            this.bL.setOnClickListener(p1);
        } else {
            this.bL.setEnabled(false);
        }
        if (p0.cD) {
            setOnClickListener(p1);
        } else {
            setOnClickListener(null);
        }
        if (p0.cs) {
            this.bI.getLeftText().setOnClickListener(p1);
        } else {
            this.bI.getLeftText().setOnClickListener(null);
        }
        if (p0.cz) {
            this.bI.getRightBorderedView().setOnClickListener(p1);
        } else {
            this.bI.getRightBorderedView().setOnClickListener(null);
        }
        if (p0.cu) {
            this.bk.setOnClickListener(p1);
        } else {
            this.bk.setOnClickListener(null);
        }
        if (p0.ct) {
            this.bH.setOnClickListener(p1);
        } else {
            this.bH.setOnClickListener(null);
        }
        if (p0.cw) {
            this.aU.setOnClickListener(p1);
        } else {
            this.aU.setOnClickListener(null);
        }
        if (p0.cx) {
            this.aV.setOnClickListener(p1);
        } else {
            this.aV.setOnClickListener(null);
        }
        if (p0.cB) {
            this.bK.setOnClickListener(p1);
        } else {
            this.bK.setOnClickListener(null);
        }
    }

    void safedk_ef_b_1423d7c53037fe557451c30538e50e47(View[] p0) {
        if (getVisibility() != 0) {
            return;
        }
        a(com.safedk.android.internal.c.a, p0);
    }

    protected void safedk_ef_onMeasure_7e8db9db1c3ed93f8332556e6a525d0a(int p0, int p1) {
        int size = View.MeasureSpec.getSize(p0);
        int size2 = View.MeasureSpec.getSize(p1) / 4;
        int i = size - (this.bM * 2);
        int i2 = size2 - (this.bO * 2);
        int iMin = Math.min(i2, this.bN);
        this.bk.measure(View.MeasureSpec.makeMeasureSpec(iMin, 1073741824), View.MeasureSpec.makeMeasureSpec(iMin, 1073741824));
        this.bL.measure(View.MeasureSpec.makeMeasureSpec(i, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(iMin - (this.bO * 2), 1073741824));
        int measuredWidth = ((i - this.bk.getMeasuredWidth()) - this.bL.getMeasuredWidth()) - (this.bM * 2);
        this.bI.measure(View.MeasureSpec.makeMeasureSpec(measuredWidth, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(i2, Integer.MIN_VALUE));
        this.aS.measure(View.MeasureSpec.makeMeasureSpec(measuredWidth, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(i2, Integer.MIN_VALUE));
        this.bK.measure(View.MeasureSpec.makeMeasureSpec(measuredWidth, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(i2, Integer.MIN_VALUE));
        this.bH.measure(View.MeasureSpec.makeMeasureSpec(measuredWidth, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(i2 - this.bI.getMeasuredHeight(), Integer.MIN_VALUE));
        this.bJ.measure(View.MeasureSpec.makeMeasureSpec(measuredWidth, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(i2, Integer.MIN_VALUE));
        int measuredHeight = this.bI.getMeasuredHeight() + this.bH.getMeasuredHeight();
        if (this.bJ.getVisibility() == 0) {
            measuredHeight += this.bJ.getMeasuredHeight();
        }
        setMeasuredDimension(size, Math.max(this.bL.getMeasuredHeight(), Math.max(this.bk.getMeasuredHeight(), measuredHeight)) + (this.bO * 2));
    }

    protected void safedk_ef_onLayout_160d33507cc1265f39898a160f92ab17(boolean p0, int p1, int p2, int p3, int p4) {
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        int measuredHeight2 = this.bk.getMeasuredHeight();
        int measuredWidth2 = this.bk.getMeasuredWidth();
        int i = (measuredHeight - measuredHeight2) / 2;
        this.bk.layout(this.bM, i, this.bM + measuredWidth2, measuredHeight2 + i);
        int measuredWidth3 = this.bL.getMeasuredWidth();
        int measuredHeight3 = this.bL.getMeasuredHeight();
        int i2 = (measuredHeight - measuredHeight3) / 2;
        this.bL.layout((measuredWidth - measuredWidth3) - this.bM, i2, measuredWidth - this.bM, measuredHeight3 + i2);
        int i3 = this.bM + measuredWidth2 + this.bM;
        this.bI.layout(i3, this.bO, this.bI.getMeasuredWidth() + i3, this.bO + this.bI.getMeasuredHeight());
        this.aS.layout(i3, this.bI.getBottom(), this.aS.getMeasuredWidth() + i3, this.bI.getBottom() + this.aS.getMeasuredHeight());
        this.bK.layout(i3, this.bI.getBottom(), this.bK.getMeasuredWidth() + i3, this.bI.getBottom() + this.bK.getMeasuredHeight());
        this.bH.layout(i3, this.bI.getBottom(), this.bH.getMeasuredWidth() + i3, this.bI.getBottom() + this.bH.getMeasuredHeight());
        this.bJ.layout(i3, this.bH.getBottom(), this.bJ.getMeasuredWidth() + i3, this.bH.getBottom() + this.bJ.getMeasuredHeight());
    }

    private void safedk_ef_a_7735c06348001d39aa5cbedef85c8575(int p0, View[] p1) {
        int height = this.bk.getHeight();
        int height2 = getHeight();
        int width = this.bL.getWidth();
        int height3 = this.bL.getHeight();
        int width2 = this.bk.getWidth();
        this.bk.setPivotX(0.0f);
        this.bk.setPivotY(height / 2);
        this.bL.setPivotX(width);
        this.bL.setPivotY(height3 / 2);
        float f = height2 * 0.3f;
        ArrayList arrayList = new ArrayList();
        arrayList.add(ObjectAnimator.ofFloat(this.bL, (Property<Button, Float>) View.SCALE_X, 0.7f));
        arrayList.add(ObjectAnimator.ofFloat(this.bL, (Property<Button, Float>) View.SCALE_Y, 0.7f));
        arrayList.add(ObjectAnimator.ofFloat(this.bk, (Property<bv, Float>) View.SCALE_X, 0.7f));
        arrayList.add(ObjectAnimator.ofFloat(this.bk, (Property<bv, Float>) View.SCALE_Y, 0.7f));
        arrayList.add(ObjectAnimator.ofFloat(this.bH, (Property<TextView, Float>) View.ALPHA, 0.0f));
        arrayList.add(ObjectAnimator.ofFloat(this.bJ, (Property<TextView, Float>) View.ALPHA, 0.0f));
        if (this.aS.isEnabled()) {
            arrayList.add(ObjectAnimator.ofFloat(this.aS, (Property<LinearLayout, Float>) View.ALPHA, 1.0f));
        }
        arrayList.add(ObjectAnimator.ofFloat(this, (Property<ef, Float>) View.ALPHA, 0.6f));
        float f2 = -(width2 * 0.3f);
        arrayList.add(ObjectAnimator.ofFloat(this.bI, (Property<dy, Float>) View.TRANSLATION_X, f2));
        arrayList.add(ObjectAnimator.ofFloat(this.aS, (Property<LinearLayout, Float>) View.TRANSLATION_X, f2));
        arrayList.add(ObjectAnimator.ofFloat(this.bK, (Property<TextView, Float>) View.TRANSLATION_X, f2));
        arrayList.add(ObjectAnimator.ofFloat(this.bH, (Property<TextView, Float>) View.TRANSLATION_X, f2));
        arrayList.add(ObjectAnimator.ofFloat(this.bJ, (Property<TextView, Float>) View.TRANSLATION_X, f2));
        arrayList.add(ObjectAnimator.ofFloat(this, (Property<ef, Float>) View.TRANSLATION_Y, f));
        arrayList.add(ObjectAnimator.ofFloat(this.bL, (Property<Button, Float>) View.TRANSLATION_Y, (-f) / 2.0f));
        arrayList.add(ObjectAnimator.ofFloat(this.bk, (Property<bv, Float>) View.TRANSLATION_Y, (-f) / 2.0f));
        for (View view : p1) {
            arrayList.add(ObjectAnimator.ofFloat(view, (Property<View, Float>) View.TRANSLATION_Y, f));
        }
        if (this.aS.isEnabled()) {
            this.aS.setVisibility(0);
        }
        if (this.bK.isEnabled()) {
            this.bK.setVisibility(0);
        }
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.addListener(new Animator.AnimatorListener() { // from class: com.my.target.ef.1
            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                ef.a(ef.this).setVisibility(8);
                ef.b(ef.this).setVisibility(8);
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationRepeat(Animator animator) {
            }
        });
        animatorSet.playTogether(arrayList);
        animatorSet.setDuration(p0);
        animatorSet.start();
    }

    void safedk_ef_c_8bd9bda4b3249385a70a494b8b3779cc(View[] p0) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(ObjectAnimator.ofFloat(this.bL, (Property<Button, Float>) View.SCALE_Y, 1.0f));
        arrayList.add(ObjectAnimator.ofFloat(this.bL, (Property<Button, Float>) View.SCALE_X, 1.0f));
        arrayList.add(ObjectAnimator.ofFloat(this.bk, (Property<bv, Float>) View.SCALE_Y, 1.0f));
        arrayList.add(ObjectAnimator.ofFloat(this.bk, (Property<bv, Float>) View.SCALE_X, 1.0f));
        arrayList.add(ObjectAnimator.ofFloat(this.bH, (Property<TextView, Float>) View.ALPHA, 1.0f));
        arrayList.add(ObjectAnimator.ofFloat(this.bJ, (Property<TextView, Float>) View.ALPHA, 1.0f));
        if (this.aS.isEnabled()) {
            arrayList.add(ObjectAnimator.ofFloat(this.aS, (Property<LinearLayout, Float>) View.ALPHA, 0.0f));
        }
        arrayList.add(ObjectAnimator.ofFloat(this, (Property<ef, Float>) View.ALPHA, 1.0f));
        arrayList.add(ObjectAnimator.ofFloat(this.bI, (Property<dy, Float>) View.TRANSLATION_X, 0.0f));
        arrayList.add(ObjectAnimator.ofFloat(this.aS, (Property<LinearLayout, Float>) View.TRANSLATION_X, 0.0f));
        arrayList.add(ObjectAnimator.ofFloat(this.bK, (Property<TextView, Float>) View.TRANSLATION_X, 0.0f));
        arrayList.add(ObjectAnimator.ofFloat(this.bH, (Property<TextView, Float>) View.TRANSLATION_X, 0.0f));
        arrayList.add(ObjectAnimator.ofFloat(this.bJ, (Property<TextView, Float>) View.TRANSLATION_X, 0.0f));
        arrayList.add(ObjectAnimator.ofFloat(this, (Property<ef, Float>) View.TRANSLATION_Y, 0.0f));
        arrayList.add(ObjectAnimator.ofFloat(this.bL, (Property<Button, Float>) View.TRANSLATION_Y, 0.0f));
        arrayList.add(ObjectAnimator.ofFloat(this.bk, (Property<bv, Float>) View.TRANSLATION_Y, 0.0f));
        for (int i = 0; i <= 0; i++) {
            arrayList.add(ObjectAnimator.ofFloat(p0[0], (Property<View, Float>) View.TRANSLATION_Y, 0.0f));
        }
        if (!TextUtils.isEmpty(this.bJ.getText().toString())) {
            this.bJ.setVisibility(0);
        }
        this.bH.setVisibility(0);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(arrayList);
        animatorSet.addListener(new Animator.AnimatorListener() { // from class: com.my.target.ef.2
            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                if (ef.c(ef.this).isEnabled()) {
                    ef.c(ef.this).setVisibility(8);
                }
                if (ef.d(ef.this).isEnabled()) {
                    ef.d(ef.this).setVisibility(8);
                }
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationRepeat(Animator animator) {
            }
        });
        animatorSet.setDuration(300L);
        animatorSet.start();
    }
}
