package com.avocarrot.sdk.nativead.mediation;

import android.content.Context;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.support.annotation.UiThread;
import android.text.TextUtils;
import com.avocarrot.sdk.mediation.AdRequestData;
import com.avocarrot.sdk.mediation.InvalidConfigurationException;
import com.avocarrot.sdk.mediation.MediationAdapterRegistry;
import com.avocarrot.sdk.mediation.MediationConfig;
import com.avocarrot.sdk.mediation.MediationLogger;
import com.avocarrot.sdk.nativead.NativeAdConfig;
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
public final class NativeMediationAdapterRegistry {
    public static final int ADMOB_APP_INSTALL_NATIVE_UNIQUE_ID = 1;
    public static final int ADMOB_CONTENT_NATIVE_UNIQUE_ID = 2;
    public static final int APPLOVIN_NATIVE_UNIQUE_ID = 4;
    public static final int AVOCARROT_NATIVE_UNIQUE_ID = 3;
    public static final int BAIDU_NATIVE_UNIQUE_ID = 5;

    @NonNull
    private static final Set<MediationConfig> CONFIGS = null;
    public static final int FACEBOOK_NATIVE_UNIQUE_ID = 6;
    public static final int INLOCO_NATIVE_UNIQUE_ID = 8;
    public static final int MOPUB_NATIVE_UNIQUE_ID = 7;

    @NonNull
    private static final List<String> NAMES = null;
    public static final int NATIVE_ADAPTERS_NUMBER = 9;
    public static final int NATIVE_EXPRESS_NATIVE_UNIQUE_ID = 9;

    static {
        Logger.d("Avocarrot|SafeDK: Execution> Lcom/avocarrot/sdk/nativead/mediation/NativeMediationAdapterRegistry;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.avocarrot")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.avocarrot", "Lcom/avocarrot/sdk/nativead/mediation/NativeMediationAdapterRegistry;-><clinit>()V");
            safedk_NativeMediationAdapterRegistry_clinit_eb309e06be87cc4d5b0fda10f84508c4();
            startTimeStats.stopMeasure("Lcom/avocarrot/sdk/nativead/mediation/NativeMediationAdapterRegistry;-><clinit>()V");
        }
    }

    static void safedk_NativeMediationAdapterRegistry_clinit_eb309e06be87cc4d5b0fda10f84508c4() {
        NAMES = Collections.unmodifiableList(Arrays.asList("com.avocarrot.sdk.mediation.admob.AdMobMediation", "com.avocarrot.sdk.mediation.applovin.ApplovinMediation", "com.avocarrot.sdk.mediation.baidu.BaiduMediation", "com.avocarrot.sdk.mediation.admob.DoubleClickAdxMediation", "com.avocarrot.sdk.mediation.facebook.FacebookMediation", "com.avocarrot.sdk.mediation.inlocomedia.InLocoMediaMediation", "com.avocarrot.sdk.mediation.mopub.MopubMediation", "com.avocarrot.sdk.mediation.admob.NativeExpressMediation"));
        CONFIGS = new HashSet(8);
        for (String name : NAMES) {
            try {
                MediationConfig mediationConfig = (MediationConfig) MediationAdapterRegistry.create(name, MediationConfig.class);
                CONFIGS.add(mediationConfig);
                MediationAdapterRegistry.add(mediationConfig);
            } catch (Exception e) {
            }
        }
    }

    private NativeMediationAdapterRegistry() {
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
    public static NativeMediationAdapter build(@NonNull String adNetworkId, @NonNull Context context, @NonNull AdRequestData adRequestData, boolean videoAllowed, @NonNull NativeMediationListener listener, @NonNull MediationLogger logger, @Nullable NativeAdConfig nativeAdConfig) throws InvalidConfigurationException {
        MediationConfig config = MediationAdapterRegistry.get(adNetworkId);
        String className = config.getNativeAdapterBuilder();
        if (!config.available() || TextUtils.isEmpty(className)) {
            throw new InvalidConfigurationException("[NativeAd] not supported on [" + adNetworkId + Constants.RequestParameters.RIGHT_BRACKETS);
        }
        try {
            NativeMediationAdapterBuilder builder = (NativeMediationAdapterBuilder) MediationAdapterRegistry.create(className, NativeMediationAdapterBuilder.class);
            return builder.build(context, adNetworkId, config, adRequestData, videoAllowed, listener, logger, nativeAdConfig);
        } catch (Exception e) {
            throw new InvalidConfigurationException("[NativeAd] not supported on [" + adNetworkId + Constants.RequestParameters.RIGHT_BRACKETS);
        }
    }
}
