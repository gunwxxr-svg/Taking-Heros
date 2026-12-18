package com.google.android.gms.identity.intents;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.identity.intents.model.CountrySpecification;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.utils.Logger;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
@SafeParcelable.Class(creator = "UserAddressRequestCreator")
@SafeParcelable.Reserved({1})
public final class UserAddressRequest extends AbstractSafeParcelable implements ReflectedParcelable {
    public static final Parcelable.Creator<UserAddressRequest> CREATOR = null;

    @SafeParcelable.Field(id = 2)
    List<CountrySpecification> zzf;

    /* JADX INFO: loaded from: classes3.dex */
    public final class Builder {
        private Builder() {
        }

        public final Builder addAllowedCountrySpecification(CountrySpecification countrySpecification) {
            if (UserAddressRequest.this.zzf == null) {
                UserAddressRequest.this.zzf = new ArrayList();
            }
            UserAddressRequest.this.zzf.add(countrySpecification);
            return this;
        }

        public final Builder addAllowedCountrySpecifications(Collection<CountrySpecification> collection) {
            if (UserAddressRequest.this.zzf == null) {
                UserAddressRequest.this.zzf = new ArrayList();
            }
            UserAddressRequest.this.zzf.addAll(collection);
            return this;
        }

        public final UserAddressRequest build() {
            if (UserAddressRequest.this.zzf != null) {
                UserAddressRequest.this.zzf = Collections.unmodifiableList(UserAddressRequest.this.zzf);
            }
            return UserAddressRequest.this;
        }
    }

    static {
        Logger.d("GoogleAddressAPI|SafeDK: Execution> Lcom/google/android/gms/identity/intents/UserAddressRequest;-><clinit>()V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.android.gms.identity", "Lcom/google/android/gms/identity/intents/UserAddressRequest;-><clinit>()V");
        safedk_UserAddressRequest_clinit_3a37ebc6ce763a08101061dbb24c3129();
        startTimeStats.stopMeasure("Lcom/google/android/gms/identity/intents/UserAddressRequest;-><clinit>()V");
    }

    UserAddressRequest() {
    }

    @SafeParcelable.Constructor
    UserAddressRequest(@SafeParcelable.Param(id = 2) List<CountrySpecification> list) {
        this.zzf = list;
    }

    public static Builder newBuilder() {
        return new Builder();
    }

    static void safedk_UserAddressRequest_clinit_3a37ebc6ce763a08101061dbb24c3129() {
        CREATOR = new zzd();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iBeginObjectHeader = SafeParcelWriter.beginObjectHeader(parcel);
        SafeParcelWriter.writeTypedList(parcel, 2, this.zzf, false);
        SafeParcelWriter.finishObjectHeader(parcel, iBeginObjectHeader);
    }
}
