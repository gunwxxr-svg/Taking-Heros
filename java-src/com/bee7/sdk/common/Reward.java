package com.bee7.sdk.common;

import com.bee7.sdk.common.util.Utils;
import com.ironsource.sdk.constants.Constants;
import com.my.target.aa;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.net.URL;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class Reward implements NonObfuscatable {
    private String appId;
    private int bee7Points;
    private String cachedIconUrl;
    private String cachedVcIconUrl;
    private long campaignId;
    private String description;
    private boolean filterByMax;
    private boolean hidden;
    private boolean isCapped;
    private Map<String, String> l10nDescriptions;
    private Map<String, String> l10nNames;
    private Map<String, String> l10nShortNames;
    private Map<String, String> l10nVcNames;
    private String name;
    private long pendingId;
    private String shortName;
    private Map<String, URL> sizeIconUrls;
    private Map<String, URL> sizeVcIconUrls;
    private String vcName;
    private boolean videoReward;
    private int virtualCurrencyAmount;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX INFO: loaded from: classes2.dex */
    public static final class IconUrlSize implements NonObfuscatable {
        private static final /* synthetic */ IconUrlSize[] $VALUES = null;
        public static final IconUrlSize LARGE = null;
        public static final IconUrlSize SMALL = null;

        static {
            Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/sdk/common/Reward$IconUrlSize;-><clinit>()V");
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.bee7", "Lcom/bee7/sdk/common/Reward$IconUrlSize;-><clinit>()V");
            safedk_Reward$IconUrlSize_clinit_c8f93f72408cb9103efa3347d9b6f388();
            startTimeStats.stopMeasure("Lcom/bee7/sdk/common/Reward$IconUrlSize;-><clinit>()V");
        }

        private IconUrlSize(String str, int i) {
            super(str, i);
        }

        public static IconUrlSize valueOf(String name) {
            return (IconUrlSize) Enum.valueOf(IconUrlSize.class, name);
        }

        public static IconUrlSize[] values() {
            return (IconUrlSize[]) $VALUES.clone();
        }

        static void safedk_Reward$IconUrlSize_clinit_c8f93f72408cb9103efa3347d9b6f388() {
            SMALL = new IconUrlSize("SMALL", 0);
            LARGE = new IconUrlSize("LARGE", 1);
            $VALUES = new IconUrlSize[]{SMALL, LARGE};
        }
    }

    public Reward(int bee7Points, int virtualCurrencyAmount, String appId, String name, Map<String, String> l10nNames, String shortName, Map<String, String> l10nShortNames, String description, Map<String, String> l10nDescriptions, Map<String, URL> sizeIconUrls, boolean isCapped, long campaignId) {
        this(bee7Points, virtualCurrencyAmount, appId, name, l10nNames, shortName, l10nShortNames, description, l10nDescriptions, sizeIconUrls, null, null, null, isCapped, campaignId);
    }

    public Reward(int bee7Points, int virtualCurrencyAmount, String appId, String name, Map<String, String> l10nNames, String shortName, Map<String, String> l10nShortNames, String description, Map<String, String> l10nDescriptions, Map<String, URL> sizeIconUrls, String vcName, Map<String, String> l10nVcNames, Map<String, URL> sizeVcIconUrls, boolean isCapped, long campaignId) {
        this.bee7Points = bee7Points;
        this.virtualCurrencyAmount = virtualCurrencyAmount;
        this.appId = appId;
        this.name = name;
        this.l10nNames = l10nNames;
        this.shortName = shortName;
        this.l10nShortNames = l10nShortNames;
        this.description = description;
        this.l10nDescriptions = l10nDescriptions;
        this.sizeIconUrls = sizeIconUrls;
        this.vcName = vcName;
        this.l10nVcNames = l10nVcNames;
        this.sizeVcIconUrls = sizeVcIconUrls;
        this.isCapped = isCapped;
        this.campaignId = campaignId;
        this.videoReward = false;
        this.hidden = false;
        this.pendingId = System.currentTimeMillis();
        this.filterByMax = false;
    }

    public Reward(int bee7Points, String appId, long campaignId) {
        this.bee7Points = bee7Points;
        this.appId = appId;
        this.isCapped = false;
        this.campaignId = campaignId;
        this.videoReward = false;
        this.filterByMax = false;
    }

    public Reward(String dataJ) {
        try {
            JSONObject obj = new JSONObject(dataJ);
            this.bee7Points = obj.optInt("bee7Points", 0);
            this.virtualCurrencyAmount = obj.optInt("virtualCurrencyAmount", 0);
            this.appId = obj.optString("appId", "");
            this.name = obj.optString("name", "");
            this.l10nNames = Utils.convertToStringMap(obj.optJSONObject("l10nNames"));
            this.shortName = obj.optString("shortName", "");
            this.l10nShortNames = Utils.convertToStringMap(obj.optJSONObject("l10nShortNames"));
            this.description = obj.optString("description", "");
            this.l10nDescriptions = Utils.convertToStringMap(obj.optJSONObject("l10nDescriptions"));
            this.sizeIconUrls = Utils.convertToUrlMap(obj.optJSONObject("sizeIconUrls"));
            this.vcName = obj.optString("virtualCurrencyName", "");
            this.l10nVcNames = Utils.convertToStringMap(obj.optJSONObject("l10nVirtualCurrencyNames"));
            this.sizeVcIconUrls = Utils.convertToUrlMap(obj.optJSONObject("sizeVirtualCurrencyIconUrls"));
            this.isCapped = false;
            this.campaignId = 0L;
            this.videoReward = obj.optBoolean("videoReward", false);
            this.hidden = obj.optBoolean(aa.e.bk, false);
            this.pendingId = obj.optLong("pendingId", System.currentTimeMillis());
        } catch (Exception e) {
        }
    }

    public void addRewardAmount(int bee7Points, int virtualCurrencyAmount) {
        this.bee7Points += bee7Points;
        this.virtualCurrencyAmount += virtualCurrencyAmount;
    }

    public int getBee7Points() {
        return this.bee7Points;
    }

    public int getVirtualCurrencyAmount() {
        return this.virtualCurrencyAmount;
    }

    public void setVirtualCurrencyAmount(int virtualCurrencyAmount) {
        this.virtualCurrencyAmount = virtualCurrencyAmount;
    }

    public String getAppId() {
        return this.appId;
    }

    public String getLocalizedName() {
        String name;
        return (this.l10nNames == null || (name = this.l10nNames.get(Utils.getLanguageCode())) == null) ? this.name : name;
    }

    public String getLocalizedShortName() {
        String name;
        return (this.l10nShortNames == null || (name = this.l10nShortNames.get(Utils.getLanguageCode())) == null) ? this.shortName : name;
    }

    public String getLocalizedDescription() {
        String description;
        return (this.l10nDescriptions == null || (description = this.l10nDescriptions.get(Utils.getLanguageCode())) == null) ? this.description : description;
    }

    public URL getIconUrl(IconUrlSize size) {
        String sizeS;
        if (this.sizeIconUrls == null) {
            return null;
        }
        switch (AnonymousClass1.$SwitchMap$com$bee7$sdk$common$Reward$IconUrlSize[size.ordinal()]) {
            case 1:
                sizeS = "small";
                break;
            case 2:
                sizeS = "large";
                break;
            default:
                return null;
        }
        return this.sizeIconUrls.get(sizeS);
    }

    /* JADX INFO: renamed from: com.bee7.sdk.common.Reward$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$bee7$sdk$common$Reward$IconUrlSize = null;

        static {
            Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/sdk/common/Reward$1;-><clinit>()V");
            if (DexBridge.isSDKEnabled("com.bee7")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.bee7", "Lcom/bee7/sdk/common/Reward$1;-><clinit>()V");
                safedk_Reward$1_clinit_6b8a4e3de736084811f5c9ab5ecd1dd8();
                startTimeStats.stopMeasure("Lcom/bee7/sdk/common/Reward$1;-><clinit>()V");
            }
        }

        static void safedk_Reward$1_clinit_6b8a4e3de736084811f5c9ab5ecd1dd8() {
            $SwitchMap$com$bee7$sdk$common$Reward$IconUrlSize = new int[IconUrlSize.values().length];
            try {
                $SwitchMap$com$bee7$sdk$common$Reward$IconUrlSize[IconUrlSize.SMALL.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                $SwitchMap$com$bee7$sdk$common$Reward$IconUrlSize[IconUrlSize.LARGE.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
        }
    }

    public String getLocalizedVirtualCurrencyName() {
        String name;
        return (this.l10nVcNames == null || (name = this.l10nVcNames.get(Utils.getLanguageCode())) == null) ? this.vcName : name;
    }

    public URL getVirtualCurrencyIconUrl(IconUrlSize size) {
        String sizeS;
        if (this.sizeVcIconUrls == null) {
            return null;
        }
        switch (AnonymousClass1.$SwitchMap$com$bee7$sdk$common$Reward$IconUrlSize[size.ordinal()]) {
            case 1:
                sizeS = "small";
                break;
            case 2:
                sizeS = "large";
                break;
            default:
                return null;
        }
        return this.sizeVcIconUrls.get(sizeS);
    }

    public boolean isCapped() {
        return this.isCapped;
    }

    public long getCampaignId() {
        return this.campaignId;
    }

    public boolean isVideoReward() {
        return this.videoReward;
    }

    public void setVideoReward(boolean videoReward) {
        this.videoReward = videoReward;
    }

    public boolean isHidden() {
        return this.hidden;
    }

    public void setHidden(boolean hidden) {
        this.hidden = hidden;
    }

    public String getPending() {
        return String.valueOf(this.pendingId);
    }

    public void setFilterByMax(boolean filterByMax) {
        this.filterByMax = filterByMax;
    }

    public boolean isFilterByMax() {
        return this.filterByMax;
    }

    public void setCachedIconUrl(String cachedIconUrl) {
        this.cachedIconUrl = cachedIconUrl;
        com.bee7.sdk.common.util.Logger.debug("Reward CachedIcon", "cachedIconUrl: " + cachedIconUrl, new Object[0]);
    }

    public void setCachedVcIconUrl(String cachedVcIconUrl) {
        this.cachedVcIconUrl = cachedVcIconUrl;
        com.bee7.sdk.common.util.Logger.debug("Reward CachedIcon", "cachedVcIconUrl: " + cachedVcIconUrl, new Object[0]);
    }

    public String getCachedIconUrl() {
        return this.cachedIconUrl;
    }

    public String getCachedVcIconUrl() {
        return this.cachedVcIconUrl;
    }

    public JSONObject toJson() {
        JSONObject dataJ = new JSONObject();
        try {
            dataJ.put("bee7Points", getBee7Points());
            dataJ.put("virtualCurrencyAmount", getVirtualCurrencyAmount());
            dataJ.put("appId", getAppId());
            dataJ.put("name", this.name);
            if (this.l10nNames != null && !this.l10nNames.isEmpty()) {
                dataJ.put("l10nNames", new JSONObject(this.l10nNames));
            }
            dataJ.put("shortName", this.shortName);
            if (this.l10nShortNames != null && !this.l10nShortNames.isEmpty()) {
                dataJ.put("l10nShortNames", new JSONObject(this.l10nShortNames));
            }
            dataJ.put("description", this.description);
            if (this.l10nDescriptions != null && !this.l10nDescriptions.isEmpty()) {
                dataJ.put("l10nDescriptions", new JSONObject(this.l10nDescriptions));
            }
            if (this.sizeIconUrls != null && !this.sizeIconUrls.isEmpty()) {
                dataJ.put("sizeIconUrls", new JSONObject(this.sizeIconUrls));
            }
            dataJ.put("virtualCurrencyName", this.vcName);
            if (this.l10nVcNames != null && !this.l10nVcNames.isEmpty()) {
                dataJ.put("l10nVirtualCurrencyNames", new JSONObject(this.l10nVcNames));
            }
            if (this.sizeVcIconUrls != null && !this.sizeVcIconUrls.isEmpty()) {
                dataJ.put("sizeVirtualCurrencyIconUrls", new JSONObject(this.sizeVcIconUrls));
            }
            dataJ.put("videoReward", this.videoReward);
            dataJ.put(aa.e.bk, this.hidden);
            dataJ.put("pendingId", this.pendingId);
            dataJ.put("cachedIconUrl", this.cachedIconUrl);
            dataJ.put("cachedVcIconUrl", this.cachedVcIconUrl);
            return dataJ;
        } catch (JSONException e) {
            throw new InternalError("Got impossible JSONException");
        }
    }

    public String toString() {
        return "Reward [bee7Points=" + this.bee7Points + ", virtualCurrencyAmount=" + this.virtualCurrencyAmount + ", appId=" + this.appId + ", name=" + this.name + ", l10nNames=" + this.l10nNames + ", shortName=" + this.shortName + ", l10nShortNames=" + this.l10nShortNames + ", description=" + this.description + ", l10nDescriptions=" + this.l10nDescriptions + ", sizeIconUrls=" + this.sizeIconUrls + ", vcName=" + this.vcName + ", l10nVcNames=" + this.l10nVcNames + ", sizeVcIconUrls=" + this.sizeVcIconUrls + Constants.RequestParameters.RIGHT_BRACKETS + ", video=" + this.videoReward + ", hidden=" + this.hidden + ", cachedIconUrl=" + this.cachedIconUrl + ", cachedVcIconUrl=" + this.cachedVcIconUrl;
    }
}
