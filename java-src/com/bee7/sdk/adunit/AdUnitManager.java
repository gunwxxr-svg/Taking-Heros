package com.bee7.sdk.adunit;

import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.Looper;
import android.text.format.DateFormat;
import com.bee7.sdk.common.OnEnableChangeListener;
import com.bee7.sdk.common.Reward;
import com.bee7.sdk.common.task.TaskFeedback;
import com.bee7.sdk.common.util.Utils;
import com.bee7.sdk.publisher.AdUnit;
import com.bee7.sdk.publisher.DefaultPublisher;
import com.bee7.sdk.publisher.GameWallConfiguration;
import com.bee7.sdk.publisher.PublisherConfiguration;
import com.bee7.sdk.publisher.appoffer.AppOffer;
import com.bee7.sdk.publisher.appoffer.AppOfferWithResult;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.Bee7CameraBridge;
import com.safedk.android.utils.Logger;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes4.dex */
public class AdUnitManager implements Bee7VideoUnitActivity.Bee7VideoUnitInterface, AdUnit {
    private static AdUnitManager instance;
    private Context context;
    private final String TAG = getClass().getName();
    private final String KEY_PREF_TOTAL_CAP = "bee7VUTotalCap";
    private final String KEY_PREF_OFFER_CAP = "bee7VUOfferCap";
    private boolean offerRewarded = false;
    private boolean offerClicked = false;
    private boolean offerImpressionSet = false;
    private boolean offerCompleted = false;
    private OfferVideoState videoState = OfferVideoState.CLOSED;
    private List<String> pendingLoadRequests = new ArrayList(1);
    private Handler handler = new Handler(Looper.getMainLooper());
    private Map<String, AdUnitCallbacks> callbacks = new HashMap(1);
    private Map<String, List<AppOffer>> pendingOffers = new HashMap(1);
    private Map<String, AppOffer> currentOffers = new HashMap(1);
    private Map<String, AdUnit.ActivityState> activityStateMap = new HashMap(1);

    /* JADX INFO: loaded from: classes2.dex */
    public interface AdUnitCallbacks {
        void adLoadFailed(String str);

        void adLoaded(String str);

        void adRewarded(String str, Reward reward);

        void adUnitClosed(String str);
    }

    static {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/sdk/adunit/AdUnitManager;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.bee7")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.bee7", "Lcom/bee7/sdk/adunit/AdUnitManager;-><clinit>()V");
            safedk_AdUnitManager_clinit_dc899764455a9cf5dc63272b2c9db58a();
            startTimeStats.stopMeasure("Lcom/bee7/sdk/adunit/AdUnitManager;-><clinit>()V");
        }
    }

    static void safedk_AdUnitManager_clinit_dc899764455a9cf5dc63272b2c9db58a() {
        instance = null;
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX INFO: loaded from: classes3.dex */
    private static final class OfferVideoState {
        private static final /* synthetic */ OfferVideoState[] $VALUES = null;
        public static final OfferVideoState CLICKED = null;
        public static final OfferVideoState CLOSED = null;
        public static final OfferVideoState ENDED = null;
        public static final OfferVideoState FAILED = null;
        public static final OfferVideoState PAUSED = null;
        public static final OfferVideoState STARTED = null;

        static {
            Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/sdk/adunit/AdUnitManager$OfferVideoState;-><clinit>()V");
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.bee7", "Lcom/bee7/sdk/adunit/AdUnitManager$OfferVideoState;-><clinit>()V");
            safedk_AdUnitManager$OfferVideoState_clinit_4a5ae1abbf3c2f661fb470ca2e6c93a9();
            startTimeStats.stopMeasure("Lcom/bee7/sdk/adunit/AdUnitManager$OfferVideoState;-><clinit>()V");
        }

        private OfferVideoState(String str, int i) {
            super(str, i);
        }

        public static OfferVideoState valueOf(String name) {
            return (OfferVideoState) Enum.valueOf(OfferVideoState.class, name);
        }

        public static OfferVideoState[] values() {
            return (OfferVideoState[]) $VALUES.clone();
        }

        static void safedk_AdUnitManager$OfferVideoState_clinit_4a5ae1abbf3c2f661fb470ca2e6c93a9() {
            STARTED = new OfferVideoState("STARTED", 0);
            PAUSED = new OfferVideoState("PAUSED", 1);
            ENDED = new OfferVideoState("ENDED", 2);
            FAILED = new OfferVideoState("FAILED", 3);
            CLOSED = new OfferVideoState("CLOSED", 4);
            CLICKED = new OfferVideoState("CLICKED", 5);
            $VALUES = new OfferVideoState[]{STARTED, PAUSED, ENDED, FAILED, CLOSED, CLICKED};
        }
    }

    private AdUnitManager() {
    }

    public static AdUnitManager getInstance() {
        AdUnitManager adUnitManager;
        synchronized (AdUnitManager.class) {
            if (instance == null) {
                instance = new AdUnitManager();
            }
            adUnitManager = instance;
        }
        return adUnitManager;
    }

    public void init(Context context, String apiKey) {
        this.context = context.getApplicationContext();
        DefaultPublisher.getInstance().setContext(context);
        DefaultPublisher.getInstance().setApiKey(apiKey);
        DefaultPublisher.getInstance().setOnEnableChangeListener(new OnEnableChangeListener() { // from class: com.bee7.sdk.adunit.AdUnitManager.1
            @Override // com.bee7.sdk.common.OnEnableChangeListener
            public void onEnableChange(boolean enabled) {
                com.bee7.sdk.common.util.Logger.debug(AdUnitManager.this.TAG, "Publisher enabled {0}", Boolean.valueOf(enabled));
                if (enabled && !AdUnitManager.this.pendingLoadRequests.isEmpty()) {
                    for (String unitId : AdUnitManager.this.pendingLoadRequests) {
                        AdUnitManager.this.postLoadAdUnit(unitId, true);
                    }
                }
                AdUnitManager.this.pendingLoadRequests.clear();
            }
        });
        this.handler.post(new Runnable() { // from class: com.bee7.sdk.adunit.AdUnitManager.2
            @Override // java.lang.Runnable
            public void run() {
                DefaultPublisher.getInstance().start(new TaskFeedback<Boolean>() { // from class: com.bee7.sdk.adunit.AdUnitManager.2.1
                    @Override // com.bee7.sdk.common.task.TaskFeedback
                    public void onStart() {
                    }

                    @Override // com.bee7.sdk.common.task.TaskFeedback
                    public void onCancel() {
                        com.bee7.sdk.common.util.Logger.debug(AdUnitManager.this.TAG, "Canceled initialize publisher from ad unit manager", new Object[0]);
                    }

                    @Override // com.bee7.sdk.common.task.TaskFeedback
                    public void onResults(Boolean result) {
                    }

                    @Override // com.bee7.sdk.common.task.TaskFeedback
                    public void onFinish(Boolean result) {
                        com.bee7.sdk.common.util.Logger.debug(AdUnitManager.this.TAG, "Initialized publisher from ad unit manager, enabled {0}", result);
                    }

                    @Override // com.bee7.sdk.common.task.TaskFeedback
                    public void onError(Exception e) {
                        com.bee7.sdk.common.util.Logger.debug(AdUnitManager.this.TAG, e, "Failed to initialize publisher from ad unit manager", new Object[0]);
                    }
                });
            }
        });
    }

    public void loadUnit(final String unitId) {
        com.bee7.sdk.common.util.Logger.debug(this.TAG, "Received load unit id request {0}", unitId);
        this.handler.post(new Runnable() { // from class: com.bee7.sdk.adunit.AdUnitManager.3
            @Override // java.lang.Runnable
            public void run() {
                if (DefaultPublisher.getInstance().isEnabled()) {
                    AdUnitManager.this.postLoadAdUnit(unitId, true);
                } else if (!AdUnitManager.this.pendingLoadRequests.contains(unitId)) {
                    AdUnitManager.this.pendingLoadRequests.add(unitId);
                }
            }
        });
    }

    public boolean showUnit(final String unitId) {
        com.bee7.sdk.common.util.Logger.debug(this.TAG, "Received show unit id request {0}", unitId);
        this.offerClicked = false;
        this.offerRewarded = false;
        this.offerImpressionSet = false;
        this.offerCompleted = false;
        this.videoState = OfferVideoState.CLOSED;
        if (!Utils.isOnline(this.context)) {
            com.bee7.sdk.common.util.Logger.debug(this.TAG, "Can't show unit, offline", new Object[0]);
            return false;
        }
        if (!DefaultPublisher.getInstance().isEnabled()) {
            com.bee7.sdk.common.util.Logger.debug(this.TAG, "Can't show unit, disabled", new Object[0]);
            return false;
        }
        if (!this.pendingOffers.containsKey(unitId) || this.pendingOffers.get(unitId).isEmpty()) {
            com.bee7.sdk.common.util.Logger.debug(this.TAG, "Can't show unit, no offers", new Object[0]);
            return false;
        }
        AppOffer offer = getValidVideoOffer(this.pendingOffers.get(unitId));
        if (offer == null) {
            com.bee7.sdk.common.util.Logger.debug(this.TAG, "Can't show unit, empty offer", new Object[0]);
            return false;
        }
        synchronized (this.currentOffers) {
            this.currentOffers.put(unitId, offer);
        }
        com.bee7.sdk.common.util.Logger.debug(this.TAG, "Show offer {0}", offer.getId());
        this.activityStateMap.put(unitId, AdUnit.ActivityState.STARTING);
        incrementDailyCap(offer.getId(), unitId);
        this.handler.post(new Runnable() { // from class: com.bee7.sdk.adunit.AdUnitManager.4
            public static void safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(Context p0, Intent p1) {
                Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Context;->startActivity(Landroid/content/Intent;)V");
                if (p1 == null) {
                    return;
                }
                BrandSafetyUtils.detectAdClick(p1, "com.bee7");
                Bee7CameraBridge.activityStartActivity(p0, p1);
            }

            public static Intent safedk_Intent_putExtra_123208af15330635a9d4be1224cecaa0(Intent p0, String p1, String p2) {
                Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;");
                return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.putExtra(p1, p2);
            }

            public static Intent safedk_Intent_setFlags_c9741ede8d18c2a93a7c15cde8d92cfb(Intent p0, int p1) {
                Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->setFlags(I)Landroid/content/Intent;");
                return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.setFlags(p1);
            }

            @Override // java.lang.Runnable
            public void run() {
                Intent intent = new Intent(AdUnitManager.this.context, (Class<?>) Bee7VideoUnitActivity.class);
                safedk_Intent_putExtra_123208af15330635a9d4be1224cecaa0(intent, "adUnitId", unitId);
                safedk_Intent_setFlags_c9741ede8d18c2a93a7c15cde8d92cfb(intent, 268435456);
                try {
                    safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(AdUnitManager.this.context, intent);
                } catch (Exception e) {
                    com.bee7.sdk.common.util.Logger.debug(AdUnitManager.this.TAG, e, "Failed to start video activity", new Object[0]);
                    if (AdUnitManager.this.callbacks.containsKey(unitId)) {
                        ((AdUnitCallbacks) AdUnitManager.this.callbacks.get(unitId)).adUnitClosed(unitId);
                    }
                }
            }
        });
        return true;
    }

    public GameWallConfiguration.VideoPrequalGlobalConfig getVideoPrequalGlobalConfig() {
        if (DefaultPublisher.getInstance().isEnabled()) {
            return DefaultPublisher.getInstance().getVideoPrequalGlobalConfig();
        }
        return null;
    }

    public PublisherConfiguration.VideoAdUnitConfig getVideoAdUnitConfig(String adUnitId) {
        if (DefaultPublisher.getInstance().isEnabled()) {
            return (PublisherConfiguration.VideoAdUnitConfig) DefaultPublisher.getInstance().getAdUnitConfig(adUnitId).getConfig();
        }
        return null;
    }

    public AppOffer getCurrentAppOffer(String adUnitId) {
        synchronized (this.currentOffers) {
            if (this.currentOffers.containsKey(adUnitId)) {
                return this.currentOffers.get(adUnitId);
            }
            return null;
        }
    }

    private AppOffer getValidVideoOffer(List<AppOffer> offers) {
        for (AppOffer offer : offers) {
            if (Utils.hasText(offer.getVideoUrl())) {
                return offer;
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void postLoadAdUnit(final String unitId, final boolean useCallback) {
        com.bee7.sdk.common.util.Logger.debug(this.TAG, "Post load unit {0}", unitId);
        this.pendingOffers.remove(unitId);
        if (useCallback) {
            com.bee7.sdk.common.util.Logger.debug(this.TAG, "postLoadVideoAdUnit {0}", unitId);
            DefaultPublisher.getInstance().onVideoAdLoadRequest(unitId);
        }
        DefaultPublisher.getInstance().postLoadVideoAdUnit(unitId, getDailyCap(unitId), getOfferCaps(unitId), VideoAdUnit.TEST_VIDEO_AD_ID.equals(unitId), new TaskFeedback<List<AppOffer>>() { // from class: com.bee7.sdk.adunit.AdUnitManager.5
            @Override // com.bee7.sdk.common.task.TaskFeedback
            public void onStart() {
                com.bee7.sdk.common.util.Logger.debug(AdUnitManager.this.TAG, "Started loading ad unit {0}", unitId);
            }

            @Override // com.bee7.sdk.common.task.TaskFeedback
            public void onCancel() {
                com.bee7.sdk.common.util.Logger.debug(AdUnitManager.this.TAG, "Failed to ad unit offers {0}", unitId);
                if (useCallback && AdUnitManager.this.callbacks.containsKey(unitId)) {
                    ((AdUnitCallbacks) AdUnitManager.this.callbacks.get(unitId)).adLoadFailed(unitId);
                }
            }

            @Override // com.bee7.sdk.common.task.TaskFeedback
            public void onResults(List<AppOffer> result) {
            }

            @Override // com.bee7.sdk.common.task.TaskFeedback
            public void onFinish(List<AppOffer> result) {
                if (result == null || result.isEmpty()) {
                    com.bee7.sdk.common.util.Logger.debug(AdUnitManager.this.TAG, "Failed to load ad unit offers, no offers {0}", unitId);
                    if (useCallback && AdUnitManager.this.callbacks.containsKey(unitId)) {
                        ((AdUnitCallbacks) AdUnitManager.this.callbacks.get(unitId)).adLoadFailed(unitId);
                        return;
                    }
                    return;
                }
                com.bee7.sdk.common.util.Logger.debug(AdUnitManager.this.TAG, "Added pending offers for {0}", unitId);
                AdUnitManager.this.pendingOffers.put(unitId, result);
                if (useCallback && AdUnitManager.this.callbacks.containsKey(unitId)) {
                    ((AdUnitCallbacks) AdUnitManager.this.callbacks.get(unitId)).adLoaded(unitId);
                }
            }

            @Override // com.bee7.sdk.common.task.TaskFeedback
            public void onError(Exception e) {
                com.bee7.sdk.common.util.Logger.debug(AdUnitManager.this.TAG, e, "Failed to ad unit offers {0}", unitId);
                if (useCallback && AdUnitManager.this.callbacks.containsKey(unitId)) {
                    ((AdUnitCallbacks) AdUnitManager.this.callbacks.get(unitId)).adLoadFailed(unitId);
                }
            }
        });
    }

    private int getDailyCap(String unitId) {
        String pref_total_id = "bee7VUTotalCap_" + unitId;
        String pref_offer_id = "bee7VUOfferCap_" + unitId;
        if (this.context.getSharedPreferences(pref_total_id, 0).contains("totalCap")) {
            long ts = this.context.getSharedPreferences(pref_total_id, 0).getLong("totalCapTs", 0L);
            if (ts != 0) {
                String tsS = DateFormat.format("yyyyMMdd", ts).toString();
                String nowS = DateFormat.format("yyyyMMdd", System.currentTimeMillis()).toString();
                if (tsS.equals(nowS)) {
                    int res = this.context.getSharedPreferences(pref_total_id, 0).getInt("totalCap", 0);
                    com.bee7.sdk.common.util.Logger.debug(this.TAG, "Total daily cap {0}", Integer.valueOf(res));
                    return res;
                }
                com.bee7.sdk.common.util.Logger.debug(this.TAG, "Resetting daily cap", new Object[0]);
                this.context.getSharedPreferences(pref_total_id, 0).edit().clear().commit();
                this.context.getSharedPreferences(pref_offer_id, 0).edit().clear().commit();
            }
        }
        return 0;
    }

    private Map<String, Integer> getOfferCaps(String unitId) {
        String pref_offer_id = "bee7VUOfferCap_" + unitId;
        Map<String, ?> caps = this.context.getSharedPreferences(pref_offer_id, 0).getAll();
        HashMap<String, Integer> res = new HashMap<>(2);
        if (caps != null && !caps.isEmpty()) {
            for (Map.Entry<String, ?> cap : caps.entrySet()) {
                res.put(cap.getKey(), (Integer) cap.getValue());
            }
            com.bee7.sdk.common.util.Logger.debug(this.TAG, "Offer caps {0}", res);
        }
        return res;
    }

    private void incrementDailyCap(String appId, String unitId) {
        String pref_offer_id = "bee7VUOfferCap_" + unitId;
        String pref_total_id = "bee7VUTotalCap_" + unitId;
        int cap = 0;
        if (this.context.getSharedPreferences(pref_total_id, 0).contains("totalCap")) {
            cap = this.context.getSharedPreferences(pref_total_id, 0).getInt("totalCap", 0);
        }
        int cap2 = cap + 1;
        com.bee7.sdk.common.util.Logger.debug(this.TAG, "Incremented daily cap {0}", Integer.valueOf(cap2));
        this.context.getSharedPreferences(pref_total_id, 0).edit().putInt("totalCap", cap2).commit();
        this.context.getSharedPreferences(pref_total_id, 0).edit().putLong("totalCapTs", System.currentTimeMillis()).commit();
        int offerCap = 0;
        if (this.context.getSharedPreferences(pref_offer_id, 0).contains(appId)) {
            offerCap = this.context.getSharedPreferences(pref_offer_id, 0).getInt(appId, 0);
        }
        int offerCap2 = offerCap + 1;
        com.bee7.sdk.common.util.Logger.debug(this.TAG, "Incremented offer cap {0}", Integer.valueOf(offerCap2));
        this.context.getSharedPreferences(pref_offer_id, 0).edit().putInt(appId, offerCap2).commit();
    }

    private void handleOfferClick(String adUnitId, AppOfferWithResult offer, final Callable<Void> onFinished) {
        if (this.offerClicked) {
            com.bee7.sdk.common.util.Logger.debug(this.TAG, "Offer already clicked", new Object[0]);
            if (onFinished != null) {
                try {
                    onFinished.call();
                    return;
                } catch (Exception e) {
                    com.bee7.sdk.common.util.Logger.debug(this.TAG, e, "Failed to call on finished", new Object[0]);
                    return;
                }
            }
            return;
        }
        this.offerClicked = true;
        DefaultPublisher.getInstance().startAppOffer(offer.getAppOffer(), offer, adUnitId, new TaskFeedback<Void>() { // from class: com.bee7.sdk.adunit.AdUnitManager.6
            @Override // com.bee7.sdk.common.task.TaskFeedback
            public void onStart() {
            }

            @Override // com.bee7.sdk.common.task.TaskFeedback
            public void onCancel() {
                com.bee7.sdk.common.util.Logger.debug(AdUnitManager.this.TAG, "Canceled start offer", new Object[0]);
                AdUnitManager.this.offerClicked = false;
                if (onFinished != null) {
                    try {
                        onFinished.call();
                    } catch (Exception e2) {
                        com.bee7.sdk.common.util.Logger.debug(AdUnitManager.this.TAG, e2, "Failed to call on finished", new Object[0]);
                    }
                }
            }

            @Override // com.bee7.sdk.common.task.TaskFeedback
            public void onResults(Void result) {
            }

            @Override // com.bee7.sdk.common.task.TaskFeedback
            public void onFinish(Void result) {
                com.bee7.sdk.common.util.Logger.debug(AdUnitManager.this.TAG, "Finished start offer", new Object[0]);
                AdUnitManager.this.offerClicked = false;
                if (onFinished != null) {
                    try {
                        onFinished.call();
                    } catch (Exception e2) {
                        com.bee7.sdk.common.util.Logger.debug(AdUnitManager.this.TAG, e2, "Failed to call on finished", new Object[0]);
                    }
                }
            }

            @Override // com.bee7.sdk.common.task.TaskFeedback
            public void onError(Exception e2) {
                com.bee7.sdk.common.util.Logger.debug(AdUnitManager.this.TAG, "Failed to start offer", new Object[0]);
                AdUnitManager.this.offerClicked = false;
                if (onFinished != null) {
                    try {
                        onFinished.call();
                    } catch (Exception ex) {
                        com.bee7.sdk.common.util.Logger.debug(AdUnitManager.this.TAG, ex, "Failed to call on finished", new Object[0]);
                    }
                }
            }
        });
    }

    private boolean isAdUnitActivityVisible(String adUnitId) {
        AdUnit.ActivityState state;
        return !this.activityStateMap.isEmpty() && this.activityStateMap.containsKey(adUnitId) && ((state = this.activityStateMap.get(adUnitId)) == AdUnit.ActivityState.STARTING || state == AdUnit.ActivityState.RESUMED);
    }

    public void setAdUnitCallbacks(String unitId, AdUnitCallbacks callbacks) {
        this.callbacks.put(unitId, callbacks);
    }

    @Override // com.bee7.sdk.adunit.Bee7VideoUnitActivity.Bee7VideoUnitInterface
    public void onVideoEnd(int videoPlayed, boolean error, String adUnitId, AppOfferWithResult offer) {
        if (this.videoState == OfferVideoState.ENDED) {
            com.bee7.sdk.common.util.Logger.debug(this.TAG, "onVideoEnd, ended before", new Object[0]);
            return;
        }
        if (this.videoState == OfferVideoState.CLOSED) {
            com.bee7.sdk.common.util.Logger.debug(this.TAG, "onVideoEnd, closed before", new Object[0]);
            return;
        }
        com.bee7.sdk.common.util.Logger.debug(this.TAG, "onVideoEnd {0}", this.videoState);
        this.videoState = OfferVideoState.ENDED;
        if (offer != null && offer.getAppOffer() != null) {
            if (!this.offerCompleted && videoPlayed >= 90) {
                DefaultPublisher.getInstance().onVideoAdViewCompleted(offer.getAppOffer().getId(), adUnitId);
                this.offerCompleted = true;
            }
            if (videoPlayed > 0) {
                DefaultPublisher.getInstance().onVideoPrequalificationWatched(offer.getAppOffer().getId(), videoPlayed >= 90 ? 100 : videoPlayed, offer.getAppOffer().getVideoReward(), adUnitId);
            }
            if (videoPlayed >= 90 && !this.offerRewarded && this.callbacks.containsKey(adUnitId) && isAdUnitActivityVisible(adUnitId)) {
                this.offerRewarded = true;
                Reward r = DefaultPublisher.getInstance().generateVideoReward(offer.getAppOffer(), adUnitId);
                this.callbacks.get(adUnitId).adRewarded(adUnitId, r);
            }
            DefaultPublisher.getInstance().forceSendEvents();
        }
    }

    @Override // com.bee7.sdk.adunit.Bee7VideoUnitActivity.Bee7VideoUnitInterface
    public void onVideoStart(String adUnitId, AppOfferWithResult offer) {
        if (this.videoState == OfferVideoState.STARTED) {
            com.bee7.sdk.common.util.Logger.debug(this.TAG, "onVideoStarted, started before", new Object[0]);
            return;
        }
        com.bee7.sdk.common.util.Logger.debug(this.TAG, "onVideoEnd {0}", this.videoState);
        this.videoState = OfferVideoState.STARTED;
        if (!this.offerImpressionSet) {
            this.offerImpressionSet = true;
            List<AppOfferWithResult> offers = new ArrayList<>(1);
            offers.add(offer);
            DefaultPublisher.getInstance().onAppOffersImpression(offers, adUnitId);
        }
        DefaultPublisher.getInstance().onVideoStartEvent(offer.getAppOffer().getId(), adUnitId);
    }

    @Override // com.bee7.sdk.adunit.Bee7VideoUnitActivity.Bee7VideoUnitInterface
    public void onError(String exception, boolean isVideoDisabled, String adUnitId, AppOfferWithResult offer, int videoPlayed) {
        if (this.videoState == OfferVideoState.FAILED) {
            com.bee7.sdk.common.util.Logger.debug(this.TAG, "onError, failed before", new Object[0]);
            return;
        }
        if (videoPlayed > 0) {
            DefaultPublisher.getInstance().onVideoPrequalificationWatched(offer.getAppOffer().getId(), videoPlayed, offer.getAppOffer().getVideoReward(), adUnitId);
        }
        com.bee7.sdk.common.util.Logger.debug(this.TAG, "onError {0}", this.videoState);
        this.videoState = OfferVideoState.FAILED;
        DefaultPublisher.getInstance().onVideoFailedEvent(offer.getAppOffer().getId(), exception, adUnitId, isVideoDisabled);
    }

    @Override // com.bee7.sdk.adunit.Bee7VideoUnitActivity.Bee7VideoUnitInterface
    public void onVideoMute(boolean mute, String adUnitId, AppOfferWithResult offer) {
        DefaultPublisher.getInstance().onVideoMuteEvent(offer.getAppOffer().getId(), mute, adUnitId);
    }

    @Override // com.bee7.sdk.adunit.Bee7VideoUnitActivity.Bee7VideoUnitInterface
    public void onClose(String adUnitId, AppOfferWithResult offer, int videoPlayed) {
        com.bee7.sdk.common.util.Logger.debug(this.TAG, "onClose {0}", this.videoState);
        this.videoState = OfferVideoState.CLOSED;
        if (offer != null && offer.getAppOffer() != null) {
            if (videoPlayed > 0 && videoPlayed < 90) {
                DefaultPublisher.getInstance().onVideoPrequalificationWatched(offer.getAppOffer().getId(), videoPlayed, offer.getAppOffer().getVideoReward(), adUnitId);
            }
            DefaultPublisher.getInstance().onVideoClosed(offer.getAppOffer().getId(), adUnitId);
        }
        if (this.callbacks.containsKey(adUnitId)) {
            this.callbacks.get(adUnitId).adUnitClosed(adUnitId);
        }
    }

    @Override // com.bee7.sdk.adunit.Bee7VideoUnitActivity.Bee7VideoUnitInterface
    public void onEndScreenClick(String adUnitId, AppOfferWithResult offer, Callable<Void> onFinished) {
        com.bee7.sdk.common.util.Logger.debug(this.TAG, "onEndScreenClick {0}", this.videoState);
        this.videoState = OfferVideoState.CLICKED;
        handleOfferClick(adUnitId, offer, onFinished);
    }

    @Override // com.bee7.sdk.adunit.Bee7VideoUnitActivity.Bee7VideoUnitInterface
    public void onVideoScreenClick(String adUnitId, AppOfferWithResult offer, Callable<Void> onFinished) {
        com.bee7.sdk.common.util.Logger.debug(this.TAG, "onVideoScreenClick {0}", this.videoState);
        this.videoState = OfferVideoState.CLICKED;
        handleOfferClick(adUnitId, offer, onFinished);
    }

    @Override // com.bee7.sdk.adunit.Bee7VideoUnitActivity.Bee7VideoUnitInterface
    public void onVideoReplay(String adUnitId, AppOfferWithResult offer) {
        com.bee7.sdk.common.util.Logger.debug(this.TAG, "onVideoReplay {0}", this.videoState);
        DefaultPublisher.getInstance().onVideoReplayEvent(offer.getAppOffer().getId(), adUnitId);
    }

    @Override // com.bee7.sdk.adunit.Bee7VideoUnitActivity.Bee7VideoUnitInterface
    public void onPause(int videoPlayed, String adUnitId, AppOfferWithResult offer) {
        com.bee7.sdk.common.util.Logger.debug(this.TAG, "onPause {0}", this.activityStateMap.get(adUnitId));
        this.activityStateMap.put(adUnitId, AdUnit.ActivityState.PAUSED);
        if (this.videoState == OfferVideoState.CLOSED) {
            com.bee7.sdk.common.util.Logger.debug(this.TAG, "onPause, closed before", new Object[0]);
            return;
        }
        if (videoPlayed > 0 && videoPlayed < 90) {
            DefaultPublisher.getInstance().onVideoPaused(offer.getAppOffer().getId(), adUnitId, videoPlayed);
        }
        if (videoPlayed > 0 && videoPlayed < 90 && (this.videoState == OfferVideoState.STARTED || this.videoState == OfferVideoState.CLICKED)) {
            DefaultPublisher.getInstance().onVideoPrequalificationWatched(offer.getAppOffer().getId(), videoPlayed, offer.getAppOffer().getVideoReward(), adUnitId);
        }
        DefaultPublisher.getInstance().pause();
        if (this.videoState == OfferVideoState.PAUSED) {
            com.bee7.sdk.common.util.Logger.debug(this.TAG, "onPause, paused before", new Object[0]);
        } else if (this.videoState == OfferVideoState.CLICKED) {
            com.bee7.sdk.common.util.Logger.debug(this.TAG, "onPause, clicked before", new Object[0]);
        } else {
            com.bee7.sdk.common.util.Logger.debug(this.TAG, "onPause {0}", this.videoState);
            this.videoState = OfferVideoState.PAUSED;
        }
    }

    @Override // com.bee7.sdk.adunit.Bee7VideoUnitActivity.Bee7VideoUnitInterface
    public void onResume(String adUnitId) {
        com.bee7.sdk.common.util.Logger.debug(this.TAG, "onResume {0}", this.activityStateMap.get(adUnitId));
        this.activityStateMap.put(adUnitId, AdUnit.ActivityState.RESUMED);
        this.offerClicked = false;
    }

    @Override // com.bee7.sdk.adunit.Bee7VideoUnitActivity.Bee7VideoUnitInterface
    public void onDestroy(String adUnitId) {
        com.bee7.sdk.common.util.Logger.debug(this.TAG, "onDestroy {0}", this.activityStateMap.get(adUnitId));
        this.activityStateMap.put(adUnitId, AdUnit.ActivityState.DESTROYED);
    }

    @Override // com.bee7.sdk.adunit.Bee7VideoUnitActivity.Bee7VideoUnitInterface
    public void onVideoClickEnabled(String adUnitId, AppOfferWithResult offer, int videoPlayed) {
        com.bee7.sdk.common.util.Logger.debug(this.TAG, "onVideoClickEnabled {0} {1} {2}", adUnitId, offer.getAppOffer().getId(), Integer.valueOf(videoPlayed));
        if (!this.offerCompleted) {
            DefaultPublisher.getInstance().onVideoAdPartViewCompleted(offer.getAppOffer().getId(), adUnitId, videoPlayed);
            this.offerCompleted = true;
        }
    }

    @Override // com.bee7.sdk.publisher.AdUnit
    public boolean hasVisibleActivity() {
        if (!this.activityStateMap.isEmpty()) {
            for (Map.Entry<String, AdUnit.ActivityState> entry : this.activityStateMap.entrySet()) {
                if (entry.getValue() == AdUnit.ActivityState.STARTING || entry.getValue() == AdUnit.ActivityState.RESUMED) {
                    return true;
                }
            }
        }
        return false;
    }
}
