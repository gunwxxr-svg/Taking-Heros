package com.outfit7.talkingfriends.addon;

import com.ironsource.sdk.constants.Constants;
import com.outfit7.funnetworks.util.NonObfuscatable;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public class AddOn implements NonObfuscatable {
    private String animationFolder;
    private String animationUrls;
    private final String backgrounds;
    private final int buyAgainDiscount;
    private final transient Map<String, AddOnCategory> categoryMap;
    private final String compatibleCharacters;
    private final Set<String> conflictClasses;
    private String description;
    private final String iapId;
    private String iapPrice;
    private String iconFolder;
    private String iconUrl;
    private final String id;
    private transient Exception installError;
    private transient int installProgress;
    private int oldHeight;
    private final String onClickDialogIcon;
    private final String onClickDialogText;
    private final String onClickDialogTitle;
    private final String onClickUrl;
    private final int position;
    private String previewFolder;
    private String previewOffUrl;
    private String previewOnUrl;
    private int price;
    private final int returnDiscount;
    private transient State state = State.NOT_BOUGHT;
    private String thumbnailUrl;
    private final String vopt;
    private int z;

    /* JADX INFO: loaded from: classes3.dex */
    public enum State {
        NOT_BOUGHT,
        PENDING_PURCHASE,
        PURCHASE_ERROR,
        BOUGHT_NOT_INSTALLED,
        INSTALL_ERROR,
        TO_UPDATE,
        PENDING_INSTALL,
        DOWNLOADING,
        EXTRACTING,
        READY,
        ENABLED;

        public boolean isBought() {
            return (this == NOT_BOUGHT || this == PENDING_PURCHASE || this == PURCHASE_ERROR) ? false : true;
        }

        public boolean isReadyToInstall() {
            return this == BOUGHT_NOT_INSTALLED || this == INSTALL_ERROR || this == TO_UPDATE;
        }

        public boolean isInstalling() {
            return this == PENDING_INSTALL || this == DOWNLOADING || this == EXTRACTING;
        }

        public boolean isReady() {
            return this == READY || this == ENABLED;
        }
    }

    public AddOn(String id, String animationFolder, String animationUrls, int buyAgainDiscount, Map<String, AddOnCategory> categoryMap, Set<String> conflictClasses, String description, String iconFolder, String iconUrl, String onClickUrl, String onClickDialogTitle, String onClickDialogText, String onClickDialogIcon, int position, String previewFolder, String previewOffUrl, String previewOnUrl, String thumbnailUrl, int price, int returnDiscount, int z, String backgrounds, String compatibleCharacters, String vopt, String iapId, String iapPrice) {
        this.id = id;
        this.animationFolder = animationFolder;
        this.animationUrls = animationUrls;
        this.buyAgainDiscount = buyAgainDiscount;
        this.categoryMap = categoryMap;
        this.conflictClasses = conflictClasses;
        this.description = description;
        this.iconFolder = iconFolder;
        this.iconUrl = iconUrl;
        this.onClickUrl = onClickUrl;
        this.onClickDialogTitle = onClickDialogTitle;
        this.onClickDialogText = onClickDialogText;
        this.onClickDialogIcon = onClickDialogIcon;
        this.position = position;
        this.previewFolder = previewFolder;
        this.previewOffUrl = previewOffUrl;
        this.previewOnUrl = previewOnUrl;
        this.thumbnailUrl = thumbnailUrl;
        this.price = price;
        this.returnDiscount = returnDiscount;
        this.z = z;
        this.backgrounds = backgrounds;
        this.compatibleCharacters = compatibleCharacters;
        this.vopt = vopt;
        this.iapId = iapId;
        this.iapPrice = iapPrice;
    }

    public int calculateReturnPrice() {
        return Math.round(0.01f * this.price * this.returnDiscount);
    }

    public String getId() {
        return this.id;
    }

    public Set<String> getConflictClasses() {
        return this.conflictClasses;
    }

    public String getDescription() {
        return this.description;
    }

    public int getPrice() {
        return this.price;
    }

    public int getReturnDiscount() {
        return this.returnDiscount;
    }

    public int getBuyAgainDiscount() {
        return this.buyAgainDiscount;
    }

    public int getPosition() {
        return this.position;
    }

    public int getZ() {
        return this.z;
    }

    public String getPreviewFolder() {
        return this.previewFolder;
    }

    public String getIconFolder() {
        return this.iconFolder;
    }

    public String getAnimationFolder() {
        return this.animationFolder;
    }

    public String getPreviewOffUrl() {
        return this.previewOffUrl;
    }

    public String getPreviewOnUrl() {
        return this.previewOnUrl;
    }

    public String getThumbnailUrl() {
        return this.thumbnailUrl;
    }

    public String getIconUrl() {
        return this.iconUrl;
    }

    public String getAnimationUrls() {
        return this.animationUrls;
    }

    public String getVopt() {
        return this.vopt;
    }

    public String getBackgrounds() {
        return this.backgrounds;
    }

    public String getCompatibleCharacters() {
        return this.compatibleCharacters;
    }

    public String getOnClickUrl() {
        return this.onClickUrl;
    }

    public String getOnClickDialogIcon() {
        return this.onClickDialogIcon;
    }

    public String getOnClickDialogText() {
        return this.onClickDialogText;
    }

    public String getOnClickDialogTitle() {
        return this.onClickDialogTitle;
    }

    public String getIapId() {
        return this.iapId;
    }

    public String getIapPrice() {
        return this.iapPrice;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setPrice(int price) {
        this.price = price;
    }

    public void setPreviewFolder(String previewFolder) {
        this.previewFolder = previewFolder;
    }

    public void setIconFolder(String iconFolder) {
        this.iconFolder = iconFolder;
    }

    public void setAnimationFolder(String animationFolder) {
        this.animationFolder = animationFolder;
    }

    public void setPreviewOffUrl(String previewOffUrl) {
        this.previewOffUrl = previewOffUrl;
    }

    public void setPreviewOnUrl(String previewOnUrl) {
        this.previewOnUrl = previewOnUrl;
    }

    public void setThumbnailUrl(String thumbnailUrl) {
        this.thumbnailUrl = thumbnailUrl;
    }

    public void setIconUrl(String iconUrl) {
        this.iconUrl = iconUrl;
    }

    public void setAnimationUrls(String animationUrls) {
        this.animationUrls = animationUrls;
    }

    public void setIapPrice(String iapPrice) {
        this.iapPrice = iapPrice;
    }

    public void setZ(int z) {
        this.z = z;
    }

    public Map<String, AddOnCategory> getCategoryMap() {
        return this.categoryMap;
    }

    public int getInstallProgress() {
        return this.installProgress;
    }

    public void setInstallProgress(int installProgress) {
        this.installProgress = installProgress;
    }

    public State getState() {
        return this.state;
    }

    public void setState(State state) {
        this.state = state;
    }

    public Exception getInstallError() {
        return this.installError;
    }

    public void setInstallError(Exception installError) {
        this.installError = installError;
    }

    public void setOldHeight(int oldHeight) {
        this.oldHeight = oldHeight;
    }

    public int getOldHeight() {
        return this.oldHeight;
    }

    public String toString() {
        return "AddOn [id=" + this.id + ", conflictClasses=" + this.conflictClasses + ", description=" + this.description + ", price=" + this.price + ", returnDiscount=" + this.returnDiscount + ", buyAgainDiscount=" + this.buyAgainDiscount + ", position=" + this.position + ", z=" + this.z + ", previewFolder=" + this.previewFolder + ", iconFolder=" + this.iconFolder + ", animationFolder=" + this.animationFolder + ", previewOffUrl=" + this.previewOffUrl + ", previewOnUrl=" + this.previewOnUrl + ", thumbnailUrl=" + this.thumbnailUrl + ", iconUrl=" + this.iconUrl + ", animationUrls=" + this.animationUrls + ", vopt=" + this.vopt + ", backgrounds=" + this.backgrounds + ", compatibleCharacters=" + this.compatibleCharacters + ", onClickUrl=" + this.onClickUrl + ", onClickDialogTitle=" + this.onClickDialogTitle + ", onClickDialogText=" + this.onClickDialogText + ", onClickDialogIcon=" + this.onClickDialogIcon + ", iapId=" + this.iapId + ", iapPrice=" + this.iapPrice + Constants.RequestParameters.RIGHT_BRACKETS;
    }
}
