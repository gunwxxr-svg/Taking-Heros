package com.avocarrot.sdk.banner.adapters;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.support.annotation.UiThread;
import android.support.annotation.VisibleForTesting;
import android.text.TextUtils;
import android.view.ViewGroup;
import com.avocarrot.sdk.banner.mediation.BannerMediationAdapter;
import com.avocarrot.sdk.banner.mediation.BannerMediationListener;
import com.avocarrot.sdk.mediation.AdapterStatus;
import com.avocarrot.sdk.mediation.InvalidConfigurationException;
import com.avocarrot.sdk.mraid.MRAIDNativeFeatureListener;
import com.avocarrot.sdk.mraid.MRAIDView;
import com.avocarrot.sdk.mraid.MRAIDViewListener;
import com.avocarrot.sdk.network.parsers.Callbacks;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.internal.partials.AvocarrotCameraBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes2.dex */
public class AvocarrotBannerAdapter implements BannerMediationAdapter, MRAIDViewListener, MRAIDNativeFeatureListener {

    @NonNull
    private final Activity activity;

    @NonNull
    private final Callbacks callbacks;
    private boolean clicked;

    @NonNull
    private final String html;
    private boolean isDestroyed;

    @NonNull
    private final BannerMediationListener mediationListener;

    @VisibleForTesting
    @Nullable
    MRAIDView mraidView;

    @NonNull
    private final ViewGroup viewGroup;

    public static void safedk_Activity_startActivity_9d898b58165fa4ba0e12c3900a2b8533(Context p0, Intent p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/app/Activity;->startActivity(Landroid/content/Intent;)V");
        if (p1 == null) {
            return;
        }
        BrandSafetyUtils.detectAdClick(p1, "com.avocarrot");
        AvocarrotCameraBridge.activityStartActivity(p0, p1);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.avocarrot.sdk.mediation.InvalidConfigurationException */
    public AvocarrotBannerAdapter(@NonNull Activity activity, @NonNull ViewGroup viewGroup, @Nullable String html, @NonNull Callbacks callbacks, @NonNull BannerMediationListener mediationListener) throws InvalidConfigurationException {
        this.activity = activity;
        this.viewGroup = viewGroup;
        if (TextUtils.isEmpty(html)) {
            throw new InvalidConfigurationException("MRAID controller received illegal one or more parameters");
        }
        this.html = html;
        this.callbacks = callbacks;
        this.mediationListener = mediationListener;
    }

    @UiThread
    public void onActivityResumed() {
        if (this.mraidView != null) {
            this.mraidView.onResume();
        }
    }

    @UiThread
    public void onActivityPaused() {
        if (this.mraidView != null) {
            this.mraidView.onPause();
        }
    }

    @UiThread
    public void onActivityDestroyed() {
        invalidateAd();
    }

    @UiThread
    public void loadAd() {
        if (!this.isDestroyed) {
            this.mraidView = new MRAIDView(this.activity, this.html, this, this, false);
            this.mediationListener.onStartLoad();
        }
    }

    public void interruptLoadAd() {
        if (!this.isDestroyed) {
            invalidateAd();
            this.mediationListener.onFailedToLoad(AdapterStatus.ERROR);
        }
    }

    public void invalidateAd() {
        this.isDestroyed = true;
        if (this.mraidView != null) {
            this.mraidView.destroy();
            this.mraidView = null;
        }
    }

    @Override // com.avocarrot.sdk.banner.mediation.BannerMediationAdapter
    @UiThread
    public void registerImpression() {
        if (!this.isDestroyed && this.mraidView != null) {
            this.mediationListener.onBannerShow(this.callbacks.impressionUrls);
        }
    }

    public void mraidViewLoaded(MRAIDView view) {
        if (!this.isDestroyed && view == this.mraidView && this.mraidView != null) {
            this.viewGroup.removeAllViews();
            ViewGroup viewGroup = this.viewGroup;
            MRAIDView mRAIDView = this.mraidView;
            if (mRAIDView != null) {
                viewGroup.addView(mRAIDView);
            }
            this.mediationListener.onBannerLoaded();
        }
    }

    public void mraidViewExpand(MRAIDView mraidView) {
    }

    public void mraidViewClose(MRAIDView mraidView) {
        if (!this.isDestroyed) {
            this.mediationListener.onBannerClose();
        }
    }

    public void mraidViewUnload(MRAIDView mraidView) {
        if (!this.isDestroyed) {
            this.mediationListener.onFailedToLoad(AdapterStatus.ERROR);
        }
    }

    public void mraidNativeFeatureCallTel(String url) {
    }

    public void mraidNativeFeatureCreateCalendarEvent(String eventJSON) {
    }

    public void mraidNativeFeaturePlayVideo(String url) {
    }

    public void mraidNativeFeatureOpenBrowser(String url) {
        if (!this.isDestroyed) {
            safedk_Activity_startActivity_9d898b58165fa4ba0e12c3900a2b8533(this.activity, new Intent("android.intent.action.VIEW", Uri.parse(url)));
            if (!this.clicked) {
                this.clicked = true;
                this.mediationListener.onBannerClicked(this.callbacks.clickUrls, this.callbacks.impressionUrls);
            }
        }
    }

    public void mraidNativeFeatureStorePicture(String url) {
    }

    public void mraidNativeFeatureSendSms(String url) {
    }
}
