package com.outfit7.ads.configuration;

import com.outfit7.funnetworks.util.NonObfuscatable;
import java.util.ArrayList;
import java.util.List;
import org.codehaus.jackson.annotate.JsonProperty;

/* JADX INFO: loaded from: classes.dex */
public class InlineBannerConfig extends BaseConfig {

    @JsonProperty("ilAPs")
    public List<String> inlineBannerAdProviderList = new ArrayList();
    public Ad ad = new Ad();

    public static class Ad extends BaseConfig.Ad implements NonObfuscatable {

        @JsonProperty("bLTS")
        public int bannerLoadTimeSecond = 15;
    }
}
