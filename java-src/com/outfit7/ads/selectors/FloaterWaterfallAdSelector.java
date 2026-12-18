package com.outfit7.ads.selectors;

import android.content.Context;
import android.os.Handler;
import com.outfit7.ads.configuration.FloaterConfig;
import com.outfit7.ads.events.BaseEventHandler;
import com.outfit7.ads.interfaces.O7AdType;
import com.outfit7.ads.utils.AgeGateInfo;

/* JADX INFO: loaded from: classes2.dex */
public class FloaterWaterfallAdSelector extends WaterfallAdSelector<FloaterConfig> {
    public FloaterWaterfallAdSelector(Handler uiHandler, Context context, AgeGateInfo ageGateInfo, BaseEventHandler eventHandler) {
        super(O7AdType.FLOATER, uiHandler, context, ageGateInfo, eventHandler);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.outfit7.ads.selectors.WaterfallAdSelector
    public long getTimeout(FloaterConfig config) {
        return 0L;
    }
}
