package com.outfit7.ads.events;

import com.outfit7.ads.adapters.BaseAdapter;
import com.outfit7.ads.events.enums.O7EventParamType;
import com.outfit7.ads.events.enums.O7EventType;
import com.outfit7.ads.interfaces.O7EventLogger;
import com.outfit7.ads.interfaces.O7LoadStatus;
import com.outfit7.ads.selectors.AdapterSkipReason;
import com.outfit7.ads.utils.CarrierUtil;

/* JADX INFO: loaded from: classes2.dex */
public class NonRewardedEventHandler extends BaseEventHandler {
    public NonRewardedEventHandler(O7EventLogger eventLogger) {
        super(eventLogger);
    }

    @Override // com.outfit7.ads.events.BaseEventHandler
    public void fetchCalled(BaseAdapter adapter) {
        logEvent(O7EventType.INTERSTITIAL_REQUESTED, false, new O7EventParams().addParam(O7EventParamType.P1, CarrierUtil.getCarrier(adapter.getApplicationContext())).addParam(O7EventParamType.P2, adapter.getAdProviderBEIdentifier()).addParam(O7EventParamType.P4, "" + adapter.getGridIndex()), getEventLogger());
    }

    @Override // com.outfit7.ads.events.BaseEventHandler
    public void showCalled(BaseAdapter adapter) {
    }

    @Override // com.outfit7.ads.events.BaseEventHandler
    public void timeoutCalled(BaseAdapter adapter) {
        logEvent(O7EventType.INTERSTITIAL_LOAD_FAILED, false, new O7EventParams().addParam(O7EventParamType.P1, CarrierUtil.getCarrier(adapter.getApplicationContext())).addParam(O7EventParamType.P2, adapter.getAdProviderBEIdentifier()).addParam(O7EventParamType.P3, "" + adapter.getLoadTimeMs()).addParam(O7EventParamType.P4, "" + adapter.getGridIndex()).addParam(O7EventParamType.P5, O7LoadStatus.TIMEOUT.toString()), getEventLogger());
    }

    @Override // com.outfit7.ads.events.BaseEventHandler
    public void onAdLoadSuccessCalled(BaseAdapter adapter) {
        logEvent(O7EventType.INTERSTITIAL_LOADED, false, new O7EventParams().addParam(O7EventParamType.P1, CarrierUtil.getCarrier(adapter.getApplicationContext())).addParam(O7EventParamType.P2, adapter.getAdProviderBEIdentifier()).addParam(O7EventParamType.P3, "" + adapter.getLoadTimeMs()).addParam(O7EventParamType.P4, "" + adapter.getGridIndex()), getEventLogger());
    }

    @Override // com.outfit7.ads.events.BaseEventHandler
    public void onAdLoadFailCalled(BaseAdapter adapter, O7LoadStatus failReason) {
        logEvent(O7EventType.INTERSTITIAL_LOAD_FAILED, false, new O7EventParams().addParam(O7EventParamType.P1, CarrierUtil.getCarrier(adapter.getApplicationContext())).addParam(O7EventParamType.P2, adapter.getAdProviderBEIdentifier()).addParam(O7EventParamType.P3, "" + adapter.getLoadTimeMs()).addParam(O7EventParamType.P4, "" + adapter.getGridIndex()).addParam(O7EventParamType.P5, failReason), getEventLogger());
    }

    @Override // com.outfit7.ads.events.BaseEventHandler
    public void onAdShowSuccessCalled(BaseAdapter adapter) {
        logEvent(O7EventType.INTERSTITIAL_SHOWN, false, new O7EventParams().addParam(O7EventParamType.P1, CarrierUtil.getCarrier(adapter.getApplicationContext())).addParam(O7EventParamType.P2, adapter.getAdProviderBEIdentifier()).addParam(O7EventParamType.P4, "" + adapter.getGridIndex()).addParam(O7EventParamType.P5, adapter.getPlacementId()), getEventLogger());
        logEvent(O7EventType.INTERSTITIAL_SHOWN_ADS_SHOW, true, new O7EventParams().addParam(O7EventParamType.P1, CarrierUtil.getCarrier(adapter.getApplicationContext())).addParam(O7EventParamType.P2, adapter.getAdProviderBEIdentifier()).addParam(O7EventParamType.P4, "" + adapter.getGridIndex()).addParam(O7EventParamType.P5, adapter.getPlacementId()), getEventLogger());
    }

    @Override // com.outfit7.ads.events.BaseEventHandler
    public void onAdShowFailCalled(BaseAdapter adapter) {
        logEvent(O7EventType.INTERSTITIAL_SHOW_FAILED, false, new O7EventParams().addParam(O7EventParamType.P1, CarrierUtil.getCarrier(adapter.getApplicationContext())).addParam(O7EventParamType.P2, adapter.getAdProviderBEIdentifier()).addParam(O7EventParamType.P4, "" + adapter.getGridIndex()), getEventLogger());
        logEvent(O7EventType.INTERSTITIAL_FAILED, false, new O7EventParams().addParam(O7EventParamType.P1, CarrierUtil.getCarrier(adapter.getApplicationContext())).addParam(O7EventParamType.P2, adapter.getAdProviderBEIdentifier()).addParam(O7EventParamType.P4, "" + adapter.getGridIndex()), getEventLogger());
    }

    @Override // com.outfit7.ads.events.BaseEventHandler
    public void onAdClickCalled(BaseAdapter adapter) {
        logEvent(O7EventType.INTERSTITIAL_CLICKED, false, new O7EventParams().addParam(O7EventParamType.P1, CarrierUtil.getCarrier(adapter.getApplicationContext())).addParam(O7EventParamType.P2, adapter.getAdProviderBEIdentifier()).addParam(O7EventParamType.P3, "" + adapter.getShowTimeMs()).addParam(O7EventParamType.P4, "" + adapter.getGridIndex()), getEventLogger());
    }

    @Override // com.outfit7.ads.events.BaseEventHandler
    public void onAdClosedCalled(BaseAdapter adapter, boolean isReward) {
        logEvent(O7EventType.INTERSTITIAL_CLOSED, false, new O7EventParams().addParam(O7EventParamType.P1, CarrierUtil.getCarrier(adapter.getApplicationContext())).addParam(O7EventParamType.P2, adapter.getAdProviderBEIdentifier()).addParam(O7EventParamType.P3, "" + adapter.getShowTimeMs()).addParam(O7EventParamType.P4, "" + adapter.getGridIndex()), getEventLogger());
    }

    @Override // com.outfit7.ads.events.BaseEventHandler
    public void onVpaidFailedCalled(BaseAdapter adapter) {
    }

    @Override // com.outfit7.ads.events.BaseEventHandler
    public void onWaterfallStarted() {
        logEvent(O7EventType.INTERSTITIAL_WATERFALL_STARTED, false, new O7EventParams(), getEventLogger());
    }

    @Override // com.outfit7.ads.events.BaseEventHandler
    public void onSkipped(BaseAdapter adapter, AdapterSkipReason reason) {
        logEvent(O7EventType.INTERSTITIAL_REQUEST_SKIPPED, false, new O7EventParams().addParam(O7EventParamType.P1, CarrierUtil.getCarrier(adapter.getApplicationContext())).addParam(O7EventParamType.P2, adapter.getAdProviderBEIdentifier()).addParam(O7EventParamType.P4, "" + adapter.getGridIndex()).addParam(O7EventParamType.P5, reason.toString()), getEventLogger());
    }
}
