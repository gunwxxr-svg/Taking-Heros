package com.my.target.core.models.banners;

import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import com.my.target.ah;
import com.my.target.common.models.ImageData;

/* JADX INFO: compiled from: NativeAppwallAdBanner.java */
/* JADX INFO: loaded from: classes4.dex */
public final class i extends ah {
    private boolean appInstalled;

    @Nullable
    private ImageData bubbleIcon;

    @Nullable
    private String bubbleId;
    private int coins;

    @Nullable
    private ImageData coinsIcon;
    private int coinsIconBgColor = -552418;
    private int coinsIconTextColor = -1;

    @Nullable
    private ImageData crossNotifIcon;

    @Nullable
    private ImageData gotoAppIcon;
    private boolean hasNotification;
    private boolean isBanner;
    private boolean isItemHighlight;
    private boolean isMain;
    private boolean isRequireCategoryHighlight;
    private boolean isRequireWifi;
    private boolean isSubItem;

    @Nullable
    private ImageData itemHighlightIcon;

    @Nullable
    private ImageData labelIcon;

    @Nullable
    private String labelType;
    private int mrgsId;

    @Nullable
    private String paidType;

    @Nullable
    private String status;

    @Nullable
    private ImageData statusIcon;

    @NonNull
    public static i newBanner() {
        return new i();
    }

    private i() {
    }

    public final void setAppInstalled(boolean appInstalled) {
        this.appInstalled = appInstalled;
    }

    public final boolean isAppInstalled() {
        return this.appInstalled;
    }

    public final void setHasNotification(boolean hasNotification) {
        this.hasNotification = hasNotification;
    }

    public final boolean isHasNotification() {
        return this.hasNotification;
    }

    @Nullable
    public final ImageData getCoinsIcon() {
        return this.coinsIcon;
    }

    public final void setCoinsIcon(@Nullable ImageData coinsIcon) {
        this.coinsIcon = coinsIcon;
    }

    @Nullable
    public final ImageData getLabelIcon() {
        return this.labelIcon;
    }

    public final void setLabelIcon(@Nullable ImageData labelIcon) {
        this.labelIcon = labelIcon;
    }

    @Nullable
    public final ImageData getGotoAppIcon() {
        return this.gotoAppIcon;
    }

    public final void setGotoAppIcon(@Nullable ImageData gotoAppIcon) {
        this.gotoAppIcon = gotoAppIcon;
    }

    @Nullable
    public final ImageData getStatusIcon() {
        return this.statusIcon;
    }

    public final void setStatusIcon(@Nullable ImageData statusIcon) {
        this.statusIcon = statusIcon;
    }

    @Nullable
    public final ImageData getBubbleIcon() {
        return this.bubbleIcon;
    }

    public final void setBubbleIcon(@Nullable ImageData bubbleIcon) {
        this.bubbleIcon = bubbleIcon;
    }

    @Nullable
    public final ImageData getItemHighlightIcon() {
        return this.itemHighlightIcon;
    }

    public final void setItemHighlightIcon(@Nullable ImageData itemHighlightIcon) {
        this.itemHighlightIcon = itemHighlightIcon;
    }

    @Nullable
    public final ImageData getCrossNotifIcon() {
        return this.crossNotifIcon;
    }

    public final void setCrossNotifIcon(@Nullable ImageData crossNotifIcon) {
        this.crossNotifIcon = crossNotifIcon;
    }

    @Nullable
    public final String getBubbleId() {
        return this.bubbleId;
    }

    public final void setBubbleId(@Nullable String bubbleId) {
        this.bubbleId = bubbleId;
    }

    @Nullable
    public final String getLabelType() {
        return this.labelType;
    }

    public final void setLabelType(@Nullable String labelType) {
        this.labelType = labelType;
    }

    @Nullable
    public final String getStatus() {
        return this.status;
    }

    public final void setStatus(@Nullable String status) {
        this.status = status;
    }

    @Nullable
    public final String getPaidType() {
        return this.paidType;
    }

    public final void setPaidType(@Nullable String paidType) {
        this.paidType = paidType;
    }

    public final int getMrgsId() {
        return this.mrgsId;
    }

    public final void setMrgsId(int mrgsId) {
        this.mrgsId = mrgsId;
    }

    public final int getCoins() {
        return this.coins;
    }

    public final void setCoins(int coins) {
        this.coins = coins;
    }

    public final int getCoinsIconBgColor() {
        return this.coinsIconBgColor;
    }

    public final void setCoinsIconBgColor(int coinsIconBgColor) {
        this.coinsIconBgColor = coinsIconBgColor;
    }

    public final int getCoinsIconTextColor() {
        return this.coinsIconTextColor;
    }

    public final void setCoinsIconTextColor(int coinsIconTextColor) {
        this.coinsIconTextColor = coinsIconTextColor;
    }

    public final boolean isMain() {
        return this.isMain;
    }

    public final void setMain(boolean main) {
        this.isMain = main;
    }

    public final boolean isRequireCategoryHighlight() {
        return this.isRequireCategoryHighlight;
    }

    public final void setRequireCategoryHighlight(boolean requireCategoryHighlight) {
        this.isRequireCategoryHighlight = requireCategoryHighlight;
    }

    public final boolean isItemHighlight() {
        return this.isItemHighlight;
    }

    public final void setItemHighlight(boolean itemHighlight) {
        this.isItemHighlight = itemHighlight;
    }

    public final boolean isBanner() {
        return this.isBanner;
    }

    public final void setBanner(boolean banner) {
        this.isBanner = banner;
    }

    public final boolean isRequireWifi() {
        return this.isRequireWifi;
    }

    public final void setRequireWifi(boolean requireWifi) {
        this.isRequireWifi = requireWifi;
    }

    public final boolean isSubItem() {
        return this.isSubItem;
    }

    public final void setSubItem(boolean subItem) {
        this.isSubItem = subItem;
    }
}
