package com.p002iqzone.imd;

import android.content.Context;
import android.webkit.JavascriptInterface;
import android.webkit.WebView;
import iqzone.dv;
import iqzone.fj;
import iqzone.gd;
import iqzone.gk;
import iqzone.gr;
import iqzone.gv;
import iqzone.kw;
import java.util.Map;
import java.util.Timer;
import java.util.TimerTask;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public class JSWebViewInterface {
    private final WebView a;
    private final Context b;
    private final gr c;
    private final Executor d;
    private final fj e;
    private final Map<String, String> f;
    private kw<Void, gk> g;
    private boolean h = false;
    private boolean i = false;
    private dv j;

    public JSWebViewInterface(Context context, fj iQzoneContext, Map<String, String> properties, gr listener, Executor threads, WebView webView, kw<Void, gk> callback) {
        this.e = iQzoneContext;
        this.d = threads;
        this.c = listener;
        this.b = context;
        this.f = properties;
        this.a = webView;
        this.g = callback;
    }

    @JavascriptInterface
    public void adLoaded() throws gv {
        this.h = true;
        this.j = new dv(this.b, this.e, this.f, this.c, this.d, this.a);
        this.g.a(new gk(true, this.j));
    }

    public void adVideoComplete() {
        if (this.j != null) {
            gd onComplete = this.j.b();
            onComplete.a(false);
        }
    }

    @JavascriptInterface
    public void adClickThru() {
        this.c.a();
    }

    @JavascriptInterface
    public void adUnavailable() throws gv {
        this.i = true;
        if (this.h) {
            throw new gv("adUnavailable hit AFTER adLoaded. Report this issue to LKQD.");
        }
        this.g.a(new gk(false, null));
    }

    public void timeoutTimerStart(final kw<Void, gk> callback, int time) {
        Timer timer = new Timer();
        timer.schedule(new TimerTask() { // from class: com.iqzone.imd.JSWebViewInterface.1
            @Override // java.util.TimerTask, java.lang.Runnable
            public void run() {
                if (!JSWebViewInterface.this.h && !JSWebViewInterface.this.i) {
                    callback.a(new gk(false, null));
                }
            }
        }, time);
    }
}
