package com.outfit7.ads.interfaces;

import com.my.target.be;

/* JADX INFO: loaded from: classes2.dex */
public enum O7LoadStatus {
    OK("ok"),
    NO_FILL("no-fill"),
    TIMEOUT(be.a.eD),
    OTHER("other"),
    ERROR("error"),
    BANNER_NO_FILL("fail-nofill"),
    BANNER_TIMEOUT("fail-timeout"),
    BANNER_OTHER("fail-other");

    private final String mValue;

    O7LoadStatus(String value) {
        this.mValue = value;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.mValue;
    }
}
