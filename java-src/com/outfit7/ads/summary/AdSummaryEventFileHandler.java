package com.outfit7.ads.summary;

import android.content.Context;
import com.outfit7.ads.interfaces.O7AdType;
import com.outfit7.funnetworks.analytics.bigquery.BigQueryEvent;
import com.outfit7.funnetworks.analytics.bigquery.BigQueryTracker;
import com.outfit7.funnetworks.grid.GridManager;
import com.outfit7.funnetworks.util.Logger;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import junit.framework.Assert;
import org.codehaus.jackson.annotate.JsonAutoDetect;
import org.codehaus.jackson.annotate.JsonMethod;
import org.codehaus.jackson.map.ObjectMapper;

/* JADX INFO: loaded from: classes3.dex */
public class AdSummaryEventFileHandler implements AdSummaryEventHandler {
    static final String SUMMARY_EVENT_FILE_NAME = "adSummary.json";
    static AdSummaryData adSummaryData;
    private static AdSummaryData preAdSummaryData;
    private BigQueryTracker mBigQueryTracker;
    private Context mContext;
    private static final String TAG = Logger.createTag(AdSummaryEventFileHandler.class);
    private static ObjectMapper mapper = safedk_ObjectMapper_setVisibility_19f4463a9026b852bb70c6f7bcece956(safedk_ObjectMapper_init_7a138a1b3d4f9aefe95a1c15bcc899fe(), safedk_getSField_JsonMethod_FIELD_a631b4decfd26f03cae77e198d197389(), safedk_getSField_JsonAutoDetect$Visibility_ANY_385e468291009967470ec340f5f0818d());
    private static boolean isInitialized = false;
    private boolean mFirstRun = true;
    private boolean alreadySent = false;

    public static ObjectMapper safedk_ObjectMapper_init_7a138a1b3d4f9aefe95a1c15bcc899fe() {
        com.safedk.android.utils.Logger.d("FasterXMLJackson|SafeDK: Call> Lorg/codehaus/jackson/map/ObjectMapper;-><init>()V");
        if (!DexBridge.isSDKEnabled("com.fasterxml.jackson")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.fasterxml.jackson", "Lorg/codehaus/jackson/map/ObjectMapper;-><init>()V");
        ObjectMapper objectMapper = new ObjectMapper();
        startTimeStats.stopMeasure("Lorg/codehaus/jackson/map/ObjectMapper;-><init>()V");
        return objectMapper;
    }

    public static Object safedk_ObjectMapper_readValue_f5323a1791e276c2f1e636fe622eb920(ObjectMapper p0, File p1, Class p2) throws IOException {
        com.safedk.android.utils.Logger.d("FasterXMLJackson|SafeDK: Call> Lorg/codehaus/jackson/map/ObjectMapper;->readValue(Ljava/io/File;Ljava/lang/Class;)Ljava/lang/Object;");
        if (!DexBridge.isSDKEnabled("com.fasterxml.jackson")) {
            return (AdSummaryData) DexBridge.generateEmptyObject("Lcom/outfit7/ads/summary/AdSummaryEventFileHandler$AdSummaryData;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.fasterxml.jackson", "Lorg/codehaus/jackson/map/ObjectMapper;->readValue(Ljava/io/File;Ljava/lang/Class;)Ljava/lang/Object;");
        Object value = p0.readValue(p1, (Class<Object>) p2);
        startTimeStats.stopMeasure("Lorg/codehaus/jackson/map/ObjectMapper;->readValue(Ljava/io/File;Ljava/lang/Class;)Ljava/lang/Object;");
        return value;
    }

    public static ObjectMapper safedk_ObjectMapper_setVisibility_19f4463a9026b852bb70c6f7bcece956(ObjectMapper p0, JsonMethod p1, JsonAutoDetect.Visibility p2) {
        com.safedk.android.utils.Logger.d("FasterXMLJackson|SafeDK: Call> Lorg/codehaus/jackson/map/ObjectMapper;->setVisibility(Lorg/codehaus/jackson/annotate/JsonMethod;Lorg/codehaus/jackson/annotate/JsonAutoDetect$Visibility;)Lorg/codehaus/jackson/map/ObjectMapper;");
        if (!DexBridge.isSDKEnabled("com.fasterxml.jackson")) {
            return (ObjectMapper) DexBridge.generateEmptyObject("Lorg/codehaus/jackson/map/ObjectMapper;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.fasterxml.jackson", "Lorg/codehaus/jackson/map/ObjectMapper;->setVisibility(Lorg/codehaus/jackson/annotate/JsonMethod;Lorg/codehaus/jackson/annotate/JsonAutoDetect$Visibility;)Lorg/codehaus/jackson/map/ObjectMapper;");
        ObjectMapper visibility = p0.setVisibility(p1, p2);
        startTimeStats.stopMeasure("Lorg/codehaus/jackson/map/ObjectMapper;->setVisibility(Lorg/codehaus/jackson/annotate/JsonMethod;Lorg/codehaus/jackson/annotate/JsonAutoDetect$Visibility;)Lorg/codehaus/jackson/map/ObjectMapper;");
        return visibility;
    }

    public static String safedk_ObjectMapper_writeValueAsString_8f4e7c3ebe769d9307f882c004652bf6(ObjectMapper p0, Object p1) throws IOException {
        com.safedk.android.utils.Logger.d("FasterXMLJackson|SafeDK: Call> Lorg/codehaus/jackson/map/ObjectMapper;->writeValueAsString(Ljava/lang/Object;)Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled("com.fasterxml.jackson")) {
            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.fasterxml.jackson", "Lorg/codehaus/jackson/map/ObjectMapper;->writeValueAsString(Ljava/lang/Object;)Ljava/lang/String;");
        String strWriteValueAsString = p0.writeValueAsString(p1);
        startTimeStats.stopMeasure("Lorg/codehaus/jackson/map/ObjectMapper;->writeValueAsString(Ljava/lang/Object;)Ljava/lang/String;");
        return strWriteValueAsString;
    }

    public static void safedk_ObjectMapper_writeValue_be72f8564f6523158f3835cede4b7e17(ObjectMapper p0, File p1, Object p2) throws IOException {
        com.safedk.android.utils.Logger.d("FasterXMLJackson|SafeDK: Call> Lorg/codehaus/jackson/map/ObjectMapper;->writeValue(Ljava/io/File;Ljava/lang/Object;)V");
        if (DexBridge.isSDKEnabled("com.fasterxml.jackson")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.fasterxml.jackson", "Lorg/codehaus/jackson/map/ObjectMapper;->writeValue(Ljava/io/File;Ljava/lang/Object;)V");
            p0.writeValue(p1, p2);
            startTimeStats.stopMeasure("Lorg/codehaus/jackson/map/ObjectMapper;->writeValue(Ljava/io/File;Ljava/lang/Object;)V");
        }
    }

    public static JsonAutoDetect.Visibility safedk_getSField_JsonAutoDetect$Visibility_ANY_385e468291009967470ec340f5f0818d() {
        com.safedk.android.utils.Logger.d("FasterXMLJackson|SafeDK: SField> Lorg/codehaus/jackson/annotate/JsonAutoDetect$Visibility;->ANY:Lorg/codehaus/jackson/annotate/JsonAutoDetect$Visibility;");
        if (!DexBridge.isSDKEnabled("com.fasterxml.jackson")) {
            return (JsonAutoDetect.Visibility) DexBridge.generateEmptyObject("Lorg/codehaus/jackson/annotate/JsonAutoDetect$Visibility;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.fasterxml.jackson", "Lorg/codehaus/jackson/annotate/JsonAutoDetect$Visibility;->ANY:Lorg/codehaus/jackson/annotate/JsonAutoDetect$Visibility;");
        JsonAutoDetect.Visibility visibility = JsonAutoDetect.Visibility.ANY;
        startTimeStats.stopMeasure("Lorg/codehaus/jackson/annotate/JsonAutoDetect$Visibility;->ANY:Lorg/codehaus/jackson/annotate/JsonAutoDetect$Visibility;");
        return visibility;
    }

    public static JsonMethod safedk_getSField_JsonMethod_FIELD_a631b4decfd26f03cae77e198d197389() {
        com.safedk.android.utils.Logger.d("FasterXMLJackson|SafeDK: SField> Lorg/codehaus/jackson/annotate/JsonMethod;->FIELD:Lorg/codehaus/jackson/annotate/JsonMethod;");
        if (!DexBridge.isSDKEnabled("com.fasterxml.jackson")) {
            return (JsonMethod) DexBridge.generateEmptyObject("Lorg/codehaus/jackson/annotate/JsonMethod;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.fasterxml.jackson", "Lorg/codehaus/jackson/annotate/JsonMethod;->FIELD:Lorg/codehaus/jackson/annotate/JsonMethod;");
        JsonMethod jsonMethod = JsonMethod.FIELD;
        startTimeStats.stopMeasure("Lorg/codehaus/jackson/annotate/JsonMethod;->FIELD:Lorg/codehaus/jackson/annotate/JsonMethod;");
        return jsonMethod;
    }

    @Override // com.outfit7.ads.summary.AdSummaryEventHandler
    public void init(BigQueryTracker bigQueryTracker, Context context) {
        if (isInitialized) {
            Logger.warning(TAG, "Already initialized");
            return;
        }
        this.mBigQueryTracker = bigQueryTracker;
        this.mContext = context;
        if (adSummaryData == null) {
            adSummaryData = getAdSummaryDataFromFile(context);
            preAdSummaryData = adSummaryData;
        }
        if (adSummaryData != null) {
            this.mFirstRun = false;
        }
        adSummaryData = new AdSummaryData();
        isInitialized = true;
    }

    @Override // com.outfit7.ads.summary.AdSummaryEventHandler
    public void onRequest(O7AdType o7AdType, String partner) {
        Assert.assertTrue("'init()' must be called before the call to this method", isInitialized);
        sendAdSummary();
        adSummaryData.receivedNewEvent(o7AdType, partner, Event.REQUEST);
    }

    @Override // com.outfit7.ads.summary.AdSummaryEventHandler
    public void onLoad(O7AdType o7AdType, String partner) {
        Assert.assertTrue("'init()' must be called before the call to this method", isInitialized);
        sendAdSummary();
        adSummaryData.receivedNewEvent(o7AdType, partner, Event.LOAD);
    }

    @Override // com.outfit7.ads.summary.AdSummaryEventHandler
    public void onImpression(O7AdType o7AdType, String partner) {
        Assert.assertTrue("'init()' must be called before the call to this method", isInitialized);
        sendAdSummary();
        adSummaryData.receivedNewEvent(o7AdType, partner, Event.IMPRESSION);
    }

    @Override // com.outfit7.ads.summary.AdSummaryEventHandler
    public void onClick(O7AdType o7AdType, String partner) {
        Assert.assertTrue("'init()' must be called before the call to this method", isInitialized);
        sendAdSummary();
        adSummaryData.receivedNewEvent(o7AdType, partner, Event.CLICK);
    }

    @Override // com.outfit7.ads.summary.AdSummaryEventHandler
    public void onReward(O7AdType o7AdType, String partner) {
        Assert.assertTrue("'init()' must be called before the call to this method", isInitialized);
        sendAdSummary();
        adSummaryData.receivedNewEvent(o7AdType, partner, Event.REWARD);
    }

    @Override // com.outfit7.ads.summary.AdSummaryEventHandler
    public void saveAdSummaryData() {
        Assert.assertTrue("'init()' must be called before the call to this method", isInitialized);
        try {
            safedk_ObjectMapper_writeValue_be72f8564f6523158f3835cede4b7e17(mapper, new File(this.mContext.getFilesDir(), SUMMARY_EVENT_FILE_NAME), adSummaryData);
        } catch (IOException e) {
            Logger.error(TAG, "Unable to save adSummaryData object to file", (Throwable) e);
        }
    }

    private void sendAdSummary() {
        if (this.mBigQueryTracker == null) {
            Logger.warning(TAG, "BigQueryTracker is null. Unable to send event 'ad-summary'");
            return;
        }
        if (this.mContext == null) {
            Logger.warning(TAG, "Context is null. Unable to send event 'ad-summary'");
            return;
        }
        if (this.alreadySent) {
            Logger.warning(TAG, "Event already sent for this session. Skipping send send event 'ad-summary'");
            return;
        }
        AdSummaryData toSent = adSummaryData;
        if (preAdSummaryData != null) {
            toSent = preAdSummaryData;
        }
        String dataString = adSummaryDataToJsonString(toSent);
        BigQueryEvent.Builder bqEvent = BigQueryEvent.Builder.createBuilder("ad-summary", "ad-summary");
        bqEvent.setElapsedTime(GridManager.getGts(this.mContext));
        bqEvent.setCustomData(dataString);
        if (this.mFirstRun) {
            bqEvent.setP3(1L);
        }
        this.mBigQueryTracker.addEvent(bqEvent.build(this.mContext), true);
        boolean result = this.mBigQueryTracker.sendEventsToBackend(false, true);
        this.alreadySent = true;
        if (!result) {
            Logger.warning(TAG, "Unable to send event 'ad-summary'. Check logs with TAG: 'BigQueryTracker' for details");
        }
    }

    AdSummaryData getAdSummaryDataFromFile(Context context) {
        File file = new File(context.getFilesDir(), SUMMARY_EVENT_FILE_NAME);
        if (file.exists()) {
            try {
                return (AdSummaryData) safedk_ObjectMapper_readValue_f5323a1791e276c2f1e636fe622eb920(mapper, file, AdSummaryData.class);
            } catch (IOException e) {
                Logger.error(TAG, "Unable to get stored ad summary from file '%s'", SUMMARY_EVENT_FILE_NAME, e);
            }
        }
        Logger.debug(TAG, "No stored ad summary from file '%s'", (Object) SUMMARY_EVENT_FILE_NAME);
        return null;
    }

    private String adSummaryDataToJsonString(AdSummaryData data) {
        if (data != null) {
            try {
                return safedk_ObjectMapper_writeValueAsString_8f4e7c3ebe769d9307f882c004652bf6(mapper, data);
            } catch (IOException e) {
                Logger.error(TAG, "Unable to convert adSummaryData object to json string", (Throwable) e);
            }
        }
        return null;
    }

    static class AdSummaryData {
        private HashMap<String, long[]> banner = new HashMap<>();
        private HashMap<String, long[]> interstitial = new HashMap<>();
        private HashMap<String, long[]> video = new HashMap<>();
        private HashMap<String, long[]> floater = new HashMap<>();
        private HashMap<String, long[]> nativeAd = new HashMap<>();

        AdSummaryData() {
        }

        void receivedNewEvent(O7AdType o7AdType, String partner, Event event) {
            Logger.debug(AdSummaryEventFileHandler.TAG, "%s type: '%s' partner: '%s'", event.name(), o7AdType.name(), partner);
            HashMap<String, long[]> map = getMApFromAdType(o7AdType);
            if (map == null) {
                Logger.warning(AdSummaryEventFileHandler.TAG, "Unknown O7AdType: '%s'", (Object) o7AdType.name());
                return;
            }
            if (!map.containsKey(partner)) {
                map.put(partner, new long[Event.values().length]);
            }
            long[] dataArray = map.get(partner);
            synchronized (dataArray) {
                int i = event.idx;
                dataArray[i] = dataArray[i] + 1;
            }
        }

        private HashMap<String, long[]> getMApFromAdType(O7AdType o7AdType) {
            switch (o7AdType) {
                case BANNER:
                    return this.banner;
                case INTERSTITIAL:
                    return this.interstitial;
                case REWARDED:
                    return this.video;
                case FLOATER:
                    return this.floater;
                case NATIVE_AD:
                    return this.nativeAd;
                default:
                    return null;
            }
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    enum Event {
        REQUEST(0),
        LOAD(1),
        IMPRESSION(2),
        CLICK(3),
        REWARD(4);

        public int idx;

        Event(int idx) {
            this.idx = idx;
        }
    }
}
