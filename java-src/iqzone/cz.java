package iqzone;

import android.app.Activity;
import android.content.Context;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import java.util.concurrent.ExecutorService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* JADX INFO: compiled from: UnityAdModule.java */
/* JADX INFO: loaded from: classes3.dex */
public class cz implements u {
    private static final Logger a = null;
    private final x b;
    private final fj c;
    private final da d;
    private final Context e;

    static {
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Liqzone/cz;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.IQzone")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.IQzone", "Liqzone/cz;-><clinit>()V");
            safedk_cz_clinit_478aab5728343f1284c362707605ba5e();
            startTimeStats.stopMeasure("Liqzone/cz;-><clinit>()V");
        }
    }

    static void safedk_cz_clinit_478aab5728343f1284c362707605ba5e() {
        a = LoggerFactory.getLogger(cz.class);
    }

    public cz(fj context, x controlObject, ExecutorService bulkThreads) {
        this.c = context;
        this.b = controlObject;
        al androidIQzoneContext = (al) context;
        this.e = androidIQzoneContext.A();
        this.d = new da(this.e, context, controlObject, bulkThreads);
    }

    public static void a(Activity activity) {
        da.a(activity);
    }

    @Override // iqzone.u
    public aa a() {
        return this.d;
    }
}
