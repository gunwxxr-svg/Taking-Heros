package com.my.target.instreamads;

import android.content.Context;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import com.my.target.ai;
import com.my.target.aj;
import com.my.target.al;
import com.my.target.b;
import com.my.target.ci;
import com.my.target.common.BaseAd;
import com.my.target.common.models.AudioData;
import com.my.target.core.engines.i;
import com.my.target.fj;
import com.my.target.fm;
import com.my.target.g;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes2.dex */
public final class InstreamAudioAd extends BaseAd {
    private static final int DEFAULT_LOADING_TIMEOUT_SECONDS = 10;
    private static final int MIN_LOADING_TIMEOUT_SECONDS = 5;
    private float audioDuration;

    @NonNull
    private final Context context;

    @Nullable
    private i engine;

    @Nullable
    private InstreamAudioAdListener listener;

    @NonNull
    private final AtomicBoolean loadOnce;
    private int loadingTimeoutSeconds;

    @Nullable
    private float[] midpoints;

    @Nullable
    private InstreamAudioAdPlayer player;

    @Nullable
    private fm section;

    @Nullable
    private float[] userMidpoints;
    private float volume;

    /* JADX INFO: loaded from: classes4.dex */
    public interface InstreamAudioAdListener {
        void onBannerComplete(@NonNull InstreamAudioAd instreamAudioAd, @NonNull InstreamAudioAdBanner instreamAudioAdBanner);

        void onBannerStart(@NonNull InstreamAudioAd instreamAudioAd, @NonNull InstreamAudioAdBanner instreamAudioAdBanner);

        void onBannerTimeLeftChange(float f, float f2, @NonNull InstreamAudioAd instreamAudioAd);

        void onComplete(@NonNull String str, @NonNull InstreamAudioAd instreamAudioAd);

        void onError(@NonNull String str, @NonNull InstreamAudioAd instreamAudioAd);

        void onLoad(@NonNull InstreamAudioAd instreamAudioAd);

        void onNoAd(@NonNull String str, @NonNull InstreamAudioAd instreamAudioAd);
    }

    public InstreamAudioAd(int slotId, @NonNull Context context) {
        super(slotId, b.a.n);
        this.loadOnce = new AtomicBoolean();
        this.loadingTimeoutSeconds = 10;
        this.volume = 1.0f;
        this.context = context;
        setTrackingEnvironmentEnabled(false);
        g.c("InstreamAudioAd created. Version: 5.1.0");
    }

    @Nullable
    public final InstreamAudioAdListener getListener() {
        return this.listener;
    }

    public final void setListener(@Nullable InstreamAudioAdListener listener) {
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

    @Nullable
    public final InstreamAudioAdPlayer getPlayer() {
        return this.player;
    }

    public final void setPlayer(@Nullable InstreamAudioAdPlayer player) {
        this.player = player;
        if (this.engine != null) {
            this.engine.setPlayer(player);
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
            fj.newFactory(this.adConfig, this.loadingTimeoutSeconds).a(new fj.b() { // from class: com.my.target.instreamads.InstreamAudioAd.1
                @Override // com.my.target.c.b
                /* JADX INFO: renamed from: onResult, reason: merged with bridge method [inline-methods] */
                public void b(@Nullable fm result, @Nullable String error) {
                    InstreamAudioAd.this.handleResult(result, error);
                }
            }).a(this.context);
        }
    }

    public final void configureMidpoints(float audioDuration) {
        configureMidpoints(audioDuration, null);
    }

    public final void configureMidpoints(float audioDuration, @Nullable float[] midpoints) {
        al<AudioData> alVarA;
        if (audioDuration <= 0.0f) {
            g.a("midpoints are not configured, duration is not set or <= zero");
            return;
        }
        if (this.midpoints != null) {
            g.a("midpoints already configured");
            return;
        }
        this.userMidpoints = midpoints;
        this.audioDuration = audioDuration;
        if (this.section != null && (alVarA = this.section.a(al.a.db)) != null) {
            this.midpoints = ci.a(alVarA, this.userMidpoints, audioDuration);
            if (this.engine != null) {
                this.engine.setMidpoints(this.midpoints);
            }
        }
    }

    public final void configureMidpointsPercents(float audioDuration, @Nullable float[] midpointsPercents) {
        if (midpointsPercents == null) {
            configureMidpoints(audioDuration);
        } else {
            configureMidpoints(audioDuration, ci.a(audioDuration, midpointsPercents));
        }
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

    public final void handleCompanionClick(@NonNull InstreamAdCompanionBanner instreamAdCompanionBanner) {
        if (this.engine != null) {
            this.engine.handleCompanionClick(instreamAdCompanionBanner);
        }
    }

    public final void handleCompanionClick(@NonNull InstreamAdCompanionBanner instreamAdCompanionBanner, @NonNull Context context) {
        if (this.engine != null) {
            this.engine.handleCompanionClick(instreamAdCompanionBanner, context);
        }
    }

    public final void handleCompanionShow(@NonNull InstreamAdCompanionBanner instreamAdCompanionBanner) {
        if (this.engine != null) {
            this.engine.handleCompanionShow(instreamAdCompanionBanner);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleResult(@Nullable fm result, @Nullable String error) {
        if (this.listener != null) {
            if (result == null || !result.hasContent()) {
                InstreamAudioAdListener instreamAudioAdListener = this.listener;
                if (error == null) {
                    error = "no ad";
                }
                instreamAudioAdListener.onNoAd(error, this);
                return;
            }
            this.section = result;
            this.engine = i.a(this, this.section, this.adConfig);
            this.engine.setLoadingTimeoutSeconds(this.loadingTimeoutSeconds);
            this.engine.setVolume(this.volume);
            if (this.player != null) {
                this.engine.setPlayer(this.player);
            }
            configureMidpoints(this.audioDuration, this.userMidpoints);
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

    /* JADX INFO: loaded from: classes.dex */
    public static final class InstreamAdCompanionBanner {

        @Nullable
        public final String adSlotID;

        @Nullable
        public final String apiFramework;
        public final int assetHeight;
        public final int assetWidth;
        public final int expandedHeight;
        public final int expandedWidth;
        public final int height;

        @Nullable
        public final String htmlResource;

        @Nullable
        public final String iframeResource;

        @Nullable
        public final String required;

        @Nullable
        public final String staticResource;
        public final int width;

        @NonNull
        public static InstreamAdCompanionBanner newBanner(@NonNull ai companionBanner) {
            return new InstreamAdCompanionBanner(companionBanner.getWidth(), companionBanner.getHeight(), companionBanner.getAssetWidth(), companionBanner.getAssetHeight(), companionBanner.getExpandedWidth(), companionBanner.getExpandedHeight(), companionBanner.getStaticResource(), companionBanner.getIframeResource(), companionBanner.getHtmlResource(), companionBanner.getApiFramework(), companionBanner.getAdSlotID(), companionBanner.getRequired());
        }

        private InstreamAdCompanionBanner(int width, int height, int assetWidth, int assetHeight, int expandedWidth, int expandedHeight, @Nullable String staticResource, @Nullable String iframeResource, @Nullable String htmlResource, @Nullable String apiFramework, @Nullable String adSlotID, @Nullable String required) {
            this.width = width;
            this.height = height;
            this.assetWidth = assetWidth;
            this.assetHeight = assetHeight;
            this.expandedWidth = expandedWidth;
            this.expandedHeight = expandedHeight;
            this.staticResource = staticResource;
            this.iframeResource = iframeResource;
            this.htmlResource = htmlResource;
            this.apiFramework = apiFramework;
            this.adSlotID = adSlotID;
            this.required = required;
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    public static final class InstreamAudioAdBanner {

        @Nullable
        public final String adText;
        public final boolean allowPause;
        public final boolean allowSeek;
        public final boolean allowSkip;
        public final boolean allowTrackChange;

        @NonNull
        public final List<InstreamAdCompanionBanner> companionBanners;
        public final float duration;

        @NonNull
        public static InstreamAudioAdBanner newBanner(@NonNull aj<AudioData> mediaBanner) {
            ArrayList arrayList = new ArrayList();
            Iterator<ai> it = mediaBanner.getCompanionBanners().iterator();
            while (it.hasNext()) {
                arrayList.add(InstreamAdCompanionBanner.newBanner(it.next()));
            }
            return new InstreamAudioAdBanner(mediaBanner.isAllowSeek(), mediaBanner.isAllowSkip(), mediaBanner.isAllowTrackChange(), mediaBanner.getDuration(), mediaBanner.getAdText(), mediaBanner.isAllowPause(), arrayList);
        }

        private InstreamAudioAdBanner(boolean allowSeek, boolean allowSkip, boolean allowTrackChange, float duration, @Nullable String adText, boolean allowPause, @NonNull List<InstreamAdCompanionBanner> companionBanners) {
            this.allowSeek = allowSeek;
            this.allowSkip = allowSkip;
            this.allowPause = allowPause;
            this.allowTrackChange = allowTrackChange;
            this.duration = duration;
            this.adText = adText;
            this.companionBanners = companionBanners;
        }
    }
}
