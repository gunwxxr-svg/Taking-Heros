package com.my.target.core.parsers;

import android.content.Context;
import android.support.annotation.NonNull;
import android.util.Pair;
import com.my.target.ae;
import com.my.target.bf;
import com.my.target.fg;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: NativeAppwallAdSectionParser.java */
/* JADX INFO: loaded from: classes3.dex */
public final class i {

    @NonNull
    private final bf m;

    public static i a(@NonNull ae aeVar, @NonNull com.my.target.b bVar, @NonNull Context context) {
        return new i(aeVar, bVar, context);
    }

    private i(@NonNull ae aeVar, @NonNull com.my.target.b bVar, @NonNull Context context) {
        this.m = bf.b(aeVar, bVar, context);
    }

    public final void a(@NonNull JSONObject jSONObject, @NonNull fg fgVar) {
        this.m.a(jSONObject, fgVar);
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("settings");
        if (jSONObjectOptJSONObject == null) {
            return;
        }
        fgVar.setTitle(jSONObjectOptJSONObject.optString("title", fgVar.getTitle()));
        fgVar.b(jSONObjectOptJSONObject.optString("icon_hd", fgVar.g()));
        fgVar.c(jSONObjectOptJSONObject.optString("bubble_icon_hd", fgVar.h()));
        fgVar.d(jSONObjectOptJSONObject.optString("label_icon_hd", fgVar.i()));
        fgVar.e(jSONObjectOptJSONObject.optString("goto_app_icon_hd", fgVar.j()));
        fgVar.f(jSONObjectOptJSONObject.optString("item_highlight_icon", fgVar.k()));
        JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("icon_status");
        if (jSONArrayOptJSONArray == null) {
            return;
        }
        int length = jSONArrayOptJSONArray.length();
        for (int i = 0; i < length; i++) {
            JSONObject jSONObjectOptJSONObject2 = jSONArrayOptJSONArray.optJSONObject(i);
            if (jSONObjectOptJSONObject2 != null) {
                fgVar.f().add(new Pair<>(jSONObjectOptJSONObject2.optString("value"), jSONObjectOptJSONObject2.optString("icon_hd")));
            }
        }
    }
}
