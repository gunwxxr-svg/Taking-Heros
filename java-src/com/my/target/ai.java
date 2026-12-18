package com.my.target;

import android.support.annotation.NonNull;
import android.support.annotation.Nullable;

/* JADX INFO: compiled from: CompanionBanner.java */
/* JADX INFO: loaded from: classes4.dex */
public class ai extends ah {

    @Nullable
    private String adSlotID;

    @Nullable
    private String apiFramework;
    private int assetHeight;
    private int assetWidth;
    private int expandedHeight;
    private int expandedWidth;

    @Nullable
    private String htmlResource;

    @Nullable
    private String iframeResource;

    @Nullable
    private String required;

    @Nullable
    private String staticResource;

    @NonNull
    public static ai newBanner() {
        return new ai();
    }

    private ai() {
        this.type = ah.a.cM;
    }

    public int getAssetWidth() {
        return this.assetWidth;
    }

    public void setAssetWidth(int assetWidth) {
        this.assetWidth = assetWidth;
    }

    public int getAssetHeight() {
        return this.assetHeight;
    }

    public void setAssetHeight(int assetHeight) {
        this.assetHeight = assetHeight;
    }

    public int getExpandedWidth() {
        return this.expandedWidth;
    }

    public void setExpandedWidth(int expandedWidth) {
        this.expandedWidth = expandedWidth;
    }

    public int getExpandedHeight() {
        return this.expandedHeight;
    }

    public void setExpandedHeight(int expandedHeight) {
        this.expandedHeight = expandedHeight;
    }

    @Nullable
    public String getStaticResource() {
        return this.staticResource;
    }

    public void setStaticResource(@Nullable String staticResource) {
        this.staticResource = staticResource;
    }

    @Nullable
    public String getIframeResource() {
        return this.iframeResource;
    }

    public void setIframeResource(@Nullable String iframeResource) {
        this.iframeResource = iframeResource;
    }

    @Nullable
    public String getHtmlResource() {
        return this.htmlResource;
    }

    public void setHtmlResource(@Nullable String htmlResource) {
        this.htmlResource = htmlResource;
    }

    @Nullable
    public String getApiFramework() {
        return this.apiFramework;
    }

    public void setApiFramework(@Nullable String apiFramework) {
        this.apiFramework = apiFramework;
    }

    @Nullable
    public String getAdSlotID() {
        return this.adSlotID;
    }

    public void setAdSlotID(@Nullable String adSlotID) {
        this.adSlotID = adSlotID;
    }

    @Nullable
    public String getRequired() {
        return this.required;
    }

    public void setRequired(@Nullable String required) {
        this.required = required;
    }
}
