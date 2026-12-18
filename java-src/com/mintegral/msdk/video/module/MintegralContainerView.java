package com.mintegral.msdk.video.module;

import android.content.Context;
import android.content.res.Configuration;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.mintegral.msdk.base.entity.CampaignEx;
import com.mintegral.msdk.base.utils.h;
import com.mintegral.msdk.video.js.d;
import com.mintegral.msdk.video.js.f;
import com.mintegral.msdk.video.module.a.a;
import com.mintegral.msdk.video.module.a.a.g;
import com.mintegral.msdk.video.module.a.a.i;
import com.mintegral.msdk.video.module.a.a.l;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes2.dex */
public class MintegralContainerView extends MintegralBaseView implements d, f {
    private MintegralPlayableView f;
    private MintegralClickCTAView g;
    private MintegralClickMiniCardView h;
    private MintegralNativeEndCardView i;
    private MintegralH5EndCardView j;
    private MintegralVastEndCardView k;
    private MintegralLandingPageView l;
    private String m;
    private int n;
    private int o;
    private int p;
    private boolean q;

    /* JADX WARN: Illegal instructions before constructor call */
    public MintegralContainerView(Context context) {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/video/module/MintegralContainerView;-><init>(Landroid/content/Context;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, startTimeStats);
        startTimeStats.stopMeasure("Lcom/mintegral/msdk/video/module/MintegralContainerView;-><init>(Landroid/content/Context;)V");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public MintegralContainerView(Context context, AttributeSet attributeSet) {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/video/module/MintegralContainerView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, attributeSet, startTimeStats);
        startTimeStats.stopMeasure("Lcom/mintegral/msdk/video/module/MintegralContainerView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V");
    }

    private void a(int i) {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/video/module/MintegralContainerView;->a(I)V");
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/video/module/MintegralContainerView;->a(I)V");
            safedk_MintegralContainerView_a_2f372a3552bd9b2619ffa9ec4350a63d(i);
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/video/module/MintegralContainerView;->a(I)V");
        }
    }

    private static void a(View view) {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/video/module/MintegralContainerView;->a(Landroid/view/View;)V");
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/video/module/MintegralContainerView;->a(Landroid/view/View;)V");
            safedk_MintegralContainerView_a_73cf408383830b058313a57486da8e66(view);
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/video/module/MintegralContainerView;->a(Landroid/view/View;)V");
        }
    }

    private void a(Integer num) {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/video/module/MintegralContainerView;->a(Ljava/lang/Integer;)V");
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/video/module/MintegralContainerView;->a(Ljava/lang/Integer;)V");
            safedk_MintegralContainerView_a_4092bbb835eeb5716d5d7c0913bb3de8(num);
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/video/module/MintegralContainerView;->a(Ljava/lang/Integer;)V");
        }
    }

    private void b() {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/video/module/MintegralContainerView;->b()V");
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/video/module/MintegralContainerView;->b()V");
            safedk_MintegralContainerView_b_5223a19b18a109e24bc33463936408d5();
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/video/module/MintegralContainerView;->b()V");
        }
    }

    private void c() {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/video/module/MintegralContainerView;->c()V");
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/video/module/MintegralContainerView;->c()V");
            safedk_MintegralContainerView_c_5db0329adf7b9e56dc837a2c9921bf15();
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/video/module/MintegralContainerView;->c()V");
        }
    }

    private void d() {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/video/module/MintegralContainerView;->d()V");
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/video/module/MintegralContainerView;->d()V");
            safedk_MintegralContainerView_d_8f9773499cbd8869da99350d8312e8b2();
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/video/module/MintegralContainerView;->d()V");
        }
    }

    @Override // android.view.ViewGroup
    public void addView(View view) {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/video/module/MintegralContainerView;->addView(Landroid/view/View;)V");
        if (!DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            super.addView(view);
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/video/module/MintegralContainerView;->addView(Landroid/view/View;)V");
        safedk_MintegralContainerView_addView_9bf0f88e6c67b5dc84ae17e2f50d3199(view);
        startTimeStats.stopMeasure("Lcom/mintegral/msdk/video/module/MintegralContainerView;->addView(Landroid/view/View;)V");
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public void addView(View view, ViewGroup.LayoutParams layoutParams) {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/video/module/MintegralContainerView;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V");
        if (!DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            super.addView(view, layoutParams);
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/video/module/MintegralContainerView;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V");
        safedk_MintegralContainerView_addView_0c9c7422a87d9572b8207c89a73d51f0(view, layoutParams);
        startTimeStats.stopMeasure("Lcom/mintegral/msdk/video/module/MintegralContainerView;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V");
    }

    public boolean canBackPress() {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/video/module/MintegralContainerView;->canBackPress()Z");
        if (!DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/video/module/MintegralContainerView;->canBackPress()Z");
        boolean zSafedk_MintegralContainerView_canBackPress_ac725152e5cc7e23853c95cb5b46996d = safedk_MintegralContainerView_canBackPress_ac725152e5cc7e23853c95cb5b46996d();
        startTimeStats.stopMeasure("Lcom/mintegral/msdk/video/module/MintegralContainerView;->canBackPress()Z");
        return zSafedk_MintegralContainerView_canBackPress_ac725152e5cc7e23853c95cb5b46996d;
    }

    @Override // com.mintegral.msdk.video.module.MintegralBaseView
    public void defaultShow() {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/video/module/MintegralContainerView;->defaultShow()V");
        if (!DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            super.defaultShow();
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/video/module/MintegralContainerView;->defaultShow()V");
        safedk_MintegralContainerView_defaultShow_4b5fd083d5dab8ede3f35cc47c8052bf();
        startTimeStats.stopMeasure("Lcom/mintegral/msdk/video/module/MintegralContainerView;->defaultShow()V");
    }

    @Override // com.mintegral.msdk.video.js.d
    public boolean endCardShowing() {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/video/module/MintegralContainerView;->endCardShowing()Z");
        if (!DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/video/module/MintegralContainerView;->endCardShowing()Z");
        boolean zSafedk_MintegralContainerView_endCardShowing_422555628c7b8df06fef9a3023af2d46 = safedk_MintegralContainerView_endCardShowing_422555628c7b8df06fef9a3023af2d46();
        startTimeStats.stopMeasure("Lcom/mintegral/msdk/video/module/MintegralContainerView;->endCardShowing()Z");
        return zSafedk_MintegralContainerView_endCardShowing_422555628c7b8df06fef9a3023af2d46;
    }

    public boolean endcardIsPlayable() {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/video/module/MintegralContainerView;->endcardIsPlayable()Z");
        if (!DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/video/module/MintegralContainerView;->endcardIsPlayable()Z");
        boolean zSafedk_MintegralContainerView_endcardIsPlayable_0c30ccc928baafc21906b0973e688ddb = safedk_MintegralContainerView_endcardIsPlayable_0c30ccc928baafc21906b0973e688ddb();
        startTimeStats.stopMeasure("Lcom/mintegral/msdk/video/module/MintegralContainerView;->endcardIsPlayable()Z");
        return zSafedk_MintegralContainerView_endcardIsPlayable_0c30ccc928baafc21906b0973e688ddb;
    }

    public String getUnitID() {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/video/module/MintegralContainerView;->getUnitID()Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/video/module/MintegralContainerView;->getUnitID()Ljava/lang/String;");
        String strSafedk_MintegralContainerView_getUnitID_ee29cc17a3d64393f38dc0c89015dfc1 = safedk_MintegralContainerView_getUnitID_ee29cc17a3d64393f38dc0c89015dfc1();
        startTimeStats.stopMeasure("Lcom/mintegral/msdk/video/module/MintegralContainerView;->getUnitID()Ljava/lang/String;");
        return strSafedk_MintegralContainerView_getUnitID_ee29cc17a3d64393f38dc0c89015dfc1;
    }

    public int getVideoInteractiveType() {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/video/module/MintegralContainerView;->getVideoInteractiveType()I");
        if (!DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            return 0;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/video/module/MintegralContainerView;->getVideoInteractiveType()I");
        int iSafedk_MintegralContainerView_getVideoInteractiveType_4c1e4ec42ffce11da701710b30f829ae = safedk_MintegralContainerView_getVideoInteractiveType_4c1e4ec42ffce11da701710b30f829ae();
        startTimeStats.stopMeasure("Lcom/mintegral/msdk/video/module/MintegralContainerView;->getVideoInteractiveType()I");
        return iSafedk_MintegralContainerView_getVideoInteractiveType_4c1e4ec42ffce11da701710b30f829ae;
    }

    @Override // com.mintegral.msdk.video.module.MintegralBaseView
    public void init(Context context) {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/video/module/MintegralContainerView;->init(Landroid/content/Context;)V");
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/video/module/MintegralContainerView;->init(Landroid/content/Context;)V");
            safedk_MintegralContainerView_init_6da8abc92b7197b0acf006e73c82550f(context);
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/video/module/MintegralContainerView;->init(Landroid/content/Context;)V");
        }
    }

    public void install(CampaignEx campaignEx) {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/video/module/MintegralContainerView;->install(Lcom/mintegral/msdk/base/entity/CampaignEx;)V");
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/video/module/MintegralContainerView;->install(Lcom/mintegral/msdk/base/entity/CampaignEx;)V");
            safedk_MintegralContainerView_install_34b0178c94e3ccaf5ce36d6639e68cfe(campaignEx);
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/video/module/MintegralContainerView;->install(Lcom/mintegral/msdk/base/entity/CampaignEx;)V");
        }
    }

    public boolean isLast() {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/video/module/MintegralContainerView;->isLast()Z");
        if (!DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/video/module/MintegralContainerView;->isLast()Z");
        boolean zSafedk_MintegralContainerView_isLast_51498fa532d28d47537bada3a0447fd1 = safedk_MintegralContainerView_isLast_51498fa532d28d47537bada3a0447fd1();
        startTimeStats.stopMeasure("Lcom/mintegral/msdk/video/module/MintegralContainerView;->isLast()Z");
        return zSafedk_MintegralContainerView_isLast_51498fa532d28d47537bada3a0447fd1;
    }

    public boolean miniCardLoaded() {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/video/module/MintegralContainerView;->miniCardLoaded()Z");
        if (!DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/video/module/MintegralContainerView;->miniCardLoaded()Z");
        boolean zSafedk_MintegralContainerView_miniCardLoaded_2751f93d232feef2fa1df1d5f7e2fdcb = safedk_MintegralContainerView_miniCardLoaded_2751f93d232feef2fa1df1d5f7e2fdcb();
        startTimeStats.stopMeasure("Lcom/mintegral/msdk/video/module/MintegralContainerView;->miniCardLoaded()Z");
        return zSafedk_MintegralContainerView_miniCardLoaded_2751f93d232feef2fa1df1d5f7e2fdcb;
    }

    @Override // com.mintegral.msdk.video.module.MintegralBaseView, android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/video/module/MintegralContainerView;->onConfigurationChanged(Landroid/content/res/Configuration;)V");
        if (!DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            super.onConfigurationChanged(configuration);
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/video/module/MintegralContainerView;->onConfigurationChanged(Landroid/content/res/Configuration;)V");
        safedk_MintegralContainerView_onConfigurationChanged_14d02338758f6f9aafc147a9ddfc28bf(configuration);
        startTimeStats.stopMeasure("Lcom/mintegral/msdk/video/module/MintegralContainerView;->onConfigurationChanged(Landroid/content/res/Configuration;)V");
    }

    @Override // com.mintegral.msdk.video.module.MintegralBaseView, android.widget.RelativeLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        } else {
            setMeasuredDimension(0, 0);
        }
    }

    public void orientation(Configuration configuration) {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/video/module/MintegralContainerView;->orientation(Landroid/content/res/Configuration;)V");
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/video/module/MintegralContainerView;->orientation(Landroid/content/res/Configuration;)V");
            safedk_MintegralContainerView_orientation_6ac67fce4da6d65f2c93e8d08f2e3c7c(configuration);
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/video/module/MintegralContainerView;->orientation(Landroid/content/res/Configuration;)V");
        }
    }

    public void preLoadData() {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/video/module/MintegralContainerView;->preLoadData()V");
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/video/module/MintegralContainerView;->preLoadData()V");
            safedk_MintegralContainerView_preLoadData_6bf816e6dcf01bd67f24d83270388cfc();
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/video/module/MintegralContainerView;->preLoadData()V");
        }
    }

    @Override // com.mintegral.msdk.video.js.d
    public void readyStatus(int i) {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/video/module/MintegralContainerView;->readyStatus(I)V");
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/video/module/MintegralContainerView;->readyStatus(I)V");
            safedk_MintegralContainerView_readyStatus_3dbae467c37393f63512f5a0ecc55e79(i);
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/video/module/MintegralContainerView;->readyStatus(I)V");
        }
    }

    public void setCloseDelayTime(int i) {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/video/module/MintegralContainerView;->setCloseDelayTime(I)V");
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/video/module/MintegralContainerView;->setCloseDelayTime(I)V");
            safedk_MintegralContainerView_setCloseDelayTime_6b4ad2ce249becb78ff06f8bb0816e5b(i);
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/video/module/MintegralContainerView;->setCloseDelayTime(I)V");
        }
    }

    public void setEndscreenType(int i) {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/video/module/MintegralContainerView;->setEndscreenType(I)V");
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/video/module/MintegralContainerView;->setEndscreenType(I)V");
            safedk_MintegralContainerView_setEndscreenType_058919e56b1a91cbc3e6f321fee33bcd(i);
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/video/module/MintegralContainerView;->setEndscreenType(I)V");
        }
    }

    @Override // com.mintegral.msdk.video.module.MintegralBaseView
    public void setNotifyListener(a aVar) {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/video/module/MintegralContainerView;->setNotifyListener(Lcom/mintegral/msdk/video/module/a/a;)V");
        if (!DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            super.setNotifyListener(aVar);
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/video/module/MintegralContainerView;->setNotifyListener(Lcom/mintegral/msdk/video/module/a/a;)V");
        safedk_MintegralContainerView_setNotifyListener_b55727d0246b161f6be0a55fce431cd0(aVar);
        startTimeStats.stopMeasure("Lcom/mintegral/msdk/video/module/MintegralContainerView;->setNotifyListener(Lcom/mintegral/msdk/video/module/a/a;)V");
    }

    public void setUnitID(String str) {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/video/module/MintegralContainerView;->setUnitID(Ljava/lang/String;)V");
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/video/module/MintegralContainerView;->setUnitID(Ljava/lang/String;)V");
            safedk_MintegralContainerView_setUnitID_10a6183530007ed8b6eebdd24f02a281(str);
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/video/module/MintegralContainerView;->setUnitID(Ljava/lang/String;)V");
        }
    }

    public void setVideoInteractiveType(int i) {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/video/module/MintegralContainerView;->setVideoInteractiveType(I)V");
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/video/module/MintegralContainerView;->setVideoInteractiveType(I)V");
            safedk_MintegralContainerView_setVideoInteractiveType_f43ebd0fc91140dfaf83d18dd102289a(i);
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/video/module/MintegralContainerView;->setVideoInteractiveType(I)V");
        }
    }

    @Override // com.mintegral.msdk.video.js.d
    public void showEndcard(int i) {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/video/module/MintegralContainerView;->showEndcard(I)V");
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/video/module/MintegralContainerView;->showEndcard(I)V");
            safedk_MintegralContainerView_showEndcard_da9c9f9e14e3e7ca0361b739d3582be3(i);
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/video/module/MintegralContainerView;->showEndcard(I)V");
        }
    }

    public void showPlayableView() {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/video/module/MintegralContainerView;->showPlayableView()V");
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/video/module/MintegralContainerView;->showPlayableView()V");
            safedk_MintegralContainerView_showPlayableView_82cff7b3833458838d19d4362758ea11();
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/video/module/MintegralContainerView;->showPlayableView()V");
        }
    }

    @Override // com.mintegral.msdk.video.js.d
    public void showVideoClickView(int i) {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/video/module/MintegralContainerView;->showVideoClickView(I)V");
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/video/module/MintegralContainerView;->showVideoClickView(I)V");
            safedk_MintegralContainerView_showVideoClickView_6474a82dc39a4e134ad7af3504e42290(i);
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/video/module/MintegralContainerView;->showVideoClickView(I)V");
        }
    }

    @Override // com.mintegral.msdk.video.js.f
    public void toggleCloseBtn(int i) {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/video/module/MintegralContainerView;->toggleCloseBtn(I)V");
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/video/module/MintegralContainerView;->toggleCloseBtn(I)V");
            safedk_MintegralContainerView_toggleCloseBtn_f2b2092fa589b34e724ba1f2ab3e76a8(i);
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/video/module/MintegralContainerView;->toggleCloseBtn(I)V");
        }
    }

    public void webviewshow() {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/video/module/MintegralContainerView;->webviewshow()V");
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/video/module/MintegralContainerView;->webviewshow()V");
            safedk_MintegralContainerView_webviewshow_ea78f958ecb2df36465b32c978dfa5cb();
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/video/module/MintegralContainerView;->webviewshow()V");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private MintegralContainerView(Context p1, StartTimeStats p2) {
        super(p1);
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/video/module/MintegralContainerView;-><init>(Landroid/content/Context;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.mintegral.msdk|Lcom/mintegral/msdk/video/module/MintegralContainerView;-><init>(Landroid/content/Context;)V")) {
            return;
        }
        super(p1);
        this.o = 1;
        this.p = -1;
        this.q = false;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private MintegralContainerView(Context p1, AttributeSet p2, StartTimeStats p3) {
        super(p1, p2);
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/video/module/MintegralContainerView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.mintegral.msdk|Lcom/mintegral/msdk/video/module/MintegralContainerView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V")) {
            return;
        }
        super(p1, p2);
        this.o = 1;
        this.p = -1;
        this.q = false;
    }

    public void safedk_MintegralContainerView_init_6da8abc92b7197b0acf006e73c82550f(Context p0) {
        setVisibility(0);
    }

    public void safedk_MintegralContainerView_onConfigurationChanged_14d02338758f6f9aafc147a9ddfc28bf(Configuration p0) {
        super.onConfigurationChanged(p0);
        MintegralBaseView[] mintegralBaseViewArr = {this.f, this.g, this.h, this.i, this.j, this.k, this.l};
        for (int i = 0; i < 7; i++) {
            MintegralBaseView mintegralBaseView = mintegralBaseViewArr[i];
            if (mintegralBaseView != null && (mintegralBaseView instanceof MintegralClickMiniCardView)) {
                mintegralBaseView.onSelfConfigurationChanged(p0);
            } else if (mintegralBaseView != null && mintegralBaseView.getVisibility() == 0 && mintegralBaseView.getParent() != null && !isLast()) {
                mintegralBaseView.onSelfConfigurationChanged(p0);
            }
        }
    }

    public void safedk_MintegralContainerView_preLoadData_6bf816e6dcf01bd67f24d83270388cfc() {
        if (this.b != null) {
            if (this.b.getPlayable_ads_without_video() != 2) {
                a(this.n);
                a(Integer.valueOf(this.b.getVideo_end_type()));
                return;
            }
            if (this.f == null) {
                this.f = new MintegralPlayableView(this.a);
            }
            this.f.setCloseDelayShowTime(this.p);
            this.f.setCampaign(this.b);
            this.f.setNotifyListener(new i(this.d) { // from class: com.mintegral.msdk.video.module.MintegralContainerView.1
                @Override // com.mintegral.msdk.video.module.a.a.i, com.mintegral.msdk.video.module.a.a.f, com.mintegral.msdk.video.module.a.a
                public final void a(int i, Object obj) {
                    super.a(i, obj);
                    if (i == 100) {
                        MintegralContainerView.this.webviewshow();
                        MintegralContainerView.this.onConfigurationChanged(MintegralContainerView.this.getResources().getConfiguration());
                    }
                }
            });
            this.f.preLoadData();
        }
    }

    public void safedk_MintegralContainerView_showPlayableView_82cff7b3833458838d19d4362758ea11() {
        if (this.b != null) {
            removeAllViews();
            setMatchParent();
            if (this.f == null) {
                preLoadData();
            }
            MintegralPlayableView mintegralPlayableView = this.f;
            if (mintegralPlayableView != null) {
                addView(mintegralPlayableView);
            }
            if (this.f != null) {
                this.f.setUnitId(this.m);
            }
            bringToFront();
        }
    }

    public void safedk_MintegralContainerView_showVideoClickView_6474a82dc39a4e134ad7af3504e42290(int p0) {
        if (this.b != null) {
            switch (p0) {
                case -1:
                    if (isLast() || endCardShowing()) {
                        return;
                    }
                    break;
                case 0:
                default:
                    return;
                case 1:
                    if (this.j != null && this.j.getParent() != null) {
                        removeView(this.j);
                    }
                    if (this.h != null && this.h.getParent() != null) {
                        removeView(this.h);
                    }
                    if (this.g == null || this.g.getParent() == null) {
                        setWrapContent();
                        ViewGroup.LayoutParams layoutParams = getLayoutParams();
                        if (layoutParams instanceof RelativeLayout.LayoutParams) {
                            ((RelativeLayout.LayoutParams) layoutParams).addRule(12, -1);
                        }
                        if (this.g == null) {
                            a(-1);
                        }
                        MintegralClickCTAView mintegralClickCTAView = this.g;
                        if (mintegralClickCTAView != null) {
                            addView(mintegralClickCTAView);
                        }
                    }
                    if (isLast()) {
                        bringToFront();
                        return;
                    }
                    return;
                case 2:
                    if (this.g != null && this.g.getParent() != null) {
                        removeView(this.g);
                    }
                    if (this.h == null || this.h.getParent() == null) {
                        setMatchParent();
                        c();
                    }
                    if (miniCardLoaded()) {
                        if (this.j != null && this.j.getParent() != null) {
                            removeView(this.j);
                        }
                        this.d.a(112, "");
                        if (this.b != null && !this.b.isHasReportAdTrackPause()) {
                            this.b.setHasReportAdTrackPause(true);
                            com.mintegral.msdk.video.module.b.a.f(this.a, this.b);
                        }
                        bringToFront();
                        webviewshow();
                        onConfigurationChanged(getResources().getConfiguration());
                        return;
                    }
                    break;
            }
            d();
        }
    }

    public void safedk_MintegralContainerView_showEndcard_da9c9f9e14e3e7ca0361b739d3582be3(int p0) {
        if (this.b != null) {
            switch (p0) {
                case 1:
                    this.d.a(104, "");
                    break;
                case 2:
                default:
                    removeAllViews();
                    setMatchParent();
                    bringToFront();
                    if (this.o != 2) {
                        b();
                    } else {
                        if (this.j == null) {
                            a((Integer) 2);
                        }
                        if (this.j != null && this.j.isLoadSuccess()) {
                            View view = this.j;
                            if (view != null) {
                                addView(view);
                            }
                            webviewshow();
                            onConfigurationChanged(getResources().getConfiguration());
                            this.j.excuteTask();
                        } else {
                            b();
                        }
                        if (this.j != null) {
                            this.j.setUnitId(this.m);
                        }
                    }
                    break;
                case 3:
                    removeAllViews();
                    setMatchParent();
                    if (this.k == null) {
                        a((Integer) 3);
                    }
                    RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
                    layoutParams.addRule(13, -1);
                    View view2 = this.k;
                    if (view2 != null) {
                        addView(view2, layoutParams);
                    }
                    this.k.notifyShowListener();
                    bringToFront();
                    break;
                case 4:
                    this.d.a(113, "");
                    removeAllViews();
                    setMatchParent();
                    if (this.l == null) {
                        a((Integer) 4);
                    }
                    this.l.preLoadData();
                    View view3 = this.l;
                    if (view3 != null) {
                        addView(view3);
                    }
                    bringToFront();
                    break;
                case 5:
                    this.d.a(106, "");
                    break;
            }
        }
        this.q = true;
    }

    public boolean safedk_MintegralContainerView_endCardShowing_422555628c7b8df06fef9a3023af2d46() {
        return this.q;
    }

    public boolean safedk_MintegralContainerView_miniCardLoaded_2751f93d232feef2fa1df1d5f7e2fdcb() {
        return this.h != null && this.h.isLoadSuccess();
    }

    public void safedk_MintegralContainerView_toggleCloseBtn_f2b2092fa589b34e724ba1f2ab3e76a8(int p0) {
        if (this.f != null) {
            this.f.toggleCloseBtn(p0);
        }
        if (this.j != null) {
            this.j.toggleCloseBtn(p0);
        }
    }

    public void safedk_MintegralContainerView_readyStatus_3dbae467c37393f63512f5a0ecc55e79(int p0) {
        if (this.j != null) {
            this.j.readyStatus(p0);
        }
    }

    public void safedk_MintegralContainerView_webviewshow_ea78f958ecb2df36465b32c978dfa5cb() {
        MintegralH5EndCardView[] mintegralH5EndCardViewArr = {this.f, this.h, this.j};
        for (int i = 0; i < 3; i++) {
            MintegralH5EndCardView mintegralH5EndCardView = mintegralH5EndCardViewArr[i];
            if (mintegralH5EndCardView != null && mintegralH5EndCardView.getVisibility() == 0 && mintegralH5EndCardView.getParent() != null && !isLast()) {
                mintegralH5EndCardView.webviewshow();
            }
        }
    }

    public void safedk_MintegralContainerView_install_34b0178c94e3ccaf5ce36d6639e68cfe(CampaignEx p0) {
        this.d.a(105, p0);
    }

    public void safedk_MintegralContainerView_orientation_6ac67fce4da6d65f2c93e8d08f2e3c7c(Configuration p0) {
        MintegralH5EndCardView[] mintegralH5EndCardViewArr = {this.f, this.h, this.j};
        for (int i = 0; i < 3; i++) {
            MintegralH5EndCardView mintegralH5EndCardView = mintegralH5EndCardViewArr[i];
            if (mintegralH5EndCardView != null && mintegralH5EndCardView.getVisibility() == 0) {
                mintegralH5EndCardView.orientation(getResources().getConfiguration());
            }
        }
    }

    public void safedk_MintegralContainerView_setNotifyListener_b55727d0246b161f6be0a55fce431cd0(a p0) {
        super.setNotifyListener(p0);
        MintegralBaseView[] mintegralBaseViewArr = {this.f, this.g, this.h, this.i, this.j, this.k, this.l};
        for (int i = 0; i < 7; i++) {
            MintegralBaseView mintegralBaseView = mintegralBaseViewArr[i];
            if (mintegralBaseView != null) {
                if (mintegralBaseView instanceof MintegralClickMiniCardView) {
                    mintegralBaseView.setNotifyListener(new g(this.h, p0));
                } else {
                    mintegralBaseView.setNotifyListener(new i(p0));
                }
            }
        }
    }

    public void safedk_MintegralContainerView_defaultShow_4b5fd083d5dab8ede3f35cc47c8052bf() {
        super.defaultShow();
    }

    public void safedk_MintegralContainerView_addView_9bf0f88e6c67b5dc84ae17e2f50d3199(View p0) {
        if (p0 != null) {
            a(p0);
            if (p0 != null) {
                super.addView(p0);
                return;
            }
            return;
        }
        h.d(MintegralBaseView.TAG, "view is null");
    }

    public void safedk_MintegralContainerView_addView_0c9c7422a87d9572b8207c89a73d51f0(View p0, ViewGroup.LayoutParams p1) {
        if (p0 != null) {
            a(p0);
            if (p0 != null) {
                super.addView(p0, p1);
                return;
            }
            return;
        }
        h.d(MintegralBaseView.TAG, "view is null");
    }

    public boolean safedk_MintegralContainerView_canBackPress_ac725152e5cc7e23853c95cb5b46996d() {
        if (this.i != null) {
            return true;
        }
        if (this.j != null) {
            return this.j.canBackPress();
        }
        if (this.l != null) {
            return this.l.canBackPress();
        }
        if (this.f == null) {
            return false;
        }
        return this.f.canBackPress();
    }

    public boolean safedk_MintegralContainerView_endcardIsPlayable_0c30ccc928baafc21906b0973e688ddb() {
        return this.j != null && this.j.isPlayable();
    }

    public String safedk_MintegralContainerView_getUnitID_ee29cc17a3d64393f38dc0c89015dfc1() {
        return this.m;
    }

    public void safedk_MintegralContainerView_setUnitID_10a6183530007ed8b6eebdd24f02a281(String p0) {
        this.m = p0;
    }

    public void safedk_MintegralContainerView_setVideoInteractiveType_f43ebd0fc91140dfaf83d18dd102289a(int p0) {
        this.n = p0;
    }

    public void safedk_MintegralContainerView_setEndscreenType_058919e56b1a91cbc3e6f321fee33bcd(int p0) {
        this.o = p0;
    }

    public int safedk_MintegralContainerView_getVideoInteractiveType_4c1e4ec42ffce11da701710b30f829ae() {
        return this.n;
    }

    public void safedk_MintegralContainerView_setCloseDelayTime_6b4ad2ce249becb78ff06f8bb0816e5b(int p0) {
        this.p = p0;
    }

    private static void safedk_MintegralContainerView_a_73cf408383830b058313a57486da8e66(View p0) {
        if (p0 != null) {
            try {
                ViewGroup viewGroup = (ViewGroup) p0.getParent();
                if (viewGroup != null) {
                    viewGroup.removeView(p0);
                }
            } catch (Throwable th) {
                h.c(MintegralBaseView.TAG, th.getMessage(), th);
            }
        }
    }

    private void safedk_MintegralContainerView_b_5223a19b18a109e24bc33463936408d5() {
        this.o = 1;
        if (this.i == null) {
            a((Integer) 2);
        }
        MintegralNativeEndCardView mintegralNativeEndCardView = this.i;
        if (mintegralNativeEndCardView != null) {
            addView(mintegralNativeEndCardView);
        }
        onConfigurationChanged(getResources().getConfiguration());
        this.i.notifyShowListener();
        bringToFront();
    }

    private void safedk_MintegralContainerView_c_5db0329adf7b9e56dc837a2c9921bf15() {
        if (this.h == null) {
            a(-2);
        }
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
        layoutParams.addRule(13, -1);
        View view = this.h;
        if (view != null) {
            addView(view, layoutParams);
        }
    }

    private void safedk_MintegralContainerView_a_4092bbb835eeb5716d5d7c0913bb3de8(Integer p0) {
        if (this.b != null) {
            if (p0 == null) {
                p0 = Integer.valueOf(this.b.getVideo_end_type());
            }
            if (!isLast()) {
                d();
            }
            switch (p0.intValue()) {
                case 1:
                case 5:
                    break;
                case 2:
                default:
                    if (this.o == 2) {
                        if (this.j == null) {
                            this.j = new MintegralH5EndCardView(this.a);
                        }
                        this.j.setCampaign(this.b);
                        this.j.setCloseDelayShowTime(this.p);
                        this.j.setNotifyListener(new i(this.d));
                        this.j.preLoadData();
                        h.a(MintegralBaseView.TAG, "preload H5Endcard and addview");
                        MintegralH5EndCardView mintegralH5EndCardView = this.j;
                        if (mintegralH5EndCardView != null) {
                            addView(mintegralH5EndCardView);
                        }
                    } else {
                        if (this.i == null) {
                            this.i = new MintegralNativeEndCardView(this.a);
                        }
                        this.i.setCampaign(this.b);
                        this.i.setUnitId(this.m);
                        this.i.setNotifyListener(new i(this.d));
                        this.i.preLoadData();
                    }
                    break;
                case 3:
                    if (this.k == null) {
                        this.k = new MintegralVastEndCardView(this.a);
                    }
                    this.k.setCampaign(this.b);
                    this.k.setNotifyListener(new l(this.d));
                    this.k.preLoadData();
                    break;
                case 4:
                    if (this.l == null) {
                        this.l = new MintegralLandingPageView(this.a);
                    }
                    this.l.setCampaign(this.b);
                    this.l.setNotifyListener(new i(this.d));
                    break;
            }
        }
    }

    public boolean safedk_MintegralContainerView_isLast_51498fa532d28d47537bada3a0447fd1() {
        ViewGroup viewGroup = (ViewGroup) getParent();
        return viewGroup != null && viewGroup.indexOfChild(this) == 0;
    }

    private void safedk_MintegralContainerView_d_8f9773499cbd8869da99350d8312e8b2() {
        int i = 0;
        ViewGroup viewGroup = (ViewGroup) getParent();
        if (viewGroup == null) {
            return;
        }
        int i2 = 0;
        while (true) {
            int i3 = i;
            if (i3 < viewGroup.getChildCount()) {
                View childAt = viewGroup.getChildAt(i2);
                if (!(childAt instanceof MintegralContainerView)) {
                    viewGroup.bringChildToFront(childAt);
                } else {
                    i2++;
                }
                i = i3 + 1;
            } else {
                return;
            }
        }
    }

    private void safedk_MintegralContainerView_a_2f372a3552bd9b2619ffa9ec4350a63d(int p0) {
        switch (p0) {
            case -3:
                break;
            case -2:
                if (this.b != null && this.b.getVideo_end_type() == 2) {
                    if (this.h == null) {
                        this.h = new MintegralClickMiniCardView(this.a);
                    }
                    this.h.setCampaign(this.b);
                    this.h.setNotifyListener(new g(this.h, this.d));
                    this.h.preLoadData();
                    setMatchParent();
                    c();
                    d();
                    break;
                }
                break;
            default:
                if (this.g == null) {
                    this.g = new MintegralClickCTAView(this.a);
                }
                this.g.setCampaign(this.b);
                this.g.setUnitId(this.m);
                this.g.setNotifyListener(new i(this.d));
                this.g.preLoadData();
                break;
        }
    }
}
