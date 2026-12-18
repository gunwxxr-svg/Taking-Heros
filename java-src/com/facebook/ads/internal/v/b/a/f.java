package com.facebook.ads.internal.v.b.a;

import android.text.TextUtils;
import com.facebook.ads.internal.v.b.m;

/* JADX INFO: loaded from: classes2.dex */
public class f implements c {
    @Override // com.facebook.ads.internal.v.b.a.c
    public String a(String str) {
        int iLastIndexOf = str.lastIndexOf(46);
        String strSubstring = (iLastIndexOf == -1 || iLastIndexOf <= str.lastIndexOf(47) || (iLastIndexOf + 2) + 4 <= str.length()) ? "" : str.substring(iLastIndexOf + 1, str.length());
        String strC = m.c(str);
        return TextUtils.isEmpty(strSubstring) ? strC : strC + "." + strSubstring;
    }
}
