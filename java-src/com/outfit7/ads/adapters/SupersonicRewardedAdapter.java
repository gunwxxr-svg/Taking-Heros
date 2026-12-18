package com.outfit7.ads.adapters;

import android.app.Activity;
import android.content.Context;
import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.ironsource.mediationsdk.logger.IronSourceLogger;
import com.ironsource.mediationsdk.logger.LogListener;
import com.ironsource.mediationsdk.model.Placement;
import com.ironsource.mediationsdk.sdk.ISDemandOnlyRewardedVideoListener;
import com.outfit7.ads.interfaces.O7AdType;
import com.outfit7.ads.interfaces.O7LoadStatus;
import com.outfit7.funnetworks.util.Logger;
import com.outfit7.funnetworks.util.NonObfuscatable;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.b;

/* JADX INFO: loaded from: classes.dex */
public class SupersonicRewardedAdapter extends FullpageAdapter<GridParams> implements ISDemandOnlyRewardedVideoListener, LogListener {
    private static final String TAG = Logger.createTag(SupersonicRewardedAdapter.class);
    private static boolean mIsInitialised = false;
    private boolean gotReward;

    public static boolean safedk_IronSource_isISDemandOnlyRewardedVideoAvailable_9cca730ec0c6e2ced221fe6006854d4c(String p0) {
        com.safedk.android.utils.Logger.d("ironSource|SafeDK: Call> Lcom/ironsource/mediationsdk/IronSource;->isISDemandOnlyRewardedVideoAvailable(Ljava/lang/String;)Z");
        if (!DexBridge.isSDKEnabled(b.e)) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.e, "Lcom/ironsource/mediationsdk/IronSource;->isISDemandOnlyRewardedVideoAvailable(Ljava/lang/String;)Z");
        boolean zIsISDemandOnlyRewardedVideoAvailable = IronSource.isISDemandOnlyRewardedVideoAvailable(p0);
        startTimeStats.stopMeasure("Lcom/ironsource/mediationsdk/IronSource;->isISDemandOnlyRewardedVideoAvailable(Ljava/lang/String;)Z");
        return zIsISDemandOnlyRewardedVideoAvailable;
    }

    public static void safedk_IronSource_setISDemandOnlyRewardedVideoListener_65af15aecbc7ec0a7e4c71380d624cc7(ISDemandOnlyRewardedVideoListener p0) {
        com.safedk.android.utils.Logger.d("ironSource|SafeDK: Call> Lcom/ironsource/mediationsdk/IronSource;->setISDemandOnlyRewardedVideoListener(Lcom/ironsource/mediationsdk/sdk/ISDemandOnlyRewardedVideoListener;)V");
        if (DexBridge.isSDKEnabled(b.e)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.e, "Lcom/ironsource/mediationsdk/IronSource;->setISDemandOnlyRewardedVideoListener(Lcom/ironsource/mediationsdk/sdk/ISDemandOnlyRewardedVideoListener;)V");
            IronSource.setISDemandOnlyRewardedVideoListener(p0);
            startTimeStats.stopMeasure("Lcom/ironsource/mediationsdk/IronSource;->setISDemandOnlyRewardedVideoListener(Lcom/ironsource/mediationsdk/sdk/ISDemandOnlyRewardedVideoListener;)V");
        }
    }

    public static void safedk_IronSource_showISDemandOnlyRewardedVideo_a93c35fc1535cb5c7f834d1c49f4c5a7(String p0, String p1) {
        com.safedk.android.utils.Logger.d("ironSource|SafeDK: Call> Lcom/ironsource/mediationsdk/IronSource;->showISDemandOnlyRewardedVideo(Ljava/lang/String;Ljava/lang/String;)V");
        if (DexBridge.isSDKEnabled(b.e)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.e, "Lcom/ironsource/mediationsdk/IronSource;->showISDemandOnlyRewardedVideo(Ljava/lang/String;Ljava/lang/String;)V");
            IronSource.showISDemandOnlyRewardedVideo(p0, p1);
            startTimeStats.stopMeasure("Lcom/ironsource/mediationsdk/IronSource;->showISDemandOnlyRewardedVideo(Ljava/lang/String;Ljava/lang/String;)V");
        }
    }

    public static IronSource.AD_UNIT safedk_getSField_IronSource$AD_UNIT_REWARDED_VIDEO_c22638ce7cce3dc3da1fea258f90f715() {
        com.safedk.android.utils.Logger.d("ironSource|SafeDK: SField> Lcom/ironsource/mediationsdk/IronSource$AD_UNIT;->REWARDED_VIDEO:Lcom/ironsource/mediationsdk/IronSource$AD_UNIT;");
        if (!DexBridge.isSDKEnabled(b.e)) {
            return (IronSource.AD_UNIT) DexBridge.generateEmptyObject("Lcom/ironsource/mediationsdk/IronSource$AD_UNIT;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.e, "Lcom/ironsource/mediationsdk/IronSource$AD_UNIT;->REWARDED_VIDEO:Lcom/ironsource/mediationsdk/IronSource$AD_UNIT;");
        IronSource.AD_UNIT ad_unit = IronSource.AD_UNIT.REWARDED_VIDEO;
        startTimeStats.stopMeasure("Lcom/ironsource/mediationsdk/IronSource$AD_UNIT;->REWARDED_VIDEO:Lcom/ironsource/mediationsdk/IronSource$AD_UNIT;");
        return ad_unit;
    }

    public SupersonicRewardedAdapter(Context context, String gridName, O7AdType adType) {
        super(context, gridName, adType);
    }

    @Override // com.outfit7.ads.adapters.BaseAdapter
    public void setup(Activity activity) {
        super.setup(activity);
        Logger.debug(TAG, "setup()");
        if (!mIsInitialised) {
            SupersonicManager.init(this, activity, getAppId(), safedk_getSField_IronSource$AD_UNIT_REWARDED_VIDEO_c22638ce7cce3dc3da1fea258f90f715());
            mIsInitialised = true;
        }
        safedk_IronSource_setISDemandOnlyRewardedVideoListener_65af15aecbc7ec0a7e4c71380d624cc7(this);
    }

    @Override // com.outfit7.ads.adapters.BaseAdapter
    public void fetch(Activity activity) {
        Logger.debug(TAG, "fetch()");
        if (safedk_IronSource_isISDemandOnlyRewardedVideoAvailable_9cca730ec0c6e2ced221fe6006854d4c(getInstanceId())) {
            super.onAdLoadSuccess();
        } else {
            super.onAdLoadFailed(O7LoadStatus.NO_FILL);
        }
    }

    @Override // com.outfit7.ads.adapters.BaseAdapter
    public void show(Activity activity) {
        Logger.debug(TAG, "show()");
        this.gotReward = false;
        if (safedk_IronSource_isISDemandOnlyRewardedVideoAvailable_9cca730ec0c6e2ced221fe6006854d4c(getInstanceId())) {
            safedk_IronSource_showISDemandOnlyRewardedVideo_a93c35fc1535cb5c7f834d1c49f4c5a7(getInstanceId(), getPlacement());
            super.onAdShowSuccess();
        } else {
            super.onAdShowFail();
        }
    }

    @Override // com.ironsource.mediationsdk.sdk.ISDemandOnlyRewardedVideoListener
    public void onRewardedVideoAdOpened(String instanceId) {
        Logger.debug(TAG, "onRewardedVideoAdOpened()");
    }

    @Override // com.ironsource.mediationsdk.sdk.ISDemandOnlyRewardedVideoListener
    public void onRewardedVideoAdClosed(String instanceId) {
        Logger.debug(TAG, "onRewardedVideoAdClosed()");
        if (this.gotReward) {
            this.gotReward = false;
            super.onAdClosed(true);
        } else {
            super.onAdClosed(false);
        }
    }

    @Override // com.ironsource.mediationsdk.sdk.ISDemandOnlyRewardedVideoListener
    public void onRewardedVideoAvailabilityChanged(String instanceId, boolean b) {
        Logger.debug(TAG, "onRewardedVideoAvailabilityChanged()");
    }

    @Override // com.ironsource.mediationsdk.sdk.ISDemandOnlyRewardedVideoListener
    public void onRewardedVideoAdRewarded(String instanceId, Placement placement) {
        Logger.debug(TAG, "onRewardedVideoAdRewarded()");
        this.gotReward = true;
    }

    @Override // com.ironsource.mediationsdk.sdk.ISDemandOnlyRewardedVideoListener
    public void onRewardedVideoAdShowFailed(String instanceId, IronSourceError ironSourceError) {
        Logger.debug(TAG, "onRewardedVideoAdShowFailed()");
        super.onAdShowFail();
    }

    @Override // com.ironsource.mediationsdk.sdk.ISDemandOnlyRewardedVideoListener
    public void onRewardedVideoAdClicked(String instanceId, Placement placement) {
        Logger.debug(TAG, "onRewardedVideoAdClicked()");
    }

    @Override // com.ironsource.mediationsdk.logger.LogListener
    public void onLog(IronSourceLogger.IronSourceTag ironSourceTag, String message, int logLevel) {
        Logger.debug(TAG, "supersonic tag: %s message: %s logLevel: %s", ironSourceTag, message, Integer.valueOf(logLevel));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.outfit7.ads.interfaces.Adapter
    public String getPlacementId() {
        return ((GridParams) getGridParams()).appId;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private String getAppId() {
        return ((GridParams) getGridParams()).appId;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private String getInstanceId() {
        return ((GridParams) getGridParams()).instanceId + "";
    }

    /* JADX WARN: Multi-variable type inference failed */
    private String getPlacement() {
        return ((GridParams) getGridParams()).placement;
    }

    /* JADX INFO: loaded from: classes2.dex */
    public static class GridParams extends BaseAdapter.GridParams implements NonObfuscatable {
        public String appId;
        public int instanceId;
        public String placement;

        public GridParams() {
            this.instanceId = 0;
            this.placement = "DefaultRewardedVideo";
        }

        public GridParams(String appId, int instanceId, String placement) {
            this.instanceId = 0;
            this.placement = "DefaultRewardedVideo";
            this.appId = appId;
            this.instanceId = instanceId;
            this.placement = placement;
        }

        @Override // com.outfit7.ads.adapters.BaseAdapter.GridParams
        protected String getParams() {
            return "appId=" + this.appId + ", instanceId=" + this.instanceId + ", placement=" + this.placement;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.outfit7.ads.adapters.BaseAdapter
    public GridParams newGridParams() {
        return new GridParams();
    }
}
