package com.facebook.ads.internal.s;

import android.annotation.SuppressLint;
import android.content.Context;
import android.support.annotation.Nullable;
import android.support.annotation.UiThread;
import android.text.TextUtils;
import android.util.Log;
import com.facebook.ads.internal.w.b.o;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.FacebookAudienceNetworkThreadBridge;
import com.safedk.android.utils.Logger;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
@UiThread
public class d implements c {
    private static final String a = null;
    private static double b;
    private static String c;
    private static volatile boolean d;

    @SuppressLint({"StaticFieldLeak"})
    @Nullable
    private static c i;
    private final b e;
    private final com.facebook.ads.internal.j.d f;
    private final Context g;

    @Nullable
    private e h;

    static {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/s/d;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/s/d;-><clinit>()V");
            safedk_d_clinit_143d326e516c2d41413af9bb508bf313();
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/s/d;-><clinit>()V");
        }
    }

    private d(Context context) {
        this.g = context.getApplicationContext();
        this.f = new com.facebook.ads.internal.j.d(context);
        this.e = new b(context, new i(context, this.f));
        this.e.b();
        b(context);
    }

    public static synchronized c a(Context context) {
        if (i == null) {
            i = new d(context.getApplicationContext());
        }
        return i;
    }

    private void a(final a aVar) {
        if (!aVar.g()) {
            Log.e(a, "Attempting to log an invalid " + aVar.i() + " event.");
            return;
        }
        if (this.h != null) {
            this.h.a(aVar);
        }
        this.f.a(aVar.a(), aVar.h().c, aVar.i().toString(), aVar.b(), aVar.c(), aVar.d(), aVar.e(), new com.facebook.ads.internal.j.a<String>() { // from class: com.facebook.ads.internal.s.d.1
            @Override // com.facebook.ads.internal.j.a
            public void a(int i2, String str) {
                super.a(i2, str);
            }

            @Override // com.facebook.ads.internal.j.a
            public void a(String str) {
                super.a(str);
                if (com.facebook.ads.internal.r.a.z(d.this.g)) {
                    com.facebook.ads.internal.p.a.a(d.this.g, aVar.i().toString(), str);
                }
                if (aVar.f()) {
                    d.this.e.a();
                } else {
                    d.this.e.b();
                }
            }
        });
    }

    private static synchronized void b(Context context) {
        if (!d) {
            com.facebook.ads.internal.n.a.b(context);
            o.a();
            b = o.b();
            c = o.c();
            d = true;
        }
    }

    static void safedk_d_clinit_143d326e516c2d41413af9bb508bf313() {
        a = d.class.getSimpleName();
        d = false;
    }

    @Override // com.facebook.ads.internal.s.c
    public void a(String str) {
        FacebookAudienceNetworkThreadBridge.asyncTaskExecute(new com.facebook.ads.internal.w.e.e(this.g), str);
    }

    @Override // com.facebook.ads.internal.s.c
    public void a(String str, Map<String, String> map) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        a(new a.C0050a().a(str).a(b).b(c).a(map).a(f.a).a(g.e).a(true).a());
    }

    @Override // com.facebook.ads.internal.s.c
    public void a(String str, Map<String, String> map, String str2, f fVar) {
        a(new a.C0050a().a(str).a(b).b(c).a(map).a(fVar).a(g.a(str2)).a(true).a());
    }

    @Override // com.facebook.ads.internal.s.c
    public void b(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        a(new a.C0050a().a(str).a(b).b(c).a(f.b).a(g.d).a(true).a());
    }

    @Override // com.facebook.ads.internal.s.c
    public void b(String str, Map<String, String> map) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        a(new a.C0050a().a(str).a(b).b(c).a(map).a(f.a).a(g.f).a(false).a());
    }

    @Override // com.facebook.ads.internal.s.c
    public void c(String str, Map<String, String> map) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        a(new a.C0050a().a(str).a(b).b(c).a(map).a(f.a).a(g.i).a(true).a());
    }

    @Override // com.facebook.ads.internal.s.c
    public void d(String str, Map<String, String> map) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        a(new a.C0050a().a(str).a(b).b(c).a(map).a(f.b).a(g.h).a(true).a());
    }

    @Override // com.facebook.ads.internal.s.c
    public void e(String str, Map<String, String> map) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        a(new a.C0050a().a(str).a(b).b(c).a(map).a(f.a).a(g.k).a(true).a());
    }

    @Override // com.facebook.ads.internal.s.c
    public void f(String str, Map<String, String> map) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        a(new a.C0050a().a(str).a(b).b(c).a(map).a(f.b).a(g.j).a(false).a());
    }

    @Override // com.facebook.ads.internal.s.c
    public void g(String str, Map<String, String> map) {
        a(new a.C0050a().a(str).a(b).b(c).a(map).a(f.b).a(g.b).a(false).a());
    }

    @Override // com.facebook.ads.internal.s.c
    public void h(String str, Map<String, String> map) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        a(new a.C0050a().a(str).a(b).b(c).a(map).a(f.a).a(g.g).a(true).a());
    }

    @Override // com.facebook.ads.internal.s.c
    public void i(String str, Map<String, String> map) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        a(new a.C0050a().a(str).a(b).b(c).a(map).a(f.b).a(g.p).a(true).a());
    }

    @Override // com.facebook.ads.internal.s.c
    public void j(String str, Map<String, String> map) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        a(new a.C0050a().a(str).a(b).b(c).a(map).a(f.b).a(g.q).a(true).a());
    }

    @Override // com.facebook.ads.internal.s.c
    public void k(String str, Map<String, String> map) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        a(new a.C0050a().a(str).a(b).b(c).a(map).a(f.b).a(g.r).a(true).a());
    }

    @Override // com.facebook.ads.internal.s.c
    public void l(String str, Map<String, String> map) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        a(new a.C0050a().a(str).a(b).b(c).a(map).a(f.b).a(g.c).a(true).a());
    }

    @Override // com.facebook.ads.internal.s.c
    public void m(String str, Map<String, String> map) {
        a(new a.C0050a().a(str).a(b).b(c).a(map).a(f.a).a(g.l).a(true).a());
    }

    @Override // com.facebook.ads.internal.s.c
    public void n(String str, Map<String, String> map) {
        a(new a.C0050a().a(str).a(b).b(c).a(map).a(f.b).a(g.m).a(false).a());
    }

    @Override // com.facebook.ads.internal.s.c
    public void o(String str, Map<String, String> map) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        a(new a.C0050a().a(str).a(b).b(c).a(map).a(f.b).a(g.n).a(true).a());
    }

    @Override // com.facebook.ads.internal.s.c
    public void p(String str, Map<String, String> map) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        a(new a.C0050a().a(str).a(b).b(c).a(map).a(f.b).a(g.o).a(true).a());
    }

    @Override // com.facebook.ads.internal.s.c
    public void q(String str, Map<String, String> map) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        a(new a.C0050a().a(str).a(b).b(c).a(map).a(f.a).a(g.s).a(true).a());
    }

    @Override // com.facebook.ads.internal.s.c
    public void r(String str, Map<String, String> map) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        a(new a.C0050a().a(str).a(b).b(c).a(map).a(f.a).a(g.u).a(true).a());
    }
}
