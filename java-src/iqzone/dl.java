package iqzone;

import android.app.Activity;
import android.content.Context;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import java.util.concurrent.ExecutorService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* JADX INFO: compiled from: YuMeAdModule.java */
/* JADX INFO: loaded from: classes3.dex */
public class dl implements u {
    private static final Logger a = null;
    private final x b;
    private final fj c;
    private final dm d;
    private final Context e;

    static {
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Liqzone/dl;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.IQzone")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.IQzone", "Liqzone/dl;-><clinit>()V");
            safedk_dl_clinit_1726e9730f5051d370f33070436a4ef5();
            startTimeStats.stopMeasure("Liqzone/dl;-><clinit>()V");
        }
    }

    static void safedk_dl_clinit_1726e9730f5051d370f33070436a4ef5() {
        a = LoggerFactory.getLogger(dl.class);
    }

    public dl(fj context, x controlObject, ExecutorService bulkThreads) {
        this.c = context;
        this.b = controlObject;
        al androidIQzoneContext = (al) context;
        this.e = androidIQzoneContext.A();
        this.d = new dm(this.e, context, controlObject);
    }

    public static void a(Activity activity) {
        a.debug("YuMe setActivity");
        dm.a(activity);
    }

    @Override // iqzone.u
    public aa a() {
        return this.d;
    }
}
