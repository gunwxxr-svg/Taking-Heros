package com.appnext.base.receivers.imp;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import com.appnext.base.b;
import com.appnext.base.b.c;
import com.appnext.base.b.l;
import com.appnext.base.receivers.a;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes3.dex */
public class earcon extends a {
    public static final String he = null;

    static {
        Logger.d("AppNext|SafeDK: Execution> Lcom/appnext/base/receivers/imp/earcon;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.appnext")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.appnext", "Lcom/appnext/base/receivers/imp/earcon;-><clinit>()V");
            safedk_earcon_clinit_f6301a8c7ee9e279145d19e13809c7b4();
            startTimeStats.stopMeasure("Lcom/appnext/base/receivers/imp/earcon;-><clinit>()V");
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public earcon() {
        Logger.d("AppNext|SafeDK: Execution> Lcom/appnext/base/receivers/imp/earcon;-><init>()V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(startTimeStats);
        startTimeStats.stopMeasure("Lcom/appnext/base/receivers/imp/earcon;-><init>()V");
    }

    public static String safedk_Intent_getAction_830d35ee9f1cbab50142a5e61188aff0(Intent p0) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->getAction()Ljava/lang/String;");
        return p0 == null ? (String) DexBridge.generateEmptyObject("Ljava/lang/String;") : p0.getAction();
    }

    public static int safedk_Intent_getIntExtra_97da7053a853e359d46ad61039c31a36(Intent p0, String p1, int p2) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->getIntExtra(Ljava/lang/String;I)I");
        if (p0 == null) {
            return 0;
        }
        return p0.getIntExtra(p1, p2);
    }

    @Override // com.appnext.base.receivers.a, android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        Logger.d("AppNext|SafeDK: Execution> Lcom/appnext/base/receivers/imp/earcon;->onReceive(Landroid/content/Context;Landroid/content/Intent;)V");
        if (!DexBridge.isSDKEnabled("com.appnext")) {
            super.onReceive(context, intent);
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.appnext", "Lcom/appnext/base/receivers/imp/earcon;->onReceive(Landroid/content/Context;Landroid/content/Intent;)V");
        safedk_earcon_onReceive_36e99fd7aefafa3f277fe94e8dc440d3(context, intent);
        startTimeStats.stopMeasure("Lcom/appnext/base/receivers/imp/earcon;->onReceive(Landroid/content/Context;Landroid/content/Intent;)V");
    }

    private earcon(StartTimeStats p1) {
        Logger.d("AppNext|SafeDK: Execution> Lcom/appnext/base/receivers/imp/earcon;-><init>()V");
        if (DexBridge.startMeasureIfSDKEnabled("com.appnext|Lcom/appnext/base/receivers/imp/earcon;-><init>()V")) {
        }
    }

    static void safedk_earcon_clinit_f6301a8c7ee9e279145d19e13809c7b4() {
        he = earcon.class.getSimpleName();
    }

    @Override // com.appnext.base.receivers.a
    public IntentFilter getBRFilter() {
        try {
            if (hasPermission()) {
                return new IntentFilter("android.intent.action.HEADSET_PLUG");
            }
            return null;
        } catch (Throwable th) {
            b.a(th);
            return null;
        }
    }

    @Override // com.appnext.base.receivers.a, com.appnext.base.receivers.c
    public boolean hasPermission() {
        return true;
    }

    public void safedk_earcon_onReceive_36e99fd7aefafa3f277fe94e8dc440d3(Context p0, Intent p1) {
        try {
            super.onReceive(p0, p1);
            l.k("Receiver", he);
            if ("android.intent.action.HEADSET_PLUG".equals(safedk_Intent_getAction_830d35ee9f1cbab50142a5e61188aff0(p1))) {
                b(he, safedk_Intent_getIntExtra_97da7053a853e359d46ad61039c31a36(p1, "state", -1) == 0 ? "false" : "true", c.a.Boolean);
            }
        } catch (Throwable th) {
            b.a(th);
        }
    }
}
