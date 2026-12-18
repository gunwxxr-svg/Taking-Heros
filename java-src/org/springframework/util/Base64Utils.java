package org.springframework.util;

import android.os.Build;
import android.util.Base64;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
public class Base64Utils {
    private static final Boolean froyoOrNewer = null;

    static {
        Logger.d("SpringFramework|SafeDK: Execution> Lorg/springframework/util/Base64Utils;-><clinit>()V");
        if (DexBridge.isSDKEnabled("org.springframework")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("org.springframework", "Lorg/springframework/util/Base64Utils;-><clinit>()V");
            safedk_Base64Utils_clinit_8b2d3f30d4302181d2365933c5778638();
            startTimeStats.stopMeasure("Lorg/springframework/util/Base64Utils;-><clinit>()V");
        }
    }

    static void safedk_Base64Utils_clinit_8b2d3f30d4302181d2365933c5778638() {
        froyoOrNewer = Boolean.valueOf(Build.VERSION.SDK_INT >= 8);
    }

    public static byte[] encode(byte[] input) {
        return froyoOrNewer.booleanValue() ? Base64.encode(input, 2) : org.springframework.util.support.Base64.encodeBytesToBytes(input);
    }

    public static String encodeToString(byte[] input) {
        return froyoOrNewer.booleanValue() ? Base64.encodeToString(input, 2) : org.springframework.util.support.Base64.encodeBytes(input);
    }

    public static byte[] decode(byte[] input) {
        if (froyoOrNewer.booleanValue()) {
            return Base64.decode(input, 2);
        }
        try {
            return org.springframework.util.support.Base64.decode(input);
        } catch (IOException e) {
            throw new IllegalArgumentException(e.getLocalizedMessage());
        }
    }

    public static byte[] decode(String str) {
        if (froyoOrNewer.booleanValue()) {
            return Base64.decode(str, 2);
        }
        try {
            return org.springframework.util.support.Base64.decode(str);
        } catch (IOException e) {
            throw new IllegalArgumentException(e.getLocalizedMessage());
        }
    }
}
