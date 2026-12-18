package com.mopub.nativeads;

import android.content.Context;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.view.View;
import android.view.ViewGroup;
import com.mopub.common.VisibleForTesting;
import com.mopub.common.logging.MoPubLog;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
class NativeAdViewHelper {
    private static final WeakHashMap<View, NativeAd> sNativeAdMap = null;

    static {
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/nativeads/NativeAdViewHelper;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.mopub")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mopub", "Lcom/mopub/nativeads/NativeAdViewHelper;-><clinit>()V");
            safedk_NativeAdViewHelper_clinit_bcbbc3bb55c6e3f5e33a53aafe75ea9c();
            startTimeStats.stopMeasure("Lcom/mopub/nativeads/NativeAdViewHelper;-><clinit>()V");
        }
    }

    private NativeAdViewHelper() {
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX INFO: loaded from: classes4.dex */
    @VisibleForTesting
    static final class ViewType {
        private static final /* synthetic */ ViewType[] $VALUES = null;
        public static final ViewType AD = null;
        public static final ViewType EMPTY = null;

        static {
            Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/nativeads/NativeAdViewHelper$ViewType;-><clinit>()V");
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mopub", "Lcom/mopub/nativeads/NativeAdViewHelper$ViewType;-><clinit>()V");
            safedk_NativeAdViewHelper$ViewType_clinit_56cb963a75079926e5bad7974df019fd();
            startTimeStats.stopMeasure("Lcom/mopub/nativeads/NativeAdViewHelper$ViewType;-><clinit>()V");
        }

        public static ViewType valueOf(String name) {
            return (ViewType) Enum.valueOf(ViewType.class, name);
        }

        public static ViewType[] values() {
            return (ViewType[]) $VALUES.clone();
        }

        private ViewType(String str, int i) {
            super(str, i);
        }

        static void safedk_NativeAdViewHelper$ViewType_clinit_56cb963a75079926e5bad7974df019fd() {
            EMPTY = new ViewType("EMPTY", 0);
            AD = new ViewType("AD", 1);
            $VALUES = new ViewType[]{EMPTY, AD};
        }
    }

    static void safedk_NativeAdViewHelper_clinit_bcbbc3bb55c6e3f5e33a53aafe75ea9c() {
        sNativeAdMap = new WeakHashMap<>();
    }

    @NonNull
    @Deprecated
    static View getAdView(@Nullable View convertView, @Nullable ViewGroup parent, @NonNull Context context, @Nullable NativeAd nativeAd) {
        if (convertView != null) {
            clearNativeAd(convertView);
        }
        if (nativeAd == null || nativeAd.isDestroyed()) {
            MoPubLog.d("NativeAd null or invalid. Returning empty view");
            if (convertView == null || !ViewType.EMPTY.equals(convertView.getTag())) {
                View convertView2 = new View(context);
                convertView2.setTag(ViewType.EMPTY);
                convertView2.setVisibility(8);
                return convertView2;
            }
            return convertView;
        }
        if (convertView == null || !ViewType.AD.equals(convertView.getTag())) {
            convertView = nativeAd.createAdView(context, parent);
            convertView.setTag(ViewType.AD);
        }
        prepareNativeAd(convertView, nativeAd);
        nativeAd.renderAdView(convertView);
        return convertView;
    }

    private static void clearNativeAd(@NonNull View view) {
        NativeAd nativeAd = sNativeAdMap.get(view);
        if (nativeAd != null) {
            nativeAd.clear(view);
        }
    }

    private static void prepareNativeAd(@NonNull View view, @NonNull NativeAd nativeAd) {
        sNativeAdMap.put(view, nativeAd);
        nativeAd.prepare(view);
    }
}
