package iqzone;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* JADX INFO: compiled from: CachedResourceLoader.java */
/* JADX INFO: loaded from: classes4.dex */
public class mq<Key, Value> implements mt<Key, Value> {
    private static final Logger a = null;
    private final mb<Key, Value> b;
    private final mb<Key, Boolean> c;
    private final mt<Key, Value> d;
    private final String e = null;

    static {
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Liqzone/mq;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.IQzone")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.IQzone", "Liqzone/mq;-><clinit>()V");
            safedk_mq_clinit_1c577d7de603b695ae5157469dd3bb74();
            startTimeStats.stopMeasure("Liqzone/mq;-><clinit>()V");
        }
    }

    static void safedk_mq_clinit_1c577d7de603b695ae5157469dd3bb74() {
        a = LoggerFactory.getLogger(mq.class);
    }

    public mq(mt<Key, Value> internal, mb<Key, Value> valueCache, mb<Key, Boolean> searchCache) {
        this.b = valueCache;
        this.c = searchCache;
        this.d = internal;
    }

    @Override // iqzone.mt
    public boolean b(Key key) throws lp {
        if (key == null) {
            throw new NullPointerException("<CachedResourceLoader><1>, key cannot be null");
        }
        Boolean searchCacheValue = this.c.a(key);
        if (this.e != null) {
            a.info("search cache for " + this.e + " key " + key + " was " + searchCacheValue);
        }
        if (searchCacheValue != null) {
            return searchCacheValue.booleanValue();
        }
        Value value = this.b.a(key);
        if (value != null) {
            return true;
        }
        boolean returnVal = this.d.b(key);
        this.c.a(key, Boolean.valueOf(returnVal));
        return returnVal;
    }

    @Override // iqzone.mt
    public Value a(Key key) throws lp {
        if (key == null) {
            throw new NullPointerException("<CachedResourceLoader><2>, key cannot be null");
        }
        Value cachedValue = this.b.a(key);
        if (this.e != null) {
            a.info("get cache for " + this.e + " key " + key + " was " + cachedValue);
        }
        if (cachedValue != null) {
            return cachedValue;
        }
        Boolean searchVal = this.c.a(key);
        if (searchVal != null) {
            if (searchVal.booleanValue()) {
                return c(key);
            }
            return null;
        }
        Value returnVal = c(key);
        return returnVal;
    }

    private Value c(Key key) throws lp {
        if (key == null) {
            throw new NullPointerException("<CachedResourceLoader><3>, key cannot be null");
        }
        Value returnVal = this.d.a(key);
        if (returnVal == null) {
            this.c.a(key, false);
            return null;
        }
        this.c.a(key, true);
        this.b.a(key, returnVal);
        return this.b.a(key);
    }
}
