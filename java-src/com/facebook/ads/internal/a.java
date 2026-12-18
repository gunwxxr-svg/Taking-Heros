package com.facebook.ads.internal;

import android.content.Context;
import android.os.Handler;
import com.facebook.ads.AdSettings;
import com.facebook.ads.AdSize;
import com.facebook.ads.NativeAd;
import com.facebook.ads.internal.adapters.AdAdapter;
import com.facebook.ads.internal.adapters.d;
import com.facebook.ads.internal.adapters.i;
import com.facebook.ads.internal.adapters.q;
import com.facebook.ads.internal.protocol.AdErrorType;
import com.facebook.ads.internal.protocol.AdPlacementType;
import com.facebook.ads.internal.protocol.e;
import com.facebook.ads.internal.protocol.g;
import com.facebook.ads.internal.u.c;
import com.facebook.ads.internal.u.f;
import com.facebook.ads.internal.w.b.m;
import com.facebook.ads.internal.w.b.y;
import com.google.android.exoplayer2.DefaultRenderersFactory;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import com.tapjoy.TapjoyConstants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class a implements c.b {
    private final Context a;
    private final String b;
    private final c c;
    private final d d;
    private final e e;
    private final AdSize f;
    private final int g;
    private boolean h;
    private final Handler i;
    private final Runnable j;
    private final com.facebook.ads.internal.s.c k;
    private InterfaceC0041a l;
    private com.facebook.ads.internal.m.c m;
    private String n;

    /* JADX INFO: renamed from: com.facebook.ads.internal.a$a, reason: collision with other inner class name */
    public interface InterfaceC0041a {
        void a(com.facebook.ads.internal.protocol.a aVar);

        void a(List<i> list);
    }

    private static final class b extends y<a> {
        public b(a aVar) {
            super(aVar);
        }

        @Override // java.lang.Runnable
        public void run() {
            a aVarA = a();
            if (aVarA == null) {
                return;
            }
            if (com.facebook.ads.internal.w.i.a.a(aVarA.a)) {
                aVarA.a();
            } else {
                aVarA.i.postDelayed(aVarA.j, DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS);
            }
        }
    }

    static {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/a;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/a;-><clinit>()V");
            safedk_a_clinit_41ca72a70a2756fcb81326729683edbc();
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/a;-><clinit>()V");
        }
    }

    public a(Context context, String str, e eVar, AdSize adSize, int i) {
        this.a = context;
        this.b = str;
        this.e = eVar;
        this.f = adSize;
        this.g = i;
        this.c = new c(this.a);
        this.c.a(this);
        this.d = new d();
        this.h = true;
        this.i = new Handler();
        this.j = new b(this);
        this.k = com.facebook.ads.internal.s.d.a(this.a);
        com.facebook.ads.internal.n.a.b(this.a);
    }

    private List<i> d() {
        com.facebook.ads.internal.m.c cVar = this.m;
        com.facebook.ads.internal.m.a aVarE = cVar.e();
        final ArrayList arrayList = new ArrayList(cVar.d());
        for (com.facebook.ads.internal.m.a aVarE2 = aVarE; aVarE2 != null; aVarE2 = cVar.e()) {
            AdAdapter adAdapterA = this.d.a(AdPlacementType.NATIVE);
            if (adAdapterA != null && adAdapterA.getPlacementType() == AdPlacementType.NATIVE) {
                HashMap map = new HashMap();
                map.put("data", aVarE2.c());
                map.put("definition", cVar.a());
                final i iVar = (i) adAdapterA;
                iVar.a(this.a, new q() { // from class: com.facebook.ads.internal.a.1
                    @Override // com.facebook.ads.internal.adapters.q
                    public void a(i iVar2) {
                        arrayList.add(iVar);
                    }

                    @Override // com.facebook.ads.internal.adapters.q
                    public void a(i iVar2, com.facebook.ads.internal.protocol.a aVar) {
                    }

                    @Override // com.facebook.ads.internal.adapters.q
                    public void b(i iVar2) {
                    }

                    @Override // com.facebook.ads.internal.adapters.q
                    public void c(i iVar2) {
                    }
                }, this.k, map, NativeAd.getViewTraversalPredicate());
            }
        }
        return arrayList;
    }

    static void safedk_a_clinit_41ca72a70a2756fcb81326729683edbc() {
        com.facebook.ads.internal.w.b.c.a();
    }

    public void a() {
        try {
            this.c.a(new com.facebook.ads.internal.u.b(this.a, new com.facebook.ads.internal.n.d(this.a, false), this.b, this.f != null ? new m(this.f.getHeight(), this.f.getWidth()) : null, this.e, null, this.g, AdSettings.isTestMode(this.a), AdSettings.isChildDirected(), new g(this.a, null, null, null), com.facebook.ads.internal.w.b.q.a(com.facebook.ads.internal.r.a.G(this.a)), this.n));
        } catch (com.facebook.ads.internal.protocol.b e) {
            a(com.facebook.ads.internal.protocol.a.a(e));
        }
    }

    public void a(InterfaceC0041a interfaceC0041a) {
        this.l = interfaceC0041a;
    }

    @Override // com.facebook.ads.internal.u.c.b
    public void a(com.facebook.ads.internal.protocol.a aVar) {
        if (this.h) {
            this.i.postDelayed(this.j, TapjoyConstants.SESSION_ID_INACTIVITY_TIME);
        }
        if (this.l != null) {
            this.l.a(aVar);
        }
    }

    @Override // com.facebook.ads.internal.u.c.b
    public void a(f fVar) {
        com.facebook.ads.internal.m.c cVarA = fVar.a();
        if (cVarA == null) {
            throw new IllegalStateException("no placement in response");
        }
        if (this.h) {
            long jC = cVarA.a().c();
            if (jC == 0) {
                jC = TapjoyConstants.SESSION_ID_INACTIVITY_TIME;
            }
            this.i.postDelayed(this.j, jC);
        }
        this.m = cVarA;
        List<i> listD = d();
        if (this.l != null) {
            if (listD.isEmpty()) {
                this.l.a(com.facebook.ads.internal.protocol.a.a(AdErrorType.NO_FILL, ""));
            } else {
                this.l.a(listD);
            }
        }
    }

    public void a(String str) {
        this.n = str;
    }

    public void b() {
    }

    public void c() {
        this.h = false;
        this.i.removeCallbacks(this.j);
    }
}
