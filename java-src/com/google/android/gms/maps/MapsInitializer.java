package com.google.android.gms.maps;

import android.content.Context;
import android.os.RemoteException;
import com.google.android.gms.common.GooglePlayServicesNotAvailableException;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.maps.internal.zzbz;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import com.google.android.gms.maps.model.RuntimeRemoteException;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.utils.Logger;
import javax.annotation.concurrent.GuardedBy;

/* JADX INFO: loaded from: classes2.dex */
public final class MapsInitializer {

    @GuardedBy("MapsInitializer.class")
    private static boolean zzbl;

    static {
        Logger.d("GooglePlayMaps|SafeDK: Execution> Lcom/google/android/gms/maps/MapsInitializer;-><clinit>()V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.android.gms.maps", "Lcom/google/android/gms/maps/MapsInitializer;-><clinit>()V");
        safedk_MapsInitializer_clinit_c9fb5f8e8b6fb0e4841e76590a3e7df4();
        startTimeStats.stopMeasure("Lcom/google/android/gms/maps/MapsInitializer;-><clinit>()V");
    }

    private MapsInitializer() {
    }

    public static synchronized int initialize(Context context) {
        int i = 0;
        synchronized (MapsInitializer.class) {
            Preconditions.checkNotNull(context, "Context is null");
            if (!zzbl) {
                try {
                    com.google.android.gms.maps.internal.zze zzeVarZza = zzbz.zza(context);
                    try {
                        CameraUpdateFactory.zza(zzeVarZza.zzd());
                        BitmapDescriptorFactory.zza(zzeVarZza.zze());
                        zzbl = true;
                    } catch (RemoteException e) {
                        throw new RuntimeRemoteException(e);
                    }
                } catch (GooglePlayServicesNotAvailableException e2) {
                    i = e2.errorCode;
                }
            }
        }
        return i;
    }

    static void safedk_MapsInitializer_clinit_c9fb5f8e8b6fb0e4841e76590a3e7df4() {
        zzbl = false;
    }
}
