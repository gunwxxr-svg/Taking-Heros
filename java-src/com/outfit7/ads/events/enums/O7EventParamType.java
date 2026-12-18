package com.outfit7.ads.events.enums;

/* JADX INFO: loaded from: classes4.dex */
public enum O7EventParamType {
    RES("res"),
    P1("p1"),
    P2("p2"),
    P3("p3"),
    P4("p4"),
    P5("p5"),
    DATA("data");

    private final String value;

    O7EventParamType(String value) {
        this.value = value;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.value;
    }
}
