package com.tapjoy.internal;

import com.ironsource.sdk.constants.Constants;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes.dex */
public final class ih {
    private static final char[] a = null;
    private static final char[] b = null;
    private final String c;

    static {
        Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/internal/ih;-><clinit>()V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.m)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.m, "Lcom/tapjoy/internal/ih;-><clinit>()V");
            safedk_ih_clinit_073bb17c48f2dfd32b41d891491b0dda();
            startTimeStats.stopMeasure("Lcom/tapjoy/internal/ih;-><clinit>()V");
        }
    }

    static void safedk_ih_clinit_073bb17c48f2dfd32b41d891491b0dda() {
        a = new char[]{'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};
        b = new char[]{'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};
    }

    public final String toString() {
        return super.toString() + "[charsetName=" + this.c + Constants.RequestParameters.RIGHT_BRACKETS;
    }

    public static char[] a(byte[] bArr) {
        char[] cArr = a;
        int length = bArr.length;
        char[] cArr2 = new char[length << 1];
        int i = 0;
        for (int i2 = 0; i2 < length; i2++) {
            int i3 = i + 1;
            cArr2[i] = cArr[(bArr[i2] & 240) >>> 4];
            i = i3 + 1;
            cArr2[i3] = cArr[bArr[i2] & 15];
        }
        return cArr2;
    }
}
