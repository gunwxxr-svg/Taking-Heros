package com.tapjoy.internal;

import android.content.Context;
import android.content.SharedPreferences;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import com.tapjoy.TapjoyConstants;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Observable;
import java.util.Observer;

/* JADX INFO: loaded from: classes2.dex */
public final class fd {
    private static final fd b = null;
    private static fd c;
    public final fb a = new fb();
    private Context d;

    static {
        Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/internal/fd;-><clinit>()V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.m)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.m, "Lcom/tapjoy/internal/fd;-><clinit>()V");
            safedk_fd_clinit_78d5331b20fc66bbf3211d3c1dae6114();
            startTimeStats.stopMeasure("Lcom/tapjoy/internal/fd;-><clinit>()V");
        }
    }

    static void safedk_fd_clinit_78d5331b20fc66bbf3211d3c1dae6114() {
        fd fdVar = new fd();
        b = fdVar;
        c = fdVar;
    }

    public static fd a() {
        return c;
    }

    public static fb b() {
        return c.a;
    }

    fd() {
    }

    public final synchronized void a(Context context) {
        if (context != null) {
            if (this.d == null) {
                this.d = context;
                SharedPreferences sharedPreferencesC = c();
                String string = c().getString(TapjoyConstants.PREF_SERVER_PROVIDED_CONFIGURATIONS, null);
                if (string != null) {
                    try {
                        bs bsVarB = bs.b(string);
                        try {
                            Map mapD = bsVarB.d();
                            bsVarB.close();
                            this.a.a(mapD);
                        } catch (Throwable th) {
                            bsVarB.close();
                            throw th;
                        }
                    } catch (Exception e) {
                        sharedPreferencesC.edit().remove(TapjoyConstants.PREF_SERVER_PROVIDED_CONFIGURATIONS).commit();
                    }
                }
                Observer observer = new Observer() { // from class: com.tapjoy.internal.fd.1
                    @Override // java.util.Observer
                    public final void update(Observable observable, Object data) {
                        Object objCast;
                        fh.a(fd.this.a.a("usage_tracking_enabled", false));
                        Iterator it = fd.this.a.b.iterator();
                        while (it.hasNext()) {
                            Object objA = ((fl.a) it.next()).a("usage_tracking_exclude");
                            if (objA != null && List.class.isInstance(objA)) {
                                objCast = List.class.cast(objA);
                                fh.a((Collection) objCast);
                            }
                        }
                        objCast = null;
                        fh.a((Collection) objCast);
                    }
                };
                this.a.addObserver(observer);
                observer.update(this.a, null);
            }
        }
    }

    public final SharedPreferences c() {
        return this.d.getSharedPreferences(TapjoyConstants.TJC_PREFERENCE, 0);
    }
}
