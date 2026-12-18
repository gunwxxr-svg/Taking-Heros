package iqzone;

import com.google.android.exoplayer2.DefaultRenderersFactory;
import com.ironsource.mediationsdk.server.HttpFunctions;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.IQzoneThreadBridge;
import java.io.IOException;
import java.net.URL;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* JADX INFO: compiled from: TrackingUtil.java */
/* JADX INFO: loaded from: classes4.dex */
public class ha {
    private static final Logger a = null;
    private static final Executor b = null;

    static {
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Liqzone/ha;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.IQzone")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.IQzone", "Liqzone/ha;-><clinit>()V");
            safedk_ha_clinit_3a8b737cdda538793726fb4b43ac4bd6();
            startTimeStats.stopMeasure("Liqzone/ha;-><clinit>()V");
        }
    }

    static void safedk_ha_clinit_3a8b737cdda538793726fb4b43ac4bd6() {
        a = LoggerFactory.getLogger(ha.class);
        lc single = new lc(Executors.newFixedThreadPool(1));
        b = kz.a(single, single, 50);
    }

    public static String a(String url) throws IOException, nc {
        if (url == null) {
            throw new IllegalArgumentException("Url must not be null.");
        }
        Map<String, String> headers = new HashMap<>();
        headers.put("Connection", "close");
        String responseXML = ni.a(new URL(url), headers);
        return responseXML;
    }

    public static void a(final kw<Boolean, Void> networkConnected, List<String> urls) {
        if (urls != null) {
            a.debug("tracking " + urls.size());
            for (final String url : urls) {
                IQzoneThreadBridge.executorExecute(b, new Runnable() { // from class: iqzone.ha.1
                    @Override // java.lang.Runnable
                    public void run() {
                        while (!((Boolean) networkConnected.a(null)).booleanValue()) {
                            try {
                                Thread.sleep(DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS);
                            } catch (InterruptedException e) {
                                ha.a.error(HttpFunctions.ERROR_PREFIX, (Throwable) e);
                            }
                        }
                        ha.a.debug("ping " + url);
                        try {
                            String response = ha.a(url);
                            ha.a.debug("ping response " + response);
                        } catch (Exception e2) {
                            ha.a.error("FAILED TRACKING " + url, (Throwable) e2);
                        }
                    }
                });
            }
        }
    }

    public static void b(final String url) {
        IQzoneThreadBridge.executorExecute(b, new Runnable() { // from class: iqzone.ha.2
            @Override // java.lang.Runnable
            public void run() {
                ha.a.debug("ping " + url);
                try {
                    String response = ha.a(url);
                    ha.a.debug("ping response " + response);
                } catch (Exception e) {
                    ha.a.error("FAILED TRACKING " + url, (Throwable) e);
                }
            }
        });
    }
}
