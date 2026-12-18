package com.moat.analytics.mobile.sma;

import android.annotation.TargetApi;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.support.annotation.UiThread;
import android.support.v4.content.LocalBroadcastManager;
import android.webkit.ValueCallback;
import android.webkit.WebView;
import com.google.android.gms.common.server.FavaDiagnosticsEntity;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.MoatAnalyticsNetworkBridge;
import com.safedk.android.utils.Logger;
import com.soomla.traceback.integrations.unityads.TracebackUnityAds;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
class j {
    private final WeakReference<WebView> e;
    private final a l;
    private int b = 0;
    private boolean c = false;
    boolean a = false;
    private boolean d = false;
    private final AtomicBoolean h = new AtomicBoolean(false);
    private final BroadcastReceiver m = new AnonymousClass2(this);
    private final BroadcastReceiver n = new AnonymousClass3(this);
    private final s.a j = new s.a();
    private final LinkedList<String> g = new LinkedList<>();
    private final List<String> k = new ArrayList();
    private final Map<b, String> f = new WeakHashMap();
    private final long i = System.currentTimeMillis();

    /* JADX INFO: renamed from: com.moat.analytics.mobile.sma.j$2, reason: invalid class name */
    /* JADX INFO: loaded from: classes4.dex */
    class AnonymousClass2 extends BroadcastReceiver {
        final /* synthetic */ j a;

        /* JADX WARN: Illegal instructions before constructor call */
        AnonymousClass2(j jVar) {
            Logger.d("MoatAnalytics|SafeDK: Execution> Lcom/moat/analytics/mobile/sma/j$2;-><init>(Lcom/moat/analytics/mobile/sma/j;)V");
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            this(jVar, startTimeStats);
            startTimeStats.stopMeasure("Lcom/moat/analytics/mobile/sma/j$2;-><init>(Lcom/moat/analytics/mobile/sma/j;)V");
        }

        private AnonymousClass2(j p1, StartTimeStats p2) {
            Logger.d("MoatAnalytics|SafeDK: Execution> Lcom/moat/analytics/mobile/sma/j$2;-><init>(Lcom/moat/analytics/mobile/sma/j;)V");
            if (DexBridge.startMeasureIfSDKEnabled("com.moat.analytics|Lcom/moat/analytics/mobile/sma/j$2;-><init>(Lcom/moat/analytics/mobile/sma/j;)V")) {
                this.a = p1;
            } else {
                this.a = p1;
            }
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            Logger.d("MoatAnalytics|SafeDK: Execution> Lcom/moat/analytics/mobile/sma/j$2;->onReceive(Landroid/content/Context;Landroid/content/Intent;)V");
            if (DexBridge.isSDKEnabled("com.moat.analytics")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.moat.analytics", "Lcom/moat/analytics/mobile/sma/j$2;->onReceive(Landroid/content/Context;Landroid/content/Intent;)V");
                safedk_j$2_onReceive_e05d3441d9b4e6fec73a7234b63bf6bb(context, intent);
                startTimeStats.stopMeasure("Lcom/moat/analytics/mobile/sma/j$2;->onReceive(Landroid/content/Context;Landroid/content/Intent;)V");
            }
        }

        public void safedk_j$2_onReceive_e05d3441d9b4e6fec73a7234b63bf6bb(Context p0, Intent p1) {
            try {
                this.a.c();
            } catch (Exception e) {
                m.a(e);
            }
            if (System.currentTimeMillis() - this.a.i > 30000) {
                this.a.e();
            }
        }
    }

    /* JADX INFO: renamed from: com.moat.analytics.mobile.sma.j$3, reason: invalid class name */
    /* JADX INFO: loaded from: classes4.dex */
    class AnonymousClass3 extends BroadcastReceiver {
        final /* synthetic */ j a;

        /* JADX WARN: Illegal instructions before constructor call */
        AnonymousClass3(j jVar) {
            Logger.d("MoatAnalytics|SafeDK: Execution> Lcom/moat/analytics/mobile/sma/j$3;-><init>(Lcom/moat/analytics/mobile/sma/j;)V");
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            this(jVar, startTimeStats);
            startTimeStats.stopMeasure("Lcom/moat/analytics/mobile/sma/j$3;-><init>(Lcom/moat/analytics/mobile/sma/j;)V");
        }

        private AnonymousClass3(j p1, StartTimeStats p2) {
            Logger.d("MoatAnalytics|SafeDK: Execution> Lcom/moat/analytics/mobile/sma/j$3;-><init>(Lcom/moat/analytics/mobile/sma/j;)V");
            if (DexBridge.startMeasureIfSDKEnabled("com.moat.analytics|Lcom/moat/analytics/mobile/sma/j$3;-><init>(Lcom/moat/analytics/mobile/sma/j;)V")) {
                this.a = p1;
            } else {
                this.a = p1;
            }
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            Logger.d("MoatAnalytics|SafeDK: Execution> Lcom/moat/analytics/mobile/sma/j$3;->onReceive(Landroid/content/Context;Landroid/content/Intent;)V");
            if (DexBridge.isSDKEnabled("com.moat.analytics")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.moat.analytics", "Lcom/moat/analytics/mobile/sma/j$3;->onReceive(Landroid/content/Context;Landroid/content/Intent;)V");
                safedk_j$3_onReceive_9f0f4e851b43d0e07879485404afa3fc(context, intent);
                startTimeStats.stopMeasure("Lcom/moat/analytics/mobile/sma/j$3;->onReceive(Landroid/content/Context;Landroid/content/Intent;)V");
            }
        }

        public void safedk_j$3_onReceive_9f0f4e851b43d0e07879485404afa3fc(Context p0, Intent p1) {
            try {
                this.a.d();
            } catch (Exception e) {
                m.a(e);
            }
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX INFO: loaded from: classes4.dex */
    static final class a {
        public static final a a = null;
        public static final a b = null;
        public static final a c = null;
        private static final /* synthetic */ a[] d = null;

        static {
            Logger.d("MoatAnalytics|SafeDK: Execution> Lcom/moat/analytics/mobile/sma/j$a;-><clinit>()V");
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.moat.analytics", "Lcom/moat/analytics/mobile/sma/j$a;-><clinit>()V");
            safedk_j$a_clinit_15eff5d061b08f2a5229470a6970a667();
            startTimeStats.stopMeasure("Lcom/moat/analytics/mobile/sma/j$a;-><clinit>()V");
        }

        private a(String str, int i) {
            super(str, i);
        }

        static void safedk_j$a_clinit_15eff5d061b08f2a5229470a6970a667() {
            a = new a("WEBVIEW", 0);
            b = new a("NATIVE_DISPLAY", 1);
            c = new a("NATIVE_VIDEO", 2);
            d = new a[]{a, b, c};
        }

        public static a valueOf(String str) {
            return (a) Enum.valueOf(a.class, str);
        }

        public static a[] values() {
            return (a[]) d.clone();
        }
    }

    j(WebView webView, a aVar) {
        this.e = new WeakReference<>(webView);
        this.l = aVar;
        IntentFilter intentFilter = new IntentFilter("UPDATE_METADATA");
        IntentFilter intentFilter2 = new IntentFilter("UPDATE_VIEW_INFO");
        LocalBroadcastManager.getInstance(s.c()).registerReceiver(this.m, intentFilter);
        LocalBroadcastManager.getInstance(s.c()).registerReceiver(this.n, intentFilter2);
        try {
            p.a(3, "JavaScriptBridge", this, b() ? "bridge installed" : "bridge not installed");
        } catch (Exception e) {
            m.a(e);
        }
    }

    private boolean a(WebView webView, String str) {
        if (webView == null) {
            p.a(6, "JavaScriptBridge", this, "WebView is null. Can't " + str);
            return false;
        }
        if (webView.getSettings().getJavaScriptEnabled()) {
            return true;
        }
        p.a(6, "JavaScriptBridge", this, "JavaScript is not enabled in the given WebView. Can't " + str);
        return false;
    }

    private boolean b() {
        if (h() != null && !a(h(), "installBridge")) {
            return false;
        }
        this.a = true;
        i.a().a(s.c(), this);
        return true;
    }

    static /* synthetic */ int c(j jVar) {
        int i = jVar.b;
        jVar.b = i + 1;
        return i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c() {
        try {
            if (w.a().a == w.d.a) {
                return;
            }
            if (!this.d) {
                p.a(3, "JavaScriptBridge", this, "Ready for communication (setting environment variables).");
                this.d = true;
            }
            String str = String.format("javascript:(function(f,k){function l(){function e(a){var b=a.c,c=a.a,e=a.b;a=a.f;var d=[];if(c)b[c]&&d.push(b[c].fn[0]);else for(key in b)if(b[key])for(var h=0,f=b[key].fn.length;h<f;h++)d.push(b[key].fn[h]);h=0;for(f=d.length;h<f;h++){var g=d[h];if('function'===typeof g)try{e?g(e):g()}catch(k){}a&&delete b[c]}}function d(a,b,c){'function'===typeof a&&(b===kuea&&c[b]?c[b].fn.push(a):c[b]={ts:+new Date,fn:[a]})}kuea=+new Date;iymv={};briz=!1;ewat=+new Date;bnkr=[];bjmk={};dptk={};uqaj={};ryup={};yhgt={};csif={};this.h=function(a){this.namespace=a.namespace;this.version=a.version;this.appName=a.appName;this.deviceOS=a.deviceOS;this.isNative=a.isNative;this.versionHash=a.versionHash;this.aqzx=a.aqzx;this.appId=a.appId};this.nvsj=function(a){briz||(d(a,ewat,iymv),briz=!0)};this.bpsy=function(a,b){var c=b||kuea;c!==kuea&&bjmk[c]||d(a,c,bjmk)};this.qmrv=function(a,b){var c=b||kuea;c!==kuea&&uqaj[c]||d(a,c,uqaj)};this.lgpr=function(a,b){d(a,b||kuea,yhgt)};this.hgen=function(a,b){d(a,b||kuea,csif)};this.xrnk=function(a){delete yhgt[a||kuea]};this.vgft=function(a){return dptk[a||kuea]||!1};this.lkpu=function(a){return ryup[a||kuea]||!1};this.crts=function(a){g();var b={c:iymv,b:a,a:ewat};briz?e(b):bnkr.push(a)};this.mqjh=function(a){g();var b=a||kuea;dptk[b]=!0;var c={c:bjmk,f:!0};b!==kuea&&(c.b=a,c.a=a);e(c)};this.egpw=function(a){var b=a||kuea;ryup[b]=!0;var c={c:uqaj,f:!0};b!==kuea&&(c.b=a,c.a=a);e(c)};this.sglu=function(a){g();var b={c:yhgt,b:a.event||a,f:!1};(a.adKey||kuea)!==kuea&&(b.a=a.adKey);e(b);return 0<Object.keys(yhgt).length};this.ucbx=function(a){e({a:a.adKey||kuea,c:csif,b:a.event,f:!1})}}function g(){if(0===parseInt(f.MoatMAK.isNative)&&!g.g)if(document.getElementById('moat-frame'))g.g=!0;else{var e=document.createElement('script');e.src='https://z.moatads.com/mmakh092348539847/moatframe.js';e.id='moat-frame';var d=document.getElementsByTagName('head')[0]||document.documentElement;d&&d.insertBefore(e,d.firstChild)}}'undefined'===typeof f.MoatMAK&&(f.MoatMAK=new l,f.MoatMAK.h(k),f.__zMoatInit__=!0)})(window,%s);", i());
            if (g()) {
                MoatAnalyticsNetworkBridge.webviewLoadUrl(h(), str);
            }
        } catch (Exception e) {
            p.a("JavaScriptBridge", this, "Failed to initialize communication (did not set environment variables).", e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @TargetApi(19)
    public void d() {
        try {
            if (w.a().a == w.d.a) {
                return;
            }
            if (this.e == null || !g() || (this.c && h().getUrl() == null)) {
                if (this.e == null) {
                    p.a(3, "JavaScriptBridge", this, "WebView ref became null, stopping tracking loop");
                } else {
                    p.a(3, "JavaScriptBridge", this, "WebView became null" + (h() == null ? "" : "based on null url") + ", stopping tracking loop");
                }
                f();
                return;
            }
            if (h().getUrl() != null) {
                this.c = true;
            }
            Iterator<Map.Entry<b, String>> it = this.f.entrySet().iterator();
            while (it.hasNext()) {
                b key = it.next().getKey();
                if (key == null || key.d() == null) {
                    p.a(3, "JavaScriptBridge", this, "Tracker has no subject");
                    if (key == null || !key.c) {
                        c(key);
                    }
                }
                if (key.d) {
                    f(String.format("javascript: MoatMAK.mqjh(\"%s\")", key.b));
                    String str = String.format("javascript: MoatMAK.sglu(%s)", key.f());
                    if (Build.VERSION.SDK_INT >= 19) {
                        h().evaluateJavascript(str, new ValueCallback<String>() { // from class: com.moat.analytics.mobile.sma.j.1
                            @Override // android.webkit.ValueCallback
                            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                            public void onReceiveValue(String str2) {
                                if (str2 == null || str2.equalsIgnoreCase("null") || str2.equalsIgnoreCase("false")) {
                                    p.a(3, "JavaScriptBridge", j.this, "Received value is:" + (str2 == null ? "null" : "(String)" + str2));
                                    if (j.this.b >= 150) {
                                        j.this.f();
                                    }
                                    j.c(j.this);
                                    return;
                                }
                                if (!str2.equalsIgnoreCase("true")) {
                                    p.a(3, "JavaScriptBridge", j.this, "Received unusual value from Javascript:" + str2);
                                    return;
                                }
                                if (j.this.b != 0) {
                                    p.a(3, "JavaScriptBridge", j.this, "Javascript has found ad");
                                    j.this.e();
                                }
                                j.this.b = 0;
                            }
                        });
                    } else {
                        MoatAnalyticsNetworkBridge.webviewLoadUrl(h(), str);
                    }
                }
            }
        } catch (Exception e) {
            m.a(e);
            f();
        }
    }

    private void d(b bVar) {
        p.a(3, "JavaScriptBridge", this, "Stopping view update loop");
        if (bVar != null) {
            i.a().a(bVar);
        }
    }

    private void d(String str) {
        if (this.k.size() >= 50) {
            this.k.subList(0, 25).clear();
        }
        this.k.add(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e() {
        p.a(3, "JavaScriptBridge", this, "Stopping metadata reporting loop");
        i.a().a(this);
        LocalBroadcastManager.getInstance(s.c()).unregisterReceiver(this.m);
    }

    private boolean e(String str) {
        if (this.a) {
            return true;
        }
        p.a(6, "JavaScriptBridge", this, "Bridge is not installed in the given WebView. Can't " + str);
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void f() {
        p.a(3, "JavaScriptBridge", this, "Cleaning up");
        e();
        Iterator<Map.Entry<b, String>> it = this.f.entrySet().iterator();
        while (it.hasNext()) {
            d(it.next().getKey());
        }
        this.f.clear();
        LocalBroadcastManager.getInstance(s.c()).unregisterReceiver(this.n);
    }

    @UiThread
    private void f(String str) {
        if (g()) {
            MoatAnalyticsNetworkBridge.webviewLoadUrl(h(), str);
        }
    }

    private boolean g() {
        return h() != null;
    }

    private WebView h() {
        return this.e.get();
    }

    private String i() {
        try {
            HashMap map = new HashMap();
            String strA = this.j.a();
            String strB = this.j.b();
            String string = Integer.toString(Build.VERSION.SDK_INT);
            String strB2 = s.b();
            String str = this.l == a.a ? "0" : "1";
            map.put("versionHash", "953154ac4464acdcdc8f392f879c5bd5798cd286");
            map.put("appName", strA);
            map.put(FavaDiagnosticsEntity.EXTRA_NAMESPACE, "SMA");
            map.put("version", TracebackUnityAds.SDK_MAX_SUPPORTED_VERSION);
            map.put("deviceOS", string);
            map.put("isNative", str);
            map.put("appId", strB);
            if (strB2 != null) {
                map.put("aqzx", strB2);
            }
            return new JSONObject(map).toString();
        } catch (Exception e) {
            return "{}";
        }
    }

    void a() {
        p.a(3, "JavaScriptBridge", this, "webViewReady");
        this.h.compareAndSet(false, true);
        e();
        Iterator<String> it = this.k.iterator();
        while (it.hasNext()) {
            f(it.next());
        }
        this.k.clear();
    }

    void a(b bVar) {
        if (bVar != null) {
            p.a(3, "JavaScriptBridge", this, "adding tracker" + bVar.b);
            this.f.put(bVar, "");
        }
    }

    void a(String str) {
        String str2 = String.format("javascript: MoatMAK.crts(%s)", str);
        if (this.h.get()) {
            f(str2);
        } else {
            d(str2);
        }
    }

    @UiThread
    void a(String str, JSONObject jSONObject) {
        String string = jSONObject.toString();
        if (this.h.get() && g()) {
            f(String.format("javascript:%s.dispatchEvent(%s);", str, string));
        } else {
            this.g.add(string);
        }
    }

    void b(String str) {
        p.a(3, "JavaScriptBridge", this, "markUserInteractionEvent:" + str);
        String str2 = String.format("javascript: MoatMAK.ucbx(%s)", str);
        if (this.h.get()) {
            f(str2);
        } else {
            d(str2);
        }
    }

    boolean b(b bVar) {
        try {
            if (!g() || !a(h(), "startTracking") || !e("startTracking")) {
                return false;
            }
            if (bVar.d() == null) {
                if (!bVar.c) {
                    p.a(3, "JavaScriptBridge", this, "Tracker subject is null, won't start tracking");
                    return false;
                }
                p.a(3, "JavaScriptBridge", this, "Tracker subject is null at start");
            }
            p.a(3, "JavaScriptBridge", this, "Starting tracking on tracker" + bVar.b);
            f(String.format("javascript: MoatMAK.mqjh(\"%s\")", bVar.b));
            i.a().a(s.c(), bVar);
            return true;
        } catch (Exception e) {
            p.a("JavaScriptBridge", this, "Failed to initialize impression start.", e);
            return false;
        }
    }

    void c(String str) {
        p.a(3, "JavaScriptBridge", this, "flushDispatchQueue");
        this.h.compareAndSet(false, true);
        if (this.g.size() >= 200) {
            LinkedList linkedList = new LinkedList();
            for (int i = 0; i < 10; i++) {
                linkedList.addFirst(this.g.removeFirst());
            }
            int iMin = Math.min(Math.min(this.g.size() / 200, 10) + 200, this.g.size());
            for (int i2 = 0; i2 < iMin; i2++) {
                this.g.removeFirst();
            }
            Iterator it = linkedList.iterator();
            while (it.hasNext()) {
                this.g.addFirst((String) it.next());
            }
        }
        int i3 = 0;
        while (!this.g.isEmpty() && i3 < 200) {
            i3++;
            StringBuilder sb = new StringBuilder();
            boolean z = true;
            while (!this.g.isEmpty() && i3 < 200) {
                int i4 = i3 + 1;
                String first = this.g.getFirst();
                if (sb.length() + first.length() > 2000) {
                    i3 = i4;
                    break;
                }
                this.g.removeFirst();
                if (z) {
                    z = false;
                } else {
                    sb.append(",");
                }
                sb.append(first);
                i3 = i4;
            }
            f(String.format("javascript:%s.dispatchMany([%s])", str, sb.toString()));
        }
        this.g.clear();
    }

    boolean c(b bVar) {
        boolean z = true;
        if (g() && a(h(), "stopTracking") && e("stopTracking")) {
            try {
                p.a(3, "JavaScriptBridge", this, "Ending tracking on tracker" + bVar.b);
                f(String.format("javascript: MoatMAK.egpw(\"%s\")", bVar.b));
            } catch (Exception e) {
                p.a("JavaScriptBridge", this, "Failed to end impression.", e);
            }
        } else {
            z = false;
        }
        if (this.l == a.b) {
            d(bVar);
        } else {
            f();
        }
        this.f.remove(bVar);
        return z;
    }

    protected void finalize() throws Throwable {
        try {
            super.finalize();
            p.a(3, "JavaScriptBridge", this, "finalize");
            f();
        } catch (Exception e) {
            m.a(e);
        }
    }
}
