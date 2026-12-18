package com.mopub.nativeads;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.media.AudioManager;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.text.TextUtils;
import android.view.TextureView;
import android.view.View;
import com.mintegral.msdk.base.entity.CampaignEx;
import com.mopub.common.DataKeys;
import com.mopub.common.Preconditions;
import com.mopub.common.VisibleForTesting;
import com.mopub.common.event.BaseEvent;
import com.mopub.common.event.Event;
import com.mopub.common.event.EventDetails;
import com.mopub.common.event.MoPubEvents;
import com.mopub.common.logging.MoPubLog;
import com.mopub.common.util.Utils;
import com.mopub.mobileads.MraidVideoPlayerActivity;
import com.mopub.mobileads.VastManager;
import com.mopub.mobileads.VastTracker;
import com.mopub.mobileads.VastVideoConfig;
import com.mopub.mobileads.VideoViewabilityTracker;
import com.mopub.mobileads.factories.VastManagerFactory;
import com.mopub.network.TrackingRequest;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class MoPubCustomEventVideoNative extends CustomEventNative {
    @Override // com.mopub.nativeads.CustomEventNative
    protected void loadNativeAd(@NonNull Context context, @NonNull CustomEventNative.CustomEventNativeListener customEventNativeListener, @NonNull Map<String, Object> localExtras, @NonNull Map<String, String> serverExtras) {
        Object json = localExtras.get(DataKeys.JSON_BODY_KEY);
        if (!(json instanceof JSONObject)) {
            customEventNativeListener.onNativeAdFailed(NativeErrorCode.INVALID_RESPONSE);
            return;
        }
        Object eventDetailsObject = localExtras.get(DataKeys.EVENT_DETAILS);
        EventDetails eventDetails = eventDetailsObject instanceof EventDetails ? (EventDetails) eventDetailsObject : null;
        VideoResponseHeaders videoResponseHeaders = new VideoResponseHeaders(serverExtras);
        if (!videoResponseHeaders.hasValidHeaders()) {
            customEventNativeListener.onNativeAdFailed(NativeErrorCode.INVALID_RESPONSE);
            return;
        }
        Object clickTrackingUrlFromHeaderObject = localExtras.get(DataKeys.CLICK_TRACKING_URL_KEY);
        if (!(clickTrackingUrlFromHeaderObject instanceof String) || TextUtils.isEmpty((String) clickTrackingUrlFromHeaderObject)) {
            customEventNativeListener.onNativeAdFailed(NativeErrorCode.UNSPECIFIED);
            return;
        }
        String clickTrackingUrlFromHeader = (String) clickTrackingUrlFromHeaderObject;
        MoPubVideoNativeAd videoNativeAd = new MoPubVideoNativeAd(context, (JSONObject) json, customEventNativeListener, videoResponseHeaders, eventDetails, clickTrackingUrlFromHeader);
        try {
            videoNativeAd.loadAd();
        } catch (IllegalArgumentException e) {
            customEventNativeListener.onNativeAdFailed(NativeErrorCode.UNSPECIFIED);
        }
    }

    /* JADX INFO: loaded from: classes.dex */
    public static class MoPubVideoNativeAd extends VideoNativeAd implements VastManager.VastManagerListener, NativeVideoController.NativeVideoProgressRunnable.ProgressListener, AudioManager.OnAudioFocusChangeListener {
        static final String PRIVACY_INFORMATION_CLICKTHROUGH_URL = "https://www.mopub.com/optout/";

        @NonNull
        private final Context mContext;

        @NonNull
        private final CustomEventNative.CustomEventNativeListener mCustomEventNativeListener;
        private boolean mEnded;
        private boolean mError;

        @Nullable
        private final EventDetails mEventDetails;
        private final long mId;

        @NonNull
        private final JSONObject mJsonObject;
        private int mLatestVideoControllerState;
        private boolean mLatestVisibility;

        @Nullable
        private MediaLayout mMediaLayout;

        @NonNull
        private final String mMoPubClickTrackingUrl;
        private boolean mMuted;

        @Nullable
        private NativeVideoController mNativeVideoController;

        @NonNull
        private final NativeVideoControllerFactory mNativeVideoControllerFactory;
        private boolean mNeedsPrepare;
        private boolean mNeedsSeek;
        private boolean mPauseCanBeTracked;
        private boolean mResumeCanBeTracked;

        @Nullable
        private View mRootView;

        @NonNull
        private final VastManager mVastManager;

        @Nullable
        VastVideoConfig mVastVideoConfig;

        @NonNull
        private final VideoResponseHeaders mVideoResponseHeaders;

        @NonNull
        private VideoState mVideoState;

        @NonNull
        private final VisibilityTracker mVideoVisibleTracking;

        /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
        /* JADX INFO: loaded from: classes2.dex */
        static final class Parameter {
            private static final /* synthetic */ Parameter[] $VALUES = null;
            public static final Parameter CALL_TO_ACTION = null;
            public static final Parameter CLICK_DESTINATION = null;
            public static final Parameter CLICK_TRACKER = null;
            public static final Parameter FALLBACK = null;
            public static final Parameter ICON_URL = null;
            public static final Parameter IMAGE_URL = null;
            public static final Parameter IMPRESSION_TRACKER = null;
            public static final Parameter TEXT = null;
            public static final Parameter TITLE = null;
            public static final Parameter VAST_VIDEO = null;

            @NonNull
            @VisibleForTesting
            static final Set<String> requiredKeys = null;

            @NonNull
            final String mName;
            final boolean mRequired;

            static {
                Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/nativeads/MoPubCustomEventVideoNative$MoPubVideoNativeAd$Parameter;-><clinit>()V");
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.mopub", "Lcom/mopub/nativeads/MoPubCustomEventVideoNative$MoPubVideoNativeAd$Parameter;-><clinit>()V");
                safedk_MoPubCustomEventVideoNative$MoPubVideoNativeAd$Parameter_clinit_cedcf532a34f667a326773d82092b3b6();
                startTimeStats.stopMeasure("Lcom/mopub/nativeads/MoPubCustomEventVideoNative$MoPubVideoNativeAd$Parameter;-><clinit>()V");
            }

            public static Parameter valueOf(String name) {
                return (Parameter) Enum.valueOf(Parameter.class, name);
            }

            public static Parameter[] values() {
                return (Parameter[]) $VALUES.clone();
            }

            static void safedk_MoPubCustomEventVideoNative$MoPubVideoNativeAd$Parameter_clinit_cedcf532a34f667a326773d82092b3b6() {
                IMPRESSION_TRACKER = new Parameter("IMPRESSION_TRACKER", 0, "imptracker", true);
                CLICK_TRACKER = new Parameter("CLICK_TRACKER", 1, "clktracker", true);
                TITLE = new Parameter("TITLE", 2, "title", false);
                TEXT = new Parameter("TEXT", 3, "text", false);
                IMAGE_URL = new Parameter("IMAGE_URL", 4, "mainimage", false);
                ICON_URL = new Parameter("ICON_URL", 5, "iconimage", false);
                CLICK_DESTINATION = new Parameter("CLICK_DESTINATION", 6, "clk", false);
                FALLBACK = new Parameter("FALLBACK", 7, "fallback", false);
                CALL_TO_ACTION = new Parameter("CALL_TO_ACTION", 8, CampaignEx.JSON_KEY_CTA_TEXT, false);
                VAST_VIDEO = new Parameter("VAST_VIDEO", 9, "video", false);
                $VALUES = new Parameter[]{IMPRESSION_TRACKER, CLICK_TRACKER, TITLE, TEXT, IMAGE_URL, ICON_URL, CLICK_DESTINATION, FALLBACK, CALL_TO_ACTION, VAST_VIDEO};
                requiredKeys = new HashSet();
                for (Parameter parameter : values()) {
                    if (parameter.mRequired) {
                        requiredKeys.add(parameter.mName);
                    }
                }
            }

            private Parameter(@NonNull String str, int i, String name, boolean required) {
                super(str, i);
                Preconditions.checkNotNull(name);
                this.mName = name;
                this.mRequired = required;
            }

            @Nullable
            static Parameter from(@NonNull String name) {
                Preconditions.checkNotNull(name);
                for (Parameter parameter : values()) {
                    if (parameter.mName.equals(name)) {
                        return parameter;
                    }
                }
                return null;
            }
        }

        /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
        /* JADX INFO: loaded from: classes4.dex */
        public static final class VideoState {
            private static final /* synthetic */ VideoState[] $VALUES = null;
            public static final VideoState BUFFERING = null;
            public static final VideoState CREATED = null;
            public static final VideoState ENDED = null;
            public static final VideoState FAILED_LOAD = null;
            public static final VideoState LOADING = null;
            public static final VideoState PAUSED = null;
            public static final VideoState PLAYING = null;
            public static final VideoState PLAYING_MUTED = null;

            static {
                Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/nativeads/MoPubCustomEventVideoNative$MoPubVideoNativeAd$VideoState;-><clinit>()V");
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.mopub", "Lcom/mopub/nativeads/MoPubCustomEventVideoNative$MoPubVideoNativeAd$VideoState;-><clinit>()V");
                safedk_MoPubCustomEventVideoNative$MoPubVideoNativeAd$VideoState_clinit_458ef4f061988bf84ad0afbda514f41f();
                startTimeStats.stopMeasure("Lcom/mopub/nativeads/MoPubCustomEventVideoNative$MoPubVideoNativeAd$VideoState;-><clinit>()V");
            }

            private VideoState(String str, int i) {
                super(str, i);
            }

            public static VideoState valueOf(String name) {
                return (VideoState) Enum.valueOf(VideoState.class, name);
            }

            public static VideoState[] values() {
                return (VideoState[]) $VALUES.clone();
            }

            static void safedk_MoPubCustomEventVideoNative$MoPubVideoNativeAd$VideoState_clinit_458ef4f061988bf84ad0afbda514f41f() {
                CREATED = new VideoState("CREATED", 0);
                LOADING = new VideoState("LOADING", 1);
                BUFFERING = new VideoState("BUFFERING", 2);
                PAUSED = new VideoState("PAUSED", 3);
                PLAYING = new VideoState("PLAYING", 4);
                PLAYING_MUTED = new VideoState("PLAYING_MUTED", 5);
                ENDED = new VideoState("ENDED", 6);
                FAILED_LOAD = new VideoState("FAILED_LOAD", 7);
                $VALUES = new VideoState[]{CREATED, LOADING, BUFFERING, PAUSED, PLAYING, PLAYING_MUTED, ENDED, FAILED_LOAD};
            }
        }

        public MoPubVideoNativeAd(@NonNull Context context, @NonNull JSONObject jsonObject, @NonNull CustomEventNative.CustomEventNativeListener customEventNativeListener, @NonNull VideoResponseHeaders videoResponseHeaders, @Nullable EventDetails eventDetails, @NonNull String clickTrackingUrl) {
            this(context, jsonObject, customEventNativeListener, videoResponseHeaders, new VisibilityTracker(context), new NativeVideoControllerFactory(), eventDetails, clickTrackingUrl, VastManagerFactory.create(context.getApplicationContext(), false));
        }

        @VisibleForTesting
        MoPubVideoNativeAd(@NonNull Context context, @NonNull JSONObject jsonObject, @NonNull CustomEventNative.CustomEventNativeListener customEventNativeListener, @NonNull VideoResponseHeaders videoResponseHeaders, @NonNull VisibilityTracker visibilityTracker, @NonNull NativeVideoControllerFactory nativeVideoControllerFactory, @Nullable EventDetails eventDetails, @NonNull String clickTrackingUrl, @NonNull VastManager vastManager) {
            this.mPauseCanBeTracked = false;
            this.mResumeCanBeTracked = false;
            Preconditions.checkNotNull(context);
            Preconditions.checkNotNull(jsonObject);
            Preconditions.checkNotNull(customEventNativeListener);
            Preconditions.checkNotNull(videoResponseHeaders);
            Preconditions.checkNotNull(visibilityTracker);
            Preconditions.checkNotNull(nativeVideoControllerFactory);
            Preconditions.checkNotNull(clickTrackingUrl);
            Preconditions.checkNotNull(vastManager);
            this.mContext = context.getApplicationContext();
            this.mJsonObject = jsonObject;
            this.mCustomEventNativeListener = customEventNativeListener;
            this.mVideoResponseHeaders = videoResponseHeaders;
            this.mNativeVideoControllerFactory = nativeVideoControllerFactory;
            this.mMoPubClickTrackingUrl = clickTrackingUrl;
            this.mEventDetails = eventDetails;
            this.mId = Utils.generateUniqueId();
            this.mNeedsSeek = true;
            this.mVideoState = VideoState.CREATED;
            this.mNeedsPrepare = true;
            this.mLatestVideoControllerState = 1;
            this.mMuted = true;
            this.mVideoVisibleTracking = visibilityTracker;
            this.mVideoVisibleTracking.setVisibilityTrackerListener(new VisibilityTracker.VisibilityTrackerListener() { // from class: com.mopub.nativeads.MoPubCustomEventVideoNative.MoPubVideoNativeAd.1
                @Override // com.mopub.nativeads.VisibilityTracker.VisibilityTrackerListener
                public void onVisibilityChanged(List<View> visibleViews, List<View> invisibleViews) {
                    if (!visibleViews.isEmpty() && !MoPubVideoNativeAd.this.mLatestVisibility) {
                        MoPubVideoNativeAd.this.mLatestVisibility = true;
                        MoPubVideoNativeAd.this.maybeChangeState();
                    } else if (!invisibleViews.isEmpty() && MoPubVideoNativeAd.this.mLatestVisibility) {
                        MoPubVideoNativeAd.this.mLatestVisibility = false;
                        MoPubVideoNativeAd.this.maybeChangeState();
                    }
                }
            });
            this.mVastManager = vastManager;
        }

        void loadAd() throws IllegalArgumentException {
            if (!containsRequiredKeys(this.mJsonObject)) {
                throw new IllegalArgumentException("JSONObject did not contain required keys.");
            }
            Iterator<String> keys = this.mJsonObject.keys();
            while (keys.hasNext()) {
                String key = keys.next();
                Parameter parameter = Parameter.from(key);
                if (parameter != null) {
                    try {
                        addInstanceVariable(parameter, this.mJsonObject.opt(key));
                    } catch (ClassCastException e) {
                        throw new IllegalArgumentException("JSONObject key (" + key + ") contained unexpected value.");
                    }
                } else {
                    addExtra(key, this.mJsonObject.opt(key));
                }
            }
            setPrivacyInformationIconClickThroughUrl(PRIVACY_INFORMATION_CLICKTHROUGH_URL);
            NativeImageHelper.preCacheImages(this.mContext, getAllImageUrls(), new NativeImageHelper.ImageListener() { // from class: com.mopub.nativeads.MoPubCustomEventVideoNative.MoPubVideoNativeAd.2
                @Override // com.mopub.nativeads.NativeImageHelper.ImageListener
                public void onImagesCached() {
                    MoPubVideoNativeAd.this.mVastManager.prepareVastVideoConfiguration(MoPubVideoNativeAd.this.getVastVideo(), MoPubVideoNativeAd.this, MoPubVideoNativeAd.this.mEventDetails == null ? null : MoPubVideoNativeAd.this.mEventDetails.getDspCreativeId(), MoPubVideoNativeAd.this.mContext);
                }

                @Override // com.mopub.nativeads.NativeImageHelper.ImageListener
                public void onImagesFailedToCache(NativeErrorCode errorCode) {
                    MoPubVideoNativeAd.this.mCustomEventNativeListener.onNativeAdFailed(errorCode);
                }
            });
        }

        @Override // com.mopub.mobileads.VastManager.VastManagerListener
        public void onVastVideoConfigurationPrepared(@Nullable VastVideoConfig vastVideoConfig) {
            if (vastVideoConfig == null) {
                this.mCustomEventNativeListener.onNativeAdFailed(NativeErrorCode.INVALID_RESPONSE);
                return;
            }
            List<NativeVideoController.VisibilityTrackingEvent> visibilityTrackingEvents = new ArrayList<>();
            NativeVideoController.VisibilityTrackingEvent visibilityTrackingEvent = new NativeVideoController.VisibilityTrackingEvent();
            visibilityTrackingEvent.strategy = new HeaderVisibilityStrategy(this);
            visibilityTrackingEvent.minimumPercentageVisible = this.mVideoResponseHeaders.getImpressionMinVisiblePercent();
            visibilityTrackingEvent.totalRequiredPlayTimeMs = this.mVideoResponseHeaders.getImpressionVisibleMs();
            visibilityTrackingEvents.add(visibilityTrackingEvent);
            for (VastTracker vastTracker : vastVideoConfig.getImpressionTrackers()) {
                NativeVideoController.VisibilityTrackingEvent vastImpressionTrackingEvent = new NativeVideoController.VisibilityTrackingEvent();
                vastImpressionTrackingEvent.strategy = new PayloadVisibilityStrategy(this.mContext, vastTracker.getTrackingUrl());
                vastImpressionTrackingEvent.minimumPercentageVisible = this.mVideoResponseHeaders.getImpressionMinVisiblePercent();
                vastImpressionTrackingEvent.totalRequiredPlayTimeMs = this.mVideoResponseHeaders.getImpressionVisibleMs();
                visibilityTrackingEvents.add(vastImpressionTrackingEvent);
            }
            this.mVastVideoConfig = vastVideoConfig;
            VideoViewabilityTracker vastVideoViewabilityTracker = this.mVastVideoConfig.getVideoViewabilityTracker();
            if (vastVideoViewabilityTracker != null) {
                NativeVideoController.VisibilityTrackingEvent vastVisibilityTrackingEvent = new NativeVideoController.VisibilityTrackingEvent();
                vastVisibilityTrackingEvent.strategy = new PayloadVisibilityStrategy(this.mContext, vastVideoViewabilityTracker.getTrackingUrl());
                vastVisibilityTrackingEvent.minimumPercentageVisible = vastVideoViewabilityTracker.getPercentViewable();
                vastVisibilityTrackingEvent.totalRequiredPlayTimeMs = vastVideoViewabilityTracker.getViewablePlaytimeMS();
                visibilityTrackingEvents.add(vastVisibilityTrackingEvent);
            }
            Set<String> clickTrackers = new HashSet<>();
            clickTrackers.add(this.mMoPubClickTrackingUrl);
            clickTrackers.addAll(getClickTrackers());
            ArrayList<VastTracker> vastClickTrackers = new ArrayList<>();
            for (String clickTrackingUrl : clickTrackers) {
                vastClickTrackers.add(new VastTracker(clickTrackingUrl, false));
            }
            this.mVastVideoConfig.addClickTrackers(vastClickTrackers);
            this.mVastVideoConfig.setClickThroughUrl(getClickDestinationUrl());
            this.mNativeVideoController = this.mNativeVideoControllerFactory.createForId(this.mId, this.mContext, visibilityTrackingEvents, this.mVastVideoConfig, this.mEventDetails);
            this.mCustomEventNativeListener.onNativeAdLoaded(this);
            JSONObject videoTrackers = this.mVideoResponseHeaders.getVideoTrackers();
            if (videoTrackers != null) {
                this.mVastVideoConfig.addVideoTrackers(videoTrackers);
            }
        }

        private boolean containsRequiredKeys(@NonNull JSONObject jsonObject) {
            Preconditions.checkNotNull(jsonObject);
            Set<String> keys = new HashSet<>();
            Iterator<String> jsonKeys = jsonObject.keys();
            while (jsonKeys.hasNext()) {
                keys.add(jsonKeys.next());
            }
            return keys.containsAll(Parameter.requiredKeys);
        }

        private void addInstanceVariable(@NonNull Parameter key, @Nullable Object value) throws ClassCastException {
            Preconditions.checkNotNull(key);
            Preconditions.checkNotNull(value);
            try {
                switch (AnonymousClass1.$SwitchMap$com$mopub$nativeads$MoPubCustomEventVideoNative$MoPubVideoNativeAd$Parameter[key.ordinal()]) {
                    case 1:
                        addImpressionTrackers(value);
                        break;
                    case 2:
                        setTitle((String) value);
                        break;
                    case 3:
                        setText((String) value);
                        break;
                    case 4:
                        setMainImageUrl((String) value);
                        break;
                    case 5:
                        setIconImageUrl((String) value);
                        break;
                    case 6:
                        setClickDestinationUrl((String) value);
                        break;
                    case 7:
                        parseClickTrackers(value);
                        break;
                    case 8:
                        setCallToAction((String) value);
                        break;
                    case 9:
                        setVastVideo((String) value);
                        break;
                    default:
                        MoPubLog.d("Unable to add JSON key to internal mapping: " + key.mName);
                        break;
                }
            } catch (ClassCastException e) {
                if (!key.mRequired) {
                    MoPubLog.d("Ignoring class cast exception for optional key: " + key.mName);
                    return;
                }
                throw e;
            }
        }

        private void parseClickTrackers(@NonNull Object clickTrackers) {
            if (clickTrackers instanceof JSONArray) {
                addClickTrackers(clickTrackers);
            } else {
                addClickTracker((String) clickTrackers);
            }
        }

        @Override // com.mopub.nativeads.VideoNativeAd
        public void render(@NonNull MediaLayout mediaLayout) {
            Preconditions.checkNotNull(mediaLayout);
            this.mVideoVisibleTracking.addView(this.mRootView, mediaLayout, this.mVideoResponseHeaders.getPlayVisiblePercent(), this.mVideoResponseHeaders.getPauseVisiblePercent());
            this.mMediaLayout = mediaLayout;
            this.mMediaLayout.initForVideo();
            this.mMediaLayout.setSurfaceTextureListener(new TextureView.SurfaceTextureListener() { // from class: com.mopub.nativeads.MoPubCustomEventVideoNative.MoPubVideoNativeAd.3
                @Override // android.view.TextureView.SurfaceTextureListener
                public void onSurfaceTextureAvailable(SurfaceTexture surface, int width, int height) {
                    MoPubVideoNativeAd.this.mNativeVideoController.setListener(MoPubVideoNativeAd.this);
                    MoPubVideoNativeAd.this.mNativeVideoController.setOnAudioFocusChangeListener(MoPubVideoNativeAd.this);
                    MoPubVideoNativeAd.this.mNativeVideoController.setProgressListener(MoPubVideoNativeAd.this);
                    MoPubVideoNativeAd.this.mNativeVideoController.setTextureView(MoPubVideoNativeAd.this.mMediaLayout.getTextureView());
                    MoPubVideoNativeAd.this.mMediaLayout.resetProgress();
                    long duration = MoPubVideoNativeAd.this.mNativeVideoController.getDuration();
                    long currentPosition = MoPubVideoNativeAd.this.mNativeVideoController.getCurrentPosition();
                    if (MoPubVideoNativeAd.this.mLatestVideoControllerState == 5 || (duration > 0 && duration - currentPosition < 750)) {
                        MoPubVideoNativeAd.this.mEnded = true;
                    }
                    if (MoPubVideoNativeAd.this.mNeedsPrepare) {
                        MoPubVideoNativeAd.this.mNeedsPrepare = false;
                        MoPubVideoNativeAd.this.mNativeVideoController.prepare(MoPubVideoNativeAd.this);
                    }
                    MoPubVideoNativeAd.this.mNeedsSeek = true;
                    MoPubVideoNativeAd.this.maybeChangeState();
                }

                @Override // android.view.TextureView.SurfaceTextureListener
                public void onSurfaceTextureSizeChanged(SurfaceTexture surface, int width, int height) {
                }

                @Override // android.view.TextureView.SurfaceTextureListener
                public boolean onSurfaceTextureDestroyed(SurfaceTexture surface) {
                    MoPubVideoNativeAd.this.mNeedsPrepare = true;
                    MoPubVideoNativeAd.this.mNativeVideoController.release(MoPubVideoNativeAd.this);
                    MoPubVideoNativeAd.this.applyState(VideoState.PAUSED);
                    return true;
                }

                @Override // android.view.TextureView.SurfaceTextureListener
                public void onSurfaceTextureUpdated(SurfaceTexture surface) {
                }
            });
            this.mMediaLayout.setPlayButtonClickListener(new View.OnClickListener() { // from class: com.mopub.nativeads.MoPubCustomEventVideoNative.MoPubVideoNativeAd.4
                @Override // android.view.View.OnClickListener
                public void onClick(View v) {
                    MoPubVideoNativeAd.this.mMediaLayout.resetProgress();
                    MoPubVideoNativeAd.this.mNativeVideoController.seekTo(0L);
                    MoPubVideoNativeAd.this.mEnded = false;
                    MoPubVideoNativeAd.this.mNeedsSeek = false;
                }
            });
            this.mMediaLayout.setMuteControlClickListener(new View.OnClickListener() { // from class: com.mopub.nativeads.MoPubCustomEventVideoNative.MoPubVideoNativeAd.5
                @Override // android.view.View.OnClickListener
                public void onClick(View v) {
                    MoPubVideoNativeAd.this.mMuted = !MoPubVideoNativeAd.this.mMuted;
                    MoPubVideoNativeAd.this.maybeChangeState();
                }
            });
            this.mMediaLayout.setOnClickListener(new View.OnClickListener() { // from class: com.mopub.nativeads.MoPubCustomEventVideoNative.MoPubVideoNativeAd.6
                @Override // android.view.View.OnClickListener
                public void onClick(View v) {
                    MoPubVideoNativeAd.this.prepareToLeaveView();
                    MoPubVideoNativeAd.this.mNativeVideoController.triggerImpressionTrackers();
                    MraidVideoPlayerActivity.startNativeVideo(MoPubVideoNativeAd.this.mContext, MoPubVideoNativeAd.this.mId, MoPubVideoNativeAd.this.mVastVideoConfig);
                }
            });
            if (this.mNativeVideoController.getPlaybackState() == 6) {
                this.mNativeVideoController.prepare(this);
            }
            applyState(VideoState.PAUSED);
        }

        @Override // com.mopub.nativeads.VideoNativeAd, com.mopub.nativeads.BaseNativeAd
        public void prepare(@NonNull View view) {
            Preconditions.checkNotNull(view);
            this.mRootView = view;
            this.mRootView.setOnClickListener(new View.OnClickListener() { // from class: com.mopub.nativeads.MoPubCustomEventVideoNative.MoPubVideoNativeAd.7
                @Override // android.view.View.OnClickListener
                public void onClick(View v) {
                    MoPubVideoNativeAd.this.prepareToLeaveView();
                    MoPubVideoNativeAd.this.mNativeVideoController.triggerImpressionTrackers();
                    MoPubVideoNativeAd.this.mNativeVideoController.handleCtaClick(MoPubVideoNativeAd.this.mContext);
                }
            });
        }

        @Override // com.mopub.nativeads.VideoNativeAd, com.mopub.nativeads.BaseNativeAd
        public void clear(@NonNull View view) {
            Preconditions.checkNotNull(view);
            this.mNativeVideoController.clear();
            cleanUpMediaLayout();
        }

        @Override // com.mopub.nativeads.VideoNativeAd, com.mopub.nativeads.BaseNativeAd
        public void destroy() {
            cleanUpMediaLayout();
            this.mNativeVideoController.setPlayWhenReady(false);
            this.mNativeVideoController.release(this);
            NativeVideoController.remove(this.mId);
            this.mVideoVisibleTracking.destroy();
        }

        @Override // com.mopub.nativeads.NativeVideoController.Listener
        public void onStateChanged(boolean playWhenReady, int playbackState) {
            this.mLatestVideoControllerState = playbackState;
            maybeChangeState();
        }

        @Override // com.mopub.nativeads.NativeVideoController.Listener
        public void onError(Exception e) {
            MoPubLog.w("Error playing back video.", e);
            this.mError = true;
            maybeChangeState();
        }

        @Override // com.mopub.nativeads.NativeVideoController.NativeVideoProgressRunnable.ProgressListener
        public void updateProgress(int progressTenthPercent) {
            this.mMediaLayout.updateProgress(progressTenthPercent);
        }

        @Override // android.media.AudioManager.OnAudioFocusChangeListener
        public void onAudioFocusChange(int focusChange) {
            if (focusChange == -1 || focusChange == -2) {
                this.mMuted = true;
                maybeChangeState();
            } else if (focusChange == -3) {
                this.mNativeVideoController.setAudioVolume(0.3f);
            } else if (focusChange == 1) {
                this.mNativeVideoController.setAudioVolume(1.0f);
                maybeChangeState();
            }
        }

        private void cleanUpMediaLayout() {
            if (this.mMediaLayout != null) {
                this.mMediaLayout.setMode(MediaLayout.Mode.IMAGE);
                this.mMediaLayout.setSurfaceTextureListener(null);
                this.mMediaLayout.setPlayButtonClickListener(null);
                this.mMediaLayout.setMuteControlClickListener(null);
                this.mMediaLayout.setOnClickListener(null);
                this.mVideoVisibleTracking.removeView(this.mMediaLayout);
                this.mMediaLayout = null;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void prepareToLeaveView() {
            this.mNeedsSeek = true;
            this.mNeedsPrepare = true;
            this.mNativeVideoController.setListener(null);
            this.mNativeVideoController.setOnAudioFocusChangeListener(null);
            this.mNativeVideoController.setProgressListener(null);
            this.mNativeVideoController.clear();
            applyState(VideoState.PAUSED, true);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void maybeChangeState() {
            VideoState newState = this.mVideoState;
            if (this.mError) {
                newState = VideoState.FAILED_LOAD;
            } else if (this.mEnded) {
                newState = VideoState.ENDED;
            } else if (this.mLatestVideoControllerState == 2 || this.mLatestVideoControllerState == 1) {
                newState = VideoState.LOADING;
            } else if (this.mLatestVideoControllerState == 3) {
                newState = VideoState.BUFFERING;
            } else if (this.mLatestVideoControllerState == 5) {
                this.mEnded = true;
                newState = VideoState.ENDED;
            } else if (this.mLatestVideoControllerState == 4) {
                if (this.mLatestVisibility) {
                    newState = this.mMuted ? VideoState.PLAYING_MUTED : VideoState.PLAYING;
                } else {
                    newState = VideoState.PAUSED;
                }
            }
            applyState(newState);
        }

        @VisibleForTesting
        void applyState(@NonNull VideoState videoState) {
            applyState(videoState, false);
        }

        @VisibleForTesting
        void applyState(@NonNull VideoState videoState, boolean transitionToFullScreen) {
            Preconditions.checkNotNull(videoState);
            if (this.mVastVideoConfig != null && this.mNativeVideoController != null && this.mMediaLayout != null && this.mVideoState != videoState) {
                VideoState previousState = this.mVideoState;
                this.mVideoState = videoState;
                switch (AnonymousClass1.$SwitchMap$com$mopub$nativeads$MoPubCustomEventVideoNative$MoPubVideoNativeAd$VideoState[videoState.ordinal()]) {
                    case 1:
                        this.mVastVideoConfig.handleError(this.mContext, null, 0);
                        this.mNativeVideoController.setAppAudioEnabled(false);
                        this.mMediaLayout.setMode(MediaLayout.Mode.IMAGE);
                        if (previousState != VideoState.PLAYING && previousState != VideoState.PLAYING_MUTED) {
                            MoPubEvents.log(Event.createEventFromDetails(BaseEvent.Name.ERROR_FAILED_TO_PLAY, BaseEvent.Category.NATIVE_VIDEO, BaseEvent.SamplingRate.NATIVE_VIDEO, this.mEventDetails));
                            break;
                        }
                        break;
                    case 2:
                    case 3:
                        this.mNativeVideoController.setPlayWhenReady(true);
                        this.mMediaLayout.setMode(MediaLayout.Mode.LOADING);
                        break;
                    case 4:
                        this.mNativeVideoController.setPlayWhenReady(true);
                        this.mMediaLayout.setMode(MediaLayout.Mode.BUFFERING);
                        break;
                    case 5:
                        if (transitionToFullScreen) {
                            this.mResumeCanBeTracked = false;
                        }
                        if (!transitionToFullScreen) {
                            this.mNativeVideoController.setAppAudioEnabled(false);
                            if (this.mPauseCanBeTracked) {
                                TrackingRequest.makeVastTrackingHttpRequest(this.mVastVideoConfig.getPauseTrackers(), null, Integer.valueOf((int) this.mNativeVideoController.getCurrentPosition()), null, this.mContext);
                                this.mPauseCanBeTracked = false;
                                this.mResumeCanBeTracked = true;
                            }
                        }
                        this.mNativeVideoController.setPlayWhenReady(false);
                        this.mMediaLayout.setMode(MediaLayout.Mode.PAUSED);
                        break;
                    case 6:
                        handleResumeTrackersAndSeek(previousState);
                        this.mNativeVideoController.setPlayWhenReady(true);
                        this.mNativeVideoController.setAudioEnabled(true);
                        this.mNativeVideoController.setAppAudioEnabled(true);
                        this.mMediaLayout.setMode(MediaLayout.Mode.PLAYING);
                        this.mMediaLayout.setMuteState(MediaLayout.MuteState.UNMUTED);
                        break;
                    case 7:
                        handleResumeTrackersAndSeek(previousState);
                        this.mNativeVideoController.setPlayWhenReady(true);
                        this.mNativeVideoController.setAudioEnabled(false);
                        this.mNativeVideoController.setAppAudioEnabled(false);
                        this.mMediaLayout.setMode(MediaLayout.Mode.PLAYING);
                        this.mMediaLayout.setMuteState(MediaLayout.MuteState.MUTED);
                        break;
                    case 8:
                        if (this.mNativeVideoController.hasFinalFrame()) {
                            this.mMediaLayout.setMainImageDrawable(this.mNativeVideoController.getFinalFrame());
                        }
                        this.mPauseCanBeTracked = false;
                        this.mResumeCanBeTracked = false;
                        this.mVastVideoConfig.handleComplete(this.mContext, 0);
                        this.mNativeVideoController.setAppAudioEnabled(false);
                        this.mMediaLayout.setMode(MediaLayout.Mode.FINISHED);
                        this.mMediaLayout.updateProgress(1000);
                        break;
                }
            }
        }

        private void handleResumeTrackersAndSeek(VideoState previousState) {
            if (this.mResumeCanBeTracked && previousState != VideoState.PLAYING && previousState != VideoState.PLAYING_MUTED) {
                TrackingRequest.makeVastTrackingHttpRequest(this.mVastVideoConfig.getResumeTrackers(), null, Integer.valueOf((int) this.mNativeVideoController.getCurrentPosition()), null, this.mContext);
                this.mResumeCanBeTracked = false;
            }
            this.mPauseCanBeTracked = true;
            if (this.mNeedsSeek) {
                this.mNeedsSeek = false;
                this.mNativeVideoController.seekTo(this.mNativeVideoController.getCurrentPosition());
            }
        }

        private boolean isImageKey(@Nullable String name) {
            return name != null && name.toLowerCase(Locale.US).endsWith("image");
        }

        @NonNull
        private List<String> getExtrasImageUrls() {
            List<String> extrasBitmapUrls = new ArrayList<>(getExtras().size());
            for (Map.Entry<String, Object> entry : getExtras().entrySet()) {
                if (isImageKey(entry.getKey()) && (entry.getValue() instanceof String)) {
                    extrasBitmapUrls.add((String) entry.getValue());
                }
            }
            return extrasBitmapUrls;
        }

        @NonNull
        private List<String> getAllImageUrls() {
            List<String> imageUrls = new ArrayList<>();
            if (getMainImageUrl() != null) {
                imageUrls.add(getMainImageUrl());
            }
            if (getIconImageUrl() != null) {
                imageUrls.add(getIconImageUrl());
            }
            imageUrls.addAll(getExtrasImageUrls());
            return imageUrls;
        }

        @VisibleForTesting
        @Deprecated
        boolean needsPrepare() {
            return this.mNeedsPrepare;
        }

        @VisibleForTesting
        @Deprecated
        boolean hasEnded() {
            return this.mEnded;
        }

        @VisibleForTesting
        @Deprecated
        boolean needsSeek() {
            return this.mNeedsSeek;
        }

        @VisibleForTesting
        @Deprecated
        boolean isMuted() {
            return this.mMuted;
        }

        @VisibleForTesting
        @Deprecated
        long getId() {
            return this.mId;
        }

        @VisibleForTesting
        @Deprecated
        VideoState getVideoState() {
            return this.mVideoState;
        }

        @VisibleForTesting
        @Deprecated
        void setLatestVisibility(boolean latestVisibility) {
            this.mLatestVisibility = latestVisibility;
        }

        @VisibleForTesting
        @Deprecated
        void setMuted(boolean muted) {
            this.mMuted = muted;
        }

        @VisibleForTesting
        @Deprecated
        MediaLayout getMediaLayout() {
            return this.mMediaLayout;
        }
    }

    /* JADX INFO: renamed from: com.mopub.nativeads.MoPubCustomEventVideoNative$1, reason: invalid class name */
    /* JADX INFO: loaded from: classes3.dex */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$mopub$nativeads$MoPubCustomEventVideoNative$MoPubVideoNativeAd$Parameter = null;
        static final /* synthetic */ int[] $SwitchMap$com$mopub$nativeads$MoPubCustomEventVideoNative$MoPubVideoNativeAd$VideoState = null;

        static {
            Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/nativeads/MoPubCustomEventVideoNative$1;-><clinit>()V");
            if (DexBridge.isSDKEnabled("com.mopub")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.mopub", "Lcom/mopub/nativeads/MoPubCustomEventVideoNative$1;-><clinit>()V");
                safedk_MoPubCustomEventVideoNative$1_clinit_8fb5f302b70c61d311fb9da45e39ccea();
                startTimeStats.stopMeasure("Lcom/mopub/nativeads/MoPubCustomEventVideoNative$1;-><clinit>()V");
            }
        }

        static void safedk_MoPubCustomEventVideoNative$1_clinit_8fb5f302b70c61d311fb9da45e39ccea() {
            $SwitchMap$com$mopub$nativeads$MoPubCustomEventVideoNative$MoPubVideoNativeAd$VideoState = new int[MoPubVideoNativeAd.VideoState.values().length];
            try {
                $SwitchMap$com$mopub$nativeads$MoPubCustomEventVideoNative$MoPubVideoNativeAd$VideoState[MoPubVideoNativeAd.VideoState.FAILED_LOAD.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                $SwitchMap$com$mopub$nativeads$MoPubCustomEventVideoNative$MoPubVideoNativeAd$VideoState[MoPubVideoNativeAd.VideoState.CREATED.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                $SwitchMap$com$mopub$nativeads$MoPubCustomEventVideoNative$MoPubVideoNativeAd$VideoState[MoPubVideoNativeAd.VideoState.LOADING.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            try {
                $SwitchMap$com$mopub$nativeads$MoPubCustomEventVideoNative$MoPubVideoNativeAd$VideoState[MoPubVideoNativeAd.VideoState.BUFFERING.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
            }
            try {
                $SwitchMap$com$mopub$nativeads$MoPubCustomEventVideoNative$MoPubVideoNativeAd$VideoState[MoPubVideoNativeAd.VideoState.PAUSED.ordinal()] = 5;
            } catch (NoSuchFieldError e5) {
            }
            try {
                $SwitchMap$com$mopub$nativeads$MoPubCustomEventVideoNative$MoPubVideoNativeAd$VideoState[MoPubVideoNativeAd.VideoState.PLAYING.ordinal()] = 6;
            } catch (NoSuchFieldError e6) {
            }
            try {
                $SwitchMap$com$mopub$nativeads$MoPubCustomEventVideoNative$MoPubVideoNativeAd$VideoState[MoPubVideoNativeAd.VideoState.PLAYING_MUTED.ordinal()] = 7;
            } catch (NoSuchFieldError e7) {
            }
            try {
                $SwitchMap$com$mopub$nativeads$MoPubCustomEventVideoNative$MoPubVideoNativeAd$VideoState[MoPubVideoNativeAd.VideoState.ENDED.ordinal()] = 8;
            } catch (NoSuchFieldError e8) {
            }
            $SwitchMap$com$mopub$nativeads$MoPubCustomEventVideoNative$MoPubVideoNativeAd$Parameter = new int[MoPubVideoNativeAd.Parameter.values().length];
            try {
                $SwitchMap$com$mopub$nativeads$MoPubCustomEventVideoNative$MoPubVideoNativeAd$Parameter[MoPubVideoNativeAd.Parameter.IMPRESSION_TRACKER.ordinal()] = 1;
            } catch (NoSuchFieldError e9) {
            }
            try {
                $SwitchMap$com$mopub$nativeads$MoPubCustomEventVideoNative$MoPubVideoNativeAd$Parameter[MoPubVideoNativeAd.Parameter.TITLE.ordinal()] = 2;
            } catch (NoSuchFieldError e10) {
            }
            try {
                $SwitchMap$com$mopub$nativeads$MoPubCustomEventVideoNative$MoPubVideoNativeAd$Parameter[MoPubVideoNativeAd.Parameter.TEXT.ordinal()] = 3;
            } catch (NoSuchFieldError e11) {
            }
            try {
                $SwitchMap$com$mopub$nativeads$MoPubCustomEventVideoNative$MoPubVideoNativeAd$Parameter[MoPubVideoNativeAd.Parameter.IMAGE_URL.ordinal()] = 4;
            } catch (NoSuchFieldError e12) {
            }
            try {
                $SwitchMap$com$mopub$nativeads$MoPubCustomEventVideoNative$MoPubVideoNativeAd$Parameter[MoPubVideoNativeAd.Parameter.ICON_URL.ordinal()] = 5;
            } catch (NoSuchFieldError e13) {
            }
            try {
                $SwitchMap$com$mopub$nativeads$MoPubCustomEventVideoNative$MoPubVideoNativeAd$Parameter[MoPubVideoNativeAd.Parameter.CLICK_DESTINATION.ordinal()] = 6;
            } catch (NoSuchFieldError e14) {
            }
            try {
                $SwitchMap$com$mopub$nativeads$MoPubCustomEventVideoNative$MoPubVideoNativeAd$Parameter[MoPubVideoNativeAd.Parameter.CLICK_TRACKER.ordinal()] = 7;
            } catch (NoSuchFieldError e15) {
            }
            try {
                $SwitchMap$com$mopub$nativeads$MoPubCustomEventVideoNative$MoPubVideoNativeAd$Parameter[MoPubVideoNativeAd.Parameter.CALL_TO_ACTION.ordinal()] = 8;
            } catch (NoSuchFieldError e16) {
            }
            try {
                $SwitchMap$com$mopub$nativeads$MoPubCustomEventVideoNative$MoPubVideoNativeAd$Parameter[MoPubVideoNativeAd.Parameter.VAST_VIDEO.ordinal()] = 9;
            } catch (NoSuchFieldError e17) {
            }
        }
    }

    @VisibleForTesting
    static class HeaderVisibilityStrategy implements NativeVideoController.VisibilityTrackingEvent.OnTrackedStrategy {

        @NonNull
        private final WeakReference<MoPubVideoNativeAd> mMoPubVideoNativeAd;

        HeaderVisibilityStrategy(@NonNull MoPubVideoNativeAd moPubVideoNativeAd) {
            this.mMoPubVideoNativeAd = new WeakReference<>(moPubVideoNativeAd);
        }

        @Override // com.mopub.nativeads.NativeVideoController.VisibilityTrackingEvent.OnTrackedStrategy
        public void execute() {
            MoPubVideoNativeAd moPubVideoNativeAd = this.mMoPubVideoNativeAd.get();
            if (moPubVideoNativeAd != null) {
                moPubVideoNativeAd.notifyAdImpressed();
            }
        }
    }

    /* JADX INFO: loaded from: classes5.dex */
    @VisibleForTesting
    static class PayloadVisibilityStrategy implements NativeVideoController.VisibilityTrackingEvent.OnTrackedStrategy {

        @NonNull
        private final Context mContext;

        @NonNull
        private final String mUrl;

        PayloadVisibilityStrategy(@NonNull Context context, @NonNull String url) {
            this.mContext = context.getApplicationContext();
            this.mUrl = url;
        }

        @Override // com.mopub.nativeads.NativeVideoController.VisibilityTrackingEvent.OnTrackedStrategy
        public void execute() {
            TrackingRequest.makeTrackingHttpRequest(this.mUrl, this.mContext);
        }
    }

    /* JADX INFO: loaded from: classes.dex */
    @VisibleForTesting
    static class NativeVideoControllerFactory {
        NativeVideoControllerFactory() {
        }

        public NativeVideoController createForId(long id, @NonNull Context context, @NonNull List<NativeVideoController.VisibilityTrackingEvent> visibilityTrackingEvents, @NonNull VastVideoConfig vastVideoConfig, @Nullable EventDetails eventDetails) {
            return NativeVideoController.createForId(id, context, visibilityTrackingEvents, vastVideoConfig, eventDetails);
        }
    }

    @VisibleForTesting
    static class VideoResponseHeaders {
        private boolean mHeadersAreValid;
        private int mImpressionMinVisiblePercent;
        private int mImpressionVisibleMs;
        private int mMaxBufferMs;
        private int mPauseVisiblePercent;
        private int mPlayVisiblePercent;
        private JSONObject mVideoTrackers;

        VideoResponseHeaders(@NonNull Map<String, String> serverExtras) {
            try {
                this.mPlayVisiblePercent = Integer.parseInt(serverExtras.get(DataKeys.PLAY_VISIBLE_PERCENT));
                this.mPauseVisiblePercent = Integer.parseInt(serverExtras.get(DataKeys.PAUSE_VISIBLE_PERCENT));
                this.mImpressionMinVisiblePercent = Integer.parseInt(serverExtras.get(DataKeys.IMPRESSION_MIN_VISIBLE_PERCENT));
                this.mImpressionVisibleMs = Integer.parseInt(serverExtras.get(DataKeys.IMPRESSION_VISIBLE_MS));
                this.mMaxBufferMs = Integer.parseInt(serverExtras.get(DataKeys.MAX_BUFFER_MS));
                this.mHeadersAreValid = true;
            } catch (NumberFormatException e) {
                this.mHeadersAreValid = false;
            }
            String videoTrackers = serverExtras.get(DataKeys.VIDEO_TRACKERS_KEY);
            if (!TextUtils.isEmpty(videoTrackers)) {
                try {
                    this.mVideoTrackers = new JSONObject(videoTrackers);
                } catch (JSONException e2) {
                    MoPubLog.d("Failed to parse video trackers to JSON: " + videoTrackers, e2);
                    this.mVideoTrackers = null;
                }
            }
        }

        boolean hasValidHeaders() {
            return this.mHeadersAreValid;
        }

        int getPlayVisiblePercent() {
            return this.mPlayVisiblePercent;
        }

        int getPauseVisiblePercent() {
            return this.mPauseVisiblePercent;
        }

        int getImpressionMinVisiblePercent() {
            return this.mImpressionMinVisiblePercent;
        }

        int getImpressionVisibleMs() {
            return this.mImpressionVisibleMs;
        }

        int getMaxBufferMs() {
            return this.mMaxBufferMs;
        }

        JSONObject getVideoTrackers() {
            return this.mVideoTrackers;
        }
    }
}
