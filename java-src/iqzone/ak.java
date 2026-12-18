package iqzone;

import android.content.Context;
import android.os.Looper;
import android.webkit.WebView;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.IQzoneNetworkBridge;
import com.safedk.android.utils.Logger;
import com.smaato.soma.bannerutilities.constant.Values;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.io.UnsupportedEncodingException;
import java.net.HttpURLConnection;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.net.URLDecoder;

/* JADX INFO: compiled from: HttpConnectionUtil.java */
/* JADX INFO: loaded from: classes2.dex */
public abstract class ak extends HttpURLConnection {
    private static final String a = null;

    static {
        Logger.d("IQzone|SafeDK: Execution> Liqzone/ak;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.IQzone")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.IQzone", "Liqzone/ak;-><clinit>()V");
            safedk_ak_clinit_f62799bf3f61ae988d90d4f83eb13c49();
            startTimeStats.stopMeasure("Liqzone/ak;-><clinit>()V");
        }
    }

    static void safedk_ak_clinit_f62799bf3f61ae988d90d4f83eb13c49() {
        a = System.getProperty("http.agent");
    }

    public static HttpURLConnection a(String url, Context context) throws IOException {
        String getUrl;
        ee.a(url);
        if (b(url)) {
            throw new IllegalArgumentException("URL is improperly encoded: " + url);
        }
        try {
            getUrl = a(url);
        } catch (Exception e) {
            getUrl = url;
        }
        HttpURLConnection urlConnection = (HttpURLConnection) IQzoneNetworkBridge.urlOpenConnection(new URL(getUrl));
        urlConnection.setRequestProperty(Values.USER_AGENT, a(context));
        urlConnection.setConnectTimeout(10000);
        urlConnection.setReadTimeout(10000);
        return urlConnection;
    }

    public static String a(String url) throws Exception {
        URI uri;
        ee.a(url);
        if (b(url)) {
            throw new UnsupportedEncodingException("URL is improperly encoded: " + url);
        }
        if (c(url)) {
            uri = d(url);
        } else {
            uri = new URI(url);
        }
        return uri.toURL().toString();
    }

    static boolean b(String url) {
        try {
            URLDecoder.decode(url, "UTF-8");
            return false;
        } catch (UnsupportedEncodingException e) {
            e.printStackTrace();
            return true;
        }
    }

    static boolean c(String url) {
        try {
            new URI(url);
            return false;
        } catch (URISyntaxException e) {
            return true;
        }
    }

    static URI d(String urlString) throws Exception {
        try {
            URL url = new URL(urlString);
            URI uri = new URI(url.getProtocol(), url.getUserInfo(), url.getHost(), url.getPort(), url.getPath(), url.getQuery(), url.getRef());
            return uri;
        } catch (Exception e) {
            throw e;
        }
    }

    public static String a(InputStream inputStream) throws IOException {
        int numberBytesRead = 0;
        StringBuilder out = new StringBuilder();
        byte[] bytes = new byte[4096];
        while (numberBytesRead != -1) {
            out.append(new String(bytes, 0, numberBytesRead));
            numberBytesRead = inputStream.read(bytes);
        }
        inputStream.close();
        return out.toString();
    }

    public static void a(Closeable stream) {
        if (stream != null) {
            try {
                stream.close();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }

    public static String a(Context context) {
        ee.a(context);
        if (Looper.myLooper() == Looper.getMainLooper()) {
            String userAgent = new WebView(context).getSettings().getUserAgentString();
            return userAgent;
        }
        String userAgent2 = a;
        return userAgent2;
    }
}
