package com.tapjoy.internal;

import android.os.SystemClock;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes2.dex */
public abstract class fh {
    static Set a;
    private static final ThreadLocal b = null;
    private static fh c;
    private static volatile boolean d;

    static {
        Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/internal/fh;-><clinit>()V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.m)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.m, "Lcom/tapjoy/internal/fh;-><clinit>()V");
            safedk_fh_clinit_d78f46ecb4201abec1919fd8891f16cf();
            startTimeStats.stopMeasure("Lcom/tapjoy/internal/fh;-><clinit>()V");
        }
    }

    protected abstract void a();

    protected abstract void a(long j);

    protected abstract void a(long j, String str, String str2, Map map);

    static void safedk_fh_clinit_d78f46ecb4201abec1919fd8891f16cf() {
        b = new ThreadLocal() { // from class: com.tapjoy.internal.fh.1
            @Override // java.lang.ThreadLocal
            protected final /* synthetic */ Object initialValue() {
                return new HashMap();
            }
        };
        d = false;
        a = null;
    }

    public static void a(fj fjVar) {
        if (c == null) {
            c = fjVar;
            if (d) {
                fjVar.a(y.b());
            }
        }
    }

    public static void a(boolean z) {
        if (d != z) {
            d = z;
            if (c != null) {
                if (z) {
                    c.a(y.b());
                } else {
                    c.a();
                }
            }
        }
    }

    public static void a(Collection collection) {
        if (collection == null || collection.isEmpty()) {
            a = null;
        } else {
            a = new HashSet(collection);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void b(String str, String str2, Map map) {
        Set set = a;
        if ((set == null || !set.contains(str)) && d && c != null) {
            c.a(y.b(), str, str2, map);
        }
    }

    public static void a(String str, TreeMap treeMap, Map map) {
        b(str, treeMap != null ? bm.a((Object) treeMap) : null, map);
    }

    public static a a(String str) {
        a aVarA = new a(str).a();
        ((Map) b.get()).put(str, aVarA);
        return aVarA;
    }

    public static a b(String str) {
        a aVar = (a) ((Map) b.get()).remove(str);
        return aVar != null ? aVar.b() : new a(str);
    }

    public static a c(String str) {
        return (a) ((Map) b.get()).get(str);
    }

    public static a d(String str) {
        return (a) ((Map) b.get()).remove(str);
    }

    public static void a(String str, a aVar) {
        if (aVar != null) {
            if (str.equals(aVar.a)) {
                ((Map) b.get()).put(str, aVar);
                return;
            } else {
                Object[] objArr = {str, aVar.a};
                return;
            }
        }
        new Object[1][0] = str;
    }

    public static a e(String str) {
        return new a(str);
    }

    /* JADX INFO: loaded from: classes4.dex */
    public static final class a {
        final String a;
        private final TreeMap b = new TreeMap();
        private final Map c = new HashMap();
        private volatile long d;

        a(String str) {
            this.a = str;
        }

        public final a a() {
            try {
                this.d = SystemClock.elapsedRealtime();
            } catch (NullPointerException e) {
                this.d = -1L;
            }
            return this;
        }

        public final a b() {
            long j = this.d;
            if (j != -1) {
                try {
                    a("spent_time", SystemClock.elapsedRealtime() - j);
                } catch (NullPointerException e) {
                }
            }
            return this;
        }

        public final a a(String str, Object obj) {
            this.b.put(str, obj);
            return this;
        }

        public final a a(Map map) {
            if (map != null) {
                this.b.putAll(map);
            }
            return this;
        }

        public final a a(String str) {
            this.b.put("failure", str);
            return this;
        }

        public final a b(String str) {
            this.b.put("misuse", str);
            return this;
        }

        public final a a(String str, long j) {
            this.c.put(str, Long.valueOf(j));
            return this;
        }

        public final a b(Map map) {
            if (map != null) {
                this.c.putAll(map);
            }
            return this;
        }

        public final void c() {
            fh.b(this.a, this.b.size() > 0 ? bm.a((Object) this.b) : null, this.c.size() > 0 ? this.c : null);
        }
    }
}
