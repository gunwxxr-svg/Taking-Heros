package com.mintegral.msdk.video.module;

import android.content.Context;
import android.content.res.Configuration;
import android.os.Build;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.mintegral.msdk.base.entity.CampaignEx;
import com.mintegral.msdk.base.utils.h;
import com.mintegral.msdk.base.utils.l;
import com.mintegral.msdk.mtgjscommon.windvane.g;
import com.mintegral.msdk.videocommon.download.j;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes4.dex */
public class MintegralClickMiniCardView extends MintegralH5EndCardView {
    /* JADX WARN: Illegal instructions before constructor call */
    public MintegralClickMiniCardView(Context context) {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/video/module/MintegralClickMiniCardView;-><init>(Landroid/content/Context;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, startTimeStats);
        startTimeStats.stopMeasure("Lcom/mintegral/msdk/video/module/MintegralClickMiniCardView;-><init>(Landroid/content/Context;)V");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public MintegralClickMiniCardView(Context context, AttributeSet attributeSet) {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/video/module/MintegralClickMiniCardView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, attributeSet, startTimeStats);
        startTimeStats.stopMeasure("Lcom/mintegral/msdk/video/module/MintegralClickMiniCardView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V");
    }

    private void a(View view) {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/video/module/MintegralClickMiniCardView;->a(Landroid/view/View;)V");
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/video/module/MintegralClickMiniCardView;->a(Landroid/view/View;)V");
            safedk_MintegralClickMiniCardView_a_3f811ac109018e11d766a55643a8987c(view);
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/video/module/MintegralClickMiniCardView;->a(Landroid/view/View;)V");
        }
    }

    @Override // com.mintegral.msdk.video.module.MintegralH5EndCardView
    protected final RelativeLayout.LayoutParams b() {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/video/module/MintegralClickMiniCardView;->b()Landroid/widget/RelativeLayout$LayoutParams;");
        if (!DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            super.b();
            return (RelativeLayout.LayoutParams) DexBridge.generateEmptyObject("Landroid/widget/RelativeLayout$LayoutParams;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/video/module/MintegralClickMiniCardView;->b()Landroid/widget/RelativeLayout$LayoutParams;");
        RelativeLayout.LayoutParams layoutParamsSafedk_MintegralClickMiniCardView_b_7a14998b6944a951e14e1a3f8ea535a8 = safedk_MintegralClickMiniCardView_b_7a14998b6944a951e14e1a3f8ea535a8();
        startTimeStats.stopMeasure("Lcom/mintegral/msdk/video/module/MintegralClickMiniCardView;->b()Landroid/widget/RelativeLayout$LayoutParams;");
        return layoutParamsSafedk_MintegralClickMiniCardView_b_7a14998b6944a951e14e1a3f8ea535a8;
    }

    @Override // com.mintegral.msdk.video.module.MintegralH5EndCardView
    protected final void c() {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/video/module/MintegralClickMiniCardView;->c()V");
        if (!DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            super.c();
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/video/module/MintegralClickMiniCardView;->c()V");
        safedk_MintegralClickMiniCardView_c_5760ab2e83a77a4bceb1a42de1f66a97();
        startTimeStats.stopMeasure("Lcom/mintegral/msdk/video/module/MintegralClickMiniCardView;->c()V");
    }

    @Override // com.mintegral.msdk.video.module.MintegralH5EndCardView
    protected final String d() {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/video/module/MintegralClickMiniCardView;->d()Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            super.d();
            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/video/module/MintegralClickMiniCardView;->d()Ljava/lang/String;");
        String strSafedk_MintegralClickMiniCardView_d_f8a14e306de48501ea19b3bfb870b48c = safedk_MintegralClickMiniCardView_d_f8a14e306de48501ea19b3bfb870b48c();
        startTimeStats.stopMeasure("Lcom/mintegral/msdk/video/module/MintegralClickMiniCardView;->d()Ljava/lang/String;");
        return strSafedk_MintegralClickMiniCardView_d_f8a14e306de48501ea19b3bfb870b48c;
    }

    @Override // com.mintegral.msdk.video.module.MintegralH5EndCardView, com.mintegral.msdk.video.module.MintegralBaseView, android.widget.RelativeLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        } else {
            setMeasuredDimension(0, 0);
        }
    }

    @Override // com.mintegral.msdk.video.module.MintegralH5EndCardView, com.mintegral.msdk.video.module.MintegralBaseView
    public void onSelfConfigurationChanged(Configuration configuration) {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/video/module/MintegralClickMiniCardView;->onSelfConfigurationChanged(Landroid/content/res/Configuration;)V");
        if (!DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            super.onSelfConfigurationChanged(configuration);
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/video/module/MintegralClickMiniCardView;->onSelfConfigurationChanged(Landroid/content/res/Configuration;)V");
        safedk_MintegralClickMiniCardView_onSelfConfigurationChanged_09364a38365da57598d49f2efa043a4a(configuration);
        startTimeStats.stopMeasure("Lcom/mintegral/msdk/video/module/MintegralClickMiniCardView;->onSelfConfigurationChanged(Landroid/content/res/Configuration;)V");
    }

    @Override // com.mintegral.msdk.video.module.MintegralH5EndCardView
    public void preLoadData() {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/video/module/MintegralClickMiniCardView;->preLoadData()V");
        if (!DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            super.preLoadData();
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/video/module/MintegralClickMiniCardView;->preLoadData()V");
        safedk_MintegralClickMiniCardView_preLoadData_86029a22d0b221bfb700bb67b019c415();
        startTimeStats.stopMeasure("Lcom/mintegral/msdk/video/module/MintegralClickMiniCardView;->preLoadData()V");
    }

    @Override // com.mintegral.msdk.video.module.MintegralH5EndCardView
    public void webviewshow() {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/video/module/MintegralClickMiniCardView;->webviewshow()V");
        if (!DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            super.webviewshow();
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/video/module/MintegralClickMiniCardView;->webviewshow()V");
        safedk_MintegralClickMiniCardView_webviewshow_b041b5d87b6fe6aad9d51380638ddf87();
        startTimeStats.stopMeasure("Lcom/mintegral/msdk/video/module/MintegralClickMiniCardView;->webviewshow()V");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private MintegralClickMiniCardView(Context p1, StartTimeStats p2) {
        super(p1);
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/video/module/MintegralClickMiniCardView;-><init>(Landroid/content/Context;)V");
        if (DexBridge.startMeasureIfSDKEnabled("com.mintegral.msdk|Lcom/mintegral/msdk/video/module/MintegralClickMiniCardView;-><init>(Landroid/content/Context;)V")) {
            super(p1);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private MintegralClickMiniCardView(Context p1, AttributeSet p2, StartTimeStats p3) {
        super(p1, p2);
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/video/module/MintegralClickMiniCardView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V");
        if (DexBridge.startMeasureIfSDKEnabled("com.mintegral.msdk|Lcom/mintegral/msdk/video/module/MintegralClickMiniCardView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V")) {
            super(p1, p2);
        }
    }

    public void safedk_MintegralClickMiniCardView_onSelfConfigurationChanged_09364a38365da57598d49f2efa043a4a(Configuration p0) {
        super.onSelfConfigurationChanged(p0);
        if (this.e) {
            a(this.f);
        }
    }

    protected RelativeLayout.LayoutParams safedk_MintegralClickMiniCardView_b_7a14998b6944a951e14e1a3f8ea535a8() {
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.addRule(13, -1);
        return layoutParams;
    }

    protected void safedk_MintegralClickMiniCardView_c_5760ab2e83a77a4bceb1a42de1f66a97() {
        super.c();
        if (this.e) {
            setBackgroundResource(findColor("mintegral_reward_minicard_bg"));
            a(this.f);
            setClickable(true);
        }
    }

    protected String safedk_MintegralClickMiniCardView_d_f8a14e306de48501ea19b3bfb870b48c() {
        String strC = null;
        if (this.b == null) {
            return null;
        }
        CampaignEx.b rewardTemplateMode = this.b.getRewardTemplateMode();
        if (rewardTemplateMode != null) {
            strC = rewardTemplateMode.c();
        }
        if (!TextUtils.isEmpty(strC) && strC.contains(".zip")) {
            String strA = j.a().a(strC);
            return !TextUtils.isEmpty(strA) ? strA : strC;
        }
        return strC;
    }

    public void safedk_MintegralClickMiniCardView_preLoadData_86029a22d0b221bfb700bb67b019c415() {
        super.preLoadData();
        setCloseVisible(0);
    }

    public void safedk_MintegralClickMiniCardView_webviewshow_b041b5d87b6fe6aad9d51380638ddf87() {
        try {
            h.a(MintegralBaseView.TAG, "webviewshow");
            g.a();
            g.a(this.h, "webviewshow", "");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void safedk_MintegralClickMiniCardView_a_3f811ac109018e11d766a55643a8987c(View p0) {
        if (Build.VERSION.SDK_INT <= 18) {
            int i = l.i(this.a);
            int iH = (int) ((l.h(this.a) * 0.7f) + 0.5f);
            ViewGroup.LayoutParams layoutParams = p0.getLayoutParams();
            layoutParams.width = (int) ((i * 0.7f) + 0.5f);
            layoutParams.height = iH;
            p0.setLayoutParams(layoutParams);
            return;
        }
        p0.setScaleX(0.7f);
        p0.setScaleY(0.7f);
    }
}
