package iqzone;

import com.hyprmx.android.sdk.utility.ViewId;
import com.ironsource.mediationsdk.server.HttpFunctions;
import com.p002iqzone.p003postitial.CoreValues;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.concurrent.Executor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* JADX INFO: compiled from: LogEventRunner.java */
/* JADX INFO: loaded from: classes4.dex */
public class hq extends kv<ia> {
    private static final Logger a = null;
    private final String b;
    private final jg c;
    private final hm.a d;
    private final Map<Class<? extends ia>, ho<?>> e;

    static {
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Liqzone/hq;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.IQzone")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.IQzone", "Liqzone/hq;-><clinit>()V");
            safedk_hq_clinit_92c25a17fbc37dacfbd5854f1632aebd();
            startTimeStats.stopMeasure("Liqzone/hq;-><clinit>()V");
        }
    }

    static void safedk_hq_clinit_92c25a17fbc37dacfbd5854f1632aebd() {
        a = LoggerFactory.getLogger(hq.class);
    }

    public hq(Executor worker, Queue<ia> cache, String applicationToken, jg serviceDAO, hm.a states) {
        super(cache, 1, ViewId.HYPRMX_WEBVIEW_WITH_NAVBAR, 25, worker, true);
        this.e = new HashMap();
        this.e.put(ib.class, new hs());
        this.e.put(ic.class, new ht());
        this.e.put(id.class, new hu());
        this.e.put(ie.class, new hv());
        this.e.put(Cif.class, new hw());
        this.e.put(hz.class, new hp());
        this.d = states;
        this.b = applicationToken;
        this.c = serviceDAO;
    }

    @Override // iqzone.kv
    protected void a(List<ia> jobs) throws lo {
        try {
            a.info("Starting batched jobs " + jobs.size());
            List<d.b> logEvents = new ArrayList<>();
            for (ia job : jobs) {
                d.b event = this.e.get(job.getClass()).a(job);
                logEvents.add(event);
            }
            a.info("log event made events " + logEvents.size());
            d logEvent = new d(this.d.e(), logEvents, this.b, CoreValues.getPI(), CoreValues.getCV(), this.d.d(), "2");
            String sendingDeviceID = logEvent.d();
            i response = this.c.a(logEvent);
            try {
                String responseDeviceID = response.a();
                if (!responseDeviceID.equals(sendingDeviceID)) {
                    this.d.b(responseDeviceID);
                }
            } catch (NumberFormatException e) {
                a.error(HttpFunctions.ERROR_PREFIX, (Throwable) e);
            }
            a.info("Log event response: " + response);
        } catch (jk e2) {
            a.error("<LogImpressionRunner><1>, Invalid response: ", (Throwable) e2);
        } catch (jl e3) {
            a.error("<LogImpressionRunner><2>, ERROR:", (Throwable) e3);
            throw new lo("<LogImpressionRunner><3>, ERROR");
        } catch (Throwable t) {
            throw new lo("<LogImpressionRunner><3>, ", t);
        }
    }

    @Override // iqzone.kv
    protected void a() throws lo {
    }

    @Override // iqzone.kv
    protected void b() {
    }

    @Override // iqzone.kv
    protected void b(List<ia> next) {
        a.error("Failed to send jobs " + next.size());
    }
}
