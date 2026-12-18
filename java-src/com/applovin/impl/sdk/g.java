package com.applovin.impl.sdk;

import android.os.Handler;
import android.os.Looper;
import com.applovin.sdk.AppLovinAd;
import com.applovin.sdk.AppLovinAdClickListener;
import com.applovin.sdk.AppLovinAdDisplayListener;
import com.applovin.sdk.AppLovinAdRewardListener;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.lang.ref.WeakReference;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class g {
    private static final Handler a = null;
    private WeakReference<AppLovinAdDisplayListener> b = new WeakReference<>(null);
    private WeakReference<AppLovinAdClickListener> c = new WeakReference<>(null);
    private WeakReference<AppLovinAdRewardListener> d = new WeakReference<>(null);
    private AppLovinAdDisplayListener e;
    private AppLovinAdClickListener f;

    static {
        Logger.d("AppLovin|SafeDK: Execution> Lcom/applovin/impl/sdk/g;-><clinit>()V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.g)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.g, "Lcom/applovin/impl/sdk/g;-><clinit>()V");
            safedk_g_clinit_f501822b2a8a4e0a2df4a5693b66913d();
            startTimeStats.stopMeasure("Lcom/applovin/impl/sdk/g;-><clinit>()V");
        }
    }

    static void safedk_g_clinit_f501822b2a8a4e0a2df4a5693b66913d() {
        a = new Handler(Looper.getMainLooper());
    }

    void a(AppLovinAd appLovinAd) {
        AppLovinAdDisplayListener appLovinAdDisplayListener = this.b.get();
        if (appLovinAdDisplayListener != null) {
            a.post(new h(this, appLovinAdDisplayListener, appLovinAd));
        }
        if (this.e != null) {
            this.e.adDisplayed(appLovinAd);
        }
    }

    public void a(AppLovinAdClickListener appLovinAdClickListener) {
        this.c = new WeakReference<>(appLovinAdClickListener);
    }

    public void a(AppLovinAdDisplayListener appLovinAdDisplayListener) {
        this.b = new WeakReference<>(appLovinAdDisplayListener);
    }

    public void a(AppLovinAdRewardListener appLovinAdRewardListener) {
        this.d = new WeakReference<>(appLovinAdRewardListener);
    }

    void a(Map<String, String> map, co coVar) {
        AppLovinAdRewardListener appLovinAdRewardListener = this.d.get();
        if (appLovinAdRewardListener != null) {
            appLovinAdRewardListener.userRewardVerified(coVar, map);
        }
    }

    void b(AppLovinAd appLovinAd) {
        AppLovinAdDisplayListener appLovinAdDisplayListener = this.b.get();
        if (appLovinAdDisplayListener != null) {
            a.post(new i(this, appLovinAdDisplayListener, appLovinAd));
        }
        if (this.e != null) {
            this.e.adHidden(appLovinAd);
        }
    }

    void b(AppLovinAdClickListener appLovinAdClickListener) {
        this.f = appLovinAdClickListener;
    }

    void b(AppLovinAdDisplayListener appLovinAdDisplayListener) {
        this.e = appLovinAdDisplayListener;
    }

    void b(Map<String, String> map, co coVar) {
        AppLovinAdRewardListener appLovinAdRewardListener = this.d.get();
        if (appLovinAdRewardListener != null) {
            appLovinAdRewardListener.userRewardRejected(coVar, map);
        }
    }

    void c(AppLovinAd appLovinAd) {
        AppLovinAdClickListener appLovinAdClickListener = this.c.get();
        if (appLovinAdClickListener != null) {
            a.post(new j(this, appLovinAdClickListener, appLovinAd));
        }
        if (this.f != null) {
            this.f.adClicked(appLovinAd);
        }
    }
}
