package com.facebook.ads.internal.adapters.c;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.Handler;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.facebook.ads.AdError;
import com.facebook.ads.internal.adapters.b.n;
import com.facebook.ads.internal.adapters.b.o;
import com.facebook.ads.internal.adapters.b.p;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.FacebookAudienceNetworkNetworkBridge;
import com.safedk.android.utils.Logger;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes5.dex */
public final class a {

    /* JADX INFO: renamed from: com.facebook.ads.internal.adapters.c.a$1, reason: invalid class name */
    /* JADX INFO: loaded from: classes2.dex */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] a = null;

        static {
            Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/adapters/c/a$1;-><clinit>()V");
            if (DexBridge.isSDKEnabled("com.facebook.ads")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/adapters/c/a$1;-><clinit>()V");
                safedk_a$1_clinit_c3527ce262a746175d6e9430416b7333();
                startTimeStats.stopMeasure("Lcom/facebook/ads/internal/adapters/c/a$1;-><clinit>()V");
            }
        }

        static void safedk_a$1_clinit_c3527ce262a746175d6e9430416b7333() {
            a = new int[p.values().length];
            try {
                a[p.b.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                a[p.c.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
        }
    }

    /* JADX INFO: renamed from: com.facebook.ads.internal.adapters.c.a$a, reason: collision with other inner class name */
    /* JADX INFO: loaded from: classes2.dex */
    private static class C0043a implements com.facebook.ads.internal.h.a {
        final Context a;
        final WeakReference<b> b;
        final com.facebook.ads.internal.h.b c;
        final n d;
        final boolean e;

        private C0043a(Context context, b bVar, com.facebook.ads.internal.h.b bVar2, n nVar, boolean z) {
            this.a = context;
            this.b = new WeakReference<>(bVar);
            this.c = bVar2;
            this.d = nVar;
            this.e = z;
        }

        /* synthetic */ C0043a(Context context, b bVar, com.facebook.ads.internal.h.b bVar2, n nVar, boolean z, AnonymousClass1 anonymousClass1) {
            this(context, bVar, bVar2, nVar, z);
        }

        private void a(boolean z) {
            if (this.b.get() == null) {
                return;
            }
            if (this.d.k() == p.a) {
                WebView webView = new WebView(this.a);
                webView.getSettings().setCacheMode(1);
                webView.setWebViewClient(new c(this.d, this.b, this.e));
                FacebookAudienceNetworkNetworkBridge.webviewLoadUrl(webView, this.d.a());
                return;
            }
            String strA = this.d.a();
            if (z) {
                strA = this.d.k() == p.c ? this.c.d(this.d.a()) : this.c.c(this.d.a());
            }
            this.d.a(strA);
            this.b.get().a();
        }

        @Override // com.facebook.ads.internal.h.a
        public void a() {
            a(true);
        }

        @Override // com.facebook.ads.internal.h.a
        public void b() {
            if (this.b.get() == null) {
                return;
            }
            if (this.e) {
                this.b.get().a(AdError.CACHE_ERROR);
            } else {
                a(false);
            }
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    public interface b {
        void a();

        void a(AdError adError);
    }

    /* JADX INFO: loaded from: classes2.dex */
    private static class c extends WebViewClient {
        boolean a = false;
        final n b;
        final WeakReference<b> c;
        final boolean d;

        c(n nVar, WeakReference<b> weakReference, boolean z) {
            this.b = nVar;
            this.c = weakReference;
            this.d = z;
        }

        private void a() {
            if (this.c.get() != null) {
                this.c.get().a();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void a(WebResourceError webResourceError) {
            if (this.c.get() == null) {
                return;
            }
            if (this.d) {
                this.c.get().a(AdError.CACHE_ERROR);
            } else {
                a();
            }
        }

        @Override // android.webkit.WebViewClient
        public void onLoadResource(WebView view, String url) {
            super.onLoadResource(view, url);
            CreativeInfoManager.onResourceLoaded("com.facebook.ads", view, url);
        }

        @Override // android.webkit.WebViewClient
        public void onPageFinished(WebView webView, String str) {
            Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/adapters/c/a$c;->onPageFinished(Landroid/webkit/WebView;Ljava/lang/String;)V");
            FacebookAudienceNetworkNetworkBridge.webViewOnPageFinished(webView, str);
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/adapters/c/a$c;->onPageFinished(Landroid/webkit/WebView;Ljava/lang/String;)V");
            safedk_a$c_onPageFinished_c831623162e0144c610689e412efe4a8(webView, str);
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/adapters/c/a$c;->onPageFinished(Landroid/webkit/WebView;Ljava/lang/String;)V");
        }

        @Override // android.webkit.WebViewClient
        public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
            super.onPageStarted(webView, str, bitmap);
            new Handler().postDelayed(new Runnable() { // from class: com.facebook.ads.internal.adapters.c.a.c.1
                @Override // java.lang.Runnable
                public void run() {
                    if (c.this.a) {
                        return;
                    }
                    c.this.a(null);
                }
            }, this.b.g());
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
            this.a = true;
            a(webResourceError);
        }

        public void safedk_a$c_onPageFinished_c831623162e0144c610689e412efe4a8(WebView p0, String p1) {
            this.a = true;
            a();
        }

        @Override // android.webkit.WebViewClient
        public WebResourceResponse shouldInterceptRequest(WebView view, String url) {
            return CreativeInfoManager.onWebViewResponse("com.facebook.ads", url, super.shouldInterceptRequest(view, url));
        }
    }

    public static void a(Context context, o oVar, boolean z, b bVar) {
        if (com.facebook.ads.internal.r.a.n(context)) {
            bVar.a();
            return;
        }
        n nVarJ = oVar.f().j();
        com.facebook.ads.internal.h.b bVar2 = new com.facebook.ads.internal.h.b(context);
        if (nVarJ == null) {
            bVar.a(AdError.CACHE_ERROR);
            return;
        }
        switch (AnonymousClass1.a[nVarJ.k().ordinal()]) {
            case 1:
                bVar2.a(nVarJ.a());
                break;
            case 2:
                bVar2.b(nVarJ.a());
                break;
        }
        bVar2.a(oVar.b().b(), -1, -1);
        bVar2.a(nVarJ.b(), -1, -1);
        bVar2.a(new C0043a(context, bVar, bVar2, nVarJ, z, null));
    }
}
