package com.my.target;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Build;
import android.support.annotation.NonNull;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.widget.Button;
import android.widget.RelativeLayout;
import com.my.target.nativeads.views.MediaAdView;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: compiled from: VerticalView.java */
/* JADX INFO: loaded from: classes4.dex */
@SuppressLint({"ViewConstructor"})
public final class eh extends RelativeLayout {
    private static final int bC = 0;
    private static final int bZ = 0;
    private static final int ca = 0;
    private static final int cb = 0;
    private final boolean aW;

    @NonNull
    private final bu av;

    @NonNull
    private final cm aw;

    @NonNull
    private final Button bL;

    @NonNull
    private final ea cc;

    @NonNull
    private final ec cd;

    static {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/eh;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/eh;-><clinit>()V");
            safedk_eh_clinit_553018ae224a359f5d2893a224772742();
            startTimeStats.stopMeasure("Lcom/my/target/eh;-><clinit>()V");
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public eh(@NonNull Context context, @NonNull cm cmVar, boolean z) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/eh;-><init>(Landroid/content/Context;Lcom/my/target/cm;Z)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, cmVar, z, startTimeStats);
        startTimeStats.stopMeasure("Lcom/my/target/eh;-><init>(Landroid/content/Context;Lcom/my/target/cm;Z)V");
    }

    static /* synthetic */ ea a(eh ehVar) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/eh;->a(Lcom/my/target/eh;)Lcom/my/target/ea;");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            return (ea) DexBridge.generateEmptyObject("Lcom/my/target/ea;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.my.target", "Lcom/my/target/eh;->a(Lcom/my/target/eh;)Lcom/my/target/ea;");
        ea eaVarSafedk_eh_a_188cc5e05690d09ec2f65865fbc3174c = safedk_eh_a_188cc5e05690d09ec2f65865fbc3174c(ehVar);
        startTimeStats.stopMeasure("Lcom/my/target/eh;->a(Lcom/my/target/eh;)Lcom/my/target/ea;");
        return eaVarSafedk_eh_a_188cc5e05690d09ec2f65865fbc3174c;
    }

    @SuppressLint({"ClickableViewAccessibility"})
    public final void a(@NonNull af afVar, @NonNull View.OnClickListener onClickListener) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/eh;->a(Lcom/my/target/af;Landroid/view/View$OnClickListener;)V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/eh;->a(Lcom/my/target/af;Landroid/view/View$OnClickListener;)V");
            safedk_eh_a_cf01dcd72225dc7b66a02a3b270a9250(afVar, onClickListener);
            startTimeStats.stopMeasure("Lcom/my/target/eh;->a(Lcom/my/target/af;Landroid/view/View$OnClickListener;)V");
        }
    }

    public final void c(int i, int i2) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/eh;->c(II)V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/eh;->c(II)V");
            safedk_eh_c_79777c0be48ad58db82d397a7b7704a0(i, i2);
            startTimeStats.stopMeasure("Lcom/my/target/eh;->c(II)V");
        }
    }

    @Override // android.widget.RelativeLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (DexBridge.isSDKEnabled("com.my.target")) {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        } else {
            setMeasuredDimension(0, 0);
        }
    }

    public final void setBanner(@NonNull com.my.target.core.models.banners.h banner) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/eh;->setBanner(Lcom/my/target/core/models/banners/h;)V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/eh;->setBanner(Lcom/my/target/core/models/banners/h;)V");
            safedk_eh_setBanner_4d7f5f8a1504c49c094d2f5d5d136cbc(banner);
            startTimeStats.stopMeasure("Lcom/my/target/eh;->setBanner(Lcom/my/target/core/models/banners/h;)V");
        }
    }

    static ea safedk_eh_a_188cc5e05690d09ec2f65865fbc3174c(eh p0) {
        return p0.cc;
    }

    static void safedk_eh_clinit_553018ae224a359f5d2893a224772742() {
        bZ = cm.bE();
        ca = cm.bE();
        bC = cm.bE();
        cb = cm.bE();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private eh(Context p1, cm p2, boolean p3, StartTimeStats p4) {
        super(p1);
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/eh;-><init>(Landroid/content/Context;Lcom/my/target/cm;Z)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.my.target|Lcom/my/target/eh;-><init>(Landroid/content/Context;Lcom/my/target/cm;Z)V")) {
            return;
        }
        super(p1);
        this.aw = p2;
        this.aW = p3;
        this.cd = new ec(p1, p2, p3);
        cm.a(this.cd, "footer_layout");
        this.cc = new ea(p1, p2, p3);
        cm.a(this.cc, "body_layout");
        this.bL = new Button(p1);
        cm.a(this.bL, "cta_button");
        this.av = new bu(p1);
        cm.a(this.av, "age_bordering");
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0181  */
    public void safedk_eh_c_79777c0be48ad58db82d397a7b7704a0(int p0, int p1) {
        int iN;
        boolean z = p0 + p1 < 1280;
        int iMax = Math.max(p1, p0) / 8;
        this.cc.e(z);
        this.cd.H();
        View view = new View(getContext());
        view.setBackgroundColor(-5592406);
        view.setLayoutParams(new RelativeLayout.LayoutParams(-1, 1));
        this.cd.setId(ca);
        this.cd.a(iMax, z);
        this.bL.setId(bC);
        this.bL.setPadding(this.aw.n(15), 0, this.aw.n(15), 0);
        this.bL.setMinimumWidth(this.aw.n(100));
        this.bL.setTransformationMethod(null);
        this.bL.setSingleLine();
        this.bL.setEllipsize(TextUtils.TruncateAt.END);
        this.av.setId(bZ);
        this.av.c(1, -7829368);
        this.av.setPadding(this.aw.n(2), 0, 0, 0);
        this.av.setTextColor(MediaAdView.COLOR_PLACEHOLDER_GRAY);
        this.av.setMaxEms(5);
        this.av.a(1, MediaAdView.COLOR_PLACEHOLDER_GRAY, this.aw.n(3));
        this.av.setBackgroundColor(1711276032);
        this.cc.setId(cb);
        this.cc.setOrientation(1);
        this.cc.setGravity(14);
        if (z) {
            this.cc.setPadding(this.aw.n(4), this.aw.n(4), this.aw.n(4), this.aw.n(4));
        } else {
            this.cc.setPadding(this.aw.n(16), this.aw.n(16), this.aw.n(16), this.aw.n(16));
        }
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
        layoutParams.addRule(2, ca);
        this.cc.setLayoutParams(layoutParams);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams2.setMargins(this.aw.n(16), this.aw.n(16), this.aw.n(16), this.aw.n(4));
        if (Build.VERSION.SDK_INT >= 17) {
            layoutParams2.addRule(21, -1);
        } else {
            layoutParams2.addRule(11, -1);
        }
        this.av.setLayoutParams(layoutParams2);
        if (this.aW) {
            iN = this.aw.n(64);
        } else {
            iN = this.aw.n(52);
        }
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-2, iN);
        layoutParams3.addRule(14, -1);
        layoutParams3.addRule(8, cb);
        if (z) {
            layoutParams3.bottomMargin = (-this.aw.n(52)) - this.aw.n(4);
        } else {
            layoutParams3.bottomMargin = (-this.aw.n(52)) / 2;
        }
        this.bL.setLayoutParams(layoutParams3);
        RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams(-1, iMax);
        layoutParams4.addRule(12, -1);
        this.cd.setLayoutParams(layoutParams4);
        ea eaVar = this.cc;
        if (eaVar != null) {
            addView(eaVar);
            if (view != null) {
                addView(view);
            }
        } else {
            addView(view);
        }
        bu buVar = this.av;
        if (buVar != null) {
            addView(buVar);
        }
        ec ecVar = this.cd;
        if (ecVar != null) {
            addView(ecVar);
        }
        Button button = this.bL;
        if (button != null) {
            addView(button);
        }
        setClickable(true);
        if (this.aW) {
            this.bL.setTextSize(2, 32.0f);
        } else {
            this.bL.setTextSize(2, 22.0f);
        }
    }

    public void safedk_eh_setBanner_4d7f5f8a1504c49c094d2f5d5d136cbc(com.my.target.core.models.banners.h p0) {
        this.cc.setBanner(p0);
        this.cd.setBanner(p0);
        this.bL.setText(p0.getCtaText());
        this.cd.setBackgroundColor(p0.getFooterColor());
        if (TextUtils.isEmpty(p0.getAgeRestrictions())) {
            this.av.setVisibility(8);
        } else {
            this.av.setText(p0.getAgeRestrictions());
        }
        int ctaButtonColor = p0.getCtaButtonColor();
        int ctaButtonTouchColor = p0.getCtaButtonTouchColor();
        int ctaButtonTextColor = p0.getCtaButtonTextColor();
        cm.a(this.bL, ctaButtonColor, ctaButtonTouchColor, this.aw.n(2));
        this.bL.setTextColor(ctaButtonTextColor);
    }

    @SuppressLint({"ClickableViewAccessibility"})
    public void safedk_eh_a_cf01dcd72225dc7b66a02a3b270a9250(final af p0, final View.OnClickListener p1) {
        this.cc.a(p0, p1);
        if (p0.cE) {
            this.bL.setOnClickListener(p1);
            return;
        }
        if (p0.cy) {
            this.bL.setOnClickListener(p1);
            this.bL.setEnabled(true);
        } else {
            this.bL.setOnClickListener(null);
            this.bL.setEnabled(false);
        }
        this.av.setOnTouchListener(new View.OnTouchListener() { // from class: com.my.target.eh.1
            /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View v, MotionEvent event) {
                if (p0.cz) {
                    switch (event.getAction()) {
                        case 0:
                            eh.a(eh.this).setBackgroundColor(-3806472);
                            break;
                        case 1:
                            eh.a(eh.this).setBackgroundColor(-1);
                            p1.onClick(v);
                            break;
                        case 3:
                            eh.this.setBackgroundColor(-1);
                            break;
                    }
                }
                return true;
            }
        });
    }
}
