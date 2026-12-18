package com.inmobi.rendering.a;

import android.annotation.TargetApi;
import android.content.ContentValues;
import android.graphics.Bitmap;
import android.os.Build;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.inmobi.commons.core.configs.h;
import com.inmobi.commons.core.network.NetworkError;
import com.inmobi.commons.core.network.WebViewNetworkTask;
import com.inmobi.commons.core.network.e;
import com.inmobi.commons.core.utilities.g;
import com.inmobi.signals.o;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.mintegral.msdk.base.entity.CampaignEx;
import com.mintegral.msdk.base.entity.CampaignUnit;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.analytics.events.NetworkStatsEvent;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.inMobiNetworkBridge;
import com.safedk.android.internal.partials.inMobiThreadBridge;
import com.safedk.android.utils.Logger;
import com.smaato.soma.bannerutilities.constant.Values;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: ClickManager.java */
/* JADX INFO: loaded from: classes4.dex */
public class c implements com.inmobi.commons.core.configs.b.c {
    private static final String a = null;
    private static c b;
    private static final Object c = null;
    private static ExecutorService d;
    private static a e;
    private static HandlerThread f;
    private static List<com.inmobi.rendering.a.a> g;
    private static com.inmobi.rendering.a.b h;
    private static AtomicBoolean i;
    private static com.inmobi.ads.b.e j;
    private static final Object k = null;
    private long l = 0;
    private final d m = new d() { // from class: com.inmobi.rendering.a.c.7
        @Override // com.inmobi.rendering.a.c.d
        public final void a(com.inmobi.rendering.a.a aVar) {
            if (aVar != null) {
                String unused = c.a;
                new StringBuilder("Processing click (").append(aVar.b).append(") completed");
                com.inmobi.rendering.a.b unused2 = c.h;
                com.inmobi.rendering.a.b.a(aVar);
                try {
                    HashMap map = new HashMap();
                    map.put("url", aVar.b);
                    map.put(NetworkStatsEvent.b, Long.valueOf(SystemClock.elapsedRealtime() - c.this.l));
                    com.inmobi.commons.core.e.b.a();
                    com.inmobi.commons.core.e.b.a(CampaignUnit.JSON_KEY_ADS, "PingLatency", map);
                } catch (Exception e2) {
                    String unused3 = c.a;
                    new StringBuilder("Error in submitting telemetry event : (").append(e2.getMessage()).append(")");
                }
            }
        }

        @Override // com.inmobi.rendering.a.c.d
        public final void b(com.inmobi.rendering.a.a aVar) {
            if (aVar != null) {
                String unused = c.a;
                new StringBuilder("Pinging click (").append(aVar.b).append(") failed! Updating retry counts and timestamps ...");
                c.a(aVar);
                c.this.b();
            }
        }
    };

    /* JADX INFO: compiled from: ClickManager.java */
    interface d {
        void a(com.inmobi.rendering.a.a aVar);

        void b(com.inmobi.rendering.a.a aVar);
    }

    static {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/rendering/a/c;-><clinit>()V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/rendering/a/c;-><clinit>()V");
            safedk_c_clinit_fbcd28b87a8f2319130b899d8120cb7e();
            startTimeStats.stopMeasure("Lcom/inmobi/rendering/a/c;-><clinit>()V");
        }
    }

    static void safedk_c_clinit_fbcd28b87a8f2319130b899d8120cb7e() {
        a = c.class.getSimpleName();
        c = new Object();
        g = new ArrayList();
        i = new AtomicBoolean(false);
        k = new Object();
    }

    public static c a() {
        c cVar = b;
        if (cVar == null) {
            synchronized (c) {
                cVar = b;
                if (cVar == null) {
                    cVar = new c();
                    b = cVar;
                }
            }
        }
        return cVar;
    }

    @Override // com.inmobi.commons.core.configs.b.c
    public final void a(com.inmobi.commons.core.configs.a aVar) {
        j = ((com.inmobi.ads.b) aVar).l;
    }

    public final void b() {
        try {
            if (com.inmobi.commons.core.utilities.d.a()) {
                synchronized (k) {
                    try {
                        if (i.compareAndSet(false, true)) {
                            if (f == null) {
                                HandlerThread handlerThread = new HandlerThread("pingHandlerThread");
                                f = handlerThread;
                                inMobiThreadBridge.threadStart(handlerThread);
                            }
                            if (e == null) {
                                e = new a(f.getLooper());
                            }
                            if (com.inmobi.rendering.a.b.a()) {
                                i.set(false);
                                i();
                            } else {
                                Message messageObtain = Message.obtain();
                                messageObtain.what = 1;
                                e.sendMessage(messageObtain);
                            }
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        } catch (Exception e2) {
            new StringBuilder("SDK encountered unexpected error in starting the ping component; ").append(e2.getMessage());
        }
    }

    public final void a(final String str, final Map<String, String> map) {
        inMobiThreadBridge.threadStart(new Thread() { // from class: com.inmobi.rendering.a.c.2
            final /* synthetic */ boolean c = true;

            @Override // java.lang.Thread, java.lang.Runnable
            public final void run() {
                try {
                    h hVar = new h();
                    com.inmobi.commons.core.configs.b.a().a(hVar, (com.inmobi.commons.core.configs.b.c) null);
                    if (!hVar.g) {
                        com.inmobi.rendering.a.a aVar = new com.inmobi.rendering.a.a(str, (Map<String, String>) map, this.c, c.j.a + 1);
                        String unused = c.a;
                        new StringBuilder("Received click (").append(aVar.b).append(") for pinging over HTTP");
                        c.a(c.this, aVar);
                    }
                } catch (Exception e2) {
                    String unused2 = c.a;
                    new StringBuilder("SDK encountered unexpected error in pinging click; ").append(e2.getMessage());
                    com.inmobi.commons.core.a.a.a().a(new com.inmobi.commons.core.e.a(e2));
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void i() {
        try {
            i.set(false);
            synchronized (k) {
                try {
                    if (!i.get()) {
                        if (f != null) {
                            f.getLooper().quit();
                            f.interrupt();
                            f = null;
                            e = null;
                        }
                        g.clear();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (Exception e2) {
            new StringBuilder("SDK encountered unexpected error in stopping the ping component; ").append(e2.getMessage());
        }
    }

    public c() {
        try {
            d = Executors.newFixedThreadPool(5);
            HandlerThread handlerThread = new HandlerThread("pingHandlerThread");
            f = handlerThread;
            inMobiThreadBridge.threadStart(handlerThread);
            e = new a(f.getLooper());
            com.inmobi.ads.b bVar = new com.inmobi.ads.b();
            com.inmobi.commons.core.configs.b.a().a(bVar, this);
            j = bVar.l;
            h = new com.inmobi.rendering.a.b();
            g.a();
            g.a("android.net.conn.CONNECTIVITY_CHANGE", new g.b() { // from class: com.inmobi.rendering.a.c.5
                @Override // com.inmobi.commons.core.utilities.g.b
                public final void a(boolean z) {
                    if (z) {
                        c.this.b();
                    }
                }
            });
            if (Build.VERSION.SDK_INT < 23) {
                return;
            }
            g.a();
            g.a("android.os.action.DEVICE_IDLE_MODE_CHANGED", new g.b() { // from class: com.inmobi.rendering.a.c.6
                @Override // com.inmobi.commons.core.utilities.g.b
                public final void a(boolean z) {
                    if (!z) {
                        c.this.b();
                    }
                }
            });
        } catch (Exception e2) {
            new StringBuilder("SDK encountered unexpected error in initializing the ping component; ").append(e2.getMessage());
        }
    }

    /* JADX INFO: renamed from: com.inmobi.rendering.a.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ClickManager.java */
    static final class C0103c {
        private d a;

        public C0103c(d dVar) {
            this.a = dVar;
        }

        public final void a(com.inmobi.rendering.a.a aVar) {
            try {
                com.inmobi.commons.core.network.c cVar = new com.inmobi.commons.core.network.c(Values.GET, aVar.b);
                HashMap mapC = c.c(aVar);
                if (!mapC.isEmpty()) {
                    cVar.a(mapC);
                }
                cVar.t = false;
                cVar.b(aVar.c);
                cVar.r = aVar.i;
                cVar.p = c.j.c * 1000;
                cVar.q = c.j.c * 1000;
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                com.inmobi.commons.core.network.d dVarA = new e(cVar).a();
                try {
                    o.a().a(cVar.e());
                    o.a().b(dVarA.c());
                    o.a().c(SystemClock.elapsedRealtime() - jElapsedRealtime);
                } catch (Exception e) {
                    String unused = c.a;
                    new StringBuilder("Error in setting request-response data size. ").append(e.getMessage());
                }
                if (!dVarA.a()) {
                    this.a.a(aVar);
                    return;
                }
                NetworkError.ErrorCode errorCode = dVarA.b.a;
                if (!aVar.i && (NetworkError.ErrorCode.HTTP_SEE_OTHER == errorCode || NetworkError.ErrorCode.HTTP_MOVED_TEMP == errorCode)) {
                    this.a.a(aVar);
                    return;
                }
                d dVar = this.a;
                NetworkError networkError = dVarA.b;
                dVar.b(aVar);
            } catch (Exception e2) {
                String unused2 = c.a;
                new StringBuilder("SDK encountered unexpected error in executing ping over HTTP; ").append(e2.getMessage());
                d dVar2 = this.a;
                new NetworkError(NetworkError.ErrorCode.UNKNOWN_ERROR, "Unknown error");
                dVar2.b(aVar);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static HashMap<String, String> c(com.inmobi.rendering.a.a aVar) {
        HashMap<String, String> map = new HashMap<>();
        try {
            int i2 = (j.a - aVar.f) + 1;
            if (i2 > 0) {
                map.put("X-im-retry-count", String.valueOf(i2));
            }
        } catch (Exception e2) {
        }
        return map;
    }

    /* JADX INFO: compiled from: ClickManager.java */
    static final class b {
        d a;

        public b(d dVar) {
            this.a = dVar;
        }

        public final void a(com.inmobi.rendering.a.a aVar) {
            aVar.g.set(false);
            Handler handler = new Handler(Looper.getMainLooper());
            handler.post(new AnonymousClass1(aVar, handler));
        }

        /* JADX INFO: renamed from: com.inmobi.rendering.a.c$b$1, reason: invalid class name */
        /* JADX INFO: compiled from: ClickManager.java */
        final class AnonymousClass1 implements Runnable {
            final /* synthetic */ com.inmobi.rendering.a.a a;
            final /* synthetic */ Handler b;

            AnonymousClass1(com.inmobi.rendering.a.a aVar, Handler handler) {
                this.a = aVar;
                this.b = handler;
            }

            @Override // java.lang.Runnable
            public final void run() {
                com.inmobi.commons.core.network.c cVar = new com.inmobi.commons.core.network.c(Values.GET, this.a.b);
                HashMap mapC = c.c(this.a);
                if (!mapC.isEmpty()) {
                    cVar.a(mapC);
                }
                WebViewNetworkTask webViewNetworkTask = new WebViewNetworkTask(cVar, new C01001());
                try {
                    webViewNetworkTask.c = new WebViewNetworkTask.NetworkTaskWebView(webViewNetworkTask, com.inmobi.commons.a.a.b());
                    webViewNetworkTask.c.setWebViewClient(webViewNetworkTask.b);
                    webViewNetworkTask.c.getSettings().setJavaScriptEnabled(true);
                    webViewNetworkTask.c.getSettings().setCacheMode(2);
                    inMobiNetworkBridge.webviewLoadUrl(webViewNetworkTask.c, webViewNetworkTask.a.c(), webViewNetworkTask.a.b());
                } catch (Exception e) {
                    new StringBuilder("SDK encountered unexpected error in WebViewNetworkTask.execute() method; ").append(e.getMessage());
                }
            }

            /* JADX INFO: renamed from: com.inmobi.rendering.a.c$b$1$1, reason: invalid class name and collision with other inner class name */
            /* JADX INFO: compiled from: ClickManager.java */
            /* JADX INFO: loaded from: classes2.dex */
            final class C01001 extends WebViewClient {
                AtomicBoolean a;
                boolean b;

                @Override // android.webkit.WebViewClient
                public void onLoadResource(WebView view, String url) {
                    super.onLoadResource(view, url);
                    CreativeInfoManager.onResourceLoaded(com.safedk.android.utils.b.l, view, url);
                }

                @Override // android.webkit.WebViewClient
                public final void onPageFinished(WebView webView, String str) {
                    Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/rendering/a/c$b$1$1;->onPageFinished(Landroid/webkit/WebView;Ljava/lang/String;)V");
                    inMobiNetworkBridge.webViewOnPageFinished(webView, str);
                    StartTimeStats startTimeStats = StartTimeStats.getInstance();
                    startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/rendering/a/c$b$1$1;->onPageFinished(Landroid/webkit/WebView;Ljava/lang/String;)V");
                    safedk_c$b$1$1_onPageFinished_07aae5dac0310d5235872ee2f3e89d02(webView, str);
                    startTimeStats.stopMeasure("Lcom/inmobi/rendering/a/c$b$1$1;->onPageFinished(Landroid/webkit/WebView;Ljava/lang/String;)V");
                }

                @Override // android.webkit.WebViewClient
                public WebResourceResponse shouldInterceptRequest(WebView view, String url) {
                    return CreativeInfoManager.onWebViewResponse(com.safedk.android.utils.b.l, url, super.shouldInterceptRequest(view, url));
                }

                C01001() {
                }

                @Override // android.webkit.WebViewClient
                public final void onPageStarted(final WebView webView, String str, Bitmap bitmap) {
                    this.a = new AtomicBoolean(false);
                    this.b = false;
                    inMobiThreadBridge.threadStart(new Thread(new Runnable() { // from class: com.inmobi.rendering.a.c.b.1.1.1
                        @Override // java.lang.Runnable
                        public final void run() {
                            try {
                                Thread.sleep(c.j.c * 1000);
                            } catch (InterruptedException e) {
                            }
                            if (!C01001.this.a.get()) {
                                String unused = c.a;
                                new StringBuilder("Pinging click (").append(AnonymousClass1.this.a.b).append(") via WebView timed out!");
                                AnonymousClass1.this.a.g.set(true);
                                AnonymousClass1.this.b.post(new Runnable() { // from class: com.inmobi.rendering.a.c.b.1.1.1.1
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        try {
                                            WebViewNetworkTask.NetworkTaskWebView networkTaskWebView = (WebViewNetworkTask.NetworkTaskWebView) webView;
                                            if (networkTaskWebView != null && !networkTaskWebView.a) {
                                                webView.stopLoading();
                                            }
                                        } catch (Throwable th) {
                                            com.inmobi.commons.core.a.a.a().a(new com.inmobi.commons.core.e.a(th));
                                        }
                                    }
                                });
                                b.this.a.b(AnonymousClass1.this.a);
                            }
                        }
                    }));
                }

                public void safedk_c$b$1$1_onPageFinished_07aae5dac0310d5235872ee2f3e89d02(WebView p0, String p1) {
                    this.a.set(true);
                    if (!this.b && !AnonymousClass1.this.a.g.get()) {
                        b.this.a.a(AnonymousClass1.this.a);
                    }
                }

                @Override // android.webkit.WebViewClient
                @TargetApi(22)
                public final void onReceivedError(WebView webView, int i, String str, String str2) {
                    this.b = true;
                    b.this.a.b(AnonymousClass1.this.a);
                }

                @Override // android.webkit.WebViewClient
                @TargetApi(23)
                public final void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
                    this.b = true;
                    b.this.a.b(AnonymousClass1.this.a);
                }

                @Override // android.webkit.WebViewClient
                @TargetApi(23)
                public final void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
                    this.b = true;
                    b.this.a.b(AnonymousClass1.this.a);
                }

                @Override // android.webkit.WebViewClient
                public final boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) {
                    return (Build.VERSION.SDK_INT < 21 || AnonymousClass1.this.a.i || webResourceRequest.getUrl().toString().equals(AnonymousClass1.this.a.b)) ? false : true;
                }

                @Override // android.webkit.WebViewClient
                public final boolean shouldOverrideUrlLoading(WebView webView, String str) {
                    return (AnonymousClass1.this.a.i || str.equals(AnonymousClass1.this.a.b)) ? false : true;
                }
            }
        }
    }

    /* JADX INFO: compiled from: ClickManager.java */
    final class a extends Handler {
        public a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            try {
                switch (message.what) {
                    case 1:
                        h hVar = new h();
                        com.inmobi.commons.core.configs.b.a().a(hVar, (com.inmobi.commons.core.configs.b.c) null);
                        if (!hVar.g) {
                            com.inmobi.rendering.a.b unused = c.h;
                            int i = c.j.e;
                            int i2 = c.j.b;
                            ArrayList arrayList = new ArrayList();
                            com.inmobi.commons.core.d.b bVarA = com.inmobi.commons.core.d.b.a();
                            if (bVarA.a("click") != 0) {
                                List<ContentValues> listA = bVarA.a("click", com.inmobi.rendering.a.b.a, null, null, CampaignEx.JSON_KEY_ST_TS, "ts < " + (System.currentTimeMillis() - ((long) i2)), "ts ASC ", -1 == i ? null : Integer.toString(i));
                                bVarA.b();
                                Iterator<ContentValues> it = listA.iterator();
                                while (it.hasNext()) {
                                    arrayList.add(com.inmobi.rendering.a.b.a(it.next()));
                                }
                            }
                            List unused2 = c.g = arrayList;
                            if (c.g.isEmpty()) {
                                com.inmobi.rendering.a.b unused3 = c.h;
                                if (com.inmobi.rendering.a.b.a()) {
                                    c.i.set(false);
                                } else {
                                    Message messageObtain = Message.obtain();
                                    messageObtain.what = 1;
                                    sendMessageDelayed(messageObtain, c.j.b * 1000);
                                }
                            } else {
                                com.inmobi.rendering.a.a aVar = (com.inmobi.rendering.a.a) c.g.get(0);
                                Message messageObtain2 = Message.obtain();
                                messageObtain2.what = aVar.h ? 3 : 2;
                                messageObtain2.obj = aVar;
                                long jCurrentTimeMillis = System.currentTimeMillis() - aVar.d;
                                if (jCurrentTimeMillis < c.j.b * 1000) {
                                    sendMessageDelayed(messageObtain2, ((long) (c.j.b * 1000)) - jCurrentTimeMillis);
                                } else {
                                    sendMessage(messageObtain2);
                                }
                            }
                        }
                        break;
                    case 2:
                        if (!com.inmobi.commons.core.utilities.d.a()) {
                            c.i.set(false);
                            c.i();
                        } else {
                            com.inmobi.rendering.a.a aVar2 = (com.inmobi.rendering.a.a) message.obj;
                            if (aVar2.f == 0) {
                                a(aVar2, 1);
                            } else if (aVar2.a(c.j.f)) {
                                a(aVar2, 2);
                            } else {
                                int i3 = (c.j.a - aVar2.f) + 1;
                                if (i3 == 0) {
                                    String unused4 = c.a;
                                    new StringBuilder("Pinging click (").append(aVar2.b).append(") over HTTP");
                                } else {
                                    String unused5 = c.a;
                                    new StringBuilder("Retry attempt #").append(i3).append(" for click (").append(aVar2.b).append(") over HTTP");
                                }
                                new C0103c(new d() { // from class: com.inmobi.rendering.a.c.a.1
                                    @Override // com.inmobi.rendering.a.c.d
                                    public final void a(com.inmobi.rendering.a.a aVar3) {
                                        a.a(a.this, aVar3);
                                    }

                                    @Override // com.inmobi.rendering.a.c.d
                                    public final void b(com.inmobi.rendering.a.a aVar3) {
                                        String unused6 = c.a;
                                        new StringBuilder("Pinging click (").append(aVar3.b).append(") via HTTP failed ...");
                                        c.a(aVar3);
                                        a.b(a.this, aVar3);
                                    }
                                }).a(aVar2);
                            }
                        }
                        break;
                    case 3:
                        if (!com.inmobi.commons.core.utilities.d.a()) {
                            c.i.set(false);
                            c.i();
                        } else {
                            com.inmobi.rendering.a.a aVar3 = (com.inmobi.rendering.a.a) message.obj;
                            if (aVar3.f == 0) {
                                a(aVar3, 1);
                            } else if (aVar3.a(c.j.f)) {
                                a(aVar3, 2);
                            } else {
                                int i4 = (c.j.a - aVar3.f) + 1;
                                if (i4 == 0) {
                                    String unused6 = c.a;
                                    new StringBuilder("Pinging click (").append(aVar3.b).append(") in WebView");
                                } else {
                                    String unused7 = c.a;
                                    new StringBuilder("Retry attempt #").append(i4).append(" for click (").append(aVar3.b).append(") using WebView");
                                }
                                new b(new d() { // from class: com.inmobi.rendering.a.c.a.2
                                    @Override // com.inmobi.rendering.a.c.d
                                    public final void a(com.inmobi.rendering.a.a aVar4) {
                                        a.a(a.this, aVar4);
                                    }

                                    @Override // com.inmobi.rendering.a.c.d
                                    public final void b(com.inmobi.rendering.a.a aVar4) {
                                        String unused8 = c.a;
                                        new StringBuilder("Pinging click (").append(aVar4.b).append(") via WebView failed ...");
                                        c.a(aVar4);
                                        a.b(a.this, aVar4);
                                    }
                                }).a(aVar3);
                            }
                        }
                        break;
                    case 5:
                        com.inmobi.rendering.a.a aVar4 = (com.inmobi.rendering.a.a) message.obj;
                        HashMap map = new HashMap();
                        map.put("pingUrl", aVar4.b);
                        switch (message.arg1) {
                            case 1:
                                map.put(IronSourceConstants.ERROR_CODE_KEY, "MaxRetryCountReached");
                                break;
                            case 2:
                                map.put(IronSourceConstants.ERROR_CODE_KEY, "ExpiredClick");
                                break;
                        }
                        try {
                            com.inmobi.commons.core.e.b.a();
                            com.inmobi.commons.core.e.b.a(CampaignUnit.JSON_KEY_ADS, "PingDiscarded", map);
                            break;
                        } catch (Exception e) {
                            String unused8 = c.a;
                            new StringBuilder("Error in submitting telemetry event : (").append(e.getMessage()).append(")");
                            break;
                        }
                    case 4:
                        com.inmobi.rendering.a.a aVar5 = (com.inmobi.rendering.a.a) message.obj;
                        String unused9 = c.a;
                        new StringBuilder("Processing click (").append(aVar5.b).append(") completed");
                        com.inmobi.rendering.a.b unused10 = c.h;
                        com.inmobi.rendering.a.b.a(aVar5);
                        c.g.remove(aVar5);
                        if (c.g.isEmpty()) {
                            com.inmobi.rendering.a.b unused11 = c.h;
                            if (com.inmobi.rendering.a.b.a()) {
                                String unused12 = c.a;
                                c.i.set(false);
                            } else {
                                Message messageObtain3 = Message.obtain();
                                messageObtain3.what = 1;
                                sendMessage(messageObtain3);
                            }
                        } else {
                            com.inmobi.rendering.a.a aVar6 = (com.inmobi.rendering.a.a) c.g.get(0);
                            Message messageObtain4 = Message.obtain();
                            messageObtain4.what = aVar6.h ? 3 : 2;
                            messageObtain4.obj = aVar6;
                            sendMessage(messageObtain4);
                        }
                        break;
                }
            } catch (Exception e2) {
                String unused13 = c.a;
                new StringBuilder("SDK encountered unexpected error in processing ping; ").append(e2.getMessage());
            }
        }

        private void a(com.inmobi.rendering.a.a aVar, int i) {
            Message messageObtain = Message.obtain();
            messageObtain.what = 5;
            messageObtain.obj = aVar;
            messageObtain.arg1 = i;
            sendMessage(messageObtain);
        }

        static /* synthetic */ void a(a aVar, com.inmobi.rendering.a.a aVar2) {
            Message messageObtain = Message.obtain();
            messageObtain.what = 4;
            messageObtain.obj = aVar2;
            aVar.sendMessage(messageObtain);
        }

        static /* synthetic */ void b(a aVar, com.inmobi.rendering.a.a aVar2) {
            int iIndexOf = c.g.indexOf(aVar2);
            if (-1 != iIndexOf) {
                com.inmobi.rendering.a.a aVar3 = (com.inmobi.rendering.a.a) c.g.get(iIndexOf == c.g.size() + (-1) ? 0 : iIndexOf + 1);
                Message messageObtain = Message.obtain();
                messageObtain.what = aVar3.h ? 3 : 2;
                messageObtain.obj = aVar3;
                if (System.currentTimeMillis() - aVar3.d < c.j.b * 1000) {
                    aVar.sendMessageDelayed(messageObtain, c.j.b * 1000);
                } else {
                    aVar.sendMessage(messageObtain);
                }
            }
        }
    }

    static /* synthetic */ void a(c cVar, final com.inmobi.rendering.a.a aVar) {
        h.a(aVar, j.d);
        if (!com.inmobi.commons.core.utilities.d.a()) {
            i.set(false);
            i();
        } else {
            d.submit(new Runnable() { // from class: com.inmobi.rendering.a.c.4
                @Override // java.lang.Runnable
                public final void run() {
                    c.this.l = SystemClock.elapsedRealtime();
                    if (aVar.h) {
                        new b(c.this.m).a(aVar);
                    } else {
                        new C0103c(c.this.m).a(aVar);
                    }
                }
            });
        }
    }

    static /* synthetic */ void a(com.inmobi.rendering.a.a aVar) {
        if (aVar.f <= 0) {
            return;
        }
        aVar.f--;
        aVar.d = System.currentTimeMillis();
        com.inmobi.commons.core.d.b bVarA = com.inmobi.commons.core.d.b.a();
        bVarA.b("click", com.inmobi.rendering.a.b.b(aVar), "id = ?", new String[]{String.valueOf(aVar.a)});
        bVarA.b();
    }
}
