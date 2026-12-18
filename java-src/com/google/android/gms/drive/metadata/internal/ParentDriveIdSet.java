package com.google.android.gms.drive.metadata.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.utils.Logger;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
@SafeParcelable.Class(creator = "ParentDriveIdSetCreator")
@SafeParcelable.Reserved({1})
public class ParentDriveIdSet extends AbstractSafeParcelable implements ReflectedParcelable {
    public static final Parcelable.Creator<ParentDriveIdSet> CREATOR = null;

    @SafeParcelable.Field(id = 2)
    final List<zzq> zzit;

    static {
        Logger.d("GoogleDrive|SafeDK: Execution> Lcom/google/android/gms/drive/metadata/internal/ParentDriveIdSet;-><clinit>()V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.android.gms.drive", "Lcom/google/android/gms/drive/metadata/internal/ParentDriveIdSet;-><clinit>()V");
        safedk_ParentDriveIdSet_clinit_db23aae4a26afbb9867db0eef3180527();
        startTimeStats.stopMeasure("Lcom/google/android/gms/drive/metadata/internal/ParentDriveIdSet;-><clinit>()V");
    }

    public ParentDriveIdSet() {
        this(new ArrayList());
    }

    @SafeParcelable.Constructor
    ParentDriveIdSet(@SafeParcelable.Param(id = 2) List<zzq> list) {
        this.zzit = list;
    }

    static void safedk_ParentDriveIdSet_clinit_db23aae4a26afbb9867db0eef3180527() {
        CREATOR = new zzn();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        int iBeginObjectHeader = SafeParcelWriter.beginObjectHeader(parcel);
        SafeParcelWriter.writeTypedList(parcel, 2, this.zzit, false);
        SafeParcelWriter.finishObjectHeader(parcel, iBeginObjectHeader);
    }
}
