package com.my.target.nativeads.banners;

import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import com.my.target.common.models.ImageData;
import com.my.target.core.models.banners.i;

/* JADX INFO: loaded from: classes4.dex */
public class NativeAppwallBanner {
    private final boolean appInstalled;

    @Nullable
    private final ImageData bubbleIcon;

    @Nullable
    private final String bubbleId;
    private final int coins;

    @Nullable
    private final ImageData coinsIcon;
    private final int coinsIconBgColor;
    private final int coinsIconTextColor;

    @Nullable
    private final ImageData crossNotifIcon;

    @NonNull
    private final String description;

    @Nullable
    private final ImageData gotoAppIcon;
    private boolean hasNotification;

    @Nullable
    private final ImageData icon;

    @NonNull
    private final String id;
    private final boolean isBanner;
    private final boolean isItemHighlight;
    private final boolean isMain;
    private final boolean isRequireCategoryHighlight;
    private final boolean isRequireWifi;
    private final boolean isSubItem;

    @Nullable
    private final ImageData itemHighlightIcon;

    @Nullable
    private final ImageData labelIcon;

    @Nullable
    private final String labelType;
    private final int mrgsId;

    @Nullable
    private final String paidType;
    private final float rating;

    @Nullable
    private final String status;

    @Nullable
    private final ImageData statusIcon;

    @NonNull
    private final String title;
    private final int votes;

    @NonNull
    public static NativeAppwallBanner newBanner(@NonNull i nativeBanner) {
        return new NativeAppwallBanner(nativeBanner);
    }

    private NativeAppwallBanner(@NonNull i nativeBanner) {
        this.id = nativeBanner.getId();
        this.description = nativeBanner.getDescription();
        this.title = nativeBanner.getTitle();
        this.bubbleId = nativeBanner.getBubbleId();
        this.labelType = nativeBanner.getLabelType();
        this.status = nativeBanner.getStatus();
        this.paidType = nativeBanner.getPaidType();
        this.mrgsId = nativeBanner.getMrgsId();
        this.coins = nativeBanner.getCoins();
        this.coinsIconBgColor = nativeBanner.getCoinsIconBgColor();
        this.coinsIconTextColor = nativeBanner.getCoinsIconTextColor();
        this.votes = nativeBanner.getVotes();
        this.rating = nativeBanner.getRating();
        this.hasNotification = nativeBanner.isHasNotification();
        this.isMain = nativeBanner.isMain();
        this.isRequireCategoryHighlight = nativeBanner.isRequireCategoryHighlight();
        this.isItemHighlight = nativeBanner.isItemHighlight();
        this.isBanner = nativeBanner.isBanner();
        this.isRequireWifi = nativeBanner.isRequireWifi();
        this.isSubItem = nativeBanner.isSubItem();
        this.appInstalled = nativeBanner.isAppInstalled();
        this.icon = nativeBanner.getIcon();
        this.coinsIcon = nativeBanner.getCoinsIcon();
        this.labelIcon = nativeBanner.getLabelIcon();
        this.gotoAppIcon = nativeBanner.getGotoAppIcon();
        this.statusIcon = nativeBanner.getStatusIcon();
        this.bubbleIcon = nativeBanner.getBubbleIcon();
        this.itemHighlightIcon = nativeBanner.getItemHighlightIcon();
        this.crossNotifIcon = nativeBanner.getCrossNotifIcon();
    }

    @NonNull
    public String getId() {
        return this.id;
    }

    @NonNull
    public String getDescription() {
        return this.description;
    }

    @NonNull
    public String getTitle() {
        return this.title;
    }

    @Nullable
    public String getBubbleId() {
        return this.bubbleId;
    }

    @Nullable
    public String getLabelType() {
        return this.labelType;
    }

    @Nullable
    public String getStatus() {
        return this.status;
    }

    @Nullable
    public String getPaidType() {
        return this.paidType;
    }

    public int getMrgsId() {
        return this.mrgsId;
    }

    public int getCoins() {
        return this.coins;
    }

    public int getCoinsIconBgColor() {
        return this.coinsIconBgColor;
    }

    public int getCoinsIconTextColor() {
        return this.coinsIconTextColor;
    }

    public int getVotes() {
        return this.votes;
    }

    public float getRating() {
        return this.rating;
    }

    public boolean isHasNotification() {
        return this.hasNotification;
    }

    public boolean isMain() {
        return this.isMain;
    }

    public boolean isRequireCategoryHighlight() {
        return this.isRequireCategoryHighlight;
    }

    public boolean isItemHighlight() {
        return this.isItemHighlight;
    }

    public boolean isBanner() {
        return this.isBanner;
    }

    public boolean isRequireWifi() {
        return this.isRequireWifi;
    }

    public boolean isSubItem() {
        return this.isSubItem;
    }

    public boolean isAppInstalled() {
        return this.appInstalled;
    }

    @Nullable
    public ImageData getIcon() {
        return this.icon;
    }

    @Nullable
    public ImageData getCoinsIcon() {
        return this.coinsIcon;
    }

    @Nullable
    public ImageData getLabelIcon() {
        return this.labelIcon;
    }

    @Nullable
    public ImageData getGotoAppIcon() {
        return this.gotoAppIcon;
    }

    @Nullable
    public ImageData getStatusIcon() {
        return this.statusIcon;
    }

    @Nullable
    public ImageData getBubbleIcon() {
        return this.bubbleIcon;
    }

    @Nullable
    public ImageData getItemHighlightIcon() {
        return this.itemHighlightIcon;
    }

    @Nullable
    public ImageData getCrossNotifIcon() {
        return this.crossNotifIcon;
    }

    public void setHasNotification(boolean hasNotification) {
        this.hasNotification = hasNotification;
    }
}
