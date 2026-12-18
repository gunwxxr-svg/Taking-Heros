package iqzone;

import com.ironsource.mediationsdk.server.HttpFunctions;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.tapjoy.TapjoyConstants;
import java.util.Timer;
import java.util.TimerTask;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* JADX INFO: compiled from: IPAddress.java */
/* JADX INFO: loaded from: classes4.dex */
public class hj {
    private static final Logger a = null;
    private static String b;
    private static Timer c;
    private static boolean d;

    static {
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Liqzone/hj;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.IQzone")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.IQzone", "Liqzone/hj;-><clinit>()V");
            safedk_hj_clinit_ee8a3b05c89c74a5ce992295a2f1e9a1();
            startTimeStats.stopMeasure("Liqzone/hj;-><clinit>()V");
        }
    }

    static void safedk_hj_clinit_ee8a3b05c89c74a5ce992295a2f1e9a1() {
        a = LoggerFactory.getLogger(hm.class);
        b = "";
        d = false;
    }

    public static void a() {
        if (!hk.a(b())) {
            a(true);
            c = new Timer();
            c.scheduleAtFixedRate(new TimerTask() { // from class: iqzone.hj.1
                @Override // java.util.TimerTask, java.lang.Runnable
                public void run() {
                    hj.a(true);
                }
            }, TapjoyConstants.SESSION_ID_INACTIVITY_TIME, TapjoyConstants.SESSION_ID_INACTIVITY_TIME);
        }
    }

    public static void a(boolean dontOverrideUpdate) {
        if (!dontOverrideUpdate || !d) {
            d = true;
            nf stopWatch = new nf();
            stopWatch.a();
            try {
                b = hk.a();
            } catch (lp e) {
                a.error(HttpFunctions.ERROR_PREFIX, (Throwable) e);
            }
            d = false;
            a.debug("TIMINGLOGS updateIPaddress: " + stopWatch.c());
        }
    }

    public static String b() {
        return b;
    }
}
