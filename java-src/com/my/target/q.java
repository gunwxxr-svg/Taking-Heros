package com.my.target;

import android.support.annotation.NonNull;

/* JADX INFO: compiled from: AbstractJsEvent.java */
/* JADX INFO: loaded from: classes5.dex */
public abstract class q implements v {

    @NonNull
    private final String type;

    public q(@NonNull String str) {
        this.type = str;
    }

    @Override // com.my.target.v
    @NonNull
    public String getType() {
        return this.type;
    }
}
