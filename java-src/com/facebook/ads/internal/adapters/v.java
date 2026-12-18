package com.facebook.ads.internal.adapters;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.support.v4.content.LocalBroadcastManager;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.io.Serializable;

/* JADX INFO: loaded from: classes4.dex */
public class v extends BroadcastReceiver {
    private Context a;
    private com.facebook.ads.internal.view.p b;
    private boolean c;

    /* JADX WARN: Illegal instructions before constructor call */
    public v(com.facebook.ads.internal.view.p pVar, Context context) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/adapters/v;-><init>(Lcom/facebook/ads/internal/view/p;Landroid/content/Context;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(pVar, context, startTimeStats);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/adapters/v;-><init>(Lcom/facebook/ads/internal/view/p;Landroid/content/Context;)V");
    }

    private v(com.facebook.ads.internal.view.p p1, Context p2, StartTimeStats p3) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/adapters/v;-><init>(Lcom/facebook/ads/internal/view/p;Landroid/content/Context;)V");
        if (DexBridge.startMeasureIfSDKEnabled("com.facebook.ads|Lcom/facebook/ads/internal/adapters/v;-><init>(Lcom/facebook/ads/internal/view/p;Landroid/content/Context;)V")) {
            this.c = false;
            this.b = p1;
            this.a = p2.getApplicationContext();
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

    public static Serializable safedk_Intent_getSerializableExtra_f35ab150c6395490294c2ef9d71bdb6e(Intent p0, String p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->getSerializableExtra(Ljava/lang/String;)Ljava/io/Serializable;");
        return p0 == null ? (Serializable) DexBridge.generateEmptyObject("Ljava/io/Serializable;") : p0.getSerializableExtra(p1);
    }

    public void a() {
        IntentFilter intentFilter = new IntentFilter();
        safedk_IntentFilter_addAction_aa6dd695748b33fe53df15cb44487985(intentFilter, "com.facebook.ads.interstitial.displayed:" + this.b.getUniqueId());
        safedk_IntentFilter_addAction_aa6dd695748b33fe53df15cb44487985(intentFilter, "videoInterstitalEvent:" + this.b.getUniqueId());
        safedk_IntentFilter_addAction_aa6dd695748b33fe53df15cb44487985(intentFilter, "performCtaClick:" + this.b.getUniqueId());
        LocalBroadcastManager.getInstance(this.a).registerReceiver(this, intentFilter);
    }

    public void b() {
        try {
            LocalBroadcastManager.getInstance(this.a).unregisterReceiver(this);
        } catch (Exception e) {
        }
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/adapters/v;->onReceive(Landroid/content/Context;Landroid/content/Intent;)V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/adapters/v;->onReceive(Landroid/content/Context;Landroid/content/Intent;)V");
            safedk_v_onReceive_d3e0a8fd5c6beca7c0b73cd73627ae68(context, intent);
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/adapters/v;->onReceive(Landroid/content/Context;Landroid/content/Intent;)V");
        }
    }

    public void safedk_v_onReceive_d3e0a8fd5c6beca7c0b73cd73627ae68(Context p0, Intent p1) {
        String[] strArrSplit = safedk_Intent_getAction_830d35ee9f1cbab50142a5e61188aff0(p1).split(":");
        if (strArrSplit.length == 2 && strArrSplit[1].equals(this.b.getUniqueId())) {
            if (strArrSplit[0].equals("com.facebook.ads.interstitial.displayed")) {
                if (this.b.getListener() != null) {
                    this.b.getListener().g();
                    this.b.getListener().a();
                    return;
                }
                return;
            }
            if (!strArrSplit[0].equals("videoInterstitalEvent")) {
                if (strArrSplit[0].equals("performCtaClick")) {
                    this.b.b();
                    return;
                }
                return;
            }
            Serializable serializableSafedk_Intent_getSerializableExtra_f35ab150c6395490294c2ef9d71bdb6e = safedk_Intent_getSerializableExtra_f35ab150c6395490294c2ef9d71bdb6e(p1, "event");
            if (serializableSafedk_Intent_getSerializableExtra_f35ab150c6395490294c2ef9d71bdb6e instanceof com.facebook.ads.internal.view.i.b.q) {
                if (this.b.getListener() != null) {
                    this.b.getListener().f();
                    this.b.getListener().a();
                }
                if (this.c) {
                    this.b.a(1);
                } else {
                    this.b.a(((com.facebook.ads.internal.view.i.b.q) serializableSafedk_Intent_getSerializableExtra_f35ab150c6395490294c2ef9d71bdb6e).b());
                }
                this.b.setVisibility(0);
                this.b.a(com.facebook.ads.internal.view.i.a.a.b);
                return;
            }
            if (serializableSafedk_Intent_getSerializableExtra_f35ab150c6395490294c2ef9d71bdb6e instanceof com.facebook.ads.internal.view.i.b.g) {
                if (this.b.getListener() != null) {
                    this.b.getListener().d();
                    return;
                }
                return;
            }
            if (serializableSafedk_Intent_getSerializableExtra_f35ab150c6395490294c2ef9d71bdb6e instanceof com.facebook.ads.internal.view.i.b.h) {
                if (this.b.getListener() != null) {
                    this.b.getListener().e();
                }
            } else if (serializableSafedk_Intent_getSerializableExtra_f35ab150c6395490294c2ef9d71bdb6e instanceof com.facebook.ads.internal.view.i.b.c) {
                if (this.b.getListener() != null) {
                    this.b.getListener().h();
                }
                this.c = true;
            } else if (serializableSafedk_Intent_getSerializableExtra_f35ab150c6395490294c2ef9d71bdb6e instanceof com.facebook.ads.internal.view.i.b.k) {
                if (this.b.getListener() != null) {
                    this.b.getListener().c();
                }
                this.c = false;
            } else {
                if (!(serializableSafedk_Intent_getSerializableExtra_f35ab150c6395490294c2ef9d71bdb6e instanceof com.facebook.ads.internal.view.i.b.i) || this.b.getListener() == null) {
                    return;
                }
                this.b.getListener().b();
            }
        }
    }
}
