package com.tapjoy.internal;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.TapJoyNetworkBridge;
import com.safedk.android.utils.Logger;
import java.io.IOException;
import java.io.InputStream;
import java.net.URL;
import java.net.URLConnection;

/* JADX INFO: loaded from: classes2.dex */
public final class em {
    private static em a;

    static {
        Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/internal/em;-><clinit>()V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.m)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.m, "Lcom/tapjoy/internal/em;-><clinit>()V");
            safedk_em_clinit_a5eef4d8f0839f267089e80f1dea0767();
            startTimeStats.stopMeasure("Lcom/tapjoy/internal/em;-><clinit>()V");
        }
    }

    static void safedk_em_clinit_a5eef4d8f0839f267089e80f1dea0767() {
        a = new em();
    }

    public static InputStream a(String str) throws IOException {
        URLConnection uRLConnectionUrlOpenConnection = TapJoyNetworkBridge.urlOpenConnection(new URL(str));
        TapJoyNetworkBridge.urlConnectionConnect(uRLConnectionUrlOpenConnection);
        return TapJoyNetworkBridge.urlConnectionGetInputStream(uRLConnectionUrlOpenConnection);
    }

    public static URLConnection a(URL url) {
        return TapJoyNetworkBridge.urlOpenConnection(url);
    }
}
