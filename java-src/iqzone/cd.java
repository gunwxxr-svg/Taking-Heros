package iqzone;

import android.app.Activity;
import android.content.Context;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* JADX INFO: compiled from: IronSourceSessionizer.java */
/* JADX INFO: loaded from: classes3.dex */
public class cd {
    private static final Logger b = null;
    public cc a;
    private final Context c;
    private final Map<String, String> d;
    private final fj e;
    private final String f;
    private final v g;
    private final ExecutorService h;
    private final String i;
    private boolean j;
    private Activity k;

    /* JADX INFO: compiled from: IronSourceSessionizer.java */
    /* JADX INFO: loaded from: classes5.dex */
    public interface a {
        void a();

        void a(boolean z);

        void b();
    }

    static {
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Liqzone/cd;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.IQzone")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.IQzone", "Liqzone/cd;-><clinit>()V");
            safedk_cd_clinit_cef0c957a1e4fa765911d73219c2a968();
            startTimeStats.stopMeasure("Liqzone/cd;-><clinit>()V");
        }
    }

    static void safedk_cd_clinit_cef0c957a1e4fa765911d73219c2a968() {
        b = LoggerFactory.getLogger(cd.class);
    }

    public cc a() {
        return this.a;
    }

    public cd(fj iQzoneContext, Context appContext, String appKey, String instanceID, Map<String, String> properties, v adSpec, ExecutorService bulkThreads) {
        this.e = iQzoneContext;
        this.c = appContext;
        this.f = appKey;
        this.i = instanceID;
        this.d = properties;
        this.g = adSpec;
        this.h = bulkThreads;
    }

    public synchronized void b() {
        b.debug("currentSession = " + this.a);
        b.debug("cantInit = " + this.j);
        b.debug("activity = " + this.k);
        if (this.a == null && !this.j) {
            this.a = new cc(this.e, this.g, this.c, this.f, this.i, this.d, this.h);
            this.a.a(this.k);
        }
    }

    public synchronized void c() {
        if (this.a != null) {
            this.a = null;
        }
    }

    public synchronized void a(Activity activity) {
        this.k = activity;
        if (this.a != null) {
            this.a.a(activity);
        }
    }
}
