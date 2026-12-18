package com.mintegral.msdk.base.common.net.a;

import com.mintegral.msdk.base.utils.h;
import org.apache.http.HttpEntity;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: CommonJSONObjectResponseHandler.java */
/* JADX INFO: loaded from: classes3.dex */
public abstract class b extends com.mintegral.msdk.base.common.net.d<JSONObject> {
    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.mintegral.msdk.base.common.net.g
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public JSONObject b(HttpEntity httpEntity) throws Exception {
        try {
            return a(httpEntity);
        } catch (JSONException e) {
            h.a("JSONObjectResponseHandler", e);
            return null;
        }
    }
}
