package com.my.target;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.GradientDrawable;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.widget.TextView;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: compiled from: BorderedTextView.java */
/* JADX INFO: loaded from: classes4.dex */
@SuppressLint({"AppCompatCustomView"})
public class bu extends TextView {
    public static final int ij = -13421773;
    private static final int ik = 2;

    @NonNull
    private final GradientDrawable il;
    private final int im;

    /* JADX WARN: Illegal instructions before constructor call */
    public bu(@NonNull Context context) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/bu;-><init>(Landroid/content/Context;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, startTimeStats);
        startTimeStats.stopMeasure("Lcom/my/target/bu;-><init>(Landroid/content/Context;)V");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public bu(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/bu;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, attributeSet, startTimeStats);
        startTimeStats.stopMeasure("Lcom/my/target/bu;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public bu(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/bu;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, attributeSet, i, startTimeStats);
        startTimeStats.stopMeasure("Lcom/my/target/bu;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V");
    }

    public void a(int i, int i2, int i3) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/bu;->a(III)V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/bu;->a(III)V");
            safedk_bu_a_5720ff067ea0300cc85ed9d6387d23a0(i, i2, i3);
            startTimeStats.stopMeasure("Lcom/my/target/bu;->a(III)V");
        }
    }

    public void c(int i, int i2) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/bu;->c(II)V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/bu;->c(II)V");
            safedk_bu_c_cdc87f045c26ff6d3ec54374d410e84b(i, i2);
            startTimeStats.stopMeasure("Lcom/my/target/bu;->c(II)V");
        }
    }

    @Override // android.widget.TextView, android.view.View
    protected void onDraw(Canvas canvas) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/bu;->onDraw(Landroid/graphics/Canvas;)V");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            super.onDraw(canvas);
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.my.target", "Lcom/my/target/bu;->onDraw(Landroid/graphics/Canvas;)V");
        safedk_bu_onDraw_f2d86f197e7c9cf2f4e8965bd357ba95(canvas);
        startTimeStats.stopMeasure("Lcom/my/target/bu;->onDraw(Landroid/graphics/Canvas;)V");
    }

    @Override // android.widget.TextView, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/bu;->onMeasure(II)V");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
            setMeasuredDimension(0, 0);
        } else {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/bu;->onMeasure(II)V");
            safedk_bu_onMeasure_2dff67c8f815d134f47c1710ec257e44(widthMeasureSpec, heightMeasureSpec);
            startTimeStats.stopMeasure("Lcom/my/target/bu;->onMeasure(II)V");
        }
    }

    @Override // android.view.View
    public void setBackgroundColor(int color) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/bu;->setBackgroundColor(I)V");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            super.setBackgroundColor(color);
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.my.target", "Lcom/my/target/bu;->setBackgroundColor(I)V");
        safedk_bu_setBackgroundColor_6f3ee0f1338f4a7a659617057e8bcd6d(color);
        startTimeStats.stopMeasure("Lcom/my/target/bu;->setBackgroundColor(I)V");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    private bu(Context p1, StartTimeStats p2) {
        this(p1, (AttributeSet) null);
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/bu;-><init>(Landroid/content/Context;)V");
        if (DexBridge.startMeasureIfSDKEnabled("com.my.target|Lcom/my/target/bu;-><init>(Landroid/content/Context;)V")) {
            this(p1, (AttributeSet) null);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    private bu(Context p1, AttributeSet p2, StartTimeStats p3) {
        this(p1, p2, 0);
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/bu;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V");
        if (DexBridge.startMeasureIfSDKEnabled("com.my.target|Lcom/my/target/bu;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V")) {
            this(p1, p2, 0);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private bu(Context p1, AttributeSet p2, int p3, StartTimeStats p4) {
        super(p1, p2, p3);
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/bu;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.my.target|Lcom/my/target/bu;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V")) {
            return;
        }
        super(p1, p2, p3);
        this.il = new GradientDrawable();
        this.il.setStroke(0, ij);
        this.il.setColor(0);
        this.im = (int) TypedValue.applyDimension(1, 2.0f, p1.getResources().getDisplayMetrics());
    }

    public void safedk_bu_c_cdc87f045c26ff6d3ec54374d410e84b(int p0, int p1) {
        a(p0, p1, 0);
    }

    public void safedk_bu_a_5720ff067ea0300cc85ed9d6387d23a0(int p0, int p1, int p2) {
        this.il.setStroke(p0, p1);
        this.il.setCornerRadius(p2);
        invalidate();
    }

    public void safedk_bu_setBackgroundColor_6f3ee0f1338f4a7a659617057e8bcd6d(int p0) {
        this.il.setColor(p0);
        invalidate();
    }

    protected void safedk_bu_onDraw_f2d86f197e7c9cf2f4e8965bd357ba95(Canvas p0) {
        this.il.setBounds(getPaddingLeft() - this.im, getPaddingTop(), getWidth(), getHeight());
        this.il.draw(p0);
        super.onDraw(p0);
    }

    protected void safedk_bu_onMeasure_2dff67c8f815d134f47c1710ec257e44(int p0, int p1) {
        super.onMeasure(p0, p1);
        setMeasuredDimension(getMeasuredWidth() + (this.im * 2), getMeasuredHeight());
    }
}
