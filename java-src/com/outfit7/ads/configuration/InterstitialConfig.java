package com.outfit7.ads.configuration;

import com.outfit7.funnetworks.AppleConstantsExtended;
import com.outfit7.funnetworks.util.NonObfuscatable;
import java.util.ArrayList;
import java.util.List;
import org.codehaus.jackson.annotate.JsonProperty;

/* JADX INFO: loaded from: classes.dex */
public class InterstitialConfig extends BaseConfig {
    public List<String> fullPageAdProviders = new ArrayList();
    public long adFullScreenTimespan = 300;
    public boolean dontShowFullPageAdsOnSlowConnection = true;

    @JsonProperty(AppleConstantsExtended.kEventSmsOpenedAd)
    public Ad ad = new Ad();

    public static class Ac implements NonObfuscatable {

        @JsonProperty("fIPSS")
        public int interstitialInitialSilenceSessions;

        @JsonProperty("fIPT")
        public int interstitialInitialSilenceTime;

        @JsonProperty("iPTs")
        public String[] interstitialPreloadTimeouts;

        @JsonProperty("iTs")
        public String[] interstitialTimeouts;

        @JsonProperty("iSTs")
        public ISTs[] transitions;
    }

    public static class Ad extends BaseConfig.Ad implements NonObfuscatable {
        public long maxInterstitialCachingTimeSeconds = 120;

        @JsonProperty("iLTS")
        public int interstitialLoadTimeoutSeconds = 15;

        @JsonProperty("aC")
        public Ac aC = new Ac();
    }

    public static class ISTs implements NonObfuscatable {

        @JsonProperty("f")
        public String from;

        @JsonProperty("t")
        public String to;
    }
}
