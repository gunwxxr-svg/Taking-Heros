package com.p002iqzone.android;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import com.ironsource.mediationsdk.IronSource;
import com.p002iqzone.activities.InterstitialActivity;
import com.p002iqzone.p003postitial.AdEngine;
import com.p002iqzone.p003postitial.loader.LoadedAd;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.IQzoneCameraBridge;
import com.safedk.android.utils.b;
import iqzone.a;
import iqzone.al;
import iqzone.ap;
import iqzone.au;
import iqzone.az;
import iqzone.bf;
import iqzone.bk;
import iqzone.bo;
import iqzone.bq;
import iqzone.bt;
import iqzone.bz;
import iqzone.ce;
import iqzone.cm;
import iqzone.cu;
import iqzone.cz;
import iqzone.de;
import iqzone.dl;
import iqzone.iw;
import iqzone.lc;
import iqzone.o;
import iqzone.p;
import iqzone.q;
import iqzone.r;
import java.util.HashMap;
import java.util.concurrent.Executors;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* JADX INFO: loaded from: classes2.dex */
public class IQzoneInterstitialAd {
    private static final Logger b = null;
    final AdEventsListener a;
    private final String c;
    private final al d;
    private final q e;
    private final Context f;
    private Activity g;
    private boolean h;

    static {
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Lcom/iqzone/android/IQzoneInterstitialAd;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.IQzone")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.IQzone", "Lcom/iqzone/android/IQzoneInterstitialAd;-><clinit>()V");
            safedk_IQzoneInterstitialAd_clinit_3c22d998635d9b8cc04565bae7c8b455();
            startTimeStats.stopMeasure("Lcom/iqzone/android/IQzoneInterstitialAd;-><clinit>()V");
        }
    }

    public static void safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(Context p0, Intent p1) {
        com.safedk.android.utils.Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Context;->startActivity(Landroid/content/Intent;)V");
        if (p1 == null) {
            return;
        }
        BrandSafetyUtils.detectAdClick(p1, "com.IQzone");
        IQzoneCameraBridge.activityStartActivity(p0, p1);
    }

    public static Intent safedk_Intent_addFlags_0e74ef143ff6b4db2d2ac3ec8bd8b4df(Intent p0, int p1) {
        com.safedk.android.utils.Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->addFlags(I)Landroid/content/Intent;");
        return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.addFlags(p1);
    }

    public static Intent safedk_Intent_putExtra_b31e690a1e346846dff74fe73f780049(Intent p0, String p1, int p2) {
        com.safedk.android.utils.Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;");
        return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.putExtra(p1, p2);
    }

    public static void safedk_IronSource_onResume_01bd588c767d5cc1aa81ef5ef80f6dca(Activity p0) {
        com.safedk.android.utils.Logger.d("ironSource|SafeDK: Call> Lcom/ironsource/mediationsdk/IronSource;->onResume(Landroid/app/Activity;)V");
        if (DexBridge.isSDKEnabled(b.e)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.e, "Lcom/ironsource/mediationsdk/IronSource;->onResume(Landroid/app/Activity;)V");
            IronSource.onResume(p0);
            startTimeStats.stopMeasure("Lcom/ironsource/mediationsdk/IronSource;->onResume(Landroid/app/Activity;)V");
        }
    }

    static void safedk_IQzoneInterstitialAd_clinit_3c22d998635d9b8cc04565bae7c8b455() {
        b = LoggerFactory.getLogger(o.class);
    }

    public IQzoneInterstitialAd(Context context, String placementID) {
        this(context, placementID, new AdEventsListener() { // from class: com.iqzone.android.IQzoneInterstitialAd.1
            @Override // com.p002iqzone.android.AdEventsListener
            public void adLoaded() {
            }

            @Override // com.p002iqzone.android.AdEventsListener
            public void adImpression() {
            }

            @Override // com.p002iqzone.android.AdEventsListener
            public void adFailedToLoad() {
            }

            @Override // com.p002iqzone.android.AdEventsListener
            public void videoStarted() {
            }

            @Override // com.p002iqzone.android.AdEventsListener
            public void videoCompleted(boolean skipped) {
            }

            @Override // com.p002iqzone.android.AdEventsListener
            public void adDismissed() {
            }
        });
    }

    public IQzoneInterstitialAd(Context context, String placementID, AdEventsListener loadedListener) {
        this(context, placementID, loadedListener, (Activity) null);
    }

    public IQzoneInterstitialAd(Context context, String placementID, AdEventsListener loadedListener, HashMap<String, String> userData) {
        this(context, placementID, loadedListener, null, userData);
    }

    public IQzoneInterstitialAd(Context context, String placementID, AdEventsListener loadedListener, Activity activity) {
        this(context, placementID, loadedListener, activity, new HashMap());
    }

    public IQzoneInterstitialAd(Context context, String placementID, AdEventsListener loadedListener, Activity activity, HashMap<String, String> userData) {
        this.a = loadedListener;
        this.d = new al(context.getApplicationContext(), new lc(Executors.newFixedThreadPool(10)));
        this.f = context.getApplicationContext();
        this.c = placementID;
        a.a();
        this.e = new q(this.d, context, placementID, new r(loadedListener), userData);
        onAttached(activity);
        AdEngine.getInstance(this.d).loadAd(this.e);
    }

    public boolean isAdLoaded() {
        return AdEngine.getInstance(this.d).isAdLoaded(this.e);
    }

    public void presentIfLoaded() {
        a.a();
        if (isAdLoaded()) {
            this.h = true;
            int mySession = p.a(this.e);
            iw loadedAd = this.e.e().b();
            boolean specialLaunch = false;
            if (loadedAd instanceof LoadedAd) {
                LoadedAd loadedLoadedAd = (LoadedAd) loadedAd;
                specialLaunch = loadedLoadedAd.getRefreshedAd() instanceof bq;
            }
            Intent intent = new Intent(this.f, (Class<?>) InterstitialActivity.class);
            safedk_Intent_putExtra_b31e690a1e346846dff74fe73f780049(intent, InterstitialActivity.LOADED_AD, mySession);
            safedk_Intent_addFlags_0e74ef143ff6b4db2d2ac3ec8bd8b4df(intent, 268435456);
            if (!specialLaunch) {
                safedk_Intent_addFlags_0e74ef143ff6b4db2d2ac3ec8bd8b4df(intent, 8388608);
                safedk_Intent_addFlags_0e74ef143ff6b4db2d2ac3ec8bd8b4df(intent, 1073741824);
            }
            safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(this.f, intent);
        }
    }

    public static void attach(Activity activity) {
        if (activity != null) {
            b.debug("attaching");
            try {
                dl.a(activity);
            } catch (Throwable th) {
                b.error("ERROR");
            }
            try {
                ap.a(activity);
            } catch (Throwable th2) {
                b.error("ERROR");
            }
            try {
                bt.a(activity);
            } catch (Throwable th3) {
                b.error("ERROR");
            }
            try {
                cm.a(activity);
            } catch (Throwable th4) {
                b.error("ERROR");
            }
            try {
                au.a(activity);
            } catch (Throwable th5) {
                b.error("ERROR");
            }
            try {
                bo.a(activity);
            } catch (Throwable th6) {
                b.error("ERROR");
            }
            try {
                de.a(activity);
            } catch (Throwable th7) {
                b.error("ERROR");
            }
            try {
                cu.a(activity);
            } catch (Throwable th8) {
                b.error("ERROR");
            }
            try {
                bk.a(activity);
            } catch (Throwable th9) {
                b.error("ERROR");
            }
            try {
                bf.a(activity);
            } catch (Throwable th10) {
                b.error("ERROR");
            }
            try {
                az.a(activity);
            } catch (Throwable th11) {
                b.error("ERROR");
            }
            try {
                bz.a(activity);
            } catch (Throwable th12) {
                b.error("ERROR");
            }
            try {
                safedk_IronSource_onResume_01bd588c767d5cc1aa81ef5ef80f6dca(activity);
            } catch (Throwable th13) {
                b.error("ERROR");
            }
            try {
                cz.a(activity);
            } catch (Throwable th14) {
                b.error("ERROR");
            }
            try {
                ce.a(activity);
            } catch (Throwable th15) {
                b.error("ERROR");
            }
        }
    }

    public void onAttached(Activity activity) {
        if (activity != null) {
            b.debug("attaching");
            try {
                dl.a(activity);
            } catch (Throwable th) {
                b.error("ERROR");
            }
            try {
                ap.a(activity);
            } catch (Throwable th2) {
                b.error("ERROR");
            }
            try {
                bt.a(activity);
            } catch (Throwable th3) {
                b.error("ERROR");
            }
            try {
                cm.a(activity);
            } catch (Throwable th4) {
                b.error("ERROR");
            }
            try {
                au.a(activity);
            } catch (Throwable th5) {
                b.error("ERROR");
            }
            try {
                bo.a(activity);
            } catch (Throwable th6) {
                b.error("ERROR");
            }
            try {
                de.a(activity);
            } catch (Throwable th7) {
                b.error("ERROR");
            }
            try {
                cu.a(activity);
            } catch (Throwable th8) {
                b.error("ERROR");
            }
            try {
                bf.a(activity);
            } catch (Throwable th9) {
                b.error("ERROR");
            }
            try {
                bk.a(activity);
            } catch (Throwable th10) {
                b.error("ERROR");
            }
            try {
                az.a(activity);
            } catch (Throwable th11) {
                b.error("ERROR");
            }
            try {
                bz.a(activity);
                b.debug("IRONSOURCE.setActivity");
            } catch (Throwable th12) {
                b.error("ERROR");
            }
            try {
                safedk_IronSource_onResume_01bd588c767d5cc1aa81ef5ef80f6dca(activity);
            } catch (Throwable th13) {
                b.error("ERROR");
            }
            try {
                cz.a(activity);
            } catch (Throwable th14) {
                b.error("ERROR");
            }
            try {
                ce.a(activity);
            } catch (Throwable th15) {
                b.error("ERROR");
            }
            this.g = activity;
        }
    }

    public static void detach() {
        b.debug("onDetached");
        try {
            dl.a(null);
        } catch (Throwable th) {
            b.error("ERROR");
        }
        try {
            ap.a(null);
        } catch (Throwable th2) {
            b.error("ERROR");
        }
        try {
            bt.a(null);
        } catch (Throwable th3) {
            b.error("ERROR");
        }
        try {
            cm.a(null);
        } catch (Throwable th4) {
            b.error("ERROR");
        }
        try {
            au.a(null);
        } catch (Throwable th5) {
            b.error("ERROR");
        }
        try {
            bo.a(null);
        } catch (Throwable th6) {
            b.error("ERROR");
        }
        try {
            de.a(null);
        } catch (Throwable th7) {
            b.error("ERROR");
        }
        try {
            cu.a(null);
        } catch (Throwable th8) {
            b.error("ERROR");
        }
        try {
            bf.a(null);
        } catch (Throwable th9) {
            b.error("ERROR");
        }
        try {
            bk.a(null);
        } catch (Throwable th10) {
            b.error("ERROR");
        }
        try {
            az.a(null);
        } catch (Throwable th11) {
            b.error("ERROR");
        }
        try {
            bz.a(null);
        } catch (Throwable th12) {
            b.error("ERROR");
        }
        try {
            cz.a(null);
        } catch (Throwable th13) {
            b.error("ERROR");
        }
        try {
            ce.a(null);
        } catch (Throwable th14) {
            b.error("ERROR");
        }
    }

    public void onDetached() {
        b.debug("onDetached");
        if (!this.h) {
            try {
                dl.a(null);
            } catch (Throwable th) {
                b.error("ERROR");
            }
        }
        try {
            ap.a(null);
        } catch (Throwable th2) {
            b.error("ERROR");
        }
        try {
            bt.a(null);
        } catch (Throwable th3) {
            b.error("ERROR");
        }
        try {
            cm.a(null);
        } catch (Throwable th4) {
            b.error("ERROR");
        }
        try {
            au.a(null);
        } catch (Throwable th5) {
            b.error("ERROR");
        }
        try {
            bo.a(null);
        } catch (Throwable th6) {
            b.error("ERROR");
        }
        try {
            de.a(null);
        } catch (Throwable th7) {
            b.error("ERROR");
        }
        try {
            cu.a(null);
        } catch (Throwable th8) {
            b.error("ERROR");
        }
        try {
            bf.a(null);
        } catch (Throwable th9) {
            b.error("ERROR");
        }
        try {
            bk.a(null);
        } catch (Throwable th10) {
            b.error("ERROR");
        }
        try {
            az.a(null);
        } catch (Throwable th11) {
            b.error("ERROR");
        }
        try {
            b.debug("IRONSOURCE.setactivity null");
            bz.a(null);
        } catch (Throwable th12) {
            b.error("ERROR");
        }
        try {
            cz.a(null);
        } catch (Throwable th13) {
            b.error("ERROR");
        }
        try {
            ce.a(null);
        } catch (Throwable th14) {
            b.error("ERROR");
        }
        this.g = null;
        cancel();
    }

    public void cancel() {
        if (!this.h) {
            try {
                if (this.e != null) {
                    AdEngine.getInstance(this.d).cancel(this.e);
                }
            } catch (Throwable th) {
                b.error("ERROR");
            }
        }
    }
}
