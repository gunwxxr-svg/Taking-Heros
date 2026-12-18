package com.google.obf;

import android.annotation.TargetApi;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.graphics.Rect;
import android.media.AudioManager;
import android.os.Build;
import android.os.Bundle;
import android.support.v4.view.ViewCompat;
import android.view.View;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: compiled from: IMASDK */
/* JADX INFO: loaded from: classes3.dex */
public class gi implements hk.a {
    private final hk a;
    private String b;
    private View c;
    private b d;
    private a e;
    private Activity f;
    private boolean g;

    /* JADX INFO: compiled from: IMASDK */
    /* JADX INFO: loaded from: classes5.dex */
    @TargetApi(14)
    protected class a implements Application.ActivityLifecycleCallbacks {
        protected a() {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStopped(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStarted(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityResumed(Activity activity) {
            if (gi.this.f == activity) {
                gi.this.a.b(new hj(hj.b.activityMonitor, hj.c.appStateChanged, gi.this.b, gi.this.a("", "", "", "active")));
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPaused(Activity activity) {
            if (gi.this.f != null && gi.this.f != activity) {
                return;
            }
            gi.this.f = activity;
            gi.this.a.b(new hj(hj.b.activityMonitor, hj.c.appStateChanged, gi.this.b, gi.this.a("", "", "", "inactive")));
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityDestroyed(Activity activity) {
            if (gi.this.f != activity) {
                return;
            }
            gi.this.f = null;
            Application applicationI = gi.this.i();
            if (applicationI == null) {
                return;
            }
            applicationI.unregisterActivityLifecycleCallbacks(gi.this.e);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(Activity activity, Bundle bundle) {
        }
    }

    /* JADX INFO: compiled from: IMASDK */
    /* JADX INFO: loaded from: classes5.dex */
    public interface b {
        long a();
    }

    /* JADX INFO: compiled from: IMASDK */
    /* JADX INFO: loaded from: classes5.dex */
    private static class c implements b {
        private c() {
        }

        @Override // com.google.obf.gi.b
        public long a() {
            return System.currentTimeMillis();
        }
    }

    public gi(String str, hk hkVar, View view) {
        this(str, hkVar, view, new c());
    }

    public static com.google.ads.interactivemedia.v3.impl.data.a.AbstractC0071a safedk_a$a_createFromLocationOnScreen_3e7ebe9b5fb85a0aafffd6009b50c922(View p0) {
        Logger.d("InteractiveMediaAds|SafeDK: Call> Lcom/google/ads/interactivemedia/v3/impl/data/a$a;->createFromLocationOnScreen(Landroid/view/View;)Lcom/google/ads/interactivemedia/v3/impl/data/a$a;");
        if (!DexBridge.isSDKEnabled("com.google.ads.interactivemedia.v3")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.ads.interactivemedia.v3", "Lcom/google/ads/interactivemedia/v3/impl/data/a$a;->createFromLocationOnScreen(Landroid/view/View;)Lcom/google/ads/interactivemedia/v3/impl/data/a$a;");
        com.google.ads.interactivemedia.v3.impl.data.a.AbstractC0071a abstractC0071aCreateFromLocationOnScreen = com.google.ads.interactivemedia.v3.impl.data.a.AbstractC0071a.createFromLocationOnScreen(p0);
        startTimeStats.stopMeasure("Lcom/google/ads/interactivemedia/v3/impl/data/a$a;->createFromLocationOnScreen(Landroid/view/View;)Lcom/google/ads/interactivemedia/v3/impl/data/a$a;");
        return abstractC0071aCreateFromLocationOnScreen;
    }

    public static com.google.ads.interactivemedia.v3.impl.data.a.AbstractC0071a safedk_a$a_create_6f6c192e350984ca224d581572816da6(int p0, int p1, int p2, int p3) {
        Logger.d("InteractiveMediaAds|SafeDK: Call> Lcom/google/ads/interactivemedia/v3/impl/data/a$a;->create(IIII)Lcom/google/ads/interactivemedia/v3/impl/data/a$a;");
        if (!DexBridge.isSDKEnabled("com.google.ads.interactivemedia.v3")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.ads.interactivemedia.v3", "Lcom/google/ads/interactivemedia/v3/impl/data/a$a;->create(IIII)Lcom/google/ads/interactivemedia/v3/impl/data/a$a;");
        com.google.ads.interactivemedia.v3.impl.data.a.AbstractC0071a abstractC0071aCreate = com.google.ads.interactivemedia.v3.impl.data.a.AbstractC0071a.create(p0, p1, p2, p3);
        startTimeStats.stopMeasure("Lcom/google/ads/interactivemedia/v3/impl/data/a$a;->create(IIII)Lcom/google/ads/interactivemedia/v3/impl/data/a$a;");
        return abstractC0071aCreate;
    }

    public static com.google.ads.interactivemedia.v3.impl.data.a.b safedk_a$b_appState_b921bff83c794fdb890e422b514d929b(com.google.ads.interactivemedia.v3.impl.data.a.b p0, String p1) {
        Logger.d("InteractiveMediaAds|SafeDK: Call> Lcom/google/ads/interactivemedia/v3/impl/data/a$b;->appState(Ljava/lang/String;)Lcom/google/ads/interactivemedia/v3/impl/data/a$b;");
        if (!DexBridge.isSDKEnabled("com.google.ads.interactivemedia.v3")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.ads.interactivemedia.v3", "Lcom/google/ads/interactivemedia/v3/impl/data/a$b;->appState(Ljava/lang/String;)Lcom/google/ads/interactivemedia/v3/impl/data/a$b;");
        com.google.ads.interactivemedia.v3.impl.data.a.b bVarAppState = p0.appState(p1);
        startTimeStats.stopMeasure("Lcom/google/ads/interactivemedia/v3/impl/data/a$b;->appState(Ljava/lang/String;)Lcom/google/ads/interactivemedia/v3/impl/data/a$b;");
        return bVarAppState;
    }

    public static com.google.ads.interactivemedia.v3.impl.data.a safedk_a$b_build_63d4fefa3647e60e16c0b9e7074a4cdf(com.google.ads.interactivemedia.v3.impl.data.a.b p0) {
        Logger.d("InteractiveMediaAds|SafeDK: Call> Lcom/google/ads/interactivemedia/v3/impl/data/a$b;->build()Lcom/google/ads/interactivemedia/v3/impl/data/a;");
        if (!DexBridge.isSDKEnabled("com.google.ads.interactivemedia.v3")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.ads.interactivemedia.v3", "Lcom/google/ads/interactivemedia/v3/impl/data/a$b;->build()Lcom/google/ads/interactivemedia/v3/impl/data/a;");
        com.google.ads.interactivemedia.v3.impl.data.a aVarBuild = p0.build();
        startTimeStats.stopMeasure("Lcom/google/ads/interactivemedia/v3/impl/data/a$b;->build()Lcom/google/ads/interactivemedia/v3/impl/data/a;");
        return aVarBuild;
    }

    public static com.google.ads.interactivemedia.v3.impl.data.a.b safedk_a$b_eventId_9479c1a92311e21403dac3ac3343767b(com.google.ads.interactivemedia.v3.impl.data.a.b p0, String p1) {
        Logger.d("InteractiveMediaAds|SafeDK: Call> Lcom/google/ads/interactivemedia/v3/impl/data/a$b;->eventId(Ljava/lang/String;)Lcom/google/ads/interactivemedia/v3/impl/data/a$b;");
        if (!DexBridge.isSDKEnabled("com.google.ads.interactivemedia.v3")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.ads.interactivemedia.v3", "Lcom/google/ads/interactivemedia/v3/impl/data/a$b;->eventId(Ljava/lang/String;)Lcom/google/ads/interactivemedia/v3/impl/data/a$b;");
        com.google.ads.interactivemedia.v3.impl.data.a.b bVarEventId = p0.eventId(p1);
        startTimeStats.stopMeasure("Lcom/google/ads/interactivemedia/v3/impl/data/a$b;->eventId(Ljava/lang/String;)Lcom/google/ads/interactivemedia/v3/impl/data/a$b;");
        return bVarEventId;
    }

    public static com.google.ads.interactivemedia.v3.impl.data.a.b safedk_a$b_nativeTime_7657bbe2d390440117e029acea688196(com.google.ads.interactivemedia.v3.impl.data.a.b p0, long p1) {
        Logger.d("InteractiveMediaAds|SafeDK: Call> Lcom/google/ads/interactivemedia/v3/impl/data/a$b;->nativeTime(J)Lcom/google/ads/interactivemedia/v3/impl/data/a$b;");
        if (!DexBridge.isSDKEnabled("com.google.ads.interactivemedia.v3")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.ads.interactivemedia.v3", "Lcom/google/ads/interactivemedia/v3/impl/data/a$b;->nativeTime(J)Lcom/google/ads/interactivemedia/v3/impl/data/a$b;");
        com.google.ads.interactivemedia.v3.impl.data.a.b bVarNativeTime = p0.nativeTime(p1);
        startTimeStats.stopMeasure("Lcom/google/ads/interactivemedia/v3/impl/data/a$b;->nativeTime(J)Lcom/google/ads/interactivemedia/v3/impl/data/a$b;");
        return bVarNativeTime;
    }

    public static com.google.ads.interactivemedia.v3.impl.data.a.b safedk_a$b_nativeViewAttached_e45f548d8767a11658fccaf83dd2815b(com.google.ads.interactivemedia.v3.impl.data.a.b p0, boolean p1) {
        Logger.d("InteractiveMediaAds|SafeDK: Call> Lcom/google/ads/interactivemedia/v3/impl/data/a$b;->nativeViewAttached(Z)Lcom/google/ads/interactivemedia/v3/impl/data/a$b;");
        if (!DexBridge.isSDKEnabled("com.google.ads.interactivemedia.v3")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.ads.interactivemedia.v3", "Lcom/google/ads/interactivemedia/v3/impl/data/a$b;->nativeViewAttached(Z)Lcom/google/ads/interactivemedia/v3/impl/data/a$b;");
        com.google.ads.interactivemedia.v3.impl.data.a.b bVarNativeViewAttached = p0.nativeViewAttached(p1);
        startTimeStats.stopMeasure("Lcom/google/ads/interactivemedia/v3/impl/data/a$b;->nativeViewAttached(Z)Lcom/google/ads/interactivemedia/v3/impl/data/a$b;");
        return bVarNativeViewAttached;
    }

    public static com.google.ads.interactivemedia.v3.impl.data.a.b safedk_a$b_nativeViewBounds_928ec0f4517101c59f4ff0f28f0a1e66(com.google.ads.interactivemedia.v3.impl.data.a.b p0, com.google.ads.interactivemedia.v3.impl.data.a.AbstractC0071a p1) {
        Logger.d("InteractiveMediaAds|SafeDK: Call> Lcom/google/ads/interactivemedia/v3/impl/data/a$b;->nativeViewBounds(Lcom/google/ads/interactivemedia/v3/impl/data/a$a;)Lcom/google/ads/interactivemedia/v3/impl/data/a$b;");
        if (!DexBridge.isSDKEnabled("com.google.ads.interactivemedia.v3")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.ads.interactivemedia.v3", "Lcom/google/ads/interactivemedia/v3/impl/data/a$b;->nativeViewBounds(Lcom/google/ads/interactivemedia/v3/impl/data/a$a;)Lcom/google/ads/interactivemedia/v3/impl/data/a$b;");
        com.google.ads.interactivemedia.v3.impl.data.a.b bVarNativeViewBounds = p0.nativeViewBounds(p1);
        startTimeStats.stopMeasure("Lcom/google/ads/interactivemedia/v3/impl/data/a$b;->nativeViewBounds(Lcom/google/ads/interactivemedia/v3/impl/data/a$a;)Lcom/google/ads/interactivemedia/v3/impl/data/a$b;");
        return bVarNativeViewBounds;
    }

    public static com.google.ads.interactivemedia.v3.impl.data.a.b safedk_a$b_nativeViewHidden_13acd945280333d7a877ad7061b8f2d2(com.google.ads.interactivemedia.v3.impl.data.a.b p0, boolean p1) {
        Logger.d("InteractiveMediaAds|SafeDK: Call> Lcom/google/ads/interactivemedia/v3/impl/data/a$b;->nativeViewHidden(Z)Lcom/google/ads/interactivemedia/v3/impl/data/a$b;");
        if (!DexBridge.isSDKEnabled("com.google.ads.interactivemedia.v3")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.ads.interactivemedia.v3", "Lcom/google/ads/interactivemedia/v3/impl/data/a$b;->nativeViewHidden(Z)Lcom/google/ads/interactivemedia/v3/impl/data/a$b;");
        com.google.ads.interactivemedia.v3.impl.data.a.b bVarNativeViewHidden = p0.nativeViewHidden(p1);
        startTimeStats.stopMeasure("Lcom/google/ads/interactivemedia/v3/impl/data/a$b;->nativeViewHidden(Z)Lcom/google/ads/interactivemedia/v3/impl/data/a$b;");
        return bVarNativeViewHidden;
    }

    public static com.google.ads.interactivemedia.v3.impl.data.a.b safedk_a$b_nativeViewVisibleBounds_a5d6fae04ab2818171f78af05a1b33ac(com.google.ads.interactivemedia.v3.impl.data.a.b p0, com.google.ads.interactivemedia.v3.impl.data.a.AbstractC0071a p1) {
        Logger.d("InteractiveMediaAds|SafeDK: Call> Lcom/google/ads/interactivemedia/v3/impl/data/a$b;->nativeViewVisibleBounds(Lcom/google/ads/interactivemedia/v3/impl/data/a$a;)Lcom/google/ads/interactivemedia/v3/impl/data/a$b;");
        if (!DexBridge.isSDKEnabled("com.google.ads.interactivemedia.v3")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.ads.interactivemedia.v3", "Lcom/google/ads/interactivemedia/v3/impl/data/a$b;->nativeViewVisibleBounds(Lcom/google/ads/interactivemedia/v3/impl/data/a$a;)Lcom/google/ads/interactivemedia/v3/impl/data/a$b;");
        com.google.ads.interactivemedia.v3.impl.data.a.b bVarNativeViewVisibleBounds = p0.nativeViewVisibleBounds(p1);
        startTimeStats.stopMeasure("Lcom/google/ads/interactivemedia/v3/impl/data/a$b;->nativeViewVisibleBounds(Lcom/google/ads/interactivemedia/v3/impl/data/a$a;)Lcom/google/ads/interactivemedia/v3/impl/data/a$b;");
        return bVarNativeViewVisibleBounds;
    }

    public static com.google.ads.interactivemedia.v3.impl.data.a.b safedk_a$b_nativeVolume_0888ed349f8e0f9ec5829231c4c9a244(com.google.ads.interactivemedia.v3.impl.data.a.b p0, double p1) {
        Logger.d("InteractiveMediaAds|SafeDK: Call> Lcom/google/ads/interactivemedia/v3/impl/data/a$b;->nativeVolume(D)Lcom/google/ads/interactivemedia/v3/impl/data/a$b;");
        if (!DexBridge.isSDKEnabled("com.google.ads.interactivemedia.v3")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.ads.interactivemedia.v3", "Lcom/google/ads/interactivemedia/v3/impl/data/a$b;->nativeVolume(D)Lcom/google/ads/interactivemedia/v3/impl/data/a$b;");
        com.google.ads.interactivemedia.v3.impl.data.a.b bVarNativeVolume = p0.nativeVolume(p1);
        startTimeStats.stopMeasure("Lcom/google/ads/interactivemedia/v3/impl/data/a$b;->nativeVolume(D)Lcom/google/ads/interactivemedia/v3/impl/data/a$b;");
        return bVarNativeVolume;
    }

    public static com.google.ads.interactivemedia.v3.impl.data.a.b safedk_a$b_queryId_0ed690f10d3202eae0d33abf6f656f87(com.google.ads.interactivemedia.v3.impl.data.a.b p0, String p1) {
        Logger.d("InteractiveMediaAds|SafeDK: Call> Lcom/google/ads/interactivemedia/v3/impl/data/a$b;->queryId(Ljava/lang/String;)Lcom/google/ads/interactivemedia/v3/impl/data/a$b;");
        if (!DexBridge.isSDKEnabled("com.google.ads.interactivemedia.v3")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.ads.interactivemedia.v3", "Lcom/google/ads/interactivemedia/v3/impl/data/a$b;->queryId(Ljava/lang/String;)Lcom/google/ads/interactivemedia/v3/impl/data/a$b;");
        com.google.ads.interactivemedia.v3.impl.data.a.b bVarQueryId = p0.queryId(p1);
        startTimeStats.stopMeasure("Lcom/google/ads/interactivemedia/v3/impl/data/a$b;->queryId(Ljava/lang/String;)Lcom/google/ads/interactivemedia/v3/impl/data/a$b;");
        return bVarQueryId;
    }

    public static com.google.ads.interactivemedia.v3.impl.data.a.b safedk_a$b_vastEvent_275fe1e7266666c51ca31d6269a4a182(com.google.ads.interactivemedia.v3.impl.data.a.b p0, String p1) {
        Logger.d("InteractiveMediaAds|SafeDK: Call> Lcom/google/ads/interactivemedia/v3/impl/data/a$b;->vastEvent(Ljava/lang/String;)Lcom/google/ads/interactivemedia/v3/impl/data/a$b;");
        if (!DexBridge.isSDKEnabled("com.google.ads.interactivemedia.v3")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.ads.interactivemedia.v3", "Lcom/google/ads/interactivemedia/v3/impl/data/a$b;->vastEvent(Ljava/lang/String;)Lcom/google/ads/interactivemedia/v3/impl/data/a$b;");
        com.google.ads.interactivemedia.v3.impl.data.a.b bVarVastEvent = p0.vastEvent(p1);
        startTimeStats.stopMeasure("Lcom/google/ads/interactivemedia/v3/impl/data/a$b;->vastEvent(Ljava/lang/String;)Lcom/google/ads/interactivemedia/v3/impl/data/a$b;");
        return bVarVastEvent;
    }

    public static com.google.ads.interactivemedia.v3.impl.data.a.b safedk_a_builder_b5085ba97453bb80ae50a23e9cee0be1() {
        Logger.d("InteractiveMediaAds|SafeDK: Call> Lcom/google/ads/interactivemedia/v3/impl/data/a;->builder()Lcom/google/ads/interactivemedia/v3/impl/data/a$b;");
        if (!DexBridge.isSDKEnabled("com.google.ads.interactivemedia.v3")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.ads.interactivemedia.v3", "Lcom/google/ads/interactivemedia/v3/impl/data/a;->builder()Lcom/google/ads/interactivemedia/v3/impl/data/a$b;");
        com.google.ads.interactivemedia.v3.impl.data.a.b bVarBuilder = com.google.ads.interactivemedia.v3.impl.data.a.builder();
        startTimeStats.stopMeasure("Lcom/google/ads/interactivemedia/v3/impl/data/a;->builder()Lcom/google/ads/interactivemedia/v3/impl/data/a$b;");
        return bVarBuilder;
    }

    protected gi(String str, hk hkVar, View view, b bVar) {
        this.b = str;
        this.a = hkVar;
        this.c = view;
        this.d = bVar;
        this.f = null;
        this.e = null;
        this.g = false;
    }

    protected void a(boolean z) {
        this.g = z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Application i() {
        Context applicationContext = this.c.getContext().getApplicationContext();
        if (applicationContext instanceof Application) {
            return (Application) applicationContext;
        }
        return null;
    }

    public void a() {
        this.a.a(this, this.b);
    }

    public void b() {
        this.a.b(this.b);
    }

    @TargetApi(14)
    public void c() {
        Application applicationI;
        if (Build.VERSION.SDK_INT >= 14 && this.g && (applicationI = i()) != null) {
            this.e = new a();
            a aVar = this.e;
            if (aVar != null) {
                applicationI.registerActivityLifecycleCallbacks(aVar);
            }
        }
    }

    @TargetApi(14)
    public void d() {
        Application applicationI;
        if (Build.VERSION.SDK_INT >= 14 && (applicationI = i()) != null && this.e != null) {
            applicationI.unregisterActivityLifecycleCallbacks(this.e);
        }
    }

    public double e() {
        AudioManager audioManager = (AudioManager) this.c.getContext().getSystemService("audio");
        if (audioManager == null) {
            return 0.0d;
        }
        return ((double) audioManager.getStreamVolume(3)) / ((double) audioManager.getStreamMaxVolume(3));
    }

    public boolean f() {
        return (this.c.getGlobalVisibleRect(new Rect()) && this.c.isShown()) ? false : true;
    }

    public com.google.ads.interactivemedia.v3.impl.data.a.AbstractC0071a g() {
        return safedk_a$a_createFromLocationOnScreen_3e7ebe9b5fb85a0aafffd6009b50c922(this.c);
    }

    public com.google.ads.interactivemedia.v3.impl.data.a.AbstractC0071a h() {
        Rect rect = new Rect();
        boolean globalVisibleRect = this.c.getGlobalVisibleRect(rect);
        boolean z = this.c.getWindowToken() != null;
        if (!globalVisibleRect || !z || !this.c.isShown()) {
            rect.set(0, 0, 0, 0);
        }
        return safedk_a$a_create_6f6c192e350984ca224d581572816da6(rect.left, rect.top, rect.height(), rect.width());
    }

    public com.google.ads.interactivemedia.v3.impl.data.a a(String str, String str2, String str3, String str4) {
        com.google.ads.interactivemedia.v3.impl.data.a.AbstractC0071a abstractC0071aG = g();
        com.google.ads.interactivemedia.v3.impl.data.a.AbstractC0071a abstractC0071aH = h();
        boolean zIsAttachedToWindow = ViewCompat.isAttachedToWindow(this.c);
        return safedk_a$b_build_63d4fefa3647e60e16c0b9e7074a4cdf(safedk_a$b_nativeViewVisibleBounds_a5d6fae04ab2818171f78af05a1b33ac(safedk_a$b_nativeViewBounds_928ec0f4517101c59f4ff0f28f0a1e66(safedk_a$b_nativeViewHidden_13acd945280333d7a877ad7061b8f2d2(safedk_a$b_nativeViewAttached_e45f548d8767a11658fccaf83dd2815b(safedk_a$b_nativeVolume_0888ed349f8e0f9ec5829231c4c9a244(safedk_a$b_nativeTime_7657bbe2d390440117e029acea688196(safedk_a$b_appState_b921bff83c794fdb890e422b514d929b(safedk_a$b_vastEvent_275fe1e7266666c51ca31d6269a4a182(safedk_a$b_eventId_9479c1a92311e21403dac3ac3343767b(safedk_a$b_queryId_0ed690f10d3202eae0d33abf6f656f87(safedk_a_builder_b5085ba97453bb80ae50a23e9cee0be1(), str), str2), str3), str4), this.d.a()), e()), zIsAttachedToWindow), f()), abstractC0071aG), abstractC0071aH));
    }

    @Override // com.google.obf.hk.a
    public void a(String str, String str2) {
        this.a.b(new hj(hj.b.activityMonitor, hj.c.viewability, this.b, a(str, str2, "", "")));
    }

    @Override // com.google.obf.hk.a
    public void a(String str, String str2, String str3) {
        this.a.b(new hj(hj.b.activityMonitor, hj.c.viewability, this.b, a(str, str2, str3, "")));
    }
}
