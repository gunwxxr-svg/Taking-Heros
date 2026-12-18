package iqzone;

import com.ironsource.mediationsdk.server.HttpFunctions;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* JADX INFO: compiled from: LogRequestedJobMarshaller.java */
/* JADX INFO: loaded from: classes3.dex */
public class il implements lt<String, ic> {
    private static final Logger a = null;

    static {
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Liqzone/il;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.IQzone")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.IQzone", "Liqzone/il;-><clinit>()V");
            safedk_il_clinit_f52cb3c86fd5c640d6330acfe0e678b7();
            startTimeStats.stopMeasure("Liqzone/il;-><clinit>()V");
        }
    }

    static void safedk_il_clinit_f52cb3c86fd5c640d6330acfe0e678b7() {
        a = LoggerFactory.getLogger(il.class);
    }

    @Override // iqzone.lt
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public ic b(String old) throws lp {
        try {
            nm topOb = new nm(old);
            int sequence = topOb.c("sequence");
            long time = topOb.f("time");
            int launchType = topOb.c("launchType");
            return new ic(time, sequence, launchType);
        } catch (nl e) {
            a.error(HttpFunctions.ERROR_PREFIX, (Throwable) e);
            throw new lp("Failed to convert");
        }
    }

    @Override // iqzone.lt
    public String a(ic newVal) throws lp {
        try {
            nm topOb = new nm();
            topOb.a("sequence", newVal.c());
            topOb.a("time", newVal.b());
            topOb.a("launchType", newVal.a());
            return topOb.toString();
        } catch (nl e) {
            a.error(HttpFunctions.ERROR_PREFIX, (Throwable) e);
            throw new lp("Failed to convert");
        }
    }
}
