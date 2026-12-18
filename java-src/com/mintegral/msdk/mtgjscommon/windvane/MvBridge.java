package com.mintegral.msdk.mtgjscommon.windvane;

import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class MvBridge extends i {
    public void getTitle(Object obj, String str) {
        a aVar = (a) obj;
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(com.my.target.i.N, "hello succ");
            d.a();
            d.a(obj, jSONObject.toString());
            d.a();
            d.a(aVar, "receiveMessage", jSONObject.toString());
        } catch (Exception e) {
        }
    }

    public void getDeviceInfo(Object obj, String str) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(com.my.target.i.N, "hello fail");
            d.a();
            d.b(obj, jSONObject.toString());
        } catch (Exception e) {
        }
    }

    public void openWindow(Object obj, String str) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(com.my.target.i.N, "hello succ");
            d.a();
            d.a(obj, jSONObject.toString());
        } catch (Exception e) {
        }
    }
}
