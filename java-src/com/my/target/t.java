package com.my.target;

import android.support.annotation.NonNull;

/* JADX INFO: compiled from: JsAdStartEvent.java */
/* JADX INFO: loaded from: classes5.dex */
public class t extends q {

    @NonNull
    private final String[] aC;

    @NonNull
    private final String format;

    public t(@NonNull String[] strArr, @NonNull String str) {
        super(v.aL);
        this.format = str;
        this.aC = strArr;
    }

    @NonNull
    public String getFormat() {
        return this.format;
    }

    @NonNull
    public String[] i() {
        return this.aC;
    }
}
