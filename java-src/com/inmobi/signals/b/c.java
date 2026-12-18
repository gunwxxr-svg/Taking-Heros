package com.inmobi.signals.b;

import android.annotation.SuppressLint;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.wifi.ScanResult;
import android.net.wifi.WifiManager;
import android.os.Handler;
import android.os.Looper;
import com.inmobi.signals.p;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: WifiScanner.java */
/* JADX INFO: loaded from: classes3.dex */
public class c {
    private static final String a = null;

    @SuppressLint({"StaticFieldLeak"})
    private static Context b;
    private static a c;
    private static Handler d;
    private static boolean e;
    private static final IntentFilter f = null;
    private static List<com.inmobi.signals.b.a> g;
    private static Runnable h;

    @SuppressLint({"WifiManagerPotentialLeak", "MissingPermission"})
    private static final BroadcastReceiver i = null;

    /* JADX INFO: compiled from: WifiScanner.java */
    /* JADX INFO: loaded from: classes2.dex */
    public interface a {
        void a();

        void a(List<com.inmobi.signals.b.a> list);
    }

    static {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/signals/b/c;-><clinit>()V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/signals/b/c;-><clinit>()V");
            safedk_c_clinit_9532f15e335fa4b6c88abaf2d78aba2e();
            startTimeStats.stopMeasure("Lcom/inmobi/signals/b/c;-><clinit>()V");
        }
    }

    static void safedk_c_clinit_9532f15e335fa4b6c88abaf2d78aba2e() {
        a = c.class.getSimpleName();
        b = null;
        c = null;
        d = null;
        e = false;
        f = new IntentFilter("android.net.wifi.SCAN_RESULTS");
        h = new Runnable() { // from class: com.inmobi.signals.b.c.1
            @Override // java.lang.Runnable
            public final void run() {
                a aVar = c.c;
                c.f();
                if (aVar != null) {
                    aVar.a();
                }
            }
        };
        i = new AnonymousClass2();
    }

    public static boolean a(a aVar) {
        b = com.inmobi.commons.a.a.b();
        return a(Looper.myLooper(), aVar);
    }

    public static List<com.inmobi.signals.b.a> a() {
        return g;
    }

    @SuppressLint({"MissingPermission"})
    private static synchronized boolean a(Looper looper, a aVar) {
        Context contextB;
        WifiManager wifiManager;
        boolean zStartScan;
        if (d == null && (contextB = com.inmobi.commons.a.a.b()) != null && (wifiManager = (WifiManager) contextB.getSystemService("wifi")) != null && wifiManager.isWifiEnabled()) {
            c = aVar;
            Handler handler = new Handler(looper);
            d = handler;
            handler.postDelayed(h, 10000L);
            if (!e) {
                e = true;
                b.registerReceiver(i, f, null, d);
            }
            zStartScan = wifiManager.startScan();
        } else {
            zStartScan = false;
        }
        return zStartScan;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static synchronized void f() {
        if (d != null) {
            d.removeCallbacks(h);
            if (e) {
                e = false;
                try {
                    b.unregisterReceiver(i);
                } catch (IllegalArgumentException e2) {
                }
            }
            d = null;
            c = null;
            b = null;
        }
    }

    /* JADX INFO: renamed from: com.inmobi.signals.b.c$2, reason: invalid class name */
    /* JADX INFO: compiled from: WifiScanner.java */
    /* JADX INFO: loaded from: classes4.dex */
    static class AnonymousClass2 extends BroadcastReceiver {
        /* JADX WARN: Illegal instructions before constructor call */
        AnonymousClass2() {
            Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/signals/b/c$2;-><init>()V");
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            this(startTimeStats);
            startTimeStats.stopMeasure("Lcom/inmobi/signals/b/c$2;-><init>()V");
        }

        @Override // android.content.BroadcastReceiver
        public final void onReceive(Context context, Intent intent) {
            Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/signals/b/c$2;->onReceive(Landroid/content/Context;Landroid/content/Intent;)V");
            if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/signals/b/c$2;->onReceive(Landroid/content/Context;Landroid/content/Intent;)V");
                safedk_c$2_onReceive_3a9532db281cc5476ae6bcd92d776048(context, intent);
                startTimeStats.stopMeasure("Lcom/inmobi/signals/b/c$2;->onReceive(Landroid/content/Context;Landroid/content/Intent;)V");
            }
        }

        private AnonymousClass2(StartTimeStats p1) {
            Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/signals/b/c$2;-><init>()V");
            if (DexBridge.startMeasureIfSDKEnabled("com.inmobi|Lcom/inmobi/signals/b/c$2;-><init>()V")) {
            }
        }

        public void safedk_c$2_onReceive_3a9532db281cc5476ae6bcd92d776048(Context p0, Intent p1) {
            com.inmobi.signals.b.a aVar;
            a aVar2 = c.c;
            WifiManager wifiManager = (WifiManager) c.b.getSystemService("wifi");
            c.f();
            if (aVar2 != null && wifiManager != null) {
                List<ScanResult> scanResults = wifiManager.getScanResults();
                int i = p.a().a.a.j;
                boolean zA = b.a(i);
                boolean zA2 = b.a(i, 1);
                ArrayList arrayList = new ArrayList();
                if (scanResults != null) {
                    for (ScanResult scanResult : scanResults) {
                        if (!b.a(zA, scanResult.SSID)) {
                            if (scanResult != null) {
                                com.inmobi.signals.b.a aVar3 = new com.inmobi.signals.b.a();
                                aVar3.a = b.a(scanResult.BSSID);
                                aVar3.b = zA2 ? null : scanResult.SSID;
                                aVar3.c = scanResult.level;
                                aVar = aVar3;
                            } else {
                                aVar = null;
                            }
                            arrayList.add(aVar);
                        }
                    }
                }
                List unused = c.g = arrayList;
                aVar2.a(c.g);
            }
        }
    }
}
