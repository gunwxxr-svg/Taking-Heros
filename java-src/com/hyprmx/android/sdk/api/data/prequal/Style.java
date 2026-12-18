package com.hyprmx.android.sdk.api.data.prequal;

import com.hyprmx.android.sdk.utility.Utils;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.util.Arrays;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class Style {
    static final String DEFAULT_BACKGROUND_COLOR = "FFFFFFFF";
    static final List<Integer> DEFAULT_MARGIN = null;
    static final List<Integer> DEFAULT_PADDING = null;
    static final String FIELD_BACKGROUNDCOLOR = "background_color";
    static final String FIELD_MARGIN = "margin";
    static final String FIELD_PADDING = "padding";
    static final String FIELD_STYLE = "style";
    public final String backgroundColor;
    public final Border border;
    public final Font font;
    public final List<Integer> margin;
    public final List<Integer> padding;

    static {
        Logger.d("HyprMX|SafeDK: Execution> Lcom/hyprmx/android/sdk/api/data/prequal/Style;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.hyprmx")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.hyprmx", "Lcom/hyprmx/android/sdk/api/data/prequal/Style;-><clinit>()V");
            safedk_Style_clinit_622058e9ffd3a119cd5065e955bad522();
            startTimeStats.stopMeasure("Lcom/hyprmx/android/sdk/api/data/prequal/Style;-><clinit>()V");
        }
    }

    static void safedk_Style_clinit_622058e9ffd3a119cd5065e955bad522() {
        DEFAULT_PADDING = Arrays.asList(10, 2);
        DEFAULT_MARGIN = Arrays.asList(0, 10);
    }

    private Style(String backgroundColor, List<Integer> padding, List<Integer> margin, Font font, Border border) {
        this.backgroundColor = backgroundColor;
        this.padding = padding;
        this.margin = margin;
        this.font = font;
        this.border = border;
    }

    public static Style fromJSON(JSONObject jsonObject) throws JSONException {
        if (jsonObject == null) {
            return defaultStyle();
        }
        return new Style(jsonObject.optString(FIELD_BACKGROUNDCOLOR, DEFAULT_BACKGROUND_COLOR), Utils.optIntList(jsonObject.optJSONArray(FIELD_PADDING), DEFAULT_PADDING), Utils.optIntList(jsonObject.optJSONArray(FIELD_MARGIN), DEFAULT_MARGIN), Font.fromJSON(jsonObject.optJSONObject("font")), Border.fromJSON(jsonObject.getJSONObject("border")));
    }

    public static Style defaultStyle() {
        return new Style(DEFAULT_BACKGROUND_COLOR, DEFAULT_PADDING, DEFAULT_MARGIN, Font.defaultFont(), Border.defaultBorder());
    }
}
