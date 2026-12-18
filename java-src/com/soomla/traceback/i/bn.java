package com.soomla.traceback.i;

import android.content.Context;
import com.google.android.exoplayer2.extractor.ts.TsExtractor;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes3.dex */
public final class bn {

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    private static int f1324;

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    private static String f1325;

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    private static int f1326;

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    private static String f1327;

    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    private static int f1328;

    static {
        Logger.d("Soomla|SafeDK: Execution> Lcom/soomla/traceback/i/bn;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.soomla")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.soomla", "Lcom/soomla/traceback/i/bn;-><clinit>()V");
            safedk_bn_clinit_5b3e1ae2e2d9b765f5b508cfdad5347f();
            startTimeStats.stopMeasure("Lcom/soomla/traceback/i/bn;-><clinit>()V");
        }
    }

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    public static String m972(Context context) {
        switch (f1327 == null ? (char) 0 : (char) 1) {
            case 1:
                break;
            default:
                switch (f1325 == null ? (char) 0 : (char) 1) {
                    case 0:
                        int i = f1328 + 3;
                        f1326 = i % 128;
                        try {
                            if (i % 2 == 0) {
                                Class.forName(m971(117, false, "ￎ\f\u0001\u0005\u0004\u000f\u0010\u0010\u0001ￎ\r\u000f\u0003\f\u0001\u0005\u0004\u000f\u0010\u0010￡ￎ\u0013\u0004\u0001", 107, 90).intern());
                                f1325 = m971(3, true, "\u0004\u0002\u0005\ufff5", 3, 32362).intern();
                            } else {
                                Class.forName(m971(25, true, "ￎ\f\u0001\u0005\u0004\u000f\u0010\u0010\u0001ￎ\r\u000f\u0003\f\u0001\u0005\u0004\u000f\u0010\u0010￡ￎ\u0013\u0004\u0001", 13, 121).intern());
                                f1325 = m971(4, false, "\u0004\u0002\u0005\ufff5", 4, 137).intern();
                            }
                        } catch (Throwable th) {
                            f1325 = m971(5, true, "\u0004\ufff9\ufffe�\u000b", 3, 129).intern();
                        }
                        break;
                }
                switch (f1325.equals(m971(4, false, "\u0004\u0002\u0005\ufff5", 4, 137).intern()) ? (char) 1 : (char) 0) {
                    case 0:
                        break;
                    default:
                        f1327 = context.getSharedPreferences(m971(8, true, "\u0007\b\b\ufff9\u0004\ufff9�￼", 4, 129).intern(), 0).getString(m971(4, true, "\b\b\ufff7￼", 2, TsExtractor.TS_STREAM_TYPE_SPLICE_INFO).intern(), null);
                        break;
                }
                break;
        }
        String str = f1327;
        int i2 = f1326 + 79;
        f1328 = i2 % 128;
        if (i2 % 2 != 0) {
        }
        return str;
    }

    static void safedk_bn_clinit_5b3e1ae2e2d9b765f5b508cfdad5347f() {
        Object[] objArr = null;
        f1328 = 0;
        f1326 = 1;
        f1324 = 25;
        f1327 = null;
        f1325 = null;
        int i = f1328 + 79;
        f1326 = i % 128;
        switch (i % 2 == 0 ? (char) 26 : '\f') {
            case 26:
                int length = objArr.length;
                break;
        }
    }

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    private static String m971(int i, boolean z, String str, int i2, int i3) {
        Object charArray;
        char[] cArr;
        switch (str != null ? (char) 1 : (char) 0) {
            case 1:
                charArray = str.toCharArray();
                break;
            default:
                charArray = str;
                break;
        }
        char[] cArr2 = (char[]) charArray;
        char[] cArr3 = new char[i];
        int i4 = 0;
        while (i4 < i) {
            int i5 = f1326 + 85;
            f1328 = i5 % 128;
            if (i5 % 2 != 0) {
                cArr3[i4] = (char) (i3 >>> cArr2[i4]);
                cArr3[i4] = (char) (cArr3[i4] - f1324);
                i4 += 87;
            } else {
                cArr3[i4] = (char) (cArr2[i4] + i3);
                cArr3[i4] = (char) (cArr3[i4] - f1324);
                i4++;
            }
        }
        if (i2 > 0) {
            int i6 = f1328 + 99;
            f1326 = i6 % 128;
            if (i6 % 2 == 0) {
                char[] cArr4 = new char[i];
                System.arraycopy(cArr3, 0, cArr4, 0, i);
                System.arraycopy(cArr4, 0, cArr3, i % i2, i2);
                System.arraycopy(cArr4, i2, cArr3, 0, i >>> i2);
            } else {
                char[] cArr5 = new char[i];
                System.arraycopy(cArr3, 0, cArr5, 0, i);
                System.arraycopy(cArr5, 0, cArr3, i - i2, i2);
                System.arraycopy(cArr5, i2, cArr3, 0, i - i2);
            }
        }
        if (z) {
            cArr = new char[i];
            int i7 = 0;
            while (true) {
                switch (i7 < i ? (char) 1 : (char) 0) {
                    case 0:
                        int i8 = f1326 + 125;
                        f1328 = i8 % 128;
                        if (i8 % 2 != 0) {
                        }
                        break;
                    default:
                        cArr[i7] = cArr3[(i - i7) - 1];
                        i7++;
                        break;
                }
            }
        } else {
            cArr = cArr3;
        }
        return new String(cArr);
    }
}
