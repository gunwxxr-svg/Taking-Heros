package com.p002iqzone.android;

import android.app.Activity;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.RelativeLayout;
import com.google.android.exoplayer2.DefaultRenderersFactory;
import com.ironsource.mediationsdk.server.HttpFunctions;
import com.p002iqzone.p003postitial.AdEngine;
import com.p002iqzone.p003postitial.loader.LoadedAd;
import com.safedk.android.SafeDK;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.IQzoneThreadBridge;
import iqzone.ab;
import iqzone.al;
import iqzone.fi;
import iqzone.hl;
import iqzone.iw;
import iqzone.jb;
import iqzone.kz;
import iqzone.lc;
import iqzone.r;
import iqzone.z;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* JADX INFO: loaded from: classes4.dex */
public class IQzoneBannerView extends RelativeLayout {
    public static final String ENVIRONMENT = "";
    private static final Logger a = null;
    private final ExecutorService b;
    private final al c;
    private final Executor d;
    private Activity e;
    private View f;
    private ab g;
    private ab h;
    private boolean i;
    private WeakReference<AdEventsListener> j;
    private String k;
    private int l;
    private ab m;
    private int n;
    private final List<hl> o;
    private int p;
    private long q;
    private AdEventsListener r;
    private boolean s;
    private ViewGroup t;
    private r u;
    private String v;
    private Map<String, String> w;

    static {
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Lcom/iqzone/android/IQzoneBannerView;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.IQzone")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.IQzone", "Lcom/iqzone/android/IQzoneBannerView;-><clinit>()V");
            safedk_IQzoneBannerView_clinit_4e0f6577610ccd02b18ff0de7d11903f();
            startTimeStats.stopMeasure("Lcom/iqzone/android/IQzoneBannerView;-><clinit>()V");
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public IQzoneBannerView(Context activity) {
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Lcom/iqzone/android/IQzoneBannerView;-><init>(Landroid/content/Context;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(activity, startTimeStats);
        startTimeStats.stopMeasure("Lcom/iqzone/android/IQzoneBannerView;-><init>(Landroid/content/Context;)V");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public IQzoneBannerView(Context activity, AttributeSet attrs) {
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Lcom/iqzone/android/IQzoneBannerView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(activity, attrs, startTimeStats);
        startTimeStats.stopMeasure("Lcom/iqzone/android/IQzoneBannerView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public IQzoneBannerView(Context activity, AttributeSet attrs, int defStyle) {
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Lcom/iqzone/android/IQzoneBannerView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(activity, attrs, defStyle, startTimeStats);
        startTimeStats.stopMeasure("Lcom/iqzone/android/IQzoneBannerView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V");
    }

    static /* synthetic */ int a(IQzoneBannerView x0) {
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Lcom/iqzone/android/IQzoneBannerView;->a(Lcom/iqzone/android/IQzoneBannerView;)I");
        if (!DexBridge.isSDKEnabled("com.IQzone")) {
            return 0;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.IQzone", "Lcom/iqzone/android/IQzoneBannerView;->a(Lcom/iqzone/android/IQzoneBannerView;)I");
        int iSafedk_IQzoneBannerView_a_e8304c073a525948837ef1c385739dc9 = safedk_IQzoneBannerView_a_e8304c073a525948837ef1c385739dc9(x0);
        startTimeStats.stopMeasure("Lcom/iqzone/android/IQzoneBannerView;->a(Lcom/iqzone/android/IQzoneBannerView;)I");
        return iSafedk_IQzoneBannerView_a_e8304c073a525948837ef1c385739dc9;
    }

    static /* synthetic */ int a(IQzoneBannerView x0, int x1) {
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Lcom/iqzone/android/IQzoneBannerView;->a(Lcom/iqzone/android/IQzoneBannerView;I)I");
        if (!DexBridge.isSDKEnabled("com.IQzone")) {
            return 0;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.IQzone", "Lcom/iqzone/android/IQzoneBannerView;->a(Lcom/iqzone/android/IQzoneBannerView;I)I");
        int iSafedk_IQzoneBannerView_a_49de3c3ff564632154d4b87b41cb211a = safedk_IQzoneBannerView_a_49de3c3ff564632154d4b87b41cb211a(x0, x1);
        startTimeStats.stopMeasure("Lcom/iqzone/android/IQzoneBannerView;->a(Lcom/iqzone/android/IQzoneBannerView;I)I");
        return iSafedk_IQzoneBannerView_a_49de3c3ff564632154d4b87b41cb211a;
    }

    static /* synthetic */ View a(IQzoneBannerView x0, View x1) {
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Lcom/iqzone/android/IQzoneBannerView;->a(Lcom/iqzone/android/IQzoneBannerView;Landroid/view/View;)Landroid/view/View;");
        if (!DexBridge.isSDKEnabled("com.IQzone")) {
            return new View(SafeDK.getInstance().getApplicationContext());
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.IQzone", "Lcom/iqzone/android/IQzoneBannerView;->a(Lcom/iqzone/android/IQzoneBannerView;Landroid/view/View;)Landroid/view/View;");
        View viewSafedk_IQzoneBannerView_a_5678cd0bd0206a9bf93b650ce55da54c = safedk_IQzoneBannerView_a_5678cd0bd0206a9bf93b650ce55da54c(x0, x1);
        startTimeStats.stopMeasure("Lcom/iqzone/android/IQzoneBannerView;->a(Lcom/iqzone/android/IQzoneBannerView;Landroid/view/View;)Landroid/view/View;");
        return viewSafedk_IQzoneBannerView_a_5678cd0bd0206a9bf93b650ce55da54c;
    }

    static /* synthetic */ ab a(IQzoneBannerView x0, ab x1) {
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Lcom/iqzone/android/IQzoneBannerView;->a(Lcom/iqzone/android/IQzoneBannerView;Liqzone/ab;)Liqzone/ab;");
        if (!DexBridge.isSDKEnabled("com.IQzone")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.IQzone", "Lcom/iqzone/android/IQzoneBannerView;->a(Lcom/iqzone/android/IQzoneBannerView;Liqzone/ab;)Liqzone/ab;");
        ab abVarSafedk_IQzoneBannerView_a_13f85ca3fd97588777d5783e903e340f = safedk_IQzoneBannerView_a_13f85ca3fd97588777d5783e903e340f(x0, x1);
        startTimeStats.stopMeasure("Lcom/iqzone/android/IQzoneBannerView;->a(Lcom/iqzone/android/IQzoneBannerView;Liqzone/ab;)Liqzone/ab;");
        return abVarSafedk_IQzoneBannerView_a_13f85ca3fd97588777d5783e903e340f;
    }

    static /* synthetic */ Logger a() {
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Lcom/iqzone/android/IQzoneBannerView;->a()Lorg/slf4j/Logger;");
        if (!DexBridge.isSDKEnabled("com.IQzone")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.IQzone", "Lcom/iqzone/android/IQzoneBannerView;->a()Lorg/slf4j/Logger;");
        Logger loggerSafedk_IQzoneBannerView_a_5b41e3ace759c230968d2f8270f43a47 = safedk_IQzoneBannerView_a_5b41e3ace759c230968d2f8270f43a47();
        startTimeStats.stopMeasure("Lcom/iqzone/android/IQzoneBannerView;->a()Lorg/slf4j/Logger;");
        return loggerSafedk_IQzoneBannerView_a_5b41e3ace759c230968d2f8270f43a47;
    }

    static /* synthetic */ void a(IQzoneBannerView x0, r x1, String x2, Map x3) {
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Lcom/iqzone/android/IQzoneBannerView;->a(Lcom/iqzone/android/IQzoneBannerView;Liqzone/r;Ljava/lang/String;Ljava/util/Map;)V");
        if (DexBridge.isSDKEnabled("com.IQzone")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.IQzone", "Lcom/iqzone/android/IQzoneBannerView;->a(Lcom/iqzone/android/IQzoneBannerView;Liqzone/r;Ljava/lang/String;Ljava/util/Map;)V");
            safedk_IQzoneBannerView_a_8d7a2d22e31b1cc3356310619e0a932a(x0, x1, x2, x3);
            startTimeStats.stopMeasure("Lcom/iqzone/android/IQzoneBannerView;->a(Lcom/iqzone/android/IQzoneBannerView;Liqzone/r;Ljava/lang/String;Ljava/util/Map;)V");
        }
    }

    private void a(hl foundLoaded) {
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Lcom/iqzone/android/IQzoneBannerView;->a(Liqzone/hl;)V");
        if (DexBridge.isSDKEnabled("com.IQzone")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.IQzone", "Lcom/iqzone/android/IQzoneBannerView;->a(Liqzone/hl;)V");
            safedk_IQzoneBannerView_a_414f4678af86acb5b2e45c56176e0d0d(foundLoaded);
            startTimeStats.stopMeasure("Lcom/iqzone/android/IQzoneBannerView;->a(Liqzone/hl;)V");
        }
    }

    private void a(r thisListener, String placementID, Map<String, String> map) {
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Lcom/iqzone/android/IQzoneBannerView;->a(Liqzone/r;Ljava/lang/String;Ljava/util/Map;)V");
        if (DexBridge.isSDKEnabled("com.IQzone")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.IQzone", "Lcom/iqzone/android/IQzoneBannerView;->a(Liqzone/r;Ljava/lang/String;Ljava/util/Map;)V");
            safedk_IQzoneBannerView_a_80292c0315b395a98628e7bab8b3c5c3(thisListener, placementID, map);
            startTimeStats.stopMeasure("Lcom/iqzone/android/IQzoneBannerView;->a(Liqzone/r;Ljava/lang/String;Ljava/util/Map;)V");
        }
    }

    private void a(boolean fromClick) {
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Lcom/iqzone/android/IQzoneBannerView;->a(Z)V");
        if (DexBridge.isSDKEnabled("com.IQzone")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.IQzone", "Lcom/iqzone/android/IQzoneBannerView;->a(Z)V");
            safedk_IQzoneBannerView_a_6289926c335226f02f7c0b26f7c9bdb5(fromClick);
            startTimeStats.stopMeasure("Lcom/iqzone/android/IQzoneBannerView;->a(Z)V");
        }
    }

    static /* synthetic */ boolean a(IQzoneBannerView x0, boolean x1) {
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Lcom/iqzone/android/IQzoneBannerView;->a(Lcom/iqzone/android/IQzoneBannerView;Z)Z");
        if (!DexBridge.isSDKEnabled("com.IQzone")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.IQzone", "Lcom/iqzone/android/IQzoneBannerView;->a(Lcom/iqzone/android/IQzoneBannerView;Z)Z");
        boolean zSafedk_IQzoneBannerView_a_b5da944d92ff79fdc32ad7d36a8b3f19 = safedk_IQzoneBannerView_a_b5da944d92ff79fdc32ad7d36a8b3f19(x0, x1);
        startTimeStats.stopMeasure("Lcom/iqzone/android/IQzoneBannerView;->a(Lcom/iqzone/android/IQzoneBannerView;Z)Z");
        return zSafedk_IQzoneBannerView_a_b5da944d92ff79fdc32ad7d36a8b3f19;
    }

    static /* synthetic */ int b(IQzoneBannerView x0, int x1) {
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Lcom/iqzone/android/IQzoneBannerView;->b(Lcom/iqzone/android/IQzoneBannerView;I)I");
        if (!DexBridge.isSDKEnabled("com.IQzone")) {
            return 0;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.IQzone", "Lcom/iqzone/android/IQzoneBannerView;->b(Lcom/iqzone/android/IQzoneBannerView;I)I");
        int iSafedk_IQzoneBannerView_b_159d250ace21b2ed4155500fc670c707 = safedk_IQzoneBannerView_b_159d250ace21b2ed4155500fc670c707(x0, x1);
        startTimeStats.stopMeasure("Lcom/iqzone/android/IQzoneBannerView;->b(Lcom/iqzone/android/IQzoneBannerView;I)I");
        return iSafedk_IQzoneBannerView_b_159d250ace21b2ed4155500fc670c707;
    }

    static /* synthetic */ ab b(IQzoneBannerView x0) {
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Lcom/iqzone/android/IQzoneBannerView;->b(Lcom/iqzone/android/IQzoneBannerView;)Liqzone/ab;");
        if (!DexBridge.isSDKEnabled("com.IQzone")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.IQzone", "Lcom/iqzone/android/IQzoneBannerView;->b(Lcom/iqzone/android/IQzoneBannerView;)Liqzone/ab;");
        ab abVarSafedk_IQzoneBannerView_b_0ab68ec28e8770469c67c5818ed57aeb = safedk_IQzoneBannerView_b_0ab68ec28e8770469c67c5818ed57aeb(x0);
        startTimeStats.stopMeasure("Lcom/iqzone/android/IQzoneBannerView;->b(Lcom/iqzone/android/IQzoneBannerView;)Liqzone/ab;");
        return abVarSafedk_IQzoneBannerView_b_0ab68ec28e8770469c67c5818ed57aeb;
    }

    static /* synthetic */ ab b(IQzoneBannerView x0, ab x1) {
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Lcom/iqzone/android/IQzoneBannerView;->b(Lcom/iqzone/android/IQzoneBannerView;Liqzone/ab;)Liqzone/ab;");
        if (!DexBridge.isSDKEnabled("com.IQzone")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.IQzone", "Lcom/iqzone/android/IQzoneBannerView;->b(Lcom/iqzone/android/IQzoneBannerView;Liqzone/ab;)Liqzone/ab;");
        ab abVarSafedk_IQzoneBannerView_b_63a5cd3aabc636966fb72909c496a712 = safedk_IQzoneBannerView_b_63a5cd3aabc636966fb72909c496a712(x0, x1);
        startTimeStats.stopMeasure("Lcom/iqzone/android/IQzoneBannerView;->b(Lcom/iqzone/android/IQzoneBannerView;Liqzone/ab;)Liqzone/ab;");
        return abVarSafedk_IQzoneBannerView_b_63a5cd3aabc636966fb72909c496a712;
    }

    static /* synthetic */ void b(IQzoneBannerView x0, boolean x1) {
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Lcom/iqzone/android/IQzoneBannerView;->b(Lcom/iqzone/android/IQzoneBannerView;Z)V");
        if (DexBridge.isSDKEnabled("com.IQzone")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.IQzone", "Lcom/iqzone/android/IQzoneBannerView;->b(Lcom/iqzone/android/IQzoneBannerView;Z)V");
            safedk_IQzoneBannerView_b_fc62354494a3b6328ffdcf2dce6a117a(x0, x1);
            startTimeStats.stopMeasure("Lcom/iqzone/android/IQzoneBannerView;->b(Lcom/iqzone/android/IQzoneBannerView;Z)V");
        }
    }

    private boolean b() {
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Lcom/iqzone/android/IQzoneBannerView;->b()Z");
        if (!DexBridge.isSDKEnabled("com.IQzone")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.IQzone", "Lcom/iqzone/android/IQzoneBannerView;->b()Z");
        boolean zSafedk_IQzoneBannerView_b_efbfadc2af8de186a49fff18252ffdc8 = safedk_IQzoneBannerView_b_efbfadc2af8de186a49fff18252ffdc8();
        startTimeStats.stopMeasure("Lcom/iqzone/android/IQzoneBannerView;->b()Z");
        return zSafedk_IQzoneBannerView_b_efbfadc2af8de186a49fff18252ffdc8;
    }

    static /* synthetic */ ab c(IQzoneBannerView x0, ab x1) {
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Lcom/iqzone/android/IQzoneBannerView;->c(Lcom/iqzone/android/IQzoneBannerView;Liqzone/ab;)Liqzone/ab;");
        if (!DexBridge.isSDKEnabled("com.IQzone")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.IQzone", "Lcom/iqzone/android/IQzoneBannerView;->c(Lcom/iqzone/android/IQzoneBannerView;Liqzone/ab;)Liqzone/ab;");
        ab abVarSafedk_IQzoneBannerView_c_8c6895e6ee09eb9c3ff9adb2f6311502 = safedk_IQzoneBannerView_c_8c6895e6ee09eb9c3ff9adb2f6311502(x0, x1);
        startTimeStats.stopMeasure("Lcom/iqzone/android/IQzoneBannerView;->c(Lcom/iqzone/android/IQzoneBannerView;Liqzone/ab;)Liqzone/ab;");
        return abVarSafedk_IQzoneBannerView_c_8c6895e6ee09eb9c3ff9adb2f6311502;
    }

    static /* synthetic */ al c(IQzoneBannerView x0) {
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Lcom/iqzone/android/IQzoneBannerView;->c(Lcom/iqzone/android/IQzoneBannerView;)Liqzone/al;");
        if (!DexBridge.isSDKEnabled("com.IQzone")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.IQzone", "Lcom/iqzone/android/IQzoneBannerView;->c(Lcom/iqzone/android/IQzoneBannerView;)Liqzone/al;");
        al alVarSafedk_IQzoneBannerView_c_8851216b700916cebbae82bea89cbabc = safedk_IQzoneBannerView_c_8851216b700916cebbae82bea89cbabc(x0);
        startTimeStats.stopMeasure("Lcom/iqzone/android/IQzoneBannerView;->c(Lcom/iqzone/android/IQzoneBannerView;)Liqzone/al;");
        return alVarSafedk_IQzoneBannerView_c_8851216b700916cebbae82bea89cbabc;
    }

    private void c() {
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Lcom/iqzone/android/IQzoneBannerView;->c()V");
        if (DexBridge.isSDKEnabled("com.IQzone")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.IQzone", "Lcom/iqzone/android/IQzoneBannerView;->c()V");
            safedk_IQzoneBannerView_c_8ae90e887681f818065dbe368f4b3a98();
            startTimeStats.stopMeasure("Lcom/iqzone/android/IQzoneBannerView;->c()V");
        }
    }

    private void d() {
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Lcom/iqzone/android/IQzoneBannerView;->d()V");
        if (DexBridge.isSDKEnabled("com.IQzone")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.IQzone", "Lcom/iqzone/android/IQzoneBannerView;->d()V");
            safedk_IQzoneBannerView_d_47d7658eeaa1125a87e687afbbfa61be();
            startTimeStats.stopMeasure("Lcom/iqzone/android/IQzoneBannerView;->d()V");
        }
    }

    static /* synthetic */ void d(IQzoneBannerView x0) {
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Lcom/iqzone/android/IQzoneBannerView;->d(Lcom/iqzone/android/IQzoneBannerView;)V");
        if (DexBridge.isSDKEnabled("com.IQzone")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.IQzone", "Lcom/iqzone/android/IQzoneBannerView;->d(Lcom/iqzone/android/IQzoneBannerView;)V");
            safedk_IQzoneBannerView_d_a219c2f9fa31d628e7de9648ae639786(x0);
            startTimeStats.stopMeasure("Lcom/iqzone/android/IQzoneBannerView;->d(Lcom/iqzone/android/IQzoneBannerView;)V");
        }
    }

    static /* synthetic */ List e(IQzoneBannerView x0) {
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Lcom/iqzone/android/IQzoneBannerView;->e(Lcom/iqzone/android/IQzoneBannerView;)Ljava/util/List;");
        if (!DexBridge.isSDKEnabled("com.IQzone")) {
            return (List) DexBridge.generateEmptyObject("Ljava/util/List;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.IQzone", "Lcom/iqzone/android/IQzoneBannerView;->e(Lcom/iqzone/android/IQzoneBannerView;)Ljava/util/List;");
        List listSafedk_IQzoneBannerView_e_b89cd9803b05d4715e3e2f6595d69af8 = safedk_IQzoneBannerView_e_b89cd9803b05d4715e3e2f6595d69af8(x0);
        startTimeStats.stopMeasure("Lcom/iqzone/android/IQzoneBannerView;->e(Lcom/iqzone/android/IQzoneBannerView;)Ljava/util/List;");
        return listSafedk_IQzoneBannerView_e_b89cd9803b05d4715e3e2f6595d69af8;
    }

    private void e() {
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Lcom/iqzone/android/IQzoneBannerView;->e()V");
        if (DexBridge.isSDKEnabled("com.IQzone")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.IQzone", "Lcom/iqzone/android/IQzoneBannerView;->e()V");
            safedk_IQzoneBannerView_e_c3ea13af48e5e28e697b181ee0211853();
            startTimeStats.stopMeasure("Lcom/iqzone/android/IQzoneBannerView;->e()V");
        }
    }

    static /* synthetic */ int f(IQzoneBannerView x0) {
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Lcom/iqzone/android/IQzoneBannerView;->f(Lcom/iqzone/android/IQzoneBannerView;)I");
        if (!DexBridge.isSDKEnabled("com.IQzone")) {
            return 0;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.IQzone", "Lcom/iqzone/android/IQzoneBannerView;->f(Lcom/iqzone/android/IQzoneBannerView;)I");
        int iSafedk_IQzoneBannerView_f_d1d34693f13b27b998dcda145f816b70 = safedk_IQzoneBannerView_f_d1d34693f13b27b998dcda145f816b70(x0);
        startTimeStats.stopMeasure("Lcom/iqzone/android/IQzoneBannerView;->f(Lcom/iqzone/android/IQzoneBannerView;)I");
        return iSafedk_IQzoneBannerView_f_d1d34693f13b27b998dcda145f816b70;
    }

    private List<hl> getQueue() {
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Lcom/iqzone/android/IQzoneBannerView;->getQueue()Ljava/util/List;");
        if (!DexBridge.isSDKEnabled("com.IQzone")) {
            return (List) DexBridge.generateEmptyObject("Ljava/util/List;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.IQzone", "Lcom/iqzone/android/IQzoneBannerView;->getQueue()Ljava/util/List;");
        List<hl> listSafedk_IQzoneBannerView_getQueue_4ea43c0369f0b12e4dd21aafee1d42cd = safedk_IQzoneBannerView_getQueue_4ea43c0369f0b12e4dd21aafee1d42cd();
        startTimeStats.stopMeasure("Lcom/iqzone/android/IQzoneBannerView;->getQueue()Ljava/util/List;");
        return listSafedk_IQzoneBannerView_getQueue_4ea43c0369f0b12e4dd21aafee1d42cd;
    }

    public boolean backPressed() {
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Lcom/iqzone/android/IQzoneBannerView;->backPressed()Z");
        if (!DexBridge.isSDKEnabled("com.IQzone")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.IQzone", "Lcom/iqzone/android/IQzoneBannerView;->backPressed()Z");
        boolean zSafedk_IQzoneBannerView_backPressed_b4a25b8c5ab0e59830056715a36357bc = safedk_IQzoneBannerView_backPressed_b4a25b8c5ab0e59830056715a36357bc();
        startTimeStats.stopMeasure("Lcom/iqzone/android/IQzoneBannerView;->backPressed()Z");
        return zSafedk_IQzoneBannerView_backPressed_b4a25b8c5ab0e59830056715a36357bc;
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent ev) {
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Lcom/iqzone/android/IQzoneBannerView;->dispatchTouchEvent(Landroid/view/MotionEvent;)Z");
        if (!DexBridge.isSDKEnabled("com.IQzone")) {
            super.dispatchTouchEvent(ev);
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.IQzone", "Lcom/iqzone/android/IQzoneBannerView;->dispatchTouchEvent(Landroid/view/MotionEvent;)Z");
        boolean zSafedk_IQzoneBannerView_dispatchTouchEvent_724dbb7f54a73822bb329d5c70f9bbf2 = safedk_IQzoneBannerView_dispatchTouchEvent_724dbb7f54a73822bb329d5c70f9bbf2(ev);
        startTimeStats.stopMeasure("Lcom/iqzone/android/IQzoneBannerView;->dispatchTouchEvent(Landroid/view/MotionEvent;)Z");
        return zSafedk_IQzoneBannerView_dispatchTouchEvent_724dbb7f54a73822bb329d5c70f9bbf2;
    }

    public void loadAd(String placementID, int refreshInterval) {
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Lcom/iqzone/android/IQzoneBannerView;->loadAd(Ljava/lang/String;I)V");
        if (DexBridge.isSDKEnabled("com.IQzone")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.IQzone", "Lcom/iqzone/android/IQzoneBannerView;->loadAd(Ljava/lang/String;I)V");
            safedk_IQzoneBannerView_loadAd_f08cbbc06f5a1493d0e455eff79f67cc(placementID, refreshInterval);
            startTimeStats.stopMeasure("Lcom/iqzone/android/IQzoneBannerView;->loadAd(Ljava/lang/String;I)V");
        }
    }

    public synchronized void loadAd(String placementID, int refreshInterval, AdEventsListener listeners) {
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Lcom/iqzone/android/IQzoneBannerView;->loadAd(Ljava/lang/String;ILcom/iqzone/android/AdEventsListener;)V");
        if (DexBridge.isSDKEnabled("com.IQzone")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.IQzone", "Lcom/iqzone/android/IQzoneBannerView;->loadAd(Ljava/lang/String;ILcom/iqzone/android/AdEventsListener;)V");
            safedk_IQzoneBannerView_loadAd_8784d11119a13c8db13c57962bacde3a(placementID, refreshInterval, listeners);
            startTimeStats.stopMeasure("Lcom/iqzone/android/IQzoneBannerView;->loadAd(Ljava/lang/String;ILcom/iqzone/android/AdEventsListener;)V");
        }
    }

    public synchronized void loadAd(String placementID, int refreshIntervalParam, AdEventsListener listenersIn, Map<String, String> map) {
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Lcom/iqzone/android/IQzoneBannerView;->loadAd(Ljava/lang/String;ILcom/iqzone/android/AdEventsListener;Ljava/util/Map;)V");
        if (DexBridge.isSDKEnabled("com.IQzone")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.IQzone", "Lcom/iqzone/android/IQzoneBannerView;->loadAd(Ljava/lang/String;ILcom/iqzone/android/AdEventsListener;Ljava/util/Map;)V");
            safedk_IQzoneBannerView_loadAd_ced6a92fbc7ed7107d400bae0723ff41(placementID, refreshIntervalParam, listenersIn, map);
            startTimeStats.stopMeasure("Lcom/iqzone/android/IQzoneBannerView;->loadAd(Ljava/lang/String;ILcom/iqzone/android/AdEventsListener;Ljava/util/Map;)V");
        }
    }

    public void onAttached(Activity activity) {
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Lcom/iqzone/android/IQzoneBannerView;->onAttached(Landroid/app/Activity;)V");
        if (DexBridge.isSDKEnabled("com.IQzone")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.IQzone", "Lcom/iqzone/android/IQzoneBannerView;->onAttached(Landroid/app/Activity;)V");
            safedk_IQzoneBannerView_onAttached_5d7901b656c2f2bd852a121734805b35(activity);
            startTimeStats.stopMeasure("Lcom/iqzone/android/IQzoneBannerView;->onAttached(Landroid/app/Activity;)V");
        }
    }

    public void onDetached() {
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Lcom/iqzone/android/IQzoneBannerView;->onDetached()V");
        if (DexBridge.isSDKEnabled("com.IQzone")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.IQzone", "Lcom/iqzone/android/IQzoneBannerView;->onDetached()V");
            safedk_IQzoneBannerView_onDetached_61dae11585f596b977ea8f75d1bdf6d7();
            startTimeStats.stopMeasure("Lcom/iqzone/android/IQzoneBannerView;->onDetached()V");
        }
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent ev) {
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Lcom/iqzone/android/IQzoneBannerView;->onInterceptTouchEvent(Landroid/view/MotionEvent;)Z");
        if (!DexBridge.isSDKEnabled("com.IQzone")) {
            super.onInterceptTouchEvent(ev);
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.IQzone", "Lcom/iqzone/android/IQzoneBannerView;->onInterceptTouchEvent(Landroid/view/MotionEvent;)Z");
        boolean zSafedk_IQzoneBannerView_onInterceptTouchEvent_f761136540177d091c8064fc7c4457e6 = safedk_IQzoneBannerView_onInterceptTouchEvent_f761136540177d091c8064fc7c4457e6(ev);
        startTimeStats.stopMeasure("Lcom/iqzone/android/IQzoneBannerView;->onInterceptTouchEvent(Landroid/view/MotionEvent;)Z");
        return zSafedk_IQzoneBannerView_onInterceptTouchEvent_f761136540177d091c8064fc7c4457e6;
    }

    @Override // android.widget.RelativeLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (DexBridge.isSDKEnabled("com.IQzone")) {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        } else {
            setMeasuredDimension(0, 0);
        }
    }

    public void setQueueSize(int queueSize) {
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Lcom/iqzone/android/IQzoneBannerView;->setQueueSize(I)V");
        if (DexBridge.isSDKEnabled("com.IQzone")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.IQzone", "Lcom/iqzone/android/IQzoneBannerView;->setQueueSize(I)V");
            safedk_IQzoneBannerView_setQueueSize_c64c846fb71361cd66dab88e82c5b7f6(queueSize);
            startTimeStats.stopMeasure("Lcom/iqzone/android/IQzoneBannerView;->setQueueSize(I)V");
        }
    }

    static ab safedk_IQzoneBannerView_a_13f85ca3fd97588777d5783e903e340f(IQzoneBannerView p0, ab p1) {
        p0.m = p1;
        return p1;
    }

    static int safedk_IQzoneBannerView_a_49de3c3ff564632154d4b87b41cb211a(IQzoneBannerView p0, int p1) {
        p0.n = p1;
        return p1;
    }

    static View safedk_IQzoneBannerView_a_5678cd0bd0206a9bf93b650ce55da54c(IQzoneBannerView p0, View p1) {
        p0.f = p1;
        return p1;
    }

    static Logger safedk_IQzoneBannerView_a_5b41e3ace759c230968d2f8270f43a47() {
        return a;
    }

    static void safedk_IQzoneBannerView_a_8d7a2d22e31b1cc3356310619e0a932a(IQzoneBannerView p0, r p1, String p2, Map p3) {
        p0.a(p1, p2, p3);
    }

    static boolean safedk_IQzoneBannerView_a_b5da944d92ff79fdc32ad7d36a8b3f19(IQzoneBannerView p0, boolean p1) {
        p0.i = p1;
        return p1;
    }

    static int safedk_IQzoneBannerView_a_e8304c073a525948837ef1c385739dc9(IQzoneBannerView p0) {
        return p0.p;
    }

    static ab safedk_IQzoneBannerView_b_0ab68ec28e8770469c67c5818ed57aeb(IQzoneBannerView p0) {
        return p0.m;
    }

    static int safedk_IQzoneBannerView_b_159d250ace21b2ed4155500fc670c707(IQzoneBannerView p0, int p1) {
        p0.p = p1;
        return p1;
    }

    static ab safedk_IQzoneBannerView_b_63a5cd3aabc636966fb72909c496a712(IQzoneBannerView p0, ab p1) {
        p0.g = p1;
        return p1;
    }

    static void safedk_IQzoneBannerView_b_fc62354494a3b6328ffdcf2dce6a117a(IQzoneBannerView p0, boolean p1) {
        p0.a(p1);
    }

    static al safedk_IQzoneBannerView_c_8851216b700916cebbae82bea89cbabc(IQzoneBannerView p0) {
        return p0.c;
    }

    static ab safedk_IQzoneBannerView_c_8c6895e6ee09eb9c3ff9adb2f6311502(IQzoneBannerView p0, ab p1) {
        p0.h = p1;
        return p1;
    }

    static void safedk_IQzoneBannerView_d_a219c2f9fa31d628e7de9648ae639786(IQzoneBannerView p0) {
        p0.e();
    }

    static List safedk_IQzoneBannerView_e_b89cd9803b05d4715e3e2f6595d69af8(IQzoneBannerView p0) {
        return p0.o;
    }

    static int safedk_IQzoneBannerView_f_d1d34693f13b27b998dcda145f816b70(IQzoneBannerView p0) {
        return p0.n;
    }

    static void safedk_IQzoneBannerView_clinit_4e0f6577610ccd02b18ff0de7d11903f() {
        a = LoggerFactory.getLogger(IQzoneBannerView.class);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private IQzoneBannerView(Context p1, AttributeSet p2, int p3, StartTimeStats p4) {
        super(p1, p2, p3);
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Lcom/iqzone/android/IQzoneBannerView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.IQzone|Lcom/iqzone/android/IQzoneBannerView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V")) {
            return;
        }
        super(p1, p2, p3);
        this.b = new lc(Executors.newFixedThreadPool(30));
        this.o = new ArrayList();
        this.p = 0;
        this.q = 0L;
        this.c = new al(p1, this.b);
        this.d = kz.a(this.b, this.b, 1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private IQzoneBannerView(Context p1, AttributeSet p2, StartTimeStats p3) {
        super(p1, p2);
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Lcom/iqzone/android/IQzoneBannerView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.IQzone|Lcom/iqzone/android/IQzoneBannerView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V")) {
            return;
        }
        super(p1, p2);
        this.b = new lc(Executors.newFixedThreadPool(30));
        this.o = new ArrayList();
        this.p = 0;
        this.q = 0L;
        this.c = new al(p1, this.b);
        this.d = kz.a(this.b, this.b, 1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private IQzoneBannerView(Context p1, StartTimeStats p2) {
        super(p1);
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Lcom/iqzone/android/IQzoneBannerView;-><init>(Landroid/content/Context;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.IQzone|Lcom/iqzone/android/IQzoneBannerView;-><init>(Landroid/content/Context;)V")) {
            return;
        }
        super(p1);
        this.b = new lc(Executors.newFixedThreadPool(30));
        this.o = new ArrayList();
        this.p = 0;
        this.q = 0L;
        this.c = new al(p1, this.b);
        this.d = kz.a(this.b, this.b, 1);
    }

    public void safedk_IQzoneBannerView_setQueueSize_c64c846fb71361cd66dab88e82c5b7f6(int p0) {
        this.p = p0;
    }

    public boolean safedk_IQzoneBannerView_dispatchTouchEvent_724dbb7f54a73822bb329d5c70f9bbf2(MotionEvent p0) {
        if (p0.getAction() == 1) {
            post(new Runnable() { // from class: com.iqzone.android.IQzoneBannerView.1
                @Override // java.lang.Runnable
                public void run() {
                    IQzoneBannerView.a(IQzoneBannerView.this, true);
                    try {
                        IQzoneBannerView.b(IQzoneBannerView.this, true);
                    } catch (Throwable t) {
                        IQzoneBannerView.a().error(HttpFunctions.ERROR_PREFIX, t);
                    }
                }
            });
        }
        a.debug("banner dispatch touch event " + p0.getAction());
        return super.dispatchTouchEvent(p0);
    }

    public boolean safedk_IQzoneBannerView_onInterceptTouchEvent_f761136540177d091c8064fc7c4457e6(MotionEvent p0) {
        a.debug("banner intercept touch event");
        return super.onInterceptTouchEvent(p0);
    }

    public void safedk_IQzoneBannerView_onAttached_5d7901b656c2f2bd852a121734805b35(Activity p0) {
        IQzoneInterstitialAd.attach(p0);
    }

    public void safedk_IQzoneBannerView_onDetached_61dae11585f596b977ea8f75d1bdf6d7() {
        IQzoneInterstitialAd.detach();
        try {
            b();
            this.e = null;
            this.g = null;
        } catch (Throwable t) {
            a.error(HttpFunctions.ERROR_PREFIX, t);
        }
    }

    private void safedk_IQzoneBannerView_a_6289926c335226f02f7c0b26f7c9bdb5(boolean p0) {
        View myCurrentAdView;
        if (!this.s) {
            if (((p0 && this.g != null) || (this.h != null && this.i)) && (myCurrentAdView = this.f) != null && this.e != null) {
                this.s = true;
                removeView(myCurrentAdView);
                RelativeLayout.LayoutParams expandedParams = new RelativeLayout.LayoutParams(-1, -1);
                myCurrentAdView.setLayoutParams(expandedParams);
                if (this.t == null) {
                    this.t = new RelativeLayout(getContext());
                    RelativeLayout.LayoutParams fullscreenParams = new RelativeLayout.LayoutParams(-1, -1);
                    this.t.setBackgroundColor(-16777216);
                    this.e.addContentView(this.t, fullscreenParams);
                } else {
                    ViewParent parent = this.t.getParent();
                    if (parent != null) {
                        ((ViewGroup) parent).removeView(this.t);
                        ViewGroup viewGroup = (ViewGroup) parent;
                        ViewGroup viewGroup2 = this.t;
                        if (viewGroup2 != null) {
                            viewGroup.addView(viewGroup2);
                        }
                    }
                }
                this.t.setVisibility(0);
                ViewGroup viewGroup3 = this.t;
                if (myCurrentAdView != null) {
                    viewGroup3.addView(myCurrentAdView, expandedParams);
                }
                this.g.getListener().a();
            }
        }
    }

    private boolean safedk_IQzoneBannerView_b_efbfadc2af8de186a49fff18252ffdc8() {
        if (!this.s) {
            return false;
        }
        this.s = false;
        ab oldRefreshable = this.m;
        if (oldRefreshable != null) {
            oldRefreshable.getLoadedParams().a().c(fi.d);
        }
        if (this.e != null && this.t != null) {
            this.t.removeAllViews();
            this.t.setVisibility(8);
        }
        return true;
    }

    public void safedk_IQzoneBannerView_loadAd_f08cbbc06f5a1493d0e455eff79f67cc(String p0, int p1) {
        try {
            loadAd(p0, p1, null);
        } catch (Throwable t) {
            a.error(HttpFunctions.ERROR_PREFIX, t);
        }
    }

    public void safedk_IQzoneBannerView_loadAd_8784d11119a13c8db13c57962bacde3a(String p0, int p1, AdEventsListener p2) {
        synchronized (this) {
            loadAd(p0, p1, p2, new HashMap());
        }
    }

    private void safedk_IQzoneBannerView_c_8ae90e887681f818065dbe368f4b3a98() {
        List<hl> myQueue;
        synchronized (this.o) {
            myQueue = new ArrayList<>(this.o);
            this.o.clear();
        }
        for (hl presentationSpace : myQueue) {
            AdEngine.getInstance(this.c).cancel(presentationSpace);
        }
    }

    public void safedk_IQzoneBannerView_loadAd_ced6a92fbc7ed7107d400bae0723ff41(String p0, int p1, AdEventsListener p2, Map<String, String> userData) {
        synchronized (this) {
            try {
                b();
                this.r = p2;
                r thisListener = new r(p2);
                this.k = p0;
                this.l = p1;
                this.j = new WeakReference<>(p2);
                if (this.n == 0) {
                    this.n = p1;
                }
                if (this.n > 0 && this.p == 0) {
                    this.p = 1;
                }
                this.g = null;
                c();
                a(thisListener, p0, userData);
            } catch (Throwable t) {
                a.error(HttpFunctions.ERROR_PREFIX, t);
            }
        }
    }

    private void safedk_IQzoneBannerView_a_80292c0315b395a98628e7bab8b3c5c3(r p0, String p1, Map<String, String> userData) {
        int currentSize;
        int toLoad;
        this.u = p0;
        this.v = p1;
        this.w = userData;
        synchronized (this.o) {
            currentSize = this.o.size();
        }
        if (this.p == 0) {
            toLoad = 1;
        } else {
            toLoad = this.p - currentSize;
        }
        for (int i = 0; i < toLoad; i++) {
            hl presentationSpace = new AnonymousClass2(p0, p1, userData);
            AdEngine.getInstance(this.c).loadAd(presentationSpace);
            synchronized (this.o) {
                this.o.add(presentationSpace);
            }
        }
    }

    /* JADX INFO: renamed from: com.iqzone.android.IQzoneBannerView$2, reason: invalid class name */
    /* JADX INFO: loaded from: classes.dex */
    class AnonymousClass2 implements hl {
        public jb a;
        final /* synthetic */ r b;
        final /* synthetic */ String c;
        final /* synthetic */ Map d;

        AnonymousClass2(r rVar, String str, Map map) {
            this.b = rVar;
            this.c = str;
            this.d = map;
        }

        @Override // iqzone.hl
        public void a(final LoadedAd loadedAd) {
            IQzoneBannerView.a().debug("banner present");
            if (IQzoneBannerView.a(IQzoneBannerView.this) > 0) {
                IQzoneBannerView.a(IQzoneBannerView.this, this.b, this.c, this.d);
            }
            final ab refreshableAd = loadedAd.getRefreshedAd();
            if (IQzoneBannerView.b(IQzoneBannerView.this) != null) {
                IQzoneBannerView.b(IQzoneBannerView.this).getListener().b();
            }
            IQzoneBannerView.a(IQzoneBannerView.this, refreshableAd);
            refreshableAd.getLoadedParams().a().a(d());
            final View adView = (View) refreshableAd.adView().b();
            IQzoneBannerView.a(IQzoneBannerView.this, adView);
            refreshableAd.getPropertyStates().a(new z() { // from class: com.iqzone.android.IQzoneBannerView.2.1
                @Override // iqzone.z
                public void a(String property, String newState, String oldState) {
                    try {
                        if ("CLICK_TO_EXPAND".equals(property) && "true".equals(newState)) {
                            IQzoneBannerView.b(IQzoneBannerView.this, refreshableAd);
                        } else if ("CLICK_TO_ALLOW_EXPAND".equals(property) && "true".equals(newState)) {
                            IQzoneBannerView.c(IQzoneBannerView.this, refreshableAd);
                        } else if ("ALLOW_EXPAND_ON_INTERACTION".equals(property) && "true".equals(newState)) {
                            IQzoneBannerView.b(IQzoneBannerView.this, false);
                        } else if ("ON_DISMISSED".equals(property) && "true".equals(newState)) {
                            AnonymousClass2.this.b.adDismissed();
                        } else if ("BANNER_REFRESH".equals(property)) {
                            try {
                                IQzoneBannerView.a(IQzoneBannerView.this, Integer.parseInt(newState));
                            } catch (Throwable t) {
                                IQzoneBannerView.a().error("ERROR", t);
                            }
                        } else if ("BANNER_QUEUE_SIZE".equals(property)) {
                            try {
                                IQzoneBannerView.b(IQzoneBannerView.this, Integer.parseInt(newState));
                            } catch (Throwable t2) {
                                IQzoneBannerView.a().error("ERROR", t2);
                            }
                        }
                    } catch (Throwable t3) {
                        IQzoneBannerView.a().error(HttpFunctions.ERROR_PREFIX, t3);
                    }
                }
            });
            IQzoneBannerView.a().debug("banner present 2");
            IQzoneBannerView.c(IQzoneBannerView.this).a().a(new Runnable() { // from class: com.iqzone.android.IQzoneBannerView.2.2
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        IQzoneBannerView.a().debug("banner present 3");
                        IQzoneBannerView.this.removeAllViews();
                        ViewGroup.LayoutParams params = new ViewGroup.LayoutParams(-1, -1);
                        IQzoneBannerView iQzoneBannerView = IQzoneBannerView.this;
                        View view = adView;
                        if (view != null) {
                            iQzoneBannerView.addView(view, params);
                        }
                        loadedAd.getRefreshedAd().getLoadedParams().a().b(AnonymousClass2.this.d());
                        IQzoneBannerView.c(IQzoneBannerView.this).a().a(new Runnable() { // from class: com.iqzone.android.IQzoneBannerView.2.2.1
                            @Override // java.lang.Runnable
                            public void run() {
                                if (AnonymousClass2.this.b != null) {
                                    AnonymousClass2.this.b.adImpression();
                                }
                            }
                        });
                        IQzoneBannerView.a().debug("banner present 4");
                    } catch (Throwable t) {
                        IQzoneBannerView.a().error(HttpFunctions.ERROR_PREFIX, t);
                    }
                }
            });
        }

        @Override // iqzone.hl
        public void a() {
            IQzoneBannerView.d(IQzoneBannerView.this);
            IQzoneBannerView.c(IQzoneBannerView.this).a().a(new Runnable() { // from class: com.iqzone.android.IQzoneBannerView.2.3
                @Override // java.lang.Runnable
                public void run() {
                    if (AnonymousClass2.this.b != null) {
                        AnonymousClass2.this.b.adLoaded();
                    }
                }
            });
        }

        @Override // iqzone.hl
        public String b() {
            return "";
        }

        @Override // iqzone.hl
        public String c() {
            return this.c;
        }

        @Override // iqzone.hl
        public fi d() {
            return fi.c;
        }

        @Override // iqzone.hl
        public void a(iw adLoader) {
            synchronized (IQzoneBannerView.e(IQzoneBannerView.this)) {
                IQzoneBannerView.e(IQzoneBannerView.this).remove(this);
            }
            IQzoneBannerView.c(IQzoneBannerView.this).a().a(new Runnable() { // from class: com.iqzone.android.IQzoneBannerView.2.4
                @Override // java.lang.Runnable
                public void run() {
                    if (AnonymousClass2.this.b != null) {
                        AnonymousClass2.this.b.adFailedToLoad();
                    }
                }
            });
        }

        @Override // iqzone.hl
        public void a(jb loadAndCacheAdLoader) {
            this.a = loadAndCacheAdLoader;
        }

        @Override // iqzone.hl
        public jb e() {
            return this.a;
        }

        @Override // iqzone.hl
        public void f() {
            synchronized (IQzoneBannerView.e(IQzoneBannerView.this)) {
                IQzoneBannerView.e(IQzoneBannerView.this).remove(this);
            }
            if (IQzoneBannerView.a(IQzoneBannerView.this) > 0) {
                IQzoneBannerView.this.postDelayed(new Runnable() { // from class: com.iqzone.android.IQzoneBannerView.2.5
                    @Override // java.lang.Runnable
                    public void run() {
                        IQzoneBannerView.a(IQzoneBannerView.this, AnonymousClass2.this.b, AnonymousClass2.this.c, AnonymousClass2.this.d);
                    }
                }, DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS);
            }
            if (this.b != null) {
                IQzoneBannerView.this.post(new Runnable() { // from class: com.iqzone.android.IQzoneBannerView.2.6
                    @Override // java.lang.Runnable
                    public void run() {
                        AnonymousClass2.this.b.adFailedToLoad();
                    }
                });
                this.b.adFailedToLoad();
            }
        }

        @Override // iqzone.hl
        public Map<String, String> g() {
            return new HashMap(this.d);
        }
    }

    private List<hl> safedk_IQzoneBannerView_getQueue_4ea43c0369f0b12e4dd21aafee1d42cd() {
        List<hl> myQueue;
        synchronized (this.o) {
            myQueue = new ArrayList<>(this.o);
        }
        return myQueue;
    }

    private void safedk_IQzoneBannerView_d_47d7658eeaa1125a87e687afbbfa61be() {
        List<hl> myQueue = getQueue();
        hl foundLoaded = null;
        for (hl space : myQueue) {
            if (space.e() != null && space.e().c()) {
                foundLoaded = space;
                break;
            }
            a(space);
        }
        if (foundLoaded == null && this.p > 0) {
            if (this.v != null) {
                a(this.u, this.v, this.w);
            }
        } else {
            a(foundLoaded);
            this.q = System.currentTimeMillis();
            final hl foundLoadedFinal = foundLoaded;
            IQzoneThreadBridge.executorExecute(this.b, new Runnable() { // from class: com.iqzone.android.IQzoneBannerView.3
                @Override // java.lang.Runnable
                public void run() {
                    AdEngine.getInstance(IQzoneBannerView.c(IQzoneBannerView.this)).presentIfLoaded(foundLoadedFinal);
                }
            });
        }
    }

    private void safedk_IQzoneBannerView_e_c3ea13af48e5e28e697b181ee0211853() {
        final long sinceLast = System.currentTimeMillis() - this.q;
        if (this.q == 0) {
            d();
            if (this.n > 0) {
                IQzoneThreadBridge.executorExecute(this.d, new Runnable() { // from class: com.iqzone.android.IQzoneBannerView.4
                    @Override // java.lang.Runnable
                    public void run() {
                        try {
                            Thread.sleep(IQzoneBannerView.f(IQzoneBannerView.this) * 1000);
                            IQzoneBannerView.d(IQzoneBannerView.this);
                        } catch (InterruptedException e) {
                        }
                    }
                });
                return;
            }
            return;
        }
        if (this.n > 0 && sinceLast > this.n * 1000) {
            d();
            IQzoneThreadBridge.executorExecute(this.d, new Runnable() { // from class: com.iqzone.android.IQzoneBannerView.5
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        Thread.sleep(IQzoneBannerView.f(IQzoneBannerView.this) * 1000);
                        IQzoneBannerView.d(IQzoneBannerView.this);
                    } catch (InterruptedException e) {
                    }
                }
            });
        } else if (this.n > 0) {
            IQzoneThreadBridge.executorExecute(this.d, new Runnable() { // from class: com.iqzone.android.IQzoneBannerView.6
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        Thread.sleep(((long) (IQzoneBannerView.f(IQzoneBannerView.this) * 1000)) - sinceLast);
                        IQzoneBannerView.d(IQzoneBannerView.this);
                    } catch (InterruptedException e) {
                    }
                }
            });
        }
    }

    private void safedk_IQzoneBannerView_a_414f4678af86acb5b2e45c56176e0d0d(hl p0) {
        synchronized (this.o) {
            this.o.remove(p0);
        }
    }

    public boolean safedk_IQzoneBannerView_backPressed_b4a25b8c5ab0e59830056715a36357bc() {
        boolean returnVal = b();
        if (returnVal && this.k != null) {
            loadAd(this.k, this.l, this.j.get());
        }
        return returnVal;
    }
}
