package com.inmobi.signals;

import android.content.Context;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import com.tapjoy.TapjoyConstants;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;

/* JADX INFO: compiled from: GoogleApiClientWrapper.java */
/* JADX INFO: loaded from: classes4.dex */
public class h {
    private static final String a = null;

    static {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/signals/h;-><clinit>()V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/signals/h;-><clinit>()V");
            safedk_h_clinit_2ccbd6d3c719b951344473cdc740cbd4();
            startTimeStats.stopMeasure("Lcom/inmobi/signals/h;-><clinit>()V");
        }
    }

    static void safedk_h_clinit_2ccbd6d3c719b951344473cdc740cbd4() {
        a = h.class.getSimpleName();
    }

    public static Object a(Context context, InvocationHandler invocationHandler, InvocationHandler invocationHandler2, String str) {
        try {
            Class<?> cls = null;
            Object objNewProxyInstance = null;
            Object objNewProxyInstance2 = null;
            for (Class<?> cls2 : Class.forName("com.google.android.gms.common.api.GoogleApiClient").getDeclaredClasses()) {
                if (cls2.getSimpleName().equalsIgnoreCase("ConnectionCallbacks")) {
                    objNewProxyInstance2 = Proxy.newProxyInstance(cls2.getClassLoader(), new Class[]{cls2}, invocationHandler);
                } else if (cls2.getSimpleName().equalsIgnoreCase("OnConnectionFailedListener")) {
                    objNewProxyInstance = Proxy.newProxyInstance(cls2.getClassLoader(), new Class[]{cls2}, invocationHandler2);
                } else if (cls2.getSimpleName().equalsIgnoreCase("Builder")) {
                    cls = cls2;
                }
            }
            if (cls != null) {
                Object objNewInstance = cls.getDeclaredConstructor(Context.class).newInstance(context);
                Class<?> cls3 = Class.forName("com.google.android.gms.common.api.Api");
                Class<?> cls4 = Class.forName("com.google.android.gms.common.api.GoogleApiClient$ConnectionCallbacks");
                Class<?> cls5 = Class.forName("com.google.android.gms.common.api.GoogleApiClient$OnConnectionFailedListener");
                Method method = cls.getMethod("addApi", cls3);
                Method method2 = cls.getMethod("addConnectionCallbacks", cls4);
                Method method3 = cls.getMethod("addOnConnectionFailedListener", cls5);
                Method method4 = cls.getMethod("build", null);
                method.invoke(objNewInstance, Class.forName(str).getDeclaredField("API").get(null));
                method2.invoke(objNewInstance, objNewProxyInstance2);
                method3.invoke(objNewInstance, objNewProxyInstance);
                return method4.invoke(objNewInstance, null);
            }
        } catch (ClassCastException e) {
        } catch (ClassNotFoundException e2) {
        } catch (IllegalAccessException e3) {
        } catch (InstantiationException e4) {
        } catch (NoSuchFieldException e5) {
        } catch (NoSuchMethodException e6) {
        } catch (InvocationTargetException e7) {
        }
        return null;
    }

    public static void a(Object obj) {
        if (obj != null) {
            try {
                Class.forName("com.google.android.gms.common.api.GoogleApiClient").getMethod(TapjoyConstants.TJC_SDK_TYPE_CONNECT, null).invoke(obj, null);
            } catch (ClassNotFoundException e) {
            } catch (IllegalAccessException e2) {
            } catch (NoSuchMethodException e3) {
            } catch (InvocationTargetException e4) {
            }
        }
    }

    public static void b(Object obj) {
        if (obj != null) {
            try {
                Class.forName("com.google.android.gms.common.api.GoogleApiClient").getMethod("disconnect", null).invoke(obj, null);
            } catch (ClassNotFoundException e) {
            } catch (IllegalAccessException e2) {
            } catch (NoSuchMethodException e3) {
            } catch (InvocationTargetException e4) {
            }
        }
    }
}
