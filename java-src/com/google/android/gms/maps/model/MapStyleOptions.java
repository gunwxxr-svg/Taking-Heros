package com.google.android.gms.maps.model;

import android.content.Context;
import android.content.res.Resources;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.common.util.IOUtils;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.utils.Logger;
import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
@SafeParcelable.Class(creator = "MapStyleOptionsCreator")
@SafeParcelable.Reserved({1})
public final class MapStyleOptions extends AbstractSafeParcelable {
    public static final Parcelable.Creator<MapStyleOptions> CREATOR = null;
    private static final String TAG = null;

    @SafeParcelable.Field(getter = "getJson", id = 2)
    private String zzdk;

    static {
        Logger.d("GooglePlayMaps|SafeDK: Execution> Lcom/google/android/gms/maps/model/MapStyleOptions;-><clinit>()V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.android.gms.maps", "Lcom/google/android/gms/maps/model/MapStyleOptions;-><clinit>()V");
        safedk_MapStyleOptions_clinit_ed81ceeb9776d78b5e8ce3bbd7510a6a();
        startTimeStats.stopMeasure("Lcom/google/android/gms/maps/model/MapStyleOptions;-><clinit>()V");
    }

    @SafeParcelable.Constructor
    public MapStyleOptions(@SafeParcelable.Param(id = 2) String str) {
        this.zzdk = str;
    }

    public static MapStyleOptions loadRawResourceStyle(Context context, int i) throws Resources.NotFoundException {
        try {
            return new MapStyleOptions(new String(IOUtils.readInputStreamFully(context.getResources().openRawResource(i)), "UTF-8"));
        } catch (IOException e) {
            String strValueOf = String.valueOf(e);
            throw new Resources.NotFoundException(new StringBuilder(String.valueOf(strValueOf).length() + 37).append("Failed to read resource ").append(i).append(": ").append(strValueOf).toString());
        }
    }

    static void safedk_MapStyleOptions_clinit_ed81ceeb9776d78b5e8ce3bbd7510a6a() {
        TAG = MapStyleOptions.class.getSimpleName();
        CREATOR = new zzg();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iBeginObjectHeader = SafeParcelWriter.beginObjectHeader(parcel);
        SafeParcelWriter.writeString(parcel, 2, this.zzdk, false);
        SafeParcelWriter.finishObjectHeader(parcel, iBeginObjectHeader);
    }
}
