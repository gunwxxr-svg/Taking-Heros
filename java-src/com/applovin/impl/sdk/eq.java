package com.applovin.impl.sdk;

import com.applovin.nativeAds.AppLovinNativeAdLoadListener;
import com.applovin.nativeAds.AppLovinNativeAdPrecacheListener;
import com.applovin.sdk.AppLovinErrorCodes;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class eq extends er {
    public eq(AppLovinSdkImpl appLovinSdkImpl, List<NativeAdImpl> list, AppLovinNativeAdLoadListener appLovinNativeAdLoadListener) {
        super("TaskCacheNativeAdImages", appLovinSdkImpl, list, appLovinNativeAdLoadListener);
    }

    public eq(AppLovinSdkImpl appLovinSdkImpl, List<NativeAdImpl> list, AppLovinNativeAdPrecacheListener appLovinNativeAdPrecacheListener) {
        super("TaskCacheNativeAdImages", appLovinSdkImpl, list, appLovinNativeAdPrecacheListener);
    }

    private boolean b(NativeAdImpl nativeAdImpl) {
        this.e.w("TaskCacheNativeAdImages", "Unable to cache image resource");
        a(nativeAdImpl, !aj.a(this.f, this.d) ? AppLovinErrorCodes.NO_NETWORK : -201);
        return false;
    }

    @Override // com.applovin.impl.sdk.er
    protected void a(NativeAdImpl nativeAdImpl) {
        if (this.b != null) {
            this.b.onNativeAdImagesPrecached(nativeAdImpl);
        }
    }

    @Override // com.applovin.impl.sdk.er
    protected void a(NativeAdImpl nativeAdImpl, int i) {
        if (this.b != null) {
            this.b.onNativeAdImagePrecachingFailed(nativeAdImpl, i);
        }
    }

    @Override // com.applovin.impl.sdk.er
    protected boolean a(NativeAdImpl nativeAdImpl, az azVar) {
        this.d.getLogger().d("TaskCacheNativeAdImages", "Beginning slot image caching for ad " + nativeAdImpl.getAdId());
        if (((Boolean) this.d.get(ee.K)).booleanValue()) {
            String strA = a(nativeAdImpl.getSourceIconUrl(), azVar, nativeAdImpl.getResourcePrefixes());
            if (strA == null) {
                return b(nativeAdImpl);
            }
            nativeAdImpl.setIconUrl(strA);
            String strA2 = a(nativeAdImpl.getSourceImageUrl(), azVar, nativeAdImpl.getResourcePrefixes());
            if (strA2 == null) {
                return b(nativeAdImpl);
            }
            nativeAdImpl.setImageUrl(strA2);
        } else {
            this.d.getLogger().d("TaskCacheNativeAdImages", "Resource caching is disabled, skipping...");
        }
        return true;
    }

    @Override // com.applovin.impl.sdk.er, java.lang.Runnable
    public /* bridge */ /* synthetic */ void run() {
        super.run();
    }
}
