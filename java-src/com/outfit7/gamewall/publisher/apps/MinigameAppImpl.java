package com.outfit7.gamewall.publisher.apps;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import com.bee7.sdk.publisher.FrequencyCappingConfiguration;
import com.bee7.sdk.publisher.appoffer.AppOffer;
import com.bee7.sdk.publisher.appoffer.AppOfferDefaultIconListener;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.net.URL;
import java.util.concurrent.Callable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class MinigameAppImpl implements MinigameApp, AppOffer {
    private Drawable icon;
    private String name;
    private Callable<Boolean> runMinigame;

    public static AppOffer.State safedk_getSField_AppOffer$State_CONNECTED_3275e5d01664fcf64f44eca5fa4cd644() {
        Logger.d("Bee7|SafeDK: SField> Lcom/bee7/sdk/publisher/appoffer/AppOffer$State;->CONNECTED:Lcom/bee7/sdk/publisher/appoffer/AppOffer$State;");
        if (!DexBridge.isSDKEnabled("com.bee7")) {
            return (AppOffer.State) DexBridge.generateEmptyObject("Lcom/bee7/sdk/publisher/appoffer/AppOffer$State;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.bee7", "Lcom/bee7/sdk/publisher/appoffer/AppOffer$State;->CONNECTED:Lcom/bee7/sdk/publisher/appoffer/AppOffer$State;");
        AppOffer.State state = AppOffer.State.CONNECTED;
        startTimeStats.stopMeasure("Lcom/bee7/sdk/publisher/appoffer/AppOffer$State;->CONNECTED:Lcom/bee7/sdk/publisher/appoffer/AppOffer$State;");
        return state;
    }

    public MinigameAppImpl(Drawable icon, String name, Callable<Boolean> runMinigame) {
        this.icon = icon;
        this.name = name;
        this.runMinigame = runMinigame;
    }

    public static MinigameApp create(Resources resources, int iconRID, int nameRID, Callable<Boolean> runMinigame) {
        return new MinigameAppImpl(resources.getDrawable(iconRID), resources.getString(nameRID), runMinigame);
    }

    @Override // com.outfit7.gamewall.publisher.apps.MinigameApp
    public Drawable getIcon() {
        return this.icon;
    }

    @Override // com.outfit7.gamewall.publisher.apps.MinigameApp
    public String getName() {
        return this.name;
    }

    @Override // com.outfit7.gamewall.publisher.apps.MinigameApp
    public boolean start() {
        try {
            return this.runMinigame.call().booleanValue();
        } catch (Exception e) {
            com.outfit7.funnetworks.util.Logger.error("Can't start mini-game '" + this.name + "' because: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }

    @Override // com.bee7.sdk.publisher.appoffer.AppOffer
    public String getId() {
        return "";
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
        return "";
    }

    @Override // com.bee7.sdk.publisher.appoffer.AppOffer
    public URL getIconUrl(AppOffer.IconUrlSize size) {
        return null;
    }

    @Override // com.bee7.sdk.publisher.appoffer.AppOffer
    public int getPriority() {
        return 0;
    }

    @Override // com.bee7.sdk.publisher.appoffer.AppOffer
    public AppOffer.State getState() {
        return safedk_getSField_AppOffer$State_CONNECTED_3275e5d01664fcf64f44eca5fa4cd644();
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
    public void getDefaultIconBitmap(Context context, AppOffer.IconUrlSize iconSize, AppOfferDefaultIconListener listener) {
    }

    @Override // com.bee7.sdk.publisher.appoffer.AppOffer
    public boolean showVideoButton() {
        return false;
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
        return true;
    }

    @Override // com.bee7.sdk.publisher.appoffer.AppOffer
    public void startInnerApp() {
        start();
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
    public double getFreqCapProbImpForIdx(int idx) {
        return 0.0d;
    }

    @Override // com.bee7.sdk.publisher.appoffer.AppOffer
    public FrequencyCappingConfiguration.OfferType getOfferType() {
        return null;
    }

    @Override // com.bee7.sdk.publisher.appoffer.AppOffer
    public double getImpProb() {
        return 1.0d;
    }

    @Override // com.bee7.sdk.publisher.appoffer.AppOffer
    public int getImpCnt() {
        return 0;
    }

    @Override // com.bee7.sdk.publisher.appoffer.AppOffer
    public double getAdjScore() {
        return 0.0d;
    }

    @Override // com.bee7.sdk.publisher.appoffer.AppOffer
    public double getScore() {
        return 0.0d;
    }

    @Override // com.bee7.sdk.publisher.appoffer.AppOffer
    public void setPriority(int priority) {
    }

    @Override // com.bee7.sdk.publisher.appoffer.AppOffer
    public boolean getTestMode() {
        return false;
    }
}
