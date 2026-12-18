package com.my.target;

import android.annotation.SuppressLint;
import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.support.annotation.WorkerThread;
import com.safedk.android.internal.partials.myTargetNetworkBridge;

/* JADX INFO: compiled from: NetworkInfoDataProvider.java */
/* JADX INFO: loaded from: classes4.dex */
public class bp extends bm {
    private boolean hK;

    @Nullable
    private String hL;

    bp() {
    }

    public boolean isConnected() {
        return this.hK;
    }

    @Nullable
    public String aS() {
        return this.hL;
    }

    @Override // com.my.target.bm
    @WorkerThread
    @SuppressLint({"MissingPermission"})
    public synchronized void collectData(@NonNull Context context) {
        NetworkInfo networkInfoConnectivityManagerGetActiveNetworkInfo;
        removeAll();
        this.hK = true;
        this.hL = "";
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
            if (connectivityManager == null) {
                networkInfoConnectivityManagerGetActiveNetworkInfo = null;
            } else {
                networkInfoConnectivityManagerGetActiveNetworkInfo = myTargetNetworkBridge.connectivityManagerGetActiveNetworkInfo(connectivityManager);
            }
            if (networkInfoConnectivityManagerGetActiveNetworkInfo != null) {
                this.hK = myTargetNetworkBridge.networkInfoIsConnected(networkInfoConnectivityManagerGetActiveNetworkInfo);
                this.hL = networkInfoConnectivityManagerGetActiveNetworkInfo.getTypeName();
                addParam(i.E, this.hL);
                a(networkInfoConnectivityManagerGetActiveNetworkInfo);
            }
        } catch (SecurityException e) {
            g.a("No permissions for access to network state");
        }
    }

    private void a(@NonNull NetworkInfo networkInfo) {
        if (networkInfo.getType() == 0) {
            addParam("connection_type", networkInfo.getSubtypeName() != null ? networkInfo.getSubtypeName() : "");
        } else {
            addParam("connection_type", networkInfo.getTypeName() != null ? networkInfo.getTypeName() : "");
        }
    }
}
