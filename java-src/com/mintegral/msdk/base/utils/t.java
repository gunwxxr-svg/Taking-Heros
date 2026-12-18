package com.mintegral.msdk.base.utils;

import android.text.TextUtils;

/* JADX INFO: compiled from: StringUtils.java */
/* JADX INFO: loaded from: classes2.dex */
public final class t {
    public static boolean a(String str) {
        if (str != null && !TextUtils.isEmpty(str.trim()) && !"null".equals(str)) {
            return false;
        }
        return true;
    }

    public static boolean b(String str) {
        if (str != null && !TextUtils.isEmpty(str.trim()) && !"null".equals(str)) {
            return true;
        }
        return false;
    }
}
