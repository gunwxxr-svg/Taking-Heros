package iqzone;

import com.ironsource.mediationsdk.server.HttpFunctions;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import java.util.ArrayList;
import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* JADX INFO: compiled from: LogSuitableJobMarshaller.java */
/* JADX INFO: loaded from: classes3.dex */
public class in implements lt<String, ie> {
    private static final Logger a = null;

    static {
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Liqzone/in;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.IQzone")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.IQzone", "Liqzone/in;-><clinit>()V");
            safedk_in_clinit_06c1ce9a7be211f51c017bc47b872b7b();
            startTimeStats.stopMeasure("Liqzone/in;-><clinit>()V");
        }
    }

    static void safedk_in_clinit_06c1ce9a7be211f51c017bc47b872b7b() {
        a = LoggerFactory.getLogger(in.class);
    }

    @Override // iqzone.lt
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public ie b(String old) throws lp {
        try {
            nm topOb = new nm(old);
            int sequence = topOb.c("sequence");
            long time = topOb.f("time");
            int launchType = topOb.c("launchType");
            List<Integer> adTypePriority = new ArrayList<>();
            if (topOb.h("adTypePriority")) {
                String adTypePriorityString = topOb.g("adTypePriority");
                if (!adTypePriorityString.trim().equals("")) {
                    String[] split = adTypePriorityString.split(",");
                    for (String elem : split) {
                        try {
                            adTypePriority.add(Integer.valueOf(elem));
                        } catch (Exception e) {
                            a.error("Failed to parse " + elem, (Throwable) e);
                        }
                    }
                }
            }
            return new ie(launchType, time, sequence, adTypePriority);
        } catch (nl e2) {
            a.error(HttpFunctions.ERROR_PREFIX, (Throwable) e2);
            throw new lp("Failed to convert");
        }
    }

    @Override // iqzone.lt
    public String a(ie newVal) throws lp {
        try {
            nm topOb = new nm();
            topOb.a("sequence", newVal.c());
            topOb.a("time", newVal.b());
            topOb.a("launchType", newVal.a());
            topOb.a("adTypePriority", nh.a(newVal.d(), ","));
            return topOb.toString();
        } catch (nl e) {
            a.error(HttpFunctions.ERROR_PREFIX, (Throwable) e);
            throw new lp("Failed to convert");
        }
    }
}
