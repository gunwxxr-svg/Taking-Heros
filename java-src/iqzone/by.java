package iqzone;

import android.app.Activity;
import android.content.Context;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* JADX INFO: compiled from: InMobiSessionizer.java */
/* JADX INFO: loaded from: classes3.dex */
public class by {
    private static final Logger a = null;
    private final String b;
    private final String c;
    private final Context d;
    private bx e;
    private boolean f;
    private Activity g;

    /* JADX INFO: compiled from: InMobiSessionizer.java */
    /* JADX INFO: loaded from: classes2.dex */
    public interface a {
        void a();

        void a(boolean z);

        void b();
    }

    static {
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Liqzone/by;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.IQzone")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.IQzone", "Liqzone/by;-><clinit>()V");
            safedk_by_clinit_0bf3dcfe3532954e1e2f6d3b6d5a4ee2();
            startTimeStats.stopMeasure("Liqzone/by;-><clinit>()V");
        }
    }

    static void safedk_by_clinit_0bf3dcfe3532954e1e2f6d3b6d5a4ee2() {
        a = LoggerFactory.getLogger(by.class);
    }

    public void a(Activity activity) {
        if (this.e != null) {
            this.e.b(activity);
            this.e = null;
        }
    }

    public synchronized boolean a() {
        return this.e != null ? this.e.c() : false;
    }

    public by(Context appContext, String accountID, String placementID) {
        this.d = appContext;
        this.b = accountID;
        this.c = placementID;
    }

    public synchronized bx b() {
        return this.e;
    }

    public synchronized void c() {
        if (this.e == null && !this.f) {
            this.e = new bx(this.d, this.b, this.c);
            if (this.g != null) {
                this.e.a(this.g);
            }
        }
    }

    public synchronized void d() {
        if (this.e != null) {
            this.e.a();
            this.e = null;
        }
    }

    public synchronized void b(Activity activity) {
        this.g = activity;
        if (this.e != null) {
            this.e.a(activity);
        }
    }

    public synchronized boolean e() {
        return this.e != null ? this.e.b() : false;
    }
}
