package com.hyprmx.android.sdk.api.data;

import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final class Value {
    public static final String FIELD_LABEL = "Label";
    public static final String FIELD_VALUE = "Value";
    public final String label;
    public final String value;

    public static Value fromJson(String jsonString) throws JSONException {
        JSONObject jSONObject = new JSONObject(jsonString);
        return new Value(jSONObject.getString(FIELD_LABEL), jSONObject.getString(FIELD_VALUE));
    }

    public Value(String label, String value) {
        this.label = label;
        this.value = value;
    }
}
