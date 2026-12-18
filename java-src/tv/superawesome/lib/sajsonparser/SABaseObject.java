package tv.superawesome.lib.sajsonparser;

import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class SABaseObject implements SAJsonSerializable {
    public SABaseObject() {
    }

    public SABaseObject(String json) {
        JSONObject jsonObject = SAJsonParser.newObject(json);
        readFromJson(jsonObject);
    }

    public SABaseObject(JSONObject jsonObject) {
        readFromJson(jsonObject);
    }

    @Override // tv.superawesome.lib.sajsonparser.SAJsonSerializable
    public void readFromJson(JSONObject json) {
    }

    @Override // tv.superawesome.lib.sajsonparser.SAJsonSerializable
    public JSONObject writeToJson() {
        return new JSONObject();
    }

    @Override // tv.superawesome.lib.sajsonparser.SAJsonSerializable
    public boolean isValid() {
        return false;
    }
}
