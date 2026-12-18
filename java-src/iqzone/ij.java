package iqzone;

import com.google.android.gms.iid.InstanceID;
import com.ironsource.mediationsdk.server.HttpFunctions;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import java.util.HashMap;
import java.util.Map;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* JADX INFO: compiled from: LogEventJobMarshaller.java */
/* JADX INFO: loaded from: classes3.dex */
public class ij implements lt<String, ia> {
    private static final Logger a = null;
    private final Map<a, lt<String, ? extends ia>> b = new HashMap();
    private final Map<a, String> c;
    private final Map<String, a> d;
    private final Map<Class<? extends ia>, a> e;

    static {
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Liqzone/ij;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.IQzone")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.IQzone", "Liqzone/ij;-><clinit>()V");
            safedk_ij_clinit_fc3fb872496e7955c1a5d6c94a91ffcb();
            startTimeStats.stopMeasure("Liqzone/ij;-><clinit>()V");
        }
    }

    public ij() {
        this.b.put(a.a, new ik());
        this.b.put(a.b, new il());
        this.b.put(a.c, new im());
        this.b.put(a.d, new in());
        this.b.put(a.e, new io());
        this.b.put(a.f, new ii());
        this.c = new HashMap();
        this.d = new HashMap();
        this.c.put(a.a, "IMPRESSION");
        this.d.put("IMPRESSION", a.a);
        this.c.put(a.b, "REQUESTED");
        this.d.put("REQUESTED", a.b);
        this.c.put(a.c, "RETRIEVED");
        this.d.put("RETRIEVED", a.c);
        this.c.put(a.d, "SUITABLE");
        this.d.put("SUITABLE", a.d);
        this.c.put(a.e, InstanceID.ERROR_TIMEOUT);
        this.d.put(InstanceID.ERROR_TIMEOUT, a.e);
        this.c.put(a.f, "CLICKED");
        this.d.put("CLICKED", a.f);
        this.e = new HashMap();
        this.e.put(ib.class, a.a);
        this.e.put(ic.class, a.b);
        this.e.put(id.class, a.c);
        this.e.put(ie.class, a.d);
        this.e.put(Cif.class, a.e);
        this.e.put(hz.class, a.f);
    }

    static void safedk_ij_clinit_fc3fb872496e7955c1a5d6c94a91ffcb() {
        a = LoggerFactory.getLogger(ij.class);
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX INFO: compiled from: LogEventJobMarshaller.java */
    static final class a {
        public static final a a = null;
        public static final a b = null;
        public static final a c = null;
        public static final a d = null;
        public static final a e = null;
        public static final a f = null;
        private static final /* synthetic */ a[] g = null;

        static {
            com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Liqzone/ij$a;-><clinit>()V");
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.IQzone", "Liqzone/ij$a;-><clinit>()V");
            safedk_ij$a_clinit_7d61e5a76ad08366d77faef7d93a2278();
            startTimeStats.stopMeasure("Liqzone/ij$a;-><clinit>()V");
        }

        private a(String str, int i) {
            super(str, i);
        }

        static void safedk_ij$a_clinit_7d61e5a76ad08366d77faef7d93a2278() {
            a = new a("IMPRESSION", 0);
            b = new a("REQUESTED", 1);
            c = new a("RETRIEVED", 2);
            d = new a("SUITABLE", 3);
            e = new a(InstanceID.ERROR_TIMEOUT, 4);
            f = new a("CLICKED", 5);
            g = new a[]{a, b, c, d, e, f};
        }

        public static a valueOf(String name) {
            return (a) Enum.valueOf(a.class, name);
        }

        public static a[] values() {
            return (a[]) g.clone();
        }
    }

    @Override // iqzone.lt
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public ia b(String old) throws lp {
        try {
            nm topOb = new nm(old);
            a event = this.d.get(topOb.g("event-type"));
            lt<String, ? extends ia> marshaller = this.b.get(event);
            return marshaller.b(topOb.e("event").toString());
        } catch (nl e) {
            a.error(HttpFunctions.ERROR_PREFIX, (Throwable) e);
            throw new lp("Failed to convert");
        }
    }

    @Override // iqzone.lt
    public String a(ia newVal) throws lp {
        try {
            nm topOb = new nm();
            a eventType = this.e.get(newVal.getClass());
            topOb.a("event-type", this.c.get(eventType));
            topOb.a("event", new nm(this.b.get(eventType).a(newVal)));
            return topOb.toString();
        } catch (nl e) {
            a.error(HttpFunctions.ERROR_PREFIX, (Throwable) e);
            throw new lp("Failed to convert");
        }
    }
}
