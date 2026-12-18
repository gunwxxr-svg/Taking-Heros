package com.moat.analytics.mobile.cha;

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
abstract class d {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private WeakReference<View> f44;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private final boolean f45;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    final boolean f46;

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    TrackerListener f47;

    /* JADX INFO: renamed from: ˊॱ, reason: contains not printable characters */
    private boolean f48;

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    final String f49;

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    j f50;

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    WeakReference<WebView> f51;

    /* JADX INFO: renamed from: ͺ, reason: contains not printable characters */
    private boolean f52;

    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    o f53 = null;

    /* JADX INFO: renamed from: ᐝ, reason: contains not printable characters */
    private final u f54;

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    abstract String mo63();

    d(@Nullable View view, boolean z, boolean z2) {
        a.m33(3, "BaseTracker", this, "Initializing.");
        this.f49 = z ? "m" + hashCode() : "";
        this.f44 = new WeakReference<>(view);
        this.f45 = z;
        this.f46 = z2;
        this.f48 = false;
        this.f52 = false;
        this.f54 = new u();
    }

    public void setListener(TrackerListener trackerListener) {
        this.f47 = trackerListener;
    }

    public void removeListener() {
        this.f47 = null;
    }

    public void startTracking() {
        try {
            a.m33(3, "BaseTracker", this, "In startTracking method.");
            mo46();
            if (this.f47 != null) {
                this.f47.onTrackingStarted("Tracking started on " + a.m32(this.f44.get()));
            }
            String str = "startTracking succeeded for " + a.m32(this.f44.get());
            a.m33(3, "BaseTracker", this, str);
            a.m30("[SUCCESS] ", mo63() + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + str);
        } catch (Exception e) {
            m67("startTracking", e);
        }
    }

    @CallSuper
    public void stopTracking() {
        boolean z = true;
        try {
            a.m33(3, "BaseTracker", this, "In stopTracking method.");
            this.f52 = true;
            if (this.f50 == null) {
                z = false;
            } else {
                this.f50.m119(this);
            }
        } catch (Exception e) {
            o.m153(e);
        }
        a.m33(3, "BaseTracker", this, "Attempt to stop tracking ad impression was " + (z ? "" : "un") + "successful.");
        a.m30(z ? "[SUCCESS] " : "[ERROR] ", mo63() + " stopTracking " + (z ? "succeeded" : Constants.ParametersKeys.FAILED) + " for " + a.m32(this.f44.get()));
        if (this.f47 != null) {
            this.f47.onTrackingStopped("");
            this.f47 = null;
        }
    }

    @CallSuper
    public void changeTargetView(View view) {
        a.m33(3, "BaseTracker", this, "changing view to " + a.m32(view));
        this.f44 = new WeakReference<>(view);
    }

    @Deprecated
    public void setActivity(Activity activity) {
    }

    @CallSuper
    /* JADX INFO: renamed from: ˏ */
    void mo46() throws o {
        a.m33(3, "BaseTracker", this, "Attempting to start impression.");
        m64();
        if (this.f48) {
            throw new o("Tracker already started");
        }
        if (!this.f52) {
            mo43(new ArrayList());
            if (this.f50 != null) {
                this.f50.m120(this);
                this.f48 = true;
                a.m33(3, "BaseTracker", this, "Impression started.");
                return;
            }
            a.m33(3, "BaseTracker", this, "Bridge is null, won't start tracking");
            throw new o("Bridge is null");
        }
        throw new o("Tracker already stopped");
    }

    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    final void m66(WebView webView) throws o {
        if (webView != null) {
            this.f51 = new WeakReference<>(webView);
            if (this.f50 == null) {
                if (!(this.f45 || this.f46)) {
                    a.m33(3, "BaseTracker", this, "Attempting bridge installation.");
                    if (this.f51.get() != null) {
                        this.f50 = new j(this.f51.get(), j.e.f123);
                        a.m33(3, "BaseTracker", this, "Bridge installed.");
                    } else {
                        this.f50 = null;
                        a.m33(3, "BaseTracker", this, "Bridge not installed, WebView is null.");
                    }
                }
            }
            if (this.f50 != null) {
                this.f50.m118(this);
            }
        }
    }

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    final void m64() throws o {
        if (this.f53 != null) {
            throw new o("Tracker initialization failed: " + this.f53.getMessage());
        }
    }

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    final boolean m62() {
        return this.f48 && !this.f52;
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    final View m60() {
        return this.f44.get();
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    final String m61() {
        this.f54.m207(this.f49, this.f44.get());
        return this.f54.f216;
    }

    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    final void m67(String str, Exception exc) {
        try {
            o.m153(exc);
            String strM152 = o.m152(str, exc);
            if (this.f47 != null) {
                this.f47.onTrackingFailedToStart(strM152);
            }
            a.m33(3, "BaseTracker", this, strM152);
            a.m30("[ERROR] ", mo63() + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + strM152);
        } catch (Exception e) {
        }
    }

    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    final void m65() throws o {
        if (this.f48) {
            throw new o("Tracker already started");
        }
        if (!this.f52) {
        } else {
            throw new o("Tracker already stopped");
        }
    }

    @CallSuper
    /* JADX INFO: renamed from: ˋ */
    void mo43(List<String> list) throws o {
        if (this.f44.get() == null && !this.f46) {
            list.add("Tracker's target view is null");
        }
        if (!list.isEmpty()) {
            throw new o(TextUtils.join(" and ", list));
        }
    }

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    final String m59() {
        return a.m32(this.f44.get());
    }
}
