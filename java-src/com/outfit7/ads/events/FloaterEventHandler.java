package com.outfit7.ads.events;

import com.outfit7.ads.adapters.BaseAdapter;
import com.outfit7.ads.adapters.FloaterAdapter;
import com.outfit7.ads.events.enums.O7EventParamType;
import com.outfit7.ads.events.enums.O7EventType;
import com.outfit7.ads.interfaces.O7EventLogger;
import com.outfit7.ads.interfaces.O7LoadStatus;
import com.outfit7.ads.selectors.AdapterSkipReason;
import com.outfit7.ads.utils.CarrierUtil;

/* JADX INFO: loaded from: classes.dex */
public class FloaterEventHandler extends BaseEventHandler {
    public FloaterEventHandler(O7EventLogger eventLogger) {
        super(eventLogger);
    }

    @Override // com.outfit7.ads.events.BaseEventHandler
    public void fetchCalled(BaseAdapter adapter) {
        logEvent(O7EventType.FLOATER_REQUESTED, false, new O7EventParams().addParam(O7EventParamType.P1, CarrierUtil.getCarrier(adapter.getApplicationContext())).addParam(O7EventParamType.P2, adapter.getAdProviderBEIdentifier()).addParam(O7EventParamType.P4, "" + adapter.getGridIndex()), getEventLogger());
    }

    public void inContextAdRequest(String countryCode, String position) {
        logEvent(O7EventType.FLOATER_IN_CONTEXT_REQUEST, false, new O7EventParams().addParam(O7EventParamType.P1, countryCode).addParam(O7EventParamType.P2, position), getEventLogger());
    }

    @Override // com.outfit7.ads.events.BaseEventHandler
    public void showCalled(BaseAdapter adapter) {
    }

    @Override // com.outfit7.ads.events.BaseEventHandler
    public void timeoutCalled(BaseAdapter adapter) {
        logEvent(O7EventType.FLOATER_LOAD_FAILED, false, new O7EventParams().addParam(O7EventParamType.P1, CarrierUtil.getCarrier(adapter.getApplicationContext())).addParam(O7EventParamType.P2, adapter.getAdProviderBEIdentifier()).addParam(O7EventParamType.P3, "" + (System.currentTimeMillis() - ((FloaterAdapter) adapter).getLoadStartedTime())).addParam(O7EventParamType.P4, "" + adapter.getGridIndex()).addParam(O7EventParamType.P5, O7LoadStatus.TIMEOUT), getEventLogger());
    }

    @Override // com.outfit7.ads.events.BaseEventHandler
    public void onAdLoadSuccessCalled(BaseAdapter adapter) {
        logEvent(O7EventType.FLOATER_LOADED, false, new O7EventParams().addParam(O7EventParamType.P1, CarrierUtil.getCarrier(adapter.getApplicationContext())).addParam(O7EventParamType.P2, adapter.getAdProviderBEIdentifier()).addParam(O7EventParamType.P3, "" + (System.currentTimeMillis() - ((FloaterAdapter) adapter).getLoadStartedTime())).addParam(O7EventParamType.P4, "" + adapter.getGridIndex()), getEventLogger());
    }

    @Override // com.outfit7.ads.events.BaseEventHandler
    public void onAdLoadFailCalled(BaseAdapter adapter, O7LoadStatus failReason) {
        logEvent(O7EventType.FLOATER_LOAD_FAILED, false, new O7EventParams().addParam(O7EventParamType.P1, CarrierUtil.getCarrier(adapter.getApplicationContext())).addParam(O7EventParamType.P2, adapter.getAdProviderBEIdentifier()).addParam(O7EventParamType.P3, "" + (System.currentTimeMillis() - ((FloaterAdapter) adapter).getLoadStartedTime())).addParam(O7EventParamType.P4, "" + adapter.getGridIndex()).addParam(O7EventParamType.P5, failReason), getEventLogger());
    }

    @Override // com.outfit7.ads.events.BaseEventHandler
    public void onAdShowSuccessCalled(BaseAdapter adapter) {
        logEvent(O7EventType.FLOATER_SHOWN, false, new O7EventParams().addParam(O7EventParamType.P1, CarrierUtil.getCarrier(adapter.getApplicationContext())).addParam(O7EventParamType.P2, adapter.getAdProviderBEIdentifier()).addParam(O7EventParamType.P4, "" + adapter.getGridIndex()), getEventLogger());
        logEvent(O7EventType.FLOATER_ADS_SHOW, true, new O7EventParams().addParam(O7EventParamType.P1, CarrierUtil.getCarrier(adapter.getApplicationContext())).addParam(O7EventParamType.P2, adapter.getAdProviderBEIdentifier()).addParam(O7EventParamType.P4, "" + adapter.getGridIndex()), getEventLogger());
    }

    @Override // com.outfit7.ads.events.BaseEventHandler
    public void onAdShowFailCalled(BaseAdapter adapter) {
    }

    @Override // com.outfit7.ads.events.BaseEventHandler
    public void onAdClickCalled(BaseAdapter adapter) {
        logEvent(O7EventType.FLOATER_CLICKED, false, new O7EventParams().addParam(O7EventParamType.P1, CarrierUtil.getCarrier(adapter.getApplicationContext())).addParam(O7EventParamType.P2, adapter.getAdProviderBEIdentifier()).addParam(O7EventParamType.P3, "" + (System.currentTimeMillis() - ((FloaterAdapter) adapter).getShownTime())).addParam(O7EventParamType.P4, "" + adapter.getGridIndex()), getEventLogger());
    }

    @Override // com.outfit7.ads.events.BaseEventHandler
    public void onAdClosedCalled(BaseAdapter adapter, boolean isReward) {
        logEvent(O7EventType.FLOATER_CLOSED, false, new O7EventParams().addParam(O7EventParamType.P1, CarrierUtil.getCarrier(adapter.getApplicationContext())).addParam(O7EventParamType.P2, adapter.getAdProviderBEIdentifier()).addParam(O7EventParamType.P3, "" + (System.currentTimeMillis() - ((FloaterAdapter) adapter).getShownTime())).addParam(O7EventParamType.P4, "" + adapter.getGridIndex()), getEventLogger());
    }

    @Override // com.outfit7.ads.events.BaseEventHandler
    public void onVpaidFailedCalled(BaseAdapter adapter) {
    }

    @Override // com.outfit7.ads.events.BaseEventHandler
    public void onWaterfallStarted() {
        logEvent(O7EventType.FLOATER_WATERFALL_STARTED, false, new O7EventParams(), getEventLogger());
    }

    @Override // com.outfit7.ads.events.BaseEventHandler
    public void onSkipped(BaseAdapter adapter, AdapterSkipReason reason) {
        logEvent(O7EventType.FLOATER_REQUEST_SKIPPED, false, new O7EventParams().addParam(O7EventParamType.P1, CarrierUtil.getCarrier(adapter.getApplicationContext())).addParam(O7EventParamType.P2, adapter.getAdProviderBEIdentifier()).addParam(O7EventParamType.P4, "" + adapter.getGridIndex()).addParam(O7EventParamType.P5, reason.toString()), getEventLogger());
    }
}
