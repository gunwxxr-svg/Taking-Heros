package com.mintegral.msdk.base.common.net.a;

import com.mintegral.msdk.base.utils.h;
import org.apache.http.HttpEntity;
import org.json.JSONArray;
import org.json.JSONException;

/* JADX INFO: compiled from: CommonJSONArrayResponseHandler.java */
/* JADX INFO: loaded from: classes3.dex */
public abstract class a extends com.mintegral.msdk.base.common.net.d<JSONArray> {
    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.mintegral.msdk.base.common.net.g
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public JSONArray b(HttpEntity httpEntity) throws Exception {
        try {
            return d(httpEntity);
        } catch (JSONException e) {
            h.a("JSONArrayResponseHandler", e);
            h.c("JSONArrayResponseHandler", "wrong json format : " + c(httpEntity));
            return null;
        }
    }
}
