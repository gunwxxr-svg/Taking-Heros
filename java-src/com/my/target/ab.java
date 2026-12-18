package com.my.target;

import android.support.annotation.NonNull;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: compiled from: MraidJsCommand.java */
/* JADX INFO: loaded from: classes.dex */
public class ab {
    public static final String au = "expand";
    public static final String bA = "playheadEvent";
    public static final String bB = "";
    public static final String bo = "close";
    public static final String bp = "useCustomClose";
    public static final String bq = "open";
    public static final String br = "resize";
    public static final String bs = "setResizeProperties";
    public static final String bt = "setExpandProperties";
    public static final String bu = "setOrientationProperties";
    public static final String bv = "playVideo";
    public static final String bw = "storePicture";
    public static final String bx = "createCalendarEvent";
    public static final String by = "vpaidInit";
    public static final String bz = "vpaidEvent";
    public final boolean bC;

    @NonNull
    private final String bD;

    /* JADX INFO: compiled from: MraidJsCommand.java */
    @Retention(RetentionPolicy.SOURCE)
    public @interface a {
    }

    public ab(@NonNull String str, @NonNull String str2) {
        switch (str) {
            case "close":
            case "useCustomClose":
            case "setOrientationProperties":
            case "setResizeProperties":
            case "setExpandProperties":
            case "vpaidInit":
            case "vpaidEvent":
            case "playheadEvent":
                this.bC = false;
                this.bD = str;
                break;
            case "open":
            case "resize":
            case "storePicture":
            case "createCalendarEvent":
                this.bC = true;
                this.bD = str;
                break;
            case "expand":
            case "playVideo":
                this.bC = "inline".equals(str2);
                this.bD = str;
                break;
            default:
                this.bC = false;
                this.bD = "";
                break;
        }
    }

    public String toString() {
        return this.bD;
    }
}
