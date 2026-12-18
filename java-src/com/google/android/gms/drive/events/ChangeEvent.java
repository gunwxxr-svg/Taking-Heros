package com.google.android.gms.drive.events;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.drive.DriveId;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.utils.Logger;
import java.util.Locale;

/* JADX INFO: loaded from: classes4.dex */
@SafeParcelable.Class(creator = "ChangeEventCreator")
@SafeParcelable.Reserved({1})
public final class ChangeEvent extends AbstractSafeParcelable implements ResourceEvent {
    public static final Parcelable.Creator<ChangeEvent> CREATOR = null;

    @SafeParcelable.Field(id = 3)
    private final int zzbs;

    @SafeParcelable.Field(id = 2)
    private final DriveId zzk;

    static {
        Logger.d("GoogleDrive|SafeDK: Execution> Lcom/google/android/gms/drive/events/ChangeEvent;-><clinit>()V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.android.gms.drive", "Lcom/google/android/gms/drive/events/ChangeEvent;-><clinit>()V");
        safedk_ChangeEvent_clinit_3acbe137b68312951fb2e5afe8cad1a2();
        startTimeStats.stopMeasure("Lcom/google/android/gms/drive/events/ChangeEvent;-><clinit>()V");
    }

    @SafeParcelable.Constructor
    public ChangeEvent(@SafeParcelable.Param(id = 2) DriveId driveId, @SafeParcelable.Param(id = 3) int i) {
        this.zzk = driveId;
        this.zzbs = i;
    }

    static void safedk_ChangeEvent_clinit_3acbe137b68312951fb2e5afe8cad1a2() {
        CREATOR = new zza();
    }

    @Override // com.google.android.gms.drive.events.ResourceEvent
    public final DriveId getDriveId() {
        return this.zzk;
    }

    @Override // com.google.android.gms.drive.events.DriveEvent
    public final int getType() {
        return 1;
    }

    public final boolean hasBeenDeleted() {
        return (this.zzbs & 4) != 0;
    }

    public final boolean hasContentChanged() {
        return (this.zzbs & 2) != 0;
    }

    public final boolean hasMetadataChanged() {
        return (this.zzbs & 1) != 0;
    }

    public final String toString() {
        return String.format(Locale.US, "ChangeEvent [id=%s,changeFlags=%x]", this.zzk, Integer.valueOf(this.zzbs));
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iBeginObjectHeader = SafeParcelWriter.beginObjectHeader(parcel);
        SafeParcelWriter.writeParcelable(parcel, 2, this.zzk, i, false);
        SafeParcelWriter.writeInt(parcel, 3, this.zzbs);
        SafeParcelWriter.finishObjectHeader(parcel, iBeginObjectHeader);
    }
}
