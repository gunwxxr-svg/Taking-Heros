package com.appnext.base.a.c;

import org.json.JSONArray;

/* JADX INFO: loaded from: classes3.dex */
public class f extends d {
    public static final String gs = "offline_data_table";

    public f() {
        super(gs);
    }

    public static String bl() {
        return b(gs, true);
    }

    @Override // com.appnext.base.a.c.d
    public long a(JSONArray jSONArray) {
        return super.a(gs, jSONArray);
    }
}
