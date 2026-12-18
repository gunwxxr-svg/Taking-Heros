package com.outfit7.ads.events;

import com.outfit7.ads.adapters.BaseAdapter;
import com.outfit7.ads.events.enums.O7EventParamType;
import com.outfit7.ads.events.enums.O7EventType;
import com.outfit7.ads.interfaces.O7EventLogger;
import com.outfit7.ads.interfaces.O7LoadStatus;
import com.outfit7.ads.selectors.AdapterSkipReason;
import com.outfit7.ads.utils.CarrierUtil;

/* JADX INFO: loaded from: classes4.dex */
public class InlineBannerEventHandler extends GameAdsBaseEventHandler {
    public InlineBannerEventHandler(O7EventLogger eventLogger) {
        super(eventLogger);
    }

    @Override // com.outfit7.ads.events.GameAdsBaseEventHandler, com.outfit7.ads.events.BaseEventHandler
    public void fetchCalled(BaseAdapter adapter) {
        logEvent(O7EventType.INLINE_REQUESTED, false, new O7EventParams().addParam(O7EventParamType.P1, CarrierUtil.getCarrier(adapter.getApplicationContext())).addParam(O7EventParamType.P2, adapter.getAdProviderBEIdentifier()).addParam(O7EventParamType.P4, "" + adapter.getGridIndex()), getEventLogger());
    }

    @Override // com.outfit7.ads.events.GameAdsBaseEventHandler, com.outfit7.ads.events.BaseEventHandler
    public void onAdLoadSuccessCalled(BaseAdapter adapter) {
        logEvent(O7EventType.INLINE_LOADED, false, new O7EventParams().addParam(O7EventParamType.P1, CarrierUtil.getCarrier(adapter.getApplicationContext())).addParam(O7EventParamType.P2, adapter.getAdProviderBEIdentifier()).addParam(O7EventParamType.P3, "" + adapter.getLoadTimeMs()).addParam(O7EventParamType.P4, "" + adapter.getGridIndex()), getEventLogger());
    }

    @Override // com.outfit7.ads.events.GameAdsBaseEventHandler, com.outfit7.ads.events.BaseEventHandler
    public void onAdLoadFailCalled(BaseAdapter adapter, O7LoadStatus failReason) {
        logEvent(O7EventType.INLINE_LOAD_FAIL, false, new O7EventParams().addParam(O7EventParamType.P1, CarrierUtil.getCarrier(adapter.getApplicationContext())).addParam(O7EventParamType.P2, adapter.getAdProviderBEIdentifier()).addParam(O7EventParamType.P3, "" + adapter.getLoadTimeMs()).addParam(O7EventParamType.P4, "" + adapter.getGridIndex()).addParam(O7EventParamType.P5, failReason), getEventLogger());
    }

    @Override // com.outfit7.ads.events.GameAdsBaseEventHandler, com.outfit7.ads.events.BaseEventHandler
    public void onAdClickCalled(BaseAdapter adapter) {
        logEvent(O7EventType.INLINE_CLICKED, false, new O7EventParams().addParam(O7EventParamType.P1, CarrierUtil.getCarrier(adapter.getApplicationContext())).addParam(O7EventParamType.P2, adapter.getAdProviderBEIdentifier()).addParam(O7EventParamType.P3, "" + adapter.getShowTimeMs()).addParam(O7EventParamType.P4, "" + adapter.getGridIndex()).addParam(O7EventParamType.P5, "" + adapter.getPlacementId()), getEventLogger());
    }

    @Override // com.outfit7.ads.events.GameAdsBaseEventHandler, com.outfit7.ads.events.BaseEventHandler
    public void onSkipped(BaseAdapter adapter, AdapterSkipReason reason) {
        logEvent(O7EventType.INLINE_REQUEST_SKIPPED, false, new O7EventParams().addParam(O7EventParamType.P1, CarrierUtil.getCarrier(adapter.getApplicationContext())).addParam(O7EventParamType.P2, adapter.getAdProviderBEIdentifier()).addParam(O7EventParamType.P4, "" + adapter.getGridIndex()).addParam(O7EventParamType.P5, "" + reason), getEventLogger());
    }

    @Override // com.outfit7.ads.events.GameAdsBaseEventHandler
    public void onAdShowFailCalled(BaseAdapter adapter, String reason) {
        logEvent(O7EventType.INLINE_SHOW_FAIL, false, new O7EventParams().addParam(O7EventParamType.P1, CarrierUtil.getCarrier(adapter.getApplicationContext())).addParam(O7EventParamType.P2, adapter.getAdProviderBEIdentifier()).addParam(O7EventParamType.P4, "" + adapter.getGridIndex()).addParam(O7EventParamType.P5, "" + reason), getEventLogger());
    }

    @Override // com.outfit7.ads.events.GameAdsBaseEventHandler, com.outfit7.ads.events.BaseEventHandler
    public void onAdShowSuccessCalled(BaseAdapter adapter) {
        logEvent(O7EventType.INLINE_SHOW_ADS, false, new O7EventParams().addParam(O7EventParamType.P1, CarrierUtil.getCarrier(adapter.getApplicationContext())).addParam(O7EventParamType.P2, adapter.getAdProviderBEIdentifier()).addParam(O7EventParamType.P3, "" + adapter.getStoredTimeMs()).addParam(O7EventParamType.P4, "" + adapter.getGridIndex()).addParam(O7EventParamType.P5, adapter.getPlacementId()), getEventLogger());
        logEvent(O7EventType.INLINE_SHOW_ADS_SHOW, false, new O7EventParams().addParam(O7EventParamType.P1, CarrierUtil.getCarrier(adapter.getApplicationContext())).addParam(O7EventParamType.P2, adapter.getAdProviderBEIdentifier()).addParam(O7EventParamType.P3, "" + adapter.getStoredTimeMs()).addParam(O7EventParamType.P4, "" + adapter.getGridIndex()).addParam(O7EventParamType.P5, adapter.getPlacementId()), getEventLogger());
    }

    @Override // com.outfit7.ads.events.GameAdsBaseEventHandler, com.outfit7.ads.events.BaseEventHandler
    public void onAdClosedCalled(BaseAdapter adapter, boolean isReward) {
        logEvent(O7EventType.INLINE_CLOSED, false, new O7EventParams().addParam(O7EventParamType.P1, CarrierUtil.getCarrier(adapter.getApplicationContext())).addParam(O7EventParamType.P2, adapter.getAdProviderBEIdentifier()).addParam(O7EventParamType.P3, "" + adapter.getShowTimeMs()).addParam(O7EventParamType.P4, "" + adapter.getGridIndex()), getEventLogger());
    }

    @Override // com.outfit7.ads.events.GameAdsBaseEventHandler, com.outfit7.ads.events.BaseEventHandler
    public void onWaterfallStarted() {
        logEvent(O7EventType.INLINE_WATERFALL_STARTED, false, new O7EventParams(), getEventLogger());
    }

    @Override // com.outfit7.ads.events.GameAdsBaseEventHandler
    public void onAdDiscardedCalled(BaseAdapter adapter, String discardReason) {
        logEvent(O7EventType.INLINE_DISCARD, false, new O7EventParams().addParam(O7EventParamType.P1, CarrierUtil.getCarrier(adapter.getApplicationContext())).addParam(O7EventParamType.P2, adapter.getAdProviderBEIdentifier()).addParam(O7EventParamType.P3, "" + adapter.getStoredTimeMs()).addParam(O7EventParamType.P4, "" + adapter.getGridIndex()).addParam(O7EventParamType.P5, discardReason), getEventLogger());
    }

    @Override // com.outfit7.ads.events.GameAdsBaseEventHandler
    public void onAdFetchStoppedCalled(BaseAdapter adapter, String stopedReason) {
        logEvent(O7EventType.INLINE_FETCH_STOPPED, false, new O7EventParams().addParam(O7EventParamType.P1, CarrierUtil.getCarrier(adapter.getApplicationContext())).addParam(O7EventParamType.P5, "" + stopedReason), getEventLogger());
    }
}
