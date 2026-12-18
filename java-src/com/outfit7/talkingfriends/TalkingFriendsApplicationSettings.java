package com.outfit7.talkingfriends;

import android.app.Activity;
import android.view.SurfaceView;
import android.widget.ImageView;
import com.outfit7.engine.soundProcessing.SoundProcessingSettings;
import com.outfit7.talkingfriends.settings.BaseSettings;

/* JADX INFO: loaded from: classes.dex */
public class TalkingFriendsApplicationSettings {
    public String adProviderIdInmobi;
    public String adProviderIdMillennialMedia;
    private String appName;
    private String appNameCompact;
    private String appNameCompactShort;
    private String assetsURLPrefixFallback;
    private ImageView backgroundView;
    private String currencyName;
    private int effectiveSamplingRate;
    private String facebookApiKey;
    private String facebookApiSecret;
    private String facebookAppId;
    private String facebookPageId;
    private String flurryApiKey;
    private MainProxy mainActivity;
    private Activity mainActivityLegacy;
    private String sampleImage;
    private BaseSettings settings;
    private SoundProcessingSettings soundProcessingSettings;
    private SurfaceView surface;
    public String udidHashPrefix;
    public String udidPrefix;
    public boolean showFacebookLike = false;
    public boolean showGridOnStartup = true;
    private boolean inDebugMode = false;
    private boolean violenceAllowed = true;

    public String getFacebookAppId() {
        return this.facebookAppId;
    }

    public void setFacebookAppId(String facebookAppId) {
        this.facebookAppId = facebookAppId;
    }

    public SurfaceView getSurface() {
        return this.surface;
    }

    public void setSurface(SurfaceView surface) {
        this.surface = surface;
    }

    public String getAppNameCompact() {
        return this.appNameCompact;
    }

    public void setAppNameCompact(String appNameCompact) {
        this.appNameCompact = appNameCompact;
    }

    public String getAppNameCompactShort() {
        return this.appNameCompactShort;
    }

    public void setAppNameCompactShort(String appNameCompactShort) {
        this.appNameCompactShort = appNameCompactShort;
    }

    public ImageView getBackgroundView() {
        return this.backgroundView;
    }

    public void setBackgroundView(ImageView backgroundView) {
        this.backgroundView = backgroundView;
    }

    public MainProxy getMainActivity() {
        return this.mainActivity;
    }

    public Activity getMainActivityLegacy() {
        return this.mainActivityLegacy;
    }

    public void setMainActivity(MainProxy mainActivity) {
        this.mainActivity = mainActivity;
    }

    public void setMainActivityLegacy(Activity mainActivityLegacy) {
        this.mainActivityLegacy = mainActivityLegacy;
    }

    public BaseSettings getSettings() {
        return this.settings;
    }

    public void setSettings(BaseSettings settings) {
        this.settings = settings;
    }

    public String getFacebookApiKey() {
        return this.facebookApiKey;
    }

    public void setFacebookApiKey(String facebookApiKey) {
        this.facebookApiKey = facebookApiKey;
    }

    public String getFacebookApiSecret() {
        return this.facebookApiSecret;
    }

    public void setFacebookApiSecret(String facebookApiSecret) {
        this.facebookApiSecret = facebookApiSecret;
    }

    public String getFacebookPageId() {
        return this.facebookPageId;
    }

    public void setFacebookPageId(String facebookPageId) {
        this.facebookPageId = facebookPageId;
    }

    public String getFlurryApiKey() {
        return this.flurryApiKey;
    }

    public void setFlurryApiKey(String flurryApiKey) {
        this.flurryApiKey = flurryApiKey;
    }

    public String getSampleImage() {
        return this.sampleImage;
    }

    public void setSampleImage(String sampleImage) {
        this.sampleImage = sampleImage;
    }

    public String getAppName() {
        return this.appName;
    }

    public void setAppName(String appName) {
        this.appName = appName;
    }

    public String getAssetsURLPrefixFallback() {
        return this.assetsURLPrefixFallback;
    }

    public void setAssetsURLPrefixFallback(String assetsURLPrefixFallback) {
        this.assetsURLPrefixFallback = assetsURLPrefixFallback;
    }

    public SoundProcessingSettings getSoundProcessingSettings() {
        return this.soundProcessingSettings;
    }

    public void setSoundProcessingSettings(SoundProcessingSettings soundProcessingSettings) {
        this.soundProcessingSettings = soundProcessingSettings;
    }

    public boolean isInDebugMode() {
        return this.inDebugMode;
    }

    public void setInDebugMode(boolean inDebugMode) {
        this.inDebugMode = inDebugMode;
    }

    public boolean isViolenceAllowed() {
        return this.violenceAllowed;
    }

    public void setViolenceAllowed(boolean violenceAllowed) {
        this.violenceAllowed = violenceAllowed;
    }

    public TalkingFriendsApplicationSettings setEffectiveSamplingRate(int samplingRate) {
        this.effectiveSamplingRate = samplingRate;
        return this;
    }

    public int getEffectiveSamplingRate() {
        return this.effectiveSamplingRate;
    }

    public void setCurrencyName(String currencyName) {
        this.currencyName = currencyName;
    }

    public String getCurrencyName() {
        return this.currencyName;
    }
}
