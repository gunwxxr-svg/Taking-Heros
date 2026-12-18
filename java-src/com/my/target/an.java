package com.my.target;

import android.support.annotation.NonNull;

/* JADX INFO: compiled from: MrcStat.java */
/* JADX INFO: loaded from: classes4.dex */
public class an extends as {
    public static final float di = Float.MAX_VALUE;
    private float dj;
    private float duration;

    @NonNull
    public static an t(@NonNull String str) {
        return new an(aq.a.dC, str);
    }

    private an(@NonNull String str, @NonNull String str2) {
        super(str, str2);
        this.duration = -1.0f;
        this.dj = Float.MAX_VALUE;
    }

    public float getDuration() {
        return this.duration;
    }

    public void setDuration(float duration) {
        this.duration = duration;
    }

    public float X() {
        return this.dj;
    }

    public void b(float f) {
        this.dj = f;
    }
}
