package com.hyprmx.android.sdk.api.data.prequal;

import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class Font {
    private static final String DEFAULT_FONT = "Helvetica-Neue-Light";
    private static final String DEFAULT_FONT_COLOR = "444444";
    private static final float DEFAULT_FONT_SIZE_PERCENTAGE = 0.02f;
    private static final String DEFAULT_TEXT_ALIGNMENT = "left";
    private static final int DEFAULT_TEXT_LINE_HEIGHT = 4;
    static final String FIELD_FONT = "font";
    static final String FIELD_FONTCOLOR = "font_color";
    static final String FIELD_FONTNAME = "font_name";
    static final String FIELD_FONTSIZE = "font_size_android";
    static final String FIELD_TEXTALIGNMENT = "text_alignment";
    static final String FIELD_TEXTLINEHEIGHT = "text_line_height";
    public final String fontColor;
    public final String fontName;
    public final float fontSizePercentage;
    public final String textAlignment;
    public final int textLineHeight;

    private Font(String fontName, float fontSizePercentage, String fontColor, String textAlignment, int textLineHeight) {
        this.fontName = fontName;
        this.fontSizePercentage = fontSizePercentage;
        this.fontColor = fontColor;
        this.textAlignment = textAlignment;
        this.textLineHeight = textLineHeight;
    }

    public static Font fromJSON(JSONObject jsonObject) throws JSONException {
        if (jsonObject == null) {
            return defaultFont();
        }
        return new Font(jsonObject.optString(FIELD_FONTNAME, DEFAULT_FONT), (float) jsonObject.optDouble(FIELD_FONTSIZE, 0.019999999552965164d), jsonObject.optString(FIELD_FONTCOLOR, DEFAULT_FONT_COLOR), jsonObject.optString(FIELD_TEXTALIGNMENT, "left"), jsonObject.optInt(FIELD_TEXTLINEHEIGHT, 4));
    }

    static Font defaultFont() {
        return new Font(DEFAULT_FONT, DEFAULT_FONT_SIZE_PERCENTAGE, DEFAULT_FONT_COLOR, "left", 4);
    }
}
