package com.smaato.soma.video.utilities;

import android.support.annotation.NonNull;
import com.safedk.android.internal.partials.SmaatoSOMASDKNetworkBridge;
import com.smaato.soma.bannerutilities.constant.Values;
import com.smaato.soma.debug.DebugCategory;
import com.smaato.soma.debug.Debugger;
import com.smaato.soma.debug.LogMessage;
import com.smaato.soma.internal.requests.RequestsBuilder;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.net.HttpURLConnection;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.net.URLDecoder;

/* JADX INFO: loaded from: classes4.dex */
public abstract class SmaatoHttpUrlConnection extends HttpURLConnection {
    private static final int CONNECT_TIMEOUT = 10000;
    private static final int READ_TIMEOUT = 10000;
    private static final String TAG = "SmaatoHttpUrlConnection";

    private SmaatoHttpUrlConnection(URL url) {
        super(url);
    }

    public static HttpURLConnection getHttpUrlConnection(@NonNull String url) throws IOException {
        String getUrl;
        if (isUrlImproperlyEncoded(url)) {
            throw new IllegalArgumentException("URL is improperly encoded: " + url);
        }
        try {
            getUrl = urlEncode(url);
        } catch (Exception e) {
            getUrl = url;
        }
        HttpURLConnection urlConnection = (HttpURLConnection) SmaatoSOMASDKNetworkBridge.urlOpenConnection(new URL(getUrl));
        urlConnection.setRequestProperty(Values.USER_AGENT, RequestsBuilder.getInstance().getUserAgent());
        urlConnection.setConnectTimeout(10000);
        urlConnection.setReadTimeout(10000);
        return urlConnection;
    }

    @NonNull
    public static String urlEncode(@NonNull String url) throws Exception {
        URI uri;
        if (isUrlImproperlyEncoded(url)) {
            throw new UnsupportedEncodingException("URL is improperly encoded: " + url);
        }
        if (isUrlUnencoded(url)) {
            uri = encodeUrl(url);
        } else {
            uri = new URI(url);
        }
        return uri.toURL().toString();
    }

    static boolean isUrlImproperlyEncoded(@NonNull String url) {
        try {
            URLDecoder.decode(url, "UTF-8");
            return false;
        } catch (UnsupportedEncodingException e) {
            Debugger.showLog(new LogMessage(TAG, "SmaatoHttpUrlConnectionUrl is improperly encoded:", 1, DebugCategory.DEBUG));
            return true;
        }
    }

    static boolean isUrlUnencoded(@NonNull String url) {
        try {
            new URI(url);
            return false;
        } catch (URISyntaxException e) {
            return true;
        }
    }

    @NonNull
    static URI encodeUrl(@NonNull String urlString) throws Exception {
        try {
            URL url = new URL(urlString);
            URI uri = new URI(url.getProtocol(), url.getUserInfo(), url.getHost(), url.getPort(), url.getPath(), url.getQuery(), url.getRef());
            return uri;
        } catch (Exception e) {
            Debugger.showLog(new LogMessage(TAG, "SmaatoHttpUrlConnectionFailed to encode url: " + urlString, 1, DebugCategory.DEBUG));
            throw e;
        }
    }
}
