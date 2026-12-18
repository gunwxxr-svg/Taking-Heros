package com.google.android.gms.ads.formats;

import android.os.RemoteException;
import android.view.View;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.google.android.gms.internal.ads.zzane;
import com.google.android.gms.internal.ads.zzkb;
import com.google.android.gms.internal.ads.zzqf;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.utils.Logger;
import com.safedk.android.utils.b;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes2.dex */
public final class NativeAdViewHolder {
    public static WeakHashMap<View, NativeAdViewHolder> zzvk;
    private zzqf zzvj;
    private WeakReference<View> zzvl;

    static {
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Execution> Lcom/google/android/gms/ads/formats/NativeAdViewHolder;-><clinit>()V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.j, "Lcom/google/android/gms/ads/formats/NativeAdViewHolder;-><clinit>()V");
        safedk_NativeAdViewHolder_clinit_ffcd0e0d81e237d1908ebe7a6c77eed0();
        startTimeStats.stopMeasure("Lcom/google/android/gms/ads/formats/NativeAdViewHolder;-><clinit>()V");
    }

    public NativeAdViewHolder(View view, Map<String, View> map, Map<String, View> map2) {
        Preconditions.checkNotNull(view, "ContainerView must not be null");
        if ((view instanceof NativeAdView) || (view instanceof UnifiedNativeAdView)) {
            zzane.e("The provided containerView is of type of NativeAdView, which cannot be usedwith NativeAdViewHolder.");
            return;
        }
        if (zzvk.get(view) != null) {
            zzane.e("The provided containerView is already in use with another NativeAdViewHolder.");
            return;
        }
        zzvk.put(view, this);
        this.zzvl = new WeakReference<>(view);
        this.zzvj = zzkb.zzig().zza(view, zzb(map), zzb(map2));
    }

    static void safedk_NativeAdViewHolder_clinit_ffcd0e0d81e237d1908ebe7a6c77eed0() {
        zzvk = new WeakHashMap<>();
    }

    private final void zza(IObjectWrapper iObjectWrapper) {
        View view = this.zzvl != null ? this.zzvl.get() : null;
        if (view == null) {
            zzane.zzdk("NativeAdViewHolder.setNativeAd containerView doesn't exist, returning");
            return;
        }
        if (!zzvk.containsKey(view)) {
            zzvk.put(view, this);
        }
        if (this.zzvj != null) {
            try {
                this.zzvj.zza(iObjectWrapper);
            } catch (RemoteException e) {
                zzane.zzb("Unable to call setNativeAd on delegate", e);
            }
        }
    }

    private static HashMap<String, View> zzb(Map<String, View> map) {
        return map == null ? new HashMap<>() : new HashMap<>(map);
    }

    public final void setClickConfirmingView(View view) {
        try {
            this.zzvj.zzc(ObjectWrapper.wrap(view));
        } catch (RemoteException e) {
            zzane.zzb("Unable to call setClickConfirmingView on delegate", e);
        }
    }

    public final void setNativeAd(NativeAd nativeAd) {
        zza((IObjectWrapper) nativeAd.zzbe());
    }

    public final void setNativeAd(UnifiedNativeAd unifiedNativeAd) {
        zza((IObjectWrapper) unifiedNativeAd.zzbe());
    }

    public final void unregisterNativeAd() {
        if (this.zzvj != null) {
            try {
                this.zzvj.unregisterNativeAd();
            } catch (RemoteException e) {
                zzane.zzb("Unable to call unregisterNativeAd on delegate", e);
            }
        }
        View view = this.zzvl != null ? this.zzvl.get() : null;
        if (view != null) {
            zzvk.remove(view);
        }
    }
}
