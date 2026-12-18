package com.bee7.gamewall;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import com.bee7.gamewall.interfaces.Bee7InnerApp;
import com.bee7.sdk.common.util.Logger;
import com.bee7.sdk.publisher.FrequencyCappingConfiguration;
import com.bee7.sdk.publisher.appoffer.AppOffer;
import com.bee7.sdk.publisher.appoffer.AppOfferDefaultIconListener;
import com.mintegral.msdk.base.entity.CampaignEx;
import java.net.URL;
import java.util.Timer;
import java.util.TimerTask;
import java.util.concurrent.Callable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class Bee7InnerAppImpl implements Bee7InnerApp {
    private boolean active;
    private String activeInnerApp;
    private int amount;
    private long coolDownT;
    private String currency;
    private int currentKeys;
    private boolean free;
    private Drawable icon;
    private String id;
    private int lockLevel;
    private boolean locked;
    private Callable<Void> lockedMiniGameClicked;
    private String name;
    private boolean opened;
    private int remainingTime;
    private int requiredKeys;
    private boolean reward;
    private Callable<Void> rewardCheck;
    private Timer rewardTimer;
    private Callable<Boolean> runMinigame;
    private long ts;
    private boolean vault;

    public Bee7InnerAppImpl(String appId, Drawable icon, String name, Callable<Boolean> runMinigame, boolean locked, int lockLevel, Callable<Void> lockedMiniGameClicked) {
        this.id = appId;
        this.icon = icon;
        this.name = name;
        this.runMinigame = runMinigame;
        this.locked = locked;
        this.lockLevel = lockLevel;
        this.lockedMiniGameClicked = lockedMiniGameClicked;
    }

    public static Bee7InnerApp create(String appId, Resources resources, int iconRID, String name, Callable<Boolean> runMinigame, boolean locked, int lockLevel, Callable<Void> lockedMiniGameClicked) {
        return new Bee7InnerAppImpl(appId, resources.getDrawable(iconRID), name, runMinigame, locked, lockLevel, lockedMiniGameClicked);
    }

    public Bee7InnerAppImpl(String appId, Drawable icon, String name, Callable<Boolean> runMinigame, int remainingTime, String activeInnerApp, boolean opened, boolean vault, int requiredKeys, int currentKeys) {
        this.id = appId;
        this.icon = icon;
        this.name = name;
        this.runMinigame = runMinigame;
        this.remainingTime = remainingTime;
        this.ts = System.currentTimeMillis();
        this.activeInnerApp = activeInnerApp;
        this.opened = opened;
        this.vault = vault;
        this.requiredKeys = requiredKeys;
        this.currentKeys = currentKeys;
    }

    public static Bee7InnerApp create(String appId, Resources resources, int iconRID, String name, Callable<Boolean> runMinigame, int remainingTime, String activeInnerApp, boolean opened, boolean vault, int requiredKeys, int currentKeys) {
        return new Bee7InnerAppImpl(appId, resources.getDrawable(iconRID), name, runMinigame, remainingTime, activeInnerApp, opened, vault, requiredKeys, currentKeys);
    }

    public Bee7InnerAppImpl(String appId, String name, int remainingTime, boolean active, boolean reward, int amount, Callable<Void> rewardCheck) {
        this.id = appId;
        this.name = name;
        this.remainingTime = remainingTime;
        this.ts = System.currentTimeMillis();
        this.active = active;
        this.reward = reward;
        this.amount = amount;
        this.free = true;
        this.rewardCheck = rewardCheck;
    }

    public static Bee7InnerApp create(String appId, Context context, String name, int remainingTime, boolean active, boolean reward, int amount, Callable<Void> rewardCheck) {
        Bee7InnerAppImpl app = new Bee7InnerAppImpl(appId, name, remainingTime, active, reward, amount, rewardCheck);
        app.checkAndSetActive(context);
        return app;
    }

    @Override // com.bee7.gamewall.interfaces.Bee7InnerApp
    public Drawable getIcon() {
        return this.icon;
    }

    @Override // com.bee7.gamewall.interfaces.Bee7InnerApp
    public String getName() {
        return this.name;
    }

    @Override // com.bee7.gamewall.interfaces.Bee7InnerApp
    public boolean start() {
        try {
            if (this.runMinigame != null) {
                Object obj = this.runMinigame.call();
                if (obj != null) {
                    return ((Boolean) obj).booleanValue();
                }
                return false;
            }
            throw new Exception("Callable is null");
        } catch (Exception e) {
            Logger.debug("Bee7InnerAppImpl", e, "can't start mini-game: {0}, error: {1}", this.id, e.getMessage());
            return false;
        }
    }

    @Override // com.bee7.gamewall.interfaces.Bee7InnerApp
    public boolean isLocked() {
        return this.locked;
    }

    @Override // com.bee7.gamewall.interfaces.Bee7InnerApp
    public int getLockLevel() {
        return this.lockLevel;
    }

    @Override // com.bee7.gamewall.interfaces.Bee7InnerApp
    public void lockedMiniGameClicked() {
        try {
            if (this.lockedMiniGameClicked != null) {
                this.lockedMiniGameClicked.call();
                return;
            }
            throw new Exception("Callable is null");
        } catch (Exception e) {
            Logger.debug("Bee7InnerAppImpl", e, "Exception callback locked mini-game: {0} error: {1}", this.id, e.getMessage());
        }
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
        return null;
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
        return AppOffer.State.CONNECTED;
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
    public boolean getTestMode() {
        return false;
    }

    @Override // com.bee7.sdk.publisher.appoffer.AppOffer
    public void setPriority(int priority) {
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
        return 1.0d;
    }

    @Override // com.bee7.sdk.publisher.appoffer.AppOffer
    public FrequencyCappingConfiguration.OfferType getOfferType() {
        return null;
    }

    @Override // com.bee7.sdk.publisher.appoffer.AppOffer
    public double getFreqCapProbImpForIdx(int idx) {
        return 0.0d;
    }

    @Override // com.bee7.gamewall.interfaces.Bee7InnerApp
    public int getRemainingTime() {
        return this.remainingTime;
    }

    @Override // com.bee7.gamewall.interfaces.Bee7InnerApp
    public long getTimeStamp() {
        return this.ts;
    }

    @Override // com.bee7.gamewall.interfaces.Bee7InnerApp
    public String getActiveInnerApp() {
        return this.activeInnerApp;
    }

    @Override // com.bee7.gamewall.interfaces.Bee7InnerApp
    public boolean isOpened() {
        return this.opened;
    }

    @Override // com.bee7.gamewall.interfaces.Bee7InnerApp
    public boolean isVault() {
        return this.vault;
    }

    @Override // com.bee7.gamewall.interfaces.Bee7InnerApp
    public int requiredKeys() {
        return this.requiredKeys;
    }

    @Override // com.bee7.gamewall.interfaces.Bee7InnerApp
    public int currentKeys() {
        return this.currentKeys;
    }

    @Override // com.bee7.gamewall.interfaces.Bee7InnerApp
    public boolean isReward() {
        return this.reward;
    }

    @Override // com.bee7.gamewall.interfaces.Bee7InnerApp
    public boolean isFree() {
        return this.free;
    }

    @Override // com.bee7.gamewall.interfaces.Bee7InnerApp
    public boolean isActive() {
        return this.active;
    }

    @Override // com.bee7.gamewall.interfaces.Bee7InnerApp
    public void setActive() {
        this.active = true;
    }

    @Override // com.bee7.gamewall.interfaces.Bee7InnerApp
    public int getAmount() {
        return this.amount;
    }

    @Override // com.bee7.gamewall.interfaces.Bee7InnerApp
    public long getCoolDownT() {
        return this.coolDownT;
    }

    @Override // com.bee7.gamewall.interfaces.Bee7InnerApp
    public void setCoolDownT(long time) {
        this.coolDownT = time;
    }

    @Override // com.bee7.gamewall.interfaces.Bee7InnerApp
    public String getCurrency() {
        return this.currency;
    }

    @Override // com.bee7.gamewall.interfaces.Bee7InnerApp
    public void checkAndSetActive(Context context) {
        this.active = true;
        this.coolDownT = 0L;
        if (this.rewardTimer != null) {
            this.rewardTimer.cancel();
            this.rewardTimer = null;
        }
        try {
            this.currency = context.getResources().getString(R.string.bee7_free_reward_currency);
        } catch (Exception e) {
        }
        int iconId = R.drawable.bee7_vault_active;
        long prevTs = context.getSharedPreferences("bee7RewardIcon", 0).getLong(CampaignEx.JSON_KEY_ST_TS, 0L);
        long curr = System.currentTimeMillis();
        long passed = (curr - prevTs) / 1000;
        if (passed < this.remainingTime) {
            this.active = false;
            this.ts = prevTs;
            iconId = R.drawable.bee7_vault_not_active;
            this.coolDownT = (((long) this.remainingTime) - passed) * 1000;
            if (this.rewardCheck != null) {
                this.rewardTimer = new Timer();
                this.rewardTimer.schedule(new TimerTask() { // from class: com.bee7.gamewall.Bee7InnerAppImpl.1
                    @Override // java.util.TimerTask, java.lang.Runnable
                    public void run() {
                        try {
                            if (Bee7InnerAppImpl.this.rewardCheck != null) {
                                Bee7InnerAppImpl.this.rewardCheck.call();
                            }
                        } catch (Exception e2) {
                        }
                    }
                }, this.coolDownT + 1000);
            }
        }
        this.icon = context.getResources().getDrawable(iconId);
    }

    @Override // com.bee7.gamewall.interfaces.Bee7InnerApp
    public void setRewardCollected(Context context) {
        long curr = System.currentTimeMillis();
        context.getSharedPreferences("bee7RewardIcon", 0).edit().putLong(CampaignEx.JSON_KEY_ST_TS, curr).commit();
        this.ts = curr;
        this.active = false;
        this.coolDownT = this.remainingTime * 1000;
        this.icon = context.getResources().getDrawable(R.drawable.bee7_vault_not_active);
        if (this.rewardTimer != null) {
            this.rewardTimer.cancel();
            this.rewardTimer = null;
        }
        if (this.rewardCheck != null) {
            this.rewardTimer = new Timer();
            this.rewardTimer.schedule(new TimerTask() { // from class: com.bee7.gamewall.Bee7InnerAppImpl.2
                @Override // java.util.TimerTask, java.lang.Runnable
                public void run() {
                    try {
                        if (Bee7InnerAppImpl.this.rewardCheck != null) {
                            Bee7InnerAppImpl.this.rewardCheck.call();
                        }
                    } catch (Exception e) {
                    }
                }
            }, this.coolDownT + 1000);
        }
    }
}
