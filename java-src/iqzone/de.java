package iqzone;

import android.app.Activity;
import android.content.Context;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import java.util.concurrent.ExecutorService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* JADX INFO: compiled from: VungleAdModule.java */
/* JADX INFO: loaded from: classes3.dex */
public class de implements u {
    private static final Logger a = null;
    private final x b;
    private final fj c;
    private final df d;
    private final Context e;

    static {
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Liqzone/de;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.IQzone")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.IQzone", "Liqzone/de;-><clinit>()V");
            safedk_de_clinit_ef2b4e78cf76002fe49519b658ba7138();
            startTimeStats.stopMeasure("Liqzone/de;-><clinit>()V");
        }
    }

    static void safedk_de_clinit_ef2b4e78cf76002fe49519b658ba7138() {
        a = LoggerFactory.getLogger(de.class);
    }

    public de(fj context, x controlObject, ExecutorService bulkThreads) {
        this.c = context;
        this.b = controlObject;
        al androidIQzoneContext = (al) context;
        this.e = androidIQzoneContext.A();
        this.d = new df(this.e, context, controlObject);
    }

    public static void a(Activity activity) {
        df.a(activity);
    }

    @Override // iqzone.u
    public aa a() {
        return this.d;
    }
}
