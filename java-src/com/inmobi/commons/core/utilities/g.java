package com.inmobi.commons.core.utilities;

import android.annotation.SuppressLint;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import android.os.PowerManager;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.inMobiNetworkBridge;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: compiled from: SystemBroadcastObserver.java */
/* JADX INFO: loaded from: classes2.dex */
public class g {
    private static final String a = null;
    private static HashMap<String, CopyOnWriteArrayList<b>> b;
    private static HashMap<String, a> c;
    private static final Object d = null;
    private static volatile g e;

    /* JADX INFO: compiled from: SystemBroadcastObserver.java */
    /* JADX INFO: loaded from: classes4.dex */
    public interface b {
        void a(boolean z);
    }

    static {
        com.safedk.android.utils.Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/commons/core/utilities/g;-><clinit>()V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/commons/core/utilities/g;-><clinit>()V");
            safedk_g_clinit_cf36c6b8da0dfefa2ccce96f8397202b();
            startTimeStats.stopMeasure("Lcom/inmobi/commons/core/utilities/g;-><clinit>()V");
        }
    }

    static void safedk_g_clinit_cf36c6b8da0dfefa2ccce96f8397202b() {
        a = g.class.getSimpleName();
        b = new HashMap<>();
        c = new HashMap<>();
        d = new Object();
    }

    public static g a() {
        g gVar = e;
        if (gVar == null) {
            synchronized (d) {
                gVar = e;
                if (gVar == null) {
                    gVar = new g();
                    e = gVar;
                }
            }
        }
        return gVar;
    }

    public static void a(String str, b bVar) {
        Context contextB;
        CopyOnWriteArrayList<b> copyOnWriteArrayList = b.get(str);
        if (copyOnWriteArrayList != null) {
            copyOnWriteArrayList.add(bVar);
        } else {
            copyOnWriteArrayList = new CopyOnWriteArrayList<>();
            copyOnWriteArrayList.add(bVar);
        }
        b.put(str, copyOnWriteArrayList);
        if (copyOnWriteArrayList.size() != 1 || (contextB = com.inmobi.commons.a.a.b()) == null) {
            return;
        }
        a aVar = new a();
        c.put(str, aVar);
        contextB.registerReceiver(aVar, new IntentFilter(str));
    }

    public static void a(b bVar, String str) {
        Context contextB;
        CopyOnWriteArrayList<b> copyOnWriteArrayList = b.get(str);
        if (copyOnWriteArrayList != null) {
            copyOnWriteArrayList.remove(bVar);
            if (copyOnWriteArrayList.size() != 0 || (contextB = com.inmobi.commons.a.a.b()) == null || c.get(str) == null) {
                return;
            }
            contextB.unregisterReceiver(c.get(str));
            c.remove(str);
        }
    }

    /* JADX INFO: compiled from: SystemBroadcastObserver.java */
    /* JADX INFO: loaded from: classes4.dex */
    static final class a extends BroadcastReceiver {
        private static final String a = null;

        static {
            com.safedk.android.utils.Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/commons/core/utilities/g$a;-><clinit>()V");
            if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/commons/core/utilities/g$a;-><clinit>()V");
                safedk_g$a_clinit_a56a7fdab8a6d70f2042d6aa9f3ff241();
                startTimeStats.stopMeasure("Lcom/inmobi/commons/core/utilities/g$a;-><clinit>()V");
            }
        }

        /* JADX WARN: Illegal instructions before constructor call */
        a() {
            com.safedk.android.utils.Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/commons/core/utilities/g$a;-><init>()V");
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            this(startTimeStats);
            startTimeStats.stopMeasure("Lcom/inmobi/commons/core/utilities/g$a;-><init>()V");
        }

        public static String safedk_Intent_getAction_830d35ee9f1cbab50142a5e61188aff0(Intent p0) {
            com.safedk.android.utils.Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->getAction()Ljava/lang/String;");
            return p0 == null ? (String) DexBridge.generateEmptyObject("Ljava/lang/String;") : p0.getAction();
        }

        @Override // android.content.BroadcastReceiver
        @SuppressLint({"MissingPermission"})
        public final void onReceive(Context context, Intent intent) {
            com.safedk.android.utils.Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/commons/core/utilities/g$a;->onReceive(Landroid/content/Context;Landroid/content/Intent;)V");
            if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/commons/core/utilities/g$a;->onReceive(Landroid/content/Context;Landroid/content/Intent;)V");
                safedk_g$a_onReceive_94b12824b3f6d61ebfa4798bce8fdc14(context, intent);
                startTimeStats.stopMeasure("Lcom/inmobi/commons/core/utilities/g$a;->onReceive(Landroid/content/Context;Landroid/content/Intent;)V");
            }
        }

        private a(StartTimeStats p1) {
            com.safedk.android.utils.Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/commons/core/utilities/g$a;-><init>()V");
            if (DexBridge.startMeasureIfSDKEnabled("com.inmobi|Lcom/inmobi/commons/core/utilities/g$a;-><init>()V")) {
            }
        }

        static void safedk_g$a_clinit_a56a7fdab8a6d70f2042d6aa9f3ff241() {
            a = a.class.getSimpleName();
        }

        @SuppressLint({"MissingPermission"})
        public void safedk_g$a_onReceive_94b12824b3f6d61ebfa4798bce8fdc14(Context p0, Intent p1) {
            NetworkInfo networkInfoConnectivityManagerGetActiveNetworkInfo;
            boolean z = true;
            if (p1 != null) {
                try {
                    if (safedk_Intent_getAction_830d35ee9f1cbab50142a5e61188aff0(p1) != null) {
                        if ("android.net.conn.CONNECTIVITY_CHANGE".equals(safedk_Intent_getAction_830d35ee9f1cbab50142a5e61188aff0(p1))) {
                            ConnectivityManager connectivityManager = (ConnectivityManager) p0.getSystemService("connectivity");
                            z = (connectivityManager == null || (networkInfoConnectivityManagerGetActiveNetworkInfo = inMobiNetworkBridge.connectivityManagerGetActiveNetworkInfo(connectivityManager)) == null || !inMobiNetworkBridge.networkInfoIsConnected(networkInfoConnectivityManagerGetActiveNetworkInfo)) ? false : true;
                        } else if (!"android.os.action.DEVICE_IDLE_MODE_CHANGED".equalsIgnoreCase(safedk_Intent_getAction_830d35ee9f1cbab50142a5e61188aff0(p1))) {
                            if (!"android.intent.action.USER_PRESENT".equals(safedk_Intent_getAction_830d35ee9f1cbab50142a5e61188aff0(p1))) {
                                z = false;
                            }
                        } else {
                            PowerManager powerManager = (PowerManager) p0.getSystemService("power");
                            if (powerManager == null || Build.VERSION.SDK_INT < 23 || !powerManager.isDeviceIdleMode()) {
                                z = false;
                            }
                        }
                        g.a(z, safedk_Intent_getAction_830d35ee9f1cbab50142a5e61188aff0(p1));
                        new StringBuilder().append(safedk_Intent_getAction_830d35ee9f1cbab50142a5e61188aff0(p1)).append(" Availability:").append(z);
                    }
                } catch (Exception e) {
                    new StringBuilder("SDK encountered unexpected error in SystemBroadReceiver.onReceive handler; ").append(e.getMessage());
                }
            }
        }
    }

    static /* synthetic */ void a(boolean z, String str) {
        CopyOnWriteArrayList<b> copyOnWriteArrayList = b.get(str);
        if (copyOnWriteArrayList == null) {
            return;
        }
        Iterator<b> it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            try {
                it.next().a(z);
            } catch (Exception e2) {
                new StringBuilder("SDK encountered unexpected error in SystemBroadcastObserver.onServiceChanged event handler; ").append(e2.getMessage());
            }
        }
    }
}
