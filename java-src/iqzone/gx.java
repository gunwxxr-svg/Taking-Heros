package iqzone;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* JADX INFO: compiled from: StaticRegularExpressions.java */
/* JADX INFO: loaded from: classes4.dex */
public class gx {
    private static final Logger a = null;

    static {
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Liqzone/gx;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.IQzone")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.IQzone", "Liqzone/gx;-><clinit>()V");
            safedk_gx_clinit_8ef8543cb21bcf257eee45e2c0590a9d();
            startTimeStats.stopMeasure("Liqzone/gx;-><clinit>()V");
        }
    }

    static void safedk_gx_clinit_8ef8543cb21bcf257eee45e2c0590a9d() {
        a = LoggerFactory.getLogger(gx.class);
    }

    public static String a(String input, Map<String, String> properties) {
        if (input != null && !input.equals("")) {
            Set<String> keys = new HashSet<>();
            Pattern pattern = Pattern.compile("\\$\\{[\\S]*?\\}");
            Matcher matcher = pattern.matcher(input);
            while (matcher.find()) {
                int start = matcher.start();
                int end = matcher.end();
                String subbed = input.substring(start + 2, end - 1);
                keys.add(subbed);
            }
            for (String key : keys) {
                String realKey = "\\$\\{" + key + "\\}";
                String value = properties.get(key);
                if (value != null) {
                    input = input.replaceAll(realKey, Matcher.quoteReplacement(value));
                } else {
                    a.error("COULDN'T REPLACE FOR " + realKey + " Because it was null");
                }
            }
        }
        return input;
    }
}
