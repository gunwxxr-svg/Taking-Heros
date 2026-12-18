package com.bee7.sdk.publisher;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.utils.Logger;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class PromoConfiguration {
    private static final String KEY_PC_APPS = "a";
    private static final String KEY_PC_GWC = "gWC";
    private static final String KEY_PC_IMPSURL = "imsU";
    private static final String KEY_PC_LOOPOFFERS = "lO";
    private static final String KEY_PC_OFFERS = "o";
    private static final String KEY_PC_PC = "pc";
    private static final String KEY_RW_AMOUNT = "rA";
    private static final String KEY_RW_ENABLED = "rE";
    private static final String KEY_RW_INTERVAL = "rIH";
    private List<AppConfiguration> apps;
    private String impressionUrl;
    private Roll loopOffers;
    private List<OfferConfiguration> offers;
    private int rewardAmount;
    private boolean rewardEnabled;
    private int rewardInterval;

    public static class OfferConfiguration {
        private static final String KEY_PC_ACTIONURL = "aU";
        private static final String KEY_PC_APPID = "aId";
        private static final String KEY_PC_CAP = "vC";
        private static final String KEY_PC_CLICKURL = "cU";
        private static final String KEY_PC_CREATIVEURL = "vcU";
        private static final String KEY_PC_ICONURL = "icU";
        private static final String KEY_PC_ID = "id";
        private static final String KEY_PC_IMPURL = "imU";
        private static final String KEY_PC_NAME = "n";
        private static final String KEY_PC_REWARD = "vR";
        private static final String KEY_PC_SIGNATURE = "s";
        private static final String KEY_PC_VIDEOURL = "vU";
        private String actionUrl;
        private String appId;
        private String clickUrl;
        private String creativeUrl;
        private String iconUrl;
        private String impressionUrl;
        private String name;
        private long offerId;
        private int reward;
        private String signature;
        private int videoCap;
        private String videoUrl;

        public OfferConfiguration(JSONObject configJ) {
            this.appId = configJ.optString(KEY_PC_APPID, "");
            this.actionUrl = configJ.optString(KEY_PC_ACTIONURL, "");
            this.clickUrl = configJ.optString(KEY_PC_CLICKURL, "");
            this.impressionUrl = configJ.optString(KEY_PC_IMPURL, "");
            this.iconUrl = configJ.optString(KEY_PC_ICONURL, "");
            this.videoUrl = configJ.optString(KEY_PC_VIDEOURL, "");
            this.creativeUrl = configJ.optString(KEY_PC_CREATIVEURL, "");
            this.reward = configJ.optInt(KEY_PC_REWARD, 10);
            this.videoCap = configJ.optInt(KEY_PC_CAP, 2);
            this.name = configJ.optString(KEY_PC_NAME, "");
            this.offerId = configJ.optLong("id", 0L);
            this.signature = configJ.optString(KEY_PC_SIGNATURE, "");
        }

        public String getAppId() {
            return this.appId;
        }

        public String getActionUrl() {
            return this.actionUrl;
        }

        public String getClickUrl() {
            return this.clickUrl;
        }

        public String getImpressionUrl() {
            return this.impressionUrl;
        }

        public String getIconUrl() {
            return this.iconUrl;
        }

        public String getVideoUrl() {
            return this.videoUrl;
        }

        public String getCreativeUrl() {
            return this.creativeUrl;
        }

        public int getReward() {
            return this.reward;
        }

        public int getVideoCap() {
            return this.videoCap;
        }

        public String getName() {
            return this.name;
        }

        public long getOfferId() {
            return this.offerId;
        }

        public String getSignature() {
            return this.signature;
        }

        public String toString() {
            return "OfferConfiguration id=" + this.appId;
        }
    }

    public static class AppConfiguration {
        private static final String KEY_PC_APPID = "aId";
        private static final String KEY_PC_AUTOCONNECT = "aC";
        private static final String KEY_PC_CURRENCYURL = "vcU";
        private static final String KEY_PC_ICONURL = "icU";
        private static final String KEY_PC_NAME = "n";
        private String appId;
        private boolean autoConnect;
        private String currencyUrl;
        private String iconUrl;
        private String name;

        public AppConfiguration(JSONObject configJ) {
            this.appId = configJ.optString(KEY_PC_APPID, "");
            this.iconUrl = configJ.optString(KEY_PC_ICONURL, "");
            this.currencyUrl = configJ.optString(KEY_PC_CURRENCYURL, "");
            this.name = configJ.optString(KEY_PC_NAME, "");
            this.autoConnect = configJ.optBoolean(KEY_PC_AUTOCONNECT, true);
        }

        public String getAppId() {
            return this.appId;
        }

        public String getIconUrl() {
            return this.iconUrl;
        }

        public String getCurrencyUrl() {
            return this.currencyUrl;
        }

        public String getName() {
            return this.name;
        }

        public boolean isAutoConnect() {
            return this.autoConnect;
        }

        public String toString() {
            return "AppConfiguration id=" + this.appId;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    public static final class Roll {
        private static final /* synthetic */ Roll[] $VALUES = null;
        public static final Roll NO_ROLLING = null;
        public static final Roll ROLL_LEFT = null;
        public static final Roll ROLL_RIGHT = null;
        public static final Roll SHUFFLE = null;

        static {
            Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/sdk/publisher/PromoConfiguration$Roll;-><clinit>()V");
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.bee7", "Lcom/bee7/sdk/publisher/PromoConfiguration$Roll;-><clinit>()V");
            safedk_PromoConfiguration$Roll_clinit_f296c1a7ede4d3b85ce8bddf9139135b();
            startTimeStats.stopMeasure("Lcom/bee7/sdk/publisher/PromoConfiguration$Roll;-><clinit>()V");
        }

        private Roll(String str, int i) {
            super(str, i);
        }

        public static Roll valueOf(String name) {
            return (Roll) Enum.valueOf(Roll.class, name);
        }

        public static Roll[] values() {
            return (Roll[]) $VALUES.clone();
        }

        static void safedk_PromoConfiguration$Roll_clinit_f296c1a7ede4d3b85ce8bddf9139135b() {
            NO_ROLLING = new Roll("NO_ROLLING", 0);
            ROLL_LEFT = new Roll("ROLL_LEFT", 1);
            ROLL_RIGHT = new Roll("ROLL_RIGHT", 2);
            SHUFFLE = new Roll("SHUFFLE", 3);
            $VALUES = new Roll[]{NO_ROLLING, ROLL_LEFT, ROLL_RIGHT, SHUFFLE};
        }
    }

    public PromoConfiguration(JSONObject configJ) {
        JSONObject gwC;
        if (configJ != null) {
            try {
                JSONObject pC = configJ.getJSONObject(KEY_PC_PC);
                if (pC != null && (gwC = pC.getJSONObject(KEY_PC_GWC)) != null) {
                    if (gwC.has(KEY_PC_OFFERS)) {
                        JSONArray offersJ = getJSONArrayFromObject(gwC, KEY_PC_OFFERS);
                        this.offers = new ArrayList(offersJ.length());
                        for (int i = 0; i < offersJ.length(); i++) {
                            JSONObject offerJ = (JSONObject) offersJ.get(i);
                            if (offerJ != null) {
                                this.offers.add(new OfferConfiguration(offerJ));
                            }
                        }
                    } else {
                        this.offers = new ArrayList(0);
                    }
                    if (gwC.has("a")) {
                        JSONArray appsJ = getJSONArrayFromObject(gwC, "a");
                        this.apps = new ArrayList(appsJ.length());
                        for (int i2 = 0; i2 < appsJ.length(); i2++) {
                            JSONObject appJ = (JSONObject) appsJ.get(i2);
                            if (appJ != null) {
                                this.apps.add(new AppConfiguration(appJ));
                            }
                        }
                    } else {
                        this.apps = new ArrayList(0);
                    }
                    this.impressionUrl = gwC.optString(KEY_PC_IMPSURL, "");
                    this.loopOffers = Roll.valueOf(gwC.optString(KEY_PC_LOOPOFFERS, "NO_ROLLING"));
                    this.rewardEnabled = gwC.optBoolean(KEY_RW_ENABLED, false);
                    this.rewardAmount = gwC.optInt(KEY_RW_AMOUNT, 200);
                    this.rewardInterval = gwC.optInt(KEY_RW_INTERVAL, 8) * 60 * 60;
                    return;
                }
            } catch (JSONException e) {
                com.bee7.sdk.common.util.Logger.debug("PromoConfig", e, "Failed to parse configuration", new Object[0]);
            }
        }
        this.offers = new ArrayList(0);
        this.apps = new ArrayList(0);
        this.impressionUrl = "";
        this.loopOffers = Roll.NO_ROLLING;
        this.rewardEnabled = false;
    }

    public List<OfferConfiguration> getOffers() {
        return this.offers;
    }

    public List<AppConfiguration> getApps() {
        return this.apps;
    }

    public String getImpressionUrl() {
        return this.impressionUrl;
    }

    public Roll getLoopOffers() {
        return this.loopOffers;
    }

    public boolean isRewardEnabled() {
        return this.rewardEnabled;
    }

    public int getRewardAmount() {
        return this.rewardAmount;
    }

    public int getRewardInterval() {
        return this.rewardInterval;
    }

    public boolean containsOffer(String appId) {
        if (this.offers == null || this.offers.size() <= 0) {
            return false;
        }
        for (OfferConfiguration offer : this.offers) {
            if (offer.getAppId().equals(appId)) {
                return true;
            }
        }
        return false;
    }

    public boolean containsApp(String appId) {
        if (this.apps == null || this.apps.size() <= 0) {
            return false;
        }
        for (AppConfiguration offer : this.apps) {
            if (offer.getAppId().equals(appId)) {
                return true;
            }
        }
        return false;
    }

    private JSONArray getJSONArrayFromObject(JSONObject object, String key) {
        JSONArray array = object.optJSONArray(key);
        if (array == null) {
            array = new JSONArray();
            JSONObject tmp = object.optJSONObject(key);
            if (tmp != null) {
                array.put(tmp);
            }
        }
        return array;
    }

    public String toString() {
        StringBuilder builder = new StringBuilder();
        builder.append("PromoConfiguration [offers=");
        builder.append(this.offers != null ? this.offers.toString() : "");
        builder.append("; apps=");
        builder.append(this.apps != null ? this.apps.toString() : "");
        builder.append("; impUrl=");
        builder.append(this.impressionUrl);
        return builder.toString();
    }
}
