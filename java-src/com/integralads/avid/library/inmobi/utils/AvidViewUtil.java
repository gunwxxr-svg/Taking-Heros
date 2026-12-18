package com.integralads.avid.library.inmobi.utils;

import android.os.Build;
import android.view.View;

/* JADX INFO: loaded from: classes3.dex */
public class AvidViewUtil {
    public static boolean isViewVisible(View view) {
        if (view.getVisibility() != 0) {
            return false;
        }
        return Build.VERSION.SDK_INT < 11 || ((double) view.getAlpha()) > 0.0d;
    }
}
