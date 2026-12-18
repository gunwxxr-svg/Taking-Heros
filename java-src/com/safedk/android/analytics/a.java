package com.safedk.android.analytics;

import android.content.Context;
import android.os.Debug;
import android.os.Handler;
import android.os.Looper;
import com.mintegral.msdk.base.utils.CommonMD5;
import com.safedk.android.analytics.a.g;
import com.safedk.android.utils.Logger;
import java.math.BigInteger;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public class a extends Thread {
    private static final String a = "ANRDetector";
    private static final int b = 5000;
    private static final Set<String> c = new HashSet(Arrays.asList("com.android.internal.os.RuntimeInit$UncaughtHandler.uncaughtException", "com.android.internal.os.RuntimeInit$KillApplicationHandler.uncaughtException"));
    private volatile int d;
    private Context e;
    private int f;
    private Handler g;
    private com.safedk.android.analytics.a.a h;
    private String i;
    private boolean j;
    private final Runnable k;

    public a(Context context) {
        this(context, 5000, false);
    }

    public a(Context context, boolean z) {
        this(context, 5000, z);
    }

    public a(Context context, int i, boolean z) {
        this.d = 0;
        this.k = new Runnable() { // from class: com.safedk.android.analytics.a.1
            @Override // java.lang.Runnable
            public void run() {
                a.this.d = (a.this.d + 1) % Integer.MAX_VALUE;
            }
        };
        this.e = context;
        this.f = i;
        this.j = z;
        this.g = new Handler(Looper.getMainLooper());
        this.h = new com.safedk.android.analytics.a.a(context);
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        try {
            Logger.d(a, "ANRDetector started");
            while (!isInterrupted()) {
                int i = this.d;
                StackTraceElement[] stackTraceElementArrA = a();
                this.g.post(this.k);
                try {
                    Thread.sleep(this.f);
                    if (i == this.d && !Debug.isDebuggerConnected()) {
                        Logger.d(a, "ANR detected");
                        StackTraceElement[] stackTraceElementArrA2 = a();
                        String strA = a(stackTraceElementArrA2);
                        g gVarA = a(stackTraceElementArrA, stackTraceElementArrA2, strA);
                        if (gVarA != null && !strA.equals(this.i)) {
                            Logger.d(a, "reporting ANR");
                            this.h.a(gVarA, stackTraceElementArrA, stackTraceElementArrA2, strA);
                        }
                        this.i = strA;
                    } else {
                        this.i = null;
                    }
                } catch (InterruptedException e) {
                    Logger.d(a, "ANRDetector stopped");
                    return;
                }
            }
        } catch (Throwable th) {
            new com.safedk.android.analytics.a.c().b(th);
        }
    }

    private g a(StackTraceElement[] stackTraceElementArr, StackTraceElement[] stackTraceElementArr2, String str) {
        if (this.j) {
            if (a(stackTraceElementArr).equals(str)) {
                Exception exc = new Exception();
                exc.setStackTrace(stackTraceElementArr2);
                return this.h.a(exc);
            }
            return null;
        }
        return a(stackTraceElementArr, stackTraceElementArr2);
    }

    private StackTraceElement[] a() {
        return Looper.getMainLooper().getThread().getStackTrace();
    }

    private static String a(StackTraceElement[] stackTraceElementArr) {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance(CommonMD5.TAG);
            for (StackTraceElement stackTraceElement : stackTraceElementArr) {
                messageDigest.update(stackTraceElement.toString().getBytes());
            }
            return new BigInteger(1, messageDigest.digest()).toString(16);
        } catch (NoSuchAlgorithmException e) {
            return null;
        }
    }

    private g a(StackTraceElement[] stackTraceElementArr, StackTraceElement[] stackTraceElementArr2) {
        boolean z = false;
        boolean z2 = false;
        for (StackTraceElement stackTraceElement : stackTraceElementArr) {
            if (c.contains(stackTraceElement.getClassName() + "." + stackTraceElement.getMethodName())) {
                return null;
            }
            g gVarA = this.h.a(stackTraceElement, z2, z);
            if (gVarA != null) {
                if (gVarA.b().equals(com.safedk.android.analytics.a.b.a)) {
                    z2 = true;
                } else if (gVarA.b().equals(com.safedk.android.analytics.a.b.b)) {
                    z = true;
                } else {
                    for (StackTraceElement stackTraceElement2 : stackTraceElementArr2) {
                        if (stackTraceElement2.equals(stackTraceElement)) {
                            return gVarA;
                        }
                    }
                }
            }
        }
        return null;
    }
}
