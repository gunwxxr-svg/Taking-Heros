package com.outfit7.talkingfriends.ad.custom;

/* JADX INFO: loaded from: classes4.dex */
public class ImageAd extends Ad {
    private String actionUrl;
    private String imageUrl;

    public ImageAd(String imageUrl, String actionUrl) {
        this.imageUrl = imageUrl;
        this.actionUrl = actionUrl;
    }

    public String getImageUrl() {
        return this.imageUrl;
    }

    public void setImageUrl(String imageUrl) {
        this.imageUrl = imageUrl;
    }

    @Override // com.outfit7.talkingfriends.ad.custom.Ad
    public String getActionUrl() {
        return this.actionUrl;
    }

    public void setActionUrl(String actionUrl) {
        this.actionUrl = actionUrl;
    }
}
