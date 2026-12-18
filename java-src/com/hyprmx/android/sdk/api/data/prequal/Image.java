package com.hyprmx.android.sdk.api.data.prequal;

import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public final class Image {
    static final int DEFAULT_HEIGHT = 15;
    static final int DEFAULT_WIDTH = 15;
    static final String FIELD_HEIGHT = "height";
    static final String FIELD_IMAGE = "image";
    static final String FIELD_PORTRAITURL = "portrait_url";
    static final String FIELD_WIDTH = "width";
    public int height;
    public String portraitUrl;
    public int width;

    private Image(String portraitUrl, int height, int width) {
        this.portraitUrl = portraitUrl;
        this.height = height;
        this.width = width;
    }

    public static Image fromJSON(JSONObject jsonObject) throws JSONException {
        if (jsonObject == null) {
            return null;
        }
        return new Image(jsonObject.optString(FIELD_PORTRAITURL, null), jsonObject.optInt("height", 15), jsonObject.optInt("width", 15));
    }
}
