package iqzone;

import android.app.Activity;
import android.content.Context;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import java.util.concurrent.ExecutorService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* JADX INFO: compiled from: HyperMXAdModule.java */
/* JADX INFO: loaded from: classes3.dex */
public class bo implements u {
    private static final Logger a = null;
    private final x b;
    private final fj c;
    private final bp d;
    private final Context e;

    static {
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Liqzone/bo;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.IQzone")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.IQzone", "Liqzone/bo;-><clinit>()V");
            safedk_bo_clinit_5a1ee6e2721c9b4201ea23cce40e07ce();
            startTimeStats.stopMeasure("Liqzone/bo;-><clinit>()V");
        }
    }

    static void safedk_bo_clinit_5a1ee6e2721c9b4201ea23cce40e07ce() {
        a = LoggerFactory.getLogger(bo.class);
    }

    public bo(fj context, x controlObject, ExecutorService bulkThreads) {
        this.c = context;
        this.b = controlObject;
        al androidIQzoneContext = (al) context;
        this.e = androidIQzoneContext.A();
        this.d = new bp(this.e, context, controlObject);
    }

    public static void a(Activity activity) {
        bp.a(activity);
    }

    @Override // iqzone.u
    public aa a() {
        return this.d;
    }
}
