package com.inmobi.ads;

import android.app.Application;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.res.Configuration;
import android.os.Handler;
import android.os.Looper;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import com.mintegral.msdk.base.entity.CampaignUnit;
import com.outfit7.talkingfriends.ad.BaseAdManager;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.inMobiThreadBridge;
import com.safedk.android.utils.Logger;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: AdPreLoader.java */
/* JADX INFO: loaded from: classes2.dex */
public abstract class g implements com.inmobi.commons.core.configs.b.c {
    static ConcurrentHashMap<bf, j> a;
    static b b;
    private static final String d = null;
    String c;

    static {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/ads/g;-><clinit>()V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/ads/g;-><clinit>()V");
            safedk_g_clinit_864d3acf539f121b9f19e79edaabc02d();
            startTimeStats.stopMeasure("Lcom/inmobi/ads/g;-><clinit>()V");
        }
    }

    abstract j a(bf bfVar);

    abstract void b(bf bfVar);

    static void safedk_g_clinit_864d3acf539f121b9f19e79edaabc02d() {
        d = g.class.getSimpleName();
        a = new ConcurrentHashMap<>(8, 0.9f, 3);
    }

    @Nullable
    public static g a(String str) {
        switch (str) {
            case "native":
                return as.d();
            case "int":
                return y.d();
            default:
                return null;
        }
    }

    g(String str) {
        this.c = str;
        b = new b();
        com.inmobi.commons.core.configs.b.a().a(b, this);
        com.inmobi.commons.core.e.b.a().a(CampaignUnit.JSON_KEY_ADS, b.p);
    }

    @Override // com.inmobi.commons.core.configs.b.c
    public final void a(com.inmobi.commons.core.configs.a aVar) {
        b = (b) aVar;
        com.inmobi.commons.core.e.b.a().a(CampaignUnit.JSON_KEY_ADS, b.p);
    }

    private void d() {
        Iterator<Map.Entry<bf, j>> it = a.entrySet().iterator();
        while (it.hasNext()) {
            try {
                Map.Entry<bf, j> next = it.next();
                final j value = next.getValue();
                if (value.h()) {
                    new StringBuilder("cleanUpExpiredCachedAdUnits. pid:").append(next.getKey().a).append(" tp:").append(next.getKey().b);
                    new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.inmobi.ads.g.2
                        @Override // java.lang.Runnable
                        public final void run() {
                            try {
                                value.r();
                            } catch (Exception e) {
                                String unused = g.d;
                                new StringBuilder("Encountered an unexpected error clearing the ad unit: ").append(e.getMessage());
                                com.inmobi.commons.core.utilities.Logger.a(com.inmobi.commons.core.utilities.Logger.InternalLogLevel.DEBUG, BaseAdManager.AD_PROVIDER_INMOBI, "SDK encountered an unexpected error clearing an old ad");
                                com.inmobi.commons.core.a.a.a().a(new com.inmobi.commons.core.e.a(e));
                            }
                        }
                    });
                    it.remove();
                }
            } catch (Exception e) {
                new StringBuilder("SDK encountered an unexpected error in expiring ad units; ").append(e.getMessage());
                com.inmobi.commons.core.a.a.a().a(new com.inmobi.commons.core.e.a(e));
                return;
            }
        }
    }

    public final void b() {
        e();
        d();
    }

    void c(final bf bfVar) {
        inMobiThreadBridge.threadStart(new Thread() { // from class: com.inmobi.ads.g.4
            @Override // java.lang.Thread, java.lang.Runnable
            public final void run() {
                ArrayList arrayList = new ArrayList();
                arrayList.add(bfVar);
                int iA = bg.a().a(arrayList, g.b.c(g.this.c).c);
                if (iA > 0) {
                    HashMap map = new HashMap();
                    map.put("count", Integer.valueOf(iA));
                    map.put("type", g.this.c);
                    map.put("plId", Long.valueOf(bfVar.a));
                    com.inmobi.commons.core.e.b.a();
                    com.inmobi.commons.core.e.b.a(CampaignUnit.JSON_KEY_ADS, "PreLoadPidOverflow", map);
                }
            }
        });
    }

    private void e() {
        if (b.c(this.c).a) {
            bg.a();
            int iA = bg.a(b.c(this.c).b, this.c);
            if (iA > 0) {
                try {
                    HashMap map = new HashMap();
                    map.put("type", this.c);
                    map.put("count", Integer.valueOf(iA));
                    com.inmobi.commons.core.e.b.a();
                    com.inmobi.commons.core.e.b.a(CampaignUnit.JSON_KEY_ADS, "PreLoadPidExpiry", map);
                } catch (Exception e) {
                    new StringBuilder("Error in submitting telemetry event : (").append(e.getMessage()).append(")");
                }
            }
        }
    }

    static String a(Map<String, String> map) {
        if (map == null || map.get("tp") == null) {
            return "";
        }
        return map.get("tp");
    }

    /* JADX INFO: compiled from: AdPreLoader.java */
    /* JADX INFO: loaded from: classes.dex */
    static class a implements j.d {
        private bf a;

        a(bf bfVar) {
            this.a = bfVar;
        }

        @Override // com.inmobi.ads.j.d
        public final void a(@NonNull j jVar) {
            String unused = g.d;
            g.a.remove(this.a);
        }

        @Override // com.inmobi.ads.j.d
        public final void a(@NonNull j jVar, @NonNull InMobiAdRequestStatus inMobiAdRequestStatus) {
            String unused = g.d;
            new StringBuilder("onAdLoadFailed called. Status:").append(inMobiAdRequestStatus.getMessage());
            g.a.remove(this.a);
            if (InMobiAdRequestStatus.StatusCode.NO_FILL.equals(inMobiAdRequestStatus.getStatusCode())) {
                jVar.d("PreLoadServerNoFill");
            }
        }
    }

    public final void a() {
        Application application = (Application) com.inmobi.commons.a.a.b();
        if (application != null) {
            application.registerComponentCallbacks(new ComponentCallbacks2() { // from class: com.inmobi.ads.g.1
                @Override // android.content.ComponentCallbacks2
                public final void onTrimMemory(int i) {
                    if (i == 15) {
                        g.a(g.this);
                    }
                }

                @Override // android.content.ComponentCallbacks
                public final void onConfigurationChanged(Configuration configuration) {
                }

                @Override // android.content.ComponentCallbacks
                public final void onLowMemory() {
                }
            });
        }
        e();
        d();
        if (!b.c(this.c).a) {
            return;
        }
        bg.a();
        ArrayList arrayList = (ArrayList) bg.a(this.c);
        int i = 0;
        while (true) {
            int i2 = i;
            if (i2 >= arrayList.size()) {
                return;
            }
            b((bf) arrayList.get(i2));
            i = i2 + 1;
        }
    }

    static /* synthetic */ void a(g gVar) {
        Context contextB = com.inmobi.commons.a.a.b();
        if (contextB == null) {
            return;
        }
        new Handler(contextB.getMainLooper()).post(new Runnable() { // from class: com.inmobi.ads.g.3
            @Override // java.lang.Runnable
            public final void run() {
                try {
                    String unused = g.d;
                    Iterator<Map.Entry<bf, j>> it = g.a.entrySet().iterator();
                    while (it.hasNext()) {
                        it.next().getValue().r();
                        it.remove();
                    }
                } catch (Exception e) {
                    String unused2 = g.d;
                    new StringBuilder("SDK encountered unexpected error in flushing ad unit cache; ").append(e.getMessage());
                    com.inmobi.commons.core.a.a.a().a(new com.inmobi.commons.core.e.a(e));
                }
            }
        });
    }
}
