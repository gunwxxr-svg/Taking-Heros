package com.google.firebase.messaging;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.plus.PlusShare;
import com.google.firebase.FirebaseApp;
import com.google.firebase.analytics.connector.AnalyticsConnector;
import com.mintegral.msdk.interstitial.view.MTGInterstitialActivity;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes2.dex */
@KeepForSdk
public class MessagingAnalytics {
    public static String safedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42412(Intent p0, String p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;");
        return p0 == null ? (String) DexBridge.generateEmptyObject("Ljava/lang/String;") : p0.getStringExtra(p1);
    }

    public static boolean safedk_Intent_hasExtra_044d060ac72a6fcd2bc0705fae9d25d2(Intent p0, String p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->hasExtra(Ljava/lang/String;)Z");
        if (p0 == null) {
            return false;
        }
        return p0.hasExtra(p1);
    }

    @KeepForSdk
    public static void logNotificationReceived(Intent intent) {
        zza("_nr", intent);
    }

    @KeepForSdk
    public static void logNotificationOpen(Intent intent) {
        if (intent != null) {
            if ("1".equals(safedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42412(intent, "google.c.a.tc"))) {
                AnalyticsConnector analyticsConnector = (AnalyticsConnector) FirebaseApp.getInstance().get(AnalyticsConnector.class);
                if (Log.isLoggable("FirebaseMessaging", 3)) {
                    Log.d("FirebaseMessaging", "Received event with track-conversion=true. Setting user property and reengagement event");
                }
                if (analyticsConnector != null) {
                    String strSafedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42412 = safedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42412(intent, "google.c.a.c_id");
                    analyticsConnector.setUserProperty("fcm", "_ln", strSafedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42412);
                    Bundle bundle = new Bundle();
                    bundle.putString("source", "Firebase");
                    bundle.putString("medium", "notification");
                    bundle.putString(MTGInterstitialActivity.INTENT_CAMAPIGN, strSafedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42412);
                    analyticsConnector.logEvent("fcm", "_cmp", bundle);
                } else {
                    Log.w("FirebaseMessaging", "Unable to set user property for conversion tracking:  analytics library is missing");
                }
            } else if (Log.isLoggable("FirebaseMessaging", 3)) {
                Log.d("FirebaseMessaging", "Received event with track-conversion=false. Do not set user property");
            }
        }
        zza("_no", intent);
    }

    @KeepForSdk
    public static void logNotificationDismiss(Intent intent) {
        zza("_nd", intent);
    }

    @KeepForSdk
    public static void logNotificationForeground(Intent intent) {
        zza("_nf", intent);
    }

    @KeepForSdk
    public static boolean shouldUploadMetrics(Intent intent) {
        if (intent == null) {
            return false;
        }
        return "1".equals(safedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42412(intent, "google.c.a.e"));
    }

    private static void zza(String str, Intent intent) {
        Bundle bundle = new Bundle();
        String strSafedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42412 = safedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42412(intent, "google.c.a.c_id");
        if (strSafedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42412 != null) {
            bundle.putString("_nmid", strSafedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42412);
        }
        String strSafedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42413 = safedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42412(intent, "google.c.a.c_l");
        if (strSafedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42413 != null) {
            bundle.putString("_nmn", strSafedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42413);
        }
        String strSafedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42414 = safedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42412(intent, "google.c.a.m_l");
        if (!TextUtils.isEmpty(strSafedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42414)) {
            bundle.putString(PlusShare.KEY_CALL_TO_ACTION_LABEL, strSafedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42414);
        }
        String strSafedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42415 = safedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42412(intent, "google.c.a.m_c");
        if (!TextUtils.isEmpty(strSafedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42415)) {
            bundle.putString("message_channel", strSafedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42415);
        }
        String strSafedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42416 = safedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42412(intent, "from");
        if (strSafedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42416 == null || !strSafedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42416.startsWith("/topics/")) {
            strSafedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42416 = null;
        }
        if (strSafedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42416 != null) {
            bundle.putString("_nt", strSafedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42416);
        }
        if (safedk_Intent_hasExtra_044d060ac72a6fcd2bc0705fae9d25d2(intent, "google.c.a.ts")) {
            try {
                bundle.putInt("_nmt", Integer.parseInt(safedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42412(intent, "google.c.a.ts")));
            } catch (NumberFormatException e) {
                Log.w("FirebaseMessaging", "Error while parsing timestamp in GCM event", e);
            }
        }
        if (safedk_Intent_hasExtra_044d060ac72a6fcd2bc0705fae9d25d2(intent, "google.c.a.udt")) {
            try {
                bundle.putInt("_ndt", Integer.parseInt(safedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42412(intent, "google.c.a.udt")));
            } catch (NumberFormatException e2) {
                Log.w("FirebaseMessaging", "Error while parsing use_device_time in GCM event", e2);
            }
        }
        if (Log.isLoggable("FirebaseMessaging", 3)) {
            String strValueOf = String.valueOf(bundle);
            Log.d("FirebaseMessaging", new StringBuilder(String.valueOf(str).length() + 22 + String.valueOf(strValueOf).length()).append("Sending event=").append(str).append(" params=").append(strValueOf).toString());
        }
        AnalyticsConnector analyticsConnector = (AnalyticsConnector) FirebaseApp.getInstance().get(AnalyticsConnector.class);
        if (analyticsConnector != null) {
            analyticsConnector.logEvent("fcm", str, bundle);
        } else {
            Log.w("FirebaseMessaging", "Unable to log event: analytics library is missing");
        }
    }
}
