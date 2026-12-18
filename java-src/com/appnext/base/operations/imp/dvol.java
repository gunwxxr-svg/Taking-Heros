package com.appnext.base.operations.imp;

import android.os.Bundle;
import com.appnext.base.a.b.b;
import com.appnext.base.b.d;
import com.appnext.base.b.f;
import com.appnext.base.operations.c;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class dvol extends c {
    private static final String KEY = null;
    private String[] gX;

    static {
        Logger.d("AppNext|SafeDK: Execution> Lcom/appnext/base/operations/imp/dvol;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.appnext")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.appnext", "Lcom/appnext/base/operations/imp/dvol;-><clinit>()V");
            safedk_dvol_clinit_2a6759dceff730e2111aa44f3f3862f2();
            startTimeStats.stopMeasure("Lcom/appnext/base/operations/imp/dvol;-><clinit>()V");
        }
    }

    static void safedk_dvol_clinit_2a6759dceff730e2111aa44f3f3862f2() {
        KEY = dvol.class.getSimpleName();
    }

    public dvol(com.appnext.base.a.b.c cVar, Bundle bundle) {
        super(cVar, bundle);
        this.gX = new String[]{"dvola", "dvolc", "dvolm", "dvoln", "dvolr"};
    }

    @Override // com.appnext.base.operations.c
    protected boolean bF() {
        return true;
    }

    @Override // com.appnext.base.operations.a
    protected List<b> getData() {
        try {
            ArrayList arrayList = new ArrayList();
            for (String str : this.gX) {
                arrayList.add(new b(KEY, str, String.valueOf(f.f(d.getContext().getApplicationContext(), str)), com.appnext.base.b.c.a.Integer.getType()));
            }
            return arrayList;
        } catch (Throwable th) {
            return null;
        }
    }

    @Override // com.appnext.base.operations.c
    protected String aX() {
        return dvol.class.getSimpleName();
    }

    @Override // com.appnext.base.operations.a
    public void bC() {
    }

    @Override // com.appnext.base.operations.a
    public boolean hasPermission() {
        return bE();
    }
}
