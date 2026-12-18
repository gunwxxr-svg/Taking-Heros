package iqzone;

import com.hyprmx.android.sdk.utility.ViewId;
import com.p002iqzone.p003postitial.CoreValues;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import java.util.List;
import java.util.Queue;
import java.util.Set;
import java.util.concurrent.Executor;
import org.codehaus.jackson.util.MinimalPrettyPrinter;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* JADX INFO: compiled from: UpdateConfigRunner.java */
/* JADX INFO: loaded from: classes4.dex */
public class hx extends kv<ig> {
    private static final Logger a = null;
    private final String b;
    private final jg c;
    private final hm.a d;
    private final kw<Void, Set<fq>> e;

    static {
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Liqzone/hx;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.IQzone")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.IQzone", "Liqzone/hx;-><clinit>()V");
            safedk_hx_clinit_623055a99fe16f280b493642122e3aa7();
            startTimeStats.stopMeasure("Liqzone/hx;-><clinit>()V");
        }
    }

    static void safedk_hx_clinit_623055a99fe16f280b493642122e3aa7() {
        a = LoggerFactory.getLogger(hx.class);
    }

    public hx(Executor worker, Queue<ig> cache, String applicationToken, jg serviceDAO, hm.a states, kw<Void, Set<fq>> newTypesCallback) {
        super(cache, 1, ViewId.HYPRMX_WEBVIEW_WITH_NAVBAR, 1, worker, false, "UpdateRunner");
        this.e = newTypesCallback;
        this.d = states;
        this.b = applicationToken;
        this.c = serviceDAO;
    }

    @Override // iqzone.kv
    protected void a(List<ig> jobs) throws lo {
        a.info("Running Updating config job.");
        try {
            if (jobs.size() != 0) {
                ig job = jobs.get(0);
                if (job.a() != null) {
                    a(job.a());
                } else {
                    a("2");
                }
            }
        } catch (jk e) {
            a.error("<UpdateConfigRunner><1>, Invalid response: ", (Throwable) e);
            try {
                a("0");
            } catch (jl e2) {
                a.error("<UpdateConfigRunner><2>, ServiceDAOException: " + e.getMessage(), (Throwable) e);
                throw new lo("Failed to get config from other docaLl 0");
            }
        } catch (jl e3) {
            a.error("<UpdateConfigRunner><2>, ServiceDAOException: " + e3.getMessage(), (Throwable) e3);
            try {
                a("0");
            } catch (jl e4) {
                a.error("<UpdateConfigRunner><2>, ServiceDAOException: " + e3.getMessage(), (Throwable) e3);
                throw new lo("Failed to get config from docaLl 0");
            }
        } catch (Throwable t) {
            throw new lo("<UpdateConfigRunner><4>, ", t);
        }
    }

    private void a(String version) throws jl {
        e post = new e(this.b, CoreValues.getPI(), CoreValues.getCV(), this.d.d(), version);
        j response = this.c.a(post);
        a(response);
    }

    private void a(j response) {
        Set<fq> terminationTypes = response.k();
        for (fq term : terminationTypes) {
            a.debug("term " + term.c() + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + term.e());
        }
        this.e.a(terminationTypes);
        this.d.a(true);
        this.d.c(response.e());
        this.d.b(response.a());
        this.d.b(response.i());
        this.d.b(response.g());
        this.d.a(response.h());
        this.d.c(response.f());
        this.d.a(response.c());
        this.d.e(response.d());
        this.d.d(response.j());
    }

    @Override // iqzone.kv
    protected void a() throws lo {
    }

    @Override // iqzone.kv
    protected void b() {
    }

    @Override // iqzone.kv
    public void a(ig job) {
        boolean hasJobs = c();
        if (!hasJobs && !d()) {
            super.a(job);
        } else {
            super.a(false);
        }
    }

    @Override // iqzone.kv
    protected void b(List<ig> next) {
    }
}
