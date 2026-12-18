package iqzone;

import android.app.Activity;
import android.content.Context;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import java.util.Map;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* JADX INFO: compiled from: AdMobSessionizer.java */
/* JADX INFO: loaded from: classes3.dex */
public class ay {
    private static final Logger b = null;
    public ax a;
    private final Context c;
    private final String d;
    private final boolean e;
    private final Map<String, String> f;
    private boolean g;
    private Activity h;

    /* JADX INFO: compiled from: AdMobSessionizer.java */
    /* JADX INFO: loaded from: classes2.dex */
    public interface a {
        void a();

        void a(boolean z);

        void b();
    }

    static {
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Liqzone/ay;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.IQzone")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.IQzone", "Liqzone/ay;-><clinit>()V");
            safedk_ay_clinit_58857c073a3546afbc26966116e6c396();
            startTimeStats.stopMeasure("Liqzone/ay;-><clinit>()V");
        }
    }

    static void safedk_ay_clinit_58857c073a3546afbc26966116e6c396() {
        b = LoggerFactory.getLogger(ay.class);
    }

    public void a(Activity activity) {
        if (this.a != null) {
            this.a.b(activity);
            this.a = null;
        }
    }

    public boolean a() {
        if (this.a != null) {
            return this.a.c();
        }
        return false;
    }

    public ay(Context appContext, String appID, boolean testMode, Map<String, String> properties) {
        this.c = appContext;
        this.d = appID;
        this.e = testMode;
        this.f = properties;
    }

    public synchronized void b() {
        if (this.a == null && !this.g) {
            this.a = new ax(this.c, this.d, this.e, this.f);
            if (this.h != null) {
                this.a.a(this.h);
            }
        }
    }

    public synchronized void c() {
        if (this.a != null) {
            this.a.a();
            this.a = null;
        }
    }

    public synchronized void d() {
        if (this.a != null) {
            this.a = null;
        }
    }

    public synchronized void b(Activity activity) {
        this.h = activity;
        if (this.a != null) {
            this.a.a(activity);
        }
    }

    public synchronized void e() {
        this.h = null;
        if (this.a != null) {
            this.a.a((Activity) null);
        }
    }

    public synchronized void a(a listener) {
        if (this.a != null) {
            this.a.a(listener);
        }
    }

    public synchronized boolean f() {
        return this.a != null ? this.a.b() : false;
    }
}
