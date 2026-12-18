package com.google.android.gms.maps.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.stats.netstats.NetstatsParserPatterns;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes.dex */
@SafeParcelable.Class(creator = "StreetViewSourceCreator")
@SafeParcelable.Reserved({1})
public final class StreetViewSource extends AbstractSafeParcelable {
    public static final Parcelable.Creator<StreetViewSource> CREATOR = null;
    public static final StreetViewSource DEFAULT = null;
    public static final StreetViewSource OUTDOOR = null;
    private static final String TAG = null;

    @SafeParcelable.Field(getter = "getType", id = 2)
    private final int type;

    static {
        Logger.d("GooglePlayMaps|SafeDK: Execution> Lcom/google/android/gms/maps/model/StreetViewSource;-><clinit>()V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.android.gms.maps", "Lcom/google/android/gms/maps/model/StreetViewSource;-><clinit>()V");
        safedk_StreetViewSource_clinit_cb9444b6b45e563fbf650a5f1dbf307e();
        startTimeStats.stopMeasure("Lcom/google/android/gms/maps/model/StreetViewSource;-><clinit>()V");
    }

    @SafeParcelable.Constructor
    public StreetViewSource(@SafeParcelable.Param(id = 2) int i) {
        this.type = i;
    }

    static void safedk_StreetViewSource_clinit_cb9444b6b45e563fbf650a5f1dbf307e() {
        TAG = StreetViewSource.class.getSimpleName();
        CREATOR = new zzq();
        DEFAULT = new StreetViewSource(0);
        OUTDOOR = new StreetViewSource(1);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof StreetViewSource) && this.type == ((StreetViewSource) obj).type;
    }

    public final int hashCode() {
        return Objects.hashCode(Integer.valueOf(this.type));
    }

    public final String toString() {
        String str;
        switch (this.type) {
            case 0:
                str = NetstatsParserPatterns.TYPE_BACKGROUND_PATTERN;
                break;
            case 1:
                str = "OUTDOOR";
                break;
            default:
                str = String.format("UNKNOWN(%s)", Integer.valueOf(this.type));
                break;
        }
        return String.format("StreetViewSource:%s", str);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iBeginObjectHeader = SafeParcelWriter.beginObjectHeader(parcel);
        SafeParcelWriter.writeInt(parcel, 2, this.type);
        SafeParcelWriter.finishObjectHeader(parcel, iBeginObjectHeader);
    }
}
