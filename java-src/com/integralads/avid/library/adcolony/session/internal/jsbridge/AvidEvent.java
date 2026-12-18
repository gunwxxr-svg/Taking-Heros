package com.integralads.avid.library.adcolony.session.internal.jsbridge;

import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class AvidEvent {
    private int a;
    private String b;
    private JSONObject c;

    public AvidEvent() {
    }

    public AvidEvent(int tag, String type, JSONObject data) {
        this.a = tag;
        this.b = type;
        this.c = data;
    }

    public AvidEvent(int tag, String type) {
        this(tag, type, null);
    }

    public int getTag() {
        return this.a;
    }

    public void setTag(int tag) {
        this.a = tag;
    }

    public String getType() {
        return this.b;
    }

    public void setType(String type) {
        this.b = type;
    }

    public JSONObject getData() {
        return this.c;
    }

    public void setData(JSONObject data) {
        this.c = data;
    }
}
