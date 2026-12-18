package com.my.target;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.SharedPreferences;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;

/* JADX INFO: compiled from: PrefsCache.java */
/* JADX INFO: loaded from: classes4.dex */
@SuppressLint({"ApplySharedPref"})
public class cj {

    @NonNull
    private static final String ej = "mytarget_prefs";

    @NonNull
    private static final String kj = "mrgsDeviceId";

    @Nullable
    private static volatile cj kk;

    @NonNull
    private final SharedPreferences kl;

    @NonNull
    public static cj w(@NonNull Context context) {
        cj cjVar = kk;
        if (cjVar == null) {
            synchronized (cj.class) {
                cjVar = kk;
                if (cjVar == null) {
                    cjVar = new cj(context.getSharedPreferences(ej, 0));
                    kk = cjVar;
                }
            }
        }
        return cjVar;
    }

    private cj(@NonNull SharedPreferences sharedPreferences) {
        this.kl = sharedPreferences;
    }

    @Nullable
    public String bB() {
        return getString(kj);
    }

    public void Q(@Nullable String str) {
        putString(kj, str);
    }

    @NonNull
    private synchronized String getString(@NonNull String key) {
        String string;
        try {
            string = this.kl.getString(key, "");
        } catch (Throwable th) {
            g.c("PrefsCache exception: " + th);
            string = "";
        }
        return string;
    }

    private synchronized void putString(@NonNull String key, @Nullable String value) {
        try {
            SharedPreferences.Editor editorEdit = this.kl.edit();
            editorEdit.putString(key, value);
            editorEdit.commit();
        } catch (Throwable th) {
            g.c("PrefsCache exception: " + th);
        }
    }
}
