package com.inmobi.a;

import android.support.annotation.Nullable;
import com.inmobi.commons.core.b.c;
import com.inmobi.commons.core.b.d;
import com.inmobi.commons.core.b.e;
import com.inmobi.commons.core.configs.b;
import com.mintegral.msdk.base.entity.CampaignEx;
import com.my.target.ah;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.inMobiThreadBridge;
import com.safedk.android.utils.Logger;
import com.soomla.traceback.integrations.unityads.TracebackUnityAds;
import com.tapjoy.TapjoyConstants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicBoolean;
import mf.org.apache.xerces.impl.xs.SchemaSymbols;
import o7.org.nexage.sourcekit.mraid.MRAIDBrowser;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: TRCComponent.java */
/* JADX INFO: loaded from: classes2.dex */
public class a implements e, b.c {
    public static AtomicBoolean b;
    private static final String e = null;
    private static final Object f = null;
    private static volatile a g;
    private d i;
    public com.inmobi.ads.b c = new com.inmobi.ads.b();
    public String d = this.c.f;
    private com.inmobi.commons.core.f.a h = new com.inmobi.commons.core.f.a();
    public ExecutorService a = Executors.newSingleThreadExecutor();

    static {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/a/a;-><clinit>()V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/a/a;-><clinit>()V");
            safedk_a_clinit_cadd1c9c460e44ae027835c86532ec42();
            startTimeStats.stopMeasure("Lcom/inmobi/a/a;-><clinit>()V");
        }
    }

    static /* synthetic */ d c(a aVar) {
        aVar.i = null;
        return null;
    }

    static void safedk_a_clinit_cadd1c9c460e44ae027835c86532ec42() {
        e = a.class.getSimpleName();
        f = new Object();
        b = new AtomicBoolean(false);
    }

    public static a a() {
        a aVar = g;
        if (aVar == null) {
            synchronized (f) {
                aVar = g;
                if (aVar == null) {
                    aVar = new a();
                    g = aVar;
                }
            }
        }
        return aVar;
    }

    private a() {
    }

    @Override // com.inmobi.commons.core.configs.b.c
    public final void a(com.inmobi.commons.core.configs.a aVar) {
        this.c = (com.inmobi.ads.b) aVar;
        this.d = this.c.f;
    }

    private void b(final String str) {
        inMobiThreadBridge.executorExecute(this.a, new Runnable() { // from class: com.inmobi.a.a.4
            @Override // java.lang.Runnable
            public final void run() {
                com.inmobi.commons.core.f.a unused = a.this.h;
                if (com.inmobi.commons.core.f.a.c(str)) {
                    a.a(a.this, str);
                }
            }
        });
    }

    @Override // com.inmobi.commons.core.b.e
    public final c a(String str) {
        List<com.inmobi.commons.core.f.b> listA;
        com.inmobi.ads.b.a aVarB = this.c.b(str);
        switch (com.inmobi.commons.core.utilities.b.b.a()) {
            case 1:
                listA = com.inmobi.commons.core.f.a.a(aVarB.g.b, str);
                break;
            default:
                listA = com.inmobi.commons.core.f.a.a(aVarB.f.b, str);
                break;
        }
        if (!listA.isEmpty()) {
            ArrayList arrayList = new ArrayList();
            Iterator<com.inmobi.commons.core.f.b> it = listA.iterator();
            while (it.hasNext()) {
                arrayList.add(Integer.valueOf(it.next().a));
            }
            String strA = a(listA);
            if (strA != null) {
                return new c(arrayList, strA, false);
            }
        }
        return null;
    }

    @Nullable
    private static String a(List<com.inmobi.commons.core.f.b> list) {
        try {
            HashMap map = new HashMap();
            map.putAll(com.inmobi.commons.core.utilities.b.b.a(false));
            map.put("im-accid", com.inmobi.commons.a.a.e());
            map.put("version", TracebackUnityAds.SDK_MIN_SUPPORTED_VERSION);
            map.put("component", "trc");
            map.put(MRAIDBrowser.ADTYPE, list.get(0).j);
            map.put("mk-version", com.inmobi.commons.a.b.a());
            map.putAll(com.inmobi.commons.core.utilities.b.a.a().b);
            JSONObject jSONObject = new JSONObject(map);
            JSONArray jSONArray = new JSONArray();
            for (com.inmobi.commons.core.f.b bVar : list) {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("event-id", bVar.b);
                jSONObject2.put("ad-markup-type", bVar.c);
                jSONObject2.put("event-name", bVar.d);
                jSONObject2.put("im-plid", bVar.e);
                jSONObject2.put("request-id", bVar.f);
                jSONObject2.put("event-type", bVar.g);
                jSONObject2.put("d-nettype-raw", bVar.h);
                jSONObject2.put(CampaignEx.JSON_KEY_ST_TS, bVar.i);
                jSONArray.put(jSONObject2);
            }
            jSONObject.put("extra-info", jSONArray);
            return jSONObject.toString();
        } catch (JSONException e2) {
            return null;
        }
    }

    static /* synthetic */ void a(a aVar, com.inmobi.commons.core.f.b bVar) {
        com.inmobi.ads.b.a aVarB = aVar.c.b(bVar.j);
        aVar.h.b(aVarB.b, bVar.j);
        if ((aVar.h.a(bVar.j) + 1) - aVarB.c >= 0) {
            com.inmobi.commons.core.f.a.d(bVar.j);
        }
        com.inmobi.commons.core.f.a.a(bVar);
    }

    static /* synthetic */ void a(a aVar, String str) {
        if (b.get()) {
            return;
        }
        com.inmobi.ads.b.a aVarB = aVar.c.b(str);
        com.inmobi.commons.core.b.a aVar2 = new com.inmobi.commons.core.b.a(aVarB.a, aVarB.b, aVarB.d, aVarB.e, aVarB.g.b, aVarB.f.b, aVarB.g.a, aVarB.f.a);
        aVar2.e = aVar.d;
        aVar2.b = str;
        if (aVar.i == null) {
            aVar.i = new d(aVar.h, aVar, aVar2);
        } else {
            aVar.i.a(aVar2);
        }
        aVar.i.a(str);
    }

    static /* synthetic */ void a(a aVar) {
        aVar.b(ah.a.cH);
        aVar.b(SchemaSymbols.ATTVAL_INT);
        aVar.b(TapjoyConstants.TJC_PLUGIN_NATIVE);
    }
}
