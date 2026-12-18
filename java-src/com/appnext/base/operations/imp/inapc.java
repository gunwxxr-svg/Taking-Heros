package com.appnext.base.operations.imp;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.os.Bundle;
import com.appnext.base.a.b.a;
import com.appnext.base.a.b.b;
import com.appnext.base.a.b.c;
import com.appnext.base.b.d;
import com.appnext.base.b.k;
import com.appnext.base.operations.e;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class inapc extends e {
    private Context mContext;

    public inapc(c cVar, Bundle bundle) {
        super(cVar, bundle);
        this.mContext = d.getContext();
    }

    @Override // com.appnext.base.operations.a
    public boolean hasPermission() {
        return true;
    }

    @Override // com.appnext.base.operations.e, com.appnext.base.operations.a
    protected com.appnext.base.b.c.a bD() {
        return com.appnext.base.b.c.a.JSONArray;
    }

    @Override // com.appnext.base.operations.a
    protected List<b> getData() {
        List<ApplicationInfo> listA = k.a(this.mContext.getPackageManager(), 0);
        HashMap map = new HashMap();
        Iterator<ApplicationInfo> it = listA.iterator();
        while (it.hasNext()) {
            try {
                List<a> listAa = com.appnext.base.a.a.aM().aO().aa(it.next().packageName);
                if (listAa.size() > 0) {
                    int iIntValue = listAa.get(0).aW().intValue();
                    if (map.get(Integer.valueOf(iIntValue)) == null) {
                        map.put(Integer.valueOf(iIntValue), 1);
                    } else {
                        map.put(Integer.valueOf(iIntValue), Integer.valueOf(((Integer) map.get(Integer.valueOf(iIntValue))).intValue() + 1));
                    }
                }
            } catch (Throwable th) {
                com.appnext.base.b.a(th);
            }
        }
        if (map == null || map.isEmpty() || map == null) {
            return null;
        }
        JSONArray jSONArray = new JSONArray();
        for (Map.Entry entry : map.entrySet()) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("categoryId", ((Integer) entry.getKey()).intValue());
                jSONObject.put("value", ((Integer) entry.getValue()).intValue());
                jSONArray.put(jSONObject);
            } catch (Throwable th2) {
                return null;
            }
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(new b(inapc.class.getSimpleName(), jSONArray.toString(), com.appnext.base.b.c.a.JSONArray.getType()));
        return arrayList;
    }
}
