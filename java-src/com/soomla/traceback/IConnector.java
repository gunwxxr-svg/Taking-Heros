package com.soomla.traceback;

/* JADX INFO: loaded from: classes3.dex */
public interface IConnector {
    String getConnectorDisplayName();

    String getConnectorName();

    String getConnectorVersion();

    String getMaxSdkVersion();

    String getMinAgentVersion();

    String getMinSdkVersion();

    String getSdkVersion();

    void initialize();

    void shutdown();
}
