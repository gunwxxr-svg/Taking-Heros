package iqzone;

import android.app.Activity;
import android.content.Context;
import com.p002iqzone.android.nativeads.BaseIQZoneNativeViewBinder;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import java.util.concurrent.ExecutorService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* JADX INFO: compiled from: MoPubAdModule.java */
/* JADX INFO: loaded from: classes3.dex */
public class ce implements u {
    private static final Logger a = null;
    private final x b;
    private final fj c;
    private final cf d;
    private final Context e;

    static {
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Liqzone/ce;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.IQzone")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.IQzone", "Liqzone/ce;-><clinit>()V");
            safedk_ce_clinit_7fabb0ed0df662bb89e9781757c48a04();
            startTimeStats.stopMeasure("Liqzone/ce;-><clinit>()V");
        }
    }

    static void safedk_ce_clinit_7fabb0ed0df662bb89e9781757c48a04() {
        a = LoggerFactory.getLogger(ce.class);
    }

    public ce(fj context, x controlObject, ExecutorService bulkThreads, BaseIQZoneNativeViewBinder iqZoneNativeViewBinder) {
        this.c = context;
        this.b = controlObject;
        al androidIQzoneContext = (al) context;
        this.e = androidIQzoneContext.A();
        this.d = new cf(this.e, context, controlObject, bulkThreads, iqZoneNativeViewBinder);
    }

    public static void a(Activity activity) {
        cf.a(activity);
    }

    @Override // iqzone.u
    public aa a() {
        return this.d;
    }
}
