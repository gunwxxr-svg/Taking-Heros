package com.appnext.base.operations.imp;

import android.os.Bundle;
import android.util.Pair;
import com.appnext.base.a.a;
import com.appnext.base.a.b.b;
import com.appnext.base.a.b.c;
import com.appnext.base.a.c.d;
import com.appnext.base.operations.e;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;

/* JADX INFO: loaded from: classes3.dex */
public class cd extends e {
    public cd(c cVar, Bundle bundle) {
        super(cVar, bundle);
    }

    @Override // com.appnext.base.operations.a
    protected List<b> getData() {
        return null;
    }

    @Override // com.appnext.base.operations.a
    protected HashMap<Pair<String, String>, JSONArray> c(HashMap<Pair<String, String>, JSONArray> map) {
        Iterator<Map.Entry<Pair<String, String>, JSONArray>> it = map.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<Pair<String, String>, JSONArray> next = it.next();
            Pair<String, String> key = next.getKey();
            JSONArray value = next.getValue();
            c cVarAc = a.aM().aR().ac((String) key.first);
            if (cVarAc != null && Integer.valueOf(cVarAc.bd()).intValue() > value.length()) {
                it.remove();
            }
        }
        return map;
    }

    @Override // com.appnext.base.operations.a
    protected List<b> bt() {
        return bA().bm();
    }

    @Override // com.appnext.base.operations.a
    protected boolean bz() {
        return true;
    }

    @Override // com.appnext.base.operations.a
    protected d bA() {
        return a.aM().aS();
    }

    @Override // com.appnext.base.operations.a
    public boolean hasPermission() {
        return true;
    }
}
