package com.unity3d.ads.api;

import android.app.Activity;
import android.content.Context;
import android.content.pm.PackageManager;
import android.net.Uri;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.analytics.events.UserDataEvent;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.UnityAdsCameraBridge;
import com.safedk.android.utils.Logger;
import com.unity3d.ads.log.DeviceLog;
import com.unity3d.ads.properties.ClientProperties;
import com.unity3d.ads.webview.bridge.WebViewCallback;
import com.unity3d.ads.webview.bridge.WebViewExposed;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class Intent {
    public static void safedk_Activity_startActivity_9d898b58165fa4ba0e12c3900a2b8533(Context p0, android.content.Intent p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/app/Activity;->startActivity(Landroid/content/Intent;)V");
        if (p1 == null) {
            return;
        }
        BrandSafetyUtils.detectAdClick(p1, "com.unity3d.ads");
        UnityAdsCameraBridge.activityStartActivity(p0, p1);
    }

    public static android.content.Intent safedk_Intent_addCategory_3528dcb40e06aaf0fec96938958b295d(android.content.Intent p0, String p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->addCategory(Ljava/lang/String;)Landroid/content/Intent;");
        return p0 == null ? (android.content.Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.addCategory(p1);
    }

    public static android.content.Intent safedk_Intent_addFlags_0e74ef143ff6b4db2d2ac3ec8bd8b4df(android.content.Intent p0, int p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->addFlags(I)Landroid/content/Intent;");
        return p0 == null ? (android.content.Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.addFlags(p1);
    }

    public static android.content.Intent safedk_Intent_putExtra_123208af15330635a9d4be1224cecaa0(android.content.Intent p0, String p1, String p2) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;");
        return p0 == null ? (android.content.Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.putExtra(p1, p2);
    }

    public static android.content.Intent safedk_Intent_putExtra_953d7b916bcb76133b3109abc28b3fc0(android.content.Intent p0, String p1, boolean p2) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->putExtra(Ljava/lang/String;Z)Landroid/content/Intent;");
        return p0 == null ? (android.content.Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.putExtra(p1, p2);
    }

    public static android.content.Intent safedk_Intent_putExtra_b31e690a1e346846dff74fe73f780049(android.content.Intent p0, String p1, int p2) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;");
        return p0 == null ? (android.content.Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.putExtra(p1, p2);
    }

    public static android.content.Intent safedk_Intent_putExtra_bf2c0ee867cc36e385290f6737285540(android.content.Intent p0, String p1, double p2) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->putExtra(Ljava/lang/String;D)Landroid/content/Intent;");
        return p0 == null ? (android.content.Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.putExtra(p1, p2);
    }

    public static android.content.Intent safedk_Intent_setAction_93e98bf38d6b42cf221406daa2001971(android.content.Intent p0, String p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->setAction(Ljava/lang/String;)Landroid/content/Intent;");
        return p0 == null ? (android.content.Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.setAction(p1);
    }

    public static android.content.Intent safedk_Intent_setClassName_6a64978201389e5c74191fab227b146b(android.content.Intent p0, String p1, String p2) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->setClassName(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;");
        return p0 == null ? (android.content.Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.setClassName(p1, p2);
    }

    public static android.content.Intent safedk_Intent_setData_4e47bd7213b3cd11747152f22aeac757(android.content.Intent p0, Uri p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->setData(Landroid/net/Uri;)Landroid/content/Intent;");
        return p0 == null ? (android.content.Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.setData(p1);
    }

    public static android.content.Intent safedk_Intent_setFlags_c9741ede8d18c2a93a7c15cde8d92cfb(android.content.Intent p0, int p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->setFlags(I)Landroid/content/Intent;");
        return p0 == null ? (android.content.Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.setFlags(p1);
    }

    public static android.content.Intent safedk_Intent_setType_2c6cf40cea6f6cb27bf529de9a81db02(android.content.Intent p0, String p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->setType(Ljava/lang/String;)Landroid/content/Intent;");
        return p0 == null ? (android.content.Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.setType(p1);
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX INFO: loaded from: classes2.dex */
    public static final class IntentError {
        private static final /* synthetic */ IntentError[] $VALUES = null;
        public static final IntentError ACTIVITY_WAS_NULL = null;
        public static final IntentError COULDNT_PARSE_CATEGORIES = null;
        public static final IntentError COULDNT_PARSE_EXTRAS = null;
        public static final IntentError INTENT_WAS_NULL = null;
        public static final IntentError JSON_EXCEPTION = null;

        static {
            Logger.d("UnityAds|SafeDK: Execution> Lcom/unity3d/ads/api/Intent$IntentError;-><clinit>()V");
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.unity3d.ads", "Lcom/unity3d/ads/api/Intent$IntentError;-><clinit>()V");
            safedk_Intent$IntentError_clinit_e7c8d47f4d85f529c2e7935855c23d90();
            startTimeStats.stopMeasure("Lcom/unity3d/ads/api/Intent$IntentError;-><clinit>()V");
        }

        private IntentError(String str, int i) {
            super(str, i);
        }

        public static IntentError valueOf(String name) {
            return (IntentError) Enum.valueOf(IntentError.class, name);
        }

        public static IntentError[] values() {
            return (IntentError[]) $VALUES.clone();
        }

        static void safedk_Intent$IntentError_clinit_e7c8d47f4d85f529c2e7935855c23d90() {
            COULDNT_PARSE_EXTRAS = new IntentError("COULDNT_PARSE_EXTRAS", 0);
            COULDNT_PARSE_CATEGORIES = new IntentError("COULDNT_PARSE_CATEGORIES", 1);
            INTENT_WAS_NULL = new IntentError("INTENT_WAS_NULL", 2);
            JSON_EXCEPTION = new IntentError("JSON_EXCEPTION", 3);
            ACTIVITY_WAS_NULL = new IntentError("ACTIVITY_WAS_NULL", 4);
            $VALUES = new IntentError[]{COULDNT_PARSE_EXTRAS, COULDNT_PARSE_CATEGORIES, INTENT_WAS_NULL, JSON_EXCEPTION, ACTIVITY_WAS_NULL};
        }
    }

    @WebViewExposed
    public static void launch(JSONObject intentData, WebViewCallback callback) {
        android.content.Intent intent;
        String className = (String) intentData.opt("className");
        String packageName = (String) intentData.opt("packageName");
        String action = (String) intentData.opt("action");
        String uri = (String) intentData.opt(UserDataEvent.a);
        String mimeType = (String) intentData.opt("mimeType");
        JSONArray categories = (JSONArray) intentData.opt("categories");
        Integer flags = (Integer) intentData.opt("flags");
        JSONArray extras = (JSONArray) intentData.opt("extras");
        if (packageName != null && className == null && action == null && mimeType == null) {
            PackageManager pm = ClientProperties.getApplicationContext().getPackageManager();
            intent = pm.getLaunchIntentForPackage(packageName);
            if (intent != null && flags.intValue() > -1) {
                safedk_Intent_addFlags_0e74ef143ff6b4db2d2ac3ec8bd8b4df(intent, flags.intValue());
            }
        } else {
            intent = new android.content.Intent();
            if (className != null && packageName != null) {
                safedk_Intent_setClassName_6a64978201389e5c74191fab227b146b(intent, packageName, className);
            }
            if (action != null) {
                safedk_Intent_setAction_93e98bf38d6b42cf221406daa2001971(intent, action);
            }
            if (uri != null) {
                safedk_Intent_setData_4e47bd7213b3cd11747152f22aeac757(intent, Uri.parse(uri));
            }
            if (mimeType != null) {
                safedk_Intent_setType_2c6cf40cea6f6cb27bf529de9a81db02(intent, mimeType);
            }
            if (flags != null && flags.intValue() > -1) {
                safedk_Intent_setFlags_c9741ede8d18c2a93a7c15cde8d92cfb(intent, flags.intValue());
            }
            if (!setCategories(intent, categories)) {
                callback.error(IntentError.COULDNT_PARSE_CATEGORIES, categories);
            }
            if (!setExtras(intent, extras)) {
                callback.error(IntentError.COULDNT_PARSE_EXTRAS, extras);
            }
        }
        if (intent != null) {
            if (getStartingActivity() != null) {
                safedk_Activity_startActivity_9d898b58165fa4ba0e12c3900a2b8533(getStartingActivity(), intent);
                callback.invoke(new Object[0]);
                return;
            } else {
                callback.error(IntentError.ACTIVITY_WAS_NULL, new Object[0]);
                return;
            }
        }
        callback.error(IntentError.INTENT_WAS_NULL, new Object[0]);
    }

    private static boolean setCategories(android.content.Intent intent, JSONArray categories) {
        if (categories != null && categories.length() > 0) {
            for (int i = 0; i < categories.length(); i++) {
                try {
                    safedk_Intent_addCategory_3528dcb40e06aaf0fec96938958b295d(intent, categories.getString(i));
                } catch (Exception e) {
                    DeviceLog.exception("Couldn't parse categories for intent", e);
                    return false;
                }
            }
        }
        return true;
    }

    private static boolean setExtras(android.content.Intent intent, JSONArray extras) {
        if (extras != null) {
            for (int i = 0; i < extras.length(); i++) {
                try {
                    JSONObject item = extras.getJSONObject(i);
                    String key = item.getString("key");
                    Object value = item.get("value");
                    if (!setExtra(intent, key, value)) {
                        return false;
                    }
                } catch (Exception e) {
                    DeviceLog.exception("Couldn't parse extras", e);
                    return false;
                }
            }
        }
        return true;
    }

    private static boolean setExtra(android.content.Intent intent, String key, Object value) {
        if (value instanceof String) {
            safedk_Intent_putExtra_123208af15330635a9d4be1224cecaa0(intent, key, (String) value);
        } else if (value instanceof Integer) {
            safedk_Intent_putExtra_b31e690a1e346846dff74fe73f780049(intent, key, ((Integer) value).intValue());
        } else if (value instanceof Double) {
            safedk_Intent_putExtra_bf2c0ee867cc36e385290f6737285540(intent, key, ((Double) value).doubleValue());
        } else if (value instanceof Boolean) {
            safedk_Intent_putExtra_953d7b916bcb76133b3109abc28b3fc0(intent, key, ((Boolean) value).booleanValue());
        } else {
            DeviceLog.error("Unable to parse launch intent extra " + key);
            return false;
        }
        return true;
    }

    private static Activity getStartingActivity() {
        if (AdUnit.getAdUnitActivity() != null) {
            Activity act = AdUnit.getAdUnitActivity();
            return act;
        }
        if (ClientProperties.getActivity() == null) {
            return null;
        }
        Activity act2 = ClientProperties.getActivity();
        return act2;
    }

    @WebViewExposed
    public static void canOpenIntent(JSONObject intentData, WebViewCallback callback) {
        try {
            android.content.Intent intent = intentFromMetadata(intentData);
            boolean resolvable = checkIntentResolvable(intent);
            callback.invoke(Boolean.valueOf(resolvable));
        } catch (IntentException e) {
            DeviceLog.exception("Couldn't resolve intent", e);
            callback.error(e.getError(), e.getField());
        }
    }

    @WebViewExposed
    public static void canOpenIntents(JSONArray intents, WebViewCallback callback) {
        JSONObject results = new JSONObject();
        int len = intents.length();
        for (int i = 0; i < len; i++) {
            JSONObject intentData = intents.optJSONObject(i);
            String id = intentData.optString("id");
            try {
                android.content.Intent intent = intentFromMetadata(intentData);
                boolean resolvable = checkIntentResolvable(intent);
                results.put(id, resolvable);
            } catch (IntentException e) {
                DeviceLog.exception("Exception parsing intent", e);
                callback.error(e.getError(), e.getField());
                return;
            } catch (JSONException e2) {
                callback.error(IntentError.JSON_EXCEPTION, e2.getMessage());
                return;
            }
        }
        callback.invoke(results);
    }

    private static boolean checkIntentResolvable(android.content.Intent intent) {
        PackageManager packageManager = ClientProperties.getApplicationContext().getPackageManager();
        return packageManager.resolveActivity(intent, 0) != null;
    }

    private static android.content.Intent intentFromMetadata(JSONObject json) throws IntentException {
        android.content.Intent intent;
        String className = (String) json.opt("className");
        String packageName = (String) json.opt("packageName");
        String action = (String) json.opt("action");
        String uri = (String) json.opt(UserDataEvent.a);
        String mimeType = (String) json.opt("mimeType");
        JSONArray categories = (JSONArray) json.opt("categories");
        Integer flags = (Integer) json.opt("flags");
        JSONArray extras = (JSONArray) json.opt("extras");
        if (packageName != null && className == null && action == null && mimeType == null) {
            PackageManager pm = ClientProperties.getApplicationContext().getPackageManager();
            intent = pm.getLaunchIntentForPackage(packageName);
            if (intent != null && flags.intValue() > -1) {
                safedk_Intent_addFlags_0e74ef143ff6b4db2d2ac3ec8bd8b4df(intent, flags.intValue());
            }
        } else {
            intent = new android.content.Intent();
            if (className != null && packageName != null) {
                safedk_Intent_setClassName_6a64978201389e5c74191fab227b146b(intent, packageName, className);
            }
            if (action != null) {
                safedk_Intent_setAction_93e98bf38d6b42cf221406daa2001971(intent, action);
            }
            if (uri != null) {
                safedk_Intent_setData_4e47bd7213b3cd11747152f22aeac757(intent, Uri.parse(uri));
            }
            if (mimeType != null) {
                safedk_Intent_setType_2c6cf40cea6f6cb27bf529de9a81db02(intent, mimeType);
            }
            if (flags != null && flags.intValue() > -1) {
                safedk_Intent_setFlags_c9741ede8d18c2a93a7c15cde8d92cfb(intent, flags.intValue());
            }
            if (!setCategories(intent, categories)) {
                throw new IntentException(IntentError.COULDNT_PARSE_CATEGORIES, categories);
            }
            if (!setExtras(intent, extras)) {
                throw new IntentException(IntentError.COULDNT_PARSE_EXTRAS, extras);
            }
        }
        return intent;
    }

    /* JADX INFO: loaded from: classes4.dex */
    private static class IntentException extends Exception {
        private IntentError error;
        private Object field;

        /* JADX WARN: Illegal instructions before constructor call */
        public IntentException(IntentError error, Object field) {
            Logger.d("UnityAds|SafeDK: Execution> Lcom/unity3d/ads/api/Intent$IntentException;-><init>(Lcom/unity3d/ads/api/Intent$IntentError;Ljava/lang/Object;)V");
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            this(error, field, startTimeStats);
            startTimeStats.stopMeasure("Lcom/unity3d/ads/api/Intent$IntentException;-><init>(Lcom/unity3d/ads/api/Intent$IntentError;Ljava/lang/Object;)V");
        }

        public IntentError getError() {
            Logger.d("UnityAds|SafeDK: Execution> Lcom/unity3d/ads/api/Intent$IntentException;->getError()Lcom/unity3d/ads/api/Intent$IntentError;");
            if (!DexBridge.isSDKEnabled("com.unity3d.ads")) {
                return (IntentError) DexBridge.generateEmptyObject("Lcom/unity3d/ads/api/Intent$IntentError;");
            }
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.unity3d.ads", "Lcom/unity3d/ads/api/Intent$IntentException;->getError()Lcom/unity3d/ads/api/Intent$IntentError;");
            IntentError intentErrorSafedk_Intent$IntentException_getError_062b0a68cc89fc68a5679052731d8b01 = safedk_Intent$IntentException_getError_062b0a68cc89fc68a5679052731d8b01();
            startTimeStats.stopMeasure("Lcom/unity3d/ads/api/Intent$IntentException;->getError()Lcom/unity3d/ads/api/Intent$IntentError;");
            return intentErrorSafedk_Intent$IntentException_getError_062b0a68cc89fc68a5679052731d8b01;
        }

        public Object getField() {
            Logger.d("UnityAds|SafeDK: Execution> Lcom/unity3d/ads/api/Intent$IntentException;->getField()Ljava/lang/Object;");
            if (!DexBridge.isSDKEnabled("com.unity3d.ads")) {
                return DexBridge.generateEmptyObject("Ljava/lang/Object;");
            }
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.unity3d.ads", "Lcom/unity3d/ads/api/Intent$IntentException;->getField()Ljava/lang/Object;");
            Object objSafedk_Intent$IntentException_getField_f2596ed575e0dbe1d37e9e73087ae662 = safedk_Intent$IntentException_getField_f2596ed575e0dbe1d37e9e73087ae662();
            startTimeStats.stopMeasure("Lcom/unity3d/ads/api/Intent$IntentException;->getField()Ljava/lang/Object;");
            return objSafedk_Intent$IntentException_getField_f2596ed575e0dbe1d37e9e73087ae662;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        private IntentException(IntentError p1, Object p2, StartTimeStats p3) {
            super("SafeDK: SDK com.unity3d.ads has been disabled");
            Logger.d("UnityAds|SafeDK: Execution> Lcom/unity3d/ads/api/Intent$IntentException;-><init>(Lcom/unity3d/ads/api/Intent$IntentError;Ljava/lang/Object;)V");
            if (!DexBridge.startMeasureIfSDKEnabled("com.unity3d.ads|Lcom/unity3d/ads/api/Intent$IntentException;-><init>(Lcom/unity3d/ads/api/Intent$IntentError;Ljava/lang/Object;)V")) {
            } else {
                this.error = p1;
                this.field = p2;
            }
        }

        public IntentError safedk_Intent$IntentException_getError_062b0a68cc89fc68a5679052731d8b01() {
            return this.error;
        }

        public Object safedk_Intent$IntentException_getField_f2596ed575e0dbe1d37e9e73087ae662() {
            return this.field;
        }
    }
}
