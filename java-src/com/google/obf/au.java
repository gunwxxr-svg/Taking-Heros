package com.google.obf;

import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;

/* JADX INFO: compiled from: IMASDK */
/* JADX INFO: loaded from: classes.dex */
final class au extends av {
    public au(ar arVar) {
        super(arVar);
    }

    @Override // com.google.obf.av
    protected boolean a(dw dwVar) {
        return true;
    }

    @Override // com.google.obf.av
    protected void a(dw dwVar, long j) throws s {
        if (b(dwVar) != 2) {
            throw new s();
        }
        if ("onMetaData".equals(e(dwVar))) {
            if (b(dwVar) != 8) {
                throw new s();
            }
            HashMap<String, Object> mapH = h(dwVar);
            if (mapH.containsKey("duration")) {
                double dDoubleValue = ((Double) mapH.get("duration")).doubleValue();
                if (dDoubleValue > 0.0d) {
                    a((long) (dDoubleValue * 1000000.0d));
                }
            }
        }
    }

    private static int b(dw dwVar) {
        return dwVar.f();
    }

    private static Boolean c(dw dwVar) {
        return Boolean.valueOf(dwVar.f() == 1);
    }

    private static Double d(dw dwVar) {
        return Double.valueOf(Double.longBitsToDouble(dwVar.o()));
    }

    private static String e(dw dwVar) {
        int iG = dwVar.g();
        int iD = dwVar.d();
        dwVar.d(iG);
        return new String(dwVar.a, iD, iG);
    }

    private static ArrayList<Object> f(dw dwVar) {
        int iS = dwVar.s();
        ArrayList<Object> arrayList = new ArrayList<>(iS);
        for (int i = 0; i < iS; i++) {
            arrayList.add(a(dwVar, b(dwVar)));
        }
        return arrayList;
    }

    private static HashMap<String, Object> g(dw dwVar) {
        HashMap<String, Object> map = new HashMap<>();
        while (true) {
            String strE = e(dwVar);
            int iB = b(dwVar);
            if (iB != 9) {
                map.put(strE, a(dwVar, iB));
            } else {
                return map;
            }
        }
    }

    private static HashMap<String, Object> h(dw dwVar) {
        int iS = dwVar.s();
        HashMap<String, Object> map = new HashMap<>(iS);
        for (int i = 0; i < iS; i++) {
            map.put(e(dwVar), a(dwVar, b(dwVar)));
        }
        return map;
    }

    private static Date i(dw dwVar) {
        Date date = new Date((long) d(dwVar).doubleValue());
        dwVar.d(2);
        return date;
    }

    private static Object a(dw dwVar, int i) {
        switch (i) {
            case 0:
                return d(dwVar);
            case 1:
                return c(dwVar);
            case 2:
                return e(dwVar);
            case 3:
                return g(dwVar);
            case 4:
            case 5:
            case 6:
            case 7:
            case 9:
            default:
                return null;
            case 8:
                return h(dwVar);
            case 10:
                return f(dwVar);
            case 11:
                return i(dwVar);
        }
    }
}
