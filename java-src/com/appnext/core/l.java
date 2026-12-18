package com.appnext.core;

import android.content.Context;
import android.content.SharedPreferences;
import com.safedk.android.internal.partials.AppNextThreadBridge;
import java.util.HashMap;

/* JADX INFO: loaded from: classes2.dex */
public class l {
    private static l mc;
    private int ec = 24;
    private HashMap<String, SharedPreferences> md = new HashMap<>();

    private l() {
    }

    public void i(final Context context, final String str) {
        if (!this.md.containsKey(str.replace("/", ""))) {
            AppNextThreadBridge.threadStart(new Thread(new Runnable() { // from class: com.appnext.core.l.1
                @Override // java.lang.Runnable
                public void run() {
                    l.this.md.put(str, context.getSharedPreferences("apnxt_cap" + str.replace("/", ""), 0));
                }
            }));
        }
    }

    public static synchronized l dg() {
        if (mc == null) {
            mc = new l();
        }
        return mc;
    }

    public void q(String str, String str2) {
        this.md.get(str2).edit().putLong(str, System.currentTimeMillis()).apply();
    }

    public boolean r(String str, String str2) {
        long j = this.md.get(str2).getLong(str, -1L);
        return j != -1 && System.currentTimeMillis() - ((long) (3600000 * this.ec)) <= j;
    }

    public boolean s(String str, String str2) {
        long j = this.md.get(str2).getLong(str, -1L);
        return j != -1 && System.currentTimeMillis() - 120000 <= j;
    }

    public void aR(String str) {
        this.md.get(str).edit().clear().apply();
    }

    public void c(int i) {
        this.ec = i;
    }
}
