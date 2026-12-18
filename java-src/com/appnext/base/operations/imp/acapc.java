package com.appnext.base.operations.imp;

import android.os.Bundle;
import com.appnext.base.a.b.a;
import com.appnext.base.a.b.b;
import com.appnext.base.a.b.c;
import com.appnext.base.b.h;
import com.my.target.be;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class acapc extends acap {
    public acapc(c cVar, Bundle bundle) {
        super(cVar, bundle);
    }

    @Override // com.appnext.base.operations.imp.acap, com.appnext.base.operations.a
    protected List<b> c(List<b> list) {
        List<b> listC = super.c(list);
        if (listC == null || listC.isEmpty()) {
            return null;
        }
        HashMap map = new HashMap();
        Iterator<b> it = listC.iterator();
        while (it.hasNext()) {
            List<a> listAa = com.appnext.base.a.a.aM().aO().aa(h.cD().aC(it.next().aY()));
            if (listAa.size() > 0) {
                Integer numAW = listAa.get(0).aW();
                if (!map.containsKey(numAW)) {
                    map.put(numAW, 1);
                } else {
                    map.put(numAW, Integer.valueOf(((Integer) map.get(numAW)).intValue() + 1));
                }
            }
        }
        if (map.isEmpty()) {
            return null;
        }
        JSONArray jSONArray = new JSONArray();
        for (Map.Entry entry : map.entrySet()) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put(be.a.CATEGORY, entry.getKey());
                jSONObject.put("appcount", entry.getValue());
            } catch (Throwable th) {
                com.appnext.base.b.a(th);
            }
            jSONArray.put(jSONObject);
        }
        b bVar = new b(acapc.class.getSimpleName(), acapc.class.getSimpleName(), h.cD().aB(jSONArray.toString()), new Date(), com.appnext.base.b.c.a.JSONArray.getType());
        ArrayList arrayList = new ArrayList();
        arrayList.add(bVar);
        return arrayList.isEmpty() ? null : arrayList;
    }

    @Override // com.appnext.base.operations.e, com.appnext.base.operations.a
    protected com.appnext.base.b.c.a bD() {
        return com.appnext.base.b.c.a.JSONArray;
    }

    @Override // com.appnext.base.operations.imp.acap
    protected String bI() {
        return acapc.class.getSimpleName();
    }
}
