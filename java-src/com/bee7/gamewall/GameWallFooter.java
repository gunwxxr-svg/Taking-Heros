package com.bee7.gamewall;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.LinearLayout;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes.dex */
public class GameWallFooter extends LinearLayout {
    private static final String TAG = null;

    static {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/GameWallFooter;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.bee7")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/GameWallFooter;-><clinit>()V");
            safedk_GameWallFooter_clinit_be88f715714065e86f0229ade9f2957b();
            startTimeStats.stopMeasure("Lcom/bee7/gamewall/GameWallFooter;-><clinit>()V");
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public GameWallFooter(Context context) {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/GameWallFooter;-><init>(Landroid/content/Context;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, startTimeStats);
        startTimeStats.stopMeasure("Lcom/bee7/gamewall/GameWallFooter;-><init>(Landroid/content/Context;)V");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public GameWallFooter(Context context, AttributeSet attrs) {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/GameWallFooter;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, attrs, startTimeStats);
        startTimeStats.stopMeasure("Lcom/bee7/gamewall/GameWallFooter;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public GameWallFooter(Context context, AttributeSet attrs, int defStyle) {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/GameWallFooter;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, attrs, defStyle, startTimeStats);
        startTimeStats.stopMeasure("Lcom/bee7/gamewall/GameWallFooter;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V");
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/GameWallFooter;->onFinishInflate()V");
        if (!DexBridge.isSDKEnabled("com.bee7")) {
            super.onFinishInflate();
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/GameWallFooter;->onFinishInflate()V");
        safedk_GameWallFooter_onFinishInflate_f10e0459e9aa78d69aaf50f57911c7ca();
        startTimeStats.stopMeasure("Lcom/bee7/gamewall/GameWallFooter;->onFinishInflate()V");
    }

    @Override // android.widget.LinearLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (DexBridge.isSDKEnabled("com.bee7")) {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        } else {
            setMeasuredDimension(0, 0);
        }
    }

    static void safedk_GameWallFooter_clinit_be88f715714065e86f0229ade9f2957b() {
        TAG = GameWallFooter.class.getName();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private GameWallFooter(Context p1, StartTimeStats p2) {
        super(p1);
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/GameWallFooter;-><init>(Landroid/content/Context;)V");
        if (DexBridge.startMeasureIfSDKEnabled("com.bee7|Lcom/bee7/gamewall/GameWallFooter;-><init>(Landroid/content/Context;)V")) {
            super(p1);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private GameWallFooter(Context p1, AttributeSet p2, StartTimeStats p3) {
        super(p1, p2);
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/GameWallFooter;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V");
        if (DexBridge.startMeasureIfSDKEnabled("com.bee7|Lcom/bee7/gamewall/GameWallFooter;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V")) {
            super(p1, p2);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private GameWallFooter(Context p1, AttributeSet p2, int p3, StartTimeStats p4) {
        super(p1, p2, p3);
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/GameWallFooter;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V");
        if (DexBridge.startMeasureIfSDKEnabled("com.bee7|Lcom/bee7/gamewall/GameWallFooter;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V")) {
            super(p1, p2, p3);
        }
    }

    protected void safedk_GameWallFooter_onFinishInflate_f10e0459e9aa78d69aaf50f57911c7ca() {
        super.onFinishInflate();
    }
}
