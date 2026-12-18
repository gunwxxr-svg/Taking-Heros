package com.my.target;

import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import com.my.target.common.NavigationType;
import com.my.target.common.models.ImageData;

/* JADX INFO: compiled from: AdBanner.java */
/* JADX INFO: loaded from: classes4.dex */
public abstract class ah {
    public static final String DEFAULT_CTA_TEXT_STORE = "Install";
    public static final String DEFAULT_CTA_TEXT_WEB = "Visit";
    public static final boolean DEFAULT_OPEN_IN_BROWSER = false;
    public static final int DEFAULT_TIMEOUT = 60;
    public static final boolean DEFAULT_USE_DIRECT_LINK = false;
    public static final boolean DEFAULT_USE_PLAY_STORE_ACTION = false;

    @Nullable
    protected String bundleId;

    @Nullable
    protected String ctaText;

    @Nullable
    protected String deeplink;
    protected float duration;
    protected int height;

    @Nullable
    protected ImageData icon;

    @Nullable
    protected ImageData image;
    protected float rating;

    @Nullable
    protected String trackingLink;

    @Nullable
    protected String urlscheme;
    protected boolean usePlayStoreAction;
    protected int votes;
    protected int width;

    @NonNull
    private final ar statHolder = ar.ab();

    @NonNull
    protected String description = "";

    @NonNull
    protected String title = "";

    @NonNull
    protected String disclaimer = "";

    @NonNull
    protected String ageRestrictions = "";

    @NonNull
    protected String category = "";

    @NonNull
    protected String subCategory = "";

    @NonNull
    protected String domain = "";

    @NonNull
    protected String navigationType = NavigationType.WEB;

    @NonNull
    protected String advertisingLabel = "";

    @NonNull
    protected af clickArea = af.cd;
    protected boolean openInBrowser = false;
    protected boolean directLink = false;
    protected int timeout = 60;

    @NonNull
    protected String type = "";

    @NonNull
    protected String id = "";

    /* JADX INFO: compiled from: AdBanner.java */
    /* JADX INFO: loaded from: classes5.dex */
    public interface a {
        public static final String bn = "mraid";
        public static final String cG = "teaser";
        public static final String cH = "banner";
        public static final String cI = "promo";
        public static final String cJ = "video";
        public static final String cK = "audio";
        public static final String cL = "html";
        public static final String cM = "companion";
        public static final String cN = "statistics";
        public static final String cO = "additionalData";
        public static final String i = "fullscreen";
    }

    protected ah() {
    }

    public void setIcon(@Nullable ImageData icon) {
        this.icon = icon;
    }

    public void setImage(@Nullable ImageData image) {
        this.image = image;
    }

    public void setType(@NonNull String type) {
        this.type = type;
    }

    @NonNull
    public String getAgeRestrictions() {
        return this.ageRestrictions;
    }

    public void setAgeRestrictions(@NonNull String ageRestrictions) {
        this.ageRestrictions = ageRestrictions;
    }

    @Nullable
    public String getBundleId() {
        return this.bundleId;
    }

    public void setBundleId(@Nullable String bundleId) {
        this.bundleId = bundleId;
    }

    @NonNull
    public String getCategory() {
        return this.category;
    }

    public void setCategory(@NonNull String category) {
        this.category = category;
    }

    @NonNull
    public String getCtaText() {
        if (this.ctaText == null) {
            if ("store".equals(this.navigationType)) {
                return DEFAULT_CTA_TEXT_STORE;
            }
            return DEFAULT_CTA_TEXT_WEB;
        }
        return this.ctaText;
    }

    public void setCtaText(@NonNull String ctaText) {
        this.ctaText = ctaText;
    }

    @Nullable
    public String getDeeplink() {
        return this.deeplink;
    }

    public void setDeeplink(@Nullable String deeplink) {
        this.deeplink = deeplink;
    }

    @NonNull
    public String getDescription() {
        return this.description;
    }

    public void setDescription(@NonNull String description) {
        this.description = description;
    }

    @NonNull
    public String getDisclaimer() {
        return this.disclaimer;
    }

    public void setDisclaimer(@NonNull String disclaimer) {
        this.disclaimer = disclaimer;
    }

    @NonNull
    public String getDomain() {
        return this.domain;
    }

    public void setDomain(@NonNull String domain) {
        this.domain = domain;
    }

    public int getHeight() {
        return this.height;
    }

    public void setHeight(int height) {
        this.height = height;
    }

    @Nullable
    public ImageData getIcon() {
        return this.icon;
    }

    @NonNull
    public String getId() {
        return this.id;
    }

    public void setId(@NonNull String id) {
        this.id = id;
    }

    @Nullable
    public ImageData getImage() {
        return this.image;
    }

    @NonNull
    public String getNavigationType() {
        return this.navigationType;
    }

    public void setNavigationType(@NonNull String navigationType) {
        this.navigationType = navigationType;
    }

    public float getRating() {
        return this.rating;
    }

    public void setRating(float rating) {
        this.rating = rating;
    }

    @NonNull
    public String getSubCategory() {
        return this.subCategory;
    }

    public void setSubCategory(@NonNull String subCategory) {
        this.subCategory = subCategory;
    }

    public int getTimeout() {
        return this.timeout;
    }

    public void setTimeout(int timeout) {
        this.timeout = timeout;
    }

    @NonNull
    public String getTitle() {
        return this.title;
    }

    public void setTitle(@NonNull String title) {
        this.title = title;
    }

    @Nullable
    public String getTrackingLink() {
        return this.trackingLink;
    }

    public void setTrackingLink(@Nullable String trackingLink) {
        this.trackingLink = trackingLink;
    }

    @NonNull
    public String getType() {
        return this.type;
    }

    @Nullable
    public String getUrlscheme() {
        return this.urlscheme;
    }

    public void setUrlscheme(@Nullable String urlscheme) {
        this.urlscheme = urlscheme;
    }

    public int getVotes() {
        return this.votes;
    }

    public void setVotes(int votes) {
        this.votes = votes;
    }

    public int getWidth() {
        return this.width;
    }

    public void setWidth(int width) {
        this.width = width;
    }

    public boolean isDirectLink() {
        return this.directLink;
    }

    public void setDirectLink(boolean directLink) {
        this.directLink = directLink;
    }

    public boolean isOpenInBrowser() {
        return this.openInBrowser;
    }

    public void setOpenInBrowser(boolean openInBrowser) {
        this.openInBrowser = openInBrowser;
    }

    public boolean isUsePlayStoreAction() {
        return this.usePlayStoreAction;
    }

    public void setUsePlayStoreAction(boolean usePlayStoreAction) {
        this.usePlayStoreAction = usePlayStoreAction;
    }

    @NonNull
    public ar getStatHolder() {
        return this.statHolder;
    }

    public void setAdvertisingLabel(@NonNull String advertisingLabel) {
        this.advertisingLabel = advertisingLabel;
    }

    @NonNull
    public String getAdvertisingLabel() {
        return this.advertisingLabel;
    }

    public float getDuration() {
        return this.duration;
    }

    public void setDuration(float duration) {
        this.duration = duration;
    }

    public void setClickArea(@NonNull af clickArea) {
        this.clickArea = clickArea;
    }

    @NonNull
    public af getClickArea() {
        return this.clickArea;
    }
}
