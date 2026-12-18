package com.my.target;

import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import com.my.target.ag;
import com.my.target.common.models.AudioData;
import com.my.target.common.models.ImageData;
import com.my.target.common.models.VideoData;
import java.util.ArrayList;

/* JADX INFO: compiled from: MediaBanner.java */
/* JADX INFO: loaded from: classes4.dex */
public final class aj<T extends ag> extends ah {
    public static final boolean DEFAULT_ALLOW_BACK_BUTTON = true;
    public static final boolean DEFAULT_ALLOW_PAUSE = true;
    public static final boolean DEFAULT_ALLOW_REPLAY = true;
    public static final boolean DEFAULT_ALLOW_SEEK = false;
    public static final boolean DEFAULT_ALLOW_SKIP = false;
    public static final boolean DEFAULT_ALLOW_TRACK_CHANGE = false;
    public static final boolean DEFAULT_AUTO_PLAY = true;
    public static final boolean DEFAULT_HAS_CTA = true;
    public static final float DEFAULT_POINT_P = 50.0f;

    @Nullable
    private String adText;

    @Nullable
    private T mediaData;
    private float point;
    private float pointP;

    @Nullable
    private ImageData preview;

    @NonNull
    private final ArrayList<ai> companionBanners = new ArrayList<>();

    @NonNull
    private String closeActionText = "Close";

    @NonNull
    private String replayActionText = am.dd;

    @NonNull
    private String closeDelayActionText = am.de;
    private boolean autoMute = false;
    private boolean showPlayerControls = true;
    private boolean autoPlay = true;
    private boolean hasCtaButton = true;
    private boolean allowReplay = true;
    private boolean allowClose = true;
    private boolean allowSeek = false;
    private boolean allowSkip = false;
    private boolean allowTrackChange = false;
    private boolean allowBackButton = true;
    private boolean allowPause = true;
    private float allowCloseDelay = -1.0f;

    @NonNull
    public static aj<VideoData> newVideoBanner() {
        return newBanner();
    }

    @NonNull
    public static aj<AudioData> newAudioBanner() {
        return newBanner();
    }

    @NonNull
    public static <T extends ag> aj<T> newBanner() {
        return new aj<>();
    }

    private aj() {
    }

    public void setAutoMute(boolean autoMute) {
        this.autoMute = autoMute;
    }

    public void setAutoPlay(boolean autoPlay) {
        this.autoPlay = autoPlay;
    }

    public void setCloseActionText(@NonNull String closeActionText) {
        this.closeActionText = closeActionText;
    }

    public void setHasCtaButton(boolean hasCtaButton) {
        this.hasCtaButton = hasCtaButton;
    }

    public void setPreview(@Nullable ImageData preview) {
        this.preview = preview;
    }

    public void setReplayActionText(@NonNull String replayActionText) {
        this.replayActionText = replayActionText;
    }

    public void setShowPlayerControls(boolean showPlayerControls) {
        this.showPlayerControls = showPlayerControls;
    }

    public void setMediaData(@Nullable T data) {
        this.mediaData = data;
    }

    @Nullable
    public T getMediaData() {
        return this.mediaData;
    }

    @NonNull
    public String getCloseActionText() {
        return this.closeActionText;
    }

    @NonNull
    public String getReplayActionText() {
        return this.replayActionText;
    }

    public boolean isAutoMute() {
        return this.autoMute;
    }

    public boolean isShowPlayerControls() {
        return this.showPlayerControls;
    }

    public boolean isAutoPlay() {
        return this.autoPlay;
    }

    public boolean isHasCtaButton() {
        return this.hasCtaButton;
    }

    @Nullable
    public ImageData getPreview() {
        return this.preview;
    }

    public boolean isAllowReplay() {
        return this.allowReplay;
    }

    public void setAllowReplay(boolean allowReplay) {
        this.allowReplay = allowReplay;
    }

    public void setAllowCloseDelay(float allowCloseDelay) {
        this.allowCloseDelay = allowCloseDelay;
    }

    public float getAllowCloseDelay() {
        return this.allowCloseDelay;
    }

    public void setAllowClose(boolean allowClose) {
        this.allowClose = allowClose;
    }

    public boolean isAllowClose() {
        return this.allowClose;
    }

    public float getPoint() {
        return this.point;
    }

    public float getPointP() {
        return this.pointP;
    }

    public void setPoint(float point) {
        this.point = point;
    }

    public void setPointP(float pointP) {
        this.pointP = pointP;
    }

    @Override // com.my.target.ah
    public int getWidth() {
        if (this.mediaData != null) {
            return this.mediaData.getWidth();
        }
        return 0;
    }

    @Override // com.my.target.ah
    public int getHeight() {
        if (this.mediaData != null) {
            return this.mediaData.getHeight();
        }
        return 0;
    }

    @Nullable
    public String getAdText() {
        return this.adText;
    }

    public void setAdText(@Nullable String adText) {
        this.adText = adText;
    }

    public boolean isAllowSeek() {
        return this.allowSeek;
    }

    public void setAllowSeek(boolean allowSeek) {
        this.allowSeek = allowSeek;
    }

    public boolean isAllowSkip() {
        return this.allowSkip;
    }

    public void setAllowSkip(boolean allowSkip) {
        this.allowSkip = allowSkip;
    }

    public boolean isAllowTrackChange() {
        return this.allowTrackChange;
    }

    public void setAllowTrackChange(boolean allowTrackChange) {
        this.allowTrackChange = allowTrackChange;
    }

    @NonNull
    public ArrayList<ai> getCompanionBanners() {
        return new ArrayList<>(this.companionBanners);
    }

    public void addCompanion(@NonNull ai companionBanner) {
        this.companionBanners.add(companionBanner);
    }

    public boolean isAllowBackButton() {
        return this.allowBackButton;
    }

    public void setAllowBackButton(boolean allowBackButton) {
        this.allowBackButton = allowBackButton;
    }

    public boolean isAllowPause() {
        return this.allowPause;
    }

    public void setAllowPause(boolean allowPause) {
        this.allowPause = allowPause;
    }

    @NonNull
    public String getCloseDelayActionText() {
        return this.closeDelayActionText;
    }

    public void setCloseDelayActionText(@NonNull String closeDelayActionText) {
        this.closeDelayActionText = closeDelayActionText;
    }
}
