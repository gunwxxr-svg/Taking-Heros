package com.facebook.ads.internal.b;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.security.NetworkSecurityPolicy;
import android.support.annotation.Nullable;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.webkit.CookieManager;
import android.webkit.CookieSyncManager;
import com.facebook.ads.AudienceNetworkActivity;
import com.facebook.ads.AudienceNetworkAds;
import com.facebook.ads.CacheFlag;
import com.facebook.ads.internal.adapters.AdAdapter;
import com.facebook.ads.internal.protocol.AdErrorType;
import com.google.android.gms.dynamite.ProviderConstants;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public abstract class c implements com.facebook.ads.internal.u.c.b {
    private static final String i = null;
    private static final Handler j = null;

    @SuppressLint({"StaticFieldLeak"})
    private static com.facebook.ads.internal.u.c k;
    private static com.facebook.ads.internal.adapters.d l;
    volatile boolean a;
    protected final Context b;
    protected com.facebook.ads.internal.adapters.a c;
    View d;

    @Nullable
    AdAdapter e;
    public AdAdapter f;
    public final com.facebook.ads.internal.s.c g;
    public final a h;
    private final com.facebook.ads.internal.u.c m;
    private final com.facebook.ads.internal.adapters.d n;
    private com.facebook.ads.internal.m.c o;
    private com.facebook.ads.internal.u.b p;

    static {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/b/c;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/b/c;-><clinit>()V");
            safedk_c_clinit_aaac5687a15f84a8dfe47d23f1e33b9a();
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/b/c;-><clinit>()V");
        }
    }

    public c(Context context, a aVar) {
        this.b = context.getApplicationContext();
        this.h = aVar;
        if (k != null) {
            this.m = k;
        } else {
            this.m = new com.facebook.ads.internal.u.c(this.b);
        }
        this.m.a(this);
        if (l != null) {
            this.n = l;
        } else {
            this.n = new com.facebook.ads.internal.adapters.d();
        }
        try {
            CookieManager.getInstance();
            if (Build.VERSION.SDK_INT < 21) {
                CookieSyncManager.createInstance(this.b);
            }
        } catch (Exception e) {
            Log.w(i, "Failed to initialize CookieManager.", e);
        }
        com.facebook.ads.internal.n.a.b(this.b);
        this.g = com.facebook.ads.internal.s.d.a(this.b);
    }

    static /* synthetic */ void a(c cVar) {
        cVar.e = null;
        com.facebook.ads.internal.m.c cVar2 = cVar.o;
        com.facebook.ads.internal.m.a aVarE = cVar2.e();
        if (aVarE == null) {
            cVar.c.a(com.facebook.ads.internal.protocol.a.a(AdErrorType.NO_FILL, ""));
            return;
        }
        String strA = aVarE.a();
        AdAdapter adAdapterA = cVar.n.a(cVar2.a().b());
        if (adAdapterA == null) {
            Log.e(i, "Adapter does not exist: " + strA);
            cVar.i();
            return;
        }
        if (cVar.h.a() != adAdapterA.getPlacementType()) {
            cVar.c.a(com.facebook.ads.internal.protocol.a.a(AdErrorType.INTERNAL_ERROR, ""));
            return;
        }
        cVar.e = adAdapterA;
        com.facebook.ads.internal.m.d dVarA = cVar2.a();
        HashMap map = new HashMap();
        map.put("data", aVarE.c());
        map.put("definition", dVarA);
        map.put("placementId", cVar.h.a);
        map.put(AudienceNetworkActivity.REQUEST_TIME, Long.valueOf(dVarA.a()));
        map.put("data_model_type", aVarE.b());
        if (cVar.p != null) {
            cVar.a(adAdapterA, cVar2, aVarE, map);
        } else {
            cVar.c.a(com.facebook.ads.internal.protocol.a.a(AdErrorType.UNKNOWN_ERROR, "environment is empty"));
        }
    }

    static void safedk_c_clinit_aaac5687a15f84a8dfe47d23f1e33b9a() {
        com.facebook.ads.internal.w.b.c.a();
        i = c.class.getSimpleName();
        j = new Handler(Looper.getMainLooper());
    }

    protected abstract void a();

    void a(AdAdapter adAdapter) {
        if (adAdapter != null) {
            adAdapter.onDestroy();
        }
    }

    protected abstract void a(AdAdapter adAdapter, com.facebook.ads.internal.m.c cVar, com.facebook.ads.internal.m.a aVar, Map<String, Object> map);

    public void a(com.facebook.ads.internal.adapters.a aVar) {
        this.c = aVar;
    }

    @Override // com.facebook.ads.internal.u.c.b
    public synchronized void a(final com.facebook.ads.internal.protocol.a aVar) {
        j().post(new Runnable() { // from class: com.facebook.ads.internal.b.c.3
            @Override // java.lang.Runnable
            public void run() {
                c.this.c.a(aVar);
            }
        });
    }

    @Override // com.facebook.ads.internal.u.c.b
    public synchronized void a(final com.facebook.ads.internal.u.f fVar) {
        com.facebook.ads.internal.protocol.a aVarC;
        if (!com.facebook.ads.internal.r.a.U(this.b) || (aVarC = c()) == null) {
            j().post(new Runnable() { // from class: com.facebook.ads.internal.b.c.1
                @Override // java.lang.Runnable
                public void run() {
                    com.facebook.ads.internal.m.c cVarA = fVar.a();
                    if (cVarA == null || cVarA.a() == null) {
                        throw new IllegalStateException("invalid placement in response");
                    }
                    c.this.o = cVarA;
                    c.this.i();
                }
            });
        } else {
            Log.e(AudienceNetworkAds.TAG, aVarC.b());
            a(aVarC);
        }
    }

    protected void a(String str) {
        try {
            this.p = this.h.a(this.b, new com.facebook.ads.internal.protocol.g(this.b, str, this.h.a, this.h.b));
            this.m.a(this.p);
        } catch (com.facebook.ads.internal.protocol.b e) {
            a(com.facebook.ads.internal.protocol.a.a(e));
        }
    }

    public void a(boolean z) {
        if (z || this.a) {
            a(this.f);
            this.m.a();
            this.d = null;
            this.a = false;
        }
    }

    public com.facebook.ads.internal.m.d b() {
        if (this.o == null) {
            return null;
        }
        return this.o.a();
    }

    public void b(String str) {
        a(str);
    }

    @Nullable
    com.facebook.ads.internal.protocol.a c() {
        EnumSet<CacheFlag> enumSet = this.h.d;
        if (enumSet == null || enumSet.contains(CacheFlag.NONE) || d()) {
            return null;
        }
        return new com.facebook.ads.internal.protocol.a(AdErrorType.CLEAR_TEXT_SUPPORT_NOT_ALLOWED, "");
    }

    boolean d() {
        boolean z = Build.VERSION.SDK_INT < 24 || NetworkSecurityPolicy.getInstance().isCleartextTrafficPermitted() || NetworkSecurityPolicy.getInstance().isCleartextTrafficPermitted("127.0.0.1");
        if (!z) {
            com.facebook.ads.internal.w.h.a.b(this.b, "cache", com.facebook.ads.internal.w.h.b.W, new Exception("Cleartext http is not allowed."));
        }
        return z;
    }

    public void e() {
        if (this.f == null) {
            com.facebook.ads.internal.w.h.a.b(this.b, ProviderConstants.API_PATH, com.facebook.ads.internal.w.h.b.e, new com.facebook.ads.internal.protocol.b(AdErrorType.NO_ADAPTER_ON_START, "Adapter is null on startAd"));
            this.c.a(com.facebook.ads.internal.protocol.a.a(AdErrorType.INTERNAL_ERROR, AdErrorType.INTERNAL_ERROR.getDefaultErrorMessage()));
        } else if (this.a) {
            com.facebook.ads.internal.w.h.a.b(this.b, ProviderConstants.API_PATH, com.facebook.ads.internal.w.h.b.c, new com.facebook.ads.internal.protocol.b(AdErrorType.AD_ALREADY_STARTED, "ad already started"));
            this.c.a(com.facebook.ads.internal.protocol.a.a(AdErrorType.AD_ALREADY_STARTED, AdErrorType.AD_ALREADY_STARTED.getDefaultErrorMessage()));
        } else {
            if (!TextUtils.isEmpty(this.f.getClientToken())) {
                this.g.b(this.f.getClientToken());
            }
            this.a = true;
            a();
        }
    }

    public void f() {
        a(false);
    }

    public boolean g() {
        return this.o == null || this.o.g();
    }

    public long h() {
        if (this.o != null) {
            return this.o.h();
        }
        return -1L;
    }

    synchronized void i() {
        j.post(new Runnable() { // from class: com.facebook.ads.internal.b.c.2
            @Override // java.lang.Runnable
            public void run() {
                try {
                    c.a(c.this);
                } catch (Exception e) {
                    com.facebook.ads.internal.w.h.a.b(c.this.b, ProviderConstants.API_PATH, com.facebook.ads.internal.w.h.b.q, e);
                }
            }
        });
    }

    Handler j() {
        return j;
    }
}
