package com.bee7.sdk.publisher;

import com.bee7.sdk.common.NonObfuscatable;
import com.bee7.sdk.common.util.Utils;
import com.bee7.sdk.publisher.appoffer.AppOffersModel;
import com.ironsource.sdk.constants.Constants;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.utils.Logger;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class GameWallConfiguration implements NonObfuscatable {
    private static final String KEY_AUTO_PLAY = "autoPlayEnabled";
    private static final String KEY_FB_PLACEMENT_ID = "fbPlacementId";
    private static final String KEY_HEADER_SHOW_VC = "headerShowVc";
    private static final String KEY_IMPRESSIONS_CAP = "impressionsCap";
    private static final String KEY_LAYOUT_LIST = "layouts";
    private static final String KEY_LIST_OTHER_OFFERS = "listOtherOffers";
    private static final String KEY_OFFER_SHOW_DESCRIPTION = "offerShowDsc";
    private static final String KEY_OFFER_SHOW_TEXT = "offerShowText";
    private static final String KEY_OFFER_SHOW_VC = "offerShowVc";
    private static final String KEY_OFFER_TEXT = "offerText";
    private static final String KEY_REDIRECTING_SECONDS = "redirectingSeconds";
    private static final String KEY_SHOW_AD = "showAdLabel";
    private static final String KEY_SHOW_FOOTER = "showFooter";
    private static final String KEY_SHOW_INNER_FIRST = "showInnerAppsFirst";
    private static final String KEY_SHOW_NEXT = "showNextButton";
    private static final String KEY_SLOT_PLAN = "slotPlan";
    private static final String KEY_TOP_VIDEO = "topVideo";
    private static final String KEY_TUTORIAL_ENABLED = "tutorialEnabled";
    private static final String KEY_TUTORIAL_REDIRECTING_ENABLED = "tutorialEnabledRedirecting";
    private static final String KEY_UNIT_LIST = "layoutUnits";
    private static final String KEY_USE_MEDIATION = "useMediation";
    private static final String KEY_VIDEO_IMP_START = "videoImpOnStart";
    private final boolean autoPlayEnabled;
    private final String fbPlacementId;
    private final int impressionsCap;
    private final Map<String, String> l10OfferText;
    private final Map<LayoutType, List<UnitType>> layoutMap;
    private final boolean listOtherOffers;
    private final int redirectingTimeout;
    private final boolean showAdLabel;
    private final boolean showFooter;
    private final boolean showHeaderVC;
    private final boolean showInnerAppsFirst;
    private final boolean showInnerAppsFirstProvided;
    private final boolean showNextButton;
    private final boolean showOfferDescription;
    private final boolean showOfferText;
    private final boolean showOfferVC;
    private final List<FrequencyCappingConfiguration.OfferType> slotPlan;
    private final boolean topVideo;
    private final boolean tutorialEnabled;
    private final boolean tutorialEnabledRedirecting;
    private final boolean useMediation;
    private final boolean videoImpOnStart;
    private VideoPrequalGlobalConfig videoPrequalGlobalConfig = new VideoPrequalGlobalConfig(null);
    private final boolean videoUnitMode;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX INFO: loaded from: classes3.dex */
    public static final class UnitType implements NonObfuscatable {
        private static final /* synthetic */ UnitType[] $VALUES = null;
        public static final UnitType CONNECTED_BANNER = null;
        public static final UnitType CONNECTED_LIST = null;
        public static final UnitType OFFER_BANNER = null;
        public static final UnitType OFFER_LIST = null;
        public static final UnitType OFFER_VIDEO = null;

        static {
            Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/sdk/publisher/GameWallConfiguration$UnitType;-><clinit>()V");
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.bee7", "Lcom/bee7/sdk/publisher/GameWallConfiguration$UnitType;-><clinit>()V");
            safedk_GameWallConfiguration$UnitType_clinit_8cf989867037f957edf1838c91fcc2a4();
            startTimeStats.stopMeasure("Lcom/bee7/sdk/publisher/GameWallConfiguration$UnitType;-><clinit>()V");
        }

        private UnitType(String str, int i) {
            super(str, i);
        }

        public static UnitType valueOf(String name) {
            return (UnitType) Enum.valueOf(UnitType.class, name);
        }

        public static UnitType[] values() {
            return (UnitType[]) $VALUES.clone();
        }

        static void safedk_GameWallConfiguration$UnitType_clinit_8cf989867037f957edf1838c91fcc2a4() {
            OFFER_BANNER = new UnitType("OFFER_BANNER", 0);
            OFFER_LIST = new UnitType("OFFER_LIST", 1);
            OFFER_VIDEO = new UnitType("OFFER_VIDEO", 2);
            CONNECTED_BANNER = new UnitType("CONNECTED_BANNER", 3);
            CONNECTED_LIST = new UnitType("CONNECTED_LIST", 4);
            $VALUES = new UnitType[]{OFFER_BANNER, OFFER_LIST, OFFER_VIDEO, CONNECTED_BANNER, CONNECTED_LIST};
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX INFO: loaded from: classes4.dex */
    public static final class LayoutType implements NonObfuscatable {
        private static final /* synthetic */ LayoutType[] $VALUES = null;
        public static final LayoutType LANDSCAPE_LEFT = null;
        public static final LayoutType LANDSCAPE_RIGHT = null;
        public static final LayoutType PORTRAIT = null;

        static {
            Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/sdk/publisher/GameWallConfiguration$LayoutType;-><clinit>()V");
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.bee7", "Lcom/bee7/sdk/publisher/GameWallConfiguration$LayoutType;-><clinit>()V");
            safedk_GameWallConfiguration$LayoutType_clinit_f9f43b57ac7e98f4449cd36a98f4c909();
            startTimeStats.stopMeasure("Lcom/bee7/sdk/publisher/GameWallConfiguration$LayoutType;-><clinit>()V");
        }

        private LayoutType(String str, int i) {
            super(str, i);
        }

        public static LayoutType valueOf(String name) {
            return (LayoutType) Enum.valueOf(LayoutType.class, name);
        }

        public static LayoutType[] values() {
            return (LayoutType[]) $VALUES.clone();
        }

        static void safedk_GameWallConfiguration$LayoutType_clinit_f9f43b57ac7e98f4449cd36a98f4c909() {
            PORTRAIT = new LayoutType("PORTRAIT", 0);
            LANDSCAPE_LEFT = new LayoutType("LANDSCAPE_LEFT", 1);
            LANDSCAPE_RIGHT = new LayoutType("LANDSCAPE_RIGHT", 2);
            $VALUES = new LayoutType[]{PORTRAIT, LANDSCAPE_LEFT, LANDSCAPE_RIGHT};
        }
    }

    public GameWallConfiguration(JSONObject configJ) {
        if (configJ != null) {
            this.showFooter = configJ.optBoolean(KEY_SHOW_FOOTER, true);
            this.showOfferVC = configJ.optBoolean(KEY_OFFER_SHOW_VC, false);
            this.showOfferText = configJ.optBoolean(KEY_OFFER_SHOW_TEXT, false);
            this.showOfferDescription = configJ.optBoolean(KEY_OFFER_SHOW_DESCRIPTION, false);
            this.showHeaderVC = configJ.optBoolean(KEY_HEADER_SHOW_VC, true);
            this.layoutMap = new HashMap();
            boolean hasVideoUnit = false;
            if (configJ.has(KEY_LAYOUT_LIST)) {
                try {
                    JSONObject layoutsJ = configJ.getJSONObject(KEY_LAYOUT_LIST);
                    Iterator<String> i = layoutsJ.keys();
                    while (i.hasNext()) {
                        String key = i.next();
                        LayoutType orientation = LayoutType.valueOf(key);
                        JSONObject layoutJ = layoutsJ.getJSONObject(key);
                        JSONArray layoutUnitsJ = layoutJ.getJSONArray(KEY_UNIT_LIST);
                        List<UnitType> unitTypes = new ArrayList<>();
                        for (int j = 0; j < layoutUnitsJ.length(); j++) {
                            UnitType unit = UnitType.valueOf(layoutUnitsJ.getString(j));
                            unitTypes.add(unit);
                            if (unit == UnitType.OFFER_VIDEO) {
                                hasVideoUnit = true;
                            }
                        }
                        this.layoutMap.put(orientation, unitTypes);
                    }
                } catch (JSONException e) {
                    com.bee7.sdk.common.util.Logger.debug("GameWallConfig", e, "Failed to parse game wall configuration", new Object[0]);
                }
                this.videoUnitMode = hasVideoUnit;
            } else {
                List<UnitType> unitTypes2 = new ArrayList<>();
                unitTypes2.add(UnitType.OFFER_LIST);
                unitTypes2.add(UnitType.CONNECTED_LIST);
                unitTypes2.add(UnitType.OFFER_LIST);
                unitTypes2.add(UnitType.CONNECTED_LIST);
                unitTypes2.add(UnitType.OFFER_LIST);
                unitTypes2.add(UnitType.CONNECTED_LIST);
                unitTypes2.add(UnitType.OFFER_LIST);
                this.layoutMap.put(LayoutType.PORTRAIT, unitTypes2);
                List<UnitType> unitTypes3 = new ArrayList<>();
                unitTypes3.add(UnitType.OFFER_LIST);
                unitTypes3.add(UnitType.CONNECTED_LIST);
                unitTypes3.add(UnitType.OFFER_LIST);
                unitTypes3.add(UnitType.OFFER_LIST);
                this.layoutMap.put(LayoutType.LANDSCAPE_LEFT, unitTypes3);
                List<UnitType> unitTypes4 = new ArrayList<>();
                unitTypes4.add(UnitType.OFFER_LIST);
                unitTypes4.add(UnitType.CONNECTED_LIST);
                unitTypes4.add(UnitType.OFFER_LIST);
                unitTypes4.add(UnitType.OFFER_LIST);
                this.layoutMap.put(LayoutType.LANDSCAPE_RIGHT, unitTypes4);
                this.videoUnitMode = false;
            }
            JSONObject l10nNamesJ = configJ.optJSONObject(KEY_OFFER_TEXT);
            Map<String, String> offerText = null;
            try {
                offerText = Utils.convertToStringMap(l10nNamesJ);
            } catch (JSONException e2) {
                com.bee7.sdk.common.util.Logger.debug("GameWallConfig", e2, "Failed to parse offer text configuration", new Object[0]);
            }
            if (offerText == null) {
                this.l10OfferText = new HashMap();
            } else {
                this.l10OfferText = offerText;
            }
            this.tutorialEnabled = configJ.optBoolean(KEY_TUTORIAL_ENABLED, true);
            this.tutorialEnabledRedirecting = configJ.optBoolean(KEY_TUTORIAL_REDIRECTING_ENABLED, true);
            this.redirectingTimeout = configJ.optInt(KEY_REDIRECTING_SECONDS, 3) * 1000;
            this.slotPlan = new ArrayList(15);
            if (configJ.has(KEY_SLOT_PLAN)) {
                try {
                    JSONArray slotPlanJ = configJ.getJSONArray(KEY_SLOT_PLAN);
                    for (int i2 = 0; i2 < slotPlanJ.length(); i2++) {
                        FrequencyCappingConfiguration.SlotType slot = FrequencyCappingConfiguration.SlotType.valueOf(slotPlanJ.getString(i2));
                        if (slot.equals(FrequencyCappingConfiguration.SlotType.AD_UNIT)) {
                            this.slotPlan.add(FrequencyCappingConfiguration.OfferType.REGULAR);
                        } else if (slot.equals(FrequencyCappingConfiguration.SlotType.PROMO_UNIT)) {
                            this.slotPlan.add(FrequencyCappingConfiguration.OfferType.CROSS_PROMO);
                        } else if (slot.equals(FrequencyCappingConfiguration.SlotType.AD_UNIT_EXTERNAL)) {
                            this.slotPlan.add(FrequencyCappingConfiguration.OfferType.EXTERNAL);
                        }
                    }
                } catch (JSONException e3) {
                    com.bee7.sdk.common.util.Logger.debug("PublisherConfiguration", e3, "Failed to parse slot plan", new Object[0]);
                }
            } else {
                this.slotPlan.add(FrequencyCappingConfiguration.OfferType.CROSS_PROMO);
                this.slotPlan.add(FrequencyCappingConfiguration.OfferType.CROSS_PROMO);
                this.slotPlan.add(FrequencyCappingConfiguration.OfferType.REGULAR);
            }
            this.showInnerAppsFirst = configJ.optBoolean(KEY_SHOW_INNER_FIRST, false);
            this.showInnerAppsFirstProvided = configJ.has(KEY_SHOW_INNER_FIRST);
            this.fbPlacementId = configJ.optString(KEY_FB_PLACEMENT_ID, "test");
            this.showAdLabel = configJ.optBoolean(KEY_SHOW_AD, false);
            this.autoPlayEnabled = configJ.optBoolean(KEY_AUTO_PLAY, false);
            this.listOtherOffers = configJ.optBoolean(KEY_LIST_OTHER_OFFERS, false);
            this.topVideo = configJ.optBoolean(KEY_TOP_VIDEO, false);
            this.useMediation = configJ.optBoolean(KEY_USE_MEDIATION, true);
            this.showNextButton = configJ.optBoolean(KEY_SHOW_NEXT, false);
            this.videoImpOnStart = configJ.optBoolean(KEY_VIDEO_IMP_START, false);
            this.impressionsCap = configJ.optInt(KEY_IMPRESSIONS_CAP, 2);
            return;
        }
        this.showFooter = true;
        this.showOfferVC = false;
        this.showOfferText = false;
        this.showOfferDescription = false;
        this.showHeaderVC = true;
        this.tutorialEnabled = true;
        this.tutorialEnabledRedirecting = true;
        this.redirectingTimeout = 3000;
        this.layoutMap = new HashMap();
        List<UnitType> unitTypes5 = new ArrayList<>();
        unitTypes5.add(UnitType.OFFER_LIST);
        unitTypes5.add(UnitType.CONNECTED_LIST);
        unitTypes5.add(UnitType.OFFER_LIST);
        unitTypes5.add(UnitType.CONNECTED_LIST);
        unitTypes5.add(UnitType.OFFER_LIST);
        unitTypes5.add(UnitType.CONNECTED_LIST);
        unitTypes5.add(UnitType.OFFER_LIST);
        this.layoutMap.put(LayoutType.PORTRAIT, unitTypes5);
        List<UnitType> unitTypes6 = new ArrayList<>();
        unitTypes6.add(UnitType.OFFER_LIST);
        unitTypes6.add(UnitType.CONNECTED_LIST);
        unitTypes6.add(UnitType.OFFER_LIST);
        unitTypes6.add(UnitType.OFFER_LIST);
        this.layoutMap.put(LayoutType.LANDSCAPE_LEFT, unitTypes6);
        List<UnitType> unitTypes7 = new ArrayList<>();
        unitTypes7.add(UnitType.OFFER_LIST);
        unitTypes7.add(UnitType.CONNECTED_LIST);
        unitTypes7.add(UnitType.OFFER_LIST);
        unitTypes7.add(UnitType.OFFER_LIST);
        this.layoutMap.put(LayoutType.LANDSCAPE_RIGHT, unitTypes7);
        this.l10OfferText = new HashMap();
        this.slotPlan = new ArrayList(3);
        this.slotPlan.add(FrequencyCappingConfiguration.OfferType.CROSS_PROMO);
        this.slotPlan.add(FrequencyCappingConfiguration.OfferType.CROSS_PROMO);
        this.slotPlan.add(FrequencyCappingConfiguration.OfferType.REGULAR);
        this.showInnerAppsFirst = false;
        this.showInnerAppsFirstProvided = false;
        this.fbPlacementId = "";
        this.showAdLabel = false;
        this.videoUnitMode = false;
        this.autoPlayEnabled = false;
        this.listOtherOffers = false;
        this.topVideo = false;
        this.useMediation = true;
        this.showNextButton = false;
        this.videoImpOnStart = false;
        this.impressionsCap = 1;
    }

    public boolean isShowFooter() {
        return this.showFooter;
    }

    public boolean isShowOfferVC() {
        return this.showOfferVC;
    }

    public boolean isShowOfferText() {
        return this.showOfferText;
    }

    public Map<String, String> getL10OfferText() {
        return this.l10OfferText;
    }

    public boolean isShowOfferDescription() {
        return this.showOfferDescription;
    }

    public boolean isShowHeaderVC() {
        return this.showHeaderVC;
    }

    public Map<LayoutType, List<UnitType>> getLayoutMap() {
        return this.layoutMap;
    }

    public VideoPrequalGlobalConfig getVideoPrequalGlobalConfig() {
        return this.videoPrequalGlobalConfig;
    }

    public void setVideoPrequalConfig(JSONObject configJ) {
        this.videoPrequalGlobalConfig = new VideoPrequalGlobalConfig(configJ);
    }

    public boolean isTutorialEnabled() {
        return this.tutorialEnabled;
    }

    public boolean isTutorialEnabledRedirecting() {
        return this.tutorialEnabledRedirecting;
    }

    public int getRedirectingTimeout() {
        return this.redirectingTimeout;
    }

    public List<FrequencyCappingConfiguration.OfferType> getSlotPlan() {
        return this.slotPlan;
    }

    public boolean isShowInnerAppsFirst() {
        return this.showInnerAppsFirst;
    }

    public boolean isShowInnerAppsFirstProvided() {
        return this.showInnerAppsFirstProvided;
    }

    public String getFbPlacementId() {
        return this.fbPlacementId;
    }

    public boolean isShowAdLabel() {
        return this.showAdLabel;
    }

    public boolean isVideoUnitMode() {
        return this.videoUnitMode;
    }

    public boolean isAutoPlayEnabled() {
        return this.autoPlayEnabled;
    }

    public boolean isListOtherOffers() {
        return this.listOtherOffers;
    }

    public boolean isTopVideo() {
        return this.topVideo;
    }

    public boolean isUseMediation() {
        return this.useMediation;
    }

    public boolean isShowNextButton() {
        return this.showNextButton;
    }

    public boolean isVideoImpOnStart() {
        return this.videoImpOnStart;
    }

    public int getImpressionsCap() {
        return this.impressionsCap;
    }

    public String toString() {
        return "GameWallConfig [showFooter=" + this.showFooter + ", showOfferVC=" + this.showOfferVC + ", showOfferText=" + this.showOfferText + ", l10OfferText=" + this.l10OfferText + ", showOfferDescription=" + this.showOfferDescription + ", showHeaderVC=" + this.showHeaderVC + ", layoutMap=" + this.layoutMap + ", videoPrequalGlobalConfig=" + this.videoPrequalGlobalConfig + ", tutorialEnabled=" + this.tutorialEnabled + ", tutorialEnabledRedirecting=" + this.tutorialEnabledRedirecting + ", redirectingTimeout=" + this.redirectingTimeout + ", fbPlacementId=" + this.fbPlacementId + Constants.RequestParameters.RIGHT_BRACKETS;
    }

    /* JADX INFO: loaded from: classes4.dex */
    public static class VideoPrequalGlobalConfig implements Serializable, NonObfuscatable {
        private static final String KEY_MAX_BUFFER_TO_SWITCH_DOWN_MILLIS = "maxBufferToSwitchDownMillis";
        private static final String KEY_MAX_DAILY_REWARD_CAP = "maxDailyRewardFreq";
        private static final String KEY_MIN_BUFFER_MILLIS = "minBufferMillis";
        private static final String KEY_MIN_BUFFER_TO_SWITCH_UP_MILLIS = "minBufferToSwitchUpMillis";
        private static final String KEY_MIN_REBUFFER_MILLIS = "minRebufferMillis";
        private static final String KEY_TARGET_BUFFER_DURATION_MILLIS = "targetBufferDurationMillis";
        private static final String KEY_VIDEO_BUTTON_POSITION = "videoButtonPosition";
        private static final String KEY_VIDEO_PREQUALIFICATION_TYPE = "type";
        private final int maxBufferToSwitchDownMillis;
        private final int maxDailyRewardFreq;
        private final int minBufferMillis;
        private final int minBufferToSwitchUpMillis;
        private final int minRebufferMillis;
        private final int targetBufferDurationMillis;
        private final AppOffersModel.VideoButtonPosition videoButtonPosition;
        private final AppOffersModel.VideoPrequalType videoPrequalType;

        public VideoPrequalGlobalConfig(JSONObject globalConfigJ) {
            int targetBufferDurationMillis = 10000;
            int minBufferToSwitchUpMillis = 2000;
            int maxBufferToSwitchDownMillis = 7000;
            int minBufferMillis = 1000;
            int minRebufferMillis = 5000;
            AppOffersModel.VideoPrequalType videoPrequalType = AppOffersModel.VideoPrequalType.NO_VIDEO;
            AppOffersModel.VideoButtonPosition videoButtonPosition = AppOffersModel.VideoButtonPosition.RIGHT;
            int maxDailyRewardFreq = 1;
            if (globalConfigJ != null) {
                targetBufferDurationMillis = globalConfigJ.optInt(KEY_TARGET_BUFFER_DURATION_MILLIS, 10000);
                minBufferToSwitchUpMillis = globalConfigJ.optInt(KEY_MIN_BUFFER_TO_SWITCH_UP_MILLIS, 2000);
                maxBufferToSwitchDownMillis = globalConfigJ.optInt(KEY_MAX_BUFFER_TO_SWITCH_DOWN_MILLIS, 7000);
                minBufferMillis = globalConfigJ.optInt(KEY_MIN_BUFFER_MILLIS, 1000);
                minRebufferMillis = globalConfigJ.optInt(KEY_MIN_REBUFFER_MILLIS, 5000);
                videoPrequalType = AppOffersModel.VideoPrequalType.parseVideoPrequalType(globalConfigJ.optString("type"));
                videoButtonPosition = AppOffersModel.VideoButtonPosition.parseVideoButtonPosition(globalConfigJ.optString(KEY_VIDEO_BUTTON_POSITION));
                maxDailyRewardFreq = globalConfigJ.optInt(KEY_MAX_DAILY_REWARD_CAP, 1);
            }
            this.targetBufferDurationMillis = targetBufferDurationMillis;
            this.minBufferToSwitchUpMillis = minBufferToSwitchUpMillis;
            this.maxBufferToSwitchDownMillis = maxBufferToSwitchDownMillis;
            this.minBufferMillis = minBufferMillis;
            this.minRebufferMillis = minRebufferMillis;
            this.videoPrequalType = videoPrequalType;
            this.videoButtonPosition = videoButtonPosition;
            this.maxDailyRewardFreq = maxDailyRewardFreq;
        }

        public int getTargetBufferDurationMillis() {
            return this.targetBufferDurationMillis;
        }

        public int getMinBufferToSwitchUpMillis() {
            return this.minBufferToSwitchUpMillis;
        }

        public int getMaxBufferToSwitchDownMillis() {
            return this.maxBufferToSwitchDownMillis;
        }

        public int getMinBufferMillis() {
            return this.minBufferMillis;
        }

        public int getMinRebufferMillis() {
            return this.minRebufferMillis;
        }

        public AppOffersModel.VideoPrequalType getVideoPrequalType() {
            return this.videoPrequalType;
        }

        public AppOffersModel.VideoButtonPosition getVideoButtonPosition() {
            return this.videoButtonPosition;
        }

        public int getMaxDailyRewardFreq() {
            return this.maxDailyRewardFreq;
        }

        public String toString() {
            return "VideoPrequalGlobalConfig =, targetBufferDurationMillis=" + this.targetBufferDurationMillis + ", minBufferToSwitchUpMillis=" + this.minBufferToSwitchUpMillis + ", maxBufferToSwitchDownMillis=" + this.maxBufferToSwitchDownMillis + ", minBufferMillis=" + this.minBufferMillis + ", minRebufferMillis=" + this.minRebufferMillis + ", videoPrequalType=" + this.videoPrequalType + ", videoButtonPosition=" + this.videoButtonPosition + ", maxDailyRewardFreq=" + this.maxDailyRewardFreq + Constants.RequestParameters.RIGHT_BRACKETS;
        }
    }
}
