package com.smaato.soma.test;

import com.smaato.soma.internal.DefaultFactory;
import com.smaato.soma.internal.requests.HttpConnectorInterface;

/* JADX INFO: loaded from: classes.dex */
public class DummyFactory extends DefaultFactory {
    private DummyConnector mConnector = DummyConnector.getInstance();

    public HttpConnectorInterface createHttpConnector(String userAgent) {
        return this.mConnector;
    }
}
