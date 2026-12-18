package com.safedk.android.utils;

import android.content.SharedPreferences;
import android.text.TextUtils;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class d {
    public static final String a = "userUUID";
    public static final String b = "lastDownloadTime";
    public static final String c = "configuration";
    public static final String d = "last_reported_device_at";
    public static final String e = "last_reported_version";
    public static final String f = "configETag";
    public static final String g = "sdk_version";
    public static final String h = "isAlive";
    public static final String i = "isActive";
    public static final String j = "showDebugMsgs";
    public static final String k = "settings";
    private static final String l = "SharedPreferencesUtils";
    private static final String m = "last_foreground_time";
    private static final String n = "last_foreground_report";
    private static final String o = "sdk_versions_json";
    private static final String p = "is_reported";
    private final SharedPreferences q;
    private JSONObject r;

    public d(SharedPreferences sharedPreferences) {
        this.q = sharedPreferences;
    }

    public void a(int i2) {
        if (i2 != g()) {
            n();
        }
        this.r = m();
        a(this.r, SdksMapping.getAllSdkVersionsMap());
        Logger.d(l, "versions to report: " + this.r);
    }

    private JSONObject m() {
        String string = this.q.getString(o, "");
        try {
            if (!TextUtils.isEmpty(string)) {
                return new JSONObject(string);
            }
        } catch (JSONException e2) {
            Logger.e(l, "error while initSdkVersionsJson", e2);
        }
        return new JSONObject();
    }

    private void n() {
        Logger.d(l, "clean versions map");
        this.q.edit().remove(o).commit();
    }

    private void a(JSONObject jSONObject, Map<String, String> map) {
        if (SdksMapping.getAllSdkPackages().size() != jSONObject.length()) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                String key = entry.getKey();
                String value = entry.getValue();
                JSONObject jSONObject2 = null;
                try {
                    jSONObject2 = jSONObject.getJSONObject(key);
                } catch (JSONException e2) {
                }
                if (jSONObject2 != null) {
                    try {
                        if (!value.equals(jSONObject2.getString(g))) {
                            c(key, value);
                        }
                    } catch (JSONException e3) {
                        Logger.e(l, "error while parsing sdkVersionsJson", e3);
                    }
                } else {
                    c(key, value);
                }
            }
        }
        a(jSONObject);
    }

    private void a(JSONObject jSONObject) {
        SharedPreferences.Editor editorEdit = this.q.edit();
        editorEdit.putString(o, jSONObject.toString());
        editorEdit.commit();
    }

    private void c(String str, String str2) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(g, str2);
            jSONObject.put(p, false);
            this.r.put(str, jSONObject);
        } catch (JSONException e2) {
            Logger.e(l, "exception while addSdkVersion", e2);
        }
    }

    public void a() {
        try {
            Iterator<String> itKeys = this.r.keys();
            while (itKeys.hasNext()) {
                ((JSONObject) this.r.get(itKeys.next())).put(p, true);
            }
            a(this.r);
        } catch (JSONException e2) {
            Logger.e(l, "Caught Exception during markSdkVersionsReported", e2);
            new com.safedk.android.analytics.a.c().b(e2);
        }
    }

    public Map<String, String> b() {
        String str;
        String str2;
        Iterator<String> itKeys = this.r.keys();
        HashMap map = new HashMap();
        while (itKeys.hasNext()) {
            String string = "";
            try {
                String next = itKeys.next();
                try {
                    JSONObject jSONObject = this.r.getJSONObject(next);
                    if (!jSONObject.getBoolean(p)) {
                        String sdkUUIDByPackage = SdksMapping.getSdkUUIDByPackage(next);
                        string = jSONObject.getString(g);
                        map.put(sdkUUIDByPackage, string);
                    }
                } catch (JSONException e2) {
                    str2 = string;
                    str = next;
                    e = e2;
                    Logger.e(l, "exception while buildSdkVersionsToReport, skipping sdk: " + str + " with sdkVersion: " + str2, e);
                }
            } catch (JSONException e3) {
                e = e3;
                str = "";
                str2 = "";
            }
        }
        return map;
    }

    public void a(String str, String str2) {
        c(str, str2);
        Logger.d(l, String.format("added for sdk: %s, new version: %s", str, str2));
        a(this.r);
    }

    public String c() {
        return this.q.getString(a, null);
    }

    public long d() {
        return this.q.getLong(b, 0L);
    }

    public String e() {
        return this.q.getString(c, "");
    }

    public long f() {
        return this.q.getLong(d, 0L);
    }

    public int g() {
        return this.q.getInt(e, 0);
    }

    public long h() {
        return this.q.getLong(m, 0L);
    }

    public long i() {
        return this.q.getLong(n, 0L);
    }

    public JSONObject j() {
        return this.r;
    }

    public void a(long j2) {
        SharedPreferences.Editor editorEdit = this.q.edit();
        editorEdit.putLong(m, j2);
        editorEdit.commit();
    }

    public String k() {
        return this.q.getString(f, null);
    }

    public boolean a(String str) {
        SharedPreferences.Editor editorEdit = this.q.edit();
        editorEdit.putString(a, str);
        return editorEdit.commit();
    }

    public boolean l() {
        return this.q.contains(c);
    }

    public boolean a(long j2, int i2, long j3, long j4) {
        try {
            SharedPreferences.Editor editorEdit = this.q.edit();
            editorEdit.putLong(d, j2);
            editorEdit.putInt(e, i2);
            editorEdit.putLong(m, j3);
            if (j4 != 0) {
                editorEdit.putLong(n, j4);
            }
            return editorEdit.commit();
        } catch (Throwable th) {
            Logger.e(l, "Caught exception", th);
            new com.safedk.android.analytics.a.c().b(th);
            return false;
        }
    }

    public boolean b(String str, String str2) {
        try {
            SharedPreferences.Editor editorEdit = this.q.edit();
            editorEdit.putString(c, str);
            editorEdit.putLong(b, System.currentTimeMillis());
            if (str2 != null) {
                editorEdit.putString(f, str2);
            }
            return editorEdit.commit();
        } catch (Throwable th) {
            Logger.e(l, "Caught exception", th);
            new com.safedk.android.analytics.a.c().b(th);
            return false;
        }
    }
}
