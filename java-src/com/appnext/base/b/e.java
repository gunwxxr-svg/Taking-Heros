package com.appnext.base.b;

import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class e {
    private static volatile e jR;

    private e() {
    }

    public static e cy() {
        if (jR == null) {
            synchronized (e.class) {
                if (jR == null) {
                    jR = new e();
                }
            }
        }
        return jR;
    }

    public com.appnext.base.a.b.c av(String str) {
        return com.appnext.base.a.a.aM().aR().ac(str);
    }

    public List<com.appnext.base.a.b.c> cz() {
        return com.appnext.base.a.a.aM().aR().bm();
    }
}
