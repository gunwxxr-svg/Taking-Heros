package iqzone;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Collection;

/* JADX INFO: compiled from: StringUtilities.java */
/* JADX INFO: loaded from: classes4.dex */
public final class nh {
    private static DateFormat a;
    private static DateFormat b;
    private static DateFormat c;

    static {
        Logger.d("IQzone|SafeDK: Execution> Liqzone/nh;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.IQzone")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.IQzone", "Liqzone/nh;-><clinit>()V");
            safedk_nh_clinit_91ad609b46208a8dde6290d7ecacf091();
            startTimeStats.stopMeasure("Liqzone/nh;-><clinit>()V");
        }
    }

    static void safedk_nh_clinit_91ad609b46208a8dde6290d7ecacf091() {
        a = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.S");
        b = new SimpleDateFormat("MM-dd-yyyy");
        c = new SimpleDateFormat("MM/dd HH:mm");
    }

    public static String a(Collection<?> values, String joinString) {
        StringBuilder build = new StringBuilder();
        for (Object value : values) {
            build.append(value.toString()).append(joinString);
        }
        return values.size() == 0 ? "" : build.substring(0, build.lastIndexOf(joinString));
    }

    public static String a(Object[] values, String joinString) {
        StringBuilder build = new StringBuilder();
        for (Object value : values) {
            build.append(String.valueOf(value)).append(joinString);
        }
        return build.substring(0, build.lastIndexOf(joinString));
    }
}
