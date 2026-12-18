package com.outfit7.funnetworks.analytics.bigquery;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.net.Uri;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import com.google.android.exoplayer2.DefaultRenderersFactory;
import com.hyprmx.android.sdk.ApiHelperImpl;
import com.mintegral.msdk.base.entity.CampaignEx;
import com.outfit7.funnetworks.FunNetworks;
import com.outfit7.funnetworks.analytics.bigquery.db.BigQueryEventDatabase;
import com.outfit7.funnetworks.exceptions.NonFatalReporting;
import com.outfit7.funnetworks.repackaged.com.google.common.base.Preconditions;
import com.outfit7.funnetworks.signature.Signature;
import com.outfit7.funnetworks.signature.SignatureType;
import com.outfit7.funnetworks.util.MyHttpResponse;
import com.outfit7.funnetworks.util.RESTClient;
import com.outfit7.funnetworks.util.Util;
import com.outfit7.talkingfriends.db.DatabaseExecuteCallback;
import com.outfit7.talkingfriends.task.HandlerTaskFeedbackWrapper;
import com.outfit7.talkingfriends.task.TaskFeedback;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import org.json.JSONArray;
import org.json.JSONObject;
import org.springframework.util.StringUtils;

/* JADX INFO: loaded from: classes4.dex */
public class BigQueryWorker {
    private static final long DATABASE_CLOSE_AFTER_MS = 60000;
    public static boolean DEBUG = false;
    private static final String HANDLER_NAME = "BigQueryWorker";
    private static final int SEND_TIMEOUT_MS = 20000;
    private static final String TAG = "BigQueryWorker";
    private final Context context;
    private BigQueryEventDatabase database;
    private Runnable dbCloser;
    private Handler handler;
    private long pendingEventCount;
    private Runnable sender;
    private String urlOverride;

    public static boolean safedk_StringUtils_hasText_fca8dcaafc929fb2150366c1726830aa(String p0) {
        Logger.d("SpringFramework|SafeDK: Call> Lorg/springframework/util/StringUtils;->hasText(Ljava/lang/String;)Z");
        if (!DexBridge.isSDKEnabled("org.springframework")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("org.springframework", "Lorg/springframework/util/StringUtils;->hasText(Ljava/lang/String;)Z");
        boolean zHasText = StringUtils.hasText(p0);
        startTimeStats.stopMeasure("Lorg/springframework/util/StringUtils;->hasText(Ljava/lang/String;)Z");
        return zHasText;
    }

    static /* synthetic */ long access$008(BigQueryWorker x0) {
        long j = x0.pendingEventCount;
        x0.pendingEventCount = 1 + j;
        return j;
    }

    /* JADX INFO: loaded from: classes2.dex */
    private class BackendUrl {
        private String baseUrl;
        private boolean fellBackToDefaultUrl;
        private boolean isFallbackUrl;

        public BackendUrl(String baseUrl, boolean isFallbackUrl, boolean fellBackToDefaultUrl) {
            this.baseUrl = baseUrl;
            this.isFallbackUrl = isFallbackUrl;
            this.fellBackToDefaultUrl = fellBackToDefaultUrl;
        }
    }

    public BigQueryWorker(Context context) {
        this.context = context;
        Preconditions.checkNotNull(context, "context must not be null");
    }

    public void init() {
        HandlerThread handlerThread = new HandlerThread("BigQueryWorker", 10);
        handlerThread.start();
        Looper looper = handlerThread.getLooper();
        this.handler = new Handler(looper);
        this.database = new BigQueryEventDatabase(this.context);
        this.dbCloser = new Runnable() { // from class: com.outfit7.funnetworks.analytics.bigquery.BigQueryWorker.1
            @Override // java.lang.Runnable
            public void run() {
                BigQueryWorker.this.getDatabase().close();
                com.outfit7.funnetworks.util.Logger.debug("BigQueryWorker", "Database closed");
            }
        };
        postReadPendingEventCount();
    }

    private void postReadPendingEventCount() {
        dbCloseStop();
        Runnable runnable = new Runnable() { // from class: com.outfit7.funnetworks.analytics.bigquery.BigQueryWorker.2
            @Override // java.lang.Runnable
            public void run() {
                BigQueryWorker.this.getDatabase().executeInTransaction(new DatabaseExecuteCallback<Void>() { // from class: com.outfit7.funnetworks.analytics.bigquery.BigQueryWorker.2.1
                    @Override // com.outfit7.talkingfriends.db.DatabaseExecuteCallback
                    public Void doInDatabase(SQLiteDatabase db) {
                        BigQueryWorker.this.pendingEventCount = BigQueryWorker.this.getDatabase().getBigQueryEventTable().countAll(db);
                        return null;
                    }
                });
                BigQueryWorker.this.dbCloseStart();
            }
        };
        this.handler.postDelayed(runnable, DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS);
    }

    public void postAddEvent(BigQueryEvent bqEvent) {
        postAddEvent(bqEvent, null);
    }

    public void postAddEvent(final BigQueryEvent bqEvent, TaskFeedback<Long> onEventAdded) {
        final HandlerTaskFeedbackWrapper feedbackWrapper;
        dbCloseStop();
        if (onEventAdded != null) {
            feedbackWrapper = new HandlerTaskFeedbackWrapper(onEventAdded, this.handler);
        } else {
            feedbackWrapper = null;
        }
        Runnable saver = new Runnable() { // from class: com.outfit7.funnetworks.analytics.bigquery.BigQueryWorker.3
            @Override // java.lang.Runnable
            public void run() {
                try {
                    BigQueryWorker.this.addEvent(bqEvent);
                    if (feedbackWrapper != null) {
                        feedbackWrapper.onFinish(Long.valueOf(BigQueryWorker.this.pendingEventCount));
                    }
                    BigQueryWorker.this.dbCloseStart();
                } catch (Exception e) {
                    NonFatalReporting.postNonFatalException(e);
                }
            }
        };
        this.handler.post(saver);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addEvent(final BigQueryEvent bqEvent) {
        getDatabase().executeInTransaction(new DatabaseExecuteCallback<Void>() { // from class: com.outfit7.funnetworks.analytics.bigquery.BigQueryWorker.4
            @Override // com.outfit7.talkingfriends.db.DatabaseExecuteCallback
            public Void doInDatabase(SQLiteDatabase db) {
                BigQueryWorker.this.getDatabase().getBigQueryEventTable().add(db, bqEvent);
                BigQueryWorker.access$008(BigQueryWorker.this);
                return null;
            }
        });
    }

    public void postSendEvents(TaskFeedback<Long> onEventsSent) {
        postSendEvents(false, onEventsSent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void postSendEvents(final boolean useFallbackUrl, TaskFeedback<Long> onEventsSent) {
        final HandlerTaskFeedbackWrapper feedbackWrapper;
        dbCloseStop();
        if (this.sender != null) {
            this.handler.removeCallbacks(this.sender);
        }
        if (onEventsSent != null) {
            feedbackWrapper = new HandlerTaskFeedbackWrapper(onEventsSent, this.handler);
        } else {
            feedbackWrapper = null;
        }
        this.sender = new Runnable() { // from class: com.outfit7.funnetworks.analytics.bigquery.BigQueryWorker.5
            @Override // java.lang.Runnable
            public void run() {
                BackendUrl backendUrl = BigQueryWorker.this.getEventsBaseUrl(useFallbackUrl);
                try {
                    boolean eventsSent = BigQueryWorker.this.sendEvents(backendUrl);
                    if (feedbackWrapper != null) {
                        if (eventsSent) {
                            feedbackWrapper.onFinish(Long.valueOf(BigQueryWorker.this.pendingEventCount));
                        } else {
                            feedbackWrapper.onCancel();
                        }
                    }
                } catch (BigQueryEventSendException e) {
                    if (!useFallbackUrl && !backendUrl.isFallbackUrl) {
                        com.outfit7.funnetworks.util.Logger.warning("BigQueryWorker", "Sending to BE failed; retrying with fallback URL");
                        BigQueryWorker.this.postSendEvents(true, feedbackWrapper);
                        return;
                    } else if (feedbackWrapper != null) {
                        feedbackWrapper.onError(e);
                    }
                } catch (Exception e2) {
                    NonFatalReporting.postNonFatalException(e2);
                    return;
                }
                BigQueryWorker.this.dbCloseStart();
            }
        };
        this.handler.post(this.sender);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean sendEvents(final BackendUrl backendUrl) {
        return ((Boolean) getDatabase().executeInTransaction(new DatabaseExecuteCallback<Boolean>() { // from class: com.outfit7.funnetworks.analytics.bigquery.BigQueryWorker.6
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.outfit7.talkingfriends.db.DatabaseExecuteCallback
            public Boolean doInDatabase(SQLiteDatabase db) {
                if (!FunNetworks.isUidAvailable()) {
                    com.outfit7.funnetworks.util.Logger.debug("BigQueryWorker", "Not sending events; uid null");
                    return false;
                }
                List<BigQueryEvent> events = BigQueryWorker.this.getDatabase().getBigQueryEventTable().load(db);
                if (events == null || events.size() == 0) {
                    com.outfit7.funnetworks.util.Logger.debug("BigQueryWorker", "Not sending events; no new events");
                    return false;
                }
                com.outfit7.funnetworks.util.Logger.debug("BigQueryWorker", "Sending events to backend...");
                com.outfit7.funnetworks.util.Logger.verbose("BigQueryWorker", "* Got %s new events", (Object) Integer.valueOf(events.size()));
                if (BigQueryWorker.DEBUG) {
                    for (BigQueryEvent event : events) {
                        com.outfit7.funnetworks.util.Logger.verbose("BigQueryWorker", "* %s", (Object) event);
                    }
                }
                try {
                    BigQueryWorker.this.sendToBe(events, backendUrl);
                    com.outfit7.funnetworks.util.Logger.debug("BigQueryWorker", "Events sent successfully");
                    BigQueryWorker.this.getDatabase().getBigQueryEventTable().delete(events, db);
                    BigQueryWorker.this.pendingEventCount -= (long) events.size();
                    if (BigQueryWorker.this.pendingEventCount < 0) {
                        com.outfit7.funnetworks.util.Logger.error("BigQueryWorker", "pendingEventCount < 0 = %s", (Object) Long.valueOf(BigQueryWorker.this.pendingEventCount));
                        BigQueryWorker.this.pendingEventCount = 0L;
                    }
                    com.outfit7.funnetworks.util.Logger.verbose("BigQueryWorker", "%s events cleared", (Object) Integer.valueOf(events.size()));
                    return true;
                } catch (Exception e) {
                    com.outfit7.funnetworks.util.Logger.error("BigQueryWorker", "Cannot send events to backend", (Throwable) e);
                    throw new BigQueryEventSendException(e);
                }
            }
        })).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void sendToBe(List<BigQueryEvent> events, BackendUrl backendUrl) throws Exception {
        JSONArray eventsJ = new JSONArray();
        for (BigQueryEvent event : events) {
            JSONObject eventJ = new JSONObject(event.data);
            eventJ.put("seqNum", event.sequenceNumber);
            eventsJ.put(eventJ);
        }
        String platform = FunNetworks.getPlatformUrlPath();
        String udid = Util.getUID();
        long timestamp = System.currentTimeMillis();
        String signature = Util.SHA1(Signature.getSignature(SignatureType.EVENT, timestamp, this.context));
        Uri.Builder builder = new Uri.Builder();
        builder.appendQueryParameter(ApiHelperImpl.PARAM_UID, udid).appendQueryParameter(CampaignEx.JSON_KEY_ST_TS, timestamp + "").appendQueryParameter("s", signature).appendQueryParameter("platform", platform).appendQueryParameter("appId", FunNetworks.getPackageName()).appendQueryParameter("appVersion", FunNetworks.getVersion()).appendQueryParameter("cc", Util.getCountryCode(this.context)).appendQueryParameter("etid", Util.getAppToken(this.context));
        if (backendUrl.fellBackToDefaultUrl) {
            builder.appendQueryParameter("f", "true");
        }
        if (FunNetworks.getAccountId() != null) {
            builder.appendQueryParameter("acId", FunNetworks.getAccountId());
        }
        String url = backendUrl.baseUrl + builder.build().toString();
        String data = eventsJ.toString();
        com.outfit7.funnetworks.util.Logger.verbose("BigQueryWorker", "REST post: %s\nwith body: %s", url, data);
        Map<String, String> headers = new TreeMap<>();
        headers.put("Content-Type", "application/json");
        MyHttpResponse response = RESTClient.getResponse(url, data, RESTClient.RequestType.POST, FunNetworks.getUserAgent(), new StringBuilder(), 20000, headers);
        int responseCode = response.getResponseCode();
        String responseMessage = response.getResponseMessage();
        response.closeConnection();
        com.outfit7.funnetworks.util.Logger.verbose("BigQueryWorker", "REST response code: %s, with reason: %s", Integer.valueOf(responseCode), responseMessage);
        if (responseCode != 200) {
            com.outfit7.funnetworks.util.Logger.error("BigQueryWorker", "Check signature magic (file 'assets/signature.json')");
            throw new Exception("BigQueryWorker Error in response: code: " + responseCode + ", msg: " + responseMessage);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public BackendUrl getEventsBaseUrl(boolean useFallbackUrl) {
        if (!useFallbackUrl && safedk_StringUtils_hasText_fca8dcaafc929fb2150366c1726830aa(this.urlOverride)) {
            return new BackendUrl(this.urlOverride, false, false);
        }
        Uri.Builder builder = new Uri.Builder();
        builder.scheme("https").authority(FunNetworks.replaceApps2Maybe("apps.outfit7.com", FunNetworks.getBaseUrl(this.context), this.context)).appendPath("rest").appendPath("data").appendPath("1").appendPath("events");
        Uri uri = builder.build();
        com.outfit7.funnetworks.util.Logger.debug("BigQueryWorker", "builder sends events to: %s", (Object) uri);
        return new BackendUrl(uri.toString(), true, safedk_StringUtils_hasText_fca8dcaafc929fb2150366c1726830aa(this.urlOverride));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void dbCloseStart() {
        this.handler.postDelayed(this.dbCloser, 60000L);
    }

    private void dbCloseStop() {
        this.handler.removeCallbacks(this.dbCloser);
    }

    public BigQueryEventDatabase getDatabase() {
        return this.database;
    }

    public long getPendingEventCount() {
        return this.pendingEventCount;
    }

    public String getUrlOverride() {
        return this.urlOverride;
    }

    public void setUrlOverride(String urlOverride) {
        this.urlOverride = urlOverride;
        com.outfit7.funnetworks.util.Logger.debug("BigQueryWorker", "setUrlOverride sends events to: %s", (Object) this.urlOverride);
    }
}
