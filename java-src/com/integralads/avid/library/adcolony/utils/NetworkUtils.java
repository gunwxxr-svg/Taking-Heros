package com.integralads.avid.library.adcolony.utils;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import com.safedk.android.internal.partials.IntegralAdScienceNetworkBridge;

/* JADX INFO: loaded from: classes2.dex */
public class NetworkUtils {
    public static boolean isNetworkAvailable(Context context) {
        NetworkInfo networkInfoConnectivityManagerGetActiveNetworkInfo = IntegralAdScienceNetworkBridge.connectivityManagerGetActiveNetworkInfo((ConnectivityManager) context.getSystemService("connectivity"));
        return networkInfoConnectivityManagerGetActiveNetworkInfo != null && IntegralAdScienceNetworkBridge.networkInfoIsConnectedOrConnecting(networkInfoConnectivityManagerGetActiveNetworkInfo);
    }
}
