package com.outfit7.ads.selectors;

import android.content.Context;
import android.os.Handler;
import com.outfit7.ads.configuration.NativeAdsConfig;
import com.outfit7.ads.events.BaseEventHandler;
import com.outfit7.ads.interfaces.O7AdType;
import com.outfit7.ads.utils.AgeGateInfo;

/* JADX INFO: loaded from: classes4.dex */
public class NativeAdWaterfallAdSelector extends WaterfallAdSelector<NativeAdsConfig> {
    public NativeAdWaterfallAdSelector(Handler uiHandler, Context context, AgeGateInfo ageGateInfo, BaseEventHandler eventHandler) {
        super(O7AdType.NATIVE_AD, uiHandler, context, ageGateInfo, eventHandler);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.outfit7.ads.selectors.WaterfallAdSelector
    public long getTimeout(NativeAdsConfig config) {
        return config.ad.gameWallLoadTimeoutSeconds;
    }
}
