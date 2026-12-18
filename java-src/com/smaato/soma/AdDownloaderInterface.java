package com.smaato.soma;

import com.smaato.soma.exception.RequestingBannerFailed;
import com.smaato.soma.internal.requests.settings.UserSettings;
import com.smaato.soma.nativead.NativeAd;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes.dex */
public interface AdDownloaderInterface extends StandardPublisherMethods {
    @Deprecated
    void asyncLoadBeacons();

    boolean asyncLoadNewBanner(AdSettings adSettings, UserSettings userSettings) throws RequestingBannerFailed;

    void destroy();

    void setNativeAdWeakReference(WeakReference<NativeAd> weakReference);
}
