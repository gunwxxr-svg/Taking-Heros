package com.avocarrot.sdk.banner.mediation;

import android.app.Activity;
import android.support.annotation.NonNull;
import android.support.annotation.UiThread;
import android.view.ViewGroup;
import com.avocarrot.sdk.mediation.AdRequestData;
import com.avocarrot.sdk.mediation.InvalidConfigurationException;
import com.avocarrot.sdk.mediation.MediationConfig;
import com.avocarrot.sdk.mediation.MediationLogger;

/* JADX INFO: loaded from: classes2.dex */
public interface BannerMediationAdapterBuilder {
    @UiThread
    @NonNull
    BannerMediationAdapter build(@NonNull Activity activity, @NonNull ViewGroup viewGroup, @NonNull MediationConfig mediationConfig, @NonNull AdRequestData adRequestData, @NonNull BannerMediationListener bannerMediationListener, @NonNull MediationLogger mediationLogger) throws InvalidConfigurationException;
}
