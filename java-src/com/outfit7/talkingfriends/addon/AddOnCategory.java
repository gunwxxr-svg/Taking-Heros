package com.outfit7.talkingfriends.addon;

import com.ironsource.sdk.constants.Constants;
import com.outfit7.funnetworks.util.NonObfuscatable;

/* JADX INFO: loaded from: classes4.dex */
public class AddOnCategory implements NonObfuscatable {
    public static final String DRINKS_CATEGORY_ID = "drinks";
    public static final String MY_ITEMS_CATEGORY_ID = "myitems";
    private final String description;
    private final String folder;
    private final boolean hidden;
    private final String iconUrl;
    private final String id;
    private final int position;
    private final boolean showIndexList;

    public AddOnCategory(String id, String folder, String description, boolean hidden, String iconUrl, int position, boolean showIndexList) {
        this.id = id;
        this.description = description;
        this.folder = folder;
        this.iconUrl = iconUrl;
        this.hidden = hidden;
        this.position = position;
        this.showIndexList = showIndexList;
    }

    public String getId() {
        return this.id;
    }

    public String getDescription() {
        return this.description;
    }

    public int getPosition() {
        return this.position;
    }

    public String getFolder() {
        return this.folder;
    }

    public String getIconUrl() {
        return this.iconUrl;
    }

    public boolean isHidden() {
        return this.hidden;
    }

    public boolean isShowIndexList() {
        return this.showIndexList;
    }

    public String toString() {
        return "AddOnCategory [id=" + this.id + ", description=" + this.description + ", position=" + this.position + ", folder=" + this.folder + ", iconUrl=" + this.iconUrl + ", hidden=" + this.hidden + ", showIndexList=" + this.showIndexList + Constants.RequestParameters.RIGHT_BRACKETS;
    }
}
