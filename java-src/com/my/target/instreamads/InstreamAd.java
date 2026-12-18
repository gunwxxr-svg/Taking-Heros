package com.my.target.instreamads;

import android.content.Context;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import com.my.target.aj;
import com.my.target.al;
import com.my.target.b;
import com.my.target.ci;
import com.my.target.common.BaseAd;
import com.my.target.common.models.VideoData;
import com.my.target.core.engines.j;
import com.my.target.fn;
import com.my.target.fq;
import com.my.target.fr;
import com.my.target.g;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes4.dex */
public final class InstreamAd extends BaseAd {
    private static final int DEFAULT_LOADING_TIMEOUT_SECONDS = 10;
    private static final int MIN_LOADING_TIMEOUT_SECONDS = 5;

    @NonNull
    private final Context context;

    @Nullable
    private j engine;
    private boolean isFullscreen;

    @Nullable
    private InstreamAdListener listener;

    @NonNull
    private final AtomicBoolean loadOnce;
    private int loadingTimeoutSeconds;

    @Nullable
    private float[] midpoints;

    @Nullable
    private InstreamAdPlayer player;

    @Nullable
    private fq section;

    @Nullable
    private float[] userMidpoints;
    private float videoDuration;
    private float volume;

    /* JADX INFO: loaded from: classes3.dex */
    public interface InstreamAdListener {
        void onBannerComplete(@NonNull InstreamAd instreamAd, @NonNull InstreamAdBanner instreamAdBanner);

        void onBannerStart(@NonNull InstreamAd instreamAd, @NonNull InstreamAdBanner instreamAdBanner);

        void onBannerTimeLeftChange(float f, float f2, @NonNull InstreamAd instreamAd);

        void onComplete(@NonNull String str, @NonNull InstreamAd instreamAd);

        void onError(@NonNull String str, @NonNull InstreamAd instreamAd);

        void onLoad(@NonNull InstreamAd instreamAd);

        void onNoAd(@NonNull String str, @NonNull InstreamAd instreamAd);
    }

    public InstreamAd(int slotId, @NonNull Context context) {
        super(slotId, b.a.m);
        this.loadOnce = new AtomicBoolean();
        this.loadingTimeoutSeconds = 10;
        this.volume = 1.0f;
        this.context = context;
        setTrackingEnvironmentEnabled(false);
        g.c("InstreamAd created. Version: 5.1.0");
    }

    @Nullable
    public final InstreamAdListener getListener() {
        return this.listener;
    }

    public final void setListener(@Nullable InstreamAdListener listener) {
        this.listener = listener;
    }

    public final int getLoadingTimeout() {
        return this.loadingTimeoutSeconds;
    }

    public final void setLoadingTimeout(int loadingTimeout) {
        if (loadingTimeout < 5) {
            g.a("unable to set ad loading timeout < 5, set to 5 seconds");
            this.loadingTimeoutSeconds = 5;
        } else {
            g.a("ad loading timeout set to " + loadingTimeout + " seconds");
            this.loadingTimeoutSeconds = loadingTimeout;
        }
        if (this.engine != null) {
            this.engine.setLoadingTimeoutSeconds(this.loadingTimeoutSeconds);
        }
    }

    public final int getVideoQuality() {
        return this.adConfig.getVideoQuality();
    }

    public final void setVideoQuality(int videoQuality) {
        this.adConfig.setVideoQuality(videoQuality);
    }

    @Nullable
    public final InstreamAdPlayer getPlayer() {
        return this.player;
    }

    public final void setPlayer(@Nullable InstreamAdPlayer player) {
        this.player = player;
        if (this.engine != null) {
            this.engine.setPlayer(player);
        }
    }

    public final void swapPlayer(@Nullable InstreamAdPlayer player) {
        this.player = player;
        if (this.engine != null) {
            this.engine.swapPlayer(player);
        }
    }

    public final boolean isFullscreen() {
        return this.isFullscreen;
    }

    public final void setFullscreen(boolean fullscreen) {
        this.isFullscreen = fullscreen;
        if (this.engine != null) {
            this.engine.setFullscreen(fullscreen);
        }
    }

    public final float getVolume() {
        return this.engine != null ? this.engine.getVolume() : this.volume;
    }

    public final void setVolume(float volume) {
        if (Float.compare(volume, 0.0f) < 0 || Float.compare(volume, 1.0f) > 0) {
            g.a("unable to set volume" + volume + ", volume must be in range [0..1]");
            return;
        }
        this.volume = volume;
        if (this.engine != null) {
            this.engine.setVolume(volume);
        }
    }

    @NonNull
    public final float[] getMidPoints() {
        return this.midpoints == null ? new float[0] : (float[]) this.midpoints.clone();
    }

    public final void load() {
        if (!this.loadOnce.compareAndSet(false, true)) {
            g.b(this + " instance just loaded once, don't call load() more than one time per instance");
        } else {
            fn.newFactory(this.adConfig, this.loadingTimeoutSeconds).a(new fn.b() { // from class: com.my.target.instreamads.InstreamAd.1
                @Override // com.my.target.c.b
                /* JADX INFO: renamed from: onResult, reason: merged with bridge method [inline-methods] */
                public void b(@Nullable fq result, @Nullable String error) {
                    InstreamAd.this.handleResult(result, error);
                }
            }).a(this.context);
        }
    }

    public final void configureMidpoints(float videoDuration) {
        configureMidpoints(videoDuration, null);
    }

    public final void configureMidpoints(float videoDuration, @Nullable float[] midpoints) {
        al<VideoData> alVarA;
        if (videoDuration <= 0.0f) {
            g.a("midpoints are not configured, duration is not set or <= zero");
            return;
        }
        if (this.midpoints != null) {
            g.a("midpoints already configured");
            return;
        }
        this.userMidpoints = midpoints;
        this.videoDuration = videoDuration;
        if (this.section != null && (alVarA = this.section.a(al.a.db)) != null) {
            this.midpoints = ci.a(alVarA, this.userMidpoints, videoDuration);
            if (this.engine != null) {
                this.engine.setMidpoints(this.midpoints);
            }
        }
    }

    public final void configureMidpointsPercents(float videoDuration, @Nullable float[] midpointsPercents) {
        if (midpointsPercents == null) {
            configureMidpoints(videoDuration);
        } else {
            configureMidpoints(videoDuration, ci.a(videoDuration, midpointsPercents));
        }
    }

    public final void useDefaultPlayer() {
        setPlayer(new fr(this.context, (byte) 0));
    }

    public final void pause() {
        if (this.engine != null) {
            this.engine.pause();
        }
    }

    public final void resume() {
        if (this.engine != null) {
            this.engine.resume();
        }
    }

    public final void stop() {
        if (this.engine != null) {
            this.engine.stop();
        }
    }

    public final void skip() {
        if (this.engine != null) {
            this.engine.skip();
        }
    }

    public final void skipBanner() {
        if (this.engine != null) {
            this.engine.skipBanner();
        }
    }

    public final void handleClick() {
        if (this.engine != null) {
            this.engine.handleClick();
        }
    }

    public final void destroy() {
        this.listener = null;
        if (this.engine != null) {
            this.engine.destroy();
        }
    }

    public final void startPreroll() {
        start(al.a.cY);
    }

    public final void startPostroll() {
        start("postroll");
    }

    public final void startPauseroll() {
        start(al.a.da);
    }

    public final void startMidroll(float point) {
        if (this.engine == null) {
            g.a("Unable to start ad: not loaded yet");
        } else if (this.engine.getPlayer() == null) {
            g.a("Unable to start ad: player has not set");
        } else {
            this.engine.startMidroll(point);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleResult(@Nullable fq result, @Nullable String error) {
        if (this.listener != null) {
            if (result == null || !result.hasContent()) {
                InstreamAdListener instreamAdListener = this.listener;
                if (error == null) {
                    error = "no ad";
                }
                instreamAdListener.onNoAd(error, this);
                return;
            }
            this.section = result;
            this.engine = j.a(this, this.section, this.adConfig);
            this.engine.setLoadingTimeoutSeconds(this.loadingTimeoutSeconds);
            this.engine.setVolume(this.volume);
            if (this.player != null) {
                this.engine.setPlayer(this.player);
            }
            configureMidpoints(this.videoDuration, this.userMidpoints);
            this.listener.onLoad(this);
        }
    }

    private void start(@NonNull String sectionName) {
        if (this.engine == null) {
            g.a("Unable to start ad: not loaded yet");
        } else if (this.engine.getPlayer() == null) {
            g.a("Unable to start ad: player has not set");
        } else {
            this.engine.start(sectionName);
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    public static final class InstreamAdBanner {
        public final boolean allowClose;
        public final float allowCloseDelay;
        public final boolean allowPause;

        @Nullable
        public final String ctaText;
        public final float duration;
        public final int videoHeight;
        public final int videoWidth;

        @NonNull
        public static InstreamAdBanner newBanner(@NonNull aj mediaBanner) {
            return new InstreamAdBanner(mediaBanner.isAllowClose(), mediaBanner.getAllowCloseDelay(), mediaBanner.getDuration(), mediaBanner.getWidth(), mediaBanner.getHeight(), mediaBanner.getCtaText(), mediaBanner.isAllowPause());
        }

        private InstreamAdBanner(boolean allowClose, float allowCloseDelay, float duration, int width, int height, @Nullable String ctaText, boolean allowPause) {
            this.allowClose = allowClose;
            this.allowCloseDelay = allowCloseDelay;
            this.duration = duration;
            this.videoHeight = height;
            this.videoWidth = width;
            this.ctaText = ctaText;
            this.allowPause = allowPause;
        }
    }
}
