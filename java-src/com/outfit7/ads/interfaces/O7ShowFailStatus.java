package com.outfit7.ads.interfaces;

import com.my.target.be;

/* JADX INFO: loaded from: classes3.dex */
public enum O7ShowFailStatus {
    OK("ok"),
    TIMEOUT(be.a.eD),
    OTHER("other");

    private final String mValue;

    O7ShowFailStatus(String value) {
        this.mValue = value;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.mValue;
    }
}
