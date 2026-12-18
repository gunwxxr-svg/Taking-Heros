package com.soomla.traceback.integrations.chartboost;

import android.content.Context;
import com.soomla.traceback.IAgent;

/* JADX INFO: loaded from: classes2.dex */
public final class TracebackChartboost extends b {
    public static final String CONNECTOR_VERSION = "3.0.2";
    public static final String MIN_AGENT_VERSION = "3.0.0";
    public static final String SDK_MAX_SUPPORTED_VERSION = "7.3.0";
    public static final String SDK_MIN_SUPPORTED_VERSION = "6.4.0";

    @Override // com.soomla.traceback.integrations.chartboost.b, com.soomla.traceback.IConnector
    public final /* bridge */ /* synthetic */ String getConnectorDisplayName() {
        return super.getConnectorDisplayName();
    }

    @Override // com.soomla.traceback.integrations.chartboost.b, com.soomla.traceback.IConnector
    public final /* bridge */ /* synthetic */ String getConnectorName() {
        return super.getConnectorName();
    }

    @Override // com.soomla.traceback.integrations.chartboost.b, com.soomla.traceback.IConnector
    public final /* bridge */ /* synthetic */ String getConnectorVersion() {
        return super.getConnectorVersion();
    }

    @Override // com.soomla.traceback.integrations.chartboost.b, com.soomla.traceback.IConnector
    public final /* bridge */ /* synthetic */ String getMaxSdkVersion() {
        return super.getMaxSdkVersion();
    }

    @Override // com.soomla.traceback.integrations.chartboost.b, com.soomla.traceback.IConnector
    public final /* bridge */ /* synthetic */ String getMinAgentVersion() {
        return super.getMinAgentVersion();
    }

    @Override // com.soomla.traceback.integrations.chartboost.b, com.soomla.traceback.IConnector
    public final /* bridge */ /* synthetic */ String getMinSdkVersion() {
        return super.getMinSdkVersion();
    }

    @Override // com.soomla.traceback.integrations.chartboost.b, com.soomla.traceback.IConnector
    public final /* bridge */ /* synthetic */ String getSdkVersion() {
        return super.getSdkVersion();
    }

    @Override // com.soomla.traceback.integrations.chartboost.b, com.soomla.traceback.IConnector
    public final /* bridge */ /* synthetic */ void initialize() {
        super.initialize();
    }

    public TracebackChartboost(Context context, IAgent iAgent) {
        super(context, iAgent);
    }
}
