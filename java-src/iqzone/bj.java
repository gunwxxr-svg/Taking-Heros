package iqzone;

import android.app.Activity;
import android.content.Context;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import java.util.Map;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* JADX INFO: compiled from: AppNextSessionizer.java */
/* JADX INFO: loaded from: classes3.dex */
public class bj {
    private static final Logger b = null;
    public bi a;
    private final Context c;
    private final String d;
    private final Map<String, String> e;
    private final String f;
    private Activity g;

    /* JADX INFO: compiled from: AppNextSessionizer.java */
    /* JADX INFO: loaded from: classes4.dex */
    public interface a {
    }

    static {
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Liqzone/bj;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.IQzone")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.IQzone", "Liqzone/bj;-><clinit>()V");
            safedk_bj_clinit_016cdfd349caa38318466f4668c7021b();
            startTimeStats.stopMeasure("Liqzone/bj;-><clinit>()V");
        }
    }

    static void safedk_bj_clinit_016cdfd349caa38318466f4668c7021b() {
        b = LoggerFactory.getLogger(bj.class);
    }

    public boolean a() {
        if (this.a != null) {
            return this.a.b();
        }
        return false;
    }

    public bj(Context appContext, String appID, String adType, Map<String, String> properties) {
        this.c = appContext;
        this.d = appID;
        this.f = adType;
        this.e = properties;
    }

    public synchronized void b() {
        if (this.a == null) {
            this.a = new bi(this.c, this.d, this.f, this.e);
            if (this.g != null) {
                this.a.a(this.g);
            }
        }
    }

    public synchronized void c() {
        if (this.a != null) {
            this.a = null;
        }
    }

    public synchronized void a(Activity activity) {
        this.g = activity;
        if (this.a != null) {
            this.a.a(activity);
        }
    }

    public synchronized void d() {
        this.g = null;
        if (this.a != null) {
            this.a.a(null);
        }
    }

    public synchronized boolean e() {
        return this.a != null ? this.a.a() : false;
    }
}
