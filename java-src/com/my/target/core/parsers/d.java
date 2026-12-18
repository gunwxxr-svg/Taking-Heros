package com.my.target.core.parsers;

import android.content.Context;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.text.TextUtils;
import com.my.target.ae;
import com.my.target.az;
import com.my.target.be;
import com.my.target.common.models.ImageData;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: InterstitialAdImageBannerParser.java */
/* JADX INFO: loaded from: classes4.dex */
public final class d {

    @NonNull
    private final com.my.target.b adConfig;

    @NonNull
    private final Context context;

    @NonNull
    private final ae z;

    @NonNull
    public static d a(@NonNull ae aeVar, @NonNull com.my.target.b bVar, @NonNull Context context) {
        return new d(aeVar, bVar, context);
    }

    private d(@NonNull ae aeVar, @NonNull com.my.target.b bVar, @NonNull Context context) {
        this.z = aeVar;
        this.adConfig = bVar;
        this.context = context;
    }

    public final boolean b(@NonNull JSONObject jSONObject, @NonNull com.my.target.core.models.banners.g gVar) {
        ImageData imageDataA;
        ImageData imageDataA2;
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("portrait");
        JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("landscape");
        if ((jSONArrayOptJSONArray == null || jSONArrayOptJSONArray.length() <= 0) && (jSONArrayOptJSONArray2 == null || jSONArrayOptJSONArray2.length() <= 0)) {
            a("No images in InterstitialAdImageBanner", az.a.dZ, gVar.getId());
            return false;
        }
        if (jSONArrayOptJSONArray != null) {
            int length = jSONArrayOptJSONArray.length();
            for (int i = 0; i < length; i++) {
                JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i);
                if (jSONObjectOptJSONObject != null && (imageDataA2 = a(jSONObjectOptJSONObject, gVar.getId())) != null) {
                    gVar.addPortraitImage(imageDataA2);
                }
            }
        }
        if (jSONArrayOptJSONArray2 != null) {
            int length2 = jSONArrayOptJSONArray2.length();
            for (int i2 = 0; i2 < length2; i2++) {
                JSONObject jSONObjectOptJSONObject2 = jSONArrayOptJSONArray2.optJSONObject(i2);
                if (jSONObjectOptJSONObject2 != null && (imageDataA = a(jSONObjectOptJSONObject2, gVar.getId())) != null) {
                    gVar.addLandscapeImage(imageDataA);
                }
            }
        }
        return (gVar.getLandscapeImages().isEmpty() && gVar.getPortraitImages().isEmpty()) ? false : true;
    }

    @Nullable
    private ImageData a(@NonNull JSONObject jSONObject, @NonNull String str) {
        String strOptString = jSONObject.optString(be.a.eV);
        if (TextUtils.isEmpty(strOptString)) {
            a("InterstitialAdImageBanner no imageLink for image", az.a.dZ, str);
            return null;
        }
        int iOptInt = jSONObject.optInt("width");
        int iOptInt2 = jSONObject.optInt("height");
        if (iOptInt <= 0 || iOptInt2 <= 0) {
            a("InterstitialAdImageBanner  image has wrong dimensions, w = " + iOptInt + ", h = " + iOptInt2, az.a.dZ, str);
            return null;
        }
        return ImageData.newImageData(strOptString, iOptInt, iOptInt2);
    }

    private void a(@NonNull String str, @NonNull String str2, @NonNull String str3) {
        az.y(str2).z(str).B(str3).h(this.adConfig.getSlotId()).A(this.z.getUrl()).e(this.context);
    }
}
