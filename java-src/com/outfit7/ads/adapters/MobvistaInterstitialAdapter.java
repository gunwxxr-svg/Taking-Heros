package com.outfit7.ads.adapters;

import android.app.Activity;
import android.content.Context;
import com.mintegral.msdk.MIntegralConstans;
import com.mintegral.msdk.MIntegralSDK;
import com.mintegral.msdk.out.InterstitialListener;
import com.mintegral.msdk.out.MIntegralSDKFactory;
import com.mintegral.msdk.out.MTGInterstitialHandler;
import com.mintegral.msdk.system.a;
import com.outfit7.ads.interfaces.O7AdType;
import com.outfit7.ads.interfaces.O7LoadStatus;
import com.outfit7.funnetworks.util.NonObfuscatable;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class MobvistaInterstitialAdapter extends FullpageAdapter<GridParams> implements InterstitialListener {
    private MTGInterstitialHandler mInterstitialHandler;

    public static a safedk_MIntegralSDKFactory_getMIntegralSDK_d0547dae2c93ef6bcfc11d54a1580dfb() {
        Logger.d("Mintegral|SafeDK: Call> Lcom/mintegral/msdk/out/MIntegralSDKFactory;->getMIntegralSDK()Lcom/mintegral/msdk/system/a;");
        if (!DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/out/MIntegralSDKFactory;->getMIntegralSDK()Lcom/mintegral/msdk/system/a;");
        a mIntegralSDK = MIntegralSDKFactory.getMIntegralSDK();
        startTimeStats.stopMeasure("Lcom/mintegral/msdk/out/MIntegralSDKFactory;->getMIntegralSDK()Lcom/mintegral/msdk/system/a;");
        return mIntegralSDK;
    }

    public static Map safedk_MIntegralSDK_getMTGConfigurationMap_2bec602eb2e4ac1388815601117e2890(MIntegralSDK p0, String p1, String p2) {
        Logger.d("Mintegral|SafeDK: Call> Lcom/mintegral/msdk/MIntegralSDK;->getMTGConfigurationMap(Ljava/lang/String;Ljava/lang/String;)Ljava/util/Map;");
        if (!DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            return (Map) DexBridge.generateEmptyObject("Ljava/util/Map;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/MIntegralSDK;->getMTGConfigurationMap(Ljava/lang/String;Ljava/lang/String;)Ljava/util/Map;");
        Map<String, String> mTGConfigurationMap = p0.getMTGConfigurationMap(p1, p2);
        startTimeStats.stopMeasure("Lcom/mintegral/msdk/MIntegralSDK;->getMTGConfigurationMap(Ljava/lang/String;Ljava/lang/String;)Ljava/util/Map;");
        return mTGConfigurationMap;
    }

    public static void safedk_MIntegralSDK_init_4c19d481d213b337163412ef01d161a6(MIntegralSDK p0, Map p1, Context p2) {
        Logger.d("Mintegral|SafeDK: Call> Lcom/mintegral/msdk/MIntegralSDK;->init(Ljava/util/Map;Landroid/content/Context;)V");
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/MIntegralSDK;->init(Ljava/util/Map;Landroid/content/Context;)V");
            p0.init((Map<String, String>) p1, p2);
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/MIntegralSDK;->init(Ljava/util/Map;Landroid/content/Context;)V");
        }
    }

    public static MTGInterstitialHandler safedk_MTGInterstitialHandler_init_d6796627d6e74c1d804b2171a796cd04(Context p0, Map p1) {
        Logger.d("Mintegral|SafeDK: Call> Lcom/mintegral/msdk/out/MTGInterstitialHandler;-><init>(Landroid/content/Context;Ljava/util/Map;)V");
        if (!DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/out/MTGInterstitialHandler;-><init>(Landroid/content/Context;Ljava/util/Map;)V");
        MTGInterstitialHandler mTGInterstitialHandler = new MTGInterstitialHandler(p0, p1);
        startTimeStats.stopMeasure("Lcom/mintegral/msdk/out/MTGInterstitialHandler;-><init>(Landroid/content/Context;Ljava/util/Map;)V");
        return mTGInterstitialHandler;
    }

    public static void safedk_MTGInterstitialHandler_preload_9697b77a3f9d51acfcbb56cb794c3393(MTGInterstitialHandler p0) {
        Logger.d("Mintegral|SafeDK: Call> Lcom/mintegral/msdk/out/MTGInterstitialHandler;->preload()V");
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/out/MTGInterstitialHandler;->preload()V");
            p0.preload();
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/out/MTGInterstitialHandler;->preload()V");
        }
    }

    public static void safedk_MTGInterstitialHandler_setInterstitialListener_67f362bbe09a8a15fed23753864b4cef(MTGInterstitialHandler p0, InterstitialListener p1) {
        Logger.d("Mintegral|SafeDK: Call> Lcom/mintegral/msdk/out/MTGInterstitialHandler;->setInterstitialListener(Lcom/mintegral/msdk/out/InterstitialListener;)V");
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/out/MTGInterstitialHandler;->setInterstitialListener(Lcom/mintegral/msdk/out/InterstitialListener;)V");
            p0.setInterstitialListener(p1);
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/out/MTGInterstitialHandler;->setInterstitialListener(Lcom/mintegral/msdk/out/InterstitialListener;)V");
        }
    }

    public static void safedk_MTGInterstitialHandler_show_baa3cbc2e724f516ecff4876768bdbd3(MTGInterstitialHandler p0) {
        Logger.d("Mintegral|SafeDK: Call> Lcom/mintegral/msdk/out/MTGInterstitialHandler;->show()V");
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/out/MTGInterstitialHandler;->show()V");
            p0.show();
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/out/MTGInterstitialHandler;->show()V");
        }
    }

    public MobvistaInterstitialAdapter(Context context, String gridName, O7AdType adType) {
        super(context, gridName, adType);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.outfit7.ads.adapters.BaseAdapter
    public void setup(Activity activity) {
        super.setup(activity);
        MIntegralSDK sdk = safedk_MIntegralSDKFactory_getMIntegralSDK_d0547dae2c93ef6bcfc11d54a1580dfb();
        Map<String, String> Map = safedk_MIntegralSDK_getMTGConfigurationMap_2bec602eb2e4ac1388815601117e2890(sdk, ((GridParams) getGridParams()).appId, ((GridParams) getGridParams()).sign);
        safedk_MIntegralSDK_init_4c19d481d213b337163412ef01d161a6(sdk, Map, activity);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.outfit7.ads.adapters.BaseAdapter
    public void fetch(Activity activity) {
        HashMap<String, Object> hashMap = new HashMap<>();
        hashMap.put(MIntegralConstans.PROPERTIES_UNIT_ID, ((GridParams) getGridParams()).unitId);
        this.mInterstitialHandler = safedk_MTGInterstitialHandler_init_d6796627d6e74c1d804b2171a796cd04(activity.getApplicationContext(), hashMap);
        safedk_MTGInterstitialHandler_setInterstitialListener_67f362bbe09a8a15fed23753864b4cef(this.mInterstitialHandler, this);
        safedk_MTGInterstitialHandler_preload_9697b77a3f9d51acfcbb56cb794c3393(this.mInterstitialHandler);
    }

    @Override // com.outfit7.ads.adapters.BaseAdapter
    public void show(Activity activity) {
        safedk_MTGInterstitialHandler_show_baa3cbc2e724f516ecff4876768bdbd3(this.mInterstitialHandler);
    }

    @Override // com.mintegral.msdk.out.InterstitialListener
    public void onInterstitialLoadSuccess() {
        super.onAdLoadSuccess();
    }

    @Override // com.mintegral.msdk.out.InterstitialListener
    public void onInterstitialLoadFail(String s) {
        super.onAdLoadFailed(O7LoadStatus.OTHER);
    }

    @Override // com.mintegral.msdk.out.InterstitialListener
    public void onInterstitialShowSuccess() {
        super.onAdShowSuccess();
    }

    @Override // com.mintegral.msdk.out.InterstitialListener
    public void onInterstitialShowFail(String s) {
        super.onAdShowFail();
    }

    @Override // com.mintegral.msdk.out.InterstitialListener
    public void onInterstitialClosed() {
        super.onAdClosed(false);
    }

    @Override // com.mintegral.msdk.out.InterstitialListener
    public void onInterstitialAdClick() {
        super.onAdClicked();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.outfit7.ads.interfaces.Adapter
    public String getPlacementId() {
        return ((GridParams) getGridParams()).unitId;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.outfit7.ads.adapters.BaseAdapter
    public GridParams newGridParams() {
        return new GridParams();
    }

    public static class GridParams extends BaseAdapter.GridParams implements NonObfuscatable {
        public String appId;
        public String sign;
        public String unitId;

        public GridParams() {
        }

        public GridParams(String unitId, String appId, String sign) {
            this.unitId = unitId;
            this.appId = appId;
            this.sign = sign;
        }

        @Override // com.outfit7.ads.adapters.BaseAdapter.GridParams
        protected String getParams() {
            return "unitId=" + this.unitId + ", appId=" + this.appId + ", sign=" + this.sign;
        }
    }
}
