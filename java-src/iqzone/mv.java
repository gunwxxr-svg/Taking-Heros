package iqzone;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* JADX INFO: compiled from: CachedPushProvider.java */
/* JADX INFO: loaded from: classes4.dex */
public class mv<T> implements my<T> {
    private static final Logger a = null;
    private final String b;
    private final mb<String, T> c;
    private final mz<T> d;
    private final mb<String, Boolean> e;
    private final String f;

    static {
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Liqzone/mv;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.IQzone")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.IQzone", "Liqzone/mv;-><clinit>()V");
            safedk_mv_clinit_6a29502399ff9cf1f93a3e3e9b06971b();
            startTimeStats.stopMeasure("Liqzone/mv;-><clinit>()V");
        }
    }

    static void safedk_mv_clinit_6a29502399ff9cf1f93a3e3e9b06971b() {
        a = LoggerFactory.getLogger(mv.class);
    }

    public mv(String key, mb<String, T> cache, mz<T> notInCacheProvider) {
        this(key, cache, notInCacheProvider, "provider-default");
    }

    public mv(String key, mb<String, T> cache, mz<T> notInCacheProvider, String logTag) {
        this.e = new mn();
        this.b = key;
        this.f = logTag;
        this.c = cache;
        this.d = notInCacheProvider;
    }

    @Override // iqzone.mz
    public T b() throws lp {
        T temp = this.c.a(this.b);
        if (temp != null) {
            return temp;
        }
        if (this.e.b(this.b) && !this.e.a(this.b).booleanValue()) {
            return null;
        }
        if (this.d != null) {
            T returnVal = this.d.b();
            this.c.a(this.b, returnVal);
            this.e.a(this.b, true);
            return returnVal;
        }
        this.e.a(this.b, false);
        return null;
    }

    @Override // iqzone.my
    public void a(T value) throws lp {
        this.c.a(this.b, value);
        this.e.a(this.b, Boolean.valueOf(value != null));
    }
}
