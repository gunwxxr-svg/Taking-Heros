package com.hyprmx.android.sdk.graphics;

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.hyprmx.android.sdk.utility.HyprMXViewUtilities;
import com.hyprmx.android.sdk.utility.Utils;
import com.hyprmx.android.sdk.utility.ViewId;
import com.mopub.mobileads.resource.DrawableConstants;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes4.dex */
public class HyprMXLearnMoreController extends RelativeLayout {
    /* JADX WARN: Illegal instructions before constructor call */
    public HyprMXLearnMoreController(Context context) {
        Logger.d("HyprMX|SafeDK: Execution> Lcom/hyprmx/android/sdk/graphics/HyprMXLearnMoreController;-><init>(Landroid/content/Context;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, startTimeStats);
        startTimeStats.stopMeasure("Lcom/hyprmx/android/sdk/graphics/HyprMXLearnMoreController;-><init>(Landroid/content/Context;)V");
    }

    @Override // android.widget.RelativeLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (DexBridge.isSDKEnabled("com.hyprmx")) {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        } else {
            setMeasuredDimension(0, 0);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private HyprMXLearnMoreController(Context p1, StartTimeStats p2) {
        super(p1);
        Logger.d("HyprMX|SafeDK: Execution> Lcom/hyprmx/android/sdk/graphics/HyprMXLearnMoreController;-><init>(Landroid/content/Context;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.hyprmx|Lcom/hyprmx/android/sdk/graphics/HyprMXLearnMoreController;-><init>(Landroid/content/Context;)V")) {
            return;
        }
        super(p1);
        Utils.assertRunningOnMainThread();
        setId(Utils.generateViewIdCompat());
        setTag(getClass().getSimpleName());
        setVisibility(4);
        setClickable(false);
        Utils.assertRunningOnMainThread();
        TextView textView = new TextView(getContext());
        textView.setId(ViewId.LEARN_MORE_CONTROLLER_VIEW_ID);
        textView.setText(DrawableConstants.CtaButton.DEFAULT_CTA_TEXT);
        textView.setSingleLine();
        textView.setTextColor(-1);
        textView.setTextSize(0, HyprMXViewUtilities.convertDpToPixel(15, getContext()));
        textView.setGravity(17);
        textView.setPadding(HyprMXViewUtilities.convertDpToPixel(12, getContext()), HyprMXViewUtilities.convertDpToPixel(8, getContext()), HyprMXViewUtilities.convertDpToPixel(12, getContext()), HyprMXViewUtilities.convertDpToPixel(8, getContext()));
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setCornerRadius(12.0f);
        gradientDrawable.setColor(-16777216);
        gradientDrawable.setAlpha(180);
        textView.setBackground(gradientDrawable);
        if (textView != null) {
            addView(textView);
        }
    }
}
