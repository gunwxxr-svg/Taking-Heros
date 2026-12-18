package com.adcolony.sdk;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes3.dex */
class aa {
    static aa a;
    static aa b;
    static aa c;
    static aa d;
    static aa e;
    static aa f;
    static aa g;
    static aa h;
    private int i;
    private boolean j;

    static {
        Logger.d("AdColony|SafeDK: Execution> Lcom/adcolony/sdk/aa;-><clinit>()V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.f)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.f, "Lcom/adcolony/sdk/aa;-><clinit>()V");
            safedk_aa_clinit_055d89a4560e463d1fa9fb3c784723cf();
            startTimeStats.stopMeasure("Lcom/adcolony/sdk/aa;-><clinit>()V");
        }
    }

    static void safedk_aa_clinit_055d89a4560e463d1fa9fb3c784723cf() {
        a = new aa(3, false);
        b = new aa(3, true);
        c = new aa(2, false);
        d = new aa(2, true);
        e = new aa(1, false);
        f = new aa(1, true);
        g = new aa(0, false);
        h = new aa(0, true);
    }

    aa(int i, boolean z) {
        this.i = i;
        this.j = z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(String str) {
        ac.a(this.i, str, this.j);
    }

    static class a {
        StringBuilder a = new StringBuilder();

        a() {
        }

        a a(char c) {
            if (c != '\n') {
                this.a.append(c);
            }
            return this;
        }

        a a(String str) {
            this.a.append(str);
            return this;
        }

        a a(Object obj) {
            if (obj != null) {
                this.a.append(obj.toString());
            } else {
                this.a.append("null");
            }
            return this;
        }

        a a(double d) {
            aw.a(d, 2, this.a);
            return this;
        }

        a a(int i) {
            this.a.append(i);
            return this;
        }

        a a(boolean z) {
            this.a.append(z);
            return this;
        }

        void a(aa aaVar) {
            aaVar.a(this.a.toString());
        }
    }
}
