package iqzone;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* JADX INFO: compiled from: ValueConvertingCache.java */
/* JADX INFO: loaded from: classes4.dex */
public class mp<Key, Value, OldValue> implements mb<Key, Value> {
    private static final Logger a = null;
    private final mb<Key, OldValue> b;
    private final lt<Value, OldValue> c;

    static {
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Liqzone/mp;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.IQzone")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.IQzone", "Liqzone/mp;-><clinit>()V");
            safedk_mp_clinit_7a350da8cc1ab51ade061e09b27a99f7();
            startTimeStats.stopMeasure("Liqzone/mp;-><clinit>()V");
        }
    }

    static void safedk_mp_clinit_7a350da8cc1ab51ade061e09b27a99f7() {
        a = LoggerFactory.getLogger(mp.class);
    }

    public mp(mb<Key, OldValue> internal, lt<Value, OldValue> converter) {
        if (converter == null) {
            throw new NullPointerException("<ValueConvertingCache><1>, converter must not be null");
        }
        if (internal == null) {
            throw new NullPointerException("<ValueConvertingCache><2>, Internal must not be null");
        }
        this.c = converter;
        this.b = internal;
    }

    @Override // iqzone.mt
    public boolean b(Key key) throws lp {
        return this.b.b(key);
    }

    @Override // iqzone.mt
    public Value a(Key key) throws lp {
        OldValue bytes = this.b.a(key);
        if (bytes == null) {
            return null;
        }
        return this.c.a(bytes);
    }

    @Override // iqzone.mb
    public void a() throws lp {
        this.b.a();
    }

    @Override // iqzone.mb
    public void c(Key key) throws lp {
        this.b.c(key);
    }

    @Override // iqzone.mb
    public void a(Key key, Value value) throws lp {
        this.b.a(key, this.c.b(value));
    }
}
