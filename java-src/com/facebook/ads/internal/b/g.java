package com.facebook.ads.internal.b;

import android.content.Context;
import android.support.annotation.Nullable;
import android.support.v4.app.NotificationCompat;
import com.facebook.ads.NativeAdBase;
import com.facebook.ads.internal.adapters.AdAdapter;
import com.facebook.ads.internal.adapters.i;
import com.facebook.ads.internal.adapters.q;
import com.facebook.ads.internal.protocol.AdErrorType;
import com.my.target.be;
import com.safedk.android.internal.partials.FacebookAudienceNetworkThreadBridge;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class g extends c {
    public g(Context context, a aVar) {
        super(context, aVar);
    }

    static /* synthetic */ Map a(g gVar, long j) {
        HashMap map = new HashMap();
        map.put("delay", String.valueOf(System.currentTimeMillis() - j));
        return map;
    }

    static /* synthetic */ void a(g gVar, List list, Map map) {
        if (list == null || list.isEmpty()) {
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            FacebookAudienceNetworkThreadBridge.asyncTaskExecute(new com.facebook.ads.internal.w.e.e(gVar.b, map), (String) it.next());
        }
    }

    @Override // com.facebook.ads.internal.b.c
    protected void a() {
        i iVar = (i) this.f;
        if (!iVar.A()) {
            throw new IllegalStateException("ad is not ready or already displayed");
        }
        this.c.a(iVar);
    }

    @Override // com.facebook.ads.internal.b.c
    protected void a(AdAdapter adAdapter, com.facebook.ads.internal.m.c cVar, final com.facebook.ads.internal.m.a aVar, Map<String, Object> map) {
        final i iVar = (i) adAdapter;
        final long jCurrentTimeMillis = System.currentTimeMillis();
        final Runnable runnable = new Runnable() { // from class: com.facebook.ads.internal.b.g.1
            @Override // java.lang.Runnable
            public void run() {
                g.this.a(iVar);
                Map mapA = g.a(g.this, jCurrentTimeMillis);
                mapA.put("error", "-1");
                mapA.put(NotificationCompat.CATEGORY_MESSAGE, be.a.eD);
                g.a(g.this, aVar.a(com.facebook.ads.internal.m.e.a), mapA);
                g.this.i();
            }
        };
        j().postDelayed(runnable, cVar.a().j());
        iVar.a(this.b, new q() { // from class: com.facebook.ads.internal.b.g.2
            boolean a = false;
            boolean b = false;
            boolean c = false;

            @Override // com.facebook.ads.internal.adapters.q
            public void a(i iVar2) {
                if (iVar2 != g.this.e) {
                    return;
                }
                g.this.j().removeCallbacks(runnable);
                g.this.f = iVar2;
                g.this.c.a((AdAdapter) iVar2);
                if (this.a) {
                    return;
                }
                this.a = true;
                g.a(g.this, aVar.a(com.facebook.ads.internal.m.e.a), g.a(g.this, jCurrentTimeMillis));
            }

            @Override // com.facebook.ads.internal.adapters.q
            public void a(i iVar2, com.facebook.ads.internal.protocol.a aVar2) {
                if (iVar2 != g.this.e) {
                    return;
                }
                g.this.j().removeCallbacks(runnable);
                g.this.a(iVar2);
                if (!this.a) {
                    this.a = true;
                    Map mapA = g.a(g.this, jCurrentTimeMillis);
                    mapA.put("error", String.valueOf(aVar2.a().getErrorCode()));
                    mapA.put(NotificationCompat.CATEGORY_MESSAGE, String.valueOf(aVar2.b()));
                    g.a(g.this, aVar.a(com.facebook.ads.internal.m.e.a), mapA);
                }
                g.this.i();
            }

            @Override // com.facebook.ads.internal.adapters.q
            public void b(i iVar2) {
                if (this.b) {
                    return;
                }
                this.b = true;
                g.a(g.this, aVar.a(com.facebook.ads.internal.m.e.b), null);
            }

            @Override // com.facebook.ads.internal.adapters.q
            public void c(i iVar2) {
                if (!this.c) {
                    this.c = true;
                    g.a(g.this, aVar.a(com.facebook.ads.internal.m.e.c), null);
                }
                if (g.this.c != null) {
                    g.this.c.a();
                }
            }
        }, this.g, map, NativeAdBase.getViewTraversalPredicate());
    }

    @Override // com.facebook.ads.internal.b.c
    protected void a(String str) {
        com.facebook.ads.internal.protocol.a aVarA = e.a(this.b, 0, 1);
        if (aVarA != null) {
            a(aVarA);
        } else {
            super.a(str);
        }
    }

    @Override // com.facebook.ads.internal.b.c
    @Nullable
    com.facebook.ads.internal.protocol.a c() {
        if (this.h.h == null || this.h.h == com.facebook.ads.internal.t.d.a || d()) {
            return null;
        }
        return new com.facebook.ads.internal.protocol.a(AdErrorType.CLEAR_TEXT_SUPPORT_NOT_ALLOWED, "");
    }
}
