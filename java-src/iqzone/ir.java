package iqzone;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import java.util.concurrent.ExecutorService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* JADX INFO: compiled from: AdModuleLoader.java */
/* JADX INFO: loaded from: classes3.dex */
public class ir extends ms<fq, u> {
    private static final Logger a = null;
    private final fj b;
    private final fl c;
    private final s d;
    private final ExecutorService e;

    static {
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Liqzone/ir;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.IQzone")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.IQzone", "Liqzone/ir;-><clinit>()V");
            safedk_ir_clinit_76909c7c89f1cdd00fa3e35139ad6144();
            startTimeStats.stopMeasure("Liqzone/ir;-><clinit>()V");
        }
    }

    static void safedk_ir_clinit_76909c7c89f1cdd00fa3e35139ad6144() {
        a = LoggerFactory.getLogger(ir.class);
    }

    public ir(fj context, s adClient, ExecutorService bulkThreads) {
        this.e = bulkThreads;
        this.d = adClient;
        this.c = context.a();
        this.b = context;
    }

    @Override // iqzone.ms, iqzone.mt
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public boolean b(fq key) throws lp {
        return true;
    }

    @Override // iqzone.mt
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public synchronized u a(final fq key) throws lp {
        u returnVal;
        try {
            x controlObject = new x() { // from class: iqzone.ir.1
                @Override // iqzone.x
                public mz<fq> a() {
                    return new mx<fq>() { // from class: iqzone.ir.1.1
                        @Override // iqzone.mz
                        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                        public fq b() throws lp {
                            fq returnVal2 = ir.this.d.a().d(String.valueOf(key.c()));
                            if (returnVal2 == null) {
                                return ir.this.d.a().d(key.e());
                            }
                            return returnVal2;
                        }
                    };
                }
            };
            a.debug("attempting load of module " + key.b());
            u refreshable = this.b.a(key.b(), controlObject, this.e);
            if (refreshable != null) {
                returnVal = refreshable;
            } else {
                a.info("module doesn't exist for " + key.b() + " using highlander");
                returnVal = new is(this.b, controlObject, this.e);
            }
            if (returnVal == null) {
                throw new lp("<AdModuleLoader><4>, Couldn't load admodule");
            }
        } catch (IllegalArgumentException e) {
            a.error("<AdModuleLoader><11>, IllegalArgumentException loading admodule:" + key.b(), (Throwable) e);
            throw new lp("<AdModuleLoader><12>, ERROR loading admodule:" + key.b(), e);
        } catch (SecurityException e2) {
            a.error("<AdModuleLoader><7>, SecurityException loading admodule:" + key.b(), (Throwable) e2);
            throw new lp("<AdModuleLoader><8>, ERROR loading admodule:" + key.b(), e2);
        }
        return returnVal;
    }
}
