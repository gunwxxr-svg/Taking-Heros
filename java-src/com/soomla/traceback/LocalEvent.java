package com.soomla.traceback;

import android.content.BroadcastReceiver;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public abstract class LocalEvent {

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    private BroadcastReceiver f686;

    public abstract void onEvent(JSONObject jSONObject, Object... objArr);

    public BroadcastReceiver getBroadcastReceiver() {
        return this.f686;
    }

    public void setBroadcastReceiver(BroadcastReceiver broadcastReceiver) {
        this.f686 = broadcastReceiver;
    }

    public Object getParam(int i, Object... objArr) {
        if (objArr == null || i >= objArr.length) {
            return null;
        }
        return objArr[i];
    }
}
