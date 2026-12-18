package com.my.target;

import android.content.Context;
import android.support.annotation.NonNull;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.safedk.android.SafeDK;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: compiled from: TextViewWithAgeView.java */
/* JADX INFO: loaded from: classes4.dex */
public final class dy extends ViewGroup {
    private static final int aA = 0;
    private static final int az = 0;

    @NonNull
    private final TextView aB;

    @NonNull
    private final bu aC;
    private final int aD;
    private final int aE;

    @NonNull
    private final cm aw;

    static {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/dy;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/dy;-><clinit>()V");
            safedk_dy_clinit_27eb378639b119ccc505f15580fc0bfa();
            startTimeStats.stopMeasure("Lcom/my/target/dy;-><clinit>()V");
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public dy(@NonNull Context context) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/dy;-><init>(Landroid/content/Context;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, startTimeStats);
        startTimeStats.stopMeasure("Lcom/my/target/dy;-><init>(Landroid/content/Context;)V");
    }

    @NonNull
    public final TextView getLeftText() {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/dy;->getLeftText()Landroid/widget/TextView;");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            return new TextView(SafeDK.getInstance().getApplicationContext());
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.my.target", "Lcom/my/target/dy;->getLeftText()Landroid/widget/TextView;");
        TextView textViewSafedk_dy_getLeftText_28f7fb2a99a09888650dc2102feb859b = safedk_dy_getLeftText_28f7fb2a99a09888650dc2102feb859b();
        startTimeStats.stopMeasure("Lcom/my/target/dy;->getLeftText()Landroid/widget/TextView;");
        return textViewSafedk_dy_getLeftText_28f7fb2a99a09888650dc2102feb859b;
    }

    @NonNull
    public final bu getRightBorderedView() {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/dy;->getRightBorderedView()Lcom/my/target/bu;");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            return (bu) DexBridge.generateEmptyObject("Lcom/my/target/bu;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.my.target", "Lcom/my/target/dy;->getRightBorderedView()Lcom/my/target/bu;");
        bu buVarSafedk_dy_getRightBorderedView_73a79ed6ebd1a70b0536842406c537d8 = safedk_dy_getRightBorderedView_73a79ed6ebd1a70b0536842406c537d8();
        startTimeStats.stopMeasure("Lcom/my/target/dy;->getRightBorderedView()Lcom/my/target/bu;");
        return buVarSafedk_dy_getRightBorderedView_73a79ed6ebd1a70b0536842406c537d8;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/dy;->onLayout(ZIIII)V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/dy;->onLayout(ZIIII)V");
            safedk_dy_onLayout_a267ed9413d7c2ce6a0eea9b4637ed72(z, i, i2, i3, i4);
            startTimeStats.stopMeasure("Lcom/my/target/dy;->onLayout(ZIIII)V");
        }
    }

    @Override // android.view.View
    protected final void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/dy;->onMeasure(II)V");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
            setMeasuredDimension(0, 0);
        } else {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/dy;->onMeasure(II)V");
            safedk_dy_onMeasure_c462f9718a1a8a9656a0f6e278b221bb(widthMeasureSpec, heightMeasureSpec);
            startTimeStats.stopMeasure("Lcom/my/target/dy;->onMeasure(II)V");
        }
    }

    static void safedk_dy_clinit_27eb378639b119ccc505f15580fc0bfa() {
        az = cm.bE();
        aA = cm.bE();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private dy(Context p1, StartTimeStats p2) {
        super(p1);
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/dy;-><init>(Landroid/content/Context;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.my.target|Lcom/my/target/dy;-><init>(Landroid/content/Context;)V")) {
            return;
        }
        super(p1);
        this.aw = cm.x(p1);
        this.aB = new TextView(p1);
        this.aC = new bu(p1);
        this.aB.setId(az);
        this.aC.setId(aA);
        this.aC.setLines(1);
        this.aB.setTextSize(2, 18.0f);
        this.aB.setEllipsize(TextUtils.TruncateAt.END);
        this.aB.setMaxLines(1);
        this.aB.setTextColor(-1);
        this.aD = this.aw.n(4);
        this.aE = this.aw.n(2);
        cm.a(this.aB, "title_text");
        cm.a(this.aC, "age_bordering");
        TextView textView = this.aB;
        if (textView != null) {
            addView(textView);
        }
        bu buVar = this.aC;
        if (buVar != null) {
            addView(buVar);
        }
    }

    @NonNull
    public TextView safedk_dy_getLeftText_28f7fb2a99a09888650dc2102feb859b() {
        return this.aB;
    }

    @NonNull
    public bu safedk_dy_getRightBorderedView_73a79ed6ebd1a70b0536842406c537d8() {
        return this.aC;
    }

    protected void safedk_dy_onMeasure_c462f9718a1a8a9656a0f6e278b221bb(int p0, int p1) {
        int size = View.MeasureSpec.getSize(p0);
        int size2 = View.MeasureSpec.getSize(p1);
        this.aC.measure(View.MeasureSpec.makeMeasureSpec(size, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(size2 - (this.aE * 2), Integer.MIN_VALUE));
        if (this.aC.getMeasuredWidth() > size / 2) {
            this.aC.measure(View.MeasureSpec.makeMeasureSpec(size / 2, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(size2 - (this.aE * 2), Integer.MIN_VALUE));
        }
        this.aB.measure(View.MeasureSpec.makeMeasureSpec((size - this.aC.getMeasuredWidth()) - this.aD, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(size2 - (this.aE * 2), Integer.MIN_VALUE));
        setMeasuredDimension(this.aB.getMeasuredWidth() + this.aC.getMeasuredWidth() + this.aD, Math.max(this.aB.getMeasuredHeight(), this.aC.getMeasuredHeight()));
    }

    protected void safedk_dy_onLayout_a267ed9413d7c2ce6a0eea9b4637ed72(boolean p0, int p1, int p2, int p3, int p4) {
        int measuredWidth = this.aB.getMeasuredWidth();
        int measuredHeight = this.aB.getMeasuredHeight();
        int measuredWidth2 = this.aC.getMeasuredWidth();
        int measuredHeight2 = this.aC.getMeasuredHeight();
        int measuredHeight3 = getMeasuredHeight();
        int i = (measuredHeight3 - measuredHeight) / 2;
        int i2 = (measuredHeight3 - measuredHeight2) / 2;
        int i3 = this.aD + measuredWidth;
        this.aB.layout(0, i, measuredWidth, measuredHeight + i);
        this.aC.layout(i3, i2, i3 + measuredWidth2, i2 + measuredHeight2);
    }
}
