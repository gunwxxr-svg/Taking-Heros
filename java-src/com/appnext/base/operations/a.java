package com.appnext.base.operations;

import android.os.Bundle;
import android.util.Pair;
import com.appnext.base.b.i;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public abstract class a {
    private final String TAG = a.class.getSimpleName();
    protected com.appnext.base.a.b.c gP;

    public abstract void bB();

    public abstract void bC();

    protected abstract List<com.appnext.base.a.b.b> getData();

    public a(com.appnext.base.a.b.c cVar, Bundle bundle) {
        this.gP = cVar;
    }

    protected long b(List<com.appnext.base.a.b.b> list) {
        try {
            JSONArray jSONArrayA = com.appnext.base.b.b.a(list, true);
            if (jSONArrayA == null || jSONArrayA.length() <= 0) {
                return -1L;
            }
            return bA().a(jSONArrayA);
        } catch (Throwable th) {
            com.appnext.base.b.a(th);
            return -1L;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void bs() {
        Map<String, String> mapBu;
        try {
            i.cE().putLong(this.gP.getKey() + i.jY, System.currentTimeMillis());
            List<com.appnext.base.a.b.b> data = getData();
            if (data != null && !data.isEmpty()) {
                b(data);
            }
            com.appnext.base.b.b.au(this.gP.getKey());
            if (bz() && (mapBu = bu()) != null && !mapBu.isEmpty()) {
                a(mapBu);
            }
            by();
        } catch (Throwable th) {
            com.appnext.base.b.a(th);
        }
    }

    private void a(Map<String, String> map) {
        Long lValueOf = Long.valueOf(System.currentTimeMillis());
        String key = this.gP.getKey();
        i.cE().putLong(key + i.jZ, lValueOf.longValue());
        com.appnext.base.b.b.a(key, map);
    }

    protected List<com.appnext.base.a.b.b> bt() {
        return bA().af(this.gP.getKey());
    }

    protected Map<String, String> bu() {
        List<com.appnext.base.a.b.b> listC;
        List<com.appnext.base.a.b.b> listBt = bt();
        if (listBt == null || listBt.isEmpty() || (listC = c(listBt)) == null || listC.isEmpty()) {
            return null;
        }
        HashMap<Pair<String, String>, JSONArray> map = new HashMap<>();
        for (com.appnext.base.a.b.b bVar : listC) {
            Pair<String, String> pair = new Pair<>(bVar.aX(), bVar.getType());
            if (map.containsKey(pair)) {
                map.get(pair).put(d(bVar));
            } else {
                JSONArray jSONArray = new JSONArray();
                jSONArray.put(d(bVar));
                map.put(pair, jSONArray);
            }
        }
        HashMap<Pair<String, String>, JSONArray> mapC = c(map);
        HashMap map2 = new HashMap();
        ArrayList arrayList = new ArrayList();
        for (Map.Entry<Pair<String, String>, JSONArray> entry : mapC.entrySet()) {
            String str = (String) entry.getKey().second;
            map2.put(str, entry.getValue().toString());
            arrayList.add(str);
        }
        com.appnext.base.b.b.at(this.gP.getKey());
        d(arrayList);
        com.appnext.base.b.b.as(this.gP.getKey());
        return map2;
    }

    protected HashMap<Pair<String, String>, JSONArray> c(HashMap<Pair<String, String>, JSONArray> map) {
        return map;
    }

    protected boolean bv() {
        return true;
    }

    protected com.appnext.base.a.b.c bw() {
        return this.gP;
    }

    protected List<com.appnext.base.a.b.b> c(List<com.appnext.base.a.b.b> list) {
        return list;
    }

    protected boolean bx() {
        return true;
    }

    private JSONObject d(com.appnext.base.a.b.b bVar) {
        return com.appnext.base.b.b.a(bVar.aY(), bVar.aZ(), com.appnext.base.b.c.a.valueOf(bVar.getDataType()));
    }

    private void by() {
        if (bx()) {
            d.bG().a(this);
        }
    }

    protected boolean bz() {
        return com.appnext.base.b.b.c(this.gP);
    }

    protected com.appnext.base.a.c.d bA() {
        return com.appnext.base.a.a.aM().aP();
    }

    private void d(List<String> list) {
        if (list != null && !list.isEmpty()) {
            com.appnext.base.a.c.d dVarBA = bA();
            Iterator<String> it = list.iterator();
            while (it.hasNext()) {
                dVarBA.ad(it.next());
            }
        }
    }

    public boolean hasPermission() {
        return true;
    }

    protected com.appnext.base.b.c.a bD() {
        return com.appnext.base.b.c.a.String;
    }

    protected Date getDate() {
        return new Date();
    }
}
