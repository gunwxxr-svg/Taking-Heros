package com.smaato.soma.mediation;

import android.content.Context;
import com.smaato.soma.ErrorCode;
import com.smaato.soma.internal.nativead.BannerNativeAd;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public abstract class MediationEventNative {

    /* JADX INFO: loaded from: classes4.dex */
    public interface MediationEventNativeListener {
        void onNativeAdClicked();

        void onNativeAdDismissed();

        void onNativeAdDisplayed();

        void onNativeAdFailed(ErrorCode errorCode);

        void onNativeAdLoaded(BannerNativeAd bannerNativeAd);
    }

    public abstract void onInvalidate();

    public void loadMediationNative(Context context, MediationEventNativeListener mediationEventNativeListener, Map<String, String> localExtras, MediationNetworkInfo mediationNetworkInfo) {
    }
}
