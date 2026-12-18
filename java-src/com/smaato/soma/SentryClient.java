package com.smaato.soma;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import android.text.TextUtils;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.SmaatoSOMASDKNetworkBridge;
import com.safedk.android.internal.partials.SmaatoSOMASDKThreadBridge;
import com.safedk.android.utils.Logger;
import com.smaato.soma.bannerutilities.constant.Values;
import com.smaato.soma.debug.Debugger;
import java.io.BufferedWriter;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.net.HttpURLConnection;
import java.net.URL;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.UUID;
import org.codehaus.jackson.util.MinimalPrettyPrinter;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class SentryClient {
    private static final String TAG = "Sentry";
    private static final String VERSION = "0.1.2";
    public String adspaceId;
    public String androidVersion;
    private String apiEndPoint;
    final String baseUrl;
    private Context context;
    public String deviceModel;
    private String key;
    private String packageName;
    private String projectNumber;
    public String publisherId;
    public String sdkVersion;
    private String secret;
    public String user;

    private SentryClient() {
        this.publisherId = "0";
        this.adspaceId = "0";
        this.sdkVersion = Values.SOMA_SDK_VERSION;
        this.androidVersion = "";
        this.deviceModel = "";
        this.user = "";
        this.apiEndPoint = "https://app.getsentry.com:443/api/43633/store/";
        this.key = "0902ba8e7912430ab1457aad743a4259";
        this.secret = "9bb7090c3712422680a3f615b56ca42b";
        this.projectNumber = "66819";
        this.packageName = BuildConfig.APPLICATION_ID;
        this.baseUrl = "https://app.getsentry.com:443";
        this.androidVersion = getAndroidVersion();
        this.deviceModel = getDeviceName();
    }

    public void sendUnsentCrashIfAny() {
        final String data = getLastCrashData();
        if (data.length() >= 1) {
            SmaatoSOMASDKThreadBridge.threadStart(new Thread(new Runnable() { // from class: com.smaato.soma.SentryClient.1
                @Override // java.lang.Runnable
                public void run() {
                    if (Debugger.isCrashReportingEnabled()) {
                        try {
                            StringBuilder sb = new StringBuilder();
                            SentryClient.getInstance().getClass();
                            URL url = new URL(sb.append("https://app.getsentry.com:443").append("/api/").append(SentryClient.this.projectNumber).append("/store/").toString());
                            HttpURLConnection connection = (HttpURLConnection) SmaatoSOMASDKNetworkBridge.urlOpenConnection(url);
                            connection.setRequestMethod(Values.POST);
                            connection.setDoOutput(true);
                            connection.setDoInput(true);
                            connection.setConnectTimeout(15000);
                            connection.setReadTimeout(15000);
                            connection.setRequestProperty("X-Sentry-Auth", SentryClient.this.createXSentryAuthHeader());
                            connection.setRequestProperty(Values.USER_AGENT, "sentry-android/0.1.2");
                            connection.setRequestProperty("Content-Type", "text/html; charset=utf-8");
                            SmaatoSOMASDKNetworkBridge.urlConnectionConnect(connection);
                            OutputStream os = SmaatoSOMASDKNetworkBridge.urlConnectionGetOutputStream(connection);
                            BufferedWriter writer = new BufferedWriter(new OutputStreamWriter(os, "UTF-8"));
                            writer.write(data);
                            writer.flush();
                            writer.close();
                            os.close();
                            if (SmaatoSOMASDKNetworkBridge.httpUrlConnectionGetResponseCode(connection) == 200) {
                            }
                            SmaatoSOMASDKNetworkBridge.httpUrlConnectionDisconnect(connection);
                        } catch (Exception e) {
                        }
                        SentryClient.this.removeLastCrashData();
                    }
                }
            }));
        }
    }

    public String getAndroidVersion() {
        String release = Build.VERSION.RELEASE;
        int sdkVersion = Build.VERSION.SDK_INT;
        return "Android SDK: " + sdkVersion + " (" + release + ")";
    }

    private void saveLastCrashData(String data) {
        try {
            if (Debugger.isCrashReportingEnabled()) {
                SharedPreferences sharedPref = getContext().getSharedPreferences("SOMA_SENTRY_DATA", 0);
                SharedPreferences.Editor editor = sharedPref.edit();
                editor.putString("SOMA_ENTRY_DATA", data);
                editor.apply();
            }
        } catch (Exception e) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removeLastCrashData() {
        try {
            SharedPreferences sharedPref = getContext().getSharedPreferences("SOMA_SENTRY_DATA", 0);
            SharedPreferences.Editor editor = sharedPref.edit();
            editor.remove("SOMA_ENTRY_DATA");
            editor.apply();
        } catch (Exception e) {
        }
    }

    private String getLastCrashData() {
        SharedPreferences sharedPref = getContext().getSharedPreferences("SOMA_SENTRY_DATA", 0);
        String data = sharedPref.getString("SOMA_ENTRY_DATA", "");
        return data;
    }

    private String getCause(Throwable t, String culprit) {
        try {
            for (StackTraceElement stackTrace : t.getStackTrace()) {
                if (stackTrace.toString().contains(this.packageName)) {
                    return stackTrace.toString();
                }
            }
            return culprit;
        } catch (Exception e) {
            return culprit;
        }
    }

    public JSONObject getStackTrace(Throwable t) throws JSONException {
        JSONArray frameList = new JSONArray();
        try {
            for (StackTraceElement ste : t.getStackTrace()) {
                JSONObject frame = new JSONObject();
                String method = ste.getMethodName();
                if (method.length() != 0) {
                    frame.put("function", method);
                }
                int lineno = ste.getLineNumber();
                if (!ste.isNativeMethod() && lineno >= 0) {
                    frame.put("lineno", lineno);
                }
                boolean inApp = true;
                String className = ste.getClassName();
                frame.put("module", className);
                if (className.startsWith("android.") || className.startsWith("java.") || className.startsWith("dalvik.") || className.startsWith("com.android.")) {
                    inApp = false;
                }
                frame.put("in_app", inApp);
                frameList.put(frame);
            }
            JSONObject frameHash = new JSONObject();
            try {
                frameHash.put("frames", frameList);
                return frameHash;
            } catch (JSONException e) {
                return frameHash;
            } catch (Exception e2) {
                return frameHash;
            }
        } catch (JSONException e3) {
            return null;
        } catch (Exception e4) {
            return null;
        }
    }

    public void sendCrash(Throwable t) {
        if (Debugger.isCrashReportingEnabled()) {
            String culprit = getCause(t, "Unknown Class");
            String message = t.getLocalizedMessage();
            JSONObject stackTrace = null;
            try {
                stackTrace = getStackTrace(t);
            } catch (JSONException e) {
            }
            try {
                sendCrash(message, culprit, stackTrace);
                removeLastCrashData();
            } catch (Exception e2) {
            }
        }
    }

    public void sendCrash(String reason, String className, JSONObject stacktrace) {
        try {
            if (Debugger.isCrashReportingEnabled()) {
                JSONObject object = prepareDictionary(reason, className, stacktrace);
                saveLastCrashData(object.toString());
                sendUnsentCrashIfAny();
            }
        } catch (Exception e) {
        }
    }

    private JSONObject prepareDictionary(String message, String culprit, JSONObject stacktrace) throws JSONException {
        JSONObject holder = new JSONObject();
        holder.put("event_id", UUID.randomUUID());
        holder.put("project", this.projectNumber);
        holder.put("level", "fatal");
        holder.put("platform", "android");
        holder.put("message", message);
        holder.put("culprit", culprit);
        if (stacktrace != null) {
            holder.put("stacktrace", stacktrace);
        }
        holder.put("user", this.user);
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss");
        holder.put("timestamp", sdf.format(new Date(System.currentTimeMillis())));
        JSONObject tags = new JSONObject();
        tags.put("SDK", this.sdkVersion);
        tags.put(Values.PUB, this.publisherId);
        tags.put("adspaceId", this.adspaceId);
        tags.put("device", this.deviceModel);
        tags.put("OS", this.androidVersion);
        holder.put("tags", tags);
        return holder;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String createXSentryAuthHeader() {
        String publicKey = this.key;
        String secretKey = this.secret;
        String header = "Sentry sentry_version=4,";
        return (((header + "sentry_client=sentry-android/0.1.2,") + "sentry_timestamp=" + System.currentTimeMillis() + ",") + "sentry_key=" + publicKey + ",") + "sentry_secret=" + secretKey;
    }

    private static class SingletonHolder {
        private static final SentryClient INSTANCE = null;

        static {
            Logger.d("SmaatoSOMASDK|SafeDK: Execution> Lcom/smaato/soma/SentryClient$SingletonHolder;-><clinit>()V");
            if (DexBridge.isSDKEnabled("com.smaato")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/SentryClient$SingletonHolder;-><clinit>()V");
                safedk_SentryClient$SingletonHolder_clinit_369b0e93ca0c3f240d1730a4a1c94137();
                startTimeStats.stopMeasure("Lcom/smaato/soma/SentryClient$SingletonHolder;-><clinit>()V");
            }
        }

        private SingletonHolder() {
        }

        static void safedk_SentryClient$SingletonHolder_clinit_369b0e93ca0c3f240d1730a4a1c94137() {
            INSTANCE = new SentryClient();
        }
    }

    public static SentryClient getInstance() {
        return SingletonHolder.INSTANCE;
    }

    public Context getContext() {
        return this.context;
    }

    public void setContext(Context context) {
        this.context = context;
    }

    public void setPubAdIds(long publisherId, long adspaceId) {
        this.adspaceId = String.valueOf(adspaceId);
        this.publisherId = String.valueOf(publisherId);
    }

    public static String getDeviceName() {
        String manufacturer = Build.MANUFACTURER;
        String model = Build.MODEL;
        if (model.startsWith(manufacturer)) {
            return capitalize(model);
        }
        if (manufacturer.equalsIgnoreCase("HTC")) {
            return "HTC " + model;
        }
        return capitalize(manufacturer) + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + model;
    }

    private static String capitalize(String str) {
        if (!TextUtils.isEmpty(str)) {
            char[] arr = str.toCharArray();
            boolean capitalizeNext = true;
            String phrase = "";
            for (char c : arr) {
                if (capitalizeNext && Character.isLetter(c)) {
                    phrase = phrase + Character.toUpperCase(c);
                    capitalizeNext = false;
                } else {
                    if (Character.isWhitespace(c)) {
                        capitalizeNext = true;
                    }
                    phrase = phrase + c;
                }
            }
            return phrase;
        }
        return str;
    }
}
