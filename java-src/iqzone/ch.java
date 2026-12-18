package iqzone;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import java.util.HashMap;
import java.util.Map;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* JADX INFO: compiled from: MoPubRefreshedBannerAd.java */
/* JADX INFO: loaded from: classes3.dex */
public class ch implements ab {
    private static final Logger a = null;
    private final long b;
    private final kw<Void, fi> c;
    private final fo d;
    private final y e;
    private final Map<String, String> f;
    private final go g;

    static {
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Liqzone/ch;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.IQzone")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.IQzone", "Liqzone/ch;-><clinit>()V");
            safedk_ch_clinit_518c2d39abb814ebc150f65cec576d8b();
            startTimeStats.stopMeasure("Liqzone/ch;-><clinit>()V");
        }
    }

    static void safedk_ch_clinit_518c2d39abb814ebc150f65cec576d8b() {
        a = LoggerFactory.getLogger(ch.class);
    }

    public ch(long loadedTime, kw<Void, fi> onStart, fo createdView, Map<String, String> properties, go listener) {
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
        return new w(this.b, new t() { // from class: iqzone.ch.1
            @Override // iqzone.t
            public void a(fi launchType) {
            }

            @Override // iqzone.t
            public void b(fi launchType) {
                ch.a.debug("post impresssion");
                ch.this.c.a(launchType);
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
