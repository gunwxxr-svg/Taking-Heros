package iqzone;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import java.io.Serializable;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* JADX INFO: compiled from: FilePersistedMaxSizeCache.java */
/* JADX INFO: loaded from: classes4.dex */
public class mh<Value> implements mb<String, Value> {
    private static final Logger a = null;
    private final long b;
    private final mb<String, Value> c;
    private final mb<String, Serializable> d;
    private final lt<Integer, Value> e;

    static {
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Liqzone/mh;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.IQzone")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.IQzone", "Liqzone/mh;-><clinit>()V");
            safedk_mh_clinit_1f8dc5df847db27200c3bf481520cb4b();
            startTimeStats.stopMeasure("Liqzone/mh;-><clinit>()V");
        }
    }

    static void safedk_mh_clinit_1f8dc5df847db27200c3bf481520cb4b() {
        a = LoggerFactory.getLogger(mh.class);
    }

    @Override // iqzone.mt
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public boolean b(String key) throws lp {
        return this.c.b(key);
    }

    @Override // iqzone.mt
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public Value a(String key) throws lp {
        return this.c.a(key);
    }

    @Override // iqzone.mb
    public void a() throws lp {
        this.d.a();
        this.c.a();
        this.d.a("currentSize", 0);
    }

    @Override // iqzone.mb
    public void c(String key) throws lp {
        Value removing = this.c.a(key);
        if (removing != null) {
            int removingSize = this.e.a(removing).intValue();
            int currentSize = ((Integer) this.d.a("currentSize")).intValue();
            this.d.a("currentSize", Integer.valueOf(currentSize - removingSize));
            this.c.c(key);
        }
    }

    @Override // iqzone.mb
    public void a(String key, Value value) throws lp {
        if (b(key)) {
            c(key);
        }
        if (value != null) {
            int sizeOfAdding = this.e.a(value).intValue();
            int currentSize = ((Integer) this.d.a("currentSize")).intValue();
            this.d.a("currentSize", Integer.valueOf(currentSize + sizeOfAdding));
            this.c.a(key, value);
            a topKey = (a) this.d.a("topKey");
            if (topKey == null) {
                a myLinkedData = new a(key, null, null);
                this.d.a("bottomKey", myLinkedData);
                this.d.a("topKey", myLinkedData);
            } else {
                a myLinkedData2 = new a(key, topKey.a(), null);
                a keyAfterMine = new a(topKey.a(), topKey.b(), myLinkedData2.a());
                this.d.a("linked:" + keyAfterMine.a(), keyAfterMine);
                this.d.a("topKey", myLinkedData2);
                a bottom = (a) this.d.a("bottomKey");
                if (bottom.c() == null) {
                    a newBottom = new a(bottom.a(), null, key);
                    this.d.a("bottomKey", newBottom);
                }
            }
            int currentSize2 = ((Integer) this.d.a("currentSize")).intValue();
            while (currentSize2 > this.b) {
                a bottom2 = (a) this.d.a("bottomKey");
                if (bottom2 == null) {
                    throw new RuntimeException("Size too big but there is nothing in it?");
                }
                a afterBottom = (a) this.d.a("linked:" + bottom2.c());
                Value valueRemoving = this.c.a(bottom2.a());
                if (valueRemoving != null) {
                    int size = this.e.a(valueRemoving).intValue();
                    currentSize2 -= size;
                    if (currentSize2 < 0) {
                        currentSize2 = 0;
                    }
                    this.d.a("currentSize", Integer.valueOf(currentSize2));
                    this.c.c(bottom2.a());
                }
                if (afterBottom != null) {
                    a newBottom2 = new a(afterBottom.a(), null, afterBottom.c());
                    this.d.c("linked:" + bottom2.c());
                    this.d.a("bottomKey", newBottom2);
                } else if (valueRemoving == null) {
                    throw new RuntimeException("nothing to remove and nothing in the cache now.");
                }
            }
        }
    }

    /* JADX INFO: compiled from: FilePersistedMaxSizeCache.java */
    /* JADX INFO: loaded from: classes3.dex */
    static class a implements Serializable {
        private static final long serialVersionUID = 3976267230111713664L;
        private final String a;
        private final String b;
        private final String c;

        public a(String myKey, String keyBefore, String keyAfter) {
            this.c = myKey;
            this.a = keyBefore;
            this.b = keyAfter;
        }

        public String a() {
            return this.c;
        }

        public String b() {
            return this.a;
        }

        public String c() {
            return this.b;
        }
    }
}
