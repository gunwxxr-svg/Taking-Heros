package com.unity3d.ads.api;

import android.content.Context;
import android.util.SparseArray;
import android.util.SparseIntArray;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.UnityAdsCameraBridge;
import com.safedk.android.utils.Logger;
import com.unity3d.ads.adunit.AdUnitActivity;
import com.unity3d.ads.adunit.AdUnitError;
import com.unity3d.ads.adunit.AdUnitMotionEvent;
import com.unity3d.ads.adunit.AdUnitSoftwareActivity;
import com.unity3d.ads.adunit.AdUnitTransparentActivity;
import com.unity3d.ads.adunit.AdUnitTransparentSoftwareActivity;
import com.unity3d.ads.log.DeviceLog;
import com.unity3d.ads.misc.Utilities;
import com.unity3d.ads.properties.ClientProperties;
import com.unity3d.ads.webview.bridge.WebViewCallback;
import com.unity3d.ads.webview.bridge.WebViewExposed;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class AdUnit {
    private static AdUnitActivity _adUnitActivity;
    private static int _currentActivityId;

    static {
        Logger.d("UnityAds|SafeDK: Execution> Lcom/unity3d/ads/api/AdUnit;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.unity3d.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.unity3d.ads", "Lcom/unity3d/ads/api/AdUnit;-><clinit>()V");
            safedk_AdUnit_clinit_336c37b64c2d23abed9955f8849c8ab5();
            startTimeStats.stopMeasure("Lcom/unity3d/ads/api/AdUnit;-><clinit>()V");
        }
    }

    public static void safedk_Activity_startActivity_9d898b58165fa4ba0e12c3900a2b8533(Context p0, android.content.Intent p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/app/Activity;->startActivity(Landroid/content/Intent;)V");
        if (p1 == null) {
            return;
        }
        BrandSafetyUtils.detectAdClick(p1, "com.unity3d.ads");
        UnityAdsCameraBridge.activityStartActivity(p0, p1);
    }

    public static android.content.Intent safedk_Intent_addFlags_0e74ef143ff6b4db2d2ac3ec8bd8b4df(android.content.Intent p0, int p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->addFlags(I)Landroid/content/Intent;");
        return p0 == null ? (android.content.Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.addFlags(p1);
    }

    public static android.content.Intent safedk_Intent_putExtra_79a417990f9665d4b09e93cd56efbd11(android.content.Intent p0, String p1, String[] p2) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->putExtra(Ljava/lang/String;[Ljava/lang/String;)Landroid/content/Intent;");
        return p0 == null ? (android.content.Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.putExtra(p1, p2);
    }

    public static android.content.Intent safedk_Intent_putExtra_ae84de6496a656442b0f2b4cc3877f31(android.content.Intent p0, String p1, Serializable p2) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/io/Serializable;)Landroid/content/Intent;");
        return p0 == null ? (android.content.Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.putExtra(p1, p2);
    }

    public static android.content.Intent safedk_Intent_putExtra_b31e690a1e346846dff74fe73f780049(android.content.Intent p0, String p1, int p2) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;");
        return p0 == null ? (android.content.Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.putExtra(p1, p2);
    }

    static void safedk_AdUnit_clinit_336c37b64c2d23abed9955f8849c8ab5() {
        _currentActivityId = -1;
    }

    private AdUnit() {
    }

    public static void setAdUnitActivity(AdUnitActivity activity) {
        _adUnitActivity = activity;
    }

    public static AdUnitActivity getAdUnitActivity() {
        return _adUnitActivity;
    }

    public static int getCurrentAdUnitActivityId() {
        return _currentActivityId;
    }

    public static void setCurrentAdUnitActivityId(int activityId) {
        _currentActivityId = activityId;
    }

    @WebViewExposed
    public static void open(Integer activityId, JSONArray views, Integer orientation, WebViewCallback callback) {
        open(activityId, views, orientation, null, callback);
    }

    @WebViewExposed
    public static void open(Integer activityId, JSONArray views, Integer orientation, JSONArray keyevents, WebViewCallback callback) {
        open(activityId, views, orientation, keyevents, 0, true, callback);
    }

    @WebViewExposed
    public static void open(Integer activityId, JSONArray views, Integer orientation, JSONArray keyevents, Integer systemUiVisibility, Boolean hardwareAcceleration, WebViewCallback callback) {
        open(activityId, views, orientation, keyevents, systemUiVisibility, hardwareAcceleration, false, callback);
    }

    @WebViewExposed
    public static void open(Integer activityId, JSONArray views, Integer orientation, JSONArray keyevents, Integer systemUiVisibility, Boolean hardwareAcceleration, Boolean isTransparent, WebViewCallback callback) {
        android.content.Intent intent;
        if (!hardwareAcceleration.booleanValue() && isTransparent.booleanValue()) {
            DeviceLog.debug("Unity Ads opening new transparent ad unit activity, hardware acceleration disabled");
            intent = new android.content.Intent(ClientProperties.getActivity(), (Class<?>) AdUnitTransparentSoftwareActivity.class);
        } else if (hardwareAcceleration.booleanValue() && !isTransparent.booleanValue()) {
            DeviceLog.debug("Unity Ads opening new hardware accelerated ad unit activity");
            intent = new android.content.Intent(ClientProperties.getActivity(), (Class<?>) AdUnitActivity.class);
        } else if (hardwareAcceleration.booleanValue() && isTransparent.booleanValue()) {
            DeviceLog.debug("Unity Ads opening new hardware accelerated transparent ad unit activity");
            intent = new android.content.Intent(ClientProperties.getActivity(), (Class<?>) AdUnitTransparentActivity.class);
        } else {
            DeviceLog.debug("Unity Ads opening new ad unit activity, hardware acceleration disabled");
            intent = new android.content.Intent(ClientProperties.getActivity(), (Class<?>) AdUnitSoftwareActivity.class);
        }
        safedk_Intent_addFlags_0e74ef143ff6b4db2d2ac3ec8bd8b4df(intent, 268500992);
        if (activityId != null) {
            try {
                safedk_Intent_putExtra_b31e690a1e346846dff74fe73f780049(intent, AdUnitActivity.EXTRA_ACTIVITY_ID, activityId.intValue());
                setCurrentAdUnitActivityId(activityId.intValue());
                try {
                    safedk_Intent_putExtra_79a417990f9665d4b09e93cd56efbd11(intent, "views", getViewList(views));
                    if (keyevents != null) {
                        try {
                            safedk_Intent_putExtra_ae84de6496a656442b0f2b4cc3877f31(intent, AdUnitActivity.EXTRA_KEY_EVENT_LIST, getKeyEventList(keyevents));
                        } catch (Exception e) {
                            DeviceLog.exception("Error parsing views from viewList", e);
                            callback.error(AdUnitError.CORRUPTED_KEYEVENTLIST, keyevents, e.getMessage());
                            return;
                        }
                    }
                    safedk_Intent_putExtra_ae84de6496a656442b0f2b4cc3877f31(intent, AdUnitActivity.EXTRA_SYSTEM_UI_VISIBILITY, systemUiVisibility);
                    safedk_Intent_putExtra_ae84de6496a656442b0f2b4cc3877f31(intent, "orientation", orientation);
                    safedk_Activity_startActivity_9d898b58165fa4ba0e12c3900a2b8533(ClientProperties.getActivity(), intent);
                    DeviceLog.debug("Opened AdUnitActivity with: " + views.toString());
                    callback.invoke(new Object[0]);
                    return;
                } catch (Exception e2) {
                    DeviceLog.exception("Error parsing views from viewList", e2);
                    callback.error(AdUnitError.CORRUPTED_VIEWLIST, views, e2.getMessage());
                    return;
                }
            } catch (Exception e3) {
                DeviceLog.exception("Could not set activityId for intent", e3);
                callback.error(AdUnitError.ACTIVITY_ID, Integer.valueOf(activityId.intValue()), e3.getMessage());
                return;
            }
        }
        DeviceLog.error("Activity ID is NULL");
        callback.error(AdUnitError.ACTIVITY_ID, "Activity ID NULL");
    }

    @WebViewExposed
    public static void close(WebViewCallback callback) {
        if (getAdUnitActivity() != null) {
            getAdUnitActivity().finish();
            callback.invoke(new Object[0]);
        } else {
            callback.error(AdUnitError.ADUNIT_NULL, new Object[0]);
        }
    }

    @WebViewExposed
    public static void setViews(final JSONArray views, WebViewCallback callback) {
        boolean corrupted = false;
        try {
            getViewList(views);
        } catch (JSONException e) {
            callback.error(AdUnitError.CORRUPTED_VIEWLIST, views);
            corrupted = true;
        }
        if (!corrupted) {
            Utilities.runOnUiThread(new Runnable() { // from class: com.unity3d.ads.api.AdUnit.1
                @Override // java.lang.Runnable
                public void run() {
                    if (AdUnit.getAdUnitActivity() != null) {
                        try {
                            AdUnit.getAdUnitActivity().setViews(AdUnit.getViewList(views));
                        } catch (Exception e2) {
                            DeviceLog.exception("Corrupted viewlist", e2);
                        }
                    }
                }
            });
        }
        if (getAdUnitActivity() != null) {
            callback.invoke(views);
        } else {
            callback.error(AdUnitError.ADUNIT_NULL, new Object[0]);
        }
    }

    @WebViewExposed
    public static void getViews(WebViewCallback callback) {
        if (getAdUnitActivity() != null) {
            String[] views = getAdUnitActivity().getViews();
            callback.invoke(new JSONArray((Collection) Arrays.asList(views)));
        } else {
            callback.error(AdUnitError.ADUNIT_NULL, new Object[0]);
        }
    }

    @WebViewExposed
    public static void setOrientation(final Integer orientation, WebViewCallback callback) {
        Utilities.runOnUiThread(new Runnable() { // from class: com.unity3d.ads.api.AdUnit.2
            @Override // java.lang.Runnable
            public void run() {
                if (AdUnit.getAdUnitActivity() != null) {
                    AdUnit.getAdUnitActivity().setOrientation(orientation.intValue());
                }
            }
        });
        if (getAdUnitActivity() != null) {
            callback.invoke(orientation);
        } else {
            callback.error(AdUnitError.ADUNIT_NULL, new Object[0]);
        }
    }

    @WebViewExposed
    public static void getOrientation(WebViewCallback callback) {
        if (getAdUnitActivity() != null) {
            callback.invoke(Integer.valueOf(getAdUnitActivity().getRequestedOrientation()));
        } else {
            callback.error(AdUnitError.ADUNIT_NULL, new Object[0]);
        }
    }

    @WebViewExposed
    public static void setKeepScreenOn(final Boolean screenOn, WebViewCallback callback) {
        Utilities.runOnUiThread(new Runnable() { // from class: com.unity3d.ads.api.AdUnit.3
            @Override // java.lang.Runnable
            public void run() {
                if (AdUnit.getAdUnitActivity() != null) {
                    AdUnit.getAdUnitActivity().setKeepScreenOn(screenOn.booleanValue());
                }
            }
        });
        if (getAdUnitActivity() != null) {
            callback.invoke(new Object[0]);
        } else {
            callback.error(AdUnitError.ADUNIT_NULL, new Object[0]);
        }
    }

    @WebViewExposed
    public static void setSystemUiVisibility(final Integer systemUiVisibility, WebViewCallback callback) {
        Utilities.runOnUiThread(new Runnable() { // from class: com.unity3d.ads.api.AdUnit.4
            @Override // java.lang.Runnable
            public void run() {
                if (AdUnit.getAdUnitActivity() != null) {
                    AdUnit.getAdUnitActivity().setSystemUiVisibility(systemUiVisibility.intValue());
                }
            }
        });
        if (getAdUnitActivity() != null) {
            callback.invoke(systemUiVisibility);
        } else {
            callback.error(AdUnitError.ADUNIT_NULL, new Object[0]);
        }
    }

    @WebViewExposed
    public static void setKeyEventList(JSONArray keyevents, WebViewCallback callback) {
        if (getAdUnitActivity() != null) {
            try {
                getAdUnitActivity().setKeyEventList(getKeyEventList(keyevents));
                callback.invoke(keyevents);
                return;
            } catch (Exception e) {
                DeviceLog.exception("Error parsing views from viewList", e);
                callback.error(AdUnitError.CORRUPTED_KEYEVENTLIST, keyevents, e.getMessage());
                return;
            }
        }
        callback.error(AdUnitError.ADUNIT_NULL, new Object[0]);
    }

    @WebViewExposed
    public static void setViewFrame(final String view, final Integer x, final Integer y, final Integer width, final Integer height, WebViewCallback callback) {
        Utilities.runOnUiThread(new Runnable() { // from class: com.unity3d.ads.api.AdUnit.5
            @Override // java.lang.Runnable
            public void run() {
                if (AdUnit.getAdUnitActivity() != null) {
                    AdUnit.getAdUnitActivity().setViewFrame(view, x.intValue(), y.intValue(), width.intValue(), height.intValue());
                }
            }
        });
        if (getAdUnitActivity() != null) {
            callback.invoke(new Object[0]);
        } else {
            callback.error(AdUnitError.ADUNIT_NULL, new Object[0]);
        }
    }

    @WebViewExposed
    public static void getViewFrame(String view, WebViewCallback callback) {
        if (getAdUnitActivity() != null) {
            if (getAdUnitActivity().getViewFrame(view) != null) {
                Map<String, Integer> map = getAdUnitActivity().getViewFrame(view);
                callback.invoke(map.get("x"), map.get("y"), map.get("width"), map.get("height"));
                return;
            } else {
                callback.error(AdUnitError.UNKNOWN_VIEW, new Object[0]);
                return;
            }
        }
        callback.error(AdUnitError.ADUNIT_NULL, new Object[0]);
    }

    @WebViewExposed
    public static void startMotionEventCapture(Integer maxEvents, WebViewCallback callback) {
        if (getAdUnitActivity() != null) {
            if (getAdUnitActivity().getLayout() != null) {
                getAdUnitActivity().getLayout().startCapture(maxEvents.intValue());
                callback.invoke(new Object[0]);
                return;
            } else {
                callback.error(AdUnitError.LAYOUT_NULL, new Object[0]);
                return;
            }
        }
        callback.error(AdUnitError.ADUNIT_NULL, new Object[0]);
    }

    @WebViewExposed
    public static void endMotionEventCapture(WebViewCallback callback) {
        if (getAdUnitActivity() != null) {
            if (getAdUnitActivity().getLayout() != null) {
                getAdUnitActivity().getLayout().endCapture();
                callback.invoke(new Object[0]);
                return;
            } else {
                callback.error(AdUnitError.LAYOUT_NULL, new Object[0]);
                return;
            }
        }
        callback.error(AdUnitError.ADUNIT_NULL, new Object[0]);
    }

    @WebViewExposed
    public static void clearMotionEventCapture(WebViewCallback callback) {
        if (getAdUnitActivity() != null) {
            if (getAdUnitActivity().getLayout() != null) {
                getAdUnitActivity().getLayout().clearCapture();
                callback.invoke(new Object[0]);
                return;
            } else {
                callback.error(AdUnitError.LAYOUT_NULL, new Object[0]);
                return;
            }
        }
        callback.error(AdUnitError.ADUNIT_NULL, new Object[0]);
    }

    @WebViewExposed
    public static void getMotionEventCount(JSONArray eventTypes, WebViewCallback callback) {
        ArrayList<Integer> requestedEventTypes = new ArrayList<>();
        for (int i = 0; i < eventTypes.length(); i++) {
            try {
                requestedEventTypes.add(Integer.valueOf(eventTypes.getInt(i)));
            } catch (Exception e) {
                DeviceLog.exception("Error retrieving int from eventTypes", e);
            }
        }
        if (getAdUnitActivity() != null) {
            if (getAdUnitActivity().getLayout() != null) {
                if (getAdUnitActivity().getLayout().getCurrentEventCount() >= getAdUnitActivity().getLayout().getMaxEventCount()) {
                    callback.error(AdUnitError.MAX_MOTION_EVENT_COUNT_REACHED, new Object[0]);
                    return;
                }
                SparseIntArray counts = getAdUnitActivity().getLayout().getEventCount(requestedEventTypes);
                JSONObject retObj = new JSONObject();
                for (int i2 = 0; i2 < counts.size(); i2++) {
                    int key = counts.keyAt(i2);
                    int value = counts.get(key);
                    try {
                        retObj.put(Integer.toString(key), value);
                    } catch (Exception e2) {
                        DeviceLog.exception("Error building response JSON", e2);
                    }
                }
                callback.invoke(retObj);
                return;
            }
            callback.error(AdUnitError.LAYOUT_NULL, new Object[0]);
            return;
        }
        callback.error(AdUnitError.ADUNIT_NULL, new Object[0]);
    }

    @WebViewExposed
    public static void getMotionEventData(JSONObject infoIndices, WebViewCallback webViewCallback) {
        Iterator<String> infoIterator = infoIndices.keys();
        SparseArray<ArrayList<Integer>> requestedInfos = new SparseArray<>();
        while (infoIterator.hasNext()) {
            String key = infoIterator.next();
            int keyInt = Integer.parseInt(key);
            if (requestedInfos.get(keyInt) == null) {
                requestedInfos.put(keyInt, new ArrayList<>());
            }
            JSONArray keyIndices = null;
            try {
                keyIndices = infoIndices.getJSONArray(key);
            } catch (Exception e) {
                DeviceLog.exception("Couldn't fetch keyIndices", e);
            }
            if (keyIndices != null) {
                for (int i = 0; i < keyIndices.length(); i++) {
                    try {
                        requestedInfos.get(keyInt).add(Integer.valueOf(keyIndices.getInt(i)));
                    } catch (Exception e2) {
                        DeviceLog.exception("Couldn't add value to requested infos", e2);
                    }
                }
            }
        }
        if (getAdUnitActivity() != null) {
            if (getAdUnitActivity().getLayout() != null) {
                if (getAdUnitActivity().getLayout().getCurrentEventCount() >= getAdUnitActivity().getLayout().getMaxEventCount()) {
                    webViewCallback.error(AdUnitError.MAX_MOTION_EVENT_COUNT_REACHED, new Object[0]);
                    return;
                }
                SparseArray<SparseArray<AdUnitMotionEvent>> eventInfos = getAdUnitActivity().getLayout().getEvents(requestedInfos);
                JSONObject jSONObject = new JSONObject();
                for (int eventTypeIndex = 0; eventTypeIndex < eventInfos.size(); eventTypeIndex++) {
                    int key2 = eventInfos.keyAt(eventTypeIndex);
                    SparseArray<AdUnitMotionEvent> values = eventInfos.get(key2);
                    JSONObject typeObj = new JSONObject();
                    for (int motionEventIndex = 0; motionEventIndex < values.size(); motionEventIndex++) {
                        JSONObject eventObj = new JSONObject();
                        int eventKey = values.keyAt(motionEventIndex);
                        AdUnitMotionEvent motionEvent = values.get(eventKey);
                        try {
                            eventObj.put("action", motionEvent.getAction());
                            eventObj.put("isObscured", motionEvent.isObscured());
                            eventObj.put("toolType", motionEvent.getToolType());
                            eventObj.put("source", motionEvent.getSource());
                            eventObj.put("deviceId", motionEvent.getDeviceId());
                            eventObj.put("x", motionEvent.getX());
                            eventObj.put("y", motionEvent.getY());
                            eventObj.put("eventTime", motionEvent.getEventTime());
                            eventObj.put("pressure", motionEvent.getPressure());
                            eventObj.put("size", motionEvent.getSize());
                            typeObj.put(Integer.toString(eventKey), eventObj);
                        } catch (Exception e3) {
                            DeviceLog.debug("Couldn't construct event info", e3);
                        }
                    }
                    try {
                        jSONObject.put(Integer.toString(key2), typeObj);
                    } catch (Exception e4) {
                        DeviceLog.debug("Couldn't construct info object", e4);
                    }
                }
                webViewCallback.invoke(jSONObject);
                return;
            }
            webViewCallback.error(AdUnitError.LAYOUT_NULL, new Object[0]);
            return;
        }
        webViewCallback.error(AdUnitError.ADUNIT_NULL, new Object[0]);
    }

    @WebViewExposed
    public static void getCurrentMotionEventCount(WebViewCallback callback) {
        if (getAdUnitActivity() != null) {
            if (getAdUnitActivity().getLayout() != null) {
                callback.invoke(Integer.valueOf(getAdUnitActivity().getLayout().getCurrentEventCount()));
                return;
            } else {
                callback.error(AdUnitError.LAYOUT_NULL, new Object[0]);
                return;
            }
        }
        callback.error(AdUnitError.ADUNIT_NULL, new Object[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String[] getViewList(JSONArray views) throws JSONException {
        String[] viewList = new String[views.length()];
        for (int viewidx = 0; viewidx < views.length(); viewidx++) {
            viewList[viewidx] = views.getString(viewidx);
        }
        return viewList;
    }

    private static ArrayList<Integer> getKeyEventList(JSONArray keyevents) throws JSONException {
        ArrayList<Integer> keyEvents = new ArrayList<>();
        for (Integer idx = 0; idx.intValue() < keyevents.length(); idx = Integer.valueOf(idx.intValue() + 1)) {
            keyEvents.add(Integer.valueOf(keyevents.getInt(idx.intValue())));
        }
        return keyEvents;
    }
}
