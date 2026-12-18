package com.bee7.sdk.publisher;

import android.content.Context;
import android.graphics.Color;
import android.net.Uri;
import com.bee7.sdk.adunit.VideoAdUnit;
import com.bee7.sdk.common.AbstractConfiguration;
import com.bee7.sdk.common.NonObfuscatable;
import com.bee7.sdk.common.util.Logger;
import com.bee7.sdk.common.util.SharedPreferencesHelper;
import com.bee7.sdk.common.util.Utils;
import com.google.android.gms.common.internal.GmsIntents;
import com.ironsource.sdk.constants.Constants;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.smaato.soma.bannerutilities.constant.Values;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class PublisherConfiguration extends AbstractConfiguration implements NonObfuscatable {
    private static final String KEY_ADUNITS_CONFIG = "adUnits";
    private static final String KEY_ALLOW_APK_MARKET_URI = "allowApkMarketUri";
    private static final String KEY_APP_METRICS_CONFIG = "appMetricsConfig";
    private static final String KEY_BANNER_NOTIFICATION = "bannerNotificationConfig";
    private static final String KEY_CLICKED_ADVERTISERS = "clickedAdvertisers";
    private static final String KEY_CLICK_RESOLVE_ENABLED = "clickResolveEnabled";
    private static final String KEY_CONVERSION_TRACKING = "conversionTrackingEnabled";
    private static final String KEY_CUSTOM_NOTIFICATIONS_OFFSET = "customNotificationsOffset";
    private static final String KEY_DISABLED_ADVERTISERS = "disabledAdvertisers";
    private static final String KEY_DISABLE_GAME_WALL = "gameWallDisabled";
    private static final String KEY_EXCHANGE_RATE = "exchangeRate";
    private static final String KEY_EXT_PROMO_ENABLED = "extCrossPromoEnabled";
    private static final String KEY_FREQUENCY_CAP_CONFIG = "frequencyCapConfig";
    private static final String KEY_GAME_WALL_CONFIG = "gameWallConfig";
    private static final String KEY_INSTALLED_ADVERTISERS = "installedAdvertisers";
    private static final String KEY_LOC_ASYNC_REWARDS_ENABLED = "localAsyncRewardsEnabled";
    private static final String KEY_MAX_POINTS_PER_REWARD = "maxCappedAmount";
    private static final String KEY_PENDING_NBR_ENABLED = "pendingNBREnabled";
    private static final String KEY_QUERY_ADVERTISERS = "advertisersQuery";
    private static final String KEY_REENGAGE_CONFIG = "reengagementConfig";
    private static final String KEY_REPORTING_ID = "reportingId";
    private static final String KEY_REPORTING_ID_CHANGED = "reportingIdChanged";
    private static final String KEY_REPORTING_ID_TS = "reportingIdTs";
    private static final String KEY_REWARDING_FAILED_EVENT_RETRY_INTERVAL = "rewardingFailedEventRetryIntervalSecs";
    private static final String KEY_REWARDING_SVC_NOTIFICATIONS = "rewardingSvcNotificationsEnabled";
    private static final String KEY_REWARDING_SVC_TASKS_ENABLED = "rewardingSvcTasksEnabled";
    private static final String KEY_REWARDING_SVC_TIMEOUT = "rewardingSvcTimeout";
    private static final String KEY_REWARD_NOTIFICATION_ASSETS = "rewardNotificationAssets";
    private static final String KEY_REWARD_NOTIFICATION_TIMEOUT = "rewardNotificationTimeout";
    private static final String KEY_REWARD_STRATEGIES = "rewardStrategies";
    private static final String KEY_SERVER_REWARDS_ENABLED = "serverRewardsEnabled";
    private static final String KEY_SESSION_MIN_TIMEOUT_SECONDS = "sessionMinTimeoutSecs";
    private static final String KEY_SHOW_USER_RATINGS = "showUserRatings";
    private static final String KEY_SLOT_PLAN = "slotPlan";
    private static final String KEY_START_URI = "startURI";
    private static final String KEY_VIDEO_PREQUAL_GLOBAL_CONFIG = "videoPrequalGlobalConfig";
    private final Map<String, AdUnitConfig> adUnitsConfig;
    private final AdvertisersQuery advertisersQuery;
    private final boolean allowApkMarketUri;
    private final AppMetricsConfig appMetricsConfig;
    private final BannerNotificationConfig bannerNotificationConfig;
    private final boolean clickResolveEnabled;
    private JSONObject configJOr;
    private final boolean conversionTrackingEnabled;
    private final int customNotificationsMargin;
    private final boolean disableGameWall;
    private final Set<String> disabledAdvertisers;
    private final float exchangeRate;
    private final List<Advertiser> expiredAdvertisers;
    private final boolean extCrossPromoEnabled;
    private final FrequencyCappingConfiguration frequencyCappingConfiguration;
    private final List<Advertiser> installedAdvertisers;
    private final boolean localAsyncRewardsEnabled;
    private final int maxPointsPerReward;
    private final NotificationAssets notificationAssets;
    private final int notificationTimeout;
    private final boolean pendingNBREnabled;
    private final ReengageConfig reengageConfig;
    private final String reportingId;
    private final boolean reportingIdChanged;
    private final long reportingIdTs;
    private final List<AbstractConfiguration.RewardStrategy> rewardStrategies;
    private final long rewardingFailedEventRetryInterval;
    private final boolean rewardingSvcNotificationsEnabled;
    private final boolean rewardingSvcTasksEnabled;
    private final int rewardingSvcTimeout;
    private final boolean serverRewardsEnabled;
    private final int sessionMinTimeoutSeconds;
    private final boolean sessionTrackingEnabled;
    private final boolean showUserRatings;
    private final Uri startUri;
    private final long tsOffset;

    /* JADX INFO: loaded from: classes3.dex */
    public static class AdvertiserAssets {
        private static final String KEY_DESCRIPTIONS = "description";
        private static final String KEY_ICON_URLS = "iconUrl";
        private static final String KEY_NAMES = "name";
        private static final String KEY_SHORT_NAMES = "shortName";
        private final Map<String, String> l10nDescriptions;
        private final Map<String, String> l10nNames;
        private final Map<String, String> l10nShortNames;
        private final Map<String, URL> sizeIconUrls;

        public AdvertiserAssets(JSONObject assetsJ, boolean isHttpFallbackUrlEnabled) throws JSONException, MalformedURLException {
            JSONObject l10nNamesJ = assetsJ.optJSONObject("name");
            this.l10nNames = Utils.convertToStringMap(l10nNamesJ);
            JSONObject l10nShortNamesJ = assetsJ.optJSONObject(KEY_SHORT_NAMES);
            this.l10nShortNames = Utils.convertToStringMap(l10nShortNamesJ);
            JSONObject l10nDescsJ = assetsJ.optJSONObject("description");
            this.l10nDescriptions = Utils.convertToStringMap(l10nDescsJ);
            JSONObject sizeIconUrlsJ = assetsJ.optJSONObject(KEY_ICON_URLS);
            this.sizeIconUrls = Utils.convertToUrlMap(sizeIconUrlsJ);
            AbstractConfiguration.correctIconsHostUrl(this.sizeIconUrls, isHttpFallbackUrlEnabled);
        }

        public Map<String, String> getL10nNames() {
            return this.l10nNames;
        }

        public Map<String, String> getL10nShortNames() {
            return this.l10nShortNames;
        }

        public Map<String, String> getL10nDescriptions() {
            return this.l10nDescriptions;
        }

        public Map<String, URL> getSizeIconUrls() {
            return this.sizeIconUrls;
        }

        public String toString() {
            return "AdvertiserAssets [l10nNames=" + this.l10nNames + ", l10nShortNames=" + this.l10nShortNames + ", l10nDescriptions=" + this.l10nDescriptions + ", sizeIconUrls=" + this.sizeIconUrls + Constants.RequestParameters.RIGHT_BRACKETS;
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    public static class Advertiser {
        private static final String KEY_ASSETS = "assets";
        private static final String KEY_CAMPAIGN_ID = "campaignId";
        private static final String KEY_CLICK_EXPIRATION_TIME = "clickExpirationTime";
        private static final String KEY_CLICK_REWARD_MAX_TIME = "clickRewardMaxTimeSecs";
        private static final String KEY_CLICK_REWARD_MAX_VAL = "clickRewardMaxValue";
        private static final String KEY_CLICK_REWARD_MIN_TIME = "clickRewardMinTimeSecs";
        private static final String KEY_CLICK_REWARD_MIN_VAL = "clickRewardMinValue";
        private static final String KEY_CLICK_URL = "clickUrl";
        private static final String KEY_CREATIVE_URL = "creativeUrl";
        private static final String KEY_CUSTOM_DATA = "customData";
        private static final String KEY_DESCRIPTION = "description";
        private static final String KEY_FLAG = "flag";
        private static final String KEY_FREQ_CAP_PROB_IMP = "freqCapProbImp";
        private static final String KEY_HIDDEN = "hidden";
        private static final String KEY_ICON_EFFECT = "iconEffect";
        private static final String KEY_ID = "applicationId";
        private static final String KEY_NAME = "name";
        private static final String KEY_OFFER_TYPE = "offerType";
        private static final String KEY_PENDING_INSTALL = "clickOccurred";
        private static final String KEY_PRIORITY = "priority";
        private static final String KEY_REWARD_STRATEGIES = "rewardStrategies";
        private static final String KEY_REWARD_STRATEGY = "rewardStrategy";
        private static final String KEY_SCORE = "score";
        private static final String KEY_SERVING_ID = "servingId";
        private static final String KEY_SHORT_NAME = "shortName";
        private static final String KEY_SHOW_GW_TITLE = "showGameWallTitle";
        private static final String KEY_SHOW_VIDEO_BUTTON = "showVideoButton";
        private static final String KEY_START_URI = "startURI";
        private static final String KEY_SVC_REWARD_MAX_TIME = "svcRewardMaxTimeSecs";
        private static final String KEY_SVC_REWARD_MAX_VAL = "svcRewardMaxValue";
        private static final String KEY_SVC_REWARD_MIN_TIME = "svcRewardMinTimeSecs";
        private static final String KEY_SVC_REWARD_MIN_VAL = "svcRewardMinValue";
        private static final String KEY_TEST_MODE = "testMode";
        private static final String KEY_USER_RATINGS = "userRatings";
        private static final String KEY_VIDEO_PREQUAL_CONFIG = "videoPrequalConfig";
        private static final String KEY_VIDEO_REWARD = "videoReward";
        private static final String KEY_VIDEO_URL = "videoUrl";
        private final AdvertiserAssets assets;
        private final long campaignId;
        private final long clickExpirationTime;
        private final int clickRewardMaxTime;
        private final int clickRewardMaxValue;
        private final int clickRewardMinTime;
        private final int clickRewardMinValue;
        private final URL clickUrl;
        private final String creativeUrl;
        private final String customData;
        private final String description;
        private final String flag;
        private final List<Double> freqCapProbImp;
        private final boolean hidden;
        private final String iconEffect;
        private final String id;
        private final String name;
        private final FrequencyCappingConfiguration.OfferType offerType;
        private final boolean pendingInstall;
        private final int priority;
        private final List<AbstractConfiguration.RewardStrategy> rewardStrategies;
        private final AbstractConfiguration.RewardStrategy rewardStrategy;
        private final double score;
        private final String servingId;
        private final String shortName;
        private final boolean showGWTitle;
        private final boolean showVideoButton;
        private final Uri startUri;
        private final int svcRewardMaxTime;
        private final int svcRewardMaxValue;
        private final int svcRewardMinTime;
        private final int svcRewardMinValue;
        private final double userRatings;
        private final int videoReward;
        private final String videoUrl;

        public Advertiser(JSONObject advertiserJ, boolean isHttpFallbackUrlEnabled) throws JSONException, MalformedURLException {
            this.id = advertiserJ.getString(KEY_ID);
            this.name = advertiserJ.getString("name");
            this.shortName = advertiserJ.optString(KEY_SHORT_NAME);
            this.description = advertiserJ.optString("description");
            this.priority = advertiserJ.optInt(KEY_PRIORITY);
            this.assets = new AdvertiserAssets(advertiserJ.getJSONObject(KEY_ASSETS), isHttpFallbackUrlEnabled);
            this.hidden = advertiserJ.optBoolean("hidden", false);
            if (this.hidden) {
                this.clickUrl = null;
            } else {
                this.clickUrl = new URL(advertiserJ.optString("clickUrl"));
            }
            String startUriStr = advertiserJ.optString(KEY_START_URI);
            if (startUriStr == null || startUriStr.isEmpty()) {
                this.startUri = null;
            } else {
                this.startUri = Uri.parse(startUriStr);
            }
            this.pendingInstall = advertiserJ.optBoolean(KEY_PENDING_INSTALL);
            this.customData = advertiserJ.optString(KEY_CUSTOM_DATA);
            AbstractConfiguration.RewardStrategy tmpRS = AbstractConfiguration.RewardStrategy.LOCAL_SYNC;
            try {
                if (advertiserJ.has(KEY_REWARD_STRATEGY)) {
                    tmpRS = AbstractConfiguration.RewardStrategy.valueOf(advertiserJ.optString(KEY_REWARD_STRATEGY));
                }
            } catch (Exception e) {
                Logger.debug("PublisherConfiguration", "Failed to parse reward strategy:{0}", advertiserJ.getString(KEY_REWARD_STRATEGY));
            }
            this.rewardStrategy = tmpRS;
            this.rewardStrategies = new ArrayList(4);
            JSONArray strategiesJ = null;
            try {
                strategiesJ = advertiserJ.getJSONArray(KEY_REWARD_STRATEGIES);
            } catch (Exception e2) {
                Logger.debug("PublisherConfiguration", "Failed to parse reward strategies", new Object[0]);
            }
            if (strategiesJ != null) {
                for (int i = 0; i < strategiesJ.length(); i++) {
                    try {
                        this.rewardStrategies.add(AbstractConfiguration.RewardStrategy.valueOf(strategiesJ.get(i).toString()));
                    } catch (Exception e3) {
                        Logger.debug("PublisherConfiguration", "Failed to parse reward strategy:{0}", strategiesJ.get(i).toString());
                    }
                }
            }
            int cRewardMaxValue = 0;
            int cRewardMinValue = 0;
            int cRewardMaxTime = 0;
            int cRewardMinTime = 0;
            try {
                cRewardMaxValue = advertiserJ.optInt(KEY_CLICK_REWARD_MAX_VAL);
                cRewardMinValue = advertiserJ.optInt(KEY_CLICK_REWARD_MIN_VAL);
                cRewardMaxTime = advertiserJ.optInt(KEY_CLICK_REWARD_MAX_TIME) * 1000;
                cRewardMinTime = advertiserJ.optInt(KEY_CLICK_REWARD_MIN_TIME) * 1000;
            } catch (Exception e4) {
                Logger.debug("PublisherConfiguration", "Failed to parse click reward parameters", new Object[0]);
            }
            this.clickRewardMaxValue = cRewardMaxValue;
            this.clickRewardMinValue = cRewardMinValue;
            this.clickRewardMaxTime = cRewardMaxTime;
            this.clickRewardMinTime = cRewardMinTime;
            this.showGWTitle = advertiserJ.optBoolean(KEY_SHOW_GW_TITLE, true);
            int sRewardMaxValue = 0;
            int sRewardMinValue = 0;
            int sRewardMaxTime = 0;
            int sRewardMinTime = 0;
            try {
                sRewardMaxValue = advertiserJ.optInt(KEY_SVC_REWARD_MAX_VAL);
                sRewardMinValue = advertiserJ.optInt(KEY_SVC_REWARD_MIN_VAL);
                sRewardMaxTime = advertiserJ.optInt(KEY_SVC_REWARD_MAX_TIME) * 1000;
                sRewardMinTime = advertiserJ.optInt(KEY_SVC_REWARD_MIN_TIME) * 1000;
            } catch (Exception e5) {
                Logger.debug("PublisherConfiguration", "Failed to parse service reward parameters", new Object[0]);
            }
            this.svcRewardMaxValue = sRewardMaxValue;
            this.svcRewardMinValue = sRewardMinValue;
            this.svcRewardMaxTime = sRewardMaxTime;
            this.svcRewardMinTime = sRewardMinTime;
            this.campaignId = advertiserJ.optLong(KEY_CAMPAIGN_ID, 0L);
            if (this.clickUrl != null) {
                String scheme = this.clickUrl.getProtocol();
                if (!com.mopub.common.Constants.HTTP.equals(scheme) && !"https".equals(scheme)) {
                    throw new IllegalArgumentException("Unknown scheme '" + scheme + "' in clickUrl=" + this.clickUrl);
                }
            }
            this.servingId = advertiserJ.optString(KEY_SERVING_ID, "");
            this.clickExpirationTime = advertiserJ.optLong(KEY_CLICK_EXPIRATION_TIME, 0L);
            JSONObject VideoPrequalConfig = advertiserJ.optJSONObject(KEY_VIDEO_PREQUAL_CONFIG);
            if (VideoPrequalConfig != null) {
                this.showVideoButton = VideoPrequalConfig.optBoolean(KEY_SHOW_VIDEO_BUTTON, false);
                this.videoUrl = VideoPrequalConfig.optString("videoUrl");
                this.creativeUrl = VideoPrequalConfig.optString(KEY_CREATIVE_URL);
                this.videoReward = VideoPrequalConfig.optInt(KEY_VIDEO_REWARD);
            } else {
                this.showVideoButton = false;
                this.videoUrl = null;
                this.creativeUrl = null;
                this.videoReward = 0;
            }
            double ratingsVal = advertiserJ.optDouble(KEY_USER_RATINGS, -1.0d);
            if (ratingsVal > 0.0d) {
                double tmpVal = Math.ceil(ratingsVal);
                if (tmpVal - ratingsVal > 0.8d) {
                    ratingsVal = tmpVal - 1.0d;
                } else if (tmpVal - ratingsVal > 0.3d) {
                    ratingsVal = tmpVal - 0.5d;
                } else {
                    ratingsVal = tmpVal;
                }
            }
            this.userRatings = ratingsVal;
            this.score = advertiserJ.optDouble(KEY_SCORE, 0.0d);
            this.freqCapProbImp = new ArrayList(10);
            if (advertiserJ.has(KEY_FREQ_CAP_PROB_IMP)) {
                try {
                    JSONArray probImps = advertiserJ.getJSONArray(KEY_FREQ_CAP_PROB_IMP);
                    for (int i2 = 0; i2 < probImps.length(); i2++) {
                        this.freqCapProbImp.add(Double.valueOf(probImps.getDouble(i2)));
                    }
                } catch (Exception ex) {
                    Logger.debug("PublisherConfiguration", ex, "Failed to parse freqCapProbImp", new Object[0]);
                }
            }
            this.offerType = FrequencyCappingConfiguration.OfferType.valueOf(advertiserJ.optString("offerType", "REGULAR"));
            this.flag = advertiserJ.optString(KEY_FLAG);
            this.iconEffect = advertiserJ.optString(KEY_ICON_EFFECT);
        }

        public String getId() {
            return this.id;
        }

        public String getName() {
            return this.name;
        }

        public String getShortName() {
            return this.shortName;
        }

        public String getDescription() {
            return this.description;
        }

        public int getPriority() {
            return this.priority;
        }

        public AdvertiserAssets getAssets() {
            return this.assets;
        }

        public URL getClickUrl() {
            return this.clickUrl;
        }

        public Uri getStartUri() {
            return this.startUri;
        }

        public boolean isPendingInstall() {
            return this.pendingInstall;
        }

        public String getCustomData() {
            return this.customData;
        }

        public AbstractConfiguration.RewardStrategy getRewardStrategy() {
            return this.rewardStrategy;
        }

        public boolean isRewardStrategySupported(AbstractConfiguration.RewardStrategy strategy) {
            return this.rewardStrategies.contains(strategy);
        }

        public boolean isAnyRewardStrategySupported(List<AbstractConfiguration.RewardStrategy> strategies) {
            for (AbstractConfiguration.RewardStrategy strategy : strategies) {
                if (this.rewardStrategies.contains(strategy)) {
                    return true;
                }
            }
            return false;
        }

        public int getClickRewardMaxValue() {
            return this.clickRewardMaxValue;
        }

        public int getClickRewardMinValue() {
            return this.clickRewardMinValue;
        }

        public int getClickRewardMaxTime() {
            return this.clickRewardMaxTime;
        }

        public int getClickRewardMinTime() {
            return this.clickRewardMinTime;
        }

        public boolean isShowGWTitle() {
            return this.showGWTitle;
        }

        public int getSvcRewardMaxValue() {
            return this.svcRewardMaxValue;
        }

        public int getSvcRewardMinValue() {
            return this.svcRewardMinValue;
        }

        public int getSvcRewardMaxTime() {
            return this.svcRewardMaxTime;
        }

        public int getSvcRewardMinTime() {
            return this.svcRewardMinTime;
        }

        public String getServingId() {
            return this.servingId;
        }

        public long getCampaignId() {
            return this.campaignId;
        }

        public long getClickExpirationTime() {
            return this.clickExpirationTime;
        }

        public int getVideoReward() {
            return this.videoReward;
        }

        public String getCreativeUrl() {
            return this.creativeUrl;
        }

        public String getVideoUrl() {
            return this.videoUrl;
        }

        public boolean showVideoButton() {
            return this.showVideoButton;
        }

        public double getUserRatings() {
            return this.userRatings;
        }

        public boolean isHidden() {
            return this.hidden;
        }

        public double getScore() {
            return this.score;
        }

        public List<Double> getFreqCapProbImp() {
            return this.freqCapProbImp;
        }

        public FrequencyCappingConfiguration.OfferType getOfferType() {
            return this.offerType;
        }

        public String getFlag() {
            return this.flag;
        }

        public String getIconEffect() {
            return this.iconEffect;
        }

        public String toString() {
            return "Advertiser [id=" + this.id + ", name=" + this.name + ", shortName=" + this.shortName + ", description=" + this.description + ", priority=" + this.priority + ", assets=" + this.assets + ", clickUrl=" + this.clickUrl + ", startUri=" + this.startUri + ", pendingInstall=" + this.pendingInstall + ", customData=" + this.customData + ", rewardStrategy=" + this.rewardStrategy + ", rewardStrategies=" + this.rewardStrategies + ", getClickRewardMaxValue=" + getClickRewardMaxValue() + ", getClickRewardMinValue=" + getClickRewardMinValue() + ", getClickRewardMaxTime=" + getClickRewardMaxTime() + ", getClickRewardMinTime=" + getClickRewardMinTime() + ", isShowGWTitle=" + isShowGWTitle() + ", getSvcRewardMaxValue=" + getSvcRewardMaxValue() + ", getClickRewardMinValue=" + getSvcRewardMinValue() + ", getClickRewardMaxTime=" + getSvcRewardMaxTime() + ", getSvcRewardMinTime=" + getSvcRewardMinTime() + ", servingId=" + getServingId() + ", campaignId=" + getCampaignId() + ", servingId=" + getServingId() + ", clickExpirationTime=" + getClickExpirationTime() + ", showVideoButton=" + this.showVideoButton + ", videoUrl=" + this.videoUrl + ", creativeUrl=" + this.creativeUrl + ", videoReward=" + this.videoReward + ", userRatings=" + this.userRatings + ", hidden=" + this.hidden + ", score=" + this.score + ", freqCapProbImp=" + this.freqCapProbImp + ", offerType=" + this.offerType + Constants.RequestParameters.RIGHT_BRACKETS;
        }
    }

    public static class NotificationAssets {
        private static final String KEY_COLOR = "color";
        private static final String KEY_ICON = "icon";
        private static final String KEY_SHORT_TITLE = "shortTitle";
        private static final String KEY_SMALL_ICON = "smallIcon";
        private static final String KEY_SOUND = "sound";
        private static final String KEY_TEXT = "text";
        private static final String KEY_TITLE = "title";
        private final String color;
        private final String icon;
        private final Map<String, String> l10nShortTitles;
        private final Map<String, String> l10nTexts;
        private final Map<String, String> l10nTitles;
        private final String smallIcon;
        private final String sound;

        public NotificationAssets(JSONObject assetsJ) throws JSONException {
            JSONObject l10nTitlesJ = assetsJ.optJSONObject("title");
            this.l10nTitles = Utils.convertToStringMap(l10nTitlesJ);
            JSONObject l10nShortTitlesJ = assetsJ.optJSONObject(KEY_SHORT_TITLE);
            this.l10nShortTitles = Utils.convertToStringMap(l10nShortTitlesJ);
            JSONObject l10nTextsJ = assetsJ.optJSONObject("text");
            this.l10nTexts = Utils.convertToStringMap(l10nTextsJ);
            this.sound = assetsJ.optString(KEY_SOUND, "");
            this.icon = assetsJ.optString(KEY_ICON, "");
            this.smallIcon = assetsJ.optString(KEY_SMALL_ICON, "");
            this.color = assetsJ.optString("color", "");
        }

        public Map<String, String> getL10nTitles() {
            return this.l10nTitles;
        }

        public Map<String, String> getL10nShortTitles() {
            return this.l10nShortTitles;
        }

        public Map<String, String> getL10nTexts() {
            return this.l10nTexts;
        }

        public String getSound() {
            return this.sound;
        }

        public String getIcon() {
            return this.icon;
        }

        public String getSmallIcon() {
            return this.smallIcon;
        }

        public String getColor() {
            return this.color;
        }

        public String toString() {
            return "NotificationAssets [l10nTitles=" + this.l10nTitles + ", l10nShortTitles=" + this.l10nShortTitles + ", l10nTexts=" + this.l10nTexts + ", sound=" + this.sound + ", icon=" + this.icon + ", smallIcon=" + this.smallIcon + ", color=" + this.color + Constants.RequestParameters.RIGHT_BRACKETS;
        }

        public String getLocalizedAsset(Map<String, String> assets) {
            if (assets == null) {
                return "";
            }
            String asset = assets.get(Utils.getLanguageCode());
            if (asset == null) {
                String asset2 = assets.get(Values.LANGUAGE);
                if (asset2 == null) {
                    return "";
                }
                return asset2;
            }
            return asset;
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    public static class AdvertisersQuery {
        private final List<String> advertisers;
        private final List<String> blackList;
        private final List<QueryAdvertiserFields> details;
        private final boolean enabled;
        private final int minSessionLength;
        private final long refreshIntervalSeconds;

        /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
        public static final class QueryAdvertiserFields {
            private static final /* synthetic */ QueryAdvertiserFields[] $VALUES = null;
            public static final QueryAdvertiserFields SESSIONS = null;
            public static final QueryAdvertiserFields STATE = null;

            static {
                com.safedk.android.utils.Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/sdk/publisher/PublisherConfiguration$AdvertisersQuery$QueryAdvertiserFields;-><clinit>()V");
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.bee7", "Lcom/bee7/sdk/publisher/PublisherConfiguration$AdvertisersQuery$QueryAdvertiserFields;-><clinit>()V");
                safedk_PublisherConfiguration$AdvertisersQuery$QueryAdvertiserFields_clinit_7a4b09d22496da2f70f7c8096ad6eae5();
                startTimeStats.stopMeasure("Lcom/bee7/sdk/publisher/PublisherConfiguration$AdvertisersQuery$QueryAdvertiserFields;-><clinit>()V");
            }

            private QueryAdvertiserFields(String str, int i) {
                super(str, i);
            }

            public static QueryAdvertiserFields valueOf(String name) {
                return (QueryAdvertiserFields) Enum.valueOf(QueryAdvertiserFields.class, name);
            }

            public static QueryAdvertiserFields[] values() {
                return (QueryAdvertiserFields[]) $VALUES.clone();
            }

            static void safedk_PublisherConfiguration$AdvertisersQuery$QueryAdvertiserFields_clinit_7a4b09d22496da2f70f7c8096ad6eae5() {
                STATE = new QueryAdvertiserFields("STATE", 0);
                SESSIONS = new QueryAdvertiserFields("SESSIONS", 1);
                $VALUES = new QueryAdvertiserFields[]{STATE, SESSIONS};
            }
        }

        public AdvertisersQuery(JSONObject queryJ) throws JSONException {
            if (queryJ == null) {
                this.enabled = false;
                this.advertisers = null;
                this.details = null;
                this.refreshIntervalSeconds = 0L;
                this.minSessionLength = 0;
                this.blackList = null;
                return;
            }
            this.advertisers = Utils.convertToStrings(queryJ, "advertisers");
            List<String> blackListed = Utils.convertToStrings(queryJ, "blackList");
            if (blackListed == null) {
                blackListed = new ArrayList<>();
                blackListed.add("com.android");
                blackListed.add(GmsIntents.GOOGLE_NOW_PACKAGE_NAME);
                blackListed.add("com.google.android.gms");
            }
            this.refreshIntervalSeconds = queryJ.optLong("refreshIntervalSeconds", 21600L);
            this.blackList = blackListed;
            this.minSessionLength = queryJ.optInt("minSessionLengthSeconds", 15) * 1000;
            List<String> detailsStr = Utils.convertToStrings(queryJ, "details");
            if (detailsStr != null && !detailsStr.isEmpty()) {
                this.details = new ArrayList();
                for (int i = 0; i < detailsStr.size(); i++) {
                    try {
                        this.details.add(QueryAdvertiserFields.valueOf(detailsStr.get(i).toString()));
                    } catch (Exception e) {
                        Logger.debug("PublisherConfiguration", "Failed to parse query field:{0}", detailsStr.get(i).toString());
                    }
                }
                this.enabled = true;
                return;
            }
            this.details = null;
            this.enabled = false;
        }

        public String toString() {
            return "AdvertisersQuery =, enabled=" + this.enabled + ", advertisers=" + this.advertisers + ", details=" + this.details + Constants.RequestParameters.RIGHT_BRACKETS;
        }

        public List<String> getAdvertisers() {
            return this.advertisers;
        }

        public List<QueryAdvertiserFields> getDetails() {
            return this.details;
        }

        public boolean isEnabled() {
            return this.enabled;
        }

        public long getRefreshIntervalSeconds() {
            return this.refreshIntervalSeconds;
        }

        public int getMinSessionLength() {
            return this.minSessionLength;
        }

        public List<String> getBlackList() {
            return this.blackList;
        }
    }

    public static class AppMetricsConfig {
        private static final String KEY_MONITOR_DAY_DELTA = "monitorDaysDelta";
        private static final String KEY_MONITOR_DAY_DELTA_MAX = "monitorDaysDeltaMax";
        private static final String KEY_MONITOR_FREQUENCY = "monitorReportFrequency";
        private static final String KEY_MONITOR_LIMIT = "monitorReportLimit";
        private static final String KEY_MONITOR_LIST = "monitorListUrl";
        private static final String KEY_MONITOR_LIST_MD5 = "monitorListUrlMD5";
        private static final String KEY_MONITOR_LIST_TS = "monitorListUrlTimestamp";
        private static final String KEY_MONITOR_REENGAGE = "reengageEnabled";
        private static final String KEY_MONITOR_REENGAGE_TH = "reengageThresholdDays";
        private static final String KEY_MONITOR_SESSION_MAX = "maxSessionLength";
        private static final String KEY_MONITOR_SESSION_MIN = "minSessionLength";
        private static final String KEY_MONITOR_STATE = "monitorState";
        private long maxSessionLength;
        private long minSessionLength;
        private int monitorDaysDelta;
        private int monitorDaysDeltaMax;
        private String monitorListUrl;
        private String monitorListUrlMD5;
        private long monitorListUrlTimestamp;
        private int monitorReportFrequency;
        private int monitorReportLimit;
        private MonitorState monitorState;
        private boolean reengageEnabled;
        private int reengageThresholdDays;

        /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
        /* JADX INFO: loaded from: classes2.dex */
        public static final class MonitorState {
            private static final /* synthetic */ MonitorState[] $VALUES = null;
            public static final MonitorState CONTEXT_ENABLED = null;
            public static final MonitorState DISABLED = null;
            public static final MonitorState ENABLED = null;

            static {
                com.safedk.android.utils.Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/sdk/publisher/PublisherConfiguration$AppMetricsConfig$MonitorState;-><clinit>()V");
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.bee7", "Lcom/bee7/sdk/publisher/PublisherConfiguration$AppMetricsConfig$MonitorState;-><clinit>()V");
                safedk_PublisherConfiguration$AppMetricsConfig$MonitorState_clinit_d716be01a7a18aa8687e2376a6aeabf7();
                startTimeStats.stopMeasure("Lcom/bee7/sdk/publisher/PublisherConfiguration$AppMetricsConfig$MonitorState;-><clinit>()V");
            }

            private MonitorState(String str, int i) {
                super(str, i);
            }

            public static MonitorState valueOf(String name) {
                return (MonitorState) Enum.valueOf(MonitorState.class, name);
            }

            public static MonitorState[] values() {
                return (MonitorState[]) $VALUES.clone();
            }

            static void safedk_PublisherConfiguration$AppMetricsConfig$MonitorState_clinit_d716be01a7a18aa8687e2376a6aeabf7() {
                DISABLED = new MonitorState("DISABLED", 0);
                ENABLED = new MonitorState("ENABLED", 1);
                CONTEXT_ENABLED = new MonitorState("CONTEXT_ENABLED", 2);
                $VALUES = new MonitorState[]{DISABLED, ENABLED, CONTEXT_ENABLED};
            }
        }

        public AppMetricsConfig(JSONObject configJ) throws JSONException {
            if (configJ == null) {
                this.monitorState = MonitorState.DISABLED;
                this.monitorDaysDelta = 7;
                this.monitorDaysDeltaMax = 14;
                this.monitorReportFrequency = 2;
                this.monitorReportLimit = 40;
                this.maxSessionLength = 20000L;
                this.monitorListUrl = "";
                this.monitorListUrlMD5 = "";
                this.monitorListUrlTimestamp = 1L;
                this.minSessionLength = 0L;
                this.reengageEnabled = false;
                this.reengageThresholdDays = 14;
                return;
            }
            this.monitorState = MonitorState.valueOf(configJ.optString(KEY_MONITOR_STATE, "DISABLED"));
            this.monitorDaysDelta = configJ.optInt(KEY_MONITOR_DAY_DELTA, 7);
            this.monitorDaysDeltaMax = configJ.optInt(KEY_MONITOR_DAY_DELTA_MAX, 14);
            this.monitorReportFrequency = configJ.optInt(KEY_MONITOR_FREQUENCY, 1);
            this.monitorReportLimit = configJ.optInt(KEY_MONITOR_LIMIT, 40);
            this.maxSessionLength = configJ.optLong(KEY_MONITOR_SESSION_MAX, 20000L);
            this.monitorListUrl = configJ.optString(KEY_MONITOR_LIST, "");
            this.monitorListUrlMD5 = configJ.optString(KEY_MONITOR_LIST_MD5, "").toLowerCase();
            this.monitorListUrlTimestamp = configJ.optLong(KEY_MONITOR_LIST_TS, 0L);
            this.minSessionLength = configJ.optLong(KEY_MONITOR_SESSION_MIN, 0L) * 1000;
            this.reengageEnabled = configJ.optBoolean(KEY_MONITOR_REENGAGE, false);
            this.reengageThresholdDays = configJ.optInt(KEY_MONITOR_REENGAGE_TH, 14);
        }

        public MonitorState getMonitorState() {
            return this.monitorState;
        }

        public int getMonitorDaysDelta() {
            return this.monitorDaysDelta;
        }

        public int getMonitorDaysDeltaMax() {
            return this.monitorDaysDeltaMax;
        }

        public int getMonitorReportFrequency() {
            return this.monitorReportFrequency;
        }

        public int getMonitorReportLimit() {
            return this.monitorReportLimit;
        }

        public long getMaxSessionLength() {
            return this.maxSessionLength;
        }

        public String getMonitorListUrl() {
            return this.monitorListUrl;
        }

        public String getMonitorListUrlMD5() {
            return this.monitorListUrlMD5;
        }

        public long getMonitorListUrlTimestamp() {
            return this.monitorListUrlTimestamp;
        }

        public long getMinSessionLength() {
            return this.minSessionLength;
        }

        public boolean isReengageEnabled() {
            return this.reengageEnabled;
        }

        public int getReengageThresholdDays() {
            return this.reengageThresholdDays;
        }

        public String toString() {
            StringBuilder builder = new StringBuilder();
            builder.append("AppMetricsConfig [");
            builder.append("monitorState=" + this.monitorState);
            builder.append("monitorDaysDelta=" + this.monitorDaysDelta);
            builder.append("monitorDaysDeltaMax=" + this.monitorDaysDeltaMax);
            builder.append("monitorReportFrequency=" + this.monitorReportFrequency);
            builder.append("monitorReportLimit=" + this.monitorReportLimit);
            builder.append("maxSessionLength=" + this.maxSessionLength);
            builder.append("monitorListUrl=" + this.monitorListUrl);
            builder.append("monitorListUrlMD5=" + this.monitorListUrlMD5);
            builder.append("monitorListUrlTimestamp=" + this.monitorListUrlTimestamp);
            builder.append("minSessionLength=" + this.minSessionLength);
            builder.append("reengageEnabled=" + this.reengageEnabled);
            builder.append("reengageThresholdDays=" + this.reengageThresholdDays);
            builder.append(Constants.RequestParameters.RIGHT_BRACKETS);
            return builder.toString();
        }
    }

    /* JADX INFO: loaded from: classes.dex */
    public static class BannerNotificationConfig implements NonObfuscatable {
        private static final String KEY_BANNERS_PER_SESSION = "bannersPerSession";
        private static final String KEY_DISPLAY_TIME = "displayTimeSecs";
        private static final String KEY_DISPLAY_TIME_MULTIPLE = "displayTimeSecsMultiple";
        private static final String KEY_ENABLED = "enabled";
        private static final String KEY_GW_SESSION_TIMEOUT = "gwSessionReminderTimeoutSecs";
        private static final String KEY_NOTIFICATION_REAPEAT_INTERVAL = "notificationRepeatIntervalSecs";
        private static final String KEY_NOTIFICATION_SHOW_AGAIN = "notificationShowAgain";
        private static final String KEY_SESSION_REMINDER_COUNT = "gwSessionReminderCount";
        private static final String KEY_SESSION_REMINDER_FIRST_COUNT = "gwSessionReminderCountFirst";
        private static final String KEY_SESSION_TIMEOUT = "sessionTimeoutSecs";

        @Deprecated
        private final int bannersPerSession;
        private final long displayTime;
        private final long displayTimeSecsMultiple;
        private final boolean enabled;
        private final long gwSessionReminderCount;
        private final long gwSessionReminderCountFirst;
        private final long gwSessionTimeout;
        private final long notificationRepeatInterval;
        private final boolean notificationShowAgain;
        private final long sessionTimeout;

        public BannerNotificationConfig(JSONObject assetsJ) throws JSONException {
            this.enabled = assetsJ.optBoolean("enabled", false);
            this.displayTime = assetsJ.optLong(KEY_DISPLAY_TIME, 8L) * 1000;
            this.gwSessionTimeout = assetsJ.optLong(KEY_GW_SESSION_TIMEOUT, 259200L) * 1000;
            this.bannersPerSession = assetsJ.optInt(KEY_BANNERS_PER_SESSION, 1);
            this.notificationRepeatInterval = assetsJ.optLong(KEY_NOTIFICATION_REAPEAT_INTERVAL, 86400L) * 1000;
            this.sessionTimeout = assetsJ.optLong(KEY_SESSION_TIMEOUT, 30L) * 1000;
            this.gwSessionReminderCount = assetsJ.optLong(KEY_SESSION_REMINDER_COUNT, 5L);
            this.gwSessionReminderCountFirst = assetsJ.optLong(KEY_SESSION_REMINDER_FIRST_COUNT, 2L);
            this.displayTimeSecsMultiple = assetsJ.optLong(KEY_DISPLAY_TIME_MULTIPLE, 3L) * 1000;
            this.notificationShowAgain = assetsJ.optBoolean(KEY_NOTIFICATION_SHOW_AGAIN, true);
        }

        public boolean isEnabled() {
            return this.enabled;
        }

        public long getDisplayTime() {
            return this.displayTime;
        }

        public long getGwSessionTimeout() {
            return this.gwSessionTimeout;
        }

        @Deprecated
        public int getBannersPerSession() {
            return this.bannersPerSession;
        }

        public long getNotificationRepeatInterval() {
            return this.notificationRepeatInterval;
        }

        public long getSessionTimeout() {
            return this.sessionTimeout;
        }

        public long getDisplayTimeSecsMultiple() {
            return this.displayTimeSecsMultiple;
        }

        public long getGwSessionReminderCount() {
            return this.gwSessionReminderCount;
        }

        public long getGwSessionReminderCountFirst() {
            return this.gwSessionReminderCountFirst;
        }

        public boolean getNotificationShowAgain() {
            return this.notificationShowAgain;
        }

        public String toString() {
            return "BannerNotification [enabled=" + this.enabled + ", displayTime=" + this.displayTime + ", gwSessionTimeout=" + this.gwSessionTimeout + ", bannersPerSession=" + this.bannersPerSession + ", notificationRepeatInterval=" + this.notificationRepeatInterval + ", sessionTimeout=" + this.sessionTimeout + ", gwSessionReminderCount=" + this.gwSessionReminderCount + ", gwSessionReminderCountFirst=" + this.gwSessionReminderCountFirst + ", displayTimeSecsMultiple=" + this.displayTimeSecsMultiple + ", notificationShowAgain=" + this.notificationShowAgain + Constants.RequestParameters.RIGHT_BRACKETS;
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    public static class VideoAdUnitConfig {
        private static final String KEY_CLOSE_BTN_SECS = "closeBtnSecs";
        private static final String KEY_CLOSE_BUTTON_AFTER_SECS = "closeButtonAfterSecs";
        private static final String KEY_CLOSE_BUTTON_AFTER_SECS_FACTOR = "closeButtonAfterSecsFactor";
        private static final String KEY_DOWNLOAD_BUTTON_VALUES = "downloadButtonUiParameters";
        private static final String KEY_DOWN_BTN_SECS = "downloadBtnSecs";
        private static final String KEY_MUTE_ON = "muteOn";
        private static final String KEY_OFFERS_TYPE = "offersType";
        private static final String KEY_OFFER_CAP = "offerDailyCap";
        private static final String KEY_RATINGS_MIN = "showRatingsMinValue";
        private static final String KEY_TOTAL_CAP = "totalDailyCap";
        private int closeBtnSecs;
        private int closeButtonAfterSecs;
        private float closeButtonAfterSecsFactor;
        private int downloadBtnSecs;
        private DownloadButtonUiParameters downloadButtonUiParameters;
        private boolean muteOn;
        private int offerDailyCap;
        private OffersType offersType;
        private double ratingsMin;
        private int totalDailyCap;

        /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
        /* JADX INFO: loaded from: classes3.dex */
        public static final class OffersType {
            private static final /* synthetic */ OffersType[] $VALUES = null;
            public static final OffersType GW_ALL = null;
            public static final OffersType GW_REGULAR = null;
            public static final OffersType OWN = null;

            static {
                com.safedk.android.utils.Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/sdk/publisher/PublisherConfiguration$VideoAdUnitConfig$OffersType;-><clinit>()V");
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.bee7", "Lcom/bee7/sdk/publisher/PublisherConfiguration$VideoAdUnitConfig$OffersType;-><clinit>()V");
                safedk_PublisherConfiguration$VideoAdUnitConfig$OffersType_clinit_e831591dba633003caa970faf93c4ab1();
                startTimeStats.stopMeasure("Lcom/bee7/sdk/publisher/PublisherConfiguration$VideoAdUnitConfig$OffersType;-><clinit>()V");
            }

            private OffersType(String str, int i) {
                super(str, i);
            }

            public static OffersType valueOf(String name) {
                return (OffersType) Enum.valueOf(OffersType.class, name);
            }

            public static OffersType[] values() {
                return (OffersType[]) $VALUES.clone();
            }

            static void safedk_PublisherConfiguration$VideoAdUnitConfig$OffersType_clinit_e831591dba633003caa970faf93c4ab1() {
                OWN = new OffersType("OWN", 0);
                GW_REGULAR = new OffersType("GW_REGULAR", 1);
                GW_ALL = new OffersType("GW_ALL", 2);
                $VALUES = new OffersType[]{OWN, GW_REGULAR, GW_ALL};
            }
        }

        public class DownloadButtonUiParameters {
            private static final String KEY_CORNER_RADIUS = "cornerRadius";
            private static final String KEY_END_COLOR = "endColor";
            private static final String KEY_OVERLAY_COLOR = "overlayColor";
            private static final String KEY_START_COLOR = "startColor";
            private static final String KEY_STROKE_COLOR = "strokeColor";
            private static final String KEY_STROKE_WIDTH = "strokeWidth";
            float cornerRadius;
            int endColor;
            int overlayColor;
            int startColor;
            int strokeColor;
            float strokeWidth;

            public DownloadButtonUiParameters(JSONObject configJ) {
                if (configJ == null) {
                    this.cornerRadius = 12.5f;
                    this.startColor = Color.parseColor("#6cc422");
                    this.endColor = Color.parseColor("#448618");
                    this.strokeWidth = 1.3f;
                    this.strokeColor = Color.parseColor("#90e514");
                    this.overlayColor = Color.parseColor("#ffffff");
                    return;
                }
                this.cornerRadius = (float) configJ.optDouble(KEY_CORNER_RADIUS, 12.5d);
                this.startColor = Color.parseColor(configJ.optString(KEY_START_COLOR, "#6cc422"));
                this.endColor = Color.parseColor(configJ.optString(KEY_END_COLOR, "#448618"));
                this.strokeWidth = (float) configJ.optDouble(KEY_STROKE_WIDTH, 1.2999999523162842d);
                this.strokeColor = Color.parseColor(configJ.optString(KEY_STROKE_COLOR, "#90e514"));
                this.overlayColor = Color.parseColor(configJ.optString(KEY_OVERLAY_COLOR, "#90e514"));
            }

            public float getCornerRadius() {
                return this.cornerRadius;
            }

            public int getStartColor() {
                return this.startColor;
            }

            public int getEndColor() {
                return this.endColor;
            }

            public float getStrokeWidth() {
                return this.strokeWidth;
            }

            public int getStrokeColor() {
                return this.strokeColor;
            }

            public int getOverlayColor() {
                return this.overlayColor;
            }
        }

        public VideoAdUnitConfig(JSONObject configJ) {
            if (configJ == null) {
                this.offersType = OffersType.GW_ALL;
                this.closeBtnSecs = 0;
                this.downloadBtnSecs = 3;
                this.muteOn = false;
                this.ratingsMin = 3.5d;
                this.totalDailyCap = 2;
                this.offerDailyCap = 1;
                this.closeButtonAfterSecs = 8;
                this.closeButtonAfterSecsFactor = 2.0f;
                this.downloadButtonUiParameters = new DownloadButtonUiParameters(null);
                return;
            }
            this.offersType = OffersType.valueOf(configJ.optString(KEY_OFFERS_TYPE, "GW_REGULAR"));
            this.closeBtnSecs = configJ.optInt(KEY_CLOSE_BTN_SECS, 0);
            this.downloadBtnSecs = configJ.optInt(KEY_DOWN_BTN_SECS, 3);
            this.muteOn = configJ.optBoolean(KEY_MUTE_ON, false);
            this.ratingsMin = configJ.optDouble(KEY_RATINGS_MIN, 3.5d);
            this.totalDailyCap = configJ.optInt(KEY_TOTAL_CAP, 2);
            this.offerDailyCap = configJ.optInt(KEY_OFFER_CAP, 1);
            this.closeButtonAfterSecs = configJ.optInt(KEY_CLOSE_BUTTON_AFTER_SECS, 8);
            this.closeButtonAfterSecsFactor = (float) configJ.optDouble(KEY_CLOSE_BUTTON_AFTER_SECS_FACTOR, 2.0d);
            this.downloadButtonUiParameters = new DownloadButtonUiParameters(configJ.optJSONObject(KEY_DOWNLOAD_BUTTON_VALUES));
        }

        public OffersType getOffersType() {
            return this.offersType;
        }

        public int getCloseBtnSecs() {
            return this.closeBtnSecs;
        }

        public int getDownloadBtnSecs() {
            return this.downloadBtnSecs;
        }

        public boolean isMuteOn() {
            return this.muteOn;
        }

        public double getRatingsMin() {
            return this.ratingsMin;
        }

        public int getTotalDailyCap() {
            return this.totalDailyCap;
        }

        public int getOfferDailyCap() {
            return this.offerDailyCap;
        }

        public int getCloseButtonAfterSecs() {
            return this.closeButtonAfterSecs;
        }

        public float getCloseButtonAfterSecsFactor() {
            return this.closeButtonAfterSecsFactor;
        }

        public DownloadButtonUiParameters getDownloadButtonUiParameters() {
            return this.downloadButtonUiParameters;
        }

        public String toString() {
            return "VideoAdUnitConfig [" + KEY_OFFERS_TYPE + this.offersType + ", closeBtnSecs" + this.closeBtnSecs + ", downloadBtnSecs" + this.downloadBtnSecs + ", muteOn" + this.muteOn + ", ratingsMin" + this.ratingsMin + ", totalDailyCap" + this.totalDailyCap + ", offerDailyCap" + this.offerDailyCap + Constants.RequestParameters.RIGHT_BRACKETS;
        }
    }

    /* JADX INFO: loaded from: classes5.dex */
    public static class AdUnitConfig {
        private static final String KEY_CONFIG = "config";
        private static final String KEY_OFFERS = "offerings";
        private static final String KEY_TYPE = "type";
        private Object config;
        private List<Advertiser> offers;
        private AdUnit.AdUnitType type;

        public AdUnitConfig(JSONObject configJ, boolean isHttpFallbackUrlEnabled, JSONObject videoConfigJ) {
            try {
                this.type = AdUnit.AdUnitType.valueOf(configJ.getString("type"));
                this.offers = new ArrayList(15);
                JSONArray offersJ = configJ.optJSONArray(KEY_OFFERS);
                if (offersJ != null) {
                    for (int i = 0; i < offersJ.length(); i++) {
                        JSONObject advertiserJ = (JSONObject) offersJ.get(i);
                        try {
                            Advertiser advertiser = new Advertiser(advertiserJ, isHttpFallbackUrlEnabled);
                            this.offers.add(advertiser);
                        } catch (MalformedURLException ex) {
                            Logger.debug("AdUnitConfig", ex, "Offer parse fail", new Object[0]);
                        }
                    }
                }
                switch (AnonymousClass1.$SwitchMap$com$bee7$sdk$publisher$AdUnit$AdUnitType[this.type.ordinal()]) {
                    case 1:
                        this.config = new GameWallConfiguration(configJ.optJSONObject(KEY_CONFIG));
                        ((GameWallConfiguration) this.config).setVideoPrequalConfig(videoConfigJ);
                        break;
                    case 2:
                        this.config = new VideoAdUnitConfig(configJ.optJSONObject(KEY_CONFIG));
                        break;
                    default:
                        break;
                }
            } catch (JSONException ex2) {
                Logger.debug("AdUnitConfig", ex2, "Failed parse", new Object[0]);
            }
        }

        public AdUnitConfig(AdUnit.AdUnitType type) {
            this.type = type;
            switch (AnonymousClass1.$SwitchMap$com$bee7$sdk$publisher$AdUnit$AdUnitType[type.ordinal()]) {
                case 1:
                    this.config = new GameWallConfiguration(null);
                    break;
                case 2:
                    this.config = new VideoAdUnitConfig(null);
                    break;
            }
            this.offers = new ArrayList();
        }

        public AdUnit.AdUnitType getType() {
            return this.type;
        }

        public List<Advertiser> getOffers() {
            return this.offers;
        }

        public Object getConfig() {
            return this.config;
        }

        public String toString() {
            return "AdUnitConfig [type" + this.type + ", offers" + this.offers + ", config" + this.config + Constants.RequestParameters.RIGHT_BRACKETS;
        }
    }

    /* JADX INFO: renamed from: com.bee7.sdk.publisher.PublisherConfiguration$1, reason: invalid class name */
    /* JADX INFO: loaded from: classes3.dex */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$bee7$sdk$publisher$AdUnit$AdUnitType = null;

        static {
            com.safedk.android.utils.Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/sdk/publisher/PublisherConfiguration$1;-><clinit>()V");
            if (DexBridge.isSDKEnabled("com.bee7")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.bee7", "Lcom/bee7/sdk/publisher/PublisherConfiguration$1;-><clinit>()V");
                safedk_PublisherConfiguration$1_clinit_296a93962dd2508032218604e256e358();
                startTimeStats.stopMeasure("Lcom/bee7/sdk/publisher/PublisherConfiguration$1;-><clinit>()V");
            }
        }

        static void safedk_PublisherConfiguration$1_clinit_296a93962dd2508032218604e256e358() {
            $SwitchMap$com$bee7$sdk$publisher$AdUnit$AdUnitType = new int[AdUnit.AdUnitType.values().length];
            try {
                $SwitchMap$com$bee7$sdk$publisher$AdUnit$AdUnitType[AdUnit.AdUnitType.GW.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                $SwitchMap$com$bee7$sdk$publisher$AdUnit$AdUnitType[AdUnit.AdUnitType.VIDEO.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    public static class ReengageConfig {
        private static final String KEY_REENGAGE_NOTIFICATION_ASSETS = "reengageNotificationAssets";
        private static final String KEY_RE_ADJ = "adjustmentFactor";
        private static final String KEY_RE_BASE = "baseAmount";
        private static final String KEY_RE_ENABLED = "randomNotificationsEnabled";
        private static final String KEY_RE_FIRST = "firstNotificationIntervalHours";
        private static final String KEY_RE_LIMIT = "notificationsLimitDays";
        private static final String KEY_RE_NIGHT_END = "nightEndHour";
        private static final String KEY_RE_NIGHT_START = "nightStartHour";
        private static final String KEY_RE_PEEK_HOUR = "peekHour";
        private static final String KEY_RE_PEEK_INTERVAL = "peekHourInterval";
        private double adjustmentFactor;
        private double baseAmount;
        private boolean enabled;
        private int firstNotificationIntervalHours;
        private Map<String, Map<String, String>> l10Messages;
        private int nightEndHour;
        private int nightStartHour;
        private int notificationsLimitDays;
        private int peekHour;
        private int peekHourInterval;

        public ReengageConfig(JSONObject configJ) {
            if (configJ == null) {
                this.enabled = false;
                this.firstNotificationIntervalHours = 24;
                this.notificationsLimitDays = 30;
                this.nightStartHour = 23;
                this.nightEndHour = 9;
                this.peekHour = 19;
                this.peekHourInterval = 18;
                this.adjustmentFactor = 0.5d;
                this.baseAmount = 33.34d;
                this.l10Messages = new HashMap();
                return;
            }
            this.enabled = configJ.optBoolean(KEY_RE_ENABLED, false);
            this.firstNotificationIntervalHours = configJ.optInt(KEY_RE_FIRST, 24);
            this.notificationsLimitDays = configJ.optInt(KEY_RE_LIMIT, 30);
            this.nightStartHour = configJ.optInt(KEY_RE_NIGHT_START, 23);
            this.nightEndHour = configJ.optInt(KEY_RE_NIGHT_END, 9);
            this.peekHour = configJ.optInt(KEY_RE_PEEK_HOUR, 19);
            this.peekHourInterval = configJ.optInt(KEY_RE_PEEK_INTERVAL, 18);
            this.adjustmentFactor = configJ.optDouble(KEY_RE_ADJ, 0.5d);
            this.baseAmount = configJ.optDouble(KEY_RE_BASE, 33.34d);
            try {
                this.l10Messages = new HashMap();
                if (configJ.has(KEY_REENGAGE_NOTIFICATION_ASSETS)) {
                    JSONObject assetsJ = configJ.getJSONObject(KEY_REENGAGE_NOTIFICATION_ASSETS);
                    if (assetsJ.has("rewardTextsWithAmount")) {
                        JSONObject textsJ = assetsJ.getJSONObject("rewardTextsWithAmount");
                        Iterator<String> i = textsJ.keys();
                        while (i.hasNext()) {
                            String key = i.next();
                            JSONObject notificationJ = textsJ.getJSONObject(key);
                            this.l10Messages.put(key, Utils.convertToStringMap(notificationJ));
                        }
                    }
                }
            } catch (JSONException e) {
            }
        }

        public boolean isEnabled() {
            return this.enabled;
        }

        public int getFirstNotificationIntervalHours() {
            return this.firstNotificationIntervalHours;
        }

        public int getNotificationsLimitDays() {
            return this.notificationsLimitDays;
        }

        public int getNightStartHour() {
            return this.nightStartHour;
        }

        public int getNightEndHour() {
            return this.nightEndHour;
        }

        public int getPeekHour() {
            return this.peekHour;
        }

        public int getPeekHourInterval() {
            return this.peekHourInterval;
        }

        public double getAdjustmentFactor() {
            return this.adjustmentFactor;
        }

        public double getBaseAmount() {
            return this.baseAmount;
        }

        public Map<String, Map<String, String>> getL10Messages() {
            return this.l10Messages;
        }

        public String toString() {
            return "ReengageConfig [enabled" + this.enabled + ", firstNotificationIntervalHours" + this.firstNotificationIntervalHours + ", notificationsLimitDays" + this.notificationsLimitDays + ", nightStartHour" + this.nightStartHour + ", nightEndHour" + this.nightEndHour + ", peekHour" + this.peekHour + ", peekHourInterval" + this.peekHourInterval + ", adjustmentFactor" + this.adjustmentFactor + ", baseAmount" + this.baseAmount + Constants.RequestParameters.RIGHT_BRACKETS;
        }
    }

    public PublisherConfiguration(Context context, JSONObject configJ, long fetchTimestamp) throws JSONException, MalformedURLException {
        AppMetricsConfig appMetricsConfig;
        FrequencyCappingConfiguration frequencyCappingConfiguration;
        ReengageConfig reengageConfig;
        super(configJ, fetchTimestamp);
        this.configJOr = configJ;
        Set<String> disabledAdvertisers = new HashSet<>();
        List<Advertiser> expiredAdvertisers = new ArrayList<>();
        List<Advertiser> installedAdvertisers = new ArrayList<>();
        int maxPointsPerReward = 0;
        float exchangeRate = 1.0f;
        boolean serverRewardsEnabled = false;
        boolean localAsyncRewardsEnabled = false;
        Uri startUri = null;
        int rewardingSvcTimeout = 0;
        boolean rewardingSvcNotificationsEnabled = false;
        NotificationAssets notificationAssets = null;
        int notificationTimeout = 0;
        AdvertisersQuery advertisersQuery = null;
        boolean conversionTracking = false;
        boolean rewardingSvcTasksEnabled = true;
        long tsOffset = 0;
        boolean disableGW = false;
        boolean allowApkMarketUri = false;
        boolean sessionTracking = false;
        boolean showUserRatings = false;
        String reportingId = "";
        long reportingIdTs = 0;
        boolean reportingIdChanged = false;
        long rewardingFailedEventRetryInterval = 0;
        boolean clickResolveEnabled = true;
        BannerNotificationConfig bannerNotificationConfig = null;
        boolean pendingNBR = true;
        Map<String, AdUnitConfig> adUnitsConfig = new HashMap<>(2);
        int sessionMinTimeoutSeconds = 30;
        int customNotificationsMargin = 10;
        boolean extCrossPromoEnabled = false;
        List<AbstractConfiguration.RewardStrategy> rewardStrategies = new ArrayList<>(3);
        if (isEnabled()) {
            exchangeRate = (float) configJ.optDouble(KEY_EXCHANGE_RATE, 1.0d);
            List<String> disabledAdvIds = Utils.convertToStrings(configJ, KEY_DISABLED_ADVERTISERS);
            disabledAdvertisers = disabledAdvIds != null ? new HashSet<>(disabledAdvIds) : disabledAdvertisers;
            boolean isHttpFallbackUrlEnabled = SharedPreferencesHelper.isHttpFallbackUrlEnabled(context);
            JSONArray expiredAdvertisersJ = configJ.optJSONArray(KEY_CLICKED_ADVERTISERS);
            if (expiredAdvertisersJ != null) {
                expiredAdvertisers = new ArrayList<>(expiredAdvertisersJ.length());
                for (int i = 0; i < expiredAdvertisersJ.length(); i++) {
                    JSONObject expiredAdvertiserJ = (JSONObject) expiredAdvertisersJ.get(i);
                    Advertiser advertiser = new Advertiser(expiredAdvertiserJ, isHttpFallbackUrlEnabled);
                    expiredAdvertisers.add(advertiser);
                }
            }
            JSONArray installedAdvertisersJ = configJ.optJSONArray(KEY_INSTALLED_ADVERTISERS);
            if (installedAdvertisersJ != null) {
                installedAdvertisers = new ArrayList<>(installedAdvertisersJ.length());
                for (int i2 = 0; i2 < installedAdvertisersJ.length(); i2++) {
                    JSONObject advertiserJ = (JSONObject) installedAdvertisersJ.get(i2);
                    Advertiser advertiser2 = new Advertiser(advertiserJ, isHttpFallbackUrlEnabled);
                    installedAdvertisers.add(advertiser2);
                }
            }
            maxPointsPerReward = configJ.getInt(KEY_MAX_POINTS_PER_REWARD);
            serverRewardsEnabled = configJ.getBoolean(KEY_SERVER_REWARDS_ENABLED);
            localAsyncRewardsEnabled = configJ.getBoolean(KEY_LOC_ASYNC_REWARDS_ENABLED);
            JSONArray strategiesJ = null;
            try {
                strategiesJ = configJ.getJSONArray(KEY_REWARD_STRATEGIES);
            } catch (Exception e) {
                Logger.debug("PublisherConfiguration", "Failed to parse reward strategies", new Object[0]);
            }
            if (strategiesJ != null) {
                for (int i3 = 0; i3 < strategiesJ.length(); i3++) {
                    try {
                        rewardStrategies.add(AbstractConfiguration.RewardStrategy.valueOf(strategiesJ.get(i3).toString()));
                    } catch (Exception e2) {
                        Logger.debug("PublisherConfiguration", "Failed to parse reward strategy:{0}", strategiesJ.get(i3).toString());
                    }
                }
            } else {
                rewardStrategies = new ArrayList<>(0);
            }
            String startUriStr = configJ.optString(KEY_START_URI);
            if (startUriStr == null || startUriStr.isEmpty()) {
                startUri = null;
            } else {
                startUri = Uri.parse(configJ.getString(KEY_START_URI));
            }
            try {
                rewardingSvcTimeout = configJ.optInt(KEY_REWARDING_SVC_TIMEOUT);
                rewardingSvcNotificationsEnabled = configJ.optBoolean(KEY_REWARDING_SVC_NOTIFICATIONS);
            } catch (Exception e3) {
                Logger.debug("Publisher configuration", "Failed to parse service parameters", new Object[0]);
            }
            try {
                notificationAssets = new NotificationAssets(configJ.optJSONObject(KEY_REWARD_NOTIFICATION_ASSETS));
            } catch (Exception e4) {
                Logger.debug("Publisher configuration", "Failed to parse notification assets", new Object[0]);
            }
            try {
                bannerNotificationConfig = new BannerNotificationConfig(configJ.optJSONObject(KEY_BANNER_NOTIFICATION));
            } catch (Exception e5) {
                Logger.debug("Banner notif. config.", "Failed to parse banner notification config", new Object[0]);
                bannerNotificationConfig = new BannerNotificationConfig(new JSONObject());
            }
            notificationTimeout = configJ.optInt(KEY_REWARD_NOTIFICATION_TIMEOUT, 30);
            advertisersQuery = new AdvertisersQuery(configJ.optJSONObject(KEY_QUERY_ADVERTISERS));
            conversionTracking = configJ.optBoolean(KEY_CONVERSION_TRACKING, false);
            rewardingSvcTasksEnabled = configJ.optBoolean(KEY_REWARDING_SVC_TASKS_ENABLED, false);
            tsOffset = getConfigurationTimestamp() - fetchTimestamp;
            disableGW = configJ.optBoolean(KEY_DISABLE_GAME_WALL, false);
            allowApkMarketUri = configJ.optBoolean(KEY_ALLOW_APK_MARKET_URI, false);
            if (advertisersQuery.isEnabled() && advertisersQuery.getDetails().contains(AdvertisersQuery.QueryAdvertiserFields.SESSIONS)) {
                sessionTracking = true;
            }
            showUserRatings = configJ.optBoolean(KEY_SHOW_USER_RATINGS, false);
            reportingId = configJ.optString("reportingId", "");
            reportingIdTs = configJ.optLong(KEY_REPORTING_ID_TS, 0L);
            reportingIdChanged = configJ.optBoolean(KEY_REPORTING_ID_CHANGED, false);
            rewardingFailedEventRetryInterval = configJ.optLong(KEY_REWARDING_FAILED_EVENT_RETRY_INTERVAL, 86400L) * 1000;
            clickResolveEnabled = configJ.optBoolean(KEY_CLICK_RESOLVE_ENABLED, true);
            appMetricsConfig = new AppMetricsConfig(configJ.optJSONObject(KEY_APP_METRICS_CONFIG));
            frequencyCappingConfiguration = new FrequencyCappingConfiguration(configJ.optJSONObject(KEY_FREQUENCY_CAP_CONFIG));
            pendingNBR = configJ.optBoolean(KEY_PENDING_NBR_ENABLED, bannerNotificationConfig.isEnabled());
            JSONObject adUnitsJ = configJ.optJSONObject(KEY_ADUNITS_CONFIG);
            if (adUnitsJ != null && adUnitsJ.length() > 0) {
                Iterator<String> keys = adUnitsJ.keys();
                while (keys.hasNext()) {
                    String key = keys.next();
                    JSONObject val = adUnitsJ.optJSONObject(key);
                    if (val != null) {
                        adUnitsConfig.put(key, new AdUnitConfig(val, isHttpFallbackUrlEnabled, configJ.optJSONObject(KEY_VIDEO_PREQUAL_GLOBAL_CONFIG)));
                    }
                }
            }
            if (!adUnitsConfig.containsKey(VideoAdUnit.TEST_VIDEO_AD_ID)) {
                adUnitsConfig.put(VideoAdUnit.TEST_VIDEO_AD_ID, new AdUnitConfig(AdUnit.AdUnitType.VIDEO));
            }
            sessionMinTimeoutSeconds = configJ.optInt(KEY_SESSION_MIN_TIMEOUT_SECONDS, 30);
            reengageConfig = new ReengageConfig(configJ.optJSONObject(KEY_REENGAGE_CONFIG));
            customNotificationsMargin = configJ.optInt(KEY_CUSTOM_NOTIFICATIONS_OFFSET, 10);
            extCrossPromoEnabled = configJ.optBoolean(KEY_EXT_PROMO_ENABLED, false);
        } else {
            Logger.debug("PublisherConfiguration", "Publisher is disabled: {0}", getDisabledReason());
            appMetricsConfig = new AppMetricsConfig(null);
            frequencyCappingConfiguration = new FrequencyCappingConfiguration(null);
            reengageConfig = new ReengageConfig(null);
        }
        this.disabledAdvertisers = disabledAdvertisers;
        this.expiredAdvertisers = expiredAdvertisers;
        this.installedAdvertisers = installedAdvertisers;
        this.maxPointsPerReward = maxPointsPerReward;
        this.exchangeRate = exchangeRate;
        this.serverRewardsEnabled = serverRewardsEnabled;
        this.localAsyncRewardsEnabled = localAsyncRewardsEnabled;
        this.rewardStrategies = rewardStrategies;
        this.startUri = startUri;
        this.rewardingSvcTimeout = rewardingSvcTimeout;
        this.rewardingSvcNotificationsEnabled = rewardingSvcNotificationsEnabled;
        this.notificationAssets = notificationAssets;
        this.notificationTimeout = notificationTimeout;
        this.advertisersQuery = advertisersQuery;
        this.conversionTrackingEnabled = conversionTracking;
        this.rewardingSvcTasksEnabled = rewardingSvcTasksEnabled;
        this.tsOffset = tsOffset;
        this.disableGameWall = disableGW;
        this.allowApkMarketUri = allowApkMarketUri;
        this.sessionTrackingEnabled = sessionTracking;
        this.showUserRatings = showUserRatings;
        this.reportingId = reportingId;
        this.reportingIdTs = reportingIdTs;
        this.reportingIdChanged = reportingIdChanged;
        this.rewardingFailedEventRetryInterval = rewardingFailedEventRetryInterval;
        this.clickResolveEnabled = clickResolveEnabled;
        this.bannerNotificationConfig = bannerNotificationConfig;
        this.appMetricsConfig = appMetricsConfig;
        this.frequencyCappingConfiguration = frequencyCappingConfiguration;
        this.pendingNBREnabled = pendingNBR;
        this.adUnitsConfig = adUnitsConfig;
        this.sessionMinTimeoutSeconds = sessionMinTimeoutSeconds;
        this.reengageConfig = reengageConfig;
        this.customNotificationsMargin = customNotificationsMargin;
        this.extCrossPromoEnabled = extCrossPromoEnabled;
    }

    public boolean isAllowApkMarketUri() {
        return this.allowApkMarketUri;
    }

    public boolean isDisableGameWall() {
        return this.disableGameWall;
    }

    public JSONObject getConfigJOr() {
        return this.configJOr;
    }

    public Set<String> getDisabledAdvertisers() {
        return this.disabledAdvertisers;
    }

    public List<Advertiser> getExpiredAdvertisers() {
        return this.expiredAdvertisers;
    }

    public List<Advertiser> getInstalledAdvertisers() {
        return this.installedAdvertisers;
    }

    public int getMaxPointsPerReward() {
        return this.maxPointsPerReward;
    }

    public float getExchangeRate() {
        return this.exchangeRate;
    }

    public boolean isServerRewardsEnabled() {
        return this.serverRewardsEnabled;
    }

    public boolean isLocalAsyncRewardsEnabled() {
        return this.localAsyncRewardsEnabled;
    }

    public boolean isRewardStrategySupported(AbstractConfiguration.RewardStrategy strategy) {
        return this.rewardStrategies.contains(strategy);
    }

    public Uri getStartUri() {
        return this.startUri;
    }

    public int getRewardingSvcTimeout() {
        return this.rewardingSvcTimeout;
    }

    public boolean isRewardingSvcNotificationsEnabled() {
        return this.rewardingSvcNotificationsEnabled;
    }

    public NotificationAssets getNotificationAssets() {
        return this.notificationAssets;
    }

    public int getNotificationTimeout() {
        return this.notificationTimeout;
    }

    public AdvertisersQuery getAdvertisersQuery() {
        return this.advertisersQuery;
    }

    public boolean isConversionTrackingEnabled() {
        return this.conversionTrackingEnabled;
    }

    public boolean isRewardingSvcTasksEnabled() {
        return this.rewardingSvcTasksEnabled;
    }

    public long getTsOffset() {
        return this.tsOffset;
    }

    public boolean isSessionTrackingEnabled() {
        return this.sessionTrackingEnabled;
    }

    public boolean isShowUserRatings() {
        return this.showUserRatings;
    }

    @Override // com.bee7.sdk.common.AbstractConfiguration
    public String getReportingId() {
        return this.reportingId;
    }

    public long getReportingIdTs() {
        return this.reportingIdTs;
    }

    public boolean isReportingIdChanged() {
        return this.reportingIdChanged;
    }

    public long getRewardingFailedEventRetryInterval() {
        return this.rewardingFailedEventRetryInterval;
    }

    public boolean isClickResolveEnabled() {
        return this.clickResolveEnabled;
    }

    public BannerNotificationConfig getBannerNotificationConfig() {
        return this.bannerNotificationConfig;
    }

    public AppMetricsConfig getAppMetricsConfig() {
        return this.appMetricsConfig;
    }

    public FrequencyCappingConfiguration getFrequencyCappingConfiguration() {
        return this.frequencyCappingConfiguration;
    }

    public void addInstalledAdvertiserConfiguration(Advertiser advertiser, JSONObject advConfigJ) {
        this.installedAdvertisers.add(advertiser);
        JSONArray advertisersJ = this.configJOr.optJSONArray(KEY_INSTALLED_ADVERTISERS);
        if (advertisersJ == null) {
            advertisersJ = new JSONArray();
            try {
                this.configJOr.put(KEY_INSTALLED_ADVERTISERS, advertisersJ);
            } catch (Exception e) {
                Logger.debug("PublisherConfiguration", e, "Failed to add advertiser configuration", new Object[0]);
            }
        }
        advertisersJ.put(advConfigJ);
    }

    public boolean isPendingNBREnabled() {
        return this.pendingNBREnabled;
    }

    public Map<String, AdUnitConfig> getAdUnitsConfig() {
        return this.adUnitsConfig;
    }

    public int getSessionMinTimeoutSeconds() {
        return this.sessionMinTimeoutSeconds;
    }

    public ReengageConfig getReengageConfig() {
        return this.reengageConfig;
    }

    public int getCustomNotificationsMargin() {
        return this.customNotificationsMargin;
    }

    public boolean isExtCrossPromoEnabled() {
        return this.extCrossPromoEnabled;
    }

    public String toString() {
        return "PublisherConfiguration [disabledAdvertisers=" + this.disabledAdvertisers + ", expiredAdvertisers=" + this.expiredAdvertisers + ", installedAdvertisers=" + this.installedAdvertisers + ", maxPointsPerReward=" + this.maxPointsPerReward + ", exchangeRate=" + this.exchangeRate + ", getFetchTimestamp()=" + getFetchTimestamp() + ", isEnabled()=" + isEnabled() + ", getConfigurationTimestamp()=" + getConfigurationTimestamp() + ", getRefreshIntervalSeconds()=" + getRefreshIntervalSeconds() + ", getActiveEventGroups()=" + getActiveEventGroups() + ", isServerRewardsEnabled()=" + isServerRewardsEnabled() + ", isLocalAsyncRewardsEnabled()=" + isLocalAsyncRewardsEnabled() + ", rewardStrategies=" + this.rewardStrategies + ", startUri=" + this.startUri + ", rewardingSvcTimeout=" + this.rewardingSvcTimeout + ", rewardingSvcNotificationsEnabled=" + this.rewardingSvcNotificationsEnabled + ", notificationAssets=" + this.notificationAssets + ", notificationTimeout=" + this.notificationTimeout + ", advertisersQuery" + this.advertisersQuery + ", conversionTrackingEnabled" + this.conversionTrackingEnabled + ", rewardingSvcTasksEnabled" + this.rewardingSvcTasksEnabled + ", tsOffset" + this.tsOffset + ", disableGameWall" + this.disableGameWall + ", allowApkMarketUri" + this.allowApkMarketUri + ", sessionTrackingEnabled" + this.sessionTrackingEnabled + ", showUserRatings" + this.showUserRatings + ", reportingId" + this.reportingId + ", reportingIdTs" + this.reportingIdTs + ", reportingIdChanged" + this.reportingIdChanged + ", rewardingFailedEventRetryInterval" + this.rewardingFailedEventRetryInterval + ", clickResolveEnabled" + this.clickResolveEnabled + ", bannerNotificationConfig=" + this.bannerNotificationConfig + ", appMetricsConfig=" + this.appMetricsConfig + ", frequencyCappingConfiguration=" + this.frequencyCappingConfiguration + ", adUnitsConfig=" + this.adUnitsConfig + ", reengageConfig=" + this.reengageConfig + ", extCrossPromoEnabled=" + this.extCrossPromoEnabled + Constants.RequestParameters.RIGHT_BRACKETS;
    }
}
