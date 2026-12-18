package com.google.android.gms.drive.query.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes3.dex */
@SafeParcelable.Class(creator = "FullTextSearchFilterCreator")
@SafeParcelable.Reserved({1000})
public final class zzl extends zza {
    public static final Parcelable.Creator<zzl> CREATOR = null;

    @SafeParcelable.Field(id = 1)
    private final String value;

    static {
        Logger.d("GoogleDrive|SafeDK: Execution> Lcom/google/android/gms/drive/query/internal/zzl;-><clinit>()V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.android.gms.drive", "Lcom/google/android/gms/drive/query/internal/zzl;-><clinit>()V");
        safedk_zzl_clinit_a6e41fffd80b2e431672e838e6626f01();
        startTimeStats.stopMeasure("Lcom/google/android/gms/drive/query/internal/zzl;-><clinit>()V");
    }

    @SafeParcelable.Constructor
    public zzl(@SafeParcelable.Param(id = 1) String str) {
        this.value = str;
    }

    static void safedk_zzl_clinit_a6e41fffd80b2e431672e838e6626f01() {
        CREATOR = new zzm();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iBeginObjectHeader = SafeParcelWriter.beginObjectHeader(parcel);
        SafeParcelWriter.writeString(parcel, 1, this.value, false);
        SafeParcelWriter.finishObjectHeader(parcel, iBeginObjectHeader);
    }

    @Override // com.google.android.gms.drive.query.Filter
    public final <F> F zza(zzj<F> zzjVar) {
        return zzjVar.zzg(this.value);
    }
}
