package com.google.obf;

import java.io.IOException;
import java.lang.reflect.Array;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Type;
import java.util.ArrayList;

/* JADX INFO: compiled from: IMASDK */
/* JADX INFO: loaded from: classes3.dex */
public final class fo<E> extends ew<Object> {
    public static final ex a = new ex() { // from class: com.google.obf.fo.1
        @Override // com.google.obf.ex
        public <T> ew<T> a(eg egVar, gd<T> gdVar) {
            Type typeB = gdVar.b();
            if (!(typeB instanceof GenericArrayType) && (!(typeB instanceof Class) || !((Class) typeB).isArray())) {
                return null;
            }
            Type typeG = fe.g(typeB);
            return new fo(egVar, egVar.a((gd) gd.a(typeG)), fe.e(typeG));
        }
    };
    private final Class<E> b;
    private final ew<E> c;

    public fo(eg egVar, ew<E> ewVar, Class<E> cls) {
        this.c = new ga(egVar, ewVar, cls);
        this.b = cls;
    }

    @Override // com.google.obf.ew
    public Object read(ge geVar) throws IOException {
        if (geVar.f() == gf.NULL) {
            geVar.j();
            return null;
        }
        ArrayList arrayList = new ArrayList();
        geVar.a();
        while (geVar.e()) {
            arrayList.add(this.c.read(geVar));
        }
        geVar.b();
        Object objNewInstance = Array.newInstance((Class<?>) this.b, arrayList.size());
        for (int i = 0; i < arrayList.size(); i++) {
            Array.set(objNewInstance, i, arrayList.get(i));
        }
        return objNewInstance;
    }

    @Override // com.google.obf.ew
    public void write(gg ggVar, Object obj) throws IOException {
        if (obj == null) {
            ggVar.f();
            return;
        }
        ggVar.b();
        int length = Array.getLength(obj);
        for (int i = 0; i < length; i++) {
            this.c.write(ggVar, (E) Array.get(obj, i));
        }
        ggVar.c();
    }
}
