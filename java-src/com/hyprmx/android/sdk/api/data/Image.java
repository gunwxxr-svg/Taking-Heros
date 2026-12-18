package com.hyprmx.android.sdk.api.data;

import com.hyprmx.android.sdk.utility.HyprMXViewUtilities;
import com.hyprmx.android.sdk.utility.Utils;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public final class Image {
    private static final String FIELD_HEIGHT = "height";
    private static final String FIELD_SCALE = "scale";
    private static final String FIELD_TILED = "tiled";
    private static final String FIELD_URL = "url";
    private static final String FIELD_WIDTH = "width";
    private static final String FIELD_X = "x";
    private static final String FIELD_Y = "y";
    public final String density = HyprMXViewUtilities.LOW_DENSITY;
    public final int height;
    public final float scale;
    public final int tiled;
    public final String url;
    public final int width;
    public final int x;
    public final int y;

    public static Image fromJson(String jsonString) throws JSONException {
        JSONObject jSONObject = new JSONObject(jsonString);
        return new Image(Utils.optString(jSONObject, "url"), jSONObject.optInt("width"), jSONObject.optInt("height"), jSONObject.optInt("x"), jSONObject.optInt("y"), jSONObject.optInt(FIELD_TILED), (float) jSONObject.optDouble(FIELD_SCALE));
    }

    public Image(String url, int width, int height, int x, int y, int title, float scale) {
        this.url = url;
        this.width = width;
        this.height = height;
        this.x = x;
        this.y = y;
        this.tiled = title;
        this.scale = scale;
    }

    public final float getScale() {
        if (this.scale > 0.0f) {
            return this.scale;
        }
        return 1.0f;
    }

    public final boolean isTiled() {
        return this.tiled == 1;
    }
}
