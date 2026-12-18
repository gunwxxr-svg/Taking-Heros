package iqzone;

import android.app.Activity;
import android.content.Context;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import java.util.Map;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* JADX INFO: compiled from: AppLovinSessionizer.java */
/* JADX INFO: loaded from: classes3.dex */
public class be {
    private static final Logger b = null;
    public bd a;
    private final Context c;
    private final String d;
    private final Map<String, String> e;
    private final fj f;
    private final String g;
    private final v h;
    private boolean i;
    private boolean j;
    private Activity k;

    /* JADX INFO: compiled from: AppLovinSessionizer.java */
    /* JADX INFO: loaded from: classes2.dex */
    public interface a {
        void a();

        void a(boolean z);

        void b();
    }

    static {
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Liqzone/be;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.IQzone")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.IQzone", "Liqzone/be;-><clinit>()V");
            safedk_be_clinit_c77051f056a793238e9af8bad41a2677();
            startTimeStats.stopMeasure("Liqzone/be;-><clinit>()V");
        }
    }

    static void safedk_be_clinit_c77051f056a793238e9af8bad41a2677() {
        b = LoggerFactory.getLogger(be.class);
    }

    public be(fj iQzoneContext, Context appContext, String sdkKey, String zoneID, Map<String, String> properties, v adSpec, boolean dontCheckLoaded) {
        this.i = dontCheckLoaded;
        this.f = iQzoneContext;
        this.c = appContext;
        this.g = sdkKey;
        this.d = zoneID;
        this.e = properties;
        this.h = adSpec;
    }

    public synchronized void a() {
        b.debug("currentSession = " + this.a);
        b.debug("cantInit = " + this.j);
        b.debug("activity = " + this.k);
        if (this.a == null && !this.j) {
            this.a = new bd(this.f, this.h, this.c, this.g, this.d, this.e, this.i);
            this.a.a(this.k);
        }
    }

    public synchronized void b() {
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

    public synchronized void c() {
        this.k = null;
        if (this.a != null) {
            this.a.a((Activity) null);
        }
    }
}
