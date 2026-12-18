package iqzone;

import com.ironsource.mediationsdk.server.HttpFunctions;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.analytics.events.BrandSafetyEvent;
import com.safedk.android.internal.DexBridge;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* JADX INFO: compiled from: LogImpressionJobMarshaller.java */
/* JADX INFO: loaded from: classes3.dex */
public class ik implements lt<String, ib> {
    private static final Logger a = null;
    private final ip b = new ip();

    static {
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Liqzone/ik;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.IQzone")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.IQzone", "Liqzone/ik;-><clinit>()V");
            safedk_ik_clinit_a28b434c664387a88c6afe6507bf87ad();
            startTimeStats.stopMeasure("Liqzone/ik;-><clinit>()V");
        }
    }

    static void safedk_ik_clinit_a28b434c664387a88c6afe6507bf87ad() {
        a = LoggerFactory.getLogger(ik.class);
    }

    @Override // iqzone.lt
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public ib b(String old) throws lp {
        try {
            nm topOb = new nm(old);
            int sequence = topOb.c("sequence");
            long time = topOb.f("time");
            int launchType = topOb.c("launchType");
            int adType = topOb.c(BrandSafetyEvent.b);
            int pi = topOb.c("pi");
            String cv = topOb.g("cv");
            nm terminationTypeString = topOb.e("terminationType");
            fq terminationType = this.b.b(terminationTypeString.toString());
            return new ib(terminationType, launchType, time, sequence, adType, pi, cv, "");
        } catch (nl e) {
            a.error(HttpFunctions.ERROR_PREFIX, (Throwable) e);
            throw new lp("Failed to convert");
        }
    }

    @Override // iqzone.lt
    public String a(ib newVal) throws lp {
        try {
            nm topOb = new nm();
            topOb.a("sequence", newVal.h());
            topOb.a("time", newVal.f());
            topOb.a("launchType", newVal.d());
            topOb.a(BrandSafetyEvent.b, newVal.e());
            topOb.a("pi", newVal.b());
            topOb.a("cv", newVal.c());
            topOb.a("terminationType", new nm(this.b.a(newVal.g())));
            topOb.a("sourceID", newVal.a());
            return topOb.toString();
        } catch (nl e) {
            a.error(HttpFunctions.ERROR_PREFIX, (Throwable) e);
            throw new lp("Failed to convert");
        }
    }
}
