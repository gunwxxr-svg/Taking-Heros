package com.appnext.base.operations.imp;

import android.os.Build;
import android.os.Bundle;
import com.appnext.base.a.b.b;
import com.appnext.base.a.b.c;
import com.appnext.base.b.d;
import com.appnext.base.b.f;
import com.appnext.base.b.h;
import com.appnext.base.b.k;
import com.appnext.base.operations.e;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class acap extends e {
    private static final String gT = "noForGroundAPP";
    private static final String gU = "android";

    public acap(c cVar, Bundle bundle) {
        super(cVar, bundle);
    }

    @Override // com.appnext.base.operations.a
    public boolean hasPermission() {
        return Build.VERSION.SDK_INT < 21 ? f.g(d.getContext(), "android.permission.GET_TASKS") : k.n(d.getContext().getApplicationContext());
    }

    @Override // com.appnext.base.operations.a
    protected List<b> getData() {
        String str;
        List<String> listE = e(k.m(d.getContext()));
        if (listE != null && !listE.isEmpty()) {
            str = listE.get(listE.size() - 1);
        } else {
            str = gT;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(new b(bI(), str, com.appnext.base.b.c.a.String.toString()));
        return arrayList;
    }

    @Override // com.appnext.base.operations.a
    protected List<b> c(List<b> list) {
        if (list == null) {
            return null;
        }
        HashMap map = new HashMap();
        for (b bVar : list) {
            String strAC = h.cD().aC(bVar.aY());
            if (!strAC.equals(gT) && !map.containsKey(strAC)) {
                map.put(strAC, bVar);
            }
        }
        if (map.size() == 0) {
            return null;
        }
        ArrayList arrayList = new ArrayList(map.values());
        if (arrayList.isEmpty()) {
            return null;
        }
        Collections.sort(arrayList, new CollectedDataModelByDateComparator());
        return arrayList;
    }

    private List<String> e(List<String> list) {
        if (list == null) {
            return null;
        }
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            if (it.next().equalsIgnoreCase("android")) {
                it.remove();
            }
        }
        return list;
    }

    /* JADX INFO: loaded from: classes4.dex */
    private class CollectedDataModelByDateComparator implements Comparator<b> {
        private CollectedDataModelByDateComparator() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(b bVar, b bVar2) {
            return bVar.aZ().getTime() > bVar2.aZ().getTime() ? 1 : 0;
        }
    }

    protected String bI() {
        return acap.class.getSimpleName();
    }
}
