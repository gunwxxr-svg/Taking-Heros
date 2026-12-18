package com.my.target;

import android.support.annotation.NonNull;

/* JADX INFO: compiled from: VideoSettings.java */
/* JADX INFO: loaded from: classes4.dex */
public final class am {
    public static final boolean DEFAULT_ALLOW_BACK_BUTTON = true;
    public static final boolean DEFAULT_ALLOW_REPLAY = true;
    public static final float cP = 0.0f;

    @NonNull
    public static final String dc = "Close";

    @NonNull
    public static final String dd = "Replay";

    @NonNull
    public static final String de = "Ad can be skipped after %ds";
    public static final boolean df = false;
    public static final boolean dg = true;
    public static final boolean dh = true;

    @NonNull
    private String closeActionText = "Close";

    @NonNull
    private String replayActionText = dd;

    @NonNull
    private String closeDelayActionText = de;
    private boolean autoMute = false;
    private boolean showPlayerControls = true;
    private boolean allowClose = true;
    private float allowCloseDelay = 0.0f;
    private boolean allowBackButton = true;
    private boolean allowReplay = true;

    @NonNull
    public static am W() {
        return new am();
    }

    private am() {
    }

    @NonNull
    public String getCloseActionText() {
        return this.closeActionText;
    }

    @NonNull
    public String getReplayActionText() {
        return this.replayActionText;
    }

    public boolean isAllowClose() {
        return this.allowClose;
    }

    public boolean isAutoMute() {
        return this.autoMute;
    }

    public boolean isShowPlayerControls() {
        return this.showPlayerControls;
    }

    public void setCloseActionText(@NonNull String closeActionText) {
        this.closeActionText = closeActionText;
    }

    public void setReplayActionText(@NonNull String replayActionText) {
        this.replayActionText = replayActionText;
    }

    public void setAutoMute(boolean autoMute) {
        this.autoMute = autoMute;
    }

    public void setShowPlayerControls(boolean showPlayerControls) {
        this.showPlayerControls = showPlayerControls;
    }

    public void setAllowClose(boolean allowClose) {
        this.allowClose = allowClose;
    }

    public void setAllowCloseDelay(float allowCloseDelay) {
        this.allowCloseDelay = allowCloseDelay;
    }

    public boolean isAllowBackButton() {
        return this.allowBackButton;
    }

    public void setAllowBackButton(boolean allowBackButton) {
        this.allowBackButton = allowBackButton;
    }

    public boolean isAllowReplay() {
        return this.allowReplay;
    }

    public void setAllowReplay(boolean allowReplay) {
        this.allowReplay = allowReplay;
    }

    public float getAllowCloseDelay() {
        return this.allowCloseDelay;
    }

    @NonNull
    public String getCloseDelayActionText() {
        return this.closeDelayActionText;
    }

    public void setCloseDelayActionText(@NonNull String closeDelayActionText) {
        this.closeDelayActionText = closeDelayActionText;
    }
}
