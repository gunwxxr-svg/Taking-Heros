package iqzone;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* JADX INFO: compiled from: TrackingURLs.java */
/* JADX INFO: loaded from: classes4.dex */
public class gz {
    private static final Logger a = null;
    private List<String> b = new ArrayList();
    private List<String> c = new ArrayList();

    static {
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Liqzone/gz;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.IQzone")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.IQzone", "Liqzone/gz;-><clinit>()V");
            safedk_gz_clinit_a5c6a9af4697a14c13f537bd35ba5552();
            startTimeStats.stopMeasure("Liqzone/gz;-><clinit>()V");
        }
    }

    static void safedk_gz_clinit_a5c6a9af4697a14c13f537bd35ba5552() {
        a = LoggerFactory.getLogger(gz.class);
    }

    public gz(Map<String, String> properties) {
        a(properties, "IMP_URL", this.b);
        a(properties, "IMP_URL2", this.b);
        a(properties, "IMP_URL3", this.b);
        a(properties, "IMP_URL4", this.b);
        a(properties, "IMPRESSION_URLS", this.b);
        a(properties, "CLICK_URL", this.c);
        a(properties, "CLICK_URL2", this.c);
        a(properties, "CLICK_URL3", this.c);
        a(properties, "CLICK_URL4", this.c);
    }

    public List<String> a() {
        return this.b;
    }

    public List<String> b() {
        return this.c;
    }

    public void a(Map<String, String> properties, String property, List<String> trackerList) {
        String trackUrl = properties.get(property);
        a.debug("AdSDK", "trackUrl = " + trackUrl);
        if (trackUrl != null) {
            if (trackUrl.contains("__DELIMITER__")) {
                String[] urls = trackUrl.split("__DELIMITER__");
                if (urls.length > 0) {
                    for (String url : urls) {
                        a.debug("AdSDK", "tracking urls size = " + urls.length + ", url = " + url);
                        trackerList.add(url.replaceAll("\\\\", ""));
                    }
                    return;
                }
                return;
            }
            trackerList.add(trackUrl.replaceAll("\\\\", ""));
        }
    }
}
