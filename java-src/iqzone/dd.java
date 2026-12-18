package iqzone;

import android.app.Activity;
import android.content.Context;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* JADX INFO: compiled from: UnitySessionizer.java */
/* JADX INFO: loaded from: classes3.dex */
public class dd {
    private static final Logger b = null;
    public dc a;
    private final Context c;
    private final Map<String, String> d;
    private final fj e;
    private final String f;
    private final v g;
    private final ExecutorService h;
    private boolean i;
    private Activity j;

    /* JADX INFO: compiled from: UnitySessionizer.java */
    /* JADX INFO: loaded from: classes4.dex */
    public interface a {
        void a();

        void a(boolean z);

        void b();
    }

    static {
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Liqzone/dd;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.IQzone")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.IQzone", "Liqzone/dd;-><clinit>()V");
            safedk_dd_clinit_7af67571fc39fa87692ec53741677761();
            startTimeStats.stopMeasure("Liqzone/dd;-><clinit>()V");
        }
    }

    static void safedk_dd_clinit_7af67571fc39fa87692ec53741677761() {
        b = LoggerFactory.getLogger(dd.class);
    }

    public void a(Activity activity) {
        if (this.a != null) {
            this.a.b(activity);
            this.a = null;
        }
    }

    public boolean a() {
        if (this.a != null) {
            return this.a.b();
        }
        return false;
    }

    public dc b() {
        return this.a;
    }

    public dd(fj iQzoneContext, Context appContext, String appKey, Map<String, String> properties, v adSpec, ExecutorService bulkThreads) {
        this.e = iQzoneContext;
        this.c = appContext;
        this.f = appKey;
        this.d = properties;
        this.g = adSpec;
        this.h = bulkThreads;
    }

    public synchronized void c() {
        b.debug("currentSession = " + this.a);
        b.debug("cantInit = " + this.i);
        b.debug("activity = " + this.j);
        if (this.a == null && !this.i) {
            this.a = new dc(this.e, this.g, this.c, this.f, this.d, this.h);
            this.a.a(this.j);
        }
    }

    public synchronized void d() {
        if (this.a != null) {
            this.a = null;
        }
    }

    public synchronized void b(Activity activity) {
        this.j = activity;
        if (this.a != null) {
            this.a.a(activity);
        }
    }

    public synchronized void e() {
        this.j = null;
        if (this.a != null) {
            this.a.a((Activity) null);
        }
    }

    public synchronized boolean f() {
        return this.a != null ? this.a.a() : false;
    }
}
