package com.avocarrot.sdk.banner;

import android.app.Activity;
import android.os.Build;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.support.annotation.RequiresPermission;
import android.support.annotation.UiThread;
import android.view.ViewGroup;
import android.webkit.WebView;
import com.avocarrot.sdk.banner.listeners.BannerAdCallback;
import com.avocarrot.sdk.banner.validators.BannerAdValidator;
import com.avocarrot.sdk.base.AdUnitStorage;
import com.avocarrot.sdk.base.validators.AdSourceValidator;
import com.avocarrot.sdk.consts.AdType;
import com.avocarrot.sdk.mediation.BannerSize;
import com.avocarrot.sdk.mediation.HierarchyVisibilityChecker;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes4.dex */
public class BannerAdPool {

    @NonNull
    private static final BannerAdSource bannerAdSource = null;

    static {
        Logger.d("Avocarrot|SafeDK: Execution> Lcom/avocarrot/sdk/banner/BannerAdPool;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.avocarrot")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.avocarrot", "Lcom/avocarrot/sdk/banner/BannerAdPool;-><clinit>()V");
            safedk_BannerAdPool_clinit_028e968f381d13bf9d7f84ccf7149962();
            startTimeStats.stopMeasure("Lcom/avocarrot/sdk/banner/BannerAdPool;-><clinit>()V");
        }
    }

    static void safedk_BannerAdPool_clinit_028e968f381d13bf9d7f84ccf7149962() {
        bannerAdSource = new BannerAdSource(BannerAdCache.getDefault());
    }

    private BannerAdPool() {
    }

    @UiThread
    @NonNull
    @RequiresPermission("android.permission.INTERNET")
    public static BannerAd load(@NonNull Activity activity, @NonNull String adUnitId, @NonNull ViewGroup containerView, @NonNull BannerSize bannerSize) {
        return load(activity, adUnitId, containerView, bannerSize, null);
    }

    @UiThread
    @NonNull
    @RequiresPermission("android.permission.INTERNET")
    public static BannerAd load(@NonNull Activity activity, @NonNull String adUnitId, @NonNull ViewGroup containerView, @NonNull BannerSize bannerSize, @Nullable BannerAdCallback callback) {
        if (bannerSize != BannerSize.BANNER_SIZE_320x50 && bannerSize != BannerSize.BANNER_SIZE_728x90 && bannerSize != BannerSize.BANNER_SIZE_300x250) {
            throw new IllegalArgumentException("Wrong bannerSize for BannerAd: " + bannerSize + "; Should be BANNER_SIZE_320x50, BANNER_SIZE_728x90 or BANNER_SIZE_300x250");
        }
        if (Build.VERSION.SDK_INT >= 19) {
            WebView.setWebContentsDebuggingEnabled(true);
        }
        BannerAd bannerAd = (BannerAd) bannerAdSource.get(adUnitId, new AdSourceValidator[]{new BannerAdValidator(activity, containerView, bannerSize)});
        if (bannerAd == null) {
            AdUnitStorage adUnitStorage = AdUnitStorage.getInstance(adUnitId, AdType.BANNER);
            BannerAdImpl bannerAdImpl = new BannerAdImpl(activity, containerView, adUnitId, bannerSize, new RefreshController(), new HierarchyVisibilityChecker(), adUnitStorage);
            BannerAdAdSourceWrapper bannerAdWrapper = new BannerAdAdSourceWrapper(bannerAdImpl, bannerAdSource);
            bannerAdSource.put(bannerAdWrapper);
            bannerAd = bannerAdWrapper;
        }
        bannerAd.setCallback(callback);
        bannerAd.reloadAd();
        return bannerAd;
    }
}
