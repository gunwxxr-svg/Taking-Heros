package com.bee7.sdk.publisher;

import android.content.Context;
import android.content.SharedPreferences;
import com.bee7.sdk.common.util.SharedPreferencesHelper;
import com.bee7.sdk.common.util.Utils;
import com.ironsource.sdk.constants.Constants;
import com.outfit7.talkingfriends.InterstitialTransitionScene;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.Bee7FilesBridge;
import com.safedk.android.utils.Logger;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.BufferedReader;
import java.io.File;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.StringReader;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class AppMetricsHelper {
    private static final String CACHE_LOCAL_DIR = ".Bee7PublisherMetricsCache";
    private static final String PREF_APP_METRICS_ENGAGE_DATA = "bee7AppMetricsEngageData";
    private static final String PREF_APP_METRICS_ENGAGE_FAIL = "bee7AppMetricsEngageFail";
    private static final String PREF_APP_METRICS_ENGAGE_TS = "bee7AppMetricsEngageTs";
    private static final String PREF_APP_METRICS_PUBLISHER_INACTIVE = "bee7AppMetricsPublisherInActive";
    private static final String PREF_APP_METRICS_PUBLISHER_TS = "bee7AppMetricsPublisherTs";
    private static final String PREF_APP_METRICS_STATE = "bee7AppMetricsState";
    private static final String PREF_APP_METRICS_SYNC_DATA = "bee7AppMetricsSyncData";
    private static final String PREF_APP_METRICS_URL_TS = "bee7AppMetricsUrlTs";
    private static int oneHour;
    private boolean failedToConnect;
    private PublisherConfiguration.AppMetricsConfig mConfig;
    private Context mContext;
    private boolean mIsSvc;
    private String mLoadedListMd5;
    private long mLoadedListTs;
    private boolean publisherInActive;
    private final String TAG = getClass().getName();
    private List<String> whiteList = new ArrayList();
    private List<String> blackList = new ArrayList();
    private List<String> blackXList = new ArrayList();
    private List<String> stateList = new ArrayList();
    private List<String> engageList = new ArrayList();

    static {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/sdk/publisher/AppMetricsHelper;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.bee7")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.bee7", "Lcom/bee7/sdk/publisher/AppMetricsHelper;-><clinit>()V");
            safedk_AppMetricsHelper_clinit_d5cc1323ced0b24439e3f721a2a3ac0a();
            startTimeStats.stopMeasure("Lcom/bee7/sdk/publisher/AppMetricsHelper;-><clinit>()V");
        }
    }

    public class Result {
        public int daysAvailable;
        public long sessionCount;
        public long sessionDuration;
        public float weight;

        public Result() {
            this.sessionCount = -1L;
            this.sessionDuration = -1L;
            this.daysAvailable = 1;
            this.weight = 1.0f;
        }

        public Result(long count, long duration, int days, float weight) {
            this.sessionCount = count;
            this.sessionDuration = duration;
            this.daysAvailable = days;
            this.weight = weight;
        }
    }

    static void safedk_AppMetricsHelper_clinit_d5cc1323ced0b24439e3f721a2a3ac0a() {
        oneHour = 3600000;
    }

    public AppMetricsHelper(Context ctx, boolean isSvc) {
        this.mContext = ctx;
        this.mIsSvc = isSvc;
        this.blackList.add("");
        this.mLoadedListTs = 0L;
        this.mLoadedListMd5 = "";
        this.failedToConnect = false;
        if (this.mContext.getSharedPreferences(PREF_APP_METRICS_ENGAGE_FAIL, 0).contains(Constants.ParametersKeys.FAILED)) {
            this.failedToConnect = true;
        }
        this.publisherInActive = false;
        if (this.mContext.getSharedPreferences(PREF_APP_METRICS_PUBLISHER_INACTIVE, 0).contains("inactive")) {
            this.publisherInActive = true;
        }
    }

    public void setConfig(PublisherConfiguration.AppMetricsConfig cfg) {
        com.bee7.sdk.common.util.Logger.debug(this.TAG, "setConfig {0}", cfg.toString());
        this.mConfig = cfg;
    }

    public boolean isAppWhiteListed(String appId) {
        String appIdL = appId.toLowerCase();
        if (this.stateList != null && !this.stateList.isEmpty()) {
            for (String pckg : this.stateList) {
                if (appIdL.startsWith(pckg)) {
                    return true;
                }
            }
        }
        if (this.whiteList != null && !this.whiteList.isEmpty()) {
            for (String pckg2 : this.whiteList) {
                if (appIdL.startsWith(pckg2)) {
                    return true;
                }
            }
        }
        if (this.engageList != null && !this.engageList.isEmpty()) {
            for (String pckg3 : this.engageList) {
                if (appIdL.startsWith(pckg3)) {
                    return true;
                }
            }
        }
        return false;
    }

    public boolean isAppBlackListed(String appId) {
        String appIdL = appId.toLowerCase();
        if (this.blackList != null && !this.blackList.isEmpty()) {
            for (String pckg : this.blackList) {
                if (appIdL.startsWith(pckg)) {
                    return true;
                }
            }
        }
        if (this.blackXList != null && !this.blackXList.isEmpty()) {
            for (String pckg2 : this.blackXList) {
                if (appIdL.contains(pckg2)) {
                    return true;
                }
            }
        }
        return false;
    }

    public boolean isAppReengageListed(String appId) {
        if (this.engageList != null && !this.engageList.isEmpty()) {
            String appIdL = appId.toLowerCase();
            for (String pckg : this.engageList) {
                if (appIdL.startsWith(pckg)) {
                    return true;
                }
            }
        }
        return false;
    }

    public void checkAppList(PublisherBackendCommunication pbc) throws Exception {
        if (this.mConfig != null) {
            File cacheDir = new File(this.mContext.getCacheDir(), CACHE_LOCAL_DIR + (this.mIsSvc ? "Svc" : "App"));
            if (!Bee7FilesBridge.fileExists(cacheDir)) {
                Bee7FilesBridge.fileMkdirs(cacheDir);
            }
            String amUrlTs = PREF_APP_METRICS_URL_TS + (this.mIsSvc ? "Svc" : "App");
            if (this.mLoadedListTs == 0) {
                boolean localListLoaded = false;
                if (this.mContext.getSharedPreferences(amUrlTs, 0).contains("mLoadedListTs") && this.mContext.getSharedPreferences(amUrlTs, 0).contains("mLoadedListUrl") && this.mContext.getSharedPreferences(amUrlTs, 0).contains("mLoadedListMD5")) {
                    this.mLoadedListTs = this.mContext.getSharedPreferences(amUrlTs, 0).getLong("mLoadedListTs", 0L);
                    String loadedListUrl = this.mContext.getSharedPreferences(amUrlTs, 0).getString("mLoadedListUrl", "");
                    String loadedListMD5 = this.mContext.getSharedPreferences(amUrlTs, 0).getString("mLoadedListMD5", "");
                    com.bee7.sdk.common.util.Logger.debug(this.TAG, "Loaded monitor list {0}", Long.valueOf(this.mLoadedListTs));
                    File listFile = new File(cacheDir, md5(loadedListUrl));
                    if (Bee7FilesBridge.fileExists(listFile)) {
                        com.bee7.sdk.common.util.Logger.debug(this.TAG, "Reading monitor list", new Object[0]);
                        byte[] data = readFromDisk(listFile);
                        if (data != null) {
                            com.bee7.sdk.common.util.Logger.debug(this.TAG, "Parsing monitor list", new Object[0]);
                            this.mLoadedListMd5 = md5(new String(data, "UTF-8"));
                            if (this.mLoadedListMd5.equals(loadedListMD5)) {
                                parseMonitorList(data);
                                localListLoaded = true;
                            } else {
                                com.bee7.sdk.common.util.Logger.debug(this.TAG, "MD5 mismatch for local monitor list {0}", listFile.toString());
                                this.mLoadedListMd5 = "";
                            }
                        } else {
                            com.bee7.sdk.common.util.Logger.debug(this.TAG, "Missing data in local monitor list {0}", listFile.toString());
                        }
                    } else {
                        com.bee7.sdk.common.util.Logger.debug(this.TAG, "Missing local monitor list {0}", listFile.toString());
                    }
                }
                if (!localListLoaded) {
                    com.bee7.sdk.common.util.Logger.debug(this.TAG, "Loading built in metrics list", new Object[0]);
                    List<String> listS = AppMetricsHelperList.getList();
                    if (listS != null && !listS.isEmpty()) {
                        parseMonitorList(listS);
                        com.bee7.sdk.common.util.Logger.debug(this.TAG, "Loaded built in metrics list", new Object[0]);
                        this.mLoadedListTs = AppMetricsHelperList.ts;
                        this.mLoadedListMd5 = AppMetricsHelperList.md5;
                        if (!this.mContext.getSharedPreferences(amUrlTs, 0).contains("mLoadedListTs") || this.mContext.getSharedPreferences(amUrlTs, 0).contains("mLoadedListMD5")) {
                            String wlData = "built in;" + this.mLoadedListTs + ";" + this.mLoadedListMd5;
                            SharedPreferencesHelper.addProcWhiteListData(this.mContext, wlData);
                        }
                        this.mContext.getSharedPreferences(amUrlTs, 0).edit().putLong("mLoadedListTs", this.mLoadedListTs).commit();
                        this.mContext.getSharedPreferences(amUrlTs, 0).edit().putString("mLoadedListMD5", this.mLoadedListMd5).commit();
                    }
                }
            }
            if (this.mLoadedListTs != this.mConfig.getMonitorListUrlTimestamp() || !this.mLoadedListMd5.equals(this.mConfig.getMonitorListUrlMD5())) {
                com.bee7.sdk.common.util.Logger.debug(this.TAG, "Missmatch for metrics list file ts: {0} {1}", Long.valueOf(this.mLoadedListTs), Long.valueOf(this.mConfig.getMonitorListUrlTimestamp()));
                com.bee7.sdk.common.util.Logger.debug(this.TAG, "Missmatch for metrics list file md5: {0} {1}", this.mLoadedListMd5, this.mConfig.getMonitorListUrlMD5());
                int delayHours = this.mContext.getSharedPreferences(amUrlTs, 0).getInt("mDelayHours", 1);
                if (this.mContext.getSharedPreferences(amUrlTs, 0).contains("mLoadedListFetchTs")) {
                    long fetchTs = this.mContext.getSharedPreferences(amUrlTs, 0).getLong("mLoadedListFetchTs", 0L);
                    if (fetchTs > System.currentTimeMillis() - ((long) (oneHour * delayHours))) {
                        com.bee7.sdk.common.util.Logger.debug(this.TAG, "Metrics list fetched less then hour ago {0}", Integer.valueOf(delayHours));
                        return;
                    }
                }
                if (Utils.isOnline(this.mContext) && Utils.hasText(this.mConfig.getMonitorListUrl())) {
                    if (delayHours < 24) {
                        this.mContext.getSharedPreferences(amUrlTs, 0).edit().putInt("mDelayHours", delayHours * 2).commit();
                    }
                    this.mContext.getSharedPreferences(amUrlTs, 0).edit().putLong("mLoadedListFetchTs", System.currentTimeMillis()).commit();
                    byte[] data2 = pbc.fetchAppMetricsList(this.mConfig.getMonitorListUrl());
                    if (data2 != null) {
                        this.mLoadedListMd5 = md5(new String(data2, "UTF-8"));
                        if (this.mLoadedListMd5.equals(this.mConfig.getMonitorListUrlMD5())) {
                            com.bee7.sdk.common.util.Logger.debug(this.TAG, "Processing monitor list", new Object[0]);
                            File listFile2 = new File(cacheDir, md5(this.mConfig.getMonitorListUrl()));
                            com.bee7.sdk.common.util.Logger.debug(this.TAG, "Storing monitor list", new Object[0]);
                            storeToDisk(listFile2, data2);
                            com.bee7.sdk.common.util.Logger.debug(this.TAG, "Parsing monitor list", new Object[0]);
                            parseMonitorList(data2);
                            this.mContext.getSharedPreferences(amUrlTs, 0).edit().putInt("mDelayHours", 1).commit();
                            this.mLoadedListTs = this.mConfig.getMonitorListUrlTimestamp();
                            String wlData2 = this.mConfig.getMonitorListUrl() + ";" + this.mLoadedListTs + ";" + this.mLoadedListMd5;
                            SharedPreferencesHelper.addProcWhiteListData(this.mContext, wlData2);
                            this.mContext.getSharedPreferences(amUrlTs, 0).edit().putLong("mLoadedListTs", this.mLoadedListTs).commit();
                            this.mContext.getSharedPreferences(amUrlTs, 0).edit().putString("mLoadedListUrl", this.mConfig.getMonitorListUrl()).commit();
                            this.mContext.getSharedPreferences(amUrlTs, 0).edit().putString("mLoadedListMD5", this.mLoadedListMd5).commit();
                            return;
                        }
                        com.bee7.sdk.common.util.Logger.debug(this.TAG, "MD5 mismatch for monitor list", new Object[0]);
                        this.mLoadedListMd5 = "";
                        return;
                    }
                    com.bee7.sdk.common.util.Logger.debug(this.TAG, "No data to process monitor list", new Object[0]);
                }
            }
        }
    }

    private void parseMonitorList(byte[] data) throws Exception {
        String listStr = new String(data, "UTF-8");
        BufferedReader reader = new BufferedReader(new StringReader(listStr));
        this.whiteList.clear();
        this.blackList.clear();
        this.blackXList.clear();
        this.stateList.clear();
        this.engageList.clear();
        while (true) {
            String aLine = reader.readLine();
            if (aLine != null) {
                parseLIstItem(aLine);
            } else {
                return;
            }
        }
    }

    private void parseMonitorList(List<String> list) {
        this.whiteList.clear();
        this.blackList.clear();
        this.blackXList.clear();
        this.stateList.clear();
        this.engageList.clear();
        for (String aLine : list) {
            parseLIstItem(aLine);
        }
    }

    private void parseLIstItem(String aLine) {
        if (aLine.startsWith("-")) {
            com.bee7.sdk.common.util.Logger.debug(this.TAG, "Black List added: {0}", aLine);
            this.blackList.add(aLine.substring(1).toLowerCase());
            return;
        }
        if (aLine.startsWith("+")) {
            com.bee7.sdk.common.util.Logger.debug(this.TAG, "White List added: {0}", aLine);
            this.whiteList.add(aLine.substring(1).toLowerCase());
            return;
        }
        if (aLine.startsWith("?")) {
            com.bee7.sdk.common.util.Logger.debug(this.TAG, "State List added: {0}", aLine);
            this.stateList.add(aLine.substring(1));
        } else if (aLine.startsWith(InterstitialTransitionScene.SCENE_WILDCARD)) {
            com.bee7.sdk.common.util.Logger.debug(this.TAG, "Engage List added: {0}", aLine);
            this.engageList.add(aLine.substring(1).toLowerCase());
        } else if (aLine.startsWith("X")) {
            com.bee7.sdk.common.util.Logger.debug(this.TAG, "Black X List added: {0}", aLine);
            this.blackXList.add(aLine.substring(1).toLowerCase());
        } else {
            com.bee7.sdk.common.util.Logger.debug(this.TAG, "List contains invalid line: {0}", aLine);
        }
    }

    private boolean isFileListEmpty() {
        boolean res = this.blackList.isEmpty() || this.blackList.size() == 1;
        return res & (this.whiteList.isEmpty() && this.stateList.isEmpty() && this.engageList.isEmpty() && this.blackXList.isEmpty());
    }

    public void updateInstalled(Map<String, Long> apps) {
        if (apps != null && !apps.isEmpty()) {
            com.bee7.sdk.common.util.Logger.debug(this.TAG, "updateInstalled : {0}", apps);
            Map<String, ?> installed = this.mContext.getSharedPreferences(PREF_APP_METRICS_STATE, 0).getAll();
            if (installed == null) {
                installed = new HashMap<>();
            }
            SharedPreferences.Editor stateEdit = this.mContext.getSharedPreferences(PREF_APP_METRICS_STATE, 0).edit();
            for (Map.Entry<String, Long> app : apps.entrySet()) {
                if (Utils.hasText(app.getKey()) && !app.getKey().startsWith("/") && !app.getKey().startsWith("<") && !installed.containsKey(app.getKey())) {
                    stateEdit.putLong(app.getKey(), app.getValue().longValue());
                    com.bee7.sdk.common.util.Logger.debug(this.TAG, "added: {0}", app.getKey());
                }
            }
            stateEdit.commit();
            com.bee7.sdk.common.util.Logger.debug(this.TAG, "updateInstalled done", new Object[0]);
        }
    }

    public Map<String, Result> prepareContextData(long lastSentTS) {
        if (this.mConfig != null && !this.mConfig.getMonitorState().equals(PublisherConfiguration.AppMetricsConfig.MonitorState.DISABLED)) {
            com.bee7.sdk.common.util.Logger.debug(this.TAG, "prepareContextData", new Object[0]);
            long currTs = System.currentTimeMillis();
            boolean shouldReport = false;
            int reportDays = Math.min(this.mConfig.getMonitorReportFrequency(), this.mConfig.getMonitorDaysDelta());
            if (reportDays > 0 && currTs - lastSentTS > oneHour * 24 * reportDays) {
                shouldReport = true;
            }
            if (!shouldReport) {
                com.bee7.sdk.common.util.Logger.debug(this.TAG, "prepareContextData done, not yet", new Object[0]);
                return null;
            }
            Map<String, ?> installed = this.mContext.getSharedPreferences(PREF_APP_METRICS_STATE, 0).getAll();
            if (installed == null) {
                installed = new HashMap<>();
            }
            Map<String, Result> newInstalled = new HashMap<>();
            SharedPreferences.Editor editor = this.mContext.getSharedPreferences(PREF_APP_METRICS_STATE, 0).edit();
            for (String appId : this.stateList) {
                if (Utils.isAppInstalled(this.mContext, appId)) {
                    com.bee7.sdk.common.util.Logger.debug(this.TAG, "prepareContextData found: {0}", appId);
                    Result result = new Result(-1L, -1L, -1, 1.0f);
                    if (installed.containsKey(appId)) {
                        long installedTs = ((Long) installed.get(appId)).longValue();
                        if (installedTs > 0) {
                            long daysAvailable = (currTs - installedTs) / ((long) (oneHour * 24));
                            if (daysAvailable <= 0) {
                                daysAvailable = -1;
                            } else if (daysAvailable < this.mConfig.getMonitorDaysDelta()) {
                                daysAvailable *= -1;
                            } else if (this.mConfig.getMonitorDaysDelta() > 0) {
                                daysAvailable = this.mConfig.getMonitorDaysDelta();
                            }
                            result.daysAvailable = (int) daysAvailable;
                        }
                    } else {
                        editor.putLong(appId, currTs);
                    }
                    newInstalled.put(appId, result);
                }
            }
            editor.commit();
            com.bee7.sdk.common.util.Logger.debug(this.TAG, "prepareContextData done", new Object[0]);
            return newInstalled;
        }
        return null;
    }

    public Map<String, Result> prepareData(Map<String, ?> allData, long lastSentTS) {
        com.bee7.sdk.common.util.Logger.debug(this.TAG, "prepareData", new Object[0]);
        if (this.mConfig.getMonitorState().equals(PublisherConfiguration.AppMetricsConfig.MonitorState.DISABLED)) {
            com.bee7.sdk.common.util.Logger.debug(this.TAG, "prepareData disabled", new Object[0]);
            return null;
        }
        Map<String, Result> resCtx = prepareContextData(lastSentTS);
        Map<String, Result> resSess = null;
        long currTs = System.currentTimeMillis();
        boolean shouldReport = false;
        int reportDays = Math.min(this.mConfig.getMonitorReportFrequency(), this.mConfig.getMonitorDaysDelta());
        if (reportDays > 0 && currTs - lastSentTS > oneHour * 24 * reportDays) {
            shouldReport = true;
        }
        if (shouldReport && this.mConfig.getMonitorState().equals(PublisherConfiguration.AppMetricsConfig.MonitorState.ENABLED)) {
            com.bee7.sdk.common.util.Logger.debug(this.TAG, "prepareData reporting", new Object[0]);
            resSess = processAllApps(allData);
            if (resSess.size() > this.mConfig.getMonitorReportLimit()) {
                com.bee7.sdk.common.util.Logger.debug(this.TAG, "prepareData sorting", new Object[0]);
                String minApp = "";
                float minWeight = 0.0f;
                HashMap<String, Result> resSort = new HashMap<>();
                for (Map.Entry<String, Result> appData : resSess.entrySet()) {
                    if (!Utils.hasText(minApp)) {
                        String minApp2 = appData.getKey();
                        minApp = minApp2;
                        minWeight = appData.getValue().weight;
                        resSort.put(minApp, appData.getValue());
                    } else if (resSort.size() < this.mConfig.getMonitorReportLimit()) {
                        resSort.put(appData.getKey(), appData.getValue());
                        if (minWeight > appData.getValue().weight) {
                            minWeight = appData.getValue().weight;
                            String minApp3 = appData.getKey();
                            minApp = minApp3;
                        }
                    } else if (minWeight < appData.getValue().weight) {
                        resSort.remove(minApp);
                        resSort.put(appData.getKey(), appData.getValue());
                        minWeight = appData.getValue().weight;
                        String minApp4 = appData.getKey();
                        minApp = minApp4;
                        for (Map.Entry<String, Result> sortData : resSort.entrySet()) {
                            if (minWeight > sortData.getValue().weight) {
                                minWeight = sortData.getValue().weight;
                                String minApp5 = sortData.getKey();
                                minApp = minApp5;
                            }
                        }
                    }
                }
                resSess = resSort;
            }
        }
        com.bee7.sdk.common.util.Logger.debug(this.TAG, "prepareData done", new Object[0]);
        if (resCtx != null) {
            if (resSess != null) {
                resCtx.putAll(resSess);
                com.bee7.sdk.common.util.Logger.debug(this.TAG, "Prepare data returning joined data", new Object[0]);
                return resCtx;
            }
            com.bee7.sdk.common.util.Logger.debug(this.TAG, "Prepare data returning context data", new Object[0]);
            return resCtx;
        }
        com.bee7.sdk.common.util.Logger.debug(this.TAG, "Prepare data returning session data", new Object[0]);
        return resSess;
    }

    private Map<String, Result> processAllApps(Map<String, ?> allData) {
        com.bee7.sdk.common.util.Logger.debug(this.TAG, "processAllApps", new Object[0]);
        Map<String, Result> resSess = new HashMap<>();
        Map<String, ?> installed = this.mContext.getSharedPreferences(PREF_APP_METRICS_STATE, 0).getAll();
        if (installed == null) {
            installed = new HashMap<>();
        }
        for (Map.Entry<String, ?> appData : allData.entrySet()) {
            if (Utils.isAppInstalled(this.mContext, appData.getKey())) {
                long installedTs = 0;
                if (installed.containsKey(appData.getKey())) {
                    installedTs = ((Long) installed.get(appData.getKey())).longValue();
                }
                Result appRes = processApp(appData.getKey(), (String) appData.getValue(), installedTs);
                if (appRes != null) {
                    resSess.put(appData.getKey(), appRes);
                }
            }
        }
        com.bee7.sdk.common.util.Logger.debug(this.TAG, "processAllApps done {0}", Integer.valueOf(resSess.size()));
        return resSess;
    }

    private Result processApp(String appId, String sessions, long installedTs) {
        com.bee7.sdk.common.util.Logger.debug(this.TAG, "processApp: {0} {1} {2}", appId, sessions, Long.valueOf(installedTs));
        long currTs = System.currentTimeMillis();
        long daysAvailable = -1;
        if (installedTs > 0) {
            daysAvailable = (currTs - installedTs) / ((long) (oneHour * 24));
            if (daysAvailable <= 0) {
                daysAvailable = -1;
            } else if (daysAvailable < this.mConfig.getMonitorDaysDelta()) {
                daysAvailable *= -1;
            } else if (this.mConfig.getMonitorDaysDelta() > 0) {
                daysAvailable = this.mConfig.getMonitorDaysDelta();
            }
        }
        com.bee7.sdk.common.util.Logger.debug(this.TAG, "days available: {0}", Long.valueOf(daysAvailable));
        long sessionsCnt = -1;
        long sessionsDuration = -1;
        Result res = null;
        String[] sessionsPairs = sessions.split(";");
        long validTs = currTs - (((1 + Math.abs(daysAvailable)) * 24) * ((long) oneHour));
        if (sessionsPairs != null) {
            int cnt = 0;
            int validCnt = 0;
            long duration = 0;
            for (String sessionInfo : sessionsPairs) {
                String[] info = sessionInfo.split(",");
                if (info != null && info.length >= 2) {
                    long ts = Long.parseLong(info[0]);
                    long dur = Long.parseLong(info[1]);
                    if (ts >= validTs) {
                        cnt++;
                        if (dur <= this.mConfig.getMaxSessionLength()) {
                            validCnt++;
                            duration += dur;
                        }
                    }
                }
            }
            if (validCnt == 0 || validCnt < cnt / 2) {
                com.bee7.sdk.common.util.Logger.debug(this.TAG, "Invalid data for app", new Object[0]);
            } else {
                if (cnt != validCnt) {
                    long avgDur = duration / ((long) validCnt);
                    duration += ((long) (cnt - validCnt)) * avgDur;
                }
                sessionsCnt = cnt;
                sessionsDuration = duration;
                float weight = sessionsDuration / (this.mConfig.getMonitorDaysDelta() == 0 ? Math.abs(daysAvailable) : this.mConfig.getMonitorDaysDelta());
                res = new Result(sessionsCnt, sessionsDuration, (int) daysAvailable, weight);
            }
        }
        com.bee7.sdk.common.util.Logger.debug(this.TAG, "sessions cnt: {0}", Long.valueOf(sessionsCnt));
        com.bee7.sdk.common.util.Logger.debug(this.TAG, "sessions duration: {0}", Long.valueOf(sessionsDuration));
        com.bee7.sdk.common.util.Logger.debug(this.TAG, "processApp done", new Object[0]);
        return res;
    }

    public Map<String, String> cleanupData(Map<String, ?> allData) {
        Map<String, String> res = new HashMap<>();
        int threshold = Math.max(this.mConfig.getMonitorDaysDeltaMax(), this.mConfig.getReengageThresholdDays());
        long validTs = System.currentTimeMillis() - ((long) ((threshold * 24) * oneHour));
        for (Map.Entry<String, ?> appData : allData.entrySet()) {
            String[] sessionsPairs = ((String) appData.getValue()).split(";");
            String sessions = "";
            if (sessionsPairs != null) {
                for (String sessionInfo : sessionsPairs) {
                    String[] info = sessionInfo.split(",");
                    if (info != null && info.length >= 2) {
                        long ts = Long.parseLong(info[0]);
                        long dur = Long.parseLong(info[1]);
                        if (ts >= validTs) {
                            sessions = Utils.hasText(sessions) ? sessions + String.format(";%d,%d", Long.valueOf(ts), Long.valueOf(dur)) : String.format("%d,%d", Long.valueOf(ts), Long.valueOf(dur));
                        }
                    }
                }
            }
            if (Utils.hasText(sessions)) {
                res.put(appData.getKey(), sessions);
            }
        }
        return res;
    }

    private String md5(String data) {
        try {
            return Utils.encodeWithAlgorithm(Utils.EncodingAlgorithm.MD5, data);
        } catch (Exception e) {
            throw new RuntimeException("Failed MD5", e);
        }
    }

    private byte[] readFromDisk(File listFile) {
        if (!Bee7FilesBridge.fileExists(listFile)) {
            return null;
        }
        byte[] ba = null;
        try {
            InputStream is = new BufferedInputStream(Bee7FilesBridge.fileInputStreamCtor(listFile));
            try {
                ba = new byte[(int) Bee7FilesBridge.fileLength(listFile)];
                int offset = 0;
                int count = ba.length;
                while (count != 0) {
                    int read = is.read(ba, offset, count);
                    if (read == -1) {
                        break;
                    }
                    offset += read;
                    count -= read;
                }
                return ba;
            } catch (Exception e) {
                com.bee7.sdk.common.util.Logger.debug(this.TAG, e, "Failed to read file {0}", listFile.toString());
                return ba;
            } finally {
                is.close();
            }
        } catch (Exception e2) {
            com.bee7.sdk.common.util.Logger.debug(this.TAG, e2, "Failed to read file {0}", listFile.toString());
            return ba;
        }
    }

    public void storeToDisk(File listFile, byte[] ba) {
        try {
            OutputStream os = new BufferedOutputStream(Bee7FilesBridge.fileOutputStreamCtor(listFile));
            try {
                try {
                    os.write(ba);
                } finally {
                    os.close();
                }
            } catch (Exception e) {
                com.bee7.sdk.common.util.Logger.debug(this.TAG, e, "Failed to store {0}", listFile.toString());
                os.close();
            }
        } catch (Exception e2) {
            com.bee7.sdk.common.util.Logger.debug(this.TAG, e2, "Failed to store {0}", listFile.toString());
        }
    }
}
