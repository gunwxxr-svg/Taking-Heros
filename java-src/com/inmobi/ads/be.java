package com.inmobi.ads;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import com.squareup.picasso.Picasso;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: PicassoWrapper.java */
/* JADX INFO: loaded from: classes.dex */
@TargetApi(14)
public class be {
    private static final String a = null;

    @SuppressLint({"StaticFieldLeak"})
    private static volatile Picasso b;
    private static final Object c = null;
    private static List<WeakReference<Context>> d;
    private static Application.ActivityLifecycleCallbacks e;

    static {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/ads/be;-><clinit>()V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/ads/be;-><clinit>()V");
            safedk_be_clinit_ba71b95bfff422951dfa6fa6f3b2cb3c();
            startTimeStats.stopMeasure("Lcom/inmobi/ads/be;-><clinit>()V");
        }
    }

    public static Picasso safedk_Picasso$Builder_build_844f57e0cbea720ce321aee917976488(Picasso.Builder p0) {
        Logger.d("Picasso|SafeDK: Call> Lcom/squareup/picasso/Picasso$Builder;->build()Lcom/squareup/picasso/Picasso;");
        if (!DexBridge.isSDKEnabled("com.squareup.picasso")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.squareup.picasso", "Lcom/squareup/picasso/Picasso$Builder;->build()Lcom/squareup/picasso/Picasso;");
        Picasso picassoBuild = p0.build();
        startTimeStats.stopMeasure("Lcom/squareup/picasso/Picasso$Builder;->build()Lcom/squareup/picasso/Picasso;");
        return picassoBuild;
    }

    public static Picasso.Builder safedk_Picasso$Builder_init_a88efca2154e303816979e38f37977c2(Context p0) {
        Logger.d("Picasso|SafeDK: Call> Lcom/squareup/picasso/Picasso$Builder;-><init>(Landroid/content/Context;)V");
        if (!DexBridge.isSDKEnabled("com.squareup.picasso")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.squareup.picasso", "Lcom/squareup/picasso/Picasso$Builder;-><init>(Landroid/content/Context;)V");
        Picasso.Builder builder = new Picasso.Builder(p0);
        startTimeStats.stopMeasure("Lcom/squareup/picasso/Picasso$Builder;-><init>(Landroid/content/Context;)V");
        return builder;
    }

    static /* synthetic */ Picasso f() {
        b = null;
        return null;
    }

    static void safedk_be_clinit_ba71b95bfff422951dfa6fa6f3b2cb3c() {
        a = be.class.getSimpleName();
        c = new Object();
        d = new ArrayList();
        e = new AnonymousClass1();
    }

    public static Picasso a(Context context) {
        synchronized (c) {
            if (!c(context)) {
                d.add(new WeakReference<>(context));
            }
            if (b == null) {
                b = safedk_Picasso$Builder_build_844f57e0cbea720ce321aee917976488(safedk_Picasso$Builder_init_a88efca2154e303816979e38f37977c2(context));
                if (context instanceof Activity) {
                    Application application = ((Activity) context).getApplication();
                    Application.ActivityLifecycleCallbacks activityLifecycleCallbacks = e;
                    if (activityLifecycleCallbacks != null) {
                        application.registerActivityLifecycleCallbacks(activityLifecycleCallbacks);
                    }
                }
            }
        }
        return b;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean c(Context context) {
        for (int i = 0; i < d.size(); i++) {
            Context context2 = d.get(i).get();
            if (context2 != null && context2.equals(context)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: com.inmobi.ads.be$1, reason: invalid class name */
    /* JADX INFO: compiled from: PicassoWrapper.java */
    /* JADX INFO: loaded from: classes3.dex */
    static class AnonymousClass1 implements Application.ActivityLifecycleCallbacks {
        /* JADX WARN: Illegal instructions before constructor call */
        AnonymousClass1() {
            Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/ads/be$1;-><init>()V");
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            this(startTimeStats);
            startTimeStats.stopMeasure("Lcom/inmobi/ads/be$1;-><init>()V");
        }

        public static void safedk_Picasso_shutdown_7abec6b85174518e31a4edf051da18aa(Picasso p0) {
            Logger.d("Picasso|SafeDK: Call> Lcom/squareup/picasso/Picasso;->shutdown()V");
            if (DexBridge.isSDKEnabled("com.squareup.picasso")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.squareup.picasso", "Lcom/squareup/picasso/Picasso;->shutdown()V");
                p0.shutdown();
                startTimeStats.stopMeasure("Lcom/squareup/picasso/Picasso;->shutdown()V");
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityCreated(Activity activity, Bundle bundle) {
            Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/ads/be$1;->onActivityCreated(Landroid/app/Activity;Landroid/os/Bundle;)V");
            if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/ads/be$1;->onActivityCreated(Landroid/app/Activity;Landroid/os/Bundle;)V");
                safedk_be$1_onActivityCreated_195345f0a8a0e94ffa24603d0f2f1653(activity, bundle);
                startTimeStats.stopMeasure("Lcom/inmobi/ads/be$1;->onActivityCreated(Landroid/app/Activity;Landroid/os/Bundle;)V");
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityDestroyed(Activity activity) {
            Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/ads/be$1;->onActivityDestroyed(Landroid/app/Activity;)V");
            if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/ads/be$1;->onActivityDestroyed(Landroid/app/Activity;)V");
                safedk_be$1_onActivityDestroyed_0458ffa29723118152ab17ae4e1d2e0f(activity);
                startTimeStats.stopMeasure("Lcom/inmobi/ads/be$1;->onActivityDestroyed(Landroid/app/Activity;)V");
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityPaused(Activity activity) {
            Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/ads/be$1;->onActivityPaused(Landroid/app/Activity;)V");
            if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/ads/be$1;->onActivityPaused(Landroid/app/Activity;)V");
                safedk_be$1_onActivityPaused_3a9803bc61515a3cd4a64803fe64f53c(activity);
                startTimeStats.stopMeasure("Lcom/inmobi/ads/be$1;->onActivityPaused(Landroid/app/Activity;)V");
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityResumed(Activity activity) {
            Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/ads/be$1;->onActivityResumed(Landroid/app/Activity;)V");
            if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/ads/be$1;->onActivityResumed(Landroid/app/Activity;)V");
                safedk_be$1_onActivityResumed_3b3d764bb9d63c08864179fab365fdb9(activity);
                startTimeStats.stopMeasure("Lcom/inmobi/ads/be$1;->onActivityResumed(Landroid/app/Activity;)V");
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
            Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/ads/be$1;->onActivitySaveInstanceState(Landroid/app/Activity;Landroid/os/Bundle;)V");
            if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/ads/be$1;->onActivitySaveInstanceState(Landroid/app/Activity;Landroid/os/Bundle;)V");
                safedk_be$1_onActivitySaveInstanceState_24490ec19ac6a92bc97ae192721517b4(activity, bundle);
                startTimeStats.stopMeasure("Lcom/inmobi/ads/be$1;->onActivitySaveInstanceState(Landroid/app/Activity;Landroid/os/Bundle;)V");
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityStarted(Activity activity) {
            Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/ads/be$1;->onActivityStarted(Landroid/app/Activity;)V");
            if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/ads/be$1;->onActivityStarted(Landroid/app/Activity;)V");
                safedk_be$1_onActivityStarted_cef516bdef88ae14e5c49829c78618a5(activity);
                startTimeStats.stopMeasure("Lcom/inmobi/ads/be$1;->onActivityStarted(Landroid/app/Activity;)V");
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityStopped(Activity activity) {
            Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/ads/be$1;->onActivityStopped(Landroid/app/Activity;)V");
            if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/ads/be$1;->onActivityStopped(Landroid/app/Activity;)V");
                safedk_be$1_onActivityStopped_30fcafcdfb5c762874745f27d806081f(activity);
                startTimeStats.stopMeasure("Lcom/inmobi/ads/be$1;->onActivityStopped(Landroid/app/Activity;)V");
            }
        }

        private AnonymousClass1(StartTimeStats p1) {
            Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/ads/be$1;-><init>()V");
            if (DexBridge.startMeasureIfSDKEnabled("com.inmobi|Lcom/inmobi/ads/be$1;-><init>()V")) {
            }
        }

        public void safedk_be$1_onActivityCreated_195345f0a8a0e94ffa24603d0f2f1653(Activity p0, Bundle p1) {
        }

        public void safedk_be$1_onActivityStarted_cef516bdef88ae14e5c49829c78618a5(Activity p0) {
        }

        public void safedk_be$1_onActivityResumed_3b3d764bb9d63c08864179fab365fdb9(Activity p0) {
        }

        public void safedk_be$1_onActivityPaused_3a9803bc61515a3cd4a64803fe64f53c(Activity p0) {
        }

        public void safedk_be$1_onActivityStopped_30fcafcdfb5c762874745f27d806081f(Activity p0) {
        }

        public void safedk_be$1_onActivitySaveInstanceState_24490ec19ac6a92bc97ae192721517b4(Activity p0, Bundle p1) {
        }

        public void safedk_be$1_onActivityDestroyed_0458ffa29723118152ab17ae4e1d2e0f(Activity p0) {
            synchronized (be.c) {
                if (be.b != null && be.c(p0)) {
                    p0.getApplication().unregisterActivityLifecycleCallbacks(be.e);
                    be.d.remove(p0);
                    if (be.d.isEmpty()) {
                        String unused = be.a;
                        new StringBuilder("Picasso instance ").append(be.b.toString()).append(" shutdown");
                        safedk_Picasso_shutdown_7abec6b85174518e31a4edf051da18aa(be.b);
                        be.f();
                    }
                }
            }
        }
    }
}
