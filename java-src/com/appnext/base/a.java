package com.appnext.base;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.support.v4.app.NotificationCompat;
import android.text.TextUtils;
import com.appnext.base.a.b.c;
import com.appnext.base.b.d;
import com.appnext.base.b.e;
import com.appnext.base.b.i;
import com.appnext.base.b.k;
import com.appnext.base.b.l;
import com.appnext.base.services.OperationService;
import com.appnext.base.services.ReceiverService;
import com.google.android.bee7.repackaged.exoplayer.C;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class a {
    public static final String TAG = null;
    private static volatile a fL;

    static {
        Logger.d("AppNext|SafeDK: Execution> Lcom/appnext/base/a;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.appnext")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.appnext", "Lcom/appnext/base/a;-><clinit>()V");
            safedk_a_clinit_02151b2cb6ff71bffddfe3f4fa700c0b();
            startTimeStats.stopMeasure("Lcom/appnext/base/a;-><clinit>()V");
        }
    }

    public static boolean safedk_Context_stopService_f60757daec328825131785a4ae686bda(Context p0, Intent p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Context;->stopService(Landroid/content/Intent;)Z");
        if (p1 == null) {
            return false;
        }
        return p0.stopService(p1);
    }

    public static Intent safedk_Intent_putExtra_123208af15330635a9d4be1224cecaa0(Intent p0, String p1, String p2) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;");
        return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.putExtra(p1, p2);
    }

    static void safedk_a_clinit_02151b2cb6ff71bffddfe3f4fa700c0b() {
        TAG = a.class.getSimpleName();
    }

    public static a aI() {
        if (fL == null) {
            synchronized (a.class) {
                if (fL == null) {
                    fL = new a();
                }
            }
        }
        return fL;
    }

    private a() {
    }

    public void a(List<c> list) {
        for (c cVar : list) {
            if (cVar != null) {
                String strBf = cVar.bf();
                l.k(" *** stop *** ", strBf);
                if (!TextUtils.isEmpty(strBf)) {
                    PendingIntent service = PendingIntent.getService(d.getContext(), strBf.hashCode(), new Intent(d.getContext(), (Class<?>) OperationService.class), C.SAMPLE_FLAG_DECODE_ONLY);
                    if (service != null) {
                        ((AlarmManager) d.getContext().getSystemService(NotificationCompat.CATEGORY_ALARM)).cancel(service);
                    }
                }
            }
        }
        safedk_Context_stopService_f60757daec328825131785a4ae686bda(d.getContext(), new Intent(d.getContext(), (Class<?>) OperationService.class));
        safedk_Context_stopService_f60757daec328825131785a4ae686bda(d.getContext(), new Intent(d.getContext(), (Class<?>) ReceiverService.class));
        com.appnext.base.operations.d.bG().bH();
    }

    public void aJ() {
        aL();
        aK();
    }

    private void aK() {
        try {
            List<c> listCz = e.cy().cz();
            if (listCz != null) {
                for (c cVar : listCz) {
                    if (cVar != null && !com.appnext.base.b.c.jt.equalsIgnoreCase(cVar.bc())) {
                        String key = cVar.getKey();
                        if (!k.a(key, "interval", cVar)) {
                            l.k(key, " *** No Permission ***");
                        } else {
                            Intent intent = new Intent(d.getContext(), (Class<?>) OperationService.class);
                            if (com.appnext.base.b.c.jx.equalsIgnoreCase(cVar.ba())) {
                                long jI = k.i(cVar.bb(), cVar.bc());
                                if (!"time".equalsIgnoreCase(cVar.bc())) {
                                    long j = i.cE().getLong(key + i.jY, 0L);
                                    long j2 = jI + j;
                                    if (!cVar.be().equalsIgnoreCase(com.appnext.base.b.c.jv)) {
                                        k.a(d.getContext(), OperationService.class, Math.max(j2, System.currentTimeMillis()), cVar);
                                    } else if (j == 0) {
                                        safedk_Intent_putExtra_123208af15330635a9d4be1224cecaa0(intent, com.appnext.base.b.c.jn, key);
                                        k.a(d.getContext(), intent);
                                    }
                                } else if (jI > 0) {
                                    k.a(d.getContext(), OperationService.class, jI, cVar);
                                }
                            }
                        }
                    }
                }
            }
        } catch (Throwable th) {
            b.a(th);
            l.k(TAG, th.toString());
        }
    }

    private void aL() {
        k.a(d.getContext(), new Intent(d.getContext(), (Class<?>) ReceiverService.class));
    }

    public void a(c cVar) {
        safedk_Intent_putExtra_123208af15330635a9d4be1224cecaa0(new Intent(d.getContext(), (Class<?>) OperationService.class), com.appnext.base.b.c.jn, cVar.getKey());
        k.a(d.getContext(), OperationService.class, k.i(cVar.bb(), cVar.bc()) + System.currentTimeMillis(), cVar);
    }
}
