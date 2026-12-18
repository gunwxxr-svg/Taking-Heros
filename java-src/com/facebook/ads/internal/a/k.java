package com.facebook.ads.internal.a;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
class k extends b {
    private static final String d = null;
    private final Uri e;
    private final Map<String, String> f;

    static {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/a/k;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/a/k;-><clinit>()V");
            safedk_k_clinit_6e8a6a259868101b9e3eca97fcd0d4ce();
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/a/k;-><clinit>()V");
        }
    }

    k(Context context, com.facebook.ads.internal.s.c cVar, String str, Uri uri, Map<String, String> map) {
        super(context, cVar, str);
        this.e = uri;
        this.f = map;
    }

    static void safedk_k_clinit_6e8a6a259868101b9e3eca97fcd0d4ce() {
        d = k.class.getSimpleName();
    }

    @Override // com.facebook.ads.internal.a.b
    public void a() {
        com.facebook.ads.internal.s.f fVar = com.facebook.ads.internal.s.f.a;
        String queryParameter = this.e.getQueryParameter("priority");
        if (!TextUtils.isEmpty(queryParameter)) {
            try {
                fVar = com.facebook.ads.internal.s.f.values()[Integer.valueOf(queryParameter).intValue()];
            } catch (Exception e) {
            }
        }
        this.b.a(this.c, this.f, this.e.getQueryParameter("type"), fVar);
    }
}
