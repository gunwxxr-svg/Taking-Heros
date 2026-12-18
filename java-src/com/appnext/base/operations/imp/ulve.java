package com.appnext.base.operations.imp;

import android.os.Bundle;
import com.appnext.base.a.b.b;
import com.appnext.base.a.b.c;
import com.appnext.base.b.k;
import com.appnext.base.operations.e;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class ulve extends e {
    public ulve(c cVar, Bundle bundle) {
        super(cVar, bundle);
    }

    @Override // com.appnext.base.operations.a
    public boolean hasPermission() {
        return true;
    }

    @Override // com.appnext.base.operations.a
    protected List<b> getData() {
        long jLongValue;
        try {
            Object objA = k.a(wpul.class.getSimpleName() + "time", com.appnext.base.b.c.a.Long);
            if (objA == null || !(objA instanceof Long)) {
                jLongValue = 0;
            } else {
                jLongValue = ((Long) objA).longValue();
            }
            k.e(wpul.class.getSimpleName() + "time", String.valueOf(jLongValue + System.currentTimeMillis()), com.appnext.base.b.c.a.Long);
            ArrayList arrayList = new ArrayList();
            arrayList.add(new b(ulve.class.getSimpleName(), "true", com.appnext.base.b.c.a.String.getType()));
            return arrayList;
        } catch (Throwable th) {
            return null;
        }
    }
}
