package com.my.target;

import android.content.Context;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: NativeAdResponseParser.java */
/* JADX INFO: loaded from: classes4.dex */
public final class cp extends d<cs> {
    @Override // com.my.target.d
    @Nullable
    public final /* synthetic */ ak a(@NonNull String str, @NonNull ae aeVar, @Nullable ak akVar, @NonNull b bVar, @NonNull Context context) {
        JSONObject jSONObjectOptJSONObject;
        int length;
        cs csVarV = (cs) akVar;
        JSONObject jSONObjectA = a(str, context);
        if (jSONObjectA != null && (jSONObjectOptJSONObject = jSONObjectA.optJSONObject(bVar.getFormat())) != null) {
            JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("banners");
            if (jSONArrayOptJSONArray == null || jSONArrayOptJSONArray.length() <= 0) {
                return null;
            }
            if (csVarV == null) {
                csVarV = cs.v();
            }
            com.my.target.core.parsers.b.a(aeVar, bVar, context).a(jSONObjectOptJSONObject, csVarV);
            com.my.target.core.parsers.a aVarA = com.my.target.core.parsers.a.a(csVarV, aeVar, bVar, context);
            int bannersCount = bVar.getBannersCount();
            if (bannersCount > 0) {
                length = jSONArrayOptJSONArray.length();
                if (bannersCount <= length) {
                    length = bannersCount;
                }
            } else {
                length = 1;
            }
            for (int i = 0; i < length; i++) {
                JSONObject jSONObjectOptJSONObject2 = jSONArrayOptJSONArray.optJSONObject(i);
                if (jSONObjectOptJSONObject2 != null) {
                    com.my.target.core.models.banners.a aVarNewBanner = com.my.target.core.models.banners.a.newBanner();
                    aVarA.a(jSONObjectOptJSONObject2, aVarNewBanner);
                    csVarV.a(aVarNewBanner);
                }
            }
            if (csVarV.getBannersCount() > 0) {
                return csVarV;
            }
        }
        return null;
    }

    @NonNull
    public static d<cs> newParser() {
        return new cp();
    }

    private cp() {
    }
}
