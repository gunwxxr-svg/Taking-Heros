package com.inmobi.commons.core.utilities;

import android.content.Context;
import android.support.annotation.NonNull;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import java.lang.reflect.Method;
import java.util.HashMap;

/* JADX INFO: compiled from: PlayServicesUtils.java */
/* JADX INFO: loaded from: classes2.dex */
public final class f {
    private static final String a = null;

    static {
        com.safedk.android.utils.Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/commons/core/utilities/f;-><clinit>()V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/commons/core/utilities/f;-><clinit>()V");
            safedk_f_clinit_bd1d27cc4f7ff0dadd9cd0c82e7df219();
            startTimeStats.stopMeasure("Lcom/inmobi/commons/core/utilities/f;-><clinit>()V");
        }
    }

    static void safedk_f_clinit_bd1d27cc4f7ff0dadd9cd0c82e7df219() {
        a = f.class.getSimpleName();
    }

    public static boolean a(@NonNull String str) {
        Object objInvoke;
        Object objInvoke2 = null;
        Context contextB = com.inmobi.commons.a.a.b();
        if (contextB == null) {
            return false;
        }
        try {
            Class<?> cls = Class.forName("com.google.android.gms.common.GoogleApiAvailability");
            if (cls != null) {
                Method method = cls.getMethod("getInstance", new Class[0]);
                Method method2 = cls.getMethod("isGooglePlayServicesAvailable", Context.class);
                if (method != null && method2 != null && (objInvoke = method.invoke(null, new Object[0])) != null) {
                    objInvoke2 = method2.invoke(objInvoke, contextB);
                }
            }
            return ((Integer) objInvoke2).intValue() == 0;
        } catch (Error e) {
            return false;
        } catch (Exception e2) {
            try {
                HashMap map = new HashMap();
                map.put("type", "RuntimeException");
                map.put("message", e2.getMessage());
                com.inmobi.commons.core.e.b.a();
                com.inmobi.commons.core.e.b.a(str, "ExceptionCaught", map);
            } catch (Exception e3) {
                new StringBuilder("Error in submitting telemetry event : (").append(e2.getMessage()).append(")");
            }
            return false;
        }
    }
}
