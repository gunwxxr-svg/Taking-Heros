package com.google.android.gms.auth.api.credentials;

import com.google.android.gms.auth.api.Auth;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes2.dex */
public final class CredentialsOptions extends Auth.AuthCredentialsOptions {
    public static final CredentialsOptions DEFAULT = null;

    /* JADX INFO: loaded from: classes4.dex */
    public static final class Builder extends Auth.AuthCredentialsOptions.Builder {
        @Override // com.google.android.gms.auth.api.Auth.AuthCredentialsOptions.Builder
        public final Builder forceEnableSaveDialog() {
            this.zzn = true;
            return this;
        }

        @Override // com.google.android.gms.auth.api.Auth.AuthCredentialsOptions.Builder
        /* JADX INFO: renamed from: build, reason: merged with bridge method [inline-methods] */
        public final CredentialsOptions zzc() {
            return new CredentialsOptions(this);
        }
    }

    static {
        Logger.d("GoogleAccountLogin|SafeDK: Execution> Lcom/google/android/gms/auth/api/credentials/CredentialsOptions;-><clinit>()V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.android.gms.auth", "Lcom/google/android/gms/auth/api/credentials/CredentialsOptions;-><clinit>()V");
        safedk_CredentialsOptions_clinit_229fd2af36bcc0006b193b323d421121();
        startTimeStats.stopMeasure("Lcom/google/android/gms/auth/api/credentials/CredentialsOptions;-><clinit>()V");
    }

    private CredentialsOptions(Builder builder) {
        super(builder);
    }

    static void safedk_CredentialsOptions_clinit_229fd2af36bcc0006b193b323d421121() {
        DEFAULT = (CredentialsOptions) new Builder().zzc();
    }
}
