package com.moat.analytics.mobile.iro;

import android.app.Application;
import android.content.Context;
import android.support.annotation.Nullable;
import android.support.annotation.UiThread;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes.dex */
final class j extends MoatAnalytics implements t.a {

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private String f339;

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    @Nullable
    b f340;

    /* JADX INFO: renamed from: ˊॱ, reason: contains not printable characters */
    private MoatOptions f341;

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    WeakReference<Context> f342;

    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    boolean f345 = false;

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    boolean f343 = false;

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    boolean f344 = false;

    /* JADX INFO: renamed from: ᐝ, reason: contains not printable characters */
    private boolean f346 = false;

    j() {
    }

    @Override // com.moat.analytics.mobile.iro.MoatAnalytics
    public final void start(Application application) {
        start(new MoatOptions(), application);
    }

    @Override // com.moat.analytics.mobile.iro.MoatAnalytics
    @UiThread
    public final void prepareNativeDisplayTracking(String str) {
        this.f339 = str;
        if (t.m366().f404 != t.c.f420) {
            try {
                m305();
            } catch (Exception e) {
                o.m337(e);
            }
        }
    }

    @UiThread
    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    private void m305() {
        if (this.f340 == null) {
            this.f340 = new b(a.m216(), b.a.f254);
            this.f340.m228(this.f339);
            b.m225(3, "Analytics", this, "Preparing native display tracking with partner code " + this.f339);
            b.m223("[SUCCESS] ", "Prepared for native display tracking with partner code " + this.f339);
        }
    }

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    final boolean m306() {
        return this.f346;
    }

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    final boolean m307() {
        return this.f341 != null && this.f341.disableLocationServices;
    }

    @Override // com.moat.analytics.mobile.iro.t.a
    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    public final void mo308() throws o {
        o.m334();
        k.m318();
        if (this.f339 != null) {
            try {
                m305();
            } catch (Exception e) {
                o.m337(e);
            }
        }
    }

    @Override // com.moat.analytics.mobile.iro.MoatAnalytics
    public final void start(MoatOptions moatOptions, Application application) {
        try {
            if (this.f346) {
                b.m225(3, "Analytics", this, "Moat SDK has already been started.");
                return;
            }
            this.f341 = moatOptions;
            t.m366().m375();
            this.f344 = moatOptions.disableLocationServices;
            if (application == null) {
                throw new o("Moat Analytics SDK didn't start, application was null");
            }
            if (moatOptions.loggingEnabled && p.m346(application.getApplicationContext())) {
                this.f345 = true;
            }
            this.f342 = new WeakReference<>(application.getApplicationContext());
            this.f346 = true;
            this.f343 = moatOptions.autoTrackGMAInterstitials;
            a.m214(application);
            t.m366().m376(this);
            if (!moatOptions.disableAdIdCollection) {
                p.m341(application);
            }
            b.m223("[SUCCESS] ", "Moat Analytics SDK Version 2.4.0 started");
        } catch (Exception e) {
            o.m337(e);
        }
    }
}
