package iqzone;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* JADX INFO: compiled from: JavascriptRedirectSolicitEngine.java */
/* JADX INFO: loaded from: classes4.dex */
public class gl extends gf<gb> {
    private static final Logger d = null;

    static {
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Liqzone/gl;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.IQzone")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.IQzone", "Liqzone/gl;-><clinit>()V");
            safedk_gl_clinit_d96eefd2959eacf377adac892b0f84ab();
            startTimeStats.stopMeasure("Liqzone/gl;-><clinit>()V");
        }
    }

    static void safedk_gl_clinit_d96eefd2959eacf377adac892b0f84ab() {
        d = LoggerFactory.getLogger(gl.class);
    }

    public gl(fj context, Map<String, String> propertiesIn, gt renderEngineProvider, gb schema, ExecutorService bulkThreads) {
        super(context, propertiesIn, renderEngineProvider, schema, bulkThreads);
        d.debug("JAVASCRIPTREDIRECTSOLICITENGINE constructor");
    }

    @Override // iqzone.gf, iqzone.gg
    public ge a(gb schema, gi listener) throws gv, IllegalArgumentException {
        d.debug("JAVASCRIPTREDIRECTSOLICITENGINE loadad");
        Map<String, String> loadedProps = a(schema.d(), a());
        String noAds = loadedProps.get("ERROR_NO_ADS");
        if (noAds != null && !noAds.isEmpty()) {
            throw new gv("NO ADS");
        }
        final mw<gk> loadedProvider = new mw<>();
        this.b.a(this.b, loadedProps, listener, new kw<Void, gk>() { // from class: iqzone.gl.1
            @Override // iqzone.kw
            public Void a(gk loaded) {
                loadedProvider.a(loaded);
                synchronized (loadedProvider) {
                    loadedProvider.notifyAll();
                }
                return null;
            }
        });
        while (loadedProvider.b() == null) {
            synchronized (loadedProvider) {
                try {
                    loadedProvider.wait(10L);
                } catch (InterruptedException e) {
                    d.error("interrupted", (Throwable) e);
                    return null;
                }
            }
        }
        gk loaded = loadedProvider.b();
        if (loaded.b()) {
            gq renderEngine = loaded.a();
            return new gs(renderEngine, loadedProps);
        }
        throw new gv("no ad");
    }
}
