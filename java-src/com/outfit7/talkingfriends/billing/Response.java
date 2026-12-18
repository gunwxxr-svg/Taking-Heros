package com.outfit7.talkingfriends.billing;

import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class Response {
    private final JSONObject responseBody;
    private final int responseCode;

    public Response(JSONObject response, int responseCode) {
        this.responseBody = response;
        this.responseCode = responseCode;
    }

    public static Response empty(int responseCode) {
        return new Response(new JSONObject(), responseCode);
    }

    public JSONObject getBody() {
        return this.responseBody;
    }

    public int getCode() {
        return this.responseCode;
    }
}
