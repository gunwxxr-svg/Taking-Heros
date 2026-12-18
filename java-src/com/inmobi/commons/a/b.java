package com.inmobi.commons.a;

import android.content.Context;
import com.inmobi.commons.core.d.c;
import com.safedk.android.utils.d;

/* JADX INFO: compiled from: SdkInfo.java */
/* JADX INFO: loaded from: classes4.dex */
public final class b {
    public static String a() {
        String str;
        String str2 = "";
        char[] charArray = "7.1.0".toCharArray();
        int i = 0;
        while (i < charArray.length) {
            if (charArray[i] == '.') {
                str = str2 + "T";
            } else {
                str = str2 + ((char) ((charArray[i] - '0') + 65));
            }
            i++;
            str2 = str;
        }
        return "pr-SAND-" + str2 + "-20180409";
    }

    public static String a(Context context) {
        return c.a(context, "sdk_version_store").c(d.g);
    }

    public static void a(Context context, boolean z) {
        c.a(context, "sdk_version_store").a("db_deletion_failed", z);
    }
}
