package com.applovin.impl.sdk;

import com.applovin.nativeAds.AppLovinNativeAd;
import com.applovin.nativeAds.AppLovinNativeAdLoadListener;
import com.applovin.nativeAds.AppLovinNativeAdPrecacheListener;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
abstract class er extends eb {
    protected AppLovinNativeAdLoadListener a;
    protected AppLovinNativeAdPrecacheListener b;
    private List<NativeAdImpl> h;
    private int i;

    er(String str, AppLovinSdkImpl appLovinSdkImpl, List<NativeAdImpl> list, AppLovinNativeAdLoadListener appLovinNativeAdLoadListener) {
        super(str, appLovinSdkImpl);
        this.i = 0;
        this.a = appLovinNativeAdLoadListener;
        this.h = list;
    }

    er(String str, AppLovinSdkImpl appLovinSdkImpl, List<NativeAdImpl> list, AppLovinNativeAdPrecacheListener appLovinNativeAdPrecacheListener) {
        super(str, appLovinSdkImpl);
        this.i = 0;
        if (list == null) {
            throw new IllegalArgumentException("Slots cannot be null");
        }
        this.h = list;
        this.b = appLovinNativeAdPrecacheListener;
    }

    private void a(int i) {
        if (this.a != null) {
            this.a.onNativeAdsFailedToLoad(i);
        }
    }

    private void a(List<AppLovinNativeAd> list) {
        if (this.a != null) {
            this.a.onNativeAdsLoaded(list);
        }
    }

    protected String a(String str, az azVar, List<String> list) {
        if (!gh.isValidString(str)) {
            this.d.getLogger().d(a(), "Asked to cache file with null/empty URL, nothing to do.");
            return null;
        }
        if (!gh.a(str, list)) {
            this.d.getLogger().d(a(), "Domain is not whitelisted, skipping precache for URL " + str);
            return null;
        }
        try {
            String strA = azVar.a(this.f, str, null, list, true, true, null);
            if (strA != null) {
                return strA;
            }
            this.e.w(a(), "Unable to cache icon resource " + str);
            return null;
        } catch (Exception e) {
            this.e.w(a(), "Unable to cache icon resource " + str, e);
            return null;
        }
    }

    protected abstract void a(NativeAdImpl nativeAdImpl);

    protected abstract void a(NativeAdImpl nativeAdImpl, int i);

    protected abstract boolean a(NativeAdImpl nativeAdImpl, az azVar);

    @Override // java.lang.Runnable
    public void run() {
        for (NativeAdImpl nativeAdImpl : this.h) {
            az fileManager = this.d.getFileManager();
            this.d.getLogger().d(a(), "Beginning resource caching phase...");
            if (a(nativeAdImpl, fileManager)) {
                this.i++;
                a(nativeAdImpl);
            } else {
                this.d.getLogger().e(a(), "Unable to cache resources");
            }
        }
        try {
            if (this.i != this.h.size() && ((Boolean) this.d.get(ee.bv)).booleanValue()) {
                this.d.getLogger().e(a(), "Mismatch between successful populations and requested size");
                a(-6);
            } else {
                a(this.h);
            }
        } catch (Throwable th) {
            this.d.getLogger().userError(a(), "Encountered exception while notifying publisher code", th);
        }
    }
}
