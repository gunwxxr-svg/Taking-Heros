package com.facebook.ads.internal.c;

import android.support.annotation.Nullable;
import android.util.Log;
import android.view.View;
import com.facebook.ads.AdError;
import com.facebook.ads.CacheFlag;
import com.facebook.ads.InterstitialAdExtendedListener;
import com.facebook.ads.internal.adapters.AdAdapter;
import com.facebook.ads.internal.protocol.AdErrorType;
import com.facebook.ads.internal.protocol.AdPlacementType;
import com.google.android.gms.dynamite.ProviderConstants;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.util.EnumSet;

/* JADX INFO: loaded from: classes2.dex */
public class d implements c {
    private static final String a = null;
    private com.facebook.ads.internal.b.f b;
    private boolean c;
    private boolean d;
    private final g e;
    private final InterstitialAdExtendedListener f;

    static {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/c/d;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/c/d;-><clinit>()V");
            safedk_d_clinit_c29074aeb7b46ee83b0266be0d8e9a55();
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/c/d;-><clinit>()V");
        }
    }

    public d(g gVar, com.facebook.ads.internal.c.a.c cVar, String str) {
        this.e = gVar;
        this.f = new com.facebook.ads.internal.c.a.b(str, cVar, this);
    }

    static void safedk_d_clinit_c29074aeb7b46ee83b0266be0d8e9a55() {
        a = d.class.getSimpleName();
    }

    @Override // com.facebook.ads.internal.c.c
    public void a() {
        if (this.b != null) {
            this.b.a(new com.facebook.ads.internal.adapters.a() { // from class: com.facebook.ads.internal.c.d.3
            });
            this.b.a(true);
            this.b = null;
            this.c = false;
            this.d = false;
        }
    }

    public void a(EnumSet<CacheFlag> enumSet, @Nullable String str) {
        if (!this.c && this.b != null) {
            Log.w(a, "An ad load is already in progress. You should wait for adLoaded() to be called");
        }
        this.c = false;
        if (this.d) {
            com.facebook.ads.internal.w.h.a.b(this.e.a, ProviderConstants.API_PATH, com.facebook.ads.internal.w.h.b.f, new com.facebook.ads.internal.protocol.b(AdErrorType.NO_ADAPTER_ON_LOAD, "Interstitial load called while showing interstitial."));
            this.f.onError(this.e.a(), new AdError(AdErrorType.LOAD_CALLED_WHILE_SHOWING_AD.getErrorCode(), AdErrorType.LOAD_CALLED_WHILE_SHOWING_AD.getDefaultErrorMessage()));
            return;
        }
        if (this.b != null) {
            this.b.a(new com.facebook.ads.internal.adapters.a() { // from class: com.facebook.ads.internal.c.d.1
            });
            this.b.f();
            this.b = null;
        }
        com.facebook.ads.internal.b.a aVar = new com.facebook.ads.internal.b.a(this.e.b, com.facebook.ads.internal.protocol.f.a(this.e.a.getResources().getDisplayMetrics()), AdPlacementType.INTERSTITIAL, com.facebook.ads.internal.protocol.d.b, 1, enumSet);
        aVar.a(this.e.d);
        this.b = new com.facebook.ads.internal.b.f(this.e.a, aVar);
        this.b.a(new com.facebook.ads.internal.adapters.a() { // from class: com.facebook.ads.internal.c.d.2
            @Override // com.facebook.ads.internal.adapters.a
            public void a() {
                d.this.f.onAdClicked(d.this.e.a());
            }

            @Override // com.facebook.ads.internal.adapters.a
            public void a(View view) {
            }

            @Override // com.facebook.ads.internal.adapters.a
            public void a(AdAdapter adAdapter) {
                d.this.c = true;
                d.this.f.onAdLoaded(d.this.e.a());
            }

            @Override // com.facebook.ads.internal.adapters.a
            public void a(com.facebook.ads.internal.protocol.a aVar2) {
                d.this.f.onError(d.this.e.a(), AdError.getAdErrorFromWrapper(aVar2));
            }

            @Override // com.facebook.ads.internal.adapters.a
            public void b() {
                d.this.f.onLoggingImpression(d.this.e.a());
            }

            @Override // com.facebook.ads.internal.adapters.a
            public void d() {
                d.this.d = false;
                if (d.this.b != null) {
                    d.this.b.a(new com.facebook.ads.internal.adapters.a() { // from class: com.facebook.ads.internal.c.d.2.1
                    });
                    d.this.b.f();
                    d.this.b = null;
                }
                d.this.f.onInterstitialDismissed(d.this.e.a());
            }

            @Override // com.facebook.ads.internal.adapters.a
            public void e() {
                d.this.f.onInterstitialDisplayed(d.this.e.a());
            }

            @Override // com.facebook.ads.internal.adapters.a
            public void f() {
                d.this.d = false;
                d.this.f.onInterstitialActivityDestroyed();
            }
        });
        this.b.b(str);
    }

    public long b() {
        if (this.b != null) {
            return this.b.h();
        }
        return -1L;
    }

    public boolean c() {
        return this.b == null || this.b.g();
    }

    public boolean d() {
        return this.c;
    }

    public boolean e() {
        if (!this.c) {
            this.f.onError(this.e.a(), AdError.SHOW_CALLED_BEFORE_LOAD_ERROR);
            return false;
        }
        if (this.b == null) {
            com.facebook.ads.internal.w.h.a.b(this.e.a, ProviderConstants.API_PATH, com.facebook.ads.internal.w.h.b.g, new com.facebook.ads.internal.protocol.b(AdErrorType.INTERSTITIAL_CONTROLLER_IS_NULL, AdErrorType.INTERSTITIAL_CONTROLLER_IS_NULL.getDefaultErrorMessage()));
            this.f.onError(this.e.a(), AdError.SHOW_CALLED_BEFORE_LOAD_ERROR);
            return false;
        }
        this.b.e();
        this.d = true;
        this.c = false;
        return true;
    }
}
