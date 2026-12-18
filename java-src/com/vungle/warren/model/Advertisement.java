package com.vungle.warren.model;

import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.text.TextUtils;
import android.util.Log;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.mintegral.msdk.base.entity.CampaignEx;
import com.mintegral.msdk.interstitial.view.MTGInterstitialActivity;
import com.mopub.common.Constants;
import com.safedk.android.analytics.events.BrandSafetyEvent;
import com.safedk.android.internal.partials.VungleFilesBridge;
import com.tapjoy.TJAdUnitConstants;
import com.vungle.warren.AdConfig;
import com.vungle.warren.persistence.Memorable;
import com.vungle.warren.persistence.MemoryUtils;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class Advertisement implements Memorable, Cloneable {
    public static final int DONE = 3;
    public static final int ERROR = 4;
    public static final String KEY_APP_ICON = "appicon";
    public static final String KEY_POSTROLL = "postroll";
    public static final String KEY_POWERED_BY_VUNGLE = "powervungle";
    public static final String KEY_TEMPLATE = "template";
    public static final String KEY_VIDEO = "video";
    public static final int LANDSCAPE = 1;
    public static final int NEW = 0;
    public static final int PORTRAIT = 0;
    public static final String POSTROLL_UNZIP = "postrollUnzip";
    public static final int READY = 1;
    public static final int ROTATE = 2;
    private static final String TAG = "Advertisement";
    public static final int TYPE_VUNGLE_LOCAL = 0;
    public static final int TYPE_VUNGLE_MRAID = 1;
    public static final int VIEWING = 2;
    private AdConfig adConfig;
    private final String adMarketId;
    private final String adToken;

    @AdType
    private final int adType;
    private final String appID;
    private final String bidToken;
    private final String campaign;
    private final ArrayList<Checkpoint> checkpoints;
    private final String[] clickUrls;
    private final String[] closeUrls;
    private final int countdown;
    private final int ctaClickArea;
    private final String ctaDestinationUrl;
    private final boolean ctaOverlayEnabled;
    private final boolean ctaShowOnClick;
    private final int ctaTimeEnabled;
    private final int ctaTimeShow;
    private final String ctaUrl;
    private final int delay;
    private final boolean enableMoat;
    private final long expireTime;
    private final String identifier;
    private final String md5;
    private final String moatExtraVast;
    private final String[] muteUrls;
    private final String[] postRollClickUrls;
    private final String[] postRollViewUrls;
    private final String postrollBundleUrl;
    private final boolean requiresNonMarketInstall;
    private final int retryCount;
    private final int showCloseDelay;
    private final int showCloseIncentivized;
    private int state;
    private final String templateId;
    private final Map<String, String> templateSettings;
    private final String templateType;
    private final String templateUrl;
    private final String[] unmuteUrls;
    private final int videoHeight;
    private final String videoIdentifier;
    private final String videoUrl;
    private final int videoWidth;

    public @interface AdType {
    }

    public @interface CacheKey {
    }

    public @interface Orientation {
    }

    public @interface State {
    }

    public Advertisement(byte[] bArr) {
        this.state = 0;
        if (bArr.length == 0) {
            throw new IllegalArgumentException("Empty array cannot be used to construct Advertisement");
        }
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
        this.adConfig = new AdConfig();
        this.adType = byteBufferWrap.getInt();
        this.expireTime = byteBufferWrap.getLong();
        this.delay = byteBufferWrap.getInt();
        this.showCloseDelay = byteBufferWrap.getInt();
        this.showCloseIncentivized = byteBufferWrap.getInt();
        this.countdown = byteBufferWrap.getInt();
        this.videoWidth = byteBufferWrap.getInt();
        this.videoHeight = byteBufferWrap.getInt();
        this.ctaOverlayEnabled = byteBufferWrap.get() == 1;
        this.ctaShowOnClick = byteBufferWrap.get() == 1;
        this.ctaTimeEnabled = byteBufferWrap.getInt();
        this.ctaTimeShow = byteBufferWrap.getInt();
        this.ctaClickArea = byteBufferWrap.getInt();
        this.retryCount = byteBufferWrap.getInt();
        this.enableMoat = byteBufferWrap.get() == 1;
        this.requiresNonMarketInstall = byteBufferWrap.get() == 1;
        int i = byteBufferWrap.getInt();
        int i2 = byteBufferWrap.getInt();
        int i3 = byteBufferWrap.getInt();
        this.adConfig.setFlexViewCloseTime(i2);
        this.adConfig.setOrdinal(i3);
        this.adConfig.setAutoRotate((i & 16) == 16);
        this.adConfig.setImmersiveMode((i & 4) == 4);
        this.adConfig.setMuted((i & 1) == 1);
        HashMap map = new HashMap();
        map.put(AdConfig.FLAG_DIRECT_DOWNLOAD, Boolean.valueOf((i & 32) == 32));
        this.adConfig.setExtraSettings(map);
        this.adConfig.setTransitionAnimationEnabled((i & 8) == 8);
        this.identifier = MemoryUtils.extractString(byteBufferWrap);
        this.appID = MemoryUtils.extractString(byteBufferWrap);
        this.campaign = MemoryUtils.extractString(byteBufferWrap);
        this.videoUrl = MemoryUtils.extractString(byteBufferWrap);
        this.md5 = MemoryUtils.extractString(byteBufferWrap);
        this.postrollBundleUrl = MemoryUtils.extractString(byteBufferWrap);
        this.ctaDestinationUrl = MemoryUtils.extractString(byteBufferWrap);
        this.ctaUrl = MemoryUtils.extractString(byteBufferWrap);
        this.adToken = MemoryUtils.extractString(byteBufferWrap);
        this.videoIdentifier = MemoryUtils.extractString(byteBufferWrap);
        this.muteUrls = MemoryUtils.extractStringArray(byteBufferWrap);
        this.unmuteUrls = MemoryUtils.extractStringArray(byteBufferWrap);
        this.closeUrls = MemoryUtils.extractStringArray(byteBufferWrap);
        this.postRollClickUrls = MemoryUtils.extractStringArray(byteBufferWrap);
        this.postRollViewUrls = MemoryUtils.extractStringArray(byteBufferWrap);
        this.clickUrls = MemoryUtils.extractStringArray(byteBufferWrap);
        this.templateUrl = MemoryUtils.extractString(byteBufferWrap);
        this.templateId = MemoryUtils.extractString(byteBufferWrap);
        this.templateType = MemoryUtils.extractString(byteBufferWrap);
        this.moatExtraVast = MemoryUtils.extractString(byteBufferWrap);
        this.adMarketId = MemoryUtils.extractString(byteBufferWrap);
        this.bidToken = MemoryUtils.extractString(byteBufferWrap);
        int i4 = byteBufferWrap.getInt();
        this.checkpoints = new ArrayList<>(i4);
        for (int i5 = 0; i5 < i4; i5++) {
            try {
                this.checkpoints.add((Checkpoint) MemoryUtils.extractMemorable(byteBufferWrap, Checkpoint.class));
            } catch (IllegalAccessException e) {
                throw new RuntimeException(e);
            } catch (InstantiationException e2) {
                throw new RuntimeException(e2);
            } catch (NoSuchMethodException e3) {
                throw new RuntimeException(e3);
            } catch (InvocationTargetException e4) {
                throw new RuntimeException(e4);
            }
        }
        this.templateSettings = MemoryUtils.extractStringMap(byteBufferWrap);
        this.state = byteBufferWrap.getInt();
    }

    public boolean isCtaOverlayEnabled() {
        return this.ctaOverlayEnabled;
    }

    public boolean isCtaShowOnClick() {
        return this.ctaShowOnClick;
    }

    public int getCtaTimeEnabled() {
        return this.ctaTimeEnabled * 1000;
    }

    public int getCtaTimeShow() {
        return this.ctaTimeShow * 1000;
    }

    public int getCtaClickArea() {
        if (this.ctaClickArea >= 1) {
            return this.ctaClickArea;
        }
        return 1;
    }

    public boolean isRequiresNonMarketInstall() {
        return this.requiresNonMarketInstall;
    }

    public Advertisement(@NonNull JsonObject json) throws IllegalArgumentException {
        String muteKey;
        String unmuteKey;
        String closeKey;
        String clickKey;
        String viewKey;
        this.state = 0;
        if (!JsonUtil.hasNonNull(json, "ad_markup")) {
            throw new IllegalArgumentException("JSON does not contain ad markup!");
        }
        JsonObject adMarkup = json.getAsJsonObject("ad_markup");
        if (adMarkup.has(BrandSafetyEvent.b)) {
            String adTypeRaw = adMarkup.get(BrandSafetyEvent.b).getAsString();
            switch (adTypeRaw) {
                case "vungle_local":
                    this.adType = 0;
                    this.postrollBundleUrl = JsonUtil.hasNonNull(adMarkup, "postBundle") ? adMarkup.get("postBundle").getAsString() : "";
                    this.templateSettings = new HashMap();
                    this.templateUrl = "";
                    this.templateId = "";
                    this.templateType = "";
                    break;
                case "vungle_mraid":
                    this.adType = 1;
                    this.postrollBundleUrl = "";
                    if (JsonUtil.hasNonNull(adMarkup, "templateSettings")) {
                        this.templateSettings = new HashMap();
                        JsonObject templateJson = adMarkup.getAsJsonObject("templateSettings");
                        if (JsonUtil.hasNonNull(templateJson, "normal_replacements")) {
                            JsonObject normalReplacements = templateJson.getAsJsonObject("normal_replacements");
                            for (Map.Entry<String, JsonElement> element : normalReplacements.entrySet()) {
                                this.templateSettings.put(element.getKey(), element.getValue().getAsString());
                            }
                        }
                        if (JsonUtil.hasNonNull(templateJson, "cacheable_replacements")) {
                            JsonObject cacheable = templateJson.getAsJsonObject("cacheable_replacements");
                            for (Map.Entry<String, JsonElement> element2 : cacheable.entrySet()) {
                                if (JsonUtil.hasNonNull(element2.getValue(), "url")) {
                                    this.templateSettings.put(element2.getKey(), element2.getValue().getAsJsonObject().get("url").getAsString());
                                }
                            }
                        }
                        if (JsonUtil.hasNonNull(adMarkup, "templateId")) {
                            this.templateId = adMarkup.get("templateId").getAsString();
                            if (JsonUtil.hasNonNull(adMarkup, "template_type")) {
                                this.templateType = adMarkup.get("template_type").getAsString();
                                if (JsonUtil.hasNonNull(adMarkup, "templateURL")) {
                                    this.templateUrl = adMarkup.get("templateURL").getAsString();
                                } else {
                                    throw new IllegalArgumentException("Template URL missing!");
                                }
                            } else {
                                throw new IllegalArgumentException("Template Type missing!");
                            }
                        } else {
                            throw new IllegalArgumentException("Missing templateID!");
                        }
                        break;
                    } else {
                        throw new IllegalArgumentException("Missing template adConfig!");
                    }
                    break;
                default:
                    throw new IllegalArgumentException("Unknown Ad Type " + adTypeRaw + "! Please add this ad type");
            }
            if (JsonUtil.hasNonNull(adMarkup, "id")) {
                this.identifier = adMarkup.get("id").getAsString();
                if (JsonUtil.hasNonNull(adMarkup, MTGInterstitialActivity.INTENT_CAMAPIGN)) {
                    this.campaign = adMarkup.get(MTGInterstitialActivity.INTENT_CAMAPIGN).getAsString();
                    if (JsonUtil.hasNonNull(adMarkup, "app_id")) {
                        this.appID = adMarkup.get("app_id").getAsString();
                        if (JsonUtil.hasNonNull(adMarkup, "expiry") && !adMarkup.get("expiry").isJsonNull()) {
                            long expire = adMarkup.get("expiry").getAsLong();
                            if (expire > 0) {
                                this.expireTime = expire;
                            } else {
                                this.expireTime = System.currentTimeMillis() / 1000;
                            }
                        } else {
                            this.expireTime = System.currentTimeMillis() / 1000;
                        }
                        if (JsonUtil.hasNonNull(adMarkup, "tpat")) {
                            JsonObject tpat = adMarkup.getAsJsonObject("tpat");
                            this.checkpoints = new ArrayList<>(5);
                            switch (this.adType) {
                                case 0:
                                    if (tpat.has(CampaignEx.JSON_NATIVE_VIDEO_PLAY_PERCENTAGE)) {
                                        JsonArray checkpointData = tpat.getAsJsonArray(CampaignEx.JSON_NATIVE_VIDEO_PLAY_PERCENTAGE);
                                        for (int x = 0; x < checkpointData.size(); x++) {
                                            this.checkpoints.add(new Checkpoint(checkpointData.get(x).getAsJsonObject()));
                                        }
                                        Collections.sort(this.checkpoints);
                                    }
                                    break;
                                case 1:
                                    for (int x2 = 0; x2 < 5; x2++) {
                                        int percent = x2 * 25;
                                        String checkpoint = String.format(Locale.ENGLISH, "checkpoint.%d", Integer.valueOf(percent));
                                        Checkpoint cpoint = null;
                                        if (tpat.has(checkpoint)) {
                                            cpoint = new Checkpoint(tpat.getAsJsonArray(checkpoint), (byte) percent);
                                        }
                                        this.checkpoints.add(x2, cpoint);
                                    }
                                    break;
                                default:
                                    throw new IllegalArgumentException("Unknown Ad Type!");
                            }
                            if (tpat.has(BrandSafetyEvent.e)) {
                                JsonArray clickUrlsJon = tpat.getAsJsonArray(BrandSafetyEvent.e);
                                this.clickUrls = new String[clickUrlsJon.size()];
                                int x3 = 0;
                                Iterator<JsonElement> it = clickUrlsJon.iterator();
                                while (it.hasNext()) {
                                    this.clickUrls[x3] = it.next().getAsString();
                                    x3++;
                                }
                            } else {
                                this.clickUrls = new String[0];
                            }
                            if (tpat.has("moat")) {
                                JsonObject moatObject = tpat.getAsJsonObject("moat");
                                this.enableMoat = moatObject.get("is_enabled").getAsBoolean();
                                this.moatExtraVast = moatObject.get("extra_vast").getAsString();
                            } else {
                                this.enableMoat = false;
                                this.moatExtraVast = "";
                            }
                            switch (this.adType) {
                                case 0:
                                    muteKey = "mute";
                                    unmuteKey = "unmute";
                                    closeKey = "video_close";
                                    clickKey = "postroll_click";
                                    viewKey = "postroll_view";
                                    break;
                                case 1:
                                    muteKey = "video.mute";
                                    unmuteKey = "video.unmute";
                                    closeKey = "video.close";
                                    clickKey = "postroll.click";
                                    viewKey = "postroll.view";
                                    break;
                                default:
                                    throw new IllegalArgumentException("Unknown AdType!");
                            }
                            if (JsonUtil.hasNonNull(tpat, muteKey)) {
                                JsonArray urls = tpat.getAsJsonArray(muteKey);
                                this.muteUrls = new String[urls.size()];
                                for (int x4 = 0; x4 < urls.size(); x4++) {
                                    if (urls.get(x4) == null || "null".equalsIgnoreCase(urls.get(x4).toString())) {
                                        this.muteUrls[x4] = "";
                                    } else {
                                        this.muteUrls[x4] = urls.get(x4).getAsString();
                                    }
                                }
                            } else {
                                this.muteUrls = new String[0];
                            }
                            if (JsonUtil.hasNonNull(tpat, unmuteKey)) {
                                JsonArray urls2 = tpat.getAsJsonArray(unmuteKey);
                                this.unmuteUrls = new String[urls2.size()];
                                for (int x5 = 0; x5 < urls2.size(); x5++) {
                                    if (urls2.get(x5) == null || "null".equalsIgnoreCase(urls2.get(x5).toString())) {
                                        this.unmuteUrls[x5] = "";
                                    } else {
                                        this.unmuteUrls[x5] = urls2.get(x5).getAsString();
                                    }
                                }
                            } else {
                                this.unmuteUrls = new String[0];
                            }
                            if (JsonUtil.hasNonNull(tpat, closeKey)) {
                                JsonArray urls3 = tpat.getAsJsonArray(closeKey);
                                this.closeUrls = new String[urls3.size()];
                                for (int x6 = 0; x6 < urls3.size(); x6++) {
                                    if (urls3.get(x6) == null || "null".equalsIgnoreCase(urls3.get(x6).toString())) {
                                        this.closeUrls[x6] = "";
                                    } else {
                                        this.closeUrls[x6] = urls3.get(x6).getAsString();
                                    }
                                }
                            } else {
                                this.closeUrls = new String[0];
                            }
                            if (JsonUtil.hasNonNull(tpat, clickKey)) {
                                JsonArray urls4 = tpat.getAsJsonArray(clickKey);
                                this.postRollClickUrls = new String[urls4.size()];
                                for (int x7 = 0; x7 < urls4.size(); x7++) {
                                    if (urls4.get(x7) == null || "null".equalsIgnoreCase(urls4.get(x7).toString())) {
                                        this.postRollClickUrls[x7] = "";
                                    } else {
                                        this.postRollClickUrls[x7] = urls4.get(x7).getAsString();
                                    }
                                }
                            } else {
                                this.postRollClickUrls = new String[0];
                            }
                            if (JsonUtil.hasNonNull(tpat, viewKey)) {
                                JsonArray urls5 = tpat.getAsJsonArray(viewKey);
                                this.postRollViewUrls = new String[urls5.size()];
                                for (int x8 = 0; x8 < urls5.size(); x8++) {
                                    if (urls5.get(x8) == null || "null".equalsIgnoreCase(urls5.get(x8).toString())) {
                                        this.postRollViewUrls[x8] = "";
                                    } else {
                                        this.postRollViewUrls[x8] = urls5.get(x8).getAsString();
                                    }
                                }
                            } else {
                                this.postRollViewUrls = new String[0];
                            }
                        } else {
                            this.checkpoints = new ArrayList<>();
                            this.muteUrls = new String[0];
                            this.closeUrls = new String[0];
                            this.unmuteUrls = new String[0];
                            this.postRollViewUrls = new String[0];
                            this.postRollClickUrls = new String[0];
                            this.clickUrls = new String[0];
                            this.enableMoat = false;
                            this.moatExtraVast = "";
                        }
                        if (adMarkup.has("delay")) {
                            this.delay = adMarkup.get("delay").getAsInt();
                        } else {
                            this.delay = 0;
                        }
                        if (adMarkup.has("showClose")) {
                            this.showCloseDelay = adMarkup.get("showClose").getAsInt();
                        } else {
                            this.showCloseDelay = 0;
                        }
                        if (adMarkup.has("showCloseIncentivized")) {
                            this.showCloseIncentivized = adMarkup.get("showCloseIncentivized").getAsInt();
                        } else {
                            this.showCloseIncentivized = 0;
                        }
                        if (adMarkup.has("countdown")) {
                            this.countdown = adMarkup.get("countdown").getAsInt();
                        } else {
                            this.countdown = 0;
                        }
                        if (JsonUtil.hasNonNull(adMarkup, "url")) {
                            this.videoUrl = adMarkup.get("url").getAsString();
                            if (adMarkup.has(TJAdUnitConstants.String.VIDEO_WIDTH)) {
                                this.videoWidth = adMarkup.get(TJAdUnitConstants.String.VIDEO_WIDTH).getAsInt();
                                if (adMarkup.has(TJAdUnitConstants.String.VIDEO_HEIGHT)) {
                                    this.videoHeight = adMarkup.get(TJAdUnitConstants.String.VIDEO_HEIGHT).getAsInt();
                                    if (adMarkup.has("md5")) {
                                        this.md5 = adMarkup.get("md5").getAsString();
                                    } else {
                                        this.md5 = "";
                                    }
                                    if (adMarkup.has("cta_overlay")) {
                                        JsonObject cta = adMarkup.getAsJsonObject("cta_overlay");
                                        if (cta.has("enabled")) {
                                            this.ctaOverlayEnabled = cta.get("enabled").getAsBoolean();
                                        } else {
                                            this.ctaOverlayEnabled = false;
                                        }
                                        if (cta.has("show_onclick")) {
                                            this.ctaShowOnClick = cta.get("show_onclick").getAsBoolean();
                                        } else {
                                            this.ctaShowOnClick = false;
                                        }
                                        if (cta.has("time_enabled")) {
                                            this.ctaTimeEnabled = cta.get("time_enabled").getAsInt();
                                        } else {
                                            this.ctaTimeEnabled = -1;
                                        }
                                        if (cta.has("click_area")) {
                                            this.ctaClickArea = cta.get("click_area").getAsInt();
                                        } else {
                                            this.ctaClickArea = -1;
                                        }
                                        if (cta.has("time_show")) {
                                            this.ctaTimeShow = cta.get("time_show").getAsInt();
                                        } else {
                                            this.ctaTimeShow = -1;
                                        }
                                    } else {
                                        this.ctaOverlayEnabled = false;
                                        this.ctaClickArea = -1;
                                        this.ctaTimeEnabled = -1;
                                        this.ctaTimeShow = -1;
                                        this.ctaShowOnClick = false;
                                    }
                                    this.ctaDestinationUrl = JsonUtil.hasNonNull(adMarkup, "callToActionDest") ? adMarkup.get("callToActionDest").getAsString() : null;
                                    this.ctaUrl = JsonUtil.hasNonNull(adMarkup, "callToActionUrl") ? adMarkup.get("callToActionUrl").getAsString() : null;
                                    if (adMarkup.has("retryCount")) {
                                        this.retryCount = adMarkup.get("retryCount").getAsInt();
                                    } else {
                                        this.retryCount = 1;
                                    }
                                    if (adMarkup.has("ad_token")) {
                                        this.adToken = adMarkup.get("ad_token").getAsString();
                                        if (adMarkup.has("video_object_id")) {
                                            this.videoIdentifier = adMarkup.get("video_object_id").getAsString();
                                        } else {
                                            this.videoIdentifier = "";
                                        }
                                        if (adMarkup.has("requires_sideloading")) {
                                            this.requiresNonMarketInstall = adMarkup.get("requires_sideloading").getAsBoolean();
                                        } else {
                                            this.requiresNonMarketInstall = false;
                                        }
                                        if (adMarkup.has("ad_market_id")) {
                                            this.adMarketId = adMarkup.get("ad_market_id").getAsString();
                                        } else {
                                            this.adMarketId = "";
                                        }
                                        if (adMarkup.has("bid_token")) {
                                            this.bidToken = adMarkup.get("bid_token").getAsString();
                                        } else {
                                            this.bidToken = "";
                                        }
                                        this.adConfig = new AdConfig();
                                        return;
                                    }
                                    throw new IllegalArgumentException("AdToken missing!");
                                }
                                throw new IllegalArgumentException("Missing video height!");
                            }
                            throw new IllegalArgumentException("Missing video width!");
                        }
                        throw new IllegalArgumentException("Missing video URL!");
                    }
                    throw new IllegalArgumentException("Missing app Id, cannot process advertisement!");
                }
                throw new IllegalArgumentException("Missing campaign information, cannot process advertisement!");
            }
            throw new IllegalArgumentException("Missing identifier, cannot process advertisement!");
        }
        throw new IllegalArgumentException("Advertisement did not contain an adType!");
    }

    @AdType
    public int getAdType() {
        return this.adType;
    }

    public List<Checkpoint> getCheckpoints() {
        return this.checkpoints;
    }

    public void configure(AdConfig settings) {
        if (settings == null) {
            this.adConfig = new AdConfig();
        } else {
            this.adConfig = settings;
        }
    }

    public AdConfig getAdConfig() {
        return this.adConfig;
    }

    @Orientation
    public int getOrientation() {
        return this.videoWidth > this.videoHeight ? 1 : 0;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof Advertisement)) {
            return false;
        }
        Advertisement wrap = (Advertisement) obj;
        if (getId() != null && wrap.getId() != null && wrap.getId().equals(getId()) && wrap.adType == this.adType && wrap.expireTime == this.expireTime && wrap.delay == this.delay && wrap.showCloseDelay == this.showCloseDelay && wrap.showCloseIncentivized == this.showCloseIncentivized && wrap.countdown == this.countdown && wrap.videoWidth == this.videoWidth && wrap.videoHeight == this.videoHeight && wrap.ctaOverlayEnabled == this.ctaOverlayEnabled && wrap.ctaShowOnClick == this.ctaShowOnClick && wrap.ctaTimeEnabled == this.ctaTimeEnabled && wrap.ctaTimeShow == this.ctaTimeShow && wrap.ctaClickArea == this.ctaClickArea && wrap.retryCount == this.retryCount && wrap.enableMoat == this.enableMoat && wrap.requiresNonMarketInstall == this.requiresNonMarketInstall && wrap.identifier.equals(this.identifier) && wrap.campaign.equals(this.campaign) && wrap.videoUrl.equals(this.videoUrl) && wrap.md5.equals(this.md5) && wrap.postrollBundleUrl.equals(this.postrollBundleUrl) && wrap.ctaDestinationUrl.equals(this.ctaDestinationUrl) && wrap.ctaUrl.equals(this.ctaUrl) && wrap.adToken.equals(this.adToken) && wrap.videoIdentifier.equals(this.videoIdentifier) && wrap.moatExtraVast.equals(this.moatExtraVast) && wrap.state == this.state && wrap.muteUrls.length == this.muteUrls.length) {
            for (int x = 0; x < this.muteUrls.length; x++) {
                if (!wrap.muteUrls[x].equals(this.muteUrls[x])) {
                    return false;
                }
            }
            if (wrap.unmuteUrls.length != this.unmuteUrls.length) {
                return false;
            }
            for (int x2 = 0; x2 < this.unmuteUrls.length; x2++) {
                if (!wrap.unmuteUrls[x2].equals(this.unmuteUrls[x2])) {
                    return false;
                }
            }
            if (wrap.closeUrls.length != this.closeUrls.length) {
                return false;
            }
            for (int x3 = 0; x3 < this.closeUrls.length; x3++) {
                if (!wrap.closeUrls[x3].equals(this.closeUrls[x3])) {
                    return false;
                }
            }
            if (wrap.postRollClickUrls.length != this.postRollClickUrls.length) {
                return false;
            }
            for (int x4 = 0; x4 < this.postRollClickUrls.length; x4++) {
                if (!wrap.postRollClickUrls[x4].equals(this.postRollClickUrls[x4])) {
                    return false;
                }
            }
            if (wrap.postRollViewUrls.length != this.postRollViewUrls.length) {
                return false;
            }
            for (int x5 = 0; x5 < this.postRollViewUrls.length; x5++) {
                if (!wrap.postRollViewUrls[x5].equals(this.postRollViewUrls[x5])) {
                    return false;
                }
            }
            if (wrap.checkpoints.size() != this.checkpoints.size()) {
                return false;
            }
            for (int x6 = 0; x6 < this.checkpoints.size(); x6++) {
                if (!wrap.checkpoints.get(x6).equals(this.checkpoints.get(x6))) {
                    return false;
                }
            }
            return wrap.adMarketId.equals(this.adMarketId) && wrap.bidToken.equals(this.bidToken);
        }
        return false;
    }

    public int hashCode() {
        return super.hashCode();
    }

    @Override // com.vungle.warren.persistence.Memorable
    public byte[] toByteArray() {
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        try {
            out.write(MemoryUtils.toBytes(this.adType));
            out.write(MemoryUtils.toBytes(this.expireTime));
            out.write(MemoryUtils.toBytes(this.delay));
            out.write(MemoryUtils.toBytes(this.showCloseDelay));
            out.write(MemoryUtils.toBytes(this.showCloseIncentivized));
            out.write(MemoryUtils.toBytes(this.countdown));
            out.write(MemoryUtils.toBytes(this.videoWidth));
            out.write(MemoryUtils.toBytes(this.videoHeight));
            out.write(this.ctaOverlayEnabled ? 1 : 0);
            out.write(this.ctaShowOnClick ? 1 : 0);
            out.write(MemoryUtils.toBytes(this.ctaTimeEnabled));
            out.write(MemoryUtils.toBytes(this.ctaTimeShow));
            out.write(MemoryUtils.toBytes(this.ctaClickArea));
            out.write(MemoryUtils.toBytes(this.retryCount));
            out.write(this.enableMoat ? 1 : 0);
            out.write(this.requiresNonMarketInstall ? 1 : 0);
            out.write(MemoryUtils.toBytes(this.adConfig.getSettings()));
            out.write(MemoryUtils.toBytes(this.adConfig.getFlexViewCloseTime()));
            out.write(MemoryUtils.toBytes(this.adConfig.getOrdinal()));
            MemoryUtils.writeString(this.identifier, out);
            MemoryUtils.writeString(this.appID, out);
            MemoryUtils.writeString(this.campaign, out);
            MemoryUtils.writeString(this.videoUrl, out);
            MemoryUtils.writeString(this.md5, out);
            MemoryUtils.writeString(this.postrollBundleUrl, out);
            MemoryUtils.writeString(this.ctaDestinationUrl, out);
            MemoryUtils.writeString(this.ctaUrl, out);
            MemoryUtils.writeString(this.adToken, out);
            MemoryUtils.writeString(this.videoIdentifier, out);
            MemoryUtils.writeStringArray(this.muteUrls, out);
            MemoryUtils.writeStringArray(this.unmuteUrls, out);
            MemoryUtils.writeStringArray(this.closeUrls, out);
            MemoryUtils.writeStringArray(this.postRollClickUrls, out);
            MemoryUtils.writeStringArray(this.postRollViewUrls, out);
            MemoryUtils.writeStringArray(this.clickUrls, out);
            MemoryUtils.writeString(this.templateUrl, out);
            MemoryUtils.writeString(this.templateId, out);
            MemoryUtils.writeString(this.templateType, out);
            MemoryUtils.writeString(this.moatExtraVast, out);
            MemoryUtils.writeString(this.adMarketId, out);
            MemoryUtils.writeString(this.bidToken, out);
            int checkpointCount = this.checkpoints.size();
            out.write(MemoryUtils.toBytes(checkpointCount));
            for (Checkpoint point : this.checkpoints) {
                MemoryUtils.writeMemorable(point, out);
            }
            MemoryUtils.writeStringMap(this.templateSettings, out);
            out.write(MemoryUtils.toBytes(this.state));
            return out.toByteArray();
        } catch (IOException e) {
            Log.e("Advertisement.java", "Failed to write " + this + " to a byte array");
            return new byte[0];
        }
    }

    public String[] getTpatUrls(@NonNull String event) {
        switch (this.adType) {
            case 0:
                switch (event) {
                    case "postroll_view":
                        return this.postRollViewUrls;
                    case "postroll_click":
                        return this.postRollClickUrls;
                    case "mute":
                        return this.muteUrls;
                    case "unmute":
                        return this.unmuteUrls;
                    case "video_close":
                        return this.closeUrls;
                    case "click_url":
                        return this.clickUrls;
                    default:
                        throw new IllegalArgumentException("Unknown TPAT Event " + event);
                }
            case 1:
                if (event.startsWith("checkpoint")) {
                    String[] strArr = new String[0];
                    int percent = Integer.parseInt(event.split("\\.")[1]);
                    Checkpoint cpoint = this.checkpoints.get(percent / 25);
                    if (cpoint != null) {
                        String[] ret = cpoint.getUrls();
                        return ret;
                    }
                    return strArr;
                }
                switch (event) {
                    case "video.close":
                        return this.closeUrls;
                    case "postroll.view":
                        return this.postRollViewUrls;
                    case "postroll.click":
                        return this.postRollClickUrls;
                    case "clickUrl":
                        return this.clickUrls;
                    case "video.mute":
                        return this.muteUrls;
                    case "video.unmute":
                        return this.unmuteUrls;
                    default:
                        throw new IllegalArgumentException("Unknown TPAT Event " + event);
                }
            default:
                throw new IllegalStateException("Unknown Advertisement Type!");
        }
    }

    @Override // com.vungle.warren.persistence.Memorable
    @NonNull
    public String getId() {
        return this.identifier == null ? "" : this.identifier;
    }

    public String getAdToken() {
        return this.adToken;
    }

    public String getAppID() {
        return this.appID;
    }

    String getUrl() {
        return this.videoUrl;
    }

    public String getCampaign() {
        return this.campaign;
    }

    String getTemplateId() {
        return this.templateId;
    }

    public String getTemplateType() {
        return this.templateType;
    }

    public int getShowCloseDelay(boolean incentivized) {
        return incentivized ? this.showCloseIncentivized * 1000 : this.showCloseDelay * 1000;
    }

    public boolean getMoatEnabled() {
        return this.enableMoat;
    }

    public String getMoatVastExtra() {
        return this.moatExtraVast;
    }

    public long getExpireTime() {
        return this.expireTime * 1000;
    }

    public JsonObject getMRAIDArgs() {
        if (this.templateSettings == null) {
            throw new IllegalArgumentException("Advertisment does not have MRAID Arguments!");
        }
        JsonObject ret = new JsonObject();
        for (Map.Entry<String, String> entry : this.templateSettings.entrySet()) {
            ret.addProperty(entry.getKey(), entry.getValue());
        }
        return ret;
    }

    @Nullable
    public String getCTAURL(boolean tpat) {
        switch (this.adType) {
            case 0:
                return tpat ? this.ctaUrl : this.ctaDestinationUrl;
            case 1:
                return this.ctaUrl;
            default:
                throw new IllegalArgumentException("Unknown AdType " + this.adType);
        }
    }

    public boolean hasPostroll() {
        return !TextUtils.isEmpty(this.postrollBundleUrl);
    }

    public Map<String, String> getDownloadableUrls() {
        HashMap<String, String> ret = new HashMap<>();
        switch (this.adType) {
            case 0:
                ret.put("video", this.videoUrl);
                if (!TextUtils.isEmpty(this.postrollBundleUrl)) {
                    ret.put("postroll", this.postrollBundleUrl);
                }
                return ret;
            case 1:
                ret.put("template", this.templateUrl);
                if (this.templateSettings.containsKey("MAIN_VIDEO")) {
                    ret.put("video", this.templateSettings.get("MAIN_VIDEO"));
                }
                if (this.templateSettings.containsKey("APP_ICON")) {
                    ret.put(KEY_APP_ICON, this.templateSettings.get("APP_ICON"));
                }
                if (this.templateSettings.containsKey("POWERED_BY_VUNGLE")) {
                    ret.put(KEY_POWERED_BY_VUNGLE, this.templateSettings.get("POWERED_BY_VUNGLE"));
                }
                return ret;
            default:
                throw new IllegalStateException("Advertisement created without adType!");
        }
    }

    public void setMraidAssetDir(File dir) {
        File video = new File(dir, "video");
        if (VungleFilesBridge.fileExists(video)) {
            this.templateSettings.put("MAIN_VIDEO", "file://" + VungleFilesBridge.fileGetPath(video));
        }
        File icon = new File(dir, KEY_APP_ICON);
        if (VungleFilesBridge.fileExists(icon)) {
            this.templateSettings.put("APP_ICON", "file://" + VungleFilesBridge.fileGetPath(icon));
        }
        File vungle = new File(dir, KEY_POWERED_BY_VUNGLE);
        if (VungleFilesBridge.fileExists(vungle)) {
            this.templateSettings.put("POWERED_BY_VUNGLE", "file://" + VungleFilesBridge.fileGetPath(vungle));
        }
    }

    public void setState(@State int state) {
        this.state = state;
    }

    @State
    public int getState() {
        return this.state;
    }

    public String getAdMarketId() {
        return this.adMarketId;
    }

    public String getBidToken() {
        return this.bidToken;
    }

    public static class Checkpoint implements Comparable<Checkpoint>, Memorable {
        private final byte percentage;
        private final String[] urls;

        public Checkpoint(byte[] array) {
            ByteBuffer buffy = ByteBuffer.wrap(array);
            this.percentage = buffy.get();
            this.urls = MemoryUtils.extractStringArray(buffy);
        }

        public Checkpoint(JsonObject json) throws IllegalArgumentException {
            if (json.has("checkpoint")) {
                this.percentage = (byte) (json.get("checkpoint").getAsFloat() * 100.0f);
                if (JsonUtil.hasNonNull(json, Constants.VIDEO_TRACKING_URLS_KEY)) {
                    JsonArray urlsArray = json.getAsJsonArray(Constants.VIDEO_TRACKING_URLS_KEY);
                    this.urls = new String[urlsArray.size()];
                    for (int x = 0; x < urlsArray.size(); x++) {
                        if (urlsArray.get(x) == null || "null".equalsIgnoreCase(urlsArray.get(x).toString())) {
                            this.urls[x] = "";
                        } else {
                            this.urls[x] = urlsArray.get(x).getAsString();
                        }
                    }
                    return;
                }
                throw new IllegalArgumentException("Checkpoint missing reporting URL!");
            }
            throw new IllegalArgumentException("Checkpoint missing percentage!");
        }

        public Checkpoint(JsonArray urlsArray, byte percentage) {
            if (urlsArray.size() == 0) {
                throw new IllegalArgumentException("Empty URLS!");
            }
            this.urls = new String[urlsArray.size()];
            for (int x = 0; x < urlsArray.size(); x++) {
                this.urls[x] = urlsArray.get(x).getAsString();
            }
            this.percentage = percentage;
        }

        public String[] getUrls() {
            return this.urls;
        }

        public byte getPercentage() {
            return this.percentage;
        }

        @Override // java.lang.Comparable
        public int compareTo(@NonNull Checkpoint o) {
            return Float.compare(this.percentage, o.percentage);
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof Checkpoint)) {
                return false;
            }
            Checkpoint wrap = (Checkpoint) obj;
            if (wrap.percentage != this.percentage || wrap.urls.length != this.urls.length) {
                return false;
            }
            for (int x = 0; x < this.urls.length; x++) {
                if (!wrap.urls[x].equals(this.urls[x])) {
                    return false;
                }
            }
            return true;
        }

        public int hashCode() {
            return super.hashCode();
        }

        @Override // com.vungle.warren.persistence.Memorable
        public byte[] toByteArray() {
            ByteArrayOutputStream out = new ByteArrayOutputStream();
            try {
                out.write(this.percentage);
                MemoryUtils.writeStringArray(this.urls, out);
                return out.toByteArray();
            } catch (IOException e) {
                Log.e("Advertisement.java", "Failed to write " + this + " to a byte array");
                return new byte[0];
            }
        }

        @Override // com.vungle.warren.persistence.Memorable
        @NonNull
        public String getId() {
            return "checkpoint";
        }
    }

    public Advertisement copy() {
        try {
            return (Advertisement) clone();
        } catch (CloneNotSupportedException e) {
            Log.e(TAG, Log.getStackTraceString(e));
            return null;
        }
    }

    public String toString() {
        return "Advertisement{adType=" + this.adType + ", identifier='" + this.identifier + "', appID='" + this.appID + "', expireTime=" + this.expireTime + ", checkpoints=" + this.checkpoints + ", muteUrls=" + Arrays.toString(this.muteUrls) + ", unmuteUrls=" + Arrays.toString(this.unmuteUrls) + ", closeUrls=" + Arrays.toString(this.closeUrls) + ", postRollClickUrls=" + Arrays.toString(this.postRollClickUrls) + ", postRollViewUrls=" + Arrays.toString(this.postRollViewUrls) + ", clickUrls=" + Arrays.toString(this.clickUrls) + ", delay=" + this.delay + ", campaign='" + this.campaign + "', showCloseDelay=" + this.showCloseDelay + ", showCloseIncentivized=" + this.showCloseIncentivized + ", countdown=" + this.countdown + ", videoUrl='" + this.videoUrl + "', videoWidth=" + this.videoWidth + ", videoHeight=" + this.videoHeight + ", md5='" + this.md5 + "', postrollBundleUrl='" + this.postrollBundleUrl + "', ctaOverlayEnabled=" + this.ctaOverlayEnabled + ", ctaShowOnClick=" + this.ctaShowOnClick + ", ctaTimeEnabled=" + this.ctaTimeEnabled + ", ctaTimeShow=" + this.ctaTimeShow + ", ctaClickArea=" + this.ctaClickArea + ", ctaDestinationUrl='" + this.ctaDestinationUrl + "', ctaUrl='" + this.ctaUrl + "', adConfig=" + this.adConfig + ", retryCount=" + this.retryCount + ", adToken='" + this.adToken + "', videoIdentifier='" + this.videoIdentifier + "', templateUrl='" + this.templateUrl + "', templateSettings=" + this.templateSettings + ", templateId='" + this.templateId + "', templateType='" + this.templateType + "', enableMoat=" + this.enableMoat + ", moatExtraVast='" + this.moatExtraVast + "', requiresNonMarketInstall=" + this.requiresNonMarketInstall + ", adMarketId='" + this.adMarketId + "', bidToken='" + this.bidToken + "', state=" + this.state + '}';
    }
}
