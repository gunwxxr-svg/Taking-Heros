package iqzone;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import java.io.File;
import java.io.Serializable;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* JADX INFO: compiled from: AdClientFactory.java */
/* JADX INFO: loaded from: classes4.dex */
public class hi {
    private static final Logger a = null;
    private static final Map<String, WeakReference<s>> c = null;
    private final fj b;
    private final ExecutorService d;

    static {
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Liqzone/hi;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.IQzone")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.IQzone", "Liqzone/hi;-><clinit>()V");
            safedk_hi_clinit_0c3b986407e49e5289bf3320a49a7f10();
            startTimeStats.stopMeasure("Liqzone/hi;-><clinit>()V");
        }
    }

    static void safedk_hi_clinit_0c3b986407e49e5289bf3320a49a7f10() {
        a = LoggerFactory.getLogger(hi.class);
        c = new HashMap();
    }

    public hi(fj context, ExecutorService threads) {
        this.d = threads;
        this.b = context;
    }

    public synchronized s a(String appToken, String environment) throws lp {
        s existingRef;
        String key = appToken + "~~!!DELIMITER!!~~" + environment;
        a.info("adclient key " + key);
        WeakReference<s> existing = c.get(key);
        if (existing != null && (existingRef = existing.get()) != null) {
            a.info("found existing adClient for " + key);
        } else {
            n fileNames = new n(key);
            File dir = n.a(fileNames.a, this.b);
            a.info("ad client base dir " + dir.getAbsolutePath());
            mb<String, Serializable> propertiesCache = mc.a(dir);
            s newClient = new hm(this.b, propertiesCache, appToken, this.d, environment, fileNames);
            if (!newClient.a().c()) {
                newClient.b();
            }
            c.put(key, new WeakReference<>(newClient));
            existingRef = newClient;
        }
        return existingRef;
    }
}
