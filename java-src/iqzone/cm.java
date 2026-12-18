package iqzone;

import android.app.Activity;
import android.content.Context;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import java.util.concurrent.ExecutorService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* JADX INFO: compiled from: SmaatoAdModule.java */
/* JADX INFO: loaded from: classes3.dex */
public class cm implements u {
    private static final Logger a = null;
    private final x b;
    private final fj c;
    private final cn d;
    private final Context e;

    static {
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Liqzone/cm;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.IQzone")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.IQzone", "Liqzone/cm;-><clinit>()V");
            safedk_cm_clinit_5ff0dd32483b408830a8eee357b71a48();
            startTimeStats.stopMeasure("Liqzone/cm;-><clinit>()V");
        }
    }

    static void safedk_cm_clinit_5ff0dd32483b408830a8eee357b71a48() {
        a = LoggerFactory.getLogger(cm.class);
    }

    public cm(fj context, x controlObject, ExecutorService bulkThreads) {
        this.c = context;
        this.b = controlObject;
        al androidIQzoneContext = (al) context;
        this.e = androidIQzoneContext.A();
        this.d = new cn(this.e, context, controlObject);
    }

    public static void a(Activity activity) {
        cn.a(activity);
    }

    @Override // iqzone.u
    public aa a() {
        return this.d;
    }
}
