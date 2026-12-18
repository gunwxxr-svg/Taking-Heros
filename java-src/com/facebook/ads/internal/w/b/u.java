package com.facebook.ads.internal.w.b;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import com.google.android.bee7.repackaged.exoplayer.hls.HlsMediaPlaylist;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.partials.FacebookAudienceNetworkNetworkBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes3.dex */
public class u {

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX INFO: loaded from: classes4.dex */
    public static final class a {
        public static final a a = null;
        public static final a b = null;
        public static final a c = null;
        public static final a d = null;
        public static final a e = null;
        public static final a f = null;
        private static final /* synthetic */ a[] h = null;
        public final int g;

        static {
            Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/w/b/u$a;-><clinit>()V");
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/w/b/u$a;-><clinit>()V");
            safedk_u$a_clinit_7935fbd34e7b9c681ce4cee8bedae69c();
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/w/b/u$a;-><clinit>()V");
        }

        private a(String str, int i, int i2) {
            super(str, i);
            this.g = i2;
        }

        static void safedk_u$a_clinit_7935fbd34e7b9c681ce4cee8bedae69c() {
            a = new a("UNKNOWN", 0, 0);
            b = new a(HlsMediaPlaylist.ENCRYPTION_METHOD_NONE, 1, 0);
            c = new a("MOBILE_INTERNET", 2, 1);
            d = new a("MOBILE_2G", 3, 2);
            e = new a("MOBILE_3G", 4, 3);
            f = new a("MOBILE_4G", 5, 4);
            h = new a[]{a, b, c, d, e, f};
        }

        public static a valueOf(String str) {
            return (a) Enum.valueOf(a.class, str);
        }

        public static a[] values() {
            return (a[]) h.clone();
        }
    }

    public static a a(Context context) {
        if (context.checkCallingOrSelfPermission("android.permission.ACCESS_NETWORK_STATE") != 0) {
            return a.a;
        }
        NetworkInfo networkInfoConnectivityManagerGetActiveNetworkInfo = FacebookAudienceNetworkNetworkBridge.connectivityManagerGetActiveNetworkInfo((ConnectivityManager) context.getSystemService("connectivity"));
        if (networkInfoConnectivityManagerGetActiveNetworkInfo == null || !FacebookAudienceNetworkNetworkBridge.networkInfoIsConnected(networkInfoConnectivityManagerGetActiveNetworkInfo)) {
            return a.b;
        }
        if (networkInfoConnectivityManagerGetActiveNetworkInfo.getType() != 0) {
            return a.c;
        }
        switch (networkInfoConnectivityManagerGetActiveNetworkInfo.getSubtype()) {
            case 1:
            case 2:
            case 4:
            case 7:
            case 11:
                return a.d;
            case 3:
            case 5:
            case 6:
            case 8:
            case 9:
            case 10:
            case 12:
            case 14:
            case 15:
                return a.e;
            case 13:
                return a.f;
            default:
                return a.a;
        }
    }
}
