package com.outfit7.talkingfriends.clips;

import android.app.Activity;
import com.outfit7.funnetworks.grid.GridManager;
import com.outfit7.funnetworks.util.Logger;
import com.outfit7.funnetworks.util.NonObfuscatable;
import com.outfit7.funnetworks.util.Util;
import com.outfit7.talkingfriends.ad.AdManager;
import com.outfit7.talkingfriends.ad.AdProviderBase;
import com.outfit7.talkingfriends.ad.BaseAdManager;
import com.outfit7.talkingfriends.ad.BaseAdManager.GridParams;
import com.outfit7.talkingfriends.ad.O7AdInfo;
import com.outfit7.talkingfriends.offers.OfferProvider;
import java.io.IOException;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: loaded from: classes.dex */
public abstract class ClipProvider<T extends BaseAdManager.GridParams> {
    protected static final int MAX_RETRIES = 3;
    private static final String TAG = Logger.createTag(ClipProvider.class, "ClipProvider");
    private static ExecutorService checkPointsPool = Executors.newFixedThreadPool(1);
    private boolean alreadySetUp;
    protected int amount;
    boolean checkPointsOnLoadClip;
    protected BaseClipManager clipManager;
    private AdProviderBase.FingerprintPayload fpPayload;
    private String gridName;
    private T gridParams;
    protected boolean hasClip;
    protected boolean isDisabled;
    final boolean issueRewardImmediately = true;
    private int position;
    private boolean setupDone;
    private boolean shouldClearTms;
    protected long submitTime;
    long timeout;

    public abstract String getIAPUID();

    public abstract String getProviderID();

    public abstract boolean loadClip();

    protected abstract T newGridParams();

    public abstract boolean showClip();

    void preloadVideo() {
        preloadVideo(false);
    }

    void preloadVideo(boolean forceVolatiles) {
        if (this.clipManager != null && this.clipManager.canUseVideoClipPreloading()) {
            this.clipManager.loadClip(forceVolatiles);
        }
    }

    void preloadVideoDelayed() {
        preloadVideoDelayed(false);
    }

    void preloadVideoDelayed(boolean forceVolatiles) {
        if (this.clipManager != null && this.clipManager.canUseVideoClipPreloading()) {
            this.clipManager.loadClipDelayed(forceVolatiles);
        }
    }

    public void setTimeout(long timeout) {
        this.timeout = timeout;
    }

    /* JADX INFO: loaded from: classes4.dex */
    private static class GridJSON implements NonObfuscatable {
        public List<IAPPack> iapuPacks;

        /* JADX INFO: loaded from: classes3.dex */
        public static class IAPPack implements NonObfuscatable {
            public String id;
            public List<Item> items;

            /* JADX INFO: loaded from: classes2.dex */
            public static class Item implements NonObfuscatable {
                public int amount;
            }
        }

        private GridJSON() {
        }
    }

    public void setClipManager(BaseClipManager clipManager) {
        this.clipManager = clipManager;
    }

    public String getO7CallProviderID() {
        return getProviderID();
    }

    public int getAmount() {
        return this.amount;
    }

    public void onNewIntent() {
    }

    public void onResume() {
    }

    public void onPause() {
    }

    public void setup() {
        if (!this.alreadySetUp && this.clipManager != null) {
            doSetUp();
            this.alreadySetUp = true;
            if (!NoClips.class.isInstance(this)) {
                this.amount = this.clipManager.getDefaultClipPoints();
                Logger.debug("==600==", "defaultClipPoints = %s", (Object) Integer.valueOf(this.amount));
                try {
                    GridJSON grid = (GridJSON) Util.JSONToObj(AdManager.getAdManagerCallback().getActivity(), GridManager.FILE_JSON_RESPONSE, GridJSON.class);
                    if (grid.iapuPacks != null) {
                        String iapUid = getIAPUID();
                        for (GridJSON.IAPPack pack : grid.iapuPacks) {
                            if (iapUid.equals(pack.id) && pack.items != null && !pack.items.isEmpty()) {
                                this.amount = pack.items.get(0).amount;
                                Logger.debug("==600==", "iapuPack for: %s, amount: %s", iapUid, Integer.valueOf(this.amount));
                                break;
                            }
                        }
                        if (this.amount <= 0) {
                            Logger.error("==600==", "Missing IAPU PACK for %s. Must be handled in BE!!!", (Object) getProviderID());
                        }
                    }
                    Logger.debug("==1600==", "Clip load timeout = %s", (Object) Long.valueOf(this.timeout));
                } catch (IOException e) {
                }
            }
        }
    }

    protected void doSetUp() {
    }

    boolean loadClipAndCheckIfDisabled() {
        if (!this.isDisabled) {
            return loadClip();
        }
        Logger.warning(TAG, "%s has been disabled because of some error", (Object) getProviderID());
        return false;
    }

    public boolean haveClip() {
        return this.hasClip;
    }

    public void setCheckPointsOnLoadClip(boolean checkPointsOnLoadClip) {
        this.checkPointsOnLoadClip = checkPointsOnLoadClip;
    }

    public void setSubmitTime(long tm) {
        this.submitTime = tm;
    }

    protected String getUserID() {
        Activity main = AdManager.getAdManagerCallback().getActivity();
        return Util.getUniqueUserID(main);
    }

    protected int getPoints() {
        return OfferProvider.getO7Points(getO7CallProviderID(), getUserID());
    }

    protected boolean spendPoints(Activity main, int points) {
        return OfferProvider.spendO7Points(points, getO7CallProviderID(), getUserID());
    }

    protected boolean clearPoints() {
        Logger.debug("==600==", "clearPoints");
        return OfferProvider.spendO7Points(Integer.MAX_VALUE, getO7CallProviderID(), getUserID());
    }

    public boolean canOnlyGiveGC() {
        return false;
    }

    public void videoCompleted() {
        videoCompleted(getAmount());
    }

    protected void videoCompleted(int pointsAmount) {
        videoCompleted(pointsAmount, false);
    }

    protected void videoCompleted(int pointsAmount, boolean clearPointsOnO7Server) {
        if (this.clipManager != null) {
            Logger.debug("==600==", "videoCompleted: %s", (Object) getProviderID());
            Logger.debug("==600==", "amount = %s", (Object) Integer.valueOf(pointsAmount));
            boolean isVideoCompleted = pointsAmount > 0;
            if (getAmount() <= 0) {
                this.clipManager.showMsg("Missing IAPU pack for: " + getIAPUID() + " !!!", 1);
            }
            if (isVideoCompleted || !this.clipManager.checkForZeroPoints) {
                if (isVideoCompleted) {
                    this.clipManager.log("completed", getGridName(), getPosition());
                }
                AdManager.getAdManagerCallback().gotClipPoints(this, pointsAmount);
                if (clearPointsOnO7Server && isVideoCompleted) {
                    Logger.debug("==600==", "clearing points on server for: %s", (Object) getProviderID());
                    new Thread(new Runnable() { // from class: com.outfit7.talkingfriends.clips.ClipProvider.1
                        @Override // java.lang.Runnable
                        public void run() {
                            ClipProvider.this.clearPoints();
                        }
                    }).start();
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void gotPoints(int points) {
        Logger.debug("==600==", "points registered on BE: %s for provider: %s", Integer.valueOf(points), getProviderID());
        if (points > 0) {
            Activity main = AdManager.getAdManagerCallback().getActivity();
            spendPoints(main, points);
        }
    }

    protected void checkPoints() {
        checkPointsPool.submit(new Runnable() { // from class: com.outfit7.talkingfriends.clips.ClipProvider.2
            @Override // java.lang.Runnable
            public void run() {
                int points = ClipProvider.this.getPoints();
                ClipProvider.this.gotPoints(points);
            }
        });
    }

    boolean isInTestMode() {
        return AdManager.getAdManagerCallback().getAdManager().runAdsInTestMode();
    }

    boolean isInDebugMode() {
        return AdManager.getAdManagerCallback().isInDebugMode();
    }

    protected Activity getActivity() {
        return AdManager.getAdManagerCallback().getActivity();
    }

    public void setPosition(int position) {
        this.position = position;
    }

    public int getPosition() {
        return this.position;
    }

    public void cleanUp() {
    }

    public boolean isVolatile() {
        return false;
    }

    public void setShouldClearTms(boolean shouldClearTms) {
        this.shouldClearTms = shouldClearTms;
    }

    public boolean shouldClearTms() {
        return this.shouldClearTms;
    }

    boolean canUseOver13AdPositions() {
        return AdManager.canUseOver13AdPositions();
    }

    public String toString() {
        return getProviderID() + "@" + hashCode();
    }

    public int getPayload() {
        return this.fpPayload.payload;
    }

    public long getTimestamp() {
        return this.fpPayload.timestamp;
    }

    public void setTimestampAndPayload() {
        this.fpPayload = new AdProviderBase.FingerprintPayload();
    }

    protected boolean canUse(boolean is13plus) {
        AdManager.getAdManagerCallback().getAdManager();
        O7AdInfo o7AdInfo = AdManager.getAdInfo(AdManager.getAdManagerCallback().getActivity());
        if (!is13plus || !o7AdInfo.isLAT) {
            return true;
        }
        Logger.debug(TAG, "LAT enabled, bailing out");
        return false;
    }

    public void setGridParams(String str) {
        Logger.debug("==234==", "json = %s", (Object) str);
        this.gridParams = (T) newGridParams();
        Logger.debug("==234==", "new gridParams  = %s", (Object) this.gridParams);
        String name = this.gridParams.getClass().getName();
        if (name != null && name.contains("S2SClips")) {
            Logger.debug("==234==", "Skipping S2S class from setting grid params with name: %s", (Object) name);
            return;
        }
        try {
            this.gridParams = (T) Util.JSONStringToObj(str, this.gridParams.getClass());
            Logger.debug("==234==", "grid gridParams = %s", (Object) this.gridParams);
            int i = this.gridParams.cfg.timeout;
            if (i > 0) {
                Logger.debug("==234==", "grid gridParams individual custom timeout: %s", (Object) Integer.valueOf(i));
                setTimeout(i);
            }
        } catch (Exception e) {
            Logger.error("==234==", "", (Throwable) e);
        }
    }

    protected T getGridParams() {
        return this.gridParams == null ? (T) newGridParams() : this.gridParams;
    }

    AdManager getAdManager() {
        return AdManager.getAdManagerCallback().getAdManager();
    }

    public void setGridName(String name) {
        this.gridName = name;
    }

    public String getGridName() {
        return this.gridName == null ? getProviderID() : this.gridName;
    }

    public void markSetupDone() {
        this.setupDone = true;
    }

    public boolean setupDone() {
        return this.setupDone;
    }
}
