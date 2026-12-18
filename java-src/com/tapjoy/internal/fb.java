package com.tapjoy.internal;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.io.IOException;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Hashtable;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes2.dex */
public final class fb extends fl {
    static final Map a = null;
    private final fl.a c = a("BuildConfig");
    private final fl.a d = a("ServerFinal");
    private final fl.a e = a("AppRuntime");
    private final fl.a f;
    private final fl.a g;

    static {
        Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/internal/fb;-><clinit>()V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.m)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.m, "Lcom/tapjoy/internal/fb;-><clinit>()V");
            safedk_fb_clinit_6b8d448699af56dea8850e73b1081393();
            startTimeStats.stopMeasure("Lcom/tapjoy/internal/fb;-><clinit>()V");
        }
    }

    static void safedk_fb_clinit_6b8d448699af56dea8850e73b1081393() {
        a = Collections.unmodifiableMap(new HashMap());
    }

    fb() {
        this.e.b = new ConcurrentHashMap();
        this.f = a("ConnectFlags");
        this.g = a("ServerDefault");
        fl.a aVarA = a("SDKDefault");
        if (!"".isEmpty()) {
            try {
                this.c.b = bs.b("").d();
            } catch (IOException e) {
                throw new Error("BuildConfig.TJC_CONFIGURATION malformed", e);
            }
        }
        HashMap map = new HashMap();
        map.put("placement_request_content_retry_timeout", -1);
        map.put("placement_request_content_retry_backoff", Arrays.asList(0L, 500L, 10000L, Double.valueOf(2.0d)));
        aVarA.b = map;
    }

    public final void a(Map map) {
        Map map2;
        Map map3;
        if (map != null) {
            Map map4 = (Map) map.get("final");
            map2 = (Map) map.get("default");
            map3 = map4;
        } else {
            map2 = null;
            map3 = null;
        }
        this.d.b = map3;
        this.g.b = map2;
        setChanged();
    }

    public final void a(Hashtable hashtable) {
        HashMap map = new HashMap();
        for (Map.Entry entry : hashtable.entrySet()) {
            String str = (String) a.get(entry.getKey());
            if (str == null) {
                str = (String) entry.getKey();
            }
            this.e.b.remove(str);
            map.put(str, entry.getValue());
        }
        this.f.b = map;
        setChanged();
    }
}
