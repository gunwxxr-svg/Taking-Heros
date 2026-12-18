package com.my.target;

import android.support.annotation.NonNull;
import org.json.JSONObject;

/* JADX INFO: compiled from: JsCall.java */
/* JADX INFO: loaded from: classes5.dex */
public interface m {
    public static final String aA = "updateBanners";
    public static final int as = 20;
    public static final String at = "init";
    public static final String au = "expand";
    public static final String av = "collapse";
    public static final String aw = "start";
    public static final String ax = "stop";
    public static final String ay = "pause";
    public static final String az = "resume";

    @NonNull
    JSONObject g();

    @NonNull
    String getType();
}
