package iqzone;

import android.app.Activity;
import android.content.Context;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import java.util.concurrent.ExecutorService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* JADX INFO: compiled from: TapJoyAdModule.java */
/* JADX INFO: loaded from: classes3.dex */
public class cu implements u {
    private static final Logger a = null;
    private final x b;
    private final fj c;
    private final cv d;
    private final Context e;

    static {
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Liqzone/cu;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.IQzone")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.IQzone", "Liqzone/cu;-><clinit>()V");
            safedk_cu_clinit_9232f387d13237146395ead62d7d240e();
            startTimeStats.stopMeasure("Liqzone/cu;-><clinit>()V");
        }
    }

    static void safedk_cu_clinit_9232f387d13237146395ead62d7d240e() {
        a = LoggerFactory.getLogger(cu.class);
    }

    public cu(fj context, x controlObject, ExecutorService bulkThreads) {
        this.c = context;
        this.b = controlObject;
        al androidIQzoneContext = (al) context;
        this.e = androidIQzoneContext.A();
        this.d = new cv(this.e, context, controlObject);
    }

    public static void a(Activity activity) {
        cv.a(activity);
    }

    @Override // iqzone.u
    public aa a() {
        return this.d;
    }
}
