package com.mopub.nativeads;

import android.content.Context;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.media.AudioManager;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.view.Surface;
import android.view.TextureView;
import com.google.android.exoplayer.ExoPlaybackException;
import com.google.android.exoplayer.ExoPlayer;
import com.google.android.exoplayer.MediaCodecAudioTrackRenderer;
import com.google.android.exoplayer.MediaCodecSelector;
import com.google.android.exoplayer.MediaCodecVideoTrackRenderer;
import com.google.android.exoplayer.TrackRenderer;
import com.google.android.exoplayer.extractor.Extractor;
import com.google.android.exoplayer.extractor.ExtractorSampleSource;
import com.google.android.exoplayer.extractor.mp4.Mp4Extractor;
import com.google.android.exoplayer.upstream.DataSource;
import com.google.android.exoplayer.upstream.DefaultAllocator;
import com.mopub.common.Preconditions;
import com.mopub.common.VisibleForTesting;
import com.mopub.common.event.BaseEvent;
import com.mopub.common.event.Event;
import com.mopub.common.event.EventDetails;
import com.mopub.common.event.MoPubEvents;
import com.mopub.mobileads.RepeatingHandlerRunnable;
import com.mopub.mobileads.VastTracker;
import com.mopub.mobileads.VastVideoConfig;
import com.mopub.network.TrackingRequest;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class NativeVideoController implements ExoPlayer.Listener, AudioManager.OnAudioFocusChangeListener {
    private static final int BUFFER_SEGMENT_COUNT = 32;
    private static final int BUFFER_SEGMENT_SIZE = 65536;
    public static final long RESUME_FINISHED_THRESHOLD = 750;
    public static final int STATE_BUFFERING = 3;
    public static final int STATE_CLEARED = 6;
    public static final int STATE_ENDED = 5;
    public static final int STATE_IDLE = 1;
    public static final int STATE_PREPARING = 2;
    public static final int STATE_READY = 4;

    @NonNull
    private static final Map<Long, NativeVideoController> sManagerMap = null;
    private boolean mAppAudioEnabled;
    private boolean mAudioEnabled;

    @NonNull
    private AudioManager mAudioManager;

    @Nullable
    private MediaCodecAudioTrackRenderer mAudioTrackRenderer;

    @NonNull
    private final Context mContext;

    @Nullable
    private EventDetails mEventDetails;

    @Nullable
    private volatile ExoPlayer mExoPlayer;

    @NonNull
    private final ExoPlayerFactory mExoPlayerFactory;
    private boolean mExoPlayerStateStartedFromIdle;

    @Nullable
    private BitmapDrawable mFinalFrame;

    @NonNull
    private final Handler mHandler;

    @Nullable
    private Listener mListener;

    @NonNull
    private NativeVideoProgressRunnable mNativeVideoProgressRunnable;

    @Nullable
    private AudioManager.OnAudioFocusChangeListener mOnAudioFocusChangeListener;

    @Nullable
    private WeakReference<Object> mOwnerRef;
    private boolean mPlayWhenReady;
    private int mPreviousExoPlayerState;

    @Nullable
    private Surface mSurface;

    @Nullable
    private TextureView mTextureView;

    @NonNull
    private VastVideoConfig mVastVideoConfig;

    @Nullable
    private MediaCodecVideoTrackRenderer mVideoTrackRenderer;

    /* JADX INFO: loaded from: classes2.dex */
    public interface Listener {
        void onError(Exception exc);

        void onStateChanged(boolean z, int i);
    }

    static {
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/nativeads/NativeVideoController;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.mopub")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mopub", "Lcom/mopub/nativeads/NativeVideoController;-><clinit>()V");
            safedk_NativeVideoController_clinit_28f394f6e9ba4bdbb41f9dbc323b7c99();
            startTimeStats.stopMeasure("Lcom/mopub/nativeads/NativeVideoController;-><clinit>()V");
        }
    }

    static void safedk_NativeVideoController_clinit_28f394f6e9ba4bdbb41f9dbc323b7c99() {
        sManagerMap = new HashMap(4);
    }

    @NonNull
    public static NativeVideoController createForId(long id, @NonNull Context context, @NonNull List<VisibilityTrackingEvent> visibilityTrackingEvents, @NonNull VastVideoConfig vastVideoConfig, @Nullable EventDetails eventDetails) {
        NativeVideoController nvc = new NativeVideoController(context, visibilityTrackingEvents, vastVideoConfig, eventDetails);
        sManagerMap.put(Long.valueOf(id), nvc);
        return nvc;
    }

    @NonNull
    @VisibleForTesting
    public static NativeVideoController createForId(long id, @NonNull Context context, @NonNull VastVideoConfig vastVideoConfig, @NonNull NativeVideoProgressRunnable nativeVideoProgressRunnable, @NonNull ExoPlayerFactory exoPlayerFactory, @Nullable EventDetails eventDetails, @NonNull AudioManager audioManager) {
        NativeVideoController nvc = new NativeVideoController(context, vastVideoConfig, nativeVideoProgressRunnable, exoPlayerFactory, eventDetails, audioManager);
        sManagerMap.put(Long.valueOf(id), nvc);
        return nvc;
    }

    @VisibleForTesting
    public static void setForId(long id, @NonNull NativeVideoController nativeVideoController) {
        sManagerMap.put(Long.valueOf(id), nativeVideoController);
    }

    @Nullable
    public static NativeVideoController getForId(long id) {
        return sManagerMap.get(Long.valueOf(id));
    }

    @Nullable
    public static NativeVideoController remove(long id) {
        return sManagerMap.remove(Long.valueOf(id));
    }

    private NativeVideoController(@NonNull Context context, @NonNull List<VisibilityTrackingEvent> visibilityTrackingEvents, @NonNull VastVideoConfig vastVideoConfig, @Nullable EventDetails eventDetails) {
        this(context, vastVideoConfig, new NativeVideoProgressRunnable(context, new Handler(Looper.getMainLooper()), visibilityTrackingEvents, vastVideoConfig), new ExoPlayerFactory(), eventDetails, (AudioManager) context.getSystemService("audio"));
    }

    private NativeVideoController(@NonNull Context context, @NonNull VastVideoConfig vastVideoConfig, @NonNull NativeVideoProgressRunnable nativeVideoProgressRunnable, @NonNull ExoPlayerFactory exoPlayerFactory, @Nullable EventDetails eventDetails, @NonNull AudioManager audioManager) {
        this.mPreviousExoPlayerState = 1;
        this.mExoPlayerStateStartedFromIdle = true;
        Preconditions.checkNotNull(context);
        Preconditions.checkNotNull(vastVideoConfig);
        Preconditions.checkNotNull(exoPlayerFactory);
        Preconditions.checkNotNull(audioManager);
        this.mContext = context.getApplicationContext();
        this.mHandler = new Handler(Looper.getMainLooper());
        this.mVastVideoConfig = vastVideoConfig;
        this.mNativeVideoProgressRunnable = nativeVideoProgressRunnable;
        this.mExoPlayerFactory = exoPlayerFactory;
        this.mEventDetails = eventDetails;
        this.mAudioManager = audioManager;
    }

    public void setListener(@Nullable Listener listener) {
        this.mListener = listener;
    }

    public void setProgressListener(@Nullable NativeVideoProgressRunnable.ProgressListener progressListener) {
        this.mNativeVideoProgressRunnable.setProgressListener(progressListener);
    }

    public void setOnAudioFocusChangeListener(@Nullable AudioManager.OnAudioFocusChangeListener onAudioFocusChangeListener) {
        this.mOnAudioFocusChangeListener = onAudioFocusChangeListener;
    }

    public void setPlayWhenReady(boolean playWhenReady) {
        if (this.mPlayWhenReady != playWhenReady) {
            this.mPlayWhenReady = playWhenReady;
            setExoPlayWhenReady();
        }
    }

    public int getPlaybackState() {
        if (this.mExoPlayer == null) {
            return 6;
        }
        return this.mExoPlayer.getPlaybackState();
    }

    public void setAudioEnabled(boolean audioEnabled) {
        this.mAudioEnabled = audioEnabled;
        setExoAudio();
    }

    public void setAppAudioEnabled(boolean audioEnabled) {
        if (this.mAppAudioEnabled != audioEnabled) {
            this.mAppAudioEnabled = audioEnabled;
            if (this.mAppAudioEnabled) {
                this.mAudioManager.requestAudioFocus(this, 3, 1);
            } else {
                this.mAudioManager.abandonAudioFocus(this);
            }
        }
    }

    public void setAudioVolume(float volume) {
        if (this.mAudioEnabled) {
            setExoAudio(volume);
        }
    }

    @Override // android.media.AudioManager.OnAudioFocusChangeListener
    public void onAudioFocusChange(int focusChange) {
        if (this.mOnAudioFocusChangeListener != null) {
            this.mOnAudioFocusChangeListener.onAudioFocusChange(focusChange);
        }
    }

    public void setTextureView(@NonNull TextureView textureView) {
        Preconditions.checkNotNull(textureView);
        this.mSurface = new Surface(textureView.getSurfaceTexture());
        this.mTextureView = textureView;
        this.mNativeVideoProgressRunnable.setTextureView(this.mTextureView);
        setExoSurface(this.mSurface);
    }

    public void prepare(@NonNull Object owner) {
        Preconditions.checkNotNull(owner);
        this.mOwnerRef = new WeakReference<>(owner);
        clearExistingPlayer();
        preparePlayer();
        setExoSurface(this.mSurface);
    }

    public void clear() {
        setPlayWhenReady(false);
        this.mSurface = null;
        clearExistingPlayer();
    }

    public void release(@NonNull Object owner) {
        Preconditions.checkNotNull(owner);
        Object object = this.mOwnerRef == null ? null : this.mOwnerRef.get();
        if (object == owner) {
            clearExistingPlayer();
        }
    }

    public void onPlayerStateChanged(boolean playWhenReady, int newState) {
        if (newState == 5 && this.mFinalFrame == null) {
            this.mFinalFrame = new BitmapDrawable(this.mContext.getResources(), this.mTextureView.getBitmap());
            this.mNativeVideoProgressRunnable.requestStop();
        }
        if (this.mPreviousExoPlayerState == 4 && newState == 3) {
            MoPubEvents.log(Event.createEventFromDetails(BaseEvent.Name.DOWNLOAD_BUFFERING, BaseEvent.Category.NATIVE_VIDEO, BaseEvent.SamplingRate.NATIVE_VIDEO, this.mEventDetails));
        }
        if (this.mExoPlayerStateStartedFromIdle && this.mPreviousExoPlayerState == 3 && newState == 4) {
            MoPubEvents.log(Event.createEventFromDetails(BaseEvent.Name.DOWNLOAD_VIDEO_READY, BaseEvent.Category.NATIVE_VIDEO, BaseEvent.SamplingRate.NATIVE_VIDEO, this.mEventDetails));
        }
        this.mPreviousExoPlayerState = newState;
        if (newState == 4) {
            this.mExoPlayerStateStartedFromIdle = false;
        } else if (newState == 1) {
            this.mExoPlayerStateStartedFromIdle = true;
        }
        if (this.mListener != null) {
            this.mListener.onStateChanged(playWhenReady, newState);
        }
    }

    public void seekTo(long ms) {
        if (this.mExoPlayer != null) {
            this.mExoPlayer.seekTo(ms);
            this.mNativeVideoProgressRunnable.seekTo(ms);
        }
    }

    public long getCurrentPosition() {
        return this.mNativeVideoProgressRunnable.getCurrentPosition();
    }

    public long getDuration() {
        return this.mNativeVideoProgressRunnable.getDuration();
    }

    public void onPlayWhenReadyCommitted() {
    }

    public void onPlayerError(ExoPlaybackException e) {
        if (this.mListener != null) {
            MoPubEvents.log(Event.createEventFromDetails(BaseEvent.Name.ERROR_DURING_PLAYBACK, BaseEvent.Category.NATIVE_VIDEO, BaseEvent.SamplingRate.NATIVE_VIDEO, this.mEventDetails));
            this.mListener.onError(e);
            this.mNativeVideoProgressRunnable.requestStop();
        }
    }

    public void handleCtaClick(@NonNull Context context) {
        triggerImpressionTrackers();
        this.mVastVideoConfig.handleClickWithoutResult(context, 0);
    }

    public boolean hasFinalFrame() {
        return this.mFinalFrame != null;
    }

    @Nullable
    public Drawable getFinalFrame() {
        return this.mFinalFrame;
    }

    void triggerImpressionTrackers() {
        this.mNativeVideoProgressRunnable.checkImpressionTrackers(true);
    }

    private void clearExistingPlayer() {
        if (this.mExoPlayer != null) {
            setExoSurface(null);
            this.mExoPlayer.stop();
            this.mExoPlayer.release();
            this.mExoPlayer = null;
            this.mNativeVideoProgressRunnable.stop();
            this.mNativeVideoProgressRunnable.setExoPlayer(null);
        }
    }

    private void preparePlayer() {
        if (this.mExoPlayer == null) {
            this.mExoPlayer = this.mExoPlayerFactory.newInstance(2, 1000, 5000);
            this.mNativeVideoProgressRunnable.setExoPlayer(this.mExoPlayer);
            this.mExoPlayer.addListener(this);
            DefaultAllocator defaultAllocator = new DefaultAllocator(65536);
            Extractor extractor = new Mp4Extractor();
            DataSource httpSource = new HttpDiskCompositeDataSource(this.mContext, "exo_demo", this.mEventDetails);
            String videoUrl = this.mVastVideoConfig.getNetworkMediaFileUrl();
            ExtractorSampleSource sampleSource = new ExtractorSampleSource(Uri.parse(videoUrl), httpSource, defaultAllocator, 2097152, new Extractor[]{extractor});
            this.mVideoTrackRenderer = new MediaCodecVideoTrackRenderer(this.mContext, sampleSource, MediaCodecSelector.DEFAULT, 2, 0L, this.mHandler, (MediaCodecVideoTrackRenderer.EventListener) null, 10);
            this.mAudioTrackRenderer = new MediaCodecAudioTrackRenderer(sampleSource, MediaCodecSelector.DEFAULT);
            this.mExoPlayer.prepare(new TrackRenderer[]{this.mAudioTrackRenderer, this.mVideoTrackRenderer});
            this.mNativeVideoProgressRunnable.startRepeating(50L);
        }
        setExoAudio();
        setExoPlayWhenReady();
    }

    private void setExoPlayWhenReady() {
        if (this.mExoPlayer != null) {
            this.mExoPlayer.setPlayWhenReady(this.mPlayWhenReady);
        }
    }

    private void setExoAudio() {
        setExoAudio(this.mAudioEnabled ? 1.0f : 0.0f);
    }

    private void setExoAudio(float volume) {
        Preconditions.checkArgument(volume >= 0.0f && volume <= 1.0f);
        if (this.mExoPlayer != null) {
            this.mExoPlayer.sendMessage(this.mAudioTrackRenderer, 1, Float.valueOf(volume));
        }
    }

    private void setExoSurface(@Nullable Surface surface) {
        if (this.mExoPlayer != null) {
            this.mExoPlayer.sendMessage(this.mVideoTrackRenderer, 1, surface);
        }
    }

    /* JADX INFO: loaded from: classes.dex */
    @VisibleForTesting
    static class ExoPlayerFactory {
        ExoPlayerFactory() {
        }

        public ExoPlayer newInstance(int rendererCount, int minBufferMs, int minRebufferMs) {
            return ExoPlayer.Factory.newInstance(rendererCount, minBufferMs, minRebufferMs);
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    static class VisibilityTrackingEvent {
        boolean isTracked;
        int minimumPercentageVisible;
        OnTrackedStrategy strategy;
        int totalQualifiedPlayCounter;
        int totalRequiredPlayTimeMs;

        /* JADX INFO: loaded from: classes5.dex */
        interface OnTrackedStrategy {
            void execute();
        }

        VisibilityTrackingEvent() {
        }
    }

    /* JADX INFO: loaded from: classes.dex */
    static class NativeVideoProgressRunnable extends RepeatingHandlerRunnable {

        @NonNull
        private final Context mContext;
        private long mCurrentPosition;
        private long mDuration;

        @Nullable
        private ExoPlayer mExoPlayer;

        @Nullable
        private ProgressListener mProgressListener;
        private boolean mStopRequested;

        @Nullable
        private TextureView mTextureView;

        @NonNull
        private final VastVideoConfig mVastVideoConfig;

        @NonNull
        private final VisibilityTracker.VisibilityChecker mVisibilityChecker;

        @NonNull
        private final List<VisibilityTrackingEvent> mVisibilityTrackingEvents;

        /* JADX INFO: loaded from: classes3.dex */
        public interface ProgressListener {
            void updateProgress(int i);
        }

        NativeVideoProgressRunnable(@NonNull Context context, @NonNull Handler handler, @NonNull List<VisibilityTrackingEvent> visibilityTrackingEvents, @NonNull VastVideoConfig vastVideoConfig) {
            this(context, handler, visibilityTrackingEvents, new VisibilityTracker.VisibilityChecker(), vastVideoConfig);
        }

        @VisibleForTesting
        NativeVideoProgressRunnable(@NonNull Context context, @NonNull Handler handler, @NonNull List<VisibilityTrackingEvent> visibilityTrackingEvents, @NonNull VisibilityTracker.VisibilityChecker visibilityChecker, @NonNull VastVideoConfig vastVideoConfig) {
            super(handler);
            Preconditions.checkNotNull(context);
            Preconditions.checkNotNull(handler);
            Preconditions.checkNotNull(visibilityTrackingEvents);
            Preconditions.checkNotNull(vastVideoConfig);
            this.mContext = context.getApplicationContext();
            this.mVisibilityTrackingEvents = visibilityTrackingEvents;
            this.mVisibilityChecker = visibilityChecker;
            this.mVastVideoConfig = vastVideoConfig;
            this.mDuration = -1L;
            this.mStopRequested = false;
        }

        void setExoPlayer(@Nullable ExoPlayer exoPlayer) {
            this.mExoPlayer = exoPlayer;
        }

        void setTextureView(@Nullable TextureView textureView) {
            this.mTextureView = textureView;
        }

        void setProgressListener(@Nullable ProgressListener progressListener) {
            this.mProgressListener = progressListener;
        }

        void seekTo(long currentPosition) {
            this.mCurrentPosition = currentPosition;
        }

        long getCurrentPosition() {
            return this.mCurrentPosition;
        }

        long getDuration() {
            return this.mDuration;
        }

        void requestStop() {
            this.mStopRequested = true;
        }

        void checkImpressionTrackers(boolean forceTrigger) {
            int trackedCount = 0;
            for (VisibilityTrackingEvent event : this.mVisibilityTrackingEvents) {
                if (event.isTracked) {
                    trackedCount++;
                } else if (forceTrigger || this.mVisibilityChecker.isVisible(this.mTextureView, this.mTextureView, event.minimumPercentageVisible)) {
                    event.totalQualifiedPlayCounter = (int) (((long) event.totalQualifiedPlayCounter) + this.mUpdateIntervalMillis);
                    if (forceTrigger || event.totalQualifiedPlayCounter >= event.totalRequiredPlayTimeMs) {
                        event.strategy.execute();
                        event.isTracked = true;
                        trackedCount++;
                    }
                }
            }
            if (trackedCount == this.mVisibilityTrackingEvents.size() && this.mStopRequested) {
                stop();
            }
        }

        @Override // com.mopub.mobileads.RepeatingHandlerRunnable
        public void doWork() {
            if (this.mExoPlayer != null && this.mExoPlayer.getPlayWhenReady()) {
                this.mCurrentPosition = this.mExoPlayer.getCurrentPosition();
                this.mDuration = this.mExoPlayer.getDuration();
                checkImpressionTrackers(false);
                if (this.mProgressListener != null) {
                    float tenthsOfPercentPlayed = (this.mCurrentPosition / this.mDuration) * 1000.0f;
                    this.mProgressListener.updateProgress((int) tenthsOfPercentPlayed);
                }
                List<VastTracker> trackers = this.mVastVideoConfig.getUntriggeredTrackersBefore((int) this.mCurrentPosition, (int) this.mDuration);
                if (!trackers.isEmpty()) {
                    List<String> trackingUrls = new ArrayList<>();
                    for (VastTracker tracker : trackers) {
                        if (!tracker.isTracked()) {
                            trackingUrls.add(tracker.getTrackingUrl());
                            tracker.setTracked();
                        }
                    }
                    TrackingRequest.makeTrackingHttpRequest(trackingUrls, this.mContext);
                }
            }
        }

        @VisibleForTesting
        @Deprecated
        void setUpdateIntervalMillis(long updateIntervalMillis) {
            this.mUpdateIntervalMillis = updateIntervalMillis;
        }
    }
}
