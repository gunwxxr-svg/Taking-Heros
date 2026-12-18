package com.inmobi.ads;

import android.os.SystemClock;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import com.inmobi.ads.cache.AssetStore;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.mintegral.msdk.base.entity.CampaignUnit;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.analytics.events.NetworkStatsEvent;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.inMobiThreadBridge;
import com.safedk.android.utils.Logger;
import com.tapjoy.TapjoyConstants;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import mf.org.apache.xerces.impl.xs.SchemaSymbols;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: AdStore.java */
/* JADX INFO: loaded from: classes2.dex */
class h implements d.a {
    private static final String f = null;

    @NonNull
    final a a;

    @Nullable
    i c;
    boolean d = false;
    long e = 0;
    private final com.inmobi.ads.cache.f g = new com.inmobi.ads.cache.f() { // from class: com.inmobi.ads.h.1
        @Override // com.inmobi.ads.cache.f
        public final void a(com.inmobi.ads.cache.b bVar) {
            String unused = h.f;
            new StringBuilder("onAssetsFetchFailure of batch ").append(bVar.toString());
            ArrayList arrayList = new ArrayList();
            if (bVar != null) {
                for (com.inmobi.ads.cache.a aVar : bVar.a) {
                    HashMap map = new HashMap();
                    map.put("url", aVar.d);
                    map.put(NetworkStatsEvent.b, Long.valueOf(aVar.a));
                    map.put("size", Long.valueOf(com.inmobi.commons.core.utilities.c.a(aVar.e)));
                    h.this.a.a(CampaignUnit.JSON_KEY_ADS, "VideoAssetDownloadFailed", map);
                    for (com.inmobi.ads.a aVar2 : h.this.b.b(aVar.d, h.this.c == null ? null : h.this.c.f)) {
                        if (!arrayList.contains(Long.valueOf(aVar2.c))) {
                            arrayList.add(Long.valueOf(aVar2.c));
                        }
                    }
                }
            }
            if (!arrayList.contains(Long.valueOf(h.this.c.d))) {
                arrayList.add(Long.valueOf(h.this.c.d));
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                h.this.a.a(((Long) it.next()).longValue(), false);
            }
        }

        @Override // com.inmobi.ads.cache.f
        public final void b(com.inmobi.ads.cache.b bVar) {
            String unused = h.f;
            new StringBuilder("onAssetsFetchSuccess of batch ").append(bVar.toString());
            ArrayList arrayList = new ArrayList();
            if (bVar != null) {
                for (com.inmobi.ads.cache.a aVar : bVar.a) {
                    HashMap map = new HashMap();
                    map.put("url", aVar.d);
                    map.put(NetworkStatsEvent.b, Long.valueOf(aVar.a));
                    map.put("size", Long.valueOf(com.inmobi.commons.core.utilities.c.a(aVar.e)));
                    map.put("clientRequestId", bVar.f);
                    if (aVar.j) {
                        h.this.a.a(CampaignUnit.JSON_KEY_ADS, "GotCachedVideoAsset", map);
                    } else {
                        h.this.a.a(CampaignUnit.JSON_KEY_ADS, "VideoAssetDownloaded", map);
                    }
                    List<com.inmobi.ads.a> listA = h.this.b.a(aVar.d, h.this.c == null ? null : h.this.c.f);
                    String unused2 = h.f;
                    new StringBuilder("Found ").append(listA.size()).append(" ads mapping to this asset");
                    for (com.inmobi.ads.a aVar2 : listA) {
                        if (!arrayList.contains(Long.valueOf(aVar2.c))) {
                            arrayList.add(Long.valueOf(aVar2.c));
                        }
                    }
                }
            }
            if (!arrayList.contains(Long.valueOf(h.this.c.d))) {
                arrayList.add(Long.valueOf(h.this.c.d));
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                long jLongValue = ((Long) it.next()).longValue();
                String unused3 = h.f;
                new StringBuilder("Notifying ad unit with placement ID (").append(jLongValue).append(")");
                h.this.a.a(jLongValue, true);
            }
        }
    };

    @NonNull
    final c b = c.a();

    /* JADX INFO: compiled from: AdStore.java */
    /* JADX INFO: loaded from: classes.dex */
    public interface a {
        void a(long j, InMobiAdRequestStatus inMobiAdRequestStatus);

        void a(long j, com.inmobi.ads.a aVar);

        void a(long j, boolean z);

        void a(String str, String str2, Map<String, Object> map);

        void b(long j, com.inmobi.ads.a aVar);
    }

    static {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/ads/h;-><clinit>()V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/ads/h;-><clinit>()V");
            safedk_h_clinit_24d851875c2304cc8747ecf3ca988816();
            startTimeStats.stopMeasure("Lcom/inmobi/ads/h;-><clinit>()V");
        }
    }

    static void safedk_h_clinit_24d851875c2304cc8747ecf3ca988816() {
        f = h.class.getSimpleName();
    }

    public h(a aVar) {
        this.a = aVar;
    }

    final String a() {
        com.inmobi.ads.a aVarA = a(this.c.d, this.c.f, this.c.j.c, this.c.m, g.a(this.c.g));
        if (aVarA == null) {
            if (this.c.a().equals("1")) {
                return a(this.c, true);
            }
            return a(this.c, false);
        }
        String str = aVarA.f;
        this.a.a(this.c.d, aVarA);
        if ("INMOBIJSON".equalsIgnoreCase(aVarA.d())) {
            a(new ArrayList(Arrays.asList(aVarA)));
            return str;
        }
        return str;
    }

    @Nullable
    final com.inmobi.ads.a a(long j, String str, int i, InMobiAdRequest.MonetizationContext monetizationContext, String str2) {
        com.inmobi.ads.a aVarB;
        b();
        if (c.a(j, str, monetizationContext, str2) == 0 || (aVarB = this.b.b(j, str, monetizationContext, str2)) == null) {
            return null;
        }
        this.d = true;
        int iA = c.a(j, str, monetizationContext, str2);
        HashMap map = new HashMap();
        map.put("clientRequestId", aVarB.f);
        map.put("im-accid", com.inmobi.commons.a.a.e());
        map.put("isPreloaded", this.c.a());
        this.a.a(CampaignUnit.JSON_KEY_ADS, "AdCacheHit", map);
        if (iA < i && this.c != null) {
            new StringBuilder("Cached ad count below threshold, firing ad request for Placement : ").append(this.c.d);
            if (TapjoyConstants.TJC_PLUGIN_NATIVE.equals(this.c.h)) {
                e();
            } else {
                a(this.c, true);
            }
        }
        return aVarB;
    }

    final void b() {
        int iA;
        if (this.c != null && (iA = c.a(this.c.h, this.c.j.d)) > 0) {
            HashMap map = new HashMap();
            map.put("count", Integer.valueOf(iA));
            map.put("im-accid", com.inmobi.commons.a.a.e());
            this.a.a(CampaignUnit.JSON_KEY_ADS, "AdCacheAdExpired", map);
        }
    }

    private void d() {
        if (this.c != null) {
            b();
            if (c.a(this.c.d, this.c.f, this.c.m, g.a(this.c.g)) < this.c.j.c) {
                new StringBuilder("Cached ad count below threshold, firing ad request for Placement : ").append(this.c.d);
                if (SchemaSymbols.ATTVAL_INT.equals(this.c.h)) {
                    this.d = true;
                    a(this.c, true);
                } else {
                    e();
                }
            }
        }
    }

    private void e() {
        g gVarA;
        if (this.c != null && (gVarA = g.a(this.c.h)) != null) {
            bf bfVarA = bf.a(this.c.d, this.c.g, this.c.h, this.c.e);
            bfVarA.f = this.c.m;
            gVarA.b(bfVarA);
        }
    }

    final void a(final com.inmobi.ads.a aVar) {
        inMobiThreadBridge.threadStart(new Thread() { // from class: com.inmobi.ads.h.2
            @Override // java.lang.Thread, java.lang.Runnable
            public final void run() {
                c unused = h.this.b;
                c.a(aVar);
            }
        });
    }

    final void a(@NonNull final String str) {
        inMobiThreadBridge.threadStart(new Thread() { // from class: com.inmobi.ads.h.3
            @Override // java.lang.Thread, java.lang.Runnable
            public final void run() {
                c unused = h.this.b;
                c.a(str);
            }
        });
    }

    @Override // com.inmobi.ads.d.a
    public final void a(f fVar) {
        List<com.inmobi.ads.a> listC = c(fVar);
        if (listC == null) {
            new StringBuilder("Could not parse ad response:").append(fVar.a.b());
            if (!this.d) {
                this.a.a(this.c.d, new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR));
            }
            return;
        }
        if (listC.size() == 0) {
            new StringBuilder("Ad response received but no ad available:").append(fVar.a.b());
            HashMap map = new HashMap();
            map.put(NetworkStatsEvent.b, Long.valueOf(SystemClock.elapsedRealtime() - this.e));
            map.put("isPreloaded", this.c.a());
            map.put("im-accid", com.inmobi.commons.a.a.e());
            this.a.a(CampaignUnit.JSON_KEY_ADS, "ServerNoFill", map);
            if (!this.d) {
                this.a.a(this.c.d, new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.NO_FILL));
                return;
            }
            return;
        }
        HashMap map2 = new HashMap();
        map2.put("numberOfAdsReturned", Integer.valueOf(listC.size()));
        map2.put(NetworkStatsEvent.b, Long.valueOf(SystemClock.elapsedRealtime() - this.e));
        map2.put("isPreloaded", this.c.a());
        map2.put("im-accid", com.inmobi.commons.a.a.e());
        this.a.a(CampaignUnit.JSON_KEY_ADS, "ServerFill", map2);
        String strD = listC.get(0).d();
        String strA = g.a(this.c.g);
        com.inmobi.ads.a aVar = listC.get(0);
        if (strD != null) {
            switch (strD.toUpperCase(Locale.ENGLISH)) {
                case "HTML":
                    if (TapjoyConstants.TJC_PLUGIN_NATIVE.equals(this.c.h)) {
                        if (!this.d) {
                            this.a.a(this.c.d, new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR));
                        }
                        break;
                    } else {
                        this.b.a(listC.subList(this.d ? 0 : 1, listC.size()), this.c.d, this.c.j.a, this.c.h, this.c.m, strA);
                        if (!this.d) {
                            this.a.a(this.c.d, aVar);
                            d();
                        }
                        break;
                    }
                    break;
                case "INMOBIJSON":
                    if (SchemaSymbols.ATTVAL_INT.equals(this.c.h)) {
                        this.b.a(listC.subList(0, listC.size()), this.c.d, this.c.j.a, this.c.h, this.c.m, strA);
                        if (!this.d) {
                            this.a.b(this.c.d, aVar);
                        }
                    } else if (TapjoyConstants.TJC_PLUGIN_NATIVE.equals(this.c.h)) {
                        this.b.a(listC, this.c.d, this.c.j.a, this.c.h, this.c.m, strA);
                        if (!this.d) {
                            com.inmobi.ads.a aVarB = this.b.b(this.c.d, this.c.f, this.c.m, strA);
                            if (aVarB != null) {
                                if (!aVar.c().equals(aVarB.c())) {
                                    listC.add(0, aVarB);
                                }
                                aVar = aVarB;
                            }
                            this.a.a(this.c.d, aVar);
                            d();
                        }
                    }
                    a(listC);
                    break;
            }
        }
    }

    final void a(List<com.inmobi.ads.a> list) {
        if (list != null && list.size() > 0) {
            com.inmobi.ads.a aVar = list.get(0);
            if (aVar != null && aVar.d().equalsIgnoreCase("inmobiJson")) {
                Set<String> setC = aVar.c();
                if (setC.size() == 0) {
                    this.a.a(this.c.d, true);
                    return;
                }
                AssetStore.a().a(new com.inmobi.ads.cache.b(UUID.randomUUID().toString(), aVar.f, setC, this.g));
            }
            for (com.inmobi.ads.a aVar2 : list.subList(1, list.size())) {
                if (aVar2 != null && aVar2.d().equalsIgnoreCase("inmobiJson")) {
                    Set<String> setC2 = aVar2.c();
                    if (setC2.size() != 0) {
                        AssetStore.a().a(new com.inmobi.ads.cache.b(UUID.randomUUID().toString(), aVar2.f, setC2, (com.inmobi.ads.cache.f) null));
                    }
                }
            }
        }
    }

    private List<com.inmobi.ads.a> c(f fVar) {
        ArrayList arrayList = new ArrayList();
        try {
            JSONObject jSONObject = new JSONObject(fVar.a.b());
            String strTrim = jSONObject.getString(com.safedk.android.analytics.brandsafety.creatives.b.c.b).trim();
            JSONArray jSONArray = jSONObject.getJSONArray(CampaignUnit.JSON_KEY_ADS);
            if (jSONArray != null) {
                int iMin = Math.min(fVar.c.d, jSONArray.length());
                for (int i = 0; i < iMin; i++) {
                    com.inmobi.ads.a aVarA = com.inmobi.ads.a.C0091a.a(jSONArray.getJSONObject(i), fVar.c.a, fVar.c.e, fVar.c.c, strTrim + "_" + i, fVar.c.i, this.c.m);
                    if (aVarA != null) {
                        arrayList.add(aVarA);
                    }
                }
                if (iMin > 0 && arrayList.isEmpty()) {
                    return null;
                }
            }
        } catch (JSONException e) {
            HashMap map = new HashMap();
            map.put(IronSourceConstants.ERROR_CODE_KEY, "ParsingError");
            map.put("reason", e.getLocalizedMessage());
            map.put(NetworkStatsEvent.b, Long.valueOf(SystemClock.elapsedRealtime() - this.e));
            map.put("im-accid", com.inmobi.commons.a.a.e());
            this.a.a(CampaignUnit.JSON_KEY_ADS, "ServerError", map);
            arrayList = null;
        }
        return arrayList;
    }

    @Override // com.inmobi.ads.d.a
    public final void b(f fVar) {
        if (!this.d) {
            HashMap map = new HashMap();
            map.put(IronSourceConstants.ERROR_CODE_KEY, String.valueOf(fVar.a.b.a.getValue()));
            map.put("reason", fVar.a.b.b);
            map.put(NetworkStatsEvent.b, Long.valueOf(SystemClock.elapsedRealtime() - this.e));
            map.put("im-accid", com.inmobi.commons.a.a.e());
            this.a.a(CampaignUnit.JSON_KEY_ADS, "ServerError", map);
            this.a.a(this.c.d, fVar.b);
        }
    }

    @NonNull
    final String a(i iVar, boolean z) {
        if (iVar != null) {
            Map<String, String> map = iVar.k;
            if (map == null) {
                map = new HashMap<>();
            }
            map.put("preload-request", String.valueOf(z ? 1 : 0));
            iVar.k = map;
        }
        String str = iVar.a;
        long j = iVar.d;
        com.inmobi.commons.core.utilities.uid.d dVar = iVar.l;
        com.inmobi.ads.cache.d.a();
        e eVar = new e(str, j, dVar, com.inmobi.ads.cache.d.c());
        eVar.f = iVar.e;
        eVar.g = iVar.g;
        eVar.e = iVar.h;
        eVar.b = iVar.i;
        eVar.d = iVar.j.b;
        eVar.h = iVar.k;
        eVar.b = iVar.i;
        eVar.c = iVar.f;
        eVar.p = iVar.c * 1000;
        eVar.q = iVar.c * 1000;
        eVar.j = iVar.m;
        eVar.x = iVar.n;
        this.e = SystemClock.elapsedRealtime();
        new d(eVar, this).a();
        HashMap map2 = new HashMap();
        map2.put("isPreloaded", iVar.a());
        map2.put("clientRequestId", eVar.i);
        map2.put("im-accid", com.inmobi.commons.a.a.e());
        this.a.a(CampaignUnit.JSON_KEY_ADS, "ServerCallInitiated", map2);
        return eVar.i;
    }
}
