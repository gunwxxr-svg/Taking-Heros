package com.appnext.base;

import android.annotation.SuppressLint;
import android.content.Context;
import com.appnext.base.b.c;
import com.appnext.base.b.d;
import com.appnext.base.b.g;
import com.appnext.base.b.i;
import com.appnext.base.b.k;
import com.appnext.base.services.OperationService;
import com.appnext.base.services.ReceiverService;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes3.dex */
public class Appnext {

    @SuppressLint({"StaticFieldLeak"})
    private static final Appnext fI = null;
    private Context fH = null;
    private boolean fJ = false;

    static {
        Logger.d("AppNext|SafeDK: Execution> Lcom/appnext/base/Appnext;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.appnext")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.appnext", "Lcom/appnext/base/Appnext;-><clinit>()V");
            safedk_Appnext_clinit_d93b35e4db96d8f1277bda849da7f50d();
            startTimeStats.stopMeasure("Lcom/appnext/base/Appnext;-><clinit>()V");
        }
    }

    static void safedk_Appnext_clinit_d93b35e4db96d8f1277bda849da7f50d() {
        fI = new Appnext();
    }

    private Appnext() {
    }

    protected static Appnext aG() {
        return fI;
    }

    public static void init(Context context) {
        aG().e(context);
    }

    private void e(Context context) throws ExceptionInInitializerError {
        if (context == null) {
            throw new ExceptionInInitializerError("Cannot init Appnext with null context");
        }
        if (this.fJ && this.fH != null) {
            this.fH = context.getApplicationContext();
            return;
        }
        this.fJ = true;
        d.init(context);
        this.fH = context.getApplicationContext();
        if (k.a(OperationService.class) && k.a(ReceiverService.class)) {
            g.cC().b(new Runnable() { // from class: com.appnext.base.Appnext.1
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        k.e(c.jP, com.appnext.core.g.u(d.getContext()), c.a.String);
                        i.cE().init(Appnext.this.fH);
                        if (k.q(Appnext.this.fH)) {
                            Appnext.this.fJ = false;
                            i.cE().putBoolean(i.ki, true);
                        } else {
                            d.init(Appnext.this.fH);
                            i.cE().init(Appnext.this.fH);
                            Appnext.this.aH();
                            com.appnext.base.a.a.a.g(Appnext.this.fH);
                            k.o(Appnext.this.fH);
                        }
                    } catch (Throwable th) {
                        b.a(th);
                    }
                }
            });
        }
    }

    public static void setParam(String str, String str2) {
        if (d.getContext() != null && str.hashCode() == 951500826) {
            k.e(c.jH, str2, c.a.Boolean);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void aH() {
        String strU = com.appnext.core.g.u(this.fH);
        if (!strU.equals(i.cE().getString(i.kc, ""))) {
            i.cE().clear();
            i.cE().putString(i.kc, strU);
        }
    }
}
