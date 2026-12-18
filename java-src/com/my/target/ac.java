package com.my.target;

import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: compiled from: MraidOrientation.java */
/* JADX INFO: loaded from: classes.dex */
public class ac {
    public static final String bE = "none";
    public static final String bF = "portrait";
    public static final String bG = "landscape";
    private final int bH;

    @NonNull
    private final String bI;

    /* JADX INFO: compiled from: MraidOrientation.java */
    @Retention(RetentionPolicy.SOURCE)
    public @interface a {
    }

    @Nullable
    public static ac l(@NonNull String str) {
        int i = -1;
        switch (str) {
            case "none":
                break;
            case "portrait":
                i = 1;
                break;
            case "landscape":
                i = 0;
                break;
            default:
                return null;
        }
        return new ac(str, i);
    }

    public static ac s() {
        return new ac();
    }

    private ac() {
        this.bH = -1;
        this.bI = "none";
    }

    private ac(@NonNull String str, int i) {
        this.bI = str;
        this.bH = i;
    }

    public String toString() {
        return this.bI;
    }

    public int t() {
        return this.bH;
    }
}
