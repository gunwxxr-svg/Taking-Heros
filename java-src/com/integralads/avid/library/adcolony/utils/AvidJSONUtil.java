package com.integralads.avid.library.adcolony.utils;

import android.content.Context;
import android.content.res.Resources;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class AvidJSONUtil {
    public static final String KEY_CHILD_VIEWS = "childViews";
    public static final String KEY_HEIGHT = "height";
    public static final String KEY_ID = "id";
    public static final String KEY_IS_FRIENDLY_OBSTRUCTION_FOR = "isFriendlyObstructionFor";
    public static final String KEY_ROOT_VIEW = "rootView";
    public static final String KEY_TIMESTAMP = "timestamp";
    public static final String KEY_WIDTH = "width";
    public static final String KEY_X = "x";
    public static final String KEY_Y = "y";
    static float a;
    private static String[] b;

    static {
        Logger.d("IntegralAdScience|SafeDK: Execution> Lcom/integralads/avid/library/adcolony/utils/AvidJSONUtil;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.integralads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.integralads", "Lcom/integralads/avid/library/adcolony/utils/AvidJSONUtil;-><clinit>()V");
            safedk_AvidJSONUtil_clinit_35d001e32494cc7f065d4c16938675bd();
            startTimeStats.stopMeasure("Lcom/integralads/avid/library/adcolony/utils/AvidJSONUtil;-><clinit>()V");
        }
    }

    static void safedk_AvidJSONUtil_clinit_35d001e32494cc7f065d4c16938675bd() {
        b = new String[]{"x", "y", "width", "height"};
        a = Resources.getSystem().getDisplayMetrics().density;
    }

    public static void init(Context context) {
        if (context != null) {
            a = context.getResources().getDisplayMetrics().density;
        }
    }

    public static JSONObject getEmptyTreeJSONObject() {
        return getTreeJSONObject(getViewState(0, 0, 0, 0), AvidTimestamp.getCurrentTime());
    }

    public static JSONObject getTreeJSONObject(JSONObject rootJSONObject, double timestamp) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("timestamp", timestamp);
            jSONObject.put("rootView", rootJSONObject);
        } catch (JSONException e) {
            AvidLogs.e("Error with creating treeJSONObject", e);
        }
        return jSONObject;
    }

    public static JSONObject getViewState(int x, int y, int width, int height) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("x", a(x));
            jSONObject.put("y", a(y));
            jSONObject.put("width", a(width));
            jSONObject.put("height", a(height));
        } catch (JSONException e) {
            AvidLogs.e("Error with creating viewStateObject", e);
        }
        return jSONObject;
    }

    static float a(int i) {
        return i / a;
    }

    public static void addAvidId(JSONObject state, String avidId) {
        try {
            state.put("id", avidId);
        } catch (JSONException e) {
            AvidLogs.e("Error with setting avid id", e);
        }
    }

    public static void addFriendlyObstruction(JSONObject state, List<String> sessionIds) {
        JSONArray jSONArray = new JSONArray();
        Iterator<String> it = sessionIds.iterator();
        while (it.hasNext()) {
            jSONArray.put(it.next());
        }
        try {
            state.put("isFriendlyObstructionFor", jSONArray);
        } catch (JSONException e) {
            AvidLogs.e("Error with setting friendly obstruction", e);
        }
    }

    public static void addChildState(JSONObject state, JSONObject childState) {
        try {
            JSONArray jSONArrayOptJSONArray = state.optJSONArray("childViews");
            if (jSONArrayOptJSONArray == null) {
                jSONArrayOptJSONArray = new JSONArray();
                state.put("childViews", jSONArrayOptJSONArray);
            }
            jSONArrayOptJSONArray.put(childState);
        } catch (JSONException e) {
            e.printStackTrace();
        }
    }

    public static void fixStateFrame(JSONObject state) {
        JSONArray jSONArrayOptJSONArray = state.optJSONArray("childViews");
        if (jSONArrayOptJSONArray != null) {
            int length = jSONArrayOptJSONArray.length();
            int iMax = 0;
            int iMax2 = 0;
            for (int i = 0; i < length; i++) {
                JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i);
                if (jSONObjectOptJSONObject != null) {
                    int iOptInt = jSONObjectOptJSONObject.optInt("x");
                    int iOptInt2 = jSONObjectOptJSONObject.optInt("y");
                    int iOptInt3 = jSONObjectOptJSONObject.optInt("width");
                    int iOptInt4 = jSONObjectOptJSONObject.optInt("height");
                    iMax2 = Math.max(iMax2, iOptInt + iOptInt3);
                    iMax = Math.max(iMax, iOptInt4 + iOptInt2);
                }
            }
            try {
                state.put("width", iMax2);
                state.put("height", iMax);
            } catch (JSONException e) {
                e.printStackTrace();
            }
        }
    }

    public static boolean equalStates(@NonNull JSONObject state1, @Nullable JSONObject state2) {
        return state2 != null && a(state1, state2) && b(state1, state2) && c(state1, state2) && d(state1, state2);
    }

    private static boolean a(JSONObject jSONObject, JSONObject jSONObject2) {
        for (String str : b) {
            if (jSONObject.optDouble(str) != jSONObject2.optDouble(str)) {
                return false;
            }
        }
        return true;
    }

    private static boolean b(JSONObject jSONObject, JSONObject jSONObject2) {
        return jSONObject.optString("id", "").equals(jSONObject2.optString("id", ""));
    }

    private static boolean c(JSONObject jSONObject, JSONObject jSONObject2) {
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("isFriendlyObstructionFor");
        JSONArray jSONArrayOptJSONArray2 = jSONObject2.optJSONArray("isFriendlyObstructionFor");
        if (!a(jSONArrayOptJSONArray, jSONArrayOptJSONArray2)) {
            return false;
        }
        if (jSONArrayOptJSONArray == null) {
            return true;
        }
        for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
            if (!jSONArrayOptJSONArray.optString(i, "").equals(jSONArrayOptJSONArray2.optString(i, ""))) {
                return false;
            }
        }
        return true;
    }

    private static boolean d(JSONObject jSONObject, JSONObject jSONObject2) {
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("childViews");
        JSONArray jSONArrayOptJSONArray2 = jSONObject2.optJSONArray("childViews");
        if (!a(jSONArrayOptJSONArray, jSONArrayOptJSONArray2)) {
            return false;
        }
        if (jSONArrayOptJSONArray == null) {
            return true;
        }
        for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
            if (!equalStates(jSONArrayOptJSONArray.optJSONObject(i), jSONArrayOptJSONArray2.optJSONObject(i))) {
                return false;
            }
        }
        return true;
    }

    private static boolean a(JSONArray jSONArray, JSONArray jSONArray2) {
        if (jSONArray == null && jSONArray2 == null) {
            return true;
        }
        if ((jSONArray != null || jSONArray2 == null) && (jSONArray == null || jSONArray2 != null)) {
            return jSONArray.length() == jSONArray2.length();
        }
        return false;
    }
}
