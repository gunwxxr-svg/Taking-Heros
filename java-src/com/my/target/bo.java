package com.my.target;

import android.content.Context;
import android.os.Looper;
import android.support.annotation.NonNull;
import android.support.annotation.WorkerThread;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: GoogleAIdDataProvider.java */
/* JADX INFO: loaded from: classes4.dex */
public class bo extends bm {
    private boolean gI = false;

    bo() {
    }

    @Override // com.my.target.bm
    @WorkerThread
    public synchronized void collectData(@NonNull Context context) {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            g.a("You must not call collectData method from main thread");
        } else if (!this.gI) {
            p(context);
            this.gI = true;
        }
    }

    private void p(@NonNull Context context) {
        Method method;
        Object objInvoke;
        g.a("send google AId");
        try {
            Class<?> cls = Class.forName("com.google.android.gms.ads.identifier.AdvertisingIdClient");
            if (cls != null && (method = cls.getMethod("getAdvertisingIdInfo", Context.class)) != null && (objInvoke = method.invoke(null, context)) != null) {
                Method method2 = objInvoke.getClass().getMethod("getId", new Class[0]);
                if (method2 != null) {
                    String str = (String) method2.invoke(objInvoke, new Object[0]);
                    addParam("advertising_id", str);
                    g.a("google AId: " + str);
                }
                Method method3 = objInvoke.getClass().getMethod("isLimitAdTrackingEnabled", new Class[0]);
                if (method3 != null) {
                    boolean zBooleanValue = ((Boolean) method3.invoke(objInvoke, new Object[0])).booleanValue();
                    addParam(i.ap, (zBooleanValue ? 0 : 1) + "");
                    g.a("ad tracking enabled: " + (!zBooleanValue));
                }
            }
        } catch (Throwable th) {
            g.a(th.toString());
            g.a("failed to send google AId");
        }
    }
}
