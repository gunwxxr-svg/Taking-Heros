package iqzone;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import java.util.HashMap;
import java.util.Map;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* JADX INFO: compiled from: HighlanderRefreshableLoadedAd.java */
/* JADX INFO: loaded from: classes3.dex */
public class iu implements ab {
    private static final Logger a = null;
    private final long b;
    private final kw<Void, fi> c;
    private final fo d;
    private final y e;
    private final Map<String, String> f;
    private go g = new go() { // from class: iqzone.iu.1
        @Override // iqzone.go
        public void a() {
        }

        @Override // iqzone.go
        public void b() {
        }
    };

    static {
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Liqzone/iu;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.IQzone")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.IQzone", "Liqzone/iu;-><clinit>()V");
            safedk_iu_clinit_6b472655652f7b08450877f23d5ef305();
            startTimeStats.stopMeasure("Liqzone/iu;-><clinit>()V");
        }
    }

    static void safedk_iu_clinit_6b472655652f7b08450877f23d5ef305() {
        a = LoggerFactory.getLogger(iu.class);
    }

    public iu(long loadedTime, kw<Void, fi> onStart, fo createdView, Map<String, String> properties) {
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

    public void a(go listener) {
        this.g = listener;
    }

    @Override // iqzone.ab
    public w getLoadedParams() {
        return new w(this.b, new t() { // from class: iqzone.iu.2
            @Override // iqzone.t
            public void a(fi launchType) {
            }

            @Override // iqzone.t
            public void b(fi launchType) {
                iu.a.debug("post impresssion");
                iu.this.c.a(launchType);
            }

            @Override // iqzone.t
            public void c(fi launchType) {
                iu.this.getPropertyStates().a("ON_DISMISSED", "true");
                iu.this.g.b();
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
