package com.my.target;

import android.content.Context;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.text.TextUtils;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: AdditionalDataParser.java */
/* JADX INFO: loaded from: classes4.dex */
public class bd {
    public static final int dQ = 5;

    @NonNull
    private final b adConfig;

    @NonNull
    private final Context bJ;

    @NonNull
    private final ae eo;

    /* JADX INFO: compiled from: AdditionalDataParser.java */
    /* JADX INFO: loaded from: classes3.dex */
    public interface a {
        public static final String ID = "id";
        public static final String TYPE = "type";
        public static final String URL = "url";
        public static final String eA = "hasPause";
        public static final String ep = "doAfter";
        public static final String eq = "doOnEmptyResponseFromId";
        public static final String er = "isMidrollPoint";
        public static final String es = "serviceStatistics";
        public static final String et = "pointP";
        public static final String eu = "point";
        public static final String ev = "allowClose";
        public static final String ew = "allowCloseDelay";
        public static final String ex = "allowSeek";
        public static final String ey = "allowSkip";
        public static final String ez = "allowTrackChange";
    }

    public static bd a(@NonNull ae aeVar, @NonNull b bVar, @NonNull Context context) {
        return new bd(aeVar, bVar, context);
    }

    private bd(@NonNull ae aeVar, @NonNull b bVar, @NonNull Context context) {
        this.eo = aeVar;
        this.adConfig = bVar;
        this.bJ = context;
    }

    @Nullable
    public ae c(@NonNull JSONObject jSONObject) {
        double d = -1.0d;
        int iG = this.eo.G();
        if (iG >= 5) {
            g.a("got additional data, but max redirects limit exceeded");
            return null;
        }
        int iOptInt = jSONObject.optInt("id", this.eo.getId());
        String strOptString = jSONObject.optString("url");
        if (TextUtils.isEmpty(strOptString)) {
            f(az.a.dZ, "No url in additionalData Id = " + iOptInt);
            return null;
        }
        ae aeVarM = ae.m(strOptString);
        aeVarM.a(iG + 1);
        aeVarM.setId(iOptInt);
        aeVarM.c(jSONObject.optBoolean(a.ep, aeVarM.y()));
        aeVarM.c(jSONObject.optInt(a.eq, aeVarM.z()));
        boolean zOptBoolean = jSONObject.optBoolean(a.er, aeVarM.A());
        aeVarM.e(zOptBoolean);
        aeVarM.setAllowCloseDelay((float) jSONObject.optDouble("allowCloseDelay", aeVarM.getAllowCloseDelay()));
        if (jSONObject.has("allowClose")) {
            aeVarM.a(Boolean.valueOf(jSONObject.optBoolean("allowClose")));
        }
        if (jSONObject.has("hasPause")) {
            aeVarM.b(Boolean.valueOf(jSONObject.optBoolean("hasPause")));
        }
        if (jSONObject.has(a.ex)) {
            aeVarM.c(Boolean.valueOf(jSONObject.optBoolean(a.ex)));
        }
        if (jSONObject.has(a.ey)) {
            aeVarM.d(Boolean.valueOf(jSONObject.optBoolean(a.ey)));
        }
        if (jSONObject.has(a.ez)) {
            aeVarM.e(Boolean.valueOf(jSONObject.optBoolean(a.ez)));
        }
        double dOptDouble = jSONObject.optDouble("point");
        if (Double.isNaN(dOptDouble)) {
            dOptDouble = -1.0d;
        } else if (dOptDouble < 0.0d) {
            f(az.a.dY, "Wrong value " + dOptDouble + " for point in additionalData object");
        }
        double dOptDouble2 = jSONObject.optDouble("pointP");
        if (Double.isNaN(dOptDouble2)) {
            dOptDouble2 = -1.0d;
        } else if (dOptDouble2 < 0.0d) {
            f(az.a.dY, "Wrong value " + dOptDouble2 + " for pointP in additionalData object");
        }
        if (!zOptBoolean || dOptDouble >= 0.0d || dOptDouble2 >= 0.0d) {
            d = dOptDouble;
        } else {
            dOptDouble2 = 50.0d;
        }
        aeVarM.setPoint((float) d);
        aeVarM.setPointP((float) dOptDouble2);
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray(a.es);
        if (jSONArrayOptJSONArray != null) {
            for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i);
                if (jSONObjectOptJSONObject != null) {
                    String strOptString2 = jSONObjectOptJSONObject.optString("type", "");
                    String strOptString3 = jSONObjectOptJSONObject.optString("url", "");
                    if (!TextUtils.isEmpty(strOptString2) && !TextUtils.isEmpty(strOptString3)) {
                        aeVarM.a(aq.b(strOptString2, strOptString3));
                    }
                }
            }
        }
        aeVarM.e(this.eo.F());
        aeVarM.f(this.eo.E());
        return aeVarM;
    }

    private void f(@NonNull String str, @NonNull String str2) {
        az.y(str).z(str2).h(this.adConfig.getSlotId()).A(this.eo.getUrl()).e(this.bJ);
    }
}
