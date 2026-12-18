package iqzone;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import java.util.HashMap;
import java.util.Map;
import java.util.TreeMap;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* JADX INFO: compiled from: MemoryCache.java */
/* JADX INFO: loaded from: classes4.dex */
public class mn<Key, Value> extends ms<Key, Value> implements mb<Key, Value> {
    private static final Logger a = null;
    private final lt<Value, Integer> b;
    private final TreeMap<Long, Map<Key, Value>> c;
    private final Map<Key, Long> d;
    private final int e;
    private int f;

    static {
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Liqzone/mn;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.IQzone")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.IQzone", "Liqzone/mn;-><clinit>()V");
            safedk_mn_clinit_9f3725357c70cd25348fc72955a0ac36();
            startTimeStats.stopMeasure("Liqzone/mn;-><clinit>()V");
        }
    }

    static void safedk_mn_clinit_9f3725357c70cd25348fc72955a0ac36() {
        a = LoggerFactory.getLogger(mn.class);
    }

    public mn() {
        this(new lt<Value, Integer>() { // from class: iqzone.mn.1
            @Override // iqzone.lt
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public Integer b(Value old) throws lp {
                return 0;
            }

            @Override // iqzone.lt
            public Value a(Integer newVal) throws lp {
                return null;
            }
        }, -1);
    }

    public mn(lt<Value, Integer> sizer, int maxSize) {
        this.c = new TreeMap<>();
        this.d = new HashMap();
        if (sizer == null) {
            throw new NullPointerException("<MemoryCache><1>, Size cannot be null");
        }
        this.b = sizer;
        this.e = maxSize;
    }

    @Override // iqzone.mt
    public Value a(Key key) throws lp {
        Long insertionTime = this.d.get(key);
        if (insertionTime == null) {
            return null;
        }
        Map<Key, Value> insertedValues = this.c.get(insertionTime);
        return insertedValues.get(key);
    }

    @Override // iqzone.mb
    public void a() {
        this.c.clear();
        this.d.clear();
        this.f = 0;
    }

    @Override // iqzone.mb
    public void c(Key key) {
        if (key == null) {
            throw new NullPointerException("<MemoryCache><2>, Key cannot be null");
        }
        Long insertionTime = this.d.get(key);
        if (insertionTime != null) {
            Map<Key, Value> insertedValues = this.c.get(insertionTime);
            Value value = insertedValues.get(key);
            if (value != null) {
                try {
                    int size = this.b.b(value).intValue();
                    insertedValues.remove(key);
                    this.f -= size;
                    if (insertedValues.size() == 0) {
                        this.c.remove(insertionTime);
                    }
                } catch (lp e) {
                    a.error("<MemoryCache><3>, What the heck?");
                    throw new RuntimeException("<MemoryCache><4>, " + e);
                }
            }
            this.d.remove(key);
        }
    }

    @Override // iqzone.mb
    public void a(Key key, Value value) {
        if (value == null) {
            throw new NullPointerException("<MemoryCache><5>, value cannot be null this isn't a map");
        }
        if (key == null) {
            throw new NullPointerException("<MemoryCache><6>, Key cannot be null");
        }
        long time = System.currentTimeMillis();
        Long insertionTime = this.d.get(key);
        if (insertionTime != null) {
            this.c.get(insertionTime).remove(key);
        } else {
            try {
                int size = this.b.b(value).intValue();
                this.f += size;
            } catch (lp e) {
                a.error("<MemoryCache><7>, ERROR:", (Throwable) e);
                throw new RuntimeException("<MemoryCache><8>, " + e);
            }
        }
        this.d.put(key, Long.valueOf(time));
        Map<Key, Value> entries = this.c.get(Long.valueOf(time));
        if (entries == null) {
            entries = new HashMap<>();
            this.c.put(Long.valueOf(time), entries);
        }
        entries.put(key, value);
        if (this.f > this.e && this.e >= 0) {
            nf watch = new nf();
            watch.a();
            while (this.f > this.e && this.e >= 0 && this.c.size() != 0) {
                Long firstKey = this.c.firstKey();
                Map<Key, Value> firstValues = this.c.get(firstKey);
                if (firstValues.size() == 0) {
                    this.c.remove(firstKey);
                } else {
                    Key toRemove = firstValues.keySet().iterator().next();
                    c(toRemove);
                }
            }
        }
    }
}
