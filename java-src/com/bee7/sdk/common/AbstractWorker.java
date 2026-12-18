package com.bee7.sdk.common;

import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import com.bee7.sdk.common.AbstractConfiguration;
import com.bee7.sdk.common.event.TrackingEventHelper;
import com.bee7.sdk.common.task.HandlerTaskFeedbackWrapper;
import com.bee7.sdk.common.task.TaskFeedback;
import com.bee7.sdk.common.util.Assert;
import com.bee7.sdk.common.util.Logger;
import com.bee7.sdk.common.util.Utils;
import com.bee7.sdk.publisher.PublisherConfiguration;
import com.google.android.gms.ads.identifier.AdvertisingIdClient;
import com.google.android.gms.common.GooglePlayServicesNotAvailableException;
import com.google.android.gms.common.GooglePlayServicesRepairableException;
import com.google.android.gms.common.GooglePlayServicesUtil;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.Bee7ThreadBridge;
import com.safedk.android.utils.b;
import java.io.IOException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractWorker<T extends AbstractConfiguration> {
    protected String USER_AGENT;
    private String advertisingId;
    private boolean advertisingOptOut;
    private String apiKey;
    private AbstractBackendCommunication backendCommunication;
    private Context context;
    private AbstractDatabase database;
    protected Handler executor;
    private AbstractStateStore stateStore;
    private String testVendorId;
    protected TrackingEventHelper trackingEventHelper;
    protected final String TAG = getClass().getName();
    protected String platform = Utils.getPlatform();
    private boolean proxyEnabled = false;

    protected abstract T createConfig(JSONObject jSONObject, long j) throws Exception;

    protected abstract JSONObject fetchConfig(T t) throws Exception;

    public abstract String getUserAgent();

    protected abstract void reportGMSFailure(int i);

    protected void init(String threadName) {
        Assert.notNull(this.context, "context must not be null");
        Assert.hasText(this.apiKey, "apiKey must not be empty");
        Assert.notNull(this.database, "database must not be null");
        Assert.notNull(this.stateStore, "stateStore must not be null");
        try {
            try {
                this.USER_AGENT = System.getProperty("http.agent");
                if (this.USER_AGENT == null || this.USER_AGENT.length() > 10000) {
                    this.USER_AGENT = Utils.getPlatform();
                }
            } catch (Exception e) {
                Logger.debug(this.TAG, e, "Exception retrieving user agent: {0}", e.getMessage());
                if (this.USER_AGENT == null || this.USER_AGENT.length() > 10000) {
                    this.USER_AGENT = Utils.getPlatform();
                }
            }
            HandlerThread handlerThread = new HandlerThread(threadName, 10);
            Bee7ThreadBridge.threadStart(handlerThread);
            Looper looper = handlerThread.getLooper();
            this.executor = new Handler(looper);
        } catch (Throwable th) {
            if (this.USER_AGENT == null || this.USER_AGENT.length() > 10000) {
                this.USER_AGENT = Utils.getPlatform();
            }
            throw th;
        }
    }

    protected void start() {
        Assert.notNull(this.backendCommunication, "backendCommunication must not be null");
        this.trackingEventHelper = new TrackingEventHelper(getContext(), this.database, this.backendCommunication, this.stateStore, getAdvertisingId());
    }

    public void stop() {
        this.executor.post(new Runnable() { // from class: com.bee7.sdk.common.AbstractWorker.1
            @Override // java.lang.Runnable
            public void run() {
                Logger.debug(AbstractWorker.this.TAG, "Closing DB...", new Object[0]);
                AbstractWorker.this.database.close();
                Logger.debug(AbstractWorker.this.TAG, "Closed DB", new Object[0]);
            }
        });
        this.executor.getLooper().quit();
    }

    public void postFetchNewConfig(final T oldConfig, TaskFeedback<T> feedback) {
        final HandlerTaskFeedbackWrapper<T> feedbackWrapper = new HandlerTaskFeedbackWrapper<>(feedback);
        this.executor.post(new Runnable() { // from class: com.bee7.sdk.common.AbstractWorker.2
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.lang.Runnable
            public void run() {
                Logger.debug(AbstractWorker.this.TAG, "Fetching new config...", new Object[0]);
                feedbackWrapper.onStart();
                try {
                    AbstractConfiguration abstractConfigurationFetchNewConfig = AbstractWorker.this.fetchNewConfig(oldConfig);
                    if (abstractConfigurationFetchNewConfig == null) {
                        Logger.debug(AbstractWorker.this.TAG, "Fetching new config canceled: got null config", new Object[0]);
                        feedbackWrapper.onCancel();
                        return;
                    }
                    Logger.debug(AbstractWorker.this.TAG, "Fetched new config {0}", abstractConfigurationFetchNewConfig);
                    AbstractWorker.this.trackingEventHelper.setActiveGroupIds(abstractConfigurationFetchNewConfig.getActiveEventGroups());
                    AbstractWorker.this.trackingEventHelper.setEventsEnabled(abstractConfigurationFetchNewConfig.isEventsEnabled());
                    AbstractWorker.this.trackingEventHelper.setEventsIntervalSeconds(abstractConfigurationFetchNewConfig.getEventsIntervalSeconds());
                    AbstractWorker.this.trackingEventHelper.setReportingId(abstractConfigurationFetchNewConfig.getReportingId());
                    AbstractWorker.this.trackingEventHelper.setEventsBatchSize(abstractConfigurationFetchNewConfig.getEventsBatchSize());
                    AbstractWorker.this.backendCommunication.setEventBaseUrl(abstractConfigurationFetchNewConfig.getEventsBaseUrl());
                    TrackingEventHelper.storePT(AbstractWorker.this.context, abstractConfigurationFetchNewConfig.getPassThrough(), abstractConfigurationFetchNewConfig instanceof PublisherConfiguration);
                    feedbackWrapper.onFinish(abstractConfigurationFetchNewConfig);
                } catch (Exception e) {
                    Logger.debug(AbstractWorker.this.TAG, e, "Error fetching new config", new Object[0]);
                    feedbackWrapper.onError(e);
                }
            }
        });
    }

    public void postPingRequest(final AbstractConfiguration conf) {
        this.executor.post(new Runnable() { // from class: com.bee7.sdk.common.AbstractWorker.3
            @Override // java.lang.Runnable
            public void run() {
                Logger.debug(AbstractWorker.this.TAG, "Checking if we should ping the server", new Object[0]);
                if (Utils.isOnline(AbstractWorker.this.context) && conf.isEnabled()) {
                    AbstractWorker.this.backendCommunication.sendPingRequest(conf.getDefaultHttpRetryIntervalSecs());
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public T loadConfig() throws Exception {
        JSONObject jSONObjectLoadConfiguration = getStateStore().loadConfiguration();
        if (jSONObjectLoadConfiguration == null) {
            return null;
        }
        return (T) createConfig(jSONObjectLoadConfiguration, getStateStore().loadConfigurationFetchTimestamp());
    }

    protected T fetchNewConfig(T t) throws Exception {
        JSONObject jSONObjectFetchConfig = fetchConfig(t);
        long jCurrentTimeMillis = System.currentTimeMillis();
        T t2 = (T) createConfig(jSONObjectFetchConfig, jCurrentTimeMillis);
        getStateStore().saveConfiguration(jSONObjectFetchConfig);
        getStateStore().saveConfigurationFetchTimestamp(jCurrentTimeMillis);
        return t2;
    }

    public void postSendEventsToBackEnd() {
        postSendEventsToBackEnd(false);
    }

    public void postSendEventsToBackEnd(final boolean force) {
        this.executor.post(new Runnable() { // from class: com.bee7.sdk.common.AbstractWorker.4
            @Override // java.lang.Runnable
            public void run() {
                boolean res = AbstractWorker.this.trackingEventHelper.sendEventsToBackend(force);
                if (res) {
                    AbstractWorker.this.postSendEventsToBackEnd(true);
                }
            }
        });
    }

    public void postRetrieveAdvertisingInfo(final boolean storeAdvertisingInfo, TaskFeedback<AdvertisingIdClient.Info> feedback) {
        final HandlerTaskFeedbackWrapper<AdvertisingIdClient.Info> feedbackWrapper = new HandlerTaskFeedbackWrapper<>(feedback);
        this.executor.post(new Runnable() { // from class: com.bee7.sdk.common.AbstractWorker.5
            public static String safedk_AdvertisingIdClient$Info_getId_bf1a41a6e25f7451c57044637a1b33f7(AdvertisingIdClient.Info p0) {
                com.safedk.android.utils.Logger.d("GoogleMobileAdsAdMob|SafeDK: Call> Lcom/google/android/gms/ads/identifier/AdvertisingIdClient$Info;->getId()Ljava/lang/String;");
                if (!DexBridge.isSDKEnabled(b.j)) {
                    return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
                }
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure(b.j, "Lcom/google/android/gms/ads/identifier/AdvertisingIdClient$Info;->getId()Ljava/lang/String;");
                String id = p0.getId();
                startTimeStats.stopMeasure("Lcom/google/android/gms/ads/identifier/AdvertisingIdClient$Info;->getId()Ljava/lang/String;");
                return id;
            }

            public static AdvertisingIdClient.Info safedk_AdvertisingIdClient$Info_init_a1d080650cee5ededc99de66a70a350e(String p0, boolean p1) {
                com.safedk.android.utils.Logger.d("GoogleMobileAdsAdMob|SafeDK: Call> Lcom/google/android/gms/ads/identifier/AdvertisingIdClient$Info;-><init>(Ljava/lang/String;Z)V");
                if (!DexBridge.isSDKEnabled(b.j)) {
                    return null;
                }
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure(b.j, "Lcom/google/android/gms/ads/identifier/AdvertisingIdClient$Info;-><init>(Ljava/lang/String;Z)V");
                AdvertisingIdClient.Info info = new AdvertisingIdClient.Info(p0, p1);
                startTimeStats.stopMeasure("Lcom/google/android/gms/ads/identifier/AdvertisingIdClient$Info;-><init>(Ljava/lang/String;Z)V");
                return info;
            }

            public static boolean safedk_AdvertisingIdClient$Info_isLimitAdTrackingEnabled_cdfec3fce844ac75639bce44e64d9f54(AdvertisingIdClient.Info p0) {
                com.safedk.android.utils.Logger.d("GoogleMobileAdsAdMob|SafeDK: Call> Lcom/google/android/gms/ads/identifier/AdvertisingIdClient$Info;->isLimitAdTrackingEnabled()Z");
                if (!DexBridge.isSDKEnabled(b.j)) {
                    return false;
                }
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure(b.j, "Lcom/google/android/gms/ads/identifier/AdvertisingIdClient$Info;->isLimitAdTrackingEnabled()Z");
                boolean zIsLimitAdTrackingEnabled = p0.isLimitAdTrackingEnabled();
                startTimeStats.stopMeasure("Lcom/google/android/gms/ads/identifier/AdvertisingIdClient$Info;->isLimitAdTrackingEnabled()Z");
                return zIsLimitAdTrackingEnabled;
            }

            public static AdvertisingIdClient.Info safedk_AdvertisingIdClient_getAdvertisingIdInfo_a25a8bf8fb49c143963fe20acf62f4eb(Context p0) throws GooglePlayServicesRepairableException, GooglePlayServicesNotAvailableException, IOException {
                com.safedk.android.utils.Logger.d("GoogleMobileAdsAdMob|SafeDK: Call> Lcom/google/android/gms/ads/identifier/AdvertisingIdClient;->getAdvertisingIdInfo(Landroid/content/Context;)Lcom/google/android/gms/ads/identifier/AdvertisingIdClient$Info;");
                if (!DexBridge.isSDKEnabled(b.j)) {
                    return null;
                }
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure(b.j, "Lcom/google/android/gms/ads/identifier/AdvertisingIdClient;->getAdvertisingIdInfo(Landroid/content/Context;)Lcom/google/android/gms/ads/identifier/AdvertisingIdClient$Info;");
                AdvertisingIdClient.Info advertisingIdInfo = AdvertisingIdClient.getAdvertisingIdInfo(p0);
                startTimeStats.stopMeasure("Lcom/google/android/gms/ads/identifier/AdvertisingIdClient;->getAdvertisingIdInfo(Landroid/content/Context;)Lcom/google/android/gms/ads/identifier/AdvertisingIdClient$Info;");
                return advertisingIdInfo;
            }

            @Override // java.lang.Runnable
            public void run() {
                Logger.debug(AbstractWorker.this.TAG, "Retrieving advertising info...", new Object[0]);
                feedbackWrapper.onStart();
                try {
                    int res = GooglePlayServicesUtil.isGooglePlayServicesAvailable(AbstractWorker.this.context);
                    if (res == 0) {
                        AdvertisingIdClient.Info adInfo = safedk_AdvertisingIdClient_getAdvertisingIdInfo_a25a8bf8fb49c143963fe20acf62f4eb(AbstractWorker.this.context);
                        if (adInfo != null) {
                            Logger.debug(AbstractWorker.this.TAG, "Retrieved advertising id: {0}", safedk_AdvertisingIdClient$Info_getId_bf1a41a6e25f7451c57044637a1b33f7(adInfo));
                            if (storeAdvertisingInfo) {
                                AbstractWorker.this.stateStore.saveAdvertisingId(safedk_AdvertisingIdClient$Info_getId_bf1a41a6e25f7451c57044637a1b33f7(adInfo));
                                AbstractWorker.this.stateStore.saveAdvertisingOptOut(safedk_AdvertisingIdClient$Info_isLimitAdTrackingEnabled_cdfec3fce844ac75639bce44e64d9f54(adInfo));
                            }
                            feedbackWrapper.onFinish(adInfo);
                            return;
                        }
                    } else {
                        AbstractWorker.this.reportGMSFailure(res);
                    }
                    Logger.debug(AbstractWorker.this.TAG, "Google Play Service not available: {0}", Integer.valueOf(res));
                    String advertisingId = AbstractWorker.this.stateStore.loadAdvertisingId();
                    if (Utils.hasText(advertisingId)) {
                        boolean advertisingOptOut = AbstractWorker.this.stateStore.loadAdvertisingOptOut();
                        AdvertisingIdClient.Info info = safedk_AdvertisingIdClient$Info_init_a1d080650cee5ededc99de66a70a350e(advertisingId, advertisingOptOut);
                        feedbackWrapper.onFinish(info);
                        return;
                    }
                    feedbackWrapper.onCancel();
                } catch (Exception ex) {
                    Logger.debug(AbstractWorker.this.TAG, ex, "Failed to get advertising info", new Object[0]);
                    String advertisingId2 = AbstractWorker.this.stateStore.loadAdvertisingId();
                    if (Utils.hasText(advertisingId2)) {
                        boolean advertisingOptOut2 = AbstractWorker.this.stateStore.loadAdvertisingOptOut();
                        AdvertisingIdClient.Info info2 = safedk_AdvertisingIdClient$Info_init_a1d080650cee5ededc99de66a70a350e(advertisingId2, advertisingOptOut2);
                        feedbackWrapper.onFinish(info2);
                        return;
                    }
                    feedbackWrapper.onError(ex);
                }
            }
        });
    }

    public Context getContext() {
        return this.context;
    }

    public void setContext(Context context) {
        this.context = context;
    }

    public String getApiKey() {
        return this.apiKey;
    }

    public void setApiKey(String apiKey) {
        this.apiKey = apiKey;
    }

    public String getAdvertisingId() {
        return this.advertisingId;
    }

    public void setAdvertisingId(String advertisingId) {
        this.advertisingId = advertisingId;
    }

    public boolean isAdvertisingOptOut() {
        return this.advertisingOptOut;
    }

    public void setAdvertisingOptOut(boolean advertisingOptOut) {
        this.advertisingOptOut = advertisingOptOut;
    }

    public String getTestVendorId() {
        return this.testVendorId;
    }

    public void setTestVendorId(String testVendorId) {
        this.testVendorId = testVendorId;
        if (this.backendCommunication != null) {
            this.backendCommunication.setTestVendorId(testVendorId);
        }
    }

    public AbstractDatabase getDatabase() {
        return this.database;
    }

    public void setDatabase(AbstractDatabase database) {
        this.database = database;
    }

    public AbstractStateStore getStateStore() {
        return this.stateStore;
    }

    public void setStateStore(AbstractStateStore stateStore) {
        this.stateStore = stateStore;
    }

    public AbstractBackendCommunication getBackendCommunication() {
        return this.backendCommunication;
    }

    public void setBackendCommunication(AbstractBackendCommunication backendCommunication) {
        this.backendCommunication = backendCommunication;
    }

    public String getPlatform() {
        return this.platform;
    }

    public void setPlatform(String platform) {
        this.platform = platform;
    }

    public boolean isProxyEnabled() {
        return this.proxyEnabled;
    }

    public void setProxyEnabled(boolean proxyEnabled) {
        this.proxyEnabled = proxyEnabled;
    }
}
