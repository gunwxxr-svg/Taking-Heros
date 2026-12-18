package com.outfit7.talkingfriends.clips;

import android.app.Activity;
import com.chartboost.sdk.CBLocation;
import com.chartboost.sdk.Chartboost;
import com.chartboost.sdk.ChartboostDelegate;
import com.chartboost.sdk.Model.CBError;
import com.outfit7.funnetworks.util.Logger;
import com.outfit7.funnetworks.util.NonObfuscatable;
import com.outfit7.talkingfriends.ChartboostManager;
import com.outfit7.talkingfriends.ad.AdManager;
import com.outfit7.talkingfriends.ad.AdParams;
import com.outfit7.talkingfriends.ad.BaseAdManager;
import com.outfit7.talkingfriends.exceptions.MissingAdProviderIdException;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.b;

/* JADX INFO: loaded from: classes4.dex */
public class ChartboostClips extends ClipProvider<GridParams> {
    private static final String TAG = Logger.createTag(ChartboostClips.class, "ChartboostClips");
    private boolean adShown;
    private final ChartboostDelegate chartboostListener = safedk_ChartboostClips$2_init_6246586ebd91e43d9edcaed89f050a59(this);
    private int nSetup;
    private int rewardAmount;

    /* JADX WARN: Type inference failed for: r2v1, types: [com.outfit7.talkingfriends.clips.ChartboostClips$2] */
    public static AnonymousClass2 safedk_ChartboostClips$2_init_6246586ebd91e43d9edcaed89f050a59(ChartboostClips p0) {
        com.safedk.android.utils.Logger.d("Chartboost|SafeDK: Call> Lcom/outfit7/talkingfriends/clips/ChartboostClips$2;-><init>(Lcom/outfit7/talkingfriends/clips/ChartboostClips;)V");
        if (!DexBridge.isSDKEnabled(b.a)) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.a, "Lcom/outfit7/talkingfriends/clips/ChartboostClips$2;-><init>(Lcom/outfit7/talkingfriends/clips/ChartboostClips;)V");
        ?? r2 = new ChartboostDelegate() { // from class: com.outfit7.talkingfriends.clips.ChartboostClips.2
            public static String safedk_CBError$CBImpressionError_name_22105de7da4d21b0eb17d15bf517ba0a(CBError.CBImpressionError p1) {
                com.safedk.android.utils.Logger.d("Chartboost|SafeDK: Call> Lcom/chartboost/sdk/Model/CBError$CBImpressionError;->name()Ljava/lang/String;");
                if (!DexBridge.isSDKEnabled(b.a)) {
                    return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
                }
                StartTimeStats startTimeStats2 = StartTimeStats.getInstance();
                startTimeStats2.startMeasure(b.a, "Lcom/chartboost/sdk/Model/CBError$CBImpressionError;->name()Ljava/lang/String;");
                String strName = p1.name();
                startTimeStats2.stopMeasure("Lcom/chartboost/sdk/Model/CBError$CBImpressionError;->name()Ljava/lang/String;");
                return strName;
            }

            @Override // com.chartboost.sdk.ChartboostDelegate, com.chartboost.sdk.a
            public boolean shouldDisplayRewardedVideo(String location) {
                String str = ChartboostClips.TAG;
                if (location == null) {
                    location = "null";
                }
                Logger.debug(str, "SHOULD DISPLAY REWARDED VIDEO: '%s'", (Object) location);
                ChartboostClips.this.rewardAmount = 0;
                ChartboostClips.this.adShown = true;
                return true;
            }

            @Override // com.chartboost.sdk.ChartboostDelegate, com.chartboost.sdk.a
            public void didCacheRewardedVideo(String location) {
                String str = ChartboostClips.TAG;
                if (location == null) {
                    location = "null";
                }
                Logger.debug(str, "DID CACHE REWARDED VIDEO: '%s'", (Object) location);
            }

            @Override // com.chartboost.sdk.ChartboostDelegate, com.chartboost.sdk.a
            public void didFailToLoadRewardedVideo(String location, CBError.CBImpressionError error) {
                String str = ChartboostClips.TAG;
                if (location == null) {
                    location = "null";
                }
                Logger.debug(str, "DID FAIL TO LOAD REWARDED VIDEO: '%s', Error:  %s", location, safedk_CBError$CBImpressionError_name_22105de7da4d21b0eb17d15bf517ba0a(error));
            }

            @Override // com.chartboost.sdk.ChartboostDelegate, com.chartboost.sdk.a
            public void didDismissRewardedVideo(String location) {
                String str = ChartboostClips.TAG;
                if (location == null) {
                    location = "null";
                }
                Logger.debug(str, "DID DISMISS REWARDED VIDEO '%s'", (Object) location);
            }

            @Override // com.chartboost.sdk.ChartboostDelegate, com.chartboost.sdk.a
            public void didCloseRewardedVideo(String location) {
                String str = ChartboostClips.TAG;
                if (location == null) {
                    location = "null";
                }
                Logger.debug(str, "DID CLOSE REWARDED VIDEO '%s'", (Object) location);
                ChartboostClips.this.videoCompleted(ChartboostClips.this.rewardAmount, false);
                ChartboostClips.this.adShown = false;
                ChartboostClips.this.rewardAmount = 0;
            }

            @Override // com.chartboost.sdk.ChartboostDelegate, com.chartboost.sdk.a
            public void didClickRewardedVideo(String location) {
                String str = ChartboostClips.TAG;
                if (location == null) {
                    location = "null";
                }
                Logger.debug(str, "DID CLICK REWARDED VIDEO '%s'", (Object) location);
            }

            @Override // com.chartboost.sdk.ChartboostDelegate, com.chartboost.sdk.a
            public void didCompleteRewardedVideo(String location, int reward) {
                String str = ChartboostClips.TAG;
                if (location == null) {
                    location = "null";
                }
                Logger.debug(str, "DID COMPLETE REWARDED VIDEO '%s' FOR REWARD %d", location, Integer.valueOf(reward));
                ChartboostClips.this.rewardAmount = ChartboostClips.this.getAmount();
            }

            @Override // com.chartboost.sdk.ChartboostDelegate, com.chartboost.sdk.a
            public void didDisplayRewardedVideo(String location) {
                Logger.debug(ChartboostClips.TAG, "DID DISPLAY REWARDED VIDEO '%s' FOR REWARD", (Object) location);
            }

            @Override // com.chartboost.sdk.ChartboostDelegate, com.chartboost.sdk.a
            public void willDisplayVideo(String location) {
                Logger.debug(ChartboostClips.TAG, "WILL DISPLAY VIDEO '%s", (Object) location);
                ChartboostClips.this.preloadVideo();
            }
        };
        startTimeStats.stopMeasure("Lcom/outfit7/talkingfriends/clips/ChartboostClips$2;-><init>(Lcom/outfit7/talkingfriends/clips/ChartboostClips;)V");
        return r2;
    }

    public static void safedk_Chartboost_cacheRewardedVideo_dbfa1ecf7790938a2315a14d8b75ec1e(String p0) {
        com.safedk.android.utils.Logger.d("Chartboost|SafeDK: Call> Lcom/chartboost/sdk/Chartboost;->cacheRewardedVideo(Ljava/lang/String;)V");
        if (DexBridge.isSDKEnabled(b.a)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.a, "Lcom/chartboost/sdk/Chartboost;->cacheRewardedVideo(Ljava/lang/String;)V");
            Chartboost.cacheRewardedVideo(p0);
            startTimeStats.stopMeasure("Lcom/chartboost/sdk/Chartboost;->cacheRewardedVideo(Ljava/lang/String;)V");
        }
    }

    public static boolean safedk_Chartboost_hasRewardedVideo_d55d3037de7161198e9c3eb72f064e28(String p0) {
        com.safedk.android.utils.Logger.d("Chartboost|SafeDK: Call> Lcom/chartboost/sdk/Chartboost;->hasRewardedVideo(Ljava/lang/String;)Z");
        if (!DexBridge.isSDKEnabled(b.a)) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.a, "Lcom/chartboost/sdk/Chartboost;->hasRewardedVideo(Ljava/lang/String;)Z");
        boolean zHasRewardedVideo = Chartboost.hasRewardedVideo(p0);
        startTimeStats.stopMeasure("Lcom/chartboost/sdk/Chartboost;->hasRewardedVideo(Ljava/lang/String;)Z");
        return zHasRewardedVideo;
    }

    public static void safedk_Chartboost_showRewardedVideo_eff60591a9ef0771d60440ea266247d2(String p0) {
        com.safedk.android.utils.Logger.d("Chartboost|SafeDK: Call> Lcom/chartboost/sdk/Chartboost;->showRewardedVideo(Ljava/lang/String;)V");
        if (DexBridge.isSDKEnabled(b.a)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.a, "Lcom/chartboost/sdk/Chartboost;->showRewardedVideo(Ljava/lang/String;)V");
            Chartboost.showRewardedVideo(p0);
            startTimeStats.stopMeasure("Lcom/chartboost/sdk/Chartboost;->showRewardedVideo(Ljava/lang/String;)V");
        }
    }

    @Override // com.outfit7.talkingfriends.clips.ClipProvider
    public String getProviderID() {
        return "ChartboostClips";
    }

    @Override // com.outfit7.talkingfriends.clips.ClipProvider
    public String getIAPUID() {
        return getProviderID();
    }

    @Override // com.outfit7.talkingfriends.clips.ClipProvider
    public String getO7CallProviderID() {
        return "chartboost-clips";
    }

    @Override // com.outfit7.talkingfriends.clips.ClipProvider
    public void onNewIntent() {
        super.onNewIntent();
        if (this.adShown) {
            this.adShown = false;
            Logger.debug(TAG, "onNewIntent");
            videoCompleted(this.rewardAmount, false);
            this.rewardAmount = 0;
        }
    }

    @Override // com.outfit7.talkingfriends.clips.ClipProvider
    public synchronized boolean showClip() {
        boolean z = false;
        synchronized (this) {
            if (this.hasClip) {
                this.hasClip = false;
                if (safedk_Chartboost_hasRewardedVideo_d55d3037de7161198e9c3eb72f064e28(CBLocation.LOCATION_GAMEOVER)) {
                    getAdManager().checkIfInterstitialWillBeShown(getProviderID());
                    safedk_Chartboost_showRewardedVideo_eff60591a9ef0771d60440ea266247d2(CBLocation.LOCATION_GAMEOVER);
                    z = true;
                }
            }
        }
        return z;
    }

    @Override // com.outfit7.talkingfriends.clips.ClipProvider
    public void setup() {
        if (getAppId(false) == null || getAppSignature(false) == null) {
            throw new MissingAdProviderIdException(this);
        }
        int i = this.nSetup;
        this.nSetup = i + 1;
        if (i <= 0) {
            super.setup();
            synchronized (this) {
                getActivity().runOnUiThread(new Runnable() { // from class: com.outfit7.talkingfriends.clips.ChartboostClips.1
                    public static void safedk_Chartboost_onStart_f1274b3f8a0c83d4687a3a6ff6870613(Activity p0) {
                        com.safedk.android.utils.Logger.d("Chartboost|SafeDK: Call> Lcom/chartboost/sdk/Chartboost;->onStart(Landroid/app/Activity;)V");
                        if (DexBridge.isSDKEnabled(b.a)) {
                            StartTimeStats startTimeStats = StartTimeStats.getInstance();
                            startTimeStats.startMeasure(b.a, "Lcom/chartboost/sdk/Chartboost;->onStart(Landroid/app/Activity;)V");
                            Chartboost.onStart(p0);
                            startTimeStats.stopMeasure("Lcom/chartboost/sdk/Chartboost;->onStart(Landroid/app/Activity;)V");
                        }
                    }

                    @Override // java.lang.Runnable
                    public void run() {
                        synchronized (ChartboostClips.this) {
                            ChartboostManager.setClipListener(ChartboostClips.this.chartboostListener);
                            ChartboostManager.init(AdManager.getAdManagerCallback(), ChartboostClips.this.getAppId(ChartboostClips.this.isInTestMode()), ChartboostClips.this.getAppSignature(ChartboostClips.this.isInTestMode()));
                            safedk_Chartboost_onStart_f1274b3f8a0c83d4687a3a6ff6870613(ChartboostClips.this.getActivity());
                            ChartboostClips.this.notify();
                        }
                    }
                });
                try {
                    wait();
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String getAppId(boolean isTestMode) {
        if (isTestMode) {
            return AdParams.ChartBoost.testAppID;
        }
        return getGridParams().appId == null ? AdParams.ChartBoost.appID : getGridParams().appId;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String getAppSignature(boolean isTestMode) {
        if (isTestMode) {
            return AdParams.ChartBoost.testAppSignature;
        }
        return getGridParams().appSignature == null ? AdParams.ChartBoost.appSignature : getGridParams().appSignature;
    }

    @Override // com.outfit7.talkingfriends.clips.ClipProvider
    public boolean loadClip() {
        if (this.checkPointsOnLoadClip) {
            checkPoints();
        }
        if (this.hasClip) {
            return true;
        }
        safedk_Chartboost_cacheRewardedVideo_dbfa1ecf7790938a2315a14d8b75ec1e(CBLocation.LOCATION_GAMEOVER);
        long tmzac = System.currentTimeMillis();
        for (int i = 0; i < 3; i++) {
            if (this.hasClip) {
                return true;
            }
            if (this.clipManager.getTmStopLoading() > this.submitTime) {
                return false;
            }
            long tm = System.currentTimeMillis();
            if (tm - tmzac > this.timeout) {
                return false;
            }
            if (safedk_Chartboost_hasRewardedVideo_d55d3037de7161198e9c3eb72f064e28(CBLocation.LOCATION_GAMEOVER)) {
                this.hasClip = true;
                Logger.debug(TAG, "%s loaded", (Object) TAG);
                return true;
            }
            try {
                Thread.sleep(1000L);
            } catch (InterruptedException e) {
            }
        }
        return false;
    }

    @Override // com.outfit7.talkingfriends.clips.ClipProvider
    protected int getPoints() {
        return 0;
    }

    @Override // com.outfit7.talkingfriends.clips.ClipProvider
    protected boolean spendPoints(Activity main, int points) {
        return true;
    }

    /* JADX INFO: loaded from: classes2.dex */
    public static class GridParams extends BaseAdManager.GridParams implements NonObfuscatable {
        public String appId;
        public String appSignature;

        @Override // com.outfit7.talkingfriends.ad.BaseAdManager.GridParams
        protected String getParams() {
            return "appId=" + this.appId + ",appSignature=" + this.appSignature;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.outfit7.talkingfriends.clips.ClipProvider
    public GridParams newGridParams() {
        return new GridParams();
    }
}
