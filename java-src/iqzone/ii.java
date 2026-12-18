package iqzone;

import com.ironsource.mediationsdk.server.HttpFunctions;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.analytics.events.BrandSafetyEvent;
import com.safedk.android.internal.DexBridge;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* JADX INFO: compiled from: LogClickedJobMarshaller.java */
/* JADX INFO: loaded from: classes3.dex */
public class ii implements lt<String, hz> {
    private static final Logger a = null;
    private final ip b = new ip();

    static {
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Liqzone/ii;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.IQzone")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.IQzone", "Liqzone/ii;-><clinit>()V");
            safedk_ii_clinit_db0de24497cf2ac0ca64b0460ab01b32();
            startTimeStats.stopMeasure("Liqzone/ii;-><clinit>()V");
        }
    }

    static void safedk_ii_clinit_db0de24497cf2ac0ca64b0460ab01b32() {
        a = LoggerFactory.getLogger(ii.class);
    }

    @Override // iqzone.lt
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public hz b(String old) throws lp {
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
            return new hz(terminationType, launchType, time, sequence, adType, pi, cv);
        } catch (nl e) {
            a.error(HttpFunctions.ERROR_PREFIX, (Throwable) e);
            throw new lp("Failed to convert");
        }
    }

    @Override // iqzone.lt
    public String a(hz newVal) throws lp {
        try {
            nm topOb = new nm();
            topOb.a("sequence", newVal.g());
            topOb.a("time", newVal.e());
            topOb.a("launchType", newVal.c());
            topOb.a(BrandSafetyEvent.b, newVal.d());
            topOb.a("pi", newVal.a());
            topOb.a("cv", newVal.b());
            topOb.a("terminationType", new nm(this.b.a(newVal.f())));
            return topOb.toString();
        } catch (nl e) {
            a.error(HttpFunctions.ERROR_PREFIX, (Throwable) e);
            throw new lp("Failed to convert");
        }
    }
}
