package com.tapjoy.internal;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;

/* JADX INFO: loaded from: classes5.dex */
public final class z {
    private static final ThreadLocal a = null;
    private static final ThreadLocal b = null;

    static {
        Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/internal/z;-><clinit>()V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.m)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.m, "Lcom/tapjoy/internal/z;-><clinit>()V");
            safedk_z_clinit_558a018f09230101a5e372ea1265d322();
            startTimeStats.stopMeasure("Lcom/tapjoy/internal/z;-><clinit>()V");
        }
    }

    static void safedk_z_clinit_558a018f09230101a5e372ea1265d322() {
        a = new ThreadLocal() { // from class: com.tapjoy.internal.z.1
            @Override // java.lang.ThreadLocal
            protected final /* synthetic */ Object initialValue() {
                return new SimpleDateFormat("yyyy-MM-dd HH:mm:ssZ");
            }
        };
        b = new ThreadLocal() { // from class: com.tapjoy.internal.z.2
            @Override // java.lang.ThreadLocal
            protected final /* synthetic */ Object initialValue() {
                return new SimpleDateFormat("yyyy-MM-dd HH.mm.ss");
            }
        };
    }

    public static String a(Date date) {
        return ((DateFormat) a.get()).format(date);
    }
}
