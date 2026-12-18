package com.mopub.network;

import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import com.safedk.android.internal.partials.MoPubNetworkBridge;
import java.net.InetAddress;
import java.net.UnknownHostException;

/* JADX INFO: loaded from: classes4.dex */
public class InetAddressUtils {
    @NonNull
    public static InetAddress getInetAddressByName(@Nullable String host) throws UnknownHostException {
        return MoPubNetworkBridge.getByName(host);
    }

    private InetAddressUtils() {
    }
}
