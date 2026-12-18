package com.inmobi.commons.core.utilities;

import android.annotation.SuppressLint;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import android.os.PowerManager;
import android.support.annotation.NonNull;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.inMobiNetworkBridge;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.zip.GZIPInputStream;

/* JADX INFO: compiled from: NetworkUtils.java */
/* JADX INFO: loaded from: classes2.dex */
public class d {
    private static final String a = null;

    static {
        com.safedk.android.utils.Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/commons/core/utilities/d;-><clinit>()V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/commons/core/utilities/d;-><clinit>()V");
            safedk_d_clinit_01168c46b951b4aa5064fb4ec457cce3();
            startTimeStats.stopMeasure("Lcom/inmobi/commons/core/utilities/d;-><clinit>()V");
        }
    }

    static void safedk_d_clinit_01168c46b951b4aa5064fb4ec457cce3() {
        a = d.class.getSimpleName();
    }

    @SuppressLint({"MissingPermission"})
    public static boolean a() {
        try {
            NetworkInfo networkInfoConnectivityManagerGetActiveNetworkInfo = inMobiNetworkBridge.connectivityManagerGetActiveNetworkInfo((ConnectivityManager) com.inmobi.commons.a.a.b().getSystemService("connectivity"));
            return (networkInfoConnectivityManagerGetActiveNetworkInfo == null || !inMobiNetworkBridge.networkInfoIsConnected(networkInfoConnectivityManagerGetActiveNetworkInfo) || b()) ? false : true;
        } catch (Exception e) {
            new StringBuilder("SDK encountered unexpected error in checking network availability; ").append(e.getMessage());
            return false;
        }
    }

    private static boolean b() {
        try {
            PowerManager powerManager = (PowerManager) com.inmobi.commons.a.a.b().getSystemService("power");
            if (Build.VERSION.SDK_INT > 22) {
                return powerManager.isDeviceIdleMode();
            }
        } catch (Exception e) {
            new StringBuilder("SDK encountered unexpected error in checking idle mode; ").append(e.getMessage());
        }
        return false;
    }

    public static String a(Map<String, String> map, String str) {
        StringBuilder sb = new StringBuilder();
        for (Map.Entry<String, String> entry : map.entrySet()) {
            if (sb.length() > 0) {
                sb.append(str);
            }
            sb.append(String.format(Locale.US, "%s=%s", a(entry.getKey()), a(entry.getValue())));
        }
        return sb.toString();
    }

    private static String a(String str) {
        try {
            return URLEncoder.encode(str, "UTF-8");
        } catch (UnsupportedEncodingException e) {
            return "";
        }
    }

    public static void a(Map<String, String> map) {
        if (map != null) {
            Iterator<Map.Entry<String, String>> it = map.entrySet().iterator();
            HashMap map2 = new HashMap();
            while (it.hasNext()) {
                Map.Entry<String, String> next = it.next();
                if (next.getValue() == null || next.getValue().trim().length() == 0 || next.getKey() == null || next.getKey().trim().length() == 0) {
                    it.remove();
                } else if (!next.getKey().equals(next.getKey().trim())) {
                    it.remove();
                    map2.put(next.getKey().trim(), next.getValue().trim());
                } else {
                    map2.put(next.getKey(), next.getValue().trim());
                }
            }
            map.putAll(map2);
        }
    }

    public static String a(String str, Map<String, String> map) {
        if (map != null && map.size() > 0) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                str = str.replace(entry.getKey(), entry.getValue());
            }
        }
        return str;
    }

    public static byte[] a(@NonNull byte[] bArr) throws Throwable {
        GZIPInputStream gZIPInputStream;
        byte[] bArrA = null;
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
        try {
            try {
                gZIPInputStream = new GZIPInputStream(byteArrayInputStream);
                try {
                    bArrA = a((InputStream) gZIPInputStream);
                    a((Closeable) byteArrayInputStream);
                    a((Closeable) gZIPInputStream);
                } catch (IOException e) {
                    e = e;
                    Logger.a(Logger.InternalLogLevel.DEBUG, a, "Failed to decompress response", e);
                    a((Closeable) byteArrayInputStream);
                    a((Closeable) gZIPInputStream);
                }
            } catch (Throwable th) {
                th = th;
                a((Closeable) byteArrayInputStream);
                a((Closeable) gZIPInputStream);
                throw th;
            }
        } catch (IOException e2) {
            e = e2;
            gZIPInputStream = null;
        } catch (Throwable th2) {
            th = th2;
            gZIPInputStream = null;
            a((Closeable) byteArrayInputStream);
            a((Closeable) gZIPInputStream);
            throw th;
        }
        return bArrA;
    }

    public static byte[] a(InputStream inputStream) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[4096];
        while (true) {
            try {
                int i = inputStream.read(bArr);
                if (-1 != i) {
                    byteArrayOutputStream.write(bArr, 0, i);
                } else {
                    byte[] byteArray = byteArrayOutputStream.toByteArray();
                    byteArrayOutputStream.close();
                    return byteArray;
                }
            } catch (Throwable th) {
                byteArrayOutputStream.close();
                throw th;
            }
        }
    }

    public static void a(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException e) {
            }
        }
    }
}
