package com.inmobi.signals.activityrecognition;

import android.content.Intent;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import com.inmobi.commons.core.utilities.e;
import com.inmobi.signals.p;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.inMobiThreadBridge;
import com.safedk.android.utils.Logger;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: ActivityRecognitionSampler.java */
/* JADX INFO: loaded from: classes2.dex */
public class b {
    private static final String b = null;
    private static final Object c = null;
    private static volatile b d;
    private static List<com.inmobi.signals.activityrecognition.a> e;
    public Handler a;
    private HandlerThread f;

    static {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/signals/activityrecognition/b;-><clinit>()V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/signals/activityrecognition/b;-><clinit>()V");
            safedk_b_clinit_e5519fa93d4bbe76f622f470ef86f734();
            startTimeStats.stopMeasure("Lcom/inmobi/signals/activityrecognition/b;-><clinit>()V");
        }
    }

    static void safedk_b_clinit_e5519fa93d4bbe76f622f470ef86f734() {
        b = b.class.getSimpleName();
        c = new Object();
    }

    public static b a() {
        b bVar = d;
        if (bVar == null) {
            synchronized (c) {
                bVar = d;
                if (bVar == null) {
                    bVar = new b();
                    d = bVar;
                }
            }
        }
        return bVar;
    }

    private b() {
        e = new ArrayList();
        this.f = new HandlerThread("ActivityRecognitionSampler");
        inMobiThreadBridge.threadStart(this.f);
        this.a = new a(this.f.getLooper());
    }

    public final void b() {
        if (e() && f() && this.a.hasMessages(0)) {
            ActivityRecognitionManager.b();
            this.a.removeMessages(0);
        }
    }

    public static List<com.inmobi.signals.activityrecognition.a> c() {
        return e;
    }

    public static void d() {
        e = new ArrayList();
    }

    /* JADX INFO: compiled from: ActivityRecognitionSampler.java */
    /* JADX INFO: loaded from: classes3.dex */
    static class a extends Handler {
        a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            switch (message.what) {
                case 0:
                    int iC = ActivityRecognitionManager.c();
                    String unused = b.b;
                    if (iC != -1) {
                        b.e.add(new com.inmobi.signals.activityrecognition.a(iC, System.currentTimeMillis()));
                    }
                    if (b.e.size() < p.a().a.a.s) {
                        sendEmptyMessageDelayed(0, p.a().a.a.r * 1000);
                    }
                    break;
            }
        }
    }

    public static boolean e() {
        return com.inmobi.commons.a.a.a() && e.a(com.inmobi.commons.a.a.b(), "signals", "com.google.android.gms.permission.ACTIVITY_RECOGNITION");
    }

    public static boolean f() {
        try {
            return com.inmobi.commons.a.a.b().getPackageManager().queryIntentServices(new Intent(com.inmobi.commons.a.a.b(), (Class<?>) ActivityRecognitionManager.class), 65536).size() > 0;
        } catch (Exception e2) {
            return false;
        }
    }
}
