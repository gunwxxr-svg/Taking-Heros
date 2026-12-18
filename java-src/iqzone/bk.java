package iqzone;

import android.app.Activity;
import android.content.Context;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import java.util.concurrent.ExecutorService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* JADX INFO: compiled from: AvoCarrotAdModule.java */
/* JADX INFO: loaded from: classes3.dex */
public class bk implements u {
    private static final Logger a = null;
    private final x b;
    private final fj c;
    private final bl d;
    private final Context e;

    static {
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Liqzone/bk;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.IQzone")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.IQzone", "Liqzone/bk;-><clinit>()V");
            safedk_bk_clinit_7fb8238cfda9a3c640df2df6cb757f7f();
            startTimeStats.stopMeasure("Liqzone/bk;-><clinit>()V");
        }
    }

    static void safedk_bk_clinit_7fb8238cfda9a3c640df2df6cb757f7f() {
        a = LoggerFactory.getLogger(bk.class);
    }

    public bk(fj context, x controlObject, ExecutorService bulkThreads) {
        this.c = context;
        this.b = controlObject;
        al androidIQzoneContext = (al) context;
        this.e = androidIQzoneContext.A();
        this.d = new bl(this.e, context, controlObject);
    }

    public static void a(Activity activity) {
        bl.a(activity);
    }

    @Override // iqzone.u
    public aa a() {
        return this.d;
    }
}
