package iqzone;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.smaato.soma.nativead.NativeAd;
import java.util.HashMap;
import java.util.Map;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* JADX INFO: compiled from: SmaatoRefreshedNativeAd.java */
/* JADX INFO: loaded from: classes3.dex */
public class cq implements ab {
    private static final Logger a = null;
    private final long b;
    private final kw<Void, fi> c;
    private final fo d;
    private final y e;
    private final Map<String, String> f;
    private final go g;
    private final NativeAd h;

    static {
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Liqzone/cq;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.IQzone")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.IQzone", "Liqzone/cq;-><clinit>()V");
            safedk_cq_clinit_4c6baca2ac6aacb844dfda52c2ea225f();
            startTimeStats.stopMeasure("Liqzone/cq;-><clinit>()V");
        }
    }

    static void safedk_cq_clinit_4c6baca2ac6aacb844dfda52c2ea225f() {
        a = LoggerFactory.getLogger(cq.class);
    }

    public cq(long loadedTime, kw<Void, fi> onStart, fo createdView, Map<String, String> properties, go listener, NativeAd inMobiNative) {
        this.h = inMobiNative;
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
        return new w(this.b, new t() { // from class: iqzone.cq.1
            @Override // iqzone.t
            public void a(fi launchType) {
            }

            @Override // iqzone.t
            public void b(fi launchType) {
                cq.a.debug("post impresssion");
                cq.this.c.a(launchType);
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

    public NativeAd a() {
        return this.h;
    }
}
