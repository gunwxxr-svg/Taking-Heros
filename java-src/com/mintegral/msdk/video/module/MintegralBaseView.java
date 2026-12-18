package com.mintegral.msdk.video.module;

import android.content.Context;
import android.content.res.Configuration;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.mintegral.msdk.base.entity.CampaignEx;
import com.mintegral.msdk.base.utils.h;
import com.mintegral.msdk.base.utils.q;
import com.mintegral.msdk.video.module.a.a;
import com.mintegral.msdk.video.module.a.a.f;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes4.dex */
public abstract class MintegralBaseView extends RelativeLayout {
    public static final String TAG = "MintegralBaseView";
    protected Context a;
    protected CampaignEx b;
    protected LayoutInflater c;
    protected a d;
    protected boolean e;

    /* JADX WARN: Illegal instructions before constructor call */
    public MintegralBaseView(Context context) {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/video/module/MintegralBaseView;-><init>(Landroid/content/Context;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, startTimeStats);
        startTimeStats.stopMeasure("Lcom/mintegral/msdk/video/module/MintegralBaseView;-><init>(Landroid/content/Context;)V");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public MintegralBaseView(Context context, AttributeSet attributeSet) {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/video/module/MintegralBaseView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, attributeSet, startTimeStats);
        startTimeStats.stopMeasure("Lcom/mintegral/msdk/video/module/MintegralBaseView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V");
    }

    protected void a() {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/video/module/MintegralBaseView;->a()V");
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/video/module/MintegralBaseView;->a()V");
            safedk_MintegralBaseView_a_7a18162c959af77f17d3666d9d6581e3();
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/video/module/MintegralBaseView;->a()V");
        }
    }

    public void defaultShow() {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/video/module/MintegralBaseView;->defaultShow()V");
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/video/module/MintegralBaseView;->defaultShow()V");
            safedk_MintegralBaseView_defaultShow_91fb65bf0546deb509f61f2d4eff2336();
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/video/module/MintegralBaseView;->defaultShow()V");
        }
    }

    public int findColor(String str) {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/video/module/MintegralBaseView;->findColor(Ljava/lang/String;)I");
        if (!DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            return 0;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/video/module/MintegralBaseView;->findColor(Ljava/lang/String;)I");
        int iSafedk_MintegralBaseView_findColor_123708229f9e93f9871848a6f1791763 = safedk_MintegralBaseView_findColor_123708229f9e93f9871848a6f1791763(str);
        startTimeStats.stopMeasure("Lcom/mintegral/msdk/video/module/MintegralBaseView;->findColor(Ljava/lang/String;)I");
        return iSafedk_MintegralBaseView_findColor_123708229f9e93f9871848a6f1791763;
    }

    public int findID(String str) {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/video/module/MintegralBaseView;->findID(Ljava/lang/String;)I");
        if (!DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            return 0;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/video/module/MintegralBaseView;->findID(Ljava/lang/String;)I");
        int iSafedk_MintegralBaseView_findID_dccc6286675672cba735189dffe51b87 = safedk_MintegralBaseView_findID_dccc6286675672cba735189dffe51b87(str);
        startTimeStats.stopMeasure("Lcom/mintegral/msdk/video/module/MintegralBaseView;->findID(Ljava/lang/String;)I");
        return iSafedk_MintegralBaseView_findID_dccc6286675672cba735189dffe51b87;
    }

    public int findLayout(String str) {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/video/module/MintegralBaseView;->findLayout(Ljava/lang/String;)I");
        if (!DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            return 0;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/video/module/MintegralBaseView;->findLayout(Ljava/lang/String;)I");
        int iSafedk_MintegralBaseView_findLayout_74296d4c36a699425962fe384809a7da = safedk_MintegralBaseView_findLayout_74296d4c36a699425962fe384809a7da(str);
        startTimeStats.stopMeasure("Lcom/mintegral/msdk/video/module/MintegralBaseView;->findLayout(Ljava/lang/String;)I");
        return iSafedk_MintegralBaseView_findLayout_74296d4c36a699425962fe384809a7da;
    }

    public CampaignEx getCampaign() {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/video/module/MintegralBaseView;->getCampaign()Lcom/mintegral/msdk/base/entity/CampaignEx;");
        if (!DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            return (CampaignEx) DexBridge.generateEmptyObject("Lcom/mintegral/msdk/base/entity/CampaignEx;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/video/module/MintegralBaseView;->getCampaign()Lcom/mintegral/msdk/base/entity/CampaignEx;");
        CampaignEx campaignExSafedk_MintegralBaseView_getCampaign_8ebd22842fa1b67233e14b092671105a = safedk_MintegralBaseView_getCampaign_8ebd22842fa1b67233e14b092671105a();
        startTimeStats.stopMeasure("Lcom/mintegral/msdk/video/module/MintegralBaseView;->getCampaign()Lcom/mintegral/msdk/base/entity/CampaignEx;");
        return campaignExSafedk_MintegralBaseView_getCampaign_8ebd22842fa1b67233e14b092671105a;
    }

    public LinearLayout.LayoutParams getParentLinearLayoutParams() {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/video/module/MintegralBaseView;->getParentLinearLayoutParams()Landroid/widget/LinearLayout$LayoutParams;");
        if (!DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            return (LinearLayout.LayoutParams) DexBridge.generateEmptyObject("Landroid/widget/LinearLayout$LayoutParams;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/video/module/MintegralBaseView;->getParentLinearLayoutParams()Landroid/widget/LinearLayout$LayoutParams;");
        LinearLayout.LayoutParams layoutParamsSafedk_MintegralBaseView_getParentLinearLayoutParams_4f131169f80aaa8f46b1e49addc9d278 = safedk_MintegralBaseView_getParentLinearLayoutParams_4f131169f80aaa8f46b1e49addc9d278();
        startTimeStats.stopMeasure("Lcom/mintegral/msdk/video/module/MintegralBaseView;->getParentLinearLayoutParams()Landroid/widget/LinearLayout$LayoutParams;");
        return layoutParamsSafedk_MintegralBaseView_getParentLinearLayoutParams_4f131169f80aaa8f46b1e49addc9d278;
    }

    public RelativeLayout.LayoutParams getParentRelativeLayoutParams() {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/video/module/MintegralBaseView;->getParentRelativeLayoutParams()Landroid/widget/RelativeLayout$LayoutParams;");
        if (!DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            return (RelativeLayout.LayoutParams) DexBridge.generateEmptyObject("Landroid/widget/RelativeLayout$LayoutParams;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/video/module/MintegralBaseView;->getParentRelativeLayoutParams()Landroid/widget/RelativeLayout$LayoutParams;");
        RelativeLayout.LayoutParams layoutParamsSafedk_MintegralBaseView_getParentRelativeLayoutParams_8188e285e667f4d99496f1ade2cdf55f = safedk_MintegralBaseView_getParentRelativeLayoutParams_8188e285e667f4d99496f1ade2cdf55f();
        startTimeStats.stopMeasure("Lcom/mintegral/msdk/video/module/MintegralBaseView;->getParentRelativeLayoutParams()Landroid/widget/RelativeLayout$LayoutParams;");
        return layoutParamsSafedk_MintegralBaseView_getParentRelativeLayoutParams_8188e285e667f4d99496f1ade2cdf55f;
    }

    public abstract void init(Context context);

    public boolean isLandscape() {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/video/module/MintegralBaseView;->isLandscape()Z");
        if (!DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/video/module/MintegralBaseView;->isLandscape()Z");
        boolean zSafedk_MintegralBaseView_isLandscape_674fe3385a84fb7d72165b2973208b2b = safedk_MintegralBaseView_isLandscape_674fe3385a84fb7d72165b2973208b2b();
        startTimeStats.stopMeasure("Lcom/mintegral/msdk/video/module/MintegralBaseView;->isLandscape()Z");
        return zSafedk_MintegralBaseView_isLandscape_674fe3385a84fb7d72165b2973208b2b;
    }

    public boolean isNotNULL(View... viewArr) {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/video/module/MintegralBaseView;->isNotNULL([Landroid/view/View;)Z");
        if (!DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/video/module/MintegralBaseView;->isNotNULL([Landroid/view/View;)Z");
        boolean zSafedk_MintegralBaseView_isNotNULL_0b67f0dfe20c5bcbaaec77f74a9d4fe0 = safedk_MintegralBaseView_isNotNULL_0b67f0dfe20c5bcbaaec77f74a9d4fe0(viewArr);
        startTimeStats.stopMeasure("Lcom/mintegral/msdk/video/module/MintegralBaseView;->isNotNULL([Landroid/view/View;)Z");
        return zSafedk_MintegralBaseView_isNotNULL_0b67f0dfe20c5bcbaaec77f74a9d4fe0;
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/video/module/MintegralBaseView;->onConfigurationChanged(Landroid/content/res/Configuration;)V");
        if (!DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            super.onConfigurationChanged(configuration);
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/video/module/MintegralBaseView;->onConfigurationChanged(Landroid/content/res/Configuration;)V");
        safedk_MintegralBaseView_onConfigurationChanged_28ad9b76d39fe34a062337e91d966f07(configuration);
        startTimeStats.stopMeasure("Lcom/mintegral/msdk/video/module/MintegralBaseView;->onConfigurationChanged(Landroid/content/res/Configuration;)V");
    }

    @Override // android.widget.RelativeLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        } else {
            setMeasuredDimension(0, 0);
        }
    }

    public void onSelfConfigurationChanged(Configuration configuration) {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/video/module/MintegralBaseView;->onSelfConfigurationChanged(Landroid/content/res/Configuration;)V");
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/video/module/MintegralBaseView;->onSelfConfigurationChanged(Landroid/content/res/Configuration;)V");
            safedk_MintegralBaseView_onSelfConfigurationChanged_bfcdd5cb9595aed277c50c609d90503f(configuration);
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/video/module/MintegralBaseView;->onSelfConfigurationChanged(Landroid/content/res/Configuration;)V");
        }
    }

    public void setCampaign(CampaignEx campaignEx) {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/video/module/MintegralBaseView;->setCampaign(Lcom/mintegral/msdk/base/entity/CampaignEx;)V");
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/video/module/MintegralBaseView;->setCampaign(Lcom/mintegral/msdk/base/entity/CampaignEx;)V");
            safedk_MintegralBaseView_setCampaign_74ef9feed414f3660f72f5d923417fc9(campaignEx);
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/video/module/MintegralBaseView;->setCampaign(Lcom/mintegral/msdk/base/entity/CampaignEx;)V");
        }
    }

    public void setLayoutParam(int i, int i2, int i3, int i4) {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/video/module/MintegralBaseView;->setLayoutParam(IIII)V");
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/video/module/MintegralBaseView;->setLayoutParam(IIII)V");
            safedk_MintegralBaseView_setLayoutParam_ad831abc91b079c017672ef9e0c0405f(i, i2, i3, i4);
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/video/module/MintegralBaseView;->setLayoutParam(IIII)V");
        }
    }

    public void setMatchParent() {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/video/module/MintegralBaseView;->setMatchParent()V");
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/video/module/MintegralBaseView;->setMatchParent()V");
            safedk_MintegralBaseView_setMatchParent_add8c38e7429156bb5b28ac328a0f4f4();
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/video/module/MintegralBaseView;->setMatchParent()V");
        }
    }

    public void setNotifyListener(a aVar) {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/video/module/MintegralBaseView;->setNotifyListener(Lcom/mintegral/msdk/video/module/a/a;)V");
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/video/module/MintegralBaseView;->setNotifyListener(Lcom/mintegral/msdk/video/module/a/a;)V");
            safedk_MintegralBaseView_setNotifyListener_864b77fc1492fa81425f22b300b5deec(aVar);
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/video/module/MintegralBaseView;->setNotifyListener(Lcom/mintegral/msdk/video/module/a/a;)V");
        }
    }

    public void setWrapContent() {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/video/module/MintegralBaseView;->setWrapContent()V");
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/video/module/MintegralBaseView;->setWrapContent()V");
            safedk_MintegralBaseView_setWrapContent_a00d60d2c8014014c2280ab6c991d6c2();
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/video/module/MintegralBaseView;->setWrapContent()V");
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    private MintegralBaseView(Context p1, StartTimeStats p2) {
        this(p1, (AttributeSet) null);
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/video/module/MintegralBaseView;-><init>(Landroid/content/Context;)V");
        if (DexBridge.startMeasureIfSDKEnabled("com.mintegral.msdk|Lcom/mintegral/msdk/video/module/MintegralBaseView;-><init>(Landroid/content/Context;)V")) {
            this(p1, (AttributeSet) null);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private MintegralBaseView(Context p1, AttributeSet p2, StartTimeStats p3) {
        super(p1, p2);
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/video/module/MintegralBaseView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.mintegral.msdk|Lcom/mintegral/msdk/video/module/MintegralBaseView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V")) {
            return;
        }
        super(p1, p2);
        this.d = new f();
        this.e = false;
        this.a = p1;
        this.c = LayoutInflater.from(p1);
        init(p1);
    }

    public void safedk_MintegralBaseView_onConfigurationChanged_28ad9b76d39fe34a062337e91d966f07(Configuration p0) {
        super.onConfigurationChanged(p0);
    }

    public void safedk_MintegralBaseView_onSelfConfigurationChanged_bfcdd5cb9595aed277c50c609d90503f(Configuration p0) {
        Log.d(TAG, "onSelfConfigurationChanged:" + p0.orientation);
    }

    public void safedk_MintegralBaseView_setNotifyListener_864b77fc1492fa81425f22b300b5deec(a p0) {
        this.d = p0;
    }

    protected void safedk_MintegralBaseView_a_7a18162c959af77f17d3666d9d6581e3() {
    }

    public void safedk_MintegralBaseView_setCampaign_74ef9feed414f3660f72f5d923417fc9(CampaignEx p0) {
        this.b = p0;
    }

    public int safedk_MintegralBaseView_findID_dccc6286675672cba735189dffe51b87(String p0) {
        return q.a(this.a.getApplicationContext(), p0, "id");
    }

    public int safedk_MintegralBaseView_findLayout_74296d4c36a699425962fe384809a7da(String p0) {
        return q.a(this.a.getApplicationContext(), p0, TtmlNode.TAG_LAYOUT);
    }

    public int safedk_MintegralBaseView_findColor_123708229f9e93f9871848a6f1791763(String p0) {
        return q.a(this.a.getApplicationContext(), p0, "color");
    }

    public boolean safedk_MintegralBaseView_isNotNULL_0b67f0dfe20c5bcbaaec77f74a9d4fe0(View[] p0) {
        if (p0 == null) {
            return false;
        }
        boolean z = false;
        for (View view : p0) {
            if (view == null) {
                return false;
            }
            z = true;
        }
        return z;
    }

    public void safedk_MintegralBaseView_setMatchParent_add8c38e7429156bb5b28ac328a0f4f4() {
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams == null) {
            setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        } else {
            layoutParams.height = -1;
            layoutParams.width = -1;
        }
    }

    public void safedk_MintegralBaseView_setWrapContent_a00d60d2c8014014c2280ab6c991d6c2() {
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams == null) {
            setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
        } else {
            layoutParams.height = -2;
            layoutParams.width = -2;
        }
    }

    public void safedk_MintegralBaseView_defaultShow_91fb65bf0546deb509f61f2d4eff2336() {
        h.a(TAG, "defaultShow");
    }

    public boolean safedk_MintegralBaseView_isLandscape_674fe3385a84fb7d72165b2973208b2b() {
        return this.a.getResources().getConfiguration().orientation == 2;
    }

    public void safedk_MintegralBaseView_setLayoutParam_ad831abc91b079c017672ef9e0c0405f(int p0, int p1, int p2, int p3) {
        RelativeLayout.LayoutParams parentRelativeLayoutParams = getParentRelativeLayoutParams();
        LinearLayout.LayoutParams parentLinearLayoutParams = getParentLinearLayoutParams();
        if (parentRelativeLayoutParams != null) {
            parentRelativeLayoutParams.topMargin = p1;
            parentRelativeLayoutParams.leftMargin = p0;
            if (p2 != -999) {
                parentRelativeLayoutParams.width = p2;
            }
            if (p3 != -999) {
                parentRelativeLayoutParams.height = p3;
            }
            setLayoutParams(parentRelativeLayoutParams);
            return;
        }
        if (parentLinearLayoutParams != null) {
            parentLinearLayoutParams.topMargin = p1;
            parentLinearLayoutParams.leftMargin = p0;
            if (p2 != -999) {
                parentLinearLayoutParams.width = p2;
            }
            if (p3 != -999) {
                parentLinearLayoutParams.height = p3;
            }
            setLayoutParams(parentLinearLayoutParams);
        }
    }

    public RelativeLayout.LayoutParams safedk_MintegralBaseView_getParentRelativeLayoutParams_8188e285e667f4d99496f1ade2cdf55f() {
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams instanceof RelativeLayout.LayoutParams) {
            return (RelativeLayout.LayoutParams) layoutParams;
        }
        return null;
    }

    public LinearLayout.LayoutParams safedk_MintegralBaseView_getParentLinearLayoutParams_4f131169f80aaa8f46b1e49addc9d278() {
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams instanceof LinearLayout.LayoutParams) {
            return (LinearLayout.LayoutParams) layoutParams;
        }
        return null;
    }

    public CampaignEx safedk_MintegralBaseView_getCampaign_8ebd22842fa1b67233e14b092671105a() {
        return this.b;
    }
}
