package com.outfit7.ads.s2s.javascript;

import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import android.location.Location;
import android.location.LocationManager;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Handler;
import android.os.HandlerThread;
import android.provider.Settings;
import android.telephony.TelephonyManager;
import android.webkit.JavascriptInterface;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.facebook.ads.AudienceNetworkActivity;
import com.ironsource.sdk.constants.Constants;
import com.my.target.i;
import com.outfit7.ads.barcode.FingerprintPayload;
import com.outfit7.ads.configuration.BaseConfig;
import com.outfit7.ads.interfaces.O7LoadStatus;
import com.outfit7.ads.s2s.S2SAdapterEventCallback;
import com.outfit7.ads.s2s.javascript.interfaces.S2SBaseAdapterJSInfoProvider;
import com.outfit7.ads.s2s.javascript.interfaces.S2SBaseJSBridge;
import com.outfit7.ads.selectors.AdapterSkipReason;
import com.outfit7.ads.utils.AgeGateInfo;
import com.outfit7.ads.utils.O7AdInfo;
import com.outfit7.ads.utils.s2s.DeviceSizeProvider;
import com.outfit7.funnetworks.FunNetworks;
import com.outfit7.funnetworks.util.Logger;
import com.outfit7.funnetworks.util.MyHttpResponse;
import com.outfit7.funnetworks.util.RESTClient;
import com.outfit7.funnetworks.util.Util;
import com.outfit7.talkingfriends.gui.view.recordermenu.RecorderMenuView;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InterruptedIOException;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.net.Inet4Address;
import java.net.InetAddress;
import java.net.NetworkInterface;
import java.net.SocketException;
import java.net.URI;
import java.net.URLEncoder;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Date;
import java.util.Enumeration;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import java.util.TreeMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.zip.GZIPInputStream;
import o7.org.nexage.sourcekit.mraid.internal.MRAIDHtmlProcessor;

/* JADX INFO: loaded from: classes.dex */
public abstract class S2SBaseJSBridgeImpl implements S2SBaseJSBridge {
    private static final int S2S_VERSION = 102;
    private static final String TAG = Logger.createTag(S2SBaseJSBridgeImpl.class);
    private static Set<S2SBaseJSBridge> jsInterfaces = new HashSet();
    private static ExecutorService tpool = Executors.newFixedThreadPool(1);
    protected S2SAdapterEventCallback adapterEventCallback;
    protected S2SBaseAdapterJSInfoProvider adapterInfoProvider;
    private String baseUrl;
    private String beacon;
    private String[] clickTrackers;
    protected BaseConfig config;
    protected Context context;
    protected DeviceSizeProvider deviceSizeProvider;
    private int height;
    private String[] impressionTrackers;
    protected Handler uiHandler;
    private String userAgent;
    protected WebView webView;
    private int width;
    protected Handler workerHandler;
    protected Queue<String> results = new LinkedList();
    protected HandlerThread handlerThread = new HandlerThread("s2sq-" + hashCode());

    /* JADX INFO: loaded from: classes2.dex */
    public enum S2SResponseType {
        MRAID,
        VPAID,
        VAST
    }

    @JavascriptInterface
    public abstract int adHeight();

    @JavascriptInterface
    public abstract int adWidth();

    @JavascriptInterface
    public abstract void fail();

    @JavascriptInterface
    public abstract int screenHeight();

    @JavascriptInterface
    public abstract int screenWidth();

    public S2SBaseJSBridgeImpl(S2SBaseAdapterJSInfoProvider adapterInfoProvider, S2SAdapterEventCallback adapterEventCallback, Handler uiHandler, BaseConfig config, Context context, DeviceSizeProvider deviceSizeProvider) {
        this.handlerThread.start();
        this.workerHandler = new Handler(this.handlerThread.getLooper());
        this.adapterInfoProvider = adapterInfoProvider;
        this.adapterEventCallback = adapterEventCallback;
        this.uiHandler = uiHandler;
        this.config = config;
        this.context = context;
        this.deviceSizeProvider = deviceSizeProvider;
        pinJSInterface(this);
    }

    @Override // com.outfit7.ads.s2s.javascript.interfaces.S2SBaseJSBridge
    public void execJS(final Context context, final String content) {
        this.uiHandler.post(new Runnable() { // from class: com.outfit7.ads.s2s.javascript.S2SBaseJSBridgeImpl.1
            @Override // java.lang.Runnable
            public void run() {
                WebView wv = new WebView(context);
                wv.getSettings().setJavaScriptEnabled(true);
                Logger.debug(S2SBaseJSBridgeImpl.TAG, "new webView = %s", (Object) wv);
                wv.setWebViewClient(new WebViewClient() { // from class: com.outfit7.ads.s2s.javascript.S2SBaseJSBridgeImpl.1.1
                    @Override // android.webkit.WebViewClient
                    public boolean shouldOverrideUrlLoading(WebView view, String url) {
                        Logger.debug(S2SBaseJSBridgeImpl.TAG, "shouldOverrideUrlLoading = %s", (Object) url);
                        return true;
                    }
                });
                S2SBaseJSBridgeImpl.this.userAgent = wv.getSettings().getUserAgentString();
                S2SBaseJSBridgeImpl.this.webView = wv;
                wv.addJavascriptInterface(S2SBaseJSBridgeImpl.this, "o7s2s");
                wv.loadData("", AudienceNetworkActivity.WEBVIEW_MIME_TYPE, null);
                wv.loadDataWithBaseURL(null, content, AudienceNetworkActivity.WEBVIEW_MIME_TYPE, AudienceNetworkActivity.WEBVIEW_ENCODING, "");
            }
        });
    }

    @JavascriptInterface
    public void get(String url, String nextFunction) {
        post(url, null, null, nextFunction);
    }

    @JavascriptInterface
    public void post(final String url, final String[] headers, final String body, final String nextFunction) {
        String tempRequestTag = "post";
        boolean postRequest = true;
        if (headers == null && body == null) {
            postRequest = false;
            tempRequestTag = "get";
        } else if (Logger.isDebugEnabled()) {
            Logger.debug(TAG, "%s, headers = %s", "post", Arrays.asList(headers));
            Logger.debug(TAG, "%s, body = %s", "post", body);
        }
        final boolean isPostRequest = postRequest;
        Logger.debug(TAG, "%s, nextFunction = %s", tempRequestTag, nextFunction);
        Logger.debug(TAG, "%s, url = %s", tempRequestTag, url);
        final C1C c = new C1C();
        this.workerHandler.post(new Runnable() { // from class: com.outfit7.ads.s2s.javascript.S2SBaseJSBridgeImpl.2
            /* JADX WARN: Code duplicated, block: B:184:0x0129 A[EXC_TOP_SPLITTER, SYNTHETIC] */
            /* JADX WARN: Code duplicated, block: B:41:0x011f  */
            /* JADX WARN: Code duplicated, block: B:47:0x0137 A[Catch: all -> 0x03bd, TRY_LEAVE, TryCatch #12 {, blocks: (B:44:0x0129, B:45:0x012f, B:47:0x0137, B:151:0x03aa), top: B:184:0x0129 }] */
            @Override // java.lang.Runnable
            public void run() {
                IOException e;
                int i;
                MyHttpResponse response = null;
                try {
                    try {
                        Map<String, String> headerMap = new TreeMap<>();
                        if (isPostRequest && headers.length > 0 && headers.length % 2 == 0) {
                            for (int i2 = 0; i2 < headers.length; i2 += 2) {
                                headerMap.put(headers[i2], headers[i2 + 1]);
                            }
                        }
                        S2SBaseJSBridgeImpl.this.checkHostName(URI.create(url.toString()));
                        MyHttpResponse response2 = RESTClient.getResponse(url.toString(), body, isPostRequest ? RESTClient.RequestType.POST : RESTClient.RequestType.GET, FunNetworks.getUserAgent(), new StringBuilder(), Integer.valueOf((int) S2SBaseJSBridgeImpl.this.config.ad.connectionEstablishedTimeoutMilliseconds), headerMap);
                        Logger.debug(S2SBaseJSBridgeImpl.TAG, "statusLine = %s", (Object) response2.getStatusLine());
                        synchronized (S2SBaseJSBridgeImpl.this.results) {
                            S2SBaseJSBridgeImpl.this.results.offer(response2.getStatusLine());
                            c.nResults++;
                        }
                        Logger.debug(S2SBaseJSBridgeImpl.TAG, "statusCode = %s", (Object) Integer.valueOf(response2.getResponseCode()));
                        if (response2.getResponseCode() != 200) {
                            S2SBaseJSBridgeImpl.this.adapterEventCallback.adLoadFailed("status entity null", O7LoadStatus.OTHER);
                            if (response2 != null) {
                                response2.closeConnection();
                            }
                            synchronized (S2SBaseJSBridgeImpl.this.results) {
                                for (int i3 = c.nResults; i3 < c.expectedResults; i3++) {
                                    S2SBaseJSBridgeImpl.this.results.offer("O7ERROR");
                                }
                            }
                            S2SBaseJSBridgeImpl.this.uiHandler.post(new Runnable() { // from class: com.outfit7.ads.s2s.javascript.S2SBaseJSBridgeImpl.2.1
                                @Override // java.lang.Runnable
                                public void run() {
                                    try {
                                        if (!S2SBaseJSBridgeImpl.this.adapterEventCallback.isTimeoutCalled()) {
                                            Logger.debug(S2SBaseJSBridgeImpl.TAG, "+ loadUrl = %s", (Object) S2SBaseJSBridgeImpl.this.webView);
                                            S2SBaseJSBridgeImpl.this.webView.loadUrl("javascript:" + nextFunction + "();");
                                            Logger.debug(S2SBaseJSBridgeImpl.TAG, "- loadUrl");
                                            return;
                                        }
                                        throw new Error("timeout called");
                                    } catch (Throwable th) {
                                        S2SBaseJSBridgeImpl.this.fail();
                                        S2SBaseJSBridgeImpl.this.finish();
                                    }
                                }
                            });
                            return;
                        }
                        if (response2.getResponse() == null) {
                            S2SBaseJSBridgeImpl.this.adapterEventCallback.adLoadFailed("response.entity null", O7LoadStatus.NO_FILL);
                            if (response2 != null) {
                                response2.closeConnection();
                            }
                            synchronized (S2SBaseJSBridgeImpl.this.results) {
                                for (int i4 = c.nResults; i4 < c.expectedResults; i4++) {
                                    S2SBaseJSBridgeImpl.this.results.offer("O7ERROR");
                                }
                            }
                            S2SBaseJSBridgeImpl.this.uiHandler.post(new Runnable() { // from class: com.outfit7.ads.s2s.javascript.S2SBaseJSBridgeImpl.2.1
                                @Override // java.lang.Runnable
                                public void run() {
                                    try {
                                        if (!S2SBaseJSBridgeImpl.this.adapterEventCallback.isTimeoutCalled()) {
                                            Logger.debug(S2SBaseJSBridgeImpl.TAG, "+ loadUrl = %s", (Object) S2SBaseJSBridgeImpl.this.webView);
                                            S2SBaseJSBridgeImpl.this.webView.loadUrl("javascript:" + nextFunction + "();");
                                            Logger.debug(S2SBaseJSBridgeImpl.TAG, "- loadUrl");
                                            return;
                                        }
                                        throw new Error("timeout called");
                                    } catch (Throwable th) {
                                        S2SBaseJSBridgeImpl.this.fail();
                                        S2SBaseJSBridgeImpl.this.finish();
                                    }
                                }
                            });
                            return;
                        }
                        List<String> headers2 = new ArrayList<>();
                        for (Map.Entry<String, List<String>> entry : response2.getHeaderFieldList().entrySet()) {
                            String entryValues = entry.getValue().size() > 1 ? Constants.RequestParameters.LEFT_BRACKETS : "";
                            for (int i5 = 0; i5 < entry.getValue().size(); i5++) {
                                entryValues = entryValues + entry.getValue().get(i5);
                                if (i5 < entry.getValue().size() - 1) {
                                    entryValues = entryValues + ", ";
                                }
                            }
                            if (entry.getValue().size() > 1) {
                                entryValues = entryValues + Constants.RequestParameters.RIGHT_BRACKETS;
                            }
                            headers2.add((entry.getKey() != null ? entry.getKey() + ": " : "") + entryValues);
                        }
                        Logger.debug(S2SBaseJSBridgeImpl.TAG, "headers = %s", (Object) headers2);
                        synchronized (S2SBaseJSBridgeImpl.this.results) {
                            S2SBaseJSBridgeImpl.this.results.offer(headers2.toString());
                            c.nResults++;
                        }
                        String contentEncoding = response2.getHeaderContentEncoding();
                        String content = (contentEncoding == null || !contentEncoding.equalsIgnoreCase(RESTClient.GZIP)) ? S2SBaseJSBridgeImpl.this.getStringFromInputStream(response2.getResponse()) : S2SBaseJSBridgeImpl.this.unzipContent(response2.getResponse());
                        Logger.debug(S2SBaseJSBridgeImpl.TAG, "content = %s", (Object) content);
                        synchronized (S2SBaseJSBridgeImpl.this.results) {
                            S2SBaseJSBridgeImpl.this.results.offer(content);
                            c.nResults++;
                            c.adResponseWithoutHeaders = content;
                        }
                        if (response2 != null) {
                            response2.closeConnection();
                        }
                        synchronized (S2SBaseJSBridgeImpl.this.results) {
                            for (int i6 = c.nResults; i6 < c.expectedResults; i6++) {
                                S2SBaseJSBridgeImpl.this.results.offer("O7ERROR");
                            }
                        }
                        S2SBaseJSBridgeImpl.this.uiHandler.post(new Runnable() { // from class: com.outfit7.ads.s2s.javascript.S2SBaseJSBridgeImpl.2.1
                            @Override // java.lang.Runnable
                            public void run() {
                                try {
                                    if (!S2SBaseJSBridgeImpl.this.adapterEventCallback.isTimeoutCalled()) {
                                        Logger.debug(S2SBaseJSBridgeImpl.TAG, "+ loadUrl = %s", (Object) S2SBaseJSBridgeImpl.this.webView);
                                        S2SBaseJSBridgeImpl.this.webView.loadUrl("javascript:" + nextFunction + "();");
                                        Logger.debug(S2SBaseJSBridgeImpl.TAG, "- loadUrl");
                                        return;
                                    }
                                    throw new Error("timeout called");
                                } catch (Throwable th) {
                                    S2SBaseJSBridgeImpl.this.fail();
                                    S2SBaseJSBridgeImpl.this.finish();
                                }
                            }
                        });
                    } catch (InterruptedIOException e2) {
                        e = e2;
                        Logger.warning(S2SBaseJSBridgeImpl.TAG, "", (Throwable) e);
                        S2SBaseJSBridgeImpl.this.adapterEventCallback.adLoadFailed("socket/interrupted exception", O7LoadStatus.TIMEOUT);
                        if (0 != 0) {
                            response.closeConnection();
                        }
                        synchronized (S2SBaseJSBridgeImpl.this.results) {
                            for (i = c.nResults; i < c.expectedResults; i++) {
                                S2SBaseJSBridgeImpl.this.results.offer("O7ERROR");
                            }
                        }
                        S2SBaseJSBridgeImpl.this.uiHandler.post(new Runnable() { // from class: com.outfit7.ads.s2s.javascript.S2SBaseJSBridgeImpl.2.1
                            @Override // java.lang.Runnable
                            public void run() {
                                try {
                                    if (!S2SBaseJSBridgeImpl.this.adapterEventCallback.isTimeoutCalled()) {
                                        Logger.debug(S2SBaseJSBridgeImpl.TAG, "+ loadUrl = %s", (Object) S2SBaseJSBridgeImpl.this.webView);
                                        S2SBaseJSBridgeImpl.this.webView.loadUrl("javascript:" + nextFunction + "();");
                                        Logger.debug(S2SBaseJSBridgeImpl.TAG, "- loadUrl");
                                        return;
                                    }
                                    throw new Error("timeout called");
                                } catch (Throwable th) {
                                    S2SBaseJSBridgeImpl.this.fail();
                                    S2SBaseJSBridgeImpl.this.finish();
                                }
                            }
                        });
                    } catch (SocketException e3) {
                        e = e3;
                        Logger.warning(S2SBaseJSBridgeImpl.TAG, "", (Throwable) e);
                        S2SBaseJSBridgeImpl.this.adapterEventCallback.adLoadFailed("socket/interrupted exception", O7LoadStatus.TIMEOUT);
                        if (0 != 0) {
                            response.closeConnection();
                        }
                        synchronized (S2SBaseJSBridgeImpl.this.results) {
                            while (i < c.expectedResults) {
                                S2SBaseJSBridgeImpl.this.results.offer("O7ERROR");
                            }
                            S2SBaseJSBridgeImpl.this.uiHandler.post(new Runnable() { // from class: com.outfit7.ads.s2s.javascript.S2SBaseJSBridgeImpl.2.1
                                @Override // java.lang.Runnable
                                public void run() {
                                    try {
                                        if (!S2SBaseJSBridgeImpl.this.adapterEventCallback.isTimeoutCalled()) {
                                            Logger.debug(S2SBaseJSBridgeImpl.TAG, "+ loadUrl = %s", (Object) S2SBaseJSBridgeImpl.this.webView);
                                            S2SBaseJSBridgeImpl.this.webView.loadUrl("javascript:" + nextFunction + "();");
                                            Logger.debug(S2SBaseJSBridgeImpl.TAG, "- loadUrl");
                                            return;
                                        }
                                        throw new Error("timeout called");
                                    } catch (Throwable th) {
                                        S2SBaseJSBridgeImpl.this.fail();
                                        S2SBaseJSBridgeImpl.this.finish();
                                    }
                                }
                            });
                        }
                    } catch (Exception e4) {
                        Logger.warning(S2SBaseJSBridgeImpl.TAG, "", (Throwable) e4);
                        S2SBaseJSBridgeImpl.this.adapterEventCallback.adLoadFailed("http exception", O7LoadStatus.OTHER);
                        if (0 != 0) {
                            response.closeConnection();
                        }
                        synchronized (S2SBaseJSBridgeImpl.this.results) {
                            for (int i7 = c.nResults; i7 < c.expectedResults; i7++) {
                                S2SBaseJSBridgeImpl.this.results.offer("O7ERROR");
                            }
                            S2SBaseJSBridgeImpl.this.uiHandler.post(new Runnable() { // from class: com.outfit7.ads.s2s.javascript.S2SBaseJSBridgeImpl.2.1
                                @Override // java.lang.Runnable
                                public void run() {
                                    try {
                                        if (!S2SBaseJSBridgeImpl.this.adapterEventCallback.isTimeoutCalled()) {
                                            Logger.debug(S2SBaseJSBridgeImpl.TAG, "+ loadUrl = %s", (Object) S2SBaseJSBridgeImpl.this.webView);
                                            S2SBaseJSBridgeImpl.this.webView.loadUrl("javascript:" + nextFunction + "();");
                                            Logger.debug(S2SBaseJSBridgeImpl.TAG, "- loadUrl");
                                            return;
                                        }
                                        throw new Error("timeout called");
                                    } catch (Throwable th) {
                                        S2SBaseJSBridgeImpl.this.fail();
                                        S2SBaseJSBridgeImpl.this.finish();
                                    }
                                }
                            });
                        }
                    }
                } catch (Throwable th) {
                    if (0 != 0) {
                        response.closeConnection();
                    }
                    synchronized (S2SBaseJSBridgeImpl.this.results) {
                        for (int i8 = c.nResults; i8 < c.expectedResults; i8++) {
                            S2SBaseJSBridgeImpl.this.results.offer("O7ERROR");
                        }
                        S2SBaseJSBridgeImpl.this.uiHandler.post(new Runnable() { // from class: com.outfit7.ads.s2s.javascript.S2SBaseJSBridgeImpl.2.1
                            @Override // java.lang.Runnable
                            public void run() {
                                try {
                                    if (!S2SBaseJSBridgeImpl.this.adapterEventCallback.isTimeoutCalled()) {
                                        Logger.debug(S2SBaseJSBridgeImpl.TAG, "+ loadUrl = %s", (Object) S2SBaseJSBridgeImpl.this.webView);
                                        S2SBaseJSBridgeImpl.this.webView.loadUrl("javascript:" + nextFunction + "();");
                                        Logger.debug(S2SBaseJSBridgeImpl.TAG, "- loadUrl");
                                        return;
                                    }
                                    throw new Error("timeout called");
                                } catch (Throwable th2) {
                                    S2SBaseJSBridgeImpl.this.fail();
                                    S2SBaseJSBridgeImpl.this.finish();
                                }
                            }
                        });
                        throw th;
                    }
                }
            }
        });
    }

    /* JADX INFO: renamed from: com.outfit7.ads.s2s.javascript.S2SBaseJSBridgeImpl$1C, reason: invalid class name */
    /* JADX INFO: loaded from: classes4.dex */
    class C1C {
        String adResponseWithoutHeaders;
        int expectedResults = 3;
        int nResults = 0;

        C1C() {
        }
    }

    @JavascriptInterface
    public void storeAd(String adType, String content) {
        S2SResponseType responseType;
        Logger.debug(TAG, "storeAd()");
        switch (adType) {
            case "MRAID":
                responseType = S2SResponseType.MRAID;
                break;
            case "VPAID":
                responseType = S2SResponseType.VPAID;
                break;
            case "VAST":
                responseType = S2SResponseType.VAST;
                break;
            default:
                responseType = null;
                break;
        }
        if (responseType == null) {
            this.adapterEventCallback.adLoadFailed("storeAd responseType null", O7LoadStatus.OTHER);
        } else {
            this.adapterInfoProvider.setAdResponseAndType(responseType, content);
        }
    }

    @JavascriptInterface
    public void finish() {
        Logger.debug(TAG, "finish()");
        this.uiHandler.postDelayed(new Runnable() { // from class: com.outfit7.ads.s2s.javascript.S2SBaseJSBridgeImpl.3
            @Override // java.lang.Runnable
            public void run() {
                Logger.debug(S2SBaseJSBridgeImpl.TAG, "Destroying template WebView");
                if (S2SBaseJSBridgeImpl.this.handlerThread.isAlive()) {
                    Logger.debug(S2SBaseJSBridgeImpl.TAG, "destroy = %s", (Object) S2SBaseJSBridgeImpl.this.webView);
                    S2SBaseJSBridgeImpl.this.webView.destroy();
                    S2SBaseJSBridgeImpl.this.handlerThread.quit();
                    S2SBaseJSBridgeImpl.this.destroy();
                }
            }
        }, RecorderMenuView.RINGTONE_BUTTON_MIN_PRESSED_MS);
    }

    @JavascriptInterface
    public String getDeviceID() {
        String id = getAAID();
        if (id == null) {
            id = Util.getUniqueUserID(this.context);
        }
        Logger.debug(TAG, "getDeviceID = %s", (Object) id);
        return id;
    }

    @JavascriptInterface
    public String getIPAddress() {
        String ip = null;
        try {
            Enumeration<NetworkInterface> en = NetworkInterface.getNetworkInterfaces();
            while (en.hasMoreElements()) {
                NetworkInterface intf = en.nextElement();
                Enumeration<InetAddress> enumIpAddr = intf.getInetAddresses();
                while (enumIpAddr.hasMoreElements()) {
                    InetAddress inetAddress = enumIpAddr.nextElement();
                    if (!inetAddress.isLoopbackAddress() && (inetAddress instanceof Inet4Address)) {
                        ip = inetAddress.getHostAddress();
                    }
                }
            }
        } catch (SocketException e) {
        }
        Logger.debug(TAG, "ip = %s", (Object) ip);
        return ip;
    }

    @JavascriptInterface
    public String urlEncode(String param) {
        if (param == null) {
            return null;
        }
        return URLEncoder.encode(param);
    }

    @Override // com.outfit7.ads.s2s.javascript.interfaces.S2SBaseJSBridge
    @JavascriptInterface
    public String getUserAgent() {
        Logger.debug(TAG, "userAgent = %s", (Object) this.userAgent);
        return urlEncode(this.userAgent);
    }

    @JavascriptInterface
    public String getUserAgentUnencoded() {
        Logger.debug(TAG, "userAgent = %s", (Object) this.userAgent);
        return this.userAgent;
    }

    @JavascriptInterface
    public boolean isTestMode() {
        boolean testMode = this.adapterInfoProvider.isTestMode();
        Logger.debug(TAG, "isTestMode = %s", (Object) Boolean.valueOf(testMode));
        return testMode;
    }

    @JavascriptInterface
    public String getPackageName() {
        String pkg = this.context.getPackageName();
        Logger.debug(TAG, "package = %s", (Object) pkg);
        return pkg;
    }

    @JavascriptInterface
    public String getCountryCode() {
        String cc = this.config.clientCountryCode;
        Logger.debug(TAG, "cc = %s", (Object) cc);
        return cc;
    }

    @JavascriptInterface
    public String getSIMOperator() {
        TelephonyManager tm = (TelephonyManager) this.context.getSystemService("phone");
        String operator = tm.getSimOperator();
        Logger.debug(TAG, "SIM operator = %s", (Object) operator);
        return operator;
    }

    @JavascriptInterface
    public String getNetworkOperator() {
        TelephonyManager tm = (TelephonyManager) this.context.getSystemService("phone");
        String operator = tm.getNetworkOperator();
        Logger.debug(TAG, "Net operator = %s", (Object) operator);
        return operator;
    }

    @JavascriptInterface
    public String getConnTypeName() {
        ConnectivityManager cm = (ConnectivityManager) this.context.getSystemService("connectivity");
        NetworkInfo netInfo = cm.getActiveNetworkInfo();
        String type = null;
        if (netInfo != null) {
            type = netInfo.getTypeName();
        }
        Logger.debug(TAG, "getConnTypeName = %s", (Object) type);
        return type;
    }

    @JavascriptInterface
    public String getConnSubtypeName() {
        ConnectivityManager cm = (ConnectivityManager) this.context.getSystemService("connectivity");
        NetworkInfo netInfo = cm.getActiveNetworkInfo();
        String type = null;
        if (netInfo != null) {
            type = netInfo.getSubtypeName();
        }
        Logger.debug(TAG, "getConnSubtypeName = %s", (Object) type);
        return type;
    }

    @JavascriptInterface
    public boolean canTrackUser() {
        AgeGateInfo ageGateInfo = this.adapterInfoProvider.getAgeGateInfo();
        O7AdInfo adInfo = ageGateInfo.getO7AdInfo();
        boolean deviceCanTrackUser = adInfo.canUse && !adInfo.isLAT;
        Logger.debug(TAG, "deviceCanTrackUser = %s", (Object) Boolean.valueOf(deviceCanTrackUser));
        boolean appCanTrackUser = ageGateInfo.getAdTrackingEnabledStatus();
        Logger.debug(TAG, "appCanTrackUser = %s", (Object) Boolean.valueOf(appCanTrackUser));
        boolean canTrackUser = deviceCanTrackUser && appCanTrackUser;
        Logger.debug(TAG, "canTrackUser = %s", (Object) Boolean.valueOf(canTrackUser));
        return canTrackUser;
    }

    @JavascriptInterface
    public boolean canTrackUserWithAdNetwork(String adNetwork) {
        AgeGateInfo ageGateInfo = this.adapterInfoProvider.getAgeGateInfo();
        return ageGateInfo.canTrackAndShowAgeGatePassedAds(adNetwork) == AdapterSkipReason.PASSED;
    }

    @JavascriptInterface
    public boolean hasUserPassedProviderAgeLimit(String adProviderAge) {
        int adProviderAgeLimit = Integer.parseInt(adProviderAge);
        return this.adapterInfoProvider.getAgeGateInfo().isProviderAgeGatePassed(adProviderAgeLimit);
    }

    @JavascriptInterface
    public boolean isUserSubjectToGdpr() {
        AgeGateInfo ageGateInfo = this.adapterInfoProvider.getAgeGateInfo();
        return ageGateInfo.isGdprCountry();
    }

    @JavascriptInterface
    public float dpi() {
        return this.deviceSizeProvider.getDPI();
    }

    @JavascriptInterface
    public void jsLog(String msg) {
        if (Logger.isDebugEnabled()) {
            for (int i = 0; i < msg.length(); i += 100) {
                Logger.debug(msg.substring(i, i + 100 >= msg.length() ? msg.length() : i + 100));
            }
        }
    }

    @JavascriptInterface
    public String getLocale() {
        return Locale.getDefault().toString();
    }

    @JavascriptInterface
    public boolean isCoppaCompliant() {
        return this.config != null && this.config.cmads;
    }

    @JavascriptInterface
    public String getAndroidID() {
        String id = Settings.Secure.getString(this.context.getContentResolver(), "android_id");
        while (id != null && id.length() < 16) {
            id = "0" + id;
        }
        return id;
    }

    @JavascriptInterface
    public String SHA1(String s) {
        return com.outfit7.ads.utils.Util.SHA1(s);
    }

    @JavascriptInterface
    public void setUserAgent(String userAgent) {
        this.userAgent = userAgent;
    }

    @JavascriptInterface
    public String getResult() {
        String strPoll;
        synchronized (this.results) {
            Logger.debug(TAG, "getResult, results = %s", (Object) this.results);
            strPoll = this.results.isEmpty() ? null : this.results.poll();
        }
        return strPoll;
    }

    @JavascriptInterface
    public String getParams() {
        return this.adapterInfoProvider.getParams();
    }

    @JavascriptInterface
    public String getBuildInfo(String nestedClassName, String param) {
        try {
            Field f = Class.forName("android.os.Build" + nestedClassName).getDeclaredField(param);
            Object v = f.get(null);
            return v.toString();
        } catch (Throwable e) {
            Logger.debug(TAG, "", e);
            return null;
        }
    }

    @JavascriptInterface
    public String getTelephonyInfo(String func) {
        try {
            TelephonyManager tm = (TelephonyManager) this.context.getSystemService("phone");
            Method m = tm.getClass().getDeclaredMethod(func, (Class[]) null);
            Object o = m.invoke(tm, (Object[]) null);
            return o.toString();
        } catch (Throwable e) {
            Logger.debug(TAG, "", e);
            return null;
        }
    }

    @JavascriptInterface
    public String getLatestIP() {
        String ip = this.config.ip;
        return ip;
    }

    @JavascriptInterface
    public String getJSONData(String file) {
        try {
            return com.outfit7.ads.utils.Util.retrieveData(this.context, file);
        } catch (Exception e) {
            return null;
        }
    }

    @JavascriptInterface
    public String getLocation() {
        Location mainLocation;
        Activity activity = this.adapterInfoProvider.getWeakReferenceActivity();
        if (activity == null) {
            return null;
        }
        LocationManager locationManager = (LocationManager) activity.getSystemService(i.LOCATION);
        Location gpsLocation = null;
        try {
            gpsLocation = locationManager.getLastKnownLocation("gps");
        } catch (IllegalArgumentException e) {
            Logger.debug(TAG, "Failed to retrieve GPS location: device has no GPS provider");
        } catch (SecurityException e2) {
            Logger.debug(TAG, "Failed to retrieve GPS location: access appears to be disabled");
        }
        Location networkLocation = null;
        try {
            networkLocation = locationManager.getLastKnownLocation("network");
        } catch (IllegalArgumentException e3) {
            Logger.debug(TAG, "Failed to retrieve network location: device has no network provider");
        } catch (SecurityException e4) {
            Logger.debug(TAG, "Failed to retrieve network location: access appears to be disabled");
        }
        Logger.debug(TAG, "gpsLocation = %s", (Object) gpsLocation);
        if (gpsLocation == null && networkLocation == null) {
            return null;
        }
        if (gpsLocation != null && networkLocation != null) {
            if (Logger.isDebugEnabled()) {
                Logger.debug(TAG, "networkLocation = %s, tm = %s", networkLocation, new Date(networkLocation.getTime()));
            }
            mainLocation = gpsLocation.getTime() > networkLocation.getTime() ? gpsLocation : networkLocation;
        } else {
            mainLocation = gpsLocation != null ? gpsLocation : networkLocation;
        }
        Logger.debug(TAG, "location = %s", (Object) mainLocation);
        try {
            return Util.ObjToJSONString(new Object(mainLocation) { // from class: com.outfit7.ads.s2s.javascript.S2SBaseJSBridgeImpl.2C
                public float acc;
                public float lat;
                public float lon;

                {
                    this.lat = (float) mainLocation.getLatitude();
                    this.lon = (float) mainLocation.getLongitude();
                    this.acc = mainLocation.getAccuracy();
                }
            });
        } catch (Throwable th) {
            return null;
        }
    }

    @JavascriptInterface
    public int getVersion() {
        return 102;
    }

    @JavascriptInterface
    public String getPref(String prefFile, String key) {
        SharedPreferences settings = this.context.getSharedPreferences(prefFile, 0);
        Map<String, ?> prefs = settings.getAll();
        Object o = prefs.get(key);
        if (o != null) {
            return o.toString();
        }
        return null;
    }

    @JavascriptInterface
    public String getAAID() {
        O7AdInfo adInfo = this.adapterInfoProvider.getAgeGateInfo().getO7AdInfo();
        String id = adInfo.canUse ? adInfo.ID : "";
        Logger.debug(TAG, "getIDFA = %s", (Object) id);
        return id;
    }

    @JavascriptInterface
    public String processHtml(String html) {
        return MRAIDHtmlProcessor.processRawHtml(html);
    }

    @JavascriptInterface
    public void setFingerPrint(int fingerPrint) {
        Logger.debug(TAG, "setFingerPrint = %s", (Object) Integer.valueOf(fingerPrint));
        this.adapterInfoProvider.setJSFingerPrint(fingerPrint);
    }

    @JavascriptInterface
    public String getAppName() {
        return null;
    }

    @JavascriptInterface
    public String getTimestampAndPayload() {
        FingerprintPayload fingerprintPayload = this.adapterInfoProvider.getFingerprintPayload();
        Logger.debug(TAG, "getPayload = %s_%s", Long.valueOf(fingerprintPayload.timestamp), Integer.valueOf(fingerprintPayload.payload));
        if (fingerprintPayload != null) {
            return fingerprintPayload.timestamp + "_" + fingerprintPayload.payload;
        }
        return null;
    }

    @JavascriptInterface
    public void setBaseUrl(String url) {
        this.baseUrl = this.baseUrl;
    }

    @Override // com.outfit7.ads.s2s.javascript.interfaces.S2SBaseJSBridge
    public String getBaseUrl() {
        return this.baseUrl;
    }

    @JavascriptInterface
    public void logEvent(String event) {
    }

    @JavascriptInterface
    public void logEventData(String event, String jsonData) {
    }

    @Override // com.outfit7.ads.s2s.javascript.interfaces.S2SBaseJSBridge
    @JavascriptInterface
    public void setWidth(int width) {
        this.width = width;
    }

    @Override // com.outfit7.ads.s2s.javascript.interfaces.S2SBaseJSBridge
    public int getWidth() {
        return this.width;
    }

    @Override // com.outfit7.ads.s2s.javascript.interfaces.S2SBaseJSBridge
    @JavascriptInterface
    public void setHeight(int height) {
        this.height = height;
    }

    @Override // com.outfit7.ads.s2s.javascript.interfaces.S2SBaseJSBridge
    public int getHeight() {
        return this.height;
    }

    @JavascriptInterface
    public void setBeacon(String beacon) {
        this.beacon = beacon;
    }

    @Override // com.outfit7.ads.s2s.javascript.interfaces.S2SBaseJSBridge
    public String getBeacon() {
        return this.beacon;
    }

    @JavascriptInterface
    public void setClickTrackers(String[] trackers) {
        if (Logger.isDebugEnabled()) {
            Logger.debug(TAG, "setClickTrackers = %s", trackers == null ? "null" : Arrays.asList(trackers));
        }
        this.clickTrackers = trackers;
    }

    @Override // com.outfit7.ads.s2s.javascript.interfaces.S2SBaseJSBridge
    public String[] getClickTrackers() {
        return this.clickTrackers;
    }

    @JavascriptInterface
    public void setImpressionTrackers(String[] trackers) {
        if (Logger.isDebugEnabled()) {
            Logger.debug(TAG, "setImpressionTrackers = %s", trackers == null ? "null" : Arrays.asList(trackers));
        }
        this.impressionTrackers = trackers;
    }

    @Override // com.outfit7.ads.s2s.javascript.interfaces.S2SBaseJSBridge
    public String[] getImpressionTrackers() {
        return this.impressionTrackers;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String unzipContent(InputStream inputStream) throws IOException {
        Logger.debug(TAG, "Unzipping content");
        GZIPInputStream gis = new GZIPInputStream(inputStream);
        try {
            return getStringFromInputStream(gis);
        } finally {
            gis.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String getStringFromInputStream(InputStream inputStream) throws IOException {
        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        try {
            byte[] buffer = new byte[1024];
            while (true) {
                int len = inputStream.read(buffer);
                if (len > 0) {
                    baos.write(buffer, 0, len);
                } else {
                    return new String(baos.toByteArray(), "UTF-8");
                }
            }
        } finally {
            baos.close();
        }
    }

    @JavascriptInterface
    public int getUserAge() {
        boolean canPassAge = this.adapterInfoProvider.getAgeGateInfo().canPassAge();
        if (canPassAge) {
            int yearOfBirth = this.adapterInfoProvider.getAgeGateInfo().getAgeGateYearOfBirth();
            if (yearOfBirth > 0) {
                int age = Calendar.getInstance().get(1) - yearOfBirth;
                Logger.debug(TAG, "getUserAge() = %s", (Object) Integer.valueOf(age));
                return age;
            }
            Logger.debug(TAG, "getUserAge() = yearOfBirth <= 0");
            return -1;
        }
        Logger.debug(TAG, "getUserGender() = -1  canPassAge = %s", (Object) Boolean.valueOf(canPassAge));
        return -1;
    }

    @JavascriptInterface
    public int getUserGender() {
        boolean canPassGender = this.adapterInfoProvider.getAgeGateInfo().canPassGender();
        if (canPassGender) {
            int userGender = this.adapterInfoProvider.getAgeGateInfo().getAgeGateUserGender().getValue();
            Logger.debug(TAG, "getUserGender() = %s", (Object) Integer.valueOf(userGender));
            return userGender;
        }
        Logger.debug(TAG, "getUserGender() = -1  canPassGender = %s", (Object) Boolean.valueOf(canPassGender));
        return -1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void checkHostName(URI uri) throws UnknownHostException {
        String host = uri.getHost();
        C1HostNameLookup hnl = new C1HostNameLookup(host);
        hnl.start();
        try {
            hnl.join((int) BaseConfig.AD_REFRESH_TIMEOUT);
        } catch (InterruptedException e) {
        }
        if (hnl.addr == null) {
            throw new UnknownHostException(host);
        }
    }

    /* JADX INFO: renamed from: com.outfit7.ads.s2s.javascript.S2SBaseJSBridgeImpl$1HostNameLookup, reason: invalid class name */
    /* JADX INFO: loaded from: classes4.dex */
    class C1HostNameLookup extends Thread {
        InetAddress addr;
        final /* synthetic */ String val$host;

        C1HostNameLookup(String str) {
            this.val$host = str;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            try {
                Logger.debug(S2SBaseJSBridgeImpl.TAG, "host = %s", (Object) this.val$host);
                this.addr = InetAddress.getByName(this.val$host);
                Logger.debug(S2SBaseJSBridgeImpl.TAG, "addr = %s", (Object) this.addr);
            } catch (Exception e) {
            }
        }
    }

    protected void destroy() {
        unpinJSInterface(this);
    }

    public static void pinJSInterface(final S2SBaseJSBridge jsInterface) {
        tpool.execute(new Runnable() { // from class: com.outfit7.ads.s2s.javascript.S2SBaseJSBridgeImpl.4
            @Override // java.lang.Runnable
            public void run() {
                S2SBaseJSBridgeImpl.jsInterfaces.add(jsInterface);
                Logger.debug(S2SBaseJSBridgeImpl.TAG, "pin jsInterface %s", (Object) jsInterface);
            }
        });
    }

    public static void unpinJSInterface(final S2SBaseJSBridge jsInterface) {
        tpool.execute(new Runnable() { // from class: com.outfit7.ads.s2s.javascript.S2SBaseJSBridgeImpl.5
            @Override // java.lang.Runnable
            public void run() {
                S2SBaseJSBridgeImpl.jsInterfaces.remove(jsInterface);
                Logger.debug(S2SBaseJSBridgeImpl.TAG, "unpin jsInterface %s", (Object) jsInterface);
            }
        });
    }
}
