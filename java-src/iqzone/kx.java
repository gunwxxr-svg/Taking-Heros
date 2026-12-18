package iqzone;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.IQzoneThreadBridge;
import java.util.concurrent.Executor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* JADX INFO: compiled from: Debouncer.java */
/* JADX INFO: loaded from: classes4.dex */
public class kx {
    private static final Logger a = null;
    private final kw<Object, Object> b;
    private final Executor c;
    private final long d;
    private final Object e;
    private final my<Boolean> f;
    private boolean g;

    static {
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Liqzone/kx;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.IQzone")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.IQzone", "Liqzone/kx;-><clinit>()V");
            safedk_kx_clinit_7b25569af4bd53436ab9229e3a881b53();
            startTimeStats.stopMeasure("Liqzone/kx;-><clinit>()V");
        }
    }

    static void safedk_kx_clinit_7b25569af4bd53436ab9229e3a881b53() {
        a = LoggerFactory.getLogger(kx.class);
    }

    public kx(kw<Object, Object> callback, Executor executor, long delay) {
        this(callback, executor, delay, new my<Boolean>() { // from class: iqzone.kx.1
            @Override // iqzone.mz
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public Boolean b() throws lp {
                return true;
            }

            @Override // iqzone.my
            public void a(Boolean value) throws lp {
            }
        });
    }

    public kx(kw<Object, Object> callback, Executor executor, long delay, my<Boolean> shouldRun) {
        this.e = new Object();
        this.f = shouldRun;
        this.b = callback;
        this.c = executor;
        this.d = delay;
    }

    public synchronized void a() {
        if (!this.g) {
            try {
                synchronized (this.f) {
                    if (this.f.b().booleanValue()) {
                        this.f.a(false);
                        this.g = true;
                        IQzoneThreadBridge.executorExecute(this.c, new Runnable() { // from class: iqzone.kx.2
                            @Override // java.lang.Runnable
                            public void run() {
                                synchronized (kx.this.e) {
                                    if (kx.this.d != 0) {
                                        try {
                                            kx.this.e.wait(kx.this.d);
                                        } catch (InterruptedException e) {
                                            kx.a.error("<Debouncer><1>, Deboucer interrupted:", (Throwable) e);
                                        }
                                    }
                                }
                                IQzoneThreadBridge.executorExecute(kx.this.c, new Runnable() { // from class: iqzone.kx.2.1
                                    @Override // java.lang.Runnable
                                    public void run() {
                                        kx.this.b.a(null);
                                    }
                                });
                                synchronized (kx.this) {
                                    kx.this.g = false;
                                }
                            }
                        });
                    }
                }
            } catch (lp e) {
                throw new RuntimeException("<Debouncer><2>, this shouldn't happen", e);
            }
        }
    }
}
