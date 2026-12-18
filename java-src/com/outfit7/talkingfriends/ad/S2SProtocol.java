package com.outfit7.talkingfriends.ad;

import android.content.Context;
import android.content.SharedPreferences;
import android.location.Location;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.telephony.TelephonyManager;
import android.webkit.JavascriptInterface;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.facebook.ads.AudienceNetworkActivity;
import com.outfit7.funnetworks.grid.GridManager;
import com.outfit7.funnetworks.util.Logger;
import com.outfit7.funnetworks.util.RESTClient;
import com.outfit7.funnetworks.util.Util;
import com.outfit7.talkingfriends.AgeGenderCheckHelper;
import com.outfit7.talkingfriends.gui.view.recordermenu.RecorderMenuView;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.net.InetAddress;
import java.net.URI;
import java.net.URLEncoder;
import java.net.UnknownHostException;
import java.util.Arrays;
import java.util.Calendar;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.zip.GZIPInputStream;
import o7.org.nexage.sourcekit.mraid.internal.MRAIDHtmlProcessor;
import org.apache.http.Header;
import org.apache.http.HttpEntity;
import org.apache.http.HttpResponse;
import org.apache.http.StatusLine;
import org.apache.http.client.HttpClient;
import org.apache.http.client.methods.HttpGet;
import org.apache.http.client.methods.HttpPost;
import org.apache.http.client.methods.HttpUriRequest;
import org.apache.http.entity.StringEntity;
import org.apache.http.impl.client.DefaultHttpClient;
import org.apache.http.params.HttpConnectionParams;
import org.apache.http.params.HttpParams;
import org.apache.http.util.EntityUtils;

/* JADX INFO: loaded from: classes2.dex */
public class S2SProtocol {
    private static final int S2S_VERSION = 29;
    private static Handler handler = new Handler(Looper.getMainLooper());
    private static Set<JSInterface> jsInterfaces = new HashSet();
    private static ExecutorService tpool = Executors.newFixedThreadPool(1);

    /* JADX INFO: loaded from: classes4.dex */
    public interface JSCallback {
        int getAdHeight();

        int getAdWidth();

        float getDPI();

        int getScreenHeight();

        int getScreenWidth();
    }

    private static class S2SWebView extends WebView {
        public S2SWebView(Context context) {
            super(context.getApplicationContext());
            getSettings().setJavaScriptEnabled(true);
        }

        protected void finalize() throws Throwable {
            super.finalize();
            Logger.debug("==800==", "finalize = %s", (Object) this);
        }
    }

    /* JADX INFO: loaded from: classes.dex */
    public static abstract class JSInterface {
        private JSCallback adProvider;
        protected Handler qhandler;
        protected String userAgent;
        protected WebView wv;
        private Queue<String> results = new LinkedList();
        protected Handler handler = S2SProtocol.handler;
        private HandlerThread handlerThread = new HandlerThread("s2sq-" + hashCode());

        @JavascriptInterface
        public abstract void fail();

        @JavascriptInterface
        public abstract String getParams();

        @JavascriptInterface
        public abstract String getTimestampAndPayload();

        @JavascriptInterface
        public abstract void logEvent(String str);

        @JavascriptInterface
        public abstract void logEventData(String str, String str2);

        @JavascriptInterface
        public abstract void setBaseUrl(String str);

        @JavascriptInterface
        public abstract void setFingerPrint(int i);

        public JSInterface(JSCallback adProvider) {
            this.adProvider = adProvider;
            this.handlerThread.start();
            this.qhandler = new Handler(this.handlerThread.getLooper());
        }

        public JSInterface setup(WebView wv) {
            this.wv = wv;
            this.userAgent = wv.getSettings().getUserAgentString();
            return this;
        }

        protected void destroy() {
        }

        @JavascriptInterface
        public void finish() {
            Logger.debug("==800==", "finish()");
            new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: com.outfit7.talkingfriends.ad.S2SProtocol.JSInterface.1
                @Override // java.lang.Runnable
                public void run() {
                    Logger.debug("==800==", "Destroying template WebView");
                    if (JSInterface.this.handlerThread.isAlive()) {
                        Logger.debug("==800==", "destroy = %s", (Object) JSInterface.this.wv);
                        JSInterface.this.wv.destroy();
                        JSInterface.this.handlerThread.quit();
                        JSInterface.this.destroy();
                    }
                }
            }, RecorderMenuView.RINGTONE_BUTTON_MIN_PRESSED_MS);
        }

        @JavascriptInterface
        public String getDeviceID() {
            String id = getAAID();
            if (id == null) {
                id = Util.getUniqueUserID(AdManager.getAdManagerCallback().getActivity());
            }
            Logger.debug("==800==", "getDeviceID = %s", (Object) id);
            return id;
        }

        @JavascriptInterface
        public String getIPAddress() {
            String ip = Util.getIPAddress();
            Logger.debug("==800==", "ip = %s", (Object) ip);
            return ip;
        }

        @JavascriptInterface
        public String urlEncode(String param) {
            if (param == null) {
                return null;
            }
            return URLEncoder.encode(param);
        }

        @JavascriptInterface
        public String getUserAgent() {
            Logger.debug("==800==", "userAgent = %s", (Object) this.userAgent);
            return urlEncode(this.userAgent);
        }

        @JavascriptInterface
        public String getUserAgentUnencoded() {
            Logger.debug("==800==", "userAgent = %s", (Object) this.userAgent);
            return this.userAgent;
        }

        @JavascriptInterface
        public boolean isTestMode() {
            boolean testMode = AdManager.getAdManagerCallback().getAdManager().runAdsInTestMode();
            Logger.debug("==800==", "testMode = %s", (Object) Boolean.valueOf(testMode));
            return testMode;
        }

        @JavascriptInterface
        public String getPackageName() {
            String pkg = AdManager.getAdManagerCallback().getActivity().getPackageName();
            Logger.debug("==800==", "package = %s", (Object) pkg);
            return pkg;
        }

        @JavascriptInterface
        public String getCountryCode() {
            String cc = Util.getCountryCode(AdManager.getAdManagerCallback().getActivity());
            Logger.debug("==800==", "cc = %s", (Object) cc);
            return cc;
        }

        @JavascriptInterface
        public String getSIMOperator() {
            String operator = Util.getSIMOperator(AdManager.getAdManagerCallback().getActivity());
            Logger.debug("==800==", "SIM operator = %s", (Object) operator);
            return operator;
        }

        @JavascriptInterface
        public String getNetworkOperator() {
            String operator = Util.getNetworkOperator(AdManager.getAdManagerCallback().getActivity());
            Logger.debug("==800==", "Net operator = %s", (Object) operator);
            return operator;
        }

        @JavascriptInterface
        public String getConnTypeName() {
            String type = Util.getConnTypeName(AdManager.getAdManagerCallback().getActivity());
            Logger.debug("==800==", "getConnTypeName = %s", (Object) type);
            return type;
        }

        @JavascriptInterface
        public String getConnSubtypeName() {
            String type = Util.getConnSubtypeName(AdManager.getAdManagerCallback().getActivity());
            Logger.debug("==800==", "getConnSubtypeName = %s", (Object) type);
            return type;
        }

        @JavascriptInterface
        public boolean canTrackUser() {
            AdManager.getAdManagerCallback().getAdManager();
            O7AdInfo adInfo = AdManager.getAdInfo(AdManager.getAdManagerCallback().getActivity());
            boolean deviceCanTrackUser = adInfo.canUse && !adInfo.isLAT;
            Logger.debug("==800==", "deviceCanTrackUser = %s", (Object) Boolean.valueOf(deviceCanTrackUser));
            boolean appCanTrackUser = !AdManager.isAdTrackingDisabled();
            Logger.debug("==800==", "appCanTrackUser = %s", (Object) Boolean.valueOf(appCanTrackUser));
            boolean canTrackUser = deviceCanTrackUser && appCanTrackUser;
            Logger.debug("==800==", "canTrackUser = %s", (Object) Boolean.valueOf(canTrackUser));
            return canTrackUser;
        }

        @JavascriptInterface
        public int adWidth() {
            return this.adProvider.getAdWidth();
        }

        @JavascriptInterface
        public int adHeight() {
            return this.adProvider.getAdHeight();
        }

        @JavascriptInterface
        public int screenWidth() {
            return this.adProvider.getScreenWidth();
        }

        @JavascriptInterface
        public int screenHeight() {
            return this.adProvider.getScreenHeight();
        }

        @JavascriptInterface
        public float dpi() {
            return this.adProvider.getDPI();
        }

        @JavascriptInterface
        public void jsLog(String msg) {
            if (Logger.isDebugEnabled()) {
                for (int i = 0; i < msg.length(); i += 100) {
                    Logger.debug("==800==", "==JSLOG== %s", (Object) msg.substring(i, i + 100 >= msg.length() ? msg.length() : i + 100));
                }
            }
        }

        @JavascriptInterface
        public String getLocale() {
            return Locale.getDefault().toString();
        }

        @JavascriptInterface
        public boolean isCoppaCompliant() {
            return AdManager.getAdManagerCallback().getAdManager().useCMAds();
        }

        @JavascriptInterface
        public String getAndroidID() {
            String id = Util.getAndroidId(AdManager.getAdManagerCallback().getActivity());
            while (id != null && id.length() < 16) {
                id = "0" + id;
            }
            return id;
        }

        @JavascriptInterface
        public String SHA1(String s) {
            return Util.SHA1(s);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void checkHostName(HttpUriRequest request) throws UnknownHostException {
            URI uri = request.getURI();
            String host = uri.getHost();
            C1HostNameLookup hnl = new C1HostNameLookup(host);
            hnl.start();
            try {
                hnl.join((int) AdManager.AD_REFRESH_TIMEOUT);
            } catch (InterruptedException e) {
            }
            if (hnl.addr == null) {
                throw new UnknownHostException(host);
            }
        }

        /* JADX INFO: renamed from: com.outfit7.talkingfriends.ad.S2SProtocol$JSInterface$1HostNameLookup, reason: invalid class name */
        /* JADX INFO: loaded from: classes3.dex */
        class C1HostNameLookup extends Thread {
            InetAddress addr;
            final /* synthetic */ String val$host;

            C1HostNameLookup(String str) {
                this.val$host = str;
            }

            @Override // java.lang.Thread, java.lang.Runnable
            public void run() {
                try {
                    Logger.debug("==800==", "host = %s", (Object) this.val$host);
                    this.addr = InetAddress.getByName(this.val$host);
                    Logger.debug("==800==", "addr = %s", (Object) this.addr);
                } catch (Exception e) {
                }
            }
        }

        @JavascriptInterface
        public void setUserAgent(String userAgent) {
            this.userAgent = userAgent;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public String unzipContent(HttpEntity entity) throws IOException {
            Logger.debug("==800==", "Unzipping content");
            GZIPInputStream gis = new GZIPInputStream(new ByteArrayInputStream(EntityUtils.toByteArray(entity)));
            try {
                ByteArrayOutputStream baos = new ByteArrayOutputStream();
                try {
                    byte[] buffer = new byte[1024];
                    while (true) {
                        int len = gis.read(buffer);
                        if (len > 0) {
                            baos.write(buffer, 0, len);
                        } else {
                            String str = new String(baos.toByteArray(), "UTF-8");
                            baos.close();
                            gis.close();
                            return str;
                        }
                    }
                } catch (Throwable th) {
                    baos.close();
                    throw th;
                }
            } catch (Throwable th2) {
                gis.close();
                throw th2;
            }
        }

        @JavascriptInterface
        public void get(final String url, final String nextFunction) {
            Logger.debug("==800==", "get, nextFunction = %s", (Object) nextFunction);
            Logger.debug("==800==", "get, url = %s", (Object) url);
            final C1C c = new C1C();
            this.qhandler.post(new Runnable() { // from class: com.outfit7.talkingfriends.ad.S2SProtocol.JSInterface.2
                @Override // java.lang.Runnable
                public void run() {
                    HttpClient httpClient = new DefaultHttpClient();
                    try {
                        try {
                            HttpParams params = httpClient.getParams();
                            params.setParameter("http.useragent", JSInterface.this.userAgent);
                            Logger.debug("==800==", "get, ua = %s", (Object) JSInterface.this.userAgent);
                            HttpConnectionParams.setConnectionTimeout(params, AdManager.getAdManagerCallback().getAdManager().getConnectionEstablishedTimeout());
                            HttpConnectionParams.setSoTimeout(params, AdManager.getAdManagerCallback().getAdManager().getSocketTimeout());
                            HttpUriRequest request = new HttpGet(url);
                            request.setHeader("Accept-Encoding", RESTClient.GZIP);
                            JSInterface.this.checkHostName(request);
                            HttpResponse response = httpClient.execute(request);
                            StatusLine statusLine = response.getStatusLine();
                            Logger.debug("==800==", "statusLine = %s", (Object) statusLine);
                            synchronized (JSInterface.this.results) {
                                JSInterface.this.results.offer(statusLine.toString());
                                c.nResults++;
                            }
                            if (statusLine.getStatusCode() != 200) {
                                synchronized (JSInterface.this.results) {
                                    for (int i = c.nResults; i < c.expectedResults; i++) {
                                        JSInterface.this.results.offer("O7ERROR");
                                    }
                                }
                                httpClient.getConnectionManager().shutdown();
                                JSInterface.this.handler.post(new Runnable() { // from class: com.outfit7.talkingfriends.ad.S2SProtocol.JSInterface.2.1
                                    @Override // java.lang.Runnable
                                    public void run() {
                                        try {
                                            Logger.debug("==800==", "+ loadUrl = %s", (Object) JSInterface.this.wv);
                                            JSInterface.this.wv.loadUrl("javascript:" + nextFunction + "();");
                                            Logger.debug("==800==", "- loadUrl");
                                        } catch (Throwable th) {
                                            JSInterface.this.fail();
                                            JSInterface.this.finish();
                                        }
                                    }
                                });
                                return;
                            }
                            HttpEntity entity = response.getEntity();
                            if (entity == null) {
                                synchronized (JSInterface.this.results) {
                                    for (int i2 = c.nResults; i2 < c.expectedResults; i2++) {
                                        JSInterface.this.results.offer("O7ERROR");
                                    }
                                }
                                httpClient.getConnectionManager().shutdown();
                                JSInterface.this.handler.post(new Runnable() { // from class: com.outfit7.talkingfriends.ad.S2SProtocol.JSInterface.2.1
                                    @Override // java.lang.Runnable
                                    public void run() {
                                        try {
                                            Logger.debug("==800==", "+ loadUrl = %s", (Object) JSInterface.this.wv);
                                            JSInterface.this.wv.loadUrl("javascript:" + nextFunction + "();");
                                            Logger.debug("==800==", "- loadUrl");
                                        } catch (Throwable th) {
                                            JSInterface.this.fail();
                                            JSInterface.this.finish();
                                        }
                                    }
                                });
                                return;
                            }
                            Header[] headers = response.getAllHeaders();
                            List<Header> headerList = Arrays.asList(headers);
                            Logger.debug("==800==", "headers = %s", (Object) headerList);
                            synchronized (JSInterface.this.results) {
                                JSInterface.this.results.offer(headerList.toString());
                                c.nResults++;
                            }
                            try {
                                Header contentEncoding = response.getFirstHeader("Content-Encoding");
                                String content = (contentEncoding == null || !contentEncoding.getValue().equalsIgnoreCase(RESTClient.GZIP)) ? EntityUtils.toString(entity, "UTF-8") : JSInterface.this.unzipContent(entity);
                                Logger.debug("==800==", "content = %s", (Object) content);
                                synchronized (JSInterface.this.results) {
                                    try {
                                        JSInterface.this.results.offer(content);
                                        c.nResults++;
                                    } catch (Throwable th) {
                                        throw th;
                                    }
                                }
                                entity.consumeContent();
                                synchronized (JSInterface.this.results) {
                                    for (int i3 = c.nResults; i3 < c.expectedResults; i3++) {
                                        JSInterface.this.results.offer("O7ERROR");
                                    }
                                }
                                httpClient.getConnectionManager().shutdown();
                                JSInterface.this.handler.post(new Runnable() { // from class: com.outfit7.talkingfriends.ad.S2SProtocol.JSInterface.2.1
                                    @Override // java.lang.Runnable
                                    public void run() {
                                        try {
                                            Logger.debug("==800==", "+ loadUrl = %s", (Object) JSInterface.this.wv);
                                            JSInterface.this.wv.loadUrl("javascript:" + nextFunction + "();");
                                            Logger.debug("==800==", "- loadUrl");
                                        } catch (Throwable th2) {
                                            JSInterface.this.fail();
                                            JSInterface.this.finish();
                                        }
                                    }
                                });
                            } catch (Throwable th2) {
                                entity.consumeContent();
                                throw th2;
                            }
                        } catch (Throwable th3) {
                            synchronized (JSInterface.this.results) {
                                for (int i4 = c.nResults; i4 < c.expectedResults; i4++) {
                                    JSInterface.this.results.offer("O7ERROR");
                                }
                                httpClient.getConnectionManager().shutdown();
                                JSInterface.this.handler.post(new Runnable() { // from class: com.outfit7.talkingfriends.ad.S2SProtocol.JSInterface.2.1
                                    @Override // java.lang.Runnable
                                    public void run() {
                                        try {
                                            Logger.debug("==800==", "+ loadUrl = %s", (Object) JSInterface.this.wv);
                                            JSInterface.this.wv.loadUrl("javascript:" + nextFunction + "();");
                                            Logger.debug("==800==", "- loadUrl");
                                        } catch (Throwable th4) {
                                            JSInterface.this.fail();
                                            JSInterface.this.finish();
                                        }
                                    }
                                });
                                throw th3;
                            }
                        }
                    } catch (Exception e) {
                        Logger.debug("==800==", "", (Throwable) e);
                        synchronized (JSInterface.this.results) {
                            for (int i5 = c.nResults; i5 < c.expectedResults; i5++) {
                                JSInterface.this.results.offer("O7ERROR");
                            }
                            httpClient.getConnectionManager().shutdown();
                            JSInterface.this.handler.post(new Runnable() { // from class: com.outfit7.talkingfriends.ad.S2SProtocol.JSInterface.2.1
                                @Override // java.lang.Runnable
                                public void run() {
                                    try {
                                        Logger.debug("==800==", "+ loadUrl = %s", (Object) JSInterface.this.wv);
                                        JSInterface.this.wv.loadUrl("javascript:" + nextFunction + "();");
                                        Logger.debug("==800==", "- loadUrl");
                                    } catch (Throwable th4) {
                                        JSInterface.this.fail();
                                        JSInterface.this.finish();
                                    }
                                }
                            });
                        }
                    }
                }
            });
        }

        /* JADX INFO: renamed from: com.outfit7.talkingfriends.ad.S2SProtocol$JSInterface$1C, reason: invalid class name */
        /* JADX INFO: loaded from: classes2.dex */
        class C1C {
            int expectedResults = 3;
            int nResults = 0;

            C1C() {
            }
        }

        @JavascriptInterface
        public void post(final String url, final String[] headers, final String body, final String nextFunction) {
            if (Logger.isDebugEnabled()) {
                Logger.debug("==800==", "post, nextFunction = %s", (Object) nextFunction);
                Logger.debug("==800==", "post, url = %s", (Object) url);
                Logger.debug("==800==", "post, headers = %s", (Object) Arrays.asList(headers));
                Logger.debug("==800==", "post, body = %s", (Object) body);
            }
            final C2C c = new C2C();
            this.qhandler.post(new Runnable() { // from class: com.outfit7.talkingfriends.ad.S2SProtocol.JSInterface.3
                @Override // java.lang.Runnable
                public void run() {
                    HttpClient httpClient = new DefaultHttpClient();
                    try {
                        try {
                            HttpParams params = httpClient.getParams();
                            params.setParameter("http.useragent", JSInterface.this.userAgent);
                            Logger.debug("==800==", "post, ua = %s", (Object) JSInterface.this.userAgent);
                            HttpConnectionParams.setConnectionTimeout(params, (int) AdManager.AD_REFRESH_TIMEOUT);
                            HttpConnectionParams.setSoTimeout(params, (int) AdManager.AD_REFRESH_TIMEOUT);
                            HttpPost request = new HttpPost(url);
                            request.setHeader("Accept-Encoding", RESTClient.GZIP);
                            JSInterface.this.checkHostName(request);
                            if (headers.length > 0 && headers.length % 2 == 0) {
                                for (int i = 0; i < headers.length; i += 2) {
                                    request.setHeader(headers[i], headers[i + 1]);
                                }
                            }
                            request.setEntity(new StringEntity(body, "UTF-8"));
                            HttpResponse response = httpClient.execute(request);
                            StatusLine statusLine = response.getStatusLine();
                            Logger.debug("==800==", "statusLine = %s", (Object) statusLine);
                            synchronized (JSInterface.this.results) {
                                JSInterface.this.results.offer(statusLine.toString());
                                c.nResults++;
                            }
                            if (statusLine.getStatusCode() != 200 && !AdManager.getAdManagerCallback().isInDebugMode()) {
                                synchronized (JSInterface.this.results) {
                                    for (int i2 = c.nResults; i2 < c.expectedResults; i2++) {
                                        JSInterface.this.results.offer("O7ERROR");
                                    }
                                }
                                httpClient.getConnectionManager().shutdown();
                                JSInterface.this.handler.post(new Runnable() { // from class: com.outfit7.talkingfriends.ad.S2SProtocol.JSInterface.3.1
                                    @Override // java.lang.Runnable
                                    public void run() {
                                        try {
                                            JSInterface.this.wv.loadUrl("javascript:" + nextFunction + "();");
                                        } catch (Throwable th) {
                                            JSInterface.this.fail();
                                            JSInterface.this.finish();
                                        }
                                    }
                                });
                                return;
                            }
                            HttpEntity entity = response.getEntity();
                            if (entity == null) {
                                synchronized (JSInterface.this.results) {
                                    for (int i3 = c.nResults; i3 < c.expectedResults; i3++) {
                                        JSInterface.this.results.offer("O7ERROR");
                                    }
                                }
                                httpClient.getConnectionManager().shutdown();
                                JSInterface.this.handler.post(new Runnable() { // from class: com.outfit7.talkingfriends.ad.S2SProtocol.JSInterface.3.1
                                    @Override // java.lang.Runnable
                                    public void run() {
                                        try {
                                            JSInterface.this.wv.loadUrl("javascript:" + nextFunction + "();");
                                        } catch (Throwable th) {
                                            JSInterface.this.fail();
                                            JSInterface.this.finish();
                                        }
                                    }
                                });
                                return;
                            }
                            Header[] headers2 = response.getAllHeaders();
                            List<Header> headerList = Arrays.asList(headers2);
                            Logger.debug("==800==", "headers = %s", (Object) headerList);
                            synchronized (JSInterface.this.results) {
                                JSInterface.this.results.offer(headerList.toString());
                                c.nResults++;
                            }
                            try {
                                Header contentEncoding = response.getFirstHeader("Content-Encoding");
                                String content = (contentEncoding == null || !contentEncoding.getValue().equalsIgnoreCase(RESTClient.GZIP)) ? EntityUtils.toString(entity, "UTF-8") : JSInterface.this.unzipContent(entity);
                                Logger.debug("==800==", "content = %s", (Object) content);
                                synchronized (JSInterface.this.results) {
                                    JSInterface.this.results.offer(content);
                                    c.nResults++;
                                }
                                entity.consumeContent();
                                synchronized (JSInterface.this.results) {
                                    for (int i4 = c.nResults; i4 < c.expectedResults; i4++) {
                                        JSInterface.this.results.offer("O7ERROR");
                                    }
                                }
                                httpClient.getConnectionManager().shutdown();
                                JSInterface.this.handler.post(new Runnable() { // from class: com.outfit7.talkingfriends.ad.S2SProtocol.JSInterface.3.1
                                    @Override // java.lang.Runnable
                                    public void run() {
                                        try {
                                            JSInterface.this.wv.loadUrl("javascript:" + nextFunction + "();");
                                        } catch (Throwable th) {
                                            JSInterface.this.fail();
                                            JSInterface.this.finish();
                                        }
                                    }
                                });
                            } catch (Throwable th) {
                                entity.consumeContent();
                                throw th;
                            }
                        } catch (Throwable th2) {
                            synchronized (JSInterface.this.results) {
                                for (int i5 = c.nResults; i5 < c.expectedResults; i5++) {
                                    JSInterface.this.results.offer("O7ERROR");
                                }
                                httpClient.getConnectionManager().shutdown();
                                JSInterface.this.handler.post(new Runnable() { // from class: com.outfit7.talkingfriends.ad.S2SProtocol.JSInterface.3.1
                                    @Override // java.lang.Runnable
                                    public void run() {
                                        try {
                                            JSInterface.this.wv.loadUrl("javascript:" + nextFunction + "();");
                                        } catch (Throwable th3) {
                                            JSInterface.this.fail();
                                            JSInterface.this.finish();
                                        }
                                    }
                                });
                                throw th2;
                            }
                        }
                    } catch (Exception e) {
                        Logger.debug("==800==", "", (Throwable) e);
                        synchronized (JSInterface.this.results) {
                            for (int i6 = c.nResults; i6 < c.expectedResults; i6++) {
                                JSInterface.this.results.offer("O7ERROR");
                            }
                            httpClient.getConnectionManager().shutdown();
                            JSInterface.this.handler.post(new Runnable() { // from class: com.outfit7.talkingfriends.ad.S2SProtocol.JSInterface.3.1
                                @Override // java.lang.Runnable
                                public void run() {
                                    try {
                                        JSInterface.this.wv.loadUrl("javascript:" + nextFunction + "();");
                                    } catch (Throwable th3) {
                                        JSInterface.this.fail();
                                        JSInterface.this.finish();
                                    }
                                }
                            });
                        }
                    }
                }
            });
        }

        /* JADX INFO: renamed from: com.outfit7.talkingfriends.ad.S2SProtocol$JSInterface$2C, reason: invalid class name */
        /* JADX INFO: loaded from: classes2.dex */
        class C2C {
            int expectedResults = 3;
            int nResults = 0;

            C2C() {
            }
        }

        @JavascriptInterface
        public String getResult() {
            String strPoll;
            synchronized (this.results) {
                Logger.debug("==800==", "getResult, results = %s", (Object) this.results);
                strPoll = this.results.isEmpty() ? null : this.results.poll();
            }
            return strPoll;
        }

        @JavascriptInterface
        public void loadAd(String content) {
        }

        @JavascriptInterface
        public String getBuildInfo(String nestedClassName, String param) {
            try {
                Field f = Class.forName("android.os.Build" + nestedClassName).getDeclaredField(param);
                Object v = f.get(null);
                return v.toString();
            } catch (Throwable e) {
                Logger.debug("==800==", "", e);
                return null;
            }
        }

        @JavascriptInterface
        public String getTelephonyInfo(String func) {
            try {
                TelephonyManager tm = (TelephonyManager) AdManager.getAdManagerCallback().getActivity().getSystemService("phone");
                Method m = tm.getClass().getDeclaredMethod(func, (Class[]) null);
                Object o = m.invoke(tm, (Object[]) null);
                return o.toString();
            } catch (Throwable e) {
                Logger.debug("==800==", "", e);
                return null;
            }
        }

        @JavascriptInterface
        public String getLatestIP() {
            Context ctx = AdManager.getAdManagerCallback().getActivity();
            BaseAdManager.JSONResponse jsonResponse = null;
            try {
                jsonResponse = (BaseAdManager.JSONResponse) Util.JSONToObj(ctx, GridManager.FILE_JSON_RESPONSE, BaseAdManager.JSONResponse.class);
            } catch (IOException e) {
                Logger.debug("==800==", "could not read jsonResponse");
            }
            BaseAdManager.JSONResponse periodicAdResponse = (BaseAdManager.JSONResponse) BaseAdManager.usePeriodicAdsOverGridAds(ctx, BaseAdManager.JSONResponse.class);
            if (periodicAdResponse == null) {
                Logger.debug("==800==", "using gridAdResponse to acquire IP address: %s", (Object) jsonResponse.ip);
                return jsonResponse.ip;
            }
            Logger.debug("==800==", "using periodicAdResponse to acquire IP address: %s", (Object) periodicAdResponse.ip);
            if (periodicAdResponse.ip == null) {
                return jsonResponse.ip;
            }
            return periodicAdResponse.ip;
        }

        @JavascriptInterface
        public String getJSONData(String file) {
            try {
                return Util.retrieveData(AdManager.getAdManagerCallback().getActivity(), file);
            } catch (Exception e) {
                return null;
            }
        }

        @JavascriptInterface
        public String getLocation() {
            final Location location = AdManager.getAdManagerCallback().getAdManager().getLocation();
            Logger.debug("==800==", "location = %s", (Object) location);
            if (location == null) {
                return null;
            }
            try {
                return Util.ObjToJSONString(new Object() { // from class: com.outfit7.talkingfriends.ad.S2SProtocol.JSInterface.3C
                    public float acc;
                    public float lat;
                    public float lon;

                    {
                        this.lat = (float) location.getLatitude();
                        this.lon = (float) location.getLongitude();
                        this.acc = location.getAccuracy();
                    }
                });
            } catch (Throwable th) {
                return null;
            }
        }

        @JavascriptInterface
        public int getVersion() {
            return 29;
        }

        @JavascriptInterface
        public String getPref(String prefFile, String key) {
            SharedPreferences settings = AdManager.getAdManagerCallback().getActivity().getSharedPreferences(prefFile, 0);
            Map<String, ?> prefs = settings.getAll();
            Object o = prefs.get(key);
            if (o != null) {
                return o.toString();
            }
            return null;
        }

        @JavascriptInterface
        public String getAAID() {
            AdManager.getAdManagerCallback().getAdManager();
            O7AdInfo adInfo = AdManager.getAdInfo(AdManager.getAdManagerCallback().getActivity());
            String id = adInfo.canUse ? adInfo.ID : "";
            Logger.debug("==800==", "getIDFA = %s", (Object) id);
            return id;
        }

        @JavascriptInterface
        public void setClickTrackers(String[] trackers) {
        }

        @JavascriptInterface
        public void setImpressionTrackers(String[] trackers) {
        }

        @JavascriptInterface
        public String processHtml(String html) {
            return MRAIDHtmlProcessor.processRawHtml(html);
        }

        @JavascriptInterface
        public void storeAd(String content) {
        }

        @JavascriptInterface
        public String getAppName() {
            return AdManager.getAdManagerCallback().getAppName();
        }

        @JavascriptInterface
        public int getUserAge() {
            BaseAdManager.AdManagerCallback adManagerCallback = AdManager.getAdManagerCallback();
            boolean canPassAge = AgeGenderCheckHelper.canPassAge(adManagerCallback.getActivity());
            if (canPassAge) {
                int yearOfBirth = adManagerCallback.getAdManager().getAgeGateYearOfBirth();
                if (yearOfBirth > 0) {
                    int age = Calendar.getInstance().get(1) - yearOfBirth;
                    Logger.debug("==800==", "getUserAge() = %s", (Object) Integer.valueOf(age));
                    return age;
                }
                Logger.debug("==800==", "getUserAge() = yearOfBirth <= 0");
                return -1;
            }
            Logger.debug("==800==", "getUserGender() = -1  canPassAge = %s", (Object) Boolean.valueOf(canPassAge));
            return -1;
        }

        @JavascriptInterface
        public int getUserGender() {
            BaseAdManager.AdManagerCallback adManagerCallback = AdManager.getAdManagerCallback();
            boolean canPassGender = AgeGenderCheckHelper.canPassGender(adManagerCallback.getActivity());
            if (canPassGender) {
                adManagerCallback.getAdManager();
                int userGender = AdManager.getAgeGateUserGender(adManagerCallback.getActivity());
                Logger.debug("==800==", "getUserGender() = %s", (Object) Integer.valueOf(userGender));
                return userGender;
            }
            Logger.debug("==800==", "getUserGender() = -1  canPassGender = %s", (Object) Boolean.valueOf(canPassGender));
            return -1;
        }

        public void exec(final String js) {
            this.handler.post(new Runnable() { // from class: com.outfit7.talkingfriends.ad.S2SProtocol.JSInterface.4
                @Override // java.lang.Runnable
                public void run() {
                    JSInterface.this.wv.loadUrl("javascript:" + js);
                }
            });
        }
    }

    public static void execJS(final Context context, final String content, final JSInterface jsInterface) {
        handler.post(new Runnable() { // from class: com.outfit7.talkingfriends.ad.S2SProtocol.1
            @Override // java.lang.Runnable
            public void run() {
                S2SWebView wv = new S2SWebView(context);
                Logger.debug("==800==", "new wv = %s", (Object) wv);
                wv.setWebViewClient(new WebViewClient() { // from class: com.outfit7.talkingfriends.ad.S2SProtocol.1.1
                    @Override // android.webkit.WebViewClient
                    public boolean shouldOverrideUrlLoading(WebView view, String url) {
                        Logger.debug("==800==", "shouldOverrideUrlLoading = %s", (Object) url);
                        return true;
                    }
                });
                wv.addJavascriptInterface(jsInterface.setup(wv), "o7s2s");
                wv.loadData("", AudienceNetworkActivity.WEBVIEW_MIME_TYPE, null);
                wv.loadDataWithBaseURL(null, content, AudienceNetworkActivity.WEBVIEW_MIME_TYPE, AudienceNetworkActivity.WEBVIEW_ENCODING, "");
            }
        });
    }

    public static void pinJSInterface(final JSInterface jsInterface) {
        tpool.execute(new Runnable() { // from class: com.outfit7.talkingfriends.ad.S2SProtocol.2
            @Override // java.lang.Runnable
            public void run() {
                S2SProtocol.jsInterfaces.add(jsInterface);
                Logger.debug("==1600==", "pin jsInterface %s", (Object) jsInterface);
                Logger.debug("==800==", "+ jsInterfaces = %s", (Object) S2SProtocol.jsInterfaces);
            }
        });
    }

    public static void unpinJSInterface(final JSInterface jsInterface) {
        tpool.execute(new Runnable() { // from class: com.outfit7.talkingfriends.ad.S2SProtocol.3
            @Override // java.lang.Runnable
            public void run() {
                S2SProtocol.jsInterfaces.remove(jsInterface);
                Logger.debug("==1600==", "unpin jsInterface %s", (Object) jsInterface);
                Logger.debug("==800==", "- jsInterfaces = %s", (Object) S2SProtocol.jsInterfaces);
            }
        });
    }
}
