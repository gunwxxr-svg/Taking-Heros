package com.my.target;

import android.support.annotation.NonNull;

/* JADX INFO: compiled from: JsAdClickEvent.java */
/* JADX INFO: loaded from: classes5.dex */
public class s extends q {

    @NonNull
    private final String aB;

    @NonNull
    private final String format;

    @NonNull
    private final String url;

    public s(@NonNull String str, @NonNull String str2, @NonNull String str3) {
        super(v.aQ);
        this.aB = str;
        this.format = str2;
        this.url = str3;
    }

    @NonNull
    public String h() {
        return this.aB;
    }

    @NonNull
    public String getFormat() {
        return this.format;
    }

    @NonNull
    public String getUrl() {
        return this.url;
    }
}
