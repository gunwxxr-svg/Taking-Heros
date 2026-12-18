package com.my.target;

import android.annotation.SuppressLint;
import android.content.Context;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.safedk.android.SafeDK;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.util.HashMap;

/* JADX INFO: compiled from: CardHorizontalView.java */
/* JADX INFO: loaded from: classes4.dex */
public final class ej extends RelativeLayout implements View.OnTouchListener {
    private static final int bD = 0;
    private static final int bf = 0;

    @NonNull
    private final HashMap<View, Boolean> aX;

    @NonNull
    private final cm aw;

    @Nullable
    private View.OnClickListener be;

    @NonNull
    private final bx cE;

    @NonNull
    private final FrameLayout cF;

    @NonNull
    private final TextView ch;

    static {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/ej;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/ej;-><clinit>()V");
            safedk_ej_clinit_a0223964cbadb890b8083be03235673f();
            startTimeStats.stopMeasure("Lcom/my/target/ej;-><clinit>()V");
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public ej(@NonNull Context context) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/ej;-><init>(Landroid/content/Context;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, startTimeStats);
        startTimeStats.stopMeasure("Lcom/my/target/ej;-><init>(Landroid/content/Context;)V");
    }

    @SuppressLint({"ClickableViewAccessibility"})
    public final void a(@Nullable View.OnClickListener onClickListener, @Nullable af afVar) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/ej;->a(Landroid/view/View$OnClickListener;Lcom/my/target/af;)V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/ej;->a(Landroid/view/View$OnClickListener;Lcom/my/target/af;)V");
            safedk_ej_a_97a62cf87972f652ea7de6aa1f573a69(onClickListener, afVar);
            startTimeStats.stopMeasure("Lcom/my/target/ej;->a(Landroid/view/View$OnClickListener;Lcom/my/target/af;)V");
        }
    }

    @NonNull
    public final bx getImageView() {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/ej;->getImageView()Lcom/my/target/bx;");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            return (bx) DexBridge.generateEmptyObject("Lcom/my/target/bx;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.my.target", "Lcom/my/target/ej;->getImageView()Lcom/my/target/bx;");
        bx bxVarSafedk_ej_getImageView_f2cf515e47c2ea58d3d2e986811a99e6 = safedk_ej_getImageView_f2cf515e47c2ea58d3d2e986811a99e6();
        startTimeStats.stopMeasure("Lcom/my/target/ej;->getImageView()Lcom/my/target/bx;");
        return bxVarSafedk_ej_getImageView_f2cf515e47c2ea58d3d2e986811a99e6;
    }

    @NonNull
    public final TextView getTitleTextView() {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/ej;->getTitleTextView()Landroid/widget/TextView;");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            return new TextView(SafeDK.getInstance().getApplicationContext());
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.my.target", "Lcom/my/target/ej;->getTitleTextView()Landroid/widget/TextView;");
        TextView textViewSafedk_ej_getTitleTextView_4dca79524aa0e1a96b1548db4cc4602e = safedk_ej_getTitleTextView_4dca79524aa0e1a96b1548db4cc4602e();
        startTimeStats.stopMeasure("Lcom/my/target/ej;->getTitleTextView()Landroid/widget/TextView;");
        return textViewSafedk_ej_getTitleTextView_4dca79524aa0e1a96b1548db4cc4602e;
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
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/ej;->onTouch(Landroid/view/View;Landroid/view/MotionEvent;)Z");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.my.target", "Lcom/my/target/ej;->onTouch(Landroid/view/View;Landroid/view/MotionEvent;)Z");
        boolean zSafedk_ej_onTouch_39e474093240039578b1eeaa09920ab2 = safedk_ej_onTouch_39e474093240039578b1eeaa09920ab2(v, event);
        startTimeStats.stopMeasure("Lcom/my/target/ej;->onTouch(Landroid/view/View;Landroid/view/MotionEvent;)Z");
        return zSafedk_ej_onTouch_39e474093240039578b1eeaa09920ab2;
    }

    static void safedk_ej_clinit_a0223964cbadb890b8083be03235673f() {
        bf = cm.bE();
        bD = cm.bE();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private ej(Context p1, StartTimeStats p2) {
        super(p1);
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/ej;-><init>(Landroid/content/Context;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.my.target|Lcom/my/target/ej;-><init>(Landroid/content/Context;)V")) {
            return;
        }
        super(p1);
        this.aX = new HashMap<>();
        this.aw = cm.x(p1);
        this.cE = new bx(p1);
        this.cF = new FrameLayout(p1);
        this.ch = new TextView(p1);
        this.cE.setId(bf);
        this.ch.setId(bD);
        this.ch.setTextColor(-16777216);
        this.ch.setLines(2);
        this.ch.setTextSize(18.0f);
        this.ch.setEllipsize(TextUtils.TruncateAt.END);
        this.ch.setPadding(this.aw.n(12), this.aw.n(1), this.aw.n(1), this.aw.n(12));
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.topMargin = this.aw.n(2);
        layoutParams.addRule(12, -1);
        this.ch.setLayoutParams(layoutParams);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-1, -1);
        layoutParams2.addRule(2, bD);
        TextView textView = this.ch;
        if (textView != null) {
            addView(textView);
        }
        this.cF.setLayoutParams(layoutParams2);
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(-1, -1);
        layoutParams3.gravity = 17;
        FrameLayout frameLayout = this.cF;
        bx bxVar = this.cE;
        if (bxVar != null) {
            frameLayout.addView(bxVar, layoutParams3);
        }
        FrameLayout frameLayout2 = this.cF;
        if (frameLayout2 != null) {
            addView(frameLayout2);
        }
    }

    @NonNull
    public TextView safedk_ej_getTitleTextView_4dca79524aa0e1a96b1548db4cc4602e() {
        return this.ch;
    }

    @NonNull
    public bx safedk_ej_getImageView_f2cf515e47c2ea58d3d2e986811a99e6() {
        return this.cE;
    }

    @SuppressLint({"ClickableViewAccessibility"})
    public void safedk_ej_a_97a62cf87972f652ea7de6aa1f573a69(View.OnClickListener p0, af p1) {
        this.be = p0;
        if (p0 == null || p1 == null) {
            super.setOnClickListener(null);
            return;
        }
        setOnTouchListener(this);
        this.cE.setOnTouchListener(this);
        this.ch.setOnTouchListener(this);
        this.aX.put(this.cE, Boolean.valueOf(p1.cv || p1.cE));
        this.aX.put(this, Boolean.valueOf(p1.cD || p1.cE));
        this.aX.put(this.ch, Boolean.valueOf(p1.cs || p1.cE));
    }

    public boolean safedk_ej_onTouch_39e474093240039578b1eeaa09920ab2(View p0, MotionEvent p1) {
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
