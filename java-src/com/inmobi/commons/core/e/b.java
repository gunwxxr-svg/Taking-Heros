package com.inmobi.commons.core.e;

import android.support.annotation.Nullable;
import com.mintegral.msdk.base.entity.CampaignEx;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.inMobiThreadBridge;
import com.safedk.android.utils.Logger;
import com.soomla.traceback.integrations.unityads.TracebackUnityAds;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: TelemetryComponent.java */
/* JADX INFO: loaded from: classes2.dex */
public class b implements com.inmobi.commons.core.b.e, com.inmobi.commons.core.configs.b.c {
    public static AtomicBoolean b;
    private static final String c = null;
    private static final Object d = null;
    private static volatile b e;
    private static Map<String, c> f;
    public ExecutorService a;
    private d g;
    private e h;
    private String i;
    private com.inmobi.commons.core.b.d j;

    static {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/commons/core/e/b;-><clinit>()V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/commons/core/e/b;-><clinit>()V");
            safedk_b_clinit_c9826b9a620719cc3a77dfc308203b7a();
            startTimeStats.stopMeasure("Lcom/inmobi/commons/core/e/b;-><clinit>()V");
        }
    }

    static /* synthetic */ com.inmobi.commons.core.b.d c(b bVar) {
        bVar.j = null;
        return null;
    }

    static void safedk_b_clinit_c9826b9a620719cc3a77dfc308203b7a() {
        c = b.class.getSimpleName();
        d = new Object();
        b = new AtomicBoolean(false);
    }

    public static b a() {
        b bVar = e;
        if (bVar == null) {
            synchronized (d) {
                bVar = e;
                if (bVar == null) {
                    bVar = new b();
                    e = bVar;
                }
            }
        }
        return bVar;
    }

    public final void b() {
        b.set(false);
        com.inmobi.commons.core.configs.b.a().a(this.g, this);
        a("telemetry", this.g.a);
        this.i = this.g.b;
        inMobiThreadBridge.executorExecute(this.a, new Runnable() { // from class: com.inmobi.commons.core.e.b.1
            @Override // java.lang.Runnable
            public final void run() {
                b.a(b.this);
            }
        });
    }

    private b() {
        f = new HashMap();
        this.g = new d();
        a("telemetry", this.g.a);
        this.i = this.g.b;
        this.h = new e();
        this.a = Executors.newSingleThreadExecutor();
    }

    public final void a(String str, JSONObject jSONObject) {
        a(str, new c(str, jSONObject, this.g.a));
    }

    private void a(String str, c cVar) {
        if (str != null && !str.trim().equals("")) {
            if (cVar != null) {
                f.put(str, cVar);
            } else {
                f.put(str, new c(str, null, this.g.a));
            }
        }
    }

    @Nullable
    private static c c(f fVar) {
        a();
        String str = fVar.d;
        if (str == null || str.trim().equals("")) {
            return null;
        }
        return f.get(str);
    }

    public static void a(String str, String str2, Map<String, Object> map) {
        try {
            f fVar = new f(str, str2);
            if (map != null && !map.isEmpty()) {
                try {
                    JSONObject jSONObject = new JSONObject();
                    for (Map.Entry<String, Object> entry : map.entrySet()) {
                        jSONObject.put(entry.getKey().toString(), entry.getValue());
                    }
                    fVar.f = jSONObject.toString();
                } catch (JSONException e2) {
                    new StringBuilder("Error forming JSON payload for ").append(str2).append(" Error: ").append(e2);
                }
            }
            a().a(fVar);
        } catch (Exception e3) {
            new StringBuilder("Error in submitting telemetry event : (").append(e3.getMessage()).append(")");
        }
    }

    public final void a(final f fVar) {
        c cVarC = c(fVar);
        if (cVarC == null || !cVarC.b || !this.g.a.b) {
            new StringBuilder("Telemetry service is not enabled or registered for component: ").append(fVar.d).append("|| type = ").append(fVar.c).append(" Config :").append(cVarC);
        } else {
            inMobiThreadBridge.executorExecute(this.a, new Runnable() { // from class: com.inmobi.commons.core.e.b.3
                @Override // java.lang.Runnable
                public final void run() {
                    b.this.b(fVar);
                    b.d(b.this);
                }
            });
        }
    }

    public final void b(f fVar) {
        c cVarC = c(fVar);
        if (cVarC == null || !cVarC.b || !this.g.a.b) {
            new StringBuilder("Telemetry service is not enabled or registered for component: ").append(fVar.d).append("|| type = ").append(fVar.c).append(" Config :").append(cVarC);
            return;
        }
        this.h.b(this.g.f, "default");
        if ((this.h.a("default") + 1) - this.g.e >= 0) {
            e.a();
        }
        e.a(fVar);
    }

    @Override // com.inmobi.commons.core.b.e
    public final com.inmobi.commons.core.b.c a(String str) {
        List<f> listA;
        switch (com.inmobi.commons.core.utilities.b.b.a()) {
            case 1:
                listA = e.a(this.g.i.b);
                break;
            default:
                listA = e.a(this.g.h.b);
                break;
        }
        if (!listA.isEmpty()) {
            ArrayList arrayList = new ArrayList();
            Iterator<f> it = listA.iterator();
            while (it.hasNext()) {
                arrayList.add(Integer.valueOf(it.next().a));
            }
            String strA = a(listA);
            if (strA != null) {
                return new com.inmobi.commons.core.b.c(arrayList, strA, true);
            }
        }
        return null;
    }

    @Nullable
    private static String a(List<f> list) {
        try {
            HashMap map = new HashMap();
            map.putAll(com.inmobi.commons.core.utilities.b.b.a(false));
            map.put("im-accid", com.inmobi.commons.a.a.e());
            map.put("version", TracebackUnityAds.SDK_MIN_SUPPORTED_VERSION);
            map.put("component", "telemetry");
            map.put("mk-version", com.inmobi.commons.a.b.a());
            map.putAll(com.inmobi.commons.core.utilities.b.a.a().b);
            JSONObject jSONObject = new JSONObject(map);
            JSONArray jSONArray = new JSONArray();
            for (f fVar : list) {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("eventId", fVar.b);
                jSONObject2.put("eventType", fVar.c);
                if (!fVar.a().trim().isEmpty()) {
                    jSONObject2.put("payload", fVar.a());
                }
                jSONObject2.put("componentType", fVar.d);
                jSONObject2.put(CampaignEx.JSON_KEY_ST_TS, fVar.e);
                jSONArray.put(jSONObject2);
            }
            jSONObject.put("telemetry", jSONArray);
            return jSONObject.toString();
        } catch (JSONException e2) {
            return null;
        }
    }

    @Override // com.inmobi.commons.core.configs.b.c
    public final void a(com.inmobi.commons.core.configs.a aVar) {
        this.g = (d) aVar;
        this.i = this.g.b;
    }

    static /* synthetic */ void a(b bVar) {
        inMobiThreadBridge.executorExecute(bVar.a, new Runnable() { // from class: com.inmobi.commons.core.e.b.4
            @Override // java.lang.Runnable
            public final void run() {
                if (b.this.h.a("default") > 0) {
                    b.d(b.this);
                }
            }
        });
    }

    static /* synthetic */ void d(b bVar) {
        if (b.get()) {
            return;
        }
        d dVar = bVar.g;
        com.inmobi.commons.core.b.a aVar = new com.inmobi.commons.core.b.a(dVar.d, dVar.f, dVar.c, dVar.g, dVar.i.b, dVar.h.b, dVar.i.a, dVar.h.a);
        aVar.e = bVar.i;
        aVar.b = "default";
        if (bVar.j == null) {
            bVar.j = new com.inmobi.commons.core.b.d(bVar.h, bVar, aVar);
        } else {
            bVar.j.a(aVar);
        }
        bVar.j.a("default");
    }
}
