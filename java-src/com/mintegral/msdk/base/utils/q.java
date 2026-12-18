package com.mintegral.msdk.base.utils;

import android.content.Context;

/* JADX INFO: compiled from: ResourceUtil.java */
/* JADX INFO: loaded from: classes2.dex */
public final class q {
    public static int a(Context context, String str, String str2) {
        String packageName = "";
        try {
            try {
                packageName = com.mintegral.msdk.base.controller.a.d().a();
            } catch (Exception e) {
                h.d("ResourceUtil", "MTGSDKContext.getInstance() is null resName:" + str);
            }
            if (t.a(packageName) && context != null) {
                packageName = context.getPackageName();
            }
            if (t.a(packageName) || context == null) {
                return -1;
            }
            return context.getResources().getIdentifier(str, str2, packageName);
        } catch (Exception e2) {
            h.d("ResourceUtil", "Resource not found resName:" + str);
            return -1;
        }
    }
}
