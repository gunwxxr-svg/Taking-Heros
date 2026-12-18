package com.safedk.android.internal;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.telephony.TelephonyManager;
import com.safedk.android.utils.Logger;
import java.util.Iterator;
import java.util.Locale;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class DeviceData {
    private static final String h = "DeviceData";
    private static final String i = "values";
    private static final String j = "operator";
    private static final String k = "lte";
    private static final String l = "gte";
    private static final String m = "deactivationPercentage";
    private static final String n = "appVersionName";
    String a;
    String b;
    String c;
    int d;
    int e;
    String f;
    String g;

    private enum CriteriaField {
        deviceModel,
        manufacturer,
        country,
        appVersionCode,
        androidVersion,
        osVersion,
        appDeviceIDs
    }

    private DeviceData() {
    }

    public DeviceData(Context context) {
        this.a = Build.MODEL;
        this.b = Build.MANUFACTURER.toLowerCase();
        this.e = Build.VERSION.SDK_INT;
        this.c = a(context);
        try {
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), 0);
            this.f = packageInfo.versionName;
            this.d = packageInfo.versionCode;
        } catch (PackageManager.NameNotFoundException e) {
            e.printStackTrace();
        }
    }

    public boolean a(String str, JSONObject jSONObject) {
        Object objC;
        boolean z;
        if (jSONObject == null) {
            return false;
        }
        try {
            Iterator<String> itKeys = jSONObject.keys();
            boolean z2 = true;
            while (itKeys.hasNext() && z2) {
                String next = itKeys.next();
                if (!next.equals("toggles") && !next.equals(m) && (objC = c(next)) != null) {
                    try {
                        JSONObject jSONObject2 = jSONObject.getJSONObject(next);
                        JSONArray jSONArray = jSONObject2.getJSONArray("values");
                        int i2 = 0;
                        z2 = false;
                        while (i2 < jSONArray.length()) {
                            String strOptString = jSONObject2.optString(j);
                            if (strOptString.equals(k) && ((Integer) objC).intValue() < jSONArray.getInt(i2)) {
                                z = true;
                            } else if (!strOptString.equals(l) || ((Integer) objC).intValue() <= jSONArray.getInt(i2)) {
                                z = (b(strOptString) && jSONArray.get(i2).equals(objC.toString())) ? true : z2;
                            } else {
                                z = true;
                            }
                            i2++;
                            z2 = z;
                        }
                    } catch (JSONException e) {
                        Logger.e(h, "Failed to parse criteria json", e);
                    } catch (Exception e2) {
                        Logger.e(h, "Failed to check criteria match", e2);
                    }
                }
            }
            if (z2) {
                boolean zB = b(str, jSONObject);
                Logger.d(h, "Deactivation rule: sdk = " + str + " rule = " + jSONObject + " apply = " + zB);
                return zB;
            }
            return z2;
        } catch (Throwable th) {
            Logger.e(h, "Caught exception", th);
            new com.safedk.android.analytics.a.c().b(th);
            return false;
        }
    }

    private boolean b(String str, JSONObject jSONObject) {
        try {
            if (!jSONObject.has(m)) {
                return true;
            }
            int i2 = jSONObject.getJSONObject(m).getInt("values");
            Logger.d(h, "Deactivation rule should apply to " + i2 + "% of the user");
            if (a(str + jSONObject.toString(), this.g) < i2) {
                return true;
            }
            return false;
        } catch (NumberFormatException e) {
            Logger.e(h, "Failed to convert percentage value to integer", e);
            return true;
        } catch (JSONException e2) {
            Logger.e(h, "Failed to get percentage value from deactivation rule", e2);
            return true;
        } catch (Throwable th) {
            Logger.e(h, "Failed to apply deactivation rule", th);
            return true;
        }
    }

    public static long a(String str, String str2) {
        return (((str + str2).hashCode() % 100) + 100) % 100;
    }

    private boolean b(String str) {
        return str == null || str.length() == 0 || str.equals("equals");
    }

    private Object c(String str) {
        Object objValueOf = null;
        try {
            switch (CriteriaField.valueOf(str)) {
                case deviceModel:
                    objValueOf = this.a;
                    break;
                case manufacturer:
                    objValueOf = this.b;
                    break;
                case country:
                    objValueOf = this.c;
                    break;
                case appVersionCode:
                    objValueOf = Integer.valueOf(this.d);
                    break;
                case androidVersion:
                case osVersion:
                    objValueOf = Integer.valueOf(this.e);
                    break;
                case appDeviceIDs:
                    objValueOf = this.g;
                    break;
            }
        } catch (Exception e) {
            Logger.e(h, e.getMessage(), e);
        }
        return objValueOf;
    }

    public JSONObject a() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(CriteriaField.country.toString(), this.c);
            jSONObject.put(CriteriaField.deviceModel.toString(), this.a);
            jSONObject.put(CriteriaField.manufacturer.toString(), this.b);
            jSONObject.put(CriteriaField.osVersion.toString(), this.e);
        } catch (JSONException e) {
            Logger.d(h, "exception while parsing audience data");
        }
        return jSONObject;
    }

    public String b() {
        return this.c;
    }

    private String a(Context context) {
        return b(context);
    }

    /* JADX WARN: Code duplicated, block: B:18:0x003f  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:18:0x003f -> B:19:0x0025). Please report as a decompilation issue!!! */
    private String b(Context context) {
        String upperCase;
        try {
            TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
            String simCountryIso = telephonyManager.getSimCountryIso();
            if (telephonyManager.getPhoneType() != 2) {
                String networkCountryIso = telephonyManager.getNetworkCountryIso();
                if (networkCountryIso != null && networkCountryIso.length() == 2) {
                    upperCase = networkCountryIso.toUpperCase(Locale.US);
                } else if (simCountryIso != null && simCountryIso.length() == 2) {
                    upperCase = simCountryIso.toUpperCase(Locale.US);
                } else {
                    upperCase = null;
                }
            } else {
                upperCase = null;
            }
        } catch (Exception e) {
            Logger.e(h, e.getMessage(), e);
        }
        return upperCase;
    }

    public JSONObject c() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(CriteriaField.deviceModel.toString(), this.a);
            jSONObject.put(CriteriaField.manufacturer.toString(), this.b);
            jSONObject.put(CriteriaField.country.toString(), this.c);
            jSONObject.put(CriteriaField.appVersionCode.toString(), this.d);
            jSONObject.put(n, this.f);
            jSONObject.put(CriteriaField.androidVersion.toString(), this.e);
        } catch (JSONException e) {
            e.printStackTrace();
        }
        return jSONObject;
    }

    public void a(String str) {
        this.g = str;
    }

    public String d() {
        return this.g;
    }
}
