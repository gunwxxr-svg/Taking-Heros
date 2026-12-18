package com.tapjoy.internal;

import com.google.android.exoplayer2.C;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes2.dex */
public final class cp {
    public static final Charset a = null;
    public static final Charset b = null;
    public static final Charset c = null;
    public static final Charset d = null;
    public static final Charset e = null;
    public static final Charset f = null;

    static {
        Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/internal/cp;-><clinit>()V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.m)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.m, "Lcom/tapjoy/internal/cp;-><clinit>()V");
            safedk_cp_clinit_02398789532782ad71067d8798f6eb03();
            startTimeStats.stopMeasure("Lcom/tapjoy/internal/cp;-><clinit>()V");
        }
    }

    static void safedk_cp_clinit_02398789532782ad71067d8798f6eb03() {
        a = Charset.forName(C.ASCII_NAME);
        b = Charset.forName("ISO-8859-1");
        c = Charset.forName("UTF-8");
        d = Charset.forName("UTF-16BE");
        e = Charset.forName("UTF-16LE");
        f = Charset.forName(C.UTF16_NAME);
    }
}
