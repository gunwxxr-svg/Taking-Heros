package com.facebook.ads.internal.a;

import android.content.Context;
import android.net.Uri;
import android.util.Log;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes3.dex */
public class l extends b {
    private static final String d = null;
    private final Uri e;

    static {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/a/l;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/a/l;-><clinit>()V");
            safedk_l_clinit_e4cf26d882a3367f278d999b8255f2b4();
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/a/l;-><clinit>()V");
        }
    }

    public l(Context context, com.facebook.ads.internal.s.c cVar, String str, Uri uri) {
        super(context, cVar, str);
        this.e = uri;
    }

    static void safedk_l_clinit_e4cf26d882a3367f278d999b8255f2b4() {
        d = l.class.getSimpleName();
    }

    @Override // com.facebook.ads.internal.a.b
    public void a() {
        try {
            Log.w("REDIRECTACTION: ", this.e.toString());
            com.facebook.ads.internal.w.e.g.a(new com.facebook.ads.internal.w.e.g(), this.a, this.e, this.c);
        } catch (Exception e) {
            Log.d(d, "Failed to open link url: " + this.e.toString(), e);
        }
    }
}
