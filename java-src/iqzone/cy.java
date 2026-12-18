package iqzone;

import android.app.Activity;
import android.content.Context;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import java.util.Map;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* JADX INFO: compiled from: TapJoySessionizer.java */
/* JADX INFO: loaded from: classes3.dex */
public class cy {
    private static final Logger b = null;
    public cx a;
    private final Context c;
    private final Map<String, String> d;
    private final String e;
    private final String f;
    private final boolean g;
    private final boolean h;
    private final boolean i;
    private Activity j;

    /* JADX INFO: compiled from: TapJoySessionizer.java */
    /* JADX INFO: loaded from: classes4.dex */
    public interface a {
        void a();

        void a(boolean z);

        void b();
    }

    static {
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Liqzone/cy;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.IQzone")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.IQzone", "Liqzone/cy;-><clinit>()V");
            safedk_cy_clinit_533a8f2aca90f3775ad4cc6bc6b600f0();
            startTimeStats.stopMeasure("Liqzone/cy;-><clinit>()V");
        }
    }

    static void safedk_cy_clinit_533a8f2aca90f3775ad4cc6bc6b600f0() {
        b = LoggerFactory.getLogger(cy.class);
    }

    public boolean a() {
        if (this.a != null) {
            return this.a.b();
        }
        return false;
    }

    public cx b() {
        return this.a;
    }

    public cy(Context appContext, String sdkKey, String placementName, boolean isVideo, Map<String, String> properties, boolean bunk, boolean logs) {
        this.i = logs;
        this.g = isVideo;
        this.f = placementName;
        this.c = appContext;
        this.e = sdkKey;
        this.d = properties;
        this.h = bunk;
    }

    public synchronized void c() {
        if (this.a == null) {
            this.a = new cx(this.c, this.e, this.f, this.g, this.d, this.h, this.i);
            if (this.j != null) {
                this.a.a(this.j);
            }
        }
    }

    public synchronized void d() {
        if (this.a != null) {
            this.a = null;
        }
    }

    public synchronized void a(Activity activity) {
        this.j = activity;
        if (this.a != null) {
            this.a.a(activity);
        }
    }

    public synchronized boolean e() {
        return this.a != null ? this.a.a() : false;
    }
}
