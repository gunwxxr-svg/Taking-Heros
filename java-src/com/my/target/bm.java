package com.my.target;

import android.content.Context;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.support.annotation.WorkerThread;
import android.text.TextUtils;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: FPDataProvider.java */
/* JADX INFO: loaded from: classes4.dex */
public abstract class bm {

    @NonNull
    private final Map<String, String> map = new HashMap();

    @WorkerThread
    public abstract void collectData(@NonNull Context context);

    @NonNull
    protected Map<String, String> getMap() {
        return this.map;
    }

    protected boolean addParam(@NonNull String name, @Nullable String value) {
        if (!TextUtils.isEmpty(name)) {
            if (value == null) {
                return removeParam(name);
            }
            this.map.put(name, value);
            return true;
        }
        return false;
    }

    protected boolean removeParam(@NonNull String name) {
        if (!this.map.containsKey(name)) {
            return false;
        }
        this.map.remove(name);
        return true;
    }

    protected void removeAll() {
        this.map.clear();
    }

    @Nullable
    protected String getParam(@NonNull String name) {
        return this.map.get(name);
    }

    @NonNull
    public synchronized Map<String, String> getData() {
        HashMap map;
        map = new HashMap();
        map.putAll(this.map);
        return map;
    }

    public synchronized void putDataTo(@NonNull Map<String, String> destination) {
        destination.putAll(this.map);
    }
}
