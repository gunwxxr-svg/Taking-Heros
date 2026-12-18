package com.google.android.gms.tagmanager;

import android.content.Context;
import com.google.android.gms.analytics.GoogleAnalytics;
import com.google.android.gms.analytics.Tracker;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes.dex */
public final class zzgf {
    private Tracker zzrh;
    private Context zzri;
    private GoogleAnalytics zzrk;

    public zzgf(Context context) {
        this.zzri = context;
    }

    public static GoogleAnalytics safedk_GoogleAnalytics_getInstance_d23d00be1ffddd89788dcf13c243efbf(Context p0) {
        Logger.d("GooglePlayAnalytics|SafeDK: Call> Lcom/google/android/gms/analytics/GoogleAnalytics;->getInstance(Landroid/content/Context;)Lcom/google/android/gms/analytics/GoogleAnalytics;");
        if (!DexBridge.isSDKEnabled("com.google.android.gms.analytics")) {
            return (GoogleAnalytics) DexBridge.generateEmptyObject("Lcom/google/android/gms/analytics/GoogleAnalytics;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.android.gms.analytics", "Lcom/google/android/gms/analytics/GoogleAnalytics;->getInstance(Landroid/content/Context;)Lcom/google/android/gms/analytics/GoogleAnalytics;");
        GoogleAnalytics googleAnalytics = GoogleAnalytics.getInstance(p0);
        startTimeStats.stopMeasure("Lcom/google/android/gms/analytics/GoogleAnalytics;->getInstance(Landroid/content/Context;)Lcom/google/android/gms/analytics/GoogleAnalytics;");
        return googleAnalytics;
    }

    public static Tracker safedk_GoogleAnalytics_newTracker_7531fbaf9a4c4fbd6ccd8b968138186d(GoogleAnalytics p0, String p1) {
        Logger.d("GooglePlayAnalytics|SafeDK: Call> Lcom/google/android/gms/analytics/GoogleAnalytics;->newTracker(Ljava/lang/String;)Lcom/google/android/gms/analytics/Tracker;");
        if (!DexBridge.isSDKEnabled("com.google.android.gms.analytics")) {
            return (Tracker) DexBridge.generateEmptyObject("Lcom/google/android/gms/analytics/Tracker;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.android.gms.analytics", "Lcom/google/android/gms/analytics/GoogleAnalytics;->newTracker(Ljava/lang/String;)Lcom/google/android/gms/analytics/Tracker;");
        Tracker trackerNewTracker = p0.newTracker(p1);
        startTimeStats.stopMeasure("Lcom/google/android/gms/analytics/GoogleAnalytics;->newTracker(Ljava/lang/String;)Lcom/google/android/gms/analytics/Tracker;");
        return trackerNewTracker;
    }

    public static void safedk_GoogleAnalytics_setLogger_4f3556e55f43b9c88981ecc12c44c375(GoogleAnalytics p0, com.google.android.gms.analytics.Logger p1) {
        Logger.d("GooglePlayAnalytics|SafeDK: Call> Lcom/google/android/gms/analytics/GoogleAnalytics;->setLogger(Lcom/google/android/gms/analytics/Logger;)V");
        if (DexBridge.isSDKEnabled("com.google.android.gms.analytics")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.google.android.gms.analytics", "Lcom/google/android/gms/analytics/GoogleAnalytics;->setLogger(Lcom/google/android/gms/analytics/Logger;)V");
            p0.setLogger(p1);
            startTimeStats.stopMeasure("Lcom/google/android/gms/analytics/GoogleAnalytics;->setLogger(Lcom/google/android/gms/analytics/Logger;)V");
        }
    }

    public final Tracker zzdy(String str) {
        zzdz(str);
        return this.zzrh;
    }

    private final synchronized void zzdz(String str) {
        if (this.zzrk == null) {
            this.zzrk = safedk_GoogleAnalytics_getInstance_d23d00be1ffddd89788dcf13c243efbf(this.zzri);
            safedk_GoogleAnalytics_setLogger_4f3556e55f43b9c88981ecc12c44c375(this.zzrk, new zzgg());
            this.zzrh = safedk_GoogleAnalytics_newTracker_7531fbaf9a4c4fbd6ccd8b968138186d(this.zzrk, str);
        }
    }
}
