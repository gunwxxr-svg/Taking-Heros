package com.smaato.soma.internal.vast;

import android.content.Context;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import com.smaato.soma.R;
import com.smaato.soma.internal.utilities.Converter;

/* JADX INFO: loaded from: classes3.dex */
public class SkipAdButtonView extends ImageView {
    /* JADX WARN: Illegal instructions before constructor call */
    public SkipAdButtonView(Context mContext, boolean isRewardedVideo) {
        Logger.d("SmaatoSOMASDK|SafeDK: Execution> Lcom/smaato/soma/internal/vast/SkipAdButtonView;-><init>(Landroid/content/Context;Z)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(mContext, isRewardedVideo, startTimeStats);
        startTimeStats.stopMeasure("Lcom/smaato/soma/internal/vast/SkipAdButtonView;-><init>(Landroid/content/Context;Z)V");
    }

    private void init(boolean isRewardedVideo) {
        Logger.d("SmaatoSOMASDK|SafeDK: Execution> Lcom/smaato/soma/internal/vast/SkipAdButtonView;->init(Z)V");
        if (DexBridge.isSDKEnabled("com.smaato")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/internal/vast/SkipAdButtonView;->init(Z)V");
            safedk_SkipAdButtonView_init_60b07ec37a6e181985a5871cff9cdd03(isRewardedVideo);
            startTimeStats.stopMeasure("Lcom/smaato/soma/internal/vast/SkipAdButtonView;->init(Z)V");
        }
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (DexBridge.isSDKEnabled("com.smaato")) {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        } else {
            setMeasuredDimension(0, 0);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private SkipAdButtonView(Context p1, boolean p2, StartTimeStats p3) {
        super(p1);
        Logger.d("SmaatoSOMASDK|SafeDK: Execution> Lcom/smaato/soma/internal/vast/SkipAdButtonView;-><init>(Landroid/content/Context;Z)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.smaato|Lcom/smaato/soma/internal/vast/SkipAdButtonView;-><init>(Landroid/content/Context;Z)V")) {
        } else {
            super(p1);
            init(p2);
        }
    }

    private void safedk_SkipAdButtonView_init_60b07ec37a6e181985a5871cff9cdd03(boolean p0) {
        int width;
        int height;
        if (p0) {
            setImageResource(R.drawable.ic_browser_close_40dp);
            width = Converter.getInstance().dpToPixels(40);
            height = width;
        } else {
            setImageResource(R.drawable.skip_ad);
            width = Converter.getInstance().dpToPixels(150);
            height = Converter.getInstance().dpToPixels(50);
        }
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(width, height);
        layoutParams.addRule(11);
        layoutParams.addRule(10);
        setLayoutParams(layoutParams);
    }
}
