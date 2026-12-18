package com.moat.analytics.mobile.sup;

import android.app.Application;
import android.content.Context;
import android.support.annotation.Nullable;
import android.support.annotation.UiThread;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes4.dex */
final class i extends MoatAnalytics implements p.e {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private String f549;

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    WeakReference<Context> f551;

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    @Nullable
    d f553;

    /* JADX INFO: renamed from: ॱॱ, reason: contains not printable characters */
    private MoatOptions f555;

    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    boolean f554 = false;

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    boolean f550 = false;

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    boolean f552 = false;

    /* JADX INFO: renamed from: ᐝ, reason: contains not printable characters */
    private boolean f556 = false;

    i() {
    }

    @Override // com.moat.analytics.mobile.sup.MoatAnalytics
    public final void start(Application application) {
        start(new MoatOptions(), application);
    }

    @Override // com.moat.analytics.mobile.sup.MoatAnalytics
    @UiThread
    public final void prepareNativeDisplayTracking(String str) {
        this.f549 = str;
        if (p.m522().f599 != p.a.f612) {
            try {
                m479();
            } catch (Exception e) {
                l.m495(e);
            }
        }
    }

    @UiThread
    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    private void m479() {
        if (this.f553 == null) {
            this.f553 = new d(c.m417(), d.c.f490);
            this.f553.m423(this.f549);
            a.AnonymousClass5.m408(3, "Analytics", this, new StringBuilder("Preparing native display tracking with partner code ").append(this.f549).toString());
            a.AnonymousClass5.m407("[SUCCESS] ", new StringBuilder("Prepared for native display tracking with partner code ").append(this.f549).toString());
        }
    }

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    final boolean m480() {
        return this.f556;
    }

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    final boolean m481() {
        return this.f555 != null && this.f555.disableLocationServices;
    }

    @Override // com.moat.analytics.mobile.sup.p.e
    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    public final void mo482() throws l {
        l.m494();
        m.m503();
        if (this.f549 != null) {
            try {
                m479();
            } catch (Exception e) {
                l.m495(e);
            }
        }
    }

    @Override // com.moat.analytics.mobile.sup.MoatAnalytics
    public final void start(MoatOptions moatOptions, Application application) {
        try {
            if (this.f556) {
                a.AnonymousClass5.m408(3, "Analytics", this, "Moat SDK has already been started.");
                return;
            }
            this.f555 = moatOptions;
            p.m522().m530();
            this.f552 = moatOptions.disableLocationServices;
            if (application == null) {
                throw new l("Moat Analytics SDK didn't start, application was null");
            }
            if (moatOptions.loggingEnabled && s.m546(application.getApplicationContext())) {
                this.f554 = true;
            }
            this.f551 = new WeakReference<>(application.getApplicationContext());
            this.f556 = true;
            this.f550 = moatOptions.autoTrackGMAInterstitials;
            c.m413(application);
            p.m522().m529(this);
            if (!moatOptions.disableAdIdCollection) {
                s.m550(application);
            }
            a.AnonymousClass5.m407("[SUCCESS] ", "Moat Analytics SDK Version 2.4.4 started");
        } catch (Exception e) {
            l.m495(e);
        }
    }
}
