package com.google.android.gms.drive.events;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes.dex */
@SafeParcelable.Class(creator = "TransferProgressOptionsCreator")
@SafeParcelable.Reserved({1})
public final class zzt extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzt> CREATOR = null;

    @SafeParcelable.Field(id = 2)
    private final int zzcr;

    static {
        Logger.d("GoogleDrive|SafeDK: Execution> Lcom/google/android/gms/drive/events/zzt;-><clinit>()V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.android.gms.drive", "Lcom/google/android/gms/drive/events/zzt;-><clinit>()V");
        safedk_zzt_clinit_812f317d17d2a28eefcb34a91fc55132();
        startTimeStats.stopMeasure("Lcom/google/android/gms/drive/events/zzt;-><clinit>()V");
    }

    @SafeParcelable.Constructor
    public zzt(@SafeParcelable.Param(id = 2) int i) {
        this.zzcr = i;
    }

    static void safedk_zzt_clinit_812f317d17d2a28eefcb34a91fc55132() {
        CREATOR = new zzu();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iBeginObjectHeader = SafeParcelWriter.beginObjectHeader(parcel);
        SafeParcelWriter.writeInt(parcel, 2, this.zzcr);
        SafeParcelWriter.finishObjectHeader(parcel, iBeginObjectHeader);
    }
}
