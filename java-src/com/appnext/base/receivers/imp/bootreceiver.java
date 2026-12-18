package com.appnext.base.receivers.imp;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.appnext.base.b;
import com.appnext.base.b.d;
import com.appnext.base.b.k;
import com.appnext.base.b.l;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes2.dex */
public class bootreceiver extends BroadcastReceiver {
    public static final String TAG = null;

    static {
        Logger.d("AppNext|SafeDK: Execution> Lcom/appnext/base/receivers/imp/bootreceiver;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.appnext")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.appnext", "Lcom/appnext/base/receivers/imp/bootreceiver;-><clinit>()V");
            safedk_bootreceiver_clinit_086fdfc3ff3817f00861edc9a9a3f4cc();
            startTimeStats.stopMeasure("Lcom/appnext/base/receivers/imp/bootreceiver;-><clinit>()V");
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public bootreceiver() {
        Logger.d("AppNext|SafeDK: Execution> Lcom/appnext/base/receivers/imp/bootreceiver;-><init>()V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(startTimeStats);
        startTimeStats.stopMeasure("Lcom/appnext/base/receivers/imp/bootreceiver;-><init>()V");
    }

    public static String safedk_Intent_getAction_830d35ee9f1cbab50142a5e61188aff0(Intent p0) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->getAction()Ljava/lang/String;");
        return p0 == null ? (String) DexBridge.generateEmptyObject("Ljava/lang/String;") : p0.getAction();
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        Logger.d("AppNext|SafeDK: Execution> Lcom/appnext/base/receivers/imp/bootreceiver;->onReceive(Landroid/content/Context;Landroid/content/Intent;)V");
        if (DexBridge.isSDKEnabled("com.appnext")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.appnext", "Lcom/appnext/base/receivers/imp/bootreceiver;->onReceive(Landroid/content/Context;Landroid/content/Intent;)V");
            safedk_bootreceiver_onReceive_6e269cc65c3511a8c654f0d513b7cca7(context, intent);
            startTimeStats.stopMeasure("Lcom/appnext/base/receivers/imp/bootreceiver;->onReceive(Landroid/content/Context;Landroid/content/Intent;)V");
        }
    }

    private bootreceiver(StartTimeStats p1) {
        Logger.d("AppNext|SafeDK: Execution> Lcom/appnext/base/receivers/imp/bootreceiver;-><init>()V");
        if (DexBridge.startMeasureIfSDKEnabled("com.appnext|Lcom/appnext/base/receivers/imp/bootreceiver;-><init>()V")) {
        }
    }

    static void safedk_bootreceiver_clinit_086fdfc3ff3817f00861edc9a9a3f4cc() {
        TAG = bootreceiver.class.getSimpleName();
    }

    public void safedk_bootreceiver_onReceive_6e269cc65c3511a8c654f0d513b7cca7(Context p0, Intent p1) {
        try {
            l.k("Receiver", getClass().getSimpleName());
            if (p0 != null && safedk_Intent_getAction_830d35ee9f1cbab50142a5e61188aff0(p1).equals("android.intent.action.BOOT_COMPLETED")) {
                d.init(p0);
                k.o(p0);
            }
        } catch (Throwable th) {
            b.a(th);
        }
    }
}
