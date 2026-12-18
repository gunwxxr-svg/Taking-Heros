package com.my.target;

import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import java.util.List;

/* JADX INFO: compiled from: JsStatEvent.java */
/* JADX INFO: loaded from: classes5.dex */
public class z extends q {

    @NonNull
    private final List<String> aU;

    @Nullable
    private String aV;

    public z(@NonNull List<String> list) {
        super(v.aR);
        this.aU = list;
    }

    public z(@NonNull List<String> list, @Nullable String str) {
        super(v.aR);
        this.aU = list;
        this.aV = str;
    }

    @NonNull
    public List<String> k() {
        return this.aU;
    }

    @Nullable
    public String l() {
        return this.aV;
    }
}
