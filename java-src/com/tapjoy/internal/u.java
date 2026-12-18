package com.tapjoy.internal;

import android.graphics.Bitmap;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.TapJoyNetworkBridge;
import com.safedk.android.utils.Logger;
import java.io.IOException;
import java.io.InputStream;
import java.net.ContentHandler;
import java.net.URLConnection;

/* JADX INFO: loaded from: classes5.dex */
public final class u extends ContentHandler {
    public static final u a = null;

    static {
        Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/internal/u;-><clinit>()V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.m)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.m, "Lcom/tapjoy/internal/u;-><clinit>()V");
            safedk_u_clinit_b8652f14e3ab68f1f60cc646dd460020();
            startTimeStats.stopMeasure("Lcom/tapjoy/internal/u;-><clinit>()V");
        }
    }

    @Override // java.net.ContentHandler
    public final /* synthetic */ Object getContent(URLConnection uRLConnection) {
        return a(uRLConnection);
    }

    static void safedk_u_clinit_b8652f14e3ab68f1f60cc646dd460020() {
        a = new u();
    }

    private u() {
    }

    private static Bitmap a(URLConnection uRLConnection) throws IOException {
        InputStream inputStreamUrlConnectionGetInputStream = TapJoyNetworkBridge.urlConnectionGetInputStream(uRLConnection);
        try {
            return v.a.b(inputStreamUrlConnectionGetInputStream);
        } finally {
            inputStreamUrlConnectionGetInputStream.close();
        }
    }

    public static Bitmap a(InputStream inputStream) throws IOException {
        try {
            return v.a.b(inputStream);
        } finally {
            inputStream.close();
        }
    }
}
