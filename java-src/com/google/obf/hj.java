package com.google.obf;

import android.net.Uri;
import com.google.ads.interactivemedia.v3.api.CompanionAdSlot;
import com.google.ads.interactivemedia.v3.api.UiElement;
import com.outfit7.funnetworks.analytics.bigquery.BigQueryEvent;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.lang.reflect.Type;
import java.net.MalformedURLException;

/* JADX INFO: compiled from: IMASDK */
/* JADX INFO: loaded from: classes2.dex */
public class hj {
    private static final eg a = new eh().a(UiElement.class, safedk_getSField_ew_GSON_TYPE_ADAPTER_0306c747bf7a831ff2e67269da93f064()).a(CompanionAdSlot.class, new et<CompanionAdSlot>() { // from class: com.google.obf.hj.1
        public static int safedk_CompanionAdSlot_getHeight_67b9a627bc9a398a8abba836adc67dab(CompanionAdSlot p0) {
            Logger.d("InteractiveMediaAds|SafeDK: Call> Lcom/google/ads/interactivemedia/v3/api/CompanionAdSlot;->getHeight()I");
            if (!DexBridge.isSDKEnabled("com.google.ads.interactivemedia.v3")) {
                return 0;
            }
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.google.ads.interactivemedia.v3", "Lcom/google/ads/interactivemedia/v3/api/CompanionAdSlot;->getHeight()I");
            int height = p0.getHeight();
            startTimeStats.stopMeasure("Lcom/google/ads/interactivemedia/v3/api/CompanionAdSlot;->getHeight()I");
            return height;
        }

        public static int safedk_CompanionAdSlot_getWidth_e073d3bca975053a33fe5069ed17c7b1(CompanionAdSlot p0) {
            Logger.d("InteractiveMediaAds|SafeDK: Call> Lcom/google/ads/interactivemedia/v3/api/CompanionAdSlot;->getWidth()I");
            if (!DexBridge.isSDKEnabled("com.google.ads.interactivemedia.v3")) {
                return 0;
            }
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.google.ads.interactivemedia.v3", "Lcom/google/ads/interactivemedia/v3/api/CompanionAdSlot;->getWidth()I");
            int width = p0.getWidth();
            startTimeStats.stopMeasure("Lcom/google/ads/interactivemedia/v3/api/CompanionAdSlot;->getWidth()I");
            return width;
        }

        @Override // com.google.obf.et
        public em a(CompanionAdSlot companionAdSlot, Type type, es esVar) {
            int iSafedk_CompanionAdSlot_getWidth_e073d3bca975053a33fe5069ed17c7b1 = safedk_CompanionAdSlot_getWidth_e073d3bca975053a33fe5069ed17c7b1(companionAdSlot);
            return new er(new StringBuilder(23).append(iSafedk_CompanionAdSlot_getWidth_e073d3bca975053a33fe5069ed17c7b1).append("x").append(safedk_CompanionAdSlot_getHeight_67b9a627bc9a398a8abba836adc67dab(companionAdSlot)).toString());
        }
    }).a(new iu()).a();
    private final b b;
    private final Object c;
    private final String d;
    private final c e;

    /* JADX INFO: compiled from: IMASDK */
    /* JADX INFO: loaded from: classes3.dex */
    public enum a {
        nativeUi,
        webViewUi,
        none
    }

    /* JADX INFO: compiled from: IMASDK */
    /* JADX INFO: loaded from: classes3.dex */
    public enum b {
        activityMonitor,
        adsManager,
        adsLoader,
        contentTimeUpdate,
        displayContainer,
        i18n,
        log,
        omid,
        videoDisplay,
        webViewLoaded
    }

    /* JADX INFO: compiled from: IMASDK */
    /* JADX INFO: loaded from: classes3.dex */
    public enum c {
        adBreakEnded,
        adBreakReady,
        adBreakStarted,
        adMetadata,
        adProgress,
        adsLoaded,
        allAdsCompleted,
        appStateChanged,
        click,
        complete,
        companionView,
        contentComplete,
        contentPauseRequested,
        contentResumeRequested,
        contentTimeUpdate,
        csi,
        cuepointsChanged,
        discardAdBreak,
        displayCompanions,
        destroy,
        end,
        error,
        firstquartile,
        fullscreen,
        getViewability,
        hide,
        impression,
        init,
        initialized,
        load,
        loaded,
        loadStream,
        log,
        midpoint,
        mute,
        omidReady,
        omidUnavailable,
        pause,
        play,
        reportVastEvent,
        resume,
        requestAds,
        requestNextAdBreak,
        requestStream,
        setPlaybackOptions,
        showVideo,
        skip,
        skippableStateChanged,
        skipShown,
        start,
        startTracking,
        stop,
        stopTracking,
        streamInitialized,
        thirdquartile,
        timedMetadata,
        timeupdate,
        unmute,
        viewability,
        videoClicked,
        videoIconClicked,
        adRemainingTime,
        learnMore,
        preSkipButton,
        skipButton
    }

    public static hj a(String str) throws MalformedURLException, eu {
        Uri uri = Uri.parse(str);
        String strSubstring = uri.getPath().substring(1);
        if (uri.getQueryParameter(BigQueryEvent.Builder.ParamKeys.SID) == null) {
            throw new MalformedURLException("Session id must be provided in message.");
        }
        return new hj(b.valueOf(strSubstring), c.valueOf(uri.getQueryParameter("type")), uri.getQueryParameter(BigQueryEvent.Builder.ParamKeys.SID), a.a(uri.getQueryParameter("data"), com.google.ads.interactivemedia.v3.impl.data.l.class));
    }

    public static ew safedk_getSField_ew_GSON_TYPE_ADAPTER_0306c747bf7a831ff2e67269da93f064() {
        Logger.d("InteractiveMediaAds|SafeDK: SField> Lcom/google/ads/interactivemedia/v3/impl/data/m;->GSON_TYPE_ADAPTER:Lcom/google/obf/ew;");
        if (!DexBridge.isSDKEnabled("com.google.ads.interactivemedia.v3")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.ads.interactivemedia.v3", "Lcom/google/ads/interactivemedia/v3/impl/data/m;->GSON_TYPE_ADAPTER:Lcom/google/obf/ew;");
        ew<com.google.ads.interactivemedia.v3.impl.data.m> ewVar = com.google.ads.interactivemedia.v3.impl.data.m.GSON_TYPE_ADAPTER;
        startTimeStats.stopMeasure("Lcom/google/ads/interactivemedia/v3/impl/data/m;->GSON_TYPE_ADAPTER:Lcom/google/obf/ew;");
        return ewVar;
    }

    public hj(b bVar, c cVar, String str, Object obj) {
        this.b = bVar;
        this.e = cVar;
        this.d = str;
        this.c = obj;
    }

    public hj(b bVar, c cVar, String str) {
        this(bVar, cVar, str, null);
    }

    public b a() {
        return this.b;
    }

    public c b() {
        return this.e;
    }

    public Object c() {
        return this.c;
    }

    public String d() {
        return this.d;
    }

    public String e() {
        jl.a aVarA = new jl.a().a("type", this.e).a(BigQueryEvent.Builder.ParamKeys.SID, this.d);
        if (this.c != null) {
            aVarA.a("data", this.c);
        }
        return String.format("%s('%s', %s);", "javascript:adsense.mobileads.afmanotify.receiveMessage", this.b, a.a(aVarA.a()));
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && (obj instanceof hj)) {
            hj hjVar = (hj) obj;
            return this.b == hjVar.b && iy.a(this.c, hjVar.c) && iy.a(this.d, hjVar.d) && this.e == hjVar.e;
        }
        return false;
    }

    public int hashCode() {
        return iy.a(this.b, this.c, this.d, this.e);
    }

    public String toString() {
        return String.format("JavaScriptMessage [command=%s, type=%s, sid=%s, data=%s]", this.b, this.e, this.d, this.c);
    }
}
