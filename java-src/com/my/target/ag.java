package com.my.target;

import android.support.annotation.NonNull;
import android.support.annotation.Nullable;

/* JADX INFO: compiled from: MediaData.java */
/* JADX INFO: loaded from: classes4.dex */
public abstract class ag<T> {
    protected int height;

    @Nullable
    private T t;

    @NonNull
    protected final String url;
    protected int width;

    @NonNull
    public String getUrl() {
        return this.url;
    }

    public int getWidth() {
        return this.width;
    }

    public int getHeight() {
        return this.height;
    }

    public void setWidth(int width) {
        this.width = width;
    }

    public void setHeight(int height) {
        this.height = height;
    }

    public void setData(@Nullable T data) {
        this.t = data;
    }

    @Nullable
    public T getData() {
        return this.t;
    }

    protected ag(@NonNull String str) {
        this.url = str;
    }
}
