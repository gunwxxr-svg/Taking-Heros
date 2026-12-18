package com.outfit7.ads.adapters;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import com.mopub.mobileads.MoPubErrorCode;
import com.mopub.mobileads.MoPubView;
import com.outfit7.ads.interfaces.O7AdType;
import com.outfit7.ads.interfaces.O7LoadStatus;
import com.outfit7.funnetworks.FunNetworks;
import com.outfit7.funnetworks.util.Logger;
import com.outfit7.funnetworks.util.NonObfuscatable;
import com.outfit7.funnetworks.util.Util;
import com.outfit7.talkingfriends.ad.AdParams;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import java.io.IOException;
import java.util.Calendar;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class MoPubBannerAdapter extends BannerAdapter<GridParams> implements MoPubView.BannerAdListener {
    private static final String TAG = Logger.createTag(MoPubBannerAdapter.class);
    private MoPubView adView;
    private String installedApps;
    private boolean isMopubFirst;

    public static void safedk_MoPubView_loadAd_1558504dae3c99fc7d600d5e892a5a72(MoPubView p0) {
        com.safedk.android.utils.Logger.d("MoPub|SafeDK: Call> Lcom/mopub/mobileads/MoPubView;->loadAd()V");
        if (DexBridge.isSDKEnabled("com.mopub")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mopub", "Lcom/mopub/mobileads/MoPubView;->loadAd()V");
            p0.loadAd();
            startTimeStats.stopMeasure("Lcom/mopub/mobileads/MoPubView;->loadAd()V");
        }
    }

    public static void safedk_MoPubView_setAdUnitId_c713b8f470902204dc8aecf4fb97e2f7(MoPubView p0, String p1) {
        com.safedk.android.utils.Logger.d("MoPub|SafeDK: Call> Lcom/mopub/mobileads/MoPubView;->setAdUnitId(Ljava/lang/String;)V");
        if (DexBridge.isSDKEnabled("com.mopub")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mopub", "Lcom/mopub/mobileads/MoPubView;->setAdUnitId(Ljava/lang/String;)V");
            p0.setAdUnitId(p1);
            startTimeStats.stopMeasure("Lcom/mopub/mobileads/MoPubView;->setAdUnitId(Ljava/lang/String;)V");
        }
    }

    public static void safedk_MoPubView_setAutorefreshEnabled_9ad42e46908bfce22890973b36d7008c(MoPubView p0, boolean p1) {
        com.safedk.android.utils.Logger.d("MoPub|SafeDK: Call> Lcom/mopub/mobileads/MoPubView;->setAutorefreshEnabled(Z)V");
        if (DexBridge.isSDKEnabled("com.mopub")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mopub", "Lcom/mopub/mobileads/MoPubView;->setAutorefreshEnabled(Z)V");
            p0.setAutorefreshEnabled(p1);
            startTimeStats.stopMeasure("Lcom/mopub/mobileads/MoPubView;->setAutorefreshEnabled(Z)V");
        }
    }

    public static void safedk_MoPubView_setBannerAdListener_73585919101ead82001120f665abe39e(MoPubView p0, MoPubView.BannerAdListener p1) {
        com.safedk.android.utils.Logger.d("MoPub|SafeDK: Call> Lcom/mopub/mobileads/MoPubView;->setBannerAdListener(Lcom/mopub/mobileads/MoPubView$BannerAdListener;)V");
        if (DexBridge.isSDKEnabled("com.mopub")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mopub", "Lcom/mopub/mobileads/MoPubView;->setBannerAdListener(Lcom/mopub/mobileads/MoPubView$BannerAdListener;)V");
            p0.setBannerAdListener(p1);
            startTimeStats.stopMeasure("Lcom/mopub/mobileads/MoPubView;->setBannerAdListener(Lcom/mopub/mobileads/MoPubView$BannerAdListener;)V");
        }
    }

    public static void safedk_MoPubView_setKeywords_5c4ca3189d32efe9ec14f42d83f8ee54(MoPubView p0, String p1) {
        com.safedk.android.utils.Logger.d("MoPub|SafeDK: Call> Lcom/mopub/mobileads/MoPubView;->setKeywords(Ljava/lang/String;)V");
        if (DexBridge.isSDKEnabled("com.mopub")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mopub", "Lcom/mopub/mobileads/MoPubView;->setKeywords(Ljava/lang/String;)V");
            p0.setKeywords(p1);
            startTimeStats.stopMeasure("Lcom/mopub/mobileads/MoPubView;->setKeywords(Ljava/lang/String;)V");
        }
    }

    public static void safedk_MoPubView_setTesting_3a495aafd9077e3897d3250f47a35b17(MoPubView p0, boolean p1) {
        com.safedk.android.utils.Logger.d("MoPub|SafeDK: Call> Lcom/mopub/mobileads/MoPubView;->setTesting(Z)V");
        if (DexBridge.isSDKEnabled("com.mopub")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mopub", "Lcom/mopub/mobileads/MoPubView;->setTesting(Z)V");
            p0.setTesting(p1);
            startTimeStats.stopMeasure("Lcom/mopub/mobileads/MoPubView;->setTesting(Z)V");
        }
    }

    public static MoPubErrorCode safedk_getSField_MoPubErrorCode_NO_FILL_1fbe3a1acae7fea251c1430eaafa7ed8() {
        com.safedk.android.utils.Logger.d("MoPub|SafeDK: SField> Lcom/mopub/mobileads/MoPubErrorCode;->NO_FILL:Lcom/mopub/mobileads/MoPubErrorCode;");
        if (!DexBridge.isSDKEnabled("com.mopub")) {
            return (MoPubErrorCode) DexBridge.generateEmptyObject("Lcom/mopub/mobileads/MoPubErrorCode;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mopub", "Lcom/mopub/mobileads/MoPubErrorCode;->NO_FILL:Lcom/mopub/mobileads/MoPubErrorCode;");
        MoPubErrorCode moPubErrorCode = MoPubErrorCode.NO_FILL;
        startTimeStats.stopMeasure("Lcom/mopub/mobileads/MoPubErrorCode;->NO_FILL:Lcom/mopub/mobileads/MoPubErrorCode;");
        return moPubErrorCode;
    }

    public MoPubBannerAdapter(Context context, String gridName, O7AdType adType) throws Throwable {
        super(context, gridName, adType);
        this.isMopubFirst = false;
        try {
            String gridData = Util.retrieveData(context, "gridData");
            this.installedApps = Util.getIas(context, gridData);
        } catch (IOException e) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private String getId(boolean isTest) {
        if (isTest) {
            String id = AdParams.MoPub.testBannerUnitID;
            return id;
        }
        String id2 = ((GridParams) getGridParams()).placement;
        return id2;
    }

    @Override // com.outfit7.ads.adapters.BaseAdapter
    public void fetch(Activity activity) {
        this.adView = new MoPubView(activity);
        safedk_MoPubView_setBannerAdListener_73585919101ead82001120f665abe39e(this.adView, this);
        safedk_MoPubView_setTesting_3a495aafd9077e3897d3250f47a35b17(this.adView, isTestMode());
        safedk_MoPubView_setAutorefreshEnabled_9ad42e46908bfce22890973b36d7008c(this.adView, false);
        safedk_MoPubView_setAdUnitId_c713b8f470902204dc8aecf4fb97e2f7(this.adView, getId(isTestMode()));
        safedk_MoPubView_setKeywords_5c4ca3189d32efe9ec14f42d83f8ee54(this.adView, getKeywords(activity));
        safedk_MoPubView_loadAd_1558504dae3c99fc7d600d5e892a5a72(this.adView);
    }

    protected String getUserID(Activity activity) {
        return Util.getUniqueUserID(activity);
    }

    public MoPubBannerAdapter enableMopubFirstMode() {
        this.isMopubFirst = true;
        return this;
    }

    private String getKeywords(Activity activity) {
        int yob;
        Map<String, String> params = new HashMap<>();
        if (this.installedApps != null) {
            String[] apps = this.installedApps.split(",");
            for (String app : apps) {
                params.put(app, "1");
            }
        }
        if (this.isMopubFirst) {
            params.put("o7mopubfirst", getGridIndex() == 0 ? "1" : "0");
        }
        params.put("o7seqcount", "" + getGridIndex());
        params.put("o7w", "" + getWidth());
        params.put("o7h", "" + getHeight());
        params.put("o7v", FunNetworks.getVersion());
        params.put("o7lc", Locale.getDefault().getLanguage());
        params.put("o7wifi", "" + Util.isWifi(activity));
        params.put("o7appid", "" + activity.getPackageName());
        if (getAgeGateInfo().getO7AdInfo().canUse) {
            if (getAgeGateInfo().getO7AdInfo().ID != null) {
                params.put("o7uid", "" + getAgeGateInfo().getO7AdInfo().ID);
            } else {
                params.put("o7uid", "" + getUserID(activity));
            }
        }
        if (isIBAMode()) {
            if (getAgeGateInfo().canPassAge() && (yob = getAgeGateInfo().getAgeGateYearOfBirth()) > 0) {
                int age = Calendar.getInstance().get(1) - yob;
                params.put("m_age", "" + age);
            }
            if (getAgeGateInfo().canPassGender()) {
                int i_gender = getAgeGateInfo().getAgeGateUserGender().getValue();
                if (i_gender == 1) {
                    params.put("m_gender", "m");
                }
                if (i_gender == 2) {
                    params.put("m_gender", "f");
                }
            }
        }
        StringBuilder sb = new StringBuilder();
        for (Map.Entry<String, String> elt : params.entrySet()) {
            sb.append(elt.getKey()).append(":").append(elt.getValue()).append(",");
        }
        if (sb.length() > 0) {
            sb.setLength(sb.length() - 1);
        }
        return sb.toString();
    }

    @Override // com.outfit7.ads.adapters.BannerAdapter
    public View getView() {
        return this.adView;
    }

    @Override // com.mopub.mobileads.MoPubView.BannerAdListener
    public void onBannerLoaded(MoPubView banner) {
        Logger.debug(TAG, "OnBannerLoaded");
        super.onAdLoadSuccess();
    }

    @Override // com.mopub.mobileads.MoPubView.BannerAdListener
    public void onBannerFailed(MoPubView banner, MoPubErrorCode errorCode) {
        Logger.debug(TAG, "OnBannerFailed = %s", (Object) errorCode);
        if (errorCode == safedk_getSField_MoPubErrorCode_NO_FILL_1fbe3a1acae7fea251c1430eaafa7ed8()) {
            super.onAdLoadFailed(O7LoadStatus.NO_FILL);
        } else {
            super.onAdLoadFailed(O7LoadStatus.OTHER);
        }
    }

    @Override // com.mopub.mobileads.MoPubView.BannerAdListener
    public void onBannerClicked(MoPubView banner) {
        Logger.debug(TAG, "onBannerClicked");
        super.onAdClicked();
    }

    @Override // com.mopub.mobileads.MoPubView.BannerAdListener
    public void onBannerExpanded(MoPubView banner) {
        Logger.debug(TAG, "onBannerExpanded");
    }

    @Override // com.mopub.mobileads.MoPubView.BannerAdListener
    public void onBannerCollapsed(MoPubView banner) {
        Logger.debug(TAG, "onBannerCollapsed");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.outfit7.ads.interfaces.Adapter
    public String getPlacementId() {
        return ((GridParams) getGridParams()).placement;
    }

    /* JADX INFO: loaded from: classes4.dex */
    public static class GridParams extends BaseAdapter.GridParams implements NonObfuscatable {
        public String placement;

        @Override // com.outfit7.ads.adapters.BaseAdapter.GridParams
        protected String getParams() {
            return "placement=" + this.placement;
        }

        public GridParams() {
        }

        public GridParams(String placement) {
            this.placement = placement;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.outfit7.ads.adapters.BaseAdapter
    public GridParams newGridParams() {
        return new GridParams();
    }
}
