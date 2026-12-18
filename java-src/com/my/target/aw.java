package com.my.target;

import android.content.Context;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;

/* JADX INFO: compiled from: HttpRequest.java */
/* JADX INFO: loaded from: classes4.dex */
public abstract class aw<T> {
    protected boolean bV;
    protected boolean dO;

    @Nullable
    protected T dP;
    protected int responseCode = -1;

    @Nullable
    protected String s;

    @Nullable
    protected abstract T c(@NonNull String str, @NonNull Context context);

    public boolean ak() {
        return this.dO;
    }

    public boolean C() {
        return this.bV;
    }

    public int getResponseCode() {
        return this.responseCode;
    }

    @Nullable
    public T al() {
        return this.dP;
    }

    @Nullable
    public String j() {
        return this.s;
    }

    @Nullable
    public final T f(@NonNull String str, @NonNull Context context) {
        this.dO = true;
        this.bV = false;
        this.responseCode = -1;
        this.dP = null;
        this.s = null;
        return c(str, context);
    }
}
