package iqzone;

import android.app.Activity;
import android.content.Context;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import java.util.concurrent.ExecutorService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* JADX INFO: compiled from: AppLovinAdModule.java */
/* JADX INFO: loaded from: classes3.dex */
public class az implements u {
    private static final Logger a = null;
    private final x b;
    private final fj c;
    private final ba d;
    private final Context e;

    static {
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Liqzone/az;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.IQzone")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.IQzone", "Liqzone/az;-><clinit>()V");
            safedk_az_clinit_ed10e30be3e26f9f2971858ed400e57c();
            startTimeStats.stopMeasure("Liqzone/az;-><clinit>()V");
        }
    }

    static void safedk_az_clinit_ed10e30be3e26f9f2971858ed400e57c() {
        a = LoggerFactory.getLogger(az.class);
    }

    public az(fj context, x controlObject, ExecutorService bulkThreads) {
        this.c = context;
        this.b = controlObject;
        al androidIQzoneContext = (al) context;
        this.e = androidIQzoneContext.A();
        this.d = new ba(this.e, context, controlObject);
    }

    public static void a(Activity activity) {
        ba.a(activity);
    }

    @Override // iqzone.u
    public aa a() {
        return this.d;
    }
}
