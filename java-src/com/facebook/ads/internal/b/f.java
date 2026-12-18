package com.facebook.ads.internal.b;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import com.facebook.ads.AdError;
import com.facebook.ads.internal.adapters.AdAdapter;
import com.facebook.ads.internal.adapters.InterstitialAdapterListener;
import com.facebook.ads.internal.protocol.AdErrorType;
import com.google.android.gms.dynamite.ProviderConstants;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.FacebookAudienceNetworkCameraBridge;
import com.safedk.android.utils.Logger;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class f extends c {
    public f(Context context, a aVar) {
        super(context, aVar);
    }

    @Override // com.facebook.ads.internal.b.c
    protected void a() {
        ((com.facebook.ads.internal.adapters.g) this.f).a();
    }

    @Override // com.facebook.ads.internal.b.c
    protected void a(AdAdapter adAdapter, com.facebook.ads.internal.m.c cVar, com.facebook.ads.internal.m.a aVar, Map<String, Object> map) {
        final com.facebook.ads.internal.adapters.g gVar = (com.facebook.ads.internal.adapters.g) adAdapter;
        final Runnable runnable = new Runnable() { // from class: com.facebook.ads.internal.b.f.1
            @Override // java.lang.Runnable
            public void run() {
                f.this.a(gVar);
                if (!com.facebook.ads.internal.r.a.ac(f.this.b)) {
                    f.this.i();
                } else {
                    f.this.e = null;
                    f.this.c.a(new com.facebook.ads.internal.protocol.a(AdErrorType.INTERSTITIAL_AD_TIMEOUT, ""));
                }
            }
        };
        j().postDelayed(runnable, cVar.a().j());
        gVar.a(this.b, new InterstitialAdapterListener() { // from class: com.facebook.ads.internal.b.f.2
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

            public static Intent safedk_Intent_setData_4e47bd7213b3cd11747152f22aeac757(Intent p0, Uri p1) {
                Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->setData(Landroid/net/Uri;)Landroid/content/Intent;");
                return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.setData(p1);
            }

            @Override // com.facebook.ads.internal.adapters.InterstitialAdapterListener
            public void onInterstitialActivityDestroyed() {
                f.this.c.f();
            }

            @Override // com.facebook.ads.internal.adapters.InterstitialAdapterListener
            public void onInterstitialAdClicked(com.facebook.ads.internal.adapters.g gVar2, String str, boolean z) {
                f.this.c.a();
                boolean z2 = !TextUtils.isEmpty(str);
                if (z && z2) {
                    Intent intent = new Intent("android.intent.action.VIEW");
                    if (!(f.this.b instanceof Activity)) {
                        safedk_Intent_addFlags_0e74ef143ff6b4db2d2ac3ec8bd8b4df(intent, 268435456);
                    }
                    safedk_Intent_setData_4e47bd7213b3cd11747152f22aeac757(intent, Uri.parse(str));
                    safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(f.this.b, intent);
                }
            }

            @Override // com.facebook.ads.internal.adapters.InterstitialAdapterListener
            public void onInterstitialAdDismissed(com.facebook.ads.internal.adapters.g gVar2) {
                f.this.c.d();
            }

            @Override // com.facebook.ads.internal.adapters.InterstitialAdapterListener
            public void onInterstitialAdDisplayed(com.facebook.ads.internal.adapters.g gVar2) {
                f.this.c.e();
            }

            @Override // com.facebook.ads.internal.adapters.InterstitialAdapterListener
            public void onInterstitialAdLoaded(com.facebook.ads.internal.adapters.g gVar2) {
                if (gVar2 != f.this.e) {
                    return;
                }
                if (gVar2 == null) {
                    com.facebook.ads.internal.w.h.a.b(f.this.b, ProviderConstants.API_PATH, com.facebook.ads.internal.w.h.b.b, new com.facebook.ads.internal.protocol.b(AdErrorType.NO_ADAPTER_ON_LOAD, "Adapter is null on loadInterstitialAd"));
                    onInterstitialError(gVar2, AdError.internalError(AdError.INTERNAL_ERROR_2004));
                } else {
                    f.this.j().removeCallbacks(runnable);
                    f.this.f = gVar2;
                    f.this.c.a(gVar2);
                }
            }

            @Override // com.facebook.ads.internal.adapters.InterstitialAdapterListener
            public void onInterstitialError(com.facebook.ads.internal.adapters.g gVar2, AdError adError) {
                if (gVar2 != f.this.e) {
                    return;
                }
                f.this.j().removeCallbacks(runnable);
                f.this.a(gVar2);
                if (!com.facebook.ads.internal.r.a.ac(f.this.b)) {
                    f.this.i();
                }
                f.this.c.a(new com.facebook.ads.internal.protocol.a(adError.getErrorCode(), adError.getErrorMessage()));
            }

            @Override // com.facebook.ads.internal.adapters.InterstitialAdapterListener
            public void onInterstitialLoggingImpression(com.facebook.ads.internal.adapters.g gVar2) {
                f.this.c.b();
            }
        }, map, this.g, this.h.d, this.h.e);
    }
}
