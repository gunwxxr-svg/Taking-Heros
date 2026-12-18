package com.inmobi.ads;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: AdStoreRequest.java */
/* JADX INFO: loaded from: classes2.dex */
final class i {
    String a;
    int b;
    int c;
    long d;
    String e;
    String f;
    Map<String, String> g;
    String h;
    String i;
    b.d j;
    com.inmobi.commons.core.utilities.uid.d l;
    InMobiAdRequest.MonetizationContext m;
    Map<String, String> k = new HashMap();
    boolean n = false;

    i() {
    }

    public final String a() {
        return this.k.containsKey("preload-request") ? this.k.get("preload-request") : "0";
    }
}
