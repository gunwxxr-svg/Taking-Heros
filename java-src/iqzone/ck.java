package iqzone;

import android.app.Activity;
import android.content.Context;
import com.adcolony.sdk.AdColonyAppOptions;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* JADX INFO: compiled from: MoPubSessionizer.java */
/* JADX INFO: loaded from: classes3.dex */
public class ck {
    private static final Logger b = null;
    public cj a;
    private final Context c;
    private final Map<String, String> d;
    private final fj e;
    private final String f;
    private final String g;
    private final v h;
    private final ExecutorService i;
    private boolean j;
    private Activity k;

    /* JADX INFO: compiled from: MoPubSessionizer.java */
    public interface a {
        void a();

        void a(boolean z);

        void b();
    }

    static {
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Liqzone/ck;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.IQzone")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.IQzone", "Liqzone/ck;-><clinit>()V");
            safedk_ck_clinit_86d448da15bd1230cd615a9107d35a48();
            startTimeStats.stopMeasure("Liqzone/ck;-><clinit>()V");
        }
    }

    static void safedk_ck_clinit_86d448da15bd1230cd615a9107d35a48() {
        b = LoggerFactory.getLogger(ck.class);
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

    public cj b() {
        return this.a;
    }

    public ck(fj iQzoneContext, Context appContext, String adUnitID, String mopubCustomerID, Map<String, String> properties, v adSpec, ExecutorService bulkThreads) {
        this.e = iQzoneContext;
        this.c = appContext;
        this.f = adUnitID;
        this.g = mopubCustomerID;
        this.d = properties;
        this.h = adSpec;
        this.i = bulkThreads;
    }

    public synchronized void c() {
        b.debug("currentSession = " + this.a);
        b.debug("cantInit = " + this.j);
        b.debug("activity = " + this.k);
        if (this.a == null && !this.j) {
            this.a = new cj(this.e, this.h, this.c, this.f, this.g, this.d, this.i);
            this.a.a(this.k);
        }
    }

    public synchronized void d() {
        if (this.a != null) {
            this.a = null;
        }
    }

    public synchronized void b(Activity activity) {
        this.k = activity;
        if (this.a != null) {
            this.a.a(activity);
        }
    }

    public synchronized void e() {
        this.k = null;
        if (this.a != null) {
            this.a.a((Activity) null);
        }
    }

    public synchronized boolean f() {
        b.debug(AdColonyAppOptions.MOPUB, "MoPub isAdAvailable currentSession = " + this.a);
        return this.a != null ? this.a.a() : false;
    }
}
