package com.bee7.gamewall.views;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.TextView;
import com.bee7.gamewall.R;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes3.dex */
public class Bee7TextView extends TextView {
    private int scaleFactor;

    /* JADX WARN: Illegal instructions before constructor call */
    public Bee7TextView(Context context) {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/views/Bee7TextView;-><init>(Landroid/content/Context;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, startTimeStats);
        startTimeStats.stopMeasure("Lcom/bee7/gamewall/views/Bee7TextView;-><init>(Landroid/content/Context;)V");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public Bee7TextView(Context context, AttributeSet attrs) {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/views/Bee7TextView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, attrs, startTimeStats);
        startTimeStats.stopMeasure("Lcom/bee7/gamewall/views/Bee7TextView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public Bee7TextView(Context context, AttributeSet attrs, int defStyleAttr) {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/views/Bee7TextView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, attrs, defStyleAttr, startTimeStats);
        startTimeStats.stopMeasure("Lcom/bee7/gamewall/views/Bee7TextView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V");
    }

    @Override // android.widget.TextView, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (DexBridge.isSDKEnabled("com.bee7")) {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        } else {
            setMeasuredDimension(0, 0);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public boolean onTouchEvent(MotionEvent event) {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/views/Bee7TextView;->onTouchEvent(Landroid/view/MotionEvent;)Z");
        if (!DexBridge.isSDKEnabled("com.bee7")) {
            super.onTouchEvent(event);
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/views/Bee7TextView;->onTouchEvent(Landroid/view/MotionEvent;)Z");
        boolean zSafedk_Bee7TextView_onTouchEvent_eb1d83ac79fe4731b218c07579ef1778 = safedk_Bee7TextView_onTouchEvent_eb1d83ac79fe4731b218c07579ef1778(event);
        startTimeStats.stopMeasure("Lcom/bee7/gamewall/views/Bee7TextView;->onTouchEvent(Landroid/view/MotionEvent;)Z");
        return zSafedk_Bee7TextView_onTouchEvent_eb1d83ac79fe4731b218c07579ef1778;
    }

    public void setOnTouchPaddingChange(boolean set) {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/views/Bee7TextView;->setOnTouchPaddingChange(Z)V");
        if (DexBridge.isSDKEnabled("com.bee7")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/views/Bee7TextView;->setOnTouchPaddingChange(Z)V");
            safedk_Bee7TextView_setOnTouchPaddingChange_c246f8c102f000fd544933ced3108233(set);
            startTimeStats.stopMeasure("Lcom/bee7/gamewall/views/Bee7TextView;->setOnTouchPaddingChange(Z)V");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private Bee7TextView(Context p1, StartTimeStats p2) {
        super(p1);
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/views/Bee7TextView;-><init>(Landroid/content/Context;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.bee7|Lcom/bee7/gamewall/views/Bee7TextView;-><init>(Landroid/content/Context;)V")) {
            return;
        }
        super(p1);
        this.scaleFactor = 0;
        this.scaleFactor = getResources().getInteger(R.integer.bee7_touch_effect_scale_percent);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private Bee7TextView(Context p1, AttributeSet p2, StartTimeStats p3) {
        super(p1, p2);
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/views/Bee7TextView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.bee7|Lcom/bee7/gamewall/views/Bee7TextView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V")) {
            return;
        }
        super(p1, p2);
        this.scaleFactor = 0;
        this.scaleFactor = getResources().getInteger(R.integer.bee7_touch_effect_scale_percent);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private Bee7TextView(Context p1, AttributeSet p2, int p3, StartTimeStats p4) {
        super(p1, p2, p3);
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/views/Bee7TextView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.bee7|Lcom/bee7/gamewall/views/Bee7TextView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V")) {
            return;
        }
        super(p1, p2, p3);
        this.scaleFactor = 0;
        this.scaleFactor = getResources().getInteger(R.integer.bee7_touch_effect_scale_percent);
    }

    public void safedk_Bee7TextView_setOnTouchPaddingChange_c246f8c102f000fd544933ced3108233(boolean p0) {
        if (p0) {
            setScaleX(this.scaleFactor / 100.0f);
            setScaleY(this.scaleFactor / 100.0f);
            invalidate();
        } else {
            setScaleX(1.0f);
            setScaleY(1.0f);
            invalidate();
        }
    }

    public boolean safedk_Bee7TextView_onTouchEvent_eb1d83ac79fe4731b218c07579ef1778(MotionEvent p0) {
        if (p0.getAction() == 0) {
            setOnTouchPaddingChange(true);
        } else if (p0.getAction() == 1 || p0.getAction() == 3) {
            setOnTouchPaddingChange(false);
        }
        return super.onTouchEvent(p0);
    }
}
