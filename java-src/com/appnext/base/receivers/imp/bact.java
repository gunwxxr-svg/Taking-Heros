package com.appnext.base.receivers.imp;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Bundle;
import com.appnext.base.b;
import com.appnext.base.b.c;
import com.appnext.base.b.d;
import com.appnext.base.b.f;
import com.appnext.base.b.l;
import com.appnext.base.receivers.a;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.AppNextThreadBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes4.dex */
public class bact extends a {
    public static final String he = null;

    static {
        Logger.d("AppNext|SafeDK: Execution> Lcom/appnext/base/receivers/imp/bact;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.appnext")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.appnext", "Lcom/appnext/base/receivers/imp/bact;-><clinit>()V");
            safedk_bact_clinit_7b424941848facbb3e9f9419987d1f1f();
            startTimeStats.stopMeasure("Lcom/appnext/base/receivers/imp/bact;-><clinit>()V");
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public bact() {
        Logger.d("AppNext|SafeDK: Execution> Lcom/appnext/base/receivers/imp/bact;-><init>()V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(startTimeStats);
        startTimeStats.stopMeasure("Lcom/appnext/base/receivers/imp/bact;-><init>()V");
    }

    public static void safedk_IntentFilter_addAction_aa6dd695748b33fe53df15cb44487985(IntentFilter p0, String p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/IntentFilter;->addAction(Ljava/lang/String;)V");
        if (p0 == null) {
            return;
        }
        p0.addAction(p1);
    }

    @Override // com.appnext.base.receivers.a, android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        Logger.d("AppNext|SafeDK: Execution> Lcom/appnext/base/receivers/imp/bact;->onReceive(Landroid/content/Context;Landroid/content/Intent;)V");
        if (!DexBridge.isSDKEnabled("com.appnext")) {
            super.onReceive(context, intent);
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.appnext", "Lcom/appnext/base/receivers/imp/bact;->onReceive(Landroid/content/Context;Landroid/content/Intent;)V");
        safedk_bact_onReceive_7e35b6b32fa0fbc5c9dce7fefe2e0e2a(context, intent);
        startTimeStats.stopMeasure("Lcom/appnext/base/receivers/imp/bact;->onReceive(Landroid/content/Context;Landroid/content/Intent;)V");
    }

    private bact(StartTimeStats p1) {
        Logger.d("AppNext|SafeDK: Execution> Lcom/appnext/base/receivers/imp/bact;-><init>()V");
        if (DexBridge.startMeasureIfSDKEnabled("com.appnext|Lcom/appnext/base/receivers/imp/bact;-><init>()V")) {
        }
    }

    static void safedk_bact_clinit_7b424941848facbb3e9f9419987d1f1f() {
        he = bact.class.getSimpleName();
    }

    @Override // com.appnext.base.receivers.a, com.appnext.base.receivers.c
    public boolean hasPermission() {
        return f.g(d.getContext(), "android.permission.BLUETOOTH");
    }

    @Override // com.appnext.base.receivers.a
    public IntentFilter getBRFilter() {
        try {
            if (!hasPermission()) {
                return null;
            }
            IntentFilter intentFilter = new IntentFilter();
            safedk_IntentFilter_addAction_aa6dd695748b33fe53df15cb44487985(intentFilter, "android.bluetooth.adapter.action.STATE_CHANGED");
            return intentFilter;
        } catch (Throwable th) {
            b.a(th);
            return null;
        }
    }

    public void safedk_bact_onReceive_7e35b6b32fa0fbc5c9dce7fefe2e0e2a(Context p0, final Intent p1) {
        try {
            l.k("Receiver", getClass().getSimpleName());
            super.onReceive(p0, p1);
            AppNextThreadBridge.threadStart(new Thread(new Runnable() { // from class: com.appnext.base.receivers.imp.bact.1
                public static String safedk_Intent_getAction_830d35ee9f1cbab50142a5e61188aff0(Intent p2) {
                    Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->getAction()Ljava/lang/String;");
                    return p2 == null ? (String) DexBridge.generateEmptyObject("Ljava/lang/String;") : p2.getAction();
                }

                public static Bundle safedk_Intent_getExtras_71b94737049c49fdd48f793f08b4a57f(Intent p2) {
                    Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->getExtras()Landroid/os/Bundle;");
                    return p2 == null ? (Bundle) DexBridge.generateEmptyObject("Landroid/os/Bundle;") : p2.getExtras();
                }

                public static int safedk_Intent_getIntExtra_97da7053a853e359d46ad61039c31a36(Intent p2, String p3, int p4) {
                    Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->getIntExtra(Ljava/lang/String;I)I");
                    if (p2 == null) {
                        return 0;
                    }
                    return p2.getIntExtra(p3, p4);
                }

                @Override // java.lang.Runnable
                public void run() {
                    String str = null;
                    if ("android.bluetooth.adapter.action.STATE_CHANGED".equals(safedk_Intent_getAction_830d35ee9f1cbab50142a5e61188aff0(p1))) {
                        safedk_Intent_getExtras_71b94737049c49fdd48f793f08b4a57f(p1);
                        int iSafedk_Intent_getIntExtra_97da7053a853e359d46ad61039c31a36 = safedk_Intent_getIntExtra_97da7053a853e359d46ad61039c31a36(p1, "android.bluetooth.adapter.extra.STATE", -1);
                        if (iSafedk_Intent_getIntExtra_97da7053a853e359d46ad61039c31a36 == 10 || iSafedk_Intent_getIntExtra_97da7053a853e359d46ad61039c31a36 == 13) {
                            str = "false";
                        } else if (iSafedk_Intent_getIntExtra_97da7053a853e359d46ad61039c31a36 == 12 || iSafedk_Intent_getIntExtra_97da7053a853e359d46ad61039c31a36 == 11) {
                            str = "true";
                        }
                    }
                    bact.this.b(bact.he, str, c.a.Boolean);
                }
            }));
        } catch (Throwable th) {
            b.a(th);
        }
    }
}
