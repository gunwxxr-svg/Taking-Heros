package com.google.ads.interactivemedia.v3.impl.data;

import com.google.ads.interactivemedia.v3.api.ImaSdkSettings;
import com.google.obf.gp;
import com.google.obf.gu;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: IMASDK */
/* JADX INFO: loaded from: classes2.dex */
final class h extends k {
    private final com.google.ads.interactivemedia.v3.impl.data.a.AbstractC0071a adContainerBounds;
    private final Map<String, String> adTagParameters;
    private final String adTagUrl;
    private final String adsResponse;
    private final String apiKey;
    private final String assetKey;
    private final String authToken;
    private final Map<String, String> companionSlots;
    private final Float contentDuration;
    private final List<String> contentKeywords;
    private final String contentSourceId;
    private final String contentTitle;
    private final String env;
    private final Map<String, String> extraParameters;
    private final String format;
    private final String idType;
    private final Boolean isAdContainerAttachedToWindow;
    private final String isLat;
    private final Boolean isTv;
    private final Float liveStreamPrefetchSeconds;
    private final gp.b marketAppInfo;
    private final String msParameter;
    private final String network;
    private final String rdid;
    private final ImaSdkSettings settings;
    private final String streamActivityMonitorId;
    private final Boolean useQAStreamBaseUrl;
    private final Float vastLoadTimeout;
    private final String videoId;
    private final gu.a videoPlayActivation;

    private h(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, Map<String, String> map, String str9, String str10, gu.a aVar, Float f, List<String> list, String str11, Float f2, Float f3, Map<String, String> map2, Map<String, String> map3, ImaSdkSettings imaSdkSettings, gp.b bVar, Boolean bool, String str12, Boolean bool2, com.google.ads.interactivemedia.v3.impl.data.a.AbstractC0071a abstractC0071a, String str13, String str14, String str15, String str16, Boolean bool3) {
        this.adsResponse = str;
        this.adTagUrl = str2;
        this.assetKey = str3;
        this.authToken = str4;
        this.contentSourceId = str5;
        this.videoId = str6;
        this.apiKey = str7;
        this.format = str8;
        this.adTagParameters = map;
        this.env = str9;
        this.network = str10;
        this.videoPlayActivation = aVar;
        this.contentDuration = f;
        this.contentKeywords = list;
        this.contentTitle = str11;
        this.vastLoadTimeout = f2;
        this.liveStreamPrefetchSeconds = f3;
        this.companionSlots = map2;
        this.extraParameters = map3;
        this.settings = imaSdkSettings;
        this.marketAppInfo = bVar;
        this.isTv = bool;
        this.msParameter = str12;
        this.isAdContainerAttachedToWindow = bool2;
        this.adContainerBounds = abstractC0071a;
        this.streamActivityMonitorId = str13;
        this.rdid = str14;
        this.idType = str15;
        this.isLat = str16;
        this.useQAStreamBaseUrl = bool3;
    }

    /* JADX INFO: compiled from: IMASDK */
    /* JADX INFO: loaded from: classes3.dex */
    static final class a implements k.a {
        private com.google.ads.interactivemedia.v3.impl.data.a.AbstractC0071a adContainerBounds;
        private Map<String, String> adTagParameters;
        private String adTagUrl;
        private String adsResponse;
        private String apiKey;
        private String assetKey;
        private String authToken;
        private Map<String, String> companionSlots;
        private Float contentDuration;
        private List<String> contentKeywords;
        private String contentSourceId;
        private String contentTitle;
        private String env;
        private Map<String, String> extraParameters;
        private String format;
        private String idType;
        private Boolean isAdContainerAttachedToWindow;
        private String isLat;
        private Boolean isTv;
        private Float liveStreamPrefetchSeconds;
        private gp.b marketAppInfo;
        private String msParameter;
        private String network;
        private String rdid;
        private ImaSdkSettings settings;
        private String streamActivityMonitorId;
        private Boolean useQAStreamBaseUrl;
        private Float vastLoadTimeout;
        private String videoId;
        private gu.a videoPlayActivation;

        a() {
        }

        @Override // com.google.ads.interactivemedia.v3.impl.data.k.a
        public k.a adsResponse(String str) {
            this.adsResponse = str;
            return this;
        }

        @Override // com.google.ads.interactivemedia.v3.impl.data.k.a
        public k.a adTagUrl(String str) {
            this.adTagUrl = str;
            return this;
        }

        @Override // com.google.ads.interactivemedia.v3.impl.data.k.a
        public k.a assetKey(String str) {
            this.assetKey = str;
            return this;
        }

        @Override // com.google.ads.interactivemedia.v3.impl.data.k.a
        public k.a authToken(String str) {
            this.authToken = str;
            return this;
        }

        @Override // com.google.ads.interactivemedia.v3.impl.data.k.a
        public k.a contentSourceId(String str) {
            this.contentSourceId = str;
            return this;
        }

        @Override // com.google.ads.interactivemedia.v3.impl.data.k.a
        public k.a videoId(String str) {
            this.videoId = str;
            return this;
        }

        @Override // com.google.ads.interactivemedia.v3.impl.data.k.a
        public k.a apiKey(String str) {
            this.apiKey = str;
            return this;
        }

        @Override // com.google.ads.interactivemedia.v3.impl.data.k.a
        public k.a format(String str) {
            this.format = str;
            return this;
        }

        @Override // com.google.ads.interactivemedia.v3.impl.data.k.a
        public k.a adTagParameters(Map<String, String> map) {
            this.adTagParameters = map;
            return this;
        }

        @Override // com.google.ads.interactivemedia.v3.impl.data.k.a
        public k.a env(String str) {
            this.env = str;
            return this;
        }

        @Override // com.google.ads.interactivemedia.v3.impl.data.k.a
        public k.a network(String str) {
            this.network = str;
            return this;
        }

        @Override // com.google.ads.interactivemedia.v3.impl.data.k.a
        public k.a videoPlayActivation(gu.a aVar) {
            this.videoPlayActivation = aVar;
            return this;
        }

        @Override // com.google.ads.interactivemedia.v3.impl.data.k.a
        public k.a contentDuration(Float f) {
            this.contentDuration = f;
            return this;
        }

        @Override // com.google.ads.interactivemedia.v3.impl.data.k.a
        public k.a contentKeywords(List<String> list) {
            this.contentKeywords = list;
            return this;
        }

        @Override // com.google.ads.interactivemedia.v3.impl.data.k.a
        public k.a contentTitle(String str) {
            this.contentTitle = str;
            return this;
        }

        @Override // com.google.ads.interactivemedia.v3.impl.data.k.a
        public k.a vastLoadTimeout(Float f) {
            this.vastLoadTimeout = f;
            return this;
        }

        @Override // com.google.ads.interactivemedia.v3.impl.data.k.a
        public k.a liveStreamPrefetchSeconds(Float f) {
            this.liveStreamPrefetchSeconds = f;
            return this;
        }

        @Override // com.google.ads.interactivemedia.v3.impl.data.k.a
        public k.a companionSlots(Map<String, String> map) {
            this.companionSlots = map;
            return this;
        }

        @Override // com.google.ads.interactivemedia.v3.impl.data.k.a
        public k.a extraParameters(Map<String, String> map) {
            this.extraParameters = map;
            return this;
        }

        @Override // com.google.ads.interactivemedia.v3.impl.data.k.a
        public k.a settings(ImaSdkSettings imaSdkSettings) {
            this.settings = imaSdkSettings;
            return this;
        }

        @Override // com.google.ads.interactivemedia.v3.impl.data.k.a
        public k.a marketAppInfo(gp.b bVar) {
            this.marketAppInfo = bVar;
            return this;
        }

        @Override // com.google.ads.interactivemedia.v3.impl.data.k.a
        public k.a isTv(Boolean bool) {
            this.isTv = bool;
            return this;
        }

        @Override // com.google.ads.interactivemedia.v3.impl.data.k.a
        public k.a msParameter(String str) {
            this.msParameter = str;
            return this;
        }

        @Override // com.google.ads.interactivemedia.v3.impl.data.k.a
        public k.a isAdContainerAttachedToWindow(Boolean bool) {
            this.isAdContainerAttachedToWindow = bool;
            return this;
        }

        @Override // com.google.ads.interactivemedia.v3.impl.data.k.a
        public k.a adContainerBounds(com.google.ads.interactivemedia.v3.impl.data.a.AbstractC0071a abstractC0071a) {
            this.adContainerBounds = abstractC0071a;
            return this;
        }

        @Override // com.google.ads.interactivemedia.v3.impl.data.k.a
        public k.a streamActivityMonitorId(String str) {
            this.streamActivityMonitorId = str;
            return this;
        }

        @Override // com.google.ads.interactivemedia.v3.impl.data.k.a
        public k.a rdid(String str) {
            this.rdid = str;
            return this;
        }

        @Override // com.google.ads.interactivemedia.v3.impl.data.k.a
        public k.a idType(String str) {
            this.idType = str;
            return this;
        }

        @Override // com.google.ads.interactivemedia.v3.impl.data.k.a
        public k.a isLat(String str) {
            this.isLat = str;
            return this;
        }

        @Override // com.google.ads.interactivemedia.v3.impl.data.k.a
        public k.a useQAStreamBaseUrl(Boolean bool) {
            this.useQAStreamBaseUrl = bool;
            return this;
        }

        @Override // com.google.ads.interactivemedia.v3.impl.data.k.a
        public k build() {
            return new h(this.adsResponse, this.adTagUrl, this.assetKey, this.authToken, this.contentSourceId, this.videoId, this.apiKey, this.format, this.adTagParameters, this.env, this.network, this.videoPlayActivation, this.contentDuration, this.contentKeywords, this.contentTitle, this.vastLoadTimeout, this.liveStreamPrefetchSeconds, this.companionSlots, this.extraParameters, this.settings, this.marketAppInfo, this.isTv, this.msParameter, this.isAdContainerAttachedToWindow, this.adContainerBounds, this.streamActivityMonitorId, this.rdid, this.idType, this.isLat, this.useQAStreamBaseUrl);
        }
    }

    @Override // com.google.ads.interactivemedia.v3.impl.data.k
    public String adsResponse() {
        return this.adsResponse;
    }

    @Override // com.google.ads.interactivemedia.v3.impl.data.k
    public String adTagUrl() {
        return this.adTagUrl;
    }

    @Override // com.google.ads.interactivemedia.v3.impl.data.k
    public String assetKey() {
        return this.assetKey;
    }

    @Override // com.google.ads.interactivemedia.v3.impl.data.k
    public String authToken() {
        return this.authToken;
    }

    @Override // com.google.ads.interactivemedia.v3.impl.data.k
    public String contentSourceId() {
        return this.contentSourceId;
    }

    @Override // com.google.ads.interactivemedia.v3.impl.data.k
    public String videoId() {
        return this.videoId;
    }

    @Override // com.google.ads.interactivemedia.v3.impl.data.k
    public String apiKey() {
        return this.apiKey;
    }

    @Override // com.google.ads.interactivemedia.v3.impl.data.k
    public String format() {
        return this.format;
    }

    @Override // com.google.ads.interactivemedia.v3.impl.data.k
    public Map<String, String> adTagParameters() {
        return this.adTagParameters;
    }

    @Override // com.google.ads.interactivemedia.v3.impl.data.k
    public String env() {
        return this.env;
    }

    @Override // com.google.ads.interactivemedia.v3.impl.data.k
    public String network() {
        return this.network;
    }

    @Override // com.google.ads.interactivemedia.v3.impl.data.k
    public gu.a videoPlayActivation() {
        return this.videoPlayActivation;
    }

    @Override // com.google.ads.interactivemedia.v3.impl.data.k
    public Float contentDuration() {
        return this.contentDuration;
    }

    @Override // com.google.ads.interactivemedia.v3.impl.data.k
    public List<String> contentKeywords() {
        return this.contentKeywords;
    }

    @Override // com.google.ads.interactivemedia.v3.impl.data.k
    public String contentTitle() {
        return this.contentTitle;
    }

    @Override // com.google.ads.interactivemedia.v3.impl.data.k
    public Float vastLoadTimeout() {
        return this.vastLoadTimeout;
    }

    @Override // com.google.ads.interactivemedia.v3.impl.data.k
    public Float liveStreamPrefetchSeconds() {
        return this.liveStreamPrefetchSeconds;
    }

    @Override // com.google.ads.interactivemedia.v3.impl.data.k
    public Map<String, String> companionSlots() {
        return this.companionSlots;
    }

    @Override // com.google.ads.interactivemedia.v3.impl.data.k
    public Map<String, String> extraParameters() {
        return this.extraParameters;
    }

    @Override // com.google.ads.interactivemedia.v3.impl.data.k
    public ImaSdkSettings settings() {
        return this.settings;
    }

    @Override // com.google.ads.interactivemedia.v3.impl.data.k
    public gp.b marketAppInfo() {
        return this.marketAppInfo;
    }

    @Override // com.google.ads.interactivemedia.v3.impl.data.k
    public Boolean isTv() {
        return this.isTv;
    }

    @Override // com.google.ads.interactivemedia.v3.impl.data.k
    public String msParameter() {
        return this.msParameter;
    }

    @Override // com.google.ads.interactivemedia.v3.impl.data.k
    public Boolean isAdContainerAttachedToWindow() {
        return this.isAdContainerAttachedToWindow;
    }

    @Override // com.google.ads.interactivemedia.v3.impl.data.k
    public com.google.ads.interactivemedia.v3.impl.data.a.AbstractC0071a adContainerBounds() {
        return this.adContainerBounds;
    }

    @Override // com.google.ads.interactivemedia.v3.impl.data.k
    public String streamActivityMonitorId() {
        return this.streamActivityMonitorId;
    }

    @Override // com.google.ads.interactivemedia.v3.impl.data.k
    public String rdid() {
        return this.rdid;
    }

    @Override // com.google.ads.interactivemedia.v3.impl.data.k
    public String idType() {
        return this.idType;
    }

    @Override // com.google.ads.interactivemedia.v3.impl.data.k
    public String isLat() {
        return this.isLat;
    }

    @Override // com.google.ads.interactivemedia.v3.impl.data.k
    public Boolean useQAStreamBaseUrl() {
        return this.useQAStreamBaseUrl;
    }

    public String toString() {
        String str = this.adsResponse;
        String str2 = this.adTagUrl;
        String str3 = this.assetKey;
        String str4 = this.authToken;
        String str5 = this.contentSourceId;
        String str6 = this.videoId;
        String str7 = this.apiKey;
        String str8 = this.format;
        String strValueOf = String.valueOf(this.adTagParameters);
        String str9 = this.env;
        String str10 = this.network;
        String strValueOf2 = String.valueOf(this.videoPlayActivation);
        String strValueOf3 = String.valueOf(this.contentDuration);
        String strValueOf4 = String.valueOf(this.contentKeywords);
        String str11 = this.contentTitle;
        String strValueOf5 = String.valueOf(this.vastLoadTimeout);
        String strValueOf6 = String.valueOf(this.liveStreamPrefetchSeconds);
        String strValueOf7 = String.valueOf(this.companionSlots);
        String strValueOf8 = String.valueOf(this.extraParameters);
        String strValueOf9 = String.valueOf(this.settings);
        String strValueOf10 = String.valueOf(this.marketAppInfo);
        String strValueOf11 = String.valueOf(this.isTv);
        String str12 = this.msParameter;
        String strValueOf12 = String.valueOf(this.isAdContainerAttachedToWindow);
        String strValueOf13 = String.valueOf(this.adContainerBounds);
        String str13 = this.streamActivityMonitorId;
        String str14 = this.rdid;
        String str15 = this.idType;
        String str16 = this.isLat;
        String strValueOf14 = String.valueOf(this.useQAStreamBaseUrl);
        return new StringBuilder(String.valueOf(str).length() + 467 + String.valueOf(str2).length() + String.valueOf(str3).length() + String.valueOf(str4).length() + String.valueOf(str5).length() + String.valueOf(str6).length() + String.valueOf(str7).length() + String.valueOf(str8).length() + String.valueOf(strValueOf).length() + String.valueOf(str9).length() + String.valueOf(str10).length() + String.valueOf(strValueOf2).length() + String.valueOf(strValueOf3).length() + String.valueOf(strValueOf4).length() + String.valueOf(str11).length() + String.valueOf(strValueOf5).length() + String.valueOf(strValueOf6).length() + String.valueOf(strValueOf7).length() + String.valueOf(strValueOf8).length() + String.valueOf(strValueOf9).length() + String.valueOf(strValueOf10).length() + String.valueOf(strValueOf11).length() + String.valueOf(str12).length() + String.valueOf(strValueOf12).length() + String.valueOf(strValueOf13).length() + String.valueOf(str13).length() + String.valueOf(str14).length() + String.valueOf(str15).length() + String.valueOf(str16).length() + String.valueOf(strValueOf14).length()).append("GsonAdsRequest{adsResponse=").append(str).append(", adTagUrl=").append(str2).append(", assetKey=").append(str3).append(", authToken=").append(str4).append(", contentSourceId=").append(str5).append(", videoId=").append(str6).append(", apiKey=").append(str7).append(", format=").append(str8).append(", adTagParameters=").append(strValueOf).append(", env=").append(str9).append(", network=").append(str10).append(", videoPlayActivation=").append(strValueOf2).append(", contentDuration=").append(strValueOf3).append(", contentKeywords=").append(strValueOf4).append(", contentTitle=").append(str11).append(", vastLoadTimeout=").append(strValueOf5).append(", liveStreamPrefetchSeconds=").append(strValueOf6).append(", companionSlots=").append(strValueOf7).append(", extraParameters=").append(strValueOf8).append(", settings=").append(strValueOf9).append(", marketAppInfo=").append(strValueOf10).append(", isTv=").append(strValueOf11).append(", msParameter=").append(str12).append(", isAdContainerAttachedToWindow=").append(strValueOf12).append(", adContainerBounds=").append(strValueOf13).append(", streamActivityMonitorId=").append(str13).append(", rdid=").append(str14).append(", idType=").append(str15).append(", isLat=").append(str16).append(", useQAStreamBaseUrl=").append(strValueOf14).append("}").toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof k)) {
            return false;
        }
        k kVar = (k) obj;
        if (this.adsResponse != null ? this.adsResponse.equals(kVar.adsResponse()) : kVar.adsResponse() == null) {
            if (this.adTagUrl != null ? this.adTagUrl.equals(kVar.adTagUrl()) : kVar.adTagUrl() == null) {
                if (this.assetKey != null ? this.assetKey.equals(kVar.assetKey()) : kVar.assetKey() == null) {
                    if (this.authToken != null ? this.authToken.equals(kVar.authToken()) : kVar.authToken() == null) {
                        if (this.contentSourceId != null ? this.contentSourceId.equals(kVar.contentSourceId()) : kVar.contentSourceId() == null) {
                            if (this.videoId != null ? this.videoId.equals(kVar.videoId()) : kVar.videoId() == null) {
                                if (this.apiKey != null ? this.apiKey.equals(kVar.apiKey()) : kVar.apiKey() == null) {
                                    if (this.format != null ? this.format.equals(kVar.format()) : kVar.format() == null) {
                                        if (this.adTagParameters != null ? this.adTagParameters.equals(kVar.adTagParameters()) : kVar.adTagParameters() == null) {
                                            if (this.env != null ? this.env.equals(kVar.env()) : kVar.env() == null) {
                                                if (this.network != null ? this.network.equals(kVar.network()) : kVar.network() == null) {
                                                    if (this.videoPlayActivation != null ? this.videoPlayActivation.equals(kVar.videoPlayActivation()) : kVar.videoPlayActivation() == null) {
                                                        if (this.contentDuration != null ? this.contentDuration.equals(kVar.contentDuration()) : kVar.contentDuration() == null) {
                                                            if (this.contentKeywords != null ? this.contentKeywords.equals(kVar.contentKeywords()) : kVar.contentKeywords() == null) {
                                                                if (this.contentTitle != null ? this.contentTitle.equals(kVar.contentTitle()) : kVar.contentTitle() == null) {
                                                                    if (this.vastLoadTimeout != null ? this.vastLoadTimeout.equals(kVar.vastLoadTimeout()) : kVar.vastLoadTimeout() == null) {
                                                                        if (this.liveStreamPrefetchSeconds != null ? this.liveStreamPrefetchSeconds.equals(kVar.liveStreamPrefetchSeconds()) : kVar.liveStreamPrefetchSeconds() == null) {
                                                                            if (this.companionSlots != null ? this.companionSlots.equals(kVar.companionSlots()) : kVar.companionSlots() == null) {
                                                                                if (this.extraParameters != null ? this.extraParameters.equals(kVar.extraParameters()) : kVar.extraParameters() == null) {
                                                                                    if (this.settings != null ? this.settings.equals(kVar.settings()) : kVar.settings() == null) {
                                                                                        if (this.marketAppInfo != null ? this.marketAppInfo.equals(kVar.marketAppInfo()) : kVar.marketAppInfo() == null) {
                                                                                            if (this.isTv != null ? this.isTv.equals(kVar.isTv()) : kVar.isTv() == null) {
                                                                                                if (this.msParameter != null ? this.msParameter.equals(kVar.msParameter()) : kVar.msParameter() == null) {
                                                                                                    if (this.isAdContainerAttachedToWindow != null ? this.isAdContainerAttachedToWindow.equals(kVar.isAdContainerAttachedToWindow()) : kVar.isAdContainerAttachedToWindow() == null) {
                                                                                                        if (this.adContainerBounds != null ? this.adContainerBounds.equals(kVar.adContainerBounds()) : kVar.adContainerBounds() == null) {
                                                                                                            if (this.streamActivityMonitorId != null ? this.streamActivityMonitorId.equals(kVar.streamActivityMonitorId()) : kVar.streamActivityMonitorId() == null) {
                                                                                                                if (this.rdid != null ? this.rdid.equals(kVar.rdid()) : kVar.rdid() == null) {
                                                                                                                    if (this.idType != null ? this.idType.equals(kVar.idType()) : kVar.idType() == null) {
                                                                                                                        if (this.isLat != null ? this.isLat.equals(kVar.isLat()) : kVar.isLat() == null) {
                                                                                                                            if (this.useQAStreamBaseUrl == null) {
                                                                                                                                if (kVar.useQAStreamBaseUrl() == null) {
                                                                                                                                    return true;
                                                                                                                                }
                                                                                                                            } else if (this.useQAStreamBaseUrl.equals(kVar.useQAStreamBaseUrl())) {
                                                                                                                                return true;
                                                                                                                            }
                                                                                                                        }
                                                                                                                    }
                                                                                                                }
                                                                                                            }
                                                                                                        }
                                                                                                    }
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    public int hashCode() {
        return (((this.isLat == null ? 0 : this.isLat.hashCode()) ^ (((this.idType == null ? 0 : this.idType.hashCode()) ^ (((this.rdid == null ? 0 : this.rdid.hashCode()) ^ (((this.streamActivityMonitorId == null ? 0 : this.streamActivityMonitorId.hashCode()) ^ (((this.adContainerBounds == null ? 0 : this.adContainerBounds.hashCode()) ^ (((this.isAdContainerAttachedToWindow == null ? 0 : this.isAdContainerAttachedToWindow.hashCode()) ^ (((this.msParameter == null ? 0 : this.msParameter.hashCode()) ^ (((this.isTv == null ? 0 : this.isTv.hashCode()) ^ (((this.marketAppInfo == null ? 0 : this.marketAppInfo.hashCode()) ^ (((this.settings == null ? 0 : this.settings.hashCode()) ^ (((this.extraParameters == null ? 0 : this.extraParameters.hashCode()) ^ (((this.companionSlots == null ? 0 : this.companionSlots.hashCode()) ^ (((this.liveStreamPrefetchSeconds == null ? 0 : this.liveStreamPrefetchSeconds.hashCode()) ^ (((this.vastLoadTimeout == null ? 0 : this.vastLoadTimeout.hashCode()) ^ (((this.contentTitle == null ? 0 : this.contentTitle.hashCode()) ^ (((this.contentKeywords == null ? 0 : this.contentKeywords.hashCode()) ^ (((this.contentDuration == null ? 0 : this.contentDuration.hashCode()) ^ (((this.videoPlayActivation == null ? 0 : this.videoPlayActivation.hashCode()) ^ (((this.network == null ? 0 : this.network.hashCode()) ^ (((this.env == null ? 0 : this.env.hashCode()) ^ (((this.adTagParameters == null ? 0 : this.adTagParameters.hashCode()) ^ (((this.format == null ? 0 : this.format.hashCode()) ^ (((this.apiKey == null ? 0 : this.apiKey.hashCode()) ^ (((this.videoId == null ? 0 : this.videoId.hashCode()) ^ (((this.contentSourceId == null ? 0 : this.contentSourceId.hashCode()) ^ (((this.authToken == null ? 0 : this.authToken.hashCode()) ^ (((this.assetKey == null ? 0 : this.assetKey.hashCode()) ^ (((this.adTagUrl == null ? 0 : this.adTagUrl.hashCode()) ^ (((this.adsResponse == null ? 0 : this.adsResponse.hashCode()) ^ 1000003) * 1000003)) * 1000003)) * 1000003)) * 1000003)) * 1000003)) * 1000003)) * 1000003)) * 1000003)) * 1000003)) * 1000003)) * 1000003)) * 1000003)) * 1000003)) * 1000003)) * 1000003)) * 1000003)) * 1000003)) * 1000003)) * 1000003)) * 1000003)) * 1000003)) * 1000003)) * 1000003)) * 1000003)) * 1000003)) * 1000003)) * 1000003)) * 1000003)) * 1000003) ^ (this.useQAStreamBaseUrl != null ? this.useQAStreamBaseUrl.hashCode() : 0);
    }
}
