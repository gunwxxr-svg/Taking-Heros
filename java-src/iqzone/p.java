package iqzone;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.IQzoneThreadBridge;
import com.safedk.android.utils.Logger;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: compiled from: InterstitialSpaceManager.java */
/* JADX INFO: loaded from: classes5.dex */
public class p {
    private static final Map<Integer, q> a = null;
    private static volatile int b;
    private static final ExecutorService c = null;

    static {
        Logger.d("IQzone|SafeDK: Execution> Liqzone/p;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.IQzone")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.IQzone", "Liqzone/p;-><clinit>()V");
            safedk_p_clinit_a6c35a599fc4a2bf215338101f381584();
            startTimeStats.stopMeasure("Liqzone/p;-><clinit>()V");
        }
    }

    static void safedk_p_clinit_a6c35a599fc4a2bf215338101f381584() {
        a = new HashMap();
        c = Executors.newSingleThreadExecutor();
    }

    public static synchronized int a(q space) {
        final int mySession = b + 1;
        b = mySession;
        IQzoneThreadBridge.executorExecute(c, new Runnable() { // from class: iqzone.p.1
            @Override // java.lang.Runnable
            public void run() {
                try {
                    Thread.sleep(10000L);
                    p.a(mySession);
                } catch (InterruptedException e) {
                }
            }
        });
        a.put(Integer.valueOf(mySession), space);
        return b;
    }

    public static synchronized q a(int session) {
        q weak;
        weak = a.remove(Integer.valueOf(session));
        if (weak == null) {
            weak = null;
        }
        return weak;
    }
}
