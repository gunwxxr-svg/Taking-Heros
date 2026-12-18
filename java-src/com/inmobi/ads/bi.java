package com.inmobi.ads;

import android.os.SystemClock;
import android.support.annotation.NonNull;
import com.inmobi.ads.cache.AssetStore;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.mintegral.msdk.base.entity.CampaignUnit;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.analytics.events.NetworkStatsEvent;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import com.tapjoy.TapjoyConstants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: PrefetchAdStore.java */
/* JADX INFO: loaded from: classes.dex */
public class bi implements d.a {
    private static final String f = null;
    final a b;
    i d;
    boolean e;
    boolean a = false;
    private long g = 0;
    private final com.inmobi.ads.cache.f h = new com.inmobi.ads.cache.f() { // from class: com.inmobi.ads.bi.1
        @Override // com.inmobi.ads.cache.f
        public final void a(com.inmobi.ads.cache.b bVar) {
            String unused = bi.f;
            new StringBuilder("onAssetsFetchFailure of batch ").append(bVar.toString());
            ArrayList arrayList = new ArrayList();
            if (bVar != null) {
                for (com.inmobi.ads.cache.a aVar : bVar.a) {
                    HashMap map = new HashMap();
                    map.put("url", aVar.d);
                    map.put(NetworkStatsEvent.b, Long.valueOf(aVar.a));
                    map.put("size", Long.valueOf(com.inmobi.commons.core.utilities.c.a(aVar.e)));
                    bi.this.b.a(CampaignUnit.JSON_KEY_ADS, "VideoAssetDownloadFailed", map);
                    for (com.inmobi.ads.a aVar2 : bi.this.c.b(aVar.d, bi.this.d == null ? null : bi.this.d.f)) {
                        if (!arrayList.contains(Long.valueOf(aVar2.c))) {
                            arrayList.add(Long.valueOf(aVar2.c));
                        }
                    }
                }
            }
            if (!arrayList.contains(Long.valueOf(bi.this.d.d))) {
                arrayList.add(Long.valueOf(bi.this.d.d));
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                bi.this.b.b(((Long) it.next()).longValue(), new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.AD_NO_LONGER_AVAILABLE));
            }
        }

        @Override // com.inmobi.ads.cache.f
        public final void b(com.inmobi.ads.cache.b bVar) {
            String unused = bi.f;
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
                        bi.this.b.a(CampaignUnit.JSON_KEY_ADS, "GotCachedVideoAsset", map);
                    } else {
                        bi.this.b.a(CampaignUnit.JSON_KEY_ADS, "VideoAssetDownloaded", map);
                    }
                    List<com.inmobi.ads.a> listA = bi.this.c.a(aVar.d, bi.this.d == null ? null : bi.this.d.f);
                    String unused2 = bi.f;
                    new StringBuilder("Found ").append(listA.size()).append(" ads mapping to this asset");
                    for (com.inmobi.ads.a aVar2 : listA) {
                        if (!arrayList.contains(Long.valueOf(aVar2.c))) {
                            arrayList.add(Long.valueOf(aVar2.c));
                        }
                    }
                }
            }
            if (!arrayList.contains(Long.valueOf(bi.this.d.d))) {
                arrayList.add(Long.valueOf(bi.this.d.d));
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                long jLongValue = ((Long) it.next()).longValue();
                String unused3 = bi.f;
                new StringBuilder("Notifying ad unit with placement ID (").append(jLongValue).append(")");
                bi.this.b.a(jLongValue);
            }
        }
    };
    final c c = c.a();

    /* JADX INFO: compiled from: PrefetchAdStore.java */
    /* JADX INFO: loaded from: classes4.dex */
    public interface a {
        void a(long j);

        void a(String str, String str2, Map<String, Object> map);

        void b(long j, InMobiAdRequestStatus inMobiAdRequestStatus);
    }

    static {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/ads/bi;-><clinit>()V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/ads/bi;-><clinit>()V");
            safedk_bi_clinit_b18029f861e166ff80042e7f529c792f();
            startTimeStats.stopMeasure("Lcom/inmobi/ads/bi;-><clinit>()V");
        }
    }

    static void safedk_bi_clinit_b18029f861e166ff80042e7f529c792f() {
        f = bi.class.getSimpleName();
    }

    public bi(a aVar) {
        this.b = aVar;
    }

    final boolean a(int i) {
        return SystemClock.elapsedRealtime() - this.g < ((long) (i * 1000));
    }

    @Override // com.inmobi.ads.d.a
    public final void a(f fVar) {
        List<com.inmobi.ads.a> listC = c(fVar);
        if (listC == null) {
            new StringBuilder("Could not parse ad response:").append(fVar.a.b());
            if (!this.a) {
                this.b.b(this.d.d, new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR));
                return;
            }
            return;
        }
        if (listC.size() == 0) {
            new StringBuilder("Ad response received but no ad available:").append(fVar.a.b());
            HashMap map = new HashMap();
            map.put(NetworkStatsEvent.b, Long.valueOf(SystemClock.elapsedRealtime() - this.g));
            map.put("isPreloaded", "1");
            map.put("im-accid", com.inmobi.commons.a.a.e());
            this.b.a(CampaignUnit.JSON_KEY_ADS, "ServerNoFill", map);
            if (!this.a) {
                this.b.b(this.d.d, new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.NO_FILL));
                return;
            }
            return;
        }
        HashMap map2 = new HashMap();
        map2.put("numberOfAdsReturned", Integer.valueOf(listC.size()));
        map2.put(NetworkStatsEvent.b, Long.valueOf(SystemClock.elapsedRealtime() - this.g));
        map2.put("isPreloaded", "1");
        map2.put("im-accid", com.inmobi.commons.a.a.e());
        this.b.a(CampaignUnit.JSON_KEY_ADS, "ServerFill", map2);
        if ("HTML".equalsIgnoreCase(listC.get(0).d()) && TapjoyConstants.TJC_PLUGIN_NATIVE.equals(this.d.h)) {
            if (!this.a) {
                this.b.b(this.d.d, new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR));
            }
        } else {
            this.c.a(listC, this.d.d, this.d.j.a, this.d.h, this.d.m, g.a(this.d.g));
            a(listC);
            if (!this.a && !this.e) {
                this.b.a(this.d.d);
            }
        }
    }

    @Override // com.inmobi.ads.d.a
    public final void b(f fVar) {
        if (!this.a) {
            HashMap map = new HashMap();
            map.put(IronSourceConstants.ERROR_CODE_KEY, String.valueOf(fVar.a.b.a.getValue()));
            map.put("reason", fVar.a.b.b);
            map.put(NetworkStatsEvent.b, Long.valueOf(SystemClock.elapsedRealtime() - this.g));
            map.put("isPreloaded", "1");
            map.put("im-accid", com.inmobi.commons.a.a.e());
            this.b.a(CampaignUnit.JSON_KEY_ADS, "ServerError", map);
            this.b.b(this.d.d, fVar.b);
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
                    com.inmobi.ads.a aVarA = com.inmobi.ads.a.C0091a.a(jSONArray.getJSONObject(i), fVar.c.a, fVar.c.e, fVar.c.c, strTrim + "_" + i, fVar.c.i, this.d.m);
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
            map.put(NetworkStatsEvent.b, Long.valueOf(SystemClock.elapsedRealtime() - this.g));
            map.put("isPreloaded", "1");
            map.put("im-accid", com.inmobi.commons.a.a.e());
            this.b.a(CampaignUnit.JSON_KEY_ADS, "ServerError", map);
            arrayList = null;
        }
        return arrayList;
    }

    final void a(List<com.inmobi.ads.a> list) {
        if (list != null && list.size() > 0) {
            com.inmobi.ads.a aVar = list.get(0);
            if (aVar != null && aVar.d().equalsIgnoreCase("inmobiJson")) {
                Set<String> setC = aVar.c();
                if (setC.size() == 0) {
                    this.b.a(this.d.d);
                    return;
                }
                AssetStore.a().a(new com.inmobi.ads.cache.b(UUID.randomUUID().toString(), aVar.f, setC, this.e ? this.h : null));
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

    @NonNull
    final String a(i iVar) {
        if (iVar != null) {
            Map<String, String> map = iVar.k;
            if (map == null) {
                map = new HashMap<>();
            }
            if (!map.containsKey("preload-request")) {
                map.put("preload-request", "1");
                iVar.k = map;
            }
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
        this.g = SystemClock.elapsedRealtime();
        new d(eVar, this).a();
        HashMap map2 = new HashMap();
        map2.put("isPreloaded", "1");
        map2.put("clientRequestId", eVar.i);
        map2.put("im-accid", com.inmobi.commons.a.a.e());
        this.b.a(CampaignUnit.JSON_KEY_ADS, "ServerCallInitiated", map2);
        return eVar.i;
    }
}
