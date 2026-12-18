package com.my.target;

import android.content.Context;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: StandardAdResponseParser.java */
/* JADX INFO: loaded from: classes4.dex */
public final class dc extends d<dh> {
    /* JADX WARN: Code duplicated, block: B:22:0x0064  */
    /* JADX WARN: Code duplicated, block: B:24:0x006a  */
    /* JADX WARN: Code duplicated, block: B:26:0x0074  */
    /* JADX WARN: Code duplicated, block: B:35:0x0077 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:36:0x0077 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:38:? A[RETURN, SYNTHETIC] */
    @Override // com.my.target.d
    @Nullable
    public final /* synthetic */ ak a(@NonNull String str, @NonNull ae aeVar, @Nullable ak akVar, @NonNull b bVar, @NonNull Context context) {
        JSONObject jSONObjectOptJSONObject;
        de deVarA;
        int i;
        JSONObject jSONObjectOptJSONObject2;
        com.my.target.core.models.banners.c cVarNewBanner;
        dh dhVarV = (dh) akVar;
        JSONObject jSONObjectA = a(str, context);
        if (jSONObjectA != null && (jSONObjectOptJSONObject = jSONObjectA.optJSONObject(bVar.getFormat())) != null) {
            JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("banners");
            if (jSONArrayOptJSONArray == null || jSONArrayOptJSONArray.length() <= 0) {
                return null;
            }
            if (dhVarV == null) {
                dhVarV = dh.v();
            }
            df.a(aeVar, bVar, context).a(jSONObjectOptJSONObject, dhVarV);
            if ("html".equals(dhVarV.w().g())) {
                if (jSONObjectA.has("html_wrapper")) {
                    dhVarV.setHtml(jSONObjectA.optString("html_wrapper"));
                    jSONObjectA.remove("html_wrapper");
                    dhVarV.setRawData(jSONObjectA);
                    deVarA = de.a(dhVarV, aeVar, bVar, context);
                    for (i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                        jSONObjectOptJSONObject2 = jSONArrayOptJSONArray.optJSONObject(i);
                        if (jSONObjectOptJSONObject2 != null) {
                            cVarNewBanner = com.my.target.core.models.banners.c.newBanner();
                            if (deVarA.a(jSONObjectOptJSONObject2, cVarNewBanner)) {
                                dhVarV.a(cVarNewBanner);
                            }
                        }
                    }
                    if (dhVarV.getBannersCount() > 0) {
                        return dhVarV;
                    }
                } else {
                    az.y(az.a.dZ).z("Section has no HTML_WRAPPER field, required for viewType = html").h(bVar.getSlotId()).A(aeVar.getUrl()).e(context);
                }
            } else {
                deVarA = de.a(dhVarV, aeVar, bVar, context);
                while (i < jSONArrayOptJSONArray.length()) {
                    jSONObjectOptJSONObject2 = jSONArrayOptJSONArray.optJSONObject(i);
                    if (jSONObjectOptJSONObject2 != null) {
                        cVarNewBanner = com.my.target.core.models.banners.c.newBanner();
                        if (deVarA.a(jSONObjectOptJSONObject2, cVarNewBanner)) {
                            dhVarV.a(cVarNewBanner);
                        }
                    }
                }
                if (dhVarV.getBannersCount() > 0) {
                    return dhVarV;
                }
            }
        }
        return null;
    }

    @NonNull
    public static d<dh> newParser() {
        return new dc();
    }

    private dc() {
    }
}
