package com.google.android.gms.auth.api.proxy;

import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.PendingResult;
import com.google.android.gms.common.api.Result;

/* JADX INFO: loaded from: classes4.dex */
@KeepForSdk
public interface ProxyApi {

    /* JADX INFO: loaded from: classes3.dex */
    @KeepForSdk
    public interface ProxyResult extends Result {
        @KeepForSdk
        ProxyResponse getResponse();
    }

    /* JADX INFO: loaded from: classes5.dex */
    @KeepForSdk
    public interface SpatulaHeaderResult extends Result {
        @KeepForSdk
        String getSpatulaHeader();
    }

    @KeepForSdk
    PendingResult<SpatulaHeaderResult> getSpatulaHeader(GoogleApiClient googleApiClient);

    @KeepForSdk
    PendingResult<ProxyResult> performProxyRequest(GoogleApiClient googleApiClient, ProxyRequest proxyRequest);
}
