package com.google.android.gms.gcm;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.util.VisibleForTesting;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes3.dex */
@VisibleForTesting
public class PendingCallback implements Parcelable, ReflectedParcelable {
    public static final Parcelable.Creator<PendingCallback> CREATOR = null;
    final IBinder zzal;

    static {
        Logger.d("GoogleCloudMessaging|SafeDK: Execution> Lcom/google/android/gms/gcm/PendingCallback;-><clinit>()V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.android.gms.gcm", "Lcom/google/android/gms/gcm/PendingCallback;-><clinit>()V");
        safedk_PendingCallback_clinit_01cc71a361d91ff61e5a9768630ea3ec();
        startTimeStats.stopMeasure("Lcom/google/android/gms/gcm/PendingCallback;-><clinit>()V");
    }

    public PendingCallback(Parcel parcel) {
        this.zzal = parcel.readStrongBinder();
    }

    static void safedk_PendingCallback_clinit_01cc71a361d91ff61e5a9768630ea3ec() {
        CREATOR = new zzj();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeStrongBinder(this.zzal);
    }
}
