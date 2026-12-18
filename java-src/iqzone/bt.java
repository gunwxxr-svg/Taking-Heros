package iqzone;

import android.app.Activity;
import android.content.Context;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import java.util.concurrent.ExecutorService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* JADX INFO: compiled from: InMobiAdModule.java */
/* JADX INFO: loaded from: classes3.dex */
public class bt implements u {
    private static final Logger a = null;
    private final x b;
    private final fj c;
    private final bu d;
    private final Context e;

    static {
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Liqzone/bt;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.IQzone")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.IQzone", "Liqzone/bt;-><clinit>()V");
            safedk_bt_clinit_8359bd2b596584d7625aa513a88cf87c();
            startTimeStats.stopMeasure("Liqzone/bt;-><clinit>()V");
        }
    }

    static void safedk_bt_clinit_8359bd2b596584d7625aa513a88cf87c() {
        a = LoggerFactory.getLogger(bt.class);
    }

    public bt(fj context, x controlObject, ExecutorService bulkThreads) {
        this.c = context;
        this.b = controlObject;
        al androidIQzoneContext = (al) context;
        this.e = androidIQzoneContext.A();
        this.d = new bu(this.e, context, controlObject);
    }

    public static void a(Activity activity) {
        bu.a(activity);
    }

    @Override // iqzone.u
    public aa a() {
        return this.d;
    }
}
