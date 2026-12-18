package com.my.target.core.parsers;

import android.content.Context;
import android.support.annotation.NonNull;
import android.text.TextUtils;
import com.my.target.ae;
import com.my.target.bf;
import com.my.target.bh;
import com.my.target.common.models.ImageData;
import com.my.target.dw;
import org.json.JSONObject;

/* JADX INFO: compiled from: InterstitialSliderAdSectionParser.java */
/* JADX INFO: loaded from: classes3.dex */
public final class g {

    @NonNull
    private final bf C;

    @NonNull
    public static g c(@NonNull ae aeVar, @NonNull com.my.target.b bVar, @NonNull Context context) {
        return new g(aeVar, bVar, context);
    }

    private g(@NonNull ae aeVar, @NonNull com.my.target.b bVar, @NonNull Context context) {
        this.C = bf.b(aeVar, bVar, context);
    }

    public final void a(@NonNull JSONObject jSONObject, @NonNull dw dwVar) {
        this.C.a(jSONObject, dwVar);
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("settings");
        if (jSONObjectOptJSONObject == null) {
            return;
        }
        String strOptString = jSONObjectOptJSONObject.optString("close_icon_hd", "");
        if (!TextUtils.isEmpty(strOptString)) {
            dwVar.setCloseIcon(ImageData.newImageData(strOptString));
        }
        dwVar.setBackgroundColor(bh.a(jSONObjectOptJSONObject, "backgroundColor", dwVar.getBackgroundColor()));
        dwVar.b(bh.a(jSONObjectOptJSONObject, "markerColor", dwVar.n()));
        dwVar.a(bh.a(jSONObjectOptJSONObject, "activeMarkerColor", dwVar.m()));
    }
}
