package com.tapjoy.internal;

import com.ironsource.sdk.constants.Constants;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.TapJoyThreadBridge;
import java.util.concurrent.Executor;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes2.dex */
public abstract class dd implements di {
    private static final Logger a = null;
    private final di b = new df() { // from class: com.tapjoy.internal.dd.1
        @Override // com.tapjoy.internal.df
        protected final void a() {
            final dd ddVar = dd.this;
            TapJoyThreadBridge.executorExecute(new Executor() { // from class: com.tapjoy.internal.dd.2
                @Override // java.util.concurrent.Executor
                public final void execute(Runnable command) {
                    TapJoyThreadBridge.threadStart(new Thread(command, dd.this.getClass().getSimpleName()));
                }
            }, new Runnable() { // from class: com.tapjoy.internal.dd.1.1
                @Override // java.lang.Runnable
                public final void run() {
                    try {
                        dd.this.a();
                        c();
                        if (f() == di.a.c) {
                            try {
                                dd.this.b();
                            } catch (Throwable th) {
                                try {
                                    dd.this.c();
                                } catch (Exception e) {
                                    dd.a.log(Level.WARNING, "Error while attempting to shut down the service after failure.", (Throwable) e);
                                }
                                throw th;
                            }
                        }
                        dd.this.c();
                        d();
                    } catch (Throwable th2) {
                        a(th2);
                        throw cu.a(th2);
                    }
                }
            });
        }

        @Override // com.tapjoy.internal.df
        protected final void b() {
            dd.this.d();
        }
    };

    static {
        com.safedk.android.utils.Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/internal/dd;-><clinit>()V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.m)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.m, "Lcom/tapjoy/internal/dd;-><clinit>()V");
            safedk_dd_clinit_c5a87acb937cbe083986d5d56ced0e04();
            startTimeStats.stopMeasure("Lcom/tapjoy/internal/dd;-><clinit>()V");
        }
    }

    public abstract void b();

    static void safedk_dd_clinit_c5a87acb937cbe083986d5d56ced0e04() {
        a = Logger.getLogger(dd.class.getName());
    }

    public void a() {
    }

    public void c() {
    }

    public void d() {
    }

    public String toString() {
        return getClass().getSimpleName() + " [" + f() + Constants.RequestParameters.RIGHT_BRACKETS;
    }

    @Override // com.tapjoy.internal.di
    public final dh e() {
        return this.b.e();
    }

    @Override // com.tapjoy.internal.di
    public final di.a f() {
        return this.b.f();
    }
}
