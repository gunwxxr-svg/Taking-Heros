package iqzone;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* JADX INFO: compiled from: Highlander.java */
/* JADX INFO: loaded from: classes3.dex */
public class fs {
    private static final Logger a = null;
    private final ExecutorService b;
    private final Map<String, String> c = new HashMap();
    private final fj d;
    private final ft e;
    private volatile Map<v, fy> f;
    private boolean g;

    /* JADX INFO: compiled from: Highlander.java */
    /* JADX INFO: loaded from: classes4.dex */
    public interface a {
        void a();
    }

    static {
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Liqzone/fs;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.IQzone")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.IQzone", "Liqzone/fs;-><clinit>()V");
            safedk_fs_clinit_780b0592579575d626c62c52b40a1752();
            startTimeStats.stopMeasure("Liqzone/fs;-><clinit>()V");
        }
    }

    static void safedk_fs_clinit_780b0592579575d626c62c52b40a1752() {
        a = LoggerFactory.getLogger(fs.class);
    }

    public fs(fj context, Map<v, fy> schemas, Map<String, String> properties, ExecutorService bulkThreads, ft listener) throws gv {
        this.b = bulkThreads;
        this.e = listener;
        this.d = context;
        if (properties != null) {
            this.c.putAll(properties);
        }
        this.f = schemas;
    }

    public ge a(v type) throws gv {
        a.debug("DERPDERPDERP highlander.loadad");
        if (this.g) {
            throw new gv("You can only call loadAd once per instantiation of highlander");
        }
        this.g = true;
        if (this.f == null) {
            a.debug("DERPDERPDERP parser = null");
            throw new gv("schema not correctly initialized");
        }
        if (type == null) {
            a.debug("DERPDERPDERP type = null");
            throw new gv("invalid adSpec type: " + type);
        }
        a.debug("DERPDERPDERP parsed.gettype");
        fy schema = this.f.get(type);
        if (schema == null) {
            throw new gv("Failed to parse schema, check the schema to see if it exists for type: " + type);
        }
        a.debug("DERPDERPDERP create render engine provider");
        gt renderEngineProvider = new gt(this.d, schema.c());
        a.debug("DERPDERPDERP create render engine");
        gg<? extends fy> ggVarA = gh.a(this.d, schema, renderEngineProvider, this.c, this.b);
        a.debug("DERPDERPDERP engine.loadad");
        return ggVarA.a(schema, new gi() { // from class: iqzone.fs.1
            private boolean b;

            @Override // iqzone.gr
            public synchronized void a() {
                if (!this.b) {
                    this.b = true;
                    ft myListener = fs.this.e;
                    if (myListener != null) {
                        myListener.a();
                    }
                }
            }

            @Override // iqzone.gr
            public void b() {
            }
        });
    }
}
