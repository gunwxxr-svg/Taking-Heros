package com.chartboost.sdk;

import android.annotation.TargetApi;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.view.Window;
import android.view.WindowManager;
import com.adcolony.sdk.AdColonyAppOptions;
import com.chartboost.sdk.Libraries.CBLogging;
import com.chartboost.sdk.Model.CBError;
import com.chartboost.sdk.c.RunnableC0036c;
import com.chartboost.sdk.h.a;
import com.chartboost.sdk.impl.aq;
import com.chartboost.sdk.impl.c.a;
import com.chartboost.sdk.impl.e.a;
import com.chartboost.sdk.impl.s;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.partials.ChartboostThreadBridge;
import com.safedk.android.utils.Logger;
import com.soomla.traceback.integrations.chartboost.TracebackChartboost;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class Chartboost {
    private Chartboost() {
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX INFO: loaded from: classes2.dex */
    public static final class CBFramework {
        public static final CBFramework CBFrameworkAir = null;
        public static final CBFramework CBFrameworkCocoonJS = null;
        public static final CBFramework CBFrameworkCocos2dx = null;
        public static final CBFramework CBFrameworkCordova = null;
        public static final CBFramework CBFrameworkCorona = null;
        public static final CBFramework CBFrameworkGameSalad = null;
        public static final CBFramework CBFrameworkOther = null;
        public static final CBFramework CBFrameworkPrime31Unreal = null;
        public static final CBFramework CBFrameworkUnity = null;
        public static final CBFramework CBFrameworkWeeby = null;
        private static final /* synthetic */ CBFramework[] b = null;
        private final String a;

        static {
            Logger.d("Chartboost|SafeDK: Execution> Lcom/chartboost/sdk/Chartboost$CBFramework;-><clinit>()V");
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.a, "Lcom/chartboost/sdk/Chartboost$CBFramework;-><clinit>()V");
            safedk_Chartboost$CBFramework_clinit_a3a9d59399b358e29e9c248fae8c2404();
            startTimeStats.stopMeasure("Lcom/chartboost/sdk/Chartboost$CBFramework;-><clinit>()V");
        }

        public static CBFramework valueOf(String name) {
            return (CBFramework) Enum.valueOf(CBFramework.class, name);
        }

        public static CBFramework[] values() {
            return (CBFramework[]) b.clone();
        }

        static void safedk_Chartboost$CBFramework_clinit_a3a9d59399b358e29e9c248fae8c2404() {
            CBFrameworkUnity = new CBFramework("CBFrameworkUnity", 0, AdColonyAppOptions.UNITY);
            CBFrameworkCorona = new CBFramework("CBFrameworkCorona", 1, AdColonyAppOptions.CORONA);
            CBFrameworkAir = new CBFramework("CBFrameworkAir", 2, "AIR");
            CBFrameworkGameSalad = new CBFramework("CBFrameworkGameSalad", 3, "GameSalad");
            CBFrameworkCordova = new CBFramework("CBFrameworkCordova", 4, "Cordova");
            CBFrameworkCocoonJS = new CBFramework("CBFrameworkCocoonJS", 5, "CocoonJS");
            CBFrameworkCocos2dx = new CBFramework("CBFrameworkCocos2dx", 6, "Cocos2dx");
            CBFrameworkPrime31Unreal = new CBFramework("CBFrameworkPrime31Unreal", 7, "Prime31Unreal");
            CBFrameworkWeeby = new CBFramework("CBFrameworkWeeby", 8, "Weeby");
            CBFrameworkOther = new CBFramework("CBFrameworkOther", 9, "Other");
            b = new CBFramework[]{CBFrameworkUnity, CBFrameworkCorona, CBFrameworkAir, CBFrameworkGameSalad, CBFrameworkCordova, CBFrameworkCocoonJS, CBFrameworkCocos2dx, CBFrameworkPrime31Unreal, CBFrameworkWeeby, CBFrameworkOther};
        }

        private CBFramework(String str, int i, String s) {
            super(str, i);
            this.a = s;
        }

        @Override // java.lang.Enum
        public String toString() {
            return this.a;
        }

        public boolean doesWrapperUseCustomShouldDisplayBehavior() {
            return this == CBFrameworkAir || this == CBFrameworkCocos2dx;
        }

        public boolean doesWrapperUseCustomBackgroundingBehavior() {
            return this == CBFrameworkAir;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX INFO: loaded from: classes3.dex */
    public static final class CBMediation {
        public static final CBMediation CBMediationAdMarvel = null;
        public static final CBMediation CBMediationAdMob = null;
        public static final CBMediation CBMediationAerServ = null;
        public static final CBMediation CBMediationFuse = null;
        public static final CBMediation CBMediationFyber = null;
        public static final CBMediation CBMediationHeyZap = null;
        public static final CBMediation CBMediationHyprMX = null;
        public static final CBMediation CBMediationMoPub = null;
        public static final CBMediation CBMediationOther = null;
        public static final CBMediation CBMediationironSource = null;
        private static final /* synthetic */ CBMediation[] b = null;
        private final String a;

        static {
            Logger.d("Chartboost|SafeDK: Execution> Lcom/chartboost/sdk/Chartboost$CBMediation;-><clinit>()V");
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.a, "Lcom/chartboost/sdk/Chartboost$CBMediation;-><clinit>()V");
            safedk_Chartboost$CBMediation_clinit_b9d37e6c3de756f557daa9ead250b1a6();
            startTimeStats.stopMeasure("Lcom/chartboost/sdk/Chartboost$CBMediation;-><clinit>()V");
        }

        public static CBMediation valueOf(String name) {
            return (CBMediation) Enum.valueOf(CBMediation.class, name);
        }

        public static CBMediation[] values() {
            return (CBMediation[]) b.clone();
        }

        static void safedk_Chartboost$CBMediation_clinit_b9d37e6c3de756f557daa9ead250b1a6() {
            CBMediationAdMarvel = new CBMediation("CBMediationAdMarvel", 0, AdColonyAppOptions.ADMARVEL);
            CBMediationAdMob = new CBMediation("CBMediationAdMob", 1, AdColonyAppOptions.ADMOB);
            CBMediationFuse = new CBMediation("CBMediationFuse", 2, "Fuse");
            CBMediationFyber = new CBMediation("CBMediationFyber", 3, AdColonyAppOptions.FYBER);
            CBMediationHeyZap = new CBMediation("CBMediationHeyZap", 4, "HeyZap");
            CBMediationMoPub = new CBMediation("CBMediationMoPub", 5, AdColonyAppOptions.MOPUB);
            CBMediationironSource = new CBMediation("CBMediationironSource", 6, AdColonyAppOptions.IRONSOURCE);
            CBMediationHyprMX = new CBMediation("CBMediationHyprMX", 7, "HyprMX");
            CBMediationAerServ = new CBMediation("CBMediationAerServ", 8, "AerServ");
            CBMediationOther = new CBMediation("CBMediationOther", 9, "Other");
            b = new CBMediation[]{CBMediationAdMarvel, CBMediationAdMob, CBMediationFuse, CBMediationFyber, CBMediationHeyZap, CBMediationMoPub, CBMediationironSource, CBMediationHyprMX, CBMediationAerServ, CBMediationOther};
        }

        private CBMediation(String str, int i, String s) {
            super(str, i);
            this.a = s;
        }

        @Override // java.lang.Enum
        public String toString() {
            return this.a;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX INFO: loaded from: classes3.dex */
    public static final class CBPIDataUseConsent {
        public static final CBPIDataUseConsent NO_BEHAVIORAL = null;
        public static final CBPIDataUseConsent UNKNOWN = null;
        public static final CBPIDataUseConsent YES_BEHAVIORAL = null;
        private static Map<Integer, CBPIDataUseConsent> b;
        private static final /* synthetic */ CBPIDataUseConsent[] c = null;
        private int a;

        static {
            Logger.d("Chartboost|SafeDK: Execution> Lcom/chartboost/sdk/Chartboost$CBPIDataUseConsent;-><clinit>()V");
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.a, "Lcom/chartboost/sdk/Chartboost$CBPIDataUseConsent;-><clinit>()V");
            safedk_Chartboost$CBPIDataUseConsent_clinit_5a2b2e995005812973901009d4dd3485();
            startTimeStats.stopMeasure("Lcom/chartboost/sdk/Chartboost$CBPIDataUseConsent;-><clinit>()V");
        }

        public static CBPIDataUseConsent valueOf(String name) {
            return (CBPIDataUseConsent) Enum.valueOf(CBPIDataUseConsent.class, name);
        }

        public static CBPIDataUseConsent[] values() {
            return (CBPIDataUseConsent[]) c.clone();
        }

        static void safedk_Chartboost$CBPIDataUseConsent_clinit_5a2b2e995005812973901009d4dd3485() {
            UNKNOWN = new CBPIDataUseConsent("UNKNOWN", 0, -1);
            NO_BEHAVIORAL = new CBPIDataUseConsent("NO_BEHAVIORAL", 1, 0);
            YES_BEHAVIORAL = new CBPIDataUseConsent("YES_BEHAVIORAL", 2, 1);
            c = new CBPIDataUseConsent[]{UNKNOWN, NO_BEHAVIORAL, YES_BEHAVIORAL};
            b = new HashMap();
            for (CBPIDataUseConsent cBPIDataUseConsent : values()) {
                b.put(Integer.valueOf(cBPIDataUseConsent.a), cBPIDataUseConsent);
            }
        }

        private CBPIDataUseConsent(String str, int i, int value) {
            super(str, i);
            this.a = value;
        }

        public static CBPIDataUseConsent valueOf(int pageType) {
            CBPIDataUseConsent cBPIDataUseConsent = b.get(Integer.valueOf(pageType));
            return cBPIDataUseConsent == null ? UNKNOWN : cBPIDataUseConsent;
        }

        public int getValue() {
            return this.a;
        }
    }

    public static void startWithAppId(Activity activity, String appId, String appSignature) {
        aq.a("Chartboost.startWithAppId", activity);
        f fVar = new f(0);
        fVar.h = activity;
        fVar.i = appId;
        fVar.j = appSignature;
        h.b(fVar);
    }

    public static void setPIDataUseConsent(Context context, CBPIDataUseConsent consent) {
        h.a(context, consent);
    }

    public static CBPIDataUseConsent getPIDataUseConsent() {
        return i.x;
    }

    @Deprecated
    public static void restrictDataCollection(Context context, boolean restrict) {
        setPIDataUseConsent(context, restrict ? CBPIDataUseConsent.NO_BEHAVIORAL : CBPIDataUseConsent.UNKNOWN);
    }

    public static void onCreate(Activity activity) {
        aq.a("Chartboost.onCreate", activity);
        h hVarA = h.a();
        if (hVarA != null && !i.s) {
            hVarA.q.b(activity);
        }
    }

    public static void onStart(Activity activity) {
        aq.a("Chartboost.onStart", activity);
        h hVarA = h.a();
        if (hVarA != null && !i.s) {
            hVarA.q.d(activity);
        }
    }

    public static void onResume(Activity activity) {
        aq.a("Chartboost.onResume", activity);
        h hVarA = h.a();
        if (hVarA != null && !i.s) {
            hVarA.q.f(activity);
        }
    }

    public static void onPause(Activity activity) {
        aq.a("Chartboost.onPause", activity);
        h hVarA = h.a();
        if (hVarA != null && !i.s) {
            hVarA.q.g(activity);
        }
    }

    public static void onStop(Activity activity) {
        aq.a("Chartboost.onStop", activity);
        h hVarA = h.a();
        if (hVarA != null && !i.s) {
            hVarA.q.h(activity);
        }
    }

    public static boolean onBackPressed() {
        aq.a("Chartboost.onBackPressed");
        h hVarA = h.a();
        if (hVarA == null) {
            return false;
        }
        return hVarA.q.j();
    }

    public static void onDestroy(Activity activity) {
        aq.a("Chartboost.onDestroy", activity);
        h hVarA = h.a();
        if (hVarA != null && !i.s) {
            hVarA.q.j(activity);
        }
    }

    public static boolean hasRewardedVideo(String location) {
        aq.a("Chartboost.hasRewardedVideo", location);
        h hVarA = h.a();
        return (hVarA == null || !b.a() || hVarA.k.a(location) == null) ? false : true;
    }

    public static void cacheRewardedVideo(String location) {
        aq.a("Chartboost.cacheRewardedVideo", location);
        h hVarA = h.a();
        if (hVarA != null && b.a() && h.f()) {
            if (s.a().a(location)) {
                CBLogging.b("Chartboost", "cacheRewardedVideo location cannot be empty");
                Handler handler = hVarA.p;
                com.chartboost.sdk.impl.c cVar = hVarA.l;
                cVar.getClass();
                handler.post(cVar.new a(4, location, CBError.CBImpressionError.INVALID_LOCATION));
                return;
            }
            com.chartboost.sdk.Model.e eVar = hVarA.m.get();
            if ((eVar.y && eVar.E) || (eVar.e && eVar.j)) {
                com.chartboost.sdk.impl.e eVar2 = hVarA.k;
                eVar2.getClass();
                ChartboostThreadBridge.executorExecute(hVarA.a, eVar2.new a(3, location, null, null));
                return;
            }
            Handler handler2 = hVarA.p;
            com.chartboost.sdk.impl.c cVar2 = hVarA.l;
            cVar2.getClass();
            handler2.post(cVar2.new a(4, location, CBError.CBImpressionError.END_POINT_DISABLED));
        }
    }

    public static void showRewardedVideo(String location) {
        aq.a("Chartboost.showRewardedVideo", location);
        h hVarA = h.a();
        if (hVarA != null && b.a() && h.f()) {
            if (s.a().a(location)) {
                CBLogging.b("Chartboost", "showRewardedVideo location cannot be empty");
                Handler handler = hVarA.p;
                com.chartboost.sdk.impl.c cVar = hVarA.l;
                cVar.getClass();
                handler.post(cVar.new a(4, location, CBError.CBImpressionError.INVALID_LOCATION));
                return;
            }
            com.chartboost.sdk.Model.e eVar = hVarA.m.get();
            if ((eVar.y && eVar.E) || (eVar.e && eVar.j)) {
                com.chartboost.sdk.impl.e eVar2 = hVarA.k;
                eVar2.getClass();
                ChartboostThreadBridge.executorExecute(hVarA.a, eVar2.new a(4, location, null, null));
                return;
            }
            Handler handler2 = hVarA.p;
            com.chartboost.sdk.impl.c cVar2 = hVarA.l;
            cVar2.getClass();
            handler2.post(cVar2.new a(4, location, CBError.CBImpressionError.END_POINT_DISABLED));
        }
    }

    public static boolean hasInterstitial(String location) {
        aq.a("Chartboost.hasInterstitial", location);
        h hVarA = h.a();
        return (hVarA == null || !b.a() || hVarA.f.a(location) == null) ? false : true;
    }

    public static void cacheInterstitial(String location) {
        aq.a("Chartboost.cacheInterstitial", location);
        h hVarA = h.a();
        if (hVarA != null && b.a() && h.f()) {
            if (s.a().a(location)) {
                CBLogging.b("Chartboost", "cacheInterstitial location cannot be empty");
                Handler handler = hVarA.p;
                com.chartboost.sdk.impl.c cVar = hVarA.g;
                cVar.getClass();
                handler.post(cVar.new a(4, location, CBError.CBImpressionError.INVALID_LOCATION));
                return;
            }
            com.chartboost.sdk.Model.e eVar = hVarA.m.get();
            if ((eVar.y && eVar.A) || (eVar.e && eVar.g)) {
                com.chartboost.sdk.impl.e eVar2 = hVarA.f;
                eVar2.getClass();
                ChartboostThreadBridge.executorExecute(hVarA.a, eVar2.new a(3, location, null, null));
                return;
            }
            Handler handler2 = hVarA.p;
            com.chartboost.sdk.impl.c cVar2 = hVarA.g;
            cVar2.getClass();
            handler2.post(cVar2.new a(4, location, CBError.CBImpressionError.END_POINT_DISABLED));
        }
    }

    public static void showInterstitial(String location) {
        aq.a("Chartboost.showInterstitial", location);
        h hVarA = h.a();
        if (hVarA != null && b.a() && h.f()) {
            if (s.a().a(location)) {
                CBLogging.b("Chartboost", "showInterstitial location cannot be empty");
                Handler handler = hVarA.p;
                com.chartboost.sdk.impl.c cVar = hVarA.g;
                cVar.getClass();
                handler.post(cVar.new a(4, location, CBError.CBImpressionError.INVALID_LOCATION));
                return;
            }
            com.chartboost.sdk.Model.e eVar = hVarA.m.get();
            if ((eVar.y && eVar.A) || (eVar.e && eVar.g)) {
                com.chartboost.sdk.impl.e eVar2 = hVarA.f;
                eVar2.getClass();
                ChartboostThreadBridge.executorExecute(hVarA.a, eVar2.new a(4, location, null, null));
                return;
            }
            Handler handler2 = hVarA.p;
            com.chartboost.sdk.impl.c cVar2 = hVarA.g;
            cVar2.getClass();
            handler2.post(cVar2.new a(4, location, CBError.CBImpressionError.END_POINT_DISABLED));
        }
    }

    @Deprecated
    public static void closeImpression() {
    }

    public static boolean hasMoreApps(String location) {
        return false;
    }

    public static void cacheMoreApps(String location) {
        h hVarA = h.a();
        if (hVarA != null && b.a() && h.f()) {
            hVarA.getClass();
            h.a aVar = hVarA.new a(5);
            aVar.b = location;
            hVarA.p.postDelayed(aVar, com.chartboost.sdk.Libraries.b.c);
        }
    }

    public static void showMoreApps(String location) {
        cacheMoreApps(location);
    }

    public static boolean isAnyViewVisible() {
        aq.a("Chartboost.isAnyViewVisible");
        h hVarA = h.a();
        return hVarA != null && hVarA.q.e();
    }

    public static void setMediation(CBMediation mediation, String libraryVersion) {
        aq.a("Chartboost.setMediation");
        f fVar = new f(3);
        fVar.c = mediation;
        fVar.d = libraryVersion;
        h.b(fVar);
    }

    public static void setFramework(CBFramework framework, String version) {
        aq.a("Chartboost.setFramework");
        f fVar = new f(4);
        fVar.b = framework;
        fVar.d = version;
        h.b(fVar);
    }

    @Deprecated
    public static void setFrameworkVersion(String version) {
        aq.a("Chartboost.setFrameworkVersion", version);
        f fVar = new f(5);
        fVar.d = version;
        h.b(fVar);
    }

    public static void setChartboostWrapperVersion(String version) {
        aq.a("Chartboost.setChartboostWrapperVersion", version);
        f fVar = new f(5);
        fVar.d = version;
        h.b(fVar);
    }

    public static String getCustomId() {
        return !b.b() ? "" : i.a;
    }

    public static void setCustomId(String customID) {
        aq.a("Chartboost.setCustomId", customID);
        f fVar = new f(6);
        fVar.e = customID;
        h.b(fVar);
    }

    public static void setLoggingLevel(CBLogging.Level lvl) {
        aq.a("Chartboost.setLoggingLevel", lvl.toString());
        f fVar = new f(7);
        fVar.f = lvl;
        h.b(fVar);
    }

    public static CBLogging.Level getLoggingLevel() {
        b.b();
        return CBLogging.a;
    }

    public static a getDelegate() {
        return i.c;
    }

    public static void setDelegate(ChartboostDelegate delegate) {
        aq.a("Chartboost.setDelegate", delegate);
        f fVar = new f(8);
        fVar.g = delegate;
        h.b(fVar);
    }

    public static boolean getAutoCacheAds() {
        return i.t;
    }

    public static void setAutoCacheAds(boolean autoCacheAds) {
        aq.a("Chartboost.setAutoCacheAds", autoCacheAds);
        h hVarA = h.a();
        if (hVarA != null) {
            hVarA.getClass();
            h.a aVar = hVarA.new a(1);
            aVar.c = autoCacheAds;
            h.b(aVar);
        }
    }

    public static void setShouldRequestInterstitialsInFirstSession(boolean shouldRequest) {
        aq.a("Chartboost.setShouldRequestInterstitialsInFirstSession", shouldRequest);
        if (b.b()) {
            f fVar = new f(1);
            fVar.a = shouldRequest;
            h.b(fVar);
        }
    }

    public static void setShouldDisplayLoadingViewForMoreApps(boolean shouldDisplay) {
    }

    public static void setShouldPrefetchVideoContent(boolean shouldPrefetch) {
        aq.a("Chartboost.setShouldPrefetchVideoContent", shouldPrefetch);
        h hVarA = h.a();
        if (hVarA != null && b.a()) {
            hVarA.getClass();
            h.a aVar = hVarA.new a(2);
            aVar.d = shouldPrefetch;
            h.b(aVar);
        }
    }

    public static String getSDKVersion() {
        return TracebackChartboost.SDK_MAX_SUPPORTED_VERSION;
    }

    public static void setShouldHideSystemUI(Boolean hide) {
        aq.a("Chartboost.setHideSystemUI", hide);
        i.g = hide.booleanValue();
    }

    public static boolean isWebViewEnabled() {
        h hVarA = h.a();
        return hVarA == null || hVarA.m.get().y;
    }

    @TargetApi(14)
    public static void setActivityCallbacks(boolean enabled) {
        Activity activityA;
        Application.ActivityLifecycleCallbacks activityLifecycleCallbacks;
        aq.a("Chartboost.setActivityCallbacks", enabled);
        h hVarA = h.a();
        if (hVarA != null && (activityA = hVarA.q.a()) != null && (activityLifecycleCallbacks = hVarA.q.h) != null) {
            if (!i.s && enabled) {
                Application application = activityA.getApplication();
                if (activityLifecycleCallbacks != null) {
                    application.registerActivityLifecycleCallbacks(activityLifecycleCallbacks);
                }
                i.s = true;
                return;
            }
            if (i.s && !enabled) {
                activityA.getApplication().unregisterActivityLifecycleCallbacks(activityLifecycleCallbacks);
                i.s = false;
            }
        }
    }

    private static void showInterstitialAIR(String location, boolean show) {
        h hVarA = h.a();
        if (hVarA != null && b.a() && h.f()) {
            com.chartboost.sdk.Model.e eVar = hVarA.m.get();
            if ((eVar.y && eVar.A) || (eVar.e && eVar.g)) {
                Handler handler = hVarA.p;
                com.chartboost.sdk.impl.c cVar = hVarA.g;
                cVar.getClass();
                handler.post(cVar.new a(4, location, CBError.CBImpressionError.INTERNAL));
                return;
            }
            i.c.didFailToLoadInterstitial(location, CBError.CBImpressionError.END_POINT_DISABLED);
        }
    }

    private static void showMoreAppsAIR(String location, boolean show) {
        cacheMoreApps(location);
    }

    private static void showRewardedVideoAIR(String location, boolean show) {
        h hVarA = h.a();
        if (hVarA != null && b.a() && h.f()) {
            com.chartboost.sdk.Model.e eVar = hVarA.m.get();
            if ((eVar.y && eVar.E) || (eVar.e && eVar.j)) {
                Handler handler = hVarA.p;
                com.chartboost.sdk.impl.c cVar = hVarA.g;
                cVar.getClass();
                handler.post(cVar.new a(4, location, CBError.CBImpressionError.INTERNAL));
                return;
            }
            i.c.didFailToLoadRewardedVideo(location, CBError.CBImpressionError.END_POINT_DISABLED);
        }
    }

    private static void forwardTouchEventsAIR(boolean forward) {
        h hVarA = h.a();
        if (hVarA != null) {
            c cVar = hVarA.q;
            cVar.getClass();
            c.RunnableC0036c runnableC0036c = cVar.new RunnableC0036c(6);
            runnableC0036c.c = forward;
            h.b(runnableC0036c);
        }
    }

    @TargetApi(28)
    public static void setActivityAttrs(Activity activity) {
        if (activity == null || !i.g) {
            if ((activity.getWindow().getAttributes().flags & 1024) != 0) {
                CBLogging.d("Chartboost", "Attempting to show Status and Navigation bars on a fullscreen activity. Please change your Chartboost activity theme to: \"@android:style/Theme.Translucent\"` in your Manifest file");
                return;
            }
            return;
        }
        Window window = activity.getWindow();
        int i = Build.VERSION.SDK_INT >= 19 ? 5894 : 1798;
        if (Build.VERSION.SDK_INT >= 28) {
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.layoutInDisplayCutoutMode = 1;
            window.setAttributes(attributes);
        }
        window.getDecorView().setSystemUiVisibility(i);
    }
}
