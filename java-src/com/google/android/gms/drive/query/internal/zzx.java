package com.google.android.gms.drive.query.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.ironsource.sdk.constants.Constants;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes2.dex */
@SafeParcelable.Class(creator = "OperatorCreator")
@SafeParcelable.Reserved({1000})
public final class zzx extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzx> CREATOR = null;
    public static final zzx zzma = null;
    public static final zzx zzmb = null;
    public static final zzx zzmc = null;
    public static final zzx zzmd = null;
    public static final zzx zzme = null;
    public static final zzx zzmf = null;
    public static final zzx zzmg = null;
    private static final zzx zzmh = null;
    public static final zzx zzmi = null;

    @SafeParcelable.Field(id = 1)
    private final String tag;

    static {
        Logger.d("GoogleDrive|SafeDK: Execution> Lcom/google/android/gms/drive/query/internal/zzx;-><clinit>()V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.android.gms.drive", "Lcom/google/android/gms/drive/query/internal/zzx;-><clinit>()V");
        safedk_zzx_clinit_3d8e5d873ec7a977eadd127389eab39f();
        startTimeStats.stopMeasure("Lcom/google/android/gms/drive/query/internal/zzx;-><clinit>()V");
    }

    @SafeParcelable.Constructor
    zzx(@SafeParcelable.Param(id = 1) String str) {
        this.tag = str;
    }

    static void safedk_zzx_clinit_3d8e5d873ec7a977eadd127389eab39f() {
        CREATOR = new zzy();
        zzma = new zzx(Constants.RequestParameters.EQUAL);
        zzmb = new zzx("<");
        zzmc = new zzx("<=");
        zzmd = new zzx(">");
        zzme = new zzx(">=");
        zzmf = new zzx("and");
        zzmg = new zzx("or");
        zzmh = new zzx("not");
        zzmi = new zzx("contains");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        zzx zzxVar = (zzx) obj;
        if (this.tag == null) {
            return zzxVar.tag == null;
        }
        return this.tag.equals(zzxVar.tag);
    }

    public final String getTag() {
        return this.tag;
    }

    public final int hashCode() {
        return (this.tag == null ? 0 : this.tag.hashCode()) + 31;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iBeginObjectHeader = SafeParcelWriter.beginObjectHeader(parcel);
        SafeParcelWriter.writeString(parcel, 1, this.tag, false);
        SafeParcelWriter.finishObjectHeader(parcel, iBeginObjectHeader);
    }
}
