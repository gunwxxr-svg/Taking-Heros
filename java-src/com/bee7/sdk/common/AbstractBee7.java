package com.bee7.sdk.common;

import android.content.Context;
import com.bee7.sdk.common.AbstractConfiguration;
import com.bee7.sdk.common.AbstractWorker;
import com.bee7.sdk.common.task.TaskFeedback;
import com.bee7.sdk.common.util.Assert;
import com.bee7.sdk.common.util.Utils;
import com.google.android.bee7.repackaged.exoplayer.hls.HlsMediaPlaylist;
import com.google.android.gms.ads.identifier.AdvertisingIdClient;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import com.safedk.android.utils.b;
import java.util.ArrayList;
import java.util.GregorianCalendar;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractBee7<T extends AbstractConfiguration, TW extends AbstractWorker> implements Bee7 {
    private String advertisingId;
    private String apiKey;
    private T configuration;
    private Context context;
    private boolean enabled;
    private List<OnEnableChangeListener> onEnableChangeListeners;
    private boolean started;
    private String testVendorId;
    protected TW worker;
    protected final String TAG = getClass().getName();
    private boolean advertisingOptOut = false;
    private String platform = Utils.getPlatform();
    private boolean proxyEnabled = true;
    private State state = State.NONE;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX INFO: loaded from: classes2.dex */
    public static final class State {
        private static final /* synthetic */ State[] $VALUES = null;
        public static final State INIT = null;
        public static final State INIT_FAILED = null;
        public static final State NONE = null;
        public static final State START = null;
        public static final State STARTED = null;
        public static final State START_FAILED = null;
        public static final State START_PENDING = null;

        static {
            Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/sdk/common/AbstractBee7$State;-><clinit>()V");
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.bee7", "Lcom/bee7/sdk/common/AbstractBee7$State;-><clinit>()V");
            safedk_AbstractBee7$State_clinit_5e894b4d0096716fa7f55920ce7ea967();
            startTimeStats.stopMeasure("Lcom/bee7/sdk/common/AbstractBee7$State;-><clinit>()V");
        }

        private State(String str, int i) {
            super(str, i);
        }

        public static State valueOf(String name) {
            return (State) Enum.valueOf(State.class, name);
        }

        public static State[] values() {
            return (State[]) $VALUES.clone();
        }

        static void safedk_AbstractBee7$State_clinit_5e894b4d0096716fa7f55920ce7ea967() {
            NONE = new State(HlsMediaPlaylist.ENCRYPTION_METHOD_NONE, 0);
            INIT = new State("INIT", 1);
            INIT_FAILED = new State("INIT_FAILED", 2);
            START = new State("START", 3);
            START_FAILED = new State("START_FAILED", 4);
            START_PENDING = new State("START_PENDING", 5);
            STARTED = new State("STARTED", 6);
            $VALUES = new State[]{NONE, INIT, INIT_FAILED, START, START_FAILED, START_PENDING, STARTED};
        }
    }

    @Override // com.bee7.sdk.common.Bee7
    public void start(TaskFeedback<Boolean> feedback) throws IllegalArgumentException {
        com.bee7.sdk.common.util.Logger.debug(this.TAG, "start()", new Object[0]);
        Assert.notNull(this.context, "context must not be null");
        Assert.hasText(this.apiKey, "apiKey must not be empty");
        this.started = true;
    }

    @Override // com.bee7.sdk.common.Bee7
    public void stop() {
        Utils.ensureMainThread();
        com.bee7.sdk.common.util.Logger.debug(this.TAG, "stop()", new Object[0]);
        this.started = false;
        setState(State.NONE);
        this.enabled = false;
    }

    @Override // com.bee7.sdk.common.Bee7
    public void resume() {
        Utils.ensureMainThread();
        com.bee7.sdk.common.util.Logger.debug(this.TAG, "resume()", new Object[0]);
    }

    @Override // com.bee7.sdk.common.Bee7
    public void pause() {
        Utils.ensureMainThread();
        com.bee7.sdk.common.util.Logger.debug(this.TAG, "pause()", new Object[0]);
    }

    @Override // com.bee7.sdk.common.Bee7
    public void setOnEnableChangeListener(OnEnableChangeListener listener) {
        if (this.onEnableChangeListeners == null) {
            this.onEnableChangeListeners = new ArrayList(1);
        }
        synchronized (this.onEnableChangeListeners) {
            this.onEnableChangeListeners.add(listener);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public boolean changeEnabled(boolean enabled) {
        com.bee7.sdk.common.util.Logger.debug(this.TAG, "changeEnabled " + enabled, new Object[0]);
        if (this.enabled == enabled) {
            return false;
        }
        this.enabled = enabled;
        return true;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void fireOnEnableChange() {
        if (this.onEnableChangeListeners != null) {
            synchronized (this.onEnableChangeListeners) {
                for (OnEnableChangeListener listener : this.onEnableChangeListeners) {
                    listener.onEnableChange(isEnabled());
                }
            }
        }
    }

    public State getState() {
        return this.state;
    }

    public void setState(State state) {
        this.state = state;
    }

    protected boolean isRefreshTime() {
        if (getConfiguration() == null || !getConfiguration().getLibVersion().equals("5.0.4")) {
            return true;
        }
        if (this.enabled && getConfiguration().getRefreshIntervalDays() > 0 && getConfiguration().getFetchTimestamp() > 0) {
            GregorianCalendar cal = new GregorianCalendar();
            GregorianCalendar prevCal = new GregorianCalendar();
            prevCal.setTimeInMillis(getConfiguration().getFetchTimestamp());
            if (cal.get(1) != prevCal.get(1) || cal.get(6) - prevCal.get(6) >= getConfiguration().getRefreshIntervalDays()) {
                return true;
            }
        }
        int refreshInterval = getConfiguration().getRefreshIntervalSeconds();
        if ((Utils.isDevBackendEnabled(this.context) || isTestModeEnabled()) && refreshInterval > 60) {
            refreshInterval = 60;
        }
        return System.currentTimeMillis() >= getConfiguration().getFetchTimestamp() + (((long) refreshInterval) * 1000);
    }

    protected void ensureNotStarted() {
        Assert.state(!this.started, "Must not be started");
    }

    public Context getContext() {
        return this.context;
    }

    @Override // com.bee7.sdk.common.Bee7
    public void setContext(Context context) {
        if (this.state == State.NONE) {
            this.context = context;
        }
    }

    public String getApiKey() {
        return this.apiKey;
    }

    @Override // com.bee7.sdk.common.Bee7
    public void setApiKey(String apiKey) {
        if (this.state == State.NONE) {
            this.apiKey = apiKey;
        }
    }

    public String getAdvertisingId() {
        return this.advertisingId;
    }

    public void setAdvertisingId(String advertisingId) {
        ensureNotStarted();
        this.advertisingId = advertisingId;
    }

    public boolean getAdvertisingOptOut() {
        return this.advertisingOptOut;
    }

    public void setAdvertisingOptOut(boolean selected) {
        ensureNotStarted();
        this.advertisingOptOut = selected;
    }

    @Override // com.bee7.sdk.common.Bee7
    public boolean isEnabled() {
        return this.enabled;
    }

    protected boolean isTestModeEnabled() {
        return Utils.hasText(this.testVendorId);
    }

    protected String getTestVendorId() {
        return this.testVendorId;
    }

    @Override // com.bee7.sdk.common.Bee7
    public void setTestVendorId(String testVendorId) {
        this.testVendorId = testVendorId;
        if (isTestModeEnabled()) {
            com.bee7.sdk.common.util.Logger.setLevel(com.bee7.sdk.common.util.Logger.Level.DEBUG);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public T getConfiguration() {
        return this.configuration;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void setConfiguration(T configuration) {
        this.configuration = configuration;
    }

    @Override // com.bee7.sdk.common.Bee7
    public void setAmazonPlatform() {
        this.platform = "ANDROID-AMAZON";
    }

    public String getPlatform() {
        return this.platform;
    }

    public boolean isProxyEnabled() {
        return this.proxyEnabled;
    }

    public void setProxyEnabled(boolean proxyEnabled) {
        this.proxyEnabled = proxyEnabled;
    }

    protected void retrieveAdvertisingInfo(boolean storeAdvertisingInfo, final TaskFeedback<Boolean> feedback) {
        this.worker.postRetrieveAdvertisingInfo(storeAdvertisingInfo, new TaskFeedback<AdvertisingIdClient.Info>() { // from class: com.bee7.sdk.common.AbstractBee7.1
            public static String safedk_AdvertisingIdClient$Info_getId_bf1a41a6e25f7451c57044637a1b33f7(AdvertisingIdClient.Info p0) {
                Logger.d("GoogleMobileAdsAdMob|SafeDK: Call> Lcom/google/android/gms/ads/identifier/AdvertisingIdClient$Info;->getId()Ljava/lang/String;");
                if (!DexBridge.isSDKEnabled(b.j)) {
                    return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
                }
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure(b.j, "Lcom/google/android/gms/ads/identifier/AdvertisingIdClient$Info;->getId()Ljava/lang/String;");
                String id = p0.getId();
                startTimeStats.stopMeasure("Lcom/google/android/gms/ads/identifier/AdvertisingIdClient$Info;->getId()Ljava/lang/String;");
                return id;
            }

            public static boolean safedk_AdvertisingIdClient$Info_isLimitAdTrackingEnabled_cdfec3fce844ac75639bce44e64d9f54(AdvertisingIdClient.Info p0) {
                Logger.d("GoogleMobileAdsAdMob|SafeDK: Call> Lcom/google/android/gms/ads/identifier/AdvertisingIdClient$Info;->isLimitAdTrackingEnabled()Z");
                if (!DexBridge.isSDKEnabled(b.j)) {
                    return false;
                }
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure(b.j, "Lcom/google/android/gms/ads/identifier/AdvertisingIdClient$Info;->isLimitAdTrackingEnabled()Z");
                boolean zIsLimitAdTrackingEnabled = p0.isLimitAdTrackingEnabled();
                startTimeStats.stopMeasure("Lcom/google/android/gms/ads/identifier/AdvertisingIdClient$Info;->isLimitAdTrackingEnabled()Z");
                return zIsLimitAdTrackingEnabled;
            }

            @Override // com.bee7.sdk.common.task.TaskFeedback
            public void onStart() {
                if (feedback != null) {
                    feedback.onStart();
                }
            }

            @Override // com.bee7.sdk.common.task.TaskFeedback
            public void onCancel() {
                com.bee7.sdk.common.util.Logger.debug(AbstractBee7.this.TAG, "No advertising ID", new Object[0]);
                if (feedback != null) {
                    feedback.onCancel();
                }
            }

            @Override // com.bee7.sdk.common.task.TaskFeedback
            public void onResults(AdvertisingIdClient.Info info) {
            }

            @Override // com.bee7.sdk.common.task.TaskFeedback
            public void onFinish(AdvertisingIdClient.Info info) {
                if (info != null) {
                    AbstractBee7.this.setAdvertisingId(safedk_AdvertisingIdClient$Info_getId_bf1a41a6e25f7451c57044637a1b33f7(info));
                    AbstractBee7.this.setAdvertisingOptOut(safedk_AdvertisingIdClient$Info_isLimitAdTrackingEnabled_cdfec3fce844ac75639bce44e64d9f54(info));
                    if (feedback != null) {
                        feedback.onFinish(true);
                        return;
                    }
                    return;
                }
                if (feedback != null) {
                    feedback.onFinish(false);
                }
                com.bee7.sdk.common.util.Logger.debug(AbstractBee7.this.TAG, "No advertising info", new Object[0]);
            }

            @Override // com.bee7.sdk.common.task.TaskFeedback
            public void onError(Exception ex) {
                com.bee7.sdk.common.util.Logger.debug(AbstractBee7.this.TAG, ex, "No advertising ID", new Object[0]);
                if (feedback != null) {
                    feedback.onError(ex);
                }
            }
        });
    }
}
