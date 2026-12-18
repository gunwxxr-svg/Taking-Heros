package com.mopub.mobileads;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import com.mopub.common.IntentActions;
import com.mopub.common.Preconditions;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes2.dex */
public class RewardedVideoBroadcastReceiver extends BaseBroadcastReceiver {
    private static IntentFilter sIntentFilter;

    @Nullable
    private RewardedVastVideoInterstitial.RewardedVideoInterstitialListener mRewardedVideoListener;

    /* JADX WARN: Illegal instructions before constructor call */
    public RewardedVideoBroadcastReceiver(@Nullable RewardedVastVideoInterstitial.RewardedVideoInterstitialListener rewardedVideoListener, long broadcastIdentifier) {
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/mobileads/RewardedVideoBroadcastReceiver;-><init>(Lcom/mopub/mobileads/RewardedVastVideoInterstitial$RewardedVideoInterstitialListener;J)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(rewardedVideoListener, broadcastIdentifier, startTimeStats);
        startTimeStats.stopMeasure("Lcom/mopub/mobileads/RewardedVideoBroadcastReceiver;-><init>(Lcom/mopub/mobileads/RewardedVastVideoInterstitial$RewardedVideoInterstitialListener;J)V");
    }

    public static void safedk_IntentFilter_addAction_aa6dd695748b33fe53df15cb44487985(IntentFilter p0, String p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/IntentFilter;->addAction(Ljava/lang/String;)V");
        if (p0 == null) {
            return;
        }
        p0.addAction(p1);
    }

    public static String safedk_Intent_getAction_830d35ee9f1cbab50142a5e61188aff0(Intent p0) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->getAction()Ljava/lang/String;");
        return p0 == null ? (String) DexBridge.generateEmptyObject("Ljava/lang/String;") : p0.getAction();
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(@NonNull Context context, @NonNull Intent intent) {
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/mobileads/RewardedVideoBroadcastReceiver;->onReceive(Landroid/content/Context;Landroid/content/Intent;)V");
        if (DexBridge.isSDKEnabled("com.mopub")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mopub", "Lcom/mopub/mobileads/RewardedVideoBroadcastReceiver;->onReceive(Landroid/content/Context;Landroid/content/Intent;)V");
            safedk_RewardedVideoBroadcastReceiver_onReceive_1eb6a2aee0d1ac46971da9ac7d3f84f8(context, intent);
            startTimeStats.stopMeasure("Lcom/mopub/mobileads/RewardedVideoBroadcastReceiver;->onReceive(Landroid/content/Context;Landroid/content/Intent;)V");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private RewardedVideoBroadcastReceiver(RewardedVastVideoInterstitial.RewardedVideoInterstitialListener p1, long p2, StartTimeStats p4) {
        super(p2);
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/mobileads/RewardedVideoBroadcastReceiver;-><init>(Lcom/mopub/mobileads/RewardedVastVideoInterstitial$RewardedVideoInterstitialListener;J)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.mopub|Lcom/mopub/mobileads/RewardedVideoBroadcastReceiver;-><init>(Lcom/mopub/mobileads/RewardedVastVideoInterstitial$RewardedVideoInterstitialListener;J)V")) {
            return;
        }
        super(p2);
        this.mRewardedVideoListener = p1;
        getIntentFilter();
    }

    @Override // com.mopub.mobileads.BaseBroadcastReceiver
    @NonNull
    public IntentFilter getIntentFilter() {
        if (sIntentFilter == null) {
            sIntentFilter = new IntentFilter();
            safedk_IntentFilter_addAction_aa6dd695748b33fe53df15cb44487985(sIntentFilter, IntentActions.ACTION_REWARDED_VIDEO_COMPLETE);
        }
        return sIntentFilter;
    }

    public void safedk_RewardedVideoBroadcastReceiver_onReceive_1eb6a2aee0d1ac46971da9ac7d3f84f8(Context p0, Intent p1) {
        Preconditions.checkNotNull(p0);
        Preconditions.checkNotNull(p1);
        if (this.mRewardedVideoListener != null && shouldConsumeBroadcast(p1)) {
            String action = safedk_Intent_getAction_830d35ee9f1cbab50142a5e61188aff0(p1);
            if (IntentActions.ACTION_REWARDED_VIDEO_COMPLETE.equals(action)) {
                this.mRewardedVideoListener.onVideoComplete();
                unregister(this);
            }
        }
    }
}
