package com.safedk.android.utils;

import android.widget.Toast;
import com.safedk.android.SafeDK;

/* JADX INFO: loaded from: classes.dex */
public class f implements Runnable {
    String a;
    String b;

    public f(String str) {
        this(str, null);
    }

    public f(String str, String str2) {
        this.a = str;
        this.b = str2;
    }

    @Override // java.lang.Runnable
    public void run() {
        Toast.makeText(SafeDK.getInstance().g(), "SDK '" + this.a + "' " + (this.b == null ? "" : "Toggle '" + this.b + "'") + " blocked by SafeDK", 0).show();
    }
}
