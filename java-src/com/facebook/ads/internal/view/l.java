package com.facebook.ads.internal.view;

import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.support.annotation.Nullable;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.widget.ImageView;
import com.facebook.ads.AudienceNetworkActivity;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.util.HashMap;

/* JADX INFO: loaded from: classes4.dex */
public class l extends o {
    private final com.facebook.ads.internal.adapters.b.k d;
    private final com.facebook.ads.internal.x.a e;
    private final com.facebook.ads.internal.w.b.w f;
    private final com.facebook.ads.internal.x.a.AbstractC0070a g;

    @Nullable
    private com.facebook.ads.internal.view.component.a.l h;
    private boolean i;

    /* JADX WARN: Illegal instructions before constructor call */
    public l(Context context, com.facebook.ads.internal.adapters.b.k kVar, com.facebook.ads.internal.s.c cVar, a.InterfaceC0055a interfaceC0055a) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/l;-><init>(Landroid/content/Context;Lcom/facebook/ads/internal/adapters/b/k;Lcom/facebook/ads/internal/s/c;Lcom/facebook/ads/internal/view/a$a;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, kVar, cVar, interfaceC0055a, startTimeStats);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/l;-><init>(Landroid/content/Context;Lcom/facebook/ads/internal/adapters/b/k;Lcom/facebook/ads/internal/s/c;Lcom/facebook/ads/internal/view/a$a;)V");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private l(Context p1, com.facebook.ads.internal.adapters.b.k p2, com.facebook.ads.internal.s.c p3, a.InterfaceC0055a p4, StartTimeStats p5) {
        super(p1, p3, p4);
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/l;-><init>(Landroid/content/Context;Lcom/facebook/ads/internal/adapters/b/k;Lcom/facebook/ads/internal/s/c;Lcom/facebook/ads/internal/view/a$a;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.facebook.ads|Lcom/facebook/ads/internal/view/l;-><init>(Landroid/content/Context;Lcom/facebook/ads/internal/adapters/b/k;Lcom/facebook/ads/internal/s/c;Lcom/facebook/ads/internal/view/a$a;)V")) {
            return;
        }
        super(p1, p3, p4);
        this.f = new com.facebook.ads.internal.w.b.w();
        this.i = false;
        this.d = p2;
        this.g = new com.facebook.ads.internal.x.a.AbstractC0070a() { // from class: com.facebook.ads.internal.view.l.1
            @Override // com.facebook.ads.internal.x.a.AbstractC0070a
            public void a() {
                if (l.a(l.this).b()) {
                    return;
                }
                l.a(l.this).a();
                HashMap map = new HashMap();
                l.b(l.this).a(map);
                map.put("touch", com.facebook.ads.internal.w.b.k.a(l.a(l.this).e()));
                l.this.a(map);
                l.this.a.a(l.c(l.this).c(), map);
                if (l.this.getAudienceNetworkListener() != null) {
                    l.this.getAudienceNetworkListener().a("com.facebook.ads.interstitial.impression.logged");
                }
            }
        };
        this.e = new com.facebook.ads.internal.x.a(this, 100, this.g);
        this.e.a(p2.f());
    }

    static /* synthetic */ com.facebook.ads.internal.w.b.w a(l lVar) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/l;->a(Lcom/facebook/ads/internal/view/l;)Lcom/facebook/ads/internal/w/b/w;");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/l;->a(Lcom/facebook/ads/internal/view/l;)Lcom/facebook/ads/internal/w/b/w;");
        com.facebook.ads.internal.w.b.w wVarSafedk_l_a_0e00cb604390d20aa1344f4df08dd588 = safedk_l_a_0e00cb604390d20aa1344f4df08dd588(lVar);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/l;->a(Lcom/facebook/ads/internal/view/l;)Lcom/facebook/ads/internal/w/b/w;");
        return wVarSafedk_l_a_0e00cb604390d20aa1344f4df08dd588;
    }

    static /* synthetic */ com.facebook.ads.internal.x.a b(l lVar) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/l;->b(Lcom/facebook/ads/internal/view/l;)Lcom/facebook/ads/internal/x/a;");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/l;->b(Lcom/facebook/ads/internal/view/l;)Lcom/facebook/ads/internal/x/a;");
        com.facebook.ads.internal.x.a aVarSafedk_l_b_22567efbc4e98c738be44a9da6429c20 = safedk_l_b_22567efbc4e98c738be44a9da6429c20(lVar);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/l;->b(Lcom/facebook/ads/internal/view/l;)Lcom/facebook/ads/internal/x/a;");
        return aVarSafedk_l_b_22567efbc4e98c738be44a9da6429c20;
    }

    static /* synthetic */ com.facebook.ads.internal.adapters.b.k c(l lVar) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/l;->c(Lcom/facebook/ads/internal/view/l;)Lcom/facebook/ads/internal/adapters/b/k;");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/l;->c(Lcom/facebook/ads/internal/view/l;)Lcom/facebook/ads/internal/adapters/b/k;");
        com.facebook.ads.internal.adapters.b.k kVarSafedk_l_c_cbe23e8e730cd556d234e41f998fe967 = safedk_l_c_cbe23e8e730cd556d234e41f998fe967(lVar);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/l;->c(Lcom/facebook/ads/internal/view/l;)Lcom/facebook/ads/internal/adapters/b/k;");
        return kVarSafedk_l_c_cbe23e8e730cd556d234e41f998fe967;
    }

    static /* synthetic */ com.facebook.ads.internal.view.component.a.l d(l lVar) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/l;->d(Lcom/facebook/ads/internal/view/l;)Lcom/facebook/ads/internal/view/component/a/l;");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return (com.facebook.ads.internal.view.component.a.l) DexBridge.generateEmptyObject("Lcom/facebook/ads/internal/view/component/a/l;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/l;->d(Lcom/facebook/ads/internal/view/l;)Lcom/facebook/ads/internal/view/component/a/l;");
        com.facebook.ads.internal.view.component.a.l lVarSafedk_l_d_c7acb61c28398117f9c261909c66c83e = safedk_l_d_c7acb61c28398117f9c261909c66c83e(lVar);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/l;->d(Lcom/facebook/ads/internal/view/l;)Lcom/facebook/ads/internal/view/component/a/l;");
        return lVarSafedk_l_d_c7acb61c28398117f9c261909c66c83e;
    }

    static com.facebook.ads.internal.w.b.w safedk_l_a_0e00cb604390d20aa1344f4df08dd588(l p0) {
        return p0.f;
    }

    static com.facebook.ads.internal.x.a safedk_l_b_22567efbc4e98c738be44a9da6429c20(l p0) {
        return p0.e;
    }

    static com.facebook.ads.internal.adapters.b.k safedk_l_c_cbe23e8e730cd556d234e41f998fe967(l p0) {
        return p0.d;
    }

    static com.facebook.ads.internal.view.component.a.l safedk_l_d_c7acb61c28398117f9c261909c66c83e(l p0) {
        return p0.h;
    }

    private void safedk_l_setUpContent_80522ab8260352ae7df2de54fbc9f059(int p0) {
        com.facebook.ads.internal.adapters.b.l lVar = this.d.d().get(0);
        ImageView imageView = new ImageView(getContext());
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setAdjustViewBounds(true);
        com.facebook.ads.internal.view.c.d dVarA = new com.facebook.ads.internal.view.c.d(imageView).a(lVar.c().i(), lVar.c().h());
        dVarA.a(new com.facebook.ads.internal.view.c.e() { // from class: com.facebook.ads.internal.view.l.3
            @Override // com.facebook.ads.internal.view.c.e
            public void a(boolean z) {
                if (z) {
                    l.b(l.this).a();
                }
            }
        });
        dVarA.a(lVar.c().g());
        com.facebook.ads.internal.view.component.a.e eVarA = new com.facebook.ads.internal.view.component.a.e.a(getContext(), this.a, getAudienceNetworkListener(), this.d, imageView, this.e, this.f).a(i.a).b(p0).a();
        com.facebook.ads.internal.view.component.a.c cVarA = com.facebook.ads.internal.view.component.a.d.a(eVarA);
        this.h = com.facebook.ads.internal.view.component.a.g.a(eVarA, com.facebook.ads.internal.w.b.x.a.heightPixels - cVarA.getExactMediaHeightIfAvailable(), com.facebook.ads.internal.w.b.x.a.widthPixels - cVarA.getExactMediaWidthIfAvailable(), this.i);
        a(cVarA, this.h, this.h != null ? new u.a() { // from class: com.facebook.ads.internal.view.l.4
            @Override // com.facebook.ads.internal.view.u.a
            public void a() {
                l.d(l.this).b();
            }

            @Override // com.facebook.ads.internal.view.u.a
            public void b() {
                l.d(l.this).a();
            }
        } : null, cVarA.getExactMediaHeightIfAvailable(), com.facebook.ads.internal.w.b.x.a.widthPixels - cVarA.getExactMediaWidthIfAvailable(), cVarA.a(), p0);
    }

    private void setUpContent(int i) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/l;->setUpContent(I)V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/l;->setUpContent(I)V");
            safedk_l_setUpContent_80522ab8260352ae7df2de54fbc9f059(i);
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/l;->setUpContent(I)V");
        }
    }

    @Override // com.facebook.ads.internal.view.a
    public void a(Intent intent, Bundle bundle, AudienceNetworkActivity audienceNetworkActivity) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/l;->a(Landroid/content/Intent;Landroid/os/Bundle;Lcom/facebook/ads/AudienceNetworkActivity;)V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/l;->a(Landroid/content/Intent;Landroid/os/Bundle;Lcom/facebook/ads/AudienceNetworkActivity;)V");
            safedk_l_a_989057de05e2951d8b7bd983cd2526af(intent, bundle, audienceNetworkActivity);
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/l;->a(Landroid/content/Intent;Landroid/os/Bundle;Lcom/facebook/ads/AudienceNetworkActivity;)V");
        }
    }

    @Override // com.facebook.ads.internal.view.a
    public void a(Bundle bundle) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/l;->a(Landroid/os/Bundle;)V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/l;->a(Landroid/os/Bundle;)V");
            safedk_l_a_c71e1f2366ae4b26edddf4c14d1040af(bundle);
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/l;->a(Landroid/os/Bundle;)V");
        }
    }

    @Override // com.facebook.ads.internal.view.a
    public void a_(boolean z) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/l;->a_(Z)V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/l;->a_(Z)V");
            safedk_l_a__206c26f9e3e30db641a6cd2150f504b8(z);
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/l;->a_(Z)V");
        }
    }

    @Override // com.facebook.ads.internal.view.a
    public void b(boolean z) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/l;->b(Z)V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/l;->b(Z)V");
            safedk_l_b_b2970a50bd70e8e44a36f4b5a4c10d7a(z);
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/l;->b(Z)V");
        }
    }

    @Override // com.facebook.ads.internal.view.o, android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/l;->onConfigurationChanged(Landroid/content/res/Configuration;)V");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            super.onConfigurationChanged(configuration);
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/l;->onConfigurationChanged(Landroid/content/res/Configuration;)V");
        safedk_l_onConfigurationChanged_1388628699d3ca832811dc0397e3aaae(configuration);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/l;->onConfigurationChanged(Landroid/content/res/Configuration;)V");
    }

    @Override // com.facebook.ads.internal.view.o, com.facebook.ads.internal.view.a
    public void onDestroy() {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/l;->onDestroy()V");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            super.onDestroy();
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/l;->onDestroy()V");
        safedk_l_onDestroy_3a5802f7356dc09cc11db46c3d6a8304();
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/l;->onDestroy()V");
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/l;->onInterceptTouchEvent(Landroid/view/MotionEvent;)Z");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            super.onInterceptTouchEvent(motionEvent);
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/l;->onInterceptTouchEvent(Landroid/view/MotionEvent;)Z");
        boolean zSafedk_l_onInterceptTouchEvent_ed79ba65b6f3fb91ad6c4b23328b528f = safedk_l_onInterceptTouchEvent_ed79ba65b6f3fb91ad6c4b23328b528f(motionEvent);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/l;->onInterceptTouchEvent(Landroid/view/MotionEvent;)Z");
        return zSafedk_l_onInterceptTouchEvent_ed79ba65b6f3fb91ad6c4b23328b528f;
    }

    @Override // com.facebook.ads.internal.view.o, android.widget.RelativeLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        } else {
            setMeasuredDimension(0, 0);
        }
    }

    public void safedk_l_a_989057de05e2951d8b7bd983cd2526af(Intent p0, Bundle p1, AudienceNetworkActivity p2) {
        super.a(p2, this.d);
        p2.addBackButtonInterceptor(new AudienceNetworkActivity.BackButtonInterceptor() { // from class: com.facebook.ads.internal.view.l.2
            @Override // com.facebook.ads.AudienceNetworkActivity.BackButtonInterceptor
            public boolean interceptBackButton() {
                return l.d(l.this) != null && l.d(l.this).c();
            }
        });
        setUpContent(p2.getResources().getConfiguration().orientation);
    }

    public void safedk_l_a__206c26f9e3e30db641a6cd2150f504b8(boolean p0) {
        if (this.h != null) {
            this.h.e();
        }
    }

    public void safedk_l_a_c71e1f2366ae4b26edddf4c14d1040af(Bundle p0) {
    }

    public void safedk_l_b_b2970a50bd70e8e44a36f4b5a4c10d7a(boolean p0) {
        if (this.h != null) {
            this.h.f();
        }
    }

    public void safedk_l_onConfigurationChanged_1388628699d3ca832811dc0397e3aaae(Configuration p0) {
        removeAllViews();
        if (this.h != null) {
            com.facebook.ads.internal.w.b.x.b(this.h);
            this.i = this.h.d();
        }
        setUpContent(p0.orientation);
        super.onConfigurationChanged(p0);
    }

    public void safedk_l_onDestroy_3a5802f7356dc09cc11db46c3d6a8304() {
        if (this.d != null && !TextUtils.isEmpty(this.d.c())) {
            HashMap map = new HashMap();
            this.e.a(map);
            map.put("touch", com.facebook.ads.internal.w.b.k.a(this.f.e()));
            this.a.l(this.d.c(), map);
        }
        this.e.c();
        if (this.h != null) {
            this.h.g();
        }
        super.onDestroy();
    }

    public boolean safedk_l_onInterceptTouchEvent_ed79ba65b6f3fb91ad6c4b23328b528f(MotionEvent p0) {
        this.f.a(p0, this, this);
        return super.onInterceptTouchEvent(p0);
    }
}
