package iqzone;

import com.ironsource.mediationsdk.server.HttpFunctions;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.analytics.events.BrandSafetyEvent;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.IQzoneFilesBridge;
import java.io.File;
import java.io.InputStream;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* JADX INFO: compiled from: FileHashCache.java */
/* JADX INFO: loaded from: classes4.dex */
public class mf implements mb<String, InputStream> {
    private static final Logger a = null;
    private final me<String, InputStream> b;

    static {
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Liqzone/mf;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.IQzone")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.IQzone", "Liqzone/mf;-><clinit>()V");
            safedk_mf_clinit_2a402107c535d32036e798c82f7b2588();
            startTimeStats.stopMeasure("Liqzone/mf;-><clinit>()V");
        }
    }

    static void safedk_mf_clinit_2a402107c535d32036e798c82f7b2588() {
        a = LoggerFactory.getLogger(mf.class);
    }

    public mf(File dataFolder, File tempFolder) {
        IQzoneFilesBridge.fileMkdirs(dataFolder);
        if (!dataFolder.isDirectory()) {
            throw new IllegalArgumentException("Invalid data folder");
        }
        File managerDataFile = new File(dataFolder, "data");
        File hashFile = new File(dataFolder, BrandSafetyEvent.a);
        mg<String> manager = new mg<>(managerDataFile, tempFolder, new ma());
        this.b = new me<>(hashFile, manager, 1000);
    }

    @Override // iqzone.mt
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public boolean b(String key) throws lp {
        try {
            return this.b.a(key) != null;
        } catch (ll e) {
            a.error("CORRUPTED DATA, CLEARING", (Throwable) e);
            a();
            throw new lp("ERROR", e);
        } catch (ln e2) {
            a.error(HttpFunctions.ERROR_PREFIX, (Throwable) e2);
            a();
            throw new lp("ERROR", e2);
        } catch (lm e3) {
            throw new lp("ERROR", e3);
        }
    }

    @Override // iqzone.mt
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public InputStream a(String key) throws lp {
        try {
            InputStream returnVal = this.b.a(key);
            return returnVal;
        } catch (ll e) {
            a.error("CORRUPTED DATA, CLEARING", (Throwable) e);
            a();
            throw new lp("ERROR", e);
        } catch (ln e2) {
            a.error(HttpFunctions.ERROR_PREFIX, (Throwable) e2);
            a();
            throw new lp("ERROR", e2);
        } catch (lm e3) {
            a.error("HASH BLOW EXCEPTION", (Throwable) e3);
            throw new lp("ERROR", e3);
        }
    }

    @Override // iqzone.mb
    public void a() throws lp {
        try {
            this.b.a();
        } catch (lm e) {
            throw new lp("ERROR", e);
        }
    }

    @Override // iqzone.mb
    public void c(String key) throws lp {
        try {
            this.b.b(key);
        } catch (ll e) {
            a.error("CORRUPTED DATA, CLEARING", (Throwable) e);
            a();
            throw new lp("ERROR", e);
        } catch (ln e2) {
            a.error(HttpFunctions.ERROR_PREFIX, (Throwable) e2);
            a();
            throw new lp("ERROR", e2);
        } catch (lm e3) {
            throw new lp("ERROR", e3);
        }
    }

    @Override // iqzone.mb
    public void a(String key, InputStream value) throws lp {
        try {
            this.b.a(key, value);
        } catch (ll e) {
            a.error("CORRUPTED DATA, CLEARING", (Throwable) e);
            a();
            throw new lp("ERROR", e);
        } catch (ln e2) {
            a.error(HttpFunctions.ERROR_PREFIX, (Throwable) e2);
            a();
            throw new lp("ERROR", e2);
        } catch (lm e3) {
            throw new lp("ERROR", e3);
        }
    }
}
