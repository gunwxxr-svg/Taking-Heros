package com.inmobi.signals;

import com.smaato.soma.bannerutilities.constant.Values;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;

/* JADX INFO: compiled from: CarbPostListNetworkRequest.java */
/* JADX INFO: loaded from: classes4.dex */
public final class f extends com.inmobi.commons.core.network.c {
    int a;
    int b;
    private c c;
    private List<d> d;

    f(String str, int i, int i2, com.inmobi.commons.core.utilities.uid.d dVar, List<d> list, c cVar) {
        super(Values.POST, str, true, dVar);
        this.a = i;
        this.b = i2;
        this.d = list;
        this.c = cVar;
        this.m.put("req_id", this.c.c);
        this.m.put("i_till", Integer.toString(this.c.d));
        Map<String, String> map = this.m;
        JSONArray jSONArray = new JSONArray();
        int i3 = 0;
        while (true) {
            int i4 = i3;
            if (i4 >= this.d.size()) {
                map.put("p_a_apps", jSONArray.toString());
                return;
            } else {
                jSONArray.put(this.d.get(i4).b);
                i3 = i4 + 1;
            }
        }
    }
}
