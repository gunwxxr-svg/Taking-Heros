package com.facebook.ads.internal.adapters;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.support.annotation.Nullable;
import android.text.TextUtils;
import android.view.View;
import android.view.WindowManager;
import com.facebook.ads.AdError;
import com.facebook.ads.AudienceNetworkActivity;
import com.facebook.ads.CacheFlag;
import com.facebook.ads.InterstitialAdActivity;
import com.facebook.ads.internal.protocol.AdPlacementType;
import com.facebook.ads.internal.w.b.x;
import com.google.android.gms.dynamite.ProviderConstants;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.FacebookAudienceNetworkCameraBridge;
import com.safedk.android.utils.Logger;
import java.io.Serializable;
import java.util.EnumSet;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class g implements AdAdapter {
    private static final ConcurrentMap<String, com.facebook.ads.internal.view.a> a = null;
    private String c;
    private long d;
    private Context e;
    private o f;
    private InterstitialAdapterListener g;
    private com.facebook.ads.internal.adapters.c.a.b h;
    private boolean i;
    private l j;
    private com.facebook.ads.internal.adapters.b.k l;
    private com.facebook.ads.internal.settings.a.EnumC0051a m;
    private boolean n;
    private String o;
    private String p;
    private final String b = UUID.randomUUID().toString();
    private com.facebook.ads.internal.view.c.f k = com.facebook.ads.internal.view.c.f.a;

    static {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/adapters/g;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/adapters/g;-><clinit>()V");
            safedk_g_clinit_3af2938a685e9428840d03163e149c38();
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/adapters/g;-><clinit>()V");
        }
    }

    private static int a(Context context, com.facebook.ads.internal.adapters.b.d dVar) {
        return com.facebook.ads.internal.r.a.S(context) ? Math.min(x.a.widthPixels, dVar.h()) : dVar.h();
    }

    public static com.facebook.ads.internal.view.a a(String str) {
        return a.get(str);
    }

    public static void a(com.facebook.ads.internal.view.a aVar) {
        for (Map.Entry<String, com.facebook.ads.internal.view.a> entry : a.entrySet()) {
            if (entry.getValue() == aVar) {
                a.remove(entry.getKey());
            }
        }
    }

    static /* synthetic */ void a(String str, com.facebook.ads.internal.view.a aVar) {
        a.put(str, aVar);
    }

    private static int b(Context context, com.facebook.ads.internal.adapters.b.d dVar) {
        return com.facebook.ads.internal.r.a.S(context) ? Math.min(x.a.heightPixels, dVar.i()) : dVar.i();
    }

    public static void safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(Context p0, Intent p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Context;->startActivity(Landroid/content/Intent;)V");
        if (p1 == null) {
            return;
        }
        BrandSafetyUtils.detectAdClick(p1, "com.facebook.ads");
        FacebookAudienceNetworkCameraBridge.activityStartActivity(p0, p1);
    }

    public static Intent safedk_Intent_addFlags_0e74ef143ff6b4db2d2ac3ec8bd8b4df(Intent p0, int p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->addFlags(I)Landroid/content/Intent;");
        return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.addFlags(p1);
    }

    public static Intent safedk_Intent_putExtra_123208af15330635a9d4be1224cecaa0(Intent p0, String p1, String p2) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;");
        return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.putExtra(p1, p2);
    }

    public static Intent safedk_Intent_putExtra_953d7b916bcb76133b3109abc28b3fc0(Intent p0, String p1, boolean p2) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->putExtra(Ljava/lang/String;Z)Landroid/content/Intent;");
        return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.putExtra(p1, p2);
    }

    public static Intent safedk_Intent_putExtra_ae84de6496a656442b0f2b4cc3877f31(Intent p0, String p1, Serializable p2) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/io/Serializable;)Landroid/content/Intent;");
        return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.putExtra(p1, p2);
    }

    public static Intent safedk_Intent_putExtra_b31e690a1e346846dff74fe73f780049(Intent p0, String p1, int p2) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;");
        return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.putExtra(p1, p2);
    }

    public static Intent safedk_Intent_putExtra_f1e169391f173626a11d183d78082e66(Intent p0, String p1, long p2) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->putExtra(Ljava/lang/String;J)Landroid/content/Intent;");
        return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.putExtra(p1, p2);
    }

    public static Intent safedk_Intent_setClass_ad8a2c6583f11f7c1749a5a7abcfe09c(Intent p0, Context p1, Class p2) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->setClass(Landroid/content/Context;Ljava/lang/Class;)Landroid/content/Intent;");
        return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.setClass(p1, p2);
    }

    static void safedk_g_clinit_3af2938a685e9428840d03163e149c38() {
        a = new ConcurrentHashMap();
    }

    public void a(Context context, InterstitialAdapterListener interstitialAdapterListener, Map<String, Object> map, com.facebook.ads.internal.s.c cVar, final EnumSet<CacheFlag> enumSet, String str) {
        this.e = context;
        this.g = interstitialAdapterListener;
        this.c = (String) map.get("placementId");
        this.d = ((Long) map.get(AudienceNetworkActivity.REQUEST_TIME)).longValue();
        this.o = str;
        JSONObject jSONObject = (JSONObject) map.get("data");
        this.p = jSONObject.optString("ct");
        com.facebook.ads.internal.m.d dVar = (com.facebook.ads.internal.m.d) map.get("definition");
        if (jSONObject.has(com.safedk.android.analytics.brandsafety.creatives.b.d.r)) {
            this.m = com.facebook.ads.internal.settings.a.EnumC0051a.a;
            this.j = l.a(jSONObject);
            if (com.facebook.ads.internal.a.e.a(this.e, this.j, cVar)) {
                interstitialAdapterListener.onInterstitialError(this, AdError.internalError(AdError.INTERNAL_ERROR_2006));
                return;
            }
            this.f = new o(this.e, this.b, this, this.g);
            this.f.a();
            Map<String, String> mapE = this.j.e();
            if (mapE.containsKey("orientation")) {
                this.k = com.facebook.ads.internal.view.c.f.a(Integer.parseInt(mapE.get("orientation")));
            }
            this.i = true;
            if (this.g != null) {
                this.g.onInterstitialAdLoaded(this);
                return;
            }
            return;
        }
        if (jSONObject.has("video")) {
            this.m = com.facebook.ads.internal.settings.a.EnumC0051a.b;
            this.f = new o(this.e, this.b, this, this.g);
            this.f.a();
            final h hVar = new h();
            hVar.a(this.e, new com.facebook.ads.a.a() { // from class: com.facebook.ads.internal.adapters.g.1
                @Override // com.facebook.ads.a.a
                public void a(n nVar) {
                    g.this.i = true;
                    if (g.this.g == null) {
                        return;
                    }
                    g.this.g.onInterstitialAdLoaded(g.this);
                }

                @Override // com.facebook.ads.a.a
                public void a(n nVar, View view) {
                    g.this.k = hVar.i();
                    g.a(g.this.b, hVar);
                }

                @Override // com.facebook.ads.a.a
                public void a(n nVar, AdError adError) {
                    hVar.j();
                    g.this.g.onInterstitialError(g.this, adError);
                }

                @Override // com.facebook.ads.a.a
                public void b(n nVar) {
                    g.this.g.onInterstitialAdClicked(g.this, "", true);
                }

                @Override // com.facebook.ads.a.a
                public void c(n nVar) {
                    g.this.g.onInterstitialLoggingImpression(g.this);
                }

                @Override // com.facebook.ads.a.a
                public void d(n nVar) {
                }
            }, map, cVar, enumSet);
            return;
        }
        this.l = com.facebook.ads.internal.adapters.b.k.a(jSONObject, this.e);
        this.l.a(this.o);
        if (dVar != null) {
            this.l.a(dVar.k());
        }
        if (this.l.d().size() == 0) {
            this.g.onInterstitialError(this, AdError.internalError(AdError.INTERNAL_ERROR_2006));
            com.facebook.ads.internal.w.h.a.b(this.e, ProviderConstants.API_PATH, com.facebook.ads.internal.w.h.b.j, new Exception("Internal Error 2006 without a valid AdInfo."));
            return;
        }
        this.f = new o(this.e, this.b, this, this.g);
        this.f.a();
        if (jSONObject.has("carousel")) {
            this.m = com.facebook.ads.internal.settings.a.EnumC0051a.e;
            com.facebook.ads.internal.h.b bVar = new com.facebook.ads.internal.h.b(this.e);
            bVar.a(this.l.a().b(), com.facebook.ads.internal.view.e.c.a, com.facebook.ads.internal.view.e.c.a);
            List<com.facebook.ads.internal.adapters.b.l> listD = this.l.d();
            boolean zContains = enumSet.contains(CacheFlag.VIDEO);
            for (com.facebook.ads.internal.adapters.b.l lVar : listD) {
                bVar.a(lVar.c().g(), b(this.e, lVar.c()), a(this.e, lVar.c()));
                if (zContains && !TextUtils.isEmpty(lVar.c().a())) {
                    bVar.a(lVar.c().g());
                }
            }
            bVar.a(new com.facebook.ads.internal.h.a() { // from class: com.facebook.ads.internal.adapters.g.2
                private void a(boolean z) {
                    boolean z2 = false;
                    boolean z3 = !enumSet.contains(CacheFlag.NONE);
                    if (!z && com.facebook.ads.internal.r.a.T(g.this.e)) {
                        g.this.g.onInterstitialError(g.this, AdError.CACHE_ERROR);
                        return;
                    }
                    g gVar = g.this;
                    if (z && z3) {
                        z2 = true;
                    }
                    gVar.n = z2;
                    g.this.i = true;
                    g.this.g.onInterstitialAdLoaded(g.this);
                }

                @Override // com.facebook.ads.internal.h.a
                public void a() {
                    a(true);
                }

                @Override // com.facebook.ads.internal.h.a
                public void b() {
                    if (com.facebook.ads.internal.r.a.R(g.this.e)) {
                        com.facebook.ads.internal.w.h.a.b(g.this.e, "cache", com.facebook.ads.internal.w.h.b.T, new Exception("Interstitial carousel cache failed"));
                    }
                    a(false);
                }
            });
            return;
        }
        if (jSONObject.has("playable_data")) {
            this.m = com.facebook.ads.internal.settings.a.EnumC0051a.f;
            com.facebook.ads.internal.adapters.b.o oVarA = com.facebook.ads.internal.adapters.b.o.a(this.l);
            com.facebook.ads.internal.adapters.b.n nVarJ = oVarA.f().j();
            this.k = nVarJ != null ? nVarJ.f() : com.facebook.ads.internal.view.c.f.a;
            this.h = new com.facebook.ads.internal.adapters.c.a.b() { // from class: com.facebook.ads.internal.adapters.g.3
                private void b() {
                    g.this.i = true;
                    g.this.g.onInterstitialAdLoaded(g.this);
                }

                @Override // com.facebook.ads.internal.adapters.c.a.b
                public void a() {
                    g.this.n = !enumSet.contains(CacheFlag.NONE);
                    b();
                }

                @Override // com.facebook.ads.internal.adapters.c.a.b
                public void a(AdError adError) {
                    if (com.facebook.ads.internal.r.a.T(g.this.e)) {
                        g.this.g.onInterstitialError(g.this, AdError.CACHE_ERROR);
                    } else {
                        b();
                    }
                }
            };
            com.facebook.ads.internal.adapters.c.a.a(this.e, oVarA, com.facebook.ads.internal.r.a.T(this.e), this.h);
            return;
        }
        if (!jSONObject.has("video_url")) {
            this.m = com.facebook.ads.internal.settings.a.EnumC0051a.d;
            com.facebook.ads.internal.h.b bVar2 = new com.facebook.ads.internal.h.b(this.e);
            com.facebook.ads.internal.adapters.b.d dVarC = this.l.d().get(0).c();
            bVar2.a(dVarC.g(), b(this.e, dVarC), a(this.e, dVarC));
            bVar2.a(this.l.a().b(), com.facebook.ads.internal.view.e.c.a, com.facebook.ads.internal.view.e.c.a);
            bVar2.a(new com.facebook.ads.internal.h.a() { // from class: com.facebook.ads.internal.adapters.g.5
                private void a(boolean z) {
                    if (!z && com.facebook.ads.internal.r.a.T(g.this.e)) {
                        g.this.g.onInterstitialError(g.this, AdError.CACHE_ERROR);
                    } else {
                        g.this.i = true;
                        g.this.g.onInterstitialAdLoaded(g.this);
                    }
                }

                @Override // com.facebook.ads.internal.h.a
                public void a() {
                    a(true);
                }

                @Override // com.facebook.ads.internal.h.a
                public void b() {
                    if (com.facebook.ads.internal.r.a.R(g.this.e)) {
                        com.facebook.ads.internal.w.h.a.b(g.this.e, "cache", com.facebook.ads.internal.w.h.b.U, new Exception("Interstitial image cache failed"));
                    }
                    a(false);
                }
            });
            return;
        }
        this.m = com.facebook.ads.internal.settings.a.EnumC0051a.c;
        com.facebook.ads.internal.h.b bVar3 = new com.facebook.ads.internal.h.b(this.e);
        com.facebook.ads.internal.adapters.b.d dVarC2 = this.l.d().get(0).c();
        bVar3.a(dVarC2.g(), b(this.e, dVarC2), a(this.e, dVarC2));
        bVar3.a(this.l.a().b(), com.facebook.ads.internal.view.e.c.a, com.facebook.ads.internal.view.e.c.a);
        if (enumSet.contains(CacheFlag.VIDEO)) {
            bVar3.a(dVarC2.a());
        }
        bVar3.a(new com.facebook.ads.internal.h.a() { // from class: com.facebook.ads.internal.adapters.g.4
            private void a(boolean z) {
                if (!z && com.facebook.ads.internal.r.a.T(g.this.e)) {
                    g.this.g.onInterstitialError(g.this, AdError.CACHE_ERROR);
                    return;
                }
                g.this.n = z && enumSet.contains(CacheFlag.VIDEO);
                g.this.i = true;
                g.this.g.onInterstitialAdLoaded(g.this);
            }

            @Override // com.facebook.ads.internal.h.a
            public void a() {
                a(true);
            }

            @Override // com.facebook.ads.internal.h.a
            public void b() {
                if (com.facebook.ads.internal.r.a.R(g.this.e)) {
                    com.facebook.ads.internal.w.h.a.b(g.this.e, "cache", com.facebook.ads.internal.w.h.b.V, new Exception("Interstitial video cache failed"));
                }
                a(false);
            }
        });
    }

    public boolean a() {
        int i;
        if (!this.i) {
            if (this.g == null) {
                return false;
            }
            this.g.onInterstitialError(this, AdError.SHOW_CALLED_BEFORE_LOAD_ERROR);
            return false;
        }
        Intent intent = new Intent(this.e, (Class<?>) AudienceNetworkActivity.getAdActivity());
        int rotation = ((WindowManager) this.e.getSystemService("window")).getDefaultDisplay().getRotation();
        if (this.k != com.facebook.ads.internal.view.c.f.a) {
            if (this.k != com.facebook.ads.internal.view.c.f.c) {
                switch (rotation) {
                    case 2:
                        i = 9;
                        break;
                    default:
                        i = 1;
                        break;
                }
            } else {
                switch (rotation) {
                    case 2:
                    case 3:
                        i = 8;
                        break;
                    default:
                        i = 0;
                        break;
                }
            }
        } else {
            i = -1;
        }
        safedk_Intent_putExtra_b31e690a1e346846dff74fe73f780049(intent, AudienceNetworkActivity.PREDEFINED_ORIENTATION_KEY, i);
        safedk_Intent_putExtra_123208af15330635a9d4be1224cecaa0(intent, AudienceNetworkActivity.AUDIENCE_NETWORK_UNIQUE_ID_EXTRA, this.b);
        safedk_Intent_putExtra_123208af15330635a9d4be1224cecaa0(intent, "placementId", this.c);
        safedk_Intent_putExtra_f1e169391f173626a11d183d78082e66(intent, AudienceNetworkActivity.REQUEST_TIME, this.d);
        safedk_Intent_putExtra_ae84de6496a656442b0f2b4cc3877f31(intent, AudienceNetworkActivity.VIEW_TYPE, this.m);
        safedk_Intent_putExtra_953d7b916bcb76133b3109abc28b3fc0(intent, AudienceNetworkActivity.USE_CACHE, this.n);
        if (this.l != null) {
            safedk_Intent_putExtra_ae84de6496a656442b0f2b4cc3877f31(intent, "ad_data_bundle", this.l);
        } else if (this.j != null) {
            this.j.a(intent);
        }
        safedk_Intent_addFlags_0e74ef143ff6b4db2d2ac3ec8bd8b4df(intent, 268435456);
        try {
            safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(this.e, intent);
        } catch (ActivityNotFoundException e) {
            safedk_Intent_setClass_ad8a2c6583f11f7c1749a5a7abcfe09c(intent, this.e, InterstitialAdActivity.class);
            safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(this.e, intent);
        }
        return true;
    }

    @Override // com.facebook.ads.internal.adapters.AdAdapter
    @Nullable
    public String getClientToken() {
        return this.p;
    }

    @Override // com.facebook.ads.internal.adapters.AdAdapter
    public final AdPlacementType getPlacementType() {
        return AdPlacementType.INTERSTITIAL;
    }

    @Override // com.facebook.ads.internal.adapters.AdAdapter
    public void onDestroy() {
        if (this.f != null) {
            this.f.b();
        }
    }
}
