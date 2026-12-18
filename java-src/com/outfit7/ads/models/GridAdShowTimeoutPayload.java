package com.outfit7.ads.models;

import com.outfit7.funnetworks.AppleConstantsExtended;
import com.outfit7.funnetworks.util.NonObfuscatable;
import org.codehaus.jackson.annotate.JsonProperty;

/* JADX INFO: loaded from: classes.dex */
public class GridAdShowTimeoutPayload implements NonObfuscatable {

    @JsonProperty(AppleConstantsExtended.kEventSmsOpenedAd)
    public Ad ad = new Ad();

    public static class Ac {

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

    public static class Ad {

        @JsonProperty("aC")
        public Ac aC = new Ac();

        @JsonProperty("timeToWaitForAdToShowSeconds")
        public int timeToWaitForAdToShowSeconds;
    }

    public static class ISTs {

        @JsonProperty("f")
        public String from;

        @JsonProperty("t")
        public String to;
    }
}
