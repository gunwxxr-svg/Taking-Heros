package com.outfit7.ads.configuration;

import android.content.Context;
import android.support.annotation.Nullable;
import com.outfit7.funnetworks.grid.GridManager;
import com.outfit7.funnetworks.util.Logger;
import com.outfit7.funnetworks.util.Util;
import java.io.IOException;

/* JADX INFO: loaded from: classes4.dex */
public class ConfigurationParser {
    private static final String TAG = Logger.createTag(ConfigurationParser.class);
    private final Context mApplicationContext;

    public ConfigurationParser(Context applicationContext) {
        this.mApplicationContext = applicationContext;
    }

    @Nullable
    public <T extends BaseConfig> T getConfig(Class<T> cls) {
        T t = null;
        try {
            t = (T) ((BaseConfig) Util.JSONToObjNoJsonProcessingException(this.mApplicationContext, GridManager.FILE_JSON_RESPONSE, cls));
            PeriodicAdsConfig periodicAdsConfig = (PeriodicAdsConfig) com.outfit7.ads.utils.Util.usePeriodicAdsOverGridAds(this.mApplicationContext, PeriodicAdsConfig.class);
            if (periodicAdsConfig != null) {
                t.ip = periodicAdsConfig.ip;
                if (BannerConfig.class == cls) {
                    ((BannerConfig) t).adProviderPriority = periodicAdsConfig.adProviderPriority;
                } else if (InterstitialConfig.class == cls) {
                    ((InterstitialConfig) t).fullPageAdProviders = periodicAdsConfig.fullPageAdProviders;
                } else if (ClipConfig.class == cls) {
                    ((ClipConfig) t).adRewardsProviders = periodicAdsConfig.adRewardsProviders;
                }
            }
        } catch (IOException e) {
            Logger.error(TAG, "Error occurred whilst trying to get grid JSON", (Throwable) e);
            e.printStackTrace();
        }
        return t;
    }
}
