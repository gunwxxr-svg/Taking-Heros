package com.integralads.avid.library.adcolony;

import android.support.annotation.NonNull;
import android.text.TextUtils;

/* JADX INFO: loaded from: classes3.dex */
public class AvidBridge {
    public static final String APP_STATE_ACTIVE = "active";
    public static final String APP_STATE_INACTIVE = "inactive";
    private static String a;

    public static void setAvidJs(@NonNull String avidJSContent) {
        a = avidJSContent;
    }

    public static boolean isAvidJsReady() {
        return !TextUtils.isEmpty(a);
    }

    public static String getAvidJs() {
        return a;
    }

    public static void cleanUpAvidJS() {
        a = null;
    }
}
