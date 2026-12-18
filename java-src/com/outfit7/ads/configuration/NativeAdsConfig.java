package com.outfit7.ads.configuration;

import java.util.ArrayList;
import java.util.List;
import org.codehaus.jackson.annotate.JsonProperty;

/* JADX INFO: loaded from: classes.dex */
public class NativeAdsConfig extends BaseConfig {

    @JsonProperty("gWAPs")
    public List<String> gameWallNativeAdProviderList = new ArrayList();
    public Ad ad = new Ad();

    public static class Ad {

        @JsonProperty("gWLTS")
        public int gameWallLoadTimeoutSeconds = 15;
    }
}
