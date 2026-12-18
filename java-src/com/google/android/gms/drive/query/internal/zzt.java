package com.google.android.gms.drive.query.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes2.dex */
@SafeParcelable.Class(creator = "MatchAllFilterCreator")
@SafeParcelable.Reserved({1000})
public final class zzt extends zza {
    public static final Parcelable.Creator<zzt> CREATOR = null;

    static {
        Logger.d("GoogleDrive|SafeDK: Execution> Lcom/google/android/gms/drive/query/internal/zzt;-><clinit>()V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.android.gms.drive", "Lcom/google/android/gms/drive/query/internal/zzt;-><clinit>()V");
        safedk_zzt_clinit_079643c1486be510ce6fa0a362de33d0();
        startTimeStats.stopMeasure("Lcom/google/android/gms/drive/query/internal/zzt;-><clinit>()V");
    }

    @SafeParcelable.Constructor
    public zzt() {
    }

    static void safedk_zzt_clinit_079643c1486be510ce6fa0a362de33d0() {
        CREATOR = new zzu();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        SafeParcelWriter.finishObjectHeader(parcel, SafeParcelWriter.beginObjectHeader(parcel));
    }

    @Override // com.google.android.gms.drive.query.Filter
    public final <F> F zza(zzj<F> zzjVar) {
        return zzjVar.zzbc();
    }
}
