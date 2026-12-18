package com.applovin.impl.sdk;

import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
class gm extends gj {
    gm(String str, Map<String, String> map, gj gjVar) {
        super(str, map, gjVar);
    }

    void a(gj gjVar) {
        if (gjVar == null) {
            throw new IllegalArgumentException("None specified.");
        }
        this.c.add(gjVar);
    }

    void d(String str) {
        this.b = str;
    }
}
