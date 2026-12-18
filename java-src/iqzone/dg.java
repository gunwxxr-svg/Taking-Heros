package iqzone;

import android.app.Activity;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import java.util.HashMap;
import java.util.Map;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* JADX INFO: compiled from: VungleRefreshedAd.java */
/* JADX INFO: loaded from: classes3.dex */
public class dg implements ab {
    private static final Logger a = null;
    private final long b;
    private final kw<Void, fi> c;
    private final fo d;
    private final y e;
    private final Map<String, String> f;
    private final go g;
    private final kw<Void, Activity> h;
    private dh i;

    static {
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Liqzone/dg;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.IQzone")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.IQzone", "Liqzone/dg;-><clinit>()V");
            safedk_dg_clinit_4b355dbc385a8a5a73961bb63feaa325();
            startTimeStats.stopMeasure("Liqzone/dg;-><clinit>()V");
        }
    }

    static void safedk_dg_clinit_4b355dbc385a8a5a73961bb63feaa325() {
        a = LoggerFactory.getLogger(dg.class);
    }

    public dg(long loadedTime, kw<Void, fi> onStart, fo createdView, Map<String, String> properties, go listener, kw<Void, Activity> runCallback, dh session) {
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
        return new w(this.b, new t() { // from class: iqzone.dg.1
            @Override // iqzone.t
            public void a(fi launchType) {
            }

            @Override // iqzone.t
            public void b(fi launchType) {
                dg.a.debug("post impresssion");
                dg.this.c.a(launchType);
            }

            @Override // iqzone.t
            public void c(fi launchType) {
                dg.this.i.a();
                dg.this.i = null;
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

    public dh a() {
        return this.i;
    }
}
