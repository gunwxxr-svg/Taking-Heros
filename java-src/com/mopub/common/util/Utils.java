package com.mopub.common.util;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.security.MessageDigest;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes3.dex */
public class Utils {
    private static final AtomicLong sNextGeneratedId = null;

    static {
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/common/util/Utils;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.mopub")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mopub", "Lcom/mopub/common/util/Utils;-><clinit>()V");
            safedk_Utils_clinit_a91ed780bffb254effc5d721f064521b();
            startTimeStats.stopMeasure("Lcom/mopub/common/util/Utils;-><clinit>()V");
        }
    }

    static void safedk_Utils_clinit_a91ed780bffb254effc5d721f064521b() {
        sNextGeneratedId = new AtomicLong(1L);
    }

    public static String sha1(String string) {
        StringBuilder stringBuilder = new StringBuilder();
        try {
            MessageDigest digest = MessageDigest.getInstance("SHA-1");
            byte[] bytes = string.getBytes("UTF-8");
            digest.update(bytes, 0, bytes.length);
            byte[] bytes2 = digest.digest();
            for (byte b : bytes2) {
                stringBuilder.append(String.format("%02X", Byte.valueOf(b)));
            }
            return stringBuilder.toString().toLowerCase(Locale.US);
        } catch (Exception e) {
            return "";
        }
    }

    public static long generateUniqueId() {
        long result;
        long newValue;
        do {
            result = sNextGeneratedId.get();
            newValue = result + 1;
            if (newValue > 9223372036854775806L) {
                newValue = 1;
            }
        } while (!sNextGeneratedId.compareAndSet(result, newValue));
        return result;
    }

    public static boolean bitMaskContainsFlag(int bitMask, int flag) {
        return (bitMask & flag) != 0;
    }
}
