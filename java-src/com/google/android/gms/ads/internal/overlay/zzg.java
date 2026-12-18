package com.google.android.gms.ads.internal.overlay;

import com.google.android.gms.internal.ads.zzadh;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes.dex */
@zzadh
final class zzg extends Exception {
    /* JADX WARN: Illegal instructions before constructor call */
    public zzg(String str) {
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Execution> Lcom/google/android/gms/ads/internal/overlay/zzg;-><init>(Ljava/lang/String;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(str, startTimeStats);
        startTimeStats.stopMeasure("Lcom/google/android/gms/ads/internal/overlay/zzg;-><init>(Ljava/lang/String;)V");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private zzg(String p1, StartTimeStats p2) {
        super("SafeDK: SDK com.google.ads has been disabled");
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Execution> Lcom/google/android/gms/ads/internal/overlay/zzg;-><init>(Ljava/lang/String;)V");
        if (DexBridge.startMeasureIfSDKEnabled("com.google.ads|Lcom/google/android/gms/ads/internal/overlay/zzg;-><init>(Ljava/lang/String;)V")) {
            super(p1);
        }
    }
}
