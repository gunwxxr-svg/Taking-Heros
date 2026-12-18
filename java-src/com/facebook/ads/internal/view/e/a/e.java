package com.facebook.ads.internal.view.e.a;

import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.support.annotation.Nullable;
import android.support.v7.widget.PagerSnapHelper;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.facebook.ads.AudienceNetworkActivity;
import com.facebook.ads.internal.adapters.b.l;
import com.facebook.ads.internal.view.o;
import com.facebook.ads.internal.w.b.k;
import com.facebook.ads.internal.w.b.w;
import com.facebook.ads.internal.w.b.x;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class e extends o {
    private static final int d = 0;
    private static final int e = 0;
    private static final int f = 0;
    private static final int g = 0;
    private static final int h = 0;
    private final w i;

    @Nullable
    private com.facebook.ads.internal.h.b j;

    @Nullable
    private LinearLayout k;
    private String l;
    private List<b> m;
    private a n;

    @Nullable
    private com.facebook.ads.internal.view.component.e o;

    @Nullable
    private com.facebook.ads.internal.view.d p;
    private com.facebook.ads.internal.x.a q;
    private com.facebook.ads.internal.x.a.AbstractC0070a r;
    private int s;
    private int t;

    static {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/e/a/e;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/e/a/e;-><clinit>()V");
            safedk_e_clinit_9683ecd9811cf8a71ceea7cbe9a3c48c();
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/e/a/e;-><clinit>()V");
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public e(Context context, com.facebook.ads.internal.s.c cVar, @Nullable com.facebook.ads.internal.h.b bVar, com.facebook.ads.internal.view.a.InterfaceC0055a interfaceC0055a) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/e/a/e;-><init>(Landroid/content/Context;Lcom/facebook/ads/internal/s/c;Lcom/facebook/ads/internal/h/b;Lcom/facebook/ads/internal/view/a$a;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, cVar, bVar, interfaceC0055a, startTimeStats);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/e/a/e;-><init>(Landroid/content/Context;Lcom/facebook/ads/internal/s/c;Lcom/facebook/ads/internal/h/b;Lcom/facebook/ads/internal/view/a$a;)V");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private e(Context p1, com.facebook.ads.internal.s.c p2, com.facebook.ads.internal.h.b p3, com.facebook.ads.internal.view.a.InterfaceC0055a p4, StartTimeStats p5) {
        super(p1, p2, p4);
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/e/a/e;-><init>(Landroid/content/Context;Lcom/facebook/ads/internal/s/c;Lcom/facebook/ads/internal/h/b;Lcom/facebook/ads/internal/view/a$a;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.facebook.ads|Lcom/facebook/ads/internal/view/e/a/e;-><init>(Landroid/content/Context;Lcom/facebook/ads/internal/s/c;Lcom/facebook/ads/internal/h/b;Lcom/facebook/ads/internal/view/a$a;)V")) {
            return;
        }
        super(p1, p2, p4);
        this.i = new w();
        this.j = p3;
    }

    static /* synthetic */ w a(e eVar) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/e/a/e;->a(Lcom/facebook/ads/internal/view/e/a/e;)Lcom/facebook/ads/internal/w/b/w;");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/e/a/e;->a(Lcom/facebook/ads/internal/view/e/a/e;)Lcom/facebook/ads/internal/w/b/w;");
        w wVarSafedk_e_a_6179134a34fbc761cf79fbe723be16f9 = safedk_e_a_6179134a34fbc761cf79fbe723be16f9(eVar);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/e/a/e;->a(Lcom/facebook/ads/internal/view/e/a/e;)Lcom/facebook/ads/internal/w/b/w;");
        return wVarSafedk_e_a_6179134a34fbc761cf79fbe723be16f9;
    }

    static /* synthetic */ void a(e eVar, Map map) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/e/a/e;->a(Lcom/facebook/ads/internal/view/e/a/e;Ljava/util/Map;)V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/e/a/e;->a(Lcom/facebook/ads/internal/view/e/a/e;Ljava/util/Map;)V");
            safedk_e_a_a3cbeb1118fd9f25f850b4a79b503d3a(eVar, map);
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/e/a/e;->a(Lcom/facebook/ads/internal/view/e/a/e;Ljava/util/Map;)V");
        }
    }

    static /* synthetic */ com.facebook.ads.internal.view.a.InterfaceC0055a b(e eVar) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/e/a/e;->b(Lcom/facebook/ads/internal/view/e/a/e;)Lcom/facebook/ads/internal/view/a$a;");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/e/a/e;->b(Lcom/facebook/ads/internal/view/e/a/e;)Lcom/facebook/ads/internal/view/a$a;");
        com.facebook.ads.internal.view.a.InterfaceC0055a interfaceC0055aSafedk_e_b_a4255c75f4fe400fa383bbed9b8c5018 = safedk_e_b_a4255c75f4fe400fa383bbed9b8c5018(eVar);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/e/a/e;->b(Lcom/facebook/ads/internal/view/e/a/e;)Lcom/facebook/ads/internal/view/a$a;");
        return interfaceC0055aSafedk_e_b_a4255c75f4fe400fa383bbed9b8c5018;
    }

    static /* synthetic */ com.facebook.ads.internal.view.a.InterfaceC0055a c(e eVar) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/e/a/e;->c(Lcom/facebook/ads/internal/view/e/a/e;)Lcom/facebook/ads/internal/view/a$a;");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/e/a/e;->c(Lcom/facebook/ads/internal/view/e/a/e;)Lcom/facebook/ads/internal/view/a$a;");
        com.facebook.ads.internal.view.a.InterfaceC0055a interfaceC0055aSafedk_e_c_69590fc05a70c5e89c98a72e6abc0c9f = safedk_e_c_69590fc05a70c5e89c98a72e6abc0c9f(eVar);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/e/a/e;->c(Lcom/facebook/ads/internal/view/e/a/e;)Lcom/facebook/ads/internal/view/a$a;");
        return interfaceC0055aSafedk_e_c_69590fc05a70c5e89c98a72e6abc0c9f;
    }

    static /* synthetic */ String d(e eVar) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/e/a/e;->d(Lcom/facebook/ads/internal/view/e/a/e;)Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/e/a/e;->d(Lcom/facebook/ads/internal/view/e/a/e;)Ljava/lang/String;");
        String strSafedk_e_d_d9fb6252e6528cf0f8899a1b245ad1a6 = safedk_e_d_d9fb6252e6528cf0f8899a1b245ad1a6(eVar);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/e/a/e;->d(Lcom/facebook/ads/internal/view/e/a/e;)Ljava/lang/String;");
        return strSafedk_e_d_d9fb6252e6528cf0f8899a1b245ad1a6;
    }

    static /* synthetic */ com.facebook.ads.internal.x.a e(e eVar) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/e/a/e;->e(Lcom/facebook/ads/internal/view/e/a/e;)Lcom/facebook/ads/internal/x/a;");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/e/a/e;->e(Lcom/facebook/ads/internal/view/e/a/e;)Lcom/facebook/ads/internal/x/a;");
        com.facebook.ads.internal.x.a aVarSafedk_e_e_bb7edaede3a1b2c30e56a523877a2026 = safedk_e_e_bb7edaede3a1b2c30e56a523877a2026(eVar);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/e/a/e;->e(Lcom/facebook/ads/internal/view/e/a/e;)Lcom/facebook/ads/internal/x/a;");
        return aVarSafedk_e_e_bb7edaede3a1b2c30e56a523877a2026;
    }

    static /* synthetic */ com.facebook.ads.internal.s.c f(e eVar) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/e/a/e;->f(Lcom/facebook/ads/internal/view/e/a/e;)Lcom/facebook/ads/internal/s/c;");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/e/a/e;->f(Lcom/facebook/ads/internal/view/e/a/e;)Lcom/facebook/ads/internal/s/c;");
        com.facebook.ads.internal.s.c cVarSafedk_e_f_9a644b051b0932bd97640fa3ad077da2 = safedk_e_f_9a644b051b0932bd97640fa3ad077da2(eVar);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/e/a/e;->f(Lcom/facebook/ads/internal/view/e/a/e;)Lcom/facebook/ads/internal/s/c;");
        return cVarSafedk_e_f_9a644b051b0932bd97640fa3ad077da2;
    }

    static /* synthetic */ com.facebook.ads.internal.view.component.e g(e eVar) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/e/a/e;->g(Lcom/facebook/ads/internal/view/e/a/e;)Lcom/facebook/ads/internal/view/component/e;");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return (com.facebook.ads.internal.view.component.e) DexBridge.generateEmptyObject("Lcom/facebook/ads/internal/view/component/e;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/e/a/e;->g(Lcom/facebook/ads/internal/view/e/a/e;)Lcom/facebook/ads/internal/view/component/e;");
        com.facebook.ads.internal.view.component.e eVarSafedk_e_g_75e32fc8c385a885d4bb31bb85e4f921 = safedk_e_g_75e32fc8c385a885d4bb31bb85e4f921(eVar);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/e/a/e;->g(Lcom/facebook/ads/internal/view/e/a/e;)Lcom/facebook/ads/internal/view/component/e;");
        return eVarSafedk_e_g_75e32fc8c385a885d4bb31bb85e4f921;
    }

    public static Serializable safedk_Intent_getSerializableExtra_721d7ee505fd995e13ad377a12eb4938(Intent p0, String p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->getSerializableExtra(Ljava/lang/String;)Ljava/io/Serializable;");
        return p0 == null ? (Serializable) DexBridge.generateEmptyObject("Ljava/io/Serializable;") : p0.getSerializableExtra(p1);
    }

    static w safedk_e_a_6179134a34fbc761cf79fbe723be16f9(e p0) {
        return p0.i;
    }

    static void safedk_e_a_a3cbeb1118fd9f25f850b4a79b503d3a(e p0, Map p1) {
        p0.a((Map<String, String>) p1);
    }

    static com.facebook.ads.internal.view.a.InterfaceC0055a safedk_e_b_a4255c75f4fe400fa383bbed9b8c5018(e p0) {
        return p0.getAudienceNetworkListener();
    }

    static com.facebook.ads.internal.view.a.InterfaceC0055a safedk_e_c_69590fc05a70c5e89c98a72e6abc0c9f(e p0) {
        return p0.getAudienceNetworkListener();
    }

    static void safedk_e_clinit_9683ecd9811cf8a71ceea7cbe9a3c48c() {
        d = (int) (48.0f * x.b);
        e = (int) (x.b * 8.0f);
        f = (int) (x.b * 8.0f);
        g = (int) (56.0f * x.b);
        h = (int) (12.0f * x.b);
    }

    static String safedk_e_d_d9fb6252e6528cf0f8899a1b245ad1a6(e p0) {
        return p0.l;
    }

    static com.facebook.ads.internal.x.a safedk_e_e_bb7edaede3a1b2c30e56a523877a2026(e p0) {
        return p0.q;
    }

    static com.facebook.ads.internal.s.c safedk_e_f_9a644b051b0932bd97640fa3ad077da2(e p0) {
        return p0.a;
    }

    static com.facebook.ads.internal.view.component.e safedk_e_g_75e32fc8c385a885d4bb31bb85e4f921(e p0) {
        return p0.o;
    }

    public void a() {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/e/a/e;->a()V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/e/a/e;->a()V");
            safedk_e_a_4fd1092e0cbe4bf467ac14d9fa102ff1();
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/e/a/e;->a()V");
        }
    }

    public void a(int i, @Nullable Bundle bundle) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/e/a/e;->a(ILandroid/os/Bundle;)V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/e/a/e;->a(ILandroid/os/Bundle;)V");
            safedk_e_a_0afa456f359015939751fb5ec675403c(i, bundle);
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/e/a/e;->a(ILandroid/os/Bundle;)V");
        }
    }

    @Override // com.facebook.ads.internal.view.a
    public void a(Intent intent, Bundle bundle, AudienceNetworkActivity audienceNetworkActivity) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/e/a/e;->a(Landroid/content/Intent;Landroid/os/Bundle;Lcom/facebook/ads/AudienceNetworkActivity;)V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/e/a/e;->a(Landroid/content/Intent;Landroid/os/Bundle;Lcom/facebook/ads/AudienceNetworkActivity;)V");
            safedk_e_a_879be3e804c60b1675e9323820b7afe1(intent, bundle, audienceNetworkActivity);
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/e/a/e;->a(Landroid/content/Intent;Landroid/os/Bundle;Lcom/facebook/ads/AudienceNetworkActivity;)V");
        }
    }

    @Override // com.facebook.ads.internal.view.a
    public void a(Bundle bundle) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/e/a/e;->a(Landroid/os/Bundle;)V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/e/a/e;->a(Landroid/os/Bundle;)V");
            safedk_e_a_2b7b5743be475ea6fc69be8b75019295(bundle);
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/e/a/e;->a(Landroid/os/Bundle;)V");
        }
    }

    @Override // com.facebook.ads.internal.view.a
    public void a_(boolean z) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/e/a/e;->a_(Z)V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/e/a/e;->a_(Z)V");
            safedk_e_a__60a83b03c3ba8fbe821e13d91ebabe6f(z);
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/e/a/e;->a_(Z)V");
        }
    }

    @Override // com.facebook.ads.internal.view.a
    public void b(boolean z) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/e/a/e;->b(Z)V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/e/a/e;->b(Z)V");
            safedk_e_b_8f5400561b02091f9d256b2255b09eaa(z);
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/e/a/e;->b(Z)V");
        }
    }

    @Override // com.facebook.ads.internal.view.o, android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/e/a/e;->onConfigurationChanged(Landroid/content/res/Configuration;)V");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            super.onConfigurationChanged(configuration);
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/e/a/e;->onConfigurationChanged(Landroid/content/res/Configuration;)V");
        safedk_e_onConfigurationChanged_91f30781c0e35c880106fd6c624d7d57(configuration);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/e/a/e;->onConfigurationChanged(Landroid/content/res/Configuration;)V");
    }

    @Override // com.facebook.ads.internal.view.o, com.facebook.ads.internal.view.a
    public void onDestroy() {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/e/a/e;->onDestroy()V");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            super.onDestroy();
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/e/a/e;->onDestroy()V");
        safedk_e_onDestroy_9fc8a59a2ff9c213f74a61779e412d64();
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/e/a/e;->onDestroy()V");
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/e/a/e;->onInterceptTouchEvent(Landroid/view/MotionEvent;)Z");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            super.onInterceptTouchEvent(motionEvent);
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/e/a/e;->onInterceptTouchEvent(Landroid/view/MotionEvent;)Z");
        boolean zSafedk_e_onInterceptTouchEvent_4a53f416ba029b6272071be4d7ad1531 = safedk_e_onInterceptTouchEvent_4a53f416ba029b6272071be4d7ad1531(motionEvent);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/e/a/e;->onInterceptTouchEvent(Landroid/view/MotionEvent;)Z");
        return zSafedk_e_onInterceptTouchEvent_4a53f416ba029b6272071be4d7ad1531;
    }

    @Override // com.facebook.ads.internal.view.o, android.widget.RelativeLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        } else {
            setMeasuredDimension(0, 0);
        }
    }

    public void safedk_e_a_0afa456f359015939751fb5ec675403c(int p0, Bundle p1) {
        int iMin;
        int i;
        int i2;
        this.k = new LinearLayout(getContext());
        if (p0 == 1) {
            this.k.setGravity(17);
        } else {
            this.k.setGravity(48);
        }
        this.k.setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
        this.k.setOrientation(1);
        int i3 = x.a.widthPixels;
        int i4 = x.a.heightPixels;
        if (p0 == 1) {
            iMin = Math.min(i3 - (e * 4), i4 / 2);
            i = (i3 - iMin) / 8;
            i2 = i * 4;
        } else {
            iMin = i4 - ((g + d) + (e * 2));
            i = e;
            i2 = i * 2;
        }
        this.r = new com.facebook.ads.internal.x.a.AbstractC0070a() { // from class: com.facebook.ads.internal.view.e.a.e.1
            @Override // com.facebook.ads.internal.x.a.AbstractC0070a
            public void a() {
                HashMap map = new HashMap();
                if (e.a(e.this).b()) {
                    return;
                }
                e.a(e.this).a();
                if (e.b(e.this) != null) {
                    e.c(e.this).a("com.facebook.ads.interstitial.impression.logged");
                }
                if (TextUtils.isEmpty(e.d(e.this))) {
                    return;
                }
                e.e(e.this).a(map);
                map.put("touch", k.a(e.a(e.this).e()));
                e.a(e.this, map);
                e.f(e.this).a(e.d(e.this), map);
            }
        };
        this.q = new com.facebook.ads.internal.x.a(this, 1, this.r);
        this.q.a(this.s);
        this.q.b(this.t);
        this.p = new com.facebook.ads.internal.view.d(getContext());
        this.p.setLayoutParams(new RelativeLayout.LayoutParams(-1, -2));
        this.n = new a(this.p, p0, this.m, this.q, p1);
        this.p.setAdapter(new c(this.m, this.a, this.j, this.q, this.i, getAudienceNetworkListener(), p0 == 1 ? this.c.a() : this.c.b(), this.l, iMin, i, i2, p0, this.n));
        if (p0 == 1) {
            a aVar = this.n;
            new PagerSnapHelper().attachToRecyclerView(this.p);
            aVar.a(new c.a() { // from class: com.facebook.ads.internal.view.e.a.e.2
                @Override // com.facebook.ads.internal.view.e.a.c.a
                public void a(int i5) {
                    if (e.g(e.this) != null) {
                        e.g(e.this).a(i5);
                    }
                }
            });
            this.o = new com.facebook.ads.internal.view.component.e(getContext(), this.c.a(), this.m.size());
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, f);
            layoutParams.setMargins(0, h, 0, 0);
            this.o.setLayoutParams(layoutParams);
        }
        LinearLayout linearLayout = this.k;
        com.facebook.ads.internal.view.d dVar = this.p;
        if (dVar != null) {
            linearLayout.addView(dVar);
        }
        if (this.o != null) {
            LinearLayout linearLayout2 = this.k;
            com.facebook.ads.internal.view.component.e eVar = this.o;
            if (eVar != null) {
                linearLayout2.addView(eVar);
            }
        }
        a((View) this.k, false, p0);
    }

    public void safedk_e_a_2b7b5743be475ea6fc69be8b75019295(Bundle p0) {
        if (this.n != null) {
            this.n.a(p0);
        }
    }

    public void safedk_e_a_4fd1092e0cbe4bf467ac14d9fa102ff1() {
        if (this.k != null) {
            this.k.removeAllViews();
            this.k = null;
        }
        if (this.p != null) {
            this.p.removeAllViews();
            this.p = null;
        }
        if (this.o != null) {
            this.o.removeAllViews();
            this.o = null;
        }
    }

    public void safedk_e_a_879be3e804c60b1675e9323820b7afe1(Intent p0, Bundle p1, AudienceNetworkActivity p2) {
        com.facebook.ads.internal.adapters.b.k kVar = (com.facebook.ads.internal.adapters.b.k) safedk_Intent_getSerializableExtra_721d7ee505fd995e13ad377a12eb4938(p0, "ad_data_bundle");
        super.a(p2, kVar);
        this.l = kVar.c();
        this.s = kVar.f();
        this.t = kVar.g();
        List<l> listD = kVar.d();
        this.m = new ArrayList(listD.size());
        int i = 0;
        while (true) {
            int i2 = i;
            if (i2 >= listD.size()) {
                a(p2.getResources().getConfiguration().orientation, p1);
                return;
            } else {
                this.m.add(new b(i2, listD.size(), listD.get(i2)));
                i = i2 + 1;
            }
        }
    }

    public void safedk_e_a__60a83b03c3ba8fbe821e13d91ebabe6f(boolean p0) {
        if (this.n != null) {
            this.n.a();
        }
    }

    public void safedk_e_b_8f5400561b02091f9d256b2255b09eaa(boolean p0) {
        this.n.b();
    }

    public void safedk_e_onConfigurationChanged_91f30781c0e35c880106fd6c624d7d57(Configuration p0) {
        Bundle bundle = new Bundle();
        a(bundle);
        a();
        a(p0.orientation, bundle);
        super.onConfigurationChanged(p0);
    }

    public void safedk_e_onDestroy_9fc8a59a2ff9c213f74a61779e412d64() {
        super.onDestroy();
        if (!TextUtils.isEmpty(this.l)) {
            HashMap map = new HashMap();
            this.q.a(map);
            map.put("touch", k.a(this.i.e()));
            this.a.l(this.l, map);
        }
        a();
        this.q.c();
        this.q = null;
        this.r = null;
        this.m = null;
    }

    public boolean safedk_e_onInterceptTouchEvent_4a53f416ba029b6272071be4d7ad1531(MotionEvent p0) {
        this.i.a(p0, this, this);
        return super.onInterceptTouchEvent(p0);
    }
}
