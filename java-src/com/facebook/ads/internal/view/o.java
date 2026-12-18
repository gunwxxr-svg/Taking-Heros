package com.facebook.ads.internal.view;

import android.content.Context;
import android.content.res.Configuration;
import android.os.Build;
import android.support.annotation.Nullable;
import android.support.annotation.RequiresApi;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.RelativeLayout;
import com.facebook.ads.AudienceNetworkActivity;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public abstract class o extends RelativeLayout implements a {
    protected final com.facebook.ads.internal.s.c a;
    protected final i b;
    protected com.facebook.ads.internal.adapters.b.b c;
    private final a.InterfaceC0055a d;
    private final com.facebook.ads.internal.w.b.t e;
    private String f;

    /* JADX WARN: Illegal instructions before constructor call */
    protected o(Context context, com.facebook.ads.internal.s.c cVar, a.InterfaceC0055a interfaceC0055a) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/o;-><init>(Landroid/content/Context;Lcom/facebook/ads/internal/s/c;Lcom/facebook/ads/internal/view/a$a;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, cVar, interfaceC0055a, startTimeStats);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/o;-><init>(Landroid/content/Context;Lcom/facebook/ads/internal/s/c;Lcom/facebook/ads/internal/view/a$a;)V");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private o(Context p1, com.facebook.ads.internal.s.c p2, a.InterfaceC0055a p3, StartTimeStats p4) {
        super(p1.getApplicationContext());
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/o;-><init>(Landroid/content/Context;Lcom/facebook/ads/internal/s/c;Lcom/facebook/ads/internal/view/a$a;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.facebook.ads|Lcom/facebook/ads/internal/view/o;-><init>(Landroid/content/Context;Lcom/facebook/ads/internal/s/c;Lcom/facebook/ads/internal/view/a$a;)V")) {
            return;
        }
        super(p1.getApplicationContext());
        this.a = p2;
        this.d = p3;
        this.b = new i(getContext(), getAudienceNetworkListener(), i.a.a);
        this.e = new com.facebook.ads.internal.w.b.t(this);
    }

    private void a() {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/o;->a()V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/o;->a()V");
            safedk_o_a_d18a710ae1cf6867f061061becae997b();
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/o;->a()V");
        }
    }

    private void safedk_o_a_d18a710ae1cf6867f061061becae997b() {
        removeAllViews();
        com.facebook.ads.internal.w.b.x.b(this);
    }

    protected void a(View view, boolean z, int i) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/o;->a(Landroid/view/View;ZI)V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/o;->a(Landroid/view/View;ZI)V");
            safedk_o_a_4c21f60ce7a69706aeed882829ab27ed(view, z, i);
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/o;->a(Landroid/view/View;ZI)V");
        }
    }

    public void a(AudienceNetworkActivity audienceNetworkActivity, com.facebook.ads.internal.adapters.b.k kVar) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/o;->a(Lcom/facebook/ads/AudienceNetworkActivity;Lcom/facebook/ads/internal/adapters/b/k;)V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/o;->a(Lcom/facebook/ads/AudienceNetworkActivity;Lcom/facebook/ads/internal/adapters/b/k;)V");
            safedk_o_a_48f72ff9d45b3a77dccf580effba4a66(audienceNetworkActivity, kVar);
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/o;->a(Lcom/facebook/ads/AudienceNetworkActivity;Lcom/facebook/ads/internal/adapters/b/k;)V");
        }
    }

    protected void a(com.facebook.ads.internal.view.component.a.c cVar, @Nullable com.facebook.ads.internal.view.component.a.l lVar, @Nullable u.a aVar, int i, int i2, boolean z, int i3) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/o;->a(Lcom/facebook/ads/internal/view/component/a/c;Lcom/facebook/ads/internal/view/component/a/l;Lcom/facebook/ads/internal/view/u$a;IIZI)V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/o;->a(Lcom/facebook/ads/internal/view/component/a/c;Lcom/facebook/ads/internal/view/component/a/l;Lcom/facebook/ads/internal/view/u$a;IIZI)V");
            safedk_o_a_e1c8fa44f836ec90a74c881890e483b4(cVar, lVar, aVar, i, i2, z, i3);
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/o;->a(Lcom/facebook/ads/internal/view/component/a/c;Lcom/facebook/ads/internal/view/component/a/l;Lcom/facebook/ads/internal/view/u$a;IIZI)V");
        }
    }

    protected final void a(Map<String, String> map) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/o;->a(Ljava/util/Map;)V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/o;->a(Ljava/util/Map;)V");
            safedk_o_a_d00a1f0a702ae2a264317dc3803f2c84(map);
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/o;->a(Ljava/util/Map;)V");
        }
    }

    protected com.facebook.ads.internal.s.c getAdEventManager() {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/o;->getAdEventManager()Lcom/facebook/ads/internal/s/c;");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/o;->getAdEventManager()Lcom/facebook/ads/internal/s/c;");
        com.facebook.ads.internal.s.c cVarSafedk_o_getAdEventManager_deddbe2fdc5f7515873eb68df9ee836c = safedk_o_getAdEventManager_deddbe2fdc5f7515873eb68df9ee836c();
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/o;->getAdEventManager()Lcom/facebook/ads/internal/s/c;");
        return cVarSafedk_o_getAdEventManager_deddbe2fdc5f7515873eb68df9ee836c;
    }

    protected a.InterfaceC0055a getAudienceNetworkListener() {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/o;->getAudienceNetworkListener()Lcom/facebook/ads/internal/view/a$a;");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/o;->getAudienceNetworkListener()Lcom/facebook/ads/internal/view/a$a;");
        a.InterfaceC0055a interfaceC0055aSafedk_o_getAudienceNetworkListener_3a7cee7a7306ecb2dcd46afea27c68ae = safedk_o_getAudienceNetworkListener_3a7cee7a7306ecb2dcd46afea27c68ae();
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/o;->getAudienceNetworkListener()Lcom/facebook/ads/internal/view/a$a;");
        return interfaceC0055aSafedk_o_getAudienceNetworkListener_3a7cee7a7306ecb2dcd46afea27c68ae;
    }

    @Override // android.view.View
    protected void onConfigurationChanged(Configuration configuration) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/o;->onConfigurationChanged(Landroid/content/res/Configuration;)V");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            super.onConfigurationChanged(configuration);
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/o;->onConfigurationChanged(Landroid/content/res/Configuration;)V");
        safedk_o_onConfigurationChanged_db4725bd140abb92625f83383761250c(configuration);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/o;->onConfigurationChanged(Landroid/content/res/Configuration;)V");
    }

    public void onDestroy() {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/o;->onDestroy()V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/o;->onDestroy()V");
            safedk_o_onDestroy_080de703790185ada3c4e9aad6c96f42();
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/o;->onDestroy()V");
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

    public void safedk_o_a_48f72ff9d45b3a77dccf580effba4a66(final AudienceNetworkActivity p0, com.facebook.ads.internal.adapters.b.k p1) {
        this.e.a(p0.getWindow());
        this.c = p1.b();
        this.f = p1.i();
        this.b.a(p1.a(), p1.c(), p1.d().get(0).c().c());
        this.b.setToolbarListener(new i.b() { // from class: com.facebook.ads.internal.view.o.1
            @Override // com.facebook.ads.internal.view.i.b
            public void a() {
                p0.finish();
            }
        });
        if (com.facebook.ads.internal.f.a.a(getContext(), true)) {
            this.b.a(p1.a(), p1.c());
        }
    }

    protected void safedk_o_a_4c21f60ce7a69706aeed882829ab27ed(View p0, boolean p1, int p2) {
        this.e.a(com.facebook.ads.internal.w.b.t.a.a);
        a();
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
        layoutParams.setMargins(0, p1 ? 0 : i.a, 0, 0);
        if (p0 != null) {
            addView(p0, layoutParams);
        }
        com.facebook.ads.internal.adapters.b.h hVarA = p2 == 1 ? this.c.a() : this.c.b();
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-1, i.a);
        layoutParams2.addRule(10);
        this.b.a(hVarA, p1);
        View view = this.b;
        if (view != null) {
            addView(view, layoutParams2);
        }
        com.facebook.ads.internal.w.b.x.a((View) this, hVarA.d(p1));
        if (this.d != null) {
            this.d.a(this, 0);
            if (!p1 || Build.VERSION.SDK_INT < 19) {
                return;
            }
            this.e.a(com.facebook.ads.internal.w.b.t.a.b);
        }
    }

    protected void safedk_o_a_d00a1f0a702ae2a264317dc3803f2c84(Map<String, String> map) {
        if (this.f == null) {
            return;
        }
        map.put("extra_hints", this.f);
    }

    protected void safedk_o_a_e1c8fa44f836ec90a74c881890e483b4(com.facebook.ads.internal.view.component.a.c p0, com.facebook.ads.internal.view.component.a.l p1, u.a p2, int p3, int p4, boolean p5, int p6) {
        a(p0, p5, p6);
        if (p1 != null) {
            this.b.setPageDetailsVisibility(4);
            this.e.a(com.facebook.ads.internal.w.b.t.a.a);
            if (p6 == 1) {
                u uVar = new u(getContext(), p1, p3 - i.a, 0);
                if (uVar != null) {
                    addView(uVar);
                }
                if (p2 != null) {
                    uVar.setDragListener(p2);
                    return;
                }
                return;
            }
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(p4, -1);
            RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(com.facebook.ads.internal.w.b.x.a.widthPixels - p4, i.a);
            layoutParams2.addRule(10);
            this.b.setLayoutParams(layoutParams2);
            layoutParams.addRule(11);
            if (p1 != null) {
                p0.addView(p1, layoutParams);
            }
        }
    }

    protected com.facebook.ads.internal.s.c safedk_o_getAdEventManager_deddbe2fdc5f7515873eb68df9ee836c() {
        return this.a;
    }

    protected a.InterfaceC0055a safedk_o_getAudienceNetworkListener_3a7cee7a7306ecb2dcd46afea27c68ae() {
        return this.d;
    }

    protected void safedk_o_onConfigurationChanged_db4725bd140abb92625f83383761250c(Configuration p0) {
        this.b.d();
        super.onConfigurationChanged(p0);
        final ViewTreeObserver viewTreeObserver = getViewTreeObserver();
        viewTreeObserver.addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.facebook.ads.internal.view.o.2
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            @RequiresApi(api = 16)
            public void onGlobalLayout() {
                o.this.b.e();
                if (Build.VERSION.SDK_INT < 16) {
                    viewTreeObserver.removeGlobalOnLayoutListener(this);
                } else {
                    viewTreeObserver.removeOnGlobalLayoutListener(this);
                }
            }
        });
    }

    public void safedk_o_onDestroy_080de703790185ada3c4e9aad6c96f42() {
        this.e.a();
        this.b.setToolbarListener(null);
        a();
    }

    public void safedk_o_setListener_70311f991880ef64df8f583414627868(a.InterfaceC0055a p0) {
    }

    @Override // com.facebook.ads.internal.view.a
    public void setListener(a.InterfaceC0055a interfaceC0055a) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/o;->setListener(Lcom/facebook/ads/internal/view/a$a;)V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/o;->setListener(Lcom/facebook/ads/internal/view/a$a;)V");
            safedk_o_setListener_70311f991880ef64df8f583414627868(interfaceC0055a);
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/o;->setListener(Lcom/facebook/ads/internal/view/a$a;)V");
        }
    }
}
