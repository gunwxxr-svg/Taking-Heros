package iqzone;

import android.app.Activity;
import android.content.Context;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import java.util.Map;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* JADX INFO: compiled from: VungleSessionizer.java */
/* JADX INFO: loaded from: classes3.dex */
public class di {
    private static final Logger b = null;
    public dh a;
    private final Context c;
    private final String d;
    private final boolean e;
    private final Map<String, String> f;
    private final String g;
    private boolean h;
    private Activity i;

    /* JADX INFO: compiled from: VungleSessionizer.java */
    /* JADX INFO: loaded from: classes2.dex */
    public interface a {
        void a();

        void a(boolean z);
    }

    static {
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Liqzone/di;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.IQzone")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.IQzone", "Liqzone/di;-><clinit>()V");
            safedk_di_clinit_80f68b4820bbe32bd50b745bc20ed65b();
            startTimeStats.stopMeasure("Liqzone/di;-><clinit>()V");
        }
    }

    static void safedk_di_clinit_80f68b4820bbe32bd50b745bc20ed65b() {
        b = LoggerFactory.getLogger(di.class);
    }

    public boolean a() {
        if (this.a != null) {
            return this.a.c();
        }
        return false;
    }

    public dh b() {
        return this.a;
    }

    public di(Context appContext, String appID, String placementID, boolean testMode, Map<String, String> properties) {
        this.c = appContext;
        this.d = appID;
        this.e = testMode;
        this.f = properties;
        this.g = placementID;
    }

    public synchronized void c() {
        if (this.a == null && !this.h) {
            this.a = new dh(this.c, this.d, this.g, this.e, this.f);
            if (this.i != null) {
                this.a.a(this.i);
            }
        }
    }

    public synchronized void d() {
        if (this.a != null) {
            this.a.a();
            this.a = null;
        }
    }

    public synchronized void a(Activity activity) {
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
        return this.a != null ? this.a.b() : false;
    }
}
