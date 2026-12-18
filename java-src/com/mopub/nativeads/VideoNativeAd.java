package com.mopub.nativeads;

import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.view.View;
import com.mopub.common.Preconditions;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public abstract class VideoNativeAd extends BaseNativeAd implements NativeVideoController.Listener {

    @Nullable
    private String mCallToAction;

    @Nullable
    private String mClickDestinationUrl;

    @NonNull
    private final Map<String, Object> mExtras = new HashMap();

    @Nullable
    private String mIconImageUrl;

    @Nullable
    private String mMainImageUrl;

    @Nullable
    private String mPrivacyInformationIconClickThroughUrl;

    @Nullable
    private String mPrivacyInformationIconImageUrl;

    @Nullable
    private String mText;

    @Nullable
    private String mTitle;

    @Nullable
    private String mVastVideo;

    @Nullable
    public String getTitle() {
        return this.mTitle;
    }

    @Nullable
    public String getText() {
        return this.mText;
    }

    @Nullable
    public String getMainImageUrl() {
        return this.mMainImageUrl;
    }

    @Nullable
    public String getIconImageUrl() {
        return this.mIconImageUrl;
    }

    @Nullable
    public String getClickDestinationUrl() {
        return this.mClickDestinationUrl;
    }

    @Nullable
    public String getVastVideo() {
        return this.mVastVideo;
    }

    @Nullable
    public String getCallToAction() {
        return this.mCallToAction;
    }

    @Nullable
    public String getPrivacyInformationIconClickThroughUrl() {
        return this.mPrivacyInformationIconClickThroughUrl;
    }

    @Nullable
    public String getPrivacyInformationIconImageUrl() {
        return this.mPrivacyInformationIconImageUrl;
    }

    @Nullable
    public final Object getExtra(@NonNull String key) {
        if (Preconditions.NoThrow.checkNotNull(key, "getExtra key is not allowed to be null")) {
            return this.mExtras.get(key);
        }
        return null;
    }

    public final Map<String, Object> getExtras() {
        return this.mExtras;
    }

    public void setTitle(@Nullable String title) {
        this.mTitle = title;
    }

    public void setText(@Nullable String text) {
        this.mText = text;
    }

    public void setMainImageUrl(@Nullable String mainImageUrl) {
        this.mMainImageUrl = mainImageUrl;
    }

    public void setIconImageUrl(@Nullable String iconImageUrl) {
        this.mIconImageUrl = iconImageUrl;
    }

    public void setClickDestinationUrl(@Nullable String clickDestinationUrl) {
        this.mClickDestinationUrl = clickDestinationUrl;
    }

    public void setVastVideo(String vastVideo) {
        this.mVastVideo = vastVideo;
    }

    public void setCallToAction(@Nullable String callToAction) {
        this.mCallToAction = callToAction;
    }

    public void setPrivacyInformationIconClickThroughUrl(@Nullable String privacyInformationIconClickThroughUrl) {
        this.mPrivacyInformationIconClickThroughUrl = privacyInformationIconClickThroughUrl;
    }

    public void setPrivacyInformationIconImageUrl(@Nullable String privacyInformationIconImageUrl) {
        this.mPrivacyInformationIconImageUrl = privacyInformationIconImageUrl;
    }

    public final void addExtra(@NonNull String key, @Nullable Object value) {
        if (Preconditions.NoThrow.checkNotNull(key, "addExtra key is not allowed to be null")) {
            this.mExtras.put(key, value);
        }
    }

    @Override // com.mopub.nativeads.BaseNativeAd
    public void prepare(@NonNull View view) {
    }

    @Override // com.mopub.nativeads.BaseNativeAd
    public void clear(@NonNull View view) {
    }

    @Override // com.mopub.nativeads.BaseNativeAd
    public void destroy() {
    }

    public void render(@NonNull MediaLayout mediaLayout) {
    }
}
