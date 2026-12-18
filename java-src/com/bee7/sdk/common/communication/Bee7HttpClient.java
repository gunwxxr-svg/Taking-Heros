package com.bee7.sdk.common.communication;

import com.bee7.sdk.common.util.Utils;
import com.bee7.sdk.publisher.AppOfferStartException;
import com.outfit7.funnetworks.util.MyHttpResponse;
import com.outfit7.funnetworks.util.RESTClient;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.utils.Logger;
import com.smaato.soma.bannerutilities.constant.Values;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.HashMap;
import java.util.Map;
import java.util.zip.GZIPInputStream;

/* JADX INFO: loaded from: classes2.dex */
public class Bee7HttpClient {
    String TAG = getClass().getName();
    private int connectionTimeout = 10000;
    private int soTimeout;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX INFO: loaded from: classes4.dex */
    public static final class HttpMethod {
        private static final /* synthetic */ HttpMethod[] $VALUES = null;
        public static final HttpMethod GET = null;
        public static final HttpMethod POST = null;

        static {
            Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/sdk/common/communication/Bee7HttpClient$HttpMethod;-><clinit>()V");
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.bee7", "Lcom/bee7/sdk/common/communication/Bee7HttpClient$HttpMethod;-><clinit>()V");
            safedk_Bee7HttpClient$HttpMethod_clinit_6a4213cfed23e72aef10bc2c9473f050();
            startTimeStats.stopMeasure("Lcom/bee7/sdk/common/communication/Bee7HttpClient$HttpMethod;-><clinit>()V");
        }

        private HttpMethod(String str, int i) {
            super(str, i);
        }

        public static HttpMethod valueOf(String name) {
            return (HttpMethod) Enum.valueOf(HttpMethod.class, name);
        }

        public static HttpMethod[] values() {
            return (HttpMethod[]) $VALUES.clone();
        }

        static void safedk_Bee7HttpClient$HttpMethod_clinit_6a4213cfed23e72aef10bc2c9473f050() {
            GET = new HttpMethod(Values.GET, 0);
            POST = new HttpMethod(Values.POST, 1);
            $VALUES = new HttpMethod[]{GET, POST};
        }
    }

    public static class HttpRequest {
        private String agent;
        private Map<String, String> headerParameters;
        private HttpMethod httpMethod;
        private String jsonEntity;
        private final URL url;

        public HttpRequest(String url) throws MalformedURLException {
            this(url, HttpMethod.GET, null);
        }

        public HttpRequest(String url, HttpMethod httpMethod, String agent) throws MalformedURLException {
            this.url = new URL(url);
            this.headerParameters = new HashMap();
            this.httpMethod = httpMethod;
            this.agent = agent;
            if (agent == null) {
                this.agent = getDefaultAgent();
            }
        }

        public void setHeader(String var1, String var2) {
            this.headerParameters.put(var1, var2);
        }

        public String getMethod() {
            return this.httpMethod.toString();
        }

        public HttpMethod getHttpMethod() {
            return this.httpMethod;
        }

        public URL getUrl() {
            return this.url;
        }

        public Map<String, String> getHeaderParameters() {
            return this.headerParameters;
        }

        public void setEntity(String jsonEntity) {
            this.jsonEntity = jsonEntity;
        }

        public String getJsonEntity() {
            return this.jsonEntity;
        }

        public String getAgent() {
            return this.agent;
        }

        /* JADX WARN: Code duplicated, block: B:14:0x0030 A[DONT_GENERATE] */
        /* JADX WARN: Code duplicated, block: B:7:0x0011 A[DONT_GENERATE] */
        protected String getDefaultAgent() {
            String agent = null;
            try {
                agent = System.getProperty("http.agent");
            } catch (Exception e) {
                com.bee7.sdk.common.util.Logger.debug("HttpRequest", e, "Exception retrieving user agent: {0}", e.getMessage());
            } finally {
                if (agent == null || agent.length() > 10000) {
                    Utils.getPlatform();
                }
            }
            return agent;
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    public static class HttpResponse {
        private byte[] byteArray;
        private int statusCode;

        public int getStatusCode() {
            return this.statusCode;
        }

        public void setStatusCode(int statusCode) {
            this.statusCode = statusCode;
        }

        public byte[] getByteArray() {
            return this.byteArray;
        }

        public void setByteArray(byte[] byteArray) {
            this.byteArray = byteArray;
        }

        public String getContentString() {
            return new String(this.byteArray);
        }
    }

    public void setConnectionTimeout(int connectionTimeout) {
        this.connectionTimeout = connectionTimeout;
    }

    public void setSoTimeout(int soTimeout) {
        this.soTimeout = soTimeout;
    }

    public HttpResponse execute(HttpRequest request) throws AppOfferStartException, IOException {
        com.bee7.sdk.common.util.Logger.debug(this.TAG, "execute request", new Object[0]);
        if (request != null && request.getUrl() != null) {
            StringBuilder error = new StringBuilder();
            try {
                String body = request.getJsonEntity();
                if (body == null && request.getHttpMethod() == HttpMethod.POST) {
                    body = "";
                }
                MyHttpResponse myResponse = RESTClient.getResponse(request.getUrl().toString(), body, request.getHttpMethod() == HttpMethod.POST ? RESTClient.RequestType.POST : RESTClient.RequestType.GET, request.getAgent(), error, Integer.valueOf(this.connectionTimeout), request.getHeaderParameters());
                HttpResponse response = new HttpResponse();
                if (myResponse != null) {
                    try {
                        response.setStatusCode(myResponse.getResponseCode());
                        if (myResponse.getResponse() != null) {
                            InputStream is = myResponse.getResponse();
                            String contentEncoding = myResponse.getHeaderContentEncoding();
                            if (contentEncoding != null && contentEncoding.equalsIgnoreCase(RESTClient.GZIP)) {
                                is = new GZIPInputStream(is);
                            }
                            response.setByteArray(readBytes(is));
                        }
                        myResponse.closeConnection();
                    } catch (Throwable th) {
                        myResponse.closeConnection();
                        throw th;
                    }
                }
                com.bee7.sdk.common.util.Logger.debug(this.TAG, "Done", new Object[0]);
                return response;
            } catch (Exception e) {
                throw new Bee7HttpClientException(0, e.getMessage());
            }
        }
        return null;
    }

    public byte[] readBytes(InputStream inputStream) throws IOException {
        ByteArrayOutputStream byteBuffer = new ByteArrayOutputStream();
        byte[] buffer = new byte[1024];
        while (true) {
            int len = inputStream.read(buffer);
            if (len != -1) {
                byteBuffer.write(buffer, 0, len);
            } else {
                return byteBuffer.toByteArray();
            }
        }
    }
}
