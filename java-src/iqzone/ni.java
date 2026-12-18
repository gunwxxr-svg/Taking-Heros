package iqzone;

import com.applovin.sdk.AppLovinErrorCodes;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.IQzoneNetworkBridge;
import com.smaato.soma.bannerutilities.constant.Values;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.ProtocolException;
import java.net.URL;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* JADX INFO: compiled from: WebUtil.java */
/* JADX INFO: loaded from: classes4.dex */
public class ni {
    private static final Logger a = null;

    static {
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Liqzone/ni;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.IQzone")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.IQzone", "Liqzone/ni;-><clinit>()V");
            safedk_ni_clinit_bdcc9fc76696de729823c594ef78679e();
            startTimeStats.stopMeasure("Liqzone/ni;-><clinit>()V");
        }
    }

    static void safedk_ni_clinit_bdcc9fc76696de729823c594ef78679e() {
        a = LoggerFactory.getLogger(ni.class);
    }

    public static String a(URL url, Map<String, String> headers) throws IOException, nc {
        return new String(b(url, headers));
    }

    public static String a(URL url, Map<String, String> headers, int timeout) throws IOException, nc {
        return new String(b(url, headers, timeout));
    }

    public static byte[] b(URL url, Map<String, String> headers) throws IOException, nc {
        return b(url, headers, 30000);
    }

    public static byte[] b(URL url, Map<String, String> headers, int timeout) throws IOException, nc {
        try {
            HttpURLConnection connection = (HttpURLConnection) IQzoneNetworkBridge.urlOpenConnection(url);
            try {
                connection.setRequestMethod(Values.GET);
                connection.setReadTimeout(timeout);
                connection.setDoOutput(false);
                connection.setDoInput(true);
                for (Map.Entry<String, String> entry : headers.entrySet()) {
                    connection.addRequestProperty(entry.getKey(), entry.getValue());
                }
                IQzoneNetworkBridge.urlConnectionConnect(connection);
                ByteArrayOutputStream out = new ByteArrayOutputStream();
                InputStream in = IQzoneNetworkBridge.urlConnectionGetInputStream(connection);
                if (IQzoneNetworkBridge.httpUrlConnectionGetResponseCode(connection) == 401) {
                    throw new nc();
                }
                if (in != null) {
                    try {
                        ng.a(in, out);
                        in.close();
                        byte[] byteArray = out.toByteArray();
                        IQzoneNetworkBridge.httpUrlConnectionDisconnect(connection);
                        return byteArray;
                    } catch (Throwable th) {
                        in.close();
                        throw th;
                    }
                }
                throw new IOException("<WebUtil><1>Failed to get response");
            } catch (Throwable th2) {
                IQzoneNetworkBridge.httpUrlConnectionDisconnect(connection);
                throw th2;
            }
        } catch (MalformedURLException e) {
            a.error("<WebUtil><2>ERROR:", (Throwable) e);
            throw new IOException("<WebUtil><3>ERROR:");
        } catch (ProtocolException e2) {
            a.error("<WebUtil><4>ERROR:", (Throwable) e2);
            throw new IOException("<WebUtil><5>Error:");
        }
    }

    public static a a(URL url, Map<String, String> headers, String method, String body, int timeout) throws IOException, nc {
        a aVar;
        try {
            HttpURLConnection connection = (HttpURLConnection) IQzoneNetworkBridge.urlOpenConnection(url);
            try {
                connection.setReadTimeout(timeout);
                connection.setRequestMethod(method);
                for (Map.Entry<String, String> entry : headers.entrySet()) {
                    connection.addRequestProperty(entry.getKey(), entry.getValue());
                }
                connection.setDoInput(true);
                if (body != null && body.length() > 0) {
                    connection.setDoOutput(true);
                }
                if (body != null && body.length() > 0) {
                    OutputStream writing = IQzoneNetworkBridge.urlConnectionGetOutputStream(connection);
                    IQzoneNetworkBridge.urlConnectionConnect(connection);
                    try {
                        InputStream reading = new ByteArrayInputStream(body.getBytes("UTF-8"));
                        ng.a(reading, writing);
                        writing.close();
                    } catch (Throwable th) {
                        writing.close();
                        throw th;
                    }
                } else {
                    IQzoneNetworkBridge.urlConnectionConnect(connection);
                }
                int responseCode = IQzoneNetworkBridge.httpUrlConnectionGetResponseCode(connection);
                a.info("response code " + responseCode);
                if (responseCode == 401) {
                    throw new nc();
                }
                if (responseCode == 204) {
                    aVar = new a(new byte[0], connection.getHeaderFields(), AppLovinErrorCodes.NO_FILL);
                    IQzoneNetworkBridge.httpUrlConnectionDisconnect(connection);
                } else {
                    ByteArrayOutputStream out = new ByteArrayOutputStream();
                    InputStream in = IQzoneNetworkBridge.urlConnectionGetInputStream(connection);
                    if (in != null) {
                        try {
                            ng.a(in, out);
                            in.close();
                            aVar = new a(out.toByteArray(), connection.getHeaderFields(), IQzoneNetworkBridge.httpUrlConnectionGetResponseCode(connection));
                            IQzoneNetworkBridge.httpUrlConnectionDisconnect(connection);
                        } catch (Throwable th2) {
                            in.close();
                            throw th2;
                        }
                    } else {
                        throw new IOException("<WebUtil><1>Failed to get response");
                    }
                }
                return aVar;
            } catch (Throwable th3) {
                IQzoneNetworkBridge.httpUrlConnectionDisconnect(connection);
                throw th3;
            }
        } catch (MalformedURLException e) {
            a.error("<WebUtil><2>ERROR:", (Throwable) e);
            throw new IOException("<WebUtil><3>ERROR:");
        } catch (ProtocolException e2) {
            a.error("<WebUtil><4>ERROR:", (Throwable) e2);
            throw new IOException("<WebUtil><5>Error:");
        }
    }

    public static InputStream c(URL url, Map<String, String> headers) throws IOException, nc {
        try {
            final HttpURLConnection connection = (HttpURLConnection) IQzoneNetworkBridge.urlOpenConnection(url);
            connection.setRequestMethod(Values.GET);
            connection.setReadTimeout(30000);
            connection.setDoOutput(false);
            connection.setDoInput(true);
            for (Map.Entry<String, String> entry : headers.entrySet()) {
                connection.addRequestProperty(entry.getKey(), entry.getValue());
            }
            IQzoneNetworkBridge.urlConnectionConnect(connection);
            if (IQzoneNetworkBridge.httpUrlConnectionGetResponseCode(connection) == 401) {
                throw new nc();
            }
            InputStream in = IQzoneNetworkBridge.urlConnectionGetInputStream(connection);
            return new lh(in) { // from class: iqzone.ni.1
                @Override // iqzone.lh, java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
                public void close() throws IOException {
                    super.close();
                    try {
                        IQzoneNetworkBridge.httpUrlConnectionDisconnect(connection);
                    } catch (Throwable t) {
                        ni.a.error("ERROR", t);
                    }
                }
            };
        } catch (MalformedURLException e) {
            a.error("<WebUtil><16>ERROR:", (Throwable) e);
            throw new IOException("<WebUtil><17>ERROR:");
        } catch (ProtocolException e2) {
            a.error("<WebUtil><18>ERROR:", (Throwable) e2);
            throw new IOException("<WebUtil><19>Error:");
        }
    }

    /* JADX INFO: compiled from: WebUtil.java */
    /* JADX INFO: loaded from: classes3.dex */
    public static class a {
        private final byte[] a;
        private final Map<String, List<String>> b = new HashMap();
        private final int c;

        public a(byte[] response, Map<String, List<String>> headers, int responseCode) {
            this.a = response;
            this.b.putAll(headers);
            this.c = responseCode;
        }

        public byte[] a() {
            return this.a;
        }

        public Map<String, List<String>> b() {
            return new HashMap(this.b);
        }
    }

    /* JADX INFO: compiled from: WebUtil.java */
    /* JADX INFO: loaded from: classes3.dex */
    public static class b {
        private final InputStream a;
        private final Map<String, List<String>> b = new HashMap();
        private final int c;

        public b(InputStream response, Map<String, List<String>> headers, int responseCode) {
            this.a = response;
            this.b.putAll(headers);
            this.c = responseCode;
        }

        public InputStream a() {
            return this.a;
        }
    }

    public static b d(URL url, Map<String, String> headers) throws IOException, nc {
        try {
            HttpURLConnection connection = (HttpURLConnection) IQzoneNetworkBridge.urlOpenConnection(url);
            connection.setRequestMethod(Values.GET);
            connection.setReadTimeout(30000);
            for (Map.Entry<String, String> entry : headers.entrySet()) {
                connection.addRequestProperty(entry.getKey(), entry.getValue());
            }
            IQzoneNetworkBridge.urlConnectionConnect(connection);
            if (IQzoneNetworkBridge.httpUrlConnectionGetResponseCode(connection) == 401) {
                throw new nc();
            }
            return new b(IQzoneNetworkBridge.urlConnectionGetInputStream(connection), connection.getHeaderFields(), IQzoneNetworkBridge.httpUrlConnectionGetResponseCode(connection));
        } catch (MalformedURLException e) {
            a.error("<WebUtil><16>ERROR:", (Throwable) e);
            throw new IOException("<WebUtil><17>ERROR:");
        } catch (ProtocolException e2) {
            a.error("<WebUtil><18>ERROR:", (Throwable) e2);
            throw new IOException("<WebUtil><19>Error:");
        }
    }
}
