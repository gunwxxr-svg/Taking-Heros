package com.google.android.gms.identity.intents;

import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.Result;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BaseImplementation;
import com.google.android.gms.internal.identity.zze;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes4.dex */
public final class Address {
    public static final Api<AddressOptions> API = null;
    private static final Api.AbstractClientBuilder<zze, AddressOptions> CLIENT_BUILDER = null;
    private static final Api.ClientKey<zze> CLIENT_KEY = null;

    /* JADX INFO: loaded from: classes3.dex */
    public static final class AddressOptions implements Api.ApiOptions.HasOptions {
        public final int theme;

        public AddressOptions() {
            this.theme = 0;
        }

        public AddressOptions(int i) {
            this.theme = i;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: loaded from: classes2.dex */
    static abstract class zza extends BaseImplementation.ApiMethodImpl<Status, zze> {
        public zza(GoogleApiClient googleApiClient) {
            super(Address.API, googleApiClient);
        }

        @Override // com.google.android.gms.common.api.internal.BasePendingResult
        public /* synthetic */ Result createFailedResult(Status status) {
            return status;
        }
    }

    static {
        Logger.d("GoogleAddressAPI|SafeDK: Execution> Lcom/google/android/gms/identity/intents/Address;-><clinit>()V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.android.gms.identity", "Lcom/google/android/gms/identity/intents/Address;-><clinit>()V");
        safedk_Address_clinit_5d2a8db33ffd71a704557f7707419a8d();
        startTimeStats.stopMeasure("Lcom/google/android/gms/identity/intents/Address;-><clinit>()V");
    }

    public static void requestUserAddress(GoogleApiClient googleApiClient, UserAddressRequest userAddressRequest, int i) {
        googleApiClient.enqueue(new zzb(googleApiClient, userAddressRequest, i));
    }

    static void safedk_Address_clinit_5d2a8db33ffd71a704557f7707419a8d() {
        CLIENT_KEY = new Api.ClientKey<>();
        CLIENT_BUILDER = new com.google.android.gms.identity.intents.zza();
        API = new Api<>("Address.API", CLIENT_BUILDER, CLIENT_KEY);
    }
}
