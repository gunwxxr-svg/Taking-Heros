package com.facebook.ads.internal.adapters;

import android.content.Context;
import android.net.Uri;
import android.support.annotation.Nullable;
import android.util.Log;
import com.facebook.ads.AdError;
import com.facebook.ads.AudienceNetworkActivity;
import com.facebook.ads.internal.protocol.AdPlacementType;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.FacebookAudienceNetworkNetworkBridge;
import com.safedk.android.utils.Logger;
import java.lang.ref.WeakReference;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class e implements AdAdapter {
    private static final String a = null;

    @Nullable
    private com.facebook.ads.internal.view.c.a.b b;

    @Nullable
    private com.facebook.ads.internal.view.c.a c;
    private m d;
    private BannerAdapterListener e;
    private Map<String, Object> f;

    @Nullable
    private com.facebook.ads.internal.s.c g;
    private String h;
    private Context i;

    static {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/adapters/e;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/adapters/e;-><clinit>()V");
            safedk_e_clinit_815be511b4e118e83d739b9a0db462ee();
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/adapters/e;-><clinit>()V");
        }
    }

    static void safedk_e_clinit_815be511b4e118e83d739b9a0db462ee() {
        a = e.class.getSimpleName();
    }

    public void a(Context context, com.facebook.ads.internal.s.c cVar, com.facebook.ads.internal.protocol.d dVar, BannerAdapterListener bannerAdapterListener, Map<String, Object> map) {
        this.i = context;
        this.g = cVar;
        this.e = bannerAdapterListener;
        this.f = map;
        com.facebook.ads.internal.m.d dVar2 = (com.facebook.ads.internal.m.d) this.f.get("definition");
        final l lVarA = l.a((JSONObject) this.f.get("data"));
        this.h = lVarA.getClientToken();
        if (com.facebook.ads.internal.a.e.a(this.i, lVarA, this.g)) {
            this.e.onBannerError(this, AdError.internalError(AdError.INTERNAL_ERROR_2006));
            return;
        }
        this.b = new com.facebook.ads.internal.view.c.a.c() { // from class: com.facebook.ads.internal.adapters.e.1
            @Override // com.facebook.ads.internal.view.c.a.c, com.facebook.ads.internal.view.c.a.b
            public void a() {
                e.this.d.b();
            }

            @Override // com.facebook.ads.internal.view.c.a.c, com.facebook.ads.internal.view.c.a.b
            public void a(String str, Map<String, String> map2) {
                Uri uri = Uri.parse(str);
                if ("fbad".equals(uri.getScheme()) && com.facebook.ads.internal.a.c.a(uri.getAuthority()) && e.this.e != null) {
                    e.this.e.onBannerAdClicked(e.this);
                }
                com.facebook.ads.internal.a.b bVarA = com.facebook.ads.internal.a.c.a(e.this.i, e.this.g, lVarA.getClientToken(), uri, map2);
                if (bVarA != null) {
                    try {
                        bVarA.a();
                    } catch (Exception e) {
                        Log.e(e.a, "Error executing action", e);
                    }
                }
            }

            @Override // com.facebook.ads.internal.view.c.a.c, com.facebook.ads.internal.view.c.a.b
            public void b() {
                if (e.this.d != null) {
                    e.this.d.a();
                }
            }
        };
        this.c = new com.facebook.ads.internal.view.c.a(this.i, new WeakReference(this.b), dVar2.f());
        this.c.a(dVar2.h(), dVar2.i());
        this.d = new m(this.i, this.g, this.c, this.c.getViewabilityChecker(), new c() { // from class: com.facebook.ads.internal.adapters.e.2
            @Override // com.facebook.ads.internal.adapters.c
            public void a() {
                if (e.this.e != null) {
                    e.this.e.onBannerLoggingImpression(e.this);
                }
            }
        });
        this.d.a(lVarA);
        FacebookAudienceNetworkNetworkBridge.webviewLoadDataWithBaseURL(this.c, com.facebook.ads.internal.w.e.b.a(), lVarA.c(), AudienceNetworkActivity.WEBVIEW_MIME_TYPE, AudienceNetworkActivity.WEBVIEW_ENCODING, null);
        if (this.e != null) {
            this.e.onBannerAdLoaded(this, this.c);
        }
    }

    @Override // com.facebook.ads.internal.adapters.AdAdapter
    public String getClientToken() {
        return this.h;
    }

    @Override // com.facebook.ads.internal.adapters.AdAdapter
    public final AdPlacementType getPlacementType() {
        return AdPlacementType.BANNER;
    }

    @Override // com.facebook.ads.internal.adapters.AdAdapter
    public void onDestroy() {
        if (this.c != null) {
            this.c.destroy();
            this.c = null;
            this.b = null;
        }
    }
}
