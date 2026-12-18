package com.outfit7.funnetworks.util;

import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.ironsource.mediationsdk.utils.ServerResponseWrapper;
import com.outfit7.funnetworks.FunNetworks;
import com.outfit7.funnetworks.agegate.AgeGateInfo;
import com.outfit7.funnetworks.exceptions.NonFatalReporting;
import com.safedk.android.analytics.brandsafety.b;
import com.smaato.soma.bannerutilities.constant.Values;
import java.io.BufferedInputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TimeZone;
import java.util.zip.GZIPInputStream;
import java.util.zip.ZipInputStream;
import org.codehaus.jackson.util.MinimalPrettyPrinter;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class RESTClient {
    private static final int BUFFER_SIZE = 4096;
    public static final String GZIP = "gzip";
    private static final String HEADER_ACCEPT_ENCODING = "Accept-Encoding";
    private static final String HEADER_CONTENT_ENCODING = "Content-Encoding";
    private static final String HEADER_CONTENT_TYPE = "Content-Type";
    private static final String HEADER_LOCATION = "Location";
    private static final String HEADER_USER_AGENT = "User-Agent";
    private static final int TIMEOUT = 10000;
    private static final int TIMEOUT_DEV = 60000;
    private static final String UTF8 = "UTF-8";

    public enum RequestType {
        GET,
        POST,
        PUT,
        DELETE
    }

    public static MyHttpResponse getResponse(String url) throws Exception {
        return getResponse(url, new StringBuilder());
    }

    public static MyHttpResponse getResponse(String url, boolean followRedirect) throws Exception {
        return getResponse(url, null, RequestType.GET, FunNetworks.getUserAgent(), new StringBuilder(), null, null, followRedirect);
    }

    public static MyHttpResponse getResponse(String url, StringBuilder err) throws Exception {
        return getResponse(url, null, RequestType.GET, FunNetworks.getUserAgent(), err);
    }

    public static MyHttpResponse getResponse(String url, String body, RequestType requestType, String userAgent) throws Exception {
        return getResponse(url, body, requestType, userAgent, new StringBuilder());
    }

    public static MyHttpResponse getResponse(String url, String body, RequestType requestType, String userAgent, StringBuilder err) throws Exception {
        return getResponse(url, body, requestType, userAgent, err, null, null);
    }

    public static MyHttpResponse getResponse(String url, String body, RequestType requestType, String userAgent, StringBuilder err, Integer timeout, Map<String, String> extraHeaders) throws Exception {
        return getResponse(url, body, requestType, userAgent, err, timeout, extraHeaders, true);
    }

    public static MyHttpResponse getResponse(String url, String body, RequestType requestType, String userAgent, StringBuilder err, Integer timeout, Map<String, String> extraHeaders, boolean followRedirect) throws Exception {
        int iIntValue;
        MyHttpResponse httpResponse = new MyHttpResponse();
        try {
            if (timeout != null) {
                iIntValue = timeout.intValue();
            } else {
                iIntValue = !FunNetworks.useDevelServer() ? 10000 : TIMEOUT_DEV;
            }
            Integer timeout2 = Integer.valueOf(iIntValue);
            URL requestUrl = new URL(url);
            HttpURLConnection urlConnection = (HttpURLConnection) requestUrl.openConnection();
            urlConnection.setInstanceFollowRedirects(followRedirect);
            urlConnection.setReadTimeout(timeout2.intValue());
            urlConnection.setConnectTimeout(timeout2.intValue());
            urlConnection.setRequestProperty("User-Agent", userAgent + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + GZIP);
            urlConnection.setRequestProperty(HEADER_ACCEPT_ENCODING, GZIP);
            if (extraHeaders != null && !extraHeaders.isEmpty()) {
                for (Map.Entry<String, String> entry : extraHeaders.entrySet()) {
                    urlConnection.setRequestProperty(entry.getKey(), entry.getValue());
                }
            }
            if (requestType == RequestType.GET) {
                urlConnection.setRequestMethod(Values.GET);
            } else if (requestType == RequestType.DELETE) {
                urlConnection.setRequestMethod("DELETE");
            } else {
                if (requestType == RequestType.POST) {
                    urlConnection.setRequestMethod(Values.POST);
                } else if (requestType == RequestType.PUT) {
                    urlConnection.setRequestMethod("PUT");
                }
                if (body != null) {
                    urlConnection.setDoOutput(true);
                    urlConnection.setChunkedStreamingMode(0);
                    OutputStream os = urlConnection.getOutputStream();
                    OutputStreamWriter osw = new OutputStreamWriter(os, "UTF-8");
                    osw.write(body);
                    osw.flush();
                    osw.close();
                    os.close();
                }
                if (url.contains(".jsp")) {
                    urlConnection.setRequestProperty(HEADER_CONTENT_TYPE, "application/x-www-form-urlencoded");
                }
            }
            int responseCode = urlConnection.getResponseCode();
            if (err.length() != 0) {
                err.append(';');
            }
            err.append(urlConnection.getResponseMessage());
            httpResponse.setUrlConnection(urlConnection);
            httpResponse.setResponseCode(responseCode);
            httpResponse.setResponseMessage(urlConnection.getResponseMessage());
            httpResponse.setHeaderContentEncoding(urlConnection.getHeaderField(HEADER_CONTENT_ENCODING));
            httpResponse.setHeaderLocation(urlConnection.getHeaderField(HEADER_LOCATION));
            httpResponse.setHeaderFieldList(urlConnection.getHeaderFields());
            httpResponse.setStatusLine(urlConnection.getHeaderFields().get(null).get(0));
            httpResponse.setContentLength(urlConnection.getContentLength());
            if (responseCode >= 400) {
                httpResponse.setError(urlConnection.getErrorStream());
            } else {
                httpResponse.setResponse(urlConnection.getInputStream());
            }
            return httpResponse;
        } catch (Exception e) {
            err.append(e);
            throw e;
        }
    }

    public static String getString(String url) throws Exception {
        return getString(url, null);
    }

    public static String getString(String url, String body) throws Exception {
        return getString(url, body, body == null ? RequestType.GET : RequestType.POST, FunNetworks.getUserAgent());
    }

    public static String getString(String url, String body, RequestType requestType, String userAgent) throws Exception {
        return getString(url, body, requestType, userAgent, new StringBuilder());
    }

    public static String getString(String url, String body, RequestType requestType, String userAgent, StringBuilder err) throws Exception {
        return getString(url, body, requestType, userAgent, err, false);
    }

    public static String getString(String url, String body, RequestType requestType, String userAgent, StringBuilder err, boolean isZipped) throws Exception {
        return getString(url, body, requestType, userAgent, err, isZipped, null);
    }

    public static String getString(String url, String body, RequestType requestType, String userAgent, StringBuilder err, boolean isZipped, Map<String, String> extraHeaders) throws Exception {
        return getString(url, body, requestType, userAgent, err, isZipped, extraHeaders, false);
    }

    public static String getString(String url, String body, RequestType requestType, String userAgent, StringBuilder err, boolean isZipped, Map<String, String> extraHeaders, boolean want200OK) throws Exception {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(4096);
        MyHttpResponse response = null;
        try {
            byte[] buffer = new byte[4096];
            response = getResponse(url, body, requestType, userAgent, err, null, extraHeaders);
            int response_code = response.getResponseCode();
            if (response.getResponse() != null) {
                InputStream is = response.getResponse();
                String contentEncoding = response.getHeaderContentEncoding();
                if (contentEncoding != null && contentEncoding.equalsIgnoreCase(GZIP)) {
                    is = new GZIPInputStream(is);
                }
                BufferedInputStream bis = new BufferedInputStream(is, 4096);
                if (isZipped) {
                    ZipInputStream zis = new ZipInputStream(bis);
                    while (zis.getNextEntry() != null) {
                        try {
                            while (true) {
                                int count = zis.read(buffer);
                                if (count != -1) {
                                    byteArrayOutputStream.write(buffer, 0, count);
                                }
                            }
                        } catch (Throwable th) {
                            zis.close();
                            throw th;
                        }
                    }
                    zis.close();
                } else {
                    while (true) {
                        try {
                            int bytesRead = bis.read(buffer);
                            if (bytesRead == -1) {
                                break;
                            }
                            byteArrayOutputStream.write(buffer, 0, bytesRead);
                        } catch (Throwable th2) {
                            bis.close();
                            throw th2;
                        }
                    }
                    bis.close();
                }
            }
            byteArrayOutputStream.close();
            if (response != null) {
                response.closeConnection();
            }
            if (want200OK && response_code != 200) {
                HashMap<String, String> extras = new HashMap<>();
                extras.put("request_url", url);
                extras.put("request_body", body);
                extras.put(b.e, String.valueOf(response_code));
                extras.put(ServerResponseWrapper.RESPONSE_FIELD, byteArrayOutputStream.toString());
                NonFatalReporting.postNonFatalException(new RuntimeException("Bad response, code: " + response_code), extras);
                return null;
            }
            return byteArrayOutputStream.toString("UTF-8");
        } catch (Throwable th3) {
            byteArrayOutputStream.close();
            if (response != null) {
                response.closeConnection();
            }
            throw th3;
        }
    }

    public static JSONObject getJSONObject(String url, String body, RequestType requestType, String userAgent) throws Exception {
        return getJSONObject(url, body, requestType, userAgent, new StringBuilder());
    }

    public static JSONObject getJSONObject(String url, String body, RequestType requestType, String userAgent, StringBuilder err) throws Exception {
        return getJSONObject(url, body, requestType, userAgent, err, false);
    }

    public static JSONObject getJSONObject(String url, String body, RequestType requestType, String userAgent, StringBuilder err, boolean wantZip) throws Exception {
        return getJSONObject(url, body, requestType, userAgent, err, wantZip, null);
    }

    public static JSONObject getJSONObject(String url, String body, RequestType requestType, String userAgent, StringBuilder err, boolean wantZip, Map<String, String> extraHeaders) throws Exception {
        return getJSONObject(url, body, requestType, userAgent, err, wantZip, extraHeaders, false);
    }

    public static JSONObject getJSONObject(String url, String body, RequestType requestType, String userAgent, StringBuilder err, boolean wantZip, Map<String, String> extraHeaders, boolean want200OK) throws Exception {
        String s = getString(url, body, requestType, userAgent, err, wantZip, extraHeaders, want200OK);
        return new JSONObject(s);
    }

    private static String[] JSONArrayToStringArray(JSONArray arr, boolean unique) {
        String[] stringArray;
        int arrayLength = arr.length();
        if (!unique) {
            stringArray = new String[arrayLength];
            for (int i = 0; i < arrayLength; i++) {
                try {
                    stringArray[i] = arr.getString(i);
                } catch (Exception e) {
                }
            }
        } else {
            List<String> temp = new ArrayList<>();
            for (int i2 = 0; i2 < arrayLength; i2++) {
                try {
                    if (!temp.contains(arr.getString(i2))) {
                        temp.add(arr.getString(i2));
                    }
                } catch (Exception e2) {
                }
            }
            stringArray = new String[temp.size()];
            for (int i3 = 0; i3 < temp.size(); i3++) {
                stringArray[i3] = temp.get(i3);
            }
        }
        return stringArray;
    }

    private static int[] JSONArrayToIntArray(JSONArray arr) {
        int arrayLength = arr.length();
        int[] intArray = new int[arrayLength];
        for (int i = 0; i < arrayLength; i++) {
            try {
                intArray[i] = arr.getInt(i);
            } catch (Exception e) {
            }
        }
        return intArray;
    }

    public static String[] JSONArrayOrStringToStringArray(JSONObject obj, String key, boolean unique) {
        try {
            return JSONArrayToStringArray(obj.getJSONArray(key), unique);
        } catch (Exception e) {
            try {
                return new String[]{obj.getString(key)};
            } catch (Exception e2) {
                return new String[0];
            }
        }
    }

    public static int[] JSONArrayOrIntToIntArray(JSONObject obj, String key) {
        try {
            return JSONArrayToIntArray(obj.getJSONArray(key));
        } catch (Exception e) {
            try {
                return new int[]{obj.getInt(key)};
            } catch (Exception e2) {
                return new int[0];
            }
        }
    }

    public static JSONArray JSONArrayOrJSONObjectToJSONArray(JSONObject obj, String key) {
        try {
            return obj.getJSONArray(key);
        } catch (Exception e) {
            try {
                return new JSONArray().put(obj.getJSONObject(key));
            } catch (Exception e2) {
                try {
                    return new JSONArray().put(obj.getString(key));
                } catch (Exception e3) {
                    return new JSONArray();
                }
            }
        }
    }

    public static JSONObject findJSONObjectWithId(JSONArray arr, String key, String value) {
        int arrayLength = arr.length();
        for (int i = 0; i < arrayLength; i++) {
            try {
                if (arr.getJSONObject(i).getString(key).equals(value)) {
                    return arr.getJSONObject(i);
                }
            } catch (Exception e) {
            }
        }
        return null;
    }

    public static String getCommonQueryParams(Context context, String signatureMagic) {
        return getCommonQueryParams(context, signatureMagic, null);
    }

    public static String getCommonQueryParams(Context context, String signatureMagic, String packageName) {
        Uri.Builder builder = new Uri.Builder();
        try {
            long timestamp = System.currentTimeMillis();
            String userId = FunNetworks.getUDID();
            String platform = FunNetworks.getPlatformUrlPath();
            String signature = Util.SHA1(userId + timestamp + signatureMagic);
            if (TextUtils.isEmpty(packageName)) {
                packageName = context.getPackageName();
            }
            builder.appendQueryParameter("aId", packageName).appendQueryParameter("u", userId).appendQueryParameter("s", signature).appendQueryParameter("t", String.valueOf(timestamp)).appendQueryParameter("tZO", String.valueOf(TimeZone.getDefault().getRawOffset() / 1000)).appendQueryParameter("lC", Util.getO7LanguageCodeParam()).appendQueryParameter("aV", Util.getVersionName(context)).appendQueryParameter("lV", FunNetworks.LIBRARY_VERSION).appendQueryParameter(TtmlNode.TAG_P, platform).appendQueryParameter("dM", Build.MODEL).appendQueryParameter("aGP", String.valueOf(AgeGateInfo.getStoredAgeGatePassed(context))).appendQueryParameter("oV", Build.VERSION.RELEASE);
            if (!TextUtils.isEmpty(FunNetworks.getAccountId())) {
                builder.appendQueryParameter("acId", FunNetworks.getAccountId());
            }
        } catch (Exception e) {
            Logger.error("RESTClient", "getCommonQueryParams", (Throwable) e);
        }
        return builder.build().toString();
    }
}
