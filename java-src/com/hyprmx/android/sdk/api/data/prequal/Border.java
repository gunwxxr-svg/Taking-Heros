package com.hyprmx.android.sdk.api.data.prequal;

import android.support.annotation.Nullable;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class Border {
    private static final String DEFAULT_BORDERCOLOR = "000000FF";
    private static final Integer DEFAULT_BORDERWIDTH = null;
    static final String FIELD_BORDER = "border";
    static final String FIELD_BORDERCOLOR = "border_color";
    static final String FIELD_BORDERWIDTH = "border_width";
    public final String borderColor;
    public final Integer borderWidth;

    static {
        Logger.d("HyprMX|SafeDK: Execution> Lcom/hyprmx/android/sdk/api/data/prequal/Border;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.hyprmx")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.hyprmx", "Lcom/hyprmx/android/sdk/api/data/prequal/Border;-><clinit>()V");
            safedk_Border_clinit_f7a5b4ad1cf3435da17a0e555f3f8480();
            startTimeStats.stopMeasure("Lcom/hyprmx/android/sdk/api/data/prequal/Border;-><clinit>()V");
        }
    }

    static void safedk_Border_clinit_f7a5b4ad1cf3435da17a0e555f3f8480() {
        DEFAULT_BORDERWIDTH = 0;
    }

    private Border(String borderColor, Integer borderWidth) {
        this.borderColor = borderColor;
        this.borderWidth = borderWidth;
    }

    public static Border fromJSON(@Nullable JSONObject jsonObject) throws JSONException {
        if (jsonObject == null) {
            return defaultBorder();
        }
        return new Border(jsonObject.optString(FIELD_BORDERCOLOR, DEFAULT_BORDERCOLOR), Integer.valueOf(jsonObject.optInt(FIELD_BORDERWIDTH, DEFAULT_BORDERWIDTH.intValue())));
    }

    public static Border defaultBorder() {
        return new Border(DEFAULT_BORDERCOLOR, DEFAULT_BORDERWIDTH);
    }
}
