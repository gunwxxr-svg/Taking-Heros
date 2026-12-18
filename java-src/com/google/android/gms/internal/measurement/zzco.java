package com.google.android.gms.internal.measurement;

import android.annotation.SuppressLint;
import android.util.Log;
import com.google.android.gms.analytics.Logger;
import com.google.android.gms.common.util.VisibleForTesting;

/* JADX INFO: loaded from: classes.dex */
@VisibleForTesting
@Deprecated
public final class zzco {
    private static volatile Logger zzabg = new zzby();

    @SuppressLint({"LogTagMismatch"})
    public static void zzf(String str, Object obj) {
        String string;
        zzcp zzcpVarZzex = zzcp.zzex();
        if (zzcpVarZzex != null) {
            zzcpVarZzex.zze(str, obj);
        } else if (isLoggable(3)) {
            if (obj != null) {
                String strValueOf = String.valueOf(obj);
                string = new StringBuilder(String.valueOf(str).length() + 1 + String.valueOf(strValueOf).length()).append(str).append(":").append(strValueOf).toString();
            } else {
                string = str;
            }
            Log.e(zzcf.zzyx.get(), string);
        }
        Logger logger = zzabg;
        if (logger != null) {
            logger.error(str);
        }
    }

    @SuppressLint({"LogTagMismatch"})
    public static void v(String str) {
        zzcp zzcpVarZzex = zzcp.zzex();
        if (zzcpVarZzex != null) {
            zzcpVarZzex.zzq(str);
        } else if (isLoggable(0)) {
            Log.v(zzcf.zzyx.get(), str);
        }
        Logger logger = zzabg;
        if (logger != null) {
            logger.verbose(str);
        }
    }

    @SuppressLint({"LogTagMismatch"})
    public static void zzab(String str) {
        zzcp zzcpVarZzex = zzcp.zzex();
        if (zzcpVarZzex != null) {
            zzcpVarZzex.zzt(str);
        } else if (isLoggable(2)) {
            Log.w(zzcf.zzyx.get(), str);
        }
        Logger logger = zzabg;
        if (logger != null) {
            logger.warn(str);
        }
    }

    private static boolean isLoggable(int i) {
        return zzabg != null && zzabg.getLogLevel() <= i;
    }

    @VisibleForTesting
    public static void setLogger(Logger logger) {
        zzabg = logger;
    }

    @VisibleForTesting
    public static Logger getLogger() {
        return zzabg;
    }
}
