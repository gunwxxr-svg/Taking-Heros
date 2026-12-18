package com.outfit7.ads.selectors;

import android.content.Context;
import android.os.Handler;
import com.outfit7.ads.configuration.InterstitialConfig;
import com.outfit7.ads.events.BaseEventHandler;
import com.outfit7.ads.interfaces.O7AdType;
import com.outfit7.ads.utils.AgeGateInfo;

/* JADX INFO: loaded from: classes3.dex */
public class NonRewardedWaterfallAdSelector extends WaterfallAdSelector<InterstitialConfig> {
    public NonRewardedWaterfallAdSelector(Handler uiHandler, Context context, AgeGateInfo ageGateInfo, BaseEventHandler eventHandler) {
        super(O7AdType.INTERSTITIAL, uiHandler, context, ageGateInfo, eventHandler);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.outfit7.ads.selectors.WaterfallAdSelector
    public long getTimeout(InterstitialConfig config) {
        return config.ad.interstitialLoadTimeoutSeconds;
    }
}
