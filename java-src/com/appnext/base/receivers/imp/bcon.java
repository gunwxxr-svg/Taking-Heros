package com.appnext.base.receivers.imp;

import android.bluetooth.BluetoothDevice;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Bundle;
import android.os.Parcelable;
import com.appnext.base.a.b.c;
import com.appnext.base.b.d;
import com.appnext.base.b.e;
import com.appnext.base.b.f;
import com.appnext.base.b.l;
import com.appnext.base.receivers.b;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.AppNextThreadBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes3.dex */
public class bcon extends b {
    protected static final String TAG = null;

    static {
        Logger.d("AppNext|SafeDK: Execution> Lcom/appnext/base/receivers/imp/bcon;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.appnext")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.appnext", "Lcom/appnext/base/receivers/imp/bcon;-><clinit>()V");
            safedk_bcon_clinit_e62471325ef8a5d030753970add3ec91();
            startTimeStats.stopMeasure("Lcom/appnext/base/receivers/imp/bcon;-><clinit>()V");
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public bcon() {
        Logger.d("AppNext|SafeDK: Execution> Lcom/appnext/base/receivers/imp/bcon;-><init>()V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(startTimeStats);
        startTimeStats.stopMeasure("Lcom/appnext/base/receivers/imp/bcon;-><init>()V");
    }

    public static void safedk_IntentFilter_addAction_aa6dd695748b33fe53df15cb44487985(IntentFilter p0, String p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/IntentFilter;->addAction(Ljava/lang/String;)V");
        if (p0 == null) {
            return;
        }
        p0.addAction(p1);
    }

    @Override // com.appnext.base.receivers.b, com.appnext.base.receivers.a, android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        Logger.d("AppNext|SafeDK: Execution> Lcom/appnext/base/receivers/imp/bcon;->onReceive(Landroid/content/Context;Landroid/content/Intent;)V");
        if (!DexBridge.isSDKEnabled("com.appnext")) {
            super.onReceive(context, intent);
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.appnext", "Lcom/appnext/base/receivers/imp/bcon;->onReceive(Landroid/content/Context;Landroid/content/Intent;)V");
        safedk_bcon_onReceive_4446a2fab0df6a2249d60c054c5e0be7(context, intent);
        startTimeStats.stopMeasure("Lcom/appnext/base/receivers/imp/bcon;->onReceive(Landroid/content/Context;Landroid/content/Intent;)V");
    }

    private bcon(StartTimeStats p1) {
        Logger.d("AppNext|SafeDK: Execution> Lcom/appnext/base/receivers/imp/bcon;-><init>()V");
        if (DexBridge.startMeasureIfSDKEnabled("com.appnext|Lcom/appnext/base/receivers/imp/bcon;-><init>()V")) {
        }
    }

    static void safedk_bcon_clinit_e62471325ef8a5d030753970add3ec91() {
        TAG = bcon.class.getSimpleName();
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
            safedk_IntentFilter_addAction_aa6dd695748b33fe53df15cb44487985(intentFilter, "android.bluetooth.adapter.action.CONNECTION_STATE_CHANGED");
            safedk_IntentFilter_addAction_aa6dd695748b33fe53df15cb44487985(intentFilter, "android.bluetooth.device.action.ACL_CONNECTED");
            safedk_IntentFilter_addAction_aa6dd695748b33fe53df15cb44487985(intentFilter, "android.bluetooth.device.action.ACL_DISCONNECTED");
            safedk_IntentFilter_addAction_aa6dd695748b33fe53df15cb44487985(intentFilter, "android.bluetooth.device.action.ACL_DISCONNECT_REQUESTED");
            return intentFilter;
        } catch (Throwable th) {
            com.appnext.base.b.a(th);
            return null;
        }
    }

    public void safedk_bcon_onReceive_4446a2fab0df6a2249d60c054c5e0be7(Context p0, final Intent p1) {
        try {
            l.k("Receiver", getClass().getSimpleName());
            super.onReceive(p0, p1);
            AppNextThreadBridge.threadStart(new Thread(new Runnable() { // from class: com.appnext.base.receivers.imp.bcon.1
                public static String safedk_Intent_getAction_830d35ee9f1cbab50142a5e61188aff0(Intent p2) {
                    Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->getAction()Ljava/lang/String;");
                    return p2 == null ? (String) DexBridge.generateEmptyObject("Ljava/lang/String;") : p2.getAction();
                }

                public static Bundle safedk_Intent_getExtras_71b94737049c49fdd48f793f08b4a57f(Intent p2) {
                    Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->getExtras()Landroid/os/Bundle;");
                    return p2 == null ? (Bundle) DexBridge.generateEmptyObject("Landroid/os/Bundle;") : p2.getExtras();
                }

                public static Parcelable safedk_Intent_getParcelableExtra_0c64fc7c9151d2a126d2d0b4edbade95(Intent p2, String p3) {
                    Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->getParcelableExtra(Ljava/lang/String;)Landroid/os/Parcelable;");
                    return p2 == null ? (Parcelable) DexBridge.generateEmptyObject("Landroid/os/Parcelable;") : p2.getParcelableExtra(p3);
                }

                @Override // java.lang.Runnable
                public void run() {
                    Bundle bundleSafedk_Intent_getExtras_71b94737049c49fdd48f793f08b4a57f;
                    Boolean bool;
                    try {
                        c cVarAv = e.cy().av(bcon.TAG);
                        if (cVarAv == null || com.appnext.base.b.c.jy.equalsIgnoreCase(cVarAv.ba())) {
                            l.l(bcon.TAG, "config is off , Not executing anything, unregisterReceiver");
                            d.getContext().unregisterReceiver(bcon.this);
                            return;
                        }
                        String strSafedk_Intent_getAction_830d35ee9f1cbab50142a5e61188aff0 = safedk_Intent_getAction_830d35ee9f1cbab50142a5e61188aff0(p1);
                        if (("android.bluetooth.adapter.action.CONNECTION_STATE_CHANGED".equals(strSafedk_Intent_getAction_830d35ee9f1cbab50142a5e61188aff0) || "android.bluetooth.device.action.ACL_CONNECTED".equals(strSafedk_Intent_getAction_830d35ee9f1cbab50142a5e61188aff0) || "android.bluetooth.device.action.ACL_DISCONNECTED".equals(strSafedk_Intent_getAction_830d35ee9f1cbab50142a5e61188aff0)) && (bundleSafedk_Intent_getExtras_71b94737049c49fdd48f793f08b4a57f = safedk_Intent_getExtras_71b94737049c49fdd48f793f08b4a57f(p1)) != null && bundleSafedk_Intent_getExtras_71b94737049c49fdd48f793f08b4a57f.size() > 0) {
                            BluetoothDevice bluetoothDevice = (BluetoothDevice) safedk_Intent_getParcelableExtra_0c64fc7c9151d2a126d2d0b4edbade95(p1, "android.bluetooth.device.extra.DEVICE");
                            String name = bluetoothDevice != null ? bluetoothDevice.getName() : null;
                            if ("android.bluetooth.device.action.FOUND".equals(strSafedk_Intent_getAction_830d35ee9f1cbab50142a5e61188aff0)) {
                                bool = null;
                            } else if ("android.bluetooth.device.action.ACL_CONNECTED".equals(strSafedk_Intent_getAction_830d35ee9f1cbab50142a5e61188aff0)) {
                                bool = true;
                            } else {
                                bool = ("android.bluetooth.adapter.action.DISCOVERY_FINISHED".equals(strSafedk_Intent_getAction_830d35ee9f1cbab50142a5e61188aff0) || "android.bluetooth.device.action.ACL_DISCONNECT_REQUESTED".equals(strSafedk_Intent_getAction_830d35ee9f1cbab50142a5e61188aff0) || "android.bluetooth.device.action.ACL_DISCONNECTED".equals(strSafedk_Intent_getAction_830d35ee9f1cbab50142a5e61188aff0)) ? false : null;
                            }
                            if (name != null && bool != null) {
                                bcon.this.b(bcon.TAG, bcon.this.a(bool, name), com.appnext.base.b.c.a.JSONArray);
                            }
                        }
                    } catch (Throwable th) {
                        com.appnext.base.b.a(th);
                    }
                }
            }));
        } catch (Throwable th) {
        }
    }
}
