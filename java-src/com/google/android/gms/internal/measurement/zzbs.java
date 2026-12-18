package com.google.android.gms.internal.measurement;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
final class zzbs implements Parcelable.Creator<zzbr> {
    zzbs() {
    }

    @Override // android.os.Parcelable.Creator
    @Deprecated
    public final /* synthetic */ zzbr[] newArray(int i) {
        return new zzbr[i];
    }

    @Override // android.os.Parcelable.Creator
    @Deprecated
    public final /* synthetic */ zzbr createFromParcel(Parcel parcel) {
        return new zzbr(parcel);
    }
}
