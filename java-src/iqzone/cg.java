package iqzone;

import android.app.Activity;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import java.util.HashMap;
import java.util.Map;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* JADX INFO: compiled from: MoPubRefreshedAd.java */
/* JADX INFO: loaded from: classes3.dex */
public class cg implements ab {
    private static final Logger a = null;
    private final long b;
    private final kw<Void, fi> c;
    private final fo d;
    private final y e;
    private final Map<String, String> f;
    private final go g;
    private final kw<Void, Activity> h;
    private cj i;

    static {
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Liqzone/cg;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.IQzone")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.IQzone", "Liqzone/cg;-><clinit>()V");
            safedk_cg_clinit_2b37474ca28f9f88837016114ba0fa72();
            startTimeStats.stopMeasure("Liqzone/cg;-><clinit>()V");
        }
    }

    static void safedk_cg_clinit_2b37474ca28f9f88837016114ba0fa72() {
        a = LoggerFactory.getLogger(cg.class);
    }

    public cg(long loadedTime, kw<Void, fi> onStart, fo createdView, Map<String, String> properties, go listener, kw<Void, Activity> runCallback, cj session) {
        this.i = session;
        this.h = runCallback;
        this.g = listener;
        this.e = new y(new HashMap(properties));
        this.d = createdView;
        this.b = loadedTime;
        this.c = onStart;
        this.f = new HashMap(properties);
    }

    @Override // iqzone.ab
    public go getListener() {
        return this.g;
    }

    @Override // iqzone.ab
    public w getLoadedParams() {
        return new w(this.b, new t() { // from class: iqzone.cg.1
            @Override // iqzone.t
            public void a(fi launchType) {
            }

            @Override // iqzone.t
            public void b(fi launchType) {
                cg.a.debug("post impresssion");
                cg.this.c.a(launchType);
            }

            @Override // iqzone.t
            public void c(fi launchType) {
            }
        });
    }

    @Override // iqzone.ab
    public boolean expires() {
        return !this.f.containsKey("NOT_EXPIRING_AD");
    }

    @Override // iqzone.ab
    public fo adView() {
        return this.d;
    }

    @Override // iqzone.ab
    public y getPropertyStates() {
        return this.e;
    }

    public void a(Activity activity) {
        this.h.a(activity);
    }

    public cj a() {
        return this.i;
    }
}
