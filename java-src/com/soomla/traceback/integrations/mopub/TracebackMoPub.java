package com.soomla.traceback.integrations.mopub;

import android.content.Context;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import com.soomla.traceback.IAgent;

/* JADX INFO: loaded from: classes3.dex */
public final class TracebackMoPub extends p {
    public static final String CONNECTOR_VERSION = null;
    public static final String MIN_AGENT_VERSION = null;
    public static final String SDK_MAX_SUPPORTED_VERSION = null;
    public static final String SDK_MIN_SUPPORTED_VERSION = null;

    static {
        Logger.d("Soomla|SafeDK: Execution> Lcom/soomla/traceback/integrations/mopub/TracebackMoPub;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.soomla")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.soomla", "Lcom/soomla/traceback/integrations/mopub/TracebackMoPub;-><clinit>()V");
            safedk_TracebackMoPub_clinit_4bb73f134195f38743e9f4a008c0ca5e();
            startTimeStats.stopMeasure("Lcom/soomla/traceback/integrations/mopub/TracebackMoPub;-><clinit>()V");
        }
    }

    @Override // com.soomla.traceback.integrations.mopub.p, com.soomla.traceback.IConnector
    public final /* bridge */ /* synthetic */ String getConnectorDisplayName() {
        return super.getConnectorDisplayName();
    }

    @Override // com.soomla.traceback.integrations.mopub.p, com.soomla.traceback.IConnector
    public final /* bridge */ /* synthetic */ String getConnectorName() {
        return super.getConnectorName();
    }

    @Override // com.soomla.traceback.integrations.mopub.p, com.soomla.traceback.IConnector
    public final /* bridge */ /* synthetic */ String getConnectorVersion() {
        return super.getConnectorVersion();
    }

    @Override // com.soomla.traceback.integrations.mopub.p, com.soomla.traceback.IConnector
    public final /* bridge */ /* synthetic */ String getMaxSdkVersion() {
        return super.getMaxSdkVersion();
    }

    @Override // com.soomla.traceback.integrations.mopub.p, com.soomla.traceback.IConnector
    public final /* bridge */ /* synthetic */ String getMinAgentVersion() {
        return super.getMinAgentVersion();
    }

    @Override // com.soomla.traceback.integrations.mopub.p, com.soomla.traceback.IConnector
    public final /* bridge */ /* synthetic */ String getMinSdkVersion() {
        return super.getMinSdkVersion();
    }

    @Override // com.soomla.traceback.integrations.mopub.p, com.soomla.traceback.IConnector
    public final /* bridge */ /* synthetic */ String getSdkVersion() {
        return super.getSdkVersion();
    }

    @Override // com.soomla.traceback.integrations.mopub.p, com.soomla.traceback.IConnector
    public final /* bridge */ /* synthetic */ void initialize() {
        super.initialize();
    }

    static void safedk_TracebackMoPub_clinit_4bb73f134195f38743e9f4a008c0ca5e() {
        CONNECTOR_VERSION = p.CONNECTOR_VERSION;
        MIN_AGENT_VERSION = p.MIN_AGENT_VERSION;
        SDK_MIN_SUPPORTED_VERSION = p.SDK_MIN_SUPPORTED_VERSION;
        SDK_MAX_SUPPORTED_VERSION = p.SDK_MAX_SUPPORTED_VERSION;
    }

    public TracebackMoPub(Context context, IAgent iAgent) {
        super(context, iAgent);
    }
}
