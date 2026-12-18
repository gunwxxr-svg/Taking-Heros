package com.tapjoy.internal;

import android.net.Uri;
import com.ironsource.sdk.constants.Constants;
import com.safedk.android.internal.partials.TapJoyNetworkBridge;
import java.io.IOException;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.nio.charset.Charset;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class en {
    public static String a(Map map) {
        StringBuilder sb = new StringBuilder();
        boolean z = true;
        for (Map.Entry entry : map.entrySet()) {
            if (z) {
                z = false;
            } else {
                sb.append(Constants.RequestParameters.AMPERSAND);
            }
            Object key = entry.getKey();
            if (key != null) {
                sb.append(Uri.encode(key.toString()));
            }
            sb.append(Constants.RequestParameters.EQUAL);
            Object value = entry.getValue();
            if (value != null) {
                sb.append(Uri.encode(value.toString()));
            }
        }
        return sb.toString();
    }

    public static void a(HttpURLConnection httpURLConnection, String str, String str2, Charset charset) throws IOException {
        httpURLConnection.setDoOutput(true);
        httpURLConnection.setRequestProperty("Content-Type", str);
        byte[] bytes = str2.getBytes(charset);
        httpURLConnection.setFixedLengthStreamingMode(bytes.length);
        OutputStream outputStreamUrlConnectionGetOutputStream = TapJoyNetworkBridge.urlConnectionGetOutputStream(httpURLConnection);
        try {
            outputStreamUrlConnectionGetOutputStream.write(bytes);
        } finally {
            outputStreamUrlConnectionGetOutputStream.close();
        }
    }
}
