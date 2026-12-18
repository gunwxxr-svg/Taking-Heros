package com.google.obf;

import java.lang.reflect.Type;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: IMASDK */
/* JADX INFO: loaded from: classes3.dex */
public final class eh {
    private String h;
    private fg a = fg.a;
    private ev b = ev.DEFAULT;
    private ef c = ee.IDENTITY;
    private final Map<Type, ei<?>> d = new HashMap();
    private final List<ex> e = new ArrayList();
    private final List<ex> f = new ArrayList();
    private boolean g = false;
    private int i = 2;
    private int j = 2;
    private boolean k = false;
    private boolean l = false;
    private boolean m = true;
    private boolean n = false;
    private boolean o = false;
    private boolean p = false;

    public eh a(ec ecVar) {
        this.a = this.a.a(ecVar, true, false);
        return this;
    }

    public eh a(Type type, Object obj) {
        fd.a((obj instanceof et) || (obj instanceof el) || (obj instanceof ei) || (obj instanceof ew));
        if (obj instanceof ei) {
            this.d.put(type, (ei) obj);
        }
        if ((obj instanceof et) || (obj instanceof el)) {
            this.e.add(fz.b(gd.a(type), obj));
        }
        if (obj instanceof ew) {
            this.e.add(gb.a(gd.a(type), (ew) obj));
        }
        return this;
    }

    public eh a(ex exVar) {
        this.e.add(exVar);
        return this;
    }

    public eg a() {
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(this.e);
        Collections.reverse(arrayList);
        arrayList.addAll(this.f);
        a(this.h, this.i, this.j, arrayList);
        return new eg(this.a, this.c, this.d, this.g, this.k, this.o, this.m, this.n, this.p, this.l, this.b, arrayList);
    }

    private void a(String str, int i, int i2, List<ex> list) {
        eb ebVar;
        if (str != null && !"".equals(str.trim())) {
            ebVar = new eb(str);
        } else if (i != 2 && i2 != 2) {
            ebVar = new eb(i, i2);
        } else {
            return;
        }
        list.add(fz.a(gd.b(Date.class), ebVar));
        list.add(fz.a(gd.b(Timestamp.class), ebVar));
        list.add(fz.a(gd.b(java.sql.Date.class), ebVar));
    }
}
