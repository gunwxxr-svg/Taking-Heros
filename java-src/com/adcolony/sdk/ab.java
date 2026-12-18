package com.adcolony.sdk;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.text.SimpleDateFormat;
import java.util.Date;
import org.codehaus.jackson.util.MinimalPrettyPrinter;

/* JADX INFO: loaded from: classes3.dex */
class ab {
    static final SimpleDateFormat l = null;
    static final String m = "message";
    static final String n = "timestamp";
    private Date a;
    private int b;
    private x c;
    protected String o;

    static {
        Logger.d("AdColony|SafeDK: Execution> Lcom/adcolony/sdk/ab;-><clinit>()V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.f)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.f, "Lcom/adcolony/sdk/ab;-><clinit>()V");
            safedk_ab_clinit_15fa24c8203c7ec4bcfc6241753d65c9();
            startTimeStats.stopMeasure("Lcom/adcolony/sdk/ab;-><clinit>()V");
        }
    }

    static void safedk_ab_clinit_15fa24c8203c7ec4bcfc6241753d65c9() {
        l = new SimpleDateFormat("yyyyMMdd'T'HHmmss.SSSZ");
    }

    ab() {
    }

    void a(x xVar) {
        this.c = xVar;
    }

    void a(int i) {
        this.b = i;
    }

    String b() {
        switch (this.b) {
            case -1:
                return "Fatal";
            case 0:
                return "Error";
            case 1:
                return "Warn";
            case 2:
                return "Info";
            case 3:
                return "Debug";
            default:
                return "UNKNOWN LOG LEVEL";
        }
    }

    int c() {
        return this.b;
    }

    String d() {
        return this.o;
    }

    String e() {
        return l.format(this.a);
    }

    x f() {
        return this.c;
    }

    public String toString() {
        return e() + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + b() + "/" + f().d() + ": " + d();
    }

    static class a {
        protected ab b = new ab();

        a() {
        }

        a a(int i) {
            this.b.b = i;
            return this;
        }

        a a(x xVar) {
            this.b.c = xVar;
            return this;
        }

        a a(String str) {
            this.b.o = str;
            return this;
        }

        a a(Date date) {
            this.b.a = date;
            return this;
        }

        ab a() {
            if (this.b.a == null) {
                this.b.a = new Date(System.currentTimeMillis());
            }
            return this.b;
        }
    }
}
