package com.my.target.core.parsers;

import android.content.Context;
import android.support.annotation.NonNull;
import com.my.target.ae;
import com.my.target.al;
import com.my.target.bf;
import com.my.target.common.models.VideoData;
import com.my.target.fq;
import org.json.JSONObject;

/* JADX INFO: compiled from: InstreamAdSectionParser.java */
/* JADX INFO: loaded from: classes3.dex */
public final class l {

    @NonNull
    private final bf I;

    @NonNull
    public static l a(@NonNull ae aeVar, @NonNull com.my.target.b bVar, @NonNull Context context) {
        return new l(aeVar, bVar, context);
    }

    private l(@NonNull ae aeVar, @NonNull com.my.target.b bVar, @NonNull Context context) {
        this.I = bf.b(aeVar, bVar, context);
    }

    public final void a(@NonNull JSONObject jSONObject, @NonNull fq fqVar) {
        this.I.a(jSONObject, fqVar);
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("settings");
        if (jSONObjectOptJSONObject != null) {
            for (al<VideoData> alVar : fqVar.i()) {
                JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject(alVar.getName());
                if (jSONObjectOptJSONObject2 != null) {
                    alVar.setAllowCloseDelay((float) jSONObjectOptJSONObject2.optDouble("allowCloseDelay", alVar.getAllowCloseDelay()));
                    alVar.setAllowClose(jSONObjectOptJSONObject2.optBoolean("allowClose", alVar.isAllowClose()));
                    alVar.e(jSONObjectOptJSONObject2.optInt("connectionTimeout", alVar.P()));
                    int iOptInt = jSONObjectOptJSONObject2.optInt("maxBannersShow", alVar.Q());
                    if (iOptInt == 0) {
                        iOptInt = -1;
                    }
                    alVar.f(iOptInt);
                }
            }
        }
    }
}
