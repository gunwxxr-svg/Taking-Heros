package com.hyprmx.android.sdk.api.data;

import com.hyprmx.android.sdk.utility.Utils;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public final class NoOffer {
    private static final String FIELD_BACKGROUND_IMAGE = "background_image";
    private static final String FIELD_TITLE = "title";
    private static final String FIELD_TITLE_COLOR = "title_color";
    private static final String FIELD_TITLE_SIZE = "title_size";
    public final List<ImageWrapper> backgroundImage;
    public final String title;
    public final String titleColor;
    public final int titleSize;

    public static NoOffer fromJson(String jsonString) throws JSONException {
        JSONObject jSONObject = new JSONObject(jsonString);
        return new NoOffer(Utils.optString(jSONObject, "title"), Utils.optString(jSONObject, FIELD_TITLE_COLOR), jSONObject.optInt(FIELD_TITLE_SIZE), ImageWrapper.fromJsonArray(jSONObject.optJSONArray(FIELD_BACKGROUND_IMAGE)));
    }

    public NoOffer(String title, String titleColor, int titleSize, List<ImageWrapper> backgroundImages) {
        this.title = title;
        this.titleColor = titleColor;
        this.titleSize = titleSize;
        this.backgroundImage = backgroundImages;
    }
}
