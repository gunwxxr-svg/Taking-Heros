package com.adcolony.sdk;

import com.google.android.gms.common.util.AndroidUtilsLight;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public class ADCGeneratedCrypto {
    private static final byte[] a = null;
    private static final byte[] b = null;

    static {
        Logger.d("AdColony|SafeDK: Execution> Lcom/adcolony/sdk/ADCGeneratedCrypto;-><clinit>()V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.f)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.f, "Lcom/adcolony/sdk/ADCGeneratedCrypto;-><clinit>()V");
            safedk_ADCGeneratedCrypto_clinit_31daee4db82ce711d0ef51654196a12a();
            startTimeStats.stopMeasure("Lcom/adcolony/sdk/ADCGeneratedCrypto;-><clinit>()V");
        }
    }

    private native byte[] nativeDecryptBase64(byte[] bArr, byte[] bArr2, byte[] bArr3, int i);

    static void safedk_ADCGeneratedCrypto_clinit_31daee4db82ce711d0ef51654196a12a() {
        a = new byte[]{-45, -6, -74, 58, -77, 8, 91, -128, -97, 10, 95, -80, 60, 27, -69, -13, -11, -25, 110, -57, -9, -38, -122, -36, 101, -119, 41, -86, 47, 85, 125, -75};
        b = new byte[]{40, -40, -46, -26, -42, -70, 119, 81, -118, 58, 66, 116, -102, 59, -43, -125, 14, 23, -51, 112, -8, -112, -124, -89};
    }

    public static byte[] decrypt(byte[] base64Buffer) {
        try {
            ADCGeneratedCrypto aDCGeneratedCrypto = new ADCGeneratedCrypto();
            byte[] bArrDigest = MessageDigest.getInstance(AndroidUtilsLight.DIGEST_ALGORITHM_SHA512).digest(aDCGeneratedCrypto.getClass().getSimpleName().getBytes());
            byte[] bArr = new byte[a.length];
            byte[] bArr2 = new byte[b.length];
            for (int i = 0; i < bArr.length; i++) {
                bArr[i] = (byte) (a[i] ^ bArrDigest[i]);
            }
            for (int i2 = 0; i2 < bArr2.length; i2++) {
                bArr2[i2] = (byte) (b[i2] ^ bArrDigest[i2]);
            }
            if (!new String(base64Buffer, 0, 10).equals("adc_base64")) {
                return null;
            }
            byte[] bArrCopyOfRange = Arrays.copyOfRange(base64Buffer, 10, base64Buffer.length);
            return aDCGeneratedCrypto.nativeDecryptBase64(bArr, bArr2, bArrCopyOfRange, bArrCopyOfRange.length);
        } catch (NoSuchAlgorithmException e) {
            return null;
        }
    }
}
