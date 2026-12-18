package com.applovin.impl.sdk;

import android.content.Context;

/* JADX INFO: loaded from: classes4.dex */
public class af {
    public static Boolean a(Context context) {
        return a(ej.f, context);
    }

    private static Boolean a(ej<Boolean> ejVar, Context context) {
        return (Boolean) ek.b(ejVar, (Object) null, context);
    }

    private static boolean a(ej<Boolean> ejVar, Boolean bool, Context context) {
        Boolean boolA = a(ejVar, context);
        ek.a(ejVar, bool, context);
        return boolA == null || boolA != bool;
    }

    public static boolean a(boolean z, Context context) {
        return a(ej.f, Boolean.valueOf(z), context);
    }

    public static Boolean b(Context context) {
        return a(ej.g, context);
    }

    public static boolean b(boolean z, Context context) {
        return a(ej.g, Boolean.valueOf(z), context);
    }
}
