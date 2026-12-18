package com.soomla.traceback.i;

import com.soomla.traceback.AdAction;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public final class ay implements AdAction {

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    private JSONObject f1090;

    public ay(JSONObject jSONObject) {
        this.f1090 = jSONObject;
    }

    @Override // com.soomla.traceback.AdAction
    public final JSONObject getAction() {
        return this.f1090;
    }
}
