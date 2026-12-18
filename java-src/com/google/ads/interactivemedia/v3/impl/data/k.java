package com.google.ads.interactivemedia.v3.impl.data;

import android.support.v4.view.ViewCompat;
import android.view.ViewGroup;
import com.google.ads.interactivemedia.v3.api.AdsRequest;
import com.google.ads.interactivemedia.v3.api.CompanionAdSlot;
import com.google.ads.interactivemedia.v3.api.ImaSdkSettings;
import com.google.ads.interactivemedia.v3.api.StreamRequest;
import com.google.obf.gj;
import com.google.obf.gp;
import com.google.obf.gu;
import com.google.obf.gx;
import com.google.obf.hq;
import com.google.obf.jl;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: IMASDK */
/* JADX INFO: loaded from: classes2.dex */
public abstract class k {

    /* JADX INFO: compiled from: IMASDK */
    /* JADX INFO: loaded from: classes3.dex */
    public interface a {
        a adContainerBounds(com.google.ads.interactivemedia.v3.impl.data.a.AbstractC0071a abstractC0071a);

        a adTagParameters(Map<String, String> map);

        a adTagUrl(String str);

        a adsResponse(String str);

        a apiKey(String str);

        a assetKey(String str);

        a authToken(String str);

        k build();

        a companionSlots(Map<String, String> map);

        a contentDuration(Float f);

        a contentKeywords(List<String> list);

        a contentSourceId(String str);

        a contentTitle(String str);

        a env(String str);

        a extraParameters(Map<String, String> map);

        a format(String str);

        a idType(String str);

        a isAdContainerAttachedToWindow(Boolean bool);

        a isLat(String str);

        a isTv(Boolean bool);

        a liveStreamPrefetchSeconds(Float f);

        a marketAppInfo(gp.b bVar);

        a msParameter(String str);

        a network(String str);

        a rdid(String str);

        a settings(ImaSdkSettings imaSdkSettings);

        a streamActivityMonitorId(String str);

        a useQAStreamBaseUrl(Boolean bool);

        a vastLoadTimeout(Float f);

        a videoId(String str);

        a videoPlayActivation(gu.a aVar);
    }

    public abstract com.google.ads.interactivemedia.v3.impl.data.a.AbstractC0071a adContainerBounds();

    public abstract Map<String, String> adTagParameters();

    public abstract String adTagUrl();

    public abstract String adsResponse();

    public abstract String apiKey();

    public abstract String assetKey();

    public abstract String authToken();

    public abstract Map<String, String> companionSlots();

    public abstract Float contentDuration();

    public abstract List<String> contentKeywords();

    public abstract String contentSourceId();

    public abstract String contentTitle();

    public abstract String env();

    public abstract Map<String, String> extraParameters();

    public abstract String format();

    public abstract String idType();

    public abstract Boolean isAdContainerAttachedToWindow();

    public abstract String isLat();

    public abstract Boolean isTv();

    public abstract Float liveStreamPrefetchSeconds();

    public abstract gp.b marketAppInfo();

    public abstract String msParameter();

    public abstract String network();

    public abstract String rdid();

    public abstract ImaSdkSettings settings();

    public abstract String streamActivityMonitorId();

    public abstract Boolean useQAStreamBaseUrl();

    public abstract Float vastLoadTimeout();

    public abstract String videoId();

    public abstract gu.a videoPlayActivation();

    public static k create(AdsRequest adsRequest, String str, String str2, ImaSdkSettings imaSdkSettings, gp.b bVar, boolean z) {
        String adTagUrl = adsRequest.getAdTagUrl();
        String adsResponse = adsRequest.getAdsResponse();
        Map<String, String> extraParameters = adsRequest.getExtraParameters();
        gu.a aVarA = ((gu) adsRequest).a();
        Float fB = ((gu) adsRequest).b();
        List<String> listC = ((gu) adsRequest).c();
        String strD = ((gu) adsRequest).d();
        Float fE = ((gu) adsRequest).e();
        Float f = ((gu) adsRequest).f();
        Map<String, String> companionSlots = getCompanionSlots((gj) adsRequest.getAdDisplayContainer());
        ViewGroup adContainer = adsRequest.getAdDisplayContainer().getAdContainer();
        boolean zIsAttachedToWindow = ViewCompat.isAttachedToWindow(adContainer);
        return builder().adTagUrl(adTagUrl).adsResponse(adsResponse).env(str).network(str2).extraParameters(extraParameters).settings(imaSdkSettings).videoPlayActivation(aVarA).contentDuration(fB).contentKeywords(listC).contentTitle(strD).vastLoadTimeout(fE).liveStreamPrefetchSeconds(f).companionSlots(companionSlots).marketAppInfo(bVar).isTv(Boolean.valueOf(z)).isAdContainerAttachedToWindow(Boolean.valueOf(zIsAttachedToWindow)).adContainerBounds(com.google.ads.interactivemedia.v3.impl.data.a.AbstractC0071a.createFromLocationOnScreen(adContainer)).build();
    }

    public static k createFromStreamRequest(StreamRequest streamRequest, String str, String str2, ImaSdkSettings imaSdkSettings, gp.b bVar, boolean z, String str3, String str4, String str5, String str6) {
        Map<String, String> companionSlots = getCompanionSlots((hq) streamRequest.getStreamDisplayContainer());
        ViewGroup adContainer = streamRequest.getStreamDisplayContainer().getAdContainer();
        boolean zIsAttachedToWindow = ViewCompat.isAttachedToWindow(adContainer);
        com.google.ads.interactivemedia.v3.impl.data.a.AbstractC0071a abstractC0071aCreateFromLocationOnScreen = com.google.ads.interactivemedia.v3.impl.data.a.AbstractC0071a.createFromLocationOnScreen(adContainer);
        String str7 = "hls";
        if (streamRequest.getFormat() == StreamRequest.StreamFormat.DASH) {
            str7 = "dash";
        }
        return builder().assetKey(streamRequest.getAssetKey()).authToken(streamRequest.getAuthToken()).contentSourceId(streamRequest.getContentSourceId()).videoId(streamRequest.getVideoId()).apiKey(streamRequest.getApiKey()).adTagParameters(streamRequest.getAdTagParameters()).env(str).network(str2).settings(imaSdkSettings).companionSlots(companionSlots).marketAppInfo(bVar).isTv(Boolean.valueOf(z)).msParameter(str3).isAdContainerAttachedToWindow(Boolean.valueOf(zIsAttachedToWindow)).adContainerBounds(abstractC0071aCreateFromLocationOnScreen).streamActivityMonitorId(streamRequest.getStreamActivityMonitorId()).format(str7).rdid(str4).idType(str5).isLat(str6).useQAStreamBaseUrl(streamRequest.getUseQAStreamBaseUrl()).build();
    }

    public static a builder() {
        return new h.a();
    }

    private static Map<String, String> getCompanionSlots(gx gxVar) {
        Map<String, CompanionAdSlot> mapA = gxVar.a();
        if (mapA == null || mapA.isEmpty()) {
            return null;
        }
        jl.a aVar = new jl.a();
        for (String str : mapA.keySet()) {
            CompanionAdSlot companionAdSlot = mapA.get(str);
            int width = companionAdSlot.getWidth();
            aVar.a(str, new StringBuilder(23).append(width).append("x").append(companionAdSlot.getHeight()).toString());
        }
        return aVar.a();
    }
}
