package com.appnext.base.operations.imp;

import android.net.wifi.ScanResult;
import android.os.Bundle;
import com.appnext.base.a.b.c;

/* JADX INFO: loaded from: classes4.dex */
public class wfng extends wfpx {
    public wfng(c cVar, Bundle bundle) {
        super(cVar, bundle);
    }

    @Override // com.appnext.base.operations.imp.wfpx
    protected String a(ScanResult scanResult) {
        return scanResult.BSSID;
    }

    @Override // com.appnext.base.operations.imp.wfpx
    protected Object al(String str) {
        return str;
    }

    @Override // com.appnext.base.operations.imp.wfpx
    protected Boolean e(int i) {
        c cVarBw = bw();
        return Boolean.valueOf(i >= (cVarBw != null ? cVarBw.b("level", 6) : 6));
    }

    @Override // com.appnext.base.operations.a
    protected boolean bv() {
        return true;
    }
}
