package com.facebook.ads;

import android.content.Context;
import android.os.Bundle;
import android.support.annotation.Nullable;
import android.view.View;
import android.widget.RelativeLayout;
import com.facebook.ads.a.a;
import com.facebook.ads.internal.adapters.AdAdapter;
import com.facebook.ads.internal.adapters.f;
import com.facebook.ads.internal.adapters.n;
import com.facebook.ads.internal.b.d;
import com.facebook.ads.internal.protocol.AdPlacementType;
import com.facebook.ads.internal.protocol.e;
import com.facebook.ads.internal.view.c.c;
import com.facebook.ads.internal.w.b.r;
import com.safedk.android.SafeDK;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.util.EnumSet;

/* JADX INFO: loaded from: classes3.dex */
public class InstreamVideoAdView extends RelativeLayout implements Ad {
    private final Context a;
    private final String b;
    private final AdSize c;
    private d d;

    @Nullable
    private f e;
    private boolean f;

    @Nullable
    private InstreamVideoAdListener g;

    @Nullable
    private View h;

    @Nullable
    private Bundle i;

    @Nullable
    private c j;

    /* JADX WARN: Illegal instructions before constructor call */
    public InstreamVideoAdView(Context context, Bundle bundle) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/InstreamVideoAdView;-><init>(Landroid/content/Context;Landroid/os/Bundle;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, bundle, startTimeStats);
        startTimeStats.stopMeasure("Lcom/facebook/ads/InstreamVideoAdView;-><init>(Landroid/content/Context;Landroid/os/Bundle;)V");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    private InstreamVideoAdView(Context p1, Bundle p2, StartTimeStats p3) {
        this(p1, p2.getString("placementID"), (AdSize) p2.get("adSize"));
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/InstreamVideoAdView;-><init>(Landroid/content/Context;Landroid/os/Bundle;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.facebook.ads|Lcom/facebook/ads/InstreamVideoAdView;-><init>(Landroid/content/Context;Landroid/os/Bundle;)V")) {
        } else {
            this(p1, p2.getString("placementID"), (AdSize) p2.get("adSize"));
            this.i = p2;
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public InstreamVideoAdView(Context context, String str, AdSize adSize) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/InstreamVideoAdView;-><init>(Landroid/content/Context;Ljava/lang/String;Lcom/facebook/ads/AdSize;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, str, adSize, startTimeStats);
        startTimeStats.stopMeasure("Lcom/facebook/ads/InstreamVideoAdView;-><init>(Landroid/content/Context;Ljava/lang/String;Lcom/facebook/ads/AdSize;)V");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private InstreamVideoAdView(Context p1, String p2, AdSize p3, StartTimeStats p4) {
        super(p1);
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/InstreamVideoAdView;-><init>(Landroid/content/Context;Ljava/lang/String;Lcom/facebook/ads/AdSize;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.facebook.ads|Lcom/facebook/ads/InstreamVideoAdView;-><init>(Landroid/content/Context;Ljava/lang/String;Lcom/facebook/ads/AdSize;)V")) {
            return;
        }
        super(p1);
        this.f = false;
        this.a = p1;
        this.b = p2;
        this.c = p3;
        this.d = getController();
    }

    static /* synthetic */ View a(InstreamVideoAdView instreamVideoAdView, View view) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/InstreamVideoAdView;->a(Lcom/facebook/ads/InstreamVideoAdView;Landroid/view/View;)Landroid/view/View;");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return new View(SafeDK.getInstance().getApplicationContext());
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/InstreamVideoAdView;->a(Lcom/facebook/ads/InstreamVideoAdView;Landroid/view/View;)Landroid/view/View;");
        View viewSafedk_InstreamVideoAdView_a_647e3b2f7755d4e84d195f604e5c3a2c = safedk_InstreamVideoAdView_a_647e3b2f7755d4e84d195f604e5c3a2c(instreamVideoAdView, view);
        startTimeStats.stopMeasure("Lcom/facebook/ads/InstreamVideoAdView;->a(Lcom/facebook/ads/InstreamVideoAdView;Landroid/view/View;)Landroid/view/View;");
        return viewSafedk_InstreamVideoAdView_a_647e3b2f7755d4e84d195f604e5c3a2c;
    }

    static /* synthetic */ InstreamVideoAdListener a(InstreamVideoAdView instreamVideoAdView) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/InstreamVideoAdView;->a(Lcom/facebook/ads/InstreamVideoAdView;)Lcom/facebook/ads/InstreamVideoAdListener;");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/InstreamVideoAdView;->a(Lcom/facebook/ads/InstreamVideoAdView;)Lcom/facebook/ads/InstreamVideoAdListener;");
        InstreamVideoAdListener instreamVideoAdListenerSafedk_InstreamVideoAdView_a_49ba73cee0afd55fafbe87d0369b0d35 = safedk_InstreamVideoAdView_a_49ba73cee0afd55fafbe87d0369b0d35(instreamVideoAdView);
        startTimeStats.stopMeasure("Lcom/facebook/ads/InstreamVideoAdView;->a(Lcom/facebook/ads/InstreamVideoAdView;)Lcom/facebook/ads/InstreamVideoAdListener;");
        return instreamVideoAdListenerSafedk_InstreamVideoAdView_a_49ba73cee0afd55fafbe87d0369b0d35;
    }

    static /* synthetic */ c a(InstreamVideoAdView instreamVideoAdView, c cVar) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/InstreamVideoAdView;->a(Lcom/facebook/ads/InstreamVideoAdView;Lcom/facebook/ads/internal/view/c/c;)Lcom/facebook/ads/internal/view/c/c;");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return (c) DexBridge.generateEmptyObject("Lcom/facebook/ads/internal/view/c/c;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/InstreamVideoAdView;->a(Lcom/facebook/ads/InstreamVideoAdView;Lcom/facebook/ads/internal/view/c/c;)Lcom/facebook/ads/internal/view/c/c;");
        c cVarSafedk_InstreamVideoAdView_a_44e7404670da5115c7fb64cd9efbcac8 = safedk_InstreamVideoAdView_a_44e7404670da5115c7fb64cd9efbcac8(instreamVideoAdView, cVar);
        startTimeStats.stopMeasure("Lcom/facebook/ads/InstreamVideoAdView;->a(Lcom/facebook/ads/InstreamVideoAdView;Lcom/facebook/ads/internal/view/c/c;)Lcom/facebook/ads/internal/view/c/c;");
        return cVarSafedk_InstreamVideoAdView_a_44e7404670da5115c7fb64cd9efbcac8;
    }

    private void a(String str) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/InstreamVideoAdView;->a(Ljava/lang/String;)V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/InstreamVideoAdView;->a(Ljava/lang/String;)V");
            safedk_InstreamVideoAdView_a_95904ddc9baa5e5704c275ca7bb7e3a2(str);
            startTimeStats.stopMeasure("Lcom/facebook/ads/InstreamVideoAdView;->a(Ljava/lang/String;)V");
        }
    }

    static /* synthetic */ boolean a(InstreamVideoAdView instreamVideoAdView, boolean z) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/InstreamVideoAdView;->a(Lcom/facebook/ads/InstreamVideoAdView;Z)Z");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/InstreamVideoAdView;->a(Lcom/facebook/ads/InstreamVideoAdView;Z)Z");
        boolean zSafedk_InstreamVideoAdView_a_5de663cec999b7fe0fb2e0ec64eac776 = safedk_InstreamVideoAdView_a_5de663cec999b7fe0fb2e0ec64eac776(instreamVideoAdView, z);
        startTimeStats.stopMeasure("Lcom/facebook/ads/InstreamVideoAdView;->a(Lcom/facebook/ads/InstreamVideoAdView;Z)Z");
        return zSafedk_InstreamVideoAdView_a_5de663cec999b7fe0fb2e0ec64eac776;
    }

    static /* synthetic */ d b(InstreamVideoAdView instreamVideoAdView) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/InstreamVideoAdView;->b(Lcom/facebook/ads/InstreamVideoAdView;)Lcom/facebook/ads/internal/b/d;");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return (d) DexBridge.generateEmptyObject("Lcom/facebook/ads/internal/b/d;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/InstreamVideoAdView;->b(Lcom/facebook/ads/InstreamVideoAdView;)Lcom/facebook/ads/internal/b/d;");
        d dVarSafedk_InstreamVideoAdView_b_4daddc033a31b67da17a3addaec2d6cf = safedk_InstreamVideoAdView_b_4daddc033a31b67da17a3addaec2d6cf(instreamVideoAdView);
        startTimeStats.stopMeasure("Lcom/facebook/ads/InstreamVideoAdView;->b(Lcom/facebook/ads/InstreamVideoAdView;)Lcom/facebook/ads/internal/b/d;");
        return dVarSafedk_InstreamVideoAdView_b_4daddc033a31b67da17a3addaec2d6cf;
    }

    static /* synthetic */ View c(InstreamVideoAdView instreamVideoAdView) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/InstreamVideoAdView;->c(Lcom/facebook/ads/InstreamVideoAdView;)Landroid/view/View;");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return new View(SafeDK.getInstance().getApplicationContext());
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/InstreamVideoAdView;->c(Lcom/facebook/ads/InstreamVideoAdView;)Landroid/view/View;");
        View viewSafedk_InstreamVideoAdView_c_ec4f93ca8d69d8c8ab5096de6b138bd9 = safedk_InstreamVideoAdView_c_ec4f93ca8d69d8c8ab5096de6b138bd9(instreamVideoAdView);
        startTimeStats.stopMeasure("Lcom/facebook/ads/InstreamVideoAdView;->c(Lcom/facebook/ads/InstreamVideoAdView;)Landroid/view/View;");
        return viewSafedk_InstreamVideoAdView_c_ec4f93ca8d69d8c8ab5096de6b138bd9;
    }

    static /* synthetic */ Context d(InstreamVideoAdView instreamVideoAdView) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/InstreamVideoAdView;->d(Lcom/facebook/ads/InstreamVideoAdView;)Landroid/content/Context;");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return (Context) DexBridge.generateEmptyObject("Landroid/content/Context;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/InstreamVideoAdView;->d(Lcom/facebook/ads/InstreamVideoAdView;)Landroid/content/Context;");
        Context contextSafedk_InstreamVideoAdView_d_e595cbd08b278eefa2d671ec45daa2cf = safedk_InstreamVideoAdView_d_e595cbd08b278eefa2d671ec45daa2cf(instreamVideoAdView);
        startTimeStats.stopMeasure("Lcom/facebook/ads/InstreamVideoAdView;->d(Lcom/facebook/ads/InstreamVideoAdView;)Landroid/content/Context;");
        return contextSafedk_InstreamVideoAdView_d_e595cbd08b278eefa2d671ec45daa2cf;
    }

    static /* synthetic */ String e(InstreamVideoAdView instreamVideoAdView) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/InstreamVideoAdView;->e(Lcom/facebook/ads/InstreamVideoAdView;)Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/InstreamVideoAdView;->e(Lcom/facebook/ads/InstreamVideoAdView;)Ljava/lang/String;");
        String strSafedk_InstreamVideoAdView_e_a08aedf443d7992ea406ffba715b2f63 = safedk_InstreamVideoAdView_e_a08aedf443d7992ea406ffba715b2f63(instreamVideoAdView);
        startTimeStats.stopMeasure("Lcom/facebook/ads/InstreamVideoAdView;->e(Lcom/facebook/ads/InstreamVideoAdView;)Ljava/lang/String;");
        return strSafedk_InstreamVideoAdView_e_a08aedf443d7992ea406ffba715b2f63;
    }

    static /* synthetic */ c f(InstreamVideoAdView instreamVideoAdView) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/InstreamVideoAdView;->f(Lcom/facebook/ads/InstreamVideoAdView;)Lcom/facebook/ads/internal/view/c/c;");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return (c) DexBridge.generateEmptyObject("Lcom/facebook/ads/internal/view/c/c;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/InstreamVideoAdView;->f(Lcom/facebook/ads/InstreamVideoAdView;)Lcom/facebook/ads/internal/view/c/c;");
        c cVarSafedk_InstreamVideoAdView_f_46f3e49010d0c21ebec781b61e80bed2 = safedk_InstreamVideoAdView_f_46f3e49010d0c21ebec781b61e80bed2(instreamVideoAdView);
        startTimeStats.stopMeasure("Lcom/facebook/ads/InstreamVideoAdView;->f(Lcom/facebook/ads/InstreamVideoAdView;)Lcom/facebook/ads/internal/view/c/c;");
        return cVarSafedk_InstreamVideoAdView_f_46f3e49010d0c21ebec781b61e80bed2;
    }

    private d getController() {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/InstreamVideoAdView;->getController()Lcom/facebook/ads/internal/b/d;");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return (d) DexBridge.generateEmptyObject("Lcom/facebook/ads/internal/b/d;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/InstreamVideoAdView;->getController()Lcom/facebook/ads/internal/b/d;");
        d dVarSafedk_InstreamVideoAdView_getController_66d827b533375db16abf9ac40fe3eb80 = safedk_InstreamVideoAdView_getController_66d827b533375db16abf9ac40fe3eb80();
        startTimeStats.stopMeasure("Lcom/facebook/ads/InstreamVideoAdView;->getController()Lcom/facebook/ads/internal/b/d;");
        return dVarSafedk_InstreamVideoAdView_getController_66d827b533375db16abf9ac40fe3eb80;
    }

    public static EnumSet safedk_EnumSet_of_f9bc8673cfca143c1e99b27f110d6954(Enum p0) {
        Logger.d("SafeDK-Special|SafeDK: Call> Ljava/util/EnumSet;->of(Ljava/lang/Enum;)Ljava/util/EnumSet;");
        return p0 == null ? (EnumSet) DexBridge.generateEmptyObject("Ljava/util/EnumSet;") : EnumSet.of(p0);
    }

    static c safedk_InstreamVideoAdView_a_44e7404670da5115c7fb64cd9efbcac8(InstreamVideoAdView p0, c p1) {
        p0.j = p1;
        return p1;
    }

    static InstreamVideoAdListener safedk_InstreamVideoAdView_a_49ba73cee0afd55fafbe87d0369b0d35(InstreamVideoAdView p0) {
        return p0.g;
    }

    static boolean safedk_InstreamVideoAdView_a_5de663cec999b7fe0fb2e0ec64eac776(InstreamVideoAdView p0, boolean p1) {
        p0.f = p1;
        return p1;
    }

    static View safedk_InstreamVideoAdView_a_647e3b2f7755d4e84d195f604e5c3a2c(InstreamVideoAdView p0, View p1) {
        p0.h = p1;
        return p1;
    }

    private void safedk_InstreamVideoAdView_a_95904ddc9baa5e5704c275ca7bb7e3a2(String p0) {
        if (this.i == null) {
            this.d.b(p0);
        } else {
            this.e = (f) new com.facebook.ads.internal.adapters.d().a(AdPlacementType.INSTREAM);
            this.e.a(getContext(), new a() { // from class: com.facebook.ads.InstreamVideoAdView.2
                @Override // com.facebook.ads.a.a
                public void a(n nVar) {
                    InstreamVideoAdView.a(InstreamVideoAdView.this, true);
                    if (InstreamVideoAdView.a(InstreamVideoAdView.this) == null) {
                        return;
                    }
                    InstreamVideoAdView.a(InstreamVideoAdView.this).onAdLoaded(InstreamVideoAdView.this);
                }

                @Override // com.facebook.ads.a.a
                public void a(n nVar, View view) {
                    if (view == null) {
                        throw new IllegalStateException("Cannot present null view");
                    }
                    InstreamVideoAdView.a(InstreamVideoAdView.this, view);
                    InstreamVideoAdView.this.removeAllViews();
                    InstreamVideoAdView.c(InstreamVideoAdView.this).setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
                    InstreamVideoAdView instreamVideoAdView = InstreamVideoAdView.this;
                    View viewC = InstreamVideoAdView.c(InstreamVideoAdView.this);
                    if (viewC != null) {
                        instreamVideoAdView.addView(viewC);
                    }
                }

                @Override // com.facebook.ads.a.a
                public void a(n nVar, AdError adError) {
                    if (InstreamVideoAdView.a(InstreamVideoAdView.this) == null) {
                        return;
                    }
                    InstreamVideoAdView.a(InstreamVideoAdView.this).onError(InstreamVideoAdView.this, adError);
                }

                @Override // com.facebook.ads.a.a
                public void b(n nVar) {
                    if (InstreamVideoAdView.a(InstreamVideoAdView.this) == null) {
                        return;
                    }
                    InstreamVideoAdView.a(InstreamVideoAdView.this).onAdClicked(InstreamVideoAdView.this);
                }

                @Override // com.facebook.ads.a.a
                public void c(n nVar) {
                }

                @Override // com.facebook.ads.a.a
                public void d(n nVar) {
                    if (InstreamVideoAdView.a(InstreamVideoAdView.this) == null) {
                        return;
                    }
                    InstreamVideoAdView.a(InstreamVideoAdView.this).onAdVideoComplete(InstreamVideoAdView.this);
                }
            }, this.d.g, this.i.getBundle("adapter"), safedk_EnumSet_of_f9bc8673cfca143c1e99b27f110d6954(CacheFlag.NONE));
        }
    }

    static d safedk_InstreamVideoAdView_b_4daddc033a31b67da17a3addaec2d6cf(InstreamVideoAdView p0) {
        return p0.d;
    }

    static View safedk_InstreamVideoAdView_c_ec4f93ca8d69d8c8ab5096de6b138bd9(InstreamVideoAdView p0) {
        return p0.h;
    }

    static Context safedk_InstreamVideoAdView_d_e595cbd08b278eefa2d671ec45daa2cf(InstreamVideoAdView p0) {
        return p0.a;
    }

    static String safedk_InstreamVideoAdView_e_a08aedf443d7992ea406ffba715b2f63(InstreamVideoAdView p0) {
        return p0.b;
    }

    static c safedk_InstreamVideoAdView_f_46f3e49010d0c21ebec781b61e80bed2(InstreamVideoAdView p0) {
        return p0.j;
    }

    private d safedk_InstreamVideoAdView_getController_66d827b533375db16abf9ac40fe3eb80() {
        this.d = new d(getContext(), new com.facebook.ads.internal.b.a(this.b, e.n, AdPlacementType.INSTREAM, this.c.toInternalAdSize(), 1));
        this.d.a(new com.facebook.ads.internal.adapters.a() { // from class: com.facebook.ads.InstreamVideoAdView.1
            @Override // com.facebook.ads.internal.adapters.a
            public void a() {
                if (InstreamVideoAdView.a(InstreamVideoAdView.this) == null) {
                    return;
                }
                InstreamVideoAdView.a(InstreamVideoAdView.this).onAdClicked(InstreamVideoAdView.this);
            }

            @Override // com.facebook.ads.internal.adapters.a
            public void a(View view) {
                if (view == null) {
                    throw new IllegalStateException("Cannot present null view");
                }
                InstreamVideoAdView.a(InstreamVideoAdView.this, view);
                InstreamVideoAdView.this.removeAllViews();
                InstreamVideoAdView.c(InstreamVideoAdView.this).setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
                InstreamVideoAdView instreamVideoAdView = InstreamVideoAdView.this;
                View viewC = InstreamVideoAdView.c(InstreamVideoAdView.this);
                if (viewC != null) {
                    instreamVideoAdView.addView(viewC);
                }
                if (com.facebook.ads.internal.r.a.b(InstreamVideoAdView.d(InstreamVideoAdView.this))) {
                    InstreamVideoAdView.a(InstreamVideoAdView.this, new c());
                    InstreamVideoAdView.f(InstreamVideoAdView.this).a(InstreamVideoAdView.e(InstreamVideoAdView.this));
                    InstreamVideoAdView.f(InstreamVideoAdView.this).b(InstreamVideoAdView.d(InstreamVideoAdView.this).getPackageName());
                    if (InstreamVideoAdView.b(InstreamVideoAdView.this).b() != null) {
                        InstreamVideoAdView.f(InstreamVideoAdView.this).a(InstreamVideoAdView.b(InstreamVideoAdView.this).b().a());
                    }
                    InstreamVideoAdView.c(InstreamVideoAdView.this).getOverlay().add(InstreamVideoAdView.f(InstreamVideoAdView.this));
                    InstreamVideoAdView.c(InstreamVideoAdView.this).setOnLongClickListener(new View.OnLongClickListener() { // from class: com.facebook.ads.InstreamVideoAdView.1.1
                        @Override // android.view.View.OnLongClickListener
                        public boolean onLongClick(View view2) {
                            if (InstreamVideoAdView.c(InstreamVideoAdView.this) == null || InstreamVideoAdView.f(InstreamVideoAdView.this) == null) {
                                return false;
                            }
                            InstreamVideoAdView.f(InstreamVideoAdView.this).setBounds(0, 0, InstreamVideoAdView.c(InstreamVideoAdView.this).getWidth(), InstreamVideoAdView.c(InstreamVideoAdView.this).getHeight());
                            InstreamVideoAdView.f(InstreamVideoAdView.this).a(InstreamVideoAdView.f(InstreamVideoAdView.this).a() ? false : true);
                            return true;
                        }
                    });
                }
            }

            @Override // com.facebook.ads.internal.adapters.a
            public void a(AdAdapter adAdapter) {
                if (InstreamVideoAdView.b(InstreamVideoAdView.this) == null) {
                    return;
                }
                InstreamVideoAdView.a(InstreamVideoAdView.this, true);
                if (InstreamVideoAdView.a(InstreamVideoAdView.this) != null) {
                    InstreamVideoAdView.a(InstreamVideoAdView.this).onAdLoaded(InstreamVideoAdView.this);
                }
            }

            @Override // com.facebook.ads.internal.adapters.a
            public void a(com.facebook.ads.internal.protocol.a aVar) {
                if (InstreamVideoAdView.a(InstreamVideoAdView.this) == null) {
                    return;
                }
                InstreamVideoAdView.a(InstreamVideoAdView.this).onError(InstreamVideoAdView.this, AdError.getAdErrorFromWrapper(aVar));
            }

            @Override // com.facebook.ads.internal.adapters.a
            public void b() {
                if (InstreamVideoAdView.a(InstreamVideoAdView.this) == null) {
                    return;
                }
                InstreamVideoAdView.a(InstreamVideoAdView.this).onLoggingImpression(InstreamVideoAdView.this);
            }

            @Override // com.facebook.ads.internal.adapters.a
            public void c() {
                if (InstreamVideoAdView.a(InstreamVideoAdView.this) == null) {
                    return;
                }
                InstreamVideoAdView.a(InstreamVideoAdView.this).onAdVideoComplete(InstreamVideoAdView.this);
            }
        });
        return this.d;
    }

    @Override // com.facebook.ads.Ad
    public void destroy() {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/InstreamVideoAdView;->destroy()V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/InstreamVideoAdView;->destroy()V");
            safedk_InstreamVideoAdView_destroy_c8c06cbb0b32430a0278b0f043bc2bed();
            startTimeStats.stopMeasure("Lcom/facebook/ads/InstreamVideoAdView;->destroy()V");
        }
    }

    @Override // com.facebook.ads.Ad
    public String getPlacementId() {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/InstreamVideoAdView;->getPlacementId()Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/InstreamVideoAdView;->getPlacementId()Ljava/lang/String;");
        String strSafedk_InstreamVideoAdView_getPlacementId_10dbb80267bb94d4724028aa3d33b967 = safedk_InstreamVideoAdView_getPlacementId_10dbb80267bb94d4724028aa3d33b967();
        startTimeStats.stopMeasure("Lcom/facebook/ads/InstreamVideoAdView;->getPlacementId()Ljava/lang/String;");
        return strSafedk_InstreamVideoAdView_getPlacementId_10dbb80267bb94d4724028aa3d33b967;
    }

    public Bundle getSaveInstanceState() {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/InstreamVideoAdView;->getSaveInstanceState()Landroid/os/Bundle;");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return (Bundle) DexBridge.generateEmptyObject("Landroid/os/Bundle;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/InstreamVideoAdView;->getSaveInstanceState()Landroid/os/Bundle;");
        Bundle bundleSafedk_InstreamVideoAdView_getSaveInstanceState_7ab765790d2af5b024979357f7fe54d2 = safedk_InstreamVideoAdView_getSaveInstanceState_7ab765790d2af5b024979357f7fe54d2();
        startTimeStats.stopMeasure("Lcom/facebook/ads/InstreamVideoAdView;->getSaveInstanceState()Landroid/os/Bundle;");
        return bundleSafedk_InstreamVideoAdView_getSaveInstanceState_7ab765790d2af5b024979357f7fe54d2;
    }

    @Override // com.facebook.ads.Ad
    public boolean isAdInvalidated() {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/InstreamVideoAdView;->isAdInvalidated()Z");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/InstreamVideoAdView;->isAdInvalidated()Z");
        boolean zSafedk_InstreamVideoAdView_isAdInvalidated_2e6ee378c0f1897bd9042fcd4def76c6 = safedk_InstreamVideoAdView_isAdInvalidated_2e6ee378c0f1897bd9042fcd4def76c6();
        startTimeStats.stopMeasure("Lcom/facebook/ads/InstreamVideoAdView;->isAdInvalidated()Z");
        return zSafedk_InstreamVideoAdView_isAdInvalidated_2e6ee378c0f1897bd9042fcd4def76c6;
    }

    public boolean isAdLoaded() {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/InstreamVideoAdView;->isAdLoaded()Z");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/InstreamVideoAdView;->isAdLoaded()Z");
        boolean zSafedk_InstreamVideoAdView_isAdLoaded_3f626d9b49eee215e9dda96715fc0c28 = safedk_InstreamVideoAdView_isAdLoaded_3f626d9b49eee215e9dda96715fc0c28();
        startTimeStats.stopMeasure("Lcom/facebook/ads/InstreamVideoAdView;->isAdLoaded()Z");
        return zSafedk_InstreamVideoAdView_isAdLoaded_3f626d9b49eee215e9dda96715fc0c28;
    }

    @Override // com.facebook.ads.Ad
    public void loadAd() {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/InstreamVideoAdView;->loadAd()V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/InstreamVideoAdView;->loadAd()V");
            safedk_InstreamVideoAdView_loadAd_3963fd53972b9f75a29187faf2bbe79a();
            startTimeStats.stopMeasure("Lcom/facebook/ads/InstreamVideoAdView;->loadAd()V");
        }
    }

    @Override // com.facebook.ads.Ad
    public void loadAdFromBid(String str) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/InstreamVideoAdView;->loadAdFromBid(Ljava/lang/String;)V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/InstreamVideoAdView;->loadAdFromBid(Ljava/lang/String;)V");
            safedk_InstreamVideoAdView_loadAdFromBid_204c7906818d8555a9512566386d3e33(str);
            startTimeStats.stopMeasure("Lcom/facebook/ads/InstreamVideoAdView;->loadAdFromBid(Ljava/lang/String;)V");
        }
    }

    @Override // android.widget.RelativeLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        } else {
            setMeasuredDimension(0, 0);
        }
    }

    public void safedk_InstreamVideoAdView_destroy_c8c06cbb0b32430a0278b0f043bc2bed() {
        if (this.j != null && com.facebook.ads.internal.r.a.b(this.a)) {
            this.j.b();
            if (this.h != null) {
                this.h.getOverlay().remove(this.j);
            }
        }
        if (this.d != null) {
            this.d.a(true);
            this.d = null;
            this.d = getController();
            this.e = null;
            this.f = false;
            removeAllViews();
        }
    }

    public String safedk_InstreamVideoAdView_getPlacementId_10dbb80267bb94d4724028aa3d33b967() {
        return this.b;
    }

    public Bundle safedk_InstreamVideoAdView_getSaveInstanceState_7ab765790d2af5b024979357f7fe54d2() {
        Bundle bundleG;
        r rVar = this.e != null ? this.e : (n) this.d.f;
        if (rVar != null && (bundleG = rVar.g()) != null) {
            Bundle bundle = new Bundle();
            bundle.putBundle("adapter", bundleG);
            bundle.putString("placementID", this.b);
            bundle.putSerializable("adSize", this.c);
            return bundle;
        }
        return null;
    }

    public boolean safedk_InstreamVideoAdView_isAdInvalidated_2e6ee378c0f1897bd9042fcd4def76c6() {
        return this.d == null || this.d.g();
    }

    public boolean safedk_InstreamVideoAdView_isAdLoaded_3f626d9b49eee215e9dda96715fc0c28() {
        return this.f;
    }

    public void safedk_InstreamVideoAdView_loadAdFromBid_204c7906818d8555a9512566386d3e33(String p0) {
        a(p0);
    }

    public void safedk_InstreamVideoAdView_loadAd_3963fd53972b9f75a29187faf2bbe79a() {
        a((String) null);
    }

    public void safedk_InstreamVideoAdView_setAdListener_f5c6dd7459bb6b72a84021ace5e2811f(InstreamVideoAdListener p0) {
        this.g = p0;
    }

    public boolean safedk_InstreamVideoAdView_show_b32710503a3ed1f3c0b92f4b40d31ffd() {
        if (!this.f || (this.d == null && this.e == null)) {
            if (this.g == null) {
                return false;
            }
            this.g.onError(this, AdError.SHOW_CALLED_BEFORE_LOAD_ERROR);
            return false;
        }
        if (this.e != null) {
            this.e.e();
        } else {
            this.d.e();
        }
        this.f = false;
        return true;
    }

    public void setAdListener(InstreamVideoAdListener instreamVideoAdListener) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/InstreamVideoAdView;->setAdListener(Lcom/facebook/ads/InstreamVideoAdListener;)V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/InstreamVideoAdView;->setAdListener(Lcom/facebook/ads/InstreamVideoAdListener;)V");
            safedk_InstreamVideoAdView_setAdListener_f5c6dd7459bb6b72a84021ace5e2811f(instreamVideoAdListener);
            startTimeStats.stopMeasure("Lcom/facebook/ads/InstreamVideoAdView;->setAdListener(Lcom/facebook/ads/InstreamVideoAdListener;)V");
        }
    }

    public boolean show() {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/InstreamVideoAdView;->show()Z");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/InstreamVideoAdView;->show()Z");
        boolean zSafedk_InstreamVideoAdView_show_b32710503a3ed1f3c0b92f4b40d31ffd = safedk_InstreamVideoAdView_show_b32710503a3ed1f3c0b92f4b40d31ffd();
        startTimeStats.stopMeasure("Lcom/facebook/ads/InstreamVideoAdView;->show()Z");
        return zSafedk_InstreamVideoAdView_show_b32710503a3ed1f3c0b92f4b40d31ffd;
    }
}
