package iqzone;

import android.app.Activity;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import java.util.HashMap;
import java.util.Map;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* JADX INFO: compiled from: HyperMXRefreshedAd.java */
/* JADX INFO: loaded from: classes3.dex */
public class bq implements ab {
    private static final Logger a = null;
    private final long b;
    private final kw<Void, fi> c;
    private final fo d;
    private final y e;
    private final Map<String, String> f;
    private final go g;
    private final kw<Void, Activity> h;
    private br i;

    static {
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Liqzone/bq;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.IQzone")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.IQzone", "Liqzone/bq;-><clinit>()V");
            safedk_bq_clinit_7710fa7c43af6c0366ba73739d4a7c1d();
            startTimeStats.stopMeasure("Liqzone/bq;-><clinit>()V");
        }
    }

    static void safedk_bq_clinit_7710fa7c43af6c0366ba73739d4a7c1d() {
        a = LoggerFactory.getLogger(bq.class);
    }

    public bq(long loadedTime, kw<Void, fi> onStart, fo createdView, Map<String, String> properties, go listener, kw<Void, Activity> runCallback, br session) {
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
        return new w(this.b, new t() { // from class: iqzone.bq.1
            @Override // iqzone.t
            public void a(fi launchType) {
            }

            @Override // iqzone.t
            public void b(fi launchType) {
                bq.a.debug("post impresssion");
                bq.this.c.a(launchType);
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

    public br a() {
        return this.i;
    }
}
