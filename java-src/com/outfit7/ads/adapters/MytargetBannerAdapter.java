package com.outfit7.ads.adapters;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import com.my.target.ads.MyTargetView;
import com.my.target.v;
import com.outfit7.ads.interfaces.O7AdType;
import com.outfit7.ads.interfaces.O7LoadStatus;
import com.outfit7.funnetworks.util.Logger;
import com.outfit7.funnetworks.util.NonObfuscatable;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;

/* JADX INFO: loaded from: classes4.dex */
public class MytargetBannerAdapter extends BannerAdapter<GridParams> {
    private static final String TAG = Logger.createTag(MytargetBannerAdapter.class);
    private static final int TEST_PLACEMENT = 7250;
    private MyTargetView adView;
    private MyTargetView.MyTargetViewListener listener;

    public static void safedk_MyTargetView_init_7958efb3d13dd4579f752d10720afdcf(MyTargetView p0, int p1) {
        com.safedk.android.utils.Logger.d("myTarget|SafeDK: Call> Lcom/my/target/ads/MyTargetView;->init(I)V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/ads/MyTargetView;->init(I)V");
            p0.init(p1);
            startTimeStats.stopMeasure("Lcom/my/target/ads/MyTargetView;->init(I)V");
        }
    }

    public static void safedk_MyTargetView_load_8860e2dda7437d547291bbe2d64fa677(MyTargetView p0) {
        com.safedk.android.utils.Logger.d("myTarget|SafeDK: Call> Lcom/my/target/ads/MyTargetView;->load()V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/ads/MyTargetView;->load()V");
            p0.load();
            startTimeStats.stopMeasure("Lcom/my/target/ads/MyTargetView;->load()V");
        }
    }

    public static void safedk_MyTargetView_setListener_a61af995fcad5827eb757efc3ef37822(MyTargetView p0, MyTargetView.MyTargetViewListener p1) {
        com.safedk.android.utils.Logger.d("myTarget|SafeDK: Call> Lcom/my/target/ads/MyTargetView;->setListener(Lcom/my/target/ads/MyTargetView$MyTargetViewListener;)V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/ads/MyTargetView;->setListener(Lcom/my/target/ads/MyTargetView$MyTargetViewListener;)V");
            p0.setListener(p1);
            startTimeStats.stopMeasure("Lcom/my/target/ads/MyTargetView;->setListener(Lcom/my/target/ads/MyTargetView$MyTargetViewListener;)V");
        }
    }

    public MytargetBannerAdapter(Context context, String gridName, O7AdType adType) {
        super(context, gridName, adType);
        this.listener = new MyTargetView.MyTargetViewListener() { // from class: com.outfit7.ads.adapters.MytargetBannerAdapter.1
            @Override // com.my.target.ads.MyTargetView.MyTargetViewListener
            public void onLoad(MyTargetView myTargetView) {
                Logger.debug(MytargetBannerAdapter.TAG, "onLoad");
                MytargetBannerAdapter.this.onAdLoadSuccess();
            }

            @Override // com.my.target.ads.MyTargetView.MyTargetViewListener
            public void onNoAd(String reason, MyTargetView myTargetView) {
                Logger.debug(MytargetBannerAdapter.TAG, v.aK);
                MytargetBannerAdapter.this.onAdLoadFailed(O7LoadStatus.OTHER);
            }

            @Override // com.my.target.ads.MyTargetView.MyTargetViewListener
            public void onClick(MyTargetView myTargetView) {
                Logger.debug(MytargetBannerAdapter.TAG, "onClick");
                MytargetBannerAdapter.this.onAdClicked();
            }
        };
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.outfit7.ads.adapters.BaseAdapter
    public void fetch(Activity activity) {
        MytargetManager.updateGDPR(this);
        this.adView = new MyTargetView(activity);
        safedk_MyTargetView_init_7958efb3d13dd4579f752d10720afdcf(this.adView, isTestMode() ? TEST_PLACEMENT : ((GridParams) getGridParams()).appid);
        safedk_MyTargetView_setListener_a61af995fcad5827eb757efc3ef37822(this.adView, this.listener);
        safedk_MyTargetView_load_8860e2dda7437d547291bbe2d64fa677(this.adView);
    }

    @Override // com.outfit7.ads.adapters.BannerAdapter
    public View getView() {
        return this.adView;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.outfit7.ads.adapters.BaseAdapter
    public GridParams newGridParams() {
        return new GridParams();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.outfit7.ads.interfaces.Adapter
    public String getPlacementId() {
        return ((GridParams) getGridParams()).appid + "";
    }

    /* JADX INFO: loaded from: classes3.dex */
    public static class GridParams extends BaseAdapter.GridParams implements NonObfuscatable {
        public int appid;

        public GridParams() {
            this.appid = 0;
        }

        public GridParams(int appid) {
            this.appid = 0;
            this.appid = appid;
        }

        @Override // com.outfit7.ads.adapters.BaseAdapter.GridParams
        protected String getParams() {
            return "appid=" + this.appid;
        }
    }
}
