package com.appnext.base.receivers.imp;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import com.appnext.base.a.b.c;
import com.appnext.base.b;
import com.appnext.base.b.l;
import com.appnext.base.receivers.a;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.AppNextThreadBridge;
import com.safedk.android.utils.Logger;
import java.util.Calendar;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class scron extends a {
    public static final String he = null;
    public static final String iB = null;
    private static final String iC = "0500";
    private static final String iD = "0900";
    private static final int iE = 3;
    private static final String iF = "max";
    private static final String iG = "start";
    private static final String iH = "end";
    private c gP;
    private long iI;
    private long iJ;
    private int iK;

    static {
        Logger.d("AppNext|SafeDK: Execution> Lcom/appnext/base/receivers/imp/scron;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.appnext")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.appnext", "Lcom/appnext/base/receivers/imp/scron;-><clinit>()V");
            safedk_scron_clinit_c826989f2bec0852810290c0578b6e89();
            startTimeStats.stopMeasure("Lcom/appnext/base/receivers/imp/scron;-><clinit>()V");
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public scron() {
        Logger.d("AppNext|SafeDK: Execution> Lcom/appnext/base/receivers/imp/scron;-><init>()V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(startTimeStats);
        startTimeStats.stopMeasure("Lcom/appnext/base/receivers/imp/scron;-><init>()V");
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
        Logger.d("AppNext|SafeDK: Execution> Lcom/appnext/base/receivers/imp/scron;->onReceive(Landroid/content/Context;Landroid/content/Intent;)V");
        if (!DexBridge.isSDKEnabled("com.appnext")) {
            super.onReceive(context, intent);
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.appnext", "Lcom/appnext/base/receivers/imp/scron;->onReceive(Landroid/content/Context;Landroid/content/Intent;)V");
        safedk_scron_onReceive_7d4e24177c14bee845bc9583a5032cc4(context, intent);
        startTimeStats.stopMeasure("Lcom/appnext/base/receivers/imp/scron;->onReceive(Landroid/content/Context;Landroid/content/Intent;)V");
    }

    static void safedk_scron_clinit_c826989f2bec0852810290c0578b6e89() {
        he = scron.class.getSimpleName();
        iB = scron.class.getSimpleName() + "temp";
    }

    private scron(StartTimeStats p1) {
        Logger.d("AppNext|SafeDK: Execution> Lcom/appnext/base/receivers/imp/scron;-><init>()V");
        if (DexBridge.startMeasureIfSDKEnabled("com.appnext|Lcom/appnext/base/receivers/imp/scron;-><init>()V")) {
            this.gP = com.appnext.base.a.a.aM().aR().ac(he);
            ci();
            cj();
        }
    }

    @Override // com.appnext.base.receivers.a, com.appnext.base.receivers.c
    public boolean hasPermission() {
        return true;
    }

    @Override // com.appnext.base.receivers.a
    public IntentFilter getBRFilter() {
        try {
            if (!hasPermission()) {
                return null;
            }
            IntentFilter intentFilter = new IntentFilter();
            safedk_IntentFilter_addAction_aa6dd695748b33fe53df15cb44487985(intentFilter, "android.intent.action.SCREEN_ON");
            safedk_IntentFilter_addAction_aa6dd695748b33fe53df15cb44487985(intentFilter, "android.intent.action.SCREEN_OFF");
            return intentFilter;
        } catch (Throwable th) {
            b.a(th);
            return null;
        }
    }

    public void safedk_scron_onReceive_7d4e24177c14bee845bc9583a5032cc4(Context p0, final Intent p1) {
        super.onReceive(p0, p1);
        l.k("Receiver", he);
        AppNextThreadBridge.threadStart(new Thread(new Runnable() { // from class: com.appnext.base.receivers.imp.scron.1
            public static String safedk_Intent_getAction_830d35ee9f1cbab50142a5e61188aff0(Intent p2) {
                Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->getAction()Ljava/lang/String;");
                return p2 == null ? (String) DexBridge.generateEmptyObject("Ljava/lang/String;") : p2.getAction();
            }

            @Override // java.lang.Runnable
            public void run() {
                try {
                    if (scron.this.ch() && "android.intent.action.SCREEN_ON".equals(safedk_Intent_getAction_830d35ee9f1cbab50142a5e61188aff0(p1))) {
                        scron.this.a(scron.he, "true", com.appnext.base.b.c.a.Boolean);
                        com.appnext.base.a.a.aM().aP().a(new com.appnext.base.a.b.b(scron.iB, "true", com.appnext.base.b.c.a.Boolean.getType()));
                    }
                } catch (Throwable th) {
                    b.a(th);
                }
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean ch() {
        return cl() && !ck();
    }

    private void ci() {
        String strE = iC;
        String strE2 = iD;
        if (this.gP != null) {
            strE = this.gP.e("start", iC);
            strE2 = this.gP.e("end", iD);
        }
        this.iI = g(strE, iC);
        this.iJ = g(strE2, iD);
    }

    private long g(String str, String str2) {
        if (str != null && str.length() == 4 && str.matches("[0-9]+")) {
            str2 = str;
        }
        return b(Integer.valueOf(str2.substring(0, 2)).intValue(), Integer.valueOf(str2.substring(2, 4)).intValue());
    }

    private long b(int i, int i2) {
        Calendar calendar = Calendar.getInstance();
        calendar.set(11, i);
        calendar.set(12, i2);
        calendar.set(13, 0);
        return calendar.getTimeInMillis();
    }

    private void cj() {
        this.iK = 3;
        if (this.gP != null) {
            this.iK = this.gP.b(iF, 3);
        }
    }

    private boolean ck() {
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(this.iI);
        long timeInMillis = calendar.getTimeInMillis();
        List<com.appnext.base.a.b.b> listC = com.appnext.base.a.a.aM().aP().c(iB, timeInMillis);
        com.appnext.base.a.a.aM().aP().b(iB, timeInMillis);
        return listC != null && listC.size() >= this.iK;
    }

    private boolean cl() {
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(System.currentTimeMillis());
        long timeInMillis = calendar.getTimeInMillis();
        return timeInMillis >= this.iI && timeInMillis <= this.iJ;
    }
}
