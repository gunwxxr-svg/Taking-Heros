package com.facebook.ads.internal.w.b;

import android.support.annotation.VisibleForTesting;
import android.util.Log;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public class v {

    @VisibleForTesting
    public static a a;

    /* JADX INFO: loaded from: classes3.dex */
    public interface a {
        long a();
    }

    public static long a() {
        return a != null ? a.a() : System.currentTimeMillis();
    }

    public static String a(double d) {
        try {
            return String.format(Locale.US, "%.3f", Double.valueOf(d));
        } catch (Exception e) {
            Log.e(v.class.getSimpleName(), "Can't format time.", e);
            return "1.234";
        }
    }

    public static String a(long j) {
        return Long.toString(j);
    }

    @Deprecated
    public static String b(long j) {
        return a(j / 1000.0d);
    }
}
