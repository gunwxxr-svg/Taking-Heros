package com.google.android.gms.drive;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.common.util.CollectionUtils;
import com.google.android.gms.stats.CodePackage;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.utils.Logger;
import java.util.Set;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes3.dex */
@SafeParcelable.Class(creator = "DriveSpaceCreator")
@SafeParcelable.Reserved({1})
public class DriveSpace extends AbstractSafeParcelable implements ReflectedParcelable {
    public static final Parcelable.Creator<DriveSpace> CREATOR = null;
    public static final DriveSpace zzaf = null;
    public static final DriveSpace zzag = null;
    public static final DriveSpace zzah = null;
    private static final Set<DriveSpace> zzai = null;
    private static final String zzaj = null;
    private static final Pattern zzak = null;

    @SafeParcelable.Field(getter = "getName", id = 2)
    private final String name;

    static {
        Logger.d("GoogleDrive|SafeDK: Execution> Lcom/google/android/gms/drive/DriveSpace;-><clinit>()V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.android.gms.drive", "Lcom/google/android/gms/drive/DriveSpace;-><clinit>()V");
        safedk_DriveSpace_clinit_9819baff07c79585bb74dd7ed065e092();
        startTimeStats.stopMeasure("Lcom/google/android/gms/drive/DriveSpace;-><clinit>()V");
    }

    @SafeParcelable.Constructor
    DriveSpace(@SafeParcelable.Param(id = 2) String str) {
        this.name = (String) Preconditions.checkNotNull(str);
    }

    static void safedk_DriveSpace_clinit_9819baff07c79585bb74dd7ed065e092() {
        CREATOR = new zzm();
        zzaf = new DriveSpace(CodePackage.DRIVE);
        zzag = new DriveSpace("APP_DATA_FOLDER");
        zzah = new DriveSpace("PHOTOS");
        zzai = CollectionUtils.setOf(zzaf, zzag, zzah);
        zzaj = TextUtils.join(",", zzai.toArray());
        zzak = Pattern.compile("[A-Z0-9_]*");
    }

    public boolean equals(Object obj) {
        if (obj == null || obj.getClass() != DriveSpace.class) {
            return false;
        }
        return this.name.equals(((DriveSpace) obj).name);
    }

    public int hashCode() {
        return 1247068382 ^ this.name.hashCode();
    }

    public String toString() {
        return this.name;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        int iBeginObjectHeader = SafeParcelWriter.beginObjectHeader(parcel);
        SafeParcelWriter.writeString(parcel, 2, this.name, false);
        SafeParcelWriter.finishObjectHeader(parcel, iBeginObjectHeader);
    }
}
