package iqzone;

import android.app.Activity;
import android.content.Context;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import java.util.concurrent.ExecutorService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* JADX INFO: compiled from: AppNextAdModule.java */
/* JADX INFO: loaded from: classes3.dex */
public class bf implements u {
    private static final Logger a = null;
    private final x b;
    private final fj c;
    private final bg d;
    private final Context e;

    static {
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Liqzone/bf;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.IQzone")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.IQzone", "Liqzone/bf;-><clinit>()V");
            safedk_bf_clinit_2a341216f129bda0fe8b267b2be326b1();
            startTimeStats.stopMeasure("Liqzone/bf;-><clinit>()V");
        }
    }

    static void safedk_bf_clinit_2a341216f129bda0fe8b267b2be326b1() {
        a = LoggerFactory.getLogger(bf.class);
    }

    public bf(fj context, x controlObject, ExecutorService bulkThreads) {
        this.c = context;
        this.b = controlObject;
        al androidIQzoneContext = (al) context;
        this.e = androidIQzoneContext.A();
        this.d = new bg(this.e, context, controlObject);
    }

    public static void a(Activity activity) {
        bg.a(activity);
    }

    @Override // iqzone.u
    public aa a() {
        return this.d;
    }
}
