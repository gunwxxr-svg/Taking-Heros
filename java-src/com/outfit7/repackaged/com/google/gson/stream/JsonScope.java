package com.outfit7.repackaged.com.google.gson.stream;

/* JADX INFO: loaded from: classes3.dex */
enum JsonScope {
    EMPTY_ARRAY,
    NONEMPTY_ARRAY,
    EMPTY_OBJECT,
    DANGLING_NAME,
    NONEMPTY_OBJECT,
    EMPTY_DOCUMENT,
    NONEMPTY_DOCUMENT,
    CLOSED;

    /* JADX INFO: renamed from: values, reason: to resolve conflict with enum method */
    public static JsonScope[] valuesCustom() {
        JsonScope[] jsonScopeArrValuesCustom = values();
        int length = jsonScopeArrValuesCustom.length;
        JsonScope[] jsonScopeArr = new JsonScope[length];
        System.arraycopy(jsonScopeArrValuesCustom, 0, jsonScopeArr, 0, length);
        return jsonScopeArr;
    }
}
