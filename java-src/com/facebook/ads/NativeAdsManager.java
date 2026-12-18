package com.facebook.ads;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import android.util.Log;
import android.webkit.CookieManager;
import android.webkit.CookieSyncManager;
import com.facebook.ads.internal.a;
import com.facebook.ads.internal.adapters.i;
import com.facebook.ads.internal.h.b;
import com.facebook.ads.internal.protocol.e;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class NativeAdsManager {
    private static final String a = null;
    private final Context b;
    private final String c;
    private final int d;
    private final List<NativeAd> e;
    private int f;
    private Listener g;
    private String h;
    private a i;
    private boolean j;
    private boolean k;

    /* JADX INFO: loaded from: classes3.dex */
    public interface Listener {
        void onAdError(AdError adError);

        void onAdsLoaded();
    }

    static {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/NativeAdsManager;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/NativeAdsManager;-><clinit>()V");
            safedk_NativeAdsManager_clinit_267339af16d3dc88feb4d0d0fcdbb140();
            startTimeStats.stopMeasure("Lcom/facebook/ads/NativeAdsManager;-><clinit>()V");
        }
    }

    public NativeAdsManager(Context context, String str, int i) {
        if (context == null) {
            throw new IllegalArgumentException("context can not be null");
        }
        this.b = context;
        this.c = str;
        this.d = Math.max(i, 0);
        this.e = new ArrayList(i);
        this.f = -1;
        this.k = false;
        this.j = false;
        try {
            CookieManager.getInstance();
            if (Build.VERSION.SDK_INT < 21) {
                CookieSyncManager.createInstance(context);
            }
        } catch (Exception e) {
            Log.w(a, "Failed to initialize CookieManager.", e);
        }
    }

    static void safedk_NativeAdsManager_clinit_267339af16d3dc88feb4d0d0fcdbb140() {
        a = NativeAdsManager.class.getSimpleName();
    }

    public void disableAutoRefresh() {
        this.j = true;
        if (this.i != null) {
            this.i.c();
        }
    }

    public int getUniqueNativeAdCount() {
        return this.e.size();
    }

    public boolean isLoaded() {
        return this.k;
    }

    public void loadAds() {
        loadAds(NativeAdBase.MediaCacheFlag.ALL);
    }

    public void loadAds(final NativeAdBase.MediaCacheFlag mediaCacheFlag) {
        e eVar = e.j;
        int i = this.d;
        if (this.i != null) {
            this.i.b();
        }
        this.i = new a(this.b, this.c, eVar, null, i);
        if (this.j) {
            this.i.c();
        }
        this.i.a(this.h);
        this.i.a(new a.InterfaceC0041a() { // from class: com.facebook.ads.NativeAdsManager.1
            @Override // com.facebook.ads.internal.a.InterfaceC0041a
            public void a(com.facebook.ads.internal.protocol.a aVar) {
                if (NativeAdsManager.this.g != null) {
                    NativeAdsManager.this.g.onAdError(AdError.getAdErrorFromWrapper(aVar));
                }
            }

            @Override // com.facebook.ads.internal.a.InterfaceC0041a
            public void a(final List<i> list) {
                b bVar = new b(NativeAdsManager.this.b);
                for (i iVar : list) {
                    if (mediaCacheFlag.equals(NativeAdBase.MediaCacheFlag.ALL)) {
                        if (iVar.l() != null) {
                            bVar.a(iVar.l().a(), iVar.l().c(), iVar.l().b());
                        }
                        if (iVar.m() != null) {
                            bVar.a(iVar.m().a(), iVar.m().c(), iVar.m().b());
                        }
                        if (!TextUtils.isEmpty(iVar.t())) {
                            bVar.a(iVar.t());
                        }
                    }
                }
                bVar.a(new com.facebook.ads.internal.h.a() { // from class: com.facebook.ads.NativeAdsManager.1.1
                    private void c() {
                        NativeAdsManager.this.k = true;
                        NativeAdsManager.this.e.clear();
                        NativeAdsManager.this.f = 0;
                        Iterator it = list.iterator();
                        while (it.hasNext()) {
                            NativeAdsManager.this.e.add(new NativeAd(NativeAdsManager.this.b, (i) it.next(), null));
                        }
                        if (NativeAdsManager.this.g != null) {
                            NativeAdsManager.this.g.onAdsLoaded();
                        }
                    }

                    @Override // com.facebook.ads.internal.h.a
                    public void a() {
                        c();
                    }

                    @Override // com.facebook.ads.internal.h.a
                    public void b() {
                        c();
                    }
                });
            }
        });
        this.i.a();
    }

    public NativeAd nextNativeAd() {
        if (this.e.size() == 0) {
            return null;
        }
        int i = this.f;
        this.f = i + 1;
        NativeAd nativeAd = this.e.get(i % this.e.size());
        return i >= this.e.size() ? new NativeAd(nativeAd) : nativeAd;
    }

    public void setExtraHints(String str) {
        this.h = str;
    }

    public void setListener(Listener listener) {
        this.g = listener;
    }
}
