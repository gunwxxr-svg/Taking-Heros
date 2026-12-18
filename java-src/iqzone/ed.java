package iqzone;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import java.util.Map;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* JADX INFO: compiled from: CustomVideoFactory.java */
/* JADX INFO: loaded from: classes3.dex */
public class ed {
    private static final Logger a = null;

    static {
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Liqzone/ed;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.IQzone")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.IQzone", "Liqzone/ed;-><clinit>()V");
            safedk_ed_clinit_2672b8d01ecffc99083623c17730e87a();
            startTimeStats.stopMeasure("Liqzone/ed;-><clinit>()V");
        }
    }

    static void safedk_ed_clinit_2672b8d01ecffc99083623c17730e87a() {
        a = LoggerFactory.getLogger(ed.class);
    }

    public static ec a(Map<String, String> properties) {
        ec config = new ec();
        config.f(properties.get("video_imp_url").replaceAll("\\\\", ""));
        config.g(properties.get("video_clk_url").replaceAll("\\\\", ""));
        config.h(properties.get("video_src_url").replaceAll("\\\\", ""));
        config.a(properties.get("video_img_url_landscape").replaceAll("\\\\", ""));
        config.b(properties.get("video_evt_url_prog_25").replaceAll("\\\\", ""));
        config.c(properties.get("video_evt_url_prog_50").replaceAll("\\\\", ""));
        config.d(properties.get("video_evt_url_prog_75").replaceAll("\\\\", ""));
        config.e(properties.get("video_evt_url_end").replaceAll("\\\\", ""));
        a.debug("leadbolt url config.getImpTrackURL() = " + config.f());
        a.debug("leadbolt url config.getClickURL() = " + config.g());
        a.debug("leadbolt url config.getMediaFileURL() = " + config.h());
        a.debug("leadbolt url config.getImgURL() = " + config.a());
        a.debug("leadbolt url config.getTrackingURL25() = " + config.b());
        a.debug("leadbolt url config.getTrackingURL50() = " + config.c());
        a.debug("leadbolt url config.getTrackingURL75() = " + config.d());
        a.debug("leadbolt url config.getTrackingURL100() = " + config.e());
        return config;
    }
}
