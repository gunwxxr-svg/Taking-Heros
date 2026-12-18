package com.tapjoy.internal;

import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Bundle;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes5.dex */
public class l extends BroadcastReceiver {
    /* JADX WARN: Illegal instructions before constructor call */
    public l() {
        Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/internal/l;-><init>()V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(startTimeStats);
        startTimeStats.stopMeasure("Lcom/tapjoy/internal/l;-><init>()V");
    }

    public static Intent safedk_Intent_setComponent_ea0a84c42c8ed9ec4df35f45393ece53(Intent p0, ComponentName p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->setComponent(Landroid/content/ComponentName;)Landroid/content/Intent;");
        return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.setComponent(p1);
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/internal/l;->onReceive(Landroid/content/Context;Landroid/content/Intent;)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.m)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.m, "Lcom/tapjoy/internal/l;->onReceive(Landroid/content/Context;Landroid/content/Intent;)V");
            safedk_l_onReceive_9089a7f2707436fc00e9a75a48450d1c(context, intent);
            startTimeStats.stopMeasure("Lcom/tapjoy/internal/l;->onReceive(Landroid/content/Context;Landroid/content/Intent;)V");
        }
    }

    private l(StartTimeStats p1) {
        Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/internal/l;-><init>()V");
        if (DexBridge.startMeasureIfSDKEnabled("com.tapjoy|Lcom/tapjoy/internal/l;-><init>()V")) {
        }
    }

    public void safedk_l_onReceive_9089a7f2707436fc00e9a75a48450d1c(Context p0, Intent p1) {
        a(p0, p1);
    }

    protected final int a(Context context, Intent intent) {
        try {
            Bundle bundle = context.getPackageManager().getReceiverInfo(new ComponentName(context, getClass()), 128).metaData;
            if (bundle == null) {
                return 0;
            }
            int i = 0;
            for (String str : bundle.keySet()) {
                try {
                    String string = bundle.getString(str);
                    if (string != null) {
                        try {
                            Object objNewInstance = Class.forName(string).newInstance();
                            if (objNewInstance instanceof BroadcastReceiver) {
                                BroadcastReceiver broadcastReceiver = (BroadcastReceiver) objNewInstance;
                                Intent intent2 = new Intent(intent);
                                safedk_Intent_setComponent_ea0a84c42c8ed9ec4df35f45393ece53(intent2, new ComponentName(context, string));
                                broadcastReceiver.onReceive(context, intent2);
                                i++;
                            }
                        } catch (ClassNotFoundException e) {
                        } catch (IllegalAccessException e2) {
                        } catch (InstantiationException e3) {
                        }
                    } else {
                        new Object[1][0] = str;
                    }
                } catch (PackageManager.NameNotFoundException e4) {
                    return i;
                }
            }
            return i;
        } catch (PackageManager.NameNotFoundException e5) {
            return 0;
        }
    }
}
