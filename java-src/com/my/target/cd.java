package com.my.target;

import android.support.annotation.NonNull;
import android.support.annotation.Nullable;

/* JADX INFO: compiled from: ArrayUtils.java */
/* JADX INFO: loaded from: classes4.dex */
public class cd {
    @NonNull
    public static String a(@Nullable String[] strArr) {
        String str = null;
        if (strArr != null) {
            int length = strArr.length;
            int i = 0;
            String str2 = null;
            while (i < length) {
                String str3 = strArr[i];
                if (str2 != null) {
                    str3 = str2 + "," + str3;
                }
                i++;
                str2 = str3;
            }
            str = str2;
        }
        if (str == null) {
            return "";
        }
        return str;
    }

    @NonNull
    public static String toString(@Nullable int[] array) {
        String str = null;
        if (array != null) {
            for (int i : array) {
                if (str == null) {
                    str = "" + i;
                } else {
                    str = str + "," + i;
                }
            }
        }
        if (str == null) {
            return "";
        }
        return str;
    }

    private cd() {
    }
}
