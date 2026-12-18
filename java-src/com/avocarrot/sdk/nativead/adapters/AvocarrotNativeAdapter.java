package com.avocarrot.sdk.nativead.adapters;

import android.content.Context;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.support.annotation.UiThread;
import android.support.annotation.VisibleForTesting;
import android.text.TextUtils;
import android.util.Printer;
import android.view.View;
import com.avocarrot.sdk.mediation.AdapterStatus;
import com.avocarrot.sdk.mediation.Dumpable;
import com.avocarrot.sdk.mediation.ImpressionOptions;
import com.avocarrot.sdk.mediation.InvalidConfigurationException;
import com.avocarrot.sdk.mediation.Latency;
import com.avocarrot.sdk.mediation.Latent;
import com.avocarrot.sdk.mediation.MediationLogger;
import com.avocarrot.sdk.mediation.ViewImpressionTracker;
import com.avocarrot.sdk.mediation.ViewImpressionTrackerManager;
import com.avocarrot.sdk.mediation.VisibilityChecker;
import com.avocarrot.sdk.nativead.NativeAdView;
import com.avocarrot.sdk.nativead.R;
import com.avocarrot.sdk.nativead.internal.listeners.CacheListener;
import com.avocarrot.sdk.nativead.internal.listeners.MediaListener;
import com.avocarrot.sdk.nativead.mediation.NativeAdVastCacheLoader;
import com.avocarrot.sdk.nativead.mediation.NativeAdVastLoader;
import com.avocarrot.sdk.nativead.mediation.NativeMediationAdapter;
import com.avocarrot.sdk.nativead.mediation.NativeMediationListener;
import com.avocarrot.sdk.nativead.mediation.PhasedLoadable;
import com.avocarrot.sdk.nativead.model.AdData;
import com.avocarrot.sdk.nativead.vast.NativeVastPlayerView;
import com.avocarrot.sdk.nativeassets.mediation.NativeAdResourceLoader;
import com.avocarrot.sdk.nativeassets.model.NativeAdData;
import com.avocarrot.sdk.network.parsers.Callbacks;
import com.avocarrot.sdk.vast.EventManager;
import com.avocarrot.sdk.vast.EventSubscriber;
import com.avocarrot.sdk.vast.VastMediaLoadingEventSubscriber;
import com.avocarrot.sdk.vast.domain.CacheStatus;
import com.avocarrot.sdk.vast.domain.VastMediaModel;
import com.avocarrot.sdk.vast.domain.VastModel;
import com.avocarrot.sdk.vast.player.VastPlayer;
import com.avocarrot.sdk.vast.player.tracking.EventTracker;
import java.io.IOException;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class AvocarrotNativeAdapter implements NativeMediationAdapter, ViewImpressionTracker.Listener, Dumpable, Latent, PhasedLoadable, PhasedLoadable.Listener, NativeAdResourceLoader.Listener, MediaListener, View.OnClickListener, CacheListener, NativeAdVastLoader.Listener {

    @Nullable
    private AdData adData;

    @NonNull
    private final Callbacks callbacks;

    @NonNull
    private final Context context;

    @NonNull
    private final ViewImpressionTrackerManager impressionTrackerManager;
    private boolean isDestroyed;

    @NonNull
    private final Latency.Builder latency;

    @NonNull
    private final MediaLayoutListenerManager mediaLayoutListenerManager;

    @Nullable
    private EventSubscriber mediaLoadingEventSubscriber;

    @NonNull
    private final NativeMediationListener mediationListener;

    @NonNull
    private final MediationLogger mediationLogger;

    @NonNull
    private final NativeAdData nativeAdData;

    @NonNull
    private final PhasedLoadable.Listener phasedListener;

    @NonNull
    private final NativeAdResourceLoader resourceLoader;

    @NonNull
    private final NativeAdVastCacheLoader vastCacheLoader;

    @NonNull
    private final NativeAdVastLoader vastLoader;
    private final boolean videoAllowed;
    private boolean videoAvailable;

    public AvocarrotNativeAdapter(@NonNull Context context, @Nullable NativeAdData nativeAdData, @NonNull Callbacks callbacks, boolean videoAllowed, @Nullable PhasedLoadable.Listener phasedListener, @NonNull NativeMediationListener mediationListener, @NonNull MediationLogger mediationLogger) throws InvalidConfigurationException {
        this(context, nativeAdData, callbacks, videoAllowed, new NativeAdResourceLoader(context), new NativeAdVastCacheLoader(context), new Latency.Builder(), phasedListener, mediationListener, mediationLogger);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.avocarrot.sdk.mediation.InvalidConfigurationException */
    @VisibleForTesting
    AvocarrotNativeAdapter(@NonNull Context context, @Nullable NativeAdData nativeAdData, @NonNull Callbacks callbacks, boolean videoAllowed, @NonNull NativeAdResourceLoader resourceLoader, @NonNull NativeAdVastCacheLoader vastCacheLoader, @NonNull Latency.Builder latency, @Nullable PhasedLoadable.Listener phasedListener, @NonNull NativeMediationListener mediationListener, @NonNull MediationLogger mediationLogger) throws InvalidConfigurationException {
        if (nativeAdData == null) {
            throw new InvalidConfigurationException("Received wrong data for server native controller");
        }
        this.videoAllowed = videoAllowed;
        this.context = context;
        this.mediationListener = mediationListener;
        this.mediationLogger = mediationLogger;
        this.phasedListener = phasedListener == null ? this : phasedListener;
        this.nativeAdData = nativeAdData;
        this.callbacks = callbacks;
        this.resourceLoader = resourceLoader;
        this.latency = latency;
        this.vastCacheLoader = vastCacheLoader;
        this.vastLoader = new NativeAdVastLoader(context);
        this.impressionTrackerManager = new ViewImpressionTrackerManager();
        this.mediaLayoutListenerManager = new MediaLayoutListenerManager();
    }

    @Nullable
    private static EventSubscriber buildVastMediaLoadingEventSubscriber(@NonNull VastMediaModel mediaModel, @NonNull VastMediaLoadingListener listener) {
        if (!mediaModel.isVastEventSubscriberRequired()) {
            return null;
        }
        VastMediaLoadingEventSubscriber subscriber = new VastMediaLoadingEventSubscriber(mediaModel.mediaUrl);
        subscriber.setListener(listener);
        return subscriber;
    }

    private static void clearFromMediaView(@NonNull NativeAdView nativeAdView) {
        MediaLayout mediaView = (MediaLayout) nativeAdView.findViewById(R.id.avo_nativead_media_view);
        if (mediaView != null) {
            mediaView.clear();
            mediaView.removeAllViews();
            nativeAdView.removeView(mediaView);
        }
    }

    @VisibleForTesting
    @Nullable
    EventSubscriber getMediaLoadingEventSubscriber() {
        return this.mediaLoadingEventSubscriber;
    }

    @UiThread
    public void onActivityResumed() {
    }

    @UiThread
    public void onActivityPaused() {
    }

    @UiThread
    public void onActivityDestroyed() {
        invalidateAd();
    }

    @UiThread
    public void loadAd() {
        loadAdResources(this.phasedListener);
    }

    public void interruptLoadAd() {
        if (!this.isDestroyed) {
            invalidateAd();
            this.mediationListener.onFailedToLoad(AdapterStatus.ERROR);
        }
    }

    public void invalidateAd() {
        this.isDestroyed = true;
        this.resourceLoader.release();
        EventManager.getInstance().unsubscribe(this.mediaLoadingEventSubscriber);
        clear();
    }

    public void recordImpression(@NonNull View view) {
        if (!this.isDestroyed) {
            this.mediationListener.onBannerShow(this.callbacks.impressionUrls);
        }
    }

    private void setClickEvent(@NonNull Collection<View> views) {
        for (View view : views) {
            view.setOnClickListener(this);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v) {
        if (!this.isDestroyed) {
            this.mediationListener.onBannerClicked(this.callbacks.clickUrls, this.callbacks.impressionUrls);
            this.nativeAdData.openDestinationUrl(this.context);
        }
    }

    public void dump(@NonNull Printer pw, @NonNull String prefix) {
        pw.println(prefix + "AvocarrotNativeAdapter (" + toString() + ") {" + Integer.toHexString(System.identityHashCode(this)) + "}");
        this.impressionTrackerManager.dump(pw, prefix);
    }

    @NonNull
    public String toString() {
        return super.toString() + "; isDestroyed:" + this.isDestroyed + "; isVideoAllowed:" + this.videoAllowed + "; isVideoAvailable:" + this.videoAvailable;
    }

    @Nullable
    public Latency getLatency() {
        return this.latency.build();
    }

    @Override // com.avocarrot.sdk.nativead.mediation.PhasedLoadable
    @UiThread
    public void loadAdResources(@NonNull PhasedLoadable.Listener listener) {
        if (!this.isDestroyed) {
            this.mediationListener.onStartLoad();
            this.latency.startCdnMeasure();
            this.resourceLoader.load(this.nativeAdData.adData, this);
        }
    }

    @Override // com.avocarrot.sdk.nativead.mediation.PhasedLoadable
    public void checkVideoAvailable(@NonNull PhasedLoadable.Listener phasedListener) {
        if (this.adData == null || this.adData.vastTag == null || TextUtils.isEmpty(this.adData.vastTag.xml)) {
            phasedListener.onVideoChecked(false, this);
        } else {
            this.vastLoader.load(this.adData, this);
        }
    }

    @Override // com.avocarrot.sdk.nativead.mediation.PhasedLoadable
    public void completeLoading() {
        if (!this.isDestroyed) {
            this.mediationListener.onBannerLoaded();
        }
    }

    @Override // com.avocarrot.sdk.nativead.mediation.PhasedLoadable
    public boolean isVideoAvailable() {
        return this.videoAvailable;
    }

    @Override // com.avocarrot.sdk.nativead.mediation.PhasedLoadable
    public void setVideoAvailable(boolean available) {
        VastMediaModel mediaModel = null;
        if (this.videoAllowed && available && this.adData != null) {
            mediaModel = this.adData.getMediaModel();
        }
        if (mediaModel != null) {
            this.videoAvailable = true;
            this.mediaLoadingEventSubscriber = buildVastMediaLoadingEventSubscriber(mediaModel, new VastMediaLoadingListener(this.adData, this));
            if (this.mediaLoadingEventSubscriber != null) {
                this.vastCacheLoader.load(mediaModel);
                EventManager.getInstance().subscribe(this.mediaLoadingEventSubscriber, VastMediaLoadingEventSubscriber.getEventActions());
                return;
            }
            return;
        }
        this.videoAvailable = false;
    }

    @Override // com.avocarrot.sdk.nativead.mediation.PhasedLoadable
    public boolean isVideoAllowed() {
        return this.videoAllowed;
    }

    public void onAllResourceLoaded(@NonNull NativeAdData.AdData newAdData) {
        this.latency.stopCdnMeasure();
        this.adData = new AdData.Builder(newAdData).build();
        this.phasedListener.onResourcesLoaded(this);
    }

    public void onFailedToLoad(@NonNull IOException e) {
        if (!this.isDestroyed) {
            this.latency.stopCdnMeasure();
            this.mediationLogger.error("[Avocarrot] failed to load images", e);
            this.mediationListener.onFailedToLoad(AdapterStatus.ERROR);
        }
    }

    @Override // com.avocarrot.sdk.nativead.internal.listeners.MediaListener
    public void onVideoStarted() {
        if (!this.isDestroyed) {
            this.mediationListener.onBannerShow(this.callbacks.impressionUrls);
        }
    }

    @Override // com.avocarrot.sdk.nativead.internal.listeners.MediaListener
    public void onVideoCompleted() {
        if (!this.isDestroyed) {
            this.mediationListener.onVideoComplete();
        }
    }

    @Override // com.avocarrot.sdk.nativead.mediation.PhasedLoadable.Listener
    public void onResourcesLoaded(@NonNull PhasedLoadable loadable) {
        if (!this.isDestroyed) {
            if (this.videoAllowed) {
                checkVideoAvailable(this);
            } else {
                this.mediationListener.onBannerLoaded();
            }
        }
    }

    @Override // com.avocarrot.sdk.nativead.mediation.PhasedLoadable.Listener
    public void onVideoChecked(boolean available, @NonNull PhasedLoadable loadable) {
        setVideoAvailable(available);
        completeLoading();
    }

    @Override // com.avocarrot.sdk.nativead.internal.listeners.CacheListener
    public void onCacheLoaded(@NonNull AdData newAdData) {
        this.adData = newAdData;
    }

    @Override // com.avocarrot.sdk.nativead.internal.listeners.CacheListener
    public void onCacheFailed(@NonNull AdData newAdData) {
        this.adData = newAdData;
        this.videoAvailable = false;
    }

    @Override // com.avocarrot.sdk.nativead.mediation.NativeAdVastLoader.Listener
    public void onVastLoaded(@NonNull AdData newAdData) {
        this.adData = newAdData;
        VastMediaModel mediaModel = this.adData.getMediaModel();
        if (mediaModel != null) {
            this.phasedListener.onVideoChecked(true, this);
        } else {
            this.phasedListener.onVideoChecked(false, this);
        }
    }

    @Override // com.avocarrot.sdk.nativead.mediation.NativeAdVastLoader.Listener
    public void onVastFailedToLoad(@NonNull IOException e) {
        this.phasedListener.onVideoChecked(false, this);
    }

    @Override // com.avocarrot.sdk.nativead.mediation.NativeMediationAdapter
    public int getUniqueId() {
        return 3;
    }

    @Override // com.avocarrot.sdk.nativead.mediation.NativeMediationAdapter
    @UiThread
    public void renderAdView(@NonNull NativeAdView nativeAdView, @NonNull VisibilityChecker visibilityChecker, @NonNull ImpressionOptions impressionOptions) {
        if (this.adData == null) {
            this.mediationLogger.error("[Avocarrot] nativeAd is not available for showing");
            return;
        }
        NativeAdData.AdData adData = this.adData.coreAdData;
        VastModel vastModel = this.adData.getVastModel();
        MediaLayout mediaView = null;
        clearFromMediaView(nativeAdView);
        boolean canShowVideo = (!this.videoAllowed || nativeAdView.getMediaContainerView() == null || vastModel == null) ? false : true;
        if (canShowVideo) {
            mediaView = new MediaLayout.Builder().setMediaListener(this).setVastPlayerView((NativeVastPlayerView.Builder) ((NativeVastPlayerView.Builder) ((NativeVastPlayerView.Builder) new NativeVastPlayerView.Builder().setVastPlayer(VastPlayer.buildDefault(this.context))).setTracker(EventTracker.buildDefault(vastModel))).setVastModel(vastModel)).build(nativeAdView.getContext());
            if (mediaView == null) {
                this.mediationLogger.error("[Avocarrot] nativeAd was unable to construct MediaLayout");
            } else {
                this.mediaLayoutListenerManager.add(mediaView, this);
                mediaView.setImage(adData.image != null ? adData.image.drawable : null, this);
            }
        }
        nativeAdView.renderAdData(adData, (View) null, mediaView);
        if (!this.impressionTrackerManager.add(nativeAdView, this, impressionOptions, visibilityChecker)) {
            this.mediationLogger.error("[Avocarrot] nativeAd was unable to track impression");
        }
        setClickEvent(nativeAdView.getClickableViews());
    }

    @Override // com.avocarrot.sdk.nativead.mediation.NativeMediationAdapter
    public void clear() {
        this.impressionTrackerManager.clear();
        this.mediaLayoutListenerManager.clear();
    }

    @Override // com.avocarrot.sdk.nativead.mediation.NativeMediationAdapter
    public void onClose() {
        if (!this.isDestroyed) {
            this.mediationListener.onBannerClose();
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    private static class VastMediaLoadingListener implements VastMediaLoadingEventSubscriber.Listener {

        @NonNull
        private final AdData adData;

        @NonNull
        private final CacheListener cacheListener;

        VastMediaLoadingListener(@NonNull AdData adData, @NonNull CacheListener cacheListener) {
            this.adData = adData;
            this.cacheListener = cacheListener;
        }

        public void onLoaded(@NonNull String requestUrl, @NonNull String cacheUrl) {
            this.cacheListener.onCacheLoaded(updateCacheStatus(new CacheStatus(CacheStatus.Status.LOADED, cacheUrl)));
        }

        public void onError(@NonNull String requestUrl, @Nullable String errorMessage) {
            this.cacheListener.onCacheFailed(updateCacheStatus(new CacheStatus(CacheStatus.Status.ERROR)));
        }

        /* JADX INFO: renamed from: com.avocarrot.sdk.nativead.adapters.AvocarrotNativeAdapter$VastMediaLoadingListener$1, reason: invalid class name */
        /* JADX INFO: loaded from: classes4.dex */
        class AnonymousClass1 implements NativeAdData.Setter<AdData.VastTag.Builder> {
            final /* synthetic */ CacheStatus val$cacheStatus;

            AnonymousClass1(CacheStatus cacheStatus) {
                this.val$cacheStatus = cacheStatus;
            }

            public AdData.VastTag.Builder set(@NonNull AdData.VastTag.Builder builder) {
                return builder.setVast(new VastModel.Setter<VastModel.Builder>() { // from class: com.avocarrot.sdk.nativead.adapters.AvocarrotNativeAdapter.VastMediaLoadingListener.1.1
                    public VastModel.Builder set(@NonNull VastModel.Builder builder2) {
                        return builder2.setVastMediaModel(new VastModel.Setter<VastMediaModel.Builder>() { // from class: com.avocarrot.sdk.nativead.adapters.AvocarrotNativeAdapter.VastMediaLoadingListener.1.1.1
                            public VastMediaModel.Builder set(@NonNull VastMediaModel.Builder builder3) {
                                return builder3.setCacheStatus(AnonymousClass1.this.val$cacheStatus);
                            }
                        });
                    }
                });
            }
        }

        @NonNull
        private AdData updateCacheStatus(@NonNull CacheStatus cacheStatus) {
            return this.adData.newBuilder().setVastTag(new AnonymousClass1(cacheStatus)).build();
        }
    }

    private static class MediaLayoutListenerManager {

        @VisibleForTesting
        @NonNull
        final Map<MediaLayout, MediaListener> mediaLayoutListenerMap;

        private MediaLayoutListenerManager() {
            this.mediaLayoutListenerMap = new HashMap();
        }

        public void add(@NonNull MediaLayout mediaLayout, @NonNull MediaListener listener) {
            this.mediaLayoutListenerMap.put(mediaLayout, listener);
        }

        public void clear() {
            for (MediaLayout mediaLayout : this.mediaLayoutListenerMap.keySet()) {
                mediaLayout.clear();
            }
            this.mediaLayoutListenerMap.clear();
        }
    }
}
