package com.appnext.base.operations.imp;

import android.location.Location;
import android.os.Bundle;
import com.appnext.base.a.b.b;
import com.appnext.base.a.b.c;
import com.appnext.base.b.d;
import com.appnext.base.b.f;
import com.appnext.base.b.j;
import com.appnext.base.operations.e;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class savloc extends e {
    private static final String he = null;
    private long hf;

    static {
        Logger.d("AppNext|SafeDK: Execution> Lcom/appnext/base/operations/imp/savloc;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.appnext")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.appnext", "Lcom/appnext/base/operations/imp/savloc;-><clinit>()V");
            safedk_savloc_clinit_c177ed841e1ed617dc175dfc7d85762b();
            startTimeStats.stopMeasure("Lcom/appnext/base/operations/imp/savloc;-><clinit>()V");
        }
    }

    static void safedk_savloc_clinit_c177ed841e1ed617dc175dfc7d85762b() {
        he = savloc.class.getSimpleName();
    }

    public savloc(c cVar, Bundle bundle) {
        super(cVar, bundle);
        this.hf = 0L;
    }

    @Override // com.appnext.base.operations.a
    public boolean hasPermission() {
        return f.g(d.getContext(), "android.permission.ACCESS_FINE_LOCATION") || f.g(d.getContext(), "android.permission.ACCESS_COARSE_LOCATION");
    }

    @Override // com.appnext.base.operations.a
    protected List<b> getData() {
        try {
            Location locationCG = j.cG();
            if (locationCG == null) {
                return null;
            }
            this.hf = locationCG.getTime();
            String str = locationCG.getLatitude() + "," + locationCG.getLongitude();
            ArrayList arrayList = new ArrayList();
            arrayList.add(new b(he, he, str, new Date(this.hf), com.appnext.base.b.c.a.String.getType()));
            return arrayList;
        } catch (Throwable th) {
            com.appnext.base.b.a(th);
            return null;
        }
    }

    @Override // com.appnext.base.operations.a
    protected Date getDate() {
        return new Date(this.hf);
    }
}
