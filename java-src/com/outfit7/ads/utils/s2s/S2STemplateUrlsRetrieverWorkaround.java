package com.outfit7.ads.utils.s2s;

import com.outfit7.ads.configuration.BannerConfig;
import com.outfit7.ads.configuration.BaseConfig;
import com.outfit7.ads.configuration.ClipConfig;
import com.outfit7.ads.configuration.InterstitialConfig;
import com.outfit7.ads.interfaces.O7AdType;
import com.outfit7.ads.utils.Workaround;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@Workaround
public class S2STemplateUrlsRetrieverWorkaround {
    public static List<String> getTemplateNames(BaseConfig config, O7AdType adType) {
        switch (adType) {
            case BANNER:
                return new ArrayList(((BannerConfig) config).ad.s2sTemplateURLs);
            case INTERSTITIAL:
                return new ArrayList(((InterstitialConfig) config).ad.s2sTemplateURLs);
            case REWARDED:
                return new ArrayList(((ClipConfig) config).ad.s2sTemplateURLs);
            default:
                return null;
        }
    }
}
