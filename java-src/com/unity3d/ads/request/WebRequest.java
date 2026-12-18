package com.unity3d.ads.request;

import com.ironsource.sdk.constants.Constants;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.partials.UnityAdsFilesBridge;
import com.safedk.android.internal.partials.UnityAdsNetworkBridge;
import com.safedk.android.utils.Logger;
import com.smaato.soma.bannerutilities.constant.Values;
import com.unity3d.ads.log.DeviceLog;
import java.io.BufferedInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.ProtocolException;
import java.net.URL;
import java.util.List;
import java.util.Map;
import javax.net.ssl.HttpsURLConnection;

/* JADX INFO: loaded from: classes4.dex */
public class WebRequest {
    private String _body;
    private boolean _canceled;
    private int _connectTimeout;
    private long _contentLength;
    private Map<String, List<String>> _headers;
    private IWebRequestProgressListener _progressListener;
    private int _readTimeout;
    private String _requestType;
    private int _responseCode;
    private Map<String, List<String>> _responseHeaders;
    private URL _url;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX INFO: loaded from: classes3.dex */
    public static final class RequestType {
        private static final /* synthetic */ RequestType[] $VALUES = null;
        public static final RequestType GET = null;
        public static final RequestType HEAD = null;
        public static final RequestType POST = null;

        static {
            Logger.d("UnityAds|SafeDK: Execution> Lcom/unity3d/ads/request/WebRequest$RequestType;-><clinit>()V");
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.unity3d.ads", "Lcom/unity3d/ads/request/WebRequest$RequestType;-><clinit>()V");
            safedk_WebRequest$RequestType_clinit_35e93389572fd5125de28e27eeb9e524();
            startTimeStats.stopMeasure("Lcom/unity3d/ads/request/WebRequest$RequestType;-><clinit>()V");
        }

        private RequestType(String str, int i) {
            super(str, i);
        }

        public static RequestType valueOf(String name) {
            return (RequestType) Enum.valueOf(RequestType.class, name);
        }

        public static RequestType[] values() {
            return (RequestType[]) $VALUES.clone();
        }

        static void safedk_WebRequest$RequestType_clinit_35e93389572fd5125de28e27eeb9e524() {
            POST = new RequestType(Values.POST, 0);
            GET = new RequestType(Values.GET, 1);
            HEAD = new RequestType("HEAD", 2);
            $VALUES = new RequestType[]{POST, GET, HEAD};
        }
    }

    public WebRequest(String url, String requestType, Map<String, List<String>> headers) throws MalformedURLException {
        this(url, requestType, headers, 30000, 30000);
    }

    public WebRequest(String url, String requestType, Map<String, List<String>> headers, int connectTimeout, int readTimeout) throws MalformedURLException {
        this._requestType = RequestType.GET.name();
        this._responseCode = -1;
        this._contentLength = -1L;
        this._canceled = false;
        this._url = new URL(url);
        this._requestType = requestType;
        this._headers = headers;
        this._connectTimeout = connectTimeout;
        this._readTimeout = readTimeout;
    }

    public void cancel() {
        this._canceled = true;
    }

    public boolean isCanceled() {
        return this._canceled;
    }

    public URL getUrl() {
        return this._url;
    }

    public String getRequestType() {
        return this._requestType;
    }

    public String getBody() {
        return this._body;
    }

    public void setBody(String body) {
        this._body = body;
    }

    public String getQuery() {
        if (this._url != null) {
            return this._url.getQuery();
        }
        return null;
    }

    public Map<String, List<String>> getResponseHeaders() {
        return this._responseHeaders;
    }

    public Map<String, List<String>> getHeaders() {
        return this._headers;
    }

    public int getResponseCode() {
        return this._responseCode;
    }

    public long getContentLength() {
        return this._contentLength;
    }

    public int getConnectTimeout() {
        return this._connectTimeout;
    }

    public void setConnectTimeout(int timeout) {
        this._connectTimeout = timeout;
    }

    public int getReadTimeout() {
        return this._readTimeout;
    }

    public void setReadTimeout(int readTimeout) {
        this._readTimeout = readTimeout;
    }

    public void setProgressListener(IWebRequestProgressListener listener) {
        this._progressListener = listener;
    }

    public long makeStreamRequest(OutputStream outputStream) throws Exception {
        InputStream input;
        HttpURLConnection connection = getHttpUrlConnectionWithHeaders();
        connection.setDoInput(true);
        if (getRequestType().equals(RequestType.POST.name())) {
            connection.setDoOutput(true);
            PrintWriter pout = null;
            try {
                try {
                    PrintWriter pout2 = UnityAdsFilesBridge.printWriterCtor(new OutputStreamWriter(UnityAdsNetworkBridge.urlConnectionGetOutputStream(connection), "UTF-8"), true);
                    try {
                        if (getBody() == null) {
                            pout2.print(getQuery());
                        } else {
                            pout2.print(getBody());
                        }
                        pout2.flush();
                        if (pout2 != null) {
                            try {
                                pout2.close();
                            } catch (Exception e) {
                                DeviceLog.exception("Error closing writer", e);
                                throw e;
                            }
                        }
                    } catch (IOException e2) {
                        e = e2;
                        pout = pout2;
                        DeviceLog.exception("Error while writing POST params", e);
                        throw new NetworkIOException("Error writing POST params: " + e.getMessage());
                    } catch (Throwable th) {
                        th = th;
                        pout = pout2;
                        if (pout != null) {
                            try {
                                pout.close();
                            } catch (Exception e3) {
                                DeviceLog.exception("Error closing writer", e3);
                                throw e3;
                            }
                        }
                        throw th;
                    }
                } catch (IOException e4) {
                    e = e4;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        }
        try {
            this._responseCode = UnityAdsNetworkBridge.httpUrlConnectionGetResponseCode(connection);
            this._contentLength = connection.getContentLength();
            if (connection.getHeaderFields() != null) {
                this._responseHeaders = connection.getHeaderFields();
            }
            try {
                input = UnityAdsNetworkBridge.urlConnectionGetInputStream(connection);
            } catch (IOException e5) {
                input = connection.getErrorStream();
                if (input == null) {
                    throw new NetworkIOException("Can't open error stream: " + e5.getMessage());
                }
            }
            if (this._progressListener != null) {
                this._progressListener.onRequestStart(getUrl().toString(), this._contentLength, this._responseCode, this._responseHeaders);
            }
            BufferedInputStream binput = new BufferedInputStream(input);
            int bytesRead = 0;
            long total = 0;
            byte[] readTarget = new byte[4096];
            while (!isCanceled() && bytesRead != -1) {
                try {
                    bytesRead = binput.read(readTarget);
                    if (bytesRead > 0) {
                        outputStream.write(readTarget, 0, bytesRead);
                        total += (long) bytesRead;
                        if (this._progressListener != null) {
                            this._progressListener.onRequestProgress(getUrl().toString(), total, this._contentLength);
                        }
                    }
                } catch (IOException e6) {
                    throw new NetworkIOException("Network exception: " + e6.getMessage());
                }
            }
            UnityAdsNetworkBridge.httpUrlConnectionDisconnect(connection);
            outputStream.flush();
            return total;
        } catch (IOException | RuntimeException e7) {
            throw new NetworkIOException("Response code: " + e7.getMessage());
        }
    }

    public String makeRequest() throws Exception {
        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        makeStreamRequest(baos);
        return baos.toString("UTF-8");
    }

    private HttpURLConnection getHttpUrlConnectionWithHeaders() throws NetworkIOException {
        HttpURLConnection connection;
        if (getUrl().toString().startsWith("https://")) {
            try {
                connection = (HttpsURLConnection) UnityAdsNetworkBridge.urlOpenConnection(getUrl());
            } catch (IOException e) {
                throw new NetworkIOException("Open HTTPS connection: " + e.getMessage());
            }
        } else {
            try {
                connection = (HttpURLConnection) UnityAdsNetworkBridge.urlOpenConnection(getUrl());
            } catch (IOException e2) {
                throw new NetworkIOException("Open HTTP connection: " + e2.getMessage());
            }
        }
        connection.setInstanceFollowRedirects(false);
        connection.setConnectTimeout(getConnectTimeout());
        connection.setReadTimeout(getReadTimeout());
        try {
            connection.setRequestMethod(getRequestType());
            if (getHeaders() != null && getHeaders().size() > 0) {
                for (String k : getHeaders().keySet()) {
                    for (String value : getHeaders().get(k)) {
                        DeviceLog.debug("Setting header: " + k + Constants.RequestParameters.EQUAL + value);
                        connection.setRequestProperty(k, value);
                    }
                }
            }
            return connection;
        } catch (ProtocolException e3) {
            throw new NetworkIOException("Set Request Method: " + getRequestType() + ", " + e3.getMessage());
        }
    }
}
