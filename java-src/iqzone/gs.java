package iqzone;

import com.ironsource.mediationsdk.server.HttpFunctions;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import java.util.Map;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* JADX INFO: compiled from: RenderEngineLoadedAd.java */
/* JADX INFO: loaded from: classes4.dex */
public class gs extends ge {
    private static final Logger a = null;
    private gq b;

    static {
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Liqzone/gs;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.IQzone")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.IQzone", "Liqzone/gs;-><clinit>()V");
            safedk_gs_clinit_30f1ab398f22a04f31b886ca3b83fb2d();
            startTimeStats.stopMeasure("Liqzone/gs;-><clinit>()V");
        }
    }

    static void safedk_gs_clinit_30f1ab398f22a04f31b886ca3b83fb2d() {
        a = LoggerFactory.getLogger(gs.class);
    }

    public gs(gq renderEngine, Map<String, String> responseProperties) {
        super(responseProperties);
        this.b = renderEngine;
    }

    @Override // iqzone.gj
    public void a(gd onComplete) throws gv {
        try {
            this.b.a(onComplete);
        } catch (Throwable t) {
            new gv(HttpFunctions.ERROR_PREFIX, t);
        }
    }

    @Override // iqzone.gj
    public void a() {
        a.debug("ad view shown " + this.b);
        this.b.a();
    }
}
