package com.google.obf;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.SystemClock;
import android.support.v4.util.ArrayMap;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import com.google.ads.interactivemedia.v3.api.AdError;
import com.google.ads.interactivemedia.v3.api.AdEvent;
import com.google.ads.interactivemedia.v3.api.AdProgressInfo;
import com.google.ads.interactivemedia.v3.api.AdsRenderingSettings;
import com.google.ads.interactivemedia.v3.api.BaseDisplayContainer;
import com.google.ads.interactivemedia.v3.api.CompanionAdSlot;
import com.google.ads.interactivemedia.v3.api.CuePoint;
import com.google.ads.interactivemedia.v3.api.ImaSdkSettings;
import com.google.ads.interactivemedia.v3.impl.data.CompanionData;
import com.google.ads.interactivemedia.v3.impl.data.TestingConfiguration;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import java.util.SortedSet;

/* JADX INFO: compiled from: IMASDK */
/* JADX INFO: loaded from: classes2.dex */
public class hk implements hl.a {
    private final Context h;
    private final hl i;
    private hm j;
    private long m;
    private TestingConfiguration n;
    private String o;
    private AdsRenderingSettings p;
    private Map<String, d> a = new HashMap();
    private Map<String, a> b = new HashMap();
    private final Set<String> c = new HashSet();
    private Map<String, b> d = new HashMap();
    private Map<String, e> e = new HashMap();
    private Map<String, hu> f = new HashMap();
    private Map<String, BaseDisplayContainer> g = new HashMap();
    private boolean k = false;
    private Queue<hj> l = new LinkedList();

    /* JADX INFO: renamed from: com.google.obf.hk$2, reason: invalid class name */
    /* JADX INFO: compiled from: IMASDK */
    /* JADX INFO: loaded from: classes4.dex */
    static /* synthetic */ class AnonymousClass2 {
        static final /* synthetic */ int[] c = new int[CompanionData.a.values().length];

        static {
            try {
                c[safedk_CompanionData$a_ordinal_14f50598f10d10bd50744e69eed9af27(safedk_getSField_CompanionData$a_Html_06fd1c3e5696d8b7acab784a1a7ce57b())] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                c[safedk_CompanionData$a_ordinal_14f50598f10d10bd50744e69eed9af27(safedk_getSField_CompanionData$a_IFrame_cbb76b190d09f545c3335fd0c79555db())] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                c[safedk_CompanionData$a_ordinal_14f50598f10d10bd50744e69eed9af27(safedk_getSField_CompanionData$a_Static_b7b13f936143e4a4740a2c0bd2378552())] = 3;
            } catch (NoSuchFieldError e3) {
            }
            b = new int[hj.c.values().length];
            try {
                b[hj.c.initialized.ordinal()] = 1;
            } catch (NoSuchFieldError e4) {
            }
            try {
                b[hj.c.log.ordinal()] = 2;
            } catch (NoSuchFieldError e5) {
            }
            try {
                b[hj.c.displayCompanions.ordinal()] = 3;
            } catch (NoSuchFieldError e6) {
            }
            try {
                b[hj.c.adsLoaded.ordinal()] = 4;
            } catch (NoSuchFieldError e7) {
            }
            try {
                b[hj.c.streamInitialized.ordinal()] = 5;
            } catch (NoSuchFieldError e8) {
            }
            try {
                b[hj.c.error.ordinal()] = 6;
            } catch (NoSuchFieldError e9) {
            }
            try {
                b[hj.c.adMetadata.ordinal()] = 7;
            } catch (NoSuchFieldError e10) {
            }
            try {
                b[hj.c.loaded.ordinal()] = 8;
            } catch (NoSuchFieldError e11) {
            }
            try {
                b[hj.c.contentPauseRequested.ordinal()] = 9;
            } catch (NoSuchFieldError e12) {
            }
            try {
                b[hj.c.contentResumeRequested.ordinal()] = 10;
            } catch (NoSuchFieldError e13) {
            }
            try {
                b[hj.c.complete.ordinal()] = 11;
            } catch (NoSuchFieldError e14) {
            }
            try {
                b[hj.c.allAdsCompleted.ordinal()] = 12;
            } catch (NoSuchFieldError e15) {
            }
            try {
                b[hj.c.cuepointsChanged.ordinal()] = 13;
            } catch (NoSuchFieldError e16) {
            }
            try {
                b[hj.c.skip.ordinal()] = 14;
            } catch (NoSuchFieldError e17) {
            }
            try {
                b[hj.c.start.ordinal()] = 15;
            } catch (NoSuchFieldError e18) {
            }
            try {
                b[hj.c.pause.ordinal()] = 16;
            } catch (NoSuchFieldError e19) {
            }
            try {
                b[hj.c.resume.ordinal()] = 17;
            } catch (NoSuchFieldError e20) {
            }
            try {
                b[hj.c.firstquartile.ordinal()] = 18;
            } catch (NoSuchFieldError e21) {
            }
            try {
                b[hj.c.midpoint.ordinal()] = 19;
            } catch (NoSuchFieldError e22) {
            }
            try {
                b[hj.c.thirdquartile.ordinal()] = 20;
            } catch (NoSuchFieldError e23) {
            }
            try {
                b[hj.c.click.ordinal()] = 21;
            } catch (NoSuchFieldError e24) {
            }
            try {
                b[hj.c.impression.ordinal()] = 22;
            } catch (NoSuchFieldError e25) {
            }
            try {
                b[hj.c.skippableStateChanged.ordinal()] = 23;
            } catch (NoSuchFieldError e26) {
            }
            try {
                b[hj.c.videoClicked.ordinal()] = 24;
            } catch (NoSuchFieldError e27) {
            }
            try {
                b[hj.c.videoIconClicked.ordinal()] = 25;
            } catch (NoSuchFieldError e28) {
            }
            try {
                b[hj.c.adProgress.ordinal()] = 26;
            } catch (NoSuchFieldError e29) {
            }
            try {
                b[hj.c.adBreakReady.ordinal()] = 27;
            } catch (NoSuchFieldError e30) {
            }
            try {
                b[hj.c.adBreakStarted.ordinal()] = 28;
            } catch (NoSuchFieldError e31) {
            }
            try {
                b[hj.c.adBreakEnded.ordinal()] = 29;
            } catch (NoSuchFieldError e32) {
            }
            try {
                b[hj.c.getViewability.ordinal()] = 30;
            } catch (NoSuchFieldError e33) {
            }
            try {
                b[hj.c.reportVastEvent.ordinal()] = 31;
            } catch (NoSuchFieldError e34) {
            }
            a = new int[hj.b.values().length];
            try {
                a[hj.b.adsManager.ordinal()] = 1;
            } catch (NoSuchFieldError e35) {
            }
            try {
                a[hj.b.activityMonitor.ordinal()] = 2;
            } catch (NoSuchFieldError e36) {
            }
            try {
                a[hj.b.videoDisplay.ordinal()] = 3;
            } catch (NoSuchFieldError e37) {
            }
            try {
                a[hj.b.adsLoader.ordinal()] = 4;
            } catch (NoSuchFieldError e38) {
            }
            try {
                a[hj.b.displayContainer.ordinal()] = 5;
            } catch (NoSuchFieldError e39) {
            }
            try {
                a[hj.b.i18n.ordinal()] = 6;
            } catch (NoSuchFieldError e40) {
            }
            try {
                a[hj.b.webViewLoaded.ordinal()] = 7;
            } catch (NoSuchFieldError e41) {
            }
            try {
                a[hj.b.log.ordinal()] = 8;
            } catch (NoSuchFieldError e42) {
            }
        }

        public static int safedk_CompanionData$a_ordinal_14f50598f10d10bd50744e69eed9af27(CompanionData.a p0) {
            Logger.d("InteractiveMediaAds|SafeDK: Call> Lcom/google/ads/interactivemedia/v3/impl/data/CompanionData$a;->ordinal()I");
            if (!DexBridge.isSDKEnabled("com.google.ads.interactivemedia.v3")) {
                return 0;
            }
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.google.ads.interactivemedia.v3", "Lcom/google/ads/interactivemedia/v3/impl/data/CompanionData$a;->ordinal()I");
            int iOrdinal = p0.ordinal();
            startTimeStats.stopMeasure("Lcom/google/ads/interactivemedia/v3/impl/data/CompanionData$a;->ordinal()I");
            return iOrdinal;
        }

        public static CompanionData.a safedk_getSField_CompanionData$a_Html_06fd1c3e5696d8b7acab784a1a7ce57b() {
            Logger.d("InteractiveMediaAds|SafeDK: SField> Lcom/google/ads/interactivemedia/v3/impl/data/CompanionData$a;->Html:Lcom/google/ads/interactivemedia/v3/impl/data/CompanionData$a;");
            if (!DexBridge.isSDKEnabled("com.google.ads.interactivemedia.v3")) {
                return (CompanionData.a) DexBridge.generateEmptyObject("Lcom/google/ads/interactivemedia/v3/impl/data/CompanionData$a;");
            }
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.google.ads.interactivemedia.v3", "Lcom/google/ads/interactivemedia/v3/impl/data/CompanionData$a;->Html:Lcom/google/ads/interactivemedia/v3/impl/data/CompanionData$a;");
            CompanionData.a aVar = CompanionData.a.Html;
            startTimeStats.stopMeasure("Lcom/google/ads/interactivemedia/v3/impl/data/CompanionData$a;->Html:Lcom/google/ads/interactivemedia/v3/impl/data/CompanionData$a;");
            return aVar;
        }

        public static CompanionData.a safedk_getSField_CompanionData$a_IFrame_cbb76b190d09f545c3335fd0c79555db() {
            Logger.d("InteractiveMediaAds|SafeDK: SField> Lcom/google/ads/interactivemedia/v3/impl/data/CompanionData$a;->IFrame:Lcom/google/ads/interactivemedia/v3/impl/data/CompanionData$a;");
            if (!DexBridge.isSDKEnabled("com.google.ads.interactivemedia.v3")) {
                return (CompanionData.a) DexBridge.generateEmptyObject("Lcom/google/ads/interactivemedia/v3/impl/data/CompanionData$a;");
            }
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.google.ads.interactivemedia.v3", "Lcom/google/ads/interactivemedia/v3/impl/data/CompanionData$a;->IFrame:Lcom/google/ads/interactivemedia/v3/impl/data/CompanionData$a;");
            CompanionData.a aVar = CompanionData.a.IFrame;
            startTimeStats.stopMeasure("Lcom/google/ads/interactivemedia/v3/impl/data/CompanionData$a;->IFrame:Lcom/google/ads/interactivemedia/v3/impl/data/CompanionData$a;");
            return aVar;
        }

        public static CompanionData.a safedk_getSField_CompanionData$a_Static_b7b13f936143e4a4740a2c0bd2378552() {
            Logger.d("InteractiveMediaAds|SafeDK: SField> Lcom/google/ads/interactivemedia/v3/impl/data/CompanionData$a;->Static:Lcom/google/ads/interactivemedia/v3/impl/data/CompanionData$a;");
            if (!DexBridge.isSDKEnabled("com.google.ads.interactivemedia.v3")) {
                return (CompanionData.a) DexBridge.generateEmptyObject("Lcom/google/ads/interactivemedia/v3/impl/data/CompanionData$a;");
            }
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.google.ads.interactivemedia.v3", "Lcom/google/ads/interactivemedia/v3/impl/data/CompanionData$a;->Static:Lcom/google/ads/interactivemedia/v3/impl/data/CompanionData$a;");
            CompanionData.a aVar = CompanionData.a.Static;
            startTimeStats.stopMeasure("Lcom/google/ads/interactivemedia/v3/impl/data/CompanionData$a;->Static:Lcom/google/ads/interactivemedia/v3/impl/data/CompanionData$a;");
            return aVar;
        }
    }

    /* JADX INFO: compiled from: IMASDK */
    /* JADX INFO: loaded from: classes5.dex */
    public interface a {
        void a(String str, String str2);

        void a(String str, String str2, String str3);
    }

    /* JADX INFO: compiled from: IMASDK */
    /* JADX INFO: loaded from: classes4.dex */
    public interface b {
        void a(String str, AdError.AdErrorType adErrorType, int i, String str2);

        void a(String str, AdError.AdErrorType adErrorType, AdError.AdErrorCode adErrorCode, String str2);

        void a(String str, hm hmVar, String str2, boolean z);

        void a(String str, hm hmVar, List<Float> list, SortedSet<Float> sortedSet, boolean z);
    }

    /* JADX INFO: compiled from: IMASDK */
    /* JADX INFO: loaded from: classes4.dex */
    public interface d {
        void a(AdError.AdErrorType adErrorType, int i, String str);

        void a(AdError.AdErrorType adErrorType, AdError.AdErrorCode adErrorCode, String str);

        void a(c cVar);

        void a(Map<String, CompanionData> map);
    }

    /* JADX INFO: compiled from: IMASDK */
    /* JADX INFO: loaded from: classes4.dex */
    public interface e {
        void a(hj.c cVar, String str);
    }

    public static boolean safedk_AdsRenderingSettings_isRenderCompanions_dc54d5be034af42c238cc07e669a01d1(AdsRenderingSettings p0) {
        Logger.d("InteractiveMediaAds|SafeDK: Call> Lcom/google/ads/interactivemedia/v3/api/AdsRenderingSettings;->isRenderCompanions()Z");
        if (!DexBridge.isSDKEnabled("com.google.ads.interactivemedia.v3")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.ads.interactivemedia.v3", "Lcom/google/ads/interactivemedia/v3/api/AdsRenderingSettings;->isRenderCompanions()Z");
        boolean zIsRenderCompanions = p0.isRenderCompanions();
        startTimeStats.stopMeasure("Lcom/google/ads/interactivemedia/v3/api/AdsRenderingSettings;->isRenderCompanions()Z");
        return zIsRenderCompanions;
    }

    public static ViewGroup safedk_CompanionAdSlot_getContainer_da752b212bcf4bf71102fe16b0bddcea(CompanionAdSlot p0) {
        Logger.d("InteractiveMediaAds|SafeDK: Call> Lcom/google/ads/interactivemedia/v3/api/CompanionAdSlot;->getContainer()Landroid/view/ViewGroup;");
        if (!DexBridge.isSDKEnabled("com.google.ads.interactivemedia.v3")) {
            return (ViewGroup) DexBridge.generateEmptyObject("Landroid/view/ViewGroup;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.ads.interactivemedia.v3", "Lcom/google/ads/interactivemedia/v3/api/CompanionAdSlot;->getContainer()Landroid/view/ViewGroup;");
        ViewGroup container = p0.getContainer();
        startTimeStats.stopMeasure("Lcom/google/ads/interactivemedia/v3/api/CompanionAdSlot;->getContainer()Landroid/view/ViewGroup;");
        return container;
    }

    public static int safedk_CompanionData$a_ordinal_14f50598f10d10bd50744e69eed9af27(CompanionData.a p0) {
        Logger.d("InteractiveMediaAds|SafeDK: Call> Lcom/google/ads/interactivemedia/v3/impl/data/CompanionData$a;->ordinal()I");
        if (!DexBridge.isSDKEnabled("com.google.ads.interactivemedia.v3")) {
            return 0;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.ads.interactivemedia.v3", "Lcom/google/ads/interactivemedia/v3/impl/data/CompanionData$a;->ordinal()I");
        int iOrdinal = p0.ordinal();
        startTimeStats.stopMeasure("Lcom/google/ads/interactivemedia/v3/impl/data/CompanionData$a;->ordinal()I");
        return iOrdinal;
    }

    public static CompanionData.a safedk_CompanionData_type_64830f5de06dc64895d717bae49d6d1e(CompanionData p0) {
        Logger.d("InteractiveMediaAds|SafeDK: Call> Lcom/google/ads/interactivemedia/v3/impl/data/CompanionData;->type()Lcom/google/ads/interactivemedia/v3/impl/data/CompanionData$a;");
        if (!DexBridge.isSDKEnabled("com.google.ads.interactivemedia.v3")) {
            return (CompanionData.a) DexBridge.generateEmptyObject("Lcom/google/ads/interactivemedia/v3/impl/data/CompanionData$a;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.ads.interactivemedia.v3", "Lcom/google/ads/interactivemedia/v3/impl/data/CompanionData;->type()Lcom/google/ads/interactivemedia/v3/impl/data/CompanionData$a;");
        CompanionData.a aVarType = p0.type();
        startTimeStats.stopMeasure("Lcom/google/ads/interactivemedia/v3/impl/data/CompanionData;->type()Lcom/google/ads/interactivemedia/v3/impl/data/CompanionData$a;");
        return aVarType;
    }

    public static String safedk_ImaSdkSettings_getLanguage_9cb475b660aa95e0040204b2480481f0(ImaSdkSettings p0) {
        Logger.d("InteractiveMediaAds|SafeDK: Call> Lcom/google/ads/interactivemedia/v3/api/ImaSdkSettings;->getLanguage()Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled("com.google.ads.interactivemedia.v3")) {
            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.ads.interactivemedia.v3", "Lcom/google/ads/interactivemedia/v3/api/ImaSdkSettings;->getLanguage()Ljava/lang/String;");
        String language = p0.getLanguage();
        startTimeStats.stopMeasure("Lcom/google/ads/interactivemedia/v3/api/ImaSdkSettings;->getLanguage()Ljava/lang/String;");
        return language;
    }

    public static double safedk_getField_D_adBreakDuration_9c956cc6ea5a616d8dbcfec43a798cd2(com.google.ads.interactivemedia.v3.impl.data.l pObj) {
        Logger.d("InteractiveMediaAds|SafeDK: Field> Lcom/google/ads/interactivemedia/v3/impl/data/l;->adBreakDuration:D");
        if (!DexBridge.isSDKEnabled("com.google.ads.interactivemedia.v3")) {
            return 0.0d;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.ads.interactivemedia.v3", "Lcom/google/ads/interactivemedia/v3/impl/data/l;->adBreakDuration:D");
        double d2 = pObj.adBreakDuration;
        startTimeStats.stopMeasure("Lcom/google/ads/interactivemedia/v3/impl/data/l;->adBreakDuration:D");
        return d2;
    }

    public static double safedk_getField_D_currentTime_1081ce0fb01a070e45dea9b8c2bfd038(com.google.ads.interactivemedia.v3.impl.data.l pObj) {
        Logger.d("InteractiveMediaAds|SafeDK: Field> Lcom/google/ads/interactivemedia/v3/impl/data/l;->currentTime:D");
        if (!DexBridge.isSDKEnabled("com.google.ads.interactivemedia.v3")) {
            return 0.0d;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.ads.interactivemedia.v3", "Lcom/google/ads/interactivemedia/v3/impl/data/l;->currentTime:D");
        double d2 = pObj.currentTime;
        startTimeStats.stopMeasure("Lcom/google/ads/interactivemedia/v3/impl/data/l;->currentTime:D");
        return d2;
    }

    public static double safedk_getField_D_duration_5f94648160c720cc7e24df622e743e2c(com.google.ads.interactivemedia.v3.impl.data.l pObj) {
        Logger.d("InteractiveMediaAds|SafeDK: Field> Lcom/google/ads/interactivemedia/v3/impl/data/l;->duration:D");
        if (!DexBridge.isSDKEnabled("com.google.ads.interactivemedia.v3")) {
            return 0.0d;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.ads.interactivemedia.v3", "Lcom/google/ads/interactivemedia/v3/impl/data/l;->duration:D");
        double d2 = pObj.duration;
        startTimeStats.stopMeasure("Lcom/google/ads/interactivemedia/v3/impl/data/l;->duration:D");
        return d2;
    }

    public static int safedk_getField_I_adPosition_a73bf08432b96bc93979c7fcbe43a7b9(com.google.ads.interactivemedia.v3.impl.data.l pObj) {
        Logger.d("InteractiveMediaAds|SafeDK: Field> Lcom/google/ads/interactivemedia/v3/impl/data/l;->adPosition:I");
        if (!DexBridge.isSDKEnabled("com.google.ads.interactivemedia.v3")) {
            return 0;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.ads.interactivemedia.v3", "Lcom/google/ads/interactivemedia/v3/impl/data/l;->adPosition:I");
        int i = pObj.adPosition;
        startTimeStats.stopMeasure("Lcom/google/ads/interactivemedia/v3/impl/data/l;->adPosition:I");
        return i;
    }

    public static int safedk_getField_I_errorCode_2e4abb9f36fbe75c5b5a9bcccf5bebb8(com.google.ads.interactivemedia.v3.impl.data.l pObj) {
        Logger.d("InteractiveMediaAds|SafeDK: Field> Lcom/google/ads/interactivemedia/v3/impl/data/l;->errorCode:I");
        if (!DexBridge.isSDKEnabled("com.google.ads.interactivemedia.v3")) {
            return 0;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.ads.interactivemedia.v3", "Lcom/google/ads/interactivemedia/v3/impl/data/l;->errorCode:I");
        int i = pObj.errorCode;
        startTimeStats.stopMeasure("Lcom/google/ads/interactivemedia/v3/impl/data/l;->errorCode:I");
        return i;
    }

    public static int safedk_getField_I_totalAds_03c632cdf6d3cbecdf55c0882f91922e(com.google.ads.interactivemedia.v3.impl.data.l pObj) {
        Logger.d("InteractiveMediaAds|SafeDK: Field> Lcom/google/ads/interactivemedia/v3/impl/data/l;->totalAds:I");
        if (!DexBridge.isSDKEnabled("com.google.ads.interactivemedia.v3")) {
            return 0;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.ads.interactivemedia.v3", "Lcom/google/ads/interactivemedia/v3/impl/data/l;->totalAds:I");
        int i = pObj.totalAds;
        startTimeStats.stopMeasure("Lcom/google/ads/interactivemedia/v3/impl/data/l;->totalAds:I");
        return i;
    }

    public static long safedk_getField_J_adTimeUpdateMs_7e64c952acb488dff819f3a7af4c7331(com.google.ads.interactivemedia.v3.impl.data.l pObj) {
        Logger.d("InteractiveMediaAds|SafeDK: Field> Lcom/google/ads/interactivemedia/v3/impl/data/l;->adTimeUpdateMs:J");
        if (!DexBridge.isSDKEnabled("com.google.ads.interactivemedia.v3")) {
            return 0L;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.ads.interactivemedia.v3", "Lcom/google/ads/interactivemedia/v3/impl/data/l;->adTimeUpdateMs:J");
        long j = pObj.adTimeUpdateMs;
        startTimeStats.stopMeasure("Lcom/google/ads/interactivemedia/v3/impl/data/l;->adTimeUpdateMs:J");
        return j;
    }

    public static List safedk_getField_List_adCuePoints_7b81b9342c04f0ad1571e42f08e5941d(com.google.ads.interactivemedia.v3.impl.data.l pObj) {
        Logger.d("InteractiveMediaAds|SafeDK: Field> Lcom/google/ads/interactivemedia/v3/impl/data/l;->adCuePoints:Ljava/util/List;");
        if (!DexBridge.isSDKEnabled("com.google.ads.interactivemedia.v3")) {
            return (List) DexBridge.generateEmptyObject("Ljava/util/List;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.ads.interactivemedia.v3", "Lcom/google/ads/interactivemedia/v3/impl/data/l;->adCuePoints:Ljava/util/List;");
        List<Float> list = pObj.adCuePoints;
        startTimeStats.stopMeasure("Lcom/google/ads/interactivemedia/v3/impl/data/l;->adCuePoints:Ljava/util/List;");
        return list;
    }

    public static List safedk_getField_List_cuepoints_1fed38ad2edacaf8ce6339334d3577f6(com.google.ads.interactivemedia.v3.impl.data.l pObj) {
        Logger.d("InteractiveMediaAds|SafeDK: Field> Lcom/google/ads/interactivemedia/v3/impl/data/l;->cuepoints:Ljava/util/List;");
        if (!DexBridge.isSDKEnabled("com.google.ads.interactivemedia.v3")) {
            return (List) DexBridge.generateEmptyObject("Ljava/util/List;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.ads.interactivemedia.v3", "Lcom/google/ads/interactivemedia/v3/impl/data/l;->cuepoints:Ljava/util/List;");
        List<com.google.ads.interactivemedia.v3.impl.data.j> list = pObj.cuepoints;
        startTimeStats.stopMeasure("Lcom/google/ads/interactivemedia/v3/impl/data/l;->cuepoints:Ljava/util/List;");
        return list;
    }

    public static Map safedk_getField_Map_companions_d17203f3568ab6d2875ee68edefa8456(com.google.ads.interactivemedia.v3.impl.data.l pObj) {
        Logger.d("InteractiveMediaAds|SafeDK: Field> Lcom/google/ads/interactivemedia/v3/impl/data/l;->companions:Ljava/util/Map;");
        if (!DexBridge.isSDKEnabled("com.google.ads.interactivemedia.v3")) {
            return (Map) DexBridge.generateEmptyObject("Ljava/util/Map;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.ads.interactivemedia.v3", "Lcom/google/ads/interactivemedia/v3/impl/data/l;->companions:Ljava/util/Map;");
        Map<String, CompanionData> map = pObj.companions;
        startTimeStats.stopMeasure("Lcom/google/ads/interactivemedia/v3/impl/data/l;->companions:Ljava/util/Map;");
        return map;
    }

    public static SortedSet safedk_getField_SortedSet_internalCuePoints_09db17e65a5da5a237fd407fa213a42d(com.google.ads.interactivemedia.v3.impl.data.l pObj) {
        Logger.d("InteractiveMediaAds|SafeDK: Field> Lcom/google/ads/interactivemedia/v3/impl/data/l;->internalCuePoints:Ljava/util/SortedSet;");
        if (!DexBridge.isSDKEnabled("com.google.ads.interactivemedia.v3")) {
            return (SortedSet) DexBridge.generateEmptyObject("Ljava/util/SortedSet;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.ads.interactivemedia.v3", "Lcom/google/ads/interactivemedia/v3/impl/data/l;->internalCuePoints:Ljava/util/SortedSet;");
        SortedSet<Float> sortedSet = pObj.internalCuePoints;
        startTimeStats.stopMeasure("Lcom/google/ads/interactivemedia/v3/impl/data/l;->internalCuePoints:Ljava/util/SortedSet;");
        return sortedSet;
    }

    public static String safedk_getField_String_adBreakTime_cb8fc7ae5b6b650257ce9990a6f47f11(com.google.ads.interactivemedia.v3.impl.data.l pObj) {
        Logger.d("InteractiveMediaAds|SafeDK: Field> Lcom/google/ads/interactivemedia/v3/impl/data/l;->adBreakTime:Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled("com.google.ads.interactivemedia.v3")) {
            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.ads.interactivemedia.v3", "Lcom/google/ads/interactivemedia/v3/impl/data/l;->adBreakTime:Ljava/lang/String;");
        String str = pObj.adBreakTime;
        startTimeStats.stopMeasure("Lcom/google/ads/interactivemedia/v3/impl/data/l;->adBreakTime:Ljava/lang/String;");
        return str;
    }

    public static String safedk_getField_String_adUiStyle_e149e432bb364bb873a5aad05e86f889(com.google.ads.interactivemedia.v3.impl.data.l pObj) {
        Logger.d("InteractiveMediaAds|SafeDK: Field> Lcom/google/ads/interactivemedia/v3/impl/data/l;->adUiStyle:Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled("com.google.ads.interactivemedia.v3")) {
            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.ads.interactivemedia.v3", "Lcom/google/ads/interactivemedia/v3/impl/data/l;->adUiStyle:Ljava/lang/String;");
        String str = pObj.adUiStyle;
        startTimeStats.stopMeasure("Lcom/google/ads/interactivemedia/v3/impl/data/l;->adUiStyle:Ljava/lang/String;");
        return str;
    }

    public static String safedk_getField_String_clickThroughUrl_d461e99f0af0824523642ed6baced28f(com.google.ads.interactivemedia.v3.impl.data.l pObj) {
        Logger.d("InteractiveMediaAds|SafeDK: Field> Lcom/google/ads/interactivemedia/v3/impl/data/l;->clickThroughUrl:Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled("com.google.ads.interactivemedia.v3")) {
            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.ads.interactivemedia.v3", "Lcom/google/ads/interactivemedia/v3/impl/data/l;->clickThroughUrl:Ljava/lang/String;");
        String str = pObj.clickThroughUrl;
        startTimeStats.stopMeasure("Lcom/google/ads/interactivemedia/v3/impl/data/l;->clickThroughUrl:Ljava/lang/String;");
        return str;
    }

    public static String safedk_getField_String_errorMessage_43169f7905f91f7f3ab9995e9525c412(com.google.ads.interactivemedia.v3.impl.data.l pObj) {
        Logger.d("InteractiveMediaAds|SafeDK: Field> Lcom/google/ads/interactivemedia/v3/impl/data/l;->errorMessage:Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled("com.google.ads.interactivemedia.v3")) {
            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.ads.interactivemedia.v3", "Lcom/google/ads/interactivemedia/v3/impl/data/l;->errorMessage:Ljava/lang/String;");
        String str = pObj.errorMessage;
        startTimeStats.stopMeasure("Lcom/google/ads/interactivemedia/v3/impl/data/l;->errorMessage:Ljava/lang/String;");
        return str;
    }

    public static String safedk_getField_String_eventId_fc70353ee8d0aa5095cad6c23c35ccea(com.google.ads.interactivemedia.v3.impl.data.l pObj) {
        Logger.d("InteractiveMediaAds|SafeDK: Field> Lcom/google/ads/interactivemedia/v3/impl/data/l;->eventId:Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled("com.google.ads.interactivemedia.v3")) {
            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.ads.interactivemedia.v3", "Lcom/google/ads/interactivemedia/v3/impl/data/l;->eventId:Ljava/lang/String;");
        String str = pObj.eventId;
        startTimeStats.stopMeasure("Lcom/google/ads/interactivemedia/v3/impl/data/l;->eventId:Ljava/lang/String;");
        return str;
    }

    public static String safedk_getField_String_innerError_babc04ff82a0173c29a036a4e172bcab(com.google.ads.interactivemedia.v3.impl.data.l pObj) {
        Logger.d("InteractiveMediaAds|SafeDK: Field> Lcom/google/ads/interactivemedia/v3/impl/data/l;->innerError:Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled("com.google.ads.interactivemedia.v3")) {
            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.ads.interactivemedia.v3", "Lcom/google/ads/interactivemedia/v3/impl/data/l;->innerError:Ljava/lang/String;");
        String str = pObj.innerError;
        startTimeStats.stopMeasure("Lcom/google/ads/interactivemedia/v3/impl/data/l;->innerError:Ljava/lang/String;");
        return str;
    }

    public static String safedk_getField_String_ln_fba049a01d7570b9698eed051dc84993(com.google.ads.interactivemedia.v3.impl.data.l pObj) {
        Logger.d("InteractiveMediaAds|SafeDK: Field> Lcom/google/ads/interactivemedia/v3/impl/data/l;->ln:Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled("com.google.ads.interactivemedia.v3")) {
            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.ads.interactivemedia.v3", "Lcom/google/ads/interactivemedia/v3/impl/data/l;->ln:Ljava/lang/String;");
        String str = pObj.ln;
        startTimeStats.stopMeasure("Lcom/google/ads/interactivemedia/v3/impl/data/l;->ln:Ljava/lang/String;");
        return str;
    }

    public static String safedk_getField_String_m_d5380229fa903017bc51963e05477e9c(com.google.ads.interactivemedia.v3.impl.data.l pObj) {
        Logger.d("InteractiveMediaAds|SafeDK: Field> Lcom/google/ads/interactivemedia/v3/impl/data/l;->m:Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled("com.google.ads.interactivemedia.v3")) {
            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.ads.interactivemedia.v3", "Lcom/google/ads/interactivemedia/v3/impl/data/l;->m:Ljava/lang/String;");
        String str = pObj.m;
        startTimeStats.stopMeasure("Lcom/google/ads/interactivemedia/v3/impl/data/l;->m:Ljava/lang/String;");
        return str;
    }

    public static String safedk_getField_String_n_f8f5f3f775a3bb30718fe41fc532825a(com.google.ads.interactivemedia.v3.impl.data.l pObj) {
        Logger.d("InteractiveMediaAds|SafeDK: Field> Lcom/google/ads/interactivemedia/v3/impl/data/l;->n:Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled("com.google.ads.interactivemedia.v3")) {
            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.ads.interactivemedia.v3", "Lcom/google/ads/interactivemedia/v3/impl/data/l;->n:Ljava/lang/String;");
        String str = pObj.n;
        startTimeStats.stopMeasure("Lcom/google/ads/interactivemedia/v3/impl/data/l;->n:Ljava/lang/String;");
        return str;
    }

    public static String safedk_getField_String_queryId_7bbda888c53b451307c28f39ae993095(com.google.ads.interactivemedia.v3.impl.data.l pObj) {
        Logger.d("InteractiveMediaAds|SafeDK: Field> Lcom/google/ads/interactivemedia/v3/impl/data/l;->queryId:Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled("com.google.ads.interactivemedia.v3")) {
            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.ads.interactivemedia.v3", "Lcom/google/ads/interactivemedia/v3/impl/data/l;->queryId:Ljava/lang/String;");
        String str = pObj.queryId;
        startTimeStats.stopMeasure("Lcom/google/ads/interactivemedia/v3/impl/data/l;->queryId:Ljava/lang/String;");
        return str;
    }

    public static String safedk_getField_String_streamId_1fd71804e38df9d4dc53dc7ec0233076(com.google.ads.interactivemedia.v3.impl.data.l pObj) {
        Logger.d("InteractiveMediaAds|SafeDK: Field> Lcom/google/ads/interactivemedia/v3/impl/data/l;->streamId:Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled("com.google.ads.interactivemedia.v3")) {
            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.ads.interactivemedia.v3", "Lcom/google/ads/interactivemedia/v3/impl/data/l;->streamId:Ljava/lang/String;");
        String str = pObj.streamId;
        startTimeStats.stopMeasure("Lcom/google/ads/interactivemedia/v3/impl/data/l;->streamId:Ljava/lang/String;");
        return str;
    }

    public static String safedk_getField_String_translation_a9b512ccfa6ad30fb5b25d467cfd7ceb(com.google.ads.interactivemedia.v3.impl.data.l pObj) {
        Logger.d("InteractiveMediaAds|SafeDK: Field> Lcom/google/ads/interactivemedia/v3/impl/data/l;->translation:Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled("com.google.ads.interactivemedia.v3")) {
            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.ads.interactivemedia.v3", "Lcom/google/ads/interactivemedia/v3/impl/data/l;->translation:Ljava/lang/String;");
        String str = pObj.translation;
        startTimeStats.stopMeasure("Lcom/google/ads/interactivemedia/v3/impl/data/l;->translation:Ljava/lang/String;");
        return str;
    }

    public static String safedk_getField_String_vastEvent_fd2cf267fcb29032df09964d7cf8e2af(com.google.ads.interactivemedia.v3.impl.data.l pObj) {
        Logger.d("InteractiveMediaAds|SafeDK: Field> Lcom/google/ads/interactivemedia/v3/impl/data/l;->vastEvent:Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled("com.google.ads.interactivemedia.v3")) {
            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.ads.interactivemedia.v3", "Lcom/google/ads/interactivemedia/v3/impl/data/l;->vastEvent:Ljava/lang/String;");
        String str = pObj.vastEvent;
        startTimeStats.stopMeasure("Lcom/google/ads/interactivemedia/v3/impl/data/l;->vastEvent:Ljava/lang/String;");
        return str;
    }

    public static boolean safedk_getField_Z_monitorAppLifecycle_c1c347554c6b247d7423fe7af2a48c0f(com.google.ads.interactivemedia.v3.impl.data.l pObj) {
        Logger.d("InteractiveMediaAds|SafeDK: Field> Lcom/google/ads/interactivemedia/v3/impl/data/l;->monitorAppLifecycle:Z");
        if (!DexBridge.isSDKEnabled("com.google.ads.interactivemedia.v3")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.ads.interactivemedia.v3", "Lcom/google/ads/interactivemedia/v3/impl/data/l;->monitorAppLifecycle:Z");
        boolean z = pObj.monitorAppLifecycle;
        startTimeStats.stopMeasure("Lcom/google/ads/interactivemedia/v3/impl/data/l;->monitorAppLifecycle:Z");
        return z;
    }

    public static com.google.ads.interactivemedia.v3.impl.data.b safedk_getField_b_adData_7f7cd1fdaa4e527f3041eaa7c41a61b6(com.google.ads.interactivemedia.v3.impl.data.l pObj) {
        Logger.d("InteractiveMediaAds|SafeDK: Field> Lcom/google/ads/interactivemedia/v3/impl/data/l;->adData:Lcom/google/ads/interactivemedia/v3/impl/data/b;");
        if (!DexBridge.isSDKEnabled("com.google.ads.interactivemedia.v3")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.ads.interactivemedia.v3", "Lcom/google/ads/interactivemedia/v3/impl/data/l;->adData:Lcom/google/ads/interactivemedia/v3/impl/data/b;");
        com.google.ads.interactivemedia.v3.impl.data.b bVar = pObj.adData;
        startTimeStats.stopMeasure("Lcom/google/ads/interactivemedia/v3/impl/data/l;->adData:Lcom/google/ads/interactivemedia/v3/impl/data/b;");
        return bVar;
    }

    public static com.google.ads.interactivemedia.v3.impl.data.l.a safedk_getField_l$a_logData_dee4128d51c4d2609e5b4b488c75486b(com.google.ads.interactivemedia.v3.impl.data.l pObj) {
        Logger.d("InteractiveMediaAds|SafeDK: Field> Lcom/google/ads/interactivemedia/v3/impl/data/l;->logData:Lcom/google/ads/interactivemedia/v3/impl/data/l$a;");
        if (!DexBridge.isSDKEnabled("com.google.ads.interactivemedia.v3")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.ads.interactivemedia.v3", "Lcom/google/ads/interactivemedia/v3/impl/data/l;->logData:Lcom/google/ads/interactivemedia/v3/impl/data/l$a;");
        com.google.ads.interactivemedia.v3.impl.data.l.a aVar = pObj.logData;
        startTimeStats.stopMeasure("Lcom/google/ads/interactivemedia/v3/impl/data/l;->logData:Lcom/google/ads/interactivemedia/v3/impl/data/l$a;");
        return aVar;
    }

    public static AdError.AdErrorCode safedk_getSField_AdError$AdErrorCode_INTERNAL_ERROR_d82e20f4fcc8589fa8244de79f2b5b99() {
        Logger.d("InteractiveMediaAds|SafeDK: SField> Lcom/google/ads/interactivemedia/v3/api/AdError$AdErrorCode;->INTERNAL_ERROR:Lcom/google/ads/interactivemedia/v3/api/AdError$AdErrorCode;");
        if (!DexBridge.isSDKEnabled("com.google.ads.interactivemedia.v3")) {
            return (AdError.AdErrorCode) DexBridge.generateEmptyObject("Lcom/google/ads/interactivemedia/v3/api/AdError$AdErrorCode;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.ads.interactivemedia.v3", "Lcom/google/ads/interactivemedia/v3/api/AdError$AdErrorCode;->INTERNAL_ERROR:Lcom/google/ads/interactivemedia/v3/api/AdError$AdErrorCode;");
        AdError.AdErrorCode adErrorCode = AdError.AdErrorCode.INTERNAL_ERROR;
        startTimeStats.stopMeasure("Lcom/google/ads/interactivemedia/v3/api/AdError$AdErrorCode;->INTERNAL_ERROR:Lcom/google/ads/interactivemedia/v3/api/AdError$AdErrorCode;");
        return adErrorCode;
    }

    public static AdError.AdErrorType safedk_getSField_AdError$AdErrorType_LOAD_6be2bb98983b883d93badef2c5d9cb88() {
        Logger.d("InteractiveMediaAds|SafeDK: SField> Lcom/google/ads/interactivemedia/v3/api/AdError$AdErrorType;->LOAD:Lcom/google/ads/interactivemedia/v3/api/AdError$AdErrorType;");
        if (!DexBridge.isSDKEnabled("com.google.ads.interactivemedia.v3")) {
            return (AdError.AdErrorType) DexBridge.generateEmptyObject("Lcom/google/ads/interactivemedia/v3/api/AdError$AdErrorType;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.ads.interactivemedia.v3", "Lcom/google/ads/interactivemedia/v3/api/AdError$AdErrorType;->LOAD:Lcom/google/ads/interactivemedia/v3/api/AdError$AdErrorType;");
        AdError.AdErrorType adErrorType = AdError.AdErrorType.LOAD;
        startTimeStats.stopMeasure("Lcom/google/ads/interactivemedia/v3/api/AdError$AdErrorType;->LOAD:Lcom/google/ads/interactivemedia/v3/api/AdError$AdErrorType;");
        return adErrorType;
    }

    public static AdError.AdErrorType safedk_getSField_AdError$AdErrorType_PLAY_b137114a9902329fb2824761d65d8c64() {
        Logger.d("InteractiveMediaAds|SafeDK: SField> Lcom/google/ads/interactivemedia/v3/api/AdError$AdErrorType;->PLAY:Lcom/google/ads/interactivemedia/v3/api/AdError$AdErrorType;");
        if (!DexBridge.isSDKEnabled("com.google.ads.interactivemedia.v3")) {
            return (AdError.AdErrorType) DexBridge.generateEmptyObject("Lcom/google/ads/interactivemedia/v3/api/AdError$AdErrorType;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.ads.interactivemedia.v3", "Lcom/google/ads/interactivemedia/v3/api/AdError$AdErrorType;->PLAY:Lcom/google/ads/interactivemedia/v3/api/AdError$AdErrorType;");
        AdError.AdErrorType adErrorType = AdError.AdErrorType.PLAY;
        startTimeStats.stopMeasure("Lcom/google/ads/interactivemedia/v3/api/AdError$AdErrorType;->PLAY:Lcom/google/ads/interactivemedia/v3/api/AdError$AdErrorType;");
        return adErrorType;
    }

    public static AdEvent.AdEventType safedk_getSField_AdEvent$AdEventType_AD_BREAK_ENDED_010a04944c3aefd5c4c8f6db5513762b() {
        Logger.d("InteractiveMediaAds|SafeDK: SField> Lcom/google/ads/interactivemedia/v3/api/AdEvent$AdEventType;->AD_BREAK_ENDED:Lcom/google/ads/interactivemedia/v3/api/AdEvent$AdEventType;");
        if (!DexBridge.isSDKEnabled("com.google.ads.interactivemedia.v3")) {
            return (AdEvent.AdEventType) DexBridge.generateEmptyObject("Lcom/google/ads/interactivemedia/v3/api/AdEvent$AdEventType;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.ads.interactivemedia.v3", "Lcom/google/ads/interactivemedia/v3/api/AdEvent$AdEventType;->AD_BREAK_ENDED:Lcom/google/ads/interactivemedia/v3/api/AdEvent$AdEventType;");
        AdEvent.AdEventType adEventType = AdEvent.AdEventType.AD_BREAK_ENDED;
        startTimeStats.stopMeasure("Lcom/google/ads/interactivemedia/v3/api/AdEvent$AdEventType;->AD_BREAK_ENDED:Lcom/google/ads/interactivemedia/v3/api/AdEvent$AdEventType;");
        return adEventType;
    }

    public static AdEvent.AdEventType safedk_getSField_AdEvent$AdEventType_AD_BREAK_READY_9da2c076ff3b4979eb157092be3647b6() {
        Logger.d("InteractiveMediaAds|SafeDK: SField> Lcom/google/ads/interactivemedia/v3/api/AdEvent$AdEventType;->AD_BREAK_READY:Lcom/google/ads/interactivemedia/v3/api/AdEvent$AdEventType;");
        if (!DexBridge.isSDKEnabled("com.google.ads.interactivemedia.v3")) {
            return (AdEvent.AdEventType) DexBridge.generateEmptyObject("Lcom/google/ads/interactivemedia/v3/api/AdEvent$AdEventType;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.ads.interactivemedia.v3", "Lcom/google/ads/interactivemedia/v3/api/AdEvent$AdEventType;->AD_BREAK_READY:Lcom/google/ads/interactivemedia/v3/api/AdEvent$AdEventType;");
        AdEvent.AdEventType adEventType = AdEvent.AdEventType.AD_BREAK_READY;
        startTimeStats.stopMeasure("Lcom/google/ads/interactivemedia/v3/api/AdEvent$AdEventType;->AD_BREAK_READY:Lcom/google/ads/interactivemedia/v3/api/AdEvent$AdEventType;");
        return adEventType;
    }

    public static AdEvent.AdEventType safedk_getSField_AdEvent$AdEventType_AD_BREAK_STARTED_8cacf2fc8bfa250c9f77b8d467be96d0() {
        Logger.d("InteractiveMediaAds|SafeDK: SField> Lcom/google/ads/interactivemedia/v3/api/AdEvent$AdEventType;->AD_BREAK_STARTED:Lcom/google/ads/interactivemedia/v3/api/AdEvent$AdEventType;");
        if (!DexBridge.isSDKEnabled("com.google.ads.interactivemedia.v3")) {
            return (AdEvent.AdEventType) DexBridge.generateEmptyObject("Lcom/google/ads/interactivemedia/v3/api/AdEvent$AdEventType;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.ads.interactivemedia.v3", "Lcom/google/ads/interactivemedia/v3/api/AdEvent$AdEventType;->AD_BREAK_STARTED:Lcom/google/ads/interactivemedia/v3/api/AdEvent$AdEventType;");
        AdEvent.AdEventType adEventType = AdEvent.AdEventType.AD_BREAK_STARTED;
        startTimeStats.stopMeasure("Lcom/google/ads/interactivemedia/v3/api/AdEvent$AdEventType;->AD_BREAK_STARTED:Lcom/google/ads/interactivemedia/v3/api/AdEvent$AdEventType;");
        return adEventType;
    }

    public static AdEvent.AdEventType safedk_getSField_AdEvent$AdEventType_AD_PROGRESS_7702273a8dbc335d0a97c80094d831fc() {
        Logger.d("InteractiveMediaAds|SafeDK: SField> Lcom/google/ads/interactivemedia/v3/api/AdEvent$AdEventType;->AD_PROGRESS:Lcom/google/ads/interactivemedia/v3/api/AdEvent$AdEventType;");
        if (!DexBridge.isSDKEnabled("com.google.ads.interactivemedia.v3")) {
            return (AdEvent.AdEventType) DexBridge.generateEmptyObject("Lcom/google/ads/interactivemedia/v3/api/AdEvent$AdEventType;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.ads.interactivemedia.v3", "Lcom/google/ads/interactivemedia/v3/api/AdEvent$AdEventType;->AD_PROGRESS:Lcom/google/ads/interactivemedia/v3/api/AdEvent$AdEventType;");
        AdEvent.AdEventType adEventType = AdEvent.AdEventType.AD_PROGRESS;
        startTimeStats.stopMeasure("Lcom/google/ads/interactivemedia/v3/api/AdEvent$AdEventType;->AD_PROGRESS:Lcom/google/ads/interactivemedia/v3/api/AdEvent$AdEventType;");
        return adEventType;
    }

    public static AdEvent.AdEventType safedk_getSField_AdEvent$AdEventType_ALL_ADS_COMPLETED_2a0c4473958d394b94e956f6f5e5bb01() {
        Logger.d("InteractiveMediaAds|SafeDK: SField> Lcom/google/ads/interactivemedia/v3/api/AdEvent$AdEventType;->ALL_ADS_COMPLETED:Lcom/google/ads/interactivemedia/v3/api/AdEvent$AdEventType;");
        if (!DexBridge.isSDKEnabled("com.google.ads.interactivemedia.v3")) {
            return (AdEvent.AdEventType) DexBridge.generateEmptyObject("Lcom/google/ads/interactivemedia/v3/api/AdEvent$AdEventType;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.ads.interactivemedia.v3", "Lcom/google/ads/interactivemedia/v3/api/AdEvent$AdEventType;->ALL_ADS_COMPLETED:Lcom/google/ads/interactivemedia/v3/api/AdEvent$AdEventType;");
        AdEvent.AdEventType adEventType = AdEvent.AdEventType.ALL_ADS_COMPLETED;
        startTimeStats.stopMeasure("Lcom/google/ads/interactivemedia/v3/api/AdEvent$AdEventType;->ALL_ADS_COMPLETED:Lcom/google/ads/interactivemedia/v3/api/AdEvent$AdEventType;");
        return adEventType;
    }

    public static AdEvent.AdEventType safedk_getSField_AdEvent$AdEventType_CLICKED_16ae0a0f006c9714a7c35825ea6eebab() {
        Logger.d("InteractiveMediaAds|SafeDK: SField> Lcom/google/ads/interactivemedia/v3/api/AdEvent$AdEventType;->CLICKED:Lcom/google/ads/interactivemedia/v3/api/AdEvent$AdEventType;");
        if (!DexBridge.isSDKEnabled("com.google.ads.interactivemedia.v3")) {
            return (AdEvent.AdEventType) DexBridge.generateEmptyObject("Lcom/google/ads/interactivemedia/v3/api/AdEvent$AdEventType;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.ads.interactivemedia.v3", "Lcom/google/ads/interactivemedia/v3/api/AdEvent$AdEventType;->CLICKED:Lcom/google/ads/interactivemedia/v3/api/AdEvent$AdEventType;");
        AdEvent.AdEventType adEventType = AdEvent.AdEventType.CLICKED;
        startTimeStats.stopMeasure("Lcom/google/ads/interactivemedia/v3/api/AdEvent$AdEventType;->CLICKED:Lcom/google/ads/interactivemedia/v3/api/AdEvent$AdEventType;");
        return adEventType;
    }

    public static AdEvent.AdEventType safedk_getSField_AdEvent$AdEventType_COMPLETED_44ef3bc31912079805f53f65b999fb1f() {
        Logger.d("InteractiveMediaAds|SafeDK: SField> Lcom/google/ads/interactivemedia/v3/api/AdEvent$AdEventType;->COMPLETED:Lcom/google/ads/interactivemedia/v3/api/AdEvent$AdEventType;");
        if (!DexBridge.isSDKEnabled("com.google.ads.interactivemedia.v3")) {
            return (AdEvent.AdEventType) DexBridge.generateEmptyObject("Lcom/google/ads/interactivemedia/v3/api/AdEvent$AdEventType;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.ads.interactivemedia.v3", "Lcom/google/ads/interactivemedia/v3/api/AdEvent$AdEventType;->COMPLETED:Lcom/google/ads/interactivemedia/v3/api/AdEvent$AdEventType;");
        AdEvent.AdEventType adEventType = AdEvent.AdEventType.COMPLETED;
        startTimeStats.stopMeasure("Lcom/google/ads/interactivemedia/v3/api/AdEvent$AdEventType;->COMPLETED:Lcom/google/ads/interactivemedia/v3/api/AdEvent$AdEventType;");
        return adEventType;
    }

    public static AdEvent.AdEventType safedk_getSField_AdEvent$AdEventType_CONTENT_PAUSE_REQUESTED_de54139f1fa53539c394e1be6be0155e() {
        Logger.d("InteractiveMediaAds|SafeDK: SField> Lcom/google/ads/interactivemedia/v3/api/AdEvent$AdEventType;->CONTENT_PAUSE_REQUESTED:Lcom/google/ads/interactivemedia/v3/api/AdEvent$AdEventType;");
        if (!DexBridge.isSDKEnabled("com.google.ads.interactivemedia.v3")) {
            return (AdEvent.AdEventType) DexBridge.generateEmptyObject("Lcom/google/ads/interactivemedia/v3/api/AdEvent$AdEventType;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.ads.interactivemedia.v3", "Lcom/google/ads/interactivemedia/v3/api/AdEvent$AdEventType;->CONTENT_PAUSE_REQUESTED:Lcom/google/ads/interactivemedia/v3/api/AdEvent$AdEventType;");
        AdEvent.AdEventType adEventType = AdEvent.AdEventType.CONTENT_PAUSE_REQUESTED;
        startTimeStats.stopMeasure("Lcom/google/ads/interactivemedia/v3/api/AdEvent$AdEventType;->CONTENT_PAUSE_REQUESTED:Lcom/google/ads/interactivemedia/v3/api/AdEvent$AdEventType;");
        return adEventType;
    }

    public static AdEvent.AdEventType safedk_getSField_AdEvent$AdEventType_CONTENT_RESUME_REQUESTED_95ec4ea3b666e94a75c0fd27528c9f5c() {
        Logger.d("InteractiveMediaAds|SafeDK: SField> Lcom/google/ads/interactivemedia/v3/api/AdEvent$AdEventType;->CONTENT_RESUME_REQUESTED:Lcom/google/ads/interactivemedia/v3/api/AdEvent$AdEventType;");
        if (!DexBridge.isSDKEnabled("com.google.ads.interactivemedia.v3")) {
            return (AdEvent.AdEventType) DexBridge.generateEmptyObject("Lcom/google/ads/interactivemedia/v3/api/AdEvent$AdEventType;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.ads.interactivemedia.v3", "Lcom/google/ads/interactivemedia/v3/api/AdEvent$AdEventType;->CONTENT_RESUME_REQUESTED:Lcom/google/ads/interactivemedia/v3/api/AdEvent$AdEventType;");
        AdEvent.AdEventType adEventType = AdEvent.AdEventType.CONTENT_RESUME_REQUESTED;
        startTimeStats.stopMeasure("Lcom/google/ads/interactivemedia/v3/api/AdEvent$AdEventType;->CONTENT_RESUME_REQUESTED:Lcom/google/ads/interactivemedia/v3/api/AdEvent$AdEventType;");
        return adEventType;
    }

    public static AdEvent.AdEventType safedk_getSField_AdEvent$AdEventType_CUEPOINTS_CHANGED_21eec3a83d1ef05e53434d44ba0c071d() {
        Logger.d("InteractiveMediaAds|SafeDK: SField> Lcom/google/ads/interactivemedia/v3/api/AdEvent$AdEventType;->CUEPOINTS_CHANGED:Lcom/google/ads/interactivemedia/v3/api/AdEvent$AdEventType;");
        if (!DexBridge.isSDKEnabled("com.google.ads.interactivemedia.v3")) {
            return (AdEvent.AdEventType) DexBridge.generateEmptyObject("Lcom/google/ads/interactivemedia/v3/api/AdEvent$AdEventType;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.ads.interactivemedia.v3", "Lcom/google/ads/interactivemedia/v3/api/AdEvent$AdEventType;->CUEPOINTS_CHANGED:Lcom/google/ads/interactivemedia/v3/api/AdEvent$AdEventType;");
        AdEvent.AdEventType adEventType = AdEvent.AdEventType.CUEPOINTS_CHANGED;
        startTimeStats.stopMeasure("Lcom/google/ads/interactivemedia/v3/api/AdEvent$AdEventType;->CUEPOINTS_CHANGED:Lcom/google/ads/interactivemedia/v3/api/AdEvent$AdEventType;");
        return adEventType;
    }

    public static AdEvent.AdEventType safedk_getSField_AdEvent$AdEventType_FIRST_QUARTILE_774d89f3b9a66522808d9394507db91f() {
        Logger.d("InteractiveMediaAds|SafeDK: SField> Lcom/google/ads/interactivemedia/v3/api/AdEvent$AdEventType;->FIRST_QUARTILE:Lcom/google/ads/interactivemedia/v3/api/AdEvent$AdEventType;");
        if (!DexBridge.isSDKEnabled("com.google.ads.interactivemedia.v3")) {
            return (AdEvent.AdEventType) DexBridge.generateEmptyObject("Lcom/google/ads/interactivemedia/v3/api/AdEvent$AdEventType;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.ads.interactivemedia.v3", "Lcom/google/ads/interactivemedia/v3/api/AdEvent$AdEventType;->FIRST_QUARTILE:Lcom/google/ads/interactivemedia/v3/api/AdEvent$AdEventType;");
        AdEvent.AdEventType adEventType = AdEvent.AdEventType.FIRST_QUARTILE;
        startTimeStats.stopMeasure("Lcom/google/ads/interactivemedia/v3/api/AdEvent$AdEventType;->FIRST_QUARTILE:Lcom/google/ads/interactivemedia/v3/api/AdEvent$AdEventType;");
        return adEventType;
    }

    public static AdEvent.AdEventType safedk_getSField_AdEvent$AdEventType_ICON_TAPPED_4c1e2fdec42adad135352f835dfa05f4() {
        Logger.d("InteractiveMediaAds|SafeDK: SField> Lcom/google/ads/interactivemedia/v3/api/AdEvent$AdEventType;->ICON_TAPPED:Lcom/google/ads/interactivemedia/v3/api/AdEvent$AdEventType;");
        if (!DexBridge.isSDKEnabled("com.google.ads.interactivemedia.v3")) {
            return (AdEvent.AdEventType) DexBridge.generateEmptyObject("Lcom/google/ads/interactivemedia/v3/api/AdEvent$AdEventType;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.ads.interactivemedia.v3", "Lcom/google/ads/interactivemedia/v3/api/AdEvent$AdEventType;->ICON_TAPPED:Lcom/google/ads/interactivemedia/v3/api/AdEvent$AdEventType;");
        AdEvent.AdEventType adEventType = AdEvent.AdEventType.ICON_TAPPED;
        startTimeStats.stopMeasure("Lcom/google/ads/interactivemedia/v3/api/AdEvent$AdEventType;->ICON_TAPPED:Lcom/google/ads/interactivemedia/v3/api/AdEvent$AdEventType;");
        return adEventType;
    }

    public static AdEvent.AdEventType safedk_getSField_AdEvent$AdEventType_LOADED_bd072c119b5040bb1b1d84d6901b6016() {
        Logger.d("InteractiveMediaAds|SafeDK: SField> Lcom/google/ads/interactivemedia/v3/api/AdEvent$AdEventType;->LOADED:Lcom/google/ads/interactivemedia/v3/api/AdEvent$AdEventType;");
        if (!DexBridge.isSDKEnabled("com.google.ads.interactivemedia.v3")) {
            return (AdEvent.AdEventType) DexBridge.generateEmptyObject("Lcom/google/ads/interactivemedia/v3/api/AdEvent$AdEventType;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.ads.interactivemedia.v3", "Lcom/google/ads/interactivemedia/v3/api/AdEvent$AdEventType;->LOADED:Lcom/google/ads/interactivemedia/v3/api/AdEvent$AdEventType;");
        AdEvent.AdEventType adEventType = AdEvent.AdEventType.LOADED;
        startTimeStats.stopMeasure("Lcom/google/ads/interactivemedia/v3/api/AdEvent$AdEventType;->LOADED:Lcom/google/ads/interactivemedia/v3/api/AdEvent$AdEventType;");
        return adEventType;
    }

    public static AdEvent.AdEventType safedk_getSField_AdEvent$AdEventType_LOG_d7d1c870a01569a6966298ac5f5136b8() {
        Logger.d("InteractiveMediaAds|SafeDK: SField> Lcom/google/ads/interactivemedia/v3/api/AdEvent$AdEventType;->LOG:Lcom/google/ads/interactivemedia/v3/api/AdEvent$AdEventType;");
        if (!DexBridge.isSDKEnabled("com.google.ads.interactivemedia.v3")) {
            return (AdEvent.AdEventType) DexBridge.generateEmptyObject("Lcom/google/ads/interactivemedia/v3/api/AdEvent$AdEventType;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.ads.interactivemedia.v3", "Lcom/google/ads/interactivemedia/v3/api/AdEvent$AdEventType;->LOG:Lcom/google/ads/interactivemedia/v3/api/AdEvent$AdEventType;");
        AdEvent.AdEventType adEventType = AdEvent.AdEventType.LOG;
        startTimeStats.stopMeasure("Lcom/google/ads/interactivemedia/v3/api/AdEvent$AdEventType;->LOG:Lcom/google/ads/interactivemedia/v3/api/AdEvent$AdEventType;");
        return adEventType;
    }

    public static AdEvent.AdEventType safedk_getSField_AdEvent$AdEventType_MIDPOINT_2568ecb7d041c6b3c1fa044e0ca73a47() {
        Logger.d("InteractiveMediaAds|SafeDK: SField> Lcom/google/ads/interactivemedia/v3/api/AdEvent$AdEventType;->MIDPOINT:Lcom/google/ads/interactivemedia/v3/api/AdEvent$AdEventType;");
        if (!DexBridge.isSDKEnabled("com.google.ads.interactivemedia.v3")) {
            return (AdEvent.AdEventType) DexBridge.generateEmptyObject("Lcom/google/ads/interactivemedia/v3/api/AdEvent$AdEventType;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.ads.interactivemedia.v3", "Lcom/google/ads/interactivemedia/v3/api/AdEvent$AdEventType;->MIDPOINT:Lcom/google/ads/interactivemedia/v3/api/AdEvent$AdEventType;");
        AdEvent.AdEventType adEventType = AdEvent.AdEventType.MIDPOINT;
        startTimeStats.stopMeasure("Lcom/google/ads/interactivemedia/v3/api/AdEvent$AdEventType;->MIDPOINT:Lcom/google/ads/interactivemedia/v3/api/AdEvent$AdEventType;");
        return adEventType;
    }

    public static AdEvent.AdEventType safedk_getSField_AdEvent$AdEventType_PAUSED_beebdaf5158fbfb4640ae5784e81cc8d() {
        Logger.d("InteractiveMediaAds|SafeDK: SField> Lcom/google/ads/interactivemedia/v3/api/AdEvent$AdEventType;->PAUSED:Lcom/google/ads/interactivemedia/v3/api/AdEvent$AdEventType;");
        if (!DexBridge.isSDKEnabled("com.google.ads.interactivemedia.v3")) {
            return (AdEvent.AdEventType) DexBridge.generateEmptyObject("Lcom/google/ads/interactivemedia/v3/api/AdEvent$AdEventType;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.ads.interactivemedia.v3", "Lcom/google/ads/interactivemedia/v3/api/AdEvent$AdEventType;->PAUSED:Lcom/google/ads/interactivemedia/v3/api/AdEvent$AdEventType;");
        AdEvent.AdEventType adEventType = AdEvent.AdEventType.PAUSED;
        startTimeStats.stopMeasure("Lcom/google/ads/interactivemedia/v3/api/AdEvent$AdEventType;->PAUSED:Lcom/google/ads/interactivemedia/v3/api/AdEvent$AdEventType;");
        return adEventType;
    }

    public static AdEvent.AdEventType safedk_getSField_AdEvent$AdEventType_RESUMED_14ffc046e2a69392773102070596bea8() {
        Logger.d("InteractiveMediaAds|SafeDK: SField> Lcom/google/ads/interactivemedia/v3/api/AdEvent$AdEventType;->RESUMED:Lcom/google/ads/interactivemedia/v3/api/AdEvent$AdEventType;");
        if (!DexBridge.isSDKEnabled("com.google.ads.interactivemedia.v3")) {
            return (AdEvent.AdEventType) DexBridge.generateEmptyObject("Lcom/google/ads/interactivemedia/v3/api/AdEvent$AdEventType;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.ads.interactivemedia.v3", "Lcom/google/ads/interactivemedia/v3/api/AdEvent$AdEventType;->RESUMED:Lcom/google/ads/interactivemedia/v3/api/AdEvent$AdEventType;");
        AdEvent.AdEventType adEventType = AdEvent.AdEventType.RESUMED;
        startTimeStats.stopMeasure("Lcom/google/ads/interactivemedia/v3/api/AdEvent$AdEventType;->RESUMED:Lcom/google/ads/interactivemedia/v3/api/AdEvent$AdEventType;");
        return adEventType;
    }

    public static AdEvent.AdEventType safedk_getSField_AdEvent$AdEventType_SKIPPED_e1b75de1befacb3e16c4aa310a354d97() {
        Logger.d("InteractiveMediaAds|SafeDK: SField> Lcom/google/ads/interactivemedia/v3/api/AdEvent$AdEventType;->SKIPPED:Lcom/google/ads/interactivemedia/v3/api/AdEvent$AdEventType;");
        if (!DexBridge.isSDKEnabled("com.google.ads.interactivemedia.v3")) {
            return (AdEvent.AdEventType) DexBridge.generateEmptyObject("Lcom/google/ads/interactivemedia/v3/api/AdEvent$AdEventType;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.ads.interactivemedia.v3", "Lcom/google/ads/interactivemedia/v3/api/AdEvent$AdEventType;->SKIPPED:Lcom/google/ads/interactivemedia/v3/api/AdEvent$AdEventType;");
        AdEvent.AdEventType adEventType = AdEvent.AdEventType.SKIPPED;
        startTimeStats.stopMeasure("Lcom/google/ads/interactivemedia/v3/api/AdEvent$AdEventType;->SKIPPED:Lcom/google/ads/interactivemedia/v3/api/AdEvent$AdEventType;");
        return adEventType;
    }

    public static AdEvent.AdEventType safedk_getSField_AdEvent$AdEventType_STARTED_26025926dd009c542d5fcbb1658749de() {
        Logger.d("InteractiveMediaAds|SafeDK: SField> Lcom/google/ads/interactivemedia/v3/api/AdEvent$AdEventType;->STARTED:Lcom/google/ads/interactivemedia/v3/api/AdEvent$AdEventType;");
        if (!DexBridge.isSDKEnabled("com.google.ads.interactivemedia.v3")) {
            return (AdEvent.AdEventType) DexBridge.generateEmptyObject("Lcom/google/ads/interactivemedia/v3/api/AdEvent$AdEventType;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.ads.interactivemedia.v3", "Lcom/google/ads/interactivemedia/v3/api/AdEvent$AdEventType;->STARTED:Lcom/google/ads/interactivemedia/v3/api/AdEvent$AdEventType;");
        AdEvent.AdEventType adEventType = AdEvent.AdEventType.STARTED;
        startTimeStats.stopMeasure("Lcom/google/ads/interactivemedia/v3/api/AdEvent$AdEventType;->STARTED:Lcom/google/ads/interactivemedia/v3/api/AdEvent$AdEventType;");
        return adEventType;
    }

    public static AdEvent.AdEventType safedk_getSField_AdEvent$AdEventType_TAPPED_226fa54d3dd45db16101cfee6d447fe7() {
        Logger.d("InteractiveMediaAds|SafeDK: SField> Lcom/google/ads/interactivemedia/v3/api/AdEvent$AdEventType;->TAPPED:Lcom/google/ads/interactivemedia/v3/api/AdEvent$AdEventType;");
        if (!DexBridge.isSDKEnabled("com.google.ads.interactivemedia.v3")) {
            return (AdEvent.AdEventType) DexBridge.generateEmptyObject("Lcom/google/ads/interactivemedia/v3/api/AdEvent$AdEventType;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.ads.interactivemedia.v3", "Lcom/google/ads/interactivemedia/v3/api/AdEvent$AdEventType;->TAPPED:Lcom/google/ads/interactivemedia/v3/api/AdEvent$AdEventType;");
        AdEvent.AdEventType adEventType = AdEvent.AdEventType.TAPPED;
        startTimeStats.stopMeasure("Lcom/google/ads/interactivemedia/v3/api/AdEvent$AdEventType;->TAPPED:Lcom/google/ads/interactivemedia/v3/api/AdEvent$AdEventType;");
        return adEventType;
    }

    public static AdEvent.AdEventType safedk_getSField_AdEvent$AdEventType_THIRD_QUARTILE_8888d5504ecfa281a65869818f927879() {
        Logger.d("InteractiveMediaAds|SafeDK: SField> Lcom/google/ads/interactivemedia/v3/api/AdEvent$AdEventType;->THIRD_QUARTILE:Lcom/google/ads/interactivemedia/v3/api/AdEvent$AdEventType;");
        if (!DexBridge.isSDKEnabled("com.google.ads.interactivemedia.v3")) {
            return (AdEvent.AdEventType) DexBridge.generateEmptyObject("Lcom/google/ads/interactivemedia/v3/api/AdEvent$AdEventType;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.ads.interactivemedia.v3", "Lcom/google/ads/interactivemedia/v3/api/AdEvent$AdEventType;->THIRD_QUARTILE:Lcom/google/ads/interactivemedia/v3/api/AdEvent$AdEventType;");
        AdEvent.AdEventType adEventType = AdEvent.AdEventType.THIRD_QUARTILE;
        startTimeStats.stopMeasure("Lcom/google/ads/interactivemedia/v3/api/AdEvent$AdEventType;->THIRD_QUARTILE:Lcom/google/ads/interactivemedia/v3/api/AdEvent$AdEventType;");
        return adEventType;
    }

    public static double safedk_j_end_6987667ebdc130c04f627942273b5c0d(com.google.ads.interactivemedia.v3.impl.data.j p0) {
        Logger.d("InteractiveMediaAds|SafeDK: Call> Lcom/google/ads/interactivemedia/v3/impl/data/j;->end()D");
        if (!DexBridge.isSDKEnabled("com.google.ads.interactivemedia.v3")) {
            return 0.0d;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.ads.interactivemedia.v3", "Lcom/google/ads/interactivemedia/v3/impl/data/j;->end()D");
        double dEnd = p0.end();
        startTimeStats.stopMeasure("Lcom/google/ads/interactivemedia/v3/impl/data/j;->end()D");
        return dEnd;
    }

    public static boolean safedk_j_played_e00d6b4f4ac9ad469a5881976a796af7(com.google.ads.interactivemedia.v3.impl.data.j p0) {
        Logger.d("InteractiveMediaAds|SafeDK: Call> Lcom/google/ads/interactivemedia/v3/impl/data/j;->played()Z");
        if (!DexBridge.isSDKEnabled("com.google.ads.interactivemedia.v3")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.ads.interactivemedia.v3", "Lcom/google/ads/interactivemedia/v3/impl/data/j;->played()Z");
        boolean zPlayed = p0.played();
        startTimeStats.stopMeasure("Lcom/google/ads/interactivemedia/v3/impl/data/j;->played()Z");
        return zPlayed;
    }

    public static double safedk_j_start_43df329c14b6026e07094de6f3349112(com.google.ads.interactivemedia.v3.impl.data.j p0) {
        Logger.d("InteractiveMediaAds|SafeDK: Call> Lcom/google/ads/interactivemedia/v3/impl/data/j;->start()D");
        if (!DexBridge.isSDKEnabled("com.google.ads.interactivemedia.v3")) {
            return 0.0d;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.ads.interactivemedia.v3", "Lcom/google/ads/interactivemedia/v3/impl/data/j;->start()D");
        double dStart = p0.start();
        startTimeStats.stopMeasure("Lcom/google/ads/interactivemedia/v3/impl/data/j;->start()D");
        return dStart;
    }

    public static Map safedk_l$a_constructMap_766cc14a34f3e4cd840dde11490b10f5(com.google.ads.interactivemedia.v3.impl.data.l.a p0) {
        Logger.d("InteractiveMediaAds|SafeDK: Call> Lcom/google/ads/interactivemedia/v3/impl/data/l$a;->constructMap()Ljava/util/Map;");
        if (!DexBridge.isSDKEnabled("com.google.ads.interactivemedia.v3")) {
            return (Map) DexBridge.generateEmptyObject("Ljava/util/Map;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.ads.interactivemedia.v3", "Lcom/google/ads/interactivemedia/v3/impl/data/l$a;->constructMap()Ljava/util/Map;");
        Map<String, String> mapConstructMap = p0.constructMap();
        startTimeStats.stopMeasure("Lcom/google/ads/interactivemedia/v3/impl/data/l$a;->constructMap()Ljava/util/Map;");
        return mapConstructMap;
    }

    protected Uri a(Uri uri, ImaSdkSettings imaSdkSettings) {
        Uri.Builder builderAppendQueryParameter = uri.buildUpon().appendQueryParameter(com.safedk.android.utils.d.g, "a.3.8.2").appendQueryParameter("hl", safedk_ImaSdkSettings_getLanguage_9cb475b660aa95e0040204b2480481f0(imaSdkSettings)).appendQueryParameter("wvr", "2").appendQueryParameter("app", this.h.getApplicationContext().getPackageName());
        if (this.n != null) {
            builderAppendQueryParameter.appendQueryParameter(TestingConfiguration.PARAMETER_KEY, new eh().a(new iu()).a(new it()).a().a(this.n));
        }
        return builderAppendQueryParameter.build();
    }

    /* JADX INFO: compiled from: IMASDK */
    /* JADX INFO: loaded from: classes4.dex */
    public static class c {
        public final AdEvent.AdEventType a;
        public final com.google.ads.interactivemedia.v3.impl.data.b b;
        public Map<String, String> c;
        public List<CuePoint> d;
        AdProgressInfo e;
        public String f;

        public c(AdEvent.AdEventType adEventType, com.google.ads.interactivemedia.v3.impl.data.b bVar) {
            this.a = adEventType;
            this.b = bVar;
        }

        public boolean equals(Object obj) {
            return kg.a(this, obj, new String[0]);
        }

        public int hashCode() {
            return ki.a(this, new String[0]);
        }
    }

    public hk(Context context, Uri uri, ImaSdkSettings imaSdkSettings, TestingConfiguration testingConfiguration) {
        this.h = context;
        this.n = testingConfiguration;
        this.i = new hl(context, this);
        this.o = a(uri, imaSdkSettings).toString();
    }

    public void a() {
        this.m = SystemClock.elapsedRealtime();
        this.i.a(this.o);
    }

    public void a(AdsRenderingSettings adsRenderingSettings) {
        this.p = adsRenderingSettings;
    }

    public WebView b() {
        return this.i.a();
    }

    public hm c() {
        return this.j;
    }

    @Override // com.google.obf.hl.a
    public void a(hj hjVar) {
        com.google.ads.interactivemedia.v3.impl.data.l lVar = (com.google.ads.interactivemedia.v3.impl.data.l) hjVar.c();
        String strD = hjVar.d();
        hj.c cVarB = hjVar.b();
        switch (hjVar.a()) {
            case adsManager:
                f(cVarB, strD, lVar);
                break;
            case activityMonitor:
                g(cVarB, strD, lVar);
                break;
            case videoDisplay:
                e(cVarB, strD, lVar);
                break;
            case adsLoader:
                d(cVarB, strD, lVar);
                break;
            case displayContainer:
                b(cVarB, strD, lVar);
                break;
            case i18n:
                c(cVarB, strD, lVar);
                break;
            case webViewLoaded:
            case log:
                a(cVarB, strD, lVar);
                break;
            default:
                String strValueOf = String.valueOf(hjVar.a());
                Log.e("IMASDK", new StringBuilder(String.valueOf(strValueOf).length() + 25).append("Unknown message channel: ").append(strValueOf).toString());
                break;
        }
    }

    private void a(hj.c cVar, String str, com.google.ads.interactivemedia.v3.impl.data.l lVar) {
        switch (cVar) {
            case initialized:
                hj.a aVarValueOf = hj.a.nativeUi;
                try {
                    if (safedk_getField_String_adUiStyle_e149e432bb364bb873a5aad05e86f889(lVar) != null) {
                        aVarValueOf = hj.a.valueOf(safedk_getField_String_adUiStyle_e149e432bb364bb873a5aad05e86f889(lVar));
                    }
                    break;
                } catch (IllegalArgumentException e2) {
                }
                this.j = new hm(safedk_getField_J_adTimeUpdateMs_7e64c952acb488dff819f3a7af4c7331(lVar), aVarValueOf);
                this.k = true;
                a(SystemClock.elapsedRealtime() - this.m, str);
                d();
                break;
            case log:
                if (safedk_getField_String_ln_fba049a01d7570b9698eed051dc84993(lVar) == null || safedk_getField_String_n_f8f5f3f775a3bb30718fe41fc532825a(lVar) == null || safedk_getField_String_m_d5380229fa903017bc51963e05477e9c(lVar) == null) {
                    String strValueOf = String.valueOf(lVar);
                    Log.e("IMASDK", new StringBuilder(String.valueOf(strValueOf).length() + 30).append("Invalid logging message data: ").append(strValueOf).toString());
                    break;
                } else {
                    String strValueOf2 = String.valueOf(safedk_getField_String_n_f8f5f3f775a3bb30718fe41fc532825a(lVar));
                    String strConcat = strValueOf2.length() != 0 ? "SDK_LOG:".concat(strValueOf2) : new String("SDK_LOG:");
                    switch (safedk_getField_String_ln_fba049a01d7570b9698eed051dc84993(lVar).charAt(0)) {
                        case 'D':
                            Log.d(strConcat, safedk_getField_String_m_d5380229fa903017bc51963e05477e9c(lVar));
                            break;
                        case 'E':
                        case 'S':
                            Log.e(strConcat, safedk_getField_String_m_d5380229fa903017bc51963e05477e9c(lVar));
                            break;
                        case 'I':
                            Log.i(strConcat, safedk_getField_String_m_d5380229fa903017bc51963e05477e9c(lVar));
                            break;
                        case 'V':
                            Log.v(strConcat, safedk_getField_String_m_d5380229fa903017bc51963e05477e9c(lVar));
                            break;
                        case 'W':
                            Log.w(strConcat, safedk_getField_String_m_d5380229fa903017bc51963e05477e9c(lVar));
                            break;
                        default:
                            String strValueOf3 = String.valueOf(safedk_getField_String_ln_fba049a01d7570b9698eed051dc84993(lVar));
                            Log.w("IMASDK", strValueOf3.length() != 0 ? "Unrecognized log level: ".concat(strValueOf3) : new String("Unrecognized log level: "));
                            Log.w(strConcat, safedk_getField_String_m_d5380229fa903017bc51963e05477e9c(lVar));
                            break;
                    }
                }
                break;
            default:
                a("other", cVar);
                break;
        }
    }

    private void a(long j, String str) {
        HashMap map = new HashMap();
        map.put("webViewLoadingTime", Long.valueOf(j));
        b(new hj(hj.b.webViewLoaded, hj.c.csi, str, map));
    }

    private void b(hj.c cVar, String str, com.google.ads.interactivemedia.v3.impl.data.l lVar) {
        gx gxVar = (gx) this.g.get(str);
        d dVar = this.a.get(str);
        hu huVar = this.f.get(str);
        if (gxVar == null || dVar == null || huVar == null) {
            String strValueOf = String.valueOf(cVar);
            Log.e("IMASDK", new StringBuilder(String.valueOf(strValueOf).length() + 60 + String.valueOf(str).length()).append("Received displayContainer message: ").append(strValueOf).append(" for invalid session id: ").append(str).toString());
        }
        if (!huVar.b(cVar, lVar)) {
            switch (cVar) {
                case displayCompanions:
                    if (lVar == null || safedk_getField_Map_companions_d17203f3568ab6d2875ee68edefa8456(lVar) == null) {
                        dVar.a(safedk_getSField_AdError$AdErrorType_LOAD_6be2bb98983b883d93badef2c5d9cb88(), safedk_getSField_AdError$AdErrorCode_INTERNAL_ERROR_d82e20f4fcc8589fa8244de79f2b5b99(), "Display companions message requires companions in data.");
                    } else {
                        Map<String, ViewGroup> mapA = a(gxVar, safedk_getField_Map_companions_d17203f3568ab6d2875ee68edefa8456(lVar).keySet());
                        dVar.a(safedk_getField_Map_companions_d17203f3568ab6d2875ee68edefa8456(lVar));
                        if (mapA == null) {
                            dVar.a(safedk_getSField_AdError$AdErrorType_LOAD_6be2bb98983b883d93badef2c5d9cb88(), safedk_getSField_AdError$AdErrorCode_INTERNAL_ERROR_d82e20f4fcc8589fa8244de79f2b5b99(), "Display requested for invalid companion slot.");
                        } else if (this.p == null || safedk_AdsRenderingSettings_isRenderCompanions_dc54d5be034af42c238cc07e669a01d1(this.p)) {
                            for (String str2 : mapA.keySet()) {
                                a(mapA.get(str2), (CompanionData) safedk_getField_Map_companions_d17203f3568ab6d2875ee68edefa8456(lVar).get(str2), str, gxVar.a().get(str2));
                            }
                        }
                    }
                    break;
                default:
                    a(hj.b.displayContainer.toString(), cVar);
                    break;
            }
        }
    }

    private void c(hj.c cVar, String str, com.google.ads.interactivemedia.v3.impl.data.l lVar) {
        e eVar = this.e.get(str);
        if (eVar != null) {
            eVar.a(cVar, safedk_getField_String_translation_a9b512ccfa6ad30fb5b25d467cfd7ceb(lVar));
        }
    }

    private Map<String, ViewGroup> a(gx gxVar, Set<String> set) {
        HashMap map = new HashMap(set.size());
        for (String str : set) {
            CompanionAdSlot companionAdSlot = gxVar.a().get(str);
            if (safedk_CompanionAdSlot_getContainer_da752b212bcf4bf71102fe16b0bddcea(companionAdSlot) == null) {
                return null;
            }
            map.put(str, safedk_CompanionAdSlot_getContainer_da752b212bcf4bf71102fe16b0bddcea(companionAdSlot));
        }
        return map;
    }

    private void d(hj.c cVar, String str, com.google.ads.interactivemedia.v3.impl.data.l lVar) {
        b bVar = this.d.get(str);
        if (bVar == null) {
            String strValueOf = String.valueOf(cVar);
            Log.e("IMASDK", new StringBuilder(String.valueOf(strValueOf).length() + 51 + String.valueOf(str).length()).append("Received request message: ").append(strValueOf).append(" for invalid session id: ").append(str).toString());
        }
        switch (cVar) {
            case adsLoaded:
                if (lVar == null) {
                    bVar.a(str, safedk_getSField_AdError$AdErrorType_LOAD_6be2bb98983b883d93badef2c5d9cb88(), safedk_getSField_AdError$AdErrorCode_INTERNAL_ERROR_d82e20f4fcc8589fa8244de79f2b5b99(), "adsLoaded message did not contain cue points.");
                } else {
                    bVar.a(str, this.j, safedk_getField_List_adCuePoints_7b81b9342c04f0ad1571e42f08e5941d(lVar), safedk_getField_SortedSet_internalCuePoints_09db17e65a5da5a237fd407fa213a42d(lVar), safedk_getField_Z_monitorAppLifecycle_c1c347554c6b247d7423fe7af2a48c0f(lVar));
                }
                break;
            case streamInitialized:
                bVar.a(str, this.j, safedk_getField_String_streamId_1fd71804e38df9d4dc53dc7ec0233076(lVar), safedk_getField_Z_monitorAppLifecycle_c1c347554c6b247d7423fe7af2a48c0f(lVar));
                String strValueOf2 = String.valueOf(safedk_getField_String_streamId_1fd71804e38df9d4dc53dc7ec0233076(lVar));
                Log.i("IMASDK", strValueOf2.length() != 0 ? "Stream initialized with streamId: ".concat(strValueOf2) : new String("Stream initialized with streamId: "));
                break;
            case error:
                bVar.a(str, safedk_getSField_AdError$AdErrorType_LOAD_6be2bb98983b883d93badef2c5d9cb88(), safedk_getField_I_errorCode_2e4abb9f36fbe75c5b5a9bcccf5bebb8(lVar), b(safedk_getField_String_errorMessage_43169f7905f91f7f3ab9995e9525c412(lVar), safedk_getField_String_innerError_babc04ff82a0173c29a036a4e172bcab(lVar)));
                break;
            default:
                a(hj.b.adsLoader.toString(), cVar);
                break;
        }
    }

    private void e(hj.c cVar, String str, com.google.ads.interactivemedia.v3.impl.data.l lVar) {
        hu huVar = this.f.get(str);
        if (huVar == null) {
            String strValueOf = String.valueOf(cVar);
            Log.w("IMASDK", new StringBuilder(String.valueOf(strValueOf).length() + 56 + String.valueOf(str).length()).append("Received videoDisplay message: ").append(strValueOf).append(" for invalid session id: ").append(str).toString());
        } else {
            huVar.a(cVar, lVar);
        }
    }

    private void f(hj.c cVar, String str, com.google.ads.interactivemedia.v3.impl.data.l lVar) {
        d dVar = this.a.get(str);
        if (dVar == null) {
            String strValueOf = String.valueOf(cVar);
            Log.e("IMASDK", new StringBuilder(String.valueOf(strValueOf).length() + 51 + String.valueOf(str).length()).append("Received manager message: ").append(strValueOf).append(" for invalid session id: ").append(str).toString());
        }
        com.google.ads.interactivemedia.v3.impl.data.b bVarSafedk_getField_b_adData_7f7cd1fdaa4e527f3041eaa7c41a61b6 = (lVar == null || safedk_getField_b_adData_7f7cd1fdaa4e527f3041eaa7c41a61b6(lVar) == null) ? null : safedk_getField_b_adData_7f7cd1fdaa4e527f3041eaa7c41a61b6(lVar);
        switch (cVar) {
            case log:
                c cVar2 = new c(safedk_getSField_AdEvent$AdEventType_LOG_d7d1c870a01569a6966298ac5f5136b8(), bVarSafedk_getField_b_adData_7f7cd1fdaa4e527f3041eaa7c41a61b6);
                cVar2.c = safedk_l$a_constructMap_766cc14a34f3e4cd840dde11490b10f5(safedk_getField_l$a_logData_dee4128d51c4d2609e5b4b488c75486b(lVar));
                dVar.a(cVar2);
                break;
            case displayCompanions:
            case adsLoaded:
            case streamInitialized:
            default:
                a(hj.b.adsManager.toString(), cVar);
                break;
            case error:
                dVar.a(safedk_getSField_AdError$AdErrorType_PLAY_b137114a9902329fb2824761d65d8c64(), safedk_getField_I_errorCode_2e4abb9f36fbe75c5b5a9bcccf5bebb8(lVar), b(safedk_getField_String_errorMessage_43169f7905f91f7f3ab9995e9525c412(lVar), safedk_getField_String_innerError_babc04ff82a0173c29a036a4e172bcab(lVar)));
                break;
            case adMetadata:
            case impression:
            case skippableStateChanged:
                break;
            case loaded:
                if (bVarSafedk_getField_b_adData_7f7cd1fdaa4e527f3041eaa7c41a61b6 != null) {
                    dVar.a(new c(safedk_getSField_AdEvent$AdEventType_LOADED_bd072c119b5040bb1b1d84d6901b6016(), bVarSafedk_getField_b_adData_7f7cd1fdaa4e527f3041eaa7c41a61b6));
                } else {
                    Log.e("IMASDK", "Ad loaded message requires adData");
                    dVar.a(safedk_getSField_AdError$AdErrorType_LOAD_6be2bb98983b883d93badef2c5d9cb88(), safedk_getSField_AdError$AdErrorCode_INTERNAL_ERROR_d82e20f4fcc8589fa8244de79f2b5b99(), "Ad loaded message did not contain adData.");
                }
                break;
            case contentPauseRequested:
                dVar.a(new c(safedk_getSField_AdEvent$AdEventType_CONTENT_PAUSE_REQUESTED_de54139f1fa53539c394e1be6be0155e(), null));
                break;
            case contentResumeRequested:
                dVar.a(new c(safedk_getSField_AdEvent$AdEventType_CONTENT_RESUME_REQUESTED_95ec4ea3b666e94a75c0fd27528c9f5c(), null));
                break;
            case complete:
                dVar.a(new c(safedk_getSField_AdEvent$AdEventType_COMPLETED_44ef3bc31912079805f53f65b999fb1f(), bVarSafedk_getField_b_adData_7f7cd1fdaa4e527f3041eaa7c41a61b6));
                break;
            case allAdsCompleted:
                dVar.a(new c(safedk_getSField_AdEvent$AdEventType_ALL_ADS_COMPLETED_2a0c4473958d394b94e956f6f5e5bb01(), null));
                break;
            case cuepointsChanged:
                c cVar3 = new c(safedk_getSField_AdEvent$AdEventType_CUEPOINTS_CHANGED_21eec3a83d1ef05e53434d44ba0c071d(), null);
                cVar3.d = new ArrayList();
                for (com.google.ads.interactivemedia.v3.impl.data.j jVar : safedk_getField_List_cuepoints_1fed38ad2edacaf8ce6339334d3577f6(lVar)) {
                    cVar3.d.add(new hd(safedk_j_start_43df329c14b6026e07094de6f3349112(jVar), safedk_j_end_6987667ebdc130c04f627942273b5c0d(jVar), safedk_j_played_e00d6b4f4ac9ad469a5881976a796af7(jVar)));
                }
                dVar.a(cVar3);
                break;
            case skip:
                dVar.a(new c(safedk_getSField_AdEvent$AdEventType_SKIPPED_e1b75de1befacb3e16c4aa310a354d97(), bVarSafedk_getField_b_adData_7f7cd1fdaa4e527f3041eaa7c41a61b6));
                break;
            case start:
                dVar.a(new c(safedk_getSField_AdEvent$AdEventType_STARTED_26025926dd009c542d5fcbb1658749de(), bVarSafedk_getField_b_adData_7f7cd1fdaa4e527f3041eaa7c41a61b6));
                break;
            case pause:
                dVar.a(new c(safedk_getSField_AdEvent$AdEventType_PAUSED_beebdaf5158fbfb4640ae5784e81cc8d(), bVarSafedk_getField_b_adData_7f7cd1fdaa4e527f3041eaa7c41a61b6));
                break;
            case resume:
                dVar.a(new c(safedk_getSField_AdEvent$AdEventType_RESUMED_14ffc046e2a69392773102070596bea8(), bVarSafedk_getField_b_adData_7f7cd1fdaa4e527f3041eaa7c41a61b6));
                break;
            case firstquartile:
                dVar.a(new c(safedk_getSField_AdEvent$AdEventType_FIRST_QUARTILE_774d89f3b9a66522808d9394507db91f(), bVarSafedk_getField_b_adData_7f7cd1fdaa4e527f3041eaa7c41a61b6));
                break;
            case midpoint:
                dVar.a(new c(safedk_getSField_AdEvent$AdEventType_MIDPOINT_2568ecb7d041c6b3c1fa044e0ca73a47(), bVarSafedk_getField_b_adData_7f7cd1fdaa4e527f3041eaa7c41a61b6));
                break;
            case thirdquartile:
                dVar.a(new c(safedk_getSField_AdEvent$AdEventType_THIRD_QUARTILE_8888d5504ecfa281a65869818f927879(), bVarSafedk_getField_b_adData_7f7cd1fdaa4e527f3041eaa7c41a61b6));
                break;
            case click:
                dVar.a(new c(safedk_getSField_AdEvent$AdEventType_CLICKED_16ae0a0f006c9714a7c35825ea6eebab(), bVarSafedk_getField_b_adData_7f7cd1fdaa4e527f3041eaa7c41a61b6));
                break;
            case videoClicked:
                dVar.a(new c(safedk_getSField_AdEvent$AdEventType_TAPPED_226fa54d3dd45db16101cfee6d447fe7(), bVarSafedk_getField_b_adData_7f7cd1fdaa4e527f3041eaa7c41a61b6));
                break;
            case videoIconClicked:
                c cVar4 = new c(safedk_getSField_AdEvent$AdEventType_ICON_TAPPED_4c1e2fdec42adad135352f835dfa05f4(), null);
                cVar4.f = safedk_getField_String_clickThroughUrl_d461e99f0af0824523642ed6baced28f(lVar);
                dVar.a(cVar4);
                break;
            case adProgress:
                c cVar5 = new c(safedk_getSField_AdEvent$AdEventType_AD_PROGRESS_7702273a8dbc335d0a97c80094d831fc(), bVarSafedk_getField_b_adData_7f7cd1fdaa4e527f3041eaa7c41a61b6);
                cVar5.e = new gn(safedk_getField_D_currentTime_1081ce0fb01a070e45dea9b8c2bfd038(lVar), safedk_getField_D_duration_5f94648160c720cc7e24df622e743e2c(lVar), safedk_getField_I_adPosition_a73bf08432b96bc93979c7fcbe43a7b9(lVar), safedk_getField_I_totalAds_03c632cdf6d3cbecdf55c0882f91922e(lVar), safedk_getField_D_adBreakDuration_9c956cc6ea5a616d8dbcfec43a798cd2(lVar));
                dVar.a(cVar5);
                break;
            case adBreakReady:
                c cVar6 = new c(safedk_getSField_AdEvent$AdEventType_AD_BREAK_READY_9da2c076ff3b4979eb157092be3647b6(), null);
                cVar6.c = new ArrayMap(1);
                cVar6.c.put("adBreakTime", safedk_getField_String_adBreakTime_cb8fc7ae5b6b650257ce9990a6f47f11(lVar));
                dVar.a(cVar6);
                break;
            case adBreakStarted:
                dVar.a(new c(safedk_getSField_AdEvent$AdEventType_AD_BREAK_STARTED_8cacf2fc8bfa250c9f77b8d467be96d0(), bVarSafedk_getField_b_adData_7f7cd1fdaa4e527f3041eaa7c41a61b6));
                break;
            case adBreakEnded:
                dVar.a(new c(safedk_getSField_AdEvent$AdEventType_AD_BREAK_ENDED_010a04944c3aefd5c4c8f6db5513762b(), bVarSafedk_getField_b_adData_7f7cd1fdaa4e527f3041eaa7c41a61b6));
                break;
        }
    }

    private void g(hj.c cVar, String str, com.google.ads.interactivemedia.v3.impl.data.l lVar) {
        if (!this.c.contains(str)) {
            a aVar = this.b.get(str);
            if (aVar == null) {
                String strValueOf = String.valueOf(cVar);
                Log.e("IMASDK", new StringBuilder(String.valueOf(strValueOf).length() + 51 + String.valueOf(str).length()).append("Received monitor message: ").append(strValueOf).append(" for invalid session id: ").append(str).toString());
                return;
            }
            if (lVar == null) {
                String strValueOf2 = String.valueOf(cVar);
                Log.e("IMASDK", new StringBuilder(String.valueOf(strValueOf2).length() + 56 + String.valueOf(str).length()).append("Received monitor message: ").append(strValueOf2).append(" for session id: ").append(str).append(" with no data").toString());
                return;
            }
            switch (cVar) {
                case getViewability:
                    aVar.a(safedk_getField_String_queryId_7bbda888c53b451307c28f39ae993095(lVar), safedk_getField_String_eventId_fc70353ee8d0aa5095cad6c23c35ccea(lVar));
                    break;
                case reportVastEvent:
                    aVar.a(safedk_getField_String_queryId_7bbda888c53b451307c28f39ae993095(lVar), safedk_getField_String_eventId_fc70353ee8d0aa5095cad6c23c35ccea(lVar), safedk_getField_String_vastEvent_fd2cf267fcb29032df09964d7cf8e2af(lVar));
                    break;
                default:
                    a(hj.b.activityMonitor.toString(), cVar);
                    break;
            }
        }
    }

    private void a(String str, hj.c cVar) {
        String strValueOf = String.valueOf(cVar);
        Log.i("IMASDK", new StringBuilder(String.valueOf(strValueOf).length() + 43 + String.valueOf(str).length()).append("Illegal message type ").append(strValueOf).append(" received for ").append(str).append(" channel").toString());
    }

    private String b(String str, String str2) {
        return (str2 == null || str2.length() == 0) ? str : new StringBuilder(String.valueOf(str).length() + 12 + String.valueOf(str2).length()).append(str).append(" Caused by: ").append(str2).toString();
    }

    public void a(b bVar, String str) {
        this.d.put(str, bVar);
    }

    public void a(e eVar, String str) {
        this.e.put(str, eVar);
    }

    public void a(String str) {
        this.e.remove(str);
    }

    public void a(d dVar, String str) {
        this.a.put(str, dVar);
    }

    public void a(a aVar, String str) {
        this.b.put(str, aVar);
    }

    public void b(String str) {
        this.b.remove(str);
        this.c.add(str);
    }

    public void a(hu huVar, String str) {
        this.f.put(str, huVar);
    }

    public void a(BaseDisplayContainer baseDisplayContainer, String str) {
        this.g.put(str, baseDisplayContainer);
    }

    public void c(String str) {
        this.a.remove(str);
        this.g.remove(str);
        this.f.remove(str);
    }

    public void b(hj hjVar) {
        this.l.add(hjVar);
        d();
    }

    private void d() {
        while (this.k && !this.l.isEmpty()) {
            this.i.a(this.l.remove());
        }
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [com.google.obf.hk$1] */
    public void d(final String str) {
        if (str != null && str.length() > 0) {
            new AsyncTask<Void, Void, Void>() { // from class: com.google.obf.hk.1
                public static void safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(Context p0, Intent p1) {
                    Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Context;->startActivity(Landroid/content/Intent;)V");
                    if (p1 == null) {
                        return;
                    }
                    p0.startActivity(p1);
                }

                public static Intent safedk_Intent_setFlags_c9741ede8d18c2a93a7c15cde8d92cfb(Intent p0, int p1) {
                    Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->setFlags(I)Landroid/content/Intent;");
                    return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.setFlags(p1);
                }

                /* JADX INFO: Access modifiers changed from: protected */
                @Override // android.os.AsyncTask
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public Void doInBackground(Void... voidArr) {
                    Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str));
                    if (!(hk.this.h instanceof Activity)) {
                        safedk_Intent_setFlags_c9741ede8d18c2a93a7c15cde8d92cfb(intent, 268435456);
                    }
                    safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(hk.this.h, intent);
                    return null;
                }
            }.execute(new Void[0]);
        }
    }

    private void a(ViewGroup viewGroup, CompanionData companionData, String str, CompanionAdSlot companionAdSlot) {
        viewGroup.removeAllViews();
        View viewA = null;
        gz gzVar = (gz) companionAdSlot;
        List<CompanionAdSlot.ClickListener> listA = gzVar.a();
        switch (AnonymousClass2.c[safedk_CompanionData$a_ordinal_14f50598f10d10bd50744e69eed9af27(safedk_CompanionData_type_64830f5de06dc64895d717bae49d6d1e(companionData))]) {
            case 1:
            case 2:
                viewA = a(viewGroup.getContext(), companionData, listA);
                break;
            case 3:
                viewA = a(viewGroup.getContext(), companionData, str, listA);
                break;
        }
        viewA.setTag(str);
        gzVar.a(str);
        if (viewA != null) {
            viewGroup.addView(viewA);
        }
    }

    public void a(String str, String str2) {
        if (!jc.a(str) && !jc.a(str2)) {
            HashMap map = new HashMap();
            map.put("companionId", str);
            b(new hj(hj.b.displayContainer, hj.c.companionView, str2, map));
        }
    }

    protected View a(Context context, CompanionData companionData, List<CompanionAdSlot.ClickListener> list) {
        return new ha(context, this, companionData, list);
    }

    protected View a(Context context, CompanionData companionData, String str, List<CompanionAdSlot.ClickListener> list) {
        hi hiVar = new hi(context, this, companionData, str, list);
        hiVar.a();
        return hiVar;
    }
}
