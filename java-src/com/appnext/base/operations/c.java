package com.appnext.base.operations;

import android.os.Bundle;
import com.appnext.base.operations.imp.cd;

/* JADX INFO: loaded from: classes4.dex */
public abstract class c extends a {
    protected abstract String aX();

    protected abstract boolean bF();

    public c(com.appnext.base.a.b.c cVar, Bundle bundle) {
        super(cVar, bundle);
    }

    @Override // com.appnext.base.operations.a
    public void bB() {
        if (bF()) {
            bs();
        }
    }

    protected boolean bE() {
        try {
            com.appnext.base.a.b.c cVarAc = com.appnext.base.a.a.aM().aR().ac(cd.class.getSimpleName());
            if (cVarAc != null) {
                return cVarAc.ba().equalsIgnoreCase(com.appnext.base.b.c.jx);
            }
        } catch (Throwable th) {
        }
        return false;
    }

    @Override // com.appnext.base.operations.a
    protected boolean bz() {
        return false;
    }

    @Override // com.appnext.base.operations.a
    protected com.appnext.base.a.c.d bA() {
        return com.appnext.base.a.a.aM().aS();
    }
}
