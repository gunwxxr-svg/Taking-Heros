package iqzone;

import android.app.Activity;
import android.content.Context;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import java.util.Map;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* JADX INFO: compiled from: HyperMXSessionizer.java */
/* JADX INFO: loaded from: classes3.dex */
public class bs {
    private static final Logger b = null;
    public br a;
    private final Context c;
    private final String d;
    private final String e;
    private final String f;
    private final Map<String, String> g;
    private boolean h;
    private Activity i;

    /* JADX INFO: compiled from: HyperMXSessionizer.java */
    public interface a {
        void a(boolean z);
    }

    static {
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Liqzone/bs;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.IQzone")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.IQzone", "Liqzone/bs;-><clinit>()V");
            safedk_bs_clinit_6cb6a6366ba4d1ebf5b6fd2738a454fe();
            startTimeStats.stopMeasure("Liqzone/bs;-><clinit>()V");
        }
    }

    static void safedk_bs_clinit_6cb6a6366ba4d1ebf5b6fd2738a454fe() {
        b = LoggerFactory.getLogger(bs.class);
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

    public br b() {
        return this.a;
    }

    public bs(Context appContext, String distributorID, String propertyID, String userID, Map<String, String> properties) {
        this.c = appContext;
        this.d = distributorID;
        this.e = propertyID;
        this.f = userID;
        this.g = properties;
    }

    public synchronized void c() {
        if (this.a == null && !this.h) {
            this.a = new br(this.c, this.d, this.e, this.f, this.g);
            if (this.i != null) {
                this.a.a(this.i);
            }
        }
    }

    public synchronized void d() {
        if (this.a != null) {
            this.a = null;
        }
    }

    public synchronized void b(Activity activity) {
        this.i = activity;
        if (this.a != null) {
            this.a.a(activity);
        }
    }

    public synchronized void e() {
        this.i = null;
        if (this.a != null) {
            this.a.a((Activity) null);
        }
    }

    public synchronized boolean f() {
        return this.a != null ? this.a.a() : false;
    }
}
