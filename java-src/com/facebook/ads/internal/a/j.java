package com.facebook.ads.internal.a;

import android.content.Context;
import android.net.Uri;
import android.support.annotation.Nullable;
import android.util.Log;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class j extends h {
    private static final String e = null;
    private final Uri f;
    private final Map<String, String> g;

    static {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/a/j;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/a/j;-><clinit>()V");
            safedk_j_clinit_990e055eac072dff8e66f084c32fb7ba();
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/a/j;-><clinit>()V");
        }
    }

    j(Context context, com.facebook.ads.internal.s.c cVar, String str, Uri uri, Map<String, String> map, m mVar) {
        super(context, cVar, str, mVar);
        this.f = uri;
        this.g = map;
    }

    static void safedk_j_clinit_990e055eac072dff8e66f084c32fb7ba() {
        e = j.class.getSimpleName();
    }

    @Override // com.facebook.ads.internal.a.b
    @Nullable
    public a b() {
        try {
            com.facebook.ads.internal.w.e.g.a(new com.facebook.ads.internal.w.e.g(), this.a, Uri.parse(this.f.getQueryParameter("link")), this.c);
            return null;
        } catch (Exception e2) {
            Log.d(e, "Failed to open link url: " + this.f.toString(), e2);
            return a.a;
        }
    }

    @Override // com.facebook.ads.internal.a.h
    void e() {
        a(this.g, b());
    }
}
