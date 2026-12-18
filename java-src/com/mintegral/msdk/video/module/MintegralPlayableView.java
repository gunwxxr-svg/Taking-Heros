package com.mintegral.msdk.video.module;

import android.content.Context;
import android.util.AttributeSet;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes3.dex */
public class MintegralPlayableView extends MintegralH5EndCardView {
    /* JADX WARN: Illegal instructions before constructor call */
    public MintegralPlayableView(Context context) {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/video/module/MintegralPlayableView;-><init>(Landroid/content/Context;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, startTimeStats);
        startTimeStats.stopMeasure("Lcom/mintegral/msdk/video/module/MintegralPlayableView;-><init>(Landroid/content/Context;)V");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public MintegralPlayableView(Context context, AttributeSet attributeSet) {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/video/module/MintegralPlayableView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, attributeSet, startTimeStats);
        startTimeStats.stopMeasure("Lcom/mintegral/msdk/video/module/MintegralPlayableView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V");
    }

    @Override // com.mintegral.msdk.video.module.MintegralH5EndCardView
    protected final String d() {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/video/module/MintegralPlayableView;->d()Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            super.d();
            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/video/module/MintegralPlayableView;->d()Ljava/lang/String;");
        String strSafedk_MintegralPlayableView_d_f3033e69fb2465a93742d0ed1049cb4b = safedk_MintegralPlayableView_d_f3033e69fb2465a93742d0ed1049cb4b();
        startTimeStats.stopMeasure("Lcom/mintegral/msdk/video/module/MintegralPlayableView;->d()Ljava/lang/String;");
        return strSafedk_MintegralPlayableView_d_f3033e69fb2465a93742d0ed1049cb4b;
    }

    @Override // com.mintegral.msdk.video.module.MintegralH5EndCardView, com.mintegral.msdk.video.module.MintegralBaseView
    public void init(Context context) {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/video/module/MintegralPlayableView;->init(Landroid/content/Context;)V");
        if (!DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            super.init(context);
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/video/module/MintegralPlayableView;->init(Landroid/content/Context;)V");
        safedk_MintegralPlayableView_init_c4bed3301bf2ba5cc49f74c006520f8f(context);
        startTimeStats.stopMeasure("Lcom/mintegral/msdk/video/module/MintegralPlayableView;->init(Landroid/content/Context;)V");
    }

    @Override // com.mintegral.msdk.video.module.MintegralH5EndCardView, com.mintegral.msdk.video.module.MintegralBaseView, android.widget.RelativeLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        } else {
            setMeasuredDimension(0, 0);
        }
    }

    @Override // com.mintegral.msdk.video.module.MintegralH5EndCardView
    public void preLoadData() {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/video/module/MintegralPlayableView;->preLoadData()V");
        if (!DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            super.preLoadData();
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/video/module/MintegralPlayableView;->preLoadData()V");
        safedk_MintegralPlayableView_preLoadData_77dd6ca6a6b1ceda8385617a7e354508();
        startTimeStats.stopMeasure("Lcom/mintegral/msdk/video/module/MintegralPlayableView;->preLoadData()V");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private MintegralPlayableView(Context p1, StartTimeStats p2) {
        super(p1);
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/video/module/MintegralPlayableView;-><init>(Landroid/content/Context;)V");
        if (DexBridge.startMeasureIfSDKEnabled("com.mintegral.msdk|Lcom/mintegral/msdk/video/module/MintegralPlayableView;-><init>(Landroid/content/Context;)V")) {
            super(p1);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private MintegralPlayableView(Context p1, AttributeSet p2, StartTimeStats p3) {
        super(p1, p2);
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/video/module/MintegralPlayableView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V");
        if (DexBridge.startMeasureIfSDKEnabled("com.mintegral.msdk|Lcom/mintegral/msdk/video/module/MintegralPlayableView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V")) {
            super(p1, p2);
        }
    }

    public void safedk_MintegralPlayableView_init_c4bed3301bf2ba5cc49f74c006520f8f(Context p0) {
        super.init(p0);
    }

    protected String safedk_MintegralPlayableView_d_f3033e69fb2465a93742d0ed1049cb4b() {
        return super.d();
    }

    public void safedk_MintegralPlayableView_preLoadData_77dd6ca6a6b1ceda8385617a7e354508() {
        super.preLoadData();
    }
}
