package com.google.obf;

import com.google.ads.interactivemedia.v3.api.AdErrorEvent;
import com.ironsource.sdk.constants.Constants;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: IMASDK */
/* JADX INFO: loaded from: classes2.dex */
public class he {
    private final List<AdErrorEvent.AdErrorListener> a = new ArrayList(1);

    public static void safedk_AdErrorEvent$AdErrorListener_onAdError_d8e00b97aa417cf5905e797ab84fd81e(AdErrorEvent.AdErrorListener p0, AdErrorEvent p1) {
        Logger.d("InteractiveMediaAds|SafeDK: Call> Lcom/google/ads/interactivemedia/v3/api/AdErrorEvent$AdErrorListener;->onAdError(Lcom/google/ads/interactivemedia/v3/api/AdErrorEvent;)V");
        if (DexBridge.isSDKEnabled("com.google.ads.interactivemedia.v3")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.google.ads.interactivemedia.v3", "Lcom/google/ads/interactivemedia/v3/api/AdErrorEvent$AdErrorListener;->onAdError(Lcom/google/ads/interactivemedia/v3/api/AdErrorEvent;)V");
            p0.onAdError(p1);
            startTimeStats.stopMeasure("Lcom/google/ads/interactivemedia/v3/api/AdErrorEvent$AdErrorListener;->onAdError(Lcom/google/ads/interactivemedia/v3/api/AdErrorEvent;)V");
        }
    }

    public void a(AdErrorEvent.AdErrorListener adErrorListener) {
        this.a.add(adErrorListener);
    }

    public void b(AdErrorEvent.AdErrorListener adErrorListener) {
        this.a.remove(adErrorListener);
    }

    public void a(AdErrorEvent adErrorEvent) {
        Iterator<AdErrorEvent.AdErrorListener> it = this.a.iterator();
        while (it.hasNext()) {
            safedk_AdErrorEvent$AdErrorListener_onAdError_d8e00b97aa417cf5905e797ab84fd81e(it.next(), adErrorEvent);
        }
    }

    public String toString() {
        String strValueOf = String.valueOf(this.a);
        return new StringBuilder(String.valueOf(strValueOf).length() + 38).append("ErrorListenerSupport [errorListeners=").append(strValueOf).append(Constants.RequestParameters.RIGHT_BRACKETS).toString();
    }
}
