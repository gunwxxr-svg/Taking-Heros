package com.inmobi.ads;

import java.util.LinkedList;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: compiled from: NativeImageAsset.java */
/* JADX INFO: loaded from: classes.dex */
public final class ao extends ag {
    ao(String str, String str2, ah ahVar, String str3, int i, JSONObject jSONObject) {
        this(str, str2, ahVar, str3, new LinkedList(), i, jSONObject);
    }

    ao(String str, String str2, ah ahVar, String str3, List<NativeTracker> list, int i, JSONObject jSONObject) {
        super(str, str2, "IMAGE", ahVar, list);
        this.e = str3;
        if (jSONObject != null) {
            this.i = i;
            this.f = jSONObject;
        }
    }
}
