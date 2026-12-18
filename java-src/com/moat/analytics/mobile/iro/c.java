package com.moat.analytics.mobile.iro;

import android.app.Activity;
import android.support.annotation.CallSuper;
import android.support.annotation.Nullable;
import android.text.TextUtils;
import android.view.View;
import android.webkit.WebView;
import com.ironsource.sdk.constants.Constants;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import org.codehaus.jackson.util.MinimalPrettyPrinter;

/* JADX INFO: loaded from: classes.dex */
abstract class c {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private WeakReference<View> f257;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private final boolean f258;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private boolean f259;

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    TrackerListener f260;

    /* JADX INFO: renamed from: ˊॱ, reason: contains not printable characters */
    private final y f261;

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    o f262 = null;

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    final String f263;

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    f f264;

    /* JADX INFO: renamed from: ˏॱ, reason: contains not printable characters */
    private boolean f265;

    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    WeakReference<WebView> f266;

    /* JADX INFO: renamed from: ᐝ, reason: contains not printable characters */
    final boolean f267;

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    abstract String mo233();

    c(@Nullable View view, boolean z, boolean z2) {
        b.m225(3, "BaseTracker", this, "Initializing.");
        this.f263 = z ? "m" + hashCode() : "";
        this.f257 = new WeakReference<>(view);
        this.f258 = z;
        this.f267 = z2;
        this.f259 = false;
        this.f265 = false;
        this.f261 = new y();
    }

    public void setListener(TrackerListener trackerListener) {
        this.f260 = trackerListener;
    }

    public void removeListener() {
        this.f260 = null;
    }

    public void startTracking() {
        try {
            b.m225(3, "BaseTracker", this, "In startTracking method.");
            mo236();
            if (this.f260 != null) {
                this.f260.onTrackingStarted("Tracking started on " + b.m227(this.f257.get()));
            }
            String str = "startTracking succeeded for " + b.m227(this.f257.get());
            b.m225(3, "BaseTracker", this, str);
            b.m223("[SUCCESS] ", mo233() + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + str);
        } catch (Exception e) {
            m239("startTracking", e);
        }
    }

    @CallSuper
    public void stopTracking() {
        boolean z = true;
        try {
            b.m225(3, "BaseTracker", this, "In stopTracking method.");
            this.f265 = true;
            if (this.f264 == null) {
                z = false;
            } else {
                this.f264.m277(this);
            }
        } catch (Exception e) {
            o.m337(e);
        }
        b.m225(3, "BaseTracker", this, "Attempt to stop tracking ad impression was " + (z ? "" : "un") + "successful.");
        b.m223(z ? "[SUCCESS] " : "[ERROR] ", mo233() + " stopTracking " + (z ? "succeeded" : Constants.ParametersKeys.FAILED) + " for " + b.m227(this.f257.get()));
        if (this.f260 != null) {
            this.f260.onTrackingStopped("");
            this.f260 = null;
        }
    }

    @CallSuper
    public void changeTargetView(View view) {
        b.m225(3, "BaseTracker", this, "changing view to " + b.m227(view));
        this.f257 = new WeakReference<>(view);
    }

    @Deprecated
    public void setActivity(Activity activity) {
    }

    @CallSuper
    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    void mo236() throws o {
        b.m225(3, "BaseTracker", this, "Attempting to start impression.");
        m234();
        if (this.f259) {
            throw new o("Tracker already started");
        }
        if (!this.f265) {
            mo238(new ArrayList());
            if (this.f264 != null) {
                this.f264.m279(this);
                this.f259 = true;
                b.m225(3, "BaseTracker", this, "Impression started.");
                return;
            }
            b.m225(3, "BaseTracker", this, "Bridge is null, won't start tracking");
            throw new o("Bridge is null");
        }
        throw new o("Tracker already stopped");
    }

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    final void m235(WebView webView) throws o {
        if (webView != null) {
            this.f266 = new WeakReference<>(webView);
            if (this.f264 == null) {
                if (!(this.f258 || this.f267)) {
                    b.m225(3, "BaseTracker", this, "Attempting bridge installation.");
                    if (this.f266.get() != null) {
                        this.f264 = new f(this.f266.get(), f.b.f307);
                        b.m225(3, "BaseTracker", this, "Bridge installed.");
                    } else {
                        this.f264 = null;
                        b.m225(3, "BaseTracker", this, "Bridge not installed, WebView is null.");
                    }
                }
            }
            if (this.f264 != null) {
                this.f264.m276(this);
            }
        }
    }

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    final void m234() throws o {
        if (this.f262 != null) {
            throw new o("Tracker initialization failed: " + this.f262.getMessage());
        }
    }

    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    final boolean m240() {
        return this.f259 && !this.f265;
    }

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    final View m230() {
        return this.f257.get();
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    final String m231() {
        this.f261.m390(this.f263, this.f257.get());
        return this.f261.f437;
    }

    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    final void m239(String str, Exception exc) {
        try {
            o.m337(exc);
            String strM336 = o.m336(str, exc);
            if (this.f260 != null) {
                this.f260.onTrackingFailedToStart(strM336);
            }
            b.m225(3, "BaseTracker", this, strM336);
            b.m223("[ERROR] ", mo233() + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + strM336);
        } catch (Exception e) {
        }
    }

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    final void m237() throws o {
        if (this.f259) {
            throw new o("Tracker already started");
        }
        if (!this.f265) {
        } else {
            throw new o("Tracker already stopped");
        }
    }

    @CallSuper
    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    void mo238(List<String> list) throws o {
        if (this.f257.get() == null && !this.f267) {
            list.add("Tracker's target view is null");
        }
        if (!list.isEmpty()) {
            throw new o(TextUtils.join(" and ", list));
        }
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    final String m232() {
        return b.m227(this.f257.get());
    }
}
