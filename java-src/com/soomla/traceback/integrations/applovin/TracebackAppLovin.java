package com.soomla.traceback.integrations.applovin;

import android.content.Context;
import com.soomla.traceback.IAgent;

/* JADX INFO: loaded from: classes4.dex */
public final class TracebackAppLovin extends d {
    public static final String CONNECTOR_VERSION = "3.0.4";
    public static final String FUSE_SDK_MAX_SUPPORTED_VERSION = "6.4.2";
    public static final String FUSE_SDK_MIN_SUPPORTED_VERSION = "6.2.0";
    public static final String MIN_AGENT_VERSION = "3.0.8";
    public static final String SDK_MAX_SUPPORTED_VERSION = "8.1.4";
    public static final String SDK_MIN_SUPPORTED_VERSION = "6.2.0";

    @Override // com.soomla.traceback.integrations.applovin.d, com.soomla.traceback.IConnector
    public final /* bridge */ /* synthetic */ String getConnectorDisplayName() {
        return super.getConnectorDisplayName();
    }

    @Override // com.soomla.traceback.integrations.applovin.d, com.soomla.traceback.IConnector
    public final /* bridge */ /* synthetic */ String getConnectorName() {
        return super.getConnectorName();
    }

    @Override // com.soomla.traceback.integrations.applovin.d, com.soomla.traceback.IConnector
    public final /* bridge */ /* synthetic */ String getConnectorVersion() {
        return super.getConnectorVersion();
    }

    @Override // com.soomla.traceback.integrations.applovin.d, com.soomla.traceback.IConnector
    public final /* bridge */ /* synthetic */ String getMaxSdkVersion() {
        return super.getMaxSdkVersion();
    }

    @Override // com.soomla.traceback.integrations.applovin.d, com.soomla.traceback.IConnector
    public final /* bridge */ /* synthetic */ String getMinAgentVersion() {
        return super.getMinAgentVersion();
    }

    @Override // com.soomla.traceback.integrations.applovin.d, com.soomla.traceback.IConnector
    public final /* bridge */ /* synthetic */ String getMinSdkVersion() {
        return super.getMinSdkVersion();
    }

    @Override // com.soomla.traceback.integrations.applovin.d, com.soomla.traceback.IConnector
    public final /* bridge */ /* synthetic */ String getSdkVersion() {
        return super.getSdkVersion();
    }

    @Override // com.soomla.traceback.integrations.applovin.d, com.soomla.traceback.IConnector
    public final /* bridge */ /* synthetic */ void initialize() {
        super.initialize();
    }

    @Override // com.soomla.traceback.integrations.applovin.d, com.soomla.traceback.i.p, com.soomla.traceback.IConnector
    public final /* bridge */ /* synthetic */ void shutdown() {
        super.shutdown();
    }

    public TracebackAppLovin(Context context, IAgent iAgent) {
        super(context, iAgent);
    }
}
