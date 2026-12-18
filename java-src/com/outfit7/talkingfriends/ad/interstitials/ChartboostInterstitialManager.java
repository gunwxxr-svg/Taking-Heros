package com.outfit7.talkingfriends.ad.interstitials;

import android.app.Activity;
import com.chartboost.sdk.Chartboost;
import com.outfit7.funnetworks.util.Util;
import com.outfit7.talkingfriends.ChartboostManager;
import com.outfit7.talkingfriends.ad.Interstitial;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import com.safedk.android.utils.b;

/* JADX INFO: loaded from: classes4.dex */
public class ChartboostInterstitialManager {
    private boolean initialised;
    private Interstitial mInterstitial;
    int nCBShown;
    private int nStart;

    public static void safedk_Chartboost_onDestroy_46e04bb1a5bfa2727662cb1f37a34773(Activity p0) {
        Logger.d("Chartboost|SafeDK: Call> Lcom/chartboost/sdk/Chartboost;->onDestroy(Landroid/app/Activity;)V");
        if (DexBridge.isSDKEnabled(b.a)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.a, "Lcom/chartboost/sdk/Chartboost;->onDestroy(Landroid/app/Activity;)V");
            Chartboost.onDestroy(p0);
            startTimeStats.stopMeasure("Lcom/chartboost/sdk/Chartboost;->onDestroy(Landroid/app/Activity;)V");
        }
    }

    public static void safedk_Chartboost_onStart_f1274b3f8a0c83d4687a3a6ff6870613(Activity p0) {
        Logger.d("Chartboost|SafeDK: Call> Lcom/chartboost/sdk/Chartboost;->onStart(Landroid/app/Activity;)V");
        if (DexBridge.isSDKEnabled(b.a)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.a, "Lcom/chartboost/sdk/Chartboost;->onStart(Landroid/app/Activity;)V");
            Chartboost.onStart(p0);
            startTimeStats.stopMeasure("Lcom/chartboost/sdk/Chartboost;->onStart(Landroid/app/Activity;)V");
        }
    }

    public static void safedk_Chartboost_onStop_619e3be2ab3cb315e83a47791bebf5de(Activity p0) {
        Logger.d("Chartboost|SafeDK: Call> Lcom/chartboost/sdk/Chartboost;->onStop(Landroid/app/Activity;)V");
        if (DexBridge.isSDKEnabled(b.a)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.a, "Lcom/chartboost/sdk/Chartboost;->onStop(Landroid/app/Activity;)V");
            Chartboost.onStop(p0);
            startTimeStats.stopMeasure("Lcom/chartboost/sdk/Chartboost;->onStop(Landroid/app/Activity;)V");
        }
    }

    public ChartboostInterstitialManager(Interstitial interstitial) {
        this.mInterstitial = interstitial;
    }

    synchronized void init(String appId, String appSignature) {
        Util.ensureUiThread();
        if (!this.initialised) {
            ChartboostManager.init(this.mInterstitial.adManagerCallback, appId, appSignature);
            this.initialised = true;
            if (this.nStart > 0) {
                this.nStart--;
                onStart();
            }
        }
    }

    public synchronized void onNewIntent() {
        if (this.mInterstitial.getCurrAdProvider() instanceof ChartboostInterstitial) {
            ((ChartboostInterstitial) this.mInterstitial.getCurrAdProvider()).closeInterstitial();
        }
    }

    public synchronized void onStart() {
        Util.ensureUiThread();
        this.nStart++;
        if (this.initialised) {
            Activity main = this.mInterstitial.adManagerCallback.getActivity();
            safedk_Chartboost_onStart_f1274b3f8a0c83d4687a3a6ff6870613(main);
        }
    }

    public synchronized void onStop() {
        Util.ensureUiThread();
        this.nStart--;
        if (this.initialised) {
            Activity main = this.mInterstitial.adManagerCallback.getActivity();
            safedk_Chartboost_onStop_619e3be2ab3cb315e83a47791bebf5de(main);
        }
    }

    public synchronized void onDestroy() {
        Util.ensureUiThread();
        if (this.initialised) {
            Activity main = this.mInterstitial.adManagerCallback.getActivity();
            safedk_Chartboost_onDestroy_46e04bb1a5bfa2727662cb1f37a34773(main);
        }
    }

    synchronized boolean isInitialised() {
        return this.initialised;
    }

    synchronized boolean isStarted() {
        return this.nStart > 0;
    }

    synchronized void adShown() {
        this.nCBShown++;
    }

    synchronized void adHidden() {
        this.nCBShown--;
    }

    synchronized boolean isAdShown() {
        return this.nCBShown > 0;
    }

    boolean canFetchNewAd() {
        return !isAdShown();
    }
}
