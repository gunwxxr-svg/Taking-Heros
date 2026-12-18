package com.hyprmx.android.sdk.api.data.prequal;

import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class Footer {
    public static final String FIELD_FOOTER = "footer";
    public static final String FIELD_TEXT = "text";
    public static final String FIELD_URL = "url";
    public final Image image;
    public final Style style;
    public final String text;
    public final String url;

    private Footer(Style style, Image image, String text, String url) {
        this.style = style;
        this.image = image;
        this.text = text;
        this.url = url;
    }

    public static Footer fromJson(JSONObject jsonObject) throws JSONException {
        if (jsonObject == null) {
            return null;
        }
        return new Footer(Style.fromJSON(jsonObject.optJSONObject("style")), Image.fromJSON(jsonObject.optJSONObject("image")), jsonObject.optString("text"), jsonObject.optString("url"));
    }
}
