package com.outfit7.talkingfriends.addon;

import android.content.Context;
import android.content.SharedPreferences;
import com.outfit7.engine.Engine;
import com.outfit7.funnetworks.grid.GridManager;
import com.outfit7.talkingfriends.TalkingFriendsApplication;
import com.outfit7.talkingfriends.animations.DefaultSpeechAnimation;
import com.outfit7.talkingfriends.net.AddOnDownloaderQueueItem;

/* JADX INFO: loaded from: classes3.dex */
public class StoreInventory {
    private int addOnNumberLimit;
    private final Context context;
    private String dlBaseUrl;
    private int height;
    private int iconSize = 148;
    private boolean showCategories;

    public StoreInventory(Context context) {
        this.context = context;
    }

    public static int measureAssets(boolean height) {
        return height ? Engine.imageHeight : Engine.imageWidth;
    }

    public void setup() {
        this.height = measureAssets(true);
        SharedPreferences prefs = this.context.getSharedPreferences("prefs", 0);
        this.addOnNumberLimit = prefs.getInt(GridManager.JSON_ADDON_LIMIT, 2);
        this.dlBaseUrl = prefs.getString(GridManager.JSON_ADDON_DLBASEURL, null);
        this.showCategories = prefs.getBoolean(GridManager.JSON_ADDON_SHOW_CATEGORIES, true);
    }

    public int getAddOnNumberLimit() {
        return this.addOnNumberLimit;
    }

    public boolean isShowCategories() {
        return this.showCategories;
    }

    public String getPreviewOffUrl(AddOn addOn) {
        return this.dlBaseUrl + addOn.getPreviewFolder() + "/" + addOn.getId() + ".on." + this.height + ".a." + addOn.getPreviewOffUrl();
    }

    public String getPreviewOnUrl(AddOn addOn) {
        return this.dlBaseUrl + addOn.getPreviewFolder() + "/" + addOn.getId() + ".on." + this.height + ".a." + addOn.getPreviewOnUrl();
    }

    public String getThumbnailnUrl(AddOn addOn) {
        return this.dlBaseUrl + addOn.getPreviewFolder() + "/" + addOn.getId() + ".on." + this.height + ".a." + addOn.getThumbnailUrl();
    }

    public String getIconUrl(AddOn addOn) {
        return this.dlBaseUrl + addOn.getIconFolder() + "/" + addOn.getId() + "." + this.iconSize + "." + addOn.getIconUrl();
    }

    public String getAnimationUrl(AddOnDownloaderQueueItem aodq, String animationUrls) {
        if (aodq.getDownloadType() == AddOnDownloaderQueueItem.DownloadType.GIFT) {
            StringBuilder sbAppend = new StringBuilder().append(this.dlBaseUrl != null ? this.dlBaseUrl : this.context.getSharedPreferences("prefs", 0).getString("assetsURLPrefix", TalkingFriendsApplication.assetsURLPrefixFallback)).append("gifts/").append(aodq.getAddOn().getId().replaceAll("gift_", "")).append(".").append(this.height).append(".a.");
            if (animationUrls == null) {
                animationUrls = aodq.getAddOn().getAnimationUrls();
            }
            return sbAppend.append(animationUrls).toString();
        }
        return getAnimationUrl(aodq.getAddOn(), animationUrls);
    }

    public String getAnimationUrl(AddOn addOn, String animationUrls) {
        StringBuilder sbAppend = new StringBuilder().append(this.dlBaseUrl != null ? this.dlBaseUrl : this.context.getSharedPreferences("prefs", 0).getString("assetsURLPrefix", TalkingFriendsApplication.assetsURLPrefixFallback)).append(addOn.getAnimationFolder()).append("/").append(addOn.getId()).append(".").append(this.height).append(".a.");
        if (animationUrls == null) {
            animationUrls = addOn.getAnimationUrls();
        }
        return sbAppend.append(animationUrls).toString();
    }

    public String getCategoryIconUrl(AddOnCategory addOnCategory) {
        return this.dlBaseUrl + addOnCategory.getFolder() + "/" + addOnCategory.getId() + ".148." + addOnCategory.getIconUrl();
    }

    public String getAdditionalBackgroundUrl(String fname) {
        return this.dlBaseUrl + "background/" + fname;
    }

    public String getAdditionalBackgroundFilename(String id, boolean _480, boolean local) {
        String str;
        StringBuilder sbAppend = new StringBuilder().append(id);
        if (local) {
            str = "";
        } else {
            str = "." + (!_480 ? "" + this.height : "480") + ".a";
        }
        return sbAppend.append(str).append(DefaultSpeechAnimation.DOT_JPG).toString();
    }

    public boolean isReady() {
        return this.dlBaseUrl != null && this.height > 0;
    }

    public int getIconSize() {
        return this.iconSize;
    }

    public void setIconSize(int iconSize) {
        this.iconSize = iconSize;
    }

    public int getHeight() {
        return this.height;
    }
}
