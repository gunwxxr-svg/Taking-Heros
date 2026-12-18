package com.mintegral.msdk.video.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.ImageView;
import com.mintegral.msdk.base.utils.q;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes2.dex */
public class SoundImageView extends ImageView {
    private boolean a;

    /* JADX WARN: Illegal instructions before constructor call */
    public SoundImageView(Context context) {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/video/widget/SoundImageView;-><init>(Landroid/content/Context;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, startTimeStats);
        startTimeStats.stopMeasure("Lcom/mintegral/msdk/video/widget/SoundImageView;-><init>(Landroid/content/Context;)V");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public SoundImageView(Context context, AttributeSet attributeSet) {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/video/widget/SoundImageView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, attributeSet, startTimeStats);
        startTimeStats.stopMeasure("Lcom/mintegral/msdk/video/widget/SoundImageView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public SoundImageView(Context context, AttributeSet attributeSet, int i) {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/video/widget/SoundImageView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, attributeSet, i, startTimeStats);
        startTimeStats.stopMeasure("Lcom/mintegral/msdk/video/widget/SoundImageView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V");
    }

    public boolean getStatus() {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/video/widget/SoundImageView;->getStatus()Z");
        if (!DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/video/widget/SoundImageView;->getStatus()Z");
        boolean zSafedk_SoundImageView_getStatus_9a9b399ee03683ead8ac853e5534b6e6 = safedk_SoundImageView_getStatus_9a9b399ee03683ead8ac853e5534b6e6();
        startTimeStats.stopMeasure("Lcom/mintegral/msdk/video/widget/SoundImageView;->getStatus()Z");
        return zSafedk_SoundImageView_getStatus_9a9b399ee03683ead8ac853e5534b6e6;
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        } else {
            setMeasuredDimension(0, 0);
        }
    }

    public void setSoundStatus(boolean z) {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/video/widget/SoundImageView;->setSoundStatus(Z)V");
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/video/widget/SoundImageView;->setSoundStatus(Z)V");
            safedk_SoundImageView_setSoundStatus_46f2a8b6a1ff1eb005306b979664ec77(z);
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/video/widget/SoundImageView;->setSoundStatus(Z)V");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private SoundImageView(Context p1, AttributeSet p2, int p3, StartTimeStats p4) {
        super(p1, p2, p3);
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/video/widget/SoundImageView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.mintegral.msdk|Lcom/mintegral/msdk/video/widget/SoundImageView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V")) {
        } else {
            super(p1, p2, p3);
            this.a = true;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private SoundImageView(Context p1, AttributeSet p2, StartTimeStats p3) {
        super(p1, p2);
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/video/widget/SoundImageView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.mintegral.msdk|Lcom/mintegral/msdk/video/widget/SoundImageView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V")) {
        } else {
            super(p1, p2);
            this.a = true;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private SoundImageView(Context p1, StartTimeStats p2) {
        super(p1);
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/video/widget/SoundImageView;-><init>(Landroid/content/Context;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.mintegral.msdk|Lcom/mintegral/msdk/video/widget/SoundImageView;-><init>(Landroid/content/Context;)V")) {
        } else {
            super(p1);
            this.a = true;
        }
    }

    public boolean safedk_SoundImageView_getStatus_9a9b399ee03683ead8ac853e5534b6e6() {
        return this.a;
    }

    public void safedk_SoundImageView_setSoundStatus_46f2a8b6a1ff1eb005306b979664ec77(boolean p0) {
        this.a = p0;
        if (this.a) {
            setImageResource(q.a(getContext(), "mintegral_reward_sound_open", "drawable"));
        } else {
            setImageResource(q.a(getContext(), "mintegral_reward_sound_close", "drawable"));
        }
    }
}
