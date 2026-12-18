package com.outfit7.talkingfriends.gui.view.videosharinggallery;

import com.outfit7.funnetworks.util.Logger;
import com.outfit7.funnetworks.util.NonObfuscatable;
import com.outfit7.repackaged.com.google.gson.Gson;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class VideoSharingGalleryObject implements NonObfuscatable {
    private String author;
    private String clickUrl;
    private String description;
    private int duration;
    private String impUrl;
    private transient boolean impressionShown;
    private String promoText;
    private String promoUrl;
    private transient boolean removed;
    private String thumbnailUrl;
    private int thumbsDownCount;
    private int thumbsUpCount;
    private String title;
    private transient int userThumbsCount = 0;
    private String videoId;
    private String videoUrl;
    private long viewCount;
    private transient boolean visible;

    public static VideoSharingGalleryObject parseJSONVideoListObject(JSONObject jsonObject) {
        try {
            VideoSharingGalleryObject galleryObject = (VideoSharingGalleryObject) new Gson().fromJson(jsonObject.toString(), VideoSharingGalleryObject.class);
            if (checkForInvalidStrings(galleryObject)) {
                return galleryObject;
            }
            return null;
        } catch (Exception e) {
            e.printStackTrace();
            Logger.error(e.getMessage());
        }
    }

    private static boolean checkForInvalidStrings(VideoSharingGalleryObject galleryObject) {
        return (galleryObject.videoId == null || galleryObject.videoId.equals("") || galleryObject.videoUrl == null || galleryObject.videoUrl.equals("") || galleryObject.thumbnailUrl == null || galleryObject.thumbnailUrl.equals("") || galleryObject.title == null || galleryObject.title.equals("")) ? false : true;
    }

    public int getThumbsUpCount() {
        return this.userThumbsCount > 0 ? this.thumbsUpCount + 1 : this.thumbsUpCount;
    }

    public int getThumbsDownCount() {
        return this.userThumbsCount < 0 ? this.thumbsDownCount + 1 : this.thumbsDownCount;
    }

    public void rateThumbsUp() {
        this.userThumbsCount = 1;
    }

    public void rateThumbsDown() {
        this.userThumbsCount = -1;
    }

    public String getVideoId() {
        return this.videoId;
    }

    public String getVideoUrl() {
        return this.videoUrl;
    }

    public String getThumbnailUrl() {
        return this.thumbnailUrl;
    }

    public String getTitle() {
        return this.title;
    }

    public String getDescription() {
        return this.description;
    }

    public String getAuthor() {
        return this.author;
    }

    public int getDuration() {
        return this.duration;
    }

    public long getViewCount() {
        return this.viewCount;
    }

    public boolean isRemoved() {
        return this.removed;
    }

    public void setRemoved(boolean removed) {
        this.removed = removed;
    }

    public boolean isVisible() {
        return this.visible;
    }

    public void setVisible(boolean visible) {
        this.visible = visible;
    }

    public String getPromoText() {
        return this.promoText;
    }

    public String getPromoUrl() {
        return this.promoUrl;
    }

    public boolean isImpressionShown() {
        return this.impressionShown;
    }

    public void setImpressionShown(boolean impressionShown) {
        this.impressionShown = impressionShown;
    }

    public String getImpUrl() {
        return this.impUrl;
    }

    public String getClickUrl() {
        return this.clickUrl;
    }
}
