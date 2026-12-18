package com.inmobi.commons.core.utilities.b;

import android.annotation.SuppressLint;
import android.content.Context;
import android.media.AudioManager;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import android.support.annotation.NonNull;
import com.safedk.android.internal.partials.inMobiNetworkBridge;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: compiled from: DeviceInfo.java */
/* JADX INFO: loaded from: classes3.dex */
public class b {
    @SuppressLint({"MissingPermission"})
    private static String b() {
        ConnectivityManager connectivityManager;
        NetworkInfo networkInfoConnectivityManagerGetActiveNetworkInfo;
        Context contextB = com.inmobi.commons.a.a.b();
        if (contextB == null) {
            return "";
        }
        if (!com.inmobi.commons.core.utilities.e.a(contextB, "root", "android.permission.ACCESS_NETWORK_STATE") || (connectivityManager = (ConnectivityManager) contextB.getSystemService("connectivity")) == null || (networkInfoConnectivityManagerGetActiveNetworkInfo = inMobiNetworkBridge.connectivityManagerGetActiveNetworkInfo(connectivityManager)) == null) {
            return "";
        }
        int type = networkInfoConnectivityManagerGetActiveNetworkInfo.getType();
        int subtype = networkInfoConnectivityManagerGetActiveNetworkInfo.getSubtype();
        if (type == 0) {
            return type + "|" + subtype;
        }
        if (type == 1) {
            return "1";
        }
        return Integer.toString(type);
    }

    public static Map<String, String> a(boolean z) {
        int streamVolume;
        HashMap map = new HashMap();
        try {
            map.put("d-brand-name", Build.BRAND);
            map.put("d-manufacturer-name", Build.MANUFACTURER);
            map.put("d-model-name", Build.MODEL);
            map.put("d-nettype-raw", b());
            map.put("d-localization", Locale.getDefault().toString());
            Context contextB = com.inmobi.commons.a.a.b();
            if (contextB == null || z) {
                streamVolume = 0;
            } else {
                AudioManager audioManager = (AudioManager) contextB.getSystemService("audio");
                streamVolume = (audioManager.getStreamVolume(3) * 100) / audioManager.getStreamMaxVolume(3);
            }
            map.put("d-media-volume", String.valueOf(streamVolume));
        } catch (Exception e) {
            b.class.getSimpleName();
            new StringBuilder("SDK encountered unexpected error in getting device info; ").append(e.getMessage());
        }
        return map;
    }

    public static int a() {
        String strB = b();
        if (strB.startsWith("0")) {
            return 0;
        }
        if (strB.startsWith("1")) {
            return 1;
        }
        return 2;
    }

    public static int a(@NonNull Context context) {
        return ((AudioManager) context.getSystemService("audio")).getStreamVolume(3);
    }
}
