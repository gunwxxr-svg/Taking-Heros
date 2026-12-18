package com.my.target;

import android.content.Context;
import android.support.annotation.NonNull;
import org.json.JSONObject;

/* JADX INFO: compiled from: CommonSectionParser.java */
/* JADX INFO: loaded from: classes4.dex */
public class bf {

    @NonNull
    private final b adConfig;

    @NonNull
    private final Context bJ;

    @NonNull
    private final ae eC;

    /* JADX INFO: compiled from: CommonSectionParser.java */
    /* JADX INFO: loaded from: classes3.dex */
    interface a {
        public static final String fc = "clickArea";
        public static final String fd = "extendedClickArea";
        public static final String fe = "advertisingLabel";
        public static final String ff = "settings";
    }

    @NonNull
    public static bf b(@NonNull ae aeVar, @NonNull b bVar, @NonNull Context context) {
        return new bf(aeVar, bVar, context);
    }

    private bf(@NonNull ae aeVar, @NonNull b bVar, @NonNull Context context) {
        this.eC = aeVar;
        this.adConfig = bVar;
        this.bJ = context;
    }

    public void a(@NonNull JSONObject jSONObject, @NonNull ak akVar) {
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("settings");
        if (jSONObjectOptJSONObject != null) {
            b(jSONObjectOptJSONObject, akVar);
        }
    }

    private void b(JSONObject jSONObject, ak akVar) {
        akVar.setAdvertisingLabel(jSONObject.optString(a.fe, ""));
        if (jSONObject.has("clickArea")) {
            int iOptInt = jSONObject.optInt("clickArea", -1);
            if (iOptInt <= 0) {
                az.y(az.a.dY).z("Bad ClickArea mask " + iOptInt + " in section").h(this.adConfig.getSlotId()).A(this.eC.getUrl()).e(this.bJ);
                return;
            } else {
                akVar.setClickArea(af.d(iOptInt));
                return;
            }
        }
        if (jSONObject.has("extendedClickArea")) {
            if (jSONObject.optBoolean("extendedClickArea", true)) {
                akVar.setClickArea(af.cd);
            } else {
                akVar.setClickArea(af.ce);
            }
        }
    }
}
