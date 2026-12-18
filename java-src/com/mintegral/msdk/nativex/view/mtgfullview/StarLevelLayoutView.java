package com.mintegral.msdk.nativex.view.mtgfullview;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.mintegral.msdk.base.utils.l;
import com.mintegral.msdk.base.utils.q;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes3.dex */
public class StarLevelLayoutView extends LinearLayout {
    /* JADX WARN: Illegal instructions before constructor call */
    public StarLevelLayoutView(Context context) {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/nativex/view/mtgfullview/StarLevelLayoutView;-><init>(Landroid/content/Context;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, startTimeStats);
        startTimeStats.stopMeasure("Lcom/mintegral/msdk/nativex/view/mtgfullview/StarLevelLayoutView;-><init>(Landroid/content/Context;)V");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public StarLevelLayoutView(Context context, AttributeSet attributeSet) {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/nativex/view/mtgfullview/StarLevelLayoutView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, attributeSet, startTimeStats);
        startTimeStats.stopMeasure("Lcom/mintegral/msdk/nativex/view/mtgfullview/StarLevelLayoutView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public StarLevelLayoutView(Context context, AttributeSet attributeSet, int i) {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/nativex/view/mtgfullview/StarLevelLayoutView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, attributeSet, i, startTimeStats);
        startTimeStats.stopMeasure("Lcom/mintegral/msdk/nativex/view/mtgfullview/StarLevelLayoutView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V");
    }

    @Override // android.widget.LinearLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        } else {
            setMeasuredDimension(0, 0);
        }
    }

    public void setRating(int i) {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/nativex/view/mtgfullview/StarLevelLayoutView;->setRating(I)V");
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/nativex/view/mtgfullview/StarLevelLayoutView;->setRating(I)V");
            safedk_StarLevelLayoutView_setRating_d09a68fe12da4607a1ee277e746b7208(i);
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/nativex/view/mtgfullview/StarLevelLayoutView;->setRating(I)V");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private StarLevelLayoutView(Context p1, AttributeSet p2, StartTimeStats p3) {
        super(p1, p2);
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/nativex/view/mtgfullview/StarLevelLayoutView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V");
        if (DexBridge.startMeasureIfSDKEnabled("com.mintegral.msdk|Lcom/mintegral/msdk/nativex/view/mtgfullview/StarLevelLayoutView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V")) {
            super(p1, p2);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private StarLevelLayoutView(Context p1, StartTimeStats p2) {
        super(p1);
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/nativex/view/mtgfullview/StarLevelLayoutView;-><init>(Landroid/content/Context;)V");
        if (DexBridge.startMeasureIfSDKEnabled("com.mintegral.msdk|Lcom/mintegral/msdk/nativex/view/mtgfullview/StarLevelLayoutView;-><init>(Landroid/content/Context;)V")) {
            super(p1);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private StarLevelLayoutView(Context p1, AttributeSet p2, int p3, StartTimeStats p4) {
        super(p1, p2, p3);
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/nativex/view/mtgfullview/StarLevelLayoutView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V");
        if (DexBridge.startMeasureIfSDKEnabled("com.mintegral.msdk|Lcom/mintegral/msdk/nativex/view/mtgfullview/StarLevelLayoutView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V")) {
            super(p1, p2, p3);
        }
    }

    public void safedk_StarLevelLayoutView_setRating_d09a68fe12da4607a1ee277e746b7208(int p0) {
        removeAllViews();
        if (p0 == 0) {
            p0 = 5;
        }
        for (int i = 0; i < 5; i++) {
            ImageView imageView = new ImageView(getContext());
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
            if (i < p0) {
                imageView.setBackgroundResource(q.a(getContext(), "mintegral_demo_star_sel", "drawable"));
            } else {
                imageView.setBackgroundResource(q.a(getContext(), "mintegral_demo_star_nor", "drawable"));
            }
            layoutParams.leftMargin = l.a(getContext(), 7.0f);
            if (imageView != null) {
                addView(imageView, layoutParams);
            }
        }
    }
}
