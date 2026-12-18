package com.outfit7.ads.selectors;

import android.content.Context;
import android.os.Handler;
import com.outfit7.ads.configuration.BannerConfig;
import com.outfit7.ads.events.BaseEventHandler;
import com.outfit7.ads.interfaces.O7AdType;
import com.outfit7.ads.utils.AgeGateInfo;

/* JADX INFO: loaded from: classes3.dex */
public class BannerWaterfallAdSelector extends WaterfallAdSelector<BannerConfig> {
    public BannerWaterfallAdSelector(Handler uiHandler, Context context, AgeGateInfo ageGateInfo, BaseEventHandler eventHandler) {
        super(O7AdType.BANNER, uiHandler, context, ageGateInfo, eventHandler);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.outfit7.ads.selectors.WaterfallAdSelector
    public long getTimeout(BannerConfig config) {
        return config.ad.bannerLoadTimeoutSeconds;
    }
}
