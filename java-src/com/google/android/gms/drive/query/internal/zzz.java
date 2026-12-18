package com.google.android.gms.drive.query.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes2.dex */
@SafeParcelable.Class(creator = "OwnedByMeFilterCreator")
@SafeParcelable.Reserved({1000})
public final class zzz extends zza {
    public static final Parcelable.Creator<zzz> CREATOR = null;

    static {
        Logger.d("GoogleDrive|SafeDK: Execution> Lcom/google/android/gms/drive/query/internal/zzz;-><clinit>()V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.android.gms.drive", "Lcom/google/android/gms/drive/query/internal/zzz;-><clinit>()V");
        safedk_zzz_clinit_719ff6ed05443ac9e630436ed5ddf7a8();
        startTimeStats.stopMeasure("Lcom/google/android/gms/drive/query/internal/zzz;-><clinit>()V");
    }

    @SafeParcelable.Constructor
    public zzz() {
    }

    static void safedk_zzz_clinit_719ff6ed05443ac9e630436ed5ddf7a8() {
        CREATOR = new zzaa();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        SafeParcelWriter.finishObjectHeader(parcel, SafeParcelWriter.beginObjectHeader(parcel));
    }

    @Override // com.google.android.gms.drive.query.Filter
    public final <F> F zza(zzj<F> zzjVar) {
        return zzjVar.zzbb();
    }
}
