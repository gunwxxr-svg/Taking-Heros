package com.google.android.gms.plus;

import com.google.android.gms.common.Scopes;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.Result;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.api.internal.BaseImplementation;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.VisibleForTesting;
import com.google.android.gms.internal.plus.zze;
import com.google.android.gms.internal.plus.zzi;
import com.google.android.gms.internal.plus.zzj;
import com.google.android.gms.plus.internal.zzh;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.utils.Logger;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public final class Plus {

    @Deprecated
    public static final Api<PlusOptions> API = null;

    @Deprecated
    public static final Account AccountApi = null;
    private static final Api.AbstractClientBuilder<zzh, PlusOptions> CLIENT_BUILDER = null;
    public static final Api.ClientKey<zzh> CLIENT_KEY = null;

    @Deprecated
    public static final People PeopleApi = null;

    @Deprecated
    public static final Scope SCOPE_PLUS_LOGIN = null;

    @Deprecated
    public static final Scope SCOPE_PLUS_PROFILE = null;

    @Deprecated
    private static final zzb zze = null;
    private static final com.google.android.gms.plus.zza zzf = null;

    @Deprecated
    public static final class PlusOptions implements Api.ApiOptions.Optional {
        private final String zzg;
        final Set<String> zzh;

        @Deprecated
        public static final class Builder {
            String zzg;
            final Set<String> zzh = new HashSet();

            @VisibleForTesting
            @Deprecated
            public final Builder addActivityTypes(String... strArr) {
                Preconditions.checkNotNull(strArr, "activityTypes may not be null.");
                for (String str : strArr) {
                    this.zzh.add(str);
                }
                return this;
            }

            @VisibleForTesting
            @Deprecated
            public final PlusOptions build() {
                return new PlusOptions(this, null);
            }

            @Deprecated
            public final Builder setServerClientId(String str) {
                this.zzg = str;
                return this;
            }
        }

        private PlusOptions() {
            this.zzg = null;
            this.zzh = new HashSet();
        }

        private PlusOptions(Builder builder) {
            this.zzg = builder.zzg;
            this.zzh = builder.zzh;
        }

        /* synthetic */ PlusOptions(Builder builder, zzc zzcVar) {
            this(builder);
        }

        /* synthetic */ PlusOptions(zzc zzcVar) {
            this();
        }

        @VisibleForTesting
        @Deprecated
        public static Builder builder() {
            return new Builder();
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    public static abstract class zza<R extends Result> extends BaseImplementation.ApiMethodImpl<R, zzh> {
        public zza(GoogleApiClient googleApiClient) {
            super(Plus.CLIENT_KEY, googleApiClient);
        }
    }

    static {
        Logger.d("GooglePlus|SafeDK: Execution> Lcom/google/android/gms/plus/Plus;-><clinit>()V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.android.gms.plus", "Lcom/google/android/gms/plus/Plus;-><clinit>()V");
        safedk_Plus_clinit_fc6f56e59610d52ba587f74595b66105();
        startTimeStats.stopMeasure("Lcom/google/android/gms/plus/Plus;-><clinit>()V");
    }

    private Plus() {
    }

    /* JADX WARN: Type inference failed for: r0v7, types: [com.google.android.gms.internal.plus.zzi, com.google.android.gms.plus.zzb] */
    /* JADX WARN: Type inference failed for: r0v8, types: [com.google.android.gms.internal.plus.zzh, com.google.android.gms.plus.zza] */
    static void safedk_Plus_clinit_fc6f56e59610d52ba587f74595b66105() {
        CLIENT_KEY = new Api.ClientKey<>();
        CLIENT_BUILDER = new zzc();
        API = new Api<>("Plus.API", CLIENT_BUILDER, CLIENT_KEY);
        SCOPE_PLUS_LOGIN = new Scope(Scopes.PLUS_LOGIN);
        SCOPE_PLUS_PROFILE = new Scope(Scopes.PLUS_ME);
        PeopleApi = new zzj();
        AccountApi = new zze();
        zze = new zzi();
        zzf = new com.google.android.gms.internal.plus.zzh();
    }

    public static zzh zza(GoogleApiClient googleApiClient, boolean z) {
        Preconditions.checkArgument(googleApiClient != null, "GoogleApiClient parameter is required.");
        Preconditions.checkState(googleApiClient.isConnected(), "GoogleApiClient must be connected.");
        Preconditions.checkState(googleApiClient.hasApi(API), "GoogleApiClient is not configured to use the Plus.API Api. Pass this into GoogleApiClient.Builder#addApi() to use this feature.");
        boolean zHasConnectedApi = googleApiClient.hasConnectedApi(API);
        if (z && !zHasConnectedApi) {
            throw new IllegalStateException("GoogleApiClient has an optional Plus.API and is not connected to Plus. Use GoogleApiClient.hasConnectedApi(Plus.API) to guard this call.");
        }
        if (zHasConnectedApi) {
            return (zzh) googleApiClient.getClient(CLIENT_KEY);
        }
        return null;
    }
}
