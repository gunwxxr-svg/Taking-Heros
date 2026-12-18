package com.bee7.gamewall.views;

import android.content.Context;
import android.os.Build;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import com.bee7.gamewall.interfaces.OnLayout;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes3.dex */
public class Bee7FrameLayout extends FrameLayout {
    private OnLayout onLayout;

    /* JADX WARN: Illegal instructions before constructor call */
    public Bee7FrameLayout(Context context) {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/views/Bee7FrameLayout;-><init>(Landroid/content/Context;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, startTimeStats);
        startTimeStats.stopMeasure("Lcom/bee7/gamewall/views/Bee7FrameLayout;-><init>(Landroid/content/Context;)V");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public Bee7FrameLayout(Context context, AttributeSet attrs) {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/views/Bee7FrameLayout;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, attrs, startTimeStats);
        startTimeStats.stopMeasure("Lcom/bee7/gamewall/views/Bee7FrameLayout;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public Bee7FrameLayout(Context context, AttributeSet attrs, int defStyleAttr) {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/views/Bee7FrameLayout;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, attrs, defStyleAttr, startTimeStats);
        startTimeStats.stopMeasure("Lcom/bee7/gamewall/views/Bee7FrameLayout;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V");
    }

    static /* synthetic */ OnLayout access$000(Bee7FrameLayout x0) {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/views/Bee7FrameLayout;->access$000(Lcom/bee7/gamewall/views/Bee7FrameLayout;)Lcom/bee7/gamewall/interfaces/OnLayout;");
        if (!DexBridge.isSDKEnabled("com.bee7")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/views/Bee7FrameLayout;->access$000(Lcom/bee7/gamewall/views/Bee7FrameLayout;)Lcom/bee7/gamewall/interfaces/OnLayout;");
        OnLayout onLayout = x0.onLayout;
        startTimeStats.stopMeasure("Lcom/bee7/gamewall/views/Bee7FrameLayout;->access$000(Lcom/bee7/gamewall/views/Bee7FrameLayout;)Lcom/bee7/gamewall/interfaces/OnLayout;");
        return onLayout;
    }

    private void init() {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/views/Bee7FrameLayout;->init()V");
        if (DexBridge.isSDKEnabled("com.bee7")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/views/Bee7FrameLayout;->init()V");
            safedk_Bee7FrameLayout_init_76d87885777df6ab8d8de82b294ba3bf();
            startTimeStats.stopMeasure("Lcom/bee7/gamewall/views/Bee7FrameLayout;->init()V");
        }
    }

    @Override // android.view.ViewGroup
    public void addView(View child) {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/views/Bee7FrameLayout;->addView(Landroid/view/View;)V");
        if (!DexBridge.isSDKEnabled("com.bee7")) {
            super.addView(child);
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/views/Bee7FrameLayout;->addView(Landroid/view/View;)V");
        safedk_Bee7FrameLayout_addView_d1d1fc23c06a902663ba2c473531b8d6(child);
        startTimeStats.stopMeasure("Lcom/bee7/gamewall/views/Bee7FrameLayout;->addView(Landroid/view/View;)V");
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (DexBridge.isSDKEnabled("com.bee7")) {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        } else {
            setMeasuredDimension(0, 0);
        }
    }

    public void setOnLayout(OnLayout onLayout) {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/views/Bee7FrameLayout;->setOnLayout(Lcom/bee7/gamewall/interfaces/OnLayout;)V");
        if (DexBridge.isSDKEnabled("com.bee7")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/views/Bee7FrameLayout;->setOnLayout(Lcom/bee7/gamewall/interfaces/OnLayout;)V");
            safedk_Bee7FrameLayout_setOnLayout_e0cb02658822ff0c1de17caa75f9e712(onLayout);
            startTimeStats.stopMeasure("Lcom/bee7/gamewall/views/Bee7FrameLayout;->setOnLayout(Lcom/bee7/gamewall/interfaces/OnLayout;)V");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private Bee7FrameLayout(Context p1, StartTimeStats p2) {
        super(p1);
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/views/Bee7FrameLayout;-><init>(Landroid/content/Context;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.bee7|Lcom/bee7/gamewall/views/Bee7FrameLayout;-><init>(Landroid/content/Context;)V")) {
        } else {
            super(p1);
            init();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private Bee7FrameLayout(Context p1, AttributeSet p2, StartTimeStats p3) {
        super(p1, p2);
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/views/Bee7FrameLayout;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.bee7|Lcom/bee7/gamewall/views/Bee7FrameLayout;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V")) {
        } else {
            super(p1, p2);
            init();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private Bee7FrameLayout(Context p1, AttributeSet p2, int p3, StartTimeStats p4) {
        super(p1, p2, p3);
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/views/Bee7FrameLayout;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.bee7|Lcom/bee7/gamewall/views/Bee7FrameLayout;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V")) {
        } else {
            super(p1, p2, p3);
            init();
        }
    }

    private void safedk_Bee7FrameLayout_init_76d87885777df6ab8d8de82b294ba3bf() {
        getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.bee7.gamewall.views.Bee7FrameLayout.1
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public void onGlobalLayout() {
                if (Bee7FrameLayout.this.getMeasuredHeight() > 0) {
                    if (Build.VERSION.SDK_INT >= 16) {
                        Bee7FrameLayout.this.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                    } else {
                        Bee7FrameLayout.this.getViewTreeObserver().removeGlobalOnLayoutListener(this);
                    }
                    if (Bee7FrameLayout.access$000(Bee7FrameLayout.this) != null) {
                        Bee7FrameLayout.access$000(Bee7FrameLayout.this).onHeight(Bee7FrameLayout.this.getMeasuredHeight());
                        Bee7FrameLayout.access$000(Bee7FrameLayout.this).onWidth(Bee7FrameLayout.this.getMeasuredWidth());
                    }
                }
            }
        });
    }

    public void safedk_Bee7FrameLayout_setOnLayout_e0cb02658822ff0c1de17caa75f9e712(OnLayout p0) {
        this.onLayout = p0;
    }

    public void safedk_Bee7FrameLayout_addView_d1d1fc23c06a902663ba2c473531b8d6(View p0) {
        if (p0 != null) {
            super.addView(p0);
        }
    }
}
