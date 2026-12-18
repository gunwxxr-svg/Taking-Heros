package com.google.android.gms.auth.api;

import com.google.android.gms.auth.api.proxy.ProxyApi;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.internal.auth.zzak;
import com.google.android.gms.internal.auth.zzar;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes2.dex */
@KeepForSdk
public final class AuthProxy {

    @KeepForSdk
    public static final Api<AuthProxyOptions> API = null;

    @KeepForSdk
    public static final ProxyApi ProxyApi = null;
    private static final Api.ClientKey<zzak> zzah = null;
    private static final Api.AbstractClientBuilder<zzak, AuthProxyOptions> zzai = null;

    static {
        Logger.d("GoogleAccountLogin|SafeDK: Execution> Lcom/google/android/gms/auth/api/AuthProxy;-><clinit>()V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.android.gms.auth", "Lcom/google/android/gms/auth/api/AuthProxy;-><clinit>()V");
        safedk_AuthProxy_clinit_ca60b84ead76602ee2aa4fa91d78083e();
        startTimeStats.stopMeasure("Lcom/google/android/gms/auth/api/AuthProxy;-><clinit>()V");
    }

    static void safedk_AuthProxy_clinit_ca60b84ead76602ee2aa4fa91d78083e() {
        zzah = new Api.ClientKey<>();
        zzai = new zza();
        API = new Api<>("Auth.PROXY_API", zzai, zzah);
        ProxyApi = new zzar();
    }
}
