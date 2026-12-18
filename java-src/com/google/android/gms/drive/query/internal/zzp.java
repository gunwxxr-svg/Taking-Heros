package com.google.android.gms.drive.query.internal;

import android.os.Parcel;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.drive.metadata.SearchableCollectionMetadataField;
import com.google.android.gms.drive.metadata.internal.MetadataBundle;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.utils.Logger;
import java.util.Collection;
import java.util.Collections;

/* JADX INFO: loaded from: classes3.dex */
@SafeParcelable.Class(creator = "InFilterCreator")
@SafeParcelable.Reserved({1000})
public final class zzp<T> extends zza {
    public static final zzq CREATOR = null;

    @SafeParcelable.Field(id = 1)
    private final MetadataBundle zzlk;
    private final com.google.android.gms.drive.metadata.zzb<T> zzlx;

    static {
        Logger.d("GoogleDrive|SafeDK: Execution> Lcom/google/android/gms/drive/query/internal/zzp;-><clinit>()V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.android.gms.drive", "Lcom/google/android/gms/drive/query/internal/zzp;-><clinit>()V");
        safedk_zzp_clinit_2c8c7743fb8ac36e5301b5155e15ddee();
        startTimeStats.stopMeasure("Lcom/google/android/gms/drive/query/internal/zzp;-><clinit>()V");
    }

    public zzp(SearchableCollectionMetadataField<T> searchableCollectionMetadataField, T t) {
        this(MetadataBundle.zza(searchableCollectionMetadataField, Collections.singleton(t)));
    }

    @SafeParcelable.Constructor
    zzp(@SafeParcelable.Param(id = 1) MetadataBundle metadataBundle) {
        this.zzlk = metadataBundle;
        this.zzlx = (com.google.android.gms.drive.metadata.zzb) zzi.zza(metadataBundle);
    }

    static void safedk_zzp_clinit_2c8c7743fb8ac36e5301b5155e15ddee() {
        CREATOR = new zzq();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iBeginObjectHeader = SafeParcelWriter.beginObjectHeader(parcel);
        SafeParcelWriter.writeParcelable(parcel, 1, this.zzlk, i, false);
        SafeParcelWriter.finishObjectHeader(parcel, iBeginObjectHeader);
    }

    @Override // com.google.android.gms.drive.query.Filter
    public final <F> F zza(zzj<F> zzjVar) {
        return zzjVar.zza(this.zzlx, ((Collection) this.zzlk.zza(this.zzlx)).iterator().next());
    }
}
