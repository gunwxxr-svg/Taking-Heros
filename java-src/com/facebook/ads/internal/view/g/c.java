package com.facebook.ads.internal.view.g;

import android.content.Context;
import android.net.Uri;
import android.support.annotation.Nullable;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.text.TextUtils;
import android.util.Log;
import android.util.Pair;
import android.view.View;
import android.widget.LinearLayout;
import com.facebook.ads.AudienceNetworkActivity;
import com.facebook.ads.internal.adapters.b.h;
import com.facebook.ads.internal.adapters.b.n;
import com.facebook.ads.internal.adapters.b.o;
import com.facebook.ads.internal.adapters.b.q;
import com.facebook.ads.internal.view.component.j;
import com.facebook.ads.internal.view.i.b.aa;
import com.facebook.ads.internal.w.b.p;
import com.facebook.ads.internal.w.b.w;
import com.facebook.ads.internal.w.b.x;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.FacebookAudienceNetworkNetworkBridge;
import com.safedk.android.internal.partials.FacebookAudienceNetworkThreadBridge;
import com.safedk.android.utils.Logger;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public class c {
    private static final String a = null;
    private static final int b = 0;
    private static final int c = 0;
    private static final int d = 0;
    private com.facebook.ads.internal.view.component.a e;
    private final Context f;
    private final com.facebook.ads.internal.s.c g;
    private final q h;
    private final String i;
    private final h j;
    private final com.facebook.ads.internal.x.a k;
    private final w l;
    private Executor m = p.a;

    @Nullable
    private com.facebook.ads.internal.view.a.InterfaceC0055a n;

    @Nullable
    private com.facebook.ads.internal.view.c.a o;

    @Nullable
    private com.facebook.ads.internal.view.c.a.b p;

    /* JADX INFO: renamed from: com.facebook.ads.internal.view.g.c$3, reason: invalid class name */
    /* JADX INFO: loaded from: classes4.dex */
    static /* synthetic */ class AnonymousClass3 {
        static final /* synthetic */ int[] a = null;

        static {
            Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/g/c$3;-><clinit>()V");
            if (DexBridge.isSDKEnabled("com.facebook.ads")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/g/c$3;-><clinit>()V");
                safedk_c$3_clinit_20617534ace320d9299f1034441f3e5e();
                startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/g/c$3;-><clinit>()V");
            }
        }

        static void safedk_c$3_clinit_20617534ace320d9299f1034441f3e5e() {
            a = new int[a.values().length];
            try {
                a[a.b.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                a[a.a.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                a[a.c.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            try {
                a[a.d.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
            }
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX INFO: loaded from: classes4.dex */
    public static final class a {
        public static final a a = null;
        public static final a b = null;
        public static final a c = null;
        public static final a d = null;
        private static final /* synthetic */ a[] e = null;

        static {
            Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/g/c$a;-><clinit>()V");
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/g/c$a;-><clinit>()V");
            safedk_c$a_clinit_e574003b4f80af16cec832117db0be37();
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/g/c$a;-><clinit>()V");
        }

        private a(String str, int i) {
            super(str, i);
        }

        static void safedk_c$a_clinit_e574003b4f80af16cec832117db0be37() {
            a = new a("SCREENSHOTS", 0);
            b = new a("MARKUP", 1);
            c = new a("PLAYABLE", 2);
            d = new a("INFO", 3);
            e = new a[]{a, b, c, d};
        }

        public static a valueOf(String str) {
            return (a) Enum.valueOf(a.class, str);
        }

        public static a[] values() {
            return (a[]) e.clone();
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    private static class b implements com.facebook.ads.internal.view.f.b.c {
        final WeakReference<c> a;

        private b(c cVar) {
            this.a = new WeakReference<>(cVar);
        }

        @Override // com.facebook.ads.internal.view.f.b.c
        public void a() {
        }

        @Override // com.facebook.ads.internal.view.f.b.c
        public void a(com.facebook.ads.internal.x.a aVar, w wVar) {
        }

        @Override // com.facebook.ads.internal.view.f.b.c
        public void a(boolean z) {
            if (this.a.get() != null) {
                this.a.get().g().performClick();
            }
        }

        @Override // com.facebook.ads.internal.view.f.b.c
        public void b() {
        }

        @Override // com.facebook.ads.internal.view.f.b.c
        public void c() {
            if (this.a.get() != null) {
                c.a(this.a.get());
            }
        }

        @Override // com.facebook.ads.internal.view.f.b.c
        public void d() {
            c();
        }
    }

    static {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/g/c;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/g/c;-><clinit>()V");
            safedk_c_clinit_6819293e569090a472ea0383951815aa();
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/g/c;-><clinit>()V");
        }
    }

    public c(Context context, com.facebook.ads.internal.s.c cVar, q qVar, com.facebook.ads.internal.view.a.InterfaceC0055a interfaceC0055a, com.facebook.ads.internal.x.a aVar, w wVar) {
        this.f = context;
        this.g = cVar;
        this.h = qVar;
        this.n = interfaceC0055a;
        this.i = com.facebook.ads.internal.o.c.a(this.h.k().b());
        this.j = this.h.i().a();
        this.k = aVar;
        this.l = wVar;
    }

    static /* synthetic */ void a(c cVar) {
        if (cVar.n != null) {
            cVar.n.a(aa.c.a());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public com.facebook.ads.internal.view.component.a g() {
        if (this.e != null) {
            return this.e;
        }
        this.e = new com.facebook.ads.internal.view.component.a(this.f, true, false, aa.e.a(), this.j, this.g, this.n, this.k, this.l);
        this.e.a(this.h.h(), this.h.a(), new HashMap());
        return this.e;
    }

    static void safedk_c_clinit_6819293e569090a472ea0383951815aa() {
        a = c.class.getSimpleName();
        b = (int) (4.0f * x.b);
        c = (int) (72.0f * x.b);
        d = (int) (8.0f * x.b);
    }

    public boolean a() {
        return b() == a.b;
    }

    public a b() {
        n nVarJ = this.h.j().j();
        if (nVarJ != null && nVarJ.i()) {
            return a.c;
        }
        if (this.h.k().d().isEmpty()) {
            return !TextUtils.isEmpty(this.i) ? a.b : a.d;
        }
        return a.a;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x00a1  */
    public Pair<a, View> c() {
        a aVarB = b();
        switch (AnonymousClass3.a[aVarB.ordinal()]) {
            case 1:
                this.p = new com.facebook.ads.internal.view.c.a.c() { // from class: com.facebook.ads.internal.view.g.c.1
                    @Override // com.facebook.ads.internal.view.c.a.c, com.facebook.ads.internal.view.c.a.b
                    public void a() {
                        if (c.this.o == null || TextUtils.isEmpty(c.this.h.k().c())) {
                            return;
                        }
                        c.this.o.post(new Runnable() { // from class: com.facebook.ads.internal.view.g.c.1.1
                            @Override // java.lang.Runnable
                            public void run() {
                                if (c.this.o == null || c.this.o.c()) {
                                    Log.w(c.a, "Webview already destroyed, cannot activate");
                                } else {
                                    FacebookAudienceNetworkNetworkBridge.webviewLoadUrl(c.this.o, "javascript:" + c.this.h.k().c());
                                }
                            }
                        });
                    }

                    @Override // com.facebook.ads.internal.view.c.a.c, com.facebook.ads.internal.view.c.a.b
                    public void a(String str, Map<String, String> map) {
                        Uri uri = Uri.parse(str);
                        if ("fbad".equals(uri.getScheme()) && uri.getAuthority().equals("close")) {
                            c.a(c.this);
                            return;
                        }
                        if ("fbad".equals(uri.getScheme()) && com.facebook.ads.internal.a.c.a(uri.getAuthority()) && c.this.n != null) {
                            c.this.n.a(aa.e.a());
                        }
                        com.facebook.ads.internal.a.b bVarA = com.facebook.ads.internal.a.c.a(c.this.f, c.this.g, c.this.h.a(), uri, map);
                        if (bVarA != null) {
                            try {
                                bVarA.a();
                            } catch (Exception e) {
                                Log.e(c.a, "Error executing action", e);
                            }
                        }
                    }
                };
                this.o = new com.facebook.ads.internal.view.c.a(this.f, new WeakReference(this.p), 1);
                FacebookAudienceNetworkNetworkBridge.webviewLoadDataWithBaseURL(this.o, com.facebook.ads.internal.w.e.b.a(), this.i, AudienceNetworkActivity.WEBVIEW_MIME_TYPE, AudienceNetworkActivity.WEBVIEW_ENCODING, null);
                return new Pair<>(aVarB, this.o);
            case 2:
                RecyclerView recyclerView = new RecyclerView(this.f);
                recyclerView.setLayoutManager(new LinearLayoutManager(this.f, 0, false));
                recyclerView.setAdapter(new d(this.h.k().d(), b));
                return new Pair<>(aVarB, recyclerView);
            case 3:
                return new Pair<>(aVarB, new com.facebook.ads.internal.view.f.b(this.f, o.a(this.h), this.g, this.n, new b(), false, false));
            default:
                j jVar = new j(this.f, this.j, true, false, false);
                jVar.a(this.h.g().a(), this.h.g().c(), null, false, true);
                jVar.setAlignment(17);
                com.facebook.ads.internal.view.component.a aVarG = g();
                com.facebook.ads.internal.view.component.f fVar = new com.facebook.ads.internal.view.component.f(this.f);
                x.a(fVar, 0);
                fVar.setRadius(50);
                new com.facebook.ads.internal.view.c.d(fVar).a().a(this.h.f().b());
                LinearLayout linearLayout = new LinearLayout(this.f);
                linearLayout.setOrientation(1);
                linearLayout.setGravity(17);
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(c, c);
                if (fVar != null) {
                    linearLayout.addView(fVar, layoutParams);
                }
                LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
                layoutParams2.setMargins(0, d, 0, d);
                if (jVar != null) {
                    linearLayout.addView(jVar, layoutParams2);
                    if (aVarG != null) {
                        linearLayout.addView(aVarG, layoutParams2);
                    }
                } else {
                    linearLayout.addView(aVarG, layoutParams2);
                }
                return new Pair<>(aVarB, linearLayout);
        }
    }

    public void d() {
        String strA = this.h.k().a();
        if (TextUtils.isEmpty(strA)) {
            return;
        }
        com.facebook.ads.internal.w.e.e eVar = new com.facebook.ads.internal.w.e.e(this.f, new HashMap());
        eVar.a(new com.facebook.ads.internal.w.e.e.a() { // from class: com.facebook.ads.internal.view.g.c.2
            @Override // com.facebook.ads.internal.w.e.e.a
            public void a() {
                if (c.this.n != null) {
                    c.this.n.a(aa.i.a());
                }
            }

            @Override // com.facebook.ads.internal.w.e.e.a
            public void a(com.facebook.ads.internal.w.e.f fVar) {
                if (c.this.n == null) {
                    return;
                }
                if (fVar == null || !fVar.a()) {
                    c.this.n.a(aa.i.a());
                } else {
                    c.this.n.a(aa.h.a());
                }
            }
        });
        FacebookAudienceNetworkThreadBridge.asyncTaskExecuteOnExecutor(eVar, this.m, strA);
    }

    public void e() {
        if (this.o != null) {
            this.o.destroy();
            this.o = null;
            this.p = null;
        }
    }
}
