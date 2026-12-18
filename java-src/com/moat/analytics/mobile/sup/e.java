package com.moat.analytics.mobile.sup;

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
abstract class e {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private final boolean f493;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private WeakReference<View> f494;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private boolean f495;

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    final String f496;

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    l f497 = null;

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    TrackerListener f498;

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    g f499;

    /* JADX INFO: renamed from: ͺ, reason: contains not printable characters */
    private boolean f500;

    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    WeakReference<WebView> f501;

    /* JADX INFO: renamed from: ॱॱ, reason: contains not printable characters */
    private final y f502;

    /* JADX INFO: renamed from: ᐝ, reason: contains not printable characters */
    final boolean f503;

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    abstract String mo430();

    e(@Nullable View view, boolean z, boolean z2) {
        a.AnonymousClass5.m408(3, "BaseTracker", this, "Initializing.");
        this.f496 = z ? new StringBuilder("m").append(hashCode()).toString() : "";
        this.f494 = new WeakReference<>(view);
        this.f493 = z;
        this.f503 = z2;
        this.f495 = false;
        this.f500 = false;
        this.f502 = new y();
    }

    public void setListener(TrackerListener trackerListener) {
        this.f498 = trackerListener;
    }

    public void removeListener() {
        this.f498 = null;
    }

    public void startTracking() {
        try {
            a.AnonymousClass5.m408(3, "BaseTracker", this, "In startTracking method.");
            mo402();
            if (this.f498 != null) {
                this.f498.onTrackingStarted(new StringBuilder("Tracking started on ").append(a.AnonymousClass5.m406(this.f494.get())).toString());
            }
            String string = new StringBuilder("startTracking succeeded for ").append(a.AnonymousClass5.m406(this.f494.get())).toString();
            a.AnonymousClass5.m408(3, "BaseTracker", this, string);
            a.AnonymousClass5.m407("[SUCCESS] ", new StringBuilder().append(mo430()).append(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR).append(string).toString());
        } catch (Exception e) {
            m431("startTracking", e);
        }
    }

    @CallSuper
    public void stopTracking() {
        boolean z = true;
        try {
            a.AnonymousClass5.m408(3, "BaseTracker", this, "In stopTracking method.");
            this.f500 = true;
            if (this.f499 == null) {
                z = false;
            } else {
                this.f499.m465(this);
            }
        } catch (Exception e) {
            l.m495(e);
        }
        a.AnonymousClass5.m408(3, "BaseTracker", this, new StringBuilder("Attempt to stop tracking ad impression was ").append(z ? "" : "un").append("successful.").toString());
        a.AnonymousClass5.m407(z ? "[SUCCESS] " : "[ERROR] ", new StringBuilder().append(mo430()).append(" stopTracking ").append(z ? "succeeded" : Constants.ParametersKeys.FAILED).append(" for ").append(a.AnonymousClass5.m406(this.f494.get())).toString());
        if (this.f498 != null) {
            this.f498.onTrackingStopped("");
            this.f498 = null;
        }
    }

    @CallSuper
    public void changeTargetView(View view) {
        a.AnonymousClass5.m408(3, "BaseTracker", this, new StringBuilder("changing view to ").append(a.AnonymousClass5.m406(view)).toString());
        this.f494 = new WeakReference<>(view);
    }

    @Deprecated
    public void setActivity(Activity activity) {
    }

    @CallSuper
    /* JADX INFO: renamed from: ॱ */
    void mo402() throws l {
        a.AnonymousClass5.m408(3, "BaseTracker", this, "Attempting to start impression.");
        m427();
        if (this.f495) {
            throw new l("Tracker already started");
        }
        if (!this.f500) {
            mo398(new ArrayList());
            if (this.f499 != null) {
                this.f499.m461(this);
                this.f495 = true;
                a.AnonymousClass5.m408(3, "BaseTracker", this, "Impression started.");
                return;
            }
            a.AnonymousClass5.m408(3, "BaseTracker", this, "Bridge is null, won't start tracking");
            throw new l("Bridge is null");
        }
        throw new l("Tracker already stopped");
    }

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    final void m428(WebView webView) throws l {
        if (webView != null) {
            this.f501 = new WeakReference<>(webView);
            if (this.f499 == null) {
                if (!(this.f493 || this.f503)) {
                    a.AnonymousClass5.m408(3, "BaseTracker", this, "Attempting bridge installation.");
                    if (this.f501.get() != null) {
                        this.f499 = new g(this.f501.get(), g.d.f537);
                        a.AnonymousClass5.m408(3, "BaseTracker", this, "Bridge installed.");
                    } else {
                        this.f499 = null;
                        a.AnonymousClass5.m408(3, "BaseTracker", this, "Bridge not installed, WebView is null.");
                    }
                }
            }
            if (this.f499 != null) {
                this.f499.m467(this);
            }
        }
    }

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    final void m427() throws l {
        if (this.f497 != null) {
            throw new l(new StringBuilder("Tracker initialization failed: ").append(this.f497.getMessage()).toString());
        }
    }

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    final boolean m429() {
        return this.f495 && !this.f500;
    }

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    final View m424() {
        return this.f494.get();
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    final String m425() {
        this.f502.m571(this.f496, this.f494.get());
        return this.f502.f661;
    }

    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    final void m431(String str, Exception exc) {
        try {
            l.m495(exc);
            String strM493 = l.m493(str, exc);
            if (this.f498 != null) {
                this.f498.onTrackingFailedToStart(strM493);
            }
            a.AnonymousClass5.m408(3, "BaseTracker", this, strM493);
            a.AnonymousClass5.m407("[ERROR] ", new StringBuilder().append(mo430()).append(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR).append(strM493).toString());
        } catch (Exception e) {
        }
    }

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    final void m426() throws l {
        if (this.f495) {
            throw new l("Tracker already started");
        }
        if (!this.f500) {
        } else {
            throw new l("Tracker already stopped");
        }
    }

    @CallSuper
    /* JADX INFO: renamed from: ˊ */
    void mo398(List<String> list) throws l {
        if (this.f494.get() == null && !this.f503) {
            list.add("Tracker's target view is null");
        }
        if (!list.isEmpty()) {
            throw new l(TextUtils.join(" and ", list));
        }
    }

    /* JADX INFO: renamed from: ॱॱ, reason: contains not printable characters */
    final String m432() {
        return a.AnonymousClass5.m406(this.f494.get());
    }
}
