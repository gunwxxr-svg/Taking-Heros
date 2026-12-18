package com.my.target;

import android.content.Context;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: InterstitialSliderAdResponseParser.java */
/* JADX INFO: loaded from: classes4.dex */
public final class dt extends d<dw> {
    @Override // com.my.target.d
    @Nullable
    public final /* synthetic */ ak a(@NonNull String str, @NonNull ae aeVar, @Nullable ak akVar, @NonNull b bVar, @NonNull Context context) {
        JSONObject jSONObjectOptJSONObject;
        dw dwVarL = (dw) akVar;
        JSONObject jSONObjectA = a(str, context);
        if (jSONObjectA != null && (jSONObjectOptJSONObject = jSONObjectA.optJSONObject(bVar.getFormat())) != null) {
            if (dwVarL == null) {
                dwVarL = dw.l();
            }
            com.my.target.core.parsers.g.c(aeVar, bVar, context).a(jSONObjectOptJSONObject, dwVarL);
            JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("banners");
            if (jSONArrayOptJSONArray == null || jSONArrayOptJSONArray.length() <= 0) {
                return null;
            }
            com.my.target.core.parsers.f fVarA = com.my.target.core.parsers.f.a(dwVarL, aeVar, bVar, context);
            for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                JSONObject jSONObjectOptJSONObject2 = jSONArrayOptJSONArray.optJSONObject(i);
                if (jSONObjectOptJSONObject2 != null) {
                    com.my.target.core.models.banners.g gVarNewBanner = com.my.target.core.models.banners.g.newBanner();
                    if (fVarA.a(jSONObjectOptJSONObject2, gVarNewBanner)) {
                        dwVarL.c(gVarNewBanner);
                    }
                }
            }
            if (dwVarL.getBannersCount() > 0) {
                return dwVarL;
            }
        }
        return null;
    }

    @NonNull
    public static d<dw> newParser() {
        return new dt();
    }

    private dt() {
    }
}
