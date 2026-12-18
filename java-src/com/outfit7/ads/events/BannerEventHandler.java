package com.outfit7.ads.events;

import com.outfit7.ads.adapters.BannerAdapter;
import com.outfit7.ads.adapters.BaseAdapter;
import com.outfit7.ads.events.enums.O7EventParamType;
import com.outfit7.ads.events.enums.O7EventType;
import com.outfit7.ads.interfaces.O7EventLogger;
import com.outfit7.ads.interfaces.O7LoadStatus;
import com.outfit7.ads.selectors.AdapterSkipReason;
import com.outfit7.ads.utils.CarrierUtil;

/* JADX INFO: loaded from: classes3.dex */
public class BannerEventHandler extends BaseEventHandler {
    public BannerEventHandler(O7EventLogger eventLogger) {
        super(eventLogger);
    }

    @Override // com.outfit7.ads.events.BaseEventHandler
    public void fetchCalled(BaseAdapter adapter) {
        logEvent(O7EventType.BANNER_REQUESTED_ADS_DEVEL, false, new O7EventParams().addParam(O7EventParamType.P1, CarrierUtil.getCarrier(adapter.getApplicationContext())).addParam(O7EventParamType.P2, adapter.getAdProviderBEIdentifier()).addParam(O7EventParamType.P4, "" + adapter.getGridIndex()), getEventLogger());
    }

    @Override // com.outfit7.ads.events.BaseEventHandler
    public void showCalled(BaseAdapter adapter) {
        logEvent(O7EventType.BANNER, false, new O7EventParams().addParam(O7EventParamType.RES, "" + adapter.getLoadTimeMs()).addParam(O7EventParamType.P1, O7LoadStatus.OK.toString()).addParam(O7EventParamType.P2, adapter.getAdProviderBEIdentifier()).addParam(O7EventParamType.P3, "" + adapter.getGridIndex()).addParam(O7EventParamType.P5, CarrierUtil.getCarrier(adapter.getApplicationContext())), getEventLogger());
        logEvent(O7EventType.BANNER_ADS_SHOW, true, new O7EventParams().addParam(O7EventParamType.RES, "" + adapter.getLoadTimeMs()).addParam(O7EventParamType.P1, O7LoadStatus.OK.toString()).addParam(O7EventParamType.P2, adapter.getAdProviderBEIdentifier()).addParam(O7EventParamType.P3, "" + adapter.getGridIndex()).addParam(O7EventParamType.P5, CarrierUtil.getCarrier(adapter.getApplicationContext())), getEventLogger());
        logEvent(O7EventType.BANNER_SHOWN_ADS_DEVEL, false, new O7EventParams().addParam(O7EventParamType.P1, CarrierUtil.getCarrier(adapter.getApplicationContext())).addParam(O7EventParamType.P2, adapter.getAdProviderBEIdentifier()).addParam(O7EventParamType.P4, "" + adapter.getGridIndex()), getEventLogger());
        logEvent(O7EventType.BANNER_SHOWN_ADS_DEVEL_SHOW, false, new O7EventParams().addParam(O7EventParamType.P1, CarrierUtil.getCarrier(adapter.getApplicationContext())).addParam(O7EventParamType.P2, adapter.getAdProviderBEIdentifier()).addParam(O7EventParamType.P4, "" + adapter.getGridIndex()), getEventLogger());
    }

    @Override // com.outfit7.ads.events.BaseEventHandler
    public void timeoutCalled(BaseAdapter adapter) {
        logEvent(O7EventType.BANNER, false, new O7EventParams().addParam(O7EventParamType.RES, "" + adapter.getLoadTimeMs()).addParam(O7EventParamType.P1, O7LoadStatus.BANNER_TIMEOUT.toString()).addParam(O7EventParamType.P2, adapter.getAdProviderBEIdentifier()).addParam(O7EventParamType.P3, "" + adapter.getGridIndex()).addParam(O7EventParamType.P5, CarrierUtil.getCarrier(adapter.getApplicationContext())), getEventLogger());
        logEvent(O7EventType.BANNER_LOAD_FAILED_ADS_DEVEL, false, new O7EventParams().addParam(O7EventParamType.P1, CarrierUtil.getCarrier(adapter.getApplicationContext())).addParam(O7EventParamType.P2, adapter.getAdProviderBEIdentifier()).addParam(O7EventParamType.P3, "" + adapter.getLoadTimeMs()).addParam(O7EventParamType.P4, "" + adapter.getGridIndex()).addParam(O7EventParamType.P5, O7LoadStatus.TIMEOUT), getEventLogger());
    }

    @Override // com.outfit7.ads.events.BaseEventHandler
    public void onAdLoadSuccessCalled(BaseAdapter adapter) {
        logEvent(O7EventType.BANNER_LOADED_ADS_DEVEL, false, new O7EventParams().addParam(O7EventParamType.P1, CarrierUtil.getCarrier(adapter.getApplicationContext())).addParam(O7EventParamType.P2, adapter.getAdProviderBEIdentifier()).addParam(O7EventParamType.P3, "" + adapter.getLoadTimeMs()).addParam(O7EventParamType.P4, "" + adapter.getGridIndex()), getEventLogger());
    }

    @Override // com.outfit7.ads.events.BaseEventHandler
    public void onAdLoadFailCalled(BaseAdapter adapter, O7LoadStatus failReason) {
        logEvent(O7EventType.BANNER, false, new O7EventParams().addParam(O7EventParamType.RES, "" + adapter.getLoadTimeMs()).addParam(O7EventParamType.P1, getBannerFailReason(failReason)).addParam(O7EventParamType.P2, adapter.getAdProviderBEIdentifier()).addParam(O7EventParamType.P3, "" + adapter.getGridIndex()).addParam(O7EventParamType.P5, CarrierUtil.getCarrier(adapter.getApplicationContext())), getEventLogger());
        logEvent(O7EventType.BANNER_LOAD_FAILED_ADS_DEVEL, false, new O7EventParams().addParam(O7EventParamType.P1, CarrierUtil.getCarrier(adapter.getApplicationContext())).addParam(O7EventParamType.P2, adapter.getAdProviderBEIdentifier()).addParam(O7EventParamType.P3, "" + adapter.getLoadTimeMs()).addParam(O7EventParamType.P4, "" + adapter.getGridIndex()).addParam(O7EventParamType.P5, failReason), getEventLogger());
    }

    @Override // com.outfit7.ads.events.BaseEventHandler
    public void onAdShowSuccessCalled(BaseAdapter adapter) {
    }

    @Override // com.outfit7.ads.events.BaseEventHandler
    public void onAdShowFailCalled(BaseAdapter adapter) {
    }

    @Override // com.outfit7.ads.events.BaseEventHandler
    public void onAdClickCalled(BaseAdapter adapter) {
        logEvent(O7EventType.BANNER_CLICKED_ADS_DEVEL, false, new O7EventParams().addParam(O7EventParamType.P1, CarrierUtil.getCarrier(adapter.getApplicationContext())).addParam(O7EventParamType.P2, adapter.getAdProviderBEIdentifier()).addParam(O7EventParamType.P3, "" + adapter.getLoadTimeMs()).addParam(O7EventParamType.P4, "" + adapter.getGridIndex()), getEventLogger());
    }

    @Override // com.outfit7.ads.events.BaseEventHandler
    public void onAdClosedCalled(BaseAdapter adapter, boolean isReward) {
    }

    @Override // com.outfit7.ads.events.BaseEventHandler
    public void onVpaidFailedCalled(BaseAdapter adapter) {
    }

    @Override // com.outfit7.ads.events.BaseEventHandler
    public void onWaterfallStarted() {
        logEvent(O7EventType.BANNER_WATERFALL_STARTED, false, new O7EventParams(), getEventLogger());
        logEvent(O7EventType.BANNER_WATERFALL_STARTED_ADS_DEVEL, false, new O7EventParams(), getEventLogger());
    }

    @Override // com.outfit7.ads.events.BaseEventHandler
    public void onSkipped(BaseAdapter adapter, AdapterSkipReason reason) {
        logEvent(O7EventType.BANNER_REQUEST_SKIPPED, false, new O7EventParams().addParam(O7EventParamType.P1, CarrierUtil.getCarrier(adapter.getApplicationContext())).addParam(O7EventParamType.P2, adapter.getAdProviderBEIdentifier()).addParam(O7EventParamType.P4, "" + adapter.getGridIndex()).addParam(O7EventParamType.P5, reason.toString()), getEventLogger());
    }

    public void onBannerHidden(BannerAdapter adapter, String jsonArray) {
        logEvent(O7EventType.BANNER_ADS_HIDDEN, false, new O7EventParams().addParam(O7EventParamType.P2, adapter.getAdProviderBEIdentifier()).addParam(O7EventParamType.P3, adapter.getShownTime() + "").addParam(O7EventParamType.DATA, jsonArray), getEventLogger());
    }

    public void onBannerDisplayed(BannerAdapter adapter) {
        logEvent(O7EventType.BANNER_ADS_DISPLAYED, false, new O7EventParams().addParam(O7EventParamType.P2, adapter.getAdProviderBEIdentifier()).addParam(O7EventParamType.P3, adapter.getShownTime() + ""), getEventLogger());
    }

    private O7LoadStatus getBannerFailReason(O7LoadStatus failReason) {
        switch (failReason) {
            case NO_FILL:
                return O7LoadStatus.BANNER_NO_FILL;
            case TIMEOUT:
                return O7LoadStatus.BANNER_TIMEOUT;
            default:
                return O7LoadStatus.BANNER_OTHER;
        }
    }
}
