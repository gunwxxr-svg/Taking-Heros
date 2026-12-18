package com.mintegral.msdk.videocommon.view;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.mintegral.msdk.base.utils.q;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes2.dex */
public class StarLevelView extends LinearLayout {
    /* JADX WARN: Illegal instructions before constructor call */
    public StarLevelView(Context context) {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/videocommon/view/StarLevelView;-><init>(Landroid/content/Context;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, startTimeStats);
        startTimeStats.stopMeasure("Lcom/mintegral/msdk/videocommon/view/StarLevelView;-><init>(Landroid/content/Context;)V");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public StarLevelView(Context context, AttributeSet attributeSet) {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/videocommon/view/StarLevelView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, attributeSet, startTimeStats);
        startTimeStats.stopMeasure("Lcom/mintegral/msdk/videocommon/view/StarLevelView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public StarLevelView(Context context, AttributeSet attributeSet, int i) {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/videocommon/view/StarLevelView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, attributeSet, i, startTimeStats);
        startTimeStats.stopMeasure("Lcom/mintegral/msdk/videocommon/view/StarLevelView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V");
    }

    public void initScore(double d) {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/videocommon/view/StarLevelView;->initScore(D)V");
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/videocommon/view/StarLevelView;->initScore(D)V");
            safedk_StarLevelView_initScore_eadfce2d1d93439940660c9761f2db56(d);
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/videocommon/view/StarLevelView;->initScore(D)V");
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        } else {
            setMeasuredDimension(0, 0);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private StarLevelView(Context p1, AttributeSet p2, StartTimeStats p3) {
        super(p1, p2);
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/videocommon/view/StarLevelView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.mintegral.msdk|Lcom/mintegral/msdk/videocommon/view/StarLevelView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V")) {
        } else {
            super(p1, p2);
            setOrientation(0);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private StarLevelView(Context p1, StartTimeStats p2) {
        super(p1);
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/videocommon/view/StarLevelView;-><init>(Landroid/content/Context;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.mintegral.msdk|Lcom/mintegral/msdk/videocommon/view/StarLevelView;-><init>(Landroid/content/Context;)V")) {
        } else {
            super(p1);
            setOrientation(0);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private StarLevelView(Context p1, AttributeSet p2, int p3, StartTimeStats p4) {
        super(p1, p2, p3);
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/videocommon/view/StarLevelView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.mintegral.msdk|Lcom/mintegral/msdk/videocommon/view/StarLevelView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V")) {
        } else {
            super(p1, p2, p3);
            setOrientation(0);
        }
    }

    /* JADX WARN: Code duplicated, block: B:9:0x002d  */
    public void safedk_StarLevelView_initScore_eadfce2d1d93439940660c9761f2db56(double p0) {
        for (int i = 0; i < ((int) p0); i++) {
            ImageView imageView = new ImageView(getContext());
            imageView.setImageResource(q.a(getContext(), "mintegral_video_common_full_star", "drawable"));
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
            if (i != 0) {
                layoutParams.setMargins(5, 0, 5, 0);
                if (imageView != null) {
                    addView(imageView, layoutParams);
                }
            } else {
                addView(imageView, layoutParams);
            }
        }
        int i2 = (int) (50.0d - (10.0d * p0));
        if (i2 > 0) {
            if (i2 > 1 && i2 < 10) {
                if (i2 > 0 && i2 < 5) {
                    ImageView imageView2 = new ImageView(getContext());
                    imageView2.setImageResource(q.a(getContext(), "mintegral_video_common_full_star", "drawable"));
                    LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
                    layoutParams2.setMargins(5, 0, 5, 0);
                    if (imageView2 != null) {
                        addView(imageView2, layoutParams2);
                    }
                } else {
                    ImageView imageView3 = new ImageView(getContext());
                    imageView3.setImageResource(q.a(getContext(), "mintegral_video_common_full_star", "drawable"));
                    LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-2, -2);
                    layoutParams3.setMargins(5, 0, 5, 0);
                    if (imageView3 != null) {
                        addView(imageView3, layoutParams3);
                    }
                }
            }
            int i3 = i2 / 10;
            if (i3 > 0) {
                int i4 = i2 % (i3 * 10);
                if (i4 > 0 && i4 < 5) {
                    ImageView imageView4 = new ImageView(getContext());
                    imageView4.setImageResource(q.a(getContext(), "mintegral_video_common_full_while_star", "drawable"));
                    LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(-2, -2);
                    layoutParams4.setMargins(5, 0, 5, 0);
                    if (imageView4 != null) {
                        addView(imageView4, layoutParams4);
                    }
                } else if (i4 >= 5 && i4 <= 9) {
                    ImageView imageView5 = new ImageView(getContext());
                    imageView5.setImageResource(q.a(getContext(), "mintegral_video_common_half_star", "drawable"));
                    LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(-2, -2);
                    layoutParams5.setMargins(5, 0, 5, 0);
                    if (imageView5 != null) {
                        addView(imageView5, layoutParams5);
                    }
                }
                for (int i5 = 0; i5 < i3; i5++) {
                    ImageView imageView6 = new ImageView(getContext());
                    imageView6.setImageResource(q.a(getContext(), "mintegral_video_common_full_while_star", "drawable"));
                    LinearLayout.LayoutParams layoutParams6 = new LinearLayout.LayoutParams(-2, -2);
                    layoutParams6.setMargins(5, 0, 5, 0);
                    if (imageView6 != null) {
                        addView(imageView6, layoutParams6);
                    }
                }
            }
        }
    }
}
