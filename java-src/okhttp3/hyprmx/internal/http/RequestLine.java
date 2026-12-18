package okhttp3.hyprmx.internal.http;

import java.net.Proxy;
import okhttp3.hyprmx.HttpUrl;
import okhttp3.hyprmx.Request;

/* JADX INFO: loaded from: classes3.dex */
public final class RequestLine {
    private RequestLine() {
    }

    public static String get(Request request, Proxy.Type proxyType) {
        StringBuilder sb = new StringBuilder();
        sb.append(request.method());
        sb.append(' ');
        if (!request.isHttps() && proxyType == Proxy.Type.HTTP) {
            sb.append(request.url());
        } else {
            sb.append(requestPath(request.url()));
        }
        sb.append(" HTTP/1.1");
        return sb.toString();
    }

    public static String requestPath(HttpUrl url) {
        String strEncodedPath = url.encodedPath();
        String strEncodedQuery = url.encodedQuery();
        return strEncodedQuery != null ? strEncodedPath + '?' + strEncodedQuery : strEncodedPath;
    }
}
