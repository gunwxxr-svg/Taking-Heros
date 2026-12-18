package iqzone;

import android.app.Activity;
import android.content.Context;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import java.util.concurrent.ExecutorService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* JADX INFO: compiled from: AdColonyAdModule.java */
/* JADX INFO: loaded from: classes3.dex */
public class ap implements u {
    private static final Logger a = null;
    private final x b;
    private final fj c;
    private final aq d;
    private final Context e;

    static {
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Liqzone/ap;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.IQzone")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.IQzone", "Liqzone/ap;-><clinit>()V");
            safedk_ap_clinit_6ab2a6cdc0c2980a86d9ffac81b8824e();
            startTimeStats.stopMeasure("Liqzone/ap;-><clinit>()V");
        }
    }

    static void safedk_ap_clinit_6ab2a6cdc0c2980a86d9ffac81b8824e() {
        a = LoggerFactory.getLogger(ap.class);
    }

    public ap(fj context, x controlObject, ExecutorService bulkThreads) {
        this.c = context;
        this.b = controlObject;
        al androidIQzoneContext = (al) context;
        this.e = androidIQzoneContext.A();
        this.d = new aq(this.e, context, controlObject);
    }

    public static void a(Activity activity) {
        aq.a(activity);
    }

    @Override // iqzone.u
    public aa a() {
        return this.d;
    }
}
