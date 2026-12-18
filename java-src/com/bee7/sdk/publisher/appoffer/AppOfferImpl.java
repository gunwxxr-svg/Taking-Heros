package com.bee7.sdk.publisher.appoffer;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import com.bee7.sdk.common.util.IconDrawableHelper;
import com.bee7.sdk.common.util.SharedPreferencesHelper;
import com.bee7.sdk.common.util.SharedPreferencesHistoryHelper;
import com.bee7.sdk.common.util.Utils;
import com.bee7.sdk.publisher.FrequencyCappingConfiguration;
import com.bee7.sdk.publisher.PublisherConfiguration;
import com.ironsource.sdk.constants.Constants;
import com.my.target.aa;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.analytics.brandsafety.creatives.b.c;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.Bee7FilesBridge;
import com.safedk.android.internal.partials.Bee7ThreadBridge;
import com.safedk.android.utils.Logger;
import java.io.File;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public final class AppOfferImpl implements AppOfferV2 {
    private static final String CACHE_LOCAL_DIR = ".Bee7PublisherImgCache";
    private static final String DEFAULT_DRAWABLE_ICON_URL_120 = "https://storage.googleapis.com/bee7/gamewall.default.icon/icon120.png";
    private static final String DEFAULT_DRAWABLE_ICON_URL_120_FALLBACK = "http://stg-proxy.bee7.com/bee7/gamewall.default.icon/icon120.png";
    private static final String DEFAULT_DRAWABLE_ICON_URL_240 = "https://storage.googleapis.com/bee7/gamewall.default.icon/icon240.png";
    private static final String DEFAULT_DRAWABLE_ICON_URL_240_FALLBACK = "http://stg-proxy.bee7.com/bee7/gamewall.default.icon/icon240.png";
    private double adjScore;
    private long campaignId;
    private long clickExpirationTime;
    private PublisherConfiguration.Advertiser configuration;
    private String creativeUrl;
    private String description;
    private AppOfferV2.FlagType flag;
    private List<Double> freqCapProbImp;
    private boolean hidden;
    private AppOfferV2.IconEffectType iconEffect;
    private String id;
    private int impCnt;
    private double impProb;
    private Map<String, String> l10nDescriptions;
    private Map<String, String> l10nNames;
    private Map<String, String> l10nShortNames;
    private String name;
    private FrequencyCappingConfiguration.OfferType offerType;
    private int orPriority;
    private int priority;
    private double score;
    private String shortName;
    private boolean showAdLabel;
    private boolean showGameWallTitle;
    private boolean showUserRatings;
    private boolean showVideoButton;
    private Map<String, URL> sizeDefaultIconUrls = new HashMap();
    private Map<String, URL> sizeIconUrls;
    private AppOffer.State state;
    private double userRatings;
    private int videoReward;
    private String videoUrl;

    AppOfferImpl(String id, long campaignId, String name, Map<String, String> l10nNames, String shortName, Map<String, String> l10nShortNames, String description, Map<String, String> l10nDescriptions, Map<String, URL> sizeIconUrls, int priority, AppOffer.State state, boolean showGWTitle, long clickExpirationTime, boolean showVideoButton, String videoUrl, String creativeUrl, int videoReward, boolean showUserRatings, double userRatings, boolean hidden, PublisherConfiguration.Advertiser configuration, Context context) {
        this.id = id;
        this.campaignId = campaignId;
        this.name = name;
        this.l10nNames = l10nNames;
        this.shortName = shortName;
        this.l10nShortNames = l10nShortNames;
        this.description = description;
        this.l10nDescriptions = l10nDescriptions;
        this.sizeIconUrls = sizeIconUrls;
        this.priority = priority;
        this.orPriority = priority;
        this.state = state;
        this.showGameWallTitle = showGWTitle;
        this.clickExpirationTime = clickExpirationTime;
        this.showVideoButton = showVideoButton;
        this.videoUrl = videoUrl;
        this.creativeUrl = creativeUrl;
        this.videoReward = videoReward;
        this.showUserRatings = showUserRatings;
        this.hidden = hidden;
        this.userRatings = userRatings;
        try {
            if (SharedPreferencesHelper.isHttpFallbackUrlEnabled(context)) {
                this.sizeDefaultIconUrls.put("small", new URL(DEFAULT_DRAWABLE_ICON_URL_120_FALLBACK));
                this.sizeDefaultIconUrls.put("large", new URL(DEFAULT_DRAWABLE_ICON_URL_240_FALLBACK));
            } else {
                this.sizeDefaultIconUrls.put("small", new URL(DEFAULT_DRAWABLE_ICON_URL_120));
                this.sizeDefaultIconUrls.put("large", new URL(DEFAULT_DRAWABLE_ICON_URL_240));
            }
        } catch (MalformedURLException e) {
        }
        this.configuration = configuration;
        this.score = this.configuration != null ? this.configuration.getScore() : 1.0d;
        this.freqCapProbImp = this.configuration != null ? this.configuration.getFreqCapProbImp() : null;
        this.offerType = this.configuration != null ? this.configuration.getOfferType() : FrequencyCappingConfiguration.OfferType.REGULAR;
        this.impCnt = 0;
        this.impProb = 1.0d;
        ParseFlagTypeAndIconEffect();
    }

    boolean update(String name, Map<String, String> l10nNames, String shortName, Map<String, String> l10nShortNames, String description, Map<String, String> l10nDescriptions, Map<String, URL> sizeIconUrls, int priority, AppOffer.State state, boolean showGWTitle, long clickExpirationTime, boolean showVideoButton, String videoUrl, String creativeUrl, int videoReward, boolean showUserRatings, double userRatings, boolean hidden, PublisherConfiguration.Advertiser configuration) {
        boolean change = false;
        if (!this.name.equals(name)) {
            this.name = name;
            change = true;
        }
        if (this.l10nNames == null && l10nNames != null) {
            this.l10nNames = l10nNames;
            change = true;
        } else if (this.l10nNames != null && l10nNames == null) {
            this.l10nNames = l10nNames;
            change = true;
        } else if (this.l10nNames != null && l10nNames != null && !this.l10nNames.equals(l10nNames)) {
            this.l10nNames = l10nNames;
            change = true;
        }
        if (!this.shortName.equals(shortName)) {
            this.shortName = shortName;
            change = true;
        }
        if (this.l10nShortNames == null && l10nShortNames != null) {
            this.l10nShortNames = l10nShortNames;
            change = true;
        } else if (this.l10nShortNames != null && l10nShortNames == null) {
            this.l10nShortNames = l10nShortNames;
            change = true;
        } else if (this.l10nShortNames != null && l10nShortNames != null && !this.l10nShortNames.equals(l10nShortNames)) {
            this.l10nShortNames = l10nShortNames;
            change = true;
        }
        if (!this.description.equals(description)) {
            this.description = description;
            change = true;
        }
        if (this.l10nDescriptions == null && l10nDescriptions != null) {
            this.l10nDescriptions = l10nDescriptions;
            change = true;
        } else if (this.l10nDescriptions != null && l10nDescriptions == null) {
            this.l10nDescriptions = l10nDescriptions;
            change = true;
        } else if (this.l10nDescriptions != null && l10nDescriptions != null && !this.l10nDescriptions.equals(l10nDescriptions)) {
            this.l10nDescriptions = l10nDescriptions;
            change = true;
        }
        if (this.sizeIconUrls == null && sizeIconUrls != null) {
            this.sizeIconUrls = sizeIconUrls;
            change = true;
        } else if (this.sizeIconUrls != null && sizeIconUrls == null) {
            this.sizeIconUrls = sizeIconUrls;
            change = true;
        } else if (this.sizeIconUrls != null && sizeIconUrls != null && !this.sizeIconUrls.equals(sizeIconUrls)) {
            this.sizeIconUrls = sizeIconUrls;
            change = true;
        }
        if (this.orPriority != priority) {
            setPriority(priority);
            this.orPriority = priority;
            change = true;
        }
        if (update(state)) {
            change = true;
        }
        if (this.showGameWallTitle != showGWTitle) {
            this.showGameWallTitle = showGWTitle;
            change = true;
        }
        this.clickExpirationTime = clickExpirationTime;
        if (this.showVideoButton != showVideoButton) {
            this.showVideoButton = showVideoButton;
            change = true;
        }
        if (this.videoUrl == null || !this.videoUrl.equalsIgnoreCase(videoUrl)) {
            this.videoUrl = videoUrl;
            change = true;
        }
        if (this.creativeUrl == null || !this.creativeUrl.equalsIgnoreCase(creativeUrl)) {
            this.creativeUrl = creativeUrl;
            change = true;
        }
        if (this.videoReward != videoReward) {
            this.videoReward = videoReward;
            change = true;
        }
        if (this.showUserRatings != showUserRatings) {
            this.showUserRatings = showUserRatings;
            change = true;
        }
        if (this.userRatings != userRatings) {
            this.userRatings = userRatings;
            change = true;
        }
        if (this.hidden != hidden) {
            this.hidden = hidden;
            change = true;
        }
        this.configuration = configuration;
        this.score = this.configuration != null ? this.configuration.getScore() : 1.0d;
        this.freqCapProbImp = this.configuration != null ? this.configuration.getFreqCapProbImp() : null;
        this.offerType = this.configuration != null ? this.configuration.getOfferType() : FrequencyCappingConfiguration.OfferType.REGULAR;
        ParseFlagTypeAndIconEffect();
        return change;
    }

    @Override // com.bee7.sdk.publisher.appoffer.AppOfferV2
    public boolean update(AppOffer.State state) {
        if (getState() == state) {
            return false;
        }
        setState(state);
        return true;
    }

    public void updateScore(int impCnt, double impProb) {
        this.impCnt = impCnt;
        this.impProb = impProb;
        this.adjScore = this.score * impProb;
    }

    @Override // com.bee7.sdk.publisher.appoffer.AppOffer
    public boolean showUserRatings() {
        return this.userRatings > 0.0d;
    }

    @Override // com.bee7.sdk.publisher.appoffer.AppOffer
    public double getUserRating() {
        return this.userRatings;
    }

    @Override // com.bee7.sdk.publisher.appoffer.AppOffer
    public boolean getTestMode() {
        return false;
    }

    @Override // com.bee7.sdk.publisher.appoffer.AppOffer
    public String getId() {
        return this.id;
    }

    void setId(String id) {
        this.id = id;
    }

    @Override // com.bee7.sdk.publisher.appoffer.AppOffer
    public long getCampaignId() {
        return this.campaignId;
    }

    @Override // com.bee7.sdk.publisher.appoffer.AppOffer
    public String getLocalizedName() {
        String name;
        return (this.l10nNames == null || (name = this.l10nNames.get(Utils.getLanguageCode())) == null) ? this.name : name;
    }

    @Override // com.bee7.sdk.publisher.appoffer.AppOffer
    public String getLocalizedShortName() {
        String name;
        return (this.l10nShortNames == null || (name = this.l10nShortNames.get(Utils.getLanguageCode())) == null) ? this.shortName : name;
    }

    @Override // com.bee7.sdk.publisher.appoffer.AppOffer
    public String getLocalizedDescription() {
        String description;
        return (this.l10nDescriptions == null || (description = this.l10nDescriptions.get(Utils.getLanguageCode())) == null) ? this.description : description;
    }

    @Override // com.bee7.sdk.publisher.appoffer.AppOffer
    public URL getIconUrl(AppOffer.IconUrlSize size) {
        String sizeS;
        if (this.sizeIconUrls == null) {
            return null;
        }
        switch (AnonymousClass2.$SwitchMap$com$bee7$sdk$publisher$appoffer$AppOffer$IconUrlSize[size.ordinal()]) {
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

    /* JADX INFO: renamed from: com.bee7.sdk.publisher.appoffer.AppOfferImpl$2, reason: invalid class name */
    static /* synthetic */ class AnonymousClass2 {
        static final /* synthetic */ int[] $SwitchMap$com$bee7$sdk$publisher$appoffer$AppOffer$IconUrlSize = null;

        static {
            Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/sdk/publisher/appoffer/AppOfferImpl$2;-><clinit>()V");
            if (DexBridge.isSDKEnabled("com.bee7")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.bee7", "Lcom/bee7/sdk/publisher/appoffer/AppOfferImpl$2;-><clinit>()V");
                safedk_AppOfferImpl$2_clinit_8803bac121e83cb94bdde393e7d17b2b();
                startTimeStats.stopMeasure("Lcom/bee7/sdk/publisher/appoffer/AppOfferImpl$2;-><clinit>()V");
            }
        }

        static void safedk_AppOfferImpl$2_clinit_8803bac121e83cb94bdde393e7d17b2b() {
            $SwitchMap$com$bee7$sdk$publisher$appoffer$AppOffer$IconUrlSize = new int[AppOffer.IconUrlSize.values().length];
            try {
                $SwitchMap$com$bee7$sdk$publisher$appoffer$AppOffer$IconUrlSize[AppOffer.IconUrlSize.SMALL.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                $SwitchMap$com$bee7$sdk$publisher$appoffer$AppOffer$IconUrlSize[AppOffer.IconUrlSize.LARGE.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
        }
    }

    @Override // com.bee7.sdk.publisher.appoffer.AppOffer
    public int getPriority() {
        return this.priority;
    }

    @Override // com.bee7.sdk.publisher.appoffer.AppOffer
    public void setPriority(int priority) {
        this.priority = priority;
    }

    @Override // com.bee7.sdk.publisher.appoffer.AppOffer
    public double getScore() {
        return this.score;
    }

    @Override // com.bee7.sdk.publisher.appoffer.AppOffer
    public double getAdjScore() {
        return this.adjScore;
    }

    @Override // com.bee7.sdk.publisher.appoffer.AppOffer
    public int getImpCnt() {
        return this.impCnt;
    }

    @Override // com.bee7.sdk.publisher.appoffer.AppOffer
    public double getImpProb() {
        return this.impProb;
    }

    @Override // com.bee7.sdk.publisher.appoffer.AppOffer
    public FrequencyCappingConfiguration.OfferType getOfferType() {
        return this.offerType;
    }

    @Override // com.bee7.sdk.publisher.appoffer.AppOffer
    public double getFreqCapProbImpForIdx(int impCnt) {
        if (impCnt > 0 && this.freqCapProbImp != null && !this.freqCapProbImp.isEmpty()) {
            if (this.freqCapProbImp.size() >= impCnt) {
                return this.freqCapProbImp.get(impCnt - 1).doubleValue();
            }
            return this.freqCapProbImp.get(this.freqCapProbImp.size() - 1).doubleValue();
        }
        return 1.0d;
    }

    @Override // com.bee7.sdk.publisher.appoffer.AppOffer
    public AppOffer.State getState() {
        return this.state;
    }

    void setState(AppOffer.State state) {
        this.state = state;
    }

    @Override // com.bee7.sdk.publisher.appoffer.AppOffer
    public boolean isShowGameWallTitle() {
        return this.showGameWallTitle;
    }

    public long getClickExpirationTime() {
        return this.clickExpirationTime;
    }

    @Override // com.bee7.sdk.publisher.appoffer.AppOfferV2
    public boolean isValid(long currentTs) {
        if (this.sizeIconUrls == null || this.sizeIconUrls.isEmpty() || TextUtils.isEmpty(this.id) || TextUtils.isEmpty(this.name) || this.state == null) {
            return false;
        }
        return this.state == AppOffer.State.CONNECTED || this.clickExpirationTime <= 0 || this.clickExpirationTime > currentTs;
    }

    @Override // com.bee7.sdk.publisher.appoffer.AppOffer
    public JSONObject toJson() {
        JSONObject dataJ = new JSONObject();
        try {
            dataJ.put("id", getId());
            dataJ.put("campaignId", getCampaignId());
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
            dataJ.put("priority", getPriority());
            dataJ.put("state", getState());
            dataJ.put("showGameWallTitle", isShowGameWallTitle());
            dataJ.put("clickExpirationTime", getClickExpirationTime());
            dataJ.put("showVideoButton", this.showVideoButton);
            dataJ.put(c.d, this.videoUrl);
            dataJ.put("creativeUrl", this.creativeUrl);
            dataJ.put("videoReward", this.videoReward);
            dataJ.put("showUserRatings", this.showUserRatings);
            dataJ.put("userRatings", this.userRatings);
            dataJ.put(aa.e.bk, this.hidden);
            return dataJ;
        } catch (JSONException e) {
            throw new InternalError("Got impossible JSONException");
        }
    }

    @Override // com.bee7.sdk.publisher.appoffer.AppOffer
    public void getDefaultIconBitmap(Context context, AppOffer.IconUrlSize iconSize, AppOfferDefaultIconListener listener) {
        if (listener == null) {
            throw new RuntimeException("AppOfferDefaultIconListener should not be null");
        }
        if (this.sizeDefaultIconUrls == null || context == null) {
            listener.onDefaultIcon(null);
        } else {
            cacheIcons(context, iconSize, listener, this.sizeDefaultIconUrls);
        }
    }

    protected void cacheIcons(final Context context, final AppOffer.IconUrlSize iconSize, final AppOfferDefaultIconListener listener, final Map<String, URL> iconUrls) {
        if (iconUrls == null || context == null) {
            if (listener != null) {
                listener.onDefaultIcon(null);
            }
        } else {
            final Handler mainHandler = new Handler(context.getMainLooper());
            DisplayMetrics metrics = context.getResources().getDisplayMetrics();
            final int densityDpi = (int) (metrics.density * 160.0f);
            Bee7ThreadBridge.threadStart(new Thread(new Runnable() { // from class: com.bee7.sdk.publisher.appoffer.AppOfferImpl.1
                @Override // java.lang.Runnable
                public void run() throws Throwable {
                    String sizeS;
                    switch (AnonymousClass2.$SwitchMap$com$bee7$sdk$publisher$appoffer$AppOffer$IconUrlSize[iconSize.ordinal()]) {
                        case 1:
                            sizeS = "small";
                            break;
                        case 2:
                            sizeS = "large";
                            break;
                        default:
                            ((Activity) context).runOnUiThread(new Runnable() { // from class: com.bee7.sdk.publisher.appoffer.AppOfferImpl.1.1
                                @Override // java.lang.Runnable
                                public void run() {
                                    if (listener != null) {
                                        listener.onDefaultIcon(null);
                                    }
                                }
                            });
                            return;
                    }
                    URL iconUrl = (URL) iconUrls.get(sizeS);
                    if (iconUrl == null) {
                        ((Activity) context).runOnUiThread(new Runnable() { // from class: com.bee7.sdk.publisher.appoffer.AppOfferImpl.1.2
                            @Override // java.lang.Runnable
                            public void run() {
                                if (listener != null) {
                                    listener.onDefaultIcon(null);
                                }
                            }
                        });
                        return;
                    }
                    File cacheDir = new File(context.getCacheDir(), AppOfferImpl.CACHE_LOCAL_DIR);
                    if (!Bee7FilesBridge.fileExists(cacheDir)) {
                        Bee7FilesBridge.fileMkdirs(cacheDir);
                    }
                    File thumbFile = new File(cacheDir, IconDrawableHelper.md5(iconUrl.toString()));
                    byte[] data = IconDrawableHelper.readFromDisk(thumbFile);
                    if (data != null) {
                        try {
                            final Bitmap bm = IconDrawableHelper.makeBitmap(data, densityDpi, context);
                            if (bm != null) {
                                mainHandler.post(new Runnable() { // from class: com.bee7.sdk.publisher.appoffer.AppOfferImpl.1.3
                                    @Override // java.lang.Runnable
                                    public void run() {
                                        if (listener != null) {
                                            listener.onDefaultIcon(bm);
                                        }
                                    }
                                });
                                return;
                            }
                            IconDrawableHelper.deleteFromDisk(cacheDir, iconUrl);
                        } catch (OutOfMemoryError e) {
                            com.bee7.sdk.common.util.Logger.debug(AppOfferImpl.class.getSimpleName(), e, "Failed to get bitmap ", iconUrl);
                        } catch (Throwable e2) {
                            com.bee7.sdk.common.util.Logger.debug(AppOfferImpl.class.getSimpleName(), e2, "Failed to get bitmap ", iconUrl);
                            IconDrawableHelper.deleteFromDisk(cacheDir, iconUrl);
                        }
                    }
                    com.bee7.sdk.common.util.Logger.debug(AppOfferImpl.class.getSimpleName(), "Downloading icon started: ", iconUrl);
                    byte[] data2 = IconDrawableHelper.download(iconUrl);
                    if (data2 != null) {
                        IconDrawableHelper.storeToDisk(cacheDir, data2, iconUrl);
                        final Bitmap bm2 = IconDrawableHelper.makeBitmap(data2, densityDpi, context);
                        if (bm2 != null) {
                            mainHandler.post(new Runnable() { // from class: com.bee7.sdk.publisher.appoffer.AppOfferImpl.1.4
                                @Override // java.lang.Runnable
                                public void run() {
                                    if (listener != null) {
                                        listener.onDefaultIcon(bm2);
                                    }
                                }
                            });
                            return;
                        }
                    } else {
                        com.bee7.sdk.common.util.Logger.debug(AppOfferImpl.class.getSimpleName(), "Can't get icon ", iconUrl);
                    }
                    mainHandler.post(new Runnable() { // from class: com.bee7.sdk.publisher.appoffer.AppOfferImpl.1.5
                        @Override // java.lang.Runnable
                        public void run() {
                            if (listener != null) {
                                listener.onDefaultIcon(null);
                            }
                        }
                    });
                }
            }));
        }
    }

    @Override // com.bee7.sdk.publisher.appoffer.AppOffer
    public boolean showVideoButton() {
        return this.showVideoButton;
    }

    @Override // com.bee7.sdk.publisher.appoffer.AppOffer
    public String getVideoUrl() {
        return this.videoUrl;
    }

    @Override // com.bee7.sdk.publisher.appoffer.AppOfferV2
    public boolean isHidden() {
        return this.hidden;
    }

    @Override // com.bee7.sdk.publisher.appoffer.AppOffer
    public String getCreativeUrl() {
        return this.creativeUrl;
    }

    @Override // com.bee7.sdk.publisher.appoffer.AppOffer
    public int getVideoReward() {
        return this.videoReward;
    }

    @Override // com.bee7.sdk.publisher.appoffer.AppOffer
    public boolean isInnerApp() {
        return false;
    }

    @Override // com.bee7.sdk.publisher.appoffer.AppOffer
    public void startInnerApp() {
    }

    @Override // com.bee7.sdk.publisher.appoffer.AppOffer
    public Drawable getIconDrawable() {
        return null;
    }

    @Override // com.bee7.sdk.publisher.appoffer.AppOffer
    public long getLastPlayedTimestamp(Context context) {
        return SharedPreferencesHistoryHelper.getLastPlayedTimestamp(context, getId());
    }

    @Override // com.bee7.sdk.publisher.appoffer.AppOffer
    public void updateLastPlayedTimestamp(Context context) {
        SharedPreferencesHistoryHelper.updateLastPlayedTimestamp(context, getId());
    }

    @Override // com.bee7.sdk.publisher.appoffer.AppOfferV2
    public int getOrPriority() {
        return this.orPriority;
    }

    @Override // com.bee7.sdk.publisher.appoffer.AppOfferV2
    public void setOrPriority(int priority) {
        this.orPriority = priority;
    }

    public PublisherConfiguration.Advertiser getConfiguration() {
        return this.configuration;
    }

    @Override // com.bee7.sdk.publisher.appoffer.AppOfferV2
    public AppOfferV2.FlagType getFlag() {
        return this.flag;
    }

    public void setFlag(AppOfferV2.FlagType flag) {
        this.flag = flag;
    }

    @Override // com.bee7.sdk.publisher.appoffer.AppOfferV2
    public AppOfferV2.IconEffectType getIconEffect() {
        return this.iconEffect;
    }

    public void setIconEffect(AppOfferV2.IconEffectType iconEffect) {
        this.iconEffect = iconEffect;
    }

    @Override // com.bee7.sdk.publisher.appoffer.AppOfferV2
    public boolean isShowAdLabel() {
        return this.showAdLabel;
    }

    public void setShowAdLabel(boolean showAdLabel) {
        this.showAdLabel = showAdLabel;
    }

    public String toString() {
        return "AppOfferImpl [id=" + this.id + ", campaignId=" + this.campaignId + ", name=" + this.name + ", l10nNames=" + this.l10nNames + ", shortName=" + this.shortName + ", l10nShortNames=" + this.l10nShortNames + ", description=" + this.description + ", l10nDescriptions=" + this.l10nDescriptions + ", sizeIconUrls=" + this.sizeIconUrls + ", priority=" + this.priority + ", state=" + this.state + ", showGameWallTitle=" + this.showGameWallTitle + ", clickExpirationTime=" + this.clickExpirationTime + ", showVideoButton=" + this.showVideoButton + ", videoUrl=" + this.videoUrl + ", creativeUrl=" + this.creativeUrl + ", videoReward=" + this.videoReward + ", showUserRatings=" + this.showUserRatings + ", userRatings=" + this.userRatings + ", hidden=" + this.hidden + Constants.RequestParameters.RIGHT_BRACKETS;
    }

    protected void ParseFlagTypeAndIconEffect() {
        if (this.configuration != null) {
            if (Utils.hasText(this.configuration.getFlag())) {
                try {
                    this.flag = AppOfferV2.FlagType.valueOf(this.configuration.getFlag());
                } catch (Exception e) {
                }
            } else {
                this.flag = null;
            }
            if (Utils.hasText(this.configuration.getIconEffect())) {
                try {
                    this.iconEffect = AppOfferV2.IconEffectType.valueOf(this.configuration.getIconEffect());
                } catch (Exception e2) {
                }
            } else {
                this.iconEffect = null;
            }
        }
    }
}
