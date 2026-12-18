package com.appnext.base.operations.imp;

import android.os.Bundle;
import android.provider.Settings;
import com.appnext.base.a.b.b;
import com.appnext.base.a.b.c;
import com.appnext.base.b.d;
import com.appnext.base.operations.e;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class scb extends e {
    public scb(c cVar, Bundle bundle) {
        super(cVar, bundle);
    }

    @Override // com.appnext.base.operations.a
    public boolean hasPermission() {
        return true;
    }

    @Override // com.appnext.base.operations.a
    protected List<b> getData() {
        try {
            int i = Settings.System.getInt(d.getContext().getContentResolver(), "screen_brightness");
            if (i == 0) {
                return null;
            }
            ArrayList arrayList = new ArrayList();
            arrayList.add(new b(scb.class.getSimpleName(), "" + i, com.appnext.base.b.c.a.Integer.getType()));
            return arrayList;
        } catch (Throwable th) {
            return null;
        }
    }
}
