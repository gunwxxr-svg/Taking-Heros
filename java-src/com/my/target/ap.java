package com.my.target;

import android.support.annotation.NonNull;

/* JADX INFO: compiled from: ProgressStat.java */
/* JADX INFO: loaded from: classes4.dex */
public class ap extends aq {
    public static final float dl = -1.0f;
    private float dm;
    private float value;

    @NonNull
    public static ap v(@NonNull String str) {
        return new ap(str);
    }

    private ap(@NonNull String str) {
        super(aq.a.dz, str);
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

    public String toString() {
        StringBuilder sb = new StringBuilder("ProgressStat{");
        sb.append("value=").append(this.value);
        sb.append(", pvalue=").append(this.dm);
        sb.append('}');
        return sb.toString();
    }
}
