package com.outfit7.ads.adapters;

import android.app.Activity;
import android.content.Context;
import android.location.Location;
import android.support.annotation.NonNull;
import com.mopub.common.MediationSettings;
import com.mopub.common.MoPub;
import com.mopub.common.MoPubReward;
import com.mopub.mobileads.MoPubErrorCode;
import com.mopub.mobileads.MoPubRewardedVideoListener;
import com.mopub.mobileads.MoPubRewardedVideoManager;
import com.outfit7.ads.interfaces.O7AdType;
import com.outfit7.ads.interfaces.O7LoadStatus;
import com.outfit7.funnetworks.util.Logger;
import com.outfit7.funnetworks.util.NonObfuscatable;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public class MoPubRewardedAdapter extends FullpageAdapter<GridParams> implements MoPubRewardedVideoListener {
    private static final String TAG = Logger.createTag(MoPubRewardedAdapter.class);
    private static Listener listener;
    private boolean gotReward;

    public static MoPubRewardedVideoManager.RequestParameters safedk_MoPubRewardedVideoManager$RequestParameters_init_bee626522a2c233da2c01219c4acd9e2(String p0, Location p1) {
        com.safedk.android.utils.Logger.d("MoPub|SafeDK: Call> Lcom/mopub/mobileads/MoPubRewardedVideoManager$RequestParameters;-><init>(Ljava/lang/String;Landroid/location/Location;)V");
        if (!DexBridge.isSDKEnabled("com.mopub")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mopub", "Lcom/mopub/mobileads/MoPubRewardedVideoManager$RequestParameters;-><init>(Ljava/lang/String;Landroid/location/Location;)V");
        MoPubRewardedVideoManager.RequestParameters requestParameters = new MoPubRewardedVideoManager.RequestParameters(p0, p1);
        startTimeStats.stopMeasure("Lcom/mopub/mobileads/MoPubRewardedVideoManager$RequestParameters;-><init>(Ljava/lang/String;Landroid/location/Location;)V");
        return requestParameters;
    }

    public static void safedk_MoPub_initializeRewardedVideo_e37fcd876ddb84a493f1bf344b180224(Activity p0, MediationSettings[] p1) {
        com.safedk.android.utils.Logger.d("MoPub|SafeDK: Call> Lcom/mopub/common/MoPub;->initializeRewardedVideo(Landroid/app/Activity;[Lcom/mopub/common/MediationSettings;)V");
        if (DexBridge.isSDKEnabled("com.mopub")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mopub", "Lcom/mopub/common/MoPub;->initializeRewardedVideo(Landroid/app/Activity;[Lcom/mopub/common/MediationSettings;)V");
            MoPub.initializeRewardedVideo(p0, p1);
            startTimeStats.stopMeasure("Lcom/mopub/common/MoPub;->initializeRewardedVideo(Landroid/app/Activity;[Lcom/mopub/common/MediationSettings;)V");
        }
    }

    public static void safedk_MoPub_loadRewardedVideo_362a9fb7da1577a268467ce204f924c7(String p0, MediationSettings[] p1) {
        com.safedk.android.utils.Logger.d("MoPub|SafeDK: Call> Lcom/mopub/common/MoPub;->loadRewardedVideo(Ljava/lang/String;[Lcom/mopub/common/MediationSettings;)V");
        if (DexBridge.isSDKEnabled("com.mopub")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mopub", "Lcom/mopub/common/MoPub;->loadRewardedVideo(Ljava/lang/String;[Lcom/mopub/common/MediationSettings;)V");
            MoPub.loadRewardedVideo(p0, p1);
            startTimeStats.stopMeasure("Lcom/mopub/common/MoPub;->loadRewardedVideo(Ljava/lang/String;[Lcom/mopub/common/MediationSettings;)V");
        }
    }

    public static void safedk_MoPub_loadRewardedVideo_90d42e51065a775d3074b659d6324291(String p0, Object p1, MediationSettings[] p2) {
        com.safedk.android.utils.Logger.d("MoPub|SafeDK: Call> Lcom/mopub/common/MoPub;->loadRewardedVideo(Ljava/lang/String;Ljava/lang/Object;[Lcom/mopub/common/MediationSettings;)V");
        if (DexBridge.isSDKEnabled("com.mopub")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mopub", "Lcom/mopub/common/MoPub;->loadRewardedVideo(Ljava/lang/String;Ljava/lang/Object;[Lcom/mopub/common/MediationSettings;)V");
            MoPub.loadRewardedVideo(p0, p1, p2);
            startTimeStats.stopMeasure("Lcom/mopub/common/MoPub;->loadRewardedVideo(Ljava/lang/String;Ljava/lang/Object;[Lcom/mopub/common/MediationSettings;)V");
        }
    }

    public static void safedk_MoPub_setRewardedVideoListener_6902540f770bcc99c01175051cd4dafb(Object p0) {
        com.safedk.android.utils.Logger.d("MoPub|SafeDK: Call> Lcom/mopub/common/MoPub;->setRewardedVideoListener(Ljava/lang/Object;)V");
        if (DexBridge.isSDKEnabled("com.mopub")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mopub", "Lcom/mopub/common/MoPub;->setRewardedVideoListener(Ljava/lang/Object;)V");
            MoPub.setRewardedVideoListener(p0);
            startTimeStats.stopMeasure("Lcom/mopub/common/MoPub;->setRewardedVideoListener(Ljava/lang/Object;)V");
        }
    }

    public static void safedk_MoPub_showRewardedVideo_9e9c432522726ba144d51a85e0796a3e(String p0) {
        com.safedk.android.utils.Logger.d("MoPub|SafeDK: Call> Lcom/mopub/common/MoPub;->showRewardedVideo(Ljava/lang/String;)V");
        if (DexBridge.isSDKEnabled("com.mopub")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mopub", "Lcom/mopub/common/MoPub;->showRewardedVideo(Ljava/lang/String;)V");
            MoPub.showRewardedVideo(p0);
            startTimeStats.stopMeasure("Lcom/mopub/common/MoPub;->showRewardedVideo(Ljava/lang/String;)V");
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

    public MoPubRewardedAdapter(Context context, String gridName, O7AdType adType) {
        super(context, gridName, adType);
    }

    @Override // com.outfit7.ads.adapters.BaseAdapter
    public void setup(Activity activity) {
        Logger.debug(TAG, "setup()");
        super.setup(activity);
        staticSetup(activity, this, getPlacementId());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.outfit7.ads.adapters.BaseAdapter
    public void fetch(Activity activity) {
        int yob;
        Logger.debug(TAG, "fetch()");
        String ageGenderString = "";
        if (isIBAMode()) {
            if (getAgeGateInfo().canPassAge() && (yob = getAgeGateInfo().getAgeGateYearOfBirth()) > 0) {
                ageGenderString = "m_age:" + yob;
            }
            if (getAgeGateInfo().canPassGender()) {
                int i_gender = getAgeGateInfo().getAgeGateUserGender().getValue();
                if (ageGenderString.length() > 0 && i_gender != 0) {
                    ageGenderString = ageGenderString + ",";
                }
                if (i_gender == 1) {
                    ageGenderString = ageGenderString + "m_gender:m";
                }
                if (i_gender == 2) {
                    ageGenderString = ageGenderString + "m_gender:f";
                }
            }
        }
        if (isIBAMode()) {
            safedk_MoPub_loadRewardedVideo_90d42e51065a775d3074b659d6324291(((GridParams) getGridParams()).placement, safedk_MoPubRewardedVideoManager$RequestParameters_init_bee626522a2c233da2c01219c4acd9e2(ageGenderString, null), new MediationSettings[0]);
        } else {
            safedk_MoPub_loadRewardedVideo_362a9fb7da1577a268467ce204f924c7(((GridParams) getGridParams()).placement, new MediationSettings[0]);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.outfit7.ads.adapters.BaseAdapter
    public void show(Activity activity) {
        Logger.debug(TAG, "show()");
        this.gotReward = false;
        safedk_MoPub_showRewardedVideo_9e9c432522726ba144d51a85e0796a3e(((GridParams) getGridParams()).placement);
    }

    @Override // com.mopub.mobileads.MoPubRewardedVideoListener
    public void onRewardedVideoLoadSuccess(String s) {
        Logger.debug(TAG, "onRewardedVideoLoadSuccess()");
        super.onAdLoadSuccess();
    }

    @Override // com.mopub.mobileads.MoPubRewardedVideoListener
    public void onRewardedVideoLoadFailure(String s, MoPubErrorCode moPubErrorCode) {
        Logger.debug(TAG, "onRewardedVideoLoadFailure(), err = %s", (Object) moPubErrorCode);
        if (moPubErrorCode == safedk_getSField_MoPubErrorCode_NO_FILL_1fbe3a1acae7fea251c1430eaafa7ed8()) {
            super.onAdLoadFailed(O7LoadStatus.NO_FILL);
        } else {
            super.onAdLoadFailed(O7LoadStatus.OTHER);
        }
    }

    @Override // com.mopub.mobileads.MoPubRewardedVideoListener
    public void onRewardedVideoStarted(String s) {
        Logger.debug(TAG, "onRewardedVideoStarted()");
        super.onAdShowSuccess();
    }

    @Override // com.mopub.mobileads.MoPubRewardedVideoListener
    public void onRewardedVideoPlaybackError(String s, MoPubErrorCode moPubErrorCode) {
        Logger.debug(TAG, "onRewardedVideoPlaybackError()");
        super.onAdShowFail();
    }

    @Override // com.mopub.mobileads.MoPubRewardedVideoListener
    public void onRewardedVideoClicked(@NonNull String adUnitId) {
        Logger.debug(TAG, "onRewardedVideoClicked()");
    }

    @Override // com.mopub.mobileads.MoPubRewardedVideoListener
    public void onRewardedVideoClosed(String s) {
        Logger.debug(TAG, "onRewardedVideoClosed()");
        if (this.gotReward) {
            this.gotReward = false;
            super.onAdClosed(true);
        } else {
            super.onAdClosed(false);
        }
    }

    @Override // com.mopub.mobileads.MoPubRewardedVideoListener
    public void onRewardedVideoCompleted(Set<String> set, MoPubReward moPubReward) {
        Logger.debug(TAG, "onRewardedVideoCompleted()");
        this.gotReward = true;
    }

    private static void staticSetup(Activity main, MoPubRewardedAdapter clip, String id) {
        if (listener == null) {
            listener = new Listener();
            safedk_MoPub_initializeRewardedVideo_e37fcd876ddb84a493f1bf344b180224(main, new MediationSettings[0]);
            safedk_MoPub_setRewardedVideoListener_6902540f770bcc99c01175051cd4dafb(listener);
        }
        listener.registerCallback(id, clip);
    }

    private static class Listener implements MoPubRewardedVideoListener {
        private Map<String, Set<MoPubRewardedAdapter>> callbacks;

        private Listener() {
            this.callbacks = new HashMap();
        }

        @Override // com.mopub.mobileads.MoPubRewardedVideoListener
        public void onRewardedVideoLoadSuccess(String adUnitId) {
            if (this.callbacks.containsKey(adUnitId)) {
                for (MoPubRewardedAdapter clip : this.callbacks.get(adUnitId)) {
                    clip.onRewardedVideoLoadSuccess(adUnitId);
                }
            }
        }

        @Override // com.mopub.mobileads.MoPubRewardedVideoListener
        public void onRewardedVideoLoadFailure(String adUnitId, MoPubErrorCode errorCode) {
            if (this.callbacks.containsKey(adUnitId)) {
                for (MoPubRewardedAdapter clip : this.callbacks.get(adUnitId)) {
                    clip.onRewardedVideoLoadFailure(adUnitId, errorCode);
                }
            }
        }

        @Override // com.mopub.mobileads.MoPubRewardedVideoListener
        public void onRewardedVideoStarted(String adUnitId) {
            if (this.callbacks.containsKey(adUnitId)) {
                for (MoPubRewardedAdapter clip : this.callbacks.get(adUnitId)) {
                    clip.onRewardedVideoStarted(adUnitId);
                }
            }
        }

        @Override // com.mopub.mobileads.MoPubRewardedVideoListener
        public void onRewardedVideoPlaybackError(String adUnitId, MoPubErrorCode errorCode) {
            if (this.callbacks.containsKey(adUnitId)) {
                for (MoPubRewardedAdapter clip : this.callbacks.get(adUnitId)) {
                    clip.onRewardedVideoPlaybackError(adUnitId, errorCode);
                }
            }
        }

        @Override // com.mopub.mobileads.MoPubRewardedVideoListener
        public void onRewardedVideoClicked(@NonNull String adUnitId) {
            if (this.callbacks.containsKey(adUnitId)) {
                for (MoPubRewardedAdapter clip : this.callbacks.get(adUnitId)) {
                    clip.onRewardedVideoClicked(adUnitId);
                }
            }
        }

        @Override // com.mopub.mobileads.MoPubRewardedVideoListener
        public void onRewardedVideoClosed(String adUnitId) {
            if (this.callbacks.containsKey(adUnitId)) {
                for (MoPubRewardedAdapter clip : this.callbacks.get(adUnitId)) {
                    clip.onRewardedVideoClosed(adUnitId);
                }
            }
        }

        @Override // com.mopub.mobileads.MoPubRewardedVideoListener
        public void onRewardedVideoCompleted(Set adUnitIds, MoPubReward reward) {
            Iterator it = adUnitIds.iterator();
            while (it.hasNext()) {
                String adUnitId = (String) it.next();
                if (this.callbacks.containsKey(adUnitId)) {
                    for (MoPubRewardedAdapter clip : this.callbacks.get(adUnitId)) {
                        clip.onRewardedVideoCompleted(null, reward);
                    }
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void registerCallback(String id, MoPubRewardedAdapter clip) {
            Set<MoPubRewardedAdapter> clips = this.callbacks.get(id);
            if (clips == null) {
                clips = new HashSet<>();
                this.callbacks.put(id, clips);
            }
            clips.add(clip);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.outfit7.ads.interfaces.Adapter
    public String getPlacementId() {
        return isTestMode() ? "278a92db2fca46be9d55fa3cbd58aa09" : ((GridParams) getGridParams()).placement;
    }

    public static class GridParams extends BaseAdapter.GridParams implements NonObfuscatable {
        public String placement;

        public GridParams() {
        }

        public GridParams(String placement) {
            this.placement = placement;
        }

        @Override // com.outfit7.ads.adapters.BaseAdapter.GridParams
        protected String getParams() {
            return "placement=" + this.placement;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.outfit7.ads.adapters.BaseAdapter
    public GridParams newGridParams() {
        return new GridParams();
    }
}
