package com.facebook.ads;

import android.content.Context;
import android.content.res.Configuration;
import android.util.DisplayMetrics;
import android.view.View;
import android.widget.RelativeLayout;
import com.facebook.ads.internal.adapters.AdAdapter;
import com.facebook.ads.internal.b.a;
import com.facebook.ads.internal.b.b;
import com.facebook.ads.internal.protocol.AdPlacementType;
import com.facebook.ads.internal.protocol.d;
import com.facebook.ads.internal.protocol.f;
import com.facebook.ads.internal.view.c.c;
import com.safedk.android.SafeDK;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes.dex */
public class AdView extends RelativeLayout implements Ad {
    private final DisplayMetrics a;
    private final d b;
    private final String c;
    private b d;
    private AdListener e;
    private View f;
    private c g;
    private String h;

    /* JADX WARN: Illegal instructions before constructor call */
    public AdView(Context context, String str, AdSize adSize) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/AdView;-><init>(Landroid/content/Context;Ljava/lang/String;Lcom/facebook/ads/AdSize;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, str, adSize, startTimeStats);
        startTimeStats.stopMeasure("Lcom/facebook/ads/AdView;-><init>(Landroid/content/Context;Ljava/lang/String;Lcom/facebook/ads/AdSize;)V");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private AdView(Context p1, final String p2, AdSize p3, StartTimeStats p4) {
        super(p1);
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/AdView;-><init>(Landroid/content/Context;Ljava/lang/String;Lcom/facebook/ads/AdSize;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.facebook.ads|Lcom/facebook/ads/AdView;-><init>(Landroid/content/Context;Ljava/lang/String;Lcom/facebook/ads/AdSize;)V")) {
            return;
        }
        super(p1);
        if (p3 == null || p3 == AdSize.INTERSTITIAL) {
            throw new IllegalArgumentException("adSize");
        }
        this.a = getContext().getResources().getDisplayMetrics();
        this.b = p3.toInternalAdSize();
        this.c = p2;
        a aVar = new a(p2, f.a(this.b), AdPlacementType.BANNER, p3.toInternalAdSize(), 1);
        aVar.a(this.h);
        this.d = new b(p1, aVar);
        this.d.a(new com.facebook.ads.internal.adapters.a() { // from class: com.facebook.ads.AdView.1
            @Override // com.facebook.ads.internal.adapters.a
            public void a() {
                if (AdView.a(AdView.this) != null) {
                    AdView.a(AdView.this).onAdClicked(AdView.this);
                }
            }

            @Override // com.facebook.ads.internal.adapters.a
            public void a(View view) {
                if (view == null) {
                    throw new IllegalStateException("Cannot present null view");
                }
                AdView.a(AdView.this, view);
                AdView.this.removeAllViews();
                AdView adView = AdView.this;
                View viewC = AdView.c(AdView.this);
                if (viewC != null) {
                    adView.addView(viewC);
                }
                if (AdView.c(AdView.this) instanceof com.facebook.ads.internal.view.c.a) {
                    f.a(AdView.d(AdView.this), AdView.c(AdView.this), AdView.e(AdView.this));
                }
                if (AdView.a(AdView.this) != null) {
                    AdView.a(AdView.this).onAdLoaded(AdView.this);
                }
                if (com.facebook.ads.internal.r.a.b(AdView.this.getContext())) {
                    AdView.a(AdView.this, new c());
                    AdView.f(AdView.this).a(p2);
                    AdView.f(AdView.this).b(AdView.this.getContext().getPackageName());
                    if (AdView.b(AdView.this).b() != null) {
                        AdView.f(AdView.this).a(AdView.b(AdView.this).b().a());
                    }
                    if (AdView.c(AdView.this) instanceof com.facebook.ads.internal.view.c.a) {
                        AdView.f(AdView.this).a(((com.facebook.ads.internal.view.c.a) AdView.c(AdView.this)).getViewabilityChecker());
                    }
                    AdView.c(AdView.this).setOnLongClickListener(new View.OnLongClickListener() { // from class: com.facebook.ads.AdView.1.1
                        @Override // android.view.View.OnLongClickListener
                        public boolean onLongClick(View view2) {
                            AdView.f(AdView.this).setBounds(0, 0, AdView.c(AdView.this).getWidth(), AdView.c(AdView.this).getHeight());
                            AdView.f(AdView.this).a(AdView.f(AdView.this).a() ? false : true);
                            return true;
                        }
                    });
                    AdView.c(AdView.this).getOverlay().add(AdView.f(AdView.this));
                }
            }

            @Override // com.facebook.ads.internal.adapters.a
            public void a(AdAdapter adAdapter) {
                if (AdView.b(AdView.this) != null) {
                    AdView.b(AdView.this).e();
                }
            }

            @Override // com.facebook.ads.internal.adapters.a
            public void a(com.facebook.ads.internal.protocol.a aVar2) {
                if (AdView.a(AdView.this) != null) {
                    AdView.a(AdView.this).onError(AdView.this, AdError.getAdErrorFromWrapper(aVar2));
                }
            }

            @Override // com.facebook.ads.internal.adapters.a
            public void b() {
                if (AdView.a(AdView.this) != null) {
                    AdView.a(AdView.this).onLoggingImpression(AdView.this);
                }
            }
        });
    }

    static /* synthetic */ View a(AdView adView, View view) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/AdView;->a(Lcom/facebook/ads/AdView;Landroid/view/View;)Landroid/view/View;");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return new View(SafeDK.getInstance().getApplicationContext());
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/AdView;->a(Lcom/facebook/ads/AdView;Landroid/view/View;)Landroid/view/View;");
        View viewSafedk_AdView_a_277f7964c8fc16ffb76e1defdf0f3e88 = safedk_AdView_a_277f7964c8fc16ffb76e1defdf0f3e88(adView, view);
        startTimeStats.stopMeasure("Lcom/facebook/ads/AdView;->a(Lcom/facebook/ads/AdView;Landroid/view/View;)Landroid/view/View;");
        return viewSafedk_AdView_a_277f7964c8fc16ffb76e1defdf0f3e88;
    }

    static /* synthetic */ AdListener a(AdView adView) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/AdView;->a(Lcom/facebook/ads/AdView;)Lcom/facebook/ads/AdListener;");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/AdView;->a(Lcom/facebook/ads/AdView;)Lcom/facebook/ads/AdListener;");
        AdListener adListenerSafedk_AdView_a_633554295c159f72647aa370be526d93 = safedk_AdView_a_633554295c159f72647aa370be526d93(adView);
        startTimeStats.stopMeasure("Lcom/facebook/ads/AdView;->a(Lcom/facebook/ads/AdView;)Lcom/facebook/ads/AdListener;");
        return adListenerSafedk_AdView_a_633554295c159f72647aa370be526d93;
    }

    static /* synthetic */ c a(AdView adView, c cVar) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/AdView;->a(Lcom/facebook/ads/AdView;Lcom/facebook/ads/internal/view/c/c;)Lcom/facebook/ads/internal/view/c/c;");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return (c) DexBridge.generateEmptyObject("Lcom/facebook/ads/internal/view/c/c;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/AdView;->a(Lcom/facebook/ads/AdView;Lcom/facebook/ads/internal/view/c/c;)Lcom/facebook/ads/internal/view/c/c;");
        c cVarSafedk_AdView_a_b2d82ce3871acd1067d86c13925fa7bb = safedk_AdView_a_b2d82ce3871acd1067d86c13925fa7bb(adView, cVar);
        startTimeStats.stopMeasure("Lcom/facebook/ads/AdView;->a(Lcom/facebook/ads/AdView;Lcom/facebook/ads/internal/view/c/c;)Lcom/facebook/ads/internal/view/c/c;");
        return cVarSafedk_AdView_a_b2d82ce3871acd1067d86c13925fa7bb;
    }

    private void a(String str) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/AdView;->a(Ljava/lang/String;)V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/AdView;->a(Ljava/lang/String;)V");
            safedk_AdView_a_dc833de0ee6641d1863b215c76911d51(str);
            startTimeStats.stopMeasure("Lcom/facebook/ads/AdView;->a(Ljava/lang/String;)V");
        }
    }

    static /* synthetic */ b b(AdView adView) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/AdView;->b(Lcom/facebook/ads/AdView;)Lcom/facebook/ads/internal/b/b;");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return (b) DexBridge.generateEmptyObject("Lcom/facebook/ads/internal/b/b;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/AdView;->b(Lcom/facebook/ads/AdView;)Lcom/facebook/ads/internal/b/b;");
        b bVarSafedk_AdView_b_04aa3759cce264682388e30c423e482e = safedk_AdView_b_04aa3759cce264682388e30c423e482e(adView);
        startTimeStats.stopMeasure("Lcom/facebook/ads/AdView;->b(Lcom/facebook/ads/AdView;)Lcom/facebook/ads/internal/b/b;");
        return bVarSafedk_AdView_b_04aa3759cce264682388e30c423e482e;
    }

    static /* synthetic */ View c(AdView adView) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/AdView;->c(Lcom/facebook/ads/AdView;)Landroid/view/View;");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return new View(SafeDK.getInstance().getApplicationContext());
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/AdView;->c(Lcom/facebook/ads/AdView;)Landroid/view/View;");
        View viewSafedk_AdView_c_880282bdb83ad4343aa108c5055ab70c = safedk_AdView_c_880282bdb83ad4343aa108c5055ab70c(adView);
        startTimeStats.stopMeasure("Lcom/facebook/ads/AdView;->c(Lcom/facebook/ads/AdView;)Landroid/view/View;");
        return viewSafedk_AdView_c_880282bdb83ad4343aa108c5055ab70c;
    }

    static /* synthetic */ DisplayMetrics d(AdView adView) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/AdView;->d(Lcom/facebook/ads/AdView;)Landroid/util/DisplayMetrics;");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return (DisplayMetrics) DexBridge.generateEmptyObject("Landroid/util/DisplayMetrics;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/AdView;->d(Lcom/facebook/ads/AdView;)Landroid/util/DisplayMetrics;");
        DisplayMetrics displayMetricsSafedk_AdView_d_32f2bf853a245adf9acb6e4ae110467c = safedk_AdView_d_32f2bf853a245adf9acb6e4ae110467c(adView);
        startTimeStats.stopMeasure("Lcom/facebook/ads/AdView;->d(Lcom/facebook/ads/AdView;)Landroid/util/DisplayMetrics;");
        return displayMetricsSafedk_AdView_d_32f2bf853a245adf9acb6e4ae110467c;
    }

    static /* synthetic */ d e(AdView adView) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/AdView;->e(Lcom/facebook/ads/AdView;)Lcom/facebook/ads/internal/protocol/d;");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return (d) DexBridge.generateEmptyObject("Lcom/facebook/ads/internal/protocol/d;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/AdView;->e(Lcom/facebook/ads/AdView;)Lcom/facebook/ads/internal/protocol/d;");
        d dVarSafedk_AdView_e_e0567e1c96fdea192dad3e5e099127ad = safedk_AdView_e_e0567e1c96fdea192dad3e5e099127ad(adView);
        startTimeStats.stopMeasure("Lcom/facebook/ads/AdView;->e(Lcom/facebook/ads/AdView;)Lcom/facebook/ads/internal/protocol/d;");
        return dVarSafedk_AdView_e_e0567e1c96fdea192dad3e5e099127ad;
    }

    static /* synthetic */ c f(AdView adView) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/AdView;->f(Lcom/facebook/ads/AdView;)Lcom/facebook/ads/internal/view/c/c;");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return (c) DexBridge.generateEmptyObject("Lcom/facebook/ads/internal/view/c/c;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/AdView;->f(Lcom/facebook/ads/AdView;)Lcom/facebook/ads/internal/view/c/c;");
        c cVarSafedk_AdView_f_284e8b415c9d5ae28c7f965b06961625 = safedk_AdView_f_284e8b415c9d5ae28c7f965b06961625(adView);
        startTimeStats.stopMeasure("Lcom/facebook/ads/AdView;->f(Lcom/facebook/ads/AdView;)Lcom/facebook/ads/internal/view/c/c;");
        return cVarSafedk_AdView_f_284e8b415c9d5ae28c7f965b06961625;
    }

    static View safedk_AdView_a_277f7964c8fc16ffb76e1defdf0f3e88(AdView p0, View p1) {
        p0.f = p1;
        return p1;
    }

    static AdListener safedk_AdView_a_633554295c159f72647aa370be526d93(AdView p0) {
        return p0.e;
    }

    static c safedk_AdView_a_b2d82ce3871acd1067d86c13925fa7bb(AdView p0, c p1) {
        p0.g = p1;
        return p1;
    }

    private void safedk_AdView_a_dc833de0ee6641d1863b215c76911d51(String p0) {
        this.d.b(p0);
    }

    static b safedk_AdView_b_04aa3759cce264682388e30c423e482e(AdView p0) {
        return p0.d;
    }

    static View safedk_AdView_c_880282bdb83ad4343aa108c5055ab70c(AdView p0) {
        return p0.f;
    }

    static DisplayMetrics safedk_AdView_d_32f2bf853a245adf9acb6e4ae110467c(AdView p0) {
        return p0.a;
    }

    static d safedk_AdView_e_e0567e1c96fdea192dad3e5e099127ad(AdView p0) {
        return p0.b;
    }

    static c safedk_AdView_f_284e8b415c9d5ae28c7f965b06961625(AdView p0) {
        return p0.g;
    }

    @Override // com.facebook.ads.Ad
    public void destroy() {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/AdView;->destroy()V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/AdView;->destroy()V");
            safedk_AdView_destroy_74d2f92d6a6a8b4b67dc184e115659c2();
            startTimeStats.stopMeasure("Lcom/facebook/ads/AdView;->destroy()V");
        }
    }

    @Deprecated
    public void disableAutoRefresh() {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/AdView;->disableAutoRefresh()V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/AdView;->disableAutoRefresh()V");
            safedk_AdView_disableAutoRefresh_ffc929a5f1ec5e28e5090abaa000a725();
            startTimeStats.stopMeasure("Lcom/facebook/ads/AdView;->disableAutoRefresh()V");
        }
    }

    @Override // com.facebook.ads.Ad
    public String getPlacementId() {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/AdView;->getPlacementId()Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/AdView;->getPlacementId()Ljava/lang/String;");
        String strSafedk_AdView_getPlacementId_c5a8056890b69ab1be66be568f0a8a45 = safedk_AdView_getPlacementId_c5a8056890b69ab1be66be568f0a8a45();
        startTimeStats.stopMeasure("Lcom/facebook/ads/AdView;->getPlacementId()Ljava/lang/String;");
        return strSafedk_AdView_getPlacementId_c5a8056890b69ab1be66be568f0a8a45;
    }

    @Override // com.facebook.ads.Ad
    public boolean isAdInvalidated() {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/AdView;->isAdInvalidated()Z");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/AdView;->isAdInvalidated()Z");
        boolean zSafedk_AdView_isAdInvalidated_e29c53b7637b5eb263834c694e2adbb3 = safedk_AdView_isAdInvalidated_e29c53b7637b5eb263834c694e2adbb3();
        startTimeStats.stopMeasure("Lcom/facebook/ads/AdView;->isAdInvalidated()Z");
        return zSafedk_AdView_isAdInvalidated_e29c53b7637b5eb263834c694e2adbb3;
    }

    @Override // com.facebook.ads.Ad
    public void loadAd() {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/AdView;->loadAd()V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/AdView;->loadAd()V");
            safedk_AdView_loadAd_0ffc0eb4e1ac99eb35ef2f3a8ab7e50a();
            startTimeStats.stopMeasure("Lcom/facebook/ads/AdView;->loadAd()V");
        }
    }

    @Override // com.facebook.ads.Ad
    public void loadAdFromBid(String str) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/AdView;->loadAdFromBid(Ljava/lang/String;)V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/AdView;->loadAdFromBid(Ljava/lang/String;)V");
            safedk_AdView_loadAdFromBid_08f39d55f90fcc97415bab5efab7bcb0(str);
            startTimeStats.stopMeasure("Lcom/facebook/ads/AdView;->loadAdFromBid(Ljava/lang/String;)V");
        }
    }

    @Override // android.view.View
    protected void onConfigurationChanged(Configuration configuration) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/AdView;->onConfigurationChanged(Landroid/content/res/Configuration;)V");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            super.onConfigurationChanged(configuration);
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/AdView;->onConfigurationChanged(Landroid/content/res/Configuration;)V");
        safedk_AdView_onConfigurationChanged_e78bcd2e2304d518b464997f8b9c5d65(configuration);
        startTimeStats.stopMeasure("Lcom/facebook/ads/AdView;->onConfigurationChanged(Landroid/content/res/Configuration;)V");
    }

    @Override // android.widget.RelativeLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        } else {
            setMeasuredDimension(0, 0);
        }
    }

    public void safedk_AdView_destroy_74d2f92d6a6a8b4b67dc184e115659c2() {
        if (this.d != null) {
            this.d.a(true);
            this.d = null;
        }
        if (this.g != null && com.facebook.ads.internal.r.a.b(getContext())) {
            this.g.b();
            this.f.getOverlay().remove(this.g);
        }
        removeAllViews();
        this.f = null;
        this.e = null;
    }

    @Deprecated
    public void safedk_AdView_disableAutoRefresh_ffc929a5f1ec5e28e5090abaa000a725() {
    }

    public String safedk_AdView_getPlacementId_c5a8056890b69ab1be66be568f0a8a45() {
        return this.c;
    }

    public boolean safedk_AdView_isAdInvalidated_e29c53b7637b5eb263834c694e2adbb3() {
        return this.d == null || this.d.g();
    }

    public void safedk_AdView_loadAdFromBid_08f39d55f90fcc97415bab5efab7bcb0(String p0) {
        a(p0);
    }

    public void safedk_AdView_loadAd_0ffc0eb4e1ac99eb35ef2f3a8ab7e50a() {
        a((String) null);
    }

    protected void safedk_AdView_onConfigurationChanged_e78bcd2e2304d518b464997f8b9c5d65(Configuration p0) {
        super.onConfigurationChanged(p0);
        if (this.f != null) {
            f.a(this.a, this.f, this.b);
        }
    }

    public void safedk_AdView_setAdListener_969e71764602f8eb39e69e12c28cf145(AdListener p0) {
        this.e = p0;
    }

    public void safedk_AdView_setExtraHints_43bf4a50e49781a1237e1def2b3156ce(ExtraHints p0) {
        this.h = p0.getHints();
    }

    public void setAdListener(AdListener adListener) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/AdView;->setAdListener(Lcom/facebook/ads/AdListener;)V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/AdView;->setAdListener(Lcom/facebook/ads/AdListener;)V");
            safedk_AdView_setAdListener_969e71764602f8eb39e69e12c28cf145(adListener);
            startTimeStats.stopMeasure("Lcom/facebook/ads/AdView;->setAdListener(Lcom/facebook/ads/AdListener;)V");
        }
    }

    public void setExtraHints(ExtraHints extraHints) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/AdView;->setExtraHints(Lcom/facebook/ads/ExtraHints;)V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/AdView;->setExtraHints(Lcom/facebook/ads/ExtraHints;)V");
            safedk_AdView_setExtraHints_43bf4a50e49781a1237e1def2b3156ce(extraHints);
            startTimeStats.stopMeasure("Lcom/facebook/ads/AdView;->setExtraHints(Lcom/facebook/ads/ExtraHints;)V");
        }
    }
}
