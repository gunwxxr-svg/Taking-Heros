package com.my.target;

import android.support.annotation.NonNull;

/* JADX INFO: compiled from: OvvStat.java */
/* JADX INFO: loaded from: classes4.dex */
public class ao extends as {
    private boolean dk;

    @NonNull
    public static ao u(@NonNull String str) {
        return new ao(aq.a.dB, str);
    }

    private ao(@NonNull String str, @NonNull String str2) {
        super(str, str2);
    }

    public boolean Y() {
        return this.dk;
    }

    public void f(boolean z) {
        this.dk = z;
    }
}
