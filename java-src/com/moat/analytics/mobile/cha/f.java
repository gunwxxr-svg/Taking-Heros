package com.moat.analytics.mobile.cha;

import android.app.Application;
import android.content.Context;
import android.support.annotation.Nullable;
import android.support.annotation.UiThread;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes2.dex */
final class f extends MoatAnalytics implements t.b {

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private String f58;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private MoatOptions f59;

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    WeakReference<Context> f60;

    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    @Nullable
    a f64;

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    boolean f62 = false;

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    boolean f63 = false;

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    boolean f61 = false;

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private boolean f57 = false;

    f() {
    }

    @Override // com.moat.analytics.mobile.cha.MoatAnalytics
    public final void start(Application application) {
        start(new MoatOptions(), application);
    }

    @Override // com.moat.analytics.mobile.cha.MoatAnalytics
    @UiThread
    public final void prepareNativeDisplayTracking(String str) {
        this.f58 = str;
        if (t.m187().f185 != t.a.f197) {
            try {
                m69();
            } catch (Exception e) {
                o.m153(e);
            }
        }
    }

    @UiThread
    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    private void m69() {
        if (this.f64 == null) {
            this.f64 = new a(c.m54(), a.d.f24);
            this.f64.m37(this.f58);
            a.m33(3, "Analytics", this, "Preparing native display tracking with partner code " + this.f58);
            a.m30("[SUCCESS] ", "Prepared for native display tracking with partner code " + this.f58);
        }
    }

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    final boolean m70() {
        return this.f57;
    }

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    final boolean m71() {
        return this.f59 != null && this.f59.disableLocationServices;
    }

    @Override // com.moat.analytics.mobile.cha.t.b
    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    public final void mo72() throws o {
        o.m154();
        n.m135();
        if (this.f58 != null) {
            try {
                m69();
            } catch (Exception e) {
                o.m153(e);
            }
        }
    }

    @Override // com.moat.analytics.mobile.cha.MoatAnalytics
    public final void start(MoatOptions moatOptions, Application application) {
        try {
            if (this.f57) {
                a.m33(3, "Analytics", this, "Moat SDK has already been started.");
                return;
            }
            this.f59 = moatOptions;
            t.m187().m193();
            this.f61 = moatOptions.disableLocationServices;
            if (application == null) {
                throw new o("Moat Analytics SDK didn't start, application was null");
            }
            if (moatOptions.loggingEnabled && r.m169(application.getApplicationContext())) {
                this.f62 = true;
            }
            this.f60 = new WeakReference<>(application.getApplicationContext());
            this.f57 = true;
            this.f63 = moatOptions.autoTrackGMAInterstitials;
            c.m56(application);
            t.m187().m192(this);
            if (!moatOptions.disableAdIdCollection) {
                r.m172(application);
            }
            a.m30("[SUCCESS] ", "Moat Analytics SDK Version 2.4.1 started");
        } catch (Exception e) {
            o.m153(e);
        }
    }
}
