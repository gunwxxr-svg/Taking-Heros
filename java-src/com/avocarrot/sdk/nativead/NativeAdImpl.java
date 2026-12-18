package com.avocarrot.sdk.nativead;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.support.annotation.CallSuper;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.support.annotation.RequiresPermission;
import android.support.annotation.UiThread;
import android.support.annotation.VisibleForTesting;
import android.text.TextUtils;
import android.util.Printer;
import android.view.View;
import android.view.ViewGroup;
import com.avocarrot.sdk.base.AdUnitStorage;
import com.avocarrot.sdk.base.BaseAd;
import com.avocarrot.sdk.base.BaseMediationAdapterListener;
import com.avocarrot.sdk.base.GetClientAdCommand;
import com.avocarrot.sdk.base.GetServerAdCommand;
import com.avocarrot.sdk.base.MediationCommand;
import com.avocarrot.sdk.base.ShowAdCommand;
import com.avocarrot.sdk.consts.AdType;
import com.avocarrot.sdk.device.DeviceUtils;
import com.avocarrot.sdk.json2view.DynamicLayoutTemplate;
import com.avocarrot.sdk.logger.Logger;
import com.avocarrot.sdk.mediation.AdRequestData;
import com.avocarrot.sdk.mediation.BannerSize;
import com.avocarrot.sdk.mediation.Dumpable;
import com.avocarrot.sdk.mediation.InvalidConfigurationException;
import com.avocarrot.sdk.mediation.MediationAdapterFactory;
import com.avocarrot.sdk.mediation.MediationLogger;
import com.avocarrot.sdk.mediation.ResponseStatus;
import com.avocarrot.sdk.mediation.VisibilityChecker;
import com.avocarrot.sdk.nativead.adapters.AvocarrotNativeAdapter;
import com.avocarrot.sdk.nativead.adapters.ServerAdNativeMediationAdapter;
import com.avocarrot.sdk.nativead.json2view.DynamicNativeAdView;
import com.avocarrot.sdk.nativead.listeners.NativeAdCallback;
import com.avocarrot.sdk.nativead.mediation.NativeMediationAdapter;
import com.avocarrot.sdk.nativead.mediation.NativeMediationAdapterRegistry;
import com.avocarrot.sdk.nativead.mediation.NativeMediationListener;
import com.avocarrot.sdk.nativead.mediation.PhasedLoadable;
import com.avocarrot.sdk.network.DynamicLayoutTemplateLoadable;
import com.avocarrot.sdk.network.GetAdCall;
import com.avocarrot.sdk.network.GetAdLoadable;
import com.avocarrot.sdk.network.HandshakeCall;
import com.avocarrot.sdk.network.Loader;
import com.avocarrot.sdk.network.ServerException;
import com.avocarrot.sdk.network.VideoReportApiRequest;
import com.avocarrot.sdk.network.http.HttpClient;
import com.avocarrot.sdk.network.parsers.MediationResponse;
import com.avocarrot.sdk.user.UserDataStorage;
import java.io.IOException;

/* JADX INFO: loaded from: classes4.dex */
public class NativeAdImpl extends BaseAd<NativeMediationAdapter> implements NativeAd {

    @Nullable
    private NativeAdView.Attributes adViewAttributes;

    @Nullable
    private NativeAdView.Builder adViewBuilder;
    public int adapterId;

    @Nullable
    private NativeAdCallback callback;
    private boolean dynamicTemplate;
    boolean isCached;

    @Nullable
    private Loader.Loadable loadable;

    @Nullable
    private Loader loader;

    @Nullable
    private NativeAdConfig nativeAdConfig;

    @Nullable
    private final PhasedLoadable.Listener phasedListener;

    @NonNull
    private final Loader.Callback templateLoaderCallback;

    @VisibleForTesting
    boolean videoAllowed;

    @NonNull
    private final VisibilityChecker visibilityChecker;

    NativeAdImpl(@NonNull Context context, @NonNull String adUnitId, @Nullable NativeAdView.Builder adViewBuilder, @Nullable NativeAdView.Attributes adViewAttributes, @NonNull VisibilityChecker visibilityChecker, @Nullable PhasedLoadable.Listener phasedListener, @Nullable NativeAdConfig nativeAdConfig, boolean dynamicTemplate) {
        super(context, adUnitId, AdType.NATIVE, BannerSize.BANNER_SIZE_INTERSTITIAL, NativeMediationAdapterRegistry.getAvailableAdapters(), AdUnitStorage.getInstance(adUnitId, AdType.NATIVE));
        this.templateLoaderCallback = new Loader.Callback() { // from class: com.avocarrot.sdk.nativead.NativeAdImpl.1
            @UiThread
            public void onLoadCanceled(@NonNull Loader.Loadable loadable) {
                NativeAdImpl.this.callFailureWithInterruptLoadAd(ResponseStatus.EMPTY);
            }

            @UiThread
            public void onLoadCompleted(@NonNull Loader.Loadable loadable) {
                DynamicLayoutTemplate template = ((DynamicLayoutTemplateLoadable) loadable).getResult();
                if (template != null) {
                    NativeAdImpl.this.adUnitStorage.setDynamicLayoutTemplate(template);
                    NativeAdImpl.this.notifyOnAdLoaded();
                } else {
                    NativeAdImpl.this.callFailureWithInterruptLoadAd(ResponseStatus.ERROR);
                }
            }

            @UiThread
            public void onLoadError(@NonNull Loader.Loadable loadable, @NonNull IOException exception) {
                if (exception instanceof ServerException) {
                    Logger.error(exception.getMessage(), new String[0]);
                } else {
                    Logger.error(exception.getMessage(), exception, new String[0]);
                }
                NativeAdImpl.this.callFailureWithInterruptLoadAd(ResponseStatus.ERROR);
            }
        };
        this.adViewBuilder = adViewBuilder;
        this.adViewAttributes = adViewAttributes;
        this.visibilityChecker = visibilityChecker;
        this.phasedListener = phasedListener;
        this.dynamicTemplate = dynamicTemplate;
        this.nativeAdConfig = nativeAdConfig;
    }

    @UiThread
    public void renderAdView(@NonNull NativeAdView nativeAdView, @NonNull VisibilityChecker visibilityChecker) {
        if (!isReady() || this.adapter == null) {
            Logger.info("Can't show ad ID: " + this.adUnitId + ". Cause it's not ready. State is " + this.adState, new String[0]);
            return;
        }
        if (nativeAdView instanceof DynamicNativeAdView) {
            if (nativeAdView.getChildCount() > 0) {
                nativeAdView.removeAllViews();
            }
            DynamicLayoutTemplate template = this.adUnitStorage.getDynamicLayoutTemplate();
            if (template == null) {
                Logger.error("Can't show ad ID: " + this.adUnitId + ". Dynamic template it's not ready. State is " + this.adState, new String[0]);
                return;
            }
            ((DynamicNativeAdView) nativeAdView).inflate(nativeAdView.getContext(), template);
        }
        if (nativeAdView instanceof FullscreenNativeAdView) {
            showFullscreenTemplate((FullscreenNativeAdView) nativeAdView);
        }
        ((NativeMediationAdapter) this.adapter).renderAdView(nativeAdView, visibilityChecker, this.adUnitStorage.getImpressionOptions());
    }

    @Override // com.avocarrot.sdk.nativead.NativeAd
    @UiThread
    public void renderAdView(@NonNull NativeAdView nativeAdView) {
        if (this.adViewAttributes != null) {
            nativeAdView.setAttributes(this.adViewAttributes);
        }
        renderAdView(nativeAdView, this.visibilityChecker);
    }

    @Override // com.avocarrot.sdk.nativead.NativeAd
    @UiThread
    @Nullable
    public NativeAdView renderAdView() {
        if (this.adViewBuilder != null) {
            NativeAdView nativeAdView = this.adViewBuilder.createAdView(getContext(), null);
            renderAdView(nativeAdView);
            return nativeAdView;
        }
        Logger.info("Can't show ad ID: " + this.adUnitId + ". No NativeAdView.Builder defined", new String[0]);
        return null;
    }

    @Override // com.avocarrot.sdk.nativead.NativeAd
    @Nullable
    public NativeAdCallback getCallback() {
        return this.callback;
    }

    @Override // com.avocarrot.sdk.nativead.NativeAd
    public void setCallback(@Nullable NativeAdCallback callback) {
        this.callback = callback;
    }

    @Override // com.avocarrot.sdk.nativead.NativeAd
    @Nullable
    public NativeAdView.Attributes getAdViewAttributes() {
        return this.adViewAttributes;
    }

    @Override // com.avocarrot.sdk.nativead.NativeAd
    @Nullable
    public NativeAdView.Builder getAdViewBuilder() {
        return this.adViewBuilder;
    }

    @UiThread
    public void loadMediation() {
        super.loadMediation();
        if (this.dynamicTemplate) {
            DynamicLayoutTemplate template = this.adUnitStorage.getDynamicLayoutTemplate();
            if (template == null || !template.isValid()) {
                getTemplateLoader().startLoading(getTemplateLoadable(), this.templateLoaderCallback);
            }
        }
    }

    @Override // com.avocarrot.sdk.nativead.NativeAd
    public void destroy() {
        if (this.isCached) {
            clear();
        } else {
            super.destroy();
        }
        if (this.loader != null) {
            this.loader.release();
            this.loader = null;
        }
    }

    protected void loadMediationSuccess(@NonNull MediationResponse response) {
        this.videoAllowed = response.isNativeVideoAllowed();
        super.loadMediationSuccess(response);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @UiThread
    @NonNull
    public NativeMediationAdapter buildMediationAdapter(@NonNull MediationCommand mediationCommand) throws InvalidConfigurationException {
        NativeMediationAdapterListener listener = new NativeMediationAdapterListener(mediationCommand);
        return (NativeMediationAdapter) mediationCommand.buildMediationAdapter(new NativeMediationAdapterFactory(listener));
    }

    protected void notifyOnAdLoaded() {
        DynamicLayoutTemplate dynamicLayoutTemplate;
        if (!this.dynamicTemplate || ((dynamicLayoutTemplate = this.adUnitStorage.getDynamicLayoutTemplate()) != null && dynamicLayoutTemplate.hasLayout() && isReady())) {
            if (this.callback != null) {
                this.callback.onAdLoaded(this);
            }
            if (this.adapter != null) {
                this.adapterId = ((NativeMediationAdapter) this.adapter).getUniqueId();
            }
        }
    }

    protected void notifyOnAdFailed(@NonNull ResponseStatus responseStatus) {
        if (this.callback != null) {
            this.callback.onAdFailed(this, responseStatus);
        }
    }

    protected void notifyOnAdOpened() {
        if (this.callback != null) {
            this.callback.onAdOpened(this);
        }
    }

    protected void notifyOnAdClicked() {
        if (this.callback != null) {
            this.callback.onAdClicked(this);
        }
    }

    protected void notifyOnAdClosed() {
        if (this.callback != null) {
            this.callback.onAdClosed(this);
        }
    }

    @NonNull
    private Loader getTemplateLoader() {
        if (this.loader == null) {
            this.loader = new Loader("Avocarrot_Loader_DynamicTemplate");
        }
        return this.loader;
    }

    @NonNull
    private Loader.Loadable getTemplateLoadable() {
        if (this.loadable == null) {
            HandshakeCall handshakeCall = new HandshakeCall(this.adUnitId, this.availableAdapters, AdType.NATIVE, this.adUnitStorage, new HttpClient(true));
            this.loadable = new DynamicLayoutTemplateLoadable(this.context, this.adUnitId, this.adUnitStorage, handshakeCall, new HttpClient(false));
        }
        return this.loadable;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void notifyOnAdCompleted() {
        if (this.callback != null) {
            this.callback.onAdCompleted(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void callFailureWithInterruptLoadAd(@NonNull ResponseStatus responseStatus) {
        loadMediationFailure(responseStatus);
        if (this.newAdapter != null) {
            ((NativeMediationAdapter) this.newAdapter).interruptLoadAd();
        }
    }

    private void showFullscreenTemplate(@NonNull FullscreenNativeAdView fullscreenNativeAdView) {
        final Dialog dialog = new Dialog(this.context, android.R.style.Theme.Translucent.NoTitleBar.Fullscreen);
        dialog.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: com.avocarrot.sdk.nativead.NativeAdImpl.2
            @Override // android.content.DialogInterface.OnDismissListener
            public void onDismiss(@NonNull DialogInterface dialog2) {
                if (NativeAdImpl.this.adapter != null) {
                    ((NativeMediationAdapter) NativeAdImpl.this.adapter).onClose();
                }
            }
        });
        dialog.addContentView(fullscreenNativeAdView, new ViewGroup.LayoutParams(-1, -1));
        fullscreenNativeAdView.setCloseBtnListener(new View.OnClickListener() { // from class: com.avocarrot.sdk.nativead.NativeAdImpl.3
            @Override // android.view.View.OnClickListener
            public void onClick(@NonNull View v) {
                dialog.dismiss();
            }
        });
        dialog.show();
    }

    public void dump(@NonNull Printer pw, @NonNull String prefix) {
        pw.println(prefix + "NativeAd (" + toString() + ") {" + Integer.toHexString(System.identityHashCode(this)) + "}");
        if (this.adapter instanceof Dumpable) {
            this.adapter.dump(pw, prefix + "  ");
        }
    }

    @NonNull
    public String toString() {
        return "id:" + this.id + ", state:" + this.adState;
    }

    @RequiresPermission("android.permission.INTERNET")
    public void reloadAd() {
        loadAd();
    }

    @VisibleForTesting
    class NativeMediationAdapterFactory extends MediationAdapterFactory<NativeMediationAdapter> {

        @NonNull
        private final NativeMediationListener listener;

        private NativeMediationAdapterFactory(NativeMediationListener listener) {
            this.listener = listener;
        }

        @NonNull
        public NativeMediationAdapter build(@NonNull GetClientAdCommand command) throws InvalidConfigurationException {
            AdRequestData adRequestData = new AdRequestData.Builder().setUserProfile(UserDataStorage.getInstance().getUserData()).setBannerSize(BannerSize.BANNER_SIZE_INTERSTITIAL).setLocation(DeviceUtils.getLocation(NativeAdImpl.this.context.getApplicationContext())).setServerParameters(command.getAdNetworkSettings()).build();
            return NativeMediationAdapterRegistry.build(command.getAdNetworkId(), NativeAdImpl.this.context, adRequestData, NativeAdImpl.this.videoAllowed, this.listener, MediationLogger.LOGGER, NativeAdImpl.this.nativeAdConfig);
        }

        @NonNull
        public NativeMediationAdapter build(@NonNull ShowAdCommand command) throws InvalidConfigurationException {
            return new AvocarrotNativeAdapter(NativeAdImpl.this.context, command.getNativeData(), command.getCallbacks(), NativeAdImpl.this.videoAllowed, NativeAdImpl.this.phasedListener, this.listener, MediationLogger.LOGGER);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: com.avocarrot.sdk.mediation.InvalidConfigurationException */
        @NonNull
        public NativeMediationAdapter build(@NonNull GetServerAdCommand command) throws InvalidConfigurationException {
            String requestData = command.getRequestData();
            String mediationToken = command.getMediationToken();
            if (TextUtils.isEmpty(requestData) || TextUtils.isEmpty(mediationToken)) {
                throw new InvalidConfigurationException("Not all mandatory parameters are present");
            }
            GetAdCall getAdCall = new GetAdCall(NativeAdImpl.this.adUnitId, NativeMediationAdapterRegistry.getAvailableAdapters(), AdType.NATIVE, BannerSize.BANNER_SIZE_INTERSTITIAL, mediationToken, requestData, NativeAdImpl.this.adUnitStorage, new HttpClient());
            GetAdLoadable loadable = new GetAdLoadable(NativeAdImpl.this.context, getAdCall);
            return new ServerAdNativeMediationAdapter(NativeAdImpl.this.context, command, NativeAdImpl.this.videoAllowed, loadable, NativeAdImpl.this.phasedListener, this.listener, MediationLogger.LOGGER);
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    private final class NativeMediationAdapterListener extends BaseMediationAdapterListener<NativeMediationAdapter, NativeAdImpl> implements NativeMediationListener {
        private boolean isVideoCompleted;

        private NativeMediationAdapterListener(MediationCommand mediationCommand) {
            super(NativeAdImpl.this, mediationCommand);
        }

        protected void onBannerLoaded(@NonNull MediationCommand mediationCommand) {
            super.onBannerLoaded(mediationCommand);
            this.isVideoCompleted = false;
        }

        @Override // com.avocarrot.sdk.nativead.mediation.NativeMediationListener
        public final void onVideoComplete() {
            if (!isUnknownMediationCommand(this.mediationCommand)) {
                onVideoComplete(this.mediationCommand);
            }
        }

        @CallSuper
        final void onVideoComplete(@NonNull MediationCommand mediationCommand) {
            if (!this.isVideoCompleted) {
                this.isVideoCompleted = true;
                Logger.info(String.format("Ad video from [%s] network is completed: ", mediationCommand.getAdNetworkId()), new String[0]);
                String mediationToken = mediationCommand.getMediationToken();
                Logger.debug("With token: " + mediationToken, new String[0]);
                NativeAdImpl.UI_HANDLER.post(new Runnable() { // from class: com.avocarrot.sdk.nativead.NativeAdImpl.NativeMediationAdapterListener.1
                    @Override // java.lang.Runnable
                    public void run() {
                        NativeAdImpl.this.notifyOnAdCompleted();
                    }
                });
                new VideoReportApiRequest().withAdUnitId(NativeAdImpl.this.adUnitId).withAvailableAdapters(NativeAdImpl.this.availableAdapters).withBannerType(AdType.NATIVE).withAdNetworkId(mediationCommand.getAdNetworkId()).withMediationToken(mediationCommand.getMediationToken()).post(NativeAdImpl.this.context.getApplicationContext());
            }
        }
    }
}
