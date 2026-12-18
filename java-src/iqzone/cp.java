package iqzone;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import java.util.HashMap;
import java.util.Map;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* JADX INFO: compiled from: SmaatoRefreshedBannerAd.java */
/* JADX INFO: loaded from: classes3.dex */
public class cp implements ab {
    private static final Logger a = null;
    private final long b;
    private final kw<Void, fi> c;
    private final fo d;
    private final y e;
    private final Map<String, String> f;
    private final go g;

    static {
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Liqzone/cp;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.IQzone")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.IQzone", "Liqzone/cp;-><clinit>()V");
            safedk_cp_clinit_980edff5fe48d98d5053bbf9ca320a79();
            startTimeStats.stopMeasure("Liqzone/cp;-><clinit>()V");
        }
    }

    static void safedk_cp_clinit_980edff5fe48d98d5053bbf9ca320a79() {
        a = LoggerFactory.getLogger(cp.class);
    }

    public cp(long loadedTime, kw<Void, fi> onStart, fo createdView, Map<String, String> properties, go listener) {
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
        return new w(this.b, new t() { // from class: iqzone.cp.1
            @Override // iqzone.t
            public void a(fi launchType) {
            }

            @Override // iqzone.t
            public void b(fi launchType) {
                cp.a.debug("post impresssion");
                cp.this.c.a(launchType);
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
}
