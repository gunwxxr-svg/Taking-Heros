package com.bee7.sdk.publisher.appoffer;

import android.content.Context;
import com.bee7.sdk.common.assets.AssetsManager;
import com.bee7.sdk.common.util.Assert;
import com.bee7.sdk.common.util.SharedPreferencesHelper;
import com.bee7.sdk.common.util.Utils;
import com.bee7.sdk.publisher.AdUnit;
import com.bee7.sdk.publisher.DefaultPublisher;
import com.bee7.sdk.publisher.FrequencyCapHelper;
import com.bee7.sdk.publisher.FrequencyCappingConfiguration;
import com.bee7.sdk.publisher.GameWallConfiguration;
import com.bee7.sdk.publisher.OnOfferListener;
import com.bee7.sdk.publisher.PromoConfiguration;
import com.bee7.sdk.publisher.PromoHelper;
import com.bee7.sdk.publisher.PublisherConfiguration;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.net.URL;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final class AppOffersModelImpl implements AppOffersModel {
    private static final String TAG = null;
    private Map<String, Map<String, AppOfferV2>> adUnitAppOffers;
    private Context context;
    private FrequencyCapHelper frequencyCapHelper;
    private OnOfferListener onOfferListener;
    private boolean promoEnabled;
    private String promoImpsUrl;
    private int rewardAmount;
    private boolean rewardIconEnabled;
    private int rewardInterval;
    private boolean showNext;
    private boolean videoImpOnStart;
    private final String KEY_PREF_GW_SHUFFLE = "bee7PrefGWShuffle";
    private PromoConfiguration.Roll promoRoll = PromoConfiguration.Roll.NO_ROLLING;
    private final List<AppOffersModelListener> listeners = new ArrayList();
    private long tsOffset = 0;
    private boolean enabledGW = true;
    private GameWallConfiguration gameWallConfiguration = new GameWallConfiguration(null);
    private List<FrequencyCappingConfiguration.OfferType> slotPlan = new ArrayList(0);
    private Boolean showInnerAppsFirst = null;
    private boolean videoUnitMode = false;
    private boolean autoPlayEnabled = false;
    private boolean listOtherOffers = false;
    private boolean topVideo = false;
    private int impressionsCap = 1;

    static {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/sdk/publisher/appoffer/AppOffersModelImpl;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.bee7")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.bee7", "Lcom/bee7/sdk/publisher/appoffer/AppOffersModelImpl;-><clinit>()V");
            safedk_AppOffersModelImpl_clinit_f9cfdce548e429dc8a40f11e705dc02c();
            startTimeStats.stopMeasure("Lcom/bee7/sdk/publisher/appoffer/AppOffersModelImpl;-><clinit>()V");
        }
    }

    static void safedk_AppOffersModelImpl_clinit_f9cfdce548e429dc8a40f11e705dc02c() {
        TAG = AppOffersModelImpl.class.getName();
    }

    public void setContext(Context ctx) {
        this.context = ctx;
    }

    @Override // com.bee7.sdk.publisher.appoffer.AppOffersModel
    public boolean hasAnyAppOffers() {
        if (this.enabledGW) {
            return hasAnyAppOffers(DefaultPublisher.gwUnitId);
        }
        return false;
    }

    public boolean hasAnyAppOffers(String adUnitId) {
        return getAppOffersSize(adUnitId) > 0;
    }

    @Override // com.bee7.sdk.publisher.appoffer.AppOffersModel
    public int getAppOffersSize() {
        if (!this.enabledGW) {
            return 0;
        }
        Utils.ensureMainThread();
        return getAppOffersSize(DefaultPublisher.gwUnitId);
    }

    public int getAppOffersSize(String adUnitId) {
        if (this.adUnitAppOffers == null) {
            return 0;
        }
        Map<String, AppOfferV2> idAppOffers = this.adUnitAppOffers.get(adUnitId);
        validateAppOffers(idAppOffers);
        if (idAppOffers != null) {
            return idAppOffers.size();
        }
        return 0;
    }

    @Override // com.bee7.sdk.publisher.appoffer.AppOffersModel
    public AppOffer getCurrentAppOffer(String appId) {
        Utils.ensureMainThread();
        com.bee7.sdk.common.util.Logger.debug(TAG, "getCurrentAppOffer({0})", appId);
        return getCurrentAppOffer(appId, DefaultPublisher.gwUnitId);
    }

    public AppOffer getCurrentAppOffer(String appId, String adUnitId) {
        if (this.adUnitAppOffers == null) {
            return null;
        }
        Map<String, AppOfferV2> idAppOffers = this.adUnitAppOffers.get(adUnitId);
        validateAppOffers(idAppOffers);
        if (idAppOffers == null || appId == null || appId.isEmpty()) {
            com.bee7.sdk.common.util.Logger.debug(TAG, "getCurrentAppOffer returned null", new Object[0]);
            return null;
        }
        return idAppOffers.get(appId);
    }

    public Map<String, AppOffer> getCurrentAppOffers(AppOffersModel.AppOffersState state) {
        return getCurrentAppOffers(state, DefaultPublisher.gwUnitId);
    }

    public Map<String, AppOffer> getCurrentAppOffers(AppOffersModel.AppOffersState state, String adUnitId) {
        if (this.adUnitAppOffers == null) {
            return null;
        }
        Utils.ensureMainThread();
        com.bee7.sdk.common.util.Logger.debug(TAG, "getCurrentAppOffers({0})", state);
        Map<String, AppOfferV2> idAppOffers = this.adUnitAppOffers.get(adUnitId);
        if (idAppOffers == null) {
            return Collections.emptyMap();
        }
        validateAppOffers(idAppOffers);
        switch (AnonymousClass3.$SwitchMap$com$bee7$sdk$publisher$appoffer$AppOffersModel$AppOffersState[state.ordinal()]) {
            case 1:
                return new HashMap(idAppOffers);
            case 2:
                Map<String, AppOffer> idOffers = new HashMap<>();
                for (AppOffer o : idAppOffers.values()) {
                    if (o.getState() == AppOffer.State.NOT_CONNECTED) {
                        idOffers.put(o.getId(), o);
                    }
                }
                return idOffers;
            case 3:
                Map<String, AppOffer> idOffers2 = new HashMap<>();
                for (AppOffer o2 : idAppOffers.values()) {
                    if (o2.getState() == AppOffer.State.NOT_CONNECTED_PENDING_INSTALL) {
                        idOffers2.put(o2.getId(), o2);
                    }
                }
                return idOffers2;
            case 4:
                Map<String, AppOffer> idOffers3 = new HashMap<>();
                for (AppOffer o3 : idAppOffers.values()) {
                    if (o3.getState() == AppOffer.State.CONNECTED) {
                        idOffers3.put(o3.getId(), o3);
                    }
                }
                return idOffers3;
            case 5:
                Map<String, AppOffer> idOffers4 = new HashMap<>();
                for (AppOffer o4 : idAppOffers.values()) {
                    if (o4.getState() != AppOffer.State.CONNECTED) {
                        idOffers4.put(o4.getId(), o4);
                    }
                }
                return idOffers4;
            case 6:
                Map<String, AppOffer> idOffers5 = new HashMap<>();
                for (AppOffer o5 : idAppOffers.values()) {
                    if (o5.getState() != AppOffer.State.NOT_CONNECTED) {
                        idOffers5.put(o5.getId(), o5);
                    }
                }
                return idOffers5;
            case 7:
                Map<String, AppOffer> idOffers6 = new HashMap<>();
                for (AppOffer o6 : idAppOffers.values()) {
                    if (o6.getState() != AppOffer.State.NOT_CONNECTED_PENDING_INSTALL) {
                        idOffers6.put(o6.getId(), o6);
                    }
                }
                return idOffers6;
            default:
                throw new InternalError("Unknown " + AppOffersModel.AppOffersState.class.getName());
        }
    }

    @Override // com.bee7.sdk.publisher.appoffer.AppOffersModel
    public List<AppOffer> getCurrentOrderedAppOffers(AppOffersModel.AppOffersState state) {
        return !this.enabledGW ? Collections.emptyList() : getCurrentOrderedAppOffers(state, DefaultPublisher.gwUnitId);
    }

    public List<AppOffer> getCurrentOrderedAppOffers(AppOffersModel.AppOffersState state, String adUnitId) {
        List<AppOffer> offers;
        if (this.adUnitAppOffers == null) {
            return Collections.emptyList();
        }
        Utils.ensureMainThread();
        com.bee7.sdk.common.util.Logger.debug(TAG, "getCurrentOrderedAppOffers({0})", state);
        Map<String, AppOfferV2> idAppOffers = this.adUnitAppOffers.get(adUnitId);
        if (idAppOffers == null) {
            return Collections.emptyList();
        }
        validateAppOffers(idAppOffers);
        switch (AnonymousClass3.$SwitchMap$com$bee7$sdk$publisher$appoffer$AppOffersModel$AppOffersState[state.ordinal()]) {
            case 1:
                offers = new ArrayList<>(idAppOffers.values());
                break;
            case 2:
                offers = new ArrayList<>(idAppOffers.size());
                for (AppOfferV2 o : idAppOffers.values()) {
                    if (o.getState() == AppOffer.State.NOT_CONNECTED && !o.isHidden()) {
                        offers.add(o);
                    }
                }
                break;
            case 3:
                offers = new ArrayList<>(idAppOffers.size());
                for (AppOfferV2 o2 : idAppOffers.values()) {
                    if (o2.getState() == AppOffer.State.NOT_CONNECTED_PENDING_INSTALL && !o2.isHidden()) {
                        offers.add(o2);
                    }
                }
                break;
            case 4:
                offers = new ArrayList<>(idAppOffers.size());
                for (AppOfferV2 o3 : idAppOffers.values()) {
                    if (o3.getState() == AppOffer.State.CONNECTED && !o3.isHidden()) {
                        offers.add(o3);
                    }
                }
                break;
            case 5:
                offers = new ArrayList<>(idAppOffers.size());
                for (AppOfferV2 o4 : idAppOffers.values()) {
                    if (o4.getState() != AppOffer.State.CONNECTED && !o4.isHidden()) {
                        offers.add(o4);
                    }
                }
                break;
            case 6:
                offers = new ArrayList<>(idAppOffers.size());
                for (AppOfferV2 o5 : idAppOffers.values()) {
                    if (o5.getState() != AppOffer.State.NOT_CONNECTED && !o5.isHidden()) {
                        offers.add(o5);
                    }
                }
                break;
            case 7:
                offers = new ArrayList<>(idAppOffers.size());
                for (AppOfferV2 o6 : idAppOffers.values()) {
                    if (o6.getState() != AppOffer.State.NOT_CONNECTED_PENDING_INSTALL && !o6.isHidden()) {
                        offers.add(o6);
                    }
                }
                break;
            default:
                throw new InternalError("Unknown " + AppOffersModel.AppOffersState.class.getName());
        }
        Collections.sort(offers, new Comparator<AppOffer>() { // from class: com.bee7.sdk.publisher.appoffer.AppOffersModelImpl.1
            @Override // java.util.Comparator
            public int compare(AppOffer lhs, AppOffer rhs) {
                return lhs.getPriority() - rhs.getPriority();
            }
        });
        if (this.frequencyCapHelper != null) {
            offers = this.frequencyCapHelper.adjustAppOffersOrder(offers, state);
        }
        if (DefaultPublisher.gwUnitId.equals(adUnitId)) {
            shufflePromoOffers(offers, this.promoRoll);
            return offers;
        }
        return offers;
    }

    @Override // com.bee7.sdk.publisher.appoffer.AppOffersModel
    public JSONArray getCurrentOrderedJsonAppOffers(AppOffersModel.AppOffersState state) {
        Utils.ensureMainThread();
        com.bee7.sdk.common.util.Logger.debug(TAG, "getCurrentOrderedJsonAppOffers({0})", state);
        List<AppOffer> offers = getCurrentOrderedAppOffers(state);
        JSONArray a = new JSONArray();
        for (AppOffer o : offers) {
            a.put(o.toJson());
        }
        return a;
    }

    @Override // com.bee7.sdk.publisher.appoffer.AppOffersModel
    public void checkOffersState() {
        if (this.adUnitAppOffers != null) {
            Utils.ensureMainThread();
            com.bee7.sdk.common.util.Logger.debug(TAG, "checkOffersState", new Object[0]);
            Map<String, AppOfferV2> idAppOffers = this.adUnitAppOffers.get(DefaultPublisher.gwUnitId);
            if (idAppOffers != null) {
                List<String> removed = new ArrayList<>();
                for (AppOfferV2 o : idAppOffers.values()) {
                    if (o.getState() == AppOffer.State.NOT_CONNECTED_PENDING_INSTALL) {
                        if (Utils.isAppInstalled(this.context, o.getId())) {
                            o.update(AppOffer.State.CONNECTED);
                            if (this.onOfferListener != null) {
                                fireConnectedCallback(o.getId(), this.onOfferListener);
                            }
                        }
                    } else if (o.getState() == AppOffer.State.CONNECTED) {
                        if (!Utils.isAppInstalled(this.context, o.getId())) {
                            removed.add(o.getId());
                        }
                    } else if (this.promoEnabled && (o instanceof PromoAppOffer) && Utils.isAppInstalled(this.context, o.getId())) {
                        if (PromoHelper.hasPendingClick(this.context, o.getId())) {
                            o.update(AppOffer.State.CONNECTED);
                            if (this.onOfferListener != null) {
                                fireConnectedCallback(o.getId(), this.onOfferListener);
                            }
                        } else {
                            removed.add(o.getId());
                        }
                    }
                }
                if (!removed.isEmpty()) {
                    for (String id : removed) {
                        idAppOffers.remove(id);
                        com.bee7.sdk.common.util.Logger.debug(TAG, "Removed uninstalled app: {0}", id);
                        if (this.onOfferListener != null) {
                            fireDisconnectedCallback(id, this.onOfferListener);
                        }
                    }
                }
            }
        }
    }

    public AppOffersModelEvent updateConfiguration(PublisherConfiguration configuration, Set<String> extraPendingInstallAppIds, OnOfferListener onOfferConnectedListener, PromoConfiguration promoConfiguration) {
        Utils.ensureMainThread();
        com.bee7.sdk.common.util.Logger.debug(TAG, "Updating from config={0}, extraPendingInstallAppIds={1}...", configuration, extraPendingInstallAppIds);
        this.tsOffset = configuration.getTsOffset();
        this.enabledGW = configuration.isDisableGameWall() ? false : true;
        if (this.frequencyCapHelper == null) {
            this.frequencyCapHelper = new FrequencyCapHelper(this.context);
        }
        this.frequencyCapHelper.setConfiguration(configuration.getFrequencyCappingConfiguration());
        this.promoEnabled = configuration.isExtCrossPromoEnabled();
        AppOffersModelEvent res = null;
        for (Map.Entry<String, PublisherConfiguration.AdUnitConfig> entry : configuration.getAdUnitsConfig().entrySet()) {
            if (entry != null) {
                AppOffersModelEvent tmpRes = updateAdUnitOffering(configuration, entry.getKey(), entry.getValue(), extraPendingInstallAppIds, onOfferConnectedListener, promoConfiguration);
                if (DefaultPublisher.gwUnitId.equals(entry.getKey())) {
                    res = tmpRes;
                }
            }
        }
        syncAdUnitsOffers(configuration);
        return res;
    }

    private AppOffersModelEvent updateAdUnitOffering(PublisherConfiguration configuration, String adUnitId, PublisherConfiguration.AdUnitConfig adUnitConfig, Set<String> extraPendingInstallAppIds, OnOfferListener onOfferConnectedListener, PromoConfiguration promoConfiguration) {
        if (this.adUnitAppOffers == null) {
            this.adUnitAppOffers = new HashMap(2);
        }
        Map<String, AppOfferV2> idAppOffers = this.adUnitAppOffers.get(adUnitId);
        boolean isGW = adUnitConfig.getType() == AdUnit.AdUnitType.GW && DefaultPublisher.gwUnitId.equals(adUnitId);
        boolean showAdLabel = false;
        int externalsNum = -1;
        if (isGW) {
            externalsNum = getNumberOfExternalOffersSlots();
            com.bee7.sdk.common.util.Logger.debug(TAG, "Updating gw offering", new Object[0]);
            this.gameWallConfiguration = (GameWallConfiguration) adUnitConfig.getConfig();
            this.slotPlan = this.gameWallConfiguration.getSlotPlan();
            if (this.gameWallConfiguration.isShowInnerAppsFirstProvided()) {
                this.showInnerAppsFirst = new Boolean(this.gameWallConfiguration.isShowInnerAppsFirst());
            }
            showAdLabel = this.gameWallConfiguration.isShowAdLabel();
            this.videoUnitMode = this.gameWallConfiguration.isVideoUnitMode();
            this.autoPlayEnabled = this.gameWallConfiguration.isAutoPlayEnabled();
            this.listOtherOffers = this.gameWallConfiguration.isListOtherOffers();
            this.topVideo = this.gameWallConfiguration.isTopVideo();
            this.showNext = this.gameWallConfiguration.isShowNextButton();
            this.videoImpOnStart = this.gameWallConfiguration.isVideoImpOnStart();
            this.impressionsCap = this.gameWallConfiguration.getImpressionsCap();
        } else {
            com.bee7.sdk.common.util.Logger.debug(TAG, "Updating video offering", new Object[0]);
            PublisherConfiguration.VideoAdUnitConfig videoAdUnitConfig = (PublisherConfiguration.VideoAdUnitConfig) adUnitConfig.getConfig();
            if (videoAdUnitConfig.getOffersType() != PublisherConfiguration.VideoAdUnitConfig.OffersType.OWN) {
                com.bee7.sdk.common.util.Logger.debug(TAG, "We will sync from GW later", new Object[0]);
                if (idAppOffers == null) {
                    this.adUnitAppOffers.put(adUnitId, new HashMap<>());
                }
                return null;
            }
        }
        long currentTs = System.currentTimeMillis() + this.tsOffset;
        Set<String> disabledAdvIds = configuration.getDisabledAdvertisers();
        List<PublisherConfiguration.Advertiser> installedAdvs = configuration.getInstalledAdvertisers();
        List<PublisherConfiguration.Advertiser> advs = adUnitConfig.getOffers();
        Set<AppOffer> added = new HashSet<>();
        Set<AppOffer> removed = new HashSet<>();
        Set<AppOffer> changed = new HashSet<>();
        if (idAppOffers == null) {
            idAppOffers = new HashMap<>(installedAdvs.size() + advs.size());
            this.adUnitAppOffers.put(adUnitId, idAppOffers);
        }
        if (isGW && idAppOffers.size() > 0) {
            Iterator<AppOfferV2> i = idAppOffers.values().iterator();
            while (i.hasNext()) {
                if (i.next() instanceof PromoAppOffer) {
                    i.remove();
                }
            }
        }
        for (PublisherConfiguration.Advertiser a : installedAdvs) {
            String id = a.getId();
            if (!disabledAdvIds.contains(id)) {
                AppOfferV2 o = idAppOffers.get(id);
                if (o != null) {
                    boolean connectedChanged = false;
                    if (o.getState() == AppOffer.State.NOT_CONNECTED_PENDING_INSTALL) {
                        connectedChanged = true;
                    }
                    if (!Utils.isAppInstalled(this.context, id) || !o.isValid(currentTs)) {
                        removed.add(o);
                        idAppOffers.remove(id);
                        if (isGW) {
                            fireDisconnectedCallback(id, onOfferConnectedListener);
                        }
                    } else {
                        if (o instanceof AppOfferImpl) {
                            AppOfferImpl oI = (AppOfferImpl) o;
                            boolean updated = oI.update(a.getName(), a.getAssets().getL10nNames(), a.getShortName(), a.getAssets().getL10nShortNames(), a.getDescription(), a.getAssets().getL10nDescriptions(), a.getAssets().getSizeIconUrls(), a.getPriority(), AppOffer.State.CONNECTED, a.isShowGWTitle(), a.getClickExpirationTime(), a.showVideoButton(), a.getVideoUrl(), a.getCreativeUrl(), a.getVideoReward(), configuration.isShowUserRatings(), a.getUserRatings(), a.isHidden(), a);
                            if (updated) {
                                changed.add(o);
                                if (!o.isHidden() && connectedChanged && isGW) {
                                    fireConnectedCallback(id, onOfferConnectedListener);
                                }
                            }
                            if (isGW) {
                                oI.setShowAdLabel(showAdLabel);
                            }
                        }
                        if (isGW && this.promoEnabled && o.getOfferType() == FrequencyCappingConfiguration.OfferType.CROSS_PROMO) {
                            boolean clicked = PromoHelper.markOfferClick(this.context, o.getId(), o.getLocalizedName(), configuration.getExchangeRate());
                            if (!clicked) {
                                removed.add(o);
                                idAppOffers.remove(id);
                                if (isGW) {
                                    fireDisconnectedCallback(id, onOfferConnectedListener);
                                }
                            } else if (clicked && (o instanceof PromoAppOffer)) {
                                o.update(AppOffer.State.CONNECTED);
                            }
                            cachePromoIcons(id);
                        }
                        cacheIcons(o);
                    }
                } else {
                    AppOfferV2 o2 = new AppOfferImpl(id, a.getCampaignId(), a.getName(), a.getAssets().getL10nNames(), a.getShortName(), a.getAssets().getL10nShortNames(), a.getDescription(), a.getAssets().getL10nDescriptions(), a.getAssets().getSizeIconUrls(), a.getPriority(), AppOffer.State.CONNECTED, a.isShowGWTitle(), a.getClickExpirationTime(), a.showVideoButton(), a.getVideoUrl(), a.getCreativeUrl(), a.getVideoReward(), configuration.isShowUserRatings(), a.getUserRatings(), a.isHidden(), a, this.context);
                    if (Utils.isAppInstalled(this.context, id) && o2.isValid(currentTs)) {
                        if (!o2.isHidden() && isGW) {
                            fireConnectedCallback(a.getId(), onOfferConnectedListener);
                            if (this.promoEnabled && o2.getOfferType() == FrequencyCappingConfiguration.OfferType.CROSS_PROMO) {
                                if (PromoHelper.markOfferClick(this.context, o2.getId(), o2.getLocalizedName(), configuration.getExchangeRate())) {
                                    cachePromoIcons(id);
                                }
                            }
                        }
                        idAppOffers.put(id, o2);
                        added.add(o2);
                        cacheIcons(o2);
                    } else {
                        removed.add(o2);
                        if (isGW) {
                            fireDisconnectedCallback(o2.getId(), onOfferConnectedListener);
                        }
                    }
                }
            }
        }
        for (PublisherConfiguration.Advertiser a2 : advs) {
            String id2 = a2.getId();
            if (!disabledAdvIds.contains(id2)) {
                boolean pendingInstall = a2.isPendingInstall() || (extraPendingInstallAppIds != null && extraPendingInstallAppIds.contains(id2));
                AppOffer.State state = pendingInstall ? AppOffer.State.NOT_CONNECTED_PENDING_INSTALL : AppOffer.State.NOT_CONNECTED;
                if (this.context != null && pendingInstall && Utils.isAppInstalled(this.context, id2)) {
                    state = AppOffer.State.CONNECTED;
                    if (isGW) {
                        fireConnectedCallback(a2.getId(), onOfferConnectedListener);
                    }
                }
                if (isGW && this.promoEnabled && a2.getOfferType() == FrequencyCappingConfiguration.OfferType.CROSS_PROMO) {
                    idAppOffers.remove(id2);
                } else {
                    AppOfferV2 o3 = idAppOffers.get(id2);
                    if (o3 != null && (o3 instanceof AppOfferImpl)) {
                        AppOfferImpl oI2 = (AppOfferImpl) o3;
                        boolean updated2 = oI2.update(a2.getName(), a2.getAssets().getL10nNames(), a2.getShortName(), a2.getAssets().getL10nShortNames(), a2.getDescription(), a2.getAssets().getL10nDescriptions(), a2.getAssets().getSizeIconUrls(), a2.getPriority(), state, a2.isShowGWTitle(), a2.getClickExpirationTime(), a2.showVideoButton(), a2.getVideoUrl(), a2.getCreativeUrl(), a2.getVideoReward(), configuration.isShowUserRatings(), a2.getUserRatings(), a2.isHidden(), a2);
                        if ((updated2 || (pendingInstall && state == AppOffer.State.CONNECTED)) && o3.isValid(currentTs)) {
                            changed.add(o3);
                        }
                        if (isGW) {
                            oI2.setShowAdLabel(showAdLabel);
                        }
                        cacheIcons(o3);
                    } else {
                        AppOfferV2 o4 = new AppOfferImpl(id2, a2.getCampaignId(), a2.getName(), a2.getAssets().getL10nNames(), a2.getShortName(), a2.getAssets().getL10nShortNames(), a2.getDescription(), a2.getAssets().getL10nDescriptions(), a2.getAssets().getSizeIconUrls(), a2.getPriority(), state, a2.isShowGWTitle(), a2.getClickExpirationTime(), a2.showVideoButton(), a2.getVideoUrl(), a2.getCreativeUrl(), a2.getVideoReward(), configuration.isShowUserRatings(), a2.getUserRatings(), a2.isHidden(), a2, this.context);
                        if (o4.isValid(currentTs)) {
                            idAppOffers.put(id2, o4);
                            added.add(o4);
                        }
                        if (isGW) {
                            ((AppOfferImpl) o4).setShowAdLabel(showAdLabel);
                        }
                        cacheIcons(o4);
                    }
                }
            }
        }
        Map<String, JSONObject> connectedPromoApps = null;
        if (this.promoEnabled && isGW) {
            int cnt = 0;
            if (promoConfiguration != null) {
                this.promoRoll = promoConfiguration.getLoopOffers();
                this.promoImpsUrl = promoConfiguration.getImpressionUrl();
                this.rewardIconEnabled = promoConfiguration.isRewardEnabled();
                this.rewardAmount = promoConfiguration.getRewardAmount();
                this.rewardInterval = promoConfiguration.getRewardInterval();
                for (PromoConfiguration.OfferConfiguration a3 : promoConfiguration.getOffers()) {
                    String id3 = a3.getAppId();
                    AppOfferV2 o5 = idAppOffers.get(id3);
                    if (o5 == null) {
                        AppOfferV2 o6 = new PromoAppOffer(a3, cnt, this.promoImpsUrl);
                        if (Utils.isAppInstalled(this.context, id3)) {
                            if (!PromoHelper.hasPendingClick(this.context, id3)) {
                                com.bee7.sdk.common.util.Logger.debug(TAG, "Skip installed cross promo offer {0}", id3);
                            } else {
                                o6.update(AppOffer.State.CONNECTED);
                            }
                        }
                        if (isGW && (o6 instanceof PromoAppOffer)) {
                            ((PromoAppOffer) o6).setShowAdLabel(showAdLabel);
                        }
                        com.bee7.sdk.common.util.Logger.debug(TAG, "Add cross promo offer {0}", id3);
                        idAppOffers.put(id3, o6);
                        added.add(o6);
                        cacheIcons(o6);
                    } else {
                        if (isGW && (o5 instanceof PromoAppOffer)) {
                            ((PromoAppOffer) o5).setShowAdLabel(showAdLabel);
                        }
                        cachePromoIcons(id3);
                    }
                    cnt++;
                }
            }
            int cnt2 = 0;
            if (promoConfiguration != null) {
                for (PromoConfiguration.AppConfiguration a4 : promoConfiguration.getApps()) {
                    String id4 = a4.getAppId();
                    if (idAppOffers.get(id4) == null) {
                        if (Utils.isAppInstalled(this.context, id4) && PromoHelper.isAppConnected(this.context, id4, a4.getName(), a4.isAutoConnect(), configuration.getExchangeRate())) {
                            AppOfferV2 o8 = new PromoAppOffer(a4, cnt2);
                            o8.update(AppOffer.State.CONNECTED);
                            com.bee7.sdk.common.util.Logger.debug(TAG, "Add cross promo app {0}", id4);
                            idAppOffers.put(id4, o8);
                            added.add(o8);
                            cacheIcons(o8);
                        }
                    } else {
                        cachePromoIcons(id4);
                    }
                    cnt2++;
                }
            }
            connectedPromoApps = PromoHelper.getConnectedApps(this.context);
            for (String appId : connectedPromoApps.keySet()) {
                AppOfferV2 o9 = idAppOffers.get(appId);
                if (o9 == null) {
                    if (Utils.isAppInstalled(this.context, appId)) {
                        String appName = connectedPromoApps.get(appId).optString("appName", "");
                        AppOfferV2 o10 = new PromoAppOffer(appId, appName, cnt2);
                        o10.update(AppOffer.State.CONNECTED);
                        com.bee7.sdk.common.util.Logger.debug(TAG, "Add cross promo app {0}", appId);
                        idAppOffers.put(appId, o10);
                        added.add(o10);
                        cacheIcons(o10);
                    }
                } else if (Utils.isAppInstalled(this.context, appId) && o9.getState() != AppOffer.State.CONNECTED) {
                    com.bee7.sdk.common.util.Logger.debug(TAG, "Updated cross promo app {0}", appId);
                    o9.update(AppOffer.State.CONNECTED);
                    changed.add(o9);
                    cachePromoIcons(appId);
                }
                cnt2++;
            }
            if (promoConfiguration != null) {
                fireAppOffersRewardActiveEvent();
            }
        }
        Iterator<AppOfferV2> i2 = idAppOffers.values().iterator();
        while (i2.hasNext()) {
            AppOfferV2 o11 = i2.next();
            String id5 = o11.getId();
            if (disabledAdvIds.contains(id5) || (!contains(installedAdvs, id5) && !contains(advs, id5) && (!this.promoEnabled || !isGW || promoConfiguration == null || (!promoConfiguration.containsOffer(id5) && !promoConfiguration.containsApp(id5) && (connectedPromoApps == null || !connectedPromoApps.containsKey(id5)))))) {
                removed.add(o11);
                i2.remove();
                if (o11.getState() == AppOffer.State.CONNECTED && isGW) {
                    fireDisconnectedCallback(o11.getId(), onOfferConnectedListener);
                }
            }
        }
        if (isGW) {
            if (this.promoEnabled && this.slotPlan.size() > 0) {
                adjustPrioritiesForSlots(idAppOffers);
            } else {
                for (AppOfferV2 o12 : idAppOffers.values()) {
                    if (o12.getState() != AppOffer.State.CONNECTED && isGW) {
                        o12.setPriority(o12.getOrPriority());
                    }
                }
            }
        }
        com.bee7.sdk.common.util.Logger.debug(TAG, "Updated: added={0}, removed={1}, changed={2}", added, removed, changed);
        if (isGW && (!added.isEmpty() || !removed.isEmpty() || !changed.isEmpty() || externalsNum != getNumberOfExternalOffersSlots())) {
            return new AppOffersModelEvent(this, added, removed, changed);
        }
        return null;
    }

    private void syncAdUnitsOffers(PublisherConfiguration configuration) {
        if (this.adUnitAppOffers != null) {
            Map<String, AppOfferV2> gwIdAppOffers = this.adUnitAppOffers.get(DefaultPublisher.gwUnitId);
            if (gwIdAppOffers == null) {
                com.bee7.sdk.common.util.Logger.debug(TAG, "GW offers empty", new Object[0]);
                return;
            }
            for (String adUnitId : this.adUnitAppOffers.keySet()) {
                if (!DefaultPublisher.gwUnitId.equals(adUnitId)) {
                    com.bee7.sdk.common.util.Logger.debug(TAG, "Sync offers for {0}", adUnitId);
                    PublisherConfiguration.AdUnitConfig adUnitConfig = configuration.getAdUnitsConfig().get(adUnitId);
                    if (adUnitConfig == null) {
                        com.bee7.sdk.common.util.Logger.debug(TAG, "Missing configuration for {0}", adUnitId);
                    } else {
                        switch (AnonymousClass3.$SwitchMap$com$bee7$sdk$publisher$AdUnit$AdUnitType[adUnitConfig.getType().ordinal()]) {
                            case 2:
                                PublisherConfiguration.VideoAdUnitConfig videoAdUnitConfig = (PublisherConfiguration.VideoAdUnitConfig) adUnitConfig.getConfig();
                                Map<String, AppOfferV2> idAppOffers = this.adUnitAppOffers.get(adUnitId);
                                if (videoAdUnitConfig.getOffersType() != PublisherConfiguration.VideoAdUnitConfig.OffersType.OWN) {
                                    idAppOffers.clear();
                                    if (videoAdUnitConfig.getOffersType() == PublisherConfiguration.VideoAdUnitConfig.OffersType.GW_ALL) {
                                        com.bee7.sdk.common.util.Logger.debug(TAG, "Copying all gw offers", new Object[0]);
                                        idAppOffers.putAll(gwIdAppOffers);
                                    } else {
                                        com.bee7.sdk.common.util.Logger.debug(TAG, "Copying regular gw offers", new Object[0]);
                                        for (AppOfferV2 offer : gwIdAppOffers.values()) {
                                            if (offer.getOfferType() == FrequencyCappingConfiguration.OfferType.REGULAR) {
                                                idAppOffers.put(offer.getId(), offer);
                                                com.bee7.sdk.common.util.Logger.debug(TAG, "added {0}", offer.getId());
                                            }
                                        }
                                    }
                                } else {
                                    for (AppOfferV2 offer2 : idAppOffers.values()) {
                                        if (offer2.getState() == AppOffer.State.CONNECTED && !gwIdAppOffers.containsKey(offer2.getId())) {
                                            com.bee7.sdk.common.util.Logger.debug(TAG, "Copying connected offer {0}", offer2.getId());
                                            gwIdAppOffers.put(offer2.getId(), offer2);
                                        }
                                    }
                                }
                                break;
                        }
                    }
                }
            }
        }
    }

    private boolean contains(List<PublisherConfiguration.Advertiser> advs, String id) {
        for (PublisherConfiguration.Advertiser a : advs) {
            if (a.getId().equals(id)) {
                return true;
            }
        }
        return false;
    }

    public AppOffersModelEvent changeAppOfferToPendingInstall(String appOfferId, String adUnitId) {
        if (this.adUnitAppOffers == null) {
            return null;
        }
        Map<String, AppOfferV2> idAppOffers = this.adUnitAppOffers.get(adUnitId);
        AppOfferV2 offer = idAppOffers.get(appOfferId);
        if (offer == null) {
            com.bee7.sdk.common.util.Logger.debug(TAG, "changeAppOfferToPendingInstall: offer==null", new Object[0]);
            return null;
        }
        if (offer.getState() != AppOffer.State.NOT_CONNECTED) {
            com.bee7.sdk.common.util.Logger.debug(TAG, "AppOffer should not be connected: {0}", offer);
            return null;
        }
        offer.update(AppOffer.State.NOT_CONNECTED_PENDING_INSTALL);
        Set<AppOffer> added = Collections.emptySet();
        Set<AppOffer> removed = Collections.emptySet();
        Set<AppOffer> changed = new HashSet<>(1);
        changed.add(offer);
        return new AppOffersModelEvent(this, added, removed, changed);
    }

    public void fireAppOffersModelEvent(AppOffersModelEvent event) {
        Utils.ensureMainThread();
        if (event != null && !this.listeners.isEmpty()) {
            ArrayList<AppOffersModelListener> copy = new ArrayList<>(this.listeners);
            for (AppOffersModelListener l : copy) {
                l.onAppOffersChange(event);
            }
        }
    }

    public void fireAppOffersRewardActiveEvent() {
        if (!this.listeners.isEmpty()) {
            ArrayList<AppOffersModelListener> copy = new ArrayList<>(this.listeners);
            for (AppOffersModelListener l : copy) {
                l.onAppOffersRewardActive();
            }
        }
    }

    @Override // com.bee7.sdk.publisher.appoffer.AppOffersModel
    public void addAppOffersModelListener(AppOffersModelListener listener) {
        Utils.ensureMainThread();
        Assert.notNull(listener, "listener must not be null");
        this.listeners.add(listener);
    }

    @Override // com.bee7.sdk.publisher.appoffer.AppOffersModel
    public void removeAppOffersModelListener(AppOffersModelListener listener) {
        Utils.ensureMainThread();
        Assert.notNull(listener, "listener must not be null");
        this.listeners.remove(listener);
    }

    @Override // com.bee7.sdk.publisher.appoffer.AppOffersModel
    public GameWallConfiguration getGameWallConfiguration() {
        return this.gameWallConfiguration;
    }

    @Override // com.bee7.sdk.publisher.appoffer.AppOffersModel
    public AppOffersModel.VideoPrequalType getVideoPrequaificationlType() {
        return this.videoUnitMode ? AppOffersModel.VideoPrequalType.NO_VIDEO : this.gameWallConfiguration.getVideoPrequalGlobalConfig().getVideoPrequalType();
    }

    @Override // com.bee7.sdk.publisher.appoffer.AppOffersModel
    public AppOffersModel.VideoButtonPosition getVideoButtonPosition() {
        return this.gameWallConfiguration.getVideoPrequalGlobalConfig().getVideoButtonPosition();
    }

    @Override // com.bee7.sdk.publisher.appoffer.AppOffersModel
    public GameWallConfiguration.VideoPrequalGlobalConfig getVideoPrequalGlobalConfig() {
        return this.gameWallConfiguration.getVideoPrequalGlobalConfig();
    }

    @Override // com.bee7.sdk.publisher.appoffer.AppOffersModel
    public Map<GameWallConfiguration.LayoutType, List<GameWallConfiguration.UnitType>> getLayoutUnitTypeMap() {
        return this.gameWallConfiguration.getLayoutMap();
    }

    private void validateAppOffers(Map<String, AppOfferV2> idAppOffers) {
        if (idAppOffers != null && !idAppOffers.isEmpty()) {
            long currentTs = System.currentTimeMillis() + this.tsOffset;
            Iterator<Map.Entry<String, AppOfferV2>> it = idAppOffers.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry<String, AppOfferV2> entry = it.next();
                if (!entry.getValue().isValid(currentTs)) {
                    it.remove();
                }
            }
        }
    }

    private void fireConnectedCallback(String id, OnOfferListener onOfferConnectedListener) {
        if (onOfferConnectedListener != null && SharedPreferencesHelper.getConnectedOfferReportedId(this.context, id, null) == null) {
            SharedPreferencesHelper.saveConnectedOfferReportedId(this.context, id);
            onOfferConnectedListener.onOfferConnected(id);
        }
    }

    private void fireDisconnectedCallback(String id, OnOfferListener onOfferConnectedListener) {
        if (onOfferConnectedListener != null && SharedPreferencesHelper.getDisconnectedOfferReportedId(this.context, id, null) == null) {
            SharedPreferencesHelper.saveDisconnectedOfferReportedId(this.context, id);
            onOfferConnectedListener.onOfferDisconnected(id);
        }
    }

    public void setOnOfferListener(OnOfferListener onOfferListener) {
        this.onOfferListener = onOfferListener;
    }

    private void cacheIcons(AppOffer offer) {
        Map<String, URL> icons = new HashMap<>(1);
        icons.put("large", offer.getIconUrl(AppOffer.IconUrlSize.LARGE));
        AssetsManager.getInstance().cachedBitmaps(this.context, icons, null);
    }

    private void cachePromoIcons(String id) {
        try {
            Map<String, URL> icons = new HashMap<>(1);
            icons.put("large", new URL(PromoHelper.getIconUrl(id)));
            AssetsManager.getInstance().cachedBitmaps(this.context, icons, null);
        } catch (Exception e) {
        }
    }

    private void adjustPrioritiesForSlots(Map<String, AppOfferV2> idAppOffers) {
        int priority = 0;
        int lastPromo = -1;
        int lastAd = -1;
        resetOfferPriorities(idAppOffers);
        for (FrequencyCappingConfiguration.OfferType type : this.slotPlan) {
            if (type == FrequencyCappingConfiguration.OfferType.CROSS_PROMO) {
                AppOfferV2 o = getAppOffer(lastPromo, true, idAppOffers);
                if (o != null) {
                    o.setPriority(priority);
                    priority++;
                    lastPromo++;
                } else {
                    AppOfferV2 o2 = getAppOffer(lastAd, false, idAppOffers);
                    if (o2 == null) {
                        break;
                    }
                    o2.setPriority(priority);
                    priority++;
                    lastAd++;
                }
            } else if (type == FrequencyCappingConfiguration.OfferType.REGULAR) {
                AppOfferV2 o3 = getAppOffer(lastAd, false, idAppOffers);
                if (o3 != null) {
                    o3.setPriority(priority);
                    priority++;
                    lastAd++;
                } else {
                    AppOfferV2 o4 = getAppOffer(lastPromo, true, idAppOffers);
                    if (o4 == null) {
                        break;
                    }
                    o4.setPriority(priority);
                    priority++;
                    lastPromo++;
                }
            } else {
                continue;
            }
        }
        boolean promoOnly = false;
        while (true) {
            AppOfferV2 o5 = !promoOnly ? getAppOffer(lastAd, false, idAppOffers) : null;
            if (o5 != null) {
                o5.setPriority(priority);
                priority++;
                lastAd++;
            } else {
                promoOnly = true;
                AppOfferV2 o6 = getAppOffer(lastPromo, true, idAppOffers);
                if (o6 != null) {
                    o6.setPriority(priority);
                    priority++;
                    lastPromo++;
                } else {
                    return;
                }
            }
        }
    }

    private void resetOfferPriorities(Map<String, AppOfferV2> idAppOffers) {
        for (AppOfferV2 offer : idAppOffers.values()) {
            if (!offer.isInnerApp() && !offer.isHidden() && offer.getState() != AppOffer.State.CONNECTED) {
                offer.setPriority(-1);
            }
        }
    }

    private AppOfferV2 getAppOffer(int priority, boolean isCrossPromo, Map<String, AppOfferV2> idAppOffers) {
        AppOfferV2 res = null;
        for (AppOfferV2 offer : idAppOffers.values()) {
            if (!offer.isInnerApp() && !offer.isHidden() && offer.getState() != AppOffer.State.CONNECTED) {
                if (isCrossPromo && offer.getOfferType() == FrequencyCappingConfiguration.OfferType.CROSS_PROMO) {
                    if (res != null && res.getOrPriority() > offer.getOrPriority() && offer.getOrPriority() > priority && offer.getPriority() == -1) {
                        res = offer;
                    } else if (res == null && offer.getOrPriority() > priority && offer.getPriority() == -1) {
                        res = offer;
                    }
                } else if (!isCrossPromo && offer.getOfferType() != FrequencyCappingConfiguration.OfferType.CROSS_PROMO) {
                    if (res != null && res.getOrPriority() > offer.getOrPriority() && offer.getOrPriority() > priority && offer.getPriority() == -1) {
                        res = offer;
                    } else if (res == null && offer.getOrPriority() > priority && offer.getPriority() == -1) {
                        res = offer;
                    }
                }
            }
        }
        return res;
    }

    private void shufflePromoOffers(List<AppOffer> offers, PromoConfiguration.Roll roll) {
        int lastGWSession;
        int lastGWShuffle;
        if (this.promoEnabled && roll != PromoConfiguration.Roll.NO_ROLLING && offers != null && !offers.isEmpty() && (lastGWSession = this.context.getSharedPreferences("bee7PrefGWShuffle", 0).getInt("lastGWSession", 0)) != (lastGWShuffle = this.context.getSharedPreferences("bee7PrefGWShuffle", 0).getInt("lastGWShuffle", 0))) {
            com.bee7.sdk.common.util.Logger.debug(TAG, "Shuffle promo offers {0} {1} {2}", roll, Integer.valueOf(lastGWSession), Integer.valueOf(lastGWShuffle));
            int lastGWShuffle2 = lastGWShuffle + 1;
            List<PromoAppOffer> promoAppOffers = new ArrayList<>();
            for (AppOffer offer : offers) {
                if (offer.getState() != AppOffer.State.CONNECTED && (offer instanceof PromoAppOffer)) {
                    promoAppOffers.add((PromoAppOffer) offer);
                }
            }
            if (promoAppOffers.size() > 1) {
                switch (AnonymousClass3.$SwitchMap$com$bee7$sdk$publisher$PromoConfiguration$Roll[roll.ordinal()]) {
                    case 1:
                        PromoAppOffer first = promoAppOffers.get(0);
                        for (int i = 1; i < promoAppOffers.size(); i++) {
                            PromoAppOffer current = promoAppOffers.get(i);
                            int priority = first.getPriority();
                            first.setPriority(current.getPriority());
                            current.setPriority(priority);
                        }
                        break;
                    case 2:
                        PromoAppOffer last = promoAppOffers.get(promoAppOffers.size() - 1);
                        for (int i2 = promoAppOffers.size() - 2; i2 >= 0; i2--) {
                            PromoAppOffer current2 = promoAppOffers.get(i2);
                            int priority2 = last.getPriority();
                            last.setPriority(current2.getPriority());
                            current2.setPriority(priority2);
                        }
                        break;
                    case 3:
                        for (int i3 = 0; i3 < promoAppOffers.size(); i3++) {
                            PromoAppOffer current3 = promoAppOffers.get(i3);
                            PromoAppOffer random = promoAppOffers.get((int) (Math.random() * ((double) promoAppOffers.size())));
                            int priority3 = random.getPriority();
                            random.setPriority(current3.getPriority());
                            current3.setPriority(priority3);
                        }
                        break;
                }
                Collections.sort(offers, new Comparator<AppOffer>() { // from class: com.bee7.sdk.publisher.appoffer.AppOffersModelImpl.2
                    @Override // java.util.Comparator
                    public int compare(AppOffer lhs, AppOffer rhs) {
                        return lhs.getPriority() - rhs.getPriority();
                    }
                });
                this.context.getSharedPreferences("bee7PrefGWShuffle", 0).edit().putInt("lastGWSession", lastGWShuffle2).commit();
                this.context.getSharedPreferences("bee7PrefGWShuffle", 0).edit().putInt("lastGWShuffle", lastGWShuffle2).commit();
            }
        }
    }

    /* JADX INFO: renamed from: com.bee7.sdk.publisher.appoffer.AppOffersModelImpl$3, reason: invalid class name */
    static /* synthetic */ class AnonymousClass3 {
        static final /* synthetic */ int[] $SwitchMap$com$bee7$sdk$publisher$AdUnit$AdUnitType = null;
        static final /* synthetic */ int[] $SwitchMap$com$bee7$sdk$publisher$PromoConfiguration$Roll = null;
        static final /* synthetic */ int[] $SwitchMap$com$bee7$sdk$publisher$appoffer$AppOffersModel$AppOffersState = null;

        static {
            Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/sdk/publisher/appoffer/AppOffersModelImpl$3;-><clinit>()V");
            if (DexBridge.isSDKEnabled("com.bee7")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.bee7", "Lcom/bee7/sdk/publisher/appoffer/AppOffersModelImpl$3;-><clinit>()V");
                safedk_AppOffersModelImpl$3_clinit_405ddd072f2dbbf7abc53053da88bd03();
                startTimeStats.stopMeasure("Lcom/bee7/sdk/publisher/appoffer/AppOffersModelImpl$3;-><clinit>()V");
            }
        }

        static void safedk_AppOffersModelImpl$3_clinit_405ddd072f2dbbf7abc53053da88bd03() {
            $SwitchMap$com$bee7$sdk$publisher$PromoConfiguration$Roll = new int[PromoConfiguration.Roll.values().length];
            try {
                $SwitchMap$com$bee7$sdk$publisher$PromoConfiguration$Roll[PromoConfiguration.Roll.ROLL_LEFT.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                $SwitchMap$com$bee7$sdk$publisher$PromoConfiguration$Roll[PromoConfiguration.Roll.ROLL_RIGHT.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                $SwitchMap$com$bee7$sdk$publisher$PromoConfiguration$Roll[PromoConfiguration.Roll.SHUFFLE.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            $SwitchMap$com$bee7$sdk$publisher$AdUnit$AdUnitType = new int[AdUnit.AdUnitType.values().length];
            try {
                $SwitchMap$com$bee7$sdk$publisher$AdUnit$AdUnitType[AdUnit.AdUnitType.GW.ordinal()] = 1;
            } catch (NoSuchFieldError e4) {
            }
            try {
                $SwitchMap$com$bee7$sdk$publisher$AdUnit$AdUnitType[AdUnit.AdUnitType.VIDEO.ordinal()] = 2;
            } catch (NoSuchFieldError e5) {
            }
            $SwitchMap$com$bee7$sdk$publisher$appoffer$AppOffersModel$AppOffersState = new int[AppOffersModel.AppOffersState.values().length];
            try {
                $SwitchMap$com$bee7$sdk$publisher$appoffer$AppOffersModel$AppOffersState[AppOffersModel.AppOffersState.ANY.ordinal()] = 1;
            } catch (NoSuchFieldError e6) {
            }
            try {
                $SwitchMap$com$bee7$sdk$publisher$appoffer$AppOffersModel$AppOffersState[AppOffersModel.AppOffersState.NOT_CONNECTED_ONLY.ordinal()] = 2;
            } catch (NoSuchFieldError e7) {
            }
            try {
                $SwitchMap$com$bee7$sdk$publisher$appoffer$AppOffersModel$AppOffersState[AppOffersModel.AppOffersState.PENDING_INSTALL_ONLY.ordinal()] = 3;
            } catch (NoSuchFieldError e8) {
            }
            try {
                $SwitchMap$com$bee7$sdk$publisher$appoffer$AppOffersModel$AppOffersState[AppOffersModel.AppOffersState.CONNECTED_ONLY.ordinal()] = 4;
            } catch (NoSuchFieldError e9) {
            }
            try {
                $SwitchMap$com$bee7$sdk$publisher$appoffer$AppOffersModel$AppOffersState[AppOffersModel.AppOffersState.NOT_CONNECTED_AND_PENDING_INSTALL.ordinal()] = 5;
            } catch (NoSuchFieldError e10) {
            }
            try {
                $SwitchMap$com$bee7$sdk$publisher$appoffer$AppOffersModel$AppOffersState[AppOffersModel.AppOffersState.CONNECTED_AND_PENDING_INSTALL.ordinal()] = 6;
            } catch (NoSuchFieldError e11) {
            }
            try {
                $SwitchMap$com$bee7$sdk$publisher$appoffer$AppOffersModel$AppOffersState[AppOffersModel.AppOffersState.NOT_PENDING_INSTALL.ordinal()] = 7;
            } catch (NoSuchFieldError e12) {
            }
        }
    }

    public void onGameWallSession() {
        int lastGWSession = this.context.getSharedPreferences("bee7PrefGWShuffle", 0).getInt("lastGWSession", 0) + 1;
        this.context.getSharedPreferences("bee7PrefGWShuffle", 0).edit().putInt("lastGWSession", lastGWSession).commit();
    }

    public void resetGameWallSession() {
        if (this.context != null) {
            this.context.getSharedPreferences("bee7PrefGWShuffle", 0).edit().putInt("lastGWSession", 0).commit();
            this.context.getSharedPreferences("bee7PrefGWShuffle", 0).edit().putInt("lastGWShuffle", 0).commit();
        }
    }

    @Override // com.bee7.sdk.publisher.appoffer.AppOffersModel
    public Boolean isShowInnerAppsFirst() {
        return this.showInnerAppsFirst;
    }

    @Override // com.bee7.sdk.publisher.appoffer.AppOffersModel
    public int getNumberOfExternalOffersSlots() {
        List<FrequencyCappingConfiguration.OfferType> slotPlan;
        int cnt = -1;
        if (this.gameWallConfiguration != null && (slotPlan = this.gameWallConfiguration.getSlotPlan()) != null && !slotPlan.isEmpty()) {
            cnt = 0;
            for (FrequencyCappingConfiguration.OfferType type : slotPlan) {
                if (type == FrequencyCappingConfiguration.OfferType.EXTERNAL) {
                    cnt++;
                }
            }
        }
        return cnt;
    }

    @Override // com.bee7.sdk.publisher.appoffer.AppOffersModel
    public String getExternalOffersPlacementId() {
        if (this.gameWallConfiguration == null) {
            return null;
        }
        return this.gameWallConfiguration.getFbPlacementId();
    }

    @Override // com.bee7.sdk.publisher.appoffer.AppOffersModel
    public boolean isVideoUnitMode() {
        return this.videoUnitMode;
    }

    @Override // com.bee7.sdk.publisher.appoffer.AppOffersModel
    public boolean isAutoPlayEnabled() {
        return this.autoPlayEnabled;
    }

    @Override // com.bee7.sdk.publisher.appoffer.AppOffersModel
    public boolean isListOtherOffers() {
        return this.listOtherOffers;
    }

    @Override // com.bee7.sdk.publisher.appoffer.AppOffersModel
    public boolean isTopVideo() {
        return this.topVideo;
    }

    @Override // com.bee7.sdk.publisher.appoffer.AppOffersModel
    public boolean isShowNext() {
        return this.showNext;
    }

    @Override // com.bee7.sdk.publisher.appoffer.AppOffersModel
    public boolean isVideoImpOnStart() {
        return this.videoImpOnStart;
    }

    @Override // com.bee7.sdk.publisher.appoffer.AppOffersModel
    public int getImpressionsCap() {
        return this.impressionsCap;
    }

    @Override // com.bee7.sdk.publisher.appoffer.AppOffersModel
    public boolean isRewardIconEnabled() {
        return this.rewardIconEnabled;
    }

    @Override // com.bee7.sdk.publisher.appoffer.AppOffersModel
    public int getRewardAmount() {
        return this.rewardAmount;
    }

    @Override // com.bee7.sdk.publisher.appoffer.AppOffersModel
    public int getRewardInterval() {
        return this.rewardInterval;
    }
}
