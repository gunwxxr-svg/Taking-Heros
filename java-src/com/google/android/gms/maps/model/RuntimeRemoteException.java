package com.google.android.gms.maps.model;

import android.os.RemoteException;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes2.dex */
public final class RuntimeRemoteException extends RuntimeException {
    /* JADX WARN: Illegal instructions before constructor call */
    public RuntimeRemoteException(RemoteException remoteException) {
        Logger.d("GooglePlayMaps|SafeDK: Execution> Lcom/google/android/gms/maps/model/RuntimeRemoteException;-><init>(Landroid/os/RemoteException;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(remoteException, startTimeStats);
        startTimeStats.stopMeasure("Lcom/google/android/gms/maps/model/RuntimeRemoteException;-><init>(Landroid/os/RemoteException;)V");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private RuntimeRemoteException(RemoteException p1, StartTimeStats p2) {
        super("SafeDK: SDK com.google.android.gms.maps has been disabled");
        Logger.d("GooglePlayMaps|SafeDK: Execution> Lcom/google/android/gms/maps/model/RuntimeRemoteException;-><init>(Landroid/os/RemoteException;)V");
        if (DexBridge.startMeasureIfSDKEnabled("com.google.android.gms.maps|Lcom/google/android/gms/maps/model/RuntimeRemoteException;-><init>(Landroid/os/RemoteException;)V")) {
            super(p1);
        }
    }
}
