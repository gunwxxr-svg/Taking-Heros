package com.bee7.sdk.advertiser;

import android.content.Context;
import android.net.Uri;
import com.bee7.sdk.common.AbstractConfiguration;
import com.bee7.sdk.common.util.Logger;
import com.bee7.sdk.common.util.SharedPreferencesHelper;
import com.bee7.sdk.common.util.Utils;
import com.ironsource.sdk.constants.Constants;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
final class AdvertiserConfiguration extends AbstractConfiguration {
    private static final String KEY_ADJUST_FACTOR = "adjustFactor";
    private static final String KEY_CAMPAIGN_ID = "campaignId";
    private static final String KEY_MAX_POINTS_PER_SESSION = "maxAmountPerSession";
    private static final String KEY_PUBLISHER = "publisher";
    private static final String KEY_REWARD_STRATEGIES = "rewardStrategies";
    private static final String KEY_REWARD_STRATEGY = "rewardStrategy";
    private final float adjustFactor;
    private final long campaignId;
    private final int maxPointsPerSession;
    private final Publisher publisher;
    private final List<AbstractConfiguration.RewardStrategy> rewardStrategies;
    private final AbstractConfiguration.RewardStrategy rewardStrategy;

    /* JADX INFO: loaded from: classes4.dex */
    public static class PublisherAssets {
        private static final String KEY_DESCRIPTIONS = "description";
        private static final String KEY_ICON_URLS = "iconUrl";
        private static final String KEY_NAMES = "name";
        private static final String KEY_SHORT_NAMES = "shortName";
        private static final String KEY_VC_ICON_URLS = "virtualCurrencyIconUrl";
        private static final String KEY_VC_NAMES = "virtualCurrency";
        private final Map<String, String> l10nDescriptions;
        private final Map<String, String> l10nNames;
        private final Map<String, String> l10nShortNames;
        private final Map<String, String> l10nVirtualCurrencyNames;
        private final Map<String, URL> sizeIconUrls;
        private final Map<String, URL> sizeVirtualCurrencyIconUrls;

        public PublisherAssets(JSONObject assetsJ, boolean isHttpFallbackUrlEnabled) throws JSONException, MalformedURLException {
            JSONObject l10nNamesJ = assetsJ.optJSONObject("name");
            this.l10nNames = Utils.convertToStringMap(l10nNamesJ);
            JSONObject l10nShortNamesJ = assetsJ.optJSONObject(KEY_SHORT_NAMES);
            this.l10nShortNames = Utils.convertToStringMap(l10nShortNamesJ);
            JSONObject l10nDescsJ = assetsJ.optJSONObject("description");
            this.l10nDescriptions = Utils.convertToStringMap(l10nDescsJ);
            JSONObject sizeIconUrlsJ = assetsJ.optJSONObject(KEY_ICON_URLS);
            this.sizeIconUrls = Utils.convertToUrlMap(sizeIconUrlsJ);
            JSONObject l10nVcNamesJ = assetsJ.optJSONObject(KEY_VC_NAMES);
            this.l10nVirtualCurrencyNames = Utils.convertToStringMap(l10nVcNamesJ);
            JSONObject sizeVcIconUrlsJ = assetsJ.optJSONObject(KEY_VC_ICON_URLS);
            this.sizeVirtualCurrencyIconUrls = Utils.convertToUrlMap(sizeVcIconUrlsJ);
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

        public Map<String, String> getL10nVirtualCurrencyNames() {
            return this.l10nVirtualCurrencyNames;
        }

        public Map<String, URL> getSizeVirtualCurrencyIconUrls() {
            return this.sizeVirtualCurrencyIconUrls;
        }

        public String toString() {
            return "PublisherAssets [l10nNames=" + this.l10nNames + ", l10nShortNames=" + this.l10nShortNames + ", l10nDescriptions=" + this.l10nDescriptions + ", sizeIconUrls=" + this.sizeIconUrls + ", l10nVirtualCurrencyNames=" + this.l10nVirtualCurrencyNames + ", sizeVirtualCurrencyIconUrls=" + this.sizeVirtualCurrencyIconUrls + Constants.RequestParameters.RIGHT_BRACKETS;
        }
    }

    public static class Publisher {
        private static final String KEY_ASSETS = "assets";
        private static final String KEY_DESCRIPTION = "description";
        private static final String KEY_EXCHANGE_RATE = "exchangeRate";
        private static final String KEY_ID = "applicationId";
        private static final String KEY_LV = "lv";
        private static final String KEY_MAX_POINTS_PER_REWARD = "maxCappedAmount";
        private static final String KEY_NAME = "name";
        private static final String KEY_SHORT_NAME = "shortName";
        private static final String KEY_START_URI = "startURI";
        private static final String KEY_VC_NAME = "virtualCurrency";
        private final PublisherAssets assets;
        private final String description;
        private final float exchangeRate;
        private final String id;
        private final String lv;
        private final int maxPointsPerReward;
        private final String name;
        private final String shortName;
        private final Uri startUri;
        private final String virtualCurrencyName;

        public Publisher(JSONObject publisherJ, boolean isHttpFallbackUrlEnabled) throws JSONException, MalformedURLException {
            this.id = publisherJ.getString(KEY_ID);
            this.name = publisherJ.getString("name");
            this.shortName = publisherJ.optString(KEY_SHORT_NAME);
            this.description = publisherJ.optString("description");
            this.virtualCurrencyName = publisherJ.getString(KEY_VC_NAME);
            this.maxPointsPerReward = publisherJ.getInt(KEY_MAX_POINTS_PER_REWARD);
            this.exchangeRate = (float) publisherJ.getDouble(KEY_EXCHANGE_RATE);
            this.assets = new PublisherAssets(publisherJ.getJSONObject(KEY_ASSETS), isHttpFallbackUrlEnabled);
            if (publisherJ.has(KEY_START_URI)) {
                this.startUri = Uri.parse(publisherJ.getString(KEY_START_URI));
            } else {
                this.startUri = null;
            }
            this.lv = publisherJ.optString(KEY_LV, "");
        }

        public String getLv() {
            return this.lv;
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

        public String getVirtualCurrencyName() {
            return this.virtualCurrencyName;
        }

        public int getMaxPointsPerReward() {
            return this.maxPointsPerReward;
        }

        public float getExchangeRate() {
            return this.exchangeRate;
        }

        public PublisherAssets getAssets() {
            return this.assets;
        }

        public Uri getStartUri() {
            return this.startUri;
        }

        public String toString() {
            return "Publisher [id=" + this.id + ", name=" + this.name + ", shortName=" + this.shortName + ", description=" + this.description + ", virtualCurrencyName=" + this.virtualCurrencyName + ", maxPointsPerReward=" + this.maxPointsPerReward + ", exchangeRate=" + this.exchangeRate + ", assets=" + this.assets + ", startUri=" + this.startUri + Constants.RequestParameters.RIGHT_BRACKETS;
        }
    }

    public AdvertiserConfiguration(Context context, JSONObject configJ, long fetchTimestamp) throws JSONException, MalformedURLException {
        super(configJ, fetchTimestamp);
        int maxPointsPerSession = 0;
        float adjustFactor = 1.0f;
        Publisher publisher = null;
        AbstractConfiguration.RewardStrategy rewardStrategy = AbstractConfiguration.RewardStrategy.LOCAL_SYNC;
        long campaign = 0;
        List<AbstractConfiguration.RewardStrategy> rewardStrategies = new ArrayList<>(0);
        if (isEnabled()) {
            maxPointsPerSession = configJ.getInt(KEY_MAX_POINTS_PER_SESSION);
            adjustFactor = (float) configJ.optDouble(KEY_ADJUST_FACTOR, 1.0d);
            adjustFactor = adjustFactor <= 0.0f ? 1.0f : adjustFactor;
            boolean isHttpFallbackUrlEnabled = SharedPreferencesHelper.isHttpFallbackUrlEnabled(context);
            JSONObject publisherJ = configJ.getJSONObject("publisher");
            publisher = new Publisher(publisherJ, isHttpFallbackUrlEnabled);
            try {
                rewardStrategy = AbstractConfiguration.RewardStrategy.valueOf(configJ.getString(KEY_REWARD_STRATEGY));
            } catch (Exception e) {
                Logger.debug("AdvertiserConfiguration", "Failed to parse reward strategy:{0}", configJ.getString(KEY_REWARD_STRATEGY));
            }
            campaign = configJ.optLong(KEY_CAMPAIGN_ID, 0L);
            JSONArray strategiesJ = configJ.optJSONArray(KEY_REWARD_STRATEGIES);
            if (strategiesJ != null) {
                for (int i = 0; i < strategiesJ.length(); i++) {
                    try {
                        rewardStrategies.add(AbstractConfiguration.RewardStrategy.valueOf(strategiesJ.get(i).toString()));
                    } catch (Exception e2) {
                        Logger.debug("AdvertiserConfiguration", "Failed to parse reward strategy:{0}", strategiesJ.get(i).toString());
                    }
                }
            }
        } else {
            Logger.debug("AdvertiserConfiguration", "Advertiser is disabled: {0}", getDisabledReason());
        }
        this.maxPointsPerSession = maxPointsPerSession;
        this.adjustFactor = adjustFactor;
        this.publisher = publisher;
        this.rewardStrategy = rewardStrategy;
        this.campaignId = campaign;
        this.rewardStrategies = rewardStrategies;
    }

    public int getMaxPointsPerSession() {
        return this.maxPointsPerSession;
    }

    public float getAdjustFactor() {
        return this.adjustFactor;
    }

    public Publisher getPublisher() {
        return this.publisher;
    }

    public AbstractConfiguration.RewardStrategy getRewardStrategy() {
        return this.rewardStrategy;
    }

    public boolean isRewardStrategySupported(AbstractConfiguration.RewardStrategy strategy) {
        return this.rewardStrategies.contains(strategy);
    }

    public long getCampaignId() {
        return this.campaignId;
    }

    public String toString() {
        return "AdvertiserConfiguration [maxPointsPerSession=" + this.maxPointsPerSession + ", adjustFactor=" + this.adjustFactor + ", publisher=" + this.publisher + ", getFetchTimestamp()=" + getFetchTimestamp() + ", isEnabled()=" + isEnabled() + ", getConfigurationTimestamp()=" + getConfigurationTimestamp() + ", getRefreshIntervalSeconds()=" + getRefreshIntervalSeconds() + ", getActiveEventGroups()=" + getActiveEventGroups() + ", getRewardStrategy()=" + getRewardStrategy() + ", rewardStrategies=" + this.rewardStrategies + ", campaignId=" + this.campaignId + Constants.RequestParameters.RIGHT_BRACKETS;
    }
}
