package com.avocarrot.sdk.banner;

import android.app.Activity;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.support.annotation.RequiresPermission;
import android.support.annotation.UiThread;
import android.support.annotation.VisibleForTesting;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import com.avocarrot.sdk.banner.adapters.AvocarrotBannerAdapter;
import com.avocarrot.sdk.banner.adapters.ServerAdBannerMediationAdapter;
import com.avocarrot.sdk.banner.listeners.BannerAdCallback;
import com.avocarrot.sdk.banner.mediation.BannerMediationAdapter;
import com.avocarrot.sdk.banner.mediation.BannerMediationAdapterRegistry;
import com.avocarrot.sdk.banner.mediation.BannerMediationListener;
import com.avocarrot.sdk.base.AdState;
import com.avocarrot.sdk.base.AdUnitStorage;
import com.avocarrot.sdk.base.BaseAd;
import com.avocarrot.sdk.base.BaseMediationAdapterListener;
import com.avocarrot.sdk.base.GetClientAdCommand;
import com.avocarrot.sdk.base.GetServerAdCommand;
import com.avocarrot.sdk.base.MediationCommand;
import com.avocarrot.sdk.base.ShowAdCommand;
import com.avocarrot.sdk.consts.AdType;
import com.avocarrot.sdk.device.DeviceUtils;
import com.avocarrot.sdk.logger.Logger;
import com.avocarrot.sdk.mediation.AdRequestData;
import com.avocarrot.sdk.mediation.BannerSize;
import com.avocarrot.sdk.mediation.ImpressionOptions;
import com.avocarrot.sdk.mediation.InvalidConfigurationException;
import com.avocarrot.sdk.mediation.MediationAdapterFactory;
import com.avocarrot.sdk.mediation.MediationLogger;
import com.avocarrot.sdk.mediation.ResponseStatus;
import com.avocarrot.sdk.mediation.ViewVisibilityTracker;
import com.avocarrot.sdk.mediation.VisibilityChecker;
import com.avocarrot.sdk.mediation.VisibilityOptions;
import com.avocarrot.sdk.network.GetAdCall;
import com.avocarrot.sdk.network.GetAdLoadable;
import com.avocarrot.sdk.network.http.HttpClient;
import com.avocarrot.sdk.network.parsers.MediationResponse;
import com.avocarrot.sdk.user.UserDataStorage;

/* JADX INFO: loaded from: classes4.dex */
class BannerAdImpl extends BaseAd<BannerMediationAdapter> implements BannerAd, RefreshController.Listener, ViewVisibilityTracker.Listener {

    @Nullable
    private BannerAdCallback callback;

    @NonNull
    private final ViewGroup containerView;

    @NonNull
    private final RefreshController refreshController;

    @NonNull
    private final VisibilityChecker visibilityChecker;

    @VisibleForTesting
    @Nullable
    ViewVisibilityTracker visibilityTracker;

    BannerAdImpl(@NonNull Activity activity, @NonNull ViewGroup containerView, @NonNull String adUnitId, @NonNull BannerSize bannerSize, @NonNull RefreshController refreshController, @NonNull VisibilityChecker visibilityChecker, @NonNull AdUnitStorage adUnitStorage) {
        super(activity, adUnitId, AdType.BANNER, bannerSize, BannerMediationAdapterRegistry.getAvailableAdapters(), adUnitStorage);
        this.containerView = containerView;
        this.refreshController = refreshController;
        this.visibilityChecker = visibilityChecker;
        refreshController.setListener(this);
    }

    @UiThread
    @RequiresPermission("android.permission.INTERNET")
    public void onActivityResumed() {
        super.onActivityResumed();
        if (this.adState == AdState.CLICK) {
            this.refreshController.setRefreshIntervalMillis(0);
            reloadAd();
        }
        this.refreshController.resume();
        if (this.visibilityTracker != null) {
            this.visibilityTracker.resume();
        }
    }

    @UiThread
    public void onActivityPaused() {
        super.onActivityPaused();
        this.refreshController.stop();
        if (this.visibilityTracker != null) {
            this.visibilityTracker.stop();
        }
    }

    @UiThread
    public void onActivityDestroyed() {
        super.onActivityDestroyed();
        this.refreshController.stop();
        clearVisibilityTracker();
    }

    @Override // com.avocarrot.sdk.banner.BannerAd
    public boolean isAutoRefreshEnabled() {
        return this.refreshController.isEnabled();
    }

    @Override // com.avocarrot.sdk.banner.BannerAd
    public void setAutoRefreshEnabled(boolean enable) {
        this.refreshController.enable(enable);
        Logger.debug("Auto refresh for banner set to " + enable, new String[0]);
    }

    @Override // com.avocarrot.sdk.banner.BannerAd
    @Nullable
    public BannerAdCallback getCallback() {
        return this.callback;
    }

    @Override // com.avocarrot.sdk.banner.BannerAd
    public void setCallback(@Nullable BannerAdCallback callback) {
        this.callback = callback;
    }

    @Override // com.avocarrot.sdk.banner.BannerAd
    @NonNull
    public ViewGroup getContainerView() {
        return this.containerView;
    }

    @Override // com.avocarrot.sdk.banner.BannerAd
    @NonNull
    public BannerSize getBannerSize() {
        return this.bannerSize;
    }

    protected void loadMediationSuccess(@NonNull MediationResponse response) {
        this.refreshController.setRefreshIntervalMillis(response.getRefreshInterval() * 1000);
        super.loadMediationSuccess(response);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @UiThread
    @NonNull
    /* JADX INFO: renamed from: buildMediationAdapter, reason: merged with bridge method [inline-methods] */
    public BannerMediationAdapter m7buildMediationAdapter(@NonNull MediationCommand mediationCommand) throws InvalidConfigurationException {
        BannerMediationAdapterListener listener = new BannerMediationAdapterListener(mediationCommand);
        return (BannerMediationAdapter) mediationCommand.buildMediationAdapter(new BannerMediationAdapterFactory(listener));
    }

    protected void notifyOnAdLoaded() {
        clearVisibilityTracker();
        ImpressionOptions impressionOptions = this.adUnitStorage.getImpressionOptions();
        if (this.visibilityChecker.isVisible(this.containerView, impressionOptions)) {
            registerImpression();
        } else {
            this.visibilityTracker = getVisibilityTracker(impressionOptions);
            if (this.visibilityTracker != null) {
                this.visibilityTracker.setListener(this);
            } else {
                notifyOnAdFailed(ResponseStatus.ERROR);
            }
        }
        if (this.callback != null) {
            this.callback.onAdLoaded(this);
        }
    }

    @VisibleForTesting
    @Nullable
    ViewVisibilityTracker getVisibilityTracker(@NonNull VisibilityOptions visibilityOptions) {
        return ViewVisibilityTracker.from(this.containerView, visibilityOptions, this.visibilityChecker);
    }

    protected void notifyOnAdFailed(@NonNull ResponseStatus responseStatus) {
        clearVisibilityTracker();
        this.refreshController.start();
        if (this.callback != null) {
            this.callback.onAdFailed(this, responseStatus);
        }
    }

    protected void notifyOnAdOpened() {
        clearVisibilityTracker();
        this.refreshController.updateRunning();
        if (this.callback != null) {
            this.callback.onAdOpened(this);
        }
    }

    protected void notifyOnAdClicked() {
        clearVisibilityTracker();
        if (this.callback != null) {
            this.callback.onAdClicked(this);
        }
    }

    protected void notifyOnAdClosed() {
        clearVisibilityTracker();
        if (this.callback != null) {
            this.callback.onAdClosed(this);
        }
    }

    @Override // com.avocarrot.sdk.banner.RefreshController.Listener
    @RequiresPermission("android.permission.INTERNET")
    public void onRefresh() {
        reloadAd();
    }

    public void onViewVisible(@NonNull View view) {
        registerImpression();
    }

    public void onViewInvisible(@NonNull View view) {
        this.refreshController.stop();
    }

    @VisibleForTesting
    void registerImpression() {
        this.refreshController.start();
        if (isReady() && this.adapter != null) {
            ((BannerMediationAdapter) this.adapter).registerImpression();
        } else {
            Logger.info("Can't show ad ID: " + this.adUnitId + ". Cause it's not ready. State is " + this.adState, new String[0]);
        }
    }

    private void clearVisibilityTracker() {
        if (this.visibilityTracker != null) {
            this.visibilityTracker.destroy();
            this.visibilityTracker = null;
        }
    }

    @RequiresPermission("android.permission.INTERNET")
    public void reloadAd() {
        loadAd();
    }

    /* JADX INFO: loaded from: classes2.dex */
    private final class BannerMediationAdapterListener extends BaseMediationAdapterListener<BannerMediationAdapter, BannerAdImpl> implements BannerMediationListener {
        private BannerMediationAdapterListener(MediationCommand mediationCommand) {
            super(BannerAdImpl.this, mediationCommand);
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    @VisibleForTesting
    class BannerMediationAdapterFactory extends MediationAdapterFactory<BannerMediationAdapter> {

        @NonNull
        private final Activity activity;

        @NonNull
        private final BannerMediationListener listener;

        private BannerMediationAdapterFactory(BannerMediationListener listener) {
            this.listener = listener;
            this.activity = (Activity) BannerAdImpl.this.context;
        }

        @NonNull
        /* JADX INFO: renamed from: build, reason: merged with bridge method [inline-methods] */
        public BannerMediationAdapter m8build(@NonNull GetClientAdCommand command) throws InvalidConfigurationException {
            String adNetworkId = command.getAdNetworkId();
            AdRequestData adRequestData = new AdRequestData.Builder().setUserProfile(UserDataStorage.getInstance().getUserData()).setBannerSize(BannerAdImpl.this.bannerSize).setLocation(DeviceUtils.getLocation(BannerAdImpl.this.context.getApplicationContext())).setServerParameters(command.getAdNetworkSettings()).build();
            return BannerMediationAdapterRegistry.build(adNetworkId, this.activity, BannerAdImpl.this.containerView, adRequestData, this.listener, MediationLogger.LOGGER);
        }

        @NonNull
        /* JADX INFO: renamed from: build, reason: merged with bridge method [inline-methods] */
        public BannerMediationAdapter m10build(@NonNull ShowAdCommand command) throws InvalidConfigurationException {
            return new AvocarrotBannerAdapter(this.activity, BannerAdImpl.this.containerView, command.getHtml(), command.getCallbacks(), this.listener);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: com.avocarrot.sdk.mediation.InvalidConfigurationException */
        @NonNull
        /* JADX INFO: renamed from: build, reason: merged with bridge method [inline-methods] */
        public BannerMediationAdapter m9build(@NonNull GetServerAdCommand command) throws InvalidConfigurationException {
            String requestData = command.getRequestData();
            String mediationToken = command.getMediationToken();
            if (TextUtils.isEmpty(requestData) || TextUtils.isEmpty(mediationToken)) {
                throw new InvalidConfigurationException("Not all mandatory parameters are present");
            }
            GetAdCall getAdCall = new GetAdCall(BannerAdImpl.this.adUnitId, BannerMediationAdapterRegistry.getAvailableAdapters(), AdType.BANNER, BannerAdImpl.this.bannerSize, mediationToken, requestData, BannerAdImpl.this.adUnitStorage, new HttpClient());
            return new ServerAdBannerMediationAdapter(this.activity, BannerAdImpl.this.containerView, command, new GetAdLoadable(this.activity, getAdCall), this.listener);
        }
    }
}
