package com.bee7.gamewall;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import com.bee7.gamewall.interfaces.Bee7ExternalOffer;
import com.bee7.sdk.publisher.FrequencyCappingConfiguration;
import com.bee7.sdk.publisher.appoffer.AppOffer;
import com.bee7.sdk.publisher.appoffer.AppOfferDefaultIconListener;
import com.bee7.sdk.publisher.appoffer.AppOfferV2;
import java.net.URL;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class Bee7ExternalOfferImpl implements Bee7ExternalOffer {
    private String adBodyText;
    private String ctaText;
    private Drawable icon;
    private View iconLayout;
    private String id;
    private String name;
    private Bee7ExternalOffer.OfferCallback offerCallback;
    private boolean videoOffer;

    public Bee7ExternalOfferImpl(String offerId, Drawable offerIcon, String offerName, boolean videoOffer, String ctaText, String adBodyText, Bee7ExternalOffer.OfferCallback callback) {
        this.id = offerId;
        this.icon = offerIcon;
        this.name = offerName;
        this.videoOffer = videoOffer;
        this.offerCallback = callback;
        this.ctaText = ctaText;
        this.adBodyText = adBodyText;
    }

    @Deprecated
    public static Bee7ExternalOffer create(String offerId, Drawable offerIcon, String offerName, boolean videoOffer, String ctaText, Bee7ExternalOffer.OfferCallback callback) {
        return new Bee7ExternalOfferImpl(offerId, offerIcon, offerName, videoOffer, ctaText, "", callback);
    }

    public static Bee7ExternalOffer create(String offerId, Drawable offerIcon, String offerName, boolean videoOffer, String ctaText, String adBodyText, Bee7ExternalOffer.OfferCallback callback) {
        return new Bee7ExternalOfferImpl(offerId, offerIcon, offerName, videoOffer, ctaText, adBodyText, callback);
    }

    @Override // com.bee7.gamewall.interfaces.Bee7ExternalOffer
    public Drawable getIcon() {
        return this.icon;
    }

    @Override // com.bee7.gamewall.interfaces.Bee7ExternalOffer
    public String getName() {
        return this.name;
    }

    @Override // com.bee7.sdk.publisher.appoffer.AppOfferV2
    public boolean isHidden() {
        return false;
    }

    @Override // com.bee7.sdk.publisher.appoffer.AppOfferV2
    public boolean isValid(long l) {
        return true;
    }

    @Override // com.bee7.sdk.publisher.appoffer.AppOfferV2
    public boolean update(AppOffer.State state) {
        return false;
    }

    @Override // com.bee7.sdk.publisher.appoffer.AppOfferV2
    public int getOrPriority() {
        return 0;
    }

    @Override // com.bee7.sdk.publisher.appoffer.AppOfferV2
    public void setOrPriority(int i) {
    }

    @Override // com.bee7.sdk.publisher.appoffer.AppOffer
    public String getId() {
        return this.id;
    }

    @Override // com.bee7.sdk.publisher.appoffer.AppOffer
    public long getCampaignId() {
        return 0L;
    }

    @Override // com.bee7.sdk.publisher.appoffer.AppOffer
    public String getLocalizedName() {
        return this.name;
    }

    @Override // com.bee7.sdk.publisher.appoffer.AppOffer
    public String getLocalizedShortName() {
        return this.name;
    }

    @Override // com.bee7.sdk.publisher.appoffer.AppOffer
    public String getLocalizedDescription() {
        return this.adBodyText;
    }

    @Override // com.bee7.sdk.publisher.appoffer.AppOffer
    public URL getIconUrl(AppOffer.IconUrlSize iconUrlSize) {
        return null;
    }

    @Override // com.bee7.sdk.publisher.appoffer.AppOffer
    public int getPriority() {
        return 0;
    }

    @Override // com.bee7.sdk.publisher.appoffer.AppOffer
    public void setPriority(int i) {
    }

    @Override // com.bee7.sdk.publisher.appoffer.AppOffer
    public double getScore() {
        return 0.0d;
    }

    @Override // com.bee7.sdk.publisher.appoffer.AppOffer
    public double getAdjScore() {
        return 0.0d;
    }

    @Override // com.bee7.sdk.publisher.appoffer.AppOffer
    public int getImpCnt() {
        return 0;
    }

    @Override // com.bee7.sdk.publisher.appoffer.AppOffer
    public double getImpProb() {
        return 0.0d;
    }

    @Override // com.bee7.sdk.publisher.appoffer.AppOffer
    public FrequencyCappingConfiguration.OfferType getOfferType() {
        return FrequencyCappingConfiguration.OfferType.EXTERNAL;
    }

    @Override // com.bee7.sdk.publisher.appoffer.AppOffer
    public double getFreqCapProbImpForIdx(int i) {
        return 0.0d;
    }

    @Override // com.bee7.sdk.publisher.appoffer.AppOffer
    public AppOffer.State getState() {
        return AppOffer.State.NOT_CONNECTED;
    }

    @Override // com.bee7.sdk.publisher.appoffer.AppOffer
    public boolean isShowGameWallTitle() {
        return false;
    }

    @Override // com.bee7.sdk.publisher.appoffer.AppOffer
    public JSONObject toJson() {
        return null;
    }

    @Override // com.bee7.sdk.publisher.appoffer.AppOffer
    public void getDefaultIconBitmap(Context context, AppOffer.IconUrlSize iconUrlSize, AppOfferDefaultIconListener appOfferDefaultIconListener) {
    }

    @Override // com.bee7.sdk.publisher.appoffer.AppOffer
    public boolean showVideoButton() {
        return this.videoOffer;
    }

    @Override // com.bee7.sdk.publisher.appoffer.AppOffer
    public String getVideoUrl() {
        return null;
    }

    @Override // com.bee7.sdk.publisher.appoffer.AppOffer
    public String getCreativeUrl() {
        return null;
    }

    @Override // com.bee7.sdk.publisher.appoffer.AppOffer
    public int getVideoReward() {
        return 0;
    }

    @Override // com.bee7.sdk.publisher.appoffer.AppOffer
    public boolean isInnerApp() {
        return false;
    }

    @Override // com.bee7.sdk.publisher.appoffer.AppOffer
    public void startInnerApp() {
    }

    @Override // com.bee7.sdk.publisher.appoffer.AppOffer
    public Drawable getIconDrawable() {
        return this.icon;
    }

    @Override // com.bee7.sdk.publisher.appoffer.AppOffer
    public long getLastPlayedTimestamp(Context context) {
        return 0L;
    }

    @Override // com.bee7.sdk.publisher.appoffer.AppOffer
    public void updateLastPlayedTimestamp(Context context) {
    }

    @Override // com.bee7.sdk.publisher.appoffer.AppOffer
    public boolean showUserRatings() {
        return false;
    }

    @Override // com.bee7.sdk.publisher.appoffer.AppOffer
    public double getUserRating() {
        return 0.0d;
    }

    @Override // com.bee7.sdk.publisher.appoffer.AppOffer
    public boolean getTestMode() {
        return false;
    }

    @Override // com.bee7.gamewall.interfaces.Bee7ExternalOffer
    public Bee7ExternalOffer.OfferCallback getOfferCallback() {
        return this.offerCallback;
    }

    @Override // com.bee7.gamewall.interfaces.Bee7ExternalOffer
    public String getCtaText() {
        return this.ctaText;
    }

    @Override // com.bee7.sdk.publisher.appoffer.AppOfferV2
    public AppOfferV2.FlagType getFlag() {
        return null;
    }

    @Override // com.bee7.sdk.publisher.appoffer.AppOfferV2
    public AppOfferV2.IconEffectType getIconEffect() {
        return null;
    }

    @Override // com.bee7.gamewall.interfaces.Bee7ExternalOffer
    public String getAdBody() {
        return this.adBodyText;
    }

    @Override // com.bee7.gamewall.interfaces.Bee7ExternalOffer
    public View getIconLayout() {
        return this.iconLayout;
    }

    @Override // com.bee7.gamewall.interfaces.Bee7ExternalOffer
    public void setIconLayout(View iconLayout) {
        this.iconLayout = iconLayout;
    }

    @Override // com.bee7.sdk.publisher.appoffer.AppOfferV2
    public boolean isShowAdLabel() {
        return false;
    }
}
