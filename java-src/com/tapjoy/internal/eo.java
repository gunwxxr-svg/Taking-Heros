package com.tapjoy.internal;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import com.tapjoy.TapjoyLog;
import com.tapjoy.TapjoyUtil;
import java.util.HashSet;
import java.util.concurrent.CountDownLatch;

/* JADX INFO: loaded from: classes2.dex */
public final class eo {
    private static final eo a = null;
    private Application b;
    private Application.ActivityLifecycleCallbacks c;
    private final HashSet d = new HashSet();

    static {
        Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/internal/eo;-><clinit>()V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.m)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.m, "Lcom/tapjoy/internal/eo;-><clinit>()V");
            safedk_eo_clinit_a168679180dc63341fdf8bbfad04de3c();
            startTimeStats.stopMeasure("Lcom/tapjoy/internal/eo;-><clinit>()V");
        }
    }

    static void safedk_eo_clinit_a168679180dc63341fdf8bbfad04de3c() {
        a = new eo();
    }

    public static void a(Context context) {
        if (Build.VERSION.SDK_INT >= 14 && context != null) {
            eo eoVar = a;
            Context applicationContext = context.getApplicationContext();
            if (eoVar.b == null) {
                try {
                    if (applicationContext instanceof Application) {
                        eoVar.b = (Application) applicationContext;
                    } else {
                        final CountDownLatch countDownLatch = new CountDownLatch(1);
                        TapjoyUtil.runOnMainThread(new Runnable() { // from class: com.tapjoy.internal.eo.1
                            @Override // java.lang.Runnable
                            public final void run() {
                                try {
                                    eo.this.b = eo.b();
                                } catch (Exception e) {
                                    TapjoyLog.w("Tapjoy.ActivityTracker", Log.getStackTraceString(e));
                                } finally {
                                    countDownLatch.countDown();
                                }
                            }
                        });
                        countDownLatch.await();
                    }
                } catch (Exception e) {
                    TapjoyLog.w("Tapjoy.ActivityTracker", Log.getStackTraceString(e));
                }
                if (eoVar.b == null) {
                    return;
                }
            }
            synchronized (eoVar) {
                if (eoVar.c == null) {
                    Activity activityC = d.c();
                    if (activityC != null) {
                        eoVar.d.add(b(activityC));
                    }
                    eoVar.c = new AnonymousClass2(eoVar, eoVar.d);
                    Application application = eoVar.b;
                    Application.ActivityLifecycleCallbacks activityLifecycleCallbacks = eoVar.c;
                    if (activityLifecycleCallbacks != null) {
                        application.registerActivityLifecycleCallbacks(activityLifecycleCallbacks);
                    }
                    fp.a();
                }
            }
        }
    }

    public static void a() {
        if (Build.VERSION.SDK_INT >= 14) {
            eo eoVar = a;
            if (eoVar.b != null) {
                synchronized (eoVar) {
                    if (eoVar.c != null) {
                        eoVar.b.unregisterActivityLifecycleCallbacks(eoVar.c);
                        eoVar.c = null;
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.tapjoy.internal.eo$2, reason: invalid class name */
    /* JADX INFO: loaded from: classes5.dex */
    final class AnonymousClass2 implements Application.ActivityLifecycleCallbacks {
        final /* synthetic */ HashSet a;
        final /* synthetic */ eo b;

        /* JADX WARN: Illegal instructions before constructor call */
        AnonymousClass2(eo eoVar, HashSet hashSet) {
            Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/internal/eo$2;-><init>(Lcom/tapjoy/internal/eo;Ljava/util/HashSet;)V");
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            this(eoVar, hashSet, startTimeStats);
            startTimeStats.stopMeasure("Lcom/tapjoy/internal/eo$2;-><init>(Lcom/tapjoy/internal/eo;Ljava/util/HashSet;)V");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityCreated(Activity activity, Bundle savedInstanceState) {
            Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/internal/eo$2;->onActivityCreated(Landroid/app/Activity;Landroid/os/Bundle;)V");
            if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.m)) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure(com.safedk.android.utils.b.m, "Lcom/tapjoy/internal/eo$2;->onActivityCreated(Landroid/app/Activity;Landroid/os/Bundle;)V");
                safedk_eo$2_onActivityCreated_6abe52b60ed141cb7cced4099e3173b4(activity, savedInstanceState);
                startTimeStats.stopMeasure("Lcom/tapjoy/internal/eo$2;->onActivityCreated(Landroid/app/Activity;Landroid/os/Bundle;)V");
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityDestroyed(Activity activity) {
            Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/internal/eo$2;->onActivityDestroyed(Landroid/app/Activity;)V");
            if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.m)) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure(com.safedk.android.utils.b.m, "Lcom/tapjoy/internal/eo$2;->onActivityDestroyed(Landroid/app/Activity;)V");
                safedk_eo$2_onActivityDestroyed_8de867ef2dbb5c4fd88e51ec0c08383b(activity);
                startTimeStats.stopMeasure("Lcom/tapjoy/internal/eo$2;->onActivityDestroyed(Landroid/app/Activity;)V");
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityPaused(Activity activity) {
            Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/internal/eo$2;->onActivityPaused(Landroid/app/Activity;)V");
            if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.m)) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure(com.safedk.android.utils.b.m, "Lcom/tapjoy/internal/eo$2;->onActivityPaused(Landroid/app/Activity;)V");
                safedk_eo$2_onActivityPaused_0908d487573b62f81551890bc1befe1b(activity);
                startTimeStats.stopMeasure("Lcom/tapjoy/internal/eo$2;->onActivityPaused(Landroid/app/Activity;)V");
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityResumed(Activity activity) {
            Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/internal/eo$2;->onActivityResumed(Landroid/app/Activity;)V");
            if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.m)) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure(com.safedk.android.utils.b.m, "Lcom/tapjoy/internal/eo$2;->onActivityResumed(Landroid/app/Activity;)V");
                safedk_eo$2_onActivityResumed_8505328edfd8c7306f6baacb4cd468b8(activity);
                startTimeStats.stopMeasure("Lcom/tapjoy/internal/eo$2;->onActivityResumed(Landroid/app/Activity;)V");
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivitySaveInstanceState(Activity activity, Bundle outState) {
            Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/internal/eo$2;->onActivitySaveInstanceState(Landroid/app/Activity;Landroid/os/Bundle;)V");
            if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.m)) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure(com.safedk.android.utils.b.m, "Lcom/tapjoy/internal/eo$2;->onActivitySaveInstanceState(Landroid/app/Activity;Landroid/os/Bundle;)V");
                safedk_eo$2_onActivitySaveInstanceState_976876ac3d61e53e47dbc859fa5cba08(activity, outState);
                startTimeStats.stopMeasure("Lcom/tapjoy/internal/eo$2;->onActivitySaveInstanceState(Landroid/app/Activity;Landroid/os/Bundle;)V");
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityStarted(Activity activity) {
            Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/internal/eo$2;->onActivityStarted(Landroid/app/Activity;)V");
            if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.m)) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure(com.safedk.android.utils.b.m, "Lcom/tapjoy/internal/eo$2;->onActivityStarted(Landroid/app/Activity;)V");
                safedk_eo$2_onActivityStarted_ca560ccacd03aa39781da1f108f86755(activity);
                startTimeStats.stopMeasure("Lcom/tapjoy/internal/eo$2;->onActivityStarted(Landroid/app/Activity;)V");
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityStopped(Activity activity) {
            Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/internal/eo$2;->onActivityStopped(Landroid/app/Activity;)V");
            if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.m)) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure(com.safedk.android.utils.b.m, "Lcom/tapjoy/internal/eo$2;->onActivityStopped(Landroid/app/Activity;)V");
                safedk_eo$2_onActivityStopped_32cef16c022b1ff4e9ca9c2b153b033f(activity);
                startTimeStats.stopMeasure("Lcom/tapjoy/internal/eo$2;->onActivityStopped(Landroid/app/Activity;)V");
            }
        }

        private AnonymousClass2(eo p1, HashSet p2, StartTimeStats p3) {
            Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/internal/eo$2;-><init>(Lcom/tapjoy/internal/eo;Ljava/util/HashSet;)V");
            if (DexBridge.startMeasureIfSDKEnabled("com.tapjoy|Lcom/tapjoy/internal/eo$2;-><init>(Lcom/tapjoy/internal/eo;Ljava/util/HashSet;)V")) {
                this.b = p1;
                this.a = p2;
            } else {
                this.b = p1;
                this.a = p2;
            }
        }

        public void safedk_eo$2_onActivityCreated_6abe52b60ed141cb7cced4099e3173b4(Activity p0, Bundle p1) {
        }

        public void safedk_eo$2_onActivityStarted_ca560ccacd03aa39781da1f108f86755(Activity p0) {
            this.a.add(eo.b(p0));
            if (this.a.size() == 1) {
                fp.a();
            }
            d.a(p0);
        }

        public void safedk_eo$2_onActivityResumed_8505328edfd8c7306f6baacb4cd468b8(Activity p0) {
        }

        public void safedk_eo$2_onActivityPaused_0908d487573b62f81551890bc1befe1b(Activity p0) {
        }

        public void safedk_eo$2_onActivityStopped_32cef16c022b1ff4e9ca9c2b153b033f(Activity p0) {
            this.a.remove(eo.b(p0));
            if (this.a.size() <= 0) {
                fp.b();
            }
        }

        public void safedk_eo$2_onActivitySaveInstanceState_976876ac3d61e53e47dbc859fa5cba08(Activity p0, Bundle p1) {
        }

        public void safedk_eo$2_onActivityDestroyed_8de867ef2dbb5c4fd88e51ec0c08383b(Activity p0) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String b(Activity activity) {
        return activity.getClass().getName() + "@" + System.identityHashCode(activity);
    }

    static /* synthetic */ Application b() {
        return (Application) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null);
    }
}
