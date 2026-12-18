package com.mintegral.msdk.base.common.net;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.Proxy;
import com.safedk.android.internal.partials.MintegralNetworkBridge;
import java.util.Locale;

/* JADX INFO: compiled from: CommonNetConnectManager.java */
/* JADX INFO: loaded from: classes2.dex */
public final class h {
    private static h b;
    private final String a = "NetConnectManager";
    private ConnectivityManager c;
    private j d;

    public static synchronized h a(Context context) {
        if (b == null) {
            h hVar = new h();
            b = hVar;
            hVar.c = (ConnectivityManager) context.getSystemService("connectivity");
            b.d = new j();
        }
        return b;
    }

    /* JADX WARN: Code duplicated, block: B:38:0x00e0 A[Catch: Exception -> 0x0045, TryCatch #0 {Exception -> 0x0045, blocks: (B:2:0x0000, B:5:0x0005, B:7:0x000d, B:9:0x0020, B:10:0x002c, B:14:0x004e, B:16:0x0054, B:18:0x0060, B:20:0x0068, B:22:0x0071, B:26:0x0097, B:28:0x009f, B:25:0x008e, B:29:0x00b5, B:31:0x00bd, B:33:0x00c6, B:35:0x00ce, B:37:0x00d6, B:24:0x0079, B:38:0x00e0, B:40:0x00ea, B:42:0x00f0, B:44:0x0104, B:45:0x0111, B:47:0x0121, B:48:0x012e, B:49:0x013d), top: B:51:0x0000 }] */
    /* JADX WARN: Code duplicated, block: B:49:0x013d A[Catch: Exception -> 0x0045, TRY_LEAVE, TryCatch #0 {Exception -> 0x0045, blocks: (B:2:0x0000, B:5:0x0005, B:7:0x000d, B:9:0x0020, B:10:0x002c, B:14:0x004e, B:16:0x0054, B:18:0x0060, B:20:0x0068, B:22:0x0071, B:26:0x0097, B:28:0x009f, B:25:0x008e, B:29:0x00b5, B:31:0x00bd, B:33:0x00c6, B:35:0x00ce, B:37:0x00d6, B:24:0x0079, B:38:0x00e0, B:40:0x00ea, B:42:0x00f0, B:44:0x0104, B:45:0x0111, B:47:0x0121, B:48:0x012e, B:49:0x013d), top: B:51:0x0000 }] */
    public final void a() {
        NetworkInfo networkInfoConnectivityManagerGetActiveNetworkInfo;
        String defaultHost;
        String lowerCase;
        try {
            if (this.c != null && (networkInfoConnectivityManagerGetActiveNetworkInfo = MintegralNetworkBridge.connectivityManagerGetActiveNetworkInfo(this.c)) != null) {
                if ("wifi".equals(networkInfoConnectivityManagerGetActiveNetworkInfo.getTypeName().toLowerCase(Locale.US))) {
                    this.d.e = "wifi";
                    this.d.d = false;
                } else {
                    if (networkInfoConnectivityManagerGetActiveNetworkInfo.getExtraInfo() != null && (lowerCase = networkInfoConnectivityManagerGetActiveNetworkInfo.getExtraInfo().toLowerCase(Locale.US)) != null) {
                        if (lowerCase.startsWith("cmwap") || lowerCase.startsWith("uniwap") || lowerCase.startsWith("3gwap")) {
                            this.d.d = true;
                            this.d.a = lowerCase;
                            this.d.b = "10.0.0.172";
                            this.d.c = "80";
                        } else if (lowerCase.startsWith("ctwap")) {
                            this.d.d = true;
                            this.d.a = lowerCase;
                            this.d.b = "10.0.0.200";
                            this.d.c = "80";
                        } else if (lowerCase.startsWith("cmnet") || lowerCase.startsWith("uninet") || lowerCase.startsWith("ctnet") || lowerCase.startsWith("3gnet")) {
                            this.d.d = false;
                            this.d.a = lowerCase;
                        } else {
                            defaultHost = Proxy.getDefaultHost();
                            int defaultPort = Proxy.getDefaultPort();
                            if (defaultHost == null) {
                                this.d.d = false;
                            } else {
                                this.d.d = false;
                            }
                        }
                    } else {
                        defaultHost = Proxy.getDefaultHost();
                        int defaultPort2 = Proxy.getDefaultPort();
                        if (defaultHost == null && defaultHost.length() > 0) {
                            this.d.b = defaultHost;
                            if ("10.0.0.172".equals(this.d.b.trim()) || "10.0.0.200".equals(this.d.b.trim())) {
                                this.d.d = true;
                                this.d.c = "80";
                            } else {
                                this.d.d = false;
                                this.d.c = Integer.toString(defaultPort2);
                            }
                        } else {
                            this.d.d = false;
                        }
                    }
                    this.d.e = this.d.a;
                }
                com.mintegral.msdk.base.utils.h.a("NetConnectManager", "current net connect type is " + this.d.e);
            }
        } catch (Exception e) {
            com.mintegral.msdk.base.utils.h.d("NetConnectManager", "NETWORK FAILED");
        }
    }

    public final boolean b() {
        try {
            NetworkInfo networkInfoConnectivityManagerGetActiveNetworkInfo = MintegralNetworkBridge.connectivityManagerGetActiveNetworkInfo(this.c);
            if (networkInfoConnectivityManagerGetActiveNetworkInfo != null) {
                return MintegralNetworkBridge.networkInfoIsConnectedOrConnecting(networkInfoConnectivityManagerGetActiveNetworkInfo);
            }
            return false;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public final j c() {
        return this.d;
    }
}
