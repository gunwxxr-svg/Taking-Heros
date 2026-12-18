package com.mopub.mobileads;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.support.annotation.NonNull;
import com.mopub.common.IntentActions;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes.dex */
public class EventForwardingBroadcastReceiver extends BaseBroadcastReceiver {
    private static IntentFilter sIntentFilter;
    private final CustomEventInterstitial.CustomEventInterstitialListener mCustomEventInterstitialListener;

    /* JADX WARN: Illegal instructions before constructor call */
    public EventForwardingBroadcastReceiver(CustomEventInterstitial.CustomEventInterstitialListener customEventInterstitialListener, long broadcastIdentifier) {
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/mobileads/EventForwardingBroadcastReceiver;-><init>(Lcom/mopub/mobileads/CustomEventInterstitial$CustomEventInterstitialListener;J)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(customEventInterstitialListener, broadcastIdentifier, startTimeStats);
        startTimeStats.stopMeasure("Lcom/mopub/mobileads/EventForwardingBroadcastReceiver;-><init>(Lcom/mopub/mobileads/CustomEventInterstitial$CustomEventInterstitialListener;J)V");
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
    public void onReceive(Context context, Intent intent) {
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/mobileads/EventForwardingBroadcastReceiver;->onReceive(Landroid/content/Context;Landroid/content/Intent;)V");
        if (DexBridge.isSDKEnabled("com.mopub")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mopub", "Lcom/mopub/mobileads/EventForwardingBroadcastReceiver;->onReceive(Landroid/content/Context;Landroid/content/Intent;)V");
            safedk_EventForwardingBroadcastReceiver_onReceive_3e5bd1fe4a901399466fe83177893971(context, intent);
            startTimeStats.stopMeasure("Lcom/mopub/mobileads/EventForwardingBroadcastReceiver;->onReceive(Landroid/content/Context;Landroid/content/Intent;)V");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private EventForwardingBroadcastReceiver(CustomEventInterstitial.CustomEventInterstitialListener p1, long p2, StartTimeStats p4) {
        super(p2);
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/mobileads/EventForwardingBroadcastReceiver;-><init>(Lcom/mopub/mobileads/CustomEventInterstitial$CustomEventInterstitialListener;J)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.mopub|Lcom/mopub/mobileads/EventForwardingBroadcastReceiver;-><init>(Lcom/mopub/mobileads/CustomEventInterstitial$CustomEventInterstitialListener;J)V")) {
            return;
        }
        super(p2);
        this.mCustomEventInterstitialListener = p1;
        getIntentFilter();
    }

    @Override // com.mopub.mobileads.BaseBroadcastReceiver
    @NonNull
    public IntentFilter getIntentFilter() {
        if (sIntentFilter == null) {
            sIntentFilter = new IntentFilter();
            safedk_IntentFilter_addAction_aa6dd695748b33fe53df15cb44487985(sIntentFilter, IntentActions.ACTION_INTERSTITIAL_FAIL);
            safedk_IntentFilter_addAction_aa6dd695748b33fe53df15cb44487985(sIntentFilter, IntentActions.ACTION_INTERSTITIAL_SHOW);
            safedk_IntentFilter_addAction_aa6dd695748b33fe53df15cb44487985(sIntentFilter, IntentActions.ACTION_INTERSTITIAL_DISMISS);
            safedk_IntentFilter_addAction_aa6dd695748b33fe53df15cb44487985(sIntentFilter, IntentActions.ACTION_INTERSTITIAL_CLICK);
        }
        return sIntentFilter;
    }

    public void safedk_EventForwardingBroadcastReceiver_onReceive_3e5bd1fe4a901399466fe83177893971(Context p0, Intent p1) {
        if (this.mCustomEventInterstitialListener != null && shouldConsumeBroadcast(p1)) {
            String action = safedk_Intent_getAction_830d35ee9f1cbab50142a5e61188aff0(p1);
            if (IntentActions.ACTION_INTERSTITIAL_FAIL.equals(action)) {
                this.mCustomEventInterstitialListener.onInterstitialFailed(MoPubErrorCode.NETWORK_INVALID_STATE);
                return;
            }
            if (IntentActions.ACTION_INTERSTITIAL_SHOW.equals(action)) {
                this.mCustomEventInterstitialListener.onInterstitialShown();
                return;
            }
            if (IntentActions.ACTION_INTERSTITIAL_DISMISS.equals(action)) {
                this.mCustomEventInterstitialListener.onInterstitialDismissed();
                unregister(this);
            } else if (IntentActions.ACTION_INTERSTITIAL_CLICK.equals(action)) {
                this.mCustomEventInterstitialListener.onInterstitialClicked();
            }
        }
    }
}
