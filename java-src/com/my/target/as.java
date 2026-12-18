package com.my.target;

import android.support.annotation.NonNull;

/* JADX INFO: compiled from: ViewabilityStat.java */
/* JADX INFO: loaded from: classes4.dex */
public abstract class as extends aq {
    static final float dl = -1.0f;
    private int dM;
    private float dm;
    private float value;

    as(@NonNull String str, @NonNull String str2) {
        super(str, str2);
        this.value = -1.0f;
        this.dm = -1.0f;
    }

    public float Z() {
        return this.value;
    }

    public void c(float f) {
        this.value = f;
    }

    public float aa() {
        return this.dm;
    }

    public void d(float f) {
        this.dm = f;
    }

    public int ag() {
        return this.dM;
    }

    public void g(int i) {
        this.dM = i;
    }
}
