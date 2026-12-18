package com.avocarrot.sdk.banner.mediation;

import android.app.Activity;
import android.support.annotation.NonNull;
import android.support.annotation.UiThread;
import android.text.TextUtils;
import android.view.ViewGroup;
import com.avocarrot.sdk.mediation.AdRequestData;
import com.avocarrot.sdk.mediation.InvalidConfigurationException;
import com.avocarrot.sdk.mediation.MediationAdapterRegistry;
import com.avocarrot.sdk.mediation.MediationConfig;
import com.avocarrot.sdk.mediation.MediationLogger;
import com.ironsource.sdk.constants.Constants;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public final class BannerMediationAdapterRegistry {

    @NonNull
    private static final Set<MediationConfig> CONFIGS = null;

    @NonNull
    private static final List<String> NAMES = null;

    static {
        Logger.d("Avocarrot|SafeDK: Execution> Lcom/avocarrot/sdk/banner/mediation/BannerMediationAdapterRegistry;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.avocarrot")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.avocarrot", "Lcom/avocarrot/sdk/banner/mediation/BannerMediationAdapterRegistry;-><clinit>()V");
            safedk_BannerMediationAdapterRegistry_clinit_b294fec0d31f50266b91fbd1f78944d3();
            startTimeStats.stopMeasure("Lcom/avocarrot/sdk/banner/mediation/BannerMediationAdapterRegistry;-><clinit>()V");
        }
    }

    static void safedk_BannerMediationAdapterRegistry_clinit_b294fec0d31f50266b91fbd1f78944d3() {
        NAMES = Collections.unmodifiableList(Arrays.asList("com.avocarrot.sdk.mediation.admob.AdMobMediation", "com.avocarrot.sdk.mediation.admob.DoubleClickAdxMediation", "com.avocarrot.sdk.mediation.baidu.BaiduMediation", "com.avocarrot.sdk.mediation.facebook.FacebookMediation", "com.avocarrot.sdk.mediation.inlocomedia.InLocoMediaMediation", "com.avocarrot.sdk.mediation.mopub.MopubMediation"));
        CONFIGS = new HashSet(6);
        for (String name : NAMES) {
            try {
                MediationConfig mediationConfig = (MediationConfig) MediationAdapterRegistry.create(name, MediationConfig.class);
                CONFIGS.add(mediationConfig);
                MediationAdapterRegistry.add(mediationConfig);
            } catch (Exception e) {
            }
        }
    }

    private BannerMediationAdapterRegistry() {
    }

    @NonNull
    public static Set<String> getAvailableAdapters() {
        Set<String> availableNames = new HashSet<>(CONFIGS.size());
        for (MediationConfig mediationConfig : CONFIGS) {
            if (mediationConfig != null && mediationConfig.available()) {
                availableNames.add(mediationConfig.name());
            }
        }
        return Collections.unmodifiableSet(availableNames);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.avocarrot.sdk.mediation.InvalidConfigurationException */
    @UiThread
    @NonNull
    public static BannerMediationAdapter build(@NonNull String adNetworkId, @NonNull Activity activity, @NonNull ViewGroup viewGroup, @NonNull AdRequestData adRequestData, @NonNull BannerMediationListener listener, @NonNull MediationLogger logger) throws InvalidConfigurationException {
        MediationConfig config = MediationAdapterRegistry.get(adNetworkId);
        String className = config.getBannerAdapterBuilder();
        if (!config.available() || TextUtils.isEmpty(className)) {
            throw new InvalidConfigurationException("[BannerAd] not supported on [" + adNetworkId + Constants.RequestParameters.RIGHT_BRACKETS);
        }
        try {
            BannerMediationAdapterBuilder builder = (BannerMediationAdapterBuilder) MediationAdapterRegistry.create(className, BannerMediationAdapterBuilder.class);
            return builder.build(activity, viewGroup, config, adRequestData, listener, logger);
        } catch (Exception e) {
            throw new InvalidConfigurationException("[BannerAd] not supported on [" + adNetworkId + Constants.RequestParameters.RIGHT_BRACKETS);
        }
    }
}
