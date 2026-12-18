package com.bee7.gamewall.views;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.ImageView;
import com.bee7.gamewall.R;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes4.dex */
public class Bee7ImageView extends ImageView {
    private int initialPaddingBottom;
    private int initialPaddingLeft;
    private int initialPaddingRight;
    private int initialPaddingTop;
    private int offset;
    private OnBackgroundPaddingChangedListener onBackgroundPaddingChangedListener;

    /* JADX INFO: loaded from: classes2.dex */
    public interface OnBackgroundPaddingChangedListener {
        void onPaddingSet(boolean z);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public Bee7ImageView(Context context) {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/views/Bee7ImageView;-><init>(Landroid/content/Context;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, startTimeStats);
        startTimeStats.stopMeasure("Lcom/bee7/gamewall/views/Bee7ImageView;-><init>(Landroid/content/Context;)V");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public Bee7ImageView(Context context, AttributeSet attrs) {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/views/Bee7ImageView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, attrs, startTimeStats);
        startTimeStats.stopMeasure("Lcom/bee7/gamewall/views/Bee7ImageView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public Bee7ImageView(Context context, AttributeSet attrs, int defStyleAttr) {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/views/Bee7ImageView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, attrs, defStyleAttr, startTimeStats);
        startTimeStats.stopMeasure("Lcom/bee7/gamewall/views/Bee7ImageView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V");
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (DexBridge.isSDKEnabled("com.bee7")) {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        } else {
            setMeasuredDimension(0, 0);
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent event) {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/views/Bee7ImageView;->onTouchEvent(Landroid/view/MotionEvent;)Z");
        if (!DexBridge.isSDKEnabled("com.bee7")) {
            super.onTouchEvent(event);
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/views/Bee7ImageView;->onTouchEvent(Landroid/view/MotionEvent;)Z");
        boolean zSafedk_Bee7ImageView_onTouchEvent_8a8f28fb1b53fa19d0067a2fd20706b5 = safedk_Bee7ImageView_onTouchEvent_8a8f28fb1b53fa19d0067a2fd20706b5(event);
        startTimeStats.stopMeasure("Lcom/bee7/gamewall/views/Bee7ImageView;->onTouchEvent(Landroid/view/MotionEvent;)Z");
        return zSafedk_Bee7ImageView_onTouchEvent_8a8f28fb1b53fa19d0067a2fd20706b5;
    }

    public void setOnBackgroundPaddingChangedListener(OnBackgroundPaddingChangedListener onBackgroundPaddingChangedListener) {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/views/Bee7ImageView;->setOnBackgroundPaddingChangedListener(Lcom/bee7/gamewall/views/Bee7ImageView$OnBackgroundPaddingChangedListener;)V");
        if (DexBridge.isSDKEnabled("com.bee7")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/views/Bee7ImageView;->setOnBackgroundPaddingChangedListener(Lcom/bee7/gamewall/views/Bee7ImageView$OnBackgroundPaddingChangedListener;)V");
            safedk_Bee7ImageView_setOnBackgroundPaddingChangedListener_718dcdad79cd86b601fca70fcddbda52(onBackgroundPaddingChangedListener);
            startTimeStats.stopMeasure("Lcom/bee7/gamewall/views/Bee7ImageView;->setOnBackgroundPaddingChangedListener(Lcom/bee7/gamewall/views/Bee7ImageView$OnBackgroundPaddingChangedListener;)V");
        }
    }

    public void setOnTouchPaddingChange(boolean set) {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/views/Bee7ImageView;->setOnTouchPaddingChange(Z)V");
        if (DexBridge.isSDKEnabled("com.bee7")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/views/Bee7ImageView;->setOnTouchPaddingChange(Z)V");
            safedk_Bee7ImageView_setOnTouchPaddingChange_5c5ca7414e5db836a852e2c8bc8d3503(set);
            startTimeStats.stopMeasure("Lcom/bee7/gamewall/views/Bee7ImageView;->setOnTouchPaddingChange(Z)V");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private Bee7ImageView(Context p1, StartTimeStats p2) {
        super(p1);
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/views/Bee7ImageView;-><init>(Landroid/content/Context;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.bee7|Lcom/bee7/gamewall/views/Bee7ImageView;-><init>(Landroid/content/Context;)V")) {
            return;
        }
        super(p1);
        this.initialPaddingLeft = 0;
        this.initialPaddingTop = 0;
        this.initialPaddingRight = 0;
        this.initialPaddingBottom = 0;
        this.offset = 0;
        this.offset = getResources().getDimensionPixelSize(R.dimen.bee7_touch_effect_offset);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private Bee7ImageView(Context p1, AttributeSet p2, StartTimeStats p3) {
        super(p1, p2);
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/views/Bee7ImageView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.bee7|Lcom/bee7/gamewall/views/Bee7ImageView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V")) {
            return;
        }
        super(p1, p2);
        this.initialPaddingLeft = 0;
        this.initialPaddingTop = 0;
        this.initialPaddingRight = 0;
        this.initialPaddingBottom = 0;
        this.offset = 0;
        this.offset = getResources().getDimensionPixelSize(R.dimen.bee7_touch_effect_offset);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private Bee7ImageView(Context p1, AttributeSet p2, int p3, StartTimeStats p4) {
        super(p1, p2, p3);
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/views/Bee7ImageView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.bee7|Lcom/bee7/gamewall/views/Bee7ImageView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V")) {
            return;
        }
        super(p1, p2, p3);
        this.initialPaddingLeft = 0;
        this.initialPaddingTop = 0;
        this.initialPaddingRight = 0;
        this.initialPaddingBottom = 0;
        this.offset = 0;
        this.offset = getResources().getDimensionPixelSize(R.dimen.bee7_touch_effect_offset);
    }

    public void safedk_Bee7ImageView_setOnBackgroundPaddingChangedListener_718dcdad79cd86b601fca70fcddbda52(OnBackgroundPaddingChangedListener p0) {
        this.onBackgroundPaddingChangedListener = p0;
    }

    public void safedk_Bee7ImageView_setOnTouchPaddingChange_5c5ca7414e5db836a852e2c8bc8d3503(boolean p0) {
        if (p0) {
            this.initialPaddingLeft = getPaddingLeft();
            this.initialPaddingTop = getPaddingTop();
            this.initialPaddingRight = getPaddingRight();
            this.initialPaddingBottom = getPaddingBottom();
            setPadding(this.offset + this.initialPaddingLeft, this.offset + this.initialPaddingTop, this.initialPaddingRight, this.initialPaddingBottom);
            invalidate();
            return;
        }
        setPadding(this.initialPaddingLeft, this.initialPaddingTop, this.initialPaddingRight, this.initialPaddingBottom);
        invalidate();
    }

    public boolean safedk_Bee7ImageView_onTouchEvent_8a8f28fb1b53fa19d0067a2fd20706b5(MotionEvent p0) {
        if (p0.getAction() == 0) {
            setOnTouchPaddingChange(true);
            if (this.onBackgroundPaddingChangedListener != null) {
                this.onBackgroundPaddingChangedListener.onPaddingSet(true);
            }
        } else if (p0.getAction() == 1 || p0.getAction() == 3) {
            setOnTouchPaddingChange(false);
            if (this.onBackgroundPaddingChangedListener != null) {
                this.onBackgroundPaddingChangedListener.onPaddingSet(false);
            }
        }
        return super.onTouchEvent(p0);
    }
}
