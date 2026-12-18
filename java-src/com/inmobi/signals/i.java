package com.inmobi.signals;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import com.inmobi.signals.activityrecognition.ActivityRecognitionManager;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.analytics.events.NetworkStatsEvent;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.inMobiThreadBridge;
import com.safedk.android.utils.Logger;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: compiled from: IceCollector.java */
/* JADX INFO: loaded from: classes4.dex */
class i {
    private static final String b = null;
    a a;

    static {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/signals/i;-><clinit>()V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/signals/i;-><clinit>()V");
            safedk_i_clinit_1fd5b9b6aad14b198e103893f3b03dd9();
            startTimeStats.stopMeasure("Lcom/inmobi/signals/i;-><clinit>()V");
        }
    }

    static void safedk_i_clinit_1fd5b9b6aad14b198e103893f3b03dd9() {
        b = i.class.getSimpleName();
    }

    i() {
        HandlerThread handlerThread = new HandlerThread("DataCollectionHandler");
        inMobiThreadBridge.threadStart(handlerThread);
        this.a = new a(handlerThread.getLooper());
    }

    public final synchronized void a() {
        this.a.b = false;
        if (!this.a.hasMessages(3)) {
            this.a.removeMessages(2);
            this.a.sendEmptyMessage(1);
        }
    }

    /* JADX INFO: compiled from: IceCollector.java */
    /* JADX INFO: loaded from: classes3.dex */
    static class a extends Handler {
        private List<m> a;
        private boolean b;

        a(Looper looper) {
            super(looper);
            this.a = new ArrayList();
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            boolean z = false;
            switch (message.what) {
                case 1:
                    String unused = i.b;
                    sendEmptyMessage(3);
                    break;
                case 2:
                    String unused2 = i.b;
                    com.inmobi.signals.activityrecognition.b.a().b();
                    removeMessages(3);
                    sendEmptyMessage(4);
                    break;
                case 3:
                    String unused3 = i.b;
                    if (this.b) {
                        sendEmptyMessage(2);
                    } else {
                        q.b bVar = p.a().a.a;
                        if (bVar.q && bVar.a) {
                            com.inmobi.signals.activityrecognition.b bVarA = com.inmobi.signals.activityrecognition.b.a();
                            if (com.inmobi.signals.activityrecognition.b.e() && com.inmobi.signals.activityrecognition.b.f() && !bVarA.a.hasMessages(0)) {
                                ActivityRecognitionManager.a();
                                bVarA.a.sendEmptyMessage(0);
                            }
                        } else {
                            com.inmobi.signals.activityrecognition.b.a().b();
                        }
                        final m mVar = new m();
                        mVar.a = com.inmobi.signals.b.b.a();
                        mVar.c = n.a().d();
                        q.b bVar2 = p.a().a.a;
                        if (!(bVar2.k && bVar2.a)) {
                            a(mVar);
                        } else {
                            if (com.inmobi.commons.a.a.a()) {
                                String[] strArr = {"android.permission.ACCESS_WIFI_STATE", "android.permission.CHANGE_WIFI_STATE", "android.permission.ACCESS_COARSE_LOCATION"};
                                int i = 0;
                                while (true) {
                                    if (i >= 3) {
                                        z = true;
                                    } else if (com.inmobi.commons.core.utilities.e.a(com.inmobi.commons.a.a.b(), "signals", strArr[i])) {
                                        i++;
                                    }
                                }
                            }
                            if (!z || !com.inmobi.signals.b.c.a(new com.inmobi.signals.b.c.a() { // from class: com.inmobi.signals.i.a.1
                                @Override // com.inmobi.signals.b.c.a
                                public final void a() {
                                    String unused4 = i.b;
                                    a.this.a(mVar);
                                }

                                @Override // com.inmobi.signals.b.c.a
                                public final void a(List<com.inmobi.signals.b.a> list) {
                                    String unused4 = i.b;
                                    mVar.b = list;
                                    a.this.a(mVar);
                                }
                            })) {
                                a(mVar);
                            }
                        }
                        sendEmptyMessageDelayed(3, p.a().a.a.b * 1000);
                    }
                    break;
                case 4:
                    l lVar = new l();
                    lVar.a = n.a().c();
                    lVar.c = this.a;
                    o.a();
                    lVar.b = o.b();
                    com.inmobi.signals.activityrecognition.b.a();
                    lVar.d = com.inmobi.signals.activityrecognition.b.c();
                    q.b bVar3 = p.a().a.a;
                    final j jVar = new j(new k(bVar3.e, bVar3.f, bVar3.g, p.a().d(), lVar));
                    inMobiThreadBridge.threadStart(new Thread(new Runnable() { // from class: com.inmobi.signals.j.1
                        AnonymousClass1() {
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            int i2 = 0;
                            while (i2 <= j.this.b.a) {
                                String unused4 = j.a;
                                long jElapsedRealtime = SystemClock.elapsedRealtime();
                                com.inmobi.commons.core.network.d dVarA = new com.inmobi.commons.core.network.e(j.this.b).a();
                                try {
                                    o.a().a(j.this.b.e());
                                    o.a().b(dVarA.c());
                                    o.a().c(SystemClock.elapsedRealtime() - jElapsedRealtime);
                                } catch (Exception e) {
                                    String unused5 = j.a;
                                    new StringBuilder("Error in setting request-response data size. ").append(e.getMessage());
                                }
                                if (dVarA.a()) {
                                    String unused6 = j.a;
                                    i2++;
                                    if (i2 > j.this.b.a) {
                                        try {
                                            com.inmobi.commons.core.e.b.a().a(new com.inmobi.commons.core.e.f("signals", "RetryCountExceeded"));
                                            return;
                                        } catch (Exception e2) {
                                            String unused7 = j.a;
                                            new StringBuilder("Error in submitting telemetry event : (").append(e2.getMessage()).append(")");
                                            return;
                                        }
                                    }
                                    try {
                                        Thread.sleep(j.this.b.b * 1000);
                                    } catch (InterruptedException e3) {
                                        String unused8 = j.a;
                                    }
                                } else {
                                    String unused9 = j.a;
                                    try {
                                        HashMap map = new HashMap();
                                        map.put("url", j.this.b.o);
                                        map.put(NetworkStatsEvent.b, Long.valueOf(SystemClock.elapsedRealtime() - 0));
                                        map.put("payloadSize", Long.valueOf(j.this.b.e() + dVarA.c()));
                                        com.inmobi.commons.core.e.b.a();
                                        com.inmobi.commons.core.e.b.a("signals", "NICElatency", map);
                                        HashMap map2 = new HashMap();
                                        map2.put("sessionId", com.inmobi.commons.core.utilities.b.h.a().a);
                                        o oVarA = o.a();
                                        map2.put("totalWifiSentBytes", Long.valueOf(oVarA.a));
                                        map2.put("totalWifiReceivedBytes", Long.valueOf(oVarA.b));
                                        map2.put("totalCarrierSentBytes", Long.valueOf(oVarA.c));
                                        map2.put("totalCarrierReceivedBytes", Long.valueOf(oVarA.d));
                                        map2.put("totalNetworkTime", Long.valueOf(oVarA.e));
                                        com.inmobi.commons.core.e.b.a();
                                        com.inmobi.commons.core.e.b.a("signals", "SDKNetworkStats", map2);
                                        return;
                                    } catch (Exception e4) {
                                        String unused10 = j.a;
                                        new StringBuilder("Error in submitting telemetry event : (").append(e4.getMessage()).append(")");
                                        return;
                                    }
                                }
                            }
                        }
                    }));
                    com.inmobi.signals.activityrecognition.b.a();
                    com.inmobi.signals.activityrecognition.b.d();
                    this.a = new ArrayList();
                    break;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void a(m mVar) {
            if (this.a != null) {
                if ((mVar.a == null && mVar.b == null) ? false : true) {
                    this.a.add(mVar);
                    if (this.a.size() > p.a().a.a.d) {
                        try {
                            com.inmobi.commons.core.e.b.a().a(new com.inmobi.commons.core.e.f("signals", "SampleSizeExceeded"));
                        } catch (Exception e) {
                            String unused = i.b;
                            new StringBuilder("Error in submitting telemetry event : (").append(e.getMessage()).append(")");
                        }
                        while (this.a.size() > p.a().a.a.d) {
                            this.a.remove(0);
                        }
                    }
                }
            }
        }
    }
}
