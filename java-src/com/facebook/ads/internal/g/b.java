package com.facebook.ads.internal.g;

import android.content.Context;
import android.content.SharedPreferences;
import android.support.annotation.WorkerThread;
import com.mopub.common.GpsHelper;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes5.dex */
@WorkerThread
public class b {
    public static String a;
    public static String b;
    public static boolean c;
    public static String d;

    static {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/g/b;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/g/b;-><clinit>()V");
            safedk_b_clinit_3adbb29fbb183c64b829f10703484456();
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/g/b;-><clinit>()V");
        }
    }

    public static void a(Context context) throws Throwable {
        c.a aVarA;
        a aVarA2;
        try {
            SharedPreferences sharedPreferences = context.getSharedPreferences(com.facebook.ads.internal.w.f.a.a("SDKIDFA", context), 0);
            if (sharedPreferences.contains("attributionId")) {
                a = sharedPreferences.getString("attributionId", "");
            }
            if (sharedPreferences.contains(GpsHelper.ADVERTISING_ID_KEY)) {
                b = sharedPreferences.getString(GpsHelper.ADVERTISING_ID_KEY, "");
                c = sharedPreferences.getBoolean("limitAdTracking", c);
                d = a.c.a.name();
            }
            try {
                aVarA = c.a(context.getContentResolver());
            } catch (Exception e) {
                com.facebook.ads.internal.o.b.a(com.facebook.ads.internal.o.a.a(e, "Error retrieving attribution id from fb4a"));
                aVarA = null;
            }
            if (aVarA != null && aVarA.a != null) {
                a = aVarA.a;
            }
            if (com.facebook.ads.internal.w.b.a.a() && com.facebook.ads.internal.w.b.a.b("aid_override")) {
                a = com.facebook.ads.internal.w.b.a.a("aid_override");
            }
            try {
                aVarA2 = a.a(context, aVarA);
            } catch (Exception e2) {
                com.facebook.ads.internal.o.b.a(com.facebook.ads.internal.o.a.a(e2, "Error retrieving advertising id from Google Play Services"));
                aVarA2 = null;
            }
            if (aVarA2 != null) {
                String strA = aVarA2.a();
                Boolean boolValueOf = Boolean.valueOf(aVarA2.b());
                if (strA != null) {
                    b = strA;
                    c = boolValueOf.booleanValue();
                    d = aVarA2.c().name();
                }
            }
            SharedPreferences.Editor editorEdit = sharedPreferences.edit();
            editorEdit.putString("attributionId", a);
            editorEdit.putString(GpsHelper.ADVERTISING_ID_KEY, b);
            editorEdit.putBoolean("limitAdTracking", c);
            editorEdit.apply();
        } catch (Exception e3) {
            e3.printStackTrace();
        }
    }

    static void safedk_b_clinit_3adbb29fbb183c64b829f10703484456() {
        a = "";
        b = "";
        c = false;
        d = "";
    }
}
