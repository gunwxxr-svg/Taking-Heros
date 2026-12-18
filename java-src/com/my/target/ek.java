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
import android.widget.LinearLayout;
import android.widget.TextView;
import com.safedk.android.SafeDK;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.util.HashMap;

/* JADX INFO: compiled from: CardTabletView.java */
/* JADX INFO: loaded from: classes4.dex */
public final class ek extends LinearLayout implements View.OnTouchListener {
    private static final int az = 0;
    private static final int bC = 0;
    private static final int bD = 0;
    private static final int bE = 0;
    private static final int bF = 0;
    private static final int bf = 0;

    @NonNull
    private final ca aU;

    @NonNull
    private final HashMap<View, Boolean> aX;

    @NonNull
    private final cm aw;

    @NonNull
    private final Button bL;

    @Nullable
    private View.OnClickListener be;

    @NonNull
    private final bv cG;

    @NonNull
    private final TextView cH;

    @NonNull
    private final TextView cI;

    @NonNull
    private final LinearLayout cJ;

    @NonNull
    private final TextView cn;

    static {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/ek;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/ek;-><clinit>()V");
            safedk_ek_clinit_f555f9816a482673ee3685d0ea8bd129();
            startTimeStats.stopMeasure("Lcom/my/target/ek;-><clinit>()V");
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public ek(@NonNull Context context) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/ek;-><init>(Landroid/content/Context;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, startTimeStats);
        startTimeStats.stopMeasure("Lcom/my/target/ek;-><init>(Landroid/content/Context;)V");
    }

    @SuppressLint({"ClickableViewAccessibility"})
    public final void a(@Nullable View.OnClickListener onClickListener, @Nullable af afVar) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/ek;->a(Landroid/view/View$OnClickListener;Lcom/my/target/af;)V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/ek;->a(Landroid/view/View$OnClickListener;Lcom/my/target/af;)V");
            safedk_ek_a_ce3c2c2a161275f5282de5229673ac06(onClickListener, afVar);
            startTimeStats.stopMeasure("Lcom/my/target/ek;->a(Landroid/view/View$OnClickListener;Lcom/my/target/af;)V");
        }
    }

    @NonNull
    public final bv getCacheImageView() {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/ek;->getCacheImageView()Lcom/my/target/bv;");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            return (bv) DexBridge.generateEmptyObject("Lcom/my/target/bv;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.my.target", "Lcom/my/target/ek;->getCacheImageView()Lcom/my/target/bv;");
        bv bvVarSafedk_ek_getCacheImageView_6e28708f583ab29949f55d20e42d7741 = safedk_ek_getCacheImageView_6e28708f583ab29949f55d20e42d7741();
        startTimeStats.stopMeasure("Lcom/my/target/ek;->getCacheImageView()Lcom/my/target/bv;");
        return bvVarSafedk_ek_getCacheImageView_6e28708f583ab29949f55d20e42d7741;
    }

    @NonNull
    public final Button getCtaButtonView() {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/ek;->getCtaButtonView()Landroid/widget/Button;");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            return new Button(SafeDK.getInstance().getApplicationContext());
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.my.target", "Lcom/my/target/ek;->getCtaButtonView()Landroid/widget/Button;");
        Button buttonSafedk_ek_getCtaButtonView_aff2c005ce4e961fdc2c87f59a717fdc = safedk_ek_getCtaButtonView_aff2c005ce4e961fdc2c87f59a717fdc();
        startTimeStats.stopMeasure("Lcom/my/target/ek;->getCtaButtonView()Landroid/widget/Button;");
        return buttonSafedk_ek_getCtaButtonView_aff2c005ce4e961fdc2c87f59a717fdc;
    }

    @NonNull
    public final TextView getDescriptionTextView() {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/ek;->getDescriptionTextView()Landroid/widget/TextView;");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            return new TextView(SafeDK.getInstance().getApplicationContext());
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.my.target", "Lcom/my/target/ek;->getDescriptionTextView()Landroid/widget/TextView;");
        TextView textViewSafedk_ek_getDescriptionTextView_4640e4820a93f35c9bc2f9e89b1ad80f = safedk_ek_getDescriptionTextView_4640e4820a93f35c9bc2f9e89b1ad80f();
        startTimeStats.stopMeasure("Lcom/my/target/ek;->getDescriptionTextView()Landroid/widget/TextView;");
        return textViewSafedk_ek_getDescriptionTextView_4640e4820a93f35c9bc2f9e89b1ad80f;
    }

    @NonNull
    public final TextView getDomainTextView() {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/ek;->getDomainTextView()Landroid/widget/TextView;");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            return new TextView(SafeDK.getInstance().getApplicationContext());
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.my.target", "Lcom/my/target/ek;->getDomainTextView()Landroid/widget/TextView;");
        TextView textViewSafedk_ek_getDomainTextView_c769f7a0dd641a9cbad037a34c9427e6 = safedk_ek_getDomainTextView_c769f7a0dd641a9cbad037a34c9427e6();
        startTimeStats.stopMeasure("Lcom/my/target/ek;->getDomainTextView()Landroid/widget/TextView;");
        return textViewSafedk_ek_getDomainTextView_c769f7a0dd641a9cbad037a34c9427e6;
    }

    @NonNull
    public final ca getRatingView() {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/ek;->getRatingView()Lcom/my/target/ca;");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            return (ca) DexBridge.generateEmptyObject("Lcom/my/target/ca;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.my.target", "Lcom/my/target/ek;->getRatingView()Lcom/my/target/ca;");
        ca caVarSafedk_ek_getRatingView_21ffd29a87b78f3486fb1402093fc016 = safedk_ek_getRatingView_21ffd29a87b78f3486fb1402093fc016();
        startTimeStats.stopMeasure("Lcom/my/target/ek;->getRatingView()Lcom/my/target/ca;");
        return caVarSafedk_ek_getRatingView_21ffd29a87b78f3486fb1402093fc016;
    }

    @NonNull
    public final TextView getTitleTextView() {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/ek;->getTitleTextView()Landroid/widget/TextView;");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            return new TextView(SafeDK.getInstance().getApplicationContext());
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.my.target", "Lcom/my/target/ek;->getTitleTextView()Landroid/widget/TextView;");
        TextView textViewSafedk_ek_getTitleTextView_d60dfa6798122c39142ee70c82910911 = safedk_ek_getTitleTextView_d60dfa6798122c39142ee70c82910911();
        startTimeStats.stopMeasure("Lcom/my/target/ek;->getTitleTextView()Landroid/widget/TextView;");
        return textViewSafedk_ek_getTitleTextView_d60dfa6798122c39142ee70c82910911;
    }

    @Override // android.widget.LinearLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (DexBridge.isSDKEnabled("com.my.target")) {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        } else {
            setMeasuredDimension(0, 0);
        }
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View v, MotionEvent event) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/ek;->onTouch(Landroid/view/View;Landroid/view/MotionEvent;)Z");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.my.target", "Lcom/my/target/ek;->onTouch(Landroid/view/View;Landroid/view/MotionEvent;)Z");
        boolean zSafedk_ek_onTouch_220ee1c0591614bddbeeb35b1acaa5e7 = safedk_ek_onTouch_220ee1c0591614bddbeeb35b1acaa5e7(v, event);
        startTimeStats.stopMeasure("Lcom/my/target/ek;->onTouch(Landroid/view/View;Landroid/view/MotionEvent;)Z");
        return zSafedk_ek_onTouch_220ee1c0591614bddbeeb35b1acaa5e7;
    }

    static void safedk_ek_clinit_f555f9816a482673ee3685d0ea8bd129() {
        bC = cm.bE();
        bf = cm.bE();
        az = cm.bE();
        bD = cm.bE();
        bF = cm.bE();
        bE = cm.bE();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private ek(Context p1, StartTimeStats p2) {
        super(p1);
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/ek;-><init>(Landroid/content/Context;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.my.target|Lcom/my/target/ek;-><init>(Landroid/content/Context;)V")) {
            return;
        }
        super(p1);
        this.aX = new HashMap<>();
        this.cH = new TextView(p1);
        this.cI = new TextView(p1);
        this.bL = new Button(p1);
        this.aw = cm.x(p1);
        this.cG = new bv(p1);
        this.aU = new ca(p1);
        this.cn = new TextView(p1);
        this.cJ = new LinearLayout(p1);
        setOrientation(1);
        setGravity(1);
        cm.a(this.cJ, 0, 0, -3355444, this.aw.n(1), 0);
        this.cJ.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        this.cJ.setOrientation(1);
        this.cG.setId(bf);
        this.bL.setId(bC);
        this.bL.setPadding(this.aw.n(15), this.aw.n(10), this.aw.n(15), this.aw.n(10));
        this.bL.setMinimumWidth(this.aw.n(100));
        this.bL.setTransformationMethod(null);
        this.bL.setSingleLine();
        this.bL.setTextSize(eo.textSize);
        this.bL.setEllipsize(TextUtils.TruncateAt.END);
        if (Build.VERSION.SDK_INT >= 21) {
            this.bL.setElevation(this.aw.n(2));
        }
        cm.a(this.bL, -16733198, -16746839, this.aw.n(2));
        this.bL.setTextColor(-1);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        layoutParams.setMargins(this.aw.n(12), this.aw.n(12), this.aw.n(12), this.aw.n(12));
        layoutParams.gravity = 1;
        this.bL.setLayoutParams(layoutParams);
        this.cH.setId(az);
        this.cH.setTextSize(eo.textSize);
        this.cH.setTextColor(-16777216);
        this.cH.setTypeface(null, 1);
        this.cH.setLines(1);
        this.cH.setEllipsize(TextUtils.TruncateAt.END);
        this.cH.setPadding(this.aw.n(12), this.aw.n(6), this.aw.n(1), this.aw.n(1));
        this.cH.setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
        this.cI.setId(bD);
        this.cI.setTextColor(-7829368);
        this.cI.setLines(2);
        this.cI.setTextSize(eo.textSize);
        this.cI.setEllipsize(TextUtils.TruncateAt.END);
        this.cI.setPadding(this.aw.n(12), this.aw.n(1), this.aw.n(1), this.aw.n(12));
        this.cI.setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
        this.aU.setId(bF);
        this.aU.setStarsPadding(this.aw.n(4));
        this.aU.setStarSize(this.aw.n(eo.cX));
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams2.gravity = 1;
        this.aU.setLayoutParams(layoutParams2);
        this.cn.setId(bE);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams3.topMargin = this.aw.n(4);
        layoutParams3.rightMargin = this.aw.n(4);
        this.cn.setLayoutParams(layoutParams3);
        bv bvVar = this.cG;
        if (bvVar != null) {
            addView(bvVar);
        }
        LinearLayout linearLayout = this.cJ;
        if (linearLayout != null) {
            addView(linearLayout);
        }
        LinearLayout linearLayout2 = this.cJ;
        TextView textView = this.cH;
        if (textView != null) {
            linearLayout2.addView(textView);
        }
        LinearLayout linearLayout3 = this.cJ;
        TextView textView2 = this.cI;
        if (textView2 != null) {
            linearLayout3.addView(textView2);
        }
        LinearLayout linearLayout4 = this.cJ;
        ca caVar = this.aU;
        if (caVar != null) {
            linearLayout4.addView(caVar);
        }
        LinearLayout linearLayout5 = this.cJ;
        TextView textView3 = this.cn;
        if (textView3 != null) {
            linearLayout5.addView(textView3);
        }
        LinearLayout linearLayout6 = this.cJ;
        Button button = this.bL;
        if (button != null) {
            linearLayout6.addView(button);
        }
    }

    @NonNull
    public Button safedk_ek_getCtaButtonView_aff2c005ce4e961fdc2c87f59a717fdc() {
        return this.bL;
    }

    @NonNull
    public TextView safedk_ek_getDescriptionTextView_4640e4820a93f35c9bc2f9e89b1ad80f() {
        return this.cI;
    }

    @NonNull
    public TextView safedk_ek_getDomainTextView_c769f7a0dd641a9cbad037a34c9427e6() {
        return this.cn;
    }

    @NonNull
    public bv safedk_ek_getCacheImageView_6e28708f583ab29949f55d20e42d7741() {
        return this.cG;
    }

    @NonNull
    public ca safedk_ek_getRatingView_21ffd29a87b78f3486fb1402093fc016() {
        return this.aU;
    }

    @NonNull
    public TextView safedk_ek_getTitleTextView_d60dfa6798122c39142ee70c82910911() {
        return this.cH;
    }

    @SuppressLint({"ClickableViewAccessibility"})
    public void safedk_ek_a_ce3c2c2a161275f5282de5229673ac06(View.OnClickListener p0, af p1) {
        this.be = p0;
        if (p0 == null || p1 == null) {
            super.setOnClickListener(null);
            this.bL.setOnClickListener(null);
            return;
        }
        if (p1.cE) {
            super.setOnClickListener(p0);
            cm.a(this.cJ, 0, -3806472, -3355444, this.aw.n(1), 0);
            cm.a(this, 0, -3806472);
            this.bL.setOnClickListener(p0);
            this.cG.setOnTouchListener(this);
            this.aX.put(this.cG, Boolean.TRUE);
            return;
        }
        setOnTouchListener(this);
        this.cJ.setOnTouchListener(this);
        this.cG.setOnTouchListener(this);
        this.cH.setOnTouchListener(this);
        this.cI.setOnTouchListener(this);
        this.aU.setOnTouchListener(this);
        this.cn.setOnTouchListener(this);
        this.aX.put(this.cG, Boolean.valueOf(p1.cv));
        this.aX.put(this, Boolean.valueOf(p1.cD));
        this.aX.put(this.cJ, Boolean.valueOf(p1.cD));
        this.aX.put(this.cH, Boolean.valueOf(p1.cs));
        this.aX.put(this.cI, Boolean.valueOf(p1.ct));
        this.aX.put(this.aU, Boolean.valueOf(p1.cw));
        this.aX.put(this.cn, Boolean.valueOf(p1.cB));
        if (p1.cy) {
            this.bL.setOnClickListener(this.be);
        } else {
            this.bL.setOnClickListener(null);
            this.bL.setEnabled(false);
        }
    }

    public boolean safedk_ek_onTouch_220ee1c0591614bddbeeb35b1acaa5e7(View p0, MotionEvent p1) {
        if (!this.aX.containsKey(p0)) {
            return false;
        }
        if (!this.aX.get(p0).booleanValue()) {
            return true;
        }
        p0.setClickable(true);
        switch (p1.getAction()) {
            case 0:
                setBackgroundColor(-3806472);
                break;
            case 1:
                setBackgroundColor(0);
                if (this.be != null) {
                    this.be.onClick(p0);
                }
                setBackgroundColor(0);
                break;
            case 3:
                setBackgroundColor(0);
                break;
        }
        return true;
    }
}
