package iqzone;

import com.ironsource.mediationsdk.server.HttpFunctions;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.analytics.events.BrandSafetyEvent;
import com.safedk.android.internal.DexBridge;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* JADX INFO: compiled from: LogRetrievedJobMarshaller.java */
/* JADX INFO: loaded from: classes3.dex */
public class im implements lt<String, id> {
    private static final Logger a = null;
    private final ip b = new ip();

    static {
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Liqzone/im;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.IQzone")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.IQzone", "Liqzone/im;-><clinit>()V");
            safedk_im_clinit_454ae5814231afc6f4edc199050f7ac1();
            startTimeStats.stopMeasure("Liqzone/im;-><clinit>()V");
        }
    }

    static void safedk_im_clinit_454ae5814231afc6f4edc199050f7ac1() {
        a = LoggerFactory.getLogger(im.class);
    }

    @Override // iqzone.lt
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public id b(String old) throws lp {
        try {
            nm topOb = new nm(old);
            int sequence = topOb.c("sequence");
            long time = topOb.f("time");
            int adType = topOb.c(BrandSafetyEvent.b);
            int pi = topOb.c("pi");
            String cv = topOb.g("cv");
            nm terminationTypeString = topOb.e("terminationType");
            fq terminationType = this.b.b(terminationTypeString.toString());
            return new id(terminationType, time, sequence, adType, pi, cv, "");
        } catch (nl e) {
            a.error(HttpFunctions.ERROR_PREFIX, (Throwable) e);
            throw new lp("Failed to convert");
        }
    }

    @Override // iqzone.lt
    public String a(id newVal) throws lp {
        try {
            nm topOb = new nm();
            topOb.a("sequence", newVal.g());
            topOb.a("time", newVal.e());
            topOb.a(BrandSafetyEvent.b, newVal.d());
            topOb.a("terminationType", new nm(this.b.a(newVal.f())));
            topOb.a("pi", newVal.b());
            topOb.a("cv", newVal.c());
            topOb.a("sourceID", newVal.a());
            return topOb.toString();
        } catch (nl e) {
            a.error(HttpFunctions.ERROR_PREFIX, (Throwable) e);
            throw new lp("Failed to convert");
        }
    }
}
