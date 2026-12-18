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

/* JADX INFO: loaded from: classes4.dex */
public class scror extends a {
    public static final String he = null;

    static {
        Logger.d("AppNext|SafeDK: Execution> Lcom/appnext/base/receivers/imp/scror;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.appnext")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.appnext", "Lcom/appnext/base/receivers/imp/scror;-><clinit>()V");
            safedk_scror_clinit_95a7b444dadd9759aaf0717dc04b1e79();
            startTimeStats.stopMeasure("Lcom/appnext/base/receivers/imp/scror;-><clinit>()V");
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public scror() {
        Logger.d("AppNext|SafeDK: Execution> Lcom/appnext/base/receivers/imp/scror;-><init>()V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(startTimeStats);
        startTimeStats.stopMeasure("Lcom/appnext/base/receivers/imp/scror;-><init>()V");
    }

    public static String safedk_Intent_getAction_830d35ee9f1cbab50142a5e61188aff0(Intent p0) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->getAction()Ljava/lang/String;");
        return p0 == null ? (String) DexBridge.generateEmptyObject("Ljava/lang/String;") : p0.getAction();
    }

    @Override // com.appnext.base.receivers.a, android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        Logger.d("AppNext|SafeDK: Execution> Lcom/appnext/base/receivers/imp/scror;->onReceive(Landroid/content/Context;Landroid/content/Intent;)V");
        if (!DexBridge.isSDKEnabled("com.appnext")) {
            super.onReceive(context, intent);
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.appnext", "Lcom/appnext/base/receivers/imp/scror;->onReceive(Landroid/content/Context;Landroid/content/Intent;)V");
        safedk_scror_onReceive_3e36c0dfb7ce5a456b1c19011d9f5071(context, intent);
        startTimeStats.stopMeasure("Lcom/appnext/base/receivers/imp/scror;->onReceive(Landroid/content/Context;Landroid/content/Intent;)V");
    }

    private scror(StartTimeStats p1) {
        Logger.d("AppNext|SafeDK: Execution> Lcom/appnext/base/receivers/imp/scror;-><init>()V");
        if (DexBridge.startMeasureIfSDKEnabled("com.appnext|Lcom/appnext/base/receivers/imp/scror;-><init>()V")) {
        }
    }

    static void safedk_scror_clinit_95a7b444dadd9759aaf0717dc04b1e79() {
        he = scror.class.getSimpleName();
    }

    @Override // com.appnext.base.receivers.a
    public IntentFilter getBRFilter() {
        try {
            if (hasPermission()) {
                return new IntentFilter("android.intent.action.CONFIGURATION_CHANGED");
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

    public void safedk_scror_onReceive_3e36c0dfb7ce5a456b1c19011d9f5071(Context p0, Intent p1) {
        String str;
        try {
            super.onReceive(p0, p1);
            l.k("Receiver", he);
            if ("android.intent.action.CONFIGURATION_CHANGED".equals(safedk_Intent_getAction_830d35ee9f1cbab50142a5e61188aff0(p1))) {
                if (p0.getResources().getConfiguration().orientation == 2) {
                    str = "LANDSCAPE";
                } else {
                    str = "PORTRAIT";
                }
                b(he, str, c.a.String);
            }
        } catch (Throwable th) {
            b.a(th);
        }
    }
}
