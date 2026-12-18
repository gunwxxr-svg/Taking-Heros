package com.tapjoy.internal;

import com.outfit7.talkingfriends.billing.PurchaseDatabase;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import mf.org.apache.xerces.impl.xs.SchemaSymbols;

/* JADX INFO: loaded from: classes.dex */
final class ha extends gq implements fs {
    public static final bn a = null;
    private final String b;
    private final String c;
    private final int d;
    private final String e;

    static {
        Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/internal/ha;-><clinit>()V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.m)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.m, "Lcom/tapjoy/internal/ha;-><clinit>()V");
            safedk_ha_clinit_a2d2969d066162838bf1b6798ff1c404();
            startTimeStats.stopMeasure("Lcom/tapjoy/internal/ha;-><clinit>()V");
        }
    }

    ha(String str, String str2, int i, String str3) {
        this.b = str;
        this.c = str2;
        this.d = i;
        this.e = str3;
    }

    @Override // com.tapjoy.internal.fs
    public final String a() {
        return this.b;
    }

    @Override // com.tapjoy.internal.fs
    public final String b() {
        return this.c;
    }

    @Override // com.tapjoy.internal.fs
    public final int c() {
        return this.d;
    }

    @Override // com.tapjoy.internal.fs
    public final String d() {
        return this.e;
    }

    static void safedk_ha_clinit_a2d2969d066162838bf1b6798ff1c404() {
        a = new bn() { // from class: com.tapjoy.internal.ha.1
            @Override // com.tapjoy.internal.bn
            public final /* synthetic */ Object a(bs bsVar) {
                int iR = 1;
                bsVar.h();
                String strM = null;
                String strM2 = null;
                String strM3 = null;
                while (bsVar.j()) {
                    String strL = bsVar.l();
                    if ("id".equals(strL)) {
                        strM3 = bsVar.m();
                    } else if ("name".equals(strL)) {
                        strM2 = bsVar.m();
                    } else if (PurchaseDatabase.PURCHASED_QUANTITY_COL.equals(strL)) {
                        iR = bsVar.r();
                    } else if (SchemaSymbols.ATTVAL_TOKEN.equals(strL)) {
                        strM = bsVar.m();
                    } else {
                        bsVar.s();
                    }
                }
                bsVar.i();
                return new ha(strM3, strM2, iR, strM);
            }
        };
    }
}
