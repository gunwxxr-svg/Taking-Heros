package com.my.target.core.parsers;

import android.content.Context;
import android.support.annotation.NonNull;
import android.text.TextUtils;
import com.my.target.ae;
import com.my.target.bf;
import com.my.target.bg;
import com.my.target.common.models.ImageData;
import com.my.target.dv;
import org.json.JSONObject;

/* JADX INFO: compiled from: InterstitialAdSectionParser.java */
/* JADX INFO: loaded from: classes3.dex */
public final class e {

    @NonNull
    private final com.my.target.b adConfig;

    @NonNull
    private final Context context;

    @NonNull
    private final ae z;

    @NonNull
    public static e b(@NonNull ae aeVar, @NonNull com.my.target.b bVar, @NonNull Context context) {
        return new e(aeVar, bVar, context);
    }

    private e(@NonNull ae aeVar, @NonNull com.my.target.b bVar, @NonNull Context context) {
        this.z = aeVar;
        this.adConfig = bVar;
        this.context = context;
    }

    public final void a(@NonNull JSONObject jSONObject, @NonNull dv dvVar) {
        bf.b(this.z, this.adConfig, this.context).a(jSONObject, dvVar);
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("settings");
        if (jSONObjectOptJSONObject == null) {
            return;
        }
        String strOptString = jSONObjectOptJSONObject.optString("close_icon_hd");
        if (!TextUtils.isEmpty(strOptString)) {
            dvVar.setCloseIcon(ImageData.newImageData(strOptString));
        }
        String strOptString2 = jSONObjectOptJSONObject.optString("play_icon_hd");
        if (!TextUtils.isEmpty(strOptString2)) {
            dvVar.setPlayIcon(ImageData.newImageData(strOptString2));
        }
        String strOptString3 = jSONObjectOptJSONObject.optString("store_icon_hd");
        if (!TextUtils.isEmpty(strOptString3)) {
            dvVar.setStoreIcon(ImageData.newImageData(strOptString3));
        }
        dvVar.a(jSONObjectOptJSONObject.optBoolean("closeOnClick", dvVar.k()));
        dvVar.setAllowCloseDelay((float) jSONObjectOptJSONObject.optDouble("allowCloseDelay", dvVar.getAllowCloseDelay()));
        dvVar.setStyle(jSONObjectOptJSONObject.optInt("style", dvVar.getStyle()));
        JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("video");
        if (jSONObjectOptJSONObject2 == null) {
            return;
        }
        bg.b(dvVar, this.z, this.adConfig, this.context).a(jSONObjectOptJSONObject2, dvVar.getVideoSettings());
    }
}
