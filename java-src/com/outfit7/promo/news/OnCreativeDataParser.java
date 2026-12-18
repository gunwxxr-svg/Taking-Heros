package com.outfit7.promo.news;

import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public interface OnCreativeDataParser {
    void onButtonTextParseError(JSONObject jSONObject, Exception exc);

    void onCreativeParseError(JSONObject jSONObject, Exception exc);
}
