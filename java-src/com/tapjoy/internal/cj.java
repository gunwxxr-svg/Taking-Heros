package com.tapjoy.internal;

import com.safedk.android.internal.partials.TapJoyNetworkBridge;
import com.smaato.soma.bannerutilities.constant.Values;
import com.tonyodev.fetch.FetchConst;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class cj implements ci {
    private final String a;
    private final URL b;

    public cj(String str, URL url) {
        this.a = str;
        this.b = url;
    }

    @Override // com.tapjoy.internal.ci
    public final Object a(cf cfVar) throws IOException {
        URI uri;
        URL url = new URL(this.b, cfVar.c());
        String strB = cfVar.b();
        if (Values.GET.equals(strB) || "DELETE".equals(strB)) {
            Map mapE = cfVar.e();
            if (!mapE.isEmpty()) {
                url = new URL(url, url.getPath() + "?" + en.a(mapE));
            }
        }
        HttpURLConnection httpURLConnection = (HttpURLConnection) em.a(url);
        httpURLConnection.setRequestMethod(strB);
        httpURLConnection.setRequestProperty(Values.USER_AGENT, this.a);
        for (Map.Entry entry : cfVar.a().entrySet()) {
            httpURLConnection.setRequestProperty((String) entry.getKey(), entry.getValue().toString());
        }
        if (!Values.GET.equals(strB) && !"DELETE".equals(strB)) {
            if (Values.POST.equals(strB) || "PUT".equals(strB)) {
                String strD = cfVar.d();
                if (strD == null) {
                    en.a(httpURLConnection, "application/x-www-form-urlencoded", en.a(cfVar.e()), cp.c);
                } else if ("application/json".equals(strD)) {
                    en.a(httpURLConnection, "application/json; charset=utf-8", bm.a((Object) cfVar.e()), cp.c);
                } else {
                    throw new IllegalArgumentException("Unknown content type: " + strD);
                }
            } else {
                throw new IllegalArgumentException("Unknown method: " + strB);
            }
        }
        TapJoyNetworkBridge.urlConnectionConnect(httpURLConnection);
        switch (TapJoyNetworkBridge.httpUrlConnectionGetResponseCode(httpURLConnection)) {
            case 200:
            case FetchConst.NETWORK_WIFI /* 201 */:
            case 409:
                InputStream inputStreamUrlConnectionGetInputStream = TapJoyNetworkBridge.urlConnectionGetInputStream(httpURLConnection);
                try {
                    try {
                        uri = httpURLConnection.getURL().toURI();
                        break;
                    } catch (URISyntaxException e) {
                        uri = null;
                    }
                    return cfVar.a(uri, inputStreamUrlConnectionGetInputStream);
                } finally {
                    inputStreamUrlConnectionGetInputStream.close();
                }
            default:
                throw new IOException("Unexpected status code: " + TapJoyNetworkBridge.httpUrlConnectionGetResponseCode(httpURLConnection));
        }
    }
}
