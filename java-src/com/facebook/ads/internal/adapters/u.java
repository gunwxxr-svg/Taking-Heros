package com.facebook.ads.internal.adapters;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import com.facebook.ads.AdError;
import com.facebook.ads.internal.view.i.b.aa;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes4.dex */
public class u extends BroadcastReceiver {
    private String a;
    private t b;
    private s c;

    /* JADX WARN: Illegal instructions before constructor call */
    public u(String str, s sVar, t tVar) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/adapters/u;-><init>(Ljava/lang/String;Lcom/facebook/ads/internal/adapters/s;Lcom/facebook/ads/internal/adapters/t;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(str, sVar, tVar, startTimeStats);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/adapters/u;-><init>(Ljava/lang/String;Lcom/facebook/ads/internal/adapters/s;Lcom/facebook/ads/internal/adapters/t;)V");
    }

    private u(String p1, s p2, t p3, StartTimeStats p4) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/adapters/u;-><init>(Ljava/lang/String;Lcom/facebook/ads/internal/adapters/s;Lcom/facebook/ads/internal/adapters/t;)V");
        if (DexBridge.startMeasureIfSDKEnabled("com.facebook.ads|Lcom/facebook/ads/internal/adapters/u;-><init>(Ljava/lang/String;Lcom/facebook/ads/internal/adapters/s;Lcom/facebook/ads/internal/adapters/t;)V")) {
            this.c = p2;
            this.b = p3;
            this.a = p1;
        }
    }

    public static void safedk_IntentFilter_addAction_aa6dd695748b33fe53df15cb44487985(IntentFilter p0, String p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/IntentFilter;->addAction(Ljava/lang/String;)V");
        if (p0 == null) {
            return;
        }
        p0.addAction(p1);
    }

    public static String safedk_Intent_getAction_830d35ee9f1cbab50142a5e61188aff0(Intent p0) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->getAction()Ljava/lang/String;");
        return p0 == null ? (String) DexBridge.generateEmptyObject("Ljava/lang/String;") : p0.getAction();
    }

    public IntentFilter a() {
        IntentFilter intentFilter = new IntentFilter();
        safedk_IntentFilter_addAction_aa6dd695748b33fe53df15cb44487985(intentFilter, aa.a.a(this.a));
        safedk_IntentFilter_addAction_aa6dd695748b33fe53df15cb44487985(intentFilter, aa.d.a(this.a));
        safedk_IntentFilter_addAction_aa6dd695748b33fe53df15cb44487985(intentFilter, aa.e.a(this.a));
        safedk_IntentFilter_addAction_aa6dd695748b33fe53df15cb44487985(intentFilter, aa.f.a(this.a));
        safedk_IntentFilter_addAction_aa6dd695748b33fe53df15cb44487985(intentFilter, aa.g.a(this.a));
        safedk_IntentFilter_addAction_aa6dd695748b33fe53df15cb44487985(intentFilter, aa.h.a(this.a));
        safedk_IntentFilter_addAction_aa6dd695748b33fe53df15cb44487985(intentFilter, aa.i.a(this.a));
        safedk_IntentFilter_addAction_aa6dd695748b33fe53df15cb44487985(intentFilter, aa.j.a(this.a));
        return intentFilter;
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/adapters/u;->onReceive(Landroid/content/Context;Landroid/content/Intent;)V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/adapters/u;->onReceive(Landroid/content/Context;Landroid/content/Intent;)V");
            safedk_u_onReceive_dd347d5ec7d4153d7c4f2ddde682ad8d(context, intent);
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/adapters/u;->onReceive(Landroid/content/Context;Landroid/content/Intent;)V");
        }
    }

    public void safedk_u_onReceive_dd347d5ec7d4153d7c4f2ddde682ad8d(Context p0, Intent p1) {
        String strSafedk_Intent_getAction_830d35ee9f1cbab50142a5e61188aff0 = safedk_Intent_getAction_830d35ee9f1cbab50142a5e61188aff0(p1);
        if (aa.a.a(this.a).equals(strSafedk_Intent_getAction_830d35ee9f1cbab50142a5e61188aff0)) {
            this.b.d(this.c);
            return;
        }
        if (aa.d.a(this.a).equals(strSafedk_Intent_getAction_830d35ee9f1cbab50142a5e61188aff0)) {
            this.b.a(this.c, AdError.INTERNAL_ERROR);
            return;
        }
        if (aa.e.a(this.a).equals(strSafedk_Intent_getAction_830d35ee9f1cbab50142a5e61188aff0)) {
            this.b.b(this.c);
            return;
        }
        if (aa.f.a(this.a).equals(strSafedk_Intent_getAction_830d35ee9f1cbab50142a5e61188aff0)) {
            this.b.c(this.c);
            return;
        }
        if (aa.g.a(this.a).equals(strSafedk_Intent_getAction_830d35ee9f1cbab50142a5e61188aff0)) {
            this.b.a();
            return;
        }
        if (aa.i.a(this.a).equals(strSafedk_Intent_getAction_830d35ee9f1cbab50142a5e61188aff0)) {
            this.b.e(this.c);
        } else if (aa.h.a(this.a).equals(strSafedk_Intent_getAction_830d35ee9f1cbab50142a5e61188aff0)) {
            this.b.f(this.c);
        } else if (aa.j.a(this.a).equals(strSafedk_Intent_getAction_830d35ee9f1cbab50142a5e61188aff0)) {
            this.b.b();
        }
    }
}
