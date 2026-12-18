package com.hyprmx.android.sdk.api.data;

import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public final class ImageWrapper {
    private static final String FIELD_IMAGE = "image";
    public final Image image;

    public static ImageWrapper fromJson(String jsonString) throws JSONException {
        if (jsonString == null) {
            return null;
        }
        return new ImageWrapper(Image.fromJson(new JSONObject(jsonString).optJSONObject("image").toString()));
    }

    public static List<ImageWrapper> fromJsonArray(JSONArray jsonArray) throws JSONException {
        ArrayList arrayList = new ArrayList();
        if (jsonArray != null) {
            for (int i = 0; i < jsonArray.length(); i++) {
                arrayList.add(fromJson(jsonArray.get(i).toString()));
            }
        }
        return arrayList;
    }

    public ImageWrapper(Image imageObject) {
        this.image = imageObject;
    }
}
