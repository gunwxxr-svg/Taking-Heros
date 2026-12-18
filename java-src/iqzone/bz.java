package iqzone;

import android.app.Activity;
import android.content.Context;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import java.util.concurrent.ExecutorService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* JADX INFO: compiled from: IronSourceAdModule.java */
/* JADX INFO: loaded from: classes3.dex */
public class bz implements u {
    private static final Logger a = null;
    private final x b;
    private final fj c;
    private final ca d;
    private final Context e;

    static {
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Liqzone/bz;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.IQzone")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.IQzone", "Liqzone/bz;-><clinit>()V");
            safedk_bz_clinit_a5f0e0c9d6b4cb2d60c1b280ea83abd8();
            startTimeStats.stopMeasure("Liqzone/bz;-><clinit>()V");
        }
    }

    static void safedk_bz_clinit_a5f0e0c9d6b4cb2d60c1b280ea83abd8() {
        a = LoggerFactory.getLogger(bz.class);
    }

    public bz(fj context, x controlObject, ExecutorService bulkThreads) {
        this.c = context;
        this.b = controlObject;
        al androidIQzoneContext = (al) context;
        this.e = androidIQzoneContext.A();
        this.d = new ca(this.e, context, controlObject, bulkThreads);
    }

    public static void a(Activity activity) {
        ca.a(activity);
    }

    @Override // iqzone.u
    public aa a() {
        return this.d;
    }
}
