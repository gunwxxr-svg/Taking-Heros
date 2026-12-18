package com.my.target.core.parsers;

import android.content.Context;
import android.support.annotation.NonNull;
import com.my.target.ae;
import com.my.target.al;
import com.my.target.bf;
import com.my.target.common.models.AudioData;
import com.my.target.fm;
import org.json.JSONObject;

/* JADX INFO: compiled from: InstreamAudioAdSectionParser.java */
/* JADX INFO: loaded from: classes3.dex */
public final class k {

    @NonNull
    private final bf H;

    @NonNull
    public static k a(@NonNull ae aeVar, @NonNull com.my.target.b bVar, @NonNull Context context) {
        return new k(aeVar, bVar, context);
    }

    private k(@NonNull ae aeVar, @NonNull com.my.target.b bVar, @NonNull Context context) {
        this.H = bf.b(aeVar, bVar, context);
    }

    public final void a(@NonNull JSONObject jSONObject, @NonNull fm fmVar) {
        this.H.a(jSONObject, fmVar);
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("settings");
        if (jSONObjectOptJSONObject != null) {
            for (al<AudioData> alVar : fmVar.i()) {
                JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject(alVar.getName());
                if (jSONObjectOptJSONObject2 != null) {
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
