package iqzone;

import android.app.Activity;
import android.content.Context;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import java.util.Map;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* JADX INFO: compiled from: SmaatoSessionizer.java */
/* JADX INFO: loaded from: classes3.dex */
public class cs {
    private static final Logger a = null;
    private final String b;
    private final String c;
    private final Context d;
    private final boolean e;
    private final Map<String, String> f;
    private cr g;
    private boolean h;
    private Activity i;

    /* JADX INFO: compiled from: SmaatoSessionizer.java */
    /* JADX INFO: loaded from: classes2.dex */
    public interface a {
        void a();

        void a(boolean z);
    }

    static {
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Liqzone/cs;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.IQzone")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.IQzone", "Liqzone/cs;-><clinit>()V");
            safedk_cs_clinit_7219b5e6184b2ab1bdaca017820ae6a3();
            startTimeStats.stopMeasure("Liqzone/cs;-><clinit>()V");
        }
    }

    static void safedk_cs_clinit_7219b5e6184b2ab1bdaca017820ae6a3() {
        a = LoggerFactory.getLogger(cs.class);
    }

    public void a(Activity activity) {
        if (this.g != null) {
            this.g.b(activity);
            this.g = null;
        }
    }

    public synchronized boolean a() {
        return this.g != null ? this.g.c() : false;
    }

    public void b() {
        if (this.g != null) {
            this.g.a();
        }
    }

    public cs(Context appContext, String adSpaceID, String publisherID, boolean video, Map<String, String> parsedParams) {
        this.f = parsedParams;
        this.e = video;
        this.d = appContext;
        this.b = adSpaceID;
        this.c = publisherID;
    }

    public synchronized cr c() {
        return this.g;
    }

    public synchronized void d() {
        if (this.g == null && !this.h) {
            this.g = new cr(this.d, this.b, this.c, this.e, this.f);
            if (this.i != null) {
                this.g.a(this.i);
            }
        }
    }

    public synchronized void e() {
        if (this.g != null) {
            this.g.a();
            this.g = null;
        }
    }

    public synchronized void b(Activity activity) {
        this.i = activity;
        if (this.g != null) {
            this.g.a(activity);
        }
    }

    public synchronized void f() {
        this.i = null;
        if (this.g != null) {
            this.g.a((Activity) null);
        }
    }

    public synchronized boolean g() {
        return this.g != null ? this.g.b() : false;
    }
}
