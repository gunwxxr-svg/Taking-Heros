package com.outfit7.funnetworks.consent;

import android.util.SparseArray;

/* JADX INFO: loaded from: classes3.dex */
public enum ConsentFromSceneType {
    UNKNOWN(0),
    MAIN(1),
    SETTINGS(2);

    private static final SparseArray<ConsentFromSceneType> intToTypeMap = new SparseArray<>(values().length);
    private final int value;

    static {
        for (ConsentFromSceneType type : values()) {
            intToTypeMap.put(type.value, type);
        }
    }

    ConsentFromSceneType(int value) {
        this.value = value;
    }

    public int getValue() {
        return this.value;
    }

    public static ConsentFromSceneType fromInt(int i) {
        ConsentFromSceneType type = intToTypeMap.get(i);
        if (type == null) {
            return UNKNOWN;
        }
        return type;
    }
}
