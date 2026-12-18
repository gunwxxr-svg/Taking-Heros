package com.bee7.sdk.adunit.exoplayer;

import android.annotation.TargetApi;
import android.content.Context;
import android.graphics.SurfaceTexture;
import android.net.Uri;
import android.os.Handler;
import android.view.Surface;
import android.view.TextureView;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.bee7.sdk.adunit.AbstractVideoPlayer;
import com.bee7.sdk.adunit.DemoUtil;
import com.bee7.sdk.adunit.VideoCallbackListener;
import com.bee7.sdk.adunit.VideoPlayerInterface;
import com.bee7.sdk.common.NonObfuscatable;
import com.bee7.sdk.common.util.SharedPreferencesHelper;
import com.bee7.sdk.publisher.GameWallConfiguration;
import com.google.android.bee7.repackaged.exoplayer.ExoPlaybackException;
import com.google.android.bee7.repackaged.exoplayer.metadata.GeobMetadata;
import com.google.android.bee7.repackaged.exoplayer.metadata.PrivMetadata;
import com.google.android.bee7.repackaged.exoplayer.metadata.TxxxMetadata;
import com.ironsource.sdk.constants.Constants;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.io.IOException;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: loaded from: classes3.dex */
@TargetApi(14)
public class ExoVideoPlayer extends AbstractVideoPlayer implements VideoPlayerInterface, DemoPlayer.Listener, DemoPlayer.Id3MetadataListener, TextureView.SurfaceTextureListener, NonObfuscatable {
    public static final int PROGRESS_END = 90;
    private static final String TAG = null;
    private boolean audioMute;
    private Uri contentUri;
    private Context context;
    private EventLogger eventLogger;
    private GameWallCallback gameWallCallback;
    private DemoPlayer player;
    private long playerDuration;
    private boolean playerNeedsPrepare;
    private long playerPosition;
    private TextView playerStateTextView;
    private TextureView textureView;
    private VideoCallbackListener videoCallbackListener;
    private GameWallConfiguration.VideoPrequalGlobalConfig videoPrequalGlobalConfig;
    private boolean waitForVideoShow;
    private Handler handler = new Handler();
    private Handler handler2 = new Handler();
    private int timeout = 30000;
    Runnable stopVideoRunnable = new Runnable() { // from class: com.bee7.sdk.adunit.exoplayer.ExoVideoPlayer.1
        @Override // java.lang.Runnable
        public void run() {
            ExoVideoPlayer.this.onError(new TimeoutException("Buffering for longer than " + (ExoVideoPlayer.this.timeout / 1000) + "s"));
        }
    };

    /* JADX INFO: loaded from: classes4.dex */
    public interface GameWallCallback extends NonObfuscatable {
        void refreshGameWall();
    }

    static {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/sdk/adunit/exoplayer/ExoVideoPlayer;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.bee7")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.bee7", "Lcom/bee7/sdk/adunit/exoplayer/ExoVideoPlayer;-><clinit>()V");
            safedk_ExoVideoPlayer_clinit_c87dc70dd7620c3ad81acbf92e95e2fe();
            startTimeStats.stopMeasure("Lcom/bee7/sdk/adunit/exoplayer/ExoVideoPlayer;-><clinit>()V");
        }
    }

    static void safedk_ExoVideoPlayer_clinit_c87dc70dd7620c3ad81acbf92e95e2fe() {
        TAG = ExoVideoPlayer.class.toString();
    }

    @TargetApi(14)
    public ExoVideoPlayer(Context _context, String videoUrl, long seekPosition, boolean audioMute, boolean audioMutePersist, boolean waitForVideoShow, VideoCallbackListener videoCallbackListener, GameWallConfiguration.VideoPrequalGlobalConfig videoPrequalGlobalConfig, GameWallCallback gameWallCallback) {
        if (videoCallbackListener == null) {
            throw new RuntimeException("VideoCallbackListener can not be null");
        }
        this.videoCallbackListener = videoCallbackListener;
        this.context = _context;
        this.videoPrequalGlobalConfig = videoPrequalGlobalConfig;
        this.contentUri = Uri.parse(videoUrl);
        this.waitForVideoShow = waitForVideoShow;
        this.playerPosition = seekPosition;
        if (audioMutePersist) {
            this.audioMute = this.context.getSharedPreferences(AbstractVideoPlayer.PREF_COM_PLAYER, 0).getBoolean(AbstractVideoPlayer.PREF_PLAYER_MUTE_CONF_KEY, audioMute);
        } else {
            this.audioMute = audioMute;
        }
        this.playerDuration = 0L;
        this.gameWallCallback = gameWallCallback;
        this.textureView = new TextureView(this.context);
        this.textureView.setSurfaceTextureListener(this);
        videoCallbackListener.onBuffer(true);
        if (!waitForVideoShow) {
            videoCallbackListener.onSurfaceView(this.textureView);
            preparePlayer();
        }
        DemoUtil.setDefaultCookieManager();
    }

    @Override // com.bee7.sdk.adunit.VideoPlayerInterface
    public void onResume() {
        if (this.player == null) {
            releasePlayer();
            preparePlayer();
        } else if (this.player != null) {
            this.player.setBackgrounded(false);
        }
    }

    @Override // com.bee7.sdk.adunit.VideoPlayerInterface
    public void onPause() {
        releasePlayer();
    }

    @Override // com.bee7.sdk.adunit.VideoPlayerInterface
    public void onDestroy() {
        releasePlayer();
        this.videoPrequalGlobalConfig = null;
        this.videoCallbackListener = null;
        this.textureView = null;
    }

    @Override // com.bee7.sdk.adunit.VideoPlayerInterface
    public boolean replayVideo() {
        if (this.player != null) {
            this.player.seekTo(0L);
            this.player.setPlayWhenReady(true);
            return true;
        }
        this.playerPosition = 0L;
        preparePlayer();
        return false;
    }

    private DemoPlayer.RendererBuilder getRendererBuilder() {
        String userAgent = DemoUtil.getUserAgent(this.context);
        return new HlsRendererBuilder(this.context, userAgent, this.contentUri.toString(), null, this.videoPrequalGlobalConfig);
    }

    @Override // com.bee7.sdk.adunit.AbstractVideoPlayer
    @TargetApi(14)
    protected void preparePlayer() {
        if (this.player == null) {
            this.player = new DemoPlayer(getRendererBuilder(), this.videoPrequalGlobalConfig, this.audioMute);
            this.player.addListener(this);
            this.player.setMetadataListener(this);
            this.player.seekTo(this.playerPosition);
            this.playerNeedsPrepare = true;
            this.eventLogger = new EventLogger();
            this.eventLogger.startSession();
            this.player.addListener(this.eventLogger);
            this.player.setInfoListener(this.eventLogger);
            this.player.setInternalErrorListener(this.eventLogger);
        }
        if (this.playerNeedsPrepare) {
            this.player.prepare();
            this.playerNeedsPrepare = false;
        }
        if (this.textureView.getSurfaceTexture() != null) {
            Surface surface = new Surface(this.textureView.getSurfaceTexture());
            this.player.setSurface(surface);
        }
        this.player.setPlayWhenReady(true);
    }

    @Override // com.bee7.sdk.adunit.AbstractVideoPlayer
    protected void releasePlayer() {
        if (this.player != null) {
            this.playerPosition = this.player.getCurrentPosition();
            this.playerDuration = this.player.getDuration();
            this.player.release();
            this.player = null;
            this.eventLogger.endSession();
            this.eventLogger = null;
        }
    }

    @Override // com.bee7.sdk.adunit.exoplayer.DemoPlayer.Listener
    public void onStateChanged(boolean playWhenReady, int playbackState) {
        String text;
        if (playbackState == 5) {
            stopProgressUpdateReporting();
            this.videoCallbackListener.onVideoEnd(getProgress(), false);
        } else if (playbackState == 4) {
            this.textureView.setVisibility(0);
            this.videoCallbackListener.onVideoStart();
            startProgressUpdateReporting();
        }
        if (playbackState == 3) {
            if (this.videoCallbackListener != null) {
                this.videoCallbackListener.onBuffer(true);
            }
            this.handler.postDelayed(this.stopVideoRunnable, this.timeout);
        } else {
            if (this.videoCallbackListener != null) {
                this.videoCallbackListener.onBuffer(false);
            }
            this.handler.removeCallbacks(this.stopVideoRunnable);
        }
        if (this.playerStateTextView != null) {
            String text2 = "playWhenReady=" + playWhenReady + ", playbackState=";
            switch (playbackState) {
                case 1:
                    text = text2 + "idle";
                    break;
                case 2:
                    text = text2 + "preparing";
                    break;
                case 3:
                    text = text2 + "buffering";
                    break;
                case 4:
                    text = text2 + Constants.ParametersKeys.READY;
                    break;
                case 5:
                    text = text2 + Constants.ParametersKeys.VIDEO_STATUS_ENDED;
                    break;
                default:
                    text = text2 + "unknown";
                    break;
            }
            this.playerStateTextView.setText(text);
        }
    }

    @Override // com.bee7.sdk.adunit.exoplayer.DemoPlayer.Listener
    public void onError(Exception e) {
        boolean isVideoDisabled = false;
        if (e instanceof UnsupportedDrmException) {
            SharedPreferencesHelper.setVideoDisabled(this.context, true);
            isVideoDisabled = true;
            if (this.gameWallCallback != null) {
                this.gameWallCallback.refreshGameWall();
            }
        }
        if (e instanceof ExoPlaybackException) {
            if (e.getCause() != null && !(e.getCause() instanceof IOException)) {
                SharedPreferencesHelper.setVideoDisabled(this.context, true);
                isVideoDisabled = true;
                if (this.gameWallCallback != null) {
                    this.gameWallCallback.refreshGameWall();
                }
            } else {
                com.bee7.sdk.common.util.Logger.debug(TAG, e, "Exo playback failed", new Object[0]);
            }
        }
        stopProgressUpdateReporting();
        if (this.videoCallbackListener != null) {
            this.videoCallbackListener.onVideoEnd(getProgress(), true);
            this.videoCallbackListener.onError(e.getMessage(), isVideoDisabled);
        }
        this.playerNeedsPrepare = true;
        releasePlayer();
    }

    @Override // com.bee7.sdk.adunit.exoplayer.DemoPlayer.Listener
    public void onVideoSizeChanged(int width, int height, float pixelWidthHeightRatio) {
        int newVideoWidth;
        int newVideoHeight;
        if (this.textureView != null) {
            if (width <= height) {
                newVideoWidth = this.textureView.getWidth();
                newVideoHeight = (int) (this.textureView.getWidth() / (width / height));
            } else {
                newVideoWidth = (int) (this.textureView.getHeight() * (width / height));
                newVideoHeight = this.textureView.getHeight();
            }
            FrameLayout.LayoutParams params = (FrameLayout.LayoutParams) this.textureView.getLayoutParams();
            params.height = newVideoHeight;
            params.width = newVideoWidth;
            params.gravity = 17;
            this.textureView.setLayoutParams(params);
        }
    }

    @Override // com.bee7.sdk.adunit.exoplayer.DemoPlayer.Id3MetadataListener
    public void onId3Metadata(Map<String, Object> metadata) {
        for (Map.Entry<String, Object> entry : metadata.entrySet()) {
            if (TxxxMetadata.TYPE.equals(entry.getKey())) {
                TxxxMetadata txxxMetadata = (TxxxMetadata) entry.getValue();
                com.bee7.sdk.common.util.Logger.debug(TAG, String.format("ID3 TimedMetadata %s: description=%s, value=%s", TxxxMetadata.TYPE, txxxMetadata.description, txxxMetadata.value), new Object[0]);
            } else if ("PRIV".equals(entry.getKey())) {
                PrivMetadata privMetadata = (PrivMetadata) entry.getValue();
                com.bee7.sdk.common.util.Logger.debug(TAG, String.format("ID3 TimedMetadata %s: owner=%s", "PRIV", privMetadata.owner), new Object[0]);
            } else if ("GEOB".equals(entry.getKey())) {
                GeobMetadata geobMetadata = (GeobMetadata) entry.getValue();
                com.bee7.sdk.common.util.Logger.debug(TAG, String.format("ID3 TimedMetadata %s: mimeType=%s, filename=%s, description=%s", "GEOB", geobMetadata.mimeType, geobMetadata.filename, geobMetadata.description), new Object[0]);
            } else {
                com.bee7.sdk.common.util.Logger.debug(TAG, String.format("ID3 TimedMetadata %s", entry.getKey()), new Object[0]);
            }
        }
    }

    @Override // com.bee7.sdk.adunit.VideoPlayerInterface
    public long getCurrentProgress() {
        if (this.player != null) {
            return this.player.getCurrentPosition();
        }
        return 0L;
    }

    @Override // com.bee7.sdk.adunit.VideoPlayerInterface
    public boolean isVideoMuted() {
        return this.audioMute;
    }

    @Override // com.bee7.sdk.adunit.VideoPlayerInterface
    public boolean toggleSound(boolean persist) {
        if (this.player == null) {
            return false;
        }
        if (this.audioMute) {
            this.player.setMute(false);
            this.audioMute = false;
            if (!persist) {
                return true;
            }
            this.context.getSharedPreferences(AbstractVideoPlayer.PREF_COM_PLAYER, 0).edit().putBoolean(AbstractVideoPlayer.PREF_PLAYER_MUTE_CONF_KEY, false).commit();
            return true;
        }
        this.player.setMute(true);
        this.audioMute = true;
        if (persist) {
            this.context.getSharedPreferences(AbstractVideoPlayer.PREF_COM_PLAYER, 0).edit().putBoolean(AbstractVideoPlayer.PREF_PLAYER_MUTE_CONF_KEY, true).commit();
        }
        return false;
    }

    @Override // com.bee7.sdk.adunit.VideoPlayerInterface
    public int getProgress() {
        if (this.player != null) {
            try {
                int playedPercentage = (int) ((this.player.getCurrentPosition() / this.player.getDuration()) * 100.0d);
                return playedPercentage;
            } catch (Exception e) {
                return -1;
            }
        }
        try {
            int playedPercentage2 = (int) ((this.playerPosition / this.playerDuration) * 100.0d);
            return playedPercentage2;
        } catch (Exception e2) {
            return -1;
        }
    }

    @Override // com.bee7.sdk.adunit.VideoPlayerInterface
    public void showVideo() {
        if (this.waitForVideoShow && this.videoCallbackListener != null) {
            this.videoCallbackListener.onSurfaceView(this.textureView);
            preparePlayer();
        }
    }

    @Override // com.bee7.sdk.adunit.VideoPlayerInterface
    public void stopVideo() {
        releasePlayer();
    }

    @Override // com.bee7.sdk.adunit.VideoPlayerInterface
    public boolean isVideoPlaying() {
        return this.player != null && this.player.getPlayWhenReady();
    }

    @Override // com.bee7.sdk.adunit.VideoPlayerInterface
    public void hideMediaController() {
    }

    @Override // com.bee7.sdk.adunit.VideoPlayerInterface
    public void showMediaController() {
    }

    @Override // com.bee7.sdk.adunit.VideoPlayerInterface
    public void pauseVideo() {
        if (this.player != null) {
            this.player.setPlayWhenReady(false);
        }
    }

    @Override // com.bee7.sdk.adunit.VideoPlayerInterface
    public void resumeVideo() {
        if (this.player != null) {
            this.player.setPlayWhenReady(true);
        }
    }

    @Override // com.bee7.sdk.adunit.VideoPlayerInterface
    public boolean isFinishedPlaying() {
        return getProgress() >= 90;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    @TargetApi(14)
    public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int width, int height) {
        com.bee7.sdk.common.util.Logger.debug("SurfaceTextureListener", "onSurfaceTextureAvailable", new Object[0]);
        if (this.player != null) {
            Surface surface = new Surface(surfaceTexture);
            this.player.setSurface(surface);
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureSizeChanged(SurfaceTexture surface, int width, int height) {
        com.bee7.sdk.common.util.Logger.debug("SurfaceTextureListener", "onSurfaceTextureSizeChanged", new Object[0]);
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public boolean onSurfaceTextureDestroyed(SurfaceTexture surface) {
        com.bee7.sdk.common.util.Logger.debug("SurfaceTextureListener", "onSurfaceTextureDestroyed", new Object[0]);
        if (this.player != null) {
            this.player.blockingClearSurface();
            return true;
        }
        return true;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureUpdated(SurfaceTexture surface) {
    }

    private void startProgressUpdateReporting() {
        this.handler.postDelayed(new Runnable() { // from class: com.bee7.sdk.adunit.exoplayer.ExoVideoPlayer.2
            @Override // java.lang.Runnable
            public void run() {
                if (ExoVideoPlayer.this.videoCallbackListener == null || ExoVideoPlayer.this.player == null) {
                    ExoVideoPlayer.this.stopProgressUpdateReporting();
                } else {
                    long timeToEnd = ExoVideoPlayer.this.player.getDuration() - ExoVideoPlayer.this.player.getCurrentPosition();
                    if (timeToEnd >= 0) {
                        ExoVideoPlayer.this.videoCallbackListener.onTimeToEndUpdate(TimeUnit.MILLISECONDS.toSeconds(timeToEnd));
                    }
                }
                ExoVideoPlayer.this.handler.postDelayed(this, 1000L);
            }
        }, 0L);
        this.handler2.postDelayed(new Runnable() { // from class: com.bee7.sdk.adunit.exoplayer.ExoVideoPlayer.3
            @Override // java.lang.Runnable
            public void run() {
                if (ExoVideoPlayer.this.videoCallbackListener == null || ExoVideoPlayer.this.player == null) {
                    ExoVideoPlayer.this.stopProgressUpdateReporting();
                } else {
                    ExoVideoPlayer.this.videoCallbackListener.onProgress(ExoVideoPlayer.this.getCurrentProgress(), ExoVideoPlayer.this.player.getDuration());
                }
                ExoVideoPlayer.this.handler2.postDelayed(this, 25L);
            }
        }, 0L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void stopProgressUpdateReporting() {
        this.handler.removeCallbacksAndMessages(null);
        this.handler2.removeCallbacksAndMessages(null);
    }

    @Override // com.bee7.sdk.adunit.VideoPlayerInterface
    public boolean isVideoAtEnd() {
        return this.player.getDuration() - this.player.getCurrentPosition() <= 2000;
    }

    @Override // com.bee7.sdk.adunit.VideoPlayerInterface
    public void seekToVideonEnd(long millisecondsFromEnd) {
        if (this.player != null) {
            this.player.seekTo(this.player.getDuration() - millisecondsFromEnd);
            this.player.setPlayWhenReady(true);
        } else {
            stopProgressUpdateReporting();
            this.videoCallbackListener.onVideoEnd(getProgress(), false);
        }
    }
}
