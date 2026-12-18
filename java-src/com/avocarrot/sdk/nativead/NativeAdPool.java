package com.avocarrot.sdk.nativead;

import android.content.Context;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.support.annotation.RequiresPermission;
import android.support.annotation.UiThread;
import com.avocarrot.sdk.base.validators.AdSourceValidator;
import com.avocarrot.sdk.mediation.StandaloneVisibilityChecker;
import com.avocarrot.sdk.nativead.json2view.DynamicNativeAdView;
import com.avocarrot.sdk.nativead.listeners.NativeAdCallback;
import com.avocarrot.sdk.nativead.validators.NativeAdSourceValidator;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes.dex */
public class NativeAdPool {

    @NonNull
    private static final NativeAdSource AD_SOURCE = null;

    static {
        Logger.d("Avocarrot|SafeDK: Execution> Lcom/avocarrot/sdk/nativead/NativeAdPool;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.avocarrot")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.avocarrot", "Lcom/avocarrot/sdk/nativead/NativeAdPool;-><clinit>()V");
            safedk_NativeAdPool_clinit_6e92e81a5b14655cf0d7d279ccc14d95();
            startTimeStats.stopMeasure("Lcom/avocarrot/sdk/nativead/NativeAdPool;-><clinit>()V");
        }
    }

    static void safedk_NativeAdPool_clinit_6e92e81a5b14655cf0d7d279ccc14d95() {
        AD_SOURCE = new NativeAdSource(NativeAdCache.getDefault());
    }

    private NativeAdPool() {
    }

    @UiThread
    @NonNull
    @RequiresPermission("android.permission.INTERNET")
    public static NativeAd load(@NonNull Context context, @NonNull String adUnitId) {
        return load(context, adUnitId, null, null, null);
    }

    @UiThread
    @NonNull
    @RequiresPermission("android.permission.INTERNET")
    public static NativeAd load(@NonNull Context context, @NonNull String adUnitId, @Nullable NativeAdCallback callback) {
        return load(context, adUnitId, null, null, callback);
    }

    @UiThread
    @NonNull
    @RequiresPermission("android.permission.INTERNET")
    public static NativeAd load(@NonNull Context context, @NonNull String adUnitId, @Nullable NativeAdView.Builder adViewBuilder) {
        return load(context, adUnitId, adViewBuilder, null, null);
    }

    @UiThread
    @NonNull
    @RequiresPermission("android.permission.INTERNET")
    public static NativeAd load(@NonNull Context context, @NonNull String adUnitId, @Nullable NativeAdView.Builder adViewBuilder, @Nullable NativeAdCallback callback) {
        return load(context, adUnitId, adViewBuilder, null, callback);
    }

    @UiThread
    @NonNull
    @RequiresPermission("android.permission.INTERNET")
    public static NativeAd load(@NonNull Context context, @NonNull String adUnitId, @Nullable NativeAdView.Builder adViewBuilder, @Nullable NativeAdView.Attributes adViewAttributes) {
        return load(context, adUnitId, adViewBuilder, adViewAttributes, null);
    }

    @UiThread
    @NonNull
    @RequiresPermission("android.permission.INTERNET")
    public static NativeAd load(@NonNull Context context, @NonNull String adUnitId, @Nullable NativeAdView.Attributes adViewAttributes, @Nullable NativeAdCallback callback) {
        return load(context, adUnitId, null, adViewAttributes, callback);
    }

    @UiThread
    @NonNull
    @RequiresPermission("android.permission.INTERNET")
    public static NativeAd load(@NonNull Context context, @NonNull String adUnitId, @Nullable NativeAdView.Builder adViewBuilder, @Nullable NativeAdView.Attributes adViewAttributes, @Nullable NativeAdCallback callback) {
        return load(context, adUnitId, adViewBuilder, adViewAttributes, callback, null);
    }

    @NonNull
    @Deprecated
    @UiThread
    @RequiresPermission("android.permission.INTERNET")
    public static NativeAd load(@NonNull Context context, @NonNull String adUnitId, @Nullable NativeAdView.Builder adViewBuilder, @Nullable NativeAdView.Attributes adViewAttributes, @Nullable NativeAdCallback callback, @Nullable NativeAdConfig nativeAdConfig) {
        NativeAdAdSourceWrapper nativeAd = (NativeAdAdSourceWrapper) AD_SOURCE.get(adUnitId, new AdSourceValidator[]{new NativeAdSourceValidator(context, adViewBuilder, adViewAttributes)});
        if (nativeAd == null) {
            NativeAdImpl nativeAdImpl = new NativeAdImpl(context, adUnitId, adViewBuilder, adViewAttributes, new StandaloneVisibilityChecker(), null, nativeAdConfig, adViewBuilder == DynamicNativeAdView.BUILDER);
            NativeAdAdSourceWrapper wrapper = new NativeAdAdSourceWrapper(nativeAdImpl, AD_SOURCE);
            AD_SOURCE.put(wrapper);
            nativeAd = wrapper;
        }
        nativeAd.setCallback(callback);
        nativeAd.reloadAd();
        return nativeAd;
    }
}
