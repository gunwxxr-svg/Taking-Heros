package iqzone;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* JADX INFO: compiled from: ConcurrentAdLoad.java */
/* JADX INFO: loaded from: classes3.dex */
public class ja {
    private static final Logger a = null;
    private final fq b;
    private final mt<fq, u> c;
    private final Map<String, String> d;
    private final ExecutorService e;
    private final Future<?> f;
    private final Map<String, String> g;
    private final nf h = new nf();
    private final long i;
    private iw j;

    static {
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Liqzone/ja;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.IQzone")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.IQzone", "Liqzone/ja;-><clinit>()V");
            safedk_ja_clinit_5214bf03f7f82310d87f771ddefa58cf();
            startTimeStats.stopMeasure("Liqzone/ja;-><clinit>()V");
        }
    }

    static void safedk_ja_clinit_5214bf03f7f82310d87f771ddefa58cf() {
        a = LoggerFactory.getLogger(ja.class);
    }

    public ja(fj context, final fq typeToLoad, final mt<fq, u> moduleLoader, final Map<String, String> systemParams, ExecutorService service) {
        String osVersionString;
        this.g = it.a(typeToLoad.e());
        this.e = service;
        this.d = systemParams;
        this.c = moduleLoader;
        this.b = typeToLoad;
        this.h.a();
        int osVersion = -1;
        String operatingSystem = context.s();
        if (operatingSystem != null && operatingSystem.equalsIgnoreCase("android") && (osVersionString = context.t()) != null) {
            try {
                osVersion = Integer.parseInt(osVersionString);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        if (osVersion != -1 && osVersion < 20) {
            if (this.g.containsKey("LOAD_TIMEOUT_KITKAT_BELOW_MS")) {
                this.i = Long.parseLong(this.g.get("LOAD_TIMEOUT_KITKAT_BELOW_MS"));
            } else if (this.g.containsKey("LOAD_TIMEOUT_MS")) {
                this.i = Long.parseLong(this.g.get("LOAD_TIMEOUT_MS"));
            } else {
                this.i = 2500L;
            }
        } else if (this.g.containsKey("LOAD_TIMEOUT_MS")) {
            this.i = Long.parseLong(this.g.get("LOAD_TIMEOUT_MS"));
        } else {
            this.i = 2500L;
        }
        Runnable runnable = new Runnable() { // from class: iqzone.ja.1
            @Override // java.lang.Runnable
            public void run() {
                try {
                    u module = (u) moduleLoader.a(typeToLoad);
                    aa refreshable = module.a();
                    List<Integer> pendingTypes = typeToLoad.d();
                    if (pendingTypes.size() > 0) {
                        Integer newType = pendingTypes.remove(0);
                        ja.this.j = jd.a(refreshable, newType, typeToLoad, pendingTypes, systemParams);
                        ja.a.info("ConcurrentAdLoad loaded ad 2 " + ja.this.j);
                    } else {
                        ja.this.j = new jc();
                    }
                } catch (Throwable t) {
                    ja.a.error("ERROR", t);
                    ja.this.j = new jc();
                }
            }
        };
        this.f = service.submit(runnable);
    }

    public iw a() {
        return (this.j == null && d()) ? new jc() : this.j;
    }

    public void b() {
        this.f.cancel(true);
    }

    private boolean d() {
        return this.h.c() > this.i;
    }
}
