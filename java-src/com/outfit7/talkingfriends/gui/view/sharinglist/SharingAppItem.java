package com.outfit7.talkingfriends.gui.view.sharinglist;

import android.content.pm.ResolveInfo;
import android.graphics.drawable.Drawable;
import com.outfit7.talkingfriends.ui.state.UiAction;

/* JADX INFO: loaded from: classes4.dex */
public class SharingAppItem {
    private String appDescription;
    private Drawable appIcon;
    private int appIconRID;
    private String appTitle;
    private UiAction appUiAction;
    private String groupID;
    private ResolveInfo resolveInfo;

    public SharingAppItem() {
    }

    public SharingAppItem(String appTitle, int appIconRID, UiAction appUiAction) {
        this.appTitle = appTitle;
        this.appIconRID = appIconRID;
        this.appUiAction = appUiAction;
    }

    public SharingAppItem(String appTitle, Drawable appIcon, UiAction appUiAction) {
        this.appTitle = appTitle;
        this.appIcon = appIcon;
        this.appUiAction = appUiAction;
    }

    public String getAppTitle() {
        return this.appTitle;
    }

    public void setAppTitle(String appTitle) {
        this.appTitle = appTitle;
    }

    public String getAppDescription() {
        return this.appDescription;
    }

    public void setAppDescription(String appDescription) {
        this.appDescription = appDescription;
    }

    public Drawable getAppIcon() {
        return this.appIcon;
    }

    public void setAppIcon(Drawable appIcon) {
        this.appIcon = appIcon;
    }

    public UiAction getAppUiAction() {
        return this.appUiAction;
    }

    public void setAppUiAction(UiAction appUiAction) {
        this.appUiAction = appUiAction;
    }

    public ResolveInfo getResolveInfo() {
        return this.resolveInfo;
    }

    public void setResolveInfo(ResolveInfo resolveInfo) {
        this.resolveInfo = resolveInfo;
    }

    public int getAppIconRID() {
        return this.appIconRID;
    }

    public void setAppIconRID(int appIconRID) {
        this.appIconRID = appIconRID;
    }

    public SharingAppItem setGroupID(String groupID) {
        this.groupID = groupID;
        return this;
    }

    public String getGroupID() {
        return this.groupID;
    }
}
