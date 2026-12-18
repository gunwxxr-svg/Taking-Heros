package com.appnext.base.operations;

import android.os.Bundle;
import com.appnext.base.b.k;

/* JADX INFO: loaded from: classes4.dex */
public abstract class e extends a {
    public e(com.appnext.base.a.b.c cVar, Bundle bundle) {
        super(cVar, bundle);
    }

    @Override // com.appnext.base.operations.a
    public void bB() {
        boolean z = false;
        Object objA = k.a(com.appnext.base.b.c.jH, com.appnext.base.b.c.a.Boolean);
        if (objA != null && (objA instanceof Boolean)) {
            z = !((Boolean) objA).booleanValue();
        }
        try {
            if (hasPermission() && !z) {
                bs();
            }
        } catch (Throwable th) {
            com.appnext.base.b.a(th);
        }
    }

    @Override // com.appnext.base.operations.a
    public void bC() {
    }

    @Override // com.appnext.base.operations.a
    protected com.appnext.base.b.c.a bD() {
        return com.appnext.base.b.c.a.String;
    }
}
