package com.inmobi.ads.cache;

import android.net.Uri;
import android.support.annotation.NonNull;
import com.inmobi.signals.o;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.inMobiFilesBridge;
import com.safedk.android.utils.Logger;
import java.io.File;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: AdAssetFetcher.java */
/* JADX INFO: loaded from: classes.dex */
public final class c {
    private static final String b = null;
    e a;

    static {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/ads/cache/c;-><clinit>()V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/ads/cache/c;-><clinit>()V");
            safedk_c_clinit_7d09d6590f34d05324d108330ace3c15();
            startTimeStats.stopMeasure("Lcom/inmobi/ads/cache/c;-><clinit>()V");
        }
    }

    static void safedk_c_clinit_7d09d6590f34d05324d108330ace3c15() {
        b = c.class.getSimpleName();
    }

    c(e eVar) {
        this.a = eVar;
    }

    static String a(@NonNull a aVar, File file, long j, long j2) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("url", aVar.d);
            jSONObject.put("saved_url", Uri.fromFile(file));
            jSONObject.put("size_in_bytes", inMobiFilesBridge.fileLength(file));
            jSONObject.put("download_started_at", j);
            jSONObject.put("download_ended_at", j2);
        } catch (JSONException e) {
            com.inmobi.commons.core.a.a.a().a(new com.inmobi.commons.core.e.a(e));
        }
        return jSONObject.toString().replace("\"", "\\\"");
    }

    static void a(long j, long j2, long j3) {
        try {
            o.a().a(0L);
            o.a().b(j2);
            o.a().c(j3 - j);
        } catch (Exception e) {
            new StringBuilder("Error in setting request-response data size. ").append(e.getMessage());
            com.inmobi.commons.core.a.a.a().a(new com.inmobi.commons.core.e.a(e));
        }
    }
}
