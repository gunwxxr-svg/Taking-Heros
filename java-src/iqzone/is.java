package iqzone;

import com.p002iqzone.p003postitial.CoreValues;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import java.util.concurrent.ExecutorService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* JADX INFO: compiled from: HighlanderModule.java */
/* JADX INFO: loaded from: classes3.dex */
public class is implements u {
    private static final Logger a = null;
    private final x b;
    private final fj c;
    private final it d;

    static {
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Liqzone/is;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.IQzone")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.IQzone", "Liqzone/is;-><clinit>()V");
            safedk_is_clinit_5eeb036743a324eb36ca4fa5f0943b86();
            startTimeStats.stopMeasure("Liqzone/is;-><clinit>()V");
        }
    }

    static void safedk_is_clinit_5eeb036743a324eb36ca4fa5f0943b86() {
        a = LoggerFactory.getLogger(is.class);
    }

    public is(fj context, x controlObject, ExecutorService bulkThreads) {
        this.c = context;
        this.b = controlObject;
        this.d = new it(context, controlObject, b(), c(), bulkThreads);
    }

    @Override // iqzone.u
    public aa a() {
        return this.d;
    }

    public String b() {
        return CoreValues.getCV();
    }

    public int c() {
        return CoreValues.getPI();
    }
}
