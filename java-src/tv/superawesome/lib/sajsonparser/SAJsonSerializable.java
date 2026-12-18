package tv.superawesome.lib.sajsonparser;

import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public interface SAJsonSerializable {
    boolean isValid();

    void readFromJson(JSONObject jSONObject);

    JSONObject writeToJson();
}
