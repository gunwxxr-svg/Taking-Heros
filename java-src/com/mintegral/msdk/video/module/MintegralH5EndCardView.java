package com.mintegral.msdk.video.module;

import android.content.Context;
import android.content.res.Configuration;
import android.os.Handler;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Base64;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.RelativeLayout;
import com.facebook.ads.AudienceNetworkActivity;
import com.ironsource.sdk.constants.Constants;
import com.mintegral.msdk.base.b.i;
import com.mintegral.msdk.base.b.u;
import com.mintegral.msdk.base.entity.CampaignEx;
import com.mintegral.msdk.base.entity.n;
import com.mintegral.msdk.base.utils.h;
import com.mintegral.msdk.base.utils.l;
import com.mintegral.msdk.base.utils.t;
import com.mintegral.msdk.base.webview.BrowserView;
import com.mintegral.msdk.mtgjscommon.b.a;
import com.mintegral.msdk.mtgjscommon.windvane.WindVaneWebView;
import com.mintegral.msdk.mtgjscommon.windvane.g;
import com.mintegral.msdk.video.js.f;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.MintegralNetworkBridge;
import com.safedk.android.utils.Logger;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class MintegralH5EndCardView extends MintegralBaseView implements f {
    protected View f;
    protected View g;
    protected WindVaneWebView h;
    protected Handler i;
    protected String j;
    private boolean k;
    private boolean l;
    private boolean m;
    private int n;
    private boolean o;
    private int p;
    private String q;
    private long r;

    /* JADX WARN: Illegal instructions before constructor call */
    public MintegralH5EndCardView(Context context) {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/video/module/MintegralH5EndCardView;-><init>(Landroid/content/Context;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, startTimeStats);
        startTimeStats.stopMeasure("Lcom/mintegral/msdk/video/module/MintegralH5EndCardView;-><init>(Landroid/content/Context;)V");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public MintegralH5EndCardView(Context context, AttributeSet attributeSet) {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/video/module/MintegralH5EndCardView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, attributeSet, startTimeStats);
        startTimeStats.stopMeasure("Lcom/mintegral/msdk/video/module/MintegralH5EndCardView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V");
    }

    private void a(long j, boolean z) {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/video/module/MintegralH5EndCardView;->a(JZ)V");
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/video/module/MintegralH5EndCardView;->a(JZ)V");
            safedk_MintegralH5EndCardView_a_182a301f1c31fe8b1d23b3897a8c5882(j, z);
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/video/module/MintegralH5EndCardView;->a(JZ)V");
        }
    }

    static /* synthetic */ void a(MintegralH5EndCardView mintegralH5EndCardView, long j) {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/video/module/MintegralH5EndCardView;->a(Lcom/mintegral/msdk/video/module/MintegralH5EndCardView;J)V");
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/video/module/MintegralH5EndCardView;->a(Lcom/mintegral/msdk/video/module/MintegralH5EndCardView;J)V");
            safedk_MintegralH5EndCardView_a_e793cd54592f524048d9bf852371d17f(mintegralH5EndCardView, j);
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/video/module/MintegralH5EndCardView;->a(Lcom/mintegral/msdk/video/module/MintegralH5EndCardView;J)V");
        }
    }

    static /* synthetic */ boolean a(MintegralH5EndCardView mintegralH5EndCardView) {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/video/module/MintegralH5EndCardView;->a(Lcom/mintegral/msdk/video/module/MintegralH5EndCardView;)Z");
        if (!DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/video/module/MintegralH5EndCardView;->a(Lcom/mintegral/msdk/video/module/MintegralH5EndCardView;)Z");
        boolean zSafedk_MintegralH5EndCardView_a_f4037d44bfe4bdfb72aecaa2291aa5b0 = safedk_MintegralH5EndCardView_a_f4037d44bfe4bdfb72aecaa2291aa5b0(mintegralH5EndCardView);
        startTimeStats.stopMeasure("Lcom/mintegral/msdk/video/module/MintegralH5EndCardView;->a(Lcom/mintegral/msdk/video/module/MintegralH5EndCardView;)Z");
        return zSafedk_MintegralH5EndCardView_a_f4037d44bfe4bdfb72aecaa2291aa5b0;
    }

    static /* synthetic */ boolean b(MintegralH5EndCardView mintegralH5EndCardView) {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/video/module/MintegralH5EndCardView;->b(Lcom/mintegral/msdk/video/module/MintegralH5EndCardView;)Z");
        if (!DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/video/module/MintegralH5EndCardView;->b(Lcom/mintegral/msdk/video/module/MintegralH5EndCardView;)Z");
        boolean zSafedk_MintegralH5EndCardView_b_affcc748758b6dec43f3d1a9a859a0b9 = safedk_MintegralH5EndCardView_b_affcc748758b6dec43f3d1a9a859a0b9(mintegralH5EndCardView);
        startTimeStats.stopMeasure("Lcom/mintegral/msdk/video/module/MintegralH5EndCardView;->b(Lcom/mintegral/msdk/video/module/MintegralH5EndCardView;)Z");
        return zSafedk_MintegralH5EndCardView_b_affcc748758b6dec43f3d1a9a859a0b9;
    }

    static /* synthetic */ boolean c(MintegralH5EndCardView mintegralH5EndCardView) {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/video/module/MintegralH5EndCardView;->c(Lcom/mintegral/msdk/video/module/MintegralH5EndCardView;)Z");
        if (!DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/video/module/MintegralH5EndCardView;->c(Lcom/mintegral/msdk/video/module/MintegralH5EndCardView;)Z");
        boolean zSafedk_MintegralH5EndCardView_c_7b6109116edb19438ec19d4ecf289a75 = safedk_MintegralH5EndCardView_c_7b6109116edb19438ec19d4ecf289a75(mintegralH5EndCardView);
        startTimeStats.stopMeasure("Lcom/mintegral/msdk/video/module/MintegralH5EndCardView;->c(Lcom/mintegral/msdk/video/module/MintegralH5EndCardView;)Z");
        return zSafedk_MintegralH5EndCardView_c_7b6109116edb19438ec19d4ecf289a75;
    }

    @Override // com.mintegral.msdk.video.module.MintegralBaseView
    protected final void a() {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/video/module/MintegralH5EndCardView;->a()V");
        if (!DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            super.a();
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/video/module/MintegralH5EndCardView;->a()V");
        safedk_MintegralH5EndCardView_a_cea97f974167e0b91ae480b3993b6411();
        startTimeStats.stopMeasure("Lcom/mintegral/msdk/video/module/MintegralH5EndCardView;->a()V");
    }

    protected RelativeLayout.LayoutParams b() {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/video/module/MintegralH5EndCardView;->b()Landroid/widget/RelativeLayout$LayoutParams;");
        if (!DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            return (RelativeLayout.LayoutParams) DexBridge.generateEmptyObject("Landroid/widget/RelativeLayout$LayoutParams;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/video/module/MintegralH5EndCardView;->b()Landroid/widget/RelativeLayout$LayoutParams;");
        RelativeLayout.LayoutParams layoutParamsSafedk_MintegralH5EndCardView_b_417ef034789dead027b430969236be98 = safedk_MintegralH5EndCardView_b_417ef034789dead027b430969236be98();
        startTimeStats.stopMeasure("Lcom/mintegral/msdk/video/module/MintegralH5EndCardView;->b()Landroid/widget/RelativeLayout$LayoutParams;");
        return layoutParamsSafedk_MintegralH5EndCardView_b_417ef034789dead027b430969236be98;
    }

    protected void c() {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/video/module/MintegralH5EndCardView;->c()V");
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/video/module/MintegralH5EndCardView;->c()V");
            safedk_MintegralH5EndCardView_c_2e5a53cf09fc89dbe6c88216ef558734();
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/video/module/MintegralH5EndCardView;->c()V");
        }
    }

    public boolean canBackPress() {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/video/module/MintegralH5EndCardView;->canBackPress()Z");
        if (!DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/video/module/MintegralH5EndCardView;->canBackPress()Z");
        boolean zSafedk_MintegralH5EndCardView_canBackPress_09fd3466af8d9c8138c6fa41001cdd5d = safedk_MintegralH5EndCardView_canBackPress_09fd3466af8d9c8138c6fa41001cdd5d();
        startTimeStats.stopMeasure("Lcom/mintegral/msdk/video/module/MintegralH5EndCardView;->canBackPress()Z");
        return zSafedk_MintegralH5EndCardView_canBackPress_09fd3466af8d9c8138c6fa41001cdd5d;
    }

    protected String d() {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/video/module/MintegralH5EndCardView;->d()Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/video/module/MintegralH5EndCardView;->d()Ljava/lang/String;");
        String strSafedk_MintegralH5EndCardView_d_eab247f9be704acaa6cff68d48810369 = safedk_MintegralH5EndCardView_d_eab247f9be704acaa6cff68d48810369();
        startTimeStats.stopMeasure("Lcom/mintegral/msdk/video/module/MintegralH5EndCardView;->d()Ljava/lang/String;");
        return strSafedk_MintegralH5EndCardView_d_eab247f9be704acaa6cff68d48810369;
    }

    @Override // com.mintegral.msdk.video.module.MintegralBaseView
    public void defaultShow() {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/video/module/MintegralH5EndCardView;->defaultShow()V");
        if (!DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            super.defaultShow();
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/video/module/MintegralH5EndCardView;->defaultShow()V");
        safedk_MintegralH5EndCardView_defaultShow_54e57ef8167b1333c8ed585e088df319();
        startTimeStats.stopMeasure("Lcom/mintegral/msdk/video/module/MintegralH5EndCardView;->defaultShow()V");
    }

    public void excuteEndCardShowTask(int i) {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/video/module/MintegralH5EndCardView;->excuteEndCardShowTask(I)V");
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/video/module/MintegralH5EndCardView;->excuteEndCardShowTask(I)V");
            safedk_MintegralH5EndCardView_excuteEndCardShowTask_a014c90c3796f0bb5e56b5058626ecc4(i);
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/video/module/MintegralH5EndCardView;->excuteEndCardShowTask(I)V");
        }
    }

    public void excuteTask() {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/video/module/MintegralH5EndCardView;->excuteTask()V");
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/video/module/MintegralH5EndCardView;->excuteTask()V");
            safedk_MintegralH5EndCardView_excuteTask_c9e60416a41d53f8cb4a73aa7bc6994f();
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/video/module/MintegralH5EndCardView;->excuteTask()V");
        }
    }

    @Override // com.mintegral.msdk.video.module.MintegralBaseView
    public void init(Context context) {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/video/module/MintegralH5EndCardView;->init(Landroid/content/Context;)V");
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/video/module/MintegralH5EndCardView;->init(Landroid/content/Context;)V");
            safedk_MintegralH5EndCardView_init_c62d5baa6b1311cb5e3b6a686939959c(context);
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/video/module/MintegralH5EndCardView;->init(Landroid/content/Context;)V");
        }
    }

    public void install(CampaignEx campaignEx) {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/video/module/MintegralH5EndCardView;->install(Lcom/mintegral/msdk/base/entity/CampaignEx;)V");
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/video/module/MintegralH5EndCardView;->install(Lcom/mintegral/msdk/base/entity/CampaignEx;)V");
            safedk_MintegralH5EndCardView_install_a02b9270a5db2cbc5ae5b98736501dfc(campaignEx);
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/video/module/MintegralH5EndCardView;->install(Lcom/mintegral/msdk/base/entity/CampaignEx;)V");
        }
    }

    public boolean isLoadSuccess() {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/video/module/MintegralH5EndCardView;->isLoadSuccess()Z");
        if (!DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/video/module/MintegralH5EndCardView;->isLoadSuccess()Z");
        boolean zSafedk_MintegralH5EndCardView_isLoadSuccess_da8f0c5d44f2f6116d09f6cd49e492dd = safedk_MintegralH5EndCardView_isLoadSuccess_da8f0c5d44f2f6116d09f6cd49e492dd();
        startTimeStats.stopMeasure("Lcom/mintegral/msdk/video/module/MintegralH5EndCardView;->isLoadSuccess()Z");
        return zSafedk_MintegralH5EndCardView_isLoadSuccess_da8f0c5d44f2f6116d09f6cd49e492dd;
    }

    public boolean isPlayable() {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/video/module/MintegralH5EndCardView;->isPlayable()Z");
        if (!DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/video/module/MintegralH5EndCardView;->isPlayable()Z");
        boolean zSafedk_MintegralH5EndCardView_isPlayable_85a98bff4c506cc846b42bd72aeca77a = safedk_MintegralH5EndCardView_isPlayable_85a98bff4c506cc846b42bd72aeca77a();
        startTimeStats.stopMeasure("Lcom/mintegral/msdk/video/module/MintegralH5EndCardView;->isPlayable()Z");
        return zSafedk_MintegralH5EndCardView_isPlayable_85a98bff4c506cc846b42bd72aeca77a;
    }

    @Override // com.mintegral.msdk.video.module.MintegralBaseView, android.widget.RelativeLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        } else {
            setMeasuredDimension(0, 0);
        }
    }

    @Override // com.mintegral.msdk.video.module.MintegralBaseView
    public void onSelfConfigurationChanged(Configuration configuration) {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/video/module/MintegralH5EndCardView;->onSelfConfigurationChanged(Landroid/content/res/Configuration;)V");
        if (!DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            super.onSelfConfigurationChanged(configuration);
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/video/module/MintegralH5EndCardView;->onSelfConfigurationChanged(Landroid/content/res/Configuration;)V");
        safedk_MintegralH5EndCardView_onSelfConfigurationChanged_96d052b3d5e23de4a483ae0fb3deba7e(configuration);
        startTimeStats.stopMeasure("Lcom/mintegral/msdk/video/module/MintegralH5EndCardView;->onSelfConfigurationChanged(Landroid/content/res/Configuration;)V");
    }

    public void orientation(Configuration configuration) {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/video/module/MintegralH5EndCardView;->orientation(Landroid/content/res/Configuration;)V");
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/video/module/MintegralH5EndCardView;->orientation(Landroid/content/res/Configuration;)V");
            safedk_MintegralH5EndCardView_orientation_720ce92d62ddd1a3227530617483443b(configuration);
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/video/module/MintegralH5EndCardView;->orientation(Landroid/content/res/Configuration;)V");
        }
    }

    public void preLoadData() {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/video/module/MintegralH5EndCardView;->preLoadData()V");
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/video/module/MintegralH5EndCardView;->preLoadData()V");
            safedk_MintegralH5EndCardView_preLoadData_17c6e1383ffff484fb0a6d9e7c45b00d();
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/video/module/MintegralH5EndCardView;->preLoadData()V");
        }
    }

    public void readyStatus(int i) {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/video/module/MintegralH5EndCardView;->readyStatus(I)V");
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/video/module/MintegralH5EndCardView;->readyStatus(I)V");
            safedk_MintegralH5EndCardView_readyStatus_5bea22e18bb6219216a087cdf5fde875(i);
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/video/module/MintegralH5EndCardView;->readyStatus(I)V");
        }
    }

    public void setCloseDelayShowTime(int i) {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/video/module/MintegralH5EndCardView;->setCloseDelayShowTime(I)V");
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/video/module/MintegralH5EndCardView;->setCloseDelayShowTime(I)V");
            safedk_MintegralH5EndCardView_setCloseDelayShowTime_e8449eef641221c1e266886c22346cc9(i);
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/video/module/MintegralH5EndCardView;->setCloseDelayShowTime(I)V");
        }
    }

    public void setCloseVisible(int i) {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/video/module/MintegralH5EndCardView;->setCloseVisible(I)V");
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/video/module/MintegralH5EndCardView;->setCloseVisible(I)V");
            safedk_MintegralH5EndCardView_setCloseVisible_76695a52b6b914f8d152e65e6e9e6917(i);
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/video/module/MintegralH5EndCardView;->setCloseVisible(I)V");
        }
    }

    public void setHtmlSource(String str) {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/video/module/MintegralH5EndCardView;->setHtmlSource(Ljava/lang/String;)V");
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/video/module/MintegralH5EndCardView;->setHtmlSource(Ljava/lang/String;)V");
            safedk_MintegralH5EndCardView_setHtmlSource_5933c3a755f6a51b2b56d06f0efdba18(str);
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/video/module/MintegralH5EndCardView;->setHtmlSource(Ljava/lang/String;)V");
        }
    }

    public void setUnitId(String str) {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/video/module/MintegralH5EndCardView;->setUnitId(Ljava/lang/String;)V");
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/video/module/MintegralH5EndCardView;->setUnitId(Ljava/lang/String;)V");
            safedk_MintegralH5EndCardView_setUnitId_5939f153b765484353116252418d8293(str);
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/video/module/MintegralH5EndCardView;->setUnitId(Ljava/lang/String;)V");
        }
    }

    @Override // com.mintegral.msdk.video.js.f
    public void toggleCloseBtn(int i) {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/video/module/MintegralH5EndCardView;->toggleCloseBtn(I)V");
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/video/module/MintegralH5EndCardView;->toggleCloseBtn(I)V");
            safedk_MintegralH5EndCardView_toggleCloseBtn_20bab6d03dcef207bf5391849788c380(i);
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/video/module/MintegralH5EndCardView;->toggleCloseBtn(I)V");
        }
    }

    public void webviewshow() {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/video/module/MintegralH5EndCardView;->webviewshow()V");
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/video/module/MintegralH5EndCardView;->webviewshow()V");
            safedk_MintegralH5EndCardView_webviewshow_f10d2002a3a391ffee7ceedc760a1142();
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/video/module/MintegralH5EndCardView;->webviewshow()V");
        }
    }

    static void safedk_MintegralH5EndCardView_a_e793cd54592f524048d9bf852371d17f(MintegralH5EndCardView p0, long p1) {
        p0.a(p1, true);
    }

    static boolean safedk_MintegralH5EndCardView_a_f4037d44bfe4bdfb72aecaa2291aa5b0(MintegralH5EndCardView p0) {
        return p0.l;
    }

    static boolean safedk_MintegralH5EndCardView_b_affcc748758b6dec43f3d1a9a859a0b9(MintegralH5EndCardView p0) {
        p0.k = true;
        return true;
    }

    static boolean safedk_MintegralH5EndCardView_c_7b6109116edb19438ec19d4ecf289a75(MintegralH5EndCardView p0) {
        p0.l = true;
        return true;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private MintegralH5EndCardView(Context p1, StartTimeStats p2) {
        super(p1);
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/video/module/MintegralH5EndCardView;-><init>(Landroid/content/Context;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.mintegral.msdk|Lcom/mintegral/msdk/video/module/MintegralH5EndCardView;-><init>(Landroid/content/Context;)V")) {
            return;
        }
        super(p1);
        this.i = new Handler();
        this.k = false;
        this.l = false;
        this.m = false;
        this.n = -1;
        this.o = false;
        this.p = 1;
        this.r = 0L;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private MintegralH5EndCardView(Context p1, AttributeSet p2, StartTimeStats p3) {
        super(p1, p2);
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/video/module/MintegralH5EndCardView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.mintegral.msdk|Lcom/mintegral/msdk/video/module/MintegralH5EndCardView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V")) {
            return;
        }
        super(p1, p2);
        this.i = new Handler();
        this.k = false;
        this.l = false;
        this.m = false;
        this.n = -1;
        this.o = false;
        this.p = 1;
        this.r = 0L;
    }

    public void safedk_MintegralH5EndCardView_onSelfConfigurationChanged_96d052b3d5e23de4a483ae0fb3deba7e(Configuration p0) {
        super.onSelfConfigurationChanged(p0);
        orientation(p0);
    }

    public void safedk_MintegralH5EndCardView_init_c62d5baa6b1311cb5e3b6a686939959c(Context p0) {
        int iFindLayout = findLayout("mintegral_reward_endcard_h5");
        if (iFindLayout >= 0) {
            this.f = this.c.inflate(iFindLayout, (ViewGroup) null);
            View view = this.f;
            this.g = view.findViewById(findID("mintegral_windwv_close"));
            this.h = (WindVaneWebView) view.findViewById(findID("mintegral_windwv_content"));
            this.e = isNotNULL(this.g, this.h);
            View view2 = this.f;
            RelativeLayout.LayoutParams layoutParamsB = b();
            if (view2 != null) {
                addView(view2, layoutParamsB);
            }
            a();
            c();
        }
    }

    protected void safedk_MintegralH5EndCardView_a_cea97f974167e0b91ae480b3993b6411() {
        super.a();
        if (this.e) {
            this.g.setOnClickListener(new View.OnClickListener() { // from class: com.mintegral.msdk.video.module.MintegralH5EndCardView.1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    MintegralH5EndCardView.this.d.a(103, "");
                }
            });
        }
    }

    public void safedk_MintegralH5EndCardView_preLoadData_17c6e1383ffff484fb0a6d9e7c45b00d() {
        int iA = 20;
        String strD = d();
        if (this.e && this.b != null && !TextUtils.isEmpty(strD)) {
            BrowserView.MTGDownloadListener mTGDownloadListener = new BrowserView.MTGDownloadListener(this.b);
            mTGDownloadListener.setTitle(this.b.getAppName());
            this.h.setDownloadListener(mTGDownloadListener);
            setCloseVisible(8);
            this.h.setWebViewListener(new a() { // from class: com.mintegral.msdk.video.module.MintegralH5EndCardView.2
                @Override // com.mintegral.msdk.mtgjscommon.b.a, com.mintegral.msdk.mtgjscommon.windvane.c
                public final void a(WebView webView, String str) {
                    super.a(webView, str);
                    if (!MintegralH5EndCardView.a(MintegralH5EndCardView.this)) {
                        MintegralH5EndCardView.b(MintegralH5EndCardView.this);
                        h.a(MintegralBaseView.TAG, "onPageFinished,url:" + str);
                        MintegralH5EndCardView.this.d.a(100, "");
                    }
                }

                @Override // com.mintegral.msdk.mtgjscommon.b.a, com.mintegral.msdk.mtgjscommon.windvane.c
                public final void a(WebView webView, int i, String str, String str2) {
                    super.a(webView, i, str, str2);
                    if (!MintegralH5EndCardView.a(MintegralH5EndCardView.this)) {
                        h.a(MintegralBaseView.TAG, "onReceivedError,url:" + str2);
                        MintegralH5EndCardView.this.d.a(102, i + "description");
                        MintegralH5EndCardView.c(MintegralH5EndCardView.this);
                    }
                }
            });
            try {
                this.r = System.currentTimeMillis();
                String str = this.b.getendcard_url();
                if (this.m && t.b(str) && str.contains("wfr=1")) {
                    h.d(MintegralBaseView.TAG, "需要上报endcard加载时间");
                    String[] strArrSplit = str.split(Constants.RequestParameters.AMPERSAND);
                    if (strArrSplit != null && strArrSplit.length > 0) {
                        for (String str2 : strArrSplit) {
                            if (t.b(str2) && str2.contains("to") && str2.split(Constants.RequestParameters.EQUAL) != null && str2.split(Constants.RequestParameters.EQUAL).length > 0) {
                                iA = l.a((Object) str2.split(Constants.RequestParameters.EQUAL)[1]);
                                h.b(MintegralBaseView.TAG, "从url获取的waitingtime:" + iA);
                                break;
                            }
                        }
                    }
                    if (iA >= 0) {
                        excuteEndCardShowTask(iA);
                        h.b(MintegralBaseView.TAG, "开启excuteEndCardShowTask:" + iA);
                    } else {
                        excuteEndCardShowTask(20);
                        h.b(MintegralBaseView.TAG, "开启excuteEndCardShowTask: 20s def");
                    }
                }
            } catch (Throwable th) {
                h.c(MintegralBaseView.TAG, th.getMessage(), th);
            }
            setHtmlSource(com.mintegral.msdk.videocommon.download.h.a().a(strD));
            if (TextUtils.isEmpty(this.j)) {
                h.a(MintegralBaseView.TAG, "load url:" + strD);
                MintegralNetworkBridge.webviewLoadUrl(this.h, strD);
                return;
            } else {
                h.a(MintegralBaseView.TAG, "load html...");
                MintegralNetworkBridge.webviewLoadDataWithBaseURL(this.h, strD, this.j, AudienceNetworkActivity.WEBVIEW_MIME_TYPE, "UTF-8", null);
                return;
            }
        }
        this.d.a(101, "");
    }

    public void safedk_MintegralH5EndCardView_defaultShow_54e57ef8167b1333c8ed585e088df319() {
        super.defaultShow();
    }

    public void safedk_MintegralH5EndCardView_install_a02b9270a5db2cbc5ae5b98736501dfc(CampaignEx p0) {
    }

    public void safedk_MintegralH5EndCardView_toggleCloseBtn_20bab6d03dcef207bf5391849788c380(int p0) {
        int visibility = this.g.getVisibility();
        switch (p0) {
            case 1:
                visibility = 0;
                break;
            case 2:
                visibility = 8;
                break;
        }
        setCloseVisible(visibility);
    }

    public void safedk_MintegralH5EndCardView_readyStatus_5bea22e18bb6219216a087cdf5fde875(int p0) {
        h.b(MintegralBaseView.TAG, "h5EncardView readyStatus:" + p0 + " 正常上报");
        this.p = p0;
        a(System.currentTimeMillis() - this.r, false);
    }

    public void safedk_MintegralH5EndCardView_webviewshow_f10d2002a3a391ffee7ceedc760a1142() {
        try {
            h.a(MintegralBaseView.TAG, "webviewshow");
            g.a();
            g.a(this.h, "webviewshow", "");
            this.d.a(109, "");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void safedk_MintegralH5EndCardView_orientation_720ce92d62ddd1a3227530617483443b(Configuration p0) {
        try {
            JSONObject jSONObject = new JSONObject();
            if (p0.orientation == 2) {
                jSONObject.put("orientation", "landscape");
            } else {
                jSONObject.put("orientation", "portrait");
            }
            String strEncodeToString = Base64.encodeToString(jSONObject.toString().getBytes(), 2);
            g.a();
            g.a(this.h, "orientation", strEncodeToString);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public boolean safedk_MintegralH5EndCardView_canBackPress_09fd3466af8d9c8138c6fa41001cdd5d() {
        return this.g != null && this.g.getVisibility() == 0;
    }

    public boolean safedk_MintegralH5EndCardView_isLoadSuccess_da8f0c5d44f2f6116d09f6cd49e492dd() {
        return this.k;
    }

    public void safedk_MintegralH5EndCardView_setUnitId_5939f153b765484353116252418d8293(String p0) {
        this.q = p0;
    }

    public void safedk_MintegralH5EndCardView_setCloseDelayShowTime_e8449eef641221c1e266886c22346cc9(int p0) {
        this.n = p0;
    }

    public void safedk_MintegralH5EndCardView_setHtmlSource_5933c3a755f6a51b2b56d06f0efdba18(String p0) {
        this.j = p0;
    }

    public void safedk_MintegralH5EndCardView_setCloseVisible_76695a52b6b914f8d152e65e6e9e6917(int p0) {
        if (this.e) {
            this.g.setVisibility(p0);
        }
    }

    protected RelativeLayout.LayoutParams safedk_MintegralH5EndCardView_b_417ef034789dead027b430969236be98() {
        return new RelativeLayout.LayoutParams(-1, -1);
    }

    protected void safedk_MintegralH5EndCardView_c_2e5a53cf09fc89dbe6c88216ef558734() {
        if (this.e) {
            setMatchParent();
        }
    }

    protected String safedk_MintegralH5EndCardView_d_eab247f9be704acaa6cff68d48810369() {
        if (this.b != null) {
            String str = this.b.getendcard_url();
            if (!t.a(str)) {
                this.m = true;
                String strA = com.mintegral.msdk.videocommon.download.g.a().a(str);
                if (TextUtils.isEmpty(strA)) {
                    h.b(MintegralBaseView.TAG, "getURL playable=true endcard本地资源地址为空拿服务端地址:" + str);
                    return str;
                }
                h.b(MintegralBaseView.TAG, "getURL playable=true 资源不为空endcard地址:" + strA);
                return strA;
            }
            this.m = false;
            String endScreenUrl = this.b.getEndScreenUrl();
            h.d(MintegralBaseView.TAG, "getURL playable=false endscreenurl兜底:" + endScreenUrl);
            return endScreenUrl;
        }
        h.d(MintegralBaseView.TAG, "getURL playable=false url为空");
        return null;
    }

    public void safedk_MintegralH5EndCardView_excuteTask_c9e60416a41d53f8cb4a73aa7bc6994f() {
        if (!this.m && this.n >= 0) {
            this.i.postDelayed(new Runnable() { // from class: com.mintegral.msdk.video.module.MintegralH5EndCardView.3
                @Override // java.lang.Runnable
                public final void run() {
                    MintegralH5EndCardView.this.setCloseVisible(0);
                }
            }, this.n * 1000);
        }
    }

    public void safedk_MintegralH5EndCardView_excuteEndCardShowTask_a014c90c3796f0bb5e56b5058626ecc4(final int p0) {
        this.i.postDelayed(new Runnable() { // from class: com.mintegral.msdk.video.module.MintegralH5EndCardView.4
            @Override // java.lang.Runnable
            public final void run() {
                h.b(MintegralBaseView.TAG, "endcard 加载等待结束 开始插入数据库");
                MintegralH5EndCardView.a(MintegralH5EndCardView.this, p0 * 1000);
            }
        }, p0 * 1000);
    }

    private void safedk_MintegralH5EndCardView_a_182a301f1c31fe8b1d23b3897a8c5882(long p0, boolean p1) {
        try {
            if (this.o) {
                h.b(MintegralBaseView.TAG, "insertEndCardReadyState hasInsertLoadEndCardReport true return");
                return;
            }
            this.o = true;
            u uVarA = u.a(i.a(com.mintegral.msdk.base.controller.a.d().i()));
            String str = "2";
            if (t.b(this.b.getendcard_url()) && this.b.getendcard_url().contains(".zip")) {
                str = "1";
            }
            int i = 10;
            String str2 = "ready yes";
            if (p1) {
                i = 12;
                str2 = "ready timeout";
            } else if (this.p == 2) {
                i = 11;
                str2 = "ready no";
            }
            uVarA.a(new n("2000043", i, String.valueOf(p0), this.b.getendcard_url(), this.b.getId(), this.q, str2, str));
            h.b(MintegralBaseView.TAG, "insertEndCardReadyState result:" + i + " endCardLoadTime:" + p0 + " endcardurl:" + this.b.getendcard_url() + "  id:" + this.b.getId() + "  unitid:" + this.q + "  reason:" + str2 + "  type:" + str);
        } catch (Throwable th) {
            h.c(MintegralBaseView.TAG, th.getMessage(), th);
        }
    }

    public boolean safedk_MintegralH5EndCardView_isPlayable_85a98bff4c506cc846b42bd72aeca77a() {
        return this.m;
    }
}
