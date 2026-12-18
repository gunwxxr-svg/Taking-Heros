package com.google.android.gms.drive.metadata.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.drive.metadata.CustomPropertyKey;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.utils.Logger;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
@SafeParcelable.Class(creator = "AppVisibleCustomPropertiesCreator")
@SafeParcelable.Reserved({1})
public final class AppVisibleCustomProperties extends AbstractSafeParcelable implements ReflectedParcelable, Iterable<zzc> {
    public static final Parcelable.Creator<AppVisibleCustomProperties> CREATOR = null;
    public static final AppVisibleCustomProperties zzil = null;

    @SafeParcelable.Field(id = 2)
    private final List<zzc> zzim;

    /* JADX INFO: loaded from: classes4.dex */
    public static class zza {
        private final Map<CustomPropertyKey, zzc> zzin = new HashMap();

        public final zza zza(CustomPropertyKey customPropertyKey, String str) {
            Preconditions.checkNotNull(customPropertyKey, "key");
            this.zzin.put(customPropertyKey, new zzc(customPropertyKey, str));
            return this;
        }

        public final zza zza(zzc zzcVar) {
            Preconditions.checkNotNull(zzcVar, "property");
            this.zzin.put(zzcVar.zzio, zzcVar);
            return this;
        }

        public final AppVisibleCustomProperties zzat() {
            return new AppVisibleCustomProperties(this.zzin.values());
        }
    }

    static {
        Logger.d("GoogleDrive|SafeDK: Execution> Lcom/google/android/gms/drive/metadata/internal/AppVisibleCustomProperties;-><clinit>()V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.android.gms.drive", "Lcom/google/android/gms/drive/metadata/internal/AppVisibleCustomProperties;-><clinit>()V");
        safedk_AppVisibleCustomProperties_clinit_02aa31afa4ff9591083f7c0bdca3abd0();
        startTimeStats.stopMeasure("Lcom/google/android/gms/drive/metadata/internal/AppVisibleCustomProperties;-><clinit>()V");
    }

    @SafeParcelable.Constructor
    AppVisibleCustomProperties(@SafeParcelable.Param(id = 2) Collection<zzc> collection) {
        Preconditions.checkNotNull(collection);
        this.zzim = new ArrayList(collection);
    }

    static void safedk_AppVisibleCustomProperties_clinit_02aa31afa4ff9591083f7c0bdca3abd0() {
        CREATOR = new com.google.android.gms.drive.metadata.internal.zza();
        zzil = new zza().zzat();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || obj.getClass() != getClass()) {
            return false;
        }
        return zzas().equals(((AppVisibleCustomProperties) obj).zzas());
    }

    public final int hashCode() {
        return Objects.hashCode(this.zzim);
    }

    @Override // java.lang.Iterable
    public final Iterator<zzc> iterator() {
        return this.zzim.iterator();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iBeginObjectHeader = SafeParcelWriter.beginObjectHeader(parcel);
        SafeParcelWriter.writeTypedList(parcel, 2, this.zzim, false);
        SafeParcelWriter.finishObjectHeader(parcel, iBeginObjectHeader);
    }

    public final Map<CustomPropertyKey, String> zzas() {
        HashMap map = new HashMap(this.zzim.size());
        for (zzc zzcVar : this.zzim) {
            map.put(zzcVar.zzio, zzcVar.value);
        }
        return Collections.unmodifiableMap(map);
    }
}
