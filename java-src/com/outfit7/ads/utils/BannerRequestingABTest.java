package com.outfit7.ads.utils;

/* JADX INFO: loaded from: classes3.dex */
public enum BannerRequestingABTest {
    GROUP_A("default"),
    GROUP_B("resumed"),
    GROUP_C("restarted");

    private final String value;

    BannerRequestingABTest(String value) {
        this.value = value;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.value;
    }

    public static BannerRequestingABTest testGroupFromValue(String value) {
        for (BannerRequestingABTest group : values()) {
            if (group.value.equals(value)) {
                return group;
            }
        }
        return GROUP_A;
    }
}
