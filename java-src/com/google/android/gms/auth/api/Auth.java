package com.google.android.gms.auth.api;

import android.os.Bundle;
import com.google.android.gms.auth.api.credentials.CredentialsApi;
import com.google.android.gms.auth.api.proxy.ProxyApi;
import com.google.android.gms.auth.api.signin.GoogleSignInApi;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.auth.api.signin.internal.zzf;
import com.google.android.gms.auth.api.signin.internal.zzg;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.internal.p000authapi.zzi;
import com.google.android.gms.internal.p000authapi.zzr;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes.dex */
public final class Auth {
    public static final Api<AuthCredentialsOptions> CREDENTIALS_API = null;
    public static final CredentialsApi CredentialsApi = null;
    public static final Api<GoogleSignInOptions> GOOGLE_SIGN_IN_API = null;
    public static final GoogleSignInApi GoogleSignInApi = null;

    @KeepForSdk
    @Deprecated
    public static final Api<AuthProxyOptions> PROXY_API = null;

    @KeepForSdk
    @Deprecated
    public static final ProxyApi ProxyApi = null;
    public static final Api.ClientKey<zzr> zzg = null;
    public static final Api.ClientKey<zzg> zzh = null;
    private static final Api.AbstractClientBuilder<zzr, AuthCredentialsOptions> zzi = null;
    private static final Api.AbstractClientBuilder<zzg, GoogleSignInOptions> zzj = null;

    static {
        Logger.d("GoogleAccountLogin|SafeDK: Execution> Lcom/google/android/gms/auth/api/Auth;-><clinit>()V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.android.gms.auth", "Lcom/google/android/gms/auth/api/Auth;-><clinit>()V");
        safedk_Auth_clinit_27599d7ff03894563952597ba42bee7d();
        startTimeStats.stopMeasure("Lcom/google/android/gms/auth/api/Auth;-><clinit>()V");
    }

    private Auth() {
    }

    @Deprecated
    public static class AuthCredentialsOptions implements Api.ApiOptions.Optional {
        private static final AuthCredentialsOptions zzk = null;
        private final String zzl = null;
        private final boolean zzm;

        static {
            Logger.d("GoogleAccountLogin|SafeDK: Execution> Lcom/google/android/gms/auth/api/Auth$AuthCredentialsOptions;-><clinit>()V");
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.google.android.gms.auth", "Lcom/google/android/gms/auth/api/Auth$AuthCredentialsOptions;-><clinit>()V");
            safedk_Auth$AuthCredentialsOptions_clinit_99bb4c4a752e417b3dcbab422ea925c2();
            startTimeStats.stopMeasure("Lcom/google/android/gms/auth/api/Auth$AuthCredentialsOptions;-><clinit>()V");
        }

        public AuthCredentialsOptions(Builder builder) {
            this.zzm = builder.zzn.booleanValue();
        }

        @Deprecated
        public static class Builder {
            protected Boolean zzn = false;

            public Builder forceEnableSaveDialog() {
                this.zzn = true;
                return this;
            }

            public AuthCredentialsOptions zzc() {
                return new AuthCredentialsOptions(this);
            }
        }

        public final Bundle toBundle() {
            Bundle bundle = new Bundle();
            bundle.putString("consumer_package", null);
            bundle.putBoolean("force_save_dialog", this.zzm);
            return bundle;
        }

        static void safedk_Auth$AuthCredentialsOptions_clinit_99bb4c4a752e417b3dcbab422ea925c2() {
            zzk = new Builder().zzc();
        }
    }

    static void safedk_Auth_clinit_27599d7ff03894563952597ba42bee7d() {
        zzg = new Api.ClientKey<>();
        zzh = new Api.ClientKey<>();
        zzi = new zzc();
        zzj = new zzd();
        PROXY_API = AuthProxy.API;
        CREDENTIALS_API = new Api<>("Auth.CREDENTIALS_API", zzi, zzg);
        GOOGLE_SIGN_IN_API = new Api<>("Auth.GOOGLE_SIGN_IN_API", zzj, zzh);
        ProxyApi = AuthProxy.ProxyApi;
        CredentialsApi = new zzi();
        GoogleSignInApi = new zzf();
    }
}
