package com.avocarrot.sdk.nativead.mediation;

import android.support.annotation.NonNull;
import android.support.annotation.UiThread;
import com.avocarrot.sdk.mediation.ImpressionOptions;
import com.avocarrot.sdk.mediation.MediationAdapter;
import com.avocarrot.sdk.mediation.VisibilityChecker;
import com.avocarrot.sdk.nativead.NativeAdView;

/* JADX INFO: loaded from: classes3.dex */
public interface NativeMediationAdapter extends MediationAdapter {
    void clear();

    int getUniqueId();

    void onClose();

    @UiThread
    void renderAdView(@NonNull NativeAdView nativeAdView, @NonNull VisibilityChecker visibilityChecker, @NonNull ImpressionOptions impressionOptions);
}
