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
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.safedk.android.SafeDK;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.util.HashMap;

/* JADX INFO: compiled from: CardVerticalView.java */
/* JADX INFO: loaded from: classes4.dex */
public final class el extends RelativeLayout implements View.OnTouchListener {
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
    private final RelativeLayout cK;

    @NonNull
    private final TextView cn;

    static {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/el;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/el;-><clinit>()V");
            safedk_el_clinit_4739444ea81811fdbf83068ed41d3428();
            startTimeStats.stopMeasure("Lcom/my/target/el;-><clinit>()V");
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public el(@NonNull Context context) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/el;-><init>(Landroid/content/Context;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, startTimeStats);
        startTimeStats.stopMeasure("Lcom/my/target/el;-><init>(Landroid/content/Context;)V");
    }

    @SuppressLint({"ClickableViewAccessibility"})
    public final void a(@Nullable View.OnClickListener onClickListener, @Nullable af afVar) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/el;->a(Landroid/view/View$OnClickListener;Lcom/my/target/af;)V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/el;->a(Landroid/view/View$OnClickListener;Lcom/my/target/af;)V");
            safedk_el_a_1953ea2d41a4c82ee9ae9a506d76ded0(onClickListener, afVar);
            startTimeStats.stopMeasure("Lcom/my/target/el;->a(Landroid/view/View$OnClickListener;Lcom/my/target/af;)V");
        }
    }

    @NonNull
    public final bv getCacheImageView() {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/el;->getCacheImageView()Lcom/my/target/bv;");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            return (bv) DexBridge.generateEmptyObject("Lcom/my/target/bv;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.my.target", "Lcom/my/target/el;->getCacheImageView()Lcom/my/target/bv;");
        bv bvVarSafedk_el_getCacheImageView_34af27494c65bdbd5e79c483d10246a7 = safedk_el_getCacheImageView_34af27494c65bdbd5e79c483d10246a7();
        startTimeStats.stopMeasure("Lcom/my/target/el;->getCacheImageView()Lcom/my/target/bv;");
        return bvVarSafedk_el_getCacheImageView_34af27494c65bdbd5e79c483d10246a7;
    }

    @NonNull
    public final Button getCtaButtonView() {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/el;->getCtaButtonView()Landroid/widget/Button;");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            return new Button(SafeDK.getInstance().getApplicationContext());
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.my.target", "Lcom/my/target/el;->getCtaButtonView()Landroid/widget/Button;");
        Button buttonSafedk_el_getCtaButtonView_999c0e22273348fb53a720afdec964ad = safedk_el_getCtaButtonView_999c0e22273348fb53a720afdec964ad();
        startTimeStats.stopMeasure("Lcom/my/target/el;->getCtaButtonView()Landroid/widget/Button;");
        return buttonSafedk_el_getCtaButtonView_999c0e22273348fb53a720afdec964ad;
    }

    @NonNull
    public final TextView getDescriptionTextView() {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/el;->getDescriptionTextView()Landroid/widget/TextView;");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            return new TextView(SafeDK.getInstance().getApplicationContext());
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.my.target", "Lcom/my/target/el;->getDescriptionTextView()Landroid/widget/TextView;");
        TextView textViewSafedk_el_getDescriptionTextView_a2ec970e25f4766450ba13a3a0ccd66d = safedk_el_getDescriptionTextView_a2ec970e25f4766450ba13a3a0ccd66d();
        startTimeStats.stopMeasure("Lcom/my/target/el;->getDescriptionTextView()Landroid/widget/TextView;");
        return textViewSafedk_el_getDescriptionTextView_a2ec970e25f4766450ba13a3a0ccd66d;
    }

    @NonNull
    public final TextView getDomainTextView() {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/el;->getDomainTextView()Landroid/widget/TextView;");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            return new TextView(SafeDK.getInstance().getApplicationContext());
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.my.target", "Lcom/my/target/el;->getDomainTextView()Landroid/widget/TextView;");
        TextView textViewSafedk_el_getDomainTextView_404068afb8a7e85b6329c7eaa3b8646c = safedk_el_getDomainTextView_404068afb8a7e85b6329c7eaa3b8646c();
        startTimeStats.stopMeasure("Lcom/my/target/el;->getDomainTextView()Landroid/widget/TextView;");
        return textViewSafedk_el_getDomainTextView_404068afb8a7e85b6329c7eaa3b8646c;
    }

    @NonNull
    public final ca getRatingView() {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/el;->getRatingView()Lcom/my/target/ca;");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            return (ca) DexBridge.generateEmptyObject("Lcom/my/target/ca;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.my.target", "Lcom/my/target/el;->getRatingView()Lcom/my/target/ca;");
        ca caVarSafedk_el_getRatingView_b75db0cbdcbc08fa7f36b0be31dd010a = safedk_el_getRatingView_b75db0cbdcbc08fa7f36b0be31dd010a();
        startTimeStats.stopMeasure("Lcom/my/target/el;->getRatingView()Lcom/my/target/ca;");
        return caVarSafedk_el_getRatingView_b75db0cbdcbc08fa7f36b0be31dd010a;
    }

    @NonNull
    public final TextView getTitleTextView() {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/el;->getTitleTextView()Landroid/widget/TextView;");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            return new TextView(SafeDK.getInstance().getApplicationContext());
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.my.target", "Lcom/my/target/el;->getTitleTextView()Landroid/widget/TextView;");
        TextView textViewSafedk_el_getTitleTextView_a63d6100a39d2fd190a3ef610fed5f2a = safedk_el_getTitleTextView_a63d6100a39d2fd190a3ef610fed5f2a();
        startTimeStats.stopMeasure("Lcom/my/target/el;->getTitleTextView()Landroid/widget/TextView;");
        return textViewSafedk_el_getTitleTextView_a63d6100a39d2fd190a3ef610fed5f2a;
    }

    @Override // android.widget.RelativeLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (DexBridge.isSDKEnabled("com.my.target")) {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        } else {
            setMeasuredDimension(0, 0);
        }
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View v, MotionEvent event) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/el;->onTouch(Landroid/view/View;Landroid/view/MotionEvent;)Z");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.my.target", "Lcom/my/target/el;->onTouch(Landroid/view/View;Landroid/view/MotionEvent;)Z");
        boolean zSafedk_el_onTouch_ae8405f70c769311d7a972d71ad98445 = safedk_el_onTouch_ae8405f70c769311d7a972d71ad98445(v, event);
        startTimeStats.stopMeasure("Lcom/my/target/el;->onTouch(Landroid/view/View;Landroid/view/MotionEvent;)Z");
        return zSafedk_el_onTouch_ae8405f70c769311d7a972d71ad98445;
    }

    static void safedk_el_clinit_4739444ea81811fdbf83068ed41d3428() {
        bC = cm.bE();
        bf = cm.bE();
        az = cm.bE();
        bD = cm.bE();
        bF = cm.bE();
        bE = cm.bE();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private el(Context p1, StartTimeStats p2) {
        super(p1);
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/el;-><init>(Landroid/content/Context;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.my.target|Lcom/my/target/el;-><init>(Landroid/content/Context;)V")) {
            return;
        }
        super(p1);
        this.aX = new HashMap<>();
        this.aw = cm.x(p1);
        this.cG = new bv(p1);
        this.cH = new TextView(p1);
        this.cI = new TextView(p1);
        this.bL = new Button(p1);
        this.aU = new ca(p1);
        this.cn = new TextView(p1);
        this.cK = new RelativeLayout(p1);
        cm.a(this, 0, 0, -3355444, this.aw.n(1), 0);
        setPadding(this.aw.n(1), this.aw.n(1), this.aw.n(1), this.aw.n(1));
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
        layoutParams.addRule(3, bf);
        this.cK.setLayoutParams(layoutParams);
        this.cG.setLayoutParams(new RelativeLayout.LayoutParams(-1, -2));
        this.cG.setId(bf);
        this.bL.setId(bC);
        this.bL.setPadding(this.aw.n(15), this.aw.n(10), this.aw.n(15), this.aw.n(10));
        this.bL.setMinimumWidth(this.aw.n(100));
        this.bL.setTransformationMethod(null);
        this.bL.setSingleLine();
        this.bL.setTextSize(18.0f);
        this.bL.setEllipsize(TextUtils.TruncateAt.END);
        if (Build.VERSION.SDK_INT >= 21) {
            this.bL.setElevation(this.aw.n(2));
        }
        cm.a(this.bL, -16733198, -16746839, this.aw.n(2));
        this.bL.setTextColor(-1);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams2.addRule(12, -1);
        layoutParams2.addRule(14, -1);
        layoutParams2.setMargins(this.aw.n(12), this.aw.n(12), this.aw.n(12), this.aw.n(12));
        this.bL.setLayoutParams(layoutParams2);
        this.cH.setId(az);
        this.cH.setTextSize(18.0f);
        this.cH.setTextColor(-16777216);
        this.cH.setTypeface(null, 1);
        this.cH.setMaxLines(2);
        this.cH.setEllipsize(TextUtils.TruncateAt.END);
        this.cH.setPadding(this.aw.n(12), this.aw.n(6), this.aw.n(1), this.aw.n(1));
        this.cH.setLayoutParams(new RelativeLayout.LayoutParams(-2, -2));
        FrameLayout frameLayout = new FrameLayout(getContext());
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams3.addRule(3, az);
        layoutParams3.addRule(2, bF);
        frameLayout.setLayoutParams(layoutParams3);
        this.cI.setId(bD);
        this.cI.setTextColor(-7829368);
        this.cI.setMaxLines(2);
        this.cI.setTextSize(18.0f);
        this.cI.setEllipsize(TextUtils.TruncateAt.END);
        this.cI.setPadding(this.aw.n(12), this.aw.n(1), this.aw.n(1), this.aw.n(12));
        this.cI.setLayoutParams(new RelativeLayout.LayoutParams(-2, -2));
        this.aU.setId(bF);
        this.aU.setStarSize(this.aw.n(18));
        this.aU.setStarsPadding(this.aw.n(4));
        RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams4.addRule(2, bC);
        layoutParams4.addRule(14, -1);
        this.aU.setLayoutParams(layoutParams4);
        this.cn.setId(bE);
        RelativeLayout.LayoutParams layoutParams5 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams5.topMargin = this.aw.n(4);
        layoutParams5.rightMargin = this.aw.n(4);
        layoutParams5.addRule(2, bC);
        layoutParams5.addRule(14, -1);
        this.cn.setLayoutParams(layoutParams5);
        bv bvVar = this.cG;
        if (bvVar != null) {
            addView(bvVar);
        }
        RelativeLayout relativeLayout = this.cK;
        if (relativeLayout != null) {
            addView(relativeLayout);
        }
        RelativeLayout relativeLayout2 = this.cK;
        TextView textView = this.cH;
        if (textView != null) {
            relativeLayout2.addView(textView);
        }
        TextView textView2 = this.cI;
        if (textView2 != null) {
            frameLayout.addView(textView2);
        }
        RelativeLayout relativeLayout3 = this.cK;
        if (frameLayout != null) {
            relativeLayout3.addView(frameLayout);
        }
        RelativeLayout relativeLayout4 = this.cK;
        Button button = this.bL;
        if (button != null) {
            relativeLayout4.addView(button);
        }
        RelativeLayout relativeLayout5 = this.cK;
        ca caVar = this.aU;
        if (caVar != null) {
            relativeLayout5.addView(caVar);
        }
        RelativeLayout relativeLayout6 = this.cK;
        TextView textView3 = this.cn;
        if (textView3 != null) {
            relativeLayout6.addView(textView3);
        }
    }

    @NonNull
    public Button safedk_el_getCtaButtonView_999c0e22273348fb53a720afdec964ad() {
        return this.bL;
    }

    @NonNull
    public TextView safedk_el_getDescriptionTextView_a2ec970e25f4766450ba13a3a0ccd66d() {
        return this.cI;
    }

    @NonNull
    public TextView safedk_el_getDomainTextView_404068afb8a7e85b6329c7eaa3b8646c() {
        return this.cn;
    }

    @NonNull
    public bv safedk_el_getCacheImageView_34af27494c65bdbd5e79c483d10246a7() {
        return this.cG;
    }

    @NonNull
    public ca safedk_el_getRatingView_b75db0cbdcbc08fa7f36b0be31dd010a() {
        return this.aU;
    }

    @NonNull
    public TextView safedk_el_getTitleTextView_a63d6100a39d2fd190a3ef610fed5f2a() {
        return this.cH;
    }

    @SuppressLint({"ClickableViewAccessibility"})
    public void safedk_el_a_1953ea2d41a4c82ee9ae9a506d76ded0(View.OnClickListener p0, af p1) {
        this.be = p0;
        if (p0 == null || p1 == null) {
            super.setOnClickListener(null);
            this.bL.setOnClickListener(null);
            return;
        }
        setOnTouchListener(this);
        this.cK.setOnTouchListener(this);
        this.cG.setOnTouchListener(this);
        this.cH.setOnTouchListener(this);
        this.cI.setOnTouchListener(this);
        this.aU.setOnTouchListener(this);
        this.cn.setOnTouchListener(this);
        this.bL.setOnTouchListener(this);
        this.aX.put(this.cG, Boolean.valueOf(p1.cv || p1.cE));
        this.aX.put(this, Boolean.valueOf(p1.cD || p1.cE));
        this.aX.put(this.cK, Boolean.valueOf(p1.cD || p1.cE));
        this.aX.put(this.cH, Boolean.valueOf(p1.cs || p1.cE));
        this.aX.put(this.cI, Boolean.valueOf(p1.ct || p1.cE));
        this.aX.put(this.aU, Boolean.valueOf(p1.cw || p1.cE));
        this.aX.put(this.cn, Boolean.valueOf(p1.cB || p1.cE));
        this.aX.put(this.bL, Boolean.valueOf(p1.cy || p1.cE));
    }

    public boolean safedk_el_onTouch_ae8405f70c769311d7a972d71ad98445(View p0, MotionEvent p1) {
        if (!this.aX.containsKey(p0)) {
            return false;
        }
        boolean zBooleanValue = this.aX.get(p0).booleanValue();
        p0.setClickable(zBooleanValue);
        switch (p1.getAction()) {
            case 0:
                if (zBooleanValue) {
                    if (p0 == this.bL) {
                        this.bL.setPressed(true);
                    } else {
                        setBackgroundColor(-3806472);
                    }
                }
                break;
            case 1:
                if (this.be != null) {
                    this.be.onClick(p0);
                }
                if (zBooleanValue) {
                    if (p0 == this.bL) {
                        this.bL.setPressed(false);
                    } else {
                        cm.a(this, 0, 0, -3355444, this.aw.n(1), 0);
                    }
                }
                break;
            case 3:
                if (zBooleanValue) {
                    if (p0 == this.bL) {
                        this.bL.setPressed(false);
                    } else {
                        cm.a(this, 0, 0, -3355444, this.aw.n(1), 0);
                    }
                }
                break;
        }
        return true;
    }
}
