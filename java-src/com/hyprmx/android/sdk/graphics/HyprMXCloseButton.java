package com.hyprmx.android.sdk.graphics;

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.widget.ImageView;
import com.hyprmx.android.R;
import com.hyprmx.android.sdk.utility.HyprMXViewUtilities;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes2.dex */
public class HyprMXCloseButton extends ImageView {
    /* JADX WARN: Illegal instructions before constructor call */
    public HyprMXCloseButton(Context context) {
        Logger.d("HyprMX|SafeDK: Execution> Lcom/hyprmx/android/sdk/graphics/HyprMXCloseButton;-><init>(Landroid/content/Context;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, startTimeStats);
        startTimeStats.stopMeasure("Lcom/hyprmx/android/sdk/graphics/HyprMXCloseButton;-><init>(Landroid/content/Context;)V");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public HyprMXCloseButton(Context context, boolean withBackground) {
        Logger.d("HyprMX|SafeDK: Execution> Lcom/hyprmx/android/sdk/graphics/HyprMXCloseButton;-><init>(Landroid/content/Context;Z)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, withBackground, startTimeStats);
        startTimeStats.stopMeasure("Lcom/hyprmx/android/sdk/graphics/HyprMXCloseButton;-><init>(Landroid/content/Context;Z)V");
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (DexBridge.isSDKEnabled("com.hyprmx")) {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        } else {
            setMeasuredDimension(0, 0);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    private HyprMXCloseButton(Context p1, StartTimeStats p2) {
        this(p1, false);
        Logger.d("HyprMX|SafeDK: Execution> Lcom/hyprmx/android/sdk/graphics/HyprMXCloseButton;-><init>(Landroid/content/Context;)V");
        if (DexBridge.startMeasureIfSDKEnabled("com.hyprmx|Lcom/hyprmx/android/sdk/graphics/HyprMXCloseButton;-><init>(Landroid/content/Context;)V")) {
            this(p1, false);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private HyprMXCloseButton(Context p1, boolean p2, StartTimeStats p3) {
        super(p1);
        Logger.d("HyprMX|SafeDK: Execution> Lcom/hyprmx/android/sdk/graphics/HyprMXCloseButton;-><init>(Landroid/content/Context;Z)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.hyprmx|Lcom/hyprmx/android/sdk/graphics/HyprMXCloseButton;-><init>(Landroid/content/Context;Z)V")) {
            return;
        }
        super(p1);
        setTag("closeButton");
        setPadding(HyprMXViewUtilities.convertDpToPixel(8, p1), HyprMXViewUtilities.convertDpToPixel(8, p1), HyprMXViewUtilities.convertDpToPixel(8, p1), HyprMXViewUtilities.convertDpToPixel(8, p1));
        setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        setAdjustViewBounds(true);
        setImageResource(R.drawable.close_button);
        if (p2) {
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setShape(1);
            gradientDrawable.setColor(-12303292);
            gradientDrawable.setAlpha(180);
            setBackground(gradientDrawable);
        }
    }
}
