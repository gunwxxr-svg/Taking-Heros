package com.tapjoy.internal;

import android.os.SystemClock;

/* JADX INFO: loaded from: classes.dex */
public abstract class gm {
    protected static a a;
    private static gm b;

    public abstract void a(a aVar);

    public abstract boolean b();

    /* JADX INFO: loaded from: classes3.dex */
    public static class a {
        public final String a;
        public final String b;
        public final long c = SystemClock.elapsedRealtime();
        public final el d = new el(60000);

        public a(String str, String str2) {
            this.a = str;
            this.b = str2;
        }
    }

    protected static void a(gm gmVar) {
        synchronized (gm.class) {
            b = gmVar;
            a aVar = a;
            if (aVar != null) {
                a = null;
                gmVar.a(aVar);
            }
        }
    }

    public static void a(String str, String str2) {
        synchronized (gm.class) {
            a aVar = new a(str, str2);
            if (b != null) {
                a = null;
                b.a(aVar);
            } else {
                a = aVar;
            }
        }
    }

    public static boolean c() {
        if (b != null && b.b()) {
            return true;
        }
        a aVar = a;
        return (aVar == null || aVar.d.a()) ? false : true;
    }
}
